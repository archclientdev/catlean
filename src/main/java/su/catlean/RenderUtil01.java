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

import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.MethodHandles;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ConfigParser;

public final class RenderUtil01 {
    private static String[] g;
    private static final long a;
    private static final long b;

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static final boolean O(int key, long a) {
        block20: {
            block21: {
                block22: {
                    block18: {
                        block19: {
                            block16: {
                                block17: {
                                    EnumHolder135 = (a = RenderUtil01.a ^ a) ^ 138606399215760L;
                                    var3_2 = (int)(EnumHolder135 >>> 48);
                                    var4_3 = (int)(EnumHolder135 << 16 >>> 48);
                                    var5_4 = (int)(EnumHolder135 << 32 >>> 32);
                                    var6_5 = ReflectionInterop.a("A", (long)3110941516867730808L, (long)a);
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        Proxy = RenderSystem.isOnRenderThread();
                                                        if (var6_5 != false) break block16;
                                                        if (Proxy == 0) break block17;
                                                    }
                                                    catch (NumberFormatException ShaderManager) {
                                                        throw new NumberFormatException();
                                                    }
                                                    Proxy = key;
                                                    if (var6_5 != false) break block16;
                                                }
                                                catch (NumberFormatException Internal36) {
                                                    throw new NumberFormatException();
                                                }
                                                if (Proxy == -1) break block17;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder136 = Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).currentScreen instanceof ChatScreen;
                                            EnumHolder137 = var6_5;
                                            if (a >= 0L) {
                                                if (EnumHolder137 != false) break block18;
                                            }
                                            ** GOTO lbl60
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw new NumberFormatException();
                                        }
                                        if (EnumHolder136 == 0) break block19;
                                    }
                                    catch (NumberFormatException RenderUtil08) {
                                        throw new NumberFormatException();
                                    }
                                }
                                Proxy = 0;
                            }
                            return (boolean)Proxy;
                        }
                        EnumHolder136 = key;
                    }
                    try {
                        try {
                            EnumHolder137 = var6_5;
lbl60:
                            // WatermarkWidget sources

                            if (a > 0L) {
                                if (EnumHolder137 != false) break block20;
                                EnumHolder137 = (int)RenderUtil01.b;
                            }
                            if (a <= 0L) break block21;
                            if (EnumHolder136 >= EnumHolder137) break block22;
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw new NumberFormatException();
                        }
                        return ConfigParser.w.y().contains(key);
                    }
                    catch (NumberFormatException v10) {
                        throw new NumberFormatException();
                    }
                }
                v11 = (short)var3_2;
                EnumHolder137 = (short)var4_3;
            }
            EnumHolder136 = (int)InputUtil.isKeyPressed((Window)Mc.H(v11, EnumHolder137, var5_4).getWindow(), (int)key);
        }
        return (boolean)EnumHolder136;
    }

    public static void J(String[] stringArray) {
        g = stringArray;
    }

    public static String[] A() {
        return g;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(8591450556875811491L, 7111659369040307068L, MethodHandles.lookup().lookupClass()).a(41257398861002L);
        long l10 = a ^ 0x404C02276B5AL;
        if (ReflectionInterop.a("A", (long)-2254750870943990871L, (long)l10) != null) {
            ReflectionInterop.a("A", (Object)new String[4], (long)-2280711246673228214L, (long)l10);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        int n10 = 1;
        while (true) {
            if (n10 >= 8) {
                cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l11 = 6929927821077275214L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n10] = (byte)(l10 << n10 * 8 >>> 56);
            ++n10;
        }
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }
}

