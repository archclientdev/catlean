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
import su.catlean.ReflectionInterop;

public final class EnumHolder22
extends Enum {
    public static final EnumHolder22 Rubberband;
    public static final EnumHolder22 Items;
    public static final EnumHolder22 MatrixOffGround;
    public static final EnumHolder22 Vanilla;
    public static final EnumHolder22 GrimOld;
    public static final EnumHolder22 GRIM_NEW;
    private static final EnumHolder22[] Q;
    private static final EnumEntries o;
    private static boolean p;
    private static final long a;
    private static final long b;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder22() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder22[] values() {
        return (EnumHolder22[])Q.clone();
    }

    public static EnumHolder22 valueOf(String value) {
        return Enum.valueOf(EnumHolder22.class, value);
    }

    @NotNull
    public static EnumEntries E() {
        return o;
    }

    private static final EnumHolder22[] k(long l10) {
        l10 = a ^ l10;
        EnumHolder22[] ccArray = new EnumHolder22[(int)b];
        ccArray[0] = Rubberband;
        ccArray[1] = Items;
        ccArray[WatermarkWidget] = MatrixOffGround;
        ccArray[3] = Vanilla;
        ccArray[4] = GrimOld;
        ccArray[5] = GRIM_NEW;
        return ccArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block15: {
            block14: {
                block13: {
                    EnumHolder22.a = KeyCombiner.a(7022220869722268073L, 8981351363138920635L, MethodHandles.lookup().lookupClass()).a(214234810591065L);
                    var14 = EnumHolder22.a ^ 53684456689347L;
                    var16Fixall = var14 ^ 72574790117186L;
                    if (!true) {
                        ReflectionInterop.a("A", (boolean)true, (long)4781921693296401391L, (long)var14);
                    }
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
                    var10_6 = "t\u0094*r\u00c2\u00e9\u009e\u00f5\u0010\u0016\u00ddk\u00c6\u00fd\u00f3\u009fjs\u00d6\u00ce\u00c6\u00c3\u00de\u00e5\u0006\b\u009aB\"x\u0084C:\u00b5\b1|b:Y\u0002V\u00a8";
                    var12_7 = "t\u0094*r\u00c2\u00e9\u009e\u00f5\u0010\u0016\u00ddk\u00c6\u00fd\u00f3\u009fjs\u00d6\u00ce\u00c6\u00c3\u00de\u00e5\u0006\b\u009aB\"x\u0084C:\u00b5\b1|b:Y\u0002V\u00a8".length();
                    var9_8 = 8;
                    var8_9 = -1;
lbl25:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var8_9;
                        ReflectionUtil156 = var10_6.substring(Internal36, Internal36 + var9_8);
                        EnumHolder136 = -1;
                        break block13;
                        break;
                    }
lbl30:
                    // 1 sources

                    while (true) {
                        var5_4[var11_5++] = EnumHolder22.a(var13_10).intern();
                        if ((var8_9 += var9_8) < var12_7) {
                            var9_8 = var10_6.charAt(var8_9);
                            ** continue;
                        }
                        var10_6 = "B\u00adM\u0080\u001a\u0090\u0006\u00be2Y\u00cf\u00b6\u00d3\u00f3\u00cb5\u0010\u00da\u00e4S\u00b5r\u00dboSGY\u009c\u009f;\u00fb)\u00cf";
                        var12_7 = "B\u00adM\u0080\u001a\u0090\u0006\u00be2Y\u00cf\u00b6\u00d3\u00f3\u00cb5\u0010\u00da\u00e4S\u00b5r\u00dboSGY\u009c\u009f;\u00fb)\u00cf".length();
                        var9_8 = 16;
                        var8_9 = -1;
lbl39:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var8_9;
                            ReflectionUtil156 = var10_6.substring(EnumHolder137, EnumHolder137 + var9_8);
                            EnumHolder136 = 0;
                            break block13;
                            break;
                        }
                        break;
                    }
lbl44:
                    // 1 sources

                    while (true) {
                        var5_4[var11_5++] = EnumHolder22.a(var13_10).intern();
                        if ((var8_9 += var9_8) < var12_7) {
                            var9_8 = var10_6.charAt(var8_9);
                            ** continue;
                        }
                        break block14;
                        break;
                    }
                }
                var13_10 = var6_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                switch (EnumHolder136) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl56:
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
            break block15;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_13 = 6993431865716420088L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        ** while (true)
        EnumHolder22.b = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[WatermarkWidget] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
        EnumHolder22.Rubberband = new EnumHolder22(var5_4[4], 0);
        EnumHolder22.Items = new EnumHolder22(var5_4[0], 1);
        EnumHolder22.MatrixOffGround = new EnumHolder22(var5_4[5], WatermarkWidget);
        EnumHolder22.Vanilla = new EnumHolder22(var5_4[WatermarkWidget], 3);
        EnumHolder22.GrimOld = new EnumHolder22(var5_4[3], 4);
        EnumHolder22.GRIM_NEW = new EnumHolder22(var5_4[1], 5);
        EnumHolder22.Q = EnumHolder22.k(var16Fixall);
        EnumHolder22.o = EnumEntriesKt.enumEntries((Enum[])EnumHolder22.Q);
    }

    public static void l(boolean bl2) {
        p = bl2;
    }

    public static boolean B() {
        return p;
    }

    public static boolean h() {
        boolean bl2 = EnumHolder22.B();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder22.a(numberFormatException);
        }
        return false;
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

