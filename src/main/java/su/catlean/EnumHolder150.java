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

public final class EnumHolder150
extends Enum {
    public static final EnumHolder150 INVENTORY;
    public static final EnumHolder150 ALWAYS;
    public static final EnumHolder150 NOT_IN_INVENTORY;
    public static final EnumHolder150 OFF;
    private static final EnumHolder150[] v;
    private static final EnumEntries l;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder150() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder150[] values() {
        return (EnumHolder150[])v.clone();
    }

    public static EnumHolder150 valueOf(String value) {
        return Enum.valueOf(EnumHolder150.class, value);
    }

    @NotNull
    public static EnumEntries X() {
        return l;
    }

    private static final EnumHolder150[] S() {
        EnumHolder150[] xqArray = new EnumHolder150[]{INVENTORY, ALWAYS, NOT_IN_INVENTORY, OFF};
        return xqArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = KeyCombiner.a(6693477444195867271L, 4417739545745407600L, MethodHandles.lookup().lookupClass()).a(174218159380391L) ^ 22552387796165L;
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
                var5_5 = "\u001d\u007f\u0002\u00a2=\u00ac\u00d4}\u0010\u0093\u00f7\u00f2G\u00c02&\u001b\u00d3\u00e6\u00db\u00b9\u00bfk\u00af\u0095";
                var7_6 = "\u001d\u007f\u0002\u00a2=\u00ac\u00d4}\u0010\u0093\u00f7\u00f2G\u00c02&\u001b\u00d3\u00e6\u00db\u00b9\u00bfk\u00af\u0095".length();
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
                    var0_3[var6_4++] = EnumHolder150.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = ";\u00169T\u00cf\u0080\u0097\u008c\u0018It\u0088\u0095\u00d1\u0087%-\u00fbM0\u00109/\u0092mt\u00ae[\u0007\u00c1\u00eex%";
                    var7_6 = ";\u00169T\u00cf\u0080\u0097\u008c\u0018It\u0088\u0095\u00d1\u0087%-\u00fbM0\u00109/\u0092mt\u00ae[\u0007\u00c1\u00eex%".length();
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
                    var0_3[var6_4++] = EnumHolder150.a(var8_9).intern();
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
        EnumHolder150.INVENTORY = new EnumHolder150(var0_3[1], 0);
        EnumHolder150.ALWAYS = new EnumHolder150(var0_3[WatermarkWidget], 1);
        EnumHolder150.NOT_IN_INVENTORY = new EnumHolder150(var0_3[3], WatermarkWidget);
        EnumHolder150.OFF = new EnumHolder150(var0_3[0], 3);
        EnumHolder150.v = EnumHolder150.S();
        EnumHolder150.l = EnumEntriesKt.enumEntries((Enum[])EnumHolder150.v);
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

