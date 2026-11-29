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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec2f;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.ClearClickMapEvent;
import su.catlean.api.event.events.network.SlowDownEvent;
import su.catlean.api.event.events.player.KeyboardInputEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.ShouldStopSprintingEvent;
import su.catlean.api.event.events.world.SlipperinessEvent;
import su.catlean.api.event.events.world.StepOnSlimeEvent;
import su.catlean.api.event.events.world.SweetBerryBushCollisionEvent;
import su.catlean.api.event.events.world.VelocityMultiplierEvent;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.EnumHolder66;
import su.catlean.Internal16;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.ClientInputAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.SettingFactory;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class NoSlow
extends ModuleBase {
    @NotNull
    public static final NoSlow M;
    static final KProperty[] V;
    @NotNull
    private static final LambdaFn41 I;
    @NotNull
    private static final BooleanSetting O;
    @NotNull
    private static final LambdaFn29 z;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final LambdaFn36 l;
    @NotNull
    private static final BooleanSetting k;
    @NotNull
    private static final BooleanSetting s;
    @NotNull
    private static final BooleanSetting n;
    @NotNull
    private static final BooleanSetting t;
    @NotNull
    private static final BooleanSetting R;
    @NotNull
    private static final BooleanSetting w;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final BooleanSetting g;
    @NotNull
    private static final BooleanSetting J;
    @NotNull
    private static final BooleanSetting Y;
    private static boolean c;
    private static boolean u;
    private static boolean K;
    private static boolean o;
    private static boolean m;
    private static boolean d;
    private static final long e;
    private static final String[] f;
    private static final String[] i;
    private static final Map q;
    private static final long[] r;
    private static final Integer[] v;
    private static final Map x;

    private NoSlow(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x1FEE61D3F1ECL;
        long cfr_ignored_0 = 0x28CAFAFDE4697B65L ^ l10;
        super(l11, "no-slow", CategoryRegistry.c(), null, 4, null);
    }

    @NotNull
    public final EnumHolder66 W(long l10) {
        EnumHolder66 hg2;
        long l11 = (l10 = e ^ l10) ^ 0x69B346F8EC68L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        CallSite callSite = ReflectionInterop.a("A", (long)2249235605333151482L, (long)l10);
        try {
            hg2 = (EnumHolder66)((Object)I.k((short)n10, this, V[0], (short)n11, n12));
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[1], (long)2277079996074417186L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return hg2;
    }

    private final boolean y(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x636128579246L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)O.k((short)n10, this, V[1], (short)n11, n12);
    }

    private final int G(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x71816A42810AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)z.k((short)n10, this, V[WatermarkWidget], (short)n11, n12)).intValue();
    }

    private final boolean S(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x9C165946149L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, V[3], (short)n11, n12);
    }

    private final SettingGroup A(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x5F59E700DA51L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)l.k((short)n10, this, V[4], (short)n11, n12);
    }

    private final boolean H(int n10, char c10, short s10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x18F93281CCF1L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)k.k((short)n11, this, V[5], (short)n12, n13);
    }

    private final boolean c(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0xD063797FA9L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)s.k((short)n12, this, V[NoSlow.c("c", (int)12067, (long)(0x4871D35043E8224L ^ l10))], (short)n13, n14);
    }

    private final boolean d(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ e;
        long l11 = l10 ^ 0x4614CB9B696AL;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 48);
        int n15 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n13, this, V[NoSlow.c("c", (int)27676, (long)(0xF1A57BD8184D7C6L ^ l10))], (short)n14, n15);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0xA2F6319C3B4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)t.k((short)n10, this, V[NoSlow.c("c", (int)29166, (long)(0x20DB934105D460FAL ^ l10))], (short)n11, n12);
    }

    private final boolean I(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ e;
        long l11 = l10 ^ 0x225313254110L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x33BE9B6CEDD0FDABL ^ l10;
        return (Boolean)R.k((short)n12, this, V[9], (short)n13, n14);
    }

    private final boolean Q(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x728115F5DD22L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x30E98CE6EA03DD46L ^ l10;
        return (Boolean)w.k((short)n10, this, V[10], (short)n11, n12);
    }

    private final boolean w(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x3E819929F67L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)b.k((short)n10, this, V[NoSlow.c("c", (int)14907, (long)(0x2E617807BB06F7F9L ^ l10))], (short)n11, n12);
    }

    private final boolean L(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x6A014651DEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x426598952CE24E56L ^ l10;
        return (Boolean)g.k((short)n10, this, V[12], (short)n11, n12);
    }

    private final boolean M(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x2A09AC78D044L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0xDEEAA403E74327DL ^ l10;
        return (Boolean)J.k((short)n10, this, V[13], (short)n11, n12);
    }

    private final boolean t(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x317BC1EE41BAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x56EA7D8793C11253L ^ l10;
        return (Boolean)Y.k((short)n10, this, V[14], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Flow(priority=-10)
    private final void c(PlayerUpdateEvent var1Fixall) {
        block63: {
            block62: {
                block61: {
                    block58: {
                        block57: {
                            block56: {
                                block54: {
                                    block55: {
                                        block52: {
                                            block53: {
                                                block50: {
                                                    block51: {
                                                        EnumHolder135 = var2_2 = NoSlow.e ^ 17731447800198L;
                                                        var4_3 = EnumHolder135 ^ 47352618897938L;
                                                        var6_4 = EnumHolder135 ^ 92113210729402L;
                                                        var8_5 = EnumHolder135 ^ 82888698355507L;
                                                        Proxy = EnumHolder135 ^ 124606896214889L;
                                                        var10_6 = (int)(Proxy >>> 48);
                                                        var11_7 = (int)(Proxy << 16 >>> 48);
                                                        var12_8 = (int)(Proxy << 32 >>> 32);
                                                        var13_9 = EnumHolder135 ^ 100111339045412L;
                                                        var15_10 = EnumHolder135 ^ 72230239510813L;
                                                        ShaderManager = EnumHolder135 ^ 40275285196564L;
                                                        var17_11 = (int)(ShaderManager >>> 48);
                                                        var18_12 = ShaderManager << 16 >>> 16;
                                                        NoSlow.K = NoSlow.u;
                                                        var20_13 = ReflectionInterop.a("A", (long)6932054130000622079L, (long)var2_2);
                                                        try {
                                                            Internal36 = NoSlow.u;
                                                            if (var20_13 != null) break block50;
                                                            if (Internal36) break block51;
                                                        }
                                                        catch (NumberFormatException ReflectionUtil156) {
                                                            throw new NumberFormatException();
                                                        }
                                                        Internal36 = true;
                                                        break block50;
                                                    }
                                                    Internal36 = false;
                                                }
                                                try {
                                                    try {
                                                        NoSlow.u = Internal36;
                                                        EnumHolder136 = NoSlow.o;
                                                        if (var20_13 != null) break block52;
                                                        if (EnumHolder136 == 0) break block53;
                                                    }
                                                    catch (NumberFormatException EnumHolder137) {
                                                        throw new NumberFormatException();
                                                    }
                                                    NoSlow.u = true;
                                                    NoSlow.o = false;
                                                }
                                                catch (NumberFormatException ReflectionUtil157) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            EnumHolder136 = NoSlow.c;
                                        }
                                        try {
                                            try {
                                                if (var20_13 != null) break block54;
                                                if (EnumHolder136 == 0) break block55;
                                            }
                                            catch (NumberFormatException RenderUtil08) {
                                                throw new NumberFormatException();
                                            }
                                            Mc.H((short)((short)var10_6), (short)((short)var11_7), (int)var12_8).options.sneakKey.setPressed(false);
                                            Mc.f(var6_4).setSprinting(false);
                                            NoSlow.c = false;
                                        }
                                        catch (NumberFormatException ItemUtil10) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    EnumHolder136 = Mc.f(var6_4).isUsingItem();
                                }
                                try {
                                    try {
                                        if (var20_13 != null) break block56;
                                        if (EnumHolder136 == 0) return;
                                    }
                                    catch (NumberFormatException v10) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder136 = Mc.f(var6_4).isRiding();
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (var20_13 != null) break block57;
                                    if (EnumHolder136 != 0) return;
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder136 = Mc.f(var6_4).isGliding();
                            }
                            catch (NumberFormatException v13) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (var20_13 != null) break block58;
                                if (EnumHolder136 != 0) return;
                            }
                            catch (NumberFormatException v14) {
                                throw new NumberFormatException();
                            }
                            EnumHolder136 = Internal16.j[this.W(var8_5).ordinal()];
                        }
                        catch (NumberFormatException v15) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                block59: {
                                    try {
                                        try {
                                            try {
                                                switch (EnumHolder136 ? 1 : 0) {
                                                    case 1: {
                                                        VN0csc.G((Packet)new UpdateSelectedSlotC2SPacket(Mc.f(var6_4).getInventory().getSelectedSlot()), var13_9);
                                                        if (var20_13 == null) return;
                                                    }
                                                    case WatermarkWidget: {
                                                        if (Mc.f(var6_4).getActiveHand() != Hand.OFF_HAND) break block59;
                                                        break;
                                                    }
                                                    default: {
                                                        return;
                                                    }
                                                }
                                            }
                                            catch (NumberFormatException v16) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        catch (NumberFormatException v17) {
                                            throw new NumberFormatException();
                                        }
                                        8999207781306526799L ^ var2_2;
                                        VN0csc.G((Packet)new UpdateSelectedSlotC2SPacket(Mc.f(var6_4).getInventory().getSelectedSlot() % 8 + 1), var13_9);
                                        VN0csc.G((Packet)new UpdateSelectedSlotC2SPacket(Mc.f(var6_4).getInventory().getSelectedSlot()), var13_9);
                                        if (var20_13 == null) return;
                                    }
                                    catch (NumberFormatException v18) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v19 = this.S(var4_3);
                                if (var20_13 != null) break block61;
                            }
                            catch (NumberFormatException v20) {
                                throw new NumberFormatException();
                            }
                            if (v19 == 0) return;
                        }
                        catch (NumberFormatException v21) {
                            throw new NumberFormatException();
                        }
                        v19 = Mc.f(var6_4).getItemUseTime();
                    }
                    catch (NumberFormatException v22) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        v23 = 3;
                        if (var20_13 != null) break block62;
                        if (v19 > v23) {
                        }
                        ** GOTO lbl217
                    }
                    catch (NumberFormatException v24) {
                        throw new NumberFormatException();
                    }
                    v19 = Mc.f((long)var6_4).age;
                    v23 = WatermarkWidget;
                }
                catch (NumberFormatException v25) {
                    throw new NumberFormatException();
                }
            }
            try {
                try {
                    v26 = v19 % v23;
                    if (var20_13 != null) break block63;
                    if (v26 != 0) {
                    }
                    ** GOTO lbl217
                }
                catch (NumberFormatException v27) {
                    throw new NumberFormatException();
                }
                v26 = (int)this.y(var15_10);
            }
            catch (NumberFormatException v28) {
                throw new NumberFormatException();
            }
        }
        try {
            if (v26 != 0) return;
lbl217:
            // 3 sources

            326243840912748256L ^ var2_2;
            EntityUtil17.f(Hand.OFF_HAND, 0.0f, 0.0f, (char)var17_11, 6, var18_12, null);
            return;
        }
        catch (NumberFormatException v29) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void k(SlipperinessEvent slipperinessEvent) {
        block34: {
            boolean bl2;
            block35: {
                CallSite callSite;
                int n10;
                int n11;
                int n12;
                block33: {
                    block31: {
                        long l10;
                        block32: {
                            long l11;
                            long l12 = l11 = e ^ 0xE7C57F95D85L;
                            long l13 = l12 ^ 0x4E0D6F3A727AL;
                            long l14 = l12 ^ 0x6F0876958F6AL;
                            n12 = (int)(l14 >>> 48);
                            n11 = (int)(l14 << 16 >>> 48);
                            n10 = (int)(l14 << 32 >>> 32);
                            l10 = l12 ^ 0x3F64635D303FL;
                            callSite = ReflectionInterop.a("A", (long)-274573493265502724L, (long)l11);
                            try {
                                try {
                                    try {
                                        try {
                                            bl2 = this.Q(l13);
                                            if (callSite != null) break block31;
                                            if (!bl2) break block32;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl2 = Intrinsics.areEqual(slipperinessEvent.getBlock(), Blocks.SLIME_BLOCK);
                                        if (callSite != null) break block31;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (!bl2) break block32;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                slipperinessEvent.cancel();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        bl2 = this.w(l10);
                    }
                    try {
                        try {
                            if (callSite != null) break block33;
                            if (!bl2) break block34;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = Intrinsics.areEqual(slipperinessEvent.getBlock(), Blocks.ICE);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block36: {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (callSite != null) break block35;
                                                    if (bl2) break block36;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                bl2 = Intrinsics.areEqual(slipperinessEvent.getBlock(), Blocks.PACKED_ICE);
                                                if (callSite != null) break block35;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            if (bl2) break block36;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl2 = Intrinsics.areEqual(slipperinessEvent.getBlock(), Blocks.BLUE_ICE);
                                        if (callSite != null) break block35;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (bl2) break block36;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl2 = Intrinsics.areEqual(slipperinessEvent.getBlock(), Blocks.FROSTED_ICE);
                                if (callSite != null) break block35;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!bl2) break block34;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.jumpKey.isPressed();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (!bl2) {
                    slipperinessEvent.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void g(VelocityMultiplierEvent velocityMultiplierEvent) {
        block21: {
            VelocityMultiplierEvent velocityMultiplierEvent2;
            block18: {
                block19: {
                    boolean bl2;
                    block20: {
                        CallSite callSite;
                        block16: {
                            long l10;
                            long l11 = l10 = e ^ 0x6624E8E62DE2L;
                            long l12 = l11 ^ 0x7687D6F59E2FL;
                            int n10 = (int)(l12 >>> 32);
                            int n11 = (int)(l12 << 32 >>> 32);
                            long l13 = l11 ^ 0x5EFBA6C91C8BL;
                            callSite = ReflectionInterop.a("A", (long)-8333932531964142181L, (long)l10);
                            try {
                                block17: {
                                    try {
                                        try {
                                            try {
                                                bl2 = this.e(l13);
                                                if (callSite != null) break block16;
                                                if (!bl2) break block17;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            velocityMultiplierEvent2 = velocityMultiplierEvent;
                                            if (callSite != null) break block18;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (Intrinsics.areEqual(velocityMultiplierEvent2.getBlock(), Blocks.SOUL_SAND)) break block19;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                bl2 = this.I(n10, n11);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    if (callSite != null) break block20;
                                    if (!bl2) break block21;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                velocityMultiplierEvent2 = velocityMultiplierEvent;
                                if (callSite != null) break block18;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = Intrinsics.areEqual(velocityMultiplierEvent2.getBlock(), Blocks.HONEY_BLOCK);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    if (!bl2) break block21;
                }
                velocityMultiplierEvent2 = velocityMultiplierEvent;
            }
            velocityMultiplierEvent2.cancel();
        }
    }

    @Flow
    private final void C(StepOnSlimeEvent stepOnSlimeEvent) {
        long l10 = e ^ 0x6F36CE744209L;
        long l11 = l10 ^ 0x2F47F6B76DF6L;
        try {
            if (this.Q(l11)) {
                stepOnSlimeEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void e(ClearClickMapEvent clearClickMapEvent) {
        long l10 = e ^ 0x28A7BEE3CDD3L;
        try {
            if (d) {
                clearClickMapEvent.cancel();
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
    private final void f(KeyboardInputEvent var1Fixall) {
        block64: {
            block67: {
                block66: {
                    block65: {
                        block50: {
                            block49: {
                                block58: {
                                    block61: {
                                        block62: {
                                            block63: {
                                                block59: {
                                                    block60: {
                                                        block51: {
                                                            block52: {
                                                                block55: {
                                                                    block56: {
                                                                        block57: {
                                                                            block53: {
                                                                                block54: {
                                                                                    EnumHolder135 = var2_2 = NoSlow.e ^ 110954996878412L;
                                                                                    var4_3 = EnumHolder135 ^ 42945692397168L;
                                                                                    var6_4 = EnumHolder135 ^ 70002915070713L;
                                                                                    var8_5 = EnumHolder135 ^ 87581217540662L;
                                                                                    var10_6 = ReflectionInterop.a("A", (long)7924627017641655349L, (long)var2_2);
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        Proxy = this;
                                                                                                                        if (var10_6 != null) break block49;
                                                                                                                        if (Proxy.W(var6_4) == EnumHolder66.MATRIX) {
                                                                                                                        }
                                                                                                                        ** GOTO lbl183
                                                                                                                    }
                                                                                                                    catch (NumberFormatException ShaderManager) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    Internal36 = Mc.f(var4_3).isUsingItem();
                                                                                                                    if (var10_6 != null) break block50;
                                                                                                                }
                                                                                                                catch (NumberFormatException ReflectionUtil156) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                if (Internal36) {
                                                                                                                }
                                                                                                                ** GOTO lbl183
                                                                                                            }
                                                                                                            catch (NumberFormatException EnumHolder136) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            Internal36 = Mc.f(var4_3).isGliding();
                                                                                                            if (var10_6 != null) break block50;
                                                                                                        }
                                                                                                        catch (NumberFormatException EnumHolder137) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        if (!Internal36) {
                                                                                                        }
                                                                                                        ** GOTO lbl183
                                                                                                    }
                                                                                                    catch (NumberFormatException ReflectionUtil157) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    RenderUtil08 = Mc.f((long)var4_3).input;
                                                                                                    4977213286266775346L ^ var2_2;
                                                                                                    Intrinsics.checkNotNull(RenderUtil08, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.ClientInputAccessor");
                                                                                                    ((ClientInputAccessor)RenderUtil08).setMoveVector(new Vec2f(Mc.f((long)var4_3).input.getMovementInput().x * (float)5, Mc.f((long)var4_3).input.getMovementInput().y * (float)5));
                                                                                                    ItemUtil10 = Mc.f(var4_3).isOnGround();
                                                                                                    if (var10_6 != null) break block51;
                                                                                                }
                                                                                                catch (NumberFormatException v10) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                if (!ItemUtil10) break block52;
                                                                                            }
                                                                                            catch (NumberFormatException v11) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            cfr_temp_0 = Mc.f((long)var4_3).input.getMovementInput().y - 0.0f;
                                                                                            v12 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                            if (var10_6 != null) break block53;
                                                                                        }
                                                                                        catch (NumberFormatException v13) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        if (v12 != false) break block54;
                                                                                    }
                                                                                    catch (NumberFormatException v14) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    v12 = (float)true;
                                                                                    break block53;
                                                                                }
                                                                                v12 = (float)false;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (v12 != false) break block55;
                                                                                    cfr_tempFixall = Mc.f((long)var4_3).input.getMovementInput().x - 0.0f;
                                                                                    v15 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                                                                    if (var10_6 != null) break block56;
                                                                                }
                                                                                catch (NumberFormatException v16) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (v15 != false) break block57;
                                                                            }
                                                                            catch (NumberFormatException v17) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v15 = (float)true;
                                                                            break block56;
                                                                        }
                                                                        v15 = (float)false;
                                                                    }
                                                                    try {
                                                                        if (v15 != false) break block55;
                                                                        v18 = 0.35f;
                                                                        break block58;
                                                                    }
                                                                    catch (NumberFormatException v19) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                v18 = 0.5f;
                                                                break block58;
                                                            }
                                                            cfr_temp_2 = Mc.f((long)var4_3).input.getMovementInput().y - 0.0f;
                                                            ItemUtil10 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                                        }
                                                        try {
                                                            if (var10_6 != null) break block59;
                                                            if (ItemUtil10) break block60;
                                                        }
                                                        catch (NumberFormatException v20) {
                                                            throw new NumberFormatException();
                                                        }
                                                        ItemUtil10 = true;
                                                        break block59;
                                                    }
                                                    ItemUtil10 = false;
                                                }
                                                try {
                                                    try {
                                                        if (ItemUtil10) break block61;
                                                        cfr_temp_3 = Mc.f((long)var4_3).input.getMovementInput().x - 0.0f;
                                                        v21 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                                                        if (var10_6 != null) break block62;
                                                    }
                                                    catch (NumberFormatException v22) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (v21 != false) break block63;
                                                }
                                                catch (NumberFormatException v23) {
                                                    throw new NumberFormatException();
                                                }
                                                v21 = (float)true;
                                                break block62;
                                            }
                                            v21 = (float)false;
                                        }
                                        try {
                                            if (v21 != false) break block61;
                                            v18 = 0.47f;
                                            break block58;
                                        }
                                        catch (NumberFormatException v24) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v18 = 0.67f;
                                }
                                var11_7 = v18;
                                try {
                                    v25 = Mc.f((long)var4_3).input;
                                    5413786353178519767L ^ var2_2;
                                    Intrinsics.checkNotNull(v25, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.ClientInputAccessor");
                                    ((ClientInputAccessor)v25).setMoveVector(new Vec2f(Mc.f((long)var4_3).input.getMovementInput().x * var11_7, Mc.f((long)var4_3).input.getMovementInput().y * var11_7));
                                    if (var10_6 == null) break block64;
lbl183:
                                    // 4 sources

                                    Proxy = this;
                                }
                                catch (NumberFormatException v26) {
                                    throw new NumberFormatException();
                                }
                            }
                            Internal36 = Proxy.A(true, var8_5);
                        }
                        try {
                            try {
                                if (var10_6 != null) break block65;
                                if (!Internal36) break block64;
                            }
                            catch (NumberFormatException v27) {
                                throw new NumberFormatException();
                            }
                            Internal36 = Mc.f(var4_3).isUsingItem();
                        }
                        catch (NumberFormatException v28) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (var10_6 != null) break block66;
                                if (!Internal36) break block64;
                            }
                            catch (NumberFormatException v29) {
                                throw new NumberFormatException();
                            }
                            v30 = Mc.f(var4_3);
                            if (var10_6 != null) break block67;
                        }
                        catch (NumberFormatException v31) {
                            throw new NumberFormatException();
                        }
                        Internal36 = v30.isGliding();
                    }
                    catch (NumberFormatException v32) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (Internal36) break block64;
                    v30 = Mc.f(var4_3);
                }
                catch (NumberFormatException v33) {
                    throw new NumberFormatException();
                }
            }
            v34 = v30.input;
            5413786353178519767L ^ var2_2;
            Intrinsics.checkNotNull(v34, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.ClientInputAccessor");
            ((ClientInputAccessor)v34).setMoveVector(new Vec2f(Mc.f((long)var4_3).input.getMovementInput().x * (float)5, Mc.f((long)var4_3).input.getMovementInput().y * (float)5));
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void Q(SlowDownEvent var1Fixall) {
        block14: {
            block12: {
                EnumHolder135 = var2_2 = NoSlow.e ^ 48629304357483L;
                var4_3 = EnumHolder135 ^ 58015967826162L;
                var6_4 = EnumHolder135 ^ 122994172678231L;
                var8_5 = EnumHolder135 ^ 52439549067532L;
                var10_6 = ReflectionInterop.a("A", (long)-3179921102650752494L, (long)var2_2);
                try {
                    block13: {
                        try {
                            try {
                                try {
                                    Proxy = Mc.f(var6_4).isCrawling();
                                    if (var10_6 != null) break block12;
                                    if (!Proxy) break block13;
                                }
                                catch (NumberFormatException ShaderManager) {
                                    throw new NumberFormatException();
                                }
                                Proxy = this.t(var8_5);
                                if (var10_6 != null) break block12;
                            }
                            catch (NumberFormatException Internal36) {
                                throw new NumberFormatException();
                            }
                            if (!Proxy) {
                            }
                            ** GOTO lbl43
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                    }
                    Proxy = this.M(var4_3);
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (!Proxy) break block14;
lbl43:
                // WatermarkWidget sources

                var1Fixall.cancel();
            }
            catch (NumberFormatException EnumHolder137) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void P(ShouldStopSprintingEvent shouldStopSprintingEvent) {
        block8: {
            boolean bl2;
            block7: {
                long l10;
                long l11 = l10 = e ^ 0x5D9B5FB7B21DL;
                long l12 = l11 ^ 0x1E7DF4261021L;
                long l13 = l11 ^ 0x76D571C73467L;
                CallSite callSite = ReflectionInterop.a("A", (long)1416618734925447780L, (long)l10);
                try {
                    try {
                        bl2 = this.A(false, l13);
                        if (callSite != null) break block7;
                        if (!bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = Mc.f(l12).isUsingItem();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2) {
                    shouldStopSprintingEvent.cancel();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void x(SweetBerryBushCollisionEvent sweetBerryBushCollisionEvent) {
        long l10 = e ^ 0x4CD344C130A0L;
        long l11 = l10 ^ 0x7E4968B193A3L;
        try {
            if (this.L(l11)) {
                sweetBerryBushCollisionEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Exception decompiling
     */
    private final boolean A(boolean var1Fixall, long var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [29[TRYBLOCK]], but top level block is 54[SWITCH]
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

    private static final boolean V() {
        boolean bl2;
        long l10 = e ^ 0x5EBE3E8B4308L;
        long l11 = l10 ^ 0x5FD55455DBDL;
        try {
            bl2 = M.W(l11) == EnumHolder66.GRIM;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean f() {
        boolean bl2;
        long l10 = e ^ 0x25C3A9730101L;
        long l11 = l10 ^ 0x7E80C2BD1FB4L;
        try {
            bl2 = M.W(l11) == EnumHolder66.GRIM_2;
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
                        NoSlow.e = KeyCombiner.a(-1666217590539438463L, 6191729223302775286L, MethodHandles.lookup().lookupClass()).a(178569728506902L);
                        EnumHolder135 = var20 = NoSlow.e ^ 100295732367651L;
                        var22Fixall = EnumHolder135 ^ 19817555622835L;
                        var24_2 = EnumHolder135 ^ 1726060142451L;
                        var26_3 = EnumHolder135 ^ 60052798323119L;
                        var28_4 = EnumHolder135 ^ 55765396277872L;
                        var30_5 = EnumHolder135 ^ 22935091271238L;
                        var32_6 = EnumHolder135 ^ 42782236348853L;
                        NoSlow.q = new HashMap<K, V>(13);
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
                        var18_9 = new String[48];
                        var16_10 = 0;
                        var15_11 = "3\u00d26`3\u00b6\f\u00877\u00f73\u0002\u0006\u00e1\u0017\u0086\u00e0?\u00a6\u0099y\u00eaEw\u0018\u00ae\u0083\u00bcFY\u00d7<\u00aa\u0085CB%Cz\u00f7\u00ce[\u00b0\u00a0\u009au\u00d7\u00ccA\u0018\u00ddl\u009a\u009cES\u0010\u00f3\u0012\u00ef\u0002\u00be\u00b1\u00fe\n\u00e3y$\u00f7\u00dd\u00ee\u00b1v\u00a5 CB\u0013;v\u00f7$i\u00aeej\u009a\u008b\u00d7=\u0002/jB\u0001\u00ea\u00a4\u00d4.\u00e0s\u00b4M\u00feA\u00d5u |k\u000ee3V\u00f2\u00ae\u00dcuB3\u00bf\u00c1_\u00ac\u0017q\u0098W\u0010:h\"\u00aa\u00a4(\u0091\u00db\u00a4\u0087\u0092\u0010\u001d\u0015J\u0010K\u00bf\u00a1\u00b8\u00a0.\u00ed\u00ff\rk\u00b3\u0084 \u00c3S*\u00ad\u008b\u00c6\u008dd\u00c5<\u0083\OBFSTR\u00f9\u00f2\u008aH\u0017\u000b\u00b4\u00c5\t{Z0\u008c\u0081\u00bb\u00dd&\u00b7+\u0018\u00e47\u00e2R8\u009b\u009e\u0019>\r\u0092\u008a\u009a\u00c8\u001cN;\f\u00d1\u00be\u0090\u00e9\u00cf\u00e7\u00107\u00f7\u0080g\u0085p\b\u00e6`g\u0002\u0004\u00e0\u00db(\u0017\u0088\\\u00a90\u00af\u00ae\u00a5\u0016\u001dZ\u00b8\u00b5\u001d\u001e=\u0094\u00d1\u00bc[\u00ef\"a\u00edMAfg\u00af|\u00fca\u00cb\u00aan}1\u009c\b\u00c3 Z\u0011\NoServerSlot:H\u008fv\u009c\u0084\u00f8\u00bf\u0087+H\u0092\u00d8\u00eeg\u0091\u008d\u008b\u00dfL\u00acE@\u00f3mV\u00b8p\u00a8\u00bb\u0018b\u00cb>'\u00fb=\u0016\u0002\u00c5wJ\u00f5\u00a3\u00ceW\u00cfs\u00b8\u0006\u0014\u0090{\u00e1`C[\u001etR\u009a\u0095\u00e3\u00cd3nEK\u00cdc<\u00f9\u00a1Ro\u00ca\u00c7\u00b7*=Q\u001d\u001f\u0001S\u00ba\u00e3s\u00c3\u0010$\u00bf\u00c2\u0010t_\n\u0086\u00b0{\u008b\u00e4R\u00beW;b\u00ed\u00b8\u008d\u0018\u00a6\u00a6-E\u00b6\u008b}\b\u00bc;\u00b59\u0001Y\\?j|\f\u00c8X#t\u0016\u0010\u00ef(\u00c7\u00e8\u00c9\u00f2\u0098\u00c9\u00e7\u00dee\u00ef\u00b8?\u009b\u00ec \u00b8\u00f8?\u009e\u009f\u00f6\u0088\u00caY\u001b\u00a1T\u009c\u0095\u009b2\u00f1\u0014\u0080\u0086\u0088\u0013U\u00d58m\u00b7\u0096\u00b9\u00b7\u00e5\u00b9 \u0015#\u00a7(9\u0018\u00bb\u00c0.\u00bb\u00c2\u001ad\u00a6q\u00a2\u00c9\u00cc\u0081\u00c5\u0005?\u00f1;e\u00be\u001c3`\u00a4\u000f\u0013\u0010M\u008b\u0080\u00c6Z\u00b5E\u00e8\u00e5\u00ef\u00e1\u00f2\u00eb&\u00aa]8\u00f4\u00fa\u00fc\u008a\u008d\u00basF\u009b\u00ca\u009e\u00f5\u00f2\u00cb\u009dA\u00c3\u0015\u00ea>\u00ae\u001c\u0093\u001e\t~\u00e6\u00a9J\u00e3!\u00a8\u001eY\u00887d~\u00b1\u00beo\u00b1\u00ab\u00c6\u00031\u00b9^L\u0083\u00f6hl\u008f\u009a\u00d6\u0010\f\u00fd\u00b3\u00a9~\u00fa\t\u00f8U\u0082\u00d9\u0012\u00fa\u0089\f\u00bd\u0018\u00baq\u00b9\u0097g5\u001a\u00c3\u001a\u00f5\u00b0\u0001\u008ef\u00bb1\u008f\u009e\u00a0\u00f9i\u009e\u00a5:\u0010E\u009c!\u00e2\u00b4R\u00d8\u00f8i\u00b6\u008f\u0012pnT\u00b1\u0010\u0013p\u0085\u009d\u00f3\u00a8Zq1\u00ff\u0006m\u00cd\u00dd\u00e4k\u0010*v/\u00bb\u0085\u00a6V\u00b7\u00efHENVO6\u0080 h\u00b1\u00a6.\u000b\u0090\u0000f\u00ec\u0017\u00d3o\u00d30L\u00f8\u00a0\u0017\u000e\u0004E\u0080\u00b8\u00fb\u00ed\u00d9g\u0017\u00e3D\u00be\u0010(\u00f7\u00c9\u00cd\u00de\u00b9&\u00a9G\u00b7\u00c3eL\u0015\u0098:\u009f\u00cf\u00c4\u00f2\u00c7<\u0082c\u00e8\u0001\u00dc\u00bb\"\u00cf2Cf\u00f3\u00bfJ\\'\u00df\u0000\u00b5\u0018\u00c4\u0081\u00ccxz\u00fdg>\u00eaxc\u0005f\u00e18{Ye\u009c\u00edG]\u00c1\b\u0088\u009b\u0017\r\u0087\u0011\u00df\u00fa\u0007\u00d0\u009czQ\u00e5\u00bd\u00a0\u0011\u008e\u008b\u00cc\u000e\u00a5;\u00b6+HandChams\u0018\u00b1\u00d3@\u0097\u00f3\u00d0\u00d7\u0089e\u0095*13\u0095^\u00a7|\u0099\u00f5\u00f8eG\u009b\u0003\u00f6O!\u00d4\u00f9J-n\u00c2\u001fP\u00e6\u00e3\u00d3(A\u0013[\"[\u00ce\u00e2\u00f8o\u00038\u00ca\u0018\nX\u00d8*x\u00a6\u0002\u0089z\u008a<\u00f1\u0010Y1tw\u00f9EJ\u0016\u00c2\u00db%\u0086Lf\u0087\u00c5bZT\u00be\u0004\u00d2\u00bc\u00d6\u0000\u00b8\u00dd\u0017\u00cam|\u00f1\u00f5%\u0019\\\u00d5\u0013(\u0081\u00d4\u00e23\u00db(~+\u00c1\u001d\u0085\u008eq\u0092z\u00e1\u00f9T}$\u00a0\u00dfa\u00e0l\u008d\u007f\u0003\u00b4\u0081\u00f2L\u00a4\u0080\u0087h\u00f1\u0012\u00a3A\u001f \u00fcpJ\u00ab\u0018'\u00b2s\u00de\u00bb*7\u001a\t\u00fb\u00c3\u00a9\u0083\u00f4U*\u00fb\u001b\u008f\u00f7Eu\u00bb\u00fb\u0018\u0096\t\u0019\u00bb:\"\u0091\u00e67\u0085?\"\u00d3\u00d1(d\u0010|\u00acRZ\u00ee\u00c5\u00c8\u0010\u00ddn\u00be\u0002\u00fa\u00011g>\u0083(|#]\u00b8v\u0010\u0085\u00eb\u00b7\u00023\u00bfh\u0012[8\u00e4I\u00de\u00f6\u00af\u0081\u0010*\u0014,\u0001\u00aeq\u0095\u008b\u00bb\u00dc\u00fc\u00c0[l\u00ef\u00e6\u0018\u0093\u00cc\u0097~0\u00c3\u00f6c\u00e7\u00dfH\"z\u0084\u00c9\u00de\u0094b\u000ewY\u0089\u00ac\u00e9\u0010\u00b0!t\u0087\u0099\u00a9\u0015\u00dd\u00a0'\u00e0K\u00cc\u00d34\u0010\u0010wb4\u00dd\u00a0J\u00b2\u0098\u00d7\u0095z\u00f0\\0Rp\u0010Q\u00f7v\u00ba'\u0001\u00ff(O\u00dfc\u00b0\u00950\u00b06\u0010Of\n\u00b7\u008a\u00aek\u0016\u00a4\u00ccym\u00f8\u00be\u0081\u00058\u001cT\u008d0\u00c1\r9\u0082:\u00f9\u0013\u00ee\u00d5\u00b3\u00c9t*\u0013:\u00c8\t\u00c0\u00ac[\u00ec\u00e4$8i*\u009e\u00b0\u00ac)\u00d8^\u009ed\u00bb\u00cb\\\u00fa\u00e7J\u0013`h}\u009d[9\u0097\u00f4\u00ef\u00ff\u007f\u0010\u009e\u0001\u001c\f(>\u0085\u0004e\u00e7E\u00c2\u00abk\u00ebb(\u00ee\u00c4/R\u00a4k_\u009fDp:N\u0096\u00eb\u00a5\u001f3.h\u0004\u00fd\u00d2P\u00d9\u00b3n\u0002\u001bw\u00beX\u0086X#\u00fb\u00e2\u00e4[.\u00bd .d\u0092\u00d1b\u0094\u00b9'\u0085\u00eb{\u00bf\u00ab+\u00c7\u0018\u00aff\u0089\u0007>1\u008e\u00c7\u0094\u0006B\"\u00f9\u001a\u0010A\u0010\u00be$K\u00f0\u0097S\u00b2\u00f6\u0080\n\u00d0n\u00e0\u00fa\u00ee\u008a \u001cj@Zy5\u0084K\u00f9\u008f\u00b1\u0081\u008d\u00b2Ok\u00a2\u00ec\u0004\u007f5e\u001c\u00bd\u00b7Ou\n\u00a0j\u00951\u0010}\u001em\u0082\u00d0\u00f6+\u0097;\u00d7\u009bf\u00df\u00a0\u00efm \u0081\u00eb:?\u00e9\u00fdm\u0089\u00fe\u00d7\u00c4\u0002\u00891g5\u008dv\u0006\u00d5\u0016\u00c3\u00e4\u00f7\u00b2\u00b6%\r\u00be\u0019j@('\u00ae\u00bd\u000b\u00f3f\u001d=\u00de\u00d2TD\u00d5\u0086w\u00127\u008a\u00d2\u008ds$\u00f8\u0094\u008b&\rw\u00e9AQ=)\u0081\u008e\u00af'(/\u00ce";
                        var17_12 = "3\u00d26`3\u00b6\f\u00877\u00f73\u0002\u0006\u00e1\u0017\u0086\u00e0?\u00a6\u0099y\u00eaEw\u0018\u00ae\u0083\u00bcFY\u00d7<\u00aa\u0085CB%Cz\u00f7\u00ce[\u00b0\u00a0\u009au\u00d7\u00ccA\u0018\u00ddl\u009a\u009cES\u0010\u00f3\u0012\u00ef\u0002\u00be\u00b1\u00fe\n\u00e3y$\u00f7\u00dd\u00ee\u00b1v\u00a5 CB\u0013;v\u00f7$i\u00aeej\u009a\u008b\u00d7=\u0002/jB\u0001\u00ea\u00a4\u00d4.\u00e0s\u00b4M\u00feA\u00d5u |k\u000ee3V\u00f2\u00ae\u00dcuB3\u00bf\u00c1_\u00ac\u0017q\u0098W\u0010:h\"\u00aa\u00a4(\u0091\u00db\u00a4\u0087\u0092\u0010\u001d\u0015J\u0010K\u00bf\u00a1\u00b8\u00a0.\u00ed\u00ff\rk\u00b3\u0084 \u00c3S*\u00ad\u008b\u00c6\u008dd\u00c5<\u0083\OBFSTR\u00f9\u00f2\u008aH\u0017\u000b\u00b4\u00c5\t{Z0\u008c\u0081\u00bb\u00dd&\u00b7+\u0018\u00e47\u00e2R8\u009b\u009e\u0019>\r\u0092\u008a\u009a\u00c8\u001cN;\f\u00d1\u00be\u0090\u00e9\u00cf\u00e7\u00107\u00f7\u0080g\u0085p\b\u00e6`g\u0002\u0004\u00e0\u00db(\u0017\u0088\\\u00a90\u00af\u00ae\u00a5\u0016\u001dZ\u00b8\u00b5\u001d\u001e=\u0094\u00d1\u00bc[\u00ef\"a\u00edMAfg\u00af|\u00fca\u00cb\u00aan}1\u009c\b\u00c3 Z\u0011\NoServerSlot:H\u008fv\u009c\u0084\u00f8\u00bf\u0087+H\u0092\u00d8\u00eeg\u0091\u008d\u008b\u00dfL\u00acE@\u00f3mV\u00b8p\u00a8\u00bb\u0018b\u00cb>'\u00fb=\u0016\u0002\u00c5wJ\u00f5\u00a3\u00ceW\u00cfs\u00b8\u0006\u0014\u0090{\u00e1`C[\u001etR\u009a\u0095\u00e3\u00cd3nEK\u00cdc<\u00f9\u00a1Ro\u00ca\u00c7\u00b7*=Q\u001d\u001f\u0001S\u00ba\u00e3s\u00c3\u0010$\u00bf\u00c2\u0010t_\n\u0086\u00b0{\u008b\u00e4R\u00beW;b\u00ed\u00b8\u008d\u0018\u00a6\u00a6-E\u00b6\u008b}\b\u00bc;\u00b59\u0001Y\\?j|\f\u00c8X#t\u0016\u0010\u00ef(\u00c7\u00e8\u00c9\u00f2\u0098\u00c9\u00e7\u00dee\u00ef\u00b8?\u009b\u00ec \u00b8\u00f8?\u009e\u009f\u00f6\u0088\u00caY\u001b\u00a1T\u009c\u0095\u009b2\u00f1\u0014\u0080\u0086\u0088\u0013U\u00d58m\u00b7\u0096\u00b9\u00b7\u00e5\u00b9 \u0015#\u00a7(9\u0018\u00bb\u00c0.\u00bb\u00c2\u001ad\u00a6q\u00a2\u00c9\u00cc\u0081\u00c5\u0005?\u00f1;e\u00be\u001c3`\u00a4\u000f\u0013\u0010M\u008b\u0080\u00c6Z\u00b5E\u00e8\u00e5\u00ef\u00e1\u00f2\u00eb&\u00aa]8\u00f4\u00fa\u00fc\u008a\u008d\u00basF\u009b\u00ca\u009e\u00f5\u00f2\u00cb\u009dA\u00c3\u0015\u00ea>\u00ae\u001c\u0093\u001e\t~\u00e6\u00a9J\u00e3!\u00a8\u001eY\u00887d~\u00b1\u00beo\u00b1\u00ab\u00c6\u00031\u00b9^L\u0083\u00f6hl\u008f\u009a\u00d6\u0010\f\u00fd\u00b3\u00a9~\u00fa\t\u00f8U\u0082\u00d9\u0012\u00fa\u0089\f\u00bd\u0018\u00baq\u00b9\u0097g5\u001a\u00c3\u001a\u00f5\u00b0\u0001\u008ef\u00bb1\u008f\u009e\u00a0\u00f9i\u009e\u00a5:\u0010E\u009c!\u00e2\u00b4R\u00d8\u00f8i\u00b6\u008f\u0012pnT\u00b1\u0010\u0013p\u0085\u009d\u00f3\u00a8Zq1\u00ff\u0006m\u00cd\u00dd\u00e4k\u0010*v/\u00bb\u0085\u00a6V\u00b7\u00efHENVO6\u0080 h\u00b1\u00a6.\u000b\u0090\u0000f\u00ec\u0017\u00d3o\u00d30L\u00f8\u00a0\u0017\u000e\u0004E\u0080\u00b8\u00fb\u00ed\u00d9g\u0017\u00e3D\u00be\u0010(\u00f7\u00c9\u00cd\u00de\u00b9&\u00a9G\u00b7\u00c3eL\u0015\u0098:\u009f\u00cf\u00c4\u00f2\u00c7<\u0082c\u00e8\u0001\u00dc\u00bb\"\u00cf2Cf\u00f3\u00bfJ\\'\u00df\u0000\u00b5\u0018\u00c4\u0081\u00ccxz\u00fdg>\u00eaxc\u0005f\u00e18{Ye\u009c\u00edG]\u00c1\b\u0088\u009b\u0017\r\u0087\u0011\u00df\u00fa\u0007\u00d0\u009czQ\u00e5\u00bd\u00a0\u0011\u008e\u008b\u00cc\u000e\u00a5;\u00b6+HandChams\u0018\u00b1\u00d3@\u0097\u00f3\u00d0\u00d7\u0089e\u0095*13\u0095^\u00a7|\u0099\u00f5\u00f8eG\u009b\u0003\u00f6O!\u00d4\u00f9J-n\u00c2\u001fP\u00e6\u00e3\u00d3(A\u0013[\"[\u00ce\u00e2\u00f8o\u00038\u00ca\u0018\nX\u00d8*x\u00a6\u0002\u0089z\u008a<\u00f1\u0010Y1tw\u00f9EJ\u0016\u00c2\u00db%\u0086Lf\u0087\u00c5bZT\u00be\u0004\u00d2\u00bc\u00d6\u0000\u00b8\u00dd\u0017\u00cam|\u00f1\u00f5%\u0019\\\u00d5\u0013(\u0081\u00d4\u00e23\u00db(~+\u00c1\u001d\u0085\u008eq\u0092z\u00e1\u00f9T}$\u00a0\u00dfa\u00e0l\u008d\u007f\u0003\u00b4\u0081\u00f2L\u00a4\u0080\u0087h\u00f1\u0012\u00a3A\u001f \u00fcpJ\u00ab\u0018'\u00b2s\u00de\u00bb*7\u001a\t\u00fb\u00c3\u00a9\u0083\u00f4U*\u00fb\u001b\u008f\u00f7Eu\u00bb\u00fb\u0018\u0096\t\u0019\u00bb:\"\u0091\u00e67\u0085?\"\u00d3\u00d1(d\u0010|\u00acRZ\u00ee\u00c5\u00c8\u0010\u00ddn\u00be\u0002\u00fa\u00011g>\u0083(|#]\u00b8v\u0010\u0085\u00eb\u00b7\u00023\u00bfh\u0012[8\u00e4I\u00de\u00f6\u00af\u0081\u0010*\u0014,\u0001\u00aeq\u0095\u008b\u00bb\u00dc\u00fc\u00c0[l\u00ef\u00e6\u0018\u0093\u00cc\u0097~0\u00c3\u00f6c\u00e7\u00dfH\"z\u0084\u00c9\u00de\u0094b\u000ewY\u0089\u00ac\u00e9\u0010\u00b0!t\u0087\u0099\u00a9\u0015\u00dd\u00a0'\u00e0K\u00cc\u00d34\u0010\u0010wb4\u00dd\u00a0J\u00b2\u0098\u00d7\u0095z\u00f0\\0Rp\u0010Q\u00f7v\u00ba'\u0001\u00ff(O\u00dfc\u00b0\u00950\u00b06\u0010Of\n\u00b7\u008a\u00aek\u0016\u00a4\u00ccym\u00f8\u00be\u0081\u00058\u001cT\u008d0\u00c1\r9\u0082:\u00f9\u0013\u00ee\u00d5\u00b3\u00c9t*\u0013:\u00c8\t\u00c0\u00ac[\u00ec\u00e4$8i*\u009e\u00b0\u00ac)\u00d8^\u009ed\u00bb\u00cb\\\u00fa\u00e7J\u0013`h}\u009d[9\u0097\u00f4\u00ef\u00ff\u007f\u0010\u009e\u0001\u001c\f(>\u0085\u0004e\u00e7E\u00c2\u00abk\u00ebb(\u00ee\u00c4/R\u00a4k_\u009fDp:N\u0096\u00eb\u00a5\u001f3.h\u0004\u00fd\u00d2P\u00d9\u00b3n\u0002\u001bw\u00beX\u0086X#\u00fb\u00e2\u00e4[.\u00bd .d\u0092\u00d1b\u0094\u00b9'\u0085\u00eb{\u00bf\u00ab+\u00c7\u0018\u00aff\u0089\u0007>1\u008e\u00c7\u0094\u0006B\"\u00f9\u001a\u0010A\u0010\u00be$K\u00f0\u0097S\u00b2\u00f6\u0080\n\u00d0n\u00e0\u00fa\u00ee\u008a \u001cj@Zy5\u0084K\u00f9\u008f\u00b1\u0081\u008d\u00b2Ok\u00a2\u00ec\u0004\u007f5e\u001c\u00bd\u00b7Ou\n\u00a0j\u00951\u0010}\u001em\u0082\u00d0\u00f6+\u0097;\u00d7\u009bf\u00df\u00a0\u00efm \u0081\u00eb:?\u00e9\u00fdm\u0089\u00fe\u00d7\u00c4\u0002\u00891g5\u008dv\u0006\u00d5\u0016\u00c3\u00e4\u00f7\u00b2\u00b6%\r\u00be\u0019j@('\u00ae\u00bd\u000b\u00f3f\u001d=\u00de\u00d2TD\u00d5\u0086w\u00127\u008a\u00d2\u008ds$\u00f8\u0094\u008b&\rw\u00e9AQ=)\u0081\u008e\u00af'(/\u00ce".length();
                        var14_13 = 24;
                        var13_14 = -1;
lbl27:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_14;
                            EnumHolder136 = var15_11.substring(ReflectionUtil156, ReflectionUtil156 + var14_13);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl32:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = NoSlow.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            var15_11 = "\u0083\u00a2\u00dc\u00b5\u00aa7FK\u0014\"\u00c0\"m\u00a8\u009d\u00a4#'\u0092\u001c\u00a0\u00c5\u00b8\u00bd\u0018D\u008f\r\u00c3\u009a\u0080\u0080\u00d0\u00e6\u00aaj\u00f7\u00a3I\u00c3\b\u00e2\u00fa\u0093\u0088\u00a2\u008f\u00f8\u00e3";
                            var17_12 = "\u0083\u00a2\u00dc\u00b5\u00aa7FK\u0014\"\u00c0\"m\u00a8\u009d\u00a4#'\u0092\u001c\u00a0\u00c5\u00b8\u00bd\u0018D\u008f\r\u00c3\u009a\u0080\u0080\u00d0\u00e6\u00aaj\u00f7\u00a3I\u00c3\b\u00e2\u00fa\u0093\u0088\u00a2\u008f\u00f8\u00e3".length();
                            var14_13 = 24;
                            var13_14 = -1;
lbl41:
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
lbl46:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = NoSlow.b(var19_15).intern();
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
lbl58:
                        // 1 sources

                        ** continue;
                    }
                }
                NoSlow.f = var18_9;
                NoSlow.i = new String[48];
                NoSlow.x = new HashMap<K, V>(13);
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
                var6_18 = new long[19];
                var3_19 = 0;
                var4_20 = "\u0005\u0019d-\u008bj^O\u009a\u00a4\u00f5\u00f8YZ\u0017\u00c8\u00fe\u0099\u00eaO]\u009by\u00c8\u0000N\u0013GhLL\u00b8\u001d\u00f7^\u00db\u00f8\u0091nm\u009cC\u000en\u0084tj\u00ed\u00ed'\u00a4=s\u0095\u00b4\u00ee\u00a6\u00afd(vJVUH\u00dd\u00ef\u00eb\u0006@\u00f3\u00a7\u00f0\u0093QL\u0010\u00c64\u00b2\u0017\u009a;y\u008fT\u00b7\u00e1\u000bJ\u00c7[\u00e1\u00bbp\u0085CE\u00e2P\u0095\u00bf\u00b6kL\u001b\u00e5/\u00c8\u007f\u008e\u00f3\u00beG\u0089{\u00cd\u00ae4q\u0004*\u00d8v:\u00bc/CGxW1\u00aa\u0016>\u00ef";
                var5_21 = "\u0005\u0019d-\u008bj^O\u009a\u00a4\u00f5\u00f8YZ\u0017\u00c8\u00fe\u0099\u00eaO]\u009by\u00c8\u0000N\u0013GhLL\u00b8\u001d\u00f7^\u00db\u00f8\u0091nm\u009cC\u000en\u0084tj\u00ed\u00ed'\u00a4=s\u0095\u00b4\u00ee\u00a6\u00afd(vJVUH\u00dd\u00ef\u00eb\u0006@\u00f3\u00a7\u00f0\u0093QL\u0010\u00c64\u00b2\u0017\u009a;y\u008fT\u00b7\u00e1\u000bJ\u00c7[\u00e1\u00bbp\u0085CE\u00e2P\u0095\u00bf\u00b6kL\u001b\u00e5/\u00c8\u007f\u008e\u00f3\u00beG\u0089{\u00cd\u00ae4q\u0004*\u00d8v:\u00bc/CGxW1\u00aa\u0016>\u00ef".length();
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
lbl85:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_22 < var5_21) ** continue;
                    var4_20 = "\u0016}$Z\u00f3\u000f\u00c9k\u0004\u00ce:y'W\u009d\u0080";
                    var5_21 = "\u0016}$Z\u00f3\u000f\u00c9k\u0004\u00ce:y'W\u009d\u0080".length();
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
lbl98:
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
lbl111:
                // 1 sources

                ** continue;
            }
        }
        NoSlow.r = var6_18;
        NoSlow.v = new Integer[19];
        6358342794115427217L ^ var20;
        var34_26 = new KProperty[15];
        5746142916626788451L ^ var20;
        5082481715953697439L ^ var20;
        var34_26[0] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "mode", "getMode()Lsu/catlean/EnumHolder66;", 0));
        7902913350158931904L ^ var20;
        3862417254235423267L ^ var20;
        var34_26[1] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "limitPackets", "getLimitPackets()Z", 0));
        7549276590525798385L ^ var20;
        8316204119821673200L ^ var20;
        var34_26[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "delay", "getDelay()I", 0));
        7233840181770953821L ^ var20;
        7799245475208615763L ^ var20;
        var34_26[3] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "mainHand", "getMainHand()Z", 0));
        2943671889515826040L ^ var20;
        2857997626165107447L ^ var20;
        var34_26[4] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "selection", "getSelection()Lsu/catlean/SettingGroup;", 0));
        7787352644815666544L ^ var20;
        6256792136842336079L ^ var20;
        var34_26[5] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "food", "getFood()Z", 0));
        326306588122332741L ^ var20;
        952331559271721993L ^ var20;
        6940313858165676304L ^ var20;
        var34_26[6] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "projectiles", "getProjectiles()Z", 0));
        3717159547626223856L ^ var20;
        7048081584811276594L ^ var20;
        911214871393376111L ^ var20;
        var34_26[7] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "shield", "getShield()Z", 0));
        2367699986959622278L ^ var20;
        2395781982909345286L ^ var20;
        8469809725542254031L ^ var20;
        var34_26[8] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "soulSand", "getSoulSand()Z", 0));
        7274020454456575394L ^ var20;
        1995548573990933860L ^ var20;
        622142552763136973L ^ var20;
        var34_26[9] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "honey", "getHoney()Z", 0));
        4327702065995833885L ^ var20;
        1334685901464706889L ^ var20;
        2291191858065183047L ^ var20;
        var34_26[10] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "slime", "getSlime()Z", 0));
        130651548192222387L ^ var20;
        2166594189598242813L ^ var20;
        1229394922795256151L ^ var20;
        var34_26[11] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "ice", "getIce()Z", 0));
        5318953014121870715L ^ var20;
        9176097576671443698L ^ var20;
        1981072329727770119L ^ var20;
        var34_26[12] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "sweetBerryBush", "getSweetBerryBush()Z", 0));
        1400548088601134910L ^ var20;
        7001031216185722371L ^ var20;
        7330774247474293443L ^ var20;
        var34_26[13] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "sneak", "getSneak()Z", 0));
        3674171913790246331L ^ var20;
        1473929837061381735L ^ var20;
        3213695846679298807L ^ var20;
        var34_26[14] = Reflection.property1(new PropertyReference1Impl(NoSlow.class, "crawl", "getCrawl()Z", 0));
        NoSlow.V = var34_26;
        NoSlow.M = new NoSlow(var22Fixall);
        8671418395892683183L ^ var20;
        4784444612809153600L ^ var20;
        NoSlow.I = SettingFactory.M((ModuleApi)NoSlow.M, "mode", EnumHolder66.VANILLA, null, null, 12, null, var30_5);
        7347383619656689639L ^ var20;
        NoSlow.O = SettingFactory.R(NoSlow.M, "limit-packets", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, V(), ()Ljava/lang/Boolean;)(), 4, var32_6, null);
        8418349653032987991L ^ var20;
        4327702065995833885L ^ var20;
        2367699986959622278L ^ var20;
        NoSlow.z = SettingFactory.o(NoSlow.M, "delay", 3, new IntRange(1, 10), var24_2, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f(), ()Ljava/lang/Boolean;)(), 8, null);
        1586705483854425586L ^ var20;
        4784444612809153600L ^ var20;
        NoSlow.T = SettingFactory.R(NoSlow.M, "main-hand", true, null, null, 12, var32_6, null);
        2746882819317173309L ^ var20;
        NoSlow.l = SettingFactory.G(NoSlow.M, "selection", EnumHolder108.BOOLS, null, var28_4, 4, null);
        1473950585278353049L ^ var20;
        2367699986959622278L ^ var20;
        NoSlow.k = SettingFactory.R(NoSlow.M, "food", true, NoSlow.M.A(var26_3), null, 8, var32_6, null);
        749686295694190884L ^ var20;
        2367699986959622278L ^ var20;
        NoSlow.s = SettingFactory.R(NoSlow.M, "projectiles", true, NoSlow.M.A(var26_3), null, 8, var32_6, null);
        7041870536725780332L ^ var20;
        2367699986959622278L ^ var20;
        NoSlow.n = SettingFactory.R(NoSlow.M, "shield", true, NoSlow.M.A(var26_3), null, 8, var32_6, null);
        5779323999912287404L ^ var20;
        2367699986959622278L ^ var20;
        NoSlow.t = SettingFactory.R(NoSlow.M, "soul-sand", true, NoSlow.M.A(var26_3), null, 8, var32_6, null);
        3054206251489697251L ^ var20;
        2367699986959622278L ^ var20;
        NoSlow.R = SettingFactory.R(NoSlow.M, "honey", true, NoSlow.M.A(var26_3), null, 8, var32_6, null);
        3880727743732091791L ^ var20;
        2367699986959622278L ^ var20;
        NoSlow.w = SettingFactory.R(NoSlow.M, "slime", true, NoSlow.M.A(var26_3), null, 8, var32_6, null);
        6947027100654522906L ^ var20;
        2367699986959622278L ^ var20;
        NoSlow.b = SettingFactory.R(NoSlow.M, "ice", true, NoSlow.M.A(var26_3), null, 8, var32_6, null);
        6231121824634408454L ^ var20;
        2367699986959622278L ^ var20;
        NoSlow.g = SettingFactory.R(NoSlow.M, "sweet-berry-bush", true, NoSlow.M.A(var26_3), null, 8, var32_6, null);
        191509579604633790L ^ var20;
        2367699986959622278L ^ var20;
        NoSlow.J = SettingFactory.R(NoSlow.M, "sneak", false, NoSlow.M.A(var26_3), null, 8, var32_6, null);
        1456263222488987291L ^ var20;
        2367699986959622278L ^ var20;
        NoSlow.Y = SettingFactory.R(NoSlow.M, "crawl", false, NoSlow.M.A(var26_3), null, 8, var32_6, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2C49;
        if (i[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])q.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/NoSlow", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = f[n11].getBytes("ISO-8859-1");
            NoSlow.i[n11] = NoSlow.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = NoSlow.a(n10, l10);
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
            throw new RuntimeException("su/catlean/NoSlow" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x207C;
        if (v[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = r[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])x.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    x.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/NoSlow", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            NoSlow.v[n11] = n12;
        }
        return v[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = NoSlow.b(n10, l10);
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
            throw new RuntimeException("su/catlean/NoSlow" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NoSlow.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NoSlow.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

