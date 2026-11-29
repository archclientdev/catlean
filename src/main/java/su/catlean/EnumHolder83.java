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

public final class EnumHolder83
extends Enum {
    public static final EnumHolder83 BOX;
    public static final EnumHolder83 OUTLINE;
    public static final EnumHolder83 FRAME;
    public static final EnumHolder83 SHADER;
    public static final EnumHolder83 OFF;
    private static final /* synthetic */ EnumHolder83[] s;
    private static final /* synthetic */ EnumEntries b;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder83() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder83[] values() {
        return (EnumHolder83[])s.clone();
    }

    public static EnumHolder83 valueOf(String value) {
        return Enum.valueOf(EnumHolder83.class, value);
    }

    @NotNull
    public static EnumEntries S() {
        return b;
    }

    private static final /* synthetic */ EnumHolder83[] g() {
        EnumHolder83[] khArray = new EnumHolder83[]{BOX, OUTLINE, FRAME, SHADER, OFF};
        return khArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = KeyCombiner.a(1656774618007861760L, 3125616112541608375L, MethodHandles.lookup().lookupClass()).a(65668004180173L) ^ 23057742455248L;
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
                var5_5 = "\u0089\u001f\u00b0\u009a\u00e36\u00e0\u00d9\b\u00cb\u0019h\u0098\u00df\u00f2-\u00ae\b\u00a3\u00c0|1\u00d9w\u00d6\u001b";
                var7_6 = "\u0089\u001f\u00b0\u009a\u00e36\u00e0\u00d9\b\u00cb\u0019h\u0098\u00df\u00f2-\u00ae\b\u00a3\u00c0|1\u00d9w\u00d6\u001b".length();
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
                    var0_3[var6_4++] = EnumHolder83.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u001fw\u00c9\u008aVy\u00b0\u00f9\b3\u00d6\fO\u00d6\u00b6\u0095\u00a3";
                    var7_6 = "\u001fw\u00c9\u008aVy\u00b0\u00f9\b3\u00d6\fO\u00d6\u00b6\u0095\u00a3".length();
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
                    var0_3[var6_4++] = EnumHolder83.a(var8_9).intern();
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
        EnumHolder83.BOX = new EnumHolder83(var0_3[3], 0);
        EnumHolder83.OUTLINE = new EnumHolder83(var0_3[4], 1);
        EnumHolder83.FRAME = new EnumHolder83(var0_3[1], WatermarkWidget);
        EnumHolder83.SHADER = new EnumHolder83(var0_3[WatermarkWidget], 3);
        EnumHolder83.OFF = new EnumHolder83(var0_3[0], 4);
        EnumHolder83.s = EnumHolder83.g();
        EnumHolder83.b = EnumEntriesKt.enumEntries((Enum[])EnumHolder83.s);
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

