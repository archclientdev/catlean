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

final class EnumHolder32
extends Enum {
    public static final EnumHolder32 Default;
    public static final EnumHolder32 Bonk;
    public static final EnumHolder32 Rubber;
    public static final EnumHolder32 Akrien;
    public static final EnumHolder32 Flip;
    public static final EnumHolder32 Snap;
    public static final EnumHolder32 Hook;
    public static final EnumHolder32 Swipe;
    public static final EnumHolder32 Tap;
    public static final EnumHolder32 Inject;
    public static final EnumHolder32 Slap;
    private static final EnumHolder32[] p;
    private static final EnumEntries J;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder32() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumHolder32[] values() {
        return (EnumHolder32[])p.clone();
    }

    public static EnumHolder32 valueOf(String value) {
        return Enum.valueOf(EnumHolder32.class, value);
    }

    @NotNull
    public static EnumEntries s() {
        return J;
    }

    private static final EnumHolder32[] A(long l10) {
        l10 = a ^ l10;
        long cfr_ignored_0 = 0x72341EDBF783A905L ^ l10;
        EnumHolder32[] dyArray = new EnumHolder32[11];
        dyArray[0] = Default;
        dyArray[1] = Bonk;
        dyArray[WatermarkWidget] = Rubber;
        dyArray[3] = Akrien;
        dyArray[4] = Flip;
        dyArray[5] = Snap;
        long cfr_ignoredFixall = 0x5FDC75EBC7EC8806L ^ l10;
        dyArray[6] = Hook;
        long cfr_ignored_2 = 0x4AC8BD774015D096L ^ l10;
        dyArray[7] = Swipe;
        long cfr_ignored_3 = 0x231043880E281E4DL ^ l10;
        dyArray[8] = Tap;
        long cfr_ignored_4 = 0x13F733236CF00A5BL ^ l10;
        dyArray[9] = Inject;
        long cfr_ignored_5 = 0x4F0BA8C251255848L ^ l10;
        dyArray[10] = Slap;
        return dyArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EnumHolder32.a = KeyCombiner.a(6571346181640695445L, 4181723687316320735L, MethodHandles.lookup().lookupClass()).a(3490865481822L);
                        var20 = EnumHolder32.a ^ 70342253756472L;
                        var22Fixall = var20 ^ 105834176973078L;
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
                        var11_4 = new String[11];
                        var17_5 = 0;
                        var16_6 = "v\u00d0\u0095\u00c5\u0084y\u00ef\u0001\b\u00858Rm\u009a$\u0018\u00dc\b\u00ca,\u000bq<ER%\b\u00a7\u0019@\u008e\u001d\u00cct3\b/\u00e0\u00bf\u0081u3\u00940\b1\u00b3\u0003%\u00eaNx\u00dc\b\u00dfLD\u00eb\u00c0\u00abU\u00c4\bRu5\u0017/u\u00d0\u00af\b\Assistant\u00d4\u008d\"\u00ab\u00de\u00d9";
                        var18_7 = "v\u00d0\u0095\u00c5\u0084y\u00ef\u0001\b\u00858Rm\u009a$\u0018\u00dc\b\u00ca,\u000bq<ER%\b\u00a7\u0019@\u008e\u001d\u00cct3\b/\u00e0\u00bf\u0081u3\u00940\b1\u00b3\u0003%\u00eaNx\u00dc\b\u00dfLD\u00eb\u00c0\u00abU\u00c4\bRu5\u0017/u\u00d0\u00af\b\Assistant\u00d4\u008d\"\u00ab\u00de\u00d9".length();
                        var15_8 = 8;
                        var14_9 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var14_9;
                            ReflectionUtil156 = var16_6.substring(Internal36, Internal36 + var15_8);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var11_4[var17_5++] = EnumHolder32.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            var16_6 = "F\u00c6\u00cee\u00f0Z\u00fb\u00d8\b\u001aW\u00d8\u00e1\u0094\u00a9\u00ac4";
                            var18_7 = "F\u00c6\u00cee\u00f0Z\u00fb\u00d8\b\u001aW\u00d8\u00e1\u0094\u00a9\u00ac4".length();
                            var15_8 = 8;
                            var14_9 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var14_9;
                                ReflectionUtil156 = var16_6.substring(EnumHolder137, EnumHolder137 + var15_8);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var11_4[var17_5++] = EnumHolder32.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            break block19;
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
                EnumHolder32.d = new HashMap<K, V>(13);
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
                var6_13 = new long[11];
                var3_14 = 0;
                var4_15 = "\u00ad\u0083\u0018\u00f5pt\u00a2i\u00d8n+\u00d1\u0006~\n\u001e\u007f\u00f7\u00e5\u00ba\u009d\u00b3)\u00af\u001c\u00a4\n@\u00b9\u00a4|d\u00d7\fm^!\u00b3\u00d5\u00c8T\u00e7 \u00f4,\u00c3\u0091=T\u001a\u001a\u007f$\rF\u00f1\u0016\u00ed$\\\u0003\u00e6\u00cdr\u00ce\u001dz\u00b4\u00f0$\u0005Z";
                var5_16 = "\u00ad\u0083\u0018\u00f5pt\u00a2i\u00d8n+\u00d1\u0006~\n\u001e\u007f\u00f7\u00e5\u00ba\u009d\u00b3)\u00af\u001c\u00a4\n@\u00b9\u00a4|d\u00d7\fm^!\u00b3\u00d5\u00c8T\u00e7 \u00f4,\u00c3\u0091=T\u001a\u001a\u007f$\rF\u00f1\u0016\u00ed$\\\u0003\u00e6\u00cdr\u00ce\u001dz\u00b4\u00f0$\u0005Z".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v10 = var6_13;
                    v11 = var3_14++;
                    v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl77:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "OG\u00c3.\u0099c\f\u0087\u0093\u00d4=\u00d4\u00f8\"\u00f9\u00b3";
                    var5_16 = "OG\u00c3.\u0099c\f\u0087\u0093\u00d4=\u00d4\u00f8\"\u00f9\u00b3".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v10 = var6_13;
                        v11 = var3_14++;
                        v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl90:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    break block21;
                    break;
                }
            }
            var8_19 = v12;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v14 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl103:
                // 1 sources

                ** continue;
            }
        }
        EnumHolder32.b = var6_13;
        EnumHolder32.c = new Integer[11];
        EnumHolder32.Default = new EnumHolder32(var11_4[4], 0);
        EnumHolder32.Bonk = new EnumHolder32(var11_4[10], 1);
        EnumHolder32.Rubber = new EnumHolder32(var11_4[7], WatermarkWidget);
        EnumHolder32.Akrien = new EnumHolder32(var11_4[3], 3);
        EnumHolder32.Flip = new EnumHolder32(var11_4[0], 4);
        EnumHolder32.Snap = new EnumHolder32(var11_4[6], 5);
        3198239622084849316L ^ var20;
        EnumHolder32.Hook = new EnumHolder32(var11_4[5], 6);
        6717337635733844317L ^ var20;
        EnumHolder32.Swipe = new EnumHolder32(var11_4[1], 7);
        2460968259658441339L ^ var20;
        EnumHolder32.Tap = new EnumHolder32(var11_4[WatermarkWidget], 8);
        5737467548195002731L ^ var20;
        EnumHolder32.Inject = new EnumHolder32(var11_4[9], 9);
        6433245322974194773L ^ var20;
        EnumHolder32.Slap = new EnumHolder32(var11_4[8], 10);
        EnumHolder32.p = EnumHolder32.A(var22Fixall);
        EnumHolder32.J = EnumEntriesKt.enumEntries((Enum[])EnumHolder32.p);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x71CD;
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
                throw new RuntimeException("su/catlean/EnumHolder32", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EnumHolder32.c[n11] = n12;
        }
        return c[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EnumHolder32.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EnumHolder32" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EnumHolder32.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

