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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.option.Perspective;
import org.jetbrains.annotations.NotNull;
import su.catlean.ClickGuiState;
import su.catlean.api.event.events.render.CameraOffsetEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.LambdaFn33;

public final class NoCameraClip
extends ModuleBase {
    @NotNull
    public static final NoCameraClip b;
    static final /* synthetic */ KProperty[] L;
    @NotNull
    private static final LambdaFn33 K;
    @NotNull
    private static ClickGuiState c;
    @NotNull
    private static Perspective Y;
    private static final long d;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;

    private NoCameraClip(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x78BED012C819L;
        long cfr_ignored_0 = 0x19671CD23478B43AL ^ l10;
        super(l11, "no-camera-clip", CategoryRegistry.g(), null, 4, null);
    }

    private final float f(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ d;
        long l12 = l11 ^ 0x51F5AE22B2ADL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)K.k((short)n10, this, L[0], (short)n11, n12)).floatValue();
    }

    private final void P(int n10, int n11, float f10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ d;
        long l11 = l10 ^ 0x599BF37F8B4L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        K.P(this, n12, L[0], (short)n13, Float.valueOf(f10), (short)n14);
    }

    @Flow
    private final void T(Render3DEvent render3DEvent) {
        block4: {
            long l10;
            block5: {
                long l11;
                long l12 = l11 = d ^ 0x5F0DA83ED55DL;
                l10 = l12 ^ 0x19D496C691E1L;
                long l13 = l12 ^ 0x2567A4E364CDL;
                int n10 = (int)(l13 >>> 48);
                int n11 = (int)(l13 << 16 >>> 48);
                int n12 = (int)(l13 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)1710437132799227416L, (long)l11);
                try {
                    try {
                        if (callSite != null) break block4;
                        if (Y == Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.getPerspective()) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    c.T(0.0f);
                    Perspective perspective = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.getPerspective();
                    long cfr_ignored_0 = 0x73ED067FB2C9B71L ^ l11;
                    Intrinsics.checkNotNullExpressionValue(perspective, "getCameraType(...)");
                    Y = perspective;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            c.j(1.0f, l10);
        }
    }

    @Flow
    private final void g(CameraOffsetEvent cameraOffsetEvent) {
        long l10 = d ^ 0x2EE895F5B38FL;
        long l11 = l10 ^ 0x4DED16E1F3FFL;
        int n10 = (int)(l11 >>> 56);
        long l12 = l11 << 8 >>> 8;
        cameraOffsetEvent.setOffset(1.0f + (this.f((byte)n10, l12) - 1.0f) * EnumHolder20.a());
        cameraOffsetEvent.cancel();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block17: {
            block16: {
                block15: {
                    block14: {
                        NoCameraClip.d = KeyCombiner.a(-9205541688730194748L, 4757827217016429599L, MethodHandles.lookup().lookupClass()).a(153672625633326L);
                        EnumHolder135 = var23 = NoCameraClip.d ^ 68150231019890L;
                        var25Fixall = EnumHolder135 ^ 21552386171415L;
                        var27_2 = EnumHolder135 ^ 16734756466316L;
                        Proxy = EnumHolder135 ^ 76959082831517L;
                        var29_3 = (int)(Proxy >>> 48);
                        var30_4 = (int)(Proxy << 16 >>> 48);
                        var31_5 = (int)(Proxy << 32 >>> 32);
                        NoCameraClip.g = new HashMap<K, V>(13);
                        var14_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var23 >>> 56);
                        for (var15_7 = 1; var15_7 < 8; ++var15_7) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var15_7] = (byte)(var23 << var15_7 * 8 >>> 56);
                        }
                        var14_6.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var21_8 = new String[5];
                        var19_9 = 0;
                        var18_10 = "\u00ee5o\u00ced\u00f8\u00eaS\u00fb}\u00bd`\u00f5&\u0016\u00f8\u0014\u00bc\u001d_3=\n\u0012\u009d\u00e5!\u0014\u00e3\u0095\u00ab\u000f\u0018^\u00077*\u00f3\u00c0\u0089Vd\u00e6R\u00a6z\u0005_C\u00af\u0014\u00f1\u00ed1oC= \u00aeb\u00fb\u00a5\\kVqNn\u00a6\u00e6s\u0096g\u000b\u0090Y\u009e\u00ea\u00ee+\u0090dfN-(u\u00b7\u00b7\u00c1";
                        var20_11 = "\u00ee5o\u00ced\u00f8\u00eaS\u00fb}\u00bd`\u00f5&\u0016\u00f8\u0014\u00bc\u001d_3=\n\u0012\u009d\u00e5!\u0014\u00e3\u0095\u00ab\u000f\u0018^\u00077*\u00f3\u00c0\u0089Vd\u00e6R\u00a6z\u0005_C\u00af\u0014\u00f1\u00ed1oC= \u00aeb\u00fb\u00a5\\kVqNn\u00a6\u00e6s\u0096g\u000b\u0090Y\u009e\u00ea\u00ee+\u0090dfN-(u\u00b7\u00b7\u00c1".length();
                        var17_12 = 32;
                        var16_13 = -1;
lbl28:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var16_13;
                            EnumHolder137 = var18_10.substring(EnumHolder136, EnumHolder136 + var17_12);
                            ReflectionUtil157 = -1;
                            break block14;
                            break;
                        }
lbl33:
                        // 1 sources

                        while (true) {
                            var21_8[var19_9++] = NoCameraClip.b(var22_14).intern();
                            if ((var16_13 += var17_12) < var20_11) {
                                var17_12 = var18_10.charAt(var16_13);
                                ** continue;
                            }
                            var18_10 = "\r\u00c5\u00f7 yZ\u0098*\u0095E\u00c5\u0099x\u00b6\u001a<?\u0097\u00da\u00e3\u0005\u0089c\u0081\u00c6?\u00ad\u00d5+\u00f8\u0018RW\u009d\u0005<\u00d9\u0004\u00f3\u001c 0>\u008fu:\u00f2\u00c4\u0092~\u00cf\u00eb\u008ec\u00b0\u00fd\u00dc\u00dcL\u00f3a\f0,O\u00cc\u00bd\u0081A4v\"\u00bd";
                            var20_11 = "\r\u00c5\u00f7 yZ\u0098*\u0095E\u00c5\u0099x\u00b6\u001a<?\u0097\u00da\u00e3\u0005\u0089c\u0081\u00c6?\u00ad\u00d5+\u00f8\u0018RW\u009d\u0005<\u00d9\u0004\u00f3\u001c 0>\u008fu:\u00f2\u00c4\u0092~\u00cf\u00eb\u008ec\u00b0\u00fd\u00dc\u00dcL\u00f3a\f0,O\u00cc\u00bd\u0081A4v\"\u00bd".length();
                            var17_12 = 40;
                            var16_13 = -1;
lbl42:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var16_13;
                                EnumHolder137 = var18_10.substring(RenderUtil08, RenderUtil08 + var17_12);
                                ReflectionUtil157 = 0;
                                break block14;
                                break;
                            }
                            break;
                        }
lbl47:
                        // 1 sources

                        while (true) {
                            var21_8[var19_9++] = NoCameraClip.b(var22_14).intern();
                            if ((var16_13 += var17_12) < var20_11) {
                                var17_12 = var18_10.charAt(var16_13);
                                ** continue;
                            }
                            break block15;
                            break;
                        }
                    }
                    var22_14 = var14_6.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl59:
                        // 1 sources

                        ** continue;
                    }
                }
                NoCameraClip.e = var21_8;
                NoCameraClip.f = new String[5];
                var9_15 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var23 >>> 56);
                for (var10_16 = 1; var10_16 < 8; ++var10_16) {
                    v11 = v11;
                    v11[var10_16] = (byte)(var23 << var10_16 * 8 >>> 56);
                }
                break block16;
lbl73:
                // 1 sources

                while (true) {
                    continue;
                    break;
                }
            }
            var9_15.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
            var11_18 = -5538179853154589650L;
            var13_19 = var9_15.doFinal(new byte[]{(byte)(var11_18 >>> 56), (byte)(var11_18 >>> 48), (byte)(var11_18 >>> 40), (byte)(var11_18 >>> 32), (byte)(var11_18 >>> 24), (byte)(var11_18 >>> 16), (byte)(var11_18 >>> 8), (byte)var11_18});
            ** while (true)
            var7_17 = ((long)var13_19[0] & 255L) << 56 | ((long)var13_19[1] & 255L) << 48 | ((long)var13_19[WatermarkWidget] & 255L) << 40 | ((long)var13_19[3] & 255L) << 32 | ((long)var13_19[4] & 255L) << 24 | ((long)var13_19[5] & 255L) << 16 | ((long)var13_19[6] & 255L) << 8 | (long)var13_19[7] & 255L;
            var2_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v12 = SecretKeyFactory.getInstance("DES");
            v13 = new byte[8];
            v14 = v13;
            v13[0] = (byte)(var23 >>> 56);
            for (var3_21 = 1; var3_21 < 8; ++var3_21) {
                v14 = v14;
                v14[var3_21] = (byte)(var23 << var3_21 * 8 >>> 56);
            }
            break block17;
lbl94:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_20.init(WatermarkWidget, (Key)v12.generateSecret(new DESKeySpec(v14)), new IvParameterSpec(new byte[8]));
        var4_23 = 8103265642977884618L;
        var6_24 = var2_20.doFinal(new byte[]{(byte)(var4_23 >>> 56), (byte)(var4_23 >>> 48), (byte)(var4_23 >>> 40), (byte)(var4_23 >>> 32), (byte)(var4_23 >>> 24), (byte)(var4_23 >>> 16), (byte)(var4_23 >>> 8), (byte)var4_23});
        ** while (true)
        var0_22 = ((long)var6_24[0] & 255L) << 56 | ((long)var6_24[1] & 255L) << 48 | ((long)var6_24[WatermarkWidget] & 255L) << 40 | ((long)var6_24[3] & 255L) << 32 | ((long)var6_24[4] & 255L) << 24 | ((long)var6_24[5] & 255L) << 16 | ((long)var6_24[6] & 255L) << 8 | (long)var6_24[7] & 255L;
        var32_25 = new KProperty[1];
        6177621725216763467L ^ var23;
        2775866982339269236L ^ var23;
        var32_25[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(NoCameraClip.class, "distance", "getDistance()F", 0));
        NoCameraClip.L = var32_25;
        NoCameraClip.b = new NoCameraClip(var25Fixall);
        5935503505631197646L ^ var23;
        NoCameraClip.K = SettingFactory.g(NoCameraClip.b, "distance", 3.0f, RangesKt.rangeTo(1.0f, 20.0f), null, null, (int)var7_17, var27_2, null);
        NoCameraClip.c = new ClickGuiState(Easing.OUT_QUINT, var0_22, (short)var29_3, (short)var30_4, var31_5);
        NoCameraClip.Y = Perspective.FIRST_PERSON;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String b(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x949;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/NoCameraClip", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            NoCameraClip.f[n11] = NoCameraClip.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = NoCameraClip.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/NoCameraClip" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NoCameraClip.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

