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

import java.io.File;
import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil87 {
    @NotNull
    private static final File a;
    @NotNull
    private static final File U;
    @NotNull
    private static final File w;
    @NotNull
    private static final File[] g;
    private static boolean j;

    @NotNull
    public static final File e() {
        return a;
    }

    @NotNull
    public static final File t() {
        return U;
    }

    @NotNull
    public static final File a() {
        return w;
    }

    @NotNull
    public static final File[] R() {
        return g;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block12: {
            block11: {
                var9 = KeyCombiner.a(3208678644084663413L, 7098539478508821417L, MethodHandles.lookup().lookupClass()).a(243456021978466L) ^ 74316709311547L;
                if (ReflectionInterop.a("A", (long)6065551910983463712L, (long)var9) == false) {
                    ReflectionInterop.a("A", (boolean)true, (long)6096823678793991270L, (long)var9);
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
                var5_5 = "<\u0016\u00c6D\u0004\u00c7\u00ea\u00f7\t\u00efh:\u00e5\u00a06\u007f\u0010e85@\u00c6\u00ea\u00c2/c:,\u0080\u00d0\u000b\u00ec\u0099";
                var7_6 = "<\u0016\u00c6D\u0004\u00c7\u00ea\u00f7\t\u00efh:\u00e5\u00a06\u007f\u0010e85@\u00c6\u00ea\u00c2/c:,\u0080\u00d0\u000b\u00ec\u0099".length();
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
                    var0_3[var6_4++] = ReflectionUtil87.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "P\u0081wQF\u00b1\u008b\u008d\u00f4\u00c49\u00c9\u009ei{%\b}\u00be.\u0011E\u00c57\u00b1";
                    var7_6 = "P\u0081wQF\u00b1\u008b\u008d\u00f4\u00c49\u00c9\u009ei{%\b}\u00be.\u0011E\u00c57\u00b1".length();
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
                    var0_3[var6_4++] = ReflectionUtil87.a(var8_9).intern();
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
        ReflectionUtil87.a = new File(System.getProperty(var0_3[1]) + var0_3[3]);
        ReflectionUtil87.U = new File(ReflectionUtil87.a + var0_3[WatermarkWidget]);
        ReflectionUtil87.w = new File(ReflectionUtil87.a + var0_3[0]);
        var11_10 = new File[]{ReflectionUtil87.a, ReflectionUtil87.U, ReflectionUtil87.w};
        ReflectionUtil87.g = var11_10;
    }

    public static void z(boolean bl2) {
        j = bl2;
    }

    public static boolean P() {
        return j;
    }

    public static boolean o() {
        boolean bl2 = ReflectionUtil87.P();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil87.a(numberFormatException);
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

