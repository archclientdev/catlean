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

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class EnumHolder105
extends Enum {
    private final float q;
    private final float R;
    private final float r;
    private final float S;
    public static final EnumHolder105 SMOKE;
    public static final EnumHolder105 CIRCLE;
    public static final EnumHolder105 CRACK;
    public static final EnumHolder105 CLOUD;
    public static final EnumHolder105 DOLLAR;
    public static final EnumHolder105 DROP;
    public static final EnumHolder105 FIREFLY;
    public static final EnumHolder105 FIREFLY_ALT;
    public static final EnumHolder105 HEART;
    public static final EnumHolder105 SNOWFLAKE;
    public static final EnumHolder105 STAR;
    public static final EnumHolder105 TRIANGLE1;
    public static final EnumHolder105 TRIANGLE2;
    public static final EnumHolder105 TRIANGLE3;
    public static final EnumHolder105 TRIANGLE4;
    public static final EnumHolder105 HALO;
    public static final EnumHolder105 TRIANGLE5;
    private static final /* synthetic */ EnumHolder105[] h;
    private static final /* synthetic */ EnumEntries w;
    private static boolean F;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder105(float f11, float f12) {
        void var6_4;
        void var5_3;
        void var2_-1;
        void var1_-1;
        this.q = f11;
        this.R = f12;
        this.r = var5_3;
        this.S = var6_4;
    }

    public final float Z() {
        return this.q;
    }

    public final float q() {
        return this.R;
    }

    public final float n() {
        return this.r;
    }

    public final float k() {
        return this.S;
    }

    public static EnumHolder105[] values() {
        return (EnumHolder105[])h.clone();
    }

    public static EnumHolder105 valueOf(String value) {
        return Enum.valueOf(EnumHolder105.class, value);
    }

    @NotNull
    public static EnumEntries I() {
        return w;
    }

    private static final /* synthetic */ EnumHolder105[] w(int n10, int n11, char c10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ a;
        long cfr_ignored_0 = 0x2C7ADCD3F96A6BBEL ^ l10;
        EnumHolder105[] q7Array = new EnumHolder105[17];
        q7Array[0] = SMOKE;
        q7Array[1] = CIRCLE;
        q7Array[WatermarkWidget] = CRACK;
        q7Array[3] = CLOUD;
        q7Array[4] = DOLLAR;
        q7Array[5] = DROP;
        long cfr_ignoredFixall = 0x1BC17BD205CDE59CL ^ l10;
        q7Array[6] = FIREFLY;
        long cfr_ignored_2 = 0x391234EA98A2C795L ^ l10;
        q7Array[7] = FIREFLY_ALT;
        long cfr_ignored_3 = 0x4084D2A6CEA72F79L ^ l10;
        q7Array[8] = HEART;
        long cfr_ignored_4 = 0x41ECAAE73F1F2091L ^ l10;
        q7Array[9] = SNOWFLAKE;
        long cfr_ignored_5 = 0x410356DF78E589CEL ^ l10;
        q7Array[10] = STAR;
        long cfr_ignored_6 = 0x38183CB9C3E78316L ^ l10;
        q7Array[11] = TRIANGLE1;
        long cfr_ignored_7 = 0x440C6628AB62DB86L ^ l10;
        q7Array[12] = TRIANGLE2;
        long cfr_ignored_8 = 0x78465E8FC40902C3L ^ l10;
        q7Array[13] = TRIANGLE3;
        long cfr_ignored_9 = 0x1BA4DA954ED9ACCL ^ l10;
        q7Array[14] = TRIANGLE4;
        long cfr_ignored_10 = 0x2699BBE45C0517E6L ^ l10;
        q7Array[15] = HALO;
        long cfr_ignored_11 = 0x3BE93AE961ECEC9FL ^ l10;
        q7Array[16] = TRIANGLE5;
        return q7Array;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block22: {
            block21: {
                block20: {
                    block19: {
                        EnumHolder105.a = KeyCombiner.a(3289699681189568516L, 4276491573318209362L, MethodHandles.lookup().lookupClass()).a(265427872841410L);
                        var20 = EnumHolder105.a ^ 80412204684578L;
                        EnumHolder135 = var20 ^ 75847382902603L;
                        var22Fixall = (int)(EnumHolder135 >>> 32);
                        var23_2 = (int)(EnumHolder135 << 32 >>> 48);
                        var24_3 = (int)(EnumHolder135 << 48 >>> 48);
                        if (!true) {
                            ReflectionInterop.a("A", (boolean)true, (long)-6500133188358531069L, (long)var20);
                        }
                        var12_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var13_5 = 1; var13_5 < 8; ++var13_5) {
                            Internal36 = Internal36;
                            Internal36[var13_5] = (byte)(var20 << var13_5 * 8 >>> 56);
                        }
                        var12_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var11_6 = new String[17];
                        var17_7 = 0;
                        var16_8 = "\u00e4\u0091\u001b\u0011\u00f4,\u00920\u00e2\u00f0\u0019\u00b3\u00e0\u00fb\u009fG\b\u00a7\u00e2oI\u00e0\u00e0\u00c2\u00b6\u0010\u00c5!\u0010d\u0014$\u00e9\u0019kh)\u00d4\u001b\u00a7>\u0017\bL\u00a7\u0012TamG\u00fc\b8h\u00f9\u00b8^\u008b;\u00fa\b\u00e2I\u00c8\u009b\u00cb\u00d0\u00a7\u0099\u0010\u00e4\u0091\u001b\u0011\u00f4,\u00920&\u00d72(\t\u0010\u00dd\u00a8\b\u00e4\u0089S\u00f7_mb\u00f7\b\u00c5b\u007fT\u00ff\u00d1\u0088S\u0010\u00e4\u0091\u001b\u0011\u00f4,\u00920\u00d8K\u00ff\u008d\u00e5\u00ca\u0092\u00b2\u0010\u00cd\u00a6\u0097\u00e4\u00d5\u0082\u00a2\u0091\u0000Jj\u00d2\u0094$\u00f2\u00d7\b\u000eh\u001c|\u00f5\u00df\u00be~\u0010\u00e4\u0091\u001b\u0011\u00f4,\u00920\u008e\u00a3G\u00b0\u00aa\u00a9+\u00e1\u0010\u00e4\u0091\u001b\u0011\u00f4,\u00920\u00a1tj\u00b8,\u0084\u00df\u009a\b\n,V\u0096\u0002\u00e6c\u0011";
                        var18_9 = "\u00e4\u0091\u001b\u0011\u00f4,\u00920\u00e2\u00f0\u0019\u00b3\u00e0\u00fb\u009fG\b\u00a7\u00e2oI\u00e0\u00e0\u00c2\u00b6\u0010\u00c5!\u0010d\u0014$\u00e9\u0019kh)\u00d4\u001b\u00a7>\u0017\bL\u00a7\u0012TamG\u00fc\b8h\u00f9\u00b8^\u008b;\u00fa\b\u00e2I\u00c8\u009b\u00cb\u00d0\u00a7\u0099\u0010\u00e4\u0091\u001b\u0011\u00f4,\u00920&\u00d72(\t\u0010\u00dd\u00a8\b\u00e4\u0089S\u00f7_mb\u00f7\b\u00c5b\u007fT\u00ff\u00d1\u0088S\u0010\u00e4\u0091\u001b\u0011\u00f4,\u00920\u00d8K\u00ff\u008d\u00e5\u00ca\u0092\u00b2\u0010\u00cd\u00a6\u0097\u00e4\u00d5\u0082\u00a2\u0091\u0000Jj\u00d2\u0094$\u00f2\u00d7\b\u000eh\u001c|\u00f5\u00df\u00be~\u0010\u00e4\u0091\u001b\u0011\u00f4,\u00920\u008e\u00a3G\u00b0\u00aa\u00a9+\u00e1\u0010\u00e4\u0091\u001b\u0011\u00f4,\u00920\u00a1tj\u00b8,\u0084\u00df\u009a\b\n,V\u0096\u0002\u00e6c\u0011".length();
                        var15_10 = 16;
                        var14_11 = -1;
lbl29:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var14_11;
                            EnumHolder136 = var16_8.substring(ReflectionUtil156, ReflectionUtil156 + var15_10);
                            EnumHolder137 = -1;
                            break block19;
                            break;
                        }
lbl34:
                        // 1 sources

                        while (true) {
                            var11_6[var17_7++] = EnumHolder105.a(var19_12).intern();
                            if ((var14_11 += var15_10) < var18_9) {
                                var15_10 = var16_8.charAt(var14_11);
                                ** continue;
                            }
                            var16_8 = "\u0087\u0082\u00b1\u0004\u00e2\u00fb\u00e1\u00ed\bh\u00c4\u00e4\u008a3N\u00dd?";
                            var18_9 = "\u0087\u0082\u00b1\u0004\u00e2\u00fb\u00e1\u00ed\bh\u00c4\u00e4\u008a3N\u00dd?".length();
                            var15_10 = 8;
                            var14_11 = -1;
lbl43:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var14_11;
                                EnumHolder136 = var16_8.substring(ReflectionUtil157, ReflectionUtil157 + var15_10);
                                EnumHolder137 = 0;
                                break block19;
                                break;
                            }
                            break;
                        }
lbl48:
                        // 1 sources

                        while (true) {
                            var11_6[var17_7++] = EnumHolder105.a(var19_12).intern();
                            if ((var14_11 += var15_10) < var18_9) {
                                var15_10 = var16_8.charAt(var14_11);
                                ** continue;
                            }
                            break block20;
                            break;
                        }
                    }
                    var19_12 = var12_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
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
                EnumHolder105.d = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[23];
                var3_16 = 0;
                var4_17 = "\u00c4\u00e0\u00ed\u0081E\u00900\u0005\u001bO\u00cc\u00bf\u0094\u008b05\u00e5qA\u009c\u008ay:dG]\u001fI\u001d\u009c&\u0086\\\u00b8\u0018\u00f25\u00ffvd\u00b7\u000b\u00aaKJ\u00b5\u00e1@\u00e0\u001e\u00bdt\u00a3\u00fep\u00f1=\u0014\u0010\u00e2\u00c0W!\u0088\u0016BeUH\u008a|@\u00c7d@\u00de\u008d\u00e2\u001a\u009e_\u00aa\u0016\u0001\u00cd\u00f2]\u00ac\u0099\u0087_\u00dfr\u0016\u00ea\u00c3\u0093>\u00c9\u0086\u0080p]S\u00d1\u009a\u0082\u00b3\u00b1\u00ac\u0001\u0014h\u00b5W\u00cc\u007f\u00abX7\u00cbW%'\u009e\u00ed\u00b2`\u009c\u008e_\u000b\u0005\u00e1\u00d5}\u00ecZ\u00b1\u009f>\u00b9*#\u0010\u008b,[\u00ac\u00d1\u0083\u008a\u00b5*\u00da,\u00f5\u00d3\u007f6\u00cbU\u0088yT?T\u00e2";
                var5_18 = "\u00c4\u00e0\u00ed\u0081E\u00900\u0005\u001bO\u00cc\u00bf\u0094\u008b05\u00e5qA\u009c\u008ay:dG]\u001fI\u001d\u009c&\u0086\\\u00b8\u0018\u00f25\u00ffvd\u00b7\u000b\u00aaKJ\u00b5\u00e1@\u00e0\u001e\u00bdt\u00a3\u00fep\u00f1=\u0014\u0010\u00e2\u00c0W!\u0088\u0016BeUH\u008a|@\u00c7d@\u00de\u008d\u00e2\u001a\u009e_\u00aa\u0016\u0001\u00cd\u00f2]\u00ac\u0099\u0087_\u00dfr\u0016\u00ea\u00c3\u0093>\u00c9\u0086\u0080p]S\u00d1\u009a\u0082\u00b3\u00b1\u00ac\u0001\u0014h\u00b5W\u00cc\u007f\u00abX7\u00cbW%'\u009e\u00ed\u00b2`\u009c\u008e_\u000b\u0005\u00e1\u00d5}\u00ecZ\u00b1\u009f>\u00b9*#\u0010\u008b,[\u00ac\u00d1\u0083\u008a\u00b5*\u00da,\u00f5\u00d3\u007f6\u00cbU\u0088yT?T\u00e2".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    v11 = var6_15;
                    v12 = var3_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block21;
                    break;
                }
lbl85:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "\u0086\u00f6fZ\u00955\u0094\u0017j\u0002\u00e8P\u00f6B^\u00cb";
                    var5_18 = "\u0086\u00f6fZ\u00955\u0094\u0017j\u0002\u00e8P\u00f6B^\u00cb".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        v11 = var6_15;
                        v12 = var3_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block21;
                        break;
                    }
                    break;
                }
lbl98:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    break block22;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl111:
                // 1 sources

                ** continue;
            }
        }
        EnumHolder105.b = var6_15;
        EnumHolder105.c = new Integer[23];
        EnumHolder105.SMOKE = new EnumHolder105(var11_6[3], 0, 0.0f, 0.0f, 0.3906f, 0.3906f);
        EnumHolder105.CIRCLE = new EnumHolder105(var11_6[7], 1, 0.3906f, 0.0f, 0.6406f, 0.25f);
        EnumHolder105.CRACK = new EnumHolder105(var11_6[1], WatermarkWidget, 0.6406f, 0.0f, 0.8906f, 0.25f);
        EnumHolder105.CLOUD = new EnumHolder105(var11_6[16], 3, 0.8906f, 0.0f, 0.9531f, 0.0625f);
        EnumHolder105.DOLLAR = new EnumHolder105(var11_6[5], 4, 0.8906f, 0.0625f, 0.9531f, 0.125f);
        EnumHolder105.DROP = new EnumHolder105(var11_6[8], 5, 0.8906f, 0.125f, 0.9531f, 0.1875f);
        792086404819942441L ^ var20;
        EnumHolder105.FIREFLY = new EnumHolder105(var11_6[15], 6, 0.8906f, 0.1875f, 0.9531f, 0.25f);
        1196124252325920839L ^ var20;
        EnumHolder105.FIREFLY_ALT = new EnumHolder105(var11_6[10], 7, 0.3906f, 0.25f, 0.4531f, 0.3125f);
        5102807678184695506L ^ var20;
        EnumHolder105.HEART = new EnumHolder105(var11_6[14], 8, 0.4531f, 0.25f, 0.5156f, 0.3125f);
        5511705907518858465L ^ var20;
        EnumHolder105.SNOWFLAKE = new EnumHolder105(var11_6[WatermarkWidget], 9, 0.5156f, 0.25f, 0.5781f, 0.3125f);
        6352836748111865530L ^ var20;
        EnumHolder105.STAR = new EnumHolder105(var11_6[4], 10, 0.5781f, 0.25f, 0.6406f, 0.3125f);
        1335098699806875511L ^ var20;
        EnumHolder105.TRIANGLE1 = new EnumHolder105(var11_6[6], 11, 0.6406f, 0.25f, 0.7031f, 0.3125f);
        5282869924294812005L ^ var20;
        EnumHolder105.TRIANGLE2 = new EnumHolder105(var11_6[0], 12, 0.7031f, 0.25f, 0.7656f, 0.3125f);
        1001337424275076938L ^ var20;
        EnumHolder105.TRIANGLE3 = new EnumHolder105(var11_6[13], 13, 0.7656f, 0.25f, 0.8281f, 0.3125f);
        5864833728214671094L ^ var20;
        EnumHolder105.TRIANGLE4 = new EnumHolder105(var11_6[9], 14, 0.8281f, 0.25f, 0.8906f, 0.3125f);
        8308120278035279153L ^ var20;
        EnumHolder105.HALO = new EnumHolder105(var11_6[11], 15, 0.8906f, 0.25f, 0.9531f, 0.3096f);
        2806054859913024053L ^ var20;
        EnumHolder105.TRIANGLE5 = new EnumHolder105(var11_6[12], 16, 0.3906f, 0.3125f, 0.4531f, 0.3701f);
        EnumHolder105.h = EnumHolder105.w(var22Fixall, var23_2, (char)var24_3);
        EnumHolder105.w = EnumEntriesKt.enumEntries((Enum[])EnumHolder105.h);
    }

    public static void x(boolean bl2) {
        F = bl2;
    }

    public static boolean E() {
        return F;
    }

    public static boolean D() {
        boolean bl2 = EnumHolder105.E();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw EnumHolder105.a(numberFormatException);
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

    private static int a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x572E;
        if (c[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = b[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EnumHolder105", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EnumHolder105.c[n11] = n12;
        }
        return c[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EnumHolder105.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/EnumHolder105" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EnumHolder105.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

