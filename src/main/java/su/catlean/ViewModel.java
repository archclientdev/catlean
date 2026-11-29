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
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionfc;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.HandModifyEvent;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;

public final class ViewModel
extends ModuleBase {
    @NotNull
    public static final ViewModel f;
    static final /* synthetic */ KProperty[] s;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final LambdaFn36 b;
    @NotNull
    private static final LambdaFn33 L;
    @NotNull
    private static final LambdaFn33 w;
    @NotNull
    private static final LambdaFn33 v;
    @NotNull
    private static final LambdaFn33 t;
    @NotNull
    private static final LambdaFn33 X;
    @NotNull
    private static final LambdaFn33 W;
    @NotNull
    private static final LambdaFn33 A;
    @NotNull
    private static final BooleanSetting e;
    @NotNull
    private static final BooleanSetting P;
    @NotNull
    private static final BooleanSetting B;
    @NotNull
    private static final LambdaFn33 O;
    @NotNull
    private static final LambdaFn36 Q;
    @NotNull
    private static final LambdaFn33 z;
    @NotNull
    private static final LambdaFn33 o;
    @NotNull
    private static final LambdaFn33 N;
    @NotNull
    private static final LambdaFn33 M;
    @NotNull
    private static final LambdaFn33 J;
    @NotNull
    private static final LambdaFn33 k;
    @NotNull
    private static final LambdaFn33 Y;
    @NotNull
    private static final BooleanSetting r;
    @NotNull
    private static final BooleanSetting g;
    @NotNull
    private static final BooleanSetting d;
    @NotNull
    private static final LambdaFn33 C;
    @NotNull
    private static final LambdaFn36 R;
    @NotNull
    private static final LambdaFn33 c;
    @NotNull
    private static final LambdaFn33 u;
    @NotNull
    private static final LambdaFn33 y;
    private static float I;
    private static float n;
    private static float m;
    private static float V;
    private static float l;
    private static float K;
    private static final long i;
    private static final String[] q;
    private static final String[] x;
    private static final Map S;
    private static final long[] U;
    private static final Integer[] CrystalDamageCalc;
    private static final Map UniformBuffer;

    private ViewModel(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x7878DBD46EA6L;
        long cfr_ignored_0 = 0x37D4781584861A60L ^ l10;
        super(l11, "view-model", CategoryRegistry.g(), null, 4, null);
    }

    private final boolean Y(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x7891B99AC96FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, s[0], (short)n11, n12);
    }

    private final void e(boolean bl2, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x573B527B604DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        T.P(this, n10, s[0], (short)n11, bl2, (short)n12);
    }

    private final SettingGroup R(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x772A806DD76BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)b.k((short)n10, this, s[1], (short)n11, n12);
    }

    private final void n(long l10, SettingGroup pj2) {
        long l11 = (l10 = i ^ l10) ^ 0x367F17D80CA6L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        b.P(this, n10, s[1], (short)n11, pj2, (short)n12);
    }

    private final float A(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x33E146394062L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)L.k((short)n10, this, s[WatermarkWidget], (short)n11, n12)).floatValue();
    }

    private final void D(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x1DA9567C28CEL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        L.P(this, n10, s[WatermarkWidget], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float J(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x20475D930BAFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)w.k((short)n10, this, s[3], (short)n11, n12)).floatValue();
    }

    private final void s(long l10, float f10) {
        long l11 = (l10 = i ^ l10) ^ 0xCDEC25E036EL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        w.P(this, n10, s[3], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float e(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x55CEFE853475L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)v.k((short)n10, this, s[4], (short)n11, n12)).floatValue();
    }

    private final void P(long l10, float f10) {
        long l11 = (l10 = i ^ l10) ^ 0x6B46FC5931FEL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        v.P(this, n10, s[4], (short)n11, Float.valueOf(f10), (short)n12);
    }

    public final float h(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x3B731BAB0CB2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)t.k((short)n10, this, s[5], (short)n11, n12)).floatValue();
    }

    public final void n(float f10, long a10) {
        long l10 = (a10 = i ^ a10) ^ 0x4C23709B202BL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        CallSite callSite = ReflectionInterop.a("A", (long)7189144639103380597L, (long)a10);
        try {
            t.P(this, n10, s[5], (short)n11, Float.valueOf(f10), (short)n12);
            if (ReflectionInterop.a("A", (long)7150463549824263761L, (long)a10) == null) {
                ReflectionInterop.a("A", (Object)new String[1], (long)7150006526355379048L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final float K(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x7C274BCDB745L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)X.k((short)n10, this, s[ViewModel.c("x", (int)10341, (long)(0x597FC34D2F0D7A4FL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void w(int n10, byte by2, int n11, float f10) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ i;
        long l11 = l10 ^ 0x41CFF7662B1L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        X.P(this, n12, s[ViewModel.c("x", (int)16120, (long)(0x39F83FD5A2A30923L ^ l10))], (short)n13, Float.valueOf(f10), (short)n14);
    }

    private final float W(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x54DA1E39A8D4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)W.k((short)n10, this, s[ViewModel.c("x", (int)30524, (long)(0x5992C566BC333AB8L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void y(long l10, float f10) {
        long l11 = (l10 = i ^ l10) ^ 0x38580A1A1FA6L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        W.P(this, n10, s[ViewModel.c("x", (int)2129, (long)(0x49FC7AC19770C2BBL ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float H(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x53543240DE0CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0xF5CD74CCAACF8FFL ^ l10;
        return ((Number)A.k((short)n10, this, s[8], (short)n11, n12)).floatValue();
    }

    private final void K(long l10, float f10) {
        long l11 = (l10 = i ^ l10) ^ 0xD46F0BC1D27L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        A.P(this, n10, s[ViewModel.c("x", (int)29819, (long)(0x51E0ADBBC6993C30L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final boolean qK(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x475C64202528L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)e.k((short)n10, this, s[ViewModel.c("x", (int)4144, (long)(0x479D8083D637506CL ^ l10))], (short)n11, n12);
    }

    private final void x(boolean bl2, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x65A93969F26BL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        e.P(this, n10, s[ViewModel.c("x", (int)31815, (long)(0x204CBD38BC665B5AL ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean y(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x90D868851B8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)P.k((short)n10, this, s[ViewModel.c("x", (int)5345, (long)(0x68AE1B154DEDA02CL ^ l10))], (short)n11, n12);
    }

    private final void C(boolean bl2, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x87892B83303L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        P.P(this, n10, s[ViewModel.c("x", (int)29809, (long)(0xCCDE6BED01A1208L ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean i(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ i;
        long l11 = l10 ^ 0x1867CE7EC7A1L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)B.k((short)n12, this, s[ViewModel.c("x", (int)28672, (long)(0x6A534248348452FDL ^ l10))], (short)n13, n14);
    }

    private final void p(boolean bl2, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x681901962DDL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        B.P(this, n10, s[ViewModel.c("x", (int)32723, (long)(0x4932298DE1F5C87EL ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final float qq(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x2FC7350A5DDDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)O.k((short)n10, this, s[ViewModel.c("x", (int)22519, (long)(0x1F89DDA2DCF76F70L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void q(long l10, float f10) {
        long l11 = (l10 = i ^ l10) ^ 0xC6FB9DA9068L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        O.P(this, n10, s[ViewModel.c("x", (int)30515, (long)(0xC1D1D09F4FA321EL ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final SettingGroup L(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x41FFDD85A8CDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)Q.k((short)n10, this, s[ViewModel.c("x", (int)2369, (long)(0xBE955CAF5D244E4L ^ l10))], (short)n11, n12);
    }

    private final void K(SettingGroup pj2, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x76C4BC46F118L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Q.P(this, n10, s[ViewModel.c("x", (int)11359, (long)(0x529331BD7AD1883AL ^ l10))], (short)n11, pj2, (short)n12);
    }

    private final float U(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x19C118D58B85L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)z.k((short)n10, this, s[ViewModel.c("x", (int)9195, (long)(0x451ADF926EEACD15L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void J(long l10, float f10) {
        long l11 = (l10 = i ^ l10) ^ 0x13BC22055C0DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        z.P(this, n10, s[ViewModel.c("x", (int)28141, (long)(0x6299D3BF5B31E4A9L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float f(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x5D4E84EFA808L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)o.k((short)n10, this, s[ViewModel.c("x", (int)13150, (long)(0x6507BDB9FAB2FE25L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void O(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x40C72CE3A699L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        o.P(this, n10, s[ViewModel.c("x", (int)21929, (long)(0x5E9F4B3E41482674L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float j(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x604AA246813FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)N.k((short)n10, this, s[ViewModel.c("x", (int)19478, (long)(0x3CC9415B1E66A857L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void A(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x279845AAFCBBL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        N.P(this, n10, s[ViewModel.c("x", (int)21004, (long)(0x723834D39A6DFBC0L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float V(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x46EBC5E5C033L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)M.k((short)n10, this, s[ViewModel.c("x", (int)1042, (long)(0x20A1FA2DEBE8215CL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void i(long l10, float f10) {
        long l11 = (l10 = i ^ l10) ^ 0x6CC6B8B3E32DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        M.P(this, n10, s[ViewModel.c("x", (int)25693, (long)(0x5CFB99FA31C85231L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float m(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ i;
        long l11 = l10 ^ 0x48A7EE905BC1L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)J.k((short)n12, this, s[ViewModel.c("x", (int)26891, (long)(0x41FC71F1F259D7A1L ^ l10))], (short)n13, n14)).floatValue();
    }

    private final void f(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x67543FE90903L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        J.P(this, n10, s[ViewModel.c("x", (int)25501, (long)(0x73E55A39D3923FFCL ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float x(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0xD1AE4BF4A79L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)k.k((short)n10, this, s[ViewModel.c("x", (int)6521, (long)(0x4B71150F5EA9B67FL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void F(float f10, int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ i;
        long l11 = l10 ^ 0x2E62A1D11AA8L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        k.P(this, n12, s[ViewModel.c("x", (int)548, (long)(0x5B79AD1B80A4CDE4L ^ l10))], (short)n13, Float.valueOf(f10), (short)n14);
    }

    private final float s(int n10, char c10, char c11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)c11 << 48 >>> 48) ^ i;
        long l11 = l10 ^ 0x3394CA48BD5CL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x3B8F505242B2D2C0L ^ l10;
        return ((Number)Y.k((short)n11, this, s[20], (short)n12, n13)).floatValue();
    }

    private final void t(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x4EC14CD53DCL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Y.P(this, n10, s[ViewModel.c("x", (int)26708, (long)(0x4FA273A1BCC3EEE3L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final boolean M(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ i;
        long l11 = l10 ^ 0x266A9B213B96L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)r.k((short)n11, this, s[ViewModel.c("x", (int)29230, (long)(0x4C7B190D3DF2CDDL ^ l10))], (short)n12, n13);
    }

    private final void J(boolean bl2, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x2B85F221DD79L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        r.P(this, n10, s[ViewModel.c("x", (int)21556, (long)(0x6D80C71DD7455C00L ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean u(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x4E9570A41292L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)g.k((short)n10, this, s[ViewModel.c("x", (int)6756, (long)(0x1BF30437D063ED9FL ^ l10))], (short)n11, n12);
    }

    private final void I(boolean bl2, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x4B1D420D32EL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        g.P(this, n10, s[ViewModel.c("x", (int)24691, (long)(0x1F44B7568D27E61EL ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean c(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ i;
        long l11 = l10 ^ 0x4B48642B79C4L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)d.k((short)n12, this, s[ViewModel.c("x", (int)24570, (long)(0x69D984F6373EC344L ^ l10))], (short)n13, n14);
    }

    private final void D(char c10, short s10, int n10, boolean bl2) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ i;
        long l11 = l10 ^ 0x287226DAC97EL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        d.P(this, n11, s[ViewModel.c("x", (int)29148, (long)(0x7832A24C2485EDDCL ^ l10))], (short)n12, bl2, (short)n13);
    }

    private final float r(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ i;
        long l12 = l11 ^ 0x5BAC5CE1458BL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        long cfr_ignored_0 = 0x4070F57914D44196L ^ l11;
        return ((Number)C.k((short)n10, this, s[24], (short)n11, n12)).floatValue();
    }

    private final void X(long l10, float f10) {
        long l11 = (l10 = i ^ l10) ^ 0x90F773623A7L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        C.P(this, n10, s[ViewModel.c("x", (int)3302, (long)(0x523B29B270387A38L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final SettingGroup Q(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x325F966945D2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)R.k((short)n10, this, s[ViewModel.c("x", (int)27147, (long)(0x283E1EE797CBCA8DL ^ l10))], (short)n11, n12);
    }

    private final void i(SettingGroup pj2, int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ i;
        long l11 = l10 ^ 0x743DF51E477DL;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        R.P(this, n12, s[ViewModel.c("x", (int)9174, (long)(0x4C3211C40D5F31DFL ^ l10))], (short)n13, pj2, (short)n14);
    }

    private final float q0(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0xEABC9D7D3E4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)c.k((short)n10, this, s[ViewModel.c("x", (int)8663, (long)(0x7E9F8E3339EE9751L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void j(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x497A236421FBL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        c.P(this, n10, s[ViewModel.c("x", (int)3200, (long)(0x2122C77330DFF834L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float t(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x6E7DBDD94CDEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)u.k((short)n10, this, s[ViewModel.c("x", (int)6518, (long)(0xC03A093B15F30C9L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void Q(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x6C9CFB0C8B12L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        u.P(this, n10, s[ViewModel.c("x", (int)12541, (long)(0x1366A41615646E8CL ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float T(char c10, long l10) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ i;
        long l12 = l11 ^ 0x58A34902433CL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)y.k((short)n10, this, s[ViewModel.c("x", (int)6634, (long)(0x34BE2A101DA73F87L ^ l11))], (short)n11, n12)).floatValue();
    }

    private final void x(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x6F4B9C3D002L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        y.P(this, n10, s[ViewModel.c("x", (int)13229, (long)(0x6B1C20AB376AB6E7L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float d(float f10, long l10, float f11) {
        float f12;
        block10: {
            block9: {
                float f13;
                float f14;
                block11: {
                    float f15;
                    block8: {
                        l10 = i ^ l10;
                        CallSite callSite = ReflectionInterop.a("A", (long)1154788011676229559L, (long)l10);
                        try {
                            try {
                                try {
                                    float f16 = f10 - f11 - 180.0f;
                                    f15 = f16 == 0.0f ? 0 : (f16 < 0.0f ? -1 : 1);
                                    if (callSite == null) break block8;
                                    if (f15 > 0) break block9;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                f12 = f10 - f11;
                                if (l10 < 0L) break block10;
                                f14 = -180.0f;
                                if (callSite == null) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            float f17 = f12 - f14;
                            f15 = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (f15 <= 0) break block9;
                        f13 = f10;
                        f14 = f11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                f12 = f13 - f14;
                break block10;
            }
            f12 = 180.0f;
        }
        return f12;
    }

    @Flow
    public final void O(@NotNull PlayerUpdateEvent e10) {
        String string;
        long l10;
        block45: {
            ViewModel lj2;
            long l11;
            long l12;
            int n10;
            int n11;
            int n12;
            int n13;
            long l13;
            block44: {
                boolean bl2;
                block42: {
                    int n14;
                    int n15;
                    int n16;
                    block43: {
                        int n17;
                        int n18;
                        long l14;
                        block40: {
                            long l15;
                            block41: {
                                int n19;
                                int n20;
                                long l16;
                                block38: {
                                    int n21;
                                    int n22;
                                    int n23;
                                    block39: {
                                        long l17;
                                        long l18;
                                        long l19;
                                        block36: {
                                            int n24;
                                            int n25;
                                            int n26;
                                            block37: {
                                                long l20;
                                                long l21;
                                                block34: {
                                                    long l22;
                                                    block35: {
                                                        long l23 = l10 = i ^ 0x39E9519ABA76L;
                                                        long l24 = l23 ^ 0x50B5204D0D20L;
                                                        l13 = l24 >>> 8;
                                                        n13 = (int)(l24 << 56 >>> 56);
                                                        l19 = l23 ^ 0x584D4EEC96A7L;
                                                        l18 = l23 ^ 0xC371F29E596L;
                                                        long l25 = l23 ^ 0x388DB6E4F5F7L;
                                                        n12 = (int)(l25 >>> 32);
                                                        n11 = (int)(l25 << 32 >>> 48);
                                                        n10 = (int)(l25 << 48 >>> 48);
                                                        l14 = l23 ^ 0x603981302D2L;
                                                        l16 = l23 ^ 0x6625D07CF1B2L;
                                                        long l26 = l23 ^ 0x2D73E78D733DL;
                                                        n23 = (int)(l26 >>> 48);
                                                        n22 = (int)(l26 << 16 >>> 32);
                                                        n21 = (int)(l26 << 48 >>> 48);
                                                        l22 = l23 ^ 0x214FA241913L;
                                                        l12 = l23 ^ 0x59DFB58AB6DL;
                                                        long l27 = l23 ^ 0x4C45188C6D83L;
                                                        l17 = l23 ^ 0x24DE49A61576L;
                                                        long l28 = l23 ^ 0x137EB2D28F0AL;
                                                        n26 = (int)(l28 >>> 32);
                                                        n25 = (int)(l28 << 32 >>> 48);
                                                        n24 = (int)(l28 << 48 >>> 48);
                                                        long l29 = l23 ^ 0x40511887316FL;
                                                        n16 = (int)(l29 >>> 32);
                                                        n15 = (int)(l29 << 32 >>> 48);
                                                        n14 = (int)(l29 << 48 >>> 48);
                                                        l15 = l23 ^ 0x458C0C085A39L;
                                                        l21 = l23 ^ 0x3929E58FE717L;
                                                        long l30 = l23 ^ 0x2F134E44E219L;
                                                        n18 = (int)(l30 >>> 32);
                                                        n17 = (int)(l30 << 32 >>> 32);
                                                        long l31 = l23 ^ 0x43BE923C136AL;
                                                        n20 = (int)(l31 >>> 32);
                                                        n19 = (int)(l31 << 32 >>> 32);
                                                        long l32 = l23 ^ 0x773E3761FFEEL;
                                                        l20 = l23 ^ 0x5FC36295E07FL;
                                                        l11 = l23 ^ 0x14333170AB58L;
                                                        long l33 = l23 ^ 0x56D10E39A00L;
                                                        int n27 = (int)(l33 >>> 32);
                                                        int n28 = (int)(l33 << 32 >>> 56);
                                                        int n29 = (int)(l33 << 40 >>> 40);
                                                        Intrinsics.checkNotNullParameter(e10, "e");
                                                        I = this.W(l20);
                                                        n = this.K(l32);
                                                        m = this.H(l19);
                                                        V = this.x(l14);
                                                        string = "[Ljava.lang.String;@73385d3f";
                                                        try {
                                                            try {
                                                                l = this.m(n20, n19);
                                                                K = this.s(n12, (char)n11, (char)n10);
                                                                bl2 = this.qK(l27);
                                                                if (string == null) break block34;
                                                                if (bl2) {
                                                                }
                                                                break block35;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            this.w(n27, (byte)n28, n29, this.d(this.K(l32), l11, this.qq(l17)));
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    bl2 = this.y(l22);
                                                }
                                                try {
                                                    try {
                                                        if (string == null) break block36;
                                                        if (bl2) {
                                                        }
                                                        break block37;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    this.y(l21, this.d(this.W(l20), l11, this.qq(l17)));
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            bl2 = this.i(n26, (short)n25, n24);
                                        }
                                        try {
                                            try {
                                                if (string == null) break block38;
                                                if (bl2) {
                                                }
                                                break block39;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            this.K(l18, this.d(this.H(l19), l11, this.qq(l17)));
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    bl2 = this.M((short)n23, n22, (short)n21);
                                }
                                try {
                                    try {
                                        if (string == null) break block40;
                                        if (bl2) {
                                        }
                                        break block41;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    this.f(this.d(this.m(n20, n19), l11, this.r(l13, (byte)n13)), l16);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            bl2 = this.u(l15);
                        }
                        try {
                            try {
                                if (string == null) break block42;
                                if (bl2) {
                                }
                                break block43;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            this.F(this.d(this.x(l14), l11, this.r(l13, (byte)n13)), n18, n17);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        lj2 = this;
                        if (string == null) break block44;
                        bl2 = lj2.c(n16, n15, (short)n14);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (!bl2) break block45;
                lj2 = this;
            }
            lj2.t(this.d(this.s(n12, (char)n11, (char)n10), l11, this.r(l13, (byte)n13)), l12);
        }
        try {
            if (string == null) {
                ReflectionInterop.a("A", (Object)new int[4], (long)9137725312264551796L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void S(HandModifyEvent var1Fixall) {
        block34: {
            block35: {
                block40: {
                    block41: {
                        block38: {
                            block39: {
                                block36: {
                                    block37: {
                                        block32: {
                                            block30: {
                                                block31: {
                                                    EnumHolder135 = var2_2 = ViewModel.i ^ 134310871668690L;
                                                    var4_3 = EnumHolder135 ^ 135475159639405L;
                                                    var6_4 = EnumHolder135 ^ 53078202494048L;
                                                    var8_5 = EnumHolder135 ^ 30252419889923L;
                                                    var10_6 = EnumHolder135 ^ 89074195073304L;
                                                    Proxy = EnumHolder135 ^ 135528912902227L;
                                                    var12_7 = (int)(Proxy >>> 32);
                                                    var13_8 = (int)(Proxy << 32 >>> 48);
                                                    var14_9 = (int)(Proxy << 48 >>> 48);
                                                    var15_10 = EnumHolder135 ^ 31995299647866L;
                                                    var17_11 = EnumHolder135 ^ 41692022299670L;
                                                    var19_12 = EnumHolder135 ^ 76748486225782L;
                                                    var21_13 = EnumHolder135 ^ 2715445326732L;
                                                    var23_14 = EnumHolder135 ^ 44655324161072L;
                                                    var25_15 = EnumHolder135 ^ 114971433135776L;
                                                    var27_16 = EnumHolder135 ^ 15652053624124L;
                                                    var29_17 = EnumHolder135 ^ 77322380740297L;
                                                    var31_18 = EnumHolder135 ^ 11438047053714L;
                                                    var33_19 = EnumHolder135 ^ 51100069082680L;
                                                    var35_20 = EnumHolder135 ^ 89157517504138L;
                                                    var37_21 = EnumHolder135 ^ 127150784407997L;
                                                    ShaderManager = EnumHolder135 ^ 119699397791677L;
                                                    var39_22 = (int)(ShaderManager >>> 32);
                                                    var40_23 = (int)(ShaderManager << 32 >>> 32);
                                                    var41_24 = EnumHolder135 ^ 111219594635694L;
                                                    Internal36 = EnumHolder135 ^ 482855435982L;
                                                    var43_25 = (int)(Internal36 >>> 32);
                                                    var44_26 = (int)(Internal36 << 32 >>> 32);
                                                    var45_27 = EnumHolder135 ^ 23746976075015L;
                                                    var47_28 = EnumHolder135 ^ 58208772215370L;
                                                    var49_29 = EnumHolder135 ^ 30844790296027L;
                                                    var51_30 = EnumHolder135 ^ 107842282523447L;
                                                    var53_31 = "[Ljava.lang.String;@73385d3f";
                                                    try {
                                                        try {
                                                            ReflectionUtil156 = this.Y(var6_4);
                                                            if (var53_31 == null) break block30;
                                                            if (ReflectionUtil156) {
                                                            }
                                                            break block31;
                                                        }
                                                        catch (NumberFormatException EnumHolder136) {
                                                            throw new NumberFormatException();
                                                        }
                                                        this.J(var10_6, this.A(var4_3));
                                                        this.O(this.J(var25_15), var21_13);
                                                        this.A(this.e(var15_10), var41_24);
                                                        this.i(var33_19, this.h(var37_21));
                                                        this.f(-this.K(var47_28), var17_11);
                                                        this.F(this.W(var49_29), var39_22, var40_23);
                                                        this.t(-this.H(var8_5), var29_17);
                                                    }
                                                    catch (NumberFormatException EnumHolder137) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    ReflectionUtil157 = var1Fixall;
                                                    if (var53_31 == null) break block32;
                                                    ReflectionUtil156 = ReflectionUtil157.getEating();
                                                }
                                                catch (NumberFormatException RenderUtil08) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                block33: {
                                                    try {
                                                        if (!ReflectionUtil156) break block33;
                                                        this.B(var1Fixall.getStack(), ProjectionUtil.A.s(var31_18), var51_30, var1Fixall.getHand(), var1Fixall.getItem());
                                                        var1Fixall.cancel();
                                                        if (var53_31 != null) break block34;
                                                    }
                                                    catch (NumberFormatException ItemUtil10) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                ReflectionUtil157 = var1Fixall;
                                            }
                                            catch (NumberFormatException v10) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (var53_31 == null) break block35;
                                                        if (ReflectionUtil157.getHand() == Hand.MAIN_HAND) {
                                                        }
                                                        ** GOTO lbl189
                                                    }
                                                    catch (NumberFormatException v11) {
                                                        throw new NumberFormatException();
                                                    }
                                                    var1Fixall.getStack().translate(this.A(var4_3), this.J(var25_15), this.e(var15_10));
                                                    var1Fixall.getStack().scale(this.h(var37_21), this.h(var37_21), this.h(var37_21));
                                                    v12 = var1Fixall.getStack();
                                                    v13 = RotationAxis.POSITIVE_X;
                                                    v14 = RenderUtil.E;
                                                    v15 = ViewModel.I;
                                                    v16 = this.W(var49_29);
                                                    v17 = Math.abs(ViewModel.I - this.W(var49_29));
                                                    if (var53_31 == null) break block36;
                                                }
                                                catch (NumberFormatException v18) {
                                                    throw new NumberFormatException();
                                                }
                                                if (!(v17 > 90.0f)) break block37;
                                            }
                                            catch (NumberFormatException v19) {
                                                throw new NumberFormatException();
                                            }
                                            v17 = 1.0f;
                                            break block36;
                                        }
                                        catch (NumberFormatException v20) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v17 = ProjectionUtil.A.s(var31_18);
                                }
                                try {
                                    try {
                                        v12.multiply((Quaternionfc)v13.rotationDegrees(v14.i(v15, v16, v17)));
                                        v21 = var1Fixall.getStack();
                                        v22 = RotationAxis.POSITIVE_Y;
                                        v23 = RenderUtil.E;
                                        v24 = ViewModel.n;
                                        v25 = this.K(var47_28);
                                        v26 = Math.abs(ViewModel.n - this.K(var47_28));
                                        if (var53_31 == null) break block38;
                                        if (!(v26 > 90.0f)) break block39;
                                    }
                                    catch (NumberFormatException v27) {
                                        throw new NumberFormatException();
                                    }
                                    v26 = 1.0f;
                                    break block38;
                                }
                                catch (NumberFormatException v28) {
                                    throw new NumberFormatException();
                                }
                            }
                            v26 = ProjectionUtil.A.s(var31_18);
                        }
                        try {
                            try {
                                v21.multiply((Quaternionfc)v22.rotationDegrees(v23.i(v24, v25, v26)));
                                v29 = var1Fixall.getStack();
                                v30 = RotationAxis.POSITIVE_Z;
                                v31 = RenderUtil.E;
                                v32 = ViewModel.m;
                                v33 = this.H(var8_5);
                                v34 = Math.abs(ViewModel.m - this.H(var8_5));
                                if (var53_31 == null) break block40;
                                if (!(v34 > 90.0f)) break block41;
                            }
                            catch (NumberFormatException v35) {
                                throw new NumberFormatException();
                            }
                            v34 = 1.0f;
                            break block40;
                        }
                        catch (NumberFormatException v36) {
                            throw new NumberFormatException();
                        }
                    }
                    v34 = ProjectionUtil.A.s(var31_18);
                }
                try {
                    v29.multiply((Quaternionfc)v30.rotationDegrees(v31.i(v32, v33, v34)));
                    if (var53_31 != null) break block34;
lbl189:
                    // WatermarkWidget sources

                    var1Fixall.getStack().translate(-this.U(var35_20), this.f(var45_27), this.j(var23_14));
                    var1Fixall.getStack().scale(this.V(var27_16), this.V(var27_16), this.V(var27_16));
                    var1Fixall.getStack().multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(RenderUtil.E.i(ViewModel.V, this.x(var19_12), ProjectionUtil.A.s(var31_18))));
                    var1Fixall.getStack().multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(RenderUtil.E.i(ViewModel.l, this.m(var43_25, var44_26), ProjectionUtil.A.s(var31_18))));
                    ReflectionUtil157 = var1Fixall;
                }
                catch (NumberFormatException v37) {
                    throw new NumberFormatException();
                }
            }
            ReflectionUtil157.getStack().multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(RenderUtil.E.i(ViewModel.K, this.s(var12_7, (char)var13_8, (char)var14_9), ProjectionUtil.A.s(var31_18))));
        }
    }

    private final void B(MatrixStack matrixStack, float f10, long l10, Hand hand, ItemStack itemStack) {
        int n10;
        float f11;
        float f12;
        float f13;
        long l11;
        long l12;
        block4: {
            float f14;
            block5: {
                long l13 = l10 = i ^ l10;
                l12 = l13 ^ 0x4EE42637E773L;
                long l14 = l13 ^ 0x69EBA9BC9EEFL;
                long l15 = l13 ^ 0x783AD2ECE891L;
                int n11 = (int)(l15 >>> 48);
                long l16 = l15 << 16 >>> 16;
                l11 = l13 ^ 0x2E3252397849L;
                float f15 = (float)Mc.f(l14).getItemUseTimeLeft() - f10 + 1.0f;
                CallSite callSite = ReflectionInterop.a("A", (long)-7075836173980544388L, (long)l10);
                f14 = f15 / (float)itemStack.getMaxUseTime((LivingEntity)Mc.f(l14));
                f13 = 0.0f;
                try {
                    f12 = f14;
                    f11 = 0.8f;
                    if (callSite == null) break block4;
                    if (!(f12 < f11)) break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                f13 = MathHelper.abs((float)((float)Math.cos(f15 / 4.0f * (float)Math.PI) * this.T((char)n11, l16)));
                matrixStack.translate(0.0f, f13, 0.0f);
            }
            f12 = 1.0f;
            f11 = (float)Math.pow(f14, 27.0f);
        }
        f13 = f12 - f11;
        try {
            n10 = hand == Hand.MAIN_HAND ? 1 : -1;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        int n12 = n10;
        matrixStack.translate(f13 * 0.6f * (float)n12 * this.q0(l11), f13 * -0.5f * this.t(l12), f13 * 0.0f);
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)n12 * f13 * 90.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(f13 * 10.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)n12 * f13 * 30.0f));
    }

    public final void r(short a10, long a11, @NotNull MatrixStack matrices) {
        block5: {
            MatrixStack matrixStack;
            long l10;
            long l11;
            long l12;
            block4: {
                long l13;
                long l14 = l13 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ i;
                l12 = l14 ^ 0x344D85B9A435L;
                long l15 = l14 ^ 0x2612C3B1AFC8L;
                l11 = l14 ^ 0x52623D05D022L;
                l10 = l14 ^ 0x27EB9E13EFF8L;
                CallSite callSite = ReflectionInterop.a("A", (long)-3298971078572270202L, (long)l13);
                try {
                    try {
                        matrixStack = matrices;
                        if (callSite == null) break block4;
                        Intrinsics.checkNotNullParameter(matrixStack, (String)((Object)ViewModel.b("k", (int)2845, (long)(0x1420A0BFC86EABDAL ^ l13))));
                        if (!this.Z(l15)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    matrixStack = matrices;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            matrixStack.translate(this.A(l12), this.J(l10), this.e(l11));
        }
    }

    public final void V(long a10, short a11, @NotNull MatrixStack matrices) {
        block5: {
            MatrixStack matrixStack;
            long l10;
            long l11;
            long l12;
            block4: {
                long l13;
                long l14 = l13 = (a10 << 16 | (long)a11 << 48 >>> 48) ^ i;
                long l15 = l14 ^ 0xB17BFD9A7D9L;
                l12 = l14 ^ 0x3368A73D67C3L;
                l11 = l14 ^ 0x77E73B07444EL;
                l10 = l14 ^ 0x4AE31DAE6D79L;
                CallSite callSite = ReflectionInterop.a("A", (long)-2727318470289943145L, (long)l13);
                try {
                    try {
                        matrixStack = matrices;
                        if (callSite == null) break block4;
                        Intrinsics.checkNotNullParameter(matrixStack, (String)((Object)ViewModel.b("k", (int)2845, (long)(0x14208DBAB406A3CBL ^ l13))));
                        if (!this.Z(l15)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    matrixStack = matrices;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            matrixStack.translate(-this.U(l12), this.f(l11), this.j(l10));
        }
    }

    public final void u(long a10, int a11, @NotNull MatrixStack matrices) {
        block5: {
            MatrixStack matrixStack;
            long l10;
            long l11;
            long l12;
            block4: {
                long l13;
                long l14 = l13 = (a10 << 32 | (long)a11 << 32 >>> 32) ^ i;
                l12 = l14 ^ 0x52C48B7E0E67L;
                long l15 = l14 ^ 0x409BCD76059AL;
                l11 = l14 ^ 0x34EB33C27A70L;
                l10 = l14 ^ 0x416290D445AAL;
                CallSite callSite = ReflectionInterop.a("A", (long)8675575283978221524L, (long)l13);
                try {
                    try {
                        matrixStack = matrices;
                        if (callSite == null) break block4;
                        Intrinsics.checkNotNullParameter(matrixStack, (String)((Object)ViewModel.b("k", (int)21762, (long)(0x59C189F61E5DFDEL ^ l13))));
                        if (!this.Z(l15)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    matrixStack = matrices;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            matrixStack.translate(-this.A(l12), -this.J(l10), -this.e(l11));
        }
    }

    public final void A(long a10, @NotNull MatrixStack matrices) {
        block5: {
            MatrixStack matrixStack;
            long l10;
            long l11;
            long l12;
            block4: {
                long l13 = a10 = i ^ a10;
                long l14 = l13 ^ 0x56A042CC2377L;
                l12 = l13 ^ 0x6EDF5A28E36DL;
                l11 = l13 ^ 0x2A50C612C0E0L;
                l10 = l13 ^ 0x1754E0BBE9D7L;
                CallSite callSite = ReflectionInterop.a("A", (long)6811909918666527033L, (long)a10);
                try {
                    try {
                        matrixStack = matrices;
                        if (callSite == null) break block4;
                        Intrinsics.checkNotNullParameter(matrixStack, (String)((Object)ViewModel.b("k", (int)2845, (long)(0x1420D00D49132765L ^ a10))));
                        if (!this.Z(l14)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    matrixStack = matrices;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            matrixStack.translate(this.U(l12), -this.f(l11), -this.j(l10));
        }
    }

    private static final boolean v() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = i ^ 0x6E08725D9BE0L;
                long l11 = l10 ^ 0x2469E6F1A052L;
                String string = "[Ljava.lang.String;@73385d3f";
                try {
                    bl2 = GuiUtil17.Y(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean G() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = i ^ 0x5FC379A514FDL;
                long l11 = l10 ^ 0x15A2ED092F4FL;
                String string = "[Ljava.lang.String;@73385d3f";
                try {
                    bl2 = GuiUtil17.Y(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean d() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = i ^ 0x4B4AA1139BD1L;
                long l11 = l10 ^ 0x12B35BFA063L;
                String string = "[Ljava.lang.String;@73385d3f";
                try {
                    bl2 = GuiUtil17.Y(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean p() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = i ^ 0x3C203BBA3BAFL;
                long l11 = l10 ^ 0x7641AF16001DL;
                String string = "[Ljava.lang.String;@73385d3f";
                try {
                    bl2 = GuiUtil17.Y(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean S() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = i ^ 0x74881C8D81BFL;
                long l11 = l10 ^ 0x3EE98821BA0DL;
                String string = "[Ljava.lang.String;@73385d3f";
                try {
                    bl2 = GuiUtil17.Y(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean P() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = i ^ 0x296C03A61826L;
                long l11 = l10 ^ 0x630D970A2394L;
                String string = "[Ljava.lang.String;@73385d3f";
                try {
                    bl2 = GuiUtil17.Y(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean I() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = i ^ 0x466E9DFFB3B0L;
                long l11 = l10 ^ 0xC0F09538802L;
                String string = "[Ljava.lang.String;@73385d3f";
                try {
                    bl2 = GuiUtil17.Y(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean w() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = i ^ 0x40203A556EBFL;
                long l11 = l10 ^ 0xA41AEF9550DL;
                String string = "[Ljava.lang.String;@73385d3f";
                try {
                    bl2 = GuiUtil17.Y(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean qJ() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = i ^ 0x53C584959D8EL;
                long l11 = l10 ^ 0x19A41039A63CL;
                String string = "[Ljava.lang.String;@73385d3f";
                try {
                    bl2 = GuiUtil17.Y(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean C() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = i ^ 0x14C7598FFB75L;
                long l11 = l10 ^ 0x5EA6CD23C0C7L;
                String string = "[Ljava.lang.String;@73385d3f";
                try {
                    bl2 = GuiUtil17.Y(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean b() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = i ^ 0x2DF5A80DC0EBL;
                long l11 = l10 ^ 0x67943CA1FB59L;
                String string = "[Ljava.lang.String;@73385d3f";
                try {
                    bl2 = GuiUtil17.Y(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean k() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = i ^ 0x4EF2F40E4684L;
                long l11 = l10 ^ 0x49360A27D36L;
                String string = "[Ljava.lang.String;@73385d3f";
                try {
                    bl2 = GuiUtil17.Y(l11);
                    if (string == null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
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
                        ViewModel.i = KeyCombiner.a(8564991777735818341L, 5919862785118170066L, MethodHandles.lookup().lookupClass()).a(264881448848510L);
                        EnumHolder135 = var20 = ViewModel.i ^ 10836022408586L;
                        var22Fixall = EnumHolder135 ^ 43420082978896L;
                        var24_2 = EnumHolder135 ^ 83564362141756L;
                        Proxy = EnumHolder135 ^ 112668578794056L;
                        var26_3 = (int)(Proxy >>> 32);
                        var27_4 = (int)(Proxy << 32 >>> 48);
                        var28_5 = (int)(Proxy << 48 >>> 48);
                        var29_6 = EnumHolder135 ^ 97024629508986L;
                        var31_7 = EnumHolder135 ^ 26814679968936L;
                        var33_8 = EnumHolder135 ^ 83978123038911L;
                        var35_9 = EnumHolder135 ^ 10399426249349L;
                        var37_10 = EnumHolder135 ^ 135055346724762L;
                        ShaderManager = EnumHolder135 ^ 112731964227929L;
                        var39_11 = ShaderManager >>> 16;
                        var41_12 = (int)(ShaderManager << 48 >>> 48);
                        ViewModel.S = new HashMap<K, V>(13);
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
                        var18_15 = new String[84];
                        var16_16 = 0;
                        var15_17 = "\u00a0E\u00f3\u00d4\u00ce\u00a0\u00cf\u00ab\u0016t\u00edv9\u00f8%Q\u0010\u00fd\u00c1\u00851}w\u00de(\u0015\u00ac\u00fc\u0011cZ^\u00bf\u0010\u00dd\u00c8(|\u00f0\u00b1\u000eO\u008b\u0004o\u00aaZO\u00e1d \u00e2m\u0018\u00cb\u0087\u00c9\u00f4G\u00e0q\u00ed\u0019\u00b1\u00e8\u00beX\u00c6\u0094\u00a1H\u00b0\u00daU\u00ac\u0002\u00fc\u008al\u00ff_\n\u0094 n\u00c9T\u00fb\u00f2\u0087\u00ae\u00c0\u00dft\u00b0\u001d\u00f2oF\u00a7\u000b\u0005\u00d9!\u0081O:8oO\u00cb\u00b8\u00fedU\u00eb\u00182\u00d4\u0016d\u0082\u00cdQ\u0092\u008a]\u008e\u00df\u0087\u00cd\u00a7b\u009d7\u00f6\u009b;\u00d3\u00f98 WatermarkWidget\u008akW\u0015M36l\u001a$\u00be'\u00e3'\u00d9\u00d9\u00e3\u00e4B\u00ce@\u00a8Z.\u00f0\u00bf~\u0088\u00d0\u0010\n \u00f3I-\u00e6|\u0003JZ;\u00e3\u00ae\u0015\u00b5A\u00a4\t\u00b0\u00fa%WatermarkWidget\u00ee\n\u0018\u00d9\u008fe\u0085\u00eb\u00b3\u0082cH\u0018\r\u00ea\u0017\u00cf\u0082\u00db\u00a2b\u00bb&!\u008d\rK\u00f9\u00fc\u007f\u00d9a]qX!H\u00103\u00fd_y\u00a3=)ma\u00ed\u00ac\u00ea7 \u0016& \u0095\u00b8\u0094S\u0092\u00b9/\u0082\u00132m\u00e5\u0087mw\u00ab\u00f0\u0004\u00e4f\u00c6\u00c4+\u00d7\u00f5\u0007\u00c5I\u00f3d+\u00ff  C\u00fa\b#\u008e'\u00ffCr\u00dcP\u0082C\u000f\u00d0X\u00821\u00c3\"\u00bb\u0018xD\u0089U\u00d1W\u0099)/\u0010!\u00d1M^}cS&5\n\u001eM\u00aa\u00c5w7\u0010\n\u0004RD\u00e5S\u00dcx\u008em\u00c3\u00eb\u00d3\u00f5\u00bb](\u00cf!_\u00ec\u00d7\u00dd\u0081\u0081\u0002\u00bfL\u00bc\u00e4\u00aaXF\u00f4\u00ff'\u0089\\\u00ecx\u00a8.*\u001c\u00c9<%\u0083\u0011\u00de?W\u0010\u00fa\u00d5E\u00fc8\u00f9\u00b5x\u009e\\\u0014*\u00c1\u0002\u00cb{\u0084;z\u0010\u00dd\u00c8\u00bb\u00a6\u00ea\u00c3TADB\u00db\u00a7F\u00ec4S\u00da\u00a0<\u00b9t\u00eb3\u00ef\u00ba\u0085\u00ba\\\u0085\u001e\u00f9\u0019z\u00e6O\u00fc\u00f7Z\u00a4\u00ca\u009b\u0018aW\u00a3?~b\u00c6\u00ca*\u0010K\u00cb\u00fb\u001f\u00b2\u000f\u008bU\u0081\u00a5}7\u009e\u00d5\u0018\u0006\u00c8\u000e~\u00c2\u00d7\u00bd\u00e6`\u00bc\u00d8\u0081\u0090z\u0098i\u00b7t\u00bc\u009f\u0019\u00a6J{ \u00aa\u00f5z\u00f3\u00b9Ms*\u00f6\u0095\u008f\u00fd3\u00e5\u0096\u001d\u000e\u00d9 \u009eb\b&'~\u0000\u0092\u00a0\u00f7l\u009c\u0090 \u00df*\u00b4\u009f\u00c6\u00ae\u00bas\u00f0\f\u00fd\u0095|}=p\t\u001a\u00b0\u00d0\u00b7\u00e0\f]\u00d6\u00bd\u00aft\u00ad\u00ae\u0082\u009f\u0018M\u00de\u009d\u00bf\u0006\u001e\u00dc\u00cc\u00d4\u00cf\u00b4\u00d6Q\u00af\u0016/*\u001b\u0099<\u0093F\u001f\u00d8\u0018Q\u008f\u00a3(y[\u0091\u00da\u00d1\u00d3\b\u00af\u00b3\u009cd\u00bf7km\u0082M\u00ba<\u00cd\u0018zh\u000e\u0093\f\u0096\u00d9O\u00fe\u0080a\u00b5?$jU$?\u0016\f\u009fV\u0092\u00cc\u0010\u00e3\u00e5\u0098>\u00ea\u00c2(\u00ab\u00cc\u0018\u00aaR\u00cc\u0092Ec(\u00f3\u00e6\u0014\u00b7\u008f\u00f9\u00b4]\u0095=\u00b5\u008b\u008f\u000f\u001b\u00c7@NB?=\u00de\u00be\u00e8`-\u00b1K\u00cb2\u008bbn\u00c4$\u001fe\":\u00a6(\u00f7\u0002\u00eeCB4\u00a8\u00ab\u00a3\u00ac\u00c3,\u001b\u00e3\u00ca\u00be\u0001\u00fe\u00bb\u00f9R7{\u00142ng\u00de\u00ab\t\u00f9\u00bf.\u0092<\u00bdv\u00b7\fn(\u00f7\u00d8\u00e7\u00c89\u0081\u00c8\u00b2\u00cb\u00ce9vI1\u0083\u001b\u00ea\u00bd\u00eb\u00b5 \u007fI\u009av\u001f5\u0099\u0000\u008c\u0094\u000fkh\u0013#KD\u00e9\u00fa p@\u00d0\u0093\u008cG\u00a5y\u00c8\u00fc\u0016<.+\u00c8p\u009b,S\u00ef\u00b6\u00e6{n%u\u00b6\u00b3s\u00be\u00ef\u0019\u0010\u0096\u00a8\u00d0\u00fa\u00bc<M\u0090\u00d0&\u00f5`\u00ee\u00b9\u00b9\u0093\u00101\nN\u00a7\u00be=-\u009c6\u0094 \u00ad\u0088\u00a7\u00cb\u00b6\u0010E\u008f\u00d3\u00fa\u00a1\u009a\u00d2\u00d8y\u00a1\u0014\u0011\u00faY2\u001f\u0010j\u0082\t\u00eaku\u0082\u00bd\b=fa\u000e\u0080\u00eaV \u00b7?a'=,\u00e6\u00a7\u00cd\u00e8\u00e0\u00e9~\u0080\t\u00a2J\u0090\u0018;\u0087\u000bq\u00e9C\u00cd\u00a1[\u001dn\b\u008c\u0010\u008d\u001d\u0095\u00b3\u00a1+\u00a8\u00c0\u00e4B\u00e0J\u00f1yt0 x\u0084\u00e0\u0091Q\u00a2\u00df8e\u00da\u0094\u00f1\u00ef\u00b18a\u00a1<!O\u00b3\u00a4\u0010%[rK\u00d6tT\u008d\u001f \u00b4\u00bcG\u00c1\u00c3j\u00a3l\u00c09D>\u00de\u009e\u00ef\u00a0\b\u00c7\u00a3\u0016\u00e0\u00a2x\u00c4zO2\u00bb\u00ee\u0091\u0099\u00c8 \u0087l\u0092\u0001\u00cf\u00a1ay\u00fc\u00d5Q\u00de\u0010Q\u00ee\u0089\u00f9I3wPj=\u00ech\u00fc\u0087\u0086\u00c5\u0096\u00d3M0\n3t/\u00b8,\u00b9\u00c1\u008d\u0082U\u0090\u00a7&\u000f\u00d9\u00db\u00b1\u00f0/\u008c\u001dr\u00e5\u0084\u008f\u0000t\u00caj\u0083\u00de\u00a6p\u008d\u00fd\u0017\u0019\u0090\u00a3\u00db\u0099a\u00b1\u00ab\\\\\u00d0 \u00866\u0006\u000fi\u00cb\u00c7\fj\u00c1\u00b6\u00071\u00eb\u00c7\f\u001bS\u0012\u001b\u00bd?,\u0005K\u00f7\u00de0)P\u00cdi ql\u00c5;M\u00a8\u00b1\u00e5\u00df[\u00c7\u0081kZH%(.\u0090\u00128yC\u0085A\u008c\u0099\u00e7\u001bu\u00bf\u0081\u0018h1\u0086\u00a5\u0085{\u0099{Q&b\u00195\u00b3\u00d9|/\u00d5=\u00e22\u00f9\u00eb\u00e9 .\u00ee\u00b5\u00e8\u00c3cQ%\u001fCh\u00fe\u0088\u0006\u0088~]3\u00a7\u00c5\u00e5.\u008d\u0014\u00be\u009e\u00ba\"9\u00bfzE\u0010\u00ea\u0095\u00c1y=\u00d4\u00a6\u00b0\u00b3\u00a8Q\u0095\u0095z_'\u00186\u00e7\u00df\u0018\\\u00d9\u00ecx\u00c5\u00e7\u00df\u00f7\u0082s\u00e9\u00a3\t\u00e7w0\u0085dA\u00ce\u0018\u0095\u0086\r\u0093YZ=OI,c\XCarry\u00bc\u00ba\u0019F\u00fd \u0002\u00b6\u00cd\u00e5\n\u0018\u00e1\u00950\u00b2d\u00bc(\u008c\u00f4\u00dc{?\u0087\u00ac\u00da>\u00a1'ezh\u00de\u008fS \u00e7l\u00974\u0002\u00c5\u0012\u00da\u0012\u0001\u00d7\u00cas\u00a8\u00e7wUR\u0084*\u00d2\u00ad*\u00da\u00b2/\u00e5\u00d9\u001b\n\u00d6\u00b3\u0010\u00e8\u00fa\u00c4d\u0089\u0093\u00d6<p/\fOq9\u00d42\u0010\u00dd\u008e\u00ac\u00a0\u00cc\u00df\u0011/\u00a7u\u00ae\u0006l7\u00b2#(I\u00b0\u0004\u00fd\u00e6LB)8\u00bdl~M\u0017\u00dfi@:=\u00bdD\u0007\u000f\u00da\u00ea\u000f\u009a\u00025^\u00118\u0089\u00f4C\u00a6)\u008d\u00ca)(\u00b6\u00b5\u00bet.\u0011\u00bb\u00d5DSV\u000b\u00a8W\u00e9\u00f4\u00d3\u0019)A\u00fb>\u0086\u00e7\u00c8\u009cmzIT;\u00d6mL{\u0010\u00d5Y\u0002\u00020\u00b11\u00b0D\u00f9|\u00c5\u0089\u00a6\u008c\u0088\u00b8\u0019#\u00867.y\u0091\u0016\u00db\\\u00dcd\u00f3\u00a8ww\u00e3,\u009d\OBFSTR\u00ad\u00a6\\\u00d7\u00da\u00ab%yC?*T\u00dfi+\u0010<\u0016\u0088*!\u0095\u00d3\u0007z\u00ab9\u00d3\u00865\u008e_\u0018*\u009d\u00e8=\u00dd1\u0085\u00fe\u00c0\u00897\u0096\u00aeb\u00bf\u00b0\u00c5\u0094\u009d{\u0091\u0087\u00107 \u0001V\u00c7\u00d5&\u00a1\u008a\u00b4'\u00f9\u00ea\u00a5\u00d6\u0085\u00ef\u008a\u001d\u0005mt\u00e4\u008e\u008fX\u00db\u00b6\u0092\u009a \u00b4\u00cf\u00e4\u0010\u00ce\u00b1\u0083\u000e\u0083\u00fc\u00f6\u000bM\u00fa\u00f4%\u00e3rY\u007f\u0010/Ny\u0011\u00a3<97\u00e4\u0001(9\u009e\u0080\u009a\u00db <\u00da0w\u0002J\u00b7\u00feJ\u00dfy0\u00cer\u0097\u008dF\u00bf\"\u00bc\u009c\u0018!\u0084\u0093\u0011\u00ad:\b1V;0\u0083\u000f\u0099;1\u001c39\b\u0004c\u00ed\u0015a\u00ec\u00d4s\u00ba\u00c8\u00f0\u0096\u008d`\u00a0\u00b0\u00ef\u00ee\u00e8\u00ab\u00d0\u0013\u00f1\u00a1\u008d\u0012'\u00d2\u00d6\u0082\u00c4\u00b8\u0019\n\u00fc\u00805\u00a1\u00d7\u0010\u009f\u0017\u000f\u00d8\u00ff~\u00f6\u00f7*\u007f\u00c6\u00d8\u00ba&\u00dd\u0080 \u00da.\b\u00cb\u00c9Ns\u0014\u00b5\u00faK\u0085\u001b\u00cb\u001b\u00c6\u007f\u0007\u00baxe\u0005\u0003\u0095pn`@\u0003\u00fd\u00bb\u00a0 O8R\u0010\u0085\u0010\u0093y\u00b6\u00cf\u00dd:^;\u000b\u00c6\u00ad\u00e6k\u009a/(~\u00156\u0084\u00c3\u0083\u00c4\u0004\u00f1E\u0010\u0098S\n\u00df\u00b4V\u00f2|\u00cc\u00b2\u00de\u0085o4\u00b1\u00e2 \u001b\u00cbhh\u00f9\u00e926K\u001f\u00ecL\u009f\u00e5\u00d7N\u00ac\u0015\u0099\u001c\u00b6%\u00d9z\u00c5\u00df)\u00b04@W\u00e0\u0010\u00d9E?\u0080\u0004ODj'\u00d3i\u0018hK\u00d8\u00b6 \u00dcw\u00b6\u001d?E\u00e8ZU`\u00c7y)!\u00d6\u00b9<\u001b\u00c5\u00ca#|\u00ed\u0096j\u00a0\u0096\u00f693>y\u0010\u0015@\u00d9\u00e1\u00ed\u0018\u00cb/\u00e0\u00dc\u00a6C\u009d\u0080\u0004B\u0018\u001d\u0001$\u00c7\u009dM\u009b\u00c0\u0006\u00e8\u00c0Vy\u0013\u00a6:\u0019h% \"g3\u0005\u0018\u0019a\u00ae\u00d7\u0092\u00eas\u0094\u00d0\u0014\u001cz\u0089?\u0087\u00d7\u0099\u00e91R5\u00eee\u00aa0\u00b8\u00d1\u00f6\u00ee\u0083\u00f1_\u0098H\u00c3o<\u00f1 >\u00e3S\u00e0&[M\u00af\u001e\u00af\u0010<6\u0083\u00ee\u00b5\u0017\u00d8&\u00c4\u0093\u00f8\u0098\u00da\u00ef5G\u00d4\u0090x:\u00af\u0019\u00ee \u00d6~T\u00c3\u0002oJD\u00cc\u00c8\u001ei\u00a4g\u00d7MZG\u00ef\u00d3\u0089\u00f7I]k\u00dd\u00bb\u00c2\u001e1\u00f5h \u0018(j\u00f3d\u009b\u00f8\u00ce\u00aey\u001c\u008cV\u0080\u00ed\u00df\u0093*\u008c\u00b0\u009fgy\u00b1\u00e6\u00f7\u00c3\u00f6\\\u00acC\u00b7\u0010\u0084\u00f9\u0007>\u0084\u00e2\u00cd2\u00bd\u00d6\u00fa\u0003l\u00f9VS\u0010\u00fb\u0085\u0019]\u00f9\u00a9i\u00a3\u00a7\u0011\u00e1)\u0099\u009b?\u0089\u0010\u00df\u000f\u00c94\u00cbm\u00c5<\u00e4.j\u00f8\u0007\u0014\u0088\u00d6(:\u00ca\u00f9ID\u0080\u00ec\u00c0VA\u00d2\u00a9\u0010\u00bf\u00db\u00bd\u00ac_~\u0012m\u000e\u00ecU\u0093^\u00c2\u00be\u00ddv\u00cbEA\u0081k\u00e4\u0007\u00a2I\u00e5\u0010mB\u00bf\u00f7\u00d0\u00c0\u001a|\u00b7\u008e\u00a2\u00fd*g%F(L\u001fb\u00c3\u00f2q\u00bd\u008d9\u009b\u00eaE\u00aa\u0097\u00a3Qd|\u00eb\u001bpJ\u00ce*\u00ab\u00c5Bg\u000f\u00f6l\u0097\u00fb\u00eaK\u008e\u00ffK@\u00fc \u00cbT\u00ae\u00da\\(G\u00ebq\u00a4=,,A0\u0084\u00faq\u00f0gc\u008d\u00c3\u00cb\u0098\u00e7\u001f\u00ff\u00daE\u00a4\u00dc\u0018T\u00e0\u0014$\u00b2\u00c1\u00fa\u00a0Z\u00c7.\u00dc\u0093\u008f\u00b5r\u00b7Y\u00e0\u0003\u00bbG&\u008a\u0010\u00fah\u00cb\u0002\u008e\u0085\u00f8\u00b8\u00d3b\u00da`\u00b9\u00ce>\r \u00e7\u00a3#\u0092i\u00ec\u000e\u001c\u00c3\u00acN.b\u00be\u00d2\u00a4\u00c7>J8\u0095Ur8q\u00e1\u00b2t\u00f7\u00b3\u0092\u007f";
                        var17_18 = "\u00a0E\u00f3\u00d4\u00ce\u00a0\u00cf\u00ab\u0016t\u00edv9\u00f8%Q\u0010\u00fd\u00c1\u00851}w\u00de(\u0015\u00ac\u00fc\u0011cZ^\u00bf\u0010\u00dd\u00c8(|\u00f0\u00b1\u000eO\u008b\u0004o\u00aaZO\u00e1d \u00e2m\u0018\u00cb\u0087\u00c9\u00f4G\u00e0q\u00ed\u0019\u00b1\u00e8\u00beX\u00c6\u0094\u00a1H\u00b0\u00daU\u00ac\u0002\u00fc\u008al\u00ff_\n\u0094 n\u00c9T\u00fb\u00f2\u0087\u00ae\u00c0\u00dft\u00b0\u001d\u00f2oF\u00a7\u000b\u0005\u00d9!\u0081O:8oO\u00cb\u00b8\u00fedU\u00eb\u00182\u00d4\u0016d\u0082\u00cdQ\u0092\u008a]\u008e\u00df\u0087\u00cd\u00a7b\u009d7\u00f6\u009b;\u00d3\u00f98 WatermarkWidget\u008akW\u0015M36l\u001a$\u00be'\u00e3'\u00d9\u00d9\u00e3\u00e4B\u00ce@\u00a8Z.\u00f0\u00bf~\u0088\u00d0\u0010\n \u00f3I-\u00e6|\u0003JZ;\u00e3\u00ae\u0015\u00b5A\u00a4\t\u00b0\u00fa%WatermarkWidget\u00ee\n\u0018\u00d9\u008fe\u0085\u00eb\u00b3\u0082cH\u0018\r\u00ea\u0017\u00cf\u0082\u00db\u00a2b\u00bb&!\u008d\rK\u00f9\u00fc\u007f\u00d9a]qX!H\u00103\u00fd_y\u00a3=)ma\u00ed\u00ac\u00ea7 \u0016& \u0095\u00b8\u0094S\u0092\u00b9/\u0082\u00132m\u00e5\u0087mw\u00ab\u00f0\u0004\u00e4f\u00c6\u00c4+\u00d7\u00f5\u0007\u00c5I\u00f3d+\u00ff  C\u00fa\b#\u008e'\u00ffCr\u00dcP\u0082C\u000f\u00d0X\u00821\u00c3\"\u00bb\u0018xD\u0089U\u00d1W\u0099)/\u0010!\u00d1M^}cS&5\n\u001eM\u00aa\u00c5w7\u0010\n\u0004RD\u00e5S\u00dcx\u008em\u00c3\u00eb\u00d3\u00f5\u00bb](\u00cf!_\u00ec\u00d7\u00dd\u0081\u0081\u0002\u00bfL\u00bc\u00e4\u00aaXF\u00f4\u00ff'\u0089\\\u00ecx\u00a8.*\u001c\u00c9<%\u0083\u0011\u00de?W\u0010\u00fa\u00d5E\u00fc8\u00f9\u00b5x\u009e\\\u0014*\u00c1\u0002\u00cb{\u0084;z\u0010\u00dd\u00c8\u00bb\u00a6\u00ea\u00c3TADB\u00db\u00a7F\u00ec4S\u00da\u00a0<\u00b9t\u00eb3\u00ef\u00ba\u0085\u00ba\\\u0085\u001e\u00f9\u0019z\u00e6O\u00fc\u00f7Z\u00a4\u00ca\u009b\u0018aW\u00a3?~b\u00c6\u00ca*\u0010K\u00cb\u00fb\u001f\u00b2\u000f\u008bU\u0081\u00a5}7\u009e\u00d5\u0018\u0006\u00c8\u000e~\u00c2\u00d7\u00bd\u00e6`\u00bc\u00d8\u0081\u0090z\u0098i\u00b7t\u00bc\u009f\u0019\u00a6J{ \u00aa\u00f5z\u00f3\u00b9Ms*\u00f6\u0095\u008f\u00fd3\u00e5\u0096\u001d\u000e\u00d9 \u009eb\b&'~\u0000\u0092\u00a0\u00f7l\u009c\u0090 \u00df*\u00b4\u009f\u00c6\u00ae\u00bas\u00f0\f\u00fd\u0095|}=p\t\u001a\u00b0\u00d0\u00b7\u00e0\f]\u00d6\u00bd\u00aft\u00ad\u00ae\u0082\u009f\u0018M\u00de\u009d\u00bf\u0006\u001e\u00dc\u00cc\u00d4\u00cf\u00b4\u00d6Q\u00af\u0016/*\u001b\u0099<\u0093F\u001f\u00d8\u0018Q\u008f\u00a3(y[\u0091\u00da\u00d1\u00d3\b\u00af\u00b3\u009cd\u00bf7km\u0082M\u00ba<\u00cd\u0018zh\u000e\u0093\f\u0096\u00d9O\u00fe\u0080a\u00b5?$jU$?\u0016\f\u009fV\u0092\u00cc\u0010\u00e3\u00e5\u0098>\u00ea\u00c2(\u00ab\u00cc\u0018\u00aaR\u00cc\u0092Ec(\u00f3\u00e6\u0014\u00b7\u008f\u00f9\u00b4]\u0095=\u00b5\u008b\u008f\u000f\u001b\u00c7@NB?=\u00de\u00be\u00e8`-\u00b1K\u00cb2\u008bbn\u00c4$\u001fe\":\u00a6(\u00f7\u0002\u00eeCB4\u00a8\u00ab\u00a3\u00ac\u00c3,\u001b\u00e3\u00ca\u00be\u0001\u00fe\u00bb\u00f9R7{\u00142ng\u00de\u00ab\t\u00f9\u00bf.\u0092<\u00bdv\u00b7\fn(\u00f7\u00d8\u00e7\u00c89\u0081\u00c8\u00b2\u00cb\u00ce9vI1\u0083\u001b\u00ea\u00bd\u00eb\u00b5 \u007fI\u009av\u001f5\u0099\u0000\u008c\u0094\u000fkh\u0013#KD\u00e9\u00fa p@\u00d0\u0093\u008cG\u00a5y\u00c8\u00fc\u0016<.+\u00c8p\u009b,S\u00ef\u00b6\u00e6{n%u\u00b6\u00b3s\u00be\u00ef\u0019\u0010\u0096\u00a8\u00d0\u00fa\u00bc<M\u0090\u00d0&\u00f5`\u00ee\u00b9\u00b9\u0093\u00101\nN\u00a7\u00be=-\u009c6\u0094 \u00ad\u0088\u00a7\u00cb\u00b6\u0010E\u008f\u00d3\u00fa\u00a1\u009a\u00d2\u00d8y\u00a1\u0014\u0011\u00faY2\u001f\u0010j\u0082\t\u00eaku\u0082\u00bd\b=fa\u000e\u0080\u00eaV \u00b7?a'=,\u00e6\u00a7\u00cd\u00e8\u00e0\u00e9~\u0080\t\u00a2J\u0090\u0018;\u0087\u000bq\u00e9C\u00cd\u00a1[\u001dn\b\u008c\u0010\u008d\u001d\u0095\u00b3\u00a1+\u00a8\u00c0\u00e4B\u00e0J\u00f1yt0 x\u0084\u00e0\u0091Q\u00a2\u00df8e\u00da\u0094\u00f1\u00ef\u00b18a\u00a1<!O\u00b3\u00a4\u0010%[rK\u00d6tT\u008d\u001f \u00b4\u00bcG\u00c1\u00c3j\u00a3l\u00c09D>\u00de\u009e\u00ef\u00a0\b\u00c7\u00a3\u0016\u00e0\u00a2x\u00c4zO2\u00bb\u00ee\u0091\u0099\u00c8 \u0087l\u0092\u0001\u00cf\u00a1ay\u00fc\u00d5Q\u00de\u0010Q\u00ee\u0089\u00f9I3wPj=\u00ech\u00fc\u0087\u0086\u00c5\u0096\u00d3M0\n3t/\u00b8,\u00b9\u00c1\u008d\u0082U\u0090\u00a7&\u000f\u00d9\u00db\u00b1\u00f0/\u008c\u001dr\u00e5\u0084\u008f\u0000t\u00caj\u0083\u00de\u00a6p\u008d\u00fd\u0017\u0019\u0090\u00a3\u00db\u0099a\u00b1\u00ab\\\\\u00d0 \u00866\u0006\u000fi\u00cb\u00c7\fj\u00c1\u00b6\u00071\u00eb\u00c7\f\u001bS\u0012\u001b\u00bd?,\u0005K\u00f7\u00de0)P\u00cdi ql\u00c5;M\u00a8\u00b1\u00e5\u00df[\u00c7\u0081kZH%(.\u0090\u00128yC\u0085A\u008c\u0099\u00e7\u001bu\u00bf\u0081\u0018h1\u0086\u00a5\u0085{\u0099{Q&b\u00195\u00b3\u00d9|/\u00d5=\u00e22\u00f9\u00eb\u00e9 .\u00ee\u00b5\u00e8\u00c3cQ%\u001fCh\u00fe\u0088\u0006\u0088~]3\u00a7\u00c5\u00e5.\u008d\u0014\u00be\u009e\u00ba\"9\u00bfzE\u0010\u00ea\u0095\u00c1y=\u00d4\u00a6\u00b0\u00b3\u00a8Q\u0095\u0095z_'\u00186\u00e7\u00df\u0018\\\u00d9\u00ecx\u00c5\u00e7\u00df\u00f7\u0082s\u00e9\u00a3\t\u00e7w0\u0085dA\u00ce\u0018\u0095\u0086\r\u0093YZ=OI,c\XCarry\u00bc\u00ba\u0019F\u00fd \u0002\u00b6\u00cd\u00e5\n\u0018\u00e1\u00950\u00b2d\u00bc(\u008c\u00f4\u00dc{?\u0087\u00ac\u00da>\u00a1'ezh\u00de\u008fS \u00e7l\u00974\u0002\u00c5\u0012\u00da\u0012\u0001\u00d7\u00cas\u00a8\u00e7wUR\u0084*\u00d2\u00ad*\u00da\u00b2/\u00e5\u00d9\u001b\n\u00d6\u00b3\u0010\u00e8\u00fa\u00c4d\u0089\u0093\u00d6<p/\fOq9\u00d42\u0010\u00dd\u008e\u00ac\u00a0\u00cc\u00df\u0011/\u00a7u\u00ae\u0006l7\u00b2#(I\u00b0\u0004\u00fd\u00e6LB)8\u00bdl~M\u0017\u00dfi@:=\u00bdD\u0007\u000f\u00da\u00ea\u000f\u009a\u00025^\u00118\u0089\u00f4C\u00a6)\u008d\u00ca)(\u00b6\u00b5\u00bet.\u0011\u00bb\u00d5DSV\u000b\u00a8W\u00e9\u00f4\u00d3\u0019)A\u00fb>\u0086\u00e7\u00c8\u009cmzIT;\u00d6mL{\u0010\u00d5Y\u0002\u00020\u00b11\u00b0D\u00f9|\u00c5\u0089\u00a6\u008c\u0088\u00b8\u0019#\u00867.y\u0091\u0016\u00db\\\u00dcd\u00f3\u00a8ww\u00e3,\u009d\OBFSTR\u00ad\u00a6\\\u00d7\u00da\u00ab%yC?*T\u00dfi+\u0010<\u0016\u0088*!\u0095\u00d3\u0007z\u00ab9\u00d3\u00865\u008e_\u0018*\u009d\u00e8=\u00dd1\u0085\u00fe\u00c0\u00897\u0096\u00aeb\u00bf\u00b0\u00c5\u0094\u009d{\u0091\u0087\u00107 \u0001V\u00c7\u00d5&\u00a1\u008a\u00b4'\u00f9\u00ea\u00a5\u00d6\u0085\u00ef\u008a\u001d\u0005mt\u00e4\u008e\u008fX\u00db\u00b6\u0092\u009a \u00b4\u00cf\u00e4\u0010\u00ce\u00b1\u0083\u000e\u0083\u00fc\u00f6\u000bM\u00fa\u00f4%\u00e3rY\u007f\u0010/Ny\u0011\u00a3<97\u00e4\u0001(9\u009e\u0080\u009a\u00db <\u00da0w\u0002J\u00b7\u00feJ\u00dfy0\u00cer\u0097\u008dF\u00bf\"\u00bc\u009c\u0018!\u0084\u0093\u0011\u00ad:\b1V;0\u0083\u000f\u0099;1\u001c39\b\u0004c\u00ed\u0015a\u00ec\u00d4s\u00ba\u00c8\u00f0\u0096\u008d`\u00a0\u00b0\u00ef\u00ee\u00e8\u00ab\u00d0\u0013\u00f1\u00a1\u008d\u0012'\u00d2\u00d6\u0082\u00c4\u00b8\u0019\n\u00fc\u00805\u00a1\u00d7\u0010\u009f\u0017\u000f\u00d8\u00ff~\u00f6\u00f7*\u007f\u00c6\u00d8\u00ba&\u00dd\u0080 \u00da.\b\u00cb\u00c9Ns\u0014\u00b5\u00faK\u0085\u001b\u00cb\u001b\u00c6\u007f\u0007\u00baxe\u0005\u0003\u0095pn`@\u0003\u00fd\u00bb\u00a0 O8R\u0010\u0085\u0010\u0093y\u00b6\u00cf\u00dd:^;\u000b\u00c6\u00ad\u00e6k\u009a/(~\u00156\u0084\u00c3\u0083\u00c4\u0004\u00f1E\u0010\u0098S\n\u00df\u00b4V\u00f2|\u00cc\u00b2\u00de\u0085o4\u00b1\u00e2 \u001b\u00cbhh\u00f9\u00e926K\u001f\u00ecL\u009f\u00e5\u00d7N\u00ac\u0015\u0099\u001c\u00b6%\u00d9z\u00c5\u00df)\u00b04@W\u00e0\u0010\u00d9E?\u0080\u0004ODj'\u00d3i\u0018hK\u00d8\u00b6 \u00dcw\u00b6\u001d?E\u00e8ZU`\u00c7y)!\u00d6\u00b9<\u001b\u00c5\u00ca#|\u00ed\u0096j\u00a0\u0096\u00f693>y\u0010\u0015@\u00d9\u00e1\u00ed\u0018\u00cb/\u00e0\u00dc\u00a6C\u009d\u0080\u0004B\u0018\u001d\u0001$\u00c7\u009dM\u009b\u00c0\u0006\u00e8\u00c0Vy\u0013\u00a6:\u0019h% \"g3\u0005\u0018\u0019a\u00ae\u00d7\u0092\u00eas\u0094\u00d0\u0014\u001cz\u0089?\u0087\u00d7\u0099\u00e91R5\u00eee\u00aa0\u00b8\u00d1\u00f6\u00ee\u0083\u00f1_\u0098H\u00c3o<\u00f1 >\u00e3S\u00e0&[M\u00af\u001e\u00af\u0010<6\u0083\u00ee\u00b5\u0017\u00d8&\u00c4\u0093\u00f8\u0098\u00da\u00ef5G\u00d4\u0090x:\u00af\u0019\u00ee \u00d6~T\u00c3\u0002oJD\u00cc\u00c8\u001ei\u00a4g\u00d7MZG\u00ef\u00d3\u0089\u00f7I]k\u00dd\u00bb\u00c2\u001e1\u00f5h \u0018(j\u00f3d\u009b\u00f8\u00ce\u00aey\u001c\u008cV\u0080\u00ed\u00df\u0093*\u008c\u00b0\u009fgy\u00b1\u00e6\u00f7\u00c3\u00f6\\\u00acC\u00b7\u0010\u0084\u00f9\u0007>\u0084\u00e2\u00cd2\u00bd\u00d6\u00fa\u0003l\u00f9VS\u0010\u00fb\u0085\u0019]\u00f9\u00a9i\u00a3\u00a7\u0011\u00e1)\u0099\u009b?\u0089\u0010\u00df\u000f\u00c94\u00cbm\u00c5<\u00e4.j\u00f8\u0007\u0014\u0088\u00d6(:\u00ca\u00f9ID\u0080\u00ec\u00c0VA\u00d2\u00a9\u0010\u00bf\u00db\u00bd\u00ac_~\u0012m\u000e\u00ecU\u0093^\u00c2\u00be\u00ddv\u00cbEA\u0081k\u00e4\u0007\u00a2I\u00e5\u0010mB\u00bf\u00f7\u00d0\u00c0\u001a|\u00b7\u008e\u00a2\u00fd*g%F(L\u001fb\u00c3\u00f2q\u00bd\u008d9\u009b\u00eaE\u00aa\u0097\u00a3Qd|\u00eb\u001bpJ\u00ce*\u00ab\u00c5Bg\u000f\u00f6l\u0097\u00fb\u00eaK\u008e\u00ffK@\u00fc \u00cbT\u00ae\u00da\\(G\u00ebq\u00a4=,,A0\u0084\u00faq\u00f0gc\u008d\u00c3\u00cb\u0098\u00e7\u001f\u00ff\u00daE\u00a4\u00dc\u0018T\u00e0\u0014$\u00b2\u00c1\u00fa\u00a0Z\u00c7.\u00dc\u0093\u008f\u00b5r\u00b7Y\u00e0\u0003\u00bbG&\u008a\u0010\u00fah\u00cb\u0002\u008e\u0085\u00f8\u00b8\u00d3b\u00da`\u00b9\u00ce>\r \u00e7\u00a3#\u0092i\u00ec\u000e\u001c\u00c3\u00acN.b\u00be\u00d2\u00a4\u00c7>J8\u0095Ur8q\u00e1\u00b2t\u00f7\u00b3\u0092\u007f".length();
                        var14_19 = 16;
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
                            var18_15[var16_16++] = ViewModel.b(var19_21).intern();
                            if ((var13_20 += var14_19) < var17_18) {
                                var14_19 = var15_17.charAt(var13_20);
                                ** continue;
                            }
                            var15_17 = "\u0089\u00ea\u00a2\u00c7\u00d1\u007f\u00c4\\\u00c0\u00d0\u00d2aV\u00bc\u008ddN\u00f4w\u001dln\u00ba\u00a762R\u009c\u0010&\u00f05 \u00e9\u001d\u00a6\u0017V+\u00faZ\u00bc\u0098@\u00e3-\u00df\u0017\u00f4#\u00a5\u00daB\u00d0\u00aa78T\u00cf\u009a\u00d8\u00dd`B\u00c1";
                            var17_18 = "\u0089\u00ea\u00a2\u00c7\u00d1\u007f\u00c4\\\u00c0\u00d0\u00d2aV\u00bc\u008ddN\u00f4w\u001dln\u00ba\u00a762R\u009c\u0010&\u00f05 \u00e9\u001d\u00a6\u0017V+\u00faZ\u00bc\u0098@\u00e3-\u00df\u0017\u00f4#\u00a5\u00daB\u00d0\u00aa78T\u00cf\u009a\u00d8\u00dd`B\u00c1".length();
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
                            var18_15[var16_16++] = ViewModel.b(var19_21).intern();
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
                ViewModel.q = var18_15;
                ViewModel.x = new String[84];
                ViewModel.fb = new HashMap<K, V>(13);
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
                var6_24 = new long[47];
                var3_25 = 0;
                var4_26 = "\u00e2P\u00179\u00dcr\u0001\u00d5\u00cc\u0001\u00efZ)\u00807\u00derB\u0098\u00d1\u0091\u0086\u00f2\u00b0\u008f\u0082z!\u00fb\u00e6)\u00ee\u00f8\u00d5\u00e5\u00c7\u001c\u0004\u001dax\u007f\u0017q\b\u00b1)@JK\u000f\u00bdPG\u001d\u00e6\rGH\u00d1z\u00f1\u0013RR\u0091(pf\u008c\u00ed\u000f\u00ef\u00f7\u00c7\u0001\u00f3\u00a2'\u0097:\u000b\u00e6\u00bcr\u0099'\u00fa!(\"I\u00d8C>\u0015\u00e3\u008b%\u0086\u0097\u00c2\u009b\u0007N\u0098\u00ed\u008dq\u00a1\t\u00f2\n\u00c1\u0015\n\u00edU\u00e3\u0092\u001e\u00e13x~_\u0011\u00a4\u00ce,=UI\u00b4w\u00fa\u00b0\u00d9\u00e9a\u00b7\u001cr\u00cc\u0001G1\u00d3\u00a0q\u0015x#\u0080\u00c1\u00ee\u001b\u00ad\u009c\u009d\u009fl-%\n\u001d\u008c=>?\u00bc2G?\u008b\u00dc\u00c8\u00beL\u00ad\u00fc\u0003\u00fb\u00a7\u00c4/\u00a1\u0007|\u00f9k\u0016\u0089\u00cd4>\u0086\u00fe\u000b\u001b\u00b6\u00df*\u00f2\u0089L\u00dfN\u0015\u0091\u00f2\u0090\u0096\u00d2\u0013\u00e8\u008f\u0087\u001c\u009d\u00f0/\u009bPDW\u00e4\u00e1\u00daNf?h\u001a\u009c\u00b8\u00e8\u00d77\u00f1\u00af\u00e5\n\u0010#\u00ec\u00da\u009b\u00ab\u0092y\u0097\u001be\u00e8Ieco\u00fa}\u0002\u00fb\u00b2\u00ab\u00c1\u0004\u0015W9\u008f\u009f}\u00ff\u00f6t@\u001b\u00b5\u0017\u009d\u0099\u009fq\u001aaRN\u00f4\b\u0092\u00dec\u001d\u00ae\u0010z_\u00dda\u0012\u00ee;\u009d\u00e7\u00af\u0091\u00f6\u0001\u009e\b\u00af\u00e14x\u0099\u00fb\u00f1\u00ae\u00bd\u00a6\u00bdH\u0007\u00f1ud\u00a0\u00cd\u00c6\u00c2\u00b0\u00bbv\u00d8\u00c0@1\u0004\u00cb\u00afNU\u0085\u00c0\u00f6\u00b0\u00064Pq\u0097\u00b0!\"\u0089\u009aZ\u00b4\u0097";
                var5_27 = "\u00e2P\u00179\u00dcr\u0001\u00d5\u00cc\u0001\u00efZ)\u00807\u00derB\u0098\u00d1\u0091\u0086\u00f2\u00b0\u008f\u0082z!\u00fb\u00e6)\u00ee\u00f8\u00d5\u00e5\u00c7\u001c\u0004\u001dax\u007f\u0017q\b\u00b1)@JK\u000f\u00bdPG\u001d\u00e6\rGH\u00d1z\u00f1\u0013RR\u0091(pf\u008c\u00ed\u000f\u00ef\u00f7\u00c7\u0001\u00f3\u00a2'\u0097:\u000b\u00e6\u00bcr\u0099'\u00fa!(\"I\u00d8C>\u0015\u00e3\u008b%\u0086\u0097\u00c2\u009b\u0007N\u0098\u00ed\u008dq\u00a1\t\u00f2\n\u00c1\u0015\n\u00edU\u00e3\u0092\u001e\u00e13x~_\u0011\u00a4\u00ce,=UI\u00b4w\u00fa\u00b0\u00d9\u00e9a\u00b7\u001cr\u00cc\u0001G1\u00d3\u00a0q\u0015x#\u0080\u00c1\u00ee\u001b\u00ad\u009c\u009d\u009fl-%\n\u001d\u008c=>?\u00bc2G?\u008b\u00dc\u00c8\u00beL\u00ad\u00fc\u0003\u00fb\u00a7\u00c4/\u00a1\u0007|\u00f9k\u0016\u0089\u00cd4>\u0086\u00fe\u000b\u001b\u00b6\u00df*\u00f2\u0089L\u00dfN\u0015\u0091\u00f2\u0090\u0096\u00d2\u0013\u00e8\u008f\u0087\u001c\u009d\u00f0/\u009bPDW\u00e4\u00e1\u00daNf?h\u001a\u009c\u00b8\u00e8\u00d77\u00f1\u00af\u00e5\n\u0010#\u00ec\u00da\u009b\u00ab\u0092y\u0097\u001be\u00e8Ieco\u00fa}\u0002\u00fb\u00b2\u00ab\u00c1\u0004\u0015W9\u008f\u009f}\u00ff\u00f6t@\u001b\u00b5\u0017\u009d\u0099\u009fq\u001aaRN\u00f4\b\u0092\u00dec\u001d\u00ae\u0010z_\u00dda\u0012\u00ee;\u009d\u00e7\u00af\u0091\u00f6\u0001\u009e\b\u00af\u00e14x\u0099\u00fb\u00f1\u00ae\u00bd\u00a6\u00bdH\u0007\u00f1ud\u00a0\u00cd\u00c6\u00c2\u00b0\u00bbv\u00d8\u00c0@1\u0004\u00cb\u00afNU\u0085\u00c0\u00f6\u00b0\u00064Pq\u0097\u00b0!\"\u0089\u009aZ\u00b4\u0097".length();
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
                    var4_26 = "|\u00d5\u00fe}q\u00d9w\u0004 ]\u00c7\u0087x\u00c1\u00ad\u00ca";
                    var5_27 = "|\u00d5\u00fe}q\u00d9w\u0004 ]\u00c7\u0087x\u00c1\u00ad\u00ca".length();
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
        ViewModel.U = var6_24;
        ViewModel.ab = new Integer[47];
        2775601916942556197L ^ var20;
        var42_32 = new KProperty[29];
        3269096923993709055L ^ var20;
        486840231347325342L ^ var20;
        var42_32[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "syncHands", "getSyncHands()Z", 0));
        3957637030823877257L ^ var20;
        1288958580879381366L ^ var20;
        var42_32[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "mainHand", "getMainHand()Lsu/catlean/SettingGroup;", 0));
        4383428367410754383L ^ var20;
        var42_32[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "x", "getX()F", 0));
        1835224840267678853L ^ var20;
        var42_32[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "y", "getY()F", 0));
        5162175145037908500L ^ var20;
        var42_32[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "z", "getZ()F", 0));
        8062094275109176433L ^ var20;
        2360276017183433293L ^ var20;
        var42_32[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "scale", "getScale()F", 0));
        4177089556119345482L ^ var20;
        1478428029829119797L ^ var20;
        1449959562289634407L ^ var20;
        var42_32[6] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "yaw", "getYaw()F", 0));
        6454398016686821550L ^ var20;
        1220508167277722490L ^ var20;
        4901716089710181176L ^ var20;
        var42_32[7] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "pitch", "getPitch()F", 0));
        5899886922264515535L ^ var20;
        1065928656491983431L ^ var20;
        3526641670156070115L ^ var20;
        var42_32[8] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "roll", "getRoll()F", 0));
        2327485285726034921L ^ var20;
        6224208528644968992L ^ var20;
        6836395238366979231L ^ var20;
        var42_32[9] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "rotateYaw", "getRotateYaw()Z", 0));
        922628652100457427L ^ var20;
        3244664253277811756L ^ var20;
        2810721658397623997L ^ var20;
        var42_32[10] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "rotatePitch", "getRotatePitch()Z", 0));
        7661585450199062430L ^ var20;
        1139347251961324651L ^ var20;
        4717957631403292863L ^ var20;
        var42_32[11] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "rotateRoll", "getRotateRoll()Z", 0));
        872900627251400878L ^ var20;
        827510731517809413L ^ var20;
        3992301598818198783L ^ var20;
        var42_32[12] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "rotationSpeed", "getRotationSpeed()F", 0));
        5950236290489175034L ^ var20;
        9112346023351204005L ^ var20;
        6963028839317491982L ^ var20;
        var42_32[13] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "offHand", "getOffHand()Lsu/catlean/SettingGroup;", 0));
        4979564068977198162L ^ var20;
        5655134411771258140L ^ var20;
        8711932395419906254L ^ var20;
        var42_32[14] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "offX", "getOffX()F", 0));
        6818222107059696181L ^ var20;
        9152696647697835870L ^ var20;
        2555380414430248820L ^ var20;
        var42_32[15] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "offY", "getOffY()F", 0));
        4380050123568196522L ^ var20;
        9092221243609242560L ^ var20;
        7705680494546047261L ^ var20;
        var42_32[16] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "offZ", "getOffZ()F", 0));
        6700175525325964228L ^ var20;
        2304165131821943141L ^ var20;
        2204056743428712834L ^ var20;
        var42_32[17] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "scaleOff", "getScaleOff()F", 0));
        8351088184730485799L ^ var20;
        196091182717678936L ^ var20;
        4533280616749680317L ^ var20;
        var42_32[18] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "offYaw", "getOffYaw()F", 0));
        6591502258798355860L ^ var20;
        6872720702523206430L ^ var20;
        4295049540028860915L ^ var20;
        var42_32[19] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "offPitch", "getOffPitch()F", 0));
        4291739914588548446L ^ var20;
        8353378111080332135L ^ var20;
        3218246649901204560L ^ var20;
        var42_32[20] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "offRoll", "getOffRoll()F", 0));
        7890543494254375841L ^ var20;
        4021024375602691844L ^ var20;
        5014640577348731710L ^ var20;
        var42_32[21] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "offRotateYaw", "getOffRotateYaw()Z", 0));
        2014089602877881807L ^ var20;
        2511671636048462124L ^ var20;
        8764373089865305509L ^ var20;
        var42_32[22] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "offRotatePitch", "getOffRotatePitch()Z", 0));
        8661179813055600250L ^ var20;
        4991444995329802177L ^ var20;
        3556246500327976238L ^ var20;
        var42_32[23] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "offRotateRoll", "getOffRotateRoll()Z", 0));
        4643386748811151071L ^ var20;
        2989409721090466587L ^ var20;
        6726227709490193511L ^ var20;
        var42_32[24] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "offRotationSpeed", "getOffRotationSpeed()F", 0));
        5490555217636803706L ^ var20;
        5536515091590258526L ^ var20;
        2274431704707458701L ^ var20;
        var42_32[25] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "eatMod", "getEatMod()Lsu/catlean/SettingGroup;", 0));
        9124206983516866167L ^ var20;
        3722059233135699803L ^ var20;
        4564775133378497209L ^ var20;
        var42_32[26] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "eatX", "getEatX()F", 0));
        1398072543822305094L ^ var20;
        226311186989677070L ^ var20;
        6703862261641572872L ^ var20;
        var42_32[27] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "eatY", "getEatY()F", 0));
        7718076052722996285L ^ var20;
        5306843667181616228L ^ var20;
        2378313368479343568L ^ var20;
        var42_32[28] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ViewModel.class, "eatShake", "getEatShake()F", 0));
        ViewModel.s = var42_32;
        ViewModel.f = new ViewModel(var22_1);
        961670798633445457L ^ var20;
        872900627251400878L ^ var20;
        ViewModel.T = SettingFactory.R(ViewModel.f, "sync-hands", true, null, null, 12, var33_8, null);
        3227528561983857771L ^ var20;
        4177089556119345482L ^ var20;
        ViewModel.b = SettingFactory.G(ViewModel.f, "main-hand", null, null, var29_6, 6, null);
        4380050123568196522L ^ var20;
        ViewModel.L = SettingFactory.g(ViewModel.f, "x", 0.0f, RangesKt.rangeTo(-3.0f, 3.0f), ViewModel.f.R(var24_2), null, 16, var31_7, null);
        4380050123568196522L ^ var20;
        ViewModel.w = SettingFactory.g(ViewModel.f, "y", 0.0f, RangesKt.rangeTo(-3.0f, 3.0f), ViewModel.f.R(var24_2), null, 16, var31_7, null);
        4380050123568196522L ^ var20;
        ViewModel.v = SettingFactory.g(ViewModel.f, "z", 0.0f, RangesKt.rangeTo(-3.0f, 3.0f), ViewModel.f.R(var24_2), null, 16, var31_7, null);
        5166986748440654176L ^ var20;
        4380050123568196522L ^ var20;
        ViewModel.t = SettingFactory.g(ViewModel.f, "scale", 1.0f, RangesKt.rangeTo(0.1f, 1.5f), ViewModel.f.R(var24_2), null, 16, var31_7, null);
        3391628939946097813L ^ var20;
        4380050123568196522L ^ var20;
        ViewModel.X = SettingFactory.g(ViewModel.f, "yaw", 0.0f, RangesKt.rangeTo(-180.0f, 180.0f), ViewModel.f.R(var24_2), null, 16, var31_7, null);
        7374024845175287250L ^ var20;
        4380050123568196522L ^ var20;
        ViewModel.W = SettingFactory.g(ViewModel.f, "pitch", 0.0f, RangesKt.rangeTo(-180.0f, 180.0f), ViewModel.f.R(var24_2), null, 16, var31_7, null);
        6638439716889231621L ^ var20;
        4380050123568196522L ^ var20;
        ViewModel.A = SettingFactory.g(ViewModel.f, "roll", 0.0f, RangesKt.rangeTo(-180.0f, 180.0f), ViewModel.f.R(var24_2), null, 16, var31_7, null);
        695953102264414371L ^ var20;
        5899886922264515535L ^ var20;
        ViewModel.e = SettingFactory.R(ViewModel.f, "rotate-yaw", false, ViewModel.f.R(var24_2), null, 8, var33_8, null);
        7210711657119929852L ^ var20;
        5899886922264515535L ^ var20;
        ViewModel.P = SettingFactory.R(ViewModel.f, "rotate-pitch", false, ViewModel.f.R(var24_2), null, 8, var33_8, null);
        6239919752218886866L ^ var20;
        5899886922264515535L ^ var20;
        ViewModel.B = SettingFactory.R(ViewModel.f, "rotate-roll", false, ViewModel.f.R(var24_2), null, 8, var33_8, null);
        7358914356109975027L ^ var20;
        4380050123568196522L ^ var20;
        ViewModel.O = SettingFactory.g(ViewModel.f, "rotation-speed", 1.0f, RangesKt.rangeTo(1.0f, 5.0f), ViewModel.f.R(var24_2), null, 16, var31_7, null);
        776461397602752094L ^ var20;
        ViewModel.Q = SettingFactory.G(ViewModel.f, "off-hand", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v(), ()Ljava/lang/Boolean;)(), var29_6, WatermarkWidget, null);
        6145285196367892985L ^ var20;
        ViewModel.z = SettingFactory.o(ViewModel.f, "off-x", 0.0f, RangesKt.rangeTo(-3.0f, 3.0f), ViewModel.f.L(var37_10), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Ljava/lang/Boolean;)(), (short)var41_12);
        1740773301990878618L ^ var20;
        ViewModel.o = SettingFactory.o(ViewModel.f, "off-y", 0.0f, RangesKt.rangeTo(-3.0f, 3.0f), ViewModel.f.L(var37_10), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, d(), ()Ljava/lang/Boolean;)(), (short)var41_12);
        8589785756266212393L ^ var20;
        ViewModel.N = SettingFactory.o(ViewModel.f, "off-z", 0.0f, RangesKt.rangeTo(-3.0f, 3.0f), ViewModel.f.L(var37_10), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, p(), ()Ljava/lang/Boolean;)(), (short)var41_12);
        2980168398269241780L ^ var20;
        ViewModel.M = SettingFactory.o(ViewModel.f, "off-scale", 1.0f, RangesKt.rangeTo(0.1f, 1.5f), ViewModel.f.L(var37_10), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, S(), ()Ljava/lang/Boolean;)(), (short)var41_12);
        467180815770451425L ^ var20;
        ViewModel.J = SettingFactory.o(ViewModel.f, "off-yaw", 0.0f, RangesKt.rangeTo(-180.0f, 180.0f), ViewModel.f.L(var37_10), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, P(), ()Ljava/lang/Boolean;)(), (short)var41_12);
        4455665964376352569L ^ var20;
        ViewModel.k = SettingFactory.o(ViewModel.f, "off-pitch", 0.0f, RangesKt.rangeTo(-180.0f, 180.0f), ViewModel.f.L(var37_10), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, I(), ()Ljava/lang/Boolean;)(), (short)var41_12);
        3058447285385774438L ^ var20;
        ViewModel.Y = SettingFactory.o(ViewModel.f, "off-roll", 0.0f, RangesKt.rangeTo(-180.0f, 180.0f), ViewModel.f.L(var37_10), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, w(), ()Ljava/lang/Boolean;)(), (short)var41_12);
        8211594115257041554L ^ var20;
        ViewModel.r = SettingFactory.j(var26_3, (char)var27_4, ViewModel.f, "off-rotate-yaw", false, ViewModel.f.L(var37_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, qJ(), ()Ljava/lang/Boolean;)(), (char)var28_5);
        6554695288448745511L ^ var20;
        ViewModel.g = SettingFactory.j(var26_3, (char)var27_4, ViewModel.f, "off-rotate-pitch", false, ViewModel.f.L(var37_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, C(), ()Ljava/lang/Boolean;)(), (char)var28_5);
        5533988800355569515L ^ var20;
        ViewModel.d = SettingFactory.j(var26_3, (char)var27_4, ViewModel.f, "off-rotate-roll", false, ViewModel.f.L(var37_10), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, b(), ()Ljava/lang/Boolean;)(), (char)var28_5);
        3806602327093074603L ^ var20;
        ViewModel.C = SettingFactory.o(ViewModel.f, "off-rotation-speed", 1.0f, RangesKt.rangeTo(1.0f, 5.0f), ViewModel.f.L(var37_10), var39_11, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, k(), ()Ljava/lang/Boolean;)(), (short)var41_12);
        4059932027823924123L ^ var20;
        4177089556119345482L ^ var20;
        ViewModel.R = SettingFactory.G(ViewModel.f, "eating", null, null, var29_6, 6, null);
        3950976710761319963L ^ var20;
        4380050123568196522L ^ var20;
        ViewModel.c = SettingFactory.g(ViewModel.f, "eat-x", 1.0f, RangesKt.rangeTo(-1.0f, WatermarkWidget.0f), ViewModel.f.Q(var35_9), null, 16, var31_7, null);
        1481537329696766696L ^ var20;
        4380050123568196522L ^ var20;
        ViewModel.u = SettingFactory.g(ViewModel.f, "eat-y", 1.0f, RangesKt.rangeTo(-1.0f, WatermarkWidget.0f), ViewModel.f.Q(var35_9), null, 16, var31_7, null);
        4331410385674637434L ^ var20;
        4380050123568196522L ^ var20;
        ViewModel.y = SettingFactory.g(ViewModel.f, "eat-shake", 0.005f, RangesKt.rangeTo(0.0f, 0.2f), ViewModel.f.Q(var35_9), null, 16, var31_7, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7397;
        if (x[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])S.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    S.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ViewModel", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = q[n11].getBytes("ISO-8859-1");
            ViewModel.x[n11] = ViewModel.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return x[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ViewModel.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ViewModel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x17AF;
        if (CrystalDamageCalc[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = U[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])UniformBuffer.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    UniformBuffer.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ViewModel", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ViewModel.ab[n11] = n12;
        }
        return CrystalDamageCalc[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ViewModel.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ViewModel" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ViewModel.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ViewModel.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

