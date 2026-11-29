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
import com.mojang.blaze3d.vertex.VertexFormat;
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
import kotlin.ranges.RangesKt;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.client.render.VertexFormats;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import su.catlean.RenderUtil;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.ShaderManager;
import su.catlean.BlurService;
import su.catlean.ReflectionUtil169;
import su.catlean.ShaderPass02;

public final class ReflectionUtil02 {
    private static int N;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public static final void O(@NotNull Matrix3x2fStack stack, float x10, float y10, float w2, float h10, float radiusValue, float outlineWidth, float mixValue, float alphaValue, @NotNull Color colorValue, @NotNull Color outlineColorValue, float radius2, float radius3, float radius4, long a10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x774EB3BBA995L;
        long l12 = l10 ^ 0x60DC7C5F9D6DL;
        long l13 = l10 ^ 0x271EED16DCF1L;
        long l14 = l10 ^ 0x3AE9607AB4D2L;
        long l15 = l10 ^ 0x75FA615CA668L;
        long l16 = l10 ^ 0x4A81140B6C30L;
        int n10 = (int)(l16 >>> 32);
        int n11 = (int)(l16 << 32 >>> 48);
        int n12 = (int)(l16 << 48 >>> 48);
        long l17 = l10 ^ 0xA523D21495DL;
        long l18 = l10 ^ 0x1C99101A4E4BL;
        Intrinsics.checkNotNullParameter(stack, (String)((Object)ReflectionUtil02.a("o", (int)6999, (long)(0x286D925EBDF8A5D9L ^ a10))));
        Intrinsics.checkNotNullParameter(colorValue, (String)((Object)ReflectionUtil02.a("o", (int)13118, (long)(0xBCB7FAC7C840DB3L ^ a10))));
        CallSite callSite = ReflectionInterop.a("A", (long)5651170899303518317L, (long)a10);
        Intrinsics.checkNotNullParameter(outlineColorValue, (String)((Object)ReflectionUtil02.a("o", (int)23343, (long)(0xC2315B2BD865A7L ^ a10))));
        float f10 = RangesKt.coerceIn(w2 / 10000.0f, 0.0f, 1.0f);
        float f11 = RangesKt.coerceIn(h10 / 10000.0f, 0.0f, 1.0f);
        float f12 = RangesKt.coerceIn(alphaValue, 0.0f, 1.0f);
        CallSite callSite2 = callSite;
        VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)ReflectionUtil02.a("o", (int)23851, (long)(0x46EFE74677F3E3A7L ^ a10))));
        PolygonRenderPass ib2 = PolygonRenderPass.P(PolygonRenderPass.P(PolygonRenderPass.P(PolygonRenderPass.P(new PolygonRenderPass(vertexFormat, 0, false, (int)ReflectionUtil02.b("h", (int)6107, (long)(0x695832453938D41AL ^ a10)), l12, null), x10 - 1.0f, y10 + h10 + WatermarkWidget.0f, 0.0f, l15, 4, null).k(n10, f10, f11, (short)n11, (char)n12).N(new Color(0.0f, 0.0f, f12, f12), l11), x10 - 1.0f, y10 - 1.0f, 0.0f, l15, 4, null).k(n10, f10, f11, (short)n11, (char)n12).N(new Color(0.0f, 0.0f, f12, f12), l11), x10 + w2 + WatermarkWidget.0f, y10 - 1.0f, 0.0f, l15, 4, null).k(n10, f10, f11, (short)n11, (char)n12).N(new Color(0.0f, 0.0f, f12, f12), l11), x10 + w2 + WatermarkWidget.0f, y10 + h10 + WatermarkWidget.0f, 0.0f, l15, 4, null).k(n10, f10, f11, (short)n11, (char)n12).N(new Color(0.0f, 0.0f, f12, f12), l11);
        RenderPipeline renderPipeline = ShaderManager.S.R();
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)stack);
        GpuBufferSlice gpuBufferSlice = ReflectionUtil169.e.b().write((DynamicUniformStorage.Uploadable)new ShaderPass02(radiusValue, radius2, radius3, radius4, l14, outlineWidth / WatermarkWidget.0f, RenderUtil.E.e(l13, colorValue, RenderUtil.E.D(l17, colorValue) * RenderUtil.E.p()), RenderUtil.E.e(l13, outlineColorValue, RenderUtil.E.D(l17, outlineColorValue) * RenderUtil.E.p()), mixValue));
        Map<CallSite, GpuTextureView> map = MapsKt.mapOf(TuplesKt.AutoArmor(ReflectionUtil02.a("o", (int)29988, (long)(0x3935AB9D36D94BABL ^ a10)), BlurService.Y.S()));
        try {
            PolygonRenderPass.j(ib2, renderPipeline, null, l18, gpuBufferSlice, null, matrix3x2f, map, (int)ReflectionUtil02.b("h", (int)5574, (long)(0x1E7EC0DDBEF25600L ^ a10)), null);
            if (callSite2 != false) {
                ReflectionInterop.a("A", (Object)new int[3], (long)5640935608928865779L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public static void M(Matrix3x2fStack matrix3x2fStack, float f10, float f11, float f12, float f13, float f14, int n10, float f15, float f16, char c10, float f17, Color color, Color color2, float f18, float f19, short s10, float f20, int n11, Object object) {
        int n12;
        long l10;
        block7: {
            long l11;
            block8: {
                CallSite callSite;
                block5: {
                    block6: {
                        l11 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ a;
                        l10 = l11 ^ 0x5E4ACEF30011L;
                        callSite = ReflectionInterop.a("A", (long)-7337478400450555792L, (long)l11);
                        try {
                            n12 = n11 & ReflectionUtil02.b("h", (int)25882, (long)(0x1E5172AC4F5A7211L ^ l11));
                            if (callSite == false) break block5;
                            if (n12 == 0) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f18 = f14;
                    }
                    n12 = n11 & ReflectionUtil02.b("h", (int)286, (long)(0xD45D3313E399617L ^ l11));
                }
                try {
                    if (callSite == false) break block7;
                    if (n12 == 0) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                f19 = f14;
            }
            n12 = n11 & ReflectionUtil02.b("h", (int)11509, (long)(0x7D1F7DD15B933BFDL ^ l11));
        }
        if (n12 != 0) {
            f20 = f14;
        }
        ReflectionUtil02.O(matrix3x2fStack, f10, f11, f12, f13, f14, f15, f16, f17, color, color2, f18, f19, f20, l10);
    }

    public static void r(int n10) {
        N = n10;
    }

    public static int S() {
        return N;
    }

    public static int U() {
        int n10 = ReflectionUtil02.S();
        try {
            if (n10 == 0) {
                return 113;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionUtil02.a(numberFormatException);
        }
        return 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ReflectionUtil02.a = KeyCombiner.a(9106332970689137380L, 2851530544483535703L, MethodHandles.lookup().lookupClass()).a(15555219402083L);
                        var20 = ReflectionUtil02.a ^ 70852680413538L;
                        ReflectionUtil02.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)0, (long)2664183020047983776L, (long)var20);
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
                        var18_3 = new String[5];
                        var16_4 = 0;
                        var15_5 = "\u00celh\u00d6Tt\u00d3\u00af{\u00bc\u00f2\u00ad\u00e8\"#\u0081\u00e7`\u0006i'\u00bd\u00ed\u00ad1\u00b3\u00d9\u00e6pY\u00a6)\u00fc\u001eS\u00e7\u00eb\u001b1\u00fa \u00dc\u00b6\u0088\u00ff\u00e3\u0085no\u0015\u00dbmAN\u0013\u00eeY\u00dae\u00ac\u009c<\u00a5\u00b9\u0007\u00acu\u0017]p\u00f8\u00a1\u0018\u0010\u00c8si\u00d0:LJ\u00ee\u009b\u00da\u001c\u00d4J\u00e3\u00e8O";
                        var17_6 = "\u00celh\u00d6Tt\u00d3\u00af{\u00bc\u00f2\u00ad\u00e8\"#\u0081\u00e7`\u0006i'\u00bd\u00ed\u00ad1\u00b3\u00d9\u00e6pY\u00a6)\u00fc\u001eS\u00e7\u00eb\u001b1\u00fa \u00dc\u00b6\u0088\u00ff\u00e3\u0085no\u0015\u00dbmAN\u0013\u00eeY\u00dae\u00ac\u009c<\u00a5\u00b9\u0007\u00acu\u0017]p\u00f8\u00a1\u0018\u0010\u00c8si\u00d0:LJ\u00ee\u009b\u00da\u001c\u00d4J\u00e3\u00e8O".length();
                        var14_7 = 40;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ReflectionUtil02.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "O\u008d\b.Dp\u00e6\u00d7\u00efs\u0019!\u00d8ed\f:\u00f7\u0081\u00b3\u00de\u00e8\u00ac\u009d\u00e5!_e\u009a\u00ef\u00baj \u00c7W\u00c0z\u00a7\u0014\u00be6\u0096\u0085\u00f1?\u00b2\u008bS\u00a9\u0092\u0016\u00ec\u0086A\u0013\u0088\u008a)/KKb\u00cd\u00c3\u0081";
                            var17_6 = "O\u008d\b.Dp\u00e6\u00d7\u00efs\u0019!\u00d8ed\f:\u00f7\u0081\u00b3\u00de\u00e8\u00ac\u009d\u00e5!_e\u009a\u00ef\u00baj \u00c7W\u00c0z\u00a7\u0014\u00be6\u0096\u0085\u00f1?\u00b2\u008bS\u00a9\u0092\u0016\u00ec\u0086A\u0013\u0088\u008a)/KKb\u00cd\u00c3\u0081".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ReflectionUtil02.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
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
                ReflectionUtil02.b = var18_3;
                ReflectionUtil02.c = new String[5];
                ReflectionUtil02.g = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "]\u0015Y\u00cfB)\u00ac\u00cd\u0014\u00e5\u00b41\u00ae|\r\u00a8\u0003\u000et-w\u0093\u00e1~";
                var5_15 = "]\u0015Y\u00cfB)\u00ac\u00cd\u0014\u00e5\u00b41\u00ae|\r\u00a8\u0003\u000et-w\u0093\u00e1~".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\t\u00f9\u0091\u0012h\u007f\u00f1\u00f4!\u008f\u00d3@:UU(";
                    var5_15 = "\t\u00f9\u0091\u0012h\u007f\u00f1\u00f4!\u008f\u00d3@:UU(".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl92:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl105:
                // 1 sources

                ** continue;
            }
        }
        ReflectionUtil02.e = var6_12;
        ReflectionUtil02.f = new Integer[5];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x71E8;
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
                throw new RuntimeException("su/catlean/ReflectionUtil02", exception);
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
            ReflectionUtil02.c[n11] = ReflectionUtil02.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil02.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xCA6;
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
                throw new RuntimeException("su/catlean/ReflectionUtil02", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil02.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil02.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil02" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil02.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil02.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

