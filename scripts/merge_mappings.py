#!/usr/bin/env python3
"""Merge official->intermediary + intermediary->yarn into official->named (with inner-class
inheritance so unnamed inner classes follow their renamed outer), plus an extended
intermediary->named file used to remap the mod jar."""
import sys

def parse_tiny(path):
    lines = open(path, encoding='utf-8').read().split('\n')
    header = lines[0]
    classes, members = {}, []
    cur = None
    for line in lines[1:]:
        if not line:
            continue
        if line.startswith('\t'):
            parts = line.strip().split('\t')
            if len(parts) < 4 or parts[0] not in ('m', 'f'):
                continue
            kind = parts[0]                 # m / f
            desc_a, name_a = parts[1], parts[2]
            name_b = parts[3]
            if cur is not None:
                members.append((cur, kind, desc_a, name_a, name_b))
        else:
            parts = line.split('\t')
            if parts[0] == 'c':
                cur = parts[1]
                classes[cur] = parts[2] if len(parts) > 2 else None
    return header, classes, members

inter_path, yarn_path, merged_out, extended_out = sys.argv[1:5]

ih, iclasses, imembers = parse_tiny(inter_path)
yh, yclasses, ymembers = parse_tiny(yarn_path)

inter_to_off = {v: k for k, v in iclasses.items() if v}

# 1) final intermediary -> final name, with inner-class inheritance
final = {}
for inter in inter_to_off:
    named = yclasses.get(inter)
    if named is not None:
        final[inter] = named
    else:
        idx = inter.find('$')
        if idx > 0:
            outer = inter[:idx]
            suffix = inter[idx:]
            outer_named = yclasses.get(outer)
            if outer_named is not None:
                final[inter] = outer_named + suffix

# yarn member lookup by (class, kind, name)
ym_by_name = {}
for (cls, kind, desc, name, nb) in ymembers:
    ym_by_name.setdefault((cls, kind, name), nb)

# 2) merged official -> named
members_by_off_class = {}
for (cls_off, kind, desc_off, name_off, inter_name) in imembers:
    members_by_off_class.setdefault(cls_off, []).append((kind, desc_off, name_off, inter_name))

with open(merged_out, 'w', encoding='utf-8') as out:
    out.write('tiny\t2\t0\tofficial\tnamed\n')
    for off, inter in iclasses.items():
        if inter is None:
            continue
        out.write('c\t%s\t%s\n' % (off, final.get(inter, inter)))
        for (kind, desc_off, name_off, inter_name) in members_by_off_class.get(off, []):
            if inter_name is None:
                continue
            inter_cls = inter
            ytarget = ym_by_name.get((inter_cls, kind, inter_name))
            out.write('\t%s\t%s\t%s\t%s\n' % (kind, desc_off, name_off, ytarget if ytarget is not None else inter_name))

# 3) extended yarn: intermediary -> named (+ inherited inners)
ymembers_by_cls = {}
for (cls, kind, desc, name, nb) in ymembers:
    ymembers_by_cls.setdefault(cls, []).append((kind, desc, name, nb))

with open(extended_out, 'w', encoding='utf-8') as out2:
    out2.write('tiny\t2\t0\tintermediary\tnamed\n')
    all_classes = set(yclasses.keys()) | set(final.keys())
    for inter in sorted(all_classes):
        target = yclasses.get(inter) or final.get(inter, inter)
        out2.write('c\t%s\t%s\n' % (inter, target))
        for (kind, desc, name, nb) in ymembers_by_cls.get(inter, []):
            out2.write('\t%s\t%s\t%s\t%s\n' % (kind, desc, name, nb))

print('official classes:', len(iclasses), 'inner-inherited:', len(final) - len([1 for k in yclasses if yclasses[k]]),
      'yarn members:', len(ymembers))
