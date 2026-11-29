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
import su.catlean.AimModuleBase;
import su.catlean.EntityUtil07;
import su.catlean.EntityUtil08;
import su.catlean.EntityUtil11;
import su.catlean.EntityUtil12;
import su.catlean.EntityUtil13;
import su.catlean.EntityUtil14;
import su.catlean.EntityUtil15;
import su.catlean.KeyCombiner;

public final class EnumHolder41
extends Enum {
    @NotNull
    private final EntityUtil08 f;
    public static final EnumHolder41 SNAP;
    public static final EnumHolder41 DEFAULT;
    public static final EnumHolder41 NONE;
    public static final EnumHolder41 VULCAN;
    public static final EnumHolder41 HVH;
    public static final EnumHolder41 POLAR_SEP_25;
    public static final EnumHolder41 GRIM_SILENT;
    public static final EnumHolder41 ADVANCED;
    private static final EnumHolder41[] R;
    private static final EnumEntries Z;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumHolder41() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.f = var3_2;
    }

    @NotNull
    public final EntityUtil08 k() {
        return this.f;
    }

    public static EnumHolder41[] values() {
        return (EnumHolder41[])R.clone();
    }

    public static EnumHolder41 valueOf(String value) {
        return Enum.valueOf(EnumHolder41.class, value);
    }

    @NotNull
    public static EnumEntries S() {
        return Z;
    }

    private static final EnumHolder41[] K(long l10) {
        l10 = a ^ l10;
        long cfr_ignored_0 = 0x55B294C02AA88FDDL ^ l10;
        EnumHolder41[] enArray = new EnumHolder41[8];
        enArray[0] = SNAP;
        enArray[1] = DEFAULT;
        enArray[WatermarkWidget] = NONE;
        enArray[3] = VULCAN;
        enArray[4] = HVH;
        enArray[5] = POLAR_SEP_25;
        long cfr_ignoredFixall = 0xB32ECF616CD0A39L ^ l10;
        enArray[6] = GRIM_SILENT;
        long cfr_ignored_2 = 0x4ED737DF42C91BB7L ^ l10;
        enArray[7] = ADVANCED;
        return enArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EnumHolder41.a = KeyCombiner.a(7231599163848831601L, 5093506804029101280L, MethodHandles.lookup().lookupClass()).a(54596362386854L);
                        var20 = EnumHolder41.a ^ 118049144556892L;
                        var22Fixall = var20 ^ 104493852292337L;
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
                        var11_4 = new String[8];
                        var17_5 = 0;
                        var16_6 = "\u0013\u00b6>R]\u0017\u00de\u0006o\u00f2\u00c0|'\u009aG\u00c5\b\u00da\u00e6k6fl&l\b\u009c\u008b\u00e7d/;\u00bb\u00ff\u0010\u0000\u008f\u00cd\u0090\u00aeO<\f[\u00ef2)i\u0094\u00fc\u00e5\b,\"\u00ac\u00b8\u00b3\u00cdL\u0001\u0010V\u00b8\u00c8\u00ea^\u0091\u00bd\u00d3\fe\u0084\u0099\u00cf5\u00fe\u00a6";
                        var18_7 = "\u0013\u00b6>R]\u0017\u00de\u0006o\u00f2\u00c0|'\u009aG\u00c5\b\u00da\u00e6k6fl&l\b\u009c\u008b\u00e7d/;\u00bb\u00ff\u0010\u0000\u008f\u00cd\u0090\u00aeO<\f[\u00ef2)i\u0094\u00fc\u00e5\b,\"\u00ac\u00b8\u00b3\u00cdL\u0001\u0010V\u00b8\u00c8\u00ea^\u0091\u00bd\u00d3\fe\u0084\u0099\u00cf5\u00fe\u00a6".length();
                        var15_8 = 16;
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
                            var11_4[var17_5++] = EnumHolder41.a(var19_10).intern();
                            if ((var14_9 += var15_8) < var18_7) {
                                var15_8 = var16_6.charAt(var14_9);
                                ** continue;
                            }
                            var16_6 = "r\u008f1?\u0016\u00a5%\u00e5\b\u0082c\u00e4\u0093\u008a\u0095\u00d5\u00b5";
                            var18_7 = "r\u008f1?\u0016\u00a5%\u00e5\b\u0082c\u00e4\u0093\u008a\u0095\u00d5\u00b5".length();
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
                            var11_4[var17_5++] = EnumHolder41.a(var19_10).intern();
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
                EnumHolder41.d = new HashMap<K, V>(13);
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
                var6_13 = new long[5];
                var3_14 = 0;
                var4_15 = "3\f[\u00e3\u009b1.\u00a6)\u00e3\u00b3\u001b\u00eeNw\u00b5\u00dd&5\rQ%\u0087\u009b";
                var5_16 = "3\f[\u00e3\u009b1.\u00a6)\u00e3\u00b3\u001b\u00eeNw\u00b5\u00dd&5\rQ%\u0087\u009b".length();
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
                    var4_15 = "\u009f\u009d\u00cc\u00e3[\u00bf\u0095R\u001dHiPP\u0006\u00c4\u00c2";
                    var5_16 = "\u009f\u009d\u00cc\u00e3[\u00bf\u0095R\u001dHiPP\u0006\u00c4\u00c2".length();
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
        EnumHolder41.b = var6_13;
        EnumHolder41.c = new Integer[5];
        EnumHolder41.SNAP = new EnumHolder41(var11_4[WatermarkWidget], 0, (EntityUtil08)EntityUtil13.m);
        EnumHolder41.DEFAULT = new EnumHolder41(var11_4[6], 1, (EntityUtil08)EntityUtil12.R);
        EnumHolder41.NONE = new EnumHolder41(var11_4[1], WatermarkWidget, (EntityUtil08)EntityUtil14.B);
        EnumHolder41.VULCAN = new EnumHolder41(var11_4[4], 3, (EntityUtil08)EntityUtil07.T);
        EnumHolder41.HVH = new EnumHolder41(var11_4[7], 4, (EntityUtil08)EntityUtil11.p);
        EnumHolder41.POLAR_SEP_25 = new EnumHolder41(var11_4[3], 5, (EntityUtil08)EntityUtil15.y);
        2431401846550069986L ^ var20;
        EnumHolder41.GRIM_SILENT = new EnumHolder41(var11_4[5], 6, (EntityUtil08)EntityUtil14.B);
        6646916184214198846L ^ var20;
        EnumHolder41.ADVANCED = new EnumHolder41(var11_4[0], 7, (EntityUtil08)AimModuleBase.s);
        EnumHolder41.R = EnumHolder41.K(var22Fixall);
        EnumHolder41.Z = EnumEntriesKt.enumEntries((Enum[])EnumHolder41.R);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x24E;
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
                throw new RuntimeException("su/catlean/EnumHolder41", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EnumHolder41.c[n11] = n12;
        }
        return c[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EnumHolder41.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EnumHolder41" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EnumHolder41.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

