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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.api.event.events.network.AfterReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.world.WorldUpdateEvent;
import su.catlean.EnumHolder18;
import su.catlean.gofra.Flow;
import su.catlean.Comparator07;
import su.catlean.VN0csc;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.J05z9;
import su.catlean.AutoActionBase;
import su.catlean.PacketUtil02;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil28;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn40;
import su.catlean.LambdaFn41;

public final class LambdaFn16
extends AutoActionBase {
    @NotNull
    public static final LambdaFn16 W;
    static final KProperty[] P;
    @NotNull
    private static final BooleanSetting A;
    @NotNull
    private static final BooleanSetting z;
    @NotNull
    private static final LambdaFn29 y;
    @NotNull
    private static final LambdaFn40 s;
    @NotNull
    private static final LambdaFn41 k;
    @NotNull
    private static final BooleanSetting V;
    private static boolean c;
    @NotNull
    private static ReflectionUtil84 Q;
    @NotNull
    private static ReflectionUtil84 B;
    private static final long e;
    private static final String[] m;
    private static final String[] q;
    private static final Map C;
    private static final long[] K;
    private static final Integer[] Reach;
    private static final Map ClientIdentity;

    private LambdaFn16(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x33137B0A4979L;
        super((String)((Object)LambdaFn16.c("k", (int)22361, (long)(0x3C19266C30A3CC51L ^ l10))), CategoryRegistry.N(), l11, (int)LambdaFn16.f("i", (int)24966, (long)(0x7CA3051095B49A31L ^ l10)), false);
    }

    private final boolean T(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x18C293F6D5AFL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)A.k((short)n11, this, P[0], (short)n12, n13);
    }

    private final boolean m(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ e;
        long l12 = l11 ^ 0x18779575B7ADL;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return (Boolean)z.k((short)n11, this, P[1], (short)n12, n13);
    }

    private final int i(char c10, int n10, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x5BB28FCD369L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)y.k((short)n12, this, P[WatermarkWidget], (short)n13, n14)).intValue();
    }

    private final J05z9 b(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x8A78F752BFFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (J05z9)s.k((short)n10, this, P[3], (short)n11, n12);
    }

    private final void e(long l10, J05z9 kq2) {
        long l11 = (l10 = e ^ l10) ^ 0x488254DEF4C1L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        s.P(this, n10, P[3], (short)n11, kq2, (short)n12);
    }

    private final EnumHolder18 y(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x2E29621EF15L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (EnumHolder18)((Object)k.k((short)n11, this, P[4], (short)n12, n13));
    }

    private final void T(EnumHolder18 bu2, byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ e;
        long l12 = l11 ^ 0x3BEA41FB22E5L;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        k.P(this, n10, P[4], (short)n11, (Object)bu2, (short)n12);
    }

    private final boolean t(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ e;
        long l12 = l11 ^ 0x57D789C7119EL;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return (Boolean)V.k((short)n11, this, P[5], (short)n12, n13);
    }

    private final void c(boolean bl2, long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x363EADDA2BEL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        V.P(this, n10, P[5], (short)n11, bl2, (short)n12);
    }

    @Override
    public void n(long l10) {
        block13: {
            boolean bl2;
            block21: {
                block14: {
                    double d10;
                    double d11;
                    CallSite callSite;
                    long l11;
                    int n10;
                    long l12;
                    long l13;
                    block20: {
                        Object object;
                        block18: {
                            ClosedFloatingPointRange<Double> closedFloatingPointRange;
                            block19: {
                                double d12;
                                BlockPos blockPos;
                                int n11;
                                int n12;
                                int n13;
                                block17: {
                                    Object object2;
                                    block15: {
                                        ClosedFloatingPointRange<Double> closedFloatingPointRange2;
                                        block16: {
                                            long l14 = l10;
                                            long l15 = l14 ^ 0x1C8602BC4524L;
                                            n13 = (int)(l15 >>> 32);
                                            n12 = (int)(l15 << 32 >>> 48);
                                            n11 = (int)(l15 << 48 >>> 48);
                                            l13 = l14 ^ 0x5D8B83D8A190L;
                                            l12 = l14 ^ 0x640572D72E82L;
                                            long l16 = l14 ^ 0x49B31D5ABBAFL;
                                            n10 = (int)(l16 >>> 32);
                                            l11 = l16 << 32 >>> 32;
                                            callSite = ReflectionInterop.a("A", (long)-6710519249744077509L, (long)l10);
                                            try {
                                                if (callSite != null) break block13;
                                                if (this.y(n13, (short)n12, (short)n11) != EnumHolder18.OFF) {
                                                }
                                                break block14;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6707869753621210611L, (long)l10);
                                            }
                                            BlockPos blockPos2 = BlockPos.ofFloored((Position)((Position)this.W(l12, (Entity)Mc.f(l13))));
                                            Intrinsics.checkNotNullExpressionValue(blockPos2, (String)((Object)LambdaFn16.c("k", (int)23610, (long)(0x24E9EBCCF073E63BL ^ l10))));
                                            blockPos = blockPos2;
                                            closedFloatingPointRange2 = RangesKt.rangeTo((double)blockPos.getX() + 0.301, (double)blockPos.getX() + 0.699);
                                            closedFloatingPointRange = RangesKt.rangeTo((double)blockPos.getZ() + 0.301, (double)blockPos.getZ() + 0.699);
                                            try {
                                                try {
                                                    object2 = this.y(n13, (short)n12, (short)n11);
                                                    if (callSite != null) break block15;
                                                    if (object2 != EnumHolder18.DEFAULT) break block16;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6707869753621210611L, (long)l10);
                                                }
                                                d12 = blockPos.toCenterPos().x;
                                                break block17;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6707869753621210611L, (long)l10);
                                            }
                                        }
                                        object2 = RangesKt.coerceIn((Comparable)Double.valueOf(Mc.f(l13).getX()), closedFloatingPointRange2);
                                    }
                                    d12 = ((Number)object2).doubleValue();
                                }
                                d11 = d12;
                                try {
                                    try {
                                        object = this.y(n13, (short)n12, (short)n11);
                                        if (callSite != null) break block18;
                                        if (object != EnumHolder18.DEFAULT) break block19;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6707869753621210611L, (long)l10);
                                    }
                                    d10 = blockPos.toCenterPos().z;
                                    break block20;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6707869753621210611L, (long)l10);
                                }
                            }
                            object = RangesKt.coerceIn((Comparable)Double.valueOf(Mc.f(l13).getZ()), closedFloatingPointRange);
                        }
                        d10 = ((Number)object).doubleValue();
                    }
                    double d13 = d10;
                    try {
                        Mc.f(l13).setPosition(new Vec3d(d11, this.W((long)l12, (Entity)((Entity)Mc.f((long)l13))).y, d13));
                        if (l10 <= 0L) break block13;
                        bl2 = this.t(n10, l11);
                        if (callSite != null) break block21;
                        if (!bl2) break block14;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-6707869753621210611L, (long)l10);
                    }
                    ClientPlayerEntity clientPlayerEntity = Mc.f(l13);
                    boolean bl3 = false;
                    clientPlayerEntity.networkHandler.sendPacket((Packet)new PlayerMoveC2SPacket.Full(d11, clientPlayerEntity.getY(), d13, clientPlayerEntity.getYaw(), clientPlayerEntity.getPitch(), clientPlayerEntity.isOnGround(), clientPlayerEntity.horizontalCollision));
                }
                bl2 = false;
            }
            c = bl2;
        }
    }

    @Flow
    private final void j(TickEvent tickEvent) {
        block13: {
            LambdaFn16 kj2;
            int n10;
            int n11;
            int n12;
            block15: {
                double d10;
                block14: {
                    ClientPlayerEntity clientPlayerEntity;
                    CallSite callSite;
                    int n13;
                    int n14;
                    int n15;
                    long l10;
                    long l11;
                    block12: {
                        long l12 = l11 = e ^ 0x2DF7E42FCF25L;
                        long l13 = l12 ^ 0x76ECDC44E31FL;
                        n12 = (int)(l13 >>> 32);
                        n11 = (int)(l13 << 32 >>> 40);
                        n10 = (int)(l13 << 56 >>> 56);
                        l10 = l12 ^ 0x5CE8DE5C3659L;
                        long l14 = l12 ^ 0x7E7A54A1468AL;
                        int n16 = (int)(l14 >>> 48);
                        int n17 = (int)(l14 << 16 >>> 48);
                        int n18 = (int)(l14 << 32 >>> 32);
                        long l15 = l12 ^ 0x7C55AEFE857L;
                        n15 = (int)(l15 >>> 48);
                        n14 = (int)(l15 << 16 >>> 32);
                        n13 = (int)(l15 << 48 >>> 48);
                        callSite = ReflectionInterop.a("A", (long)3825371551433345778L, (long)l11);
                        try {
                            try {
                                clientPlayerEntity = Mc.H((short)((short)n16), (short)((short)n17), (int)n18).player;
                                if (callSite != null) break block12;
                                if (clientPlayerEntity == null) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3828581525722926532L, (long)l11);
                            }
                            clientPlayerEntity = Mc.f(l10);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3828581525722926532L, (long)l11);
                        }
                    }
                    try {
                        try {
                            try {
                                double d11 = clientPlayerEntity.getY() - (Math.floor(Mc.f((long)l10).lastY) + (double)0.9f);
                                d10 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                                if (callSite != null) break block14;
                                if (d10 <= 0) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3828581525722926532L, (long)l11);
                            }
                            kj2 = this;
                            if (callSite != null) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3828581525722926532L, (long)l11);
                        }
                        d10 = (double)kj2.T((char)n15, n14, (char)n13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)3828581525722926532L, (long)l11);
                    }
                }
                if (d10 == false) break block13;
                kj2 = this;
            }
            kj2.l(n12, n11, (byte)n10);
        }
    }

    @Flow
    private final void L(WorldUpdateEvent worldUpdateEvent) {
        block16: {
            double d10;
            double d11;
            LambdaFn16 kj2;
            AutoActionBase kr2;
            int n10;
            int n11;
            int n12;
            long l10;
            long l11;
            long l12;
            block20: {
                double d12;
                block18: {
                    block19: {
                        boolean bl2;
                        CallSite callSite;
                        block17: {
                            long l13;
                            long l14;
                            block15: {
                                long l15 = l12 = e ^ 0x3ACC053C3CE5L;
                                l11 = l15 ^ 0x4BD33F4FC599L;
                                long l16 = l15 ^ 0x1B27C1E26407L;
                                l10 = l15 ^ 0x4087FD326B49L;
                                long l17 = l15 ^ 0xD8700F61D51L;
                                int n13 = (int)(l17 >>> 48);
                                int n14 = (int)(l17 << 16 >>> 32);
                                int n15 = (int)(l17 << 48 >>> 48);
                                long l18 = l15 ^ 0x64EACF50C9B3L;
                                n12 = (int)(l18 >>> 32);
                                n11 = (int)(l18 << 32 >>> 56);
                                n10 = (int)(l18 << 40 >>> 40);
                                l14 = l15 ^ 0x627EE24CA25DL;
                                l13 = l15 ^ 0x25277B95707BL;
                                long l19 = l15 ^ 0x104BBD7F7995L;
                                int n16 = (int)(l19 >>> 32);
                                long l20 = l19 << 32 >>> 32;
                                callSite = ReflectionInterop.a("A", (long)-4118994774671607502L, (long)l12);
                                try {
                                    try {
                                        bl2 = this.m(n16, l20);
                                        if (callSite != null) break block15;
                                        if (bl2) {
                                        }
                                        break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4115782467107586556L, (long)l12);
                                    }
                                    bl2 = Q.a(l16, this.i((char)n13, n14, n15));
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4115782467107586556L, (long)l12);
                                }
                            }
                            try {
                                try {
                                    if (callSite != null) break block17;
                                    if (!bl2) break block16;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4115782467107586556L, (long)l12);
                                }
                                bl2 = B.C((int)Math.ceil((double)EntityUtil28.h(EntityUtil28.o, null, 1, l14, null) * 1.5), l13);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4115782467107586556L, (long)l12);
                            }
                        }
                        try {
                            try {
                                try {
                                    if (!bl2) break block16;
                                    kr2 = this;
                                    kj2 = this;
                                    d11 = Mc.f(l11).getX();
                                    d12 = Mc.f(l11).getY() - Math.floor(Mc.f(l11).getY());
                                    if (callSite != null) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4115782467107586556L, (long)l12);
                                }
                                if (!(d12 > 0.8)) break block19;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4115782467107586556L, (long)l12);
                            }
                            d10 = Math.floor(Mc.f(l11).getY()) + 1.0;
                            break block20;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-4115782467107586556L, (long)l12);
                        }
                    }
                    d12 = Mc.f(l11).getY();
                }
                d10 = Math.floor(d12);
            }
            BlockPos blockPos = BlockPos.ofFloored((double)d11, (double)d10, (double)Mc.f(l11).getZ());
            Intrinsics.checkNotNullExpressionValue(blockPos, (String)((Object)LambdaFn16.c("k", (int)11053, (long)(0x6150065D733AF53FL ^ l12))));
            AutoActionBase.X(kr2, kj2.C(blockPos, new ArrayList(), l10), true, n12, (byte)n11, n10, false, null, false, (int)LambdaFn16.f("i", (int)18007, (long)(0x43653EF671B5F8E9L ^ l12)), null);
            c = true;
        }
    }

    @Flow(priority=10)
    private final void Q(AfterReceivePacket afterReceivePacket) {
        block22: {
            boolean bl2;
            List list;
            Vec3d vec3d;
            Packet<?> packet;
            int n10;
            int n11;
            int n12;
            long l10;
            long l11;
            long l12;
            long l13;
            block28: {
                block29: {
                    double d10;
                    double d11;
                    LambdaFn16 kj2;
                    CallSite callSite;
                    long l14;
                    block27: {
                        double d12;
                        block25: {
                            block26: {
                                int n13;
                                block24: {
                                    Packet<?> packet2;
                                    block23: {
                                        boolean bl3;
                                        block21: {
                                            long l15 = l13 = e ^ 0x7866F111A93DL;
                                            l12 = l15 ^ 0x979CB625041L;
                                            l11 = l15 ^ 0x9C8743A3DA1L;
                                            l14 = l15 ^ 0x22D091FFE91L;
                                            l10 = l15 ^ 0x1B3F09B71DFL;
                                            long l16 = l15 ^ 0x26403B7D5C6BL;
                                            n12 = (int)(l16 >>> 32);
                                            n11 = (int)(l16 << 32 >>> 56);
                                            n10 = (int)(l16 << 40 >>> 40);
                                            long l17 = l15 ^ 0x52E14952EC4DL;
                                            int n14 = (int)(l17 >>> 32);
                                            long l18 = l17 << 32 >>> 32;
                                            callSite = ReflectionInterop.a("A", (long)5984763533453143274L, (long)l13);
                                            try {
                                                try {
                                                    try {
                                                        bl3 = this.m(n14, l18);
                                                        if (callSite != null) break block21;
                                                        if (!bl3) break block22;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5996981669102939100L, (long)l13);
                                                    }
                                                    packet2 = afterReceivePacket.getPacket();
                                                    if (callSite != null) break block23;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5996981669102939100L, (long)l13);
                                                }
                                                bl3 = packet2 instanceof EntitySpawnS2CPacket;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5996981669102939100L, (long)l13);
                                            }
                                        }
                                        try {
                                            if (!bl3) break block22;
                                            packet2 = afterReceivePacket.getPacket();
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5996981669102939100L, (long)l13);
                                        }
                                    }
                                    packet = packet2;
                                    vec3d = new Vec3d(((EntitySpawnS2CPacket)packet).getX(), ((EntitySpawnS2CPacket)packet).getY(), ((EntitySpawnS2CPacket)packet).getZ());
                                    try {
                                        try {
                                            n13 = Intrinsics.areEqual(((EntitySpawnS2CPacket)packet).getEntityType(), EntityType.END_CRYSTAL);
                                            if (callSite != null) break block24;
                                            if (n13 == 0) break block22;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5996981669102939100L, (long)l13);
                                        }
                                        double d13 = vec3d.squaredDistanceTo(Mc.f(l12).getEyePos()) - 9.0;
                                        n13 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5996981669102939100L, (long)l13);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            if (n13 >= 0) break block22;
                                            kj2 = this;
                                            d11 = Mc.f(l12).getX();
                                            d12 = Mc.f(l12).getY() - Math.floor(Mc.f(l12).getY());
                                            if (callSite != null) break block25;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5996981669102939100L, (long)l13);
                                        }
                                        if (!(d12 > 0.8)) break block26;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5996981669102939100L, (long)l13);
                                    }
                                    d10 = Math.floor(Mc.f(l12).getY()) + 1.0;
                                    break block27;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5996981669102939100L, (long)l13);
                                }
                            }
                            d12 = Mc.f(l12).getY();
                        }
                        d10 = Math.floor(d12);
                    }
                    BlockPos blockPos = BlockPos.ofFloored((double)d11, (double)d10, (double)Mc.f(l12).getZ());
                    Intrinsics.checkNotNullExpressionValue(blockPos, (String)((Object)LambdaFn16.c("k", (int)11053, (long)(0x615044F7871760E7L ^ l13))));
                    list = kj2.C(blockPos, new ArrayList(), l14);
                    try {
                        bl2 = ((Collection)list).isEmpty();
                        if (callSite != null) break block28;
                        if (bl2) break block29;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)5996981669102939100L, (long)l13);
                    }
                    bl2 = true;
                    break block28;
                }
                bl2 = false;
            }
            if (bl2) {
                PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket = PlayerInteractEntityC2SPacket.attack((Entity)((Entity)Mc.f(l12)), (boolean)Mc.f(l12).isSneaking());
                Intrinsics.checkNotNullExpressionValue(playerInteractEntityC2SPacket, (String)((Object)LambdaFn16.c("k", (int)31831, (long)(0x40F7FB5BC008379CL ^ l13))));
                PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket2 = playerInteractEntityC2SPacket;
                PacketUtil02.Q(l11, playerInteractEntityC2SPacket2, ((EntitySpawnS2CPacket)packet).getEntityId());
                VN0csc.G((Packet)playerInteractEntityC2SPacket2, l10);
                VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), l10);
                Iterable iterable = list;
                boolean bl4 = false;
                AutoActionBase.X(this, CollectionsKt.sortedWith(iterable, new Comparator07(vec3d)), true, n12, (byte)n11, n10, false, null, false, (int)LambdaFn16.f("i", (int)26121, (long)(0x74776BFA586D4D6BL ^ l13)), null);
                c = true;
                afterReceivePacket.cancel();
            }
        }
    }

    @Flow
    private final void E(PlayerUpdateEvent playerUpdateEvent) {
        double d10;
        double d11;
        LambdaFn16 kj2;
        AutoActionBase kr2;
        int n10;
        int n11;
        int n12;
        long l10;
        long l11;
        long l12;
        block13: {
            double d12;
            block11: {
                block12: {
                    CallSite callSite;
                    block10: {
                        boolean bl2;
                        block9: {
                            long l13 = l12 = e ^ 0x73D4D7403564L;
                            l11 = l13 ^ 0x2CBED33CC18L;
                            l10 = l13 ^ 0x99F2F4E62C8L;
                            long l14 = l13 ^ 0x2DF21D2CC032L;
                            n12 = (int)(l14 >>> 32);
                            n11 = (int)(l14 << 32 >>> 56);
                            n10 = (int)(l14 << 40 >>> 40);
                            callSite = ReflectionInterop.a("A", (long)-3506284256487919437L, (long)l12);
                            try {
                                bl2 = c;
                                if (callSite != null) break block9;
                                if (!bl2) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3503654550576203899L, (long)l12);
                            }
                            bl2 = false;
                        }
                        c = bl2;
                        return;
                    }
                    try {
                        try {
                            kr2 = this;
                            kj2 = this;
                            d11 = Mc.f(l11).getX();
                            d12 = Mc.f(l11).getY() - Math.floor(Mc.f(l11).getY());
                            if (callSite != null) break block11;
                            if (!(d12 > 0.8)) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3503654550576203899L, (long)l12);
                        }
                        d10 = Math.floor(Mc.f(l11).getY()) + 1.0;
                        break block13;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3503654550576203899L, (long)l12);
                    }
                }
                d12 = Mc.f(l11).getY();
            }
            d10 = Math.floor(d12);
        }
        try {
            BlockPos blockPos = BlockPos.ofFloored((double)d11, (double)d10, (double)Mc.f(l11).getZ());
            Intrinsics.checkNotNullExpressionValue(blockPos, (String)((Object)LambdaFn16.c("k", (int)11053, (long)(0x61504F45A146FCBEL ^ l12))));
            if (AutoActionBase.X(kr2, kj2.C(blockPos, new ArrayList(), l10), false, n12, (byte)n11, n10, false, null, false, (int)LambdaFn16.f("i", (int)24930, (long)(0x7A1D830619815657L ^ l12)), null)) {
                B.a();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3503654550576203899L, (long)l12);
        }
    }

    /*
     * Exception decompiling
     */
    private final List C(BlockPos var1Fixall, List var2_2, long var3_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [23[DOLOOP]], but top level block is 25[WHILELOOP]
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

    @Override
    @NotNull
    protected List W(long l10) {
        long l11 = l10 ^ 0x72D7CA1E8A8EL;
        return this.b(l11).G();
    }

    private static final boolean I() {
        long l10 = e ^ 0x1F5F308736CL;
        long l11 = l10 ^ 0x2B724B4B361CL;
        int n10 = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        return W.m(n10, l12);
    }

    private static final boolean J() {
        boolean bl2;
        long l10 = e ^ 0x167AEF5E9A54L;
        long l11 = l10 ^ 0x26685449879CL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        try {
            bl2 = W.y(n10, (short)n11, (short)n12) != EnumHolder18.OFF;
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)6940294492686112949L, (long)l10);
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
                        LambdaFn16.e = KeyCombiner.a(-2770228041260933932L, 6612744940097739897L, MethodHandles.lookup().lookupClass()).a(113350818842362L);
                        EnumHolder135 = var20 = LambdaFn16.e ^ 31370173273086L;
                        var22Fixall = EnumHolder135 ^ 128472862754542L;
                        Proxy = EnumHolder135 ^ 61339023790434L;
                        var24_2 = (int)(Proxy >>> 48);
                        var25_3 = (int)(Proxy << 16 >>> 32);
                        var26_4 = (int)(Proxy << 48 >>> 48);
                        var27_5 = EnumHolder135 ^ 77817112154465L;
                        var29_6 = EnumHolder135 ^ 107281699917787L;
                        var31_7 = EnumHolder135 ^ 91949049219112L;
                        ShaderManager = EnumHolder135 ^ 9533052205850L;
                        var33_8 = (int)(ShaderManager >>> 32);
                        var34_9 = (int)(ShaderManager << 32 >>> 48);
                        var35_10 = (int)(ShaderManager << 48 >>> 48);
                        LambdaFn16.C = new HashMap<K, V>(13);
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
                        var18_13 = new String[27];
                        var16_14 = 0;
                        var15_15 = "W#\r\u0082\u00ddP\u00cb4h\u00bd\u00d5/\u00a0\u009b?d\u0018m\u00ed\u00cf'Lo\u00a3\u009b\u00bf@uE=n\u009c\u00fa\u0089`\u00eft\u000b\u0094\u0001B N\u008c\u00a1\u001f.\u00de\u00fc\\\u00fd\u00d5x\u00d41\u00e2\u0096Zo\u008cR#\u00cb\u00f3l\u0084p\u0094\u0093\u0013b\u0018\u00b6\u00ea({\u00a2\u0015S$}\u00c8\u00dawD\u00a4\u00a8;\u00ab\u00f4\u00c7\u00ff\u00a8\u008c\u001f\r\u001f4+m\u00c7\u00e7[\u0084\u0085\u0010\u009a\u001d\u00a3Hz\u0006\u00ff\u008f\u0099\u0018\u00ce\u00ab\u00f7\u00179\u0005\u00a0z\u0005HJR\u00f4\u00bc,\u0095\u008e\u0098\u007f\u00e4\u0098\u0011{\u008e(h\u00b5\u00f1\u0095K\u0084U\u0098\u00cc\u00dc\u00f9h\u0091\u00bb\u00e7q\u00edE_\u0080\u00af\u001cJ\r\u00e1\u0087\u000bD<\u000b\u00dbMb>\u00f63\u00f39\u00d5\u001c\u0018\t\u00f3\u00bc\u0096\u00b37\u00e4\b\u00b7\u00ceR\u00aa\u0012T\u0089;\u00cd*|\u00d6\u00b1\u0018\u0089\u001b\u0010Z\u00cc16>\\(0x@b\u00db\u0082}FK \u00aa\u001a\u00ff\u0093\t\u00ae\n\u0017g\u00faF\u009b\u00e5aB>\u00d8i\u00d6\u00f2\u00d9q\u00d4\u00e0\u00bd\u00eb\u0014&\u0003\u0011\u0015\\ \u00c0\u00e5\u0090\u00f0e_\u00b9\u00e6\u008eE\u001eJ+\u0005\u00aa\u00ef\u0017\n\u00ea\u0013\u00ca8U\u00ea\u00bb\u0002\u0085I(\u0014\u00b0c@\u00eb\u009d\u00cdgb&\u00bf\u00c2\u00b5\u009cg\u00c1X\u0006I\u0084W\t#\u00f0\u00c5&Db\u00f0A+$\u000b\u00cb\u00ac<\u00cc\u00c8\u0097\u000fS\u00d9\u009b.\u008f\u007fG}T\u00a3\u009d\u00c3W\u00f8ro?B=\u00d9\u0083\u00b0\u00fe\u00ee \u000b_o ^r|_\u00db.6\u00cb\u00ec\u00a8\u007f\u0016\u00a6\u00c3\u00cej\u0000 \u008f&_BGA+\n\u0095\u00d7\u00fa$\u0011\u00e5 \u00c4~\u00a7\u00f9E\u00b8h\u00aeU\u009dUI+\u00b5lB\u00f1\u00edH\u00fd\\\u00d0%J\u00f0i\u00b3\u00b7=\u00da.b\u0010g\u009bE\u00004\u00b7\u0093\u00c6=\u0092\u00dd\u0097\u009b\u00f0\u007fl \u0004\u00af\u0087S\u0006\u00ebXd\u00a83\u009e\u00a5\u008c\n\u00bc\u00ed^\"!p\u00a6\u00fd\u001f\u0083\u001d\u00c8\u009f\u001f\u0093\u00bd\u00cfs g~\u001f\u009b\u00d2\u00b0\u00b6\u00ee\u007f}\u00da\u00bd6\u00a5\u00c9o\u00ea\u00c6\u00dc\u00ff\u001e\u000e\u008c\u0010l\u00cc+\u00af\u00e63\u009e\u0004\u0018\u00c6j\u00efA\u00a5PBH\u00d8\u008dE\u00fddJ,\u0015\u00fd8'\u0018\u00e1ZM\u0016\u0018\u00d8\u00bc\u00ee6\u00f2'\u00eeM\u00010\u0003\u00af#\u00af\u00901\u00bel\u00a1X\u00d6H\u00c8o8)\u00e7\u00d3F\u00aev\u00d3Am\u0011^\u00afE\u00ce\u00cd\u00b1\u0000\u009bPB\u008crS\u00ef\u00d9P|HVJ\u00e9x\u00d0 \u00d0;\u00c7\u00ad\u00c3\u000e\u00a2\u00a4\u00b8\u00cb\u00de\u00b1\u0007\u0080j@IZ(L\u0084\u00cd\u0010@\u00aae\u00c7\u00c2F\u00d4\u0082N= \u0005\u00bbe\u00e9\u00cb\u0018r\u00d6\u00d4\u00adi\u00f7d6k\u0005\u00aa\u001d8\u00d5Hl\u00b3\u0013\u00c9:x\u00c0\u008f\u00f0\u0018\"\u009f\u00ffFbW+7p\u00a8c\u00baN\u009br\u00db\u0084,]%\u008a]\u008f%\u0010\u00d6\u00e5V\u00fd,\u00dd\u00de/\u00e9\u00b1\u0096\u0017\u00cd\u00e35\u0003(\u00f6\u00b4\u00f6\u00e9\u00cc\u00fb\u00cf\u00fc\u00ca\u00ff\u00b1\u0095g\u0094\u001b+\u00f9\u00c6-\u00c5\u00d12\u00a9\u00d4\u00dc\u00dbi7\u00df\u0092k\u00ac~\u0015\u00d2A'\u00a4\u00f0t \u0003s\u008dY\u00f0\u00ba\u00a8\u00c3\u0017\u00ba\u00e5u\b\u00f8\u00ce\u00ed\u00b1\u00a5\u00d2s\u00ed\u00f7\u00bb]\u00cf\u00f2\u00ce\u00c5;\u0018\u00ae\u0088";
                        var17_16 = "W#\r\u0082\u00ddP\u00cb4h\u00bd\u00d5/\u00a0\u009b?d\u0018m\u00ed\u00cf'Lo\u00a3\u009b\u00bf@uE=n\u009c\u00fa\u0089`\u00eft\u000b\u0094\u0001B N\u008c\u00a1\u001f.\u00de\u00fc\\\u00fd\u00d5x\u00d41\u00e2\u0096Zo\u008cR#\u00cb\u00f3l\u0084p\u0094\u0093\u0013b\u0018\u00b6\u00ea({\u00a2\u0015S$}\u00c8\u00dawD\u00a4\u00a8;\u00ab\u00f4\u00c7\u00ff\u00a8\u008c\u001f\r\u001f4+m\u00c7\u00e7[\u0084\u0085\u0010\u009a\u001d\u00a3Hz\u0006\u00ff\u008f\u0099\u0018\u00ce\u00ab\u00f7\u00179\u0005\u00a0z\u0005HJR\u00f4\u00bc,\u0095\u008e\u0098\u007f\u00e4\u0098\u0011{\u008e(h\u00b5\u00f1\u0095K\u0084U\u0098\u00cc\u00dc\u00f9h\u0091\u00bb\u00e7q\u00edE_\u0080\u00af\u001cJ\r\u00e1\u0087\u000bD<\u000b\u00dbMb>\u00f63\u00f39\u00d5\u001c\u0018\t\u00f3\u00bc\u0096\u00b37\u00e4\b\u00b7\u00ceR\u00aa\u0012T\u0089;\u00cd*|\u00d6\u00b1\u0018\u0089\u001b\u0010Z\u00cc16>\\(0x@b\u00db\u0082}FK \u00aa\u001a\u00ff\u0093\t\u00ae\n\u0017g\u00faF\u009b\u00e5aB>\u00d8i\u00d6\u00f2\u00d9q\u00d4\u00e0\u00bd\u00eb\u0014&\u0003\u0011\u0015\\ \u00c0\u00e5\u0090\u00f0e_\u00b9\u00e6\u008eE\u001eJ+\u0005\u00aa\u00ef\u0017\n\u00ea\u0013\u00ca8U\u00ea\u00bb\u0002\u0085I(\u0014\u00b0c@\u00eb\u009d\u00cdgb&\u00bf\u00c2\u00b5\u009cg\u00c1X\u0006I\u0084W\t#\u00f0\u00c5&Db\u00f0A+$\u000b\u00cb\u00ac<\u00cc\u00c8\u0097\u000fS\u00d9\u009b.\u008f\u007fG}T\u00a3\u009d\u00c3W\u00f8ro?B=\u00d9\u0083\u00b0\u00fe\u00ee \u000b_o ^r|_\u00db.6\u00cb\u00ec\u00a8\u007f\u0016\u00a6\u00c3\u00cej\u0000 \u008f&_BGA+\n\u0095\u00d7\u00fa$\u0011\u00e5 \u00c4~\u00a7\u00f9E\u00b8h\u00aeU\u009dUI+\u00b5lB\u00f1\u00edH\u00fd\\\u00d0%J\u00f0i\u00b3\u00b7=\u00da.b\u0010g\u009bE\u00004\u00b7\u0093\u00c6=\u0092\u00dd\u0097\u009b\u00f0\u007fl \u0004\u00af\u0087S\u0006\u00ebXd\u00a83\u009e\u00a5\u008c\n\u00bc\u00ed^\"!p\u00a6\u00fd\u001f\u0083\u001d\u00c8\u009f\u001f\u0093\u00bd\u00cfs g~\u001f\u009b\u00d2\u00b0\u00b6\u00ee\u007f}\u00da\u00bd6\u00a5\u00c9o\u00ea\u00c6\u00dc\u00ff\u001e\u000e\u008c\u0010l\u00cc+\u00af\u00e63\u009e\u0004\u0018\u00c6j\u00efA\u00a5PBH\u00d8\u008dE\u00fddJ,\u0015\u00fd8'\u0018\u00e1ZM\u0016\u0018\u00d8\u00bc\u00ee6\u00f2'\u00eeM\u00010\u0003\u00af#\u00af\u00901\u00bel\u00a1X\u00d6H\u00c8o8)\u00e7\u00d3F\u00aev\u00d3Am\u0011^\u00afE\u00ce\u00cd\u00b1\u0000\u009bPB\u008crS\u00ef\u00d9P|HVJ\u00e9x\u00d0 \u00d0;\u00c7\u00ad\u00c3\u000e\u00a2\u00a4\u00b8\u00cb\u00de\u00b1\u0007\u0080j@IZ(L\u0084\u00cd\u0010@\u00aae\u00c7\u00c2F\u00d4\u0082N= \u0005\u00bbe\u00e9\u00cb\u0018r\u00d6\u00d4\u00adi\u00f7d6k\u0005\u00aa\u001d8\u00d5Hl\u00b3\u0013\u00c9:x\u00c0\u008f\u00f0\u0018\"\u009f\u00ffFbW+7p\u00a8c\u00baN\u009br\u00db\u0084,]%\u008a]\u008f%\u0010\u00d6\u00e5V\u00fd,\u00dd\u00de/\u00e9\u00b1\u0096\u0017\u00cd\u00e35\u0003(\u00f6\u00b4\u00f6\u00e9\u00cc\u00fb\u00cf\u00fc\u00ca\u00ff\u00b1\u0095g\u0094\u001b+\u00f9\u00c6-\u00c5\u00d12\u00a9\u00d4\u00dc\u00dbi7\u00df\u0092k\u00ac~\u0015\u00d2A'\u00a4\u00f0t \u0003s\u008dY\u00f0\u00ba\u00a8\u00c3\u0017\u00ba\u00e5u\b\u00f8\u00ce\u00ed\u00b1\u00a5\u00d2s\u00ed\u00f7\u00bb]\u00cf\u00f2\u00ce\u00c5;\u0018\u00ae\u0088".length();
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
                            var18_13[var16_14++] = LambdaFn16.c(var19_19).intern();
                            if ((var13_18 += var14_17) < var17_16) {
                                var14_17 = var15_15.charAt(var13_18);
                                ** continue;
                            }
                            var15_15 = "\u00fe\u00d2\u00b6\u0094\u00e0Ti\u0086\u00b0\u00f8O\u00ad\u00ab\u0083\u0014\u001fU\u0011\u00c8I^\u00f8zG\u00e9/\u0093\u00fc\u00a8\u00aaQ&\u0018\u0085\u000f\u0014f\u00f9H\u00bcY\u0081zh!~o\u00d9\u0000T\u00c5\u00b1\u009da\u00f5g\u00ee";
                            var17_16 = "\u00fe\u00d2\u00b6\u0094\u00e0Ti\u0086\u00b0\u00f8O\u00ad\u00ab\u0083\u0014\u001fU\u0011\u00c8I^\u00f8zG\u00e9/\u0093\u00fc\u00a8\u00aaQ&\u0018\u0085\u000f\u0014f\u00f9H\u00bcY\u0081zh!~o\u00d9\u0000T\u00c5\u00b1\u009da\u00f5g\u00ee".length();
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
                            var18_13[var16_14++] = LambdaFn16.c(var19_19).intern();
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
                LambdaFn16.m = var18_13;
                LambdaFn16.q = new String[27];
                LambdaFn16.pb = new HashMap<K, V>(13);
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
                var6_22 = new long[11];
                var3_23 = 0;
                var4_24 = "\u0087\u00ff\u000eWZ\u008eg\u00ed\u0081\u000f\u00edr\u00ec\u00964r2\u00e70\u00b6;\u0013\u008bx\u00e6\u00b5$Y\u00e0y\u00eb,\u00b5G\u00cd\u0088O\u00c3\u00d6\u00c8\u008c\u001c\u0090\u00e5\u0013\u00fb\u00d8\u0007G\u00a1\u00e1\u0091Vz\u00b4\u00ee\u001d\u00d9Is\u00bdz\u0017\u00c8@\u00be\u0002\u00a6Y\u00a9\u0004\u0092";
                var5_25 = "\u0087\u00ff\u000eWZ\u008eg\u00ed\u0081\u000f\u00edr\u00ec\u00964r2\u00e70\u00b6;\u0013\u008bx\u00e6\u00b5$Y\u00e0y\u00eb,\u00b5G\u00cd\u0088O\u00c3\u00d6\u00c8\u008c\u001c\u0090\u00e5\u0013\u00fb\u00d8\u0007G\u00a1\u00e1\u0091Vz\u00b4\u00ee\u001d\u00d9Is\u00bdz\u0017\u00c8@\u00be\u0002\u00a6Y\u00a9\u0004\u0092".length();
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
                    var4_24 = "\u001393\u0082\u000b`\u00f0\u00c5\u001d\"\u001c>\u00fa\u00d3\u00fc/";
                    var5_25 = "\u001393\u0082\u000b`\u00f0\u00c5\u001d\"\u001c>\u00fa\u00d3\u00fc/".length();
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
        LambdaFn16.K = var6_22;
        LambdaFn16.Reach = new Integer[11];
        var36_30 = new KProperty[LambdaFn16.f("i", (int)14348, (long)(5530878957799860648L ^ var20))];
        var36_30[0] = Reflection.property1(new PropertyReference1Impl(LambdaFn16.class, (String)LambdaFn16.c("k", (int)22603, (long)(9122544392468293973L ^ var20)), (String)LambdaFn16.c("k", (int)28690, (long)(6071036770153546008L ^ var20)), 0));
        var36_30[1] = Reflection.property1(new PropertyReference1Impl(LambdaFn16.class, (String)LambdaFn16.c("k", (int)13360, (long)(6221425984940016956L ^ var20)), (String)LambdaFn16.c("k", (int)15079, (long)(6940069769950989288L ^ var20)), 0));
        var36_30[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(LambdaFn16.class, (String)LambdaFn16.c("k", (int)20936, (long)(9152029719382221010L ^ var20)), (String)LambdaFn16.c("k", (int)27808, (long)(4929278564173110716L ^ var20)), 0));
        var36_30[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(LambdaFn16.class, (String)LambdaFn16.c("k", (int)6681, (long)(3422297513889016584L ^ var20)), (String)LambdaFn16.c("k", (int)9187, (long)(5075696477180826338L ^ var20)), 0));
        var36_30[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(LambdaFn16.class, (String)LambdaFn16.c("k", (int)4123, (long)(5614231492318503184L ^ var20)), (String)LambdaFn16.c("k", (int)9974, (long)(8206080404709218287L ^ var20)), 0));
        var36_30[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(LambdaFn16.class, (String)LambdaFn16.c("k", (int)21662, (long)(5146432253463717278L ^ var20)), (String)LambdaFn16.c("k", (int)30038, (long)(4000573961469117528L ^ var20)), 0));
        LambdaFn16.P = var36_30;
        LambdaFn16.W = new LambdaFn16(var27_5);
        LambdaFn16.A = SettingFactory.R(LambdaFn16.W, (String)LambdaFn16.c("k", (int)11711, (long)(4364268141197991096L ^ var20)), true, null, null, (int)LambdaFn16.f("i", (int)16625, (long)(3890785768537624919L ^ var20)), var31_7, null);
        LambdaFn16.z = SettingFactory.R(LambdaFn16.W, (String)LambdaFn16.c("k", (int)3780, (long)(170329507700981721L ^ var20)), true, null, null, (int)LambdaFn16.f("i", (int)25980, (long)(6942634491509585119L ^ var20)), var31_7, null);
        LambdaFn16.y = SettingFactory.o(LambdaFn16.W, (String)LambdaFn16.c("k", (int)141, (long)(3404177295082467720L ^ var20)), 0, new IntRange(0, (int)LambdaFn16.f("i", (int)4264, (long)(290911908871028998L ^ var20))), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, I(), ()Ljava/lang/Boolean;)(), (int)LambdaFn16.f("i", (int)21890, (long)(6115515781207065637L ^ var20)), null);
        v18 = LambdaFn16.W;
        v19 = LambdaFn16.c("k", (int)31399, (long)(8765523835359677345L ^ var20));
        var36_30 = new Block[3];
        Intrinsics.checkNotNullExpressionValue(Blocks.OBSIDIAN, (String)LambdaFn16.c("k", (int)13418, (long)(5413140792602494312L ^ var20)));
        Intrinsics.checkNotNullExpressionValue(Blocks.ENDER_CHEST, (String)LambdaFn16.c("k", (int)31202, (long)(7411755209448573177L ^ var20)));
        Intrinsics.checkNotNullExpressionValue(Blocks.NETHERITE_BLOCK, (String)LambdaFn16.c("k", (int)19620, (long)(8766639796660469159L ^ var20)));
        LambdaFn16.s = SettingFactory.K(v18, var33_8, (String)v19, new J05z9((short)var24_2, var25_3, CollectionsKt.mutableListOf(var36_30), (char)var26_4), null, (short)var34_9, null, (char)var35_10, (int)LambdaFn16.f("i", (int)25980, (long)(6942634491509585119L ^ var20)), null);
        LambdaFn16.k = SettingFactory.M((ModuleApi)LambdaFn16.W, (String)LambdaFn16.c("k", (int)25032, (long)(4308717742673875152L ^ var20)), EnumHolder18.OFF, null, null, (int)LambdaFn16.f("i", (int)25980, (long)(6942634491509585119L ^ var20)), null, var29_6);
        LambdaFn16.V = SettingFactory.R(LambdaFn16.W, (String)LambdaFn16.c("k", (int)2946, (long)(7229297178035894927L ^ var20)), false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), 4, var31_7, null);
        LambdaFn16.Q = new ReflectionUtil84();
        LambdaFn16.B = new ReflectionUtil84();
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String c(byte[] byArray) {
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1983;
        if (q[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])C.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    C.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn16", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = m[n11].getBytes("ISO-8859-1");
            LambdaFn16.q[n11] = LambdaFn16.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return q[n11];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn16.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/LambdaFn16" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x792F;
        if (Reach[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = K[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])ClientIdentity.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ClientIdentity.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn16", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn16.Reach[n11] = n12;
        }
        return Reach[n11];
    }

    private static int f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn16.e(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/LambdaFn16" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn16.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn16.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

