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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.MatrixUtil01;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil68;
import su.catlean.ReflectionUtil69;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ShaderManager;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn43;

public final class SkyLanterns
extends ModuleBase {
    @NotNull
    public static final SkyLanterns u;
    static final KProperty[] y;
    @NotNull
    private static final LambdaFn43 K;
    @NotNull
    private static final LambdaFn43 I;
    @NotNull
    private static final LambdaFn43 B;
    @NotNull
    private static final LambdaFn29 x;
    @NotNull
    private static final Color z;
    @NotNull
    private static final List Q;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private SkyLanterns(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5713E93B605EL;
        long cfr_ignored_0 = 0x936C1D0D0E263B1L ^ l10;
        super(l11, "sky-lanterns", CategoryRegistry.g(), null, 4, null);
    }

    private final Color L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6761E9EFBE86L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)K.k((short)n10, this, y[0], (short)n11, n12);
    }

    private final Color s(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5522FDCD82A2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)I.k((short)n10, this, y[1], (short)n11, n12);
    }

    private final Color T(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x55E7F1C8390L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)B.k((short)n10, this, y[WatermarkWidget], (short)n11, n12);
    }

    private final int W(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x12A8CA8CA906L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)x.k((short)n10, this, y[3], (short)n11, n12)).intValue();
    }

    @Override
    public void n(long l10) {
        Q.clear();
    }

    @Override
    public void a(long l10) {
        Q.clear();
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void t(TickEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [18[DOLOOP]], but top level block is 21[SIMPLE_IF_TAKEN]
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

    private final void p(long l10) {
        long l11 = l10 = b ^ l10;
        long l12 = l11 ^ 0x5E791055FB10L;
        long l13 = l11 ^ 0x1443FE3745E9L;
        long l14 = l11 ^ 0x67F7E15A7402L;
        long l15 = l11 ^ 0x503F22EA35E1L;
        int n10 = (int)(l15 >>> 48);
        int n11 = (int)(l15 << 16 >>> 48);
        int n12 = (int)(l15 << 32 >>> 32);
        Vec3d vec3d = this.W(l14, (Entity)Mc.f(l12)).add(Mc.f(l12).getVelocity().multiply(10.0));
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)SkyLanterns.b("w", (int)17795, (long)(0x754912E5B28628E6L ^ l10))));
        Vec3d vec3d2 = vec3d;
        Q.add(new ReflectionUtil68((float)(vec3d2.x + (double)ReflectionUtil69.Y(-48.0f, (short)n10, 48.0f, false, (char)n11, 4, n12, null)), (float)(vec3d2.y + (double)4.0f + (double)ReflectionUtil69.Y(-WatermarkWidget.0f, (short)n10, WatermarkWidget.0f, false, (char)n11, 4, n12, null)), (float)(vec3d2.z + (double)ReflectionUtil69.Y(-48.0f, (short)n10, 48.0f, false, (char)n11, 4, n12, null)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, l13, 0, 0.0f, 0.0f, 0, 0, (int)SkyLanterns.c("z", (int)2920, (long)(0x2BBF1C70E8244B30L ^ l10)), null));
    }

    @Flow(priority=-10)
    private final void F(Render3DEvent render3DEvent) {
        block18: {
            Iterator iterator2;
            Object object;
            PolygonRenderPass ib2;
            Camera camera;
            CallSite callSite;
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            block14: {
                Iterator iterator3;
                long l15 = l14 = b ^ 0x219A14F7D908L;
                l13 = l15 ^ 0x704C067A445AL;
                long l16 = l15 ^ 0x267D62C46487L;
                l12 = l15 ^ 0x6DB922CB7C58L;
                long l17 = l15 ^ 0x3F958509C457L;
                int n10 = (int)(l17 >>> 48);
                int n11 = (int)(l17 << 16 >>> 48);
                int n12 = (int)(l17 << 32 >>> 32);
                l11 = l15 ^ 0x5A380E81B7A1L;
                l10 = l15 ^ 0x2E0B8FEE8A45L;
                callSite = ReflectionInterop.a("A", (long)-5206120571061519840L, (long)l14);
                try {
                    if (Q.isEmpty()) {
                        return;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Camera camera2 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).gameRenderer.getCamera();
                long cfr_ignored_0 = 0x32C2F8CD81C41EA5L ^ l14;
                Intrinsics.checkNotNullExpressionValue(camera2, "getMainCamera(...)");
                camera = camera2;
                VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
                long cfr_ignoredFixall = 0x7CAD67B59CDDDB3L ^ l14;
                Intrinsics.checkNotNullExpressionValue(vertexFormat, "POSITION_COLOR");
                long cfr_ignored_2 = 0x54BA89C1AEEAF897L ^ l14;
                ib2 = new PolygonRenderPass(vertexFormat, 9 * Q.size(), false, 4, l16, null);
                object = Q;
                boolean bl2 = false;
                Iterable iterable = object;
                Collection collection = new ArrayList();
                boolean bl3 = false;
                Iterator iterator4 = iterable.iterator();
                while (iterator4.hasNext()) {
                    boolean bl4;
                    Object t10;
                    block15: {
                        block17: {
                            block16: {
                                iterator3 = iterator4;
                                if (callSite != null) break block14;
                                t10 = iterator3.next();
                                ReflectionUtil68 gs2 = (ReflectionUtil68)t10;
                                boolean bl5 = false;
                                try {
                                    try {
                                        try {
                                            bl4 = ProjectionUtil.A.p().intersectPoint((double)gs2.y(), (double)gs2.K() + 1.5, (double)gs2.o());
                                            if (callSite != null) break block15;
                                            if (bl4) break block16;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl4 = ProjectionUtil.A.p().intersectPoint((double)gs2.y(), (double)gs2.K(), (double)gs2.o());
                                        if (callSite != null) break block15;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (!bl4) break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            bl4 = true;
                            break block15;
                        }
                        bl4 = false;
                    }
                    if (!bl4) continue;
                    collection.add(t10);
                    if (callSite == null) continue;
                    break;
                }
                iterator3 = iterator2 = ((List)collection).iterator();
            }
            while (iterator2.hasNext()) {
                object = (ReflectionUtil68)iterator2.next();
                float f10 = RangesKt.coerceAtLeast(RenderUtil.E.j(l10, (float)((ReflectionUtil68)object).i() - 1.0f, ((ReflectionUtil68)object).i()), 0.0f);
                float f11 = (float)Math.sin(f10 / 60.0f);
                float f12 = RenderUtil.E.j(l10, ((ReflectionUtil68)object).e(), ((ReflectionUtil68)object).y()) + f11;
                float f13 = RenderUtil.E.j(l10, ((ReflectionUtil68)object).Q(), ((ReflectionUtil68)object).K());
                float f14 = RenderUtil.E.j(l10, ((ReflectionUtil68)object).Z(), ((ReflectionUtil68)object).o()) - f11;
                try {
                    render3DEvent.getStack().push();
                    render3DEvent.getStack().translate((double)f12 - camera.getCameraPos().x, (double)f13 - camera.getCameraPos().y, (double)f14 - camera.getCameraPos().z);
                    render3DEvent.getStack().multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(RenderUtil.E.j(l10, ((ReflectionUtil68)object).m() - ((ReflectionUtil68)object).R(), ((ReflectionUtil68)object).m())));
                    Matrix4f matrix4f = render3DEvent.getStack().peek().getPositionMatrix();
                    long cfr_ignored_3 = 0x53B367D6298B7C1EL ^ l14;
                    Intrinsics.checkNotNullExpressionValue(matrix4f, "pose(...)");
                    this.l(ib2, matrix4f, f12, f13, f14, l13, RenderUtil.E.j(l10, ((ReflectionUtil68)object).m() - ((ReflectionUtil68)object).R(), ((ReflectionUtil68)object).m()), f10, ((ReflectionUtil68)object).J());
                    render3DEvent.getStack().pop();
                    if (callSite == null) {
                        if (callSite == null) continue;
                        break;
                    }
                    break block18;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            render3DEvent.getStack().push();
            MatrixStack matrixStack = render3DEvent.getStack();
            Quaternionf quaternionf = RotationAxis.POSITIVE_Y.rotation(-ProjectionUtil.A.h());
            long cfr_ignored_4 = 0x48EEE85115D3DED1L ^ l14;
            Intrinsics.checkNotNullExpressionValue(quaternionf, "rotation(...)");
            MatrixUtil01.A(matrixStack, (Quaternionfc)quaternionf, l12);
            MatrixStack matrixStack2 = render3DEvent.getStack();
            Quaternionf quaternionf2 = RotationAxis.POSITIVE_X.rotation(-ProjectionUtil.A.f());
            long cfr_ignored_5 = 0x61E13F26701B32FEL ^ l14;
            Intrinsics.checkNotNullExpressionValue(quaternionf2, "rotation(...)");
            MatrixUtil01.A(matrixStack2, (Quaternionfc)quaternionf2, l12);
            long cfr_ignored_6 = 0x52ABF869435AE57FL ^ l14;
            PolygonRenderPass.j(ib2, ShaderManager.S.u(), null, l11, null, render3DEvent.getStack().peek().getPositionMatrix(), null, null, 54, null);
            render3DEvent.getStack().pop();
        }
    }

    private final void l(PolygonRenderPass ib2, Matrix4f matrix4f, float f10, float f11, float f12, long l10, float f13, float f14, float f15) {
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        int n10;
        int n11;
        int n12;
        long l16;
        block19: {
            block21: {
                float f23;
                float f24;
                block20: {
                    CallSite callSite;
                    block18: {
                        float f25;
                        block16: {
                            block15: {
                                block17: {
                                    block14: {
                                        long l17 = l10 = b ^ l10;
                                        l16 = l17 ^ 0x7B4123F382ABL;
                                        long l18 = l17 ^ 0x327C99934CDBL;
                                        n12 = (int)(l18 >>> 32);
                                        n11 = (int)(l18 << 32 >>> 48);
                                        n10 = (int)(l18 << 48 >>> 48);
                                        l15 = l17 ^ 0xCE64ADF7BA3L;
                                        l14 = l17 ^ 0x5CB614720EC7L;
                                        l13 = l17 ^ 0x2B3DA1228399L;
                                        l12 = l17 ^ 0x26245E2C6818L;
                                        l11 = l17 ^ 0x71FAC4459B6BL;
                                        f22 = 0.33f;
                                        f21 = 0.2f;
                                        f20 = 0.08f;
                                        f19 = 0.78f;
                                        callSite = ReflectionInterop.a("A", (long)-7197849631362313732L, (long)l10);
                                        f18 = 1.3299999f;
                                        f17 = 0.78f + f21;
                                        try {
                                            try {
                                                float f26 = 0.0f - f14;
                                                f25 = f26 == 0.0f ? 0 : (f26 < 0.0f ? -1 : 1);
                                                if (callSite != null) break block14;
                                                if (f25 > 0) break block15;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            float f27 = f14 - 10.0f;
                                            f25 = f27 == 0.0f ? 0 : (f27 < 0.0f ? -1 : 1);
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            if (callSite != null) break block16;
                                            if (f25 > 0) break block17;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        f25 = 1.0f;
                                        break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                f25 = 0.0f;
                                break block16;
                            }
                            f25 = 0.0f;
                        }
                        try {
                            if (f25 == false) break block18;
                            f16 = f14 / 10.0f;
                            break block19;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            f16 = f15 - f14;
                            if (l10 <= 0L) break block19;
                            f24 = 10.0f;
                            if (callSite != null) break block20;
                            if (!(f16 < f24)) break block21;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f23 = f15 - f14;
                        f24 = 20.0f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                f16 = f23 / f24;
                break block19;
            }
            f16 = 1.0f;
        }
        float f28 = f16;
        Color color = RenderUtil.E.e(l14, this.s(l16), RenderUtil.E.D(l11, this.s(l16)) * f28);
        Color color2 = RenderUtil.E.e(l14, this.T(l13), RenderUtil.E.D(l11, this.T(l13)) * f28);
        Color color3 = RenderUtil.E.e(l14, z, RenderUtil.E.D(l11, z) * f28);
        ib2.A(matrix4f, n12, -f22, (char)n11, f19, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f18, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f18, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f19, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, -f22 + f20, (char)n11, f19 - f21, n10, -f22 + f20).N(color2, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f17 - f21, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f17 - f21, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, f22 - f20, (char)n11, f19 - f21, n10, -f22 + f20).N(color2, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f19, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f18, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f18, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f19, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, -f22 + f20, (char)n11, f19 - f21, n10, f22 - f20).N(color2, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f17 - f21, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f17 - f21, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, f22 - f20, (char)n11, f19 - f21, n10, f22 - f20).N(color2, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f19, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f18, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f18, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f19, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, -f22 + f20, (char)n11, f19 - f21, n10, -f22 + f20).N(color2, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f17 - f21, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f17 - f21, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, -f22 + f20, (char)n11, f19 - f21, n10, f22 - f20).N(color2, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f19, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f18, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f18, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f19, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, f22 - f20, (char)n11, f19 - f21, n10, -f22 + f20).N(color2, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f17 - f21, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f17 - f21, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, f22 - f20, (char)n11, f19 - f21, n10, f22 - f20).N(color2, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f18, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f18, n10, -f22).N(color, l15);
        ib2.A(matrix4f, n12, f22, (char)n11, f18, n10, f22).N(color, l15);
        ib2.A(matrix4f, n12, -f22, (char)n11, f18, n10, f22).N(color, l15);
        double d10 = Math.toRadians(f13);
        Vec3d vec3d = this.s(f10 - f22 + f20, f11 + 0.58f, f12 + f20 - f22, f10, f11 + 0.58f, f12, d10);
        Vec3d vec3d2 = this.s(f10 + f22 - f20, f11 + 0.58f, f12 + f20 - f22, f10, f11 + 0.58f, f12, d10);
        Vec3d vec3d3 = this.s(f10 - f22 + f20, f11 + 0.58f, f12 - f20 + f22, f10, f11 + 0.58f, f12, d10);
        Vec3d vec3d4 = this.s(f10 + f22 - f20, f11 + 0.58f, f12 - f20 + f22, f10, f11 + 0.58f, f12, d10);
        Vec3d vec3d5 = this.s(f10 - f22 + f20, f11 + 0.58f, f12, f10, f11 + 0.58f, f12, d10);
        Vec3d vec3d6 = this.s(f10 + f22 - f20, f11 + 0.58f, f12, f10, f11 + 0.58f, f12, d10);
        Vec3d vec3d7 = this.s(f10, f11 + 0.58f, f12 + f20 - f22, f10, f11 + 0.58f, f12, d10);
        Vec3d vec3d8 = this.s(f10, f11 + 0.58f, f12 - f20 + f22, f10, f11 + 0.58f, f12, d10);
        ProjectionUtil.u(ProjectionUtil.A, l12, vec3d, vec3d2, color3, null, (int)SkyLanterns.c("z", (int)6892, (long)(0x7CC36C0A48D0BEF4L ^ l10)), null);
        ProjectionUtil.u(ProjectionUtil.A, l12, vec3d3, vec3d4, color3, null, (int)SkyLanterns.c("z", (int)16975, (long)(0x72A886A682CFE652L ^ l10)), null);
        ProjectionUtil.u(ProjectionUtil.A, l12, vec3d5, vec3d6, color3, null, (int)SkyLanterns.c("z", (int)16975, (long)(0x72A886A682CFE652L ^ l10)), null);
        ProjectionUtil.u(ProjectionUtil.A, l12, vec3d2, vec3d4, color3, null, (int)SkyLanterns.c("z", (int)16975, (long)(0x72A886A682CFE652L ^ l10)), null);
        ProjectionUtil.u(ProjectionUtil.A, l12, vec3d, vec3d3, color3, null, (int)SkyLanterns.c("z", (int)16975, (long)(0x72A886A682CFE652L ^ l10)), null);
        ProjectionUtil.u(ProjectionUtil.A, l12, vec3d7, vec3d8, color3, null, (int)SkyLanterns.c("z", (int)16975, (long)(0x72A886A682CFE652L ^ l10)), null);
    }

    private final Vec3d s(float f10, float f11, float f12, float f13, float f14, float f15, double d10) {
        double d11 = Math.sin(d10);
        double d12 = Math.cos(d10);
        float f16 = f10 - f13;
        float f17 = f12 - f15;
        float f18 = f11 - f14;
        double d13 = (double)f16 * d12 + (double)f17 * d11;
        double d14 = (double)(-f16) * d11 + (double)f17 * d12;
        return new Vec3d((double)f13 + d13, (double)f14 + (double)f18, (double)f15 + d14);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        SkyLanterns.b = KeyCombiner.a(7252825391816312395L, 5370665436286653880L, MethodHandles.lookup().lookupClass()).a(176494819145952L);
                        EnumHolder135 = var20 = SkyLanterns.b ^ 35292543949085L;
                        var22Fixall = EnumHolder135 ^ 6341882730749L;
                        var24_2 = EnumHolder135 ^ 105814185567502L;
                        var26_3 = EnumHolder135 ^ 37200569819711L;
                        var28_4 = EnumHolder135 ^ 23025883720473L;
                        SkyLanterns.e = new HashMap<K, V>(13);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            Internal36 = Internal36;
                            Internal36[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[22];
                        var16_8 = 0;
                        var15_9 = "W\u001f\u0015)\u00e1\u00a3\u0002\u00e2\u000b$#\u00bd\u009d[)#\u0010u\u000eu\u00fe\u00e9\u00b9\u00ed\u001dCC\u00ed\u00eb\u008e\f\u0092m\u0018&!lW\u00c94\u00e3&\u00e3\u001c\u00d0\b\u00a2x\u0007\u00c6h\u00ae\u00aa\u0081\u0001v#: \u00eeD>\u0096\u00b0u\u0006\u00a2\u00b5\u00bc\u0097\u00be\u00c5)\u0012\u00c2\u00bc\u009e\u0001\u00a4wk}\u0002\r~\u00ad$\u0094\u00b0\u00b1\u000f@<\"+$\u009f\u00924\u00c7\u009e?7\u00a2\u0083(\u00f1*\u00f2\u00a9\u00a0\u00ae\u0012\u0094CU8\u00fdR\u00f3\u00dc\u00c3\u00ebz)\u0019\u00b9\u0088|\u0010T5\u00c5\u00f4\r\u008cK\u001a\u00e1\u0086\u00d0\u00a8\u00ab\u00b5|\u00b6JuO\u00e1\u0083'H\u00ffh\u00c3(h\u00a2$1\u00f6\u00f9\u0082\u0098N\u0004\u00da\u009b.\u00a05\u00d6\u00c9u/J\r\u0091\u00cd\u00cb\u00f6k\u0014\u00f8\u00c0\u00aa\u00a1\u007f\u00b2\u0000\u0092\u00c8Iq\u00cd\u00d1\u0010\u00c3T)5\u00fdA\u00ceq TC869VF \u009b\u0092\u00ec\u00carDK\u0010l\u00c3r\u00efl\u00c7\u00868\u00efs4\u00b6z\u0080\b\u000b\u00d9Z\u001b\u00eb\u00d0O^\u00cd\u0018e_\u00cd2_\u00d8N\u00e2\u0087\u0080\u00a8\u00850\u0010\u00f3\n\u00c0s\u00b2\u00f1E^\r\u00bb\u0018\u00a0;\b\u00f0\n\u00b4\u001e\u00d0$\u00f3\u001f\u001c\u009f\u00ab\u00f3\u00ae\u00b0xv\u00be\u00a9\u00f4\u0097\u008b \u00ec\u00a8\u000f6\u00ae\u00c9`\u00c1\u00ae\u0003~U\u001aa\u0088\u00fc\u00f1t\u0093\u00d6MO\u00ddzq\u00cen*\u00de\fB\u009f\u0010\u0017=>\u0015Wg\u0015R\u00ba\u009b\u0010\u00c5,`vJ /V\u00dd\u00c6\u0085+\u0017\u00f2\u00d3\u00e9\u0011\u00cc\u00a1\u00efC?\u00fd\u00a2\u00f2\u0003\u007fbI\u00dd`\u0012\fe\u0005]Y\u00e98\u00cb\u00d5\u007f{\u00a9\u00db\u0087\u0016\u001a7+(+g\u00aa\u00a3\u0012\u00b5\u00a4\u0084S9q<1\u0086h\u000b\u0089\u00b5\u00e7\u00cc$\u00f9g\u00ba\u00ce\u00d2\u0088\u00f7o\u00cag\u00da\u0091\u0086\u00c4\u001c\u0018qA>h\u00f5z,\u0018\u0094\u00f0\u00a3\nH\u009c\u00ee\u00b3\u00e2\u008c%7\u00b3S\u0083\r\u00a1\u00bb\u0086CtUE\u0098 u?>zV\u00df\u0081%\u00cc\u008e\u0089\u000f\u00abB~X\u00eaA\u000e\u001d+\u00e6.\u0094\u00e7'\u00f2\u009c\u00d2\u00ef\u00e7\u00c2 d\u00ba\u001dm}!\t|\u00f5B\u00dd\u00b3\u000b\u009eq\u00e7H\u00d9\u00e7\u0000\u00f1A\u0016\u00a3\u00b2\u001d\u00f6\u00cb\u00bd\u00e4\u00be\u009d Z\u0097\u00a6\u008d\u009b\u0004\u0084\u0094\u00c5?\u00d76\u00ce\u00ff\u009e\u00d6;\u00fa\u00bfm\u008c:c\u0088\u001c]\u0013\u00fa\u00ac\u0094\u008e\u0092\u0010ZH~o\u00dd|;rz\u00b0)u|\u00dc\u0017\u009a\u0010;\u00cd\u0080x\u00fa\u00ea\u00a0]d)\bM\u0086\u00b3\u00b3\u0090";
                        var17_10 = "W\u001f\u0015)\u00e1\u00a3\u0002\u00e2\u000b$#\u00bd\u009d[)#\u0010u\u000eu\u00fe\u00e9\u00b9\u00ed\u001dCC\u00ed\u00eb\u008e\f\u0092m\u0018&!lW\u00c94\u00e3&\u00e3\u001c\u00d0\b\u00a2x\u0007\u00c6h\u00ae\u00aa\u0081\u0001v#: \u00eeD>\u0096\u00b0u\u0006\u00a2\u00b5\u00bc\u0097\u00be\u00c5)\u0012\u00c2\u00bc\u009e\u0001\u00a4wk}\u0002\r~\u00ad$\u0094\u00b0\u00b1\u000f@<\"+$\u009f\u00924\u00c7\u009e?7\u00a2\u0083(\u00f1*\u00f2\u00a9\u00a0\u00ae\u0012\u0094CU8\u00fdR\u00f3\u00dc\u00c3\u00ebz)\u0019\u00b9\u0088|\u0010T5\u00c5\u00f4\r\u008cK\u001a\u00e1\u0086\u00d0\u00a8\u00ab\u00b5|\u00b6JuO\u00e1\u0083'H\u00ffh\u00c3(h\u00a2$1\u00f6\u00f9\u0082\u0098N\u0004\u00da\u009b.\u00a05\u00d6\u00c9u/J\r\u0091\u00cd\u00cb\u00f6k\u0014\u00f8\u00c0\u00aa\u00a1\u007f\u00b2\u0000\u0092\u00c8Iq\u00cd\u00d1\u0010\u00c3T)5\u00fdA\u00ceq TC869VF \u009b\u0092\u00ec\u00carDK\u0010l\u00c3r\u00efl\u00c7\u00868\u00efs4\u00b6z\u0080\b\u000b\u00d9Z\u001b\u00eb\u00d0O^\u00cd\u0018e_\u00cd2_\u00d8N\u00e2\u0087\u0080\u00a8\u00850\u0010\u00f3\n\u00c0s\u00b2\u00f1E^\r\u00bb\u0018\u00a0;\b\u00f0\n\u00b4\u001e\u00d0$\u00f3\u001f\u001c\u009f\u00ab\u00f3\u00ae\u00b0xv\u00be\u00a9\u00f4\u0097\u008b \u00ec\u00a8\u000f6\u00ae\u00c9`\u00c1\u00ae\u0003~U\u001aa\u0088\u00fc\u00f1t\u0093\u00d6MO\u00ddzq\u00cen*\u00de\fB\u009f\u0010\u0017=>\u0015Wg\u0015R\u00ba\u009b\u0010\u00c5,`vJ /V\u00dd\u00c6\u0085+\u0017\u00f2\u00d3\u00e9\u0011\u00cc\u00a1\u00efC?\u00fd\u00a2\u00f2\u0003\u007fbI\u00dd`\u0012\fe\u0005]Y\u00e98\u00cb\u00d5\u007f{\u00a9\u00db\u0087\u0016\u001a7+(+g\u00aa\u00a3\u0012\u00b5\u00a4\u0084S9q<1\u0086h\u000b\u0089\u00b5\u00e7\u00cc$\u00f9g\u00ba\u00ce\u00d2\u0088\u00f7o\u00cag\u00da\u0091\u0086\u00c4\u001c\u0018qA>h\u00f5z,\u0018\u0094\u00f0\u00a3\nH\u009c\u00ee\u00b3\u00e2\u008c%7\u00b3S\u0083\r\u00a1\u00bb\u0086CtUE\u0098 u?>zV\u00df\u0081%\u00cc\u008e\u0089\u000f\u00abB~X\u00eaA\u000e\u001d+\u00e6.\u0094\u00e7'\u00f2\u009c\u00d2\u00ef\u00e7\u00c2 d\u00ba\u001dm}!\t|\u00f5B\u00dd\u00b3\u000b\u009eq\u00e7H\u00d9\u00e7\u0000\u00f1A\u0016\u00a3\u00b2\u001d\u00f6\u00cb\u00bd\u00e4\u00be\u009d Z\u0097\u00a6\u008d\u009b\u0004\u0084\u0094\u00c5?\u00d76\u00ce\u00ff\u009e\u00d6;\u00fa\u00bfm\u008c:c\u0088\u001c]\u0013\u00fa\u00ac\u0094\u008e\u0092\u0010ZH~o\u00dd|;rz\u00b0)u|\u00dc\u0017\u009a\u0010;\u00cd\u0080x\u00fa\u00ea\u00a0]d)\bM\u0086\u00b3\u00b3\u0090".length();
                        var14_11 = 16;
                        var13_12 = -1;
lbl25:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_12;
                            EnumHolder136 = var15_9.substring(ReflectionUtil156, ReflectionUtil156 + var14_11);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = SkyLanterns.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00b4\u00dd\u0019\u0099\u00de\u00a2W\u00e5\u000b\u0096\u000f\u00cd\u00ab\u00a36*0B\u00fe\u000b9\u00e6\u00e4\u001b\u00cf\u0004\u001d\u0001I\u000f\u00df|\u008a\u00ea\u001a\u00f4'\u00d9\u000f\u0001\r\u0081\u00a6\u00a2=Os8\u0088\u00fa\u0005\u00e2\u00c9!\u00a9$\u00d5Py@X\u00b3\u00a6\u0082\u00bf";
                            var17_10 = "\u00b4\u00dd\u0019\u0099\u00de\u00a2W\u00e5\u000b\u0096\u000f\u00cd\u00ab\u00a36*0B\u00fe\u000b9\u00e6\u00e4\u001b\u00cf\u0004\u001d\u0001I\u000f\u00df|\u008a\u00ea\u001a\u00f4'\u00d9\u000f\u0001\r\u0081\u00a6\u00a2=Os8\u0088\u00fa\u0005\u00e2\u00c9!\u00a9$\u00d5Py@X\u00b3\u00a6\u0082\u00bf".length();
                            var14_11 = 16;
                            var13_12 = -1;
lbl39:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_12;
                                EnumHolder136 = var15_9.substring(ReflectionUtil157, ReflectionUtil157 + var14_11);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = SkyLanterns.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                SkyLanterns.c = var18_7;
                SkyLanterns.d = new String[22];
                SkyLanterns.i = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v10 = v10;
                    v10[var1_15] = (byte)(var20 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[14];
                var3_17 = 0;
                var4_18 = "\u0087m\bYs\u008du0%s\u001a\u00be\u0014yhQH\u0004\u00bd`\u008d*\u0004R\u00beVP\u00d0O\u007fEY\u001b\u00f43\u00f9\u00a8\u0096\r\u0018\u00adU\u008e\u0006\u001c\u00d82,5\u00e3\u00a7\u0011\u0012\u00c4L\u00e9\u001c\u00fd\u00ae\u00ddU\u008c\u00a5j\u00aba\u00aaV\u0081\u00df\u00aeN\u008c\f\u0016\u007fG\u00dc\u00ec\u0000h\u00ac\u0090\u00f6\u0019Zby\u0093\u00f8\u00ed\u00aa\u00adB=\u00ed";
                var5_19 = "\u0087m\bYs\u008du0%s\u001a\u00be\u0014yhQH\u0004\u00bd`\u008d*\u0004R\u00beVP\u00d0O\u007fEY\u001b\u00f43\u00f9\u00a8\u0096\r\u0018\u00adU\u008e\u0006\u001c\u00d82,5\u00e3\u00a7\u0011\u0012\u00c4L\u00e9\u001c\u00fd\u00ae\u00ddU\u008c\u00a5j\u00aba\u00aaV\u0081\u00df\u00aeN\u008c\f\u0016\u007fG\u00dc\u00ec\u0000h\u00ac\u0090\u00f6\u0019Zby\u0093\u00f8\u00ed\u00aa\u00adB=\u00ed".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v11 = var6_16;
                    v12 = var3_17++;
                    v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl83:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "\u00fa(\u00f09gO)\u0016\u00e6U}V\u00ddA\u00d3\u00ac";
                    var5_19 = "\u00fa(\u00f09gO)\u0016\u00e6U}V\u00ddA\u00d3\u00ac".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v11 = var6_16;
                        v12 = var3_17++;
                        v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl96:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    break block21;
                    break;
                }
            }
            var8_22 = v13;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v15 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl109:
                // 1 sources

                ** continue;
            }
        }
        SkyLanterns.f = var6_16;
        SkyLanterns.g = new Integer[14];
        var30_24 = new KProperty[4];
        7083522089428482525L ^ var20;
        7747135255288796135L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(SkyLanterns.class, "fireColor", "getFireColor()Ljava/awt/Color;", 0));
        4896032703492477820L ^ var20;
        2222903672573903307L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(SkyLanterns.class, "color", "getColor()Ljava/awt/Color;", 0));
        3305000635054430851L ^ var20;
        6680633174991482232L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(SkyLanterns.class, "colorBottom", "getColorBottom()Ljava/awt/Color;", 0));
        6787977186598192366L ^ var20;
        5109701921221941458L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(SkyLanterns.class, "count", "getCount()I", 0));
        SkyLanterns.y = var30_24;
        SkyLanterns.u = new SkyLanterns(var26_3);
        v16 = SkyLanterns.u;
        8336531470672037168L ^ var20;
        v17 = Color.YELLOW;
        4927603940391170013L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v17, "YELLOW");
        3637454515691117899L ^ var20;
        SkyLanterns.K = SettingFactory.F(v16, "fire-color", v17, null, null, 12, var28_4, null);
        v18 = SkyLanterns.u;
        2557158358204931360L ^ var20;
        v19 = Color.YELLOW;
        5713420756350788950L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v19, "YELLOW");
        471049961935867162L ^ var20;
        SkyLanterns.I = SettingFactory.F(v18, "color", RenderUtil.E.e(var24_2, v19, 0.2f), null, null, 12, var28_4, null);
        v20 = SkyLanterns.u;
        2530120463949012663L ^ var20;
        v21 = Color.ORANGE;
        3536054796643412396L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v21, "ORANGE");
        471049961935867162L ^ var20;
        SkyLanterns.B = SettingFactory.F(v20, "bottom-color", RenderUtil.E.e(var24_2, v21, 0.2f), null, null, 12, var28_4, null);
        7978949872157597593L ^ var20;
        3525415407646579121L ^ var20;
        7389240056230290591L ^ var20;
        268139570031796625L ^ var20;
        SkyLanterns.x = SettingFactory.o(SkyLanterns.u, "count", 256, new IntRange(0, 512), var22Fixall, null, null, 24, null);
        7633951109591913732L ^ var20;
        2960689713044137999L ^ var20;
        2960689713044137999L ^ var20;
        SkyLanterns.z = new Color(70, 70, 70);
        SkyLanterns.Q = new ArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1477;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SkyLanterns", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            SkyLanterns.d[n11] = SkyLanterns.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SkyLanterns.a(n10, l10);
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
            throw new RuntimeException("su/catlean/SkyLanterns" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3949;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SkyLanterns", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            SkyLanterns.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = SkyLanterns.b(n10, l10);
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
            throw new RuntimeException("su/catlean/SkyLanterns" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SkyLanterns.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SkyLanterns.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

