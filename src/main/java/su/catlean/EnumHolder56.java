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
import su.catlean.EnumHolder105;
import su.catlean.ReflectionInterop;

public final class EnumHolder56
extends Enum {
    @NotNull
    private final EnumHolder105 u;
    public static final EnumHolder56 ARROWSFixall;
    public static final EnumHolder56 ARROWS_2;
    public static final EnumHolder56 ARROWS_3;
    public static final EnumHolder56 ARROWS_4;
    public static final EnumHolder56 ARROWS_5;
    public static final EnumHolder56 LINES;
    private static final EnumHolder56[] w;
    private static final EnumEntries C;
    private static String[] U;
    private static final long a;
    private static final long b;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder56() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.u = var3_2;
    }

    @NotNull
    public final EnumHolder105 b() {
        return this.u;
    }

    public static EnumHolder56[] values() {
        return (EnumHolder56[])w.clone();
    }

    public static EnumHolder56 valueOf(String value) {
        return Enum.valueOf(EnumHolder56.class, value);
    }

    @NotNull
    public static EnumEntries k() {
        return C;
    }

    private static final EnumHolder56[] D(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
        EnumHolder56[] giArray = new EnumHolder56[(int)b];
        giArray[0] = ARROWSFixall;
        giArray[1] = ARROWS_2;
        giArray[WatermarkWidget] = ARROWS_3;
        giArray[3] = ARROWS_4;
        giArray[4] = ARROWS_5;
        giArray[5] = LINES;
        return giArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block15: {
            block14: {
                block13: {
                    EnumHolder56.a = KeyCombiner.a(2391072346822905077L, 3238951748812055197L, MethodHandles.lookup().lookupClass()).a(134572553977511L);
                    var14 = EnumHolder56.a ^ 134673287029529L;
                    EnumHolder135 = var14 ^ 4338902691307L;
                    var16Fixall = (int)(EnumHolder135 >>> 48);
                    var17_2 = (int)(EnumHolder135 << 16 >>> 48);
                    var18_3 = (int)(EnumHolder135 << 32 >>> 32);
                    if (ReflectionInterop.a("A", (long)-6430848424156184376L, (long)var14) != null) {
                        ReflectionInterop.a("A", (Object)new String[4], (long)-6477778410812540658L, (long)var14);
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
                    var10_8 = ">#\u008d\u000f\u00e0\u00fb\u00a3\u00af0\u00c6\u0084\u0095t\u00f9\u0010U\u0010\u0098\u00ac1\u00ec\u0086@c-s\u001c$\u0080BN\r\u0005\u0010\u0086[\u00e14\u008ey\u00b5\u008b7f\u001b\u00bf\u0090\u00c8\u00a6)\u0010\u0093\u00e3i\u00aeJ\u009e\u001aX3\f\u00a7\u00c8F\u00b8u\u00b4";
                    var12_9 = ">#\u008d\u000f\u00e0\u00fb\u00a3\u00af0\u00c6\u0084\u0095t\u00f9\u0010U\u0010\u0098\u00ac1\u00ec\u0086@c-s\u001c$\u0080BN\r\u0005\u0010\u0086[\u00e14\u008ey\u00b5\u008b7f\u001b\u00bf\u0090\u00c8\u00a6)\u0010\u0093\u00e3i\u00aeJ\u009e\u001aX3\f\u00a7\u00c8F\u00b8u\u00b4".length();
                    var9_10 = 16;
                    var8_11 = -1;
lbl27:
                    // WatermarkWidget sources

                    while (true) {
                        ReflectionUtil156 = ++var8_11;
                        EnumHolder136 = var10_8.substring(ReflectionUtil156, ReflectionUtil156 + var9_10);
                        EnumHolder137 = -1;
                        break block13;
                        break;
                    }
lbl32:
                    // 1 sources

                    while (true) {
                        var5_6[var11_7++] = EnumHolder56.a(var13_12).intern();
                        if ((var8_11 += var9_10) < var12_9) {
                            var9_10 = var10_8.charAt(var8_11);
                            ** continue;
                        }
                        var10_8 = "\u00b6d\u00d5R\u00cb\u00d7\u00e1\u00b4\u0010\u001br\u00cdrg\"\u00ca\u0000*T\u00886\u009f<P\u0084";
                        var12_9 = "\u00b6d\u00d5R\u00cb\u00d7\u00e1\u00b4\u0010\u001br\u00cdrg\"\u00ca\u0000*T\u00886\u009f<P\u0084".length();
                        var9_10 = 8;
                        var8_11 = -1;
lbl41:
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
lbl46:
                    // 1 sources

                    while (true) {
                        var5_6[var11_7++] = EnumHolder56.a(var13_12).intern();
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
lbl58:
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
lbl70:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var2_15 = 9190261900373401851L;
        var4_16 = var0_13.doFinal(new byte[]{(byte)(var2_15 >>> 56), (byte)(var2_15 >>> 48), (byte)(var2_15 >>> 40), (byte)(var2_15 >>> 32), (byte)(var2_15 >>> 24), (byte)(var2_15 >>> 16), (byte)(var2_15 >>> 8), (byte)var2_15});
        ** while (true)
        EnumHolder56.b = ((long)var4_16[0] & 255L) << 56 | ((long)var4_16[1] & 255L) << 48 | ((long)var4_16[WatermarkWidget] & 255L) << 40 | ((long)var4_16[3] & 255L) << 32 | ((long)var4_16[4] & 255L) << 24 | ((long)var4_16[5] & 255L) << 16 | ((long)var4_16[6] & 255L) << 8 | (long)var4_16[7] & 255L;
        EnumHolder56.ARROWSFixall = new EnumHolder56(var5_6[0], 0, EnumHolder105.TRIANGLE1);
        EnumHolder56.ARROWS_2 = new EnumHolder56(var5_6[5], 1, EnumHolder105.TRIANGLE2);
        EnumHolder56.ARROWS_3 = new EnumHolder56(var5_6[3], WatermarkWidget, EnumHolder105.TRIANGLE3);
        EnumHolder56.ARROWS_4 = new EnumHolder56(var5_6[1], 3, EnumHolder105.TRIANGLE4);
        EnumHolder56.ARROWS_5 = new EnumHolder56(var5_6[WatermarkWidget], 4, EnumHolder105.TRIANGLE5);
        EnumHolder56.LINES = new EnumHolder56(var5_6[4], 5, EnumHolder105.TRIANGLE1);
        EnumHolder56.w = EnumHolder56.D((short)var16Fixall, (short)var17_2, var18_3);
        EnumHolder56.C = EnumEntriesKt.enumEntries((Enum[])EnumHolder56.w);
    }

    public static void X(String[] stringArray) {
        U = stringArray;
    }

    public static String[] M() {
        return U;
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

