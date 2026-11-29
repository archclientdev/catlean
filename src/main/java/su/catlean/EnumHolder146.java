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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class EnumHolder146
extends Enum {
    public static final EnumHolder146 DEFAULT;
    public static final EnumHolder146 MATRIX;
    public static final EnumHolder146 MATRIX_2;
    public static final EnumHolder146 WATER_BUCKET;
    public static final EnumHolder146 FT_FENCE;
    private static final EnumHolder146[] b;
    private static final EnumEntries G;
    private static int P;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder146() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder146[] values() {
        return (EnumHolder146[])b.clone();
    }

    public static EnumHolder146 valueOf(String value) {
        return Enum.valueOf(EnumHolder146.class, value);
    }

    @NotNull
    public static EnumEntries a() {
        return G;
    }

    private static final EnumHolder146[] y() {
        EnumHolder146[] x8Array = new EnumHolder146[]{DEFAULT, MATRIX, MATRIX_2, WATER_BUCKET, FT_FENCE};
        return x8Array;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block12: {
            block11: {
                var9 = KeyCombiner.a(7178377100586950479L, 4362323857736917188L, MethodHandles.lookup().lookupClass()).a(5555673143034L) ^ 121229984729377L;
                if (ReflectionInterop.a("A", (long)-5632930673797942352L, (long)var9) != false) {
                    ReflectionInterop.a("A", (int)42, (long)-5666600097862941222L, (long)var9);
                }
                var1Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var2_2] = (byte)(var9 << var2_2 * 8 >>> 56);
                }
                var1Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var0_3 = new String[5];
                var6_4 = 0;
                var5_5 = "L\u00aaW\u00a2\u009a^\u001c\u00bb\u0093<)(,\u00b6\u00f4\u00b5\u0010D}u\u0088aR\u00bb\b\u0013\u0084\u00c7|o\u0003\u00b5g\b\u00d6\u00adF\u00cc\u009d_\u00ad\u00bb";
                var7_6 = "L\u00aaW\u00a2\u009a^\u001c\u00bb\u0093<)(,\u00b6\u00f4\u00b5\u0010D}u\u0088aR\u00bb\b\u0013\u0084\u00c7|o\u0003\u00b5g\b\u00d6\u00adF\u00cc\u009d_\u00ad\u00bb".length();
                var4_7 = 16;
                var3_8 = -1;
lbl20:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var3_8;
                    ReflectionUtil156 = var5_5.substring(Internal36, Internal36 + var4_7);
                    EnumHolder136 = -1;
                    break block11;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = EnumHolder146.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00b4\u0012E9\u0097\u00a2r\u0092\u0005\u00d1\u00cb[4\u00c6\u0019\u0082\b\u0013\u00d5`\u008e&x\u0090\u00c9";
                    var7_6 = "\u00b4\u0012E9\u0097\u00a2r\u0092\u0005\u00d1\u00cb[4\u00c6\u0019\u0082\b\u0013\u00d5`\u008e&x\u0090\u00c9".length();
                    var4_7 = 16;
                    var3_8 = -1;
lbl34:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var3_8;
                        ReflectionUtil156 = var5_5.substring(EnumHolder137, EnumHolder137 + var4_7);
                        EnumHolder136 = 0;
                        break block11;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = EnumHolder146.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    break block12;
                    break;
                }
            }
            var8_9 = var1Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        EnumHolder146.DEFAULT = new EnumHolder146(var0_3[WatermarkWidget], 0);
        EnumHolder146.MATRIX = new EnumHolder146(var0_3[4], 1);
        EnumHolder146.MATRIX_2 = new EnumHolder146(var0_3[0], WatermarkWidget);
        EnumHolder146.WATER_BUCKET = new EnumHolder146(var0_3[3], 3);
        EnumHolder146.FT_FENCE = new EnumHolder146(var0_3[1], 4);
        EnumHolder146.b = EnumHolder146.y();
        EnumHolder146.G = EnumEntriesKt.enumEntries((Enum[])EnumHolder146.b);
    }

    public static void k(int n10) {
        P = n10;
    }

    public static int A() {
        return P;
    }

    public static int i() {
        int n10 = EnumHolder146.A();
        try {
            if (n10 == 0) {
                return 99;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder146.a(numberFormatException);
        }
        return 0;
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
}

