#!/usr/bin/env python3
"""Parse class files: map static-field getstatic refs to their <clinit> values.

The obfuscator stores numeric literals as static fields of classes whose names
contain non-ASCII characters; CFR renders those as `WatermarkWidget.0f`,
`M?WatermarkWidget.###` etc. We recover the true values from bytecode:

  1. Parse the constant pool of every class in the ORIGINAL jar.
  2. Record each class's static fields and the value assigned in <clinit>
     (putstatic preceded by a simple ldc).
  3. Scan the decompiled source for getstatic-pattern tokens rendered as
     `FallbackClass.<field>` and substitute the real numeric literal.

Only handles fields assigned a simple constant (ldc) in <clinit> — the common case.
"""
import zipfile, struct, re, json, sys

JAR = '/home/z/my-project/download/catlean_1.21.11-v0.1.2-open.jar'

def parse_class(data):
    """Return (pool, fields, clinit_putstatics) or None on failure.
    pool: idx -> (tag, value). fields: {(class_name, field_name, desc)}.
    putstatics in <clinit>: {field_name: literal_value}."""
    if data[:4] != b'\xca\xfe\xba\xbe':
        return None
    n = struct.unpack('>H', data[8:10])[0]
    pos = 10
    pool = {}
    i = 1
    while i < n:
        tag = data[pos]; pos += 1
        if tag == 1:
            ln = struct.unpack('>H', data[pos:pos+2])[0]; pos += 2
            pool[i] = (1, data[pos:pos+ln]); pos += ln
        elif tag == 3:
            pool[i] = (3, struct.unpack('>i', data[pos:pos+4])[0]); pos += 4
        elif tag == 4:
            pool[i] = (4, struct.unpack('>f', data[pos:pos+4])[0]); pos += 4
        elif tag == 5:
            pool[i] = (5, struct.unpack('>q', data[pos:pos+8])[0]); pos += 8; i += 1
        elif tag == 6:
            pool[i] = (6, struct.unpack('>d', data[pos:pos+8])[0]); pos += 8; i += 1
        elif tag == 7:
            pool[i] = (7, struct.unpack('>H', data[pos:pos+2])[0]); pos += 2
        elif tag == 8:
            pool[i] = (8, struct.unpack('>H', data[pos:pos+2])[0]); pos += 2
        elif tag == 9:
            pool[i] = (9, struct.unpack('>HH', data[pos:pos+4])); pos += 4
        elif tag == 10:
            pool[i] = (10, struct.unpack('>HH', data[pos:pos+4])); pos += 4
        elif tag == 11:
            pool[i] = (11, struct.unpack('>HH', data[pos:pos+4])); pos += 4
        elif tag == 12:
            pool[i] = (12, struct.unpack('>HH', data[pos:pos+4])); pos += 4
        elif tag == 15:
            pool[i] = (15, (data[pos], struct.unpack('>H', data[pos+1:pos+3])[0])); pos += 3
        elif tag == 16:
            pool[i] = (16, struct.unpack('>H', data[pos:pos+2])[0]); pos += 2
        elif tag == 17:
            pool[i] = (17, struct.unpack('>HH', data[pos:pos+4])); pos += 4
        elif tag == 18:
            pool[i] = (18, struct.unpack('>HH', data[pos:pos+4])); pos += 4
        elif tag == 19:
            pool[i] = (19, struct.unpack('>H', data[pos:pos+2])[0]); pos += 2
        elif tag == 20:
            pool[i] = (20, struct.unpack('>H', data[pos:pos+2])[0]); pos += 2
        else:
            raise ValueError(f'tag {tag} @cp{i}')
        i += 1
    utf8 = lambda idx: pool[idx][1].decode('utf-8', 'replace') if pool[idx][0] == 1 else None
    cname = lambda idx: utf8(pool[idx][1]) if pool[idx][0] == 7 else None

    def name_and_type(idx):
        nt = pool[idx]
        if nt[0] == 12:
            return utf8(nt[1][0]), utf8(nt[1][1])
        return None, None

    # class-level: access_flags(2), this_class(2), super_class(2)
    pos += 6
    # interfaces: count(2) + count*2
    ifc_count = struct.unpack('>H', data[pos:pos+2])[0]
    pos += 2 + 2 * ifc_count
    field_count = struct.unpack('>H', data[pos:pos+2])[0]; pos += 2
    fields = {}
    for _ in range(field_count):
        acc, name_idx, desc_idx, attr_count = struct.unpack('>HHHH', data[pos:pos+8])
        pos += 8
        fn, fd = utf8(name_idx), utf8(desc_idx)
        if acc & 0x0008:  # static
            fields[fn] = fd
        for _a in range(attr_count):
            alen = struct.unpack('>I', data[pos+2:pos+6])[0]
            pos += 6 + alen
    # methods — find <clinit>
    method_count = struct.unpack('>H', data[pos:pos+2])[0]; pos += 2
    clinit_code = None
    for _ in range(method_count):
        acc, name_idx, desc_idx, attr_count = struct.unpack('>HHHH', data[pos:pos+8])
        pos += 8
        mname = utf8(name_idx)
        mcode = None
        for _a in range(attr_count):
            an_idx = struct.unpack('>H', data[pos:pos+2])[0]
            alen = struct.unpack('>I', data[pos+2:pos+6])[0]
            aname = utf8(an_idx)
            if aname == 'Code':
                mcode = data[pos+6:pos+6+alen]
            pos += 6 + alen
        if mname == '<clinit>':
            clinit_code = mcode
    return pool, fields, clinit_code, utf8

def parse_clinit_literals(pool, clinit_code):
    """Scan <clinit> bytecode for putstatic preceded by ldc of a constant."""
    if clinit_code is None:
        return {}
    # Code attr: 2(max)+2(handlers... actually: 2 max_stack, 2 max_locals, 4 code_len)
    code_len = struct.unpack('>I', clinit_code[4:8])[0]
    code = clinit_code[8:8+code_len]
    out = {}
    last_const = None
    i = 0
    while i < len(code):
        op = code[i]
        if op in (0x12,):  # ldc (1-byte index)
            idx = code[i+1]
            if idx in pool:
                tag, v = pool[idx]
                if tag in (3, 4):
                    last_const = v
                elif tag == 8 and isinstance(v, int):
                    sv = pool.get(v)
                    last_const = sv[1] if sv and sv[0] == 1 else None
            i += 2
        elif op in (0x13,):  # ldc_w/ldc2_w
            idx = struct.unpack('>H', code[i+1:i+3])[0]
            if idx in pool:
                tag, v = pool[idx]
                if tag in (3, 4, 5, 6):
                    last_const = v
                elif tag == 8 and isinstance(v, int):
                    sv = pool.get(v)
                    last_const = sv[1] if sv and sv[0] == 1 else None
            i += 3
        elif op == 0xb3:  # putstatic
            idx = struct.unpack('>H', code[i+1:i+3])[0]
            if idx in pool and pool[idx][0] == 9:
                cls_idx, nt_idx = pool[idx][1]
                nt = pool.get(nt_idx)
                if nt and nt[0] == 12:
                    fname = pool[nt[1][0]][1] if isinstance(pool[nt[1][0]], tuple) and pool[nt[1][0]][0] == 1 else None
                    fdesc = pool[nt[1][1]][1] if isinstance(pool[nt[1][1]], tuple) and pool[nt[1][1]][0] == 1 else None
                    if fname is not None and last_const is not None:
                        out[(fname.decode() if isinstance(fname, bytes) else fname, fdesc)] = last_const
            last_const = None
            i += 3
        else:
            last_const = None
            i += 1
    return out

def main():
    z = zipfile.ZipFile(JAR)
    result = {}   # obf class name -> {field: value}
    stats = {'classes': 0, 'with_static': 0}
    for name in z.namelist():
        if not re.fullmatch(r'su/catlean/[^/$]+\.class', name):
            continue
        try:
            parsed = parse_class(z.read(name))
        except Exception as e:
            continue
        if not parsed:
            continue
        pool, fields, clinit, utf8fn = parsed
        stats['classes'] += 1
        if not fields:
            continue
        stats['with_static'] += 1
        cls = name[len('su/catlean/'):-len('.class')]
        lits = parse_clinit_literals(pool, clinit)
        if lits:
            result[cls] = {f.decode('utf-8', 'replace') if isinstance(f, bytes) else f: (str(v), d.decode() if isinstance(d, bytes) else d) for (f, d), v in lits.items()}
    print('parsed:', stats)
    json.dump(result, open('/home/z/my-project/work/static-vals.json', 'w'))
    print('classes with recoverable static values:', len(result))

if __name__ == '__main__':
    main()
