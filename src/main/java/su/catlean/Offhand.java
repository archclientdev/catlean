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
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.RenderUtil01;
import su.catlean.api.event.events.network.PostTasksProcessEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.ClickSlotEvent;
import su.catlean.api.event.events.player.PostSyncEvent;
import su.catlean.api.event.events.player.UpdateSelectedSlotEvent;
import su.catlean.api.event.events.render.HotBarRenderEventPost;
import su.catlean.api.event.events.render.HotBarRenderEventPre;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.EnumHolder29;
import su.catlean.ItemUtil;
import su.catlean.EnumHolder31;
import su.catlean.ItemUtil05;
import su.catlean.ReflectionUtil52;
import su.catlean.EntityUtil17;
import su.catlean.ReflectionUtil59;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ItemUtil07;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.MinecraftAccessor;
import su.catlean.EnumHolder90;
import su.catlean.Bind;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.SettingFactory;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReFiller;
import su.catlean.EnumHolder124;
import su.catlean.EntityUtil28;
import su.catlean.NoInteract;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn30;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn36;
import su.catlean.LambdaFn37;
import su.catlean.LambdaFn38;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class Offhand
extends ModuleBase {
    @NotNull
    public static final Offhand t;
    static final KProperty[] e;
    @NotNull
    private static final LambdaFn29 m;
    @NotNull
    private static final LambdaFn33 S;
    @NotNull
    private static final LambdaFn33 f;
    @NotNull
    private static final BooleanSetting BA;
    @NotNull
    private static final LambdaFn41 X;
    @NotNull
    private static final BooleanSetting B3;
    @NotNull
    private static final LambdaFn30 N;
    @NotNull
    private static final LambdaFn41 z;
    @NotNull
    private static final LambdaFn36 r;
    @NotNull
    private static final LambdaFn38 W;
    @NotNull
    private static final LambdaFn37 K;
    @NotNull
    private static final LambdaFn37 w;
    @NotNull
    private static final LambdaFn37 d;
    @NotNull
    private static final LambdaFn37 Q;
    @NotNull
    private static final LambdaFn37 M;
    @NotNull
    private static final LambdaFn37 A;
    @NotNull
    private static final LambdaFn37 o;
    @NotNull
    private static final LambdaFn37 i;
    @NotNull
    private static final LambdaFn37 x;
    @NotNull
    private static final BooleanSetting n;
    @NotNull
    private static final BooleanSetting k;
    @NotNull
    private static final BooleanSetting B;
    @NotNull
    private static final LambdaFn41 g;
    @NotNull
    private static final LambdaFn41 l;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final LambdaFn36 BI;
    @NotNull
    private static final BooleanSetting q;
    @NotNull
    private static final BooleanSetting y;
    @NotNull
    private static final BooleanSetting L;
    @NotNull
    private static final BooleanSetting BX;
    @NotNull
    private static final BooleanSetting u;
    @NotNull
    private static final Identifier s;
    @NotNull
    private static final Identifier I;
    @NotNull
    private static ItemStack Bm;
    private static int O;
    private static int b;
    @NotNull
    private static AtomicBoolean P;
    private static int V;
    @NotNull
    private static final ReflectionUtil84 Y;
    @Nullable
    private static ItemStack R;
    private static long J;
    private static float U;
    private static float BV;
    private static float B9;
    private static ModuleBase[] C;
    private static final long CrystalDamageCalc;
    private static final String[] UniformBuffer;
    private static final String[] EnumHolder53;
    private static final Map ODEWc;
    private static final long[] PolygonRenderPass;
    private static final Integer[] jb;
    private static final Map obfMemberC;
    private static final long[] Reach;
    private static final Long[] ClientIdentity;
    private static final Map JsonUtil39;

    private Offhand(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x3EB00A070FAL;
        String[] stringArray = new String[]{Offhand.b("i", (int)3119, (long)(0x7524CEE6C1FC6525L ^ l10)), Offhand.b("i", (int)6330, (long)(0x74DAA6EB83807113L ^ l10))};
        super((String)((Object)Offhand.b("i", (int)16670, (long)(0x727845918E22804L ^ l10))), l11, CategoryRegistry.N(), CollectionsKt.listOf(stringArray));
    }

    private final int W(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0xCDF65140C6CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)m.k((short)n10, this, e[0], (short)n11, n12)).intValue();
    }

    private final float L(long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x25491F809740L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)S.k((short)n10, this, e[1], (short)n11, n12)).floatValue();
    }

    private final float V(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x6B804FBAC449L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)f.k((short)n10, this, e[WatermarkWidget], (short)n11, n12)).floatValue();
    }

    private final boolean fF(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x754435F2F14FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)BA.k((short)n10, this, e[3], (short)n11, n12);
    }

    private final EnumHolder90 j(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7232124EF166L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder90)((Object)X.k((short)n10, this, e[4], (short)n11, n12));
    }

    private final boolean f9(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x42E8B8BDFE78L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)B3.k((short)n10, this, e[5], (short)n11, n12);
    }

    private final Bind i(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x72ECEBFCA891L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)N.k((short)n10, this, e[Offhand.c("q", (int)23204, (long)(0x5B38E41863749DEL ^ l10))], (short)n11, n12);
    }

    private final EnumHolder124 U(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x3159BC412A5FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder124)((Object)z.k((short)n10, this, e[Offhand.c("q", (int)15069, (long)(0x96B657B95F9AB5CL ^ l10))], (short)n11, n12));
    }

    private final SettingGroup k(char c10, long l10) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x61593FB69510L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (SettingGroup)r.k((short)n10, this, e[Offhand.c("q", (int)7751, (long)(0x3809EAD3736AB084L ^ l11))], (short)n11, n12);
    }

    private final ReflectionUtil59 fg(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x6A97F87BD391L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (ReflectionUtil59)W.k((short)n10, this, e[Offhand.c("q", (int)3218, (long)(0x4CC2D7E2C75264D1L ^ l10))], (short)n11, n12);
    }

    private final void P(long l10, ReflectionUtil59 g02) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x3BD6B7F0FD6CL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        W.P(this, n10, e[Offhand.c("q", (int)3218, (long)(0x4CC28CCB1BE0FA36L ^ l10))], (short)n11, g02, (short)n12);
    }

    private final String b(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x55057BD55324L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (String)K.k((short)n10, this, e[Offhand.c("q", (int)31019, (long)(0x1A04EEA47AFD11CCL ^ l11))], (short)n11, n12);
    }

    private final void Z(long l10, String string) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x16BCCA84EC39L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        K.P(this, n10, e[Offhand.c("q", (int)24816, (long)(0x6BF65ACFE22B072DL ^ l10))], (short)n11, string, (short)n12);
    }

    private final String S(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x37FE793A4030L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (String)w.k((short)n10, this, e[Offhand.c("q", (int)27238, (long)(0x1F087B7CB45F91E0L ^ l11))], (short)n11, n12);
    }

    private final void B(String string, long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4F86ACF9730FL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        w.P(this, n10, e[Offhand.c("q", (int)17049, (long)(0x8F4DAA909A23A6BL ^ l10))], (short)n11, string, (short)n12);
    }

    private final String fP(short s10, char c10, int n10) {
        long l10 = ((long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x34C730476FC7L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (String)d.k((short)n11, this, e[Offhand.c("q", (int)10922, (long)(0x1769D742C80FFEBCL ^ l10))], (short)n12, n13);
    }

    private final void h(int n10, char c10, String string, short s10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x66E604EE3D5EL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        d.P(this, n11, e[Offhand.c("q", (int)10922, (long)(0x17698F0B6F9F1C3FL ^ l10))], (short)n12, string, (short)n13);
    }

    private final String c(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x79B01482C5CEL;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 48);
        int n15 = (int)(l11 << 32 >>> 32);
        return (String)Q.k((short)n13, this, e[Offhand.c("q", (int)29667, (long)(0x610DEFDFEE698DC7L ^ l10))], (short)n14, n15);
    }

    private final void l(long l10, String string) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x519A9B6365B7L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Q.P(this, n10, e[Offhand.c("q", (int)20359, (long)(0x53C8D53CCEE5A199L ^ l10))], (short)n11, string, (short)n12);
    }

    private final String f3(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x30CE0186E14BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)M.k((short)n10, this, e[Offhand.c("q", (int)26053, (long)(0x25539E8E0F4CBF78L ^ l10))], (short)n11, n12);
    }

    private final void z(String string, long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x26B685949986L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        M.P(this, n10, e[Offhand.c("q", (int)26053, (long)(0x2553829E186777AFL ^ l10))], (short)n11, string, (short)n12);
    }

    private final String f(int n10, int n11, byte by2) {
        long l10 = ((long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x1CF8AEF6317FL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (String)A.k((short)n12, this, e[Offhand.c("q", (int)13196, (long)(0x4598897AF7C93900L ^ l10))], (short)n13, n14);
    }

    private final void M(long l10, String string) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x5F1F6A6C7182L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        A.P(this, n10, e[Offhand.c("q", (int)14210, (long)(0x72FD688CD665CDC3L ^ l10))], (short)n11, string, (short)n12);
    }

    private final String Y(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x3DEDD5EF7C03L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)o.k((short)n10, this, e[Offhand.c("q", (int)12885, (long)(0x5601E7FF8108F5B8L ^ l10))], (short)n11, n12);
    }

    private final void S(char c10, int n10, short s10, String string) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x1D08FF12C704L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        o.P(this, n11, e[Offhand.c("q", (int)12885, (long)(0x5601CD7238CCFEA5L ^ l10))], (short)n12, string, (short)n13);
    }

    private final String fu(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x52C8F0EC78BCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)i.k((short)n10, this, e[Offhand.c("q", (int)6611, (long)(0x434773879F5ADA8AL ^ l10))], (short)n11, n12);
    }

    private final void P(String string, long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4DDB32E305BCL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        i.P(this, n10, e[Offhand.c("q", (int)13712, (long)(0x58649EFCC4943BD5L ^ l10))], (short)n11, string, (short)n12);
    }

    private final String I(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x216164A76C71L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (String)x.k((short)n11, this, e[Offhand.c("q", (int)13341, (long)(0x55C94F5D2C8763AAL ^ l10))], (short)n12, n13);
    }

    private final void D(long l10, String string) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x6C36B752843FL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        x.P(this, n10, e[Offhand.c("q", (int)27146, (long)(0x1390B59FF3F65E6L ^ l10))], (short)n11, string, (short)n12);
    }

    private final boolean h(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1B45EE7BF45EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n10, this, e[Offhand.c("q", (int)19447, (long)(0x7A303A6C71148462L ^ l10))], (short)n11, n12);
    }

    private final boolean Q(long l10, char c10) {
        long l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x3F4F0ADBB0C5L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)k.k((short)n10, this, e[Offhand.c("q", (int)22381, (long)(0x3AB1A2823F43DC74L ^ l11))], (short)n11, n12);
    }

    private final boolean H(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x378B4E9D5D2CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)B.k((short)n10, this, e[Offhand.c("q", (int)9374, (long)(0x98BF316DDE1C243L ^ l10))], (short)n11, n12);
    }

    private final EnumHolder31 J(int n10, int n11, char c10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x306DE9E05AE4L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder31)((Object)g.k((short)n12, this, e[Offhand.c("q", (int)17964, (long)(0x3575B29C56482708L ^ l10))], (short)n13, n14));
    }

    private final EnumHolder29 w(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x39CAE93260BCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder29)((Object)l.k((short)n10, this, e[Offhand.c("q", (int)15047, (long)(0x2E1E0806EC8D6189L ^ l10))], (short)n11, n12));
    }

    private final boolean fq(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x2EF4651358BAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, e[Offhand.c("q", (int)16827, (long)(0x330213619A90A2C3L ^ l10))], (short)n11, n12);
    }

    private final boolean M(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x685268E7979L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)v.k((short)n10, this, e[Offhand.c("q", (int)32521, (long)(0x1ED505905359BD8BL ^ l10))], (short)n11, n12);
    }

    private final boolean fp(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x5AFB1A174EE9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, e[Offhand.c("q", (int)30157, (long)(0x2B0A62EA301E00D9L ^ l10))], (short)n11, n12);
    }

    private final SettingGroup d(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4C5825466653L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)BI.k((short)n10, this, e[Offhand.c("q", (int)21780, (long)(0x78ACE78CF71D8889L ^ l10))], (short)n11, n12);
    }

    private final boolean f7(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x31B3B827190L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)q.k((short)n10, this, e[Offhand.c("q", (int)16594, (long)(0x66315967E3150A92L ^ l10))], (short)n11, n12);
    }

    private final boolean T(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x6FE402626DD8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)y.k((short)n10, this, e[Offhand.c("q", (int)18325, (long)(0x47FE3998B7B51185L ^ l10))], (short)n11, n12);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x788D5B5E1BB7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)L.k((short)n10, this, e[Offhand.c("q", (int)14940, (long)(0x54D1D4A943EC1A0AL ^ l10))], (short)n11, n12);
    }

    private final boolean C(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x3E47E2AF5AE7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)BX.k((short)n10, this, e[Offhand.c("q", (int)23953, (long)(0x572569D29143BCB7L ^ l10))], (short)n11, n12);
    }

    private final boolean fa(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x38E2243950DAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)u.k((short)n10, this, e[Offhand.c("q", (int)22892, (long)(0xFD2507D14F6B24AL ^ l10))], (short)n11, n12);
    }

    public final int u() {
        return V;
    }

    public final void S(int n10) {
        V = n10;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow
    private final void v(Render2DEvent render2DEvent) {
        int n10;
        int n11;
        int n12;
        long l10;
        block29: {
            List list;
            CallSite callSite;
            int n13;
            block30: {
                CallSite callSite2;
                block25: {
                    Iterable iterable;
                    int n14;
                    block23: {
                        block24: {
                            Offhand t72;
                            long l11;
                            int n15;
                            long l12;
                            block22: {
                                long l14 = l10 = CrystalDamageCalc ^ 0x5E0C6297DAC2L;
                                l14 = l14 ^ 0x4F843ECA3393L;
                                l12 = l14 >>> 16;
                                n15 = (int)(l14 << 48 >>> 48);
                                l11 = l13 ^ 0x5DA5F3E00240L;
                                long l15 = l13 ^ 0x2E14F71CD667L;
                                callSite2 = ReflectionInterop.a("A", (long)-2377387210453014786L, (long)l10);
                                try {
                                    try {
                                        t72 = this;
                                        if (callSite2 != null) break block22;
                                        if (!t72.f9(l15)) return;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2394655647135981947L, (long)l10);
                                    }
                                    t72 = this;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2394655647135981947L, (long)l10);
                                }
                            }
                            try {
                                if (t72.U(l11) != EnumHolder124.CUSTOM) {
                                    return;
                                }
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2394655647135981947L, (long)l10);
                            }
                            n12 = render2DEvent.getContext().getScaledWindowHeight() - Offhand.c("q", (int)29681, (long)(0x2454D402C13FE4AAL ^ l10));
                            n14 = render2DEvent.getContext().getScaledWindowHeight() - Offhand.c("q", (int)11468, (long)(0x585D2FFFBE47BBF2L ^ l10)) - 3;
                            n13 = render2DEvent.getContext().getScaledWindowWidth() / WatermarkWidget - Offhand.c("q", (int)28979, (long)(0x24B97FF03CD0E621L ^ l10)) - Offhand.c("q", (int)25467, (long)(0x6D5C3CF9626D744CL ^ l10));
                            callSite = Offhand.c("q", (int)12550, (long)(0x163BFD7366A0260EL ^ l10));
                            list = this.fY(l12, (short)n15);
                            try {
                                try {
                                    iterable = list;
                                    if (callSite2 != null) break block23;
                                    if (!iterable.isEmpty()) break block24;
                                    return;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2394655647135981947L, (long)l10);
                                }
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2394655647135981947L, (long)l10);
                            }
                        }
                        iterable = list;
                    }
                    List list2 = iterable;
                    boolean bl2 = false;
                    int n16 = 0;
                    for (Object t10 : list2) {
                        block28: {
                            int n17;
                            block26: {
                                int n18;
                                block27: {
                                    n18 = n16++;
                                    try {
                                        try {
                                            n11 = n18;
                                            if (callSite2 != null) break block25;
                                            if (callSite2 != null) break block26;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2394655647135981947L, (long)l10);
                                        }
                                        if (n11 >= 0) break block27;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2394655647135981947L, (long)l10);
                                    }
                                    CollectionsKt.throwIndexOverflow();
                                }
                                n17 = n18;
                            }
                            ItemStack itemStack = (ItemStack)t10;
                            int n19 = n17;
                            boolean bl3 = false;
                            int n20 = n13 - n19 * callSite;
                            try {
                                try {
                                    render2DEvent.getContext().drawGuiTexture(RenderPipelines.GUI_TEXTURED, I, n20, n12, (int)Offhand.c("q", (int)25467, (long)(0x6D5C3CF9626D744CL ^ l10)), (int)Offhand.c("q", (int)18250, (long)(0x5230294EF36D5065L ^ l10)));
                                    if (callSite2 != null || itemStack.isEmpty()) break block28;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2394655647135981947L, (long)l10);
                                }
                                render2DEvent.getContext().drawItem(itemStack, n20 + 3, n14);
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2394655647135981947L, (long)l10);
                            }
                        }
                        if (callSite2 == null) continue;
                        break;
                    }
                    n11 = O;
                }
                try {
                    n10 = list.size();
                    if (callSite2 != null) break block29;
                    if (n11 != n10) break block30;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2394655647135981947L, (long)l10);
                }
                int n21 = O;
                O = n21 + -1;
            }
            int n10 = n13;
            n10 = (list.size() - O - 1) * callSite;
        }
        int n22 = n11 - n10;
        render2DEvent.getContext().drawGuiTexture(RenderPipelines.GUI_TEXTURED, s, n22 - 1, n12, (int)Offhand.c("q", (int)16827, (long)(0x33023410DACCD693L ^ l10)), (int)Offhand.c("q", (int)29681, (long)(0x2454D402C13FE4AAL ^ l10)));
    }

    @Flow
    private final void p(PostTasksProcessEvent postTasksProcessEvent) {
        float f10;
        long l10;
        int n10;
        int n11;
        int n12;
        block7: {
            float f11;
            block8: {
                long l11;
                long l12 = l11 = CrystalDamageCalc ^ 0x79C8BA1157DCL;
                long l13 = l12 ^ 0x6D692A795123L;
                long l14 = l12 ^ 0x1D011BB8D804L;
                long l15 = l12 ^ 0x42EA587B897BL;
                n12 = (int)(l15 >>> 32);
                n11 = (int)(l15 << 32 >>> 48);
                n10 = (int)(l15 << 48 >>> 48);
                l10 = l12 ^ 0x7F094924E9DAL;
                CallSite callSite = ReflectionInterop.a("A", (long)5917717993103731680L, (long)l11);
                try {
                    if (!this.O(l14)) {
                        return;
                    }
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)6042245910712619931L, (long)l11);
                }
                f11 = Mc.f(l13).getHealth() + Mc.f(l13).getAbsorptionAmount();
                try {
                    try {
                        f10 = f11;
                        if (callSite != null) break block7;
                        if (!(f10 < B9)) break block8;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)6042245910712619931L, (long)l11);
                    }
                    BV = U;
                    U = B9 - f11;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)6042245910712619931L, (long)l11);
                }
            }
            f10 = f11;
        }
        B9 = f10;
        this.b(this.x(n12, (short)n11, (short)n10), l10);
    }

    @Flow
    private final void s(PostSyncEvent postSyncEvent) {
        int n10;
        block8: {
            block9: {
                long l10;
                long l11 = l10 = CrystalDamageCalc ^ 0x76F26F9C2BE0L;
                long l12 = l11 ^ 0x6253FFF42D1FL;
                long l13 = l11 ^ 0x40C175095DCCL;
                int n11 = (int)(l13 >>> 48);
                int n12 = (int)(l13 << 16 >>> 48);
                int n13 = (int)(l13 << 32 >>> 32);
                long l14 = l11 ^ 0x2FC3CAF98F94L;
                long l15 = l14 >>> 8;
                int n14 = (int)(l14 << 56 >>> 56);
                CallSite callSite = ReflectionInterop.a("A", (long)3324775912099010524L, (long)l10);
                try {
                    try {
                        try {
                            try {
                                n10 = this.v(l15, (byte)n14);
                                if (callSite != null) break block8;
                                if (n10 == 0) break block9;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3451535904883634087L, (long)l10);
                            }
                            n10 = Mc.f(l12).isUsingItem() ? 1 : 0;
                            if (callSite != null) break block8;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3451535904883634087L, (long)l10);
                        }
                        if (n10 != 0) break block9;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3451535904883634087L, (long)l10);
                    }
                    MinecraftClient minecraftClient = Mc.H((short)n11, (short)n12, n13);
                    Intrinsics.checkNotNull(minecraftClient, (String)((Object)Offhand.b("i", (int)21836, (long)(0x25A808A3438E4334L ^ l10))));
                    ((MinecraftAccessor)minecraftClient).idoItemUse();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3451535904883634087L, (long)l10);
                }
            }
            n10 = V;
        }
        int n15 = n10;
        V = n15 + -1;
    }

    @Flow
    private final void R(ReceivePacket receivePacket) {
        block23: {
            byte by2;
            long l10;
            long l11;
            block26: {
                CallSite callSite;
                long l12;
                int n10;
                int n11;
                int n12;
                block25: {
                    MinecraftClient minecraftClient;
                    long l13;
                    block24: {
                        long l14 = l11 = CrystalDamageCalc ^ 0x520803B4FC7FL;
                        long l15 = l14 ^ 0x26B24159BF35L;
                        n12 = (int)(l15 >>> 48);
                        n11 = (int)(l15 << 16 >>> 32);
                        n10 = (int)(l15 << 48 >>> 48);
                        l12 = l14 ^ 0x46A993DCFA80L;
                        long l16 = l14 ^ 0x643B19218A53L;
                        int n13 = (int)(l16 >>> 48);
                        int n14 = (int)(l16 << 16 >>> 48);
                        int n15 = (int)(l16 << 32 >>> 32);
                        l10 = l14 ^ 0x5598E0E35642L;
                        l13 = l14 ^ 0x667D080C77DBL;
                        callSite = ReflectionInterop.a("A", (long)-451240766270406589L, (long)l11);
                        try {
                            try {
                                try {
                                    if (!(receivePacket.getPacket() instanceof EntityStatusS2CPacket)) break block23;
                                    minecraftClient = Mc.H((short)n13, (short)n14, n15);
                                    if (callSite != null) break block24;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-542273206821537736L, (long)l11);
                                }
                                if (minecraftClient.player == null) break block23;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-542273206821537736L, (long)l11);
                            }
                            minecraftClient = Mc.H((short)n13, (short)n14, n15);
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-542273206821537736L, (long)l11);
                        }
                    }
                    try {
                        try {
                            try {
                                if (minecraftClient.world == null) break block23;
                                by2 = this.M(l13);
                                if (callSite != null) break block25;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-542273206821537736L, (long)l11);
                            }
                            if (by2 == 0) break block23;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-542273206821537736L, (long)l11);
                        }
                        by2 = ((EntityStatusS2CPacket)receivePacket.getPacket()).getStatus();
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-542273206821537736L, (long)l11);
                    }
                }
                try {
                    block27: {
                        try {
                            try {
                                try {
                                    if (callSite != null) break block26;
                                    if (by2 == 3) break block27;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-542273206821537736L, (long)l11);
                                }
                                by2 = ((EntityStatusS2CPacket)receivePacket.getPacket()).getStatus();
                                if (callSite != null) break block26;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-542273206821537736L, (long)l11);
                            }
                            if (by2 != Offhand.c("q", (int)16413, (long)(0x14AA96F001FDF1A6L ^ l11))) break block23;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-542273206821537736L, (long)l11);
                        }
                    }
                    by2 = (byte)(Intrinsics.areEqual(((EntityStatusS2CPacket)receivePacket.getPacket()).getEntity((World)Mc.i((char)n12, n11, (short)n10)), Mc.f(l12)) ? 1 : 0);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-542273206821537736L, (long)l11);
                }
            }
            try {
                if (by2 != 0) {
                    this.r(l10);
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-542273206821537736L, (long)l11);
            }
        }
    }

    @Flow
    private final void x(UpdateSelectedSlotEvent updateSelectedSlotEvent) {
        block52: {
            block64: {
                int n10;
                block68: {
                    List list;
                    block69: {
                        int n11;
                        CallSite callSite;
                        long l10;
                        block67: {
                            int n12;
                            block65: {
                                int n13;
                                int n14;
                                block66: {
                                    block62: {
                                        block63: {
                                            int n15;
                                            block58: {
                                                Collection collection;
                                                int n16;
                                                int n17;
                                                int n18;
                                                block56: {
                                                    List list2;
                                                    block57: {
                                                        Iterable iterable;
                                                        block54: {
                                                            block55: {
                                                                Offhand t72;
                                                                int n19;
                                                                long l11;
                                                                block53: {
                                                                    long l12;
                                                                    long l13;
                                                                    block51: {
                                                                        int n20;
                                                                        long l14;
                                                                        block49: {
                                                                            long l15;
                                                                            block50: {
                                                                                block48: {
                                                                                    block47: {
                                                                                        long l16 = l10 = CrystalDamageCalc ^ 0x566A71043353L;
                                                                                        l13 = l16 ^ 0x19691CE4970EL;
                                                                                        l15 = l16 ^ 0x42CBE16C35ACL;
                                                                                        long l17 = l16 ^ 0x47E22D59DA02L;
                                                                                        l11 = l17 >>> 16;
                                                                                        n19 = (int)(l17 << 48 >>> 48);
                                                                                        l14 = l16 ^ 0x55C3E073EBD1L;
                                                                                        long l18 = l16 ^ 0x60596B91457FL;
                                                                                        n18 = (int)(l18 >>> 48);
                                                                                        n17 = (int)(l18 << 16 >>> 48);
                                                                                        n16 = (int)(l18 << 32 >>> 32);
                                                                                        long l19 = l16 ^ 0x32A3D0ADBC8BL;
                                                                                        l12 = l16 ^ 0x1676B7CE691FL;
                                                                                        callSite = ReflectionInterop.a("A", (long)3931882767393476463L, (long)l10);
                                                                                        try {
                                                                                            try {
                                                                                                n20 = this.O(l19);
                                                                                                if (callSite != null) break block47;
                                                                                                if (n20 == 0) break block48;
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                                            }
                                                                                            n20 = P.get();
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        if (callSite != null) break block49;
                                                                                        if (n20 == 0) break block50;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                                    }
                                                                                }
                                                                                return;
                                                                            }
                                                                            n20 = Mc.f(l15).getInventory().getSelectedSlot();
                                                                        }
                                                                        n14 = n20;
                                                                        try {
                                                                            try {
                                                                                t72 = this;
                                                                                if (callSite != null) break block51;
                                                                                if (t72.U(l14) != EnumHolder124.CUSTOM) break block52;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                            }
                                                                            t72 = this;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (callSite != null) break block53;
                                                                            if (!RenderUtil01.O(t72.i(l12).y(), l13)) break block52;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                        }
                                                                        t72 = this;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                    }
                                                                }
                                                                list = t72.fY(l11, (short)n19);
                                                                try {
                                                                    try {
                                                                        iterable = list;
                                                                        if (callSite != null) break block54;
                                                                        if (!iterable.isEmpty()) break block55;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                    }
                                                                    return;
                                                                }
                                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                }
                                                            }
                                                            iterable = new IntRange(0, (int)Offhand.c("q", (int)7751, (long)(0x38098A697A00E0EFL ^ l10)));
                                                        }
                                                        list2 = iterable;
                                                        n13 = 0;
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        collection = list2;
                                                                        if (callSite != null) break block56;
                                                                        if (!(collection instanceof Collection)) break block57;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                    }
                                                                    collection = list2;
                                                                    if (callSite != null) break block56;
                                                                }
                                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                }
                                                                if (!collection.isEmpty()) break block57;
                                                            }
                                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                            }
                                                            n15 = 0;
                                                            break block58;
                                                        }
                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                        }
                                                    }
                                                    collection = list2;
                                                }
                                                Iterator iterator2 = collection.iterator();
                                                block44: while (iterator2.hasNext()) {
                                                    int n21;
                                                    int n22 = n21 = ((IntIterator)iterator2).nextInt();
                                                    boolean bl2 = false;
                                                    boolean bl3 = Mc.H((short)((short)n18), (short)((short)n17), (int)n16).options.hotbarKeys[n22].wasPressed();
                                                    do {
                                                        block60: {
                                                            if (callSite == null) {
                                                                block61: {
                                                                    block59: {
                                                                        try {
                                                                            try {
                                                                                if (bl3) break block59;
                                                                                bl3 = Mc.H((short)((short)n18), (short)((short)n17), (int)n16).options.hotbarKeys[n22].isPressed();
                                                                                if (callSite != null) break block60;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                            }
                                                                            if (!bl3) break block61;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                                        }
                                                                    }
                                                                    bl3 = true;
                                                                    break block60;
                                                                }
                                                                bl3 = false;
                                                            }
                                                        }
                                                        if (!bl3) continue block44;
                                                        boolean bl4 = true;
                                                    } while (callSite != null);
                                                    break block58;
                                                }
                                                n15 = 0;
                                            }
                                            int n23 = n15;
                                            try {
                                                try {
                                                    n11 = n23;
                                                    if (callSite != null) break block62;
                                                    if (n11 == 0) break block63;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                                }
                                                O = updateSelectedSlotEvent.getSlot() % list.size();
                                                if (callSite == null) break block64;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                            }
                                        }
                                        n11 = n13 = updateSelectedSlotEvent.getSlot();
                                    }
                                    try {
                                        try {
                                            n12 = (n14 + 1) % Offhand.c("q", (int)3218, (long)(0x4CC2BC9609F5723BL ^ l10));
                                            if (callSite != null) break block65;
                                            if (n11 != n12) break block66;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                        }
                                        n11 = 1;
                                        break block67;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                    }
                                }
                                try {
                                    n11 = n13;
                                    if (callSite != null) break block67;
                                    n12 = (n14 + Offhand.c("q", (int)7751, (long)(0x38098A697A00E0EFL ^ l10))) % Offhand.c("q", (int)3218, (long)(0x4CC2BC9609F5723BL ^ l10));
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                                }
                            }
                            n11 = n11 == n12 ? -1 : 0;
                        }
                        int n24 = n11;
                        try {
                            try {
                                n10 = n24;
                                if (callSite != null) break block68;
                                if (n10 == 0) break block69;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                            }
                            n10 = this.Z(O + n24, list.size());
                            break block68;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3987217316940117780L, (long)l10);
                        }
                    }
                    n10 = this.Z(updateSelectedSlotEvent.getSlot(), list.size());
                }
                O = n10;
            }
            updateSelectedSlotEvent.cancel();
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void J(ClickSlotEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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
    private final void O(HotBarRenderEventPre hotBarRenderEventPre) {
        block9: {
            Offhand t72;
            long l10;
            long l11;
            long l12;
            block10: {
                long l13 = l12 = CrystalDamageCalc ^ 0x450885443DB6L;
                l11 = l13 ^ 0x51A9152C3B49L;
                long l14 = l13 ^ 0x733B9FD14B9AL;
                int n10 = (int)(l14 >>> 48);
                int n11 = (int)(l14 << 16 >>> 48);
                int n12 = (int)(l14 << 32 >>> 32);
                long l15 = l13 ^ 0x46A11433E534L;
                l10 = l13 ^ 0x351010CF3113L;
                CallSite callSite = ReflectionInterop.a("A", (long)4068379842921873802L, (long)l12);
                try {
                    try {
                        try {
                            if (Mc.H((short)n10, (short)n11, n12).getCameraEntity() == null) break block9;
                            t72 = this;
                            if (callSite != null) break block10;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4156930640899504625L, (long)l12);
                        }
                        if (t72.U(l15) != EnumHolder124.CUSTOM) break block9;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4156930640899504625L, (long)l12);
                    }
                    t72 = this;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4156930640899504625L, (long)l12);
                }
            }
            try {
                if (t72.f9(l10)) {
                    ItemStack itemStack = Mc.f(l11).getOffHandStack();
                    Intrinsics.checkNotNullExpressionValue(itemStack, (String)((Object)Offhand.b("i", (int)4571, (long)(0x61D7E0F55629911AL ^ l12))));
                    Bm = itemStack;
                    Mc.f(l11).setStackInHand(Hand.OFF_HAND, ItemStack.EMPTY);
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4156930640899504625L, (long)l12);
            }
        }
    }

    @Flow
    private final void d(HotBarRenderEventPost hotBarRenderEventPost) {
        block9: {
            Offhand t72;
            long l10;
            long l11;
            long l12;
            block10: {
                long l13 = l12 = CrystalDamageCalc ^ 0x3EAC148C6998L;
                l11 = l13 ^ 0x2A0D84E46F67L;
                long l14 = l13 ^ 0x89F0E191FB4L;
                int n10 = (int)(l14 >>> 48);
                int n11 = (int)(l14 << 16 >>> 48);
                int n12 = (int)(l14 << 32 >>> 32);
                long l15 = l13 ^ 0x3D0585FBB11AL;
                l10 = l13 ^ 0x4EB48107653DL;
                CallSite callSite = ReflectionInterop.a("A", (long)7808030426609456548L, (long)l12);
                try {
                    try {
                        try {
                            if (Mc.H((short)n10, (short)n11, n12).getCameraEntity() == null) break block9;
                            t72 = this;
                            if (callSite != null) break block10;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7898779109667909087L, (long)l12);
                        }
                        if (t72.U(l15) != EnumHolder124.CUSTOM) break block9;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7898779109667909087L, (long)l12);
                    }
                    t72 = this;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7898779109667909087L, (long)l12);
                }
            }
            try {
                if (t72.f9(l10)) {
                    Mc.f(l11).setStackInHand(Hand.OFF_HAND, Bm);
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7898779109667909087L, (long)l12);
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void r(long var1Fixall) {
        block107: {
            block104: {
                block106: {
                    block105: {
                        block103: {
                            block109: {
                                block98: {
                                    block102: {
                                        block101: {
                                            block99: {
                                                block100: {
                                                    block97: {
                                                        block108: {
                                                            block96: {
                                                                block95: {
                                                                    block94: {
                                                                        block92: {
                                                                            block93: {
                                                                                block91: {
                                                                                    block90: {
                                                                                        block88: {
                                                                                            block89: {
                                                                                                block85: {
                                                                                                    block87: {
                                                                                                        block86: {
                                                                                                            block83: {
                                                                                                                block84: {
                                                                                                                    block81: {
                                                                                                                        block82: {
                                                                                                                            block79: {
                                                                                                                                block80: {
                                                                                                                                    EnumHolder135 = var1Fixall = Offhand.ab ^ var1Fixall;
                                                                                                                                    var3_2 = EnumHolder135 ^ 51671377343736L;
                                                                                                                                    var5_3 = EnumHolder135 ^ 130052042893367L;
                                                                                                                                    Proxy = EnumHolder135 ^ 26326353607889L;
                                                                                                                                    var7_4 = (int)(Proxy >>> 32);
                                                                                                                                    var8_5 = (int)(Proxy << 32 >>> 48);
                                                                                                                                    var9_6 = (int)(Proxy << 48 >>> 48);
                                                                                                                                    var10_7 = EnumHolder135 ^ 104119132587842L;
                                                                                                                                    var12_8 = EnumHolder135 ^ 129819703520091L;
                                                                                                                                    var14_9 = EnumHolder135 ^ 105440454299635L;
                                                                                                                                    var17_10 = EntityUtil28.h(EntityUtil28.o, null, 1, var14_9, null);
                                                                                                                                    var16_11 = ReflectionInterop.a("A", (long)-6121537548334771468L, (long)var1Fixall);
                                                                                                                                    var18_12 = EntityUtil28.o.e(var3_2);
                                                                                                                                    var19_13 = EntityUtil28.o.V();
                                                                                                                                    var20_14 = Mc.Z() - Offhand.J;
                                                                                                                                    ShaderManager = Items.TOTEM_OF_UNDYING;
                                                                                                                                    Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)Offhand.b("i", (int)10556, (long)(8559173968221321770L ^ var1Fixall)));
                                                                                                                                    var22_15 = ItemUtil.v(ItemUtil.I, ShaderManager, false, WatermarkWidget, null, var10_7);
                                                                                                                                    var23_16 = Intrinsics.areEqual(Mc.f(var5_3).getMainHandStack().getItem(), Items.TOTEM_OF_UNDYING);
                                                                                                                                    var24_17 = Intrinsics.areEqual(Mc.f(var5_3).getMainHandStack().getItem(), Items.TOTEM_OF_UNDYING);
                                                                                                                                    var25_18 = Intrinsics.areEqual(Mc.f(var5_3).getOffHandStack().getItem(), Items.TOTEM_OF_UNDYING);
                                                                                                                                    var26_19 = "";
                                                                                                                                    try {
                                                                                                                                        Internal36 = var24_17;
                                                                                                                                        if (var16_11 != null) break block79;
                                                                                                                                        if (!Internal36) break block80;
                                                                                                                                    }
                                                                                                                                    catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                                                    }
                                                                                                                                    var26_19 = (String)var26_19 + (String)Offhand.b("i", (int)22025, (long)(8571302398412571996L ^ var1Fixall));
                                                                                                                                }
                                                                                                                                Internal36 = var25_18;
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                EnumHolder136 = var16_11;
                                                                                                                                if (var1Fixall >= 0L) {
                                                                                                                                    if (EnumHolder136 != null) break block81;
                                                                                                                                    if (!Internal36) break block82;
                                                                                                                                }
                                                                                                                                ** GOTO lbl51
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                                                                                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                                            }
                                                                                                                            var26_19 = (String)var26_19 + (String)Offhand.b("i", (int)3148, (long)(8830811159739375375L ^ var1Fixall));
                                                                                                                        }
                                                                                                                        Internal36 = var23_16;
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        EnumHolder136 = var16_11;
lbl51:
                                                                                                                        // WatermarkWidget sources

                                                                                                                        if (EnumHolder136 != null) break block83;
                                                                                                                        if (!Internal36) break block84;
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                                    }
                                                                                                                    var26_19 = (String)var26_19 + (String)Offhand.b("i", (int)28198, (long)(2338535436089687432L ^ var1Fixall));
                                                                                                                }
                                                                                                                Internal36 = false;
                                                                                                            }
                                                                                                            var27_20 = Internal36;
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        RenderUtil08 = var17_10;
                                                                                                                                        if (var16_11 != null) break block85;
                                                                                                                                        if (RenderUtil08 > Offhand.c("q", (int)30843, (long)(1619431275160443735L ^ var1Fixall))) break block86;
                                                                                                                                    }
                                                                                                                                    catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                                                    }
                                                                                                                                    cfr_temp_0 = var18_12 - 5.0f;
                                                                                                                                    RenderUtil08 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                                                    if (var16_11 != null) break block85;
                                                                                                                                }
                                                                                                                                catch (NoWhenBranchMatchedException v10) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v10, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                                                }
                                                                                                                                if (RenderUtil08 < 0) break block86;
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException v11) {
                                                                                                                                throw ReflectionInterop.a("A", (Object)v11, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                                            }
                                                                                                                            cfr_tempFixall = Math.abs(var19_13 - var18_12) - 5.0f;
                                                                                                                            RenderUtil08 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                                                                                                            if (var16_11 != null) break block85;
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v12) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v12, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                                        }
                                                                                                                        if (RenderUtil08 > 0) break block86;
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v13) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v13, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                                    }
                                                                                                                    cfr_temp_2 = var20_14 - Offhand.e("j", (int)11795, (long)(1499758398767424264L ^ var1Fixall));
                                                                                                                    RenderUtil08 = cfr_temp_2 == 0L ? 0 : (cfr_temp_2 < 0L ? -1 : 1);
                                                                                                                    if (var16_11 != null) break block85;
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException v14) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v14, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                                }
                                                                                                                if (RenderUtil08 >= 0) break block87;
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v15) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v15, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                            }
                                                                                                        }
                                                                                                        RenderUtil08 = 1;
                                                                                                        break block85;
                                                                                                    }
                                                                                                    RenderUtil08 = 0;
                                                                                                }
                                                                                                var28_21 = RenderUtil08;
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v16 = var22_15;
                                                                                                                            if (var16_11 != null) break block88;
                                                                                                                            if (v16 > false) break block89;
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v17) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v17, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                                        }
                                                                                                                        v16 = var23_16;
                                                                                                                        if (var16_11 != null) break block88;
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v18) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v18, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                                    }
                                                                                                                    if (v16) break block89;
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException v19) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v19, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                                }
                                                                                                                v16 = var25_18;
                                                                                                                if (var16_11 != null) break block88;
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v20) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v20, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                            }
                                                                                                            if (v16) break block89;
                                                                                                        }
                                                                                                        catch (NoWhenBranchMatchedException v21) {
                                                                                                            throw ReflectionInterop.a("A", (Object)v21, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                        }
                                                                                                        v16 = var24_17;
                                                                                                        if (var16_11 != null) break block88;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v22) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v22, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                    }
                                                                                                    if (!v16) break block90;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v23) {
                                                                                                    throw ReflectionInterop.a("A", (Object)v23, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                                }
                                                                                            }
                                                                                            v16 = true;
                                                                                        }
                                                                                        var27_20 = v16;
                                                                                    }
                                                                                    v24 = Formatting.GREEN.toString();
                                                                                    Intrinsics.checkNotNullExpressionValue(v24, (String)Offhand.b("i", (int)20271, (long)(5450346020300774402L ^ var1Fixall)));
                                                                                    var29_22 = v24;
                                                                                    v25 = Formatting.RED.toString();
                                                                                    Intrinsics.checkNotNullExpressionValue(v25, (String)Offhand.b("i", (int)30184, (long)(6111273360246630134L ^ var1Fixall)));
                                                                                    var30_23 = v25;
                                                                                    v26 = Formatting.GRAY.toString();
                                                                                    Intrinsics.checkNotNullExpressionValue(v26, (String)Offhand.b("i", (int)30184, (long)(6111273360246630134L ^ var1Fixall)));
                                                                                    var31_24 = v26;
                                                                                    try {
                                                                                        try {
                                                                                            v27 = var27_20;
                                                                                            v28 = var16_11;
                                                                                            if (var1Fixall > 0L) {
                                                                                                if (v28 != null) break block91;
                                                                                                if (!v27) break block92;
                                                                                            }
                                                                                            ** GOTO lbl185
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v29) {
                                                                                            throw ReflectionInterop.a("A", (Object)v29, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                        }
                                                                                        cfr_temp_3 = Offhand.U - Offhand.BV;
                                                                                        v27 = (boolean)(cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1));
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v30) {
                                                                                        throw ReflectionInterop.a("A", (Object)v30, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        v28 = var16_11;
lbl185:
                                                                                        // WatermarkWidget sources

                                                                                        if (var1Fixall >= 0L) {
                                                                                            if (v28 != null) break block93;
                                                                                            if (v27 <= false) break block92;
                                                                                        }
                                                                                        ** GOTO lbl200
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v31) {
                                                                                        throw ReflectionInterop.a("A", (Object)v31, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                    }
                                                                                    cfr_temp_4 = var20_14 - Offhand.e("j", (int)5474, (long)(5758996450364283000L ^ var1Fixall));
                                                                                    v27 = (boolean)(cfr_temp_4 == 0L ? 0 : (cfr_temp_4 < 0L ? -1 : 1));
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v32) {
                                                                                    throw ReflectionInterop.a("A", (Object)v32, (long)-6138892801536038257L, (long)var1Fixall);
                                                                                }
                                                                            }
                                                                            try {
                                                                                v28 = var16_11;
lbl200:
                                                                                // WatermarkWidget sources

                                                                                if (v28 != null) break block94;
                                                                                if (v27 >= false) break block92;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v33) {
                                                                                throw ReflectionInterop.a("A", (Object)v33, (long)-6138892801536038257L, (long)var1Fixall);
                                                                            }
                                                                            v27 = true;
                                                                            break block94;
                                                                        }
                                                                        v27 = false;
                                                                    }
                                                                    var32_25 = v27;
                                                                    try {
                                                                        v34 = this;
                                                                        v35 = var30_23;
                                                                        v36 = var31_24;
                                                                        v37 = var27_20 != false ? var30_23 : var29_22;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v38) {
                                                                        throw ReflectionInterop.a("A", (Object)v38, (long)-6138892801536038257L, (long)var1Fixall);
                                                                    }
                                                                    try {
                                                                        v39 = var27_20;
                                                                        v40 = var27_20;
                                                                        if (var16_11 != null) break block95;
                                                                        if (!v40) break block96;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v41) {
                                                                        throw ReflectionInterop.a("A", (Object)v41, (long)-6138892801536038257L, (long)var1Fixall);
                                                                    }
                                                                    v40 = var22_15;
                                                                }
                                                                v42 = (String)Offhand.b("i", (int)27583, (long)(2738526721756493838L ^ var1Fixall)) + (int)v40 + (String)Offhand.b("i", (int)14638, (long)(8091889062419376679L ^ var1Fixall));
                                                                break block108;
                                                            }
                                                            v42 = "";
                                                        }
                                                        try {
                                                            try {
                                                                v43 = var31_24;
                                                                v44 = var27_20;
                                                                v45 = var16_11;
                                                                if (var1Fixall >= 0L) {
                                                                    if (v45 != null) break block97;
                                                                    if (!v44) break block98;
                                                                }
                                                                ** GOTO lbl252
                                                            }
                                                            catch (NoWhenBranchMatchedException v46) {
                                                                throw ReflectionInterop.a("A", (Object)v46, (long)-6138892801536038257L, (long)var1Fixall);
                                                            }
                                                            v44 = ((CharSequence)var26_19).length();
                                                        }
                                                        catch (NoWhenBranchMatchedException v47) {
                                                            throw ReflectionInterop.a("A", (Object)v47, (long)-6138892801536038257L, (long)var1Fixall);
                                                        }
                                                    }
                                                    try {
                                                        v45 = var16_11;
lbl252:
                                                        // WatermarkWidget sources

                                                        if (v45 != null) break block99;
                                                        if (v44) break block100;
                                                    }
                                                    catch (NoWhenBranchMatchedException v48) {
                                                        throw ReflectionInterop.a("A", (Object)v48, (long)-6138892801536038257L, (long)var1Fixall);
                                                    }
                                                    v44 = true;
                                                    break block99;
                                                }
                                                v44 = false;
                                            }
                                            try {
                                                if (var1Fixall > 0L) {
                                                    if (!v44) break block101;
                                                    v44 = 29334 != 0;
                                                }
                                                v49 = Offhand.b("i", (int)v44, (long)(5439849033133580676L ^ var1Fixall));
                                                break block102;
                                            }
                                            catch (NoWhenBranchMatchedException v50) {
                                                throw ReflectionInterop.a("A", (Object)v50, (long)-6138892801536038257L, (long)var1Fixall);
                                            }
                                        }
                                        v49 = "";
                                    }
                                    var33_26 = StringsKt.trim((CharSequence)var26_19).toString();
                                    var34_27 = v49;
                                    v51 = (String)Offhand.b("i", (int)28370, (long)(1411060836260085132L ^ var1Fixall)) + (String)var34_27 + var33_26 + ")";
                                    break block109;
                                }
                                v51 = "";
                            }
                            try {
                                v52 = var31_24;
                                v53 = Offhand.U;
                                v54 = var31_24;
                                v55 = Offhand.BV;
                                v56 = var31_24;
                                v57 = var32_25;
                                v58 = var31_24;
                                v59 = var17_10;
                                v60 = var17_10 > Offhand.c("q", (int)17722, (long)(3173947641577154077L ^ var1Fixall)) ? var30_23 + (String)Offhand.b("i", (int)3630, (long)(6958890184123686285L ^ var1Fixall)) : var29_22 + (String)Offhand.b("i", (int)23110, (long)(6777130998713436525L ^ var1Fixall));
                            }
                            catch (NoWhenBranchMatchedException v61) {
                                throw ReflectionInterop.a("A", (Object)v61, (long)-6138892801536038257L, (long)var1Fixall);
                            }
                            try {
                                v62 = var31_24;
                                v63 = var18_12;
                                v64 = var18_12 < 5.0f ? var30_23 + (String)Offhand.b("i", (int)22503, (long)(8176495569692542026L ^ var1Fixall)) : var29_22 + (String)Offhand.b("i", (int)8787, (long)(2972195251464155452L ^ var1Fixall));
                            }
                            catch (NoWhenBranchMatchedException v65) {
                                throw ReflectionInterop.a("A", (Object)v65, (long)-6138892801536038257L, (long)var1Fixall);
                            }
                            try {
                                v66 = var31_24;
                                v67 = var20_14;
                                v68 = var20_14 < Offhand.e("j", (int)5054, (long)(6018910954885340838L ^ var1Fixall)) ? var30_23 + (String)Offhand.b("i", (int)22503, (long)(8176495569692542026L ^ var1Fixall)) : var29_22 + (String)Offhand.b("i", (int)8787, (long)(2972195251464155452L ^ var1Fixall));
                            }
                            catch (NoWhenBranchMatchedException v69) {
                                throw ReflectionInterop.a("A", (Object)v69, (long)-6138892801536038257L, (long)var1Fixall);
                            }
                            try {
                                v70 = var31_24;
                                v71 = Math.abs(var19_13 - var18_12);
                                v72 = Math.abs(var19_13 - var18_12) > 5.0f ? var30_23 + (String)Offhand.b("i", (int)22503, (long)(8176495569692542026L ^ var1Fixall)) : var29_22 + (String)Offhand.b("i", (int)8787, (long)(2972195251464155452L ^ var1Fixall));
                            }
                            catch (NoWhenBranchMatchedException v73) {
                                throw ReflectionInterop.a("A", (Object)v73, (long)-6138892801536038257L, (long)var1Fixall);
                            }
                            try {
                                v74 = var31_24;
                                v75 = var27_20;
                                v76 = var16_11;
                                if (var1Fixall >= 0L) {
                                    if (v76 != null) break block103;
                                    if (!v75) break block104;
                                }
                                ** GOTO lbl327
                            }
                            catch (NoWhenBranchMatchedException v77) {
                                throw ReflectionInterop.a("A", (Object)v77, (long)-6138892801536038257L, (long)var1Fixall);
                            }
                            v75 = var28_21;
                        }
                        try {
                            try {
                                if (var1Fixall <= 0L) break block105;
                                v76 = var16_11;
lbl327:
                                // WatermarkWidget sources

                                if (v76 != null) break block105;
                                if (!v75) {
                                }
                                ** GOTO lbl341
                            }
                            catch (NoWhenBranchMatchedException v78) {
                                throw ReflectionInterop.a("A", (Object)v78, (long)-6138892801536038257L, (long)var1Fixall);
                            }
                            cfr_temp_5 = this.A(var12_8) - 36.0f;
                            v75 = (boolean)(cfr_temp_5 == 0.0f ? 0 : (cfr_temp_5 > 0.0f ? 1 : -1));
                        }
                        catch (NoWhenBranchMatchedException v79) {
                            throw ReflectionInterop.a("A", (Object)v79, (long)-6138892801536038257L, (long)var1Fixall);
                        }
                    }
                    try {
                        if (v75 < false) break block106;
lbl341:
                        // WatermarkWidget sources

                        v80 = var29_22 + (String)Offhand.b("i", (int)12826, (long)(8123592747727003951L ^ var1Fixall));
                        break block107;
                    }
                    catch (NoWhenBranchMatchedException v81) {
                        throw ReflectionInterop.a("A", (Object)v81, (long)-6138892801536038257L, (long)var1Fixall);
                    }
                }
                v80 = var30_23 + (String)Offhand.b("i", (int)10341, (long)(8939969766514080621L ^ var1Fixall));
                break block107;
            }
            v80 = var29_22 + (String)Offhand.b("i", (int)32243, (long)(2626494349780577941L ^ var1Fixall));
        }
        var35_28 = v80;
        var36_29 = v74;
        var37_30 = v72;
        var38_31 = v71;
        var39_32 = v70;
        var40_33 = v68;
        var41_34 = v67;
        var43_35 = v66;
        var44_36 = v64;
        var45_37 = v63;
        var46_38 = v62;
        var47_39 = v60;
        var48_40 = v59;
        var49_41 = v58;
        var50_42 = v57;
        var51_43 = v56;
        var52_44 = v55;
        var53_45 = v54;
        var54_46 = v53;
        var55_47 = v52;
        var56_48 = v51;
        var57_49 = v43;
        var58_50 = v42;
        var59_51 = v39;
        var60_52 = v37;
        var61_53 = v36;
        var62_54 = v35;
        ItemUtil07.F(v34, var7_4, var8_5, "[" + var62_54 + (String)Offhand.b("i", (int)21810, (long)(2854303876868523612L ^ var1Fixall)) + var61_53 + (String)Offhand.b("i", (int)29966, (long)(4765995729850132056L ^ var1Fixall)) + var60_52 + " " + var59_51 + (String)var58_50 + var57_49 + (String)var56_48 + var55_47 + (String)Offhand.b("i", (int)13362, (long)(8117786418320287531L ^ var1Fixall)) + var54_46 + var53_45 + (String)Offhand.b("i", (int)19794, (long)(2332389606357917297L ^ var1Fixall)) + var52_44 + var51_43 + (String)Offhand.b("i", (int)23359, (long)(6211030129024518151L ^ var1Fixall)) + var50_42 + " " + var49_41 + (String)Offhand.b("i", (int)1092, (long)(4804049705102022478L ^ var1Fixall)) + var48_40 + (String)Offhand.b("i", (int)18659, (long)(108789738970078182L ^ var1Fixall)) + var47_39 + var46_38 + (String)Offhand.b("i", (int)31179, (long)(395721402276637370L ^ var1Fixall)) + var45_37 + (String)Offhand.b("i", (int)7544, (long)(8564656114842177042L ^ var1Fixall)) + var44_36 + var43_35 + (String)Offhand.b("i", (int)6785, (long)(3356840446338304299L ^ var1Fixall)) + var41_34 + (String)Offhand.b("i", (int)7544, (long)(8564656114842177042L ^ var1Fixall)) + var40_33 + var39_32 + (String)Offhand.b("i", (int)9008, (long)(6195655343578558616L ^ var1Fixall)) + var38_31 + (String)Offhand.b("i", (int)7544, (long)(8564656114842177042L ^ var1Fixall)) + var37_30 + var36_29 + (String)Offhand.b("i", (int)30113, (long)(8043323208349869810L ^ var1Fixall)) + var35_28, false, WatermarkWidget, null, var9_6);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void b(int var1Fixall, long var2_2) {
        block60: {
            block71: {
                block72: {
                    block69: {
                        block67: {
                            block68: {
                                block66: {
                                    block62: {
                                        block64: {
                                            block63: {
                                                block65: {
                                                    block61: {
                                                        block59: {
                                                            block57: {
                                                                block58: {
                                                                    block54: {
                                                                        block56: {
                                                                            block55: {
                                                                                block52: {
                                                                                    block53: {
                                                                                        EnumHolder135 = var2_2 = Offhand.ab ^ var2_2;
                                                                                        Proxy = EnumHolder135 ^ 120979535100139L;
                                                                                        var4_3 = Proxy >>> 16;
                                                                                        var6_4 = (int)(Proxy << 48 >>> 48);
                                                                                        var7_5 = EnumHolder135 ^ 130949420661772L;
                                                                                        var9_6 = EnumHolder135 ^ 39636124547425L;
                                                                                        ShaderManager = EnumHolder135 ^ 94057691794655L;
                                                                                        var11_7 = (int)(ShaderManager >>> 48);
                                                                                        var12_8 = (int)(ShaderManager << 16 >>> 48);
                                                                                        var13_9 = (int)(ShaderManager << 32 >>> 32);
                                                                                        var14_10 = EnumHolder135 ^ 81421214858352L;
                                                                                        Internal36 = EnumHolder135 ^ 88457996072510L;
                                                                                        var16_11 = (int)(Internal36 >>> 32);
                                                                                        var17_12 = Internal36 << 32 >>> 32;
                                                                                        ReflectionUtil156 = EnumHolder135 ^ 5637705061774L;
                                                                                        var19_13 = (int)(ReflectionUtil156 >>> 32);
                                                                                        var20_14 = ReflectionUtil156 << 32 >>> 32;
                                                                                        var22_15 = EnumHolder135 ^ 8182859707691L;
                                                                                        var24_16 = EnumHolder135 ^ 111588372625172L;
                                                                                        var26_17 = EnumHolder135 ^ 57771530324790L;
                                                                                        var28_18 = EnumHolder135 ^ 64002679696896L;
                                                                                        var30_19 = EnumHolder135 ^ 140545058577810L;
                                                                                        var32_20 = EnumHolder135 ^ 12866362672839L;
                                                                                        var34_21 = EnumHolder135 ^ 102906644218946L;
                                                                                        var36_22 = ReflectionInterop.a("A", (long)-4669969646304606513L, (long)var2_2);
                                                                                        try {
                                                                                            EnumHolder136 = this.O(var22_15);
                                                                                            if (var36_22 != null) break block52;
                                                                                            if (EnumHolder136 != 0) break block53;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-4686764157161177420L, (long)var2_2);
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    EnumHolder136 = var1Fixall;
                                                                                }
                                                                                var37_23 = EnumHolder136;
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            ReflectionUtil157 = Mc.H((short)((short)var11_7), (short)((short)var12_8), (int)var13_9).currentScreen instanceof ShulkerBoxScreen;
                                                                                            if (var36_22 != null) break block54;
                                                                                            if (ReflectionUtil157 != 0) break block55;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-4686764157161177420L, (long)var2_2);
                                                                                        }
                                                                                        ReflectionUtil157 = Mc.H((short)((short)var11_7), (short)((short)var12_8), (int)var13_9).currentScreen instanceof GenericContainerScreen;
                                                                                        if (var36_22 != null) break block54;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                                        throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-4686764157161177420L, (long)var2_2);
                                                                                    }
                                                                                    if (ReflectionUtil157 == 0) break block56;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v10) {
                                                                                    throw ReflectionInterop.a("A", (Object)v10, (long)-4686764157161177420L, (long)var2_2);
                                                                                }
                                                                            }
                                                                            ReflectionUtil157 = 1;
                                                                            break block54;
                                                                        }
                                                                        ReflectionUtil157 = 0;
                                                                    }
                                                                    var38_24 = ReflectionUtil157;
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                v11 = this.fp(var32_20);
                                                                                if (var36_22 != null) break block57;
                                                                                if (v11 != 0) break block58;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v12) {
                                                                                throw ReflectionInterop.a("A", (Object)v12, (long)-4686764157161177420L, (long)var2_2);
                                                                            }
                                                                            v11 = var38_24;
                                                                            v13 = var36_22;
                                                                            if (var2_2 > 0L) {
                                                                                if (v13 != null) break block57;
                                                                            }
                                                                            ** GOTO lbl96
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v14) {
                                                                            throw ReflectionInterop.a("A", (Object)v14, (long)-4686764157161177420L, (long)var2_2);
                                                                        }
                                                                        if (v11 == 0) break block58;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v15) {
                                                                        throw ReflectionInterop.a("A", (Object)v15, (long)-4686764157161177420L, (long)var2_2);
                                                                    }
                                                                    return;
                                                                }
                                                                v11 = var37_23;
                                                            }
                                                            try {
                                                                try {
                                                                    v13 = var36_22;
lbl96:
                                                                    // WatermarkWidget sources

                                                                    if (var2_2 >= 0L) {
                                                                        if (v13 != null) break block59;
                                                                        if (v11 == -1) break block60;
                                                                    }
                                                                    ** GOTO lbl112
                                                                }
                                                                catch (NoWhenBranchMatchedException v16) {
                                                                    throw ReflectionInterop.a("A", (Object)v16, (long)-4686764157161177420L, (long)var2_2);
                                                                }
                                                                v11 = Offhand.V;
                                                            }
                                                            catch (NoWhenBranchMatchedException v17) {
                                                                throw ReflectionInterop.a("A", (Object)v17, (long)-4686764157161177420L, (long)var2_2);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (var2_2 <= 0L) break block61;
                                                                v13 = var36_22;
lbl112:
                                                                // WatermarkWidget sources

                                                                if (v13 != null) break block61;
                                                                if (v11 > 0) break block60;
                                                            }
                                                            catch (NoWhenBranchMatchedException v18) {
                                                                throw ReflectionInterop.a("A", (Object)v18, (long)-4686764157161177420L, (long)var2_2);
                                                            }
                                                            Offhand.V = this.W(var34_21);
                                                            v11 = var37_23;
                                                        }
                                                        catch (NoWhenBranchMatchedException v19) {
                                                            throw ReflectionInterop.a("A", (Object)v19, (long)-4686764157161177420L, (long)var2_2);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        v20 = Offhand.c("q", (int)3218, (long)(5531134221292862363L ^ var2_2));
                                                                        if (var36_22 != null) break block62;
                                                                        if (v11 >= v20) break block63;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v21) {
                                                                        throw ReflectionInterop.a("A", (Object)v21, (long)-4686764157161177420L, (long)var2_2);
                                                                    }
                                                                    v11 = (int)this.h(var14_10);
                                                                    v22 = var36_22;
                                                                    if (var2_2 > 0L) {
                                                                        if (v22 != null) break block64;
                                                                    }
                                                                    ** GOTO lbl168
                                                                }
                                                                catch (NoWhenBranchMatchedException v23) {
                                                                    throw ReflectionInterop.a("A", (Object)v23, (long)-4686764157161177420L, (long)var2_2);
                                                                }
                                                                if (v11 == 0) break block63;
                                                            }
                                                            catch (NoWhenBranchMatchedException v24) {
                                                                throw ReflectionInterop.a("A", (Object)v24, (long)-4686764157161177420L, (long)var2_2);
                                                            }
                                                            Offhand.P.set(true);
                                                            ItemUtil.I.T(var24_16, var37_23);
                                                            VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN), var30_19);
                                                            ItemUtil.I.q(var26_17);
                                                            Offhand.P.set(false);
                                                            ReFiller.g.d(3);
                                                            ReFiller.g.t(var37_23);
                                                            if (!this.Q(var4_3, (char)var6_4)) break block65;
                                                        }
                                                        catch (NoWhenBranchMatchedException v25) {
                                                            throw ReflectionInterop.a("A", (Object)v25, (long)-4686764157161177420L, (long)var2_2);
                                                        }
                                                        Mc.f(var7_5).resetTicksSinceLastAttack();
                                                    }
                                                    catch (NoWhenBranchMatchedException v26) {
                                                        throw ReflectionInterop.a("A", (Object)v26, (long)-4686764157161177420L, (long)var2_2);
                                                    }
                                                }
                                                return;
                                            }
                                            v11 = var37_23;
                                        }
                                        try {
                                            v22 = var36_22;
lbl168:
                                            // WatermarkWidget sources

                                            if (var2_2 >= 0L) {
                                                if (v22 != null) break block66;
                                                v20 = Offhand.c("q", (int)3218, (long)(5531134221292862363L ^ var2_2));
                                            }
                                            ** GOTO lbl183
                                        }
                                        catch (NoWhenBranchMatchedException v27) {
                                            throw ReflectionInterop.a("A", (Object)v27, (long)-4686764157161177420L, (long)var2_2);
                                        }
                                    }
                                    if (v11 < v20) {
                                        var37_23 += 36;
                                    }
                                    v11 = (int)Mc.f((long)var7_5).currentScreenHandler.getCursorStack().isEmpty();
                                }
                                try {
                                    try {
                                        v22 = var36_22;
lbl183:
                                        // WatermarkWidget sources

                                        if (var2_2 > 0L) {
                                            if (v22 != null) break block67;
                                            if (v11 != 0) break block68;
                                        }
                                        ** GOTO lbl202
                                    }
                                    catch (NoWhenBranchMatchedException v28) {
                                        throw ReflectionInterop.a("A", (Object)v28, (long)-4686764157161177420L, (long)var2_2);
                                    }
                                    EntityUtil17.G((int)Offhand.c("q", (int)16408, (long)(4357829724910892852L ^ var2_2)), 0, var16_11, null, false, (int)Offhand.c("q", (int)26053, (long)(2689663216095138536L ^ var2_2)), var17_12, null);
                                }
                                catch (NoWhenBranchMatchedException v29) {
                                    throw ReflectionInterop.a("A", (Object)v29, (long)-4686764157161177420L, (long)var2_2);
                                }
                            }
                            v11 = (int)this.fF(var9_6);
                        }
                        try {
                            block70: {
                                try {
                                    try {
                                        if (var2_2 < 0L) break block69;
                                        v22 = var36_22;
lbl202:
                                        // WatermarkWidget sources

                                        if (v22 != null) break block69;
                                        if (v11 == 0) break block70;
                                    }
                                    catch (NoWhenBranchMatchedException v30) {
                                        throw ReflectionInterop.a("A", (Object)v30, (long)-4686764157161177420L, (long)var2_2);
                                    }
                                    ItemUtil.I.x(var37_23, var28_18, (int)Offhand.c("q", (int)24813, (long)(4389679388826277827L ^ var2_2)));
                                    if (var36_22 == null) break block60;
                                }
                                catch (NoWhenBranchMatchedException v31) {
                                    throw ReflectionInterop.a("A", (Object)v31, (long)-4686764157161177420L, (long)var2_2);
                                }
                            }
                            v11 = var37_23;
                        }
                        catch (NoWhenBranchMatchedException v32) {
                            throw ReflectionInterop.a("A", (Object)v32, (long)-4686764157161177420L, (long)var2_2);
                        }
                    }
                    try {
                        v33 = Offhand.c("q", (int)9173, (long)(6883797498774377706L ^ var2_2));
                        v34 = SlotActionType.SWAP;
                        v35 = var38_24;
                        if (var36_22 != null) break block71;
                        if (v35 != 0) break block72;
                    }
                    catch (NoWhenBranchMatchedException v36) {
                        throw ReflectionInterop.a("A", (Object)v36, (long)-4686764157161177420L, (long)var2_2);
                    }
                    v35 = 1;
                    break block71;
                }
                v35 = 0;
            }
            EntityUtil17.K(v11, (int)v33, v34, (boolean)v35, var19_13, var20_14);
        }
    }

    /*
     * Exception decompiling
     */
    private final int x(int var1Fixall, short var2_2, short var3_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [1[TRYBLOCK]], but top level block is 114[SWITCH]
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
     * Exception decompiling
     */
    private final ReflectionUtil52 u(long var1Fixall, ReflectionUtil52 var3_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [110[UNCONDITIONALDOLOOP]], but top level block is 111[WHILELOOP]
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
     * Exception decompiling
     */
    private final ReflectionUtil52 B(Item var1Fixall, long var2_2, boolean var4_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [14[TRYBLOCK]], but top level block is 27[SWITCH]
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

    private final float A(long l10) {
        float f10;
        block8: {
            int n10;
            long l11;
            block7: {
                int n11;
                long l12;
                block6: {
                    long l13 = l10 = CrystalDamageCalc ^ l10;
                    long l14 = l13 ^ 0x663BD0B1E4FBL;
                    l11 = l14 >>> 16;
                    n10 = (int)(l14 << 48 >>> 48);
                    long l15 = l13 ^ 0x6523726F8799L;
                    l12 = l13 ^ 0x28F2808BB7F2L;
                    CallSite callSite = ReflectionInterop.a("A", (long)-8888419687567426214L, (long)l10);
                    try {
                        try {
                            n11 = Mc.f(l15).isGliding();
                            if (callSite != null) break block6;
                            if (n11 == 0) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8835966885049416415L, (long)l10);
                        }
                        n11 = MovementEngine.v.e();
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8835966885049416415L, (long)l10);
                    }
                }
                try {
                    if (n11 <= Offhand.c("q", (int)13196, (long)(0x4598B389FCE07F31L ^ l10))) break block7;
                    f10 = this.V(l12);
                    break block8;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8835966885049416415L, (long)l10);
                }
            }
            f10 = this.L(l11, (short)n10);
        }
        return f10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean v(long var1Fixall, byte var3_2) {
        block43: {
            block42: {
                block44: {
                    block41: {
                        block40: {
                            block39: {
                                block38: {
                                    block37: {
                                        block34: {
                                            block36: {
                                                block35: {
                                                    block33: {
                                                        block32: {
                                                            EnumHolder135 = var4_3 = (var1Fixall << 8 | (long)var3_2 << 56 >>> 56) ^ Offhand.ab;
                                                            Proxy = EnumHolder135 ^ 69084739602616L;
                                                            var6_4 = (int)(Proxy >>> 32);
                                                            var7_5 = (int)(Proxy << 32 >>> 48);
                                                            var8_6 = (int)(Proxy << 48 >>> 48);
                                                            ShaderManager = EnumHolder135 ^ 80206591615947L;
                                                            var9_7 = (int)(ShaderManager >>> 48);
                                                            var10_8 = (int)(ShaderManager << 16 >>> 32);
                                                            var11_9 = (int)(ShaderManager << 48 >>> 48);
                                                            var12_10 = EnumHolder135 ^ 36866384591537L;
                                                            var14_11 = EnumHolder135 ^ 44982801245822L;
                                                            Internal36 = EnumHolder135 ^ 11526972823213L;
                                                            var16_12 = (int)(Internal36 >>> 48);
                                                            var17_13 = (int)(Internal36 << 16 >>> 48);
                                                            var18_14 = (int)(Internal36 << 32 >>> 32);
                                                            var19_15 = EnumHolder135 ^ 70529495128227L;
                                                            var21_16 = ReflectionInterop.a("A", (long)-6538469468044501827L, (long)var4_3);
                                                            try {
                                                                if (!(Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).crosshairTarget instanceof BlockHitResult)) break block32;
                                                                ReflectionUtil156 = Mc.i((char)var9_7, var10_8, (short)var11_9);
                                                                EnumHolder136 = Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).crosshairTarget;
                                                                Intrinsics.checkNotNull(EnumHolder136, (String)Offhand.b("i", (int)31436, (long)(681611633250789269L ^ var4_3)));
                                                                EnumHolder137 = ReflectionUtil156.getBlockState(((BlockHitResult)EnumHolder136).getBlockPos()).getBlock();
                                                                break block33;
                                                            }
                                                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-6591269684105976634L, (long)var4_3);
                                                            }
                                                        }
                                                        EnumHolder137 = Blocks.DIRT;
                                                    }
                                                    var23_17 = EnumHolder137;
                                                    Intrinsics.checkNotNull(var23_17);
                                                    var22_19 = var23_17;
                                                    try {
                                                        try {
                                                            try {
                                                                if (this.J(var6_4, var7_5, (char)var8_6) == EnumHolder31.OFF) break block34;
                                                                RenderUtil08 = Mc.f(var14_11).getMainHandStack();
                                                                Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)Offhand.b("i", (int)7721, (long)(805459741013934970L ^ var4_3)));
                                                                ItemUtil10 = ItemUtil05.P(var12_10, RenderUtil08);
                                                                v10 = var21_16;
                                                                if (var3_2 < 0) {
                                                                    if (v10 != null) break block35;
                                                                }
                                                                ** GOTO lbl64
                                                            }
                                                            catch (NoWhenBranchMatchedException v11) {
                                                                throw ReflectionInterop.a("A", (Object)v11, (long)-6591269684105976634L, (long)var4_3);
                                                            }
                                                            if (!ItemUtil10) break block34;
                                                        }
                                                        catch (NoWhenBranchMatchedException v12) {
                                                            throw ReflectionInterop.a("A", (Object)v12, (long)-6591269684105976634L, (long)var4_3);
                                                        }
                                                        ItemUtil10 = Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).options.useKey.isPressed();
                                                    }
                                                    catch (NoWhenBranchMatchedException v13) {
                                                        throw ReflectionInterop.a("A", (Object)v13, (long)-6591269684105976634L, (long)var4_3);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v10 = var21_16;
lbl64:
                                                        // WatermarkWidget sources

                                                        if (var3_2 < 0) {
                                                            if (v10 != null) break block36;
                                                            if (!ItemUtil10) break block34;
                                                        }
                                                        ** GOTO lbl78
                                                    }
                                                    catch (NoWhenBranchMatchedException v14) {
                                                        throw ReflectionInterop.a("A", (Object)v14, (long)-6591269684105976634L, (long)var4_3);
                                                    }
                                                    ItemUtil10 = Mc.f(var14_11).getOffHandStack().getItem() instanceof ShieldItem;
                                                }
                                                catch (NoWhenBranchMatchedException v15) {
                                                    throw ReflectionInterop.a("A", (Object)v15, (long)-6591269684105976634L, (long)var4_3);
                                                }
                                            }
                                            try {
                                                v10 = var21_16;
lbl78:
                                                // WatermarkWidget sources

                                                if (v10 != null) break block37;
                                                if (ItemUtil10) break block34;
                                            }
                                            catch (NoWhenBranchMatchedException v16) {
                                                throw ReflectionInterop.a("A", (Object)v16, (long)-6591269684105976634L, (long)var4_3);
                                            }
                                            ItemUtil10 = true;
                                            break block37;
                                        }
                                        ItemUtil10 = false;
                                    }
                                    var23_18 = ItemUtil10;
                                    try {
                                        try {
                                            v17 = var22_19 instanceof BlockWithEntity;
                                            v18 = var21_16;
                                            if (var1Fixall >= 0L) {
                                                if (v18 != null) break block38;
                                                if (v17) break block39;
                                            }
                                            ** GOTO lbl107
                                        }
                                        catch (NoWhenBranchMatchedException v19) {
                                            throw ReflectionInterop.a("A", (Object)v19, (long)-6591269684105976634L, (long)var4_3);
                                        }
                                        v17 = Intrinsics.areEqual(var22_19, Blocks.CRAFTING_TABLE);
                                    }
                                    catch (NoWhenBranchMatchedException v20) {
                                        throw ReflectionInterop.a("A", (Object)v20, (long)-6591269684105976634L, (long)var4_3);
                                    }
                                }
                                try {
                                    v18 = var21_16;
lbl107:
                                    // WatermarkWidget sources

                                    if (v18 != null) break block40;
                                    if (v17) break block39;
                                }
                                catch (NoWhenBranchMatchedException v21) {
                                    throw ReflectionInterop.a("A", (Object)v21, (long)-6591269684105976634L, (long)var4_3);
                                }
                                v17 = true;
                                break block40;
                            }
                            v17 = false;
                        }
                        var24_20 = v17;
                        try {
                            v22 = var23_18;
                            v23 = var21_16;
                            if (var3_2 <= 0) {
                                if (v23 != null) break block41;
                                if (!v22) break block42;
                            }
                            ** GOTO lbl134
                        }
                        catch (NoWhenBranchMatchedException v24) {
                            throw ReflectionInterop.a("A", (Object)v24, (long)-6591269684105976634L, (long)var4_3);
                        }
                        v22 = var24_20;
                    }
                    try {
                        try {
                            try {
                                v23 = var21_16;
lbl134:
                                // WatermarkWidget sources

                                if (v23 != null) break block43;
                                if (v22) break block44;
                            }
                            catch (NoWhenBranchMatchedException v25) {
                                throw ReflectionInterop.a("A", (Object)v25, (long)-6591269684105976634L, (long)var4_3);
                            }
                            v22 = NoInteract.e.Z(var19_15);
                            if (var21_16 != null) break block43;
                        }
                        catch (NoWhenBranchMatchedException v26) {
                            throw ReflectionInterop.a("A", (Object)v26, (long)-6591269684105976634L, (long)var4_3);
                        }
                        if (!v22) break block42;
                    }
                    catch (NoWhenBranchMatchedException v27) {
                        throw ReflectionInterop.a("A", (Object)v27, (long)-6591269684105976634L, (long)var4_3);
                    }
                }
                v22 = true;
                break block43;
            }
            v22 = false;
        }
        return v22;
    }

    private final float fX(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4E47B1078565L;
        return Mc.f(l11).getHealth() + Mc.f(l11).getAbsorptionAmount();
    }

    private final int Z(int n10, int n11) {
        return (n10 % n11 + n11) % n11;
    }

    /*
     * Exception decompiling
     */
    private final List fY(long var1Fixall, short var3_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [24[DOLOOP]], but top level block is 26[WHILELOOP]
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

    private static final boolean fA() {
        boolean bl2;
        long l10 = CrystalDamageCalc ^ 0x5003921A3ECCL;
        long l11 = l10 ^ 0x10C1AD623D77L;
        try {
            bl2 = t.j(l11) == EnumHolder90.OFF;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4236329720966183563L, (long)l10);
        }
        return bl2;
    }

    private static final boolean G() {
        boolean bl2;
        block8: {
            block7: {
                Offhand t72;
                CallSite callSite;
                long l10;
                long l11;
                block6: {
                    long l12 = l11 = CrystalDamageCalc ^ 0x15865D3BBA2DL;
                    l10 = l12 ^ 0x659EC8B0B688L;
                    long l13 = l12 ^ 0x55446243B996L;
                    callSite = ReflectionInterop.a("A", (long)-4616583897448692207L, (long)l11);
                    try {
                        try {
                            t72 = t;
                            if (callSite != null) break block6;
                            if (t72.j(l13) != EnumHolder90.OFF) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4743641800177090966L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4743641800177090966L, (long)l11);
                    }
                }
                try {
                    bl2 = t72.f9(l10);
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4743641800177090966L, (long)l11);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean fN() {
        boolean bl2;
        block8: {
            block7: {
                Offhand t72;
                CallSite callSite;
                long l10;
                long l11;
                block6: {
                    long l12 = l11 = CrystalDamageCalc ^ 0x2C4CD3A5A44DL;
                    l10 = l12 ^ 0x5C54462EA8E8L;
                    long l13 = l12 ^ 0x6C8EECDDA7F6L;
                    callSite = ReflectionInterop.a("A", (long)-6805325321444370319L, (long)l11);
                    try {
                        try {
                            t72 = t;
                            if (callSite != null) break block6;
                            if (t72.j(l13) != EnumHolder90.OFF) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6896406168426389494L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6896406168426389494L, (long)l11);
                    }
                }
                try {
                    bl2 = t72.f9(l10);
                    if (callSite != null) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6896406168426389494L, (long)l11);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean f1() {
        boolean bl2;
        block13: {
            block11: {
                Offhand t72;
                long l10;
                long l11;
                block12: {
                    CallSite callSite;
                    long l12;
                    block10: {
                        long l13 = l11 = CrystalDamageCalc ^ 0xC39B5E86F22L;
                        l10 = l13 ^ 0xF90249FB7A0L;
                        l12 = l13 ^ 0x7C2120636387L;
                        long l14 = l13 ^ 0x4CFB8A906C99L;
                        callSite = ReflectionInterop.a("A", (long)7701578504124207902L, (long)l11);
                        try {
                            try {
                                t72 = t;
                                if (callSite != null) break block10;
                                if (t72.j(l14) != EnumHolder90.OFF) break block11;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7720343307681540965L, (long)l11);
                            }
                            t72 = t;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7720343307681540965L, (long)l11);
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block12;
                            if (!t72.f9(l12)) break block11;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7720343307681540965L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7720343307681540965L, (long)l11);
                    }
                }
                try {
                    if (t72.U(l10) != EnumHolder124.CUSTOM) break block11;
                    bl2 = true;
                    break block13;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7720343307681540965L, (long)l11);
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean fr() {
        boolean bl2;
        block18: {
            block15: {
                Offhand t72;
                CallSite callSite;
                long l10;
                int n10;
                long l11;
                block17: {
                    long l12;
                    block16: {
                        long l13;
                        block14: {
                            long l14 = l11 = CrystalDamageCalc ^ 0x6218270B86F4L;
                            l12 = l14 ^ 0x61B1B67C5E76L;
                            l13 = l14 ^ 0x1200B2808A51L;
                            long l15 = l14 ^ 0x31B1358BE139L;
                            n10 = (int)(l15 >>> 48);
                            l10 = l15 << 16 >>> 16;
                            long l16 = l14 ^ 0x22DA1873854FL;
                            callSite = ReflectionInterop.a("A", (long)-8991455374201029944L, (long)l11);
                            try {
                                try {
                                    t72 = t;
                                    if (callSite != null) break block14;
                                    if (t72.j(l16) != EnumHolder90.OFF) break block15;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-9011063539417234765L, (long)l11);
                                }
                                t72 = t;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-9011063539417234765L, (long)l11);
                            }
                        }
                        try {
                            try {
                                if (callSite != null) break block16;
                                if (!t72.f9(l13)) break block15;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-9011063539417234765L, (long)l11);
                            }
                            t72 = t;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-9011063539417234765L, (long)l11);
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block17;
                            if (t72.U(l12) != EnumHolder124.CUSTOM) break block15;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-9011063539417234765L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-9011063539417234765L, (long)l11);
                    }
                }
                try {
                    bl2 = t72.k((char)n10, l10).C();
                    if (callSite != null) break block18;
                    if (!bl2) break block15;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-9011063539417234765L, (long)l11);
                }
                bl2 = true;
                break block18;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean m() {
        boolean bl2;
        block18: {
            block15: {
                Offhand t72;
                CallSite callSite;
                long l10;
                int n10;
                long l11;
                block17: {
                    long l12;
                    block16: {
                        long l13;
                        block14: {
                            long l14 = l11 = CrystalDamageCalc ^ 0x6656D258D355L;
                            l12 = l14 ^ 0x65FF432F0BD7L;
                            l13 = l14 ^ 0x164E47D3DFF0L;
                            long l15 = l14 ^ 0x35FFC0D8B498L;
                            n10 = (int)(l15 >>> 48);
                            l10 = l15 << 16 >>> 16;
                            long l16 = l14 ^ 0x2694ED20D0EEL;
                            callSite = ReflectionInterop.a("A", (long)-2983939630788038807L, (long)l11);
                            try {
                                try {
                                    t72 = t;
                                    if (callSite != null) break block14;
                                    if (t72.j(l16) != EnumHolder90.OFF) break block15;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2930927211200604398L, (long)l11);
                                }
                                t72 = t;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2930927211200604398L, (long)l11);
                            }
                        }
                        try {
                            try {
                                if (callSite != null) break block16;
                                if (!t72.f9(l13)) break block15;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2930927211200604398L, (long)l11);
                            }
                            t72 = t;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2930927211200604398L, (long)l11);
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block17;
                            if (t72.U(l12) != EnumHolder124.CUSTOM) break block15;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2930927211200604398L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2930927211200604398L, (long)l11);
                    }
                }
                try {
                    bl2 = t72.k((char)n10, l10).C();
                    if (callSite != null) break block18;
                    if (!bl2) break block15;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2930927211200604398L, (long)l11);
                }
                bl2 = true;
                break block18;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean fh() {
        boolean bl2;
        block18: {
            block15: {
                Offhand t72;
                CallSite callSite;
                long l10;
                int n10;
                long l11;
                block17: {
                    long l12;
                    block16: {
                        long l13;
                        block14: {
                            long l14 = l11 = CrystalDamageCalc ^ 0x2468B070D2B0L;
                            l12 = l14 ^ 0x27C121070A32L;
                            l13 = l14 ^ 0x547025FBDE15L;
                            long l15 = l14 ^ 0x77C1A2F0B57DL;
                            n10 = (int)(l15 >>> 48);
                            l10 = l15 << 16 >>> 16;
                            long l16 = l14 ^ 0x64AA8F08D10BL;
                            callSite = ReflectionInterop.a("A", (long)-2921806425770217844L, (long)l11);
                            try {
                                try {
                                    t72 = t;
                                    if (callSite != null) break block14;
                                    if (t72.j(l16) != EnumHolder90.OFF) break block15;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2975187185768818953L, (long)l11);
                                }
                                t72 = t;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2975187185768818953L, (long)l11);
                            }
                        }
                        try {
                            try {
                                if (callSite != null) break block16;
                                if (!t72.f9(l13)) break block15;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2975187185768818953L, (long)l11);
                            }
                            t72 = t;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2975187185768818953L, (long)l11);
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block17;
                            if (t72.U(l12) != EnumHolder124.CUSTOM) break block15;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2975187185768818953L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2975187185768818953L, (long)l11);
                    }
                }
                try {
                    bl2 = t72.k((char)n10, l10).C();
                    if (callSite != null) break block18;
                    if (!bl2) break block15;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2975187185768818953L, (long)l11);
                }
                bl2 = true;
                break block18;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean fw() {
        boolean bl2;
        block18: {
            block15: {
                Offhand t72;
                CallSite callSite;
                long l10;
                int n10;
                long l11;
                block17: {
                    long l12;
                    block16: {
                        long l13;
                        block14: {
                            long l14 = l11 = CrystalDamageCalc ^ 0x3FECC8DC738FL;
                            l12 = l14 ^ 0x3C4559ABAB0DL;
                            l13 = l14 ^ 0x4FF45D577F2AL;
                            long l15 = l14 ^ 0x6C45DA5C1442L;
                            n10 = (int)(l15 >>> 48);
                            l10 = l15 << 16 >>> 16;
                            long l16 = l14 ^ 0x7F2EF7A47034L;
                            callSite = ReflectionInterop.a("A", (long)8524385064080871347L, (long)l11);
                            try {
                                try {
                                    t72 = t;
                                    if (callSite != null) break block14;
                                    if (t72.j(l16) != EnumHolder90.OFF) break block15;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8613442704440309704L, (long)l11);
                                }
                                t72 = t;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8613442704440309704L, (long)l11);
                            }
                        }
                        try {
                            try {
                                if (callSite != null) break block16;
                                if (!t72.f9(l13)) break block15;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8613442704440309704L, (long)l11);
                            }
                            t72 = t;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8613442704440309704L, (long)l11);
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block17;
                            if (t72.U(l12) != EnumHolder124.CUSTOM) break block15;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8613442704440309704L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8613442704440309704L, (long)l11);
                    }
                }
                try {
                    bl2 = t72.k((char)n10, l10).C();
                    if (callSite != null) break block18;
                    if (!bl2) break block15;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8613442704440309704L, (long)l11);
                }
                bl2 = true;
                break block18;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean s() {
        boolean bl2;
        block18: {
            block15: {
                Offhand t72;
                CallSite callSite;
                long l10;
                int n10;
                long l11;
                block17: {
                    long l12;
                    block16: {
                        long l13;
                        block14: {
                            long l14 = l11 = CrystalDamageCalc ^ 0x3436CC6317C1L;
                            l12 = l14 ^ 0x379F5D14CF43L;
                            l13 = l14 ^ 0x442E59E81B64L;
                            long l15 = l14 ^ 0x679FDEE3700CL;
                            n10 = (int)(l15 >>> 48);
                            l10 = l15 << 16 >>> 16;
                            long l16 = l14 ^ 0x74F4F31B147AL;
                            callSite = ReflectionInterop.a("A", (long)1297802877226511357L, (long)l11);
                            try {
                                try {
                                    t72 = t;
                                    if (callSite != null) break block14;
                                    if (t72.j(l16) != EnumHolder90.OFF) break block15;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1425129088513168262L, (long)l11);
                                }
                                t72 = t;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1425129088513168262L, (long)l11);
                            }
                        }
                        try {
                            try {
                                if (callSite != null) break block16;
                                if (!t72.f9(l13)) break block15;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1425129088513168262L, (long)l11);
                            }
                            t72 = t;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1425129088513168262L, (long)l11);
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block17;
                            if (t72.U(l12) != EnumHolder124.CUSTOM) break block15;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1425129088513168262L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1425129088513168262L, (long)l11);
                    }
                }
                try {
                    bl2 = t72.k((char)n10, l10).C();
                    if (callSite != null) break block18;
                    if (!bl2) break block15;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1425129088513168262L, (long)l11);
                }
                bl2 = true;
                break block18;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean fz() {
        boolean bl2;
        block18: {
            block15: {
                Offhand t72;
                CallSite callSite;
                long l10;
                int n10;
                long l11;
                block17: {
                    long l12;
                    block16: {
                        long l13;
                        block14: {
                            long l14 = l11 = CrystalDamageCalc ^ 0x4964FBEA40E9L;
                            l12 = l14 ^ 0x4ACD6A9D986BL;
                            l13 = l14 ^ 0x397C6E614C4CL;
                            long l15 = l14 ^ 0x1ACDE96A2724L;
                            n10 = (int)(l15 >>> 48);
                            l10 = l15 << 16 >>> 16;
                            long l16 = l14 ^ 0x9A6C4924352L;
                            callSite = ReflectionInterop.a("A", (long)4984013112829656277L, (long)l11);
                            try {
                                try {
                                    t72 = t;
                                    if (callSite != null) break block14;
                                    if (t72.j(l16) != EnumHolder90.OFF) break block15;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4967309897880175790L, (long)l11);
                                }
                                t72 = t;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4967309897880175790L, (long)l11);
                            }
                        }
                        try {
                            try {
                                if (callSite != null) break block16;
                                if (!t72.f9(l13)) break block15;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4967309897880175790L, (long)l11);
                            }
                            t72 = t;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4967309897880175790L, (long)l11);
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block17;
                            if (t72.U(l12) != EnumHolder124.CUSTOM) break block15;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4967309897880175790L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4967309897880175790L, (long)l11);
                    }
                }
                try {
                    bl2 = t72.k((char)n10, l10).C();
                    if (callSite != null) break block18;
                    if (!bl2) break block15;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4967309897880175790L, (long)l11);
                }
                bl2 = true;
                break block18;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean R() {
        boolean bl2;
        block18: {
            block15: {
                Offhand t72;
                CallSite callSite;
                long l10;
                int n10;
                long l11;
                block17: {
                    long l12;
                    block16: {
                        long l13;
                        block14: {
                            long l14 = l11 = CrystalDamageCalc ^ 0x442CF46D2543L;
                            l12 = l14 ^ 0x4785651AFDC1L;
                            l13 = l14 ^ 0x343461E629E6L;
                            long l15 = l14 ^ 0x1785E6ED428EL;
                            n10 = (int)(l15 >>> 48);
                            l10 = l15 << 16 >>> 16;
                            long l16 = l14 ^ 0x4EECB1526F8L;
                            callSite = ReflectionInterop.a("A", (long)2342092589120805247L, (long)l11);
                            try {
                                try {
                                    t72 = t;
                                    if (callSite != null) break block14;
                                    if (t72.j(l16) != EnumHolder90.OFF) break block15;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2397431506661892356L, (long)l11);
                                }
                                t72 = t;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2397431506661892356L, (long)l11);
                            }
                        }
                        try {
                            try {
                                if (callSite != null) break block16;
                                if (!t72.f9(l13)) break block15;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2397431506661892356L, (long)l11);
                            }
                            t72 = t;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2397431506661892356L, (long)l11);
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block17;
                            if (t72.U(l12) != EnumHolder124.CUSTOM) break block15;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2397431506661892356L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2397431506661892356L, (long)l11);
                    }
                }
                try {
                    bl2 = t72.k((char)n10, l10).C();
                    if (callSite != null) break block18;
                    if (!bl2) break block15;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2397431506661892356L, (long)l11);
                }
                bl2 = true;
                break block18;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean fV() {
        boolean bl2;
        block18: {
            block15: {
                Offhand t72;
                CallSite callSite;
                long l10;
                int n10;
                long l11;
                block17: {
                    long l12;
                    block16: {
                        long l13;
                        block14: {
                            long l14 = l11 = CrystalDamageCalc ^ 0x66E752CB9B9EL;
                            l12 = l14 ^ 0x654EC3BC431CL;
                            l13 = l14 ^ 0x16FFC740973BL;
                            long l15 = l14 ^ 0x354E404BFC53L;
                            n10 = (int)(l15 >>> 48);
                            l10 = l15 << 16 >>> 16;
                            long l16 = l14 ^ 0x26256DB39825L;
                            callSite = ReflectionInterop.a("A", (long)-7035209728653760606L, (long)l11);
                            try {
                                try {
                                    t72 = t;
                                    if (callSite != null) break block14;
                                    if (t72.j(l16) != EnumHolder90.OFF) break block15;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6946730358195888167L, (long)l11);
                                }
                                t72 = t;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6946730358195888167L, (long)l11);
                            }
                        }
                        try {
                            try {
                                if (callSite != null) break block16;
                                if (!t72.f9(l13)) break block15;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6946730358195888167L, (long)l11);
                            }
                            t72 = t;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6946730358195888167L, (long)l11);
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block17;
                            if (t72.U(l12) != EnumHolder124.CUSTOM) break block15;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6946730358195888167L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6946730358195888167L, (long)l11);
                    }
                }
                try {
                    bl2 = t72.k((char)n10, l10).C();
                    if (callSite != null) break block18;
                    if (!bl2) break block15;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6946730358195888167L, (long)l11);
                }
                bl2 = true;
                break block18;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean K() {
        boolean bl2;
        block18: {
            block15: {
                Offhand t72;
                CallSite callSite;
                long l10;
                int n10;
                long l11;
                block17: {
                    long l12;
                    block16: {
                        long l13;
                        block14: {
                            long l14 = l11 = CrystalDamageCalc ^ 0x31592BB3936FL;
                            l12 = l14 ^ 0x32F0BAC44BEDL;
                            l13 = l14 ^ 0x4141BE389FCAL;
                            long l15 = l14 ^ 0x62F03933F4A2L;
                            n10 = (int)(l15 >>> 48);
                            l10 = l15 << 16 >>> 16;
                            long l16 = l14 ^ 0x719B14CB90D4L;
                            callSite = ReflectionInterop.a("A", (long)-7589482670392840365L, (long)l11);
                            try {
                                try {
                                    t72 = t;
                                    if (callSite != null) break block14;
                                    if (t72.j(l16) != EnumHolder90.OFF) break block15;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-7536468084266641624L, (long)l11);
                                }
                                t72 = t;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-7536468084266641624L, (long)l11);
                            }
                        }
                        try {
                            try {
                                if (callSite != null) break block16;
                                if (!t72.f9(l13)) break block15;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-7536468084266641624L, (long)l11);
                            }
                            t72 = t;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-7536468084266641624L, (long)l11);
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block17;
                            if (t72.U(l12) != EnumHolder124.CUSTOM) break block15;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-7536468084266641624L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-7536468084266641624L, (long)l11);
                    }
                }
                try {
                    bl2 = t72.k((char)n10, l10).C();
                    if (callSite != null) break block18;
                    if (!bl2) break block15;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-7536468084266641624L, (long)l11);
                }
                bl2 = true;
                break block18;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean t() {
        boolean bl2;
        block18: {
            block15: {
                Offhand t72;
                CallSite callSite;
                long l10;
                int n10;
                long l11;
                block17: {
                    long l12;
                    block16: {
                        long l13;
                        block14: {
                            long l14 = l11 = CrystalDamageCalc ^ 0x4B37AB0D078L;
                            l12 = l14 ^ 0x71AEBC708FAL;
                            l13 = l14 ^ 0x74ABEF3BDCDDL;
                            long l15 = l14 ^ 0x571A6830B7B5L;
                            n10 = (int)(l15 >>> 48);
                            l10 = l15 << 16 >>> 16;
                            long l16 = l14 ^ 0x447145C8D3C3L;
                            callSite = ReflectionInterop.a("A", (long)-3045690834880877500L, (long)l11);
                            try {
                                try {
                                    t72 = t;
                                    if (callSite != null) break block14;
                                    if (t72.j(l16) != EnumHolder90.OFF) break block15;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-3135028848824642497L, (long)l11);
                                }
                                t72 = t;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-3135028848824642497L, (long)l11);
                            }
                        }
                        try {
                            try {
                                if (callSite != null) break block16;
                                if (!t72.f9(l13)) break block15;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-3135028848824642497L, (long)l11);
                            }
                            t72 = t;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-3135028848824642497L, (long)l11);
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block17;
                            if (t72.U(l12) != EnumHolder124.CUSTOM) break block15;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-3135028848824642497L, (long)l11);
                        }
                        t72 = t;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-3135028848824642497L, (long)l11);
                    }
                }
                try {
                    bl2 = t72.k((char)n10, l10).C();
                    if (callSite != null) break block18;
                    if (!bl2) break block15;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-3135028848824642497L, (long)l11);
                }
                bl2 = true;
                break block18;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean y() {
        long l10 = CrystalDamageCalc ^ 0x5935C756AD6FL;
        long l11 = l10 ^ 0x7080041BABECL;
        return t.h(l11);
    }

    private static final boolean P() {
        boolean bl2;
        long l10 = CrystalDamageCalc ^ 0x1A470CDC870AL;
        long l11 = l10 ^ 0x18DAC80A2F33L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        try {
            bl2 = t.J(n10, n11, (char)n12) != EnumHolder31.OFF;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-9003754299199012019L, (long)l10);
        }
        return bl2;
    }

    private static final boolean f0() {
        boolean bl2;
        long l10 = CrystalDamageCalc ^ 0x8A04C34688L;
        long l11 = l10 ^ 0x40483BBB4533L;
        try {
            bl2 = t.j(l11) == EnumHolder90.GAPPLE;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4795814523053736655L, (long)l10);
        }
        return bl2;
    }

    private static final boolean v(ItemStack itemStack) {
        boolean bl2;
        block8: {
            block7: {
                CallSite callSite;
                long l10;
                block6: {
                    l10 = CrystalDamageCalc ^ 0x79D6EE5C24C9L;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)2380984970122352885L, (long)l10);
                    Intrinsics.checkNotNullParameter(itemStack, (String)((Object)Offhand.b("i", (int)1962, (long)(0x6001538C8A631ECAL ^ l10))));
                    callSite = callSite2;
                    try {
                        try {
                            bl2 = Intrinsics.areEqual(itemStack.getItem(), Items.TOTEM_OF_UNDYING);
                            if (callSite != null) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2364212485937455246L, (long)l10);
                        }
                        bl2 = itemStack.hasEnchantments();
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2364212485937455246L, (long)l10);
                    }
                }
                try {
                    if (callSite != null) break block8;
                    if (bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)2364212485937455246L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean v(ItemStack itemStack, ItemStack itemStack2) {
        long l10 = CrystalDamageCalc ^ 0x4134D19C5341L;
        Intrinsics.checkNotNullParameter(itemStack2, (String)((Object)Offhand.b("i", (int)1962, (long)(0x60016B6EB5A36942L ^ l10))));
        return Intrinsics.areEqual(itemStack2, itemStack);
    }

    private static final boolean D(ItemStack itemStack, ItemStack itemStack2) {
        long l10 = CrystalDamageCalc ^ 0xB8AC1C243BFL;
        Intrinsics.checkNotNullParameter(itemStack2, (String)((Object)Offhand.b("i", (int)17636, (long)(0x719810858FD5BA80L ^ l10))));
        Item item = itemStack2.getItem();
        ItemStack itemStack3 = itemStack;
        Intrinsics.checkNotNull(itemStack3);
        return Intrinsics.areEqual(item, itemStack3.getItem());
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block31: {
            block30: {
                block29: {
                    block28: {
                        block27: {
                            block26: {
                                Offhand.ab = KeyCombiner.a(7810223032405138091L, 995967270608714462L, MethodHandles.lookup().lookupClass()).a(272799274368178L);
                                EnumHolder135 = var31 = Offhand.ab ^ 105936315330397L;
                                var33Fixall = EnumHolder135 ^ 120637196305870L;
                                Proxy = EnumHolder135 ^ 55004137259413L;
                                var35_2 = (int)(Proxy >>> 32);
                                var36_3 = (int)(Proxy << 32 >>> 48);
                                var37_4 = (int)(Proxy << 48 >>> 48);
                                var38_5 = EnumHolder135 ^ 91234553462733L;
                                var40_6 = EnumHolder135 ^ 113105035995057L;
                                ShaderManager = EnumHolder135 ^ 74996221869340L;
                                var42_7 = (int)(ShaderManager >>> 32);
                                var43_8 = (int)(ShaderManager << 32 >>> 48);
                                var44_9 = (int)(ShaderManager << 48 >>> 48);
                                var45_10 = EnumHolder135 ^ 104032910364877L;
                                var47_11 = EnumHolder135 ^ 33822955550495L;
                                var49_12 = EnumHolder135 ^ 132981146504443L;
                                var51_13 = EnumHolder135 ^ 99412875980898L;
                                var53_14 = EnumHolder135 ^ 82192454126344L;
                                var55_15 = EnumHolder135 ^ 51498196737337L;
                                var57_16 = EnumHolder135 ^ 34021241338835L;
                                Offhand.hb = new HashMap<K, V>(13);
                                ReflectionInterop.a("A", (Object)new ModuleBase[5], (long)-6221356305670651607L, (long)var31);
                                var22_17 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                Internal36 = SecretKeyFactory.getInstance("DES");
                                ReflectionUtil156 = new byte[8];
                                EnumHolder136 = ReflectionUtil156;
                                ReflectionUtil156[0] = (byte)(var31 >>> 56);
                                for (var23_18 = 1; var23_18 < 8; ++var23_18) {
                                    EnumHolder136 = EnumHolder136;
                                    EnumHolder136[var23_18] = (byte)(var31 << var23_18 * 8 >>> 56);
                                }
                                var22_17.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                                var29_19 = new String[163];
                                var27_20 = 0;
                                var26_21 = "\u008e\u008d\u0017\u00958\u00e6<0\u0094E\u00986\u008a\u0083\u00a07\u00ea\u009c\u00dd^s\u00a8\u00e4\u0003\u00be\u00ec\u009fhCv\u00c6\u001c\u0004]%\u0094\u009f\u0087\u00c2\u0085\u0018\u00b1+\u00ea\u00e1\u008d\u009d\f'\u00fc\u00a4\u00db=\u0086`N\u00d7\u00fa5_\u00e4\u00a8\u0097\u00ae\n\u0018\n\u0090\u00b8\u00ef\u00aal\u000e\b7\u0002\u00a9\u00b5\u0004oN\u009fl\u00c0U?\u000e@\u00fct0\u009f8\u00e3\u00eca\u00ae\u00db!\u00a7[x\u00a4\u009aD\u00bf\u00d4\u0088\u0087\u00ac\u0014\u0084\u00d7B\u00b8\u0093l\u0099\u00e7\u008d\u008aS\u00b6R\u00ff`\u00f2>\u00da\u00a5\u009e\u0091\u00a0\u00e7lAz\u0098\u00e9\u0018\u0085\u008c\u0086\u00a2\u0086^F$\u008a0\fh\u0085\u00d4Q\t\u00d1\u00aay\u0001[\u0083\u00b1\u00a7 }^\u00c7\u0098\u008f\u00f7\u00901{(\u00d6\u0085\u008f\u00a0\u0004\u00ba\u00d9v\u000b\u007f\u00ba\u00a8H\u00efp\nSm\u0091\u00a5\u00d5\u00f30\u00e0'\u00c6.,\u00e0S\u00c3O\u00dbDQ\u0095F\u00d8\u00bb\u0096\u0001\u0087\u0097\u00efn\u00f4\u0001\u00cf\u0001g\u00bd\u00f1Z\u001d\u000b&\u00b1!B\u00da\u0004Z\u00ba\u00a6\u0010\u0089\u00ee\u0013\u00b1Ax\u0018z\u00ef/\u00d9(\u0091\u009d\u000e\u00e8N\u00fd&\u00e6\u00b2:\u00bew\u00ad\u00f61\u00d4Gk\u00fd\u0018\u00f6\u0019\u00c0\u00fddO\u008a\u00daS\u00a0R\u0011\u00fbY\u001a\u0089I\u00e8,v\u00e9\u0001\u00b8\u000b(f\u00f0\u00e8*\u00d1T\u009f-\u00b7x\u00ca\u008b\u00fae\u00e6*J\u0012W\u008e\u007f\u00f0\u0094\u00a2\"{\u009fW;\u00cf\u00ec\u00cckrs\u00ad\u0091\u008ah\u0013H@\bv\u0084}\u00ed\u00ab\u00a1\u00f1\u00b6]!zf\u00ce\u00e1\u0082\u00f3\u00af1\u0017\u00fd\u008b5\u008b\u00ebb\u0010\u00fc\u001c]\u009f{\u00cb\u00e2\u00da\u00d8\u00b6\u00d4\u000bs\u0002\u0013\t\u00c4[\u0017PR\u00dfUi\u00f5\u00d1\u00c4\u0081,\u00bc\u00de\u0091\u001a`cL\u00d0\u00802\u009f%7\r\u00c4 \u0091\u0083\u0081S\u00dcX\u0005y\u0000\u00d0.N\u00c1(#\u00eaW\u0013\u00d9\u00db\t-p\u009d\u001cu\u00b0\u00ef\u001a\u008ch\u00b50\" u!Fm\u0086{\u00aaJU`\u0007Y\n\u00cb\u00e4]\u00ef\u0080-\u000f\u00e4rot\nv\u00aa\u0086k\\j[\u009akM\u00e5\u00bc\rn\u009cR\u009a\u00df\u00f53\u0081\u0010\u0091\u00881\u00fc0l\u00972`\u00c1J=\u00e6V\u0095x8\u00fd\u00ba\u009fJ\u00c0b\u00d3D\u0094\u00eb\u0095\u00b0~\u00b7\u00c7\u0004T\u009d\u00e4\\\u00d5b\u00ef8N\u0087Ox\u00aaI\u00fe`v\u00c9,\u0084n\u00c0\u00a4\u00ed`\u0019\u008a\u0013b\u000f\u00d1}#\u0010P\u00c7\u00f1\u00d6\u00d7\u00f7\u0018xq|\u00c8\u0083\u00d3\u00b3\u00f7\u00ed\u0098\u00b6\u00e1\u00872\u00f7\u00fei\u0019:\u0011\u000f\u0080},\u0010\u00a3~\u00f2\u0002O\u00e5o\u00b1\u0018~\u00c39\u00ca\\\u00d5H\u0010\u001e=\u00ad\u001c\u0019x\u009c\u0012\u00ab\u0092|\u00b0\u00ca\u0098\u00e6\u0096 P\u00c7\u00ce\u00ad~\u008b\u00ab\u008d\u00e9a\u00c3\u001b\u00bb\u00b0\u0090\u00f4\u00f6\u00a2\u00bd.\u00f2\u00c2\u00ae\u00ae\"Vy\u00be~C\u00dc\Translator\u00fd\u009c\u00f5\f\u0017\u00dbz\u00c6\u007f3\u000e\u00a0\u00f6\u008f\u0002\u00eb\u00daQ9\u00f4#\u009f\u001b\u00b7\u00a1\u0015\u00f6\u00d0I\u00fc\u0000p-^\u008c\u00d3\u008b\u00aeSzt\u00f1~\u0002W\u00cb3EC5H\u00c6\u0084\u001b\u0096\u00a8\u0010+[\u00b0\u00da)\n\u00e2k\u0085\"d\u008b\u00c8\u0007\u00e2|\u0010\u008a\u00e0g\u0097\u00d4I./r\u009e\u0091'\u00f8\u0096<\u00c0 W\u00e0\u00b1%\u00de\u008eHi\u00bbD\u00fb,\u00d9\u00f0(\u0098l\u00b4\u0093\u00a2u\u00d1\u00fd\u0000L\u000e\u00a6\u00ec\u00b8`V}\u0010\u00a4f\u00da\u00f3\u001dRmqA\u009dw\u00a4z\u00e7U\u00dc\u0010\u00f1x\u00b9\u0002]\u00bf\u0014.\u00b5\u00d2\u00e9NTuk\u00de k\u0091\u00894g\u00b2\u00e7\u00dc\u008f:t\u00baCM\u00da\u009bH\u00f2\u00fc&\u00e7\u00e9\u00df\u0085>\u00f7\u00e1\u00c2Q\u00c5lY8;\u00e8n\u00e1\u00c9\u0011P$\u00e2\u00a2*\u0093\u0086\u00c5\u0082\u00ccq\u0007<\u00dc\u008b\u00abj\u00be\u00df\u0004T\u001c\u00f8\u0013\u00f2\u00ad\u009b>+q>\u00cb\u009fvW]\u0004\u00ad0w\u00e8\u001fL4\u00a9M\u00b9\u00d7]\u00ad \u00bd\u0000\u00bd\u008b\bj\u00e9\u0087\u001aL\u00c9\u00a1}\u00dfU=\u0019\u0080?H.\u00ec\u00ef\n\u00e7y\u0087\u00fb\u00db\u00b6\u009cr\u0018\u00b3o\u00ac3\u0013pJ\u00db\u0010\u00ac\u0006\u0007\u00105t&\u00fduX\u00d3\u00f36h\u00b7\u0010\u0096\u0099*K\u00d2'*\u00c3\u00ef4\u009c\u00d8\u0091\u00b7\u0095\u000f\u0010A\u00e7g9\u0002\u0007\u000f\f\u00a3O\u009e \u00fa)\u00c4, \u008a\u008b\u00bc\u00ad\u00bb\u00bb\u00fe,ec!^\u00b8\u00d0r\u00d0\r\u00fc\u00bd;*\u00ac\u0001u\u00d9\u0094\u00a8k\u001d\u0012'\u0091(`\u0003\u00d1\t\u00bf\u00bc\u00b9\u00f7&\u00ab\u0083\u00935s4\u00f1o\u00e6\u00ccj\u00a9q<\u008e\u00a3\u00e1\u0013&\u00f8\u008e\u00a5+\u00e5o+fe\u009dN\u0086 \u00db\u00af\u00ad\u00eb\u00c8Q\u00b4\u00fe\u0016)\u00dc\u0013\u00e7\u0086Sae\r_<\u00967 \u00e6\u009a\u0084\u0088(G\u00bb\u00ccb H\u00a1c\u00a1\u00d5\u00aa-\obfMemberA\u00e9\u00cd\u00ab\u00b4\u00a4B\u00f68L\u0002\u001e\u00eb\u0019%\u0088\u0010<n\u00a5\u0011\InventoryManager!0\u000e\u00e2\u00e8[\u00d1j\u0082\u00f0\u0085\u00f5 \u00d5\u00d7LHnu\u0088~\u00f43v\u00b64\u00f3z\u00a1\u00a2\u0088W\u00d8Xz/\u00e9\u00dc\u0007\t<\u00c3\u00c4\u00caP\u00fbTh\u008f\u00b3 \u0004\u0087\u0016u\u00d8=\u009a\u0006}_\u00d3\u00ad\u00e2\u00c7N\u00b3d\u00a9<:S\u0088\u009d\t{\r1\u0090\u008dQF\u0014(\u008e\u0082\u00c4v8\u00d2\u0015\u001d\u008d\u00bc\u00d8\u00e8\u0000\u00f5\u00f3\u001dffZ\u00d6\u00ed\u00f9\u00few\u00e1S\u000b\u0080\u00b8S\u00e7\u001f\u00e5\u00d8\u007f\u00bc,D\u0018\u00a1 \u0005G6\u0014\u0017\u00dbO\u00d5F[\u00bbt\u00d1z.\r\u00b1\u00a6\u0010]\u00887\u0002\u00f2\u0083xezI\u000e\u00e9\u00d2(\u00db\u00d3f\u00e4\u00c1\u00e8k\u009a\u0083\u008au\u00ff[\u0099\u00ed\u00f1\u00eck<\u00eel\u00fa\u00b0\u00ac\u000e\n\u00a7_\u0011\u0003\u009dt@V;\u008fN\u009d\u009b\u00f4(\u0089\u00aa\u00b5i\u00b2\u001e\u00ca\u00c3\u00f2\u00e4@uw\u0097\u008a`\u0096~\u00b5\u00cf9\u008c\u00e5kE\u0013\u00ef\u00d2g\u0018yU\u009bb\u00b3\u008fo\u00del\u0082(\u00ce\u00b4\u00b3\u00d86\u00c3I\u00c5\u00fczC\u00eb,q3\u009b\u0088\u0081S\u00bd\u00c4\u0017\u000f\u00cb\u00b8\u00be`N\u00b2\u00b4\u00bd\u00a0\u00f5\u0091\u00bb\u00d3\u001dg\u00f2\u009c8\u0093\u00f2\u0005\u00afd\u009b\u000b\u00e9\u00b0\u0091H\u00be\u00ed)Jf\u00bbj\u008c\u00c8YMg?J\u00d6z\u0099^\u00fd&\u00f5\u00fd}n\u0099A\u00c5\u00cf\u008aKX\u0081\u00c7\u00f2\u0095,\u0099\u00a0l \u0099yL\u00b2\u0011\u0018\u00f2\u000e\u00ab\u00e2\u00b5\u00c7\u00cb\u00d1\u0080\u0003^f\u00ad\u00a1\u00fbu\u0012\u0013$\u00d7\u001a\rr>\u0010,+\u00ac[\u00f4Qg\u000e\u00b4\u008a\u008eM\u00ff8`\u00ab\u0018\u00d7=/\u00cfa\u00e4\u00f9\u00d2Gww\u0091\u00a2\u0097\u00a9\u00e9Q(\u001f\u00db\u00c5.\u00d4\u00a7(\u00ae\u0085e\u00bd\u0086\u00e3\u00f1\u00fb\u00b6Z\u00eb{\u0089\u00e5\u00c9L\u0016\u00da\u001c)\u00e4\u00c6\u0013@\u0099\u00ae\u00c1_P\u007f\\R\u00de\u00ab,7\u00ae\u00cc\u0017\u000fx\u00bc\u0096\u0016\u00ac\u00d0$\u00ad\u00c0\u0091o\u00aa\u00b1\u00ea\u0092z9\u00b7\u00acY\u00db\u001cN\u00ae>\u00fb\u0001\u0000\u00f65NP\t\u00f1=rh\u00d4l\u00f0\u00c6\u00fc\u00a4\u008d\u00cd\u0080(\u00ee\u00ab\u00afi2\u00d4\u007f\u00bd\u0084\u00bb%\u00fb\u0003Sj\u00c60\u00cd\u0011\u0013\u00abL\u000f\u00ffy\u0007\u00f7\u00b2\u0093D\u0016\u00b7B\u008fB\u00cb\u00cf\u00ca\u00fa\u0090;\u00fb\u00b8\u00d0\u00ae\u0082:\u00d8\u00b2$C\"\u00d3\u0011W&\u00c5\u001c\u00914\u00bai\u00c9\u00d5\u00f74mi\u00ab\u00a7\u009b\u00c1\u0099\u00ed\u0018\u001c\u0014\u000f\u008e\u0014\u00ef/Q'\u008f-Tz\u0001\u00af\u00e5\u00a3#\u008b$\u00162<\r8\u00dd\u0017\u00ef[Pd\u0092>\u00a3\u00c1\u00962\u00ea\u00c9\u00c9\u00e3\u00e2\u00aa\r\u00e0[\u00fdY\u001e40\r\u00b4\u00cd\u00be\u00a5\u000e\u0096%\u00ee\u00b3\u0092\u00ac\u0091\"BA\u00c1\n\u00fdD\u0098\u000bfc\n\u00d9\u00cce\u00c1\u00fe8\u0006\u008d\u009e6r\u00a4{\u00f5\u0011f\u0000\u00b3\u00c4\u00fa\u0083P\u00be\u00b79\n\u00e2h\u00ec\u001d\u000e\u00af\u0083\u0093\u0080\u008d\u0004\u001a\u00f8\u00dd&u\u008f=\u00f7\u00bc_E\u00ce\u00811\u0007?\u0011o\u00d6\u00b5\u0005\u0002\u00c8$m Px\u0000v\u00e1\u00b8\u00c9\u0012\u00c1\u00ed\u00d1\t\u00f9\u00e5\u0004\u00d5\u00d9\u00b9\u00b6o\u00b9\u00af\u00b9\u00fe}n\u00e0<J\u00fc?\u00d8(\u0081\u00da\u00c9\u00c8\u00ea\u001a\u0091Gx\u00ec\u001e\u008b!4%\u00a7u\u000fgT\u0005\u0080\u00b6\u00fa\u00ff\u00e1\u00f7\u00de\u00dc\u001bHK\u0007|\u00b8,\u00bf\u00af\u00c5)\u0018\u00baF\u00bd\u00af\u007f\u0083\u00eb:\u0083\\\u00e9\n\u0097\u000b\u00b8\nr\u009b3_\u008f\u00c9\u0094\u00f5\u0018\u00efW\u00e8\u00d7\u00e7h \u00d7\u00ac\u00e8\u00aa,\u00f3Q\u00cc\u001c\u00c4\u00a9\u00fbq\u00b2o\u00ecEp\u0000\u00e8\u00c8\u00ab\u009b\u00eb4F.{4\u0088\u0011\u0098-\u00ac K\u0082w\u00cb,\u001co5\u00c7\u0093\u00ab\u00b9%\u00a3\u00e5\u0097\u00d4[M\u0011\u00cbg\u00d5\u008e\u00c4x\u00f7Y\u00f7D\u00f2\u001b\u00b3X\u0094\u00c3k\u00c1t\u00af\u00f6\u00f0\u009c\u0080\u0091\u0012\AutoArmor\u00df\u00c8\u0012\u00d3\u0082|$\u00e0\u00eab\u00c88\u00a41NKv\u00b0={\u008a\n\u00ba\u00f1\u00c6\u0098\Spammer-\u00ffv\u00c5o\t'\u00c2b\u00117\u00a4~Z\u00dbm\u00e5\u000eM\u0010w\u00e6\u00c9\u00ca\u000ee\u00ad\u00c1\u00f5\u001f{\u0003\u00a9\u001b\u008d\u0093\u0010j\u008f4\u0012\u00b7\u0001\u008a\u009d\u0081\u00a90%\u0080\u00ec]\u0014\u0010>\u0007\u00c7^3\u009d\u0095\u0090\u00f4\u00ee~\u0081\u00efj\u00fb\u00e0\u0018`};\u00ffk\u00b0h\u00b1\u0085\u0086\u0004\u00f61<\u00f8\u008ff+\u00bdf\u0088\u00f2\u00f9\u0096\u0018A\u00acR}\u001e\u00c5\u00be\u00afK\u001f\u00a3\u0090!5\u00f4\u0012j.\u0080%\u00d9s\u00f6P\u0098_\u00bb\u00f19\u00baac\u0083Q\u00cbJ\u0080\u00d7\t%\u00ad\u00ea\u00b1h\u0095D\u008d\u00cf\u00e4\u0098\u009a\u0012\u00cdF\u00a1\u009b;\u00c0:^\b\u00fb\u00ee\u00d04\u00b0\u0003e'\\\u00eb}\u0002\u00d8\u00b2\u00a7\u0096N\u0000\u00a6l\u00e5\u0000\u00039.E\u00bb\b\u00bc\u00a0Z\u00ab\u00bcQ\u00c6Z2\u0005T'\u000e{\u000e\u00a47\\]\r\u001ag`4\u00e2i\u00ad\u00cb\u00ed\u0095\u0091vN\u00c0\u00a5\u00fcTp\u00b6\u00ae\u00e5\u00e0B\u00f4K[\u00e0\u00f1\u00ae'\u00d2\u0097\u00d7\u00ff\u0082<\u00fftHt\u00de^\u0019\u009c)K\u001cy\u00f2\u00b6\u00b2}\u0082\u00b6\u0083(\u0097EUlR\u0007D=\u0084\bt\u00c3(ci\u001b\u00e5{s\u00f5\u00c9\u0017\u00e9+\u00da\u00bb\u0019\u00f3\u0005qRU\u008b\u00fe\u00e2&\u00ad\u00b5\u00ffQt\u00b1\u0098<t\u00c7B\u009c\u0092\u00b5~\u009c\u00d3 \u001ePJ\u000b\u0086 \u00c3\u00c0\u001f>\u008d\u0087\u000b\u00a2?d\u0018ggi\u0099\u00c8\u00f5@\u0084\u0002z3hX\u00de\u00d4 \u00dc\u00b2\u0099\u00986b!\u009b.\u00af\u00c4\u0016\u008f\u00bep\u0002\u0089+\u00aa\u00bbf\u000f\u00ed(\\\u001f\u00e8B\u00ebK\u008a\b8\u00cd\u00e6>\u0013N\u0098\u00dc\u00c8\u0011V0\u0091\u00ec\u00b0\u00e8\u00d9\u00c6\rs\u00a9H\u00f2r:6=\u00ed\u00c4=\u00ad7\u0014\u00d8\u0088\u00da\u009dQi\u00d8\t\u00e3\u00d3\u0000\u007f\u00c3,x\u0090\u00d7\f\u00a9\u00ae\u00adB\u00f5r8\u00ebP[\u00a4s\u00f2(y\u00eb\u00e7\u00b5\r\u0080F!\u00c2\u00d9S\u00abx.\u00ac?\f:B\u00b5\u00f6\u0097X\u00bc$Ri\u00e0\u00f2\\\u00ad49D\u00d2\u00ae\u0090\u009fO\u008dJ\u0013\u00d41\u001e\u0000\u0014\u009c\u00d4\u0010<\u00cf\u0080\u00fd\u001f\u00ee\u001a\u00fbv:\u00cbx\u00a9I\u00d2Z\u0018\u00f3\u00e7\u0000_\u00b8l fb\u00cb\u00e9\u00a7\u00cb\u008c\u00aas\u001aY\u001b\u00f0\u00cc@Pb(\u00b9\u0016\u00bc\u009cl5\u00cb\u00bc\u00d9Ja\u0095\u0014\u00b0kl\u000b\u00bb\u009c\u00e37\u00b95\u00d1\u0087Y\"p\u00ad\u00ec\u00b9\u009cF\u00d0\u008d\u00ce\u00dd\u00b3\u00b3\u00a7(\u00c7\u008d\u00df\u00a9\u001b\u00b0T\u0003\u0017J\u00aeGsS0t\u008cZ@\u00b10\n\u0093\u0094\"\u0007\u009es\u00e3\u00c1\u0019\u00e9\u0016\u001eh\u0013R\u00972\u00d9(\u008a1^\u00ff\u0083\u00c6{\u0017\b\u00bcU\u00cf`E\u001a0\u00f0-M]\u00d9b\u00da#'\u0003\u00bf\r<0R\u00bc\u0090\u000e3/}Y\u0011( \u00f5\u00bd#+\u001e\u00d2P\u0092\u0081\u00b9\u00bf\u0010\u00ef\u0089\u00a4\u00c5\u00a1\u00ae\u00cb\u00a15G\u0099\u00c1\u00b3x\u0086\u00c9\u007f\u00d5=\n\u0018\u00cc\u009a\u00ee\u008c\u00be\u00ca\u00ad$\u000ea\u00d88\u00cb\u00b6\u00cd*\u00d2\u0016\u0019{kS\\|\u0010<K\u00c0v\u00f8OR\u00dc\u00b2JPS\u000e\u00a2~\u0010\u00188g\u0000\u00caZ\u00c2\u0019Y\u0014\u00cf\u00bfcoz\u001e<q\u00b7\u0094\u0097\u0088\u0003\u00d4\u00128\u00f1A\u00d4A\u0093\u0014}\u00ab\u00abe\u001a\f\u00b3\b\u0005\\s\u0011\u0096\u009a-\u00f4\u00c3\u00f6)\u000b\u009c\u00bck\u0010\u00d5\u0015^\u00b9\u00e9\u00a4\u00eal\u00fd\u0086\u0085{Mq\u008f\u00dd4c\u001f7v\u0090,\u0019\u00fa\u0084 \u00d9o \u001cA\u00be\u009fq\u00dc\u0010\u00f7=\u001f\u00c4Y\u00d4\u00ef\u00a4^P4\u00a2;:.\u00b1#\u0004#\u00f4\u00b4{ \u00f8\u0080\u00f1\u000b\u00c0)\u001c7\u0000\u001f%\u009e\u00d9\u0014\u0002lh\u00ba\\F&\u00d0?\u00131\u00a3\u00b8\u00dc\u0005A\u0096V(\u00f4/\u00ff\u00de\u00cc\u00f2\u00c5\u00ec-\u00edp\u00b8\u00e7\u00b4!\u00d32*xF\u00b9O'\u00c6$\u00f0.\u00b5\u00b4\u00dcU\u0088\u00e7\u00cb>\u00b8\u0085l\u0094u\u0010\u00bd\u00b6C\u00c6=T\u00f2\u00c5\u00f6\u00e9\u0004\u0012\u00eaA\u0011?\u0018pu\u0007\u00f36\u00fa:gU\u0090\u00b72%\t)\u0015\u00b1\u00a2\u0098U_\u00b0A\u00f0(\u00a54\u009eM&\u0094\u0015\u00bd\u00a7\u00fbq\t\u00f2\u00cc^n\u009c\u001fE\u00be\u0084.\u00be\t\u00a0\u000b9\u00e6\u0000\u001e\u0096\u00ce\u00d0\u0084\u000b\u00d7\u0000\u00c3dU(\u0089\u00a49L\u00b9N\u00a8\u00fe2Zq\u0007<\u00d6\u00e8HDZ\u00bc\u00d5x\u00c7\u00b3\u00fb\u00bf!#h\u0005\u009d\u000b\u001f\u00db;\u00af\u00a9q\u0099\u00da\r \u00e5M\u00ad\u008dO\u0098\u00c4\u00d8I?\u001ad\u00d3\u0001\u0081\u0006\u00b5\u00af\"\u00ca\u0088.\u00d8\u00bc\u0088\u00dc\u00c5;{\u008b\u0018'\u0010\u00d51\u000f\u0099\u0084\u0084C\u0014\u00ca\u009c[x\u00e7IN\u008e \u008cx\u00d7\u00ba\u00b2&\u0002\u00c8\u00ed\u00a4>\nxW\u00dbp\u0003\u00cc$&\u0094\u0018\u00d9$4\u00b3Eo\u0014\u00d3\u0092\t\u0010\u00ef5\u009eu\u00d8\\#\u0089s\u007f\u00b3\u0098\u00da\u00f4\u0084\u007f0\u0091\u00a9\u00dc\u008d\u00ae\b\u00a1|\u009e\u0019\u0010g\u00e4\u00f8\u00b25\u00c3\u00e7\u00012N\u00e1\u008d\u001f\u00f8\u000f\u008f\u009dP\u00b1h\u00b1\u0094\u00e3\u00d1Q\u00cd\u0088\u0001\u00af\n\u00ba\u0088\u001di\u00f3\u00e0\u0018(x\u00d7\u00fd\u0086\u00ab[\u00df\u00b1\tD\u00e3\u00bf~\u00da+\u00a6\u00bf\u00c8\u0091\f\u00ccg\u00ca\bYk\u00c7\u0095\u00abS\u00ac\u0004j\u009dK#;3\u00f0\u00e9\u0018\u00e0^\u0011j\u009a\u008b\u0091\u00ac\"\u0099LY\u00ac1\u00ed\u00c9\u00de\\1\u0016\u0001\u00bb7\u0092\u0018.\u00b8/g\u00d9p\u00df\u00cf\u00e6\u0010\"\u00ab\u00dd\u00e0\u00c3\u00f7\u00a6%c\u0019\u00e4\u00bc\u00b1\u00cc\u0010\u0003k\u00e5\u00d5\u00f4h\u00ac\u00ee\u0019\u00ce&\u00d9\u0086\u00fe\u0000K\u0010(\u00e0g\u00efwb\u00c1\u00f9\u001a\\\u00c4'\u000e\u0089\u008e\u00d5\u0010\u0088K@\u00d4\u00d3\u0087\u0094]\u00e2\u00ef\u009bJ\u00b3\u00a7\u0016d \u0010\u00b1\u00b4I\u00cb\u00a4\u001b\u0089\u008b\u00c1\u0014\Assistant\u00d6D\u00f1\u0098\"\u009d\u00c7F\u00f6\u0089fsX\u009a\u00f0\u0005O\u008b\u00c8\u0010@\u00f0\u0092\u00c3J\u0005\u0017\u00a3\u00cbz\u009c\u000eG\u00b2\u00da\u00da(\u0096\bt\u0014d\u0010\u00c6$\u0002\u00f8\u00d2\u00e6.\u00e7*\u00f6\u0095\u0006\u00af\u00f89Z\u00d4\u0084.\u00ea\u0098e\u00baq\u00cf\u00da\u0001t\u00fd\u0002\u00aa\u0013.x\u0018qUO\u0004\u00e5E\u00d32\u00a24<\u0010\u0016\u00d0\u00c7\u00d2N\u00f8\u00b1\u009e\u00a1\u00f6\u00cd\" h\u00d5\u009d\u00f4\u00dfYk*\u00f8\u00c3\u00b9/\u0089\u00cf\u007f\u009bg.\u00b9\u009a\u00bd\u00aa\u000fxL\u00b9\u00bfA\u00b7\u0013\u00c0w\u0018\u0089\u00c8\u008c\u00a4!J\u0086\u00c6\u00c9\tO\u008f\u00f8\u00e0o\u0010\u00e6\u0016\u00c7\u00cb%\u00c3\u00b5J(\\&\u0017W\u00ed\u00fct\u001c[\u0018\\\u00d1P\u0084\u00be^~\u00b4\\\u00aa\u0010\u00b1@Z\u00c3\u00d0\u00d3\u00cc\u00b4\u00b8?\u00ba\u00ff\u00be\u00f6\u00cf\u0081\u0085\u0080\u00a9 \r\u00e7\u00dcK\u000f[\u00cair\u00a0h\u00acT\u0005\u0019\u0006X\u001d'\u00ec\u00af\u0012\u0005h\u00a1\u00d2\f\u00ee\u00f9\u008a\u00ac\u00e7 Kv\u0094gh\u009b\u001f\u00e3\u0004\u00d1\u00a9\u00f2\u00e7:\u00f2u\u0001B\u00df\u0015b~\u0006\u0086g\u00d06dW\u0007\u00b1\u00b30g\u00d6!\u00a2\u0081*\u0001\u00aae\u00ec\u0087\u000b9\u00a8rj\u00c1x\u000ezj4\u00eb\f\u0096^\u00ff\u0018`\u00cb.\u0088&\u00e2\u00df\u008a\u00fc\u00fcK4\u00b6\u00bb\u00aa\u001c$F G y\u0018\u008d\u0010\u008c\u008e\u00ed\u00d5pkJ[\u00c2\u00a4i%\fF5m\u0019\u0093\u00f2\u00a6\u00be\u0091\u00cab\u0083\u00c4*] \u00ee\u009e\u00ba\u00f5\u00eb\u0014\u0089u\u0005\u009a\u0097v\u00f0\u00d0}\u001c\u00b7\u00ce\u00de\u0085\u00cak\u00fe>\u00bbm\u0010\u001e\u00e8\u00f3\u00af\u00ff Y2\u00a6\u00c5\u0096(\u0002\u0015\u0089\u00efJk\u00e1\u009f\u00f7GJ\u00eb\u00f2\fT\u008b\u0006\u00fc\u00e3\u00ae\u0013\n%\u00f3\u00c9\u00c6 \u00aa\\L\u00cb\u00c9m\u00ab\u00e3\u00da\u00f5\u00d1\u00ed(N\u00d7\u00b1\u00c7)\u001d#4\u00f4q\u00fdq\u009a}zl7\u00b5k8\u00945T\u009eC\u00bb\u00b08\u00a0\u00f31w\u00e9\u0002P$\u00ce\u00f2\u00a3\u00ae{9\u00a44\u00fa\u0012o\u001c\u00d51\u00cd*\u00dd\u001b1\u00d2;\u00a9\u00dci\u0017_\u00f5\u0085\u00a8>\u00beS{\u00b9J\u00d9\u00ad\u00a3\u00cb\u00b58K\u00fa\u0004\u00e9$-\u0087\u008c\u0018\u00c3\u001f\u0017,\u0011\u00f8\u0093R%\u00b1*\u00e8\u00cf\u00f5.\u00d4\u00f3\u00faN\u00da\u00ff\u00a3\u00a2|\u0085\u0085\u00d5\u00ac\u00df\u00e4\u00bb6\u0096\u00af{X_\u008ao\"\u0098\u009a\u0095\u00cb\u00bb\u00d5\u00be\u0088\u0081V\u00c7\u001f\u00b3\u00068<\u008e\u00b1\u00fd\u00f9\u0083\u008c\u00a0\u0089\u007f;\u00be\u0013Q\u0090\u0000h\u00b7\u0090\u00de\u00c7\u00dck\u00a9\u00cdX\u007f\u00f4\u00d3\u00b12N\u00a7\u007f\u00bftMc\u00a3~ds&\u0011C\u00f6L\u00a8\u0004%\u009c-\u00a9\u00e0\u009b\u00cd\u00a1$\u0090[Z\u0001Y#\u00d6\u001d\u008e#\u00f0r\\#\u00e2\u00e4n\u0095\u00a3Z\u008c2B\u0002\u00bd\u00b9\u0090[\u001fWn_`\u0016\u00d0\r\u0006>\u00bd|O(\u0000\u000e\u0005\u0012\u001b\u0092\u0003\u00d5_\u00f3D\u008e\u001bn3\u0018C\u008dd\u00e6\u00cb\u00ce\u0084G.U\u009b[4\u0018\u00bf\u00c0\u00ad\u001a\u008c\u00c4q\u00e3#\u0003YrJaA\u00adu\u00c9eK\u00d4[\u00e6\u00fd\u0010\u00e3\u0081\u00fe \u00fb\u008c\u00e9]f2\u0016NW\u0099\u009f&0,-\u0005\u00a2\u00ff\u001fD\u009e\u009a\u0099\u00a0\u00e0B\u0093\u00a6uz\u0086\u00d4\u008d\u0095\u0002\u00b4\u00fc\u0010\u00ee\u00c8j;N\u001e\u0006\u0001\u00c2\u0016_\u00cbW\u001f\u0084\u0080\u00c3\u00901\u00e3$\u0090A ;\u00a8\u001f\u0088\u0080Z\u00b0\u008d\u001e\\mG\u00cc\u00bc\u00e1\u00f6\u0081\u0091\u00fa@R\u00c9^\u00be\u001f\u0081\u0098\u009cb*\u00013 8,\u00a8\u00e0\u00cd[3\u001b\u0081\u00ad\u00c2\u00fa\u008d\u00cc6\u00ef\u00d4\u001d\u0006\u000b\u00fb?s\u0091\u0088\u0003\u00ae\u00f8\u00cc\t|\u00f6(>\u009a\u001d\u00f89O\u008e\u0091Pm\u009f6\u0097\u00ba\u00bcG5\u00f39\u00e4\u00f4g\u00ab\u009e\u001e\b\u0081\u00c0[\u00fccv \u008c/\u00ba\u00eb[ \u00f9 o\u001erL\u008a\u00e4<\u00e7\u0084\u00d1\u00f8i\u00a1y\u0087\u0094\u00c4\u001e*\u001fM\u0000\u00ac\u0000-\u00f7)\u0092\u00f2&\u008c\u00da\u0010\u00da\u00b3\u00a0]M+\u00ad\u00dc\u008f\u008b\u00b1w\u00e2\u00ca\rE(\u0095\r\u008fv#488zq\u0094\u00fc\u0090\u008d1Au\u00c7\u009aF\u00c8\u00f41\u00c7\u00b9s,\u00b7\u00c0\u00ef\u00bb\u00eb!\u00cb\u0010\u00e4\u00897\u0094\u00a9(\u00d4\u00d9\u00aaJ\u00b8\u0015\u008fv\u00df\u00c0\u00c5@\u0085\n\u001c\u0082\u0016\u00aa,\u00ef'\u000f\u00ca\u00dfV\u008b`\u0098\u00cb\u00c9\u009e\u00bcP\u00f7\u00f6D\u00db?Ms Hj\u0083G\u00da\u00a9Y\u00b3q\u00e7$n \u00d7Hc\u00ff\u00a2Q\u008b;\u001cT\u0001c\u00da\u008b\u00af\u0002z5%8\u00a37H\u00abf(\u00ad.\u00beG\u00a4:>J\u00c1\u00d6+\u00e8\u00cc\u0085\u001e\u00d1~&\u00ec\u00abk\u00e3\u00ce\b\u00aa\u00b9\u000f\u009d\u008a\u008b\u0098\u0007R\u0001\u0016\u00ff\u00b7~\u00d4\u0014`\u001f\u00aa\u00ee\u0091\u0013\u008d\u00d8\u00d1  \u00878\u00c80\u0004\u00d8H\u00e0\u00a0wk\u00bca~b\u0087\u00ca\u001a\u001dn\u009d\\\u0087\u00fbi\u0084\u00e1\u00ac<\u000f\u0004\u00a6\u0010\u00b0\u00cc\u00acs\u0099\u0097\u008e0h\u00e0Adr\u00c4\u00eaO\u0010\u001d\u0094\u00d6<\u00deFN\u00cc\u0015<Z$\u00fbQ\u0015\u00e6\u00103^\u0017Mk\u00e2F\u00ef W\u00f0Ot\u00a8\u0004?(\u00aa\u009d.\u00acu\u00cd\u0080\u00d0iY\u00b0L\u0087pwV+/\u001f\u00ed+1\u00c6\u0099a\u00c4\u001e.\u000f1\u00d0\u001e\u00e9R\u0092C\u0096[qD \u009b\u00a6%\u00a2\u00eb\u008c\u00ff\"i\u009ac#P\u0014&WatermarkWidget\u00a9\u00e3M1\u00ec\u00aeA\u001a\u00cd\u00ea\u00e1sa\u00bb\u009a\u00c2@2h4\u001a\"\u0081\u009e\u00bbf*\u0089\u00a2\u0019\u00a0\u00feW'\u00c4V\u001f\u000e\u00c2\u000fO\u00ff\u00f1o\"\u00e9\u00cf\u009f^\u000b\u0012\u00f2,\u00e2\u0007\u00aa\r(\u00e0N\u0082@\u00d7Y\u0084c\u00a8\u00ec\u00e5\u00ec\u00bf\u00fb\u0080\f\u0003\u00d7\u000f\u0087E\u00ed5\u0018\u00dde$\u000f\u0005\u0017\u0002XX\u00cf\u00df\u000f\u0086(!\u00des\u0014\tNe\u001d4\u0093 \u00f15\u00970\u0001\u0084|\u00ebc\u00bc\u001c\u00d1\u008c\u0087\u0097\u00b1'\u00feT\u0014\u00a9w>NP,A\u009f\u00154k.\u00108\u00dc[Y\u00d6\u00834\u0084\u00a2dG\u00c5+)\u001ez0j\u00d0\u0094o\u00bd\u0010\u00e6*\u00c9_\u0011\u00e5\u001f\u00c6P\u00f6c\u00f5\u00b7\u0098\f\u00bdT\u009d\u0018\u00dc\u00a5}\u009c\u00ee\u00d2^T>x\u00ae\u0087*C\u00e3~c\u00f2\u00fbA\u00f3\u0091J\u0010l\bu\u00d2\u00b2\u00e1e4\u00e9\u00e1+\f\r\u00de\u00ae\u001f\u0010\u00b6\u0001\u00f9\u007f\u00f9\u0010\u00d6t\u00ae\u00e7'\u00c5\u00d1[\u009e\u00a5\u0018\u00e9\u0092\u0093m\u00a1qX\u00e2#\u00c1\u00a9\u00e7\u00b8XR\u00d0'C\u00fe\u00f0f\u00a5\u0010\u009d\u0018\u00f0\u00de\u0097\u009d\u008bI\u00e5\u001fl\"\u00b7q>al\u00f0\u00bc\u00c5\u0014\u00a3t\u009c\u00eaM\u0018np\u00bf\u00a1$\u00ba\u00bb;\u00d2\u0010_\u0099A\u00b6\u00ee\u00f4\u00c4\u0016\u00a7\u00c7\u00a4\u0086\u00f3\u00ec8vF\u00e4vW\u009fz\u00e8\u00d4\u000f6\u00f3y\u0098@\u0013x\u00e9\u0086\u00d7\u00e2\u00d4\u0081\u0016j\u00fe\u0004\u00ea\u00ac\u00b4)\u00dcc\u00d4\u00c6\u00c5\u008fKpY\u00d4\u0095\u00ce\u00b2\u008bH_\u00cf2<\u0017#\u00ccy\u0010\u00d7\u0010\u00b2\u00b2J\u0003\u00f7\u00d2 r\u00fc\u00dcKKTK\u0097S\u0010\u009f\u00fe\u00eb\u009f\u00b7%1\u00a9z\u00a4\u00f0\u0013t\u0084\u0090P \u009c\u00f3\u00a7\u00fa\u00cb\u0012l\u00a9\u00df\u0002\u00d6\u00b5\u008d\u00ab%\u009dn\u00a9a\u00e2Q\u0093\u00a3+\u00dc\u0081\u00ad\u00c9\u00d6\u00c2\u00a0\u009e\u0010\u009c\u00f0\u001e\u00ba\u0081\u00d7\u0083\u001e\f\u001f\u00d7%\u00e6g)%\u0010\u00a8\u00112\u00eb\u00b2\u000bj\u0083u\u00df\u0085^\u00d2\u00d0h\u00ff\u0010\u00c2\u00bf}\u00a9*V\u0096\u00a5\b\u00d8h\u009dk7\u001c\u00c40{\u009e\u008b\u001a\u0005\u0090h\u0013~w\u00a9=!6i\u0096\u0095\u0019\u008f\u00af{I\u00ba\u00f2!\u00de>\u001a\u0090@\u0002\u009e\u00bd\u00d4;i\u0001\u00c1\u0019\u00c1t7\u00bf\u00cd\u00e3\u00ab\u0089\u00c40\u00a7\u00cd\u00b3\u001e\u00b2\u0083\u00d8:,\u008b\u001dp\u001b\u00dfyP\u00de\u009fZl\u0012\u0086\u0093\u00ec\u00e4%\u0091\u00d2\u00b5}\u00e5R\u009d\u00a8\u00be\u00be\u0098\t}\u009b;\u00bd\\8\f\u00f4[\u0017 D,\u001d\u00c5J^\u00ef$\u0081\u0093\u0085$\u00d7\u00a2\u00bb\u0005\u008e1\u00e1yJ[\u00d4\u00ac\u00e2\u00ab\"\u00b1V\u00ff\u0006\u0083(\u00b46\u00ea\u00fc\u00c9z\"BowMinecart%\u0015N\u00b8\u00b6\u00f5\u0017{\u00f9\u00edF\u00a3\u00f7\u00ab\u000ft+\u00f0\u00b3\u001a\u00b4\u001a\u00ceU\u00ce\u00cb\u00a7L\u0084R\u00c8 \u00a2[H\u00ed\u00baW\u00e4\u0086\u00fb,Q}\nn\u00fc\u00f3\u00ac\u00f6>\u00b4k\u0091\u00ba\f\u00bdZ\u00e4a\u001b\u009ag\u0090\u0018\u001b7\fr\u00c1B\u00cc\u00d1\u0010\u00be,\u00d9\u00d3U\u0000\u00baI\u00bfd\u00c3l\u00eb\u0018]\u0010\u00d4\u00ab,\u00e8\u00f8\u00a3\u00c4\u008c{\u00e9\u00cb\u0093\u00ed\u00ee\u0013~(\u00d6\u00de\u0012\u00e5^\\\b\u00d5=\u001fM3\u00f9k\u00f9\u00d0wGn\u00a4\u00ae5\u008dC\u00b6p\u001f\u000e\u00b2\u00c8\\\u00baQ\u00bc5^6+[\u0081 \u0089\\\u00ed\u00ea\u0080\u00e2\"\u0003\"\u0018\u00bc0R>\u0099\u0084f\u00c1p\u00fe\u0080\u0018\u00df\u00a5\u009bQ\u001b\u008d\u00c0\u00fd\u0013\u0002\u0010_\u00e3\u00d0}\u00d6!\b\u00e1\u00ee'\u0089\u0091\u00ca\u0019\u00d2\u0014\u0018\u00a3?\u00e22\u000e|A\u00e8!\u008au\u0017\u00f4J \u00d1\u00fex\r\u00bev\u0002\u0015\u00a2 G \t/t]\u0081\u00abP1\u00ab\u0090\u0019A\u00cdj\u00d3\u00a5\u0084\u00b7au\u00da\u00d4\u001f^\u0006|\u00b8P\u00c5\u000b(\u00d1eR\u001a\u00a4!\u00d9\u00cb\u00dav\u00bd\u00be\fV\u008c\u001e\u0088W%z\u00c1\u00bb64\u00d0K\u001f\u0095\u00c3\u009fZ\u001e1\u00eb\u0017s\u00d9\u00d0\u00c4\u009b@z\u00af6\u0005T\u008f\u00dco-\u00c1\u00d7\"\u00c5\u00ee\u0093NZ\u0083`\u00ab\u00c5\u00b5A\u0099.f3y]\u00e7%\u000b\u00f1\r\u001b\u0002Dm\u008f\u00d2\u0006(\u0091\u00ea3\u0097\u0093!\u00afr4\u00c0\u00a7\u00bdw\u001f\u009e\u001d\u00ff\u0097\u0085\u00b5\u00ca\u00b6";
                                var28_22 = "\u008e\u008d\u0017\u00958\u00e6<0\u0094E\u00986\u008a\u0083\u00a07\u00ea\u009c\u00dd^s\u00a8\u00e4\u0003\u00be\u00ec\u009fhCv\u00c6\u001c\u0004]%\u0094\u009f\u0087\u00c2\u0085\u0018\u00b1+\u00ea\u00e1\u008d\u009d\f'\u00fc\u00a4\u00db=\u0086`N\u00d7\u00fa5_\u00e4\u00a8\u0097\u00ae\n\u0018\n\u0090\u00b8\u00ef\u00aal\u000e\b7\u0002\u00a9\u00b5\u0004oN\u009fl\u00c0U?\u000e@\u00fct0\u009f8\u00e3\u00eca\u00ae\u00db!\u00a7[x\u00a4\u009aD\u00bf\u00d4\u0088\u0087\u00ac\u0014\u0084\u00d7B\u00b8\u0093l\u0099\u00e7\u008d\u008aS\u00b6R\u00ff`\u00f2>\u00da\u00a5\u009e\u0091\u00a0\u00e7lAz\u0098\u00e9\u0018\u0085\u008c\u0086\u00a2\u0086^F$\u008a0\fh\u0085\u00d4Q\t\u00d1\u00aay\u0001[\u0083\u00b1\u00a7 }^\u00c7\u0098\u008f\u00f7\u00901{(\u00d6\u0085\u008f\u00a0\u0004\u00ba\u00d9v\u000b\u007f\u00ba\u00a8H\u00efp\nSm\u0091\u00a5\u00d5\u00f30\u00e0'\u00c6.,\u00e0S\u00c3O\u00dbDQ\u0095F\u00d8\u00bb\u0096\u0001\u0087\u0097\u00efn\u00f4\u0001\u00cf\u0001g\u00bd\u00f1Z\u001d\u000b&\u00b1!B\u00da\u0004Z\u00ba\u00a6\u0010\u0089\u00ee\u0013\u00b1Ax\u0018z\u00ef/\u00d9(\u0091\u009d\u000e\u00e8N\u00fd&\u00e6\u00b2:\u00bew\u00ad\u00f61\u00d4Gk\u00fd\u0018\u00f6\u0019\u00c0\u00fddO\u008a\u00daS\u00a0R\u0011\u00fbY\u001a\u0089I\u00e8,v\u00e9\u0001\u00b8\u000b(f\u00f0\u00e8*\u00d1T\u009f-\u00b7x\u00ca\u008b\u00fae\u00e6*J\u0012W\u008e\u007f\u00f0\u0094\u00a2\"{\u009fW;\u00cf\u00ec\u00cckrs\u00ad\u0091\u008ah\u0013H@\bv\u0084}\u00ed\u00ab\u00a1\u00f1\u00b6]!zf\u00ce\u00e1\u0082\u00f3\u00af1\u0017\u00fd\u008b5\u008b\u00ebb\u0010\u00fc\u001c]\u009f{\u00cb\u00e2\u00da\u00d8\u00b6\u00d4\u000bs\u0002\u0013\t\u00c4[\u0017PR\u00dfUi\u00f5\u00d1\u00c4\u0081,\u00bc\u00de\u0091\u001a`cL\u00d0\u00802\u009f%7\r\u00c4 \u0091\u0083\u0081S\u00dcX\u0005y\u0000\u00d0.N\u00c1(#\u00eaW\u0013\u00d9\u00db\t-p\u009d\u001cu\u00b0\u00ef\u001a\u008ch\u00b50\" u!Fm\u0086{\u00aaJU`\u0007Y\n\u00cb\u00e4]\u00ef\u0080-\u000f\u00e4rot\nv\u00aa\u0086k\\j[\u009akM\u00e5\u00bc\rn\u009cR\u009a\u00df\u00f53\u0081\u0010\u0091\u00881\u00fc0l\u00972`\u00c1J=\u00e6V\u0095x8\u00fd\u00ba\u009fJ\u00c0b\u00d3D\u0094\u00eb\u0095\u00b0~\u00b7\u00c7\u0004T\u009d\u00e4\\\u00d5b\u00ef8N\u0087Ox\u00aaI\u00fe`v\u00c9,\u0084n\u00c0\u00a4\u00ed`\u0019\u008a\u0013b\u000f\u00d1}#\u0010P\u00c7\u00f1\u00d6\u00d7\u00f7\u0018xq|\u00c8\u0083\u00d3\u00b3\u00f7\u00ed\u0098\u00b6\u00e1\u00872\u00f7\u00fei\u0019:\u0011\u000f\u0080},\u0010\u00a3~\u00f2\u0002O\u00e5o\u00b1\u0018~\u00c39\u00ca\\\u00d5H\u0010\u001e=\u00ad\u001c\u0019x\u009c\u0012\u00ab\u0092|\u00b0\u00ca\u0098\u00e6\u0096 P\u00c7\u00ce\u00ad~\u008b\u00ab\u008d\u00e9a\u00c3\u001b\u00bb\u00b0\u0090\u00f4\u00f6\u00a2\u00bd.\u00f2\u00c2\u00ae\u00ae\"Vy\u00be~C\u00dc\Translator\u00fd\u009c\u00f5\f\u0017\u00dbz\u00c6\u007f3\u000e\u00a0\u00f6\u008f\u0002\u00eb\u00daQ9\u00f4#\u009f\u001b\u00b7\u00a1\u0015\u00f6\u00d0I\u00fc\u0000p-^\u008c\u00d3\u008b\u00aeSzt\u00f1~\u0002W\u00cb3EC5H\u00c6\u0084\u001b\u0096\u00a8\u0010+[\u00b0\u00da)\n\u00e2k\u0085\"d\u008b\u00c8\u0007\u00e2|\u0010\u008a\u00e0g\u0097\u00d4I./r\u009e\u0091'\u00f8\u0096<\u00c0 W\u00e0\u00b1%\u00de\u008eHi\u00bbD\u00fb,\u00d9\u00f0(\u0098l\u00b4\u0093\u00a2u\u00d1\u00fd\u0000L\u000e\u00a6\u00ec\u00b8`V}\u0010\u00a4f\u00da\u00f3\u001dRmqA\u009dw\u00a4z\u00e7U\u00dc\u0010\u00f1x\u00b9\u0002]\u00bf\u0014.\u00b5\u00d2\u00e9NTuk\u00de k\u0091\u00894g\u00b2\u00e7\u00dc\u008f:t\u00baCM\u00da\u009bH\u00f2\u00fc&\u00e7\u00e9\u00df\u0085>\u00f7\u00e1\u00c2Q\u00c5lY8;\u00e8n\u00e1\u00c9\u0011P$\u00e2\u00a2*\u0093\u0086\u00c5\u0082\u00ccq\u0007<\u00dc\u008b\u00abj\u00be\u00df\u0004T\u001c\u00f8\u0013\u00f2\u00ad\u009b>+q>\u00cb\u009fvW]\u0004\u00ad0w\u00e8\u001fL4\u00a9M\u00b9\u00d7]\u00ad \u00bd\u0000\u00bd\u008b\bj\u00e9\u0087\u001aL\u00c9\u00a1}\u00dfU=\u0019\u0080?H.\u00ec\u00ef\n\u00e7y\u0087\u00fb\u00db\u00b6\u009cr\u0018\u00b3o\u00ac3\u0013pJ\u00db\u0010\u00ac\u0006\u0007\u00105t&\u00fduX\u00d3\u00f36h\u00b7\u0010\u0096\u0099*K\u00d2'*\u00c3\u00ef4\u009c\u00d8\u0091\u00b7\u0095\u000f\u0010A\u00e7g9\u0002\u0007\u000f\f\u00a3O\u009e \u00fa)\u00c4, \u008a\u008b\u00bc\u00ad\u00bb\u00bb\u00fe,ec!^\u00b8\u00d0r\u00d0\r\u00fc\u00bd;*\u00ac\u0001u\u00d9\u0094\u00a8k\u001d\u0012'\u0091(`\u0003\u00d1\t\u00bf\u00bc\u00b9\u00f7&\u00ab\u0083\u00935s4\u00f1o\u00e6\u00ccj\u00a9q<\u008e\u00a3\u00e1\u0013&\u00f8\u008e\u00a5+\u00e5o+fe\u009dN\u0086 \u00db\u00af\u00ad\u00eb\u00c8Q\u00b4\u00fe\u0016)\u00dc\u0013\u00e7\u0086Sae\r_<\u00967 \u00e6\u009a\u0084\u0088(G\u00bb\u00ccb H\u00a1c\u00a1\u00d5\u00aa-\obfMemberA\u00e9\u00cd\u00ab\u00b4\u00a4B\u00f68L\u0002\u001e\u00eb\u0019%\u0088\u0010<n\u00a5\u0011\InventoryManager!0\u000e\u00e2\u00e8[\u00d1j\u0082\u00f0\u0085\u00f5 \u00d5\u00d7LHnu\u0088~\u00f43v\u00b64\u00f3z\u00a1\u00a2\u0088W\u00d8Xz/\u00e9\u00dc\u0007\t<\u00c3\u00c4\u00caP\u00fbTh\u008f\u00b3 \u0004\u0087\u0016u\u00d8=\u009a\u0006}_\u00d3\u00ad\u00e2\u00c7N\u00b3d\u00a9<:S\u0088\u009d\t{\r1\u0090\u008dQF\u0014(\u008e\u0082\u00c4v8\u00d2\u0015\u001d\u008d\u00bc\u00d8\u00e8\u0000\u00f5\u00f3\u001dffZ\u00d6\u00ed\u00f9\u00few\u00e1S\u000b\u0080\u00b8S\u00e7\u001f\u00e5\u00d8\u007f\u00bc,D\u0018\u00a1 \u0005G6\u0014\u0017\u00dbO\u00d5F[\u00bbt\u00d1z.\r\u00b1\u00a6\u0010]\u00887\u0002\u00f2\u0083xezI\u000e\u00e9\u00d2(\u00db\u00d3f\u00e4\u00c1\u00e8k\u009a\u0083\u008au\u00ff[\u0099\u00ed\u00f1\u00eck<\u00eel\u00fa\u00b0\u00ac\u000e\n\u00a7_\u0011\u0003\u009dt@V;\u008fN\u009d\u009b\u00f4(\u0089\u00aa\u00b5i\u00b2\u001e\u00ca\u00c3\u00f2\u00e4@uw\u0097\u008a`\u0096~\u00b5\u00cf9\u008c\u00e5kE\u0013\u00ef\u00d2g\u0018yU\u009bb\u00b3\u008fo\u00del\u0082(\u00ce\u00b4\u00b3\u00d86\u00c3I\u00c5\u00fczC\u00eb,q3\u009b\u0088\u0081S\u00bd\u00c4\u0017\u000f\u00cb\u00b8\u00be`N\u00b2\u00b4\u00bd\u00a0\u00f5\u0091\u00bb\u00d3\u001dg\u00f2\u009c8\u0093\u00f2\u0005\u00afd\u009b\u000b\u00e9\u00b0\u0091H\u00be\u00ed)Jf\u00bbj\u008c\u00c8YMg?J\u00d6z\u0099^\u00fd&\u00f5\u00fd}n\u0099A\u00c5\u00cf\u008aKX\u0081\u00c7\u00f2\u0095,\u0099\u00a0l \u0099yL\u00b2\u0011\u0018\u00f2\u000e\u00ab\u00e2\u00b5\u00c7\u00cb\u00d1\u0080\u0003^f\u00ad\u00a1\u00fbu\u0012\u0013$\u00d7\u001a\rr>\u0010,+\u00ac[\u00f4Qg\u000e\u00b4\u008a\u008eM\u00ff8`\u00ab\u0018\u00d7=/\u00cfa\u00e4\u00f9\u00d2Gww\u0091\u00a2\u0097\u00a9\u00e9Q(\u001f\u00db\u00c5.\u00d4\u00a7(\u00ae\u0085e\u00bd\u0086\u00e3\u00f1\u00fb\u00b6Z\u00eb{\u0089\u00e5\u00c9L\u0016\u00da\u001c)\u00e4\u00c6\u0013@\u0099\u00ae\u00c1_P\u007f\\R\u00de\u00ab,7\u00ae\u00cc\u0017\u000fx\u00bc\u0096\u0016\u00ac\u00d0$\u00ad\u00c0\u0091o\u00aa\u00b1\u00ea\u0092z9\u00b7\u00acY\u00db\u001cN\u00ae>\u00fb\u0001\u0000\u00f65NP\t\u00f1=rh\u00d4l\u00f0\u00c6\u00fc\u00a4\u008d\u00cd\u0080(\u00ee\u00ab\u00afi2\u00d4\u007f\u00bd\u0084\u00bb%\u00fb\u0003Sj\u00c60\u00cd\u0011\u0013\u00abL\u000f\u00ffy\u0007\u00f7\u00b2\u0093D\u0016\u00b7B\u008fB\u00cb\u00cf\u00ca\u00fa\u0090;\u00fb\u00b8\u00d0\u00ae\u0082:\u00d8\u00b2$C\"\u00d3\u0011W&\u00c5\u001c\u00914\u00bai\u00c9\u00d5\u00f74mi\u00ab\u00a7\u009b\u00c1\u0099\u00ed\u0018\u001c\u0014\u000f\u008e\u0014\u00ef/Q'\u008f-Tz\u0001\u00af\u00e5\u00a3#\u008b$\u00162<\r8\u00dd\u0017\u00ef[Pd\u0092>\u00a3\u00c1\u00962\u00ea\u00c9\u00c9\u00e3\u00e2\u00aa\r\u00e0[\u00fdY\u001e40\r\u00b4\u00cd\u00be\u00a5\u000e\u0096%\u00ee\u00b3\u0092\u00ac\u0091\"BA\u00c1\n\u00fdD\u0098\u000bfc\n\u00d9\u00cce\u00c1\u00fe8\u0006\u008d\u009e6r\u00a4{\u00f5\u0011f\u0000\u00b3\u00c4\u00fa\u0083P\u00be\u00b79\n\u00e2h\u00ec\u001d\u000e\u00af\u0083\u0093\u0080\u008d\u0004\u001a\u00f8\u00dd&u\u008f=\u00f7\u00bc_E\u00ce\u00811\u0007?\u0011o\u00d6\u00b5\u0005\u0002\u00c8$m Px\u0000v\u00e1\u00b8\u00c9\u0012\u00c1\u00ed\u00d1\t\u00f9\u00e5\u0004\u00d5\u00d9\u00b9\u00b6o\u00b9\u00af\u00b9\u00fe}n\u00e0<J\u00fc?\u00d8(\u0081\u00da\u00c9\u00c8\u00ea\u001a\u0091Gx\u00ec\u001e\u008b!4%\u00a7u\u000fgT\u0005\u0080\u00b6\u00fa\u00ff\u00e1\u00f7\u00de\u00dc\u001bHK\u0007|\u00b8,\u00bf\u00af\u00c5)\u0018\u00baF\u00bd\u00af\u007f\u0083\u00eb:\u0083\\\u00e9\n\u0097\u000b\u00b8\nr\u009b3_\u008f\u00c9\u0094\u00f5\u0018\u00efW\u00e8\u00d7\u00e7h \u00d7\u00ac\u00e8\u00aa,\u00f3Q\u00cc\u001c\u00c4\u00a9\u00fbq\u00b2o\u00ecEp\u0000\u00e8\u00c8\u00ab\u009b\u00eb4F.{4\u0088\u0011\u0098-\u00ac K\u0082w\u00cb,\u001co5\u00c7\u0093\u00ab\u00b9%\u00a3\u00e5\u0097\u00d4[M\u0011\u00cbg\u00d5\u008e\u00c4x\u00f7Y\u00f7D\u00f2\u001b\u00b3X\u0094\u00c3k\u00c1t\u00af\u00f6\u00f0\u009c\u0080\u0091\u0012\AutoArmor\u00df\u00c8\u0012\u00d3\u0082|$\u00e0\u00eab\u00c88\u00a41NKv\u00b0={\u008a\n\u00ba\u00f1\u00c6\u0098\Spammer-\u00ffv\u00c5o\t'\u00c2b\u00117\u00a4~Z\u00dbm\u00e5\u000eM\u0010w\u00e6\u00c9\u00ca\u000ee\u00ad\u00c1\u00f5\u001f{\u0003\u00a9\u001b\u008d\u0093\u0010j\u008f4\u0012\u00b7\u0001\u008a\u009d\u0081\u00a90%\u0080\u00ec]\u0014\u0010>\u0007\u00c7^3\u009d\u0095\u0090\u00f4\u00ee~\u0081\u00efj\u00fb\u00e0\u0018`};\u00ffk\u00b0h\u00b1\u0085\u0086\u0004\u00f61<\u00f8\u008ff+\u00bdf\u0088\u00f2\u00f9\u0096\u0018A\u00acR}\u001e\u00c5\u00be\u00afK\u001f\u00a3\u0090!5\u00f4\u0012j.\u0080%\u00d9s\u00f6P\u0098_\u00bb\u00f19\u00baac\u0083Q\u00cbJ\u0080\u00d7\t%\u00ad\u00ea\u00b1h\u0095D\u008d\u00cf\u00e4\u0098\u009a\u0012\u00cdF\u00a1\u009b;\u00c0:^\b\u00fb\u00ee\u00d04\u00b0\u0003e'\\\u00eb}\u0002\u00d8\u00b2\u00a7\u0096N\u0000\u00a6l\u00e5\u0000\u00039.E\u00bb\b\u00bc\u00a0Z\u00ab\u00bcQ\u00c6Z2\u0005T'\u000e{\u000e\u00a47\\]\r\u001ag`4\u00e2i\u00ad\u00cb\u00ed\u0095\u0091vN\u00c0\u00a5\u00fcTp\u00b6\u00ae\u00e5\u00e0B\u00f4K[\u00e0\u00f1\u00ae'\u00d2\u0097\u00d7\u00ff\u0082<\u00fftHt\u00de^\u0019\u009c)K\u001cy\u00f2\u00b6\u00b2}\u0082\u00b6\u0083(\u0097EUlR\u0007D=\u0084\bt\u00c3(ci\u001b\u00e5{s\u00f5\u00c9\u0017\u00e9+\u00da\u00bb\u0019\u00f3\u0005qRU\u008b\u00fe\u00e2&\u00ad\u00b5\u00ffQt\u00b1\u0098<t\u00c7B\u009c\u0092\u00b5~\u009c\u00d3 \u001ePJ\u000b\u0086 \u00c3\u00c0\u001f>\u008d\u0087\u000b\u00a2?d\u0018ggi\u0099\u00c8\u00f5@\u0084\u0002z3hX\u00de\u00d4 \u00dc\u00b2\u0099\u00986b!\u009b.\u00af\u00c4\u0016\u008f\u00bep\u0002\u0089+\u00aa\u00bbf\u000f\u00ed(\\\u001f\u00e8B\u00ebK\u008a\b8\u00cd\u00e6>\u0013N\u0098\u00dc\u00c8\u0011V0\u0091\u00ec\u00b0\u00e8\u00d9\u00c6\rs\u00a9H\u00f2r:6=\u00ed\u00c4=\u00ad7\u0014\u00d8\u0088\u00da\u009dQi\u00d8\t\u00e3\u00d3\u0000\u007f\u00c3,x\u0090\u00d7\f\u00a9\u00ae\u00adB\u00f5r8\u00ebP[\u00a4s\u00f2(y\u00eb\u00e7\u00b5\r\u0080F!\u00c2\u00d9S\u00abx.\u00ac?\f:B\u00b5\u00f6\u0097X\u00bc$Ri\u00e0\u00f2\\\u00ad49D\u00d2\u00ae\u0090\u009fO\u008dJ\u0013\u00d41\u001e\u0000\u0014\u009c\u00d4\u0010<\u00cf\u0080\u00fd\u001f\u00ee\u001a\u00fbv:\u00cbx\u00a9I\u00d2Z\u0018\u00f3\u00e7\u0000_\u00b8l fb\u00cb\u00e9\u00a7\u00cb\u008c\u00aas\u001aY\u001b\u00f0\u00cc@Pb(\u00b9\u0016\u00bc\u009cl5\u00cb\u00bc\u00d9Ja\u0095\u0014\u00b0kl\u000b\u00bb\u009c\u00e37\u00b95\u00d1\u0087Y\"p\u00ad\u00ec\u00b9\u009cF\u00d0\u008d\u00ce\u00dd\u00b3\u00b3\u00a7(\u00c7\u008d\u00df\u00a9\u001b\u00b0T\u0003\u0017J\u00aeGsS0t\u008cZ@\u00b10\n\u0093\u0094\"\u0007\u009es\u00e3\u00c1\u0019\u00e9\u0016\u001eh\u0013R\u00972\u00d9(\u008a1^\u00ff\u0083\u00c6{\u0017\b\u00bcU\u00cf`E\u001a0\u00f0-M]\u00d9b\u00da#'\u0003\u00bf\r<0R\u00bc\u0090\u000e3/}Y\u0011( \u00f5\u00bd#+\u001e\u00d2P\u0092\u0081\u00b9\u00bf\u0010\u00ef\u0089\u00a4\u00c5\u00a1\u00ae\u00cb\u00a15G\u0099\u00c1\u00b3x\u0086\u00c9\u007f\u00d5=\n\u0018\u00cc\u009a\u00ee\u008c\u00be\u00ca\u00ad$\u000ea\u00d88\u00cb\u00b6\u00cd*\u00d2\u0016\u0019{kS\\|\u0010<K\u00c0v\u00f8OR\u00dc\u00b2JPS\u000e\u00a2~\u0010\u00188g\u0000\u00caZ\u00c2\u0019Y\u0014\u00cf\u00bfcoz\u001e<q\u00b7\u0094\u0097\u0088\u0003\u00d4\u00128\u00f1A\u00d4A\u0093\u0014}\u00ab\u00abe\u001a\f\u00b3\b\u0005\\s\u0011\u0096\u009a-\u00f4\u00c3\u00f6)\u000b\u009c\u00bck\u0010\u00d5\u0015^\u00b9\u00e9\u00a4\u00eal\u00fd\u0086\u0085{Mq\u008f\u00dd4c\u001f7v\u0090,\u0019\u00fa\u0084 \u00d9o \u001cA\u00be\u009fq\u00dc\u0010\u00f7=\u001f\u00c4Y\u00d4\u00ef\u00a4^P4\u00a2;:.\u00b1#\u0004#\u00f4\u00b4{ \u00f8\u0080\u00f1\u000b\u00c0)\u001c7\u0000\u001f%\u009e\u00d9\u0014\u0002lh\u00ba\\F&\u00d0?\u00131\u00a3\u00b8\u00dc\u0005A\u0096V(\u00f4/\u00ff\u00de\u00cc\u00f2\u00c5\u00ec-\u00edp\u00b8\u00e7\u00b4!\u00d32*xF\u00b9O'\u00c6$\u00f0.\u00b5\u00b4\u00dcU\u0088\u00e7\u00cb>\u00b8\u0085l\u0094u\u0010\u00bd\u00b6C\u00c6=T\u00f2\u00c5\u00f6\u00e9\u0004\u0012\u00eaA\u0011?\u0018pu\u0007\u00f36\u00fa:gU\u0090\u00b72%\t)\u0015\u00b1\u00a2\u0098U_\u00b0A\u00f0(\u00a54\u009eM&\u0094\u0015\u00bd\u00a7\u00fbq\t\u00f2\u00cc^n\u009c\u001fE\u00be\u0084.\u00be\t\u00a0\u000b9\u00e6\u0000\u001e\u0096\u00ce\u00d0\u0084\u000b\u00d7\u0000\u00c3dU(\u0089\u00a49L\u00b9N\u00a8\u00fe2Zq\u0007<\u00d6\u00e8HDZ\u00bc\u00d5x\u00c7\u00b3\u00fb\u00bf!#h\u0005\u009d\u000b\u001f\u00db;\u00af\u00a9q\u0099\u00da\r \u00e5M\u00ad\u008dO\u0098\u00c4\u00d8I?\u001ad\u00d3\u0001\u0081\u0006\u00b5\u00af\"\u00ca\u0088.\u00d8\u00bc\u0088\u00dc\u00c5;{\u008b\u0018'\u0010\u00d51\u000f\u0099\u0084\u0084C\u0014\u00ca\u009c[x\u00e7IN\u008e \u008cx\u00d7\u00ba\u00b2&\u0002\u00c8\u00ed\u00a4>\nxW\u00dbp\u0003\u00cc$&\u0094\u0018\u00d9$4\u00b3Eo\u0014\u00d3\u0092\t\u0010\u00ef5\u009eu\u00d8\\#\u0089s\u007f\u00b3\u0098\u00da\u00f4\u0084\u007f0\u0091\u00a9\u00dc\u008d\u00ae\b\u00a1|\u009e\u0019\u0010g\u00e4\u00f8\u00b25\u00c3\u00e7\u00012N\u00e1\u008d\u001f\u00f8\u000f\u008f\u009dP\u00b1h\u00b1\u0094\u00e3\u00d1Q\u00cd\u0088\u0001\u00af\n\u00ba\u0088\u001di\u00f3\u00e0\u0018(x\u00d7\u00fd\u0086\u00ab[\u00df\u00b1\tD\u00e3\u00bf~\u00da+\u00a6\u00bf\u00c8\u0091\f\u00ccg\u00ca\bYk\u00c7\u0095\u00abS\u00ac\u0004j\u009dK#;3\u00f0\u00e9\u0018\u00e0^\u0011j\u009a\u008b\u0091\u00ac\"\u0099LY\u00ac1\u00ed\u00c9\u00de\\1\u0016\u0001\u00bb7\u0092\u0018.\u00b8/g\u00d9p\u00df\u00cf\u00e6\u0010\"\u00ab\u00dd\u00e0\u00c3\u00f7\u00a6%c\u0019\u00e4\u00bc\u00b1\u00cc\u0010\u0003k\u00e5\u00d5\u00f4h\u00ac\u00ee\u0019\u00ce&\u00d9\u0086\u00fe\u0000K\u0010(\u00e0g\u00efwb\u00c1\u00f9\u001a\\\u00c4'\u000e\u0089\u008e\u00d5\u0010\u0088K@\u00d4\u00d3\u0087\u0094]\u00e2\u00ef\u009bJ\u00b3\u00a7\u0016d \u0010\u00b1\u00b4I\u00cb\u00a4\u001b\u0089\u008b\u00c1\u0014\Assistant\u00d6D\u00f1\u0098\"\u009d\u00c7F\u00f6\u0089fsX\u009a\u00f0\u0005O\u008b\u00c8\u0010@\u00f0\u0092\u00c3J\u0005\u0017\u00a3\u00cbz\u009c\u000eG\u00b2\u00da\u00da(\u0096\bt\u0014d\u0010\u00c6$\u0002\u00f8\u00d2\u00e6.\u00e7*\u00f6\u0095\u0006\u00af\u00f89Z\u00d4\u0084.\u00ea\u0098e\u00baq\u00cf\u00da\u0001t\u00fd\u0002\u00aa\u0013.x\u0018qUO\u0004\u00e5E\u00d32\u00a24<\u0010\u0016\u00d0\u00c7\u00d2N\u00f8\u00b1\u009e\u00a1\u00f6\u00cd\" h\u00d5\u009d\u00f4\u00dfYk*\u00f8\u00c3\u00b9/\u0089\u00cf\u007f\u009bg.\u00b9\u009a\u00bd\u00aa\u000fxL\u00b9\u00bfA\u00b7\u0013\u00c0w\u0018\u0089\u00c8\u008c\u00a4!J\u0086\u00c6\u00c9\tO\u008f\u00f8\u00e0o\u0010\u00e6\u0016\u00c7\u00cb%\u00c3\u00b5J(\\&\u0017W\u00ed\u00fct\u001c[\u0018\\\u00d1P\u0084\u00be^~\u00b4\\\u00aa\u0010\u00b1@Z\u00c3\u00d0\u00d3\u00cc\u00b4\u00b8?\u00ba\u00ff\u00be\u00f6\u00cf\u0081\u0085\u0080\u00a9 \r\u00e7\u00dcK\u000f[\u00cair\u00a0h\u00acT\u0005\u0019\u0006X\u001d'\u00ec\u00af\u0012\u0005h\u00a1\u00d2\f\u00ee\u00f9\u008a\u00ac\u00e7 Kv\u0094gh\u009b\u001f\u00e3\u0004\u00d1\u00a9\u00f2\u00e7:\u00f2u\u0001B\u00df\u0015b~\u0006\u0086g\u00d06dW\u0007\u00b1\u00b30g\u00d6!\u00a2\u0081*\u0001\u00aae\u00ec\u0087\u000b9\u00a8rj\u00c1x\u000ezj4\u00eb\f\u0096^\u00ff\u0018`\u00cb.\u0088&\u00e2\u00df\u008a\u00fc\u00fcK4\u00b6\u00bb\u00aa\u001c$F G y\u0018\u008d\u0010\u008c\u008e\u00ed\u00d5pkJ[\u00c2\u00a4i%\fF5m\u0019\u0093\u00f2\u00a6\u00be\u0091\u00cab\u0083\u00c4*] \u00ee\u009e\u00ba\u00f5\u00eb\u0014\u0089u\u0005\u009a\u0097v\u00f0\u00d0}\u001c\u00b7\u00ce\u00de\u0085\u00cak\u00fe>\u00bbm\u0010\u001e\u00e8\u00f3\u00af\u00ff Y2\u00a6\u00c5\u0096(\u0002\u0015\u0089\u00efJk\u00e1\u009f\u00f7GJ\u00eb\u00f2\fT\u008b\u0006\u00fc\u00e3\u00ae\u0013\n%\u00f3\u00c9\u00c6 \u00aa\\L\u00cb\u00c9m\u00ab\u00e3\u00da\u00f5\u00d1\u00ed(N\u00d7\u00b1\u00c7)\u001d#4\u00f4q\u00fdq\u009a}zl7\u00b5k8\u00945T\u009eC\u00bb\u00b08\u00a0\u00f31w\u00e9\u0002P$\u00ce\u00f2\u00a3\u00ae{9\u00a44\u00fa\u0012o\u001c\u00d51\u00cd*\u00dd\u001b1\u00d2;\u00a9\u00dci\u0017_\u00f5\u0085\u00a8>\u00beS{\u00b9J\u00d9\u00ad\u00a3\u00cb\u00b58K\u00fa\u0004\u00e9$-\u0087\u008c\u0018\u00c3\u001f\u0017,\u0011\u00f8\u0093R%\u00b1*\u00e8\u00cf\u00f5.\u00d4\u00f3\u00faN\u00da\u00ff\u00a3\u00a2|\u0085\u0085\u00d5\u00ac\u00df\u00e4\u00bb6\u0096\u00af{X_\u008ao\"\u0098\u009a\u0095\u00cb\u00bb\u00d5\u00be\u0088\u0081V\u00c7\u001f\u00b3\u00068<\u008e\u00b1\u00fd\u00f9\u0083\u008c\u00a0\u0089\u007f;\u00be\u0013Q\u0090\u0000h\u00b7\u0090\u00de\u00c7\u00dck\u00a9\u00cdX\u007f\u00f4\u00d3\u00b12N\u00a7\u007f\u00bftMc\u00a3~ds&\u0011C\u00f6L\u00a8\u0004%\u009c-\u00a9\u00e0\u009b\u00cd\u00a1$\u0090[Z\u0001Y#\u00d6\u001d\u008e#\u00f0r\\#\u00e2\u00e4n\u0095\u00a3Z\u008c2B\u0002\u00bd\u00b9\u0090[\u001fWn_`\u0016\u00d0\r\u0006>\u00bd|O(\u0000\u000e\u0005\u0012\u001b\u0092\u0003\u00d5_\u00f3D\u008e\u001bn3\u0018C\u008dd\u00e6\u00cb\u00ce\u0084G.U\u009b[4\u0018\u00bf\u00c0\u00ad\u001a\u008c\u00c4q\u00e3#\u0003YrJaA\u00adu\u00c9eK\u00d4[\u00e6\u00fd\u0010\u00e3\u0081\u00fe \u00fb\u008c\u00e9]f2\u0016NW\u0099\u009f&0,-\u0005\u00a2\u00ff\u001fD\u009e\u009a\u0099\u00a0\u00e0B\u0093\u00a6uz\u0086\u00d4\u008d\u0095\u0002\u00b4\u00fc\u0010\u00ee\u00c8j;N\u001e\u0006\u0001\u00c2\u0016_\u00cbW\u001f\u0084\u0080\u00c3\u00901\u00e3$\u0090A ;\u00a8\u001f\u0088\u0080Z\u00b0\u008d\u001e\\mG\u00cc\u00bc\u00e1\u00f6\u0081\u0091\u00fa@R\u00c9^\u00be\u001f\u0081\u0098\u009cb*\u00013 8,\u00a8\u00e0\u00cd[3\u001b\u0081\u00ad\u00c2\u00fa\u008d\u00cc6\u00ef\u00d4\u001d\u0006\u000b\u00fb?s\u0091\u0088\u0003\u00ae\u00f8\u00cc\t|\u00f6(>\u009a\u001d\u00f89O\u008e\u0091Pm\u009f6\u0097\u00ba\u00bcG5\u00f39\u00e4\u00f4g\u00ab\u009e\u001e\b\u0081\u00c0[\u00fccv \u008c/\u00ba\u00eb[ \u00f9 o\u001erL\u008a\u00e4<\u00e7\u0084\u00d1\u00f8i\u00a1y\u0087\u0094\u00c4\u001e*\u001fM\u0000\u00ac\u0000-\u00f7)\u0092\u00f2&\u008c\u00da\u0010\u00da\u00b3\u00a0]M+\u00ad\u00dc\u008f\u008b\u00b1w\u00e2\u00ca\rE(\u0095\r\u008fv#488zq\u0094\u00fc\u0090\u008d1Au\u00c7\u009aF\u00c8\u00f41\u00c7\u00b9s,\u00b7\u00c0\u00ef\u00bb\u00eb!\u00cb\u0010\u00e4\u00897\u0094\u00a9(\u00d4\u00d9\u00aaJ\u00b8\u0015\u008fv\u00df\u00c0\u00c5@\u0085\n\u001c\u0082\u0016\u00aa,\u00ef'\u000f\u00ca\u00dfV\u008b`\u0098\u00cb\u00c9\u009e\u00bcP\u00f7\u00f6D\u00db?Ms Hj\u0083G\u00da\u00a9Y\u00b3q\u00e7$n \u00d7Hc\u00ff\u00a2Q\u008b;\u001cT\u0001c\u00da\u008b\u00af\u0002z5%8\u00a37H\u00abf(\u00ad.\u00beG\u00a4:>J\u00c1\u00d6+\u00e8\u00cc\u0085\u001e\u00d1~&\u00ec\u00abk\u00e3\u00ce\b\u00aa\u00b9\u000f\u009d\u008a\u008b\u0098\u0007R\u0001\u0016\u00ff\u00b7~\u00d4\u0014`\u001f\u00aa\u00ee\u0091\u0013\u008d\u00d8\u00d1  \u00878\u00c80\u0004\u00d8H\u00e0\u00a0wk\u00bca~b\u0087\u00ca\u001a\u001dn\u009d\\\u0087\u00fbi\u0084\u00e1\u00ac<\u000f\u0004\u00a6\u0010\u00b0\u00cc\u00acs\u0099\u0097\u008e0h\u00e0Adr\u00c4\u00eaO\u0010\u001d\u0094\u00d6<\u00deFN\u00cc\u0015<Z$\u00fbQ\u0015\u00e6\u00103^\u0017Mk\u00e2F\u00ef W\u00f0Ot\u00a8\u0004?(\u00aa\u009d.\u00acu\u00cd\u0080\u00d0iY\u00b0L\u0087pwV+/\u001f\u00ed+1\u00c6\u0099a\u00c4\u001e.\u000f1\u00d0\u001e\u00e9R\u0092C\u0096[qD \u009b\u00a6%\u00a2\u00eb\u008c\u00ff\"i\u009ac#P\u0014&WatermarkWidget\u00a9\u00e3M1\u00ec\u00aeA\u001a\u00cd\u00ea\u00e1sa\u00bb\u009a\u00c2@2h4\u001a\"\u0081\u009e\u00bbf*\u0089\u00a2\u0019\u00a0\u00feW'\u00c4V\u001f\u000e\u00c2\u000fO\u00ff\u00f1o\"\u00e9\u00cf\u009f^\u000b\u0012\u00f2,\u00e2\u0007\u00aa\r(\u00e0N\u0082@\u00d7Y\u0084c\u00a8\u00ec\u00e5\u00ec\u00bf\u00fb\u0080\f\u0003\u00d7\u000f\u0087E\u00ed5\u0018\u00dde$\u000f\u0005\u0017\u0002XX\u00cf\u00df\u000f\u0086(!\u00des\u0014\tNe\u001d4\u0093 \u00f15\u00970\u0001\u0084|\u00ebc\u00bc\u001c\u00d1\u008c\u0087\u0097\u00b1'\u00feT\u0014\u00a9w>NP,A\u009f\u00154k.\u00108\u00dc[Y\u00d6\u00834\u0084\u00a2dG\u00c5+)\u001ez0j\u00d0\u0094o\u00bd\u0010\u00e6*\u00c9_\u0011\u00e5\u001f\u00c6P\u00f6c\u00f5\u00b7\u0098\f\u00bdT\u009d\u0018\u00dc\u00a5}\u009c\u00ee\u00d2^T>x\u00ae\u0087*C\u00e3~c\u00f2\u00fbA\u00f3\u0091J\u0010l\bu\u00d2\u00b2\u00e1e4\u00e9\u00e1+\f\r\u00de\u00ae\u001f\u0010\u00b6\u0001\u00f9\u007f\u00f9\u0010\u00d6t\u00ae\u00e7'\u00c5\u00d1[\u009e\u00a5\u0018\u00e9\u0092\u0093m\u00a1qX\u00e2#\u00c1\u00a9\u00e7\u00b8XR\u00d0'C\u00fe\u00f0f\u00a5\u0010\u009d\u0018\u00f0\u00de\u0097\u009d\u008bI\u00e5\u001fl\"\u00b7q>al\u00f0\u00bc\u00c5\u0014\u00a3t\u009c\u00eaM\u0018np\u00bf\u00a1$\u00ba\u00bb;\u00d2\u0010_\u0099A\u00b6\u00ee\u00f4\u00c4\u0016\u00a7\u00c7\u00a4\u0086\u00f3\u00ec8vF\u00e4vW\u009fz\u00e8\u00d4\u000f6\u00f3y\u0098@\u0013x\u00e9\u0086\u00d7\u00e2\u00d4\u0081\u0016j\u00fe\u0004\u00ea\u00ac\u00b4)\u00dcc\u00d4\u00c6\u00c5\u008fKpY\u00d4\u0095\u00ce\u00b2\u008bH_\u00cf2<\u0017#\u00ccy\u0010\u00d7\u0010\u00b2\u00b2J\u0003\u00f7\u00d2 r\u00fc\u00dcKKTK\u0097S\u0010\u009f\u00fe\u00eb\u009f\u00b7%1\u00a9z\u00a4\u00f0\u0013t\u0084\u0090P \u009c\u00f3\u00a7\u00fa\u00cb\u0012l\u00a9\u00df\u0002\u00d6\u00b5\u008d\u00ab%\u009dn\u00a9a\u00e2Q\u0093\u00a3+\u00dc\u0081\u00ad\u00c9\u00d6\u00c2\u00a0\u009e\u0010\u009c\u00f0\u001e\u00ba\u0081\u00d7\u0083\u001e\f\u001f\u00d7%\u00e6g)%\u0010\u00a8\u00112\u00eb\u00b2\u000bj\u0083u\u00df\u0085^\u00d2\u00d0h\u00ff\u0010\u00c2\u00bf}\u00a9*V\u0096\u00a5\b\u00d8h\u009dk7\u001c\u00c40{\u009e\u008b\u001a\u0005\u0090h\u0013~w\u00a9=!6i\u0096\u0095\u0019\u008f\u00af{I\u00ba\u00f2!\u00de>\u001a\u0090@\u0002\u009e\u00bd\u00d4;i\u0001\u00c1\u0019\u00c1t7\u00bf\u00cd\u00e3\u00ab\u0089\u00c40\u00a7\u00cd\u00b3\u001e\u00b2\u0083\u00d8:,\u008b\u001dp\u001b\u00dfyP\u00de\u009fZl\u0012\u0086\u0093\u00ec\u00e4%\u0091\u00d2\u00b5}\u00e5R\u009d\u00a8\u00be\u00be\u0098\t}\u009b;\u00bd\\8\f\u00f4[\u0017 D,\u001d\u00c5J^\u00ef$\u0081\u0093\u0085$\u00d7\u00a2\u00bb\u0005\u008e1\u00e1yJ[\u00d4\u00ac\u00e2\u00ab\"\u00b1V\u00ff\u0006\u0083(\u00b46\u00ea\u00fc\u00c9z\"BowMinecart%\u0015N\u00b8\u00b6\u00f5\u0017{\u00f9\u00edF\u00a3\u00f7\u00ab\u000ft+\u00f0\u00b3\u001a\u00b4\u001a\u00ceU\u00ce\u00cb\u00a7L\u0084R\u00c8 \u00a2[H\u00ed\u00baW\u00e4\u0086\u00fb,Q}\nn\u00fc\u00f3\u00ac\u00f6>\u00b4k\u0091\u00ba\f\u00bdZ\u00e4a\u001b\u009ag\u0090\u0018\u001b7\fr\u00c1B\u00cc\u00d1\u0010\u00be,\u00d9\u00d3U\u0000\u00baI\u00bfd\u00c3l\u00eb\u0018]\u0010\u00d4\u00ab,\u00e8\u00f8\u00a3\u00c4\u008c{\u00e9\u00cb\u0093\u00ed\u00ee\u0013~(\u00d6\u00de\u0012\u00e5^\\\b\u00d5=\u001fM3\u00f9k\u00f9\u00d0wGn\u00a4\u00ae5\u008dC\u00b6p\u001f\u000e\u00b2\u00c8\\\u00baQ\u00bc5^6+[\u0081 \u0089\\\u00ed\u00ea\u0080\u00e2\"\u0003\"\u0018\u00bc0R>\u0099\u0084f\u00c1p\u00fe\u0080\u0018\u00df\u00a5\u009bQ\u001b\u008d\u00c0\u00fd\u0013\u0002\u0010_\u00e3\u00d0}\u00d6!\b\u00e1\u00ee'\u0089\u0091\u00ca\u0019\u00d2\u0014\u0018\u00a3?\u00e22\u000e|A\u00e8!\u008au\u0017\u00f4J \u00d1\u00fex\r\u00bev\u0002\u0015\u00a2 G \t/t]\u0081\u00abP1\u00ab\u0090\u0019A\u00cdj\u00d3\u00a5\u0084\u00b7au\u00da\u00d4\u001f^\u0006|\u00b8P\u00c5\u000b(\u00d1eR\u001a\u00a4!\u00d9\u00cb\u00dav\u00bd\u00be\fV\u008c\u001e\u0088W%z\u00c1\u00bb64\u00d0K\u001f\u0095\u00c3\u009fZ\u001e1\u00eb\u0017s\u00d9\u00d0\u00c4\u009b@z\u00af6\u0005T\u008f\u00dco-\u00c1\u00d7\"\u00c5\u00ee\u0093NZ\u0083`\u00ab\u00c5\u00b5A\u0099.f3y]\u00e7%\u000b\u00f1\r\u001b\u0002Dm\u008f\u00d2\u0006(\u0091\u00ea3\u0097\u0093!\u00afr4\u00c0\u00a7\u00bdw\u001f\u009e\u001d\u00ff\u0097\u0085\u00b5\u00ca\u00b6".length();
                                var25_23 = 40;
                                var24_24 = -1;
lbl42:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var24_24;
                                    ReflectionUtil157 = var26_21.substring(EnumHolder137, EnumHolder137 + var25_23);
                                    RenderUtil08 = -1;
                                    break block26;
                                    break;
                                }
lbl47:
                                // 1 sources

                                while (true) {
                                    var29_19[var27_20++] = Offhand.b(var30_25).intern();
                                    if ((var24_24 += var25_23) < var28_22) {
                                        var25_23 = var26_21.charAt(var24_24);
                                        ** continue;
                                    }
                                    var26_21 = "\u00f84\u00a2)F+R\b~\u008d\u00e38u\u00fc\u001eS\u00d7\u00e6\u00c5\u00d7\u000e\u0013B\u00f4\u0010\u00be\u001f\u00ddYqa\u00d9\u00d0at\u001cv\u00aeoE\u009e";
                                    var28_22 = "\u00f84\u00a2)F+R\b~\u008d\u00e38u\u00fc\u001eS\u00d7\u00e6\u00c5\u00d7\u000e\u0013B\u00f4\u0010\u00be\u001f\u00ddYqa\u00d9\u00d0at\u001cv\u00aeoE\u009e".length();
                                    var25_23 = 24;
                                    var24_24 = -1;
lbl56:
                                    // WatermarkWidget sources

                                    while (true) {
                                        ItemUtil10 = ++var24_24;
                                        ReflectionUtil157 = var26_21.substring(ItemUtil10, ItemUtil10 + var25_23);
                                        RenderUtil08 = 0;
                                        break block26;
                                        break;
                                    }
                                    break;
                                }
lbl61:
                                // 1 sources

                                while (true) {
                                    var29_19[var27_20++] = Offhand.b(var30_25).intern();
                                    if ((var24_24 += var25_23) < var28_22) {
                                        var25_23 = var26_21.charAt(var24_24);
                                        ** continue;
                                    }
                                    break block27;
                                    break;
                                }
                            }
                            var30_25 = var22_17.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                            switch (RenderUtil08) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl73:
                                // 1 sources

                                ** continue;
                            }
                        }
                        Offhand.fb = var29_19;
                        Offhand.gb = new String[163];
                        Offhand.obfMemberA = new HashMap<K, V>(13);
                        var11_26 = Cipher.getInstance("DES/CBC/NoPadding");
                        v10 = SecretKeyFactory.getInstance("DES");
                        v11 = new byte[8];
                        v12 = v11;
                        v11[0] = (byte)(var31 >>> 56);
                        for (var12_27 = 1; var12_27 < 8; ++var12_27) {
                            v12 = v12;
                            v12[var12_27] = (byte)(var31 << var12_27 * 8 >>> 56);
                        }
                        var11_26.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                        var17_28 = new long[71];
                        var14_29 = 0;
                        var15_30 = "\u00ef\u00e4\u000eL\u00debc\u00d2\u00dd\u0005\u00ca\u00db\u00eck\u0091r\u00e7#I\u009c\u0084\u00c9\u00df\u00ec\u00beX\u0003`=\u00d3\"#6\u00e3x\u00c5\u00e8\u00b2^\u00acy-\u00f5\u00a2h\u0001P\u0011\\\u0091\u00b4\u00a1P\u00c3\u00c2J\u00af\u000b\u00dc\u008e\u00bb\f\u0007\u00b1S%H\u00f7\u00de\u00c9\u00e3\u00ebk\u008c\u0097/s\u00af\u00be\u0080\u0095{\u00b2O,\u00c2\u0094\u001c\u00e7\u00ef\u0093gt24D\u00e35\u0003.U7\u001c\u0018\u008c\\\u00ca}\u00c9\u00cb\u00ffo\u00e6\u00f2\u000e`\u00aa6\u0096\u00ed\u009d\u00a3x)!\u00ac\u0097\u00d0$\u0005\u0098p'\u008e\u00ed\u00e5\u00fa'*w\r\u0019Q\u00c6\u0001>\"\u00fb;C\u00cf\u00e4\u00c4{\u0093\u0097\u0016\u00d9\u00c1q\u0007\u009a;\u00a1\u00ce\u00ef\u008d\u00bbq\u0012G\u00f0\u00ed\u0005\u00ec\u00dc\u00beg\u00feo\u00e2\u0097\u00e7$w\u0090\u0080\u00c76\u0094Y!\u00e4\u00d3S\u0086doR\u0085\u009d\u00ee\u00e6\u0007\u00b6\u0093\u00dbaBB\u0099\u0096\t\u00cd\u00e2\u0004\u00a8/\u00be\u008a\u00df\"\u00d9\u00b3\u00c5\u00d5\u00f3Fx(\u00c1\u00f8~\u00834\u00e4oQh\u00df\u00045z9a\u00f9\u0086'(MN\u00da\u00c1\u00ecf\u00ab\u0005'\u0006I\u0097\u008f\u0016h\u00f2\u000b_\u00ae/\u0013\u00e9M\u009d\u00d5\u00df\u008eR\u0092\u00e4y\u0016\u0082\u0081\u001b\u008f\u00aeD\f\u00cc\u008fj\u009d,\u00d5Gc\u00fc\u0002\u0085\u00c2\u0004qp\u0099\u00fe\u009a\u0016\u00d6\u00b3\u00a0\u0091u\u000f\u00ddQVAJ\u0085\u00d8\u00e5Pp\u00a8Y\u00de\u00fc]\u00c8\u009e\u00ca\u00d4\u009f\u009c2\u00e0\u00917%\u008e\u00d9\u00c1D\u00c6\u0098\u00a5\u00e5\TapeMouse\u001c2\u0088\u00c3\u009f\u00a5\u00c4\u00b7\u00bbq\u00a8CI\u00e8\u001b7\u00fe\u0095X\u009b\u00bbE,\u0014\u00a5 |D\u008f\u00a9x\u008c\u00e8\u0002\u0082\u00a1\u0080\u00b9<\u00e6x\u00dc{\u0084\u0087\u00b5\u0006\u008e\b\u00c8jK[\u0019\u00d7.\u00d7{s[\u00c0WoP\u00d0\u00ba\u008c\u00de\u00d2Q\u00c0{a\u00c1\u00e3\u00adu\u001cI\u0098x\u00a1\u00ad\u0090\u00cf69\u00d5\u0001(J\u00c6\u00b8\u00ae\u00a4\u00ca\u00d9\u00e7\u00b9\u00a7\u0092\u00dfg\u00d8k8\u00c0\u00e2N\u00d4=\u00df\u00c4\t\u00af\u0015oV\u00eaX\u0082\u00e7\u00a5KM%\u0095\u00ae\u0093\u009cr\\\u0018@\u00b0\u00f8x\u00b8\u008c\u0002/e\u001d\u0086\u00b0\u00c8\u00aa\u00e9\u001f\u00ce=\u00d8\u0094\u0094\u00b8^\u009b\t\u009b6\u00a6\u00fc)\u00fc\u009a>\b\u008e\u00ed\u007f\u00975\u00d3\u00c2\u00fd\u00b8\u00dea\n>v\u008b\u0085D\u00ca\u000f\u00a8\u001eBc\u00ec\u00f0\u00b2|\u008f\u0007\u0012\u0085Y\u00d1\u009a\u0001\u00e3";
                        var16_31 = "\u00ef\u00e4\u000eL\u00debc\u00d2\u00dd\u0005\u00ca\u00db\u00eck\u0091r\u00e7#I\u009c\u0084\u00c9\u00df\u00ec\u00beX\u0003`=\u00d3\"#6\u00e3x\u00c5\u00e8\u00b2^\u00acy-\u00f5\u00a2h\u0001P\u0011\\\u0091\u00b4\u00a1P\u00c3\u00c2J\u00af\u000b\u00dc\u008e\u00bb\f\u0007\u00b1S%H\u00f7\u00de\u00c9\u00e3\u00ebk\u008c\u0097/s\u00af\u00be\u0080\u0095{\u00b2O,\u00c2\u0094\u001c\u00e7\u00ef\u0093gt24D\u00e35\u0003.U7\u001c\u0018\u008c\\\u00ca}\u00c9\u00cb\u00ffo\u00e6\u00f2\u000e`\u00aa6\u0096\u00ed\u009d\u00a3x)!\u00ac\u0097\u00d0$\u0005\u0098p'\u008e\u00ed\u00e5\u00fa'*w\r\u0019Q\u00c6\u0001>\"\u00fb;C\u00cf\u00e4\u00c4{\u0093\u0097\u0016\u00d9\u00c1q\u0007\u009a;\u00a1\u00ce\u00ef\u008d\u00bbq\u0012G\u00f0\u00ed\u0005\u00ec\u00dc\u00beg\u00feo\u00e2\u0097\u00e7$w\u0090\u0080\u00c76\u0094Y!\u00e4\u00d3S\u0086doR\u0085\u009d\u00ee\u00e6\u0007\u00b6\u0093\u00dbaBB\u0099\u0096\t\u00cd\u00e2\u0004\u00a8/\u00be\u008a\u00df\"\u00d9\u00b3\u00c5\u00d5\u00f3Fx(\u00c1\u00f8~\u00834\u00e4oQh\u00df\u00045z9a\u00f9\u0086'(MN\u00da\u00c1\u00ecf\u00ab\u0005'\u0006I\u0097\u008f\u0016h\u00f2\u000b_\u00ae/\u0013\u00e9M\u009d\u00d5\u00df\u008eR\u0092\u00e4y\u0016\u0082\u0081\u001b\u008f\u00aeD\f\u00cc\u008fj\u009d,\u00d5Gc\u00fc\u0002\u0085\u00c2\u0004qp\u0099\u00fe\u009a\u0016\u00d6\u00b3\u00a0\u0091u\u000f\u00ddQVAJ\u0085\u00d8\u00e5Pp\u00a8Y\u00de\u00fc]\u00c8\u009e\u00ca\u00d4\u009f\u009c2\u00e0\u00917%\u008e\u00d9\u00c1D\u00c6\u0098\u00a5\u00e5\TapeMouse\u001c2\u0088\u00c3\u009f\u00a5\u00c4\u00b7\u00bbq\u00a8CI\u00e8\u001b7\u00fe\u0095X\u009b\u00bbE,\u0014\u00a5 |D\u008f\u00a9x\u008c\u00e8\u0002\u0082\u00a1\u0080\u00b9<\u00e6x\u00dc{\u0084\u0087\u00b5\u0006\u008e\b\u00c8jK[\u0019\u00d7.\u00d7{s[\u00c0WoP\u00d0\u00ba\u008c\u00de\u00d2Q\u00c0{a\u00c1\u00e3\u00adu\u001cI\u0098x\u00a1\u00ad\u0090\u00cf69\u00d5\u0001(J\u00c6\u00b8\u00ae\u00a4\u00ca\u00d9\u00e7\u00b9\u00a7\u0092\u00dfg\u00d8k8\u00c0\u00e2N\u00d4=\u00df\u00c4\t\u00af\u0015oV\u00eaX\u0082\u00e7\u00a5KM%\u0095\u00ae\u0093\u009cr\\\u0018@\u00b0\u00f8x\u00b8\u008c\u0002/e\u001d\u0086\u00b0\u00c8\u00aa\u00e9\u001f\u00ce=\u00d8\u0094\u0094\u00b8^\u009b\t\u009b6\u00a6\u00fc)\u00fc\u009a>\b\u008e\u00ed\u007f\u00975\u00d3\u00c2\u00fd\u00b8\u00dea\n>v\u008b\u0085D\u00ca\u000f\u00a8\u001eBc\u00ec\u00f0\u00b2|\u008f\u0007\u0012\u0085Y\u00d1\u009a\u0001\u00e3".length();
                        var13_32 = 0;
                        while (true) {
                            var18_33 = var15_30.substring(var13_32, var13_32 += 8).getBytes("ISO-8859-1");
                            v13 = var17_28;
                            v14 = var14_29++;
                            v15 = ((long)var18_33[0] & 255L) << 56 | ((long)var18_33[1] & 255L) << 48 | ((long)var18_33[WatermarkWidget] & 255L) << 40 | ((long)var18_33[3] & 255L) << 32 | ((long)var18_33[4] & 255L) << 24 | ((long)var18_33[5] & 255L) << 16 | ((long)var18_33[6] & 255L) << 8 | (long)var18_33[7] & 255L;
                            v16 = -1;
                            break block28;
                            break;
                        }
lbl100:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_32 < var16_31) ** continue;
                            var15_30 = "\u0016\u00063@\u00d5:\u009e\u0080]\u0088\u00ae\u0084\u00ef,y\u00f2";
                            var16_31 = "\u0016\u00063@\u00d5:\u009e\u0080]\u0088\u00ae\u0084\u00ef,y\u00f2".length();
                            var13_32 = 0;
                            while (true) {
                                var18_33 = var15_30.substring(var13_32, var13_32 += 8).getBytes("ISO-8859-1");
                                v13 = var17_28;
                                v14 = var14_29++;
                                v15 = ((long)var18_33[0] & 255L) << 56 | ((long)var18_33[1] & 255L) << 48 | ((long)var18_33[WatermarkWidget] & 255L) << 40 | ((long)var18_33[3] & 255L) << 32 | ((long)var18_33[4] & 255L) << 24 | ((long)var18_33[5] & 255L) << 16 | ((long)var18_33[6] & 255L) << 8 | (long)var18_33[7] & 255L;
                                v16 = 0;
                                break block28;
                                break;
                            }
                            break;
                        }
lbl113:
                        // 1 sources

                        while (true) {
                            v13[v14] = v17;
                            if (var13_32 < var16_31) ** continue;
                            break block29;
                            break;
                        }
                    }
                    var19_34 = v15;
                    var21_35 = var11_26.doFinal(new byte[]{(byte)(var19_34 >>> 56), (byte)(var19_34 >>> 48), (byte)(var19_34 >>> 40), (byte)(var19_34 >>> 32), (byte)(var19_34 >>> 24), (byte)(var19_34 >>> 16), (byte)(var19_34 >>> 8), (byte)var19_34});
                    v17 = ((long)var21_35[0] & 255L) << 56 | ((long)var21_35[1] & 255L) << 48 | ((long)var21_35[WatermarkWidget] & 255L) << 40 | ((long)var21_35[3] & 255L) << 32 | ((long)var21_35[4] & 255L) << 24 | ((long)var21_35[5] & 255L) << 16 | ((long)var21_35[6] & 255L) << 8 | (long)var21_35[7] & 255L;
                    switch (v16) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl126:
                        // 1 sources

                        ** continue;
                    }
                }
                Offhand.ib = var17_28;
                Offhand.jb = new Integer[71];
                Offhand.qb = new HashMap<K, V>(13);
                var0_36 = Cipher.getInstance("DES/CBC/NoPadding");
                v18 = SecretKeyFactory.getInstance("DES");
                v19 = new byte[8];
                v20 = v19;
                v19[0] = (byte)(var31 >>> 56);
                for (var1_37 = 1; var1_37 < 8; ++var1_37) {
                    v20 = v20;
                    v20[var1_37] = (byte)(var31 << var1_37 * 8 >>> 56);
                }
                var0_36.init(WatermarkWidget, (Key)v18.generateSecret(new DESKeySpec(v20)), new IvParameterSpec(new byte[8]));
                var6_38 = new long[4];
                var3_39 = 0;
                var4_40 = "\u0093\u008c\u0089P{9\u00f4|\u00bc\u00f5\u008f\u0089K\u00cfEH";
                var5_41 = "\u0093\u008c\u0089P{9\u00f4|\u00bc\u00f5\u008f\u0089K\u00cfEH".length();
                var2_42 = 0;
                while (true) {
                    var7_43 = var4_40.substring(var2_42, var2_42 += 8).getBytes("ISO-8859-1");
                    v21 = var6_38;
                    v22 = var3_39++;
                    v23 = ((long)var7_43[0] & 255L) << 56 | ((long)var7_43[1] & 255L) << 48 | ((long)var7_43[WatermarkWidget] & 255L) << 40 | ((long)var7_43[3] & 255L) << 32 | ((long)var7_43[4] & 255L) << 24 | ((long)var7_43[5] & 255L) << 16 | ((long)var7_43[6] & 255L) << 8 | (long)var7_43[7] & 255L;
                    v24 = -1;
                    break block30;
                    break;
                }
lbl153:
                // 1 sources

                while (true) {
                    v21[v22] = v25;
                    if (var2_42 < var5_41) ** continue;
                    var4_40 = "|%\u00b7\u00e2\u0086Q-\u00ed\u00ec\u00cc\u00b6\u0019\u009c\u00e0\u00ab\u0098";
                    var5_41 = "|%\u00b7\u00e2\u0086Q-\u00ed\u00ec\u00cc\u00b6\u0019\u009c\u00e0\u00ab\u0098".length();
                    var2_42 = 0;
                    while (true) {
                        var7_43 = var4_40.substring(var2_42, var2_42 += 8).getBytes("ISO-8859-1");
                        v21 = var6_38;
                        v22 = var3_39++;
                        v23 = ((long)var7_43[0] & 255L) << 56 | ((long)var7_43[1] & 255L) << 48 | ((long)var7_43[WatermarkWidget] & 255L) << 40 | ((long)var7_43[3] & 255L) << 32 | ((long)var7_43[4] & 255L) << 24 | ((long)var7_43[5] & 255L) << 16 | ((long)var7_43[6] & 255L) << 8 | (long)var7_43[7] & 255L;
                        v24 = 0;
                        break block30;
                        break;
                    }
                    break;
                }
lbl166:
                // 1 sources

                while (true) {
                    v21[v22] = v25;
                    if (var2_42 < var5_41) ** continue;
                    break block31;
                    break;
                }
            }
            var8_44 = v23;
            var10_45 = var0_36.doFinal(new byte[]{(byte)(var8_44 >>> 56), (byte)(var8_44 >>> 48), (byte)(var8_44 >>> 40), (byte)(var8_44 >>> 32), (byte)(var8_44 >>> 24), (byte)(var8_44 >>> 16), (byte)(var8_44 >>> 8), (byte)var8_44});
            v25 = ((long)var10_45[0] & 255L) << 56 | ((long)var10_45[1] & 255L) << 48 | ((long)var10_45[WatermarkWidget] & 255L) << 40 | ((long)var10_45[3] & 255L) << 32 | ((long)var10_45[4] & 255L) << 24 | ((long)var10_45[5] & 255L) << 16 | ((long)var10_45[6] & 255L) << 8 | (long)var10_45[7] & 255L;
            switch (v24) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl179:
                // 1 sources

                ** continue;
            }
        }
        Offhand.Reach = var6_38;
        Offhand.pb = new Long[4];
        var66_46 = new KProperty[Offhand.c("q", (int)1338, (long)(2810027804366628770L ^ var31))];
        var66_46[0] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)31063, (long)(5555205599075298223L ^ var31)), (String)Offhand.b("i", (int)25616, (long)(562899139266278944L ^ var31)), 0));
        var66_46[1] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)13869, (long)(8244344330871710944L ^ var31)), (String)Offhand.b("i", (int)16649, (long)(7292440425625539542L ^ var31)), 0));
        var66_46[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)14213, (long)(6888942795617871105L ^ var31)), (String)Offhand.b("i", (int)1688, (long)(4271962308417459262L ^ var31)), 0));
        var66_46[3] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)9487, (long)(6864998908706207742L ^ var31)), (String)Offhand.b("i", (int)10363, (long)(3823968925898717945L ^ var31)), 0));
        var66_46[4] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)14738, (long)(8203618888762108704L ^ var31)), (String)Offhand.b("i", (int)2900, (long)(4413506821067217285L ^ var31)), 0));
        var66_46[5] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)28093, (long)(2391032939497455457L ^ var31)), (String)Offhand.b("i", (int)2996, (long)(2046286624495016278L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)23204, (long)(410895729060657210L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)27551, (long)(7565038712286247345L ^ var31)), (String)Offhand.b("i", (int)21700, (long)(1471182175087478522L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)15069, (long)(678746061326637174L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)13714, (long)(4088054605340092273L ^ var31)), (String)Offhand.b("i", (int)8418, (long)(3676667428165825099L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)7751, (long)(4037965636510776545L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)32421, (long)(8396743617887464462L ^ var31)), (String)Offhand.b("i", (int)12681, (long)(8814480631692469010L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)3218, (long)(5531135734720818741L ^ var31))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)4759, (long)(510239320994709582L ^ var31)), (String)Offhand.b("i", (int)9298, (long)(4363508216154404562L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)24816, (long)(7779530526313874043L ^ var31))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)9863, (long)(3104513319470871695L ^ var31)), (String)Offhand.b("i", (int)5552, (long)(2759821935109834615L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)27238, (long)(2236172810106734757L ^ var31))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)16922, (long)(1493566182418206925L ^ var31)), (String)Offhand.b("i", (int)19107, (long)(6566489630592489547L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)10922, (long)(1687112999243991054L ^ var31))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)30972, (long)(6270694826235947521L ^ var31)), (String)Offhand.b("i", (int)23631, (long)(8593910118300765795L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)20359, (long)(6037278842095545665L ^ var31))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)8464, (long)(7003470636491551549L ^ var31)), (String)Offhand.b("i", (int)23744, (long)(2324388063236640344L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)26053, (long)(2689662248126973766L ^ var31))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)4219, (long)(2940744275328828070L ^ var31)), (String)Offhand.b("i", (int)13321, (long)(8471498691273991906L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)13196, (long)(5014936658795450634L ^ var31))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)10903, (long)(1777504477783013473L ^ var31)), (String)Offhand.b("i", (int)15325, (long)(1057500469218453785L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)12885, (long)(6197495980444537038L ^ var31))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)25616, (long)(3574987576021022448L ^ var31)), (String)Offhand.b("i", (int)10802, (long)(5296596388647778443L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)6611, (long)(4847868396313770819L ^ var31))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)5158, (long)(1385877662610556562L ^ var31)), (String)Offhand.b("i", (int)689, (long)(7544952604317421569L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)27146, (long)(88201549942950070L ^ var31))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)19905, (long)(3190725129494323070L ^ var31)), (String)Offhand.b("i", (int)14329, (long)(2671809669300462941L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)19971, (long)(4443022372089375922L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)3732, (long)(1852634671774571613L ^ var31)), (String)Offhand.b("i", (int)27458, (long)(1468067773612423649L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)28486, (long)(3681027067988184519L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)16938, (long)(933736315723698405L ^ var31)), (String)Offhand.b("i", (int)18978, (long)(7245306755524647162L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)9374, (long)(687910884115596826L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)29840, (long)(2408317810230552120L ^ var31)), (String)Offhand.b("i", (int)21333, (long)(8281008210162794857L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)15718, (long)(4977598617459974122L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)1382, (long)(6368406328808249307L ^ var31)), (String)Offhand.b("i", (int)10020, (long)(8640715789190542594L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)29681, (long)(2617974945406882101L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)27056, (long)(5014714708507720486L ^ var31)), (String)Offhand.b("i", (int)22863, (long)(2715994942247947111L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)16827, (long)(3675511539507045132L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)18936, (long)(1334479127217068873L ^ var31)), (String)Offhand.b("i", (int)13362, (long)(3193806897161643742L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)19565, (long)(1038844072579641045L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)18909, (long)(2633120998001400822L ^ var31)), (String)Offhand.b("i", (int)24980, (long)(6014546442496537344L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)3692, (long)(6919666170145926313L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)18668, (long)(762486288672283337L ^ var31)), (String)Offhand.b("i", (int)7706, (long)(6948397205313195224L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)10478, (long)(122573025156418164L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)26249, (long)(4570601878433854653L ^ var31)), (String)Offhand.b("i", (int)1595, (long)(6667771277856052273L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)28608, (long)(2706569492940492141L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)31041, (long)(670257286652160943L ^ var31)), (String)Offhand.b("i", (int)25820, (long)(5963611031184668272L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)25467, (long)(7880176386697789907L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)12375, (long)(3464534640960152246L ^ var31)), (String)Offhand.b("i", (int)25445, (long)(926926290156384764L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)12861, (long)(1191058679319875731L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)520, (long)(7210794610504503507L ^ var31)), (String)Offhand.b("i", (int)11652, (long)(4160111027032145807L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)17064, (long)(5972375003501633546L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)21671, (long)(3776458690389624333L ^ var31)), (String)Offhand.b("i", (int)32250, (long)(2124204153089945459L ^ var31)), 0));
        var66_46[Offhand.c("q", (int)9878, (long)(4962490690772288572L ^ var31))] = Reflection.property1(new PropertyReference1Impl(Offhand.class, (String)Offhand.b("i", (int)21266, (long)(28463811984146914L ^ var31)), (String)Offhand.b("i", (int)13609, (long)(8854023460715898871L ^ var31)), 0));
        Offhand.e = var66_46;
        Offhand.t = new Offhand(var38_5);
        Offhand.m = SettingFactory.o(Offhand.t, (String)Offhand.b("i", (int)29804, (long)(5474429850445178453L ^ var31)), 0, new IntRange(0, (int)Offhand.c("q", (int)24816, (long)(7779530526313874043L ^ var31))), var33Fixall, null, null, (int)Offhand.c("q", (int)16827, (long)(3675511539507045132L ^ var31)), null);
        Offhand.S = SettingFactory.g(Offhand.t, (String)Offhand.b("i", (int)25755, (long)(4694103640823789096L ^ var31)), 16.0f, RangesKt.rangeTo(0.0f, 36.0f), null, null, (int)Offhand.c("q", (int)16827, (long)(3675511539507045132L ^ var31)), var47_11, null);
        Offhand.f = SettingFactory.g(Offhand.t, (String)Offhand.b("i", (int)25880, (long)(5460695866542979046L ^ var31)), 16.0f, RangesKt.rangeTo(0.0f, 36.0f), null, null, (int)Offhand.c("q", (int)16827, (long)(3675511539507045132L ^ var31)), var47_11, null);
        Offhand.BA = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)10271, (long)(7180018251486280325L ^ var31)), false, null, null, (int)Offhand.c("q", (int)10922, (long)(1687112999243991054L ^ var31)), var53_14, null);
        Offhand.X = SettingFactory.M((ModuleApi)Offhand.t, (String)Offhand.b("i", (int)26772, (long)(8602545808937843326L ^ var31)), EnumHolder90.OFF, null, null, (int)Offhand.c("q", (int)10922, (long)(1687112999243991054L ^ var31)), null, var49_12);
        Offhand.B3 = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)19720, (long)(613286415873204008L ^ var31)), false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, fA(), ()Ljava/lang/Boolean;)(), 4, var53_14, null);
        var59_47 = null;
        var60_48 = 4;
        var61_49 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Ljava/lang/Boolean;)();
        var62_50 = null;
        var63_51 = new Bind(0, var42_7, (char)var43_8, false, (char)var44_9, false, (int)Offhand.c("q", (int)15069, (long)(678746061326637174L ^ var31)), null);
        var64_52 = Offhand.b("i", (int)28507, (long)(7427383392147045799L ^ var31));
        var65_53 = Offhand.t;
        Offhand.N = SettingFactory.b(var35_2, var65_53, (String)var64_52, (char)var36_3, (Bind)var63_51, var62_50, var61_49, var60_48, var59_47, (short)var37_4);
        Offhand.z = SettingFactory.M((ModuleApi)Offhand.t, (String)Offhand.b("i", (int)32471, (long)(4748300994318986348L ^ var31)), EnumHolder124.GAPPLE_SHIELD, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, fN(), ()Ljava/lang/Boolean;)(), 4, null, var49_12);
        Offhand.r = SettingFactory.G(Offhand.t, (String)Offhand.b("i", (int)7157, (long)(7314996322966112635L ^ var31)), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f1(), ()Ljava/lang/Boolean;)(), var45_10, WatermarkWidget, null);
        var59_47 = null;
        var60_48 = 4;
        var61_49 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, fr(), ()Ljava/lang/Boolean;)();
        var62_50 = null;
        var63_51 = new ReflectionUtil59(var40_6, (String)Offhand.b("i", (int)14051, (long)(1141896490737935476L ^ var31)));
        Offhand.W = SettingFactory.v(Offhand.t, (String)Offhand.b("i", (int)27102, (long)(1357503385574472703L ^ var31)), var55_15, (ReflectionUtil59)var63_51, var62_50, var61_49, var60_48, var59_47);
        Offhand.K = SettingFactory.P(Offhand.t, (String)Offhand.b("i", (int)18801, (long)(694288054958644120L ^ var31)), var51_13, "", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, m(), ()Ljava/lang/Boolean;)(), 4, null);
        Offhand.w = SettingFactory.P(Offhand.t, (String)Offhand.b("i", (int)16847, (long)(7567126364069516125L ^ var31)), var51_13, "", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, fh(), ()Ljava/lang/Boolean;)(), 4, null);
        Offhand.d = SettingFactory.P(Offhand.t, (String)Offhand.b("i", (int)22505, (long)(2859358863354250531L ^ var31)), var51_13, "", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, fw(), ()Ljava/lang/Boolean;)(), 4, null);
        Offhand.Q = SettingFactory.P(Offhand.t, (String)Offhand.b("i", (int)24405, (long)(6320907105219857775L ^ var31)), var51_13, "", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, s(), ()Ljava/lang/Boolean;)(), 4, null);
        Offhand.M = SettingFactory.P(Offhand.t, (String)Offhand.b("i", (int)18967, (long)(4961751248204421156L ^ var31)), var51_13, "", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, fz(), ()Ljava/lang/Boolean;)(), 4, null);
        Offhand.A = SettingFactory.P(Offhand.t, (String)Offhand.b("i", (int)23079, (long)(8203310946630584563L ^ var31)), var51_13, "", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, R(), ()Ljava/lang/Boolean;)(), 4, null);
        Offhand.o = SettingFactory.P(Offhand.t, (String)Offhand.b("i", (int)7182, (long)(1347230040034512425L ^ var31)), var51_13, "", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, fV(), ()Ljava/lang/Boolean;)(), 4, null);
        Offhand.i = SettingFactory.P(Offhand.t, (String)Offhand.b("i", (int)19800, (long)(7873637948920160119L ^ var31)), var51_13, "", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, K(), ()Ljava/lang/Boolean;)(), 4, null);
        Offhand.x = SettingFactory.P(Offhand.t, (String)Offhand.b("i", (int)25587, (long)(6767262744685867348L ^ var31)), var51_13, "", null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, t(), ()Ljava/lang/Boolean;)(), 4, null);
        Offhand.n = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)3959, (long)(7377016245797133632L ^ var31)), false, null, null, (int)Offhand.c("q", (int)10922, (long)(1687112999243991054L ^ var31)), var53_14, null);
        Offhand.k = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)8069, (long)(8854519685861903722L ^ var31)), false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, y(), ()Ljava/lang/Boolean;)(), 4, var53_14, null);
        Offhand.B = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)9284, (long)(8460689180340106982L ^ var31)), false, null, null, (int)Offhand.c("q", (int)10922, (long)(1687112999243991054L ^ var31)), var53_14, null);
        Offhand.g = SettingFactory.M((ModuleApi)Offhand.t, (String)Offhand.b("i", (int)3191, (long)(4582051804552830629L ^ var31)), EnumHolder31.OFF, null, null, (int)Offhand.c("q", (int)10922, (long)(1687112999243991054L ^ var31)), null, var49_12);
        Offhand.l = SettingFactory.M((ModuleApi)Offhand.t, (String)Offhand.b("i", (int)6310, (long)(425936825934482071L ^ var31)), EnumHolder29.ENCHANTED, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, P(), ()Ljava/lang/Boolean;)(), 4, null, var49_12);
        Offhand.c = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)12059, (long)(2063563223768579384L ^ var31)), true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f0(), ()Ljava/lang/Boolean;)(), 4, var53_14, null);
        Offhand.v = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)2784, (long)(6804369619712710734L ^ var31)), true, null, null, (int)Offhand.c("q", (int)10922, (long)(1687112999243991054L ^ var31)), var53_14, null);
        Offhand.T = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)11466, (long)(1992151038338645622L ^ var31)), true, null, null, (int)Offhand.c("q", (int)10922, (long)(1687112999243991054L ^ var31)), var53_14, null);
        Offhand.BI = SettingFactory.G(Offhand.t, (String)Offhand.b("i", (int)4915, (long)(5760526148661150118L ^ var31)), EnumHolder108.BOOLS, null, var45_10, 4, null);
        Offhand.q = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)9789, (long)(4708689265143854318L ^ var31)), false, Offhand.t.d(var57_16), null, (int)Offhand.c("q", (int)7751, (long)(4037965636510776545L ^ var31)), var53_14, null);
        Offhand.y = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)17819, (long)(6505454495253550894L ^ var31)), true, Offhand.t.d(var57_16), null, (int)Offhand.c("q", (int)7751, (long)(4037965636510776545L ^ var31)), var53_14, null);
        Offhand.L = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)19484, (long)(5342493043921477321L ^ var31)), true, Offhand.t.d(var57_16), null, (int)Offhand.c("q", (int)7751, (long)(4037965636510776545L ^ var31)), var53_14, null);
        Offhand.BX = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)15891, (long)(5032986801155255530L ^ var31)), true, Offhand.t.d(var57_16), null, (int)Offhand.c("q", (int)7751, (long)(4037965636510776545L ^ var31)), var53_14, null);
        Offhand.u = SettingFactory.R(Offhand.t, (String)Offhand.b("i", (int)377, (long)(127668193713820600L ^ var31)), true, Offhand.t.d(var57_16), null, (int)Offhand.c("q", (int)7751, (long)(4037965636510776545L ^ var31)), var53_14, null);
        v26 = Identifier.ofVanilla((String)Offhand.b("i", (int)15316, (long)(7463503615524022577L ^ var31)));
        Intrinsics.checkNotNullExpressionValue(v26, (String)Offhand.b("i", (int)3266, (long)(6716735243526413872L ^ var31)));
        Offhand.s = v26;
        v27 = Identifier.ofVanilla((String)Offhand.b("i", (int)12156, (long)(93063227443068315L ^ var31)));
        Intrinsics.checkNotNullExpressionValue(v27, (String)Offhand.b("i", (int)16647, (long)(8985542609729803233L ^ var31)));
        Offhand.I = v27;
        v28 = Items.AIR.getDefaultStack();
        Intrinsics.checkNotNullExpressionValue(v28, (String)Offhand.b("i", (int)9058, (long)(3930369141133717903L ^ var31)));
        Offhand.Bm = v28;
        Offhand.P = new AtomicBoolean(false);
        Offhand.Y = new ReflectionUtil84();
        Offhand.J = (long)Offhand.e("j", (int)3731, (long)(8592836840100250143L ^ var31));
    }

    public static void m(ModuleBase[] k9Array) {
        C = k9Array;
    }

    public static ModuleBase[] p() {
        return C;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3902;
        if (EnumHolder53[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])ODEWc.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ODEWc.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Offhand", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = UniformBuffer[n11].getBytes("ISO-8859-1");
            Offhand.gb[n11] = Offhand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return EnumHolder53[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Offhand.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Offhand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x492F;
        if (jb[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = PolygonRenderPass[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])obfMemberA.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    obfMemberA.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Offhand", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Offhand.jb[n11] = n12;
        }
        return jb[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Offhand.d(n10, l10);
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
            throw new RuntimeException("su/catlean/Offhand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long e(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6724;
        if (ClientIdentity[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = Reach[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])JsonUtil39.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    JsonUtil39.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Offhand", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            Offhand.pb[n11] = l13;
        }
        return ClientIdentity[n11];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = Offhand.e(n10, l10);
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
            throw new RuntimeException("su/catlean/Offhand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Offhand.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Offhand.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Offhand.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

