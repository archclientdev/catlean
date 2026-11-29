/*
 * CatLean — open-source Minecraft 1.21.11 client (deobfuscated reconstruction)
 * https://github.com/archclientdev/catlean
 * Copyright (C) 2026 archclientdev
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Decompiled with CFR 0.152 from catlean_1.21.11-v0.1.2; obfuscated class
 * names have been restored to readable names (see docs/CLASS-MAPPING.md).
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <https://www.gnu.org/licenses/>.
 */
package su.catlean;

import java.awt.Font;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.CatLean;
import su.catlean.LambdaFn10;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil61 {
    public static LambdaFn10 t;
    public static LambdaFn10 T;
    public static LambdaFn10 o;
    public static LambdaFn10 j;
    public static LambdaFn10 i;
    public static LambdaFn10 d;
    public static LambdaFn10 U;
    public static LambdaFn10 e;
    public static LambdaFn10 m;
    public static LambdaFn10 K;
    @NotNull
    private static final List l;
    private static ModuleBase[] X;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map f;

    @NotNull
    public static final LambdaFn10 D(long l10) {
        l10 = a ^ l10;
        try {
            LambdaFn10 fc2 = t;
            if (fc2 != null) {
                return fc2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil61.a("i", (int)19732, (long)(0x4033ABA91E468862L ^ l10))));
        return null;
    }

    public static final void V(@NotNull LambdaFn10 fc2, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(fc2, (String)((Object)ReflectionUtil61.a("i", (int)15001, (long)(0x6097C5F300ED593EL ^ a10))));
        t = fc2;
    }

    @NotNull
    public static final LambdaFn10 C(long l10) {
        l10 = a ^ l10;
        try {
            LambdaFn10 fc2 = T;
            if (fc2 != null) {
                return fc2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil61.a("i", (int)31688, (long)(0x496DA31C04991E35L ^ l10))));
        return null;
    }

    public static final void f(int a10, int a11, @NotNull LambdaFn10 fc2, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(fc2, (String)((Object)ReflectionUtil61.a("i", (int)15001, (long)(0x6097E378FA5A12FDL ^ l10))));
        T = fc2;
    }

    @NotNull
    public static final LambdaFn10 K(char c10, char c11, int n10) {
        long l10 = ((long)c10 << 48 | (long)c11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
        try {
            LambdaFn10 fc2 = o;
            if (fc2 != null) {
                return fc2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil61.a("i", (int)3518, (long)(0x699294881BA9B8C6L ^ l10))));
        return null;
    }

    public static final void U(@NotNull LambdaFn10 fc2, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(fc2, (String)((Object)ReflectionUtil61.a("i", (int)15001, (long)(0x6097EDBCDB6838D4L ^ a10))));
        o = fc2;
    }

    @NotNull
    public static final LambdaFn10 X(long l10) {
        l10 = a ^ l10;
        try {
            LambdaFn10 fc2 = j;
            if (fc2 != null) {
                return fc2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil61.a("i", (int)2379, (long)(0x751F3F0736A63C4L ^ l10))));
        return null;
    }

    public static final void C(@NotNull LambdaFn10 fc2, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(fc2, (String)((Object)ReflectionUtil61.a("i", (int)15001, (long)(0x6097ACD98A69E86DL ^ a10))));
        j = fc2;
    }

    @NotNull
    public static final LambdaFn10 H(int n10, int n11, char c10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ a;
        try {
            LambdaFn10 fc2 = i;
            if (fc2 != null) {
                return fc2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil61.a("i", (int)18467, (long)(0x7C1868FD7B02546EL ^ l10))));
        return null;
    }

    public static final void c(@NotNull LambdaFn10 fc2, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(fc2, (String)((Object)ReflectionUtil61.a("i", (int)29991, (long)(0x491B594716FE4BL ^ a10))));
        i = fc2;
    }

    @NotNull
    public static final LambdaFn10 R(long l10) {
        l10 = a ^ l10;
        try {
            LambdaFn10 fc2 = d;
            if (fc2 != null) {
                return fc2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil61.a("i", (int)9413, (long)(0x79AEADE8B05D5E6FL ^ l10))));
        return null;
    }

    public static final void L(long a10, @NotNull LambdaFn10 fc2) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(fc2, (String)((Object)ReflectionUtil61.a("i", (int)15001, (long)(0x6097FA7D847ADFE0L ^ a10))));
        d = fc2;
    }

    @NotNull
    public static final LambdaFn10 Y(long l10) {
        l10 = a ^ l10;
        try {
            LambdaFn10 fc2 = U;
            if (fc2 != null) {
                return fc2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil61.a("i", (int)5237, (long)(0x4EA45131423959AL ^ l10))));
        return null;
    }

    public static final void M(@NotNull LambdaFn10 fc2, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(fc2, (String)((Object)ReflectionUtil61.a("i", (int)15001, (long)(0x6097907710F9C3E4L ^ a10))));
        U = fc2;
    }

    @NotNull
    public static final LambdaFn10 E(long l10) {
        l10 = a ^ l10;
        try {
            LambdaFn10 fc2 = e;
            if (fc2 != null) {
                return fc2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil61.a("i", (int)28354, (long)(0x43C35DF6C7B252D1L ^ l10))));
        return null;
    }

    public static final void z(long a10, @NotNull LambdaFn10 fc2) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(fc2, (String)((Object)ReflectionUtil61.a("i", (int)15001, (long)(0x6097C73935CBCD53L ^ a10))));
        e = fc2;
    }

    @NotNull
    public static final LambdaFn10 b(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ a;
        try {
            LambdaFn10 fc2 = m;
            if (fc2 != null) {
                return fc2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil61.a("i", (int)29720, (long)(0x3ECFB1F83050736BL ^ l10))));
        return null;
    }

    public static final void D(@NotNull LambdaFn10 fc2, long a10, int a11) {
        long l10 = (a10 << 32 | (long)a11 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(fc2, (String)((Object)ReflectionUtil61.a("i", (int)15001, (long)(0x60979B2D9AD441E6L ^ l10))));
        m = fc2;
    }

    @NotNull
    public static final LambdaFn10 V(long l10) {
        l10 = a ^ l10;
        try {
            LambdaFn10 fc2 = K;
            if (fc2 != null) {
                return fc2;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Intrinsics.throwUninitializedPropertyAccessException((String)((Object)ReflectionUtil61.a("i", (int)10111, (long)(0x80FAAE7BECE638L ^ l10))));
        return null;
    }

    public static final void o(@NotNull LambdaFn10 fc2, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(fc2, (String)((Object)ReflectionUtil61.a("i", (int)15001, (long)(0x6097E07382F15DEFL ^ a10))));
        K = fc2;
    }

    @NotNull
    public static final List o() {
        return l;
    }

    @NotNull
    public static final Font H(float size, @NotNull String name, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(name, (String)((Object)ReflectionUtil61.a("i", (int)13049, (long)(0xFD727C1B215734L ^ a10))));
        Font font = Font.createFont(0, Objects.requireNonNull(CatLean.class.getClassLoader().getResourceAsStream((String)((Object)ReflectionUtil61.a("i", (int)31340, (long)(0x7893EA37C4A71FA0L ^ a10))) + name + (String)((Object)ReflectionUtil61.a("i", (int)22807, (long)(0x7E77580EB0073CD0L ^ a10)))))).deriveFont(0, size);
        Intrinsics.checkNotNullExpressionValue(font, (String)((Object)ReflectionUtil61.a("i", (int)3976, (long)(0x56CC7B34F8A5EA49L ^ a10))));
        return font;
    }

    @NotNull
    public static final LambdaFn10 w(byte a10, int a11, float size, @NotNull String name, int a12) {
        long l10;
        long l11 = l10 = ((long)a10 << 56 | (long)a11 << 32 >>> 8 | (long)a12 << 40 >>> 40) ^ a;
        long l12 = l11 ^ 0x45C3B20BE7D4L;
        long l13 = l11 ^ 0x7AFF37BF3438L;
        Intrinsics.checkNotNullParameter(name, (String)((Object)ReflectionUtil61.a("i", (int)25431, (long)(0x75C69A39E7B4A253L ^ l10))));
        LambdaFn10 fc2 = new LambdaFn10(ReflectionUtil61.H(size, name, l13), ReflectionUtil61.H(size, (String)((Object)ReflectionUtil61.a("i", (int)31564, (long)(0x1F4EE98D13B2BA54L ^ l10))), l13), l12, size);
        l.add(fc2);
        return fc2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ReflectionUtil61.a = KeyCombiner.a(2470574114470096938L, 8779376643204672946L, MethodHandles.lookup().lookupClass()).a(159931241314250L);
                var9 = ReflectionUtil61.a ^ 55400551940892L;
                ReflectionUtil61.f = new HashMap<K, V>(13);
                ReflectionInterop.a("A", (Object)new ModuleBase[5], (long)-7889892635710945788L, (long)var9);
                var0Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[18];
                var5_4 = 0;
                var4_5 = "\u0096-\u00b3\u008b\u00a07G\u00c9j<\u00e2\u00e8\u00ab\u00a1<\u008c\u0010\u0088\u00af\u0006S\u000fk@\u0093\"\u00ec\u00c95P\u00d56\u001e\u0010I\u00cd\u00c0h\u00cb\u00f2j\u00d2\u00e8\u00db\u0088\u00e0\u00a6\u00ae\u00a1\u00ff(#\u00aa\u00f1}j\n\u00f4\n\u00fb\u00d0\u00d6\u000b\u00a7\u00a3\"\u00fa\u00a2qB5\u00f6\u000e\u00b5\u00f1(\u00e2\u0098\u0080B\u00f8*;%-k\"\u001eI\u00cd\u0001\u0010\u00ff\u00db\u009b\u00a7\u0096\u00a1d\u00c6\u00e4\u00ads\u00f0\u0080x\u0013Q\u0010>\"\u00bb\u0082\u0083\u00ff\nk\u00ac\u00b3Z\u00b8s\u00bc\u0091\u00a0\u0010\u009a2-\u009dc\u00980fa*\u008c\u00c9\u00c8\u0011b\u0089\u0010\u0087\u007f\u0091\u00b8\u000fc9\u00ec\u00dc\b5\u00e9\u00d5C\u00a7\u00f3\u0010\u001fB\u00e4\u00e5\fX.\u00ed\u00c6N\u00d2T\u00c0\u00a5\u00ded\u0010\u00d6$a\u0012\u00e3l\u001a\rQ\u009c\u00be\u00bc\u00a8\u00f3\u00d0=\u0010\u00f8\u00e7\u0085\u00d7m\u0094\u00e3\u00a8,\u00e3\u00edZ\u0098\u00e6\u00e7$\u0010\u00f05\u000f\u000f\u00ff\u00b5l\u00a4\u00fa\u00d8\u0093l\u00c2iR\u0013\u0010AI\"\u009e\u00ad\u00b0.\u00f0\u008fZ&\u00bd\u00d1\u00d7@s\u0010\u00bby\u00f5\u00a74\u00a0\u00feA\u008b\u00dd*\bw\u0003\u00b4\u00b8 \u009b\u00b1\u001e\u0017\u00b1\u0097\u00bfq\u00c6\\E\u0016\u00c6\u00b4Q\u0089\u00c5\u00baC\u0003\u00afY\u009e\u000f\u00ba(\u00ce(u\u00a2\u00e4l\u0010wb\u0086\u00dd$\u00ee\u00d4\u008a\u000b\u009b\u0083j\\\u0098\u008e\u00f1";
                var6_6 = "\u0096-\u00b3\u008b\u00a07G\u00c9j<\u00e2\u00e8\u00ab\u00a1<\u008c\u0010\u0088\u00af\u0006S\u000fk@\u0093\"\u00ec\u00c95P\u00d56\u001e\u0010I\u00cd\u00c0h\u00cb\u00f2j\u00d2\u00e8\u00db\u0088\u00e0\u00a6\u00ae\u00a1\u00ff(#\u00aa\u00f1}j\n\u00f4\n\u00fb\u00d0\u00d6\u000b\u00a7\u00a3\"\u00fa\u00a2qB5\u00f6\u000e\u00b5\u00f1(\u00e2\u0098\u0080B\u00f8*;%-k\"\u001eI\u00cd\u0001\u0010\u00ff\u00db\u009b\u00a7\u0096\u00a1d\u00c6\u00e4\u00ads\u00f0\u0080x\u0013Q\u0010>\"\u00bb\u0082\u0083\u00ff\nk\u00ac\u00b3Z\u00b8s\u00bc\u0091\u00a0\u0010\u009a2-\u009dc\u00980fa*\u008c\u00c9\u00c8\u0011b\u0089\u0010\u0087\u007f\u0091\u00b8\u000fc9\u00ec\u00dc\b5\u00e9\u00d5C\u00a7\u00f3\u0010\u001fB\u00e4\u00e5\fX.\u00ed\u00c6N\u00d2T\u00c0\u00a5\u00ded\u0010\u00d6$a\u0012\u00e3l\u001a\rQ\u009c\u00be\u00bc\u00a8\u00f3\u00d0=\u0010\u00f8\u00e7\u0085\u00d7m\u0094\u00e3\u00a8,\u00e3\u00edZ\u0098\u00e6\u00e7$\u0010\u00f05\u000f\u000f\u00ff\u00b5l\u00a4\u00fa\u00d8\u0093l\u00c2iR\u0013\u0010AI\"\u009e\u00ad\u00b0.\u00f0\u008fZ&\u00bd\u00d1\u00d7@s\u0010\u00bby\u00f5\u00a74\u00a0\u00feA\u008b\u00dd*\bw\u0003\u00b4\u00b8 \u009b\u00b1\u001e\u0017\u00b1\u0097\u00bfq\u00c6\\E\u0016\u00c6\u00b4Q\u0089\u00c5\u00baC\u0003\u00afY\u009e\u000f\u00ba(\u00ce(u\u00a2\u00e4l\u0010wb\u0086\u00dd$\u00ee\u00d4\u008a\u000b\u009b\u0083j\\\u0098\u008e\u00f1".length();
                var3_7 = 16;
                var2_8 = -1;
lbl21:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_8;
                    ReflectionUtil156 = var4_5.substring(Internal36, Internal36 + var3_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = ReflectionUtil61.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "7\u0093`\u00c9\u00c4\u0005\u001f#\u00ac\u00e2FCh\u00fb\u00ed\u009e\u0010$\u0016\u00a8\u00d1b|\u00d5q\u00d2\u00c9\u00e9/\u0084\u00aa\u00e4\u0006";
                    var6_6 = "7\u0093`\u00c9\u00c4\u0005\u001f#\u00ac\u00e2FCh\u00fb\u00ed\u009e\u0010$\u0016\u00a8\u00d1b|\u00d5q\u00d2\u00c9\u00e9/\u0084\u00aa\u00e4\u0006".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl35:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_8;
                        ReflectionUtil156 = var4_5.substring(EnumHolder137, EnumHolder137 + var3_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl40:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = ReflectionUtil61.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
            switch (EnumHolder136) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl52:
                // 1 sources

                ** continue;
            }
        }
        ReflectionUtil61.b = var7_3;
        ReflectionUtil61.c = new String[18];
        ReflectionUtil61.l = new ArrayList<E>();
    }

    public static void C(ModuleBase[] k9Array) {
        X = k9Array;
    }

    public static ModuleBase[] L() {
        return X;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
        int n10 = 0;
        int n11 = byArray.length;
        char[] cArray = new char[n11];
        for (int i10 = 0; i10 < n11; ++i10) {
            char c10;
            int n12 = 0xFF & byArray[i10];
            if (n12 < 192) {
                cArray[n10++] = (char)n12;
                continue;
            }
            if (n12 < 224) {
                c10 = (char)((char)(n12 & 0x1F) << 6);
                n12 = byArray[++i10];
                c10 = (char)(c10 | (char)(n12 & 0x3F));
                cArray[n10++] = c10;
                continue;
            }
            if (i10 >= n11 - WatermarkWidget) continue;
            c10 = (char)((char)(n12 & 0xF) << 12);
            n12 = byArray[++i10];
            c10 = (char)(c10 | (char)(n12 & 0x3F) << 6);
            n12 = byArray[++i10];
            c10 = (char)(c10 | (char)(n12 & 0x3F));
            cArray[n10++] = c10;
        }
        return new String(cArray, 0, n10);
    }

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5049;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil61", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = b[n11].getBytes("ISO-8859-1");
            ReflectionUtil61.c[n11] = ReflectionUtil61.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil61.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ReflectionUtil61" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil61.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

