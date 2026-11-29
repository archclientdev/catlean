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
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.WindowFramebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.WidgetBase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ShaderManager;
import su.catlean.ColorPalette;

public final class InventoryWidget
extends WidgetBase {
    @NotNull
    public static final InventoryWidget E;
    @Nullable
    private static WindowFramebuffer B;
    private static boolean F;
    private static long T;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] m;
    private static final Map n;
    private static final long p;

    private InventoryWidget(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3362762C6443L;
        long cfr_ignored_0 = 0x64251451209EBE9DL ^ l10;
        super("inventory-widget", l11);
    }

    @Nullable
    public final WindowFramebuffer G() {
        return B;
    }

    public final void u(@Nullable WindowFramebuffer windowFramebuffer) {
        B = windowFramebuffer;
    }

    public final boolean k() {
        return F;
    }

    public final void e(boolean bl2) {
        F = bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps AutoArmor return sites
     */
    @Override
    public void k(@NotNull DrawContext context, long a) {
        block24: {
            block23: {
                block21: {
                    block22: {
                        EnumHolder135 = a;
                        Proxy = EnumHolder135 ^ 84653731035517L;
                        var4_3 = (int)(Proxy >>> 32);
                        var5_4 = (int)(Proxy << 32 >>> 40);
                        var6_5 = (int)(Proxy << 56 >>> 56);
                        var7_6 = EnumHolder135 ^ 40368169918069L;
                        var9_7 = EnumHolder135 ^ 47036540829465L;
                        var11_8 = EnumHolder135 ^ 47883610351434L;
                        ShaderManager = EnumHolder135 ^ 107625437959535L;
                        var13_9 = (int)(ShaderManager >>> 48);
                        var14_10 = (int)(ShaderManager << 16 >>> 48);
                        var15_11 = (int)(ShaderManager << 32 >>> 32);
                        Internal36 = EnumHolder135 ^ 10878696151919L;
                        var16_12 = Internal36 >>> 16;
                        var18_13 = (int)(Internal36 << 48 >>> 48);
                        var19_14 = EnumHolder135 ^ 9824769933594L;
                        ReflectionUtil156 = EnumHolder135 ^ 135224883588896L;
                        var21_15 = (int)(ReflectionUtil156 >>> 48);
                        var22_16 = (int)(ReflectionUtil156 << 16 >>> 32);
                        var23_17 = (int)(ReflectionUtil156 << 48 >>> 48);
                        var24_18 = EnumHolder135 ^ 127977302440550L;
                        EnumHolder136 = ReflectionInterop.a("A", (long)-1776618330756458784L, (long)a);
                        Intrinsics.checkNotNullParameter(context, (String)InventoryWidget.b("y", (int)10887, (long)(2782288934006780426L ^ a)));
                        var26_19 = EnumHolder136;
                        try {
                            try {
                                EnumHolder137 = InventoryWidget.B;
                                if (var26_19 != null) break block21;
                                if (EnumHolder137 != null) break block22;
                            }
                            catch (NumberFormatException ReflectionUtil157) {
                                throw new NumberFormatException();
                            }
                            InventoryWidget.B = new WindowFramebuffer(Mc.H((short)((short)var13_9), (short)((short)var14_10), (int)var15_11).getFramebuffer().textureWidth, Mc.H((short)((short)var13_9), (short)((short)var14_10), (int)var15_11).getFramebuffer().textureHeight);
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder137 = Mc.H((short)var13_9, (short)var14_10, var15_11).getFramebuffer();
                }
                try {
                    try {
                        ItemUtil10 = EnumHolder137.textureWidth;
                        v10 = InventoryWidget.B;
                        Intrinsics.checkNotNull(v10);
                        v11 = v10.textureWidth;
                        if (a < 0L || var26_19 != null) break block23;
                        if (ItemUtil10 == v11) {
                        }
                        ** GOTO lbl75
                    }
                    catch (NumberFormatException v12) {
                        throw new NumberFormatException();
                    }
                    ItemUtil10 = Mc.H((short)((short)var13_9), (short)((short)var14_10), (int)var15_11).getFramebuffer().textureHeight;
                    v13 = InventoryWidget.B;
                    Intrinsics.checkNotNull(v13);
                    v11 = v13.textureHeight;
                }
                catch (NumberFormatException v14) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (ItemUtil10 == v11) break block24;
lbl75:
                // WatermarkWidget sources

                v15 = InventoryWidget.B;
                Intrinsics.checkNotNull(v15);
                v15.resize(Mc.H((short)((short)var13_9), (short)((short)var14_10), (int)var15_11).getFramebuffer().textureWidth, Mc.H((short)((short)var13_9), (short)((short)var14_10), (int)var15_11).getFramebuffer().textureHeight);
            }
            catch (NumberFormatException v16) {
                throw new NumberFormatException();
            }
        }
        var27_20 = InventoryWidget.b("y", (int)15479, (long)(5620801856288711935L ^ a));
        var28_21 = this.Q(var9_7);
        v17 = this;
        v18 = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v18, (String)InventoryWidget.b("y", (int)14316, (long)(3395187615803764587L ^ a)));
        WidgetBase.x(v17, v18, var28_21, var19_14, this.b(var7_6), 145.0f, 13.0f, 0.0f, false, (int)InventoryWidget.d("c", (int)20387, (long)(6124112860513926069L ^ a)), null);
        v19 = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v19, (String)InventoryWidget.b("y", (int)14316, (long)(3395187615803764587L ^ a)));
        var29_22 = new Color[]{new Color((int)InventoryWidget.d("c", (int)8262, (long)(8641242552873981013L ^ a)), true)};
        RenderUtil.E.r(v19, (short)var21_15, var28_21 + (float)InventoryWidget.d("c", (int)547, (long)(5665062541163050548L ^ a)), this.b(var7_6) + 3.0f, var22_16, 0.5f, var23_17, 7.5f, var29_22);
        v20 = this;
        v21 = this.t();
        v22 = context.getMatrices();
        Intrinsics.checkNotNullExpressionValue(v22, (String)InventoryWidget.b("y", (int)14316, (long)(3395187615803764587L ^ a)));
        WidgetBase.d(v20, v21, v22, var28_21 + WatermarkWidget.0f, this.b(var7_6), 10.0f, 10.0f, 0.0f, (int)InventoryWidget.d("c", (int)30166, (long)(8428392645967593923L ^ a)), var16_12, null, (short)var18_13);
        this.Y(context, (String)var27_20, var4_3, var5_4, var28_21 + 18.0f, this.b(var7_6) + 1.0f, ColorPalette.I.M(), (byte)var6_5);
        var29_23 /* !! */  = false;
        var29_23 /* !! */  = InventoryWidget.d("c", (int)29508, (long)(5011995310937098074L ^ a));
        var30_24 = 3;
        var31_25 = 0;
        block14: while (true) {
            v23 = var31_25;
            v24 /* !! */  = var30_24;
            block15: while (v23 < v24 /* !! */ ) {
                var32_26 = var31_25;
                var33_27 = false;
                var34_28 = InventoryWidget.E.b(var7_6) + (float)(var32_26 * InventoryWidget.d("c", (int)7722, (long)(960131329318726203L ^ a))) + (float)InventoryWidget.d("c", (int)547, (long)(5665062541163050548L ^ a));
                v25 = InventoryWidget.E;
                v26 = context.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v26, (String)InventoryWidget.b("y", (int)14316, (long)(3395187615803764587L ^ a)));
                WidgetBase.x(v25, v26, var28_21, var19_14, var34_28, 145.0f, 16.0f, 0.0f, false, (int)InventoryWidget.d("c", (int)20387, (long)(6124112860513926069L ^ a)), null);
                var35_29 /* !! */  = InventoryWidget.d("c", (int)29508, (long)(5011995310937098074L ^ a));
                v27 = var26_19;
                do {
                    if (v27 != null) return;
                    block17: for (var36_30 = 0; var36_30 < var35_29 /* !! */ ; ++var36_30) {
                        var37_31 = var36_30;
                        var38_32 = false;
                        v23 = var37_31;
                        v24 /* !! */  = (int)InventoryWidget.d("c", (int)4039, (long)(7126431878970751966L ^ a));
                        v28 = var26_19;
                        while (v28 == null) {
                            block25: {
                                block26: {
                                    try {
                                        try {
                                            v28 = var26_19;
                                            if (a <= 0L) continue;
                                            if (v28 != null) break block25;
                                            if (v23 >= v24 /* !! */ ) break block26;
                                        }
                                        catch (NumberFormatException v29) {
                                            throw new NumberFormatException();
                                        }
                                        v30 = InventoryWidget.E;
                                        v31 = context.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(v31, (String)InventoryWidget.b("y", (int)14316, (long)(3395187615803764587L ^ a)));
                                        WidgetBase.l(v30, v31, var28_21 + (float)InventoryWidget.d("c", (int)18445, (long)(1481362419000867857L ^ a)) + (float)(var37_31 * InventoryWidget.d("c", (int)18445, (long)(1481362419000867857L ^ a))), var34_28 + 4.0f, var24_18, 0.0f, (int)InventoryWidget.d("c", (int)3277, (long)(9018519211466078421L ^ a)), null);
                                    }
                                    catch (NumberFormatException v32) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v33 /* !! */  = var29_23 /* !! */ ;
                                v34 = true;
                            }
                            var29_23 /* !! */  = v33 /* !! */  + v34;
                            if (var26_19 == null) continue block17;
                            break block17;
                        }
                        continue block15;
                    }
                    ++var31_25;
                    v27 = var26_19;
                } while (a <= 0L);
                if (v27 == null) continue block14;
            }
            break;
        }
        this.t(context, var28_21, var11_8);
        this.Z(145.0f, 70.0f);
        if (a < 0L) return;
    }

    @Override
    public void O(@NotNull DrawContext context, long a10) {
        long l10 = a10;
        long l11 = l10 ^ 0x5DC86B947084L;
        long l12 = l10 ^ 0x726C08A61CCEL;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l10 ^ 0x39DC95D62D47L;
        Intrinsics.checkNotNullParameter(context, (String)((Object)InventoryWidget.b("y", (int)24608, (long)(0x3664F281B668F73EL ^ a10))));
        this.P(l13);
        this.s(n10, context, this.Q(l11), (short)n11, (char)n12);
    }

    /*
     * Exception decompiling
     */
    private final void t(DrawContext var1Fixall, float var2_2, long var3_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [10[DOLOOP]], but top level block is 13[SIMPLE_IF_TAKEN]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private final void P(long l10) {
        long l11 = l10 = c ^ l10;
        long l12 = l11 ^ 0x5E745D68C0F9L;
        long l13 = l11 ^ 0x49E6928CF401L;
        long l14 = l11 ^ 0x500E754154D1L;
        int n10 = (int)(l14 >>> 48);
        int n11 = (int)(l14 << 16 >>> 48);
        int n12 = (int)(l14 << 32 >>> 32);
        long l15 = l11 ^ 0x5CC08F8FCF04L;
        long l16 = l11 ^ 0x63BBFAD8055CL;
        int n13 = (int)(l16 >>> 32);
        int n14 = (int)(l16 << 32 >>> 48);
        int n15 = (int)(l16 << 48 >>> 48);
        long l17 = l11 ^ 0x35A3FEC92727L;
        float f10 = Mc.H((short)n10, (short)n11, n12).getWindow().getScaledWidth();
        float f11 = Mc.H((short)n10, (short)n11, n12).getWindow().getScaledHeight();
        VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)InventoryWidget.b("y", (int)13113, (long)(0x312122D15272A0BL ^ l10))));
        PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, 0, false, (int)InventoryWidget.d("c", (int)19782, (long)(0x19847B72440AB8E3L ^ l10)), l13, null);
        PolygonRenderPass ib3 = PolygonRenderPass.P(ib2, 0.0f, f11, 0.0f, l15, 4, null).k(n13, 0.0f, 0.0f, (short)n14, (char)n15);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, (String)((Object)InventoryWidget.b("y", (int)32581, (long)(0x53D18FACDEA7E670L ^ l10))));
        ib3.N(color, l12);
        PolygonRenderPass ib4 = PolygonRenderPass.P(ib2, f10, f11, 0.0f, l15, 4, null).k(n13, 1.0f, 0.0f, (short)n14, (char)n15);
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)InventoryWidget.b("y", (int)26572, (long)(0x5B5BE66C8C7BFEFCL ^ l10))));
        ib4.N(color2, l12);
        PolygonRenderPass ib5 = PolygonRenderPass.P(ib2, f10, 0.0f, 0.0f, l15, 4, null).k(n13, 1.0f, 1.0f, (short)n14, (char)n15);
        Color color3 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color3, (String)((Object)InventoryWidget.b("y", (int)26572, (long)(0x5B5BE66C8C7BFEFCL ^ l10))));
        ib5.N(color3, l12);
        PolygonRenderPass ib6 = PolygonRenderPass.P(ib2, 0.0f, 0.0f, 0.0f, l15, 4, null).k(n13, 0.0f, 1.0f, (short)n14, (char)n15);
        Color color4 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color4, (String)((Object)InventoryWidget.b("y", (int)26572, (long)(0x5B5BE66C8C7BFEFCL ^ l10))));
        ib6.N(color4, l12);
        RenderPipeline renderPipeline = ShaderManager.S.W();
        Framebuffer framebuffer = Mc.H((short)n10, (short)n11, n12).getFramebuffer();
        Intrinsics.checkNotNullExpressionValue(framebuffer, (String)((Object)InventoryWidget.b("y", (int)29647, (long)(0x34077A4D9B7C6AF8L ^ l10))));
        CallSite callSite = InventoryWidget.b("y", (int)11093, (long)(0x18E057F7676C3269L ^ l10));
        WindowFramebuffer windowFramebuffer = B;
        Intrinsics.checkNotNull(windowFramebuffer);
        GpuTextureView gpuTextureView = windowFramebuffer.getColorAttachmentView();
        Intrinsics.checkNotNull(gpuTextureView);
        PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l17, null, null, null, MapsKt.mapOf(TuplesKt.AutoArmor(callSite, gpuTextureView)), (int)InventoryWidget.d("c", (int)28946, (long)(0x61E0F41779D004B6L ^ l10)), null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps AutoArmor return sites
     */
    private final void s(int n10, DrawContext drawContext, float f10, short s10, char c10) {
        long l10;
        long l11 = l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ c;
        long l12 = l11 ^ 0x5EEA65A36E42L;
        long l13 = l11 ^ 0x392C62CC158BL;
        long l14 = l11 ^ 0x1BB4D746A5D9L;
        long l15 = l11 ^ 0x73E0FE709667L;
        long l16 = l11 ^ 0x4D85DB02F055L;
        int n11 = false;
        n11 = InventoryWidget.d("c", (int)8096, (long)(0x2B06A56190D1DB8AL ^ l10));
        int n12 = 3;
        int n13 = 0;
        CallSite callSite = ReflectionInterop.a("A", (long)1688662213446772439L, (long)l10);
        block4: while (true) {
            int n14 = n13;
            int n15 = n12;
            block5: while (n14 < n15) {
                int n16 = n13;
                boolean bl2 = false;
                float f11 = E.b(l12) + (float)(n16 * InventoryWidget.d("c", (int)6543, (long)(0x79861A0B9B2E5DA8L ^ l10))) + (float)InventoryWidget.d("c", (int)7678, (long)(0x3853A1F4FED5D9DBL ^ l10));
                Object object = InventoryWidget.d("c", (int)29508, (long)(0x458E5572AB9AB76DL ^ l10));
                CallSite callSite2 = callSite;
                do {
                    if (callSite2 != null) return;
                    block7: for (int i10 = 0; i10 < object; ++i10) {
                        ItemStack itemStack;
                        int n17 = i10;
                        boolean bl3 = false;
                        Intrinsics.checkNotNullExpressionValue(Mc.f(l13).getInventory().getStack(n11), (String)((Object)InventoryWidget.b("y", (int)15473, (long)(0x2B8834A3794994C2L ^ l10))));
                        n14 = itemStack.getCount();
                        n15 = 1;
                        CallSite callSite3 = callSite;
                        while (callSite3 == null) {
                            boolean bl4;
                            int n18;
                            block9: {
                                block10: {
                                    try {
                                        try {
                                            callSite3 = callSite;
                                            if (s10 > 0) continue;
                                            if (callSite3 != null) break block9;
                                            if (n14 <= n15) break block10;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        LambdaFn10 fc2 = ReflectionUtil61.V(l15);
                                        Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)InventoryWidget.b("y", (int)17263, (long)(0x7D5AC633BE436BD7L ^ l10))));
                                        LambdaFn10.X(fc2, matrix3x2fStack, String.valueOf(itemStack.getCount()), f10 + WatermarkWidget.0f + (float)(n17 * InventoryWidget.d("c", (int)7515, (long)(0x3B2A7AE5358ED973L ^ l10))) + 4.0f, f11 + 1.5f + 4.0f, ColorPalette.I.M(), false, 0, (int)InventoryWidget.d("c", (int)4875, (long)(0x2EF7498C82705728L ^ l10)), l14, null);
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                n18 = n11;
                                bl4 = true;
                            }
                            n11 = n18 + bl4;
                            if (callSite == null) continue block7;
                            break block7;
                        }
                        continue block5;
                    }
                    ++n13;
                    callSite2 = callSite;
                } while (s10 >= 0);
                if (callSite2 == null) continue block4;
            }
            break;
        }
        ReflectionUtil61.V(l15).d(l16);
        if (c10 < '\u0000') return;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            InventoryWidget.c = KeyCombiner.a(8233859222698784817L, 1981516600820636351L, MethodHandles.lookup().lookupClass()).a(17901330263702L);
                            var25 = InventoryWidget.c ^ 107822277959574L;
                            var27Fixall = var25 ^ 90768599353337L;
                            InventoryWidget.i = new HashMap<K, V>(13);
                            var16_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var25 >>> 56);
                            for (var17_3 = 1; var17_3 < 8; ++var17_3) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var17_3] = (byte)(var25 << var17_3 * 8 >>> 56);
                            }
                            var16_2.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var23_4 = new String[14];
                            var21_5 = 0;
                            var20_6 = "V\u00ce3.m\u00ed\u0087\u00c5\u0084\u00f9\u00b9\u0099\u0088\u008e5e\u00f5b|\u00df\u0087'\u0015\u00fa\u00c3\u001f\u00c9h#~\u00a1\u00d1\u0010\u00b99{\u009a\u0086 \u0094\n\u0087\u001f\u00a5\u00dc&r\u0003\u0015\u0010\u009c\u0015\u00bb\u00ac)\u00d5\u009d*uIp\bd\u00f8\u00b8\u00e4(\u00c9\u0012e\u00b0\u0094!\\\u00a9_\u00d5\u00c8\u00e5\u0088Z\u00eao\u00851\u00d8\u008e\u00846\u001fTX\u00ac\u00f6\u0087\u00c1\u00e4\u008f\u00b7\u00978\u00a7\u00b7\u001f\u00e8\u00fa/\u0010\u00cf\u00eag.\u00ba\u00b1B\u00f58\u0090\u00b2\u00c38[\u00ed4(u\u00f2\u00c9\u00ad\u008f\u0016R\u00f3\u00b6\u0086s\u00ce~\u00d5wb2\u0092\u00ce*\u00ff\u008ed\u00e6GU1~WatermarkWidget\u0083J\tWd,v\u009c\u0005z\u000f8\u008b]\u00d3\u00b97\u0081\u0099\u0001\u0005\u0083\u0007\u00b9\u00d2\u00bdm\u00e96\u00e6#\u0017\u0012\u00f4$\u00dd=\u0085\u00df\u0080\u00d2\u00d0)\u0007\r\u00a4\u00c6A\u001f&:\u00b0\u0081\u00abMy\u00f1\u0014\u00a6\u0084XO\u0084\u00dcE\u0004\u00d1\u0014\u0018e0\u001a\u001d\u0096!\"d\u00fd\u00ab5K]\u00d2\u00fb\u00ed\u008ev\u00bb\u00de)\u00f7A1 \u00be\u00f5\u00d3\u00bce\u0098\u00df\u00d5\u00f6\u00aan\u001c\u00bd\u00a2S\u00f9\u00db\u00e7\u00b12\u0011(T\u00df\u00d0\u0092\u00a5\u00ecL\u000fNc\u0080\u00c6\u00abjU!\u00eb/\u009c\u0001\u00f5:\u0081\u00ea\u00e3B\u0086\n\u00fcG\u00f2\u00de-d\u00c8\f\u0012\u007f\u001d5\u00a7hc\u00caA\u00aa\u008dF\u00ae\r\n\u00ce\u00c9\u00c1\u00039\u00d3\u0088;\u0011hIz\u001c\u00d9[b~D\u00bc\u0097+;\u00f6H41aE\u00fb\"\u00f1\u00c5\u00a2\u00a6\u00fa\u00af\u00c3L\u0013\u00b7_8E\u009c\u00b6\u0010\u00c0\u00a1\u00f0\u0014\"\u00e4F\u00f1[/\u00121\u0098\f\u0088i\u00e5f\u00d1?(\u0002y\u0084\"\u00bc\u00b0\\\u001aM?\u00a8\u0087\u00f7\u009c:\u00b0/|>\u00f3\u00bf \u009c4$_B:\u0099\u0082\u00de\u00f3tW,\u0010i\u001e\u00de\u00f3\u0011\u0080\u00c6K\u00fa\b\u00d2\u008b\u0097\u00e7w\u00c1\u00a1\u009c \u00ce\u00fcx\u00d9,iW\u00d2\u00cf\u00ff\u0089\u009ak\u00dd\u0010\u0083\u00ce\u009c\u00b7x\u00ce\"\u0016\u00d3\u0082\u00e2\r\u0097'\u00e8\bP";
                            var22_7 = "V\u00ce3.m\u00ed\u0087\u00c5\u0084\u00f9\u00b9\u0099\u0088\u008e5e\u00f5b|\u00df\u0087'\u0015\u00fa\u00c3\u001f\u00c9h#~\u00a1\u00d1\u0010\u00b99{\u009a\u0086 \u0094\n\u0087\u001f\u00a5\u00dc&r\u0003\u0015\u0010\u009c\u0015\u00bb\u00ac)\u00d5\u009d*uIp\bd\u00f8\u00b8\u00e4(\u00c9\u0012e\u00b0\u0094!\\\u00a9_\u00d5\u00c8\u00e5\u0088Z\u00eao\u00851\u00d8\u008e\u00846\u001fTX\u00ac\u00f6\u0087\u00c1\u00e4\u008f\u00b7\u00978\u00a7\u00b7\u001f\u00e8\u00fa/\u0010\u00cf\u00eag.\u00ba\u00b1B\u00f58\u0090\u00b2\u00c38[\u00ed4(u\u00f2\u00c9\u00ad\u008f\u0016R\u00f3\u00b6\u0086s\u00ce~\u00d5wb2\u0092\u00ce*\u00ff\u008ed\u00e6GU1~WatermarkWidget\u0083J\tWd,v\u009c\u0005z\u000f8\u008b]\u00d3\u00b97\u0081\u0099\u0001\u0005\u0083\u0007\u00b9\u00d2\u00bdm\u00e96\u00e6#\u0017\u0012\u00f4$\u00dd=\u0085\u00df\u0080\u00d2\u00d0)\u0007\r\u00a4\u00c6A\u001f&:\u00b0\u0081\u00abMy\u00f1\u0014\u00a6\u0084XO\u0084\u00dcE\u0004\u00d1\u0014\u0018e0\u001a\u001d\u0096!\"d\u00fd\u00ab5K]\u00d2\u00fb\u00ed\u008ev\u00bb\u00de)\u00f7A1 \u00be\u00f5\u00d3\u00bce\u0098\u00df\u00d5\u00f6\u00aan\u001c\u00bd\u00a2S\u00f9\u00db\u00e7\u00b12\u0011(T\u00df\u00d0\u0092\u00a5\u00ecL\u000fNc\u0080\u00c6\u00abjU!\u00eb/\u009c\u0001\u00f5:\u0081\u00ea\u00e3B\u0086\n\u00fcG\u00f2\u00de-d\u00c8\f\u0012\u007f\u001d5\u00a7hc\u00caA\u00aa\u008dF\u00ae\r\n\u00ce\u00c9\u00c1\u00039\u00d3\u0088;\u0011hIz\u001c\u00d9[b~D\u00bc\u0097+;\u00f6H41aE\u00fb\"\u00f1\u00c5\u00a2\u00a6\u00fa\u00af\u00c3L\u0013\u00b7_8E\u009c\u00b6\u0010\u00c0\u00a1\u00f0\u0014\"\u00e4F\u00f1[/\u00121\u0098\f\u0088i\u00e5f\u00d1?(\u0002y\u0084\"\u00bc\u00b0\\\u001aM?\u00a8\u0087\u00f7\u009c:\u00b0/|>\u00f3\u00bf \u009c4$_B:\u0099\u0082\u00de\u00f3tW,\u0010i\u001e\u00de\u00f3\u0011\u0080\u00c6K\u00fa\b\u00d2\u008b\u0097\u00e7w\u00c1\u00a1\u009c \u00ce\u00fcx\u00d9,iW\u00d2\u00cf\u00ff\u0089\u009ak\u00dd\u0010\u0083\u00ce\u009c\u00b7x\u00ce\"\u0016\u00d3\u0082\u00e2\r\u0097'\u00e8\bP".length();
                            var19_8 = 32;
                            var18_9 = -1;
lbl22:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var18_9;
                                ReflectionUtil156 = var20_6.substring(Internal36, Internal36 + var19_8);
                                EnumHolder136 = -1;
                                break block20;
                                break;
                            }
lbl27:
                            // 1 sources

                            while (true) {
                                var23_4[var21_5++] = InventoryWidget.b(var24_10).intern();
                                if ((var18_9 += var19_8) < var22_7) {
                                    var19_8 = var20_6.charAt(var18_9);
                                    ** continue;
                                }
                                var20_6 = "\u001a \u008aU\u00f3\u0013\u00829\u00afh\u00bdO\u00ea\u00e5Ol l \u00e4\u0006\u009fX\u0083\u00a8NL\u0093a\u00e8\u00ee3\u0003\u00ab\u00c2d\f\u000b\r\u00a5\u00e3\u00ebT\u00f7\u001d\u00c2\u00cd\u0087\u00cf";
                                var22_7 = "\u001a \u008aU\u00f3\u0013\u00829\u00afh\u00bdO\u00ea\u00e5Ol l \u00e4\u0006\u009fX\u0083\u00a8NL\u0093a\u00e8\u00ee3\u0003\u00ab\u00c2d\f\u000b\r\u00a5\u00e3\u00ebT\u00f7\u001d\u00c2\u00cd\u0087\u00cf".length();
                                var19_8 = 16;
                                var18_9 = -1;
lbl36:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var18_9;
                                    ReflectionUtil156 = var20_6.substring(EnumHolder137, EnumHolder137 + var19_8);
                                    EnumHolder136 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl41:
                            // 1 sources

                            while (true) {
                                var23_4[var21_5++] = InventoryWidget.b(var24_10).intern();
                                if ((var18_9 += var19_8) < var22_7) {
                                    var19_8 = var20_6.charAt(var18_9);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_10 = var16_2.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                    InventoryWidget.d = var23_4;
                    InventoryWidget.e = new String[14];
                    InventoryWidget.n = new HashMap<K, V>(13);
                    var5_11 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var25 >>> 56);
                    for (var6_12 = 1; var6_12 < 8; ++var6_12) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_12] = (byte)(var25 << var6_12 * 8 >>> 56);
                    }
                    var5_11.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_13 = new long[16];
                    var8_14 = 0;
                    var9_15 = "\u00e5qh\u00a4\u00e7v\u0089,K\u00f0u`\u00d9\u00ca\u00fa\u0002fwh\u00f8\u00d9v48\u00c4\u00b4\u00eeV~\\\u00c5\u00ab\u0084\u0098\u0099\u00c0\u00bc\u00b4[#\u00b1\u00e6N\u00ac\u00e3\u0012\u00a3\u00c9\u00d6Cw\u00fdR%6\AutoTool\u00f0\u00d4\u00d8\u00e7?_\u00f9T>E9=\u00d9]\u00aa\u00c0k\u00d99+\u00d1\u00d8\u00e0\u0096\u0084\u0080\u00a5K$+[\u00df\u00f2;@\u00cf\u00a2\u00fb\u00fb\u0091H/\u00e5\u000e\u00bb<F\u00a1\u0007\u0094R<\u0084\u00b8C";
                    var10_16 = "\u00e5qh\u00a4\u00e7v\u0089,K\u00f0u`\u00d9\u00ca\u00fa\u0002fwh\u00f8\u00d9v48\u00c4\u00b4\u00eeV~\\\u00c5\u00ab\u0084\u0098\u0099\u00c0\u00bc\u00b4[#\u00b1\u00e6N\u00ac\u00e3\u0012\u00a3\u00c9\u00d6Cw\u00fdR%6\AutoTool\u00f0\u00d4\u00d8\u00e7?_\u00f9T>E9=\u00d9]\u00aa\u00c0k\u00d99+\u00d1\u00d8\u00e0\u0096\u0084\u0080\u00a5K$+[\u00df\u00f2;@\u00cf\u00a2\u00fb\u00fb\u0091H/\u00e5\u000e\u00bb<F\u00a1\u0007\u0094R<\u0084\u00b8C".length();
                    var7_17 = 0;
                    while (true) {
                        var12_18 = var9_15.substring(var7_17, var7_17 += 8).getBytes("ISO-8859-1");
                        v10 = var11_13;
                        v11 = var8_14++;
                        v12 = ((long)var12_18[0] & 255L) << 56 | ((long)var12_18[1] & 255L) << 48 | ((long)var12_18[WatermarkWidget] & 255L) << 40 | ((long)var12_18[3] & 255L) << 32 | ((long)var12_18[4] & 255L) << 24 | ((long)var12_18[5] & 255L) << 16 | ((long)var12_18[6] & 255L) << 8 | (long)var12_18[7] & 255L;
                        v13 = -1;
                        break block22;
                        break;
                    }
lbl80:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_17 < var10_16) ** continue;
                        var9_15 = "\u007f\u00e9\u0002\u00bd\u0080\u00d7\u00f2\u00ee\u00cd\u0015\u00e2z\u00fb\u00e1Fl";
                        var10_16 = "\u007f\u00e9\u0002\u00bd\u0080\u00d7\u00f2\u00ee\u00cd\u0015\u00e2z\u00fb\u00e1Fl".length();
                        var7_17 = 0;
                        while (true) {
                            var12_18 = var9_15.substring(var7_17, var7_17 += 8).getBytes("ISO-8859-1");
                            v10 = var11_13;
                            v11 = var8_14++;
                            v12 = ((long)var12_18[0] & 255L) << 56 | ((long)var12_18[1] & 255L) << 48 | ((long)var12_18[WatermarkWidget] & 255L) << 40 | ((long)var12_18[3] & 255L) << 32 | ((long)var12_18[4] & 255L) << 24 | ((long)var12_18[5] & 255L) << 16 | ((long)var12_18[6] & 255L) << 8 | (long)var12_18[7] & 255L;
                            v13 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl93:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_17 < var10_16) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_19 = v12;
                var15_20 = var5_11.doFinal(new byte[]{(byte)(var13_19 >>> 56), (byte)(var13_19 >>> 48), (byte)(var13_19 >>> 40), (byte)(var13_19 >>> 32), (byte)(var13_19 >>> 24), (byte)(var13_19 >>> 16), (byte)(var13_19 >>> 8), (byte)var13_19});
                v14 = ((long)var15_20[0] & 255L) << 56 | ((long)var15_20[1] & 255L) << 48 | ((long)var15_20[WatermarkWidget] & 255L) << 40 | ((long)var15_20[3] & 255L) << 32 | ((long)var15_20[4] & 255L) << 24 | ((long)var15_20[5] & 255L) << 16 | ((long)var15_20[6] & 255L) << 8 | (long)var15_20[7] & 255L;
                switch (v13) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl106:
                    // 1 sources

                    ** continue;
                }
            }
            InventoryWidget.j = var11_13;
            InventoryWidget.m = new Integer[16];
            var0_21 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var25 >>> 56);
            for (var1_22 = 1; var1_22 < 8; ++var1_22) {
                v17 = v17;
                v17[var1_22] = (byte)(var25 << var1_22 * 8 >>> 56);
            }
            break block24;
lbl120:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_21.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_23 = 4490398571617188010L;
        var4_24 = var0_21.doFinal(new byte[]{(byte)(var2_23 >>> 56), (byte)(var2_23 >>> 48), (byte)(var2_23 >>> 40), (byte)(var2_23 >>> 32), (byte)(var2_23 >>> 24), (byte)(var2_23 >>> 16), (byte)(var2_23 >>> 8), (byte)var2_23});
        ** while (true)
        InventoryWidget.p = ((long)var4_24[0] & 255L) << 56 | ((long)var4_24[1] & 255L) << 48 | ((long)var4_24[WatermarkWidget] & 255L) << 40 | ((long)var4_24[3] & 255L) << 32 | ((long)var4_24[4] & 255L) << 24 | ((long)var4_24[5] & 255L) << 16 | ((long)var4_24[6] & 255L) << 8 | (long)var4_24[7] & 255L;
        InventoryWidget.E = new InventoryWidget(var27Fixall);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3F39;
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
                throw new RuntimeException("su/catlean/InventoryWidget", exception);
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
            InventoryWidget.e[n11] = InventoryWidget.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = InventoryWidget.b(n10, l10);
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
            throw new RuntimeException("su/catlean/InventoryWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x53AE;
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
                throw new RuntimeException("su/catlean/InventoryWidget", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            InventoryWidget.m[n11] = n12;
        }
        return m[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = InventoryWidget.d(n10, l10);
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
            throw new RuntimeException("su/catlean/InventoryWidget" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(InventoryWidget.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(InventoryWidget.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

