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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;
import su.catlean.ReflectionUtil04;
import su.catlean.ClickGuiState;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.ReflectionUtil12;
import su.catlean.EnumHolder56;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.HDhNpc;
import su.catlean.EntityUtil27;
import su.catlean.ColorPalette;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class Tracers
extends ModuleBase {
    @NotNull
    public static final Tracers f;
    static final KProperty[] T;
    @NotNull
    private static final LambdaFn41 W;
    @NotNull
    private static final BooleanSetting R;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final LambdaFn43 U;
    @NotNull
    private static final BooleanSetting x;
    private static float Y;
    @NotNull
    private static ClickGuiState A;
    @NotNull
    private static ClickGuiState C;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map k;

    private Tracers(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3BC41E2780B1L;
        long cfr_ignored_0 = 0x4F9836E2E4A41BE1L ^ l10;
        super(l11, "tracers", CategoryRegistry.W(), null, 4, null);
    }

    @NotNull
    public final EnumHolder56 p(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3033FDB0B125L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder56)((Object)W.k((short)n10, this, T[0], (short)n11, n12));
    }

    private final boolean P(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x93BF2DEAB4BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)R.k((short)n10, this, T[1], (short)n11, n12);
    }

    private final boolean C(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6C961C223481L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, T[WatermarkWidget], (short)n11, n12);
    }

    private final Color v(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4814D9A1313CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)U.k((short)n10, this, T[3], (short)n11, n12);
    }

    private final boolean j(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x62E8DE18E688L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n10, this, T[4], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    public final void a(@NotNull Render2DEvent e) {
        block45: {
            block44: {
                block43: {
                    block42: {
                        block41: {
                            block40: {
                                EnumHolder135 = var2_2 = Tracers.b ^ 22521772175171L;
                                var4_3 = EnumHolder135 ^ 52433461098197L;
                                var6_4 = EnumHolder135 ^ 81492494395679L;
                                var8_5 = EnumHolder135 ^ 75192815909654L;
                                var10_6 = EnumHolder135 ^ 73456358782207L;
                                var12_7 = EnumHolder135 ^ 63311258316232L;
                                Proxy = EnumHolder135 ^ 105950112810028L;
                                var14_8 = (int)(Proxy >>> 48);
                                var15_9 = (int)(Proxy << 16 >>> 48);
                                var16_10 = (int)(Proxy << 32 >>> 32);
                                var17_11 = EnumHolder135 ^ 80949930498430L;
                                var19_12 = EnumHolder135 ^ 24979844148411L;
                                var21_13 = EnumHolder135 ^ 102183126397184L;
                                var23_14 = EnumHolder135 ^ 121630096174242L;
                                var25_15 = EnumHolder135 ^ 80317838779168L;
                                var27_16 = EnumHolder135 ^ 3046309697703L;
                                ShaderManager = EnumHolder135 ^ 126971585323986L;
                                var29_17 = (int)(ShaderManager >>> 32);
                                var30_18 = (int)(ShaderManager << 32 >>> 48);
                                var31_19 = (int)(ShaderManager << 48 >>> 48);
                                Internal36 = ReflectionInterop.a("A", (long)-591324867784470078L, (long)var2_2);
                                Intrinsics.checkNotNullParameter(e, "e");
                                var32_20 = Internal36;
                                try {
                                    if (this.p(var19_12) == EnumHolder56.LINES) {
                                        return;
                                    }
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                try {
                                    try {
                                        EnumHolder136 = Mc.H((short)((short)var14_8), (short)((short)var15_9), (int)var16_10).currentScreen;
                                        if (var32_20 != null) break block40;
                                        if (EnumHolder136 == null) break block41;
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder136 = Mc.H((short)((short)var14_8), (short)((short)var15_9), (int)var16_10).currentScreen;
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                RenderUtil08 = EnumHolder136 instanceof ChatScreen;
                                if (var32_20 != null) break block42;
                                if (RenderUtil08) break block41;
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw new NumberFormatException();
                            }
                            RenderUtil08 = true;
                            break block42;
                        }
                        RenderUtil08 = false;
                    }
                    var33_21 = RenderUtil08;
                    try {
                        v10 = Tracers.A;
                        v11 = this.P(var4_3);
                        if (var32_20 != null) break block43;
                        if (!v11) {
                        }
                        ** GOTO lbl82
                    }
                    catch (NumberFormatException v12) {
                        throw new NumberFormatException();
                    }
                    v11 = var33_21;
                }
                try {
                    if (!v11) break block44;
lbl82:
                    // WatermarkWidget sources

                    v13 = 90.0f;
                    break block45;
                }
                catch (NumberFormatException v14) {
                    throw new NumberFormatException();
                }
            }
            v13 = 42.0f;
        }
        try {
            v10.j(v13, var21_13);
            v15 = Tracers.C;
            v16 = var33_21 != false ? 150.0f : 40.0f;
        }
        catch (NumberFormatException v17) {
            throw new NumberFormatException();
        }
        v15.j(v16, var21_13);
        var34_22 = (float)Mc.H((short)var14_8, (short)var15_9, var16_10).getWindow().getScaledWidth() / WatermarkWidget.0f;
        var35_23 = (float)Mc.H((short)var14_8, (short)var15_9, var16_10).getWindow().getScaledHeight() / WatermarkWidget.0f;
        Tracers.Y = this.h(Tracers.Y, Mc.f(var10_6).getYaw(), var17_11, 13.0f);
        var36_24 = HDhNpc.Z.x();
        var37_25 = false;
        var38_26 = 0;
        for (T var40_28 : var36_24) {
            block48: {
                block53: {
                    block55: {
                        block54: {
                            block52: {
                                block51: {
                                    block50: {
                                        block49: {
                                            block46: {
                                                block47: {
                                                    var41_29 = var38_26++;
                                                    try {
                                                        try {
                                                            if (var32_20 != null) break;
                                                            v18 = var41_29;
                                                            if (var32_20 != null) break block46;
                                                        }
                                                        catch (NumberFormatException v19) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (v18 >= 0) break block47;
                                                    }
                                                    catch (NumberFormatException v20) {
                                                        throw new NumberFormatException();
                                                    }
                                                    CollectionsKt.throwIndexOverflow();
                                                }
                                                v18 = var41_29;
                                            }
                                            var42_30 = (AbstractClientPlayerEntity)var40_28;
                                            var43_31 = v18;
                                            var44_32 = false;
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (var32_20 != null || Intrinsics.areEqual(var42_30, Mc.H((short)((short)var14_8), (short)((short)var15_9), (int)var16_10).player)) break block48;
                                                        }
                                                        catch (NumberFormatException v21) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v22 = Tracers.f.C(var6_4);
                                                        if (var32_20 != null) break block49;
                                                    }
                                                    catch (NumberFormatException v23) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (!v22) break block50;
                                                }
                                                catch (NumberFormatException v24) {
                                                    throw new NumberFormatException();
                                                }
                                                v22 = ProjectionUtil.A.p().isVisible(var42_30.getBoundingBox());
                                            }
                                            catch (NumberFormatException v25) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        if (v22) break block48;
                                    }
                                    var45_33 = new MatrixStack();
                                    var45_33.push();
                                    var45_33.translate(var34_22, var35_23, 0.0f);
                                    var46_34 = Math.min(90.0f, Math.max(Mc.f(var10_6).getPitch(), Tracers.A.a()));
                                    5220567892395183310L ^ var2_2;
                                    var45_33.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(Math.abs(var46_34) - (float)102));
                                    var45_33.translate(-var34_22, -var35_23, 0.0f);
                                    var47_35 = RenderUtil.E.s(var42_30.lastX, var42_30.getX(), ProjectionUtil.A.s(var25_15));
                                    var49_36 = RenderUtil.E.s(var42_30.lastZ, var42_30.getZ(), ProjectionUtil.A.s(var25_15));
                                    var51_37 = RenderUtil.E.s(Mc.f((long)var10_6).lastX, Mc.f(var10_6).getX(), ProjectionUtil.A.s(var25_15));
                                    var53_38 = RenderUtil.E.s(Mc.f((long)var10_6).lastZ, Mc.f(var10_6).getZ(), ProjectionUtil.A.s(var25_15));
                                    var55_39 = (float)MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(var49_36 - var53_38, var47_35 - var51_37)) - 90.0)) - Tracers.Y;
                                    try {
                                        var45_33.translate(var34_22, var35_23, 0.0f);
                                        var45_33.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(var55_39));
                                        var45_33.translate(-var34_22, -var35_23, 0.0f);
                                        if (!EntityUtil27.F(var29_17, (short)var30_18, (PlayerEntity)var42_30, var31_19)) break block51;
                                        v26 = Tracers.f.v(var23_14);
                                        break block52;
                                    }
                                    catch (NumberFormatException v27) {
                                        throw new NumberFormatException();
                                    }
                                }
                                8599137108431502131L ^ var2_2;
                                v26 = ColorPalette.I.Z(var27_16, var43_31 * 30);
                            }
                            var56_40 = v26;
                            try {
                                try {
                                    try {
                                        if (var32_20 != null) break block53;
                                        if (var42_30.getScoreboardTeam() == null) break block54;
                                    }
                                    catch (NumberFormatException v28) {
                                        throw new NumberFormatException();
                                    }
                                    v29 = Tracers.f;
                                    if (var32_20 != null) break block55;
                                }
                                catch (NumberFormatException v30) {
                                    throw new NumberFormatException();
                                }
                                if (!v29.j(var8_5)) break block54;
                            }
                            catch (NumberFormatException v31) {
                                throw new NumberFormatException();
                            }
                            var56_40 = new Color(var42_30.getTeamColorValue());
                        }
                        v29 = Tracers.f;
                    }
                    v29.J(var12_7, var45_33, var34_22, var35_23 - Tracers.C.a(), 18.0f, var56_40);
                }
                var45_33.pop();
            }
            if (var32_20 == null) continue;
            break;
        }
    }

    public final void J(long a10, @NotNull MatrixStack matrices, float x10, float y10, float size, @NotNull Color color) {
        long l10 = a10 = b ^ a10;
        long l11 = l10 ^ 0x25F52009C8A5L;
        long l12 = l10 ^ 0x841032458C5L;
        Intrinsics.checkNotNullParameter(matrices, (String)((Object)Tracers.b("g", (int)20854, (long)(0x26DDBAD38DAD292FL ^ a10))));
        Intrinsics.checkNotNullParameter(color, (String)((Object)Tracers.b("g", (int)21832, (long)(0x154ADEB3F437AD12L ^ a10))));
        CallSite callSite = ReflectionInterop.a("A", (long)267172338284553660L, (long)a10);
        Matrix4f matrix4f = matrices.peek().getPositionMatrix();
        Intrinsics.checkNotNullExpressionValue(matrix4f, (String)((Object)Tracers.b("g", (int)29714, (long)(0x5F48C14BEA888C47L ^ a10))));
        Matrix4f matrix4f2 = matrix4f;
        CallSite callSite2 = callSite;
        try {
            RenderUtil.E.S(matrix4f2, ReflectionUtil04.o(), x10, y10, size, size, color, color, l11, color, color, true, this.p(l12).b().Z(), this.p(l12).b().q(), this.p(l12).b().n(), this.p(l12).b().k());
            if (callSite2 != null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)263362297669533724L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void O(@NotNull Render3DEvent e10) {
        long l10;
        long l11 = l10 = b ^ 0x5843AE05C073L;
        long l12 = l11 ^ 0x215BB6A8F332L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x22A75A920392L;
        long l14 = l11 ^ 0x6EED5A919E7AL;
        int n13 = (int)(l14 >>> 48);
        int n14 = (int)(l14 << 16 >>> 32);
        int n15 = (int)(l14 << 48 >>> 48);
        long l15 = l11 ^ 0x85B5D2BD426L;
        long l16 = l11 ^ 0xEF68814DBCFL;
        long l17 = l11 ^ 0x2C6402E9AB1CL;
        int n16 = (int)(l17 >>> 48);
        int n17 = (int)(l17 << 16 >>> 48);
        int n18 = (int)(l17 << 32 >>> 32);
        long l18 = l11 ^ 0x4EFD2A0A3797L;
        long l19 = l11 ^ 0x5A807E83838BL;
        long l20 = l11 ^ 0x7DF9DAE0149CL;
        long l21 = l11 ^ 0x3F428C024CE2L;
        int n19 = (int)(l21 >>> 32);
        int n20 = (int)(l21 << 32 >>> 48);
        int n21 = (int)(l21 << 48 >>> 48);
        CallSite callSite = ReflectionInterop.a("A", (long)-2811516026084835598L, (long)l10);
        Intrinsics.checkNotNullParameter(e10, "e");
        CallSite callSite2 = callSite;
        try {
            if (this.p(l19) != EnumHolder56.LINES) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        for (AbstractClientPlayerEntity abstractClientPlayerEntity : Mc.i((char)n13, n14, (short)n15).getPlayers()) {
            block19: {
                Vec3d vec3d;
                boolean bl2;
                Color color;
                Box box;
                block20: {
                    Color color2;
                    block18: {
                        block17: {
                            try {
                                if (Intrinsics.areEqual(abstractClientPlayerEntity, Mc.f(l16)) && callSite2 == null) continue;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Intrinsics.checkNotNull(abstractClientPlayerEntity);
                            box = ProjectionUtil.A.N((Entity)abstractClientPlayerEntity, l20);
                            long cfr_ignored_0 = 0x218B2F4814798E1L ^ l10;
                            Intrinsics.checkNotNullExpressionValue(new Vec3d(0.0, 0.0, 75.0).rotateX(-((float)Math.toRadians(Mc.H((short)((short)n16), (short)((short)n17), (int)n18).gameRenderer.getCamera().getPitch()))).rotateY(-((float)Math.toRadians(Mc.H((short)((short)n16), (short)((short)n17), (int)n18).gameRenderer.getCamera().getYaw()))).add(Mc.H((short)((short)n16), (short)((short)n17), (int)n18).gameRenderer.getCamera().getCameraPos()), "add(...)");
                            try {
                                if (!EntityUtil27.F(n19, (short)n20, (PlayerEntity)abstractClientPlayerEntity, n21)) break block17;
                                color2 = this.v(l13);
                                break block18;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        long cfr_ignoredFixall = 0x4680BC28A71D0153L ^ l10;
                        color2 = ColorPalette.I.Z(l18, 30);
                    }
                    color = color2;
                    try {
                        try {
                            try {
                                if (callSite2 != null) break block19;
                                if (abstractClientPlayerEntity.getScoreboardTeam() == null) break block20;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = this.j(l15);
                            if (callSite2 != null) break block19;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (!bl2) break block20;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    color = new Color(abstractClientPlayerEntity.getTeamColorValue());
                }
                short s10 = (short)n10;
                Vec3d vec3d2 = box.getCenter();
                long cfr_ignored_2 = 0x7A996B395273683EL ^ l10;
                Intrinsics.checkNotNullExpressionValue(vec3d2, "getCenter(...)");
                long cfr_ignored_3 = 0x7A2BB93F2517AD5DL ^ l10;
                bl2 = ProjectionUtil.P(ProjectionUtil.A, s10, n11, vec3d, vec3d2, color, null, true, (short)n12, 8, null);
            }
            if (callSite2 == null) continue;
        }
        try {
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", (Object)new String[1], (long)-2873232073311811788L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final float h(float f10, float f11, long l10, float f12) {
        float f13;
        l10 = b ^ l10;
        try {
            f13 = ReflectionUtil12.a.z() > 5 ? 1.0f / (float)ReflectionUtil12.a.z() : 0.016f;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        float f14 = Math.clamp(f13 * f12, 0.0f, 1.0f);
        return (1.0f - f14) * f10 + f14 * f11;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                Tracers.b = KeyCombiner.a(4699160101162373908L, 4436641062974473254L, MethodHandles.lookup().lookupClass()).a(133656896197708L);
                                EnumHolder135 = var31 = Tracers.b ^ 18801382767491L;
                                var33Fixall = EnumHolder135 ^ 83176643544422L;
                                var35_2 = EnumHolder135 ^ 133680517153429L;
                                var37_3 = EnumHolder135 ^ 136349098516558L;
                                Proxy = EnumHolder135 ^ 113598412656275L;
                                var39_4 = (int)(Proxy >>> 48);
                                var40_5 = (int)(Proxy << 16 >>> 48);
                                var41_6 = (int)(Proxy << 32 >>> 32);
                                var42_7 = EnumHolder135 ^ 87796559314871L;
                                Tracers.e = new HashMap<K, V>(13);
                                var22_8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                ShaderManager = SecretKeyFactory.getInstance("DES");
                                Internal36 = new byte[8];
                                ReflectionUtil156 = Internal36;
                                Internal36[0] = (byte)(var31 >>> 56);
                                for (var23_9 = 1; var23_9 < 8; ++var23_9) {
                                    ReflectionUtil156 = ReflectionUtil156;
                                    ReflectionUtil156[var23_9] = (byte)(var31 << var23_9 * 8 >>> 56);
                                }
                                var22_8.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                                var29_10 = new String[22];
                                var27_11 = 0;
                                var26_12 = "\u007f\u00c2\u00ed\u0000]B\u00cd\u00d6*\u0083\u0080\u00c2\u00c7:Wol\u00f2\u009f\u0018Y$\u00da{ \u00ef\u00ab\u00ee\u0099\u00be\u00ce\u00ee\u00d10oXb\u00a7\u00d5RC:\u0015\u00c8\u00f7\u00c8\n\u00a3\u00b3Gg\u00c7\u00d2\u001c\f\"\u00fd\u0010\u00c3\u0084\u0003\u0096\u00ad\u0091\u0087dG?\u00011\u0085\u00b9e\u00ad\u0010*\u0010?H+\u00c6\u00bc~\u00b0\u00eb\u00c14\u00deF3P\u0010\u00fc\u00b4\u00d2\OBFSTR\\\u0093\u00e2\u009c\u00f1\u00bb\u00d2#\u008d\u00c4\u00c2(\u008e2\u0018\nc\u00e2\u0098y\u0016N\u00e0\u00ceoZ\u00ded\u00e5\u00c2]G\u0010\u00f9\u00b9J\u0094\u00fc\t~_#\u00b9\u00edsS\u0088\u0014%pDC\u0010\u001c\u0017\u00e1\t\u009b\u00a0-\u00c3S\u00e5\u0086\u00af?\u00a1.\u00e3\u0018\u00af=`\u00c8\u00ca\u0094^\u00d4E\u00dc7Q$z\u00ed\u00feG\u00f9\u00f5\u00a3\u0016\u00f9\u00b32\u0018I\u00a1p\u0012.\u00cd\u00f2L\u0012\u0004\u0017\u00ca\u0093\u00bd\u0017\u001b3it<\u00b0\u001b\u0017\u00d4\u0010v\u0016he\u009a\u00f7\u00e5\u00fak\u0091\u00c1:\u00f5\u001fee\u0010\u0015\u00b3\u00bc&\u0084\u00fe\u00ce\u0093\u00da\u00a1i\u00c2qn\u00ef\u00ca r\u00c4\u00d0m\u00b6:\u0013\u00d4(\u00cb\u00dfQ\u0012\u00c6\u00aa!p\u0080R\u0099tW7\u008aI\u0090GW\u0014,eJ@\u009e\u00f3\u00ddj\u00e2\u0013\u00ca\u0092\u00f41\u00a4\n\u008d\u00eb\u00ee}\u00a9#\u00d1\u00b8;B\u007fnF\u0001\u00bc\u00a4\u00bb\u00ef\u00a0\u001b\u0004\u00aa\u00b0\u00f3h,1\u00b1\u0084\u00c6\u00ed\u00c1R\u00a7\u0006\u00ffh\u00bb\u000bI*\u0094\u009d\u0001'JU\u008d\u00bb\u008d\u00ce\f \u00d6m\u00e8\u00c3$kk\\\u0016\u0098\u00ed\u00a9\u00e0\u00bb\u00dd\u008a\u001b\u00e7\u001e\u00f1y\"\u0091pX\u0091_f\u007f\u008dt\u00eb0nj\u0012\u00a9X\u0089+\u00c0\u00d4\u00fa\u00839\u0003\u00fa\u00e1\u00d4:\u00cb\u009a@\u001a\u00d3\u0084Vk\u00f9\u00e8\u0096\u00aa\u0015@k\u0087\u00e48\u00df\u0013\u00f6\u0099d\u00a7\u00c2\u00a0\u001a\u00ed\u00b8\u00d0\u00cf \u008d\u00c2r\u00c6N\u00dfd\u0002\u00dfk\u0012;\u00f5\u00c7\u001b{>\u00be|.b\u00d1<\n\u00f7\u0098m\u00ef_\u00b9a\u00f1\u0010(\u00a4\u001b\u00ee`\u00d4\u0093a\u0098j\u00e2\u00a0\b\u0083N!\u0018\u00b4\u00bclG\u0094\u00f2o\u00a2\u00f6\u00e5b\u00e0\u00bd\u0016\u00fe\u00d9O\u0001\u00e5\u0094R\u0017\u009d\u00bc\u0018\u00c1_\u00d2\u001aa\u00a3\u00f0\u0099\u0087\u00df\u00be\u00ef\u009dN~\u0001\u00f9\u00fek\u00fe>\u00a3\t;\u0018\u0019\u00bf\u00fcY\u00db\u00afo\u0018Yu`e=Y\u0015\u00f3>,:K`[\u00bd\u0084";
                                var28_13 = "\u007f\u00c2\u00ed\u0000]B\u00cd\u00d6*\u0083\u0080\u00c2\u00c7:Wol\u00f2\u009f\u0018Y$\u00da{ \u00ef\u00ab\u00ee\u0099\u00be\u00ce\u00ee\u00d10oXb\u00a7\u00d5RC:\u0015\u00c8\u00f7\u00c8\n\u00a3\u00b3Gg\u00c7\u00d2\u001c\f\"\u00fd\u0010\u00c3\u0084\u0003\u0096\u00ad\u0091\u0087dG?\u00011\u0085\u00b9e\u00ad\u0010*\u0010?H+\u00c6\u00bc~\u00b0\u00eb\u00c14\u00deF3P\u0010\u00fc\u00b4\u00d2\OBFSTR\\\u0093\u00e2\u009c\u00f1\u00bb\u00d2#\u008d\u00c4\u00c2(\u008e2\u0018\nc\u00e2\u0098y\u0016N\u00e0\u00ceoZ\u00ded\u00e5\u00c2]G\u0010\u00f9\u00b9J\u0094\u00fc\t~_#\u00b9\u00edsS\u0088\u0014%pDC\u0010\u001c\u0017\u00e1\t\u009b\u00a0-\u00c3S\u00e5\u0086\u00af?\u00a1.\u00e3\u0018\u00af=`\u00c8\u00ca\u0094^\u00d4E\u00dc7Q$z\u00ed\u00feG\u00f9\u00f5\u00a3\u0016\u00f9\u00b32\u0018I\u00a1p\u0012.\u00cd\u00f2L\u0012\u0004\u0017\u00ca\u0093\u00bd\u0017\u001b3it<\u00b0\u001b\u0017\u00d4\u0010v\u0016he\u009a\u00f7\u00e5\u00fak\u0091\u00c1:\u00f5\u001fee\u0010\u0015\u00b3\u00bc&\u0084\u00fe\u00ce\u0093\u00da\u00a1i\u00c2qn\u00ef\u00ca r\u00c4\u00d0m\u00b6:\u0013\u00d4(\u00cb\u00dfQ\u0012\u00c6\u00aa!p\u0080R\u0099tW7\u008aI\u0090GW\u0014,eJ@\u009e\u00f3\u00ddj\u00e2\u0013\u00ca\u0092\u00f41\u00a4\n\u008d\u00eb\u00ee}\u00a9#\u00d1\u00b8;B\u007fnF\u0001\u00bc\u00a4\u00bb\u00ef\u00a0\u001b\u0004\u00aa\u00b0\u00f3h,1\u00b1\u0084\u00c6\u00ed\u00c1R\u00a7\u0006\u00ffh\u00bb\u000bI*\u0094\u009d\u0001'JU\u008d\u00bb\u008d\u00ce\f \u00d6m\u00e8\u00c3$kk\\\u0016\u0098\u00ed\u00a9\u00e0\u00bb\u00dd\u008a\u001b\u00e7\u001e\u00f1y\"\u0091pX\u0091_f\u007f\u008dt\u00eb0nj\u0012\u00a9X\u0089+\u00c0\u00d4\u00fa\u00839\u0003\u00fa\u00e1\u00d4:\u00cb\u009a@\u001a\u00d3\u0084Vk\u00f9\u00e8\u0096\u00aa\u0015@k\u0087\u00e48\u00df\u0013\u00f6\u0099d\u00a7\u00c2\u00a0\u001a\u00ed\u00b8\u00d0\u00cf \u008d\u00c2r\u00c6N\u00dfd\u0002\u00dfk\u0012;\u00f5\u00c7\u001b{>\u00be|.b\u00d1<\n\u00f7\u0098m\u00ef_\u00b9a\u00f1\u0010(\u00a4\u001b\u00ee`\u00d4\u0093a\u0098j\u00e2\u00a0\b\u0083N!\u0018\u00b4\u00bclG\u0094\u00f2o\u00a2\u00f6\u00e5b\u00e0\u00bd\u0016\u00fe\u00d9O\u0001\u00e5\u0094R\u0017\u009d\u00bc\u0018\u00c1_\u00d2\u001aa\u00a3\u00f0\u0099\u0087\u00df\u00be\u00ef\u009dN~\u0001\u00f9\u00fek\u00fe>\u00a3\t;\u0018\u0019\u00bf\u00fcY\u00db\u00afo\u0018Yu`e=Y\u0015\u00f3>,:K`[\u00bd\u0084".length();
                                var25_14 = 24;
                                var24_15 = -1;
lbl30:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder136 = ++var24_15;
                                    EnumHolder137 = var26_12.substring(EnumHolder136, EnumHolder136 + var25_14);
                                    ReflectionUtil157 = -1;
                                    break block21;
                                    break;
                                }
lbl35:
                                // 1 sources

                                while (true) {
                                    var29_10[var27_11++] = Tracers.b(var30_16).intern();
                                    if ((var24_15 += var25_14) < var28_13) {
                                        var25_14 = var26_12.charAt(var24_15);
                                        ** continue;
                                    }
                                    var26_12 = ">\u0092 \u00f3\u00c5\u001a]\u00a9\u00b6\u00f6\u00d9\u00d3y\u0097\u00ad+VD\u0087qe\u00e0\u00bbM\u0010\u007f\u00cd\u00f80\u008bJn\u0080\u00e1\u00c3\r\u0001\u008e\u007f\u0093N";
                                    var28_13 = ">\u0092 \u00f3\u00c5\u001a]\u00a9\u00b6\u00f6\u00d9\u00d3y\u0097\u00ad+VD\u0087qe\u00e0\u00bbM\u0010\u007f\u00cd\u00f80\u008bJn\u0080\u00e1\u00c3\r\u0001\u008e\u007f\u0093N".length();
                                    var25_14 = 24;
                                    var24_15 = -1;
lbl44:
                                    // WatermarkWidget sources

                                    while (true) {
                                        RenderUtil08 = ++var24_15;
                                        EnumHolder137 = var26_12.substring(RenderUtil08, RenderUtil08 + var25_14);
                                        ReflectionUtil157 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl49:
                                // 1 sources

                                while (true) {
                                    var29_10[var27_11++] = Tracers.b(var30_16).intern();
                                    if ((var24_15 += var25_14) < var28_13) {
                                        var25_14 = var26_12.charAt(var24_15);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_16 = var22_8.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                            switch (ReflectionUtil157) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl61:
                                // 1 sources

                                ** continue;
                            }
                        }
                        Tracers.c = var29_10;
                        Tracers.d = new String[22];
                        Tracers.k = new HashMap<K, V>(13);
                        var11_17 = Cipher.getInstance("DES/CBC/NoPadding");
                        ItemUtil10 = SecretKeyFactory.getInstance("DES");
                        v10 = new byte[8];
                        v11 = v10;
                        v10[0] = (byte)(var31 >>> 56);
                        for (var12_18 = 1; var12_18 < 8; ++var12_18) {
                            v11 = v11;
                            v11[var12_18] = (byte)(var31 << var12_18 * 8 >>> 56);
                        }
                        var11_17.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                        var17_19 = new long[6];
                        var14_20 = 0;
                        var15_21 = "\u00d7\u0083\u00d7\u0088\u00aa\u00fb*\u0080M(\u00ed!\u00dd\u008e\u0093\u00a5\u00b6\u00dc\u00a54)\u00d3C\u00f0\u009b\u0001\u0087\u00f1:\u00ef0\u009f";
                        var16_22 = "\u00d7\u0083\u00d7\u0088\u00aa\u00fb*\u0080M(\u00ed!\u00dd\u008e\u0093\u00a5\u00b6\u00dc\u00a54)\u00d3C\u00f0\u009b\u0001\u0087\u00f1:\u00ef0\u009f".length();
                        var13_23 = 0;
                        while (true) {
                            var18_24 = var15_21.substring(var13_23, var13_23 += 8).getBytes("ISO-8859-1");
                            v12 = var17_19;
                            v13 = var14_20++;
                            v14 = ((long)var18_24[0] & 255L) << 56 | ((long)var18_24[1] & 255L) << 48 | ((long)var18_24[WatermarkWidget] & 255L) << 40 | ((long)var18_24[3] & 255L) << 32 | ((long)var18_24[4] & 255L) << 24 | ((long)var18_24[5] & 255L) << 16 | ((long)var18_24[6] & 255L) << 8 | (long)var18_24[7] & 255L;
                            v15 = -1;
                            break block23;
                            break;
                        }
lbl88:
                        // 1 sources

                        while (true) {
                            v12[v13] = v16;
                            if (var13_23 < var16_22) ** continue;
                            var15_21 = " \u00e8\u007f\u00e3\u0010\u00c0@\u000fs\u0018\u00c1\u00ac\f%\u00ad\u00bb";
                            var16_22 = " \u00e8\u007f\u00e3\u0010\u00c0@\u000fs\u0018\u00c1\u00ac\f%\u00ad\u00bb".length();
                            var13_23 = 0;
                            while (true) {
                                var18_24 = var15_21.substring(var13_23, var13_23 += 8).getBytes("ISO-8859-1");
                                v12 = var17_19;
                                v13 = var14_20++;
                                v14 = ((long)var18_24[0] & 255L) << 56 | ((long)var18_24[1] & 255L) << 48 | ((long)var18_24[WatermarkWidget] & 255L) << 40 | ((long)var18_24[3] & 255L) << 32 | ((long)var18_24[4] & 255L) << 24 | ((long)var18_24[5] & 255L) << 16 | ((long)var18_24[6] & 255L) << 8 | (long)var18_24[7] & 255L;
                                v15 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl101:
                        // 1 sources

                        while (true) {
                            v12[v13] = v16;
                            if (var13_23 < var16_22) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_25 = v14;
                    var21_26 = var11_17.doFinal(new byte[]{(byte)(var19_25 >>> 56), (byte)(var19_25 >>> 48), (byte)(var19_25 >>> 40), (byte)(var19_25 >>> 32), (byte)(var19_25 >>> 24), (byte)(var19_25 >>> 16), (byte)(var19_25 >>> 8), (byte)var19_25});
                    v16 = ((long)var21_26[0] & 255L) << 56 | ((long)var21_26[1] & 255L) << 48 | ((long)var21_26[WatermarkWidget] & 255L) << 40 | ((long)var21_26[3] & 255L) << 32 | ((long)var21_26[4] & 255L) << 24 | ((long)var21_26[5] & 255L) << 16 | ((long)var21_26[6] & 255L) << 8 | (long)var21_26[7] & 255L;
                    switch (v15) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl114:
                        // 1 sources

                        ** continue;
                    }
                }
                Tracers.g = var17_19;
                Tracers.i = new Integer[6];
                var1_27 = Cipher.getInstance("DES/CBC/NoPadding");
                v17 = SecretKeyFactory.getInstance("DES");
                v18 = new byte[8];
                v19 = v18;
                v18[0] = (byte)(var31 >>> 56);
                for (var2_28 = 1; var2_28 < 8; ++var2_28) {
                    v19 = v19;
                    v19[var2_28] = (byte)(var31 << var2_28 * 8 >>> 56);
                }
                var1_27.init(WatermarkWidget, (Key)v17.generateSecret(new DESKeySpec(v19)), new IvParameterSpec(new byte[8]));
                var0_29 = new long[WatermarkWidget];
                var4_30 = 0;
                var5_31 = "/\u00be\u001b\u00d6\u00d0\u00d7{\u00f3/\u00be\u001b\u00d6\u00d0\u00d7{\u00f3";
                var6_32 = "/\u00be\u001b\u00d6\u00d0\u00d7{\u00f3/\u00be\u001b\u00d6\u00d0\u00d7{\u00f3".length();
                var3_33 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl135:
                // 1 sources

                while (true) {
                    var0_29[v20] = ((long)var10_36[0] & 255L) << 56 | ((long)var10_36[1] & 255L) << 48 | ((long)var10_36[WatermarkWidget] & 255L) << 40 | ((long)var10_36[3] & 255L) << 32 | ((long)var10_36[4] & 255L) << 24 | ((long)var10_36[5] & 255L) << 16 | ((long)var10_36[6] & 255L) << 8 | (long)var10_36[7] & 255L;
                    if (var3_33 < var6_32) ** continue;
                    break block26;
                    break;
                }
            }
            var7_34 = var5_31.substring(var3_33, var3_33 += 8).getBytes("ISO-8859-1");
            v20 = var4_30++;
            var8_35 = ((long)var7_34[0] & 255L) << 56 | ((long)var7_34[1] & 255L) << 48 | ((long)var7_34[WatermarkWidget] & 255L) << 40 | ((long)var7_34[3] & 255L) << 32 | ((long)var7_34[4] & 255L) << 24 | ((long)var7_34[5] & 255L) << 16 | ((long)var7_34[6] & 255L) << 8 | (long)var7_34[7] & 255L;
            var10_36 = var1_27.doFinal(new byte[]{(byte)(var8_35 >>> 56), (byte)(var8_35 >>> 48), (byte)(var8_35 >>> 40), (byte)(var8_35 >>> 32), (byte)(var8_35 >>> 24), (byte)(var8_35 >>> 16), (byte)(var8_35 >>> 8), (byte)var8_35});
            ** while (true)
        }
        var44_37 = new KProperty[5];
        4358526520432136827L ^ var31;
        6666128084246783354L ^ var31;
        var44_37[0] = Reflection.property1(new PropertyReference1Impl(Tracers.class, "mode", "getMode()Lsu/catlean/EnumHolder56;", 0));
        7815589670715304182L ^ var31;
        6583439048150446034L ^ var31;
        var44_37[1] = Reflection.property1(new PropertyReference1Impl(Tracers.class, "flat", "getFlat()Z", 0));
        4221506670581118215L ^ var31;
        2859939008612626155L ^ var31;
        var44_37[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Tracers.class, "onlyOffscreen", "getOnlyOffscreen()Z", 0));
        6709972016067862554L ^ var31;
        4153655786154890931L ^ var31;
        var44_37[3] = Reflection.property1(new PropertyReference1Impl(Tracers.class, "friendColor", "getFriendColor()Ljava/awt/Color;", 0));
        6544175696808817611L ^ var31;
        57984296358477297L ^ var31;
        var44_37[4] = Reflection.property1(new PropertyReference1Impl(Tracers.class, "teamColor", "getTeamColor()Z", 0));
        Tracers.T = var44_37;
        Tracers.f = new Tracers(var37_3);
        1268792388173841485L ^ var31;
        183571014996285335L ^ var31;
        Tracers.W = SettingFactory.M((ModuleApi)Tracers.f, "mode", EnumHolder56.ARROWSFixall, null, null, 12, null, var33Fixall);
        8682574551616187762L ^ var31;
        6708999716908460308L ^ var31;
        Tracers.R = SettingFactory.R(Tracers.f, "flat", false, null, null, 12, var35_2, null);
        629295690832966332L ^ var31;
        6708999716908460308L ^ var31;
        Tracers.X = SettingFactory.R(Tracers.f, "only-off-screen", false, null, null, 12, var35_2, null);
        v21 = Tracers.f;
        862350021444997213L ^ var31;
        v22 = Color.GREEN;
        1079437230541525633L ^ var31;
        Intrinsics.checkNotNullExpressionValue(v22, "GREEN");
        6708999716908460308L ^ var31;
        Tracers.U = SettingFactory.F(v21, "friend", v22, null, null, 12, var42_7, null);
        7589121472196602960L ^ var31;
        6708999716908460308L ^ var31;
        Tracers.x = SettingFactory.R(Tracers.f, "team-colors", false, null, null, 12, var35_2, null);
        Tracers.A = new ClickGuiState(Easing.OUT_QUINT, var0_29[0], (short)var39_4, (short)var40_5, var41_6);
        Tracers.C = new ClickGuiState(Easing.OUT_QUINT, var0_29[1], (short)var39_4, (short)var40_5, var41_6);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7AD5;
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
                throw new RuntimeException("su/catlean/Tracers", exception);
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
            Tracers.d[n11] = Tracers.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Tracers.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Tracers" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1DA3;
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
                throw new RuntimeException("su/catlean/Tracers", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Tracers.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Tracers.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Tracers" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Tracers.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Tracers.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

