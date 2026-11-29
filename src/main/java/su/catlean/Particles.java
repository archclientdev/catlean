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
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import su.catlean.ReflectionUtil04;
import su.catlean.EnumHolder04;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.ReflectionUtil15;
import su.catlean.MatrixUtil;
import su.catlean.MatrixUtil01;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil69;
import su.catlean.PolygonRenderPass;
import su.catlean.RotationUtil;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.EnumHolder105;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder111;
import su.catlean.EnumHolder115;
import su.catlean.Mc;
import su.catlean.ReflectionUtil137;
import su.catlean.ShaderManager;
import su.catlean.LambdaFn29;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class Particles
extends ModuleBase {
    @NotNull
    public static final Particles b;
    static final KProperty[] i;
    @NotNull
    private static final LambdaFn41 v;
    @NotNull
    private static final LambdaFn41 y;
    @NotNull
    private static final LambdaFn41 N;
    @NotNull
    private static final LambdaFn43 g;
    @NotNull
    private static final LambdaFn29 L;
    @NotNull
    private static final LambdaFn29 A;
    @NotNull
    private static final LambdaFn33 M;
    @NotNull
    private static final ArrayList U;
    @NotNull
    private static final ArrayList f;
    private static int[] x;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map k;
    private static final long[] l;
    private static final Integer[] m;
    private static final Map n;

    private Particles(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x507DE3207FCDL;
        long cfr_ignored_0 = 0x49BA719FE5793E9EL ^ l10;
        super(l11, "particles", CategoryRegistry.g(), null, 4, null);
    }

    private final EnumHolder111 m(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x4E85D704474CL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (EnumHolder111)((Object)v.k((short)n11, this, i[0], (short)n12, n13));
    }

    private final EnumHolder115 b(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x51D36CBABC76L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder115)((Object)y.k((short)n10, this, i[1], (short)n11, n12));
    }

    private final EnumHolder04 C(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x5B3BBC681DF1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder04)((Object)N.k((short)n10, this, i[WatermarkWidget], (short)n11, n12));
    }

    private final Color I(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x7441957ADDDFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)g.k((short)n10, this, i[3], (short)n11, n12);
    }

    private final int d(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x22A692606DFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)L.k((short)n10, this, i[4], (short)n11, n12)).intValue();
    }

    private final int G(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x7BB05D7785D5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)A.k((short)n10, this, i[5], (short)n11, n12)).intValue();
    }

    private final float w(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2A9578802105L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)M.k((short)n10, this, i[Particles.c("d", (int)30067, (long)(0x1E63204B1E1CFE6FL ^ l10))], (short)n11, n12)).floatValue();
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void U(PlayerUpdateEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [1[TRYBLOCK]], but top level block is WatermarkWidget[SWITCH]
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

    @Flow
    private final void N(Render3DEvent render3DEvent) {
        block8: {
            long l10;
            long l11 = l10 = c ^ 0x35C2AAB06E96L;
            long l12 = l11 ^ 0x30225D1571F8L;
            int n10 = (int)(l12 >>> 32);
            int n11 = (int)(l12 << 32 >>> 48);
            int n12 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0xEB88E594680L;
            long l14 = l11 ^ 0x52EE01B26AA7L;
            long l15 = l11 ^ 0x192A41BD7278L;
            long l16 = l11 ^ 0xC2A670D2A8L;
            int n13 = (int)(l16 >>> 48);
            int n14 = (int)(l16 << 16 >>> 48);
            int n15 = (int)(l16 << 32 >>> 32);
            long l17 = l11 ^ 0x5EE8D0F433E4L;
            long l18 = l11 ^ 0x337729E98325L;
            int n16 = (int)(l18 >>> 32);
            int n17 = (int)(l18 << 32 >>> 48);
            int n18 = (int)(l18 << 48 >>> 48);
            long l19 = l11 ^ 0x656F2DF8A15EL;
            long l20 = l11 ^ 0x115CAC979CBAL;
            long l21 = l11 ^ 0x48F21DD54CFL;
            Camera camera = Mc.H((short)((short)n13), (short)((short)n14), (int)n15).gameRenderer.getCamera();
            long cfr_ignored_0 = 0x11316F376A8A06F8L ^ l10;
            Intrinsics.checkNotNullExpressionValue(camera, "getMainCamera(...)");
            Camera camera2 = camera;
            CallSite callSite = ReflectionInterop.a("A", (long)-6791634834703120704L, (long)l10);
            render3DEvent.getStack().push();
            MatrixStack matrixStack = render3DEvent.getStack();
            Quaternionf quaternionf = RotationAxis.POSITIVE_Y.rotation(-ProjectionUtil.A.h());
            long cfr_ignoredFixall = 0x2020ECB5409F19F7L ^ l10;
            Intrinsics.checkNotNullExpressionValue(quaternionf, "rotation(...)");
            MatrixUtil01.A(matrixStack, (Quaternionfc)quaternionf, l14);
            CallSite callSite2 = callSite;
            MatrixStack matrixStack2 = render3DEvent.getStack();
            Quaternionf quaternionf2 = RotationAxis.POSITIVE_X.rotation(-ProjectionUtil.A.f());
            long cfr_ignored_2 = 0x56530550F679A370L ^ l10;
            Intrinsics.checkNotNullExpressionValue(quaternionf2, "rotation(...)");
            MatrixUtil01.A(matrixStack2, (Quaternionfc)quaternionf2, l14);
            VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
            long cfr_ignored_3 = 0x63DC57A3F6EA46CAL ^ l10;
            Intrinsics.checkNotNullExpressionValue(vertexFormat, "POSITION_TEX_COLOR");
            PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, U.size() + f.size(), false, 4, l15, null);
            MatrixStack matrixStack3 = new MatrixStack();
            Quaternionf quaternionf3 = RotationAxis.POSITIVE_X.rotation(ProjectionUtil.A.f());
            long cfr_ignored_4 = 0x56530550F679A370L ^ l10;
            Intrinsics.checkNotNullExpressionValue(quaternionf3, "rotation(...)");
            MatrixUtil01.A(matrixStack3, (Quaternionfc)quaternionf3, l14);
            Quaternionf quaternionf4 = RotationAxis.POSITIVE_Y.rotation(ProjectionUtil.A.h());
            long cfr_ignored_5 = 0x56530550F679A370L ^ l10;
            Intrinsics.checkNotNullExpressionValue(quaternionf4, "rotation(...)");
            MatrixUtil01.A(matrixStack3, (Quaternionfc)quaternionf4, l14);
            Quaternionf quaternionf5 = new Quaternionf().rotateYXZ(-ProjectionUtil.A.r(), ProjectionUtil.A.f(), 0.0f);
            Iterable iterable = U;
            boolean bl2 = false;
            for (Object object : iterable) {
                ReflectionUtil15 b02 = (ReflectionUtil15)object;
                boolean bl3 = false;
                try {
                    Intrinsics.checkNotNull(quaternionf5);
                    b.o(b02, matrixStack3, (Quaternionfc)quaternionf5, ib2, l21);
                    if (callSite2 == null && callSite2 == null) continue;
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            iterable = new Quaternionf().rotateYXZ(-ProjectionUtil.A.r(), 1.5708f, 0.0f);
            Iterable iterable2 = f;
            boolean bl4 = false;
            for (ReflectionUtil15 b02 : iterable2) {
                block9: {
                    Matrix4f matrix4f;
                    ReflectionUtil137 sd2 = (ReflectionUtil137)((Object)b02);
                    boolean bl5 = false;
                    try {
                        try {
                            if (callSite2 != null) break block8;
                            if (callSite2 != null) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (!ProjectionUtil.A.p().intersectPoint((double)sd2.Q(), (double)sd2.i(), (double)sd2.d())) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    matrixStack3.push();
                    matrixStack3.translate((double)sd2.Q() - camera2.getCameraPos().x, (double)sd2.i() - camera2.getCameraPos().y, (double)sd2.d() - camera2.getCameraPos().z);
                    Intrinsics.checkNotNull(iterable);
                    MatrixUtil01.A(matrixStack3, (Quaternionfc)iterable, l14);
                    long cfr_ignored_6 = 0x4520519192AE7FBDL ^ l10;
                    Intrinsics.checkNotNullExpressionValue(matrixStack3.peek().getPositionMatrix(), "pose(...)");
                    float f10 = RenderUtil.E.j(l20, Math.max(1, sd2.f() - 1), sd2.f());
                    float f11 = 1.0f - f10 / 15.0f;
                    Color color = RenderUtil.E.e(l17, sd2.P(), f11);
                    float f12 = 0.5f + 1.0f * (f10 / 15.0f);
                    EnumHolder105 q72 = EnumHolder105.CIRCLE;
                    matrixStack3.translate((double)(-f12) / WatermarkWidget.0, (double)(-f12) / WatermarkWidget.0, -0.01);
                    ib2.A(matrix4f, n10, 0.0f, (char)n11, f12, n12, 0.0f).k(n16, q72.n(), q72.q(), (short)n17, (char)n18).N(color, l13);
                    ib2.A(matrix4f, n10, f12, (char)n11, f12, n12, 0.0f).k(n16, q72.Z(), q72.q(), (short)n17, (char)n18).N(color, l13);
                    ib2.A(matrix4f, n10, f12, (char)n11, 0.0f, n12, 0.0f).k(n16, q72.Z(), q72.k(), (short)n17, (char)n18).N(color, l13);
                    ib2.A(matrix4f, n10, 0.0f, (char)n11, 0.0f, n12, 0.0f).k(n16, q72.n(), q72.k(), (short)n17, (char)n18).N(color, l13);
                    matrixStack3.pop();
                }
                if (callSite2 == null) continue;
                break;
            }
            long cfr_ignored_7 = 0xADEEDC515A3542AL ^ l10;
            long cfr_ignored_8 = 0x165CD59ADB884492L ^ l10;
            PolygonRenderPass.j(ib2, ShaderManager.S.H(), null, l19, null, render3DEvent.getStack().peek().getPositionMatrix(), null, MapsKt.mapOf(TuplesKt.AutoArmor("Sampler0", Mc.H((short)n13, (short)n14, n15).getTextureManager().getTexture(ReflectionUtil04.o()).getGlTextureView())), 22, null);
            render3DEvent.getStack().pop();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean U(ReflectionUtil15 var1Fixall, long var2_2) {
        block77: {
            block78: {
                block75: {
                    block76: {
                        block72: {
                            block73: {
                                block74: {
                                    block71: {
                                        block69: {
                                            block70: {
                                                block68: {
                                                    block67: {
                                                        block66: {
                                                            block64: {
                                                                block65: {
                                                                    block62: {
                                                                        block63: {
                                                                            block61: {
                                                                                block60: {
                                                                                    block58: {
                                                                                        EnumHolder135 = var2_2 = Particles.c ^ var2_2;
                                                                                        var4_3 = EnumHolder135 ^ 133143588054761L;
                                                                                        var6_4 = EnumHolder135 ^ 8035869525288L;
                                                                                        var8_5 = EnumHolder135 ^ 96439060424251L;
                                                                                        var10_6 = EnumHolder135 ^ 78363242326384L;
                                                                                        var12_7 = EnumHolder135 ^ 54742130796281L;
                                                                                        Proxy = EnumHolder135 ^ 96139054266803L;
                                                                                        var14_8 = (int)(Proxy >>> 32);
                                                                                        var15_9 = (int)(Proxy << 32 >>> 48);
                                                                                        var16_10 = (int)(Proxy << 48 >>> 48);
                                                                                        var17_11 = EnumHolder135 ^ 9591411513885L;
                                                                                        ShaderManager = EnumHolder135 ^ 9933413796825L;
                                                                                        var19_12 = (int)(ShaderManager >>> 48);
                                                                                        var20_13 = (int)(ShaderManager << 16 >>> 48);
                                                                                        var21_14 = (int)(ShaderManager << 32 >>> 32);
                                                                                        var22_15 = ReflectionInterop.a("A", (long)498880342144426387L, (long)var2_2);
                                                                                        try {
                                                                                            block59: {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (var22_15 != null) break block58;
                                                                                                            if (Mc.f(var6_4).squaredDistanceTo((double)var1Fixall.u(), (double)var1Fixall.g(), (double)var1Fixall.P()) > 4096.0) break block59;
                                                                                                        }
                                                                                                        catch (NumberFormatException Internal36) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        ReflectionUtil156 = (int)var1Fixall.K();
                                                                                                        if (var22_15 != null) break block60;
                                                                                                    }
                                                                                                    catch (NumberFormatException EnumHolder136) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    if (var2_2 <= 0L) break block60;
                                                                                                    if (ReflectionUtil156 != 0) {
                                                                                                    }
                                                                                                    ** GOTO lbl56
                                                                                                }
                                                                                                catch (NumberFormatException EnumHolder137) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            var1Fixall.U(var1Fixall.N() - Particles.c("d", (int)20541, (long)(2642113477698129872L ^ var2_2)));
                                                                                        }
                                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        if (var2_2 < 0L || var22_15 == null) break block61;
lbl56:
                                                                                        // WatermarkWidget sources

                                                                                        ReflectionUtil156 = var1Fixall.N();
                                                                                    }
                                                                                    catch (NumberFormatException RenderUtil08) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                var23_16 = ReflectionUtil156;
                                                                                var1Fixall.U(var23_16 + -1);
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    ItemUtil10 = var1Fixall;
                                                                                    if (var2_2 <= 0L || var22_15 != null) break block62;
                                                                                    if (ItemUtil10.N() >= 0) break block63;
                                                                                }
                                                                                catch (NumberFormatException v10) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                return true;
                                                                            }
                                                                            catch (NumberFormatException v11) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        var1Fixall.o(var1Fixall.u());
                                                                        var1Fixall.O(var1Fixall.g());
                                                                        var1Fixall.T(var1Fixall.P());
                                                                        var1Fixall.E(var1Fixall.u() + var1Fixall.D());
                                                                        var1Fixall.k(var1Fixall.g() + var1Fixall.i());
                                                                        var1Fixall.B(var1Fixall.P() + var1Fixall.X());
                                                                        var1Fixall.M(var1Fixall.O());
                                                                        ItemUtil10 = var1Fixall;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            ItemUtil10.d(var1Fixall.O() + var1Fixall.h());
                                                                            v12 = this.C(var4_3);
                                                                            v13 = EnumHolder04.FALLING_STARS;
                                                                            v14 = var22_15;
                                                                            if (var2_2 > 0L) {
                                                                                if (v14 != null) break block64;
                                                                                if (v12 == v13) break block65;
                                                                            }
                                                                            ** GOTO lbl122
                                                                        }
                                                                        catch (NumberFormatException v15) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        var1Fixall.D(var1Fixall.D() * 0.9f);
                                                                        var1Fixall.S(var1Fixall.X() * 0.9f);
                                                                    }
                                                                    catch (NumberFormatException v16) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                v12 = this.C(var4_3);
                                                                v13 = EnumHolder04.FLY;
                                                            }
                                                            try {
                                                                try {
                                                                    if (var2_2 < 0L) break block66;
                                                                    v14 = var22_15;
lbl122:
                                                                    // WatermarkWidget sources

                                                                    if (v14 != null) break block66;
                                                                    if (v12 != v13) {
                                                                    }
                                                                    ** GOTO lbl155
                                                                }
                                                                catch (NumberFormatException v17) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v12 = this.C(var4_3);
                                                                v13 = EnumHolder04.RAIN;
                                                            }
                                                            catch (NumberFormatException v18) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    if (v12 != v13) break block67;
                                                                    v19 = var1Fixall;
                                                                    if (var2_2 <= 0L || var22_15 != null) break block68;
                                                                }
                                                                catch (NumberFormatException v20) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (!v19.K()) break block67;
                                                            }
                                                            catch (NumberFormatException v21) {
                                                                throw new NumberFormatException();
                                                            }
lbl155:
                                                            // WatermarkWidget sources

                                                            var1Fixall.U(var1Fixall.i() * 0.9f);
                                                        }
                                                        catch (NumberFormatException v22) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    v19 = var1Fixall;
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            v23 = var1Fixall.i();
                                                            v24 = this.C(var4_3);
                                                            v25 = EnumHolder04.RAIN;
                                                            if (var2_2 < 0L || var22_15 != null) break block69;
                                                            if (v24 != v25) break block70;
                                                        }
                                                        catch (NumberFormatException v26) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (!var1Fixall.K()) break block70;
                                                    }
                                                    catch (NumberFormatException v27) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v28 = 0.08f;
                                                    break block71;
                                                }
                                                catch (NumberFormatException v29) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v24 = this.C(var4_3);
                                            v25 = EnumHolder04.RAIN;
                                        }
                                        try {
                                            v28 = v24 == v25 ? 0.02f : 0.001f;
                                        }
                                        catch (NumberFormatException v30) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    v19.U(v23 - v28);
                                                    v31 = var1Fixall;
                                                    if (var22_15 != null) break block72;
                                                    if (!(v31.g() - this.w(var17_11) < var1Fixall.v())) break block73;
                                                }
                                                catch (NumberFormatException v32) {
                                                    throw new NumberFormatException();
                                                }
                                                v31 = var1Fixall;
                                                if (var2_2 <= 0L || var22_15 != null) break block72;
                                            }
                                            catch (NumberFormatException v33) {
                                                throw new NumberFormatException();
                                            }
                                            if (v31.K()) break block73;
                                        }
                                        catch (NumberFormatException v34) {
                                            throw new NumberFormatException();
                                        }
                                        if (this.C(var4_3) != EnumHolder04.RAIN) break block73;
                                    }
                                    catch (NumberFormatException v35) {
                                        throw new NumberFormatException();
                                    }
                                    var1Fixall.U(-var1Fixall.i() / 4.0f);
                                    var1Fixall.z(true);
                                    var1Fixall.U((int)Particles.c("d", (int)23766, (long)(6350844455092716338L ^ var2_2)));
                                    var1Fixall.D(ReflectionUtil69.Y(-0.2f, (short)var19_12, 0.2f, false, (char)var20_13, 4, var21_14, null));
                                    var1Fixall.S(ReflectionUtil69.Y(-0.2f, (short)var19_12, 0.2f, false, (char)var20_13, 4, var21_14, null));
                                    var23_16 = 5;
                                    var24_17 = 0;
                                    block52: while (var24_17 < var23_16) {
                                        var25_18 = var24_17++;
                                        var26_19 = false;
                                        try {
                                            v36 = RotationUtil.l.y(new MatrixUtil(EnumHolder105.FIREFLY, new Vec3d((double)var1Fixall.u(), (double)var1Fixall.v(), (double)var1Fixall.P()), 0.0f, 0.1f, var12_7, (int)Particles.c("d", (int)15863, (long)(5608602592393749021L ^ var2_2)), new Vec3d(Math.random() / (double)WatermarkWidget.0f - (double)0.25f, Math.random() / (double)4.0f, Math.random() / (double)WatermarkWidget.0f - (double)0.25f), ColorPalette.I.Z(var10_6, var25_18 * Particles.c("d", (int)20404, (long)(1914705826745749592L ^ var2_2))), 0.0f, 0.0f, false, (int)Particles.c("d", (int)1132, (long)(8726504018537667467L ^ var2_2)), null));
                                            if (var2_2 < 0L) break block73;
                                            while (var22_15 == null) {
                                                if (var22_15 == null) continue block52;
                                                if (var2_2 < 0L) continue;
                                                break block52;
                                            }
                                            break block74;
                                        }
                                        catch (NumberFormatException v37) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    var1Fixall.V(ReflectionUtil69.h(var8_5, RangesKt.rangeTo(-20.0f, 20.0f), false, WatermarkWidget, null));
                                }
                                v36 = Particles.f.add(new ReflectionUtil137(var14_8, var15_9, var1Fixall.u(), var1Fixall.v(), var1Fixall.P(), (char)var16_10, 0, var1Fixall.c()));
                            }
                            v31 = var1Fixall;
                        }
                        try {
                            try {
                                v38 = (double)var1Fixall.u() - Mc.f(var6_4).getX();
                                if (var2_2 >= 0L) {
                                    v39 = var1Fixall.P();
                                    if (var22_15 != null) break block75;
                                    v38 = Math.hypot(v38, (double)v39 - Mc.f(var6_4).getZ());
                                }
                                if (this.C(var4_3) != EnumHolder04.RAIN) break block76;
                            }
                            catch (NumberFormatException v40) {
                                throw new NumberFormatException();
                            }
                            v39 = 1024.0f;
                            break block75;
                        }
                        catch (NumberFormatException v41) {
                            throw new NumberFormatException();
                        }
                    }
                    v39 = 2304.0f;
                }
                try {
                    cfr_temp_0 = v38 - (double)v39;
                    v42 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    if (var22_15 != null) break block77;
                    if (v42 >= 0) break block78;
                }
                catch (NumberFormatException v43) {
                    throw new NumberFormatException();
                }
                v42 = (double)true;
                break block77;
            }
            v42 = (double)false;
        }
        v31.o((boolean)v42);
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void o(ReflectionUtil15 b02, MatrixStack matrixStack, Quaternionfc quaternionfc, PolygonRenderPass ib2, long l10) {
        block28: {
            Color color;
            Matrix4f matrix4f;
            double d10;
            double d11;
            double d12;
            long l11;
            int n10;
            int n11;
            int n12;
            long l12;
            int n13;
            int n14;
            int n15;
            long l13;
            long l14;
            int n16;
            int n17;
            int n18;
            long l15;
            block27: {
                ReflectionUtil15 b03;
                block25: {
                    block26: {
                        MatrixStack matrixStack2;
                        CallSite callSite;
                        block22: {
                            block23: {
                                long l16;
                                int n19;
                                int n20;
                                int n21;
                                long l17;
                                block29: {
                                    block21: {
                                        boolean bl2;
                                        block20: {
                                            long l18 = l10 = c ^ l10;
                                            l15 = l18 ^ 0x3ECC66881B92L;
                                            long l19 = l18 ^ 0x52E70073EBD0L;
                                            n18 = (int)(l19 >>> 32);
                                            n17 = (int)(l19 << 32 >>> 48);
                                            n16 = (int)(l19 << 48 >>> 48);
                                            l14 = l18 ^ 0x6C7DD33FDCA8L;
                                            l17 = l18 ^ 0x302B5CD4F08FL;
                                            long l20 = l18 ^ 0x6207FB164880L;
                                            n21 = (int)(l20 >>> 48);
                                            n20 = (int)(l20 << 16 >>> 48);
                                            n19 = (int)(l20 << 32 >>> 32);
                                            l13 = l18 ^ 0x3C2D8D92A9CCL;
                                            long l21 = l18 ^ 0x51B2748F190DL;
                                            n15 = (int)(l21 >>> 32);
                                            n14 = (int)(l21 << 32 >>> 48);
                                            n13 = (int)(l21 << 48 >>> 48);
                                            l12 = l18 ^ 0x4F62A2602766L;
                                            l16 = l18 ^ 0x7399F1F10692L;
                                            long l22 = l18 ^ 0x2B720DE4412FL;
                                            n12 = (int)(l22 >>> 32);
                                            n11 = (int)(l22 << 32 >>> 48);
                                            n10 = (int)(l22 << 48 >>> 48);
                                            l11 = l18 ^ 0x2CC226AFE3BBL;
                                            callSite = ReflectionInterop.a("A", (long)4293943498811153640L, (long)l10);
                                            try {
                                                try {
                                                    bl2 = b02.Q();
                                                    if (callSite != null) break block20;
                                                    if (!bl2) break block21;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                bl2 = ProjectionUtil.A.p().intersectPoint((double)b02.u(), (double)b02.g(), (double)b02.P());
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        if (bl2) break block29;
                                    }
                                    return;
                                }
                                Camera camera = Mc.H((short)((short)n21), (short)((short)n20), (int)n19).gameRenderer.getCamera();
                                Intrinsics.checkNotNullExpressionValue(camera, (String)((Object)Particles.b("a", (int)6935, (long)(0x2FA9000B19278E62L ^ l10))));
                                Camera camera2 = camera;
                                d12 = RenderUtil.E.j(l16, b02.d(), b02.u());
                                d11 = RenderUtil.E.j(l16, b02.o(), b02.g());
                                d10 = RenderUtil.E.j(l16, b02.I(), b02.P());
                                try {
                                    try {
                                        matrixStack.push();
                                        matrixStack.translate(d12 - camera2.getCameraPos().x, d11 - camera2.getCameraPos().y, d10 - camera2.getCameraPos().z);
                                        if (l10 >= 0L) {
                                            matrixStack2 = matrixStack;
                                            if (callSite != null) break block22;
                                            MatrixUtil01.A(matrixStack2, quaternionfc, l17);
                                        }
                                        if (this.C(l15) != EnumHolder04.RAIN) break block23;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    Quaternionf quaternionf = RotationAxis.POSITIVE_Z.rotationDegrees(RenderUtil.E.j(l16, b02.R(), b02.O()));
                                    Intrinsics.checkNotNullExpressionValue(quaternionf, (String)((Object)Particles.b("a", (int)8356, (long)(0x7C9793770339B5C1L ^ l10))));
                                    MatrixUtil01.A(matrixStack, (Quaternionfc)quaternionf, l17);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            matrixStack2 = matrixStack;
                        }
                        Matrix4f matrix4f2 = matrixStack2.peek().getPositionMatrix();
                        Intrinsics.checkNotNullExpressionValue(matrix4f2, (String)((Object)Particles.b("a", (int)19907, (long)(0x68E77451937F58AFL ^ l10))));
                        matrix4f = matrix4f2;
                        float f10 = (float)b02.N() / (float)b02.E();
                        try {
                            block24: {
                                try {
                                    try {
                                        if (this.C(l15) != EnumHolder04.RAIN) break block24;
                                        b03 = b02;
                                        if (callSite != null) break block25;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (!b03.K()) break block26;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            color = RenderUtil.E.e(l13, b02.c(), f10);
                            break block27;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    b03 = b02;
                }
                color = b03.c();
            }
            Color color2 = color;
            matrixStack.translate((double)(-this.w(l12)) / WatermarkWidget.0, (double)(-this.w(l12)) / WatermarkWidget.0, -0.01);
            EnumHolder105 q72 = this.m(n12, (short)n11, (short)n10).A();
            try {
                ib2.A(matrix4f, n18, 0.0f, (char)n17, this.w(l12), n16, 0.0f).k(n15, q72.n(), q72.q(), (short)n14, (char)n13).N(color2, l14);
                ib2.A(matrix4f, n18, this.w(l12), (char)n17, this.w(l12), n16, 0.0f).k(n15, q72.Z(), q72.q(), (short)n14, (char)n13).N(color2, l14);
                ib2.A(matrix4f, n18, this.w(l12), (char)n17, 0.0f, n16, 0.0f).k(n15, q72.Z(), q72.k(), (short)n14, (char)n13).N(color2, l14);
                ib2.A(matrix4f, n18, 0.0f, (char)n17, 0.0f, n16, 0.0f).k(n15, q72.n(), q72.k(), (short)n14, (char)n13).N(color2, l14);
                matrixStack.pop();
                if (b02.K() || this.C(l15) != EnumHolder04.RAIN) break block28;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            float f11 = RangesKt.coerceIn((float)b02.N() / 20.0f, 0.0f, 1.0f);
            ProjectionUtil.A.b(new Vec3d(d12, d11, d10), new Vec3d(d12, d11 + (double)3, d10), RenderUtil.E.e(l13, color2, f11 / 3.0f), l11, RenderUtil.E.e(l13, color2, 0.0f));
        }
    }

    private static final boolean Y() {
        boolean bl2;
        long l10 = c ^ 0x54B40057E732L;
        long l11 = l10 ^ 0x379741DBA999L;
        try {
            bl2 = b.b(l11) == EnumHolder115.CUSTOM;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean o(ReflectionUtil15 b02) {
        long l10 = c ^ 0x78D7A7875888L;
        long l11 = l10 ^ 0xE41A2275FAAL;
        long cfr_ignored_0 = 0x75FF6A6BA07A4294L ^ l10;
        Intrinsics.checkNotNullParameter(b02, "it");
        return b.U(b02, l11);
    }

    private static final boolean z(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean m(ReflectionUtil137 sd2) {
        int n10;
        block4: {
            block5: {
                long l10 = c ^ 0x56159940C077L;
                long cfr_ignored_0 = 0x5D5CD7641C96E15BL ^ l10;
                Intrinsics.checkNotNullParameter(sd2, "it");
                CallSite callSite = ReflectionInterop.a("A", (long)1107366327496648737L, (long)l10);
                int n11 = sd2.f();
                sd2.S(n11 + 1);
                CallSite callSite2 = callSite;
                try {
                    try {
                        n10 = n11;
                        if (callSite2 != null) break block4;
                        long cfr_ignoredFixall = 0x7ACBB826F964DE68L ^ l10;
                        if (n10 <= 15) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = 1;
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private static final boolean T(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    public static final EnumHolder04 v(long a10, Particles $this) {
        long l10 = (a10 = c ^ a10) ^ 0x274803A0DEDDL;
        return $this.C(l10);
    }

    public static final int X(long a10, Particles $this) {
        long l10 = (a10 = c ^ a10) ^ 0x4B70D2A9707EL;
        return $this.G(l10);
    }

    public static final EnumHolder115 H(Particles $this, long a10) {
        long l10 = (a10 = c ^ a10) ^ 0x17F6AE6B20B2L;
        return $this.b(l10);
    }

    public static final Color j(long a10, Particles $this) {
        long l10 = (a10 = c ^ a10) ^ 0x2CCD74AE90FEL;
        return $this.I(l10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Particles.c = KeyCombiner.a(-1946330761185355368L, 7019465874679985852L, MethodHandles.lookup().lookupClass()).a(28465156872011L);
                        EnumHolder135 = var20 = Particles.c ^ 64409554850297L;
                        var22Fixall = EnumHolder135 ^ 57477999423864L;
                        var24_2 = EnumHolder135 ^ 66206107989320L;
                        var26_3 = EnumHolder135 ^ 36338635683917L;
                        var28_4 = EnumHolder135 ^ 78330267648937L;
                        var30_5 = EnumHolder135 ^ 41176246289052L;
                        Particles.k = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)-2393493400338170868L, (long)var20);
                        var11_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_7 = 1; var12_7 < 8; ++var12_7) {
                            Internal36 = Internal36;
                            Internal36[var12_7] = (byte)(var20 << var12_7 * 8 >>> 56);
                        }
                        var11_6.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_8 = new String[35];
                        var16_9 = 0;
                        var15_10 = "\u00b6i\u00ef\u00d1(\u0089\u0018}@~h\u00d4\u0081U\u0086{\u009f\u00f7\u00c3#\u00d2\u008ab$/4\u00c2\u009f\u00c1\u0080\u008a\t \u00c4P\u00f3[\u00c9\u00ef\u00d9\u0087\u0004\u0096\u0081\u009f\u0019\u00eb\f\u00b3e,\u00ba\u000f\u00eb\u0004\u00ec\u00d6\r\u00c20$\u00cd\u00c2\u00eb\u0085 o\u00ac\u008f\t\u00b2\u00c7\u00d3\u00c3L\u00199w\u00c0\u00cd\u0082\u00feA\u00ce\u001b\u008f\u00a0j\u001c\u00fb\u00f8\u0004\u00aa\u00a6\t't=\u0010g\u00a2\u00bb\u00e8.\u00f5:\u00dc\u00ee\u0004\u00ff\u00ab\u00ae\u009d\u00ee\u00a3\u0010\u00a5f'\u00035\u00afU\u0097\u00c1!\u00a5\u0017\u0011\u001bh-\u0010b\\\u00a2\u0010\u008b*-\u00cc\u00ac\u0014\u00fa\u0013\u00bc\u00daL\u009e\u0010\u00d3bL@r\u00a66{N\u001d3(T\u009d\u00a2j\u0018\u00cd;,\u0003u\u00fd-ik\u0095|\u00b5\u00eb^<\u00f7\u0003B\u0091\u009fH\u00b8\fj \u00e3\u000f\u00e0J\u00eb\u00b3.G\u0018\u00a09r$?O\u0014\u00f1\u00e5\u0099\u00f6\u00d6>X\u00e9\u00e4\u0087\u00cc\u00be\u0086Q\n>\u0010s\u00e4\u000b\u00b4-\u001e\u00f6\u00b3\u0085T\u00c2l&~t\u00068\u00d8\u00c6\u0081\u00e60TZ>e\u00bf\u008cqw%\u00bc\u00b3p\u00e0\u00bdK\u00a6$\u00da\u00f1\u0098\u0089\u00f1\u00d1\u00cc\u00fe\u00a1U\u0018\u00e85\u001f:\u00db\u00d4\u0097.\"FL:\u00db\u00c5\u0089!\u009fh\u009c\u00e2W\u00db\u00d6(T_\u00f9g\u008c\u00d1Zi\u00de\u0016\u00f9\u0087\u001a?T\u00e1\u00b8\u00d1Qw\u0086Z\u00c5h\u0017\u0002\u00e1\u0007\u00bd\u00a0F\u00b6\u0093\u00e5\u00c9*\u00f6H\u0099X\u0010\u00e7@\u001f\u007f\u00ac\u0097E\u0097\u00c0\u00bdav\u00fa\u00f4;\"(\u00a0?}\u00fd4s\u00b5V\u00ab}=\u0016\u00b3\u0098\u00ba{\u00be\u00efVv\u00df'\u00e9D\u0016[%\u00a61.J:o\u00e4k\u00a7\\\u00baE] \u0082?\u008di1\u00bd\u0082to\u0093\u000b\u0014+\u00b1d\u008d\u000b\u00b6E\u00bcU\u00f0m\u00a0\u00b1B\u0003\u00a5Pf\u00db\u00e6\u0010\u00fbG\u00bb\u0011\u0001B\u00ef(\u008e\u00d4\u00f5\u0096\u0007]9;\u0010\u00c1S\u00d7\u00be\u001f\u00acw\u00e5fR\u00d9`\u00b2\u00aa\u00f2\u00f6\u0010\u00945a,*:j\\\u009d\u0000\u00e243K\u001a\u001e \u00fdQ\u00df\u00cfenI\u008a6S\u00fb|\u0083b\u0080;\u00ba\u008f\u0086_\u00b3q\u0087\u00d5\u00bc\fh\u00bc\u0099b\u00eb\u00fd\u0018]\u00bf\u009f\u00b0[\u00f3\u00b7\u0097\u001c4p\u001f\u00bbQE\u00c9\u00b8\u00fa2\u0098\u00c3R`\u0004\u0018\u00f7\u0007\r,\u009eT\u0098\u0082\u009b\u008c8d\u001d|\u001dx\u00963qF\u00be\u009fp\u0015(\u00f2\u00c4\u009e\u00a7\u00ca\u00e4\u0004\f\u00c8\u000f\u00f3\u0007\u00a4\u0085\u0092\u00a1\u00b7\u00df\u00ba\u00e2m!\u0090\u0088\u00e3\u00c5%$\u00cf\u0016\u00e8\u0095\u009d\u00e0\u000e\u00e8\"(\u00cb< \u001f\u00ca\u00a6(\u0005\u009b!\u00a5\u0000Wu\u0002\u00eb\u008a\u0098\u00e86\u00c5\u00e6\u001c8]>\u000ePv\u00dd\u00be.\u00dd\u00f2D8^\u00fc\u00fa`\u00d2Q\u00be\u00d5\u00c9\u00ac\u00fc\u00bfL\u00fc\u00ab\u0092\u00a7\u00a0l\u00fe\b!'\u00e2/o\u00e6F\u001f\u00c0\u00c0p\u00b4\u00ff\u00a1#\u0087\u00fa\u00e0\u008a2}h\u00ee\u00a0b\u00a5\u00c2\u00b5<A(\u0093\u00fd\u0010d\u0090\u0016\u0091h\u00c8\u001b\u00c5\u00b88\u0091'\u00fe=i\u00de#\u0088Eo\u00d2\u001c\u00e9\u0091$\u00baMU\u009b\u00d2|fe\u00cc\u00d8J\u00c0)c\u00b7\u00c9>4Q\u00b7\u00ec\u00dd\u00833\u00d8\u00a2\u00c8\u00a3Aoc7\u00a1\u00c0\t\u00f1\u00f8nB\u00b6\u00dc\u00c5\u00cf\u00ea~\u00f0\u00c7gu\u00d2\u00d7)\u00fcJ\u00d9\u00ee\u0012F\u00d2\u0003Z&8\u00923\u00ab\u009ef\u0004cg\u0002\u00d3[\u00c9\u008c\u0086I\u00d0\u0018\u00f7\u00be\u00c7\u00d2\u0005\u008a3+\u000bgQ\u00db\u00f2\u00f2r\u0081\u00a8x\u0092\u009f2r\u000bu\n\u009a\u00af@\u0004\"\\\u00d0\u001b\u009c\u0086\u00d4`\u0092\u0000\u00d4\u00aa8&d3\u008e.\b\u00ce\u00bc\u00e9Nn\u00b2\u007f85\u00dd\u00bd\u0084\u00ac\u008a\u00bd\u00cd\u00faW9\u00d1(vgo\tAt\u0084\u0014\u00a6\u0093\u00c8*\u00dbr\r43\u00e2-%\u000b\u009e!\u00f5\u00cab\u00e3-D U\u000304d\u0002A-Z\u00d7\u00a9\bcx\u00c5z\u00f4k\u00bb\u00cd\u000e(\u00e7\u00d3\u00d6\u00b6>eR\u00d9\u007f\u0087\u0010\u00c7\u00c3\u001b\u00154G\u0090'\u00f4.\u00e0\u00fe\u001eX~\u00b9\u0010\u00f1\u008d\u0012p8\u0007.\u00ca\u00bd\u0010p,U\u009f\u00ec\u0098(\u00f43;\u00ce\u0091q?GZ\u00e1\u00ea.\u00c7a\u00c7\u00e3q\u0081\u0088\u008f\u00c0\u00a9A\u0014\u00d4f\u0093\u00bd.U\u0094k\u0088k\u000e\u00f4\u0080\u00a7\u0017\u00bc\u0010LPv\u00d5\u008f\u009b\u00d9\u00a0=\u00d0F9\u00a2\u00f9\u00b1\u00a7\u0010\u00b0h\u00be\u00df'\u00d0\u00f3\u00942\u0005\u0004(O\u0097\u001a\u00db\u0010Q3\u0080aBm.\u00e5\u00be?Nl\u00dat\u008b\u00e5";
                        var17_11 = "\u00b6i\u00ef\u00d1(\u0089\u0018}@~h\u00d4\u0081U\u0086{\u009f\u00f7\u00c3#\u00d2\u008ab$/4\u00c2\u009f\u00c1\u0080\u008a\t \u00c4P\u00f3[\u00c9\u00ef\u00d9\u0087\u0004\u0096\u0081\u009f\u0019\u00eb\f\u00b3e,\u00ba\u000f\u00eb\u0004\u00ec\u00d6\r\u00c20$\u00cd\u00c2\u00eb\u0085 o\u00ac\u008f\t\u00b2\u00c7\u00d3\u00c3L\u00199w\u00c0\u00cd\u0082\u00feA\u00ce\u001b\u008f\u00a0j\u001c\u00fb\u00f8\u0004\u00aa\u00a6\t't=\u0010g\u00a2\u00bb\u00e8.\u00f5:\u00dc\u00ee\u0004\u00ff\u00ab\u00ae\u009d\u00ee\u00a3\u0010\u00a5f'\u00035\u00afU\u0097\u00c1!\u00a5\u0017\u0011\u001bh-\u0010b\\\u00a2\u0010\u008b*-\u00cc\u00ac\u0014\u00fa\u0013\u00bc\u00daL\u009e\u0010\u00d3bL@r\u00a66{N\u001d3(T\u009d\u00a2j\u0018\u00cd;,\u0003u\u00fd-ik\u0095|\u00b5\u00eb^<\u00f7\u0003B\u0091\u009fH\u00b8\fj \u00e3\u000f\u00e0J\u00eb\u00b3.G\u0018\u00a09r$?O\u0014\u00f1\u00e5\u0099\u00f6\u00d6>X\u00e9\u00e4\u0087\u00cc\u00be\u0086Q\n>\u0010s\u00e4\u000b\u00b4-\u001e\u00f6\u00b3\u0085T\u00c2l&~t\u00068\u00d8\u00c6\u0081\u00e60TZ>e\u00bf\u008cqw%\u00bc\u00b3p\u00e0\u00bdK\u00a6$\u00da\u00f1\u0098\u0089\u00f1\u00d1\u00cc\u00fe\u00a1U\u0018\u00e85\u001f:\u00db\u00d4\u0097.\"FL:\u00db\u00c5\u0089!\u009fh\u009c\u00e2W\u00db\u00d6(T_\u00f9g\u008c\u00d1Zi\u00de\u0016\u00f9\u0087\u001a?T\u00e1\u00b8\u00d1Qw\u0086Z\u00c5h\u0017\u0002\u00e1\u0007\u00bd\u00a0F\u00b6\u0093\u00e5\u00c9*\u00f6H\u0099X\u0010\u00e7@\u001f\u007f\u00ac\u0097E\u0097\u00c0\u00bdav\u00fa\u00f4;\"(\u00a0?}\u00fd4s\u00b5V\u00ab}=\u0016\u00b3\u0098\u00ba{\u00be\u00efVv\u00df'\u00e9D\u0016[%\u00a61.J:o\u00e4k\u00a7\\\u00baE] \u0082?\u008di1\u00bd\u0082to\u0093\u000b\u0014+\u00b1d\u008d\u000b\u00b6E\u00bcU\u00f0m\u00a0\u00b1B\u0003\u00a5Pf\u00db\u00e6\u0010\u00fbG\u00bb\u0011\u0001B\u00ef(\u008e\u00d4\u00f5\u0096\u0007]9;\u0010\u00c1S\u00d7\u00be\u001f\u00acw\u00e5fR\u00d9`\u00b2\u00aa\u00f2\u00f6\u0010\u00945a,*:j\\\u009d\u0000\u00e243K\u001a\u001e \u00fdQ\u00df\u00cfenI\u008a6S\u00fb|\u0083b\u0080;\u00ba\u008f\u0086_\u00b3q\u0087\u00d5\u00bc\fh\u00bc\u0099b\u00eb\u00fd\u0018]\u00bf\u009f\u00b0[\u00f3\u00b7\u0097\u001c4p\u001f\u00bbQE\u00c9\u00b8\u00fa2\u0098\u00c3R`\u0004\u0018\u00f7\u0007\r,\u009eT\u0098\u0082\u009b\u008c8d\u001d|\u001dx\u00963qF\u00be\u009fp\u0015(\u00f2\u00c4\u009e\u00a7\u00ca\u00e4\u0004\f\u00c8\u000f\u00f3\u0007\u00a4\u0085\u0092\u00a1\u00b7\u00df\u00ba\u00e2m!\u0090\u0088\u00e3\u00c5%$\u00cf\u0016\u00e8\u0095\u009d\u00e0\u000e\u00e8\"(\u00cb< \u001f\u00ca\u00a6(\u0005\u009b!\u00a5\u0000Wu\u0002\u00eb\u008a\u0098\u00e86\u00c5\u00e6\u001c8]>\u000ePv\u00dd\u00be.\u00dd\u00f2D8^\u00fc\u00fa`\u00d2Q\u00be\u00d5\u00c9\u00ac\u00fc\u00bfL\u00fc\u00ab\u0092\u00a7\u00a0l\u00fe\b!'\u00e2/o\u00e6F\u001f\u00c0\u00c0p\u00b4\u00ff\u00a1#\u0087\u00fa\u00e0\u008a2}h\u00ee\u00a0b\u00a5\u00c2\u00b5<A(\u0093\u00fd\u0010d\u0090\u0016\u0091h\u00c8\u001b\u00c5\u00b88\u0091'\u00fe=i\u00de#\u0088Eo\u00d2\u001c\u00e9\u0091$\u00baMU\u009b\u00d2|fe\u00cc\u00d8J\u00c0)c\u00b7\u00c9>4Q\u00b7\u00ec\u00dd\u00833\u00d8\u00a2\u00c8\u00a3Aoc7\u00a1\u00c0\t\u00f1\u00f8nB\u00b6\u00dc\u00c5\u00cf\u00ea~\u00f0\u00c7gu\u00d2\u00d7)\u00fcJ\u00d9\u00ee\u0012F\u00d2\u0003Z&8\u00923\u00ab\u009ef\u0004cg\u0002\u00d3[\u00c9\u008c\u0086I\u00d0\u0018\u00f7\u00be\u00c7\u00d2\u0005\u008a3+\u000bgQ\u00db\u00f2\u00f2r\u0081\u00a8x\u0092\u009f2r\u000bu\n\u009a\u00af@\u0004\"\\\u00d0\u001b\u009c\u0086\u00d4`\u0092\u0000\u00d4\u00aa8&d3\u008e.\b\u00ce\u00bc\u00e9Nn\u00b2\u007f85\u00dd\u00bd\u0084\u00ac\u008a\u00bd\u00cd\u00faW9\u00d1(vgo\tAt\u0084\u0014\u00a6\u0093\u00c8*\u00dbr\r43\u00e2-%\u000b\u009e!\u00f5\u00cab\u00e3-D U\u000304d\u0002A-Z\u00d7\u00a9\bcx\u00c5z\u00f4k\u00bb\u00cd\u000e(\u00e7\u00d3\u00d6\u00b6>eR\u00d9\u007f\u0087\u0010\u00c7\u00c3\u001b\u00154G\u0090'\u00f4.\u00e0\u00fe\u001eX~\u00b9\u0010\u00f1\u008d\u0012p8\u0007.\u00ca\u00bd\u0010p,U\u009f\u00ec\u0098(\u00f43;\u00ce\u0091q?GZ\u00e1\u00ea.\u00c7a\u00c7\u00e3q\u0081\u0088\u008f\u00c0\u00a9A\u0014\u00d4f\u0093\u00bd.U\u0094k\u0088k\u000e\u00f4\u0080\u00a7\u0017\u00bc\u0010LPv\u00d5\u008f\u009b\u00d9\u00a0=\u00d0F9\u00a2\u00f9\u00b1\u00a7\u0010\u00b0h\u00be\u00df'\u00d0\u00f3\u00942\u0005\u0004(O\u0097\u001a\u00db\u0010Q3\u0080aBm.\u00e5\u00be?Nl\u00dat\u008b\u00e5".length();
                        var14_12 = 32;
                        var13_13 = -1;
lbl27:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_13;
                            EnumHolder136 = var15_10.substring(ReflectionUtil156, ReflectionUtil156 + var14_12);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl32:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = Particles.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            var15_10 = "R\u0005R\u00b1\u00fa\u00f6c\bc\u00c2\u00e0X\u00b2#z]\u00b1\b}\u00f7Y\u0086\u0019\u00e6\u0084D\u009d>-7\u00f6\u00cd\u0010\u009a4\u00ccn\u008c+\u0010b}\u0096\u00b8\u0088\"\u001e\u009d5";
                            var17_11 = "R\u0005R\u00b1\u00fa\u00f6c\bc\u00c2\u00e0X\u00b2#z]\u00b1\b}\u00f7Y\u0086\u0019\u00e6\u0084D\u009d>-7\u00f6\u00cd\u0010\u009a4\u00ccn\u008c+\u0010b}\u0096\u00b8\u0088\"\u001e\u009d5".length();
                            var14_12 = 32;
                            var13_13 = -1;
lbl41:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_13;
                                EnumHolder136 = var15_10.substring(ReflectionUtil157, ReflectionUtil157 + var14_12);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl46:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = Particles.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_14 = var11_6.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl58:
                        // 1 sources

                        ** continue;
                    }
                }
                Particles.d = var18_8;
                Particles.e = new String[35];
                Particles.n = new HashMap<K, V>(13);
                var0_15 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_16 = 1; var1_16 < 8; ++var1_16) {
                    v10 = v10;
                    v10[var1_16] = (byte)(var20 << var1_16 * 8 >>> 56);
                }
                var0_15.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_17 = new long[18];
                var3_18 = 0;
                var4_19 = "\u00bb'A\u00d2\u00eb=\u00de!\u00157w\u00cc+?v\u00d55:,\u00d4$\f\u00b2\u00c2\u009a\u00ed[\u00e4R>\u00ccG\u00d6\u00fe\u001b\u00a5\u00a1\u00bd\u00e0?qIJ\u0013\u00c6\u00e1T\u00fe\u0091F\u00c2\u00db\u00ea\u00ea\u00d5c\u00c6\u00efo\u00f8+\u00c1v\u00cbv\u00ea\u000e\u0097$\u001fbn\u00f40\n\u00d9\u00be\u00ba\u00b3C\u00f6\u00ebNB\u00cb\u00bb\u00a2_GU\u0007\u00e6\u00da4\u00b5\u009a\u009f\u00e5\u00fb\u00ac\u00a3\u00c37\u00ff\u0096\u0013F\u00e2`\u0016\u008c\u0094\u00f4R\u00e6\u00d7\u0095\"\u00ef\u00a2\u0007Rm}\u00dc\u00a0.\u0018";
                var5_20 = "\u00bb'A\u00d2\u00eb=\u00de!\u00157w\u00cc+?v\u00d55:,\u00d4$\f\u00b2\u00c2\u009a\u00ed[\u00e4R>\u00ccG\u00d6\u00fe\u001b\u00a5\u00a1\u00bd\u00e0?qIJ\u0013\u00c6\u00e1T\u00fe\u0091F\u00c2\u00db\u00ea\u00ea\u00d5c\u00c6\u00efo\u00f8+\u00c1v\u00cbv\u00ea\u000e\u0097$\u001fbn\u00f40\n\u00d9\u00be\u00ba\u00b3C\u00f6\u00ebNB\u00cb\u00bb\u00a2_GU\u0007\u00e6\u00da4\u00b5\u009a\u009f\u00e5\u00fb\u00ac\u00a3\u00c37\u00ff\u0096\u0013F\u00e2`\u0016\u008c\u0094\u00f4R\u00e6\u00d7\u0095\"\u00ef\u00a2\u0007Rm}\u00dc\u00a0.\u0018".length();
                var2_21 = 0;
                while (true) {
                    var7_22 = var4_19.substring(var2_21, var2_21 += 8).getBytes("ISO-8859-1");
                    v11 = var6_17;
                    v12 = var3_18++;
                    v13 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl85:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_21 < var5_20) ** continue;
                    var4_19 = "\u000b\u0098@\u00c0\u008b\u000b\u0018\u00c6\u001c1\n\u0003\u00bd\u009b\u00c8\u00ab";
                    var5_20 = "\u000b\u0098@\u00c0\u008b\u000b\u0018\u00c6\u001c1\n\u0003\u00bd\u009b\u00c8\u00ab".length();
                    var2_21 = 0;
                    while (true) {
                        var7_22 = var4_19.substring(var2_21, var2_21 += 8).getBytes("ISO-8859-1");
                        v11 = var6_17;
                        v12 = var3_18++;
                        v13 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl98:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_21 < var5_20) ** continue;
                    break block21;
                    break;
                }
            }
            var8_23 = v13;
            var10_24 = var0_15.doFinal(new byte[]{(byte)(var8_23 >>> 56), (byte)(var8_23 >>> 48), (byte)(var8_23 >>> 40), (byte)(var8_23 >>> 32), (byte)(var8_23 >>> 24), (byte)(var8_23 >>> 16), (byte)(var8_23 >>> 8), (byte)var8_23});
            v15 = ((long)var10_24[0] & 255L) << 56 | ((long)var10_24[1] & 255L) << 48 | ((long)var10_24[WatermarkWidget] & 255L) << 40 | ((long)var10_24[3] & 255L) << 32 | ((long)var10_24[4] & 255L) << 24 | ((long)var10_24[5] & 255L) << 16 | ((long)var10_24[6] & 255L) << 8 | (long)var10_24[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl111:
                // 1 sources

                ** continue;
            }
        }
        Particles.l = var6_17;
        Particles.m = new Integer[18];
        8185252359444393214L ^ var20;
        var32_25 = new KProperty[7];
        2960735937704717588L ^ var20;
        2112426056252240892L ^ var20;
        var32_25[0] = Reflection.property1(new PropertyReference1Impl(Particles.class, "mode", "getMode()Lsu/catlean/EnumHolder111;", 0));
        597361661646166838L ^ var20;
        8213593451704672566L ^ var20;
        var32_25[1] = Reflection.property1(new PropertyReference1Impl(Particles.class, "lmode", "getLmode()Lsu/catlean/client/features/modules/visual/cosmetic/particles/Particles$ColorMode;", 0));
        7352670911854838972L ^ var20;
        7648052292199375402L ^ var20;
        var32_25[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Particles.class, "physics", "getPhysics()Lsu/catlean/EnumHolder04;", 0));
        5082890820901679850L ^ var20;
        5544367543676740882L ^ var20;
        var32_25[3] = Reflection.property1(new PropertyReference1Impl(Particles.class, "color", "getColor()Ljava/awt/Color;", 0));
        1893005854358576509L ^ var20;
        4995497265281204975L ^ var20;
        var32_25[4] = Reflection.property1(new PropertyReference1Impl(Particles.class, "amount", "getAmount()I", 0));
        7197658135364332910L ^ var20;
        3937537571688967176L ^ var20;
        var32_25[5] = Reflection.property1(new PropertyReference1Impl(Particles.class, "lifetime", "getLifetime()I", 0));
        1304435303384588459L ^ var20;
        5280367596170984299L ^ var20;
        2495309789479288937L ^ var20;
        var32_25[6] = Reflection.property1(new PropertyReference1Impl(Particles.class, "size", "getSize()F", 0));
        Particles.i = var32_25;
        Particles.b = new Particles(var24_2);
        8657105015396646847L ^ var20;
        6136712033065021053L ^ var20;
        Particles.v = SettingFactory.M((ModuleApi)Particles.b, "mode", EnumHolder111.SNOW_FLAKE, null, null, 12, null, var26_3);
        2873990818023447701L ^ var20;
        6617738369284616998L ^ var20;
        Particles.y = SettingFactory.M((ModuleApi)Particles.b, "color-mode", EnumHolder115.SYNC, null, null, 12, null, var26_3);
        7836817374655219868L ^ var20;
        6617738369284616998L ^ var20;
        Particles.N = SettingFactory.M((ModuleApi)Particles.b, "physics", EnumHolder04.FLY, null, null, 12, null, var26_3);
        v16 = Particles.b;
        6239832295746824845L ^ var20;
        v17 = Color.WHITE;
        1961181110668907332L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v17, "WHITE");
        Particles.g = SettingFactory.F(v16, "color", v17, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Y(), ()Ljava/lang/Boolean;)(), 4, var30_5, null);
        4899344802998053834L ^ var20;
        9207039712201496108L ^ var20;
        7180823303336184178L ^ var20;
        8070394860347557782L ^ var20;
        Particles.L = SettingFactory.o(Particles.b, "amount", 10, new IntRange(1, 50), var22Fixall, null, null, 24, null);
        1568280532924440669L ^ var20;
        4784735887112925457L ^ var20;
        7770605853805270585L ^ var20;
        8912135693891550385L ^ var20;
        Particles.A = SettingFactory.o(Particles.b, "time", 256, new IntRange(5, 80), var22Fixall, null, null, 24, null);
        3836064373262846421L ^ var20;
        8912135693891550385L ^ var20;
        Particles.M = SettingFactory.g(Particles.b, "size", 1.0f, RangesKt.rangeTo(0.1f, 1.5f), null, null, 24, var28_4, null);
        Particles.U = new ArrayList<E>();
        Particles.f = new ArrayList<E>();
    }

    public static void u(int[] nArray) {
        x = nArray;
    }

    public static int[] s() {
        return x;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2F21;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])k.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Particles", exception);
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
            Particles.e[n11] = Particles.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Particles.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Particles" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x58CF;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = l[n11];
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
                throw new RuntimeException("su/catlean/Particles", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Particles.m[n11] = n12;
        }
        return m[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Particles.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/Particles" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Particles.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Particles.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

