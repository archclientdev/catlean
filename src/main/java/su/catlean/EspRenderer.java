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

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.EndCrystalEntityRenderer;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.EndCrystalEntityModel;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.EndCrystalEntityRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionfc;
import su.catlean.PolygonRenderPass;
import su.catlean.EnumHolder77;
import su.catlean.KeyCombiner;
import su.catlean.LogoutSpots;
import su.catlean.mixins.accessors.EndCrystalRendererAccessor;
import su.catlean.RenderUtil04;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class EspRenderer {
    @NotNull
    public static final EspRenderer B;
    private static String l;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private EspRenderer() {
    }

    /*
     * Exception decompiling
     */
    public final void c(@NotNull MatrixStack stack, @NotNull EnumHolder77 mode, @NotNull Color fillColor, long a, @NotNull Color lineColor, int vDistance, int hDistance) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [34[DOLOOP], 33[UNCONDITIONALDOLOOP]], but top level block is 48[SIMPLE_IF_TAKEN]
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

    /*
     * Exception decompiling
     */
    public final void v(@NotNull MatrixStack stack, int a, @NotNull EnumHolder77 mode, @NotNull Color fillColor, @NotNull Color lineColor, byte a, @NotNull Color friendFillColor, @NotNull Color friendLineColor, int vDistance, int hDistance, int a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [43[DOLOOP], 42[UNCONDITIONALDOLOOP]], but top level block is 49[SIMPLE_IF_TAKEN]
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

    /*
     * Exception decompiling
     */
    public final void E(@NotNull MatrixStack stack, @NotNull EnumHolder77 mode, @NotNull Color fillColor, long a, @NotNull Color lineColor, @NotNull ArrayList list, int vDistance, int hDistance) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [34[UNCONDITIONALDOLOOP], 35[DOLOOP]], but top level block is 47[SIMPLE_IF_TAKEN]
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

    private final void K(MatrixStack matrixStack, Entity entity, Color color, EnumHolder77 ic2, PolygonRenderPass ib2, float f10, int n10, char c10, char c11) {
        float f11;
        float f12;
        MatrixStack matrixStack2;
        PlayerEntityRenderState playerEntityRenderState;
        PlayerEntityModel playerEntityModel;
        RenderUtil04 mr2;
        long l10;
        block8: {
            block9: {
                long l11 = l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)c11 << 48 >>> 48) ^ a;
                long l12 = l11 ^ 0x1CDF75F755E5L;
                int n11 = (int)(l12 >>> 32);
                int n12 = (int)(l12 << 32 >>> 48);
                int n13 = (int)(l12 << 48 >>> 48);
                long l13 = l11 ^ 0xB714215F8B3L;
                long l14 = l11 ^ 0x38136AD7F5CBL;
                long l15 = l11 ^ 0x5045A8CB29E3L;
                long l16 = l11 ^ 0x1143703E92C7L;
                int n14 = (int)(l16 >>> 48);
                int n15 = (int)(l16 << 16 >>> 48);
                int n16 = (int)(l16 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)-2190406436676460474L, (long)l10);
                try {
                    if (!(entity instanceof PlayerEntity)) {
                        return;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                mr2 = new RenderUtil04(n11, ib2, (short)n12, ic2, (short)n13, color);
                EntityRenderer entityRenderer = Mc.H((short)n14, (short)n15, n16).getEntityRenderDispatcher().getRenderer(entity);
                Intrinsics.checkNotNull(entityRenderer, (String)((Object)EspRenderer.a("v", (int)15320, (long)(0x7EA9276CEEE114A3L ^ l10))));
                EntityModel entityModel = ((PlayerEntityRenderer)entityRenderer).getModel();
                Intrinsics.checkNotNullExpressionValue(entityModel, (String)((Object)EspRenderer.a("v", (int)27267, (long)(0x77BE1210993DC5F2L ^ l10))));
                playerEntityModel = (PlayerEntityModel)entityModel;
                EntityRenderState entityRenderState = Mc.H((short)n14, (short)n15, n16).getEntityRenderDispatcher().getRenderer(entity).getAndUpdateRenderState(entity, ProjectionUtil.A.s(l14));
                Intrinsics.checkNotNull(entityRenderState, (String)((Object)EspRenderer.a("v", (int)10243, (long)(0x5386827A2F2E8762L ^ l10))));
                playerEntityRenderState = (PlayerEntityRenderState)entityRenderState;
                matrixStack.push();
                Vec3d vec3d = ProjectionUtil.A.D(l15, (PlayerEntity)entity, f10);
                double d10 = vec3d.x;
                double d11 = vec3d.y;
                double d12 = vec3d.z;
                Camera camera = Mc.H((short)((short)n14), (short)((short)n15), (int)n16).gameRenderer.getCamera();
                Intrinsics.checkNotNullExpressionValue(camera, (String)((Object)EspRenderer.a("v", (int)23035, (long)(0x3C4571A6A803768BL ^ l10))));
                Camera camera2 = camera;
                try {
                    try {
                        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(-camera2.getYaw() + 180.0f));
                        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-camera2.getPitch()));
                        matrixStack.translate((float)d10, (float)d11, (float)d12);
                        matrixStack.scale(playerEntityRenderState.baseScale, playerEntityRenderState.baseScale, playerEntityRenderState.baseScale);
                        LogoutSpots.l.f(playerEntityRenderState, matrixStack, playerEntityRenderState.bodyYaw, l13);
                        matrixStack.scale(-1.0f, -1.0f, 1.0f);
                        matrixStack2 = matrixStack;
                        f12 = 0.9375f;
                        if (n10 >= 0) {
                            f11 = 0.9375f;
                            if (callSite == null) break block8;
                            matrixStack2.scale(f12, f11, 0.9375f);
                            matrixStack2 = matrixStack;
                            f12 = 0.0f;
                        }
                        if (!((PlayerEntity)entity).isSneaking()) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    f11 = -1.37f;
                    break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            f11 = -1.501f;
        }
        matrixStack2.translate(f12, f11, 0.0f);
        playerEntityModel.setAngles(playerEntityRenderState);
        playerEntityModel.jacket.visible = false;
        playerEntityModel.leftSleeve.visible = false;
        playerEntityModel.rightSleeve.visible = false;
        playerEntityModel.leftPants.visible = false;
        playerEntityModel.rightPants.visible = false;
        playerEntityModel.hat.visible = false;
        playerEntityModel.render(matrixStack, (VertexConsumer)mr2, (int)EspRenderer.b("d", (int)16139, (long)(0x5E9BD02F655976F5L ^ l10)), 0);
        matrixStack.pop();
    }

    static void e(EspRenderer mi2, MatrixStack matrixStack, Entity entity, Color color, EnumHolder77 ic2, PolygonRenderPass ib2, float f10, long l10, int n10, Object object) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x62787434AB90L;
        long l13 = l11 ^ 0x480F0D750CFL;
        int n11 = (int)(l13 >>> 32);
        int n12 = (int)(l13 << 32 >>> 48);
        int n13 = (int)(l13 << 48 >>> 48);
        if ((n10 & EspRenderer.b("d", (int)14556, (long)(0x2FFB1A54F2E2F7FL ^ l10))) != 0) {
            f10 = ProjectionUtil.A.s(l12);
        }
        mi2.K(matrixStack, entity, color, ic2, ib2, f10, n11, (char)n12, (char)n13);
    }

    public final void x(@NotNull MatrixStack stack, @NotNull PlayerEntityModel model, int a10, @NotNull PlayerEntityRenderState state, @NotNull Vec3d pos, char a11, @NotNull Color color, @NotNull EnumHolder77 mode, @NotNull PolygonRenderPass polygon, int a12) {
        long l10;
        long l11 = l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l12 = l11 ^ 0x1D4DE91E0CFFL;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0xAE3DEFCA1A9L;
        long l14 = l11 ^ 0x10D1ECD7CBDDL;
        int n13 = (int)(l14 >>> 48);
        int n14 = (int)(l14 << 16 >>> 48);
        int n15 = (int)(l14 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(stack, (String)((Object)EspRenderer.a("v", (int)18404, (long)(0x1AD60BF0C9C23196L ^ l10))));
        Intrinsics.checkNotNullParameter(model, (String)((Object)EspRenderer.a("v", (int)13993, (long)(0x3A1DEFE4BB7140D4L ^ l10))));
        Intrinsics.checkNotNullParameter(state, (String)((Object)EspRenderer.a("v", (int)22541, (long)(0x2B7B6E5A781BAE65L ^ l10))));
        Intrinsics.checkNotNullParameter(pos, (String)((Object)EspRenderer.a("v", (int)15787, (long)(0x2158A949D7E8CBCCL ^ l10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)EspRenderer.a("v", (int)6863, (long)(0x7FF18D5DD0B6CB8L ^ l10))));
        Intrinsics.checkNotNullParameter((Object)mode, (String)((Object)EspRenderer.a("v", (int)10912, (long)(0x24E481F4802DCCCL ^ l10))));
        Intrinsics.checkNotNullParameter(polygon, (String)((Object)EspRenderer.a("v", (int)15881, (long)(0x3E6EC572F055C869L ^ l10))));
        RenderUtil04 mr2 = new RenderUtil04(n10, polygon, (short)n11, mode, (short)n12, color);
        stack.push();
        Camera camera = Mc.H((short)((short)n13), (short)((short)n14), (int)n15).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera);
        Vec3d vec3d = camera.getCameraPos();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)EspRenderer.a("v", (int)17235, (long)(0x4548FA722B84352BL ^ l10))));
        Vec3d vec3d2 = vec3d;
        double d10 = pos.x - vec3d2.x;
        double d11 = pos.y - vec3d2.y;
        double d12 = pos.z - vec3d2.z;
        Camera camera2 = Mc.H((short)((short)n13), (short)((short)n14), (int)n15).gameRenderer.getCamera();
        Intrinsics.checkNotNullExpressionValue(camera2, (String)((Object)EspRenderer.a("v", (int)23035, (long)(0x3C45703434EA2F91L ^ l10))));
        Camera camera3 = camera2;
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(-camera3.getYaw() + 180.0f));
        CallSite callSite = ReflectionInterop.a("A", (long)-5152085667491940004L, (long)l10);
        stack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-camera3.getPitch()));
        stack.translate((float)d10, (float)d11, (float)d12);
        stack.scale(state.baseScale, state.baseScale, state.baseScale);
        LogoutSpots.l.f(state, stack, state.bodyYaw, l13);
        stack.scale(-1.0f, -1.0f, 1.0f);
        stack.scale(0.9375f, 0.9375f, 0.9375f);
        stack.translate(0.0f, -1.501f, 0.0f);
        model.setAngles(state);
        model.jacket.visible = false;
        model.leftSleeve.visible = false;
        model.rightSleeve.visible = false;
        model.leftPants.visible = false;
        model.rightPants.visible = false;
        model.hat.visible = false;
        model.render(stack, (VertexConsumer)mr2, (int)EspRenderer.b("d", (int)16139, (long)(0x5E9BD1BDF9B02FEFL ^ l10)), 0);
        stack.pop();
        CallSite callSite2 = callSite;
        try {
            if (callSite2 == null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)-5176666865047733357L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final void Y(MatrixStack matrixStack, Entity entity, Color color, EnumHolder77 ic2, PolygonRenderPass ib2, long l10, float f10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x1A959AC4A18BL;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x3E5985E401A5L;
        long l14 = l11 ^ 0x17099F0D66A9L;
        int n13 = (int)(l14 >>> 48);
        int n14 = (int)(l14 << 16 >>> 48);
        int n15 = (int)(l14 << 32 >>> 32);
        try {
            if (!(entity instanceof EndCrystalEntity)) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        RenderUtil04 mr2 = new RenderUtil04(n10, ib2, (short)n11, ic2, (short)n12, color);
        EntityRenderer entityRenderer = Mc.H((short)n13, (short)n14, n15).getEntityRenderDispatcher().getRenderer(entity);
        Intrinsics.checkNotNullExpressionValue(entityRenderer, (String)((Object)EspRenderer.a("v", (int)9718, (long)(0x3601E397BD01FEFDL ^ l10))));
        EntityRenderer entityRenderer2 = entityRenderer;
        EndCrystalEntityModel endCrystalEntityModel = ((EndCrystalRendererAccessor)((EndCrystalEntityRenderer)entityRenderer2)).getModel();
        EntityRenderState entityRenderState = ((EndCrystalEntityRenderer)entityRenderer2).getAndUpdateRenderState(entity, ProjectionUtil.A.s(l13));
        Intrinsics.checkNotNullExpressionValue(entityRenderState, (String)((Object)EspRenderer.a("v", (int)7308, (long)(0x25746A198CED479AL ^ l10))));
        EndCrystalEntityRenderState endCrystalEntityRenderState = (EndCrystalEntityRenderState)entityRenderState;
        Camera camera = Mc.H((short)((short)n13), (short)((short)n14), (int)n15).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera);
        Vec3d vec3d = camera.getCameraPos();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)EspRenderer.a("v", (int)12926, (long)(0x41BD02EDA4616974L ^ l10))));
        Vec3d vec3d2 = vec3d;
        double d10 = ((EndCrystalEntity)entity).getX() - vec3d2.x;
        double d11 = ((EndCrystalEntity)entity).getY() - vec3d2.y;
        double d12 = ((EndCrystalEntity)entity).getZ() - vec3d2.z;
        matrixStack.push();
        Camera camera2 = Mc.H((short)((short)n13), (short)((short)n14), (int)n15).gameRenderer.getCamera();
        Intrinsics.checkNotNullExpressionValue(camera2, (String)((Object)EspRenderer.a("v", (int)11886, (long)(0x40DC315F44BE7560L ^ l10))));
        Camera camera3 = camera2;
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(-camera3.getYaw() + 180.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-camera3.getPitch()));
        matrixStack.translate(d10, d11, d12);
        matrixStack.scale(f10, f10, f10);
        matrixStack.scale(WatermarkWidget.0f, WatermarkWidget.0f, WatermarkWidget.0f);
        matrixStack.translate(0.0f, -0.5f, 0.0f);
        endCrystalEntityModel.setAngles(endCrystalEntityRenderState);
        endCrystalEntityModel.render(matrixStack, (VertexConsumer)mr2, (int)EspRenderer.b("d", (int)9131, (long)(0x6E8AEC43B9C11E3AL ^ l10)), 0);
        matrixStack.pop();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EspRenderer.a = KeyCombiner.a(7680854361086086570L, 8798740282846676285L, MethodHandles.lookup().lookupClass()).a(243217383111208L);
                        var20 = EspRenderer.a ^ 39321179134666L;
                        EspRenderer.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", "wWwHub", (long)1552800462550705429L, (long)var20);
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
                        var18_3 = new String[29];
                        var16_4 = 0;
                        var15_5 = "\u00a0\u0016\u00cd22\u009c~\u00c4\b\u00d4\u0014\u0080\u00b8 \u001dk \u00c7\u00c1\u00f0^\u00fc\u0007\u00b9\u00c5\u00dc\u00c6\u00edf\u00da\u00f9u\u001a\u0002\u000ft7\u0083\u00b0,\u0015^\u0017X\u00ee\u009c\u009e@\u009b\u0010\u0000\u00d2\u00fb\u00c95\u00c5~(B3\u0087\u00c1\u00d9\u00dcV& \u00ef\u00fag\u009e\u00bfyi?\u00dbV\u0084=h{\u000eT\u00c9\u009a\u00b0<+\u0014Y\u0080\u009c\u0007{[:+\u00cff(F\u00deFthV\u0017\u0007\u0099\u00f38o\u00df}\u00a0R\u0083\u00a8\r\u0082\u00d5\u0003\u00e1Fi7,Ci\fp\u00fb,G\u0012\u00a6\u008f\u00d7\u009eQ \u00f2l\u00a7\u00eb\u00d3\u0014\u0004\u0097\u00e4.\u00c0\u0098\u0086\u00fc\u00a2\u0093a\u00d7<\u00a6\u00dd\u001d\u0086SY\u00d7p\u00f4\u00bf\u008a\u001d\u0014\u0010\u00a9\u00d2\u0018\u00ee^\u008c\u00bc\u0010D%\b\u00bf\u00b5e\u00b7\u008d\u0018>}\u009e\u00bb\u00a0\u00de\u00a8\u00f7\u00ad\u00c7\u0002\u00f1T\u00e7D[\u00a5\u00f6\u00e2\u00cd.O\u00fd\" sM\u00c1-\u00caN\u00f2\u000eP\u001b\u00c8\u0092\u001d\u00f4#>29\u0091j9\u00e8\u00ac\u00ee\u00ed(\u0098\u0092kt\u0089\u00bc\u0010^\u00170\u0004\u0099\RPC\u00b5\u008a\u00da7\u0011\u0016\u00fa^\u00aa\u0010\u00a9\u00d5P\u008f\u00b7\u009c\u00f1X\u00db\u00cb\u00cfXN_W> [e\t\u0099\u00dc\u00c2\n\u00a2\u00fe\u00e4Z\u00aa\u00d9\u0097\u00cf\u00bd\u001b\u0095\u00e8B\u00d6m\u00deA\u00fd\u001c\u009e\u0083\u00a1\u00c9`\u00e4(\u00bb)\u00aa\u008aV\u000b\u009d\u00ff\u00e9g\u00c9.O\u0090\u00f2\u009e\u00f4F8\u00c6!ag\u00c5\u00f5m~:\u008e\u0099\u00d02\u00df\u001b\u00c7\u00e1\u00ae#\u00df\u00a3\u0010_\u00e6\u00fe7S\u00c0]\u00ceJ\u00bbo\u008b\u009d\u00df\u00ce0\u0010\u00e9\u00bd\u00ff\u0002\u00d91D3\u00da\u00bb\u00b7\u0080\u0099U\tT\u0108M\u00c5\u007f\u0097`\u000b.\u00f8\u001a]\u0012\u00ea\u00e2\u00f1\u009e\u00ea\u0088\u00e0\u00f5\u00aaO^V\u0084\u00e0K\u00b1r\u009e\u009a\u008aOn5\u0095\u00a2!AutoEz\u00a1\u008a\u0017\u008c@\u0088\u00ff\u00ce\u001b\u00d2\u0085\u0005A\u009a'Q\u00bb\u00de\u00e6\u0011'\u00ec|\u00f0\u0016=\b\u008dr\u00f6b\u001f\u0012\u0000.b\u0097>u\u00033y8\u0004\u00ce\u0096|\u00f0\\\u0092\u00de\u00b9I\u0000\u00c5\u00b3'E\u00a3\u00bc\u0001\u0084%\u00c0\u00df\u00b3d$\bYGKEMfhg\u0092A8\u00bct\u00efr($:\u00db|\\\u0098\u00a5\u00e3\u001b\\,\u0099\u00a08\u00dd\u0002\u00a5\u008b\u00a7\u00df\u00d0\u0015p\u00be{gj@7n\u00c7\u00f7\u00a9\u00ce\u0001A\u00c7\u00cc\u00ac\u00ea!Hu\u00a5F\u00e50G\u0099~\u00c3w\u00ad\u00b5+$&Ou\u00c8z\u00b2<b_\u001fp\u00be\u00bcj\u00d3\u00c9\u00b1\u000f\u00dc\u001cT+5\u00d8J\u00fcH\u00f9B\u0081|\u00e0>\u0098\u00fe\u00f3\u00a4\u008f4\u00fa\u00e4&\"[\u00a4\u00c2-\u008bk\u00ec'\u009eaol\u00bd\u001c\u00e8\u0084\u00fd\u0096p\u0007\u008e\u00c8\u00c1\u0013\u00c8\u009f\u0083\u001dvc\u00ca\u0086\u00f5\u00fc\u00a1k\n\u00e2\u008f\u0003E P\u00c0)\u00ed\u00a35\u00e5L~\u00f4\u00fb\u00a2\u00a89\u0016\u00b0\u00bb\u0007\u00f3\u00b8\u00cb\u00df\u0016G\u00a2b\u00dexs\u00d9\u00a4b(\u00bf\u008d-tY\u009c\u00a8\u0097x\u0015lc\u00d0\u00e3\u00fc\b\u00dbl\u00fa%\"x\u0082$:\u0095\u0087Y\u009b\u0016SI\u0083\u001c\u008f\u00cc\u0096\u00dc8\u00ad A\"\u00b0\u001ez\u00eb\u00d9';\u00c2\u00e6\u00dd\u0005\u00b2b\u00c5\u00ad\"\u009b\u00dd\u00de\u00c7 \u00d8\u0016\u0002\u00c6\u00e9Ox]\u00dc\u0010\u00f7\u008f\u00eav\u00af\u00d7\u001e\u009az\u00ed\u00f8\u00ba\u008e&\u0096\u00fc(\u0006\u000e\u009c\u00a3 5G\u00e77\u00d6y\u00f1=Ye\u00a8\u00b8V\u00b0\u00a0 \u0002E\u00a1O\u00d8Q8d\u00c8\u000f2\u00ab\u0088\u0000\u00a6\u00e7w\u0010\f\u00a0\u00b0\u0011\u0087\u0007\u00cb\u00d28x\u00fc\u00b6\u00df\u00d5\u00bf\u00be\u00ca\u00d6\u0010\u00e65b\u00b8!\u0002\u00dd\u00f2\u000beYU\u0096\u00bd\u00d2O@H\u0084jr\u00fb\u0091\u00a0\u00cc\u00cd\u00b6\u00e3\u00bf\u00e0\u001c;WatermarkWidget\u0092\u009c\u0017u\u00be\u0094\u0083\u00e7\u000f\u00f7\u00d3\u00bd\u00aa\u00e0\u00ea-u\u00d6\u009a\u00a2f\u00adP8\u00a8\u00d4\u00e9\u00c6\u00ef\u00efY\u000bVj~\u0000gv\u00c2\u00f1\u009cOt\u0084\u00ae_\u0099\n\u00eb\u0095\u00ac\u0003OP_\u00e8MI\u0018\u00df[#n\u00b7\u00c5/\u0010\u00cd\u0017\u00c4\u00e9\u0093C_\u00b8{O\u00e5k\u00e9\u00ae\u00e1_;\u0014Fh\u00f4\u00a0\u0006\u00e9V\u00cf\u0002\u0096kNLcvh\u0001\u00eb\u001b\u001e\u0080\u0019\u00ad\u0085\u00b1 \u00fd\u00e9\u0019\u00dd\u0013\u0017d\u00d7\u00f1\u0094#R\u00183i\u0097\u0080E\u009c\u0083\u0082l+k\u000f\u00e0\u0099\u00a5\u0013\u00df4\u009b\u0018`\u00e60\u0001\u0093Rx\u001a\u0093o\u00ad(8\u00d6\u00e7/\u008b\u00e0\u008f\u0087D\u00dc\u00cd\u00870\u00f4KT\u00e7\u00c6I\u00e9]}+Ja\u0080b=\u000e^\u00ca\u00c6BE\u00c5\u00bc\u00ef\u0002\u001b\u0092)\u00eb\u00fd\u00c7\u00c4C\u0080\u00a8\u0096\u00e2&p\u00f0z\u0011t\u00b4\u0018\u00a3\u00fb\u00c2\u0010\u0017\u0082\u0006@#\u00a8r\u007f\nka{XEV#\u0018U\u00d6\u00edp,Q\u00aa\u00ad#\u00d0\u00ede\u00ea\u008b\u00ae\rKO]S\u00d1\u00b1C\u0094";
                        var17_6 = "\u00a0\u0016\u00cd22\u009c~\u00c4\b\u00d4\u0014\u0080\u00b8 \u001dk \u00c7\u00c1\u00f0^\u00fc\u0007\u00b9\u00c5\u00dc\u00c6\u00edf\u00da\u00f9u\u001a\u0002\u000ft7\u0083\u00b0,\u0015^\u0017X\u00ee\u009c\u009e@\u009b\u0010\u0000\u00d2\u00fb\u00c95\u00c5~(B3\u0087\u00c1\u00d9\u00dcV& \u00ef\u00fag\u009e\u00bfyi?\u00dbV\u0084=h{\u000eT\u00c9\u009a\u00b0<+\u0014Y\u0080\u009c\u0007{[:+\u00cff(F\u00deFthV\u0017\u0007\u0099\u00f38o\u00df}\u00a0R\u0083\u00a8\r\u0082\u00d5\u0003\u00e1Fi7,Ci\fp\u00fb,G\u0012\u00a6\u008f\u00d7\u009eQ \u00f2l\u00a7\u00eb\u00d3\u0014\u0004\u0097\u00e4.\u00c0\u0098\u0086\u00fc\u00a2\u0093a\u00d7<\u00a6\u00dd\u001d\u0086SY\u00d7p\u00f4\u00bf\u008a\u001d\u0014\u0010\u00a9\u00d2\u0018\u00ee^\u008c\u00bc\u0010D%\b\u00bf\u00b5e\u00b7\u008d\u0018>}\u009e\u00bb\u00a0\u00de\u00a8\u00f7\u00ad\u00c7\u0002\u00f1T\u00e7D[\u00a5\u00f6\u00e2\u00cd.O\u00fd\" sM\u00c1-\u00caN\u00f2\u000eP\u001b\u00c8\u0092\u001d\u00f4#>29\u0091j9\u00e8\u00ac\u00ee\u00ed(\u0098\u0092kt\u0089\u00bc\u0010^\u00170\u0004\u0099\RPC\u00b5\u008a\u00da7\u0011\u0016\u00fa^\u00aa\u0010\u00a9\u00d5P\u008f\u00b7\u009c\u00f1X\u00db\u00cb\u00cfXN_W> [e\t\u0099\u00dc\u00c2\n\u00a2\u00fe\u00e4Z\u00aa\u00d9\u0097\u00cf\u00bd\u001b\u0095\u00e8B\u00d6m\u00deA\u00fd\u001c\u009e\u0083\u00a1\u00c9`\u00e4(\u00bb)\u00aa\u008aV\u000b\u009d\u00ff\u00e9g\u00c9.O\u0090\u00f2\u009e\u00f4F8\u00c6!ag\u00c5\u00f5m~:\u008e\u0099\u00d02\u00df\u001b\u00c7\u00e1\u00ae#\u00df\u00a3\u0010_\u00e6\u00fe7S\u00c0]\u00ceJ\u00bbo\u008b\u009d\u00df\u00ce0\u0010\u00e9\u00bd\u00ff\u0002\u00d91D3\u00da\u00bb\u00b7\u0080\u0099U\tT\u0108M\u00c5\u007f\u0097`\u000b.\u00f8\u001a]\u0012\u00ea\u00e2\u00f1\u009e\u00ea\u0088\u00e0\u00f5\u00aaO^V\u0084\u00e0K\u00b1r\u009e\u009a\u008aOn5\u0095\u00a2!AutoEz\u00a1\u008a\u0017\u008c@\u0088\u00ff\u00ce\u001b\u00d2\u0085\u0005A\u009a'Q\u00bb\u00de\u00e6\u0011'\u00ec|\u00f0\u0016=\b\u008dr\u00f6b\u001f\u0012\u0000.b\u0097>u\u00033y8\u0004\u00ce\u0096|\u00f0\\\u0092\u00de\u00b9I\u0000\u00c5\u00b3'E\u00a3\u00bc\u0001\u0084%\u00c0\u00df\u00b3d$\bYGKEMfhg\u0092A8\u00bct\u00efr($:\u00db|\\\u0098\u00a5\u00e3\u001b\\,\u0099\u00a08\u00dd\u0002\u00a5\u008b\u00a7\u00df\u00d0\u0015p\u00be{gj@7n\u00c7\u00f7\u00a9\u00ce\u0001A\u00c7\u00cc\u00ac\u00ea!Hu\u00a5F\u00e50G\u0099~\u00c3w\u00ad\u00b5+$&Ou\u00c8z\u00b2<b_\u001fp\u00be\u00bcj\u00d3\u00c9\u00b1\u000f\u00dc\u001cT+5\u00d8J\u00fcH\u00f9B\u0081|\u00e0>\u0098\u00fe\u00f3\u00a4\u008f4\u00fa\u00e4&\"[\u00a4\u00c2-\u008bk\u00ec'\u009eaol\u00bd\u001c\u00e8\u0084\u00fd\u0096p\u0007\u008e\u00c8\u00c1\u0013\u00c8\u009f\u0083\u001dvc\u00ca\u0086\u00f5\u00fc\u00a1k\n\u00e2\u008f\u0003E P\u00c0)\u00ed\u00a35\u00e5L~\u00f4\u00fb\u00a2\u00a89\u0016\u00b0\u00bb\u0007\u00f3\u00b8\u00cb\u00df\u0016G\u00a2b\u00dexs\u00d9\u00a4b(\u00bf\u008d-tY\u009c\u00a8\u0097x\u0015lc\u00d0\u00e3\u00fc\b\u00dbl\u00fa%\"x\u0082$:\u0095\u0087Y\u009b\u0016SI\u0083\u001c\u008f\u00cc\u0096\u00dc8\u00ad A\"\u00b0\u001ez\u00eb\u00d9';\u00c2\u00e6\u00dd\u0005\u00b2b\u00c5\u00ad\"\u009b\u00dd\u00de\u00c7 \u00d8\u0016\u0002\u00c6\u00e9Ox]\u00dc\u0010\u00f7\u008f\u00eav\u00af\u00d7\u001e\u009az\u00ed\u00f8\u00ba\u008e&\u0096\u00fc(\u0006\u000e\u009c\u00a3 5G\u00e77\u00d6y\u00f1=Ye\u00a8\u00b8V\u00b0\u00a0 \u0002E\u00a1O\u00d8Q8d\u00c8\u000f2\u00ab\u0088\u0000\u00a6\u00e7w\u0010\f\u00a0\u00b0\u0011\u0087\u0007\u00cb\u00d28x\u00fc\u00b6\u00df\u00d5\u00bf\u00be\u00ca\u00d6\u0010\u00e65b\u00b8!\u0002\u00dd\u00f2\u000beYU\u0096\u00bd\u00d2O@H\u0084jr\u00fb\u0091\u00a0\u00cc\u00cd\u00b6\u00e3\u00bf\u00e0\u001c;WatermarkWidget\u0092\u009c\u0017u\u00be\u0094\u0083\u00e7\u000f\u00f7\u00d3\u00bd\u00aa\u00e0\u00ea-u\u00d6\u009a\u00a2f\u00adP8\u00a8\u00d4\u00e9\u00c6\u00ef\u00efY\u000bVj~\u0000gv\u00c2\u00f1\u009cOt\u0084\u00ae_\u0099\n\u00eb\u0095\u00ac\u0003OP_\u00e8MI\u0018\u00df[#n\u00b7\u00c5/\u0010\u00cd\u0017\u00c4\u00e9\u0093C_\u00b8{O\u00e5k\u00e9\u00ae\u00e1_;\u0014Fh\u00f4\u00a0\u0006\u00e9V\u00cf\u0002\u0096kNLcvh\u0001\u00eb\u001b\u001e\u0080\u0019\u00ad\u0085\u00b1 \u00fd\u00e9\u0019\u00dd\u0013\u0017d\u00d7\u00f1\u0094#R\u00183i\u0097\u0080E\u009c\u0083\u0082l+k\u000f\u00e0\u0099\u00a5\u0013\u00df4\u009b\u0018`\u00e60\u0001\u0093Rx\u001a\u0093o\u00ad(8\u00d6\u00e7/\u008b\u00e0\u008f\u0087D\u00dc\u00cd\u00870\u00f4KT\u00e7\u00c6I\u00e9]}+Ja\u0080b=\u000e^\u00ca\u00c6BE\u00c5\u00bc\u00ef\u0002\u001b\u0092)\u00eb\u00fd\u00c7\u00c4C\u0080\u00a8\u0096\u00e2&p\u00f0z\u0011t\u00b4\u0018\u00a3\u00fb\u00c2\u0010\u0017\u0082\u0006@#\u00a8r\u007f\nka{XEV#\u0018U\u00d6\u00edp,Q\u00aa\u00ad#\u00d0\u00ede\u00ea\u008b\u00ae\rKO]S\u00d1\u00b1C\u0094".length();
                        var14_7 = 16;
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
                            var18_3[var16_4++] = EspRenderer.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u007f\u00c0W\u008c\u000b\u00ff\u008eg\u00dc\u0099\u00b2N\u007fY\u0002\u00af\u00f9\u00ca\u00d9\u0005\u00bb\u00e3\u00dak\u008e\u009a\u0084\u00fb\f5_ZsDC\u00e4\u0010^\u0081\u00ec$\u00d1L\u0019+\u00e9\u00be\u007f\u008e\u0082\u00ba3\u00e1?\u007f\u00f1\u00102\u00bf~\u00e3\u00d7\u00cbT:*<V\u0084\u00fe\u009f\u00ad\u000e";
                            var17_6 = "\u007f\u00c0W\u008c\u000b\u00ff\u008eg\u00dc\u0099\u00b2N\u007fY\u0002\u00af\u00f9\u00ca\u00d9\u0005\u00bb\u00e3\u00dak\u008e\u009a\u0084\u00fb\f5_ZsDC\u00e4\u0010^\u0081\u00ec$\u00d1L\u0019+\u00e9\u00be\u007f\u008e\u0082\u00ba3\u00e1?\u007f\u00f1\u00102\u00bf~\u00e3\u00d7\u00cbT:*<V\u0084\u00fe\u009f\u00ad\u000e".length();
                            var14_7 = 56;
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
                            var18_3[var16_4++] = EspRenderer.a(var19_9).intern();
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
                EspRenderer.b = var18_3;
                EspRenderer.c = new String[29];
                EspRenderer.g = new HashMap<K, V>(13);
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
                var6_12 = new long[11];
                var3_13 = 0;
                var4_14 = "\u00c6\u00fd&\u00ad\u0097X_\u00c5\u00cd\u001f2O\u008d+r\u0003p\u0010Vh]D\u0092 \u001c\u00fa\u0096n'\u00e9EN\u001b\u00c6f\u00ff\u00ba\u00d2J|\u00fd(\u0094o\u0099+\u00d5\r\u00beP\u00d6\u00dd~B=q\u0086\u00cc\tV\u00b4\u00b6\u0002\u00a1i\u00f8\u0013\u00f3\u00df\u00c0&`";
                var5_15 = "\u00c6\u00fd&\u00ad\u0097X_\u00c5\u00cd\u001f2O\u008d+r\u0003p\u0010Vh]D\u0092 \u001c\u00fa\u0096n'\u00e9EN\u001b\u00c6f\u00ff\u00ba\u00d2J|\u00fd(\u0094o\u0099+\u00d5\r\u00beP\u00d6\u00dd~B=q\u0086\u00cc\tV\u00b4\u00b6\u0002\u00a1i\u00f8\u0013\u00f3\u00df\u00c0&`".length();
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
                    var4_14 = "\u00b0jXM\u0018\u001f\u00d5t\u00b3\u00f2\u00169\u00f9FF\u00cd";
                    var5_15 = "\u00b0jXM\u0018\u001f\u00d5t\u00b3\u00f2\u00169\u00f9FF\u00cd".length();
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
        EspRenderer.e = var6_12;
        EspRenderer.f = new Integer[11];
        EspRenderer.B = new EspRenderer();
    }

    public static void z(String string) {
        l = string;
    }

    public static String p() {
        return l;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4F6A;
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
                throw new RuntimeException("su/catlean/EspRenderer", exception);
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
            EspRenderer.c[n11] = EspRenderer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = EspRenderer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/EspRenderer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x29E4;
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
                throw new RuntimeException("su/catlean/EspRenderer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EspRenderer.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EspRenderer.b(n10, l10);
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
            throw new RuntimeException("su/catlean/EspRenderer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EspRenderer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EspRenderer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

