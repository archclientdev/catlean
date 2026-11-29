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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.WindowFramebuffer;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil01;
import su.catlean.api.event.events.render.CrystalRenderEvent;
import su.catlean.api.event.events.render.CrystalYOffsetEvent;
import su.catlean.api.event.events.render.FrameBufferEvent;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.render.SetCrystalScaleEvent;
import su.catlean.api.event.events.world.CrystalCreateEvent;
import su.catlean.GuiUtil17;
import su.catlean.EnumHolder46;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder62;
import su.catlean.EnumHolder77;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EspRenderer;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.SettingFactory;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.Easing;
import su.catlean.RenderUtil09;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class CrystalChams
extends ModuleBase {
    @NotNull
    public static final CrystalChams w;
    static final KProperty[] O;
    @NotNull
    private static final LambdaFn36 V;
    @NotNull
    private static final BooleanSetting q;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final BooleanSetting Y;
    @NotNull
    private static final BooleanSetting U;
    @NotNull
    private static final LambdaFn41 B;
    @NotNull
    private static final LambdaFn41 x;
    @NotNull
    private static final LambdaFn43 L;
    @NotNull
    private static final LambdaFn43 A;
    @NotNull
    private static final LambdaFn43 i;
    @NotNull
    private static final BooleanSetting e;
    @NotNull
    private static final BooleanSetting f;
    @NotNull
    private static final LambdaFn33 u;
    @NotNull
    private static final LambdaFn33 t;
    @NotNull
    private static final LambdaFn33 l;
    @NotNull
    private static final LambdaFn33 y;
    @NotNull
    private static final LambdaFn33 J;
    @NotNull
    private static final LambdaFn43 S;
    @NotNull
    private static final LambdaFn41 o;
    @NotNull
    private static final LambdaFn29 r;
    @NotNull
    private static final LambdaFn33 z;
    @NotNull
    private static final LambdaFn33 k;
    @NotNull
    private static final LambdaFn33 s;
    @NotNull
    private static final LambdaFn33 d;
    @NotNull
    private static final LambdaFn33 K;
    @NotNull
    private static final LambdaFn29 n;
    @NotNull
    private static final LambdaFn29 W;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final LambdaFn33 T;
    @NotNull
    private static final BooleanSetting m;
    @NotNull
    private static final LambdaFn33 N;
    @NotNull
    private static final LambdaFn33 g;
    @NotNull
    private static final RenderUtil09 R;
    private static final long c;
    private static final String[] C;
    private static final String[] I;
    private static final Map M;
    private static final long[] P;
    private static final Integer[] Q;
    private static final Map X;

    private CrystalChams(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ c;
        long l12 = l11 ^ 0x635D85045D6AL;
        super(l12, (String)((Object)CrystalChams.b("y", (int)30840, (long)(0x4721B781DFB34BACL ^ l11))), CategoryRegistry.g(), null, 4, null);
    }

    private final SettingGroup k(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ c;
        long l12 = l11 ^ 0xCA65637E1FAL;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return (SettingGroup)V.k((short)n11, this, O[0], (short)n12, n13);
    }

    private final boolean s(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3FD40F08C31FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)q.k((short)n10, this, O[1], (short)n11, n12);
    }

    private final void O(boolean bl2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x89FF3113FF4L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        q.P(this, n10, O[1], (short)n11, bl2, (short)n12);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x51604A29D47DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)v.k((short)n10, this, O[WatermarkWidget], (short)n11, n12);
    }

    private final void U(int n10, boolean bl2, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x20B9D50F5E68L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        v.P(this, n12, O[WatermarkWidget], (short)n13, bl2, (short)n14);
    }

    private final boolean c(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ c;
        long l11 = l10 ^ 0xFEE009AB76EL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)Y.k((short)n12, this, O[3], (short)n13, n14);
    }

    private final void X(int n10, int n11, boolean bl2, byte by2) {
        long l10 = ((long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56) ^ c;
        long l11 = l10 ^ 0x3FA76876D264L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        Y.P(this, n12, O[3], (short)n13, bl2, (short)n14);
    }

    private final boolean U4(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3F6EC2BD9EB3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)U.k((short)n10, this, O[4], (short)n11, n12);
    }

    private final void l(long l10, boolean bl2) {
        long l11 = (l10 = c ^ l10) ^ 0x29CE538A3C52L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        U.P(this, n10, O[4], (short)n11, bl2, (short)n12);
    }

    private final EnumHolder77 L(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ c;
        long l12 = l11 ^ 0x6755020A9BA4L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (EnumHolder77)((Object)B.k((short)n10, this, O[5], (short)n11, n12));
    }

    private final EnumHolder62 M(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x594F8F657860L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x3F53AFBD528A776EL ^ l10;
        return (EnumHolder62)((Object)x.k((short)n10, this, O[6], (short)n11, n12));
    }

    private final Color K(short s10, int n10, char c10) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x39E5AE508253L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Color)L.k((short)n11, this, O[CrystalChams.c("b", (int)26017, (long)(0x2A9939B5409235C2L ^ l10))], (short)n12, n13);
    }

    private final Color T(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4C2A90EB75BCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)A.k((short)n10, this, O[CrystalChams.c("b", (int)28986, (long)(0x14AC6090D07BD696L ^ l10))], (short)n11, n12);
    }

    private final Color U(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x62893D59F699L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)i.k((short)n10, this, O[CrystalChams.c("b", (int)9738, (long)(0x4496E4FE4E2B0285L ^ l10))], (short)n11, n12);
    }

    private final boolean C(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0xD2CB2C8B54CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)e.k((short)n10, this, O[CrystalChams.c("b", (int)2724, (long)(0x391FE00574446DCCL ^ l10))], (short)n11, n12);
    }

    private final void v(long l10, boolean bl2) {
        long l11 = (l10 = c ^ l10) ^ 0xAE5DB84C486L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        e.P(this, n10, O[CrystalChams.c("b", (int)25847, (long)(0x7791433D4A314262L ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean J(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x5CFDC40A1194L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)f.k((short)n10, this, O[CrystalChams.c("b", (int)16331, (long)(0x2D076CD1DDB6FC4CL ^ l10))], (short)n11, n12);
    }

    private final void a(boolean bl2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x279291436B0L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        f.P(this, n10, O[CrystalChams.c("b", (int)17134, (long)(0x417B1D29B43B9653L ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final float p(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6A44D964998BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)u.k((short)n10, this, O[CrystalChams.c("b", (int)19599, (long)(0x461913FE0129871FL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void T(float f10, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x45456E904D88L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        u.P(this, n10, O[CrystalChams.c("b", (int)21338, (long)(0x593AF00FBC94FCF2L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float Um(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4AA9F283AF8BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)t.k((short)n10, this, O[CrystalChams.c("b", (int)32214, (long)(0x111926A9E92004CL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void O(float f10, short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ c;
        long l12 = l11 ^ 0x1E98A62E056BL;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        t.P(this, n10, O[CrystalChams.c("b", (int)19176, (long)(0x29DBB1DEB35E2D81L ^ l11))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float G(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x52432EB61548L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)l.k((short)n10, this, O[CrystalChams.c("b", (int)16821, (long)(0x28B3AA55833486D1L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void l(byte by2, long l10, float f10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ c;
        long l12 = l11 ^ 0x4802A99490EL;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        l.P(this, n10, O[CrystalChams.c("b", (int)6795, (long)(0x35F4DADDF0AAB1B6L ^ l11))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float t(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4A9265916ABL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)y.k((short)n10, this, O[CrystalChams.c("b", (int)25966, (long)(0x16345C74D638A1FCL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void Y(float f10, short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ c;
        long l12 = l11 ^ 0x54BA4CCF03D0L;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        y.P(this, n10, O[CrystalChams.c("b", (int)792, (long)(0x70804B1CBEB462E3L ^ l11))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float U7(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4C960F968092L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)J.k((short)n10, this, O[CrystalChams.c("b", (int)19716, (long)(0x16BB8AC7BB881F9BL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void F(float f10, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x58368FFB42BEL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        J.P(this, n10, O[CrystalChams.c("b", (int)7680, (long)(0x1C571E44FD143E8BL ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final Color Ud(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x5CFF9B7D5634L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)S.k((short)n10, this, O[CrystalChams.c("b", (int)27804, (long)(0x168BAFEC860EE897L ^ l10))], (short)n11, n12);
    }

    private final EnumHolder46 i(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x1A0212DCA01L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder46)((Object)o.k((short)n10, this, O[CrystalChams.c("b", (int)16377, (long)(0x2660C7399EA0A7E6L ^ l10))], (short)n11, n12));
    }

    private final void U(long l10, EnumHolder46 f72) {
        long l11 = (l10 = c ^ l10) ^ 0x277A3DA9147DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        o.P(this, n10, O[CrystalChams.c("b", (int)30332, (long)(0x36DE18A4890C0038L ^ l10))], (short)n11, (Object)f72, (short)n12);
    }

    private final int UQ(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3D166DACBA1DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)r.k((short)n10, this, O[CrystalChams.c("b", (int)11454, (long)(0x30505033323244B6L ^ l10))], (short)n11, n12)).intValue();
    }

    private final void E(char c10, int n10, int n11, char c11) {
        long l10 = ((long)c10 << 48 | (long)n11 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x6543C0E03A39L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        r.P(this, n12, O[CrystalChams.c("b", (int)15125, (long)(0x2E585A1D8A446322L ^ l10))], (short)n13, n10, (short)n14);
    }

    private final float UZ(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2E4492B9D4D2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)z.k((short)n10, this, O[CrystalChams.c("b", (int)6688, (long)(0x4A66FF6D1AAB1CEFL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void f(float f10, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6B1446B2815L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        z.P(this, n10, O[CrystalChams.c("b", (int)6688, (long)(0x4A66DDF05F405032L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float H(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x21445E01B691L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)k.k((short)n10, this, O[CrystalChams.c("b", (int)1139, (long)(0x6AE15CE501C260DFL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void M(short s10, int n10, float f10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x5DAED76477FEL;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        k.P(this, n12, O[CrystalChams.c("b", (int)15925, (long)(0xA32703C10F7ABD7L ^ l10))], (short)n13, Float.valueOf(f10), (short)n14);
    }

    private final float V(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6360C08B8180L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)s.k((short)n10, this, O[CrystalChams.c("b", (int)968, (long)(0x64DEBEAA6E6CD06DL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void S(float f10, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3E44DBD5225CL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        s.P(this, n10, O[CrystalChams.c("b", (int)5155, (long)(0x23526E53A2CCD460L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float w(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x78F42371A3C4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)d.k((short)n10, this, O[CrystalChams.c("b", (int)24257, (long)(0x691B7A7880092F1AL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void Z(long l10, float f10) {
        long l11 = (l10 = c ^ l10) ^ 0x996ECF4013BL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        d.P(this, n10, O[CrystalChams.c("b", (int)10792, (long)(0x4F9FD8E3C92D4923L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float j(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3A29E15C8B6CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)K.k((short)n10, this, O[CrystalChams.c("b", (int)21345, (long)(0x66B97D79DB260A25L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void U(float f10, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4B29ADC574B1L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        K.P(this, n10, O[CrystalChams.c("b", (int)29286, (long)(0x3EB3B6B9D615E4F6L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final int b(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x76BD60AE5D7EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)n.k((short)n10, this, O[CrystalChams.c("b", (int)22358, (long)(0x8E39EEF759C5809L ^ l10))], (short)n11, n12)).intValue();
    }

    private final void L(long l10, int n10) {
        long l11 = (l10 = c ^ l10) ^ 0x33D4FBBB648CL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        n.P(this, n11, O[CrystalChams.c("b", (int)5774, (long)(0x60811911F7031013L ^ l10))], (short)n12, n10, (short)n13);
    }

    private final int f(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x251A086CAF77L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x596413060F1173F1L ^ l10;
        return ((Number)W.k((short)n11, this, O[26], (short)n12, n13)).intValue();
    }

    private final void D(short s10, char c10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n11 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x62D39E6299E0L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        W.P(this, n12, O[CrystalChams.c("b", (int)28901, (long)(0x2BE8872A6C728B0DL ^ l10))], (short)n13, n10, (short)n14);
    }

    public final boolean UC(byte by2, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ c;
        long l11 = l10 ^ 0x5D799E44D843L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x1C8FC1CF20155F73L ^ l10;
        return (Boolean)b.k((short)n12, this, O[27], (short)n13, n14);
    }

    public final void m(long a10, boolean bl2) {
        long l10 = (a10 = c ^ a10) ^ 0x7160AC77352FL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        b.P(this, n10, O[CrystalChams.c("b", (int)7223, (long)(0x9512E22DEDA4B3AL ^ a10))], (short)n11, bl2, (short)n12);
    }

    private final float x(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x71C6154D354CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x453E6D0D1D34ABD8L ^ l10;
        return ((Number)T.k((short)n10, this, O[28], (short)n11, n12)).floatValue();
    }

    private final boolean Y(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x133F89C2DED9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x1BD46A8699508B22L ^ l10;
        return (Boolean)m.k((short)n10, this, O[29], (short)n11, n12);
    }

    private final float P(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x1D314C446E3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)N.k((short)n10, this, O[CrystalChams.c("b", (int)5493, (long)(0x65D4E75F27D80192L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float A(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x412B6E4A90D5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)g.k((short)n10, this, O[CrystalChams.c("b", (int)25333, (long)(0x3B401F5EE071A01EL ^ l10))], (short)n11, n12)).floatValue();
    }

    @NotNull
    public final RenderUtil09 U0() {
        return R;
    }

    @Flow
    public final void Q(@NotNull Render3DEvent e10) {
        boolean bl2;
        boolean bl3;
        long l10;
        long l11;
        long l12;
        long l13;
        int n10;
        int n11;
        int n12;
        int n13;
        long l14;
        long l15;
        block16: {
            long l16;
            block17: {
                int n14;
                int n15;
                int n16;
                block14: {
                    long l17;
                    block15: {
                        long l18 = l15 = c ^ 0x20AF2461E330L;
                        l14 = l18 ^ 0x331F654248F9L;
                        long l19 = l18 ^ 0x3745013BBE9AL;
                        n13 = (int)(l19 >>> 32);
                        n12 = (int)(l19 << 32 >>> 48);
                        n11 = (int)(l19 << 48 >>> 48);
                        l16 = l18 ^ 0x2D8B065FD2F2L;
                        long l20 = l18 ^ 0x750A0B5D8A49L;
                        n10 = (int)(l20 >>> 48);
                        l13 = l20 << 16 >>> 16;
                        l12 = l18 ^ 0x70D6340EE774L;
                        l11 = l18 ^ 0x64E269F94C93L;
                        long l21 = l18 ^ 0x77DA96261C4FL;
                        l17 = l18 ^ 0x433F437EC590L;
                        l10 = l18 ^ 0x5E7599BC6451L;
                        long l22 = l18 ^ 0x2D31CBEA8F5EL;
                        long l23 = l18 ^ 0x144408E51F52L;
                        n16 = (int)(l23 >>> 32);
                        n15 = (int)(l23 << 32 >>> 48);
                        n14 = (int)(l23 << 48 >>> 48);
                        Intrinsics.checkNotNullParameter(e10, "e");
                        bl3 = true;
                        try {
                            try {
                                bl2 = this.U4(l22);
                                if (!bl3) break block14;
                                if (!bl2) break block15;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            R.J(e10.getStack(), true, this.f(n13, (short)n12, (short)n11), this.b(l11), l21);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = this.e(l17);
                }
                try {
                    try {
                        if (!bl3) break block16;
                        if (!bl2) break block17;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    EntityUtil01.V.U(this.L((short)n10, l13), this.T(l10), n16, (short)n15, this.U(l12), (short)n14, this.f(n13, (short)n12, (short)n11), this.b(l11));
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = this.s(l16);
        }
        try {
            if (bl2) {
                EspRenderer.B.c(e10.getStack(), this.L((short)n10, l13), this.T(l10), l14, this.U(l12), this.f(n13, (short)n12, (short)n11), this.b(l11));
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        try {
            if (!bl3) {
                ReflectionInterop.a("A", (Object)new int[1], (long)-1937507404947904857L, (long)l15);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void O(@NotNull Render2DEvent e10) {
        block14: {
            boolean bl2;
            long l10;
            block16: {
                block15: {
                    boolean bl3;
                    boolean bl4;
                    long l11;
                    long l12;
                    int n10;
                    int n11;
                    int n12;
                    long l13;
                    long l14;
                    long l15;
                    long l16;
                    long l17;
                    long l18;
                    long l19;
                    long l20;
                    long l21;
                    long l22;
                    long l23;
                    long l24;
                    long l25;
                    long l26;
                    long l27;
                    block12: {
                        long l28;
                        block13: {
                            long l29 = l10 = c ^ 0x7C28AC3A93C7L;
                            long l30 = l29 ^ 0x41368196D674L;
                            int n13 = (int)(l30 >>> 32);
                            int n14 = (int)(l30 << 32 >>> 56);
                            int n15 = (int)(l30 << 40 >>> 40);
                            l27 = l29 ^ 0x12271A71372EL;
                            l26 = l29 ^ 0x74F16050EA76L;
                            l25 = l29 ^ 0x4A71A75577B1L;
                            l24 = l29 ^ 0x4F78A021AB1BL;
                            l23 = l29 ^ 0x2DB84187E09AL;
                            l22 = l29 ^ 0x1C9BAFBA7452L;
                            l28 = l29 ^ 0x71B643B1FFA9L;
                            l21 = l29 ^ 0x17970E69197AL;
                            l20 = l29 ^ 0x24E8E9AE188L;
                            l19 = l29 ^ 0x249C5868F891L;
                            l18 = l29 ^ 0x471738FCE91L;
                            l17 = l29 ^ 0x609C13B5B5C8L;
                            l16 = l29 ^ 0x3818B5126609L;
                            l15 = l29 ^ 0x6F9CDF0DD78BL;
                            long l31 = l29 ^ 0x325A29C1126BL;
                            long l32 = l29 ^ 0x2C51BC559783L;
                            l14 = l29 ^ 0x12254506708EL;
                            l13 = l29 ^ 0x43F433C4D456L;
                            long l33 = l29 ^ 0x773D2F5CE349L;
                            n12 = (int)(l33 >>> 48);
                            n11 = (int)(l33 << 16 >>> 32);
                            n10 = (int)(l33 << 48 >>> 48);
                            l12 = l29 ^ 0x73CEECA0DB07L;
                            l11 = l29 ^ 0x362CA27DC2DEL;
                            Intrinsics.checkNotNullParameter(e10, "e");
                            bl4 = true;
                            try {
                                try {
                                    bl3 = this.c(n13, (byte)n14, n15);
                                    if (!bl4) break block12;
                                    if (bl3) {
                                    }
                                    break block13;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                su.catlean.GuiUtil17.p.Y(e10.getContext(), l31, this.U(l32));
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        bl3 = this.U4(l28);
                    }
                    try {
                        if (bl3) {
                            R.D(this.M(l21), this.K((short)n12, n11, (char)n10), this.C(l13), this.J(l14), this.p(l19), this.Um(l18), this.G(l22), this.t(l25), this.i(l24).ordinal(), this.K((short)n12, n11, (char)n10), this.Ud(l27), this.UQ(l12), this.UZ(l17), this.H(l15), l16, this.V(l23), this.w(l11), this.j(l26), this.U7(l20));
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    try {
                        try {
                            if ("[I@b8e246c" != null) break block14;
                            if (!bl4) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block16;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)-7641461695333692224L, (long)l10);
        }
    }

    @Flow
    public final void a(@NotNull CrystalCreateEvent e10) {
        block5: {
            CrystalCreateEvent crystalCreateEvent;
            block4: {
                long l10 = c ^ 0xC819924823BL;
                long l11 = l10 ^ 0x2D4E3DD0AE3FL;
                boolean bl2 = true;
                try {
                    try {
                        crystalCreateEvent = e10;
                        if (!bl2) break block4;
                        Intrinsics.checkNotNullParameter(crystalCreateEvent, "e");
                        if (!this.Y(l11)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    crystalCreateEvent = e10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            crystalCreateEvent.cancel();
        }
    }

    @Flow
    public final void S(@NotNull FrameBufferEvent event) {
        block9: {
            RenderUtil09 xh2;
            block10: {
                long l10 = c ^ 0x6D7BF72CCF07L;
                long l11 = l10 ^ 0x60E518A7A369L;
                long cfr_ignored_0 = 0x4B153FFADA79901AL ^ l10;
                Intrinsics.checkNotNullParameter(event, "event");
                boolean bl2 = false;
                try {
                    try {
                        try {
                            if (!this.U4(l11)) break block9;
                            xh2 = R;
                            if (bl2) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (xh2.G() == null) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    xh2 = R;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (xh2.z()) {
                    WindowFramebuffer windowFramebuffer = R.G();
                    Intrinsics.checkNotNull(windowFramebuffer);
                    event.setFrameBuffer((Framebuffer)windowFramebuffer);
                    event.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void P(CrystalRenderEvent crystalRenderEvent) {
        block8: {
            boolean bl2;
            block7: {
                long l10 = c ^ 0x333B2D7703BAL;
                long l11 = l10 ^ 0x5CB29E052924L;
                int n10 = (int)(l11 >>> 56);
                int n11 = (int)(l11 << 8 >>> 32);
                int n12 = (int)(l11 << 40 >>> 40);
                boolean bl3 = false;
                try {
                    try {
                        bl2 = this.UC((byte)n10, n11, n12);
                        if (bl3) break block7;
                        if (bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = R.z();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (!bl2) {
                    crystalRenderEvent.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void e(SetCrystalScaleEvent setCrystalScaleEvent) {
        long l10 = c ^ 0x1CB693818173L;
        long l11 = l10 ^ 0x2AA884BB10CAL;
        setCrystalScaleEvent.setScale(this.q(l11, setCrystalScaleEvent.getAge()));
        setCrystalScaleEvent.cancel();
    }

    @Flow
    private final void u(CrystalYOffsetEvent crystalYOffsetEvent) {
        long l10 = c ^ 0x6082A1878551L;
        long l11 = l10 ^ 0x727C99F539AFL;
        crystalYOffsetEvent.setOffset(this.J(crystalYOffsetEvent.getAge(), l11));
        crystalYOffsetEvent.cancel();
    }

    public final float q(long a10, float age) {
        float f10;
        block6: {
            CrystalChams lf2;
            long l10;
            block4: {
                block5: {
                    long l11 = a10 = c ^ a10;
                    l10 = l11 ^ 0x49B291A35128L;
                    long l12 = l11 ^ 0x2B4B0D2CBABDL;
                    CallSite callSite = ReflectionInterop.a("A", (long)-8070230560977044214L, (long)a10);
                    try {
                        try {
                            lf2 = this;
                            if (callSite == false) break block4;
                            if (lf2.Y(l12)) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f10 = this.x(l10);
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                lf2 = this;
            }
            f10 = lf2.x(l10) * (float)((Number)Easing.OUT_EXPO.B().invoke(RangesKt.coerceIn((double)age / 10.0, 0.0, 1.0))).doubleValue();
        }
        return f10;
    }

    private final float J(float f10, long l10) {
        long l11 = l10 = c ^ l10;
        long l12 = l11 ^ 0x5DBFC5ECD9F6L;
        long l13 = l11 ^ 0x1D47BF620FC0L;
        float f11 = (float)Math.sin(f10 * this.P(l13)) / WatermarkWidget.0f + 0.5f;
        f11 = (f11 * f11 + f11) * this.A(l12);
        return f11 - 1.4f;
    }

    private static final boolean S() {
        boolean bl2;
        block6: {
            block8: {
                block7: {
                    long l10;
                    long l11 = l10 = c ^ 0x59A2762CF38FL;
                    long l12 = l11 ^ 0x54865412C24DL;
                    long l13 = l11 ^ 0x3A321133D52FL;
                    boolean bl3 = true;
                    try {
                        try {
                            try {
                                bl2 = w.e(l13);
                                if (!bl3) break block6;
                                if (bl2) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = w.s(l12);
                            if (!bl3) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (!bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
                break block6;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean u() {
        long l10 = c ^ 0x2633BDB7E665L;
        long l11 = l10 ^ 0x2BAD523C8A0BL;
        return w.U4(l11);
    }

    private static final boolean R() {
        long l10 = c ^ 0x2ACC36F0020EL;
        long l11 = l10 ^ 0x2752D97B6E60L;
        return w.U4(l11);
    }

    private static final boolean U2() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x717536FB237BL;
                    long l13 = l12 ^ 0x1ACA94A8A9C6L;
                    l10 = l12 ^ 0x7CEBD9704F15L;
                    bl3 = true;
                    try {
                        try {
                            lf2 = w;
                            if (!bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.MIRROR) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (!bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean v() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x7C22D1868D26L;
                    long l13 = l12 ^ 0x179D73D5079BL;
                    l10 = l12 ^ 0x71BC3E0DE148L;
                    bl3 = true;
                    try {
                        try {
                            lf2 = w;
                            if (!bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.MIRROR) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (!bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean Uc() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x19ADD5418A7AL;
                    long l13 = l12 ^ 0x7212771200C7L;
                    l10 = l12 ^ 0x14333ACAE614L;
                    bl3 = true;
                    try {
                        try {
                            lf2 = w;
                            if (!bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.BLOOM) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (!bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean I() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x671A5E2E418BL;
                    long l13 = l12 ^ 0xCA5FC7DCB36L;
                    l10 = l12 ^ 0x6A84B1A52DE5L;
                    bl3 = false;
                    try {
                        try {
                            lf2 = w;
                            if (bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.BLOOM) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean Q() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x119D7968AD1CL;
                    long l13 = l12 ^ 0x7A22DB3B27A1L;
                    l10 = l12 ^ 0x1C0396E3C172L;
                    bl3 = true;
                    try {
                        try {
                            lf2 = w;
                            if (!bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.BLOOM) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (!bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    private static final boolean Un() {
        EnumHolder62 h32;
        EnumHolder62 h33;
        block6: {
            long l10 = c ^ 0x491E435468B7L;
            long l11 = l10 ^ 0x22A1E107E20AL;
            boolean bl2 = false;
            try {
                try {
                    h33 = w.M(l11);
                    h32 = EnumHolder62.DEFAULT;
                    if (bl2) break block6;
                    if (h33 == h32) return true;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                h33 = w.M(l11);
                h32 = EnumHolder62.BLOOM;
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
        long l10 = c ^ 0x47030CA4BE9BL;
        long l11 = l10 ^ 0x2CBCAEF73426L;
        try {
            bl2 = w.M(l11) == EnumHolder62.MIRROR;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean d() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x46D93E50FAF1L;
                    long l13 = l12 ^ 0x2D669C03704CL;
                    l10 = l12 ^ 0x4B47D1DB969FL;
                    bl3 = false;
                    try {
                        try {
                            lf2 = w;
                            if (bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.DOUBLE) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean r() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x39FBBDC9340EL;
                    long l13 = l12 ^ 0x52441F9ABEB3L;
                    l10 = l12 ^ 0x346552425860L;
                    bl3 = false;
                    try {
                        try {
                            lf2 = w;
                            if (bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.DOUBLE) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean UF() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x42C0DAA2AE4DL;
                    long l13 = l12 ^ 0x297F78F124F0L;
                    l10 = l12 ^ 0x4F5E3529C223L;
                    bl3 = false;
                    try {
                        try {
                            lf2 = w;
                            if (bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.DOUBLE) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean Uq() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x4DE6BBA427EFL;
                    long l13 = l12 ^ 0x265919F7AD52L;
                    l10 = l12 ^ 0x4078542F4B81L;
                    bl3 = false;
                    try {
                        try {
                            lf2 = w;
                            if (bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.DOUBLE) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean y() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x1CB625BAAC68L;
                    long l13 = l12 ^ 0x770987E926D5L;
                    l10 = l12 ^ 0x1128CA31C006L;
                    bl3 = true;
                    try {
                        try {
                            lf2 = w;
                            if (!bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.DOUBLE) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (!bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean m() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x543599CB8BEAL;
                    long l13 = l12 ^ 0x3F8A3B980157L;
                    l10 = l12 ^ 0x59AB7640E784L;
                    bl3 = true;
                    try {
                        try {
                            lf2 = w;
                            if (!bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.DOUBLE) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (!bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean UT() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x38959D722B0FL;
                    long l13 = l12 ^ 0x532A3F21A1B2L;
                    l10 = l12 ^ 0x350B72F94761L;
                    bl3 = false;
                    try {
                        try {
                            lf2 = w;
                            if (bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.DOUBLE) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean UR() {
        boolean bl2;
        block8: {
            block7: {
                CrystalChams lf2;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x5BF51093D03L;
                    long l13 = l12 ^ 0x6E00F35AB7BEL;
                    l10 = l12 ^ 0x821BE82516DL;
                    bl3 = true;
                    try {
                        try {
                            lf2 = w;
                            if (!bl3) break block6;
                            if (lf2.M(l13) != EnumHolder62.DOUBLE) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        lf2 = w;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = lf2.U4(l10);
                    if (!bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean W() {
        boolean bl2;
        float f10;
        block4: {
            block5: {
                long l10 = c ^ 0x5FDB49F49F45L;
                long l11 = l10 ^ 0x1CED718F58D4L;
                boolean bl3 = true;
                try {
                    float f11 = w.x(l11) - 1.0f;
                    f10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                    if (!bl3) break block4;
                    if (f10 != false) break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                f10 = 1.0f;
                break block4;
            }
            f10 = 0.0f;
        }
        try {
            bl2 = f10 == false;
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
                        CrystalChams.c = KeyCombiner.a(-1003869952850162089L, 8686385223601038674L, MethodHandles.lookup().lookupClass()).a(85562448345370L);
                        EnumHolder135 = var20 = CrystalChams.c ^ 139002296427371L;
                        var22Fixall = EnumHolder135 ^ 46630925912589L;
                        Proxy = EnumHolder135 ^ 70632977035340L;
                        var24_2 = (int)(Proxy >>> 32);
                        var25_3 = Proxy << 32 >>> 32;
                        var27_4 = EnumHolder135 ^ 27827602136846L;
                        var29_5 = EnumHolder135 ^ 69419673977656L;
                        var31_6 = EnumHolder135 ^ 97934242609372L;
                        var33_7 = EnumHolder135 ^ 14370943124683L;
                        var35_8 = EnumHolder135 ^ 65269274917353L;
                        ShaderManager = EnumHolder135 ^ 83467648574845L;
                        var37_9 = (int)(ShaderManager >>> 32);
                        var38_10 = ShaderManager << 32 >>> 32;
                        CrystalChams.M = new HashMap<K, V>(13);
                        var11_11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_12 = 1; var12_12 < 8; ++var12_12) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_12] = (byte)(var20 << var12_12 * 8 >>> 56);
                        }
                        var11_11.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_13 = new String[98];
                        var16_14 = 0;
                        var15_15 = "1\u00e8\u0010!\u009a\u0016\u0014\u0085Q\u001dL\u001b\u0010D#\u00e6\u0010\u00ee\u00a1\u00ec6:Dvz\u0090d%\u00c3Q\u009a\u00b2\r\u0010\u0084\u00e0w\u0089\u0000\u00c1\u00dd]\u00f8\u00de\u00b6\u00831\u0082a\u00be(\u008a\u0087\u00b51\u0015\u008b*g5\u00ce\u008d#\u00e36\u00f1\u0006L\u009b9rS$>i/\u00cb<\u0084\u00eb-\u008c-\u00af\u00b4\u008f\u0005\u00bb\u0002\u008d\u00a5\u0010\u00f9\u008fx\u0084/Ge\u0097\u00c8\u00b3ZH\u00b3C\u00a1\u0016H\u00d2\u0093\u00d1sNjs:7\u00eam\u00b3\u00ac\u00cbL\u00f8\u0082\u0081+\u0004\u0095\u00bd\u00da>\u0092:o\u00eb#\u0019\u0089!-\u00c7\u001d\u00a6\u001ey\u00baR\u00e9\u000ev\u0087`<\r\u00a7\u00ce\u00e3G\u0094\u00ddl\u00ddy93w\u00f1\u00f7\u0010\u00e6u\u00bd\n\u00d2\u0095\u00e5\u009b\u00bf+(\u0004\u001b\u0088~<=8/$\u00ebO\u0080J.v\u00fab\u00d0\u00da\u00dfr\u00144\u0088\u0013\u00a3\u00bf5e\u008e\u00d9\u00a71&\u00fd\u00ec\u00d7\u001e!9\u0010C\\\u0096\u00c7\u00bb_\u00e5B\u0095#c&^(4h \u00faZ\u0018\u00aeBL\u00c7\u0094h\"\u00beV\u00d3T\u008a\u00e9\u00ad\u001b\u0085\u00f8V&4\u00edk\u00a4\u0087\u008d\u00efMN\u0017 k\u00f8\u001bM}F\u0006\u00d4q\u00ef\u0096|}x;A\u0090W>o\u00fec\u00del5G\u00b5\r\u0091\u008a\u0096$\u0010\u0096\fQ\u00fb\u00cd\u00b4\u00e8\u0007\u00d7\u000e\u009d\u00dbv1*+ \u00ae\u00c6\u00b2R\u00b4N\u00b5_\u0094Ey\u00c44%U\u008bH\u00de`\u009b\u000f\u00bbu\u007f\u00fd\u0012\u0097\u00fd]?\u00e5\u0082 \u0003j\u00ce\tE]\u0089\u00ba`D[\u00d7\u0084\u001eU\u00f2\u000f\u000b\u00df\u009e\u00c9\u00e7\u008d\u0001\u00ff\u0096>\u0003IC\u00ad\u00a5\u0018*\u00d8\u00d9\u00e5\u0081\u00dfy\u00f2\u00b1\u00a5d\u00bcwr\u00d6\r\u0080\u00c6\u00e1\u00f7\u00e8k\u009e](+}\u0087\u0007\u00e1\u00fb\u00df\u009d\u001ef\u00a2\u0080H\u00c4\u0086\u000bF\u00b7\u0091\n\u0000\u000fw\u00ce\u008b8\u008a\u00f6\u00c3\u008c\u0098\f=~%#\u0090\u0018k\u00bf -\u008f\u0090\u00e5\u00da\u00e0\u00b3\u009e\u009d\t\\\u001d\b]\u0015\u008d\u00e6\u0016\\\u00ae\u0080\u0086\u00c9\u00d9L\u00f8\u00e2Iz\u00da\u00fa\u00da\u0010T6#\u00e7\u00ed\u00e8o\u000fL\u00a6\u00f4\u00b8V\u0094~\u00ee \u0014\u000bp\u0006\u00e8\u00aa3\b\b\u00feccy=\u0083F\b\u00f9\u00ae\u00e2n\nf\u008cg}X\u00c0\u0091e\u00a3\u0086\u0010\f~\u00c9C<&r\u00aa/\u00df]\u00a9\u00ee\u00a2\u0098\u0084\u00186\u000e\u00b1y\u001a\u00b1\b\u00dc\u00c3zc\r`\u00e7\u00b7\u00b0\u008b\u00db\\\u001ee\u00ab\u00da\u00b0(H\rG\u0017\u00b4\u00fb\u009d\u00e4\n\u0012U\u0089\u0098\u0085\u0096`\u00c0\u00cdL\u009e\u00a7O\u00b7\u00c7u\u001f\u00d0\u00b3>?\u00f1i\u0089d\u0092Q\u00a8\u00a5\u00d9y\u0018\u00d3\u00d7\u00f3\u00a8i\u00fa\u00dapu\u00e0\u00cb\u00ed3_\u00a2\u008e\u00cc\u0099\u009f\u001cK\u0017\t=\u0018!\u00f5\u00e0\u00ee\u001e\u0005o\u0005\u00e5\u00aa\u001d/\u00f6\u00fbWJ\u00b5\u0098Su\u00b0\u0092\u0094\u00a5\u0018\u00fc4:\u00a2[lN\u00b4\u00fd\u008e\u00f6\u00a0\u00faw\u00c3\u0007\u000fG\u001eIe$\u009fC\u0010\u00e1g\u00baq\u0016\u00f3\u0097.,0E\u00de\u0093J_\u00a00\r\b\u00cd\u00e6\u0080(j\u00da$)\u00det\u009c\u0082\u00a5\u00a5CJPcQ\u0016\u00e1\u00e8\u00ca\u00c2\rFx?\u000e\u00be\u0099C9n \\\u00d3S\u00ac\u0004d\u0017O\u00a8!\u00ea \u00bdL\u00e7\u00897=C\u00a3\u008f\u00b1\u0086\u00f7\u00e1\u009a8\u00d6\u00fdV\u009eX$\u0099\u00bcc\u0081\u00c8\u00c0\u0007\u0087}6r0\u00da\u00ab8\u008b\u0085\u00d6!\u00dd!\u00c7\u00b1x\u00d4\u00f4d\u0012\u00fc)?*e\u007fP\u0019\u00b1;T\u00c5\u00c7z\u00e2\u0087\u00b2\u00e5\u00e7\u00ad\u0003\u00c7{\u0097u\u0014m\u00c8\u0094h\u00fb6 q\u0091\u008f\u00d3\u00c2\u0001K\u009b\u00de>\u00bf\u00988\u000f\u00b6\u00c5[\u00a2H\u0010E\u00bc\u0015\u00e3Q8\u00eb\u00f19M \u00cf x\u00eab\u0095M&\u0012\u009ct\u00be\u00ac\u00d8Y\u00cd\u00bf\u0087\u00b3,\u00eeG\u00c2\u00afZ\u001c\u00e8\u0012\u0082\u00faL\u009c\u00d5\u00da \u00f0\u0082\u008c\u0098\u00b4\u00b9\n\u0093'\u00afo*\u0096H\b\u0018a]!\u00f8\u001do\u001b\u0091\u00ba?fUq\u00a7\u00a4\u00b7 \u00ea\u001b\u0080\u00db\u00ec\u0016\u00ea\n\u00b8\u009d.=MR\u0018\u00f94~\u00ad\u0015\u00bb@\u00d9\u00c1\u00bd\u00182\u00b6\u008c\u00e2m\u00f40x\u00b7\u00f8$=\u00c4_m\u00dc/\u0097O\u0081\u00ac\u00ad\u00c4*\r\u00f7\u0010\u0090,V\u009av\u00fa|N\u0095o\u0011\r\u00b6\u00e5O\u00ac\u0083\u00ff\u0094\u0010\u00ea\u0019Uf8\u0083g\u000eH\u001a\r\f\u00c5o\u00ef=\u0004\u00d6K\u00f9\u00b2$\u0015[\u0083> XZW)M\u00b4jO\u00f5\u008a\u00c6\u00ad\u00ca:Z\u0005)?\u00c5\u008bK\u00e9#\u0086j&r\u0085l&\u00cf\u00ab\u008et\u00bc\u001b\u0095.\u0081\u00d4Q\u0088~<\u00aa\u00a0_}\u0096\u0015\n\u001fOq \u00bd^\u0017\u00be\u008e\u0007}\u00cb\u0012\u00d7\u00f8J\u00e7\u0095\u00f5\u00dfx\u0005\r\u00a0\u00ec`<\u0005\u0085\u00ce\u00bf-\u000f%\u00c5\u00bb \\J\u0083\u00e2\u00c4\u00fb\u001a\u00bd\"\u0007]#\u00fe\u00fbY-\u00a9\u008c%g\u00cf\u00be\u0093\u00b1\u0094\u00c8\u001c}\u00f6\u00ad0\u00bc\u0018\u00ffC5\u00cb\u00d4\u00d6u\u0017\u0090\u0083\u00f6|,3\\vh\r+\u00d5\u00df\u00fax}(+\u00dd\u008b\u00cc*\u0001^\u00ff\n\u008e\u00803~\u00a3\u00c7j\u00afZk\u00e6\u00ac\u0095\u00b3@N\u00ef\u00b68\u00c9\u0097\u001d~\u00d1\u00ffR\u00ad[y\u008e!(W\u00b1\bm\u00f8U\u00ec\u00d2{\u008bG\u00f18\u009a\u00df\u00daM\u00a0w!\u00e1\u00ad\u0088\u00b62O\u00ae~A\u0089\u00bbgx\u00ca#\u001b\u00ca\u00bb\u0003\t(\u00e2O\"\u00f9\u00c9#\f\u0011\u0016u#K+ \t\u0087\u00ef\u00047\u001c\u00e8\u00a5[\u00eep2\u00c9\u00c2m\u00c2K\u0011\u0097\u00ba\u00b1\u00d5\u0083L`\u00e1(\u00f7\t\u0088\u00eb6\u00de\u008f2\u00b0\u00020\t\u00a2r\u0019l\u0086\u00ce]\u00af\u00f3N\u0098\u00c0O\u0002\b\u00db\u0084\u007f^\u001d-`|\u00cb\u000fdK\u00a5 ;\u001fKy\u00cb\f)\u00cc\u00d8\u00f4\u00a9\u00eaz\u00be=\u00b8UM\u001a\u00b4%\u00b9!\u009c\u00ab\u00fb\u00f2\n\u00ba\u00ba\u00b5r\u0018l\u00b2\u0085b\u0094\u000b\u0012\u00d7\u0016\u0091!\u00bf_5\u00f4\u00e8{\u009d\u0012\u00b8\u00bc\u0000\u00a2\u001b \u00a0\u00de+\u0010\u00b6Y\u001f?\u0011\u00f4\u00a7\u008a\u00c4\u0006\u001f\u00b5\u00f7\nc{\u00cf7\u00ab\u00cc\u00e9\u0011\u0099\u00e0!\u00a5\u00d2\u00c5 ^\b`\u0088v\u0092\u00d0\u00a6\u008a\u00d9\u008f\u0094\u00ad\u0010\u009d\\S\u00e6\u0098\u00d8>\u00f2\u00e2;b\u00bf\u0012\u0014\u00a4O\u009a\u00d5\u0010 \u00c9\u0099\u00a4\u00d9!O]\u00f9\u00c3\u0083\u00f3\u0081\u001e\u00eb\u00c1\u0018\u00b8Ct\u0081\u0080\u0013\u0087\u00fa\u00f6\u0013sOy!f\u0087\u0093't\u0084\u00fe\u0019Y\u0014\u0010\u00ebBo\u00cbQ\u00e86\u00dc{\u00f9&&\u00fc\u0092\u00f7? *\u00e7K\u0096\u00e5s\n\u00e1\u009e\u00e0\u00a95\u00b1N0\u0002\u00d4\nG\u00bf\u0087\u00a9\u00f1\u0000\u0017\u00a5`6\u00d3u\u00b3\u00a0\u0018\u001d\u00e1\u009e\u00e3H\u00dd\u00031\u0090#\u00ceTf\u00ad\u0085\u00ed%\u00d7l\u00b0\u0084\u0003(L\u0018q\u00ee\u0088\b\u001a0)\u00b6\u00c5T\u00be\u0085\u00f8JH\u0007\u00a7\u00b9~\u007f'\u00e6\u00d6D\u0010\u00fa\u0007\u00a7\u00de\u001c\u00aeB$\u00ae\u00c5\"\u00a0\u00d8\u00cd\u00b7x\u0010O\u00d9\u00e0_\u00c9\u00e9\u00a5-\u0086\u0012\u00bfF\u00e9n\u00fd 0\u00d0\\\u00a6y\u00cd;\u00c4\u00b9\u001d\u00fd\u00ae\u009cC\u00ac6_\u00ed\u00e0\u0011\u000565\u00bc\u0097^\u00e1\u00e5\t\u00ce8\u00d2a\u001e\t\f_*-pQn\u00b2\u00f5\u00c2\u00a0\u008d'\u00fb\u0010\u009d\u0081\u00fc\u00b8\u00930\r\u00d1\u001a\u00ef\u00c9\u00fd\u00f1\u00df\u00cc\n \u00f5'\u00d9c\u000f<\u00dfi\u00d0a:\u009d\u00e4\u0091\u009a\u00e8\u008aol\u00ae\u0082\u00d5@W>$K\u00c3\u00d0\u0016H\u00a2 \u0093jB \u001a\u0006E\u00eb\u00b4%\u00c3\u009c\u00bcs!\u0087\u00c2\u001d\u00ea\u0001.\u00a3\u00ec\u00d1\u00d1g\u00e8\u0001*cH\u0089\u0018l\u001b\u00adJ\u00db\u00f8\u00e2\u009d\u00be\u0097~\u00cf2\u009cR\u0011\u00e2\u000fZ\u0085\u00f7\u0013u\u0082(\u00fd\u0084\u009b&\u0013\u0089L\u00b7\u0094Ru\u0080\u00f1\u0081\u0019\u00d9\u0015\u001a\u0086\u00ab+Jp]\u001d\u00a3\u008aP\u00e2+h\u0000\u0081(\u00e9}\u00e6x\u0091\u008b\u0010\u0011\u00cb\u00817\u00edr%WatermarkWidget\u00b48\u0001\\'\u00d1\u00c0K\u0018\u00b6\u0016\u00d8\u0099q\u00eeD-9\u00bf^\u00cc\u00e2\u00e7\u00b7\u00dc\u00c1\u00cf\u009b\u0010\u00bdPD\u0082 \u00afU\u009dG;\u0002\u001db\u008f\u0000\u0094v\u00a6\u001d\u00ed\u0090\u0092\u00eap\u00b3N+\u0007\u0012W\u00ba7\u00a7\u00f5\b\u008d\u00ba\u0010\u0012\u00ac\u00cf\u001d\u00d6\u0091K Lg\u00c5S\u00f1*+V\u0010\u00be\u0090v\u00df\u00e2Q\u001c\u00ad\u0080\u001a\u001b\u00a8\u00e6\u00bd\u00c3\u00f1 \u00c4\u00aa!\u0000\u00eeb>T\u00f7\\\u001e}l\u00b0\u008e\u00cc\u00fb\u00bdG\u00be\u008f\u00f9u-\u0082\u009cv\u00b4\u00f6\u00d0^%\u0018\u0080tf\u00a3\u00ad\u00b3\u008e\u000f8\u009eD%Rc\u001bELc2\u001d*\u00ce\u00bbV vx\u00e9i\u00e4\u0014Mf\u00fcr\u00f0\b\u000e\u00b2z\u009b\u0085\u00bc\u00d6\u0097\u0017p\u00d5\u0092\u0080v\u00845\u00bc\u00fa\u0012\u00c2@E9\u00cb\u00ea\u00e9\u00cd\u00df -\u001a\u0014\u00de&\u0016:\u00a1\u0013\u00d7}\u00b5h%\u0090\u0019\u0016\\\u009d~\u001f\u00dc\u00d7\u00c1\u00f9\u00eb\u0080\u0012b\u00c7\u0016\u00beN3\u00d7\u00fa\u00a5\u00ac\u001f\u001a!l\u00b3!@\u00a4\u00ac\u00a8\u001fJK\u00e1\u0096\u00ed\u0086d\u0010\u00fc\u00ef\u0080\u00a9\u0085W\u0090\u00f4\u00c3G\u0015\u00cdl\f\u00c0\u00ce\u0010\u0084\u00f5J\u00e2\u0099\u0091D\"\u009a\u00c3(v\u0083i\u00e5\u00d28C\u00eb\u00ccq\u0095XG\u00d7\rl<\u00ad\u00e6\u00f8TG\u0016\u00962\u00cf\bOc\u00b0\u00f6\u00178\u0081\u001d\u00b6\u00d5\u001cu\u0011\"\u0085\u00b6(*\u00a1t\u00e9\\\u00d7Cf\u00b5\u00fd<\u009f@-<4\u00a8\u00b60\u00a7\nPK\u0005N\u00eb\u00c1\u00c7P\u0011\b\u00a2\u008d\u00ac \u0010DB\u00a8\u009c\u00973\u0088\u000f6{\u001a1\u00b2\u00e8N\u00f2/\u00a1\u0092\u00fc\u00c3\u0018+W\u0094\u00e7\u0094d\u00a3n\u0014(\u008d\u008cwKzp4\u008c\u0014\u00d034n%t\u00c2\u00a0K\u001c\u00f1{\u00b8Xj\u000eT\u008c\u00b5q\u0002\u00f6\u0013\t\u001c\u009cpu+F\u00d5 \u00ad\u00fb\u00f6z\u0016p2\u00c3\t\u00a4\u00f8*\u00c9\u00d0\u00fb\u0088\u00b1\u000e>'S\u00a2>\u00c3n\u00c3\u00a0\u0014\u00b3\u00a0\u000f\u00eb \u00fbq\u00eejaw\u00a9/\u008d\u00f3lC\u00f2Fy0o\u008e\u00f2\u0007\u001c\u00fd-M\u0086#6\u0097\u009b\u00c3\u00b0. \u00cf5-\u00b9\u00f4\r \u00b4I\u00b7\u007fZa\u00e9\u000fU}q\u00065(\u00df\u00d1\u00064D\u00a8\u00930\u0018\u00ba1\u0010\u00f3&\u008c\u001co\u0002*\u00feN\rX\u009d|\u00b6x\u008a `\u00d0t\u00b2\u00fb\u0084\u00e1\u0004\u0099\u009aX\u009a\u00053\u00ae\u008d\u00b82U\u0082\u00e1\u0084\u00e1$\u0017\u00b8E\u00ffw\u00e3\u0006\u001c8\u00f3\u00e54]\u007f\u00e09_q\u00f8\u00b3\u00f8\u00c0.\u001b\u0003*${[\u0092\u0005\u00b2\u00edU\u0091H\t\u0007\u008cgI \u00da\u001e\u00cf,u\u00e5\u00e0\u00feF[v#a\u009f\u00be\u00f3\u00a2\u0088R\u00ff\u00ea9!8o\u00ea\u00e4\u007f\u0011\u00ec?\u00ed\u00948D\u0093\u001e\u00b2\u00af\u0010U\u00e70\u00b3\u00ab\u0007\u0096\u00d9\u0006s@]8\u00a1\u00f3\u000f\u009b\u00194\u007f\u0007\u00cbz\u00b9\u00af\u00b1\u00a4\u0090\u00cc\u008b\u00b4x\u0098D\u00cb\u00ede \u00d2\u00a0 \u00f8h\t\u00b5\u00e3E&!R\u0090\u00835\u00d9D\u00dd\u008c\u001b\u00e8\u008a\u009f'\u00bd\t\u0084N&\u0006\u0006\u00d9\u00de\u0095V\u0010\u0015CM\u0088e\u00f8=\u009a\u00f8\fX\u00a8\u00ff8\u00e0\u00b3\u0018\u00eeF\u0012\u00e9\u00a9\u000751\u00c0}\u008a?\u00d2\u00a1rF4`\u00e8\u009e\u0005zS\u00b0\u00183^Gq*h\u00d1\u008b\u00f0\u00c3\u000fX\u00feb_.\u00a9U\u0097%\u00a0\u0090\u00d6\u0091\u0010\u00b0;\u0006\u00af\u00b1\u00fb\u00ccH\u00e6t\u00fc\u00b2\u00c3\u00b9\u0088Q\u0010*=\u00d9R\u0000Y\u00b1\u0099)q\u00e0\u0090\u00aeiJ\u00b7(\u00f0p9r\u00a7\u00f2y\u00fd\u0098\u00e1\u009f\u00e1/d\u00c5\u00e9p\u00ff\u009b\u001c\u0094\u001c;\u00fax\u00c5\u008bM\u0017\u0005\u00bdo\u009d\u00f3>\u0002x\u000f\u00f7}(-\u00e9\u00b6\u0000\u00ab\u00b6A\u009e.H*\u00e1;Vw\u00bd\u00b0\u00d76O\u00db7A\u00d9Tl&\u00bbG\u0097\u00b18\u0080\u0012\u00b8Pk\u00d9l*\u0018\u00f4\u00b0\u00bb\u00cc\u001c89A\u00d5\u00fb\u008b\u001aj\u0019\u00ac\u00e6\u00bbc\u0019\u008e\u0094\u00d9\u00b5!\u0010O\u00b4&\u009f\u00c5\u00c0\u00be5\u009f\f)\u00c9cm=\u009d\u0010\u00fc\u00ee\u00ed\u0081\u00ad\u0012#\u00fc\u000b\u00a4\u000f:G|}\u008b(G\u00c8\u0011\u00c9\u00a4*IQ\u0003>\u0094\u0086\u00ec\u000f<\u0086\u0083\u00a5\u00fa2p\u00f3\u000bgKPX\u0012'\u0007\u00f6\u00f7OU\u00a8\u00e4\u00f0F\u00e9\u0003\u0018\u00b0\u00bf\u00fe\u00a8<\u0010\u00e0$\u0017\u0018\u00af\u00ce)\u00abvd\u0099g\u00cf\u00d1\u001b\u0083\u0090M \u000e\u00f8\u00a5\"G\u001a3\u008f\u0090\u0006\u00f5f{\u0094\u0080:\u00e0\b\u00c0;v~(\u00cc\u00a4.\u0099\u00f5\n\rq\u0017(\u00a8\u00e5\u00fa\u0085\u00fa\u001dQ\u00f2\u0005&\u00c3\u008et\u008b\u001eu4\u0089\u0005\u0007\u00e51\u0013[Y\u007f]\u001b1Q\u0014\u00c6 \u00d3'\u009a&\u00cb\u00edR\u0018\u009d\br]\u008ap'\b\u009d$\u0081\u00b6D\n\u0003)\u00ca`\u00d2\u00ec\u00eaN\u00ad}";
                        var17_16 = "1\u00e8\u0010!\u009a\u0016\u0014\u0085Q\u001dL\u001b\u0010D#\u00e6\u0010\u00ee\u00a1\u00ec6:Dvz\u0090d%\u00c3Q\u009a\u00b2\r\u0010\u0084\u00e0w\u0089\u0000\u00c1\u00dd]\u00f8\u00de\u00b6\u00831\u0082a\u00be(\u008a\u0087\u00b51\u0015\u008b*g5\u00ce\u008d#\u00e36\u00f1\u0006L\u009b9rS$>i/\u00cb<\u0084\u00eb-\u008c-\u00af\u00b4\u008f\u0005\u00bb\u0002\u008d\u00a5\u0010\u00f9\u008fx\u0084/Ge\u0097\u00c8\u00b3ZH\u00b3C\u00a1\u0016H\u00d2\u0093\u00d1sNjs:7\u00eam\u00b3\u00ac\u00cbL\u00f8\u0082\u0081+\u0004\u0095\u00bd\u00da>\u0092:o\u00eb#\u0019\u0089!-\u00c7\u001d\u00a6\u001ey\u00baR\u00e9\u000ev\u0087`<\r\u00a7\u00ce\u00e3G\u0094\u00ddl\u00ddy93w\u00f1\u00f7\u0010\u00e6u\u00bd\n\u00d2\u0095\u00e5\u009b\u00bf+(\u0004\u001b\u0088~<=8/$\u00ebO\u0080J.v\u00fab\u00d0\u00da\u00dfr\u00144\u0088\u0013\u00a3\u00bf5e\u008e\u00d9\u00a71&\u00fd\u00ec\u00d7\u001e!9\u0010C\\\u0096\u00c7\u00bb_\u00e5B\u0095#c&^(4h \u00faZ\u0018\u00aeBL\u00c7\u0094h\"\u00beV\u00d3T\u008a\u00e9\u00ad\u001b\u0085\u00f8V&4\u00edk\u00a4\u0087\u008d\u00efMN\u0017 k\u00f8\u001bM}F\u0006\u00d4q\u00ef\u0096|}x;A\u0090W>o\u00fec\u00del5G\u00b5\r\u0091\u008a\u0096$\u0010\u0096\fQ\u00fb\u00cd\u00b4\u00e8\u0007\u00d7\u000e\u009d\u00dbv1*+ \u00ae\u00c6\u00b2R\u00b4N\u00b5_\u0094Ey\u00c44%U\u008bH\u00de`\u009b\u000f\u00bbu\u007f\u00fd\u0012\u0097\u00fd]?\u00e5\u0082 \u0003j\u00ce\tE]\u0089\u00ba`D[\u00d7\u0084\u001eU\u00f2\u000f\u000b\u00df\u009e\u00c9\u00e7\u008d\u0001\u00ff\u0096>\u0003IC\u00ad\u00a5\u0018*\u00d8\u00d9\u00e5\u0081\u00dfy\u00f2\u00b1\u00a5d\u00bcwr\u00d6\r\u0080\u00c6\u00e1\u00f7\u00e8k\u009e](+}\u0087\u0007\u00e1\u00fb\u00df\u009d\u001ef\u00a2\u0080H\u00c4\u0086\u000bF\u00b7\u0091\n\u0000\u000fw\u00ce\u008b8\u008a\u00f6\u00c3\u008c\u0098\f=~%#\u0090\u0018k\u00bf -\u008f\u0090\u00e5\u00da\u00e0\u00b3\u009e\u009d\t\\\u001d\b]\u0015\u008d\u00e6\u0016\\\u00ae\u0080\u0086\u00c9\u00d9L\u00f8\u00e2Iz\u00da\u00fa\u00da\u0010T6#\u00e7\u00ed\u00e8o\u000fL\u00a6\u00f4\u00b8V\u0094~\u00ee \u0014\u000bp\u0006\u00e8\u00aa3\b\b\u00feccy=\u0083F\b\u00f9\u00ae\u00e2n\nf\u008cg}X\u00c0\u0091e\u00a3\u0086\u0010\f~\u00c9C<&r\u00aa/\u00df]\u00a9\u00ee\u00a2\u0098\u0084\u00186\u000e\u00b1y\u001a\u00b1\b\u00dc\u00c3zc\r`\u00e7\u00b7\u00b0\u008b\u00db\\\u001ee\u00ab\u00da\u00b0(H\rG\u0017\u00b4\u00fb\u009d\u00e4\n\u0012U\u0089\u0098\u0085\u0096`\u00c0\u00cdL\u009e\u00a7O\u00b7\u00c7u\u001f\u00d0\u00b3>?\u00f1i\u0089d\u0092Q\u00a8\u00a5\u00d9y\u0018\u00d3\u00d7\u00f3\u00a8i\u00fa\u00dapu\u00e0\u00cb\u00ed3_\u00a2\u008e\u00cc\u0099\u009f\u001cK\u0017\t=\u0018!\u00f5\u00e0\u00ee\u001e\u0005o\u0005\u00e5\u00aa\u001d/\u00f6\u00fbWJ\u00b5\u0098Su\u00b0\u0092\u0094\u00a5\u0018\u00fc4:\u00a2[lN\u00b4\u00fd\u008e\u00f6\u00a0\u00faw\u00c3\u0007\u000fG\u001eIe$\u009fC\u0010\u00e1g\u00baq\u0016\u00f3\u0097.,0E\u00de\u0093J_\u00a00\r\b\u00cd\u00e6\u0080(j\u00da$)\u00det\u009c\u0082\u00a5\u00a5CJPcQ\u0016\u00e1\u00e8\u00ca\u00c2\rFx?\u000e\u00be\u0099C9n \\\u00d3S\u00ac\u0004d\u0017O\u00a8!\u00ea \u00bdL\u00e7\u00897=C\u00a3\u008f\u00b1\u0086\u00f7\u00e1\u009a8\u00d6\u00fdV\u009eX$\u0099\u00bcc\u0081\u00c8\u00c0\u0007\u0087}6r0\u00da\u00ab8\u008b\u0085\u00d6!\u00dd!\u00c7\u00b1x\u00d4\u00f4d\u0012\u00fc)?*e\u007fP\u0019\u00b1;T\u00c5\u00c7z\u00e2\u0087\u00b2\u00e5\u00e7\u00ad\u0003\u00c7{\u0097u\u0014m\u00c8\u0094h\u00fb6 q\u0091\u008f\u00d3\u00c2\u0001K\u009b\u00de>\u00bf\u00988\u000f\u00b6\u00c5[\u00a2H\u0010E\u00bc\u0015\u00e3Q8\u00eb\u00f19M \u00cf x\u00eab\u0095M&\u0012\u009ct\u00be\u00ac\u00d8Y\u00cd\u00bf\u0087\u00b3,\u00eeG\u00c2\u00afZ\u001c\u00e8\u0012\u0082\u00faL\u009c\u00d5\u00da \u00f0\u0082\u008c\u0098\u00b4\u00b9\n\u0093'\u00afo*\u0096H\b\u0018a]!\u00f8\u001do\u001b\u0091\u00ba?fUq\u00a7\u00a4\u00b7 \u00ea\u001b\u0080\u00db\u00ec\u0016\u00ea\n\u00b8\u009d.=MR\u0018\u00f94~\u00ad\u0015\u00bb@\u00d9\u00c1\u00bd\u00182\u00b6\u008c\u00e2m\u00f40x\u00b7\u00f8$=\u00c4_m\u00dc/\u0097O\u0081\u00ac\u00ad\u00c4*\r\u00f7\u0010\u0090,V\u009av\u00fa|N\u0095o\u0011\r\u00b6\u00e5O\u00ac\u0083\u00ff\u0094\u0010\u00ea\u0019Uf8\u0083g\u000eH\u001a\r\f\u00c5o\u00ef=\u0004\u00d6K\u00f9\u00b2$\u0015[\u0083> XZW)M\u00b4jO\u00f5\u008a\u00c6\u00ad\u00ca:Z\u0005)?\u00c5\u008bK\u00e9#\u0086j&r\u0085l&\u00cf\u00ab\u008et\u00bc\u001b\u0095.\u0081\u00d4Q\u0088~<\u00aa\u00a0_}\u0096\u0015\n\u001fOq \u00bd^\u0017\u00be\u008e\u0007}\u00cb\u0012\u00d7\u00f8J\u00e7\u0095\u00f5\u00dfx\u0005\r\u00a0\u00ec`<\u0005\u0085\u00ce\u00bf-\u000f%\u00c5\u00bb \\J\u0083\u00e2\u00c4\u00fb\u001a\u00bd\"\u0007]#\u00fe\u00fbY-\u00a9\u008c%g\u00cf\u00be\u0093\u00b1\u0094\u00c8\u001c}\u00f6\u00ad0\u00bc\u0018\u00ffC5\u00cb\u00d4\u00d6u\u0017\u0090\u0083\u00f6|,3\\vh\r+\u00d5\u00df\u00fax}(+\u00dd\u008b\u00cc*\u0001^\u00ff\n\u008e\u00803~\u00a3\u00c7j\u00afZk\u00e6\u00ac\u0095\u00b3@N\u00ef\u00b68\u00c9\u0097\u001d~\u00d1\u00ffR\u00ad[y\u008e!(W\u00b1\bm\u00f8U\u00ec\u00d2{\u008bG\u00f18\u009a\u00df\u00daM\u00a0w!\u00e1\u00ad\u0088\u00b62O\u00ae~A\u0089\u00bbgx\u00ca#\u001b\u00ca\u00bb\u0003\t(\u00e2O\"\u00f9\u00c9#\f\u0011\u0016u#K+ \t\u0087\u00ef\u00047\u001c\u00e8\u00a5[\u00eep2\u00c9\u00c2m\u00c2K\u0011\u0097\u00ba\u00b1\u00d5\u0083L`\u00e1(\u00f7\t\u0088\u00eb6\u00de\u008f2\u00b0\u00020\t\u00a2r\u0019l\u0086\u00ce]\u00af\u00f3N\u0098\u00c0O\u0002\b\u00db\u0084\u007f^\u001d-`|\u00cb\u000fdK\u00a5 ;\u001fKy\u00cb\f)\u00cc\u00d8\u00f4\u00a9\u00eaz\u00be=\u00b8UM\u001a\u00b4%\u00b9!\u009c\u00ab\u00fb\u00f2\n\u00ba\u00ba\u00b5r\u0018l\u00b2\u0085b\u0094\u000b\u0012\u00d7\u0016\u0091!\u00bf_5\u00f4\u00e8{\u009d\u0012\u00b8\u00bc\u0000\u00a2\u001b \u00a0\u00de+\u0010\u00b6Y\u001f?\u0011\u00f4\u00a7\u008a\u00c4\u0006\u001f\u00b5\u00f7\nc{\u00cf7\u00ab\u00cc\u00e9\u0011\u0099\u00e0!\u00a5\u00d2\u00c5 ^\b`\u0088v\u0092\u00d0\u00a6\u008a\u00d9\u008f\u0094\u00ad\u0010\u009d\\S\u00e6\u0098\u00d8>\u00f2\u00e2;b\u00bf\u0012\u0014\u00a4O\u009a\u00d5\u0010 \u00c9\u0099\u00a4\u00d9!O]\u00f9\u00c3\u0083\u00f3\u0081\u001e\u00eb\u00c1\u0018\u00b8Ct\u0081\u0080\u0013\u0087\u00fa\u00f6\u0013sOy!f\u0087\u0093't\u0084\u00fe\u0019Y\u0014\u0010\u00ebBo\u00cbQ\u00e86\u00dc{\u00f9&&\u00fc\u0092\u00f7? *\u00e7K\u0096\u00e5s\n\u00e1\u009e\u00e0\u00a95\u00b1N0\u0002\u00d4\nG\u00bf\u0087\u00a9\u00f1\u0000\u0017\u00a5`6\u00d3u\u00b3\u00a0\u0018\u001d\u00e1\u009e\u00e3H\u00dd\u00031\u0090#\u00ceTf\u00ad\u0085\u00ed%\u00d7l\u00b0\u0084\u0003(L\u0018q\u00ee\u0088\b\u001a0)\u00b6\u00c5T\u00be\u0085\u00f8JH\u0007\u00a7\u00b9~\u007f'\u00e6\u00d6D\u0010\u00fa\u0007\u00a7\u00de\u001c\u00aeB$\u00ae\u00c5\"\u00a0\u00d8\u00cd\u00b7x\u0010O\u00d9\u00e0_\u00c9\u00e9\u00a5-\u0086\u0012\u00bfF\u00e9n\u00fd 0\u00d0\\\u00a6y\u00cd;\u00c4\u00b9\u001d\u00fd\u00ae\u009cC\u00ac6_\u00ed\u00e0\u0011\u000565\u00bc\u0097^\u00e1\u00e5\t\u00ce8\u00d2a\u001e\t\f_*-pQn\u00b2\u00f5\u00c2\u00a0\u008d'\u00fb\u0010\u009d\u0081\u00fc\u00b8\u00930\r\u00d1\u001a\u00ef\u00c9\u00fd\u00f1\u00df\u00cc\n \u00f5'\u00d9c\u000f<\u00dfi\u00d0a:\u009d\u00e4\u0091\u009a\u00e8\u008aol\u00ae\u0082\u00d5@W>$K\u00c3\u00d0\u0016H\u00a2 \u0093jB \u001a\u0006E\u00eb\u00b4%\u00c3\u009c\u00bcs!\u0087\u00c2\u001d\u00ea\u0001.\u00a3\u00ec\u00d1\u00d1g\u00e8\u0001*cH\u0089\u0018l\u001b\u00adJ\u00db\u00f8\u00e2\u009d\u00be\u0097~\u00cf2\u009cR\u0011\u00e2\u000fZ\u0085\u00f7\u0013u\u0082(\u00fd\u0084\u009b&\u0013\u0089L\u00b7\u0094Ru\u0080\u00f1\u0081\u0019\u00d9\u0015\u001a\u0086\u00ab+Jp]\u001d\u00a3\u008aP\u00e2+h\u0000\u0081(\u00e9}\u00e6x\u0091\u008b\u0010\u0011\u00cb\u00817\u00edr%WatermarkWidget\u00b48\u0001\\'\u00d1\u00c0K\u0018\u00b6\u0016\u00d8\u0099q\u00eeD-9\u00bf^\u00cc\u00e2\u00e7\u00b7\u00dc\u00c1\u00cf\u009b\u0010\u00bdPD\u0082 \u00afU\u009dG;\u0002\u001db\u008f\u0000\u0094v\u00a6\u001d\u00ed\u0090\u0092\u00eap\u00b3N+\u0007\u0012W\u00ba7\u00a7\u00f5\b\u008d\u00ba\u0010\u0012\u00ac\u00cf\u001d\u00d6\u0091K Lg\u00c5S\u00f1*+V\u0010\u00be\u0090v\u00df\u00e2Q\u001c\u00ad\u0080\u001a\u001b\u00a8\u00e6\u00bd\u00c3\u00f1 \u00c4\u00aa!\u0000\u00eeb>T\u00f7\\\u001e}l\u00b0\u008e\u00cc\u00fb\u00bdG\u00be\u008f\u00f9u-\u0082\u009cv\u00b4\u00f6\u00d0^%\u0018\u0080tf\u00a3\u00ad\u00b3\u008e\u000f8\u009eD%Rc\u001bELc2\u001d*\u00ce\u00bbV vx\u00e9i\u00e4\u0014Mf\u00fcr\u00f0\b\u000e\u00b2z\u009b\u0085\u00bc\u00d6\u0097\u0017p\u00d5\u0092\u0080v\u00845\u00bc\u00fa\u0012\u00c2@E9\u00cb\u00ea\u00e9\u00cd\u00df -\u001a\u0014\u00de&\u0016:\u00a1\u0013\u00d7}\u00b5h%\u0090\u0019\u0016\\\u009d~\u001f\u00dc\u00d7\u00c1\u00f9\u00eb\u0080\u0012b\u00c7\u0016\u00beN3\u00d7\u00fa\u00a5\u00ac\u001f\u001a!l\u00b3!@\u00a4\u00ac\u00a8\u001fJK\u00e1\u0096\u00ed\u0086d\u0010\u00fc\u00ef\u0080\u00a9\u0085W\u0090\u00f4\u00c3G\u0015\u00cdl\f\u00c0\u00ce\u0010\u0084\u00f5J\u00e2\u0099\u0091D\"\u009a\u00c3(v\u0083i\u00e5\u00d28C\u00eb\u00ccq\u0095XG\u00d7\rl<\u00ad\u00e6\u00f8TG\u0016\u00962\u00cf\bOc\u00b0\u00f6\u00178\u0081\u001d\u00b6\u00d5\u001cu\u0011\"\u0085\u00b6(*\u00a1t\u00e9\\\u00d7Cf\u00b5\u00fd<\u009f@-<4\u00a8\u00b60\u00a7\nPK\u0005N\u00eb\u00c1\u00c7P\u0011\b\u00a2\u008d\u00ac \u0010DB\u00a8\u009c\u00973\u0088\u000f6{\u001a1\u00b2\u00e8N\u00f2/\u00a1\u0092\u00fc\u00c3\u0018+W\u0094\u00e7\u0094d\u00a3n\u0014(\u008d\u008cwKzp4\u008c\u0014\u00d034n%t\u00c2\u00a0K\u001c\u00f1{\u00b8Xj\u000eT\u008c\u00b5q\u0002\u00f6\u0013\t\u001c\u009cpu+F\u00d5 \u00ad\u00fb\u00f6z\u0016p2\u00c3\t\u00a4\u00f8*\u00c9\u00d0\u00fb\u0088\u00b1\u000e>'S\u00a2>\u00c3n\u00c3\u00a0\u0014\u00b3\u00a0\u000f\u00eb \u00fbq\u00eejaw\u00a9/\u008d\u00f3lC\u00f2Fy0o\u008e\u00f2\u0007\u001c\u00fd-M\u0086#6\u0097\u009b\u00c3\u00b0. \u00cf5-\u00b9\u00f4\r \u00b4I\u00b7\u007fZa\u00e9\u000fU}q\u00065(\u00df\u00d1\u00064D\u00a8\u00930\u0018\u00ba1\u0010\u00f3&\u008c\u001co\u0002*\u00feN\rX\u009d|\u00b6x\u008a `\u00d0t\u00b2\u00fb\u0084\u00e1\u0004\u0099\u009aX\u009a\u00053\u00ae\u008d\u00b82U\u0082\u00e1\u0084\u00e1$\u0017\u00b8E\u00ffw\u00e3\u0006\u001c8\u00f3\u00e54]\u007f\u00e09_q\u00f8\u00b3\u00f8\u00c0.\u001b\u0003*${[\u0092\u0005\u00b2\u00edU\u0091H\t\u0007\u008cgI \u00da\u001e\u00cf,u\u00e5\u00e0\u00feF[v#a\u009f\u00be\u00f3\u00a2\u0088R\u00ff\u00ea9!8o\u00ea\u00e4\u007f\u0011\u00ec?\u00ed\u00948D\u0093\u001e\u00b2\u00af\u0010U\u00e70\u00b3\u00ab\u0007\u0096\u00d9\u0006s@]8\u00a1\u00f3\u000f\u009b\u00194\u007f\u0007\u00cbz\u00b9\u00af\u00b1\u00a4\u0090\u00cc\u008b\u00b4x\u0098D\u00cb\u00ede \u00d2\u00a0 \u00f8h\t\u00b5\u00e3E&!R\u0090\u00835\u00d9D\u00dd\u008c\u001b\u00e8\u008a\u009f'\u00bd\t\u0084N&\u0006\u0006\u00d9\u00de\u0095V\u0010\u0015CM\u0088e\u00f8=\u009a\u00f8\fX\u00a8\u00ff8\u00e0\u00b3\u0018\u00eeF\u0012\u00e9\u00a9\u000751\u00c0}\u008a?\u00d2\u00a1rF4`\u00e8\u009e\u0005zS\u00b0\u00183^Gq*h\u00d1\u008b\u00f0\u00c3\u000fX\u00feb_.\u00a9U\u0097%\u00a0\u0090\u00d6\u0091\u0010\u00b0;\u0006\u00af\u00b1\u00fb\u00ccH\u00e6t\u00fc\u00b2\u00c3\u00b9\u0088Q\u0010*=\u00d9R\u0000Y\u00b1\u0099)q\u00e0\u0090\u00aeiJ\u00b7(\u00f0p9r\u00a7\u00f2y\u00fd\u0098\u00e1\u009f\u00e1/d\u00c5\u00e9p\u00ff\u009b\u001c\u0094\u001c;\u00fax\u00c5\u008bM\u0017\u0005\u00bdo\u009d\u00f3>\u0002x\u000f\u00f7}(-\u00e9\u00b6\u0000\u00ab\u00b6A\u009e.H*\u00e1;Vw\u00bd\u00b0\u00d76O\u00db7A\u00d9Tl&\u00bbG\u0097\u00b18\u0080\u0012\u00b8Pk\u00d9l*\u0018\u00f4\u00b0\u00bb\u00cc\u001c89A\u00d5\u00fb\u008b\u001aj\u0019\u00ac\u00e6\u00bbc\u0019\u008e\u0094\u00d9\u00b5!\u0010O\u00b4&\u009f\u00c5\u00c0\u00be5\u009f\f)\u00c9cm=\u009d\u0010\u00fc\u00ee\u00ed\u0081\u00ad\u0012#\u00fc\u000b\u00a4\u000f:G|}\u008b(G\u00c8\u0011\u00c9\u00a4*IQ\u0003>\u0094\u0086\u00ec\u000f<\u0086\u0083\u00a5\u00fa2p\u00f3\u000bgKPX\u0012'\u0007\u00f6\u00f7OU\u00a8\u00e4\u00f0F\u00e9\u0003\u0018\u00b0\u00bf\u00fe\u00a8<\u0010\u00e0$\u0017\u0018\u00af\u00ce)\u00abvd\u0099g\u00cf\u00d1\u001b\u0083\u0090M \u000e\u00f8\u00a5\"G\u001a3\u008f\u0090\u0006\u00f5f{\u0094\u0080:\u00e0\b\u00c0;v~(\u00cc\u00a4.\u0099\u00f5\n\rq\u0017(\u00a8\u00e5\u00fa\u0085\u00fa\u001dQ\u00f2\u0005&\u00c3\u008et\u008b\u001eu4\u0089\u0005\u0007\u00e51\u0013[Y\u007f]\u001b1Q\u0014\u00c6 \u00d3'\u009a&\u00cb\u00edR\u0018\u009d\br]\u008ap'\b\u009d$\u0081\u00b6D\n\u0003)\u00ca`\u00d2\u00ec\u00eaN\u00ad}".length();
                        var14_17 = 16;
                        var13_18 = -1;
lbl35:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_18;
                            ReflectionUtil157 = var15_15.substring(EnumHolder137, EnumHolder137 + var14_17);
                            RenderUtil08 = -1;
                            break block18;
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_13[var16_14++] = CrystalChams.b(var19_19).intern();
                            if ((var13_18 += var14_17) < var17_16) {
                                var14_17 = var15_15.charAt(var13_18);
                                ** continue;
                            }
                            var15_15 = "\u007f/\u00f2\u00c4\\s}4\u00fcB\u00c5\u00ce*\u00d1\u00e2*\u00d9\u00e1\u000b 3\u00cd\u009a+Pc\u0000\u00ca\u009f\u00c7\u00b0\u00d8 \u0082\u00c6\u00f0\u009e\u00db?\u00b7\u0004h\r\u00e6KD}9\u00ed\u00c97\u0092\u000b\u00c42g\u0019\u008f+{\u00b9\u00c4\"\u009f\u00c1";
                            var17_16 = "\u007f/\u00f2\u00c4\\s}4\u00fcB\u00c5\u00ce*\u00d1\u00e2*\u00d9\u00e1\u000b 3\u00cd\u009a+Pc\u0000\u00ca\u009f\u00c7\u00b0\u00d8 \u0082\u00c6\u00f0\u009e\u00db?\u00b7\u0004h\r\u00e6KD}9\u00ed\u00c97\u0092\u000b\u00c42g\u0019\u008f+{\u00b9\u00c4\"\u009f\u00c1".length();
                            var14_17 = 32;
                            var13_18 = -1;
lbl49:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_18;
                                ReflectionUtil157 = var15_15.substring(ItemUtil10, ItemUtil10 + var14_17);
                                RenderUtil08 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl54:
                        // 1 sources

                        while (true) {
                            var18_13[var16_14++] = CrystalChams.b(var19_19).intern();
                            if ((var13_18 += var14_17) < var17_16) {
                                var14_17 = var15_15.charAt(var13_18);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_19 = var11_11.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl66:
                        // 1 sources

                        ** continue;
                    }
                }
                CrystalChams.C = var18_13;
                CrystalChams.I = new String[98];
                CrystalChams.X = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v12 = v12;
                    v12[var1_21] = (byte)(var20 << var1_21 * 8 >>> 56);
                }
                var0_20.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[60];
                var3_23 = 0;
                var4_24 = "\u0081}\u00c3\u0004\u001d|\u0016\u00f4\u00cc\u001f4\u000f\u0091\u00e5K\u0099u\u00b0\u00f1\u0004B&g\t\u00ec\u00e9n\u00fc@\u00d90RX\u00cd\u00c2\u009a\u00bd\u007f\u00af\u00a3\u00e5\u00b7\u00fb\u00f1\u00e5\u00fa\u00b6\u000bk\u00da3\u00f9\u00d9{\u00ff\u00c37vuE~\u0002`\u00b6uc\u00acH\u0005\u00c0\u0010\u000e(\u00fd`\u00e1\u00c05\u00b7\u0094\u009bu\u001a\u00c3x\u0011\nI\u00ba\u00de\u00b5\u00c9\u00d7\u00ce\u00d0\u0011N\u0092\u00f2\u0098\u00a7\u0006Eq\u00bd\u00a9C\u00b2\"e!\u00bf0\u007f\u009b\u0090\u00f6\u00a0K\u00c5\u00dcs#\u00cc=c\u00c1D\u00f64p\u00e8_9w\u00d1\u00f9\u0094\u009b\u0010\u00caf\u00b0\u009b\u00f8V\u00aa\u00fbhR7\\\u00d2\u001a6\u00c4\u00ae,\u00bcE\u001b\u00cd/\u00f0Z\fj^\t\u0086\u009b\u00f3\u00a0C\u00cfa\u00fd\u009b\u00c1\u00fb\u00ff\u00fa\u0017\f\u00f70\u00a0[\u0000\u0012\u008d5\u00b8\u00f2z\u0087DB\u008a1x\u008ba~\u00e6\u0013\u008f5\u0016\u00c8f\u0082\u0083Z\u00a8\u0099$C\u0081V,.\u00b2\u00a6\u00f8\fL#AS|k\u00cb\u00ab\u0087\u00cbi\u00fc\u00bf\u00a8m\u0017\u00bd\u0098\u00e9\u00c1\u0001\u0085\u00a8U6\u0080\u009c\u00ee2\u0080\u00bf\u00b1\u001d\u0087\u0019\u00c4L\u00e8\u00f0\u0007\u00e3\u0003\u00d7\u001e6&\u000f\u008e;\u00c2\u0001\u009d:\u00f9\u0083\u00ca\u00c7\u00a8\u00a9\u00f2jt\u00fe\u00d5R\u00a4rz\u008dxY]>\u00e6\u00d5\u00a9S\u00cd\u00b5`\u0092\u009d\u00dc\u00afvS\u00a8\u00cb^\u0095\u00ab\u007f\u00bc\u0094T\u0099\u0013o\u0007\u00b0\u00af|\u00c5d\u00c3\u0086\u00b9\u0005|\u00a0\u00ca\u00f1\u00b6'\u009d\u00f3\u00b9\u0089\u00d0\u00ec\u00acL\u00ce\u00ac\u00ec.:\u00b1\Notifier\u00ad\fn\u00b4\u00eb\u008bW\u0094d\u00c4\u00ae\u00ab\u0087e\u00a8\u00cf?\u00c2\u00f1\u00d6\u00f5\u00b7S\u00cc\u009b<\u00bd$k-\u00e0C\u00e4\u0088\u0006\u00a5\u008d\n\u0089\u0096\u00cc\u00d8 \u0091\u00f3u\u0090\u0018\u0007\u0092\u00ff\OBFSTR\u00cc\u0003\u00f3\u0082 \u0018\u0016\u00b2w\u0005\u00a5@\u00e4\u0085\u00fa\u00f0\u00b1\u00aa\u001ai\u0080\u000f\u00bb\u00a2uB]-\u0000$b\u00a8v\u008b\u0098\u00fd\u00e5\u009f\u001b\u0085\u0017\u00dex\u00a0%xDj\u0016(\u00a6e\u00f1\u0014\u009c";
                var5_25 = "\u0081}\u00c3\u0004\u001d|\u0016\u00f4\u00cc\u001f4\u000f\u0091\u00e5K\u0099u\u00b0\u00f1\u0004B&g\t\u00ec\u00e9n\u00fc@\u00d90RX\u00cd\u00c2\u009a\u00bd\u007f\u00af\u00a3\u00e5\u00b7\u00fb\u00f1\u00e5\u00fa\u00b6\u000bk\u00da3\u00f9\u00d9{\u00ff\u00c37vuE~\u0002`\u00b6uc\u00acH\u0005\u00c0\u0010\u000e(\u00fd`\u00e1\u00c05\u00b7\u0094\u009bu\u001a\u00c3x\u0011\nI\u00ba\u00de\u00b5\u00c9\u00d7\u00ce\u00d0\u0011N\u0092\u00f2\u0098\u00a7\u0006Eq\u00bd\u00a9C\u00b2\"e!\u00bf0\u007f\u009b\u0090\u00f6\u00a0K\u00c5\u00dcs#\u00cc=c\u00c1D\u00f64p\u00e8_9w\u00d1\u00f9\u0094\u009b\u0010\u00caf\u00b0\u009b\u00f8V\u00aa\u00fbhR7\\\u00d2\u001a6\u00c4\u00ae,\u00bcE\u001b\u00cd/\u00f0Z\fj^\t\u0086\u009b\u00f3\u00a0C\u00cfa\u00fd\u009b\u00c1\u00fb\u00ff\u00fa\u0017\f\u00f70\u00a0[\u0000\u0012\u008d5\u00b8\u00f2z\u0087DB\u008a1x\u008ba~\u00e6\u0013\u008f5\u0016\u00c8f\u0082\u0083Z\u00a8\u0099$C\u0081V,.\u00b2\u00a6\u00f8\fL#AS|k\u00cb\u00ab\u0087\u00cbi\u00fc\u00bf\u00a8m\u0017\u00bd\u0098\u00e9\u00c1\u0001\u0085\u00a8U6\u0080\u009c\u00ee2\u0080\u00bf\u00b1\u001d\u0087\u0019\u00c4L\u00e8\u00f0\u0007\u00e3\u0003\u00d7\u001e6&\u000f\u008e;\u00c2\u0001\u009d:\u00f9\u0083\u00ca\u00c7\u00a8\u00a9\u00f2jt\u00fe\u00d5R\u00a4rz\u008dxY]>\u00e6\u00d5\u00a9S\u00cd\u00b5`\u0092\u009d\u00dc\u00afvS\u00a8\u00cb^\u0095\u00ab\u007f\u00bc\u0094T\u0099\u0013o\u0007\u00b0\u00af|\u00c5d\u00c3\u0086\u00b9\u0005|\u00a0\u00ca\u00f1\u00b6'\u009d\u00f3\u00b9\u0089\u00d0\u00ec\u00acL\u00ce\u00ac\u00ec.:\u00b1\Notifier\u00ad\fn\u00b4\u00eb\u008bW\u0094d\u00c4\u00ae\u00ab\u0087e\u00a8\u00cf?\u00c2\u00f1\u00d6\u00f5\u00b7S\u00cc\u009b<\u00bd$k-\u00e0C\u00e4\u0088\u0006\u00a5\u008d\n\u0089\u0096\u00cc\u00d8 \u0091\u00f3u\u0090\u0018\u0007\u0092\u00ff\OBFSTR\u00cc\u0003\u00f3\u0082 \u0018\u0016\u00b2w\u0005\u00a5@\u00e4\u0085\u00fa\u00f0\u00b1\u00aa\u001ai\u0080\u000f\u00bb\u00a2uB]-\u0000$b\u00a8v\u008b\u0098\u00fd\u00e5\u009f\u001b\u0085\u0017\u00dex\u00a0%xDj\u0016(\u00a6e\u00f1\u0014\u009c".length();
                var2_26 = 0;
                while (true) {
                    var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                    v13 = var6_22;
                    v14 = var3_23++;
                    v15 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                    v16 = -1;
                    break block20;
                    break;
                }
lbl93:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_26 < var5_25) ** continue;
                    var4_24 = " >\u00cc\u001a/5\u008dP\u0096\u00ec\u008e\u00ca\u00ea\u00ae\u0088\b";
                    var5_25 = " >\u00cc\u001a/5\u008dP\u0096\u00ec\u008e\u00ca\u00ea\u00ae\u0088\b".length();
                    var2_26 = 0;
                    while (true) {
                        var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                        v13 = var6_22;
                        v14 = var3_23++;
                        v15 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                        v16 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl106:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_26 < var5_25) ** continue;
                    break block21;
                    break;
                }
            }
            var8_28 = v15;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            v17 = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[WatermarkWidget] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl119:
                // 1 sources

                ** continue;
            }
        }
        CrystalChams.P = var6_22;
        CrystalChams.Q = new Integer[60];
        29874298547377499L ^ var20;
        var40_30 = new KProperty[32];
        5897825477415455435L ^ var20;
        8729912455550887626L ^ var20;
        var40_30[0] = Reflection.property1(new PropertyReference1Impl(CrystalChams.class, "types", "getTypes()Lsu/catlean/SettingGroup;", 0));
        6767382404411761504L ^ var20;
        1851970659184348885L ^ var20;
        var40_30[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "default", "getDefault()Z", 0));
        4249635047966027148L ^ var20;
        8225092577111240666L ^ var20;
        var40_30[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "box", "getBox()Z", 0));
        2635734997397387226L ^ var20;
        7916165969642279810L ^ var20;
        var40_30[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "frame", "getFrame()Z", 0));
        3805254078175751853L ^ var20;
        295798085744999566L ^ var20;
        var40_30[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "shaderVal", "getShaderVal()Z", 0));
        1084739637601606421L ^ var20;
        4278173667567220907L ^ var20;
        var40_30[5] = Reflection.property1(new PropertyReference1Impl(CrystalChams.class, "renderMode", "getRenderMode()Lsu/catlean/EnumHolder77;", 0));
        6938320188350274269L ^ var20;
        501736163954411804L ^ var20;
        6413930875235496989L ^ var20;
        var40_30[6] = Reflection.property1(new PropertyReference1Impl(CrystalChams.class, "shaderMode", "getShaderMode()Lsu/catlean/EnumHolder62;", 0));
        8526944608324048742L ^ var20;
        3128587590380339026L ^ var20;
        938504453800979715L ^ var20;
        var40_30[7] = Reflection.property1(new PropertyReference1Impl(CrystalChams.class, "shaderColor", "getShaderColor()Ljava/awt/Color;", 0));
        460232634947617992L ^ var20;
        7994691848799049430L ^ var20;
        5995194511782398562L ^ var20;
        var40_30[8] = Reflection.property1(new PropertyReference1Impl(CrystalChams.class, "fillColor", "getFillColor()Ljava/awt/Color;", 0));
        910275488012697145L ^ var20;
        1056187085287607181L ^ var20;
        3830657294942114521L ^ var20;
        var40_30[9] = Reflection.property1(new PropertyReference1Impl(CrystalChams.class, "lineColor", "getLineColor()Ljava/awt/Color;", 0));
        8615724399315165256L ^ var20;
        4906879698751223809L ^ var20;
        6070726587185031434L ^ var20;
        var40_30[10] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "glass", "getGlass()Z", 0));
        3244632620522830702L ^ var20;
        1053229447898957240L ^ var20;
        927575674434879253L ^ var20;
        var40_30[11] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "borders", "getBorders()Z", 0));
        5051079158874605602L ^ var20;
        8988329105474583820L ^ var20;
        7031447211598258847L ^ var20;
        var40_30[12] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "radiusValue", "getRadiusValue()F", 0));
        77028219840444785L ^ var20;
        6477691107518415467L ^ var20;
        1762437093206858637L ^ var20;
        var40_30[13] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "distanceValue", "getDistanceValue()F", 0));
        2932837417949201711L ^ var20;
        4651345459912724852L ^ var20;
        5585480875584022133L ^ var20;
        var40_30[14] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "glowAlphaValue", "getGlowAlphaValue()F", 0));
        1599948695618789857L ^ var20;
        4855733949844986483L ^ var20;
        7805613225579158869L ^ var20;
        var40_30[15] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "lineWithValue", "getLineWithValue()F", 0));
        1638103347838454207L ^ var20;
        5402446381499394900L ^ var20;
        1053442362162443702L ^ var20;
        var40_30[16] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "alpha", "getAlpha()F", 0));
        7533013062359042902L ^ var20;
        5591268969523376009L ^ var20;
        7001187453437637047L ^ var20;
        var40_30[17] = Reflection.property1(new PropertyReference1Impl(CrystalChams.class, "secondColor", "getSecondColor()Ljava/awt/Color;", 0));
        2765410938694269777L ^ var20;
        433360704896636907L ^ var20;
        3036035007920327550L ^ var20;
        var40_30[18] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "colorModeValue", "getColorModeValue()Lsu/catlean/EnumHolder46;", 0));
        3339495229253844919L ^ var20;
        8616933500814552592L ^ var20;
        5786819007024448186L ^ var20;
        var40_30[19] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "glowQualityValue", "getGlowQualityValue()I", 0));
        8819144939179964019L ^ var20;
        6667821986586670163L ^ var20;
        8697575118755956105L ^ var20;
        var40_30[20] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "glowRadiusValue", "getGlowRadiusValue()F", 0));
        734746425736231557L ^ var20;
        7507083929977230135L ^ var20;
        4308556280632177931L ^ var20;
        var40_30[21] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "glowAlphaMultValue", "getGlowAlphaMultValue()F", 0));
        7268437939295864667L ^ var20;
        6333785337210413992L ^ var20;
        6483092572330795623L ^ var20;
        var40_30[22] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "fillAlphaMultValue", "getFillAlphaMultValue()F", 0));
        7573773151728573032L ^ var20;
        6315629117484700338L ^ var20;
        7929727792907931800L ^ var20;
        var40_30[23] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "saturation", "getSaturation()F", 0));
        7402008285054638079L ^ var20;
        7777299946028015279L ^ var20;
        4561746061205999676L ^ var20;
        var40_30[24] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "brightness", "getBrightness()F", 0));
        6953928003375419955L ^ var20;
        8094249955170947135L ^ var20;
        8710175161522344494L ^ var20;
        var40_30[25] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "hDistance", "getHDistance()I", 0));
        3163954179261412417L ^ var20;
        3795562649264677164L ^ var20;
        7353224546412544712L ^ var20;
        var40_30[26] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "vDistance", "getVDistance()I", 0));
        2058123828995101062L ^ var20;
        5953483815224323210L ^ var20;
        7379986846420073505L ^ var20;
        var40_30[27] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(CrystalChams.class, "texture", "getTexture()Z", 0));
        7266023704023555093L ^ var20;
        737061115938624710L ^ var20;
        7862803515198443387L ^ var20;
        var40_30[28] = Reflection.property1(new PropertyReference1Impl(CrystalChams.class, "scale", "getScale()F", 0));
        5183126706936603618L ^ var20;
        7751283343398602600L ^ var20;
        2098174177538811642L ^ var20;
        var40_30[29] = Reflection.property1(new PropertyReference1Impl(CrystalChams.class, "ageScale", "getAgeScale()Z", 0));
        8493146998056900381L ^ var20;
        5030000744603170803L ^ var20;
        7211541847202656699L ^ var20;
        var40_30[30] = Reflection.property1(new PropertyReference1Impl(CrystalChams.class, "speed", "getSpeed()F", 0));
        4279664034622999954L ^ var20;
        4066021139670981383L ^ var20;
        6820142213956629338L ^ var20;
        var40_30[31] = Reflection.property1(new PropertyReference1Impl(CrystalChams.class, "amplitude", "getAmplitude()F", 0));
        CrystalChams.O = var40_30;
        CrystalChams.w = new CrystalChams(var37_9, var38_10);
        5101905126260918738L ^ var20;
        CrystalChams.V = SettingFactory.G(CrystalChams.w, "types", EnumHolder108.BOOLS, null, var27_4, 4, null);
        4249866951166384554L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.q = SettingFactory.R(CrystalChams.w, "default", false, CrystalChams.w.k(var24_2, var25_3), null, 8, var33_7, null);
        2072514815186677385L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.v = SettingFactory.R(CrystalChams.w, "box", false, CrystalChams.w.k(var24_2, var25_3), null, 8, var33_7, null);
        4593025647649045989L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.Y = SettingFactory.R(CrystalChams.w, "frame", false, CrystalChams.w.k(var24_2, var25_3), null, 8, var33_7, null);
        2796901285362002002L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.U = SettingFactory.R(CrystalChams.w, "shader", false, CrystalChams.w.k(var24_2, var25_3), null, 8, var33_7, null);
        6667872141576005377L ^ var20;
        CrystalChams.B = SettingFactory.M((ModuleApi)CrystalChams.w, "render-mode", EnumHolder77.BOTH, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, S(), ()Ljava/lang/Boolean;)(), 4, null, var29_5);
        7697978759317586181L ^ var20;
        CrystalChams.x = SettingFactory.M((ModuleApi)CrystalChams.w, "shader-mode", EnumHolder62.DEFAULT, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, u(), ()Ljava/lang/Boolean;)(), 4, null, var29_5);
        2983772894897426672L ^ var20;
        4365291295211076257L ^ var20;
        2524016516244489587L ^ var20;
        2524016516244489587L ^ var20;
        2524016516244489587L ^ var20;
        CrystalChams.L = SettingFactory.F(CrystalChams.w, "shader-color", new Color(255, 255, 255, 255), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, R(), ()Ljava/lang/Boolean;)(), 4, var35_8, null);
        335607230211641220L ^ var20;
        2524016516244489587L ^ var20;
        2524016516244489587L ^ var20;
        2524016516244489587L ^ var20;
        753488286451384334L ^ var20;
        5051079158874605602L ^ var20;
        CrystalChams.A = SettingFactory.F(CrystalChams.w, "fill", new Color(255, 255, 255, 120), null, null, 12, var35_8, null);
        591937182505717446L ^ var20;
        2524016516244489587L ^ var20;
        2524016516244489587L ^ var20;
        2524016516244489587L ^ var20;
        2524016516244489587L ^ var20;
        5051079158874605602L ^ var20;
        CrystalChams.i = SettingFactory.F(CrystalChams.w, "line", new Color(255, 255, 255, 255), null, null, 12, var35_8, null);
        1317813182535485766L ^ var20;
        CrystalChams.e = SettingFactory.R(CrystalChams.w, "glass", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U2(), ()Ljava/lang/Boolean;)(), 4, var33_7, null);
        7443455770497036144L ^ var20;
        CrystalChams.f = SettingFactory.R(CrystalChams.w, "border", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v(), ()Ljava/lang/Boolean;)(), 4, var33_7, null);
        5500975132583994272L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.u = SettingFactory.g(CrystalChams.w, "radius", 6.0f, RangesKt.rangeTo(0.0f, 15.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Uc(), ()Ljava/lang/Boolean;)(), 8, var31_6, null);
        5947415231502051187L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.t = SettingFactory.g(CrystalChams.w, "distance", 1.3f, RangesKt.rangeTo(0.0f, 15.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, I(), ()Ljava/lang/Boolean;)(), 8, var31_6, null);
        4614260407634830859L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.l = SettingFactory.g(CrystalChams.w, "glow-alpha", 1.7f, RangesKt.rangeTo(1.0f, 5.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Q(), ()Ljava/lang/Boolean;)(), 8, var31_6, null);
        4615919191897554314L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.y = SettingFactory.g(CrystalChams.w, "line-width", 4.0f, RangesKt.rangeTo(1.0f, 4.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Un(), ()Ljava/lang/Boolean;)(), 8, var31_6, null);
        4211645829634560358L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.J = SettingFactory.g(CrystalChams.w, "alpha", 0.2f, RangesKt.rangeTo(0.0f, WatermarkWidget.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, h(), ()Ljava/lang/Boolean;)(), 8, var31_6, null);
        7910766552890203029L ^ var20;
        2524016516244489587L ^ var20;
        2524016516244489587L ^ var20;
        2524016516244489587L ^ var20;
        2524016516244489587L ^ var20;
        CrystalChams.S = SettingFactory.F(CrystalChams.w, "second-color", new Color(255, 255, 255, 255), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, d(), ()Ljava/lang/Boolean;)(), 4, var35_8, null);
        1800033805231489583L ^ var20;
        CrystalChams.o = SettingFactory.M((ModuleApi)CrystalChams.w, "color-mode", EnumHolder46.RGB, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, r(), ()Ljava/lang/Boolean;)(), 4, null, var29_5);
        5602229981304470164L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.r = SettingFactory.o(CrystalChams.w, "glow-quality", WatermarkWidget, new IntRange(1, 4), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, UF(), ()Ljava/lang/Boolean;)(), 8, null);
        3921929145591831763L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.z = SettingFactory.g(CrystalChams.w, "glow-radius", 4.0f, RangesKt.rangeTo(1.0f, 16.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Uq(), ()Ljava/lang/Boolean;)(), 8, var31_6, null);
        5395114382727586308L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.k = SettingFactory.g(CrystalChams.w, "glow-alpha-multiplier", WatermarkWidget.0f, RangesKt.rangeTo(0.0f, 4.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, y(), ()Ljava/lang/Boolean;)(), 8, var31_6, null);
        1330491243714317245L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.s = SettingFactory.g(CrystalChams.w, "fill-alpha-multiplier", 0.6f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, m(), ()Ljava/lang/Boolean;)(), 8, var31_6, null);
        1061139330979253870L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.d = SettingFactory.g(CrystalChams.w, "saturation", 0.7f, RangesKt.rangeTo(0.0f, 5.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, UT(), ()Ljava/lang/Boolean;)(), 8, var31_6, null);
        5576916709879767482L ^ var20;
        460232634947617992L ^ var20;
        CrystalChams.K = SettingFactory.g(CrystalChams.w, "brightness", WatermarkWidget.0f, RangesKt.rangeTo(0.0f, 45.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, UR(), ()Ljava/lang/Boolean;)(), 8, var31_6, null);
        6599258876342066651L ^ var20;
        6085746883438498264L ^ var20;
        676194708173358499L ^ var20;
        7402008285054638079L ^ var20;
        CrystalChams.n = SettingFactory.o(CrystalChams.w, "max-horizontal-distance", 64, new IntRange(1, 256), var22Fixall, null, null, 24, null);
        8627845766478200187L ^ var20;
        3704412137680522894L ^ var20;
        2225865966158466895L ^ var20;
        7402008285054638079L ^ var20;
        CrystalChams.W = SettingFactory.o(CrystalChams.w, "max-vertical-distance", 32, new IntRange(1, 256), var22Fixall, null, null, 24, null);
        724914680853378373L ^ var20;
        5051079158874605602L ^ var20;
        CrystalChams.b = SettingFactory.R(CrystalChams.w, "texture", true, null, null, 12, var33_7, null);
        4217271444804417722L ^ var20;
        7402008285054638079L ^ var20;
        CrystalChams.T = SettingFactory.g(CrystalChams.w, "scale", 1.0f, RangesKt.rangeTo(0.1f, WatermarkWidget.0f), null, null, 24, var31_6, null);
        6266065354838283907L ^ var20;
        CrystalChams.m = SettingFactory.R(CrystalChams.w, "age-scale", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, W(), ()Ljava/lang/Boolean;)(), 4, var33_7, null);
        4224217264464682078L ^ var20;
        7402008285054638079L ^ var20;
        CrystalChams.N = SettingFactory.g(CrystalChams.w, "speed", 0.2f, RangesKt.rangeTo(0.0f, 1.0f), null, null, 24, var31_6, null);
        7171213282824045224L ^ var20;
        7402008285054638079L ^ var20;
        CrystalChams.g = SettingFactory.g(CrystalChams.w, "amplitude", 0.4f, RangesKt.rangeTo(0.0f, 1.0f), null, null, 24, var31_6, null);
        CrystalChams.R = new RenderUtil09();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x759F;
        if (I[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])M.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    M.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/CrystalChams", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = C[n11].getBytes("ISO-8859-1");
            CrystalChams.I[n11] = CrystalChams.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return I[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = CrystalChams.a(n10, l10);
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
            throw new RuntimeException("su/catlean/CrystalChams" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x20E2;
        if (Q[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = P[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])X.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    X.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/CrystalChams", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            CrystalChams.Q[n11] = n12;
        }
        return Q[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = CrystalChams.b(n10, l10);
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
            throw new RuntimeException("su/catlean/CrystalChams" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CrystalChams.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CrystalChams.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

