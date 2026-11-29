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

import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Category;
import su.catlean.ReflectionInterop;

public final class CategoryRegistry {
    @NotNull
    private static final Category U;
    @NotNull
    private static final Category l;
    @NotNull
    private static final Category L;
    @NotNull
    private static final Category S;
    @NotNull
    private static final Category k;
    @NotNull
    private static final Category m;
    @NotNull
    private static final Category q;
    @NotNull
    private static final Category B;
    @NotNull
    private static final Category b;
    @NotNull
    private static final Category T;
    @NotNull
    private static final Category s;
    private static ModuleBase[] i;

    @NotNull
    public static final Category N() {
        return U;
    }

    @NotNull
    public static final Category Q() {
        return l;
    }

    @NotNull
    public static final Category w() {
        return L;
    }

    @NotNull
    public static final Category E() {
        return S;
    }

    @NotNull
    public static final Category c() {
        return k;
    }

    @NotNull
    public static final Category g() {
        return m;
    }

    @NotNull
    public static final Category W() {
        return q;
    }

    @NotNull
    public static final Category m() {
        return B;
    }

    @NotNull
    public static final Category b() {
        return b;
    }

    @NotNull
    public static final Category e() {
        return T;
    }

    @NotNull
    public static final Category V() {
        return s;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block12: {
            block11: {
                var9 = KeyCombiner.a(2390329529922926075L, 2639089597173665018L, MethodHandles.lookup().lookupClass()).a(14429222964460L) ^ 60573771367167L;
                var11Fixall = var9 ^ 122158023268560L;
                if (ReflectionInterop.a("A", (long)1654306958297405514L, (long)var9) == null) {
                    ReflectionInterop.a("A", (Object)new ModuleBase[4], (long)1587135570167063523L, (long)var9);
                }
                var1_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var2_3 = 1; var2_3 < 8; ++var2_3) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var2_3] = (byte)(var9 << var2_3 * 8 >>> 56);
                }
                var1_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var0_4 = new String[11];
                var6_5 = 0;
                var5_6 = "\u00f0\u00b0\u00da\u00a9\u0093\u0098\u009f\u009cn\u00b5\u00eey\u00b0\u009d\u00fb\u00fd\b\u0090i\u00dc\u00c3uX\u00c4~\b\u0005\u0091\u00fe\u0010\u00e2\u00d9\u00b6J\b\u00b28(\u00abi\u0092e+\b\u00beV\u00f3\u008a\u00c9Ifd\b\u00d1\u00e8 $\u00d1\u00e8\u00f0\u000e\b\u00821\u00bb\u00d6\u00d8\u0011K?\b|u\t\u0017x\u009a\u00a3\u0097\bn\u0011E\u00ea\u0013\u0015\u00a9\u0004";
                var7_7 = "\u00f0\u00b0\u00da\u00a9\u0093\u0098\u009f\u009cn\u00b5\u00eey\u00b0\u009d\u00fb\u00fd\b\u0090i\u00dc\u00c3uX\u00c4~\b\u0005\u0091\u00fe\u0010\u00e2\u00d9\u00b6J\b\u00b28(\u00abi\u0092e+\b\u00beV\u00f3\u008a\u00c9Ifd\b\u00d1\u00e8 $\u00d1\u00e8\u00f0\u000e\b\u00821\u00bb\u00d6\u00d8\u0011K?\b|u\t\u0017x\u009a\u00a3\u0097\bn\u0011E\u00ea\u0013\u0015\u00a9\u0004".length();
                var4_8 = 16;
                var3_9 = -1;
lbl22:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var3_9;
                    ReflectionUtil156 = var5_6.substring(Internal36, Internal36 + var4_8);
                    EnumHolder136 = -1;
                    break block11;
                    break;
                }
lbl27:
                // 1 sources

                while (true) {
                    var0_4[var6_5++] = CategoryRegistry.a(var8_10).intern();
                    if ((var3_9 += var4_8) < var7_7) {
                        var4_8 = var5_6.charAt(var3_9);
                        ** continue;
                    }
                    var5_6 = "3e\u00d9\u00d2\u00e3\u00ec\u0019\u008f\b\u0001:\u0091s\u00f25\u009c\u009a";
                    var7_7 = "3e\u00d9\u00d2\u00e3\u00ec\u0019\u008f\b\u0001:\u0091s\u00f25\u009c\u009a".length();
                    var4_8 = 8;
                    var3_9 = -1;
lbl36:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var3_9;
                        ReflectionUtil156 = var5_6.substring(EnumHolder137, EnumHolder137 + var4_8);
                        EnumHolder136 = 0;
                        break block11;
                        break;
                    }
                    break;
                }
lbl41:
                // 1 sources

                while (true) {
                    var0_4[var6_5++] = CategoryRegistry.a(var8_10).intern();
                    if ((var3_9 += var4_8) < var7_7) {
                        var4_8 = var5_6.charAt(var3_9);
                        ** continue;
                    }
                    break block12;
                    break;
                }
            }
            var8_10 = var1_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
            switch (EnumHolder136) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl53:
                // 1 sources

                ** continue;
            }
        }
        CategoryRegistry.U = new Category(var0_4[1], var11Fixall);
        CategoryRegistry.l = new Category(var0_4[8], var11Fixall);
        CategoryRegistry.L = new Category(var0_4[5], var11Fixall);
        CategoryRegistry.S = new Category(var0_4[4], var11Fixall);
        CategoryRegistry.k = new Category(var0_4[9], var11Fixall);
        CategoryRegistry.m = new Category(var0_4[0], var11Fixall);
        CategoryRegistry.q = new Category(var0_4[10], var11Fixall);
        CategoryRegistry.B = new Category(var0_4[6], var11Fixall);
        CategoryRegistry.b = new Category(var0_4[3], var11Fixall);
        CategoryRegistry.T = new Category(var0_4[WatermarkWidget], var11Fixall);
        CategoryRegistry.s = new Category(var0_4[7], var11Fixall);
    }

    public static void t(ModuleBase[] k9Array) {
        i = k9Array;
    }

    public static ModuleBase[] C() {
        return i;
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
}

