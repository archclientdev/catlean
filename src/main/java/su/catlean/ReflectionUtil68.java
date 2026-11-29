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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import su.catlean.ReflectionUtil69;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;

final class ReflectionUtil68 {
    private float b;
    private float r;
    private float s;
    private float S;
    private float z;
    private float m;
    private float d;
    private float X;
    private float H;
    private int i;
    private float y;
    private final float o;
    private final int D;
    private final int G;
    private static final long a;
    private static final long[] c;
    private static final Integer[] e;
    private static final Map f;

    public ReflectionUtil68(float x10, float y10, float z10, short a10, float prevX, float prevY, float prevZ, float motionX, float motionY, float motionZ, int age, float rotation, float rotationSpeed, long a11, int offset, int maxAge) {
        long l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ a;
        this.b = x10;
        this.r = y10;
        CallSite callSite = ReflectionInterop.a("A", (long)4027349510790691332L, (long)l10);
        try {
            this.s = z10;
            this.S = prevX;
            this.z = prevY;
            this.m = prevZ;
            this.d = motionX;
            this.X = motionY;
            this.H = motionZ;
            this.i = age;
            this.y = rotation;
            this.o = rotationSpeed;
            this.D = offset;
            this.G = maxAge;
            if (ReflectionInterop.a("A", (long)3998551282611794455L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[5], (long)3917299653839747926L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public ReflectionUtil68(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, long l10, int n10, float f19, float f20, int n11, int n12, int n13, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x4610F67677C5L;
        long l13 = l11 ^ 0x7CC82565922CL;
        long l14 = l11 ^ 0x76DBB0958A59L;
        int n14 = (int)(l14 >>> 48);
        long l15 = l14 << 16 >>> 16;
        CallSite callSite = ReflectionInterop.a("A", (long)-974160874216259685L, (long)l10);
        if ((n13 & ReflectionUtil68.a("b", (int)22478, (long)(0x38F34C1B7EBAD4BL ^ l10))) != 0) {
            f13 = f10;
        }
        if ((n13 & ReflectionUtil68.a("b", (int)4481, (long)(0x3A5A9D7B4846B0FL ^ l10))) != 0) {
            f14 = f11;
        }
        if ((n13 & ReflectionUtil68.a("b", (int)25108, (long)(0x3917C9D6766F9893L ^ l10))) != 0) {
            f15 = f12;
        }
        if ((n13 & ReflectionUtil68.a("b", (int)26859, (long)(0x2CF316222A071267L ^ l10))) != 0) {
            f16 = ReflectionUtil69.h(l13, RangesKt.rangeTo(-0.1f, 0.1f), false, WatermarkWidget, null);
        }
        if ((n13 & ReflectionUtil68.a("b", (int)21869, (long)(0x255A5447EB032FE2L ^ l10))) != 0) {
            f17 = ReflectionUtil69.h(l13, RangesKt.rangeTo(0.01f, 0.03f), false, WatermarkWidget, null);
        }
        if ((n13 & ReflectionUtil68.a("b", (int)8739, (long)(0x146BBF8CE19D58A5L ^ l10))) != 0) {
            f18 = ReflectionUtil69.h(l13, RangesKt.rangeTo(-0.1f, 0.1f), false, WatermarkWidget, null);
        }
        if ((n13 & ReflectionUtil68.a("b", (int)32675, (long)(0x768AD6684DEC8523L ^ l10))) != 0) {
            n10 = 0;
        }
        if ((n13 & ReflectionUtil68.a("b", (int)1411, (long)(0x9BB8F38097CFF0EL ^ l10))) != 0) {
            f19 = ReflectionUtil69.h(l13, RangesKt.rangeTo(-15.0f, 15.0f), false, WatermarkWidget, null);
        }
        if ((n13 & ReflectionUtil68.a("b", (int)28443, (long)(0x270BE415B0949598L ^ l10))) != 0) {
            f20 = ReflectionUtil69.h(l13, RangesKt.rangeTo(-0.5f, 0.5f), false, WatermarkWidget, null);
        }
        if ((n13 & ReflectionUtil68.a("b", (int)25492, (long)(0x7CF5029B220E9915L ^ l10))) != 0) {
            n11 = ReflectionUtil69.l(new IntRange(0, (int)ReflectionUtil68.a("b", (int)29894, (long)(0x346E4A5147CB8E4EL ^ l10))), false, WatermarkWidget, null, l12);
        }
        if ((n13 & ReflectionUtil68.a("b", (int)21245, (long)(0x7217ACA62ADB2874L ^ l10))) != 0) {
            n12 = ReflectionUtil69.l(new IntRange((int)ReflectionUtil68.a("b", (int)27099, (long)(0x15811ACFBDFE135FL ^ l10)), (int)ReflectionUtil68.a("b", (int)13100, (long)(0x45CB393BF24BC9AEL ^ l10))), false, WatermarkWidget, null, l12);
        }
        this(f10, f11, f12, (short)n14, f13, f14, f15, f16, f17, f18, n10, f19, f20, l15, n11, n12);
        if (callSite != null) {
            ReflectionInterop.a("A", (Object)new int[5], (long)-1001533486813531742L, (long)l10);
        }
    }

    public final float y() {
        return this.b;
    }

    public final void w(float f10) {
        this.b = f10;
    }

    public final float K() {
        return this.r;
    }

    public final void Y(float f10) {
        this.r = f10;
    }

    public final float o() {
        return this.s;
    }

    public final void f(float f10) {
        this.s = f10;
    }

    public final float e() {
        return this.S;
    }

    public final void A(float f10) {
        this.S = f10;
    }

    public final float Q() {
        return this.z;
    }

    public final void u(float f10) {
        this.z = f10;
    }

    public final float Z() {
        return this.m;
    }

    public final void a(float f10) {
        this.m = f10;
    }

    public final float g() {
        return this.d;
    }

    public final void l(float f10) {
        this.d = f10;
    }

    public final float q() {
        return this.X;
    }

    public final void I(float f10) {
        this.X = f10;
    }

    public final float T() {
        return this.H;
    }

    public final void e(float f10) {
        this.H = f10;
    }

    public final int i() {
        return this.i;
    }

    public final void n(int n10) {
        this.i = n10;
    }

    public final float m() {
        return this.y;
    }

    public final void q(float f10) {
        this.y = f10;
    }

    public final float R() {
        return this.o;
    }

    public final int a() {
        return this.D;
    }

    public final int J() {
        return this.G;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block9: {
            block8: {
                ReflectionUtil68.a = KeyCombiner.a(9195859816481851776L, 8367102295321958483L, MethodHandles.lookup().lookupClass()).a(111944678295625L);
                ReflectionUtil68.f = new HashMap<K, V>(13);
                var0 = ReflectionUtil68.a ^ 79783794775858L;
                var2Fixall = Cipher.getInstance("DES/CBC/NoPadding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[14];
                var5_4 = 0;
                var6_5 = "]\u0019\u00b7'Gn\"\u00d3\u00fffR\u001e\u00fe\u00d9\u00ffM\u0014\u008a\u00a0\u0090\u0084\u008f#\u00ff\u00c6\u00e0\u008f;\f\u0086\u00eew\u00c8\u00cd\u00b0 \u0087_\u00ea\u00ae\u00d5\u00e6\u00caqeI\u00ec\u00cd\u008eVK\u001b\u00d0\u00a2\u00cd\u0092:mCF\u00a0\u00d3\u0016\u00fe \u00fc\u00134\u00d4\u00ef\u0097\u001cu\u00e9\u00dc\"\u0015\u00cdtf\u00db\u00ad\u0019\u00aa\u009c\u008c\u001e-\u0000\u00adl\u009a\u001d\u007f\u00bf5";
                var7_6 = "]\u0019\u00b7'Gn\"\u00d3\u00fffR\u001e\u00fe\u00d9\u00ffM\u0014\u008a\u00a0\u0090\u0084\u008f#\u00ff\u00c6\u00e0\u008f;\f\u0086\u00eew\u00c8\u00cd\u00b0 \u0087_\u00ea\u00ae\u00d5\u00e6\u00caqeI\u00ec\u00cd\u008eVK\u001b\u00d0\u00a2\u00cd\u0092:mCF\u00a0\u00d3\u0016\u00fe \u00fc\u00134\u00d4\u00ef\u0097\u001cu\u00e9\u00dc\"\u0015\u00cdtf\u00db\u00ad\u0019\u00aa\u009c\u008c\u001e-\u0000\u00adl\u009a\u001d\u007f\u00bf5".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    Internal36 = var8_3;
                    ReflectionUtil156 = var5_4++;
                    EnumHolder136 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[WatermarkWidget] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    EnumHolder137 = -1;
                    break block8;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    Internal36[ReflectionUtil156] = ReflectionUtil157;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\u001a\u0085N\u00cf\u00bfm<C\u00c3@=j\u00ba\u00a7h\\";
                    var7_6 = "\u001a\u0085N\u00cf\u00bfm<C\u00c3@=j\u00ba\u00a7h\\".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        Internal36 = var8_3;
                        ReflectionUtil156 = var5_4++;
                        EnumHolder136 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[WatermarkWidget] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        EnumHolder137 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    Internal36[ReflectionUtil156] = ReflectionUtil157;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = EnumHolder136;
            var12_10 = var2Fixall.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            ReflectionUtil157 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[WatermarkWidget] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (EnumHolder137) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl52:
                // 1 sources

                ** continue;
            }
        }
        ReflectionUtil68.c = var8_3;
        ReflectionUtil68.e = new Integer[14];
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static int a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x9B1;
        if (e[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = c[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])f.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil68", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil68.e[n11] = n12;
        }
        return e[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil68.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil68" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil68.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

