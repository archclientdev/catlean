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

public final class EnumHolder13
extends Enum {
    public static final EnumHolder13 CENTER;
    public static final EnumHolder13 EYES;
    public static final EnumHolder13 CLOSEST;
    public static final EnumHolder13 ROAMING;
    public static final EnumHolder13 RUST;
    private static final EnumHolder13[] o;
    private static final EnumEntries X;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder13() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder13[] values() {
        return (EnumHolder13[])o.clone();
    }

    public static EnumHolder13 valueOf(String value) {
        return Enum.valueOf(EnumHolder13.class, value);
    }

    @NotNull
    public static EnumEntries X() {
        return X;
    }

    private static final EnumHolder13[] Q() {
        EnumHolder13[] b_Array = new EnumHolder13[]{CENTER, EYES, CLOSEST, ROAMING, RUST};
        return b_Array;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = KeyCombiner.a(7878580321601387452L, 6253367774970355003L, MethodHandles.lookup().lookupClass()).a(195625118572355L) ^ 58448587771986L;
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
                var5_5 = "\u00ba`\u008e\u00e1U\u00f4m\u00f4\b\u00bd\u00f4w&\u00efm0M\b)ha\u00a2\u00a8\u00e8/Z";
                var7_6 = "\u00ba`\u008e\u00e1U\u00f4m\u00f4\b\u00bd\u00f4w&\u00efm0M\b)ha\u00a2\u00a8\u00e8/Z".length();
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
                    var0_3[var6_4++] = EnumHolder13.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u0012\u00c4\u00df_\u0086\f\u001d\u00cc\b\u000eh\u0002\u00bc\u00ca\u00bc\u00d8\u008d";
                    var7_6 = "\u0012\u00c4\u00df_\u0086\f\u001d\u00cc\b\u000eh\u0002\u00bc\u00ca\u00bc\u00d8\u008d".length();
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
                    var0_3[var6_4++] = EnumHolder13.a(var8_9).intern();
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
        EnumHolder13.CENTER = new EnumHolder13(var0_3[4], 0);
        EnumHolder13.EYES = new EnumHolder13(var0_3[3], 1);
        EnumHolder13.CLOSEST = new EnumHolder13(var0_3[1], WatermarkWidget);
        EnumHolder13.ROAMING = new EnumHolder13(var0_3[0], 3);
        EnumHolder13.RUST = new EnumHolder13(var0_3[WatermarkWidget], 4);
        EnumHolder13.o = EnumHolder13.Q();
        EnumHolder13.X = EnumEntriesKt.enumEntries((Enum[])EnumHolder13.o);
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

