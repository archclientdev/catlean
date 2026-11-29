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

public final class EnumHolder152
extends Enum {
    public static final EnumHolder152 SINGLE;
    public static final EnumHolder152 DOUBLE_X;
    public static final EnumHolder152 DOUBLE_Z;
    public static final EnumHolder152 QUAD;
    private static final /* synthetic */ EnumHolder152[] n;
    private static final /* synthetic */ EnumEntries w;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder152() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder152[] values() {
        return (EnumHolder152[])n.clone();
    }

    public static EnumHolder152 valueOf(String value) {
        return Enum.valueOf(EnumHolder152.class, value);
    }

    @NotNull
    public static EnumEntries c() {
        return w;
    }

    private static final /* synthetic */ EnumHolder152[] S() {
        EnumHolder152[] xuArray = new EnumHolder152[]{SINGLE, DOUBLE_X, DOUBLE_Z, QUAD};
        return xuArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = KeyCombiner.a(6628405991737152595L, 7836992947419673655L, MethodHandles.lookup().lookupClass()).a(51728020621973L) ^ 14079712954153L;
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
                var5_5 = ":\u00c5\u00dc\u001f\u00c8:\u00f6U\u00d1\u00f9C\u0096m\u00cb\u00d4\u00dd\u0010\u00d1\u00a8\u00a1;\u00f8[\u0011 Cx$|\u008e\u00ab\u00c4\u00d8";
                var7_6 = ":\u00c5\u00dc\u001f\u00c8:\u00f6U\u00d1\u00f9C\u0096m\u00cb\u00d4\u00dd\u0010\u00d1\u00a8\u00a1;\u00f8[\u0011 Cx$|\u008e\u00ab\u00c4\u00d8".length();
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
                    var0_3[var6_4++] = EnumHolder152.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "v&W\u00a2\u00aa\u0001\u0017\u00ae\b\u009a\u00b5\u00ec\u001e<\u00d9|\u0090";
                    var7_6 = "v&W\u00a2\u00aa\u0001\u0017\u00ae\b\u009a\u00b5\u00ec\u001e<\u00d9|\u0090".length();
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
                    var0_3[var6_4++] = EnumHolder152.a(var8_9).intern();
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
        EnumHolder152.SINGLE = new EnumHolder152(var0_3[3], 0);
        EnumHolder152.DOUBLE_X = new EnumHolder152(var0_3[1], 1);
        EnumHolder152.DOUBLE_Z = new EnumHolder152(var0_3[0], WatermarkWidget);
        EnumHolder152.QUAD = new EnumHolder152(var0_3[WatermarkWidget], 3);
        EnumHolder152.n = EnumHolder152.S();
        EnumHolder152.w = EnumEntriesKt.enumEntries((Enum[])EnumHolder152.n);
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

