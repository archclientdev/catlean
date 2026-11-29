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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder63;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EnumHolder94;
import su.catlean.Step;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil165;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class Speed
extends ModuleBase {
    @NotNull
    public static final Speed d;
    static final KProperty[] o;
    @NotNull
    private static final LambdaFn41 W;
    @NotNull
    private static final BooleanSetting r;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final LambdaFn29 J;
    @NotNull
    private static final LambdaFn29 e;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final LambdaFn33 V;
    @NotNull
    private static final LambdaFn33 A;
    @NotNull
    private static final LambdaFn33 f;
    @NotNull
    private static final LambdaFn41 Q;
    @NotNull
    private static final LambdaFn33 K;
    @NotNull
    private static final LambdaFn29 I;
    private static double g;
    private static int n;
    private static int w;
    private static float B;
    @NotNull
    private static final ReflectionUtil84 q;
    private static final long i;
    private static final String[] k;
    private static final String[] l;
    private static final Map m;
    private static final long[] s;
    private static final Integer[] t;
    private static final Map u;

    private Speed(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x5FE4CDA86D8FL;
        long cfr_ignored_0 = 0x3100FF6AF0BCB00L ^ l10;
        super(l11, "speed", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder63 L(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x55899C1FE825L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder63)((Object)W.k((short)n10, this, o[0], (short)n11, n12));
    }

    private final boolean y(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x7982594B58E5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)r.k((short)n10, this, o[1], (short)n11, n12);
    }

    private final void U(boolean bl2, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0xA785C3D6CB7L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        r.P(this, n10, o[1], (short)n11, bl2, (short)n12);
    }

    private final boolean t(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ i;
        long l11 = l10 ^ 0x66B15A4864A7L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n12, this, o[WatermarkWidget], (short)n13, n14);
    }

    private final void M(boolean bl2, long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ i;
        long l12 = l11 ^ 0x2CEFC6D8F3CEL;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        c.P(this, n10, o[WatermarkWidget], (short)n11, bl2, (short)n12);
    }

    private final boolean M(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x196D576D9EE4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)b.k((short)n10, this, o[3], (short)n11, n12);
    }

    private final void J(int n10, int n11, boolean bl2, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ i;
        long l11 = l10 ^ 0x5676B4D13BFL;
        int n13 = (int)(l11 >>> 32);
        int n14 = (int)(l11 << 32 >>> 48);
        int n15 = (int)(l11 << 48 >>> 48);
        b.P(this, n13, o[3], (short)n14, bl2, (short)n15);
    }

    private final int H(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x4CD9E4D7808EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)J.k((short)n10, this, o[4], (short)n11, n12)).intValue();
    }

    private final int V(short s10, char c10, int n10) {
        long l10 = ((long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ i;
        long l11 = l10 ^ 0x3FD0FF66C35EL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)e.k((short)n11, this, o[5], (short)n12, n13)).intValue();
    }

    private final boolean r(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x6C1086E4A263L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n10, this, o[Speed.c("i", (int)30269, (long)(0x7ACE2CBDC25387F0L ^ l10))], (short)n11, n12);
    }

    private final float p(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x58471AB8F8EFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)V.k((short)n10, this, o[Speed.c("i", (int)19395, (long)(0x2FEC48D088AB6093L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void z(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x39F269C3261EL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        V.P(this, n10, o[Speed.c("i", (int)19395, (long)(0x2FEC230D68E90E78L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float x(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x50E50336CAC7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)A.k((short)n10, this, o[Speed.c("i", (int)15568, (long)(0x4F629B13CB8425A0L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void Z(long l10, float f10) {
        long l11 = (l10 = i ^ l10) ^ 0x103B0438968BL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        A.P(this, n10, o[Speed.c("i", (int)14676, (long)(0x1512E410BF9ACC70L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float Q(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x634813A5B1D4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)f.k((short)n10, this, o[Speed.c("i", (int)26175, (long)(0x3BCF18C538638459L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void i(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x54CB12999F9EL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        f.P(this, n10, o[Speed.c("i", (int)8650, (long)(0xDAA5AECA9C15DF8L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final EnumHolder94 u(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x14EB75AADC55L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x7CA0EC7F5A6DA744L ^ l10;
        return (EnumHolder94)((Object)Q.k((short)n10, this, o[10], (short)n11, n12));
    }

    private final void a(long l10, EnumHolder94 nq2) {
        long l11 = (l10 = i ^ l10) ^ 0x1765B09EA17EL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Q.P(this, n10, o[Speed.c("i", (int)10422, (long)(0x7CA0E5990C606A75L ^ l10))], (short)n11, (Object)nq2, (short)n12);
    }

    private final float I(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x4CCED25050BDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)K.k((short)n10, this, o[Speed.c("i", (int)4124, (long)(0x77FDABA854429303L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void S(float f10, long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x3EC3D0960453L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        K.P(this, n10, o[Speed.c("i", (int)23334, (long)(0x4F8B1F169E3ABCDFL ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final int c(long l10) {
        long l11 = (l10 = i ^ l10) ^ 0x34259C516796L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)I.k((short)n10, this, o[Speed.c("i", (int)7265, (long)(0x61BDB25B8ED02851L ^ l10))], (short)n11, n12)).intValue();
    }

    private final void y(long l10, int n10) {
        long l11 = (l10 = i ^ l10) ^ 0x1C5DBF5207ACL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        I.P(this, n11, o[Speed.c("i", (int)27500, (long)(0x58D4732B57560F61L ^ l10))], (short)n12, n10, (short)n13);
    }

    @Override
    public void n(long l10) {
        n = 1;
        w = 0;
        g = 0.2873;
        CallSite callSite = ReflectionInterop.a("A", (long)-6711141443131506950L, (long)l10);
        try {
            ReflectionUtil109.a();
            if (l10 > 0L && callSite == null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)-6722001632793894643L, (long)l10);
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
    }

    @Flow
    private final void m(PreSyncEvent preSyncEvent) {
        block51: {
            Speed o02;
            String string;
            long l10;
            long l11;
            int n10;
            int n11;
            int n12;
            long l12;
            int n13;
            int n14;
            int n15;
            long l13;
            block48: {
                block47: {
                    block45: {
                        boolean bl2;
                        block46: {
                            long l14;
                            block43: {
                                long l15 = l13 = i ^ 0x22D10C9922CAL;
                                l14 = l15 ^ 0x94C76C24EF3L;
                                long l16 = l15 ^ 0xC403AD993A5L;
                                n15 = (int)(l16 >>> 48);
                                n14 = (int)(l16 << 16 >>> 32);
                                n13 = (int)(l16 << 48 >>> 48);
                                l12 = l15 ^ 0x6C5BE85CD610L;
                                long l17 = l15 ^ 0x76907BE7B4B0L;
                                int n16 = (int)(l17 >>> 32);
                                int n17 = (int)(l17 << 32 >>> 56);
                                int n18 = (int)(l17 << 40 >>> 40);
                                long l18 = l15 ^ 0xE80E680E71AL;
                                n12 = (int)(l18 >>> 32);
                                n11 = (int)(l18 << 32 >>> 48);
                                n10 = (int)(l18 << 48 >>> 48);
                                l11 = l15 ^ 0x69A378E488F2L;
                                l10 = l15 ^ 0x45A8BDB03832L;
                                string = "[Lsu.catlean.ModuleBase;@74e6094b";
                                try {
                                    block44: {
                                        try {
                                            try {
                                                try {
                                                    bl2 = Mc.f(l12).isInFluid();
                                                    if (string == null) break block43;
                                                    if (!bl2) break block44;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                bl2 = this.t(n16, (byte)n17, n18);
                                                if (string == null) break block43;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            if (bl2) break block45;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    bl2 = Mc.f(l12).isSneaking();
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (string == null) break block46;
                                        if (!bl2) break block47;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    o02 = this;
                                    if (string == null) break block48;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                bl2 = o02.M(l14);
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        if (!bl2) break block47;
                    }
                    return;
                }
                o02 = this;
            }
            if (o02.L(l10) == EnumHolder63.MATRIX) {
                int n19;
                block52: {
                    block49: {
                        int n20 = 0;
                        for (Object t10 : Mc.i((char)n15, n14, (short)n13).getBlockCollisions((Entity)Mc.f(l12), Mc.f(l12).getBoundingBox().expand(0.5, 0.0, 0.5).offset(0.0, -1.0, 0.0))) {
                            long cfr_ignored_2 = 0x5170BCFEBD8B2F5FL ^ l13;
                            Intrinsics.checkNotNullExpressionValue(t10, "next(...)");
                            VoxelShape voxelShape = (VoxelShape)t10;
                            while (!Intrinsics.areEqual(voxelShape, VoxelShapes.empty())) {
                                n20 = 1;
                                if (string == null) continue;
                            }
                        }
                        try {
                            double d10;
                            block50: {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        n19 = MovementEngine.v.Y(n12, (short)n11, (short)n10);
                                                        if (string == null) break block49;
                                                        if (n19 == 0) break block50;
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    n19 = n20;
                                                    if (string == null) break block49;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (n19 == 0) break block50;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            double d11 = MovementEngine.v.s() - 0.0;
                                            n19 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                                            if (string == null) break block49;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (n19 > 0) break block50;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Mc.f(l12).setOnGround(true);
                                    Mc.f(l12).jump();
                                    if (string != null) break block51;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            n19 = (d10 = MovementEngine.v.s() - 0.0) == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        try {
                            if (string == null) break block52;
                            if (n19 <= 0) break block51;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        n19 = this.y(l11) ? 1 : 0;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (n19 != 0) {
                        ReflectionUtil165.E.a(1.088f);
                        Mc.f(l12).addVelocity(0.0, -0.003, 0.0);
                    }
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    /*
     * Exception decompiling
     */
    @Flow(priority=-10)
    private final void a(PlayerUpdateEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [32[TRYBLOCK]], but top level block is 60[SWITCH]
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

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void f(MoveEvent var1Fixall) {
        block175: {
            block177: {
                block176: {
                    block144: {
                        block145: {
                            block174: {
                                block172: {
                                    block173: {
                                        block171: {
                                            block170: {
                                                block168: {
                                                    block169: {
                                                        block167: {
                                                            block166: {
                                                                block163: {
                                                                    block165: {
                                                                        block157: {
                                                                            block162: {
                                                                                block160: {
                                                                                    block161: {
                                                                                        block158: {
                                                                                            block154: {
                                                                                                block156: {
                                                                                                    block151: {
                                                                                                        block153: {
                                                                                                            block152: {
                                                                                                                block178: {
                                                                                                                    block148: {
                                                                                                                        block150: {
                                                                                                                            block149: {
                                                                                                                                block147: {
                                                                                                                                    block146: {
                                                                                                                                        block143: {
                                                                                                                                            block142: {
                                                                                                                                                block141: {
                                                                                                                                                    block139: {
                                                                                                                                                        block140: {
                                                                                                                                                            block137: {
                                                                                                                                                                block135: {
                                                                                                                                                                    block136: {
                                                                                                                                                                        block133: {
                                                                                                                                                                            block134: {
                                                                                                                                                                                block131: {
                                                                                                                                                                                    block132: {
                                                                                                                                                                                        block129: {
                                                                                                                                                                                            block130: {
                                                                                                                                                                                                EnumHolder135 = var2_2 = Speed.i ^ 130171944253696L;
                                                                                                                                                                                                var4_3 = EnumHolder135 ^ 103326144550201L;
                                                                                                                                                                                                Proxy = EnumHolder135 ^ 39656824119876L;
                                                                                                                                                                                                var6_4 = (int)(Proxy >>> 48);
                                                                                                                                                                                                var7_5 = (int)(Proxy << 16 >>> 48);
                                                                                                                                                                                                var8_6 = (int)(Proxy << 32 >>> 32);
                                                                                                                                                                                                ShaderManager = EnumHolder135 ^ 97810133256303L;
                                                                                                                                                                                                var9_7 = (int)(ShaderManager >>> 48);
                                                                                                                                                                                                var10_8 = (int)(ShaderManager << 16 >>> 32);
                                                                                                                                                                                                var11_9 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                                                                                                var12_10 = EnumHolder135 ^ 62598623710682L;
                                                                                                                                                                                                var14_11 = EnumHolder135 ^ 72472683777963L;
                                                                                                                                                                                                var16_12 = EnumHolder135 ^ 88110496592647L;
                                                                                                                                                                                                Internal36 = EnumHolder135 ^ 37544238624634L;
                                                                                                                                                                                                var18_13 = (int)(Internal36 >>> 32);
                                                                                                                                                                                                var19_14 = (int)(Internal36 << 32 >>> 56);
                                                                                                                                                                                                var20_15 = (int)(Internal36 << 40 >>> 40);
                                                                                                                                                                                                ReflectionUtil156 = EnumHolder135 ^ 99187679493328L;
                                                                                                                                                                                                var21_16 = (int)(ReflectionUtil156 >>> 32);
                                                                                                                                                                                                var22_17 = (int)(ReflectionUtil156 << 32 >>> 48);
                                                                                                                                                                                                var23_18 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                                                                                                                                                var24_19 = EnumHolder135 ^ 67166577791800L;
                                                                                                                                                                                                var26_20 = EnumHolder135 ^ 94957518979102L;
                                                                                                                                                                                                var28_21 = EnumHolder135 ^ 18819294045176L;
                                                                                                                                                                                                var30_22 = "[Lsu.catlean.ModuleBase;@74e6094b";
                                                                                                                                                                                                try {
                                                                                                                                                                                                    EnumHolder136 = Mc.f((long)var12_10).getAbilities().flying;
                                                                                                                                                                                                    if (var30_22 == null) break block129;
                                                                                                                                                                                                    if (EnumHolder136 == 0) break block130;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                                }
                                                                                                                                                                                                return;
                                                                                                                                                                                            }
                                                                                                                                                                                            EnumHolder136 = Mc.f(var12_10).isGliding();
                                                                                                                                                                                        }
                                                                                                                                                                                        try {
                                                                                                                                                                                            if (var30_22 == null) break block131;
                                                                                                                                                                                            if (EnumHolder136 == 0) break block132;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                                                        }
                                                                                                                                                                                        return;
                                                                                                                                                                                    }
                                                                                                                                                                                    EnumHolder136 = Mc.f(var12_10).getHungerManager().getFoodLevel();
                                                                                                                                                                                }
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (var30_22 == null) break block133;
                                                                                                                                                                                        2789027270597056314L ^ var2_2;
                                                                                                                                                                                        if (EnumHolder136 > 6) break block134;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                                    }
                                                                                                                                                                                    return;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            EnumHolder136 = (int)var1Fixall.getCancelled();
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            if (var30_22 == null) break block135;
                                                                                                                                                                            if (EnumHolder136 == 0) break block136;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NoWhenBranchMatchedException v10) {
                                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                                        }
                                                                                                                                                                        return;
                                                                                                                                                                    }
                                                                                                                                                                    EnumHolder136 = (int)Mc.f(var12_10).isInFluid();
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    block138: {
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    if (var30_22 == null) break block137;
                                                                                                                                                                                    if (EnumHolder136 == 0) break block138;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NoWhenBranchMatchedException v11) {
                                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                                }
                                                                                                                                                                                EnumHolder136 = (int)this.t(var18_13, (byte)var19_14, var20_15);
                                                                                                                                                                                if (var30_22 == null) break block137;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NoWhenBranchMatchedException v12) {
                                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                                            }
                                                                                                                                                                            if (EnumHolder136 != 0) break block139;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NoWhenBranchMatchedException v13) {
                                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    EnumHolder136 = (int)Mc.f(var12_10).isSneaking();
                                                                                                                                                                }
                                                                                                                                                                catch (NoWhenBranchMatchedException v14) {
                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        if (var30_22 == null) break block140;
                                                                                                                                                                        if (EnumHolder136 == 0) break block141;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NoWhenBranchMatchedException v15) {
                                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                                    }
                                                                                                                                                                    v16 = this;
                                                                                                                                                                    if (var30_22 == null) break block142;
                                                                                                                                                                }
                                                                                                                                                                catch (NoWhenBranchMatchedException v17) {
                                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                                }
                                                                                                                                                                EnumHolder136 = (int)v16.M(var4_3);
                                                                                                                                                            }
                                                                                                                                                            catch (NoWhenBranchMatchedException v18) {
                                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        if (EnumHolder136 == 0) break block141;
                                                                                                                                                    }
                                                                                                                                                    return;
                                                                                                                                                }
                                                                                                                                                v16 = this;
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    v19 = v16.L(var28_21);
                                                                                                                                                    v20 = EnumHolder63.NCP;
                                                                                                                                                    if (var30_22 == null) break block143;
                                                                                                                                                    if (v19 != v20) {
                                                                                                                                                    }
                                                                                                                                                    ** GOTO lbl184
                                                                                                                                                }
                                                                                                                                                catch (NoWhenBranchMatchedException v21) {
                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                }
                                                                                                                                                v19 = this.L(var28_21);
                                                                                                                                                v20 = EnumHolder63.STRICT_STRAFE;
                                                                                                                                            }
                                                                                                                                            catch (NoWhenBranchMatchedException v22) {
                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            if (var30_22 == null) break block144;
                                                                                                                                                            if (v19 != v20) break block145;
                                                                                                                                                        }
                                                                                                                                                        catch (NoWhenBranchMatchedException v23) {
                                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                                        }
lbl184:
                                                                                                                                                        // WatermarkWidget sources

                                                                                                                                                        v24 = MovementEngine.v.Y(var21_16, (short)var22_17, (short)var23_18);
                                                                                                                                                        if (var30_22 == null) break block146;
                                                                                                                                                    }
                                                                                                                                                    catch (NoWhenBranchMatchedException v25) {
                                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                                    }
                                                                                                                                                    if (v24) {
                                                                                                                                                    }
                                                                                                                                                    ** GOTO lbl548
                                                                                                                                                }
                                                                                                                                                catch (NoWhenBranchMatchedException v26) {
                                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                                }
                                                                                                                                                v27 = this;
                                                                                                                                                if (var30_22 == null) break block147;
                                                                                                                                            }
                                                                                                                                            catch (NoWhenBranchMatchedException v28) {
                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                            }
                                                                                                                                            v24 = v27.y(var24_19);
                                                                                                                                        }
                                                                                                                                        catch (NoWhenBranchMatchedException v29) {
                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        if (v24) {
                                                                                                                                            ReflectionUtil165.E.a(1.088f);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    catch (NoWhenBranchMatchedException v30) {
                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                    }
                                                                                                                                    v27 = this;
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                if (v27.L(var28_21) != EnumHolder63.NCP) break block148;
                                                                                                                                                cfr_temp_0 = Mc.f((long)var12_10).input.getMovementInput().y - 0.0f;
                                                                                                                                                v31 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                                                                if (var30_22 == null) break block149;
                                                                                                                                            }
                                                                                                                                            catch (NoWhenBranchMatchedException v32) {
                                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                                            }
                                                                                                                                            if (v31 > 0) break block148;
                                                                                                                                        }
                                                                                                                                        catch (NoWhenBranchMatchedException v33) {
                                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                                        }
                                                                                                                                        v34 = Speed.B;
                                                                                                                                        v35 = 0.0f;
                                                                                                                                        if (var30_22 == null) break block150;
                                                                                                                                    }
                                                                                                                                    catch (NoWhenBranchMatchedException v36) {
                                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                                    }
                                                                                                                                    cfr_tempFixall = v34 - v35;
                                                                                                                                    v31 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                                                                                                                }
                                                                                                                                catch (NoWhenBranchMatchedException v37) {
                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                }
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                if (v31 <= 0) break block148;
                                                                                                                                v34 = MovementEngine.v.h();
                                                                                                                                v35 = 0.66f;
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException v38) {
                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        v39 = v34 * v35;
                                                                                                                        break block178;
                                                                                                                    }
                                                                                                                    v39 = MovementEngine.v.h();
                                                                                                                }
                                                                                                                var31_23 = v39;
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v40 = Mc.f((long)var12_10).horizontalCollision;
                                                                                                                            if (var30_22 == null) break block151;
                                                                                                                            if (!v40) break block152;
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v41) {
                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                        }
                                                                                                                        v40 = Step.o.Z(var16_12);
                                                                                                                        if (var30_22 == null) break block151;
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v42) {
                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                    }
                                                                                                                    if (v40) break block153;
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException v43) {
                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                }
                                                                                                            }
                                                                                                            v40 = true;
                                                                                                            break block151;
                                                                                                        }
                                                                                                        v40 = false;
                                                                                                    }
                                                                                                    var32_24 = v40;
                                                                                                    try {
                                                                                                        block155: {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    v44 = Speed.n;
                                                                                                                                    v45 = 1;
                                                                                                                                    if (var30_22 == null) break block154;
                                                                                                                                    if (v44 != v45) break block155;
                                                                                                                                }
                                                                                                                                catch (NoWhenBranchMatchedException v46) {
                                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                                }
                                                                                                                                v44 = (int)Mc.f(var12_10).isOnGround();
                                                                                                                                if (var30_22 == null) break block156;
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException v47) {
                                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                                            }
                                                                                                                            if (v44 == 0) break block155;
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v48) {
                                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                                        }
                                                                                                                        v44 = (int)var32_24;
                                                                                                                        if (var30_22 == null) break block156;
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v49) {
                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                    }
                                                                                                                    if (v44 == 0) break block155;
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException v50) {
                                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                                }
                                                                                                                Mc.f(var12_10).setVelocity(Mc.f((long)var12_10).getVelocity().x, MovementEngine.v.i(var26_20), Mc.f((long)var12_10).getVelocity().z);
                                                                                                                var1Fixall.setY(MovementEngine.v.i(var26_20));
                                                                                                                Speed.g *= WatermarkWidget.149;
                                                                                                                Speed.n = (int)Speed.c("i", (int)7217, (long)(1425039248498061980L ^ var2_2));
                                                                                                                if (var30_22 != null) break block157;
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v51) {
                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                            }
                                                                                                        }
                                                                                                        v44 = Speed.n;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v52) {
                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    if (var30_22 == null) break block158;
                                                                                                    v45 = WatermarkWidget;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v53) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                block159: {
                                                                                                    try {
                                                                                                        if (v44 != v45) break block159;
                                                                                                        Speed.g = (double)var31_23 - 0.66 * ((double)var31_23 - MovementEngine.v.O((short)var6_4, (char)var7_5, var8_6));
                                                                                                        4192490654313481549L ^ var2_2;
                                                                                                        Speed.n = 3;
                                                                                                        if (var30_22 != null) break block157;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v54) {
                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                    }
                                                                                                }
                                                                                                v44 = (int)Mc.i((char)var9_7, var10_8, (short)var11_9).getBlockCollisions((Entity)Mc.f(var12_10), Mc.f(var12_10).getBoundingBox().offset(0.0, Mc.f(var12_10).getVelocity().getY(), 0.0)).iterator().hasNext();
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v55) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    if (var30_22 == null) break block160;
                                                                                                    if (v44 != 0) break block161;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v56) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                                v44 = (int)Mc.f((long)var12_10).verticalCollision;
                                                                                                if (var30_22 == null) break block160;
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v57) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                            if (v44 == 0) break block162;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v58) {
                                                                                            throw new NoWhenBranchMatchedException();
                                                                                        }
                                                                                    }
                                                                                    v44 = 1;
                                                                                }
                                                                                Speed.n = v44;
                                                                            }
                                                                            Speed.g = (double)var31_23 - (double)var31_23 / 159.0;
                                                                        }
                                                                        try {
                                                                            block164: {
                                                                                try {
                                                                                    try {
                                                                                        v59 = Math.max(Speed.g, MovementEngine.v.O((short)var6_4, (char)var7_5, var8_6));
                                                                                        if (var30_22 == null) break block163;
                                                                                        Speed.g = v59;
                                                                                        if (this.L(var28_21) == EnumHolder63.STRICT_STRAFE) break block164;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v60) {
                                                                                        throw new NoWhenBranchMatchedException();
                                                                                    }
                                                                                    if (!(Mc.f((long)var12_10).input.getMovementInput().y < 1.0f)) break block165;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v61) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                            }
                                                                            v59 = 0.465;
                                                                            break block163;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v62) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                    }
                                                                    v59 = 0.576;
                                                                }
                                                                var33_25 = v59;
                                                                try {
                                                                    try {
                                                                        if (this.L(var28_21) != EnumHolder63.STRICT_STRAFE && !(Mc.f((long)var12_10).input.getMovementInput().y < 1.0f)) break block166;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v63) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    v64 = 0.44;
                                                                    break block167;
                                                                }
                                                                catch (NoWhenBranchMatchedException v65) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                            }
                                                            v64 = 0.57;
                                                        }
                                                        var35_26 = v64;
                                                        try {
                                                            v66 = Mc.f(var12_10).hasStatusEffect(StatusEffects.SPEED);
                                                            if (var30_22 == null) break block168;
                                                            if (v66 == 0) break block169;
                                                        }
                                                        catch (NoWhenBranchMatchedException v67) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        v68 = Mc.f(var12_10).getStatusEffect(StatusEffects.SPEED);
                                                        Intrinsics.checkNotNull(v68);
                                                        var37_27 = v68.getAmplifier();
                                                        var33_25 *= (double)true + 0.WatermarkWidget * (var37_27 + (double)true);
                                                        var35_26 *= (double)true + 0.WatermarkWidget * (var37_27 + (double)true);
                                                    }
                                                    v66 = Mc.f(var12_10).hasStatusEffect(StatusEffects.SLOWNESS);
                                                }
                                                try {
                                                    try {
                                                        if (var30_22 == null) break block170;
                                                        if (v66 == 0) break block171;
                                                    }
                                                    catch (NoWhenBranchMatchedException v69) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    v70 = Mc.f(var12_10).getStatusEffect(StatusEffects.SLOWNESS);
                                                    Intrinsics.checkNotNull(v70);
                                                    v66 = v70.getAmplifier();
                                                }
                                                catch (NoWhenBranchMatchedException v71) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            var37_27 = v66;
                                            var33_25 /= (double)true + 0.WatermarkWidget * (var37_27 + (double)true);
                                            var35_26 /= (double)true + 0.WatermarkWidget * (var37_27 + (double)true);
                                        }
                                        try {
                                            v72 = Speed.g;
                                            4149504138257252473L ^ var2_2;
                                            v73 = Speed.w > 25 ? var33_25 : var35_26;
                                        }
                                        catch (NoWhenBranchMatchedException v74) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        Speed.g = Math.min(v72, v73);
                                        var37_28 = Speed.w;
                                        try {
                                            try {
                                                Speed.w = var37_28 + 1;
                                                if (var30_22 == null) break block172;
                                                5080730417024859888L ^ var2_2;
                                                if (var37_28 <= 50) break block173;
                                            }
                                            catch (NoWhenBranchMatchedException v75) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            Speed.w = 0;
                                        }
                                        catch (NoWhenBranchMatchedException v76) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    MovementEngine.v.m(var14_11, var1Fixall, Speed.g);
                                    Speed.B = Mc.f((long)var12_10).input.getMovementInput().y;
                                }
                                try {
                                    if (var30_22 != null) break block174;
lbl548:
                                    // WatermarkWidget sources

                                    var1Fixall.setX(0.0);
                                    var1Fixall.setZ(0.0);
                                }
                                catch (NoWhenBranchMatchedException v77) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            var1Fixall.cancel();
                        }
                        v19 = this.L(var28_21);
                        v20 = EnumHolder63.OLD_MATRIX;
                    }
                    try {
                        try {
                            try {
                                if (v19 != v20) break block175;
                                cfr_temp_2 = MovementEngine.v.s() - 0.5;
                                v78 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                if (var30_22 == null) break block176;
                            }
                            catch (NoWhenBranchMatchedException v79) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (v78 <= 0) break block175;
                        }
                        catch (NoWhenBranchMatchedException v80) {
                            throw new NoWhenBranchMatchedException();
                        }
                        v78 = (double)Mc.f(var12_10).isOnGround();
                    }
                    catch (NoWhenBranchMatchedException v81) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    try {
                        if (var30_22 == null) break block177;
                        if (v78 != false) break block175;
                    }
                    catch (NoWhenBranchMatchedException v82) {
                        throw new NoWhenBranchMatchedException();
                    }
                    v78 = (double)Mc.i((char)var9_7, var10_8, (short)var11_9).getBlockCollisions((Entity)Mc.f(var12_10), Mc.f(var12_10).getBoundingBox().expand(-0.299, 0.0, -0.299).offset(0.0, var1Fixall.getY(), 0.0)).iterator().hasNext();
                }
                catch (NoWhenBranchMatchedException v83) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (v78 != false) {
                    var1Fixall.setX(var1Fixall.getX() * (double)WatermarkWidget);
                    var1Fixall.setZ(var1Fixall.getZ() * (double)WatermarkWidget);
                    Mc.f(var12_10).setVelocity(Mc.f(var12_10).getVelocity().multiply(WatermarkWidget.0, 1.0, WatermarkWidget.0));
                    var1Fixall.cancel();
                }
            }
            catch (NoWhenBranchMatchedException v84) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    private static final boolean W() {
        EnumHolder63 h82;
        EnumHolder63 h83;
        block11: {
            String string;
            long l10;
            block10: {
                long l11 = i ^ 0x799B3DFE8461L;
                l10 = l11 ^ 0x1EE28CD79E99L;
                string = "[Lsu.catlean.ModuleBase;@74e6094b";
                try {
                    try {
                        h83 = d.L(l10);
                        h82 = EnumHolder63.NCP;
                        if (string == null) break block10;
                        if (h83 == h82) return true;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    h83 = d.L(l10);
                    h82 = EnumHolder63.STRICT_STRAFE;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                try {
                    if (string == null) break block11;
                    if (h83 == h82) return true;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                h83 = d.L(l10);
                h82 = EnumHolder63.MATRIX;
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
        try {
            if (h83 != h82) return false;
            return true;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
    }

    private static final boolean k() {
        boolean bl2;
        long l10 = i ^ 0x4C828EEE299BL;
        long l11 = l10 ^ 0x2BFB3FC73363L;
        try {
            bl2 = d.L(l11) == EnumHolder63.FIREWORK;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean h() {
        boolean bl2;
        long l10 = i ^ 0x42D460A216E5L;
        long l11 = l10 ^ 0x25ADD18B0C1DL;
        try {
            bl2 = d.L(l11) == EnumHolder63.FIREWORK;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean f() {
        boolean bl2;
        long l10 = i ^ 0x39B14E16EE1L;
        long l11 = l10 ^ 0x64E2A5C87419L;
        try {
            bl2 = d.L(l11) == EnumHolder63.GRIM_ENTITY;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean v() {
        boolean bl2;
        long l10 = i ^ 0x7A75D73DEA2DL;
        long l11 = l10 ^ 0x1D0C6614F0D5L;
        try {
            bl2 = d.L(l11) == EnumHolder63.GRIM_ENTITY;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean Y() {
        boolean bl2;
        long l10 = i ^ 0x6DFE0DC7106FL;
        long l11 = l10 ^ 0xA87BCEE0A97L;
        try {
            bl2 = d.L(l11) == EnumHolder63.GRIM_ENTITY;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean S() {
        boolean bl2;
        long l10 = i ^ 0x769F401288AL;
        long l11 = l10 ^ 0x601045283272L;
        try {
            bl2 = d.L(l11) == EnumHolder63.GRIM_ENTITY;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean m() {
        boolean bl2;
        long l10 = i ^ 0x32BA2C75327FL;
        long l11 = l10 ^ 0x55C39D5C2887L;
        try {
            bl2 = d.L(l11) == EnumHolder63.GRIM_ENTITY;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean J() {
        boolean bl2;
        block8: {
            block7: {
                Speed o02;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = i ^ 0x2F85860D4A72L;
                    l10 = l12 ^ 0x99EDE9164FAL;
                    long l13 = l12 ^ 0x48FC3724508AL;
                    String string = "[Lsu.catlean.ModuleBase;@74e6094b";
                    try {
                        try {
                            o02 = d;
                            if (string == null) break block6;
                            if (o02.L(l13) != EnumHolder63.GRIM_ENTITY) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        o02 = d;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (o02.u(l10) != EnumHolder94.PREDICT) break block7;
                    bl2 = true;
                    break block8;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean d() {
        boolean bl2;
        long l10 = i ^ 0x7F4974E5E0C5L;
        long l11 = l10 ^ 0x1830C5CCFA3DL;
        try {
            bl2 = d.L(l11) == EnumHolder63.GRIM_ENTITY;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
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
                        Speed.i = KeyCombiner.a(3702220559643306814L, 6061728763874944513L, MethodHandles.lookup().lookupClass()).a(85076309890884L);
                        EnumHolder135 = var20 = Speed.i ^ 70737522768340L;
                        var22Fixall = EnumHolder135 ^ 25974235029858L;
                        var24_2 = EnumHolder135 ^ 3116095842391L;
                        var26_3 = EnumHolder135 ^ 110932922913715L;
                        var28_4 = EnumHolder135 ^ 53770780077988L;
                        var30_5 = EnumHolder135 ^ 80739904114471L;
                        Speed.m = new HashMap<K, V>(13);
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
                        var18_8 = new String[45];
                        var16_9 = 0;
                        var15_10 = "\u00bd-\u0094\u008a\u000b\u00a0W`\u0098\u00d1x\u00be\u0011D\"+\u00ec\u0015\u0010\u00d4\u0016\u0013I\u00c0\u0018\u0002V\u00f7\u00cbS\u00c4\u00df\u00d3\u00fc\u009b;\u00b7em\u001c\u008b\u000eT.\u00a0\u00ff\u00a3\u00df\u00a5 \u00e9r\u00ee:\u00d2I\u0089\u008e\u000e\u00f0\u00e9>x\u00f1\u00b9nh,\u00d7\u00ff\u00173\u001c\u001d\u0017\u0085\u00d8\u00e9I\u00b0\u0016\u00a9 \u00c4\u00d8{\u0087}\u00c3\u0019\u0010\u008b\u0012\u00ab:\u00a5=M\u00a0\u00c3\u00fa\u00bb\u00cb(4\u00b6\u00db\u00c8\u00d2\u0094\u00d7\u00e7\u00bf\u00b0X8N\\\u00c3\u00cf\"$\u0011\u008d\u00f7\u001a_\u00a5\u0003B\u00a5m\u00cb\u001c\u00de\u00e5\u0083\u00bd\u00d9E\u00cf\u009b\u00bb\u00ad7\u00f2\u00ad\u0087`\u00c6\u00848,]\u001f\u0098t,\u0001\u00b2\u00e4\u0091\u00c6\u00c9n\u00d4\u0019\u0088\u00da\u00ff5\u0016\u0010\u00133\u00f5\u0002\u00db\u001a\u0086b\u001f\u00e2\u00fc\u00926\u00eawz0\u00a18m\u0092\u0098\u0014\u00d7\u00e1\u0090\u00d8\u0006\u00ca\u00b1\u00c7\u00af\u008b\u00e5t4\u00b9\u008d\u009b\u00df\u00c5\u00e5\u00d1\u0097SJ\u008b\u00d6\u00bc\u0017\u00f90\u00da\u00c6\u0097Kc\u0090\u008eW|\u0080\u00ae\u0014\u0096 \b\u00f7\u00eeNd\u0089\u0012\u0001\u00bf\u0016qkO\u008b7\u009c]-n\u0088\u00d0\u00c9\u00f6+`\u00b6\u0004,\u0010\u00a1D\u00958\u0093\u00ba8\u00dcR\u0002\u00de\u00e2\u0018\u00bf\u00aa\u00d0\u00d9}2d\u00a4Y\u00d8\u0084\u0096K\u0004\u00f2,6\u0097\u0001\u00c6\u001d\u00eeg\u00c7:\u00b0i\u00fd\u0016\u00f5\u00a5\u00e0*\u00ec\u00a2\u0003\u00aa\u00e3a\u00fc\u00d7H\u00f2\u00c2\u00f6\u00b9\u008a \u001e\u00af\u008d\u00aaH\u0017t[\u00ae\u00e7=\u0013}5\u0095\u00f0\u0094\u0082\u00ac\u001f\u00c0\u00df\u00b4\u0099\u00fe\u00d4\u0089v\u00a8\u00c3\u00ca\u00e0 \u00da\u00ac\u0016c\u00f6H\u00e9\u00db\u0099\u007f\u0017\u00bf\u0084\r2;\u00b6\u009ad\u00d2\u0002i\u00e0\u00d9\u008a\u00a1\u00b0\u00c4R\u00f5&}\u0018\u00ef \u00d8WBW\u0013U\u000fK\u00d3\u00b72x\u0092\u00f4\u0097]C\u0001\u00a2\u00f8|#\u0018\u0095\u00bd9h\u00f6\u00cbC\u0015F\u00e3\u00dc\u0090\u00f3\u00d0D~\u00ca\u00fd\u008b\u0090\u0013\u0090!\u00d0 av\u00e8\u00aa\u0011\u0097\u000fM\u00ea\u0011\u00bd\u0091\tG\u0096BG\u00da\u00d01E\u008f1\u0087F\u00a8\u00cbs\u00a0\u00d1o\u001d8(\u0098\u00ff\u0016\u00e3Fv\u0097\u0010\u00d5a6\u0007\u0090-:[\t\u00c2llh\u00b1\u001e\u008cE o\u000f\u00be\u00f37\u0002\u00bb\u00dcV\u00db\u009cg )\u00db^:\tOyq\u0081\u0089Yk\u0012\u00117j \u0087\u008b\u00e3e\u0094\u00b1A\u0015\u0087((\u00eb\u009d(\u00c5\u0098\f\u0096\u00f4\u0002-\u00ddF\u00b9\u00fbt\u0015\u0092\u0015\u00b1wQ(T\u00fe\u0095S\u001cU:\u0005P\u00df,\u0094mM=/\u00ee#\\_\u00ed\u00ccD\u0087Q\u00ad\u00ecU4\u00fbC\u009cJF\u00da|[4\u0019`(\u00d2\u008d\u00cc\u0004+\u00f3\u00d4G\u00c7j\u00eb\u00ac\u00ce\u00ac\u00a6.\u00dbuNq\u00daJ9\u0092\u00d7J\u00e3T\u00e2\u00cb4dq3!\u00d1\u00e8`\u00f8\u00a6\u0018r\u0089\u00a4\u008e5\u00ac\f\u0012M\u001faBZ\u00a6\u00b7h\u001c\u0084\u00dc\u00eeV\u00dd\u00d8.\u0018\tH\u00a8\u0018S\u0000\u00fcT\u00bf\u00eb\u0019TYF\u0006Q\u00b3\u00a8/\u00afe\u00bbG\u00f2 \u009c\u008e\u0096q\u00a5\u00ec\u00d8\u00af^\nZ@\u001a\u00c9\u00baI\u00e4\u00ceY\u00da\u00ac\u00b5\u00e7\u00a19w%7\u001f\u000b\u00ac\u00e3 \u00cf*\u0098L\u0019\u0011G\u009f\u00e9\u00ed\u00b6`\u0017\r0\u0001]\u0002B\u00db;\u00de\u00cd8\u00fc0\u008a\u0014\u00ec\u0001r\u0097\u0010\u00d0\u00d4\u00c1\u00ff\u0085Y2\u0018\f%\u0093C\u000f\u0010\u009f\u009c(\u001d\u009dx\u00a2y\u0004\u0084\u00d6\u00a3if\u0019k8\u001b\u0011-\u0015\u00c3\u00bc=b\u0088G]\u0005\u0006\u0093|\u00fd\u00ca\u00f3\u0010\u009br\u00fb\u00e5[4\u00f4\u0018}\u00be\b\u00f3\u00dad\u00d4\u00ca\u0097\u00bf\u00b5\u0085\u00f5b\u00c8\u00ea\u0006\u00d4;\u00abG\u0090\u007f\u00f6(\u00dad\u00e0y\u00fe\u009c4\u000e;\u00f4v#.G\u00c0\"\u0090\u00be7\u008dnk\u0092H\u0018n\\\u00eeE\u00c4\u001f\u00ff\u00cc~\u0086\u00dfz\u00ea\u00c1; E\u009d\u008a\u00e9F\u00cc\u00ffjy1\u008d07s\u000fa\u008bA\u00886\u00f7\u008b\u00a9e-\u00cdD#\u007fw\u00bai\u0018\u008eBb\u00b6\u001f\u0018&X\u00c6\u00cd\u00e4F\u0010\u00e45_p\u00b6E\u00f8\u0010\u001d\u00d48 \u001e6=E\u000b6\u001f\u0097\u00f8\"_\u0081!fUz!\u0015\u00de(\u00d1\u00a4\u0090\u007f{\u00e4F\u00ce\u008f\u0016\":\u0018\u0089\u00ea\u00da\u0018\u000e\u00b0'\u0080\b\u0097\u00fcl\u0082h\u00fd\u00c6S\u0094\u00b5\u009f\u0017\u009d:D\u0018)!\u0015g\u00fa\u0093$\u00ab\u00f1lhE\u0017\u00ff\u00c7\u001f\u0096\u00a2\u00a2\u00e0\u0010\u00aad\u00f0\u0010\u00c6%\u0011\u0087\u000eC\u00f0\u000e\u001dhwS\u00c8\u0019\u00c1- Qr\u001f,\u00a3\u00df\u00aa\u0000\u00a2\u0016\u008e\u00c4\u0019\u00a3is\u0013/\u00e4\u00ba\u009b\u00ca\u0099\u00a8R\u00d3\u00e3n:M\u00b8\u00c4\u0018\u00a6\u00bcr;\u00d99\f\u00d7\u00dd\u001d*\u00b3\u00be\u0018q\u00c0\u00ce\u009b,\u001c\u00afpZ\u00b6(;\u00c4\u00a4\u00e0\u00b9~\u00c1\u00eciW\u007f\u0014\u0080x\u0095\\\u009d\u00fcQ\u0082\u0085\u00a4\u00c9Lw&)H\u0001\u00c6@\u009f\u001d\u00c0\u0010\u0098\u0002\u00ddM\u00a1\u0018\u00df4/+\u00e7\u0093\u0091\u00fa/_\u0006\u00af\u00dfNS\u00c1\u00a6y;\u00d29A\u00b1\u00b48\u00b0\u00b3\u00d1\u0001\u00f4\u00c4(\nV\u0019\u00b6lw\u00df\u00d5\u00b3\u00e2UG\u0094\u00faF\u00a4d-2U\u00aao\u0002$(\u00e3i+\u00cf\u0005Ya\u0086\u00ec\u0017\u0089\u00b6\u00c7\u00b3\u00e8\u0000\u00c1\u00c6\u0092\u0082UCQe(\u00bfr\u00af>{So\u0087\u001b\u00a2,\u00cd\u000f\u0082\u008ax\u00ac\u0084\u001ed\u009bn&\u001b\u00f2_<!\u001b\u001d{\\\u001f]\u0092\u00e7a\u00dc\n\u0088\u0010\u0098\u00db\u00aa\u00ec\u00f3\u00e57\u00ae!\u008eS^X\u0097\u0098)\u0018\u0010e\u0016\u001e>\u00cc\u00c6\"%\u00aa\u0002^\u00df@\u00b87D>i\u00e2\u00f0\u00e1\u00bb5\u0010S\u0084P\u00d1\u009e\u00e9\u00cf\u0001\u00b0=\u0096-\u00ea\u0015&\u00ab\u0010\u00d3h\u00cf\u001f\u00fa@\t)#\u00f8\u008a\u00aa\u0097!UU TpsSync\u00ee+J\u00c2}\u00e7>\u00d6B\u0097n0\u0082~\u00a0Ch0\u008c\u00d3z\u00aa\tORQ#(E.";
                        var17_11 = "\u00bd-\u0094\u008a\u000b\u00a0W`\u0098\u00d1x\u00be\u0011D\"+\u00ec\u0015\u0010\u00d4\u0016\u0013I\u00c0\u0018\u0002V\u00f7\u00cbS\u00c4\u00df\u00d3\u00fc\u009b;\u00b7em\u001c\u008b\u000eT.\u00a0\u00ff\u00a3\u00df\u00a5 \u00e9r\u00ee:\u00d2I\u0089\u008e\u000e\u00f0\u00e9>x\u00f1\u00b9nh,\u00d7\u00ff\u00173\u001c\u001d\u0017\u0085\u00d8\u00e9I\u00b0\u0016\u00a9 \u00c4\u00d8{\u0087}\u00c3\u0019\u0010\u008b\u0012\u00ab:\u00a5=M\u00a0\u00c3\u00fa\u00bb\u00cb(4\u00b6\u00db\u00c8\u00d2\u0094\u00d7\u00e7\u00bf\u00b0X8N\\\u00c3\u00cf\"$\u0011\u008d\u00f7\u001a_\u00a5\u0003B\u00a5m\u00cb\u001c\u00de\u00e5\u0083\u00bd\u00d9E\u00cf\u009b\u00bb\u00ad7\u00f2\u00ad\u0087`\u00c6\u00848,]\u001f\u0098t,\u0001\u00b2\u00e4\u0091\u00c6\u00c9n\u00d4\u0019\u0088\u00da\u00ff5\u0016\u0010\u00133\u00f5\u0002\u00db\u001a\u0086b\u001f\u00e2\u00fc\u00926\u00eawz0\u00a18m\u0092\u0098\u0014\u00d7\u00e1\u0090\u00d8\u0006\u00ca\u00b1\u00c7\u00af\u008b\u00e5t4\u00b9\u008d\u009b\u00df\u00c5\u00e5\u00d1\u0097SJ\u008b\u00d6\u00bc\u0017\u00f90\u00da\u00c6\u0097Kc\u0090\u008eW|\u0080\u00ae\u0014\u0096 \b\u00f7\u00eeNd\u0089\u0012\u0001\u00bf\u0016qkO\u008b7\u009c]-n\u0088\u00d0\u00c9\u00f6+`\u00b6\u0004,\u0010\u00a1D\u00958\u0093\u00ba8\u00dcR\u0002\u00de\u00e2\u0018\u00bf\u00aa\u00d0\u00d9}2d\u00a4Y\u00d8\u0084\u0096K\u0004\u00f2,6\u0097\u0001\u00c6\u001d\u00eeg\u00c7:\u00b0i\u00fd\u0016\u00f5\u00a5\u00e0*\u00ec\u00a2\u0003\u00aa\u00e3a\u00fc\u00d7H\u00f2\u00c2\u00f6\u00b9\u008a \u001e\u00af\u008d\u00aaH\u0017t[\u00ae\u00e7=\u0013}5\u0095\u00f0\u0094\u0082\u00ac\u001f\u00c0\u00df\u00b4\u0099\u00fe\u00d4\u0089v\u00a8\u00c3\u00ca\u00e0 \u00da\u00ac\u0016c\u00f6H\u00e9\u00db\u0099\u007f\u0017\u00bf\u0084\r2;\u00b6\u009ad\u00d2\u0002i\u00e0\u00d9\u008a\u00a1\u00b0\u00c4R\u00f5&}\u0018\u00ef \u00d8WBW\u0013U\u000fK\u00d3\u00b72x\u0092\u00f4\u0097]C\u0001\u00a2\u00f8|#\u0018\u0095\u00bd9h\u00f6\u00cbC\u0015F\u00e3\u00dc\u0090\u00f3\u00d0D~\u00ca\u00fd\u008b\u0090\u0013\u0090!\u00d0 av\u00e8\u00aa\u0011\u0097\u000fM\u00ea\u0011\u00bd\u0091\tG\u0096BG\u00da\u00d01E\u008f1\u0087F\u00a8\u00cbs\u00a0\u00d1o\u001d8(\u0098\u00ff\u0016\u00e3Fv\u0097\u0010\u00d5a6\u0007\u0090-:[\t\u00c2llh\u00b1\u001e\u008cE o\u000f\u00be\u00f37\u0002\u00bb\u00dcV\u00db\u009cg )\u00db^:\tOyq\u0081\u0089Yk\u0012\u00117j \u0087\u008b\u00e3e\u0094\u00b1A\u0015\u0087((\u00eb\u009d(\u00c5\u0098\f\u0096\u00f4\u0002-\u00ddF\u00b9\u00fbt\u0015\u0092\u0015\u00b1wQ(T\u00fe\u0095S\u001cU:\u0005P\u00df,\u0094mM=/\u00ee#\\_\u00ed\u00ccD\u0087Q\u00ad\u00ecU4\u00fbC\u009cJF\u00da|[4\u0019`(\u00d2\u008d\u00cc\u0004+\u00f3\u00d4G\u00c7j\u00eb\u00ac\u00ce\u00ac\u00a6.\u00dbuNq\u00daJ9\u0092\u00d7J\u00e3T\u00e2\u00cb4dq3!\u00d1\u00e8`\u00f8\u00a6\u0018r\u0089\u00a4\u008e5\u00ac\f\u0012M\u001faBZ\u00a6\u00b7h\u001c\u0084\u00dc\u00eeV\u00dd\u00d8.\u0018\tH\u00a8\u0018S\u0000\u00fcT\u00bf\u00eb\u0019TYF\u0006Q\u00b3\u00a8/\u00afe\u00bbG\u00f2 \u009c\u008e\u0096q\u00a5\u00ec\u00d8\u00af^\nZ@\u001a\u00c9\u00baI\u00e4\u00ceY\u00da\u00ac\u00b5\u00e7\u00a19w%7\u001f\u000b\u00ac\u00e3 \u00cf*\u0098L\u0019\u0011G\u009f\u00e9\u00ed\u00b6`\u0017\r0\u0001]\u0002B\u00db;\u00de\u00cd8\u00fc0\u008a\u0014\u00ec\u0001r\u0097\u0010\u00d0\u00d4\u00c1\u00ff\u0085Y2\u0018\f%\u0093C\u000f\u0010\u009f\u009c(\u001d\u009dx\u00a2y\u0004\u0084\u00d6\u00a3if\u0019k8\u001b\u0011-\u0015\u00c3\u00bc=b\u0088G]\u0005\u0006\u0093|\u00fd\u00ca\u00f3\u0010\u009br\u00fb\u00e5[4\u00f4\u0018}\u00be\b\u00f3\u00dad\u00d4\u00ca\u0097\u00bf\u00b5\u0085\u00f5b\u00c8\u00ea\u0006\u00d4;\u00abG\u0090\u007f\u00f6(\u00dad\u00e0y\u00fe\u009c4\u000e;\u00f4v#.G\u00c0\"\u0090\u00be7\u008dnk\u0092H\u0018n\\\u00eeE\u00c4\u001f\u00ff\u00cc~\u0086\u00dfz\u00ea\u00c1; E\u009d\u008a\u00e9F\u00cc\u00ffjy1\u008d07s\u000fa\u008bA\u00886\u00f7\u008b\u00a9e-\u00cdD#\u007fw\u00bai\u0018\u008eBb\u00b6\u001f\u0018&X\u00c6\u00cd\u00e4F\u0010\u00e45_p\u00b6E\u00f8\u0010\u001d\u00d48 \u001e6=E\u000b6\u001f\u0097\u00f8\"_\u0081!fUz!\u0015\u00de(\u00d1\u00a4\u0090\u007f{\u00e4F\u00ce\u008f\u0016\":\u0018\u0089\u00ea\u00da\u0018\u000e\u00b0'\u0080\b\u0097\u00fcl\u0082h\u00fd\u00c6S\u0094\u00b5\u009f\u0017\u009d:D\u0018)!\u0015g\u00fa\u0093$\u00ab\u00f1lhE\u0017\u00ff\u00c7\u001f\u0096\u00a2\u00a2\u00e0\u0010\u00aad\u00f0\u0010\u00c6%\u0011\u0087\u000eC\u00f0\u000e\u001dhwS\u00c8\u0019\u00c1- Qr\u001f,\u00a3\u00df\u00aa\u0000\u00a2\u0016\u008e\u00c4\u0019\u00a3is\u0013/\u00e4\u00ba\u009b\u00ca\u0099\u00a8R\u00d3\u00e3n:M\u00b8\u00c4\u0018\u00a6\u00bcr;\u00d99\f\u00d7\u00dd\u001d*\u00b3\u00be\u0018q\u00c0\u00ce\u009b,\u001c\u00afpZ\u00b6(;\u00c4\u00a4\u00e0\u00b9~\u00c1\u00eciW\u007f\u0014\u0080x\u0095\\\u009d\u00fcQ\u0082\u0085\u00a4\u00c9Lw&)H\u0001\u00c6@\u009f\u001d\u00c0\u0010\u0098\u0002\u00ddM\u00a1\u0018\u00df4/+\u00e7\u0093\u0091\u00fa/_\u0006\u00af\u00dfNS\u00c1\u00a6y;\u00d29A\u00b1\u00b48\u00b0\u00b3\u00d1\u0001\u00f4\u00c4(\nV\u0019\u00b6lw\u00df\u00d5\u00b3\u00e2UG\u0094\u00faF\u00a4d-2U\u00aao\u0002$(\u00e3i+\u00cf\u0005Ya\u0086\u00ec\u0017\u0089\u00b6\u00c7\u00b3\u00e8\u0000\u00c1\u00c6\u0092\u0082UCQe(\u00bfr\u00af>{So\u0087\u001b\u00a2,\u00cd\u000f\u0082\u008ax\u00ac\u0084\u001ed\u009bn&\u001b\u00f2_<!\u001b\u001d{\\\u001f]\u0092\u00e7a\u00dc\n\u0088\u0010\u0098\u00db\u00aa\u00ec\u00f3\u00e57\u00ae!\u008eS^X\u0097\u0098)\u0018\u0010e\u0016\u001e>\u00cc\u00c6\"%\u00aa\u0002^\u00df@\u00b87D>i\u00e2\u00f0\u00e1\u00bb5\u0010S\u0084P\u00d1\u009e\u00e9\u00cf\u0001\u00b0=\u0096-\u00ea\u0015&\u00ab\u0010\u00d3h\u00cf\u001f\u00fa@\t)#\u00f8\u008a\u00aa\u0097!UU TpsSync\u00ee+J\u00c2}\u00e7>\u00d6B\u0097n0\u0082~\u00a0Ch0\u008c\u00d3z\u00aa\tORQ#(E.".length();
                        var14_12 = 24;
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
                            var18_8[var16_9++] = Speed.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            var15_10 = "l]\b\u00ce\\\u008bj\u0019\u00b81\u0097Qd7V\u0014C\u0000\u0082\u0006\u00bd@\u00fa\u00d2\u00e7\u00bav\u0096\u0016\u00a0g\u00f6\u00ad8\u00e2\u0004\u0088&pd\u0018\u00b6T\u0007\u0000\u00bf7\u00d3\u00c6\u00e8\u008eX\u00d9\u0003R@\u00f7\u0091\t\u00e7ixf\u00aa\u008e";
                            var17_11 = "l]\b\u00ce\\\u008bj\u0019\u00b81\u0097Qd7V\u0014C\u0000\u0082\u0006\u00bd@\u00fa\u00d2\u00e7\u00bav\u0096\u0016\u00a0g\u00f6\u00ad8\u00e2\u0004\u0088&pd\u0018\u00b6T\u0007\u0000\u00bf7\u00d3\u00c6\u00e8\u008eX\u00d9\u0003R@\u00f7\u0091\t\u00e7ixf\u00aa\u008e".length();
                            var14_12 = 40;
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
                            var18_8[var16_9++] = Speed.b(var19_14).intern();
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
                Speed.k = var18_8;
                Speed.l = new String[45];
                Speed.u = new HashMap<K, V>(13);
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
                var6_17 = new long[25];
                var3_18 = 0;
                var4_19 = "mN:\u00ed^Q!\u00c8\u00aa]\u0080@\u009e\u00cc\u00aa\u00caZ\u00e4\u00f8\u00e3\u0000\u0087\u00fd\u00b8>\u00007\u009d\u0082p\u0096\u00efV\u0087\\\u00c0]\u0099[\u00b0Sg\u00a1\u00a5d+T\u0000\u00d9\u0093^\u00dd\u00dd\u0091\u0003P{\u00bfd\u00a7\u00ce\u008e&\u0087\u00ea\u00b7\u00c7\u0010\u00ba\u00ea?\u0082\u00d4\u00f8\u0013\u0002|\u00d5[\u00a4\u00b5\u0005\u00b8\u00a8d`%\u00a3\u0089J4s\u00e6\u00e0\\\u00ef\u00a4M\u00f1D^6\u00d8:\u0007\u00cf\u001d5?_\u0002NN\u0096\u0012\u00f5\u009c~\u00dbH\u00ea\u00e8.\u00ed-\u00e1R\u00bd\u0082\u00d7Z}\u00b0\u008f\u009a:\u00d3\u0013\u0087\u008e\u00eb\u00fcB)R:\u00a4\u00e7\u0002\u00d4-]\u00fe\u00f8\u00dd\u00ffd\u00c84:\u0098\u00dd\u00a5m\u00e9\u0091\u00ec\u00ec\u00a7\b\u00ba\u0013\u00e9\u00c1}\u008a\u0086\u00ac\u00e0\u0012Qr\u00b1\u001b";
                var5_20 = "mN:\u00ed^Q!\u00c8\u00aa]\u0080@\u009e\u00cc\u00aa\u00caZ\u00e4\u00f8\u00e3\u0000\u0087\u00fd\u00b8>\u00007\u009d\u0082p\u0096\u00efV\u0087\\\u00c0]\u0099[\u00b0Sg\u00a1\u00a5d+T\u0000\u00d9\u0093^\u00dd\u00dd\u0091\u0003P{\u00bfd\u00a7\u00ce\u008e&\u0087\u00ea\u00b7\u00c7\u0010\u00ba\u00ea?\u0082\u00d4\u00f8\u0013\u0002|\u00d5[\u00a4\u00b5\u0005\u00b8\u00a8d`%\u00a3\u0089J4s\u00e6\u00e0\\\u00ef\u00a4M\u00f1D^6\u00d8:\u0007\u00cf\u001d5?_\u0002NN\u0096\u0012\u00f5\u009c~\u00dbH\u00ea\u00e8.\u00ed-\u00e1R\u00bd\u0082\u00d7Z}\u00b0\u008f\u009a:\u00d3\u0013\u0087\u008e\u00eb\u00fcB)R:\u00a4\u00e7\u0002\u00d4-]\u00fe\u00f8\u00dd\u00ffd\u00c84:\u0098\u00dd\u00a5m\u00e9\u0091\u00ec\u00ec\u00a7\b\u00ba\u0013\u00e9\u00c1}\u008a\u0086\u00ac\u00e0\u0012Qr\u00b1\u001b".length();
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
                    var4_19 = "\u00f8\u00b0\u00b2\u0081h\u0091\u00ff2B\u00e4M\u0015\u0018>&i";
                    var5_20 = "\u00f8\u00b0\u00b2\u0081h\u0091\u00ff2B\u00e4M\u0015\u0018>&i".length();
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
        Speed.s = var6_17;
        Speed.t = new Integer[25];
        4990385772822257608L ^ var20;
        var32_25 = new KProperty[13];
        5213219371340095417L ^ var20;
        6170675856985875246L ^ var20;
        var32_25[0] = Reflection.property1(new PropertyReference1Impl(Speed.class, "mode", "getMode()Lsu/catlean/EnumHolder63;", 0));
        7654898497985296528L ^ var20;
        7506364396538254495L ^ var20;
        var32_25[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Speed.class, "useTimer", "getUseTimer()Z", 0));
        5465187132040876538L ^ var20;
        8441724103228942581L ^ var20;
        var32_25[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Speed.class, "pauseInLiquids", "getPauseInLiquids()Z", 0));
        2147417391359047867L ^ var20;
        6377380576808639409L ^ var20;
        var32_25[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Speed.class, "pauseWhileSneaking", "getPauseWhileSneaking()Z", 0));
        7266936241492922064L ^ var20;
        2315847090049588684L ^ var20;
        var32_25[4] = Reflection.property1(new PropertyReference1Impl(Speed.class, "fireWorkSlot", "getFireWorkSlot()I", 0));
        4120468144107964029L ^ var20;
        2548832931333226066L ^ var20;
        var32_25[5] = Reflection.property1(new PropertyReference1Impl(Speed.class, "delay", "getDelay()I", 0));
        8849025000899385418L ^ var20;
        8951740302712921356L ^ var20;
        3798290191941020374L ^ var20;
        var32_25[6] = Reflection.property1(new PropertyReference1Impl(Speed.class, "armorStands", "getArmorStands()Z", 0));
        8596602329973341384L ^ var20;
        3214421871639682350L ^ var20;
        5494198947925968689L ^ var20;
        var32_25[7] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Speed.class, "distance", "getDistance()F", 0));
        5720281816224322238L ^ var20;
        5359076824221699011L ^ var20;
        1210766610654036569L ^ var20;
        var32_25[8] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Speed.class, "speed", "getSpeed()F", 0));
        4309723269324965972L ^ var20;
        1043176224891685570L ^ var20;
        5282812014640569027L ^ var20;
        var32_25[9] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Speed.class, "groundSpeed", "getGroundSpeed()F", 0));
        6888947222841907253L ^ var20;
        2465645136005421793L ^ var20;
        3459625405907951432L ^ var20;
        var32_25[10] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Speed.class, "boostAngle", "getBoostAngle()Lsu/catlean/EnumHolder94;", 0));
        8646254401139080807L ^ var20;
        6246207341148381189L ^ var20;
        3053116880825048849L ^ var20;
        var32_25[11] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Speed.class, "predictTicks", "getPredictTicks()F", 0));
        6400785954086454542L ^ var20;
        3960150317798594288L ^ var20;
        1758164829740783069L ^ var20;
        var32_25[12] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Speed.class, "rollBackTicks", "getRollBackTicks()I", 0));
        Speed.o = var32_25;
        Speed.d = new Speed(var30_5);
        783428244450960710L ^ var20;
        6400785954086454542L ^ var20;
        Speed.W = SettingFactory.M((ModuleApi)Speed.d, "mode", EnumHolder63.NCP, null, null, 12, null, var24_2);
        9052385466978503675L ^ var20;
        Speed.r = SettingFactory.R(Speed.d, "use-timer", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, W(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        1477398587948164115L ^ var20;
        6400785954086454542L ^ var20;
        Speed.c = SettingFactory.R(Speed.d, "pause-in-liquids", false, null, null, 12, var28_4, null);
        4057300203677356648L ^ var20;
        6400785954086454542L ^ var20;
        Speed.b = SettingFactory.R(Speed.d, "pause-while-sneaking", false, null, null, 12, var28_4, null);
        590928860600390770L ^ var20;
        4309723269324965972L ^ var20;
        5720281816224322238L ^ var20;
        Speed.J = SettingFactory.o(Speed.d, "fire-slot", 1, new IntRange(1, 9), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, k(), ()Ljava/lang/Boolean;)(), 8, null);
        3937465809320379900L ^ var20;
        5720281816224322238L ^ var20;
        8087152977315556569L ^ var20;
        5720281816224322238L ^ var20;
        Speed.e = SettingFactory.o(Speed.d, "delay", 8, new IntRange(1, 20), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, h(), ()Ljava/lang/Boolean;)(), 8, null);
        6286245646790439118L ^ var20;
        Speed.x = SettingFactory.R(Speed.d, "armor-stands", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        8176746735306526000L ^ var20;
        5720281816224322238L ^ var20;
        Speed.V = SettingFactory.g(Speed.d, "distance", 1.0f, RangesKt.rangeTo(0.1f, WatermarkWidget.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        5359076824221699011L ^ var20;
        5720281816224322238L ^ var20;
        Speed.A = SettingFactory.g(Speed.d, "speed", 8.0f, RangesKt.rangeTo(0.1f, 10.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Y(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        6070070228429091172L ^ var20;
        5720281816224322238L ^ var20;
        Speed.f = SettingFactory.g(Speed.d, "ground-speed", 8.0f, RangesKt.rangeTo(0.1f, 10.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, S(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        1173234616475872685L ^ var20;
        Speed.Q = SettingFactory.M((ModuleApi)Speed.d, "boost-angle", EnumHolder94.SERVER, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, m(), ()Ljava/lang/Boolean;)(), 4, null, var24_2);
        8888760544723744823L ^ var20;
        5720281816224322238L ^ var20;
        Speed.K = SettingFactory.g(Speed.d, "predict-ticks", 3.0f, RangesKt.rangeTo(0.0f, 10.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        324230113319940028L ^ var20;
        4894109574790399603L ^ var20;
        5720281816224322238L ^ var20;
        Speed.I = SettingFactory.o(Speed.d, "rollback-ticks", 5, new IntRange(0, 30), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, d(), ()Ljava/lang/Boolean;)(), 8, null);
        Speed.q = new ReflectionUtil84();
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2006;
        if (l[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])m.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Speed", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = k[n11].getBytes("ISO-8859-1");
            Speed.l[n11] = Speed.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return l[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Speed.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Speed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x216B;
        if (t[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = s[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])u.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    u.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Speed", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Speed.t[n11] = n12;
        }
        return t[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Speed.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Speed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Speed.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Speed.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

