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
import kotlin.ranges.RangesKt;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexFormats;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import su.catlean.RenderUtil;
import su.catlean.MovementEngine;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ShaderManager;
import su.catlean.ColorPalette;

public final class CrosshairWidget
extends WidgetBase {
    @NotNull
    public static final CrosshairWidget U;
    private static float F;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] m;
    private static final Map n;

    private CrosshairWidget(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2FE58B5FFBF4L;
        long cfr_ignored_0 = 0x7075651E9C3C5139L ^ l10;
        super("crosshair", l11);
    }

    public final float p() {
        return F;
    }

    public final void t(float f10) {
        F = f10;
    }

    @Override
    public void k(@NotNull DrawContext context, long a10) {
        long l10 = a10;
        long l11 = l10 ^ 0x3A40066319D8L;
        long l12 = l10 ^ 0x780A983235BFL;
        long l13 = l10 ^ 0x61E27FFF956FL;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        long l14 = l10 ^ 0x37B571C09E4L;
        long l15 = l10 ^ 0x44FF477E699L;
        long l16 = l10 ^ 0xC1C5BA50A2CL;
        CallSite callSite = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a10);
        Intrinsics.checkNotNullParameter(context, (String)((Object)CrosshairWidget.b("k", (int)30512, (long)(0xEC59B791FFE23C6L ^ a10))));
        CallSite callSite2 = callSite;
        Color color = ColorPalette.I.Z(l14, 0);
        float f10 = (float)Mc.H((short)n10, (short)n11, n12).getWindow().getScaledWidth() / WatermarkWidget.0f;
        float f11 = (float)Mc.H((short)n10, (short)n11, n12).getWindow().getScaledHeight() / WatermarkWidget.0f;
        ClientPlayerEntity clientPlayerEntity = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player;
        Intrinsics.checkNotNull(clientPlayerEntity);
        float f12 = 3.0f - clientPlayerEntity.getAttackCooldownProgress(0.5f) * 3.0f + RangesKt.coerceIn(MovementEngine.v.h() * 10.0f, 0.0f, 3.0f);
        float f13 = RenderUtil.E.i(F, f12, RenderUtil.E.h(l16)) + 7.0f;
        F = f12;
        VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)CrosshairWidget.b("k", (int)26237, (long)(0x171784CF02F0B288L ^ a10))));
        PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, (int)CrosshairWidget.d("n", (int)539, (long)(0x4DD0E268AA9FD4CAL ^ a10)), false, 4, l12, null);
        Color[] colorArray = new Color[1];
        Intrinsics.checkNotNullExpressionValue(Color.BLACK, (String)((Object)CrosshairWidget.b("k", (int)4586, (long)(0x73CB4A53D7CBC51EL ^ a10))));
        RenderUtil.E.O(l11, ib2, f10 - 1.0f, f11 - 6.0f + f13, WatermarkWidget.0f, 4.0f, colorArray);
        colorArray = new Color[]{color};
        RenderUtil.E.O(l11, ib2, f10 - 0.5f, f11 - 5.5f + f13, 1.0f, 3.0f, colorArray);
        colorArray = new Color[1];
        Intrinsics.checkNotNullExpressionValue(Color.BLACK, (String)((Object)CrosshairWidget.b("k", (int)28070, (long)(0x23AD11A7F7813951L ^ a10))));
        RenderUtil.E.O(l11, ib2, f10 - 1.0f, f11 + WatermarkWidget.0f - f13, WatermarkWidget.0f, 4.0f, colorArray);
        colorArray = new Color[]{color};
        RenderUtil.E.O(l11, ib2, f10 - 0.5f, f11 + WatermarkWidget.5f - f13, 1.0f, 3.0f, colorArray);
        colorArray = new Color[1];
        Intrinsics.checkNotNullExpressionValue(Color.BLACK, (String)((Object)CrosshairWidget.b("k", (int)28070, (long)(0x23AD11A7F7813951L ^ a10))));
        RenderUtil.E.O(l11, ib2, f10 - 6.0f + f13, f11 - 1.0f, 4.0f, WatermarkWidget.0f, colorArray);
        colorArray = new Color[]{color};
        RenderUtil.E.O(l11, ib2, f10 - 5.5f + f13, f11 - 0.5f, 3.0f, 1.0f, colorArray);
        colorArray = new Color[1];
        Intrinsics.checkNotNullExpressionValue(Color.BLACK, (String)((Object)CrosshairWidget.b("k", (int)28070, (long)(0x23AD11A7F7813951L ^ a10))));
        RenderUtil.E.O(l11, ib2, f10 + WatermarkWidget.0f - f13, f11 - 1.0f, 4.0f, WatermarkWidget.0f, colorArray);
        colorArray = new Color[1];
        try {
            colorArray[0] = color;
            RenderUtil.E.O(l11, ib2, f10 + WatermarkWidget.5f - f13, f11 - 0.5f, 3.0f, 1.0f, colorArray);
            PolygonRenderPass.j(ib2, ShaderManager.S.b(), null, l15, null, null, new Matrix3x2f((Matrix3x2fc)context.getMatrices()), null, (int)CrosshairWidget.d("n", (int)13624, (long)(0x137F9C50A9D4E3E8L ^ a10)), null);
            if (callSite2 != null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-1829945951420996319L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        CrosshairWidget.c = KeyCombiner.a(-4736516556110266619L, 1776226148596489107L, MethodHandles.lookup().lookupClass()).a(138710873663124L);
                        var20 = CrosshairWidget.c ^ 44527041594425L;
                        var22Fixall = var20 ^ 4833406895073L;
                        CrosshairWidget.i = new HashMap<K, V>(13);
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
                        var18_4 = new String[5];
                        var16_5 = 0;
                        var15_6 = "9\u00b7\u009f\u00d6J\u000eO\u00bda\u00b0\u0093k\u00e3~\u00a76s\u00af\u00e2w\u00981\u00b3\u000b\u0010B\u00f4\u0098\u0016\u00b8\\\u009f\u00f22uX\u00e8\u00d8\u00d6.\u001e\u0010Z\u001d\u0005\u0013\u00ed\"\u0087be.\u00ee\u00e7\u00d8]\u00e3\u00d3";
                        var17_7 = "9\u00b7\u009f\u00d6J\u000eO\u00bda\u00b0\u0093k\u00e3~\u00a76s\u00af\u00e2w\u00981\u00b3\u000b\u0010B\u00f4\u0098\u0016\u00b8\\\u009f\u00f22uX\u00e8\u00d8\u00d6.\u001e\u0010Z\u001d\u0005\u0013\u00ed\"\u0087be.\u00ee\u00e7\u00d8]\u00e3\u00d3".length();
                        var14_8 = 24;
                        var13_9 = -1;
lbl22:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_9;
                            ReflectionUtil156 = var15_6.substring(Internal36, Internal36 + var14_8);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = CrosshairWidget.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "\u00c2X\u00d2\u00deq\u00eal\r\u00e6\u008e\u00a9\u00eb\u00ec\u00ba\u00a4\u00a0 \u00c0\u00fa\u00e6\u0004\u00a97\u00a2z*AqM\u00e27\u0090\u00f0:\u0090\u00c4\u00a8\u00ce\u00d3\u00aa\u001e\u00e2m\u00c4\u00e1R\u009b\u00aa\u0013";
                            var17_7 = "\u00c2X\u00d2\u00deq\u00eal\r\u00e6\u008e\u00a9\u00eb\u00ec\u00ba\u00a4\u00a0 \u00c0\u00fa\u00e6\u0004\u00a97\u00a2z*AqM\u00e27\u0090\u00f0:\u0090\u00c4\u00a8\u00ce\u00d3\u00aa\u001e\u00e2m\u00c4\u00e1R\u009b\u00aa\u0013".length();
                            var14_8 = 16;
                            var13_9 = -1;
lbl36:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_9;
                                ReflectionUtil156 = var15_6.substring(EnumHolder137, EnumHolder137 + var14_8);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = CrosshairWidget.b(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl53:
                        // 1 sources

                        ** continue;
                    }
                }
                CrosshairWidget.d = var18_4;
                CrosshairWidget.e = new String[5];
                CrosshairWidget.n = new HashMap<K, V>(13);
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
                var6_13 = new long[WatermarkWidget];
                var3_14 = 0;
                var4_15 = "\u00cb\u00ff\u00f2g\u00fc\u009e\u00929{\u00a25\u00a9\u00b6]k\u008d";
                var5_16 = "\u00cb\u00ff\u00f2g\u00fc\u009e\u00929{\u00a25\u00a9\u00b6]k\u008d".length();
                var2_17 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    var6_13[v10] = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[WatermarkWidget] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
                    if (var2_17 < var5_16) ** continue;
                    break block16;
                    break;
                }
            }
            var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
            v10 = var3_14++;
            var8_19 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[WatermarkWidget] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            ** while (true)
        }
        CrosshairWidget.j = var6_13;
        CrosshairWidget.m = new Integer[WatermarkWidget];
        CrosshairWidget.U = new CrosshairWidget(var22Fixall);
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3343;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/CrosshairWidget", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            CrosshairWidget.e[n11] = CrosshairWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = CrosshairWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/CrosshairWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3167;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])n.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/CrosshairWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            CrosshairWidget.m[n11] = n12;
        }
        return m[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = CrosshairWidget.d(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/CrosshairWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CrosshairWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CrosshairWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

