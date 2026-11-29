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
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil69;
import su.catlean.KeyCombiner;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;

public final class MathUtil01 {
    @NotNull
    public static final MathUtil01 e;
    private static final float b = 1.732051f;
    private static final float k = WatermarkWidget.236068f;
    private static float B;
    private static float v;
    private static float O;
    private static float C;
    private static int D;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;
    private static final long g;

    private MathUtil01() {
    }

    @NotNull
    public final Rotation z(@NotNull Rotation from, @NotNull Rotation to2, float gravity, float wind, long a10, float maxStepIn, float distance) {
        long l10;
        block27: {
            float f10;
            float f11;
            block25: {
                float f12;
                float f13;
                block26: {
                    CallSite callSite;
                    float f14;
                    long l11;
                    block20: {
                        float f15;
                        float f16;
                        float f17;
                        block21: {
                            float f18;
                            block24: {
                                float f19;
                                float f20;
                                block22: {
                                    block23: {
                                        float f21;
                                        block18: {
                                            block19: {
                                                block16: {
                                                    block17: {
                                                        long l12 = a10 = a ^ a10;
                                                        l11 = l12 ^ 0x2E7B4CE5ECC4L;
                                                        l10 = l12 ^ 0x199AA724926L;
                                                        Intrinsics.checkNotNullParameter(from, (String)((Object)MathUtil01.a("a", (int)31383, (long)(0x1FA704BA1F12D4BBL ^ a10))));
                                                        CallSite callSite2 = ReflectionInterop.a("A", (long)-8299524459701165174L, (long)a10);
                                                        Intrinsics.checkNotNullParameter(to2, (String)((Object)MathUtil01.a("a", (int)18779, (long)(0xF520088416A6776L ^ a10))));
                                                        f14 = maxStepIn;
                                                        f17 = MathHelper.wrapDegrees((float)(to2.M() - from.M()));
                                                        callSite = callSite2;
                                                        f16 = to2.C() - from.C();
                                                        f15 = (float)Math.hypot(f17, f16);
                                                        try {
                                                            try {
                                                                float f22 = f15 - 1.5f;
                                                                f21 = f22 == 0.0f ? 0 : (f22 < 0.0f ? -1 : 1);
                                                                if (callSite == false) break block16;
                                                                if (f21 >= 0) break block17;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            return from;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    O /= 1.732051f;
                                                    C /= 1.732051f;
                                                    f21 = f15 == distance ? 0 : (f15 > distance ? 1 : -1);
                                                }
                                                try {
                                                    if (a10 <= 0L || callSite == false) break block18;
                                                    if (f21 < 0) break block19;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                f11 = Math.min(wind, f15) / WatermarkWidget.236068f;
                                                try {
                                                    O += ReflectionUtil69.h(l11, RangesKt.rangeTo(-1.0f, 1.0f), false, WatermarkWidget, null) * f11;
                                                    C += ReflectionUtil69.h(l11, RangesKt.rangeTo(-1.0f, 1.0f), false, WatermarkWidget, null) * f11;
                                                    if (a10 < 0L) break block20;
                                                    if (callSite != false) break block21;
                                                    ReflectionInterop.a("A", (Object)new int[4], (long)-8290700118956290230L, (long)a10);
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                f20 = f14;
                                                f19 = 3.0f;
                                                if (callSite == false) break block22;
                                                float f23 = f20 - f19;
                                                f21 = f23 == 0.0f ? 0 : (f23 < 0.0f ? -1 : 1);
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            if (f21 >= 0) break block23;
                                            f18 = ReflectionUtil69.h(l11, RangesKt.rangeTo(3.0f, 6.0f), false, WatermarkWidget, null);
                                            break block24;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    f20 = f14;
                                    f19 = WatermarkWidget.236068f;
                                }
                                f18 = f20 / f19;
                            }
                            f14 = f18;
                        }
                        f11 = (float)Math.hypot(B += O + gravity * f17 / f15, v += C + gravity * f16 / f15);
                    }
                    try {
                        try {
                            f10 = f11;
                            if (a10 <= 0L) break block25;
                            f13 = f14;
                            if (callSite == false) break block26;
                            if (!(f10 > f13)) break block27;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f12 = f14 / WatermarkWidget.0f;
                        f13 = ReflectionUtil69.h(l11, RangesKt.rangeTo(0.0f, 1.0f), false, WatermarkWidget, null) * f14 / WatermarkWidget.0f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                f10 = f12 + f13;
            }
            float f24 = f10;
            B = B / f11 * f24;
            v = v / f11 * f24;
        }
        return new Rotation(MathHelper.wrapDegrees((float)(from.M() + B)), RangesKt.coerceIn(from.C() + v, -90.0f, 90.0f), l10, false, null, (int)g, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(4419226091524595625L, 6163919161264194022L, MethodHandles.lookup().lookupClass()).a(142724126508855L);
        long l10 = a ^ 0x3E90BFD12294L;
        f = new HashMap(13);
        ReflectionInterop.a("A", (int)0, (long)5919701188877070112L, (long)l10);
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
        String string = "\u009b\u00e74\u00de\u00c4\u00aa\u0083\u00bd\f\u0004\u0099/\u0013}\u0087\u008a\u0010\u0015\u0089\u00f5\u00a4\u001f\u00cc\u007f\u00d7\f\u0016\u00a2\u001d\u00d2J\u00e1\u00ff";
        int n11 = "\u009b\u00e74\u00de\u00c4\u00aa\u0083\u00bd\f\u0004\u0099/\u0013}\u0087\u008a\u0010\u0015\u0089\u00f5\u00a4\u001f\u00cc\u007f\u00d7\f\u0016\u00a2\u001d\u00d2J\u00e1\u00ff".length();
        int n12 = 16;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = MathUtil01.a(byArray3).intern();
            if ((n13 += n12) >= n11) break;
            n12 = string.charAt(n13);
        }
        c = stringArray;
        d = new String[WatermarkWidget];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        int n15 = 1;
        while (true) {
            if (n15 >= 8) {
                cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l11 = -2841619242444655589L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                g = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                e = new MathUtil01();
                return;
            }
            byArray5 = byArray5;
            byArray5[n15] = (byte)(l10 << n15 * 8 >>> 56);
            ++n15;
        }
    }

    public static void F(int n10) {
        D = n10;
    }

    public static int T() {
        return D;
    }

    public static int n() {
        int n10 = MathUtil01.T();
        try {
            if (n10 == 0) {
                return 72;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw MathUtil01.a(numberFormatException);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x23F1;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/MathUtil01", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            MathUtil01.d[n11] = MathUtil01.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MathUtil01.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MathUtil01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MathUtil01.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

