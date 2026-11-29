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
import com.mojang.blaze3d.systems.RenderSystem;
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
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Math;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionfc;
import org.joml.Vector4d;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL32C;
import su.catlean.ReflectionUtil01;
import su.catlean.RenderTargets;
import su.catlean.api.event.GofraState;
import su.catlean.api.event.events.render.FrustrumEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.ClickGuiScreen;
import su.catlean.ReflectionUtil50;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.RenderShapeBatch;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.LogoutSpots;
import su.catlean.RenderUtil06;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ShaderManager;
import su.catlean.ReflectionUtil156;
import su.catlean.ColorPalette;

public final class ProjectionUtil {
    @NotNull
    public static final ProjectionUtil A;
    @NotNull
    private static Matrix4f z;
    @NotNull
    private static Frustum M;
    private static float p;
    private static float J;
    private static float V;
    private static boolean X;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private ProjectionUtil() {
    }

    @NotNull
    public final Matrix4f V() {
        return z;
    }

    public final void y(long a10, @NotNull Matrix4f matrix4f) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(matrix4f, (String)((Object)ProjectionUtil.a("e", (int)21126, (long)(0x1C108F8C093BF897L ^ a10))));
        z = matrix4f;
    }

    @NotNull
    public final Frustum p() {
        return M;
    }

    public final void R(@NotNull Frustum frustum, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(frustum, (String)((Object)ProjectionUtil.a("e", (int)32427, (long)(0x5E54777FD9EA224FL ^ a10))));
        M = frustum;
    }

    public final float r() {
        return p;
    }

    public final void T(float f10) {
        p = f10;
    }

    public final float h() {
        return J;
    }

    public final void J(float f10) {
        J = f10;
    }

    public final float f() {
        return V;
    }

    public final void u(float f10) {
        V = f10;
    }

    @Flow
    private final void G(FrustrumEvent frustrumEvent) {
        M = frustrumEvent.getFrustrum();
    }

    @Flow(priority=20)
    private final void U(Render3DEvent render3DEvent) {
        block10: {
            int n10;
            int n11;
            int n12;
            int n13;
            long l10;
            block11: {
                CallSite callSite;
                block9: {
                    long l11 = l10 = a ^ 0x2BCD13C4A4F3L;
                    long l12 = l11 ^ 0x25A579C52A95L;
                    long l13 = l11 ^ 0x16C8A3B17B6AL;
                    n13 = (int)(l13 >>> 48);
                    n12 = (int)(l13 << 16 >>> 48);
                    n11 = (int)(l13 << 32 >>> 32);
                    Camera camera = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).gameRenderer.getCamera();
                    long cfr_ignored_0 = 0x334E2FDCE929119AL ^ l10;
                    Intrinsics.checkNotNullExpressionValue(camera, "getMainCamera(...)");
                    Camera camera2 = camera;
                    p = Math.toRadians((float)camera2.getYaw());
                    J = Math.toRadians((float)(camera2.getYaw() + 180.0f));
                    CallSite callSite2 = ReflectionInterop.a("A", (long)669243615185660625L, (long)l10);
                    V = Math.toRadians((float)camera2.getPitch());
                    GofraState.INSTANCE.setModifyBuffer(false);
                    RenderUtil.E.n().set((Matrix4fc)RenderSystem.getModelViewMatrix());
                    callSite = callSite2;
                    try {
                        try {
                            RenderUtil.E.a().set((Matrix4fc)render3DEvent.getStack().peek().getPositionMatrix());
                            long cfr_ignoredFixall = 0x4975F9E977DD0742L ^ l10;
                            n10 = 2978;
                            if (callSite != null) break block9;
                            GL32C.glGetIntegerv((int)n10, (int[])RenderUtil.E.c());
                            z = render3DEvent.getProjection();
                            ColorPalette.I.x(l12);
                            if (RenderShapeBatch.M.r() != null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = ClickGuiScreen.D.B() ? 1 : 0;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (callSite != null) break block11;
                    if (n10 == 0) break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = GLFW.glfwGetPlatform();
            }
            try {
                long cfr_ignored_2 = 0x23622D66CB326EC7L ^ l10;
                if (n10 != 393219) {
                    long cfr_ignored_3 = 0x35A72917B99BE313L ^ l10;
                    GLFW.glfwSetCursor((long)Mc.H((short)n13, (short)n12, n11).getWindow().getHandle(), (long)GLFW.glfwCreateStandardCursor((int)221185));
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    public final void L(@NotNull String text, @NotNull Vec3d pos, @NotNull Color color, int a10, float offX, long a11, float offY, boolean shadow, @NotNull LambdaFn10 font) {
        long l10;
        long l11 = l10 = ((long)a10 << 32 | a11 << 32 >>> 32) ^ a;
        long l12 = l11 ^ 0x7DADDF25C802L;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x1AC5DC920453L;
        int n13 = (int)(l13 >>> 48);
        int n14 = (int)(l13 << 16 >>> 48);
        int n15 = (int)(l13 << 32 >>> 32);
        long l14 = l11 ^ 0x44EFAA16E51FL;
        long l15 = l11 ^ 0x2E407EEF5CFFL;
        long l16 = l11 ^ 0x1D9A760FB92L;
        long l17 = l11 ^ 0x69A37A2170B3L;
        Intrinsics.checkNotNullParameter(text, (String)((Object)ProjectionUtil.a("e", (int)22282, (long)(0x2D463A8A61A969B8L ^ l10))));
        Intrinsics.checkNotNullParameter(pos, (String)((Object)ProjectionUtil.a("e", (int)28003, (long)(0x5C994578840BD3D2L ^ l10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)ProjectionUtil.a("e", (int)24625, (long)(0xA59873A0F815EBDL ^ l10))));
        Intrinsics.checkNotNullParameter(font, (String)((Object)ProjectionUtil.a("e", (int)11885, (long)(0x4D2E45A4779890EBL ^ l10))));
        Vector4d vector4d = RenderUtil.E.j(n10, (short)n11, (short)n12, pos);
        if (vector4d != null) {
            Matrix3x2fStack matrix3x2fStack = new Matrix3x2fStack((int)ProjectionUtil.b("g", (int)4100, (long)(0x2F787DF5457D027BL ^ l10)));
            try {
                matrix3x2fStack.translate((float)vector4d.x, (float)vector4d.y);
                Entity entity = Mc.H((short)n13, (short)n14, n15).getCameraEntity();
                Intrinsics.checkNotNull(entity);
                matrix3x2fStack.scale(1.0f - ((Number)RangesKt.coerceIn((Comparable)Float.valueOf((float)LogoutSpots.l.W(l16, entity).distanceTo(pos)), RangesKt.rangeTo(1.0f, 10.0f))).floatValue() / 10.0f);
                if (a10 > 0 && shadow) {
                    Color color2 = Color.BLACK;
                    Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)ProjectionUtil.a("e", (int)20172, (long)(0xE8059D860687073L ^ l10))));
                    font.q(matrix3x2fStack, l15, text, offX + 1.0f, offY + 1.0f, RenderUtil.E.e(l14, color2, RenderUtil.E.D(l17, color)));
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            font.q(matrix3x2fStack, l15, text, offX, offY, color);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static void Q(ProjectionUtil var0, String var1Fixall, Vec3d var2_2, int var3_3, Color var4_4, float var5_5, char var6_6, float var7_7, short var8_8, boolean var9_9, LambdaFn10 var10_10, int var11_11, Object var12_12) {
        block12: {
            block13: {
                block10: {
                    block11: {
                        block8: {
                            block9: {
                                EnumHolder135 = var13_13 = ((long)var3_3 << 32 | (long)var6_6 << 48 >>> 32 | (long)var8_8 << 48 >>> 48) ^ ProjectionUtil.a;
                                Proxy = EnumHolder135 ^ 7433895596402L;
                                var15_14 = (int)(Proxy >>> 32);
                                var16_15 = Proxy << 32 >>> 32;
                                var18_16 = EnumHolder135 ^ 106542883982331L;
                                var20_17 = ReflectionInterop.a("A", (long)739369917443205594L, (long)var13_13);
                                try {
                                    ShaderManager = var11_11 & ProjectionUtil.b("g", (int)25251, (long)(5542157120212143343L ^ var13_13));
                                    if (var20_17 != null) break block8;
                                    if (ShaderManager == 0) break block9;
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                                var5_5 = 0.0f;
                            }
                            ShaderManager = var11_11 & ProjectionUtil.b("g", (int)27227, (long)(6955508338735023118L ^ var13_13));
                        }
                        try {
                            ReflectionUtil156 = var20_17;
                            if (var8_8 < 0) {
                                if (ReflectionUtil156 != null) break block10;
                                if (ShaderManager == 0) break block11;
                            }
                            ** GOTO lbl39
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                        var7_7 = 0.0f;
                    }
                    ShaderManager = var11_11 & ProjectionUtil.b("g", (int)19608, (long)(583008176907985630L ^ var13_13));
                }
                try {
                    ReflectionUtil156 = var20_17;
lbl39:
                    // WatermarkWidget sources

                    if (ReflectionUtil156 != null) break block12;
                    if (ShaderManager == 0) break block13;
                }
                catch (NumberFormatException EnumHolder137) {
                    throw new NumberFormatException();
                }
                var9_9 = false;
            }
            ShaderManager = var11_11 & ProjectionUtil.b("g", (int)20853, (long)(3476770235104050978L ^ var13_13));
        }
        if (ShaderManager != 0) {
            var10_10 = ReflectionUtil61.Y(var18_16);
        }
        var0.L(var1Fixall, var2_2, var4_4, var15_14, var5_5, var16_15, var7_7, var9_9, var10_10);
    }

    public final float s(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x471FDAE7CA4CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return Mc.H((short)n10, (short)n11, n12).getRenderTickCounter().getTickProgress(true);
    }

    public final boolean N(@NotNull Box box, @NotNull Color color, @NotNull Color color2, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x7EAA8D97A456L;
        Intrinsics.checkNotNullParameter(box, (String)((Object)ProjectionUtil.a("e", (int)2797, (long)(0x446E92A623963A76L ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)ProjectionUtil.a("e", (int)24625, (long)(0xA59ADC7589CD0A3L ^ a10))));
        Intrinsics.checkNotNullParameter(color2, (String)((Object)ProjectionUtil.a("e", (int)31124, (long)(0x5BD5E12C3B8C491FL ^ a10))));
        return RenderTargets.w.J().add(new ReflectionUtil50(box, color, color2, l10));
    }

    public static boolean I(ProjectionUtil q12, long l10, Box box, Color color, Color color2, int n10, Object object) {
        boolean bl2;
        block2: {
            long l11;
            block3: {
                l11 = (l10 = a ^ l10) ^ 0x242C36064FE2L;
                CallSite callSite = ReflectionInterop.a("A", (long)1931143836510255444L, (long)l10);
                try {
                    bl2 = n10 & 4;
                    if (callSite != null) break block2;
                    if (!bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                color2 = color;
            }
            bl2 = q12.N(box, color, color2, l11);
        }
        return bl2;
    }

    public final boolean Z(@NotNull Box box, long a10, @NotNull Color color, @NotNull Color color2) {
        long l10 = (a10 = a ^ a10) ^ 0x63A3EB49FE9CL;
        Intrinsics.checkNotNullParameter(box, (String)((Object)ProjectionUtil.a("e", (int)2797, (long)(0x446E8FAF454860BCL ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)ProjectionUtil.a("e", (int)24625, (long)(0xA59B0CE3E428A69L ^ a10))));
        Intrinsics.checkNotNullParameter(color2, (String)((Object)ProjectionUtil.a("e", (int)31124, (long)(0x5BD5FC255D5213D5L ^ a10))));
        return RenderTargets.w.m().add(new ReflectionUtil50(box, color, color2, l10));
    }

    public static boolean Y(ProjectionUtil q12, Box box, Color color, Color color2, int n10, Object object, long l10) {
        boolean bl2;
        block2: {
            long l11;
            block3: {
                l11 = (l10 = a ^ l10) ^ 0x3794383BE680L;
                CallSite callSite = ReflectionInterop.a("A", (long)-1628962042746303748L, (long)l10);
                try {
                    bl2 = n10 & 4;
                    if (callSite != null) break block2;
                    if (!bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                color2 = color;
            }
            bl2 = q12.Z(box, l11, color, color2);
        }
        return bl2;
    }

    public final boolean K(long a10, @NotNull Box box, @NotNull Color color, @NotNull Color color2) {
        long l10 = (a10 = a ^ a10) ^ 0x27C9F8CAE0F1L;
        Intrinsics.checkNotNullParameter(box, (String)((Object)ProjectionUtil.a("e", (int)27727, (long)(0x59C3E3744C7A184FL ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)ProjectionUtil.a("e", (int)17620, (long)(0x15EF36CAC62030FAL ^ a10))));
        Intrinsics.checkNotNullParameter(color2, (String)((Object)ProjectionUtil.a("e", (int)8646, (long)(0x1341C025E9F155E6L ^ a10))));
        return RenderTargets.w.k().add(new ReflectionUtil50(box, color, color2, l10));
    }

    public static boolean B(ProjectionUtil q12, Box box, Color color, Color color2, int n10, Object object, long l10) {
        boolean bl2;
        block2: {
            long l11;
            block3: {
                l11 = (l10 = a ^ l10) ^ 0x13D8496F8822L;
                CallSite callSite = ReflectionInterop.a("A", (long)-7373620188373812685L, (long)l10);
                try {
                    bl2 = n10 & 4;
                    if (callSite != null) break block2;
                    if (!bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                color2 = color;
            }
            bl2 = q12.K(l11, box, color, color2);
        }
        return bl2;
    }

    public final boolean A(long a10, @NotNull Box box, @NotNull Direction side, @NotNull Color color) {
        long l10 = (a10 = a ^ a10) ^ 0x4AC9F9665636L;
        Intrinsics.checkNotNullParameter(box, (String)((Object)ProjectionUtil.a("e", (int)2797, (long)(0x446EC505794B1E53L ^ a10))));
        Intrinsics.checkNotNullParameter(side, (String)((Object)ProjectionUtil.a("e", (int)30565, (long)(0x5A608C252855E3CFL ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)ProjectionUtil.a("e", (int)24625, (long)(0xA59FA640241F486L ^ a10))));
        return RenderTargets.w.p().add(new ReflectionUtil01(box, color, side, l10));
    }

    public final boolean y(long a10, @NotNull Box box, @NotNull Direction side, @NotNull Color color) {
        long l10 = (a10 = a ^ a10) ^ 0x46259277069BL;
        Intrinsics.checkNotNullParameter(box, (String)((Object)ProjectionUtil.a("e", (int)2797, (long)(0x446EC9E9125A4EFEL ^ a10))));
        Intrinsics.checkNotNullParameter(side, (String)((Object)ProjectionUtil.a("e", (int)7469, (long)(0x65EE7B0222ABD921L ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)ProjectionUtil.a("e", (int)24625, (long)(0xA59F6886950A42BL ^ a10))));
        return RenderTargets.w.t().add(new ReflectionUtil01(box, color, side, l10));
    }

    public final boolean I(@NotNull Vec3d start, @NotNull Vec3d end, @NotNull Color startColor, @NotNull Color endColor, boolean ignoreFrustrum, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x7AAAC2169A20L;
        Intrinsics.checkNotNullParameter(start, (String)((Object)ProjectionUtil.a("e", (int)22910, (long)(0x539D322461D3E9E6L ^ a10))));
        Intrinsics.checkNotNullParameter(end, (String)((Object)ProjectionUtil.a("e", (int)32433, (long)(0x68B6F5B57949CE04L ^ a10))));
        Intrinsics.checkNotNullParameter(startColor, (String)((Object)ProjectionUtil.a("e", (int)25464, (long)(0x4A4ED8553E7153ECL ^ a10))));
        Intrinsics.checkNotNullParameter(endColor, (String)((Object)ProjectionUtil.a("e", (int)26146, (long)(0x3A484C61DD1ED693L ^ a10))));
        return RenderTargets.w.B().add(new ReflectionUtil156(start, end, startColor, endColor, l10, ignoreFrustrum));
    }

    public static boolean P(ProjectionUtil q12, short s10, int n10, Vec3d vec3d, Vec3d vec3d2, Color color, Color color2, boolean bl2, short s11, int n11, Object object) {
        int n12;
        block6: {
            long l10;
            block7: {
                CallSite callSite;
                block4: {
                    long l11;
                    block5: {
                        l11 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ a;
                        l10 = l11 ^ 0x43B98C1B525EL;
                        callSite = ReflectionInterop.a("A", (long)-8697061944900164395L, (long)l11);
                        try {
                            n12 = n11 & ProjectionUtil.b("g", (int)4100, (long)(0x2F780440EDA0F346L ^ l11));
                            if (callSite != null) break block4;
                            if (n12 == 0) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        color2 = color;
                    }
                    n12 = n11 & ProjectionUtil.b("g", (int)27949, (long)(0x500514E8E6670E68L ^ l11));
                }
                try {
                    if (callSite != null) break block6;
                    if (n12 == 0) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = false;
            }
            n12 = q12.I(vec3d, vec3d2, color, color2, bl2, l10) ? 1 : 0;
        }
        return n12 != 0;
    }

    public final boolean b(@NotNull Vec3d start, @NotNull Vec3d end, @NotNull Color startColor, long a10, @NotNull Color endColor) {
        long l10 = (a10 = a ^ a10) ^ 0xB264FE37759L;
        int n10 = (int)(l10 >>> 48);
        long l11 = l10 << 16 >>> 16;
        Intrinsics.checkNotNullParameter(start, (String)((Object)ProjectionUtil.a("e", (int)20199, (long)(0x5229FEC83B73724BL ^ a10))));
        Intrinsics.checkNotNullParameter(end, (String)((Object)ProjectionUtil.a("e", (int)31159, (long)(0x48A0D2498C5DC50BL ^ a10))));
        Intrinsics.checkNotNullParameter(startColor, (String)((Object)ProjectionUtil.a("e", (int)11478, (long)(0xDEAEF3A75609060L ^ a10))));
        Intrinsics.checkNotNullParameter(endColor, (String)((Object)ProjectionUtil.a("e", (int)23830, (long)(0x74A4949A860CE18BL ^ a10))));
        return RenderTargets.w.M().add(new ReflectionUtil156(start, (char)n10, end, startColor, l11, endColor, false, (int)ProjectionUtil.b("g", (int)27949, (long)(0x500557128F9FFD7DL ^ a10)), null));
    }

    public static boolean u(ProjectionUtil q12, long l10, Vec3d vec3d, Vec3d vec3d2, Color color, Color color2, int n10, Object object) {
        boolean bl2;
        block2: {
            long l11;
            block3: {
                l11 = (l10 = a ^ l10) ^ 0x432216D81E8L;
                CallSite callSite = ReflectionInterop.a("A", (long)6408901249083882344L, (long)l10);
                try {
                    bl2 = n10 & ProjectionUtil.b("g", (int)4100, (long)(0x2F782DC7653B2CFBL ^ l10));
                    if (callSite != null) break block2;
                    if (!bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                color2 = color;
            }
            bl2 = q12.b(vec3d, vec3d2, color, l11, color2);
        }
        return bl2;
    }

    @NotNull
    public final Box X(@NotNull Box from, long a10, @NotNull Box to2, float delta) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(from, (String)((Object)ProjectionUtil.a("e", (int)4091, (long)(0x54A9ED30203DF2EL ^ a10))));
        Intrinsics.checkNotNullParameter(to2, (String)((Object)ProjectionUtil.a("e", (int)27121, (long)(0x42FBF5D2B5EC3930L ^ a10))));
        return new Box(RenderUtil.E.u(from.minX, to2.minX, delta), RenderUtil.E.u(from.minY, to2.minY, delta), RenderUtil.E.u(from.minZ, to2.minZ, delta), RenderUtil.E.u(from.maxX, to2.maxX, delta), RenderUtil.E.u(from.maxY, to2.maxY, delta), RenderUtil.E.u(from.maxZ, to2.maxZ, delta));
    }

    public static Box c(ProjectionUtil q12, Box box, Box box2, float f10, long l10, int n10, Object object) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x49D66DD71361L;
        long l13 = l11 ^ 0x533E40DF3323L;
        if ((n10 & 4) != 0) {
            f10 = q12.s(l12);
        }
        return q12.X(box, l13, box2, f10);
    }

    @NotNull
    public final Vec3d J(@NotNull Vec3d from, @NotNull Vec3d to2, float delta, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(from, (String)((Object)ProjectionUtil.a("e", (int)19037, (long)(0x1C9A5C7B9AA7D0F4L ^ a10))));
        Intrinsics.checkNotNullParameter(to2, (String)((Object)ProjectionUtil.a("e", (int)12942, (long)(0x6CD274FB346AA834L ^ a10))));
        return new Vec3d(RenderUtil.E.s(from.x, to2.x, delta), RenderUtil.E.s(from.y, to2.y, delta), RenderUtil.E.s(from.z, to2.z, delta));
    }

    public static Vec3d Z(ProjectionUtil q12, Vec3d vec3d, long l10, Vec3d vec3d2, float f10, int n10, Object object) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x53DB64EDDD13L;
        long l13 = l11 ^ 0x4351CA823726L;
        if ((n10 & 4) != 0) {
            f10 = q12.s(l12);
        }
        return q12.J(vec3d, vec3d2, f10, l13);
    }

    private final Box x(Entity entity, long l10) {
        long l11 = (l10 = a ^ l10) ^ 0xC209C2F65B8L;
        double d10 = RenderUtil.E.w(entity.lastX, l11, entity.getX());
        double d11 = RenderUtil.E.w(entity.lastY, l11, entity.getY());
        double d12 = RenderUtil.E.w(entity.lastZ, l11, entity.getZ());
        Box box = entity.getBoundingBox();
        boolean bl2 = false;
        return new Box(box.minX - entity.getX() + d10 - 0.05, box.minY - entity.getY() + d11, box.minZ - entity.getZ() + d12 - 0.05, box.maxX - entity.getX() + d10 + 0.05, box.maxY - entity.getY() + d11 + 0.15, box.maxZ - entity.getZ() + d12 + 0.05);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void c(@NotNull Identifier texture, @NotNull Vec3d pos, float yaw, int a, float pitch, float roll, float scale, @NotNull Color color, boolean altBlend, @Nullable PolygonRenderPass polygon, short a, float uStart, char a, float vStart, float uEnd, float vEnd, boolean altRtotate) {
        block34: {
            block32: {
                block27: {
                    block28: {
                        block29: {
                            block30: {
                                block25: {
                                    EnumHolder135 = var18_18 = ((long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48) ^ ProjectionUtil.a;
                                    Proxy = EnumHolder135 ^ 123333557707550L;
                                    var20_19 = (int)(Proxy >>> 32);
                                    var21_20 = (int)(Proxy << 32 >>> 48);
                                    var22_21 = (int)(Proxy << 48 >>> 48);
                                    var23_22 = EnumHolder135 ^ 86522244715622L;
                                    var25_23 = EnumHolder135 ^ 98010219241630L;
                                    ShaderManager = EnumHolder135 ^ 71241419505742L;
                                    var27_24 = (int)(ShaderManager >>> 48);
                                    var28_25 = (int)(ShaderManager << 16 >>> 48);
                                    var29_26 = (int)(ShaderManager << 32 >>> 32);
                                    Internal36 = EnumHolder135 ^ 126987689103811L;
                                    var30_27 = (int)(Internal36 >>> 32);
                                    var31_28 = (int)(Internal36 << 32 >>> 48);
                                    var32_29 = (int)(Internal36 << 48 >>> 48);
                                    var33_30 = EnumHolder135 ^ 83587937229723L;
                                    var35_31 = EnumHolder135 ^ 41122768925624L;
                                    ReflectionUtil156 = ReflectionInterop.a("A", (long)-5589539407005265419L, (long)var18_18);
                                    Intrinsics.checkNotNullParameter(texture, (String)ProjectionUtil.a("e", (int)3125, (long)(3081481667669391014L ^ var18_18)));
                                    Intrinsics.checkNotNullParameter(pos, (String)ProjectionUtil.a("e", (int)613, (long)(7039044542259656896L ^ var18_18)));
                                    Intrinsics.checkNotNullParameter(color, (String)ProjectionUtil.a("e", (int)24625, (long)(745870432952097440L ^ var18_18)));
                                    var38_32 = polygon;
                                    var37_33 = ReflectionUtil156;
                                    try {
                                        EnumHolder136 = var38_32 != null;
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
                                    var39_34 = EnumHolder136;
                                    var40_35 = new MatrixStack();
                                    ReflectionUtil157 = var39_34;
                                    if (a > '\u0000') {
                                        if (ReflectionUtil157 == 0) {
                                            RenderUtil08 = VertexFormats.POSITION_TEXTURE_COLOR;
                                            Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)ProjectionUtil.a("e", (int)5783, (long)(9005385021961661447L ^ var18_18)));
                                            var38_32 = new PolygonRenderPass(RenderUtil08, 0, false, (int)ProjectionUtil.b("g", (int)28819, (long)(8550409623093880565L ^ var18_18)), var25_23, null);
                                        }
                                        ReflectionUtil157 = (short)var27_24;
                                    }
                                    ItemUtil10 = Mc.H((short)ReflectionUtil157, (short)((short)var28_25), (int)var29_26).gameRenderer.getCamera();
                                    Intrinsics.checkNotNullExpressionValue(ItemUtil10, (String)ProjectionUtil.a("e", (int)11201, (long)(4761853622783922540L ^ var18_18)));
                                    var41_36 = ItemUtil10;
                                    v10 = pos.subtract(var41_36.getCameraPos());
                                    Intrinsics.checkNotNullExpressionValue(v10, (String)ProjectionUtil.a("e", (int)4555, (long)(6730396221528304479L ^ var18_18)));
                                    var42_37 = v10;
                                    try {
                                        block26: {
                                            try {
                                                try {
                                                    v11 = altRtotate;
                                                    v12 = var37_33;
                                                    if (a <= 0) {
                                                        if (v12 != null) break block25;
                                                        if (!v11) break block26;
                                                    }
                                                    ** GOTO lbl89
                                                }
                                                catch (NumberFormatException v13) {
                                                    throw new NumberFormatException();
                                                }
                                                var40_35.translate(var42_37.x, var42_37.y, var42_37.z);
                                                var40_35.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(yaw));
                                                v14 = var40_35;
                                                if (a >= 0) break block27;
                                                v14.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(pitch));
                                                if (var37_33 == null) break block28;
                                            }
                                            catch (NumberFormatException v15) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        var40_35.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(var41_36.getPitch()));
                                        var40_35.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(var41_36.getYaw() + yaw + 180.0f));
                                        var40_35.translate(var42_37.x, var42_37.y, var42_37.z);
                                        var40_35.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(-(var41_36.getYaw() + yaw)));
                                        cfr_temp_0 = pitch - 0.0f;
                                        v11 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                    }
                                    catch (NumberFormatException v16) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    v12 = var37_33;
lbl89:
                                    // WatermarkWidget sources

                                    if (v12 != null) break block29;
                                    if (v11) break block30;
                                }
                                catch (NumberFormatException v17) {
                                    throw new NumberFormatException();
                                }
                                v11 = true;
                                break block29;
                            }
                            v11 = false;
                        }
                        try {
                            block31: {
                                try {
                                    if (!v11) break block31;
                                    v14 = var40_35;
                                    if (a >= 0) break block27;
                                    v14.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(var41_36.getPitch()));
                                    if (var37_33 == null) break block28;
                                }
                                catch (NumberFormatException v18) {
                                    throw new NumberFormatException();
                                }
                            }
                            var40_35.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(pitch));
                        }
                        catch (NumberFormatException v19) {
                            throw new NumberFormatException();
                        }
                    }
                    v14 = var40_35;
                }
                v20 = v14.peek().getPositionMatrix();
                Intrinsics.checkNotNullExpressionValue(v20, (String)ProjectionUtil.a("e", (int)3389, (long)(4158334902555211680L ^ var18_18)));
                var43_38 = v20;
                var40_35.translate((double)(-scale) / WatermarkWidget.0, (double)(-scale) / WatermarkWidget.0, -0.01);
                v21 = Mc.H((short)var27_24, (short)var28_25, var29_26).getTextureManager().getTexture(texture).getGlTextureView();
                Intrinsics.checkNotNullExpressionValue(v21, (String)ProjectionUtil.a("e", (int)21641, (long)(8090510745738030601L ^ var18_18)));
                var44_39 = v21;
                try {
                    block33: {
                        try {
                            try {
                                if (a < 0 || var37_33 != null) break block32;
                                if (!var39_34) break block33;
                            }
                            catch (NumberFormatException v22) {
                                throw new NumberFormatException();
                            }
                            var38_32.A(var43_38, var20_19, 0.0f, (char)var21_20, scale, var22_21, 0.0f).k(var30_27, uStart, vEnd, (short)var31_28, (char)var32_29).N(color, var23_22);
                            var38_32.A(var43_38, var20_19, scale, (char)var21_20, scale, var22_21, 0.0f).k(var30_27, uEnd, vEnd, (short)var31_28, (char)var32_29).N(color, var23_22);
                            var38_32.A(var43_38, var20_19, scale, (char)var21_20, 0.0f, var22_21, 0.0f).k(var30_27, uEnd, vStart, (short)var31_28, (char)var32_29).N(color, var23_22);
                            var38_32.A(var43_38, var20_19, 0.0f, (char)var21_20, 0.0f, var22_21, 0.0f).k(var30_27, uStart, vStart, (short)var31_28, (char)var32_29).N(color, var23_22);
                            if (var37_33 == null) break block34;
                        }
                        catch (NumberFormatException v23) {
                            throw new NumberFormatException();
                        }
                    }
                    PolygonRenderPass.P(var38_32, 0.0f, scale, 0.0f, var33_30, 4, null).k(var30_27, uStart, vEnd, (short)var31_28, (char)var32_29).N(color, var23_22);
                    PolygonRenderPass.P(var38_32, scale, scale, 0.0f, var33_30, 4, null).k(var30_27, uEnd, vEnd, (short)var31_28, (char)var32_29).N(color, var23_22);
                    PolygonRenderPass.P(var38_32, scale, 0.0f, 0.0f, var33_30, 4, null).k(var30_27, uEnd, vStart, (short)var31_28, (char)var32_29).N(color, var23_22);
                    PolygonRenderPass.P(var38_32, 0.0f, 0.0f, 0.0f, var33_30, 4, null).k(var30_27, uStart, vStart, (short)var31_28, (char)var32_29).N(color, var23_22);
                }
                catch (NumberFormatException v24) {
                    throw new NumberFormatException();
                }
            }
            try {
                v25 = var38_32;
                v26 = altBlend != false ? ShaderManager.S.t() : ShaderManager.S.W();
            }
            catch (NumberFormatException v27) {
                throw new NumberFormatException();
            }
            v28 = Mc.H((short)var27_24, (short)var28_25, var29_26).getFramebuffer();
            Intrinsics.checkNotNullExpressionValue(v28, (String)ProjectionUtil.a("e", (int)24381, (long)(2968509494476514718L ^ var18_18)));
            PolygonRenderPass.j(v25, v26, v28, var35_31, null, var43_38, null, MapsKt.mapOf(TuplesKt.AutoArmor(ProjectionUtil.a("e", (int)4690, (long)(1557511797229414605L ^ var18_18)), var44_39)), (int)ProjectionUtil.b("g", (int)12322, (long)(6965621509799470670L ^ var18_18)), null);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static void b(ProjectionUtil var0, Identifier var1Fixall, Vec3d var2_2, float var3_3, float var4_4, float var5_5, float var6_6, Color var7_7, boolean var8_8, PolygonRenderPass var9_9, float var10_10, long var11_11, float var13_12, float var14_13, float var15_14, boolean var16_15, int var17_16, Object var18_17) {
        block32: {
            block31: {
                block29: {
                    block30: {
                        block27: {
                            block28: {
                                block25: {
                                    block26: {
                                        block23: {
                                            block24: {
                                                block21: {
                                                    block22: {
                                                        block19: {
                                                            block20: {
                                                                EnumHolder135 = (var11_11 = ProjectionUtil.a ^ var11_11) ^ 61627044302128L;
                                                                var19_18 = (int)(EnumHolder135 >>> 32);
                                                                var20_19 = (int)(EnumHolder135 << 32 >>> 48);
                                                                var21_20 = (int)(EnumHolder135 << 48 >>> 48);
                                                                var22_21 = ReflectionInterop.a("A", (long)-7917994701133942395L, (long)var11_11);
                                                                try {
                                                                    Proxy = var17_16 & ProjectionUtil.b("g", (int)11341, (long)(607268228651604572L ^ var11_11));
                                                                    if (var22_21 != null) break block19;
                                                                    if (Proxy == 0) break block20;
                                                                }
                                                                catch (NumberFormatException ShaderManager) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var8_8 = true;
                                                            }
                                                            Proxy = var17_16 & ProjectionUtil.b("g", (int)12933, (long)(1319536541727605900L ^ var11_11));
                                                        }
                                                        try {
                                                            Internal36 = var22_21;
                                                            if (var11_11 > 0L) {
                                                                if (Internal36 != null) break block21;
                                                                if (Proxy == 0) break block22;
                                                            }
                                                            ** GOTO lbl38
                                                        }
                                                        catch (NumberFormatException ReflectionUtil156) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var9_9 = null;
                                                    }
                                                    Proxy = var17_16 & ProjectionUtil.b("g", (int)9580, (long)(3257924719483343719L ^ var11_11));
                                                }
                                                try {
                                                    Internal36 = var22_21;
lbl38:
                                                    // WatermarkWidget sources

                                                    if (var11_11 >= 0L) {
                                                        if (Internal36 != null) break block23;
                                                        if (Proxy == 0) break block24;
                                                    }
                                                    ** GOTO lbl53
                                                }
                                                catch (NumberFormatException EnumHolder136) {
                                                    throw new NumberFormatException();
                                                }
                                                var10_10 = 0.0f;
                                            }
                                            Proxy = var17_16 & ProjectionUtil.b("g", (int)8647, (long)(5398686636572235728L ^ var11_11));
                                        }
                                        try {
                                            Internal36 = var22_21;
lbl53:
                                            // WatermarkWidget sources

                                            if (var11_11 >= 0L) {
                                                if (Internal36 != null) break block25;
                                                if (Proxy == 0) break block26;
                                            }
                                            ** GOTO lbl68
                                        }
                                        catch (NumberFormatException EnumHolder137) {
                                            throw new NumberFormatException();
                                        }
                                        var13_12 = 0.0f;
                                    }
                                    Proxy = var17_16 & ProjectionUtil.b("g", (int)29980, (long)(2996825013122892545L ^ var11_11));
                                }
                                try {
                                    Internal36 = var22_21;
lbl68:
                                    // WatermarkWidget sources

                                    if (var11_11 > 0L) {
                                        if (Internal36 != null) break block27;
                                        if (Proxy == 0) break block28;
                                    }
                                    ** GOTO lbl83
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                                var14_13 = 1.0f;
                            }
                            Proxy = var17_16 & ProjectionUtil.b("g", (int)14972, (long)(339827816605928561L ^ var11_11));
                        }
                        try {
                            Internal36 = var22_21;
lbl83:
                            // WatermarkWidget sources

                            if (var11_11 > 0L) {
                                if (Internal36 != null) break block29;
                                if (Proxy == 0) break block30;
                            }
                            ** GOTO lbl98
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw new NumberFormatException();
                        }
                        var15_14 = 1.0f;
                    }
                    Proxy = var17_16 & ProjectionUtil.b("g", (int)24657, (long)(2236030037327582785L ^ var11_11));
                }
                try {
                    Internal36 = var22_21;
lbl98:
                    // WatermarkWidget sources

                    if (Internal36 != null) break block31;
                    if (Proxy == 0) break block32;
                }
                catch (NumberFormatException ItemUtil10) {
                    throw new NumberFormatException();
                }
                Proxy = 0;
            }
            var16_15 = Proxy;
        }
        var0.c(var1Fixall, var2_2, var3_3, var19_18, var4_4, var5_5, var6_6, var7_7, var8_8, var9_9, (short)var20_19, var10_10, (char)var21_20, var13_12, var14_13, var15_14, var16_15);
    }

    public final void m(@NotNull MatrixStack stack, @NotNull Vec3d pos, @NotNull PlayerEntity entity, float alpha, boolean depthTest, long a10) {
        RenderPipeline renderPipeline;
        PolygonRenderPass ib2;
        Color color;
        float f10;
        GpuTextureView gpuTextureView;
        CallSite callSite;
        long l10;
        int n10;
        long l11;
        long l12;
        int n11;
        int n12;
        int n13;
        long l13;
        long l14;
        long l15;
        block10: {
            block11: {
                long l16 = a10 = a ^ a10;
                l15 = l16 ^ 0x133B963ADFE7L;
                l14 = l16 ^ 0x2059BEF8D29FL;
                l13 = l16 ^ 0x10E143DC1543L;
                long l17 = l16 ^ 0x909A411B593L;
                n13 = (int)(l17 >>> 48);
                n12 = (int)(l17 << 16 >>> 48);
                n11 = (int)(l17 << 32 >>> 32);
                l12 = l16 ^ 0x5723D29554DFL;
                long l18 = l16 ^ 0x1D88B61BB24L;
                l11 = l18 >>> 16;
                n10 = (int)(l18 << 48 >>> 48);
                l10 = l16 ^ 0x6CA42F99C665L;
                Intrinsics.checkNotNullParameter(stack, (String)((Object)ProjectionUtil.a("e", (int)1345, (long)(0x5BC56C6BBFDF0A3CL ^ a10))));
                CallSite callSite2 = ReflectionInterop.a("A", (long)-4057534062159059928L, (long)a10);
                Intrinsics.checkNotNullParameter(pos, (String)((Object)ProjectionUtil.a("e", (int)613, (long)(0x61AFFC75F0188D1DL ^ a10))));
                Intrinsics.checkNotNullParameter(entity, (String)((Object)ProjectionUtil.a("e", (int)13006, (long)(0x2C031F68EF80BD84L ^ a10))));
                callSite = callSite2;
                GpuTextureView gpuTextureView2 = Mc.H((short)n13, (short)n12, n11).getTextureManager().getTexture(((AbstractClientPlayerEntity)entity).getSkin().body().texturePath()).getGlTextureView();
                Intrinsics.checkNotNullExpressionValue(gpuTextureView2, (String)((Object)ProjectionUtil.a("e", (int)21696, (long)(0x579602FBB3A75BB6L ^ a10))));
                gpuTextureView = gpuTextureView2;
                try {
                    float f11 = alpha - 1.0f;
                    f10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                    if (callSite != null) break block10;
                    if (f10 != false) break block11;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                f10 = 1.0f;
                break block10;
            }
            f10 = 0.0f;
        }
        try {
            if (f10 != false) {
                color = new Color(0.8f, 0.8f, 0.8f, alpha);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        color = RenderUtil.E.e(l12, ColorPalette.I.O(), alpha);
        Color color2 = color;
        VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)ProjectionUtil.a("e", (int)29335, (long)(0xFE16176C6247DC8L ^ a10))));
        PolygonRenderPass ib3 = new PolygonRenderPass(vertexFormat, (int)ProjectionUtil.b("g", (int)24305, (long)(0xE862457757FFD47L ^ a10)), false, 4, l13, null);
        RenderUtil06 qv2 = new RenderUtil06(l11, (short)n10, ib3, color2);
        EntityRenderer entityRenderer = Mc.H((short)n13, (short)n12, n11).getEntityRenderDispatcher().getRenderer((Entity)entity);
        Intrinsics.checkNotNull(entityRenderer, (String)((Object)ProjectionUtil.a("e", (int)23691, (long)(0x632584EB97EC53F7L ^ a10))));
        EntityModel entityModel = ((PlayerEntityRenderer)entityRenderer).getModel();
        Intrinsics.checkNotNullExpressionValue(entityModel, (String)((Object)ProjectionUtil.a("e", (int)21568, (long)(0x6B37B95F71635B0BL ^ a10))));
        PlayerEntityModel playerEntityModel = (PlayerEntityModel)entityModel;
        EntityRenderState entityRenderState = Mc.H((short)n13, (short)n12, n11).getEntityRenderDispatcher().getRenderer((Entity)entity).getAndUpdateRenderState((Entity)entity, this.s(l14));
        Intrinsics.checkNotNull(entityRenderState, (String)((Object)ProjectionUtil.a("e", (int)18870, (long)(0x3C19F7F1589C46EEL ^ a10))));
        PlayerEntityRenderState playerEntityRenderState = (PlayerEntityRenderState)entityRenderState;
        stack.push();
        double d10 = pos.x;
        Camera camera = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera);
        double d11 = d10 - camera.getCameraPos().getX();
        double d12 = pos.y;
        Camera camera2 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera2);
        double d13 = d12 - camera2.getCameraPos().getY();
        double d14 = pos.z;
        Camera camera3 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera3);
        double d15 = d14 - camera3.getCameraPos().getZ();
        try {
            stack.translate((float)d11, (float)d13, (float)d15);
            stack.scale(playerEntityRenderState.baseScale, playerEntityRenderState.baseScale, playerEntityRenderState.baseScale);
            LogoutSpots.l.f(playerEntityRenderState, stack, playerEntityRenderState.bodyYaw, l15);
            stack.scale(-1.0f, -1.0f, 1.0f);
            stack.scale(0.9375f, 0.9375f, 0.9375f);
            stack.translate(0.0f, -1.501f, 0.0f);
            playerEntityModel.setAngles(playerEntityRenderState);
            playerEntityModel.render(stack, (VertexConsumer)qv2, (int)ProjectionUtil.b("g", (int)1611, (long)(0x71C2538B37B6A5F8L ^ a10)), 0, color2.getRGB());
            ib2 = ib3;
            renderPipeline = depthTest ? ShaderManager.S.s() : ShaderManager.S.U();
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        try {
            PolygonRenderPass.j(ib2, renderPipeline, null, l10, null, new MatrixStack().peek().getPositionMatrix(), null, MapsKt.mapOf(TuplesKt.AutoArmor(ProjectionUtil.a("e", (int)6841, (long)(0x42251E865BE015CDL ^ a10)), gpuTextureView)), (int)ProjectionUtil.b("g", (int)16738, (long)(0x772DD840163AE2D7L ^ a10)), null);
            stack.pop();
            if (a10 > 0L && callSite != null) {
                ReflectionInterop.a("A", (Object)new int[1], (long)-4150399995565242915L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * WARNING - void declaration
     */
    public static void R(ProjectionUtil q12, MatrixStack matrixStack, Vec3d vec3d, PlayerEntity playerEntity, float f10, boolean bl2, long l10, int n10, Object object) {
        boolean bl3;
        long l11;
        block3: {
            boolean bl4;
            block2: {
                long l12;
                l11 = (l12 = a ^ l12) ^ 0x6FFE52FDDE0FL;
                CallSite callSite = ReflectionInterop.a("A", (long)-5404389967859984537L, (long)l12);
                try {
                    void var8_8;
                    bl4 = var8_8 & ProjectionUtil.b("g", (int)27949, (long)(0x50057F20A4CA3DDAL ^ l12));
                    if (callSite != null) break block2;
                    if (!bl4) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl4 = false;
            }
            bl3 = bl4;
        }
        q12.m(matrixStack, vec3d, playerEntity, f10, bl3, l11);
    }

    @NotNull
    public final Box N(@NotNull Entity $this$interpolatedBox, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x10E00A41B512L;
        Intrinsics.checkNotNullParameter($this$interpolatedBox, (String)((Object)ProjectionUtil.a("e", (int)29933, (long)(0x53D94A9814655CE5L ^ a10))));
        return this.x($this$interpolatedBox, l10);
    }

    @NotNull
    public final Vec3d D(long a10, @NotNull PlayerEntity entity, float factor) {
        long l10 = (a10 = a ^ a10) ^ 0x2F4918FB1664L;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 48);
        int n12 = (int)(l10 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(entity, (String)((Object)ProjectionUtil.a("e", (int)4215, (long)(0x4B2D4E1073973CC7L ^ a10))));
        Camera camera = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).getEntityRenderDispatcher().camera;
        Intrinsics.checkNotNull(camera);
        Vec3d vec3d = camera.getCameraPos();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)ProjectionUtil.a("e", (int)6917, (long)(0x5DD978F6E1A437BDL ^ a10))));
        Vec3d vec3d2 = vec3d;
        double d10 = entity.lastX + (entity.getX() - entity.lastX) * (double)factor - vec3d2.x;
        double d11 = entity.lastY + (entity.getY() - entity.lastY) * (double)factor - vec3d2.y;
        double d12 = entity.lastZ + (entity.getZ() - entity.lastZ) * (double)factor - vec3d2.z;
        return new Vec3d(d10, d11, d12);
    }

    public static Vec3d r(int n10, ProjectionUtil q12, PlayerEntity playerEntity, float f10, char c10, int n11, int n12, Object object) {
        long l10;
        long l11 = l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ a;
        long l12 = l11 ^ 0xDE20C44B949L;
        long l13 = l11 ^ 0x65B4CE586561L;
        if ((n11 & WatermarkWidget) != 0) {
            f10 = q12.s(l12);
        }
        return q12.D(l13, playerEntity, f10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ProjectionUtil.a = KeyCombiner.a(1486191046769940545L, 7433240505766573681L, MethodHandles.lookup().lookupClass()).a(167125735362214L);
                        var20 = ProjectionUtil.a ^ 19268760142935L;
                        ProjectionUtil.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (boolean)false, (long)2944997703661569010L, (long)var20);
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
                        var18_3 = new String[47];
                        var16_4 = 0;
                        var15_5 = "\bVk\u0013\u00a6\u00af\u008fop\u009d\u00de\u00b3m\u00b7\u00f0\u00ba\u0010/\u001e\"}\u00b3\f\u00d1\u0094\u00acA\u00f7\u00f8Y\u0015i/\u0010\u0097\u0004\u00c0\u0090B\u0088\u0016\u00f9\u00fe[U\u00f3\u00c0y\u00c3\u00c4\u0010 i\u00f9\u00e3:=\u001c\u00ceH\u0016\u0014\u0011;T\u0096L\u0010\tN\u00ed\u00c3N\u00a4\u001dh\u00b3\u0083\u00b3\u0013\u0083H\u009c\u00e9\u0010\u00ff!.\u008c\u00f9\u009a\u0017W\u00d7C\u0091yA\u00a5Hs\u0010\u00cf\u00bd;W\u00b3\u00d0\u00ce+\u00b2\u0088\u0015&\u008a\u0000Z^ \"\u00b9(?\u00baQ|d\u0017\u008c7W\u009c\u00ae\u0089\u00c4\u00c6B~\u00ed\u00eb0>\u0013\u00d8\u00e8\u00bb\u00cb\u00a5\u00c42Q(^\u0004\u0017!\u00d4\u0010\u00c6\u00f8\\O,%k\u00cd\u0096UbB\u00d9\u00d3]\u0005\u00f5\u0016\u0096Dk\u00cf\u00ec\u00a3\u00bf\u009f\u00c3\u000bm3E\u00dcQJ\u0010\u009f\u00fe\u00b2\u0091*0\u00d1\u00ee\u00f4\u00a5\f\n\u00db\u0012|\u00b1(\u00ac[\u0015\u00b3HJ\u00a0\u00bb\b\u00ae\u00ac^\u00fe\u00da{\u00b0Ub\u001d\u0095\u00db\u001e\u00f4\u00c8b\u00ea\u00aa\u0010>\u007f\u008d-\u00b3h\u00afD\u00f5\u0086\u00980 <J\u00aa\u00cc\u0080`u\u0088\u00fa\u0011\u0091\u00bd\u0091}T \u00a2\u00d1\u00e3\u008c\u00c4+\u00e9\u00a6\u00c4\u00b6\u008fx\u0010\u00f9x$\u0010\"K\u0098\u00f4k(\u00b3M#\u00a7\u00bb_\u00ae\u0016W\u001e\u00a8<\u009d\u008fm\u00ad\u0086\u00bc\u0015<g\u00ad\u00ed\u0081\u0001\u0084\u0016\u000e\u009a|\u00f3\u00d0\u001fh\u00b9\u00b6\u00c7\u00c2\u0010z3\u00ef\u00f6Y\u00d7\u00d6\u00ab\u00bdQ\u0012n\u000e\u000b\u00ce*jCt\u00cc\u0000\u00ff\u00b8 ~:\u0019\u00d3&\u00d1\u00ec\f\bL%\u00ec\u00e6m\u009d\u00c7%\u00ab\u0016\b.P\u0082c(\u00f1w\u00948\"\u0004N\u00e9\u00abb\u00fa\u00a0\u00b7\u00afRx\u0087\u00a5\u00e7-\u00bb.\u00e0\u000bm|\u00ea\u0010\u0001=Y\u00b1\u009b\u00ca\u001e#\u00d9A\u0016\u00b0\u00a1/a\u00cbM.qg\u00ef\u00cf\u00f4?Q1\u00be5tRy+\u00b4B38h\u00a8\u00d1\u00a6.\u00d9\u00eep\u00fe\r]\u00f5i\u0087\u00bd\u00ed\u00ad5\u0015\u00a0\u00d9\u00f9\u00ef\u00baf\u00f5U\u00107\u0082\u0085\u00f5\u00f1\u00ce9\u007f\u0081\u001e\u0004\u00d3T\u0011>;\u0010\u00e5\u00ab\u001e\u001b\u0098Y\u009d\u00c6\u000bn\u00e3\u0003\u0092I\u00cfA\u0010\u00c2/!\u00d0\u00dbXUY|\u00c7\u00c4\u00d6MS\u0086_\u0010\u00f5\u009cDe\u007f\u00bc)\u0005d\u00eb\u0006b\u00e1c\u00bb\u00d4\u0010G\u000eW%hc\u0080\u0087\u0003\u001f\u0099\u00b7\u00c5\u000b\t\u00f7\u00108;\u00cdt\u00dc\u00f6\u0006u\u00fe\b\u0088\u00f1\u0083}_\u0012(?H\u00aa\u0012_!\u00f9/\u00d8\u00bc\u0007'OH\u00f8\u00d0\u00e3\u00d4\u009f\u009ad\u00b6\u00a6\u000ed\u00d7\u00198\u00fa\u0018\u008c\u0081{\r{\u00f7\u00bf'\u00b2\u0010\u0018\u00ed\u0095\u0003\u001cdY\f\u00ca\u00e9Y\u00cc\u00b9\u00eb\b\u00ba\u00a0\u00f8\u0086\u0002\u00bdC\t\u008e\u00cb\u0010B\u00e4\u00b8\u00f8\u0093\u00eb\u00ddH\u0002k`\u00ed)\u00a63& \u0016%\u00bb\u0095\u00e2\u0001\u001d-\u0084e\u0014b\u00b1\u00f6\u0095\u00bc\t\u00b7\"\u00f8\u00b9B\u001b\u00a1\u0017K\u009a;\u00d9\u001d*y(\u00bc\u00cf\u008cEn\u0018e\u001d\u008f\u009f\u00a6H\u00dc\u00d6\u00aa(d\u00fa\u00fa(\u00e4\u00aa\u00b8l\u00a1\u00c0/H\u00d5[V\u00ce\u00a8\f\u00e3C\u0093\u00be7\u00f6\u0010\u00d4\u00cfT\u00e4@\u0005:\u00c6\u0096\u00d2h\u00f4\u0016NL% ~\u001b\u00df7\u0093,'k\u0016'V\u008c\u00b7\u00db\u00c3\u00ca\u00c1+:\u00c4\u00fe.\u00eb\u00ea\u00ed\u0004\u00a7\u0014\u00ab\u008c\u009cs\u0010C\u00eb9\u008bx\u00dd\u001c\u0089\u00ff\u00ca\u00fe\u00db\u0094+m\u001a\u0018Fx\u00a9\u008a1\u00edOM\u00a6\u00cd\u00d3\u00d4\u00aa_\u0095\u00c0\t\u00bd\u00c4\u00e8\u00b0\u00c0\u00d5x\u0010\u0004X\u00a0q<\u00b4\u00c3\u00ad\u008fCu\u00f1\u0090KL\u00b6 \u00f3\u00e6\u0002W@\u0080\u00dc\u00bf\u0086\u00ec)b\u00ad4\u008d\u0003\u00ca\u0098\u00b5,\"\u00deM\u00ac\u0088\u00e1Y\u0092\u0018`\u0003\u008c\u0010\u0017\\\u00f1J>\u0016\u00a7\u0094\u00a1-9\u00a1\u00c0\u0013\u000f\u00a0 '/\u00d4jJ\u00c6T\u00a5,\u008f&\u00e5\u0088\u00eb\u0095\u00ffu\u00da\u0001c\u00f46\u001d:\u00d8Fr\u00bd#\u00d2L\u00f3\u0018\u00af\u00f0\u00fay\u000e\u009c\u0094\u0005bwRw\u001a|\u00a6\u00d1`\u00ae\u00adm'\u00ce\u008c\u00c0\u0018n]}\u0093\u00f1\u00f5\u00dd\u00d3\u00bb\u0095\u00bcL6N\u00ab\u009e\u001d\u0084\u00e05\u00c9x\u00b0G(\u0087:MaI\u0081x\u00bb\u00ab\u00f8\u00b4\u0082;\u00cd\u0005\u0003m\u00efh\u0012\u00df@H\u009a|\u0096O\u00d3\u00f3\b\u007f\u000e\u00f7a\u001e\u00afO\u009d\u00f6%\u0010\u001dW\u0007\u00d2\u0017\u00ad\u009da\u009c\u009d\u0014 \u0090\u00ef\u00f6-(\u00da\u00c6\u00a3-$\u009e\u00f4~[1A\u00bdH2\u00c8\u00138\u00f6\u0099\u0018\u00d4p\u00b0\u00ecX\u0000\u00f96~\u00aa\u00a3\u00f0\u008d@\u00c7\u00c4&5\bq\u0010\u00d7\u00c1\b\u00cf\u00fc\u007fL\u0097\u0015\u00dc\u0090\u00fc\u00ca\u00f8j\u008a\u0010Xj\\\u00ef)?\t\u00b07y[\u008c/\u00b7\u00f9\u00dc\u0010\u00b3\u00d2\u0099\u00ce\u008a\u00de\b*\u0097\u00d2b\u0012\u00d3\u00d1\u0081\u0088\u0110\u008dp\u000b\u00a1\u00f2a\u0013s\\\u00c4%\b\u001d\u00ea$-6)&0\u00c3\u00c3\u00e8\u00e4\u00b1E\u00c6\u00b8\u00aa\u0095\u00efD\u00ef@.\t?\u00f9\u00f9\u00ef$\u00fe\u00b73\u00e9\u00ca\u00ceI\u00e4+\u00d3\u0084\u00dd\u009f\u00f15SQ\u00eb'\"\u000e\u00a5\u00bf\u0003\u00fe\u00a3\u00afb\u009cZF\u0087\u009e0dL\u008aK\u00deF\u009fp\u00c0-C\u0011\u00fb\u00b8\u00eb\u0001\u0088=o\u00ec\\\u0017\u00b6[\u00e0\u00a9\u0092\u00fe\u00ba\u0086\u009c\nL\u0096\u00b5C\u008a?\u0095\u00f0\u00fa\u00eb)\u00cb\u00c7i\u00ed\u00d1\u00cc\u0012W\u0089eG\u00e15\u0082\u009d=\u0000@\u00ed\u008e\u00a3\u00f1)\u00f8`\u0010\u00c4h\u00da\u00c5\u00f5\u00dc\u00b5\u00e8\u000f\u008c\u00d4x\u0094\u00eaP\u00e8\u00aa\u0082\u0080\u009a\u00f5p\u00a1A\u00b1\u00e3\u00fd\u00f4\u008c\u00eba\u00a1\u00cd\u00a8 `K_l\u0084%U\u00f5g\u00f5W\u00c4\u00bc\u00ef\u00b2(_vR\u00e9\u00c3\u0098\u0099\u00c9\u00be\u0089\u009d\u00ce_k\u0017U\u00d4l\u00de\u00ba\u00c1\u0083\u00a1_M7\u00ed\u00bd\u00c7<\u0093\u00b7p \u0090\u00b7>\u0005\u0007N\u00bd2\u00edo\u00dc\u00d2H\u00f6\u008e\r\u0081\u00a8\u009fc\u009e\u00a9\u00ac\u00f9\u0086\u00b6S\u00ddB\u00ec\u00ad\u00e53\u0091\u00f8\u008b.\u0081j\u00b5\b\u00ad\u00e9\u0010;\u0006\u00b0D/\u00bc\u001d!] :]\u00bdZ\u0015R0\u008f.\u00df,\u00f7\u00b1\u00e1-\\0\u00f4\u00c3\u008fO\u00cd\u00ad\u00ad\u0097T\u00fbn\u0000\u0013?\u0099\u00e7\u0014d-\u00ca\u00ac\u008e\u00e9,\u0098l\u0094\u00b7\u00fa\u00c2\u000f1.\u00c0\u0015\u00a4r\\\u00104\u0087\u00cd\u00cb\u0004\u00f7u)\u00c9d\u00db\u0002\u00d6o+\u00bf";
                        var17_6 = "\bVk\u0013\u00a6\u00af\u008fop\u009d\u00de\u00b3m\u00b7\u00f0\u00ba\u0010/\u001e\"}\u00b3\f\u00d1\u0094\u00acA\u00f7\u00f8Y\u0015i/\u0010\u0097\u0004\u00c0\u0090B\u0088\u0016\u00f9\u00fe[U\u00f3\u00c0y\u00c3\u00c4\u0010 i\u00f9\u00e3:=\u001c\u00ceH\u0016\u0014\u0011;T\u0096L\u0010\tN\u00ed\u00c3N\u00a4\u001dh\u00b3\u0083\u00b3\u0013\u0083H\u009c\u00e9\u0010\u00ff!.\u008c\u00f9\u009a\u0017W\u00d7C\u0091yA\u00a5Hs\u0010\u00cf\u00bd;W\u00b3\u00d0\u00ce+\u00b2\u0088\u0015&\u008a\u0000Z^ \"\u00b9(?\u00baQ|d\u0017\u008c7W\u009c\u00ae\u0089\u00c4\u00c6B~\u00ed\u00eb0>\u0013\u00d8\u00e8\u00bb\u00cb\u00a5\u00c42Q(^\u0004\u0017!\u00d4\u0010\u00c6\u00f8\\O,%k\u00cd\u0096UbB\u00d9\u00d3]\u0005\u00f5\u0016\u0096Dk\u00cf\u00ec\u00a3\u00bf\u009f\u00c3\u000bm3E\u00dcQJ\u0010\u009f\u00fe\u00b2\u0091*0\u00d1\u00ee\u00f4\u00a5\f\n\u00db\u0012|\u00b1(\u00ac[\u0015\u00b3HJ\u00a0\u00bb\b\u00ae\u00ac^\u00fe\u00da{\u00b0Ub\u001d\u0095\u00db\u001e\u00f4\u00c8b\u00ea\u00aa\u0010>\u007f\u008d-\u00b3h\u00afD\u00f5\u0086\u00980 <J\u00aa\u00cc\u0080`u\u0088\u00fa\u0011\u0091\u00bd\u0091}T \u00a2\u00d1\u00e3\u008c\u00c4+\u00e9\u00a6\u00c4\u00b6\u008fx\u0010\u00f9x$\u0010\"K\u0098\u00f4k(\u00b3M#\u00a7\u00bb_\u00ae\u0016W\u001e\u00a8<\u009d\u008fm\u00ad\u0086\u00bc\u0015<g\u00ad\u00ed\u0081\u0001\u0084\u0016\u000e\u009a|\u00f3\u00d0\u001fh\u00b9\u00b6\u00c7\u00c2\u0010z3\u00ef\u00f6Y\u00d7\u00d6\u00ab\u00bdQ\u0012n\u000e\u000b\u00ce*jCt\u00cc\u0000\u00ff\u00b8 ~:\u0019\u00d3&\u00d1\u00ec\f\bL%\u00ec\u00e6m\u009d\u00c7%\u00ab\u0016\b.P\u0082c(\u00f1w\u00948\"\u0004N\u00e9\u00abb\u00fa\u00a0\u00b7\u00afRx\u0087\u00a5\u00e7-\u00bb.\u00e0\u000bm|\u00ea\u0010\u0001=Y\u00b1\u009b\u00ca\u001e#\u00d9A\u0016\u00b0\u00a1/a\u00cbM.qg\u00ef\u00cf\u00f4?Q1\u00be5tRy+\u00b4B38h\u00a8\u00d1\u00a6.\u00d9\u00eep\u00fe\r]\u00f5i\u0087\u00bd\u00ed\u00ad5\u0015\u00a0\u00d9\u00f9\u00ef\u00baf\u00f5U\u00107\u0082\u0085\u00f5\u00f1\u00ce9\u007f\u0081\u001e\u0004\u00d3T\u0011>;\u0010\u00e5\u00ab\u001e\u001b\u0098Y\u009d\u00c6\u000bn\u00e3\u0003\u0092I\u00cfA\u0010\u00c2/!\u00d0\u00dbXUY|\u00c7\u00c4\u00d6MS\u0086_\u0010\u00f5\u009cDe\u007f\u00bc)\u0005d\u00eb\u0006b\u00e1c\u00bb\u00d4\u0010G\u000eW%hc\u0080\u0087\u0003\u001f\u0099\u00b7\u00c5\u000b\t\u00f7\u00108;\u00cdt\u00dc\u00f6\u0006u\u00fe\b\u0088\u00f1\u0083}_\u0012(?H\u00aa\u0012_!\u00f9/\u00d8\u00bc\u0007'OH\u00f8\u00d0\u00e3\u00d4\u009f\u009ad\u00b6\u00a6\u000ed\u00d7\u00198\u00fa\u0018\u008c\u0081{\r{\u00f7\u00bf'\u00b2\u0010\u0018\u00ed\u0095\u0003\u001cdY\f\u00ca\u00e9Y\u00cc\u00b9\u00eb\b\u00ba\u00a0\u00f8\u0086\u0002\u00bdC\t\u008e\u00cb\u0010B\u00e4\u00b8\u00f8\u0093\u00eb\u00ddH\u0002k`\u00ed)\u00a63& \u0016%\u00bb\u0095\u00e2\u0001\u001d-\u0084e\u0014b\u00b1\u00f6\u0095\u00bc\t\u00b7\"\u00f8\u00b9B\u001b\u00a1\u0017K\u009a;\u00d9\u001d*y(\u00bc\u00cf\u008cEn\u0018e\u001d\u008f\u009f\u00a6H\u00dc\u00d6\u00aa(d\u00fa\u00fa(\u00e4\u00aa\u00b8l\u00a1\u00c0/H\u00d5[V\u00ce\u00a8\f\u00e3C\u0093\u00be7\u00f6\u0010\u00d4\u00cfT\u00e4@\u0005:\u00c6\u0096\u00d2h\u00f4\u0016NL% ~\u001b\u00df7\u0093,'k\u0016'V\u008c\u00b7\u00db\u00c3\u00ca\u00c1+:\u00c4\u00fe.\u00eb\u00ea\u00ed\u0004\u00a7\u0014\u00ab\u008c\u009cs\u0010C\u00eb9\u008bx\u00dd\u001c\u0089\u00ff\u00ca\u00fe\u00db\u0094+m\u001a\u0018Fx\u00a9\u008a1\u00edOM\u00a6\u00cd\u00d3\u00d4\u00aa_\u0095\u00c0\t\u00bd\u00c4\u00e8\u00b0\u00c0\u00d5x\u0010\u0004X\u00a0q<\u00b4\u00c3\u00ad\u008fCu\u00f1\u0090KL\u00b6 \u00f3\u00e6\u0002W@\u0080\u00dc\u00bf\u0086\u00ec)b\u00ad4\u008d\u0003\u00ca\u0098\u00b5,\"\u00deM\u00ac\u0088\u00e1Y\u0092\u0018`\u0003\u008c\u0010\u0017\\\u00f1J>\u0016\u00a7\u0094\u00a1-9\u00a1\u00c0\u0013\u000f\u00a0 '/\u00d4jJ\u00c6T\u00a5,\u008f&\u00e5\u0088\u00eb\u0095\u00ffu\u00da\u0001c\u00f46\u001d:\u00d8Fr\u00bd#\u00d2L\u00f3\u0018\u00af\u00f0\u00fay\u000e\u009c\u0094\u0005bwRw\u001a|\u00a6\u00d1`\u00ae\u00adm'\u00ce\u008c\u00c0\u0018n]}\u0093\u00f1\u00f5\u00dd\u00d3\u00bb\u0095\u00bcL6N\u00ab\u009e\u001d\u0084\u00e05\u00c9x\u00b0G(\u0087:MaI\u0081x\u00bb\u00ab\u00f8\u00b4\u0082;\u00cd\u0005\u0003m\u00efh\u0012\u00df@H\u009a|\u0096O\u00d3\u00f3\b\u007f\u000e\u00f7a\u001e\u00afO\u009d\u00f6%\u0010\u001dW\u0007\u00d2\u0017\u00ad\u009da\u009c\u009d\u0014 \u0090\u00ef\u00f6-(\u00da\u00c6\u00a3-$\u009e\u00f4~[1A\u00bdH2\u00c8\u00138\u00f6\u0099\u0018\u00d4p\u00b0\u00ecX\u0000\u00f96~\u00aa\u00a3\u00f0\u008d@\u00c7\u00c4&5\bq\u0010\u00d7\u00c1\b\u00cf\u00fc\u007fL\u0097\u0015\u00dc\u0090\u00fc\u00ca\u00f8j\u008a\u0010Xj\\\u00ef)?\t\u00b07y[\u008c/\u00b7\u00f9\u00dc\u0010\u00b3\u00d2\u0099\u00ce\u008a\u00de\b*\u0097\u00d2b\u0012\u00d3\u00d1\u0081\u0088\u0110\u008dp\u000b\u00a1\u00f2a\u0013s\\\u00c4%\b\u001d\u00ea$-6)&0\u00c3\u00c3\u00e8\u00e4\u00b1E\u00c6\u00b8\u00aa\u0095\u00efD\u00ef@.\t?\u00f9\u00f9\u00ef$\u00fe\u00b73\u00e9\u00ca\u00ceI\u00e4+\u00d3\u0084\u00dd\u009f\u00f15SQ\u00eb'\"\u000e\u00a5\u00bf\u0003\u00fe\u00a3\u00afb\u009cZF\u0087\u009e0dL\u008aK\u00deF\u009fp\u00c0-C\u0011\u00fb\u00b8\u00eb\u0001\u0088=o\u00ec\\\u0017\u00b6[\u00e0\u00a9\u0092\u00fe\u00ba\u0086\u009c\nL\u0096\u00b5C\u008a?\u0095\u00f0\u00fa\u00eb)\u00cb\u00c7i\u00ed\u00d1\u00cc\u0012W\u0089eG\u00e15\u0082\u009d=\u0000@\u00ed\u008e\u00a3\u00f1)\u00f8`\u0010\u00c4h\u00da\u00c5\u00f5\u00dc\u00b5\u00e8\u000f\u008c\u00d4x\u0094\u00eaP\u00e8\u00aa\u0082\u0080\u009a\u00f5p\u00a1A\u00b1\u00e3\u00fd\u00f4\u008c\u00eba\u00a1\u00cd\u00a8 `K_l\u0084%U\u00f5g\u00f5W\u00c4\u00bc\u00ef\u00b2(_vR\u00e9\u00c3\u0098\u0099\u00c9\u00be\u0089\u009d\u00ce_k\u0017U\u00d4l\u00de\u00ba\u00c1\u0083\u00a1_M7\u00ed\u00bd\u00c7<\u0093\u00b7p \u0090\u00b7>\u0005\u0007N\u00bd2\u00edo\u00dc\u00d2H\u00f6\u008e\r\u0081\u00a8\u009fc\u009e\u00a9\u00ac\u00f9\u0086\u00b6S\u00ddB\u00ec\u00ad\u00e53\u0091\u00f8\u008b.\u0081j\u00b5\b\u00ad\u00e9\u0010;\u0006\u00b0D/\u00bc\u001d!] :]\u00bdZ\u0015R0\u008f.\u00df,\u00f7\u00b1\u00e1-\\0\u00f4\u00c3\u008fO\u00cd\u00ad\u00ad\u0097T\u00fbn\u0000\u0013?\u0099\u00e7\u0014d-\u00ca\u00ac\u008e\u00e9,\u0098l\u0094\u00b7\u00fa\u00c2\u000f1.\u00c0\u0015\u00a4r\\\u00104\u0087\u00cd\u00cb\u0004\u00f7u)\u00c9d\u00db\u0002\u00d6o+\u00bf".length();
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
                            var18_3[var16_4++] = ProjectionUtil.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "F\u00e5Y\u00c6E\u00c4?w\u00f2Wn\ttW\u00ef<\u00109\u0086T\u00d5Z\"(Z$\u00ec\u0091#\u00bd\u0011^\u00a0";
                            var17_6 = "F\u00e5Y\u00c6E\u00c4?w\u00f2Wn\ttW\u00ef<\u00109\u0086T\u00d5Z\"(Z$\u00ec\u0091#\u00bd\u0011^\u00a0".length();
                            var14_7 = 16;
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
                            var18_3[var16_4++] = ProjectionUtil.a(var19_9).intern();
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
                ProjectionUtil.b = var18_3;
                ProjectionUtil.c = new String[47];
                ProjectionUtil.g = new HashMap<K, V>(13);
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
                var6_12 = new long[21];
                var3_13 = 0;
                var4_14 = "\u0089\u00ee\u00c0\u00d4Y\u008d\u00d7\u00b7\u00f4\u00bcQ\u00c0]]F|K;\u00d7\u0016\u00f8\u00f8\u00e2\u0019\u008dH\u007f\u00da\u00cc3\u000bq\u00e3\u009f\u00d5\f\u009c\u0088\u0012\u00e4\u00d3%\u0004\u009c\u008b\u0097yKm\u0001H6\u007f\u0011\u00c1}\u00b2,J\fS`cr\u00faM\u00ac\u0097\u00ef\u00f7\u00a5\f\u0098K#:\u00ee\u00f2\u00efD\u00a1\u00df*\u00e2eo\u00c6T\u00b3n\u00f0\u00b5T\bQq\u0014\u00f3\u000b\u001c\u008br*\u00a3j\u00ab9\u00bd\u00ef\u00c3D\u00b8\u00ac\u00f5\u0095Q\u0006\u00f6\u00fd\u00acc+\u00ac\u009a\\\t\OBFSTR\u00c5\b\u00c9\u001f\u00c10?\u008a,\u00cd\u0090\u00e2vB-_\u001b\u00f8\u009c\u0012:\u00db\u00fb\u0017";
                var5_15 = "\u0089\u00ee\u00c0\u00d4Y\u008d\u00d7\u00b7\u00f4\u00bcQ\u00c0]]F|K;\u00d7\u0016\u00f8\u00f8\u00e2\u0019\u008dH\u007f\u00da\u00cc3\u000bq\u00e3\u009f\u00d5\f\u009c\u0088\u0012\u00e4\u00d3%\u0004\u009c\u008b\u0097yKm\u0001H6\u007f\u0011\u00c1}\u00b2,J\fS`cr\u00faM\u00ac\u0097\u00ef\u00f7\u00a5\f\u0098K#:\u00ee\u00f2\u00efD\u00a1\u00df*\u00e2eo\u00c6T\u00b3n\u00f0\u00b5T\bQq\u0014\u00f3\u000b\u001c\u008br*\u00a3j\u00ab9\u00bd\u00ef\u00c3D\u00b8\u00ac\u00f5\u0095Q\u0006\u00f6\u00fd\u00acc+\u00ac\u009a\\\t\OBFSTR\u00c5\b\u00c9\u001f\u00c10?\u008a,\u00cd\u0090\u00e2vB-_\u001b\u00f8\u009c\u0012:\u00db\u00fb\u0017".length();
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
                    var4_14 = "\u0014\u0013l'S\u0015\u001e\u00ca\u00ca9\u0001\u00b5\u00db\u0011\u00f4~";
                    var5_15 = "\u0014\u0013l'S\u0015\u001e\u00ca\u00ca9\u0001\u00b5\u00db\u0011\u00f4~".length();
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
        ProjectionUtil.e = var6_12;
        ProjectionUtil.f = new Integer[21];
        ProjectionUtil.A = new ProjectionUtil();
        ProjectionUtil.z = new Matrix4f();
        ProjectionUtil.M = new Frustum(new Matrix4f(), new Matrix4f());
    }

    public static void s(boolean bl2) {
        X = bl2;
    }

    public static boolean v() {
        return X;
    }

    public static boolean P() {
        boolean bl2 = ProjectionUtil.v();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ProjectionUtil.a(numberFormatException);
        }
        return false;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x481F;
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
                throw new RuntimeException("su/catlean/ProjectionUtil", exception);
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
            ProjectionUtil.c[n11] = ProjectionUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ProjectionUtil.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ProjectionUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x64FE;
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
                throw new RuntimeException("su/catlean/ProjectionUtil", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ProjectionUtil.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ProjectionUtil.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ProjectionUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ProjectionUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ProjectionUtil.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

