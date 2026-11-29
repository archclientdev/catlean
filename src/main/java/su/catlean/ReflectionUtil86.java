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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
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
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.ShaderManager;
import su.catlean.ReflectionUtil157;
import su.catlean.BlurService;
import su.catlean.ReflectionUtil169;
import su.catlean.ShaderPass02;

public final class ReflectionUtil86 {
    @NotNull
    private List m = new ArrayList();
    private static int[] k;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    public final void b(long a10, @NotNull Matrix3x2fStack stack, @NotNull Color c12, @NotNull Color c22, boolean depth) {
        boolean bl2;
        CallSite callSite;
        float f10;
        long l10;
        long l11;
        int n10;
        int n11;
        int n12;
        long l12;
        long l13;
        long l14;
        block9: {
            block10: {
                long l15 = a10 = a ^ a10;
                l14 = l15 ^ 0xBB424526117L;
                l13 = l15 ^ 0x1C26EBB655EFL;
                l12 = l15 ^ 0x4613F7937C50L;
                long l16 = l15 ^ 0x367B83E2A4B2L;
                n12 = (int)(l16 >>> 32);
                n11 = (int)(l16 << 32 >>> 48);
                n10 = (int)(l16 << 48 >>> 48);
                l11 = l15 ^ 0x4B94CFFBB914L;
                l10 = l15 ^ 0x606387F386C9L;
                Intrinsics.checkNotNullParameter(stack, (String)((Object)ReflectionUtil86.a("n", (int)11423, (long)(0x4703AC847F7310D4L ^ a10))));
                Intrinsics.checkNotNullParameter(c12, (String)((Object)ReflectionUtil86.a("n", (int)22563, (long)(0x3C3A1805FAC3646EL ^ a10))));
                CallSite callSite2 = ReflectionInterop.a("A", (long)-8745330337153641399L, (long)a10);
                Intrinsics.checkNotNullParameter(c22, (String)((Object)ReflectionUtil86.a("n", (int)18960, (long)(0x722F6F5D4D63F659L ^ a10))));
                f10 = 0.0f;
                callSite = callSite2;
                try {
                    bl2 = ((Collection)this.m).isEmpty();
                    if (callSite != null) break block9;
                    if (bl2) break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block9;
            }
            bl2 = false;
        }
        if (bl2) {
            RenderPipeline renderPipeline;
            Object object2;
            VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
            Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)ReflectionUtil86.a("n", (int)20755, (long)(0x160A0B9B7BBE6D59L ^ a10))));
            PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, this.m.size(), false, 4, l13, null);
            Iterable iterable = this.m;
            boolean bl3 = false;
            block6: for (Object object2 : iterable) {
                ReflectionUtil157 v72 = (ReflectionUtil157)object2;
                boolean bl4 = false;
                float f11 = RangesKt.coerceIn(v72.J() / 10000.0f, 0.0f, 1.0f);
                float f12 = RangesKt.coerceIn(v72.c() / 10000.0f, 0.0f, 1.0f);
                float f13 = RangesKt.coerceIn(v72.j(), 0.0f, 1.0f);
                ib2.c(v72.v(), l11, v72.u() - 1.0f, v72.z() + v72.c() + WatermarkWidget.0f, f10).k(n12, f11, f12, (short)n11, (char)n10).N(new Color(0.0f, 0.0f, f13, f13), l14).c(v72.v(), l11, v72.u() - 1.0f, v72.z() - 1.0f, f10).k(n12, f11, f12, (short)n11, (char)n10).N(new Color(0.0f, 0.0f, f13, f13), l14).c(v72.v(), l11, v72.u() + v72.J() + WatermarkWidget.0f, v72.z() - 1.0f, f10).k(n12, f11, f12, (short)n11, (char)n10).N(new Color(0.0f, 0.0f, f13, f13), l14).c(v72.v(), l11, v72.u() + v72.J() + WatermarkWidget.0f, v72.z() + v72.c() + WatermarkWidget.0f, f10).k(n12, f11, f12, (short)n11, (char)n10).N(new Color(0.0f, 0.0f, f13, f13), l14);
                f10 += 0.1f;
                try {
                    while (a10 > 0L && callSite == null) {
                        if (callSite == null) continue block6;
                        if (a10 <= 0L) continue;
                        break block6;
                    }
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                renderPipeline = depth ? ShaderManager.S.m() : ShaderManager.S.R();
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            iterable = renderPipeline;
            Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)stack);
            GpuBufferSlice gpuBufferSlice = ReflectionUtil169.e.b().write((DynamicUniformStorage.Uploadable)new ShaderPass02(3.0f, 3.0f, 3.0f, 3.0f, l12, 0.75f, c12, c22, 0.0f));
            object2 = MapsKt.mapOf(TuplesKt.AutoArmor(ReflectionUtil86.a("n", (int)20721, (long)(0x507D64FA5B1CECB9L ^ a10)), BlurService.Y.S()));
            PolygonRenderPass.j(ib2, (RenderPipeline)iterable, null, l10, gpuBufferSlice, null, matrix3x2f, object2, (int)ReflectionUtil86.b("l", (int)3739, (long)(0x7EB5B1987CF02272L ^ a10)), null);
            this.m.clear();
        }
    }

    public final void A(@NotNull Matrix3x2fStack m10, float x10, float y10, float w2, float h10, float a10) {
        Intrinsics.checkNotNullParameter(m10, "m");
        Matrix3x2f matrix3x2f = new Matrix3x2f((Matrix3x2fc)m10);
        this.m.add(new ReflectionUtil157(matrix3x2f, x10, y10, w2, h10, a10));
    }

    public static void W(ReflectionUtil86 iz2, Matrix3x2fStack matrix3x2fStack, long l10, float f10, float f11, float f12, float f13, float f14, int n10, Object object) {
        if ((n10 & ReflectionUtil86.b("l", (int)30653, (long)(0x49792902A8939E0EL ^ (l10 = a ^ l10)))) != 0) {
            f14 = 1.0f;
        }
        iz2.A(matrix3x2fStack, f10, f11, f12, f13, f14);
    }

    public static void T(int[] nArray) {
        k = nArray;
    }

    public static int[] G() {
        return k;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ReflectionUtil86.a = KeyCombiner.a(8535522824327699388L, 8329113666352932335L, MethodHandles.lookup().lookupClass()).a(120257994227479L);
                        var20 = ReflectionUtil86.a ^ 32242853493381L;
                        ReflectionUtil86.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)4380487031300080820L, (long)var20);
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
                        var15_5 = "_y\u0007c\u00e7\u00a2\u00d0\u00aac\u00e2\u00e1\u00aa\u00d1\u00e6\u00b2b\u0018D\u00ff\u0094y>\u00dc\u0099\u00b7!\u001dK\u0081\u008f\u0098,\u00ec\u00a1\u008c>y\u0094\u000f\u00a1\u0010\u0010h\"Z\u001d\u00ech\b\u009a\u0002\"'\u0004v\u00b7\u008e9";
                        var17_6 = "_y\u0007c\u00e7\u00a2\u00d0\u00aac\u00e2\u00e1\u00aa\u00d1\u00e6\u00b2b\u0018D\u00ff\u0094y>\u00dc\u0099\u00b7!\u001dK\u0081\u008f\u0098,\u00ec\u00a1\u008c>y\u0094\u000f\u00a1\u0010\u0010h\"Z\u001d\u00ech\b\u009a\u0002\"'\u0004v\u00b7\u008e9".length();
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
                            var18_3[var16_4++] = ReflectionUtil86.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "0\u00105iI\"S\u0004\u0004Y\u00a9X\u00e4\u00d8\u00e8\u000f\u00d5C\u0006[\u00e0\u00aeo^Oh5\u00ca\u00f3\u00d1\u008d\u00e8\u009fH'@\u008a\u00e6\u0092\u0015\u00e4\u00ea\u00ac\u0012\u008fP$C\u0010u\u0081\u0091\u00ack\u00cd\u00b7\u00b7\u0099\u00e8\u00d5\u00866\u00fc\u00911";
                            var17_6 = "0\u00105iI\"S\u0004\u0004Y\u00a9X\u00e4\u00d8\u00e8\u000f\u00d5C\u0006[\u00e0\u00aeo^Oh5\u00ca\u00f3\u00d1\u008d\u00e8\u009fH'@\u008a\u00e6\u0092\u0015\u00e4\u00ea\u00ac\u0012\u008fP$C\u0010u\u0081\u0091\u00ack\u00cd\u00b7\u00b7\u0099\u00e8\u00d5\u00866\u00fc\u00911".length();
                            var14_7 = 48;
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
                            var18_3[var16_4++] = ReflectionUtil86.a(var19_9).intern();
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
                ReflectionUtil86.b = var18_3;
                ReflectionUtil86.c = new String[5];
                ReflectionUtil86.g = new HashMap<K, V>(13);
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
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\u00bd\u00df\u00f7\u0011cW\u00cc\u0085\u007f\u001a\u00aaH\u00e06|\u00a8";
                var5_15 = "\u00bd\u00df\u00f7\u0011cW\u00cc\u0085\u007f\u001a\u00aaH\u00e06|\u00a8".length();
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
        ReflectionUtil86.e = var6_12;
        ReflectionUtil86.f = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3BAF;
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
                throw new RuntimeException("su/catlean/ReflectionUtil86", exception);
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
            ReflectionUtil86.c[n11] = ReflectionUtil86.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil86.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil86" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2B0E;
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
                throw new RuntimeException("su/catlean/ReflectionUtil86", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ReflectionUtil86.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ReflectionUtil86.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ReflectionUtil86" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil86.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ReflectionUtil86.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

