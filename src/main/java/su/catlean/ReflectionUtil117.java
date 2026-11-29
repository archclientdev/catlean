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
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;

public final class ReflectionUtil117 {
    @NotNull
    public static final ReflectionUtil117 j;
    public static final int D;
    public static final int l;
    public static final int T;
    public static final int f;
    public static final int a;
    public static final int t = 0;

    private ReflectionUtil117() {
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block9: {
            block8: {
                var1 = KeyCombiner.a(7699994023536539908L, 3835616303789867455L, MethodHandles.lookup().lookupClass()).a(237969438462857L) ^ 44149301407412L;
                var3Fixall = Cipher.getInstance("DES/CBC/NoPadding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var1 >>> 56);
                for (var4_2 = 1; var4_2 < 8; ++var4_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var4_2] = (byte)(var1 << var4_2 * 8 >>> 56);
                }
                var3Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var0_3 = new long[5];
                var6_4 = 0;
                var7_5 = "\u0011*'+C\u0010\u00bcf\u00b0\u0004\u00a2\u001fg0}\u00f5\u009b 0C\u00a7\u00c4*1";
                var8_6 = "\u0011*'+C\u0010\u00bcf\u00b0\u0004\u00a2\u001fg0}\u00f5\u009b 0C\u00a7\u00c4*1".length();
                var5_7 = 0;
                while (true) {
                    var9_8 = var7_5.substring(var5_7, var5_7 += 8).getBytes("ISO-8859-1");
                    Internal36 = var0_3;
                    ReflectionUtil156 = var6_4++;
                    EnumHolder136 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[WatermarkWidget] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    EnumHolder137 = -1;
                    break block8;
                    break;
                }
lbl24:
                // 1 sources

                while (true) {
                    Internal36[ReflectionUtil156] = ReflectionUtil157;
                    if (var5_7 < var8_6) ** continue;
                    var7_5 = "r\u0093\u00b8\u009d\u0089\u00dc\\$s\u00e0&\u00acj{U\u00d5";
                    var8_6 = "r\u0093\u00b8\u009d\u0089\u00dc\\$s\u00e0&\u00acj{U\u00d5".length();
                    var5_7 = 0;
                    while (true) {
                        var9_8 = var7_5.substring(var5_7, var5_7 += 8).getBytes("ISO-8859-1");
                        Internal36 = var0_3;
                        ReflectionUtil156 = var6_4++;
                        EnumHolder136 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[WatermarkWidget] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        EnumHolder137 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl37:
                // 1 sources

                while (true) {
                    Internal36[ReflectionUtil156] = ReflectionUtil157;
                    if (var5_7 < var8_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = EnumHolder136;
            var12_10 = var3Fixall.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            ReflectionUtil157 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[WatermarkWidget] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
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
        ReflectionUtil117.a = (int)var0_3[1];
        ReflectionUtil117.T = (int)var0_3[4];
        ReflectionUtil117.f = (int)var0_3[WatermarkWidget];
        ReflectionUtil117.l = (int)var0_3[0];
        ReflectionUtil117.D = (int)var0_3[3];
        ReflectionUtil117.j = new ReflectionUtil117();
    }
}

