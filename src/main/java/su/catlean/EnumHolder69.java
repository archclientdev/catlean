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

public final class EnumHolder69
extends Enum {
    public static final EnumHolder69 Cancel;
    public static final EnumHolder69 Custom;
    public static final EnumHolder69 OldGrim;
    public static final EnumHolder69 GrimNew;
    private static final EnumHolder69[] Z;
    private static final EnumEntries a;
    private static boolean q;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder69() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder69[] values() {
        return (EnumHolder69[])Z.clone();
    }

    public static EnumHolder69 valueOf(String value) {
        return Enum.valueOf(EnumHolder69.class, value);
    }

    @NotNull
    public static EnumEntries f() {
        return a;
    }

    private static final EnumHolder69[] u() {
        EnumHolder69[] hyArray = new EnumHolder69[]{Cancel, Custom, OldGrim, GrimNew};
        return hyArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block12: {
            block11: {
                var9 = KeyCombiner.a(502613990486979705L, 4103751817210018031L, MethodHandles.lookup().lookupClass()).a(250821416026436L) ^ 13498891314460L;
                if (ReflectionInterop.a("A", (long)-8168754020846793751L, (long)var9) != false) {
                    ReflectionInterop.a("A", (boolean)true, (long)-8154242948582621358L, (long)var9);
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
                var5_5 = "@\u00ab\u00c5\u00c6\u00d0A\u009b\t\b\u00f5\\\u0098XH\u00071V";
                var7_6 = "@\u00ab\u00c5\u00c6\u00d0A\u009b\t\b\u00f5\\\u0098XH\u00071V".length();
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
                    var0_3[var6_4++] = EnumHolder69.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00e5T\u00fc;e\u0003X\u0085\b\u00db\u0011\u0099\u0011kK\u0005\u0017";
                    var7_6 = "\u00e5T\u00fc;e\u0003X\u0085\b\u00db\u0011\u0099\u0011kK\u0005\u0017".length();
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
                    var0_3[var6_4++] = EnumHolder69.a(var8_9).intern();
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
        EnumHolder69.Cancel = new EnumHolder69(var0_3[0], 0);
        EnumHolder69.Custom = new EnumHolder69(var0_3[1], 1);
        EnumHolder69.OldGrim = new EnumHolder69(var0_3[3], WatermarkWidget);
        EnumHolder69.GrimNew = new EnumHolder69(var0_3[WatermarkWidget], 3);
        EnumHolder69.Z = EnumHolder69.u();
        EnumHolder69.a = EnumEntriesKt.enumEntries((Enum[])EnumHolder69.Z);
    }

    public static void V(boolean bl2) {
        q = bl2;
    }

    public static boolean W() {
        return q;
    }

    public static boolean j() {
        boolean bl2 = EnumHolder69.W();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder69.a(numberFormatException);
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

