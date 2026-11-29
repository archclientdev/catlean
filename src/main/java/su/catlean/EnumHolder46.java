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

public final class EnumHolder46
extends Enum {
    public static final EnumHolder46 SINGLE;
    public static final EnumHolder46 RGB;
    public static final EnumHolder46 DOUBLE;
    public static final EnumHolder46 DOUBLE_UP;
    public static final EnumHolder46 TV;
    private static final EnumHolder46[] x;
    private static final EnumEntries X;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder46() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder46[] values() {
        return (EnumHolder46[])x.clone();
    }

    public static EnumHolder46 valueOf(String value) {
        return Enum.valueOf(EnumHolder46.class, value);
    }

    @NotNull
    public static EnumEntries V() {
        return X;
    }

    private static final EnumHolder46[] d() {
        EnumHolder46[] f7Array = new EnumHolder46[]{SINGLE, RGB, DOUBLE, DOUBLE_UP, TV};
        return f7Array;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = KeyCombiner.a(9210045599530927351L, 3941916450633359611L, MethodHandles.lookup().lookupClass()).a(256986412902839L) ^ 75352672823757L;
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
                var5_5 = "\u00c0\u00a34\u000b\u0005\u00f5\u008d\u00ca\u0010\u00b6\n\u00faY\u00e5\u00b1\r\u00a0\u00da\u0099\u00ed)\u00a0\u00bfA\u00b8\b\u00fcH\u00a5\u00e8\"\u00e5;t";
                var7_6 = "\u00c0\u00a34\u000b\u0005\u00f5\u008d\u00ca\u0010\u00b6\n\u00faY\u00e5\u00b1\r\u00a0\u00da\u0099\u00ed)\u00a0\u00bfA\u00b8\b\u00fcH\u00a5\u00e8\"\u00e5;t".length();
                var4_7 = 8;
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
                    var0_3[var6_4++] = EnumHolder46.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "|\u0002RjR$\u00c8\u00ec\b\u0006\u00c6Y\u00176\u0006\u00bd\u0091";
                    var7_6 = "|\u0002RjR$\u00c8\u00ec\b\u0006\u00c6Y\u00176\u0006\u00bd\u0091".length();
                    var4_7 = 8;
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
                    var0_3[var6_4++] = EnumHolder46.a(var8_9).intern();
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
        EnumHolder46.SINGLE = new EnumHolder46(var0_3[4], 0);
        EnumHolder46.RGB = new EnumHolder46(var0_3[3], 1);
        EnumHolder46.DOUBLE = new EnumHolder46(var0_3[WatermarkWidget], WatermarkWidget);
        EnumHolder46.DOUBLE_UP = new EnumHolder46(var0_3[1], 3);
        EnumHolder46.TV = new EnumHolder46(var0_3[0], 4);
        EnumHolder46.x = EnumHolder46.d();
        EnumHolder46.X = EnumEntriesKt.enumEntries((Enum[])EnumHolder46.x);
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

