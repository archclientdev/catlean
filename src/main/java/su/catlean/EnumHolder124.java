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

final class EnumHolder124
extends Enum {
    public static final EnumHolder124 GAPPLE_SHIELD;
    public static final EnumHolder124 BALL_SHIELD;
    public static final EnumHolder124 GAPPLE_BALL;
    public static final EnumHolder124 BALL_TOTEM;
    public static final EnumHolder124 TOTEM_TOTEM;
    public static final EnumHolder124 BALL_BALL;
    public static final EnumHolder124 CUSTOM;
    private static final EnumHolder124[] l;
    private static final EnumEntries C;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder124() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder124[] values() {
        return (EnumHolder124[])l.clone();
    }

    public static EnumHolder124 valueOf(String value) {
        return Enum.valueOf(EnumHolder124.class, value);
    }

    @NotNull
    public static EnumEntries U() {
        return C;
    }

    private static final EnumHolder124[] c(long l10) {
        l10 = a ^ l10;
        long cfr_ignored_0 = 0x10A791BF48ACF080L ^ l10;
        EnumHolder124[] u0Array = new EnumHolder124[7];
        u0Array[0] = GAPPLE_SHIELD;
        u0Array[1] = BALL_SHIELD;
        u0Array[WatermarkWidget] = GAPPLE_BALL;
        u0Array[3] = BALL_TOTEM;
        u0Array[4] = TOTEM_TOTEM;
        u0Array[5] = BALL_BALL;
        long cfr_ignoredFixall = 0x6AB75034EA3EC23DL ^ l10;
        u0Array[6] = CUSTOM;
        return u0Array;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        EnumHolder124.a = KeyCombiner.a(8071992651116828208L, 7863607200171865141L, MethodHandles.lookup().lookupClass()).a(180215633152508L);
                        var20 = EnumHolder124.a ^ 83640739175838L;
                        var22Fixall = var20 ^ 21990829902977L;
                        var12_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var13_3 = 1; var13_3 < 8; ++var13_3) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var13_3] = (byte)(var20 << var13_3 * 8 >>> 56);
                        }
                        var12_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var11_4 = new String[7];
                        var17_5 = 0;
                        var16_6 = "\u008eW\u00cd\u00eba\u008f!\u00ef\u00f4\u00d2\r\u00fc\u0003z\u00a9\u0017\u0010\u0013\u00c1S\u00d0;\u008a0;\u00eb>7E=\u0004\u007f(\u0010\u00ff\u00f3_\u000b\u00cb\u00c7O\u009a\u001b\u0081(T\nS\u00d7\u0083\bW\u00d5\u00d7\u00c8\u00e7\u00c0T\u00f1\u0010\u007f/\u00c3\u00be\u0099<\u00ff\u00b8\u00d1\u0094\bh\u0095W\u00a5D";
                        var18_7 = "\u008eW\u00cd\u00eba\u008f!\u00ef\u00f4\u00d2\r\u00fc\u0003z\u00a9\u0017\u0010\u0013\u00c1S\u00d0;\u008a0;\u00eb>7E=\u0004\u007f(\u0010\u00ff\u00f3_\u000b\u00cb\u00c7O\u009a\u001b\u0081(T\nS\u00d7\u0083\bW\u00d5\u00d7\u00c8\u00e7\u00c0T\u00f1\u0010\u007f/\u00c3\u00be\u0099<\u00ff\u00b8\u00d1\u0094\bh\u0095W\u00a5D".length();
                        var15_8 = 16;
                        var14_9 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var14_9;
                            ReflectionUtil156 = var16_6.substring(Internal36, Internal36 + var15_8);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var11_4[var17_5++] = EnumHolder124.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            var16_6 = "\u008e>\u0001\u00deyu\u00a1b\u00c9\u0092\u00ab\u00af\u00f4\u00d7\u001f\u0082\u0010?\u0018\u008eU\u00a8\u00c1\u00d0%\u00ce\u00ccm\u001d\u001f\u0006k\u00e4";
                            var18_7 = "\u008e>\u0001\u00deyu\u00a1b\u00c9\u0092\u00ab\u00af\u00f4\u00d7\u001f\u0082\u0010?\u0018\u008eU\u00a8\u00c1\u00d0%\u00ce\u00ccm\u001d\u001f\u0006k\u00e4".length();
                            var15_8 = 16;
                            var14_9 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var14_9;
                                ReflectionUtil156 = var16_6.substring(EnumHolder137, EnumHolder137 + var15_8);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var11_4[var17_5++] = EnumHolder124.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_10 = var12_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl52:
                        // 1 sources

                        ** continue;
                    }
                }
                EnumHolder124.d = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[3];
                var3_14 = 0;
                var4_15 = "\u00b8\n\u00f27c\u00eb\u00d6\u0096j\u0015\u008f\u00df\u00b4\u00faI\u00a6\u00d4\u00f8\u00d9\u00be\u00fe\u00a2\u001a6";
                var5_16 = "\u00b8\n\u00f27c\u00eb\u00d6\u0096j\u0015\u008f\u00df\u00b4\u00faI\u00a6\u00d4\u00f8\u00d9\u00be\u00fe\u00a2\u001a6".length();
                var2_17 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl72:
                // 1 sources

                while (true) {
                    var6_13[v10] = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
                    if (var2_17 < var5_16) ** continue;
                    break block16;
                    break;
                }
            }
            var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
            v10 = var3_14++;
            var8_19 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            ** while (true)
        }
        EnumHolder124.b = var6_13;
        EnumHolder124.c = new Integer[3];
        EnumHolder124.GAPPLE_SHIELD = new EnumHolder124(var11_4[5], 0);
        EnumHolder124.BALL_SHIELD = new EnumHolder124(var11_4[WatermarkWidget], 1);
        EnumHolder124.GAPPLE_BALL = new EnumHolder124(var11_4[1], WatermarkWidget);
        EnumHolder124.BALL_TOTEM = new EnumHolder124(var11_4[4], 3);
        EnumHolder124.TOTEM_TOTEM = new EnumHolder124(var11_4[0], 4);
        EnumHolder124.BALL_BALL = new EnumHolder124(var11_4[6], 5);
        4135100700487072294L ^ var20;
        EnumHolder124.CUSTOM = new EnumHolder124(var11_4[3], 6);
        EnumHolder124.l = EnumHolder124.c(var22Fixall);
        EnumHolder124.C = EnumEntriesKt.enumEntries((Enum[])EnumHolder124.l);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3978;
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
                throw new RuntimeException("su/catlean/EnumHolder124", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EnumHolder124.c[n11] = n12;
        }
        return c[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EnumHolder124.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EnumHolder124" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EnumHolder124.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

