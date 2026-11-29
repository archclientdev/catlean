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

public final class EnumHolder62
extends Enum {
    public static final EnumHolder62 MIRROR;
    public static final EnumHolder62 DEFAULT;
    public static final EnumHolder62 BLOOM;
    public static final EnumHolder62 DOUBLE;
    public static final EnumHolder62 CAMOUFLAGE;
    private static final EnumHolder62[] l;
    private static final EnumEntries B;
    private static String[] P;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder62() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder62[] values() {
        return (EnumHolder62[])l.clone();
    }

    public static EnumHolder62 valueOf(String value) {
        return Enum.valueOf(EnumHolder62.class, value);
    }

    @NotNull
    public static EnumEntries L() {
        return B;
    }

    private static final EnumHolder62[] d() {
        EnumHolder62[] h3Array = new EnumHolder62[]{MIRROR, DEFAULT, BLOOM, DOUBLE, CAMOUFLAGE};
        return h3Array;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block12: {
            block11: {
                var9 = KeyCombiner.a(5336241916092207594L, 1075594112006490300L, MethodHandles.lookup().lookupClass()).a(259634142152389L) ^ 7315304073909L;
                if (ReflectionInterop.a("A", (long)-5161671580037879261L, (long)var9) != null) {
                    ReflectionInterop.a("A", (Object)new String[1], (long)-5102293403383301865L, (long)var9);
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
                var5_5 = "\u0012\u008c\u00f9\u00b45v\u0090k\b\u00fa\u009b\u0016\u00c4O\t\u00b5\u00f0\b\u009e\u00d7I\u00f3\u00e2\u0011\u008f\u00f2";
                var7_6 = "\u0012\u008c\u00f9\u00b45v\u0090k\b\u00fa\u009b\u0016\u00c4O\t\u00b5\u00f0\b\u009e\u00d7I\u00f3\u00e2\u0011\u008f\u00f2".length();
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
                    var0_3[var6_4++] = EnumHolder62.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00cd\u0089 3\u00d6b\u0087\f\u0010p\u00dbj\u00bd\u00c9\u00ae\u008c=\u00b0\u009df\u0011]~;\u00d9";
                    var7_6 = "\u00cd\u0089 3\u00d6b\u0087\f\u0010p\u00dbj\u00bd\u00c9\u00ae\u008c=\u00b0\u009df\u0011]~;\u00d9".length();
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
                    var0_3[var6_4++] = EnumHolder62.a(var8_9).intern();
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
        EnumHolder62.MIRROR = new EnumHolder62(var0_3[0], 0);
        EnumHolder62.DEFAULT = new EnumHolder62(var0_3[3], 1);
        EnumHolder62.BLOOM = new EnumHolder62(var0_3[1], WatermarkWidget);
        EnumHolder62.DOUBLE = new EnumHolder62(var0_3[WatermarkWidget], 3);
        EnumHolder62.CAMOUFLAGE = new EnumHolder62(var0_3[4], 4);
        EnumHolder62.l = EnumHolder62.d();
        EnumHolder62.B = EnumEntriesKt.enumEntries((Enum[])EnumHolder62.l);
    }

    public static void J(String[] stringArray) {
        P = stringArray;
    }

    public static String[] S() {
        return P;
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

