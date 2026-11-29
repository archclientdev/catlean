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
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedRange;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class ReflectionUtil69 {
    @NotNull
    private static final Random X;
    private static int V;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    @NotNull
    public static final Random O() {
        return X;
    }

    public static final int W(int from, int to2, boolean normalDistribution) {
        return MathKt.roundToInt((float)from + (float)(to2 - from) * (float)ReflectionUtil69.u(normalDistribution));
    }

    public static /* synthetic */ int R(long l10, int n10, int n11, boolean bl2, int n12, Object object) {
        l10 = a ^ l10;
        if ((n12 & 4) != 0) {
            bl2 = true;
        }
        return ReflectionUtil69.W(n10, n11, bl2);
    }

    public static final float z(float from, float to2, boolean normalDistribution) {
        return from + (to2 - from) * (float)ReflectionUtil69.u(normalDistribution);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ float Y(float f10, short s10, float f11, boolean bl2, char c10, int n10, int n11, Object object) {
        boolean bl3;
        block3: {
            boolean bl4;
            block2: {
                void var6_7;
                void var4_5;
                long l10 = ((long)s10 << 48 | (long)var4_5 << 48 >>> 16 | (long)var6_7 << 32 >>> 32) ^ a;
                CallSite callSite = ReflectionInterop.a("A", (long)-3222782092500030670L, (long)l10);
                try {
                    void var5_6;
                    bl4 = var5_6 & 4;
                    if (callSite == false) break block2;
                    if (!bl4) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl4 = true;
            }
            bl3 = bl4;
        }
        return ReflectionUtil69.z(f10, f11, bl3);
    }

    public static final double n(double from, double to2, boolean normalDistribution) {
        return from + (to2 - from) * ReflectionUtil69.u(normalDistribution);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ double H(double d10, double d11, boolean bl2, long l10, int n10, Object object) {
        boolean bl3;
        block3: {
            boolean bl4;
            block2: {
                long l11;
                l11 = a ^ l11;
                CallSite callSite = ReflectionInterop.a("A", (long)1803227191187497330L, (long)l11);
                try {
                    void var7_6;
                    bl4 = var7_6 & 4;
                    if (callSite == false) break block2;
                    if (!bl4) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl4 = true;
            }
            bl3 = bl4;
        }
        return ReflectionUtil69.n(d10, d11, bl3);
    }

    public static final double t(@NotNull ClosedRange range, char a10, short a11, int a12, boolean normalDistribution) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(range, (String)((Object)ReflectionUtil69.a("s", (int)13118, (long)(0x7BDEDD3C7824C775L ^ l10))));
        return ReflectionUtil69.n(((Number)range.getStart()).doubleValue(), ((Number)range.getEndInclusive()).doubleValue(), normalDistribution);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ double g(ClosedRange closedRange, boolean bl2, int n10, Object object, long l10) {
        boolean bl3;
        int n11;
        int n12;
        int n13;
        block3: {
            boolean bl4;
            block2: {
                long l11;
                long l12 = (l11 = a ^ l11) ^ 0x59BC9DDC18BDL;
                n13 = (int)(l12 >>> 48);
                n12 = (int)(l12 << 16 >>> 48);
                n11 = (int)(l12 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)2701625626634181898L, (long)l11);
                try {
                    void var2_3;
                    bl4 = var2_3 & WatermarkWidget;
                    if (callSite == false) break block2;
                    if (!bl4) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl4 = true;
            }
            bl3 = bl4;
        }
        return ReflectionUtil69.t(closedRange, (char)n13, (short)n12, n11, bl3);
    }

    public static final float g(@NotNull ClosedRange range, boolean normalDistribution, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(range, (String)((Object)ReflectionUtil69.a("s", (int)26829, (long)(0x2EC2D9DEE083E783L ^ a10))));
        return ReflectionUtil69.z(((Number)range.getStart()).floatValue(), ((Number)range.getEndInclusive()).floatValue(), normalDistribution);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ float h(long l10, ClosedRange closedRange, boolean bl2, int n10, Object object) {
        boolean bl3;
        long l11;
        block3: {
            boolean bl4;
            block2: {
                l11 = (l10 = a ^ l10) ^ 0x5DD2EEC0B863L;
                CallSite callSite = ReflectionInterop.a("A", (long)9109186073463236670L, (long)l10);
                try {
                    void var4_4;
                    bl4 = var4_4 & WatermarkWidget;
                    if (callSite != false) break block2;
                    if (!bl4) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl4 = true;
            }
            bl3 = bl4;
        }
        return ReflectionUtil69.g(closedRange, bl3, l11);
    }

    /*
     * WARNING - void declaration
     */
    public static final int z(@NotNull ClosedRange range, boolean normalDistribution, long a10) {
        int n10;
        a10 = a ^ a10;
        CallSite callSite = ReflectionInterop.a("A", (long)2865541814757973936L, (long)a10);
        Intrinsics.checkNotNullParameter(range, (String)((Object)ReflectionUtil69.a("s", (int)13118, (long)(0x7BDEFD65048DC364L ^ a10))));
        CallSite callSite2 = callSite;
        try {
            n10 = ReflectionUtil69.W(((Number)range.getStart()).intValue(), ((Number)range.getEndInclusive()).intValue(), normalDistribution);
            if (ReflectionInterop.a("A", (long)2862183269404451538L, (long)a10) == null) {
                void var4_4;
                ReflectionInterop.a("A", (int)(++var4_4), (long)2779308026811331581L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public static /* synthetic */ int l(ClosedRange closedRange, boolean bl2, int n10, Object object, long l10) {
        int n11;
        block2: {
            long l11;
            block3: {
                l11 = (l10 = a ^ l10) ^ 0x67728B9BA29FL;
                CallSite callSite = ReflectionInterop.a("A", (long)-7256138309763472583L, (long)l10);
                try {
                    n11 = n10 & WatermarkWidget;
                    if (callSite == false) break block2;
                    if (n11 == 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
            }
            n11 = ReflectionUtil69.z(closedRange, bl2, l11);
        }
        return n11;
    }

    public static final double u(boolean normalDistribution) {
        return X.nextDouble();
    }

    public static final double S() {
        return X.nextGaussian();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(7011545149138472698L, 6879263990027025578L, MethodHandles.lookup().lookupClass()).a(239462405373023L);
        long l10 = a ^ 0x78DEE55459FDL;
        d = new HashMap(13);
        ReflectionInterop.a("A", (int)0, (long)5122283235982725753L, (long)l10);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        for (int i10 = 1; i10 < 8; ++i10) {
            byArray2 = byArray2;
            byArray2[i10] = (byte)(l10 << i10 * 8 >>> 56);
        }
        cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[WatermarkWidget];
        int n10 = 0;
        String string = "\u00ec9\u0080\u00b1/\u00d1P\u0087\u0012(5\u00b9E=\u00f6\u00ff\u0010\u00a8\u00aa\u0002\u0007\u00cb\u00d7\u00ecg\u0013\u009a\u00f7\u00ba,\u00a2\u00d6a";
        int n11 = "\u00ec9\u0080\u00b1/\u00d1P\u0087\u0012(5\u00b9E=\u00f6\u00ff\u0010\u00a8\u00aa\u0002\u0007\u00cb\u00d7\u00ecg\u0013\u009a\u00f7\u00ba,\u00a2\u00d6a".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = ReflectionUtil69.a(byArray3).intern();
            if ((n13 += n12) >= n11) break;
            n12 = string.charAt(n13);
        }
        b = stringArray;
        c = new String[WatermarkWidget];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        int n15 = 1;
        while (true) {
            if (n15 >= 8) {
                cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l11 = -1775404236427445647L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                long l12 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                X = new Random(l12);
                return;
            }
            byArray5 = byArray5;
            byArray5[n15] = (byte)(l10 << n15 * 8 >>> 56);
            ++n15;
        }
    }

    public static void b(int n10) {
        V = n10;
    }

    public static int T() {
        return V;
    }

    public static int Q() {
        int n10 = ReflectionUtil69.T();
        try {
            if (n10 == 0) {
                return 55;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil69.a(numberFormatException);
        }
        return 0;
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

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5635;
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
                throw new RuntimeException("su/catlean/ReflectionUtil69", exception);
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
            ReflectionUtil69.c[n11] = ReflectionUtil69.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil69.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil69" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil69.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

