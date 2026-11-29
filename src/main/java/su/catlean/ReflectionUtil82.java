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

import java.awt.Color;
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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ThemeConfig;

public final class ReflectionUtil82 {
    @NotNull
    private static ThemeConfig s;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    @NotNull
    public static final ThemeConfig p() {
        return s;
    }

    public static final void v(long a10, @NotNull ThemeConfig mm2) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(mm2, (String)((Object)ReflectionUtil82.a("h", (int)31162, (long)(0x3E65647157F8935BL ^ a10))));
        s = mm2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ReflectionUtil82.a = KeyCombiner.a(8762570773346578583L, 1820683903593193627L, MethodHandles.lookup().lookupClass()).a(118324904577512L);
                    var20 = ReflectionUtil82.a ^ 9919641155006L;
                    var22Fixall = var20 ^ 23956099777677L;
                    ReflectionUtil82.d = new HashMap<K, V>(13);
                    var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var20 >>> 56);
                    for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                    }
                    var11_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var18_4 = new String[WatermarkWidget];
                    var16_5 = 0;
                    var15_6 = "\u00ed\u0084i\u00ca\u0096\u00d2\u0081\u00a2!\u00fb\f\u00c9\u0092\u00cc\u00b9.\u0010>g=\u001d\u00a0\u00e2?\u0080\u0002\rb\u001c6\u0007\u00de\u00f9";
                    var17_7 = "\u00ed\u0084i\u00ca\u0096\u00d2\u0081\u00a2!\u00fb\f\u00c9\u0092\u00cc\u00b9.\u0010>g=\u001d\u00a0\u00e2?\u0080\u0002\rb\u001c6\u0007\u00de\u00f9".length();
                    var14_8 = 16;
                    var13_9 = -1;
lbl22:
                    // WatermarkWidget sources

                    while (true) {
                        continue;
                        break;
                    }
lbl24:
                    // 1 sources

                    while (true) {
                        var18_4[var16_5++] = ReflectionUtil82.a(var19_10).intern();
                        if ((var13_9 += var14_8) < var17_7) {
                            var14_8 = var15_6.charAt(var13_9);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    Internal36 = ++var13_9;
                    var19_10 = var11_2.doFinal(var15_6.substring(Internal36, Internal36 + var14_8).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                ReflectionUtil82.b = var18_4;
                ReflectionUtil82.c = new String[WatermarkWidget];
                var1_11 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                EnumHolder136 = new byte[8];
                EnumHolder137 = EnumHolder136;
                EnumHolder136[0] = (byte)(var20 >>> 56);
                for (var2_12 = 1; var2_12 < 8; ++var2_12) {
                    EnumHolder137 = EnumHolder137;
                    EnumHolder137[var2_12] = (byte)(var20 << var2_12 * 8 >>> 56);
                }
                var1_11.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                var0_13 = new long[29];
                var4_14 = 0;
                var5_15 = "\u00a6\u00f8.\u0095\u00ef,\u00b7\u00a6\u0091<\u00b9,G\u00b4\u0083\u00f13|\u001a{\u00f0vz\u0010x\u000f\u00ab\t]A\u00b7\u00b6\u00a7N\u0001\u0080:\u00ca\n\u0090(\u00f4\u0097\u009c\u00a3\u00fd\u0000#\u008c\u00c8\u00ab\u00ca/\u00c0\u00a2\f\u00f8z\u00bb\u0080\u00adQ[\u00d5\u00cd\u00b9\u00f2\u00f0\u001f\u00bf\u000e\u00f1]\u0098\u00a2\u0019{T>\u00d1td:%\u0085\u0019\u00e5\u00f5\u00f9$\u00baL?<\u00b7n\u0014\u00c9To\u00b66\u000bd9\u001a\u00c0J\u00ad\u009b]\"4~75\u0098m>X*\u0092\u009b52\u00a3\u0006_\u00d9\u009fE?n\u009d\u0085U \u00929n+Q\u0013f#\u0010\u00c6\u0098Y\u00d3\u00dez\u000f\u00b6k\u001d\u00bc\u00b4\u000e\u00a6\u00ad\u00e3X\u00f8'\u00bc\u00ef[\u00d1\u009c\u00e2@EU/\u001f\u00de\u0094Nf?z\u00d4\u001b7G\u00fa\u009e\u00e0Oc\u0088\u00ab\u00ad\u00be\u001b9@SV\u0081\u00e1\u0094-\u0099\u0019\u001dq\u00db\u00c4\u000f/\u00ee`\u00e2s";
                var6_16 = "\u00a6\u00f8.\u0095\u00ef,\u00b7\u00a6\u0091<\u00b9,G\u00b4\u0083\u00f13|\u001a{\u00f0vz\u0010x\u000f\u00ab\t]A\u00b7\u00b6\u00a7N\u0001\u0080:\u00ca\n\u0090(\u00f4\u0097\u009c\u00a3\u00fd\u0000#\u008c\u00c8\u00ab\u00ca/\u00c0\u00a2\f\u00f8z\u00bb\u0080\u00adQ[\u00d5\u00cd\u00b9\u00f2\u00f0\u001f\u00bf\u000e\u00f1]\u0098\u00a2\u0019{T>\u00d1td:%\u0085\u0019\u00e5\u00f5\u00f9$\u00baL?<\u00b7n\u0014\u00c9To\u00b66\u000bd9\u001a\u00c0J\u00ad\u009b]\"4~75\u0098m>X*\u0092\u009b52\u00a3\u0006_\u00d9\u009fE?n\u009d\u0085U \u00929n+Q\u0013f#\u0010\u00c6\u0098Y\u00d3\u00dez\u000f\u00b6k\u001d\u00bc\u00b4\u000e\u00a6\u00ad\u00e3X\u00f8'\u00bc\u00ef[\u00d1\u009c\u00e2@EU/\u001f\u00de\u0094Nf?z\u00d4\u001b7G\u00fa\u009e\u00e0Oc\u0088\u00ab\u00ad\u00be\u001b9@SV\u0081\u00e1\u0094-\u0099\u0019\u001dq\u00db\u00c4\u000f/\u00ee`\u00e2s".length();
                var3_17 = 0;
                while (true) {
                    var7_18 = var5_15.substring(var3_17, var3_17 += 8).getBytes("ISO-8859-1");
                    ReflectionUtil157 = var0_13;
                    RenderUtil08 = var4_14++;
                    ItemUtil10 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl59:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var3_17 < var6_16) ** continue;
                    var5_15 = "N\u00ca\u00dfo\u0015i\u00ef\u00df\u0016i\u008e\"\u009e\u00a3Ct";
                    var6_16 = "N\u00ca\u00dfo\u0015i\u00ef\u00df\u0016i\u008e\"\u009e\u00a3Ct".length();
                    var3_17 = 0;
                    while (true) {
                        var7_18 = var5_15.substring(var3_17, var3_17 += 8).getBytes("ISO-8859-1");
                        ReflectionUtil157 = var0_13;
                        RenderUtil08 = var4_14++;
                        ItemUtil10 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl72:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var3_17 < var6_16) ** continue;
                    break block14;
                    break;
                }
            }
            var8_19 = ItemUtil10;
            var10_20 = var1_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v11 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl85:
                // 1 sources

                ** continue;
            }
        }
        2592116261194584762L ^ var20;
        var24_21 = new Color((int)var0_13[22], (int)var0_13[22], (int)var0_13[8], (int)var0_13[17]);
        var25_22 = new Color((int)var0_13[4], (int)var0_13[4], (int)var0_13[11], (int)var0_13[0]);
        var26_23 = new Color((int)var0_13[12], (int)var0_13[4], (int)var0_13[13], (int)var0_13[21]);
        var27_24 = new Color((int)var0_13[7], (int)var0_13[15], (int)var0_13[25], (int)var0_13[19]);
        var28_25 = new Color((int)var0_13[24], (int)var0_13[27], (int)var0_13[16]);
        var29_26 = new Color((int)var0_13[20], (int)var0_13[14], (int)var0_13[14]);
        var30_27 = new Color((int)var0_13[10], (int)var0_13[17], (int)var0_13[17]);
        var31_28 = new Color((int)var0_13[6], (int)var0_13[9], (int)var0_13[1]);
        var32_29 = new Color((int)var0_13[5], (int)var0_13[18], (int)var0_13[26]);
        var33_30 = new Color((int)var0_13[28], (int)var0_13[WatermarkWidget], (int)var0_13[WatermarkWidget]);
        var34_31 = new Color((int)var0_13[23]);
        var35_32 = new Color((int)var0_13[3]);
        ReflectionUtil82.s = new ThemeConfig("CatLean", var22Fixall, var35_32, var34_31, var33_30, var32_29, var31_28, var30_27, var29_26, var28_25, var27_24, var26_23, var25_22, var24_21);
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

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1ED6;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil82", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = b[n11].getBytes("ISO-8859-1");
            ReflectionUtil82.c[n11] = ReflectionUtil82.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil82.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ReflectionUtil82" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil82.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

