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
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.AirBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.LambdaFn01;
import su.catlean.api.event.events.network.AfterReceivePacket;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.player.AttackBlockEvent;
import su.catlean.api.event.events.player.CollisionEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.world.UpdateBlockBreakingProgressEvent;
import su.catlean.ItemUtil03;
import su.catlean.ItemUtil;
import su.catlean.EnumHolder33;
import su.catlean.WorldUtil01;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.EnumHolder67;
import su.catlean.ModuleApi;
import su.catlean.EnumHolder80;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EnumHolder84;
import su.catlean.mixins.accessors.InteractionManagerAccessor;
import su.catlean.AutoCrystal;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.SettingFactory;
import su.catlean.BlocksValue;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder116;
import su.catlean.ToolSaver;
import su.catlean.EnumHolder126;
import su.catlean.EnumHolder132;
import su.catlean.EnumHolder133;
import su.catlean.EnumHolder148;
import su.catlean.EnumHolder151;
import su.catlean.FreeCam;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class SpeedMine
extends ModuleBase {
    @NotNull
    public static final SpeedMine m;
    static final KProperty[] S;
    @NotNull
    private static final LambdaFn41 N;
    @NotNull
    private static final LambdaFn41 x;
    @NotNull
    private static final LambdaFn41 f;
    @NotNull
    private static final BooleanSetting R;
    @NotNull
    private static final BooleanSetting I;
    @NotNull
    private static final BooleanSetting o;
    @NotNull
    private static final LambdaFn41 B;
    @NotNull
    private static final LambdaFn41 T;
    @NotNull
    private static final LambdaFn41 k;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final LambdaFn41 X;
    @NotNull
    private static final LambdaFn33 t;
    @NotNull
    private static final LambdaFn33 n;
    @NotNull
    private static final BooleanSetting J;
    @NotNull
    private static final BooleanSetting L;
    @NotNull
    private static final BooleanSetting e;
    @NotNull
    private static final BooleanSetting y;
    @NotNull
    private static final LambdaFn41 g;
    @NotNull
    private static final LambdaFn36 U;
    @NotNull
    private static final LambdaFn41 z;
    @NotNull
    private static final LambdaFn41 d;
    @NotNull
    private static final LambdaFn43 Y;
    @NotNull
    private static final LambdaFn43 l;
    @NotNull
    private static final ReflectionUtil84 u;
    @Nullable
    private static BlockPos O;
    @Nullable
    private static BlockPos M;
    @NotNull
    private static AtomicBoolean b;
    @NotNull
    private static LinkedList K;
    @NotNull
    private static ConcurrentHashMap q;
    private static ModuleBase[] s;
    private static final long c;
    private static final String[] i;
    private static final String[] r;
    private static final Map w;
    private static final long[] A;
    private static final Integer[] C;
    private static final Map P;
    private static final long[] Q;
    private static final Long[] V;
    private static final Map W;

    private SpeedMine(int n10, short s10, char c10) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0xE1FDDFA1FC3L;
        long cfr_ignored_0 = 0x5469AE3695665343L ^ l10;
        super(l11, "speed-mine", CategoryRegistry.e(), null, 4, null);
    }

    @NotNull
    public final EnumHolder148 N7(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x327CF11BE13L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder148)((Object)N.k((short)n10, this, S[0], (short)n11, n12));
    }

    @NotNull
    public final EnumHolder80 Nr(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x45D3E5D64992L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder80)((Object)x.k((short)n10, this, S[1], (short)n11, n12));
    }

    @NotNull
    public final EnumHolder33 s(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x1D840EB41BB9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder33)((Object)f.k((short)n10, this, S[WatermarkWidget], (short)n11, n12));
    }

    private final boolean r(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x45C2DFE26403L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)R.k((short)n10, this, S[3], (short)n11, n12);
    }

    private final boolean Nd(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2A9D241823E7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)I.k((short)n10, this, S[4], (short)n11, n12);
    }

    public final boolean p(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x64D9D8318CE9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)o.k((short)n10, this, S[5], (short)n11, n12);
    }

    private final EnumHolder132 M(char c10, int n10, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x77E7954CFC91L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder132)((Object)B.k((short)n12, this, S[SpeedMine.c("z", (int)10510, (long)(0x4AB99A8C4C2E9C0BL ^ l10))], (short)n13, n14));
    }

    private final EnumHolder116 y(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6834490AF8CFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder116)((Object)T.k((short)n10, this, S[SpeedMine.c("z", (int)10149, (long)(0x39F45512DA5696CDL ^ l10))], (short)n11, n12));
    }

    @NotNull
    public final EnumHolder84 Nx(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4C49A37BC256L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder84)((Object)k.k((short)n10, this, S[SpeedMine.c("z", (int)5514, (long)(0x2AA7956FC2829E79L ^ l10))], (short)n11, n12));
    }

    private final boolean c(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x44A0773B1F5FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)v.k((short)n10, this, S[SpeedMine.c("z", (int)31403, (long)(0x166509ABF86D2C66L ^ l10))], (short)n11, n12);
    }

    private final EnumHolder133 e(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3638651B85DAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder133)((Object)X.k((short)n10, this, S[SpeedMine.c("z", (int)21212, (long)(0x954CDB621C11E95L ^ l10))], (short)n11, n12));
    }

    private final float NO(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x254D0816FC92L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)t.k((short)n10, this, S[SpeedMine.c("z", (int)6922, (long)(0x5D80483565F5AE00L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float t(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x22A874B92828L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x7807378FBCEFBE49L ^ l10;
        return ((Number)n.k((short)n10, this, S[12], (short)n11, n12)).floatValue();
    }

    private final boolean x(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x78351E615872L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x75C03F67DE0FF923L ^ l10;
        return (Boolean)J.k((short)n10, this, S[13], (short)n11, n12);
    }

    private final boolean U(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x74586C8285F2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)L.k((short)n10, this, S[SpeedMine.c("z", (int)19226, (long)(0x68CE77DB274F8776L ^ l10))], (short)n11, n12);
    }

    private final boolean u(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x655AE8569F39L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x5FDF423CAB96A583L ^ l10;
        return (Boolean)e.k((short)n10, this, S[15], (short)n11, n12);
    }

    public final boolean S(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x152EE9485037L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x3F3129F1C290BEBFL ^ l10;
        return (Boolean)y.k((short)n12, this, S[16], (short)n13, n14);
    }

    private final EnumHolder67 L(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x69E82EEE2B54L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder67)((Object)g.k((short)n10, this, S[SpeedMine.c("z", (int)22214, (long)(0x3367F0E4A37B41EL ^ l10))], (short)n11, n12));
    }

    private final SettingGroup w(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x157D4573E195L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x652C384B4BA6149L ^ l10;
        return (SettingGroup)U.k((short)n10, this, S[18], (short)n11, n12);
    }

    private final EnumHolder151 f(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3310B236E5CBL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder151)((Object)z.k((short)n10, this, S[SpeedMine.c("z", (int)30288, (long)(0x7C7FCA4857E05A37L ^ l10))], (short)n11, n12));
    }

    private final BlocksValue Ni(int n10, char c10, short s10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x1CC15E9BBD79L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (BlocksValue)((Object)d.k((short)n11, this, S[SpeedMine.c("z", (int)30038, (long)(0x3FFB792CA83C8185L ^ l10))], (short)n12, n13));
    }

    private final Color j(long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ c;
        long l12 = l11 ^ 0x7AB59660B126L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Color)Y.k((short)n10, this, S[SpeedMine.c("z", (int)911, (long)(0x7EEFCF5781027B02L ^ l11))], (short)n11, n12);
    }

    private final Color NQ(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x47B807BF7F88L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)l.k((short)n10, this, S[SpeedMine.c("z", (int)30790, (long)(0x73AA49A42D2ECE44L ^ l10))], (short)n11, n12);
    }

    @NotNull
    public final AtomicBoolean A() {
        return b;
    }

    public final void r(short a10, @NotNull AtomicBoolean atomicBoolean, char a11, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ c;
        Intrinsics.checkNotNullParameter(atomicBoolean, (String)((Object)SpeedMine.b("p", (int)20238, (long)(0x4D080797AD681ACDL ^ l10))));
        b = atomicBoolean;
    }

    @NotNull
    public final LinkedList k() {
        return K;
    }

    public final void p(@NotNull LinkedList linkedList, int a10, int a11, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ c;
        Intrinsics.checkNotNullParameter(linkedList, (String)((Object)SpeedMine.b("p", (int)21129, (long)(0x7E9B815A85B3E6F5L ^ l10))));
        K = linkedList;
    }

    @Override
    public void a(long l10) {
        long l11 = l10 ^ 0x3D8CDF8C797CL;
        this.B(EnumHolder126.TOGGLE, l11);
    }

    @Override
    public void n(long l10) {
        long l11 = l10 ^ 0x6EF7F989E056L;
        this.B(EnumHolder126.TOGGLE, l11);
    }

    private final void B(EnumHolder126 u72, long l10) {
        block6: {
            long l11 = (l10 = c ^ l10) ^ 0x24CD1F3E8B95L;
            Iterable iterable = K;
            CallSite callSite = ReflectionInterop.a("A", (long)271245729759674246L, (long)l10);
            boolean bl2 = false;
            block2: for (Object t10 : iterable) {
                WorldUtil01 ef2 = (WorldUtil01)t10;
                boolean bl3 = false;
                try {
                    ef2.U(u72, l11);
                    do {
                        CallSite callSite2 = callSite;
                        if (l10 > 0L) {
                            if (callSite2 == false) break block6;
                            callSite2 = callSite;
                        }
                        if (callSite2 != false) continue block2;
                    } while (l10 <= 0L);
                    break;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            K.clear();
            O = null;
            b.set(false);
        }
    }

    @Flow(priority=-10)
    private final void j(PlayerUpdateEvent playerUpdateEvent) {
        block41: {
            int n10;
            boolean bl2;
            int n11;
            int n12;
            int n13;
            long l10;
            block38: {
                InteractionManagerAccessor interactionManagerAccessor;
                long l11;
                block39: {
                    SpeedMine y62;
                    long l12;
                    long l13;
                    block37: {
                        block34: {
                            EnumHolder67 hq2;
                            EnumHolder67 hq3;
                            long l14;
                            block35: {
                                long l15;
                                block36: {
                                    boolean bl3;
                                    block32: {
                                        long l16;
                                        block33: {
                                            block31: {
                                                block30: {
                                                    long l17 = l10 = c ^ 0x66784F19B6E0L;
                                                    l11 = l17 ^ 0x762016966C15L;
                                                    l14 = l17 ^ 0x466793F0B440L;
                                                    l13 = l17 ^ 0x57AFAD3EFA2EL;
                                                    long l18 = l17 ^ 0x15003B24B033L;
                                                    n13 = (int)(l18 >>> 48);
                                                    n12 = (int)(l18 << 16 >>> 32);
                                                    n11 = (int)(l18 << 48 >>> 48);
                                                    l16 = l17 ^ 0x751BE9A1F586L;
                                                    l12 = l17 ^ 0x1BAF0D099826L;
                                                    l15 = l17 ^ 0x3D604CC16F69L;
                                                    bl2 = true;
                                                    try {
                                                        try {
                                                            bl3 = Mc.f((long)l16).getAbilities().creativeMode;
                                                            if (!bl2) break block30;
                                                            if (bl3) break block31;
                                                        }
                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        bl3 = b.get();
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                try {
                                                    if (!bl2) break block32;
                                                    if (!bl3) break block33;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            return;
                                        }
                                        bl3 = Mc.f(l16).isUsingItem();
                                    }
                                    try {
                                        try {
                                            if (!bl3) break block34;
                                            hq3 = this.L(l15);
                                            hq2 = EnumHolder67.PAUSE;
                                            if (!bl2) break block35;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (hq3 != hq2) break block36;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    return;
                                }
                                try {
                                    y62 = this;
                                    if (!bl2) break block37;
                                    hq3 = y62.L(l15);
                                    hq2 = EnumHolder67.RESET;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            try {
                                if (hq3 == hq2) {
                                    this.B(EnumHolder126.EATING, l14);
                                }
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        y62 = this;
                    }
                    try {
                        try {
                            try {
                                if (y62.N7(l13) != EnumHolder148.DAMAGE) break block38;
                                ClientPlayerInteractionManager clientPlayerInteractionManager = Mc.r(l12);
                                long cfr_ignoredFixall = 0x568D93E0255DE404L ^ l10;
                                Intrinsics.checkNotNull(clientPlayerInteractionManager, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.InteractionManagerAccessor");
                                interactionManagerAccessor = (InteractionManagerAccessor)clientPlayerInteractionManager;
                                if (!bl2) break block39;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (!(interactionManagerAccessor.getCurBlockDamageMP() < this.t(l11))) break block38;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ClientPlayerInteractionManager clientPlayerInteractionManager = Mc.r(l12);
                        long cfr_ignored_2 = 0x35CA385389186FC0L ^ l10;
                        Intrinsics.checkNotNull(clientPlayerInteractionManager, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.InteractionManagerAccessor");
                        interactionManagerAccessor = (InteractionManagerAccessor)clientPlayerInteractionManager;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                interactionManagerAccessor.setCurBlockDamageMP(this.t(l11));
            }
            for (Map.Entry entry : ((Map)q).entrySet()) {
                block40: {
                    Object object;
                    block42: {
                        try {
                            try {
                                try {
                                    try {
                                        if (!bl2) break block40;
                                        long cfr_ignored_3 = 0x7A76D2766EA8320AL ^ l10;
                                        long l19 = Mc.Z() - ((Number)entry.getValue()).longValue() - 200L;
                                        n10 = l19 == 0L ? 0 : (l19 < 0L ? -1 : 1);
                                        if (!bl2) break block41;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (n10 > 0) break block42;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                object = Mc.i((char)n13, n12, (short)n11);
                                if (!bl2) break block40;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (!object.isAir((BlockPos)entry.getKey())) continue;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    object = q.remove(entry.getKey());
                }
                if (bl2) continue;
            }
            n10 = K.removeIf(arg_0 -> SpeedMine.g(SpeedMine::S, arg_0));
        }
    }

    @Flow
    private final void D(UpdateBlockBreakingProgressEvent updateBlockBreakingProgressEvent) {
        long l10 = c ^ 0x1BDE01852B94L;
        long l11 = l10 ^ 0x2A09E3A2675AL;
        try {
            if (this.N7(l11) == EnumHolder148.PACKET) {
                updateBlockBreakingProgressEvent.cancel();
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void Q(Render3DEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [15[TRYBLOCK]], but top level block is 16[SWITCH]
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
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow
    private final void V(AttackBlockEvent attackBlockEvent) {
        SpeedMine y62;
        long l10;
        block11: {
            block12: {
                boolean bl2;
                boolean bl3;
                long l11;
                block10: {
                    long l12;
                    long l13 = l12 = c ^ 0x65C1D05B7036L;
                    l11 = l13 ^ 0x5416327C3CF8L;
                    long l14 = l13 ^ 0x76A276E33350L;
                    l10 = l13 ^ 0x86C90819F47L;
                    long l15 = l13 ^ 0x48EF63A83F0AL;
                    bl3 = true;
                    try {
                        try {
                            bl2 = this.D(attackBlockEvent.getPos(), l15);
                            if (!bl3) break block10;
                            if (!bl2) return;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = Mc.f((long)l14).getAbilities().creativeMode;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    try {
                        try {
                            if (bl2) return;
                            y62 = this;
                            if (!bl3) break block11;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (y62.N7(l11) != EnumHolder148.DAMAGE) break block12;
                        return;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            attackBlockEvent.cancel();
            y62 = this;
        }
        y62.a(l10, attackBlockEvent.getPos(), attackBlockEvent.getDirection());
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void a(long a, @NotNull BlockPos pos, @NotNull Direction direction) {
        block46: {
            block55: {
                block53: {
                    block51: {
                        block52: {
                            block54: {
                                block47: {
                                    block48: {
                                        block49: {
                                            block50: {
                                                block45: {
                                                    block43: {
                                                        block44: {
                                                            block41: {
                                                                EnumHolder135 = a = SpeedMine.c ^ a;
                                                                var5_4 = EnumHolder135 ^ 69002923860691L;
                                                                var7_5 = EnumHolder135 ^ 9594033491431L;
                                                                var9_6 = EnumHolder135 ^ 31291963403643L;
                                                                Proxy = EnumHolder135 ^ 55573985829144L;
                                                                var11_7 = Proxy >>> 8;
                                                                var13_8 = (int)(Proxy << 56 >>> 56);
                                                                var14_9 = EnumHolder135 ^ 98131041833001L;
                                                                var16_10 = EnumHolder135 ^ 37626851090721L;
                                                                var18_11 = EnumHolder135 ^ 41318763494478L;
                                                                ShaderManager = ReflectionInterop.a("A", (long)-1233970214910696944L, (long)a);
                                                                Intrinsics.checkNotNullParameter(pos, (String)SpeedMine.b("p", (int)6294, (long)(654652232884183392L ^ a)));
                                                                Intrinsics.checkNotNullParameter(direction, (String)SpeedMine.b("p", (int)22747, (long)(5777993300929913095L ^ a)));
                                                                var20_12 = ShaderManager;
                                                                try {
                                                                    try {
                                                                        Internal36 = this.D(pos, var16_10);
                                                                        if (var20_12 != false) break block41;
                                                                        if (Internal36) {
                                                                        }
                                                                        ** GOTO lbl52
                                                                    }
                                                                    catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    Internal36 = Mc.f((long)var9_6).getAbilities().creativeMode;
                                                                }
                                                                catch (NoWhenBranchMatchedException EnumHolder136) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                            }
                                                            try {
                                                                block42: {
                                                                    try {
                                                                        try {
                                                                            if (Internal36) break block42;
                                                                            EnumHolder137 = this;
                                                                            if (a < 0L || var20_12 != false) break block43;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        if (EnumHolder137.N7(var5_4) != EnumHolder148.DAMAGE) break block44;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                }
                                                                return;
                                                            }
                                                            catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                        }
                                                        EnumHolder137 = this;
                                                    }
                                                    try {
                                                        try {
                                                            v10 = EnumHolder137.s(var11_7, pos, (byte)var13_8);
                                                            v11 /* !! */  = var20_12;
                                                            if (a >= 0L) {
                                                                if (v11 /* !! */  != false) break block45;
                                                                if (v10 != 0) break block46;
                                                            }
                                                            ** GOTO lbl85
                                                        }
                                                        catch (NoWhenBranchMatchedException v12) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        v10 = this.p(var14_9);
                                                    }
                                                    catch (NoWhenBranchMatchedException v13) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            v11 /* !! */  = var20_12;
lbl85:
                                                            // WatermarkWidget sources

                                                            if (a >= 0L) {
                                                                if (v11 /* !! */  != false) break block47;
                                                                if (v10 != 0) break block48;
                                                            }
                                                            ** GOTO lbl127
                                                        }
                                                        catch (NoWhenBranchMatchedException v14) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        v15 = ((Collection)SpeedMine.K).isEmpty();
                                                        if (var20_12 != false) break block49;
                                                    }
                                                    catch (NoWhenBranchMatchedException v16) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    if (v15) break block50;
                                                }
                                                catch (NoWhenBranchMatchedException v17) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                v15 = true;
                                                break block49;
                                            }
                                            v15 = false;
                                        }
                                        try {
                                            if (v15) {
                                                ((WorldUtil01)SpeedMine.K.removeFirst()).Y(var7_5);
                                            }
                                        }
                                        catch (NoWhenBranchMatchedException v18) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    v10 = this.p(var14_9);
                                }
                                try {
                                    try {
                                        try {
                                            v11 /* !! */  = var20_12;
lbl127:
                                            // WatermarkWidget sources

                                            if (a > 0L) {
                                                if (v11 /* !! */  != false) break block51;
                                                if (v10 == 0) break block52;
                                            }
                                            ** GOTO lbl177
                                        }
                                        catch (NoWhenBranchMatchedException v19) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        v10 = SpeedMine.K.size();
                                        v11 /* !! */  = (CallSite)WatermarkWidget;
                                        if (a < 0L || var20_12 != false) break block53;
                                    }
                                    catch (NoWhenBranchMatchedException v20) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (v10 < v11 /* !! */ ) break block52;
                                }
                                catch (NoWhenBranchMatchedException v21) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                var21_13 = SpeedMine.K;
                                var22_14 = false;
                                block32: for (T v22 : var21_13) {
                                    block33: while (true) {
                                        v23 = var24_18 = v22;
                                        do {
                                            var25_19 = (WorldUtil01)v23;
                                            var26_20 = false;
                                            if (!Intrinsics.areEqual(var25_19.r(), SpeedMine.M)) continue block32;
                                            v22 = var24_18;
                                            if (a <= 0L) continue block33;
                                        } while (var20_12 != false);
                                        break;
                                    }
                                    break block54;
                                }
                                throw new NoSuchElementException((String)SpeedMine.b("p", (int)20150, (long)(5129678230079616800L ^ a)));
                            }
                            var22_15 = (WorldUtil01)v22;
                            var23_17 = false;
                            var22_15.Y(var7_5);
                            SpeedMine.K.remove(var22_15);
                        }
                        SpeedMine.M = pos;
                        v10 = SpeedMine.K.size();
                    }
                    try {
                        v11 /* !! */  = var20_12;
lbl177:
                        // WatermarkWidget sources

                        if (a < 0L) break block53;
                        if (v11 /* !! */  != false) break block55;
                        v11 /* !! */  = (CallSite)WatermarkWidget;
                    }
                    catch (NoWhenBranchMatchedException v24) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (v10 >= v11 /* !! */ ) {
                        throw new Exception((String)SpeedMine.b("p", (int)9613, (long)(2868544969064275031L ^ a)));
                    }
                }
                catch (NoWhenBranchMatchedException v25) {
                    throw new NoWhenBranchMatchedException();
                }
                v10 = (int)SpeedMine.K.add(new WorldUtil01(pos, var18_11, direction));
            }
            Mc.f(var9_6).swingHand(Hand.MAIN_HAND);
        }
    }

    @Flow
    private final void P(AfterReceivePacket afterReceivePacket) {
        block22: {
            boolean bl2;
            boolean bl3;
            long l10;
            long l11;
            int n10;
            int n11;
            int n12;
            long l12;
            long l13;
            block24: {
                SpeedMine y62;
                long l14;
                block23: {
                    long l15 = l13 = c ^ 0x4FD1754AAA2AL;
                    l12 = l15 ^ 0x541EF9487853L;
                    long l16 = l15 ^ 0xBA5BAD55DF2L;
                    n12 = (int)(l16 >>> 32);
                    n11 = (int)(l16 << 32 >>> 48);
                    n10 = (int)(l16 << 48 >>> 48);
                    l11 = l15 ^ 0x38E3879E3CF4L;
                    l10 = l15 ^ 0x209350450952L;
                    l14 = l15 ^ 0x57BC7C647B10L;
                    long l17 = l15 ^ 0x60A556C8434EL;
                    bl3 = false;
                    try {
                        try {
                            try {
                                if (!(afterReceivePacket.getPacket() instanceof BlockUpdateS2CPacket)) break block22;
                                y62 = this;
                                if (bl3) break block23;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (y62.s(l17) != EnumHolder33.GRIM) break block22;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        y62 = this;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    try {
                        bl2 = y62.Nd(l14);
                        if (bl3) break block24;
                        if (!bl2) break block22;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    bl2 = Intrinsics.areEqual(((BlockUpdateS2CPacket)afterReceivePacket.getPacket()).getState().getBlock(), Blocks.OBSIDIAN);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (bl2) {
                Iterator iterator2 = K.iterator();
                long cfr_ignored_0 = 0x10C90F8DF1CD43E1L ^ l13;
                Intrinsics.checkNotNullExpressionValue(iterator2, "iterator(...)");
                Iterator iterator3 = iterator2;
                while (iterator3.hasNext()) {
                    block27: {
                        boolean bl4;
                        WorldUtil01 ef2;
                        block28: {
                            block26: {
                                BlockPos blockPos;
                                block25: {
                                    Object e10 = iterator3.next();
                                    long cfr_ignoredFixall = 0x6D2BC6C8CC58417L ^ l13;
                                    Intrinsics.checkNotNullExpressionValue(e10, "next(...)");
                                    ef2 = (WorldUtil01)e10;
                                    try {
                                        bl4 = ef2.R(l12);
                                        if (bl3) break block25;
                                        if (!bl4) continue;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bl4 = Intrinsics.areEqual(ef2.r(), ((BlockUpdateS2CPacket)afterReceivePacket.getPacket()).getPos());
                                }
                                try {
                                    if (bl3) break block26;
                                    if (!bl4) continue;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                long cfr_ignored_2 = 0xA7D4F43A0FFDF0AL ^ l13;
                                Intrinsics.checkNotNullExpressionValue(((BlockUpdateS2CPacket)afterReceivePacket.getPacket()).getPos(), "getPos(...)");
                                bl4 = this.r(n12, (short)n11, blockPos, (char)n10);
                            }
                            try {
                                try {
                                    try {
                                        if (bl3) break block27;
                                        if (!bl4) break block28;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bl4 = this.r(l11);
                                    if (bl3) break block27;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (bl4) continue;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        bl4 = ef2.t(l10, true);
                    }
                    if (!bl3) continue;
                }
            }
        }
    }

    @Flow
    private final void Z(AfterSendPacket afterSendPacket) {
        block15: {
            SpeedMine y62;
            long l10;
            long l11;
            long l12;
            block17: {
                boolean bl2;
                long l13;
                block16: {
                    boolean bl3;
                    block14: {
                        long l14 = l12 = c ^ 0x69AA08A74789L;
                        long l15 = l14 ^ 0x4E74CCD9E563L;
                        int n10 = (int)(l15 >>> 32);
                        int n11 = (int)(l15 << 32 >>> 48);
                        int n12 = (int)(l15 << 48 >>> 48);
                        l13 = l14 ^ 0x171386EA7702L;
                        l11 = l14 ^ 0x52884A2F0C34L;
                        l10 = l14 ^ 0x46DE2B25AEEDL;
                        bl2 = false;
                        try {
                            try {
                                try {
                                    bl3 = afterSendPacket.getPacket() instanceof UpdateSelectedSlotC2SPacket;
                                    if (bl2) break block14;
                                    if (!bl3) break block15;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                y62 = this;
                                if (bl2) break block16;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            bl3 = y62.S(n10, (char)n11, n12);
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    if (!bl3) break block15;
                    y62 = this;
                }
                try {
                    try {
                        if (bl2) break block17;
                        if (y62.Nx(l13) == EnumHolder84.Silent) break block15;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    y62 = this;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                if (y62.s(l10) != EnumHolder33.GRIM) {
                    long cfr_ignored_0 = 0x647DF2865B5D84E1L ^ l12;
                    LambdaFn01.K(LambdaFn01.V, 0, (byte)0, false, SpeedMine::P, 6, l11, null);
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Flow
    private final void p(CollisionEvent collisionEvent) {
        block9: {
            long l10 = c ^ 0x13EAACAAAFAEL;
            long l11 = l10 ^ 0x734403FB868EL;
            boolean bl2 = false;
            if (this.H(l11)) {
                Map object3 = q;
                boolean bl3 = false;
                Map map = object3;
                Map map2 = new LinkedHashMap();
                boolean bl4 = false;
                Iterator iterator2 = map.entrySet().iterator();
                while (iterator2.hasNext()) {
                    block10: {
                        Object object;
                        Map.Entry entry;
                        Map.Entry entry2 = entry = iterator2.next();
                        boolean bl5 = false;
                        try {
                            try {
                                if (bl2) break block9;
                                object = collisionEvent.getPos();
                                if (bl2) break block10;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (!Intrinsics.areEqual(object, entry2.getKey())) continue;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        object = map2.put(entry.getKey(), entry.getValue());
                    }
                    if (!bl2) continue;
                    break;
                }
                for (Map.Entry entry : map2.entrySet()) {
                    CollisionEvent collisionEvent2;
                    block11: {
                        try {
                            collisionEvent2 = collisionEvent;
                            if (bl2) break block11;
                            if (!Intrinsics.areEqual(collisionEvent2.getPos(), entry.getKey())) continue;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        collisionEvent2 = collisionEvent;
                    }
                    BlockState blockState = Blocks.AIR.getDefaultState();
                    long cfr_ignored_0 = 0x38D0CF57C6AE743AL ^ l10;
                    Intrinsics.checkNotNullExpressionValue(blockState, "defaultBlockState(...)");
                    collisionEvent2.setState(blockState);
                    if (!bl2) continue;
                }
            }
        }
    }

    public final boolean H(long l10) {
        boolean bl2;
        block20: {
            block16: {
                boolean bl3;
                boolean bl4;
                block15: {
                    long l11 = l10 = c ^ l10;
                    long l12 = l11 ^ 0x79BA67B455F7L;
                    long l13 = l11 ^ 0x55BF360F05A8L;
                    bl4 = true;
                    try {
                        try {
                            bl3 = this.Z(l12);
                            if (!bl4) break block15;
                            if (!bl3) break block16;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl3 = this.u(l13);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                if (bl3) {
                    block19: {
                        Map map;
                        block17: {
                            Map map2;
                            block18: {
                                map2 = q;
                                boolean bl5 = false;
                                try {
                                    try {
                                        map = map2;
                                        if (!bl4) break block17;
                                        if (!map.isEmpty()) break block18;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bl2 = false;
                                    break block19;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            map = map2;
                        }
                        Iterator iterator2 = map.entrySet().iterator();
                        block10: while (iterator2.hasNext()) {
                            boolean bl6;
                            Map.Entry entry;
                            Map.Entry entry2 = entry = iterator2.next();
                            boolean bl7 = false;
                            long cfr_ignoredFixall = 0x8D54D2AAA6BCFFDL ^ l10;
                            long l14 = Mc.Z() - ((Number)entry2.getValue()).longValue() - 200L;
                            long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                            do {
                                bl6 = bl4;
                                do {
                                    if (bl6) {
                                        l15 = l15 < 0 ? (long)1 : (long)0;
                                    }
                                    if (l15 == false) continue block10;
                                    boolean bl8 = true;
                                    bl6 = bl4;
                                } while (l10 < 0L);
                            } while (!bl6);
                            break block19;
                        }
                        bl2 = false;
                    }
                    try {
                        if (l10 <= 0L) break block20;
                        if (!bl2) break block16;
                        bl2 = true;
                        break block20;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    public final boolean s(long a10, @NotNull BlockPos blockPos, byte a11) {
        boolean bl2;
        block12: {
            Iterable iterable;
            CallSite callSite;
            block10: {
                Iterable iterable2;
                block11: {
                    long l10 = (a10 << 8 | (long)a11 << 56 >>> 56) ^ c;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)-8185656195419721181L, (long)l10);
                    Intrinsics.checkNotNullParameter(blockPos, (String)((Object)SpeedMine.b("p", (int)21834, (long)(0x3123498E6AD54CCEL ^ l10))));
                    callSite = callSite2;
                    iterable2 = K;
                    boolean bl3 = false;
                    try {
                        try {
                            try {
                                try {
                                    iterable = iterable2;
                                    if (callSite == false) break block10;
                                    if (!(iterable instanceof Collection)) break block11;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                iterable = (Collection)iterable2;
                                if (callSite == false) break block10;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (!iterable.isEmpty()) break block11;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        bl2 = false;
                        break block12;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                iterable = iterable2;
            }
            for (Object t10 : iterable) {
                WorldUtil01 ef2 = (WorldUtil01)t10;
                boolean bl4 = false;
                boolean bl5 = Intrinsics.areEqual(ef2.r(), blockPos);
                while (bl5) {
                    bl5 = true;
                    if (a11 <= 0 || callSite == false) continue;
                    break block12;
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    private final void NX(long l10) {
        long l11 = l10 = c ^ l10;
        long l12 = l11 ^ 0x4B53CDA5CB0FL;
        long l13 = l11 ^ 0x4399F65CEA91L;
        VN0csc.G((Packet)new CloseHandledScreenC2SPacket(Mc.f((long)l12).currentScreenHandler.syncId), l13);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final float F(BlockState var1Fixall, BlockPos var2_2, int var3_3, long var4_4, boolean var6_5) {
        block22: {
            block24: {
                block20: {
                    block21: {
                        block18: {
                            block19: {
                                EnumHolder135 = var4_4 = SpeedMine.c ^ var4_4;
                                Proxy = EnumHolder135 ^ 76979550461391L;
                                var7_6 = (int)(Proxy >>> 48);
                                var8_7 = (int)(Proxy << 16 >>> 32);
                                var9_8 = (int)(Proxy << 48 >>> 48);
                                var10_9 = EnumHolder135 ^ 41888283875450L;
                                var12_10 = EnumHolder135 ^ 68747968339127L;
                                var14_11 = ReflectionInterop.a("A", (long)-2660537411045267626L, (long)var4_4);
                                try {
                                    try {
                                        ShaderManager = var1Fixall;
                                        if (var14_11 == false) break block18;
                                        if (!Intrinsics.areEqual(ShaderManager, Blocks.AIR.getDefaultState())) break block19;
                                    }
                                    catch (NoWhenBranchMatchedException Internal36) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    return 0.0f;
                                }
                                catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            ShaderManager = var1Fixall;
                        }
                        var15_12 = ShaderManager.getHardness((BlockView)Mc.i((char)var7_6, var8_7, (short)var9_8), var2_2);
                        try {
                            try {
                                cfr_temp_0 = var15_12 - 0.0f;
                                EnumHolder136 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                EnumHolder137 /* !! */  = var14_11;
                                if (var4_4 > 0L) {
                                    if (EnumHolder137 /* !! */  == false) break block20;
                                    if (EnumHolder136 >= 0) break block21;
                                }
                                ** GOTO lbl54
                            }
                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                throw new NoWhenBranchMatchedException();
                            }
                            return 0.0f;
                        }
                        catch (NoWhenBranchMatchedException RenderUtil08) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    EnumHolder136 = var3_3;
                }
                try {
                    EnumHolder137 /* !! */  = (CallSite)-1;
lbl54:
                    // WatermarkWidget sources

                    ItemUtil10 = EnumHolder136 == EnumHolder137 /* !! */  ? Mc.f(var10_9).getMainHandStack() : Mc.f(var10_9).getInventory().getStack(var3_3);
                }
                catch (NoWhenBranchMatchedException v10) {
                    throw new NoWhenBranchMatchedException();
                }
                var17_13 = ItemUtil10;
                Intrinsics.checkNotNull(var17_13);
                var16_14 = var17_13;
                try {
                    block23: {
                        try {
                            try {
                                v11 = this.t(var1Fixall, var12_10, var3_3, var6_5);
                                if (var4_4 >= 0L) {
                                    v12 = var15_12;
                                    if (var14_11 == false) break block22;
                                    v11 = v11 / v12;
                                }
                                if (!var1Fixall.isToolRequired()) break block23;
                            }
                            catch (NoWhenBranchMatchedException v13) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (!var16_14.isSuitableFor(var1Fixall)) break block24;
                        }
                        catch (NoWhenBranchMatchedException v14) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    v12 = 30.0f;
                    break block22;
                }
                catch (NoWhenBranchMatchedException v15) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            v12 = 100.0f;
        }
        return v11 / v12;
    }

    private final boolean r(int n10, short s10, BlockPos blockPos, char c10) {
        int n11;
        block10: {
            block9: {
                AutoCrystal o62;
                CallSite callSite;
                block8: {
                    long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ c;
                    long l11 = l10 ^ 0x5D60077A8B0FL;
                    callSite = ReflectionInterop.a("A", (long)-699984866106606919L, (long)l10);
                    try {
                        try {
                            o62 = AutoCrystal.V;
                            if (callSite != false) break block8;
                            if (!o62.Z(l11)) break block9;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        o62 = AutoCrystal.V;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    try {
                        if (o62.A7() == null) break block9;
                        double d10 = blockPos.getY();
                        PlayerEntity playerEntity = AutoCrystal.V.A7();
                        Intrinsics.checkNotNull(playerEntity);
                        double d11 = d10 - (playerEntity.getY() + 1.0);
                        n11 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                        if (callSite != false) break block10;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (n11 <= 0) break block9;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                n11 = 1;
                break block10;
            }
            n11 = 0;
        }
        return n11 != 0;
    }

    private final float y(BlockState blockState, int n10, long l10) {
        float f10;
        block6: {
            int n11;
            long l11;
            block5: {
                l11 = (l10 = c ^ l10) ^ 0x4F6B75508B4CL;
                f10 = 1.0f;
                CallSite callSite = ReflectionInterop.a("A", (long)-8586291092526627801L, (long)l10);
                try {
                    try {
                        n11 = n10;
                        if (callSite != false) break block5;
                        if (n11 == -1) break block6;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    n11 = Mc.f(l11).getInventory().getStack(n10).isEmpty() ? 1 : 0;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            if (n11 == 0) {
                f10 *= Mc.f(l11).getInventory().getStack(n10).getMiningSpeedMultiplier(blockState);
            }
        }
        return f10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final float t(BlockState var1Fixall, long var2_2, int var4_3, boolean var5_4) {
        block44: {
            block42: {
                block43: {
                    block40: {
                        block41: {
                            block38: {
                                block39: {
                                    block36: {
                                        block37: {
                                            block34: {
                                                block35: {
                                                    block32: {
                                                        block33: {
                                                            EnumHolder135 = var2_2 = SpeedMine.c ^ var2_2;
                                                            var6_5 = EnumHolder135 ^ 139619150235784L;
                                                            var8_6 = EnumHolder135 ^ 134299840071073L;
                                                            var10_7 = EnumHolder135 ^ 20792677088124L;
                                                            var12_8 = EnumHolder135 ^ 88825586547741L;
                                                            var14_9 = EnumHolder135 ^ 96710704238465L;
                                                            var17_10 = this.y(var1Fixall, var4_3, var14_9);
                                                            var16_11 = ReflectionInterop.a("A", (long)-4122900942317716851L, (long)var2_2);
                                                            try {
                                                                try {
                                                                    try {
                                                                        cfr_temp_0 = var17_10 - 1.0f;
                                                                        Proxy = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                                        if (var16_11 == false) break block32;
                                                                        if (Proxy <= 0) break block33;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException ShaderManager) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    Proxy = var4_3;
                                                                    if (var16_11 == false) break block32;
                                                                }
                                                                catch (NoWhenBranchMatchedException Internal36) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                if (Proxy == -1) break block33;
                                                            }
                                                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            EnumHolder136 = Mc.f(var8_6).getInventory().getStack(var4_3);
                                                            Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)SpeedMine.b("p", (int)1994, (long)(5684701473096816268L ^ var2_2)));
                                                            var18_12 = EnumHolder136;
                                                            EnumHolder137 = Enchantments.EFFICIENCY;
                                                            Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)SpeedMine.b("p", (int)25402, (long)(5079872840149676569L ^ var2_2)));
                                                            var19_13 = su.catlean.ItemUtil03.F(var18_12, var12_8, EnumHolder137);
                                                            try {
                                                                try {
                                                                    try {
                                                                        Proxy = var19_13;
                                                                        if (var16_11 == false) break block32;
                                                                        if (Proxy <= 0) break block33;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    Proxy = (float)var18_12.isEmpty();
                                                                    RenderUtil08 = var16_11;
                                                                    if (var2_2 >= 0L) {
                                                                        if (RenderUtil08 == false) break block32;
                                                                    }
                                                                    ** GOTO lbl75
                                                                }
                                                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                if (Proxy != false) break block33;
                                                            }
                                                            catch (NoWhenBranchMatchedException v10) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            var17_10 += (float)(StrictMath.pow(var19_13, WatermarkWidget.0) + (double)true);
                                                        }
                                                        Proxy = (float)Mc.f(var8_6).hasStatusEffect(StatusEffects.HASTE);
                                                    }
                                                    try {
                                                        RenderUtil08 = var16_11;
lbl75:
                                                        // WatermarkWidget sources

                                                        if (var2_2 >= 0L) {
                                                            if (RenderUtil08 == false) break block34;
                                                            if (Proxy == false) break block35;
                                                        }
                                                        ** GOTO lbl93
                                                    }
                                                    catch (NoWhenBranchMatchedException v11) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    v12 = (float)true;
                                                    v13 = Mc.f(var8_6).getStatusEffect(StatusEffects.HASTE);
                                                    Intrinsics.checkNotNull(v13);
                                                    var17_10 *= v12 + (float)(v13.getAmplifier() + 1) * 0.2f;
                                                }
                                                Proxy = (float)Mc.f(var8_6).hasStatusEffect(StatusEffects.MINING_FATIGUE);
                                            }
                                            try {
                                                RenderUtil08 = var16_11;
lbl93:
                                                // WatermarkWidget sources

                                                if (var2_2 >= 0L) {
                                                    if (RenderUtil08 == false) break block36;
                                                    if (Proxy == false) break block37;
                                                }
                                                ** GOTO lbl111
                                            }
                                            catch (NoWhenBranchMatchedException v14) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            v15 = 0.3f;
                                            v16 = Mc.f(var8_6).getStatusEffect(StatusEffects.MINING_FATIGUE);
                                            Intrinsics.checkNotNull(v16);
                                            var17_10 *= (float)Math.pow(v15, v16.getAmplifier() + 1);
                                        }
                                        Proxy = (float)Mc.f(var8_6).isSubmergedInWater();
                                    }
                                    try {
                                        RenderUtil08 = var16_11;
lbl111:
                                        // WatermarkWidget sources

                                        if (var2_2 >= 0L) {
                                            if (RenderUtil08 == false) break block38;
                                            if (Proxy == false) break block39;
                                        }
                                        ** GOTO lbl130
                                    }
                                    catch (NoWhenBranchMatchedException v17) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    v18 = Mc.f(var8_6).getAttributeInstance(EntityAttributes.SUBMERGED_MINING_SPEED);
                                    Intrinsics.checkNotNull(v18);
                                    var17_10 *= (float)v18.getValue();
                                }
                                Proxy = (float)var5_4;
                            }
                            try {
                                try {
                                    try {
                                        RenderUtil08 = var16_11;
lbl130:
                                        // WatermarkWidget sources

                                        if (RenderUtil08 == false) break block40;
                                        if (Proxy != false) break block41;
                                    }
                                    catch (NoWhenBranchMatchedException v19) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    Proxy = (float)FreeCam.N.Z(var10_7);
                                    if (var2_2 < 0L || var16_11 == false) break block40;
                                }
                                catch (NoWhenBranchMatchedException v20) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (Proxy != false) break block41;
                            }
                            catch (NoWhenBranchMatchedException v21) {
                                throw new NoWhenBranchMatchedException();
                            }
                            var17_10 /= 5.0f;
                        }
                        try {
                            v22 = var17_10;
                            v23 = 0.0f;
                            if (var16_11 == false) break block42;
                            cfr_tempFixall = v22 - v23;
                            Proxy = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                        }
                        catch (NoWhenBranchMatchedException v24) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        if (Proxy >= 0) break block43;
                        v25 = 0.0f;
                        break block44;
                    }
                    catch (NoWhenBranchMatchedException v26) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                v22 = var17_10;
                v23 = this.NO(var6_5);
            }
            v25 = v22 * v23;
        }
        return v25;
    }

    private final int w(BlockPos blockPos, long l10) {
        int n10;
        block4: {
            long l11;
            block5: {
                l11 = (l10 = c ^ l10) ^ 0x6C454D2B9BDAL;
                int n11 = this.t(l11, blockPos, true);
                CallSite callSite = ReflectionInterop.a("A", (long)7502794889350046959L, (long)l10);
                try {
                    try {
                        n10 = n11;
                        if (callSite != false) break block4;
                        if (n10 == -1) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return n11;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            n10 = this.t(l11, blockPos, false);
        }
        return n10;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final int t(long var1Fixall, BlockPos var3_2, boolean var4_3) {
        block73: {
            block61: {
                block74: {
                    block56: {
                        block57: {
                            EnumHolder135 = var1Fixall = SpeedMine.c ^ var1Fixall;
                            Proxy = EnumHolder135 ^ 57190430471303L;
                            var5_4 = (int)(Proxy >>> 48);
                            var6_5 = (int)(Proxy << 16 >>> 32);
                            var7_6 = (int)(Proxy << 48 >>> 48);
                            var8_7 = EnumHolder135 ^ 92464166711602L;
                            var10_8 = EnumHolder135 ^ 66882567458799L;
                            var12_9 = EnumHolder135 ^ 139587276310670L;
                            var15_10 = -1;
                            var14_11 = ReflectionInterop.a("A", (long)-5594687542188700130L, (long)var1Fixall);
                            try {
                                ShaderManager = var4_3 != 0 ? 3.4028235E38f : 1.4E-45f;
                            }
                            catch (NoWhenBranchMatchedException Internal36) {
                                throw new NoWhenBranchMatchedException();
                            }
                            var16_12 = ShaderManager;
                            ReflectionUtil156 = Mc.i((char)var5_4, var6_5, (short)var7_6).getBlockState(var3_2);
                            Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)SpeedMine.b("p", (int)4605, (long)(8658310764599620733L ^ var1Fixall)));
                            var17_13 = ReflectionUtil156;
                            try {
                                try {
                                    EnumHolder136 /* !! */  = var17_13.getBlock() instanceof AirBlock;
                                    if (var14_11 == false) break block56;
                                    if (EnumHolder136 /* !! */  == 0) break block57;
                                }
                                catch (NoWhenBranchMatchedException EnumHolder137) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                return -1;
                            }
                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        EnumHolder136 /* !! */  = var18_14 = SpeedMine.c("z", (int)25326, (long)(1097521571639356062L ^ var1Fixall));
                    }
                    while (var18_14 < SpeedMine.c("z", (int)77, (long)(346454798125434932L ^ var1Fixall))) {
                        block63: {
                            block64: {
                                block65: {
                                    block72: {
                                        block70: {
                                            block71: {
                                                block68: {
                                                    block66: {
                                                        block58: {
                                                            block62: {
                                                                block59: {
                                                                    try {
                                                                        try {
                                                                            block60: {
                                                                                try {
                                                                                    RenderUtil08 /* !! */  = (int)var14_11;
lbl46:
                                                                                    // WatermarkWidget sources

                                                                                    while (RenderUtil08 /* !! */  != 0) {
                                                                                        ItemUtil10 = Mc.f(var8_7).getInventory();
                                                                                        v10 = var18_14;
                                                                                        if (var1Fixall <= 0L) break block58;
                                                                                        v11 = SpeedMine.c("z", (int)8640, (long)(5757003662528162186L ^ var1Fixall));
                                                                                        if (var14_11 == false) break block59;
                                                                                        break block60;
                                                                                    }
                                                                                    break block61;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v12) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                            }
                                                                            if (v10 < v11) break block62;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v13) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        v14 = var18_14;
                                                                        v11 = SpeedMine.c("z", (int)31896, (long)(1102108009104176340L ^ var1Fixall));
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v15) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                }
                                                                v10 = v14 - v11;
                                                                break block58;
                                                            }
                                                            v10 = var18_14;
                                                        }
                                                        Intrinsics.checkNotNullExpressionValue(ItemUtil10.getStack(v10), (String)SpeedMine.b("p", (int)14374, (long)(9165490595104333219L ^ var1Fixall)));
                                                        try {
                                                            block67: {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        v16 = var14_11;
                                                                                        if (var1Fixall < 0L) break block63;
                                                                                        if (v16 == false) break block64;
                                                                                        if (Intrinsics.areEqual(var19_15, ItemStack.EMPTY)) break block65;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v17) {
                                                                                        throw new NoWhenBranchMatchedException();
                                                                                    }
                                                                                    v18 = var19_15.isSuitableFor(var17_13);
                                                                                    if (var14_11 == false) break block66;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v19) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                                if (var1Fixall < 0L) break block66;
                                                                                if (v18 != 0) break block67;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v20) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                            v18 = var4_3;
                                                                            v21 /* !! */  = var14_11;
                                                                            if (var1Fixall > 0L) {
                                                                                if (v21 /* !! */  == false) break block66;
                                                                            }
                                                                            ** GOTO lbl146
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v22) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        if (var1Fixall <= 0L) break block66;
                                                                        if (v18 == 0) break block67;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v23) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    if (var14_11 != false) break block65;
                                                                }
                                                                catch (NoWhenBranchMatchedException v24) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                            }
                                                            v18 = var19_15.getMaxDamage() - var19_15.getDamage();
                                                        }
                                                        catch (NoWhenBranchMatchedException v25) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    try {
                                                        block69: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            v21 /* !! */  = var14_11;
lbl146:
                                                                            // WatermarkWidget sources

                                                                            if (var1Fixall >= 0L) {
                                                                                if (v21 /* !! */  == false) break block68;
                                                                                v21 /* !! */  = (CallSite)4;
                                                                            }
                                                                            if (v18 > v21 /* !! */ ) break block69;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v26) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                        v18 = (int)ToolSaver.N.Z(var10_8);
                                                                        if (var14_11 == false) break block68;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v27) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    if (var1Fixall <= 0L) break block68;
                                                                    if (v18 == 0) break block69;
                                                                }
                                                                catch (NoWhenBranchMatchedException v28) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                if (var14_11 != false) break block65;
                                                            }
                                                            catch (NoWhenBranchMatchedException v29) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                        }
                                                        v30 = Enchantments.EFFICIENCY;
                                                        Intrinsics.checkNotNullExpressionValue(v30, (String)SpeedMine.b("p", (int)24131, (long)(1832626418739542925L ^ var1Fixall)));
                                                        v18 = su.catlean.ItemUtil03.F(var19_15, var12_9, v30);
                                                    }
                                                    catch (NoWhenBranchMatchedException v31) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                var20_16 = (float)v18 + var19_15.getMiningSpeedMultiplier(Mc.i((char)var5_4, var6_5, (short)var7_6).getBlockState(var3_2));
                                                try {
                                                    try {
                                                        try {
                                                            v32 /* !! */  = var4_3;
                                                            v33 = var14_11;
                                                            if (var1Fixall <= 0L) ** GOTO lbl233
                                                            if (v33 == false) break block70;
                                                            if (v32 /* !! */  == 0) {
                                                            }
                                                            ** GOTO lbl224
                                                        }
                                                        catch (NoWhenBranchMatchedException v34) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        v32 /* !! */  = var20_16 == var16_12 ? 0 : (var20_16 > var16_12 ? 1 : -1);
                                                        if (var1Fixall > 0L) {
                                                            if (var14_11 == false) break block71;
                                                        }
                                                        ** GOTO lbl222
                                                    }
                                                    catch (NoWhenBranchMatchedException v35) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    if (v32 /* !! */  <= 0) break block65;
                                                }
                                                catch (NoWhenBranchMatchedException v36) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                var16_12 = var20_16;
                                                v37 = var18_14;
                                            }
                                            var15_10 = v37;
                                            try {
                                                v32 /* !! */  = (int)var14_11;
lbl222:
                                                // WatermarkWidget sources

                                                if (var1Fixall <= 0L) break block70;
                                                if (v32 /* !! */  != 0) break block65;
lbl224:
                                                // WatermarkWidget sources

                                                v32 /* !! */  = var20_16 == var16_12 ? 0 : (var20_16 < var16_12 ? -1 : 1);
                                            }
                                            catch (NoWhenBranchMatchedException v38) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        try {
                                            v33 = var14_11;
lbl233:
                                            // WatermarkWidget sources

                                            if (v33 == false) break block72;
                                            if (v32 /* !! */  >= 0) break block65;
                                        }
                                        catch (NoWhenBranchMatchedException v39) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        var16_12 = var20_16;
                                        v32 /* !! */  = var18_14;
                                    }
                                    var15_10 = v32 /* !! */ ;
                                }
                                ++var18_14;
                            }
                            v16 = var14_11;
                        }
                        if (v16 != false) continue;
                    }
                    try {
                        try {
                            RenderUtil08 /* !! */  = var15_10;
                            if (var1Fixall <= 0L) ** GOTO lbl46
                            if (var1Fixall <= 0L) break block73;
                            v40 = SpeedMine.c("z", (int)31896, (long)(1102108009104176340L ^ var1Fixall));
                            if (var14_11 == false) break block74;
                            if (RenderUtil08 /* !! */  < v40) break block61;
                        }
                        catch (NoWhenBranchMatchedException v41) {
                            throw new NoWhenBranchMatchedException();
                        }
                        v42 = var15_10;
                        v40 = SpeedMine.c("z", (int)31896, (long)(1102108009104176340L ^ var1Fixall));
                    }
                    catch (NoWhenBranchMatchedException v43) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                v44 = v42 - v40;
                break block73;
            }
            v44 = var15_10;
        }
        return v44;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean D(BlockPos var1Fixall, long var2_2) {
        block19: {
            block18: {
                block20: {
                    block21: {
                        block16: {
                            block17: {
                                EnumHolder135 = var2_2 = SpeedMine.c ^ var2_2;
                                Proxy = EnumHolder135 ^ 66991221115011L;
                                var4_3 = (int)(Proxy >>> 48);
                                var5_4 = (int)(Proxy << 16 >>> 32);
                                var6_5 = (int)(Proxy << 48 >>> 48);
                                var7_6 = EnumHolder135 ^ 102212864134454L;
                                var9_7 = EnumHolder135 ^ 28295694020708L;
                                ShaderManager = ReflectionInterop.a("A", (long)5669273420038947421L, (long)var2_2);
                                Internal36 = Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(var1Fixall);
                                Intrinsics.checkNotNullExpressionValue(Internal36, (String)SpeedMine.b("p", (int)13380, (long)(6487912649603411401L ^ var2_2)));
                                var12_8 = Internal36;
                                var11_9 = ShaderManager;
                                try {
                                    cfr_temp_0 = var12_8.getBlock().getHardness() - -1.0f;
                                    ReflectionUtil156 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                    if (var11_9 != false) break block16;
                                    if (ReflectionUtil156 != false) break block17;
                                }
                                catch (NoWhenBranchMatchedException EnumHolder136) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                ReflectionUtil156 = (float)true;
                                break block16;
                            }
                            ReflectionUtil156 = (float)false;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            if (var2_2 >= 0L) {
                                                if (ReflectionUtil156 != false) break block18;
                                                cfr_tempFixall = Mc.f(var7_6).getEyePos().distanceTo(var1Fixall.toCenterPos()) - (Mc.f(var7_6).getBlockInteractionRange() + (double)0.5f);
                                                ReflectionUtil156 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                            }
                                            if (var11_9 != false) break block19;
                                        }
                                        catch (NoWhenBranchMatchedException EnumHolder137) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (ReflectionUtil156 <= 0) break block20;
                                    }
                                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    ReflectionUtil156 = (float)this.p(var9_7);
                                    RenderUtil08 = var11_9;
                                    if (var2_2 > 0L) {
                                        if (RenderUtil08 != false) break block21;
                                    }
                                    ** GOTO lbl76
                                }
                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (ReflectionUtil156 == false) break block18;
                            }
                            catch (NoWhenBranchMatchedException v10) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ReflectionUtil156 = (float)Intrinsics.areEqual(var1Fixall, SpeedMine.M);
                        }
                        catch (NoWhenBranchMatchedException v11) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        RenderUtil08 = var11_9;
lbl76:
                        // WatermarkWidget sources

                        if (RenderUtil08 != false) break block19;
                        if (ReflectionUtil156 != false) break block18;
                    }
                    catch (NoWhenBranchMatchedException v12) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                ReflectionUtil156 = (float)true;
                break block19;
            }
            ReflectionUtil156 = (float)false;
        }
        return (boolean)ReflectionUtil156;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void W(int var1Fixall, long var2_2, int var4_3) {
        block39: {
            block40: {
                block36: {
                    block42: {
                        block38: {
                            block37: {
                                block32: {
                                    block33: {
                                        block35: {
                                            block34: {
                                                block31: {
                                                    EnumHolder135 = var2_2 = SpeedMine.c ^ var2_2;
                                                    var5_4 = EnumHolder135 ^ 101778832099204L;
                                                    Proxy = EnumHolder135 ^ 136320282217910L;
                                                    var7_5 = (int)(Proxy >>> 32);
                                                    var8_6 = Proxy << 32 >>> 32;
                                                    var10_7 = EnumHolder135 ^ 54198525195369L;
                                                    var12_8 = EnumHolder135 ^ 129165415779815L;
                                                    ShaderManager = EnumHolder135 ^ 79097636392117L;
                                                    var14_9 = (int)(ShaderManager >>> 32);
                                                    var15_10 = (int)(ShaderManager << 32 >>> 32);
                                                    Internal36 = EnumHolder135 ^ 7049976709410L;
                                                    var16_11 = (int)(Internal36 >>> 56);
                                                    var17_12 = (int)(Internal36 << 8 >>> 32);
                                                    var18_13 = (int)(Internal36 << 40 >>> 40);
                                                    var19_14 = ReflectionInterop.a("A", (long)297042154892232943L, (long)var2_2);
                                                    try {
                                                        block30: {
                                                            try {
                                                                try {
                                                                    if (this.Nx(var10_7) == EnumHolder84.Alternative) break block30;
                                                                    ReflectionUtil156 = var1Fixall;
                                                                    EnumHolder136 /* !! */  = (int)SpeedMine.c("z", (int)31403, (long)(1613786967613686890L ^ var2_2));
                                                                    EnumHolder137 = var19_14;
                                                                    if (var2_2 >= 0L) {
                                                                        if (EnumHolder137 != false) break block31;
                                                                    }
                                                                    ** GOTO lbl56
                                                                }
                                                                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                if (ReflectionUtil156 >= EnumHolder136 /* !! */ ) {
                                                                }
                                                                ** GOTO lbl139
                                                            }
                                                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                        }
                                                        ReflectionUtil156 = var4_3;
                                                        EnumHolder136 /* !! */  = -1;
                                                    }
                                                    catch (NoWhenBranchMatchedException ItemUtil10) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                EnumHolder137 = var19_14;
lbl56:
                                                                // WatermarkWidget sources

                                                                if (var2_2 <= 0L) ** GOTO lbl110
                                                                if (EnumHolder137 != false) break block32;
                                                                if (ReflectionUtil156 == EnumHolder136 /* !! */ ) {
                                                                }
                                                                ** GOTO lbl99
                                                            }
                                                            catch (NoWhenBranchMatchedException v10) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            v11 = var1Fixall;
                                                            if (var2_2 <= 0L) break block33;
                                                            v12 = SpeedMine.c("z", (int)31403, (long)(1613786967613686890L ^ var2_2));
                                                            if (var19_14 != false) break block34;
                                                        }
                                                        catch (NoWhenBranchMatchedException v13) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        if (v11 >= v12) break block35;
                                                    }
                                                    catch (NoWhenBranchMatchedException v14) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    v15 = var1Fixall;
                                                    v12 = SpeedMine.c("z", (int)31896, (long)(1102099793928897122L ^ var2_2));
                                                }
                                                catch (NoWhenBranchMatchedException v16) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            v11 = v15 + v12;
                                            break block33;
                                        }
                                        v11 = var1Fixall;
                                    }
                                    try {
                                        EntityUtil17.G(v11, Mc.f(var5_4).getInventory().getSelectedSlot(), var7_5, SlotActionType.SWAP, false, (int)SpeedMine.c("z", (int)844, (long)(4667555105449164209L ^ var2_2)), var8_6, null);
                                        v17 = var19_14;
                                        if (var2_2 >= 0L) {
                                            if (v17 == false) break block36;
                                        }
                                        ** GOTO lbl138
lbl99:
                                        // WatermarkWidget sources

                                        ReflectionUtil156 = var4_3;
                                        EnumHolder136 /* !! */  = (int)SpeedMine.c("z", (int)31403, (long)(1613786967613686890L ^ var2_2));
                                    }
                                    catch (NoWhenBranchMatchedException v18) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                try {
                                    try {
                                        EnumHolder137 = var19_14;
lbl110:
                                        // WatermarkWidget sources

                                        if (EnumHolder137 != false) break block37;
                                        if (ReflectionUtil156 >= EnumHolder136 /* !! */ ) break block38;
                                    }
                                    catch (NoWhenBranchMatchedException v19) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    ReflectionUtil156 = var4_3;
                                    EnumHolder136 /* !! */  = (int)SpeedMine.c("z", (int)31896, (long)(1102099793928897122L ^ var2_2));
                                }
                                catch (NoWhenBranchMatchedException v20) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            v21 = ReflectionUtil156 + EnumHolder136 /* !! */ ;
                            break block42;
                        }
                        v21 = var4_3;
                    }
                    EntityUtil17.G(v21, Mc.f(var5_4).getInventory().getSelectedSlot(), var7_5, SlotActionType.SWAP, false, (int)SpeedMine.c("z", (int)844, (long)(4667555105449164209L ^ var2_2)), var8_6, null);
                }
                try {
                    block41: {
                        try {
                            try {
                                this.NX(var12_8);
                                if (var2_2 <= 0L) break block39;
                                v17 = var19_14;
lbl138:
                                // WatermarkWidget sources

                                if (v17 == false) break block40;
lbl139:
                                // WatermarkWidget sources

                                if (var2_2 <= 0L) break block40;
                                if (this.Nx(var10_7) != EnumHolder84.Silent) break block41;
                            }
                            catch (NoWhenBranchMatchedException v22) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ItemUtil.I.f(var1Fixall, var14_9, var15_10);
                            if (var2_2 < 0L) break block39;
                            if (var19_14 == false) break block40;
                        }
                        catch (NoWhenBranchMatchedException v23) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    ItemUtil.I.W((byte)var16_11, var1Fixall, var17_12, var18_13);
                }
                catch (NoWhenBranchMatchedException v24) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            AutoCrystal.V.An().set(false);
            SpeedMine.b.set(false);
        }
    }

    public final boolean V(long l10) {
        int n10;
        block19: {
            block23: {
                block24: {
                    block25: {
                        CallSite callSite;
                        block21: {
                            block22: {
                                block17: {
                                    block18: {
                                        block20: {
                                            long l11 = (l10 = c ^ l10) ^ 0x6CEEA1F8708AL;
                                            callSite = ReflectionInterop.a("A", (long)5670543126675256052L, (long)l10);
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            n10 = this.p(l11);
                                                            if (callSite == false) break block17;
                                                            if (n10 == 0) break block18;
                                                        }
                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        n10 = K.size();
                                                        if (callSite == false) break block19;
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    if (n10 <= 1) break block20;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                n10 = 1;
                                                break block19;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                        }
                                        n10 = 0;
                                        break block19;
                                    }
                                    n10 = ((Collection)K).isEmpty() ? 1 : 0;
                                }
                                try {
                                    if (callSite == false) break block21;
                                    if (n10 != 0) break block22;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                n10 = 1;
                                break block21;
                            }
                            n10 = 0;
                        }
                        try {
                            try {
                                if (l10 > 0L) {
                                    if (n10 == 0) break block23;
                                    float f10 = ((WorldUtil01)CollectionsKt.first(K)).p() - -1.0f;
                                    n10 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
                                }
                                if (callSite == false) break block24;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (n10 != 0) break block25;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        n10 = 1;
                        break block24;
                    }
                    n10 = 0;
                }
                try {
                    if (l10 < 0L) break block19;
                    if (n10 != 0) break block23;
                    n10 = 1;
                    break block19;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    /*
     * Could not resolve type clashes
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final List D(long a, boolean targetAfter) {
        block34: {
            block32: {
                block31: {
                    block30: {
                        block28: {
                            block29: {
                                EnumHolder135 = a = SpeedMine.c ^ a;
                                var4_3 = EnumHolder135 ^ 107313486956524L;
                                var6_4 = EnumHolder135 ^ 130543984170179L;
                                var8_5 = ReflectionInterop.a("A", (long)7082157821744307725L, (long)a);
                                try {
                                    try {
                                        Proxy /* !! */  = SpeedMine.K.isEmpty();
                                        if (var8_5 == false) break block28;
                                        if (Proxy /* !! */  == 0) break block29;
                                    }
                                    catch (NoWhenBranchMatchedException ShaderManager) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    return CollectionsKt.emptyList();
                                }
                                catch (NoWhenBranchMatchedException Internal36) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            Proxy /* !! */  = SpeedMine.K.size();
                        }
                        try {
                            ReflectionUtil156 = 1;
                            if (var8_5 == false) break block30;
                            if (Proxy /* !! */  == ReflectionUtil156) {
                            }
                            ** GOTO lbl53
                        }
                        catch (NoWhenBranchMatchedException EnumHolder136) {
                            throw new NoWhenBranchMatchedException();
                        }
                        var10_6 = (WorldUtil01)CollectionsKt.first(SpeedMine.K);
                        var11_7 = false;
                        try {
                            Proxy /* !! */  = (int)SpeedMine.m.x(var4_3, (WorldUtil01)var10_6);
                            if (a > 0L) {
                                if (Proxy /* !! */  != 0) {
                                    return CollectionsKt.listOf(var10_6.r());
                                }
                            }
                            ** GOTO lbl50
                        }
                        catch (NoWhenBranchMatchedException EnumHolder137) {
                            throw new NoWhenBranchMatchedException();
                        }
                        try {
                            try {
                                block35: {
                                    Proxy /* !! */  = (int)var8_5;
lbl50:
                                    // WatermarkWidget sources

                                    if (a >= 0L) {
                                        if (Proxy /* !! */  != 0) break block31;
                                    }
                                    break block35;
lbl53:
                                    // WatermarkWidget sources

                                    Proxy /* !! */  = SpeedMine.K.size();
                                }
                                if (var8_5 == false) break block32;
                            }
                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ReflectionUtil156 = WatermarkWidget;
                        }
                        catch (NoWhenBranchMatchedException RenderUtil08) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    if (Proxy /* !! */  == ReflectionUtil156) {
                        block33: {
                            var10_6 = SpeedMine.K;
                            var11_7 = false;
                            block20: for (T ItemUtil10 : var10_6) {
                                block21: while (true) {
                                    v10 = var13_9 = ItemUtil10;
                                    do {
                                        var14_10 = (WorldUtil01)v10;
                                        var15_11 = false;
                                        if (!Intrinsics.areEqual(var14_10.r(), SpeedMine.M)) continue block20;
                                        ItemUtil10 = var13_9;
                                        if (a <= 0L) continue block21;
                                    } while (var8_5 == false);
                                    break;
                                }
                                break block33;
                            }
                            throw new NoSuchElementException((String)SpeedMine.b("p", (int)29934, (long)(987244512722682212L ^ a)));
                        }
                        var9_12 = (WorldUtil01)ItemUtil10;
                        try {
                            Proxy /* !! */  = (int)this.x(var4_3, var9_12);
                            if (a < 0L || var8_5 == false) break block32;
                            if (Proxy /* !! */  == 0) break block31;
                        }
                        catch (NoWhenBranchMatchedException v11) {
                            throw new NoWhenBranchMatchedException();
                        }
                        var10_6 = new BlockPos[]{((WorldUtil01)CollectionsKt.first(SpeedMine.K)).r(), var9_12.r()};
                        return CollectionsKt.listOf(var10_6);
                    }
                }
                Proxy /* !! */  = (int)SpeedMine.u.C((int)SpeedMine.c("z", (int)9602, (long)(7862969718237494763L ^ a)), var6_4);
            }
            try {
                try {
                    try {
                        if (Proxy /* !! */  != 0 || SpeedMine.O == null) break block34;
                    }
                    catch (NoWhenBranchMatchedException v12) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (!targetAfter) break block34;
                }
                catch (NoWhenBranchMatchedException v13) {
                    throw new NoWhenBranchMatchedException();
                }
                v14 = SpeedMine.O;
                Intrinsics.checkNotNull(v14);
                return CollectionsKt.listOf(v14);
            }
            catch (NoWhenBranchMatchedException v15) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return CollectionsKt.emptyList();
    }

    /*
     * WARNING - void declaration
     */
    public static List e(SpeedMine y62, boolean bl2, int n10, long l10, Object object) {
        boolean bl3;
        long l11;
        block3: {
            boolean bl4;
            block2: {
                long l12;
                l11 = (l12 = c ^ l12) ^ 0x1D578635A3A9L;
                CallSite callSite = ReflectionInterop.a("A", (long)-9183509342608343864L, (long)l12);
                try {
                    void var2_3;
                    bl4 = var2_3 & 1;
                    if (callSite == false) break block2;
                    if (!bl4) break block3;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl4 = true;
            }
            bl3 = bl4;
        }
        return y62.D(l11, bl3);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean x(long var1Fixall, WorldUtil01 var3_2) {
        block14: {
            block12: {
                block13: {
                    block11: {
                        EnumHolder135 = (var1Fixall = SpeedMine.c ^ var1Fixall) ^ 135754116850196L;
                        var4_3 = (int)(EnumHolder135 >>> 48);
                        var5_4 = (int)(EnumHolder135 << 16 >>> 32);
                        var6_5 = (int)(EnumHolder135 << 48 >>> 48);
                        var7_6 = ReflectionInterop.a("A", (long)2650617036130588813L, (long)var1Fixall);
                        try {
                            try {
                                cfr_temp_0 = var3_2.g() - 1.0f;
                                Proxy = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                if (var7_6 == false) break block11;
                                if (Proxy >= 0) break block12;
                            }
                            catch (NoWhenBranchMatchedException ShaderManager) {
                                throw new NoWhenBranchMatchedException();
                            }
                            cfr_tempFixall = var3_2.g() + (var3_2.g() - var3_2.p()) * WatermarkWidget.5f - 1.0f;
                            Proxy = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                        }
                        catch (NoWhenBranchMatchedException Internal36) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    try {
                        try {
                            ReflectionUtil156 = var7_6;
                            if (var1Fixall >= 0L) {
                                if (ReflectionUtil156 == false) break block13;
                                if (Proxy < 0) break block12;
                            }
                            ** GOTO lbl48
                        }
                        catch (NoWhenBranchMatchedException EnumHolder136) {
                            throw new NoWhenBranchMatchedException();
                        }
                        Proxy = (float)Mc.i((char)var4_3, var5_4, (short)var6_5).isAir(var3_2.r());
                    }
                    catch (NoWhenBranchMatchedException EnumHolder137) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    ReflectionUtil156 = var7_6;
lbl48:
                    // WatermarkWidget sources

                    if (ReflectionUtil156 == false) break block14;
                    if (Proxy != false) break block12;
                }
                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                    throw new NoWhenBranchMatchedException();
                }
                Proxy = (float)true;
                break block14;
            }
            Proxy = (float)false;
        }
        return (boolean)Proxy;
    }

    private static final boolean d() {
        boolean bl2;
        block8: {
            block7: {
                SpeedMine y62;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x676C10C9B953L;
                    long l13 = l12 ^ 0x56BBF2EEF59DL;
                    l10 = l12 ^ 0x2DA9239E13FCL;
                    bl3 = false;
                    try {
                        try {
                            y62 = m;
                            if (bl3) break block6;
                            if (y62.N7(l13) == EnumHolder148.DAMAGE) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        y62 = m;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    bl2 = y62.x(l10);
                    if (bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean T() {
        boolean bl2;
        long l10 = c ^ 0x37BCA8FF7745L;
        long l11 = l10 ^ 0x66B4AD83B8BL;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean NU() {
        boolean bl2;
        block8: {
            block7: {
                SpeedMine y62;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x64F9C7B101L;
                    long l13 = l12 ^ 0x31B31BE0FDCFL;
                    l10 = l12 ^ 0x2F10DA455865L;
                    boolean bl3 = true;
                    try {
                        try {
                            y62 = m;
                            if (!bl3) break block6;
                            if (y62.N7(l13) == EnumHolder148.DAMAGE) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        y62 = m;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (y62.s(l10) != EnumHolder33.GRIM) break block7;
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

    private static final boolean G() {
        boolean bl2;
        block8: {
            block7: {
                SpeedMine y62;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x73C86B2D6BEBL;
                    long l13 = l12 ^ 0x421F890A2725L;
                    l10 = l12 ^ 0x5CBC48AF828FL;
                    boolean bl3 = false;
                    try {
                        try {
                            y62 = m;
                            if (bl3) break block6;
                            if (y62.N7(l13) == EnumHolder148.DAMAGE) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        y62 = m;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    if (y62.s(l10) != EnumHolder33.GRIM) break block7;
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

    private static final boolean m() {
        boolean bl2;
        long l10 = c ^ 0x608D562596CAL;
        long l11 = l10 ^ 0x515AB402DA04L;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean h() {
        boolean bl2;
        block8: {
            block7: {
                SpeedMine y62;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x7C0200F8482CL;
                    long l13 = l12 ^ 0x4DD5E2DF04E2L;
                    l10 = l12 ^ 0x2A2BF5FF3618L;
                    bl3 = false;
                    try {
                        try {
                            y62 = m;
                            if (bl3) break block6;
                            if (y62.N7(l13) == EnumHolder148.DAMAGE) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        y62 = m;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    bl2 = y62.p(l10);
                    if (bl3) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean R() {
        boolean bl2;
        block8: {
            block7: {
                SpeedMine y62;
                boolean bl3;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = c ^ 0x4FEFD113E90FL;
                    long l13 = l12 ^ 0x7E383334A5C1L;
                    l10 = l12 ^ 0x19C62414973BL;
                    bl3 = false;
                    try {
                        try {
                            y62 = m;
                            if (bl3) break block6;
                            if (y62.N7(l13) == EnumHolder148.DAMAGE) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        y62 = m;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                try {
                    bl2 = y62.p(l10);
                    if (bl3) break block8;
                    if (bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean Y() {
        boolean bl2;
        long l10 = c ^ 0x5274E06884B0L;
        long l11 = l10 ^ 0x63A3024FC87EL;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean Np() {
        boolean bl2;
        long l10 = c ^ 0x789650660A0AL;
        long l11 = l10 ^ 0x4941B24146C4L;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean W() {
        boolean bl2;
        long l10 = c ^ 0x54417759B7F6L;
        long l11 = l10 ^ 0x6596957EFB38L;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean J() {
        boolean bl2;
        long l10 = c ^ 0x3488A6063CA7L;
        long l11 = l10 ^ 0x55F44217069L;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean I() {
        boolean bl2;
        long l10 = c ^ 0x6CB021071E78L;
        long l11 = l10 ^ 0x5D67C32052B6L;
        try {
            bl2 = m.N7(l11) == EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean NC() {
        boolean bl2;
        long l10 = c ^ 0x5D0EEE890D4EL;
        long l11 = l10 ^ 0x6CD90CAE4180L;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean Nb() {
        boolean bl2;
        long l10 = c ^ 0x361271FB164AL;
        long l11 = l10 ^ 0x7C593DC5A84L;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean NP() {
        boolean bl2;
        long l10 = c ^ 0x204E18EB518L;
        long l11 = l10 ^ 0x33D303A9F9D6L;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean NV() {
        boolean bl2;
        long l10 = c ^ 0x100A70EB58EL;
        long l11 = l10 ^ 0x30D74529F940L;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean v() {
        boolean bl2;
        long l10 = c ^ 0x66040FE5C033L;
        long l11 = l10 ^ 0x57D3EDC28CFDL;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean K() {
        boolean bl2;
        long l10 = c ^ 0xCB224466D66L;
        long l11 = l10 ^ 0x3D65C66121A8L;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean i() {
        boolean bl2;
        long l10 = c ^ 0x52AE36E6D2F0L;
        long l11 = l10 ^ 0x6379D4C19E3EL;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean NH() {
        boolean bl2;
        long l10 = c ^ 0x195F7E57957AL;
        long l11 = l10 ^ 0x28889C70D9B4L;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean N_() {
        boolean bl2;
        long l10 = c ^ 0x1550966A1869L;
        long l11 = l10 ^ 0x2487744D54A7L;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean b() {
        boolean bl2;
        long l10 = c ^ 0x5F77BC1A80D7L;
        long l11 = l10 ^ 0x6EA05E3DCC19L;
        try {
            bl2 = m.N7(l11) != EnumHolder148.DAMAGE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return bl2;
    }

    private static final boolean S(WorldUtil01 ef2) {
        long l10 = c ^ 0x28F9E425CD35L;
        long l11 = l10 ^ 0x46D8BA160365L;
        return WorldUtil01.Q(ef2, false, l11, 1, null);
    }

    private static final boolean g(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final void P() {
        long l10 = c ^ 0x8928992C41L;
        long l11 = l10 ^ 0x66E0B770E418L;
        Iterable iterable = K;
        boolean bl2 = false;
        boolean bl3 = false;
        for (Object t10 : iterable) {
            WorldUtil01 ef2 = (WorldUtil01)t10;
            boolean bl4 = false;
            try {
                ef2.U(EnumHolder126.SWITCH, l11);
                if (!bl3 && !bl3) continue;
                break;
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public static final int E(SpeedMine $this, long a10, BlockPos pos) {
        long l10 = (a10 = c ^ a10) ^ 0x77184185FF4DL;
        return $this.w(pos, l10);
    }

    public static final EnumHolder133 S(SpeedMine $this, long a10) {
        long l10 = (a10 = c ^ a10) ^ 0x2CB4FF5F0047L;
        return $this.e(l10);
    }

    public static final void Z(long a10, SpeedMine $this, int slot, int from) {
        long l10 = (a10 = c ^ a10) ^ 0x34C12F9717B6L;
        $this.W(slot, l10, from);
    }

    public static final EnumHolder132 L(long a10, SpeedMine $this) {
        long l10 = (a10 = c ^ a10) ^ 0x1D6C498FD700L;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 32);
        int n12 = (int)(l10 << 48 >>> 48);
        return $this.M((char)n10, n11, n12);
    }

    public static final EnumHolder116 s(SpeedMine $this, int a10, short a11, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x5C247D9412A0L;
        return $this.y(l11);
    }

    public static final boolean f(SpeedMine $this, long a10) {
        long l10 = (a10 = c ^ a10) ^ 0x533CBFFAD72EL;
        return $this.c(l10);
    }

    public static final BlockPos Q() {
        return M;
    }

    public static final boolean K(SpeedMine $this, BlockPos pos, long a10) {
        long l10 = (a10 = c ^ a10) ^ 0x58B218C926D2L;
        return $this.D(pos, l10);
    }

    public static final EnumHolder67 A(long a10, SpeedMine $this) {
        long l10 = (a10 = c ^ a10) ^ 0x21E887767F35L;
        return $this.L(l10);
    }

    public static final float c(SpeedMine $this, long a10, BlockState state, BlockPos position, int slot, boolean ground) {
        long l10 = (a10 = c ^ a10) ^ 0x76E22A6F63BAL;
        return $this.F(state, position, slot, l10, ground);
    }

    public static final ConcurrentHashMap Nu() {
        return q;
    }

    public static final boolean r(char a10, int a11, SpeedMine $this, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x3354FCBC1FE4L;
        return $this.U(l11);
    }

    public static final boolean q(long a10, SpeedMine $this, byte a11) {
        long l10 = (a10 << 8 | (long)a11 << 56 >>> 56) ^ c;
        long l11 = l10 ^ 0x6BF788BF90A1L;
        return $this.x(l11);
    }

    public static final boolean B(long a10, SpeedMine $this, BlockPos bp2) {
        long l10 = (a10 = c ^ a10) ^ 0x22519A3ED254L;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        return $this.r(n10, (short)n11, bp2, (char)n12);
    }

    public static final boolean N(SpeedMine $this, long a10, int a11) {
        long l10 = (a10 << 32 | (long)a11 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x6638CC6D0A9AL;
        return $this.r(l11);
    }

    public static final ReflectionUtil84 Nw() {
        return u;
    }

    public static final void g(BlockPos blockPos) {
        O = blockPos;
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
                                SpeedMine.c = KeyCombiner.a(-8927778159812716360L, 6873406410322365697L, MethodHandles.lookup().lookupClass()).a(194580372023295L);
                                EnumHolder135 = var31 = SpeedMine.c ^ 25662834572592L;
                                var33Fixall = EnumHolder135 ^ 127290809412473L;
                                var35_2 = EnumHolder135 ^ 50930161043257L;
                                var37_3 = EnumHolder135 ^ 9062439541519L;
                                var39_4 = EnumHolder135 ^ 121011035087083L;
                                var41_5 = EnumHolder135 ^ 53714746764920L;
                                var43_6 = EnumHolder135 ^ 63827417406716L;
                                Proxy = EnumHolder135 ^ 87511801428367L;
                                var45_7 = (int)(Proxy >>> 32);
                                var46_8 = (int)(Proxy << 32 >>> 48);
                                var47_9 = (int)(Proxy << 48 >>> 48);
                                var48_10 = EnumHolder135 ^ 14377870398556L;
                                SpeedMine.w = new HashMap<K, V>(13);
                                ReflectionInterop.a("A", null, (long)4443010663244945711L, (long)var31);
                                var22_11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                ShaderManager = SecretKeyFactory.getInstance("DES");
                                Internal36 = new byte[8];
                                ReflectionUtil156 = Internal36;
                                Internal36[0] = (byte)(var31 >>> 56);
                                for (var23_12 = 1; var23_12 < 8; ++var23_12) {
                                    ReflectionUtil156 = ReflectionUtil156;
                                    ReflectionUtil156[var23_12] = (byte)(var31 << var23_12 * 8 >>> 56);
                                }
                                var22_11.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                                var29_13 = new String[91];
                                var27_14 = 0;
                                var26_15 = "\u00b4\u00d9\u00cd\"C2+\u00c4T\u00a2\u00fdt/\u00e5\\b\n\u00ca\u0080+&\u00d1\u00a7Q\u00d9\u00aa@g\u00a7,\u00f4z\u00b9>\u009f5./\u00b3\u00db\u00b8\u00c99\"\u009c\u0000-,}\u008aUT\u00e2YWB8\u0084\u0006\u0011\u0018\u0098*\u00fb\u00b9BMu\u0082\u00b8\u00a6@\u001d\u00da\u009dbRH(\u0081/\u00a3\u0080@a \f\u00c6k\u00d5\u00f47\u00a1m\u007f't+\u00deaW\u00a9\u0018eF\u00bf\u009b3w\u00875\u00b7\u008c \u00dd$\u00ad\u00d1R\u0094&\u00abS\u0092*\u00f0\u00cb>\u00f8k\u0002)\u00d7\u009c\u001ef\u00fd\u00d4\u00a6J\u00f2\u0083U\u00ce\u0096\u00d4\u0018Y^\u00d1\" \u000b\u0096\u00bb\u0019'\u00e0\u0017)\u00b7AM\u000b\u00d4\u001f\u0084=\u0019uG \u00b2\u00a0,L\u0096\u00f2\u00aaV\u00d0\u0002\u00d7n\u00a6c\u00ef\u0098\u0088g\u00f4\u0088w\u00bc\u00817\u00c0Z8\u00d8Vd\u009b`\u0018\u00ace\\qVD\u00bd\u00ab\u00dc\u000e\u000b\u00bd\u00c2\u00f2\u00ebn\u0081\u00b1\u00ed\u0084\u0013\u0001X\u00fb \u00f2N~\u008b\u00eb\u00b2\u00f5\t\u00cd\u001b7W\u0010k\u0017\u00ba2\u0099\u00d64dnu\u0006\u00a5\u00af\u009b\u008b\u00df\u00b2\u00d7\u00078\u00fcN\u00cf\u00a0\u00d2}\u00a8\u00f3\u00ec1\u00d9\u00af\u008f\u00a4\u00dc\"\"\u009c\u0089\u00c4\u00fbQ\"wU\u000f_a\u009a\u00eca(\u00cf:\u00ecz\u00b0\u00ff\u00e7cT\t*\u0015\u001b\u00ccR\u0001\u00f5\u0011\u0002\u001e\u00d9\u0089'\u0001(r\u0018\u00e3S\u0001\u0096/\u00a0\u00be\u0017 \u00eb)\u001a8,i\u0085\u00d6\u00c8-7L\u00a4aQ\u008b^\u001c~\u0004\u00b2&9#\u001e\u00e0\u00b4\u00ca\u00fb8\bp\u00db\u00f8\u00a2N\u0096+\u000f\u0087\u00cc\u00aeS\u0093\u0090F\u00a9\u001b\u009f\u00d8`9O\u00d90=\u0092!\u0082\u00b1Z\u00bf\u00f1d@O\u0093\u008f\u00dd\u0088\t\u008b?&\u00d6Ee=j\u00c7\u00abF\"d\tB\u0018\u00caD\u00d4\u000b{?\u00c5\u00b2N`\u00ccc\u00b3B\u00c7\u00844\u00f4\u00aar\u0081\u00e8\u00f6\u00108\u00b14Y\u00b1__\f\u00e4\u008fjG\u00d8\u00cc\u00dd$\u0004\u00e1\u00e9@uf\u00d1\u00d9\"\u00df\u00e6W!\u00e3U\u0006\u00aaY\u00cd'I\u00b4\u0013\u0092\u009e\u008eo\u00fa\u00e5\u008f\u00f7\u00a5\u00cc\u0017Vy\u00c6\u00dbb:\u00d2\u0010`n#65\u0091C\u00da\u000f\u000b\u00e4\r\u000b\u00a9\u0019\u00ed\u0010\u00f4\u0080P<\u0091\u00d1\u00c1\u00ff\u00b7hx\u0093\u00f9l\u0087\u00cb\u0010\u00ab++\u0003\u00d7[\u0007\u008a\"\u00f9Xgpd\\iX\u0000\u00cd\u00be\u001a\u00f4\u00f0\u00f5\u00d0l\u00c0V\u00be\u00aa\u0015]P:\u00adfI:[\u00ba\u00fc\u001b\u00e4\u0016\u00de\u0087\u00c7\u00fbh\u00b8B\u009b\u008a[\u0002{\u00f9\u001a\u0015\u00a6u\u00e24.\u00e5\b\u00c3\u00cb\u00db\u001b4\u00be\u00038\u00ee\u00e6\u00b0\u008d-\u009d\u0097k\u0004\u008a\u0080p\u00d4c\u00d1A;\u00f9S<x\u00da\u0010N(P\u00d2\u00ee\u008f\u00b9L(\u00fc\u00c3\u00cd\u0086\u00c5k\u0018Q\u00d02\u009d\u00c7\u008a\u00d4\u00cdK1\u0099 \u0011\u009b\u001dUv\u00159B\u00a0 \u00e2[\u0004H\u00d9\u0015Dm\u00d1[\u009e\u0010\u00b0E\u00a7\u0084l\u0018\u0012\u00cd\u0007\u00ceG\u00b5:\"\u008a\u00a3\u00182\f&\u00ed\u00f4\u00ae\u00d1\u0080\u00a3\u008a\u00d8\u00bf\u0097XT\u00c7|\u00e1\u00c2+T\"\u008cv \u0082o\u00a3e}\u00c7\u0097\u00ef\u000b%0\u00cb\u0092\u001e\u00e2\u00a8[!pZ\u00fa\"a \u00b6K\u00a9w%\u00c5'\u00d6 \u00d2\u00b5{*\u00ec_\u00d0\u00d2\u0013n\u00ef\u00e2\u008cM\u001d\u00f7\u007f :-K\u00826#\u00d3W\u00d3\u0085\u0091\u007f\u009ff\u0010\u00a35\u00d8\u00f8\u008b\u0084\u00e2\u00b7\u00d1Ks\u00eeC\u00c7z\u00dd \u00e7\u0013S{%&\u001e{\u009a\u001fv\u00f7\u0090h\u0001\u00eb\u0000%%;\u00182D\u00c5$\u00d0\u00aa$\u00dd\u008d\u00c9\u001f h\u00b1\u001a\u00c9\u00b8\u00f1\u0018\u00de\u00df\u00a2Y\u00b6\u0083\u00ca\u0001\u00dbn\u0016\u008b\u0015\u00a37\u00e3\u00cf\u000bq\u0091dc\u00ed\u00b48\u0010H3|@S\u0005\u00c7'`\u00ccH\u009d\u008cQ\u00f6\u0094\u0098\u0081w=WatermarkWidget\u00ad\u00d5\u00cc\u00b0\u009b\u00bb\u001b\u00c8\u009e\u00a6'\u00be\u00e2\u00d7h\u00c0\u0016\u00ab\u00f8P\u00d6\u00f1{\u00e5*\f\u00b1\u009e.\u00dd\n\u0012\u000b\u00e8\u00f3\u00a2\u008e\u00804\u00b9f\u0019LSN\u0014\u001b&\u00b0R\u00a0.WatermarkWidget\u000b\u0090\u000e4K\AntiResourcePack\u00bd\u0098\u0094\u008b0\u00e5f\b\u00d9\u00eaa* w\u0007\u00e7\u00e7\u00ae\u00f7l\u000b\u00a9\u00b6\u0003\u00eab(l\u008a\u00e3+\u00d4\u00edH7~zi\u00fa\u00c8\u00ab\u00be\u0099wG\u00ea\u00a1\u00e8\u00a5\u0088\u00e5S\u0002\u00e03}\u00df\u00e6~\u00ec\b$m\u00d8\u007f\u0019/m>\u00cd\u00d4y\u00f8\u001dAG\u00e1\u0085\u009f\u00f9vLr\u00fd)\u00ee\u00ba9\u0010$\u00dfi\u00ce\u00d4\u00ba\u00e1\u00de\u0001K\u008e\u00a1\u0082\u0083j\u0012\u0018>\u0002J\u0017-\u008e\u0015#P|j\u007f\u0019^/\u00c28\u00cfuW\u009b\u00c3A\u00a3\u0010\u0010WLY\u009f\u001b\u008d\u0003Q\u00cd\u0091(\u00d4\u0085\u0089\u0007(qY}\u0080\u00f4\u0004\u00cb!\u00b4\u00b0\u00e2z\u008a\u00ec\u0095\u0014Q\u00b4<\u00b2\u00eft\u00d5I\u0082\u008eN\u0092t-\u0094\u0087SH\u00e4\u0082\u0015\u00b2\u00a2\u00e0 \u00d4\u0098y\u00cd\u009fBK\u00e7B\u0091F\u00c7\u008c\u009d.\u00cdO\u0016\u00f6\u008c\u0085V\u00fd^\n\u0005X\u008c&\AutoArmor\u00f7(\u00f9\u00fa)\u001b\u00fd\u00d1\u00bc)\u00c3\u00f9e4jY\u000e\u00eeF\u00d3X\u00ach>\u00d2nN\u00bc\u0018\u00ba\u00ff\u000f\u00b2\u00f3B\u00e6\u00d8\u00b6\u0017\u00ab\u00b5\u00e1 \u00d6\u00b7\n\u00f7\u0012\u0003v!\u0013\u00ad\r%H\u00ee\u00c8\u00caH\u009fcg\u00a7S$\u00ac\u00ea\u0094\u001fX\u00b6\u00f0\u00a6R(\u00d1D\u0099\u00c0\u0015\u00fd\u00b7\u001d5g\u0093\u008d\u008a\u00dbo\u008e\u00c0>\u0085/\u009cY\u00804\u00b3N\u0097\u00cb\u00afs\r\u0003\u00ab\u001a\u0005\u00e4O\u00fa\u008f\u00cc\u0010\u00f6>\u0080\u00a0\u00c5\u001c\u00a3\u00cfvs\u00b1\u00dd\u00e5\u00c6\u00e6\u0092\u0098]rS\r\u00d5\"\u0015l8q\u0004,\u0004\u00b9&*\u00e0\u00d6R\u00a5\u00edxB{\r\u00aej\u008c\u00d68F\u0096\u00d4'\u001e\u001c\\\u0092}\u008dM\u0098E~}\u008d\u00d7XY\u008b\u00d2\u0003\u00f2\u0093\u00f9\u00f7\n\u00c8\u00a7\u00a8\u00e4p\u001dn\u00f0X\u001e <\u0010\u009e\u00ce\u00e8\u00d5I0\\\u0018\u00c2c\u008e\u00df\\\u00ed\u0090\u00c4\u0007\u0086'\u00d6\u00ae\u0095\u001a%\u00db44*\u00cd\u00c00x\u008b\u00a4\u0094\u000f\u0014\u00067\u0098\u00c3\u0096\u00ce\u00da\u00ba(Nw8\u009cY\u0091?\u00bf\u00deI\u00d1$\u0093\u00c5\u0010\u00d6\u008b\u0001Iu\u0093\u0013,\u00ca\u00f1}\u00ab\u0085z\u0006s\u00b4\u00aam\u00b2^\u0010\u0001\u00d4[\u0088\u00c8\u0093-3\u009aR\u00a4\u000f\u009b\u00c7\u00b7t8\u00d6\u00f7F\u0097\u001b\u00cf\u00fdM6p\u00d8\u00d4E\u001bv\u00cd\u00a4\u009e\u00d6\u001fZ\u0019U\u00ec\u00e1l\u009d\u0092\u00cbt\u00af\u00abJ\u0091\u00f6Z\u00fau\u00c1\u00f5\u0092\u00c2Iq\u00ac\u00de}+\u00c3\u009c\u0013\u001c\u00a4\u000e\u0084\u007f\u0018\u008clMla\u00f6\u00ca\u00f1^_k\f\u00f7\u00e25M\u0011\u007fx\u00e1T\u00db\u0010\u001e\u0018\u00cezv}\f\u00c2\u00bd\u00b0\r\"\u0006\u0084`h\u00f7\u00b1H\u00f9\u00c9\u009a\u009eN\u0087X\u0010\u00ecs\u008c\u00e6\u00ddOH\u00e7\u00e5\u0012\u00f1p\u00e2\u00d5\bP\u0010\u0010\u009f\u00b0\u00c8\f\u00bf\u0007\u00af\u00c2\u00cbL+\u00a6\u0093\u0082\u00d4 \u00ffi\u009c4\u00bbP7V\u0016\u00d3\u0096\u001b$\u00d0\u00ab\u00cc\u00e2BQ\u00c1\u00b2\u00f8\u00e8\u00ee\u0087\u0018\u00acV\u00d6\u0083\u0015\u0085(+\u0016\u008b\u00c9\u00bc6$.eE\u00b2pY\u00a9`\f\u00c1\u009b\f\u00e7Rw\u009d\u0013eV)\u00ef\u00c0\u008b\u00b1\u0096\u00f8\u00a1\u0085\u0097\u00e1~\u0015\u0010P\u00de\u00dc\u00b3\u0002!\u00f0\u008f\u00f3\u00b8:K\u00e6V\u0013\u0006:\u0088\u001a\u00fbY\u001bk\u00cb\u001e\u0087!UW\u00bd\u0001-\u00d2\u00cd\u0016\u0094\u00b88\u00a6D\u0086\u0087\u00d2y\u00ea\u00c9\u0081\\\u00af\u00f9>Q{R\u00cd\u00f2.\u00f8\u00ff\u00b1\u00f7\u00b3\u0016WZ^\u001d<&\u00ae\u00a3\u009c\u00da+9b>\u00dd\u0014\u008c% >\u00f3\u00d667o\u00favU\u0003\u0098\u00ac^k\u00a5~\u00b8\u0011U\b\u00df\u001d\u00f6\u00fb\u00d9\u0095\u00ac7\u00ff\u00dd2T\u0010O\u00c2@\u00dd\u00a5E\u00dcP8\u00b3c\u0090\u009b\u00ca\u0090\u000b \u007f\u00075\u001c[\u00ad\b\u00e9\u008c.\u00a4\u00bfv\u0014)\u001b\u0096e\rmb\u0099\u0011+\u00f8#O\u0006\u00bb\u00b5$X \u00ea\u0095\t\u00c6l\u00df\u00f3\u00baV\u00d9\u0012Mz2\u009c\u000b\u00c5A\u00d7\u00dd3!\u0095_\u00c2\u00e4zO\u00cd7\u00fa\t\u0010t}6_\u0087\u0097Gt\u00d7\u008a\nJ\u00ea\u00eb\u008bT0\u00e2Q\u00f0\u00ed\u00cc\u00e2R\u00f5\u0012\u00a6\u00a1WF\u00a3\u0095\u00a9\u00e8Z_y\u0017\u007f\u0001\u00f3 \u0019\u0007\u00e2\u009a\u00ed\u00ee\u00cenZ\u0088\u00da1\u00ea\u00e1\u00c2\u008a\u007fQ_\u008d^\u00b3[ \u0085x5\u00e1\u00f9\u009b\u0013/\u008c\u00a32F\u00d4\u0081F\u008a\u001f\u0006\u00d7\u0085\u0011\u009d\u00ed?n\u00f2\u009f}\u0080\u00e1V\u00108R\u0094o\u0014{\u00a1\u00d6\u0081bVqi\u00d4F\u00ea\u00a1\u00ef\u0004\u0094\u00c2/\u00d4\u00ee*\u00d6\u00cb\u0001\u00a9\r\u00f8\u00d1\u00fbS\u00f1'^\u007f\u0091\u0091\u0005#.i\u00a6!:7\u00e3\u00fe!\u000b|\u0095\u0001ip0\u000eoiY\r$\b\u0089\u00c4\u00ae\u00bf(Y\u00c0\u00a1\u0000O\u00fc\u00e9\u00aa\u00b1\u00cd[\u0080\u00f3\u0005\u00ef\u00ec\u00b74\u0090\b\u00b3\u00ba\u00c0I\u00df\u0000(6\u0004\u00f2=?\u0006\u00ab\u00f1)\u0010\r;\u00d6\u00dc/\u00dc\r\u00ca:\u00e49\u00aa']\u00e2\u00ae\u0018\u009b\u00c24h\u0002TRw\u0098\u00b8\u00b0\u00ed4\u00ac\u00b4\u00c8 \u008d\u00a7\u001by\b\u00dc,\u0010\u00f2\u00d5\u0091\u00e1\u00c4V\u00f3T\u0007E\u00e6\\\u00c0{\u00f4\u00da \u00c5\u00bf\u00dc\u00c4l\u00d5fr\u00f5\u00a4Zq\u0014\u00ce$)\u00f1D\u0081\u00bc\u00ad\t\u00d2c\u00d8j\u00faC\u0083(\u00b9\u00f2\u0018M\u00027\u0000\u00bcCJ#\u0000_\u0017.\u00a6\u00d3r\u0004\u00b7\u008e\u00ee$F\u000bN\u0098(\u00db\u00ae\u00f4\u008e*\u00eb\u00c3\u0097\u00f4&M\u00ee;\u00c5;\u00b2O\u0084\u009cI\u009a\u001d*\u008b\u00ae\u00d9\b\u00ccp\u00ef5\u00a5.G++\u008f\u00f01D\u0010\u00a4\u0094\u0002\u00bb\u0016\u00dc\u001e\u00aa\u00a7\u00be\u0099\u00e2\u00ac\u00e3\u00a0\u00bd0\n\u0010\u00eaq\n/$I\u00f9\u008d\u0094\u0002\u00b0\u00e8\u00bd\u00ca?\u0084\u00b3\u00b1\u00a5\u00e7\t\u0095<C`He\u00d3o\u00ad\u00b4\u00a6\u00fau\u00f5\u00a3\u00beI\u000b\u0014\nC\u009f\u00de\u00a1\u0092\u0010\u00cd\u00b8\u00e1hH\u00d9\r\u0016\u00d2\u00cf\u00f0\u00e1\n\u0001+\u00a8\u0010\u00aap(#\u00b1\u00d3\u00c987\u00aa\u001c\u00bb\u00f3\u00b0*\u00aa\u0010\u00d8\u00b8\u00ef\u00d3\u00b8J\u00e1V\u00b0OZ\u0087m\u00dd\u0001, \u00f1\u00bdM.\u00da\u00b0\u00ed\u00eb.:8\u0088\u00abu\u00eb\u00a7\u009d\u00c4\u0013\u00b98\u000b\u00c3\u00d4f\u0085\r'@x\u0090\u00d3 \u00ad\u00fdH\u00fc\u00d6u\rY\u00ed\u001c<P\u008f\u00df\u00fcK\u00b0>\u00d9\u00e8\u0087\u00c7\u00f5\u00e8(\u0095^\u000fC\u00b1\u00af\u0011 :\u0081'\b\u0093\u00882q8\u0007\u00c7o\f^\u00b8\u00c5\u00cf\u0002\u00e3\u0014V;Fh\u00e4@\u00d3\u0019\u00bf\u00e0XV\u0010\u0095w\u0085\u008f\u00c2s\u0095\u0089\u000f\u00bc\u00a5\u0002\u008c\u008e\u00c3\u008b0*\u009e\u00a3eD\u00b3\u00a6\u00ac\u00bdv\r\u0086\u00bc\"\b\u00dbZcyN\u0017;\u00cf\u00ca.\u0091\b\u009cZ\u001e\u000b[\u00b0\u00fb\u0082\u00de\u00ff\u00ed\u00dc\u001f\u001a\u000f\u00f06\u0011\u00e1\u00cd\u009d \u00c2\u00fc@6\u00be\u0001\u0095\u0090j\u00ac\u00d9\u0089S\u000f\"\u00de\u001a/wXB\u00f3A\u0011\u00e6\u00ac\u00ae\u0016T\u00e70 8\u00a2;\u00fd\u009b\u00d7\u00bfH[\u009bY\u00ea\u00ba\u00f96\r\u00fd+>]\u00156\u00ff\u00c3vdd\u0003\u00edaG\u00d9\u0091gP\u001a{Yb\u001d\fB\u00f3\u0013[%\u00c4\u00f3K\u00c0\u0015\u00eb4\u00bf\u0019j\u00f3(Sz\u0007(\fG\u00e3\u0015l\u0094@f_s\u00cd\u00b2v\u00fb\u00bb\u00e6~\u0013zT\u001e\u00bc\u008a\u00fd\u00ccn\u001d\u00efkRWP\u00e3\u0095\u00f9\u00cbX\u001aG\u00e0\u00e3\u0003\u0092t\u0013\u00e7f\u00a5\u00b3\u000e\u001c>\u0016i*\u00d6XX1k\u00a6\u007f\u0090\u00b4\u00b6/,\u00b0)\u00e3\"FC\u00d7\u00f0\u0093K\u00a00\u00e3\u00ec\u000b;\u00c2p$AW\u00ec\u00a0\u0085\u008cD\u0011\u0081\u00cf&D\u00a9/-\u0086\u00a3\u00b9\u0003\u009b\u00ea7B\u00e9\r\u00db\u0014\u00b3\u00bf\u0018\u00f2A\u00f4\u0006\u00faR\t+'\u0018p\u001a\u008a\u00db\u00f9J\u00d9,\t\u00dbw\u00bbU\u0011\f\u00eb\u00bc\u00a4\u0092]\u00ce\u00bd\u0084\u0084 V\u0088\u00fa/\u0011u\u00c2S~\u00eeh\u0012|V\u00ed\u00bc\u0015\u0000\u0019kI\u00ed\u0007\u00b2\u0007f0\u00fa\u00131r\u00f7 W\u00ee\u008e\u00d94\u0081=\u00f6\u00fa@\u00e8l\u00e5\u00de\u00f9^\u00ef\u00e0\t\u00c1\u00c2\u00e5\u00c8\u008e\u00ec\u00b5\u00ee\u00db\u00feV\u00ee\u0094 \u00e8W!\u0081*\u0018\u00a3\u00e3\u00b3F\u00e3\u0013\u007f\u00ce\u00fa\u00f6YP\u00e3\u00f5\u00a2\u0016\u0097\u0017KR\u00fb\u0014\u00c1a.I N\b$5'\u00c9\u00b6\u00c3dZ\u00c1 \u00b4\u00ed\u0098\u00e3eX\u00ea\u0002q\u00e7\u00ac\u00a9\u00c6\u00aes\u00dd\u008a\u00ec\u00f51\u0018'\u00ee\u00d4{Q\u00e8t'\u00ddL\n\u001e\u00c2\f\u00fe\u00eb\u0083\u00e0eI\u00eb\u0090>C \u0012\u0003z\u00c2\u00fb\u00a5(,bm\u00f6\u0097\u00e0\u00f4\u00c3%\u0087,\u0085\u009c%\u00d5\u0017\u0010\u000e\u00e5[7#)(o\u0018\u0019 \u00ce\u00f1[\u00dc\u00aa\u00e7kD?\u00cf\t\u00ec\b\u00be\u00fb\u0083\u00f6\u00dc3\u00f0%R\u0018\u00d0y\u00d8\u001bQ\nV\u00a5\u00f6CFo\u00d8q\u00145\u00a6558\u00e2\u009d\u00ba\u0092 y\u009a\u0087F[\u0013\u00fa\u00cf\u00e8\u00e3-%J)\t}\u00del\u00dc\u00e0\u00b2,?\u00f8\u00ffexe\u0012\u00c6j\b\u0018\u0084\u009b\u00c6S\u00048\u001e0\u001a\u0084\u00fb\b\u00168_\u00ed|\u00f3J\u0085\u00e8\u00b0c\u00848\u00f4A\u0005(P\f=J-C\u007f\u00c4_\u00df\u0083lC5\u00da^\u00ea']\u00a6v\u0091\u001dg\u00c4>\u00fc\u00bd\u001f\u00c0U\u00ca\u00b0\u00e5*\u00fb7\u00a5\u0010!FK\u00e83\u00b2\u00f5{\u000e\u0099b\u00d42\u0010Y\u00d5j\u00c5\u00e4\u00aeSG\u00b3W\u00c1\u00c6 \u0001\u00dc\u00d2\u0010t\u009d\u000e\u008e\u00e5\u00e7*GJ\u0003\b\u00ed,\b\u00ee\u00e6 \u0001\u0017\u001c\u00ee?\u00fe\u00d8y\u009d\u001d\u00aa\u0007W\u00b1\u00f8\u0091\u00b9*\u00bbq\u00e4\u00d1\u00bf\u00a8\u00c5\u0086&i_R\u0003\u00af";
                                var28_16 = "\u00b4\u00d9\u00cd\"C2+\u00c4T\u00a2\u00fdt/\u00e5\\b\n\u00ca\u0080+&\u00d1\u00a7Q\u00d9\u00aa@g\u00a7,\u00f4z\u00b9>\u009f5./\u00b3\u00db\u00b8\u00c99\"\u009c\u0000-,}\u008aUT\u00e2YWB8\u0084\u0006\u0011\u0018\u0098*\u00fb\u00b9BMu\u0082\u00b8\u00a6@\u001d\u00da\u009dbRH(\u0081/\u00a3\u0080@a \f\u00c6k\u00d5\u00f47\u00a1m\u007f't+\u00deaW\u00a9\u0018eF\u00bf\u009b3w\u00875\u00b7\u008c \u00dd$\u00ad\u00d1R\u0094&\u00abS\u0092*\u00f0\u00cb>\u00f8k\u0002)\u00d7\u009c\u001ef\u00fd\u00d4\u00a6J\u00f2\u0083U\u00ce\u0096\u00d4\u0018Y^\u00d1\" \u000b\u0096\u00bb\u0019'\u00e0\u0017)\u00b7AM\u000b\u00d4\u001f\u0084=\u0019uG \u00b2\u00a0,L\u0096\u00f2\u00aaV\u00d0\u0002\u00d7n\u00a6c\u00ef\u0098\u0088g\u00f4\u0088w\u00bc\u00817\u00c0Z8\u00d8Vd\u009b`\u0018\u00ace\\qVD\u00bd\u00ab\u00dc\u000e\u000b\u00bd\u00c2\u00f2\u00ebn\u0081\u00b1\u00ed\u0084\u0013\u0001X\u00fb \u00f2N~\u008b\u00eb\u00b2\u00f5\t\u00cd\u001b7W\u0010k\u0017\u00ba2\u0099\u00d64dnu\u0006\u00a5\u00af\u009b\u008b\u00df\u00b2\u00d7\u00078\u00fcN\u00cf\u00a0\u00d2}\u00a8\u00f3\u00ec1\u00d9\u00af\u008f\u00a4\u00dc\"\"\u009c\u0089\u00c4\u00fbQ\"wU\u000f_a\u009a\u00eca(\u00cf:\u00ecz\u00b0\u00ff\u00e7cT\t*\u0015\u001b\u00ccR\u0001\u00f5\u0011\u0002\u001e\u00d9\u0089'\u0001(r\u0018\u00e3S\u0001\u0096/\u00a0\u00be\u0017 \u00eb)\u001a8,i\u0085\u00d6\u00c8-7L\u00a4aQ\u008b^\u001c~\u0004\u00b2&9#\u001e\u00e0\u00b4\u00ca\u00fb8\bp\u00db\u00f8\u00a2N\u0096+\u000f\u0087\u00cc\u00aeS\u0093\u0090F\u00a9\u001b\u009f\u00d8`9O\u00d90=\u0092!\u0082\u00b1Z\u00bf\u00f1d@O\u0093\u008f\u00dd\u0088\t\u008b?&\u00d6Ee=j\u00c7\u00abF\"d\tB\u0018\u00caD\u00d4\u000b{?\u00c5\u00b2N`\u00ccc\u00b3B\u00c7\u00844\u00f4\u00aar\u0081\u00e8\u00f6\u00108\u00b14Y\u00b1__\f\u00e4\u008fjG\u00d8\u00cc\u00dd$\u0004\u00e1\u00e9@uf\u00d1\u00d9\"\u00df\u00e6W!\u00e3U\u0006\u00aaY\u00cd'I\u00b4\u0013\u0092\u009e\u008eo\u00fa\u00e5\u008f\u00f7\u00a5\u00cc\u0017Vy\u00c6\u00dbb:\u00d2\u0010`n#65\u0091C\u00da\u000f\u000b\u00e4\r\u000b\u00a9\u0019\u00ed\u0010\u00f4\u0080P<\u0091\u00d1\u00c1\u00ff\u00b7hx\u0093\u00f9l\u0087\u00cb\u0010\u00ab++\u0003\u00d7[\u0007\u008a\"\u00f9Xgpd\\iX\u0000\u00cd\u00be\u001a\u00f4\u00f0\u00f5\u00d0l\u00c0V\u00be\u00aa\u0015]P:\u00adfI:[\u00ba\u00fc\u001b\u00e4\u0016\u00de\u0087\u00c7\u00fbh\u00b8B\u009b\u008a[\u0002{\u00f9\u001a\u0015\u00a6u\u00e24.\u00e5\b\u00c3\u00cb\u00db\u001b4\u00be\u00038\u00ee\u00e6\u00b0\u008d-\u009d\u0097k\u0004\u008a\u0080p\u00d4c\u00d1A;\u00f9S<x\u00da\u0010N(P\u00d2\u00ee\u008f\u00b9L(\u00fc\u00c3\u00cd\u0086\u00c5k\u0018Q\u00d02\u009d\u00c7\u008a\u00d4\u00cdK1\u0099 \u0011\u009b\u001dUv\u00159B\u00a0 \u00e2[\u0004H\u00d9\u0015Dm\u00d1[\u009e\u0010\u00b0E\u00a7\u0084l\u0018\u0012\u00cd\u0007\u00ceG\u00b5:\"\u008a\u00a3\u00182\f&\u00ed\u00f4\u00ae\u00d1\u0080\u00a3\u008a\u00d8\u00bf\u0097XT\u00c7|\u00e1\u00c2+T\"\u008cv \u0082o\u00a3e}\u00c7\u0097\u00ef\u000b%0\u00cb\u0092\u001e\u00e2\u00a8[!pZ\u00fa\"a \u00b6K\u00a9w%\u00c5'\u00d6 \u00d2\u00b5{*\u00ec_\u00d0\u00d2\u0013n\u00ef\u00e2\u008cM\u001d\u00f7\u007f :-K\u00826#\u00d3W\u00d3\u0085\u0091\u007f\u009ff\u0010\u00a35\u00d8\u00f8\u008b\u0084\u00e2\u00b7\u00d1Ks\u00eeC\u00c7z\u00dd \u00e7\u0013S{%&\u001e{\u009a\u001fv\u00f7\u0090h\u0001\u00eb\u0000%%;\u00182D\u00c5$\u00d0\u00aa$\u00dd\u008d\u00c9\u001f h\u00b1\u001a\u00c9\u00b8\u00f1\u0018\u00de\u00df\u00a2Y\u00b6\u0083\u00ca\u0001\u00dbn\u0016\u008b\u0015\u00a37\u00e3\u00cf\u000bq\u0091dc\u00ed\u00b48\u0010H3|@S\u0005\u00c7'`\u00ccH\u009d\u008cQ\u00f6\u0094\u0098\u0081w=WatermarkWidget\u00ad\u00d5\u00cc\u00b0\u009b\u00bb\u001b\u00c8\u009e\u00a6'\u00be\u00e2\u00d7h\u00c0\u0016\u00ab\u00f8P\u00d6\u00f1{\u00e5*\f\u00b1\u009e.\u00dd\n\u0012\u000b\u00e8\u00f3\u00a2\u008e\u00804\u00b9f\u0019LSN\u0014\u001b&\u00b0R\u00a0.WatermarkWidget\u000b\u0090\u000e4K\AntiResourcePack\u00bd\u0098\u0094\u008b0\u00e5f\b\u00d9\u00eaa* w\u0007\u00e7\u00e7\u00ae\u00f7l\u000b\u00a9\u00b6\u0003\u00eab(l\u008a\u00e3+\u00d4\u00edH7~zi\u00fa\u00c8\u00ab\u00be\u0099wG\u00ea\u00a1\u00e8\u00a5\u0088\u00e5S\u0002\u00e03}\u00df\u00e6~\u00ec\b$m\u00d8\u007f\u0019/m>\u00cd\u00d4y\u00f8\u001dAG\u00e1\u0085\u009f\u00f9vLr\u00fd)\u00ee\u00ba9\u0010$\u00dfi\u00ce\u00d4\u00ba\u00e1\u00de\u0001K\u008e\u00a1\u0082\u0083j\u0012\u0018>\u0002J\u0017-\u008e\u0015#P|j\u007f\u0019^/\u00c28\u00cfuW\u009b\u00c3A\u00a3\u0010\u0010WLY\u009f\u001b\u008d\u0003Q\u00cd\u0091(\u00d4\u0085\u0089\u0007(qY}\u0080\u00f4\u0004\u00cb!\u00b4\u00b0\u00e2z\u008a\u00ec\u0095\u0014Q\u00b4<\u00b2\u00eft\u00d5I\u0082\u008eN\u0092t-\u0094\u0087SH\u00e4\u0082\u0015\u00b2\u00a2\u00e0 \u00d4\u0098y\u00cd\u009fBK\u00e7B\u0091F\u00c7\u008c\u009d.\u00cdO\u0016\u00f6\u008c\u0085V\u00fd^\n\u0005X\u008c&\AutoArmor\u00f7(\u00f9\u00fa)\u001b\u00fd\u00d1\u00bc)\u00c3\u00f9e4jY\u000e\u00eeF\u00d3X\u00ach>\u00d2nN\u00bc\u0018\u00ba\u00ff\u000f\u00b2\u00f3B\u00e6\u00d8\u00b6\u0017\u00ab\u00b5\u00e1 \u00d6\u00b7\n\u00f7\u0012\u0003v!\u0013\u00ad\r%H\u00ee\u00c8\u00caH\u009fcg\u00a7S$\u00ac\u00ea\u0094\u001fX\u00b6\u00f0\u00a6R(\u00d1D\u0099\u00c0\u0015\u00fd\u00b7\u001d5g\u0093\u008d\u008a\u00dbo\u008e\u00c0>\u0085/\u009cY\u00804\u00b3N\u0097\u00cb\u00afs\r\u0003\u00ab\u001a\u0005\u00e4O\u00fa\u008f\u00cc\u0010\u00f6>\u0080\u00a0\u00c5\u001c\u00a3\u00cfvs\u00b1\u00dd\u00e5\u00c6\u00e6\u0092\u0098]rS\r\u00d5\"\u0015l8q\u0004,\u0004\u00b9&*\u00e0\u00d6R\u00a5\u00edxB{\r\u00aej\u008c\u00d68F\u0096\u00d4'\u001e\u001c\\\u0092}\u008dM\u0098E~}\u008d\u00d7XY\u008b\u00d2\u0003\u00f2\u0093\u00f9\u00f7\n\u00c8\u00a7\u00a8\u00e4p\u001dn\u00f0X\u001e <\u0010\u009e\u00ce\u00e8\u00d5I0\\\u0018\u00c2c\u008e\u00df\\\u00ed\u0090\u00c4\u0007\u0086'\u00d6\u00ae\u0095\u001a%\u00db44*\u00cd\u00c00x\u008b\u00a4\u0094\u000f\u0014\u00067\u0098\u00c3\u0096\u00ce\u00da\u00ba(Nw8\u009cY\u0091?\u00bf\u00deI\u00d1$\u0093\u00c5\u0010\u00d6\u008b\u0001Iu\u0093\u0013,\u00ca\u00f1}\u00ab\u0085z\u0006s\u00b4\u00aam\u00b2^\u0010\u0001\u00d4[\u0088\u00c8\u0093-3\u009aR\u00a4\u000f\u009b\u00c7\u00b7t8\u00d6\u00f7F\u0097\u001b\u00cf\u00fdM6p\u00d8\u00d4E\u001bv\u00cd\u00a4\u009e\u00d6\u001fZ\u0019U\u00ec\u00e1l\u009d\u0092\u00cbt\u00af\u00abJ\u0091\u00f6Z\u00fau\u00c1\u00f5\u0092\u00c2Iq\u00ac\u00de}+\u00c3\u009c\u0013\u001c\u00a4\u000e\u0084\u007f\u0018\u008clMla\u00f6\u00ca\u00f1^_k\f\u00f7\u00e25M\u0011\u007fx\u00e1T\u00db\u0010\u001e\u0018\u00cezv}\f\u00c2\u00bd\u00b0\r\"\u0006\u0084`h\u00f7\u00b1H\u00f9\u00c9\u009a\u009eN\u0087X\u0010\u00ecs\u008c\u00e6\u00ddOH\u00e7\u00e5\u0012\u00f1p\u00e2\u00d5\bP\u0010\u0010\u009f\u00b0\u00c8\f\u00bf\u0007\u00af\u00c2\u00cbL+\u00a6\u0093\u0082\u00d4 \u00ffi\u009c4\u00bbP7V\u0016\u00d3\u0096\u001b$\u00d0\u00ab\u00cc\u00e2BQ\u00c1\u00b2\u00f8\u00e8\u00ee\u0087\u0018\u00acV\u00d6\u0083\u0015\u0085(+\u0016\u008b\u00c9\u00bc6$.eE\u00b2pY\u00a9`\f\u00c1\u009b\f\u00e7Rw\u009d\u0013eV)\u00ef\u00c0\u008b\u00b1\u0096\u00f8\u00a1\u0085\u0097\u00e1~\u0015\u0010P\u00de\u00dc\u00b3\u0002!\u00f0\u008f\u00f3\u00b8:K\u00e6V\u0013\u0006:\u0088\u001a\u00fbY\u001bk\u00cb\u001e\u0087!UW\u00bd\u0001-\u00d2\u00cd\u0016\u0094\u00b88\u00a6D\u0086\u0087\u00d2y\u00ea\u00c9\u0081\\\u00af\u00f9>Q{R\u00cd\u00f2.\u00f8\u00ff\u00b1\u00f7\u00b3\u0016WZ^\u001d<&\u00ae\u00a3\u009c\u00da+9b>\u00dd\u0014\u008c% >\u00f3\u00d667o\u00favU\u0003\u0098\u00ac^k\u00a5~\u00b8\u0011U\b\u00df\u001d\u00f6\u00fb\u00d9\u0095\u00ac7\u00ff\u00dd2T\u0010O\u00c2@\u00dd\u00a5E\u00dcP8\u00b3c\u0090\u009b\u00ca\u0090\u000b \u007f\u00075\u001c[\u00ad\b\u00e9\u008c.\u00a4\u00bfv\u0014)\u001b\u0096e\rmb\u0099\u0011+\u00f8#O\u0006\u00bb\u00b5$X \u00ea\u0095\t\u00c6l\u00df\u00f3\u00baV\u00d9\u0012Mz2\u009c\u000b\u00c5A\u00d7\u00dd3!\u0095_\u00c2\u00e4zO\u00cd7\u00fa\t\u0010t}6_\u0087\u0097Gt\u00d7\u008a\nJ\u00ea\u00eb\u008bT0\u00e2Q\u00f0\u00ed\u00cc\u00e2R\u00f5\u0012\u00a6\u00a1WF\u00a3\u0095\u00a9\u00e8Z_y\u0017\u007f\u0001\u00f3 \u0019\u0007\u00e2\u009a\u00ed\u00ee\u00cenZ\u0088\u00da1\u00ea\u00e1\u00c2\u008a\u007fQ_\u008d^\u00b3[ \u0085x5\u00e1\u00f9\u009b\u0013/\u008c\u00a32F\u00d4\u0081F\u008a\u001f\u0006\u00d7\u0085\u0011\u009d\u00ed?n\u00f2\u009f}\u0080\u00e1V\u00108R\u0094o\u0014{\u00a1\u00d6\u0081bVqi\u00d4F\u00ea\u00a1\u00ef\u0004\u0094\u00c2/\u00d4\u00ee*\u00d6\u00cb\u0001\u00a9\r\u00f8\u00d1\u00fbS\u00f1'^\u007f\u0091\u0091\u0005#.i\u00a6!:7\u00e3\u00fe!\u000b|\u0095\u0001ip0\u000eoiY\r$\b\u0089\u00c4\u00ae\u00bf(Y\u00c0\u00a1\u0000O\u00fc\u00e9\u00aa\u00b1\u00cd[\u0080\u00f3\u0005\u00ef\u00ec\u00b74\u0090\b\u00b3\u00ba\u00c0I\u00df\u0000(6\u0004\u00f2=?\u0006\u00ab\u00f1)\u0010\r;\u00d6\u00dc/\u00dc\r\u00ca:\u00e49\u00aa']\u00e2\u00ae\u0018\u009b\u00c24h\u0002TRw\u0098\u00b8\u00b0\u00ed4\u00ac\u00b4\u00c8 \u008d\u00a7\u001by\b\u00dc,\u0010\u00f2\u00d5\u0091\u00e1\u00c4V\u00f3T\u0007E\u00e6\\\u00c0{\u00f4\u00da \u00c5\u00bf\u00dc\u00c4l\u00d5fr\u00f5\u00a4Zq\u0014\u00ce$)\u00f1D\u0081\u00bc\u00ad\t\u00d2c\u00d8j\u00faC\u0083(\u00b9\u00f2\u0018M\u00027\u0000\u00bcCJ#\u0000_\u0017.\u00a6\u00d3r\u0004\u00b7\u008e\u00ee$F\u000bN\u0098(\u00db\u00ae\u00f4\u008e*\u00eb\u00c3\u0097\u00f4&M\u00ee;\u00c5;\u00b2O\u0084\u009cI\u009a\u001d*\u008b\u00ae\u00d9\b\u00ccp\u00ef5\u00a5.G++\u008f\u00f01D\u0010\u00a4\u0094\u0002\u00bb\u0016\u00dc\u001e\u00aa\u00a7\u00be\u0099\u00e2\u00ac\u00e3\u00a0\u00bd0\n\u0010\u00eaq\n/$I\u00f9\u008d\u0094\u0002\u00b0\u00e8\u00bd\u00ca?\u0084\u00b3\u00b1\u00a5\u00e7\t\u0095<C`He\u00d3o\u00ad\u00b4\u00a6\u00fau\u00f5\u00a3\u00beI\u000b\u0014\nC\u009f\u00de\u00a1\u0092\u0010\u00cd\u00b8\u00e1hH\u00d9\r\u0016\u00d2\u00cf\u00f0\u00e1\n\u0001+\u00a8\u0010\u00aap(#\u00b1\u00d3\u00c987\u00aa\u001c\u00bb\u00f3\u00b0*\u00aa\u0010\u00d8\u00b8\u00ef\u00d3\u00b8J\u00e1V\u00b0OZ\u0087m\u00dd\u0001, \u00f1\u00bdM.\u00da\u00b0\u00ed\u00eb.:8\u0088\u00abu\u00eb\u00a7\u009d\u00c4\u0013\u00b98\u000b\u00c3\u00d4f\u0085\r'@x\u0090\u00d3 \u00ad\u00fdH\u00fc\u00d6u\rY\u00ed\u001c<P\u008f\u00df\u00fcK\u00b0>\u00d9\u00e8\u0087\u00c7\u00f5\u00e8(\u0095^\u000fC\u00b1\u00af\u0011 :\u0081'\b\u0093\u00882q8\u0007\u00c7o\f^\u00b8\u00c5\u00cf\u0002\u00e3\u0014V;Fh\u00e4@\u00d3\u0019\u00bf\u00e0XV\u0010\u0095w\u0085\u008f\u00c2s\u0095\u0089\u000f\u00bc\u00a5\u0002\u008c\u008e\u00c3\u008b0*\u009e\u00a3eD\u00b3\u00a6\u00ac\u00bdv\r\u0086\u00bc\"\b\u00dbZcyN\u0017;\u00cf\u00ca.\u0091\b\u009cZ\u001e\u000b[\u00b0\u00fb\u0082\u00de\u00ff\u00ed\u00dc\u001f\u001a\u000f\u00f06\u0011\u00e1\u00cd\u009d \u00c2\u00fc@6\u00be\u0001\u0095\u0090j\u00ac\u00d9\u0089S\u000f\"\u00de\u001a/wXB\u00f3A\u0011\u00e6\u00ac\u00ae\u0016T\u00e70 8\u00a2;\u00fd\u009b\u00d7\u00bfH[\u009bY\u00ea\u00ba\u00f96\r\u00fd+>]\u00156\u00ff\u00c3vdd\u0003\u00edaG\u00d9\u0091gP\u001a{Yb\u001d\fB\u00f3\u0013[%\u00c4\u00f3K\u00c0\u0015\u00eb4\u00bf\u0019j\u00f3(Sz\u0007(\fG\u00e3\u0015l\u0094@f_s\u00cd\u00b2v\u00fb\u00bb\u00e6~\u0013zT\u001e\u00bc\u008a\u00fd\u00ccn\u001d\u00efkRWP\u00e3\u0095\u00f9\u00cbX\u001aG\u00e0\u00e3\u0003\u0092t\u0013\u00e7f\u00a5\u00b3\u000e\u001c>\u0016i*\u00d6XX1k\u00a6\u007f\u0090\u00b4\u00b6/,\u00b0)\u00e3\"FC\u00d7\u00f0\u0093K\u00a00\u00e3\u00ec\u000b;\u00c2p$AW\u00ec\u00a0\u0085\u008cD\u0011\u0081\u00cf&D\u00a9/-\u0086\u00a3\u00b9\u0003\u009b\u00ea7B\u00e9\r\u00db\u0014\u00b3\u00bf\u0018\u00f2A\u00f4\u0006\u00faR\t+'\u0018p\u001a\u008a\u00db\u00f9J\u00d9,\t\u00dbw\u00bbU\u0011\f\u00eb\u00bc\u00a4\u0092]\u00ce\u00bd\u0084\u0084 V\u0088\u00fa/\u0011u\u00c2S~\u00eeh\u0012|V\u00ed\u00bc\u0015\u0000\u0019kI\u00ed\u0007\u00b2\u0007f0\u00fa\u00131r\u00f7 W\u00ee\u008e\u00d94\u0081=\u00f6\u00fa@\u00e8l\u00e5\u00de\u00f9^\u00ef\u00e0\t\u00c1\u00c2\u00e5\u00c8\u008e\u00ec\u00b5\u00ee\u00db\u00feV\u00ee\u0094 \u00e8W!\u0081*\u0018\u00a3\u00e3\u00b3F\u00e3\u0013\u007f\u00ce\u00fa\u00f6YP\u00e3\u00f5\u00a2\u0016\u0097\u0017KR\u00fb\u0014\u00c1a.I N\b$5'\u00c9\u00b6\u00c3dZ\u00c1 \u00b4\u00ed\u0098\u00e3eX\u00ea\u0002q\u00e7\u00ac\u00a9\u00c6\u00aes\u00dd\u008a\u00ec\u00f51\u0018'\u00ee\u00d4{Q\u00e8t'\u00ddL\n\u001e\u00c2\f\u00fe\u00eb\u0083\u00e0eI\u00eb\u0090>C \u0012\u0003z\u00c2\u00fb\u00a5(,bm\u00f6\u0097\u00e0\u00f4\u00c3%\u0087,\u0085\u009c%\u00d5\u0017\u0010\u000e\u00e5[7#)(o\u0018\u0019 \u00ce\u00f1[\u00dc\u00aa\u00e7kD?\u00cf\t\u00ec\b\u00be\u00fb\u0083\u00f6\u00dc3\u00f0%R\u0018\u00d0y\u00d8\u001bQ\nV\u00a5\u00f6CFo\u00d8q\u00145\u00a6558\u00e2\u009d\u00ba\u0092 y\u009a\u0087F[\u0013\u00fa\u00cf\u00e8\u00e3-%J)\t}\u00del\u00dc\u00e0\u00b2,?\u00f8\u00ffexe\u0012\u00c6j\b\u0018\u0084\u009b\u00c6S\u00048\u001e0\u001a\u0084\u00fb\b\u00168_\u00ed|\u00f3J\u0085\u00e8\u00b0c\u00848\u00f4A\u0005(P\f=J-C\u007f\u00c4_\u00df\u0083lC5\u00da^\u00ea']\u00a6v\u0091\u001dg\u00c4>\u00fc\u00bd\u001f\u00c0U\u00ca\u00b0\u00e5*\u00fb7\u00a5\u0010!FK\u00e83\u00b2\u00f5{\u000e\u0099b\u00d42\u0010Y\u00d5j\u00c5\u00e4\u00aeSG\u00b3W\u00c1\u00c6 \u0001\u00dc\u00d2\u0010t\u009d\u000e\u008e\u00e5\u00e7*GJ\u0003\b\u00ed,\b\u00ee\u00e6 \u0001\u0017\u001c\u00ee?\u00fe\u00d8y\u009d\u001d\u00aa\u0007W\u00b1\u00f8\u0091\u00b9*\u00bbq\u00e4\u00d1\u00bf\u00a8\u00c5\u0086&i_R\u0003\u00af".length();
                                var25_17 = 56;
                                var24_18 = -1;
lbl34:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder136 = ++var24_18;
                                    EnumHolder137 = var26_15.substring(EnumHolder136, EnumHolder136 + var25_17);
                                    ReflectionUtil157 = -1;
                                    break block21;
                                    break;
                                }
lbl39:
                                // 1 sources

                                while (true) {
                                    var29_13[var27_14++] = SpeedMine.b(var30_19).intern();
                                    if ((var24_18 += var25_17) < var28_16) {
                                        var25_17 = var26_15.charAt(var24_18);
                                        ** continue;
                                    }
                                    var26_15 = "\u00af!\u0082&\b\u00f6\u00a5hn\u0005n\u00cd+\u00b4|\u00c1\u00f1x\u00c0\u0084=\u00f7\u0081\u00ce8\u009d$\u00cf\u00fb\u00cf\u00b1\u00be\u0018\u00a3S/m\u0092\u0089\u0080c\u00e8\u00010-W2(\u007f\u00c0\u00dd(\u00cf\u00ffR\u00fb\u00fb";
                                    var28_16 = "\u00af!\u0082&\b\u00f6\u00a5hn\u0005n\u00cd+\u00b4|\u00c1\u00f1x\u00c0\u0084=\u00f7\u0081\u00ce8\u009d$\u00cf\u00fb\u00cf\u00b1\u00be\u0018\u00a3S/m\u0092\u0089\u0080c\u00e8\u00010-W2(\u007f\u00c0\u00dd(\u00cf\u00ffR\u00fb\u00fb".length();
                                    var25_17 = 32;
                                    var24_18 = -1;
lbl48:
                                    // WatermarkWidget sources

                                    while (true) {
                                        RenderUtil08 = ++var24_18;
                                        EnumHolder137 = var26_15.substring(RenderUtil08, RenderUtil08 + var25_17);
                                        ReflectionUtil157 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl53:
                                // 1 sources

                                while (true) {
                                    var29_13[var27_14++] = SpeedMine.b(var30_19).intern();
                                    if ((var24_18 += var25_17) < var28_16) {
                                        var25_17 = var26_15.charAt(var24_18);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_19 = var22_11.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                            switch (ReflectionUtil157) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl65:
                                // 1 sources

                                ** continue;
                            }
                        }
                        SpeedMine.i = var29_13;
                        SpeedMine.r = new String[91];
                        SpeedMine.P = new HashMap<K, V>(13);
                        var11_20 = Cipher.getInstance("DES/CBC/NoPadding");
                        ItemUtil10 = SecretKeyFactory.getInstance("DES");
                        v10 = new byte[8];
                        v11 = v10;
                        v10[0] = (byte)(var31 >>> 56);
                        for (var12_21 = 1; var12_21 < 8; ++var12_21) {
                            v11 = v11;
                            v11[var12_21] = (byte)(var31 << var12_21 * 8 >>> 56);
                        }
                        var11_20.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                        var17_22 = new long[43];
                        var14_23 = 0;
                        var15_24 = "\u001dk~\u00c5~\u00da\u00b6\u0090\u00aa\u00b8\u0097\u001a|bw6\u00dd6\u00dc\u009b\u00d7\u0085\u000eV\u00c1(\u008b\u00bb\u001d\u00c5\u0086\u0005\u00b4]\u001a3ds\u00e34\u00ba;0<\u0015yO+9\u0000\u0019\u00bbl\u0095 Y\u00db{1\u0089w\u00af\u00f4\u00db\b\u00e79\u00dd\u00ce7\u00b2zE\u00c1\u0082\u0095\u008dg\u0099!\u00c63dJt_\u00ff\u0083\u000e\u00eb\u00ff\u00cbb\u00bcgk\u00f5c\u0086Q\u00b9C\u00e1\u0014\u00f6w\u0092\u00b7\u00ae\u00a6\u0089\\\u0090\u00e8\u00df#U<\u00d0iKV\u00d5\u00f8\u00f6\u00e1}\u00d9M\u00d80\u001a\u00dd\u008d-\u00a9\u00fe\u0013-\u00eb\u00c7\u0090\u00b1\u00c3\u00bea\u0001\u00d4g\u009f\u0093\u00b7Q8\u0083\u00fc(\u00f6\u00a4kt\u00ef\u00ec\u00a5\u0010\t\n\u00f4K\u00c6E\u0091\u00de\u008b\u00dc~p\u00f9\u0011\u00f8\u00a79\u00fa\u00ec\u001c(\u0011p\u00fa\u00f7\u00efU\u0087\u00f5~\u00e2\u00a9;`\u00d9!\u00f3\u0013w(\u000b7\u00dc;\u00e4\u00ca\u00e7\u00fe\u0084\u009ef-\u000bd#\u00a9\u0017\u00a4\u00ce\u00cc\u00899Z\u0001'\u00ee/\u00c0\u00f0X\u00a9q\u00c1\u00b1\u00f5\u0086\u001a%\u0090\u0084']\u00a6\u009f\u00d5\u00d3\u00ecg\u00c7'\u009c\u00b0\u00a3\\\u00f1\u00e8\u00d4\u0013e\u0096\u00baJ\u0098\u00c0\u0006\u0097^\u0003`f`\u009c\u001a\u00a7Ok(}\u0081\u00924\u001e\u00c3<\u0013\u0085\u0085\u00fb\u00e4l\u00ae\u0016\u001eK1m?\u0015\u00e8w#\u0096\u00f5aLQ\u0007{~F\u00862\u00b2e>|w\u009f\u00fd\u00c5\u00cb/\u00ae";
                        var16_25 = "\u001dk~\u00c5~\u00da\u00b6\u0090\u00aa\u00b8\u0097\u001a|bw6\u00dd6\u00dc\u009b\u00d7\u0085\u000eV\u00c1(\u008b\u00bb\u001d\u00c5\u0086\u0005\u00b4]\u001a3ds\u00e34\u00ba;0<\u0015yO+9\u0000\u0019\u00bbl\u0095 Y\u00db{1\u0089w\u00af\u00f4\u00db\b\u00e79\u00dd\u00ce7\u00b2zE\u00c1\u0082\u0095\u008dg\u0099!\u00c63dJt_\u00ff\u0083\u000e\u00eb\u00ff\u00cbb\u00bcgk\u00f5c\u0086Q\u00b9C\u00e1\u0014\u00f6w\u0092\u00b7\u00ae\u00a6\u0089\\\u0090\u00e8\u00df#U<\u00d0iKV\u00d5\u00f8\u00f6\u00e1}\u00d9M\u00d80\u001a\u00dd\u008d-\u00a9\u00fe\u0013-\u00eb\u00c7\u0090\u00b1\u00c3\u00bea\u0001\u00d4g\u009f\u0093\u00b7Q8\u0083\u00fc(\u00f6\u00a4kt\u00ef\u00ec\u00a5\u0010\t\n\u00f4K\u00c6E\u0091\u00de\u008b\u00dc~p\u00f9\u0011\u00f8\u00a79\u00fa\u00ec\u001c(\u0011p\u00fa\u00f7\u00efU\u0087\u00f5~\u00e2\u00a9;`\u00d9!\u00f3\u0013w(\u000b7\u00dc;\u00e4\u00ca\u00e7\u00fe\u0084\u009ef-\u000bd#\u00a9\u0017\u00a4\u00ce\u00cc\u00899Z\u0001'\u00ee/\u00c0\u00f0X\u00a9q\u00c1\u00b1\u00f5\u0086\u001a%\u0090\u0084']\u00a6\u009f\u00d5\u00d3\u00ecg\u00c7'\u009c\u00b0\u00a3\\\u00f1\u00e8\u00d4\u0013e\u0096\u00baJ\u0098\u00c0\u0006\u0097^\u0003`f`\u009c\u001a\u00a7Ok(}\u0081\u00924\u001e\u00c3<\u0013\u0085\u0085\u00fb\u00e4l\u00ae\u0016\u001eK1m?\u0015\u00e8w#\u0096\u00f5aLQ\u0007{~F\u00862\u00b2e>|w\u009f\u00fd\u00c5\u00cb/\u00ae".length();
                        var13_26 = 0;
                        while (true) {
                            var18_27 = var15_24.substring(var13_26, var13_26 += 8).getBytes("ISO-8859-1");
                            v12 = var17_22;
                            v13 = var14_23++;
                            v14 = ((long)var18_27[0] & 255L) << 56 | ((long)var18_27[1] & 255L) << 48 | ((long)var18_27[WatermarkWidget] & 255L) << 40 | ((long)var18_27[3] & 255L) << 32 | ((long)var18_27[4] & 255L) << 24 | ((long)var18_27[5] & 255L) << 16 | ((long)var18_27[6] & 255L) << 8 | (long)var18_27[7] & 255L;
                            v15 = -1;
                            break block23;
                            break;
                        }
lbl92:
                        // 1 sources

                        while (true) {
                            v12[v13] = v16;
                            if (var13_26 < var16_25) ** continue;
                            var15_24 = "\u001c\u0090\\\r\u008a\u0081\u00c9N\u00c3\u00e2\u0001\u00a8\u00ab\u00a5\u0087@";
                            var16_25 = "\u001c\u0090\\\r\u008a\u0081\u00c9N\u00c3\u00e2\u0001\u00a8\u00ab\u00a5\u0087@".length();
                            var13_26 = 0;
                            while (true) {
                                var18_27 = var15_24.substring(var13_26, var13_26 += 8).getBytes("ISO-8859-1");
                                v12 = var17_22;
                                v13 = var14_23++;
                                v14 = ((long)var18_27[0] & 255L) << 56 | ((long)var18_27[1] & 255L) << 48 | ((long)var18_27[WatermarkWidget] & 255L) << 40 | ((long)var18_27[3] & 255L) << 32 | ((long)var18_27[4] & 255L) << 24 | ((long)var18_27[5] & 255L) << 16 | ((long)var18_27[6] & 255L) << 8 | (long)var18_27[7] & 255L;
                                v15 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl105:
                        // 1 sources

                        while (true) {
                            v12[v13] = v16;
                            if (var13_26 < var16_25) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_28 = v14;
                    var21_29 = var11_20.doFinal(new byte[]{(byte)(var19_28 >>> 56), (byte)(var19_28 >>> 48), (byte)(var19_28 >>> 40), (byte)(var19_28 >>> 32), (byte)(var19_28 >>> 24), (byte)(var19_28 >>> 16), (byte)(var19_28 >>> 8), (byte)var19_28});
                    v16 = ((long)var21_29[0] & 255L) << 56 | ((long)var21_29[1] & 255L) << 48 | ((long)var21_29[WatermarkWidget] & 255L) << 40 | ((long)var21_29[3] & 255L) << 32 | ((long)var21_29[4] & 255L) << 24 | ((long)var21_29[5] & 255L) << 16 | ((long)var21_29[6] & 255L) << 8 | (long)var21_29[7] & 255L;
                    switch (v15) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl118:
                        // 1 sources

                        ** continue;
                    }
                }
                SpeedMine.A = var17_22;
                SpeedMine.C = new Integer[43];
                SpeedMine.W = new HashMap<K, V>(13);
                var0_30 = Cipher.getInstance("DES/CBC/NoPadding");
                v17 = SecretKeyFactory.getInstance("DES");
                v18 = new byte[8];
                v19 = v18;
                v18[0] = (byte)(var31 >>> 56);
                for (var1_31 = 1; var1_31 < 8; ++var1_31) {
                    v19 = v19;
                    v19[var1_31] = (byte)(var31 << var1_31 * 8 >>> 56);
                }
                var0_30.init(WatermarkWidget, (Key)v17.generateSecret(new DESKeySpec(v19)), new IvParameterSpec(new byte[8]));
                var6_32 = new long[WatermarkWidget];
                var3_33 = 0;
                var4_34 = "\u007fn(j\u00ddG\u00a8C\u00e7\u00cc\u00fa\u0099\u008e4G\u00d6";
                var5_35 = "\u007fn(j\u00ddG\u00a8C\u00e7\u00cc\u00fa\u0099\u008e4G\u00d6".length();
                var2_36 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl140:
                // 1 sources

                while (true) {
                    var6_32[v20] = ((long)var10_39[0] & 255L) << 56 | ((long)var10_39[1] & 255L) << 48 | ((long)var10_39[WatermarkWidget] & 255L) << 40 | ((long)var10_39[3] & 255L) << 32 | ((long)var10_39[4] & 255L) << 24 | ((long)var10_39[5] & 255L) << 16 | ((long)var10_39[6] & 255L) << 8 | (long)var10_39[7] & 255L;
                    if (var2_36 < var5_35) ** continue;
                    break block26;
                    break;
                }
            }
            var7_37 = var4_34.substring(var2_36, var2_36 += 8).getBytes("ISO-8859-1");
            v20 = var3_33++;
            var8_38 = ((long)var7_37[0] & 255L) << 56 | ((long)var7_37[1] & 255L) << 48 | ((long)var7_37[WatermarkWidget] & 255L) << 40 | ((long)var7_37[3] & 255L) << 32 | ((long)var7_37[4] & 255L) << 24 | ((long)var7_37[5] & 255L) << 16 | ((long)var7_37[6] & 255L) << 8 | (long)var7_37[7] & 255L;
            var10_39 = var0_30.doFinal(new byte[]{(byte)(var8_38 >>> 56), (byte)(var8_38 >>> 48), (byte)(var8_38 >>> 40), (byte)(var8_38 >>> 32), (byte)(var8_38 >>> 24), (byte)(var8_38 >>> 16), (byte)(var8_38 >>> 8), (byte)var8_38});
            ** while (true)
        }
        SpeedMine.Q = var6_32;
        SpeedMine.V = new Long[WatermarkWidget];
        6028302089800450390L ^ var31;
        var50_40 = new KProperty[23];
        5432576020197278235L ^ var31;
        1713924705882331121L ^ var31;
        var50_40[0] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "mode", "getMode()Lsu/catlean/EnumHolder148;", 0));
        2945754628265626456L ^ var31;
        1825964731029314742L ^ var31;
        var50_40[1] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "timing", "getTiming()Lsu/catlean/EnumHolder80;", 0));
        4037447774823731669L ^ var31;
        3966786705730943091L ^ var31;
        var50_40[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "rebreak", "getRebreak()Lsu/catlean/EnumHolder33;", 0));
        3055713743642656262L ^ var31;
        8164823974985973915L ^ var31;
        var50_40[3] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "awaitAutoCrystal", "getAwaitAutoCrystal()Z", 0));
        876007483524123686L ^ var31;
        1556189088494505465L ^ var31;
        var50_40[4] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "instantAsync", "getInstantAsync()Z", 0));
        5372833019037092279L ^ var31;
        7965242433903968364L ^ var31;
        var50_40[5] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "doubleMine", "getDoubleMine()Z", 0));
        7241098237063052888L ^ var31;
        8853305811034190968L ^ var31;
        1141925098499377336L ^ var31;
        var50_40[6] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "doubleMinePacketOrder", "getDoubleMinePacketOrder()Lsu/catlean/EnumHolder132;", 0));
        977007468874574090L ^ var31;
        7691946724236713326L ^ var31;
        1084521529631985726L ^ var31;
        var50_40[7] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "startMode", "getStartMode()Lsu/catlean/EnumHolder116;", 0));
        4667457676171707491L ^ var31;
        3621552987717855336L ^ var31;
        4679613728895529183L ^ var31;
        var50_40[8] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "switchMode", "getSwitchMode()Lsu/catlean/EnumHolder84;", 0));
        1613707139249733048L ^ var31;
        8743023487676562326L ^ var31;
        2926528615866499653L ^ var31;
        var50_40[9] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "swapDelay", "getSwapDelay()Z", 0));
        593864940456646956L ^ var31;
        5216028464069566529L ^ var31;
        1821992323262026598L ^ var31;
        var50_40[10] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "swapTiming", "getSwapTiming()Lsu/catlean/EnumHolder133;", 0));
        502634993586175975L ^ var31;
        7773813273570882043L ^ var31;
        4683649818904592429L ^ var31;
        var50_40[11] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "factor", "getFactor()F", 0));
        7473032125662247428L ^ var31;
        7016111258308102237L ^ var31;
        7903116615489374062L ^ var31;
        var50_40[12] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "speed", "getSpeed()F", 0));
        1728150866506469768L ^ var31;
        6379108777044383199L ^ var31;
        5011784025680061724L ^ var31;
        var50_40[13] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "rotate", "getRotate()Z", 0));
        6711475871681458177L ^ var31;
        2943894513638454158L ^ var31;
        6461324500158592181L ^ var31;
        var50_40[14] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "await", "getAwait()Z", 0));
        4271629769776383178L ^ var31;
        3151282748179489933L ^ var31;
        1068374257334715633L ^ var31;
        var50_40[15] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "phase", "getPhase()Z", 0));
        2472534338271548246L ^ var31;
        1838758741444879068L ^ var31;
        965230271719856269L ^ var31;
        var50_40[16] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "resetOnSwitch", "getResetOnSwitch()Z", 0));
        529811203285052104L ^ var31;
        8324561372328806561L ^ var31;
        606968459138847700L ^ var31;
        var50_40[17] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "pauseEat", "getPauseEat()Lsu/catlean/EnumHolder67;", 0));
        7987639272337691568L ^ var31;
        3424954103710923471L ^ var31;
        1206263959782307767L ^ var31;
        var50_40[18] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "renderGroup", "getRenderGroup()Lsu/catlean/SettingGroup;", 0));
        5883895493359019787L ^ var31;
        1017049187758106291L ^ var31;
        625133804086299163L ^ var31;
        var50_40[19] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "renderMode", "getRenderMode()Lsu/catlean/EnumHolder151;", 0));
        5477460871507372649L ^ var31;
        4933261898929068229L ^ var31;
        2081607790059760261L ^ var31;
        var50_40[20] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "selection", "getSelection()Lsu/catlean/BlocksValue;", 0));
        8970920406555209234L ^ var31;
        2628522836841019416L ^ var31;
        4227556551412288871L ^ var31;
        var50_40[21] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "startColor", "getStartColor()Ljava/awt/Color;", 0));
        3631492397120843974L ^ var31;
        8802507286460397205L ^ var31;
        1469638776328512704L ^ var31;
        var50_40[22] = Reflection.property1(new PropertyReference1Impl(SpeedMine.class, "endColor", "getEndColor()Ljava/awt/Color;", 0));
        SpeedMine.S = var50_40;
        SpeedMine.m = new SpeedMine(var45_7, (short)var46_8, (char)var47_9);
        5038627091153816994L ^ var31;
        7473032125662247428L ^ var31;
        SpeedMine.N = SettingFactory.M((ModuleApi)SpeedMine.m, "mode", EnumHolder148.PACKET, null, null, 12, null, var37_3);
        8733227431942236705L ^ var31;
        SpeedMine.x = SettingFactory.M((ModuleApi)SpeedMine.m, "timing", EnumHolder80.SEQUENTIAL, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, d(), ()Ljava/lang/Boolean;)(), 4, null, var37_3);
        5672272219393535502L ^ var31;
        SpeedMine.f = SettingFactory.M((ModuleApi)SpeedMine.m, "rebreak", EnumHolder33.OFF, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, T(), ()Ljava/lang/Boolean;)(), 4, null, var37_3);
        2103436306180100196L ^ var31;
        SpeedMine.R = SettingFactory.R(SpeedMine.m, "await-auto-crystal", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, NU(), ()Ljava/lang/Boolean;)(), 4, var43_6, null);
        3186078635866264226L ^ var31;
        SpeedMine.I = SettingFactory.R(SpeedMine.m, "instant-async", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Ljava/lang/Boolean;)(), 4, var43_6, null);
        848842233772298827L ^ var31;
        SpeedMine.o = SettingFactory.R(SpeedMine.m, "double-mine", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, m(), ()Ljava/lang/Boolean;)(), 4, var43_6, null);
        5868110540300593347L ^ var31;
        SpeedMine.B = SettingFactory.M((ModuleApi)SpeedMine.m, "packet-order", EnumHolder132.NEW, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, h(), ()Ljava/lang/Boolean;)(), 4, null, var37_3);
        272018837628970816L ^ var31;
        SpeedMine.T = SettingFactory.M((ModuleApi)SpeedMine.m, "start-mode", EnumHolder116.ABORT, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, R(), ()Ljava/lang/Boolean;)(), 4, null, var37_3);
        8642891798463167828L ^ var31;
        SpeedMine.k = SettingFactory.M((ModuleApi)SpeedMine.m, "switch-mode", EnumHolder84.Alternative, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Y(), ()Ljava/lang/Boolean;)(), 4, null, var37_3);
        6635348256800602611L ^ var31;
        SpeedMine.v = SettingFactory.R(SpeedMine.m, "1.21", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Np(), ()Ljava/lang/Boolean;)(), 4, var43_6, null);
        1993041883543172503L ^ var31;
        SpeedMine.X = SettingFactory.M((ModuleApi)SpeedMine.m, "swap-timing", EnumHolder133.ONCE, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, W(), ()Ljava/lang/Boolean;)(), 4, null, var37_3);
        5636860790114629782L ^ var31;
        4667457676171707491L ^ var31;
        SpeedMine.t = SettingFactory.g(SpeedMine.m, "factor", 1.0f, RangesKt.rangeTo(0.5f, WatermarkWidget.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), 8, var39_4, null);
        1548839247739051569L ^ var31;
        4667457676171707491L ^ var31;
        SpeedMine.n = SettingFactory.g(SpeedMine.m, "speed", 0.5f, RangesKt.rangeTo(0.0f, 1.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, I(), ()Ljava/lang/Boolean;)(), 8, var39_4, null);
        6240372144259513127L ^ var31;
        SpeedMine.J = SettingFactory.R(SpeedMine.m, "rotate", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, NC(), ()Ljava/lang/Boolean;)(), 4, var43_6, null);
        8956323396974352598L ^ var31;
        SpeedMine.L = SettingFactory.R(SpeedMine.m, "await", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Nb(), ()Ljava/lang/Boolean;)(), 4, var43_6, null);
        6652116491987234654L ^ var31;
        SpeedMine.e = SettingFactory.R(SpeedMine.m, "phase", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, NP(), ()Ljava/lang/Boolean;)(), 4, var43_6, null);
        7221194586209826560L ^ var31;
        SpeedMine.y = SettingFactory.R(SpeedMine.m, "reset-HighJump-switch", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, NV(), ()Ljava/lang/Boolean;)(), 4, var43_6, null);
        6865920568707376971L ^ var31;
        SpeedMine.g = SettingFactory.M((ModuleApi)SpeedMine.m, "HighJump-eating", EnumHolder67.NONE, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v(), ()Ljava/lang/Boolean;)(), 4, null, var37_3);
        1814300607090407691L ^ var31;
        SpeedMine.U = SettingFactory.G(SpeedMine.m, "render", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, K(), ()Ljava/lang/Boolean;)(), var35_2, WatermarkWidget, null);
        753553482170636495L ^ var31;
        SpeedMine.z = SettingFactory.N(SpeedMine.m, "render-mode", EnumHolder151.Shrink, SpeedMine.m.w(var41_5), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, i(), ()Ljava/lang/Boolean;)(), var33Fixall);
        9151686090012600355L ^ var31;
        SpeedMine.d = SettingFactory.N(SpeedMine.m, "selection", BlocksValue.AIR_REBREAK, SpeedMine.m.w(var41_5), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, NH(), ()Ljava/lang/Boolean;)(), var33Fixall);
        5918391383693148395L ^ var31;
        4466985104451637472L ^ var31;
        1486147461880980009L ^ var31;
        SpeedMine.Y = SettingFactory.M((ModuleApi)SpeedMine.m, var48_10, "start", new Color(255, 0, 0, 200), SpeedMine.m.w(var41_5), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, N_(), ()Ljava/lang/Boolean;)());
        292893779135535527L ^ var31;
        3549046661248969557L ^ var31;
        8677910300373123822L ^ var31;
        1486147461880980009L ^ var31;
        SpeedMine.l = SettingFactory.M((ModuleApi)SpeedMine.m, var48_10, "end", new Color(47, 255, 0, 200), SpeedMine.m.w(var41_5), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, b(), ()Ljava/lang/Boolean;)());
        SpeedMine.u = new ReflectionUtil84();
        SpeedMine.b = new AtomicBoolean(false);
        SpeedMine.K = new LinkedList<E>();
        SpeedMine.q = new ConcurrentHashMap<K, V>();
    }

    public static void k(ModuleBase[] k9Array) {
        s = k9Array;
    }

    public static ModuleBase[] C() {
        return s;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x16AE;
        if (r[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])ReflectionUtil163.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    w.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SpeedMine", exception);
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
            SpeedMine.r[n11] = SpeedMine.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return r[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = SpeedMine.a(n10, l10);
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
            throw new RuntimeException("su/catlean/SpeedMine" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3B50;
        if (C[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = A[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])P.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    P.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SpeedMine", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            SpeedMine.C[n11] = n12;
        }
        return C[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = SpeedMine.b(n10, l10);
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
            throw new RuntimeException("su/catlean/SpeedMine" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1FD1;
        if (V[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = Q[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])W.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    W.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/SpeedMine", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            SpeedMine.V[n11] = l13;
        }
        return V[n11];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = SpeedMine.d(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l11;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/SpeedMine" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SpeedMine.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SpeedMine.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(SpeedMine.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

