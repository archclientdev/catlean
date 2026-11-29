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

import com.google.common.collect.Lists;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil04;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.ReflectionUtil34;
import su.catlean.MatrixUtil;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil69;
import su.catlean.MovementEngine;
import su.catlean.PolygonRenderPass;
import su.catlean.RotationUtil;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Criticals;
import su.catlean.Aura;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.EnumHolder105;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.EnumHolder111;
import su.catlean.Mc;
import su.catlean.ShaderManager;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class HitFx
extends ModuleBase {
    @NotNull
    public static final HitFx A;
    static final KProperty[] m;
    @NotNull
    private static final BooleanSetting V;
    @NotNull
    private static final BooleanSetting R;
    @NotNull
    private static final LambdaFn41 s;
    @NotNull
    private static final LambdaFn33 w;
    @NotNull
    private static final LambdaFn29 W;
    @NotNull
    private static final LambdaFn29 c;
    @NotNull
    private static final LambdaFn33 B;
    @NotNull
    private static final LambdaFn33 r;
    @NotNull
    private static final LambdaFn33 J;
    @NotNull
    private static final List T;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private HitFx(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x13086BFAE86CL;
        long cfr_ignored_0 = 0x5E6ECE5A7CC65803L ^ l10;
        super(l11, "hit-fx", CategoryRegistry.g(), null, 4, null);
    }

    private final boolean S(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7A2BB4895DF5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)V.k((short)n10, this, m[0], (short)n11, n12);
    }

    private final void O(int n10, boolean bl2, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x1789FC8FDC91L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        V.P(this, n12, m[0], (short)n13, bl2, (short)n14);
    }

    private final boolean d(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ b;
        long l12 = l11 ^ 0x4906FC5743DAL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)R.k((short)n10, this, m[1], (short)n11, n12);
    }

    private final void s(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xDFB65E2CB8FL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        R.P(this, n10, m[1], (short)n11, bl2, (short)n12);
    }

    private final EnumHolder111 f(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x19A227E85926L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder111)((Object)s.k((short)n10, this, m[WatermarkWidget], (short)n11, n12));
    }

    private final void k(EnumHolder111 rq2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x186E7E5AB927L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        s.P(this, n10, m[WatermarkWidget], (short)n11, (Object)rq2, (short)n12);
    }

    private final float i(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x394004DA5863L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)w.k((short)n10, this, m[3], (short)n11, n12)).floatValue();
    }

    private final void f(long l10, float f10) {
        long l11 = (l10 = b ^ l10) ^ 0x18690E627F4FL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        w.P(this, n10, m[3], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final int p(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x19306C317B5AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)W.k((short)n10, this, m[4], (short)n11, n12)).intValue();
    }

    private final void H(long l10, int n10) {
        long l11 = (l10 = b ^ l10) ^ 0x3E8992219C13L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        W.P(this, n11, m[4], (short)n12, n10, (short)n13);
    }

    private final int t(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xED8099BB1E6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)c.k((short)n10, this, m[5], (short)n11, n12)).intValue();
    }

    private final void F(char c10, int n10, short s10, int n11) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n11 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x47A730782E75L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        c.P(this, n12, m[5], (short)n13, n10, (short)n14);
    }

    private final float G(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x52D188CABC64L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)B.k((short)n10, this, m[HitFx.c("n", (int)24910, (long)(0x3450BA8CBB8E9F6DL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void W(long l10, float f10) {
        long l11 = (l10 = b ^ l10) ^ 0x34908E20870BL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        B.P(this, n10, m[HitFx.c("n", (int)28534, (long)(0x515CA0C5FC749A28L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float P(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x65CDD314B66FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)r.k((short)n10, this, m[HitFx.c("n", (int)22529, (long)(0x661D9956532A2C22L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void J(long l10, float f10) {
        long l11 = (l10 = b ^ l10) ^ 0x7558DA285627L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        r.P(this, n10, m[HitFx.c("n", (int)10296, (long)(0x3319C903FA488C45L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xDE89529C2FFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x66DCD0AC58C62FD7L ^ l10;
        return ((Number)J.k((short)n10, this, m[8], (short)n11, n12)).floatValue();
    }

    private final void Y(int n10, char c10, short s10, float f10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0xE907B1C743FL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        J.P(this, n11, m[HitFx.c("n", (int)22005, (long)(0x36148A902FCB5392L ^ l10))], (short)n12, Float.valueOf(f10), (short)n13);
    }

    @Flow
    private final void u(SendPacket sendPacket) {
        long l10 = b ^ 0x6048D5CE6101L;
        long l11 = l10 ^ 0x398171B4BC2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        Mc.H((short)n10, (short)n11, n12).executeSync(() -> HitFx.E(sendPacket));
    }

    @Flow
    private final void E(Render3DEvent render3DEvent) {
        long l10;
        long l11 = l10 = b ^ 0x43F6CC348EC7L;
        long l12 = l11 ^ 0x58E18B74E97AL;
        long l13 = l11 ^ 0x39CEE92C04D4L;
        long l14 = l11 ^ 0x7E0C78654548L;
        long l15 = l11 ^ 0x20260EE1A404L;
        int n10 = (int)(l15 >>> 48);
        int n11 = (int)(l15 << 16 >>> 48);
        int n12 = (int)(l15 << 32 >>> 32);
        long l16 = l11 ^ 0x42BF2602388FL;
        long l17 = l11 ^ 0x458B8569D7F2L;
        ArrayList arrayList = Lists.newArrayList((Iterable)T);
        long cfr_ignored_0 = 0xEF8676198A23E0EL ^ l10;
        Intrinsics.checkNotNullExpressionValue(arrayList, "newArrayList(...)");
        ArrayList arrayList2 = arrayList;
        VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
        long cfr_ignoredFixall = 0x239C8F2EEF0D989AL ^ l10;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, "POSITION_TEX_COLOR");
        PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, arrayList2.size() * WatermarkWidget, false, 4, l13, null);
        String string = "[Lsu.catlean.ModuleBase;@68565bc7";
        Iterable iterable = arrayList2;
        boolean bl2 = false;
        for (Object t10 : iterable) {
            ReflectionUtil34 d92 = (ReflectionUtil34)t10;
            boolean bl3 = false;
            long cfr_ignored_2 = 0x3614CFF49442B3B7L ^ l10;
            int n13 = RangesKt.coerceIn((int)((float)d92.U().D() / 40.0f), 0, 8);
            float f10 = (EnumHolder105.SMOKE.n() - EnumHolder105.SMOKE.Z()) / 3.0f;
            float f11 = (EnumHolder105.SMOKE.k() - EnumHolder105.SMOKE.q()) / 3.0f;
            float f12 = EnumHolder105.SMOKE.Z() + (float)(n13 % 3) * f10;
            float f13 = EnumHolder105.SMOKE.q() + (float)(n13 / 3) * f11;
            float f14 = (float)d92.U().D() / 450.0f;
            try {
                long cfr_ignored_3 = 0x2E9F200E060E5EF2L ^ l10;
                long cfr_ignored_4 = 0x36CC7F30379E004L ^ l10;
                ProjectionUtil.b(ProjectionUtil.A, ReflectionUtil04.o(), d92.h(), d92.V(), d92.E(), 0.0f, 1.0f + f14, RenderUtil.E.e(l14, ColorPalette.I.Z(l16, 10), 1.0f), false, ib2, f12, l12, f13, f12 + f10, f13 + f11, true, 128, null);
                if (string != null && string != null) continue;
                break;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        GpuTextureView gpuTextureView = Mc.H((short)n10, (short)n11, n12).getTextureManager().getTexture(ReflectionUtil04.o()).getGlTextureView();
        long cfr_ignored_5 = 0x27199A8AD311A70L ^ l10;
        Intrinsics.checkNotNullExpressionValue(gpuTextureView, "getTextureView(...)");
        iterable = gpuTextureView;
        RenderPipeline renderPipeline = ShaderManager.S.t();
        Framebuffer framebuffer = Mc.H((short)n10, (short)n11, n12).getFramebuffer();
        long cfr_ignored_6 = 0x3770231D13CA954EL ^ l10;
        Intrinsics.checkNotNullExpressionValue(framebuffer, "getMainRenderTarget(...)");
        long cfr_ignored_7 = 0x122B7CA936B62B05L ^ l10;
        long cfr_ignored_8 = 0x770089376FB9FBE3L ^ l10;
        PolygonRenderPass.j(ib2, renderPipeline, framebuffer, l17, null, render3DEvent.getStack().peek().getPositionMatrix(), null, MapsKt.mapOf(TuplesKt.AutoArmor("Sampler0", iterable)), 20, null);
        T.removeIf(arg_0 -> HitFx.B(HitFx::i, arg_0));
    }

    private static final boolean H() {
        long l10 = b ^ 0x4209440289BFL;
        long l11 = l10 ^ 0x39FF956338B8L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        return A.d(l12, (byte)n10);
    }

    private static final boolean R() {
        long l10 = b ^ 0xAF8800A7E90L;
        long l11 = l10 ^ 0x710E516BCF97L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        return A.d(l12, (byte)n10);
    }

    private static final boolean W() {
        long l10 = b ^ 0x62A6C7BC0D87L;
        long l11 = l10 ^ 0x195016DDBC80L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        return A.d(l12, (byte)n10);
    }

    private static final boolean A() {
        long l10 = b ^ 0x78FDE970644EL;
        long l11 = l10 ^ 0x30B3811D549L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        return A.d(l12, (byte)n10);
    }

    private static final boolean V() {
        long l10 = b ^ 0x76CD437B63F7L;
        long l11 = l10 ^ 0xD3B921AD2F0L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        return A.d(l12, (byte)n10);
    }

    private static final boolean M() {
        long l10 = b ^ 0x46D5067A0537L;
        long l11 = l10 ^ 0x3D23D71BB430L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        return A.d(l12, (byte)n10);
    }

    private static final boolean J() {
        long l10 = b ^ 0x6EFB55566947L;
        long l11 = l10 ^ 0x150D8437D840L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        return A.d(l12, (byte)n10);
    }

    private static final void E(SendPacket sendPacket) {
        block35: {
            int n10;
            Vec3d vec3d;
            String string;
            int n11;
            int n12;
            int n13;
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            long l15;
            long l16;
            long l17;
            block48: {
                long l18;
                block46: {
                    int n14;
                    long l19;
                    block47: {
                        Vec3d vec3d2;
                        Box box;
                        long l20;
                        long l21;
                        long l22;
                        long l23;
                        block41: {
                            block42: {
                                Vec3d vec3d3;
                                block44: {
                                    block45: {
                                        long l24;
                                        block43: {
                                            Vec3d vec3d4;
                                            long l25;
                                            long l26;
                                            long l27;
                                            block37: {
                                                block39: {
                                                    Box box2;
                                                    block40: {
                                                        Entity entity;
                                                        block38: {
                                                            block36: {
                                                                long l28 = l17 = b ^ 0x49ECE079678EL;
                                                                l23 = l28 ^ 0x13779C6C8A6L;
                                                                l16 = l28 ^ 0x62BEEAA7CC75L;
                                                                l15 = l28 ^ 0x76F4586657ACL;
                                                                l14 = l28 ^ 0x622CA17EEE09L;
                                                                long l29 = l28 ^ 0x321A3118D689L;
                                                                l19 = l29 >>> 8;
                                                                n14 = (int)(l29 << 56 >>> 56);
                                                                l27 = l28 ^ 0x6FC7F3529E09L;
                                                                l13 = l28 ^ 0x425CC995CD30L;
                                                                l26 = l28 ^ 0x1B35E3D6F56CL;
                                                                l22 = l28 ^ 0x284D6D19415L;
                                                                l18 = l28 ^ 0x75C4C4D424B5L;
                                                                l12 = l28 ^ 0x29CD45852937L;
                                                                long l30 = l28 ^ 0x32FA29DFC19AL;
                                                                l25 = l28 ^ 0x52C9A82A9359L;
                                                                l11 = l28 ^ 0x3E29F2359E4FL;
                                                                l24 = l28 ^ 0x4A339ED55EE6L;
                                                                l10 = l28 ^ 0x1ED11E5B233CL;
                                                                long l31 = l28 ^ 0x6E89AEEF36FL;
                                                                n13 = (int)(l31 >>> 48);
                                                                n12 = (int)(l31 << 16 >>> 48);
                                                                n11 = (int)(l31 << 32 >>> 32);
                                                                l21 = l28 ^ 0xC75A5E054L;
                                                                l20 = l28 ^ 0x2826B5823C49L;
                                                                string = "[Lsu.catlean.ModuleBase;@68565bc7";
                                                                try {
                                                                    if (!(sendPacket.getPacket() instanceof PlayerInteractEntityC2SPacket)) break block35;
                                                                    if (Criticals.B.p(l30, (PlayerInteractEntityC2SPacket)sendPacket.getPacket()) != PlayerInteractEntityC2SPacket.InteractType.ATTACK) break block35;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                vec3d = null;
                                                                try {
                                                                    try {
                                                                        if (string == null) break block36;
                                                                        vec3d4 = MovementEngine.v.A(MovementEngine.v.V(l21), l26, MovementEngine.v.C(l20), Aura.B.ho(l25));
                                                                        if (vec3d4 != null) break block37;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            Entity entity2 = Criticals.B.n((PlayerInteractEntityC2SPacket)sendPacket.getPacket(), l24);
                                                            try {
                                                                entity = entity2;
                                                                if (string == null) break block38;
                                                                if (entity == null) break block39;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            entity = entity2;
                                                        }
                                                        box = entity.getBoundingBox();
                                                        try {
                                                            box2 = box;
                                                            if (string == null) break block40;
                                                            if (box2 == null) break block39;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        box2 = box;
                                                    }
                                                    vec3d4 = box2.getCenter();
                                                    break block37;
                                                }
                                                vec3d4 = null;
                                            }
                                            vec3d = vec3d4;
                                            try {
                                                vec3d2 = vec3d;
                                                if (string == null) break block41;
                                                if (vec3d2 != null) break block42;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            Rotation qq2 = InputManager.x(InputManager.Z, false, 1, l27, null);
                                            try {
                                                try {
                                                    if (string == null) break block43;
                                                    vec3d3 = MovementEngine.v.A(qq2.M(), l26, qq2.C(), Aura.B.ho(l25));
                                                    if (vec3d3 != null) break block44;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (string == null) break block45;
                                                        vec3d3 = Criticals.B.n((PlayerInteractEntityC2SPacket)sendPacket.getPacket(), l24);
                                                        if (vec3d3 == null) break block45;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if ((vec3d3 = vec3d3.getBoundingBox()) == null) break block45;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                vec3d3 = vec3d3.getCenter();
                                                if (string != null) break block44;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    vec3d3 = null;
                                }
                                vec3d = vec3d3;
                            }
                            vec3d2 = vec3d;
                        }
                        if (vec3d2 == null) break block35;
                        box = vec3d2;
                        boolean bl2 = false;
                        try {
                            try {
                                n10 = A.S(l23);
                                if (string == null) break block46;
                                if (n10 == 0) break block47;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            T.add(new ReflectionUtil34(vec3d, -MovementEngine.v.V(l21), MovementEngine.v.C(l20), new ReflectionUtil84(), l22));
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = A.d(l19, (byte)n14);
                }
                try {
                    try {
                        if (string == null) break block48;
                        if (n10 == 0) break block35;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = A.t(l18);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            int n15 = n10;
            int n16 = 0;
            while (n16 < n15) {
                int n17 = n16++;
                boolean bl3 = false;
                try {
                    long cfr_ignored_0 = 0x543435E4987F3EC4L ^ l17;
                    RotationUtil.l.y(new MatrixUtil(A.f(l16).A(), vec3d, (float)(Math.random() * (double)50.0f), A.i(l13), l11, A.p(l14), new Vec3d((double)ReflectionUtil69.Y(-A.P(l10), (short)n13, A.P(l10), false, (char)n12, 4, n11, null), (double)ReflectionUtil69.Y(-A.L(l15), (short)n13, A.L(l15), false, (char)n12, 4, n11, null), (double)ReflectionUtil69.Y(-A.P(l10), (short)n13, A.P(l10), false, (char)n12, 4, n11, null)), null, A.G(l12), 0.0f, false, 832, null));
                    if (string != null && string != null) continue;
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
        }
    }

    private static final boolean i(ReflectionUtil34 d92) {
        long l10 = b ^ 0x5D5CCBE93CDBL;
        long l11 = l10 ^ 0x72EAC71BD329L;
        long cfr_ignored_0 = 0x44070A0F5F150BB4L ^ l10;
        Intrinsics.checkNotNullParameter(d92, "it");
        long cfr_ignoredFixall = 0x716BB422E6F6387CL ^ l10;
        return d92.U().C(360, l11);
    }

    private static final boolean B(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        HitFx.b = KeyCombiner.a(-6013385386798028267L, 6263370531500656749L, MethodHandles.lookup().lookupClass()).a(123734059862626L);
                        EnumHolder135 = var20 = HitFx.b ^ 136178623467211L;
                        var22Fixall = EnumHolder135 ^ 39412355315895L;
                        var24_2 = EnumHolder135 ^ 60002768548226L;
                        var26_3 = EnumHolder135 ^ 88662805809766L;
                        var28_4 = EnumHolder135 ^ 5087426754161L;
                        var30_5 = EnumHolder135 ^ 68226856762843L;
                        HitFx.f = new HashMap<K, V>(13);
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
                        var18_8 = new String[34];
                        var16_9 = 0;
                        var15_10 = "\u00ff\u001d\u008d\u00e5\u00e9\u00e5:&3\u009a\nI\u008a\u00cf\u0011G\u00a5U\u00d6Gls\u0096\\\u001c\u009f\u0095\u00dc4\u00d4|\u009f\u0010\u008biL\u00a0*\u00ff\u00b7\u00d2b\u001e\u00bbY\u00c6\u00b9\u00d4\u00a9 \u0013\f\u0098\u0013\u00c0qK\u00bc}F\u0088\u00de\u00ef\u009d\u00ca\u0093\u001f7x\u00f6ly\u0094\u00cd1\u0082\u0013\u0012y\u009dt\u00e6 \u00fcu\u00ca\u0084n\u00bb\u00ad\u001ch\u00b8A\u00b6\u00d2\"\u0011\u00f4\u0088\u00db\u008c\u00aat\u00de\u00fcj#%\u007fR\u0007u\u0017\u0096\u0018\u001aw\u00b2jg\u00ecg\"\u001eh\u0082\u00a9\u00fb\u0085\u00e3\u00cf\u0016]\u00a9\u00d8\u00c7\u00bdj_\u0010K\u008b\u00ed \u00ce\u008d\u00ad%\u00d3\u000b2\u00b5\u00df\u00a2\u001aJ\u0010\u009a9&\u00ae\u00cd\u00c0\u000e\u00dc\u0099\u00ff\u001c]!\u00b0U\u00c0\u0018.\u00a1pN\u0091\u0015M\u00b8\u0090\u00f6x\u008f3\u00d6\u00d4\u00e5t\u00dde\u00bb\u0080^\u008d\u008c\u0010\u00e0\u0018\u0019\b\u00be\u00f4$(\u00b5\u0085{\tM\b\u00bb\u00e2 \u00da\u00e4h\u00eek\u007f\u00b1z8f\u00effz}\u00b0\u00d5 \u00f6\u00a8\u00a2\u00a0\u00d9Z\u0090\u00b1_*i>G\u00ae\u0016\u0010\u00d1oa\u0088Hf\u00e6'6\u00ec\u00e3\u009b-\u00ab0^(>\u009a\u009c\u001bC\u0089\u00da$\u0081\u00aaF\u00d3\u0004\u00c2\u00ec\u00cc\u0087p\u00c8\u00c6k\u00be\u00b7\u009e6/xaU@\u00ed#\u00d8Q\u0018e\u00f1Fe\u00b9\u0018\u00daN\u00a1\u0086\u001f&j\u00ef\u00a1\u0092\"\u00fdz\u0005\u00b7\u00e6\u009c\u00f5\u0086<KD\u00c7u 7$\u00b7\u000e\u00fb\u00e8\u00aa\u001a\u0016\u00dc\u00f4\u00dc\u00d3C\u001c\u001e\u00199\u00f4\u001a\u00a4L\u00f2cq\u00a4Z%~\u00de1%\u0018\u00a2H\u000f\u0014n\u00e2K\u00bdDJ(\u0090\u0095x.\u001a]Rc\u00b5\u00fd\"\u00e6\u00f3 \u00c1\u00d4B\u00c8X\u00e55s\u00f6\u00b5\u00cfL\u00bfk|k&\u00a4\u00da\u0010\u00d55(5\u00e9 \rG3y{\u00b1\u0010\u00fe\u008cr\u0090~\u00960\u0094\u0085\u00af\u009eK\u00c0K\u00b9\u001a(\u00c6\u00d6\u00f0\u008c*s\u00cf\u00a9\u00e8\u00fe\u0002cf\u00e4\u0099(_dX\u0097?\\\r\u0014\u0007Z\u00edi\u0014\u001dnA\u001b\u00a4!B1\u00d5\u00f5y\u0010\u0010\u0016\u00bbP\u001d\u00f3\u0086\u000f'V/1$4'\u0083(\u00d5\\\u00f7\u00c3=3\u00fbfw\u001f\u0086\u00cc0\u00e3\u0016[\u00da\u0083\u0080\u00b1\u00a5\u001b@\u00a6L&\u00a8c\u00ff{\u001e\u007f\u0016\u00de7\u0015\u00b65\u00b9\u00d9\u0018\u00f3\u0082\u00ce#=\u00c7G\u008a\u00b9\u0080\u00ac1\u008b\u0091y\u009a\u0011{\u001d\u00c1=F\u00da7\u0010O-\u0007\u00b9g\u0018Rj<\u00cbU\u0002P\u00ee,\u00e0 h\u00a6^\u0084\u00de$\u00eb\u00cb\u00f2[\u00d8\u00bb\u00f9\u00fe\u00ca1\u0088{\u00cd%;\u00db\u00ad\nB\u00d9\u00e1\u008fIyKI \u0094\u00fe\u000fl\u008b\u000e\u0016l\u00f6\u0092n\u00d2b\u0085\u0007o\u0090l\u00f8\u00a1\u0013a\u00140\u000b\u00ab\u00f7\r\u00cf\u00dc\u0080\u00dc T\u008de\u00b1X\u00b4\u0097pC\u0088z\u00beRs\u00ff\u00b3G\u000fs\u0080sZ\u00bc\u00f4\u0089\u00b1yd>\u001a\u00c5\u00b3\u0010A\u001e\u00c4\u00ec(\u000b\u00ef\u0003\u00c3\u001a-\u00b0B\u00a1\u0092\u00fc\u0010D[\u00bc\u00ab\u00f6\u00a6\u00be\u0093*]`\u00eeMi%\u00f7(\u00f8\u00e7o\u00f3\u00ad\u00b9\u0096\u001b`\u00f4\u00ca\u00fd\u00adr;?8\u00b1f\u00b2<]Xm\u00b7)KLE\u00fe\u00e9\u00dc\u009aM48\b0\u00bd\u00930?\u00eb\u00f7.}en\u00a4+\u00e0\u000ej\u00e39\u00dc)7as\u00d2\u0094\u0011@H\u0018\u0097\u00ba\u001eP\u00fa\u00855Z\u00f3u{\u00ec\"\u00b38\u00af\u00a3\u0003\u008d\u00ccy\u00fc\u0016(o\u00bf\u00af\u00ac\u00f09Q\u00dd<Vz\u001ePO\u008c\u0001\u00f4\u00a8\u0087\u00fd\u0015\u00a3\u00daL\u00ce}\u00ebH4F\u00b4\u00eaaI\rZ1r\u001b~ Hh\u00e0_\n\u0012\u00edkX\u0096\u00df\u00fe@\b\u0096\u0000\u00c3Ki\u00d5\u00f9/\u00c8W\u00bc\u00f9'\u00e2\u000f9\u0094\u00ca8\u0013\u001d\u00bc\u00de\u00f9\u00b7\u0095\u00a0\u00c5\u00a3a\u00e1DY\u00ae\u00dd\u00a5{\u00d9l\\\u00b3\u008eL\u0002\u0004\u008dDW\u00f2t\u00eb\u001e0\u0012\u00b6 \u00f1\u00071\u00b3\u0095\u001dR\u0096~\u00c5p1\u00c4\t\u009c\u0087\u00d1z*";
                        var17_11 = "\u00ff\u001d\u008d\u00e5\u00e9\u00e5:&3\u009a\nI\u008a\u00cf\u0011G\u00a5U\u00d6Gls\u0096\\\u001c\u009f\u0095\u00dc4\u00d4|\u009f\u0010\u008biL\u00a0*\u00ff\u00b7\u00d2b\u001e\u00bbY\u00c6\u00b9\u00d4\u00a9 \u0013\f\u0098\u0013\u00c0qK\u00bc}F\u0088\u00de\u00ef\u009d\u00ca\u0093\u001f7x\u00f6ly\u0094\u00cd1\u0082\u0013\u0012y\u009dt\u00e6 \u00fcu\u00ca\u0084n\u00bb\u00ad\u001ch\u00b8A\u00b6\u00d2\"\u0011\u00f4\u0088\u00db\u008c\u00aat\u00de\u00fcj#%\u007fR\u0007u\u0017\u0096\u0018\u001aw\u00b2jg\u00ecg\"\u001eh\u0082\u00a9\u00fb\u0085\u00e3\u00cf\u0016]\u00a9\u00d8\u00c7\u00bdj_\u0010K\u008b\u00ed \u00ce\u008d\u00ad%\u00d3\u000b2\u00b5\u00df\u00a2\u001aJ\u0010\u009a9&\u00ae\u00cd\u00c0\u000e\u00dc\u0099\u00ff\u001c]!\u00b0U\u00c0\u0018.\u00a1pN\u0091\u0015M\u00b8\u0090\u00f6x\u008f3\u00d6\u00d4\u00e5t\u00dde\u00bb\u0080^\u008d\u008c\u0010\u00e0\u0018\u0019\b\u00be\u00f4$(\u00b5\u0085{\tM\b\u00bb\u00e2 \u00da\u00e4h\u00eek\u007f\u00b1z8f\u00effz}\u00b0\u00d5 \u00f6\u00a8\u00a2\u00a0\u00d9Z\u0090\u00b1_*i>G\u00ae\u0016\u0010\u00d1oa\u0088Hf\u00e6'6\u00ec\u00e3\u009b-\u00ab0^(>\u009a\u009c\u001bC\u0089\u00da$\u0081\u00aaF\u00d3\u0004\u00c2\u00ec\u00cc\u0087p\u00c8\u00c6k\u00be\u00b7\u009e6/xaU@\u00ed#\u00d8Q\u0018e\u00f1Fe\u00b9\u0018\u00daN\u00a1\u0086\u001f&j\u00ef\u00a1\u0092\"\u00fdz\u0005\u00b7\u00e6\u009c\u00f5\u0086<KD\u00c7u 7$\u00b7\u000e\u00fb\u00e8\u00aa\u001a\u0016\u00dc\u00f4\u00dc\u00d3C\u001c\u001e\u00199\u00f4\u001a\u00a4L\u00f2cq\u00a4Z%~\u00de1%\u0018\u00a2H\u000f\u0014n\u00e2K\u00bdDJ(\u0090\u0095x.\u001a]Rc\u00b5\u00fd\"\u00e6\u00f3 \u00c1\u00d4B\u00c8X\u00e55s\u00f6\u00b5\u00cfL\u00bfk|k&\u00a4\u00da\u0010\u00d55(5\u00e9 \rG3y{\u00b1\u0010\u00fe\u008cr\u0090~\u00960\u0094\u0085\u00af\u009eK\u00c0K\u00b9\u001a(\u00c6\u00d6\u00f0\u008c*s\u00cf\u00a9\u00e8\u00fe\u0002cf\u00e4\u0099(_dX\u0097?\\\r\u0014\u0007Z\u00edi\u0014\u001dnA\u001b\u00a4!B1\u00d5\u00f5y\u0010\u0010\u0016\u00bbP\u001d\u00f3\u0086\u000f'V/1$4'\u0083(\u00d5\\\u00f7\u00c3=3\u00fbfw\u001f\u0086\u00cc0\u00e3\u0016[\u00da\u0083\u0080\u00b1\u00a5\u001b@\u00a6L&\u00a8c\u00ff{\u001e\u007f\u0016\u00de7\u0015\u00b65\u00b9\u00d9\u0018\u00f3\u0082\u00ce#=\u00c7G\u008a\u00b9\u0080\u00ac1\u008b\u0091y\u009a\u0011{\u001d\u00c1=F\u00da7\u0010O-\u0007\u00b9g\u0018Rj<\u00cbU\u0002P\u00ee,\u00e0 h\u00a6^\u0084\u00de$\u00eb\u00cb\u00f2[\u00d8\u00bb\u00f9\u00fe\u00ca1\u0088{\u00cd%;\u00db\u00ad\nB\u00d9\u00e1\u008fIyKI \u0094\u00fe\u000fl\u008b\u000e\u0016l\u00f6\u0092n\u00d2b\u0085\u0007o\u0090l\u00f8\u00a1\u0013a\u00140\u000b\u00ab\u00f7\r\u00cf\u00dc\u0080\u00dc T\u008de\u00b1X\u00b4\u0097pC\u0088z\u00beRs\u00ff\u00b3G\u000fs\u0080sZ\u00bc\u00f4\u0089\u00b1yd>\u001a\u00c5\u00b3\u0010A\u001e\u00c4\u00ec(\u000b\u00ef\u0003\u00c3\u001a-\u00b0B\u00a1\u0092\u00fc\u0010D[\u00bc\u00ab\u00f6\u00a6\u00be\u0093*]`\u00eeMi%\u00f7(\u00f8\u00e7o\u00f3\u00ad\u00b9\u0096\u001b`\u00f4\u00ca\u00fd\u00adr;?8\u00b1f\u00b2<]Xm\u00b7)KLE\u00fe\u00e9\u00dc\u009aM48\b0\u00bd\u00930?\u00eb\u00f7.}en\u00a4+\u00e0\u000ej\u00e39\u00dc)7as\u00d2\u0094\u0011@H\u0018\u0097\u00ba\u001eP\u00fa\u00855Z\u00f3u{\u00ec\"\u00b38\u00af\u00a3\u0003\u008d\u00ccy\u00fc\u0016(o\u00bf\u00af\u00ac\u00f09Q\u00dd<Vz\u001ePO\u008c\u0001\u00f4\u00a8\u0087\u00fd\u0015\u00a3\u00daL\u00ce}\u00ebH4F\u00b4\u00eaaI\rZ1r\u001b~ Hh\u00e0_\n\u0012\u00edkX\u0096\u00df\u00fe@\b\u0096\u0000\u00c3Ki\u00d5\u00f9/\u00c8W\u00bc\u00f9'\u00e2\u000f9\u0094\u00ca8\u0013\u001d\u00bc\u00de\u00f9\u00b7\u0095\u00a0\u00c5\u00a3a\u00e1DY\u00ae\u00dd\u00a5{\u00d9l\\\u00b3\u008eL\u0002\u0004\u008dDW\u00f2t\u00eb\u001e0\u0012\u00b6 \u00f1\u00071\u00b3\u0095\u001dR\u0096~\u00c5p1\u00c4\t\u009c\u0087\u00d1z*".length();
                        var14_12 = 32;
                        var13_13 = -1;
lbl26:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_13;
                            EnumHolder136 = var15_10.substring(ReflectionUtil156, ReflectionUtil156 + var14_12);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl31:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = HitFx.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            var15_10 = "Z{){\u009d\u00f74\u009e\rDUY^K\u0007\u0011\u00fa\u0014]\u009b,\u00a0\u00a5kza\u00d1\u00aa\u00df`0\u009a\u0018\u00c9\u0087\u00ee\u00dd|\u008f\u0093(\u00f2=\u00a0\u00e3|+\u00e8\u0010'\u00a5\u00ca\u00f7\u0094@\u00a4U";
                            var17_11 = "Z{){\u009d\u00f74\u009e\rDUY^K\u0007\u0011\u00fa\u0014]\u009b,\u00a0\u00a5kza\u00d1\u00aa\u00df`0\u009a\u0018\u00c9\u0087\u00ee\u00dd|\u008f\u0093(\u00f2=\u00a0\u00e3|+\u00e8\u0010'\u00a5\u00ca\u00f7\u0094@\u00a4U".length();
                            var14_12 = 32;
                            var13_13 = -1;
lbl40:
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
lbl45:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = HitFx.b(var19_14).intern();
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
lbl57:
                        // 1 sources

                        ** continue;
                    }
                }
                HitFx.d = var18_8;
                HitFx.e = new String[34];
                HitFx.k = new HashMap<K, V>(13);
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
                var4_19 = "\u00b2\u00bc\u00ca\u00d6\u00a9Z\u00b7@Cm}\u00b1\u00f4-\u000f\u00c9,\u00f4\u00b16&\u00ce\u00e2\u00c6\u00b9m\u00e4\u00d4\u00b7\u000f\u00f1\u00fb\u0006\u0089\u00e1F\u0015g\u0005\u0093\u009fQ\u00fd\u00b0\u008c\u008e\u00a2\u00b4\u00f8\u00dd&\u0017\u00cd\u0087@\u0011fM5O\u000fC\u0083\u0005\u00b1\u0099\u00b6\u00ad\u00e6\u00e5\u0094\u00d0\u008d\u00a4C\u00a1g\u00b7f.T#K\u00a6>\u00d0\u00f2\u00c1\u00e2\u00dcgNR@\u000f\u00b3\u00ac\u007fN?\u00ee\u008a5,_t\u009b\u00cc\u00b6\u0006\u0087\u009e\u00bf\u00a3\u000br\u00ffd\t\u0000\u00f3\u00f1p&\u008d\u00ea\u00d8\u009a";
                var5_20 = "\u00b2\u00bc\u00ca\u00d6\u00a9Z\u00b7@Cm}\u00b1\u00f4-\u000f\u00c9,\u00f4\u00b16&\u00ce\u00e2\u00c6\u00b9m\u00e4\u00d4\u00b7\u000f\u00f1\u00fb\u0006\u0089\u00e1F\u0015g\u0005\u0093\u009fQ\u00fd\u00b0\u008c\u008e\u00a2\u00b4\u00f8\u00dd&\u0017\u00cd\u0087@\u0011fM5O\u000fC\u0083\u0005\u00b1\u0099\u00b6\u00ad\u00e6\u00e5\u0094\u00d0\u008d\u00a4C\u00a1g\u00b7f.T#K\u00a6>\u00d0\u00f2\u00c1\u00e2\u00dcgNR@\u000f\u00b3\u00ac\u007fN?\u00ee\u008a5,_t\u009b\u00cc\u00b6\u0006\u0087\u009e\u00bf\u00a3\u000br\u00ffd\t\u0000\u00f3\u00f1p&\u008d\u00ea\u00d8\u009a".length();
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
lbl84:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_21 < var5_20) ** continue;
                    var4_19 = "3\u008f\u00a1\u00b29?Te\u00fb\u00cc\u00ef\u000eD1\u00d7O";
                    var5_20 = "3\u008f\u00a1\u00b29?Te\u00fb\u00cc\u00ef\u000eD1\u00d7O".length();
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
lbl97:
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
lbl110:
                // 1 sources

                ** continue;
            }
        }
        HitFx.g = var6_17;
        HitFx.i = new Integer[18];
        1518706859475322629L ^ var20;
        var32_25 = new KProperty[9];
        6658977044403296683L ^ var20;
        5209788276256861543L ^ var20;
        var32_25[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HitFx.class, "smoke", "getSmoke()Z", 0));
        7029735794854829705L ^ var20;
        1860773999242749928L ^ var20;
        var32_25[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HitFx.class, "particles", "getParticles()Z", 0));
        3602498687075274782L ^ var20;
        3437727517900198860L ^ var20;
        var32_25[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HitFx.class, "particle", "getParticle()Lsu/catlean/EnumHolder111;", 0));
        6378423294823275595L ^ var20;
        8519892004550341478L ^ var20;
        var32_25[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HitFx.class, "size", "getSize()F", 0));
        2844611015812624510L ^ var20;
        5173420990488184494L ^ var20;
        var32_25[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HitFx.class, "duration", "getDuration()I", 0));
        7987300553321472113L ^ var20;
        3540894860230995636L ^ var20;
        var32_25[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HitFx.class, "count", "getCount()I", 0));
        3769673335783737093L ^ var20;
        4509106412511509412L ^ var20;
        4509944001659436024L ^ var20;
        var32_25[6] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HitFx.class, "gravity", "getGravity()F", 0));
        3682202334629957236L ^ var20;
        3793763845914743650L ^ var20;
        2822931920680956535L ^ var20;
        var32_25[7] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HitFx.class, "velocityXZ", "getVelocityXZ()F", 0));
        3897012088258458555L ^ var20;
        8854063107204835147L ^ var20;
        63572511178257917L ^ var20;
        var32_25[8] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(HitFx.class, "velocityY", "getVelocityY()F", 0));
        HitFx.m = var32_25;
        HitFx.A = new HitFx(var30_5);
        5577139358357986372L ^ var20;
        578278585030266107L ^ var20;
        HitFx.V = SettingFactory.R(HitFx.A, "smoke", true, null, null, 12, var28_4, null);
        7624999306096869291L ^ var20;
        4134640884229923195L ^ var20;
        HitFx.R = SettingFactory.R(HitFx.A, "particles", true, null, null, 12, var28_4, null);
        8153323704704042708L ^ var20;
        HitFx.s = SettingFactory.M((ModuleApi)HitFx.A, "particle", EnumHolder111.HEART, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, H(), ()Ljava/lang/Boolean;)(), 4, null, var24_2);
        3561540447810953899L ^ var20;
        3897012088258458555L ^ var20;
        HitFx.w = SettingFactory.g(HitFx.A, "size", 0.2f, RangesKt.rangeTo(0.01f, 0.5f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, R(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        3320978226976023386L ^ var20;
        5714100251242302855L ^ var20;
        8766416036051157654L ^ var20;
        3897012088258458555L ^ var20;
        HitFx.W = SettingFactory.o(HitFx.A, "duration", 15, new IntRange(5, 60), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, W(), ()Ljava/lang/Boolean;)(), 8, null);
        8675852485304113629L ^ var20;
        2117907641725109540L ^ var20;
        6632553760752172864L ^ var20;
        3897012088258458555L ^ var20;
        HitFx.c = SettingFactory.o(HitFx.A, "count", 15, new IntRange(5, 60), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, A(), ()Ljava/lang/Boolean;)(), 8, null);
        4329817098230301586L ^ var20;
        3897012088258458555L ^ var20;
        HitFx.B = SettingFactory.g(HitFx.A, "gravity", 0.03f, RangesKt.rangeTo(-0.15f, 0.15f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, V(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        5033559174371598768L ^ var20;
        3897012088258458555L ^ var20;
        HitFx.r = SettingFactory.g(HitFx.A, "horizontal-motion", 0.25f, RangesKt.rangeTo(0.01f, WatermarkWidget.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, M(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        778112888050348989L ^ var20;
        3897012088258458555L ^ var20;
        HitFx.J = SettingFactory.g(HitFx.A, "vertical-motion", 0.5f, RangesKt.rangeTo(0.01f, WatermarkWidget.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        HitFx.T = new ArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x38A5;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/HitFx", exception);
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
            HitFx.e[n11] = HitFx.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = HitFx.a(n10, l10);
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
            throw new RuntimeException("su/catlean/HitFx" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3095;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/HitFx", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            HitFx.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = HitFx.b(n10, l10);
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
            throw new RuntimeException("su/catlean/HitFx" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HitFx.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HitFx.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

