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

public final class BlocksValue
extends Enum {
    public static final BlocksValue ALWAYS;
    public static final BlocksValue AIR_REBREAK;
    public static final BlocksValue REBREAK;
    public static final BlocksValue OFF;
    private static final BlocksValue[] p;
    private static final EnumEntries b;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BlocksValue() {
        void var2_-1;
        void var1_-1;
    }

    public static BlocksValue[] values() {
        return (BlocksValue[])p.clone();
    }

    public static BlocksValue valueOf(String value) {
        return Enum.valueOf(BlocksValue.class, value);
    }

    @NotNull
    public static EnumEntries D() {
        return b;
    }

    private static final BlocksValue[] y() {
        BlocksValue[] qkArray = new BlocksValue[]{ALWAYS, AIR_REBREAK, REBREAK, OFF};
        return qkArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                var9 = KeyCombiner.a(4469710263576319169L, 8578961831865000437L, MethodHandles.lookup().lookupClass()).a(80733141549092L) ^ 123713999877492L;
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
                var5_5 = "\u00fa\bx\u00e7\u00f7&\u0094\u00d3\b\u0099\u0010\u00d5\u0094|~\u00fc\u00d8";
                var7_6 = "\u00fa\bx\u00e7\u00f7&\u0094\u00d3\b\u0099\u0010\u00d5\u0094|~\u00fc\u00d8".length();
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
                    var0_3[var6_4++] = BlocksValue.a(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u00a8v\u00a97\u00daQ\u00c6\u0007R\u00e6M\u00e5|\u00c3\u00f6\u001a\b\u0018\u00b3\u00df\u00e5v9\u0012;";
                    var7_6 = "\u00a8v\u00a97\u00daQ\u00c6\u0007R\u00e6M\u00e5|\u00c3\u00f6\u001a\b\u0018\u00b3\u00df\u00e5v9\u0012;".length();
                    var4_7 = 16;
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
                    var0_3[var6_4++] = BlocksValue.a(var8_9).intern();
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
        BlocksValue.ALWAYS = new BlocksValue(var0_3[0], 0);
        BlocksValue.AIR_REBREAK = new BlocksValue(var0_3[WatermarkWidget], 1);
        BlocksValue.REBREAK = new BlocksValue(var0_3[1], WatermarkWidget);
        BlocksValue.OFF = new BlocksValue(var0_3[3], 3);
        BlocksValue.p = BlocksValue.y();
        BlocksValue.b = EnumEntriesKt.enumEntries((Enum[])BlocksValue.p);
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

