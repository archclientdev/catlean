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

public final class EnumHolder130
extends Enum {
    public static final EnumHolder130 TIMER;
    public static final EnumHolder130 SOLID;
    public static final EnumHolder130 IGNORE;
    public static final EnumHolder130 FLY;
    private static final EnumHolder130[] F;
    private static final EnumEntries T;
    private static int v;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder130() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder130[] values() {
        return (EnumHolder130[])F.clone();
    }

    public static EnumHolder130 valueOf(String value) {
        return Enum.valueOf(EnumHolder130.class, value);
    }

    @NotNull
    public static EnumEntries f() {
        return T;
    }

    private static final EnumHolder130[] v() {
        EnumHolder130[] ulArray = new EnumHolder130[]{TIMER, SOLID, IGNORE, FLY};
        return ulArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block12: {
            block11: {
                var9 = KeyCombiner.a(1538848973248552523L, 1203575192621302628L, MethodHandles.lookup().lookupClass()).a(252278088116916L) ^ 76842292569264L;
                if (ReflectionInterop.a("A", (long)-8851723366121138572L, (long)var9) != false) {
                    ReflectionInterop.a("A", (int)118, (long)-8810621346529744748L, (long)var9);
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
                var5_5 = "\u00a4\u008aw\u00b0qK\u00e7]\bc\u008f{N\u0002~\u008d\u009f";
                var7_6 = "\u00a4\u008aw\u00b0qK\u00e7]\bc\u008f{N\u0002~\u008d\u009f".length();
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
                    var0_3[var6_4++] = EnumHolder130.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "l]&\u00bd\u007f\u0091\u009e*\b)\u0097\u00b7\u007f\u0010X-c";
                    var7_6 = "l]&\u00bd\u007f\u0091\u009e*\b)\u0097\u00b7\u007f\u0010X-c".length();
                    var4_7 = 8;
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
                    var0_3[var6_4++] = EnumHolder130.a(var8_9).intern();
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
        EnumHolder130.TIMER = new EnumHolder130(var0_3[WatermarkWidget], 0);
        EnumHolder130.SOLID = new EnumHolder130(var0_3[0], 1);
        EnumHolder130.IGNORE = new EnumHolder130(var0_3[1], WatermarkWidget);
        EnumHolder130.FLY = new EnumHolder130(var0_3[3], 3);
        EnumHolder130.F = EnumHolder130.v();
        EnumHolder130.T = EnumEntriesKt.enumEntries((Enum[])EnumHolder130.F);
    }

    public static void M(int n10) {
        v = n10;
    }

    public static int W() {
        return v;
    }

    public static int V() {
        int n10 = EnumHolder130.W();
        try {
            if (n10 == 0) {
                return 1;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder130.a(numberFormatException);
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

