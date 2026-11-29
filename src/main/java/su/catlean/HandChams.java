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
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.gl.DynamicUniformStorage;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.WindowFramebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.world.GameMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import su.catlean.ReflectionUtil08;
import su.catlean.ShaderPass05;
import su.catlean.api.event.GofraState;
import su.catlean.api.event.events.render.FrameBufferEvent;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.render.RenderHandEvent;
import su.catlean.EnumHolder46;
import su.catlean.ShaderPass04;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder62;
import su.catlean.PolygonRenderPass;
import su.catlean.ShaderPass01;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Aspect;
import su.catlean.ReflectionUtil95;
import su.catlean.mixins.accessors.GameRendererAccessor;
import su.catlean.UniformData;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.ShaderPass03;
import su.catlean.SettingFactory;
import su.catlean.ReflectionUtil114;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil127;
import su.catlean.Mc;
import su.catlean.ReflectionUtil147;
import su.catlean.ShaderManager;
import su.catlean.BlurService;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class HandChams
extends ModuleBase {
    @NotNull
    public static final HandChams c;
    static final KProperty[] g;
    @NotNull
    private static final LambdaFn41 Y;
    @NotNull
    private static final LambdaFn43 z;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final LambdaFn33 T;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final LambdaFn33 O;
    @NotNull
    private static final LambdaFn33 x;
    @NotNull
    private static final LambdaFn33 q;
    @NotNull
    private static final LambdaFn33 e;
    @NotNull
    private static final LambdaFn41 f;
    @NotNull
    private static final LambdaFn43 R;
    @NotNull
    private static final LambdaFn29 C;
    @NotNull
    private static final LambdaFn33 o;
    @NotNull
    private static final LambdaFn33 d;
    @NotNull
    private static final LambdaFn33 m;
    @NotNull
    private static final LambdaFn33 k;
    @NotNull
    private static final LambdaFn33 K;
    @Nullable
    private static WindowFramebuffer w;
    @Nullable
    private static WindowFramebuffer P;
    @Nullable
    private static WindowFramebuffer l;
    private static boolean b;
    private static boolean B;
    @NotNull
    private static final float[] V;
    private static int U;
    private static int M;
    private static final long i;
    private static final String[] n;
    private static final String[] r;
    private static final Map s;
    private static final long[] t;
    private static final Integer[] u;
    private static final Map y;

    private HandChams(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x3EABF456D549L;
        long cfr_ignored_0 = 0x6E35083980F0332AL ^ l10;
        super(l11, "hand-chams", CategoryRegistry.g(), null, 4, null);
    }

    private final EnumHolder62 V(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x75F85F16F7AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder62)((Object)Y.k((short)n10, this, g[0], (short)n11, n12));
    }

    private final void C(EnumHolder62 h32, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x1C8D98B3B240L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Y.P(this, n10, g[0], (short)n11, (Object)h32, (short)n12);
    }

    private final Color w(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x427952ACD6BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)z.k((short)n10, this, g[1], (short)n11, n12);
    }

    private final void V(Color color, short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ i;
        long l11 = l10 ^ 0x3E610077051AL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        z.P(this, n11, g[1], (short)n12, color, (short)n13);
    }

    private final boolean s(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x300753FCFE6CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n10, this, g[WatermarkWidget], (short)n11, n12);
    }

    private final void Z(int n10, boolean bl2, char c10, char c11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)c11 << 48 >>> 48) ^ i;
        long l11 = l10 ^ 0x46A5E88105A0L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        W.P(this, n11, g[WatermarkWidget], (short)n12, bl2, (short)n13);
    }

    private final float c(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ i;
        long l11 = l10 ^ 0x4F4A476402C2L;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 48);
        int n15 = (int)(l11 << 32 >>> 32);
        return ((Number)T.k((short)n13, this, g[3], (short)n14, n15)).floatValue();
    }

    private final void g(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x78FC9F05B2F0L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        T.P(this, n10, g[3], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final boolean t(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x603D1D7AF74BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)v.k((short)n10, this, g[4], (short)n11, n12);
    }

    private final void f(boolean bl2, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x2E53967E3A80L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        v.P(this, n10, g[4], (short)n11, bl2, (short)n12);
    }

    private final float u(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ i;
        long l11 = l10 ^ 0x53F380CE7603L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)O.k((short)n11, this, g[5], (short)n12, n13)).floatValue();
    }

    private final void A(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x48294B4F5FB1L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        O.P(this, n10, g[5], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float v(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x7771D4155369L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)x.k((short)n10, this, g[HandChams.c("d", (int)28793, (long)(0x6674223DE9D35816L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void Q(float f10, int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ i;
        long l12 = l11 ^ 0x6596AB2BBFF6L;
        int n11 = (int)(l12 >>> 32);
        int n12 = (int)(l12 << 32 >>> 48);
        int n13 = (int)(l12 << 48 >>> 48);
        x.P(this, n11, g[HandChams.c("d", (int)28793, (long)(0x66743AB205D40493L ^ l11))], (short)n12, Float.valueOf(f10), (short)n13);
    }

    private final float Y(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x435C12670684L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)q.k((short)n10, this, g[HandChams.c("d", (int)24710, (long)(0x275DC1E05ADD9D1BL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void W(short s10, int n10, float f10, char c10) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ i;
        long l11 = l10 ^ 0x33BA7CDEB4F5L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        q.P(this, n11, g[HandChams.c("d", (int)24710, (long)(0x275DBB6EA75D9F70L ^ l10))], (short)n12, Float.valueOf(f10), (short)n13);
    }

    private final float W(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x1340B849EC71L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)e.k((short)n10, this, g[HandChams.c("d", (int)21707, (long)(0x583EC649734143B6L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void c(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x74E6C2569FB2L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        e.P(this, n10, g[HandChams.c("d", (int)20817, (long)(0x162FE043C44F05E4L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final EnumHolder46 m(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x29A53051FD45L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder46)((Object)f.k((short)n10, this, g[HandChams.c("d", (int)27262, (long)(0x6037DC97F35DEC32L ^ l10))], (short)n11, n12));
    }

    private final void o(int n10, int n11, EnumHolder46 f72, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ i;
        long l11 = l10 ^ 0x5672E38D2A49L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        f.P(this, n12, g[HandChams.c("d", (int)27262, (long)(0x6037A928B3B88B24L ^ l10))], (short)n13, (Object)f72, (short)n14);
    }

    private final Color U(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0xE237411EE3FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)R.k((short)n10, this, g[HandChams.c("d", (int)19312, (long)(0x23A82496AC45E40L ^ l10))], (short)n11, n12);
    }

    private final void F(Color color, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x6A7808AE54D1L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        R.P(this, n10, g[HandChams.c("d", (int)19312, (long)(0x23AEC7A854254B4L ^ l10))], (short)n11, color, (short)n12);
    }

    private final int b(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x3CEC86E76D4FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)C.k((short)n10, this, g[HandChams.c("d", (int)14116, (long)(0x575053B135CFA17FL ^ l10))], (short)n11, n12)).intValue();
    }

    private final void A(int n10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x6648BFF29956L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        C.P(this, n11, g[HandChams.c("d", (int)14116, (long)(0x5750037D9FE3E57CL ^ l10))], (short)n12, n10, (short)n13);
    }

    private final float T(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x46D1309A7C94L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)o.k((short)n10, this, g[HandChams.c("d", (int)29584, (long)(0x7EDE9D6E7D80740FL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void U(long l10, float f10) {
        long l11 = (l10 = i ^ l10) ^ 0x3B9F94E96A48L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        o.P(this, n10, g[HandChams.c("d", (int)29584, (long)(0x7EDEEA484ACAD2C9L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float R(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x533FE721BBC8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)d.k((short)n10, this, g[HandChams.c("d", (int)18577, (long)(0x1189315C073F8845L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void B(short s10, float f10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ i;
        long l11 = l10 ^ 0x3DC4710BA37AL;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        d.P(this, n12, g[HandChams.c("d", (int)22592, (long)(0x18578B9F339A3025L ^ l10))], (short)n13, Float.valueOf(f10), (short)n14);
    }

    private final float j(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x713D0C2F67FBL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)m.k((short)n10, this, g[HandChams.c("d", (int)10290, (long)(0x25853F7C04ACB4C1L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void L(long l10, float f10) {
        long l11 = (l10 = i ^ l10) ^ 0x1481162DA41FL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        m.P(this, n10, g[HandChams.c("d", (int)10290, (long)(0x258550A88D97C73FL ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float I(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x4C81A679FEAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)k.k((short)n10, this, g[HandChams.c("d", (int)8322, (long)(0x188F5034F6AE4462L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void G(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x5D52CDF3C98FL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        k.P(this, n10, g[HandChams.c("d", (int)26162, (long)(0x33F86D2C10BA64A6L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float r(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ i;
        long l11 = l10 ^ 0x134C059C058L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)K.k((short)n12, this, g[HandChams.c("d", (int)768, (long)(0x6810E73BC6C73842L ^ l10))], (short)n13, n14)).floatValue();
    }

    private final void u(long l10, float f10) {
        long l11 = (l10 = i ^ l10) ^ 0xDE61DE69E5DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        K.P(this, n10, g[HandChams.c("d", (int)10283, (long)(0x57B0AD5BC065FD73L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    @Flow
    private final void V(FrameBufferEvent frameBufferEvent) {
        block5: {
            block4: {
                long l10 = i ^ 0x24687EC04913L;
                CallSite callSite = ReflectionInterop.a("A", (long)5378723124909316312L, (long)l10);
                try {
                    try {
                        if (callSite != null) break block4;
                        if (!B) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    frameBufferEvent.setFrameBuffer((Framebuffer)w);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            frameBufferEvent.cancel();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow(priority=-10)
    private final void H(RenderHandEvent var1Fixall) {
        block7: {
            block6: {
                var2_2 = HandChams.i ^ 13167182779076L;
                var4_3 = ReflectionInterop.a("A", (long)-7966234701513440497L, (long)var2_2);
                try {
                    EnumHolder135 = HandChams.B;
                    if (var4_3 != null) break block6;
                    if (!EnumHolder135) {
                    }
                    ** GOTO lbl17
                }
                catch (NumberFormatException Proxy) {
                    throw new NumberFormatException();
                }
                EnumHolder135 = HandChams.b;
            }
            try {
                if (!EnumHolder135) break block7;
lbl17:
                // WatermarkWidget sources

                var1Fixall.cancel();
            }
            catch (NumberFormatException ShaderManager) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow(priority=-10)
    private final void U(Render2DEvent render2DEvent) {
        long l10;
        long l11;
        long l12;
        int n10;
        int n11;
        int n12;
        int n13;
        int n14;
        int n15;
        long l13;
        long l14;
        int n16;
        int n17;
        int n18;
        long l15;
        long l16;
        long l17;
        long l18;
        long l19;
        long l20;
        long l21;
        long l22;
        long l23;
        int n19;
        int n20;
        int n21;
        block9: {
            block7: {
                WindowFramebuffer windowFramebuffer;
                block8: {
                    CallSite callSite;
                    block6: {
                        long l24;
                        long l25 = l24 = i ^ 0x206355411F1EL;
                        long l26 = l25 ^ 0x40886D107278L;
                        n21 = (int)(l26 >>> 32);
                        n20 = (int)(l26 << 32 >>> 48);
                        n19 = (int)(l26 << 48 >>> 48);
                        l23 = l25 ^ 0x65E2AC62BEAAL;
                        l22 = l25 ^ 0x2E7FFE90808CL;
                        l21 = l25 ^ 0x72AE650D1A88L;
                        l20 = l25 ^ 0x165B62107229L;
                        l19 = l25 ^ 0x16B4ED5D20A8L;
                        l18 = l25 ^ 0x1D3C03E01B2L;
                        l17 = l25 ^ 0x41AC9F56560BL;
                        l16 = l25 ^ 0x63AE74588A38L;
                        l15 = l25 ^ 0x1CB00C6603FCL;
                        long l27 = l25 ^ 0x4160F8B99BC0L;
                        n18 = (int)(l27 >>> 32);
                        n17 = (int)(l27 << 32 >>> 48);
                        n16 = (int)(l27 << 48 >>> 48);
                        l14 = l25 ^ 0x51CF6A10EB47L;
                        l13 = l25 ^ 0x22942B8B13AFL;
                        long l28 = l25 ^ 0x13A7B82E2D9BL;
                        n15 = (int)(l28 >>> 32);
                        n14 = (int)(l28 << 32 >>> 48);
                        n13 = (int)(l28 << 48 >>> 48);
                        long l29 = l25 ^ 0x5DD93F13EF01L;
                        n12 = (int)(l29 >>> 32);
                        n11 = (int)(l29 << 32 >>> 48);
                        n10 = (int)(l29 << 48 >>> 48);
                        l12 = l25 ^ 0x15CCFD8682B9L;
                        l11 = l25 ^ 0x3B3648261086L;
                        l10 = l25 ^ 0x544248ED9157L;
                        callSite = ReflectionInterop.a("A", (long)2064922574519226069L, (long)l24);
                        try {
                            windowFramebuffer = w;
                            if (callSite != null) break block6;
                            if (windowFramebuffer == null) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        windowFramebuffer = P;
                    }
                    try {
                        if (callSite != null) break block8;
                        if (windowFramebuffer == null) break block7;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    windowFramebuffer = l;
                }
                if (windowFramebuffer != null) break block9;
            }
            return;
        }
        GofraState.INSTANCE.setModifyBuffer(true);
        B = true;
        EnumHolder62 h32 = this.V(l12);
        Color color = this.w(l19);
        WindowFramebuffer windowFramebuffer = w;
        Intrinsics.checkNotNull(windowFramebuffer);
        WindowFramebuffer windowFramebuffer2 = P;
        Intrinsics.checkNotNull(windowFramebuffer2);
        float f10 = this.c(n12, n11, n10);
        float f11 = this.r(n15, (char)n14, n13);
        float f12 = this.I(l20);
        float f13 = this.j(l16);
        float f14 = this.R(l17);
        float f15 = this.T(l10);
        int n22 = this.b(l22);
        Color color2 = this.U(l15);
        Color color3 = this.w(l19);
        int n23 = this.m(l11).ordinal();
        float f16 = this.W(l18);
        float f17 = this.Y(l14);
        float f18 = this.v(l23);
        float f19 = this.u(n18, (short)n17, (short)n16);
        boolean bl2 = this.t(l21);
        boolean bl3 = this.s(l13);
        WindowFramebuffer windowFramebuffer3 = windowFramebuffer2;
        WindowFramebuffer windowFramebuffer4 = windowFramebuffer;
        this.G(h32, color, n21, windowFramebuffer4, n20, windowFramebuffer3, bl3, bl2, f19, f18, f17, f16, n23, (short)n19, color3, color2, n22, f15, f14, f13, f12, f11, f10);
        B = false;
        GofraState.INSTANCE.setModifyBuffer(false);
    }

    @Flow(priority=-10)
    public final void d(@NotNull Render3DEvent event) {
        long l10;
        long l11 = l10 = i ^ 0x61208723318DL;
        long l12 = l11 ^ 0x31EE7CACCBEDL;
        long l13 = l11 ^ 0x6317BFB7972L;
        long cfr_ignored_0 = 0x10E391492650B7AEL ^ l10;
        Intrinsics.checkNotNullParameter(event, "event");
        GofraState.INSTANCE.setModifyBuffer(true);
        CallSite callSite = ReflectionInterop.a("A", (long)3619580629823610950L, (long)l10);
        B = true;
        this.P(l13);
        CallSite callSite2 = callSite;
        try {
            this.V(l12, event.getStack());
            B = false;
            GofraState.INSTANCE.setModifyBuffer(false);
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new String[3], (long)3698679337128391538L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Exception decompiling
     */
    public final void G(@Nullable EnumHolder62 mode, @NotNull Color color, int a, @NotNull WindowFramebuffer frameBuffer, int a, @NotNull WindowFramebuffer secondary, boolean glass, boolean borders, float radiusValue, float distanceValue, float glowAlphaValue, float lineWithValue, int colorModev, short a, @NotNull Color color1v, @NotNull Color color2v, int glowQualityV, float glowRadiusV, float glowAlphaMultV, float fillAlphaMultV, float saturationV, float brightnessV, float alpha) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [3[TRYBLOCK]], but top level block is 7[SWITCH]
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

    private final void e(Color color, WindowFramebuffer windowFramebuffer) {
    }

    private final void P(Color color, WindowFramebuffer windowFramebuffer, long l10, WindowFramebuffer windowFramebuffer2, float f10, float f11, float f12, float f13) {
        float f14;
        int n10;
        long l11;
        long l12;
        long l13;
        int n11;
        int n12;
        int n13;
        long l14;
        block11: {
            int n14;
            CallSite callSite;
            block10: {
                long l15 = l10 = i ^ l10;
                long l16 = l15 ^ 0x411932E96A8CL;
                l14 = l15 ^ 0x5CFE1334C7B9L;
                long l17 = l15 ^ 0x4516F4F96769L;
                n13 = (int)(l17 >>> 48);
                n12 = (int)(l17 << 16 >>> 48);
                n11 = (int)(l17 << 32 >>> 32);
                l13 = l15 ^ 0x45151AF6A063L;
                l12 = l15 ^ 0xE511C59F50EL;
                l11 = l15 ^ 0x20BB7F71149FL;
                CallSite callSite2 = ReflectionInterop.a("A", (long)1538337095696140068L, (long)l10);
                this.k(color, l16, f13, windowFramebuffer);
                n10 = (int)f10;
                callSite = callSite2;
                f14 = f11;
                try {
                    try {
                        n14 = U;
                        if (callSite != null) break block10;
                        if (n14 == n10) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n14 = n10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            int n15 = n14;
            block6: while (-1 < n15) {
                try {
                    HandChams.V[n15] = this.U(n15);
                    --n15;
                    do {
                        CallSite callSite3 = callSite;
                        if (l10 > 0L) {
                            if (callSite3 != null) break block11;
                            callSite3 = callSite;
                        }
                        if (callSite3 == null) continue block6;
                    } while (l10 <= 0L);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            U = n10;
        }
        Matrix4f matrix4f = new Matrix4f().set(V[0], V[1], V[WatermarkWidget], V[3], V[4], V[5], V[HandChams.c("d", (int)30863, (long)(0x2C7A71AB7A24E4EFL ^ l10))], V[HandChams.c("d", (int)8814, (long)(0x2BA20DE17CF23E0DL ^ l10))], V[HandChams.c("d", (int)20817, (long)(0x162FBA613C94CD21L ^ l10))], V[HandChams.c("d", (int)3041, (long)(0xEFE03C6D96F9797L ^ l10))], V[HandChams.c("d", (int)1749, (long)(0xAD167B4DA1E9AAEL ^ l10))], V[HandChams.c("d", (int)20095, (long)(0x7BC664587B5FD202L ^ l10))], V[HandChams.c("d", (int)31156, (long)(0x4E910C86505AE5DBL ^ l10))], V[HandChams.c("d", (int)22592, (long)(0x1857989F781CC428L ^ l10))], V[HandChams.c("d", (int)22582, (long)(0x10603836C2BC445L ^ l10))], V[HandChams.c("d", (int)26162, (long)(0x33F81EBAE7C4FA5EL ^ l10))]);
        PolygonRenderPass ib2 = new PolygonRenderPass(null, 0, false, (int)HandChams.c("d", (int)24710, (long)(0x275DA610E10E7CF2L ^ l10)), l14, null).B(l13);
        RenderPipeline renderPipeline = ShaderManager.S.N();
        Framebuffer framebuffer = (Framebuffer)windowFramebuffer2;
        DynamicUniformStorage dynamicUniformStorage = ReflectionUtil95.S.K();
        Vec2f vec2f = new Vec2f(1.0f / (float)Mc.H((short)n13, (short)n12, n11).getWindow().getScaledWidth(), 1.0f / (float)Mc.H((short)n13, (short)n12, n11).getWindow().getScaledHeight());
        Vec2f vec2f2 = new Vec2f(f14, 0.0f);
        float f15 = n10;
        Intrinsics.checkNotNull(matrix4f);
        Color color2 = color;
        Matrix4f matrix4f2 = matrix4f;
        float f16 = f12;
        float f17 = f15;
        Vec2f vec2f3 = vec2f2;
        ShaderPass05 a92 = new ShaderPass05(vec2f, l12, vec2f3, f17, f16, matrix4f2, color2);
        CallSite callSite = HandChams.b("b", (int)12868, (long)(0x492C1F772FD4A451L ^ l10));
        GpuTextureView gpuTextureView = windowFramebuffer.getColorAttachmentView();
        Intrinsics.checkNotNull(gpuTextureView);
        PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l11, dynamicUniformStorage.write((DynamicUniformStorage.Uploadable)a92), null, null, MapsKt.mapOf(TuplesKt.AutoArmor(callSite, gpuTextureView)), (int)HandChams.c("d", (int)16155, (long)(0x585388EE468D2376L ^ l10)), null);
        PolygonRenderPass ib3 = new PolygonRenderPass(null, 0, false, (int)HandChams.c("d", (int)24710, (long)(0x275DA610E10E7CF2L ^ l10)), l14, null).B(l13);
        RenderPipeline renderPipeline2 = ShaderManager.S.N();
        Framebuffer framebuffer2 = Mc.H((short)n13, (short)n12, n11).getFramebuffer();
        Intrinsics.checkNotNullExpressionValue(framebuffer2, (String)((Object)HandChams.b("b", (int)11075, (long)(0x6A11D0971056BD77L ^ l10))));
        color2 = color;
        matrix4f2 = matrix4f;
        f16 = f12;
        f17 = n10;
        vec2f3 = new Vec2f(0.0f, f14);
        ShaderPass05 a93 = new ShaderPass05(new Vec2f(1.0f / (float)Mc.H((short)n13, (short)n12, n11).getWindow().getScaledWidth(), 1.0f / (float)Mc.H((short)n13, (short)n12, n11).getWindow().getScaledHeight()), l12, vec2f3, f17, f16, matrix4f2, color2);
        Pair[] pairArray = new Pair[WatermarkWidget];
        CallSite callSite4 = HandChams.b("b", (int)12608, (long)(0x52EA79F19734A733L ^ l10));
        GpuTextureView gpuTextureView2 = windowFramebuffer.getColorAttachmentView();
        Intrinsics.checkNotNull(gpuTextureView2);
        pairArray[0] = TuplesKt.AutoArmor(callSite4, gpuTextureView2);
        CallSite callSite5 = HandChams.b("b", (int)22460, (long)(0x17FE5B04A733C1A2L ^ l10));
        GpuTextureView gpuTextureView3 = windowFramebuffer2.getColorAttachmentView();
        Intrinsics.checkNotNull(gpuTextureView3);
        pairArray[1] = TuplesKt.AutoArmor(callSite5, gpuTextureView3);
        PolygonRenderPass.j(ib3, renderPipeline2, framebuffer2, l11, ReflectionUtil95.S.K().write((DynamicUniformStorage.Uploadable)a93), null, null, MapsKt.mapOf(pairArray), (int)HandChams.c("d", (int)4172, (long)(0x67ACD31BF5E98C25L ^ l10)), null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void P(long var1Fixall) {
        block47: {
            block46: {
                block44: {
                    block45: {
                        block43: {
                            block42: {
                                block40: {
                                    block41: {
                                        block39: {
                                            block38: {
                                                block36: {
                                                    block37: {
                                                        EnumHolder135 = (var1Fixall = HandChams.i ^ var1Fixall) ^ 57567806175782L;
                                                        var3_2 = (int)(EnumHolder135 >>> 48);
                                                        var4_3 = (int)(EnumHolder135 << 16 >>> 48);
                                                        var5_4 = (int)(EnumHolder135 << 32 >>> 32);
                                                        var6_5 = ReflectionInterop.a("A", (long)5194396658386606699L, (long)var1Fixall);
                                                        try {
                                                            try {
                                                                Proxy = HandChams.w;
                                                                if (var6_5 != null) break block36;
                                                                if (Proxy != null) break block37;
                                                            }
                                                            catch (NumberFormatException ShaderManager) {
                                                                throw new NumberFormatException();
                                                            }
                                                            HandChams.w = new WindowFramebuffer(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    Proxy = Mc.H((short)var3_2, (short)var4_3, var5_4).getFramebuffer();
                                                }
                                                try {
                                                    try {
                                                        ReflectionUtil156 = Proxy.textureWidth;
                                                        EnumHolder136 = HandChams.w;
                                                        Intrinsics.checkNotNull(EnumHolder136);
                                                        EnumHolder137 = EnumHolder136.textureWidth;
                                                        if (var1Fixall <= 0L || var6_5 != null) break block38;
                                                        if (ReflectionUtil156 == EnumHolder137) {
                                                        }
                                                        ** GOTO lbl53
                                                    }
                                                    catch (NumberFormatException ReflectionUtil157) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ReflectionUtil156 = Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight;
                                                    RenderUtil08 = HandChams.w;
                                                    Intrinsics.checkNotNull(RenderUtil08);
                                                    EnumHolder137 = RenderUtil08.textureHeight;
                                                }
                                                catch (NumberFormatException ItemUtil10) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                if (ReflectionUtil156 == EnumHolder137) break block39;
lbl53:
                                                // WatermarkWidget sources

                                                v10 = HandChams.w;
                                                Intrinsics.checkNotNull(v10);
                                                v10.resize(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
                                            }
                                            catch (NumberFormatException v11) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v12 = RenderSystem.getDevice().createCommandEncoder();
                                        2982442383970199947L ^ var1Fixall;
                                        Intrinsics.checkNotNullExpressionValue(v12, "createCommandEncoder(...)");
                                        var7_6 = v12;
                                        try {
                                            try {
                                                v13 = HandChams.w;
                                                Intrinsics.checkNotNull(v13);
                                                v14 = v13.getColorAttachment();
                                                Intrinsics.checkNotNull(v14);
                                                v15 = HandChams.w;
                                                Intrinsics.checkNotNull(v15);
                                                v16 = v15.getDepthAttachment();
                                                Intrinsics.checkNotNull(v16);
                                                var7_6.clearColorAndDepthTextures(v14, 0, v16, 1.0);
                                                v17 = HandChams.P;
                                                if (var1Fixall < 0L || var6_5 != null) break block40;
                                                if (v17 != null) break block41;
                                            }
                                            catch (NumberFormatException v18) {
                                                throw new NumberFormatException();
                                            }
                                            HandChams.P = new WindowFramebuffer(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
                                        }
                                        catch (NumberFormatException v19) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v17 = Mc.H((short)var3_2, (short)var4_3, var5_4).getFramebuffer();
                                }
                                try {
                                    try {
                                        v20 = v17.textureWidth;
                                        v21 = HandChams.P;
                                        Intrinsics.checkNotNull(v21);
                                        v22 = v21.textureWidth;
                                        if (var1Fixall < 0L || var6_5 != null) break block42;
                                        if (v20 == v22) {
                                        }
                                        ** GOTO lbl122
                                    }
                                    catch (NumberFormatException v23) {
                                        throw new NumberFormatException();
                                    }
                                    v20 = Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight;
                                    v24 = HandChams.P;
                                    Intrinsics.checkNotNull(v24);
                                    v22 = v24.textureHeight;
                                }
                                catch (NumberFormatException v25) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (v20 == v22) break block43;
lbl122:
                                // WatermarkWidget sources

                                v26 = HandChams.P;
                                Intrinsics.checkNotNull(v26);
                                v26.resize(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
                            }
                            catch (NumberFormatException v27) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                v28 = HandChams.P;
                                Intrinsics.checkNotNull(v28);
                                v29 = v28.getColorAttachment();
                                Intrinsics.checkNotNull(v29);
                                v30 = HandChams.P;
                                Intrinsics.checkNotNull(v30);
                                v31 = v30.getDepthAttachment();
                                Intrinsics.checkNotNull(v31);
                                var7_6.clearColorAndDepthTextures(v29, 0, v31, 1.0);
                                v32 = HandChams.l;
                                if (var1Fixall < 0L || var6_5 != null) break block44;
                                if (v32 != null) break block45;
                            }
                            catch (NumberFormatException v33) {
                                throw new NumberFormatException();
                            }
                            HandChams.l = new WindowFramebuffer(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
                        }
                        catch (NumberFormatException v34) {
                            throw new NumberFormatException();
                        }
                    }
                    v32 = Mc.H((short)var3_2, (short)var4_3, var5_4).getFramebuffer();
                }
                try {
                    try {
                        v35 = v32.textureWidth;
                        v36 = HandChams.l;
                        Intrinsics.checkNotNull(v36);
                        v37 = v36.textureWidth;
                        if (var1Fixall < 0L || var6_5 != null) break block46;
                        if (v35 == v37) {
                        }
                        ** GOTO lbl185
                    }
                    catch (NumberFormatException v38) {
                        throw new NumberFormatException();
                    }
                    v35 = Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight;
                    v39 = HandChams.l;
                    Intrinsics.checkNotNull(v39);
                    v37 = v39.textureHeight;
                }
                catch (NumberFormatException v40) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (v35 == v37) break block47;
lbl185:
                // WatermarkWidget sources

                v41 = HandChams.l;
                Intrinsics.checkNotNull(v41);
                v41.resize(Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureWidth, Mc.H((short)((short)var3_2), (short)((short)var4_3), (int)var5_4).getFramebuffer().textureHeight);
            }
            catch (NumberFormatException v42) {
                throw new NumberFormatException();
            }
        }
        v43 = HandChams.l;
        Intrinsics.checkNotNull(v43);
        v44 = v43.getColorAttachment();
        Intrinsics.checkNotNull(v44);
        v45 = HandChams.l;
        Intrinsics.checkNotNull(v45);
        v46 = v45.getDepthAttachment();
        Intrinsics.checkNotNull(v46);
        var7_6.clearColorAndDepthTextures(v44, 0, v46, 1.0);
    }

    private final void V(long l10, MatrixStack matrixStack) {
        long l11 = l10 = i ^ l10;
        long l12 = l11 ^ 0x17CE88841628L;
        long l13 = l11 ^ 0x2AD4911DEFB5L;
        long l14 = l11 ^ 0x3848BF488B9L;
        int n10 = (int)(l14 >>> 48);
        int n11 = (int)(l14 << 16 >>> 48);
        int n12 = (int)(l14 << 32 >>> 32);
        long l15 = l11 ^ 0x20AB9AA6498L;
        CallSite callSite = ReflectionInterop.a("A", (long)-393779221697419020L, (long)l10);
        RenderSystem.backupProjectionMatrix();
        CallSite callSite2 = callSite;
        boolean bl2 = false;
        if (callSite2 == null) {
            b = bl2;
            Camera camera = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).gameRenderer.getCamera();
            Intrinsics.checkNotNullExpressionValue(camera, (String)((Object)HandChams.b("b", (int)3946, (long)(0x29F27678E9EF687L ^ l10))));
            float f10 = ProjectionUtil.A.s(l13);
            Matrix4f matrix4f = matrixStack.peek().getPositionMatrix();
            Intrinsics.checkNotNullExpressionValue(matrix4f, (String)((Object)HandChams.b("b", (int)1679, (long)(0x47AC71C0913E7F5AL ^ l10))));
            Matrix4f matrix4f2 = matrix4f;
            float f11 = f10;
            Camera camera2 = camera;
            try {
                this.b(l12, camera2, f11, matrix4f2);
                bl2 = this.V(l15) == EnumHolder62.MIRROR;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        b = bl2;
        RenderSystem.restoreProjectionMatrix();
    }

    private final void d(int n10, Color color, Color color2, int n11, float f10, float f11, float f12, int n12, long l10, float f13, float f14, WindowFramebuffer windowFramebuffer) {
        long l11;
        long l12 = l11 = ((long)n12 << 32 | l10 << 32 >>> 32) ^ i;
        long l13 = l12 ^ 0x77215A28980AL;
        long l14 = l12 ^ 0x4C5B37184809L;
        long l15 = l12 ^ 0x55B3D0D5E8D9L;
        int n13 = (int)(l15 >>> 48);
        int n14 = (int)(l15 << 16 >>> 48);
        int n15 = (int)(l15 << 32 >>> 32);
        long l16 = l12 ^ 0x1635B13C70E0L;
        long l17 = l12 ^ 0x55B03EDA2FD3L;
        long l18 = l12 ^ 0x301E5B5D9B2FL;
        long l19 = l12 ^ 0x384DF48F779AL;
        PolygonRenderPass ib2 = new PolygonRenderPass(null, 0, false, (int)HandChams.c("d", (int)24710, (long)(0x275DB6B5C522F342L ^ l11)), l14, null).B(l17);
        RenderPipeline renderPipeline = ShaderManager.S.i();
        Framebuffer framebuffer = Mc.H((short)n13, (short)n14, n15).getFramebuffer();
        Intrinsics.checkNotNullExpressionValue(framebuffer, (String)((Object)HandChams.b("b", (int)22167, (long)(0x18921A28B4E5CF31L ^ l11))));
        UniformData mPhaseWidget = new UniformData(Math.abs(RenderUtil.E.i((float)(Mc.f((long)l13).age - 1) / 6.0f, (float)Mc.f((long)l13).age / 6.0f, RenderUtil.E.h(l19))), l16, color, color2, n10, n11, f10, f11, 1, f12, new Vec2f(1.0f / (float)windowFramebuffer.textureWidth, 1.0f / (float)windowFramebuffer.textureHeight), f13, f14);
        CallSite callSite = HandChams.b("b", (int)15479, (long)(0x681395B1E04225EBL ^ l11));
        GpuTextureView gpuTextureView = windowFramebuffer.getColorAttachmentView();
        Intrinsics.checkNotNull(gpuTextureView);
        PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l18, ReflectionUtil114.X.v().write((DynamicUniformStorage.Uploadable)mPhaseWidget), null, null, MapsKt.mapOf(TuplesKt.AutoArmor(callSite, gpuTextureView)), (int)HandChams.c("d", (int)4172, (long)(0x67ACC3BED1C50395L ^ l11)), null);
    }

    private final void k(Color color, long l10, float f10, WindowFramebuffer windowFramebuffer) {
        long l11 = l10 = i ^ l10;
        long l12 = l11 ^ 0x7A8CCB3FAE6AL;
        long l13 = l11 ^ 0x63642CF20EBAL;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        long l14 = l11 ^ 0x6367C2FDC9B0L;
        long l15 = l11 ^ 0x6EFA69AFEA33L;
        long l16 = l11 ^ 0x6C9A77A7D4CL;
        PolygonRenderPass ib2 = new PolygonRenderPass(null, 0, false, (int)HandChams.c("d", (int)24710, (long)(0x275D806239051521L ^ l10)), l12, null).B(l14);
        RenderPipeline renderPipeline = ShaderManager.S.x();
        Framebuffer framebuffer = Mc.H((short)n10, (short)n11, n12).getFramebuffer();
        Intrinsics.checkNotNullExpressionValue(framebuffer, (String)((Object)HandChams.b("b", (int)22167, (long)(0x18922CFF48C22952L ^ l10))));
        ShaderPass04 fm2 = new ShaderPass04(1.0f / (float)windowFramebuffer.textureWidth, 1.0f / (float)windowFramebuffer.textureHeight, color, l15, f10);
        CallSite callSite = HandChams.b("b", (int)15479, (long)(0x6813A3661C65C388L ^ l10));
        GpuTextureView gpuTextureView = windowFramebuffer.getColorAttachmentView();
        Intrinsics.checkNotNull(gpuTextureView);
        PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l16, ReflectionUtil127.w.K().write((DynamicUniformStorage.Uploadable)fm2), null, null, MapsKt.mapOf(TuplesKt.AutoArmor(callSite, gpuTextureView)), (int)HandChams.c("d", (int)4172, (long)(0x67ACF5692DE2E5F6L ^ l10)), null);
    }

    private final void D(Color color, Color color2, Color color3, long l10, Color color4, float f10, WindowFramebuffer windowFramebuffer) {
        long l11 = l10 = i ^ l10;
        long l12 = l11 ^ 0x326E8CFC8969L;
        long l13 = l11 ^ 0x914E1CC596AL;
        long l14 = l11 ^ 0x10FC0601F9BAL;
        int n10 = (int)(l14 >>> 48);
        int n11 = (int)(l14 << 16 >>> 48);
        int n12 = (int)(l14 << 32 >>> 32);
        long l15 = l11 ^ 0x10FFE80E3EB0L;
        long l16 = l11 ^ 0x4BF7264C2746L;
        int n13 = (int)(l16 >>> 56);
        long l17 = l16 << 8 >>> 8;
        long l18 = l11 ^ 0x75518D898A4CL;
        long l19 = l11 ^ 0x7D02225B66F9L;
        PolygonRenderPass ib2 = new PolygonRenderPass(null, 0, false, (int)HandChams.c("d", (int)24710, (long)(0x275DF3FA13F6E221L ^ l10)), l13, null).B(l15);
        RenderPipeline renderPipeline = ShaderManager.S.y();
        Framebuffer framebuffer = Mc.H((short)n10, (short)n11, n12).getFramebuffer();
        Intrinsics.checkNotNullExpressionValue(framebuffer, (String)((Object)HandChams.b("b", (int)22167, (long)(0x18925F676231DE52L ^ l10))));
        ShaderPass01 ii2 = new ShaderPass01(1.0f / (float)windowFramebuffer.textureWidth, 1.0f / (float)windowFramebuffer.textureHeight, color, color2, color3, (byte)n13, l17, color4, f10, Math.abs(RenderUtil.E.i((float)(Mc.f((long)l12).age - 1) / 1000.0f, (float)Mc.f((long)l12).age / 1000.0f, RenderUtil.E.h(l19))));
        CallSite callSite = HandChams.b("b", (int)15479, (long)(0x6813D0FE36963488L ^ l10));
        GpuTextureView gpuTextureView = windowFramebuffer.getColorAttachmentView();
        Intrinsics.checkNotNull(gpuTextureView);
        PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l18, ReflectionUtil147.X.q().write((DynamicUniformStorage.Uploadable)ii2), null, null, MapsKt.mapOf(TuplesKt.AutoArmor(callSite, gpuTextureView)), (int)HandChams.c("d", (int)4172, (long)(0x67AC86F1071112F6L ^ l10)), null);
    }

    private final void g(WindowFramebuffer windowFramebuffer, Color color, boolean bl2, long l10, boolean bl3, float f10) {
        float f11;
        float f12;
        Vec2f vec2f;
        Vec2f vec2f2;
        ShaderPass03 q82;
        ShaderPass03 q83;
        DynamicUniformStorage dynamicUniformStorage;
        Framebuffer framebuffer;
        RenderPipeline renderPipeline;
        PolygonRenderPass ib2;
        long l11 = l10 = i ^ l10;
        long l12 = l11 ^ 0x79BF0B228F24L;
        long l13 = l11 ^ 0x6057ECEF2FF4L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        long l14 = l11 ^ 0x605402E0E8FEL;
        long l15 = l11 ^ 0x1BAD7A6FF40AL;
        long l16 = l11 ^ 0x5FA67675C02L;
        try {
            Vec2f vec2f3;
            ShaderPass03 q84;
            ib2 = new PolygonRenderPass(null, 0, false, (int)HandChams.c("d", (int)24710, (long)(0x275D8351F918346FL ^ l10)), l12, null).B(l14);
            renderPipeline = ShaderManager.S.Y();
            Framebuffer framebuffer2 = Mc.H((short)n10, (short)n11, n12).getFramebuffer();
            framebuffer = framebuffer2;
            Intrinsics.checkNotNullExpressionValue(framebuffer2, (String)((Object)HandChams.b("b", (int)22167, (long)(0x18922FCC88DF081CL ^ l10))));
            dynamicUniformStorage = ReflectionUtil08.i.V();
            q83 = q84;
            q82 = q84;
            vec2f2 = vec2f3;
            vec2f = vec2f3;
            f12 = 0.0f;
            f11 = bl3 ? 0.0f : 0.5f;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        vec2f2(f12, f11);
        float f13 = f10;
        float f14 = f10;
        float f15 = bl2 ? 1.0f : 0.0f;
        Color color2 = color;
        Vec2f vec2f4 = new Vec2f(1.0f / (float)windowFramebuffer.textureWidth, 1.0f / (float)windowFramebuffer.textureHeight);
        q83(vec2f, l15, vec2f4, color2, f15, f14, f13);
        Pair[] pairArray = new Pair[WatermarkWidget];
        CallSite callSite = HandChams.b("b", (int)15479, (long)(0x6813A055DC78E2C6L ^ l10));
        GpuTextureView gpuTextureView = windowFramebuffer.getColorAttachmentView();
        Intrinsics.checkNotNull(gpuTextureView);
        pairArray[0] = TuplesKt.AutoArmor(callSite, gpuTextureView);
        pairArray[1] = TuplesKt.AutoArmor(HandChams.b("b", (int)22460, (long)(0x17FE7E45BF25893FL ^ l10)), BlurService.Y.S());
        PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l16, dynamicUniformStorage.write((DynamicUniformStorage.Uploadable)q82), null, null, MapsKt.mapOf(pairArray), (int)HandChams.c("d", (int)4172, (long)(0x67ACF65AEDFFC4B8L ^ l10)), null);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void b(long var1Fixall, Camera var3_2, float var4_3, Matrix4f var5_4) {
        block42: {
            block38: {
                block39: {
                    block43: {
                        block40: {
                            block41: {
                                block37: {
                                    block36: {
                                        block35: {
                                            block33: {
                                                block34: {
                                                    block32: {
                                                        block31: {
                                                            EnumHolder135 = var1Fixall = HandChams.i ^ var1Fixall;
                                                            var6_5 = EnumHolder135 ^ 89830909275421L;
                                                            var8_6 = EnumHolder135 ^ 63218983408576L;
                                                            Proxy = EnumHolder135 ^ 126589489814990L;
                                                            var10_7 = (int)(Proxy >>> 48);
                                                            var11_8 = (int)(Proxy << 16 >>> 48);
                                                            var12_9 = (int)(Proxy << 32 >>> 32);
                                                            var13_10 = ReflectionInterop.a("A", (long)-1153357704829485693L, (long)var1Fixall);
                                                            try {
                                                                if (!Aspect.U.Z(var8_6)) break block31;
                                                                ShaderManager = new Matrix4f();
                                                                Internal36 = Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).gameRenderer;
                                                                Intrinsics.checkNotNull(Internal36, (String)HandChams.b("b", (int)8011, (long)(373338933713138666L ^ var1Fixall)));
                                                                ReflectionUtil156 = ShaderManager.perspective(((GameRendererAccessor)Internal36).iGetFov(var3_2, var4_3, false) * 0.017453292f, (float)Mc.H((short)var10_7, (short)var11_8, var12_9).getWindow().getFramebufferWidth() / (float)Mc.H((short)var10_7, (short)var11_8, var12_9).getWindow().getFramebufferHeight(), 0.05f, Math.max(Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).gameRenderer.getViewDistanceBlocks() * 4.0f, (float)(((Number)Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).options.getCloudRenderDistance().getValue()).intValue() * HandChams.c("d", (int)768, (long)(7498762299054876112L ^ var1Fixall)))));
                                                                break block32;
                                                            }
                                                            catch (NumberFormatException EnumHolder136) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        EnumHolder137 = Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).gameRenderer;
                                                        ReflectionUtil157 = Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).gameRenderer;
                                                        Intrinsics.checkNotNull(ReflectionUtil157, (String)HandChams.b("b", (int)14859, (long)(1118720054411974295L ^ var1Fixall)));
                                                        ReflectionUtil156 = EnumHolder137.getBasicProjectionMatrix(((GameRendererAccessor)ReflectionUtil157).iGetFov(var3_2, var4_3, false));
                                                    }
                                                    var14_11 = ReflectionUtil156;
                                                    RenderUtil08 = Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).gameRenderer;
                                                    Intrinsics.checkNotNull(RenderUtil08, (String)HandChams.b("b", (int)14859, (long)(1118720054411974295L ^ var1Fixall)));
                                                    RenderSystem.setProjectionMatrix((GpuBufferSlice)((GameRendererAccessor)RenderUtil08).getLevelProjectionMatrixBuffer().set(var14_11), (ProjectionType)ProjectionType.PERSPECTIVE);
                                                    var15_12 = new MatrixStack();
                                                    var15_12.push();
                                                    var15_12.multiplyPositionMatrix((Matrix4fc)var5_4.invert(new Matrix4f()));
                                                    ItemUtil10 = RenderSystem.getModelViewStack();
                                                    Intrinsics.checkNotNullExpressionValue(ItemUtil10, (String)HandChams.b("b", (int)30783, (long)(6569805862031561876L ^ var1Fixall)));
                                                    var16_13 = ItemUtil10;
                                                    try {
                                                        try {
                                                            var16_13.pushMatrix().mul((Matrix4fc)var5_4);
                                                            v10 = Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).gameRenderer;
                                                            Intrinsics.checkNotNull(v10, (String)HandChams.b("b", (int)14859, (long)(1118720054411974295L ^ var1Fixall)));
                                                            ((GameRendererAccessor)v10).itiltViewWhenHurt(var15_12, var4_3);
                                                            v11 = (Boolean)Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).options.getBobView().getValue();
                                                            v12 = var13_10;
                                                            if (var1Fixall > 0L) {
                                                                if (v12 != null) break block33;
                                                                if (!v11) break block34;
                                                            }
                                                            ** GOTO lbl70
                                                        }
                                                        catch (NumberFormatException v13) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v14 = Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).gameRenderer;
                                                        Intrinsics.checkNotNull(v14, (String)HandChams.b("b", (int)14859, (long)(1118720054411974295L ^ var1Fixall)));
                                                        ((GameRendererAccessor)v14).ibobView(var15_12, var4_3);
                                                    }
                                                    catch (NumberFormatException v15) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v11 = Mc.H((short)var10_7, (short)var11_8, var12_9).getCameraEntity() instanceof LivingEntity;
                                            }
                                            try {
                                                try {
                                                    v12 = var13_10;
lbl70:
                                                    // WatermarkWidget sources

                                                    if (var1Fixall >= 0L) {
                                                        if (v12 != null) break block35;
                                                        if (!v11) break block36;
                                                    }
                                                    ** GOTO lbl90
                                                }
                                                catch (NumberFormatException v16) {
                                                    throw new NumberFormatException();
                                                }
                                                v17 = Mc.H((short)var10_7, (short)var11_8, var12_9).getCameraEntity();
                                                Intrinsics.checkNotNull(v17, (String)HandChams.b("b", (int)23154, (long)(5502944787008272066L ^ var1Fixall)));
                                                v11 = ((LivingEntity)v17).isSleeping();
                                            }
                                            catch (NumberFormatException v18) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            v12 = var13_10;
lbl90:
                                            // WatermarkWidget sources

                                            if (v12 != null) break block37;
                                            if (!v11) break block36;
                                        }
                                        catch (NumberFormatException v19) {
                                            throw new NumberFormatException();
                                        }
                                        v11 = true;
                                        break block37;
                                    }
                                    v11 = false;
                                }
                                var17_14 = v11;
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    v20 = (short)var10_7;
                                                    if (var1Fixall >= 0L) {
                                                        v21 = Mc.H(v20, (short)var11_8, var12_9);
                                                        if (var13_10 != null) break block38;
                                                        v20 = (short)v21.options.getPerspective().isFirstPerson();
                                                    }
                                                    if (var1Fixall < 0L) break block39;
                                                    if (v20 == 0) break block40;
                                                }
                                                catch (NumberFormatException v22) {
                                                    throw new NumberFormatException();
                                                }
                                                v20 = (short)var17_14;
                                                if (var1Fixall < 0L || var13_10 != null) break block41;
                                            }
                                            catch (NumberFormatException v23) {
                                                throw new NumberFormatException();
                                            }
                                            if (var1Fixall <= 0L) break block39;
                                            if (v20 != 0) break block40;
                                        }
                                        catch (NumberFormatException v24) {
                                            throw new NumberFormatException();
                                        }
                                        v21 = Mc.H((short)var10_7, (short)var11_8, var12_9);
                                        if (var13_10 != null) break block38;
                                    }
                                    catch (NumberFormatException v25) {
                                        throw new NumberFormatException();
                                    }
                                    v20 = (short)v21.options.hudHidden;
                                }
                                catch (NumberFormatException v26) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (var1Fixall < 0L) break block39;
                                        if (v20 != 0) break block40;
                                        if (var1Fixall < 0L) break block42;
                                        v21 = Mc.H((short)var10_7, (short)var11_8, var12_9);
                                        if (var13_10 != null) break block38;
                                    }
                                    catch (NumberFormatException v27) {
                                        throw new NumberFormatException();
                                    }
                                    if (var1Fixall <= 0L) break block43;
                                    v28 = v21.interactionManager;
                                    Intrinsics.checkNotNull(v28);
                                    if (v28.getCurrentGameMode() == GameMode.SPECTATOR) break block40;
                                }
                                catch (NumberFormatException v29) {
                                    throw new NumberFormatException();
                                }
                                Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).gameRenderer.firstPersonRenderer.renderItem(var4_3, var15_12, (OrderedRenderCommandQueue)Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).gameRenderer.getEntityRenderCommandQueue(), Mc.f(var6_5), Mc.H((short)var10_7, (short)var11_8, var12_9).getEntityRenderDispatcher().getLight((Entity)Mc.f(var6_5), var4_3));
                            }
                            catch (NumberFormatException v30) {
                                throw new NumberFormatException();
                            }
                        }
                        Mc.H((short)((short)var10_7), (short)((short)var11_8), (int)var12_9).gameRenderer.getEntityRenderDispatcher().render();
                        v31 = Mc.H((short)var10_7, (short)var11_8, var12_9);
                    }
                    v31.getBufferBuilders().getEntityVertexConsumers().draw();
                    v20 = (short)var10_7;
                }
                v21 = Mc.H(v20, (short)var11_8, var12_9);
            }
            v21.gameRenderer.getEntityRenderCommandQueue().clear();
            var16_13.popMatrix();
            var15_12.pop();
        }
    }

    private final float U(int n10) {
        return (float)(0.06649038007 * Math.exp((double)(-(n10 * n10)) / 72.0));
    }

    private static final boolean x() {
        boolean bl2;
        long l10 = i ^ 0x1A4CADD17405L;
        long l11 = l10 ^ 0x2FE30516E9A2L;
        try {
            bl2 = c.V(l11) == EnumHolder62.MIRROR;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean C() {
        boolean bl2;
        long l10 = i ^ 0x430E462525CL;
        long l11 = l10 ^ 0x319F4CA5CFFBL;
        try {
            bl2 = c.V(l11) == EnumHolder62.MIRROR;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean L() {
        boolean bl2;
        long l10 = i ^ 0x4FCE5CF67AE7L;
        long l11 = l10 ^ 0x7A61F431E740L;
        try {
            bl2 = c.V(l11) == EnumHolder62.MIRROR;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean K() {
        boolean bl2;
        long l10 = i ^ 0x3943A8DE113L;
        long l11 = l10 ^ 0x363B924A7CB4L;
        try {
            bl2 = c.V(l11) == EnumHolder62.BLOOM;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean G() {
        boolean bl2;
        long l10 = i ^ 0x6C43AF10EB0L;
        long l11 = l10 ^ 0x336B92369317L;
        try {
            bl2 = c.V(l11) == EnumHolder62.BLOOM;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean Q() {
        boolean bl2;
        long l10 = i ^ 0x777C35054090L;
        long l11 = l10 ^ 0x42D39DC2DD37L;
        try {
            bl2 = c.V(l11) == EnumHolder62.BLOOM;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    private static final boolean M() {
        EnumHolder62 h32;
        EnumHolder62 h33;
        block11: {
            CallSite callSite;
            long l10;
            block10: {
                long l11 = i ^ 0x53D4976F70BAL;
                l10 = l11 ^ 0x667B3FA8ED1DL;
                callSite = ReflectionInterop.a("A", (long)8290114898844262769L, (long)l11);
                try {
                    try {
                        h33 = c.V(l10);
                        h32 = EnumHolder62.DEFAULT;
                        if (callSite != null) break block10;
                        if (h33 == h32) return true;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    h33 = c.V(l10);
                    h32 = EnumHolder62.BLOOM;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                try {
                    if (callSite != null) break block11;
                    if (h33 == h32) return true;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                h33 = c.V(l10);
                h32 = EnumHolder62.CAMOUFLAGE;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if (h33 != h32) return false;
            return true;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private static final boolean h() {
        boolean bl2;
        long l10 = i ^ 0x56043348042CL;
        long l11 = l10 ^ 0x63AB9B8F998BL;
        try {
            bl2 = c.V(l11) == EnumHolder62.DOUBLE;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    private static final boolean f() {
        EnumHolder62 h32;
        EnumHolder62 h33;
        block6: {
            long l10 = i ^ 0x7125EFB0C04AL;
            long l11 = l10 ^ 0x448A47775DEDL;
            CallSite callSite = ReflectionInterop.a("A", (long)-4324505252220464767L, (long)l10);
            try {
                try {
                    h33 = c.V(l11);
                    h32 = EnumHolder62.DOUBLE;
                    if (callSite != null) break block6;
                    if (h33 == h32) return true;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                h33 = c.V(l11);
                h32 = EnumHolder62.CAMOUFLAGE;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if (h33 != h32) return false;
            return true;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private static final boolean J() {
        boolean bl2;
        long l10 = i ^ 0x70899C6168AEL;
        long l11 = l10 ^ 0x452634A6F509L;
        try {
            bl2 = c.V(l11) == EnumHolder62.DOUBLE;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean S() {
        boolean bl2;
        long l10 = i ^ 0x20040BF6E6BCL;
        long l11 = l10 ^ 0x15ABA3317B1BL;
        try {
            bl2 = c.V(l11) == EnumHolder62.DOUBLE;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean p() {
        boolean bl2;
        long l10 = i ^ 0x5294FA0E8C1BL;
        long l11 = l10 ^ 0x673B52C911BCL;
        try {
            bl2 = c.V(l11) == EnumHolder62.DOUBLE;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean k() {
        boolean bl2;
        long l10 = i ^ 0x457AC25837D2L;
        long l11 = l10 ^ 0x70D56A9FAA75L;
        try {
            bl2 = c.V(l11) == EnumHolder62.DOUBLE;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean e() {
        boolean bl2;
        long l10 = i ^ 0x1C85CBF543D3L;
        long l11 = l10 ^ 0x292A6332DE74L;
        try {
            bl2 = c.V(l11) == EnumHolder62.DOUBLE;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean H() {
        boolean bl2;
        long l10 = i ^ 0x52C3EC1BA54AL;
        long l11 = l10 ^ 0x676C44DC38EDL;
        try {
            bl2 = c.V(l11) == EnumHolder62.DOUBLE;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        HandChams.i = KeyCombiner.a(-6929558202464015978L, 877299758515231546L, MethodHandles.lookup().lookupClass()).a(223436396323015L);
                        EnumHolder135 = var20 = HandChams.i ^ 130549711651418L;
                        var22Fixall = EnumHolder135 ^ 133351360327523L;
                        var24_2 = EnumHolder135 ^ 33877182221423L;
                        var26_3 = EnumHolder135 ^ 118757266695766L;
                        var28_4 = EnumHolder135 ^ 11215301369266L;
                        var30_5 = EnumHolder135 ^ 103563158479269L;
                        var32_6 = EnumHolder135 ^ 114890312391815L;
                        HandChams.s = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)101, (long)4674979570844718236L, (long)var20);
                        var11_7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_8 = 1; var12_8 < 8; ++var12_8) {
                            Internal36 = Internal36;
                            Internal36[var12_8] = (byte)(var20 << var12_8 * 8 >>> 56);
                        }
                        var11_7.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_9 = new String[73];
                        var16_10 = 0;
                        var15_11 = "\u00dd|.J\u00e6#\u00cd5\u00f2\u00a5\u00d2\u008f\u00ff\u008a\u009a\u001a8\u00f6~\u00c7\u0006M<O\u000f\u00c2\u0097wO \u00d5v\u00f1_\u00db\u00ab\u00b7t\u00a6\u00f1]\u00ba\u00c0\u00f9\u0005\f\u00da\u00a2P\u00fa\\1\u008c\u00d7\u00c4C\u00edJI\u00b9\u008c-\u00d9t\u007f\u00d3\u00da\u0012\u00f5\u00cf\u0012\u008b\u00fd\u0010\u00d6C\u00df\u00d9\u00c3E\u0001\u0016\u0092\u001e\u009d\u00bc;\u00d6\u0094\u00db V\u00b9y\u0082\u0001_\u00de\u00c2\u00b8^O\u00f1\u0084n\u00a69\u00f4\u00da\u008cP\u00de\u00d1\u00f4\u00fa@\u0003\u00e7\u00ed\u001d\u0080L\u00f48\n0T\u0096\u00b3\u00ac\u00a8\u0005\u009c\u00aceq}~\u0019j\u00e6J\t\u00c0\u00b0\u0011\u00df\u00ac\u00d2v\u0003\u00eeF[g\u0093\u00abN6Y+V\\W\u00d1\u00eeXb\u00d2Q\u0018,\u00c5\u0000l\u00b1\u00df\u00b1_\u00c6 V\u00f0\u0083\u00c8\u00a2\u00b2\u00ed\u00f2\u0081\u008e\u00d1\u00a1\u001c\u00bb\u00cfS\u000f\u008aH\u00ad\u0097\u0096\u00f1\u0092\u009axL\u00f6^\u00c7=\u00ba\u0010\u00c6\u00ad\u0018\u00d5.\u00f9\u00adM\"7\u00b5R\u00b5\u008c'T\u0010\u0089\n\u00be*\u00fd\u00ce[1\u00beO\u00ae\u00c4\u00c2`\u009a\u00a7(\u00c6!o\u00c37\u00866\u00b8-\u00db\u00a9\u00e1\u00b7+\u0012\u00c2\u008f8\u00a4\u008e\u00f6\u00a4\u00a6\u00da\u00af[1S\u0015\u00fap&\u00f21\u00bcR!\u0011U\u009e \u0088\u00cf\u00d4\u00c4\u00ac\u00ed\u00e6*<\u00ce0v\u001e\u00a9\u00b9>\u00b5\u00f6:\u00ce\u00dc\u00f5=#~ \u0084Xq\u007f\u00ac\u00fe \u00a9\u00e1\u0013\u00c8\u0082#\u0018\u00d9L\u000b8y\u0011\u00ce\u00a8\u0018X\u00f8]\u0088\u00a78\u00dd\u0007\u0093g>\u0011\u00f9\u00efiC\u0088hu\u00ac\u0016\u001a\u00e5\u009b\u00f3\u001d\u00a8\u0018\u00d0=\u00057b<\u00d5\u00e6\u0091%\u0002QZ\u00be\u00be\u00f3\"\u00d5\u0017)\u00e0P\u00f9y\u000fk\u009a\u00c9KOc\u0080D\u00ab9\u009a\u00af\u00f3\u001c\u0083\u0089]\u0084\u0016yz|\u0083\u00c5z\u00f6\u001fE\u00f5j=\t\u00fd\u0089x\u00f5\u00cd\u00a8y> \u00a0%\\0\u0012\u008f\u000b\u00b5\u00f3\u00c1\u00ac\u00fc\u00b9R\u00aaeJ\u00f3\u00c8}8V\u008c6\u00c88YzF\u009d:\u00ce\b\u00d4\u00829\u00c5[6P\u00d6\u00e1\u00dc\u00d3ExWZnZd\u0081E\u001f\u0013\u00ab=\u00ce\u00a8(7\u000b-)4:\u00b5\u00e9\u0005b\u008b\u00d8\u00e9}\u00d9\u0007\f\u00a3\u0003\u0090\u00b1\u008a\u00a6\u001bJ\u0019\u00aa\u00a2\u000e\u0084\u00f84\u00df\u0086\u00b0\u00f8\\\u009e\u00e4\u0090(\u00b2\u00e9M\u00ba\u00abT\u00c4\u00cdk\u00a7\u00d8\u008f_\u00d5*\u001f\u00d84\u0015\u00ec@\\\u00aa\u00a1\u0088\u00c8\u00c6w\u00cf\u00f0\u00a3k\u00fev[\u00cc\u0000Iu\u00a58\u00a3\u00cb\u00bePd\u00e9\u00e4\u0016\u0003\u001b\u00c1\u00e23\u00be[}C S\u00bd\u00d5C\u00ce|\u0093'\u00f7\u00cd\u0087_ba\u00c0\u009f\u00a6\u00b5\u00de\u00ce\u001c\u00a9\u00c9\u0087\u00f7-\u00df\u00dc;%\u0016\u00f4\u0083`\u00d9wls8F\u00ad\u00ee`|7AK\u0001\u00f5\u0099V\u0010\u00b9\u00fb3\u007f\u00e7\u0086\u0081]3\u00e1=\u00bb\u00de\u00e9\u00f4ElJG\u00a4\u001e\u00edS\u00dc%\u00ab\u00d7w\u0019\u00d8W\u00fc\u0097\u001e\u0001\u0002a%\u00c6V\u00cfy`\u0018\u00e3\u00b0X#\u00bc\u0090\u00f3B*\u001c'*\u0092\u00bf\u00d8\u001a\u00da\u00f1;\u00e3\u009bN\u009b> :\u00e6\u00fc3\u00cf\u00982'\u00a0>\u00d6\u00ef\u00d0\u001bUE\u00e1n\u00d1\u00caI\u00ad\u00afh\u0082\u00bb,\u0084p\u00b43i\u0018\u0006r\u00ce\u00fez\u0093O\u00cc\u00c9\u0090\u008cJ>Uzf\"\u00af\r\u001b\u0091\u00b0\u0001\u00ef\u0010M\u00d8\u00b9\u0005\u00930\u0005F\u00d0\u00b2\u00bej\u00d6\u00ee\u00d1\u00a8@\u0084\u00a9\u00db\u000e\u00b5T\u00f6\u0019\u00e9~\u00a1\u00ddG,X/\u00071g\u0096!\u0014r\b*\u00e1\u00d8\u009a\u00cf\u00a5*s\u008d\u00a4\u00cd\u0093\u0016\u0085,H\u0092\"B\u00cdGE+'(Gxm2\u00ec\u00e5r\u0086\u00a9W\u00d9\u009b\u00c0\u0002s \u009b\u00b6Z\u00ca+\u00bc\u00b2\u00ab\u009c\u00d5\u00f9\u00dd\u00c342\u00d1\u000b\u00fa97J\u00feDL\u00eaY?\u00b67\u00db\u00d1\u0085\u0018\u0087\u00a6o\u0097\u008a&\u00ba\u0096Y5U\u00de\u00f3\u00bc\u00ecl\u00ba\u00cd5\u00f8nG\u0006\u0092\u0018)<\u001a^\u0004\u00e6\u00aa\u0085\u00eeT\"\u00d3\u00c7\u00e1\u00c0\u00903\u00bf7c\u00b4\u00d0\u008cZ \u00c3\u00fe\u00af\u00e0\u009d\u00a45fxF\u0091\u00d7\u00c8zi\u00d0\u0099\u00b9\u00b8`52\u00c4\u00e8\u00dd\u0089L\u001b\u0007\u00fe\u00fcD \u0098\u00bat\u0083\u00d3\u00ef\u0015/J\u00ae\u00b0_\u008b\u008e\u00fcx\f\u00fb\u000bt:6\u00acz\u00f4L\u0092t\u00f4;\u00b8\u00e4(;\u0014\u00b1\u0015\u00e4_)\u00ff\u00bc\u001a(\u00df\u00cc\u00c4\u008a\u00c2e-Jq7\u00c8Km\u0010\u00aeD\u00dd\u00f9\u00ccV\u00f9l\u001aQ\nHo\u0003M\u00182\u00ae\u00f4\u00be\u00db\u00c2N\u00e8\u00b8\u00c9|\u0003\u00e4\u00e2/\u00f4\u00c4\u00dd\u00e9\u00af\u00e5\u009a$e 3T\u0083R\u00f2\u00ba\u00db2I\u0018\u00c6\u00fa\u0000\u00e9\u0084\u00f7\u00e8\u001a\u008a\u00c9\u009a\u00f2\u00b3\u00bc\u00ae\u00bb\u00fc\u001d\u00d3\u009duY\u0018\u00c0/\u00c3\u00b1\u00bb\u00d9=\u008a\u0087\u001b\u00cb\u00d8c\u00ec\u00fd\u00b2\u00b3\u0088\u009a\u00909e\u001e\u0015\u0010\u00b0\u00c9\u0005\u009a\u001a(\u00dd;r\u0001]\u0018n\u00f6\u00a2M\u0010\u0092J\u00fc!\u00aa\u00aa\u0097i\u00c7|~n'\u00e2\u00a3U w\u009f\u00ad\u00f8\u00c2\u0086\u008c\u00ae\u000f\u00f5\u0003m\u0018I1Ong\u00e2\r\u0091\u0085B\u0014\u00b7)!\u0091K<\u0007f\u00103\u00bd\u00af\u00e1:/\u0087\u0012&\u00f0\u000e_A\u00d8U\u000b(\u0002\u0084I\u00c9'|\u009a\u00bai\b\u0018\u00ael7\u007fKM\"3:@\r1\u0093\u00d1<}\u00be\u00cf\u009eGL\u00c8\u0086\u00c1\u009e2K\f\u00d0(\u00ba\u0090\u00dc\u008a?x\n\u00ad~\u00e6.\u00fb\u00ee\u00ed[H\r\u00ef\u00d39\u00c1b\u0015\u0092r\u00fe\u00c5\u0080Z\u00bf\u00cb\u00bd\u00ea~a/\u00b4l<E8\u0002\u0019\u00e97\u00ddk\u00e4e\u009e\u00cc\u00924x\u0005\u00d6\u0099\u00db2\u00e4lx\u00ca\u00d6\u0095\u00f9\"\u0089\u000f<\u00e1\u00eck\u0007\u0090\u00f1\u00f1a,\u0092H\u00d0\u008d\t\u0018\u00ae\u0019_\u00ad@09/g{\u00a1\u00c5 \u00abr\u00a8\u0088\u0094V\u00ef`8B\u00973\u00d1\u00ba0*\u00c0\u00e7 E.\u001b$\u00c4X?%>\u00a1\u00a63\u00c78\u00c6,\u00da\u009dmH\u0002\u0018\u00aa\u00ce\u00e7#C\u00fa\u00fd\u00fa\u00ea\u00c9\u0088\u00dd\u00a5\u0097{D_\u0018\u0086\u00fb\u00a1\u00a9\u00b5k@0\b\u0012\u00d5Xy\u00e6\u00ddl\u00ba\u0094b}\u0006\u00a1\u0004v\u00f3\u0017(\u00fd\u00c4D\u0080\u00c6\u00ca\u00f8D\u00e8\u00e0\u00af;\u00afN\r\u00b4f\u00f3G\u001ewa$\u00a7\u00e10x\u0096I\u00d6[\u00b6\u000b\u008b\u0085\u00f6\t\u0089\u0012\u00e8\u00f4\u00be\u00a6z\u00d5\u009e\u00b9N\u00ef\u00aai\u00de\u0082\u0092\u00d11\b\u0097\u0019\u00c3X\u00d4\u00f9\u00a0S7\u0016m\u0010\u00e9\u0004\u00b1:\u00c4\u001b\u00aa\u00f8\u008c\u00f5\u0092\u00b3\u00b0\u001c}\u00ce\u0007:\u00c2E\u009bw\u00f75\u00a4\u00beO\u00b2f\u008b\u00bf\u00e9U-\u0092\u009e\u00abv%\u00d7\u008ee3\u0081\u00c1B\u001e\u00a8*N\u00b3\u009f\u00ef\u00c1\u00ed\f\u00c8\u0006\u00e0\u00fd\u000b\u00efO }\u00d5\u00e9e\u00b22\u0096\u0007\u00df\u00e2\u00d4\u00eb-a\u00deZX\u0099\u0015\bwj\\\u00bdr\u00a8fz\u00a34\u0092Y \u00b2\u0095\"\u0097\u0096\u0092Dp\u00c3\u00d9\u00f0n\u00a9#\u00a4\u00a7\u0007\u0092+c\u00e0B\u00e1\u0081&a\u001a\u0017g\u00db9\u00a70\u0007\u00b8\u00e2Y\b\u0083\u0093\u00ac\u0093j\u0089\u00102\"\u0087\u00fb\u00d4\u008a\u008f\u00a7@\u0083\u00a8S\u00d8t'\u0011jc\u007fD\u009dqY9\u00e6V6n\u0015\u00a9# u\u00e0\u00a4\u0098\u0018U\u00cd\u0093z\u00b7\u00bd\u008b\u00d1\u00c0\u0088\\Z\u00c2\bA\u00f8\u0087\f$\n\u00dc\u00ebe\u00bb D\u0095\u00a1\u008eI\u00db\u00fcK\u00bf}\u00a2y\u00dc|\u00b3t\u00883t\u00fc4\u0081\u00d9(\u00daD\u00a9\u00e63z\u00db\u00ecH\u009f\u00ff\u009f\u001d\u001e\u00c1\u00c4\u00adXoI\u0017\u0088\u009e.t\u00ccO\u001d\u0015\u0083\u00b1\u00eb\u00ab\u00be\u00c7RL\u00ab~3u<\u00c1\u00bdx\u00f8\u0084\u008e\u00edP\u008b\u00e9\u007fq\u00bd\u00df\u00999\u00d2\u009b\u0004\u00f9&\u001c\u00d0!\t\u0010\u00ea%]=&\u0012B|62\u00cf\u00ae\u008d \u00e9Z\u00e0I\u001a=&X\u00f5\u008d\u000e\u0013\u000e\u00fe[\u00b0\u00c8\u00d1\u00cc:k\u00f4/\u0091\u00ceEH\u00e8p\u00b4\u00b5\u00ef\u0018\u00db+\u008c\u0013h\u00ce\u00c5\u00f4\u00d2;\u00e0%\u0013,\u00a0\u00c2\u00db/\u00a2\u00bc\u00f0\u00d7\u0001<\u0018\u00d9\u00a7)\u0094\u00a9d\rR\u008d\u0099\u00e8\u001d\u00eb?\u00c3a\u0096MB\u00c16r\u00c9I(\u00e1\u00a4J\u00df\n\u00fa\u009be\u00d6\u00b9\u00fda\u000eE\u00be{\u00b2\u0010\u009b\u000e\u00cd\u00a2\u00e7B\u00e5\u00f5\u0085\u00e5\u0004\u00b6\u00e6tn}/\u00ba\u00831@\u00ec(\u0081\u00e2G\u00bf\u00d5I\u00c5=:zH\u00da\u009cZ\u0084a\u00e7\u0097b\u00d1N]\u0082t\u00a9\u00b0N\u001bK\u00d7\u00b1\u00b08\u008c\u008f\u0017\u00d7\u00fe\u00dfz\u0010\u0014\u00f7\u00afG\u0014\u0005\u001d\u00c7Wd\u00af\u00c1\u00eb\u00a8\u00f5\u00e6 K\u00b8\u00b6dX\u0089\u00ea\u00d9\u00b2YT\u00ad\u0090\u0080SG\u00aeX\u0089\u00d4p\u00e6=\u0095\u0094\u00c3\u00c9!\u0012\u0099\u00b5] \u00b3\u009f\u001dz0\u001a\u001a\u00cci\u00c9\u00e3\u00e5\u009e\u00ec\u00d7\u001e\u00d3\u0082\u00dcP`\u00fe\u00b2\u00f8\u0090G2\u0087\u00f3\u00e7w}\u0080U\u008d\u00fa\u0093\u00fd\u0018e\u00ee\u0081,*\u00c4\u00f6{\u00c15Gd\u00adj270D\u0002u&+e\u008b\u0082NAtc\u00fc\u009d5u\u00ed\u00c0\u00f1 !\u0097\u00a9/\u001a\u00cf'\u00e9\u00c1\u00c4\u0082\u00ab\u00ef=T\u009e\u001d*\u00c6b~\u008c\u00efqo\u0087\u00a2oA\u0002aL\u00bc\u0085\u00b3\u009c_\u00a3\u00bf\u00f9_\u00f1\u00c2k\u0006\u008e\u00c6\u00ec\u00edx~R5(\u0083C*\u0016\u00e7\u00ad\u00d5\u00ec\u00a5\u008b#\u00c8P\u0014QS0\u00a5\u009a\u00f5\u00c0\u00c9Gk5\u00e8\u00d2m5y`0\u0003CJ+\u00ade\u00fa\t\u0004\u009b\u00f4\u00ad,s\u00a3/\u00db\u00f6+\u00b3f\u00e6a\u00aaoN\u0098\u00fa\u00d9Y\u00b17\u00bcR\u000e\u00da\u00cd\u0098?\u00a7\u00bbF\u00f6\u00e9NA\u009b\u00ca\u0010|\u0004\u00b0\u008c2\u00fd\u00bey\n\u00d2h)\u0002F\u00f7Z\u0018\u0007\u0093b\u0016\u0099\u009f\u00be\u00ed\b\u0016\u001b\u00b4\u00d6\u00d0\u001d\u00d0\\o\u00d3\u00ef\u0082\u0014\u00e5*(\u008bU\u00f19d\u0099\u00cd\u0095\u00a8H7J\u00f4\u0083^\\o ^g\u00can_\u00ab\u0013?\u00ef\u00ee\u00b8\u00c7\u0007\u0099\u00c5\u0012\u0098;b\u00b9\u0097\u00ce\u0010\u0003C\u00c4\u0013\u00ea!\u00e7\u00dc\u00ad\u0081Z\t\u00e4\u00f9\u00e9((x@r\u0086\u00a2.8\u0095\u009b\u00c6^\u00f2\f\u00aa\u0004\u00fa\u00dc\u00ad/\u0004\t{Y\u00cdR\u0089eZ\u00c4)\u00d7\u0092h\u00d2\u00bc\u00e8\u0016\u00cb\u001a\u00cb \u00baC\u00a8~\u0089\u00af[\u00fb\u00da\u0010v\u00a4\u00b1\u00ca\u00ac9BL\u00e7\u0012\u00b37\u0000\u0014%\u0097\u00b1Jx`\t\u0011\u0010\u008a\u0093\u00a1\u0006\u0094C6\u00d9\u00ab{\u00d3\u00b3\u0000\u00eb\u00a92 \u000b\u00ce\u0011\u00d5\u00d2\u00beX\u00a50\u0002\u0005?\u00cf$\u0085:\u0088\u00a7\u00d9\u00f2\u0099R\u00a4\u00f7\u00ddYF\u00dcy/\u00ac\u00ec\u0018*h$\u0081k\u0010\u0005@\u008d\u00ac\u00ca\u00bfmp\n\u00ffp \u00ec\u00f0vl\u00bb\u00d5\u0010Hd`\u00ffy.G\u00a9\u00a2^T_\u00ad6\u00a4P(\u001eL:\u00d9\u00bc~=O\u001f\u0011pe}\u00efU}b4Z\u0098\u008e\u0002L\u0016\u0085\u000fw1\u0096\u00d2\u00af\u001f\u0005\u00dc\u0080z\u001f\u0095\u00c6s \u0016\u00cf<;\u0002@\u00cf\u00f7\u00dfM\u00b8\u0013\u00c5\u00e1\u008f\u00f9\u00c8\u0089\u009d\u0086\\h\u00a3\u009a\u0094\u00cc\u00b3\u00dbr\u00c6\r\u00f6\u0018,\u0087\u00b5O>E\u00d7\u00bf\u00d7\u00e0\u00dd:jY\u008ew:\u00be(\u00e3\u0085\u0095\u00dbW(\u00deE\u0086\u00cd\u00a1\u0082\u00a7\u00aa\u0081\u00a2\u00b9\u00bb\u00fbz\u0016T\u00e9*&V5tN\u0094UNp\b\u00c5=\u00cd\u00ba\u00d3\"n\u00fc\u00ebWW\u00a1 \u0018\u00c4g\u00fa\u0005\u00d7\u00ffA\u00b1`\u0098\u00e8\u001a\u008c\n]\u00bfq\u000fH\u00f5#\u00bf\u00f9\u00e9\u0083\u0093\u007f\u0004\u0002\u001d.";
                        var17_12 = "\u00dd|.J\u00e6#\u00cd5\u00f2\u00a5\u00d2\u008f\u00ff\u008a\u009a\u001a8\u00f6~\u00c7\u0006M<O\u000f\u00c2\u0097wO \u00d5v\u00f1_\u00db\u00ab\u00b7t\u00a6\u00f1]\u00ba\u00c0\u00f9\u0005\f\u00da\u00a2P\u00fa\\1\u008c\u00d7\u00c4C\u00edJI\u00b9\u008c-\u00d9t\u007f\u00d3\u00da\u0012\u00f5\u00cf\u0012\u008b\u00fd\u0010\u00d6C\u00df\u00d9\u00c3E\u0001\u0016\u0092\u001e\u009d\u00bc;\u00d6\u0094\u00db V\u00b9y\u0082\u0001_\u00de\u00c2\u00b8^O\u00f1\u0084n\u00a69\u00f4\u00da\u008cP\u00de\u00d1\u00f4\u00fa@\u0003\u00e7\u00ed\u001d\u0080L\u00f48\n0T\u0096\u00b3\u00ac\u00a8\u0005\u009c\u00aceq}~\u0019j\u00e6J\t\u00c0\u00b0\u0011\u00df\u00ac\u00d2v\u0003\u00eeF[g\u0093\u00abN6Y+V\\W\u00d1\u00eeXb\u00d2Q\u0018,\u00c5\u0000l\u00b1\u00df\u00b1_\u00c6 V\u00f0\u0083\u00c8\u00a2\u00b2\u00ed\u00f2\u0081\u008e\u00d1\u00a1\u001c\u00bb\u00cfS\u000f\u008aH\u00ad\u0097\u0096\u00f1\u0092\u009axL\u00f6^\u00c7=\u00ba\u0010\u00c6\u00ad\u0018\u00d5.\u00f9\u00adM\"7\u00b5R\u00b5\u008c'T\u0010\u0089\n\u00be*\u00fd\u00ce[1\u00beO\u00ae\u00c4\u00c2`\u009a\u00a7(\u00c6!o\u00c37\u00866\u00b8-\u00db\u00a9\u00e1\u00b7+\u0012\u00c2\u008f8\u00a4\u008e\u00f6\u00a4\u00a6\u00da\u00af[1S\u0015\u00fap&\u00f21\u00bcR!\u0011U\u009e \u0088\u00cf\u00d4\u00c4\u00ac\u00ed\u00e6*<\u00ce0v\u001e\u00a9\u00b9>\u00b5\u00f6:\u00ce\u00dc\u00f5=#~ \u0084Xq\u007f\u00ac\u00fe \u00a9\u00e1\u0013\u00c8\u0082#\u0018\u00d9L\u000b8y\u0011\u00ce\u00a8\u0018X\u00f8]\u0088\u00a78\u00dd\u0007\u0093g>\u0011\u00f9\u00efiC\u0088hu\u00ac\u0016\u001a\u00e5\u009b\u00f3\u001d\u00a8\u0018\u00d0=\u00057b<\u00d5\u00e6\u0091%\u0002QZ\u00be\u00be\u00f3\"\u00d5\u0017)\u00e0P\u00f9y\u000fk\u009a\u00c9KOc\u0080D\u00ab9\u009a\u00af\u00f3\u001c\u0083\u0089]\u0084\u0016yz|\u0083\u00c5z\u00f6\u001fE\u00f5j=\t\u00fd\u0089x\u00f5\u00cd\u00a8y> \u00a0%\\0\u0012\u008f\u000b\u00b5\u00f3\u00c1\u00ac\u00fc\u00b9R\u00aaeJ\u00f3\u00c8}8V\u008c6\u00c88YzF\u009d:\u00ce\b\u00d4\u00829\u00c5[6P\u00d6\u00e1\u00dc\u00d3ExWZnZd\u0081E\u001f\u0013\u00ab=\u00ce\u00a8(7\u000b-)4:\u00b5\u00e9\u0005b\u008b\u00d8\u00e9}\u00d9\u0007\f\u00a3\u0003\u0090\u00b1\u008a\u00a6\u001bJ\u0019\u00aa\u00a2\u000e\u0084\u00f84\u00df\u0086\u00b0\u00f8\\\u009e\u00e4\u0090(\u00b2\u00e9M\u00ba\u00abT\u00c4\u00cdk\u00a7\u00d8\u008f_\u00d5*\u001f\u00d84\u0015\u00ec@\\\u00aa\u00a1\u0088\u00c8\u00c6w\u00cf\u00f0\u00a3k\u00fev[\u00cc\u0000Iu\u00a58\u00a3\u00cb\u00bePd\u00e9\u00e4\u0016\u0003\u001b\u00c1\u00e23\u00be[}C S\u00bd\u00d5C\u00ce|\u0093'\u00f7\u00cd\u0087_ba\u00c0\u009f\u00a6\u00b5\u00de\u00ce\u001c\u00a9\u00c9\u0087\u00f7-\u00df\u00dc;%\u0016\u00f4\u0083`\u00d9wls8F\u00ad\u00ee`|7AK\u0001\u00f5\u0099V\u0010\u00b9\u00fb3\u007f\u00e7\u0086\u0081]3\u00e1=\u00bb\u00de\u00e9\u00f4ElJG\u00a4\u001e\u00edS\u00dc%\u00ab\u00d7w\u0019\u00d8W\u00fc\u0097\u001e\u0001\u0002a%\u00c6V\u00cfy`\u0018\u00e3\u00b0X#\u00bc\u0090\u00f3B*\u001c'*\u0092\u00bf\u00d8\u001a\u00da\u00f1;\u00e3\u009bN\u009b> :\u00e6\u00fc3\u00cf\u00982'\u00a0>\u00d6\u00ef\u00d0\u001bUE\u00e1n\u00d1\u00caI\u00ad\u00afh\u0082\u00bb,\u0084p\u00b43i\u0018\u0006r\u00ce\u00fez\u0093O\u00cc\u00c9\u0090\u008cJ>Uzf\"\u00af\r\u001b\u0091\u00b0\u0001\u00ef\u0010M\u00d8\u00b9\u0005\u00930\u0005F\u00d0\u00b2\u00bej\u00d6\u00ee\u00d1\u00a8@\u0084\u00a9\u00db\u000e\u00b5T\u00f6\u0019\u00e9~\u00a1\u00ddG,X/\u00071g\u0096!\u0014r\b*\u00e1\u00d8\u009a\u00cf\u00a5*s\u008d\u00a4\u00cd\u0093\u0016\u0085,H\u0092\"B\u00cdGE+'(Gxm2\u00ec\u00e5r\u0086\u00a9W\u00d9\u009b\u00c0\u0002s \u009b\u00b6Z\u00ca+\u00bc\u00b2\u00ab\u009c\u00d5\u00f9\u00dd\u00c342\u00d1\u000b\u00fa97J\u00feDL\u00eaY?\u00b67\u00db\u00d1\u0085\u0018\u0087\u00a6o\u0097\u008a&\u00ba\u0096Y5U\u00de\u00f3\u00bc\u00ecl\u00ba\u00cd5\u00f8nG\u0006\u0092\u0018)<\u001a^\u0004\u00e6\u00aa\u0085\u00eeT\"\u00d3\u00c7\u00e1\u00c0\u00903\u00bf7c\u00b4\u00d0\u008cZ \u00c3\u00fe\u00af\u00e0\u009d\u00a45fxF\u0091\u00d7\u00c8zi\u00d0\u0099\u00b9\u00b8`52\u00c4\u00e8\u00dd\u0089L\u001b\u0007\u00fe\u00fcD \u0098\u00bat\u0083\u00d3\u00ef\u0015/J\u00ae\u00b0_\u008b\u008e\u00fcx\f\u00fb\u000bt:6\u00acz\u00f4L\u0092t\u00f4;\u00b8\u00e4(;\u0014\u00b1\u0015\u00e4_)\u00ff\u00bc\u001a(\u00df\u00cc\u00c4\u008a\u00c2e-Jq7\u00c8Km\u0010\u00aeD\u00dd\u00f9\u00ccV\u00f9l\u001aQ\nHo\u0003M\u00182\u00ae\u00f4\u00be\u00db\u00c2N\u00e8\u00b8\u00c9|\u0003\u00e4\u00e2/\u00f4\u00c4\u00dd\u00e9\u00af\u00e5\u009a$e 3T\u0083R\u00f2\u00ba\u00db2I\u0018\u00c6\u00fa\u0000\u00e9\u0084\u00f7\u00e8\u001a\u008a\u00c9\u009a\u00f2\u00b3\u00bc\u00ae\u00bb\u00fc\u001d\u00d3\u009duY\u0018\u00c0/\u00c3\u00b1\u00bb\u00d9=\u008a\u0087\u001b\u00cb\u00d8c\u00ec\u00fd\u00b2\u00b3\u0088\u009a\u00909e\u001e\u0015\u0010\u00b0\u00c9\u0005\u009a\u001a(\u00dd;r\u0001]\u0018n\u00f6\u00a2M\u0010\u0092J\u00fc!\u00aa\u00aa\u0097i\u00c7|~n'\u00e2\u00a3U w\u009f\u00ad\u00f8\u00c2\u0086\u008c\u00ae\u000f\u00f5\u0003m\u0018I1Ong\u00e2\r\u0091\u0085B\u0014\u00b7)!\u0091K<\u0007f\u00103\u00bd\u00af\u00e1:/\u0087\u0012&\u00f0\u000e_A\u00d8U\u000b(\u0002\u0084I\u00c9'|\u009a\u00bai\b\u0018\u00ael7\u007fKM\"3:@\r1\u0093\u00d1<}\u00be\u00cf\u009eGL\u00c8\u0086\u00c1\u009e2K\f\u00d0(\u00ba\u0090\u00dc\u008a?x\n\u00ad~\u00e6.\u00fb\u00ee\u00ed[H\r\u00ef\u00d39\u00c1b\u0015\u0092r\u00fe\u00c5\u0080Z\u00bf\u00cb\u00bd\u00ea~a/\u00b4l<E8\u0002\u0019\u00e97\u00ddk\u00e4e\u009e\u00cc\u00924x\u0005\u00d6\u0099\u00db2\u00e4lx\u00ca\u00d6\u0095\u00f9\"\u0089\u000f<\u00e1\u00eck\u0007\u0090\u00f1\u00f1a,\u0092H\u00d0\u008d\t\u0018\u00ae\u0019_\u00ad@09/g{\u00a1\u00c5 \u00abr\u00a8\u0088\u0094V\u00ef`8B\u00973\u00d1\u00ba0*\u00c0\u00e7 E.\u001b$\u00c4X?%>\u00a1\u00a63\u00c78\u00c6,\u00da\u009dmH\u0002\u0018\u00aa\u00ce\u00e7#C\u00fa\u00fd\u00fa\u00ea\u00c9\u0088\u00dd\u00a5\u0097{D_\u0018\u0086\u00fb\u00a1\u00a9\u00b5k@0\b\u0012\u00d5Xy\u00e6\u00ddl\u00ba\u0094b}\u0006\u00a1\u0004v\u00f3\u0017(\u00fd\u00c4D\u0080\u00c6\u00ca\u00f8D\u00e8\u00e0\u00af;\u00afN\r\u00b4f\u00f3G\u001ewa$\u00a7\u00e10x\u0096I\u00d6[\u00b6\u000b\u008b\u0085\u00f6\t\u0089\u0012\u00e8\u00f4\u00be\u00a6z\u00d5\u009e\u00b9N\u00ef\u00aai\u00de\u0082\u0092\u00d11\b\u0097\u0019\u00c3X\u00d4\u00f9\u00a0S7\u0016m\u0010\u00e9\u0004\u00b1:\u00c4\u001b\u00aa\u00f8\u008c\u00f5\u0092\u00b3\u00b0\u001c}\u00ce\u0007:\u00c2E\u009bw\u00f75\u00a4\u00beO\u00b2f\u008b\u00bf\u00e9U-\u0092\u009e\u00abv%\u00d7\u008ee3\u0081\u00c1B\u001e\u00a8*N\u00b3\u009f\u00ef\u00c1\u00ed\f\u00c8\u0006\u00e0\u00fd\u000b\u00efO }\u00d5\u00e9e\u00b22\u0096\u0007\u00df\u00e2\u00d4\u00eb-a\u00deZX\u0099\u0015\bwj\\\u00bdr\u00a8fz\u00a34\u0092Y \u00b2\u0095\"\u0097\u0096\u0092Dp\u00c3\u00d9\u00f0n\u00a9#\u00a4\u00a7\u0007\u0092+c\u00e0B\u00e1\u0081&a\u001a\u0017g\u00db9\u00a70\u0007\u00b8\u00e2Y\b\u0083\u0093\u00ac\u0093j\u0089\u00102\"\u0087\u00fb\u00d4\u008a\u008f\u00a7@\u0083\u00a8S\u00d8t'\u0011jc\u007fD\u009dqY9\u00e6V6n\u0015\u00a9# u\u00e0\u00a4\u0098\u0018U\u00cd\u0093z\u00b7\u00bd\u008b\u00d1\u00c0\u0088\\Z\u00c2\bA\u00f8\u0087\f$\n\u00dc\u00ebe\u00bb D\u0095\u00a1\u008eI\u00db\u00fcK\u00bf}\u00a2y\u00dc|\u00b3t\u00883t\u00fc4\u0081\u00d9(\u00daD\u00a9\u00e63z\u00db\u00ecH\u009f\u00ff\u009f\u001d\u001e\u00c1\u00c4\u00adXoI\u0017\u0088\u009e.t\u00ccO\u001d\u0015\u0083\u00b1\u00eb\u00ab\u00be\u00c7RL\u00ab~3u<\u00c1\u00bdx\u00f8\u0084\u008e\u00edP\u008b\u00e9\u007fq\u00bd\u00df\u00999\u00d2\u009b\u0004\u00f9&\u001c\u00d0!\t\u0010\u00ea%]=&\u0012B|62\u00cf\u00ae\u008d \u00e9Z\u00e0I\u001a=&X\u00f5\u008d\u000e\u0013\u000e\u00fe[\u00b0\u00c8\u00d1\u00cc:k\u00f4/\u0091\u00ceEH\u00e8p\u00b4\u00b5\u00ef\u0018\u00db+\u008c\u0013h\u00ce\u00c5\u00f4\u00d2;\u00e0%\u0013,\u00a0\u00c2\u00db/\u00a2\u00bc\u00f0\u00d7\u0001<\u0018\u00d9\u00a7)\u0094\u00a9d\rR\u008d\u0099\u00e8\u001d\u00eb?\u00c3a\u0096MB\u00c16r\u00c9I(\u00e1\u00a4J\u00df\n\u00fa\u009be\u00d6\u00b9\u00fda\u000eE\u00be{\u00b2\u0010\u009b\u000e\u00cd\u00a2\u00e7B\u00e5\u00f5\u0085\u00e5\u0004\u00b6\u00e6tn}/\u00ba\u00831@\u00ec(\u0081\u00e2G\u00bf\u00d5I\u00c5=:zH\u00da\u009cZ\u0084a\u00e7\u0097b\u00d1N]\u0082t\u00a9\u00b0N\u001bK\u00d7\u00b1\u00b08\u008c\u008f\u0017\u00d7\u00fe\u00dfz\u0010\u0014\u00f7\u00afG\u0014\u0005\u001d\u00c7Wd\u00af\u00c1\u00eb\u00a8\u00f5\u00e6 K\u00b8\u00b6dX\u0089\u00ea\u00d9\u00b2YT\u00ad\u0090\u0080SG\u00aeX\u0089\u00d4p\u00e6=\u0095\u0094\u00c3\u00c9!\u0012\u0099\u00b5] \u00b3\u009f\u001dz0\u001a\u001a\u00cci\u00c9\u00e3\u00e5\u009e\u00ec\u00d7\u001e\u00d3\u0082\u00dcP`\u00fe\u00b2\u00f8\u0090G2\u0087\u00f3\u00e7w}\u0080U\u008d\u00fa\u0093\u00fd\u0018e\u00ee\u0081,*\u00c4\u00f6{\u00c15Gd\u00adj270D\u0002u&+e\u008b\u0082NAtc\u00fc\u009d5u\u00ed\u00c0\u00f1 !\u0097\u00a9/\u001a\u00cf'\u00e9\u00c1\u00c4\u0082\u00ab\u00ef=T\u009e\u001d*\u00c6b~\u008c\u00efqo\u0087\u00a2oA\u0002aL\u00bc\u0085\u00b3\u009c_\u00a3\u00bf\u00f9_\u00f1\u00c2k\u0006\u008e\u00c6\u00ec\u00edx~R5(\u0083C*\u0016\u00e7\u00ad\u00d5\u00ec\u00a5\u008b#\u00c8P\u0014QS0\u00a5\u009a\u00f5\u00c0\u00c9Gk5\u00e8\u00d2m5y`0\u0003CJ+\u00ade\u00fa\t\u0004\u009b\u00f4\u00ad,s\u00a3/\u00db\u00f6+\u00b3f\u00e6a\u00aaoN\u0098\u00fa\u00d9Y\u00b17\u00bcR\u000e\u00da\u00cd\u0098?\u00a7\u00bbF\u00f6\u00e9NA\u009b\u00ca\u0010|\u0004\u00b0\u008c2\u00fd\u00bey\n\u00d2h)\u0002F\u00f7Z\u0018\u0007\u0093b\u0016\u0099\u009f\u00be\u00ed\b\u0016\u001b\u00b4\u00d6\u00d0\u001d\u00d0\\o\u00d3\u00ef\u0082\u0014\u00e5*(\u008bU\u00f19d\u0099\u00cd\u0095\u00a8H7J\u00f4\u0083^\\o ^g\u00can_\u00ab\u0013?\u00ef\u00ee\u00b8\u00c7\u0007\u0099\u00c5\u0012\u0098;b\u00b9\u0097\u00ce\u0010\u0003C\u00c4\u0013\u00ea!\u00e7\u00dc\u00ad\u0081Z\t\u00e4\u00f9\u00e9((x@r\u0086\u00a2.8\u0095\u009b\u00c6^\u00f2\f\u00aa\u0004\u00fa\u00dc\u00ad/\u0004\t{Y\u00cdR\u0089eZ\u00c4)\u00d7\u0092h\u00d2\u00bc\u00e8\u0016\u00cb\u001a\u00cb \u00baC\u00a8~\u0089\u00af[\u00fb\u00da\u0010v\u00a4\u00b1\u00ca\u00ac9BL\u00e7\u0012\u00b37\u0000\u0014%\u0097\u00b1Jx`\t\u0011\u0010\u008a\u0093\u00a1\u0006\u0094C6\u00d9\u00ab{\u00d3\u00b3\u0000\u00eb\u00a92 \u000b\u00ce\u0011\u00d5\u00d2\u00beX\u00a50\u0002\u0005?\u00cf$\u0085:\u0088\u00a7\u00d9\u00f2\u0099R\u00a4\u00f7\u00ddYF\u00dcy/\u00ac\u00ec\u0018*h$\u0081k\u0010\u0005@\u008d\u00ac\u00ca\u00bfmp\n\u00ffp \u00ec\u00f0vl\u00bb\u00d5\u0010Hd`\u00ffy.G\u00a9\u00a2^T_\u00ad6\u00a4P(\u001eL:\u00d9\u00bc~=O\u001f\u0011pe}\u00efU}b4Z\u0098\u008e\u0002L\u0016\u0085\u000fw1\u0096\u00d2\u00af\u001f\u0005\u00dc\u0080z\u001f\u0095\u00c6s \u0016\u00cf<;\u0002@\u00cf\u00f7\u00dfM\u00b8\u0013\u00c5\u00e1\u008f\u00f9\u00c8\u0089\u009d\u0086\\h\u00a3\u009a\u0094\u00cc\u00b3\u00dbr\u00c6\r\u00f6\u0018,\u0087\u00b5O>E\u00d7\u00bf\u00d7\u00e0\u00dd:jY\u008ew:\u00be(\u00e3\u0085\u0095\u00dbW(\u00deE\u0086\u00cd\u00a1\u0082\u00a7\u00aa\u0081\u00a2\u00b9\u00bb\u00fbz\u0016T\u00e9*&V5tN\u0094UNp\b\u00c5=\u00cd\u00ba\u00d3\"n\u00fc\u00ebWW\u00a1 \u0018\u00c4g\u00fa\u0005\u00d7\u00ffA\u00b1`\u0098\u00e8\u001a\u008c\n]\u00bfq\u000fH\u00f5#\u00bf\u00f9\u00e9\u0083\u0093\u007f\u0004\u0002\u001d.".length();
                        var14_13 = 16;
                        var13_14 = -1;
lbl28:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_14;
                            EnumHolder136 = var15_11.substring(ReflectionUtil156, ReflectionUtil156 + var14_13);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl33:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = HandChams.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            var15_11 = "Burrow\t\u00aa\u00a5\u00b1\u00aa\u00e99v\u00fcH\u00a2hh\u00ba\u00b8\u00daO^P\u0086\u001e\u001a\u00cf\u00be\"c\u0085\u00dd\u00c3\u001f(4\u0015R(\u00d0\u00f2\u00928\u00acz'\n\u00ecF\u0091Ro\u00ec\u00bb\u001chim\u00c1a\u001d-D\u0001\u0098\u00dew\u00b8qs,\u00a2\u0095\u00cf\u000e";
                            var17_12 = "Burrow\t\u00aa\u00a5\u00b1\u00aa\u00e99v\u00fcH\u00a2hh\u00ba\u00b8\u00daO^P\u0086\u001e\u001a\u00cf\u00be\"c\u0085\u00dd\u00c3\u001f(4\u0015R(\u00d0\u00f2\u00928\u00acz'\n\u00ecF\u0091Ro\u00ec\u00bb\u001chim\u00c1a\u001d-D\u0001\u0098\u00dew\u00b8qs,\u00a2\u0095\u00cf\u000e".length();
                            var14_13 = 32;
                            var13_14 = -1;
lbl42:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_14;
                                EnumHolder136 = var15_11.substring(ReflectionUtil157, ReflectionUtil157 + var14_13);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl47:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = HandChams.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_15 = var11_7.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl59:
                        // 1 sources

                        ** continue;
                    }
                }
                HandChams.n = var18_9;
                HandChams.r = new String[73];
                HandChams.y = new HashMap<K, V>(13);
                var0_16 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_17 = 1; var1_17 < 8; ++var1_17) {
                    v10 = v10;
                    v10[var1_17] = (byte)(var20 << var1_17 * 8 >>> 56);
                }
                var0_16.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_18 = new long[29];
                var3_19 = 0;
                var4_20 = "\u0090\u00ca6\u000e6X\u0011b\u00da\t?\u00c6\u00a9\u0084\u00b7\u0084\u00d0\u001fi\u00cb\u00e9\u00a3\u000e\u0082\u001bn\u0007\u0098x\u0017&\u00e2p1j\u0014\u00c8\u0003\u008b]:Cc\u00fa\u00daX1\u007f\u00ea\u00af\u001a\u0084\u0003-\u00df\u00b4\u0085n\u009b1\"\u0095\u00c4\u00c7\u00af\u00dbA\u00c045\u000f)@\u00c6\u0005\u00f9>\u008c\u000f\u0080$\u00df\u00c5\u00eb\u009e\u00cc/\u0087\u00b4e?\u00f6@J\u00fa\u0099\u001f;\u0083}\u00c3a\u00fa\u00c6\u00cd\u00db\u00ff\u00d0`Vqw\u00da\u007fO!\u00e4p7\t\u0010\u000fF\u0086\u00f6:\u00d7\u00c5zrT&\u00beh\u0096\u00be:\u00b4\u008a\u00d8\u0093\u0081\u0000\u0010\u0087\u00cb\u009b\u008d\u00c3W\u00c4%)\u008c\u00e5Z|\u008cY\u00b73s[\u00d0\u0015\u00c3R\u0019\u00d3\u00ce?\f\u00da\u00de\u00dc)\u00ae\u00e8Z\u0011\u00bc\u00ae\t\u0083\u00a0\u00fd\u0017\u00feo\u0010\u00f0\u0098;\u00d9ga\u00de\u000e\u00cb\u00f0\u000e\u00af<@\u00e6\u00de\u00dc'#\u0083\u00a5[\u00b8\u00c8=t";
                var5_21 = "\u0090\u00ca6\u000e6X\u0011b\u00da\t?\u00c6\u00a9\u0084\u00b7\u0084\u00d0\u001fi\u00cb\u00e9\u00a3\u000e\u0082\u001bn\u0007\u0098x\u0017&\u00e2p1j\u0014\u00c8\u0003\u008b]:Cc\u00fa\u00daX1\u007f\u00ea\u00af\u001a\u0084\u0003-\u00df\u00b4\u0085n\u009b1\"\u0095\u00c4\u00c7\u00af\u00dbA\u00c045\u000f)@\u00c6\u0005\u00f9>\u008c\u000f\u0080$\u00df\u00c5\u00eb\u009e\u00cc/\u0087\u00b4e?\u00f6@J\u00fa\u0099\u001f;\u0083}\u00c3a\u00fa\u00c6\u00cd\u00db\u00ff\u00d0`Vqw\u00da\u007fO!\u00e4p7\t\u0010\u000fF\u0086\u00f6:\u00d7\u00c5zrT&\u00beh\u0096\u00be:\u00b4\u008a\u00d8\u0093\u0081\u0000\u0010\u0087\u00cb\u009b\u008d\u00c3W\u00c4%)\u008c\u00e5Z|\u008cY\u00b73s[\u00d0\u0015\u00c3R\u0019\u00d3\u00ce?\f\u00da\u00de\u00dc)\u00ae\u00e8Z\u0011\u00bc\u00ae\t\u0083\u00a0\u00fd\u0017\u00feo\u0010\u00f0\u0098;\u00d9ga\u00de\u000e\u00cb\u00f0\u000e\u00af<@\u00e6\u00de\u00dc'#\u0083\u00a5[\u00b8\u00c8=t".length();
                var2_22 = 0;
                while (true) {
                    var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
                    v11 = var6_18;
                    v12 = var3_19++;
                    v13 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl86:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_22 < var5_21) ** continue;
                    var4_20 = "\u0089$\u00b0l\u0096\u00ed\u00a9%\u008e\u00b5D.\u00f6\u00faz\u0013";
                    var5_21 = "\u0089$\u00b0l\u0096\u00ed\u00a9%\u008e\u00b5D.\u00f6\u00faz\u0013".length();
                    var2_22 = 0;
                    while (true) {
                        var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
                        v11 = var6_18;
                        v12 = var3_19++;
                        v13 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl99:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_22 < var5_21) ** continue;
                    break block21;
                    break;
                }
            }
            var8_24 = v13;
            var10_25 = var0_16.doFinal(new byte[]{(byte)(var8_24 >>> 56), (byte)(var8_24 >>> 48), (byte)(var8_24 >>> 40), (byte)(var8_24 >>> 32), (byte)(var8_24 >>> 24), (byte)(var8_24 >>> 16), (byte)(var8_24 >>> 8), (byte)var8_24});
            v15 = ((long)var10_25[0] & 255L) << 56 | ((long)var10_25[1] & 255L) << 48 | ((long)var10_25[WatermarkWidget] & 255L) << 40 | ((long)var10_25[3] & 255L) << 32 | ((long)var10_25[4] & 255L) << 24 | ((long)var10_25[5] & 255L) << 16 | ((long)var10_25[6] & 255L) << 8 | (long)var10_25[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl112:
                // 1 sources

                ** continue;
            }
        }
        HandChams.t = var6_18;
        HandChams.u = new Integer[29];
        1695011328190330346L ^ var20;
        var34_26 = new KProperty[17];
        1303227892146873008L ^ var20;
        1775484726761247371L ^ var20;
        var34_26[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "handsMode", "getHandsMode()Lsu/catlean/EnumHolder62;", 0));
        5232112595863544401L ^ var20;
        8822866475704105814L ^ var20;
        var34_26[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "handsColor", "getHandsColor()Ljava/awt/Color;", 0));
        7931256745452577211L ^ var20;
        7158332461023090497L ^ var20;
        var34_26[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "glass", "getGlass()Z", 0));
        8163251185170523321L ^ var20;
        2824137956812352911L ^ var20;
        var34_26[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "alpha", "getAlpha()F", 0));
        2448310576557743176L ^ var20;
        8782451307004343169L ^ var20;
        var34_26[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "borders", "getBorders()Z", 0));
        6107066860542901997L ^ var20;
        5323222179157210055L ^ var20;
        var34_26[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "radiusValue", "getRadiusValue()F", 0));
        7382655895448238247L ^ var20;
        261937858126858781L ^ var20;
        7160719826439611883L ^ var20;
        var34_26[6] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "distanceValue", "getDistanceValue()F", 0));
        2836601033686132807L ^ var20;
        7507485447337070368L ^ var20;
        9047601865732984603L ^ var20;
        var34_26[7] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "glowAlphaValue", "getGlowAlphaValue()F", 0));
        1598705221226502548L ^ var20;
        5803351572323677415L ^ var20;
        1352002106369092847L ^ var20;
        var34_26[8] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "lineWithValue", "getLineWithValue()F", 0));
        6933245528417804975L ^ var20;
        3636712966458178130L ^ var20;
        2148029524875572235L ^ var20;
        var34_26[9] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "colorModeValue", "getColorModeValue()Lsu/catlean/EnumHolder46;", 0));
        160633469627597735L ^ var20;
        1860473602071733657L ^ var20;
        8570822562655573291L ^ var20;
        var34_26[10] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "secondColor", "getSecondColor()Ljava/awt/Color;", 0));
        6291612781570195432L ^ var20;
        3165896937957543278L ^ var20;
        5023095959037901407L ^ var20;
        var34_26[11] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "glowQualityValue", "getGlowQualityValue()I", 0));
        9142017657338248003L ^ var20;
        6509794600361610130L ^ var20;
        127120566518106547L ^ var20;
        var34_26[12] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "glowRadiusValue", "getGlowRadiusValue()F", 0));
        1754045487852064925L ^ var20;
        6753296278976178172L ^ var20;
        6147606129721402519L ^ var20;
        var34_26[13] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "glowAlphaMultValue", "getGlowAlphaMultValue()F", 0));
        2703687415597850850L ^ var20;
        6292908341700532054L ^ var20;
        2705104530266203857L ^ var20;
        var34_26[14] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "fillAlphaMultValue", "getFillAlphaMultValue()F", 0));
        3744770811766288107L ^ var20;
        1664786970746609624L ^ var20;
        9159658221219560840L ^ var20;
        var34_26[15] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "saturation", "getSaturation()F", 0));
        7498710186173549506L ^ var20;
        3324715366237112609L ^ var20;
        1034383694126830130L ^ var20;
        var34_26[16] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HandChams.class, "brightness", "getBrightness()F", 0));
        HandChams.g = var34_26;
        HandChams.c = new HandChams(var24_2);
        7360704426834869006L ^ var20;
        9142017657338248003L ^ var20;
        HandChams.Y = SettingFactory.M((ModuleApi)HandChams.c, "mode", EnumHolder62.MIRROR, null, null, 12, null, var26_3);
        7433231538506310961L ^ var20;
        1898112728379338616L ^ var20;
        4196044568954050194L ^ var20;
        7261216388531180091L ^ var20;
        9142017657338248003L ^ var20;
        HandChams.z = SettingFactory.F(HandChams.c, "color", new Color(200, 200, 255), null, null, 12, var32_6, null);
        3696573180240645250L ^ var20;
        HandChams.W = SettingFactory.R(HandChams.c, "glass", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, x(), ()Ljava/lang/Boolean;)(), 4, var30_5, null);
        8715592763084802474L ^ var20;
        1598705221226502548L ^ var20;
        HandChams.T = SettingFactory.g(HandChams.c, "alpha", 0.2f, RangesKt.rangeTo(0.0f, WatermarkWidget.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, C(), ()Ljava/lang/Boolean;)(), 8, var28_4, null);
        5864968048766537759L ^ var20;
        HandChams.v = SettingFactory.R(HandChams.c, "border", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, L(), ()Ljava/lang/Boolean;)(), 4, var30_5, null);
        445617749285040483L ^ var20;
        1598705221226502548L ^ var20;
        HandChams.O = SettingFactory.g(HandChams.c, "radius", 6.0f, RangesKt.rangeTo(0.0f, 15.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, K(), ()Ljava/lang/Boolean;)(), 8, var28_4, null);
        1994662388562404223L ^ var20;
        1598705221226502548L ^ var20;
        HandChams.x = SettingFactory.g(HandChams.c, "distance", 1.3f, RangesKt.rangeTo(0.0f, 15.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Ljava/lang/Boolean;)(), 8, var28_4, null);
        239314381627121739L ^ var20;
        1598705221226502548L ^ var20;
        HandChams.q = SettingFactory.g(HandChams.c, "glow-alpha", 1.7f, RangesKt.rangeTo(1.0f, 5.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Q(), ()Ljava/lang/Boolean;)(), 8, var28_4, null);
        7519450889289452252L ^ var20;
        1598705221226502548L ^ var20;
        HandChams.e = SettingFactory.g(HandChams.c, "line-width", 4.0f, RangesKt.rangeTo(1.0f, 4.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, M(), ()Ljava/lang/Boolean;)(), 8, var28_4, null);
        421603748255085860L ^ var20;
        HandChams.f = SettingFactory.M((ModuleApi)HandChams.c, "color-mode", EnumHolder46.RGB, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, h(), ()Ljava/lang/Boolean;)(), 4, null, var26_3);
        5841462385577829136L ^ var20;
        4196044568954050194L ^ var20;
        4196044568954050194L ^ var20;
        6747405148631609180L ^ var20;
        HandChams.R = SettingFactory.F(HandChams.c, "second-color", new Color(200, 200, 255), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f(), ()Ljava/lang/Boolean;)(), 4, var32_6, null);
        4898630369411639555L ^ var20;
        1598705221226502548L ^ var20;
        HandChams.C = SettingFactory.o(HandChams.c, "glow-quality", WatermarkWidget, new IntRange(1, 4), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), 8, null);
        7670560423300659835L ^ var20;
        1598705221226502548L ^ var20;
        HandChams.o = SettingFactory.g(HandChams.c, "glow-radius", 4.0f, RangesKt.rangeTo(1.0f, 16.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, S(), ()Ljava/lang/Boolean;)(), 8, var28_4, null);
        5809441197827732508L ^ var20;
        1598705221226502548L ^ var20;
        HandChams.d = SettingFactory.g(HandChams.c, "glow-alpha-multiplier", WatermarkWidget.0f, RangesKt.rangeTo(0.0f, 4.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, p(), ()Ljava/lang/Boolean;)(), 8, var28_4, null);
        753733949386832036L ^ var20;
        1598705221226502548L ^ var20;
        HandChams.m = SettingFactory.g(HandChams.c, "fill-alpha-multiplier", 0.6f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, k(), ()Ljava/lang/Boolean;)(), 8, var28_4, null);
        8879050450481046924L ^ var20;
        1598705221226502548L ^ var20;
        HandChams.k = SettingFactory.g(HandChams.c, "saturation", 0.7f, RangesKt.rangeTo(0.0f, 5.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, e(), ()Ljava/lang/Boolean;)(), 8, var28_4, null);
        187167148140135605L ^ var20;
        1598705221226502548L ^ var20;
        HandChams.K = SettingFactory.g(HandChams.c, "brightness", WatermarkWidget.0f, RangesKt.rangeTo(0.0f, 45.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, H(), ()Ljava/lang/Boolean;)(), 8, var28_4, null);
        7498710186173549506L ^ var20;
        HandChams.V = new float[16];
        HandChams.U = -1;
    }

    public static void p(int n10) {
        M = n10;
    }

    public static int y() {
        return M;
    }

    public static int i() {
        int n10 = HandChams.y();
        try {
            if (n10 == 0) {
                return 26;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw HandChams.a(numberFormatException);
        }
        return 0;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x380;
        if (r[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])s.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    s.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/HandChams", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = n[n11].getBytes("ISO-8859-1");
            HandChams.r[n11] = HandChams.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return r[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = HandChams.a(n10, l10);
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
            throw new RuntimeException("su/catlean/HandChams" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x9D1;
        if (u[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = t[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])y.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    y.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/HandChams", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            HandChams.u[n11] = n12;
        }
        return u[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = HandChams.b(n10, l10);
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
            throw new RuntimeException("su/catlean/HandChams" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HandChams.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HandChams.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

