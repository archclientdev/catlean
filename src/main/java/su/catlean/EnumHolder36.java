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

public final class EnumHolder36
extends Enum {
    public static final EnumHolder36 Off;
    public static final EnumHolder36 Old;
    public static final EnumHolder36 New;
    public static final EnumHolder36 Motion;
    private static final EnumHolder36[] h;
    private static final EnumEntries V;
    private static String[] z;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder36() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder36[] values() {
        return (EnumHolder36[])h.clone();
    }

    public static EnumHolder36 valueOf(String value) {
        return Enum.valueOf(EnumHolder36.class, value);
    }

    @NotNull
    public static EnumEntries O() {
        return V;
    }

    private static final EnumHolder36[] x() {
        EnumHolder36[] e_Array = new EnumHolder36[]{Off, Old, New, Motion};
        return e_Array;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block12: {
            block11: {
                var9 = KeyCombiner.a(3200446243263783657L, 1601275690748393411L, MethodHandles.lookup().lookupClass()).a(146455325714235L) ^ 97445460434363L;
                if (ReflectionInterop.a("A", (long)2563227989277651755L, (long)var9) == null) {
                    ReflectionInterop.a("A", (Object)new String[3], (long)2594034964556942715L, (long)var9);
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
                var5_5 = "\u00d2D\u00da\u00b7\u00c2x\u00e3\u00df\b\u00d4\u008f_\u00df\u00c1\u0088]\u00cf";
                var7_6 = "\u00d2D\u00da\u00b7\u00c2x\u00e3\u00df\b\u00d4\u008f_\u00df\u00c1\u0088]\u00cf".length();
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
                    var0_3[var6_4++] = EnumHolder36.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u0096.\u00e8GR\u001cx\u00bc\b\u00dd\u000e\u00e9z\u00e8\n\u0014\u00d1";
                    var7_6 = "\u0096.\u00e8GR\u001cx\u00bc\b\u00dd\u000e\u00e9z\u00e8\n\u0014\u00d1".length();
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
                    var0_3[var6_4++] = EnumHolder36.a(var8_9).intern();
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
        EnumHolder36.Off = new EnumHolder36(var0_3[0], 0);
        EnumHolder36.Old = new EnumHolder36(var0_3[1], 1);
        EnumHolder36.New = new EnumHolder36(var0_3[WatermarkWidget], WatermarkWidget);
        EnumHolder36.Motion = new EnumHolder36(var0_3[3], 3);
        EnumHolder36.h = EnumHolder36.x();
        EnumHolder36.V = EnumEntriesKt.enumEntries((Enum[])EnumHolder36.h);
    }

    public static void b(String[] stringArray) {
        z = stringArray;
    }

    public static String[] P() {
        return z;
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

