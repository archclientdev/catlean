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

public final class EnumHolder134
extends Enum {
    public static final EnumHolder134 NORMAL;
    public static final EnumHolder134 SILENT;
    public static final EnumHolder134 INVENTORY_SILENT;
    public static final EnumHolder134 INVENTORY_NORMAL;
    public static final EnumHolder134 SILENT_FULL;
    public static final EnumHolder134 NORMAL_FULL;
    private static final /* synthetic */ EnumHolder134[] C;
    private static final /* synthetic */ EnumEntries d;
    private static String[] s;
    private static final long a;
    private static final long b;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder134() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder134[] values() {
        return (EnumHolder134[])C.clone();
    }

    public static EnumHolder134 valueOf(String value) {
        return Enum.valueOf(EnumHolder134.class, value);
    }

    @NotNull
    public static EnumEntries f() {
        return d;
    }

    private static final /* synthetic */ EnumHolder134[] n(long l10) {
        l10 = a ^ l10;
        EnumHolder134[] uwArray = new EnumHolder134[(int)b];
        uwArray[0] = NORMAL;
        uwArray[1] = SILENT;
        uwArray[WatermarkWidget] = INVENTORY_SILENT;
        uwArray[3] = INVENTORY_NORMAL;
        uwArray[4] = SILENT_FULL;
        uwArray[5] = NORMAL_FULL;
        return uwArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block15: {
            block14: {
                block13: {
                    EnumHolder134.a = KeyCombiner.a(4865041432376081202L, 7741459307655073281L, MethodHandles.lookup().lookupClass()).a(5575359674320L);
                    var14 = EnumHolder134.a ^ 66698174627042L;
                    var16Fixall = var14 ^ 130549304581583L;
                    if (ReflectionInterop.a("A", (long)1791135735485666920L, (long)var14) != null) {
                        ReflectionInterop.a("A", (Object)new String[5], (long)1837011018618332062L, (long)var14);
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
                    var10_6 = "\u00e1\u00f9\u00c4\u00a8\u00ae\u001aM\u0001\b\u000f\u001au\u00f6\u00c9\u00c1\u000b\u0017\u0018\u00e6\bL:\u00f1\u0002\u00cc\u00bf5\u00e3b\u001b\u0098P\u00ff\u008c\u0006\u00ca\u00a6?|$\u0081@\u0010sN\u00db-G\u00d6S\u00fb\u00d7\u00cd\u009b3!\u008f\u009b\u00af";
                    var12_7 = "\u00e1\u00f9\u00c4\u00a8\u00ae\u001aM\u0001\b\u000f\u001au\u00f6\u00c9\u00c1\u000b\u0017\u0018\u00e6\bL:\u00f1\u0002\u00cc\u00bf5\u00e3b\u001b\u0098P\u00ff\u008c\u0006\u00ca\u00a6?|$\u0081@\u0010sN\u00db-G\u00d6S\u00fb\u00d7\u00cd\u009b3!\u008f\u009b\u00af".length();
                    var9_8 = 8;
                    var8_9 = -1;
lbl23:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var8_9;
                        ReflectionUtil156 = var10_6.substring(Internal36, Internal36 + var9_8);
                        EnumHolder136 = -1;
                        break block13;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var5_4[var11_5++] = EnumHolder134.a(var13_10).intern();
                        if ((var8_9 += var9_8) < var12_7) {
                            var9_8 = var10_6.charAt(var8_9);
                            ** continue;
                        }
                        var10_6 = "lU#}\u00ec1Z<\\\u0083#\u0019c\u00ca\u00e9\u00ff\u0018\u00e6\bL:\u00f1\u0002\u00cc\u00bf\u00f0S\u0006\u008d\u00e9u\u00e3\u00a0?\u00f4\u00f1\u00b3!\u0014G\f";
                        var12_7 = "lU#}\u00ec1Z<\\\u0083#\u0019c\u00ca\u00e9\u00ff\u0018\u00e6\bL:\u00f1\u0002\u00cc\u00bf\u00f0S\u0006\u008d\u00e9u\u00e3\u00a0?\u00f4\u00f1\u00b3!\u0014G\f".length();
                        var9_8 = 16;
                        var8_9 = -1;
lbl37:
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
lbl42:
                    // 1 sources

                    while (true) {
                        var5_4[var11_5++] = EnumHolder134.a(var13_10).intern();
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
lbl54:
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
lbl66:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_13 = -7568060402267717224L;
        var4_14 = var0_11.doFinal(new byte[]{(byte)(var2_13 >>> 56), (byte)(var2_13 >>> 48), (byte)(var2_13 >>> 40), (byte)(var2_13 >>> 32), (byte)(var2_13 >>> 24), (byte)(var2_13 >>> 16), (byte)(var2_13 >>> 8), (byte)var2_13});
        ** while (true)
        EnumHolder134.b = ((long)var4_14[0] & 255L) << 56 | ((long)var4_14[1] & 255L) << 48 | ((long)var4_14[WatermarkWidget] & 255L) << 40 | ((long)var4_14[3] & 255L) << 32 | ((long)var4_14[4] & 255L) << 24 | ((long)var4_14[5] & 255L) << 16 | ((long)var4_14[6] & 255L) << 8 | (long)var4_14[7] & 255L;
        EnumHolder134.NORMAL = new EnumHolder134(var5_4[1], 0);
        EnumHolder134.SILENT = new EnumHolder134(var5_4[0], 1);
        EnumHolder134.INVENTORY_SILENT = new EnumHolder134(var5_4[5], WatermarkWidget);
        EnumHolder134.INVENTORY_NORMAL = new EnumHolder134(var5_4[WatermarkWidget], 3);
        EnumHolder134.SILENT_FULL = new EnumHolder134(var5_4[4], 4);
        EnumHolder134.NORMAL_FULL = new EnumHolder134(var5_4[3], 5);
        EnumHolder134.C = EnumHolder134.n(var16Fixall);
        EnumHolder134.d = EnumEntriesKt.enumEntries((Enum[])EnumHolder134.C);
    }

    public static void m(String[] stringArray) {
        s = stringArray;
    }

    public static String[] L() {
        return s;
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

