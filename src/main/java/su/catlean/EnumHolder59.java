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

final class EnumHolder59
extends Enum {
    public static final EnumHolder59 Vanilla;
    public static final EnumHolder59 Creative;
    public static final EnumHolder59 MATRIX_JUMP;
    public static final EnumHolder59 GRIM_GLIDE;
    private static final EnumHolder59[] q;
    private static final EnumEntries i;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder59() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder59[] values() {
        return (EnumHolder59[])q.clone();
    }

    public static EnumHolder59 valueOf(String value) {
        return Enum.valueOf(EnumHolder59.class, value);
    }

    @NotNull
    public static EnumEntries c() {
        return i;
    }

    private static final EnumHolder59[] A() {
        EnumHolder59[] guArray = new EnumHolder59[]{Vanilla, Creative, MATRIX_JUMP, GRIM_GLIDE};
        return guArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = KeyCombiner.a(6382357869493147838L, 6462362195158151943L, MethodHandles.lookup().lookupClass()).a(139636599401840L) ^ 135300448993800L;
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
                var0_3 = new String[4];
                var6_4 = 0;
                var5_5 = "\u00f7\u0086\u008bw\u000f%\u0003>\n^?H\u00cb\u00b5*Z\u0010\u00e3\u00a9\u00e3\u00f0\u00a3|\u00f0\u00fd\u00e1&\"\r1\u0016\u0001\u00b2";
                var7_6 = "\u00f7\u0086\u008bw\u000f%\u0003>\n^?H\u00cb\u00b5*Z\u0010\u00e3\u00a9\u00e3\u00f0\u00a3|\u00f0\u00fd\u00e1&\"\r1\u0016\u0001\u00b2".length();
                var4_7 = 16;
                var3_8 = -1;
lbl18:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var3_8;
                    ReflectionUtil156 = var5_5.substring(Internal36, Internal36 + var4_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl23:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = EnumHolder59.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00e7\u00a2}\u0011\u0015`V\u00b7'\u00e5\u009bBq\u00b2*\u0001\b/8P\u0007\u0015\u009cX\u0080";
                    var7_6 = "\u00e7\u00a2}\u0011\u0015`V\u00b7'\u00e5\u009bBq\u00b2*\u0001\b/8P\u0007\u0015\u009cX\u0080".length();
                    var4_7 = 16;
                    var3_8 = -1;
lbl32:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var3_8;
                        ReflectionUtil156 = var5_5.substring(EnumHolder137, EnumHolder137 + var4_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl37:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = EnumHolder59.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var1Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
            switch (EnumHolder136) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl49:
                // 1 sources

                ** continue;
            }
        }
        EnumHolder59.Vanilla = new EnumHolder59(var0_3[3], 0);
        EnumHolder59.Creative = new EnumHolder59(var0_3[0], 1);
        EnumHolder59.MATRIX_JUMP = new EnumHolder59(var0_3[1], WatermarkWidget);
        EnumHolder59.GRIM_GLIDE = new EnumHolder59(var0_3[WatermarkWidget], 3);
        EnumHolder59.q = EnumHolder59.A();
        EnumHolder59.i = EnumEntriesKt.enumEntries((Enum[])EnumHolder59.q);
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

