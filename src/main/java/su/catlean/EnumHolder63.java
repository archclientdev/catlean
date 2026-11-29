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

public final class EnumHolder63
extends Enum {
    public static final EnumHolder63 STRICT_STRAFE;
    public static final EnumHolder63 MATRIX;
    public static final EnumHolder63 NCP;
    public static final EnumHolder63 GRIM_ENTITY;
    public static final EnumHolder63 FIREWORK;
    public static final EnumHolder63 OLD_MATRIX;
    private static final EnumHolder63[] x;
    private static final EnumEntries R;
    private static final long a;
    private static final long b;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder63() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder63[] values() {
        return (EnumHolder63[])x.clone();
    }

    public static EnumHolder63 valueOf(String value) {
        return Enum.valueOf(EnumHolder63.class, value);
    }

    @NotNull
    public static EnumEntries B() {
        return R;
    }

    private static final EnumHolder63[] t(long l10) {
        l10 = a ^ l10;
        EnumHolder63[] h8Array = new EnumHolder63[(int)b];
        h8Array[0] = STRICT_STRAFE;
        h8Array[1] = MATRIX;
        h8Array[WatermarkWidget] = NCP;
        h8Array[3] = GRIM_ENTITY;
        h8Array[4] = FIREWORK;
        h8Array[5] = OLD_MATRIX;
        return h8Array;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    EnumHolder63.a = KeyCombiner.a(3255034369902306788L, 955017662598173886L, MethodHandles.lookup().lookupClass()).a(230727308591816L);
                    var14 = EnumHolder63.a ^ 74976183606965L;
                    var16Fixall = var14 ^ 78056823265532L;
                    var6_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var14 >>> 56);
                    for (var7_3 = 1; var7_3 < 8; ++var7_3) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var7_3] = (byte)(var14 << var7_3 * 8 >>> 56);
                    }
                    var6_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var5_4 = new String[6];
                    var11_5 = 0;
                    var10_6 = "\u00dfb\u00bb\u00ae\u00d8\u008f'\u008c\bi4\u00d3\u00a6\u00b0\u00a1`s\u0010DW\u00b9{vro\u00f1\u0080y\u0092Qp\"W_\u0010\u0017\u0089\u009d^w\u00a2\u00dcS\u00adIgI\f\u00e6OX";
                    var12_7 = "\u00dfb\u00bb\u00ae\u00d8\u008f'\u008c\bi4\u00d3\u00a6\u00b0\u00a1`s\u0010DW\u00b9{vro\u00f1\u0080y\u0092Qp\"W_\u0010\u0017\u0089\u009d^w\u00a2\u00dcS\u00adIgI\f\u00e6OX".length();
                    var9_8 = 8;
                    var8_9 = -1;
lbl21:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var8_9;
                        ReflectionUtil156 = var10_6.substring(Internal36, Internal36 + var9_8);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl26:
                    // 1 sources

                    while (true) {
                        var5_4[var11_5++] = EnumHolder63.a(var13_10).intern();
                        if ((var8_9 += var9_8) < var12_7) {
                            var9_8 = var10_6.charAt(var8_9);
                            ** continue;
                        }
                        var10_6 = "\u009fQ&G\u00afJ\u0018*\u00f6X\u00b2\u00ef\u000f\u0016\u009f\u0097\u0010\u008e\u0089\u00d2\u00d2\u00e2\u0083\u0084Xc\u00fc\u00d1[\\\u00a2\u008a_";
                        var12_7 = "\u009fQ&G\u00afJ\u0018*\u00f6X\u00b2\u00ef\u000f\u0016\u009f\u0097\u0010\u008e\u0089\u00d2\u00d2\u00e2\u0083\u0084Xc\u00fc\u00d1[\\\u00a2\u008a_".length();
                        var9_8 = 16;
                        var8_9 = -1;
lbl35:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var8_9;
                            ReflectionUtil156 = var10_6.substring(EnumHolder137, EnumHolder137 + var9_8);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl40:
                    // 1 sources

                    while (true) {
                        var5_4[var11_5++] = EnumHolder63.a(var13_10).intern();
                        if ((var8_9 += var9_8) < var12_7) {
                            var9_8 = var10_6.charAt(var8_9);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_10 = var6_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                switch (EnumHolder136) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl52:
                    // 1 sources

                    ** continue;
                }
            }
            var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var14 >>> 56);
            for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_12] = (byte)(var14 << var1_12 * 8 >>> 56);
            }
            break block14;
lbl64:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_13 = -2083574704646049274L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        ** while (true)
        EnumHolder63.b = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[WatermarkWidget] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
        EnumHolder63.STRICT_STRAFE = new EnumHolder63(var5_4[5], 0);
        EnumHolder63.MATRIX = new EnumHolder63(var5_4[1], 1);
        EnumHolder63.NCP = new EnumHolder63(var5_4[0], WatermarkWidget);
        EnumHolder63.GRIM_ENTITY = new EnumHolder63(var5_4[WatermarkWidget], 3);
        EnumHolder63.FIREWORK = new EnumHolder63(var5_4[4], 4);
        EnumHolder63.OLD_MATRIX = new EnumHolder63(var5_4[3], 5);
        EnumHolder63.x = EnumHolder63.t(var16Fixall);
        EnumHolder63.R = EnumEntriesKt.enumEntries((Enum[])EnumHolder63.x);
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

