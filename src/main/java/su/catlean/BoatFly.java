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
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MovementType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityAttachS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.VehicleMoveS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.EventPlayerTravel;
import su.catlean.api.event.events.player.ShouldDismountEvent;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder119;
import su.catlean.ReflectionUtil165;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class BoatFly
extends ModuleBase {
    @NotNull
    public static final BoatFly t;
    static final KProperty[] e;
    @NotNull
    private static final LambdaFn41 w;
    @NotNull
    private static final BooleanSetting O;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final BooleanSetting R;
    @NotNull
    private static final BooleanSetting r;
    @NotNull
    private static final LambdaFn33 V;
    @NotNull
    private static final LambdaFn33 P;
    @NotNull
    private static final LambdaFn36 S;
    @NotNull
    private static final LambdaFn33 d;
    @NotNull
    private static final BooleanSetting Q;
    @NotNull
    private static final BooleanSetting k;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final BooleanSetting u;
    @NotNull
    private static final LambdaFn33 B;
    @NotNull
    private static final BooleanSetting y;
    @NotNull
    private static final BooleanSetting l;
    @NotNull
    private static final BooleanSetting N;
    @NotNull
    private static final LambdaFn29 Y;
    @NotNull
    private static final LambdaFn29 i;
    @NotNull
    private static final LambdaFn33 g;
    @NotNull
    private static final ArrayList X;
    private static int T;
    private static int C;
    private static boolean n;
    private static boolean f;
    private static boolean I;
    private static final long m;
    private static final String[] o;
    private static final String[] q;
    private static final Map s;
    private static final long[] v;
    private static final Integer[] x;
    private static final Map z;

    private BoatFly(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x4AF569F61869L;
        long cfr_ignored_0 = 0x620B193D135AA6B7L ^ l10;
        super(l11, "boat-fly", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder119 S(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ m;
        long l12 = l11 ^ 0x39AB6E64488EL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (EnumHolder119)((Object)w.k((short)n10, this, e[0], (short)n11, n12));
    }

    private final boolean e(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x7B463415FAAAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)O.k((short)n10, this, e[1], (short)n11, n12);
    }

    private final boolean I(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x665A275F8848L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)b.k((short)n10, this, e[WatermarkWidget], (short)n11, n12);
    }

    private final boolean T(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x6FF4F6DB8BB1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)R.k((short)n10, this, e[3], (short)n11, n12);
    }

    private final boolean Y(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x630631A36FF6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)r.k((short)n10, this, e[4], (short)n11, n12);
    }

    private final float v(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x47E429E950BAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)V.k((short)n10, this, e[5], (short)n11, n12)).floatValue();
    }

    private final float s(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ m;
        long l11 = l10 ^ 0x6500765C78E1L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)P.k((short)n12, this, e[BoatFly.c("r", (int)5068, (long)(0xDEF113A2FD4635L ^ l10))], (short)n13, n14)).floatValue();
    }

    private final SettingGroup p(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x387413317E9EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0xBDBCE582A950D0BL ^ l10;
        return (SettingGroup)S.k((short)n10, this, e[7], (short)n11, n12);
    }

    private final float R(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x1F3211EBA786L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x49EA580055CB656DL ^ l10;
        return ((Number)d.k((short)n10, this, e[8], (short)n11, n12)).floatValue();
    }

    private final boolean C(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x70A9DC58E902L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Q.k((short)n10, this, e[BoatFly.c("r", (int)903, (long)(0x57977EFF4FBAC7B4L ^ l10))], (short)n11, n12);
    }

    private final boolean y(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x52C58C43798FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)k.k((short)n10, this, e[BoatFly.c("r", (int)6542, (long)(0x70E9CE0AC1C7CD0BL ^ l10))], (short)n11, n12);
    }

    private final boolean U(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0xC3CCF58FB06L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, e[BoatFly.c("r", (int)15495, (long)(0x5B74DE2E63436AB3L ^ l10))], (short)n11, n12);
    }

    private final boolean W(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x665A480A4BF9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)u.k((short)n10, this, e[BoatFly.c("r", (int)32382, (long)(0x7D662D0BEC5E1897L ^ l10))], (short)n11, n12);
    }

    private final float H(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x26796D56B741L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x1B95C90BC4710A35L ^ l10;
        return ((Number)B.k((short)n10, this, e[13], (short)n11, n12)).floatValue();
    }

    private final boolean K(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x29974C440FBL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x30D58748AF845BAL ^ l10;
        return (Boolean)y.k((short)n10, this, e[14], (short)n11, n12);
    }

    private final boolean c(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x7C9C45858AF6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)l.k((short)n10, this, e[BoatFly.c("r", (int)11362, (long)(0x355EB8F416C20B9AL ^ l10))], (short)n11, n12);
    }

    private final boolean k(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x24E0D0E6B1F6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)N.k((short)n10, this, e[BoatFly.c("r", (int)32705, (long)(0x7793B9719FCD6334L ^ l10))], (short)n11, n12);
    }

    private final int t(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0xF2F4CE6476BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)Y.k((short)n10, this, e[BoatFly.c("r", (int)2611, (long)(0x4A659115B964605FL ^ l10))], (short)n11, n12)).intValue();
    }

    private final int w(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x5CA5B05DD261L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x4AD43D129062CBAL ^ l10;
        return ((Number)i.k((short)n10, this, e[18], (short)n11, n12)).intValue();
    }

    private final float P(long l10) {
        long l11 = (l10 = m ^ l10) ^ 0x57C401D9731BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x161CA868D9C39EB5L ^ l10;
        return ((Number)g.k((short)n10, this, e[19], (short)n11, n12)).floatValue();
    }

    @Override
    public void n(long l10) {
        block17: {
            BoatFly k82;
            long l11;
            block16: {
                CallSite callSite;
                long l12;
                block15: {
                    block13: {
                        long l13 = l10;
                        long l14 = l13 ^ 0x778F81C074D6L;
                        int n10 = (int)(l14 >>> 32);
                        int n11 = (int)(l14 << 32 >>> 40);
                        int n12 = (int)(l14 << 56 >>> 56);
                        l11 = l13 ^ 0x6DEC5F169AD9L;
                        l12 = l13 ^ 0xD27C9FF97FFL;
                        long l15 = l13 ^ 0x7F190925D143L;
                        int n13 = (int)(l15 >>> 48);
                        int n14 = (int)(l15 << 16 >>> 48);
                        int n15 = (int)(l15 << 32 >>> 32);
                        callSite = ReflectionInterop.a("A", (long)-6738335810326234957L, (long)l10);
                        try {
                            block14: {
                                try {
                                    try {
                                        if (callSite != null) break block13;
                                        if (Mc.H((short)((short)n13), (short)((short)n14), (int)n15).world == null) break block14;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (l10 < 0L || Mc.H((short)((short)n13), (short)((short)n14), (int)n15).player != null) break block15;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            this.l(n10, n11, (byte)n12);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    return;
                }
                try {
                    try {
                        k82 = this;
                        if (callSite != null) break block16;
                        if (!k82.T(l12)) break block17;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    k82 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            k82.j(l11);
        }
        try {
            if (l10 > 0L && ReflectionInterop.a("A", (long)-6751506765941201113L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[4], (long)-6751617376976912229L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Override
    public void a(long l10) {
        CallSite callSite;
        long l11;
        block19: {
            block20: {
                Entity entity;
                BoatFly k82;
                int n10;
                long l12;
                block18: {
                    boolean bl2;
                    block16: {
                        long l13;
                        block17: {
                            long l14 = l10;
                            l13 = l14 ^ 0x4AEE2D347FCEL;
                            l11 = l14 ^ 0xEF0A5DD38BAL;
                            long l15 = l14 ^ 0x2C622F204869L;
                            int n11 = (int)(l15 >>> 48);
                            int n12 = (int)(l15 << 16 >>> 48);
                            int n13 = (int)(l15 << 32 >>> 32);
                            long l16 = l14 ^ 0x8037745CDEAL;
                            l12 = l16 >>> 8;
                            n10 = (int)(l16 << 56 >>> 56);
                            CallSite callSite2 = ReflectionInterop.a("A", (long)4275829415754097049L, (long)l10);
                            X.clear();
                            callSite = callSite2;
                            try {
                                try {
                                    bl2 = false;
                                    if (callSite != null) break block16;
                                    n = bl2;
                                    if (l10 < 0L || Mc.H((short)((short)n11), (short)((short)n12), (int)n13).player != null) break block17;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                return;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            k82 = this;
                            if (l10 <= 0L || callSite != null) break block18;
                            bl2 = k82.e(l13);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    if (!bl2) break block19;
                    k82 = this;
                }
                try {
                    if (k82.S(l12, (byte)n10) != EnumHolder119.Motion) break block19;
                    entity = Mc.f(l11).getControllingVehicle();
                    if (entity == null) break block20;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Entity entity2 = entity;
                boolean bl3 = false;
                entity2.noClip = false;
            }
            Mc.f((long)l11).noClip = false;
        }
        try {
            if (l10 > 0L) {
                Entity entity = Mc.f(l11).getControllingVehicle();
                if (entity != null) {
                    entity.setNoGravity(false);
                }
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        try {
            Mc.f(l11).setNoGravity(false);
            if (l10 > 0L && callSite != null) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)4295576812387104807L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final float V(long l10) {
        float f10;
        boolean bl2;
        long l11;
        block4: {
            block5: {
                l11 = (l10 = m ^ l10) ^ 0x14DEA9984B7CL;
                CallSite callSite = ReflectionInterop.a("A", (long)4760251191447722176L, (long)l10);
                try {
                    bl2 = I;
                    if (callSite != null) break block4;
                    if (bl2) break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block4;
            }
            bl2 = false;
        }
        try {
            I = bl2;
            f10 = I ? this.H(l11) : -this.H(l11);
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return f10;
    }

    private final void L(long l10, VehicleMoveC2SPacket vehicleMoveC2SPacket) {
        long l11 = (l10 = m ^ l10) ^ 0xE81EB803057L;
        X.add(vehicleMoveC2SPacket);
        VN0csc.G((Packet)vehicleMoveC2SPacket, l11);
    }

    private final void K(Entity entity, long l10) {
        long l11 = l10 = m ^ l10;
        long l12 = l11 ^ 0x3FE71ABAE96EL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x25C7730AF01BL;
        long l14 = l11 ^ 0x6672393023C9L;
        BlockPos blockPos = null;
        CallSite callSite = ReflectionInterop.a("A", (long)-5821011097635588616L, (long)l10);
        BlockPos blockPos2 = BlockPos.ofFloored((Position)((Position)this.W(l14, entity)));
        Intrinsics.checkNotNullExpressionValue(blockPos2, (String)((Object)BoatFly.b("e", (int)24445, (long)(0x576C5F1546F9872CL ^ l10))));
        blockPos = blockPos2;
        CallSite callSite2 = BoatFly.c("r", (int)10638, (long)(0x7BD1A82B9D2E5891L ^ l10));
        int n13 = 0;
        CallSite callSite3 = callSite;
        while (n13 < callSite2) {
            block9: {
                block10: {
                    block7: {
                        int n14 = n13++;
                        boolean bl2 = false;
                        try {
                            block8: {
                                try {
                                    try {
                                        if (callSite3 != null) break block7;
                                        if (!Mc.i((char)n10, n11, (short)n12).getBlockState(blockPos).isReplaceable()) break block8;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (l10 <= 0L) break block9;
                                    if (Mc.i((char)n10, n11, (short)n12).getBlockState(blockPos).getBlock() != Blocks.WATER) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            entity.setPosition(entity.getX(), (double)(blockPos.getY() + 1), entity.getZ());
                            VehicleMoveC2SPacket vehicleMoveC2SPacket = VehicleMoveC2SPacket.fromVehicle((Entity)entity);
                            Intrinsics.checkNotNullExpressionValue(vehicleMoveC2SPacket, (String)((Object)BoatFly.b("e", (int)3854, (long)(0x50B94252AFBA5778L ^ l10))));
                            t.L(l13, vehicleMoveC2SPacket);
                            entity.setPosition(entity.getX(), entity.getY(), entity.getZ());
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(blockPos.down(), (String)((Object)BoatFly.b("e", (int)27240, (long)(0x7F9366A6CBCFB20DL ^ l10))));
            }
            if (callSite3 == null) continue;
        }
    }

    private final void j(long l10) {
        long l11 = l10 = m ^ l10;
        long l12 = l11 ^ 0x2C0C650733F5L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x4C17B7827640L;
        long l14 = l11 ^ 0x44DD8C7B57DEL;
        Iterator iterator2 = Mc.i((char)n10, n11, (short)n12).getEntities().iterator();
        CallSite callSite = ReflectionInterop.a("A", (long)8479309239958843235L, (long)l10);
        while (iterator2.hasNext()) {
            Entity entity;
            block6: {
                int n13;
                Entity entity2;
                block5: {
                    Object t10 = iterator2.next();
                    long cfr_ignoredFixall = 0x7FB4A062004DBE02L ^ l10;
                    Intrinsics.checkNotNullExpressionValue(t10, "next(...)");
                    entity2 = (Entity)t10;
                    try {
                        n13 = entity2 instanceof BoatEntity;
                        if (callSite != null) break block5;
                        if (n13 == 0) continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    try {
                        if (l10 < 0L) break;
                        entity = Mc.f(l13);
                        if (callSite != null) break block6;
                        double d10 = entity.squaredDistanceTo(entity2) - 25.0;
                        n13 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (n13 > 0) continue;
                entity = entity2;
            }
            PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket = PlayerInteractEntityC2SPacket.interact((Entity)entity, (boolean)false, (Hand)Hand.MAIN_HAND);
            long cfr_ignored_2 = 0x394353A1DCBB8C9CL ^ l10;
            Intrinsics.checkNotNullExpressionValue(playerInteractEntityC2SPacket, "createInteractionPacket(...)");
            VN0csc.G((Packet)playerInteractEntityC2SPacket, l14);
            break;
        }
    }

    @Flow
    private final void a(ShouldDismountEvent shouldDismountEvent) {
        long l10 = m ^ 0x43057A8997F8L;
        long l11 = l10 ^ 0x12F3661C0AD3L;
        try {
            if (this.Y(l11)) {
                shouldDismountEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void t(EventPlayerTravel var1Fixall) {
        block127: {
            block128: {
                block125: {
                    block126: {
                        block123: {
                            block124: {
                                block122: {
                                    block120: {
                                        block121: {
                                            block118: {
                                                block117: {
                                                    block119: {
                                                        block115: {
                                                            block116: {
                                                                block113: {
                                                                    block114: {
                                                                        block111: {
                                                                            block112: {
                                                                                block105: {
                                                                                    block110: {
                                                                                        block108: {
                                                                                            block109: {
                                                                                                block106: {
                                                                                                    block107: {
                                                                                                        block104: {
                                                                                                            block97: {
                                                                                                                block98: {
                                                                                                                    block102: {
                                                                                                                        block103: {
                                                                                                                            block99: {
                                                                                                                                block100: {
                                                                                                                                    block101: {
                                                                                                                                        block94: {
                                                                                                                                            block95: {
                                                                                                                                                block96: {
                                                                                                                                                    block91: {
                                                                                                                                                        block93: {
                                                                                                                                                            block92: {
                                                                                                                                                                EnumHolder135 = var2_2 = BoatFly.m ^ 41719174444660L;
                                                                                                                                                                var4_3 = EnumHolder135 ^ 26658016248382L;
                                                                                                                                                                var6_4 = EnumHolder135 ^ 132995197423384L;
                                                                                                                                                                var8_5 = EnumHolder135 ^ 9018295706415L;
                                                                                                                                                                var10_6 = EnumHolder135 ^ 98775693981085L;
                                                                                                                                                                var12_7 = EnumHolder135 ^ 83168249616072L;
                                                                                                                                                                var14_8 = EnumHolder135 ^ 124637987720417L;
                                                                                                                                                                var16_9 = EnumHolder135 ^ 71217746622386L;
                                                                                                                                                                Proxy = EnumHolder135 ^ 51310963461159L;
                                                                                                                                                                var18_10 = Proxy >>> 8;
                                                                                                                                                                var20_11 = (int)(Proxy << 56 >>> 56);
                                                                                                                                                                var21_12 = EnumHolder135 ^ 113973164551595L;
                                                                                                                                                                ShaderManager = EnumHolder135 ^ 125352311012424L;
                                                                                                                                                                var23_13 = (int)(ShaderManager >>> 32);
                                                                                                                                                                var24_14 = (int)(ShaderManager << 32 >>> 56);
                                                                                                                                                                var25_15 = (int)(ShaderManager << 40 >>> 40);
                                                                                                                                                                var26_16 = EnumHolder135 ^ 19618879469157L;
                                                                                                                                                                var28_17 = EnumHolder135 ^ 88946697376787L;
                                                                                                                                                                var30_18 = EnumHolder135 ^ 26589626762178L;
                                                                                                                                                                var32_19 = EnumHolder135 ^ 57043562198367L;
                                                                                                                                                                var34_20 = EnumHolder135 ^ 44363008244087L;
                                                                                                                                                                var36_21 = EnumHolder135 ^ 77987847378135L;
                                                                                                                                                                var38_22 = EnumHolder135 ^ 29950467686319L;
                                                                                                                                                                Internal36 = EnumHolder135 ^ 11869605956004L;
                                                                                                                                                                var40_23 = (int)(Internal36 >>> 48);
                                                                                                                                                                var41_24 = (int)(Internal36 << 16 >>> 48);
                                                                                                                                                                var42_25 = (int)(Internal36 << 32 >>> 32);
                                                                                                                                                                var43_26 = EnumHolder135 ^ 96968023568464L;
                                                                                                                                                                var45_27 = EnumHolder135 ^ 13012445108389L;
                                                                                                                                                                var47_28 = EnumHolder135 ^ 55332162110683L;
                                                                                                                                                                var49_29 = EnumHolder135 ^ 124639509352272L;
                                                                                                                                                                var51_30 = EnumHolder135 ^ 119054777040387L;
                                                                                                                                                                var53_31 = EnumHolder135 ^ 90583719585207L;
                                                                                                                                                                ReflectionUtil156 = EnumHolder135 ^ 81922734999677L;
                                                                                                                                                                var55_32 = (int)(ReflectionUtil156 >>> 32);
                                                                                                                                                                var56_33 = (int)(ReflectionUtil156 << 32 >>> 48);
                                                                                                                                                                var57_34 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                                                                                                                var58_35 = ReflectionInterop.a("A", (long)-388458992693305260L, (long)var2_2);
                                                                                                                                                                try {
                                                                                                                                                                    if (!this.O(var43_26)) {
                                                                                                                                                                        return;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            if (Mc.f(var34_20).getControllingVehicle() != null) break block91;
                                                                                                                                                                            EnumHolder137 = this;
                                                                                                                                                                            if (var58_35 != null) break block92;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                        }
                                                                                                                                                                        if (!EnumHolder137.T(var6_4)) break block93;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NumberFormatException RenderUtil08) {
                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                    }
                                                                                                                                                                    EnumHolder137 = this;
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException ItemUtil10) {
                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            EnumHolder137.j(var4_3);
                                                                                                                                                        }
                                                                                                                                                        return;
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                v10 = this.e(var51_30);
                                                                                                                                                                if (var58_35 != null) break block94;
                                                                                                                                                                if (v10 == 0) break block95;
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v11) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                            if (this.S(var18_10, (byte)var20_11) != EnumHolder119.Motion) break block95;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v12) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        v13 = Mc.f(var34_20).getControllingVehicle();
                                                                                                                                                        if (v13 == null) break block96;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v14) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                    var61_36 = v13;
                                                                                                                                                    var62_38 = false;
                                                                                                                                                    var61_36.noClip = true;
                                                                                                                                                    var61_36.setNoGravity(true);
                                                                                                                                                }
                                                                                                                                                Mc.f((long)var34_20).noClip = true;
                                                                                                                                            }
                                                                                                                                            v10 = BoatFly.f;
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        if (var58_35 != null) break block97;
                                                                                                                                                        if (v10 != 0) break block98;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v15) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                    v16 = Mc.f(var34_20).getControllingVehicle();
                                                                                                                                                    if (v16 == null) break block99;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v17) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                                v18 = this.I(var14_8);
                                                                                                                                                if (var58_35 != null) break block100;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v19) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                            if (v18) break block101;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v20) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                        v18 = true;
                                                                                                                                        break block100;
                                                                                                                                    }
                                                                                                                                    v18 = false;
                                                                                                                                }
                                                                                                                                v16.setNoGravity(v18);
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                v21 = Mc.f(var34_20);
                                                                                                                                v22 = this.I(var14_8);
                                                                                                                                if (var58_35 != null) break block102;
                                                                                                                                if (v22) break block103;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v23) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            v22 = true;
                                                                                                                            break block102;
                                                                                                                        }
                                                                                                                        v22 = false;
                                                                                                                    }
                                                                                                                    v21.setNoGravity(v22);
                                                                                                                }
                                                                                                                v10 = this.k(var32_19);
                                                                                                            }
                                                                                                            try {
                                                                                                                if (var58_35 != null) break block104;
                                                                                                                if (v10 == 0) break block105;
                                                                                                            }
                                                                                                            catch (NumberFormatException v24) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            v10 = BoatFly.T;
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (var58_35 != null) break block106;
                                                                                                                        if (v10 <= this.t(var30_18)) break block107;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v25) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    v10 = (int)BoatFly.n;
                                                                                                                    if (var58_35 != null) break block106;
                                                                                                                }
                                                                                                                catch (NumberFormatException v26) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                if (v10 != 0) break block107;
                                                                                                            }
                                                                                                            catch (NumberFormatException v27) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            BoatFly.T = 0;
                                                                                                            BoatFly.n = true;
                                                                                                            BoatFly.C = this.w(var12_7);
                                                                                                        }
                                                                                                        catch (NumberFormatException v28) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    v10 = BoatFly.C;
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (var58_35 != null) break block108;
                                                                                                                if (v10 <= 0) break block109;
                                                                                                            }
                                                                                                            catch (NumberFormatException v29) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            v10 = (int)BoatFly.n;
                                                                                                            if (var58_35 != null) break block108;
                                                                                                        }
                                                                                                        catch (NumberFormatException v30) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        if (v10 == 0) break block109;
                                                                                                    }
                                                                                                    catch (NumberFormatException v31) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    BoatFly.C += -1;
                                                                                                    return;
                                                                                                }
                                                                                                catch (NumberFormatException v32) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            v10 = BoatFly.C;
                                                                                        }
                                                                                        try {
                                                                                            if (var58_35 != null) break block110;
                                                                                            if (v10 > 0) break block105;
                                                                                        }
                                                                                        catch (NumberFormatException v33) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        v10 = 0;
                                                                                    }
                                                                                    BoatFly.n = v10;
                                                                                }
                                                                                try {
                                                                                    if (Mc.f(var34_20).getControllingVehicle() == null) {
                                                                                        return;
                                                                                    }
                                                                                }
                                                                                catch (NumberFormatException v34) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                var59_39 = v35;
                                                                                try {
                                                                                    cfr_temp_0 = this.P(var16_9) - 1.0f;
                                                                                    v36 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                    if (var58_35 != null) break block111;
                                                                                    if (v36 != false) break block112;
                                                                                }
                                                                                catch (NumberFormatException v37) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v36 = (float)true;
                                                                                break block111;
                                                                            }
                                                                            v36 = (float)false;
                                                                        }
                                                                        try {
                                                                            if (v36 == false) {
                                                                                ReflectionUtil165.E.a(this.P(var16_9));
                                                                            }
                                                                        }
                                                                        catch (NumberFormatException v38) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        var59_39.setYaw(Mc.f(var34_20).getYaw());
                                                                        7421948189123616235L ^ var2_2;
                                                                        var60_40 = MovementEngine.H(MovementEngine.v, this.v(var28_17), false, 0.0f, 0.0f, 0.0f, 30, var47_28, null);
                                                                        var61_37 = var59_39.getX() + var60_40[0];
                                                                        var63_41 = var59_39.getZ() + var60_40[1];
                                                                        var65_42 = var59_39.getY();
                                                                        try {
                                                                            try {
                                                                                v39 = false;
                                                                                if (var58_35 != null) break block113;
                                                                                BoatFly.f = v39;
                                                                                var59_39.setVelocity(var59_39.getVelocity().getX(), (double)(-this.R(var8_5) / 100.0f), var59_39.getVelocity().getZ());
                                                                                if (this.S(var18_10, (byte)var20_11) != EnumHolder119.Motion) break block114;
                                                                            }
                                                                            catch (NumberFormatException v40) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            var59_39.setVelocity(var60_40[0], var59_39.getVelocity().getY(), var60_40[1]);
                                                                        }
                                                                        catch (NumberFormatException v41) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v39 = Mc.H((short)((short)var40_23), (short)((short)var41_24), (int)var42_25).options.jumpKey.isPressed();
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (var58_35 != null) break block115;
                                                                            if (v39) {
                                                                            }
                                                                            ** GOTO lbl351
                                                                        }
                                                                        catch (NumberFormatException v42) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (this.S(var18_10, (byte)var20_11) != EnumHolder119.Motion) break block116;
                                                                    }
                                                                    catch (NumberFormatException v43) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    var59_39.setVelocity(var59_39.getVelocity().getX(), var59_39.getVelocity().getY() + (double)this.s(var23_13, (byte)var24_14, var25_15), var59_39.getVelocity().getZ());
                                                                    if (var58_35 == null) break block117;
                                                                }
                                                                catch (NumberFormatException v44) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            var65_42 += (double)this.s(var23_13, (byte)var24_14, var25_15);
                                                            try {
                                                                if (var58_35 == null) break block117;
lbl351:
                                                                // WatermarkWidget sources

                                                                v39 = Mc.H((short)((short)var40_23), (short)((short)var41_24), (int)var42_25).options.sneakKey.isPressed();
                                                            }
                                                            catch (NumberFormatException v45) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var58_35 != null) break block118;
                                                                    if (!v39) break block117;
                                                                }
                                                                catch (NumberFormatException v46) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (this.S(var18_10, (byte)var20_11) != EnumHolder119.Motion) break block119;
                                                            }
                                                            catch (NumberFormatException v47) {
                                                                throw new NumberFormatException();
                                                            }
                                                            var59_39.setVelocity(var59_39.getVelocity().getX(), var59_39.getVelocity().getY() - (double)this.s(var23_13, (byte)var24_14, var25_15), var59_39.getVelocity().getZ());
                                                            if (var58_35 == null) break block117;
                                                        }
                                                        catch (NumberFormatException v48) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    var65_42 -= (double)this.s(var23_13, (byte)var24_14, var25_15);
                                                }
                                                v39 = MovementEngine.v.Y(var55_32, (short)var56_33, (short)var57_34);
                                            }
                                            try {
                                                try {
                                                    if (var58_35 != null) break block120;
                                                    if (v39) break block121;
                                                }
                                                catch (NumberFormatException v49) {
                                                    throw new NumberFormatException();
                                                }
                                                var59_39.setVelocity(0.0, var59_39.getVelocity().getY(), 0.0);
                                            }
                                            catch (NumberFormatException v50) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            v51 = this;
                                            if (var58_35 != null) break block122;
                                            v39 = v51.U(var38_22);
                                        }
                                        catch (NumberFormatException v52) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        if (v39) {
                                            this.K(var59_39, var45_27);
                                        }
                                    }
                                    catch (NumberFormatException v53) {
                                        throw new NumberFormatException();
                                    }
                                    v51 = this;
                                }
                                try {
                                    try {
                                        if (var58_35 != null) break block123;
                                        if (v51.S(var18_10, (byte)var20_11) != EnumHolder119.Packet) break block124;
                                    }
                                    catch (NumberFormatException v54) {
                                        throw new NumberFormatException();
                                    }
                                    var59_39.setPosition(var61_37, var65_42, var63_41);
                                    v55 = VehicleMoveC2SPacket.fromVehicle((Entity)var59_39);
                                    7692872137742910886L ^ var2_2;
                                    Intrinsics.checkNotNullExpressionValue(v55, "fromEntity(...)");
                                    this.L(var53_31, v55);
                                }
                                catch (NumberFormatException v56) {
                                    throw new NumberFormatException();
                                }
                            }
                            v51 = this;
                        }
                        try {
                            try {
                                v57 = v51.C(var21_12);
                                if (var58_35 != null) break block125;
                                if (v57 == 0) break block126;
                            }
                            catch (NumberFormatException v58) {
                                throw new NumberFormatException();
                            }
                            Mc.r(var36_21).clickSlot(Mc.f((long)var34_20).currentScreenHandler.syncId, 0, 0, SlotActionType.CLONE, (PlayerEntity)Mc.f(var34_20));
                        }
                        catch (NumberFormatException v59) {
                            throw new NumberFormatException();
                        }
                    }
                    v57 = this.W(var49_29);
                }
                try {
                    if (var58_35 != null) break block127;
                    if (v57 == 0) break block128;
                }
                catch (NumberFormatException v60) {
                    throw new NumberFormatException();
                }
                v61 = this.W(var26_16, var59_39).add(0.0, (double)this.V(var10_6), 0.0);
                7132190809392232273L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v61, "add(...)");
                var67_43 = v61;
                var68_44 = var59_39.getYaw();
                var69_45 = var59_39.getPitch();
                var70_46 = this.W(var26_16, var59_39);
                var59_39.setYaw(var59_39.getYaw());
                var59_39.setPitch(var59_39.getPitch());
                var59_39.setPosition(var67_43);
                v62 = VehicleMoveC2SPacket.fromVehicle((Entity)var59_39);
                5816739730693096148L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v62, "fromEntity(...)");
                this.L(var53_31, v62);
                var59_39.setYaw(var68_44);
                var59_39.setPitch(var69_45);
                var59_39.setPosition(var70_46);
            }
            Mc.f(var34_20).move(MovementType.SELF, Mc.f(var34_20).getVelocity());
            var1Fixall.cancel();
            v57 = ++BoatFly.T;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow
    private final void h(ReceivePacket receivePacket) {
        ReceivePacket receivePacket2;
        block49: {
            boolean bl2;
            block47: {
                CallSite callSite;
                block48: {
                    block45: {
                        block46: {
                            block43: {
                                block44: {
                                    block42: {
                                        block40: {
                                            long l10;
                                            block41: {
                                                block39: {
                                                    block38: {
                                                        block36: {
                                                            long l11;
                                                            block37: {
                                                                MinecraftClient minecraftClient;
                                                                int n10;
                                                                int n11;
                                                                int n12;
                                                                block35: {
                                                                    long l12;
                                                                    long l13 = l12 = m ^ 0x4D017E4D970DL;
                                                                    long l14 = l13 ^ 0x6AADED9F0D48L;
                                                                    n12 = (int)(l14 >>> 32);
                                                                    n11 = (int)(l14 << 32 >>> 40);
                                                                    n10 = (int)(l14 << 56 >>> 56);
                                                                    l10 = l13 ^ 0x36D16FEEF26L;
                                                                    l11 = l13 ^ 0x40A9EF87D80EL;
                                                                    long l15 = l13 ^ 0x623B657AA8DDL;
                                                                    int n13 = (int)(l15 >>> 48);
                                                                    int n14 = (int)(l15 << 16 >>> 48);
                                                                    int n15 = (int)(l15 << 32 >>> 32);
                                                                    callSite = ReflectionInterop.a("A", (long)-2602374241606532819L, (long)l12);
                                                                    try {
                                                                        try {
                                                                            minecraftClient = Mc.H((short)n13, (short)n14, n15);
                                                                            if (callSite != null) break block35;
                                                                            if (minecraftClient.world == null) return;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        minecraftClient = Mc.H((short)n13, (short)n14, n15);
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    if (minecraftClient.player == null) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                try {
                                                                    try {
                                                                        bl2 = receivePacket.getPacket() instanceof DisconnectS2CPacket;
                                                                        if (callSite != null) break block36;
                                                                        if (!bl2) break block37;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    this.l(n12, n11, (byte)n10);
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            bl2 = Mc.f(l11).isRiding();
                                                        }
                                                        try {
                                                            if (callSite != null) break block38;
                                                            if (!bl2) return;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        bl2 = f;
                                                    }
                                                    try {
                                                        if (callSite != null) break block39;
                                                        if (bl2) return;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    bl2 = n;
                                                }
                                                try {
                                                    if (callSite != null) break block40;
                                                    if (!bl2) break block41;
                                                    return;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            bl2 = this.c(l10);
                                        }
                                        try {
                                            try {
                                                if (callSite != null) break block42;
                                                if (!bl2) return;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            bl2 = receivePacket.getPacket() instanceof VehicleMoveS2CPacket;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            if (callSite != null) break block43;
                                            if (!bl2) break block44;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        receivePacket.cancel();
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                bl2 = receivePacket.getPacket() instanceof PlayerPositionLookS2CPacket;
                            }
                            try {
                                try {
                                    if (callSite != null) break block45;
                                    if (!bl2) break block46;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                receivePacket.cancel();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        bl2 = receivePacket.getPacket() instanceof EntityS2CPacket;
                    }
                    try {
                        try {
                            if (callSite != null) break block47;
                            if (!bl2) break block48;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        receivePacket.cancel();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    receivePacket2 = receivePacket;
                    if (callSite != null) break block49;
                    bl2 = receivePacket2.getPacket() instanceof EntityAttachS2CPacket;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            if (!bl2) return;
            receivePacket2 = receivePacket;
        }
        receivePacket2.cancel();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void B(SendPacket var1Fixall) {
        block79: {
            block81: {
                block80: {
                    block78: {
                        block76: {
                            block77: {
                                block74: {
                                    block75: {
                                        block73: {
                                            block72: {
                                                block70: {
                                                    block71: {
                                                        block68: {
                                                            block69: {
                                                                block67: {
                                                                    block65: {
                                                                        block64: {
                                                                            block63: {
                                                                                EnumHolder135 = var2_2 = BoatFly.m ^ 669378265917L;
                                                                                var4_3 = EnumHolder135 ^ 89531925159446L;
                                                                                var6_4 = EnumHolder135 ^ 53818154774811L;
                                                                                var8_5 = EnumHolder135 ^ 14513965861950L;
                                                                                Proxy = EnumHolder135 ^ 52371778108653L;
                                                                                var10_6 = (int)(Proxy >>> 48);
                                                                                var11_7 = (int)(Proxy << 16 >>> 48);
                                                                                var12_8 = (int)(Proxy << 32 >>> 32);
                                                                                var13_9 = EnumHolder135 ^ 106302512056431L;
                                                                                ShaderManager = EnumHolder135 ^ 12921834797422L;
                                                                                var15_10 = ShaderManager >>> 8;
                                                                                var17_11 = (int)(ShaderManager << 56 >>> 56);
                                                                                var18_12 = ReflectionInterop.a("A", (long)-8083169747582397155L, (long)var2_2);
                                                                                try {
                                                                                    try {
                                                                                        Internal36 = Mc.H((short)var10_6, (short)var11_7, var12_8);
                                                                                        if (var18_12 != null) break block63;
                                                                                        if (Internal36.world != null) {
                                                                                        }
                                                                                        ** GOTO lbl37
                                                                                    }
                                                                                    catch (NumberFormatException ReflectionUtil156) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    Internal36 = Mc.H((short)var10_6, (short)var11_7, var12_8);
                                                                                }
                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                if (Internal36.player != null) break block64;
lbl37:
                                                                                // WatermarkWidget sources

                                                                                return;
                                                                            }
                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            block66: {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            ReflectionUtil157 = var1Fixall.getPacket() instanceof PlayerMoveC2SPacket.LookAndOnGround;
                                                                                            if (var18_12 != null) break block65;
                                                                                            if (!ReflectionUtil157) break block66;
                                                                                        }
                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        ReflectionUtil157 = this.K(var6_4);
                                                                                        if (var18_12 != null) break block67;
                                                                                    }
                                                                                    catch (NumberFormatException ItemUtil10) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    if (!ReflectionUtil157) {
                                                                                    }
                                                                                    ** GOTO lbl86
                                                                                }
                                                                                catch (NumberFormatException v10) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            ReflectionUtil157 = var1Fixall.getPacket() instanceof PlayerInputC2SPacket;
                                                                        }
                                                                        catch (NumberFormatException v11) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (var18_12 != null) break block68;
                                                                            if (!ReflectionUtil157) break block69;
                                                                        }
                                                                        catch (NumberFormatException v12) {
                                                                            throw new NumberFormatException();
                                                                        }
lbl86:
                                                                        // WatermarkWidget sources

                                                                        ReflectionUtil157 = Mc.f(var8_5).isRiding();
                                                                    }
                                                                    catch (NumberFormatException v13) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        if (var18_12 != null) break block68;
                                                                        if (!ReflectionUtil157) break block69;
                                                                    }
                                                                    catch (NumberFormatException v14) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    var1Fixall.cancel();
                                                                }
                                                                catch (NumberFormatException v15) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            ReflectionUtil157 = BoatFly.f;
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (var18_12 != null) break block70;
                                                                        if (!ReflectionUtil157) break block71;
                                                                    }
                                                                    catch (NumberFormatException v16) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    ReflectionUtil157 = var1Fixall.getPacket() instanceof VehicleMoveC2SPacket;
                                                                    if (var18_12 != null) break block70;
                                                                }
                                                                catch (NumberFormatException v17) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (!ReflectionUtil157) break block71;
                                                            }
                                                            catch (NumberFormatException v18) {
                                                                throw new NumberFormatException();
                                                            }
                                                            var1Fixall.cancel();
                                                        }
                                                        catch (NumberFormatException v19) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    ReflectionUtil157 = var1Fixall.getPacket() instanceof PlayerInputC2SPacket;
                                                }
                                                try {
                                                    try {
                                                        if (var18_12 != null) break block72;
                                                        if (!ReflectionUtil157) break block73;
                                                    }
                                                    catch (NumberFormatException v20) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ReflectionUtil157 = this.Y(var4_3);
                                                }
                                                catch (NumberFormatException v21) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                if (ReflectionUtil157) {
                                                    var1Fixall.cancel();
                                                }
                                            }
                                            catch (NumberFormatException v22) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                if (Mc.f(var8_5).getControllingVehicle() == null) break block74;
                                                v23 = BoatFly.f;
                                                if (var18_12 != null) break block75;
                                            }
                                            catch (NumberFormatException v24) {
                                                throw new NumberFormatException();
                                            }
                                            if (v23) break block74;
                                        }
                                        catch (NumberFormatException v25) {
                                            throw new NumberFormatException();
                                        }
                                        v23 = BoatFly.n;
                                    }
                                    try {
                                        if (var18_12 != null) break block76;
                                        if (!v23) break block77;
                                    }
                                    catch (NumberFormatException v26) {
                                        throw new NumberFormatException();
                                    }
                                }
                                return;
                            }
                            v23 = var1Fixall.getPacket() instanceof VehicleMoveC2SPacket;
                        }
                        try {
                            try {
                                try {
                                    if (var18_12 != null) break block78;
                                    if (!v23) break block79;
                                }
                                catch (NumberFormatException v27) {
                                    throw new NumberFormatException();
                                }
                                v28 = this;
                                if (var18_12 != null) break block80;
                            }
                            catch (NumberFormatException v29) {
                                throw new NumberFormatException();
                            }
                            v23 = v28.y(var13_9);
                        }
                        catch (NumberFormatException v30) {
                            throw new NumberFormatException();
                        }
                    }
                    if (!v23) break block79;
                    v28 = this;
                }
                try {
                    try {
                        try {
                            if (v28.S(var15_10, (byte)var17_11) != EnumHolder119.Packet) break block79;
                            v31 = BoatFly.X.contains(var1Fixall.getPacket());
                            if (var18_12 != null) break block81;
                        }
                        catch (NumberFormatException v32) {
                            throw new NumberFormatException();
                        }
                        if (v31) {
                        }
                        ** GOTO lbl254
                    }
                    catch (NumberFormatException v33) {
                        throw new NumberFormatException();
                    }
                    v31 = BoatFly.X.remove(var1Fixall.getPacket());
                }
                catch (NumberFormatException v34) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (var18_12 == null) break block79;
lbl254:
                // WatermarkWidget sources

                var1Fixall.cancel();
            }
            catch (NumberFormatException v35) {
                throw new NumberFormatException();
            }
        }
    }

    private static final boolean h() {
        long l10 = m ^ 0x534A88FBA222L;
        long l11 = l10 ^ 0x7E0EDC71B06L;
        return t.W(l11);
    }

    private static final boolean A() {
        long l10 = m ^ 0xB4822A1B0C3L;
        long l11 = l10 ^ 0x1D58DF71F3E8L;
        return t.k(l11);
    }

    private static final boolean i() {
        long l10 = m ^ 0x1B38CBBC0FAL;
        long l11 = l10 ^ 0x17A3716B83D1L;
        return t.k(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        BoatFly.m = KeyCombiner.a(5085504653154621469L, 4379146416631839497L, MethodHandles.lookup().lookupClass()).a(256480090665010L);
                        EnumHolder135 = var20 = BoatFly.m ^ 21371524293609L;
                        var22Fixall = EnumHolder135 ^ 16789897748732L;
                        var24_2 = EnumHolder135 ^ 28500532309930L;
                        var26_3 = EnumHolder135 ^ 57869439604101L;
                        var28_4 = EnumHolder135 ^ 20675405351347L;
                        var30_5 = EnumHolder135 ^ 128629146055255L;
                        var32_6 = EnumHolder135 ^ 36280256089664L;
                        Proxy = EnumHolder135 ^ 11102445985702L;
                        var34_7 = Proxy >>> 16;
                        var36_8 = (int)(Proxy << 48 >>> 48);
                        ShaderManager = EnumHolder135 ^ 108028586681652L;
                        var37_9 = (int)(ShaderManager >>> 32);
                        var38_10 = (int)(ShaderManager << 32 >>> 48);
                        var39_11 = (int)(ShaderManager << 48 >>> 48);
                        BoatFly.s = new HashMap<K, V>(13);
                        var11_12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_13 = 1; var12_13 < 8; ++var12_13) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_13] = (byte)(var20 << var12_13 * 8 >>> 56);
                        }
                        var11_12.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_14 = new String[68];
                        var16_15 = 0;
                        var15_16 = "~\u00fb\u001fW\u009f\u001f\u00d0\u0012\u00a0\b\u0081\u000e\u00e8\u00a2\u0005\u007f\u00021\u0017\u0010\u0005\u00a6\u00b4\u00de\u00ed[\u00f5\u00a80\u008dI\u00e6\u0018\u00d0g\u0099#\u00c6/>\u00f1\u0080\u00c6c\u0010\u00cd\u00dd/\u00c4r\u0090\u00c1\u00fe\u0002\u0017\u00dbu\u0010\u00de\u008e\u0093 \u00e5\u00b5\u00e09f\rim\u00c5\u000f]\u0010\u0010\u00ea\u008c\u00e9\u00cc+\u00bd\u00e6h\fNZ\u00deOq\u008aB\u0018TE\u00be#\u0099f[\u00f1!\u00ac\u000b\u001f*gY\\\u00e8\u00ea\u00e9\u001a\u0007Mou (E\u00b7y~\u000b\u00eb\u0088.\u0085b\u00ec\u0082\u00ec\u00adgmg\u00f6\u0007\u00c8\u00fc\u00bd\u0091a\u00cd\u009a\u00c3\u0093\u009a\u0016Q xcch\u00fd%|[n]\u0011T^Sq\u00eb\"5D\u00b8\u00d4Ic\u00f2F\u00b26\u00c4\u0099U\u008a\u001f(x]\u00a7\u0001@M\u0010R/5\u0096b4\u0091\u009d\u00ef)\u000f^\fV37\u00e0\b3\u00c3Zq\u0084\u00a3\u00d0\u00c7\u0001W\u00c9\u0081\u00c6\u00b2\u00f0 \u009e\u00e7L\u00b8QQ\u0014\u0098\u00df\u0084\u00c6\u0085\u008a\f\u00a7\u0086\u00ab/\u00d1@}\u00abQ(\u0089c]\u00c9\u0004X\u0093\u0005 z\u00bb\t\u00deH1\u00f53e['\u00fce\u00d7\u00bb\u00f9\u00a6\u009chq\u008bh\u00ac)%% \u00ad0\u00b0\u00e3\u00a6\u0010\u00fa\u0085\u00a6T\u00c8\n0+X3E\u00aaV\u00c5\u0080X\u0010\u00ddEU\u001fF,Z(\u00e2\u00d7\u00e1\n\u0003\u00e5\u00d9h V\u00b5p\u00caTe\u00f1+\u0094E\u00e0\u00b1\u0088\u0013\u00ad\u00e8`V\u00a8\u0004\u001d\u00d1\u00cc\u00a9\u00bd{\u00b3\f+K\u00b25\u0010\u00ffx\u00fa\u00f2f\u00f0\u0015]\u001c\u00a9\u00c5\u00f5\u00d0\u00fa\u001c|\u0010\u00aeZ\u00bc\u000f\u008b\u0097b\u00ce\fB\u00cb)?:~% Z\u00baR1\u00a3\u0093j%,\u00d7\u00a6\u00a4\u0006#\u00f4k\u000fu\u0002\u000f\u00fep\u00e3\u00bf\u009cXx4N\u00cac \u0018=\u009a\u008c\u00e4\u0018O1,x\u001e;\u009b\u0099\u00ca\u00cdNf\u00ad\u00ad\b\u00a7~\u00ae\u0084\u0010\u0003o\u0089\u00be\u008fgW\u00b4\u0004\u00b7\u008d\u00ddL\u0097:Z(y\u00f6\u009e,\u008f\u00d2\u001967K\u00e8\u00e7U8\u00e6]\\\u00a4mTJ\u0097\u00010\u00e5\u0096q\u00b0\"\u00aa*\u00bf\u00a3+0T\u00cb\u0002\u009cp f\u00ed8\u001f\u00ef6\u00a9\u008ah\u001e5Y\u008b\u00a7\u008aG\u0094\u00c0\u00dd\u001fAV\u0087\u001c\u00afJ\u00f8\u00bdf\u009c/\u0089\u0010:0\u00b5\u00b0z\u0098\u000b\u00a79\u00bc\u00e9\u00de0-\u00d0\u00b8 \u0093^\u00f6\u00f9\u0083\u00c86Ml\u00bd\\\u0096Q\u0007'\u00d2\u00b8*dF\u00db\u00e0!~_\u00c7\u00ae\u00e9?\u0098\u009d\u00df\u0018\u00c5\u000b$XW\u009c\u00f7\u00d7\u00b2\u0006=\u008a\u00a3~\u00ab\u00c4\u00f5\u00a4\u00b4Z\u00ed/\u00be}\u0018\u00fe\u009d\u008e\u00c3,\u00b8\u00a2]\u00d5\u009e\u0003\u00e1\u0007\u00dd\u0099\u00fa|\u000f\u00d0\u00aa\u00c5u\u00df1\u0010\u00d14\u00d2\u008c\u00af\u00da\u0007P\u0091hl+\u00fb\u009e}! S?\u0001p\u000f\u001c\u0086\u0093\u00ca\u00c6\u0080gq8\u0099\u0004X\u0086\u001e'\u00b7\u00b6Lz(\u00c2\u00e8\u008d\u00df\u008a\u00bf\\ \u00e3\u00a0\u001e\u00e7\u00f5\u0011E\u00d3\u00bfc2\u00a2\u00be4$\u0003T\u00d6\u00e9\u00dd\u0092\u0092FJ\u0084r\u0082\u00b7\u00e5\u00e7T\u0012 \u0089D]\u00aeFh]\u00ce\u00dd\u0082\u00f8\u000e\u009e\u0089\u009b\n\u00bb\u0095\u00b4\u00dc.\u0000yEhJ\u00a5\u00ea}}\u00fa\u0095\u0010&\u001d\u00c9\u00be(\u00a0\u00a3\u00ee\u00a5\u00afo\"1Y;\f\u00185\u0005y\u0086\u0000\u00d0\u00d9Y\u0006\u00db\u00b0#\u009c\u00a2@\u0019\u0007\u00e8_\u0098\u0093\u00e2\u00da\u00f38T\u00d8\u00f1;\u00fdO\u0017!\u00baB\u00b3\u0094\u0011)\u00d1\u00faw+_[V\u00f6\u00b1d\u0005\u0097\u00c7\u00ea\u00af\u00b9\u00cb\u00dcb\u00ee\u00cd\u00aaK \u00f1?m\u008c\u00fa <\u001b\u00c3\u00c8\u00bd\u00e8\u0001\u007f\u0097\u001d\u009d\u00e2\u0018\u0084\u00aa\u0098Q\u0081\u0089I\u00c5\u001a\u00c28\u0094H\u00ae|qc\u00c33\u00a9\n.Rz\u0010q!Z\u00f7\u0097\u00e5\\Dm\u00a8\u00f4bX\u0088\u00e3\u0013 D\u00da%\u0015E\u001f%\u00c3z\u00c9s\f\u00e2\u0014\u00adU\u00c7\u00f2\u0001]\u008c\u00ca\u0087\u00f7T\u009dd\u008a\u008d\u0088%s(p \u0011\u00b4\u009d\u0087\u00a42\u00af\u0083\u0086M\u008d\u001cL(\u00f0\u00fek%\u00b1\u0091\u00c8\u0018\u00bb\u00f4b\b\u00d1\u00fcAO\u00a6\u00fa\u0005`\u00a4\u00c1@\u001a \u00e0b\u00d1\u00e3j\u00e0g\u00e9\u0097\NameProtect\u0007\u00c7\u0084\u00e1\u00e6\u009a\u008d\u00e8\u0010\"\u00d3:G\u00ecw0\u009c\u0006<\u00a2\u00b4\u0010\u00c3\u00a9\u00c4\u0093`\u00d0\u00b1J\u00bdE0GH\u0083\u00e6E\u0018\u0017\u00a8\u009d\u00cf=u\u00c4\u00ef\u00af\u00a4n\u00a8\u00d6D\u008b\u0090@U\u0096Cw\u00der\u00d3\u0010r\u00b6h_\u0092L\u00ba7@\u00c4\u00b4w\u00b3]D\u0006\u0010`~\u00c0\u00df\u009e\u00d3\u00ab\u00afRhk\u0085H\u00a58J(9\u0083\u00d1H{\u0081\u0085f\u0087\t\u00b5;\t\u00e3(\u0087\be-\u00b8\u00a5\u00d0lH\u00ac\u0017h\u00ddE\u00eeN3\u00bdm\u0099\u009a\u00b6\u00d2\u00b0e \u0097\u00d1\u0090\u00a3J\u0085\u00f7\u00a1?n-\u0092Z\u00d0\u0011\u00001t\u00dbs\u00d7\u0097Q\u008b\u00f5b%I\u00eeJ\u00ca\u00d1 \u00aa\u00da\u00d1|o\u00c68\u0094\u00bb\b\u00a1\u00a2NG\u00fd([i\u00b3u\u00fb\u00be\u00e2}a{\u00bd\u0014\u0085\u00d255\u0010\ry\u00ca\u00a3y\u0096\u00cb\u0084\u00bdIll$\u00fc\u0019\u0017\u0010LQ\u0001eJ\u00a4\u00ea\u008e\u0002<R6\u0011|\u00a8\u00d68\u008bYw\u00f6\u0017\u00ee\u00cf\u0014g\u00e9z2h\u0000\u0001\u00a0\f\u00b1\u0092\u00e0_\u0081VEW\u007f\u000f\u00a2k\u00c8C\u0017It\u00a3\u00bc\u001aAxu\u0015\u0091\u00b0@\u0004\u00ccXA\u00f0\u00db\u0086y\u00fc\u0092 \u0088\u0018\u00d5\u00ad\u00fb<L\u0096\u0016\u00b6#WatermarkWidget\u00fa\u00b5A\u0004\u00af\u00cd\u00f1\u00bc0\u0002P\u0095\u008a  $\u009au;\u0019\u00a9\u00cf\u009c\u00d4\u0097\u00ed,t-e\u00be\u00b4\u00f4\\\fB\f]s350a$!\u00d3\u00bd\u0010\u00f6_%\u0005\u001ce\u00dd\u0019\u001a\b\u009dR\u0092ED\u00d3\u0018\u00e1w\u00f4\u0090W\u0091\u00a5\u00f1\u0092\u009c\u00b9\u00ed\u00df\u00b7J\u00ecZ\f\n\u0015$&k\u008a\u0010\u0001\u0018Y\u00d1t\u0013\u00d3\u00cfQ\u00e7\u0084\u00d0\u00ab\u00e1\u0084\u00d9 \u009d\u00fa\u0080\u00eeA\u0002(\u0001=\u00d2#\u00cf?\u00e5\u00cd\u008a\u008d\u00b1\u0019\u00e3\u00fbR(\u00f5\u007f!\u00ff\u00a4\u0004\u00a5\u00db\u00d0\u0010\u0091B6]7z\u0006\u009f\u00adC\u0093n\u0098\u00dfu\u00e4 \u00b5\u009d&\u0013-w\u00ba~\u00a45\u00dbs\u0012\u0083\u00e7\u00bfg\u00a4;\u008d\u0098\u00ff\u009f\u0085\u0000(+'\u00cd\u00d5\u00ade\u0018zWgNA\u009dZ\u0083\u00d8+\u00e8H\u00be3K\u00fcAG\u00f0%\u001c\u00f1\u00b3\u00aa\u0018\u00ee\u0087\u008d\u00bb\u00f0\u008d\u00bf\u0099X\u0080\u00b5\u00dd\u00edm\u00ef\u00d5\u00db.\u0098\u009a\u00e8>\u0084\u00b3\u0018F\u001c\u0085$\u0010\u00cd\u00d9\u00b6\u008b7\u00b3\u001f+'%\u00b9\u00e0`\u00dfr\u00db\u0086\u00a8\u00ce \u00c6/}ErZi\u00b5>\n\u00fdF\u00e6\u00a7\u001fx\u00be.\u00e9\u009bz\u00b8(\u00d9\u00c0\u00c8&!$\u00d3/L \u00d6@\u00b7@\u00c5(\u00f63\u00c6\u00ca=145\u00a8\u00ca\u00ff\u0093\u00c7S\u00d5\u00c1\u00cc\u00e0\u0019xGO\u0098h\u00b6\u00d0(\u00c8\u00eb\u00c7\u0005\u0091\u00ba\u007f:\u00c6X\u00c7\u0089bG\u007fyA\u0092VX\u0092\u008bK.VGg\u0000\u0095D\u00aa\u00dc\bY7^\u00c9\b[\u00a1 \\\u00aa\u00d8\u00f0_\u007f\u0006\u009fWF\u00be\u00dc^\u0010j\u00fe\u008e.\u00c5\u00b5x\u00d2\u0086\u00de\u0091\u00da\u00ee\u00e0<<\u00c5\u00b5\u00182\u00fe\u0014\u00e1\u00f0L\u0018\u0018\u00aa\u00fa+bk\u001c\u00af\u00a0\u00e0\u000b(\u00d2\b\u0094\u00b9\u00cb ^\u00da\u00cfX\u008b\u00a6\u0088\u0087XIKE;\u00fc\u00c2\u00b3\u0087#:\u00e8\u0093\u00d9&wW\u00c5\u00e5k\u001a\u00f1/\u00ce\u0018_\u009d\u00f4\u0015]\u00e6H\u00e0\u00ba\u00e8\u00a5\u008d(Iw\u00bb\u00bfM\u00f8\u00bd?\u009d\u00f02(\u0001\u00f7\u00e4C-\u00f19*E\u00e6\u0019\u00edn\u0015\u009c\r\u0087N\u00d52\u00bbm\u00b7*}b\u00d5\u00b4\u0097\u00d2\u0007(\r*\u00887td\u00e8y\u0010t\u000f\u0088\u00ddx\u001a&\u008d\u00daB\u00b9\u0089\u00c0\u009a\u0002,";
                        var17_17 = "~\u00fb\u001fW\u009f\u001f\u00d0\u0012\u00a0\b\u0081\u000e\u00e8\u00a2\u0005\u007f\u00021\u0017\u0010\u0005\u00a6\u00b4\u00de\u00ed[\u00f5\u00a80\u008dI\u00e6\u0018\u00d0g\u0099#\u00c6/>\u00f1\u0080\u00c6c\u0010\u00cd\u00dd/\u00c4r\u0090\u00c1\u00fe\u0002\u0017\u00dbu\u0010\u00de\u008e\u0093 \u00e5\u00b5\u00e09f\rim\u00c5\u000f]\u0010\u0010\u00ea\u008c\u00e9\u00cc+\u00bd\u00e6h\fNZ\u00deOq\u008aB\u0018TE\u00be#\u0099f[\u00f1!\u00ac\u000b\u001f*gY\\\u00e8\u00ea\u00e9\u001a\u0007Mou (E\u00b7y~\u000b\u00eb\u0088.\u0085b\u00ec\u0082\u00ec\u00adgmg\u00f6\u0007\u00c8\u00fc\u00bd\u0091a\u00cd\u009a\u00c3\u0093\u009a\u0016Q xcch\u00fd%|[n]\u0011T^Sq\u00eb\"5D\u00b8\u00d4Ic\u00f2F\u00b26\u00c4\u0099U\u008a\u001f(x]\u00a7\u0001@M\u0010R/5\u0096b4\u0091\u009d\u00ef)\u000f^\fV37\u00e0\b3\u00c3Zq\u0084\u00a3\u00d0\u00c7\u0001W\u00c9\u0081\u00c6\u00b2\u00f0 \u009e\u00e7L\u00b8QQ\u0014\u0098\u00df\u0084\u00c6\u0085\u008a\f\u00a7\u0086\u00ab/\u00d1@}\u00abQ(\u0089c]\u00c9\u0004X\u0093\u0005 z\u00bb\t\u00deH1\u00f53e['\u00fce\u00d7\u00bb\u00f9\u00a6\u009chq\u008bh\u00ac)%% \u00ad0\u00b0\u00e3\u00a6\u0010\u00fa\u0085\u00a6T\u00c8\n0+X3E\u00aaV\u00c5\u0080X\u0010\u00ddEU\u001fF,Z(\u00e2\u00d7\u00e1\n\u0003\u00e5\u00d9h V\u00b5p\u00caTe\u00f1+\u0094E\u00e0\u00b1\u0088\u0013\u00ad\u00e8`V\u00a8\u0004\u001d\u00d1\u00cc\u00a9\u00bd{\u00b3\f+K\u00b25\u0010\u00ffx\u00fa\u00f2f\u00f0\u0015]\u001c\u00a9\u00c5\u00f5\u00d0\u00fa\u001c|\u0010\u00aeZ\u00bc\u000f\u008b\u0097b\u00ce\fB\u00cb)?:~% Z\u00baR1\u00a3\u0093j%,\u00d7\u00a6\u00a4\u0006#\u00f4k\u000fu\u0002\u000f\u00fep\u00e3\u00bf\u009cXx4N\u00cac \u0018=\u009a\u008c\u00e4\u0018O1,x\u001e;\u009b\u0099\u00ca\u00cdNf\u00ad\u00ad\b\u00a7~\u00ae\u0084\u0010\u0003o\u0089\u00be\u008fgW\u00b4\u0004\u00b7\u008d\u00ddL\u0097:Z(y\u00f6\u009e,\u008f\u00d2\u001967K\u00e8\u00e7U8\u00e6]\\\u00a4mTJ\u0097\u00010\u00e5\u0096q\u00b0\"\u00aa*\u00bf\u00a3+0T\u00cb\u0002\u009cp f\u00ed8\u001f\u00ef6\u00a9\u008ah\u001e5Y\u008b\u00a7\u008aG\u0094\u00c0\u00dd\u001fAV\u0087\u001c\u00afJ\u00f8\u00bdf\u009c/\u0089\u0010:0\u00b5\u00b0z\u0098\u000b\u00a79\u00bc\u00e9\u00de0-\u00d0\u00b8 \u0093^\u00f6\u00f9\u0083\u00c86Ml\u00bd\\\u0096Q\u0007'\u00d2\u00b8*dF\u00db\u00e0!~_\u00c7\u00ae\u00e9?\u0098\u009d\u00df\u0018\u00c5\u000b$XW\u009c\u00f7\u00d7\u00b2\u0006=\u008a\u00a3~\u00ab\u00c4\u00f5\u00a4\u00b4Z\u00ed/\u00be}\u0018\u00fe\u009d\u008e\u00c3,\u00b8\u00a2]\u00d5\u009e\u0003\u00e1\u0007\u00dd\u0099\u00fa|\u000f\u00d0\u00aa\u00c5u\u00df1\u0010\u00d14\u00d2\u008c\u00af\u00da\u0007P\u0091hl+\u00fb\u009e}! S?\u0001p\u000f\u001c\u0086\u0093\u00ca\u00c6\u0080gq8\u0099\u0004X\u0086\u001e'\u00b7\u00b6Lz(\u00c2\u00e8\u008d\u00df\u008a\u00bf\\ \u00e3\u00a0\u001e\u00e7\u00f5\u0011E\u00d3\u00bfc2\u00a2\u00be4$\u0003T\u00d6\u00e9\u00dd\u0092\u0092FJ\u0084r\u0082\u00b7\u00e5\u00e7T\u0012 \u0089D]\u00aeFh]\u00ce\u00dd\u0082\u00f8\u000e\u009e\u0089\u009b\n\u00bb\u0095\u00b4\u00dc.\u0000yEhJ\u00a5\u00ea}}\u00fa\u0095\u0010&\u001d\u00c9\u00be(\u00a0\u00a3\u00ee\u00a5\u00afo\"1Y;\f\u00185\u0005y\u0086\u0000\u00d0\u00d9Y\u0006\u00db\u00b0#\u009c\u00a2@\u0019\u0007\u00e8_\u0098\u0093\u00e2\u00da\u00f38T\u00d8\u00f1;\u00fdO\u0017!\u00baB\u00b3\u0094\u0011)\u00d1\u00faw+_[V\u00f6\u00b1d\u0005\u0097\u00c7\u00ea\u00af\u00b9\u00cb\u00dcb\u00ee\u00cd\u00aaK \u00f1?m\u008c\u00fa <\u001b\u00c3\u00c8\u00bd\u00e8\u0001\u007f\u0097\u001d\u009d\u00e2\u0018\u0084\u00aa\u0098Q\u0081\u0089I\u00c5\u001a\u00c28\u0094H\u00ae|qc\u00c33\u00a9\n.Rz\u0010q!Z\u00f7\u0097\u00e5\\Dm\u00a8\u00f4bX\u0088\u00e3\u0013 D\u00da%\u0015E\u001f%\u00c3z\u00c9s\f\u00e2\u0014\u00adU\u00c7\u00f2\u0001]\u008c\u00ca\u0087\u00f7T\u009dd\u008a\u008d\u0088%s(p \u0011\u00b4\u009d\u0087\u00a42\u00af\u0083\u0086M\u008d\u001cL(\u00f0\u00fek%\u00b1\u0091\u00c8\u0018\u00bb\u00f4b\b\u00d1\u00fcAO\u00a6\u00fa\u0005`\u00a4\u00c1@\u001a \u00e0b\u00d1\u00e3j\u00e0g\u00e9\u0097\NameProtect\u0007\u00c7\u0084\u00e1\u00e6\u009a\u008d\u00e8\u0010\"\u00d3:G\u00ecw0\u009c\u0006<\u00a2\u00b4\u0010\u00c3\u00a9\u00c4\u0093`\u00d0\u00b1J\u00bdE0GH\u0083\u00e6E\u0018\u0017\u00a8\u009d\u00cf=u\u00c4\u00ef\u00af\u00a4n\u00a8\u00d6D\u008b\u0090@U\u0096Cw\u00der\u00d3\u0010r\u00b6h_\u0092L\u00ba7@\u00c4\u00b4w\u00b3]D\u0006\u0010`~\u00c0\u00df\u009e\u00d3\u00ab\u00afRhk\u0085H\u00a58J(9\u0083\u00d1H{\u0081\u0085f\u0087\t\u00b5;\t\u00e3(\u0087\be-\u00b8\u00a5\u00d0lH\u00ac\u0017h\u00ddE\u00eeN3\u00bdm\u0099\u009a\u00b6\u00d2\u00b0e \u0097\u00d1\u0090\u00a3J\u0085\u00f7\u00a1?n-\u0092Z\u00d0\u0011\u00001t\u00dbs\u00d7\u0097Q\u008b\u00f5b%I\u00eeJ\u00ca\u00d1 \u00aa\u00da\u00d1|o\u00c68\u0094\u00bb\b\u00a1\u00a2NG\u00fd([i\u00b3u\u00fb\u00be\u00e2}a{\u00bd\u0014\u0085\u00d255\u0010\ry\u00ca\u00a3y\u0096\u00cb\u0084\u00bdIll$\u00fc\u0019\u0017\u0010LQ\u0001eJ\u00a4\u00ea\u008e\u0002<R6\u0011|\u00a8\u00d68\u008bYw\u00f6\u0017\u00ee\u00cf\u0014g\u00e9z2h\u0000\u0001\u00a0\f\u00b1\u0092\u00e0_\u0081VEW\u007f\u000f\u00a2k\u00c8C\u0017It\u00a3\u00bc\u001aAxu\u0015\u0091\u00b0@\u0004\u00ccXA\u00f0\u00db\u0086y\u00fc\u0092 \u0088\u0018\u00d5\u00ad\u00fb<L\u0096\u0016\u00b6#WatermarkWidget\u00fa\u00b5A\u0004\u00af\u00cd\u00f1\u00bc0\u0002P\u0095\u008a  $\u009au;\u0019\u00a9\u00cf\u009c\u00d4\u0097\u00ed,t-e\u00be\u00b4\u00f4\\\fB\f]s350a$!\u00d3\u00bd\u0010\u00f6_%\u0005\u001ce\u00dd\u0019\u001a\b\u009dR\u0092ED\u00d3\u0018\u00e1w\u00f4\u0090W\u0091\u00a5\u00f1\u0092\u009c\u00b9\u00ed\u00df\u00b7J\u00ecZ\f\n\u0015$&k\u008a\u0010\u0001\u0018Y\u00d1t\u0013\u00d3\u00cfQ\u00e7\u0084\u00d0\u00ab\u00e1\u0084\u00d9 \u009d\u00fa\u0080\u00eeA\u0002(\u0001=\u00d2#\u00cf?\u00e5\u00cd\u008a\u008d\u00b1\u0019\u00e3\u00fbR(\u00f5\u007f!\u00ff\u00a4\u0004\u00a5\u00db\u00d0\u0010\u0091B6]7z\u0006\u009f\u00adC\u0093n\u0098\u00dfu\u00e4 \u00b5\u009d&\u0013-w\u00ba~\u00a45\u00dbs\u0012\u0083\u00e7\u00bfg\u00a4;\u008d\u0098\u00ff\u009f\u0085\u0000(+'\u00cd\u00d5\u00ade\u0018zWgNA\u009dZ\u0083\u00d8+\u00e8H\u00be3K\u00fcAG\u00f0%\u001c\u00f1\u00b3\u00aa\u0018\u00ee\u0087\u008d\u00bb\u00f0\u008d\u00bf\u0099X\u0080\u00b5\u00dd\u00edm\u00ef\u00d5\u00db.\u0098\u009a\u00e8>\u0084\u00b3\u0018F\u001c\u0085$\u0010\u00cd\u00d9\u00b6\u008b7\u00b3\u001f+'%\u00b9\u00e0`\u00dfr\u00db\u0086\u00a8\u00ce \u00c6/}ErZi\u00b5>\n\u00fdF\u00e6\u00a7\u001fx\u00be.\u00e9\u009bz\u00b8(\u00d9\u00c0\u00c8&!$\u00d3/L \u00d6@\u00b7@\u00c5(\u00f63\u00c6\u00ca=145\u00a8\u00ca\u00ff\u0093\u00c7S\u00d5\u00c1\u00cc\u00e0\u0019xGO\u0098h\u00b6\u00d0(\u00c8\u00eb\u00c7\u0005\u0091\u00ba\u007f:\u00c6X\u00c7\u0089bG\u007fyA\u0092VX\u0092\u008bK.VGg\u0000\u0095D\u00aa\u00dc\bY7^\u00c9\b[\u00a1 \\\u00aa\u00d8\u00f0_\u007f\u0006\u009fWF\u00be\u00dc^\u0010j\u00fe\u008e.\u00c5\u00b5x\u00d2\u0086\u00de\u0091\u00da\u00ee\u00e0<<\u00c5\u00b5\u00182\u00fe\u0014\u00e1\u00f0L\u0018\u0018\u00aa\u00fa+bk\u001c\u00af\u00a0\u00e0\u000b(\u00d2\b\u0094\u00b9\u00cb ^\u00da\u00cfX\u008b\u00a6\u0088\u0087XIKE;\u00fc\u00c2\u00b3\u0087#:\u00e8\u0093\u00d9&wW\u00c5\u00e5k\u001a\u00f1/\u00ce\u0018_\u009d\u00f4\u0015]\u00e6H\u00e0\u00ba\u00e8\u00a5\u008d(Iw\u00bb\u00bfM\u00f8\u00bd?\u009d\u00f02(\u0001\u00f7\u00e4C-\u00f19*E\u00e6\u0019\u00edn\u0015\u009c\r\u0087N\u00d52\u00bbm\u00b7*}b\u00d5\u00b4\u0097\u00d2\u0007(\r*\u00887td\u00e8y\u0010t\u000f\u0088\u00ddx\u001a&\u008d\u00daB\u00b9\u0089\u00c0\u009a\u0002,".length();
                        var14_18 = 32;
                        var13_19 = -1;
lbl36:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_19;
                            ReflectionUtil157 = var15_16.substring(EnumHolder137, EnumHolder137 + var14_18);
                            RenderUtil08 = -1;
                            break block18;
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_14[var16_15++] = BoatFly.b(var19_20).intern();
                            if ((var13_19 += var14_18) < var17_17) {
                                var14_18 = var15_16.charAt(var13_19);
                                ** continue;
                            }
                            var15_16 = "\u00e0\u00bf\u00a3\u00accY\u00feX\u0012Qu\f\u00c0)\u008a\u00c2\u00858\r&\u00df!Pm0\u009e\u00ea\u00e1g\u0086\u0094C\u008b\u0019\\\u00c0\u00cb\u00ccX\u0085\u00fd<\u00d5\u00909\u00ebs\u00e0\b\u00f1^\u00a1\u00d3\u0080\u0014l\u00f2U\u00cf\u00cc\u0097\u009a\rk\u00c1\u00d8\u0000\u0082\u00de\u00d0\u00b5\fg";
                            var17_17 = "\u00e0\u00bf\u00a3\u00accY\u00feX\u0012Qu\f\u00c0)\u008a\u00c2\u00858\r&\u00df!Pm0\u009e\u00ea\u00e1g\u0086\u0094C\u008b\u0019\\\u00c0\u00cb\u00ccX\u0085\u00fd<\u00d5\u00909\u00ebs\u00e0\b\u00f1^\u00a1\u00d3\u0080\u0014l\u00f2U\u00cf\u00cc\u0097\u009a\rk\u00c1\u00d8\u0000\u0082\u00de\u00d0\u00b5\fg".length();
                            var14_18 = 24;
                            var13_19 = -1;
lbl50:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_19;
                                ReflectionUtil157 = var15_16.substring(ItemUtil10, ItemUtil10 + var14_18);
                                RenderUtil08 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl55:
                        // 1 sources

                        while (true) {
                            var18_14[var16_15++] = BoatFly.b(var19_20).intern();
                            if ((var13_19 += var14_18) < var17_17) {
                                var14_18 = var15_16.charAt(var13_19);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_20 = var11_12.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl67:
                        // 1 sources

                        ** continue;
                    }
                }
                BoatFly.o = var18_14;
                BoatFly.q = new String[68];
                BoatFly.z = new HashMap<K, V>(13);
                var0_21 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var1_22 = 1; var1_22 < 8; ++var1_22) {
                    v12 = v12;
                    v12[var1_22] = (byte)(var20 << var1_22 * 8 >>> 56);
                }
                var0_21.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_23 = new long[35];
                var3_24 = 0;
                var4_25 = "?\u00c4\u00d3\u001d<d)\u001f\u00ba\f^8J\u00a98!P\b\u00fb[\u00c4\u00e5\u008e\u00af\u0095\u0004\u00eb\u008e\u00d9\u001b\u0094%9\u00e8\u00edd\u0002{\u0018ls\u00a9\u00fa\u00deIXw F7;U\u00cc\u00ef\u009c\u00ebc%\u00c5\u0011\u00984W\u00e1Z\u00cd\u0015\u00efy\u0002\u0003q\u00beo\u0017\u00bc\u00c5\u00c0\u0090Hp+\u00c9L\u00b9\u00a9\u00bb\u0092\u0006;\u00d9 \u00b4\u00bc\u000f\u00ed\u00baa]r\u00dad\u001c\u00e2\u00ac\u0015\u00d2\u00b0\u00a7A{\u0001C\u00e4\u00e8\u00d0\u0094\u00ca7\u00f1\u00fc\u0005\u00b4\u00e1\u00ce\u00a0bw' \u009b\"6\u0093X\u0017\u00c7\u00ef(Rz\u00d3t_\u00caH\u0012\u0000\u001aT\u00b3\u00c7\u009fi\u0096\u00db\u00ac\u0011\u00ff+:\u00dc\u00b5\u0086B\u0096\u00d5.\u008a\u0088h\u0082T\u00df\u0087\u00b2<C\u00a8#O\t\u0089+\u0014-\u00c7\u00d6T\u009c>Aura;\u0013R)\u00f5S\u00c0id\u0007\u009d\u00f1Q\u00ed\u0001{\u0007&\u00f9ys\u00ca\u00f2f\u00e8\u0093\r\u0082\u0094\u0095k\u00a1\u00a7\u009c9N\u00ab\u0097>N\u0015\u00bf\u00f1\u0000p\u0080\u00ef\u00b9u\u00d1d?\u00e8\u00b6\u0015v\u0011\u009e,1\u00d8\u00d4\u0080TB\u00f9\u00a2H\u0086\u0085Y";
                var5_26 = "?\u00c4\u00d3\u001d<d)\u001f\u00ba\f^8J\u00a98!P\b\u00fb[\u00c4\u00e5\u008e\u00af\u0095\u0004\u00eb\u008e\u00d9\u001b\u0094%9\u00e8\u00edd\u0002{\u0018ls\u00a9\u00fa\u00deIXw F7;U\u00cc\u00ef\u009c\u00ebc%\u00c5\u0011\u00984W\u00e1Z\u00cd\u0015\u00efy\u0002\u0003q\u00beo\u0017\u00bc\u00c5\u00c0\u0090Hp+\u00c9L\u00b9\u00a9\u00bb\u0092\u0006;\u00d9 \u00b4\u00bc\u000f\u00ed\u00baa]r\u00dad\u001c\u00e2\u00ac\u0015\u00d2\u00b0\u00a7A{\u0001C\u00e4\u00e8\u00d0\u0094\u00ca7\u00f1\u00fc\u0005\u00b4\u00e1\u00ce\u00a0bw' \u009b\"6\u0093X\u0017\u00c7\u00ef(Rz\u00d3t_\u00caH\u0012\u0000\u001aT\u00b3\u00c7\u009fi\u0096\u00db\u00ac\u0011\u00ff+:\u00dc\u00b5\u0086B\u0096\u00d5.\u008a\u0088h\u0082T\u00df\u0087\u00b2<C\u00a8#O\t\u0089+\u0014-\u00c7\u00d6T\u009c>Aura;\u0013R)\u00f5S\u00c0id\u0007\u009d\u00f1Q\u00ed\u0001{\u0007&\u00f9ys\u00ca\u00f2f\u00e8\u0093\r\u0082\u0094\u0095k\u00a1\u00a7\u009c9N\u00ab\u0097>N\u0015\u00bf\u00f1\u0000p\u0080\u00ef\u00b9u\u00d1d?\u00e8\u00b6\u0015v\u0011\u009e,1\u00d8\u00d4\u0080TB\u00f9\u00a2H\u0086\u0085Y".length();
                var2_27 = 0;
                while (true) {
                    var7_28 = var4_25.substring(var2_27, var2_27 += 8).getBytes("ISO-8859-1");
                    v13 = var6_23;
                    v14 = var3_24++;
                    v15 = ((long)var7_28[0] & 255L) << 56 | ((long)var7_28[1] & 255L) << 48 | ((long)var7_28[WatermarkWidget] & 255L) << 40 | ((long)var7_28[3] & 255L) << 32 | ((long)var7_28[4] & 255L) << 24 | ((long)var7_28[5] & 255L) << 16 | ((long)var7_28[6] & 255L) << 8 | (long)var7_28[7] & 255L;
                    v16 = -1;
                    break block20;
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_27 < var5_26) ** continue;
                    var4_25 = "j&\u009a\u0085K\u00ed\u00106\u00d4wl\u00b9\u009f-I;";
                    var5_26 = "j&\u009a\u0085K\u00ed\u00106\u00d4wl\u00b9\u009f-I;".length();
                    var2_27 = 0;
                    while (true) {
                        var7_28 = var4_25.substring(var2_27, var2_27 += 8).getBytes("ISO-8859-1");
                        v13 = var6_23;
                        v14 = var3_24++;
                        v15 = ((long)var7_28[0] & 255L) << 56 | ((long)var7_28[1] & 255L) << 48 | ((long)var7_28[WatermarkWidget] & 255L) << 40 | ((long)var7_28[3] & 255L) << 32 | ((long)var7_28[4] & 255L) << 24 | ((long)var7_28[5] & 255L) << 16 | ((long)var7_28[6] & 255L) << 8 | (long)var7_28[7] & 255L;
                        v16 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl107:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_27 < var5_26) ** continue;
                    break block21;
                    break;
                }
            }
            var8_29 = v15;
            var10_30 = var0_21.doFinal(new byte[]{(byte)(var8_29 >>> 56), (byte)(var8_29 >>> 48), (byte)(var8_29 >>> 40), (byte)(var8_29 >>> 32), (byte)(var8_29 >>> 24), (byte)(var8_29 >>> 16), (byte)(var8_29 >>> 8), (byte)var8_29});
            v17 = ((long)var10_30[0] & 255L) << 56 | ((long)var10_30[1] & 255L) << 48 | ((long)var10_30[WatermarkWidget] & 255L) << 40 | ((long)var10_30[3] & 255L) << 32 | ((long)var10_30[4] & 255L) << 24 | ((long)var10_30[5] & 255L) << 16 | ((long)var10_30[6] & 255L) << 8 | (long)var10_30[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl120:
                // 1 sources

                ** continue;
            }
        }
        BoatFly.v = var6_23;
        BoatFly.x = new Integer[35];
        2500299186100193071L ^ var20;
        var45_31 = new KProperty[20];
        4522690106302242321L ^ var20;
        6393470038761485949L ^ var20;
        var45_31[0] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "mode", "getMode()Lsu/catlean/EnumHolder119;", 0));
        3915007792632262013L ^ var20;
        4122848120152085936L ^ var20;
        var45_31[1] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "phase", "getPhase()Z", 0));
        8749506048244765845L ^ var20;
        8749495008942364351L ^ var20;
        var45_31[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "gravity", "getGravity()Z", 0));
        3207931627347390317L ^ var20;
        28940886405824412L ^ var20;
        var45_31[3] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "automount", "getAutomount()Z", 0));
        1151521465080397189L ^ var20;
        4806911845013409500L ^ var20;
        var45_31[4] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "allowShift", "getAllowShift()Z", 0));
        636136544958121090L ^ var20;
        5885444475741121921L ^ var20;
        var45_31[5] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "speed", "getSpeed()F", 0));
        5527422911533044175L ^ var20;
        2239293418504806761L ^ var20;
        1163586503416364677L ^ var20;
        var45_31[6] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "yspeed", "getYspeed()F", 0));
        5079461214519854554L ^ var20;
        7929280228922354332L ^ var20;
        5949683344390562036L ^ var20;
        var45_31[7] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "advanced", "getAdvanced()Lsu/catlean/SettingGroup;", 0));
        6994725430590878854L ^ var20;
        5049163603291012306L ^ var20;
        8836377752970468674L ^ var20;
        var45_31[8] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "glidespeed", "getGlidespeed()F", 0));
        1964479162739496132L ^ var20;
        1282759390763845168L ^ var20;
        8624603136691149507L ^ var20;
        var45_31[9] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "slotClick", "getSlotClick()Z", 0));
        6923256745864058833L ^ var20;
        9109824929053593520L ^ var20;
        1915116564659708610L ^ var20;
        var45_31[10] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "limit", "getLimit()Z", 0));
        6613487148761393786L ^ var20;
        7995426231332384169L ^ var20;
        8777526863753206033L ^ var20;
        var45_31[11] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "ongroundpacket", "getOngroundpacket()Z", 0));
        5846651420064783116L ^ var20;
        5373793406497381902L ^ var20;
        4939443120184223452L ^ var20;
        var45_31[12] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "spoofpackets", "getSpoofpackets()Z", 0));
        2573703922771612345L ^ var20;
        4805119505311323131L ^ var20;
        1082634232022023119L ^ var20;
        var45_31[13] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "jitter", "getJitter()F", 0));
        3009316532453753931L ^ var20;
        8385069304313278101L ^ var20;
        8334395396497200687L ^ var20;
        var45_31[14] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "cancelrotations", "getCancelrotations()Z", 0));
        4378778810474788614L ^ var20;
        157045732575408577L ^ var20;
        416521753095672566L ^ var20;
        var45_31[15] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "cancel", "getCancel()Z", 0));
        1949401861128457861L ^ var20;
        2814702467228444374L ^ var20;
        1846447205570756686L ^ var20;
        var45_31[16] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "pause", "getPause()Z", 0));
        3180330809893243996L ^ var20;
        821264018654591911L ^ var20;
        1942064527609483914L ^ var20;
        var45_31[17] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "enableticks", "getEnableticks()I", 0));
        3784990867384754481L ^ var20;
        5906826335681064197L ^ var20;
        4937449520007540461L ^ var20;
        var45_31[18] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "waitTicks", "getWaitTicks()I", 0));
        7379346775528623796L ^ var20;
        4157345978028513416L ^ var20;
        4483354598716615516L ^ var20;
        var45_31[19] = Reflection.property1(new PropertyReference1Impl(BoatFly.class, "timer", "getTimer()F", 0));
        BoatFly.e = var45_31;
        BoatFly.t = new BoatFly(var22Fixall);
        270102052435051065L ^ var20;
        5846651420064783116L ^ var20;
        BoatFly.w = SettingFactory.M((ModuleApi)BoatFly.t, "mode", EnumHolder119.Packet, null, null, 12, null, var28_4);
        8278855771180017487L ^ var20;
        5846651420064783116L ^ var20;
        BoatFly.O = SettingFactory.R(BoatFly.t, "phase", false, null, null, 12, var32_6, null);
        4361413322915823514L ^ var20;
        5846651420064783116L ^ var20;
        BoatFly.b = SettingFactory.R(BoatFly.t, "gravity", false, null, null, 12, var32_6, null);
        4736038209023348450L ^ var20;
        5846651420064783116L ^ var20;
        BoatFly.R = SettingFactory.R(BoatFly.t, "auto-mount", true, null, null, 12, var32_6, null);
        8803356595149418949L ^ var20;
        5846651420064783116L ^ var20;
        BoatFly.r = SettingFactory.R(BoatFly.t, "allow-shift", true, null, null, 12, var32_6, null);
        7944500484913334132L ^ var20;
        538666338974419958L ^ var20;
        BoatFly.V = SettingFactory.g(BoatFly.t, "speed", WatermarkWidget.0f, RangesKt.rangeTo(0.0f, 25.0f), null, null, 24, var30_5, null);
        9090226612530201977L ^ var20;
        5642827369892022724L ^ var20;
        BoatFly.P = SettingFactory.g(BoatFly.t, "y-speed", 1.0f, RangesKt.rangeTo(0.0f, 10.0f), null, null, 24, var30_5, null);
        1755853973866827747L ^ var20;
        5527422911533044175L ^ var20;
        BoatFly.S = SettingFactory.G(BoatFly.t, "advanced", null, null, var26_3, 6, null);
        8302884197702714424L ^ var20;
        1949401861128457861L ^ var20;
        BoatFly.d = SettingFactory.g(BoatFly.t, "glide-speed", 0.0f, RangesKt.rangeTo(0.0f, 10.0f), BoatFly.t.p(var24_2), null, 16, var30_5, null);
        6725031139427842999L ^ var20;
        6994725430590878854L ^ var20;
        BoatFly.Q = SettingFactory.R(BoatFly.t, "click-slot", false, BoatFly.t.p(var24_2), null, 8, var32_6, null);
        5576753640423349187L ^ var20;
        6994725430590878854L ^ var20;
        BoatFly.k = SettingFactory.R(BoatFly.t, "limit", true, BoatFly.t.p(var24_2), null, 8, var32_6, null);
        7500006969372317836L ^ var20;
        6994725430590878854L ^ var20;
        BoatFly.c = SettingFactory.R(BoatFly.t, "HighJump-ground-packet", false, BoatFly.t.p(var24_2), null, 8, var32_6, null);
        1626558547033445948L ^ var20;
        6994725430590878854L ^ var20;
        BoatFly.u = SettingFactory.R(BoatFly.t, "spoof-packets", false, BoatFly.t.p(var24_2), null, 8, var32_6, null);
        2563286919151377415L ^ var20;
        BoatFly.B = SettingFactory.o(BoatFly.t, "jitter", 0.1f, RangesKt.rangeTo(0.0f, 10.0f), BoatFly.t.p(var24_2), var34_7, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, h(), ()Ljava/lang/Boolean;)(), (short)var36_8);
        4330590431337895915L ^ var20;
        6994725430590878854L ^ var20;
        BoatFly.y = SettingFactory.R(BoatFly.t, "cancel-rotations", true, BoatFly.t.p(var24_2), null, 8, var32_6, null);
        7217716999039131044L ^ var20;
        6994725430590878854L ^ var20;
        BoatFly.l = SettingFactory.R(BoatFly.t, "cancel", true, BoatFly.t.p(var24_2), null, 8, var32_6, null);
        6479340057312164938L ^ var20;
        6994725430590878854L ^ var20;
        BoatFly.N = SettingFactory.R(BoatFly.t, "pause", false, BoatFly.t.p(var24_2), null, 8, var32_6, null);
        5036691715629472069L ^ var20;
        6923256745864058833L ^ var20;
        4297431258627093245L ^ var20;
        var40_32 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, A(), ()Ljava/lang/Boolean;)();
        var41_33 = BoatFly.t.p(var24_2);
        var42_34 = new IntRange(1, 100);
        var43_35 = 10;
        var44_36 = "enable-ticks";
        BoatFly.Y = SettingFactory.h(BoatFly.t, var37_9, var44_36, var43_35, (char)var38_10, (char)var39_11, var42_34, var41_33, var40_32);
        438150281114983786L ^ var20;
        6923256745864058833L ^ var20;
        1583382838134401135L ^ var20;
        var40_32 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, i(), ()Ljava/lang/Boolean;)();
        var41_33 = BoatFly.t.p(var24_2);
        var42_34 = new IntRange(1, 100);
        var43_35 = 10;
        var44_36 = "wait-ticks";
        BoatFly.i = SettingFactory.h(BoatFly.t, var37_9, var44_36, var43_35, (char)var38_10, (char)var39_11, var42_34, var41_33, var40_32);
        2344917716015893916L ^ var20;
        1949401861128457861L ^ var20;
        BoatFly.g = SettingFactory.g(BoatFly.t, "timer", 1.0f, RangesKt.rangeTo(0.1f, 5.0f), BoatFly.t.p(var24_2), null, 16, var30_5, null);
        BoatFly.X = new ArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x76AF;
        if (q[n11] == null) {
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
                throw new RuntimeException("su/catlean/BoatFly", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = o[n11].getBytes("ISO-8859-1");
            BoatFly.q[n11] = BoatFly.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return q[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = BoatFly.a(n10, l10);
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
            throw new RuntimeException("su/catlean/BoatFly" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5FCE;
        if (x[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = v[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])z.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    z.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/BoatFly", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            BoatFly.x[n11] = n12;
        }
        return x[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = BoatFly.b(n10, l10);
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
            throw new RuntimeException("su/catlean/BoatFly" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BoatFly.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BoatFly.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

