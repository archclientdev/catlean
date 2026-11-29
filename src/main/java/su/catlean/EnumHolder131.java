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

final class EnumHolder131
extends Enum {
    public static final EnumHolder131 GLOBAL;
    public static final EnumHolder131 LOCAL;
    public static final EnumHolder131 WHISPERS;
    public static final EnumHolder131 SILENT;
    private static final EnumHolder131[] S;
    private static final EnumEntries N;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder131() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder131[] values() {
        return (EnumHolder131[])S.clone();
    }

    public static EnumHolder131 valueOf(String value) {
        return Enum.valueOf(EnumHolder131.class, value);
    }

    @NotNull
    public static EnumEntries z() {
        return N;
    }

    private static final EnumHolder131[] p() {
        EnumHolder131[] upArray = new EnumHolder131[]{GLOBAL, LOCAL, WHISPERS, SILENT};
        return upArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = KeyCombiner.a(6489933590397696126L, 7383631611541699144L, MethodHandles.lookup().lookupClass()).a(87851708797490L) ^ 4990301884463L;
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
                var5_5 = "\u00de\u00e8\u00c3\u00c1\u00f4\u00f1#n\u00a0\u0010\u0013\u0016L\u001cy\u00b9\b\u00e9\u00edhz\u00f8\u00ebD\u00a4";
                var7_6 = "\u00de\u00e8\u00c3\u00c1\u00f4\u00f1#n\u00a0\u0010\u0013\u0016L\u001cy\u00b9\b\u00e9\u00edhz\u00f8\u00ebD\u00a4".length();
                var4_7 = 16;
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
                    var0_3[var6_4++] = EnumHolder131.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u001c\u000f\u00ec\\\n\u001d\u00c8\u00f2\b\u0007\u007f\u0011]\u00ef\u00d5\u00de\u009a";
                    var7_6 = "\u001c\u000f\u00ec\\\n\u001d\u00c8\u00f2\b\u0007\u007f\u0011]\u00ef\u00d5\u00de\u009a".length();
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
                    var0_3[var6_4++] = EnumHolder131.a(var8_9).intern();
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
        EnumHolder131.GLOBAL = new EnumHolder131(var0_3[1], 0);
        EnumHolder131.LOCAL = new EnumHolder131(var0_3[3], 1);
        EnumHolder131.WHISPERS = new EnumHolder131(var0_3[0], WatermarkWidget);
        EnumHolder131.SILENT = new EnumHolder131(var0_3[WatermarkWidget], 3);
        EnumHolder131.S = EnumHolder131.p();
        EnumHolder131.N = EnumEntriesKt.enumEntries((Enum[])EnumHolder131.S);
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

