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
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil80;
import su.catlean.KeyCombiner;
import su.catlean.Category;
import su.catlean.CategoryRegistry;

public final class ReflectionUtil129 {
    @NotNull
    private static final ReflectionUtil80 Z;
    @NotNull
    private static final ReflectionUtil80 x;
    @NotNull
    private static final ReflectionUtil80 n;
    @NotNull
    private static final ReflectionUtil80 t;

    @NotNull
    public static final ReflectionUtil80 w() {
        return Z;
    }

    @NotNull
    public static final ReflectionUtil80 Z() {
        return x;
    }

    @NotNull
    public static final ReflectionUtil80 X() {
        return n;
    }

    @NotNull
    public static final ReflectionUtil80 u() {
        return t;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = KeyCombiner.a(7886132952299917250L, 282907018678060598L, MethodHandles.lookup().lookupClass()).a(231283777902113L) ^ 64309936609633L;
                var11Fixall = var9 ^ 100647578417037L;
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
                var0_4 = new String[4];
                var6_5 = 0;
                var5_6 = "\u00a8U;\\\u0018\u0084\u00a0+\b&\u00d8\u0006\u0087\u00c6Iv\u00fc";
                var7_7 = "\u00a8U;\\\u0018\u0084\u00a0+\b&\u00d8\u0006\u0087\u00c6Iv\u00fc".length();
                var4_8 = 8;
                var3_9 = -1;
lbl20:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var3_9;
                    ReflectionUtil156 = var5_6.substring(Internal36, Internal36 + var4_8);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    var0_4[var6_5++] = ReflectionUtil129.a(var8_10).intern();
                    if ((var3_9 += var4_8) < var7_7) {
                        var4_8 = var5_6.charAt(var3_9);
                        ** continue;
                    }
                    var5_6 = "\u00eaE+\u0017[\u00e5\u0095[D\u00e2J\u0019\u009e\u00ef\u00f7\\\b\u0012i\u001f\u0006l\u00d3\u00c6J";
                    var7_7 = "\u00eaE+\u0017[\u00e5\u0095[D\u00e2J\u0019\u009e\u00ef\u00f7\\\b\u0012i\u001f\u0006l\u00d3\u00c6J".length();
                    var4_8 = 16;
                    var3_9 = -1;
lbl34:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var3_9;
                        ReflectionUtil156 = var5_6.substring(EnumHolder137, EnumHolder137 + var4_8);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    var0_4[var6_5++] = ReflectionUtil129.a(var8_10).intern();
                    if ((var3_9 += var4_8) < var7_7) {
                        var4_8 = var5_6.charAt(var3_9);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_10 = var1_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
            switch (EnumHolder136) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl51:
                // 1 sources

                ** continue;
            }
        }
        var13_11 = new Category[]{CategoryRegistry.Q(), CategoryRegistry.w(), CategoryRegistry.N()};
        ReflectionUtil129.Z = new ReflectionUtil80(var0_4[1], CollectionsKt.arrayListOf(var13_11), var11Fixall);
        var13_11 = new Category[]{CategoryRegistry.E(), CategoryRegistry.c()};
        ReflectionUtil129.x = new ReflectionUtil80(var0_4[WatermarkWidget], CollectionsKt.arrayListOf(var13_11), var11Fixall);
        var13_11 = new Category[]{CategoryRegistry.g(), CategoryRegistry.W()};
        ReflectionUtil129.n = new ReflectionUtil80(var0_4[0], CollectionsKt.arrayListOf(var13_11), var11Fixall);
        var13_11 = new Category[]{CategoryRegistry.m(), CategoryRegistry.b(), CategoryRegistry.e(), CategoryRegistry.V()};
        ReflectionUtil129.t = new ReflectionUtil80(var0_4[3], CollectionsKt.arrayListOf(var13_11), var11Fixall);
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

