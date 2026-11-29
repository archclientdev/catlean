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

public final class D5B7U
extends Enum {
    public static final D5B7U NONE;
    public static final D5B7U RANDOM;
    public static final D5B7U ROAMING;
    public static final D5B7U SINE;
    public static final D5B7U DRUNK_SINE;
    private static final D5B7U[] J;
    private static final EnumEntries M;
    private static String V;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private D5B7U() {
        void var2_-1;
        void var1_-1;
    }

    public static D5B7U[] values() {
        return (D5B7U[])J.clone();
    }

    public static D5B7U valueOf(String value) {
        return Enum.valueOf(D5B7U.class, value);
    }

    @NotNull
    public static EnumEntries Z() {
        return M;
    }

    private static final D5B7U[] v() {
        D5B7U[] z4Array = new D5B7U[]{NONE, RANDOM, ROAMING, SINE, DRUNK_SINE};
        return z4Array;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block12: {
            block11: {
                var9 = KeyCombiner.a(3850696354058517338L, 4176697140059882680L, MethodHandles.lookup().lookupClass()).a(142027017309628L) ^ 25977306745150L;
                if (ReflectionInterop.a("A", (long)-3906255503003690433L, (long)var9) != null) {
                    ReflectionInterop.a("A", "D5B7U", (long)-3937660771564903643L, (long)var9);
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
                var5_5 = "(\u00dd}\u00fbb\u0019aA\u0010\u001e\u00f1\u00e4\u0090C\u00ca\u0014\u0087\u007f\u00aeS'[\u0083\u008a\u00bb\by\u009e\u0089\u0085\u00d5a\u0001\u00cc";
                var7_6 = "(\u00dd}\u00fbb\u0019aA\u0010\u001e\u00f1\u00e4\u0090C\u00ca\u0014\u0087\u007f\u00aeS'[\u0083\u008a\u00bb\by\u009e\u0089\u0085\u00d5a\u0001\u00cc".length();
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
                    var0_3[var6_4++] = D5B7U.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00a5k\u00f3\u008a\u00dd\u000b\u00a7\u0080\b\u00f7Z,)\u00d6\u00da\"\u00c3";
                    var7_6 = "\u00a5k\u00f3\u008a\u00dd\u000b\u00a7\u0080\b\u00f7Z,)\u00d6\u00da\"\u00c3".length();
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
                    var0_3[var6_4++] = D5B7U.a(var8_9).intern();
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
        D5B7U.NONE = new D5B7U(var0_3[0], 0);
        D5B7U.RANDOM = new D5B7U(var0_3[4], 1);
        D5B7U.ROAMING = new D5B7U(var0_3[WatermarkWidget], WatermarkWidget);
        D5B7U.SINE = new D5B7U(var0_3[3], 3);
        D5B7U.DRUNK_SINE = new D5B7U(var0_3[1], 4);
        D5B7U.J = D5B7U.v();
        D5B7U.M = EnumEntriesKt.enumEntries((Enum[])D5B7U.J);
    }

    public static void L(String string) {
        V = string;
    }

    public static String t() {
        return V;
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

