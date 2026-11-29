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

public final class EnumHolder23
extends Enum {
    public static final EnumHolder23 NONE;
    public static final EnumHolder23 DISABLE_CLICKS;
    public static final EnumHolder23 STRICT_NCP;
    public static final EnumHolder23 STRICT_NCP_2;
    public static final EnumHolder23 MATRIX_NCP;
    public static final EnumHolder23 LEGIT;
    private static final EnumHolder23[] r;
    private static final EnumEntries i;
    private static String[] J;
    private static final long a;
    private static final long b;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder23() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder23[] values() {
        return (EnumHolder23[])r.clone();
    }

    public static EnumHolder23 valueOf(String value) {
        return Enum.valueOf(EnumHolder23.class, value);
    }

    @NotNull
    public static EnumEntries Z() {
        return i;
    }

    private static final EnumHolder23[] R(long l10) {
        l10 = a ^ l10;
        EnumHolder23[] cdArray = new EnumHolder23[(int)b];
        cdArray[0] = NONE;
        cdArray[1] = DISABLE_CLICKS;
        cdArray[WatermarkWidget] = STRICT_NCP;
        cdArray[3] = STRICT_NCP_2;
        cdArray[4] = MATRIX_NCP;
        cdArray[5] = LEGIT;
        return cdArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block15: {
            block14: {
                block13: {
                    EnumHolder23.a = KeyCombiner.a(7560772993270525539L, 3285028416637225212L, MethodHandles.lookup().lookupClass()).a(155557260106958L);
                    var14 = EnumHolder23.a ^ 32373874971857L;
                    var16Fixall = var14 ^ 64879508237810L;
                    if ("[Ljava.lang.String;@195580ba" == null) {
                        ReflectionInterop.a("A", (Object)new String[1], (long)-818873289179165510L, (long)var14);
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
                    var10_6 = "\u0087\u00b4!:\u0005\u0081w\OBFSTR\u0014\u00a2\u000f\u008d\u00d4p\u0083\u0010\u00beU\u009d\u00f3\u00aeY8%OK\u00fc\u00b4\u00eb\u0084a\u00e7\b\u0014\u00a1Y.\u0011CB.\u0010~\u00a0\u00fc*\u00b3*\u00aa\u0012\u00e2p\u00b3;\u0091\u001b'\u0019";
                    var12_7 = "\u0087\u00b4!:\u0005\u0081w\OBFSTR\u0014\u00a2\u000f\u008d\u00d4p\u0083\u0010\u00beU\u009d\u00f3\u00aeY8%OK\u00fc\u00b4\u00eb\u0084a\u00e7\b\u0014\u00a1Y.\u0011CB.\u0010~\u00a0\u00fc*\u00b3*\u00aa\u0012\u00e2p\u00b3;\u0091\u001b'\u0019".length();
                    var9_8 = 16;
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
                        var5_4[var11_5++] = EnumHolder23.a(var13_10).intern();
                        if ((var8_9 += var9_8) < var12_7) {
                            var9_8 = var10_6.charAt(var8_9);
                            ** continue;
                        }
                        var10_6 = "\u0087\u00b4!:\u0005\u0081w\ncS\u0018Js\u00cb\u00d8A\b\u00b5Uy\b\u0099st\u00d1";
                        var12_7 = "\u0087\u00b4!:\u0005\u0081w\ncS\u0018Js\u00cb\u00d8A\b\u00b5Uy\b\u0099st\u00d1".length();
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
                        var5_4[var11_5++] = EnumHolder23.a(var13_10).intern();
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
        var2_13 = -71537848888655552L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        ** while (true)
        EnumHolder23.b = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[WatermarkWidget] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
        EnumHolder23.NONE = new EnumHolder23(var5_4[WatermarkWidget], 0);
        EnumHolder23.DISABLE_CLICKS = new EnumHolder23(var5_4[1], 1);
        EnumHolder23.STRICT_NCP = new EnumHolder23(var5_4[4], WatermarkWidget);
        EnumHolder23.STRICT_NCP_2 = new EnumHolder23(var5_4[0], 3);
        EnumHolder23.MATRIX_NCP = new EnumHolder23(var5_4[3], 4);
        EnumHolder23.LEGIT = new EnumHolder23(var5_4[5], 5);
        EnumHolder23.r = EnumHolder23.R(var16Fixall);
        EnumHolder23.i = EnumEntriesKt.enumEntries((Enum[])EnumHolder23.r);
    }

    public static void y(String[] stringArray) {
        J = stringArray;
    }

    public static String[] E() {
        return J;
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

