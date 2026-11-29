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

public final class EnumHolder115
extends Enum {
    public static final EnumHolder115 CUSTOM;
    public static final EnumHolder115 SYNC;
    public static final EnumHolder115 RGB;
    public static final EnumHolder115 SKY;
    public static final EnumHolder115 LIGHT_RGB;
    private static final EnumHolder115[] K;
    private static final EnumEntries B;
    private static String[] A;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder115() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder115[] values() {
        return (EnumHolder115[])K.clone();
    }

    public static EnumHolder115 valueOf(String value) {
        return Enum.valueOf(EnumHolder115.class, value);
    }

    @NotNull
    public static EnumEntries D() {
        return B;
    }

    private static final EnumHolder115[] b() {
        EnumHolder115[] s3Array = new EnumHolder115[]{CUSTOM, SYNC, RGB, SKY, LIGHT_RGB};
        return s3Array;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block12: {
            block11: {
                var9 = KeyCombiner.a(7865685795574249070L, 2837313508693082052L, MethodHandles.lookup().lookupClass()).a(55241736136645L) ^ 130217592858610L;
                if (ReflectionInterop.a("A", (long)5625118628961184111L, (long)var9) != null) {
                    ReflectionInterop.a("A", (Object)new String[4], (long)5686701818516318277L, (long)var9);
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
                var5_5 = "\u0091\u00f0\u001d\u00daTy9\u0095\b\u001c\u0095\u00af\u00e9\u009e\u00f2\u0007j\b\u0015K_\u00d3\u00c4\u008a\OBFSTR";
                var7_6 = "\u0091\u00f0\u001d\u00daTy9\u0095\b\u001c\u0095\u00af\u00e9\u009e\u00f2\u0007j\b\u0015K_\u00d3\u00c4\u008a\OBFSTR".length();
                var4_7 = 8;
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
                    var0_3[var6_4++] = EnumHolder115.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\r\u00c9\u0089\fwnO\u008e\u0017\u00a1\u007f5z^f\u0090\b\u009a\u00e4J\u00cc\u00d4{\u00fd<";
                    var7_6 = "\r\u00c9\u0089\fwnO\u008e\u0017\u00a1\u007f5z^f\u0090\b\u009a\u00e4J\u00cc\u00d4{\u00fd<".length();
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
                    var0_3[var6_4++] = EnumHolder115.a(var8_9).intern();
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
        EnumHolder115.CUSTOM = new EnumHolder115(var0_3[WatermarkWidget], 0);
        EnumHolder115.SYNC = new EnumHolder115(var0_3[4], 1);
        EnumHolder115.RGB = new EnumHolder115(var0_3[0], WatermarkWidget);
        EnumHolder115.SKY = new EnumHolder115(var0_3[1], 3);
        EnumHolder115.LIGHT_RGB = new EnumHolder115(var0_3[3], 4);
        EnumHolder115.K = EnumHolder115.b();
        EnumHolder115.B = EnumEntriesKt.enumEntries((Enum[])EnumHolder115.K);
    }

    public static void P(String[] stringArray) {
        A = stringArray;
    }

    public static String[] p() {
        return A;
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

