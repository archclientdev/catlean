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

public final class EnumHolder06
extends Enum {
    public static final EnumHolder06 NORMAL;
    public static final EnumHolder06 STRICT;
    public static final EnumHolder06 OLD;
    public static final EnumHolder06 NEW;
    private static final EnumHolder06[] H;
    private static final EnumEntries V;
    private static String K;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder06() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder06[] values() {
        return (EnumHolder06[])H.clone();
    }

    public static EnumHolder06 valueOf(String value) {
        return Enum.valueOf(EnumHolder06.class, value);
    }

    @NotNull
    public static EnumEntries h() {
        return V;
    }

    private static final EnumHolder06[] f() {
        EnumHolder06[] afArray = new EnumHolder06[]{NORMAL, STRICT, OLD, NEW};
        return afArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block12: {
            block11: {
                var9 = KeyCombiner.a(6621719115570244433L, 5276186260065760494L, MethodHandles.lookup().lookupClass()).a(138381320077755L) ^ 12285980781663L;
                if (ReflectionInterop.a("A", (long)8036741508600789799L, (long)var9) != null) {
                    ReflectionInterop.a("A", "cAZ0zb", (long)8049175572039710148L, (long)var9);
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
                var5_5 = "\f\u000e\u008d\u00e7\u00c5\u00dfZ\u00f8\b\u008f\u0080\u0084\u009d$\u0082D\u0086";
                var7_6 = "\f\u000e\u008d\u00e7\u00c5\u00dfZ\u00f8\b\u008f\u0080\u0084\u009d$\u0082D\u0086".length();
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
                    var0_3[var6_4++] = EnumHolder06.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u0095E\u0093\u0002e\u008d\u00d1-\b\u00ff\u00eb\u00b8i\u0005F\u008c\u00ee";
                    var7_6 = "\u0095E\u0093\u0002e\u008d\u00d1-\b\u00ff\u00eb\u00b8i\u0005F\u008c\u00ee".length();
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
                    var0_3[var6_4++] = EnumHolder06.a(var8_9).intern();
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
        EnumHolder06.NORMAL = new EnumHolder06(var0_3[WatermarkWidget], 0);
        EnumHolder06.STRICT = new EnumHolder06(var0_3[1], 1);
        EnumHolder06.OLD = new EnumHolder06(var0_3[3], WatermarkWidget);
        EnumHolder06.NEW = new EnumHolder06(var0_3[0], 3);
        EnumHolder06.H = EnumHolder06.f();
        EnumHolder06.V = EnumEntriesKt.enumEntries((Enum[])EnumHolder06.H);
    }

    public static void K(String string) {
        K = string;
    }

    public static String P() {
        return K;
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

