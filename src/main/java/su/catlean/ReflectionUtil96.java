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
import su.catlean.KeyCombiner;
import su.catlean.EnumHolder104;

public final class ReflectionUtil96 {
    public static final int[] C;

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block27: {
            block26: {
                var11 = KeyCombiner.a(5886445253942317612L, 1720308715814345598L, MethodHandles.lookup().lookupClass()).a(18549144908748L) ^ 108026431629746L;
                var1Fixall = Cipher.getInstance("DES/CBC/NoPadding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var11 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var2_2] = (byte)(var11 << var2_2 * 8 >>> 56);
                }
                var1Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var0_3 = new long[4];
                var4_4 = 0;
                var5_5 = "*{-M\u00abFk\u00eb\fI\u0007GqC^\u00b8";
                var6_6 = "*{-M\u00abFk\u00eb\fI\u0007GqC^\u00b8".length();
                var3_7 = 0;
                while (true) {
                    var7_8 = var5_5.substring(var3_7, var3_7 += 8).getBytes("ISO-8859-1");
                    Internal36 = var0_3;
                    ReflectionUtil156 = var4_4++;
                    EnumHolder136 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[WatermarkWidget] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                    EnumHolder137 = -1;
                    break block26;
                    break;
                }
lbl24:
                // 1 sources

                while (true) {
                    Internal36[ReflectionUtil156] = ReflectionUtil157;
                    if (var3_7 < var6_6) ** continue;
                    var5_5 = "{\u00d0\u00f3U\u001f7\u00f1J\u00e4\u00c9\u00fa!\u000e\u00aa\u00ae\u00bf";
                    var6_6 = "{\u00d0\u00f3U\u001f7\u00f1J\u00e4\u00c9\u00fa!\u000e\u00aa\u00ae\u00bf".length();
                    var3_7 = 0;
                    while (true) {
                        var7_8 = var5_5.substring(var3_7, var3_7 += 8).getBytes("ISO-8859-1");
                        Internal36 = var0_3;
                        ReflectionUtil156 = var4_4++;
                        EnumHolder136 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[WatermarkWidget] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                        EnumHolder137 = 0;
                        break block26;
                        break;
                    }
                    break;
                }
lbl37:
                // 1 sources

                while (true) {
                    Internal36[ReflectionUtil156] = ReflectionUtil157;
                    if (var3_7 < var6_6) ** continue;
                    break block27;
                    break;
                }
            }
            var8_9 = EnumHolder136;
            var10_10 = var1Fixall.doFinal(new byte[]{(byte)(var8_9 >>> 56), (byte)(var8_9 >>> 48), (byte)(var8_9 >>> 40), (byte)(var8_9 >>> 32), (byte)(var8_9 >>> 24), (byte)(var8_9 >>> 16), (byte)(var8_9 >>> 8), (byte)var8_9});
            ReflectionUtil157 = ((long)var10_10[0] & 255L) << 56 | ((long)var10_10[1] & 255L) << 48 | ((long)var10_10[WatermarkWidget] & 255L) << 40 | ((long)var10_10[3] & 255L) << 32 | ((long)var10_10[4] & 255L) << 24 | ((long)var10_10[5] & 255L) << 16 | ((long)var10_10[6] & 255L) << 8 | (long)var10_10[7] & 255L;
            switch (EnumHolder137) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl50:
                // 1 sources

                ** continue;
            }
        }
        var13_11 = new int[EnumHolder104.values().length];
        try {
            var13_11[EnumHolder104.Static.ordinal()] = 1;
        }
        catch (NoSuchFieldError var14_12) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder104.Decrease.ordinal()] = WatermarkWidget;
        }
        catch (NoSuchFieldError var14_13) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder104.Fade.ordinal()] = 3;
        }
        catch (NoSuchFieldError var14_14) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder104.FILL.ordinal()] = 4;
        }
        catch (NoSuchFieldError var14_15) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder104.Flash.ordinal()] = 5;
        }
        catch (NoSuchFieldError var14_16) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder104.Grow.ordinal()] = (int)var0_3[0];
        }
        catch (NoSuchFieldError var14_17) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder104.TNT.ordinal()] = (int)var0_3[WatermarkWidget];
        }
        catch (NoSuchFieldError var14_18) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder104.Pull.ordinal()] = (int)var0_3[1];
        }
        catch (NoSuchFieldError var14_19) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder104.Hover.ordinal()] = (int)var0_3[3];
        }
        catch (NoSuchFieldError var14_20) {
            // empty catch block
        }
        ReflectionUtil96.C = var13_11;
    }
}

