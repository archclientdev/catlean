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

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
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
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import su.catlean.UniformBuffer;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil94;
import su.catlean.Mc;
import su.catlean.ShaderManager;

public final class ReflectionUtil78 {
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public static final void N(float x10, float y10, float w2, long a10, float h10, float radiusValue, float outline, float mixValue, float alphaValue, @NotNull Color colorValue, @NotNull Color outlineColorValue, @Nullable Matrix3x2fStack matrix, @NotNull Identifier textureId) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x7C273C3F5DEL;
        long l12 = l10 ^ 0x1E2A940E550EL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        long l13 = l10 ^ 0x12E46EC0CEDBL;
        long l14 = l10 ^ 0x21C2A32333D4L;
        long l15 = l10 ^ 0x7B871F8626F8L;
        Intrinsics.checkNotNullParameter(colorValue, (String)((Object)ReflectionUtil78.a("c", (int)9008, (long)(0x2741F8142FC67D88L ^ a10))));
        Intrinsics.checkNotNullParameter(outlineColorValue, (String)((Object)ReflectionUtil78.a("c", (int)27554, (long)(0x710E2B06FF1B351CL ^ a10))));
        Intrinsics.checkNotNullParameter(textureId, (String)((Object)ReflectionUtil78.a("c", (int)19277, (long)(0x2757D4125CDE95F4L ^ a10))));
        GpuTextureView gpuTextureView = Mc.H((short)n10, (short)n11, n12).getTextureManager().getTexture(textureId).getGlTextureView();
        Intrinsics.checkNotNullExpressionValue(gpuTextureView, (String)((Object)ReflectionUtil78.a("c", (int)3265, (long)(0x65AEECB61478527AL ^ a10))));
        GpuTextureView gpuTextureView2 = gpuTextureView;
        PolygonRenderPass ib2 = PolygonRenderPass.P(PolygonRenderPass.P(PolygonRenderPass.P(PolygonRenderPass.P(new PolygonRenderPass(null, 0, false, (int)ReflectionUtil78.b("v", (int)6675, (long)(0x7337C6B525040F2AL ^ a10)), l11, null), x10 - 1.0f, y10 - 1.0f, 0.0f, l13, 4, null), x10 - 1.0f, y10 + h10 + WatermarkWidget.0f, 0.0f, l13, 4, null), x10 + w2 + WatermarkWidget.0f, y10 + h10 + WatermarkWidget.0f, 0.0f, l13, 4, null), x10 + w2 + WatermarkWidget.0f, y10 - 1.0f, 0.0f, l13, 4, null);
        RenderPipeline renderPipeline = ShaderManager.S.k();
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)matrix);
        GpuBufferSlice gpuBufferSlice = ReflectionUtil94.o.m().write((DynamicUniformStorage.Uploadable)new UniformBuffer(l14, w2, h10, radiusValue, alphaValue, outline / WatermarkWidget.0f, colorValue, outlineColorValue, mixValue));
        Map<CallSite, GpuTextureView> map = MapsKt.mapOf(TuplesKt.AutoArmor(ReflectionUtil78.a("c", (int)7597, (long)(0xC46F3CA1E0A4317L ^ a10)), gpuTextureView2));
        PolygonRenderPass.j(ib2, renderPipeline, null, l15, gpuBufferSlice, null, matrix3x2f, map, (int)ReflectionUtil78.b("v", (int)24002, (long)(0x5C522C8BFE2048FAL ^ a10)), null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        i.a = KeyCombiner.a(8831182232378113179L, 5261482053716502819L, MethodHandles.lookup().lookupClass()).a(201967952644509L);
                        i.d = new HashMap<K, V>(13);
                        var11 = i.a ^ 90390328050323L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[5];
                        var18_4 = 0;
                        var17_5 = "\u009f\u0002H\u0019\u0006O4\u00df\u00d1\u00e9-9S:\u0011\u00f0\u00f5+\u00a0\u00f4\u0084!\u00fb\u0083\u00c8\u00a8\u000bI\u00d1{\u00be\u00d6(\u0092\u000fzD\u00c4\u00d2z \u00a4\u00bc8\u00ca\u001b\u0082\u00875^\u00ce~\u00bft\u001e\u0097E \u0007\u00f8N\u00be\u0086\u00e3\u00d5\u00e6!N\u00c3KH\u0015\u001c \u00df\u0087\u00ec\u00fbM\u0089.\u00ed,s\u0096\b\u009e\u00a1\u00b7\u0001\u0002\u00c5\u001d\u00a7\u00e1\u00b4g\u00d3_\u0000\u00ab\u0017\u00a5\u0098!S";
                        var19_6 = "\u009f\u0002H\u0019\u0006O4\u00df\u00d1\u00e9-9S:\u0011\u00f0\u00f5+\u00a0\u00f4\u0084!\u00fb\u0083\u00c8\u00a8\u000bI\u00d1{\u00be\u00d6(\u0092\u000fzD\u00c4\u00d2z \u00a4\u00bc8\u00ca\u001b\u0082\u00875^\u00ce~\u00bft\u001e\u0097E \u0007\u00f8N\u00be\u0086\u00e3\u00d5\u00e6!N\u00c3KH\u0015\u001c \u00df\u0087\u00ec\u00fbM\u0089.\u00ed,s\u0096\b\u009e\u00a1\u00b7\u0001\u0002\u00c5\u001d\u00a7\u00e1\u00b4g\u00d3_\u0000\u00ab\u0017\u00a5\u0098!S".length();
                        var16_7 = 32;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ReflectionUtil78.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00de*mr\u0017\u00b9\u0081\u00deq:F\u00f5MB\u0094\u00ee>~q\u00d9\u00c3\u00cf\u009a\u00fd(\u0097\u00f6v\u00ab\u00d4\u00b0\u00ce\u00ab\u00c9\u00bb\u00e8\u00d5\u00f3\\\u00e0N\u00a6c\u0081FS\u00e1\u0088\u0089\u00c0\u008f\u0019\u00d2m\u00bc\u00b7;_\u00b7\u00d2\u00dcq\u0082\u009dB";
                            var19_6 = "\u00de*mr\u0017\u00b9\u0081\u00deq:F\u00f5MB\u0094\u00ee>~q\u00d9\u00c3\u00cf\u009a\u00fd(\u0097\u00f6v\u00ab\u00d4\u00b0\u00ce\u00ab\u00c9\u00bb\u00e8\u00d5\u00f3\\\u00e0N\u00a6c\u0081FS\u00e1\u0088\u0089\u00c0\u008f\u0019\u00d2m\u00bc\u00b7;_\u00b7\u00d2\u00dcq\u0082\u009dB".length();
                            var16_7 = 24;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ReflectionUtil78.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl51:
                        // 1 sources

                        ** continue;
                    }
                }
                i.b = var20_3;
                i.c = new String[5];
                i.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\u0082\u00e7\u0082P,\u0013eS\u00ef\u0097Ut\u009e\u00ce`\u00da";
                var5_15 = "\u0082\u00e7\u0082P,\u0013eS\u00ef\u0097Ut\u009e\u00ce`\u00da".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl73:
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
        i.e = var6_12;
        i.f = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x796D;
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
                throw new RuntimeException("su/catlean/ReflectionUtil78", exception);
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
            i.c[n11] = ReflectionUtil78.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil78.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil78" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x32EE;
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
                throw new RuntimeException("su/catlean/ReflectionUtil78", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            i.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil78.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil78" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(i.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(i.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

