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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

public final class Rectangle {
    private final float u;
    private final float X;
    private final float J;
    private final float i;
    private static String q;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public Rectangle(float x10, float y10, float x12, float y12) {
        this.u = x10;
        this.X = y10;
        this.J = x12;
        this.i = y12;
    }

    public final float J() {
        return this.u;
    }

    public final float V() {
        return this.X;
    }

    public final float x() {
        return this.J;
    }

    public final float o() {
        return this.i;
    }

    public final float F() {
        return this.u;
    }

    public final float s() {
        return this.X;
    }

    public final float A() {
        return this.J;
    }

    public final float Y() {
        return this.i;
    }

    @NotNull
    public final Rectangle k(float x10, float y10, float x12, float y12) {
        return new Rectangle(x10, y10, x12, y12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static Rectangle x(long var0, Rectangle var2Fixall, float var3_2, float var4_3, float var5_4, float var6_5, int var7_6, Object var8_7) {
        block12: {
            block13: {
                block10: {
                    block11: {
                        block8: {
                            block9: {
                                var0 = Rectangle.a ^ var0;
                                var9_8 = ReflectionInterop.a("A", (long)-8231172994893844900L, (long)var0);
                                try {
                                    EnumHolder135 = var7_6 & 1;
                                    if (var9_8 != null) break block8;
                                    if (EnumHolder135 == 0) break block9;
                                }
                                catch (NumberFormatException Proxy) {
                                    throw new NumberFormatException();
                                }
                                var3_2 = var2Fixall.u;
                            }
                            EnumHolder135 = var7_6 & WatermarkWidget;
                        }
                        try {
                            ShaderManager = var9_8;
                            if (var0 >= 0L) {
                                if (ShaderManager != null) break block10;
                                if (EnumHolder135 == 0) break block11;
                            }
                            ** GOTO lbl33
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                        var4_3 = var2Fixall.X;
                    }
                    EnumHolder135 = var7_6 & 4;
                }
                try {
                    ShaderManager = var9_8;
lbl33:
                    // WatermarkWidget sources

                    if (ShaderManager != null) break block12;
                    if (EnumHolder135 == 0) break block13;
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
                var5_4 = var2Fixall.J;
            }
            EnumHolder135 = var7_6 & Rectangle.b("t", (int)29270, (long)(2412021963855474674L ^ var0));
        }
        if (EnumHolder135 != 0) {
            var6_5 = var2Fixall.i;
        }
        return var2Fixall.k(var3_2, var4_3, var5_4, var6_5);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x125BDB18C2E9L;
        float f10 = this.i;
        float f11 = this.J;
        float f12 = this.X;
        float f13 = this.u;
        long cfr_ignored_0 = 0x621E8BB036F3A235L ^ l10;
        long cfr_ignoredFixall = 0x583D483DBA0E4CB9L ^ l10;
        long cfr_ignored_2 = 0x3DA971732ACCD0FBL ^ l10;
        long cfr_ignored_3 = 0x73C42AB211C53983L ^ l10;
        return "Rectangle(x=" + f13 + ", y=" + f12 + ", x1=" + f11 + ", FakePlayer=" + f10 + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x672658E5C7EAL;
        int n10 = Float.hashCode(this.u);
        long cfr_ignored_0 = 0x72A1445C14890670L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.X);
        long cfr_ignoredFixall = 0x2D56EDD635421BE3L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.J);
        long cfr_ignored_2 = 0x2D56EDD635421BE3L ^ l10;
        n10 = n10 * 31 + Float.hashCode(this.i);
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block34: {
            block35: {
                CallSite callSite;
                block32: {
                    Rectangle kPhaseWidget;
                    block33: {
                        block30: {
                            block31: {
                                block28: {
                                    block29: {
                                        Object object;
                                        block26: {
                                            block27: {
                                                block24: {
                                                    block25: {
                                                        long l10 = a ^ 0x2D71DE65A2DL;
                                                        callSite = ReflectionInterop.a("A", (long)-3775273259036497917L, (long)l10);
                                                        try {
                                                            try {
                                                                object = this;
                                                                if (callSite != null) break block24;
                                                                if (object != other) break block25;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            return true;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    object = other;
                                                }
                                                try {
                                                    try {
                                                        if (callSite != null) break block26;
                                                        if (object instanceof Rectangle) break block27;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    return false;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            object = other;
                                        }
                                        kPhaseWidget = (Rectangle)object;
                                        try {
                                            try {
                                                n10 = Float.compare(this.u, kPhaseWidget.u);
                                                if (callSite != null) break block28;
                                                if (n10 == 0) break block29;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            return false;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    n10 = Float.compare(this.X, kPhaseWidget.X);
                                }
                                try {
                                    try {
                                        if (callSite != null) break block30;
                                        if (n10 == 0) break block31;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    return false;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            n10 = Float.compare(this.J, kPhaseWidget.J);
                        }
                        try {
                            try {
                                if (callSite != null) break block32;
                                if (n10 == 0) break block33;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = Float.compare(this.i, kPhaseWidget.i);
                }
                try {
                    try {
                        if (callSite != null) break block34;
                        if (n10 == 0) break block35;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 1;
        }
        return n10 != 0;
    }

    public static void S(String string) {
        q = string;
    }

    public static String j() {
        return q;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        Rectangle.a = KeyCombiner.a(5650482187004071345L, 4923548369076480519L, MethodHandles.lookup().lookupClass()).a(48210557858260L);
                        var20 = Rectangle.a ^ 77036142641982L;
                        Rectangle.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", "MfRhkb", (long)6045168651988637986L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[4];
                        var16_4 = 0;
                        var15_5 = "\u00c7n\u00db\u00a7[\u0081\u00f9\u007fe\u0019\u00c5\u00a1\u00f2~\u001e\u008d\u0010\u008c/#\u00b2\u00cb\f\u00c8\u00f0\u0002/\u00fd\u0090\u00f1\u00bc.\u00a3";
                        var17_6 = "\u00c7n\u00db\u00a7[\u0081\u00f9\u007fe\u0019\u00c5\u00a1\u00f2~\u001e\u008d\u0010\u008c/#\u00b2\u00cb\f\u00c8\u00f0\u0002/\u00fd\u0090\u00f1\u00bc.\u00a3".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Rectangle.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = " Y\u0015\u00d2\u0004<\u00cehF\u009a\u00d0\u001b\u00deY\u00e6\u0001@\u0002t\u00d9\u00b9\u00denf\t&\u00cf;q\u0085\u009f\u00d8\u0010\u00e7J\u00c1Tn\u00dd\u0017\f\u0014\u00b4\u0081W\u009a\u00e2\u00b8L";
                            var17_6 = " Y\u0015\u00d2\u0004<\u00cehF\u009a\u00d0\u001b\u00deY\u00e6\u0001@\u0002t\u00d9\u00b9\u00denf\t&\u00cf;q\u0085\u009f\u00d8\u0010\u00e7J\u00c1Tn\u00dd\u0017\f\u0014\u00b4\u0081W\u009a\u00e2\u00b8L".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Rectangle.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                Rectangle.b = var18_3;
                Rectangle.c = new String[4];
                Rectangle.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u00ceK\u0014\u008f\u00a4\u007f|\u0012\u00c9~0G?\u00cf\u00e4\u00c6\u00eeYR\u00e20}4\u00cc";
                var5_15 = "\u00ceK\u0014\u008f\u00a4\u007f|\u0012\u00c9~0G?\u00cf\u00e4\u00c6\u00eeYR\u00e20}4\u00cc".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl74:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        Rectangle.e = var6_12;
        Rectangle.f = new Integer[3];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7698;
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
                throw new RuntimeException("su/catlean/Rectangle", exception);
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
            Rectangle.c[n11] = Rectangle.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Rectangle.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Rectangle" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5098;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Rectangle", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rectangle.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Rectangle.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/Rectangle" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Rectangle.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(Rectangle.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

