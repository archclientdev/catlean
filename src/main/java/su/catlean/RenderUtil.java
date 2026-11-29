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

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector4d;
import org.joml.Vector4f;
import su.catlean.ReflectionUtil08;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.api.event.events.render.FlipFrameEvent;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.RenderScreenEvent;
import su.catlean.ReflectionUtil17;
import su.catlean.ReflectionUtil19;
import su.catlean.ReflectionUtil20;
import su.catlean.ClickGuiScreen;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil74;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.Rectangle;
import su.catlean.ReflectionUtil95;
import su.catlean.ReflectionUtil101;
import su.catlean.ProjectionUtil;
import su.catlean.ReflectionUtil114;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil127;
import su.catlean.Mc;
import su.catlean.ShaderManager;
import su.catlean.BlurService;
import su.catlean.ReflectionUtil169;

public final class RenderUtil {
    @NotNull
    public static final RenderUtil E;
    @NotNull
    private static final CopyOnWriteArrayList x;
    private static boolean t;
    @NotNull
    private static final Matrix4f i;
    @NotNull
    private static final Matrix4f q;
    @NotNull
    private static int[] e;
    private static int Y;
    private static float h;
    private static String w;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map j;

    private RenderUtil() {
    }

    public final boolean e() {
        return t;
    }

    public final void V(boolean bl2) {
        t = bl2;
    }

    @NotNull
    public final Matrix4f n() {
        return i;
    }

    @NotNull
    public final Matrix4f a() {
        return q;
    }

    @NotNull
    public final int[] c() {
        return e;
    }

    public final void t(char a10, int a11, @NotNull int[] nArray, short a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(nArray, (String)((Object)RenderUtil.a("v", (int)8351, (long)(0x6814D76D857B9CE0L ^ l10))));
        e = nArray;
    }

    public final float p() {
        return h;
    }

    public final void m(float f10) {
        h = f10;
    }

    @Flow
    private final void G(TickEvent tickEvent) {
        long l10;
        long l11 = l10 = a ^ 0x203063FD1A52L;
        long l12 = l11 ^ 0x656CE32794ECL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        long l13 = l11 ^ 0x57E72E9C510BL;
        int n13 = Mc.H((short)n10, (short)n11, n12).getWindow().getScaleFactor();
        CallSite callSite = ReflectionInterop.a("A", (long)-1815001081608927913L, (long)l10);
        if (n13 != Y) {
            Iterable iterable = ReflectionUtil61.o();
            boolean bl2 = false;
            for (Object t10 : iterable) {
                LambdaFn10 fc2 = (LambdaFn10)t10;
                boolean bl3 = false;
                try {
                    fc2.close();
                    fc2.i(l13);
                    if (callSite == null && callSite == null) continue;
                    break;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)-1778528499656159413L, (long)l10);
                }
            }
            Y = n13;
        }
    }

    @Flow(priority=20)
    private final void N(Render2DEvent render2DEvent) {
        block4: {
            long l10 = a ^ 0x1125EB943408L;
            long l11 = l10 ^ 0x56B492BB5AC3L;
            BlurService.Y.A(l11);
            Iterable iterable = x;
            CallSite callSite = ReflectionInterop.a("A", (long)-3993035680377132275L, (long)l10);
            boolean bl2 = false;
            for (Object t10 : iterable) {
                Function0 function0 = (Function0)t10;
                boolean bl3 = false;
                try {
                    function0.invoke();
                    if (callSite == null) {
                        if (callSite == null) continue;
                        break;
                    }
                    break block4;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)-3959978172941917935L, (long)l10);
                }
            }
            x.clear();
        }
    }

    @Flow(priority=-20)
    private final void r(RenderScreenEvent renderScreenEvent) {
        block5: {
            boolean bl2;
            block4: {
                long l10 = a ^ 0x7DC8CF311125L;
                CallSite callSite = ReflectionInterop.a("A", (long)-1317144727710331360L, (long)l10);
                try {
                    try {
                        bl2 = t;
                        if (callSite != null) break block4;
                        if (!bl2) break block5;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)-1430394018342501316L, (long)l10);
                    }
                    long cfr_ignored_0 = 0x2B2B5F964B1458C6L ^ l10;
                    GlStateManager._glBindFramebuffer((int)36160, (int)0);
                    bl2 = false;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)-1430394018342501316L, (long)l10);
                }
            }
            t = bl2;
        }
    }

    @Flow
    private final void m(RenderScreenEvent renderScreenEvent) {
        block6: {
            ClickGuiScreen e12;
            long l10;
            block7: {
                long l11;
                long l12 = l11 = a ^ 0x719012768AC2L;
                l10 = l12 ^ 0x127247AED881L;
                long l13 = l12 ^ 0x34CC92AC047CL;
                int n10 = (int)(l13 >>> 48);
                int n11 = (int)(l13 << 16 >>> 48);
                int n12 = (int)(l13 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)8529680811992782279L, (long)l11);
                try {
                    try {
                        try {
                            if (!(Mc.H((short)((short)n10), (short)((short)n11), (int)n12).currentScreen instanceof ClickGuiScreen)) break block6;
                            e12 = ClickGuiScreen.D;
                            if (callSite != null) break block7;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)8629235951607848923L, (long)l11);
                        }
                        if (e12.Z() != null) break block6;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)8629235951607848923L, (long)l11);
                    }
                    e12 = ClickGuiScreen.D;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)8629235951607848923L, (long)l11);
                }
            }
            e12.x(renderScreenEvent.getContext(), l10);
        }
    }

    @Flow
    private final void m(FlipFrameEvent flipFrameEvent) {
        ReflectionUtil169.e.b().clear();
        ReflectionUtil19.CatleanPacket.C().clear();
        ReflectionUtil17.K.G().clear();
        ReflectionUtil20.t.Q().clear();
        ReflectionUtil127.w.K().clear();
        ReflectionUtil114.X.v().clear();
        ReflectionUtil08.i.V().clear();
        ReflectionUtil95.S.K().clear();
        ReflectionUtil101.P.O().clear();
    }

    public final void O(long a10, @NotNull PolygonRenderPass polygon, float x10, float y10, float w2, float h10, @NotNull Color[] colors) {
        Color color;
        PolygonRenderPass ib2;
        long l10;
        block20: {
            Color[] colorArray;
            block18: {
                block19: {
                    Color color2;
                    PolygonRenderPass ib3;
                    CallSite callSite;
                    long l11;
                    block17: {
                        Color[] colorArray2;
                        block15: {
                            block16: {
                                Color color3;
                                PolygonRenderPass ib4;
                                block14: {
                                    Color[] colorArray3;
                                    block12: {
                                        block13: {
                                            long l12 = a10 = a ^ a10;
                                            l10 = l12 ^ 0x43CEA114E4F8L;
                                            l11 = l12 ^ 0x417A73F3EB05L;
                                            Intrinsics.checkNotNullParameter(polygon, (String)((Object)RenderUtil.a("v", (int)13577, (long)(0x7B4B292FBF45584CL ^ a10))));
                                            CallSite callSite2 = ReflectionInterop.a("A", (long)212789557016060267L, (long)a10);
                                            Intrinsics.checkNotNullParameter(colors, (String)((Object)RenderUtil.a("v", (int)1686, (long)(0x6ACE3ADB85EBEBDBL ^ a10))));
                                            callSite = callSite2;
                                            try {
                                                try {
                                                    ib4 = PolygonRenderPass.P(PolygonRenderPass.P(polygon, x10, y10 + h10, 0.0f, l11, 4, null).N(colors[0], l10), x10 + w2, y10 + h10, 0.0f, l11, 4, null);
                                                    colorArray3 = colors;
                                                    if (callSite != null) break block12;
                                                    if (colorArray3.length <= 1) break block13;
                                                }
                                                catch (IllegalArgumentException illegalArgumentException) {
                                                    throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)246938323288648567L, (long)a10);
                                                }
                                                color3 = colors[1];
                                                break block14;
                                            }
                                            catch (IllegalArgumentException illegalArgumentException) {
                                                throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)246938323288648567L, (long)a10);
                                            }
                                        }
                                        colorArray3 = colors;
                                    }
                                    color3 = colorArray3[0];
                                }
                                try {
                                    try {
                                        ib3 = PolygonRenderPass.P(ib4.N(color3, l10), x10 + w2, y10, 0.0f, l11, 4, null);
                                        colorArray2 = colors;
                                        if (callSite != null) break block15;
                                        if (colorArray2.length <= 1) break block16;
                                    }
                                    catch (IllegalArgumentException illegalArgumentException) {
                                        throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)246938323288648567L, (long)a10);
                                    }
                                    color2 = colors[WatermarkWidget];
                                    break block17;
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)246938323288648567L, (long)a10);
                                }
                            }
                            colorArray2 = colors;
                        }
                        color2 = colorArray2[0];
                    }
                    try {
                        try {
                            ib2 = PolygonRenderPass.P(ib3.N(color2, l10), x10, y10, 0.0f, l11, 4, null);
                            colorArray = colors;
                            if (callSite != null) break block18;
                            if (colorArray.length <= 1) break block19;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)246938323288648567L, (long)a10);
                        }
                        color = colors[3];
                        break block20;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)246938323288648567L, (long)a10);
                    }
                }
                colorArray = colors;
            }
            color = colorArray[0];
        }
        ib2.N(color, l10);
    }

    public final void r(@NotNull Matrix3x2fStack matrices, short a10, float x10, float y10, int a11, float w2, int a12, float h10, @NotNull Color[] colors) {
        Color color;
        PolygonRenderPass ib2;
        long l10;
        long l11;
        long l12;
        block20: {
            Color[] colorArray;
            block18: {
                block19: {
                    Color color2;
                    PolygonRenderPass ib3;
                    CallSite callSite;
                    long l13;
                    block17: {
                        Color[] colorArray2;
                        block15: {
                            block16: {
                                Color color3;
                                PolygonRenderPass ib4;
                                block14: {
                                    Color[] colorArray3;
                                    block12: {
                                        block13: {
                                            long l14 = l12 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
                                            l11 = l14 ^ 0x372D8515200L;
                                            long l15 = l14 ^ 0x14E017B566F8L;
                                            l13 = l14 ^ 0x1C60AB65DFDL;
                                            l10 = l14 ^ 0x68A57BF0B5DEL;
                                            CallSite callSite2 = ReflectionInterop.a("A", (long)-5473076112384895085L, (long)l12);
                                            Intrinsics.checkNotNullParameter(matrices, (String)((Object)RenderUtil.a("v", (int)27231, (long)(0x20CC98E78156B1E5L ^ l12))));
                                            Intrinsics.checkNotNullParameter(colors, (String)((Object)RenderUtil.a("v", (int)16772, (long)(0x71EEF8294B521A2AL ^ l12))));
                                            callSite = callSite2;
                                            try {
                                                try {
                                                    VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
                                                    Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)RenderUtil.a("v", (int)17978, (long)(0x7517C93625A9D81L ^ l12))));
                                                    ib4 = PolygonRenderPass.P(PolygonRenderPass.P(new PolygonRenderPass(vertexFormat, 0, false, (int)RenderUtil.b("u", (int)19197, (long)(0x16DEED7AC0EAFB84L ^ l12)), l15, null), x10, y10 + h10, 0.0f, l13, 4, null).N(colors[0], l11), x10 + w2, y10 + h10, 0.0f, l13, 4, null);
                                                    colorArray3 = colors;
                                                    if (callSite != null) break block12;
                                                    if (colorArray3.length <= 1) break block13;
                                                }
                                                catch (IllegalArgumentException illegalArgumentException) {
                                                    throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)-5362364780197094001L, (long)l12);
                                                }
                                                color3 = colors[1];
                                                break block14;
                                            }
                                            catch (IllegalArgumentException illegalArgumentException) {
                                                throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)-5362364780197094001L, (long)l12);
                                            }
                                        }
                                        colorArray3 = colors;
                                    }
                                    color3 = colorArray3[0];
                                }
                                try {
                                    try {
                                        ib3 = PolygonRenderPass.P(ib4.N(color3, l11), x10 + w2, y10, 0.0f, l13, 4, null);
                                        colorArray2 = colors;
                                        if (callSite != null) break block15;
                                        if (colorArray2.length <= 1) break block16;
                                    }
                                    catch (IllegalArgumentException illegalArgumentException) {
                                        throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)-5362364780197094001L, (long)l12);
                                    }
                                    color2 = colors[WatermarkWidget];
                                    break block17;
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)-5362364780197094001L, (long)l12);
                                }
                            }
                            colorArray2 = colors;
                        }
                        color2 = colorArray2[0];
                    }
                    try {
                        try {
                            ib2 = PolygonRenderPass.P(ib3.N(color2, l11), x10, y10, 0.0f, l13, 4, null);
                            colorArray = colors;
                            if (callSite != null) break block18;
                            if (colorArray.length <= 1) break block19;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)-5362364780197094001L, (long)l12);
                        }
                        color = colors[3];
                        break block20;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)-5362364780197094001L, (long)l12);
                    }
                }
                colorArray = colors;
            }
            color = colorArray[0];
        }
        PolygonRenderPass.j(ib2.N(color, l11), ShaderManager.S.b(), null, l10, null, null, new Matrix3x2f((Matrix3x2fc)matrices), null, (int)RenderUtil.b("u", (int)23152, (long)(0x1231A22BCA86B0BL ^ l12)), null);
    }

    public final void s(@Nullable Matrix3x2fStack matrices, float x10, float y10, long a10, float width, float height, @NotNull Color c10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x2E723AAF98E3L;
        long l12 = l10 ^ 0x2CC6E848971EL;
        long l13 = l10 ^ 0x53A94D425D2CL;
        long l14 = l10 ^ 0x45A5990E7F3DL;
        Intrinsics.checkNotNullParameter(c10, "c");
        VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)RenderUtil.a("v", (int)10021, (long)(0x5E71B7B1D6AEB670L ^ a10))));
        VertexFormat vertexFormat2 = vertexFormat;
        PolygonRenderPass.j(PolygonRenderPass.P(PolygonRenderPass.P(PolygonRenderPass.P(PolygonRenderPass.P(PolygonRenderPass.P(PolygonRenderPass.P(PolygonRenderPass.P(PolygonRenderPass.P(new PolygonRenderPass(l13, vertexFormat2, 4, true), x10, y10, 0.0f, l12, 4, null).N(c10, l11), x10, y10 + height, 0.0f, l12, 4, null).N(c10, l11), x10, y10 + height, 0.0f, l12, 4, null).N(c10, l11), x10 + width, y10 + height, 0.0f, l12, 4, null).N(c10, l11), x10 + width, y10 + height, 0.0f, l12, 4, null).N(c10, l11), x10 + width, y10, 0.0f, l12, 4, null).N(c10, l11), x10 + width, y10, 0.0f, l12, 4, null).N(c10, l11), x10, y10, 0.0f, l12, 4, null).N(c10, l11), ShaderManager.S.d(), null, l14, null, null, new Matrix3x2f((Matrix3x2fc)matrices), null, (int)RenderUtil.b("u", (int)13242, (long)(0x6A400343B23BC827L ^ a10)), null);
    }

    public final void h(@NotNull DrawContext context, long a10, @NotNull Rectangle r12) {
        long l10 = (a10 = a ^ a10) ^ 0x5411E9D8C3BAL;
        Intrinsics.checkNotNullParameter(context, (String)((Object)RenderUtil.a("v", (int)21731, (long)(0x13F837EA533611CDL ^ a10))));
        Intrinsics.checkNotNullParameter(r12, (String)((Object)RenderUtil.a("v", (int)23802, (long)(0x75955062730599DEL ^ a10))));
        Vector2f vector2f = new Vector2f();
        Vector2f vector2f2 = new Vector2f();
        context.getMatrices().transformPosition(r12.J(), r12.V(), vector2f);
        context.getMatrices().transformPosition(r12.x(), r12.o(), vector2f2);
        context.enableScissor((int)vector2f.x, (int)vector2f.y, (int)vector2f2.x, (int)vector2f2.y);
        ReflectionUtil74.Y.V(new Rectangle(vector2f.x, vector2f.y, vector2f2.x, vector2f2.y), l10);
    }

    public final void a(long a10, @NotNull DrawContext context) {
        long l10 = (a10 = a ^ a10) ^ 0x627DE938A467L;
        Intrinsics.checkNotNullParameter(context, (String)((Object)RenderUtil.a("v", (int)24412, (long)(0x6FD5470451246E88L ^ a10))));
        context.disableScissor();
        ReflectionUtil74.Y.N(l10);
    }

    private final void l(long l10, PolygonRenderPass ib2, float f10, float f11, float f12, float f13, Color color) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x687E79572604L;
        long l13 = l11 ^ 0x1BC70D47091FL;
        ib2.s(f10, l12, f11, 0.0f).N(color, l13);
        ib2.s(f10, l12, f13, 0.0f).N(color, l13);
        ib2.s(f12, l12, f13, 0.0f).N(color, l13);
        ib2.s(f12, l12, f11, 0.0f).N(color, l13);
    }

    public final void f(@NotNull Matrix3x2f matrices, @NotNull Identifier id2, float x10, float y10, float width, float height, @NotNull Color color1, @NotNull Color color2, @NotNull Color color3, long a10, @NotNull Color color4, float uStart, float vStart, float uEnd, float vEnd, boolean altBlend) {
        RenderPipeline renderPipeline;
        PolygonRenderPass ib2;
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x3AD1C117E7A7L;
        long l12 = l10 ^ 0x2D430EF3D35FL;
        long l13 = l10 ^ 0x34ABE93E738FL;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        long l14 = l10 ^ 0x386513F0E85AL;
        long l15 = l10 ^ 0x71E66A72202L;
        int n13 = (int)(l15 >>> 32);
        int n14 = (int)(l15 << 32 >>> 48);
        int n15 = (int)(l15 << 48 >>> 48);
        long l16 = l10 ^ 0x510662B60079L;
        Intrinsics.checkNotNullParameter(matrices, (String)((Object)RenderUtil.a("v", (int)2184, (long)(0x72AF8ABB3491E6AAL ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)RenderUtil.a("v", (int)20824, (long)(0x3EE2523E2E9A3F4CL ^ a10))));
        Intrinsics.checkNotNullParameter(color1, (String)((Object)RenderUtil.a("v", (int)20206, (long)(0x4BF9F5300EDFA0EBL ^ a10))));
        Intrinsics.checkNotNullParameter(color2, (String)((Object)RenderUtil.a("v", (int)13818, (long)(0x4C83CF6FF820DBE1L ^ a10))));
        Intrinsics.checkNotNullParameter(color3, (String)((Object)RenderUtil.a("v", (int)16195, (long)(0x1FB6E8A31695516EL ^ a10))));
        Intrinsics.checkNotNullParameter(color4, (String)((Object)RenderUtil.a("v", (int)15257, (long)(0x1FC94E4E12E655B8L ^ a10))));
        GpuTextureView gpuTextureView = Mc.H((short)n10, (short)n11, n12).getTextureManager().getTexture(id2).getGlTextureView();
        Intrinsics.checkNotNullExpressionValue(gpuTextureView, (String)((Object)RenderUtil.a("v", (int)13250, (long)(0x49C66CD1DCB45DD7L ^ a10))));
        GpuTextureView gpuTextureView2 = gpuTextureView;
        VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)RenderUtil.a("v", (int)24312, (long)(0x1D1C4A071F130FEL ^ a10))));
        PolygonRenderPass ib3 = new PolygonRenderPass(vertexFormat, 0, false, (int)RenderUtil.b("u", (int)4033, (long)(0x1E08A4FC3B448B08L ^ a10)), l12, null);
        try {
            PolygonRenderPass.P(ib3, x10 + 0.0f, y10 + height, 0.0f, l14, 4, null).k(n13, uStart, vEnd, (short)n14, (char)n15).N(color1, l11);
            PolygonRenderPass.P(ib3, x10 + width, y10 + height, 0.0f, l14, 4, null).k(n13, uEnd, vEnd, (short)n14, (char)n15).N(color2, l11);
            PolygonRenderPass.P(ib3, x10 + width, y10 + 0.0f, 0.0f, l14, 4, null).k(n13, uEnd, vStart, (short)n14, (char)n15).N(color3, l11);
            PolygonRenderPass.P(ib3, x10 + 0.0f, y10 + 0.0f, 0.0f, l14, 4, null).k(n13, uStart, vStart, (short)n14, (char)n15).N(color4, l11);
            ib2 = ib3;
            renderPipeline = altBlend ? ShaderManager.S.t() : ShaderManager.S.W();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)14130956207122472L, (long)a10);
        }
        Framebuffer framebuffer = Mc.H((short)n10, (short)n11, n12).getFramebuffer();
        Intrinsics.checkNotNullExpressionValue(framebuffer, (String)((Object)RenderUtil.a("v", (int)10023, (long)(0x5E77396E5953C926L ^ a10))));
        PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l16, null, null, matrices, MapsKt.mapOf(TuplesKt.AutoArmor(RenderUtil.a("v", (int)13795, (long)(0x3AE17F811480DBECL ^ a10)), gpuTextureView2)), (int)RenderUtil.b("u", (int)32432, (long)(0x7C5239D8F0147A66L ^ a10)), null);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static void M(RenderUtil var0, Matrix3x2f var1Fixall, Identifier var2_2, float var3_3, float var4_4, float var5_5, float var6_6, Color var7_7, Color var8_8, Color var9_9, Color var10_10, float var11_11, float var12_12, float var13_13, long var14_14, float var16_15, boolean var17_16, int var18_17, Object var19_18) {
        block42: {
            block41: {
                block39: {
                    block40: {
                        block37: {
                            block38: {
                                block35: {
                                    block36: {
                                        block33: {
                                            block34: {
                                                block31: {
                                                    block32: {
                                                        block29: {
                                                            block30: {
                                                                block27: {
                                                                    block28: {
                                                                        block25: {
                                                                            block26: {
                                                                                var20_19 = (var14_14 = RenderUtil.a ^ var14_14) ^ 42270859919011L;
                                                                                var22_20 = ReflectionInterop.a("A", (long)245643550198259952L, (long)var14_14);
                                                                                try {
                                                                                    EnumHolder135 = var18_17 & RenderUtil.b("u", (int)18199, (long)(4442535146586194182L ^ var14_14));
                                                                                    if (var22_20 != null) break block25;
                                                                                    if (EnumHolder135 == 0) break block26;
                                                                                }
                                                                                catch (IllegalArgumentException Proxy) {
                                                                                    throw ReflectionInterop.a("A", (Object)Proxy, (long)213362845431687916L, (long)var14_14);
                                                                                }
                                                                                ShaderManager = Color.WHITE;
                                                                                Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)RenderUtil.a("v", (int)9178, (long)(3395566265188241214L ^ var14_14)));
                                                                                var7_7 = ShaderManager;
                                                                            }
                                                                            EnumHolder135 = var18_17 & RenderUtil.b("u", (int)26785, (long)(2616738825018502820L ^ var14_14));
                                                                        }
                                                                        try {
                                                                            Internal36 = var22_20;
                                                                            if (var14_14 > 0L) {
                                                                                if (Internal36 != null) break block27;
                                                                                if (EnumHolder135 == 0) break block28;
                                                                            }
                                                                            ** GOTO lbl32
                                                                        }
                                                                        catch (IllegalArgumentException ReflectionUtil156) {
                                                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)213362845431687916L, (long)var14_14);
                                                                        }
                                                                        var8_8 = var7_7;
                                                                    }
                                                                    EnumHolder135 = var18_17 & RenderUtil.b("u", (int)45, (long)(1923966025415591469L ^ var14_14));
                                                                }
                                                                try {
                                                                    Internal36 = var22_20;
lbl32:
                                                                    // WatermarkWidget sources

                                                                    if (var14_14 > 0L) {
                                                                        if (Internal36 != null) break block29;
                                                                        if (EnumHolder135 == 0) break block30;
                                                                    }
                                                                    ** GOTO lbl45
                                                                }
                                                                catch (IllegalArgumentException EnumHolder136) {
                                                                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)213362845431687916L, (long)var14_14);
                                                                }
                                                                var9_9 = var8_8;
                                                            }
                                                            EnumHolder135 = var18_17 & RenderUtil.b("u", (int)10447, (long)(4657700362792283857L ^ var14_14));
                                                        }
                                                        try {
                                                            Internal36 = var22_20;
lbl45:
                                                            // WatermarkWidget sources

                                                            if (var14_14 >= 0L) {
                                                                if (Internal36 != null) break block31;
                                                                if (EnumHolder135 == 0) break block32;
                                                            }
                                                            ** GOTO lbl58
                                                        }
                                                        catch (IllegalArgumentException EnumHolder137) {
                                                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)213362845431687916L, (long)var14_14);
                                                        }
                                                        var10_10 = var9_9;
                                                    }
                                                    EnumHolder135 = var18_17 & RenderUtil.b("u", (int)28039, (long)(3918509140303801230L ^ var14_14));
                                                }
                                                try {
                                                    Internal36 = var22_20;
lbl58:
                                                    // WatermarkWidget sources

                                                    if (var14_14 > 0L) {
                                                        if (Internal36 != null) break block33;
                                                        if (EnumHolder135 == 0) break block34;
                                                    }
                                                    ** GOTO lbl71
                                                }
                                                catch (IllegalArgumentException ReflectionUtil157) {
                                                    throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)213362845431687916L, (long)var14_14);
                                                }
                                                var11_11 = 0.0f;
                                            }
                                            EnumHolder135 = var18_17 & RenderUtil.b("u", (int)20200, (long)(5249014044070201592L ^ var14_14));
                                        }
                                        try {
                                            Internal36 = var22_20;
lbl71:
                                            // WatermarkWidget sources

                                            if (var14_14 > 0L) {
                                                if (Internal36 != null) break block35;
                                                if (EnumHolder135 == 0) break block36;
                                            }
                                            ** GOTO lbl84
                                        }
                                        catch (IllegalArgumentException RenderUtil08) {
                                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)213362845431687916L, (long)var14_14);
                                        }
                                        var12_12 = 0.0f;
                                    }
                                    EnumHolder135 = var18_17 & RenderUtil.b("u", (int)16565, (long)(6571726575844017855L ^ var14_14));
                                }
                                try {
                                    Internal36 = var22_20;
lbl84:
                                    // WatermarkWidget sources

                                    if (var14_14 > 0L) {
                                        if (Internal36 != null) break block37;
                                        if (EnumHolder135 == 0) break block38;
                                    }
                                    ** GOTO lbl97
                                }
                                catch (IllegalArgumentException ItemUtil10) {
                                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)213362845431687916L, (long)var14_14);
                                }
                                var13_13 = 1.0f;
                            }
                            EnumHolder135 = var18_17 & RenderUtil.b("u", (int)4808, (long)(1991624079302071515L ^ var14_14));
                        }
                        try {
                            Internal36 = var22_20;
lbl97:
                            // WatermarkWidget sources

                            if (var14_14 >= 0L) {
                                if (Internal36 != null) break block39;
                                if (EnumHolder135 == 0) break block40;
                            }
                            ** GOTO lbl110
                        }
                        catch (IllegalArgumentException v10) {
                            throw ReflectionInterop.a("A", (Object)v10, (long)213362845431687916L, (long)var14_14);
                        }
                        var16_15 = 1.0f;
                    }
                    EnumHolder135 = var18_17 & RenderUtil.b("u", (int)24708, (long)(7111229435026826885L ^ var14_14));
                }
                try {
                    Internal36 = var22_20;
lbl110:
                    // WatermarkWidget sources

                    if (Internal36 != null) break block41;
                    if (EnumHolder135 == 0) break block42;
                }
                catch (IllegalArgumentException v11) {
                    throw ReflectionInterop.a("A", (Object)v11, (long)213362845431687916L, (long)var14_14);
                }
                EnumHolder135 = 0;
            }
            var17_16 = EnumHolder135;
        }
        var0.f(var1Fixall, var2_2, var3_3, var4_4, var5_5, var6_6, var7_7, var8_8, var9_9, var20_19, var10_10, var11_11, var12_12, var13_13, var16_15, var17_16);
    }

    public final void O(@NotNull PolygonRenderPass polygon, float x10, float y10, float width, float height, @NotNull Color color1, @NotNull Color color2, @NotNull Color color3, @NotNull Color color4, int a10, float uStart, float vStart, int a11, float uEnd, char a12, float vEnd) {
        long l10;
        long l11 = l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l12 = l11 ^ 0x6C3CB4E7B357L;
        long l13 = l11 ^ 0x6E886600BCAAL;
        long l14 = l11 ^ 0x51F3135776F2L;
        int n10 = (int)(l14 >>> 32);
        int n11 = (int)(l14 << 32 >>> 48);
        int n12 = (int)(l14 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(polygon, (String)((Object)RenderUtil.a("v", (int)6302, (long)(0x793DE736B4662247L ^ l10))));
        Intrinsics.checkNotNullParameter(color1, (String)((Object)RenderUtil.a("v", (int)25928, (long)(0x278291F3356DF9BL ^ l10))));
        Intrinsics.checkNotNullParameter(color2, (String)((Object)RenderUtil.a("v", (int)26483, (long)(0x69433AD128AA5D8DL ^ l10))));
        Intrinsics.checkNotNullParameter(color3, (String)((Object)RenderUtil.a("v", (int)31515, (long)(0x7AC8E203757D41FCL ^ l10))));
        Intrinsics.checkNotNullParameter(color4, (String)((Object)RenderUtil.a("v", (int)18614, (long)(0xDEC45DEEAADF26DL ^ l10))));
        PolygonRenderPass.P(polygon, x10 + 0.0f, y10 + height, 0.0f, l13, 4, null).k(n10, uStart, vEnd, (short)n11, (char)n12).N(color1, l12);
        PolygonRenderPass.P(polygon, x10 + width, y10 + height, 0.0f, l13, 4, null).k(n10, uEnd, vEnd, (short)n11, (char)n12).N(color2, l12);
        PolygonRenderPass.P(polygon, x10 + width, y10 + 0.0f, 0.0f, l13, 4, null).k(n10, uEnd, vStart, (short)n11, (char)n12).N(color3, l12);
        PolygonRenderPass.P(polygon, x10 + 0.0f, y10 + 0.0f, 0.0f, l13, 4, null).k(n10, uStart, vStart, (short)n11, (char)n12).N(color4, l12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static void w(RenderUtil var0, PolygonRenderPass var1Fixall, float var2_2, float var3_3, float var4_4, float var5_5, Color var6_6, Color var7_7, Color var8_8, Color var9_9, long var10_10, float var12_11, float var13_12, float var14_13, float var15_14, int var16_15, Object var17_16) {
        block32: {
            block33: {
                block30: {
                    block31: {
                        block28: {
                            block29: {
                                block26: {
                                    block27: {
                                        block24: {
                                            block25: {
                                                block22: {
                                                    block23: {
                                                        block20: {
                                                            block21: {
                                                                EnumHolder135 = (var10_10 = RenderUtil.a ^ var10_10) ^ 38825206419193L;
                                                                var18_17 = (int)(EnumHolder135 >>> 32);
                                                                var19_18 = (int)(EnumHolder135 << 32 >>> 48);
                                                                var20_19 = (int)(EnumHolder135 << 48 >>> 48);
                                                                var21_20 = ReflectionInterop.a("A", (long)-6358273077575728038L, (long)var10_10);
                                                                try {
                                                                    Proxy = var16_15 & RenderUtil.b("u", (int)30703, (long)(9201089654966048092L ^ var10_10));
                                                                    if (var21_20 != null) break block20;
                                                                    if (Proxy == 0) break block21;
                                                                }
                                                                catch (IllegalArgumentException ShaderManager) {
                                                                    throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-6459191336712188346L, (long)var10_10);
                                                                }
                                                                Internal36 = Color.WHITE;
                                                                Intrinsics.checkNotNullExpressionValue(Internal36, (String)RenderUtil.a("v", (int)29345, (long)(6434464427720063715L ^ var10_10)));
                                                                var6_6 = Internal36;
                                                            }
                                                            Proxy = var16_15 & RenderUtil.b("u", (int)13401, (long)(2732888481014748925L ^ var10_10));
                                                        }
                                                        try {
                                                            ReflectionUtil156 = var21_20;
                                                            if (var10_10 >= 0L) {
                                                                if (ReflectionUtil156 != null) break block22;
                                                                if (Proxy == 0) break block23;
                                                            }
                                                            ** GOTO lbl36
                                                        }
                                                        catch (IllegalArgumentException EnumHolder136) {
                                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-6459191336712188346L, (long)var10_10);
                                                        }
                                                        var7_7 = var6_6;
                                                    }
                                                    Proxy = var16_15 & RenderUtil.b("u", (int)17032, (long)(5944934525359546421L ^ var10_10));
                                                }
                                                try {
                                                    ReflectionUtil156 = var21_20;
lbl36:
                                                    // WatermarkWidget sources

                                                    if (var10_10 > 0L) {
                                                        if (ReflectionUtil156 != null) break block24;
                                                        if (Proxy == 0) break block25;
                                                    }
                                                    ** GOTO lbl49
                                                }
                                                catch (IllegalArgumentException EnumHolder137) {
                                                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-6459191336712188346L, (long)var10_10);
                                                }
                                                var8_8 = var7_7;
                                            }
                                            Proxy = var16_15 & RenderUtil.b("u", (int)28391, (long)(7068532733148351561L ^ var10_10));
                                        }
                                        try {
                                            ReflectionUtil156 = var21_20;
lbl49:
                                            // WatermarkWidget sources

                                            if (var10_10 >= 0L) {
                                                if (ReflectionUtil156 != null) break block26;
                                                if (Proxy == 0) break block27;
                                            }
                                            ** GOTO lbl62
                                        }
                                        catch (IllegalArgumentException ReflectionUtil157) {
                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-6459191336712188346L, (long)var10_10);
                                        }
                                        var9_9 = var8_8;
                                    }
                                    Proxy = var16_15 & RenderUtil.b("u", (int)11948, (long)(3546640230522391568L ^ var10_10));
                                }
                                try {
                                    ReflectionUtil156 = var21_20;
lbl62:
                                    // WatermarkWidget sources

                                    if (var10_10 > 0L) {
                                        if (ReflectionUtil156 != null) break block28;
                                        if (Proxy == 0) break block29;
                                    }
                                    ** GOTO lbl75
                                }
                                catch (IllegalArgumentException RenderUtil08) {
                                    throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-6459191336712188346L, (long)var10_10);
                                }
                                var12_11 = 0.0f;
                            }
                            Proxy = var16_15 & RenderUtil.b("u", (int)10946, (long)(3347738495655676029L ^ var10_10));
                        }
                        try {
                            ReflectionUtil156 = var21_20;
lbl75:
                            // WatermarkWidget sources

                            if (var10_10 >= 0L) {
                                if (ReflectionUtil156 != null) break block30;
                                if (Proxy == 0) break block31;
                            }
                            ** GOTO lbl88
                        }
                        catch (IllegalArgumentException ItemUtil10) {
                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-6459191336712188346L, (long)var10_10);
                        }
                        var13_12 = 0.0f;
                    }
                    Proxy = var16_15 & RenderUtil.b("u", (int)18587, (long)(7558387574982142526L ^ var10_10));
                }
                try {
                    ReflectionUtil156 = var21_20;
lbl88:
                    // WatermarkWidget sources

                    if (ReflectionUtil156 != null) break block32;
                    if (Proxy == 0) break block33;
                }
                catch (IllegalArgumentException v10) {
                    throw ReflectionInterop.a("A", (Object)v10, (long)-6459191336712188346L, (long)var10_10);
                }
                var14_13 = 1.0f;
            }
            Proxy = var16_15 & RenderUtil.b("u", (int)12358, (long)(4086103740311933639L ^ var10_10));
        }
        if (Proxy != 0) {
            var15_14 = 1.0f;
        }
        var0.O(var1Fixall, var2_2, var3_3, var4_4, var5_5, var6_6, var7_7, var8_8, var9_9, var18_17, var12_11, var13_12, var19_18, var14_13, (char)var20_19, var15_14);
    }

    public final void S(@NotNull Matrix4f matrices, @NotNull Identifier id2, float x10, float y10, float width, float height, @NotNull Color color1, @NotNull Color color2, long a10, @NotNull Color color3, @NotNull Color color4, boolean altBlend, float uStart, float vStart, float uEnd, float vEnd) {
        RenderPipeline renderPipeline;
        PolygonRenderPass ib2;
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x433C87CFD0B8L;
        long l12 = l10 ^ 0x54AE482BE440L;
        long l13 = l10 ^ 0x4D46AFE64490L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        long l14 = l10 ^ 0x41885528DF45L;
        long l15 = l10 ^ 0x7EF3207F151DL;
        int n13 = (int)(l15 >>> 32);
        int n14 = (int)(l15 << 32 >>> 48);
        int n15 = (int)(l15 << 48 >>> 48);
        long l16 = l10 ^ 0x28EB246E3766L;
        Intrinsics.checkNotNullParameter(matrices, (String)((Object)RenderUtil.a("v", (int)27231, (long)(0x20CCD8A9DEC8335DL ^ a10))));
        Intrinsics.checkNotNullParameter(id2, (String)((Object)RenderUtil.a("v", (int)6691, (long)(0x1DBCA246E49F4308L ^ a10))));
        Intrinsics.checkNotNullParameter(color1, (String)((Object)RenderUtil.a("v", (int)25928, (long)(0x278061F007EBC74L ^ a10))));
        Intrinsics.checkNotNullParameter(color2, (String)((Object)RenderUtil.a("v", (int)26483, (long)(0x694315D11B823E62L ^ a10))));
        Intrinsics.checkNotNullParameter(color3, (String)((Object)RenderUtil.a("v", (int)31515, (long)(0x7AC8CD0346552213L ^ a10))));
        Intrinsics.checkNotNullParameter(color4, (String)((Object)RenderUtil.a("v", (int)18614, (long)(0xDEC6ADED9859182L ^ a10))));
        float f10 = height / WatermarkWidget.0f;
        float f11 = width / WatermarkWidget.0f;
        GpuTextureView gpuTextureView = Mc.H((short)n10, (short)n11, n12).getTextureManager().getTexture(id2).getGlTextureView();
        Intrinsics.checkNotNullExpressionValue(gpuTextureView, (String)((Object)RenderUtil.a("v", (int)32397, (long)(0x78C7172FFEDD2784L ^ a10))));
        GpuTextureView gpuTextureView2 = gpuTextureView;
        VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)RenderUtil.a("v", (int)10293, (long)(0x5030F8092C0CF10EL ^ a10))));
        PolygonRenderPass ib3 = new PolygonRenderPass(vertexFormat, 0, false, (int)RenderUtil.b("u", (int)19197, (long)(0x16DEAD349F74793CL ^ a10)), l12, null);
        try {
            PolygonRenderPass.P(ib3, x10 - f10, y10 + f10, 0.0f, l14, 4, null).k(n13, uStart, vEnd, (short)n14, (char)n15).N(color1, l11);
            PolygonRenderPass.P(ib3, x10 + f11, y10 + f10, 0.0f, l14, 4, null).k(n13, uEnd, vEnd, (short)n14, (char)n15).N(color2, l11);
            PolygonRenderPass.P(ib3, x10 + f11, y10 - f10, 0.0f, l14, 4, null).k(n13, uEnd, vStart, (short)n14, (char)n15).N(color3, l11);
            PolygonRenderPass.P(ib3, x10 - f11, y10 - f10, 0.0f, l14, 4, null).k(n13, uStart, vStart, (short)n14, (char)n15).N(color4, l11);
            ib2 = ib3;
            renderPipeline = altBlend ? ShaderManager.S.t() : ShaderManager.S.W();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)3975919717345386295L, (long)a10);
        }
        Framebuffer framebuffer = Mc.H((short)n10, (short)n11, n12).getFramebuffer();
        Intrinsics.checkNotNullExpressionValue(framebuffer, (String)((Object)RenderUtil.a("v", (int)18194, (long)(0x1846CFC1BF679E2BL ^ a10))));
        PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l16, null, matrices, (Matrix3x2f)new Matrix3x2fStack(), MapsKt.mapOf(TuplesKt.AutoArmor(RenderUtil.a("v", (int)9330, (long)(0x3BC6255B18AD7D60L ^ a10)), gpuTextureView2)), 4, null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static void q(RenderUtil var0, Matrix4f var1Fixall, Identifier var2_2, float var3_3, float var4_4, float var5_5, float var6_6, Color var7_7, Color var8_8, Color var9_9, Color var10_10, boolean var11_11, float var12_12, long var13_13, float var15_14, float var16_15, float var17_16, int var18_17, Object var19_18) {
        block37: {
            block38: {
                block35: {
                    block36: {
                        block33: {
                            block34: {
                                block31: {
                                    block32: {
                                        block29: {
                                            block30: {
                                                block27: {
                                                    block28: {
                                                        block25: {
                                                            block26: {
                                                                block23: {
                                                                    block24: {
                                                                        var20_19 = (var13_13 = RenderUtil.a ^ var13_13) ^ 48942033299158L;
                                                                        var22_20 = ReflectionInterop.a("A", (long)-6052063162664857702L, (long)var13_13);
                                                                        try {
                                                                            EnumHolder135 = var18_17 & RenderUtil.b("u", (int)13401, (long)(2732853007051726141L ^ var13_13));
                                                                            if (var22_20 != null) break block23;
                                                                            if (EnumHolder135 == 0) break block24;
                                                                        }
                                                                        catch (IllegalArgumentException Proxy) {
                                                                            throw ReflectionInterop.a("A", (Object)Proxy, (long)-5936738820833393274L, (long)var13_13);
                                                                        }
                                                                        ShaderManager = Color.WHITE;
                                                                        Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)RenderUtil.a("v", (int)29345, (long)(6434499838333497635L ^ var13_13)));
                                                                        var7_7 = ShaderManager;
                                                                    }
                                                                    EnumHolder135 = var18_17 & RenderUtil.b("u", (int)17032, (long)(5944899635914730485L ^ var13_13));
                                                                }
                                                                try {
                                                                    Internal36 = var22_20;
                                                                    if (var13_13 >= 0L) {
                                                                        if (Internal36 != null) break block25;
                                                                        if (EnumHolder135 == 0) break block26;
                                                                    }
                                                                    ** GOTO lbl32
                                                                }
                                                                catch (IllegalArgumentException ReflectionUtil156) {
                                                                    throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-5936738820833393274L, (long)var13_13);
                                                                }
                                                                var8_8 = var7_7;
                                                            }
                                                            EnumHolder135 = var18_17 & RenderUtil.b("u", (int)28391, (long)(7068498422081144713L ^ var13_13));
                                                        }
                                                        try {
                                                            Internal36 = var22_20;
lbl32:
                                                            // WatermarkWidget sources

                                                            if (var13_13 >= 0L) {
                                                                if (Internal36 != null) break block27;
                                                                if (EnumHolder135 == 0) break block28;
                                                            }
                                                            ** GOTO lbl45
                                                        }
                                                        catch (IllegalArgumentException EnumHolder136) {
                                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-5936738820833393274L, (long)var13_13);
                                                        }
                                                        var9_9 = var8_8;
                                                    }
                                                    EnumHolder135 = var18_17 & RenderUtil.b("u", (int)11948, (long)(3546605267022809040L ^ var13_13));
                                                }
                                                try {
                                                    Internal36 = var22_20;
lbl45:
                                                    // WatermarkWidget sources

                                                    if (var13_13 > 0L) {
                                                        if (Internal36 != null) break block29;
                                                        if (EnumHolder135 == 0) break block30;
                                                    }
                                                    ** GOTO lbl58
                                                }
                                                catch (IllegalArgumentException EnumHolder137) {
                                                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-5936738820833393274L, (long)var13_13);
                                                }
                                                var10_10 = var9_9;
                                            }
                                            EnumHolder135 = var18_17 & RenderUtil.b("u", (int)10946, (long)(3347773900497617853L ^ var13_13));
                                        }
                                        try {
                                            Internal36 = var22_20;
lbl58:
                                            // WatermarkWidget sources

                                            if (var13_13 >= 0L) {
                                                if (Internal36 != null) break block31;
                                                if (EnumHolder135 == 0) break block32;
                                            }
                                            ** GOTO lbl71
                                        }
                                        catch (IllegalArgumentException ReflectionUtil157) {
                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-5936738820833393274L, (long)var13_13);
                                        }
                                        var11_11 = false;
                                    }
                                    EnumHolder135 = var18_17 & RenderUtil.b("u", (int)18587, (long)(7558423053877666302L ^ var13_13));
                                }
                                try {
                                    Internal36 = var22_20;
lbl71:
                                    // WatermarkWidget sources

                                    if (var13_13 >= 0L) {
                                        if (Internal36 != null) break block33;
                                        if (EnumHolder135 == 0) break block34;
                                    }
                                    ** GOTO lbl84
                                }
                                catch (IllegalArgumentException RenderUtil08) {
                                    throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-5936738820833393274L, (long)var13_13);
                                }
                                var12_12 = 0.0f;
                            }
                            EnumHolder135 = var18_17 & RenderUtil.b("u", (int)12358, (long)(4086138698880063751L ^ var13_13));
                        }
                        try {
                            Internal36 = var22_20;
lbl84:
                            // WatermarkWidget sources

                            if (var13_13 >= 0L) {
                                if (Internal36 != null) break block35;
                                if (EnumHolder135 == 0) break block36;
                            }
                            ** GOTO lbl97
                        }
                        catch (IllegalArgumentException ItemUtil10) {
                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-5936738820833393274L, (long)var13_13);
                        }
                        var15_14 = 0.0f;
                    }
                    EnumHolder135 = var18_17 & RenderUtil.b("u", (int)1109, (long)(1383409915271884083L ^ var13_13));
                }
                try {
                    Internal36 = var22_20;
lbl97:
                    // WatermarkWidget sources

                    if (Internal36 != null) break block37;
                    if (EnumHolder135 == 0) break block38;
                }
                catch (IllegalArgumentException v10) {
                    throw ReflectionInterop.a("A", (Object)v10, (long)-5936738820833393274L, (long)var13_13);
                }
                var16_15 = 1.0f;
            }
            EnumHolder135 = var18_17 & RenderUtil.b("u", (int)31578, (long)(8251996798934405679L ^ var13_13));
        }
        if (EnumHolder135 != 0) {
            var17_16 = 1.0f;
        }
        var0.S(var1Fixall, var2_2, var3_3, var4_4, var5_5, var6_6, var7_7, var8_8, var20_19, var9_9, var10_10, var11_11, var12_12, var15_14, var16_15, var17_16);
    }

    public final void o(@NotNull Matrix3x2fStack matrices, float x10, float y10, float x12, long a10, float y12, @NotNull Color color, @NotNull Color color2) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x49FDEB7F5C9EL;
        long l12 = l10 ^ 0x5E6F249B6866L;
        long l13 = l10 ^ 0x4B4939985363L;
        long l14 = l10 ^ 0x222A48DEBB40L;
        Intrinsics.checkNotNullParameter(matrices, (String)((Object)RenderUtil.a("v", (int)27231, (long)(0x20CCD268B278BF7BL ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)RenderUtil.a("v", (int)29524, (long)(0x2565A696FFD7266AL ^ a10))));
        Intrinsics.checkNotNullParameter(color2, (String)((Object)RenderUtil.a("v", (int)26483, (long)(0x69431F107732B244L ^ a10))));
        VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)RenderUtil.a("v", (int)17978, (long)(0x751361C5174931FL ^ a10))));
        PolygonRenderPass.j(PolygonRenderPass.P(PolygonRenderPass.P(new PolygonRenderPass(vertexFormat, 0, true, WatermarkWidget, l12, null), x10, y10, 0.0f, l13, 4, null).N(color, l11), x12, y12, 0.0f, l13, 4, null).N(color2, l11), ShaderManager.S.d(), null, l14, null, null, new Matrix3x2f((Matrix3x2fc)matrices), null, (int)RenderUtil.b("u", (int)23152, (long)(0x12350AD8F866595L ^ a10)), null);
    }

    public static void M(int n10, RenderUtil gk2, int n11, Matrix3x2fStack matrix3x2fStack, float f10, byte by2, float f11, float f12, float f13, Color color, Color color2, int n12, Object object) {
        long l10 = ((long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56) ^ a;
        long l11 = l10 ^ 0x400FBB2662ACL;
        if ((n12 & RenderUtil.b("u", (int)13401, (long)(0x25ED6D1947B99561L ^ l10))) != 0) {
            color2 = color;
        }
        gk2.o(matrix3x2fStack, f10, f11, f12, l11, f13, color, color2);
    }

    private final int c(int n10, int n11, float f10) {
        return MathKt.roundToInt((float)n10 + (float)(n11 - n10) * f10);
    }

    public final double u(double oldValue, double newValue, float interpolationValue) {
        return oldValue + (newValue - oldValue) * (double)interpolationValue;
    }

    public final double s(double oldValue, double newValue, double interpolationValue) {
        return oldValue + (newValue - oldValue) * interpolationValue;
    }

    public final float i(float oldValue, float newValue, float interpolationValue) {
        return oldValue + (newValue - oldValue) * interpolationValue;
    }

    @NotNull
    public final Vec3d P(@NotNull Vec3d pos, long a10) {
        int n10;
        int n11;
        Vec3d vec3d;
        int n12;
        int n13;
        int n14;
        block12: {
            block13: {
                Vec3d vec3d2;
                CallSite callSite;
                long l10;
                block11: {
                    CallSite callSite2;
                    Vec3d vec3d3;
                    block9: {
                        block10: {
                            block8: {
                                long l12 = a10 = a ^ a10;
                                l12 = l12 ^ 0x79F20AB036FDL;
                                n14 = (int)(l12 >>> 48);
                                n13 = (int)(l12 << 16 >>> 48);
                                n12 = (int)(l12 << 32 >>> 32);
                                l10 = l11 ^ 0x31FC6C20A27FL;
                                CallSite callSite3 = ReflectionInterop.a("A", (long)4962631159249348422L, (long)a10);
                                Intrinsics.checkNotNullParameter(pos, (String)((Object)RenderUtil.a("v", (int)32522, (long)(0x33E1D29E27DDD461L ^ a10))));
                                callSite = callSite3;
                                try {
                                    try {
                                        try {
                                            if (callSite != null || (vec3d2 = Mc.H((short)((short)n14), (short)((short)n13), (int)n12).getEntityRenderDispatcher().camera) == null) break block8;
                                        }
                                        catch (IllegalArgumentException illegalArgumentException) {
                                            throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)4990121832876191066L, (long)a10);
                                        }
                                        Vec3d vec3d2 = vec3d2.getCameraPos();
                                        vec3d2 = vec3d2;
                                        vec3d2 = vec3d4;
                                        callSite2 = callSite;
                                        if (a10 < 0L) break block9;
                                        if (callSite2 != null) break block10;
                                    }
                                    catch (IllegalArgumentException illegalArgumentException) {
                                        throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)4990121832876191066L, (long)a10);
                                    }
                                    if (vec3d3 != null) break block11;
                                }
                                catch (IllegalArgumentException illegalArgumentException) {
                                    throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)4990121832876191066L, (long)a10);
                                }
                            }
                            Vec3d vec3d2 = Vec3d.ZERO;
                            vec3d2 = vec3d2;
                            vec3d2 = vec3d5;
                        }
                        callSite2 = RenderUtil.a("v", (int)29342, (long)(0x5DB67BA284E659C9L ^ a10));
                    }
                    Intrinsics.checkNotNullExpressionValue(vec3d3, (String)((Object)callSite2));
                }
                vec3d = vec3d2;
                try {
                    int n10 = Mc.H((short)n14, (short)n13, n12).getWindow().getHeight();
                    n10 = this.w(l10);
                    if (callSite != null) break block12;
                    if (n10 == 0) break block13;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)4990121832876191066L, (long)a10);
                }
                n10 = WatermarkWidget;
                break block12;
            }
            n10 = 1;
        }
        int n15 = n11 * n10;
        Vector3f vector3f = new Vector3f();
        double d10 = pos.x - vec3d.x;
        double d11 = pos.y - vec3d.y;
        double d12 = pos.z - vec3d.z;
        Vector4f vector4f = new Vector4f((float)d10, (float)d11, (float)d12, 1.0f).mul((Matrix4fc)q);
        Matrix4f matrix4f = new Matrix4f((Matrix4fc)ProjectionUtil.A.V());
        Matrix4f matrix4f2 = new Matrix4f((Matrix4fc)i);
        matrix4f.mul((Matrix4fc)matrix4f2).project(vector4f.x(), vector4f.y(), vector4f.z(), e, vector3f);
        return new Vec3d((double)vector3f.x / (double)Mc.H((short)n14, (short)n13, n12).getWindow().getScaleFactor(), (double)((float)n15 - vector3f.y) / (double)Mc.H((short)n14, (short)n13, n12).getWindow().getScaleFactor(), (double)vector3f.z);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void K(@NotNull MatrixStack matrices, @NotNull ItemStack stack, long a) {
        block5: {
            EnumHolder135 = a = RenderUtil.a ^ a;
            Proxy = EnumHolder135 ^ 111692957021948L;
            var5_4 = (int)(Proxy >>> 48);
            var6_5 = (int)(Proxy << 16 >>> 32);
            var7_6 = (int)(Proxy << 48 >>> 48);
            ShaderManager = EnumHolder135 ^ 43004760867738L;
            var8_7 = (int)(ShaderManager >>> 48);
            var9_8 = (int)(ShaderManager << 16 >>> 48);
            var10_9 = (int)(ShaderManager << 32 >>> 32);
            Internal36 = ReflectionInterop.a("A", (long)-5640318376986717663L, (long)a);
            Intrinsics.checkNotNullParameter(matrices, (String)RenderUtil.a("v", (int)27231, (long)(2363460663932662871L ^ a)));
            Intrinsics.checkNotNullParameter(stack, (String)RenderUtil.a("v", (int)27771, (long)(8639408535352783433L ^ a)));
            var11_10 = Internal36;
            try {
                if (var11_10 == null) {
                    if (stack.isEmpty()) break block5;
                }
                ** GOTO lbl29
            }
            catch (Throwable ReflectionUtil156) {
                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-5753586359469123523L, (long)a);
            }
            matrices.push();
            matrices.translate(8.0f, 8.0f, 150.0f);
            try {
                matrices.scale(16.0f, -16.0f, 16.0f);
lbl29:
                // WatermarkWidget sources

                var12_11 = new ItemRenderState();
                Mc.H((short)var8_7, (short)var9_8, var10_9).getItemModelManager().clearAndUpdate(var12_11, stack, ItemDisplayContext.GUI, (World)Mc.i((char)var5_4, var6_5, (short)var7_6), null, 0);
                var12_11.render(matrices, (OrderedRenderCommandQueue)Mc.H((short)((short)var8_7), (short)((short)var9_8), (int)var10_9).gameRenderer.getEntityRenderCommandQueue(), (int)RenderUtil.b("u", (int)9727, (long)(3890962990696829188L ^ a)), OverlayTexture.DEFAULT_UV, 0);
            }
            catch (Throwable var12_12) {
                // empty catch block
            }
            matrices.pop();
        }
    }

    public final void c(@NotNull Identifier i10, @NotNull BufferedImage bi2, long a10) {
        block3: {
            int n10;
            int n11;
            int n12;
            block2: {
                long l10 = a10 = a ^ a10;
                long l11 = l10 ^ 0x7804EC9DC2ABL;
                int n13 = (int)(l11 >>> 48);
                int n14 = (int)(l11 << 16 >>> 48);
                int n15 = (int)(l11 << 32 >>> 32);
                long l12 = l10 ^ 0x112E1956B0B3L;
                long l13 = l10 ^ 0x1C942F2133DBL;
                n12 = (int)(l13 >>> 48);
                n11 = (int)(l13 << 16 >>> 48);
                n10 = (int)(l13 << 32 >>> 32);
                try {
                    Intrinsics.checkNotNullParameter(i10, "i");
                    Intrinsics.checkNotNullParameter(bi2, (String)((Object)RenderUtil.a("v", (int)19127, (long)(0x38F0A55D61915B9L ^ a10))));
                    if (!RenderSystem.isOnRenderThread()) break block2;
                    Mc.H((short)n13, (short)n14, n15).getTextureManager().registerTexture(i10, (AbstractTexture)this.s(l12, bi2));
                    break block3;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)-5686224813796075252L, (long)a10);
                }
            }
            this.q((short)n12, () -> RenderUtil.M(i10, bi2), (char)n11, n10);
        }
    }

    public final boolean q(short a10, @NotNull Function0 function, char a11, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(function, (String)((Object)RenderUtil.a("v", (int)5042, (long)(0x58162E7136DB0321L ^ l10))));
        return x.add(function);
    }

    /*
     * Exception decompiling
     */
    @NotNull
    public final NativeImageBackedTexture s(long a, @NotNull BufferedImage ShaderPass06) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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

    @Nullable
    public final Vector4d x(int a10, char a11, @NotNull Entity ent, float offset, char a12) {
        long l10;
        long l11 = l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l12 = l11 ^ 0x26A7E5EC0763L;
        long l13 = l11 ^ 0x17341DAF4A78L;
        Intrinsics.checkNotNullParameter(ent, (String)((Object)RenderUtil.a("v", (int)16517, (long)(0x41A45708BBDA082EL ^ l10))));
        return this.F(this.u(ent.lastX, ent.getX(), this.h(l13)), this.u(ent.lastY, ent.getY(), this.h(l13)) + (double)ent.getEyeHeight(ent.getPose()) + (double)offset, l12, this.u(ent.lastZ, ent.getZ(), this.h(l13)));
    }

    public static Vector4d e(RenderUtil gk2, Entity entity, long l10, float f10, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x760A10B3D25DL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        if ((n10 & WatermarkWidget) != 0) {
            f10 = 0.4f;
        }
        return gk2.x(n11, (char)n12, entity, f10, (char)n13);
    }

    @Nullable
    public final Vector4d j(int a10, short a11, short a12, @NotNull Vec3d pos) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x2D132F0FE26EL;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)RenderUtil.a("v", (int)1450, (long)(0x2BE523CA7DAE2800L ^ l10))));
        return this.F(pos.x, pos.y, l11, pos.z);
    }

    @Nullable
    public final Vector4d F(double x10, double y10, long a10, double z10) {
        Vector4d vector4d;
        block6: {
            double d10;
            Vec3d vec3d;
            block5: {
                long l10 = (a10 = a ^ a10) ^ 0x259FD6A9E4A5L;
                vector4d = null;
                vec3d = this.P(new Vec3d(x10, y10, z10), l10);
                CallSite callSite = ReflectionInterop.a("A", (long)6637458359750475652L, (long)a10);
                try {
                    try {
                        double d11 = vec3d.z - 0.0;
                        d10 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                        if (callSite != null) break block5;
                        if (d10 <= 0) break block6;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)6738030281464853912L, (long)a10);
                    }
                    double d12 = vec3d.z - 1.0;
                    d10 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)6738030281464853912L, (long)a10);
                }
            }
            if (d10 < 0) {
                vector4d = new Vector4d(vec3d.x, vec3d.y, Math.max(vec3d.x, vec3d.z), 0.0);
            }
        }
        return vector4d;
    }

    @NotNull
    public final Color e(long a10, @NotNull Color $this$withAlpha, float alpha) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter($this$withAlpha, (String)((Object)RenderUtil.a("v", (int)18219, (long)(0x636852D25E94C7BAL ^ a10))));
        return new Color($this$withAlpha.getRed(), $this$withAlpha.getGreen(), $this$withAlpha.getBlue(), (int)(255.0f * Math.clamp(alpha, 0.0f, 1.0f)));
    }

    @NotNull
    public final Color c(long a10, @NotNull Color $this$mix, @NotNull Color end, float value) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter($this$mix, (String)((Object)RenderUtil.a("v", (int)18219, (long)(0x63687DBB34503963L ^ a10))));
        Intrinsics.checkNotNullParameter(end, (String)((Object)RenderUtil.a("v", (int)25746, (long)(0x3491319FBAF31AC0L ^ a10))));
        float f10 = Math.clamp(value, 0.0f, 1.0f);
        return new Color(this.c($this$mix.getRed(), end.getRed(), f10), this.c($this$mix.getGreen(), end.getGreen(), f10), this.c($this$mix.getBlue(), end.getBlue(), f10), this.c($this$mix.getAlpha(), end.getAlpha(), f10));
    }

    public final float H(@NotNull Color $this$glRed, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter($this$glRed, (String)((Object)RenderUtil.a("v", (int)18823, (long)(0x23DB83DD5D80AA8AL ^ a10))));
        return (float)$this$glRed.getRed() / 255.0f;
    }

    public final float L(long a10, @NotNull Color $this$glGreen) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter($this$glGreen, (String)((Object)RenderUtil.a("v", (int)18219, (long)(0x63687F91DEEE3E84L ^ a10))));
        return (float)$this$glGreen.getGreen() / 255.0f;
    }

    public final float M(long a10, @NotNull Color $this$glBlue) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter($this$glBlue, (String)((Object)RenderUtil.a("v", (int)18219, (long)(0x63680CAC85FB2E96L ^ a10))));
        return (float)$this$glBlue.getBlue() / 255.0f;
    }

    public final float D(long a10, @NotNull Color $this$glAlpha) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter($this$glAlpha, (String)((Object)RenderUtil.a("v", (int)18219, (long)(0x63687F9E8EA35216L ^ a10))));
        return (float)$this$glAlpha.getAlpha() / 255.0f;
    }

    public final float h(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x7BE8D4FB6324L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return Mc.H((short)n10, (short)n11, n12).getRenderTickCounter().getTickProgress(true);
    }

    public final float j(long a10, float oldValue, float newValue) {
        long l10 = (a10 = a ^ a10) ^ 0x6A76DE1C2D36L;
        return this.i(oldValue, newValue, this.h(l10));
    }

    public final double w(double oldValue, long a10, double newValue) {
        long l10 = (a10 = a ^ a10) ^ 0x36B59A9C0C0EL;
        return this.u(oldValue, newValue, this.h(l10));
    }

    @NotNull
    public final Vec3d[] a(long a10, @NotNull Entity ent) {
        long l10 = (a10 = a ^ a10) ^ 0x120C3D5B4EFEL;
        Intrinsics.checkNotNullParameter(ent, (String)((Object)RenderUtil.a("v", (int)27423, (long)(0x4B0D27ECCAE087EAL ^ a10))));
        Box box = ProjectionUtil.A.N(ent, l10);
        Vec3d[] vec3dArray = new Vec3d[RenderUtil.b("u", (int)4455, (long)(0x2DDD9800182B9749L ^ a10))];
        vec3dArray[0] = new Vec3d(box.minX, box.minY, box.minZ);
        vec3dArray[1] = new Vec3d(box.minX, box.maxY, box.minZ);
        vec3dArray[WatermarkWidget] = new Vec3d(box.maxX, box.minY, box.minZ);
        vec3dArray[3] = new Vec3d(box.maxX, box.maxY, box.minZ);
        vec3dArray[4] = new Vec3d(box.minX, box.minY, box.maxZ);
        vec3dArray[5] = new Vec3d(box.minX, box.maxY, box.maxZ);
        vec3dArray[RenderUtil.b("u", (int)19197, (long)(0x16DEA3E3D5C0CCD2L ^ a10))] = new Vec3d(box.maxX, box.minY, box.maxZ);
        vec3dArray[RenderUtil.b("u", (int)16532, (long)(0x3FDB95CA5CF7C6A3L ^ a10))] = new Vec3d(box.maxX, box.maxY, box.maxZ);
        return vec3dArray;
    }

    public final void y(@NotNull PolygonRenderPass polygon, float posX, float posY, float endPosX, float endPosY, long a10, @NotNull Color color) {
        long l10 = (a10 = a ^ a10) ^ 0x7E059636517EL;
        Intrinsics.checkNotNullParameter(polygon, (String)((Object)RenderUtil.a("v", (int)6302, (long)(0x793DF8DE6B513516L ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)RenderUtil.a("v", (int)6696, (long)(0x417B4A55B51D378AL ^ a10))));
        Color color2 = Color.BLACK;
        Intrinsics.checkNotNull(color2);
        this.l(l10, polygon, posX - 1.0f, posY, posX + 0.5f, endPosY + 0.5f, color2);
        this.l(l10, polygon, posX - 1.0f, posY - 0.5f, endPosX + 0.5f, posY + 1.0f, color2);
        this.l(l10, polygon, endPosX - 1.0f, posY, endPosX + 0.5f, endPosY + 0.5f, color2);
        this.l(l10, polygon, posX - 1.0f, endPosY - 1.0f, endPosX + 0.5f, endPosY + 0.5f, color2);
        this.l(l10, polygon, posX - 0.5f, posY, posX, endPosY, color);
        this.l(l10, polygon, posX, endPosY - 0.5f, endPosX, endPosY, color);
        this.l(l10, polygon, posX - 0.5f, posY, endPosX, posY + 0.5f, color);
        this.l(l10, polygon, endPosX - 0.5f, posY, endPosX, endPosY, color);
    }

    @NotNull
    public final Color y(int speed, int index, float saturation, float brightness, long a10) {
        a10 = a ^ a10;
        int n10 = (int)((Mc.Z() / (long)speed + (long)index) % (long)RenderUtil.b("u", (int)13400, (long)(0x5F8405544E837C1CL ^ a10)));
        float f10 = (float)n10 / 360.0f;
        Color color = new Color(Color.HSBtoRGB(f10, saturation, brightness));
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), (int)RenderUtil.b("u", (int)1406, (long)(0x451ED2B46924CD2DL ^ a10)));
    }

    @NotNull
    public final Color Y(int speed, long a10, int index) {
        float f10;
        block6: {
            double d10;
            block4: {
                int n10;
                block5: {
                    a10 = a ^ a10;
                    n10 = 0;
                    n10 = (int)((Mc.Z() / (long)speed + (long)index) % (long)RenderUtil.b("u", (int)26933, (long)(0x11D6FE9BA618D6D3L ^ a10)));
                    CallSite callSite = RenderUtil.b("u", (int)26933, (long)(0x11D6FE9BA618D6D3L ^ a10));
                    CallSite callSite2 = ReflectionInterop.a("A", (long)4217025044939462941L, (long)a10);
                    CallSite callSite3 = callSite;
                    boolean bl2 = false;
                    n10 %= callSite3;
                    try {
                        try {
                            double d11 = (double)((float)((double)callSite / 360.0)) - 0.5;
                            d10 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                            if (callSite2 != null) break block4;
                            if (d10 >= 0) break block5;
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)4259092493965775617L, (long)a10);
                        }
                        f10 = -((float)((double)n10 / 360.0));
                        break block6;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        throw ReflectionInterop.a("A", (Object)illegalArgumentException, (long)4259092493965775617L, (long)a10);
                    }
                }
                d10 = n10;
            }
            f10 = (float)((double)d10 / 360.0);
        }
        Color color = Color.getHSBColor(f10, 0.5f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(color, (String)((Object)RenderUtil.a("v", (int)28078, (long)(0x66774DE827383887L ^ a10))));
        return color;
    }

    private final boolean w(long l10) {
        l10 = a ^ l10;
        String string = RenderSystem.getDevice().getVendor();
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)RenderUtil.a("v", (int)28132, (long)(0x649A433134EE18B9L ^ l10))));
        return StringsKt.contains$default((CharSequence)string, (CharSequence)((Object)RenderUtil.a("v", (int)30210, (long)(0x3C8C297DAE180362L ^ l10))), false, WatermarkWidget, null);
    }

    private static final Unit M(Identifier identifier, BufferedImage bufferedImage) {
        long l10;
        long l11 = l10 = a ^ 0x4C6F435B2BA4L;
        long l12 = l11 ^ 0x933C381A51AL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        long l13 = l11 ^ 0x6019364AD702L;
        Mc.H((short)n10, (short)n11, n12).getTextureManager().registerTexture(identifier, (AbstractTexture)E.s(l13, bufferedImage));
        return Unit.INSTANCE;
    }

    private static final String y(BufferedImage bufferedImage) {
        long l10 = a ^ 0xC42943E39L;
        long cfr_ignored_0 = 0x6A508F7ED63D8056L ^ l10;
        return "ctl_nibt_" + bufferedImage.hashCode();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        RenderUtil.a = KeyCombiner.a(4893023795200179134L, 8197502459434758080L, MethodHandles.lookup().lookupClass()).a(126201755858227L);
                        var20 = RenderUtil.a ^ 86887104658184L;
                        RenderUtil.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)-4120465509378871761L, (long)var20);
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
                        var18_3 = new String[51];
                        var16_4 = 0;
                        var15_5 = "H\u00b9\u001e\u00bc\u00a5\u00d7\u0004\u0004\u0013\u00da\u0018HQ|\u00b2\u0013\u0010\u00e0\u00de\u0011\bw\u009ep\u00ca\u0099\u00de\u00b5\u00dc\u00076~\u000b\u0010a\u00b7\u00d4MX\u00a4k\u0090\u008dZ%\u00e1\u00aa\u0019G\u00a4(\u00b6\n:\u00ef\u00f5\u00ce\u0090\u00d8\u0092\u00ae\u00b6\u001f'\u00ef\u00ce\u00b3\u0085\u00a6\u00e2\u0083q\u00e7-?a,\u0089!\\\u0000c\u00a9l\u0002\u00e9uJa\u0007\u00a48=}\u00ab\u00d9\u00cc^\u00c6\u00b1\b\u00c6\u00b2\u00dd\u001b\u00fb\u0087\u001cT\u009dJ\u00f0]]0c\u0001\u0080\u00e1\u00f3k\u00ac\u008e\u00aeZ\u001eu\u00e0b\u000e\u00d9\u00a2\u00f0d\u0014\u00d9\u00eb\u00a9h\u00bcoJP\u00c3\u008a\u008eW\u0014 wm\u000b\u00f6\u00f1\u00b5\u00cer\u00f8\u0080\u009aC\u0087\u00eb\u00ca\u009e\u00b7G\u00f0\u00cb\u00c2\u008acN\u00ad\u00aa\u00d7\u0088%\\\u00ee&\u0010\u00d3#\u0085\u0014\u001a\u00dc\u00b3\u008d\u007f\u00d7\u00ab \u0085\u0090\u00be\u0085\u0010\u0010X\u009b;\u00e7 {\u00b9QZ\u00a0(F\u0013\u0019\u00e5 \u00fcG\u00d4*x\u008f\u00c4l\u00fa\u00e3X\u00a1u\u008d{\u0082=\u009d\u0006\u00c6Ws\u0002!\u00dd\u00ab\u00d7\u00b3\u00c6\u00f4\u00b3T\u0010\u00d8\u00a6/\u0080\u00c3\u007ft\u00af\u00f3\u00bd\u0017i>\u0014\u00eb\u00cc lar\u00e8s8\u00a8\u00d8\u00b5&\u00d4\u00db\u00b7\u00c4GT\u00bcs\u00b8\u00c6\u00f5W\u00d5\u00c5T\u00a6\u00fe\u00ea\u00071 `\u0010y}\u000b\u00d7\u00e3\u00eb\u00f4\u0099\u00b3\u00e9\u00d4n\u008f\u00d9.\u0018\u0010\u008b\u0000X\u00a7>Qd\u00f2\u000f_\u00b2\u00f9\u0083\u0018G'\u0010\u0083S\u00adX'Re\u00ef\u0086\u0081,(F2\u001f\u00d5 #\u00e4\u00c7?p\u00c3 4\u00c1\u00d9fj\u0096%3\u00e2\u00a1\u00b8\u00cb\u00bfyhtW\u00be\u00f9\u00c4t\u00ac8yT\u0010z\u0082\u0003_\u00d5\u00a8\u00be\u00a6\u0013n\r\u0010\u00e8\u00a1i\t(\u008f4\u00e8\u00ac\u00a9\u00d9\u007f^\u00b6\u00f8\u00f83\u00cc\u00bfV\u00b8\u00ee\u0096\u008c60\u00a8\u0002\u00a4]\u0018\u00acgD+ \u00f5\u00da\u00f6YQW\u001a9\u00dd\u0010\u000b\u00db\u00a4&\u0018\u009c\u00e9\u00d8ndH\u00c7?\t\u00ea\u00b8\u0010\u008f\u00f3\u00ad\u008cAP\r\u00b5V\u00e0Dm\u00b2\u007f\u00e5$(@\u00d0\u00c4\u00e7?\u0016\u00ea\u0081\u00d0\u00caC\u001b\u00a6\u00e8\u00f2\u00cbB\u00ebCc\u00a3Fl\u0007)`\u0019\u009c\u00d3\\\u001f\u009aY^\u0083\u00c1\u00f8\f\u00f3&\u0018/\u00f5_-\u00b4\u00ca\u0019\u0015\u00b8\u00ed\u00cdfw(vu\u00b1\u00f4\u00ca\u00bd\u008f\u009b_\b0\u0085\u00cf\u00f1\u001b\u00a8BJ\u0085L2\u0091\u00e5$;\u0081\u00d3,a\u0096#\u009f\u00b4S\u00c5\u00c9\u001bQ\u00cd\u00e2|\u0017\u00e70\u00d0\u00cb-\u00d1\u0093\u00845w{\u00deY\u00ff(M\u000f\u0010\u009f\u00b5\u00a17\u00f7w]4\u00e4\u00e7\u00c9%\u00819\u00cf\"\u0010\u001a{\u00f1O1\u00d2\u008d\u00af%\u00c4\u008a\u001b\u0087\u00fb\u00f7\u00ab\u0018\u00931/F{<30\u00da\u00d9\u001c;\u00f2\u00e8X\b\u00a6\u0097*\u007f\u00ea\u00d0\u00ef\u00f6 E\u0091bK\u0090\u008e\u00b8pk\u00aex\u0081\u0002<\u009b\u008b\u00ad\u0087`bH\u0083@L&\u00eb\u0084\u0010\u0019\u009b\u00c2.\u0010W\u009awv\u00a8\u00c1\u0000\u00ee\u00a1\u0097\u00b8b\u0089\u00e3\u00cf\u000e\u0010\u00d6\u00fd\u00d8i\u0095V\u00d2g\u00a2\u008e\u00ae\u000f\u0090\u00f8m\u008b\u0010V\u0018\u008bi4\u00be\u00a4\u00bb\u00c0\u00b4\u0004\u00e9U\u00bd\u0014\u0016\u0010\u00d7\u00eeY\u0098\u00d8\u0094F\u00ea\u00e6\u00a2*\u00b3laZ\u0012\u0010\u00e3}$V]\u00f0\u00fd\u00ebU\u0097\tqf\u00feQS\u0010{\u00be\u00b7\u00e7\u00c52\u00e1o2\u0098\u00ab\u000f\u00f8\u0000\u0017\u00da\u0010\u00b6\u00b9\u00b5\u00d9Xh5d\u00f7\u0096\u00d9\u00ff@\u0094\u0086\u00ed0\u0090-\u0082w\u00ea\u00cd\u00cf\u00ad?wo\u001e$\u00f1k\u00ed\u00c7y\u00e7\u00f3\u008fJT\u0086\u0015JM\u001d\u00a6\u00ea\u00f38\\\u00ac\u00d8\u00fbn\u009a\u00e3o\u009c?\u008a\u00b4,u \u00f3\u0010,_\u00c3\u00fdW\u00ba\u001bj\u0014\u00f3\u00f8f\u0094\u00acR:0'#7:\u009d5\u0006\u00e4\u00d69\u008au\u00a8\u00ea\u0094\u0016p\u0084\u0006e\u0080\u00fc\u00d2HX\t\fjfm{n\u0084\u00f9\u00c0$\OBFSTR\u0095\u00c4\u00f2i\u00fd\u00a13\u008c2,\u0010\u00c0\u00fe\u00d4^-!\u0094l5\u00f1\u0098q\u00dc\u00e2$\u00b6\u0010\u00b1T\u00d2\u0007\u0007\u0002\u0014\u009d\u00f4okN_\u00d2U\u008b\u0010\u0089C\u00c5\u0094\u0085d)B\u00fd*\u00a0R\u0093\u00c3*\u00e0 \u001d\u00daL\u00cd\u00d2\u00c6\u0085_\u00d2\u00ffu\u00f8j\u00eb\u00d9\u00c5\u00a7\u00fd\u0085\u00a7\u001ar\u00e3\rO\u00ef\u00e0\u00d6\u008d\u00bdg\u00ff\u0010?\u0082\u0099\u0092\u0088't\u0000\u001ebKE\u0089\u0012\u00ad\u00ca\u0010}fo\u00b2D\u009e\u0098;\u00cbaz\u00df\u00d5\u00d0\b\u009a\u0010\u007f!\u00ca\u009c}W\u0086\u00db\u00fe\u00c3'\u00d4\u0012\u00831\u00bd\u0010}\u0088Io\u0084\u00d5)\u00f8{\u008b\u0005\u00b3\u00a8\u0093\u00db}\u0010+K\u00cd\u00d9\u00161#X\u00d2\u0010\u0095n\u00dd>0\t\u0018~W/-\u00afw:GlA\u00fd\u0015\u00d3\u00a3\u0094-\u00c5\u0091\u00ad\u0084\u00cb\u00a6\u00a2\u00ff\u0010T\u00c8sl\u008e\u00c04\u00f1\n\u00de3a\u001as\u00dap\u0010]\u001c\u0099\u00f9jm\u00c7Y\u00c7\n\u00df\u00f5!\u00a0\u00cc\u00fa\u0010xM\u00c6N\u00a3\u00de?|~9&\u0097\u00f2\u00f9>\u00c0";
                        var17_6 = "H\u00b9\u001e\u00bc\u00a5\u00d7\u0004\u0004\u0013\u00da\u0018HQ|\u00b2\u0013\u0010\u00e0\u00de\u0011\bw\u009ep\u00ca\u0099\u00de\u00b5\u00dc\u00076~\u000b\u0010a\u00b7\u00d4MX\u00a4k\u0090\u008dZ%\u00e1\u00aa\u0019G\u00a4(\u00b6\n:\u00ef\u00f5\u00ce\u0090\u00d8\u0092\u00ae\u00b6\u001f'\u00ef\u00ce\u00b3\u0085\u00a6\u00e2\u0083q\u00e7-?a,\u0089!\\\u0000c\u00a9l\u0002\u00e9uJa\u0007\u00a48=}\u00ab\u00d9\u00cc^\u00c6\u00b1\b\u00c6\u00b2\u00dd\u001b\u00fb\u0087\u001cT\u009dJ\u00f0]]0c\u0001\u0080\u00e1\u00f3k\u00ac\u008e\u00aeZ\u001eu\u00e0b\u000e\u00d9\u00a2\u00f0d\u0014\u00d9\u00eb\u00a9h\u00bcoJP\u00c3\u008a\u008eW\u0014 wm\u000b\u00f6\u00f1\u00b5\u00cer\u00f8\u0080\u009aC\u0087\u00eb\u00ca\u009e\u00b7G\u00f0\u00cb\u00c2\u008acN\u00ad\u00aa\u00d7\u0088%\\\u00ee&\u0010\u00d3#\u0085\u0014\u001a\u00dc\u00b3\u008d\u007f\u00d7\u00ab \u0085\u0090\u00be\u0085\u0010\u0010X\u009b;\u00e7 {\u00b9QZ\u00a0(F\u0013\u0019\u00e5 \u00fcG\u00d4*x\u008f\u00c4l\u00fa\u00e3X\u00a1u\u008d{\u0082=\u009d\u0006\u00c6Ws\u0002!\u00dd\u00ab\u00d7\u00b3\u00c6\u00f4\u00b3T\u0010\u00d8\u00a6/\u0080\u00c3\u007ft\u00af\u00f3\u00bd\u0017i>\u0014\u00eb\u00cc lar\u00e8s8\u00a8\u00d8\u00b5&\u00d4\u00db\u00b7\u00c4GT\u00bcs\u00b8\u00c6\u00f5W\u00d5\u00c5T\u00a6\u00fe\u00ea\u00071 `\u0010y}\u000b\u00d7\u00e3\u00eb\u00f4\u0099\u00b3\u00e9\u00d4n\u008f\u00d9.\u0018\u0010\u008b\u0000X\u00a7>Qd\u00f2\u000f_\u00b2\u00f9\u0083\u0018G'\u0010\u0083S\u00adX'Re\u00ef\u0086\u0081,(F2\u001f\u00d5 #\u00e4\u00c7?p\u00c3 4\u00c1\u00d9fj\u0096%3\u00e2\u00a1\u00b8\u00cb\u00bfyhtW\u00be\u00f9\u00c4t\u00ac8yT\u0010z\u0082\u0003_\u00d5\u00a8\u00be\u00a6\u0013n\r\u0010\u00e8\u00a1i\t(\u008f4\u00e8\u00ac\u00a9\u00d9\u007f^\u00b6\u00f8\u00f83\u00cc\u00bfV\u00b8\u00ee\u0096\u008c60\u00a8\u0002\u00a4]\u0018\u00acgD+ \u00f5\u00da\u00f6YQW\u001a9\u00dd\u0010\u000b\u00db\u00a4&\u0018\u009c\u00e9\u00d8ndH\u00c7?\t\u00ea\u00b8\u0010\u008f\u00f3\u00ad\u008cAP\r\u00b5V\u00e0Dm\u00b2\u007f\u00e5$(@\u00d0\u00c4\u00e7?\u0016\u00ea\u0081\u00d0\u00caC\u001b\u00a6\u00e8\u00f2\u00cbB\u00ebCc\u00a3Fl\u0007)`\u0019\u009c\u00d3\\\u001f\u009aY^\u0083\u00c1\u00f8\f\u00f3&\u0018/\u00f5_-\u00b4\u00ca\u0019\u0015\u00b8\u00ed\u00cdfw(vu\u00b1\u00f4\u00ca\u00bd\u008f\u009b_\b0\u0085\u00cf\u00f1\u001b\u00a8BJ\u0085L2\u0091\u00e5$;\u0081\u00d3,a\u0096#\u009f\u00b4S\u00c5\u00c9\u001bQ\u00cd\u00e2|\u0017\u00e70\u00d0\u00cb-\u00d1\u0093\u00845w{\u00deY\u00ff(M\u000f\u0010\u009f\u00b5\u00a17\u00f7w]4\u00e4\u00e7\u00c9%\u00819\u00cf\"\u0010\u001a{\u00f1O1\u00d2\u008d\u00af%\u00c4\u008a\u001b\u0087\u00fb\u00f7\u00ab\u0018\u00931/F{<30\u00da\u00d9\u001c;\u00f2\u00e8X\b\u00a6\u0097*\u007f\u00ea\u00d0\u00ef\u00f6 E\u0091bK\u0090\u008e\u00b8pk\u00aex\u0081\u0002<\u009b\u008b\u00ad\u0087`bH\u0083@L&\u00eb\u0084\u0010\u0019\u009b\u00c2.\u0010W\u009awv\u00a8\u00c1\u0000\u00ee\u00a1\u0097\u00b8b\u0089\u00e3\u00cf\u000e\u0010\u00d6\u00fd\u00d8i\u0095V\u00d2g\u00a2\u008e\u00ae\u000f\u0090\u00f8m\u008b\u0010V\u0018\u008bi4\u00be\u00a4\u00bb\u00c0\u00b4\u0004\u00e9U\u00bd\u0014\u0016\u0010\u00d7\u00eeY\u0098\u00d8\u0094F\u00ea\u00e6\u00a2*\u00b3laZ\u0012\u0010\u00e3}$V]\u00f0\u00fd\u00ebU\u0097\tqf\u00feQS\u0010{\u00be\u00b7\u00e7\u00c52\u00e1o2\u0098\u00ab\u000f\u00f8\u0000\u0017\u00da\u0010\u00b6\u00b9\u00b5\u00d9Xh5d\u00f7\u0096\u00d9\u00ff@\u0094\u0086\u00ed0\u0090-\u0082w\u00ea\u00cd\u00cf\u00ad?wo\u001e$\u00f1k\u00ed\u00c7y\u00e7\u00f3\u008fJT\u0086\u0015JM\u001d\u00a6\u00ea\u00f38\\\u00ac\u00d8\u00fbn\u009a\u00e3o\u009c?\u008a\u00b4,u \u00f3\u0010,_\u00c3\u00fdW\u00ba\u001bj\u0014\u00f3\u00f8f\u0094\u00acR:0'#7:\u009d5\u0006\u00e4\u00d69\u008au\u00a8\u00ea\u0094\u0016p\u0084\u0006e\u0080\u00fc\u00d2HX\t\fjfm{n\u0084\u00f9\u00c0$\OBFSTR\u0095\u00c4\u00f2i\u00fd\u00a13\u008c2,\u0010\u00c0\u00fe\u00d4^-!\u0094l5\u00f1\u0098q\u00dc\u00e2$\u00b6\u0010\u00b1T\u00d2\u0007\u0007\u0002\u0014\u009d\u00f4okN_\u00d2U\u008b\u0010\u0089C\u00c5\u0094\u0085d)B\u00fd*\u00a0R\u0093\u00c3*\u00e0 \u001d\u00daL\u00cd\u00d2\u00c6\u0085_\u00d2\u00ffu\u00f8j\u00eb\u00d9\u00c5\u00a7\u00fd\u0085\u00a7\u001ar\u00e3\rO\u00ef\u00e0\u00d6\u008d\u00bdg\u00ff\u0010?\u0082\u0099\u0092\u0088't\u0000\u001ebKE\u0089\u0012\u00ad\u00ca\u0010}fo\u00b2D\u009e\u0098;\u00cbaz\u00df\u00d5\u00d0\b\u009a\u0010\u007f!\u00ca\u009c}W\u0086\u00db\u00fe\u00c3'\u00d4\u0012\u00831\u00bd\u0010}\u0088Io\u0084\u00d5)\u00f8{\u008b\u0005\u00b3\u00a8\u0093\u00db}\u0010+K\u00cd\u00d9\u00161#X\u00d2\u0010\u0095n\u00dd>0\t\u0018~W/-\u00afw:GlA\u00fd\u0015\u00d3\u00a3\u0094-\u00c5\u0091\u00ad\u0084\u00cb\u00a6\u00a2\u00ff\u0010T\u00c8sl\u008e\u00c04\u00f1\n\u00de3a\u001as\u00dap\u0010]\u001c\u0099\u00f9jm\u00c7Y\u00c7\n\u00df\u00f5!\u00a0\u00cc\u00fa\u0010xM\u00c6N\u00a3\u00de?|~9&\u0097\u00f2\u00f9>\u00c0".length();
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
                            var18_3[var16_4++] = RenderUtil.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "{G\u00b2\u0014|\u00b9\u00ff\u009b\u00b5\u0012\OBFSTR\u00e8\u00dc\u0095W\u0018D:\u00c5]\u00f6B)(j|~\u008eD\u00ee\u00b3?\u0004\u000b?\u00d7\u0092\u00b4D\u0085";
                            var17_6 = "{G\u00b2\u0014|\u00b9\u00ff\u009b\u00b5\u0012\OBFSTR\u00e8\u00dc\u0095W\u0018D:\u00c5]\u00f6B)(j|~\u008eD\u00ee\u00b3?\u0004\u000b?\u00d7\u0092\u00b4D\u0085".length();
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
                            var18_3[var16_4++] = RenderUtil.a(var19_9).intern();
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
                RenderUtil.b = var18_3;
                RenderUtil.c = new String[51];
                RenderUtil.j = new HashMap<K, V>(13);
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
                var6_12 = new long[34];
                var3_13 = 0;
                var4_14 = "\u00b2\u0016\u00b5\u00bb\u00cc\u00f4\u0011\u0006\u00d2,)&{\u0081\u008cl\u00ae,\u0002z\u0002\u001d{`\u009c\u00c0\u00fe\u00cd]O\u00de\u0096\u00f4\u00e6\u008d\u00af\u00bb\u0013\u00a9\u009dS\u00e3-J\u00a1H7\u0084\u00d3\u00992\u00c2\u0081\u001c\u00c8=\u0015\u00b50\u0006S\u00a1\u001d\u0091\u00dd\u00b9\u00cbjT\u00e3\f[\u001d\u001avg\u00e2O\u0014 \u00d4\u0014\u00e4\f\u000e\u00c7\u0001\u0099\u00cd\u00b45\u00f2\u009f\u0011y\u008d\u00ae\u00f7\u00f65L\u00e2c\u00f4\u00b4&g\u0088<Tu3\u00f5.@\u0090\u000b\u00d5m\u009a\u00fb\u0004e\u00eaX\u000fIX9\u0097J\u00c8Kj\u0011ea\r\u00ee\u00f2*]+\u00eb\u00f1\u001b=O \u00ea\u00ce\u00f7\u00acb\u00ea\u0005\u0095g\u00e4\u008c\u0006\u00c6u\u00f3\u00ad\u00ff\u00a2\u009b\u0093\u008fU\u00ea\r\u00fa\u0090\u007f\u00e8Fi\u00bai\u0010\u0090\u00f90@e!SC\u0090\u00f0\u0080\u0099\u0099\u00ae\u00d9\u00eaZ6s\u00eba\u00de\t\u00d3z\u00adW\u008b\u00aae3\u0091\u00dd2}\u00151v\u00df\u00f9\u009d!\u00a4\u00a0\u00acH\u0015o\u0097\u00aa\u0094?\u00ee=\u00b3A\u0018\u00e8m\u009b\u00f7[\u008f\u009b\u00e2\u00f6inMQ\u001e\u00acS\u00af";
                var5_15 = "\u00b2\u0016\u00b5\u00bb\u00cc\u00f4\u0011\u0006\u00d2,)&{\u0081\u008cl\u00ae,\u0002z\u0002\u001d{`\u009c\u00c0\u00fe\u00cd]O\u00de\u0096\u00f4\u00e6\u008d\u00af\u00bb\u0013\u00a9\u009dS\u00e3-J\u00a1H7\u0084\u00d3\u00992\u00c2\u0081\u001c\u00c8=\u0015\u00b50\u0006S\u00a1\u001d\u0091\u00dd\u00b9\u00cbjT\u00e3\f[\u001d\u001avg\u00e2O\u0014 \u00d4\u0014\u00e4\f\u000e\u00c7\u0001\u0099\u00cd\u00b45\u00f2\u009f\u0011y\u008d\u00ae\u00f7\u00f65L\u00e2c\u00f4\u00b4&g\u0088<Tu3\u00f5.@\u0090\u000b\u00d5m\u009a\u00fb\u0004e\u00eaX\u000fIX9\u0097J\u00c8Kj\u0011ea\r\u00ee\u00f2*]+\u00eb\u00f1\u001b=O \u00ea\u00ce\u00f7\u00acb\u00ea\u0005\u0095g\u00e4\u008c\u0006\u00c6u\u00f3\u00ad\u00ff\u00a2\u009b\u0093\u008fU\u00ea\r\u00fa\u0090\u007f\u00e8Fi\u00bai\u0010\u0090\u00f90@e!SC\u0090\u00f0\u0080\u0099\u0099\u00ae\u00d9\u00eaZ6s\u00eba\u00de\t\u00d3z\u00adW\u008b\u00aae3\u0091\u00dd2}\u00151v\u00df\u00f9\u009d!\u00a4\u00a0\u00acH\u0015o\u0097\u00aa\u0094?\u00ee=\u00b3A\u0018\u00e8m\u009b\u00f7[\u008f\u009b\u00e2\u00f6inMQ\u001e\u00acS\u00af".length();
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
                    var4_14 = "`\t\u00e8\u008b\u00f5\u00f3\u00aa\u00f8Gu\u00eb)\u00bb\u009f\u009d\u001a";
                    var5_15 = "`\t\u00e8\u008b\u00f5\u00f3\u00aa\u00f8Gu\u00eb)\u00bb\u009f\u009d\u001a".length();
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
        RenderUtil.f = var6_12;
        RenderUtil.g = new Integer[34];
        RenderUtil.E = new RenderUtil();
        RenderUtil.x = new CopyOnWriteArrayList<E>();
        RenderUtil.i = new Matrix4f();
        RenderUtil.q = new Matrix4f();
        RenderUtil.e = new int[4];
        RenderUtil.Y = -1;
        RenderUtil.h = 1.0f;
    }

    public static void I(String string) {
        w = string;
    }

    public static String T() {
        return w;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6F53;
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
                throw new RuntimeException("su/catlean/RenderUtil", exception);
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
            RenderUtil.c[n11] = RenderUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = RenderUtil.a(n10, l10);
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
            throw new RuntimeException("su/catlean/RenderUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x599;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/RenderUtil", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RenderUtil.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = RenderUtil.b(n10, l10);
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
            throw new RuntimeException("su/catlean/RenderUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RenderUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RenderUtil.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

