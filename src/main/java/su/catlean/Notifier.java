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
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ItemPickupAnimationS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldEventS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.world.chunk.WorldChunk;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import su.catlean.Notifications;
import su.catlean.api.event.events.network.PlayerEntityDeathEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.world.EntityRemove;
import su.catlean.api.event.events.world.EntitySpawn;
import su.catlean.ReflectionUtil22;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.ItemUtil07;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionUtil87;
import su.catlean.ReflectionUtil99;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ItemUtil09;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder114;
import su.catlean.Mc;
import su.catlean.Assistant;
import su.catlean.EnumHolder137;
import su.catlean.EntityUtil28;
import su.catlean.ReflectionUtil162;
import su.catlean.EntityUtil31;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class Notifier
extends ModuleBase {
    @NotNull
    public static final Notifier O;
    static final KProperty[] l;
    @NotNull
    private static final BooleanSetting k;
    @NotNull
    private static final BooleanSetting P;
    @NotNull
    private static final BooleanSetting C;
    @NotNull
    private static final BooleanSetting S;
    @NotNull
    private static final BooleanSetting Q;
    @NotNull
    private static final BooleanSetting Y;
    @NotNull
    private static final BooleanSetting q;
    @NotNull
    private static final LambdaFn29 A;
    @NotNull
    private static final LambdaFn29 B;
    @NotNull
    private static final BooleanSetting M;
    @NotNull
    private static final LambdaFn41 K;
    @NotNull
    private static final LambdaFn41 s;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final BooleanSetting e;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final LambdaFn41 y;
    @NotNull
    private static final BooleanSetting V;
    @NotNull
    private static final LambdaFn41 b;
    @NotNull
    private static final Icon o;
    @NotNull
    private static final Icon W;
    @NotNull
    private static final Icon z;
    @NotNull
    private static final Icon U;
    @NotNull
    private static final Icon d;
    @NotNull
    private static final Icon u;
    @NotNull
    private static final Icon v;
    @NotNull
    private static final ReflectionUtil84 g;
    @NotNull
    private static final ReflectionUtil84 n;
    @NotNull
    private static final ReflectionUtil84 t;
    @NotNull
    private static final ReflectionUtil84 I;
    @NotNull
    private static final ReflectionUtil84 i;
    @NotNull
    private static final ReflectionUtil84 R;
    @NotNull
    private static final ReflectionUtil84 J;
    @NotNull
    private static final ReflectionUtil84 x;
    @NotNull
    private static final ReflectionUtil84 L;
    @NotNull
    private static final List r;
    @NotNull
    private static final List c;
    @NotNull
    private static final ConcurrentHashMap w;
    private static boolean m;
    private static int f;
    private static final long N;
    private static final String[] CrystalDamageCalc;
    private static final String[] UniformBuffer;
    private static final Map EnumHolder53;
    private static final long[] ODEWc;
    private static final Integer[] PolygonRenderPass;
    private static final Map jb;
    private static final long[] obfMemberC;
    private static final Long[] Reach;
    private static final Map ClientIdentity;

    private Notifier(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0x63E296368E8CL;
        long cfr_ignored_0 = 0x7188E2E543497A9AL ^ l10;
        super(l11, "notifier", CategoryRegistry.V(), null, 4, null);
    }

    private final boolean P(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0x239314DFA452L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)k.k((short)n10, this, l[0], (short)n11, n12);
    }

    private final boolean v(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0x70A6D40441D7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)P.k((short)n10, this, l[1], (short)n11, n12);
    }

    private final boolean x(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0x3B89D9C1E69L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)C.k((short)n10, this, l[WatermarkWidget], (short)n11, n12);
    }

    private final boolean I(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0x4E5555CDCCEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)S.k((short)n10, this, l[3], (short)n11, n12);
    }

    private final boolean Y(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ N;
        long l12 = l11 ^ 0x1C06736291BDL;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return (Boolean)Q.k((short)n11, this, l[4], (short)n12, n13);
    }

    private final boolean m(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0x3765FE060C06L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Y.k((short)n10, this, l[5], (short)n11, n12);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0xA1E0105286AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x732D0B00FEBF47FEL ^ l10;
        return (Boolean)q.k((short)n10, this, l[6], (short)n11, n12);
    }

    private final int C(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0x24081D80409L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)A.k((short)n10, this, l[Notifier.c("r", (int)6404, (long)(0x36E8E7E976BDA482L ^ l10))], (short)n11, n12)).intValue();
    }

    private final int k(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0x1299DEEB3BCFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)B.k((short)n10, this, l[Notifier.c("r", (int)10964, (long)(0x4406BCE27A8628B4L ^ l10))], (short)n11, n12)).intValue();
    }

    private final boolean u(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0x7BAA6EEE606BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)M.k((short)n10, this, l[Notifier.c("r", (int)17757, (long)(0x25F7CC7266BB1C9FL ^ l10))], (short)n11, n12);
    }

    private final s R(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0x3420AEC3E331L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (s)((Object)K.k((short)n10, this, l[Notifier.c("r", (int)26691, (long)(0x41A8D96D21F032E1L ^ l10))], (short)n11, n12));
    }

    private final s h(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ N;
        long l11 = l10 ^ 0x22D551FBEBCL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x23D6F0B9A2CF1176L ^ l10;
        return (s)((Object)s.k((short)n11, this, l[11], (short)n12, n13));
    }

    private final boolean t(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0x53E9A62C389EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, l[Notifier.c("r", (int)7257, (long)(0x4798C35A90D21D70L ^ l10))], (short)n11, n12);
    }

    private final boolean c(int n10, char c10, short s10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ N;
        long l11 = l10 ^ 0x6B944A7044ABL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)e.k((short)n11, this, l[Notifier.c("r", (int)22487, (long)(0x48A7BFFD26C52ACEL ^ l10))], (short)n12, n13);
    }

    private final boolean d(long l10) {
        long l11 = (l10 = N ^ l10) ^ 0x6D39958AF77L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, l[Notifier.c("r", (int)17690, (long)(0x2FC3469DEE9E53EAL ^ l10))], (short)n11, n12);
    }

    private final s T(char c10, int n10, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ N;
        long l11 = l10 ^ 0x45DF8C3EFC92L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x6A847B14B0C5BDE8L ^ l10;
        return (s)((Object)y.k((short)n12, this, l[15], (short)n13, n14));
    }

    private final boolean S(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ N;
        long l11 = l10 ^ 0x313CC5BB20B3L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)V.k((short)n12, this, l[Notifier.c("r", (int)3959, (long)(0x5C4C574FA989964AL ^ l10))], (short)n13, n14);
    }

    private final s U(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ N;
        long l11 = l10 ^ 0x53D74B7A262FL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (s)((Object)b.k((short)n11, this, l[Notifier.c("r", (int)9702, (long)(0x6C9AD7DFEF3F3A7FL ^ l10))], (short)n12, n13));
    }

    @NotNull
    public final ReflectionUtil84 r() {
        return R;
    }

    public final boolean M() {
        return m;
    }

    public final void N(boolean bl2) {
        m = bl2;
    }

    @Flow
    private final void y(Render2DEvent render2DEvent) {
        block72: {
            Object[] objectArray;
            int n10;
            boolean bl2;
            long l10;
            long l11;
            long l12;
            long l13;
            long l14;
            long l15;
            long l16;
            block73: {
                long l17;
                block71: {
                    block67: {
                        long l18;
                        block68: {
                            block70: {
                                boolean bl3;
                                block69: {
                                    int n11;
                                    int n12;
                                    int n13;
                                    block62: {
                                        long l19;
                                        int n14;
                                        block63: {
                                            long l20;
                                            block60: {
                                                long l21;
                                                block61: {
                                                    long l22 = l16 = N ^ 0x11F14F96D8B3L;
                                                    l15 = l22 ^ 0x738E3D95873DL;
                                                    l17 = l22 ^ 0x4563EB72B223L;
                                                    l14 = l22 ^ 0x2DAFD911CCFEL;
                                                    long l23 = l22 ^ 0x67F1618FC2F0L;
                                                    n13 = (int)(l23 >>> 48);
                                                    n12 = (int)(l23 << 16 >>> 48);
                                                    n11 = (int)(l23 << 32 >>> 32);
                                                    l13 = l22 ^ 0x4A90223D544FL;
                                                    l12 = l22 ^ 0x79DA42A4B60CL;
                                                    long l24 = l22 ^ 0x3F0711C2BBD3L;
                                                    n14 = (int)(l24 >>> 32);
                                                    l19 = l24 << 32 >>> 32;
                                                    l11 = l22 ^ 0x159715DF13BDL;
                                                    long l25 = l22 ^ 0x2B97AFA807C1L;
                                                    l21 = l22 ^ 0x53A7B6A46BB9L;
                                                    l20 = l22 ^ 0x1C3804B2D8C5L;
                                                    l10 = l22 ^ 0x46ED83B55B4FL;
                                                    l18 = l22 ^ 0x14649CA62668L;
                                                    bl2 = true;
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    long cfr_ignored_2 = 0x70D61A4DE1B71B72L ^ l16;
                                                                    n10 = R.C(3000, l25);
                                                                    if (!bl2) break block60;
                                                                    if (n10 != 0) break block61;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new Exception();
                                                                }
                                                                n10 = m;
                                                                if (!bl2) break block60;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new Exception();
                                                            }
                                                            if (n10 == 0) break block61;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new Exception();
                                                        }
                                                        long cfr_ignored_4 = 0x48FF27206E1781FDL ^ l16;
                                                        cfr_ignored_4 = 0x7C688E09E0EC99FAL ^ l16;
                                                        this.i(render2DEvent.getContext(), u, v, ItemUtil07.r(this, "air-alarm-header", new Object[0], false, 4, l15, null), ItemUtil07.r(this, "air-alarm", new Object[0], false, 4, l15, null), l12);
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new Exception();
                                                    }
                                                }
                                                n10 = this.v(l21);
                                            }
                                            try {
                                                if (!bl2) break block62;
                                                if (n10 != 0) {
                                                }
                                                break block63;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new Exception();
                                            }
                                            block52: for (ItemStack itemStack : EntityUtil31.w(l20, Mc.f(l17))) {
                                                block66: {
                                                    boolean bl4;
                                                    block65: {
                                                        boolean bl5;
                                                        int n15 = itemStack.isEmpty();
                                                        do {
                                                            block64: {
                                                                if (bl2) {
                                                                    if (n15 != 0) continue block52;
                                                                    n15 = this.V(itemStack);
                                                                }
                                                                try {
                                                                    if (!bl2) break block64;
                                                                    long cfr_ignored_5 = 0x2FA0C4D12E5AC4EAL ^ l16;
                                                                    if (n15 >= 20) continue block52;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new Exception();
                                                                }
                                                                n15 = itemStack.getMaxDamage();
                                                            }
                                                            if (n15 == 0) continue block52;
                                                            long cfr_ignored_7 = 0x483E2DD676C8B484L ^ l16;
                                                            cfr_ignored_7 = 0x65C70249D9B6A5A4L ^ l16;
                                                            this.i(render2DEvent.getContext(), o, W, ItemUtil07.r(this, "low-armor-title", new Object[0], false, 4, l15, null), ItemUtil07.r(this, "low-armor-text", new Object[0], false, 4, l15, null), l12);
                                                            long cfr_ignored_8 = 0x5B4EE1B9E1F1AB59L ^ l16;
                                                            bl5 = CatleanPacket.a(l11, 60000);
                                                        } while (!bl2);
                                                        try {
                                                            try {
                                                                if (!bl2) break block65;
                                                                if (!bl5) break block66;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new Exception();
                                                            }
                                                            bl4 = Assistant.K.Z(l14);
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new Exception();
                                                        }
                                                    }
                                                    try {
                                                        if (bl4) {
                                                            ReflectionUtil22.x.K().S(l13);
                                                        }
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new Exception();
                                                    }
                                                }
                                                return;
                                            }
                                        }
                                        n10 = this.Y(n14, l19);
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (!bl2) break block67;
                                                                if (n10 == 0) break block68;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new Exception();
                                                            }
                                                            long l25 = 0x6AF62D26F720E2ADL ^ l16;
                                                            l25 = EntityUtil28.o.v() - 5000L;
                                                            n10 = l25 == 0L ? 0 : (l25 < 0L ? -1 : 1);
                                                            if (!bl2) break block67;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new Exception();
                                                        }
                                                        if (n10 <= 0) break block68;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new Exception();
                                                    }
                                                    n10 = Mc.H((short)n13, (short)n12, n11).isInSingleplayer() ? 1 : 0;
                                                    if (!bl2) break block67;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new Exception();
                                                }
                                                if (n10 != 0) break block68;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new Exception();
                                            }
                                            n10 = Mc.f((long)l17).age;
                                            if (!bl2) break block67;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new Exception();
                                        }
                                        long cfr_ignored_10 = 0x6C11D5F0EDA1F5FFL ^ l16;
                                        if (n10 <= 60) break block68;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                    long cfr_ignored_12 = 0xDB9637BF2D94EAAL ^ l16;
                                    cfr_ignored_12 = 0x746B5E01BF304810L ^ l16;
                                    objectArray = new Object[1];
                                    try {
                                        try {
                                            objectArray[0] = this.G(EntityUtil28.o.v(), l10);
                                            this.i(render2DEvent.getContext(), z, U, ItemUtil07.r(this, "server-error-title", new Object[0], false, 4, l15, null), ItemUtil07.r(this, "server-error-text", objectArray, false, 4, l15, null), l12);
                                            long cfr_ignored_13 = 0x3C1826A406547755L ^ l16;
                                            bl3 = DiscordRpcAssets.a(l11, 30000);
                                            if (!bl2) break block69;
                                            if (!bl3) break block70;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new Exception();
                                        }
                                        bl3 = Assistant.K.Z(l14);
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new Exception();
                                    }
                                }
                                try {
                                    if (bl3) {
                                        ReflectionUtil22.LambdaFn27.O().S(l13);
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new Exception();
                                }
                            }
                            return;
                        }
                        n10 = this.m(l18);
                    }
                    try {
                        try {
                            if (!bl2) break block71;
                            if (n10 == 0) break block72;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        long l26 = 0x65BA759F6097F736L ^ l16;
                        l26 = MovementEngine.v.l() - 3000L;
                        n10 = l26 == 0L ? 0 : (l26 < 0L ? -1 : 1);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                try {
                    try {
                        if (!bl2) break block73;
                        if (n10 >= 0) break block72;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    n10 = Mc.f((long)l17).age;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            long cfr_ignored_15 = 0x3D28546E9E104B11L ^ l16;
            if (n10 > 60) {
                block75: {
                    boolean bl6;
                    block74: {
                        long cfr_ignored_17 = 0x6F4C7FE9E2C220C8L ^ l16;
                        cfr_ignored_17 = 0x151A9D01D8C85C35L ^ l16;
                        objectArray = new Object[1];
                        try {
                            try {
                                objectArray[0] = this.G(MovementEngine.v.l(), l10);
                                this.i(render2DEvent.getContext(), d, d, ItemUtil07.r(this, "flag-title", new Object[0], false, 4, l15, null), ItemUtil07.r(this, "flag-text", objectArray, false, 4, l15, null), l12);
                                long cfr_ignored_18 = 0x1063DD7A23F1A577L ^ l16;
                                bl6 = ReflectionUtil98.a(l11, 10000);
                                if (!bl2) break block74;
                                if (!bl6) break block75;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                            bl6 = Assistant.K.Z(l14);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                    }
                    try {
                        if (bl6) {
                            ReflectionUtil22.x.k().S(l13);
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                return;
            }
        }
    }

    @Flow
    private final void f(SendPacket sendPacket) {
        long l10 = N ^ 0x58EF90646B10L;
        try {
            if (sendPacket.getPacket() instanceof ChatMessageC2SPacket) {
                J.a();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void S(ReceivePacket var1Fixall) {
        block166: {
            EnumHolder135 = var2_2 = Notifier.N ^ 72162761376113L;
            Proxy = EnumHolder135 ^ 128817974947412L;
            var4_3 = (int)(Proxy >>> 48);
            var5_4 = (int)(Proxy << 16 >>> 32);
            var6_5 = (int)(Proxy << 48 >>> 48);
            var7_6 = EnumHolder135 ^ 39439640387327L;
            var9_7 = EnumHolder135 ^ 23309175909345L;
            var11_8 = EnumHolder135 ^ 138534795416892L;
            var13_9 = EnumHolder135 ^ 86936750810310L;
            ShaderManager = EnumHolder135 ^ 73037450826527L;
            var15_10 = (int)(ShaderManager >>> 32);
            var16_11 = (int)(ShaderManager << 32 >>> 48);
            var17_12 = (int)(ShaderManager << 48 >>> 48);
            var18_13 = EnumHolder135 ^ 29415667502477L;
            Internal36 = EnumHolder135 ^ 59983828487998L;
            var20_14 = (int)(Internal36 >>> 48);
            var21_15 = (int)(Internal36 << 16 >>> 32);
            var22_16 = (int)(Internal36 << 48 >>> 48);
            ReflectionUtil156 = EnumHolder135 ^ 42061152184562L;
            var23_17 = (int)(ReflectionUtil156 >>> 32);
            var24_18 = (int)(ReflectionUtil156 << 32 >>> 40);
            var25_19 = (int)(ReflectionUtil156 << 56 >>> 56);
            var26_20 = EnumHolder135 ^ 76724919061119L;
            EnumHolder136 = EnumHolder135 ^ 128138638245639L;
            var28_21 = (int)(EnumHolder136 >>> 32);
            var29_22 = (int)(EnumHolder136 << 32 >>> 48);
            var30_23 = (int)(EnumHolder136 << 48 >>> 48);
            EnumHolder137 = EnumHolder135 ^ 35763480614275L;
            var31_24 = (int)(EnumHolder137 >>> 48);
            var32_25 = (int)(EnumHolder137 << 16 >>> 48);
            var33_26 = (int)(EnumHolder137 << 32 >>> 32);
            var34_27 = EnumHolder135 ^ 9878158087111L;
            var36_28 = EnumHolder135 ^ 136096037789187L;
            var38_29 = EnumHolder135 ^ 90636131445924L;
            var40_30 = EnumHolder135 ^ 102328231559553L;
            var45_31 = true;
            try {
                block175: {
                    block211: {
                        block173: {
                            block174: {
                                block172: {
                                    block170: {
                                        block171: {
                                            block207: {
                                                block206: {
                                                    block205: {
                                                        block169: {
                                                            block168: {
                                                                block167: {
                                                                    block161: {
                                                                        block162: {
                                                                            block165: {
                                                                                block164: {
                                                                                    block163: {
                                                                                        block199: {
                                                                                            block156: {
                                                                                                block157: {
                                                                                                    block159: {
                                                                                                        block160: {
                                                                                                            block158: {
                                                                                                                block196: {
                                                                                                                    block195: {
                                                                                                                        block194: {
                                                                                                                            block193: {
                                                                                                                                block141: {
                                                                                                                                    block142: {
                                                                                                                                        block179: {
                                                                                                                                            block145: {
                                                                                                                                                block144: {
                                                                                                                                                    block143: {
                                                                                                                                                        block176: {
                                                                                                                                                            ReflectionUtil157 = var1Fixall.getPacket() instanceof EntityTrackerUpdateS2CPacket;
                                                                                                                                                            if (!var45_31) break block141;
                                                                                                                                                            if (ReflectionUtil157 == 0) break block142;
                                                                                                                                                            break block176;
                                                                                                                                                            catch (Exception RenderUtil08) {
                                                                                                                                                                throw new Exception();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            block177: {
                                                                                                                                                                if (Mc.i((char)var4_3, var5_4, (short)var6_5).getEntityById(((EntityTrackerUpdateS2CPacket)var1Fixall.getPacket()).id()) != null) break block143;
                                                                                                                                                                break block177;
                                                                                                                                                                catch (Exception ItemUtil10) {
                                                                                                                                                                    throw new Exception();
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            return;
                                                                                                                                                        }
                                                                                                                                                        catch (Exception v10) {
                                                                                                                                                            throw new Exception();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    var46_32 = v11;
                                                                                                                                                    v12 = var46_32 instanceof PlayerEntity;
                                                                                                                                                    if (!var45_31) break block144;
                                                                                                                                                    try {
                                                                                                                                                        block178: {
                                                                                                                                                            if (!v12) break block145;
                                                                                                                                                            break block178;
                                                                                                                                                            catch (Exception v13) {
                                                                                                                                                                throw new Exception();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        v12 = Intrinsics.areEqual(var46_32, Mc.f(var9_7));
                                                                                                                                                    }
                                                                                                                                                    catch (Exception v14) {
                                                                                                                                                        throw new Exception();
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                if (!v12) break block179;
                                                                                                                                            }
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                        v15 = ((EntityTrackerUpdateS2CPacket)var1Fixall.getPacket()).trackedValues();
                                                                                                                                        7209919099984793368L ^ var2_2;
                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v15, "packedItems(...)");
                                                                                                                                        var47_37 = v15;
                                                                                                                                        var48_39 = false;
                                                                                                                                        for (Object var50_46 : var47_37) {
                                                                                                                                            block146: {
                                                                                                                                                block155: {
                                                                                                                                                    block154: {
                                                                                                                                                        block191: {
                                                                                                                                                            block152: {
                                                                                                                                                                block153: {
                                                                                                                                                                    block151: {
                                                                                                                                                                        block148: {
                                                                                                                                                                            block150: {
                                                                                                                                                                                block149: {
                                                                                                                                                                                    block187: {
                                                                                                                                                                                        block186: {
                                                                                                                                                                                            block147: {
                                                                                                                                                                                                block184: {
                                                                                                                                                                                                    block183: {
                                                                                                                                                                                                        block182: {
                                                                                                                                                                                                            block181: {
                                                                                                                                                                                                                block180: {
                                                                                                                                                                                                                    var51_47 = (DataTracker.SerializedEntry)var50_46;
                                                                                                                                                                                                                    var52_48 = false;
                                                                                                                                                                                                                    if (!var45_31) break block146;
                                                                                                                                                                                                                    ReflectionUtil157 = (int)Intrinsics.areEqual(String.valueOf(var51_47.id()), "8");
                                                                                                                                                                                                                    if (!var45_31) break block141;
                                                                                                                                                                                                                    break block180;
                                                                                                                                                                                                                    catch (Exception v16) {
                                                                                                                                                                                                                        throw new Exception();
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                                if (ReflectionUtil157 == 0) break block146;
                                                                                                                                                                                                                break block181;
                                                                                                                                                                                                                catch (Exception v17) {
                                                                                                                                                                                                                    throw new Exception();
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                            v18 = Intrinsics.areEqual(var51_47.value().toString(), "1");
                                                                                                                                                                                                            if (!var45_31) break block147;
                                                                                                                                                                                                            break block182;
                                                                                                                                                                                                            catch (Exception v19) {
                                                                                                                                                                                                                throw new Exception();
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                        if (v18) ** GOTO lbl158
                                                                                                                                                                                                        break block183;
                                                                                                                                                                                                        catch (Exception v20) {
                                                                                                                                                                                                            throw new Exception();
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                    v21 /* !! */  = var51_47.value().toString();
                                                                                                                                                                                                    if (!var45_31) break block148;
                                                                                                                                                                                                    break block184;
                                                                                                                                                                                                    catch (Exception v22) {
                                                                                                                                                                                                        throw new Exception();
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                try {
                                                                                                                                                                                                    block185: {
                                                                                                                                                                                                        if (!Intrinsics.areEqual(v21 /* !! */ , "3")) ** GOTO lbl239
                                                                                                                                                                                                        break block185;
                                                                                                                                                                                                        catch (Exception v23) {
                                                                                                                                                                                                            throw new Exception();
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                    v18 = Intrinsics.areEqual(var51_47.value().toString(), "3");
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (Exception v24) {
                                                                                                                                                                                                    throw new Exception();
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            var53_49 = v18;
                                                                                                                                                                                            try {
                                                                                                                                                                                                v25 = (PlayerEntity)var46_32;
                                                                                                                                                                                                v26 = var53_49 != false ? Hand.OFF_HAND : Hand.MAIN_HAND;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (Exception v27) {
                                                                                                                                                                                                throw new Exception();
                                                                                                                                                                                            }
                                                                                                                                                                                            7533239568846579574L ^ var2_2;
                                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(v25.getStackInHand(v26), "getItemInHand(...)");
                                                                                                                                                                                            if (!var45_31) break block146;
                                                                                                                                                                                            if (var54_51 /* !! */  == null) break block146;
                                                                                                                                                                                            break block186;
                                                                                                                                                                                            catch (Exception v28) {
                                                                                                                                                                                                throw new Exception();
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        v29 = var54_51 /* !! */ .getComponents().contains(DataComponentTypes.FOOD);
                                                                                                                                                                                        if (!var45_31) break block149;
                                                                                                                                                                                        break block187;
                                                                                                                                                                                        catch (Exception v30) {
                                                                                                                                                                                            throw new Exception();
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        block188: {
                                                                                                                                                                                            if (v29) break block150;
                                                                                                                                                                                            break block188;
                                                                                                                                                                                            catch (Exception v31) {
                                                                                                                                                                                                throw new Exception();
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        v29 = var54_51 /* !! */ .getComponents().contains(DataComponentTypes.POTION_CONTENTS);
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (Exception v32) {
                                                                                                                                                                                        throw new Exception();
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                                if (!v29) break block146;
                                                                                                                                                                            }
                                                                                                                                                                            var55_52 = (Object[])Notifier.w;
                                                                                                                                                                            v33 = ((PlayerEntity)var46_32).getName();
                                                                                                                                                                            8089681231257036824L ^ var2_2;
                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(v33, "getName(...)");
                                                                                                                                                                            var56_53 = ReflectionUtil162.V(var38_29, v33);
                                                                                                                                                                            v34 = var54_51 /* !! */ .copy().getName();
                                                                                                                                                                            380796937218437726L ^ var2_2;
                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(v34, "getHoverName(...)");
                                                                                                                                                                            v35 = ReflectionUtil162.V(var38_29, v34);
                                                                                                                                                                            3868677168486846798L ^ var2_2;
                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(var54_51 /* !! */ .copy(), "copy(...)");
                                                                                                                                                                            var42_44 = Mc.Z();
                                                                                                                                                                            var57_55 = new ItemUtil09(v35, var40_30, var44_45, var42_44);
                                                                                                                                                                            try {
                                                                                                                                                                                var55_52.put(var56_53, var57_55);
                                                                                                                                                                                if (var45_31) break block146;
lbl239:
                                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                                v36 = ((PlayerEntity)var46_32).getName();
                                                                                                                                                                                1152487486934857512L ^ var2_2;
                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(v36, "getName(...)");
                                                                                                                                                                                v21 /* !! */  = Notifier.w.remove(ReflectionUtil162.V(var38_29, v36));
                                                                                                                                                                            }
                                                                                                                                                                            catch (Exception v37) {
                                                                                                                                                                                throw new Exception();
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            if ((ItemUtil09)v21 /* !! */  == null) {
                                                                                                                                                                                return;
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        catch (Exception v38) {
                                                                                                                                                                            throw new Exception();
                                                                                                                                                                        }
                                                                                                                                                                        var53_50 = v39;
                                                                                                                                                                        853739592734069470L ^ var2_2;
                                                                                                                                                                        if (Mc.Z() - var53_50.m() < 1000L) break block155;
                                                                                                                                                                        v40 = Notifier.O;
                                                                                                                                                                        8518226491688331622L ^ var2_2;
                                                                                                                                                                        var55_52 = new Object[WatermarkWidget];
                                                                                                                                                                        v41 = ((PlayerEntity)var46_32).getName();
                                                                                                                                                                        1152487486934857512L ^ var2_2;
                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v41, "getName(...)");
                                                                                                                                                                        var55_52[0] = ReflectionUtil162.V(var38_29, v41);
                                                                                                                                                                        var55_52[1] = var53_50.M();
                                                                                                                                                                        var54_51 /* !! */  = ItemUtil07.r(v40, "used", (Object[])var55_52, false, 4, var7_6, null);
                                                                                                                                                                        v42 = Notifier.O.U((char)var31_24, (short)var32_25, var33_26);
                                                                                                                                                                        v43 = su.catlean.EnumHolder114.NOTIFICATION;
                                                                                                                                                                        if (!var45_31) break block151;
                                                                                                                                                                        try {
                                                                                                                                                                            block189: {
                                                                                                                                                                                if (v42 == v43) ** GOTO lbl308
                                                                                                                                                                                break block189;
                                                                                                                                                                                catch (Exception v44) {
                                                                                                                                                                                    throw new Exception();
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            v42 = Notifier.O.U((char)var31_24, (short)var32_25, var33_26);
                                                                                                                                                                            v43 = su.catlean.EnumHolder114.BOTH;
                                                                                                                                                                        }
                                                                                                                                                                        catch (Exception v45) {
                                                                                                                                                                            throw new Exception();
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    if (!var45_31) break block152;
                                                                                                                                                                    try {
                                                                                                                                                                        block190: {
                                                                                                                                                                            if (v42 != v43) break block153;
                                                                                                                                                                            break block190;
                                                                                                                                                                            catch (Exception v46) {
                                                                                                                                                                                throw new Exception();
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        Notifications.e.R("", var13_9, (String)var54_51 /* !! */ , 5, EnumHolder137.INFO, var53_50.F());
                                                                                                                                                                    }
                                                                                                                                                                    catch (Exception v47) {
                                                                                                                                                                        throw new Exception();
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    v48 = Notifier.O;
                                                                                                                                                                    if (!var45_31) break block154;
                                                                                                                                                                    v42 = v48.U((char)var31_24, (short)var32_25, var33_26);
                                                                                                                                                                    v43 = su.catlean.EnumHolder114.CHAT;
                                                                                                                                                                }
                                                                                                                                                                catch (Exception v49) {
                                                                                                                                                                    throw new Exception();
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            if (v42 == v43) ** GOTO lbl345
                                                                                                                                                            v48 = Notifier.O;
                                                                                                                                                            if (!var45_31) break block154;
                                                                                                                                                            break block191;
                                                                                                                                                            catch (Exception v50) {
                                                                                                                                                                throw new Exception();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            block192: {
                                                                                                                                                                if (super.U((char)var31_24, (short)var32_25, var33_26) != su.catlean.EnumHolder114.BOTH) break block155;
                                                                                                                                                                break block192;
                                                                                                                                                                catch (Exception v51) {
                                                                                                                                                                    throw new Exception();
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            v48 = Notifier.O;
                                                                                                                                                        }
                                                                                                                                                        catch (Exception v52) {
                                                                                                                                                            throw new Exception();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    ItemUtil07.F(v48, var28_21, var29_22, (String)var54_51 /* !! */ , false, WatermarkWidget, null, var30_23);
                                                                                                                                                }
                                                                                                                                                v53 = Mc.i((char)var4_3, var5_4, (short)var6_5).getPlayers();
                                                                                                                                                7709369373076262240L ^ var2_2;
                                                                                                                                                Intrinsics.checkNotNullExpressionValue(v53, "players(...)");
                                                                                                                                                var55_52 = v53;
                                                                                                                                                var56_54 = false;
                                                                                                                                                var57_55 = var55_52;
                                                                                                                                                1144109001090452685L ^ var2_2;
                                                                                                                                                var58_56 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var55_52, 10));
                                                                                                                                                var59_57 = false;
                                                                                                                                                var60_58 = var57_55.iterator();
                                                                                                                                                while (var60_58.hasNext()) {
                                                                                                                                                    var61_59 = var60_58.next();
                                                                                                                                                    var62_60 = (AbstractClientPlayerEntity)var61_59;
                                                                                                                                                    var63_61 = var58_56;
                                                                                                                                                    var64_62 = false;
                                                                                                                                                    try {
                                                                                                                                                        v54 = var62_60.getName();
                                                                                                                                                        1152487486934857512L ^ var2_2;
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v54, "getName(...)");
                                                                                                                                                        var63_61.add(ReflectionUtil162.V(var38_29, v54));
                                                                                                                                                        if (var45_31) {
                                                                                                                                                            if (var45_31) continue;
                                                                                                                                                            break;
                                                                                                                                                        }
                                                                                                                                                        break block146;
                                                                                                                                                    }
                                                                                                                                                    catch (Exception v55) {
                                                                                                                                                        throw new Exception();
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                var54_51 /* !! */  = (List)var58_56;
                                                                                                                                                Notifier.w.entrySet().removeIf((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, D(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1<Map.Entry, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, M(java.util.List java.util.Map$Entry ), (Ljava/util/Map$Entry;)Ljava/lang/Boolean;)((List)var54_51 /* !! */ )));
                                                                                                                                            }
                                                                                                                                            if (var45_31) continue;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    ReflectionUtil157 = var1Fixall.getPacket() instanceof WorldEventS2CPacket;
                                                                                                                                }
                                                                                                                                if (!var45_31) break block156;
                                                                                                                                if (ReflectionUtil157 == 0) break block157;
                                                                                                                                break block193;
                                                                                                                                catch (Exception v56) {
                                                                                                                                    throw new Exception();
                                                                                                                                }
                                                                                                                            }
                                                                                                                            v57 = ((WorldEventS2CPacket)var1Fixall.getPacket()).getEventId();
                                                                                                                            if (!var45_31) break block158;
                                                                                                                            break block194;
                                                                                                                            catch (Exception v58) {
                                                                                                                                throw new Exception();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        1605149544787602110L ^ var2_2;
                                                                                                                        if (v57 == 2007) ** GOTO lbl452
                                                                                                                        break block195;
                                                                                                                        catch (Exception v59) {
                                                                                                                            throw new Exception();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    ReflectionUtil157 = ((WorldEventS2CPacket)var1Fixall.getPacket()).getEventId();
                                                                                                                    if (!var45_31) break block156;
                                                                                                                    break block196;
                                                                                                                    catch (Exception v60) {
                                                                                                                        throw new Exception();
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    block197: {
                                                                                                                        610492269238225796L ^ var2_2;
                                                                                                                        if (ReflectionUtil157 != 2002) break block157;
                                                                                                                        break block197;
                                                                                                                        catch (Exception v61) {
                                                                                                                            throw new Exception();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v57 = ((WorldEventS2CPacket)var1Fixall.getPacket()).getData();
                                                                                                                }
                                                                                                                catch (Exception v62) {
                                                                                                                    throw new Exception();
                                                                                                                }
                                                                                                            }
                                                                                                            var46_33 = v57;
                                                                                                            6650743975850552783L ^ var2_2;
                                                                                                            8567489870088211740L ^ var2_2;
                                                                                                            var47_38 = (float)(var46_33 >> 16 & 255) / 255.0f;
                                                                                                            7649970258007644079L ^ var2_2;
                                                                                                            5351071431292382366L ^ var2_2;
                                                                                                            var48_40 = (float)(var46_33 >> 8 & 255) / 255.0f;
                                                                                                            5351071431292382366L ^ var2_2;
                                                                                                            var49_43 = (float)(var46_33 >> 0 & 255) / 255.0f;
                                                                                                            var50_46 = new Color(var47_38, var48_40, var49_43);
                                                                                                            v63 = var50_46.getRGB();
                                                                                                            if (!var45_31) break block159;
                                                                                                            try {
                                                                                                                block198: {
                                                                                                                    7974081767267894508L ^ var2_2;
                                                                                                                    if (v63 != -13083194) break block160;
                                                                                                                    break block198;
                                                                                                                    catch (Exception v64) {
                                                                                                                        throw new Exception();
                                                                                                                    }
                                                                                                                }
                                                                                                                return;
                                                                                                            }
                                                                                                            catch (Exception v65) {
                                                                                                                throw new Exception();
                                                                                                            }
                                                                                                        }
                                                                                                        v63 = var50_46.getRGB();
                                                                                                    }
                                                                                                    Notifier.f = v63;
                                                                                                }
                                                                                                try {
                                                                                                    v66 = this;
                                                                                                    if (!var45_31) break block161;
                                                                                                    ReflectionUtil157 = v66.u(var34_27);
                                                                                                }
                                                                                                catch (Exception v67) {
                                                                                                    throw new Exception();
                                                                                                }
                                                                                            }
                                                                                            if (ReflectionUtil157 == 0) break block162;
                                                                                            v68 = var1Fixall.getPacket() instanceof GameMessageS2CPacket;
                                                                                            if (!var45_31) break block163;
                                                                                            break block199;
                                                                                            catch (Exception v69) {
                                                                                                throw new Exception();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            block200: {
                                                                                                if (!v68) break block162;
                                                                                                break block200;
                                                                                                catch (Exception v70) {
                                                                                                    throw new Exception();
                                                                                                }
                                                                                            }
                                                                                            3111065069785852751L ^ var2_2;
                                                                                            v68 = Notifier.J.C(500, var36_28);
                                                                                        }
                                                                                        catch (Exception v71) {
                                                                                            throw new Exception();
                                                                                        }
                                                                                    }
                                                                                    if (!v68) break block162;
                                                                                    var46_34 = var1Fixall.getPacket();
                                                                                    v72 = ((GameMessageS2CPacket)var46_34).content.getString();
                                                                                    6160176389898854948L ^ var2_2;
                                                                                    Intrinsics.checkNotNullExpressionValue(v72, "getString(...)");
                                                                                    v73 = v72;
                                                                                    v74 = Mc.f(var9_7).getGameProfile().name();
                                                                                    4333499656853944143L ^ var2_2;
                                                                                    Intrinsics.checkNotNullExpressionValue(v74, "name(...)");
                                                                                    v75 = StringsKt.contains$default(v73, v74, false, WatermarkWidget, null);
                                                                                    if (!var45_31) break block164;
                                                                                    try {
                                                                                        block201: {
                                                                                            if (!v75) break block162;
                                                                                            break block201;
                                                                                            catch (Exception v76) {
                                                                                                throw new Exception();
                                                                                            }
                                                                                        }
                                                                                        5727381643793792384L ^ var2_2;
                                                                                        6650743975850552783L ^ var2_2;
                                                                                        Notifications.m(Notifications.e, var23_17, this.g(), var24_18, ItemUtil07.r(this, "mention", new Object[0], false, 4, var7_6, null), 3, EnumHolder137.WARNING, null, 16, null, (byte)var25_19);
                                                                                        775692722722561397L ^ var2_2;
                                                                                        v75 = Notifier.I.a(var26_20, 2500);
                                                                                    }
                                                                                    catch (Exception v77) {
                                                                                        throw new Exception();
                                                                                    }
                                                                                }
                                                                                if (!var45_31) break block165;
                                                                                try {
                                                                                    block202: {
                                                                                        if (!v75) break block162;
                                                                                        break block202;
                                                                                        catch (Exception v78) {
                                                                                            throw new Exception();
                                                                                        }
                                                                                    }
                                                                                    v75 = Assistant.K.Z(var11_8);
                                                                                }
                                                                                catch (Exception v79) {
                                                                                    throw new Exception();
                                                                                }
                                                                            }
                                                                            try {
                                                                                if (v75) {
                                                                                    ReflectionUtil22.x.A().S(var18_13);
                                                                                }
                                                                            }
                                                                            catch (Exception v80) {
                                                                                throw new Exception();
                                                                            }
                                                                        }
                                                                        v66 = this;
                                                                    }
                                                                    try {
                                                                        if (v66.T((char)var20_14, var21_15, var22_16) == su.catlean.EnumHolder114.OFF || !(var1Fixall.getPacket() instanceof ItemPickupAnimationS2CPacket)) break block166;
                                                                    }
                                                                    catch (Exception v81) {
                                                                        throw new Exception();
                                                                    }
                                                                    var46_35 = Mc.i((char)var4_3, var5_4, (short)var6_5).getEntityById(((ItemPickupAnimationS2CPacket)var1Fixall.getPacket()).getEntityId());
                                                                    var47_37 = Mc.i((char)var4_3, var5_4, (short)var6_5).getEntityById(((ItemPickupAnimationS2CPacket)var1Fixall.getPacket()).getCollectorEntityId());
                                                                    v82 /* !! */  = var46_35;
                                                                    if (!var45_31) break block167;
                                                                    try {
                                                                        block203: {
                                                                            if (!(v82 /* !! */  instanceof ItemEntity)) break block166;
                                                                            break block203;
                                                                            catch (Exception v83) {
                                                                                throw new Exception();
                                                                            }
                                                                        }
                                                                        v82 /* !! */  = var47_37;
                                                                    }
                                                                    catch (Exception v84) {
                                                                        throw new Exception();
                                                                    }
                                                                }
                                                                try {
                                                                    if (!var45_31) break block168;
                                                                    if (v82 /* !! */  == null) break block166;
                                                                }
                                                                catch (Exception v85) {
                                                                    throw new Exception();
                                                                }
                                                                v82 /* !! */  = var46_35;
                                                            }
                                                            v86 = ((ItemEntity)v82 /* !! */ ).getStack().copy();
                                                            5661635514714758591L ^ var2_2;
                                                            Intrinsics.checkNotNullExpressionValue(v86, "copy(...)");
                                                            var48_41 = v86;
                                                            v87 = var48_41.isEmpty();
                                                            if (!var45_31) break block169;
                                                            try {
                                                                block204: {
                                                                    if (v87 != 0) break block166;
                                                                    break block204;
                                                                    catch (Exception v88) {
                                                                        throw new Exception();
                                                                    }
                                                                }
                                                                v87 = (int)this.S(var15_10, var16_11, (short)var17_12);
                                                            }
                                                            catch (Exception v89) {
                                                                throw new Exception();
                                                            }
                                                        }
                                                        if (!var45_31) break block170;
                                                        if (v87 == 0) break block171;
                                                        break block205;
                                                        catch (Exception v90) {
                                                            throw new Exception();
                                                        }
                                                    }
                                                    v91 = var48_41.getName().getString();
                                                    6160176389898854948L ^ var2_2;
                                                    Intrinsics.checkNotNullExpressionValue(v91, "getString(...)");
                                                    v92 = v91.toLowerCase(Locale.ROOT);
                                                    6110035051127883044L ^ var2_2;
                                                    Intrinsics.checkNotNullExpressionValue(v92, "toLowerCase(...)");
                                                    7939609841939434567L ^ var2_2;
                                                    v87 = (int)StringsKt.contains$default((CharSequence)v92, "\u043a\u0440\u0443\u0448", false, WatermarkWidget, null);
                                                    if (!var45_31) break block170;
                                                    break block206;
                                                    catch (Exception v93) {
                                                        throw new Exception();
                                                    }
                                                }
                                                if (v87 != 0) break block171;
                                                break block207;
                                                catch (Exception v94) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                block208: {
                                                    v95 = var48_41.getName().getString();
                                                    6160176389898854948L ^ var2_2;
                                                    Intrinsics.checkNotNullExpressionValue(v95, "getString(...)");
                                                    v87 = (int)StringsKt.contains$default((CharSequence)v95, "\u2605", false, WatermarkWidget, null);
                                                    if (!var45_31) break block170;
                                                    break block208;
                                                    catch (Exception v96) {
                                                        throw new Exception();
                                                    }
                                                }
                                                if (v87 != 0) break block171;
                                            }
                                            catch (Exception v97) {
                                                throw new Exception();
                                            }
                                            return;
                                        }
                                        v87 = var47_37.getId();
                                    }
                                    if (v87 == Mc.f(var9_7).getId()) {
                                        v98 = this;
                                        304308376022994882L ^ var2_2;
                                        var50_46 = new Object[WatermarkWidget];
                                        v99 = var48_41.getName();
                                        8710779027706396766L ^ var2_2;
                                        Intrinsics.checkNotNullExpressionValue(v99, "getHoverName(...)");
                                        var50_46[0] = ReflectionUtil162.V(var38_29, v99);
                                        var50_46[1] = var48_41.getCount();
                                        v100 = ItemUtil07.r(v98, "collect", (Object[])var50_46, false, 4, var7_6, null);
                                    } else {
                                        v101 = this;
                                        5747942227742461575L ^ var2_2;
                                        var50_46 = new Object[3];
                                        v102 = var47_37.getName();
                                        1152487486934857512L ^ var2_2;
                                        Intrinsics.checkNotNullExpressionValue(v102, "getName(...)");
                                        var50_46[0] = ReflectionUtil162.V(var38_29, v102);
                                        v103 = var48_41.getName();
                                        8710779027706396766L ^ var2_2;
                                        Intrinsics.checkNotNullExpressionValue(v103, "getHoverName(...)");
                                        var50_46[1] = ReflectionUtil162.V(var38_29, v103);
                                        var50_46[WatermarkWidget] = var48_41.getCount();
                                        v100 = ItemUtil07.r(v101, "collector", (Object[])var50_46, false, 4, var7_6, null);
                                    }
                                    var49_42 = v100;
                                    v104 = this.T((char)var20_14, var21_15, var22_16);
                                    v105 = su.catlean.EnumHolder114.NOTIFICATION;
                                    if (!var45_31) break block172;
                                    try {
                                        block209: {
                                            if (v104 == v105) ** GOTO lbl804
                                            break block209;
                                            catch (Exception v106) {
                                                throw new Exception();
                                            }
                                        }
                                        v104 = this.T((char)var20_14, var21_15, var22_16);
                                        v105 = su.catlean.EnumHolder114.BOTH;
                                    }
                                    catch (Exception v107) {
                                        throw new Exception();
                                    }
                                }
                                if (!var45_31) break block173;
                                try {
                                    block210: {
                                        if (v104 != v105) break block174;
                                        break block210;
                                        catch (Exception v108) {
                                            throw new Exception();
                                        }
                                    }
                                    Notifications.e.R("", var13_9, var49_42, 5, EnumHolder137.INFO, var48_41);
                                }
                                catch (Exception v109) {
                                    throw new Exception();
                                }
                            }
                            try {
                                v110 = this;
                                if (!var45_31) break block175;
                                v104 = v110.T((char)var20_14, var21_15, var22_16);
                                v105 = su.catlean.EnumHolder114.CHAT;
                            }
                            catch (Exception v111) {
                                throw new Exception();
                            }
                        }
                        if (v104 == v105) ** GOTO lbl841
                        v110 = this;
                        if (!var45_31) break block175;
                        break block211;
                        catch (Exception v112) {
                            throw new Exception();
                        }
                    }
                    try {
                        block212: {
                            if (super.T((char)var20_14, var21_15, var22_16) != su.catlean.EnumHolder114.BOTH) break block166;
                            break block212;
                            catch (Exception v113) {
                                throw new Exception();
                            }
                        }
                        v110 = this;
                    }
                    catch (Exception v114) {
                        throw new Exception();
                    }
                }
                ItemUtil07.F(v110, var28_21, var29_22, var49_42, false, WatermarkWidget, null, var30_23);
            }
            catch (Exception var46_36) {
                var46_36.printStackTrace();
            }
        }
    }

    @Flow
    private final void M(EntitySpawn entitySpawn) {
        block21: {
            boolean bl2;
            boolean bl3;
            long l10;
            int n10;
            int n11;
            int n12;
            long l11;
            long l12;
            long l13;
            long l14;
            long l15;
            block22: {
                block20: {
                    long l16 = l15 = N ^ 0x381F7812074BL;
                    l14 = l16 ^ 0x5A600A1158C5L;
                    l13 = l16 ^ 0x6C8DDCF66DDBL;
                    long l17 = l16 ^ 0x957C8B8EBFFL;
                    l12 = l16 ^ 0x441EE951306L;
                    l11 = l16 ^ 0x3C79225BCC45L;
                    long l18 = l16 ^ 0xD3451D3B93DL;
                    n12 = (int)(l18 >>> 32);
                    n11 = (int)(l18 << 32 >>> 48);
                    n10 = (int)(l18 << 48 >>> 48);
                    l10 = l16 ^ 0x637E15B98BB7L;
                    bl3 = false;
                    try {
                        try {
                            bl2 = this.x(l17);
                            if (bl3) break block20;
                            if (!bl2) break block21;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        bl2 = entitySpawn.getEntity() instanceof PlayerEntity;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                try {
                    try {
                        if (bl3) break block22;
                        if (!bl2) break block21;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    bl2 = Intrinsics.areEqual(entitySpawn.getEntity(), Mc.f(l13));
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            if (!bl2) {
                int n13;
                block24: {
                    block23: {
                        ModuleBase k92 = this;
                        ModuleBase k93 = this;
                        long cfr_ignored_0 = 0x66539BE9061072DAL ^ l15;
                        Object[] objectArray = new Object[1];
                        try {
                            try {
                                long cfr_ignoredFixall = 0x6F095FDC3C318455L ^ l15;
                                Intrinsics.checkNotNullExpressionValue(entitySpawn.getEntity().getName().getString(), "getString(...)");
                                ItemUtil07.F(k92, n12, n11, ItemUtil07.r(k93, "range-enter", objectArray, false, 4, l14, null), false, WatermarkWidget, null, n10);
                                long cfr_ignored_2 = 0x4AAC3B85CB7B1CCFL ^ l15;
                                n13 = LambdaFn27.a(l11, 2000);
                                if (bl3) break block23;
                                if (n13 == 0) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new Exception();
                            }
                            n13 = Mc.f((long)l13).age;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                    }
                    try {
                        try {
                            if (bl3) break block24;
                            long cfr_ignored_3 = 0x3CF16B3C06246E76L ^ l15;
                            if (n13 <= 20) break block21;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        n13 = Assistant.K.Z(l12) ? 1 : 0;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                try {
                    if (n13 != 0) {
                        ReflectionUtil22.x.m().S(l10);
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void s(EntityRemove var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [30[TRYBLOCK]], but top level block is 45[SWITCH]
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

    @Flow
    private final void y(PlayerEntityDeathEvent playerEntityDeathEvent) {
        block5: {
            ModuleBase k92;
            int n10;
            int n11;
            int n12;
            long l10;
            long l11;
            block4: {
                long l12 = l11 = N ^ 0x2417C1B61492L;
                l10 = l12 ^ 0x4668B3B54B1CL;
                long l13 = l12 ^ 0x3574F85F421DL;
                long l14 = l12 ^ 0x113CE877AAE4L;
                n12 = (int)(l14 >>> 32);
                n11 = (int)(l14 << 32 >>> 48);
                n10 = (int)(l14 << 48 >>> 48);
                boolean bl2 = false;
                try {
                    try {
                        k92 = this;
                        if (bl2) break block4;
                        if (!k92.P(l13)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    k92 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            PlayerEntity playerEntity = playerEntityDeathEvent.getPlayer();
            Intrinsics.checkNotNull(playerEntity);
            long cfr_ignored_0 = 0x64C7503C6EED075L ^ l11;
            Object[] objectArray = new Object[]{playerEntityDeathEvent.getTotemsPopped()};
            ItemUtil07.F(k92, n12, n11, playerEntity.getName().getString() + " " + ItemUtil07.r(this, "death", objectArray, false, 4, l10, null), false, WatermarkWidget, null, n10);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void Z(PlayerUpdateEvent var1Fixall) {
        block70: {
            block73: {
                block72: {
                    block71: {
                        block61: {
                            block59: {
                                block60: {
                                    EnumHolder135 = var2_2 = Notifier.N ^ 108574038560602L;
                                    var4_3 = EnumHolder135 ^ 99305838073325L;
                                    var6_4 = EnumHolder135 ^ 825422467284L;
                                    var8_5 = EnumHolder135 ^ 109719856578439L;
                                    var10_6 = EnumHolder135 ^ 59571093923274L;
                                    Proxy = EnumHolder135 ^ 22812502332697L;
                                    var12_7 = (int)(Proxy >>> 48);
                                    var13_8 = (int)(Proxy << 16 >>> 48);
                                    var14_9 = (int)(Proxy << 32 >>> 32);
                                    var15_10 = EnumHolder135 ^ 90228436957582L;
                                    var17_11 = EnumHolder135 ^ 63626462069670L;
                                    var19_12 = EnumHolder135 ^ 110431644753590L;
                                    var21_13 = EnumHolder135 ^ 90344851999249L;
                                    var23_14 = EnumHolder135 ^ 11044246189414L;
                                    ShaderManager = EnumHolder135 ^ 5909049435865L;
                                    var25_15 = (int)(ShaderManager >>> 32);
                                    var26_16 = (int)(ShaderManager << 32 >>> 40);
                                    var27_17 = (int)(ShaderManager << 56 >>> 56);
                                    var28_18 = EnumHolder135 ^ 113082316211284L;
                                    Internal36 = EnumHolder135 ^ 96295125627180L;
                                    var30_19 = (int)(Internal36 >>> 32);
                                    var31_20 = (int)(Internal36 << 32 >>> 48);
                                    var32_21 = (int)(Internal36 << 48 >>> 48);
                                    var33_22 = EnumHolder135 ^ 73489824204360L;
                                    var35_23 = false;
                                    try {
                                        ReflectionUtil156 = this;
                                        if (var35_23) break block59;
                                        if (!ReflectionUtil156.e(var4_3)) break block60;
                                    }
                                    catch (Exception EnumHolder136) {
                                        throw new Exception();
                                    }
                                    for (WorldChunk var37_25 : EntityUtil28.o.U(var8_5)) {
                                        block68: {
                                            block69: {
                                                block84: {
                                                    block83: {
                                                        block67: {
                                                            block66: {
                                                                block63: {
                                                                    block62: {
                                                                        EnumHolder137 = Notifier.r;
                                                                        if (var35_23) break block61;
                                                                        try {
                                                                            block81: {
                                                                                if (var35_23) break block62;
                                                                                break block81;
                                                                                catch (Exception ReflectionUtil157) {
                                                                                    throw new Exception();
                                                                                }
                                                                            }
                                                                            if (EnumHolder137.contains(var37_25)) continue;
                                                                        }
                                                                        catch (Exception RenderUtil08) {
                                                                            throw new Exception();
                                                                        }
                                                                        ItemUtil10 = var37_25.getBlockEntities().values().stream().toList();
                                                                    }
                                                                    var38_27 = ItemUtil10;
                                                                    var39_28 = 0;
                                                                    var40_30 = 0;
                                                                    var41_33 = var38_27.iterator();
                                                                    block51: while (true) {
                                                                        v10 = var41_33.hasNext();
                                                                        while (v10) {
                                                                            block64: {
                                                                                block65: {
                                                                                    var42_36 /* !! */  = (BlockEntity)var41_33.next();
                                                                                    v11 = var42_36 /* !! */  instanceof ChestBlockEntity;
                                                                                    if (var35_23) break block63;
                                                                                    try {
                                                                                        block82: {
                                                                                            if (var35_23) break block64;
                                                                                            break block82;
                                                                                            catch (Exception v12) {
                                                                                                throw new Exception();
                                                                                            }
                                                                                        }
                                                                                        if (v11 == 0) break block65;
                                                                                    }
                                                                                    catch (Exception v13) {
                                                                                        throw new Exception();
                                                                                    }
                                                                                    ++var39_28;
                                                                                }
                                                                                v10 = var42_36 /* !! */  instanceof ShulkerBoxBlockEntity;
                                                                            }
                                                                            if (var35_23) continue;
                                                                            if (!v10) continue block51;
                                                                            ++var40_30;
                                                                            if (var35_23) break block51;
                                                                            continue block51;
                                                                        }
                                                                        break;
                                                                    }
                                                                    v11 = var39_28;
                                                                }
                                                                try {
                                                                    v14 = this.C(var15_10);
                                                                    if (var35_23) break block66;
                                                                    if (v11 < v14) continue;
                                                                }
                                                                catch (Exception v15) {
                                                                    throw new Exception();
                                                                }
                                                                v11 = var40_30;
                                                                v14 = this.k(var33_22);
                                                            }
                                                            try {
                                                                if (var35_23) break block67;
                                                                if (v11 < v14) continue;
                                                            }
                                                            catch (Exception v16) {
                                                                throw new Exception();
                                                            }
                                                            Notifier.r.add(var37_25);
                                                            v11 = var37_25.getPos().getCenterX();
                                                            v14 = var37_25.getPos().getCenterZ();
                                                        }
                                                        var47_39 = var40_30;
                                                        var48_40 = var39_28;
                                                        var49_41 = v14;
                                                        var50_42 = v11;
                                                        6176165025434229979L ^ var2_2;
                                                        4610548826838563369L ^ var2_2;
                                                        7299770502481395089L ^ var2_2;
                                                        2308068588595767070L ^ var2_2;
                                                        var41_33 = "Stash: X: " + var50_42 + " Z: " + var49_41 + " Chests: " + var48_40 + " Shulkers: " + var47_39;
                                                        try {
                                                            3943427010102385194L ^ var2_2;
                                                            6650712148360438756L ^ var2_2;
                                                            Notifications.m(Notifications.e, var25_15, "Stash Logger", var26_16, (String)var41_33, 5, EnumHolder137.SUCCESS, null, 16, null, (byte)var27_17);
                                                            ItemUtil07.F(this, var30_19, var31_20, (String)var41_33, false, WatermarkWidget, null, var32_21);
                                                            3757479568042991634L ^ var2_2;
                                                            if (Notifier.L.a(var28_18, 5000)) {
                                                                ReflectionUtil22.x.W().S(var17_11);
                                                            }
                                                        }
                                                        catch (Exception v17) {
                                                            throw new Exception();
                                                        }
                                                        8445576319374189905L ^ var2_2;
                                                        var42_36 /* !! */  = "unknown_server";
                                                        if (var35_23) ** GOTO lbl222
                                                        v18 = Mc.H((short)var12_7, (short)var13_8, var14_9).getNetworkHandler();
                                                        Intrinsics.checkNotNull(v18);
                                                        if (v18.getServerInfo() == null) break block68;
                                                        break block83;
                                                        catch (Exception v19) {
                                                            throw new Exception();
                                                        }
                                                    }
                                                    v20 = Mc.H((short)var12_7, (short)var13_8, var14_9).getNetworkHandler();
                                                    Intrinsics.checkNotNull(v20);
                                                    v21 = v20.getServerInfo();
                                                    Intrinsics.checkNotNull(v21);
                                                    v22 = v21.address;
                                                    if (var35_23) break block69;
                                                    break block84;
                                                    catch (Exception v23) {
                                                        throw new Exception();
                                                    }
                                                }
                                                try {
                                                    block85: {
                                                        if (v22 == null) break block68;
                                                        break block85;
                                                        catch (Exception v24) {
                                                            throw new Exception();
                                                        }
                                                    }
                                                    v25 = Mc.H((short)var12_7, (short)var13_8, var14_9).getNetworkHandler();
                                                    Intrinsics.checkNotNull(v25);
                                                    v26 = v25.getServerInfo();
                                                    Intrinsics.checkNotNull(v26);
                                                    v27 = v26.address;
                                                    7940818014829478613L ^ var2_2;
                                                    Intrinsics.checkNotNullExpressionValue(v27, "ip");
                                                    7488233156959220904L ^ var2_2;
                                                    7642151979197101292L ^ var2_2;
                                                    v22 = StringsKt.replace$default(v27, ':', '_', false, 4, null);
                                                }
                                                catch (Exception v28) {
                                                    throw new Exception();
                                                }
                                            }
                                            var42_36 /* !! */  = v22;
                                        }
                                        try {
lbl222:
                                            // WatermarkWidget sources

                                            8928407043497754098L ^ var2_2;
                                            var43_37 = new BufferedWriter(new FileWriter(new File(ReflectionUtil87.a(), (String)var42_36 /* !! */  + ".txt"), true));
                                            var43_37.append("\n" + (String)var41_33);
                                            var43_37.close();
                                        }
                                        catch (Exception var43_38) {
                                            if (!var35_23) continue;
                                        }
                                    }
                                }
                                ReflectionUtil156 = this;
                            }
                            try {
                                if (ReflectionUtil156.R(var19_12) == su.catlean.EnumHolder114.OFF) break block70;
                                EnumHolder137 = Notifier.c;
                            }
                            catch (Exception v29) {
                                throw new Exception();
                            }
                        }
                        var36_24 = EnumHolder137;
                        var37_26 = false;
                        var38_27 = var36_24;
                        1144074893316375270L ^ var2_2;
                        var39_29 /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var36_24, 10));
                        var40_30 = 0;
                        var41_33 = var38_27.iterator();
                        while (var41_33.hasNext()) {
                            var42_36 /* !! */  = var41_33.next();
                            var43_37 = (StatusEffectInstance)var42_36 /* !! */ ;
                            var45_44 /* !! */  = var39_29 /* !! */ ;
                            var44_43 = false;
                            try {
                                var45_44 /* !! */ .add(var43_37.getTranslationKey());
                                if (!var35_23) {
                                    if (!var35_23) continue;
                                    break;
                                }
                                break block71;
                            }
                            catch (Exception v30) {
                                throw new Exception();
                            }
                        }
                        v31 = (List)var39_29 /* !! */ ;
                        v32 = Mc.f(var10_6).getStatusEffects();
                        1109437239255811028L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(v32, "getActiveEffects(...)");
                        var36_24 = v32;
                        var45_44 /* !! */  = v31;
                        var37_26 = false;
                        var38_27 = var36_24;
                        1144074893316375270L ^ var2_2;
                        var39_29 /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var36_24, 10));
                        var40_30 = 0;
                    }
                    var41_33 = var38_27.iterator();
                    while (var41_33.hasNext()) {
                        var42_36 /* !! */  = var41_33.next();
                        var43_37 = (StatusEffectInstance)var42_36 /* !! */ ;
                        var46_45 = var39_29 /* !! */ ;
                        var44_43 = false;
                        try {
                            var46_45.add(var43_37.getTranslationKey());
                            if (!var35_23) {
                                if (!var35_23) continue;
                                break;
                            }
                            break block72;
                        }
                        catch (Exception v33) {
                            throw new Exception();
                        }
                    }
                    var36_24 = CollectionsKt.minus(var45_44 /* !! */ , (Iterable)CollectionsKt.toSet((List)var39_29 /* !! */ ));
                    var37_26 = false;
                }
                var38_27 = var36_24.iterator();
                while (var38_27.hasNext()) {
                    block80: {
                        block78: {
                            block76: {
                                block77: {
                                    block74: {
                                        var39_29 /* !! */  = var38_27.next();
                                        var40_32 = (String)var39_29 /* !! */ ;
                                        var41_35 = false;
                                        try {
                                            block75: {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (var35_23) break block73;
                                                                v34 /* !! */  = Notifier.O;
                                                                if (var35_23) break block74;
                                                            }
                                                            catch (Exception v35) {
                                                                throw new Exception();
                                                            }
                                                            if (v34 /* !! */ .R(var19_12) == su.catlean.EnumHolder114.NOTIFICATION) break block75;
                                                        }
                                                        catch (Exception v36) {
                                                            throw new Exception();
                                                        }
                                                        v37 = Notifier.O.R(var19_12);
                                                        v38 = su.catlean.EnumHolder114.BOTH;
                                                        if (var35_23) break block76;
                                                    }
                                                    catch (Exception v39) {
                                                        throw new Exception();
                                                    }
                                                    if (v37 != v38) break block77;
                                                }
                                                catch (Exception v40) {
                                                    throw new Exception();
                                                }
                                            }
                                            v34 /* !! */  = Notifier.O;
                                        }
                                        catch (Exception v41) {
                                            throw new Exception();
                                        }
                                    }
                                    v42 = Notifier.O;
                                    3402430297577251000L ^ var2_2;
                                    var42_36 /* !! */  = new Object[1];
                                    Intrinsics.checkNotNull(var40_32);
                                    var42_36 /* !! */ [0] = ReflectionUtil99.s.G(var40_32, var21_13, new Object[0]);
                                    ItemUtil07.K(v34 /* !! */ , var23_14, ItemUtil07.r(v42, "past-effect", var42_36 /* !! */ , false, 4, var6_4, null), EnumHolder137.WARNING, WatermarkWidget, Items.POTION.getDefaultStack());
                                }
                                try {
                                    v43 = Notifier.O;
                                    if (var35_23) break block78;
                                    v37 = v43.R(var19_12);
                                    v38 = su.catlean.EnumHolder114.CHAT;
                                }
                                catch (Exception v44) {
                                    throw new Exception();
                                }
                            }
                            try {
                                block79: {
                                    try {
                                        try {
                                            if (v37 == v38) break block79;
                                            v43 = Notifier.O;
                                            if (var35_23) break block78;
                                        }
                                        catch (Exception v45) {
                                            throw new Exception();
                                        }
                                        if (super.R(var19_12) != su.catlean.EnumHolder114.BOTH) break block80;
                                    }
                                    catch (Exception v46) {
                                        throw new Exception();
                                    }
                                }
                                v43 = Notifier.O;
                            }
                            catch (Exception v47) {
                                throw new Exception();
                            }
                        }
                        v48 = Notifier.O;
                        4948000000389374761L ^ var2_2;
                        var42_36 /* !! */  = new Object[1];
                        Intrinsics.checkNotNull(var40_32);
                        var42_36 /* !! */ [0] = ReflectionUtil99.s.G(var40_32, var21_13, new Object[0]);
                        ItemUtil07.F(v43, var30_19, var31_20, ItemUtil07.r(v48, "past-effect", var42_36 /* !! */ , false, 4, var6_4, null), false, WatermarkWidget, null, var32_21);
                    }
                    if (!var35_23) continue;
                    break;
                }
                Notifier.c.clear();
            }
            v49 = Mc.f(var10_6).getStatusEffects();
            4553453602623659609L ^ var2_2;
            Intrinsics.checkNotNullExpressionValue(v49, "getActiveEffects(...)");
            Notifier.c.addAll(v49);
        }
    }

    private final String G(long l10, long l11) {
        l11 = N ^ l11;
        CallSite callSite = Notifier.b("h", (int)11950, (long)(0x17E80C8C70B83743L ^ l11));
        Object[] objectArray = new Object[]{Float.valueOf((float)l10 / 1000.0f)};
        String string = String.format((String)((Object)callSite), Arrays.copyOf(objectArray, objectArray.length));
        Intrinsics.checkNotNullExpressionValue(string, (String)((Object)Notifier.b("h", (int)17784, (long)(0x71604CC47D4ADCA1L ^ l11))));
        return string;
    }

    private final void i(DrawContext drawContext, Icon fs2, Icon fs3, String string, String string2, long l10) {
        Icon fs4;
        int n10;
        int n11;
        float f10;
        float f11;
        long l11;
        int n12;
        int n13;
        int n14;
        long l12;
        long l13;
        long l14;
        block8: {
            block7: {
                Object object;
                Object object2;
                block6: {
                    long l15 = l10 = N ^ l10;
                    l14 = l15 ^ 0x7E57F2A24F49L;
                    l13 = l15 ^ 0x4A22610903F3L;
                    l12 = l15 ^ 0x328A2E8A278L;
                    long l16 = l15 ^ 0x3B617D491C66L;
                    int n15 = (int)(l16 >>> 48);
                    int n16 = (int)(l16 << 16 >>> 48);
                    int n17 = (int)(l16 << 32 >>> 32);
                    long l17 = l15 ^ 0x524557D08380L;
                    long l18 = l15 ^ 0x89D355C2966L;
                    n14 = (int)(l18 >>> 32);
                    n13 = (int)(l18 << 32 >>> 48);
                    n12 = (int)(l18 << 48 >>> 48);
                    l11 = l15 ^ 0x6CB75CBDCBE1L;
                    f11 = Math.max(ReflectionUtil61.C(l11).e(l17, string2), ReflectionUtil61.b(n14, n13, (short)n12).e(l17, string));
                    CallSite callSite = ReflectionInterop.a("A", (long)8063146550282313939L, (long)l10);
                    f10 = (float)Mc.H((short)n15, (short)n16, n17).getWindow().getScaledWidth() / WatermarkWidget.0f - f11 / WatermarkWidget.0f - 17.0f;
                    n11 = (int)((double)System.currentTimeMillis() / 3.0 % (double)Notifier.c("r", (int)558, (long)(0xB1EAA9B455E27D0L ^ l10)));
                    try {
                        try {
                            object2 = n11;
                            object = Notifier.c("r", (int)10139, (long)(0x56233CF8028B026CL ^ l10));
                            if (callSite != false) break block6;
                            if (object2 < object) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        object2 = Notifier.c("r", (int)21849, (long)(0x59B144DC2E3F0A0L ^ l10));
                        object = n11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                n10 = object2 - object;
                break block8;
            }
            n10 = n11;
        }
        n11 = n10;
        Color color = Color.RED;
        Intrinsics.checkNotNullExpressionValue(color, (String)((Object)Notifier.b("h", (int)4674, (long)(0x3944FE34523066CEL ^ l10))));
        Color color2 = Color.YELLOW;
        Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)Notifier.b("h", (int)29852, (long)(0x80E21A5F5FA8001L ^ l10))));
        float f12 = (float)n11 / 360.0f;
        Color color3 = color2;
        Color color4 = color;
        Color color5 = RenderUtil.E.c(l13, color4, color3, f12);
        try {
            ReflectionUtil61.b(n14, n13, (short)n12).o(l12, drawContext, string, f10, 8.0f, color5);
            ReflectionUtil61.C(l11).o(l12, drawContext, string2, f10, 20.0f, color5);
            fs4 = n11 > Notifier.c("r", (int)15413, (long)(0x35FCE5406DA019CFL ^ l10)) ? fs2 : fs3;
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)Notifier.b("h", (int)9820, (long)(0x5FDC9C99BA1DD2A2L ^ l10))));
        Icon.J(fs4, (Matrix3x2f)matrix3x2fStack, (double)(f10 + (float)5) + (double)f11, 5.0, 0.0f, 0.0f, color5, null, 0.0f, l14, (int)Notifier.c("r", (int)25264, (long)(0x4B00426F84D4C777L ^ l10)), null);
    }

    public final void x(byte a10, int a11, @NotNull String name, int count, int a12) {
        block12: {
            boolean bl2;
            long l10;
            block13: {
                ModuleBase k92;
                CallSite callSite;
                int n10;
                int n11;
                int n12;
                long l11;
                long l12;
                long l13;
                long l14;
                block11: {
                    long l15 = l14 = ((long)a10 << 56 | (long)a11 << 32 >>> 8 | (long)a12 << 40 >>> 40) ^ N;
                    l13 = l15 ^ 0x2750FC056642L;
                    l12 = l15 ^ 0x797118812D81L;
                    l11 = l15 ^ 0x4149D44FF2C2L;
                    long l16 = l15 ^ 0x544CB7EF6F43L;
                    long l17 = l15 ^ 0x7004A7C787BAL;
                    n12 = (int)(l17 >>> 32);
                    n11 = (int)(l17 << 32 >>> 48);
                    n10 = (int)(l17 << 48 >>> 48);
                    l10 = l15 ^ 0x1E4EE3ADB530L;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)5798662509141684490L, (long)l14);
                    Intrinsics.checkNotNullParameter(name, (String)((Object)Notifier.b("h", (int)26761, (long)(0x5B0F29A066AFA3BCL ^ l14))));
                    callSite = callSite2;
                    try {
                        try {
                            k92 = this;
                            if (callSite == false) break block11;
                            if (!k92.P(l16)) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        k92 = this;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                Object[] objectArray = new Object[1];
                try {
                    try {
                        objectArray[0] = count;
                        ItemUtil07.F(k92, n12, n11, name + " " + ItemUtil07.r(this, (String)((Object)Notifier.b("h", (int)21044, (long)(0x63876594B8AC993EL ^ l14))), objectArray, false, 4, l13, null), false, WatermarkWidget, null, n10);
                        bl2 = ReflectionUtil78.a(l11, (int)Notifier.c("r", (int)9121, (long)(0x444C063E8965B994L ^ l14)));
                        if (a10 < 0 || callSite == false) break block13;
                        if (!bl2) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    bl2 = Assistant.K.Z(l12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            try {
                if (bl2) {
                    ReflectionUtil22.x.J().S(l10);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new Exception();
            }
        }
    }

    private final int V(ItemStack itemStack) {
        return (int)((double)(itemStack.getMaxDamage() - itemStack.getDamage()) / Math.max(0.1, (double)itemStack.getMaxDamage()) * (double)100.0f);
    }

    private static final boolean Q() {
        long l10 = N ^ 0x7EB0C2F8002EL;
        long l11 = l10 ^ 0x465EEECBDA99L;
        return O.e(l11);
    }

    private static final boolean J() {
        long l10 = N ^ 0x3035102D625FL;
        long l11 = l10 ^ 0x8DB3C1EB8E8L;
        return O.e(l11);
    }

    private static final boolean y() {
        boolean bl2;
        long l10 = N ^ 0x78343D08EFB6L;
        long l11 = l10 ^ 0x48E94521A3D7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        try {
            bl2 = O.h((char)n10, (short)n11, n12) != su.catlean.EnumHolder114.OFF;
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        return bl2;
    }

    private static final boolean j() {
        boolean bl2;
        long l10 = N ^ 0x40680DA96291L;
        long l11 = l10 ^ 0x70B575802EF0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        try {
            bl2 = O.h((char)n10, (short)n11, n12) != su.catlean.EnumHolder114.OFF;
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        return bl2;
    }

    private static final boolean L() {
        boolean bl2;
        long l10 = N ^ 0x4C4B122C92E5L;
        long l11 = l10 ^ 0x7C966A05DE84L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        try {
            bl2 = O.h((char)n10, (short)n11, n12) != su.catlean.EnumHolder114.OFF;
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        return bl2;
    }

    private static final boolean K() {
        boolean bl2;
        long l10 = N ^ 0x5248155CFFDFL;
        long l11 = l10 ^ 0x2567B454F190L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        try {
            bl2 = O.T((char)n10, n11, n12) != su.catlean.EnumHolder114.OFF;
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        return bl2;
    }

    private static final boolean M(List list, Map.Entry entry) {
        boolean bl2;
        block2: {
            block3: {
                long l10 = N ^ 0x4B0FB362FC8CL;
                long cfr_ignored_0 = 0x18780C9492ADA6A8L ^ l10;
                Intrinsics.checkNotNullParameter(entry, "<destruct>");
                boolean bl3 = false;
                Object k10 = entry.getKey();
                long cfr_ignoredFixall = 0xF633E20100DB4AEL ^ l10;
                Intrinsics.checkNotNullExpressionValue(k10, "component1(...)");
                String string = (String)k10;
                try {
                    bl2 = list.contains(string);
                    if (bl3) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean D(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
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
                                Notifier.N = KeyCombiner.a(-8238302557652792907L, 1943620716657842438L, MethodHandles.lookup().lookupClass()).a(167655981562427L);
                                EnumHolder135 = var31 = Notifier.N ^ 88021742597050L;
                                var33Fixall = EnumHolder135 ^ 32831492683078L;
                                var35_2 = EnumHolder135 ^ 111270095922762L;
                                var37_3 = EnumHolder135 ^ 90880748416740L;
                                var39_4 = EnumHolder135 ^ 9441171815539L;
                                var41_5 = EnumHolder135 ^ 64479409142656L;
                                Notifier.gb = new HashMap<K, V>(13);
                                var22_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                Proxy = SecretKeyFactory.getInstance("DES");
                                ShaderManager = new byte[8];
                                Internal36 = ShaderManager;
                                ShaderManager[0] = (byte)(var31 >>> 56);
                                for (var23_7 = 1; var23_7 < 8; ++var23_7) {
                                    Internal36 = Internal36;
                                    Internal36[var23_7] = (byte)(var31 << var23_7 * 8 >>> 56);
                                }
                                var22_6.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                                var29_8 = new String[131];
                                var27_9 = 0;
                                var26_10 = "\u00ff\u00c8\u0003\u00f7 :\u0003\u000b\u00d0\u00c5JNm\u00edq$o\u00a1\u00c3\u00de\u00a8\u0092^<\u0018\u00d1\u00f1n\u00d2~\u000f\u00107\u007f\u0088\u009a\u009c\u009e\u00af'\u00e6\u00e1\u0095\u00b8t\t\u00c2\u008b5*\nM\u00a1~\u00e1\u008d\u0018\u00a7\u0080\u00c5\u0097\u0082\u000f\u00a5\u008c5dN\u00c5\u00f2\u00f0\u0099\u00bc\u00e9\u00e4\u008c\u00ffV\u00ec\u00bf\u009d\u0010*\u00181#\u00e9\f!\f\u008f\u00b4\u00b5\u009bu\u0098\u0087\u0011\u0010\u00d7\u0096gg\u00fax\u00b3\u00bd\f\u00f9C\u00d9\u00e3\u008c\u0006\u00e3\u0018eg#\u00d1\u008cA;G\u00c9i\u00dcF\u00c5|\u00e6\u00a9\u00a6\u0096\u00da\u008e\u00d1\u00c3\u0097o \u00b2veG@n\u000b\u0012kr\u0096\u0085\u00a2&\u0085h\u00d6\u001b\u0015)\u00ae\u00c4[\u00a3%\u008b\u000e\u00f9\u00af\u001e~\u00cf\u0018@!\u007f\u0007\u00f8\u00e4\u00ee7\fw\u001b\u00c3#L\u00b5&\u00ad\u001b\u009c\u000b\u00fb\u00c8\u00b7\u00c9 \u0001\u008c\u0002\u00e5}\u0086\u0004\u0011\u00da5\u00ef\u0013\u00d8\u009dm\u0099\u0013\u001b\u0097\u00ae\u00e5\u00fcZ\u0018\u001f\u008a\u0012\u00f8\u000b\u000b\u0093\u00f2\u00182H\u0085Nt\u0014\u008e\u00f8ndf;\u00d5\u00f7\u0082a\u0084\u0086\u0017\u00fa0\u00a6IW\u0018\u00c0\u0096P\u00af\u00ecdU\u00f1y\u00fe3mK\u00f1\u00f0\u00dbXkH\u0001>\u0010i2\u0018\u0095\u00ac\u0080l\u00fa\u00fe\u001c\u009bM`\u007fO\u0001\u0090\u0090$v+\u0099/\r\u00eb\u0085\u0089\u0010\u007f\u00d7\u001c[z\u0093\u00a2A\u00d9\u0093;\u00e5,\u0087\u00ed\u008d8:\u00b0p\u0088^\u00a52\u00da=\u000fQ\t\u00b6c\u00fdP\u0011S\u0086\u00bc5\u00fdX8x\u00da\u00d2Y.\u00bdA$)\u00f8Z\u000f9Uv\u00e7S\u00f9\u0016\u0092\u00d55\u00d5S\u00f85T\u009dq\u000e\u008c\u00a5\u0018\u00ad\u001a/p\u009d\u00f4?B\u00f4\u009e\u0006\u00ae\u00aaM\u00ee\u000f#g\u00fd\u00c6\u00f0\u00fe\u00e7= \u00a3\u00e2H\u009d\u00e2(\u00eaf\u00a3\u0007\u00c1^\u00fb\u00fdc?\u001fmTY\u00a0\u00ec\u000ba\u00a55\u0010\u0099\u0011\b\u00ed\u00b6(\u00bc'\u00a5\u00eb\u00fa\u0015@\u00c5\u0090\u00ad\u0098\r\u00cdT\u00f1\u00c7\u00e7\u0019\u00a0d*\u00b9\u0010\u00e9\"\u00be\u001c\u00b2M\u00f9\u00a8\u0093\u00bc\",\u000b\u00cfw\u00ae% \u0018\u00de\u00fb~\u00eeS\u00d0\u00e7Fx\u00d0\u0018e\u007fuh\u00e0\u00d6\u00ed\u00d9\u00c8m\u009d'P\u000b\u00fe\u0002\u00fb\u00f6m\u00ef \u00b8\u0091\u0003\u00c6\u008f\u00839\u0098\u00e5\u00dd\u0099z\u00d5\u0002\u00d3\u00ad\u001d~\u00cb3\u0002\u0019\u0084\u0087\u00e3\u00b3p\u00af)<\u00fc\u00e0\u0010\u00891\u00e9\u00dd\u00e7\u00ce\u001fT\u0012\u0092 \u00eb^t\u00c0Q0\u0001J?\u00f3}'\f@\u0005o\u008e\u00fdDf5\u00a1_'\u009eK\u00f0=\u00c5\u00a6\u0004{\u0090W\u00b8p\u00de\u0019\u00aa\b\u001a\f;5\u0016\u0007\u00a2\u00a3\u00e9J\u001b9\u00d6\u00e8\u0018\u0017\u009a\u009b\u0010\u001e\u00d5\u00d7k\u00f2>F\u009e\u008f3\u00f3E\u00be\u0000(\u00b7\u00e7Dy\u00c6 H\u00cd;F\"v\u0082\u00a5,$\u0016\u00f2<\u00c9\u00b8\u00b0\u00c6\u0010u&W\u00f1\u00db0\u0099\u0080x:\u0096\u0000\u0003 \u0010\u00f6z+%\u00fd\u00da^\u000f'\u00c6\u00f2\u009b\u0018a\u008e\u0004 \u001f\u0097\u00a6\u00bf\u00ff\u0087\u00dc\u00a9\u00d9N}\u0018\u00dcH6\u001e\bM~\u0097\u00ddX\u00be\\`~\u0090\u00e1\u00d9J\u00b9L\u0010%\u007f\u00f0~qt\u00c3\u008c&\u00d8\u0088\f\u008a\u00d9\u00d7\u0013(-\u00fcI\u008a\u00ad\u00ad\u0005X\u0019t=s\u00f66\u00c1\u0096\u00f69\u00ff\u00a6~\u00bd\u0095\u0085E\u00ca\u0091[\u00dd\u00b1\\\u00e8\u00a4V\u0002@\u00b3%\u009b\u000b P\u008c\u00e5\u00d3\u0085\u001et\u0018\u0013(Y,)u\u00eb\u00ef\u0087\u00dc\u00ea\n\u0014\u008f.\u001dd\u00f2\u00f0QWs\u00b9\u00ca 9\u0090=zg\u00f6\u00c6Az\u00fb\u00fd\u0089\u00db\u00d5\u001dUh?\u008e\u008f\u00a5\u00d5\u0004\u00aa\u000f\\0}K\u0090\u009a\u00b0 \u008b\u00cd\u00be\u00faih2B\u00c7R-\u0086\u00f4\u00ee\u00aa,M\u00bd\u000e\u00d10+B\u00fdE\u00d6Q\u00b2\u008b\u00e7\u00df-(uz\f\u00c2\u00bcn\u009cS\u0019\u00a3\u00eb\u009a\u00c1%\u00b3'\u009f\u0096\u00d6\u00dax\r\u00ac\u00f4\u00c6\u00c1\u00e6:B\u0084\u0096\u00f6\u00b02TI$\u00d3X\u00ec\u0010T1\u008e\b\u001f'\u00fa+\u00f1HAf\u00a6\u00ec_\u00b6\u0010\u00a2\u00d6\u00db5K\u00c4f\u0006{\u00aa*8&)\u0017\u00d8( \u0010\u00f1\u00a3s\u009aP\u0098.\u00f9\u009a\u00fbl\u00a1\u00b7v\u00b4\u00ecCmu:\u00ca}\u00a2F\u001f\u00f2\u0099\u001cg=28\u00b0\u00f4\u00ac\u0083\u00ean\u0010\u00e5gy\u000fb].\u00ae\u00a0\u00e1\u00864\u00c0Vx\u00a3(\u000e\u00ce\u00f2\u00f1\u00c0\u00e1\u00b1x\u00c9\u00d4\u00b6UY\u0012\u00127\u00db\u00d2\u008d@\u008f{'\u00ff\u001f\u0089\u00ea\u00a1\u00b5@\u00d9QY\rvx\u00bc\u00ba\u0013\u0015\u0018.U\u009b\u0098\u00e1\u0081\u00eb\u009e\u00b6\u00f0\u00f6\u0015E\u00a8R\t\u0016\u00ef%\u0007\u00b5T\u00dd\u0089\u0018\u0081\u00a2dB\u000b\u00a4$\t\u00d6\u00c8\u00d7?\u001e\u00e7\u00a7\u00cb\u00d4\u0087\u00bd\"\u0089\t\n\u00e88\u00ce\u00a1\u00186$\u00b5h\u00cb/%\u00cd\u0091\u00bd\u0019\u0089O@D0\u0099bM4v\u00bdK\u00d3%F\u00a9;\u0004\u00c9\u00f7\u00e3\u00b6\u009e\u00edT\u00d5\u00eb\u0083\u0087$t<g\u0011\u00dd\u00f7\u00c57\u00de\u009b\u00b7^\u0010W\u008e\u00bca\u00f9\u0089\u00c3\u00bb,Gq1\u00e0\u00ea]b\u0018}\u009a\u009dL,\u00b6mO\u00b9\u00f7O\u00ce\u008eT\u0014\u00ea<\u0005MK\u0087u\u009b\u0083 \u00bcx\u00f9\u001f\u0083\u00d6m:\u0086\u00a39\u00ee=\u0094,\u00b30\u00ec\u009a\u00e7\u00aa\u009f\u009a\u0087|\u009feS\u001b\u00a0\u00b0\u0088\u0018\u00c6@\u00c2\u00f4W-)mo\u00d6C\u00cb\u00f4\u00d8\u0098\u0086\u001d\u00a9}x\u00b40P\u0002 \u0088\u0092\u009d)\u00ad-sg>\n,\u00f4-!'\u00f0\u0091\r\u00945\u008e\u000e\u0094\u009c.\u0001\u00f3\u009b\u00eaR\u00f4:\u0010\u00cc(\u0003\u00ee\u00c7\u00a7\u00fb7\u00a1\u001e\u0015\u00c8q\u00a2\u001e\u00bd\u0018\u00b7\u00a7\u00b6 \u00f2\u00b1\u00c9\u00d6u\u009c\u000f\u00ef\u00055\u009fy\u00ea\u00c3Ri\u001e\u009a.q\u0018/\u001c`\u0000\u0095\u0083\u00e1H\u0017\u00b1*sH\u00dfN\u00f8\u00e2&Ma\u00a3S\u00a6#\u0018\u00aa^Z\u0082d{YL\u00b4\u00fb\u0093\u00b0Qz\u00ed\u0099\u00d7\u00ed\u0086\u00cd\u00e5\u0006\u0096\u0019\u0010\u0012\u00e6\u007f5{\u00f6\u0000\u008c\u00ffw\u0087\u00eb\u0014c.\u00c7\u0010VD5\u0088z\u0094\u0014b\u00ef}\u00e1=\u0092h\u0017Q\u0010\u008d\u0091eZ\u00baV\u00d2\u00e1\u0014\u00d4.>\u0098\u00ef\\\u00be\u0010g\u00dc71\u00d8(\u00f0\u00b3\u00b8\u0001\u00ae\u00b8\u008au9\u00dc\u0010\u0081Gu%\u00ebq\rK\u00e7\u00ea\u001b.\u00feI\u00c7Q \u00b9\u00f9\r\u00d1\u00da ;\u0084P\u00b9\u00c1\u00aa\u00a9b<\u0014\u008a\u0087\u00f3td\u0097\u00cbz\u00c0\u00cf8a\u000bv\u00ba\u00ef\u0010[\u008c\u00cb\u00bf\u00edW>6\u008e\u00b1>v\u0090\u00ac\u008a\u00d1 \u0016a\u00d7\u00e0\u00ec{\u0017\u00cbD\u00d5\u00a7\u0080\u00e9\u00e5F\u0081:P\u00aef\u00b9\u00b2R)\u0001/\u00a9R.\u0013x\r\u0018\u001c\u0091E\u00c1\u0012\u00ac\u0090\u00fb\u0016 $\u00b3\u00ea\u001c@xX|\u00eeJ\u00e6\u00d4D?\u0018\u00afi\u00ac\u0094G\u009f\u00e9\u00f9n8VF0\u00f8\u00c0\u00ce\u001d\u001d,Z\u00af\u0006\u00da\u00e0 .\u00b0\u00f0\u0089_`n\u0081l\u009d\u0085\u00d6\u00aa\n\u00de\u007f\u001b\u0015\u0016\u0084\u00f9\u00ab\u00a9\\b:\u001ciL\u0012\u000b\u000e\u001844\u008d\u001a\u00eb\u00e2\u00fd\u00b7,\u00c2\u00b3^\u00f2/\u00ce\u00ab\u00ceE\u0098\u00aa\u00c47\u0002\u00c9(\u00e2\u00f2\u00ee\u00ecZp\u001d\u0099.Z\u00fb}\u0017\u0087)!Q\u009d\u0095\u0013\u0086\u0015$\u0006\u008a\u0090\u00ffEu\u0019\u00fadM\u00fe\u001f6*&\u00cc\u00bf\u0018\f\u0088X;\u00f9_\u001aJ\u0011R\u00e9\u00e5U\u00bd\u00dbf\n\u00e501ap\u00dez(\u00d2^\u008a\u0010\u0081w0c\u0082^y\u00b7\u00ba\u00c3\u00daZr\bQ\u00f9\u0094[\u00f1q\u00c2\u0002\u00ed\u0010\u0098\u00fb\u00a3\u0082\u0018\u00fa\u0016\u000fuF\u008f} i\u00c2\u0087\u00aa\u00fd\u00bf#\u00be\u001b\r:D:\u00e2\u00db#Z\u00bfSKB\u008d0\u00fa\u00b2\u008b\u00a1\u0019\u0083\u000f\u00fd\u000f 4\u009f4\u00bfc\u0096b\u001f\u008b5\u001e\u00b7\u0002\u00b7K\u00ce\u00b4\u00bc4\u00cd\u00c7\u00cew\u00b5\u00c6\u00dd\u0097*\u00abRZ)\u0018R\u00b5Q\u00b0\u001cL\u00b6-=\u00ad\u00e96\u00ae2:\u00e4\u00f5\u00da\u00f2\u0001\u0086Q\u00ff\u008d\u0010\u00f6\u00fa\u00f7s\u0017\u00cc\u0082\u00d4\u00ea'\u0018[<x\u0018\u00e1(h\u00c5\u009an\u00fe=\u00b6j\u00f9\u009a|l&\u0087\t\u00a8\u00b6\u00ef\u00eb\u00e4(m\u00a9\u0007'e\"/\u00ec(\u00e8h\u00fa\n\n\u001b|\u008f\u001fD\u0018+\u0094\u00e2\u0007\u0000h\u008b>$\u00a3~\u00cc\\\u00a6\u001e*\u0015P\u00acLR\u008e\u00c4+ \u00bf!u\n=\u00b4\u00ad`\u00a8:G\u00fdx\u0001\u00eb\u00ac\u00bb\u00ff\u00a4\u00ed\u00f9\u00fe\u0088[x4\u00cf\u00eb\u0016S#\u009e\u0018#$6\u001d\u0006\u0084\u00c5:\u009f<%\u009c\b\u00b5[](,\u009c\u00ff\u0018\u001d{\u00c4 \u0099\u00a3\u0088\u00162*\r\u00e6?\u00d9k\u00d1!.s\u00bb\t\u00df\u001e\u00b9\u001e;P\u00c4uj\u00afQ\u0083L\u00c9\u0092(\u00bc\u0084\u00f0\u009e\u00deh\u00b0ww\u00e9\u00acr\u00c9\u00c2!U\u0094\u0081@Z\u0007k\u0099\u001d.\u00a7\u001f\u00e9\u001d \u0099\u00d7\u0094\u0091\u00ee\u00c5\b\u0096K\u0005\u0018/]\u008c\u00ac\u00ceO\u00c2\u00a6}\u00ae7\u0096\u0096\u000e\u00a9\u0011'\u00bf\u00cbM\u00b1\u0097z\u0090\u0018\"7\u00e9\u00e3!\u0014NV\u00f8\u0005\u00a0\u0005\f\u00f9.\u0018Ezn\f\u00aa\u0003\u00ffC\u0010\u00ff:\u00a2\u009d%\u00fb\u00c1r\u00d5\u00d9\u0085#;Wc\u009f\u0010Q_\u00ea\u00bf\u00a7\u009b9Sh\u009d\u00c5\u00f6\u00c0\u00cc\u00c8\u0015\u0010m\u00ee\u00a8\u00b2S\u0002a\u00f5\u00b1\u00dc\u00c9\u00a7\u00a0\u00c3\u00e4Z\u00b8\u001c\u009aqD\u009a\u001b\u00c5\u001a\u00fe7\u00b2\u00f2\u00a2\u00c9\u00d1\u00a0\u00bb\u0095O4]\u0098\u0017\u00c1D\u00dc\u00a7-K\u0090\u001d\u00cf\u000fA\u00ae\u00ad?=95C\u00f5\u007fWu\u00fbe\u00cfY\u0091\u00cc\u00e6\u00af'(\u00a7\u00d6\u00ac\u00a3\u00e6\u00eb\u0088\u00c0\u00f5\u00fe\u00c5zo\u00d5Q\u00c4\u00da\u00e3\u00b1\u00cb\u00ba~6?\u00d7\u0085\u00bb\u00e5\u0087\u00d2\u00fb\u00f2q\u00e7\u001e\u0088\u00feC\u0090\u0013#\u00db\u0017}\u001ad\u009c<\u0018\u0084\u00f0\u00ed\u00b8\u00a7o\u0084\u00f1u\u00ca \u00d8sd\u00a5\u0090|H\u00fe~\u001d\u00b68A\u00d2\u0002\u00cey\u0088F\u00b0\u00a2&\r\u00b9\u00c6M\u00f8f*,\"\n\u00fc\u00b9y/-\u001c\u008f\u007f\u00c3\u00a7(\u00f9+a\u0084\u00a1\u007f=G\u007f\u00dd\u00b5\u00a6\u0005\u008f\u001b\u009c\u000e{\u00ae\u00dey\u00de\u00a7\u00cb\u00d3\u00ba \u0011K\u00b0\u00c7\u00f0\u001d\u00b6g\u00ff\"`\u00a3t*\\\u00f3\u00e5\u00df+\u0095K\u0012\u008b\u009e+\u001a\u00a5Y8\u00ecXH \u00ed\u0001\u00c7\u00b7\u001b0w\u00d9\u008b\fQ\u0080\u009c\u0004b\u00e3\u00ec\u00b2-\u00b5\u00a3 M\u00f4\u00b6t\u00db'W\u00c2F6 obfMemberA\u00fel~\"5\u00d2IF\u00e6:\u00bd\u00cc\u00fea\u00a9\u0082Z%[\u00bc\u0016U\u00baH\u0003zA\u0090\u001a\u00b5 m\u00ee\u00e5|\u001d=\u00f7\u001b\u009c\u0086\u0090\u00daM\u00b9A\u00e8\u00b7\u00f6L\u00a6\u00ef\u00f2u\u0001<@\u00cf[\u000fiC\u0017\u0018p\u0080\u0002O\u00d3\u00d8Y\u0097\"8\u00c4\u0083\u00bd\u0080b\u0006+\\\u00e5\u00fe\nD]\u00e6\u0010\u00a3\u0017j\u00efuX)\u00df\u00d8\u009d!\u00c4iH>\u00ad\u0018\u00b4K\u00af\u001b\u00cd\u00abO\u00d7\u0017\u00bc\u00ed\u00f3\u00a5\u00e6\u0091\u00a5T2\u00eb\u0002\u0001\u00a1/\u008c  \u00ae\u00f1t\u00dc&n\u00ee\u00a4\u0085S\u00f6\u00c1\u00f9\u009c\u001cc\u00ac\u009bY\u00f0+\u00d1kq\u00c3\u00b2\u00a7Pg\u0082\\\u0018\u0018\u00f9}&n\u00d0\u00ac\u0094%\u0006\u00baBN\u00c8\u00f1\u00b7K\u0090\u00d7\u0086F\u001cI3 :\u00c6;\u00a7V\u0002\u00e3\u00fd^v\u00c1/\u00af9HP\u00f0\u00ff\u00e4\u0096u\u0091\u0099\u00ba\u00c9k\u0095\u00fc\u00db\u0089\u00fa\u00f00\u00eb\u0098|\u00ecO(\u0081 \u0010s\u00a3\u000b\u008c\u00e39\u00bf\u00dbN~;\u00fd\u0087\u0019\u00e3\u0093\u0003\u0095\u00dc\u0093\b\u00c7V\u00ff\u001e\u00c8fW\u00cc\u00c7\u0086\u0005\u00c6\u0019\u009fKf\u0085\u00a7\u0010~\u00d7d\u00eb\t\u008ba\u001e\u00c8\u00df\u0095\u00f0~\u00af\u0089m \u00f1\u00bc1\u00fc\u000f\u00c9\u0007\u00f3\u00fb\u009a\u000b\u00aa`8V\u00d5\u00a2\b;\u00e3\u0098\u00af\u00d6P\u0084p\u0089\u0094\u00df\u00dcV8 7u\u00d9>~J\u00b5-P\u00e1\u00fa\u0098\u0085\u0080\u0000\u0084\u0087\u0084\u00f8\u00ed>\u0014\u008d\u00b8\u00a4\u00ae\u0091)&\u0006O\u00b3\u0018\u000f\u00ff/\u00f2Z\u00e9\u00d4\u0095G\u008b+sm\u0017\u0080\u00f0+\u00f0\u00e9$\u00e6\u0091\u00f9\u0002\u0010\u00d4\u00cez\u00a8\u00af\u0083\u001f`\u00f6\u00fa\u00e2Q\u00f4\u0012z\b\u0010(\u0087\u0006f},\u0093;\f\u00c4\u008d\u00c2\u00bf\u00d8v\u00b5(\u0013\u00db\u00f3\u00c4\u0001\u0093\u001d\u008b\u00e71)\u00a2\u0000\u00e1q?p!S>\u007f\u00ac\u00dcn\u00ebt\u00c06\u00b3\u0099\u0013Z\u0006\u00f0H\u00ce\u00e0ui\u0012 \u00a4\u00ffa\u00db\u00f5\u00e1\u00ed1L(`\u0012\u008f\u00e3TG\u008e\u0088\u00eb\u0097[I2X5\u00d5\u00b7)\u0084\u0013\u00efH\u0010\u00be\u0099C\u00dd\u00ea\u00cb\u00b9sB\u000e\u00b6\u00a8\u00a9%\u00a4l\u0018\u00e0\u00c1a\u001dA?\u00c1\u0004\u0018&\u008a\u0088PAB\u000f\u009cgk\u00a2\u00c3\u00df\u0017g\u0018\u00bc\u00e4t\u00193\u00c3\u00b3S\u00d0\u00cc\u00c5\u0013\u00b2A\u0087Qu8~\u00ca\u0097\u0081\u00baz\u0010\u0080\u00d7\u00ef\u00d73\u00ab\u00966\u00b5\u00f3Jkj\u0099o\u00ef\u0010\u00fa\u0083?}\u00cbey\u00b9\u00f4\u00e4\u008c+\u0083w\u00c7m(%\u00d8\u001f\r\u00c7'P\u00eeM\u001d@G\u00dd\u00c2\u00dfH\u00eao\u0016U\u008a9\u0082\u000f\u0096\u00970H~\u00fa\u008c\u0088\u00f4#&9\u00a4r\u00fe\u00ce 0E\u00e5\u00ec\u00f9\u00f4m\u00eb\u00ff\u00c9\u00dd%\u0007\u008b\u00be\u00d0a\u00c1\u00aa\u00eeBMb\u00c5L\u0089\u0089^y\u00cfDP8\u00b5\u001c\u00b8\u0014\u00cfgk\u00e8\u00b4L\u0081X\u0010\u00c9\u00f6\u00e8\u0017I\u00fdO\u00e2\u00c8\u00e0\u0088\u00e8\u0019ill\u000e\u00eduQZ\u0091R\u009b\u00b7\u001a\u00d5~\u00e0w)X\u00fe\\DG\u00d7\u00a6\u0093\u00fd\u00b0\u00da\u0096 #5L\u0018\u009c\u0099\u00c7\r\u00ec\u00f2s\u0015E:F\u001c\u00a1J\u00d3\u0080\u00878\u00ebI\u00c2A\u0016\u00dc=U\u00c5\u00d80\u0098)\u00ea\u0082{P<\u00df\u00eb\u0097\u0002\u00f0)\u00bah\u0088\u0010\u0092\u00e9=\u0088R+\u00b8\u00cf\u00fdVZ\u0017:j\u00b5\u008a\u0084\u00bf%F\u00ec\u0083\u001b\u00fe\u00bf\u0015\u00e1\u00e3<\u00c8\u0000(\u00e2\u00c6\u00d5\u00b3\u0085\u0091\u00ad\u00b6-\u007f\\\u00ed\u0084\u00c8\"\u00e8\u009d\u008b\u0095\u00bcq\u000f\u00b7\rx\u00a1B\u00d3\u001c\u0094\u00b4\u00ea\u0003?n\u009f\u00e5\u008d \u001a\u0010\u0010\u0099PQ\u0099w\u0012\u0092\f\u00df\u000f\u0003\u00e7XXI0FT\u009b\u00ea\u00d1:\u0005\u00dc\u0087\u00b9F\u009b\u008at\u0094\u00e6\u00c6\u00b0B\u0093d\u001c\u00a66\u00c7\u0080\u00be\u00bf\u009a\u00e7~/\u00ebaVM\u00f3&|\u00b2!?\u0095\u0095nE\u0080O\u0010I\u00a6\u009a\u000f\f\u00f0\u00f8\u00e1s\u00cc\u00a7\u00ae\u00afF\u000e\u00d0\u0018 {\u00b5\u0016\u00bez\u008a\u009bU\u00baH\u007f\u00e4\u00a9\u00cc\u00ee\u00f0p\u0098\u00c2\u00ea\u00c8\u000f\u00eb \u00c8\u00c3\u00f6\u00fb\u00d5\u0081\u00c1\u00d2\u00c8\u00a1\u00bb\u0087\u0081)\u00b0\u00cd\u00de<|\u00d2!-\u00af\u0004\u0089\u0090\u00ad\u00c8Y\u00a2\u0089\u00a9 \u00de^W]\u00e3\u00acpO\u00d7\u0019\u00b6\b\u00d6\u00c2\t\u001e\u00cf\u0001\u00b7\u0090\u00bb\u00ec:\u000eA\u0001\u00b0B\u0001\u00bc\u00a7\u00ea \u00b9\n@\u00c3\u0006P8\u00ef\u00c9\u00a0\u00f9\u009cV\u00db\u00f4\b\u001dBy\u00fc\u009a\\\u00b9g\u00d6\u00e0~J\u0084\u00e0\u00e4\u00e7 wV\u00c9\u00c1\u000e+\u0015\u00e8Dje\u00db8S\u0089\u0084JCa\u00b3o\u00cc.\u00ab\u0091\u0095\u0083\u00efY\u00fc\u0003A (8\u00a6\u00b1z\u00d1\u00a7\u0081g!i\u0002;_W\u00f6\u008e/tC\"\u00b6\u0018\u00cc\u00ecj&z\u00c1_\u009a_(\u00cc\u0092\u0090Z\u00d8\u008d\u0080\u00fe\u001d\u00d8\u0007\u00eb\"\\ \u00e6Ad\u00d6\u00dcD\u0093P\u00cd6~cq\u000bF\u00d0\u00e2\u0081\u001d^\u00b1\u00f5l\u00bc\u00f6 \u00ad\u00ff!\u00d5N#N\u00b2\u008f%\u00dc\u00a0\u00ba\u00e6\u00e8B%\u00de\u0004z\u00b5e\u0001qt\u0098\u00a4#a\u0081\"\u00b2\u0010\fX\t\u00c9\u00bej\u0014\u00dfNo\u000e\u001b\u00d65\u00e6` *%\u00a0\u00daum\u00dc\u0019K1K4\u00cb\u000e\u0015\u00ccD\u00cc\u0002C\u00e4_\u0018\u00bd\u00f3*\u00ba\u00ed-\u00a0p\u00e5 x\u00aa\u00bf\u00ebo\u00a8\u0001\u00d6\u00d13n\u00d6\u000e\u00d7uA\u00a1\u0080o\u0016\u0005\u00d5]\u001cQ\u00ba7c\u00afW\u008b\u00d9\u0018\u00c08\u00dd\u00b7\u0005\u00b1\u008c\u00b1\u00f2L\u00ca\u008aI\u0019c\u00f6\u00c50S\b1\u00c8\u000e\u00ac \u00dc\u00ed:\u00f8\u00f7\u00bdX\u009d\u00e2&\\hf\u0092\u00f1\u00fe{\u0016\u001f\u008f4@\u00a7\u00f7\r\u00d6W\u00d4\u0095\u0091`l\u0010\u00dfO\u00ab\u0017\u00fbMa\u0004\u0010e\u00d0`\u009e\u00b0yR \\J\u0012I@\u00a1\u00e8\u0090\u00c6\u008a\u00c0\u00ef\u00fe'ha\u00b6A\u00e0\f\u0083\u008b\u0094\u00b1\u0093G\u00acB\u00b6qG\r\u0010\u00fcHD\u00a1g\u0090E\u008c\u001d\u00b5\u0096\u00f6\u0097b\u00d1\u00a1 \u00deM\u0004\u00edKq1]-\u0018\u00a3\u00d3\u00e9\u0015\u00ba\u00d1\u00da`\u00f3|7\u00a7\u00f5\u00f9\u009aX$\u008c?\u00e25A \u0090\u00a1\u00b5\u00d1\u00dcX\u00a3\u001d\u00b0!\u00d9\u0093\u001f\u0007\u00a9\u00eb\u00a7\u00de\u00c07\u00bc\u00db1\u00ce\u0091\u00ae2\u0016\u00e6#o\u00fd";
                                var28_11 = "\u00ff\u00c8\u0003\u00f7 :\u0003\u000b\u00d0\u00c5JNm\u00edq$o\u00a1\u00c3\u00de\u00a8\u0092^<\u0018\u00d1\u00f1n\u00d2~\u000f\u00107\u007f\u0088\u009a\u009c\u009e\u00af'\u00e6\u00e1\u0095\u00b8t\t\u00c2\u008b5*\nM\u00a1~\u00e1\u008d\u0018\u00a7\u0080\u00c5\u0097\u0082\u000f\u00a5\u008c5dN\u00c5\u00f2\u00f0\u0099\u00bc\u00e9\u00e4\u008c\u00ffV\u00ec\u00bf\u009d\u0010*\u00181#\u00e9\f!\f\u008f\u00b4\u00b5\u009bu\u0098\u0087\u0011\u0010\u00d7\u0096gg\u00fax\u00b3\u00bd\f\u00f9C\u00d9\u00e3\u008c\u0006\u00e3\u0018eg#\u00d1\u008cA;G\u00c9i\u00dcF\u00c5|\u00e6\u00a9\u00a6\u0096\u00da\u008e\u00d1\u00c3\u0097o \u00b2veG@n\u000b\u0012kr\u0096\u0085\u00a2&\u0085h\u00d6\u001b\u0015)\u00ae\u00c4[\u00a3%\u008b\u000e\u00f9\u00af\u001e~\u00cf\u0018@!\u007f\u0007\u00f8\u00e4\u00ee7\fw\u001b\u00c3#L\u00b5&\u00ad\u001b\u009c\u000b\u00fb\u00c8\u00b7\u00c9 \u0001\u008c\u0002\u00e5}\u0086\u0004\u0011\u00da5\u00ef\u0013\u00d8\u009dm\u0099\u0013\u001b\u0097\u00ae\u00e5\u00fcZ\u0018\u001f\u008a\u0012\u00f8\u000b\u000b\u0093\u00f2\u00182H\u0085Nt\u0014\u008e\u00f8ndf;\u00d5\u00f7\u0082a\u0084\u0086\u0017\u00fa0\u00a6IW\u0018\u00c0\u0096P\u00af\u00ecdU\u00f1y\u00fe3mK\u00f1\u00f0\u00dbXkH\u0001>\u0010i2\u0018\u0095\u00ac\u0080l\u00fa\u00fe\u001c\u009bM`\u007fO\u0001\u0090\u0090$v+\u0099/\r\u00eb\u0085\u0089\u0010\u007f\u00d7\u001c[z\u0093\u00a2A\u00d9\u0093;\u00e5,\u0087\u00ed\u008d8:\u00b0p\u0088^\u00a52\u00da=\u000fQ\t\u00b6c\u00fdP\u0011S\u0086\u00bc5\u00fdX8x\u00da\u00d2Y.\u00bdA$)\u00f8Z\u000f9Uv\u00e7S\u00f9\u0016\u0092\u00d55\u00d5S\u00f85T\u009dq\u000e\u008c\u00a5\u0018\u00ad\u001a/p\u009d\u00f4?B\u00f4\u009e\u0006\u00ae\u00aaM\u00ee\u000f#g\u00fd\u00c6\u00f0\u00fe\u00e7= \u00a3\u00e2H\u009d\u00e2(\u00eaf\u00a3\u0007\u00c1^\u00fb\u00fdc?\u001fmTY\u00a0\u00ec\u000ba\u00a55\u0010\u0099\u0011\b\u00ed\u00b6(\u00bc'\u00a5\u00eb\u00fa\u0015@\u00c5\u0090\u00ad\u0098\r\u00cdT\u00f1\u00c7\u00e7\u0019\u00a0d*\u00b9\u0010\u00e9\"\u00be\u001c\u00b2M\u00f9\u00a8\u0093\u00bc\",\u000b\u00cfw\u00ae% \u0018\u00de\u00fb~\u00eeS\u00d0\u00e7Fx\u00d0\u0018e\u007fuh\u00e0\u00d6\u00ed\u00d9\u00c8m\u009d'P\u000b\u00fe\u0002\u00fb\u00f6m\u00ef \u00b8\u0091\u0003\u00c6\u008f\u00839\u0098\u00e5\u00dd\u0099z\u00d5\u0002\u00d3\u00ad\u001d~\u00cb3\u0002\u0019\u0084\u0087\u00e3\u00b3p\u00af)<\u00fc\u00e0\u0010\u00891\u00e9\u00dd\u00e7\u00ce\u001fT\u0012\u0092 \u00eb^t\u00c0Q0\u0001J?\u00f3}'\f@\u0005o\u008e\u00fdDf5\u00a1_'\u009eK\u00f0=\u00c5\u00a6\u0004{\u0090W\u00b8p\u00de\u0019\u00aa\b\u001a\f;5\u0016\u0007\u00a2\u00a3\u00e9J\u001b9\u00d6\u00e8\u0018\u0017\u009a\u009b\u0010\u001e\u00d5\u00d7k\u00f2>F\u009e\u008f3\u00f3E\u00be\u0000(\u00b7\u00e7Dy\u00c6 H\u00cd;F\"v\u0082\u00a5,$\u0016\u00f2<\u00c9\u00b8\u00b0\u00c6\u0010u&W\u00f1\u00db0\u0099\u0080x:\u0096\u0000\u0003 \u0010\u00f6z+%\u00fd\u00da^\u000f'\u00c6\u00f2\u009b\u0018a\u008e\u0004 \u001f\u0097\u00a6\u00bf\u00ff\u0087\u00dc\u00a9\u00d9N}\u0018\u00dcH6\u001e\bM~\u0097\u00ddX\u00be\\`~\u0090\u00e1\u00d9J\u00b9L\u0010%\u007f\u00f0~qt\u00c3\u008c&\u00d8\u0088\f\u008a\u00d9\u00d7\u0013(-\u00fcI\u008a\u00ad\u00ad\u0005X\u0019t=s\u00f66\u00c1\u0096\u00f69\u00ff\u00a6~\u00bd\u0095\u0085E\u00ca\u0091[\u00dd\u00b1\\\u00e8\u00a4V\u0002@\u00b3%\u009b\u000b P\u008c\u00e5\u00d3\u0085\u001et\u0018\u0013(Y,)u\u00eb\u00ef\u0087\u00dc\u00ea\n\u0014\u008f.\u001dd\u00f2\u00f0QWs\u00b9\u00ca 9\u0090=zg\u00f6\u00c6Az\u00fb\u00fd\u0089\u00db\u00d5\u001dUh?\u008e\u008f\u00a5\u00d5\u0004\u00aa\u000f\\0}K\u0090\u009a\u00b0 \u008b\u00cd\u00be\u00faih2B\u00c7R-\u0086\u00f4\u00ee\u00aa,M\u00bd\u000e\u00d10+B\u00fdE\u00d6Q\u00b2\u008b\u00e7\u00df-(uz\f\u00c2\u00bcn\u009cS\u0019\u00a3\u00eb\u009a\u00c1%\u00b3'\u009f\u0096\u00d6\u00dax\r\u00ac\u00f4\u00c6\u00c1\u00e6:B\u0084\u0096\u00f6\u00b02TI$\u00d3X\u00ec\u0010T1\u008e\b\u001f'\u00fa+\u00f1HAf\u00a6\u00ec_\u00b6\u0010\u00a2\u00d6\u00db5K\u00c4f\u0006{\u00aa*8&)\u0017\u00d8( \u0010\u00f1\u00a3s\u009aP\u0098.\u00f9\u009a\u00fbl\u00a1\u00b7v\u00b4\u00ecCmu:\u00ca}\u00a2F\u001f\u00f2\u0099\u001cg=28\u00b0\u00f4\u00ac\u0083\u00ean\u0010\u00e5gy\u000fb].\u00ae\u00a0\u00e1\u00864\u00c0Vx\u00a3(\u000e\u00ce\u00f2\u00f1\u00c0\u00e1\u00b1x\u00c9\u00d4\u00b6UY\u0012\u00127\u00db\u00d2\u008d@\u008f{'\u00ff\u001f\u0089\u00ea\u00a1\u00b5@\u00d9QY\rvx\u00bc\u00ba\u0013\u0015\u0018.U\u009b\u0098\u00e1\u0081\u00eb\u009e\u00b6\u00f0\u00f6\u0015E\u00a8R\t\u0016\u00ef%\u0007\u00b5T\u00dd\u0089\u0018\u0081\u00a2dB\u000b\u00a4$\t\u00d6\u00c8\u00d7?\u001e\u00e7\u00a7\u00cb\u00d4\u0087\u00bd\"\u0089\t\n\u00e88\u00ce\u00a1\u00186$\u00b5h\u00cb/%\u00cd\u0091\u00bd\u0019\u0089O@D0\u0099bM4v\u00bdK\u00d3%F\u00a9;\u0004\u00c9\u00f7\u00e3\u00b6\u009e\u00edT\u00d5\u00eb\u0083\u0087$t<g\u0011\u00dd\u00f7\u00c57\u00de\u009b\u00b7^\u0010W\u008e\u00bca\u00f9\u0089\u00c3\u00bb,Gq1\u00e0\u00ea]b\u0018}\u009a\u009dL,\u00b6mO\u00b9\u00f7O\u00ce\u008eT\u0014\u00ea<\u0005MK\u0087u\u009b\u0083 \u00bcx\u00f9\u001f\u0083\u00d6m:\u0086\u00a39\u00ee=\u0094,\u00b30\u00ec\u009a\u00e7\u00aa\u009f\u009a\u0087|\u009feS\u001b\u00a0\u00b0\u0088\u0018\u00c6@\u00c2\u00f4W-)mo\u00d6C\u00cb\u00f4\u00d8\u0098\u0086\u001d\u00a9}x\u00b40P\u0002 \u0088\u0092\u009d)\u00ad-sg>\n,\u00f4-!'\u00f0\u0091\r\u00945\u008e\u000e\u0094\u009c.\u0001\u00f3\u009b\u00eaR\u00f4:\u0010\u00cc(\u0003\u00ee\u00c7\u00a7\u00fb7\u00a1\u001e\u0015\u00c8q\u00a2\u001e\u00bd\u0018\u00b7\u00a7\u00b6 \u00f2\u00b1\u00c9\u00d6u\u009c\u000f\u00ef\u00055\u009fy\u00ea\u00c3Ri\u001e\u009a.q\u0018/\u001c`\u0000\u0095\u0083\u00e1H\u0017\u00b1*sH\u00dfN\u00f8\u00e2&Ma\u00a3S\u00a6#\u0018\u00aa^Z\u0082d{YL\u00b4\u00fb\u0093\u00b0Qz\u00ed\u0099\u00d7\u00ed\u0086\u00cd\u00e5\u0006\u0096\u0019\u0010\u0012\u00e6\u007f5{\u00f6\u0000\u008c\u00ffw\u0087\u00eb\u0014c.\u00c7\u0010VD5\u0088z\u0094\u0014b\u00ef}\u00e1=\u0092h\u0017Q\u0010\u008d\u0091eZ\u00baV\u00d2\u00e1\u0014\u00d4.>\u0098\u00ef\\\u00be\u0010g\u00dc71\u00d8(\u00f0\u00b3\u00b8\u0001\u00ae\u00b8\u008au9\u00dc\u0010\u0081Gu%\u00ebq\rK\u00e7\u00ea\u001b.\u00feI\u00c7Q \u00b9\u00f9\r\u00d1\u00da ;\u0084P\u00b9\u00c1\u00aa\u00a9b<\u0014\u008a\u0087\u00f3td\u0097\u00cbz\u00c0\u00cf8a\u000bv\u00ba\u00ef\u0010[\u008c\u00cb\u00bf\u00edW>6\u008e\u00b1>v\u0090\u00ac\u008a\u00d1 \u0016a\u00d7\u00e0\u00ec{\u0017\u00cbD\u00d5\u00a7\u0080\u00e9\u00e5F\u0081:P\u00aef\u00b9\u00b2R)\u0001/\u00a9R.\u0013x\r\u0018\u001c\u0091E\u00c1\u0012\u00ac\u0090\u00fb\u0016 $\u00b3\u00ea\u001c@xX|\u00eeJ\u00e6\u00d4D?\u0018\u00afi\u00ac\u0094G\u009f\u00e9\u00f9n8VF0\u00f8\u00c0\u00ce\u001d\u001d,Z\u00af\u0006\u00da\u00e0 .\u00b0\u00f0\u0089_`n\u0081l\u009d\u0085\u00d6\u00aa\n\u00de\u007f\u001b\u0015\u0016\u0084\u00f9\u00ab\u00a9\\b:\u001ciL\u0012\u000b\u000e\u001844\u008d\u001a\u00eb\u00e2\u00fd\u00b7,\u00c2\u00b3^\u00f2/\u00ce\u00ab\u00ceE\u0098\u00aa\u00c47\u0002\u00c9(\u00e2\u00f2\u00ee\u00ecZp\u001d\u0099.Z\u00fb}\u0017\u0087)!Q\u009d\u0095\u0013\u0086\u0015$\u0006\u008a\u0090\u00ffEu\u0019\u00fadM\u00fe\u001f6*&\u00cc\u00bf\u0018\f\u0088X;\u00f9_\u001aJ\u0011R\u00e9\u00e5U\u00bd\u00dbf\n\u00e501ap\u00dez(\u00d2^\u008a\u0010\u0081w0c\u0082^y\u00b7\u00ba\u00c3\u00daZr\bQ\u00f9\u0094[\u00f1q\u00c2\u0002\u00ed\u0010\u0098\u00fb\u00a3\u0082\u0018\u00fa\u0016\u000fuF\u008f} i\u00c2\u0087\u00aa\u00fd\u00bf#\u00be\u001b\r:D:\u00e2\u00db#Z\u00bfSKB\u008d0\u00fa\u00b2\u008b\u00a1\u0019\u0083\u000f\u00fd\u000f 4\u009f4\u00bfc\u0096b\u001f\u008b5\u001e\u00b7\u0002\u00b7K\u00ce\u00b4\u00bc4\u00cd\u00c7\u00cew\u00b5\u00c6\u00dd\u0097*\u00abRZ)\u0018R\u00b5Q\u00b0\u001cL\u00b6-=\u00ad\u00e96\u00ae2:\u00e4\u00f5\u00da\u00f2\u0001\u0086Q\u00ff\u008d\u0010\u00f6\u00fa\u00f7s\u0017\u00cc\u0082\u00d4\u00ea'\u0018[<x\u0018\u00e1(h\u00c5\u009an\u00fe=\u00b6j\u00f9\u009a|l&\u0087\t\u00a8\u00b6\u00ef\u00eb\u00e4(m\u00a9\u0007'e\"/\u00ec(\u00e8h\u00fa\n\n\u001b|\u008f\u001fD\u0018+\u0094\u00e2\u0007\u0000h\u008b>$\u00a3~\u00cc\\\u00a6\u001e*\u0015P\u00acLR\u008e\u00c4+ \u00bf!u\n=\u00b4\u00ad`\u00a8:G\u00fdx\u0001\u00eb\u00ac\u00bb\u00ff\u00a4\u00ed\u00f9\u00fe\u0088[x4\u00cf\u00eb\u0016S#\u009e\u0018#$6\u001d\u0006\u0084\u00c5:\u009f<%\u009c\b\u00b5[](,\u009c\u00ff\u0018\u001d{\u00c4 \u0099\u00a3\u0088\u00162*\r\u00e6?\u00d9k\u00d1!.s\u00bb\t\u00df\u001e\u00b9\u001e;P\u00c4uj\u00afQ\u0083L\u00c9\u0092(\u00bc\u0084\u00f0\u009e\u00deh\u00b0ww\u00e9\u00acr\u00c9\u00c2!U\u0094\u0081@Z\u0007k\u0099\u001d.\u00a7\u001f\u00e9\u001d \u0099\u00d7\u0094\u0091\u00ee\u00c5\b\u0096K\u0005\u0018/]\u008c\u00ac\u00ceO\u00c2\u00a6}\u00ae7\u0096\u0096\u000e\u00a9\u0011'\u00bf\u00cbM\u00b1\u0097z\u0090\u0018\"7\u00e9\u00e3!\u0014NV\u00f8\u0005\u00a0\u0005\f\u00f9.\u0018Ezn\f\u00aa\u0003\u00ffC\u0010\u00ff:\u00a2\u009d%\u00fb\u00c1r\u00d5\u00d9\u0085#;Wc\u009f\u0010Q_\u00ea\u00bf\u00a7\u009b9Sh\u009d\u00c5\u00f6\u00c0\u00cc\u00c8\u0015\u0010m\u00ee\u00a8\u00b2S\u0002a\u00f5\u00b1\u00dc\u00c9\u00a7\u00a0\u00c3\u00e4Z\u00b8\u001c\u009aqD\u009a\u001b\u00c5\u001a\u00fe7\u00b2\u00f2\u00a2\u00c9\u00d1\u00a0\u00bb\u0095O4]\u0098\u0017\u00c1D\u00dc\u00a7-K\u0090\u001d\u00cf\u000fA\u00ae\u00ad?=95C\u00f5\u007fWu\u00fbe\u00cfY\u0091\u00cc\u00e6\u00af'(\u00a7\u00d6\u00ac\u00a3\u00e6\u00eb\u0088\u00c0\u00f5\u00fe\u00c5zo\u00d5Q\u00c4\u00da\u00e3\u00b1\u00cb\u00ba~6?\u00d7\u0085\u00bb\u00e5\u0087\u00d2\u00fb\u00f2q\u00e7\u001e\u0088\u00feC\u0090\u0013#\u00db\u0017}\u001ad\u009c<\u0018\u0084\u00f0\u00ed\u00b8\u00a7o\u0084\u00f1u\u00ca \u00d8sd\u00a5\u0090|H\u00fe~\u001d\u00b68A\u00d2\u0002\u00cey\u0088F\u00b0\u00a2&\r\u00b9\u00c6M\u00f8f*,\"\n\u00fc\u00b9y/-\u001c\u008f\u007f\u00c3\u00a7(\u00f9+a\u0084\u00a1\u007f=G\u007f\u00dd\u00b5\u00a6\u0005\u008f\u001b\u009c\u000e{\u00ae\u00dey\u00de\u00a7\u00cb\u00d3\u00ba \u0011K\u00b0\u00c7\u00f0\u001d\u00b6g\u00ff\"`\u00a3t*\\\u00f3\u00e5\u00df+\u0095K\u0012\u008b\u009e+\u001a\u00a5Y8\u00ecXH \u00ed\u0001\u00c7\u00b7\u001b0w\u00d9\u008b\fQ\u0080\u009c\u0004b\u00e3\u00ec\u00b2-\u00b5\u00a3 M\u00f4\u00b6t\u00db'W\u00c2F6 obfMemberA\u00fel~\"5\u00d2IF\u00e6:\u00bd\u00cc\u00fea\u00a9\u0082Z%[\u00bc\u0016U\u00baH\u0003zA\u0090\u001a\u00b5 m\u00ee\u00e5|\u001d=\u00f7\u001b\u009c\u0086\u0090\u00daM\u00b9A\u00e8\u00b7\u00f6L\u00a6\u00ef\u00f2u\u0001<@\u00cf[\u000fiC\u0017\u0018p\u0080\u0002O\u00d3\u00d8Y\u0097\"8\u00c4\u0083\u00bd\u0080b\u0006+\\\u00e5\u00fe\nD]\u00e6\u0010\u00a3\u0017j\u00efuX)\u00df\u00d8\u009d!\u00c4iH>\u00ad\u0018\u00b4K\u00af\u001b\u00cd\u00abO\u00d7\u0017\u00bc\u00ed\u00f3\u00a5\u00e6\u0091\u00a5T2\u00eb\u0002\u0001\u00a1/\u008c  \u00ae\u00f1t\u00dc&n\u00ee\u00a4\u0085S\u00f6\u00c1\u00f9\u009c\u001cc\u00ac\u009bY\u00f0+\u00d1kq\u00c3\u00b2\u00a7Pg\u0082\\\u0018\u0018\u00f9}&n\u00d0\u00ac\u0094%\u0006\u00baBN\u00c8\u00f1\u00b7K\u0090\u00d7\u0086F\u001cI3 :\u00c6;\u00a7V\u0002\u00e3\u00fd^v\u00c1/\u00af9HP\u00f0\u00ff\u00e4\u0096u\u0091\u0099\u00ba\u00c9k\u0095\u00fc\u00db\u0089\u00fa\u00f00\u00eb\u0098|\u00ecO(\u0081 \u0010s\u00a3\u000b\u008c\u00e39\u00bf\u00dbN~;\u00fd\u0087\u0019\u00e3\u0093\u0003\u0095\u00dc\u0093\b\u00c7V\u00ff\u001e\u00c8fW\u00cc\u00c7\u0086\u0005\u00c6\u0019\u009fKf\u0085\u00a7\u0010~\u00d7d\u00eb\t\u008ba\u001e\u00c8\u00df\u0095\u00f0~\u00af\u0089m \u00f1\u00bc1\u00fc\u000f\u00c9\u0007\u00f3\u00fb\u009a\u000b\u00aa`8V\u00d5\u00a2\b;\u00e3\u0098\u00af\u00d6P\u0084p\u0089\u0094\u00df\u00dcV8 7u\u00d9>~J\u00b5-P\u00e1\u00fa\u0098\u0085\u0080\u0000\u0084\u0087\u0084\u00f8\u00ed>\u0014\u008d\u00b8\u00a4\u00ae\u0091)&\u0006O\u00b3\u0018\u000f\u00ff/\u00f2Z\u00e9\u00d4\u0095G\u008b+sm\u0017\u0080\u00f0+\u00f0\u00e9$\u00e6\u0091\u00f9\u0002\u0010\u00d4\u00cez\u00a8\u00af\u0083\u001f`\u00f6\u00fa\u00e2Q\u00f4\u0012z\b\u0010(\u0087\u0006f},\u0093;\f\u00c4\u008d\u00c2\u00bf\u00d8v\u00b5(\u0013\u00db\u00f3\u00c4\u0001\u0093\u001d\u008b\u00e71)\u00a2\u0000\u00e1q?p!S>\u007f\u00ac\u00dcn\u00ebt\u00c06\u00b3\u0099\u0013Z\u0006\u00f0H\u00ce\u00e0ui\u0012 \u00a4\u00ffa\u00db\u00f5\u00e1\u00ed1L(`\u0012\u008f\u00e3TG\u008e\u0088\u00eb\u0097[I2X5\u00d5\u00b7)\u0084\u0013\u00efH\u0010\u00be\u0099C\u00dd\u00ea\u00cb\u00b9sB\u000e\u00b6\u00a8\u00a9%\u00a4l\u0018\u00e0\u00c1a\u001dA?\u00c1\u0004\u0018&\u008a\u0088PAB\u000f\u009cgk\u00a2\u00c3\u00df\u0017g\u0018\u00bc\u00e4t\u00193\u00c3\u00b3S\u00d0\u00cc\u00c5\u0013\u00b2A\u0087Qu8~\u00ca\u0097\u0081\u00baz\u0010\u0080\u00d7\u00ef\u00d73\u00ab\u00966\u00b5\u00f3Jkj\u0099o\u00ef\u0010\u00fa\u0083?}\u00cbey\u00b9\u00f4\u00e4\u008c+\u0083w\u00c7m(%\u00d8\u001f\r\u00c7'P\u00eeM\u001d@G\u00dd\u00c2\u00dfH\u00eao\u0016U\u008a9\u0082\u000f\u0096\u00970H~\u00fa\u008c\u0088\u00f4#&9\u00a4r\u00fe\u00ce 0E\u00e5\u00ec\u00f9\u00f4m\u00eb\u00ff\u00c9\u00dd%\u0007\u008b\u00be\u00d0a\u00c1\u00aa\u00eeBMb\u00c5L\u0089\u0089^y\u00cfDP8\u00b5\u001c\u00b8\u0014\u00cfgk\u00e8\u00b4L\u0081X\u0010\u00c9\u00f6\u00e8\u0017I\u00fdO\u00e2\u00c8\u00e0\u0088\u00e8\u0019ill\u000e\u00eduQZ\u0091R\u009b\u00b7\u001a\u00d5~\u00e0w)X\u00fe\\DG\u00d7\u00a6\u0093\u00fd\u00b0\u00da\u0096 #5L\u0018\u009c\u0099\u00c7\r\u00ec\u00f2s\u0015E:F\u001c\u00a1J\u00d3\u0080\u00878\u00ebI\u00c2A\u0016\u00dc=U\u00c5\u00d80\u0098)\u00ea\u0082{P<\u00df\u00eb\u0097\u0002\u00f0)\u00bah\u0088\u0010\u0092\u00e9=\u0088R+\u00b8\u00cf\u00fdVZ\u0017:j\u00b5\u008a\u0084\u00bf%F\u00ec\u0083\u001b\u00fe\u00bf\u0015\u00e1\u00e3<\u00c8\u0000(\u00e2\u00c6\u00d5\u00b3\u0085\u0091\u00ad\u00b6-\u007f\\\u00ed\u0084\u00c8\"\u00e8\u009d\u008b\u0095\u00bcq\u000f\u00b7\rx\u00a1B\u00d3\u001c\u0094\u00b4\u00ea\u0003?n\u009f\u00e5\u008d \u001a\u0010\u0010\u0099PQ\u0099w\u0012\u0092\f\u00df\u000f\u0003\u00e7XXI0FT\u009b\u00ea\u00d1:\u0005\u00dc\u0087\u00b9F\u009b\u008at\u0094\u00e6\u00c6\u00b0B\u0093d\u001c\u00a66\u00c7\u0080\u00be\u00bf\u009a\u00e7~/\u00ebaVM\u00f3&|\u00b2!?\u0095\u0095nE\u0080O\u0010I\u00a6\u009a\u000f\f\u00f0\u00f8\u00e1s\u00cc\u00a7\u00ae\u00afF\u000e\u00d0\u0018 {\u00b5\u0016\u00bez\u008a\u009bU\u00baH\u007f\u00e4\u00a9\u00cc\u00ee\u00f0p\u0098\u00c2\u00ea\u00c8\u000f\u00eb \u00c8\u00c3\u00f6\u00fb\u00d5\u0081\u00c1\u00d2\u00c8\u00a1\u00bb\u0087\u0081)\u00b0\u00cd\u00de<|\u00d2!-\u00af\u0004\u0089\u0090\u00ad\u00c8Y\u00a2\u0089\u00a9 \u00de^W]\u00e3\u00acpO\u00d7\u0019\u00b6\b\u00d6\u00c2\t\u001e\u00cf\u0001\u00b7\u0090\u00bb\u00ec:\u000eA\u0001\u00b0B\u0001\u00bc\u00a7\u00ea \u00b9\n@\u00c3\u0006P8\u00ef\u00c9\u00a0\u00f9\u009cV\u00db\u00f4\b\u001dBy\u00fc\u009a\\\u00b9g\u00d6\u00e0~J\u0084\u00e0\u00e4\u00e7 wV\u00c9\u00c1\u000e+\u0015\u00e8Dje\u00db8S\u0089\u0084JCa\u00b3o\u00cc.\u00ab\u0091\u0095\u0083\u00efY\u00fc\u0003A (8\u00a6\u00b1z\u00d1\u00a7\u0081g!i\u0002;_W\u00f6\u008e/tC\"\u00b6\u0018\u00cc\u00ecj&z\u00c1_\u009a_(\u00cc\u0092\u0090Z\u00d8\u008d\u0080\u00fe\u001d\u00d8\u0007\u00eb\"\\ \u00e6Ad\u00d6\u00dcD\u0093P\u00cd6~cq\u000bF\u00d0\u00e2\u0081\u001d^\u00b1\u00f5l\u00bc\u00f6 \u00ad\u00ff!\u00d5N#N\u00b2\u008f%\u00dc\u00a0\u00ba\u00e6\u00e8B%\u00de\u0004z\u00b5e\u0001qt\u0098\u00a4#a\u0081\"\u00b2\u0010\fX\t\u00c9\u00bej\u0014\u00dfNo\u000e\u001b\u00d65\u00e6` *%\u00a0\u00daum\u00dc\u0019K1K4\u00cb\u000e\u0015\u00ccD\u00cc\u0002C\u00e4_\u0018\u00bd\u00f3*\u00ba\u00ed-\u00a0p\u00e5 x\u00aa\u00bf\u00ebo\u00a8\u0001\u00d6\u00d13n\u00d6\u000e\u00d7uA\u00a1\u0080o\u0016\u0005\u00d5]\u001cQ\u00ba7c\u00afW\u008b\u00d9\u0018\u00c08\u00dd\u00b7\u0005\u00b1\u008c\u00b1\u00f2L\u00ca\u008aI\u0019c\u00f6\u00c50S\b1\u00c8\u000e\u00ac \u00dc\u00ed:\u00f8\u00f7\u00bdX\u009d\u00e2&\\hf\u0092\u00f1\u00fe{\u0016\u001f\u008f4@\u00a7\u00f7\r\u00d6W\u00d4\u0095\u0091`l\u0010\u00dfO\u00ab\u0017\u00fbMa\u0004\u0010e\u00d0`\u009e\u00b0yR \\J\u0012I@\u00a1\u00e8\u0090\u00c6\u008a\u00c0\u00ef\u00fe'ha\u00b6A\u00e0\f\u0083\u008b\u0094\u00b1\u0093G\u00acB\u00b6qG\r\u0010\u00fcHD\u00a1g\u0090E\u008c\u001d\u00b5\u0096\u00f6\u0097b\u00d1\u00a1 \u00deM\u0004\u00edKq1]-\u0018\u00a3\u00d3\u00e9\u0015\u00ba\u00d1\u00da`\u00f3|7\u00a7\u00f5\u00f9\u009aX$\u008c?\u00e25A \u0090\u00a1\u00b5\u00d1\u00dcX\u00a3\u001d\u00b0!\u00d9\u0093\u001f\u0007\u00a9\u00eb\u00a7\u00de\u00c07\u00bc\u00db1\u00ce\u0091\u00ae2\u0016\u00e6#o\u00fd".length();
                                var25_12 = 56;
                                var24_13 = -1;
lbl26:
                                // WatermarkWidget sources

                                while (true) {
                                    ReflectionUtil156 = ++var24_13;
                                    EnumHolder136 = var26_10.substring(ReflectionUtil156, ReflectionUtil156 + var25_12);
                                    EnumHolder137 = -1;
                                    break block21;
                                    break;
                                }
lbl31:
                                // 1 sources

                                while (true) {
                                    var29_8[var27_9++] = Notifier.b(var30_14).intern();
                                    if ((var24_13 += var25_12) < var28_11) {
                                        var25_12 = var26_10.charAt(var24_13);
                                        ** continue;
                                    }
                                    var26_10 = "\u00db`*iC.\u009f\u00bb\u0012%\u0002\u00f6.\u00b5\u00b0\u00eb\u00cd\u0083\u00eb\u0090\u000f\u00b8f-\u00e2^4-T\u0004u\u00e3T\u00fb^Jf#V\u00db([u\u00e7\u00c3\u0004\u00bf\u00f1i\"\u00bc\u00a6\u00e6\u00cc\u007f\u0014*\u0096\u00d4z~\u001c\u0090&><\u008aH\u0002o1\u00c3\u00db\u0011SV\u00b8\u0092\u008d\u00ea\u00d4";
                                    var28_11 = "\u00db`*iC.\u009f\u00bb\u0012%\u0002\u00f6.\u00b5\u00b0\u00eb\u00cd\u0083\u00eb\u0090\u000f\u00b8f-\u00e2^4-T\u0004u\u00e3T\u00fb^Jf#V\u00db([u\u00e7\u00c3\u0004\u00bf\u00f1i\"\u00bc\u00a6\u00e6\u00cc\u007f\u0014*\u0096\u00d4z~\u001c\u0090&><\u008aH\u0002o1\u00c3\u00db\u0011SV\u00b8\u0092\u008d\u00ea\u00d4".length();
                                    var25_12 = 40;
                                    var24_13 = -1;
lbl40:
                                    // WatermarkWidget sources

                                    while (true) {
                                        ReflectionUtil157 = ++var24_13;
                                        EnumHolder136 = var26_10.substring(ReflectionUtil157, ReflectionUtil157 + var25_12);
                                        EnumHolder137 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl45:
                                // 1 sources

                                while (true) {
                                    var29_8[var27_9++] = Notifier.b(var30_14).intern();
                                    if ((var24_13 += var25_12) < var28_11) {
                                        var25_12 = var26_10.charAt(var24_13);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_14 = var22_6.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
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
                        Notifier.ab = var29_8;
                        Notifier.fb = new String[131];
                        Notifier.jb = new HashMap<K, V>(13);
                        var11_15 = Cipher.getInstance("DES/CBC/NoPadding");
                        RenderUtil08 = SecretKeyFactory.getInstance("DES");
                        ItemUtil10 = new byte[8];
                        v10 = ItemUtil10;
                        ItemUtil10[0] = (byte)(var31 >>> 56);
                        for (var12_16 = 1; var12_16 < 8; ++var12_16) {
                            v10 = v10;
                            v10[var12_16] = (byte)(var31 << var12_16 * 8 >>> 56);
                        }
                        var11_15.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                        var17_17 = new long[60];
                        var14_18 = 0;
                        var15_19 = "\u00f0O\u00ef\u00e0O\u0006\u00eb\u009d\u00a3F\u00ca\u00d0\u00cf\u0012\u00ca\u00e5}0\u009anl\u000b6\u008e}XpE\"\u00bd\u00a4\u009fu\u009c\u001a[\u00c3\u0087=\u00fc\u001eN\u0094ZY\u00f1\u00cb\u0005\u00b8\u00ff\u00ef'\u00bf+z\u0080\u00afn\u00c7\u00a6\u0083\u00be\u00d3\u00de\u00d85\u0082\u0093W+\u001e\u009a\u00e0\u00e1\u000f\u00cf\u00da\u00a7\u000e\u00e0\u008c\u00e5\u00b9n\u0084\u00ed\u00a7V\u001ab\u00a7\u00ae!/\u00da\u00d9r\u0005\u009e\u00ac\u00af\u00ccR\u00e5=C$\u00be\u00a4\u00f1n8Q\u0017\u00cc8\u00b1z\u00c1\u00de\u009a\u009eU\u00de N\u00ce\u0097Y\u00c2J\u00b8\u00ce\u0014\u0015\u00a7m)\u00a9\u00d2\u00d76\u00db\u0088q8\u0019+\u00cfC\u00c8X\u00ea\u00d1\u00ea3\u00cc\u00e1\u00a5\t\u00bd\u00e9#\u001aZ\u0000\u0010\u00b3\u00d0\u00e2\u0017(Y\u00c5\u00d9\u00adP^\u0006\u00ff\u000f2\u0098\u00a44\u00f0\u00ea\u0013Li\u00eas\u00866\u008c\u001f{#\u00b9#\u00c1\u00bcD\u00faW\u00e8&3\u00ee\u00f4\u00c2\u00ff\u00ce(T\u00bc\u00ee\u00fdt\u00ab\u00ba1{\u008adGX^\u00ae[K\u0093*\u0005\u00cf0J\u0006\u00d3\u00c6tg\u00bfKM\u00a0\u008a\f\u0084\u00bbt\u0083\u00f6\u00119\u00d4\u00c6\u00b1\u00c0,\u00a9\u00f3f\u00c4@\r\u0000\u00bb'^\u00da1\u00c5\u00ca\u001b\u00df\u009a4k_#\u00a6\u0019\u00ae\u00b6\u00e8,\u00dc#F,vi\u000b\u00a9{\u0088\n\u000e\u0000\u00e6\u00eb\u00b7A\u00e8\u00e0\u00adQ>\u00e0]\u00e4jC\u00de\u00920\u00ba\u00b9\u00a5XkKM\u00c9\u0004v\u00b8X\u00b3\u00a1^\u00a8\u0089\u00a0\u00ce\u0091\u009e\u00e0^+WatermarkWidget\fM\u00e6T{u\u009b\u001f\u00b1O\u009f\u0018\u00e5j\u001d~\u00da\u0011\"U\u00b9w\u00e8\u00f2\u00f3J\u00b4VA\u00ffA`P3\u0095\u00ac\u001a\u0099\u00929\u00ed6\u00a5G\u0080\u0092d\u00c8\u00b3\u0001X\u0011\u0083\u000b\u00fc\u0080\u0088\u008b\u00a0h\u0007\u00d2\u0091\u0098R\u009e\u0007\u00a20\u0092 \u00ae\u00c0\u00cd\u0088-\u00c4\u00af\u0004\u00ce=K\u0006\u00b0\u00faj\u0016\u00a3\u00b4\u00034b\u00bb\u00ad\u00c7\u0006\u00ae\u0084\u000b\u00ef\u0091Y\u00a9\u00e9\u00dcNy\u00fap\u00bd\u0015!\u0096\u0094\u00d7\u00e2+\u008f\u0080G\u00e4J";
                        var16_20 = "\u00f0O\u00ef\u00e0O\u0006\u00eb\u009d\u00a3F\u00ca\u00d0\u00cf\u0012\u00ca\u00e5}0\u009anl\u000b6\u008e}XpE\"\u00bd\u00a4\u009fu\u009c\u001a[\u00c3\u0087=\u00fc\u001eN\u0094ZY\u00f1\u00cb\u0005\u00b8\u00ff\u00ef'\u00bf+z\u0080\u00afn\u00c7\u00a6\u0083\u00be\u00d3\u00de\u00d85\u0082\u0093W+\u001e\u009a\u00e0\u00e1\u000f\u00cf\u00da\u00a7\u000e\u00e0\u008c\u00e5\u00b9n\u0084\u00ed\u00a7V\u001ab\u00a7\u00ae!/\u00da\u00d9r\u0005\u009e\u00ac\u00af\u00ccR\u00e5=C$\u00be\u00a4\u00f1n8Q\u0017\u00cc8\u00b1z\u00c1\u00de\u009a\u009eU\u00de N\u00ce\u0097Y\u00c2J\u00b8\u00ce\u0014\u0015\u00a7m)\u00a9\u00d2\u00d76\u00db\u0088q8\u0019+\u00cfC\u00c8X\u00ea\u00d1\u00ea3\u00cc\u00e1\u00a5\t\u00bd\u00e9#\u001aZ\u0000\u0010\u00b3\u00d0\u00e2\u0017(Y\u00c5\u00d9\u00adP^\u0006\u00ff\u000f2\u0098\u00a44\u00f0\u00ea\u0013Li\u00eas\u00866\u008c\u001f{#\u00b9#\u00c1\u00bcD\u00faW\u00e8&3\u00ee\u00f4\u00c2\u00ff\u00ce(T\u00bc\u00ee\u00fdt\u00ab\u00ba1{\u008adGX^\u00ae[K\u0093*\u0005\u00cf0J\u0006\u00d3\u00c6tg\u00bfKM\u00a0\u008a\f\u0084\u00bbt\u0083\u00f6\u00119\u00d4\u00c6\u00b1\u00c0,\u00a9\u00f3f\u00c4@\r\u0000\u00bb'^\u00da1\u00c5\u00ca\u001b\u00df\u009a4k_#\u00a6\u0019\u00ae\u00b6\u00e8,\u00dc#F,vi\u000b\u00a9{\u0088\n\u000e\u0000\u00e6\u00eb\u00b7A\u00e8\u00e0\u00adQ>\u00e0]\u00e4jC\u00de\u00920\u00ba\u00b9\u00a5XkKM\u00c9\u0004v\u00b8X\u00b3\u00a1^\u00a8\u0089\u00a0\u00ce\u0091\u009e\u00e0^+WatermarkWidget\fM\u00e6T{u\u009b\u001f\u00b1O\u009f\u0018\u00e5j\u001d~\u00da\u0011\"U\u00b9w\u00e8\u00f2\u00f3J\u00b4VA\u00ffA`P3\u0095\u00ac\u001a\u0099\u00929\u00ed6\u00a5G\u0080\u0092d\u00c8\u00b3\u0001X\u0011\u0083\u000b\u00fc\u0080\u0088\u008b\u00a0h\u0007\u00d2\u0091\u0098R\u009e\u0007\u00a20\u0092 \u00ae\u00c0\u00cd\u0088-\u00c4\u00af\u0004\u00ce=K\u0006\u00b0\u00faj\u0016\u00a3\u00b4\u00034b\u00bb\u00ad\u00c7\u0006\u00ae\u0084\u000b\u00ef\u0091Y\u00a9\u00e9\u00dcNy\u00fap\u00bd\u0015!\u0096\u0094\u00d7\u00e2+\u008f\u0080G\u00e4J".length();
                        var13_21 = 0;
                        while (true) {
                            var18_22 = var15_19.substring(var13_21, var13_21 += 8).getBytes("ISO-8859-1");
                            v11 = var17_17;
                            v12 = var14_18++;
                            v13 = ((long)var18_22[0] & 255L) << 56 | ((long)var18_22[1] & 255L) << 48 | ((long)var18_22[WatermarkWidget] & 255L) << 40 | ((long)var18_22[3] & 255L) << 32 | ((long)var18_22[4] & 255L) << 24 | ((long)var18_22[5] & 255L) << 16 | ((long)var18_22[6] & 255L) << 8 | (long)var18_22[7] & 255L;
                            v14 = -1;
                            break block23;
                            break;
                        }
lbl84:
                        // 1 sources

                        while (true) {
                            v11[v12] = v15;
                            if (var13_21 < var16_20) ** continue;
                            var15_19 = "!\u0016,;\u00e9>\u00f1\u00a0\u00cdr\u0000R\u00ed(R\u00dc";
                            var16_20 = "!\u0016,;\u00e9>\u00f1\u00a0\u00cdr\u0000R\u00ed(R\u00dc".length();
                            var13_21 = 0;
                            while (true) {
                                var18_22 = var15_19.substring(var13_21, var13_21 += 8).getBytes("ISO-8859-1");
                                v11 = var17_17;
                                v12 = var14_18++;
                                v13 = ((long)var18_22[0] & 255L) << 56 | ((long)var18_22[1] & 255L) << 48 | ((long)var18_22[WatermarkWidget] & 255L) << 40 | ((long)var18_22[3] & 255L) << 32 | ((long)var18_22[4] & 255L) << 24 | ((long)var18_22[5] & 255L) << 16 | ((long)var18_22[6] & 255L) << 8 | (long)var18_22[7] & 255L;
                                v14 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl97:
                        // 1 sources

                        while (true) {
                            v11[v12] = v15;
                            if (var13_21 < var16_20) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_23 = v13;
                    var21_24 = var11_15.doFinal(new byte[]{(byte)(var19_23 >>> 56), (byte)(var19_23 >>> 48), (byte)(var19_23 >>> 40), (byte)(var19_23 >>> 32), (byte)(var19_23 >>> 24), (byte)(var19_23 >>> 16), (byte)(var19_23 >>> 8), (byte)var19_23});
                    v15 = ((long)var21_24[0] & 255L) << 56 | ((long)var21_24[1] & 255L) << 48 | ((long)var21_24[WatermarkWidget] & 255L) << 40 | ((long)var21_24[3] & 255L) << 32 | ((long)var21_24[4] & 255L) << 24 | ((long)var21_24[5] & 255L) << 16 | ((long)var21_24[6] & 255L) << 8 | (long)var21_24[7] & 255L;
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
                Notifier.hb = var17_17;
                Notifier.ib = new Integer[60];
                Notifier.pb = new HashMap<K, V>(13);
                var0_25 = Cipher.getInstance("DES/CBC/NoPadding");
                v16 = SecretKeyFactory.getInstance("DES");
                v17 = new byte[8];
                v18 = v17;
                v17[0] = (byte)(var31 >>> 56);
                for (var1_26 = 1; var1_26 < 8; ++var1_26) {
                    v18 = v18;
                    v18[var1_26] = (byte)(var31 << var1_26 * 8 >>> 56);
                }
                var0_25.init(WatermarkWidget, (Key)v16.generateSecret(new DESKeySpec(v18)), new IvParameterSpec(new byte[8]));
                var6_27 = new long[3];
                var3_28 = 0;
                var4_29 = "\u0014\r\u00c2\u00dal\u0094<\u00b2(\u00dc;\u00b0\u0087Q\u001br\u00c9B\u0093\u0081\u0013.\u008cr";
                var5_30 = "\u0014\r\u00c2\u00dal\u0094<\u00b2(\u00dc;\u00b0\u0087Q\u001br\u00c9B\u0093\u0081\u0013.\u008cr".length();
                var2_31 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl132:
                // 1 sources

                while (true) {
                    var6_27[v19] = ((long)var10_34[0] & 255L) << 56 | ((long)var10_34[1] & 255L) << 48 | ((long)var10_34[WatermarkWidget] & 255L) << 40 | ((long)var10_34[3] & 255L) << 32 | ((long)var10_34[4] & 255L) << 24 | ((long)var10_34[5] & 255L) << 16 | ((long)var10_34[6] & 255L) << 8 | (long)var10_34[7] & 255L;
                    if (var2_31 < var5_30) ** continue;
                    break block26;
                    break;
                }
            }
            var7_32 = var4_29.substring(var2_31, var2_31 += 8).getBytes("ISO-8859-1");
            v19 = var3_28++;
            var8_33 = ((long)var7_32[0] & 255L) << 56 | ((long)var7_32[1] & 255L) << 48 | ((long)var7_32[WatermarkWidget] & 255L) << 40 | ((long)var7_32[3] & 255L) << 32 | ((long)var7_32[4] & 255L) << 24 | ((long)var7_32[5] & 255L) << 16 | ((long)var7_32[6] & 255L) << 8 | (long)var7_32[7] & 255L;
            var10_34 = var0_25.doFinal(new byte[]{(byte)(var8_33 >>> 56), (byte)(var8_33 >>> 48), (byte)(var8_33 >>> 40), (byte)(var8_33 >>> 32), (byte)(var8_33 >>> 24), (byte)(var8_33 >>> 16), (byte)(var8_33 >>> 8), (byte)var8_33});
            ** while (true)
        }
        Notifier.obfMemberA = var6_27;
        Notifier.Reach = new Long[3];
        5071907665394570749L ^ var31;
        var43_35 = new KProperty[18];
        2538192931237336308L ^ var31;
        614113298829140715L ^ var31;
        var43_35[0] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "totemPops", "getTotemPops()Z", 0));
        2375106133003029147L ^ var31;
        8562196760774337148L ^ var31;
        var43_35[1] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "lowArmor", "getLowArmor()Z", 0));
        7368731276603441156L ^ var31;
        4611584313493177136L ^ var31;
        var43_35[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "rangeEnter", "getRangeEnter()Z", 0));
        3947043796168482689L ^ var31;
        3961264802537765836L ^ var31;
        var43_35[3] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "rangeLeave", "getRangeLeave()Z", 0));
        6318839853280783905L ^ var31;
        767634182364458808L ^ var31;
        var43_35[4] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "lag", "getLag()Z", 0));
        4238626782550811791L ^ var31;
        4867854779286042322L ^ var31;
        var43_35[5] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "rubberBand", "getRubberBand()Z", 0));
        719918359309978616L ^ var31;
        7147732108340705669L ^ var31;
        4050955401846652262L ^ var31;
        var43_35[6] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "stash", "getStash()Z", 0));
        2501047418917924468L ^ var31;
        1529705686271217730L ^ var31;
        3686740253581637501L ^ var31;
        var43_35[7] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "minChests", "getMinChests()I", 0));
        7649987134658995556L ^ var31;
        343961959193735645L ^ var31;
        7490792101679100837L ^ var31;
        var43_35[8] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "minShulkers", "getMinShulkers()I", 0));
        6965795578438336388L ^ var31;
        3519338282251425455L ^ var31;
        4673503606532701017L ^ var31;
        var43_35[9] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "mention", "getMention()Z", 0));
        1144091037772545542L ^ var31;
        3585606070189220242L ^ var31;
        2927745178232422910L ^ var31;
        var43_35[10] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "pastEffects", "getPastEffects()Lsu/catlean/EnumHolder114;", 0));
        7556487058557740689L ^ var31;
        111877828000327866L ^ var31;
        3791309974506313218L ^ var31;
        var43_35[11] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "splashBuff", "getSplashBuff()Lsu/catlean/EnumHolder114;", 0));
        6696342854832742103L ^ var31;
        5966985323258230977L ^ var31;
        4384048456057959471L ^ var31;
        var43_35[12] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "ftBypass", "getFtBypass()Z", 0));
        1192153240884730391L ^ var31;
        161755900087161987L ^ var31;
        4716061281717010554L ^ var31;
        var43_35[13] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "self", "getSelf()Z", 0));
        5469581541233022623L ^ var31;
        8240152423310750156L ^ var31;
        6446962897405075148L ^ var31;
        var43_35[14] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "old", "getOld()Z", 0));
        970249638238570594L ^ var31;
        5272337975225562263L ^ var31;
        7976389171678056036L ^ var31;
        var43_35[15] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "itemCollect", "getItemCollect()Lsu/catlean/EnumHolder114;", 0));
        5481680510035416203L ^ var31;
        3422450948851279765L ^ var31;
        7790292962131467913L ^ var31;
        var43_35[16] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "onlyDon", "getOnlyDon()Z", 0));
        8051439761203046270L ^ var31;
        784809042965060427L ^ var31;
        611382662263800163L ^ var31;
        var43_35[17] = Reflection.property1(new PropertyReference1Impl(Notifier.class, "useTracker", "getUseTracker()Lsu/catlean/EnumHolder114;", 0));
        Notifier.l = var43_35;
        Notifier.O = new Notifier(var35_2);
        2266457693451607875L ^ var31;
        6696342854832742103L ^ var31;
        Notifier.k = SettingFactory.R(Notifier.O, "totem-pops", false, null, null, 12, var41_5, null);
        4459882341801552531L ^ var31;
        6696342854832742103L ^ var31;
        Notifier.P = SettingFactory.R(Notifier.O, "low-armor", false, null, null, 12, var41_5, null);
        2484300511290248878L ^ var31;
        6696342854832742103L ^ var31;
        Notifier.C = SettingFactory.R(Notifier.O, "range-enter", false, null, null, 12, var41_5, null);
        4882481869891499317L ^ var31;
        6696342854832742103L ^ var31;
        Notifier.S = SettingFactory.R(Notifier.O, "range-leave", false, null, null, 12, var41_5, null);
        5116463300599797630L ^ var31;
        6696342854832742103L ^ var31;
        Notifier.Q = SettingFactory.R(Notifier.O, "lag", false, null, null, 12, var41_5, null);
        6735804884887836027L ^ var31;
        6696342854832742103L ^ var31;
        Notifier.Y = SettingFactory.R(Notifier.O, "rubber-band", false, null, null, 12, var41_5, null);
        3994402720972915450L ^ var31;
        6696342854832742103L ^ var31;
        Notifier.q = SettingFactory.R(Notifier.O, "stash", false, null, null, 12, var41_5, null);
        3368740417870238660L ^ var31;
        4263530076025533784L ^ var31;
        7649987134658995556L ^ var31;
        Notifier.A = SettingFactory.o(Notifier.O, "min-chests", 5, new IntRange(0, 100), var33Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Q(), ()Ljava/lang/Boolean;)(), 8, null);
        916193167086996299L ^ var31;
        3355181768012662424L ^ var31;
        7649987134658995556L ^ var31;
        Notifier.B = SettingFactory.o(Notifier.O, "min-shulkers", 0, new IntRange(0, 100), var33Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), 8, null);
        5727363684198174539L ^ var31;
        6696342854832742103L ^ var31;
        Notifier.M = SettingFactory.R(Notifier.O, "mention", false, null, null, 12, var41_5, null);
        5268897488381469514L ^ var31;
        6696342854832742103L ^ var31;
        Notifier.K = SettingFactory.M((ModuleApi)Notifier.O, "past-effects", su.catlean.EnumHolder114.BOTH, null, null, 12, null, var39_4);
        5012344922585278410L ^ var31;
        6696342854832742103L ^ var31;
        Notifier.s = SettingFactory.M((ModuleApi)Notifier.O, "splash-buff", su.catlean.EnumHolder114.BOTH, null, null, 12, null, var39_4);
        5894760300548044344L ^ var31;
        Notifier.X = SettingFactory.R(Notifier.O, "ft-bypass", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, y(), ()Ljava/lang/Boolean;)(), 4, var41_5, null);
        1899983800796135800L ^ var31;
        Notifier.e = SettingFactory.R(Notifier.O, "self", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, j(), ()Ljava/lang/Boolean;)(), 4, var41_5, null);
        4026574829106335002L ^ var31;
        Notifier.T = SettingFactory.R(Notifier.O, "pre-1.21", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, L(), ()Ljava/lang/Boolean;)(), 4, var41_5, null);
        5154531415829732571L ^ var31;
        6696342854832742103L ^ var31;
        Notifier.y = SettingFactory.M((ModuleApi)Notifier.O, "item-collect", su.catlean.EnumHolder114.BOTH, null, null, 12, null, var39_4);
        1404621978385408236L ^ var31;
        Notifier.V = SettingFactory.R(Notifier.O, "only-don", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, K(), ()Ljava/lang/Boolean;)(), 4, var41_5, null);
        7965446001077861910L ^ var31;
        6696342854832742103L ^ var31;
        Notifier.b = SettingFactory.M((ModuleApi)Notifier.O, "use-tracker", su.catlean.EnumHolder114.BOTH, null, null, 12, null, var39_4);
        5554536062782915157L ^ var31;
        2141523735238945200L ^ var31;
        5519371489844044870L ^ var31;
        Notifier.o = new Icon("armor", var37_3, 30, 30);
        4143966552039855728L ^ var31;
        5519371489844044870L ^ var31;
        5519371489844044870L ^ var31;
        Notifier.W = new Icon("empty-armor", var37_3, 30, 30);
        1896485794507242066L ^ var31;
        5519371489844044870L ^ var31;
        5519371489844044870L ^ var31;
        Notifier.z = new Icon("wifi", var37_3, 30, 30);
        3069059158316837383L ^ var31;
        5519371489844044870L ^ var31;
        5519371489844044870L ^ var31;
        Notifier.U = new Icon("wifi-off", var37_3, 30, 30);
        6168421298285607266L ^ var31;
        5519371489844044870L ^ var31;
        5519371489844044870L ^ var31;
        Notifier.d = new Icon("rewind", var37_3, 30, 30);
        6203838242951703649L ^ var31;
        5519371489844044870L ^ var31;
        5519371489844044870L ^ var31;
        Notifier.u = new Icon("loudspeaker", var37_3, 30, 30);
        7908227464213572895L ^ var31;
        5519371489844044870L ^ var31;
        5519371489844044870L ^ var31;
        Notifier.v = new Icon("loudspeaker-empty", var37_3, 30, 30);
        Notifier.g = new ReflectionUtil84();
        Notifier.n = new ReflectionUtil84();
        Notifier.t = new ReflectionUtil84();
        Notifier.I = new ReflectionUtil84();
        Notifier.i = new ReflectionUtil84();
        Notifier.R = new ReflectionUtil84();
        Notifier.J = new ReflectionUtil84();
        Notifier.x = new ReflectionUtil84();
        Notifier.L = new ReflectionUtil84();
        Notifier.r = new ArrayList<E>();
        Notifier.c = new ArrayList<E>();
        Notifier.w = new ConcurrentHashMap<K, V>();
        Notifier.f = (int)Notifier.c("r", (int)32396, (long)(359690598470315729L ^ var31));
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1A30;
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
                throw new RuntimeException("su/catlean/Notifier", exception);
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
            Notifier.fb[n11] = Notifier.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return UniformBuffer[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Notifier.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Notifier" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4B6A;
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
                throw new RuntimeException("su/catlean/Notifier", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Notifier.ib[n11] = n12;
        }
        return PolygonRenderPass[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Notifier.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Notifier" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x60E7;
        if (Reach[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = obfMemberA[n11];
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
                throw new RuntimeException("su/catlean/Notifier", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            Notifier.Reach[n11] = l13;
        }
        return Reach[n11];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = Notifier.d(n10, l10);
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
            throw new RuntimeException("su/catlean/Notifier" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Notifier.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Notifier.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Notifier.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

