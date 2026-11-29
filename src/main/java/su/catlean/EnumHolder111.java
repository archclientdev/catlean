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
import su.catlean.EnumHolder105;

public final class EnumHolder111
extends Enum {
    @NotNull
    private final EnumHolder105 J;
    public static final EnumHolder111 STAR;
    public static final EnumHolder111 FIRE_FLY;
    public static final EnumHolder111 DOLLAR;
    public static final EnumHolder111 HEART;
    public static final EnumHolder111 SNOW_FLAKE;
    public static final EnumHolder111 DROP;
    public static final EnumHolder111 CLOUD;
    private static final /* synthetic */ EnumHolder111[] H;
    private static final /* synthetic */ EnumEntries s;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder111() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.J = var3_2;
    }

    @NotNull
    public final EnumHolder105 A() {
        return this.J;
    }

    public static EnumHolder111[] values() {
        return (EnumHolder111[])H.clone();
    }

    public static EnumHolder111 valueOf(String value) {
        return Enum.valueOf(EnumHolder111.class, value);
    }

    @NotNull
    public static EnumEntries q() {
        return s;
    }

    private static final /* synthetic */ EnumHolder111[] X(long l10) {
        l10 = a ^ l10;
        long cfr_ignored_0 = 0x5FBD0AFD2F0F030CL ^ l10;
        EnumHolder111[] rqArray = new EnumHolder111[7];
        rqArray[0] = STAR;
        rqArray[1] = FIRE_FLY;
        rqArray[WatermarkWidget] = DOLLAR;
        rqArray[3] = HEART;
        rqArray[4] = SNOW_FLAKE;
        rqArray[5] = DROP;
        long cfr_ignoredFixall = 0x751195AFD86D8468L ^ l10;
        rqArray[6] = CLOUD;
        return rqArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        EnumHolder111.a = KeyCombiner.a(9148619927258700950L, 1792530869962097868L, MethodHandles.lookup().lookupClass()).a(119821547564933L);
                        var20 = EnumHolder111.a ^ 45539538981573L;
                        var22Fixall = var20 ^ 134918225959170L;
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
                        var16_6 = "\u00f1q\u008drj\u0002x\u0015\b\u00c4\u009f8ML1\u00d7\u0010\b/\u0097!\u00d7\u008b\u008d\u00e0\\\u0010\u00c7%\u00a67\u0083Ik\u0088~\u00cb\r\u00c9\u00c4S$N\b\u0018{A\u0000\u00d5\u0084<\u0098";
                        var18_7 = "\u00f1q\u008drj\u0002x\u0015\b\u00c4\u009f8ML1\u00d7\u0010\b/\u0097!\u00d7\u008b\u008d\u00e0\\\u0010\u00c7%\u00a67\u0083Ik\u0088~\u00cb\r\u00c9\u00c4S$N\b\u0018{A\u0000\u00d5\u0084<\u0098".length();
                        var15_8 = 8;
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
                            var11_4[var17_5++] = EnumHolder111.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            var16_6 = "\u0013;P}\\\u00e1_\u00a0\u0010\u00cb\u00c4\u00bc\u000b\u00a1\u00e5wi\u00ebI\u00cbs\u00bb\f\u00ca\u008a";
                            var18_7 = "\u0013;P}\\\u00e1_\u00a0\u0010\u00cb\u00c4\u00bc\u000b\u00a1\u00e5wi\u00ebI\u00cbs\u00bb\f\u00ca\u008a".length();
                            var15_8 = 8;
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
                            var11_4[var17_5++] = EnumHolder111.a(var19_10).intern();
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
                EnumHolder111.d = new HashMap<K, V>(13);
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
                var4_15 = "\u0004I\u00f4\u00c4:\u009d9\u00b1t\u00bc\u00b0\u00bd \u00c3f\u00a7$\u00be\u00e6T\u001d\u00ac}\u00ca";
                var5_16 = "\u0004I\u00f4\u00c4:\u009d9\u00b1t\u00bc\u00b0\u00bd \u00c3f\u00a7$\u00be\u00e6T\u001d\u00ac}\u00ca".length();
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
        EnumHolder111.b = var6_13;
        EnumHolder111.c = new Integer[3];
        EnumHolder111.STAR = new EnumHolder111(var11_4[WatermarkWidget], 0, EnumHolder105.STAR);
        EnumHolder111.FIRE_FLY = new EnumHolder111(var11_4[3], 1, EnumHolder105.FIREFLY);
        EnumHolder111.DOLLAR = new EnumHolder111(var11_4[5], WatermarkWidget, EnumHolder105.DOLLAR);
        EnumHolder111.HEART = new EnumHolder111(var11_4[0], 3, EnumHolder105.HEART);
        EnumHolder111.SNOW_FLAKE = new EnumHolder111(var11_4[6], 4, EnumHolder105.SNOWFLAKE);
        EnumHolder111.DROP = new EnumHolder111(var11_4[4], 5, EnumHolder105.DROP);
        1158519633179591969L ^ var20;
        EnumHolder111.CLOUD = new EnumHolder111(var11_4[1], 6, EnumHolder105.CLOUD);
        EnumHolder111.H = EnumHolder111.X(var22Fixall);
        EnumHolder111.s = EnumEntriesKt.enumEntries((Enum[])EnumHolder111.H);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x203;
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
                throw new RuntimeException("su/catlean/EnumHolder111", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EnumHolder111.c[n11] = n12;
        }
        return c[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EnumHolder111.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EnumHolder111" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EnumHolder111.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

