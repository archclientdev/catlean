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

import com.mojang.blaze3d.textures.GpuTextureView;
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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;
import su.catlean.ReflectionUtil04;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.PolygonRenderPass;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.EnumHolder105;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil146;
import su.catlean.ShaderManager;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn43;

public final class DamageTint
extends ModuleBase {
    @NotNull
    public static final DamageTint C;
    static final KProperty[] y;
    @NotNull
    private static final BooleanSetting S;
    @NotNull
    private static final LambdaFn43 v;
    @NotNull
    private static final LambdaFn29 f;
    @NotNull
    private static final BooleanSetting O;
    @NotNull
    private static final LambdaFn43 R;
    @NotNull
    private static final Identifier k;
    @Nullable
    private static Vec3d u;
    @Nullable
    private static Vec3d c;
    @NotNull
    private static final List W;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] l;
    private static final Map m;

    private DamageTint(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x32AED7B38154L;
        long cfr_ignored_0 = 0x735FD1CE039A5695L ^ l10;
        super(l11, "damage-tint", CategoryRegistry.g(), null, 4, null);
    }

    private final boolean t(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x956E82554C2L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)S.k((short)n11, this, y[0], (short)n12, n13);
    }

    private final Color i(long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x424D4A01A509L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Color)v.k((short)n10, this, y[1], (short)n11, n12);
    }

    private final int P(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5C11CFC394D1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)f.k((short)n10, this, y[WatermarkWidget], (short)n11, n12)).intValue();
    }

    private final boolean I(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x45BB8F27871FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)O.k((short)n10, this, y[3], (short)n11, n12);
    }

    private final Color e(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x281C0F7B7AA9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)R.k((short)n10, this, y[4], (short)n11, n12);
    }

    @Flow
    private final void Z(Render2DEvent render2DEvent) {
        block29: {
            int n10;
            block30: {
                CallSite callSite;
                long l10;
                int n11;
                int n12;
                long l11;
                long l12;
                long l13;
                int n13;
                int n14;
                int n15;
                long l14;
                int n16;
                int n17;
                int n18;
                long l15;
                block27: {
                    int n19;
                    int n20;
                    int n21;
                    block28: {
                        long l16;
                        block23: {
                            long l17;
                            block24: {
                                Vec3d vec3d;
                                long l18;
                                block25: {
                                    long l19;
                                    long l20 = l19 = b ^ 0x7E2AD4457FB0L;
                                    l15 = l20 ^ 0xBF703C55C3BL;
                                    long l21 = l20 ^ 0x33FA89A5E2FDL;
                                    n18 = (int)(l21 >>> 32);
                                    n17 = (int)(l21 << 32 >>> 56);
                                    n16 = (int)(l21 << 40 >>> 40);
                                    l17 = l20 ^ 0x96176540A72L;
                                    l14 = l20 ^ 0x15D6BB1DD9C4L;
                                    long l22 = l20 ^ 0x374431E0A917L;
                                    n15 = (int)(l22 >>> 48);
                                    n14 = (int)(l22 << 16 >>> 48);
                                    n13 = (int)(l22 << 32 >>> 32);
                                    l13 = l20 ^ 0x10CB36B019BCL;
                                    l12 = l20 ^ 0x696E4764485BL;
                                    l18 = l20 ^ 0x32907BB31ACAL;
                                    l16 = l20 ^ 0x30004204FF82L;
                                    long l23 = l20 ^ 0xE97B3722864L;
                                    l11 = l23 >>> 16;
                                    n12 = (int)(l23 << 48 >>> 48);
                                    long l24 = l20 ^ 0x458C1156D9AFL;
                                    n21 = (int)(l24 >>> 48);
                                    n20 = (int)(l24 << 16 >>> 48);
                                    n19 = (int)(l24 << 32 >>> 32);
                                    long l25 = l20 ^ 0x60AB8E9DC8C5L;
                                    n11 = (int)(l25 >>> 56);
                                    l10 = l25 << 8 >>> 8;
                                    callSite = ReflectionInterop.a("A", (long)-2690551514352316800L, (long)l19);
                                    try {
                                        block26: {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            n10 = Mc.f((long)l14).hurtTime;
                                                            if (callSite != null) break block23;
                                                            if (n10 <= 0) break block24;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        vec3d = u;
                                                        if (callSite != null) break block25;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (vec3d == null) break block26;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                Vec3d vec3d2 = u;
                                                Intrinsics.checkNotNull(vec3d2);
                                                W.add(new ReflectionUtil146(vec3d2, null, WatermarkWidget, l18, null));
                                                u = null;
                                                if (callSite == null) break block24;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        vec3d = c;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    if (vec3d != null) {
                                        Vec3d vec3d3 = c;
                                        Intrinsics.checkNotNull(vec3d3);
                                        W.add(new ReflectionUtil146(vec3d3, null, WatermarkWidget, l18, null));
                                        c = null;
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            n10 = this.I(l17) ? 1 : 0;
                        }
                        try {
                            try {
                                if (callSite != null) break block27;
                                if (n10 == 0) break block28;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            this.P(10.0f, WatermarkWidget.0f, l16);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = this.t((char)n21, (short)n20, n19) ? 1 : 0;
                }
                try {
                    if (callSite != null) break block29;
                    if (n10 == 0) break block30;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                for (ReflectionUtil146 uc2 : W) {
                    uc2.H().j(1.0f, l15);
                    float f10 = (float)Mc.H((short)n15, (short)n14, n13).getWindow().getScaledWidth() / WatermarkWidget.0f;
                    float f11 = (float)Mc.H((short)n15, (short)n14, n13).getWindow().getScaledHeight() / WatermarkWidget.0f;
                    MatrixStack matrixStack = new MatrixStack();
                    float f12 = Rotation.g.Q((byte)n11, l10, uc2.c()).M() - Mc.f(l14).getYaw();
                    try {
                        matrixStack.translate(f10, f11, 0.0f);
                        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(f12));
                        matrixStack.translate(-f10, -f11, 0.0f);
                        this.p(n18, (byte)n17, matrixStack, f10, f11, this.P(l13), RenderUtil.E.e(l12, this.i(l11, (short)n12), 1.0f - uc2.H().a()), n16);
                        if (callSite == null) {
                            if (callSite == null) continue;
                            break;
                        }
                        break block29;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
            }
            n10 = W.removeIf(arg_0 -> DamageTint.J(DamageTint::z, arg_0)) ? 1 : 0;
        }
    }

    public final void p(int a10, byte a11, @NotNull MatrixStack matrices, float x10, float y10, float size, @NotNull Color color, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x45CA72DC5763L;
        Intrinsics.checkNotNullParameter(matrices, (String)((Object)DamageTint.b("n", (int)8877, (long)(0x48EA455A5FE503DL ^ l10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)DamageTint.b("n", (int)24291, (long)(0x7749F219260AAC67L ^ l10))));
        Matrix4f matrix4f = matrices.peek().getPositionMatrix();
        Intrinsics.checkNotNullExpressionValue(matrix4f, (String)((Object)DamageTint.b("n", (int)20609, (long)(0x5B8D5B3C0620221DL ^ l10))));
        Matrix4f matrix4f2 = matrix4f;
        CallSite callSite = ReflectionInterop.a("A", (long)-7193914943817693181L, (long)l10);
        RenderUtil.E.S(matrix4f2, ReflectionUtil04.o(), x10, y10, size, size, color, color, l11, color, color, true, EnumHolder105.HALO.Z(), EnumHolder105.HALO.q(), EnumHolder105.HALO.n(), EnumHolder105.HALO.k());
        CallSite callSite2 = callSite;
        try {
            if (ReflectionInterop.a("A", (long)-7162212295885219344L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[WatermarkWidget], (long)-7151890319257950333L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    public final void P(float threshold, float power, long a10) {
        float f10;
        float f11;
        CallSite callSite;
        long l10;
        long l11;
        long l12;
        int n10;
        int n11;
        int n12;
        long l13;
        long l14;
        int n13;
        int n14;
        int n15;
        long l15;
        long l16;
        long l17;
        block11: {
            float f12;
            float f13;
            block12: {
                block13: {
                    float f14;
                    float f15;
                    float f16;
                    long l18;
                    long l19;
                    block9: {
                        block10: {
                            long l20 = a10 = b ^ a10;
                            l19 = l20 ^ 0x3FF26CC78238L;
                            l17 = l20 ^ 0x131ACE1366C3L;
                            l16 = l20 ^ 0x4EE221D2AC38L;
                            l15 = l20 ^ 0x48801F7523BL;
                            long l21 = l20 ^ 0x1D60E63AF2EBL;
                            n15 = (int)(l21 >>> 48);
                            n14 = (int)(l21 << 16 >>> 48);
                            n13 = (int)(l21 << 32 >>> 32);
                            l14 = l20 ^ 0x1D344BD1FA8BL;
                            l13 = l20 ^ 0x11AE1CF4693EL;
                            long l22 = l20 ^ 0x2ED569A3A366L;
                            n12 = (int)(l22 >>> 32);
                            n11 = (int)(l22 << 32 >>> 48);
                            n10 = (int)(l22 << 48 >>> 48);
                            l12 = l20 ^ 0x78CD6DB2811DL;
                            l11 = l20 ^ 0x64B947A97020L;
                            l18 = l20 ^ 0x709EC2606DA8L;
                            l10 = l20 ^ 0x6E0910C4EA99L;
                            f16 = Mc.f(l19).getHealth() + Mc.f(l19).getAbsorptionAmount();
                            callSite = ReflectionInterop.a("A", (long)-9127363214244424324L, (long)a10);
                            try {
                                f15 = f16 == threshold ? 0 : (f16 < threshold ? -1 : 1);
                                if (callSite != null) break block9;
                                if (f15 > 0) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            f15 = 1.0f;
                            break block9;
                        }
                        f15 = 0.0f;
                    }
                    float f17 = f15;
                    try {
                        f14 = f17 != false ? f16 / threshold : 1.0f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    f11 = Math.abs(f14 - 1.0f) * power;
                    try {
                        f10 = f16;
                        if (a10 <= 0L) break block11;
                        f13 = 4.0f;
                        if (callSite != null) break block12;
                        if (!(f10 <= f13)) break block13;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    f11 += Math.abs(0.2f * (float)Math.sin((float)Math.toRadians((double)Mc.f((long)l19).age * 16.0 + (double)RenderUtil.E.h(l18))));
                }
                f12 = f11;
                f13 = 0.0f;
            }
            f10 = RangesKt.coerceIn(f12, f13, 1.0f);
        }
        f11 = f10;
        Color color = new Color((int)((1.0f - RenderUtil.E.H(this.e(l16), l11)) * f11 * (float)DamageTint.c("b", (int)21731, (long)(0x2E11A8A3017E57BAL ^ a10))), (int)((1.0f - RenderUtil.E.L(l10, this.e(l16))) * f11 * (float)DamageTint.c("b", (int)31228, (long)(0x398269B36409FAA1L ^ a10))), (int)((1.0f - RenderUtil.E.M(l14, this.e(l16))) * f11 * (float)DamageTint.c("b", (int)31228, (long)(0x398269B36409FAA1L ^ a10))), (int)DamageTint.c("b", (int)31228, (long)(0x398269B36409FAA1L ^ a10)));
        float f18 = Mc.H((short)n15, (short)n14, n13).getWindow().getScaledWidth();
        float f19 = Mc.H((short)n15, (short)n14, n13).getWindow().getScaledHeight();
        GpuTextureView gpuTextureView = Mc.H((short)n15, (short)n14, n13).getTextureManager().getTexture(k).getGlTextureView();
        Intrinsics.checkNotNullExpressionValue(gpuTextureView, (String)((Object)DamageTint.b("n", (int)19062, (long)(0x33C0961C0E38A597L ^ a10))));
        GpuTextureView gpuTextureView2 = gpuTextureView;
        VertexFormat vertexFormat = VertexFormats.POSITION_TEXTURE_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)DamageTint.b("n", (int)368, (long)(0x49B69CEF2B006E84L ^ a10))));
        PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, 0, false, (int)DamageTint.c("b", (int)12556, (long)(0xBB5BC4FB6C83253L ^ a10)), l15, null);
        try {
            PolygonRenderPass.P(ib2, 0.0f, f19, 0.0f, l13, 4, null).k(n12, 0.0f, 1.0f, (short)n11, (char)n10).N(color, l17);
            PolygonRenderPass.P(ib2, f18, f19, 0.0f, l13, 4, null).k(n12, 1.0f, 1.0f, (short)n11, (char)n10).N(color, l17);
            PolygonRenderPass.P(ib2, f18, 0.0f, 0.0f, l13, 4, null).k(n12, 1.0f, 0.0f, (short)n11, (char)n10).N(color, l17);
            PolygonRenderPass.P(ib2, 0.0f, 0.0f, 0.0f, l13, 4, null).k(n12, 0.0f, 0.0f, (short)n11, (char)n10).N(color, l17);
            PolygonRenderPass.j(ib2, ShaderManager.S.v(), null, l12, null, null, null, MapsKt.mapOf(TuplesKt.AutoArmor(DamageTint.b("n", (int)29921, (long)(0x15E7AAC2A2029B04L ^ a10)), gpuTextureView2)), (int)DamageTint.c("b", (int)14295, (long)(0x7780B591EDE1B48CL ^ a10)), null);
            if (a10 >= 0L && callSite != null) {
                ReflectionInterop.a("A", (Object)new int[1], (long)-9142653208032296283L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void K(ReceivePacket receivePacket) {
        block26: {
            Packet<?> packet;
            Packet<?> packet2;
            block25: {
                int n10;
                block19: {
                    CallSite callSite;
                    block20: {
                        double d10;
                        long l10;
                        long l11;
                        block23: {
                            block24: {
                                double d11;
                                block21: {
                                    block22: {
                                        long l12;
                                        long l13 = l12 = b ^ 0x4D0BE1D5AEEEL;
                                        l11 = l13 ^ 0x26F78E8D089AL;
                                        l10 = l13 ^ 0x1F797F828788L;
                                        callSite = ReflectionInterop.a("A", (long)862173822700543966L, (long)l12);
                                        try {
                                            n10 = receivePacket.getPacket() instanceof EntityVelocityUpdateS2CPacket;
                                            if (callSite != null) break block19;
                                            if (n10 == 0) break block20;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        packet2 = receivePacket.getPacket();
                                        try {
                                            try {
                                                try {
                                                    n10 = ((EntityVelocityUpdateS2CPacket)packet2).getEntityId();
                                                    if (callSite != null) break block19;
                                                    if (n10 != Mc.f(l11).getId()) break block20;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                double d12 = ((EntityVelocityUpdateS2CPacket)packet2).getVelocity().x - 0.0;
                                                d11 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                                                if (callSite != null) break block21;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            if (d11 != false) break block22;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        d11 = 1.0;
                                        break block21;
                                    }
                                    d11 = 0.0;
                                }
                                try {
                                    try {
                                        if (d11 != false) break block20;
                                        double d13 = ((EntityVelocityUpdateS2CPacket)packet2).getVelocity().z - 0.0;
                                        d10 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                                        if (callSite != null) break block23;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (d10 != false) break block24;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                d10 = 1.0;
                                break block23;
                            }
                            d10 = 0.0;
                        }
                        try {
                            if (d10 == false) {
                                c = new Vec3d(-((EntityVelocityUpdateS2CPacket)packet2).getVelocity().x, ((EntityVelocityUpdateS2CPacket)packet2).getVelocity().y, -((EntityVelocityUpdateS2CPacket)packet2).getVelocity().z).add(this.W(l10, (Entity)Mc.f(l11)));
                            }
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        packet = receivePacket.getPacket();
                        if (callSite != null) break block25;
                        n10 = packet instanceof ExplosionS2CPacket;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (n10 == 0) break block26;
                    packet = receivePacket.getPacket();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            packet2 = packet;
            u = new Vec3d(((ExplosionS2CPacket)packet2).center().x, ((ExplosionS2CPacket)packet2).center().y, ((ExplosionS2CPacket)packet2).center().z);
        }
    }

    private static final boolean C() {
        long l10 = b ^ 0xCB79379590BL;
        long l11 = l10 ^ 0x3711566AFF14L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return C.t((char)n10, (short)n11, n12);
    }

    private static final boolean w() {
        long l10 = b ^ 0x23E38CD40583L;
        long l11 = l10 ^ 0x184549C7A39CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return C.t((char)n10, (short)n11, n12);
    }

    private static final boolean M() {
        long l10 = b ^ 0x1F3288E3026CL;
        long l11 = l10 ^ 0x68792AF277AEL;
        return C.I(l11);
    }

    private static final boolean z(ReflectionUtil146 uc2) {
        long l10 = b ^ 0x6744FBD42E06L;
        long cfr_ignored_0 = 0xC8B58AAF36A8425L ^ l10;
        Intrinsics.checkNotNullParameter(uc2, "it");
        return uc2.H().X();
    }

    private static final boolean J(Function1 function1, Object object) {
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
                        DamageTint.b = KeyCombiner.a(-7399269438432897607L, 1528771481755868569L, MethodHandles.lookup().lookupClass()).a(215118079668659L);
                        EnumHolder135 = var20 = DamageTint.b ^ 41603925227185L;
                        var22Fixall = EnumHolder135 ^ 96114478267561L;
                        var24_2 = EnumHolder135 ^ 123224765903471L;
                        var26_3 = EnumHolder135 ^ 72189081791641L;
                        var28_4 = EnumHolder135 ^ 77377348685645L;
                        DamageTint.g = new HashMap<K, V>(13);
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
                        var18_7 = new String[27];
                        var16_8 = 0;
                        var15_9 = "\u00dch\u0087T\\eHa\u00e6h\u00c9\u00fd\u0015\u00f8,\u00e4\u0089JR\u000b\u00ba+\u001c\u00a0\u00c0\u00e4\u00d4z~\u00e0\u0099\u00e4\u0004\u000e\u000b\u00f7r\u00ee,\u00c5\u0010\u0006\u00f1\u00e7\u008fd&\u0098\u00b9\u00035&,\u0015\u00cb\u00f9[\u0018\u0002k\u00a8\u00d2\u000e\u00d4\u0099\u00c9\u00b6\u0089\u00d2J\u0016O\u00b2\u001d9\u00fa\u00cb\u0080\u000f\u001ePa \u0083Xn\r\u00aa\u00fa\u00d3e#\u00c8H\u008a\u00d3\u00fd\u00e5m\u00002\u000f\u00e0\u0082\u00cdB\u00a7\u0004m\u00e7<\u0003\u00ba+\u009e\u0018\u00b2F\u00b6\u0095\u00c8\u00e9\u0094\u008b'AI\u009c2\u0095\u00ec\u0016\u0011S\u00ef/\u00f5eS_ \u00d7\u000b\u00d2e]\u00dc\u00e8\u009f\u00ec\u008a\u00f6\u00d8\u00bd\u00dap\u00e4\u009f\u0006\b\u0017S\u001a\u00ba)F:\u00fbl@\u00ea\u00c5\t\u0018]?\u0080\u00eb\u00f9\u00baQ\u00d1\u0015w\u0000\u00ces\u00fe-*\u00b4\u0003\u00d7\u00e9\f\u009e\u00129\u0010\u00d4\u0004\u00e8\u00e3\u0086n1\u0017\u00ddn\u00b8Cz\u0012\u00dc\u00ce\u0010\u0083\u00d5\u00b1\u001a\u008f\u00f4\u00c16\u0095\u0000\u00e4\u0019\u001d\u00eeq\u00c18\u00ac\u00ee\u0018\u009dg\u0019\u00fd\u00da{\u00a5\u00db!8\u00d8\n\u0093\u00b9\u00ea\u00e3\u0017I]\u009c(\u0007\u0088;ZC\u00f1\u00f0Q\n\u0003\u00b5d\u0096\u00f5\u00d9[7P'4\u0000\u007fI,Ir\u00d2X4\u0006\u00b05 \u00a8\u00df\u0095\u0094)\u00f1\u00dd\u0088z\u00d1K\u00a07\u00df\u00cb\u00d0p\u00e7\u00e8C\u00d4\u00ee\u00da%\u0007OL\u00e1\u0084LJ\u007f\u0010H\u00ff\u00a6\u008e\u0082\u0018y\u00d8\u00c8\u0086J+\u00d2\u00f6\u0016\u001f \u00d7\u009d+\u0017\u00b5\u008f^\u00db\u00cb-\u00fb\u00aa\u00f4\u00d0\u00d68h\u00f7\u009a\u00e7|\u0094\u000e\u0006v\u0006\u0010\u00b6\u0087O\b\u00e78\u00a0\u00c5\u00fa`\u0004\u001d\u000fc:\u00b4{*\u00cdS.\u0099\u00fe\u00bd\u000e\u00bb\u001a\u00d4-\u00df\n\u00dc0\u00b8\f\u00d7#x\u00e1I\u0018w \u00e8\u0005\u00b71`\u008dk\u00e2Y\u007fW\u00af-\u00b7#oO\u00a3\u009e\u0018\u00a6\u00e8\u00fc\u00bc\u00c2\u008f\u00cf\u000e\u001dD\u008d\u008e9\u00feWP\u0010\u00b1%\u0097$\u00f2-\u0010\u0018\u00c7\u0094\u00e1\u00c4\u00a40O\u000f\u00f6\u00dcfBW\u00bf\u00c3\u007f\u00f9\u0080Q\u00b2\u00fb\u008e\u00d4\u00e2@g\u00a7\u00c1\u0092\u00d2\u00eb\u00acO\u00c6x4J\u001b\u008c\u008bC\u00aa\u00e2`j\u00d8\u00fcFj\u00ef\u0015l\u00be\u008a\u0086(\u00b3OMa\u00ef!\u00bdk\u00c2rE\u0016D\u00b1,\u0083)\r\u001b\u0014e;\u0003#P\u0089\u00830\u0012\u008f\u000f\u009e1 \u00b9\u00a6\\09k\u0090\u00ecc\u00d4\u00f3\u001b\f/iwS%)b\u00f4t\u001f\u00fa\u0090\u00a2\u00802\u0089/\u00b6\u00c48\u00c2\u00b5\u0016\u0003\u00ddoHf\u00caD{/\u0015 \u00ac\u0002\u009a\u00bd\u00b0\u00fdP\MiddleClick\u0011\u00ba\u00f6\u0080\u000ew\u009ef\u00d9s\u00a5\u00c5\u0082\u0099$A\u00f3\u0082-\u0091:U\u00ce\u00a9]\u0083i\u00ad\u00fa\u00ec\u00ad\u00f8z\u0010\u00eei\u0011\b\u00f41li\u008a\u00002\u0095\u00d8\u00dc\u00e7t\u0010\u00b1\u00a4\u00ad08\u0099-\u009ec7Y\u00f9j\u0001Wc(\u00fb\u00ea-Lq\u00ffvI\u0007\u00f8\u00e5\u00cb*&\u00e7Y\u00b7\u0091\u009f\u00ea\u00ffS\u0019@\u00f7\u00bb_T\u008c\u00e9Ew>\u000fr\u00d5\u00a7s]\r\u0018`\u0004\u0098\u0091Z!\t\u0081L|\u00a2>F\u0019\u0003\u00c6\u009c\u00e9`\u00ees\u00f0\u00f4:\u0018-\u00a3\u00ee\u00c1\u00d0]\u0091\u00c5\u00cf\u00c1\u0090\u00a9\u00fc\u001cL8O\u00e35\u0091\u00a7\u00e8\u00f4y\u0010\u00a4\u0088\u00e9\u0080\u00eb\u00ea\u00acR0Sb\u0085P\u00a6\u00d3\u0014";
                        var17_10 = "\u00dch\u0087T\\eHa\u00e6h\u00c9\u00fd\u0015\u00f8,\u00e4\u0089JR\u000b\u00ba+\u001c\u00a0\u00c0\u00e4\u00d4z~\u00e0\u0099\u00e4\u0004\u000e\u000b\u00f7r\u00ee,\u00c5\u0010\u0006\u00f1\u00e7\u008fd&\u0098\u00b9\u00035&,\u0015\u00cb\u00f9[\u0018\u0002k\u00a8\u00d2\u000e\u00d4\u0099\u00c9\u00b6\u0089\u00d2J\u0016O\u00b2\u001d9\u00fa\u00cb\u0080\u000f\u001ePa \u0083Xn\r\u00aa\u00fa\u00d3e#\u00c8H\u008a\u00d3\u00fd\u00e5m\u00002\u000f\u00e0\u0082\u00cdB\u00a7\u0004m\u00e7<\u0003\u00ba+\u009e\u0018\u00b2F\u00b6\u0095\u00c8\u00e9\u0094\u008b'AI\u009c2\u0095\u00ec\u0016\u0011S\u00ef/\u00f5eS_ \u00d7\u000b\u00d2e]\u00dc\u00e8\u009f\u00ec\u008a\u00f6\u00d8\u00bd\u00dap\u00e4\u009f\u0006\b\u0017S\u001a\u00ba)F:\u00fbl@\u00ea\u00c5\t\u0018]?\u0080\u00eb\u00f9\u00baQ\u00d1\u0015w\u0000\u00ces\u00fe-*\u00b4\u0003\u00d7\u00e9\f\u009e\u00129\u0010\u00d4\u0004\u00e8\u00e3\u0086n1\u0017\u00ddn\u00b8Cz\u0012\u00dc\u00ce\u0010\u0083\u00d5\u00b1\u001a\u008f\u00f4\u00c16\u0095\u0000\u00e4\u0019\u001d\u00eeq\u00c18\u00ac\u00ee\u0018\u009dg\u0019\u00fd\u00da{\u00a5\u00db!8\u00d8\n\u0093\u00b9\u00ea\u00e3\u0017I]\u009c(\u0007\u0088;ZC\u00f1\u00f0Q\n\u0003\u00b5d\u0096\u00f5\u00d9[7P'4\u0000\u007fI,Ir\u00d2X4\u0006\u00b05 \u00a8\u00df\u0095\u0094)\u00f1\u00dd\u0088z\u00d1K\u00a07\u00df\u00cb\u00d0p\u00e7\u00e8C\u00d4\u00ee\u00da%\u0007OL\u00e1\u0084LJ\u007f\u0010H\u00ff\u00a6\u008e\u0082\u0018y\u00d8\u00c8\u0086J+\u00d2\u00f6\u0016\u001f \u00d7\u009d+\u0017\u00b5\u008f^\u00db\u00cb-\u00fb\u00aa\u00f4\u00d0\u00d68h\u00f7\u009a\u00e7|\u0094\u000e\u0006v\u0006\u0010\u00b6\u0087O\b\u00e78\u00a0\u00c5\u00fa`\u0004\u001d\u000fc:\u00b4{*\u00cdS.\u0099\u00fe\u00bd\u000e\u00bb\u001a\u00d4-\u00df\n\u00dc0\u00b8\f\u00d7#x\u00e1I\u0018w \u00e8\u0005\u00b71`\u008dk\u00e2Y\u007fW\u00af-\u00b7#oO\u00a3\u009e\u0018\u00a6\u00e8\u00fc\u00bc\u00c2\u008f\u00cf\u000e\u001dD\u008d\u008e9\u00feWP\u0010\u00b1%\u0097$\u00f2-\u0010\u0018\u00c7\u0094\u00e1\u00c4\u00a40O\u000f\u00f6\u00dcfBW\u00bf\u00c3\u007f\u00f9\u0080Q\u00b2\u00fb\u008e\u00d4\u00e2@g\u00a7\u00c1\u0092\u00d2\u00eb\u00acO\u00c6x4J\u001b\u008c\u008bC\u00aa\u00e2`j\u00d8\u00fcFj\u00ef\u0015l\u00be\u008a\u0086(\u00b3OMa\u00ef!\u00bdk\u00c2rE\u0016D\u00b1,\u0083)\r\u001b\u0014e;\u0003#P\u0089\u00830\u0012\u008f\u000f\u009e1 \u00b9\u00a6\\09k\u0090\u00ecc\u00d4\u00f3\u001b\f/iwS%)b\u00f4t\u001f\u00fa\u0090\u00a2\u00802\u0089/\u00b6\u00c48\u00c2\u00b5\u0016\u0003\u00ddoHf\u00caD{/\u0015 \u00ac\u0002\u009a\u00bd\u00b0\u00fdP\MiddleClick\u0011\u00ba\u00f6\u0080\u000ew\u009ef\u00d9s\u00a5\u00c5\u0082\u0099$A\u00f3\u0082-\u0091:U\u00ce\u00a9]\u0083i\u00ad\u00fa\u00ec\u00ad\u00f8z\u0010\u00eei\u0011\b\u00f41li\u008a\u00002\u0095\u00d8\u00dc\u00e7t\u0010\u00b1\u00a4\u00ad08\u0099-\u009ec7Y\u00f9j\u0001Wc(\u00fb\u00ea-Lq\u00ffvI\u0007\u00f8\u00e5\u00cb*&\u00e7Y\u00b7\u0091\u009f\u00ea\u00ffS\u0019@\u00f7\u00bb_T\u008c\u00e9Ew>\u000fr\u00d5\u00a7s]\r\u0018`\u0004\u0098\u0091Z!\t\u0081L|\u00a2>F\u0019\u0003\u00c6\u009c\u00e9`\u00ees\u00f0\u00f4:\u0018-\u00a3\u00ee\u00c1\u00d0]\u0091\u00c5\u00cf\u00c1\u0090\u00a9\u00fc\u001cL8O\u00e35\u0091\u00a7\u00e8\u00f4y\u0010\u00a4\u0088\u00e9\u0080\u00eb\u00ea\u00acR0Sb\u0085P\u00a6\u00d3\u0014".length();
                        var14_11 = 40;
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
                            var18_7[var16_8++] = DamageTint.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00a0\u001c\u00e5\u0001EpLq\u00b6G\u00ef\u00c2\u00d5:\u00ea\u00b3i\u009f\u00cf#\u00d3l\u00e9g\u00c3\u0019\u00ac\u00a4'\u000b9\u000f\u0097&\f\u001e@\u00b4\u001b_\u0010\u00f5\u00f1\u0083\u00c5\u00e5s\u00b7\u00af\u00fcd\u008a\u00bbG\u00d9=\u00d8";
                            var17_10 = "\u00a0\u001c\u00e5\u0001EpLq\u00b6G\u00ef\u00c2\u00d5:\u00ea\u00b3i\u009f\u00cf#\u00d3l\u00e9g\u00c3\u0019\u00ac\u00a4'\u000b9\u000f\u0097&\f\u001e@\u00b4\u001b_\u0010\u00f5\u00f1\u0083\u00c5\u00e5s\u00b7\u00af\u00fcd\u008a\u00bbG\u00d9=\u00d8".length();
                            var14_11 = 40;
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
                            var18_7[var16_8++] = DamageTint.b(var19_13).intern();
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
                DamageTint.d = var18_7;
                DamageTint.e = new String[27];
                DamageTint.m = new HashMap<K, V>(13);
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
                var6_16 = new long[10];
                var3_17 = 0;
                var4_18 = "\u00ca\u001f\u00a1\u00c3)\u00c4\u00ae\u008eb\u00d1W\u00c2<9C\u00fe\u0083>\u00b2\u00a3v2$\u0016n\u008b\u00db\u00bf\u00a1\u00f0G\u00a1,Yt\u0000\u00ea>\u00cb\u00a7\u0018\u000b\u00f0\u00d6&3Ba\u00bd\u00f1\u00da\u00b3\u00e1\u00ff\u00c6)\u00b1\u00db\u00c7\u00cf-\u00d7\u00a8\u009c";
                var5_19 = "\u00ca\u001f\u00a1\u00c3)\u00c4\u00ae\u008eb\u00d1W\u00c2<9C\u00fe\u0083>\u00b2\u00a3v2$\u0016n\u008b\u00db\u00bf\u00a1\u00f0G\u00a1,Yt\u0000\u00ea>\u00cb\u00a7\u0018\u000b\u00f0\u00d6&3Ba\u00bd\u00f1\u00da\u00b3\u00e1\u00ff\u00c6)\u00b1\u00db\u00c7\u00cf-\u00d7\u00a8\u009c".length();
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
                    var4_18 = "\u00dd\u00c1]\u00a2\u0000j\u00ee\u00a9\u00d4\u0018\u00eb\u0094\u00b1\u00d5\u008f\u0016";
                    var5_19 = "\u00dd\u00c1]\u00a2\u0000j\u00ee\u00a9\u00d4\u0018\u00eb\u0094\u00b1\u00d5\u008f\u0016".length();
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
        DamageTint.i = var6_16;
        DamageTint.l = new Integer[10];
        var30_24 = new KProperty[5];
        7831055362865083114L ^ var20;
        6502725130149888565L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(DamageTint.class, "vector", "getVector()Z", 0));
        1753888317314500755L ^ var20;
        951935342941880253L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(DamageTint.class, "vectorColor", "getVectorColor()Ljava/awt/Color;", 0));
        7486174317840483922L ^ var20;
        784097803443099375L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(DamageTint.class, "vectorSize", "getVectorSize()I", 0));
        7505048200227719664L ^ var20;
        4322747971295790217L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(DamageTint.class, "tint", "getTint()Z", 0));
        5603445785524576909L ^ var20;
        1895542865166051677L ^ var20;
        var30_24[4] = Reflection.property1(new PropertyReference1Impl(DamageTint.class, "tintColor", "getTintColor()Ljava/awt/Color;", 0));
        DamageTint.y = var30_24;
        DamageTint.C = new DamageTint(var26_3);
        8684899643659909113L ^ var20;
        2011746793210468283L ^ var20;
        DamageTint.S = SettingFactory.R(DamageTint.C, "vector", true, null, null, 12, var24_2, null);
        v16 = DamageTint.C;
        372309131973301297L ^ var20;
        v17 = Color.RED;
        2453157297051670596L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v17, "RED");
        DamageTint.v = SettingFactory.F(v16, "vector-color", v17, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, C(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        6288742120948925482L ^ var20;
        7586360063592425720L ^ var20;
        2223929500704897310L ^ var20;
        3645272334527683415L ^ var20;
        7350356876033302214L ^ var20;
        DamageTint.f = SettingFactory.o(DamageTint.C, "vector-size", 100, new IntRange(10, 500), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, w(), ()Ljava/lang/Boolean;)(), 8, null);
        4117422448394942570L ^ var20;
        6210160316300417783L ^ var20;
        DamageTint.O = SettingFactory.R(DamageTint.C, "tint", true, null, null, 12, var24_2, null);
        v18 = DamageTint.C;
        5586823233366009492L ^ var20;
        v19 = Color.RED;
        4594870514842110878L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v19, "RED");
        DamageTint.R = SettingFactory.F(v18, "tint-color", v19, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, M(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        4370707118299772722L ^ var20;
        v20 = Identifier.ofVanilla((String)"textures/misc/vignette.png");
        2073572341272559207L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v20, "withDefaultNamespace(...)");
        DamageTint.k = v20;
        DamageTint.W = new ArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6FD3;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/DamageTint", exception);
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
            DamageTint.e[n11] = DamageTint.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = DamageTint.a(n10, l10);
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
            throw new RuntimeException("su/catlean/DamageTint" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x36F;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/DamageTint", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            DamageTint.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = DamageTint.b(n10, l10);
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
            throw new RuntimeException("su/catlean/DamageTint" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(DamageTint.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(DamageTint.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

