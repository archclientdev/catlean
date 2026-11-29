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

public final class EnumHolder57
extends Enum {
    public static final EnumHolder57 OFF;
    public static final EnumHolder57 COMETS;
    public static final EnumHolder57 SELECTION;
    public static final EnumHolder57 BLOOM_CIRCLE;
    private static final EnumHolder57[] L;
    private static final EnumEntries Y;
    private static boolean d;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder57() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder57[] values() {
        return (EnumHolder57[])L.clone();
    }

    public static EnumHolder57 valueOf(String value) {
        return Enum.valueOf(EnumHolder57.class, value);
    }

    @NotNull
    public static EnumEntries O() {
        return Y;
    }

    private static final EnumHolder57[] g() {
        EnumHolder57[] grArray = new EnumHolder57[]{OFF, COMETS, SELECTION, BLOOM_CIRCLE};
        return grArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block12: {
            block11: {
                var9 = KeyCombiner.a(5519523256609586721L, 9114147081010019394L, MethodHandles.lookup().lookupClass()).a(9061998332113L) ^ 55484582341381L;
                if (ReflectionInterop.a("A", (long)9104371555537645685L, (long)var9) != false) {
                    ReflectionInterop.a("A", (boolean)true, (long)9087755059462808660L, (long)var9);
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
                var0_3 = new String[4];
                var6_4 = 0;
                var5_5 = "\u00b68J\u00cc\u00cd\u00c2Y2\b/!\u00f7)\u0084 { ";
                var7_6 = "\u00b68J\u00cc\u00cd\u00c2Y2\b/!\u00f7)\u0084 { ".length();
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
                    var0_3[var6_4++] = EnumHolder57.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00be\u00e8\u00b4jc\u00c5+z\u00e6w\u0098J\u00f2,\u00bf\u00ff\u0010\u00d4\u0002Z\u0086\u001fa\u008bBP\u008b\u00809\u00b5\u0091>\u00c7";
                    var7_6 = "\u00be\u00e8\u00b4jc\u00c5+z\u00e6w\u0098J\u00f2,\u00bf\u00ff\u0010\u00d4\u0002Z\u0086\u001fa\u008bBP\u008b\u00809\u00b5\u0091>\u00c7".length();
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
                    var0_3[var6_4++] = EnumHolder57.a(var8_9).intern();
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
        EnumHolder57.OFF = new EnumHolder57(var0_3[0], 0);
        EnumHolder57.COMETS = new EnumHolder57(var0_3[1], 1);
        EnumHolder57.SELECTION = new EnumHolder57(var0_3[WatermarkWidget], WatermarkWidget);
        EnumHolder57.BLOOM_CIRCLE = new EnumHolder57(var0_3[3], 3);
        EnumHolder57.L = EnumHolder57.g();
        EnumHolder57.Y = EnumEntriesKt.enumEntries((Enum[])EnumHolder57.L);
    }

    public static void e(boolean bl2) {
        d = bl2;
    }

    public static boolean I() {
        return d;
    }

    public static boolean y() {
        boolean bl2 = EnumHolder57.I();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder57.a(numberFormatException);
        }
        return false;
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

