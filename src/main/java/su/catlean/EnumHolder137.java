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
import net.minecraft.util.Formatting;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class EnumHolder137
extends Enum {
    @NotNull
    private final Formatting g;
    public static final EnumHolder137 SUCCESS;
    public static final EnumHolder137 INFO;
    public static final EnumHolder137 WARNING;
    public static final EnumHolder137 ERROR;
    public static final EnumHolder137 ENABLED;
    public static final EnumHolder137 DISABLED;
    private static final /* synthetic */ EnumHolder137[] I;
    private static final /* synthetic */ EnumEntries A;
    private static int i;
    private static final long a;
    private static final long b;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder137() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.g = var3_2;
    }

    @NotNull
    public final Formatting F() {
        return this.g;
    }

    public static EnumHolder137[] values() {
        return (EnumHolder137[])I.clone();
    }

    public static EnumHolder137 valueOf(String value) {
        return Enum.valueOf(EnumHolder137.class, value);
    }

    @NotNull
    public static EnumEntries e() {
        return A;
    }

    private static final /* synthetic */ EnumHolder137[] p(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ a;
        EnumHolder137[] v6Array = new EnumHolder137[(int)b];
        v6Array[0] = SUCCESS;
        v6Array[1] = INFO;
        v6Array[WatermarkWidget] = WARNING;
        v6Array[3] = ERROR;
        v6Array[4] = ENABLED;
        v6Array[5] = DISABLED;
        return v6Array;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block15: {
            block14: {
                block13: {
                    EnumHolder137.a = KeyCombiner.a(3858910262089958645L, 6683260640718988098L, MethodHandles.lookup().lookupClass()).a(206891777331164L);
                    var14 = EnumHolder137.a ^ 124229291982584L;
                    EnumHolder135 = var14 ^ 139707540665709L;
                    var16Fixall = (int)(EnumHolder135 >>> 48);
                    var17_2 = (int)(EnumHolder135 << 16 >>> 32);
                    var18_3 = (int)(EnumHolder135 << 48 >>> 48);
                    if (0 != 0) {
                        ReflectionInterop.a("A", (int)11, (long)1292245019366684872L, (long)var14);
                    }
                    var6_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    Proxy = SecretKeyFactory.getInstance("DES");
                    ShaderManager = new byte[8];
                    Internal36 = ShaderManager;
                    ShaderManager[0] = (byte)(var14 >>> 56);
                    for (var7_5 = 1; var7_5 < 8; ++var7_5) {
                        Internal36 = Internal36;
                        Internal36[var7_5] = (byte)(var14 << var7_5 * 8 >>> 56);
                    }
                    var6_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                    var5_6 = new String[6];
                    var11_7 = 0;
                    var10_8 = "\u00f0Mq\u00cfZH\u0084\u00f8\u0010`\u00a5-\u00bc\u0095eW%\u00e2`\u00d6#M\u0093\u00d5\u00ff\b\u00dfi\u00ad\u0014v,\u0095\u00a6\b\u009c\u00e8\u00c3>,\u00e27&";
                    var12_9 = "\u00f0Mq\u00cfZH\u0084\u00f8\u0010`\u00a5-\u00bc\u0095eW%\u00e2`\u00d6#M\u0093\u00d5\u00ff\b\u00dfi\u00ad\u0014v,\u0095\u00a6\b\u009c\u00e8\u00c3>,\u00e27&".length();
                    var9_10 = 8;
                    var8_11 = -1;
lbl29:
                    // WatermarkWidget sources

                    while (true) {
                        ReflectionUtil156 = ++var8_11;
                        EnumHolder136 = var10_8.substring(ReflectionUtil156, ReflectionUtil156 + var9_10);
                        EnumHolder137 = -1;
                        break block13;
                        break;
                    }
lbl34:
                    // 1 sources

                    while (true) {
                        var5_6[var11_7++] = EnumHolder137.a(var13_12).intern();
                        if ((var8_11 += var9_10) < var12_9) {
                            var9_10 = var10_8.charAt(var8_11);
                            ** continue;
                        }
                        var10_8 = "\u00ec\u00ad\u00ac\u00de\u009e\u0090\u00b1\u00ba\b\u00b7\u00e4\u0092M\u00ec\u001a]\u00ef";
                        var12_9 = "\u00ec\u00ad\u00ac\u00de\u009e\u0090\u00b1\u00ba\b\u00b7\u00e4\u0092M\u00ec\u001a]\u00ef".length();
                        var9_10 = 8;
                        var8_11 = -1;
lbl43:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var8_11;
                            EnumHolder136 = var10_8.substring(ReflectionUtil157, ReflectionUtil157 + var9_10);
                            EnumHolder137 = 0;
                            break block13;
                            break;
                        }
                        break;
                    }
lbl48:
                    // 1 sources

                    while (true) {
                        var5_6[var11_7++] = EnumHolder137.a(var13_12).intern();
                        if ((var8_11 += var9_10) < var12_9) {
                            var9_10 = var10_8.charAt(var8_11);
                            ** continue;
                        }
                        break block14;
                        break;
                    }
                }
                var13_12 = var6_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                switch (EnumHolder137) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl60:
                    // 1 sources

                    ** continue;
                }
            }
            var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
            RenderUtil08 = SecretKeyFactory.getInstance("DES");
            ItemUtil10 = new byte[8];
            v10 = ItemUtil10;
            ItemUtil10[0] = (byte)(var14 >>> 56);
            for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                v10 = v10;
                v10[var1_14] = (byte)(var14 << var1_14 * 8 >>> 56);
            }
            break block15;
lbl72:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var2_15 = -8833650859363985085L;
        var4_16 = var0_13.doFinal(new byte[]{(byte)(var2_15 >>> 56), (byte)(var2_15 >>> 48), (byte)(var2_15 >>> 40), (byte)(var2_15 >>> 32), (byte)(var2_15 >>> 24), (byte)(var2_15 >>> 16), (byte)(var2_15 >>> 8), (byte)var2_15});
        ** while (true)
        EnumHolder137.b = ((long)var4_16[0] & 255L) << 56 | ((long)var4_16[1] & 255L) << 48 | ((long)var4_16[WatermarkWidget] & 255L) << 40 | ((long)var4_16[3] & 255L) << 32 | ((long)var4_16[4] & 255L) << 24 | ((long)var4_16[5] & 255L) << 16 | ((long)var4_16[6] & 255L) << 8 | (long)var4_16[7] & 255L;
        EnumHolder137.SUCCESS = new EnumHolder137(var5_6[0], 0, Formatting.GREEN);
        EnumHolder137.INFO = new EnumHolder137(var5_6[5], 1, Formatting.AQUA);
        EnumHolder137.WARNING = new EnumHolder137(var5_6[WatermarkWidget], WatermarkWidget, Formatting.GOLD);
        EnumHolder137.ERROR = new EnumHolder137(var5_6[4], 3, Formatting.RED);
        EnumHolder137.ENABLED = new EnumHolder137(var5_6[3], 4, Formatting.DARK_GREEN);
        EnumHolder137.DISABLED = new EnumHolder137(var5_6[1], 5, Formatting.DARK_RED);
        EnumHolder137.I = EnumHolder137.p((char)var16Fixall, var17_2, (char)var18_3);
        EnumHolder137.A = EnumEntriesKt.enumEntries((Enum[])EnumHolder137.I);
    }

    public static void c(int n10) {
        i = n10;
    }

    public static int w() {
        return i;
    }

    public static int A() {
        int n10 = EnumHolder137.w();
        try {
            if (n10 == 0) {
                return 72;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder137.a(numberFormatException);
        }
        return 0;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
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

