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
import su.catlean.ElytraMoveUtil;
import su.catlean.Internal14;
import su.catlean.KeyCombiner;
import su.catlean.EntityUtil24;
import su.catlean.EntityUtil25;
import su.catlean.ElytraEngine;
import su.catlean.EntityUtil26;
import su.catlean.ElytraPredictUtil;

public final class EnumHolder112
extends Enum {
    @NotNull
    private final Internal14 w;
    public static final EnumHolder112 FIRE_WORK;
    public static final EnumHolder112 BOOST;
    public static final EnumHolder112 CONTROL;
    public static final EnumHolder112 INFINITE;
    public static final EnumHolder112 PACKET;
    public static final EnumHolder112 SILENT_FIRE_WORK;
    private static final EnumHolder112[] e;
    private static final EnumEntries u;
    private static final long a;
    private static final long b;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder112() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.w = var3_2;
    }

    @NotNull
    public final Internal14 n() {
        return this.w;
    }

    public static EnumHolder112[] values() {
        return (EnumHolder112[])e.clone();
    }

    public static EnumHolder112 valueOf(String value) {
        return Enum.valueOf(EnumHolder112.class, value);
    }

    @NotNull
    public static EnumEntries N() {
        return u;
    }

    private static final EnumHolder112[] x(long l10) {
        l10 = a ^ l10;
        EnumHolder112[] rsArray = new EnumHolder112[(int)b];
        rsArray[0] = FIRE_WORK;
        rsArray[1] = BOOST;
        rsArray[WatermarkWidget] = CONTROL;
        rsArray[3] = INFINITE;
        rsArray[4] = PACKET;
        rsArray[5] = SILENT_FIRE_WORK;
        return rsArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    EnumHolder112.a = KeyCombiner.a(8445553923671746570L, 2077407165095633813L, MethodHandles.lookup().lookupClass()).a(272306823736584L);
                    var14 = EnumHolder112.a ^ 80918552341951L;
                    var16Fixall = var14 ^ 26815045408875L;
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
                    var10_6 = "c\u00d0/\u00ba\u001b\u008eKN\u009fz\u0002>\u0085\u00ba+\u0099\b\u0014\u00c3\u0006f\u00ba\u00fb\u00a1\u0006\b\u00f3\u0084Hl\u00df\u000f\u00f0K\b\u00a9\u00d6\u00f95\u009c}y[";
                    var12_7 = "c\u00d0/\u00ba\u001b\u008eKN\u009fz\u0002>\u0085\u00ba+\u0099\b\u0014\u00c3\u0006f\u00ba\u00fb\u00a1\u0006\b\u00f3\u0084Hl\u00df\u000f\u00f0K\b\u00a9\u00d6\u00f95\u009c}y[".length();
                    var9_8 = 16;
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
                        var5_4[var11_5++] = EnumHolder112.a(var13_10).intern();
                        if ((var8_9 += var9_8) < var12_7) {
                            var9_8 = var10_6.charAt(var8_9);
                            ** continue;
                        }
                        var10_6 = "4RU[6\u00d3\u00be:\u00b5rG\u00ad6\u0005\u0080\r\u00e0e\u00b73Lr}y\u0010\u00be\f=OBFSTR\u00e4\n\u00c9\u009aNeP\u00e3\u0003y\u0003";
                        var12_7 = "4RU[6\u00d3\u00be:\u00b5rG\u00ad6\u0005\u0080\r\u00e0e\u00b73Lr}y\u0010\u00be\f=OBFSTR\u00e4\n\u00c9\u009aNeP\u00e3\u0003y\u0003".length();
                        var9_8 = 24;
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
                        var5_4[var11_5++] = EnumHolder112.a(var13_10).intern();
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
        var2_13 = 5388022686546600842L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        ** while (true)
        EnumHolder112.b = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[WatermarkWidget] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
        EnumHolder112.FIRE_WORK = new EnumHolder112(var5_4[0], 0, (Internal14)ElytraEngine.A);
        EnumHolder112.BOOST = new EnumHolder112(var5_4[1], 1, (Internal14)ElytraPredictUtil.a);
        EnumHolder112.CONTROL = new EnumHolder112(var5_4[WatermarkWidget], WatermarkWidget, (Internal14)EntityUtil25.O);
        EnumHolder112.INFINITE = new EnumHolder112(var5_4[5], 3, (Internal14)EntityUtil26.Z);
        EnumHolder112.PACKET = new EnumHolder112(var5_4[3], 4, (Internal14)EntityUtil24.m);
        EnumHolder112.SILENT_FIRE_WORK = new EnumHolder112(var5_4[4], 5, (Internal14)ElytraMoveUtil.F);
        EnumHolder112.e = EnumHolder112.x(var16Fixall);
        EnumHolder112.u = EnumEntriesKt.enumEntries((Enum[])EnumHolder112.e);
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

