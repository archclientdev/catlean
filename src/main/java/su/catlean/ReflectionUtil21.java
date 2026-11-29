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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import su.catlean.ShaderPass07;
import su.catlean.ReflectionUtil17;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ShaderManager;

public final class ReflectionUtil21 {
    private static String[] H;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    /*
     * WARNING - void declaration
     */
    public static final void m(float x10, float y10, float w2, float h10, float originRadius, long a10, @NotNull Color colorValue1, @NotNull Color colorValue2, @NotNull Color colorValue3, @NotNull Color colorValue4, @NotNull Matrix3x2fStack matrix, float originOutline, @NotNull Color outlineColorValue) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x18E59440185FL;
        long l12 = l10 ^ 0xF775BA42CA7L;
        long l13 = l10 ^ 0x169FBC698C77L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        long l14 = l10 ^ 0x1A5146A717A2L;
        long l15 = l10 ^ 0x1E1AF82E9E41L;
        long l16 = l10 ^ 0x733237E1FF81L;
        Intrinsics.checkNotNullParameter(colorValue1, (String)((Object)ReflectionUtil21.a("k", (int)21764, (long)(0x641A820058C2F2A3L ^ a10))));
        CallSite callSite = ReflectionInterop.a("A", (long)-59283100601977487L, (long)a10);
        Intrinsics.checkNotNullParameter(colorValue2, (String)((Object)ReflectionUtil21.a("k", (int)24481, (long)(0x4E9B6FEBBBDAF80EL ^ a10))));
        Intrinsics.checkNotNullParameter(colorValue3, (String)((Object)ReflectionUtil21.a("k", (int)20187, (long)(0x137A2097D91A697FL ^ a10))));
        Intrinsics.checkNotNullParameter(colorValue4, (String)((Object)ReflectionUtil21.a("k", (int)18737, (long)(0x66A3B644AB8EEE91L ^ a10))));
        CallSite callSite2 = callSite;
        Intrinsics.checkNotNullParameter(matrix, (String)((Object)ReflectionUtil21.a("k", (int)22669, (long)(0x5581C5959A827F2BL ^ a10))));
        Intrinsics.checkNotNullParameter(outlineColorValue, (String)((Object)ReflectionUtil21.a("k", (int)1040, (long)(0x6F6C79753C50A3B1L ^ a10))));
        VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)ReflectionUtil21.a("k", (int)28365, (long)(0x12DA3F7AD166C96EL ^ a10))));
        PolygonRenderPass ib2 = PolygonRenderPass.P(PolygonRenderPass.P(PolygonRenderPass.P(PolygonRenderPass.P(new PolygonRenderPass(vertexFormat, 0, false, (int)ReflectionUtil21.b("a", (int)25941, (long)(0x652CC75ACC811C80L ^ a10)), l12, null), x10 - 1.0f, y10 - 1.0f, 0.0f, l14, 4, null).N(colorValue2, l11), x10 - 1.0f, y10 + h10 + WatermarkWidget.0f, 0.0f, l14, 4, null).N(colorValue1, l11), x10 + w2 + WatermarkWidget.0f, y10 + h10 + WatermarkWidget.0f, 0.0f, l14, 4, null).N(colorValue3, l11), x10 + w2 + WatermarkWidget.0f, y10 - 1.0f, 0.0f, l14, 4, null).N(colorValue4, l11);
        RenderPipeline renderPipeline = ShaderManager.S.E();
        Framebuffer framebuffer = Mc.H((short)n10, (short)n11, n12).getFramebuffer();
        Intrinsics.checkNotNullExpressionValue(framebuffer, (String)((Object)ReflectionUtil21.a("k", (int)14784, (long)(0x2BB90F701FCF9E62L ^ a10))));
        Framebuffer framebuffer2 = framebuffer;
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)matrix);
        GpuBufferSlice gpuBufferSlice = ReflectionUtil17.K.G().write((DynamicUniformStorage.Uploadable)new ShaderPass07(w2, h10, originRadius, originOutline / WatermarkWidget.0f, l15, outlineColorValue));
        try {
            PolygonRenderPass.j(ib2, renderPipeline, framebuffer2, l16, gpuBufferSlice, null, matrix3x2f, null, (int)ReflectionUtil21.b("a", (int)12805, (long)(0x2317D416237BCBD1L ^ a10)), null);
            if (ReflectionInterop.a("A", (long)-37790383356118509L, (long)a10) == null) {
                void var27_22;
                ReflectionInterop.a("A", (int)(++var27_22), (long)-4705895100399690L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public static void f(float f10, float f11, float f12, float f13, float f14, Color color, Color color2, Color color3, Color color4, Matrix3x2fStack matrix3x2fStack, long l10, float f15, Color color5, int n10, Object object) {
        int n11;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = a ^ l10) ^ 0x47B43E8018E8L;
                CallSite callSite = ReflectionInterop.a("A", (long)-3588961532673440659L, (long)l10);
                try {
                    n11 = n10 & ReflectionUtil21.b("a", (int)26807, (long)(0x4A5D820415DBA07DL ^ l10));
                    if (callSite == false) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                f15 = 0.0f;
            }
            n11 = n10 & ReflectionUtil21.b("a", (int)32212, (long)(0x3FD09ABD219FB51FL ^ l10));
        }
        if (n11 != 0) {
            Color color6 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color6, (String)((Object)ReflectionUtil21.a("k", (int)15216, (long)(0x42CABE0BD1732DC9L ^ l10))));
            color5 = color6;
        }
        ReflectionUtil21.m(f10, f11, f12, f13, f14, l11, color, color2, color3, color4, matrix3x2fStack, f15, color5);
    }

    public static void O(String[] stringArray) {
        H = stringArray;
    }

    public static String[] D() {
        return H;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ReflectionUtil21.a = KeyCombiner.a(7797624757879591683L, 6523545235810490456L, MethodHandles.lookup().lookupClass()).a(215956596142845L);
                        var20 = ReflectionUtil21.a ^ 87047481575775L;
                        ReflectionUtil21.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)-2224538838776278169L, (long)var20);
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
                        var18_3 = new String[9];
                        var16_4 = 0;
                        var15_5 = "z&\u0000s\u00c5)\u0087\u0000\u008f;A\u0082\u009a\u0098\u0084\u00bd\u008a3Z\u00dbG\u001fKt\u007f\u001d\u0019YV\u00a5Pa\u0010\u008e/\u00b4@J\u00bc\u000f\tA\u00ba\u00ce>\u0086x\n\u00a3\u0010k\u00dc\u00d8\u00a1nO\u0011\u000e\u00db\u00c0\u00deh\u00cb\rRk v\u00c8\u0091\u00c8ic\u00dc7\u0080\u00d8\u00e7O\u00d0%y5j\u009dg\u001c,\u00c4\u0097\u00ad\u0095\u0088l\u0085\u009fT.!\u0018\u0094\u00c1N\u00e1`\u0089\u00fc\u00cd\u00d5\u0015Z\u0090\u00fdF\u0007:Rn\u009c\u0010\u00bbF_\f0@\u00ef\u00e1\u00e1\\\u00ad\u00f2\r\u000fT=\u00e4\u00c9}\u00e7N\u00881\u0095\u00beG\u007f\u00e7Y\u00c4\u00b9\u001a)\u00f8\u00c6*+\u00b0,\u00f9\u0002\u0090|a\u00b27D\u00f4H@\u00abn:(f\u00a1\u0082*\u00ef\u00baiv\u0004\f\u00cdbk\u009f\u00e5\u009e\b\u0017\u00a6.\u00dei\u00bc\u0084RK;\u00c9\u00b2\u0081\u0000\u0016\u0092\u00f4\u00e3d\u00e0\u008fgS";
                        var17_6 = "z&\u0000s\u00c5)\u0087\u0000\u008f;A\u0082\u009a\u0098\u0084\u00bd\u008a3Z\u00dbG\u001fKt\u007f\u001d\u0019YV\u00a5Pa\u0010\u008e/\u00b4@J\u00bc\u000f\tA\u00ba\u00ce>\u0086x\n\u00a3\u0010k\u00dc\u00d8\u00a1nO\u0011\u000e\u00db\u00c0\u00deh\u00cb\rRk v\u00c8\u0091\u00c8ic\u00dc7\u0080\u00d8\u00e7O\u00d0%y5j\u009dg\u001c,\u00c4\u0097\u00ad\u0095\u0088l\u0085\u009fT.!\u0018\u0094\u00c1N\u00e1`\u0089\u00fc\u00cd\u00d5\u0015Z\u0090\u00fdF\u0007:Rn\u009c\u0010\u00bbF_\f0@\u00ef\u00e1\u00e1\\\u00ad\u00f2\r\u000fT=\u00e4\u00c9}\u00e7N\u00881\u0095\u00beG\u007f\u00e7Y\u00c4\u00b9\u001a)\u00f8\u00c6*+\u00b0,\u00f9\u0002\u0090|a\u00b27D\u00f4H@\u00abn:(f\u00a1\u0082*\u00ef\u00baiv\u0004\f\u00cdbk\u009f\u00e5\u009e\b\u0017\u00a6.\u00dei\u00bc\u0084RK;\u00c9\u00b2\u0081\u0000\u0016\u0092\u00f4\u00e3d\u00e0\u008fgS".length();
                        var14_7 = 32;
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
                            var18_3[var16_4++] = ReflectionUtil21.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0012Da\u00e2\u009cE\u00aez\u00c1\u00bcu\u00a4\u008a\b,\u009eEa\u009di{\u00ef\u0016\u001e\u0018\u00baYZ\u00dc\u0000\u00f9^'}\u00da6\u001c\u00c3\u00df\b\u000e\b$M\u00a9v:\f\u00f8";
                            var17_6 = "\u0012Da\u00e2\u009cE\u00aez\u00c1\u00bcu\u00a4\u008a\b,\u009eEa\u009di{\u00ef\u0016\u001e\u0018\u00baYZ\u00dc\u0000\u00f9^'}\u00da6\u001c\u00c3\u00df\b\u000e\b$M\u00a9v:\f\u00f8".length();
                            var14_7 = 24;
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
                            var18_3[var16_4++] = ReflectionUtil21.a(var19_9).intern();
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
                ReflectionUtil21.b = var18_3;
                ReflectionUtil21.c = new String[9];
                ReflectionUtil21.g = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u00f1x\u00b6\u00de\u00d4\u00b7\u00e0 ^\u00a6\u00dc\u008cq\u00fe\u001b\u00e4";
                var5_15 = "\u00f1x\u00b6\u00de\u00d4\u00b7\u00e0 ^\u00a6\u00dc\u008cq\u00fe\u001b\u00e4".length();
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
                    var4_14 = "\u0085\u00c8W\u00d9_\u0018\u00efS!\u0092[Z\u00c6g\u00dd\u00ca";
                    var5_15 = "\u0085\u00c8W\u00d9_\u0018\u00efS!\u0092[Z\u00c6g\u00dd\u00ca".length();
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
        ReflectionUtil21.e = var6_12;
        ReflectionUtil21.f = new Integer[4];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5909;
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
                throw new RuntimeException("su/catlean/ReflectionUtil21", exception);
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
            ReflectionUtil21.c[n11] = ReflectionUtil21.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil21.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil21" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x779;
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
                throw new RuntimeException("su/catlean/ReflectionUtil21", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil21.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil21.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil21" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil21.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil21.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

