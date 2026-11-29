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

public final class EnumHolder143
extends Enum {
    public static final EnumHolder143 SHADER;
    public static final EnumHolder143 FILL;
    public static final EnumHolder143 LINE;
    public static final EnumHolder143 BOTH;
    public static final EnumHolder143 NONE;
    private static final /* synthetic */ EnumHolder143[] I;
    private static final /* synthetic */ EnumEntries a;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder143() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder143[] values() {
        return (EnumHolder143[])I.clone();
    }

    public static EnumHolder143 valueOf(String value) {
        return Enum.valueOf(EnumHolder143.class, value);
    }

    @NotNull
    public static EnumEntries S() {
        return a;
    }

    private static final /* synthetic */ EnumHolder143[] f() {
        EnumHolder143[] vrArray = new EnumHolder143[]{SHADER, FILL, LINE, BOTH, NONE};
        return vrArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = KeyCombiner.a(7372881351066931844L, 9131554536331404891L, MethodHandles.lookup().lookupClass()).a(141950437198084L) ^ 32116170560679L;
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
                var5_5 = "\u008d\u0093\u00ab\u0014zj\u0001M\by0\u00efl\u000f\u00fcPP\b;D\u00e3\u00b3\u0017\u00f4\u00d5\u00ac";
                var7_6 = "\u008d\u0093\u00ab\u0014zj\u0001M\by0\u00efl\u000f\u00fcPP\b;D\u00e3\u00b3\u0017\u00f4\u00d5\u00ac".length();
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
                    var0_3[var6_4++] = EnumHolder143.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u0097u\b\u00cf\u00cb\u0082\n\u00ac\b\u00de\u00c1\u00b0\u00d5\u00c5\u00ad#\u00af";
                    var7_6 = "\u0097u\b\u00cf\u00cb\u0082\n\u00ac\b\u00de\u00c1\u00b0\u00d5\u00c5\u00ad#\u00af".length();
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
                    var0_3[var6_4++] = EnumHolder143.a(var8_9).intern();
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
        EnumHolder143.SHADER = new EnumHolder143(var0_3[3], 0);
        EnumHolder143.FILL = new EnumHolder143(var0_3[0], 1);
        EnumHolder143.LINE = new EnumHolder143(var0_3[WatermarkWidget], WatermarkWidget);
        EnumHolder143.BOTH = new EnumHolder143(var0_3[1], 3);
        EnumHolder143.NONE = new EnumHolder143(var0_3[4], 4);
        EnumHolder143.I = EnumHolder143.f();
        EnumHolder143.a = EnumEntriesKt.enumEntries((Enum[])EnumHolder143.I);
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

