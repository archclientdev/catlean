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
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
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
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.listener.ClientCommonPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.RenderUtil01;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.AfterElytraEvent;
import su.catlean.api.event.events.player.EventPlayerTravel;
import su.catlean.api.event.events.player.EventPostPlayerTravel;
import su.catlean.api.event.events.player.FallFlyingEvent;
import su.catlean.api.event.events.player.JumpEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PreElytraEvent;
import su.catlean.api.event.events.player.SetPoseEvent;
import su.catlean.api.event.events.player.ShouldStopSprintingEvent;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.KeyMappingAccessor;
import su.catlean.mixins.accessors.LivingEntityAccessor;
import su.catlean.mixins.accessors.LocalPlayerAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ElytraSwap;
import su.catlean.InputManager;
import su.catlean.EnumHolder149;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class ElytraRecast
extends ModuleBase {
    @NotNull
    public static final ElytraRecast N;
    static final KProperty[] I;
    @NotNull
    private static final BooleanSetting o;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final LambdaFn41 C;
    @NotNull
    private static final BooleanSetting A;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final LambdaFn33 s;
    @NotNull
    private static final BooleanSetting Q;
    private static float l;
    private static float y;
    private static float V;
    private static float b;
    private static float P;
    private static boolean X;
    private static boolean K;
    private static boolean u;
    private static boolean e;
    private static int f;
    @NotNull
    private static final Queue R;
    @NotNull
    private static final Queue n;
    @NotNull
    private static final LinkedList d;
    @NotNull
    private static final LinkedList m;
    private static boolean Y;
    private static double k;
    private static final long g;
    private static final String[] i;
    private static final String[] q;
    private static final Map r;
    private static final long[] t;
    private static final Integer[] v;
    private static final Map w;

    private ElytraRecast(long l10) {
        long l11 = (l10 = g ^ l10) ^ 0x76C3B44A38E2L;
        long cfr_ignored_0 = 0x2F1596A9F740EDC7L ^ l10;
        super(l11, "elytra-recast", CategoryRegistry.E(), null, 4, null);
    }

    private final boolean L(int n10, char c10, short s10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ g;
        long l11 = l10 ^ 0x74600E55FEC9L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)o.k((short)n11, this, I[0], (short)n12, n13);
    }

    private final void P(long l10, boolean bl2) {
        long l11 = (l10 = g ^ l10) ^ 0x3E3713FD4777L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        o.P(this, n10, I[0], (short)n11, bl2, (short)n12);
    }

    private final boolean t(long l10) {
        long l11 = (l10 = g ^ l10) ^ 0xC78577542A2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, I[1], (short)n11, n12);
    }

    private final void t(boolean bl2, long l10) {
        long l11 = (l10 = g ^ l10) ^ 0x6B02BE290B02L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        c.P(this, n10, I[1], (short)n11, bl2, (short)n12);
    }

    private final EnumHolder149 M(long l10) {
        long l11 = (l10 = g ^ l10) ^ 0x6E8D449D90A9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder149)((Object)C.k((short)n10, this, I[WatermarkWidget], (short)n11, n12));
    }

    private final void m(long l10, EnumHolder149 xe2) {
        long l11 = (l10 = g ^ l10) ^ 0x75FB07BDA158L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        C.P(this, n10, I[WatermarkWidget], (short)n11, (Object)xe2, (short)n12);
    }

    private final boolean I(long l10) {
        long l11 = (l10 = g ^ l10) ^ 0x39DB703F4D17L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)A.k((short)n10, this, I[3], (short)n11, n12);
    }

    private final void i(boolean bl2, long l10) {
        long l11 = (l10 = g ^ l10) ^ 0x2A253467B101L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        A.P(this, n10, I[3], (short)n11, bl2, (short)n12);
    }

    private final boolean S(long l10) {
        long l11 = (l10 = g ^ l10) ^ 0x3B65B17A78A8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n10, this, I[4], (short)n11, n12);
    }

    private final void h(boolean bl2, long l10) {
        long l11 = (l10 = g ^ l10) ^ 0x9467314C264L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        x.P(this, n10, I[4], (short)n11, bl2, (short)n12);
    }

    private final float h(int n10, char c10, short s10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ g;
        long l11 = l10 ^ 0x12E2907204E8L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)s.k((short)n11, this, I[5], (short)n12, n13)).floatValue();
    }

    private final void z(float f10, long l10) {
        long l11 = (l10 = g ^ l10) ^ 0x472F8E5E2030L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        s.P(this, n10, I[5], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final boolean m(long l10) {
        long l11 = (l10 = g ^ l10) ^ 0x68FEE28D4F31L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Q.k((short)n10, this, I[ElytraRecast.c("b", (int)26643, (long)(0x70DD4719122CD887L ^ l10))], (short)n11, n12);
    }

    private final void z(int n10, boolean bl2, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ g;
        long l12 = l11 ^ 0x3F9D2ECA2E5EL;
        int n11 = (int)(l12 >>> 32);
        int n12 = (int)(l12 << 32 >>> 48);
        int n13 = (int)(l12 << 48 >>> 48);
        Q.P(this, n11, I[ElytraRecast.c("b", (int)6774, (long)(0x669F446DFEF1FB93L ^ l11))], (short)n12, bl2, (short)n13);
    }

    @Override
    public void n(long l10) {
        block7: {
            block8: {
                long l11 = l10;
                long l12 = l11 ^ 0x5D8B83D8A190L;
                long l13 = l11 ^ 0x7F190925D143L;
                int n10 = (int)(l13 >>> 48);
                int n11 = (int)(l13 << 16 >>> 48);
                int n12 = (int)(l13 << 32 >>> 32);
                e = false;
                CallSite callSite = ReflectionInterop.a("A", (long)-6673683123237298272L, (long)l10);
                try {
                    try {
                        f = 0;
                        if (callSite == null) break block7;
                        if (Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player == null) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    P = Mc.f(l12).getYaw();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            d.clear();
            m.clear();
        }
        try {
            if (l10 > 0L && ReflectionInterop.a("A", (long)-6751506765941201113L, (long)l10) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[4], (long)-6707028251785382061L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow(priority=-10)
    private final void y(PreElytraEvent preElytraEvent) {
        block18: {
            float f10;
            ClientPlayerEntity clientPlayerEntity;
            block20: {
                boolean bl2;
                long l10;
                block19: {
                    String string;
                    int n10;
                    int n11;
                    int n12;
                    int n13;
                    int n14;
                    int n15;
                    block16: {
                        long l11;
                        long l12 = l11 = g ^ 0x24B310780C9L;
                        long l13 = l12 ^ 0xBDEAD4B0ABCL;
                        long l14 = l12 ^ 0x44DB12648CDDL;
                        n15 = (int)(l14 >>> 32);
                        n14 = (int)(l14 << 32 >>> 48);
                        n13 = (int)(l14 << 48 >>> 48);
                        l10 = l12 ^ 0x618066C2792AL;
                        long l15 = l12 ^ 0x22598C4376FCL;
                        n12 = (int)(l15 >>> 32);
                        n11 = (int)(l15 << 32 >>> 48);
                        n10 = (int)(l15 << 48 >>> 48);
                        y = Mc.f(l10).getYaw();
                        string = "[Lsu.catlean.ModuleBase;@510e4d79";
                        try {
                            block17: {
                                try {
                                    try {
                                        try {
                                            bl2 = this.S(l13);
                                            if (string == null) break block16;
                                            if (bl2) break block17;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl2 = this.L(n15, (char)n14, (short)n13);
                                        if (string == null) break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (!bl2) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            bl2 = Mc.f(l10).isGliding();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (string == null) break block19;
                                if (!bl2) break block18;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            l = Mc.f(l10).getPitch();
                            clientPlayerEntity = Mc.f(l10);
                            f10 = this.h(n12, (char)n11, (short)n10);
                            if (string == null) break block20;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        clientPlayerEntity.setPitch(f10);
                        bl2 = this.L(n15, (char)n14, (short)n13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (!bl2) break block18;
                    clientPlayerEntity = Mc.f(l10);
                    f10 = P;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            clientPlayerEntity.setYaw(f10);
        }
    }

    @Flow(priority=-10)
    private final void I(AfterElytraEvent afterElytraEvent) {
        block14: {
            ClientPlayerEntity clientPlayerEntity;
            block15: {
                boolean bl2;
                long l10;
                block12: {
                    long l11;
                    long l12 = l11 = g ^ 0x66FEC7FA03DDL;
                    long l13 = l12 ^ 0x6F6B5BB689A8L;
                    long l14 = l12 ^ 0x206EE4990FC9L;
                    int n10 = (int)(l14 >>> 32);
                    int n11 = (int)(l14 << 32 >>> 48);
                    int n12 = (int)(l14 << 48 >>> 48);
                    l10 = l12 ^ 0x535903FFA3EL;
                    String string = "[Lsu.catlean.ModuleBase;@510e4d79";
                    try {
                        try {
                            block13: {
                                try {
                                    try {
                                        try {
                                            bl2 = this.S(l13);
                                            if (string == null) break block12;
                                            if (bl2) break block13;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl2 = this.L(n10, (char)n11, (short)n12);
                                        if (string == null) break block12;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (!bl2) break block14;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            clientPlayerEntity = Mc.f(l10);
                            if (string == null) break block15;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = clientPlayerEntity.isGliding();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (!bl2) break block14;
                    Mc.f(l10).setPitch(l);
                    clientPlayerEntity = Mc.f(l10);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            clientPlayerEntity.setYaw(y);
        }
    }

    @Flow
    public final void k(@NotNull EventPlayerTravel e10) {
        block8: {
            boolean bl2;
            int n10;
            int n11;
            int n12;
            long l10;
            block7: {
                long l11;
                long l12 = l11 = g ^ 0x44CEFD4F21D0L;
                long l13 = l12 ^ 0x25EDE2C2DC4L;
                int n13 = (int)(l13 >>> 32);
                int n14 = (int)(l13 << 32 >>> 48);
                int n15 = (int)(l13 << 48 >>> 48);
                l10 = l12 ^ 0x2705AA8AD833L;
                long l14 = l12 ^ 0x64DC400BD7E5L;
                n12 = (int)(l14 >>> 32);
                n11 = (int)(l14 << 32 >>> 48);
                n10 = (int)(l14 << 48 >>> 48);
                long l15 = l12 ^ 0x576D9B4B5114L;
                Intrinsics.checkNotNullParameter(e10, "e");
                String string = "[Lsu.catlean.ModuleBase;@510e4d79";
                try {
                    try {
                        bl2 = this.L(n13, (char)n14, (short)n15);
                        if (string == null) break block7;
                        if (!bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = this.O(l15);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2) {
                    V = Mc.f(l10).getYaw();
                    b = Mc.f(l10).getPitch();
                    Mc.f(l10).setPitch(this.h(n12, (char)n11, (short)n10));
                    Mc.f(l10).setYaw(P);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    public final void h(@NotNull EventPostPlayerTravel e10) {
        block8: {
            boolean bl2;
            long l10;
            block7: {
                long l11;
                long l12 = l11 = g ^ 0x568EE857719AL;
                long l13 = l12 ^ 0x101ECB347D8EL;
                int n10 = (int)(l13 >>> 32);
                int n11 = (int)(l13 << 32 >>> 48);
                int n12 = (int)(l13 << 48 >>> 48);
                l10 = l12 ^ 0x3545BF928879L;
                long l14 = l12 ^ 0x452D8E53015EL;
                Intrinsics.checkNotNullParameter(e10, "e");
                String string = "[Lsu.catlean.ModuleBase;@510e4d79";
                try {
                    try {
                        bl2 = this.L(n10, (char)n11, (short)n12);
                        if (string == null) break block7;
                        if (!bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = this.O(l14);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2) {
                    Mc.f(l10).setYaw(V);
                    Mc.f(l10).setPitch(b);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow(priority=-10)
    private final void c(JumpEvent jumpEvent) {
        block5: {
            block4: {
                long l10 = g ^ 0x7DC57D0CC2F4L;
                long l11 = l10 ^ 0x3B555E6FCEE0L;
                int n10 = (int)(l11 >>> 32);
                int n11 = (int)(l11 << 32 >>> 48);
                int n12 = (int)(l11 << 48 >>> 48);
                String string = "[Lsu.catlean.ModuleBase;@510e4d79";
                try {
                    try {
                        if (string == null) break block4;
                        if (!this.L(n10, (char)n11, (short)n12)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    jumpEvent.setYaw(P);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            jumpEvent.cancel();
        }
    }

    @Flow
    private final void A(FallFlyingEvent fallFlyingEvent) {
        block18: {
            boolean bl2;
            block19: {
                boolean bl3;
                block20: {
                    boolean bl4;
                    String string;
                    long l10;
                    block16: {
                        long l11;
                        long l12 = l11 = g ^ 0x41882D9E15F9L;
                        long l13 = l12 ^ 0x7180EFD19EDL;
                        int n10 = (int)(l13 >>> 32);
                        int n11 = (int)(l13 << 32 >>> 48);
                        int n12 = (int)(l13 << 48 >>> 48);
                        l10 = l12 ^ 0x7D396D006E06L;
                        string = "[Lsu.catlean.ModuleBase;@510e4d79";
                        try {
                            block17: {
                                try {
                                    try {
                                        try {
                                            bl4 = this.L(n10, (char)n11, (short)n12);
                                            if (string == null) break block16;
                                            if (!bl4) break block17;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (!X) break block18;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    fallFlyingEvent.setValue(true);
                                    fallFlyingEvent.cancel();
                                    if (string != null) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            bl4 = fallFlyingEvent.getValue();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl3 = bl4;
                    try {
                        try {
                            try {
                                try {
                                    bl2 = X;
                                    if (string == null) break block19;
                                    if (!bl2) break block20;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl2 = bl3;
                                if (string == null) break block19;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (bl2) break block20;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        fallFlyingEvent.setValue(this.W(l10));
                        fallFlyingEvent.cancel();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = bl3;
            }
            X = bl2;
        }
    }

    @Flow
    private final void b(ShouldStopSprintingEvent shouldStopSprintingEvent) {
        long l10 = g ^ 0x4655A2D7491EL;
        long l11 = l10 ^ 0x76EC21ED34D6L;
        try {
            if (this.Q(l11)) {
                shouldStopSprintingEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void M(SetPoseEvent setPoseEvent) {
        block12: {
            boolean bl2;
            block13: {
                String string;
                int n10;
                int n11;
                int n12;
                block11: {
                    long l10;
                    long l11 = l10 = g ^ 0x1E6B80A9210L;
                    long l12 = l11 ^ 0xACDE5032DDAL;
                    long l13 = l11 ^ 0x47769B699E04L;
                    n12 = (int)(l13 >>> 32);
                    n11 = (int)(l13 << 32 >>> 48);
                    n10 = (int)(l13 << 48 >>> 48);
                    long l14 = l11 ^ 0x315F3B30EFD8L;
                    string = "[Lsu.catlean.ModuleBase;@510e4d79";
                    try {
                        try {
                            bl2 = this.Q(l14);
                            if (string == null) break block11;
                            if (!bl2) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = this.I(l12);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (string == null) break block13;
                        if (!bl2) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = this.L(n12, (char)n11, (short)n10);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2) {
                    setPoseEvent.cancel();
                    setPoseEvent.setPose(EntityPose.STANDING);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void O(PlayerUpdateEvent var1Fixall) {
        block75: {
            block70: {
                block77: {
                    block76: {
                        block71: {
                            block72: {
                                block73: {
                                    block74: {
                                        block69: {
                                            block67: {
                                                block68: {
                                                    block66: {
                                                        block64: {
                                                            block65: {
                                                                block62: {
                                                                    block63: {
                                                                        block58: {
                                                                            block59: {
                                                                                block61: {
                                                                                    block60: {
                                                                                        block54: {
                                                                                            block55: {
                                                                                                block57: {
                                                                                                    block56: {
                                                                                                        block53: {
                                                                                                            EnumHolder135 = var2_2 = ElytraRecast.g ^ 109965562778175L;
                                                                                                            var4_3 = EnumHolder135 ^ 48407342289156L;
                                                                                                            var6_4 = EnumHolder135 ^ 86139860274558L;
                                                                                                            Proxy = EnumHolder135 ^ 38016788569643L;
                                                                                                            var8_5 = (int)(Proxy >>> 32);
                                                                                                            var9_6 = (int)(Proxy << 32 >>> 48);
                                                                                                            var10_7 = (int)(Proxy << 48 >>> 48);
                                                                                                            var11_8 = EnumHolder135 ^ 93161488969719L;
                                                                                                            var13_9 = EnumHolder135 ^ 8555802094556L;
                                                                                                            var15_10 = EnumHolder135 ^ 61755577634671L;
                                                                                                            var17_11 = EnumHolder135 ^ 97521977321920L;
                                                                                                            ShaderManager = EnumHolder135 ^ 41070749948687L;
                                                                                                            var19_12 = (int)(ShaderManager >>> 48);
                                                                                                            var20_13 = (int)(ShaderManager << 16 >>> 48);
                                                                                                            var21_14 = (int)(ShaderManager << 32 >>> 32);
                                                                                                            var22_15 = EnumHolder135 ^ 103538882740003L;
                                                                                                            var24_16 = EnumHolder135 ^ 120494334548042L;
                                                                                                            var26_17 = EnumHolder135 ^ 91864704602488L;
                                                                                                            Internal36 = EnumHolder135 ^ 74843681350666L;
                                                                                                            var28_18 = (int)(Internal36 >>> 32);
                                                                                                            var29_19 = (int)(Internal36 << 32 >>> 48);
                                                                                                            var30_20 = (int)(Internal36 << 48 >>> 48);
                                                                                                            var31_21 = EnumHolder135 ^ 132842865208621L;
                                                                                                            var33_22 = EnumHolder135 ^ 23490293644753L;
                                                                                                            var35_23 = "[Lsu.catlean.ModuleBase;@510e4d79";
                                                                                                            try {
                                                                                                                try {
                                                                                                                    ReflectionUtil156 = this.S(var24_16);
                                                                                                                    if (var35_23 == null) break block53;
                                                                                                                    if (ReflectionUtil156 == 0) {
                                                                                                                    }
                                                                                                                    ** GOTO lbl60
                                                                                                                }
                                                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                ReflectionUtil156 = (int)this.L(var8_5, (char)var9_6, (short)var10_7);
                                                                                                            }
                                                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (var35_23 == null) break block54;
                                                                                                                    if (ReflectionUtil156 == 0) break block55;
                                                                                                                }
                                                                                                                catch (NumberFormatException ReflectionUtil157) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
lbl60:
                                                                                                                // WatermarkWidget sources

                                                                                                                RenderUtil08 = InputManager.Z;
                                                                                                                ItemUtil10 = v10;
                                                                                                                v11 = v10;
                                                                                                                if (!this.L(var8_5, (char)var9_6, (short)var10_7)) break block56;
                                                                                                            }
                                                                                                            catch (NumberFormatException v12) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            v13 = ElytraRecast.P;
                                                                                                            break block57;
                                                                                                        }
                                                                                                        catch (NumberFormatException v14) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    v13 = Mc.f(var13_9).getYaw();
                                                                                                }
                                                                                                298505678472476631L ^ var2_2;
                                                                                                v9(v13, this.h(var28_18, (char)var29_19, (short)var30_20), var31_21, false, null, 12, null);
                                                                                                6782887583436817984L ^ var2_2;
                                                                                                RenderUtil08.j(var4_3, v11, 201);
                                                                                            }
                                                                                            ReflectionUtil156 = ElytraRecast.f;
                                                                                        }
                                                                                        try {
                                                                                            if (var35_23 == null) break block58;
                                                                                            if (ReflectionUtil156 <= 0) break block59;
                                                                                        }
                                                                                        catch (NumberFormatException v15) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        var36_24 = ElytraRecast.f;
                                                                                        try {
                                                                                            try {
                                                                                                ElytraRecast.f = var36_24 + -1;
                                                                                                Mc.H((short)((short)var19_12), (short)((short)var20_13), (int)var21_14).options.jumpKey.setPressed(false);
                                                                                                Mc.H((short)((short)var19_12), (short)((short)var20_13), (int)var21_14).options.forwardKey.setPressed(false);
                                                                                                Mc.H((short)((short)var19_12), (short)((short)var20_13), (int)var21_14).options.sprintKey.setPressed(false);
                                                                                                this.A(var15_10);
                                                                                                this.x(var22_15);
                                                                                                this.V(var33_22);
                                                                                                this.r(var26_17);
                                                                                                ElytraRecast.P = Mc.f(var13_9).getYaw();
                                                                                                ElytraRecast.X = false;
                                                                                                ElytraRecast.K = false;
                                                                                                v16 = Mc.f(var13_9);
                                                                                                if (var35_23 == null) break block60;
                                                                                                if (!v16.isGliding()) break block61;
                                                                                            }
                                                                                            catch (NumberFormatException v17) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            v16 = Mc.f(var13_9);
                                                                                        }
                                                                                        catch (NumberFormatException v18) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    v16.stopGliding();
                                                                                }
                                                                                return;
                                                                            }
                                                                            ReflectionUtil156 = (int)this.Q(var11_8);
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (var35_23 == null) break block62;
                                                                                if (ReflectionUtil156 != 0) break block63;
                                                                            }
                                                                            catch (NumberFormatException v19) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            this.A(var15_10);
                                                                            this.x(var22_15);
                                                                            ElytraRecast.X = false;
                                                                            ElytraRecast.u = false;
                                                                            return;
                                                                        }
                                                                        catch (NumberFormatException v20) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        Mc.f(var13_9).setSprinting(true);
                                                                        Mc.H((short)((short)var19_12), (short)((short)var20_13), (int)var21_14).options.jumpKey.setPressed(true);
                                                                        Mc.H((short)((short)var19_12), (short)((short)var20_13), (int)var21_14).options.forwardKey.setPressed(true);
                                                                        Mc.H((short)((short)var19_12), (short)((short)var20_13), (int)var21_14).options.sprintKey.setPressed(true);
                                                                        v21 = MovementEngine.v.s();
                                                                        if (var35_23 == null) break block64;
                                                                        cfr_temp_0 = v21 - 1.0;
                                                                        ReflectionUtil156 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                    }
                                                                    catch (NumberFormatException v22) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    if (ReflectionUtil156 <= 0) break block65;
                                                                    v23 = 0.0f;
                                                                    break block66;
                                                                }
                                                                catch (NumberFormatException v24) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            v21 = MovementEngine.v.s();
                                                        }
                                                        v23 = (float)v21;
                                                    }
                                                    var36_25 = v23;
                                                    try {
                                                        try {
                                                            v25 = Mc.f(var13_9).isOnGround();
                                                            if (var35_23 == null) break block67;
                                                            if (v25 == 0) break block68;
                                                        }
                                                        catch (NumberFormatException v26) {
                                                            throw new NumberFormatException();
                                                        }
                                                        ElytraRecast.u = false;
                                                    }
                                                    catch (NumberFormatException v27) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v25 = (cfr_tempFixall = var36_25 - 0.0f) == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                            }
                                            try {
                                                if (var35_23 == null) break block69;
                                                if (v25 <= 0) break block70;
                                            }
                                            catch (NumberFormatException v28) {
                                                throw new NumberFormatException();
                                            }
                                            v25 = (int)ElytraRecast.u;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (var35_23 == null) break block71;
                                                                if (v25 != 0) break block72;
                                                            }
                                                            catch (NumberFormatException v29) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v25 = (int)this.T(var6_4);
                                                            if (var35_23 == null) break block71;
                                                        }
                                                        catch (NumberFormatException v30) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (v25 == 0) break block72;
                                                    }
                                                    catch (NumberFormatException v31) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v32 = ElytraRecast.n.size();
                                                    if (var35_23 == null) break block73;
                                                }
                                                catch (NumberFormatException v33) {
                                                    throw new NumberFormatException();
                                                }
                                                8864590620257427175L ^ var2_2;
                                                if (v32 <= 20) break block74;
                                            }
                                            catch (NumberFormatException v34) {
                                                throw new NumberFormatException();
                                            }
                                            this.x(var22_15);
                                            Mc.f(var13_9).stopGliding();
                                            ElytraRecast.X = false;
                                        }
                                        catch (NumberFormatException v35) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    this.A(var15_10);
                                    v32 = 1;
                                }
                                ElytraRecast.u = v32;
                            }
                            try {
                                v36 = Mc.f(var13_9);
                                if (var35_23 == null) break block75;
                                v25 = (int)v36.isGliding();
                            }
                            catch (NumberFormatException v37) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    if (v25 != 0) break block70;
                                    v38 = ElytraRecast.X;
                                    if (var35_23 == null) break block76;
                                }
                                catch (NumberFormatException v39) {
                                    throw new NumberFormatException();
                                }
                                if (v38) break block70;
                            }
                            catch (NumberFormatException v40) {
                                throw new NumberFormatException();
                            }
                            v38 = this.W(var17_11);
                        }
                        catch (NumberFormatException v41) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (var35_23 == null) break block77;
                        if (!v38) break block70;
                    }
                    catch (NumberFormatException v42) {
                        throw new NumberFormatException();
                    }
                    v38 = true;
                }
                ElytraRecast.X = v38;
            }
            v43 = Mc.f(var13_9);
            v36 = v43;
            7450686034326245953L ^ var2_2;
            Intrinsics.checkNotNull(v43, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.LivingEntityAccessor");
        }
        ((LivingEntityAccessor)v36).setLastJumpCooldown(0);
    }

    @Flow
    private final void Z(ReceivePacket receivePacket) {
        block39: {
            boolean bl2;
            String string;
            long l10;
            block41: {
                long l11;
                block40: {
                    block38: {
                        long l12;
                        block36: {
                            block37: {
                                long l13;
                                block34: {
                                    block35: {
                                        long l14 = l10 = g ^ 0x679A37F58FFEL;
                                        long l15 = l14 ^ 0x5DB26BE862E2L;
                                        l13 = l14 ^ 0x6CB16AFC3034L;
                                        l11 = l14 ^ 0x4DCE927ED0BFL;
                                        long l16 = l14 ^ 0x3BB3FAFF92AEL;
                                        l12 = l14 ^ 0x4516030761DL;
                                        string = "[Lsu.catlean.ModuleBase;@510e4d79";
                                        try {
                                            try {
                                                bl2 = receivePacket.getPacket() instanceof PlayerPositionLookS2CPacket;
                                                if (string == null) break block34;
                                                if (!bl2) break block35;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            X = false;
                                            K = false;
                                            long cfr_ignored_0 = 0x1A28FAD607F6A86FL ^ l10;
                                            f = 60;
                                            this.A(l16);
                                            this.x(l15);
                                            Mc.f(l12).stopGliding();
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    bl2 = receivePacket.getPacket() instanceof EntityTrackerUpdateS2CPacket;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (string == null) break block36;
                                                                if (!bl2) break block37;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            bl2 = Mc.f(l12).isGliding();
                                                            if (string == null) break block36;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (!bl2) break block37;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    bl2 = X;
                                                    if (string == null) break block36;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                if (!bl2) break block37;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            bl2 = this.I(l13);
                                            if (string == null) break block36;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (!bl2) break block37;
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
                            bl2 = receivePacket.getPacket() instanceof CommonPingS2CPacket;
                        }
                        try {
                            try {
                                if (string == null) break block38;
                                if (!bl2) break block39;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = Mc.f(l12).isGliding();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (string == null) break block40;
                        if (!bl2) break block39;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = X;
                }
                try {
                    try {
                        if (string == null) break block41;
                        if (!bl2) break block39;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = this.T(l11);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                try {
                    if (string == null || !bl2) break block39;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                receivePacket.cancel();
                Packet<?> packet = receivePacket.getPacket();
                long cfr_ignoredFixall = 0x6829A93542D7CEEL ^ l10;
                Intrinsics.checkNotNull(packet, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.common.ClientboundPingPacket");
                bl2 = n.add((CommonPingS2CPacket)packet);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void G(SendPacket var1Fixall) {
        block118: {
            block138: {
                block139: {
                    block142: {
                        block140: {
                            block141: {
                                block137: {
                                    block136: {
                                        block134: {
                                            block133: {
                                                block132: {
                                                    block131: {
                                                        block122: {
                                                            block123: {
                                                                block126: {
                                                                    block127: {
                                                                        block130: {
                                                                            block128: {
                                                                                block129: {
                                                                                    block125: {
                                                                                        block124: {
                                                                                            block121: {
                                                                                                block120: {
                                                                                                    block119: {
                                                                                                        block117: {
                                                                                                            block116: {
                                                                                                                block114: {
                                                                                                                    block115: {
                                                                                                                        EnumHolder135 = var2_2 = ElytraRecast.g ^ 110801512287179L;
                                                                                                                        var4_3 = EnumHolder135 ^ 86386175415434L;
                                                                                                                        Proxy = EnumHolder135 ^ 113341930895261L;
                                                                                                                        var6_4 = (int)(Proxy >>> 48);
                                                                                                                        var7_5 = (int)(Proxy << 16 >>> 32);
                                                                                                                        var8_6 = (int)(Proxy << 48 >>> 48);
                                                                                                                        var9_7 = EnumHolder135 ^ 91578594789516L;
                                                                                                                        var11_8 = EnumHolder135 ^ 7759579984424L;
                                                                                                                        var13_9 = EnumHolder135 ^ 62365432064447L;
                                                                                                                        var15_10 = EnumHolder135 ^ 23759290557477L;
                                                                                                                        var17_11 = "[Lsu.catlean.ModuleBase;@510e4d79";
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
                                                                                                                                                                ShaderManager = this;
                                                                                                                                                                if (var17_11 == null) break block114;
                                                                                                                                                                if (ShaderManager.M(var13_9) != EnumHolder149.FULL) break block115;
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException Internal36) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                            ReflectionUtil156 = Mc.f(var11_8).isGliding();
                                                                                                                                                            if (var17_11 == null) break block116;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException EnumHolder136) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        if (!ReflectionUtil156) break block115;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException EnumHolder137) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                    ReflectionUtil156 = ElytraRecast.X;
                                                                                                                                                    if (var17_11 == null) break block116;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException ReflectionUtil157) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                                if (!ReflectionUtil156) break block115;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException RenderUtil08) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                            ReflectionUtil156 = ElytraRecast.e;
                                                                                                                                            if (var17_11 == null) break block116;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException ItemUtil10) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                        if (ReflectionUtil156) break block115;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v10) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                    ReflectionUtil156 = this.T(var4_3);
                                                                                                                                    if (var17_11 == null) break block116;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v11) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                                if (!ReflectionUtil156) break block115;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v12) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            var1Fixall.cancel();
                                                                                                                            ElytraRecast.R.add(var1Fixall.getPacket());
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v13) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    ShaderManager = this;
                                                                                                                }
                                                                                                                ReflectionUtil156 = ShaderManager.T(var4_3);
                                                                                                            }
                                                                                                            try {
                                                                                                                if (var17_11 == null) break block117;
                                                                                                                if (ReflectionUtil156) break block118;
                                                                                                            }
                                                                                                            catch (NumberFormatException v14) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            ReflectionUtil156 = ElytraRecast.e;
                                                                                                        }
                                                                                                        if (ReflectionUtil156) break block118;
                                                                                                        v15 = Mc.f(var11_8);
                                                                                                        2576958567096347669L ^ var2_2;
                                                                                                        Intrinsics.checkNotNull(v15, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.LocalPlayerAccessor");
                                                                                                        var18_12 = ((LocalPlayerAccessor)v15).getLastBaseY();
                                                                                                        try {
                                                                                                            try {
                                                                                                                v16 = ElytraRecast.Y;
                                                                                                                if (var17_11 == null) break block119;
                                                                                                                if (v16 != 0) break block120;
                                                                                                            }
                                                                                                            catch (NumberFormatException v17) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            cfr_temp_0 = this.Y(var18_12) - 0.4;
                                                                                                            v16 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                        }
                                                                                                        catch (NumberFormatException v18) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        if (var17_11 == null) break block121;
                                                                                                        if (v16 < 0) break block120;
                                                                                                    }
                                                                                                    catch (NumberFormatException v19) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    v16 = 1;
                                                                                                    break block121;
                                                                                                }
                                                                                                v16 = 0;
                                                                                            }
                                                                                            var20_13 = v16;
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            v20 = var1Fixall.getPacket() instanceof CommonPongC2SPacket;
                                                                                                            if (var17_11 == null) break block122;
                                                                                                            if (v20 == 0) break block123;
                                                                                                        }
                                                                                                        catch (NumberFormatException v21) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        v20 = ElytraRecast.X;
                                                                                                        if (var17_11 == null) break block124;
                                                                                                    }
                                                                                                    catch (NumberFormatException v22) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    if (v20 != 0) {
                                                                                                    }
                                                                                                    ** GOTO lbl299
                                                                                                }
                                                                                                catch (NumberFormatException v23) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                v20 = Mc.f(var11_8).isGliding();
                                                                                            }
                                                                                            catch (NumberFormatException v24) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                if (var17_11 == null) break block125;
                                                                                                if (v20 != 0) {
                                                                                                }
                                                                                                ** GOTO lbl299
                                                                                            }
                                                                                            catch (NumberFormatException v25) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            v20 = (int)Mc.i((char)var6_4, var7_5, (short)var8_6).isSpaceEmpty(Mc.f(var11_8).getBoundingBox().offset(0.0, -1.0, 0.0));
                                                                                        }
                                                                                        catch (NumberFormatException v26) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        if (var17_11 == null) break block126;
                                                                                                        if (v20 != 0) break block127;
                                                                                                    }
                                                                                                    catch (NumberFormatException v27) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    v20 = (int)ElytraRecast.Y;
                                                                                                    if (var17_11 == null) break block128;
                                                                                                }
                                                                                                catch (NumberFormatException v28) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                if (v20 == 0) break block129;
                                                                                            }
                                                                                            catch (NumberFormatException v29) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            cfr_tempFixall = this.Y(var18_12) - 0.8;
                                                                                            v30 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                            if (var17_11 == null) break block130;
                                                                                        }
                                                                                        catch (NumberFormatException v31) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        if (v30 >= 0) {
                                                                                        }
                                                                                        ** GOTO lbl266
                                                                                    }
                                                                                    catch (NumberFormatException v32) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                v20 = (int)ElytraRecast.Y;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            if (var17_11 == null) break block126;
                                                                                            if (v20 != 0) break block127;
                                                                                        }
                                                                                        catch (NumberFormatException v33) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        cfr_temp_2 = this.Y(var18_12) - 0.4;
                                                                                        v20 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                                                        if (var17_11 == null) break block126;
                                                                                    }
                                                                                    catch (NumberFormatException v34) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    if (v20 >= 0) break block127;
                                                                                }
                                                                                catch (NumberFormatException v35) {
                                                                                    throw new NumberFormatException();
                                                                                }
lbl266:
                                                                                // WatermarkWidget sources

                                                                                v36 = var1Fixall.getPacket();
                                                                                4855345886458107157L ^ var2_2;
                                                                                Intrinsics.checkNotNull(v36, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.common.ServerboundPongPacket");
                                                                                v30 = (double)ElytraRecast.d.add((CommonPongC2SPacket)v36);
                                                                            }
                                                                            catch (NumberFormatException v37) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        var1Fixall.cancel();
                                                                    }
                                                                    v20 = var20_13;
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (var17_11 == null) break block122;
                                                                            if (v20 == 0) break block123;
                                                                        }
                                                                        catch (NumberFormatException v38) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        this.r(var9_7);
                                                                        if (var17_11 != null) break block123;
                                                                    }
                                                                    catch (NumberFormatException v39) {
                                                                        throw new NumberFormatException();
                                                                    }
lbl299:
                                                                    // 3 sources

                                                                    this.r(var9_7);
                                                                }
                                                                catch (NumberFormatException v40) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                v41 = var1Fixall.getPacket();
                                                                if (var17_11 == null) break block131;
                                                                v20 = v41 instanceof PlayerMoveC2SPacket;
                                                            }
                                                            catch (NumberFormatException v42) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            if (v20 == 0) break block118;
                                                            v43 = var1Fixall.getPacket();
                                                            v41 = v43;
                                                            3561043410761383747L ^ var2_2;
                                                            Intrinsics.checkNotNull(v43, "null cannot be cast AutoArmor non-null type net.minecraft.network.protocol.game.ServerboundMovePlayerPacket");
                                                        }
                                                        catch (NumberFormatException v44) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    var21_14 = (PlayerMoveC2SPacket)v41;
                                                    try {
                                                        try {
                                                            v45 = ElytraRecast.X;
                                                            if (var17_11 == null) break block132;
                                                            if (v45 != 0) {
                                                            }
                                                            ** GOTO lbl500
                                                        }
                                                        catch (NumberFormatException v46) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v45 = Mc.f(var11_8).isGliding();
                                                    }
                                                    catch (NumberFormatException v47) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var17_11 == null) break block133;
                                                        if (v45 != 0) {
                                                        }
                                                        ** GOTO lbl500
                                                    }
                                                    catch (NumberFormatException v48) {
                                                        throw new NumberFormatException();
                                                    }
                                                    cfr_temp_3 = var21_14.getY(ElytraRecast.k) - ElytraRecast.k;
                                                    v45 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                }
                                                catch (NumberFormatException v49) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                block135: {
                                                    try {
                                                        try {
                                                            if (var17_11 == null) break block134;
                                                            if (v45 >= 0) break block135;
                                                        }
                                                        catch (NumberFormatException v50) {
                                                            throw new NumberFormatException();
                                                        }
                                                        ElytraRecast.Y = true;
                                                        if (var17_11 != null) break block136;
                                                    }
                                                    catch (NumberFormatException v51) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v45 = (cfr_temp_4 = var21_14.getY(ElytraRecast.k) - ElytraRecast.k) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                            }
                                            catch (NumberFormatException v52) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                if (var17_11 == null) break block137;
                                                if (v45 <= 0) break block136;
                                            }
                                            catch (NumberFormatException v53) {
                                                throw new NumberFormatException();
                                            }
                                            ElytraRecast.Y = false;
                                        }
                                        catch (NumberFormatException v54) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ElytraRecast.k = var21_14.getY(ElytraRecast.k);
                                    v45 = (int)Mc.i((char)var6_4, var7_5, (short)var8_6).isSpaceEmpty(Mc.f(var11_8).getBoundingBox().offset(0.0, -1.0, 0.0));
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (var17_11 == null) break block138;
                                                    if (v45 != 0) break block139;
                                                }
                                                catch (NumberFormatException v55) {
                                                    throw new NumberFormatException();
                                                }
                                                v45 = (int)ElytraRecast.Y;
                                                if (var17_11 == null) break block140;
                                            }
                                            catch (NumberFormatException v56) {
                                                throw new NumberFormatException();
                                            }
                                            if (v45 == 0) break block141;
                                        }
                                        catch (NumberFormatException v57) {
                                            throw new NumberFormatException();
                                        }
                                        cfr_temp_5 = this.Y(var21_14.getY(var18_12)) - 0.8;
                                        v58 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                        if (var17_11 == null) break block142;
                                    }
                                    catch (NumberFormatException v59) {
                                        throw new NumberFormatException();
                                    }
                                    if (v58 >= 0) {
                                    }
                                    ** GOTO lbl479
                                }
                                catch (NumberFormatException v60) {
                                    throw new NumberFormatException();
                                }
                            }
                            v45 = (int)ElytraRecast.Y;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (var17_11 == null) break block138;
                                        if (v45 != 0) break block139;
                                    }
                                    catch (NumberFormatException v61) {
                                        throw new NumberFormatException();
                                    }
                                    cfr_temp_6 = this.Y(var18_12) - 0.4;
                                    v45 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 < 0.0 ? -1 : 1);
                                    if (var17_11 == null) break block138;
                                }
                                catch (NumberFormatException v62) {
                                    throw new NumberFormatException();
                                }
                                if (v45 >= 0) break block139;
                            }
                            catch (NumberFormatException v63) {
                                throw new NumberFormatException();
                            }
lbl479:
                            // WatermarkWidget sources

                            v58 = (double)ElytraRecast.m.add(var21_14);
                        }
                        catch (NumberFormatException v64) {
                            throw new NumberFormatException();
                        }
                    }
                    var1Fixall.cancel();
                }
                v45 = var20_13;
            }
            try {
                try {
                    if (v45 == 0) break block118;
                    this.V(var15_10);
                    if (var17_11 != null) break block118;
                }
                catch (NumberFormatException v65) {
                    throw new NumberFormatException();
                }
lbl500:
                // 3 sources

                this.V(var15_10);
            }
            catch (NumberFormatException v66) {
                throw new NumberFormatException();
            }
        }
    }

    private final double Y(double d10) {
        return d10 - Math.floor(d10);
    }

    @Override
    public void a(long l10) {
        boolean bl2;
        CallSite callSite;
        long l11;
        long l12;
        long l13;
        long l14;
        block13: {
            block14: {
                int n10;
                int n11;
                int n12;
                block11: {
                    long l15;
                    block12: {
                        long l16 = l10;
                        l14 = l16 ^ 0x5713AE052C45L;
                        l15 = l16 ^ 0x555258559A18L;
                        l13 = l16 ^ 0x5AB44343821EL;
                        l12 = l16 ^ 0x31123F12DC09L;
                        long l17 = l16 ^ 0x2C622F204869L;
                        n12 = (int)(l17 >>> 48);
                        n11 = (int)(l17 << 16 >>> 48);
                        n10 = (int)(l17 << 32 >>> 32);
                        l11 = l16 ^ 0x1C65EACDEEB7L;
                        callSite = ReflectionInterop.a("A", (long)4199611007518000778L, (long)l10);
                        try {
                            try {
                                KeyBinding keyBinding = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.forwardKey;
                                Intrinsics.checkNotNull(keyBinding, (String)((Object)ElytraRecast.b("w", (int)23462, (long)(0x243C15627E6592FL ^ l10))));
                                bl2 = RenderUtil01.O(((KeyMappingAccessor)keyBinding).getKey().getCode(), l15);
                                if (callSite == null) break block11;
                                if (bl2) break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.forwardKey.setPressed(false);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    KeyBinding keyBinding = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.jumpKey;
                    Intrinsics.checkNotNull(keyBinding, (String)((Object)ElytraRecast.b("w", (int)28947, (long)(0x7F2FB23C95EF739BL ^ l10))));
                    bl2 = RenderUtil01.O(((KeyMappingAccessor)keyBinding).getKey().getCode(), l15);
                }
                try {
                    try {
                        if (l10 < 0L || callSite == null) break block13;
                        if (bl2) break block14;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.jumpKey.setPressed(false);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            X = false;
            bl2 = false;
        }
        try {
            K = bl2;
            this.A(l12);
            this.x(l14);
            this.V(l11);
            this.r(l13);
            if (l10 >= 0L && callSite == null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)4295576812387104807L, (long)l10);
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
    private final boolean W(long var1Fixall) {
        block50: {
            block51: {
                block58: {
                    block59: {
                        block55: {
                            block57: {
                                block56: {
                                    block52: {
                                        block54: {
                                            block53: {
                                                EnumHolder135 = var1Fixall = ElytraRecast.g ^ var1Fixall;
                                                var3_2 = EnumHolder135 ^ 41273307447260L;
                                                Proxy = EnumHolder135 ^ 114567426247682L;
                                                var5_3 = (int)(Proxy >>> 32);
                                                var6_4 = (int)(Proxy << 32 >>> 48);
                                                var7_5 = (int)(Proxy << 48 >>> 48);
                                                var8_6 = EnumHolder135 ^ 33103173647838L;
                                                var10_7 = EnumHolder135 ^ 106850229341389L;
                                                var12_8 = EnumHolder135 ^ 85116489071093L;
                                                ShaderManager = EnumHolder135 ^ 116561264587719L;
                                                var14_9 = (int)(ShaderManager >>> 32);
                                                var15_10 = ShaderManager << 32 >>> 32;
                                                var17_11 = EnumHolder135 ^ 76568561014891L;
                                                Internal36 = EnumHolder135 ^ 10808189952170L;
                                                var19_12 = (int)(Internal36 >>> 32);
                                                var20_13 = (int)(Internal36 << 32 >>> 48);
                                                var21_14 = (int)(Internal36 << 48 >>> 48);
                                                var22_15 = ReflectionInterop.a("A", (long)8865125227964336069L, (long)var1Fixall);
                                                try {
                                                    ReflectionUtil156 = this.Q(var8_6);
                                                    if (var22_15 == null) break block50;
                                                    if (!ReflectionUtil156) break block51;
                                                }
                                                catch (NumberFormatException EnumHolder136) {
                                                    throw new NumberFormatException();
                                                }
                                                var23_16 = ItemUtil.I.p(var10_7);
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                EnumHolder137 = var23_16;
                                                                                ReflectionUtil157 /* !! */  = ElytraRecast.c("b", (int)10534, (long)(31267036705251232L ^ var1Fixall));
                                                                                if (var22_15 == null) break block52;
                                                                                if (EnumHolder137 == ReflectionUtil157 /* !! */ ) break block53;
                                                                            }
                                                                            catch (NumberFormatException RenderUtil08) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            EnumHolder137 = var23_16;
                                                                            ReflectionUtil157 /* !! */  = (CallSite)-1;
                                                                            ItemUtil10 = var22_15;
                                                                            if (var1Fixall >= 0L) {
                                                                                if (ItemUtil10 == null) break block52;
                                                                            }
                                                                            ** GOTO lbl117
                                                                        }
                                                                        catch (NumberFormatException v10) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (EnumHolder137 == ReflectionUtil157 /* !! */ ) break block53;
                                                                    }
                                                                    catch (NumberFormatException v11) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    EnumHolder137 = (int)this.I(var3_2);
                                                                    if (var22_15 == null) break block54;
                                                                }
                                                                catch (NumberFormatException v12) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (EnumHolder137 == 0) break block53;
                                                            }
                                                            catch (NumberFormatException v13) {
                                                                throw new NumberFormatException();
                                                            }
                                                            EnumHolder137 = this.L(var5_3, (char)var6_4, (short)var7_5);
                                                            if (var22_15 == null) break block54;
                                                        }
                                                        catch (NumberFormatException v14) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (EnumHolder137 == 0) break block53;
                                                    }
                                                    catch (NumberFormatException v15) {
                                                        throw new NumberFormatException();
                                                    }
                                                    EntityUtil17.G(var23_16, 0, var14_9, null, false, (int)ElytraRecast.c("b", (int)13360, (long)(1487901747176882875L ^ var1Fixall)), var15_10, null);
                                                    EntityUtil17.G((int)ElytraRecast.c("b", (int)26643, (long)(8132693501583892116L ^ var1Fixall)), 0, var14_9, null, false, (int)ElytraRecast.c("b", (int)15109, (long)(1692141711642905984L ^ var1Fixall)), var15_10, null);
                                                }
                                                catch (NumberFormatException v16) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            ElytraSwap.P.x(true);
                                            Mc.f(var12_8).startGliding();
                                            VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var12_8), ClientCommandC2SPacket.Mode.START_FALL_FLYING), var17_11);
                                            EnumHolder137 = var23_16;
                                        }
                                        ReflectionUtil157 /* !! */  = ElytraRecast.c("b", (int)6979, (long)(6382425127703801287L ^ var1Fixall));
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    ItemUtil10 = var22_15;
lbl117:
                                                                    // WatermarkWidget sources

                                                                    if (ItemUtil10 == null) break block55;
                                                                    if (EnumHolder137 == ReflectionUtil157 /* !! */ ) break block56;
                                                                }
                                                                catch (NumberFormatException v17) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                EnumHolder137 = var23_16;
                                                                ReflectionUtil157 /* !! */  = (CallSite)-1;
                                                                if (var1Fixall <= 0L || var22_15 == null) break block55;
                                                            }
                                                            catch (NumberFormatException v18) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (EnumHolder137 == ReflectionUtil157 /* !! */ ) break block56;
                                                        }
                                                        catch (NumberFormatException v19) {
                                                            throw new NumberFormatException();
                                                        }
                                                        EnumHolder137 = this.I(var3_2);
                                                        if (var22_15 == null) break block57;
                                                    }
                                                    catch (NumberFormatException v20) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (EnumHolder137 == 0) break block56;
                                                }
                                                catch (NumberFormatException v21) {
                                                    throw new NumberFormatException();
                                                }
                                                EnumHolder137 = this.L(var5_3, (char)var6_4, (short)var7_5);
                                                v22 = var22_15;
                                                if (var1Fixall >= 0L) {
                                                    if (v22 == null) break block57;
                                                }
                                                ** GOTO lbl179
                                            }
                                            catch (NumberFormatException v23) {
                                                throw new NumberFormatException();
                                            }
                                            if (EnumHolder137 == 0) break block56;
                                        }
                                        catch (NumberFormatException v24) {
                                            throw new NumberFormatException();
                                        }
                                        EntityUtil17.G((int)ElytraRecast.c("b", (int)26643, (long)(8132693501583892116L ^ var1Fixall)), 0, var14_9, null, false, (int)ElytraRecast.c("b", (int)15109, (long)(1692141711642905984L ^ var1Fixall)), var15_10, null);
                                        EntityUtil17.G(var23_16, 0, var14_9, null, true, (int)ElytraRecast.c("b", (int)26643, (long)(8132693501583892116L ^ var1Fixall)), var15_10, null);
                                    }
                                    catch (NumberFormatException v25) {
                                        throw new NumberFormatException();
                                    }
                                }
                                EnumHolder137 = var23_16;
                            }
                            try {
                                v22 = var22_15;
lbl179:
                                // WatermarkWidget sources

                                if (v22 == null) break block58;
                                ReflectionUtil157 /* !! */  = ElytraRecast.c("b", (int)6979, (long)(6382425127703801287L ^ var1Fixall));
                            }
                            catch (NumberFormatException v26) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (EnumHolder137 != ReflectionUtil157 /* !! */ ) break block59;
                                        EnumHolder137 = this.I(var3_2);
                                        if (var22_15 == null) break block58;
                                    }
                                    catch (NumberFormatException v27) {
                                        throw new NumberFormatException();
                                    }
                                    if (EnumHolder137 == 0) break block59;
                                }
                                catch (NumberFormatException v28) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder137 = this.L(var5_3, (char)var6_4, (short)var7_5);
                                if (var22_15 == null) break block58;
                            }
                            catch (NumberFormatException v29) {
                                throw new NumberFormatException();
                            }
                            if (EnumHolder137 == 0) break block59;
                        }
                        catch (NumberFormatException v30) {
                            throw new NumberFormatException();
                        }
                        var25_17 = new Item[ElytraRecast.c("b", (int)26643, (long)(8132693501583892116L ^ var1Fixall))];
                        Intrinsics.checkNotNullExpressionValue(Items.NETHERITE_CHESTPLATE, (String)ElytraRecast.b("w", (int)13052, (long)(2851484443079536950L ^ var1Fixall)));
                        Intrinsics.checkNotNullExpressionValue(Items.DIAMOND_CHESTPLATE, (String)ElytraRecast.b("w", (int)20821, (long)(8408580812142351002L ^ var1Fixall)));
                        Intrinsics.checkNotNullExpressionValue(Items.IRON_CHESTPLATE, (String)ElytraRecast.b("w", (int)14483, (long)(4460510031581150032L ^ var1Fixall)));
                        Intrinsics.checkNotNullExpressionValue(Items.GOLDEN_CHESTPLATE, (String)ElytraRecast.b("w", (int)2184, (long)(3179494923826940746L ^ var1Fixall)));
                        Intrinsics.checkNotNullExpressionValue(Items.LEATHER_CHESTPLATE, (String)ElytraRecast.b("w", (int)14894, (long)(4558774814349359615L ^ var1Fixall)));
                        Intrinsics.checkNotNullExpressionValue(Items.CHAINMAIL_CHESTPLATE, (String)ElytraRecast.b("w", (int)11675, (long)(2737808241195576901L ^ var1Fixall)));
                        var24_18 = ItemUtil.I.Q(var19_12, (short)var20_13, var25_17, var21_14);
                        try {
                            try {
                                EnumHolder137 = (int)var24_18.y();
                                if (var22_15 == null) break block58;
                                if (EnumHolder137 == 0) break block59;
                            }
                            catch (NumberFormatException v31) {
                                throw new NumberFormatException();
                            }
                            EntityUtil17.G(var24_18.I(), 0, var14_9, null, false, (int)ElytraRecast.c("b", (int)15109, (long)(1692141711642905984L ^ var1Fixall)), var15_10, null);
                            EntityUtil17.G((int)ElytraRecast.c("b", (int)26643, (long)(8132693501583892116L ^ var1Fixall)), 0, var14_9, null, false, (int)ElytraRecast.c("b", (int)15109, (long)(1692141711642905984L ^ var1Fixall)), var15_10, null);
                            EntityUtil17.G(var24_18.I(), 0, var14_9, null, true, (int)ElytraRecast.c("b", (int)26643, (long)(8132693501583892116L ^ var1Fixall)), var15_10, null);
                        }
                        catch (NumberFormatException v32) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder137 = 1;
                }
                return (boolean)EnumHolder137;
            }
            ReflectionUtil156 = false;
        }
        return ReflectionUtil156;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean Q(long var1Fixall) {
        block46: {
            block47: {
                block50: {
                    block52: {
                        block51: {
                            block48: {
                                EnumHolder135 = var1Fixall = ElytraRecast.g ^ var1Fixall;
                                var3_2 = EnumHolder135 ^ 45635964254699L;
                                Proxy = EnumHolder135 ^ 110200490723893L;
                                var5_3 = (int)(Proxy >>> 32);
                                var6_4 = (int)(Proxy << 32 >>> 48);
                                var7_5 = (int)(Proxy << 48 >>> 48);
                                var8_6 = EnumHolder135 ^ 120013236390650L;
                                var10_7 = EnumHolder135 ^ 71886910029762L;
                                var12_8 = EnumHolder135 ^ 132649557572557L;
                                ShaderManager = EnumHolder135 ^ 49582549982798L;
                                var14_9 = (int)(ShaderManager >>> 32);
                                var15_10 = ShaderManager << 32 >>> 32;
                                var17_11 = "[Lsu.catlean.ModuleBase;@510e4d79";
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    Internal36 = Mc.f((long)var10_7).getAbilities().flying;
                                                                    if (var17_11 == null) break block46;
                                                                    if (Internal36 != 0) break block47;
                                                                }
                                                                catch (NumberFormatException ReflectionUtil156) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                Internal36 = Mc.f(var10_7).hasVehicle();
                                                                if (var17_11 == null) break block46;
                                                            }
                                                            catch (NumberFormatException EnumHolder136) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (Internal36 != 0) break block47;
                                                        }
                                                        catch (NumberFormatException EnumHolder137) {
                                                            throw new NumberFormatException();
                                                        }
                                                        Internal36 = Mc.f(var10_7).isTouchingWater();
                                                        if (var17_11 == null) break block46;
                                                    }
                                                    catch (NumberFormatException ReflectionUtil157) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (Internal36 != 0) break block47;
                                                }
                                                catch (NumberFormatException RenderUtil08) {
                                                    throw new NumberFormatException();
                                                }
                                                Internal36 = Mc.f(var10_7).hasStatusEffect(StatusEffects.LEVITATION);
                                                if (var17_11 == null) break block46;
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                            if (Internal36 != 0) break block47;
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                        cfr_temp_0 = (float)Mc.f(var10_7).getHungerManager().getFoodLevel() - 6.0f;
                                        Internal36 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                        if (var17_11 == null) break block46;
                                    }
                                    catch (NumberFormatException v11) {
                                        throw new NumberFormatException();
                                    }
                                    if (Internal36 <= 0) break block47;
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                                v13 = Mc.f(var10_7).getEquippedStack(EquipmentSlot.CHEST);
                                8118536907926166707L ^ var1Fixall;
                                Intrinsics.checkNotNullExpressionValue(v13, "getItemBySlot(...)");
                                var18_12 = v13;
                                try {
                                    block49: {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    v14 = var18_12.isOf(Items.ELYTRA);
                                                                    if (var17_11 == null) break block48;
                                                                    if (v14 == 0) break block49;
                                                                }
                                                                catch (NumberFormatException v15) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v14 = this.O(var14_9, var15_10, var18_12);
                                                                if (var17_11 == null) break block50;
                                                            }
                                                            catch (NumberFormatException v16) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (var1Fixall <= 0L) break block50;
                                                            if (v14 == 0) {
                                                            }
                                                            ** GOTO lbl195
                                                        }
                                                        catch (NumberFormatException v17) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v14 = (int)this.m(var12_8);
                                                        v18 = var17_11;
                                                        if (var1Fixall > 0L) {
                                                            if (v18 == null) break block48;
                                                        }
                                                        ** GOTO lbl169
                                                    }
                                                    catch (NumberFormatException v19) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (var1Fixall <= 0L) break block48;
                                                    if (v14 == 0) break block49;
                                                }
                                                catch (NumberFormatException v20) {
                                                    throw new NumberFormatException();
                                                }
                                                v14 = (int)this.L(var5_3, (char)var6_4, (short)var7_5);
                                                if (var17_11 == null) break block50;
                                            }
                                            catch (NumberFormatException v21) {
                                                throw new NumberFormatException();
                                            }
                                            if (var1Fixall < 0L) break block50;
                                            if (v14 != 0) {
                                            }
                                            ** GOTO lbl195
                                        }
                                        catch (NumberFormatException v22) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v14 = this.I(var3_2);
                                }
                                catch (NumberFormatException v23) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    v18 = var17_11;
lbl169:
                                    // WatermarkWidget sources

                                    if (var1Fixall >= 0L) {
                                        if (v18 == null) break block51;
                                        if (v14 == 0) break block52;
                                    }
                                    ** GOTO lbl188
                                }
                                catch (NumberFormatException v24) {
                                    throw new NumberFormatException();
                                }
                                v14 = ItemUtil.I.p(var8_6);
                            }
                            catch (NumberFormatException v25) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                v18 = var17_11;
lbl188:
                                // WatermarkWidget sources

                                if (v18 == null) break block50;
                                if (v14 == -1) break block52;
                            }
                            catch (NumberFormatException v26) {
                                throw new NumberFormatException();
                            }
lbl195:
                            // 3 sources

                            v14 = 1;
                            break block50;
                        }
                        catch (NumberFormatException v27) {
                            throw new NumberFormatException();
                        }
                    }
                    v14 = 0;
                }
                return (boolean)v14;
            }
            Internal36 = 0;
        }
        return (boolean)Internal36;
    }

    public final boolean O(int a10, long a11, @NotNull ItemStack s10) {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l10 = ((long)a10 << 32 | a11 << 32 >>> 32) ^ g;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)-2839674115721550763L, (long)l10);
                    Intrinsics.checkNotNullParameter(s10, "s");
                    callSite = callSite2;
                    try {
                        try {
                            bl2 = s10.getDamage();
                            if (callSite == null) break block6;
                            if (bl2 >= s10.getMaxDamage() - 1) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = s10.contains(DataComponentTypes.GLIDER);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (callSite == null) break block8;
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

    private final boolean T(long l10) {
        boolean bl2;
        block6: {
            block8: {
                block7: {
                    long l11 = l10 = g ^ l10;
                    long l12 = l11 ^ 0x336C55C11B62L;
                    long l13 = l11 ^ 0x6CF728B14D7L;
                    String string = "[Lsu.catlean.ModuleBase;@510e4d79";
                    try {
                        try {
                            try {
                                bl2 = this.I(l12);
                                if (string == null) break block6;
                                if (bl2) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = this.t(l13);
                            if (string == null) break block6;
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

    private final void A(long l10) {
        block6: {
            long l11 = (l10 = g ^ l10) ^ 0x253B0C753EC4L;
            e = true;
            String string = "[Lsu.catlean.ModuleBase;@510e4d79";
            block2: while (!R.isEmpty()) {
                try {
                    Object e10 = R.poll();
                    long cfr_ignored_0 = 0x9402975CDE57993L ^ l10;
                    Intrinsics.checkNotNullExpressionValue(e10, "poll(...)");
                    VN0csc.G((Packet)e10, l11);
                    do {
                        String string2 = string;
                        if (l10 >= 0L) {
                            if (string2 == null) break block6;
                            string2 = string;
                        }
                        if (string2 != null) continue block2;
                    } while (l10 <= 0L);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            e = false;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void x(long var1Fixall) {
        block10: {
            block9: {
                EnumHolder135 = var1Fixall = ElytraRecast.g ^ var1Fixall;
                Proxy = EnumHolder135 ^ 115870372634565L;
                var3_2 = (int)(Proxy >>> 48);
                var4_3 = (int)(Proxy << 16 >>> 48);
                var5_4 = (int)(Proxy << 32 >>> 32);
                var6_5 = EnumHolder135 ^ 48331630076641L;
                var8_6 = "[Lsu.catlean.ModuleBase;@510e4d79";
                try {
                    try {
                        ShaderManager = Mc.H((short)var3_2, (short)var4_3, var5_4).isOnThread();
                        if (var8_6 == null) break block9;
                        if (!ShaderManager) break block10;
                    }
                    catch (NumberFormatException Internal36) {
                        throw new NumberFormatException();
                    }
                    while (true) {
                        ShaderManager = ElytraRecast.n.isEmpty();
                        break;
                    }
                }
                catch (NumberFormatException ReflectionUtil156) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (!ShaderManager) {
                    ((CommonPingS2CPacket)ElytraRecast.n.poll()).apply((ClientCommonPacketListener)Mc.Y(var6_5));
                    if (var8_6 != null) ** continue;
                    if (var1Fixall >= 0L) {
                        // empty if block
                    }
                }
            }
            catch (NumberFormatException EnumHolder136) {
                throw new NumberFormatException();
            }
        }
    }

    private final void r(long l10) {
        block6: {
            long l11 = l10 = g ^ l10;
            long l12 = l11 ^ 0x46574BDD414DL;
            long l13 = l11 ^ 0x4E9D702460D3L;
            e = true;
            CallSite callSite = ReflectionInterop.a("A", (long)4881703337053798269L, (long)l10);
            block2: while (!d.isEmpty()) {
                try {
                    Object e10 = d.poll();
                    Intrinsics.checkNotNullExpressionValue(e10, (String)((Object)ElytraRecast.b("w", (int)22057, (long)(0x178FD25D29AD2D7CL ^ l10))));
                    VN0csc.G((Packet)e10, l13);
                    do {
                        CallSite callSite2 = callSite;
                        if (l10 >= 0L) {
                            if (callSite2 == null) break block6;
                            callSite2 = callSite;
                        }
                        if (callSite2 != null) continue block2;
                    } while (l10 < 0L);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            e = false;
            P = Mc.f(l12).getYaw();
        }
    }

    private final void V(long l10) {
        block6: {
            long l11 = (l10 = g ^ l10) ^ 0x84CD9AA0C7AL;
            e = true;
            CallSite callSite = ReflectionInterop.a("A", (long)3392914228756108244L, (long)l10);
            block2: while (!m.isEmpty()) {
                try {
                    Object e10 = m.poll();
                    Intrinsics.checkNotNullExpressionValue(e10, (String)((Object)ElytraRecast.b("w", (int)22057, (long)(0x178F948C802341D5L ^ l10))));
                    VN0csc.G((Packet)e10, l11);
                    do {
                        CallSite callSite2 = callSite;
                        if (l10 > 0L) {
                            if (callSite2 == null) break block6;
                            callSite2 = callSite;
                        }
                        if (callSite2 != null) continue block2;
                    } while (l10 < 0L);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            e = false;
        }
    }

    private static final boolean U() {
        long l10 = g ^ 0x6E08795FC16AL;
        long l11 = l10 ^ 0x28985A3CCD7EL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        return N.L(n10, (char)n11, (short)n12);
    }

    private static final boolean J() {
        long l10 = g ^ 0x4132F85337E6L;
        long l11 = l10 ^ 0x7A2DB303BF2L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        return N.L(n10, (char)n11, (short)n12);
    }

    private static final boolean C() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = g ^ 0x788569515E03L;
                long l11 = l10 ^ 0x3E154A325217L;
                int n10 = (int)(l11 >>> 32);
                int n11 = (int)(l11 << 32 >>> 48);
                int n12 = (int)(l11 << 48 >>> 48);
                String string = "[Lsu.catlean.ModuleBase;@510e4d79";
                try {
                    bl2 = N.L(n10, (char)n11, (short)n12);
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
        block8: {
            block7: {
                String string;
                block6: {
                    long l10;
                    long l11 = l10 = g ^ 0x58B281CE193EL;
                    long l12 = l11 ^ 0x51271D82934BL;
                    long l13 = l11 ^ 0x1E22A2AD152AL;
                    int n10 = (int)(l13 >>> 32);
                    int n11 = (int)(l13 << 32 >>> 48);
                    int n12 = (int)(l13 << 48 >>> 48);
                    string = "[Lsu.catlean.ModuleBase;@510e4d79";
                    try {
                        try {
                            bl2 = N.S(l12);
                            if (string == null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = N.L(n10, (char)n11, (short)n12);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (string == null) break block8;
                    if (bl2) break block7;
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

    private static final boolean G() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = g ^ 0x7CF0304F51C3L;
                long l11 = l10 ^ 0x3A60132C5DD7L;
                int n10 = (int)(l11 >>> 32);
                int n11 = (int)(l11 << 32 >>> 48);
                int n12 = (int)(l11 << 48 >>> 48);
                String string = "[Lsu.catlean.ModuleBase;@510e4d79";
                try {
                    bl2 = N.L(n10, (char)n11, (short)n12);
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
                        ElytraRecast.g = KeyCombiner.a(5041038046816220744L, 643401103599078007L, MethodHandles.lookup().lookupClass()).a(113611936630876L);
                        EnumHolder135 = var20 = ElytraRecast.g ^ 37292402508208L;
                        var22Fixall = EnumHolder135 ^ 2159498404398L;
                        var24_2 = EnumHolder135 ^ 85947568102666L;
                        var26_3 = EnumHolder135 ^ 44092855412462L;
                        var28_4 = EnumHolder135 ^ 136450099370745L;
                        ElytraRecast.r = new HashMap<K, V>(13);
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
                        var18_7 = new String[38];
                        var16_8 = 0;
                        var15_9 = "\u00fck,\u00e0hw\u00fb\n\u001f\u00f2\u0013b\u00eepT\u00c5\u0013\u00eb\u00f7\u00ed\u0012\u00dd\u0092b\u0085\u00d8t\u0088\u00b1T\u00b1\u00de\u00d7\u00cf\u00e4\u001cN\u00f8\u00ceE x\u00b6\u00f7(t\u0093|\u00c5\u00fdg\u00ec\u001e^w\r\u008e\u00bc\u00e6\u00f1M\u0096y\u00a6u\f6\u0014g>\u0084=\u0094\u0018q\u00ea\u00a7\u00dcQ\u00ae5\u0015\u00db\u00db\u00b4\u00ad\u0004\u00b2P\u00cb\u00fe>!\u007f\u00ffAG\u0080(\u00d3\u00c1\u00cbZz\u00eca\u00ee\u00038DO\u001f\u00f5T\u000eMf\u00b9\u008fCI\u0088\u00981\u00d8\u0019\u009fb\u00dc]~c\u00f0BeT\u001d]x\u0010\u00e8\u00be\u001e\":a\u00a6g\u00a6\u00d8=\u00c2\u00ccX#d\u0018\u0089GF\u00eb\u00a1\u00b4\u0091\u00d6(\u00fcQ\u0012\u00a3\u00b0Z\t\u00c7\u0094\u00aa\u000bh\u00b1#\u00f1(\u00c8e\u0004\u001e3\u00dd*\u0088_'\u00fc\u008e\u00e8(\u000bI\u0006\u00a3\u00046]\t\u00e9\u00cc\u00a2\u00b0S\u00a95MgZU.`\\\u009a\u00f0\u00d6Z V>@\u0012\u00bc\u0015\u0011)\u0083\u000f\u00d5\u0012/\b*+Mt\u00e4\u0084\u0012*\u00f5iR\u00f4g\u00b5@\u009a\u00e6\u008c\u00a8,}Q\u00fc\u0085Yuh\u0005\u00b6\u00ca\u00bb\u0092\u00f5-.\u00c9\u00f4\u00b7\u0006\u0012\u00c1\u0092v\u00ee\u001e\u00a4Az\u00a4\u008b\u0011\u00a6{Qg\u00d9\u00ff4H\u00cfxThVQ\u0005\u000b\u009ea\u00a5\u00d9\u008br\u00f4[z\u00946\u0095g\u0015x2@:\u009b\u00c4\u0095\u00d02\u00ca\u00faI\u0084ArL\u00ae\u00bdf\u00c2\u0002\u0091\u00fb9\u0005\u0094\u00b0&\u0085\u00f2\u00b1h\u00f2zI\u00ee\u00924\u00b0-\u00e9;\u007f\u00e8\u0096\u00f7xw\u009e\u00feo\u001fO\u0000\u00e7\u00bc$\u00bc\baA\u00f7;/\u00d2\u00f5H\u00ba\u00bd$\u00a0\u009f\u0081\u00e9\u009bF \u0003F\u00ef\u00f1\u00bb\u0016\u0088\u001b\u00b2G\u00b2\u0016\u00b3\u008a\u0007\u00e3c\u00b4]O\u0080\u008f\u00bd\u008b\u00bb\u00ef3\u00e8E\u0010\u00e0\"\u0082*\u00b5U\u009c\u00c3\n\u0015\u0014A\u00a7p=\u00e1\u0088\u00d3\u0000l\u0006\u008f\u00af\u00e5\u008ePC[0As\u00f1On\u0099>\u00dcP/\u001f\u00956I\u008a\u008a\u00ea\u00d1KYv\u00aa\u0016\u00bd\u0093\u00c9\u00d3\u00c9\u00e3\u00d6\u00a3\u009b\u0010/\\\u00e5p\u00be\u001aVM\u0014l\u00f3\u00ae|\u00a0(ZT`\u008f\u00b5\u00c2n\u0016\u00bed\u00a5B\u00f3\u0091Y9H\u00c5\u000b[\u00b2\u00ed\u00ef\u00aa\u00b3\u00837\u0095\f\u00e5d\u00b7\u00806W\u00d2\u00e8\u001a\u00c7\u001e\u009bP?_\u00e2\u00c9I\u00f32Y\u00a1\u00b1.\u0085T\u0081z4\u009a\u0085I\u00e5\u00b2w\u000b\u00b2\u008c)\u00c9\u00edQ\u00bf\u0099\u00e1!\u0000\u0088/\u00eeF.\u00cc\t\u00ff\u0003\u00a9x\u00b2\u0006G\u00c2TQ\u00bcm\u00d78\u00ed\u00fc\u00ec?\u009a~}Bx\u00f3\u00d1\u00b0L\u00ec6\u000f\u00a9/\u00d3\u001e\t\u0000.\u00a5\u00a6F\u00cd;\u0092\u00f3\u0083\u00e9\u00c1F\u0080c\u00b5\u00cf\u00d9\u00ea\u00d6obb\u009b\u00c4\u00ed\u00bd7\u00a4c\u009b\u00b1\u00b6;)\u0092\u00f4\u00b0\u008btf\u0004]\u00dd\u007f\u00fc\u00f2 e\u0001?L\u00dbA\u0019\u00bb\u00d3|u\u0085N\u00a53\u00a6g\u0086\u00e9B\u0084l\u009e\u00b2\u00dc\u00d9\u00dcjM%\u00a1s\u009f\u0001\u0004[\u0090\u00df9\u0004\\\u00dd\u00ff\nlw\u0012\u0018\u00e5P\u00fa\u00de\u00aa\u00a0Y\u0011\u00d3Xb\u009e^\u009d9B\b`d\u00b7\u00b2\u00e2\u00ab\u00e6\u0010\u000b\u00d5/\u0017C\u00a9\u00adEpDL\u00ad=}\u00fa,(_\u00c1\u0010CQ*\u00e6\"\u00ec\u00ae\u00ef\u00e7\u00e8\u00b9/\\\u00f4\u00af\u00c0\u0011\u0086'\u0088\u0012'\u00d2\u0095\u00c5\u00d0o\u00be\u008e\u00b4\u00e5cPV\u00a0\u0096\u00da\u00189?\u0092\u00de\u0004\u0001\u00be\u00fd\u0090\u00eed\u00b7\u00e6b<\u00e34\u00fc8\u00a0\u00fdgr\u0099\u0088k\u00f7\u00d7\u00d7~$!\\\u009a\u0097\u00df\u0001\u00c6\u00f19=\u00cf\u0012J\u00d1.\u00be\u001f[\u00e7/\u00f4\u001d$\u0083\u0090\u00fe\u0096\u00ea\u0013C\u00a2x\u00c5J\u00c0\u0080{\b\u00e3\u00d6 \u00d8\u00cf\u00fc\u0081{\u00e9 J\u001d\u0098\u00c5\u000f\u00b1\u00f0\u008d\u00daR\u00db@{\"\u007f\u00c9-\u0006&\u00e3\u009f\u00fa\u0099\u00f5o\u007f\Burrow\u0010?\u00102-\u00beA\u00a4K\u00ae\u00d4\u0019\bJY\u00b6\u0095\u00e0\u00d0\u00a1:@\u00bd\u009a/3'\u00cc\u00fd\u0082\u00ec\u0019G\u00da\u0001\u00b0\u00bee\u00fa\u00af*\u00f6\u00c7/*\u0006\u00eaM\u00c1\u00fb\u00c4\u0099\u00c0\u009d \u0010\u00fbB\u00cf\u0083\u00c1\u00d0kk\u000f/\u001b\u00b6\u0002\u0081\u00e5\u00c0dQ\u00c7\u00fcM\u00c3\u00ee\u00e6g\u0085\r\u00a3\u008c0j(L\u00d8\u00fa\u00dc\u009c\u00de\u00c6\u0015\u00ad8\u0013\u00c8\u001f\u0082XR\u000b>\u0002\u001f\u0019\u00c7\u0083\u00f9a\u00f8f\u00d8\u00b3\\\u0094\u00e2Q\rI\u00d6\u00aa\u0086\u00f3\u00a30\u00db\u00aaM\u0086\u00b5\u00e3\u00e6Oj\u0093\u0019Z|\u00ab\u0001\u001c\u00eaE\u0017\u00cdx\u009d\u0018\u00b0\u00b5\u008d'\u0012\u00c5z\u0016\u0083\u00b5\u00b3c\u00d0\u0086.\u0098\u0005*7\u00b3\u001e\u00d3\u00eb(l\u0018}\u00fb\u0005j\u00c8\u0016\u00fb\u000e\u001fQ\u00e8\u00e2\u00eb\u0016{\u00ee\u00bfF\u00c6\u00a7I[6\u0094\u0018\u0014C\u00fdU?|:h~\u001188P\u008d\u0085a\u00a8f\u0014Y\u00bf\u00a7as(cU\u008a*\u0087\t\u00aemB\u00cb\u00e6\u00f3W\u001a[\u001e\u009a=WaterSpeed\u00fb\u00f8^\u00dd\t\u00b6Z\u008e\u00ef\u00ef\u0007\u00ed\u0083=\u00fb*\u00de!\u0088~ \u0080\u0090\u00ff\\m\u0085\u00f4\u00b4A\u00e4+\u00c9I\u00e6\u00c5\u00ea\u00e8\nq8\u0006\u0089N5+\u00b6\u00e6_ FP\u009a(\u00a0\u00be\u0090\u00be\u00fc\u0089\u00b6\u0014v\u0011\u00fc\u000e\u00f7\u0017\u00c6c\u00f1\u00d0i\u00b0\u00ff\u00ba\u00c1\u00ae4\u009b\u00b44\u00ce\bs\u00bb\u0019f\u00e5\u00a5\u0087\u00e1\u001d{\u0088\u009c\u008cl\u00cb\u00ff\u0088Y\u00e1\u0012Q\u0015\u008b\b\u00ee\u00c2\u0082^\u0012g:\u00b4\u00e0\u0082R\u009eq\u00f6\u00fc\u000f\u00d5\u00d3\u00c1\u0012\u00fe[\u00f9&WatermarkWidget\u00d0\u0000\u00e3c\u00b1\u0096\u00bd\u00a1\u0098a\u0080\u00acN*\u00d9\u00ac\u00dd\u000fb\u0081v\u00b8\u00b3R]\u00abL\u0082\u00d7\u0080\u0087c\u00faZ,d\t\u0090\u00c2\u00f0\u00c4JDn\u00fe\u0002\n\u00cfG\u0016tz1\u0007\u00a9,+\u0085\u00d1 \r9:L\u0094#\u00c8N\u00b7i\u00bf\u001f\u00b9tM\u00d7\u008ep\u00a1\u008c\u00e0\u009e\u00a1\u0012\u00c0hg*\u0094$b6zHV\fFf\u0010B\u0083d)9=\u00e8\u0003wU\u001c^\u00e0nO\u008d\u00a0\u00dc N4!/\u00c7\u00ba\u00d9Kj\"\u0087\u0086\u00a6\u00ad\u0019Jj\u00a6\t\u00e4\u00c3\f/\u0091\u00aeA\u00a39\u008b\u0087\u00a9e\u0080\u0011U=\b\u00ba\n\u00f7\u00f4\u00b6,\u0013\u00a4?\u0018\u00a5\u0019\u0001\u00ec\u0002\u00c1;\u00ef\u00ce\u0085\u00b0\u00c0\u001cjI\u00a1\u0088N\u00a57\u00d8\u0018\u00c9\u00d5W=\u00bc\u00e6\u00cdGX\u0098\tO\u008a+WatermarkWidget\u00bc\u00a0w\u008b=\u00e0\u00ad\u0094&m\u00ed\u00af\\\u0088BH\u00b2\u0007\u00b60c\u00e5 F|:0I2\u00b9\u00ec\u00a1\r\u00c3\u0010\u0010\u00f7\u00ad\u00afQv+\u00f8{\u00bdH\u00b3\u00ab\u00aa\u008d\u00fbTG\u0092\u00c7M\u00day:\u00basEd\u00c6@\u00d5\u00c9\u00e58\u0011\u0013\u00e8e\u00c0\u0018!\u00b0\u00c1\u0001\u008f\u000e\u009c\u00f2m\u00fd\u009b\u00d4\u00f2a\u00dc\u00f9\u00e7\u008f\b\u00bf\u008b\u008b\u0005\u008d(m(\u00a2I/\u0007\u00f5?\u00ae\u0094\u00ce\"\u001b\u008ey2R1]\u00bb\u0001\u0002\u0097Wj/C\u0013\u00d9\u00aa\u0084q\u00b7&\u00f7\u00feH\u00c5\u0004\u00f0(\u001f\u0003\u00a9MY\u008av\u008b\u00f5RJ7x\u008c7\n!\u000f\u009eL\n+u\u00de\u00c2\u00ff\u00c4n\f\u008dK\u00f0A\u00f5u\u00a0?9\t\u00dd(\u00d8T\u00e6\u00ed\u0012\u00cb\u00e4\u00e2F\u00da>\u00f5\u00dc\u0090\u0016\u00ec\u0092\u0098\u0011\u00f0\u0085\u00b8T\u0017+\u0007\u00cf\u001b\u0082\u00b4\u00faB\u00f9\u00ab\u0082\u0094]\u00fe\u00c8\u0095\u0018\u00db\u0016\u0096\u0092\u00f6\u008bW\u0094O\u0003X\u0007v\u00cb\u00867Y\u0011\u00eb4\u00da@\u00b03 \u0012\u009a\u00b1\u009e\u00b3\u00adE\u00e7\u0010\u0002\u0000(yyN\u00d3\u00af\u0016\u00ba\u0014Gw\u008ed\u00f2\u0084\u0002B\u0014\u00cf\u00b2\u0084\u00a8\u00f0\u001c\u000f\u00b2\\,\u000bS\u0093\u009f\u0094\u00ed\u00a38MMVh\u00a9O\u008d\u00dc\u00c1E\u00f9\"\u00b3\u00ae\u00e5\u00c9\u00d7\u00b7\u0099j\u00fe\u00b5\u00d3\u0016\r:-\u000f/\u0012\u009c\u001ft\u0087\u00e0\u00f2\u0010\u00c6[\u00f4\u00f3\u000eYk\u00ad\u0014^\u00da\u0017a\u00e1j\u001e\u00cd\u00b5>p\u00f1\u00e9\u0095D\u00b3jL\u00bc\u00fe\u001d\u0004\u00d8\u009f5\u008e\u00a4t\u00d7d\u0005w\u00df\u00a8I\u00f7I\u00ff\r\u0015E\u000e\u001cV\u001a\u00cf\t`$\u00ce\u0007Q\u00e71:\u00e9v4\u00bdP\u00150~\u00b8m|;616\u00abL\u00e5\u001b$v\u00d3\u00fd\u0019\u001d\u007f\u001d\u00c7\u00db\u0010D\u00ea\u000e-\u00f0\u00f5\u00cc:Y\u00c7\u0013\u00e9\u00d0\u008df!y%\u001c\u0017\u00f8\u0098\u00ce\u0010\u00e6\u0000\u00f0\u00e0\u0090\u00c1\u00f0P\u00ed$N.O\u00a1\u00c1\u001c";
                        var17_10 = "\u00fck,\u00e0hw\u00fb\n\u001f\u00f2\u0013b\u00eepT\u00c5\u0013\u00eb\u00f7\u00ed\u0012\u00dd\u0092b\u0085\u00d8t\u0088\u00b1T\u00b1\u00de\u00d7\u00cf\u00e4\u001cN\u00f8\u00ceE x\u00b6\u00f7(t\u0093|\u00c5\u00fdg\u00ec\u001e^w\r\u008e\u00bc\u00e6\u00f1M\u0096y\u00a6u\f6\u0014g>\u0084=\u0094\u0018q\u00ea\u00a7\u00dcQ\u00ae5\u0015\u00db\u00db\u00b4\u00ad\u0004\u00b2P\u00cb\u00fe>!\u007f\u00ffAG\u0080(\u00d3\u00c1\u00cbZz\u00eca\u00ee\u00038DO\u001f\u00f5T\u000eMf\u00b9\u008fCI\u0088\u00981\u00d8\u0019\u009fb\u00dc]~c\u00f0BeT\u001d]x\u0010\u00e8\u00be\u001e\":a\u00a6g\u00a6\u00d8=\u00c2\u00ccX#d\u0018\u0089GF\u00eb\u00a1\u00b4\u0091\u00d6(\u00fcQ\u0012\u00a3\u00b0Z\t\u00c7\u0094\u00aa\u000bh\u00b1#\u00f1(\u00c8e\u0004\u001e3\u00dd*\u0088_'\u00fc\u008e\u00e8(\u000bI\u0006\u00a3\u00046]\t\u00e9\u00cc\u00a2\u00b0S\u00a95MgZU.`\\\u009a\u00f0\u00d6Z V>@\u0012\u00bc\u0015\u0011)\u0083\u000f\u00d5\u0012/\b*+Mt\u00e4\u0084\u0012*\u00f5iR\u00f4g\u00b5@\u009a\u00e6\u008c\u00a8,}Q\u00fc\u0085Yuh\u0005\u00b6\u00ca\u00bb\u0092\u00f5-.\u00c9\u00f4\u00b7\u0006\u0012\u00c1\u0092v\u00ee\u001e\u00a4Az\u00a4\u008b\u0011\u00a6{Qg\u00d9\u00ff4H\u00cfxThVQ\u0005\u000b\u009ea\u00a5\u00d9\u008br\u00f4[z\u00946\u0095g\u0015x2@:\u009b\u00c4\u0095\u00d02\u00ca\u00faI\u0084ArL\u00ae\u00bdf\u00c2\u0002\u0091\u00fb9\u0005\u0094\u00b0&\u0085\u00f2\u00b1h\u00f2zI\u00ee\u00924\u00b0-\u00e9;\u007f\u00e8\u0096\u00f7xw\u009e\u00feo\u001fO\u0000\u00e7\u00bc$\u00bc\baA\u00f7;/\u00d2\u00f5H\u00ba\u00bd$\u00a0\u009f\u0081\u00e9\u009bF \u0003F\u00ef\u00f1\u00bb\u0016\u0088\u001b\u00b2G\u00b2\u0016\u00b3\u008a\u0007\u00e3c\u00b4]O\u0080\u008f\u00bd\u008b\u00bb\u00ef3\u00e8E\u0010\u00e0\"\u0082*\u00b5U\u009c\u00c3\n\u0015\u0014A\u00a7p=\u00e1\u0088\u00d3\u0000l\u0006\u008f\u00af\u00e5\u008ePC[0As\u00f1On\u0099>\u00dcP/\u001f\u00956I\u008a\u008a\u00ea\u00d1KYv\u00aa\u0016\u00bd\u0093\u00c9\u00d3\u00c9\u00e3\u00d6\u00a3\u009b\u0010/\\\u00e5p\u00be\u001aVM\u0014l\u00f3\u00ae|\u00a0(ZT`\u008f\u00b5\u00c2n\u0016\u00bed\u00a5B\u00f3\u0091Y9H\u00c5\u000b[\u00b2\u00ed\u00ef\u00aa\u00b3\u00837\u0095\f\u00e5d\u00b7\u00806W\u00d2\u00e8\u001a\u00c7\u001e\u009bP?_\u00e2\u00c9I\u00f32Y\u00a1\u00b1.\u0085T\u0081z4\u009a\u0085I\u00e5\u00b2w\u000b\u00b2\u008c)\u00c9\u00edQ\u00bf\u0099\u00e1!\u0000\u0088/\u00eeF.\u00cc\t\u00ff\u0003\u00a9x\u00b2\u0006G\u00c2TQ\u00bcm\u00d78\u00ed\u00fc\u00ec?\u009a~}Bx\u00f3\u00d1\u00b0L\u00ec6\u000f\u00a9/\u00d3\u001e\t\u0000.\u00a5\u00a6F\u00cd;\u0092\u00f3\u0083\u00e9\u00c1F\u0080c\u00b5\u00cf\u00d9\u00ea\u00d6obb\u009b\u00c4\u00ed\u00bd7\u00a4c\u009b\u00b1\u00b6;)\u0092\u00f4\u00b0\u008btf\u0004]\u00dd\u007f\u00fc\u00f2 e\u0001?L\u00dbA\u0019\u00bb\u00d3|u\u0085N\u00a53\u00a6g\u0086\u00e9B\u0084l\u009e\u00b2\u00dc\u00d9\u00dcjM%\u00a1s\u009f\u0001\u0004[\u0090\u00df9\u0004\\\u00dd\u00ff\nlw\u0012\u0018\u00e5P\u00fa\u00de\u00aa\u00a0Y\u0011\u00d3Xb\u009e^\u009d9B\b`d\u00b7\u00b2\u00e2\u00ab\u00e6\u0010\u000b\u00d5/\u0017C\u00a9\u00adEpDL\u00ad=}\u00fa,(_\u00c1\u0010CQ*\u00e6\"\u00ec\u00ae\u00ef\u00e7\u00e8\u00b9/\\\u00f4\u00af\u00c0\u0011\u0086'\u0088\u0012'\u00d2\u0095\u00c5\u00d0o\u00be\u008e\u00b4\u00e5cPV\u00a0\u0096\u00da\u00189?\u0092\u00de\u0004\u0001\u00be\u00fd\u0090\u00eed\u00b7\u00e6b<\u00e34\u00fc8\u00a0\u00fdgr\u0099\u0088k\u00f7\u00d7\u00d7~$!\\\u009a\u0097\u00df\u0001\u00c6\u00f19=\u00cf\u0012J\u00d1.\u00be\u001f[\u00e7/\u00f4\u001d$\u0083\u0090\u00fe\u0096\u00ea\u0013C\u00a2x\u00c5J\u00c0\u0080{\b\u00e3\u00d6 \u00d8\u00cf\u00fc\u0081{\u00e9 J\u001d\u0098\u00c5\u000f\u00b1\u00f0\u008d\u00daR\u00db@{\"\u007f\u00c9-\u0006&\u00e3\u009f\u00fa\u0099\u00f5o\u007f\Burrow\u0010?\u00102-\u00beA\u00a4K\u00ae\u00d4\u0019\bJY\u00b6\u0095\u00e0\u00d0\u00a1:@\u00bd\u009a/3'\u00cc\u00fd\u0082\u00ec\u0019G\u00da\u0001\u00b0\u00bee\u00fa\u00af*\u00f6\u00c7/*\u0006\u00eaM\u00c1\u00fb\u00c4\u0099\u00c0\u009d \u0010\u00fbB\u00cf\u0083\u00c1\u00d0kk\u000f/\u001b\u00b6\u0002\u0081\u00e5\u00c0dQ\u00c7\u00fcM\u00c3\u00ee\u00e6g\u0085\r\u00a3\u008c0j(L\u00d8\u00fa\u00dc\u009c\u00de\u00c6\u0015\u00ad8\u0013\u00c8\u001f\u0082XR\u000b>\u0002\u001f\u0019\u00c7\u0083\u00f9a\u00f8f\u00d8\u00b3\\\u0094\u00e2Q\rI\u00d6\u00aa\u0086\u00f3\u00a30\u00db\u00aaM\u0086\u00b5\u00e3\u00e6Oj\u0093\u0019Z|\u00ab\u0001\u001c\u00eaE\u0017\u00cdx\u009d\u0018\u00b0\u00b5\u008d'\u0012\u00c5z\u0016\u0083\u00b5\u00b3c\u00d0\u0086.\u0098\u0005*7\u00b3\u001e\u00d3\u00eb(l\u0018}\u00fb\u0005j\u00c8\u0016\u00fb\u000e\u001fQ\u00e8\u00e2\u00eb\u0016{\u00ee\u00bfF\u00c6\u00a7I[6\u0094\u0018\u0014C\u00fdU?|:h~\u001188P\u008d\u0085a\u00a8f\u0014Y\u00bf\u00a7as(cU\u008a*\u0087\t\u00aemB\u00cb\u00e6\u00f3W\u001a[\u001e\u009a=WaterSpeed\u00fb\u00f8^\u00dd\t\u00b6Z\u008e\u00ef\u00ef\u0007\u00ed\u0083=\u00fb*\u00de!\u0088~ \u0080\u0090\u00ff\\m\u0085\u00f4\u00b4A\u00e4+\u00c9I\u00e6\u00c5\u00ea\u00e8\nq8\u0006\u0089N5+\u00b6\u00e6_ FP\u009a(\u00a0\u00be\u0090\u00be\u00fc\u0089\u00b6\u0014v\u0011\u00fc\u000e\u00f7\u0017\u00c6c\u00f1\u00d0i\u00b0\u00ff\u00ba\u00c1\u00ae4\u009b\u00b44\u00ce\bs\u00bb\u0019f\u00e5\u00a5\u0087\u00e1\u001d{\u0088\u009c\u008cl\u00cb\u00ff\u0088Y\u00e1\u0012Q\u0015\u008b\b\u00ee\u00c2\u0082^\u0012g:\u00b4\u00e0\u0082R\u009eq\u00f6\u00fc\u000f\u00d5\u00d3\u00c1\u0012\u00fe[\u00f9&WatermarkWidget\u00d0\u0000\u00e3c\u00b1\u0096\u00bd\u00a1\u0098a\u0080\u00acN*\u00d9\u00ac\u00dd\u000fb\u0081v\u00b8\u00b3R]\u00abL\u0082\u00d7\u0080\u0087c\u00faZ,d\t\u0090\u00c2\u00f0\u00c4JDn\u00fe\u0002\n\u00cfG\u0016tz1\u0007\u00a9,+\u0085\u00d1 \r9:L\u0094#\u00c8N\u00b7i\u00bf\u001f\u00b9tM\u00d7\u008ep\u00a1\u008c\u00e0\u009e\u00a1\u0012\u00c0hg*\u0094$b6zHV\fFf\u0010B\u0083d)9=\u00e8\u0003wU\u001c^\u00e0nO\u008d\u00a0\u00dc N4!/\u00c7\u00ba\u00d9Kj\"\u0087\u0086\u00a6\u00ad\u0019Jj\u00a6\t\u00e4\u00c3\f/\u0091\u00aeA\u00a39\u008b\u0087\u00a9e\u0080\u0011U=\b\u00ba\n\u00f7\u00f4\u00b6,\u0013\u00a4?\u0018\u00a5\u0019\u0001\u00ec\u0002\u00c1;\u00ef\u00ce\u0085\u00b0\u00c0\u001cjI\u00a1\u0088N\u00a57\u00d8\u0018\u00c9\u00d5W=\u00bc\u00e6\u00cdGX\u0098\tO\u008a+WatermarkWidget\u00bc\u00a0w\u008b=\u00e0\u00ad\u0094&m\u00ed\u00af\\\u0088BH\u00b2\u0007\u00b60c\u00e5 F|:0I2\u00b9\u00ec\u00a1\r\u00c3\u0010\u0010\u00f7\u00ad\u00afQv+\u00f8{\u00bdH\u00b3\u00ab\u00aa\u008d\u00fbTG\u0092\u00c7M\u00day:\u00basEd\u00c6@\u00d5\u00c9\u00e58\u0011\u0013\u00e8e\u00c0\u0018!\u00b0\u00c1\u0001\u008f\u000e\u009c\u00f2m\u00fd\u009b\u00d4\u00f2a\u00dc\u00f9\u00e7\u008f\b\u00bf\u008b\u008b\u0005\u008d(m(\u00a2I/\u0007\u00f5?\u00ae\u0094\u00ce\"\u001b\u008ey2R1]\u00bb\u0001\u0002\u0097Wj/C\u0013\u00d9\u00aa\u0084q\u00b7&\u00f7\u00feH\u00c5\u0004\u00f0(\u001f\u0003\u00a9MY\u008av\u008b\u00f5RJ7x\u008c7\n!\u000f\u009eL\n+u\u00de\u00c2\u00ff\u00c4n\f\u008dK\u00f0A\u00f5u\u00a0?9\t\u00dd(\u00d8T\u00e6\u00ed\u0012\u00cb\u00e4\u00e2F\u00da>\u00f5\u00dc\u0090\u0016\u00ec\u0092\u0098\u0011\u00f0\u0085\u00b8T\u0017+\u0007\u00cf\u001b\u0082\u00b4\u00faB\u00f9\u00ab\u0082\u0094]\u00fe\u00c8\u0095\u0018\u00db\u0016\u0096\u0092\u00f6\u008bW\u0094O\u0003X\u0007v\u00cb\u00867Y\u0011\u00eb4\u00da@\u00b03 \u0012\u009a\u00b1\u009e\u00b3\u00adE\u00e7\u0010\u0002\u0000(yyN\u00d3\u00af\u0016\u00ba\u0014Gw\u008ed\u00f2\u0084\u0002B\u0014\u00cf\u00b2\u0084\u00a8\u00f0\u001c\u000f\u00b2\\,\u000bS\u0093\u009f\u0094\u00ed\u00a38MMVh\u00a9O\u008d\u00dc\u00c1E\u00f9\"\u00b3\u00ae\u00e5\u00c9\u00d7\u00b7\u0099j\u00fe\u00b5\u00d3\u0016\r:-\u000f/\u0012\u009c\u001ft\u0087\u00e0\u00f2\u0010\u00c6[\u00f4\u00f3\u000eYk\u00ad\u0014^\u00da\u0017a\u00e1j\u001e\u00cd\u00b5>p\u00f1\u00e9\u0095D\u00b3jL\u00bc\u00fe\u001d\u0004\u00d8\u009f5\u008e\u00a4t\u00d7d\u0005w\u00df\u00a8I\u00f7I\u00ff\r\u0015E\u000e\u001cV\u001a\u00cf\t`$\u00ce\u0007Q\u00e71:\u00e9v4\u00bdP\u00150~\u00b8m|;616\u00abL\u00e5\u001b$v\u00d3\u00fd\u0019\u001d\u007f\u001d\u00c7\u00db\u0010D\u00ea\u000e-\u00f0\u00f5\u00cc:Y\u00c7\u0013\u00e9\u00d0\u008df!y%\u001c\u0017\u00f8\u0098\u00ce\u0010\u00e6\u0000\u00f0\u00e0\u0090\u00c1\u00f0P\u00ed$N.O\u00a1\u00c1\u001c".length();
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
                            var18_7[var16_8++] = ElytraRecast.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00d7\u00ef\u000f\u00c9]\u0089~>H\u00caF\u00c3\u0093:R\u00d4&5\u0087\u00ac\b\u00b7\u0094\u00ba\u00d9\u00e4\u00bf\u00e6\u00cf\u0001\u00cbo(\u009c\u0083c\u00b6\u00be\u008f\u00a1\u001d\u0096^\u00f9;Ep\u00027\u00bb!\u00eeN\u00f9\u00ca\u000e\u0096u\u00d4\u008eao\u0097\u0017}v\u00c2m@\u00c2n\u00ffh";
                            var17_10 = "\u00d7\u00ef\u000f\u00c9]\u0089~>H\u00caF\u00c3\u0093:R\u00d4&5\u0087\u00ac\b\u00b7\u0094\u00ba\u00d9\u00e4\u00bf\u00e6\u00cf\u0001\u00cbo(\u009c\u0083c\u00b6\u00be\u008f\u00a1\u001d\u0096^\u00f9;Ep\u00027\u00bb!\u00eeN\u00f9\u00ca\u000e\u0096u\u00d4\u008eao\u0097\u0017}v\u00c2m@\u00c2n\u00ffh".length();
                            var14_11 = 32;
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
                            var18_7[var16_8++] = ElytraRecast.b(var19_13).intern();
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
                ElytraRecast.i = var18_7;
                ElytraRecast.q = new String[38];
                ElytraRecast.w = new HashMap<K, V>(13);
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
                var6_16 = new long[13];
                var3_17 = 0;
                var4_18 = "\"z\u0086\u00fb\u00a2\u00ec\u00b6`+V\u00df\u00d0\u0014\u00b1S@\u00c7z\u00ba\u00b2\u0014\u00fd\u00bf'|Z\u001c\u00fe*\u00db\u0098\u00e6\u00b0\u0014\u0091\u00e0N\u0003\u00b8\u00a1\u00a9\u00fe\n\u00d5\u00c4\u00ba\u00d5(\u00eae\u00e2\u00f4\u00be\u00f8U4\u00e9\u00f3W\u00a1O\u00b8\u0080\u00e1\u00e3j\u00bc\u00f3)R\u0098\u00c1\u00fbM\t\u00931~\u0084\u0001\u00de\u00a1\u00b9sc\u00a7\u00c4j";
                var5_19 = "\"z\u0086\u00fb\u00a2\u00ec\u00b6`+V\u00df\u00d0\u0014\u00b1S@\u00c7z\u00ba\u00b2\u0014\u00fd\u00bf'|Z\u001c\u00fe*\u00db\u0098\u00e6\u00b0\u0014\u0091\u00e0N\u0003\u00b8\u00a1\u00a9\u00fe\n\u00d5\u00c4\u00ba\u00d5(\u00eae\u00e2\u00f4\u00be\u00f8U4\u00e9\u00f3W\u00a1O\u00b8\u0080\u00e1\u00e3j\u00bc\u00f3)R\u0098\u00c1\u00fbM\t\u00931~\u0084\u0001\u00de\u00a1\u00b9sc\u00a7\u00c4j".length();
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
                    var4_18 = "\u001c\u00d1q\u00d1Y\u00a66\u00f2[*\u00ee\u00ac\u008eG\u00b1A";
                    var5_19 = "\u001c\u00d1q\u00d1Y\u00a66\u00f2[*\u00ee\u00ac\u008eG\u00b1A".length();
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
        ElytraRecast.t = var6_16;
        ElytraRecast.v = new Integer[13];
        46429431252539132L ^ var20;
        var30_24 = new KProperty[7];
        3482740077872027898L ^ var20;
        8484319032199616202L ^ var20;
        var30_24[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ElytraRecast.class, "grim", "getGrim()Z", 0));
        7811203113838482527L ^ var20;
        4052591055980304125L ^ var20;
        var30_24[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ElytraRecast.class, "tunnelsOffset", "getTunnelsOffset()Z", 0));
        5929413626589494091L ^ var20;
        2441500710857608970L ^ var20;
        var30_24[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ElytraRecast.class, "bypass", "getBypass()Lsu/catlean/EnumHolder149;", 0));
        4898487054837471796L ^ var20;
        1017704625204179031L ^ var20;
        var30_24[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ElytraRecast.class, "grimDurability", "getGrimDurability()Z", 0));
        2640456823485695168L ^ var20;
        670406231764171931L ^ var20;
        var30_24[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ElytraRecast.class, "changePitch", "getChangePitch()Z", 0));
        4210663124145316630L ^ var20;
        6451815486182802541L ^ var20;
        var30_24[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ElytraRecast.class, "pitchValue", "getPitchValue()F", 0));
        8132708104534171442L ^ var20;
        9037430109538011716L ^ var20;
        1912510372531731235L ^ var20;
        var30_24[6] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(ElytraRecast.class, "allowBroken", "getAllowBroken()Z", 0));
        ElytraRecast.I = var30_24;
        ElytraRecast.N = new ElytraRecast(var22_1);
        6098443375707679616L ^ var20;
        2795225166759965756L ^ var20;
        ElytraRecast.o = SettingFactory.R(ElytraRecast.N, "grim", true, null, null, 12, var28_4, null);
        5420190691564854504L ^ var20;
        2795225166759965756L ^ var20;
        ElytraRecast.c = SettingFactory.R(ElytraRecast.N, "tunnels-offset", true, null, null, 12, var28_4, null);
        719634886001297602L ^ var20;
        ElytraRecast.C = SettingFactory.M((ModuleApi)ElytraRecast.N, "bypass", EnumHolder149.SEMI, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U(), ()Ljava/lang/Boolean;)(), 4, null, var24_2);
        4084371694299432574L ^ var20;
        ElytraRecast.A = SettingFactory.R(ElytraRecast.N, "grim-durability", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        7240344739322580189L ^ var20;
        ElytraRecast.x = SettingFactory.R(ElytraRecast.N, "change-pitch", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, C(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        5128942350128890936L ^ var20;
        3347417645835610357L ^ var20;
        ElytraRecast.s = SettingFactory.g(ElytraRecast.N, "pitch", 87.0f, RangesKt.rangeTo(0.0f, 90.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, b(), ()Ljava/lang/Boolean;)(), 8, var26_3, null);
        9167766920368854200L ^ var20;
        ElytraRecast.Q = SettingFactory.R(ElytraRecast.N, "allow-broken", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        ElytraRecast.R = new LinkedList<E>();
        ElytraRecast.n = new LinkedList<E>();
        ElytraRecast.d = new LinkedList<E>();
        ElytraRecast.m = new LinkedList<E>();
        ElytraRecast.Y = true;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3833;
        if (q[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])r.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    r.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ElytraRecast", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = i[n11].getBytes("ISO-8859-1");
            ElytraRecast.q[n11] = ElytraRecast.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return q[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ElytraRecast.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraRecast" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xD7E;
        if (v[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = t[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])ReflectionUtil163.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    w.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ElytraRecast", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ElytraRecast.v[n11] = n12;
        }
        return v[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ElytraRecast.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraRecast" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ElytraRecast.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ElytraRecast.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

