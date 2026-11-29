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

final class EnumHolder102
extends Enum {
    public static final EnumHolder102 Fade;
    public static final EnumHolder102 CubeOutline;
    public static final EnumHolder102 CubeFill;
    public static final EnumHolder102 CubeBoth;
    public static final EnumHolder102 Shader;
    public static final EnumHolder102 BLOOM;
    private static final EnumHolder102[] d;
    private static final EnumEntries X;
    private static final long a;
    private static final long b;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder102() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder102[] values() {
        return (EnumHolder102[])d.clone();
    }

    public static EnumHolder102 valueOf(String value) {
        return Enum.valueOf(EnumHolder102.class, value);
    }

    @NotNull
    public static EnumEntries K() {
        return X;
    }

    private static final EnumHolder102[] A(long l10) {
        l10 = a ^ l10;
        EnumHolder102[] ptArray = new EnumHolder102[(int)b];
        ptArray[0] = Fade;
        ptArray[1] = CubeOutline;
        ptArray[WatermarkWidget] = CubeFill;
        ptArray[3] = CubeBoth;
        ptArray[4] = Shader;
        ptArray[5] = BLOOM;
        return ptArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    EnumHolder102.a = KeyCombiner.a(6334456270866494196L, 5093226036547240142L, MethodHandles.lookup().lookupClass()).a(198197223167137L);
                    var14 = EnumHolder102.a ^ 124895996593620L;
                    var16Fixall = var14 ^ 104766054672038L;
                    var6_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var14 >>> 56);
                    for (var7_3 = 1; var7_3 < 8; ++var7_3) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var7_3] = (byte)(var14 << var7_3 * 8 >>> 56);
                    }
                    var6_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var5_4 = new String[6];
                    var11_5 = 0;
                    var10_6 = "Gh<\u008ei$w\u00e3\u0086\u00ea\u00f2+\u0016\u001c\u00d0\u008a\b\u00c7\u00c2\u00ccnf\u00b1Q\u00e3\u0010z/\u00dd\u000b\u001b\u00f8\u00a2v\u0095\u00cc\u00e5\u00f1\u00f1\u00e1}\u008b\b\u0006y\u00cc\u00a9\u0084U9)";
                    var12_7 = "Gh<\u008ei$w\u00e3\u0086\u00ea\u00f2+\u0016\u001c\u00d0\u008a\b\u00c7\u00c2\u00ccnf\u00b1Q\u00e3\u0010z/\u00dd\u000b\u001b\u00f8\u00a2v\u0095\u00cc\u00e5\u00f1\u00f1\u00e1}\u008b\b\u0006y\u00cc\u00a9\u0084U9)".length();
                    var9_8 = 16;
                    var8_9 = -1;
lbl21:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var8_9;
                        ReflectionUtil156 = var10_6.substring(Internal36, Internal36 + var9_8);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl26:
                    // 1 sources

                    while (true) {
                        var5_4[var11_5++] = EnumHolder102.a(var13_10).intern();
                        if ((var8_9 += var9_8) < var12_7) {
                            var9_8 = var10_6.charAt(var8_9);
                            ** continue;
                        }
                        var10_6 = "\u00a5\u00a4g\u00c5\u00e1\u008c:\u00e0\u0012m\u0098A\u00b0\u00f5\u00bf\u00c5\b_\u00ec\u00d0\u0093\u00d0\u00bb\\'";
                        var12_7 = "\u00a5\u00a4g\u00c5\u00e1\u008c:\u00e0\u0012m\u0098A\u00b0\u00f5\u00bf\u00c5\b_\u00ec\u00d0\u0093\u00d0\u00bb\\'".length();
                        var9_8 = 16;
                        var8_9 = -1;
lbl35:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var8_9;
                            ReflectionUtil156 = var10_6.substring(EnumHolder137, EnumHolder137 + var9_8);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl40:
                    // 1 sources

                    while (true) {
                        var5_4[var11_5++] = EnumHolder102.a(var13_10).intern();
                        if ((var8_9 += var9_8) < var12_7) {
                            var9_8 = var10_6.charAt(var8_9);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_10 = var6_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var14 >>> 56);
            for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_12] = (byte)(var14 << var1_12 * 8 >>> 56);
            }
            break block14;
lbl64:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_13 = -3859729907882770722L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        ** while (true)
        EnumHolder102.b = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[WatermarkWidget] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
        EnumHolder102.Fade = new EnumHolder102(var5_4[5], 0);
        EnumHolder102.CubeOutline = new EnumHolder102(var5_4[4], 1);
        EnumHolder102.CubeFill = new EnumHolder102(var5_4[0], WatermarkWidget);
        EnumHolder102.CubeBoth = new EnumHolder102(var5_4[WatermarkWidget], 3);
        EnumHolder102.Shader = new EnumHolder102(var5_4[1], 4);
        EnumHolder102.BLOOM = new EnumHolder102(var5_4[3], 5);
        EnumHolder102.d = EnumHolder102.A(var16Fixall);
        EnumHolder102.X = EnumEntriesKt.enumEntries((Enum[])EnumHolder102.d);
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

