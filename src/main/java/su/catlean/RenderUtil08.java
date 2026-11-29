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
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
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
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.WindowFramebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.GofraState;
import su.catlean.api.event.events.render.FrameBufferEvent;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.HandChams;
import su.catlean.mixins.accessors.GameRendererAccessor;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ColorPalette;

public final class RenderUtil08 {
    @NotNull
    public static final RenderUtil08 M;
    private static boolean R;
    @Nullable
    private static WindowFramebuffer v;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private RenderUtil08() {
    }

    @Nullable
    public final WindowFramebuffer Y() {
        return v;
    }

    public final void u(@Nullable WindowFramebuffer windowFramebuffer) {
        v = windowFramebuffer;
    }

    public final void G(@NotNull MatrixStack stack, @NotNull Entity target, long a10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x226F1487EEBEL;
        long l12 = l10 ^ 0xB3F0E6E89B2L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        long l13 = l10 ^ 0x3237613B0538L;
        int n13 = (int)(l13 >>> 32);
        int n14 = (int)(l13 << 32 >>> 56);
        int n15 = (int)(l13 << 40 >>> 40);
        Intrinsics.checkNotNullParameter(stack, (String)((Object)RenderUtil08.a("l", (int)21868, (long)(0x1883E97E8C1AAD28L ^ a10))));
        Intrinsics.checkNotNullParameter(target, (String)((Object)RenderUtil08.a("l", (int)20888, (long)(0x6C08167B45FBA9DAL ^ a10))));
        Camera camera = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).gameRenderer.getCamera();
        Intrinsics.checkNotNullExpressionValue(camera, (String)((Object)RenderUtil08.a("l", (int)19631, (long)(0x2BA40C3604A5B4F6L ^ a10))));
        Camera camera2 = camera;
        this.k(n13, (byte)n14, n15);
        double d10 = ProjectionUtil.A.s(l11);
        double d11 = MathHelper.lerp((double)d10, (double)target.lastRenderX, (double)target.getX()) - camera2.getCameraPos().x;
        double d12 = MathHelper.lerp((double)d10, (double)target.lastRenderY, (double)target.getY()) - camera2.getCameraPos().y;
        double d13 = MathHelper.lerp((double)d10, (double)target.lastRenderZ, (double)target.getZ()) - camera2.getCameraPos().z;
        R = true;
        Object object = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.getEntityShadows().getValue();
        Intrinsics.checkNotNullExpressionValue(object, (String)((Object)RenderUtil08.a("l", (int)16093, (long)(0x33E8BFD0C46DC686L ^ a10))));
        boolean bl2 = (Boolean)object;
        Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.getEntityShadows().setValue((Object)false);
        RenderSystem.backupProjectionMatrix();
        GameRenderer gameRenderer = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).gameRenderer;
        Intrinsics.checkNotNull(gameRenderer, (String)((Object)RenderUtil08.a("l", (int)6097, (long)(0x27766E2028B5EF98L ^ a10))));
        RenderSystem.setProjectionMatrix((GpuBufferSlice)((GameRendererAccessor)gameRenderer).getLevelProjectionMatrixBuffer().set(ProjectionUtil.A.V()), (ProjectionType)RenderSystem.getProjectionType());
        GofraState.INSTANCE.setModifyBuffer(true);
        EntityRenderState entityRenderState = Mc.H((short)n10, (short)n11, n12).getEntityRenderDispatcher().getRenderer(target).getAndUpdateRenderState(target, ProjectionUtil.A.s(l11));
        Intrinsics.checkNotNullExpressionValue(entityRenderState, (String)((Object)RenderUtil08.a("l", (int)13260, (long)(0x4C69550ED726CB84L ^ a10))));
        EntityRenderState entityRenderState2 = entityRenderState;
        GameRenderer gameRenderer2 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).gameRenderer;
        Intrinsics.checkNotNull(gameRenderer2, (String)((Object)RenderUtil08.a("l", (int)6807, (long)(0x89348BD2F7BE2D1L ^ a10))));
        CameraRenderState cameraRenderState = ((GameRendererAccessor)gameRenderer2).getLevelRenderState().cameraRenderState;
        Intrinsics.checkNotNullExpressionValue(cameraRenderState, (String)((Object)RenderUtil08.a("l", (int)5278, (long)(0x67805D8CDE90ECC2L ^ a10))));
        CameraRenderState cameraRenderState2 = cameraRenderState;
        Mc.H((short)n10, (short)n11, n12).getEntityRenderDispatcher().render(entityRenderState2, cameraRenderState2, d11, d12, d13, stack, (OrderedRenderCommandQueue)Mc.H((short)((short)n10), (short)((short)n11), (int)n12).gameRenderer.getEntityRenderCommandQueue());
        Mc.H((short)((short)n10), (short)((short)n11), (int)n12).gameRenderer.getEntityRenderDispatcher().render();
        Mc.H((short)n10, (short)n11, n12).getBufferBuilders().getEntityVertexConsumers().draw();
        Mc.H((short)((short)n10), (short)((short)n11), (int)n12).gameRenderer.getEntityRenderCommandQueue().clear();
        GofraState.INSTANCE.setModifyBuffer(false);
        CallSite callSite = ReflectionInterop.a("A", (long)-360552147796898848L, (long)a10);
        Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.getEntityShadows().setValue((Object)bl2);
        RenderSystem.restoreProjectionMatrix();
        R = false;
        CallSite callSite2 = callSite;
        try {
            if (callSite2 != null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)-412128812941035012L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public final void z(int n10, int n11, byte by2) {
        block3: {
            block2: {
                long l10;
                long l11 = l10 = ((long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56) ^ a;
                long l12 = l11 ^ 0x7BFC998D270CL;
                int n12 = (int)(l12 >>> 32);
                int n13 = (int)(l12 << 32 >>> 48);
                int n14 = (int)(l12 << 48 >>> 48);
                long l13 = l11 ^ 0x711C4DC1DAA0L;
                long l14 = l11 ^ 0x4DAF13A6A767L;
                CallSite callSite = ReflectionInterop.a("A", (long)5233512287341672894L, (long)l10);
                try {
                    if (callSite != null) break block2;
                    if (v == null) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                R = true;
                GofraState.INSTANCE.setModifyBuffer(true);
                Color color = RenderUtil.E.e(l13, ColorPalette.I.Z(l14, 0), 0.4f);
                WindowFramebuffer windowFramebuffer = v;
                Intrinsics.checkNotNull(windowFramebuffer);
                WindowFramebuffer windowFramebuffer2 = v;
                Intrinsics.checkNotNull(windowFramebuffer2);
                Color color2 = Color.WHITE;
                Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)RenderUtil08.a("l", (int)8706, (long)(0x15CF72723A63E812L ^ l10))));
                Color color3 = Color.WHITE;
                Intrinsics.checkNotNullExpressionValue(color3, (String)((Object)RenderUtil08.a("l", (int)15855, (long)(0xFA34AD2AC7FF7FAL ^ l10))));
                float f10 = 0.0f;
                float f11 = 0.0f;
                float f12 = 0.0f;
                float f13 = 0.0f;
                float f14 = 0.0f;
                float f15 = 0.0f;
                int n15 = 0;
                Color color4 = color3;
                Color color5 = color2;
                int n16 = 0;
                float f16 = 4.0f;
                float f17 = 0.0f;
                float f18 = 0.0f;
                float f19 = 0.0f;
                boolean bl2 = false;
                boolean bl3 = false;
                WindowFramebuffer windowFramebuffer3 = windowFramebuffer2;
                WindowFramebuffer windowFramebuffer4 = windowFramebuffer;
                HandChams.c.G(null, color, n12, windowFramebuffer4, n13, windowFramebuffer3, bl3, bl2, f19, f18, f17, f16, n16, (short)n14, color5, color4, n15, f15, f14, f13, f12, f11, f10);
                GofraState.INSTANCE.setModifyBuffer(false);
            }
            R = false;
        }
    }

    /*
     * Exception decompiling
     */
    public final void E(long a, @NotNull MatrixStack matrix, @NotNull Entity target, float alpha) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [6[DOLOOP]], but top level block is 8[SIMPLE_IF_TAKEN]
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

    public static void u(long l10, RenderUtil08 v82, MatrixStack matrixStack, Entity entity, float f10, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x9A1E0A04ACCL;
        if ((n10 & 4) != 0) {
            f10 = 1.0f;
        }
        v82.E(l11, matrixStack, entity, f10);
    }

    /*
     * Exception decompiling
     */
    public final void C(long a, @NotNull MatrixStack matrix, @NotNull Entity target, float alpha) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [8[DOLOOP]], but top level block is 11[SIMPLE_IF_TAKEN]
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

    public static void G(int n10, RenderUtil08 v82, MatrixStack matrixStack, Entity entity, float f10, int n11, Object object, int n12, byte by2) {
        long l10 = ((long)n10 << 32 | (long)n12 << 40 >>> 32 | (long)by2 << 56 >>> 56) ^ a;
        long l11 = l10 ^ 0x4B72E8599C4EL;
        if ((n11 & 4) != 0) {
            f10 = 1.0f;
        }
        v82.C(l11, matrixStack, entity, f10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void k(int var1Fixall, byte var2_2, int var3_3) {
        block15: {
            block14: {
                block12: {
                    block13: {
                        var4_4 = ((long)var1Fixall << 32 | (long)var2_2 << 56 >>> 32 | (long)var3_3 << 40 >>> 40) ^ RenderUtil08.a;
                        EnumHolder135 = var4_4 ^ 107327704565404L;
                        var6_5 = (int)(EnumHolder135 >>> 48);
                        var7_6 = (int)(EnumHolder135 << 16 >>> 48);
                        var8_7 = (int)(EnumHolder135 << 32 >>> 32);
                        var9_8 = ReflectionInterop.a("A", (long)-733694104217205554L, (long)var4_4);
                        try {
                            try {
                                Proxy = RenderUtil08.v;
                                if (var9_8 != null) break block12;
                                if (Proxy != null) break block13;
                            }
                            catch (NumberFormatException ShaderManager) {
                                throw new NumberFormatException();
                            }
                            RenderUtil08.v = new WindowFramebuffer(Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).getFramebuffer().textureWidth, Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).getFramebuffer().textureHeight);
                        }
                        catch (NumberFormatException Internal36) {
                            throw new NumberFormatException();
                        }
                    }
                    Proxy = Mc.H((short)var6_5, (short)var7_6, var8_7).getFramebuffer();
                }
                try {
                    try {
                        ReflectionUtil156 = Proxy.textureWidth;
                        EnumHolder136 = RenderUtil08.v;
                        Intrinsics.checkNotNull(EnumHolder136);
                        EnumHolder137 = EnumHolder136.textureWidth;
                        if (var3_3 < 0 || var9_8 != null) break block14;
                        if (ReflectionUtil156 == EnumHolder137) {
                        }
                        ** GOTO lbl54
                    }
                    catch (NumberFormatException ReflectionUtil157) {
                        throw new NumberFormatException();
                    }
                    ReflectionUtil156 = Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).getFramebuffer().textureHeight;
                    RenderUtil08 = RenderUtil08.v;
                    Intrinsics.checkNotNull(RenderUtil08);
                    EnumHolder137 = RenderUtil08.textureHeight;
                }
                catch (NumberFormatException ItemUtil10) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (ReflectionUtil156 == EnumHolder137) break block15;
lbl54:
                // WatermarkWidget sources

                v10 = RenderUtil08.v;
                Intrinsics.checkNotNull(v10);
                v10.resize(Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).getFramebuffer().textureWidth, Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).getFramebuffer().textureHeight);
            }
            catch (NumberFormatException v11) {
                throw new NumberFormatException();
            }
        }
        v12 = RenderSystem.getDevice().createCommandEncoder();
        v13 = RenderUtil08.v;
        Intrinsics.checkNotNull(v13);
        v14 = v13.getColorAttachment();
        Intrinsics.checkNotNull(v14);
        v15 = RenderUtil08.v;
        Intrinsics.checkNotNull(v15);
        v16 = v15.getDepthAttachment();
        Intrinsics.checkNotNull(v16);
        v12.clearColorAndDepthTextures(v14, 0, v16, 1.0);
    }

    @Flow
    private final void s(FrameBufferEvent frameBufferEvent) {
        block4: {
            long l10 = a ^ 0x797AF0BA1576L;
            try {
                try {
                    if (v == null || !R) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                frameBufferEvent.setFrameBuffer((Framebuffer)v);
                frameBufferEvent.cancel();
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        RenderUtil08.a = KeyCombiner.a(780661380198909763L, 2198566159485743633L, MethodHandles.lookup().lookupClass()).a(162351743765511L);
                        RenderUtil08.d = new HashMap<K, V>(13);
                        var11 = RenderUtil08.a ^ 15727624685440L;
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
                        var20_3 = new String[22];
                        var18_4 = 0;
                        var17_5 = "\u0095\u00ec\u00ed\u008e\u0082v\u0092\u00c3w}=\u00fc\u001fX\u0089\u00ad\u00c4\u0098\u00bf\u0085\u00aa\u0004\u00a5Q\u00fcY\u00a5\u0080\u00a3\u009b\u00b2.\u00b3\u00daK\u00aag#\u0011\u00ef\u0088yjB\u00b1\u00b8\u00fd(\u0084RgD4\u00ae\u0081b\u00d0G\u0087\u001ca\u00c5\u00fb[7\u001d@\u001d,1\u00ea\u00ff\u00b7\u0010\u00f1`\u00eb\u00c4\u00c7$@\u0012G;\u00b6\u001d|\u00da\u00a6}\u00ac\u0006\u00c0\u00fa\u00dc\u00f1\u0096\u0088\u0086L5\u008bD\u00f1+\u00db\u0099!\u009c(_\u00bdU\u00a16g9\u0092;\u0082\u0002ni#\u008d2!p\u009b\u00b4\u00c4\u00e4\u00b0\u00ecPDF\u00c4!\"\u00fc\u00a9\u00f55l\u00afl\u008cp\u00e5\u00bed\u00fa\u00c6\u00e0\u00bf\u0098\"\u00ea\u00cd\u0082\u0017\u0011>\u00d9k\u0000\u00b5\u00daN\u009d\u00cc\u0099k\u00bc#\u00a2\u0018\u007f\u0018Q\u00ec\u00c7\u0088 \u008a\u00ec\u00e3O\u00ee\u008f\u00c1[n\fr\u00cfK\u00e4{D/\u0010fP\u0012\u00d0\u00cd\u0005p\u00fa\u00fc11i\u00c4\u0087\u00af\u0092(\u00eeQCe\u00fcRh\n\u00ee\u008bf\u008d\u00a7\u00ae\u00cf\u00ce\u008f\u00a8\u00f3\u00ecr\u00c6U\u00c3\u00adk\u00a8\u000f\u00e3^T\u0002\u009d6\u000f\u00db]N\u00bb\u0092(\u00adL\u009f\u00ce\u00e0\u00e1\u0013Ty\u00f4c\u0012\u00c1\u00da\u0084fl\u00d9>\u00d5j_\u00dcJ\u00ab\u0017\u0097\u00fc\u00cb\u00d7\u00ff\u00bf\u00ab\u0085\u00a4C\u00baX\u00d1*\u0010n\u00ec\u0011jB\u00a5\u00ba\u0082\u00daBc\u0099\u0096\u0094\u000e\u00ae\u0010 {\u00b3*\u0093\u009e\u000fI\u0094\u00c0Ts\u00a9,\u00f6[\u0010\u00fc&EO\u00aaY\u0099\u00e4{\u00e7\u00d6\u00ee<\u0016\u00e4\u00a5\u0010\u00d8\u00e5\u00a2A;\u00ac*9\u00b9\u00e9\u0011\t\u00b1\u0013\u00dbi\u0010he\u00e9I\u00f1b\u00a9\u0002~\u0019\u00e9:,\u00c15\u00e1 \u00d5\u00b5\u0094@\u00ea\u00b1\u001a\u00ec$\u009d\u000e\u00c7$\u00fd\u001e\u000eSTE\u009a\u00cf`\u00d1\u00ce\u00fbD\u00c9\f\u00e0\u00b4e\u00eb\u0010h\u0098\u00ee(\u00aeK0\u009f\u008d\u00ac%\u0087k\u009c\u00be\u008b(_\u00f4\u00fb\u00d8C\u001fz\u00ff\u00f1F\u00b9a[5R}I\u00a0p\u00d4df\u00b3\u00b5\u00b7\u00a7\u0019\u000f\u00f8|\u0011\f\u00f4#\u00f871^\u001f\u00bc\u0088jIz\u00e4\u0018uC\u000f\u009e\u00cb\u00ee\u00e8\u00c93\u00c7\u0089\u00e6\u00dft&\u00a6\u0094\u00c7\u00d5\u00a2\u00f7M\u00e0x\u00de\u00c2\u0089\u00ebgc\u00e7t\u00fa\u00ff\u00af\u00f1y\u000f\u000f\u00a7\u0086Pt\u00dd\u000e\u00be\u001f\u00bd\u00c2\n\u00a8\u00da\u001c\u00b0CP2\u00ed\u00d4\u00f4\u0016w\u00e9\u00f3\u00e2\u00e2\u009c^\u00e8\u008b\u0013\u00f0\u00c9\u00ad\u0097\u00d6\u00e6\u00fd\u0088\u0019\u0086\u00c3\u00c5&N\u00f2(/\u00b3\u00c9\u00e1:\u00dc\u008bQ\"\u008b\u00de\u00eeV\u00bcY\u009eP\u008cq\u00f790\u00e5\u00d0\u00a7\u0018&\u000eYce\u00e21\u0082\t\u009fW5,\u0088\u00cf\u009fB6 \u00813\u00baj\f>\u009d\u00e89\u0088\u00c64\n~k\u00a6`\u00d4\u00fc+\u00f4\u007f\u0090\u0096\u00b70\u0082\u0002.\u00f5\u00b4\r(\u00b55Ne*\u00cb\u00d6AE\u009b>\u00b0\u00d5S%\u00ce\u0017\u00ce\u00fb\u00ff\u00a1?\u0083\u0090\u00ea\u00f2r\u00107\u00d9?_\u00d8w\u00b24o\u00ac\u00c1\u00f9(\u008cL\u00ae\u009e\u00d2e\u0089\u0092\u000e\u00balQ)\u008d\u00d4\u00d7\u008f\u00bc\\WatermarkWidget\u008c\u00c3\u00a8#\u00ed$+\u00d2j*\u00f0\u00c4/i}Rx'X](\u0094\u0016\u009c\u0013\u0019\u0016\u00f72\u00df\u000e\u0015\u0089\u00f8\u0018\u00a6\u009cv\u00d7-\u00b1\u0087\u001eO\u00dfO`\u00b3A\u0005j9\u00dd\u008c\u008d\u00bc0\u00e6o\u00bb\u0093\u0018E\u00fa\\\u00bc%\u00e4\u0087\u0015[7\u009d\u0002\u00a7\u00b8\u00afMU\u00a1\u00e8dd\u0099^A";
                        var19_6 = "\u0095\u00ec\u00ed\u008e\u0082v\u0092\u00c3w}=\u00fc\u001fX\u0089\u00ad\u00c4\u0098\u00bf\u0085\u00aa\u0004\u00a5Q\u00fcY\u00a5\u0080\u00a3\u009b\u00b2.\u00b3\u00daK\u00aag#\u0011\u00ef\u0088yjB\u00b1\u00b8\u00fd(\u0084RgD4\u00ae\u0081b\u00d0G\u0087\u001ca\u00c5\u00fb[7\u001d@\u001d,1\u00ea\u00ff\u00b7\u0010\u00f1`\u00eb\u00c4\u00c7$@\u0012G;\u00b6\u001d|\u00da\u00a6}\u00ac\u0006\u00c0\u00fa\u00dc\u00f1\u0096\u0088\u0086L5\u008bD\u00f1+\u00db\u0099!\u009c(_\u00bdU\u00a16g9\u0092;\u0082\u0002ni#\u008d2!p\u009b\u00b4\u00c4\u00e4\u00b0\u00ecPDF\u00c4!\"\u00fc\u00a9\u00f55l\u00afl\u008cp\u00e5\u00bed\u00fa\u00c6\u00e0\u00bf\u0098\"\u00ea\u00cd\u0082\u0017\u0011>\u00d9k\u0000\u00b5\u00daN\u009d\u00cc\u0099k\u00bc#\u00a2\u0018\u007f\u0018Q\u00ec\u00c7\u0088 \u008a\u00ec\u00e3O\u00ee\u008f\u00c1[n\fr\u00cfK\u00e4{D/\u0010fP\u0012\u00d0\u00cd\u0005p\u00fa\u00fc11i\u00c4\u0087\u00af\u0092(\u00eeQCe\u00fcRh\n\u00ee\u008bf\u008d\u00a7\u00ae\u00cf\u00ce\u008f\u00a8\u00f3\u00ecr\u00c6U\u00c3\u00adk\u00a8\u000f\u00e3^T\u0002\u009d6\u000f\u00db]N\u00bb\u0092(\u00adL\u009f\u00ce\u00e0\u00e1\u0013Ty\u00f4c\u0012\u00c1\u00da\u0084fl\u00d9>\u00d5j_\u00dcJ\u00ab\u0017\u0097\u00fc\u00cb\u00d7\u00ff\u00bf\u00ab\u0085\u00a4C\u00baX\u00d1*\u0010n\u00ec\u0011jB\u00a5\u00ba\u0082\u00daBc\u0099\u0096\u0094\u000e\u00ae\u0010 {\u00b3*\u0093\u009e\u000fI\u0094\u00c0Ts\u00a9,\u00f6[\u0010\u00fc&EO\u00aaY\u0099\u00e4{\u00e7\u00d6\u00ee<\u0016\u00e4\u00a5\u0010\u00d8\u00e5\u00a2A;\u00ac*9\u00b9\u00e9\u0011\t\u00b1\u0013\u00dbi\u0010he\u00e9I\u00f1b\u00a9\u0002~\u0019\u00e9:,\u00c15\u00e1 \u00d5\u00b5\u0094@\u00ea\u00b1\u001a\u00ec$\u009d\u000e\u00c7$\u00fd\u001e\u000eSTE\u009a\u00cf`\u00d1\u00ce\u00fbD\u00c9\f\u00e0\u00b4e\u00eb\u0010h\u0098\u00ee(\u00aeK0\u009f\u008d\u00ac%\u0087k\u009c\u00be\u008b(_\u00f4\u00fb\u00d8C\u001fz\u00ff\u00f1F\u00b9a[5R}I\u00a0p\u00d4df\u00b3\u00b5\u00b7\u00a7\u0019\u000f\u00f8|\u0011\f\u00f4#\u00f871^\u001f\u00bc\u0088jIz\u00e4\u0018uC\u000f\u009e\u00cb\u00ee\u00e8\u00c93\u00c7\u0089\u00e6\u00dft&\u00a6\u0094\u00c7\u00d5\u00a2\u00f7M\u00e0x\u00de\u00c2\u0089\u00ebgc\u00e7t\u00fa\u00ff\u00af\u00f1y\u000f\u000f\u00a7\u0086Pt\u00dd\u000e\u00be\u001f\u00bd\u00c2\n\u00a8\u00da\u001c\u00b0CP2\u00ed\u00d4\u00f4\u0016w\u00e9\u00f3\u00e2\u00e2\u009c^\u00e8\u008b\u0013\u00f0\u00c9\u00ad\u0097\u00d6\u00e6\u00fd\u0088\u0019\u0086\u00c3\u00c5&N\u00f2(/\u00b3\u00c9\u00e1:\u00dc\u008bQ\"\u008b\u00de\u00eeV\u00bcY\u009eP\u008cq\u00f790\u00e5\u00d0\u00a7\u0018&\u000eYce\u00e21\u0082\t\u009fW5,\u0088\u00cf\u009fB6 \u00813\u00baj\f>\u009d\u00e89\u0088\u00c64\n~k\u00a6`\u00d4\u00fc+\u00f4\u007f\u0090\u0096\u00b70\u0082\u0002.\u00f5\u00b4\r(\u00b55Ne*\u00cb\u00d6AE\u009b>\u00b0\u00d5S%\u00ce\u0017\u00ce\u00fb\u00ff\u00a1?\u0083\u0090\u00ea\u00f2r\u00107\u00d9?_\u00d8w\u00b24o\u00ac\u00c1\u00f9(\u008cL\u00ae\u009e\u00d2e\u0089\u0092\u000e\u00balQ)\u008d\u00d4\u00d7\u008f\u00bc\\WatermarkWidget\u008c\u00c3\u00a8#\u00ed$+\u00d2j*\u00f0\u00c4/i}Rx'X](\u0094\u0016\u009c\u0013\u0019\u0016\u00f72\u00df\u000e\u0015\u0089\u00f8\u0018\u00a6\u009cv\u00d7-\u00b1\u0087\u001eO\u00dfO`\u00b3A\u0005j9\u00dd\u008c\u008d\u00bc0\u00e6o\u00bb\u0093\u0018E\u00fa\\\u00bc%\u00e4\u0087\u0015[7\u009d\u0002\u00a7\u00b8\u00afMU\u00a1\u00e8dd\u0099^A".length();
                        var16_7 = 40;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = RenderUtil08.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00c3\u00d2\u009a\u00da#Y\u00e2\u00c5q\u00bb\u00d3\u00d1\u00cf7%I\u00b4\b\u008e\u00cb\u00ba\u001c\u00a8\u00f9$\u001eM\u00b7\u0092f_\u00d4\r\u00e5\u00e9\u00b8\u00b4I9 \u0080>`\u00edH\u008f\u00a5)\u0018\u0012%\u00b5\u00aa\u0019a\u00f3+\u009aH(\u0006\u0001!O\u00a9E\u000e\u000b*@b\u00d2\u00ce";
                            var19_6 = "\u00c3\u00d2\u009a\u00da#Y\u00e2\u00c5q\u00bb\u00d3\u00d1\u00cf7%I\u00b4\b\u008e\u00cb\u00ba\u001c\u00a8\u00f9$\u001eM\u00b7\u0092f_\u00d4\r\u00e5\u00e9\u00b8\u00b4I9 \u0080>`\u00edH\u008f\u00a5)\u0018\u0012%\u00b5\u00aa\u0019a\u00f3+\u009aH(\u0006\u0001!O\u00a9E\u000e\u000b*@b\u00d2\u00ce".length();
                            var16_7 = 48;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = RenderUtil08.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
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
                RenderUtil08.b = var20_3;
                RenderUtil08.c = new String[22];
                RenderUtil08.g = new HashMap<K, V>(13);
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
                var6_12 = new long[13];
                var3_13 = 0;
                var4_14 = "\u001a\u00d4\u00d2-f\u00e7|\u0098\b\u00d3\u00ec\u00e8\u00ba\u008c\u00151\"!\u0001\u00de\u007f\u0082$\u00d7\u00cf\u0000\u00cd\u00b8TGE\u0096\u0019:\u00c9\u00f7\u0094W\u00a7\u00d57\u0017u\u00ea\u0000&lE\u00b3o\u0013\u00d6\u00ab\u0004\u00ae\u0003\u00cb&\u00b0\u00a2\u00ed\u00f2\u00d2\u0092A\u00d2\u0089\u0011\u00bfW\u00db\u0004N\u00d1K\u00d8\u0087\u00c6W\u00e4n\u00fd\u00ad\u0089\u00b6s\u0081|";
                var5_15 = "\u001a\u00d4\u00d2-f\u00e7|\u0098\b\u00d3\u00ec\u00e8\u00ba\u008c\u00151\"!\u0001\u00de\u007f\u0082$\u00d7\u00cf\u0000\u00cd\u00b8TGE\u0096\u0019:\u00c9\u00f7\u0094W\u00a7\u00d57\u0017u\u00ea\u0000&lE\u00b3o\u0013\u00d6\u00ab\u0004\u00ae\u0003\u00cb&\u00b0\u00a2\u00ed\u00f2\u00d2\u0092A\u00d2\u0089\u0011\u00bfW\u00db\u0004N\u00d1K\u00d8\u0087\u00c6W\u00e4n\u00fd\u00ad\u0089\u00b6s\u0081|".length();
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
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u0083(\u00d4\u0090\u00faA\u008b\u0082\u0019\u00e9\u0098\u00d5>\u00d16\u000e";
                    var5_15 = "\u0083(\u00d4\u0090\u00faA\u008b\u0082\u0019\u00e9\u0098\u00d5>\u00d16\u000e".length();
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
lbl91:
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
lbl104:
                // 1 sources

                ** continue;
            }
        }
        RenderUtil08.e = var6_12;
        RenderUtil08.f = new Integer[13];
        RenderUtil08.M = new RenderUtil08();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x323;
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
                throw new RuntimeException("su/catlean/RenderUtil08", exception);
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
            RenderUtil08.c[n11] = RenderUtil08.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = RenderUtil08.a(n10, l10);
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
            throw new RuntimeException("su/catlean/RenderUtil08" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1993;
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
                throw new RuntimeException("su/catlean/RenderUtil08", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RenderUtil08.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = RenderUtil08.b(n10, l10);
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
            throw new RuntimeException("su/catlean/RenderUtil08" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RenderUtil08.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RenderUtil08.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

