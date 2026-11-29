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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.client.particle.BlockDustParticle;
import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.client.particle.ElderGuardianParticle;
import net.minecraft.client.particle.ExplosionLargeParticle;
import net.minecraft.client.particle.ExplosionSmokeParticle;
import net.minecraft.client.particle.FireworksSparkParticle;
import net.minecraft.client.render.entity.state.ArmorStandEntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.SpectralArrowEntity;
import net.minecraft.entity.projectile.thrown.EggEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.network.packet.s2c.play.TitleS2CPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.GetFogBufferEvent;
import su.catlean.api.event.GofraState;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.render.BossBarRenderEvent;
import su.catlean.api.event.events.render.DarknessEffectEvent;
import su.catlean.api.event.events.render.EntityAlphaEvent;
import su.catlean.api.event.events.render.HurtTiltEvent;
import su.catlean.api.event.events.render.ItemNameRenderEvent;
import su.catlean.api.event.events.render.MapRenderEvent;
import su.catlean.api.event.events.render.NauseaRenderEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.render.RenderArmorEvent;
import su.catlean.api.event.events.render.RenderFireOnEntityEvent;
import su.catlean.api.event.events.render.RenderFireOverlayEvent;
import su.catlean.api.event.events.render.RenderGuiBackgroundEvent;
import su.catlean.api.event.events.render.RenderInWallOverlayEvent;
import su.catlean.api.event.events.render.RenderNameTagEvent;
import su.catlean.api.event.events.render.RenderParticleEvent;
import su.catlean.api.event.events.render.RenderPortalOverlayEvent;
import su.catlean.api.event.events.render.RenderSpawnerEntityEvent;
import su.catlean.api.event.events.render.RenderUnderwaterOverlayEvent;
import su.catlean.api.event.events.render.RenderVignetteOverlayEvent;
import su.catlean.api.event.events.render.ScoreBoardRenderEvent;
import su.catlean.api.event.events.render.ShouldRenderEntityEvent;
import su.catlean.api.event.events.render.SignTextRenderEvent;
import su.catlean.api.event.events.render.StatusEffectsRenderEvent;
import su.catlean.api.event.events.render.WeatherRenderEvent;
import su.catlean.api.event.events.world.GetFogModifierEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;

public final class NoRender
extends ModuleBase {
    @NotNull
    public static final NoRender g;
    static final KProperty[] X;
    @NotNull
    private static final LambdaFn36 I;
    @NotNull
    private static final BooleanSetting U;
    @NotNull
    private static final BooleanSetting n;
    @NotNull
    private static final BooleanSetting z;
    @NotNull
    private static final BooleanSetting r;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final BooleanSetting y;
    @NotNull
    private static final BooleanSetting s;
    @NotNull
    private static final BooleanSetting e;
    @NotNull
    private static final BooleanSetting l;
    @NotNull
    private static final BooleanSetting C;
    @NotNull
    private static final BooleanSetting q;
    @NotNull
    private static final BooleanSetting S;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final BooleanSetting K;
    @NotNull
    private static final LambdaFn36 Y;
    @NotNull
    private static final BooleanSetting i;
    @NotNull
    private static final BooleanSetting o;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final BooleanSetting t;
    @NotNull
    private static final BooleanSetting N;
    @NotNull
    private static final BooleanSetting L;
    @NotNull
    private static final BooleanSetting f;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final BooleanSetting R;
    @NotNull
    private static final LambdaFn36 O;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final BooleanSetting u;
    @NotNull
    private static final BooleanSetting k;
    @NotNull
    private static final BooleanSetting A;
    @NotNull
    private static final LambdaFn36 P;
    @NotNull
    private static final BooleanSetting w;
    @NotNull
    private static final BooleanSetting B;
    @NotNull
    private static final BooleanSetting Q;
    @NotNull
    private static final BooleanSetting M;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final BooleanSetting d;
    @NotNull
    private static final LambdaFn36 m;
    @NotNull
    private static final BooleanSetting J;
    private static final long V;
    private static final String[] CrystalDamageCalc;
    private static final String[] UniformBuffer;
    private static final Map EnumHolder53;
    private static final long[] ODEWc;
    private static final Integer[] PolygonRenderPass;
    private static final Map jb;

    private NoRender(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x2490B5A966DFL;
        long cfr_ignored_0 = 0x316097E54089B8EAL ^ l10;
        super(l11, "no-render", CategoryRegistry.m(), null, 4, null);
    }

    private final SettingGroup h(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x520142750FF4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)I.k((short)n10, this, X[0], (short)n11, n12);
    }

    private final boolean u(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x6252B7A62D1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)U.k((short)n10, this, X[1], (short)n11, n12);
    }

    private final boolean i(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x1637D36E1E8EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n10, this, X[WatermarkWidget], (short)n11, n12);
    }

    private final boolean Zl(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x6FC324592563L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)z.k((short)n10, this, X[3], (short)n11, n12);
    }

    private final boolean p(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0xD791D694753L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)r.k((short)n10, this, X[4], (short)n11, n12);
    }

    private final boolean C(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x10A4F68EF880L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, X[5], (short)n11, n12);
    }

    private final boolean c(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x17A0660567B7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x132CD5F74B040311L ^ l10;
        return (Boolean)y.k((short)n10, this, X[6], (short)n11, n12);
    }

    private final boolean Q(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x4225A801EC4AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x602312F2709B41B0L ^ l10;
        return (Boolean)s.k((short)n10, this, X[7], (short)n11, n12);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x9405898FE11L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x74DCAC5ED6575650L ^ l10;
        return (Boolean)e.k((short)n10, this, X[8], (short)n11, n12);
    }

    private final boolean M(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x1E46AB363D67L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x611B82BD891D9BFFL ^ l10;
        return (Boolean)l.k((short)n10, this, X[9], (short)n11, n12);
    }

    private final boolean Y(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ V;
        long l11 = l10 ^ 0x13C951EAAF8BL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x14563CBB9BA5CC2AL ^ l10;
        return (Boolean)C.k((short)n12, this, X[10], (short)n13, n14);
    }

    private final boolean T(char c10, int n10, short s10) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ V;
        long l11 = l10 ^ 0xC8F20970C6CL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x526AC686CAD8D923L ^ l10;
        return (Boolean)q.k((short)n11, this, X[11], (short)n12, n13);
    }

    private final boolean V(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x65D990ADFF74L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x5309DA8E7846C1F4L ^ l10;
        return (Boolean)S.k((short)n10, this, X[12], (short)n11, n12);
    }

    private final boolean A(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x759FFFE3168FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x6BD458A88DC9B69DL ^ l10;
        return (Boolean)x.k((short)n10, this, X[13], (short)n11, n12);
    }

    private final boolean K(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x6AAA1D54DD4CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x47ED62AEBCAE1CB7L ^ l10;
        return (Boolean)K.k((short)n10, this, X[14], (short)n11, n12);
    }

    private final SettingGroup y(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ V;
        long l11 = l10 ^ 0x703DB5947A2DL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x4422ACC4A1578DA9L ^ l10;
        return (SettingGroup)Y.k((short)n11, this, X[15], (short)n12, n13);
    }

    private final boolean J(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x1206A8DA873FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x1ED4640ED7F1D560L ^ l10;
        return (Boolean)i.k((short)n10, this, X[16], (short)n11, n12);
    }

    private final boolean w(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x6FA7BC2D681FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x74C4804D9ABBBBA4L ^ l10;
        return (Boolean)o.k((short)n10, this, X[17], (short)n11, n12);
    }

    private final boolean f(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x26D690978606L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x574B4BE97515A771L ^ l10;
        return (Boolean)b.k((short)n10, this, X[18], (short)n11, n12);
    }

    private final boolean W(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x5BC91FFBE12CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x4167F6CC43A0B9EBL ^ l10;
        return (Boolean)t.k((short)n10, this, X[19], (short)n11, n12);
    }

    private final boolean P(byte by2, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ V;
        long l11 = l10 ^ 0x2AF414E5AC65L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x37F41984E9BA12BEL ^ l10;
        return (Boolean)N.k((short)n12, this, X[20], (short)n13, n14);
    }

    private final boolean Zu(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x4BC575AC1544L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x105A4A46823B5A51L ^ l10;
        return (Boolean)L.k((short)n10, this, X[21], (short)n11, n12);
    }

    private final boolean L(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x423D330873B1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x58B5E9DB632F5DC4L ^ l10;
        return (Boolean)f.k((short)n10, this, X[22], (short)n11, n12);
    }

    private final boolean t(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x46893721321CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n10, this, X[NoRender.c("u", (int)8615, (long)(0xB60243D8A4D1E72L ^ l10))], (short)n11, n12);
    }

    private final boolean b(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x389B43020F1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x6D2EA8F007828B59L ^ l10;
        return (Boolean)R.k((short)n10, this, X[24], (short)n11, n12);
    }

    private final SettingGroup I(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x548E2247E90L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)O.k((short)n10, this, X[NoRender.c("u", (int)15093, (long)(0x68A0CBF5767E4987L ^ l10))], (short)n11, n12);
    }

    private final boolean m(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ V;
        long l11 = l10 ^ 0x5B229112E3F5L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x38930710C0F22110L ^ l10;
        return (Boolean)v.k((short)n12, this, X[26], (short)n13, n14);
    }

    private final boolean ZG(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x442567519E56L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)u.k((short)n10, this, X[NoRender.c("u", (int)27115, (long)(0x7409E343F4747A7BL ^ l10))], (short)n11, n12);
    }

    private final boolean d(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x1A045DFED4F4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x6FB3327A07671E73L ^ l10;
        return (Boolean)k.k((short)n10, this, X[28], (short)n11, n12);
    }

    private final boolean s(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x3F584FCC4A71L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x39FE0353B5CDD1F4L ^ l10;
        return (Boolean)A.k((short)n10, this, X[29], (short)n11, n12);
    }

    private final SettingGroup j(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x41ADA1417F29L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x5AB6F72F92DC14FL ^ l10;
        return (SettingGroup)P.k((short)n10, this, X[30], (short)n11, n12);
    }

    private final boolean H(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x3DB60847B2E9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x6730172601757A7CL ^ l10;
        return (Boolean)w.k((short)n10, this, X[31], (short)n11, n12);
    }

    private final boolean S(short s10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ V;
        long l11 = l10 ^ 0x1A1734636CBL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x4DBA6B8197B6DDCFL ^ l10;
        return (Boolean)B.k((short)n12, this, X[32], (short)n13, n14);
    }

    private final boolean R(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x273D72E87924L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x152EF1AB9CC23B29L ^ l10;
        return (Boolean)Q.k((short)n10, this, X[33], (short)n11, n12);
    }

    private final boolean r(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x2A336F426879L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x72391BC6E3150B5FL ^ l10;
        return (Boolean)M.k((short)n10, this, X[34], (short)n11, n12);
    }

    private final boolean k(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x4ADB6343167DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x76204566FD7930A3L ^ l10;
        return (Boolean)T.k((short)n10, this, X[35], (short)n11, n12);
    }

    private final boolean G(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ V;
        long l12 = l11 ^ 0x6302FC98697BL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        long cfr_ignored_0 = 0xDB7B5EEF8FB5CFAL ^ l11;
        return (Boolean)d.k((short)n10, this, X[36], (short)n11, n12);
    }

    private final SettingGroup U(short s10, int n10, char c10) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ V;
        long l11 = l10 ^ 0x29C22F2CDA39L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)m.k((short)n11, this, X[NoRender.c("u", (int)17070, (long)(0x15B09BB7D53A1545L ^ l10))], (short)n12, n13);
    }

    private final boolean v(long l10) {
        long l11 = (l10 = V ^ l10) ^ 0x706C4A26063L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x110F146A1AAAA9C8L ^ l10;
        return (Boolean)J.k((short)n10, this, X[38], (short)n11, n12);
    }

    @Flow
    private final void Z(ReceivePacket receivePacket) {
        block8: {
            boolean bl2;
            block7: {
                long l10 = V ^ 0x17FD02ADD9E6L;
                long l11 = l10 ^ 0x4FA732CFF677L;
                String string = "[Ljava.lang.String;@6afbe6a1";
                try {
                    try {
                        bl2 = receivePacket.getPacket() instanceof TitleS2CPacket;
                        if (string == null) break block7;
                        if (!bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = this.K(l11);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2) {
                    receivePacket.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void q(SignTextRenderEvent signTextRenderEvent) {
        block18: {
            block16: {
                boolean bl2;
                block20: {
                    HitResult hitResult;
                    String string;
                    int n10;
                    int n11;
                    int n12;
                    block19: {
                        block17: {
                            long l10;
                            long l11 = l10 = V ^ 0x4E8A158835CL;
                            long l12 = l11 ^ 0x1C2BE32C19F8L;
                            long l13 = l11 ^ 0x399CFAF32008L;
                            n12 = (int)(l13 >>> 48);
                            n11 = (int)(l13 << 16 >>> 48);
                            n10 = (int)(l13 << 32 >>> 32);
                            string = "[Ljava.lang.String;@6afbe6a1";
                            try {
                                try {
                                    try {
                                        if (!this.r(l12)) break block16;
                                        hitResult = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).crosshairTarget;
                                        if (string == null) break block17;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (hitResult == null) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                HitResult hitResult2 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).crosshairTarget;
                                hitResult = hitResult2;
                                Intrinsics.checkNotNull(hitResult2);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (string == null) break block19;
                                if (hitResult.getType() != HitResult.Type.BLOCK) break block18;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            hitResult = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).crosshairTarget;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            bl2 = hitResult instanceof BlockHitResult;
                            if (string == null) break block20;
                            if (!bl2) break block18;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        HitResult hitResult3 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).crosshairTarget;
                        Intrinsics.checkNotNull(hitResult3);
                        bl2 = Intrinsics.areEqual(hitResult3.getPos(), signTextRenderEvent.getPos());
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (!bl2) break block18;
            }
            return;
        }
        signTextRenderEvent.cancel();
    }

    @Flow
    private final void f(RenderArmorEvent renderArmorEvent) {
        long l10 = V ^ 0x3BE9BC19D96BL;
        long l11 = l10 ^ 0x23ED85CA87D3L;
        int n10 = (int)(l11 >>> 56);
        int n11 = (int)(l11 << 8 >>> 32);
        int n12 = (int)(l11 << 40 >>> 40);
        try {
            if (this.P((byte)n10, n11, n12)) {
                renderArmorEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void Z(MapRenderEvent mapRenderEvent) {
        long l10 = V ^ 0x4972F8E08B13L;
        long l11 = l10 ^ 0x4634DD91CB27L;
        try {
            if (this.H(l11)) {
                mapRenderEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void T(RenderFireOverlayEvent renderFireOverlayEvent) {
        long l10 = V ^ 0x3476263EADCEL;
        long l11 = l10 ^ 0x11266D0D38A4L;
        try {
            if (this.c(l11)) {
                renderFireOverlayEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void h(WeatherRenderEvent weatherRenderEvent) {
        long l10 = V ^ 0x454B61836AA2L;
        long l11 = l10 ^ 0x48E30379D20EL;
        try {
            if (this.s(l11)) {
                weatherRenderEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void N(RenderUnderwaterOverlayEvent renderUnderwaterOverlayEvent) {
        long l10 = V ^ 0x32509C6FCA5EL;
        long l11 = l10 ^ 0x42851958D4C9L;
        try {
            if (this.Q(l11)) {
                renderUnderwaterOverlayEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void O(RenderGuiBackgroundEvent renderGuiBackgroundEvent) {
        long l10 = V ^ 0x38B73598628EL;
        long l11 = l10 ^ 0x6C838399C3FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        try {
            if (this.T((char)n10, n11, (short)n12)) {
                renderGuiBackgroundEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void e(RenderInWallOverlayEvent renderInWallOverlayEvent) {
        long l10 = V ^ 0x1C9583363B76L;
        long l11 = l10 ^ 0x2725F69837BAL;
        try {
            if (this.e(l11)) {
                renderInWallOverlayEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void i(DarknessEffectEvent darknessEffectEvent) {
        long l10 = V ^ 0x16FF88BCB407L;
        long l11 = l10 ^ 0x6ED4C6C950A7L;
        try {
            if (this.k(l11)) {
                darknessEffectEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void r(RenderSpawnerEntityEvent renderSpawnerEntityEvent) {
        long l10 = V ^ 0x75276532C49EL;
        long l11 = l10 ^ 0x46763B420088L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        try {
            if (this.S((short)n10, n11, n12)) {
                renderSpawnerEntityEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void Q(NauseaRenderEvent nauseaRenderEvent) {
        long l10 = V ^ 0x3E95434428DDL;
        long l11 = l10 ^ 0x1223C544E767L;
        try {
            if (this.M(l11)) {
                nauseaRenderEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void f(StatusEffectsRenderEvent statusEffectsRenderEvent) {
        long l10 = V ^ 0x2B07BAE66977L;
        long l11 = l10 ^ 0xFC044BE8524L;
        try {
            if (this.i(l11)) {
                statusEffectsRenderEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void S(RenderPortalOverlayEvent renderPortalOverlayEvent) {
        long l10 = V ^ 0x62346AB3DED7L;
        long l11 = l10 ^ 0x5DBD5AEC6B59L;
        try {
            if (this.p(l11)) {
                renderPortalOverlayEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void t(RenderVignetteOverlayEvent renderVignetteOverlayEvent) {
        long l10 = V ^ 0x29BDD052FCD2L;
        long l11 = l10 ^ 0x748ED93D2B6CL;
        try {
            if (this.Zl(l11)) {
                renderVignetteOverlayEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void q(ScoreBoardRenderEvent scoreBoardRenderEvent) {
        long l10 = V ^ 0x32A55B3EF19L;
        long l11 = l10 ^ 0x5403E828E2B0L;
        try {
            if (this.V(l11)) {
                scoreBoardRenderEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void n(ItemNameRenderEvent itemNameRenderEvent) {
        long l10 = V ^ 0x2E5366458C99L;
        long l11 = l10 ^ 0x693CB49068CBL;
        try {
            if (this.A(l11)) {
                itemNameRenderEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void b(RenderFireOnEntityEvent renderFireOnEntityEvent) {
        long l10 = V ^ 0x126883A5BDE7L;
        long l11 = l10 ^ 0x7A5DC7B361EL;
        try {
            if (this.R(l11)) {
                renderFireOnEntityEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void g(BossBarRenderEvent bossBarRenderEvent) {
        long l10 = V ^ 0xAAB9E0660E2L;
        long l11 = l10 ^ 0x28FF45BE6ABFL;
        try {
            if (this.C(l11)) {
                bossBarRenderEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void Y(HurtTiltEvent hurtTiltEvent) {
        block8: {
            int n10;
            block7: {
                long l10;
                long l11 = l10 = V ^ 0x76578F6ABE4CL;
                long l12 = l11 ^ 0x6273CE287A14L;
                long l13 = l11 ^ 0x69B15E3C6DCBL;
                long l14 = l11 ^ 0x428289262E40L;
                String string = "[Ljava.lang.String;@6afbe6a1";
                try {
                    try {
                        n10 = this.u(l14);
                        if (string == null) break block7;
                        if (n10 == 0) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    float f10 = (float)Mc.f((long)l13).hurtTime - ProjectionUtil.A.s(l12) - 0.0f;
                    n10 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (n10 > 0) {
                    hurtTiltEvent.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void h(EntityAlphaEvent entityAlphaEvent) {
        block14: {
            EntityAlphaEvent entityAlphaEvent2;
            block16: {
                boolean bl2;
                long l10;
                block15: {
                    String string;
                    long l11;
                    block13: {
                        long l12;
                        long l13 = l12 = V ^ 0x5BDE2874D97EL;
                        l10 = l13 ^ 0x4438F9220AF9L;
                        long l14 = l13 ^ 0x2CF4CB417424L;
                        long l15 = l13 ^ 0x6E28C1E04BC0L;
                        l11 = l13 ^ 0x7DB6082D85EBL;
                        string = "[Ljava.lang.String;@6afbe6a1";
                        try {
                            try {
                                bl2 = this.Z(l14);
                                if (string == null) break block13;
                                if (!bl2) break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = this.v(l15);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (string == null) break block15;
                                if (!bl2) break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            entityAlphaEvent2 = entityAlphaEvent;
                            if (string != null) {
                            }
                            break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = Intrinsics.areEqual(entityAlphaEvent2.getPos(), this.W(l11, (Entity)Mc.f(l10)));
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (bl2) break block14;
                    entityAlphaEvent.setAlpha(Math.clamp((float)(Mc.f(l10).squaredDistanceTo(entityAlphaEvent.getPos()) / (double)3.0f) + 0.2f, 0.0f, 1.0f));
                    entityAlphaEvent2 = entityAlphaEvent;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            entityAlphaEvent2.cancel();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void C(RenderParticleEvent var1Fixall) {
        block58: {
            block67: {
                block66: {
                    block64: {
                        block62: {
                            block59: {
                                block60: {
                                    block61: {
                                        block56: {
                                            EnumHolder135 = var2_2 = NoRender.V ^ 106799339496454L;
                                            var4_3 = EnumHolder135 ^ 81184956170799L;
                                            var6_4 = EnumHolder135 ^ 8912501503991L;
                                            Proxy = EnumHolder135 ^ 9829377996078L;
                                            var8_5 = (int)(Proxy >>> 32);
                                            var9_6 = (int)(Proxy << 32 >>> 48);
                                            var10_7 = (int)(Proxy << 48 >>> 48);
                                            var11_8 = EnumHolder135 ^ 26351282555021L;
                                            var13_9 = EnumHolder135 ^ 23481435989191L;
                                            var15_10 = "[Ljava.lang.String;@6afbe6a1";
                                            try {
                                                block57: {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    ShaderManager = this.W(var6_4);
                                                                    if (var15_10 == null) break block56;
                                                                    if (!ShaderManager) break block57;
                                                                }
                                                                catch (NumberFormatException Internal36) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                ShaderManager = var1Fixall.getParticle() instanceof ElderGuardianParticle;
                                                                if (var15_10 == null) break block56;
                                                            }
                                                            catch (NumberFormatException ReflectionUtil156) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (!ShaderManager) break block57;
                                                        }
                                                        catch (NumberFormatException EnumHolder136) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var1Fixall.cancel();
                                                        if (var15_10 != null) break block58;
                                                    }
                                                    catch (NumberFormatException EnumHolder137) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                ShaderManager = this.m(var8_5, var9_6, (short)var10_7);
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (var15_10 == null) break block59;
                                                            if (ShaderManager) {
                                                            }
                                                            ** GOTO lbl102
                                                        }
                                                        catch (NumberFormatException RenderUtil08) {
                                                            throw new NumberFormatException();
                                                        }
                                                        ItemUtil10 = var1Fixall;
                                                        if (var15_10 == null) break block60;
                                                    }
                                                    catch (NumberFormatException v10) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (ItemUtil10.getParticle() instanceof ExplosionLargeParticle) break block61;
                                                }
                                                catch (NumberFormatException v11) {
                                                    throw new NumberFormatException();
                                                }
                                                ShaderManager = var1Fixall.getParticle() instanceof ExplosionSmokeParticle;
                                                if (var15_10 == null) break block59;
                                            }
                                            catch (NumberFormatException v12) {
                                                throw new NumberFormatException();
                                            }
                                            if (ShaderManager) {
                                            }
                                            ** GOTO lbl102
                                        }
                                        catch (NumberFormatException v13) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ItemUtil10 = var1Fixall;
                                }
                                try {
                                    ItemUtil10.cancel();
                                    if (var15_10 != null) break block58;
lbl102:
                                    // 3 sources

                                    ShaderManager = this.ZG(var11_8);
                                }
                                catch (NumberFormatException v14) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                block63: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (var15_10 == null) break block62;
                                                    if (!ShaderManager) break block63;
                                                }
                                                catch (NumberFormatException v15) {
                                                    throw new NumberFormatException();
                                                }
                                                ShaderManager = var1Fixall.getParticle() instanceof CampfireSmokeParticle;
                                                if (var15_10 == null) break block62;
                                            }
                                            catch (NumberFormatException v16) {
                                                throw new NumberFormatException();
                                            }
                                            if (!ShaderManager) break block63;
                                        }
                                        catch (NumberFormatException v17) {
                                            throw new NumberFormatException();
                                        }
                                        var1Fixall.cancel();
                                        if (var15_10 != null) break block58;
                                    }
                                    catch (NumberFormatException v18) {
                                        throw new NumberFormatException();
                                    }
                                }
                                ShaderManager = this.d(var4_3);
                            }
                            catch (NumberFormatException v19) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            block65: {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (var15_10 == null) break block64;
                                                if (!ShaderManager) break block65;
                                            }
                                            catch (NumberFormatException v20) {
                                                throw new NumberFormatException();
                                            }
                                            ShaderManager = var1Fixall.getParticle() instanceof BlockDustParticle;
                                            if (var15_10 == null) break block64;
                                        }
                                        catch (NumberFormatException v21) {
                                            throw new NumberFormatException();
                                        }
                                        if (!ShaderManager) break block65;
                                    }
                                    catch (NumberFormatException v22) {
                                        throw new NumberFormatException();
                                    }
                                    var1Fixall.cancel();
                                    if (var15_10 != null) break block58;
                                }
                                catch (NumberFormatException v23) {
                                    throw new NumberFormatException();
                                }
                            }
                            ShaderManager = this.t(var13_9);
                        }
                        catch (NumberFormatException v24) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (var15_10 == null) break block66;
                                if (!ShaderManager) break block58;
                            }
                            catch (NumberFormatException v25) {
                                throw new NumberFormatException();
                            }
                            v26 = var1Fixall;
                            if (var15_10 == null) break block67;
                        }
                        catch (NumberFormatException v27) {
                            throw new NumberFormatException();
                        }
                        ShaderManager = v26.getParticle() instanceof FireworksSparkParticle.FireworkParticle;
                    }
                    catch (NumberFormatException v28) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block68: {
                        try {
                            try {
                                if (ShaderManager) break block68;
                                v26 = var1Fixall;
                                if (var15_10 == null) break block67;
                            }
                            catch (NumberFormatException v29) {
                                throw new NumberFormatException();
                            }
                            if (!(v26.getParticle() instanceof FireworksSparkParticle.Flash)) break block58;
                        }
                        catch (NumberFormatException v30) {
                            throw new NumberFormatException();
                        }
                    }
                    v26 = var1Fixall;
                }
                catch (NumberFormatException v31) {
                    throw new NumberFormatException();
                }
            }
            v26.cancel();
        }
    }

    @Flow
    private final void x(ShouldRenderEntityEvent shouldRenderEntityEvent) {
        long l10 = V ^ 0x4EA3867AD42L;
        long l11 = l10 ^ 0x7F9013D3A54DL;
        try {
            if (this.S(shouldRenderEntityEvent.getEntity(), l11)) {
                shouldRenderEntityEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void A(RenderNameTagEvent renderNameTagEvent) {
        block8: {
            boolean bl2;
            block7: {
                long l10 = V ^ 0x4E63C1826D38L;
                long l11 = l10 ^ 0x7F1A5884BF14L;
                String string = "[Ljava.lang.String;@6afbe6a1";
                try {
                    try {
                        bl2 = renderNameTagEvent.getState() instanceof ArmorStandEntityRenderState;
                        if (string == null) break block7;
                        if (!bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = this.b(l11);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2) {
                    renderNameTagEvent.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void w(GetFogBufferEvent getFogBufferEvent) {
        long l10 = V ^ 0x346FD37B4786L;
        long l11 = l10 ^ 0x659D02D5DC20L;
        int n10 = (int)(l11 >>> 56);
        long l12 = l11 << 8 >>> 8;
        try {
            if (this.G((byte)n10, l12)) {
                getFogBufferEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void U(GetFogModifierEvent getFogModifierEvent) {
        long l10 = V ^ 0x6A3A37A8F728L;
        long l11 = l10 ^ 0x4B034B74AA7EL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        try {
            if (this.Y(n10, n11, (short)n12)) {
                getFogModifierEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void Z(@NotNull Render3DEvent event) {
        long l10 = V ^ 0x7199BA0A7EE1L;
        long l11 = l10 ^ 0x4615B635A3CBL;
        long cfr_ignored_0 = 0x643BFE7BEF9EAB32L ^ l10;
        Intrinsics.checkNotNullParameter(event, "event");
        String string = "[Ljava.lang.String;@6afbe6a1";
        try {
            GofraState.INSTANCE.setShouldRender(this.x(l11));
            if (string == null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-5890544666406982149L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean S(Object var1Fixall, long var2_2) {
        block81: {
            block82: {
                block79: {
                    block80: {
                        block77: {
                            block78: {
                                block75: {
                                    block73: {
                                        block74: {
                                            block71: {
                                                block72: {
                                                    block69: {
                                                        block70: {
                                                            block67: {
                                                                block68: {
                                                                    EnumHolder135 = var2_2 = NoRender.V ^ var2_2;
                                                                    var4_3 = EnumHolder135 ^ 39846984944558L;
                                                                    var6_4 = EnumHolder135 ^ 1523602271577L;
                                                                    var8_5 = EnumHolder135 ^ 111639594162414L;
                                                                    var10_6 = EnumHolder135 ^ 119234080161307L;
                                                                    var12_7 = EnumHolder135 ^ 59040860777568L;
                                                                    var14_8 = EnumHolder135 ^ 79248882615104L;
                                                                    var16_9 = ReflectionInterop.a("A", (long)719453675787209035L, (long)var2_2);
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    Proxy = var1Fixall instanceof EndCrystalEntity;
                                                                                    if (var16_9 == null) break block67;
                                                                                    if (!Proxy) break block68;
                                                                                }
                                                                                catch (NumberFormatException ShaderManager) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                Proxy = this.L(var8_5);
                                                                                Internal36 = var16_9;
                                                                                if (var2_2 >= 0L) {
                                                                                    if (Internal36 == null) break block67;
                                                                                }
                                                                                ** GOTO lbl51
                                                                            }
                                                                            catch (NumberFormatException ReflectionUtil156) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (!Proxy) break block68;
                                                                        }
                                                                        catch (NumberFormatException EnumHolder136) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        return true;
                                                                    }
                                                                    catch (NumberFormatException EnumHolder137) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                Proxy = var1Fixall instanceof ArmorStandEntity;
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            Internal36 = var16_9;
lbl51:
                                                                            // WatermarkWidget sources

                                                                            if (Internal36 == null) break block69;
                                                                            if (!Proxy) break block70;
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        Proxy = this.b(var4_3);
                                                                        RenderUtil08 = var16_9;
                                                                        if (var2_2 > 0L) {
                                                                            if (RenderUtil08 == null) break block69;
                                                                        }
                                                                        ** GOTO lbl87
                                                                    }
                                                                    catch (NumberFormatException ItemUtil10) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (!Proxy) break block70;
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
                                                        Proxy = var1Fixall instanceof ItemEntity;
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    RenderUtil08 = var16_9;
lbl87:
                                                                    // WatermarkWidget sources

                                                                    if (RenderUtil08 == null) break block71;
                                                                    if (!Proxy) break block72;
                                                                }
                                                                catch (NumberFormatException v12) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                Proxy = this.Zu(var10_6);
                                                                v13 = var16_9;
                                                                if (var2_2 >= 0L) {
                                                                    if (v13 == null) break block71;
                                                                }
                                                                ** GOTO lbl123
                                                            }
                                                            catch (NumberFormatException v14) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (!Proxy) break block72;
                                                        }
                                                        catch (NumberFormatException v15) {
                                                            throw new NumberFormatException();
                                                        }
                                                        return true;
                                                    }
                                                    catch (NumberFormatException v16) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                Proxy = var1Fixall instanceof EggEntity;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            v13 = var16_9;
lbl123:
                                                            // WatermarkWidget sources

                                                            if (v13 == null) break block73;
                                                            if (!Proxy) break block74;
                                                        }
                                                        catch (NumberFormatException v17) {
                                                            throw new NumberFormatException();
                                                        }
                                                        Proxy = this.f(var6_4);
                                                        v18 = var16_9;
                                                        if (var2_2 > 0L) {
                                                            if (v18 == null) break block73;
                                                        }
                                                        ** GOTO lbl159
                                                    }
                                                    catch (NumberFormatException v19) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (!Proxy) break block74;
                                                }
                                                catch (NumberFormatException v20) {
                                                    throw new NumberFormatException();
                                                }
                                                return true;
                                            }
                                            catch (NumberFormatException v21) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        Proxy = var1Fixall instanceof ExperienceBottleEntity;
                                    }
                                    try {
                                        block76: {
                                            try {
                                                try {
                                                    try {
                                                        v18 = var16_9;
lbl159:
                                                        // WatermarkWidget sources

                                                        if (var2_2 > 0L) {
                                                            if (v18 == null) break block75;
                                                            if (Proxy) break block76;
                                                        }
                                                        ** GOTO lbl192
                                                    }
                                                    catch (NumberFormatException v22) {
                                                        throw new NumberFormatException();
                                                    }
                                                    Proxy = var1Fixall instanceof ExperienceOrbEntity;
                                                    if (var16_9 == null) break block77;
                                                }
                                                catch (NumberFormatException v23) {
                                                    throw new NumberFormatException();
                                                }
                                                if (!Proxy) break block78;
                                            }
                                            catch (NumberFormatException v24) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        Proxy = this.J(var12_7);
                                    }
                                    catch (NumberFormatException v25) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        v18 = var16_9;
lbl192:
                                        // WatermarkWidget sources

                                        if (var2_2 > 0L) {
                                            if (v18 == null) break block77;
                                            if (!Proxy) break block78;
                                        }
                                        ** GOTO lbl214
                                    }
                                    catch (NumberFormatException v26) {
                                        throw new NumberFormatException();
                                    }
                                    return true;
                                }
                                catch (NumberFormatException v27) {
                                    throw new NumberFormatException();
                                }
                            }
                            Proxy = var1Fixall instanceof ArrowEntity;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        v18 = var16_9;
lbl214:
                                        // WatermarkWidget sources

                                        if (v18 == null) break block79;
                                        if (!Proxy) break block80;
                                    }
                                    catch (NumberFormatException v28) {
                                        throw new NumberFormatException();
                                    }
                                    Proxy = this.w(var14_8);
                                    v29 = var16_9;
                                    if (var2_2 > 0L) {
                                        if (v29 == null) break block79;
                                    }
                                    ** GOTO lbl250
                                }
                                catch (NumberFormatException v30) {
                                    throw new NumberFormatException();
                                }
                                if (!Proxy) break block80;
                            }
                            catch (NumberFormatException v31) {
                                throw new NumberFormatException();
                            }
                            return true;
                        }
                        catch (NumberFormatException v32) {
                            throw new NumberFormatException();
                        }
                    }
                    Proxy = var1Fixall instanceof SpectralArrowEntity;
                }
                try {
                    try {
                        try {
                            try {
                                v29 = var16_9;
lbl250:
                                // WatermarkWidget sources

                                if (v29 == null) break block81;
                                if (!Proxy) break block82;
                            }
                            catch (NumberFormatException v33) {
                                throw new NumberFormatException();
                            }
                            Proxy = this.w(var14_8);
                            if (var16_9 == null) break block81;
                        }
                        catch (NumberFormatException v34) {
                            throw new NumberFormatException();
                        }
                        if (!Proxy) break block82;
                    }
                    catch (NumberFormatException v35) {
                        throw new NumberFormatException();
                    }
                    return true;
                }
                catch (NumberFormatException v36) {
                    throw new NumberFormatException();
                }
            }
            Proxy = false;
        }
        return Proxy;
    }

    private final boolean x(long l10) {
        boolean bl2;
        block28: {
            block27: {
                block29: {
                    String string;
                    long l11;
                    long l12;
                    long l13;
                    long l14;
                    long l15;
                    block26: {
                        long l16 = l10 = V ^ l10;
                        long l17 = l16 ^ 0x2E98C4DAA1FDL;
                        l15 = l16 ^ 0x68CBBEE9DE8BL;
                        l14 = l16 ^ 0x4D949A4E787CL;
                        long l18 = l16 ^ 0x297F39D18DCBL;
                        l13 = l16 ^ 0x20877F75EB3EL;
                        l12 = l16 ^ 0x7944A2037945L;
                        l11 = l16 ^ 0x4E5B6F49665L;
                        string = "[Ljava.lang.String;@6afbe6a1";
                        try {
                            try {
                                bl2 = this.Z(l17);
                                if (string == null) break block26;
                                if (!bl2) break block27;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = this.L(l18);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (string == null) break block28;
                                                                if (bl2) break block29;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            bl2 = this.b(l15);
                                                            if (string == null) break block28;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (bl2) break block29;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    bl2 = this.Zu(l13);
                                                    if (string == null) break block28;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                if (bl2) break block29;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            bl2 = this.f(l14);
                                            if (string == null) break block28;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (bl2) break block29;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    bl2 = this.J(l12);
                                    if (string == null) break block28;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (bl2) break block29;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = this.w(l11);
                            if (string == null) break block28;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (!bl2) break block27;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
                break block28;
            }
            bl2 = false;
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
                        NoRender.V = KeyCombiner.a(-448832546494536768L, 7935396833906604282L, MethodHandles.lookup().lookupClass()).a(52726787766756L);
                        EnumHolder135 = var20 = NoRender.V ^ 1642923199482L;
                        var22Fixall = EnumHolder135 ^ 126656848918105L;
                        var24_2 = EnumHolder135 ^ 125494811756046L;
                        var26_3 = EnumHolder135 ^ 58269557006610L;
                        Proxy = EnumHolder135 ^ 74436572611338L;
                        var28_4 = (int)(Proxy >>> 48);
                        var29_5 = (int)(Proxy << 16 >>> 32);
                        var30_6 = (int)(Proxy << 48 >>> 48);
                        var31_7 = EnumHolder135 ^ 60225286047671L;
                        var33_8 = EnumHolder135 ^ 35871845645015L;
                        var35_9 = EnumHolder135 ^ 107270744143571L;
                        ShaderManager = EnumHolder135 ^ 28915997385502L;
                        var37_10 = (int)(ShaderManager >>> 48);
                        var38_11 = (int)(ShaderManager << 16 >>> 32);
                        var39_12 = (int)(ShaderManager << 48 >>> 48);
                        NoRender.gb = new HashMap<K, V>(13);
                        var11_13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_14 = 1; var12_14 < 8; ++var12_14) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_14] = (byte)(var20 << var12_14 * 8 >>> 56);
                        }
                        var11_13.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_15 = new String[119];
                        var16_16 = 0;
                        var15_17 = "co/\u0097\u00e7B\r\u0081h\u00b9\u00aa\u00e5\u00c3\u0092\u001f\u0091yV\u00ea}\u000f\u00ca\u0002$E\u00e9#\u00e7\u00e6-)\u0010 T\u00bf\u00fe\u0015\u0099\u0088\u00f9/\u00ff\u00d6>\u00acl\f\u0019~u\u00e9;.\u0000\u00c1s\u00c2\u00f5\u0013r\u009aE@\u00d9\u0082\u0010\u0085s\u009d\u0080\u00ae-X\u00c3\u00f8\u00be\u009ek-\u00c1\u00cb\u00e3 w\u00ea,|\u00e6\u00fc.\u00a5-\u008a\u0089\u00e4\u00cf\u00e5BM5\u00dd\u00e2's\u00c8;\u0086\u00cf\u00b1\u00bc)L\u00abc%\u0010\u0099\u0095\u00fe\u00fb\u00c9\u00dc\u0086S$\u00df\u001c\u00ee\u00c0\u00f2\u00a73 \u00a6\u00d3\u0006\u0086\u0000\u009cn\u008c\u008a\u00f5\u00b5f\u009a\u009e'B\u00b8\u00e8\u00a0\u0099M1\"o\u00de\u00a5\u00a1\u0083A\u0007\u00bc\u00d9 \u0014\u001d\u00ed\u00ca\u0091RT\u0015\u009c\u001e\u00ac\u0082D\u0015\u00ecM\u00af\u00a3\u00a4\u00b8F\u00f3\u00c1C6\u00ff\u00f7\u0089\u00d9\u00b8#\u00f9\u0018\u00ba\u00b7\u00ba\u00bc\u0087\u001f\bx\u00ad\u00aa\u00ae\u00d5\u00a1\u00d0\u0091\u00a0\u00e25]yH\u00b6)o(X\u00b5\u001e!EnBJ@\u00f6l_\u007f\u00cfZS\u00c5\u0003\u00a8\u00ee%\u00ae\u0013N\u00aa\u00ed_\u00ca\u0013-\u00d2\u0083\u00e6o\u00e5o\u00b88\u0000]\u0018\u00c1\u0080\u0003\u00afxA\u001b$?\u00e9j\u00a2g\u00c7\u00ef\u00eb7f\u00af\u0012\u000f\u00ac\u00cd& m\u00f7+\u0083\u00f1\u00b9\u0082\u00f6\u00dd\u009a\u00ff\u0086\u00d8\u00bd-\u00e1+\u00b5L\u00fb-Z\u00ce\u00cf\u00ac\u0014\u009a\u0097JZK~ \u0002\u00f1{\\\u00e4\u00db\u0093?\u00b3\u00a9\u0016\u00f5$\\\u0081\u00fc\u0097;\u00f6vX\u0091\u00a8\u00b8\u008c\u0011E\u0089Z\u00e3\u00f3\u0098(\u00b99\u00d6w\f\u00f6\u001e\u00be)T\u008e\u00e0\u00f3,\u000e\u009b\u00b7W\u0002\u00eel\u0019\u00a9S8\u00e8\u00fajH\u0095\u00e5\u00c3\u00a4\u00011_\u00b7C\u00f0k(\u00ea\u0002+G\u00edd\u0090\u00bc:l^i\u00b23K\u00f8p\u00f4\u0091;9\u0087\r,S(\u0016\u001b\u00eaE\u00af\u00df)\u00d8E\u00d8xy\u0005l \u00dd\u00cc\u0091`&j\nFE\u00185\u00d8\u00fc\u00e3\u00b5\u0019\u0015e\u009b\t,m\u00e3\u00b4\f\u00ff;F-\u00dfUB\u0010\u008b\u000eR\u00e3\u009ca?`\u00f7\"\u00bcX\u0081e\u0015\u00c7\u0010\u00c9\u00a7W\u00e0\u0092F\u00d60-\u00989\u00a2(\u0097\u00b5\u00a9(\u0002\u0011\u008e\u0013)\u00a7ji\u00e8\u00a2[\u00a0\u0014\u00deS\u0085\u00efM\u0015\u0085\u00f5]U\u00be\u00f3\u00f0\u00c5\u00a7(\u0083\u00a2\u00eaS\u00c10\u00cccf\u00976\u0010\u00daBEXx\u007fTP\u00eb\u00ec\u00ac\u0019G\u0083\u00e3\u0088\u0018\"\u001b{\u0085\u00f8}i#\u00ea\fyB\u00e8\u00a3\u009b\u00b1\u00a5\u00fd[\u00140!\u008a\u00c5\u0018[%\u00e8\u00a6I\u0089\u0000\u00bc\u00b3\u00a3\u00cf7V;z\u00ed\u00bd\u00cd\u00af3<7>\u00e4\u0018\u00c1z\u00ee\u00fcll\u0083\u0003\u0000\u00ee\u0015\u00b6\u008b\u00b8 \u0087\u000b\u00e2\u00da\u0098%\u00c9\u00a9\u00fe \u00e0\u00b4\u00e5]Q\u009a\u00c2\u000b\u009f\u001d\u00ae\u00a0*\u00ff3v\u00c0~\u0087_PK\u00b1\u00a7\u00c7\u00f81\u00fd\u0014vno\u0010P\u00f5P\u008bf\u00ce\"\u00fd.\b\u0005\u000e\u0082\u00ae\u0012\u00c0(b\u00fb\u00ae\u00b2\u00cb>qM\u001a\u00a6 \u00e3\u0016?\u00ce\u00fa2\\\u00da\u00cf\u008f\u00aay^8\u001c\"\u007f\u00e9\u0019.*\u00ff</\u00df\u008e\u00fd\u00ed\u00df(\u00b4\u00d57\u00dc\u0096o=<\u0006\u00c7\u00193\u0002\u0098\u009f\u00a6\u00bcX\u00c3\u00f5\u00ae\u00b0v_>$\u00f0\u00ef\u00cf\u00bb\u00d7\u00f4E\u0001\u000e\u00b4I\u00cd\u00d8\u00bf\u0010\u0094\u0019\u0095\u0011,\u0000v9\u0094Kas\u008a\u001f/G }\u0090\u00a2\u00af\u00fe6\u00b9*\u009b\u00de\u0010Z\u008d\u0011\u00fa\u00b2\u00c5w\u00ef\u007f\u00f5\u00dd\u000e\u00eb\u00f5\u001c\nN\u00cbZl%\u0010\u00bd\u008b`\u0092\u00dc\u0007\u00efmsP}[\u000e)\u00b9\u00c9\u0010G<\u00b7\u00b0\u00e3\u0088\u00fc\u00e1[sU\u00detj\u008d\u0097 GhZ\u00fb\u009e\u00f0\u0080\u0085\u00ae\u008e\u00b7\u00b9o\u00e5\u009b\u00f8\u00c9\u00f6\u00c3\u00a0]\u00ec\u008bc\u0089\u0016\u00f3M\u0015\u009d\u0006$ \bj\u00f5\u0098Z\u00d2\u00e0\u00f1\u00a0\u00c0\u0088u\u0097\u000f\u00be\u0087\u00a0\u00f371m\u00f4;\u00f6\u00f7\u0084\u00aa\u00f5MV|\u0098\u0018\u0081\u00cb\u0012d\u0014T\u00fbd<\u00d4,+\u009a^Bk\u0082\u00b0\u00edD\u0018\u00a8D-\u0018C.\u00e5d\u00aa\u00f2\u00d5\u0086\u0014\u00b0\u00ca3\u00d1\u00d3F\u0094\u00c0K\f\u0015s_\u009e=8\u00f9\u00e4Wx\u0001A\u00fa{\u00dbN\u008d6Fn\u00a4\u00b1\u0017\u0004\u00d1\u00c2\u00a6\u00e5\u0003_\u001c\u00db\u00f3\u0001<\u0019\u000fn*\u00d6\u00fb\fg\u0010x\u00efc\u00d0\u009a|\u009f\u0094y\u001c\u000br\u00f8\u0001\u001e\u00a2\u0015\u00a4\u0010b4\u0094X\u00bd\u00d3\u00d9\u000e\u008e\u007f\u00a4\u00c2\u009a\u00ff%h \u0010\u00da@q?\t\u00fd\f\u00d6\u00ee[\u0099|\u00ad^\u00f7\u0018\u00132\u00ac\u00bb\u00a4\u0001q\u00f7GCt\u00c9\u009f*[ \u000fg\u00be`Z\u000e5\u00a0i\u00033\u00b8s\u00d7X[\u008e4#\u00d7htjR;Xl\u00f6&\u0088v] \u00b3b\u0089\u0019\u00ba\u0006c\u00fa\u00e4\u0007\u00eb\u00f6\u00b7\u00ff\u00be}\u009b`KY\u00aa\u0092\u00f7\u009c\u00dcL_\u00d8\u00f7B\u00dd\u00f2\u0018\u00857\u009ae\u0007w@\u00bcm\u00a3a\u00ba\u00c0\u0002\u00e2n\u0088\u00ed\u00bc\u00bd\u00a3\u000f\u00c3\u0094 \u00ea+\u00da\u001f\u00b1\u00d7\u00b3-\u0012\u00a2\u0019\u00e7\u00f1S\u0011\"\u00d0\u00b8\u0099[205\u00fbk\u0001\u00f2\u00c1\u0003y[\u00b6\u0018\u00d6C\u0015\u00d5\t\u00c5\u00fb\u0093a\u001d\u0015\u0002\u00c2m9I\u00f5\u00a9\u008a\u00d3\u0098\u00dai\u00ef\u0010#\u0083@\u00ca\u00c0\u00b7\u00fc\u00edrp\u0088\u0090I8P\u008d\u0018\u0098k\u0096\u00b7\u00efdD/\u008fl\u0092\u00ee\u00a5\u00ff\nO\u00f8\u009fI\u000b\u00b8v\u00039 \u0090Vy\u00c96T\u00d2R`\u000f!\u0096\u00e7J\u00ee_\u009e\u0017\u0099\u0095=\u008e\u0080T\u0003\u009d\u001e\u001e6\u009a\u00b7\u00ee \u00fd\u00a4\u00e5\u00cf^\u0090v\u00ab`&\u00caOoiR\u0085,\u00ca\u0082\u007fNKb\u008c\u0019#\u00c4\u00a5\u008b\u00fe_\u00eb\u0010\u00b6l\u00a7\u00d3\u009b\u009e\u001f\u001c\u00ff\u00f4\u00cc\u009e\u00c0 \u001bT \u00f3\u0000\rz\u00f9%I<\u00cc\u00a1\u00a3\u00af\u00efU\u00d1\u0000F\u00faN\u0016\u009b\u00a0r\u0002z\u008a\u008b\u00b8\u00ea\u001bG\u009c \u00db\u008a0\u00b7A\u00f3\u00df\u00fer\u0093x\u0084\u0099\u00fak\u00e3=\u00c0\u001a0^\u00fcO\u0017\\\u00bf\u00116\u0082[\u0082\u009f8kq\u00f2\u0018\u008c\u001a\u00c2\u00cb\u0000\u00a9Y\u00edg\u0005c\b3j\u00a7=[\u0093\u0087\u00a3\u00f3\u00b8\u00a9\u0088\u00dd90\u0085\u00b3\u00cc+\u008e\u00cf\u001e^\u001boA\u0001\u00b1\u00d0z\u00d8oU\u00e9\u00d1\u0085\u001b\u00bc\u00c1<\u0010\u00d7U\u00cdZ\u001d\u00c0x\u00a1\u00f6r\u00b6J\u0004\u00fc\u00ac\u00de\u0010\u00a8\u008c&{\u00cd\u00e6N\u0080|\u00e0\u00a7\u00c4\u00c1X2\u008e ]\u00989,<\\t-\u0089\u00bf\u00d8\u00ad\u00b7q\u00e3\u0096m\u00cb\u00aaK\u00a1\u00aa}\u0012\u00c5\u00a1\u0094\u000b\u0003\u00ffZ=\u0010\u00a8Z\u00e4\u0083\u00f29\u00b2\u00dd\u00cfH!\u00cd\u0096\u00a3\u00deg(D\u00f4\u00fb#E>\u00e4w? \u00e1AM\u0094\u00fa\u00f9\u001b\u0002\u0081\u0085\u00b0\u0091\u00af\u00a9g\u000b!P\u00b9j\u00d0.\u0015P\u0088wdH\u0091\u00dc \u0099\u000et\u00da\u00b6!\u00f4\u0084_\u001e\u00cd;\u000f\u0081tYZ\u0011\u00e7Z\u0097\u00c3\u00f9\u00a8\u0019>\"\u00ac\u00d3\u00c8\u0010\u00c6 \u0082\u0089\n\u00ad\u00a8\u00cdG\u00f4\u00a43\u0084#<$\u0088\u00a3\u00b1\u0006!\bZ\u0011h\\0.\u00b2p\u00c4\u00d9E< \u001e\u00ae\u00a2\u00ec?$^\u00b6X\u00ee;\u00d8.\u0090\u00cfG{\u00e8\u00b3\u0088<E\u0087\u008e\u001b\u0013\u00bb|T >\u00de(\u00d4a\u00abt\u0084\u00be\u0096\u00a4\u0096=\u00d9\u0081GC\u0097Y\u00f0H\u0019\u00df\\{\u00f3\u0092\u00aa\u00c7\u00d8?l\u0082\u00dc\u001bN\u0012/\u0089\u00c5\u0002\u000f\u00c3(\u00c6\u00e6\u00e1]\u00fcE\u00ec+\u00d8\u00ce\u00c6\u0004\u00bf\u0014\u00bdK\u00c2\u00ec\u0085i\u00e9\u0093N\u00f0\n\u001f\u00d7\u0085\u00ebg\u00c6\u00f0\u00ad\u00b7z\u001cy\u00a7\u000b\u00c5 \u0005cO\u00d4^Ze\u0090XO\u00f1\u00e2m\u00f6\u001f\u008do2\u0012\u009aW\u0080]\u00ce\u001b/\u00d3\u00a5'\u009f\u00ecj\u0010^\b\u00df\u0000&R\u00a2\u00e0\u00b0\u0091W3@\u00fd\u0097\u00d4 \u00f3C_\u0016)wB\u00af\u0019\u0093\u00b60\u00fb\u0018U \u0005\u0015\u00c1\u000b\u0019\u0007y\u001dA\u00c69\"\u0087-(\u0094\u0018\u00f7\u00d4[w\u00ef,qQ\u00f7x*\u00b0C\u00ddE}N.\u009c\u00ce\u00a5%?\u009c\u0010=\u00a0\u0010\rs:\u00ac\u001f4\u0013\u00c0\u00e4\u0094\u00f0\u00deF \u00e7MQ\u0088\u0090\u0082U~\u0001\u00d3\u00db\u00ac22\u00f4\u00f5.\u00c9\u0018\u00d3\u0083\u00b6\u00fbA\u009b&\u0090N>}\u000eH\u0018\u00fa\u0092j\u0018\u0088\u00f6\u0084\u0001\u00b0\u00f4\u00b9w\\d\u00df!\u00fa\u0001\u0094\u00c9]\u0003\u0080X \u00ea\u001a\u009c\f\t\u00ee\u00fa\u00e7?#?Zm\u008b\u00d2\u0087\u0006Z\u00a6\u00cc\u00a6\u00fc\u00eb\u00c6\u0092@\u00e8K)M\u00d8b\u0018ae\u0000\u008d)\u00f8\u0093d@\u00a0\u0016\u0095\u00a65\"\u00f7p\u00ef\u001c\u001c\u009d\u0094\u0015\u00de\u0018e\u00f7\u0092PV\u00dc\u0089\u00f3,\u007f\u00af%?M\u00ac\u00df\u00c90n\u001cvG\u00e6\u0014\u0018UK_v;\u0083E\u00bb\u0092\u00b6\u0093\u0082\u0083\u00d08\u00c0o@$v\u00b7\u00a3\u0094\u00c1 \u00d6\u00e5\u00ae\u00e2\"\u00f9\u00cd=\u00ddk\u000e\u0097\u008e\u00f6\u0003\u00fb\u00e9\u00e2nU(\u00b8sZC \u0000H\u0086\u00a9\u00ef\u00b9 \u000b\u00c0\u009bs8G\u00f7\u0090\u00f7)\u00e4\u0015\u0089(\u00bb\u0090\u00b3\u00a9\u00d3\u00fc\\\u00ca\u0019\u00b4\u00bep\u00c9'\u0012\u00e8\u001b\u00c4 \u00e2X\u0010h\u0001$\u00e9\u00b1B\u00b1\u008a\u00cd\u0003q\u008d\u0094\u00bb\u00b7\u00ad\rs\u0004\u00cbjq\u00dd*\u001f\u00b2\u00f1\u00cb\u00bb\u0018(\u008d\u0018ECD\u00c9\u0094\u00b8\u00f7/,(\n\u0089I-\u00c3\u0015\u0096o\u00ba\u008d68\u00b3P\u0014\u00c0\u00a5\u00fa\u0096Tic\u0081\u0089\u0010\u00dc\u00e6H\u00bc\u00e2\u00f1a\u00bcp\u0002\t\u0087S\u00f4\u00a2PR\u0010|\u007f\u00cb\u0097rJ6\u00e3~\u00f6\u00c5\u0015\u00ccWa2\u00f7\u00b7!\u00fd\u00a6\u00baE\u008c\u00f7(.y\u009d\u00e0\u00b0=\u00c8TP\u00c0\b\u00be\u001eD\u00e1a\u00a7A\u00e5\u007f\u00aea|t\u00d0;ir\u00f11}\u001c\u00de\u00de\u0013\u00b3\u00ba\"\u00e900%q\u00cc\u00ab\u00d2\u0080\u00c5\u00d8\u00a7E\u000e\u008a\u00e2\u0093\u0096\u00992\u00c1\u0087o\u00a3\u00c7s\u00e3\u00b4\u00e4\u00b3EM\u0098JV\u00dc\u00e9\u0089\u00d4%\u0010=;t_D\u00f8\u00fe\u00d1\u00da\u00c2\u0018\u00e8\u00dc\u00df\u008a\u0080Q\\\u007fv\u009c\u00ee\u00f7\u00d1\u0095\u0082\u00a7\u0005\u00a1\u0012I\u0011\u00bd\u00c9t(]<\u00bb&\u00c0Y\u0007\u00ed\u0000\u00f1\u0084@\u00ce\u00db\u008c|>\u00bd;P\n3VU\r\u00af\u00c2\u0086\u00cc\u00cd\u00c1\u00d7\u00d3\u0092\u0080\u00dcM\u0017\u0017\u008c\u0018\u0094\u0002\u009d\u000b\u00d6\u0082\u00cf\u00d9^!\u009c\u0002\u00cejYP\u00c9=\u00f3\u00f6\u0088\u00a5\u00a81\u0018\u00c5\u00a2\u00f2\u00e8\b\u001d\u00a1Qss1=\u0086\u00d9Y'Y\u00d3\u001b\u00c8\u00c2\u001f\u0017k \u001fXW\u0090\u00e3\u009b\u00ec\u00baoG\u00c6s\u00bb\u00c2\u00a6r\u00a1U\u0014\u00a5\u0013*{q\u00d2nt\u00b4M\u00a2\u00a5\u00ee\u0018\u0007\"\u00fe\u00ae\u0081\u00e4\u00d8\u0081\u00d3v\u00d5NC\u001d\u00f2\u00db\u00ab*\u0080\"\u00ee\u00d7\u00ce\u00d88\u00f8\u00d6\u00bf\\\u00fe\u00d5\u00a7(O\u007f\u0093\u001cv\u00aa\u008a\u00f8\u00b5|\u00824\u008c\u0000]\u00a7=6\u00c0\u00f4\u009a\u00f2\u00ceC\u000bh\u001a\u0006q\u00b2\u00ee\u00f9\f\u009e1m\u00a8i\u00e2\u00bbc\u00ab\u0083\u00b8\u00c0LL\u0085 \u00a7\u009b\u00eb\u0018\u00abC\u00c5J\u00e6vI\u00b1\u0015\u0089\u00b1_\u00eaS\u00deM<9\u00c5\u00955\u00f6\u00ceL\u0011-\u009b8 %#O\u00be\u0083\u00c0\u00f0\u0089\u0098\u001f\u007f\u00d3v=\u0094\u00e5\u0016\u00a2\u00d2u\u00e1\u0012Y\u0014\u001fg\u00f1\u001b\b\u0088{C\u0018lC)\u00b0\u008b\u0083\u00e7\u00a7Q\u0013\r\u0005\u00cb\u0003\u0091\u00e1\u0007\"\u00acy\u00c6Q\u00c9\u00ed\u00100\u00d9\u00c7+B4\u00e7\u000e\u00d8#\u00f98\u00cb\u00e7\u0099\u00f5(_\u00a0=\u0014\u00b7\u00a5\u00aa\u0099Lk\u0002\u0001t5}\u00008\u00af%*\u00a3\u009a\u00f80\u00ad\u00a6\u00f5\u00e1Mw\u00cf\u008bMn\u000bv\u0007[^\u00a9(\u00f2\u00fe\u0080I\u00d1`GY\u0096\u008eq\u00e1\u001d\u00c5\u00ba\u00cb\u0082\u00d1\u0083\u0089m\\\u007f\u00c6\u00b5\u0007\u00d4\u009f\u001c\"YK\u0003\u0092\u001d\u00c0\u00f5\u008e\u00a2(8\u00d2\u00b2\u00e0\u00c8\u0003E\u00ec\u00b2\u009ay\u00e3\u0090\u0010;\u007f\u00a7\u0094\u00f2\u00e5mF\u00af-\u00ad\u0014\u00e1\u00ee\u0011\u0086\r\u00ccsfa\u00b0\u00ef4~\u0080\u00d5\u008c5MFF\n\u00b3q\u00b7-m\u00a6\u0081(\u00a4d\u0010\u00f2\u00eea\u000e\u0094Z\u00b2\u0095\u000e\u0000\u00c7w\u00b5\u00a3Q\u00bd \u0014{b\u00d1\u00af3\u00fa\u00040/\u00d4\u00a9\u00f1\u00edo=&o\u00f9\u00ae\u0095\u00116\u00ed\u0018\u00cb\u00cc\u00ae>\u0019\u00aby \u00ff\u0099\u00a5_\u00f2\u00cf\u00ed%O\u0011@\u00cdc\u00d7\u00a1$A\u00ce\u00f2\u00ed\u009a4\u00e5\u00a7uv\u00c7\u0097\u00d5?\u000bk [\u0014\u0001AmQ\u00c6\u0000\u00af\u0088j\u000f.\u00cd\u00ab\u00af]\u00b6W53\u00e6\u00d2r\u00a7\u00fd@$\u0015.\u008cA(\u0019Mm}\u0099\u0001\u00ca\u0094\u00a8\u00c9\u00b2C\u00dd\u00c0\u00be\u00aa\u00e4E\u00a6D \u00bf\u00bec:e\u008a\u00ceD\u00f7\u00a9\u00d1\r\u0002x(\u0094\u00a7\u00d7\u00b0 \u00c7`f\u00d2Gi\u00f1\u00d8e\u00adt}\u009b\u00c8\u0092\u00ce\u00f8E\u00bb\u00d9\u00d0\u0091\u00da\u00f9\u00a2V\u00be\u007f\u00d4\u00dc\u001d\u0005\u0010\u0019\u00bc\u0003\u001e\u00ff\u0014\u0010\u00bc\u00ce\u009b\u001c4\u009b\u0099\u0083\u000b\u0010\u00af\u00ebP\u00d9(\u00d2\u0006a\u00f0\u0081\u0088b\u0002\u00a0\u00f9r\u0010\u0002\u00ff\u00c0\u00c4\u0096\u009b:\u00d9\u00d1=\u00b3\u00d8\u00c0\u00b4\u00d3\u00e3 A\u00cb\u00a8<\u00198C\u009f\u0089\u00a0\u00e3\u008f\u008f\u00ca\u00eby\u00e4TP\u00a1Y$6w\u00cb\u0097\u00ef\u0016\u00a8\u00d1\u00bag a.\u0089\u0003\u00ea\u0001%\u00a1]wo\u00cd'*EM\u0019-8U\u00f3\u0015\u001d\u009e\u00fa\u00e2\u00b5\u0000\u00ac<Z\u00aa\u0010jm9\u00f2\u00c9_\u0097]\u00ee\u00a8#v\u00e6U\u00fa\u0081 \u0005V\u00fbtLK\u008c\u0098\\\u00c4v\u00bd\u001b\u0099\u0016\":\u00b7z\u0004\u00e9\u009c\u00f8\u00d8|\u008b\u007f\u0082\u00a8O^@\u0010z\t\u00c9\u00e1\u00c8\u0094\u00fd\u0088\u00f7\u00e5\u00d4\u00d7n\u00a1\u00efl \u00ab\u00b8\u00e0\u00a8\u00a0\u008a\u00d4\u009f\u00d4\u0082\u00dd\u00c1Y\u00f7\u00a7\u00c0[\u0099\t\u00a0\u00c6y\u00bb1\u009c*]y)\u00eaj\u00cb\u0010\u008c4\u009f\u001f\u0080\u00ae\u00d6\u00be]\u00de\u00c9\u00ce\nmE\u00c4\u0018\u00a1|hh\u00f3F\u00dfd\u0011T\u00f6`m\u00da\u00ca\u0098L #m]D\\\u00c5\u0010p\u001a\u00b1%h\u00cd\u00d8\u00c9#\u00ebdB{\u000e\u00f6W \u00a2_\u0098\u008c\u00ce\u00d7d\u00f9/\u00a44P\u001da\u00fa\u00af\u00a1O\u00dedm\u00fe\u0015'\u0018\u000b\u0003d\u00c1`C[\u0010\u000f\u00c0\u00d4\u0098\u009c\u00d9\u00f7bx\u00b9)\u00b6O9\u000fG \fZb\u001e\u00bb\u009e\u00e3Y\u00afe\u00c2\u00bb\u00b4c\u0006\u00d6\u00e7\u00bc.\b|\u00a1J\u00a3\"S\u008d\u001d\u00af\"\u00bd\u00a0 \u00bd\u0095B\u009f>\u00daXv>\u008cE\u00f1\u00be\u00d8\u0018d\n9;\u0015\u00ad\u0005\u00a8\u00e6(\u00fb\u00f5\u0096E[}\u00c7\u0010#\u00e8f\u00b1\u001f\u00c5\"\u00a5f\u00e9EP\u00d43\u0001\u00ee\u0010Sr\u0012\u0001\u00f0\u000b9\u00d3\u00ca8\u009c]\u00d8\u00b7b9\u0010S\u00ea;\u00d9\u0006\u00e7\u00ef\u009f\u00a1\u00cb\u00b6%\u00e2\r?\u000b";
                        var17_18 = "co/\u0097\u00e7B\r\u0081h\u00b9\u00aa\u00e5\u00c3\u0092\u001f\u0091yV\u00ea}\u000f\u00ca\u0002$E\u00e9#\u00e7\u00e6-)\u0010 T\u00bf\u00fe\u0015\u0099\u0088\u00f9/\u00ff\u00d6>\u00acl\f\u0019~u\u00e9;.\u0000\u00c1s\u00c2\u00f5\u0013r\u009aE@\u00d9\u0082\u0010\u0085s\u009d\u0080\u00ae-X\u00c3\u00f8\u00be\u009ek-\u00c1\u00cb\u00e3 w\u00ea,|\u00e6\u00fc.\u00a5-\u008a\u0089\u00e4\u00cf\u00e5BM5\u00dd\u00e2's\u00c8;\u0086\u00cf\u00b1\u00bc)L\u00abc%\u0010\u0099\u0095\u00fe\u00fb\u00c9\u00dc\u0086S$\u00df\u001c\u00ee\u00c0\u00f2\u00a73 \u00a6\u00d3\u0006\u0086\u0000\u009cn\u008c\u008a\u00f5\u00b5f\u009a\u009e'B\u00b8\u00e8\u00a0\u0099M1\"o\u00de\u00a5\u00a1\u0083A\u0007\u00bc\u00d9 \u0014\u001d\u00ed\u00ca\u0091RT\u0015\u009c\u001e\u00ac\u0082D\u0015\u00ecM\u00af\u00a3\u00a4\u00b8F\u00f3\u00c1C6\u00ff\u00f7\u0089\u00d9\u00b8#\u00f9\u0018\u00ba\u00b7\u00ba\u00bc\u0087\u001f\bx\u00ad\u00aa\u00ae\u00d5\u00a1\u00d0\u0091\u00a0\u00e25]yH\u00b6)o(X\u00b5\u001e!EnBJ@\u00f6l_\u007f\u00cfZS\u00c5\u0003\u00a8\u00ee%\u00ae\u0013N\u00aa\u00ed_\u00ca\u0013-\u00d2\u0083\u00e6o\u00e5o\u00b88\u0000]\u0018\u00c1\u0080\u0003\u00afxA\u001b$?\u00e9j\u00a2g\u00c7\u00ef\u00eb7f\u00af\u0012\u000f\u00ac\u00cd& m\u00f7+\u0083\u00f1\u00b9\u0082\u00f6\u00dd\u009a\u00ff\u0086\u00d8\u00bd-\u00e1+\u00b5L\u00fb-Z\u00ce\u00cf\u00ac\u0014\u009a\u0097JZK~ \u0002\u00f1{\\\u00e4\u00db\u0093?\u00b3\u00a9\u0016\u00f5$\\\u0081\u00fc\u0097;\u00f6vX\u0091\u00a8\u00b8\u008c\u0011E\u0089Z\u00e3\u00f3\u0098(\u00b99\u00d6w\f\u00f6\u001e\u00be)T\u008e\u00e0\u00f3,\u000e\u009b\u00b7W\u0002\u00eel\u0019\u00a9S8\u00e8\u00fajH\u0095\u00e5\u00c3\u00a4\u00011_\u00b7C\u00f0k(\u00ea\u0002+G\u00edd\u0090\u00bc:l^i\u00b23K\u00f8p\u00f4\u0091;9\u0087\r,S(\u0016\u001b\u00eaE\u00af\u00df)\u00d8E\u00d8xy\u0005l \u00dd\u00cc\u0091`&j\nFE\u00185\u00d8\u00fc\u00e3\u00b5\u0019\u0015e\u009b\t,m\u00e3\u00b4\f\u00ff;F-\u00dfUB\u0010\u008b\u000eR\u00e3\u009ca?`\u00f7\"\u00bcX\u0081e\u0015\u00c7\u0010\u00c9\u00a7W\u00e0\u0092F\u00d60-\u00989\u00a2(\u0097\u00b5\u00a9(\u0002\u0011\u008e\u0013)\u00a7ji\u00e8\u00a2[\u00a0\u0014\u00deS\u0085\u00efM\u0015\u0085\u00f5]U\u00be\u00f3\u00f0\u00c5\u00a7(\u0083\u00a2\u00eaS\u00c10\u00cccf\u00976\u0010\u00daBEXx\u007fTP\u00eb\u00ec\u00ac\u0019G\u0083\u00e3\u0088\u0018\"\u001b{\u0085\u00f8}i#\u00ea\fyB\u00e8\u00a3\u009b\u00b1\u00a5\u00fd[\u00140!\u008a\u00c5\u0018[%\u00e8\u00a6I\u0089\u0000\u00bc\u00b3\u00a3\u00cf7V;z\u00ed\u00bd\u00cd\u00af3<7>\u00e4\u0018\u00c1z\u00ee\u00fcll\u0083\u0003\u0000\u00ee\u0015\u00b6\u008b\u00b8 \u0087\u000b\u00e2\u00da\u0098%\u00c9\u00a9\u00fe \u00e0\u00b4\u00e5]Q\u009a\u00c2\u000b\u009f\u001d\u00ae\u00a0*\u00ff3v\u00c0~\u0087_PK\u00b1\u00a7\u00c7\u00f81\u00fd\u0014vno\u0010P\u00f5P\u008bf\u00ce\"\u00fd.\b\u0005\u000e\u0082\u00ae\u0012\u00c0(b\u00fb\u00ae\u00b2\u00cb>qM\u001a\u00a6 \u00e3\u0016?\u00ce\u00fa2\\\u00da\u00cf\u008f\u00aay^8\u001c\"\u007f\u00e9\u0019.*\u00ff</\u00df\u008e\u00fd\u00ed\u00df(\u00b4\u00d57\u00dc\u0096o=<\u0006\u00c7\u00193\u0002\u0098\u009f\u00a6\u00bcX\u00c3\u00f5\u00ae\u00b0v_>$\u00f0\u00ef\u00cf\u00bb\u00d7\u00f4E\u0001\u000e\u00b4I\u00cd\u00d8\u00bf\u0010\u0094\u0019\u0095\u0011,\u0000v9\u0094Kas\u008a\u001f/G }\u0090\u00a2\u00af\u00fe6\u00b9*\u009b\u00de\u0010Z\u008d\u0011\u00fa\u00b2\u00c5w\u00ef\u007f\u00f5\u00dd\u000e\u00eb\u00f5\u001c\nN\u00cbZl%\u0010\u00bd\u008b`\u0092\u00dc\u0007\u00efmsP}[\u000e)\u00b9\u00c9\u0010G<\u00b7\u00b0\u00e3\u0088\u00fc\u00e1[sU\u00detj\u008d\u0097 GhZ\u00fb\u009e\u00f0\u0080\u0085\u00ae\u008e\u00b7\u00b9o\u00e5\u009b\u00f8\u00c9\u00f6\u00c3\u00a0]\u00ec\u008bc\u0089\u0016\u00f3M\u0015\u009d\u0006$ \bj\u00f5\u0098Z\u00d2\u00e0\u00f1\u00a0\u00c0\u0088u\u0097\u000f\u00be\u0087\u00a0\u00f371m\u00f4;\u00f6\u00f7\u0084\u00aa\u00f5MV|\u0098\u0018\u0081\u00cb\u0012d\u0014T\u00fbd<\u00d4,+\u009a^Bk\u0082\u00b0\u00edD\u0018\u00a8D-\u0018C.\u00e5d\u00aa\u00f2\u00d5\u0086\u0014\u00b0\u00ca3\u00d1\u00d3F\u0094\u00c0K\f\u0015s_\u009e=8\u00f9\u00e4Wx\u0001A\u00fa{\u00dbN\u008d6Fn\u00a4\u00b1\u0017\u0004\u00d1\u00c2\u00a6\u00e5\u0003_\u001c\u00db\u00f3\u0001<\u0019\u000fn*\u00d6\u00fb\fg\u0010x\u00efc\u00d0\u009a|\u009f\u0094y\u001c\u000br\u00f8\u0001\u001e\u00a2\u0015\u00a4\u0010b4\u0094X\u00bd\u00d3\u00d9\u000e\u008e\u007f\u00a4\u00c2\u009a\u00ff%h \u0010\u00da@q?\t\u00fd\f\u00d6\u00ee[\u0099|\u00ad^\u00f7\u0018\u00132\u00ac\u00bb\u00a4\u0001q\u00f7GCt\u00c9\u009f*[ \u000fg\u00be`Z\u000e5\u00a0i\u00033\u00b8s\u00d7X[\u008e4#\u00d7htjR;Xl\u00f6&\u0088v] \u00b3b\u0089\u0019\u00ba\u0006c\u00fa\u00e4\u0007\u00eb\u00f6\u00b7\u00ff\u00be}\u009b`KY\u00aa\u0092\u00f7\u009c\u00dcL_\u00d8\u00f7B\u00dd\u00f2\u0018\u00857\u009ae\u0007w@\u00bcm\u00a3a\u00ba\u00c0\u0002\u00e2n\u0088\u00ed\u00bc\u00bd\u00a3\u000f\u00c3\u0094 \u00ea+\u00da\u001f\u00b1\u00d7\u00b3-\u0012\u00a2\u0019\u00e7\u00f1S\u0011\"\u00d0\u00b8\u0099[205\u00fbk\u0001\u00f2\u00c1\u0003y[\u00b6\u0018\u00d6C\u0015\u00d5\t\u00c5\u00fb\u0093a\u001d\u0015\u0002\u00c2m9I\u00f5\u00a9\u008a\u00d3\u0098\u00dai\u00ef\u0010#\u0083@\u00ca\u00c0\u00b7\u00fc\u00edrp\u0088\u0090I8P\u008d\u0018\u0098k\u0096\u00b7\u00efdD/\u008fl\u0092\u00ee\u00a5\u00ff\nO\u00f8\u009fI\u000b\u00b8v\u00039 \u0090Vy\u00c96T\u00d2R`\u000f!\u0096\u00e7J\u00ee_\u009e\u0017\u0099\u0095=\u008e\u0080T\u0003\u009d\u001e\u001e6\u009a\u00b7\u00ee \u00fd\u00a4\u00e5\u00cf^\u0090v\u00ab`&\u00caOoiR\u0085,\u00ca\u0082\u007fNKb\u008c\u0019#\u00c4\u00a5\u008b\u00fe_\u00eb\u0010\u00b6l\u00a7\u00d3\u009b\u009e\u001f\u001c\u00ff\u00f4\u00cc\u009e\u00c0 \u001bT \u00f3\u0000\rz\u00f9%I<\u00cc\u00a1\u00a3\u00af\u00efU\u00d1\u0000F\u00faN\u0016\u009b\u00a0r\u0002z\u008a\u008b\u00b8\u00ea\u001bG\u009c \u00db\u008a0\u00b7A\u00f3\u00df\u00fer\u0093x\u0084\u0099\u00fak\u00e3=\u00c0\u001a0^\u00fcO\u0017\\\u00bf\u00116\u0082[\u0082\u009f8kq\u00f2\u0018\u008c\u001a\u00c2\u00cb\u0000\u00a9Y\u00edg\u0005c\b3j\u00a7=[\u0093\u0087\u00a3\u00f3\u00b8\u00a9\u0088\u00dd90\u0085\u00b3\u00cc+\u008e\u00cf\u001e^\u001boA\u0001\u00b1\u00d0z\u00d8oU\u00e9\u00d1\u0085\u001b\u00bc\u00c1<\u0010\u00d7U\u00cdZ\u001d\u00c0x\u00a1\u00f6r\u00b6J\u0004\u00fc\u00ac\u00de\u0010\u00a8\u008c&{\u00cd\u00e6N\u0080|\u00e0\u00a7\u00c4\u00c1X2\u008e ]\u00989,<\\t-\u0089\u00bf\u00d8\u00ad\u00b7q\u00e3\u0096m\u00cb\u00aaK\u00a1\u00aa}\u0012\u00c5\u00a1\u0094\u000b\u0003\u00ffZ=\u0010\u00a8Z\u00e4\u0083\u00f29\u00b2\u00dd\u00cfH!\u00cd\u0096\u00a3\u00deg(D\u00f4\u00fb#E>\u00e4w? \u00e1AM\u0094\u00fa\u00f9\u001b\u0002\u0081\u0085\u00b0\u0091\u00af\u00a9g\u000b!P\u00b9j\u00d0.\u0015P\u0088wdH\u0091\u00dc \u0099\u000et\u00da\u00b6!\u00f4\u0084_\u001e\u00cd;\u000f\u0081tYZ\u0011\u00e7Z\u0097\u00c3\u00f9\u00a8\u0019>\"\u00ac\u00d3\u00c8\u0010\u00c6 \u0082\u0089\n\u00ad\u00a8\u00cdG\u00f4\u00a43\u0084#<$\u0088\u00a3\u00b1\u0006!\bZ\u0011h\\0.\u00b2p\u00c4\u00d9E< \u001e\u00ae\u00a2\u00ec?$^\u00b6X\u00ee;\u00d8.\u0090\u00cfG{\u00e8\u00b3\u0088<E\u0087\u008e\u001b\u0013\u00bb|T >\u00de(\u00d4a\u00abt\u0084\u00be\u0096\u00a4\u0096=\u00d9\u0081GC\u0097Y\u00f0H\u0019\u00df\\{\u00f3\u0092\u00aa\u00c7\u00d8?l\u0082\u00dc\u001bN\u0012/\u0089\u00c5\u0002\u000f\u00c3(\u00c6\u00e6\u00e1]\u00fcE\u00ec+\u00d8\u00ce\u00c6\u0004\u00bf\u0014\u00bdK\u00c2\u00ec\u0085i\u00e9\u0093N\u00f0\n\u001f\u00d7\u0085\u00ebg\u00c6\u00f0\u00ad\u00b7z\u001cy\u00a7\u000b\u00c5 \u0005cO\u00d4^Ze\u0090XO\u00f1\u00e2m\u00f6\u001f\u008do2\u0012\u009aW\u0080]\u00ce\u001b/\u00d3\u00a5'\u009f\u00ecj\u0010^\b\u00df\u0000&R\u00a2\u00e0\u00b0\u0091W3@\u00fd\u0097\u00d4 \u00f3C_\u0016)wB\u00af\u0019\u0093\u00b60\u00fb\u0018U \u0005\u0015\u00c1\u000b\u0019\u0007y\u001dA\u00c69\"\u0087-(\u0094\u0018\u00f7\u00d4[w\u00ef,qQ\u00f7x*\u00b0C\u00ddE}N.\u009c\u00ce\u00a5%?\u009c\u0010=\u00a0\u0010\rs:\u00ac\u001f4\u0013\u00c0\u00e4\u0094\u00f0\u00deF \u00e7MQ\u0088\u0090\u0082U~\u0001\u00d3\u00db\u00ac22\u00f4\u00f5.\u00c9\u0018\u00d3\u0083\u00b6\u00fbA\u009b&\u0090N>}\u000eH\u0018\u00fa\u0092j\u0018\u0088\u00f6\u0084\u0001\u00b0\u00f4\u00b9w\\d\u00df!\u00fa\u0001\u0094\u00c9]\u0003\u0080X \u00ea\u001a\u009c\f\t\u00ee\u00fa\u00e7?#?Zm\u008b\u00d2\u0087\u0006Z\u00a6\u00cc\u00a6\u00fc\u00eb\u00c6\u0092@\u00e8K)M\u00d8b\u0018ae\u0000\u008d)\u00f8\u0093d@\u00a0\u0016\u0095\u00a65\"\u00f7p\u00ef\u001c\u001c\u009d\u0094\u0015\u00de\u0018e\u00f7\u0092PV\u00dc\u0089\u00f3,\u007f\u00af%?M\u00ac\u00df\u00c90n\u001cvG\u00e6\u0014\u0018UK_v;\u0083E\u00bb\u0092\u00b6\u0093\u0082\u0083\u00d08\u00c0o@$v\u00b7\u00a3\u0094\u00c1 \u00d6\u00e5\u00ae\u00e2\"\u00f9\u00cd=\u00ddk\u000e\u0097\u008e\u00f6\u0003\u00fb\u00e9\u00e2nU(\u00b8sZC \u0000H\u0086\u00a9\u00ef\u00b9 \u000b\u00c0\u009bs8G\u00f7\u0090\u00f7)\u00e4\u0015\u0089(\u00bb\u0090\u00b3\u00a9\u00d3\u00fc\\\u00ca\u0019\u00b4\u00bep\u00c9'\u0012\u00e8\u001b\u00c4 \u00e2X\u0010h\u0001$\u00e9\u00b1B\u00b1\u008a\u00cd\u0003q\u008d\u0094\u00bb\u00b7\u00ad\rs\u0004\u00cbjq\u00dd*\u001f\u00b2\u00f1\u00cb\u00bb\u0018(\u008d\u0018ECD\u00c9\u0094\u00b8\u00f7/,(\n\u0089I-\u00c3\u0015\u0096o\u00ba\u008d68\u00b3P\u0014\u00c0\u00a5\u00fa\u0096Tic\u0081\u0089\u0010\u00dc\u00e6H\u00bc\u00e2\u00f1a\u00bcp\u0002\t\u0087S\u00f4\u00a2PR\u0010|\u007f\u00cb\u0097rJ6\u00e3~\u00f6\u00c5\u0015\u00ccWa2\u00f7\u00b7!\u00fd\u00a6\u00baE\u008c\u00f7(.y\u009d\u00e0\u00b0=\u00c8TP\u00c0\b\u00be\u001eD\u00e1a\u00a7A\u00e5\u007f\u00aea|t\u00d0;ir\u00f11}\u001c\u00de\u00de\u0013\u00b3\u00ba\"\u00e900%q\u00cc\u00ab\u00d2\u0080\u00c5\u00d8\u00a7E\u000e\u008a\u00e2\u0093\u0096\u00992\u00c1\u0087o\u00a3\u00c7s\u00e3\u00b4\u00e4\u00b3EM\u0098JV\u00dc\u00e9\u0089\u00d4%\u0010=;t_D\u00f8\u00fe\u00d1\u00da\u00c2\u0018\u00e8\u00dc\u00df\u008a\u0080Q\\\u007fv\u009c\u00ee\u00f7\u00d1\u0095\u0082\u00a7\u0005\u00a1\u0012I\u0011\u00bd\u00c9t(]<\u00bb&\u00c0Y\u0007\u00ed\u0000\u00f1\u0084@\u00ce\u00db\u008c|>\u00bd;P\n3VU\r\u00af\u00c2\u0086\u00cc\u00cd\u00c1\u00d7\u00d3\u0092\u0080\u00dcM\u0017\u0017\u008c\u0018\u0094\u0002\u009d\u000b\u00d6\u0082\u00cf\u00d9^!\u009c\u0002\u00cejYP\u00c9=\u00f3\u00f6\u0088\u00a5\u00a81\u0018\u00c5\u00a2\u00f2\u00e8\b\u001d\u00a1Qss1=\u0086\u00d9Y'Y\u00d3\u001b\u00c8\u00c2\u001f\u0017k \u001fXW\u0090\u00e3\u009b\u00ec\u00baoG\u00c6s\u00bb\u00c2\u00a6r\u00a1U\u0014\u00a5\u0013*{q\u00d2nt\u00b4M\u00a2\u00a5\u00ee\u0018\u0007\"\u00fe\u00ae\u0081\u00e4\u00d8\u0081\u00d3v\u00d5NC\u001d\u00f2\u00db\u00ab*\u0080\"\u00ee\u00d7\u00ce\u00d88\u00f8\u00d6\u00bf\\\u00fe\u00d5\u00a7(O\u007f\u0093\u001cv\u00aa\u008a\u00f8\u00b5|\u00824\u008c\u0000]\u00a7=6\u00c0\u00f4\u009a\u00f2\u00ceC\u000bh\u001a\u0006q\u00b2\u00ee\u00f9\f\u009e1m\u00a8i\u00e2\u00bbc\u00ab\u0083\u00b8\u00c0LL\u0085 \u00a7\u009b\u00eb\u0018\u00abC\u00c5J\u00e6vI\u00b1\u0015\u0089\u00b1_\u00eaS\u00deM<9\u00c5\u00955\u00f6\u00ceL\u0011-\u009b8 %#O\u00be\u0083\u00c0\u00f0\u0089\u0098\u001f\u007f\u00d3v=\u0094\u00e5\u0016\u00a2\u00d2u\u00e1\u0012Y\u0014\u001fg\u00f1\u001b\b\u0088{C\u0018lC)\u00b0\u008b\u0083\u00e7\u00a7Q\u0013\r\u0005\u00cb\u0003\u0091\u00e1\u0007\"\u00acy\u00c6Q\u00c9\u00ed\u00100\u00d9\u00c7+B4\u00e7\u000e\u00d8#\u00f98\u00cb\u00e7\u0099\u00f5(_\u00a0=\u0014\u00b7\u00a5\u00aa\u0099Lk\u0002\u0001t5}\u00008\u00af%*\u00a3\u009a\u00f80\u00ad\u00a6\u00f5\u00e1Mw\u00cf\u008bMn\u000bv\u0007[^\u00a9(\u00f2\u00fe\u0080I\u00d1`GY\u0096\u008eq\u00e1\u001d\u00c5\u00ba\u00cb\u0082\u00d1\u0083\u0089m\\\u007f\u00c6\u00b5\u0007\u00d4\u009f\u001c\"YK\u0003\u0092\u001d\u00c0\u00f5\u008e\u00a2(8\u00d2\u00b2\u00e0\u00c8\u0003E\u00ec\u00b2\u009ay\u00e3\u0090\u0010;\u007f\u00a7\u0094\u00f2\u00e5mF\u00af-\u00ad\u0014\u00e1\u00ee\u0011\u0086\r\u00ccsfa\u00b0\u00ef4~\u0080\u00d5\u008c5MFF\n\u00b3q\u00b7-m\u00a6\u0081(\u00a4d\u0010\u00f2\u00eea\u000e\u0094Z\u00b2\u0095\u000e\u0000\u00c7w\u00b5\u00a3Q\u00bd \u0014{b\u00d1\u00af3\u00fa\u00040/\u00d4\u00a9\u00f1\u00edo=&o\u00f9\u00ae\u0095\u00116\u00ed\u0018\u00cb\u00cc\u00ae>\u0019\u00aby \u00ff\u0099\u00a5_\u00f2\u00cf\u00ed%O\u0011@\u00cdc\u00d7\u00a1$A\u00ce\u00f2\u00ed\u009a4\u00e5\u00a7uv\u00c7\u0097\u00d5?\u000bk [\u0014\u0001AmQ\u00c6\u0000\u00af\u0088j\u000f.\u00cd\u00ab\u00af]\u00b6W53\u00e6\u00d2r\u00a7\u00fd@$\u0015.\u008cA(\u0019Mm}\u0099\u0001\u00ca\u0094\u00a8\u00c9\u00b2C\u00dd\u00c0\u00be\u00aa\u00e4E\u00a6D \u00bf\u00bec:e\u008a\u00ceD\u00f7\u00a9\u00d1\r\u0002x(\u0094\u00a7\u00d7\u00b0 \u00c7`f\u00d2Gi\u00f1\u00d8e\u00adt}\u009b\u00c8\u0092\u00ce\u00f8E\u00bb\u00d9\u00d0\u0091\u00da\u00f9\u00a2V\u00be\u007f\u00d4\u00dc\u001d\u0005\u0010\u0019\u00bc\u0003\u001e\u00ff\u0014\u0010\u00bc\u00ce\u009b\u001c4\u009b\u0099\u0083\u000b\u0010\u00af\u00ebP\u00d9(\u00d2\u0006a\u00f0\u0081\u0088b\u0002\u00a0\u00f9r\u0010\u0002\u00ff\u00c0\u00c4\u0096\u009b:\u00d9\u00d1=\u00b3\u00d8\u00c0\u00b4\u00d3\u00e3 A\u00cb\u00a8<\u00198C\u009f\u0089\u00a0\u00e3\u008f\u008f\u00ca\u00eby\u00e4TP\u00a1Y$6w\u00cb\u0097\u00ef\u0016\u00a8\u00d1\u00bag a.\u0089\u0003\u00ea\u0001%\u00a1]wo\u00cd'*EM\u0019-8U\u00f3\u0015\u001d\u009e\u00fa\u00e2\u00b5\u0000\u00ac<Z\u00aa\u0010jm9\u00f2\u00c9_\u0097]\u00ee\u00a8#v\u00e6U\u00fa\u0081 \u0005V\u00fbtLK\u008c\u0098\\\u00c4v\u00bd\u001b\u0099\u0016\":\u00b7z\u0004\u00e9\u009c\u00f8\u00d8|\u008b\u007f\u0082\u00a8O^@\u0010z\t\u00c9\u00e1\u00c8\u0094\u00fd\u0088\u00f7\u00e5\u00d4\u00d7n\u00a1\u00efl \u00ab\u00b8\u00e0\u00a8\u00a0\u008a\u00d4\u009f\u00d4\u0082\u00dd\u00c1Y\u00f7\u00a7\u00c0[\u0099\t\u00a0\u00c6y\u00bb1\u009c*]y)\u00eaj\u00cb\u0010\u008c4\u009f\u001f\u0080\u00ae\u00d6\u00be]\u00de\u00c9\u00ce\nmE\u00c4\u0018\u00a1|hh\u00f3F\u00dfd\u0011T\u00f6`m\u00da\u00ca\u0098L #m]D\\\u00c5\u0010p\u001a\u00b1%h\u00cd\u00d8\u00c9#\u00ebdB{\u000e\u00f6W \u00a2_\u0098\u008c\u00ce\u00d7d\u00f9/\u00a44P\u001da\u00fa\u00af\u00a1O\u00dedm\u00fe\u0015'\u0018\u000b\u0003d\u00c1`C[\u0010\u000f\u00c0\u00d4\u0098\u009c\u00d9\u00f7bx\u00b9)\u00b6O9\u000fG \fZb\u001e\u00bb\u009e\u00e3Y\u00afe\u00c2\u00bb\u00b4c\u0006\u00d6\u00e7\u00bc.\b|\u00a1J\u00a3\"S\u008d\u001d\u00af\"\u00bd\u00a0 \u00bd\u0095B\u009f>\u00daXv>\u008cE\u00f1\u00be\u00d8\u0018d\n9;\u0015\u00ad\u0005\u00a8\u00e6(\u00fb\u00f5\u0096E[}\u00c7\u0010#\u00e8f\u00b1\u001f\u00c5\"\u00a5f\u00e9EP\u00d43\u0001\u00ee\u0010Sr\u0012\u0001\u00f0\u000b9\u00d3\u00ca8\u009c]\u00d8\u00b7b9\u0010S\u00ea;\u00d9\u0006\u00e7\u00ef\u009f\u00a1\u00cb\u00b6%\u00e2\r?\u000b".length();
                        var14_19 = 32;
                        var13_20 = -1;
lbl37:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_20;
                            ReflectionUtil157 = var15_17.substring(EnumHolder137, EnumHolder137 + var14_19);
                            RenderUtil08 = -1;
                            break block18;
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_15[var16_16++] = NoRender.b(var19_21).intern();
                            if ((var13_20 += var14_19) < var17_18) {
                                var14_19 = var15_17.charAt(var13_20);
                                ** continue;
                            }
                            var15_17 = "a\u001cIW],@\u0081\u00ad\u00c3\u00b1\u0000\u0005\n\u0086\u00b2-\u00db\u00c3\u009e45\u00e5\u0084N\f]\u00d8\u00a0\u009cbi P\u0093\u0083\u00e6\\s\u00f2\u00e8\u00d6\b\r\u00a47\u00f1\u0099F\u00cb\u00ce\u00da>\u00df\u00a6e\u00e0\u00e6\u00c0\u0088p@\u00b5\u000e\u000f";
                            var17_18 = "a\u001cIW],@\u0081\u00ad\u00c3\u00b1\u0000\u0005\n\u0086\u00b2-\u00db\u00c3\u009e45\u00e5\u0084N\f]\u00d8\u00a0\u009cbi P\u0093\u0083\u00e6\\s\u00f2\u00e8\u00d6\b\r\u00a47\u00f1\u0099F\u00cb\u00ce\u00da>\u00df\u00a6e\u00e0\u00e6\u00c0\u0088p@\u00b5\u000e\u000f".length();
                            var14_19 = 32;
                            var13_20 = -1;
lbl51:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_20;
                                ReflectionUtil157 = var15_17.substring(ItemUtil10, ItemUtil10 + var14_19);
                                RenderUtil08 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl56:
                        // 1 sources

                        while (true) {
                            var18_15[var16_16++] = NoRender.b(var19_21).intern();
                            if ((var13_20 += var14_19) < var17_18) {
                                var14_19 = var15_17.charAt(var13_20);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_21 = var11_13.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl68:
                        // 1 sources

                        ** continue;
                    }
                }
                NoRender.ab = var18_15;
                NoRender.fb = new String[119];
                NoRender.jb = new HashMap<K, V>(13);
                var0_22 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var1_23 = 1; var1_23 < 8; ++var1_23) {
                    v12 = v12;
                    v12[var1_23] = (byte)(var20 << var1_23 * 8 >>> 56);
                }
                var0_22.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_24 = new long[67];
                var3_25 = 0;
                var4_26 = "\u00e0\u00f9\u0004\u0083\u008c\u0093?[\u00b4\u00a3\\\u0086\u00f63>\u0088mY\u00d5\u00c7\u00e7\u0001q \u00a2&\u001ey\u00ba\u00c2\u00d7\u0080-?\u00f7G\u00e9E.\u00d0%!\u00a6}\u00bfG\u0011\u00d5\u009e\u00ccw\u0080\u00fdQ\u007f\u001f\u0085\u00de\u00c3\u00a8\u00a3|Q,\u008f\u00b4\u0004\u0080\u00e8\u00f4\u0010 \u00cf\u00d0P\u00bc\u009a\u001d\u00c3\t\u000bfv\u001d\u00b1EIV\u00aex\u00e5\u0016\b1'y\u00bc\u008f\u00f0&\u00b9\u0084g\t\u00c7#KMXT\u00f1\u00ac#\u001dQ,\u00b3]\u008f\u0004(K\u00ac\u0092O\u0019\u0093\u00a9^\u0018\u009f\u00a3;\u0005\u000ef\u00e6\u0003\u001d\u00aad8\u00cb\u00fd,\u00fea\u0094d\u00c8^)\u00a4\u00e2\u00e2|Y\b{\u00c0N\u00d1\u00ab\u00c9\u009di\u000f\u00bd(p\u0016_\u00a7\u00a8\u00c2D\u0014\t\u0080\u0017i\u00d3\u00ba\u00c0w\u00a2d\u0001\u00f92\u00d4\u00fdBH5\u00b79\u00ce\u009c\u00beh_\u0010\u00a2\u00f1\u00f7\u00c7\u00dd\u0015|MDw\u00a7*\u00e0\u001fy\u00e35\u001b-\u00bf\u00bf\u007f!D\u00b4h\u0000)\u0003\u0019\u0085G\u00ec1P\u00e07\u00e4\u009ad\u001d\u00de\u001d\u00f0\"\u0091\u00cc\u00e9\u00b3\u00d2~\u0010\u007f\u00df\u0092 1\u00cb\u0088\u00d3\u00d9\u009f4\u001bv\u00c9\u00cc\u0016k\u00d0\u00fe\u0089r\u009f\u0093z\u00fa\u0015FzMo?U\u00b7\u0014\u0082:>\u00f3\u00be\u00e1\u00ecv\u00f3\u00d0\u0004 \u0097\u0019\u0015\u00e4\r+%i\u00d5\u00f4\u00c8cp\u00aa_\u00ca\u001b\u00a6y\u00ceh\u00c9\u001ar\u00afHO^\u0094=\u00b6P\u0095\u00ac\u00f0\n\u0013\u00df\u00ee\u00ae\u00ffL\u00db\u00fcY\u00df\u00b9\u00ef\u00da\u00c5\u0002\u00a5\u0016\u009a\u00d1\u0099k\u00b9\u00e4\u00e6\u001a\u0000\u00f6\u00d6\u00e1\u00ca\u00e3\u00e4Z\u0091v\u0010+\u000f.w\u00f0\u00f3\u00b1\u00c8]\u0089\u00f8\u00b0\u00c6\\e\u00f7\u00fd/A\u00a5\u00de\u00abkw\u00d8o\u0081Z\u00e3\u00bbM\u0088\u00d1X\r\u00c3x\u00a4\t\u00c4\u00a3X\u00b4K\u0091\u00cf\u00f9\u0080\u00ac\u00b2\u0012\u00de\u008e\u009au\u00d0\u00976\u00a3U'\u00feGI\u00c2\u00a8\u00c6\u00f1\u0019\u00d5m\u00ad\u0018(Sw\u00c4\u001b\u00b4\u00ad\u0080\u00bdQ-\u00f8\u00cf>\u00a6\u0097\u00e4\u00b7\u0013\u001e\u00f1:DQO\u00bc\u00cd\u00f9\u00be\u00bfN\u0081\u00f4W=\u00da\u00b7\u0092d\u0095\u00c0\u00a7m\u0092\u00e1\u0001\u00f93\"u\u009b\u001d6^\u001a\u0012%d\u0091\u0083\u00d5J=\u00902\u00e4\u00ef2\u00bf.KTn\u00a0";
                var5_27 = "\u00e0\u00f9\u0004\u0083\u008c\u0093?[\u00b4\u00a3\\\u0086\u00f63>\u0088mY\u00d5\u00c7\u00e7\u0001q \u00a2&\u001ey\u00ba\u00c2\u00d7\u0080-?\u00f7G\u00e9E.\u00d0%!\u00a6}\u00bfG\u0011\u00d5\u009e\u00ccw\u0080\u00fdQ\u007f\u001f\u0085\u00de\u00c3\u00a8\u00a3|Q,\u008f\u00b4\u0004\u0080\u00e8\u00f4\u0010 \u00cf\u00d0P\u00bc\u009a\u001d\u00c3\t\u000bfv\u001d\u00b1EIV\u00aex\u00e5\u0016\b1'y\u00bc\u008f\u00f0&\u00b9\u0084g\t\u00c7#KMXT\u00f1\u00ac#\u001dQ,\u00b3]\u008f\u0004(K\u00ac\u0092O\u0019\u0093\u00a9^\u0018\u009f\u00a3;\u0005\u000ef\u00e6\u0003\u001d\u00aad8\u00cb\u00fd,\u00fea\u0094d\u00c8^)\u00a4\u00e2\u00e2|Y\b{\u00c0N\u00d1\u00ab\u00c9\u009di\u000f\u00bd(p\u0016_\u00a7\u00a8\u00c2D\u0014\t\u0080\u0017i\u00d3\u00ba\u00c0w\u00a2d\u0001\u00f92\u00d4\u00fdBH5\u00b79\u00ce\u009c\u00beh_\u0010\u00a2\u00f1\u00f7\u00c7\u00dd\u0015|MDw\u00a7*\u00e0\u001fy\u00e35\u001b-\u00bf\u00bf\u007f!D\u00b4h\u0000)\u0003\u0019\u0085G\u00ec1P\u00e07\u00e4\u009ad\u001d\u00de\u001d\u00f0\"\u0091\u00cc\u00e9\u00b3\u00d2~\u0010\u007f\u00df\u0092 1\u00cb\u0088\u00d3\u00d9\u009f4\u001bv\u00c9\u00cc\u0016k\u00d0\u00fe\u0089r\u009f\u0093z\u00fa\u0015FzMo?U\u00b7\u0014\u0082:>\u00f3\u00be\u00e1\u00ecv\u00f3\u00d0\u0004 \u0097\u0019\u0015\u00e4\r+%i\u00d5\u00f4\u00c8cp\u00aa_\u00ca\u001b\u00a6y\u00ceh\u00c9\u001ar\u00afHO^\u0094=\u00b6P\u0095\u00ac\u00f0\n\u0013\u00df\u00ee\u00ae\u00ffL\u00db\u00fcY\u00df\u00b9\u00ef\u00da\u00c5\u0002\u00a5\u0016\u009a\u00d1\u0099k\u00b9\u00e4\u00e6\u001a\u0000\u00f6\u00d6\u00e1\u00ca\u00e3\u00e4Z\u0091v\u0010+\u000f.w\u00f0\u00f3\u00b1\u00c8]\u0089\u00f8\u00b0\u00c6\\e\u00f7\u00fd/A\u00a5\u00de\u00abkw\u00d8o\u0081Z\u00e3\u00bbM\u0088\u00d1X\r\u00c3x\u00a4\t\u00c4\u00a3X\u00b4K\u0091\u00cf\u00f9\u0080\u00ac\u00b2\u0012\u00de\u008e\u009au\u00d0\u00976\u00a3U'\u00feGI\u00c2\u00a8\u00c6\u00f1\u0019\u00d5m\u00ad\u0018(Sw\u00c4\u001b\u00b4\u00ad\u0080\u00bdQ-\u00f8\u00cf>\u00a6\u0097\u00e4\u00b7\u0013\u001e\u00f1:DQO\u00bc\u00cd\u00f9\u00be\u00bfN\u0081\u00f4W=\u00da\u00b7\u0092d\u0095\u00c0\u00a7m\u0092\u00e1\u0001\u00f93\"u\u009b\u001d6^\u001a\u0012%d\u0091\u0083\u00d5J=\u00902\u00e4\u00ef2\u00bf.KTn\u00a0".length();
                var2_28 = 0;
                while (true) {
                    var7_29 = var4_26.substring(var2_28, var2_28 += 8).getBytes("ISO-8859-1");
                    v13 = var6_24;
                    v14 = var3_25++;
                    v15 = ((long)var7_29[0] & 255L) << 56 | ((long)var7_29[1] & 255L) << 48 | ((long)var7_29[WatermarkWidget] & 255L) << 40 | ((long)var7_29[3] & 255L) << 32 | ((long)var7_29[4] & 255L) << 24 | ((long)var7_29[5] & 255L) << 16 | ((long)var7_29[6] & 255L) << 8 | (long)var7_29[7] & 255L;
                    v16 = -1;
                    break block20;
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_28 < var5_27) ** continue;
                    var4_26 = "\u0014z\u00fbD\u00c4L\u00b9J\u00fe\u0087\u00b7\u0007\u00a8\u008d~\f";
                    var5_27 = "\u0014z\u00fbD\u00c4L\u00b9J\u00fe\u0087\u00b7\u0007\u00a8\u008d~\f".length();
                    var2_28 = 0;
                    while (true) {
                        var7_29 = var4_26.substring(var2_28, var2_28 += 8).getBytes("ISO-8859-1");
                        v13 = var6_24;
                        v14 = var3_25++;
                        v15 = ((long)var7_29[0] & 255L) << 56 | ((long)var7_29[1] & 255L) << 48 | ((long)var7_29[WatermarkWidget] & 255L) << 40 | ((long)var7_29[3] & 255L) << 32 | ((long)var7_29[4] & 255L) << 24 | ((long)var7_29[5] & 255L) << 16 | ((long)var7_29[6] & 255L) << 8 | (long)var7_29[7] & 255L;
                        v16 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl108:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_28 < var5_27) ** continue;
                    break block21;
                    break;
                }
            }
            var8_30 = v15;
            var10_31 = var0_22.doFinal(new byte[]{(byte)(var8_30 >>> 56), (byte)(var8_30 >>> 48), (byte)(var8_30 >>> 40), (byte)(var8_30 >>> 32), (byte)(var8_30 >>> 24), (byte)(var8_30 >>> 16), (byte)(var8_30 >>> 8), (byte)var8_30});
            v17 = ((long)var10_31[0] & 255L) << 56 | ((long)var10_31[1] & 255L) << 48 | ((long)var10_31[WatermarkWidget] & 255L) << 40 | ((long)var10_31[3] & 255L) << 32 | ((long)var10_31[4] & 255L) << 24 | ((long)var10_31[5] & 255L) << 16 | ((long)var10_31[6] & 255L) << 8 | (long)var10_31[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl121:
                // 1 sources

                ** continue;
            }
        }
        NoRender.hb = var6_24;
        NoRender.ib = new Integer[67];
        4559730338874010613L ^ var20;
        var40_32 = new KProperty[39];
        9211250049699384445L ^ var20;
        3066150715662350074L ^ var20;
        var40_32[0] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "screen", "getScreen()Lsu/catlean/SettingGroup;", 0));
        3467997312452283390L ^ var20;
        3548851129765461565L ^ var20;
        var40_32[1] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "hurtCam", "getHurtCam()Z", 0));
        1675373310111715841L ^ var20;
        4568758101745713274L ^ var20;
        var40_32[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "potions", "getPotions()Z", 0));
        7033871480993539527L ^ var20;
        6478965146279943097L ^ var20;
        var40_32[3] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "vignette", "getVignette()Z", 0));
        6442104343678198959L ^ var20;
        8027821709255650602L ^ var20;
        var40_32[4] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "portal", "getPortal()Z", 0));
        8659118340308581765L ^ var20;
        2938073519673679347L ^ var20;
        var40_32[5] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "bossbar", "getBossbar()Z", 0));
        504724144936299927L ^ var20;
        26716730608266432L ^ var20;
        1832461359849325753L ^ var20;
        var40_32[6] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "fireOverlay", "getFireOverlay()Z", 0));
        9129655470105800150L ^ var20;
        1511380535859425019L ^ var20;
        6281661148366383717L ^ var20;
        var40_32[7] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "waterOverlay", "getWaterOverlay()Z", 0));
        5254081222625912869L ^ var20;
        4621711870895946379L ^ var20;
        6712249806699627252L ^ var20;
        var40_32[8] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "blockOverlay", "getBlockOverlay()Z", 0));
        6425688415870869673L ^ var20;
        1346733510312762076L ^ var20;
        7493383413330797387L ^ var20;
        var40_32[9] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "nausea", "getNausea()Z", 0));
        6614236318071636779L ^ var20;
        332809079323488941L ^ var20;
        3221150212055531630L ^ var20;
        var40_32[10] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "blindness", "getBlindness()Z", 0));
        982952462508646142L ^ var20;
        8944476406808346178L ^ var20;
        4290622485869804351L ^ var20;
        var40_32[11] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "guiBackGround", "getGuiBackGround()Z", 0));
        6462236919921346997L ^ var20;
        9072840604867866120L ^ var20;
        8061866997397646566L ^ var20;
        var40_32[12] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "noScoreBoard", "getNoScoreBoard()Z", 0));
        5372764882924608293L ^ var20;
        5885809202101031945L ^ var20;
        6595455145757756984L ^ var20;
        var40_32[13] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "hotbarItemName", "getHotbarItemName()Z", 0));
        6264035285232698111L ^ var20;
        4102518122296242427L ^ var20;
        5962105914725457182L ^ var20;
        var40_32[14] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "antiTitle", "getAntiTitle()Z", 0));
        5829022234977301244L ^ var20;
        3163800027248596781L ^ var20;
        4061903818531878749L ^ var20;
        var40_32[15] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "entities", "getEntities()Lsu/catlean/SettingGroup;", 0));
        907815575067689695L ^ var20;
        5306645130459601770L ^ var20;
        4477787519031486016L ^ var20;
        var40_32[16] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "xp", "getXp()Z", 0));
        1091446701940594670L ^ var20;
        2174071211212727892L ^ var20;
        7008334949208532756L ^ var20;
        var40_32[17] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "arrows", "getArrows()Z", 0));
        290396650785321192L ^ var20;
        6367530088508241509L ^ var20;
        1808714417895105036L ^ var20;
        var40_32[18] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "eggs", "getEggs()Z", 0));
        8772862975859727698L ^ var20;
        5338501913333378605L ^ var20;
        7518642060547061007L ^ var20;
        var40_32[19] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "elderGuardian", "getElderGuardian()Z", 0));
        5339835626114333248L ^ var20;
        4648809869573215801L ^ var20;
        6182355108890062028L ^ var20;
        var40_32[20] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "armor", "getArmor()Z", 0));
        1449625887671037415L ^ var20;
        570125883432867593L ^ var20;
        1781401938315850219L ^ var20;
        var40_32[21] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "items", "getItems()Z", 0));
        6173340593743811207L ^ var20;
        2795905290908966441L ^ var20;
        6268015858995656457L ^ var20;
        var40_32[22] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "crystals", "getCrystals()Z", 0));
        7897354308832160286L ^ var20;
        5873079834411536512L ^ var20;
        8705801074936846217L ^ var20;
        var40_32[23] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "fireworks", "getFireworks()Z", 0));
        7074698029680450217L ^ var20;
        6803740481019617659L ^ var20;
        7320074634696014220L ^ var20;
        var40_32[24] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "noArmorStands", "getNoArmorStands()Z", 0));
        7473704830023260289L ^ var20;
        8030641854284347786L ^ var20;
        7965291166246764770L ^ var20;
        var40_32[25] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "particles", "getParticles()Lsu/catlean/SettingGroup;", 0));
        3188725544679766266L ^ var20;
        6274998052072608456L ^ var20;
        3578541217526067972L ^ var20;
        var40_32[26] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "explosions", "getExplosions()Z", 0));
        8563190990372357164L ^ var20;
        5282502626487810551L ^ var20;
        1063241115601539342L ^ var20;
        var40_32[27] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "campFire", "getCampFire()Z", 0));
        8057848297265244211L ^ var20;
        4877662798257598645L ^ var20;
        5596582147056741363L ^ var20;
        var40_32[28] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "breakParticles", "getBreakParticles()Z", 0));
        3659292361866586256L ^ var20;
        6609449986339515684L ^ var20;
        6165997641283301908L ^ var20;
        var40_32[29] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "noWeather", "getNoWeather()Z", 0));
        5945963466444425143L ^ var20;
        5551610767709209126L ^ var20;
        4889453142163135064L ^ var20;
        var40_32[30] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "world", "getWorld()Lsu/catlean/SettingGroup;", 0));
        3894438684976548282L ^ var20;
        7130453908689323626L ^ var20;
        3418260755035084145L ^ var20;
        var40_32[31] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "maps", "getMaps()Z", 0));
        8361013445884286646L ^ var20;
        3079613554273979507L ^ var20;
        3967469174708371038L ^ var20;
        var40_32[32] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "spawnerEntity", "getSpawnerEntity()Z", 0));
        245077666924125080L ^ var20;
        8553984969286012624L ^ var20;
        8176850108406610717L ^ var20;
        var40_32[33] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "fireEntity", "getFireEntity()Z", 0));
        6657803535530286565L ^ var20;
        4286915051306687748L ^ var20;
        8854899796221276275L ^ var20;
        var40_32[34] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "signText", "getSignText()Z", 0));
        3103361157683683955L ^ var20;
        7955581991510739459L ^ var20;
        6041060082257365364L ^ var20;
        var40_32[35] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "darkness", "getDarkness()Z", 0));
        9132326976356522083L ^ var20;
        3670369656520304097L ^ var20;
        78495189486472148L ^ var20;
        var40_32[36] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "fog", "getFog()Z", 0));
        7437772896313112800L ^ var20;
        3923987409863781217L ^ var20;
        2068746189176259683L ^ var20;
        var40_32[37] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "other", "getOther()Lsu/catlean/SettingGroup;", 0));
        7372858731423016382L ^ var20;
        5245735245301749558L ^ var20;
        4138011796609254546L ^ var20;
        var40_32[38] = Reflection.property1(new PropertyReference1Impl(NoRender.class, "antiPlayerCollision", "getAntiPlayerCollision()Z", 0));
        NoRender.X = var40_32;
        NoRender.g = new NoRender(var22Fixall);
        3318736235586981630L ^ var20;
        NoRender.I = SettingFactory.G(NoRender.g, "screen", EnumHolder108.BOOLS, null, var26_3, 4, null);
        7196654528492727362L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.U = SettingFactory.R(NoRender.g, "hurt-cam", true, NoRender.g.h(var35_9), null, 8, var33_8, null);
        7309442303084429108L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.n = SettingFactory.R(NoRender.g, "potions", false, NoRender.g.h(var35_9), null, 8, var33_8, null);
        3575897070856200178L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.z = SettingFactory.R(NoRender.g, "vignette", true, NoRender.g.h(var35_9), null, 8, var33_8, null);
        1816028176281235059L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.r = SettingFactory.R(NoRender.g, "portal", true, NoRender.g.h(var35_9), null, 8, var33_8, null);
        5223083391378302047L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.c = SettingFactory.R(NoRender.g, "bossbar", false, NoRender.g.h(var35_9), null, 8, var33_8, null);
        2220149363621085701L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.y = SettingFactory.R(NoRender.g, "fire-overlay", false, NoRender.g.h(var35_9), null, 8, var33_8, null);
        7087563945545557353L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.s = SettingFactory.R(NoRender.g, "water-overlay", false, NoRender.g.h(var35_9), null, 8, var33_8, null);
        7534140950659846101L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.e = SettingFactory.R(NoRender.g, "block-overlay", false, NoRender.g.h(var35_9), null, 8, var33_8, null);
        5296851030610708913L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.l = SettingFactory.R(NoRender.g, "nausea", false, NoRender.g.h(var35_9), null, 8, var33_8, null);
        9136405297871434708L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.C = SettingFactory.R(NoRender.g, "blindness", false, NoRender.g.h(var35_9), null, 8, var33_8, null);
        7852088798664990251L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.q = SettingFactory.R(NoRender.g, "gui-back-ground", true, NoRender.g.h(var35_9), null, 8, var33_8, null);
        4761483686442898301L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.S = SettingFactory.R(NoRender.g, "no-score-board", true, NoRender.g.h(var35_9), null, 8, var33_8, null);
        2160198562968343249L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.x = SettingFactory.R(NoRender.g, "hotbar-item-name", false, NoRender.g.h(var35_9), null, 8, var33_8, null);
        7704212903897106423L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.K = SettingFactory.R(NoRender.g, "anti-title", false, NoRender.g.h(var35_9), null, 8, var33_8, null);
        3404898569031890067L ^ var20;
        NoRender.Y = SettingFactory.G(NoRender.g, "entities", EnumHolder108.BOOLS, null, var26_3, 4, null);
        7145643126351161642L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.i = SettingFactory.R(NoRender.g, "xp", false, NoRender.g.y((char)var28_4, var29_5, (char)var30_6), null, 8, var33_8, null);
        8223767713890715716L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.o = SettingFactory.R(NoRender.g, "arrows", false, NoRender.g.y((char)var28_4, var29_5, (char)var30_6), null, 8, var33_8, null);
        3390967489133317839L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.b = SettingFactory.R(NoRender.g, "eggs", false, NoRender.g.y((char)var28_4, var29_5, (char)var30_6), null, 8, var33_8, null);
        540684323700308190L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.t = SettingFactory.R(NoRender.g, "guardian", false, NoRender.g.y((char)var28_4, var29_5, (char)var30_6), null, 8, var33_8, null);
        4667944385120789142L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.N = SettingFactory.R(NoRender.g, "armor", false, NoRender.g.y((char)var28_4, var29_5, (char)var30_6), null, 8, var33_8, null);
        2313676472810712840L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.L = SettingFactory.R(NoRender.g, "items", false, NoRender.g.y((char)var28_4, var29_5, (char)var30_6), null, 8, var33_8, null);
        8963938102843693376L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.f = SettingFactory.R(NoRender.g, "crystals", false, NoRender.g.y((char)var28_4, var29_5, (char)var30_6), null, 8, var33_8, null);
        3176847272521862164L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.W = SettingFactory.R(NoRender.g, "fireworks", false, NoRender.g.y((char)var28_4, var29_5, (char)var30_6), null, 8, var33_8, null);
        979266943357449338L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.R = SettingFactory.R(NoRender.g, "no-armor-stands", false, NoRender.g.y((char)var28_4, var29_5, (char)var30_6), null, 8, var33_8, null);
        6568223246580507914L ^ var20;
        NoRender.O = SettingFactory.G(NoRender.g, "particles", EnumHolder108.BOOLS, null, var26_3, 4, null);
        5313630140333070507L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.v = SettingFactory.R(NoRender.g, "explosions", true, NoRender.g.I(var31_7), null, 8, var33_8, null);
        2475914484272549009L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.u = SettingFactory.R(NoRender.g, "camp-fire", false, NoRender.g.I(var31_7), null, 8, var33_8, null);
        8541487678820910255L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.k = SettingFactory.R(NoRender.g, "break-particles", true, NoRender.g.I(var31_7), null, 8, var33_8, null);
        1994881521939970220L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.A = SettingFactory.R(NoRender.g, "no-weather", false, NoRender.g.I(var31_7), null, 8, var33_8, null);
        3454812942099736088L ^ var20;
        NoRender.P = SettingFactory.G(NoRender.g, "world", EnumHolder108.BOOLS, null, var26_3, 4, null);
        6828122850994779384L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.w = SettingFactory.R(NoRender.g, "maps", false, NoRender.DiscordRpcAssets.j(var24_2), null, 8, var33_8, null);
        6711990582245545329L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.B = SettingFactory.R(NoRender.g, "spawner-entity", false, NoRender.DiscordRpcAssets.j(var24_2), null, 8, var33_8, null);
        1873914146688701858L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.Q = SettingFactory.R(NoRender.g, "fire-HighJump-entity", true, NoRender.DiscordRpcAssets.j(var24_2), null, 8, var33_8, null);
        5036350214420420031L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.M = SettingFactory.R(NoRender.g, "sign-text", false, NoRender.DiscordRpcAssets.j(var24_2), null, 8, var33_8, null);
        8183891245244565487L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.T = SettingFactory.R(NoRender.g, "darkness", false, NoRender.DiscordRpcAssets.j(var24_2), null, 8, var33_8, null);
        3439684034233100006L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.d = SettingFactory.R(NoRender.g, "fog", false, NoRender.DiscordRpcAssets.j(var24_2), null, 8, var33_8, null);
        333324809488950168L ^ var20;
        NoRender.m = SettingFactory.G(NoRender.g, "other", EnumHolder108.BOOLS, null, var26_3, 4, null);
        6270257991295159980L ^ var20;
        8420878829718012139L ^ var20;
        NoRender.J = SettingFactory.R(NoRender.g, "anti-player-collision", true, NoRender.g.U((short)var37_10, var38_11, (char)var39_12), null, 8, var33_8, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1C75;
        if (UniformBuffer[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])EnumHolder53.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    EnumHolder53.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/NoRender", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = CrystalDamageCalc[n11].getBytes("ISO-8859-1");
            NoRender.fb[n11] = NoRender.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return UniformBuffer[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = NoRender.a(n10, l10);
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
            throw new RuntimeException("su/catlean/NoRender" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7F2E;
        if (PolygonRenderPass[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = ODEWc[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])jb.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    jb.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/NoRender", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            NoRender.ib[n11] = n12;
        }
        return PolygonRenderPass[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = NoRender.b(n10, l10);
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
            throw new RuntimeException("su/catlean/NoRender" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NoRender.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NoRender.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

