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
import su.catlean.EnumHolder32;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil66 {
    public static final int[] z;
    private static boolean j;

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block32: {
            block31: {
                var11 = KeyCombiner.a(5541130034778849613L, 1675539847040753155L, MethodHandles.lookup().lookupClass()).a(14524414489244L) ^ 118491348103056L;
                if (ReflectionInterop.a("A", (long)5106710322488502071L, (long)var11) != false) {
                    ReflectionInterop.a("A", (boolean)true, (long)5061420383270772508L, (long)var11);
                }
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
                var0_3 = new long[6];
                var4_4 = 0;
                var5_5 = "\u00d6\u00ed\u0099#\u0095\u00dcgc\u00b5kt\u00d4\u00c1\u009a8\u00e2\u00c3\u00e6\u001aRK71B\u00c7\u00b9\u00eal\u00ea\u00e3\u00efo";
                var6_6 = "\u00d6\u00ed\u0099#\u0095\u00dcgc\u00b5kt\u00d4\u00c1\u009a8\u00e2\u00c3\u00e6\u001aRK71B\u00c7\u00b9\u00eal\u00ea\u00e3\u00efo".length();
                var3_7 = 0;
                while (true) {
                    var7_8 = var5_5.substring(var3_7, var3_7 += 8).getBytes("ISO-8859-1");
                    Internal36 = var0_3;
                    ReflectionUtil156 = var4_4++;
                    EnumHolder136 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[WatermarkWidget] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                    EnumHolder137 = -1;
                    break block31;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    Internal36[ReflectionUtil156] = ReflectionUtil157;
                    if (var3_7 < var6_6) ** continue;
                    var5_5 = "\u00d1l@\u00ac\u000b`r\u00d6\u00f2?\u00df\u00acK6\u00b9o";
                    var6_6 = "\u00d1l@\u00ac\u000b`r\u00d6\u00f2?\u00df\u00acK6\u00b9o".length();
                    var3_7 = 0;
                    while (true) {
                        var7_8 = var5_5.substring(var3_7, var3_7 += 8).getBytes("ISO-8859-1");
                        Internal36 = var0_3;
                        ReflectionUtil156 = var4_4++;
                        EnumHolder136 = ((long)var7_8[0] & 255L) << 56 | ((long)var7_8[1] & 255L) << 48 | ((long)var7_8[WatermarkWidget] & 255L) << 40 | ((long)var7_8[3] & 255L) << 32 | ((long)var7_8[4] & 255L) << 24 | ((long)var7_8[5] & 255L) << 16 | ((long)var7_8[6] & 255L) << 8 | (long)var7_8[7] & 255L;
                        EnumHolder137 = 0;
                        break block31;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    Internal36[ReflectionUtil156] = ReflectionUtil157;
                    if (var3_7 < var6_6) ** continue;
                    break block32;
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
lbl52:
                // 1 sources

                ** continue;
            }
        }
        var13_11 = new int[EnumHolder32.values().length];
        try {
            var13_11[EnumHolder32.Default.ordinal()] = 1;
        }
        catch (NoSuchFieldError var14_12) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder32.Bonk.ordinal()] = WatermarkWidget;
        }
        catch (NoSuchFieldError var14_13) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder32.Rubber.ordinal()] = 3;
        }
        catch (NoSuchFieldError var14_14) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder32.Flip.ordinal()] = 4;
        }
        catch (NoSuchFieldError var14_15) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder32.Snap.ordinal()] = 5;
        }
        catch (NoSuchFieldError var14_16) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder32.Hook.ordinal()] = (int)var0_3[5];
        }
        catch (NoSuchFieldError var14_17) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder32.Swipe.ordinal()] = (int)var0_3[4];
        }
        catch (NoSuchFieldError var14_18) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder32.Tap.ordinal()] = (int)var0_3[3];
        }
        catch (NoSuchFieldError var14_19) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder32.Inject.ordinal()] = (int)var0_3[0];
        }
        catch (NoSuchFieldError var14_20) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder32.Slap.ordinal()] = (int)var0_3[WatermarkWidget];
        }
        catch (NoSuchFieldError var14_21) {
            // empty catch block
        }
        try {
            var13_11[EnumHolder32.Akrien.ordinal()] = (int)var0_3[1];
        }
        catch (NoSuchFieldError var14_22) {
            // empty catch block
        }
        ReflectionUtil66.z = var13_11;
    }

    public static void h(boolean bl2) {
        j = bl2;
    }

    public static boolean W() {
        return j;
    }

    public static boolean k() {
        boolean bl2 = ReflectionUtil66.W();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil66.a(numberFormatException);
        }
        return false;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

