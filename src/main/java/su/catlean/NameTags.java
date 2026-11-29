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

import com.google.common.collect.Ordering;
import com.mojang.authlib.GameProfile;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.GameMode;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import su.catlean.EntityUtil02;
import su.catlean.ClickGuiState;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.RenderNameTagEvent;
import su.catlean.WidgetEditorScreen;
import su.catlean.EnumHolder21;
import su.catlean.Internal10;
import su.catlean.LambdaFn10;
import su.catlean.EnumHolder48;
import su.catlean.Icon;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.RenderShapeBatch;
import su.catlean.ItemUtil07;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil86;
import su.catlean.EnumHolder82;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.SettingFactory;
import su.catlean.EnumHolder108;
import su.catlean.EnumHolder109;
import su.catlean.ReflectionInterop;
import su.catlean.Comparator17;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.EnumHolder125;
import su.catlean.EntityUtil27;
import su.catlean.EntityUtil28;
import su.catlean.EnumHolder147;
import su.catlean.EntityUtil31;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class NameTags
extends ModuleBase {
    @NotNull
    public static final NameTags t;
    static final KProperty[] q;
    @NotNull
    private static final LambdaFn41 r;
    @NotNull
    private static final LambdaFn41 s;
    @NotNull
    private static final LambdaFn36 K;
    @NotNull
    private static final BooleanSetting w;
    @NotNull
    private static final BooleanSetting I;
    @NotNull
    private static final BooleanSetting m;
    @NotNull
    private static final BooleanSetting S;
    @NotNull
    private static final BooleanSetting C;
    @NotNull
    private static final BooleanSetting i;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final BooleanSetting u;
    @NotNull
    private static final LambdaFn36 W;
    @NotNull
    private static final BooleanSetting Q;
    @NotNull
    private static final BooleanSetting Y;
    @NotNull
    private static final LambdaFn43 T;
    @NotNull
    private static final LambdaFn43 z;
    @NotNull
    private static final LambdaFn43 g;
    @NotNull
    private static final LambdaFn43 y;
    @NotNull
    private static final LambdaFn41 V;
    @NotNull
    private static final LambdaFn41 O;
    @NotNull
    private static final LambdaFn41 L;
    @NotNull
    private static final Map x;
    @NotNull
    private static final Icon o;
    @NotNull
    private static ClickGuiState R;
    @NotNull
    private static final ReflectionUtil86 U;
    @NotNull
    private static final ReflectionUtil86 J;
    @NotNull
    private static final Map d;
    @NotNull
    private static String c;
    private static String[] e;
    private static final long f;
    private static final String[] k;
    private static final String[] l;
    private static final Map n;
    private static final long[] v;
    private static final Integer[] A;
    private static final Map B;

    private NameTags(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x1B297A9227B6L;
        super(l11, (String)((Object)NameTags.b("i", (int)24709, (long)(0x39ECB127617B083AL ^ l10))), CategoryRegistry.W(), null, 4, null);
    }

    @NotNull
    public final EnumHolder125 J(short s10, int n10, char c10) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ f;
        long l11 = l10 ^ 0x4BC2FEE258F3L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (EnumHolder125)((Object)r.k((short)n11, this, q[0], (short)n12, n13));
    }

    private final EnumHolder21 j(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x2A9A79AB6C24L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder21)((Object)s.k((short)n10, this, q[1], (short)n11, n12));
    }

    private final SettingGroup A(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x24F6402D6164L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)K.k((short)n10, this, q[WatermarkWidget], (short)n11, n12);
    }

    private final boolean x(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x15D4BDF3105DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)w.k((short)n10, this, q[3], (short)n11, n12);
    }

    private final boolean i(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x10164B991797L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)I.k((short)n10, this, q[4], (short)n11, n12);
    }

    private final boolean t(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ f;
        long l11 = l10 ^ 0x5CBC05939FEEL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)m.k((short)n12, this, q[5], (short)n13, n14);
    }

    private final boolean Q(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x298A622763E9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)S.k((short)n10, this, q[NameTags.c("k", (int)9637, (long)(0x1D828629897D501L ^ l10))], (short)n11, n12);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x51B5E8CBBDCCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)C.k((short)n10, this, q[NameTags.c("k", (int)9404, (long)(0x3B44E5E3308B8A01L ^ l10))], (short)n11, n12);
    }

    private final boolean P(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x50014260638L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)i.k((short)n10, this, q[NameTags.c("k", (int)25635, (long)(0x70D565FA38C1F12DL ^ l10))], (short)n11, n12);
    }

    private final boolean M(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x3832D1BF9936L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, q[NameTags.c("k", (int)5452, (long)(0x1C973CAF776D9F2EL ^ l10))], (short)n11, n12);
    }

    private final boolean h(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x37332D63B4FAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)b.k((short)n10, this, q[NameTags.c("k", (int)18569, (long)(0x9A8E345D8DDEF29L ^ l10))], (short)n11, n12);
    }

    private final boolean k(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x4658CA82441BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)u.k((short)n10, this, q[NameTags.c("k", (int)15525, (long)(0x518078202DEE6BE0L ^ l10))], (short)n11, n12);
    }

    private final SettingGroup s(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ f;
        long l11 = l10 ^ 0x35208C7C98E5L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)W.k((short)n12, this, q[NameTags.c("k", (int)18643, (long)(0x67DCEB0DAE814369L ^ l10))], (short)n13, n14);
    }

    private final boolean W(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x35EAEB934CA6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Q.k((short)n10, this, q[NameTags.c("k", (int)24698, (long)(0x6D7E2CC8E297BFCFL ^ l10))], (short)n11, n12);
    }

    private final boolean c(long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ f;
        long l12 = l11 ^ 0x6756810795B0L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)Y.k((short)n10, this, q[NameTags.c("k", (int)23707, (long)(0x2D733760B887DA6CL ^ l11))], (short)n11, n12);
    }

    private final Color U(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x1436E8823F74L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)T.k((short)n10, this, q[NameTags.c("k", (int)20961, (long)(0x66DE21C093957DDFL ^ l10))], (short)n11, n12);
    }

    private final Color C(int n10, int n11, byte by2) {
        long l10 = ((long)n10 << 32 | (long)n11 << 40 >>> 32 | (long)by2 << 56 >>> 56) ^ f;
        long l11 = l10 ^ 0x32EEB664BE58L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Color)z.k((short)n12, this, q[NameTags.c("k", (int)1918, (long)(0x1B0D19FD16DEAA17L ^ l10))], (short)n13, n14);
    }

    private final Color G(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x205C372F3DCAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)g.k((short)n10, this, q[NameTags.c("k", (int)28726, (long)(0x6A7FB88BCC625EECL ^ l10))], (short)n11, n12);
    }

    private final Color d(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x5580FF02A46CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)y.k((short)n10, this, q[NameTags.c("k", (int)15286, (long)(0xF34E90B9E7C8CDBL ^ l10))], (short)n11, n12);
    }

    private final EnumHolder48 H(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x9125AF80FC7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder48)((Object)V.k((short)n10, this, q[NameTags.c("k", (int)7021, (long)(0x28D70E1F39AB0796L ^ l10))], (short)n11, n12));
    }

    private final EnumHolder147 Y(short s10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ f;
        long l11 = l10 ^ 0x47D1B1014696L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder147)((Object)O.k((short)n12, this, q[NameTags.c("k", (int)27317, (long)(0x33D2EC378A843F05L ^ l10))], (short)n13, n14));
    }

    @NotNull
    public final EnumHolder109 R(long l10) {
        long l11 = (l10 = f ^ l10) ^ 0x4A0A69D27616L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder109)((Object)L.k((short)n10, this, q[NameTags.c("k", (int)13364, (long)(0x3B2201C8FF1E511BL ^ l10))], (short)n11, n12));
    }

    @Flow
    private final void H(RenderNameTagEvent renderNameTagEvent) {
        block5: {
            RenderNameTagEvent renderNameTagEvent2;
            block4: {
                long l10 = f ^ 0x41EE8B26523FL;
                CallSite callSite = ReflectionInterop.a("A", (long)475226860867129199L, (long)l10);
                try {
                    try {
                        renderNameTagEvent2 = renderNameTagEvent;
                        if (callSite != null) break block4;
                        if (!(renderNameTagEvent2.getState() instanceof PlayerEntityRenderState)) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new RuntimeException();
                    }
                    renderNameTagEvent2 = renderNameTagEvent;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new RuntimeException();
                }
            }
            renderNameTagEvent2.cancel();
        }
    }

    /*
     * Iterators could be improved
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void V(Render2DEvent var1Fixall) {
        block131: {
            block130: {
                block128: {
                    block129: {
                        block97: {
                            block96: {
                                block95: {
                                    block94: {
                                        EnumHolder135 = var2_2 = NameTags.f ^ 123550585079704L;
                                        Proxy = EnumHolder135 ^ 9214871360804L;
                                        var4_3 = (int)(Proxy >>> 48);
                                        var5_4 = (int)(Proxy << 16 >>> 32);
                                        var6_5 = (int)(Proxy << 48 >>> 48);
                                        var7_6 = EnumHolder135 ^ 62498035076957L;
                                        var9_7 = EnumHolder135 ^ 82338384814275L;
                                        ShaderManager = EnumHolder135 ^ 116238063497720L;
                                        var11_8 = (int)(ShaderManager >>> 32);
                                        var12_9 = (int)(ShaderManager << 32 >>> 48);
                                        var13_10 = (int)(ShaderManager << 48 >>> 48);
                                        Internal36 = EnumHolder135 ^ 6046249382867L;
                                        var14_11 = (int)(Internal36 >>> 48);
                                        var15_12 = (int)(Internal36 << 16 >>> 32);
                                        var16_13 = (int)(Internal36 << 48 >>> 48);
                                        var17_14 = EnumHolder135 ^ 26842839623834L;
                                        var19_15 = EnumHolder135 ^ 71194718827920L;
                                        var21_16 = EnumHolder135 ^ 5457746391390L;
                                        var23_17 = EnumHolder135 ^ 17447611609965L;
                                        ReflectionUtil156 = EnumHolder135 ^ 123423534484253L;
                                        var25_18 = (int)(ReflectionUtil156 >>> 32);
                                        var26_19 = (int)(ReflectionUtil156 << 32 >>> 40);
                                        var27_20 = (int)(ReflectionUtil156 << 56 >>> 56);
                                        var28_21 = EnumHolder135 ^ 25488727216425L;
                                        EnumHolder136 = EnumHolder135 ^ 98742769387452L;
                                        var30_22 = (int)(EnumHolder136 >>> 32);
                                        var31_23 = (int)(EnumHolder136 << 32 >>> 48);
                                        var32_24 = (int)(EnumHolder136 << 48 >>> 48);
                                        var33_25 = EnumHolder135 ^ 108792706861199L;
                                        EnumHolder137 = EnumHolder135 ^ 42005049526558L;
                                        var35_26 = (int)(EnumHolder137 >>> 32);
                                        var36_27 = (int)(EnumHolder137 << 32 >>> 48);
                                        var37_28 = (int)(EnumHolder137 << 48 >>> 48);
                                        var38_29 = EnumHolder135 ^ 83751969526067L;
                                        ReflectionUtil157 = EnumHolder135 ^ 82363939446850L;
                                        var40_30 = (int)(ReflectionUtil157 >>> 48);
                                        var41_31 = (int)(ReflectionUtil157 << 16 >>> 48);
                                        var42_32 = (int)(ReflectionUtil157 << 32 >>> 32);
                                        var43_33 = EnumHolder135 ^ 39446576338765L;
                                        var45_34 = EnumHolder135 ^ 31696496489807L;
                                        var47_35 = EnumHolder135 ^ 130137165108590L;
                                        RenderUtil08 = EnumHolder135 ^ 82782973871553L;
                                        var49_36 = (int)(RenderUtil08 >>> 32);
                                        var50_37 = (int)(RenderUtil08 << 32 >>> 48);
                                        var51_38 = (int)(RenderUtil08 << 48 >>> 48);
                                        var52_39 = EnumHolder135 ^ 124593566880324L;
                                        var54_40 = EnumHolder135 ^ 51435534203907L;
                                        var56_41 = EnumHolder135 ^ 52233177196292L;
                                        var58_42 = EnumHolder135 ^ 131136526875107L;
                                        var60_43 = EnumHolder135 ^ 39363170008996L;
                                        var62_44 = EnumHolder135 ^ 129318729089471L;
                                        ItemUtil10 = EnumHolder135 ^ 41751117897973L;
                                        var64_45 = ItemUtil10 >>> 16;
                                        var66_46 = (int)(ItemUtil10 << 48 >>> 48);
                                        var67_47 = EnumHolder135 ^ 95213402491441L;
                                        var74_48 = var1Fixall.getContext();
                                        var73_49 = ReflectionInterop.a("A", (long)1386943755032959688L, (long)var2_2);
                                        try {
                                            try {
                                                v10 = NameTags.R;
                                                v11 = Mc.H((short)((short)var40_30), (short)((short)var41_31), (int)var42_32).currentScreen instanceof ChatScreen;
                                                if (var73_49 != null) break block94;
                                                if (!v11) {
                                                }
                                                ** GOTO lbl89
                                            }
                                            catch (NoWhenBranchMatchedException v12) {
                                                throw new RuntimeException();
                                            }
                                            v11 = Mc.H((short)((short)var40_30), (short)((short)var41_31), (int)var42_32).currentScreen instanceof WidgetEditorScreen;
                                        }
                                        catch (NoWhenBranchMatchedException v13) {
                                            throw new RuntimeException();
                                        }
                                    }
                                    try {
                                        if (!v11) break block95;
lbl89:
                                        // WatermarkWidget sources

                                        v14 = 1.0f;
                                        break block96;
                                    }
                                    catch (NoWhenBranchMatchedException v15) {
                                        throw new RuntimeException();
                                    }
                                }
                                v14 = 0.0f;
                            }
                            v10.j(v14, var47_35);
                            NameTags.c = "";
                            v16 = Mc.i((char)var4_3, var5_4, (short)var6_5).getPlayers();
                            2240403147047860118L ^ var2_2;
                            Intrinsics.checkNotNullExpressionValue(v16, "players(...)");
                            var76_50 = v16;
                            var77_51 = false;
                            for (Iterable var76_50 : CollectionsKt.sortedWith(var76_50, new Comparator17())) {
                                block127: {
                                    block125: {
                                        block126: {
                                            block124: {
                                                block123: {
                                                    block117: {
                                                        block119: {
                                                            block118: {
                                                                block122: {
                                                                    block121: {
                                                                        block120: {
                                                                            block115: {
                                                                                block116: {
                                                                                    block112: {
                                                                                        block114: {
                                                                                            block113: {
                                                                                                block111: {
                                                                                                    block110: {
                                                                                                        block109: {
                                                                                                            block107: {
                                                                                                                block106: {
                                                                                                                    block108: {
                                                                                                                        block105: {
                                                                                                                            block103: {
                                                                                                                                block102: {
                                                                                                                                    block104: {
                                                                                                                                        block101: {
                                                                                                                                            block100: {
                                                                                                                                                block99: {
                                                                                                                                                    block98: {
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    v17 = Intrinsics.areEqual(var76_50, Mc.H((short)((short)var40_30), (short)((short)var41_31), (int)var42_32).player);
                                                                                                                                                                    if (var73_49 != null) break block97;
                                                                                                                                                                    if (var73_49 != null) break block98;
                                                                                                                                                                }
                                                                                                                                                                catch (NoWhenBranchMatchedException v18) {
                                                                                                                                                                    throw new RuntimeException();
                                                                                                                                                                }
                                                                                                                                                                if (!v17) break block99;
                                                                                                                                                            }
                                                                                                                                                            catch (NoWhenBranchMatchedException v19) {
                                                                                                                                                                throw new RuntimeException();
                                                                                                                                                            }
                                                                                                                                                            v20 = Mc.H((short)((short)var40_30), (short)((short)var41_31), (int)var42_32).options.getPerspective().isFirstPerson();
                                                                                                                                                        }
                                                                                                                                                        catch (NoWhenBranchMatchedException v21) {
                                                                                                                                                            throw new RuntimeException();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        if (v20 && var73_49 == null) continue;
                                                                                                                                                    }
                                                                                                                                                    catch (NoWhenBranchMatchedException v22) {
                                                                                                                                                        throw new RuntimeException();
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    v23 = RenderUtil.E;
                                                                                                                                                    Intrinsics.checkNotNull(var76_50);
                                                                                                                                                    v24 = (Entity)var76_50;
                                                                                                                                                    v25 = this.Y((short)var14_11, var15_12, var16_13) == EnumHolder147.Number ? 0.4f : 0.55f;
                                                                                                                                                }
                                                                                                                                                catch (NoWhenBranchMatchedException v26) {
                                                                                                                                                    throw new RuntimeException();
                                                                                                                                                }
                                                                                                                                                var70_56 = v24;
                                                                                                                                                var69_54 = v25;
                                                                                                                                                var77_52 = v23.x(var35_26, (char)var36_27, (Entity)var70_56, var69_54, (char)var37_28);
                                                                                                                                                if (var77_52 == null) continue;
                                                                                                                                                var78_57 = this.E(var38_29, (PlayerEntity)var76_50);
                                                                                                                                                var79_58 = ReflectionUtil61.R(var17_14).e(var60_43, var78_57);
                                                                                                                                                var80_59 = (float)(var77_52.x + (double)((float)(var77_52.z - var77_52.x) / WatermarkWidget.0f) - (double)(var79_58 / WatermarkWidget.0f));
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        v27 = var80_59;
                                                                                                                                                        if (var73_49 != null) break block100;
                                                                                                                                                        if (!Float.isNaN(v27)) ** GOTO lbl172
                                                                                                                                                    }
                                                                                                                                                    catch (NoWhenBranchMatchedException v28) {
                                                                                                                                                        throw new RuntimeException();
                                                                                                                                                    }
                                                                                                                                                    if (var73_49 == null) continue;
                                                                                                                                                }
                                                                                                                                                catch (NoWhenBranchMatchedException v29) {
                                                                                                                                                    throw new RuntimeException();
                                                                                                                                                }
lbl172:
                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                v27 = this.c(var49_36, (PlayerEntity)var76_50, var74_48, (short)var50_37, var77_52.x, var77_52.y, (short)var51_38);
                                                                                                                                            }
                                                                                                                                            var81_60 = v27;
                                                                                                                                            var82_61 = false;
                                                                                                                                            var83_63 = var80_59 - (float)WatermarkWidget;
                                                                                                                                            var84_64 = var80_59 - (float)WatermarkWidget + var79_58 + (float)4;
                                                                                                                                            var85_66 = RenderShapeBatch.M.b();
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    v30 = var83_63 == var85_66 ? 0 : (var83_63 < var85_66 ? -1 : 1);
                                                                                                                                                    if (var73_49 != null) break block101;
                                                                                                                                                    if (v30 > 0) break block102;
                                                                                                                                                }
                                                                                                                                                catch (NoWhenBranchMatchedException v31) {
                                                                                                                                                    throw new RuntimeException();
                                                                                                                                                }
                                                                                                                                                v30 = var85_66 == var84_64 ? 0 : (var85_66 < var84_64 ? -1 : 1);
                                                                                                                                            }
                                                                                                                                            catch (NoWhenBranchMatchedException v32) {
                                                                                                                                                throw new RuntimeException();
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                if (var73_49 != null) break block103;
                                                                                                                                                if (v30 > 0) break block104;
                                                                                                                                            }
                                                                                                                                            catch (NoWhenBranchMatchedException v33) {
                                                                                                                                                throw new RuntimeException();
                                                                                                                                            }
                                                                                                                                            v30 = (float)true;
                                                                                                                                            break block103;
                                                                                                                                        }
                                                                                                                                        catch (NoWhenBranchMatchedException v34) {
                                                                                                                                            throw new RuntimeException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v30 = (float)false;
                                                                                                                                    break block103;
                                                                                                                                }
                                                                                                                                v30 = (float)false;
                                                                                                                            }
                                                                                                                            if (v30 == false) break block109;
                                                                                                                            var83_63 = (float)(var77_52.y - (double)13.0f);
                                                                                                                            3999434914309920589L ^ var2_2;
                                                                                                                            var84_64 = (float)(var77_52.y - (double)13.0f) + (float)12;
                                                                                                                            var85_66 = RenderShapeBatch.M.X();
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    v35 = var83_63 == var85_66 ? 0 : (var83_63 < var85_66 ? -1 : 1);
                                                                                                                                    if (var73_49 != null) break block105;
                                                                                                                                    if (v35 > 0) break block106;
                                                                                                                                }
                                                                                                                                catch (NoWhenBranchMatchedException v36) {
                                                                                                                                    throw new RuntimeException();
                                                                                                                                }
                                                                                                                                v35 = var85_66 == var84_64 ? 0 : (var85_66 < var84_64 ? -1 : 1);
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException v37) {
                                                                                                                                throw new RuntimeException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                if (var73_49 != null) break block107;
                                                                                                                                if (v35 > 0) break block108;
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException v38) {
                                                                                                                                throw new RuntimeException();
                                                                                                                            }
                                                                                                                            v35 = (float)true;
                                                                                                                            break block107;
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v39) {
                                                                                                                            throw new RuntimeException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v35 = (float)false;
                                                                                                                    break block107;
                                                                                                                }
                                                                                                                v35 = (float)false;
                                                                                                            }
                                                                                                            try {
                                                                                                                if (v35 == false || Mc.H((short)((short)var40_30), (short)((short)var41_31), (int)var42_32).currentScreen == null) break block109;
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v40) {
                                                                                                                throw new RuntimeException();
                                                                                                            }
                                                                                                            8675943255586776748L ^ var2_2;
                                                                                                            Intrinsics.checkNotNullExpressionValue(var76_50.getGameProfile().name(), "name(...)");
                                                                                                            var82_61 = true;
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (EntityUtil27.F(var30_22, (short)var31_23, (PlayerEntity)var76_50, var32_24)) {
                                                                                                                    v41 = NameTags.J;
                                                                                                                    v42 = var1Fixall.getContext().getMatrices();
                                                                                                                    v43 = v42;
                                                                                                                    8249588253711440483L ^ var2_2;
                                                                                                                    Intrinsics.checkNotNullExpressionValue(v42, "pose(...)");
                                                                                                                    v44 = var80_59 - (float)WatermarkWidget;
                                                                                                                    v45 = (float)(var77_52.y - (double)13.0f);
                                                                                                                    v46 = var79_58 + (float)4;
                                                                                                                    v47 = 12.0f;
                                                                                                                    if (!var82_61) break block110;
                                                                                                                }
                                                                                                                ** GOTO lbl309
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v48) {
                                                                                                                throw new RuntimeException();
                                                                                                            }
                                                                                                            v49 = 0.5f;
                                                                                                            break block111;
                                                                                                        }
                                                                                                        catch (NoWhenBranchMatchedException v50) {
                                                                                                            throw new RuntimeException();
                                                                                                        }
                                                                                                    }
                                                                                                    v49 = 1.0f;
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        v41.A(v43, v44, v45, v46, v47, v49);
                                                                                                        if (var73_49 == null) break block112;
lbl309:
                                                                                                        // WatermarkWidget sources

                                                                                                        v51 = NameTags.U;
                                                                                                        v52 = var1Fixall.getContext().getMatrices();
                                                                                                        v53 = v52;
                                                                                                        8249588253711440483L ^ var2_2;
                                                                                                        Intrinsics.checkNotNullExpressionValue(v52, "pose(...)");
                                                                                                        v54 = var80_59 - (float)WatermarkWidget;
                                                                                                        v55 = (float)(var77_52.y - (double)13.0f);
                                                                                                        v56 = var79_58 + (float)4;
                                                                                                        v57 = 12.0f;
                                                                                                        if (!var82_61) break block113;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v58) {
                                                                                                        throw new RuntimeException();
                                                                                                    }
                                                                                                    v59 = 0.5f;
                                                                                                    break block114;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v60) {
                                                                                                    throw new RuntimeException();
                                                                                                }
                                                                                            }
                                                                                            v59 = 1.0f;
                                                                                        }
                                                                                        v51.A(v53, v54, v55, v56, v57, v59);
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            v61 = ReflectionUtil61.R(var17_14);
                                                                                            v62 = var74_48.getMatrices();
                                                                                            8249588253711440483L ^ var2_2;
                                                                                            Intrinsics.checkNotNullExpressionValue(v62, "pose(...)");
                                                                                            524424329320515123L ^ var2_2;
                                                                                            LambdaFn10.X(v61, v62, var78_57, var80_59, (float)var77_52.y - 13.0f, new Color(-1), false, 0, 96, var9_7, null);
                                                                                            v63 = this;
                                                                                            if (var73_49 != null) break block115;
                                                                                            if (v63.Y((short)var14_11, var15_12, var16_13) == EnumHolder147.Number) break block116;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v64) {
                                                                                            throw new RuntimeException();
                                                                                        }
                                                                                        var74_48.getMatrices().pushMatrix();
                                                                                        this.a(var77_52.x, var77_52.y, var56_41, var74_48, (PlayerEntity)var76_50, (float)var76_50.getAttributeValue(EntityAttributes.MAX_HEALTH), MathHelper.ceil((float)var76_50.getHealth()), MathHelper.ceil((float)var76_50.getAbsorptionAmount()));
                                                                                        var74_48.getMatrices().popMatrix();
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v65) {
                                                                                        throw new RuntimeException();
                                                                                    }
                                                                                }
                                                                                v63 = this;
                                                                            }
                                                                            if (v63.h(var62_44)) {
                                                                                5585207229795505581L ^ var2_2;
                                                                                var81_60 -= this.M(var11_8, var74_48, (float)var77_52.x, (float)(var77_52.y + (double)var81_60 - (double)55), (char)var12_9, (PlayerEntity)var76_50, (short)var13_10);
                                                                            }
                                                                            7026766532268097757L ^ var2_2;
                                                                            Intrinsics.checkNotNullExpressionValue(var76_50.getMainHandStack().getItem(), "getItem(...)");
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    v66 = this.k(var21_16);
                                                                                                    if (var73_49 != null) break block117;
                                                                                                    if (!v66) break block118;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v67) {
                                                                                                    throw new RuntimeException();
                                                                                                }
                                                                                                v68 = Mc.H((short)((short)var40_30), (short)((short)var41_31), (int)var42_32).currentScreen;
                                                                                                if (var73_49 != null) break block119;
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v69) {
                                                                                                throw new RuntimeException();
                                                                                            }
                                                                                            if (v68 != null) break block118;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v70) {
                                                                                            throw new RuntimeException();
                                                                                        }
                                                                                        var74_48.getMatrices().translate((float)var77_52.x - 97.0f, (float)var77_52.y + var81_60 - 20.0f);
                                                                                        v71 = this;
                                                                                        v72 = var74_48;
                                                                                        v73 = var83_62 instanceof BlockItem;
                                                                                        if (var73_49 != null) break block120;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v74) {
                                                                                        throw new RuntimeException();
                                                                                    }
                                                                                    if (!v73) break block121;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v75) {
                                                                                    throw new RuntimeException();
                                                                                }
                                                                                v73 = ((BlockItem)var83_62).getBlock() instanceof ShulkerBoxBlock;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v76) {
                                                                                throw new RuntimeException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            if (!v73) break block121;
                                                                            v77 = var76_50.getMainHandStack();
                                                                            break block122;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v78) {
                                                                            throw new RuntimeException();
                                                                        }
                                                                    }
                                                                    v77 = var76_50.getOffHandStack();
                                                                }
                                                                var84_65 = v77;
                                                                Intrinsics.checkNotNull(var84_65);
                                                                v71.A(v72, var7_6, var84_65);
                                                                var74_48.getMatrices().translate(-((float)var77_52.x - 97.0f), -((float)var77_52.y + var81_60 - 20.0f));
                                                            }
                                                            v68 = Mc.H((short)((short)var40_30), (short)((short)var41_31), (int)var42_32).currentScreen;
                                                        }
                                                        v66 = v68 instanceof ChatScreen;
                                                    }
                                                    try {
                                                        try {
                                                            if (var73_49 != null) break block123;
                                                            if (!v66) {
                                                            }
                                                            ** GOTO lbl501
                                                        }
                                                        catch (NoWhenBranchMatchedException v79) {
                                                            throw new RuntimeException();
                                                        }
                                                        v66 = Mc.H((short)((short)var40_30), (short)((short)var41_31), (int)var42_32).currentScreen instanceof WidgetEditorScreen;
                                                    }
                                                    catch (NoWhenBranchMatchedException v80) {
                                                        throw new RuntimeException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var73_49 != null) break block124;
                                                        if (!v66) {
                                                        }
                                                        ** GOTO lbl501
                                                    }
                                                    catch (NoWhenBranchMatchedException v81) {
                                                        throw new RuntimeException();
                                                    }
                                                    cfr_temp_0 = NameTags.R.a() - 0.0f;
                                                    v66 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                }
                                                catch (NoWhenBranchMatchedException v82) {
                                                    throw new RuntimeException();
                                                }
                                            }
                                            try {
                                                if (var73_49 != null) break block125;
                                                if (v66) break block126;
                                            }
                                            catch (NoWhenBranchMatchedException v83) {
                                                throw new RuntimeException();
                                            }
                                            v66 = true;
                                            break block125;
                                        }
                                        v66 = false;
                                    }
                                    try {
                                        if (v66) break block127;
lbl501:
                                        // 3 sources

                                        v84 = var74_48.getMatrices();
                                        8249588253711440483L ^ var2_2;
                                        Intrinsics.checkNotNullExpressionValue(v84, "pose(...)");
                                        8061648395916098076L ^ var2_2;
                                        Icon.J(NameTags.o, (Matrix3x2f)v84, (double)var80_59 - 18.0, var77_52.y - 16.0, 0.0f, 0.0f, null, null, NameTags.R.a(), var23_17, 120, null);
                                    }
                                    catch (NoWhenBranchMatchedException v85) {
                                        throw new RuntimeException();
                                    }
                                }
                                var74_48.getMatrices().popMatrix();
                                if (var73_49 == null) continue;
                            }
                            v17 = this.W(var58_42);
                        }
                        try {
                            try {
                                if (var73_49 != null) break block128;
                                if (!v17) break block129;
                            }
                            catch (NoWhenBranchMatchedException v86) {
                                throw new RuntimeException();
                            }
                            this.R(var74_48, var19_15);
                        }
                        catch (NoWhenBranchMatchedException v87) {
                            throw new RuntimeException();
                        }
                    }
                    try {
                        v88 = this;
                        if (var73_49 != null) break block130;
                        v17 = v88.c(var64_45, (short)var66_46);
                    }
                    catch (NoWhenBranchMatchedException v89) {
                        throw new RuntimeException();
                    }
                }
                if (!v17) break block131;
                v88 = this;
            }
            v88.e(var74_48, var54_40);
        }
        v90 = var74_48.getMatrices();
        8249588253711440483L ^ var2_2;
        Intrinsics.checkNotNullExpressionValue(v90, "pose(...)");
        var69_55 = true;
        var70_56 = this.C(var25_18, var26_19, (byte)var27_20);
        var71_67 = this.U(var67_47);
        var72_68 = v90;
        NameTags.U.b(var52_39, var72_68, var71_67, var70_56, var69_55);
        v91 = var74_48.getMatrices();
        8249588253711440483L ^ var2_2;
        Intrinsics.checkNotNullExpressionValue(v91, "pose(...)");
        var69_55 = true;
        var70_56 = this.d(var28_21);
        var71_67 = this.G(var33_25);
        var72_68 = v91;
        NameTags.J.b(var52_39, var72_68, var71_67, var70_56, var69_55);
        ReflectionUtil61.R(var17_14).d(var45_34);
        ReflectionUtil61.D(var43_33).d(var45_34);
    }

    @Flow
    private final void u(InputEvent inputEvent) {
        block20: {
            int n10;
            int n11;
            int n12;
            long l10;
            long l11;
            block22: {
                InputEvent inputEvent2;
                CallSite callSite;
                long l12;
                long l13;
                long l14;
                block21: {
                    boolean bl2;
                    int n13;
                    int n14;
                    int n15;
                    block18: {
                        block19: {
                            long l15 = l11 = f ^ 0x6E903B21A44AL;
                            l14 = l15 ^ 0x4D9010DDFCC1L;
                            l10 = l15 ^ 0x4059E2DDC65DL;
                            l13 = l15 ^ 0x3420ECDDC1FCL;
                            long l16 = l15 ^ 0x5426BEC78390L;
                            n15 = (int)(l16 >>> 48);
                            n14 = (int)(l16 << 16 >>> 48);
                            n13 = (int)(l16 << 32 >>> 32);
                            long l17 = l15 ^ 0x170DB91F27A5L;
                            n12 = (int)(l17 >>> 32);
                            n11 = (int)(l17 << 32 >>> 48);
                            n10 = (int)(l17 << 48 >>> 48);
                            l12 = l15 ^ 0x41BE628692FAL;
                            callSite = ReflectionInterop.a("A", (long)-1086080881351558886L, (long)l11);
                            try {
                                bl2 = StringsKt.isBlank(c);
                                if (callSite != null) break block18;
                                if (bl2) break block19;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new RuntimeException();
                            }
                            bl2 = true;
                            break block18;
                        }
                        bl2 = false;
                    }
                    try {
                        try {
                            try {
                                try {
                                    if (!bl2 || !(Mc.H((short)((short)n15), (short)((short)n14), (int)n13).currentScreen instanceof ChatScreen)) break block20;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new RuntimeException();
                                }
                                inputEvent2 = inputEvent;
                                if (callSite != null) break block21;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new RuntimeException();
                            }
                            if (inputEvent2.getAction() != InputEvent.Action.Press) break block20;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new RuntimeException();
                        }
                        inputEvent2 = inputEvent;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new RuntimeException();
                    }
                }
                try {
                    boolean bl3;
                    block23: {
                        try {
                            try {
                                try {
                                    if (inputEvent2.getDevice() != InputEvent.Device.Mouse) break block20;
                                    bl3 = EntityUtil02.n.p(l12, c);
                                    if (callSite != null) break block22;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new RuntimeException();
                                }
                                if (!bl3) break block23;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new RuntimeException();
                            }
                            EntityUtil02.ReflectionUtil98.s(l14, c);
                            long cfr_ignored_0 = 0x30AA64DE66486D5EL ^ l11;
                            ItemUtil07.F(this, n12, n11, Formatting.RED + c + Formatting.GRAY + " " + ItemUtil07.r(this, "removed", new Object[0], false, 4, l10, null), false, WatermarkWidget, null, n10);
                            if (callSite == null) break block20;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new RuntimeException();
                        }
                    }
                    bl3 = EntityUtil02.n.P(l13, c);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new RuntimeException();
                }
            }
            long cfr_ignoredFixall = 0x3DC40BE8A60FBAADL ^ l11;
            ItemUtil07.F(this, n12, n11, Formatting.GREEN + c + Formatting.GRAY + " " + ItemUtil07.r(this, "added", new Object[0], false, 4, l10, null), false, WatermarkWidget, null, n10);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final float c(int var1Fixall, PlayerEntity var2_2, DrawContext var3_3, short var4_4, double var5_5, double var7_6, short var9_7) {
        block74: {
            block57: {
                block55: {
                    block56: {
                        EnumHolder135 = var10_8 = ((long)var1Fixall << 32 | (long)var4_4 << 48 >>> 32 | (long)var9_7 << 48 >>> 48) ^ NameTags.f;
                        var12_9 = EnumHolder135 ^ 115494743943744L;
                        var14_10 = EnumHolder135 ^ 111157946983359L;
                        Proxy = EnumHolder135 ^ 47103401215462L;
                        var16_11 = (int)(Proxy >>> 48);
                        var17_12 = (int)(Proxy << 16 >>> 32);
                        var18_13 = (int)(Proxy << 48 >>> 48);
                        var19_14 = EnumHolder135 ^ 114712040747009L;
                        ShaderManager = EnumHolder135 ^ 114754094329984L;
                        var21_15 = (int)(ShaderManager >>> 48);
                        var22_16 = (int)(ShaderManager << 16 >>> 48);
                        var23_17 = (int)(ShaderManager << 32 >>> 32);
                        var24_18 = EnumHolder135 ^ 96938425334961L;
                        var26_19 = EnumHolder135 ^ 70048147324058L;
                        var28_20 = EnumHolder135 ^ 1472158140303L;
                        var31_21 = new ArrayList<Object>();
                        var30_22 = ReflectionInterop.a("A", (long)287468731053017610L, (long)var10_8);
                        var32_23 = 0.0f;
                        try {
                            try {
                                Internal36 = this.H(var12_9);
                                ReflectionUtil156 = EnumHolder48.Durability;
                                if (var30_22 != null) break block55;
                                if (Internal36 == ReflectionUtil156) break block56;
                            }
                            catch (NoWhenBranchMatchedException EnumHolder136) {
                                throw new RuntimeException();
                            }
                            var31_21.add(var2_2.getOffHandStack());
                        }
                        catch (NoWhenBranchMatchedException EnumHolder137) {
                            throw new RuntimeException();
                        }
                    }
                    try {
                        var31_21.add(EntityUtil31.V(var2_2, var26_19).get(0));
                        var31_21.add(EntityUtil31.V(var2_2, var26_19).get(1));
                        var31_21.add(EntityUtil31.V(var2_2, var26_19).get(WatermarkWidget));
                        var31_21.add(EntityUtil31.V(var2_2, var26_19).get(3));
                        if (var30_22 != null) break block57;
                        Internal36 = this.H(var12_9);
                        ReflectionUtil156 = EnumHolder48.Durability;
                    }
                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                        throw new RuntimeException();
                    }
                }
                try {
                    if (Internal36 != ReflectionUtil156) {
                        var31_21.add(var2_2.getMainHandStack());
                    }
                }
                catch (NoWhenBranchMatchedException RenderUtil08) {
                    throw new RuntimeException();
                }
                var3_3.getMatrices().pushMatrix();
            }
            var33_24 = 0.0f;
            if (this.H(var12_9) == EnumHolder48.None) break block74;
            ItemUtil10 = var31_21.iterator();
            Intrinsics.checkNotNullExpressionValue(ItemUtil10, (String)NameTags.b("i", (int)4163, (long)(2028542952927249940L ^ var10_8)));
            var34_25 = ItemUtil10;
            block44: while (true) {
                v10 = var34_25.hasNext();
                block45: while (v10) {
                    block58: {
                        block59: {
                            block70: {
                                block71: {
                                    block69: {
                                        block61: {
                                            block64: {
                                                block67: {
                                                    block66: {
                                                        block68: {
                                                            block65: {
                                                                block62: {
                                                                    block63: {
                                                                        block60: {
                                                                            var35_26 = (ItemStack)var34_25.next();
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (var30_22 != null) break block58;
                                                                                        if (var35_26.isEmpty()) break block59;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v11) {
                                                                                        throw new RuntimeException();
                                                                                    }
                                                                                    if (this.H(var12_9) != EnumHolder48.Full) break block60;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v12) {
                                                                                    throw new RuntimeException();
                                                                                }
                                                                                var3_3.getMatrices().pushMatrix();
                                                                                var3_3.getMatrices().translate((float)var5_5 - 55.0f + var33_24, (float)var7_6 - 33.0f);
                                                                                var3_3.getMatrices().scale(1.1f, 1.1f);
                                                                                var3_3.drawItem(var35_26, 0, 0);
                                                                                var3_3.drawStackOverlay(Mc.H((short)((short)var21_15), (short)((short)var22_16), (int)var23_17).textRenderer, var35_26, 0, 0);
                                                                                var3_3.getMatrices().popMatrix();
                                                                                if (var30_22 == null) break block61;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v13) {
                                                                                throw new RuntimeException();
                                                                            }
                                                                        }
                                                                        var36_27 = var35_26.getMaxDamage() - var35_26.getDamage();
                                                                        var37_29 = (int)(var36_27 / (float)var35_26.getMaxDamage() * 100.0f);
                                                                        try {
                                                                            try {
                                                                                v14 /* !! */  = var37_29;
                                                                                v15 /* !! */  = NameTags.c("k", (int)6125, (long)(3954256459407324280L ^ var10_8));
                                                                                v16 = var30_22;
                                                                                if (var1Fixall >= 0) {
                                                                                    if (v16 != null) break block62;
                                                                                    if (v14 /* !! */  >= v15 /* !! */ ) break block63;
                                                                                }
                                                                                ** GOTO lbl144
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v17) {
                                                                                throw new RuntimeException();
                                                                            }
                                                                            v18 = Color.RED;
                                                                            break block64;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v19) {
                                                                            throw new RuntimeException();
                                                                        }
                                                                    }
                                                                    v14 /* !! */  = (int)NameTags.c("k", (int)5544, (long)(7784496036882839093L ^ var10_8));
                                                                    v15 /* !! */  = (CallSite)var37_29;
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (var4_4 >= 0) break block65;
                                                                            v16 = var30_22;
lbl144:
                                                                            // WatermarkWidget sources

                                                                            if (v16 != null) break block65;
                                                                            if (v14 /* !! */  > v15 /* !! */ ) break block66;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v20) {
                                                                            throw new RuntimeException();
                                                                        }
                                                                        v14 /* !! */  = var37_29;
                                                                        if (var30_22 != null) break block67;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v21) {
                                                                        throw new RuntimeException();
                                                                    }
                                                                    v15 /* !! */  = NameTags.c("k", (int)13728, (long)(7602368653727520315L ^ var10_8));
                                                                }
                                                                catch (NoWhenBranchMatchedException v22) {
                                                                    throw new RuntimeException();
                                                                }
                                                            }
                                                            try {
                                                                if (v14 /* !! */  >= v15 /* !! */ ) break block68;
                                                                v14 /* !! */  = 1;
                                                                break block67;
                                                            }
                                                            catch (NoWhenBranchMatchedException v23) {
                                                                throw new RuntimeException();
                                                            }
                                                        }
                                                        v14 /* !! */  = 0;
                                                        break block67;
                                                    }
                                                    v14 /* !! */  = 0;
                                                }
                                                try {
                                                    v18 = v14 /* !! */  != 0 ? Color.YELLOW : Color.GREEN;
                                                }
                                                catch (NoWhenBranchMatchedException v24) {
                                                    throw new RuntimeException();
                                                }
                                            }
                                            var38_30 = v18;
                                            v25 = ReflectionUtil61.D(var28_20);
                                            v26 = var3_3.getMatrices();
                                            Intrinsics.checkNotNullExpressionValue(v26, (String)NameTags.b("i", (int)23685, (long)(8249554896381643425L ^ var10_8)));
                                            v27 = var37_29 + "%";
                                            v28 = (float)var5_5 - 35.0f + var33_24;
                                            v29 = (float)var7_6 - 22.0f;
                                            Intrinsics.checkNotNull(var38_30);
                                            LambdaFn10.X(v25, v26, v27, v28, v29, (Color)var38_30, false, 0, (int)NameTags.c("k", (int)13695, (long)(524391801724196593L ^ var10_8)), var19_14, null);
                                        }
                                        var36_27 = 0.0f;
                                        Intrinsics.checkNotNullExpressionValue(EnchantmentHelper.getEnchantments((ItemStack)var35_26), (String)NameTags.b("i", (int)19928, (long)(5048225841453603786L ^ var10_8)));
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        v30 = var30_22;
                                                        if (var4_4 >= 0) continue block44;
                                                        if (v30 != null) break block58;
                                                        if (!this.P(var14_10)) break block59;
                                                    }
                                                    catch (NoWhenBranchMatchedException v31) {
                                                        throw new RuntimeException();
                                                    }
                                                    v32 = this.M(var24_18);
                                                    v33 = var30_22;
                                                    if (var9_7 >= 0) {
                                                        if (v33 != null) break block69;
                                                    }
                                                    ** GOTO lbl237
                                                }
                                                catch (NoWhenBranchMatchedException v34) {
                                                    throw new RuntimeException();
                                                }
                                                if (!v32) break block70;
                                            }
                                            catch (NoWhenBranchMatchedException v35) {
                                                throw new RuntimeException();
                                            }
                                            v32 = Intrinsics.areEqual(var35_26, var2_2.getOffHandStack());
                                        }
                                        catch (NoWhenBranchMatchedException v36) {
                                            throw new RuntimeException();
                                        }
                                    }
                                    try {
                                        try {
                                            v33 = var30_22;
lbl237:
                                            // WatermarkWidget sources

                                            if (v33 != null) break block71;
                                            if (v32) break block70;
                                        }
                                        catch (NoWhenBranchMatchedException v37) {
                                            throw new RuntimeException();
                                        }
                                        v32 = Intrinsics.areEqual(var35_26, var2_2.getMainHandStack());
                                    }
                                    catch (NoWhenBranchMatchedException v38) {
                                        throw new RuntimeException();
                                    }
                                }
                                if (!v32) break block59;
                            }
                            var38_30 = NameTags.x.keySet().iterator();
                            block46: while (true) {
                                v39 = var38_30.hasNext();
                                while (v39 != 0) {
                                    block73: {
                                        block72: {
                                            var39_31 = (RegistryKey)var38_30.next();
                                            try {
                                                v40 /* !! */  = var37_28.getEnchantments();
                                                v41 /* !! */  = var30_22;
                                                if (var4_4 <= 0) {
                                                    if (v41 /* !! */  != null) break block72;
                                                    v41 /* !! */  = ((Registry)Mc.i((char)var16_11, var17_12, (short)var18_13).getRegistryManager().getOptional(var39_31.getRegistryRef()).get()).getEntry(var39_31.getValue()).get();
                                                }
                                                v10 = v40 /* !! */ .contains(v41 /* !! */ );
                                                if (var30_22 != null || var4_4 > 0) continue block45;
                                            }
                                            catch (NoWhenBranchMatchedException v42) {
                                                throw new RuntimeException();
                                            }
                                            if (!v10) continue block46;
                                            v40 /* !! */  = NameTags.x.get(var39_31);
                                        }
                                        var40_32 = (String)v40 /* !! */ ;
                                        var41_33 = var37_28.getLevel((RegistryEntry)((Registry)Mc.i((char)var16_11, var17_12, (short)var18_13).getRegistryManager().getOptional(var39_31.getRegistryRef()).get()).getEntry(var39_31.getValue()).get());
                                        var42_34 = var40_32 + var41_33;
                                        v43 = ReflectionUtil61.D(var28_20);
                                        v44 = var3_3.getMatrices();
                                        Intrinsics.checkNotNullExpressionValue(v44, (String)NameTags.b("i", (int)23685, (long)(8249554896381643425L ^ var10_8)));
                                        LambdaFn10.X(v43, v44, var42_34, (float)var5_5 - 50.0f + var33_24, (float)var7_6 - (float)NameTags.c("k", (int)30892, (long)(4504679064758688609L ^ var10_8)) + var36_27, new Color(-1), false, 0, (int)NameTags.c("k", (int)13695, (long)(524391801724196593L ^ var10_8)), var19_14, null);
                                        var36_27 -= 8.0f;
                                        try {
                                            if (var9_7 < 0) break block73;
                                            v45 = var32_23;
                                            if (var30_22 != null) break block73;
                                            cfr_temp_0 = v45 - var36_27;
                                            v39 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                            if (var1Fixall <= 0) continue;
                                            if (v39 <= 0) continue block46;
                                        }
                                        catch (NoWhenBranchMatchedException v46) {
                                            throw new RuntimeException();
                                        }
                                        v45 = var32_23 = var36_27;
                                    }
                                    if (var30_22 != null) break block46;
                                    continue block46;
                                }
                                break;
                            }
                        }
                        var33_24 += 18.0f;
                        if (var9_7 <= 0) break block44;
                    }
                    v30 = var30_22;
                    if (v30 == null) continue block44;
                }
                break;
            }
        }
        return var32_23;
    }

    /*
     * Exception decompiling
     */
    private final String E(long var1Fixall, PlayerEntity var3_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [3[TRYBLOCK]], but top level block is 13[SWITCH]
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
     */
    private final void R(DrawContext var1Fixall, long var2_2) {
        EnumHolder135 = var2_2 = NameTags.f ^ var2_2;
        Proxy = EnumHolder135 ^ 36684311033271L;
        var4_3 = (int)(Proxy >>> 48);
        var5_4 = (int)(Proxy << 16 >>> 32);
        var6_5 = (int)(Proxy << 48 >>> 48);
        var7_6 = EnumHolder135 ^ 109806683422800L;
        var9_7 = EnumHolder135 ^ 12027144855351L;
        var11_8 = EnumHolder135 ^ 54243014346761L;
        var13_9 = EnumHolder135 ^ 66434109011852L;
        var15_10 = EnumHolder135 ^ 70067009229449L;
        var18_11 = EntityUtil28.o.G().iterator();
        var17_12 = ReflectionInterop.a("A", (long)-5499949836375541157L, (long)var2_2);
        block18: while (true) {
            ShaderManager = var18_11.hasNext();
            while (ShaderManager) {
                block29: {
                    block32: {
                        block33: {
                            block30: {
                                block31: {
                                    block27: {
                                        block28: {
                                            block25: {
                                                block26: {
                                                    block24: {
                                                        var19_13 = (BlockEntity)var18_11.next();
                                                        ShaderManager = var19_13 instanceof MobSpawnerBlockEntity;
                                                        if (var17_12 != null) continue;
                                                        if (!ShaderManager) continue block18;
                                                        var20_14 = RenderUtil.E.F((double)((MobSpawnerBlockEntity)var19_13).getPos().getX() + 0.5, (double)((MobSpawnerBlockEntity)var19_13).getPos().getY() + (double)1.5f, var15_10, (double)((MobSpawnerBlockEntity)var19_13).getPos().getZ() + 0.5);
                                                        if (var2_2 > 0L && var20_14 == null) continue block18;
                                                        try {
                                                            try {
                                                                Internal36 = ((MobSpawnerBlockEntity)var19_13).getLogic();
                                                                if (var2_2 <= 0L || var17_12 != null) break block24;
                                                                if (Internal36 != null) {
                                                                }
                                                                ** GOTO lbl53
                                                            }
                                                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                                throw new RuntimeException();
                                                            }
                                                            Internal36 = ((MobSpawnerBlockEntity)var19_13).getLogic();
                                                        }
                                                        catch (NoWhenBranchMatchedException EnumHolder136) {
                                                            throw new RuntimeException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            EnumHolder137 = Internal36.getRenderedEntity((World)Mc.i((char)var4_3, var5_4, (short)var6_5), ((MobSpawnerBlockEntity)var19_13).getPos());
                                                            if (var17_12 != null) break block25;
                                                            if (EnumHolder137 != null) break block26;
                                                        }
                                                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                            throw new RuntimeException();
                                                        }
lbl53:
                                                        // WatermarkWidget sources

                                                        if (var17_12 == null) continue block18;
                                                    }
                                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                                        throw new RuntimeException();
                                                    }
                                                }
                                                ItemUtil10 = ((MobSpawnerBlockEntity)var19_13).getLogic().getRenderedEntity((World)Mc.i((char)var4_3, var5_4, (short)var6_5), ((MobSpawnerBlockEntity)var19_13).getPos());
                                                EnumHolder137 = ItemUtil10;
                                                Intrinsics.checkNotNull(ItemUtil10);
                                            }
                                            v10 = EnumHolder137.getName().getString();
                                            var23_18 = NameTags.b("i", (int)8429, (long)(8560791794250958482L ^ var2_2));
                                            var24_19 = new Object[]{Float.valueOf((float)((MobSpawnerBlockEntity)var19_13).getLogic().spawnDelay / 20.0f)};
                                            v11 = String.format((String)var23_18, Arrays.copyOf(var24_19, var24_19.length));
                                            Intrinsics.checkNotNullExpressionValue(v11, (String)NameTags.b("i", (int)17969, (long)(1390628022312869914L ^ var2_2)));
                                            var21_15 = v10 + " " + v11 + "s";
                                            try {
                                                cfr_temp_0 = ((MobSpawnerBlockEntity)var19_13).getLogic().getRotation() - ((MobSpawnerBlockEntity)var19_13).getLogic().getLastRotation();
                                                v12 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                if (var17_12 != null) break block27;
                                                if (v12 != false) break block28;
                                            }
                                            catch (NoWhenBranchMatchedException v13) {
                                                throw new RuntimeException();
                                            }
                                            v12 = (double)true;
                                            break block27;
                                        }
                                        v12 = (double)false;
                                    }
                                    try {
                                        try {
                                            if (var2_2 >= 0L) {
                                                if (v12 == false) break block29;
                                                cfr_tempFixall = ((MobSpawnerBlockEntity)var19_13).getLogic().getRotation() - 0.0;
                                                v12 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                            }
                                            if (var17_12 != null) break block30;
                                        }
                                        catch (NoWhenBranchMatchedException v14) {
                                            throw new RuntimeException();
                                        }
                                        if (v12 != false) break block31;
                                    }
                                    catch (NoWhenBranchMatchedException v15) {
                                        throw new RuntimeException();
                                    }
                                    v12 = (double)true;
                                    break block30;
                                }
                                v12 = (double)false;
                            }
                            try {
                                try {
                                    if (var2_2 >= 0L) {
                                        if (v12 == false) break block29;
                                        cfr_temp_2 = (float)((MobSpawnerBlockEntity)var19_13).getLogic().spawnDelay / 20.0f - 1.0f;
                                        v12 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                    }
                                    if (var17_12 != null) break block32;
                                }
                                catch (NoWhenBranchMatchedException v16) {
                                    throw new RuntimeException();
                                }
                                if (v12 != false) break block33;
                            }
                            catch (NoWhenBranchMatchedException v17) {
                                throw new RuntimeException();
                            }
                            v12 = (double)true;
                            break block32;
                        }
                        v12 = (double)false;
                    }
                    if (v12 != false) {
                        v18 = ((MobSpawnerBlockEntity)var19_13).getLogic().getRenderedEntity((World)Mc.i((char)var4_3, var5_4, (short)var6_5), ((MobSpawnerBlockEntity)var19_13).getPos());
                        Intrinsics.checkNotNull(v18);
                        var21_15 = v18.getName().getString() + (String)NameTags.b("i", (int)31953, (long)(6439513791613311677L ^ var2_2));
                    }
                }
                var22_16 = ReflectionUtil61.R(var11_8).e(var9_7, var21_15);
                var23_17 = (float)(var20_14.x + (double)((float)(var20_14.z - var20_14.x) / WatermarkWidget.0f) - (double)(var22_16 / (float)WatermarkWidget));
                v19 = var1Fixall.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v19, (String)NameTags.b("i", (int)23685, (long)(8249545524324416240L ^ var2_2)));
                ReflectionUtil86.W(NameTags.U, v19, var13_9, var23_17 - (float)WatermarkWidget, (float)(var20_14.y - (double)13.0f), var22_16 + (float)4, 11.0f, 0.0f, (int)NameTags.c("k", (int)11734, (long)(4562381850024574534L ^ var2_2)), null);
                v20 = ReflectionUtil61.R(var11_8);
                v21 = var1Fixall.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v21, (String)NameTags.b("i", (int)23685, (long)(8249545524324416240L ^ var2_2)));
                LambdaFn10.X(v20, v21, var21_15, var23_17, (float)var20_14.y - 12.5f, new Color(-1), false, 0, (int)NameTags.c("k", (int)5525, (long)(7324436697530058346L ^ var2_2)), var7_6, null);
                if (var17_12 == null) continue block18;
            }
            if (var2_2 > 0L) break;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void e(DrawContext var1Fixall, long var2_2) {
        EnumHolder135 = var2_2 = NameTags.f ^ var2_2;
        Proxy = EnumHolder135 ^ 87250918554660L;
        var4_3 = (int)(Proxy >>> 48);
        var5_4 = (int)(Proxy << 16 >>> 32);
        var6_5 = (int)(Proxy << 48 >>> 48);
        var7_6 = EnumHolder135 ^ 1184358174244L;
        var9_7 = EnumHolder135 ^ 15229267102147L;
        var11_8 = EnumHolder135 ^ 111015289165476L;
        var13_9 = EnumHolder135 ^ 104809630286234L;
        var15_10 = EnumHolder135 ^ 90625657912863L;
        var18_11 = Mc.i((char)var4_3, var5_4, (short)var6_5).getEntities().iterator();
        var17_12 = ReflectionInterop.a("A", (long)-414561221295180856L, (long)var2_2);
        while (true) {
            block56: {
                block54: {
                    block55: {
                        block47: {
                            block53: {
                                block52: {
                                    block51: {
                                        block48: {
                                            block50: {
                                                block49: {
                                                    block44: {
                                                        block45: {
                                                            block46: {
                                                                if (!var18_11.hasNext()) break block56;
                                                                ShaderManager = var18_11.next();
                                                                Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)NameTags.b("i", (int)31749, (long)(1093436597578486771L ^ var2_2)));
                                                                var19_13 = (Entity)ShaderManager;
                                                                var20_14 = "";
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                Internal36 = var19_13 instanceof ProjectileEntity;
                                                                                ReflectionUtil156 = var17_12;
                                                                                if (var2_2 < 0L) ** GOTO lbl78
                                                                                if (ReflectionUtil156 != null) break block44;
                                                                                if (Internal36) {
                                                                                }
                                                                                ** GOTO lbl67
                                                                            }
                                                                            catch (NoWhenBranchMatchedException EnumHolder136) {
                                                                                throw new RuntimeException();
                                                                            }
                                                                            if (var2_2 < 0L) break block45;
                                                                            EnumHolder137 = ((ProjectileEntity)var19_13).getOwner();
                                                                            if (var17_12 != null) break block46;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                            throw new RuntimeException();
                                                                        }
                                                                        if (EnumHolder137 == null) break block47;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                        throw new RuntimeException();
                                                                    }
                                                                    ItemUtil10 = ((ProjectileEntity)var19_13).getOwner();
                                                                    EnumHolder137 = ItemUtil10;
                                                                    Intrinsics.checkNotNull(ItemUtil10);
                                                                }
                                                                catch (NoWhenBranchMatchedException v10) {
                                                                    throw new RuntimeException();
                                                                }
                                                            }
                                                            v11 = EnumHolder137.getDisplayName();
                                                            Intrinsics.checkNotNull(v11);
                                                            v12 = v11.getString();
                                                            Intrinsics.checkNotNullExpressionValue(v12, (String)NameTags.b("i", (int)27623, (long)(5158307535680259159L ^ var2_2)));
                                                            var20_14 = v12;
                                                        }
                                                        try {
                                                            if (var2_2 < 0L || var17_12 == null) break block47;
lbl67:
                                                            // WatermarkWidget sources

                                                            Internal36 = var19_13 instanceof HorseEntity;
                                                        }
                                                        catch (NoWhenBranchMatchedException v13) {
                                                            throw new RuntimeException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                ReflectionUtil156 = var17_12;
lbl78:
                                                                // WatermarkWidget sources

                                                                if (var2_2 <= 0L) ** GOTO lbl122
                                                                if (ReflectionUtil156 != null) break block48;
                                                                if (Internal36) {
                                                                }
                                                                ** GOTO lbl110
                                                            }
                                                            catch (NoWhenBranchMatchedException v14) {
                                                                throw new RuntimeException();
                                                            }
                                                            if (var2_2 <= 0L || (v15 = ((HorseEntity)var19_13).getOwner()) == null) break block49;
                                                        }
                                                        catch (NoWhenBranchMatchedException v16) {
                                                            throw new RuntimeException();
                                                        }
                                                        v17 = v15.getUuid();
                                                        break block50;
                                                    }
                                                    catch (NoWhenBranchMatchedException v18) {
                                                        throw new RuntimeException();
                                                    }
                                                }
                                                v17 = null;
                                            }
                                            if (v17 == null) break block47;
                                            v19 = ((HorseEntity)var19_13).getOwner();
                                            Intrinsics.checkNotNull(v19);
                                            v20 = v19.getUuid().toString();
                                            Intrinsics.checkNotNullExpressionValue(v20, (String)NameTags.b("i", (int)17489, (long)(8261496812100479874L ^ var2_2)));
                                            var20_14 = v20;
                                            try {
                                                if (var2_2 < 0L || var17_12 == null) break block47;
lbl110:
                                                // WatermarkWidget sources

                                                Internal36 = var19_13 instanceof TameableEntity;
                                            }
                                            catch (NoWhenBranchMatchedException v21) {
                                                throw new RuntimeException();
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    if (var2_2 < 0L) break block51;
                                                    ReflectionUtil156 = var17_12;
lbl122:
                                                    // WatermarkWidget sources

                                                    if (ReflectionUtil156 != null) break block51;
                                                    if (Internal36) {
                                                    }
                                                    ** GOTO lbl184
                                                }
                                                catch (NoWhenBranchMatchedException v22) {
                                                    throw new RuntimeException();
                                                }
                                                v23 = (TameableEntity)var19_13;
                                                v24 = var17_12;
                                                if (var2_2 > 0L) {
                                                    if (v24 != null) break block52;
                                                }
                                                ** GOTO lbl160
                                            }
                                            catch (NoWhenBranchMatchedException v25) {
                                                throw new RuntimeException();
                                            }
                                            Internal36 = v23.isTamed();
                                        }
                                        catch (NoWhenBranchMatchedException v26) {
                                            throw new RuntimeException();
                                        }
                                    }
                                    try {
                                        if (Internal36) {
                                            v23 = ((TameableEntity)var19_13).getOwner();
                                        }
                                        ** GOTO lbl184
                                    }
                                    catch (NoWhenBranchMatchedException v27) {
                                        throw new RuntimeException();
                                    }
                                }
                                try {
                                    try {
                                        v24 = var17_12;
lbl160:
                                        // WatermarkWidget sources

                                        if (v24 != null) break block53;
                                        if (v23 != null) {
                                        }
                                        ** GOTO lbl184
                                    }
                                    catch (NoWhenBranchMatchedException v28) {
                                        throw new RuntimeException();
                                    }
                                    v29 = ((TameableEntity)var19_13).getOwner();
                                    v23 = v29;
                                    Intrinsics.checkNotNull(v29);
                                }
                                catch (NoWhenBranchMatchedException v30) {
                                    throw new RuntimeException();
                                }
                            }
                            v31 = v23.getDisplayName();
                            Intrinsics.checkNotNull(v31);
                            v32 = v31.getString();
                            Intrinsics.checkNotNullExpressionValue(v32, (String)NameTags.b("i", (int)4504, (long)(2746407031200103977L ^ var2_2)));
                            var20_14 = v32;
                            try {
                                if (var2_2 <= 0L || var17_12 == null) break block47;
lbl184:
                                // 4 sources

                                if (var17_12 == null) continue;
                            }
                            catch (NoWhenBranchMatchedException v33) {
                                throw new RuntimeException();
                            }
                        }
                        try {
                            v34 = ((CharSequence)var20_14).length();
                            if (var17_12 != null) break block54;
                            if (v34 != 0) break block55;
                        }
                        catch (NoWhenBranchMatchedException v35) {
                            throw new RuntimeException();
                        }
                        v34 = 1;
                        break block54;
                    }
                    v34 = 0;
                }
                try {
                    if (v34 != 0 && var17_12 == null) continue;
                }
                catch (NoWhenBranchMatchedException v36) {
                    throw new RuntimeException();
                }
                var21_15 = RenderUtil.e(RenderUtil.E, var19_13, var7_6, 0.0f, WatermarkWidget, null);
                if (var21_15 == null) continue;
                var22_16 = Formatting.GRAY + (String)NameTags.b("i", (int)13641, (long)(4803595466709342867L ^ var2_2)) + Formatting.RESET + " " + var20_14;
                var23_17 = ReflectionUtil61.R(var13_9).e(var11_8, var22_16);
                var24_18 = (float)((var21_15.x + (double)((float)(var21_15.z - var21_15.x) / (float)WatermarkWidget) - (double)(var23_17 / (float)WatermarkWidget)) * (double)true);
                v37 = var1Fixall.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v37, (String)NameTags.b("i", (int)23685, (long)(8249516952135365475L ^ var2_2)));
                ReflectionUtil86.W(NameTags.U, v37, var15_10, var24_18 - (float)WatermarkWidget, (float)(var21_15.y - (double)13.0f), var23_17 + (float)4, 12.0f, 0.0f, (int)NameTags.c("k", (int)11734, (long)(4562348840966240213L ^ var2_2)), null);
                v38 = ReflectionUtil61.R(var13_9);
                v39 = var1Fixall.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v39, (String)NameTags.b("i", (int)23685, (long)(8249516952135365475L ^ var2_2)));
                LambdaFn10.X(v38, v39, var22_16, var24_18, (float)var21_15.y - 12.0f, new Color(-1), false, 0, (int)NameTags.c("k", (int)13695, (long)(524500156714528563L ^ var2_2)), var9_7, null);
                if (var17_12 == null) continue;
            }
            if (var2_2 > 0L) break;
        }
    }

    public final int r(long a10, @NotNull PlayerEntity entity) {
        int n10;
        block12: {
            ClientPlayNetworkHandler clientPlayNetworkHandler;
            block11: {
                block10: {
                    long l10 = (a10 = f ^ a10) ^ 0x12391F364960L;
                    int n11 = (int)(l10 >>> 48);
                    int n12 = (int)(l10 << 16 >>> 48);
                    int n13 = (int)(l10 << 32 >>> 32);
                    CallSite callSite = ReflectionInterop.a("A", (long)4187557306260763626L, (long)a10);
                    Intrinsics.checkNotNullParameter(entity, (String)((Object)NameTags.b("i", (int)2055, (long)(0x7CF0FBB295B16781L ^ a10))));
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            try {
                                if (callSite2 != null) break block10;
                                clientPlayNetworkHandler = Mc.H((short)n11, (short)n12, n13).getNetworkHandler();
                                if (clientPlayNetworkHandler == null) break block10;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new RuntimeException();
                            }
                            clientPlayNetworkHandler = clientPlayNetworkHandler.getPlayerListEntry(entity.getUuid());
                            if (a10 <= 0L) break block11;
                            clientPlayNetworkHandler = clientPlayNetworkHandler;
                            if (clientPlayNetworkHandler != null) break block11;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new RuntimeException();
                        }
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new RuntimeException();
                    }
                }
                return 0;
            }
            try {
                n10 = clientPlayNetworkHandler.getLatency();
                Object object = ReflectionInterop.a("A", (long)4210506652916268804L, (long)a10);
                if (a10 >= 0L) {
                    if (object != null) break block12;
                    object = new int[WatermarkWidget];
                }
                ReflectionInterop.a("A", (Object)object, (long)4218827632512227581L, (long)a10);
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new RuntimeException();
            }
        }
        return n10;
    }

    private final GameMode Z(long l10, PlayerEntity playerEntity) {
        GameMode gameMode;
        block6: {
            block5: {
                long l11 = (l10 = f ^ l10) ^ 0x40DD2B119F53L;
                int n10 = (int)(l11 >>> 48);
                int n11 = (int)(l11 << 16 >>> 48);
                int n12 = (int)(l11 << 32 >>> 32);
                try {
                    if (playerEntity == null) {
                        return null;
                    }
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new RuntimeException();
                }
                try {
                    if (l10 <= 0L) break block5;
                    ClientPlayNetworkHandler clientPlayNetworkHandler = Mc.H((short)n10, (short)n11, n12).getNetworkHandler();
                    Intrinsics.checkNotNull(clientPlayNetworkHandler);
                    PlayerListEntry playerListEntry = clientPlayNetworkHandler.getPlayerListEntry(playerEntity.getUuid());
                    if (playerListEntry == null) break block5;
                    gameMode = playerListEntry.getGameMode();
                    break block6;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new RuntimeException();
                }
            }
            gameMode = null;
        }
        return gameMode;
    }

    /*
     * Exception decompiling
     */
    private final String u(long var1Fixall, GameMode var3_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 3[SWITCH]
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
     */
    public final float D(@NotNull PlayerEntity ent, @NotNull EnumHolder109 healthProvider, long a) {
        block25: {
            EnumHolder135 = (a = NameTags.f ^ a) ^ 124389123374103L;
            var5_4 = (int)(EnumHolder135 >>> 48);
            var6_5 = (int)(EnumHolder135 << 16 >>> 32);
            var7_6 = (int)(EnumHolder135 << 48 >>> 48);
            var8_7 = ReflectionInterop.a("A", (long)8794422585586545659L, (long)a);
            try {
                Proxy = ent;
                if (var8_7 != null) break block25;
            }
            catch (NumberFormatException ShaderManager) {
                throw new RuntimeException();
            }
            {
                Intrinsics.checkNotNullParameter(Proxy, (String)NameTags.b("i", (int)15392, (long)(7406498599417713580L ^ a)));
                Intrinsics.checkNotNullParameter((Object)healthProvider, (String)NameTags.b("i", (int)27041, (long)(3903845056326354536L ^ a)));
                ** switch (Internal10.E[healthProvider.ordinal()])
            }
lbl-1000:
            // 1 sources

            {
                case 1: {
                    var9_8 = null;
                    var9_8 = "";
                    var10_10 = 0.0f;
                    Internal36 = ent.getEntityWorld().getScoreboard();
                    Intrinsics.checkNotNullExpressionValue(Internal36, (String)NameTags.b("i", (int)30165, (long)(1521132662076168794L ^ a)));
                    var11_12 = Internal36;
                    var12_13 = var11_12.getObjectiveForSlot(ScoreboardDisplaySlot.BELOW_NAME);
                    try {
                        if (var8_7 == null) {
                            ReflectionUtil156 = var12_13;
                            if (ReflectionUtil156 != null) {
                            }
                        }
                        ** GOTO lbl45
                    }
                    catch (NumberFormatException EnumHolder136) {
                        throw new RuntimeException();
                    }
                    var14_16 = var13_14 = ReflectionUtil156;
                    var15_17 = false;
                    EnumHolder137 = ReadableScoreboardScore.getFormattedScore((ReadableScoreboardScore)var11_12.getScore((ScoreHolder)ent, var14_16), (NumberFormat)var14_16.getNumberFormatOr((NumberFormat)StyledNumberFormat.EMPTY)).getString();
                    Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)NameTags.b("i", (int)4504, (long)(2746365503555747354L ^ a)));
                    var9_8 = EnumHolder137;
lbl45:
                    // WatermarkWidget sources

                    try {
                        var10_10 = Float.parseFloat(var9_8);
                    }
                    catch (NumberFormatException var13_15) {
                        // empty catch block
                    }
                    return var10_10;
                }
lbl52:
                // 1 sources

                case WatermarkWidget: {
                    var9_9 = Mc.i((char)var5_4, var6_5, (short)var7_6).getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.LIST);
                    try {
                        try {
                            if (var8_7 == null && (ReflectionUtil157 = var9_9) != null) {
                            }
                            ** GOTO lbl69
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw new RuntimeException();
                        }
                        ItemUtil10 = ReflectionUtil157.getRenderType();
                        ** GOTO lbl70
                    }
                    catch (NumberFormatException v10) {
                        throw new RuntimeException();
                    }
lbl69:
                    // 1 sources

                    ItemUtil10 = null;
lbl70:
                    // WatermarkWidget sources

                    try {
                        try {
                            if (ItemUtil10 != ScoreboardCriterion.RenderType.HEARTS) ** GOTO lbl100
                            if (a > 0L && (v11 = Mc.i((char)var5_4, var6_5, (short)var7_6).getScoreboard().getScore(ScoreHolder.fromProfile((GameProfile)ent.getGameProfile()), var9_9)) != null) {
                            }
                            ** GOTO lbl86
                        }
                        catch (NumberFormatException v12) {
                            throw new RuntimeException();
                        }
                        v13 = v11.getScore();
                        ** GOTO lbl87
                    }
                    catch (NumberFormatException v14) {
                        throw new RuntimeException();
                    }
lbl86:
                    // 1 sources

                    v13 = null;
lbl87:
                    // WatermarkWidget sources

                    var10_11 = v13;
                    try {
                        v15 = var10_11;
                        if (var8_7 != null) ** GOTO lbl99
                        if (v15 != null) {
                        }
                        ** GOTO lbl100
                    }
                    catch (NumberFormatException v16) {
                        throw new RuntimeException();
                    }
                    v15 = var10_11;
lbl99:
                    // WatermarkWidget sources

                    return v15.intValue();
lbl100:
                    // WatermarkWidget sources

                    return 0.0f;
                }
            }
lbl101:
            // 1 sources

            Proxy = ent;
        }
        return Proxy.getHealth() + ent.getAbsorptionAmount();
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void a(double var1Fixall, double var3_2, long var5_3, DrawContext var7_4, PlayerEntity var8_5, float var9_6, int var10_7, int var11_8) {
        block29: {
            EnumHolder135 = (var5_3 = NameTags.f ^ var5_3) ^ 122154882622378L;
            var12_9 = (int)(EnumHolder135 >>> 48);
            var13_10 = (int)(EnumHolder135 << 16 >>> 32);
            var14_11 = (int)(EnumHolder135 << 48 >>> 48);
            Proxy = ReflectionInterop.a("A", (long)-6829656596356126513L, (long)var5_3);
            var7_4.getMatrices().pushMatrix();
            var7_4.getMatrices().translate((float)var1Fixall - 44.0f, (float)var3_2 + 1.0f);
            var7_4.getMatrices().scale(1.1f, 1.1f);
            var18_12 = Proxy;
            var19_13 = MathHelper.ceil((double)((double)var9_6 / WatermarkWidget.0));
            var20_14 = MathHelper.ceil((double)((double)var11_8 / WatermarkWidget.0));
            var21_15 = var19_13 * WatermarkWidget;
            var22_16 = 0;
            var23_17 = var19_13 + var20_14 - 1;
            while (-1 < var23_17) {
                block39: {
                    block40: {
                        block38: {
                            block41: {
                                block42: {
                                    block37: {
                                        block33: {
                                            block34: {
                                                block35: {
                                                    block36: {
                                                        block30: {
                                                            block31: {
                                                                block32: {
                                                                    var24_21 = var23_17 % NameTags.c("k", (int)7691, (long)(171280026413784851L ^ var5_3));
                                                                    var25_22 = var24_21 * NameTags.c("k", (int)28219, (long)(2840733581629468450L ^ var5_3));
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (var18_12 != null) break block29;
                                                                                ShaderManager = var22_16++;
                                                                                if (var5_3 < 0L) break block30;
                                                                                Internal36 /* !! */  = NameTags.c("k", (int)18569, (long)(696009938623531410L ^ var5_3));
                                                                                if (var18_12 != null) break block31;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                                                throw new RuntimeException();
                                                                            }
                                                                            if (ShaderManager >= Internal36 /* !! */ ) break block32;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException EnumHolder136) {
                                                                            throw new RuntimeException();
                                                                        }
                                                                        this.R(var7_4, j.CONTAINER, (char)var12_9, var25_22, var13_10, false, var8_5, var14_11);
                                                                    }
                                                                    catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                        throw new RuntimeException();
                                                                    }
                                                                }
                                                                ReflectionUtil157 = var23_17;
                                                                Internal36 /* !! */  = (CallSite)WatermarkWidget;
                                                            }
                                                            ShaderManager = ReflectionUtil157 * Internal36 /* !! */ ;
                                                        }
                                                        var26_23 = ShaderManager;
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        RenderUtil08 = var26_23;
                                                                        ItemUtil10 = var10_7;
                                                                        v10 = var18_12;
                                                                        if (var5_3 > 0L) {
                                                                            if (v10 != null) break block33;
                                                                            if (RenderUtil08 >= ItemUtil10) break block34;
                                                                        }
                                                                        ** GOTO lbl108
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v11) {
                                                                        throw new RuntimeException();
                                                                    }
                                                                    v12 = this;
                                                                    v13 = var7_4;
                                                                    v14 = j.NORMAL;
                                                                    v15 = var25_22;
                                                                    v16 = var26_23 + 1;
                                                                    if (var18_12 != null) break block35;
                                                                }
                                                                catch (NoWhenBranchMatchedException v17) {
                                                                    throw new RuntimeException();
                                                                }
                                                                if (v16 != var10_7) break block36;
                                                            }
                                                            catch (NoWhenBranchMatchedException v18) {
                                                                throw new RuntimeException();
                                                            }
                                                            v16 = true;
                                                            break block35;
                                                        }
                                                        catch (NoWhenBranchMatchedException v19) {
                                                            throw new RuntimeException();
                                                        }
                                                    }
                                                    v16 = false;
                                                }
                                                var15_18 = var8_5;
                                                var16_19 = v16;
                                                var17_20 = v15;
                                                v12.R(v13, v14, (char)var12_9, var17_20, var13_10, var16_19, var15_18, var14_11);
                                            }
                                            RenderUtil08 = var23_17;
                                            ItemUtil10 = var19_13;
                                        }
                                        try {
                                            try {
                                                v10 = var18_12;
lbl108:
                                                // WatermarkWidget sources

                                                if (v10 != null) break block37;
                                                if (RenderUtil08 < ItemUtil10) break block38;
                                            }
                                            catch (NoWhenBranchMatchedException v20) {
                                                throw new RuntimeException();
                                            }
                                            RenderUtil08 = var26_23;
                                            ItemUtil10 = var21_15;
                                        }
                                        catch (NoWhenBranchMatchedException v21) {
                                            throw new RuntimeException();
                                        }
                                    }
                                    var27_24 = RenderUtil08 - ItemUtil10;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    v22 = var18_12;
                                                    if (var5_3 <= 0L) break block39;
                                                    if (v22 != null) break block40;
                                                    if (var26_23 - var21_15 >= var11_8) break block38;
                                                }
                                                catch (NoWhenBranchMatchedException v23) {
                                                    throw new RuntimeException();
                                                }
                                                var7_4.getMatrices().pushMatrix();
                                                v24 = this;
                                                v25 = var7_4;
                                                v26 = j.ABSORBING;
                                                v27 = var25_22;
                                                v28 = var27_24 + 1;
                                                if (var18_12 != null) break block41;
                                            }
                                            catch (NoWhenBranchMatchedException v29) {
                                                throw new RuntimeException();
                                            }
                                            if (v28 != var11_8) break block42;
                                        }
                                        catch (NoWhenBranchMatchedException v30) {
                                            throw new RuntimeException();
                                        }
                                        v28 = true;
                                        break block41;
                                    }
                                    catch (NoWhenBranchMatchedException v31) {
                                        throw new RuntimeException();
                                    }
                                }
                                v28 = false;
                            }
                            var15_18 = var8_5;
                            var16_19 = v28;
                            var17_20 = v27;
                            v24.R(v25, v26, (char)var12_9, var17_20, var13_10, var16_19, var15_18, var14_11);
                            var7_4.getMatrices().popMatrix();
                        }
                        --var23_17;
                    }
                    v22 = var18_12;
                }
                if (v22 == null) continue;
            }
            var7_4.getMatrices().popMatrix();
            if (var5_3 >= 0L) {
                // empty if block
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void R(DrawContext var1Fixall, j var2_2, char var3_3, int var4_4, int var5_5, boolean var6_6, PlayerEntity var7_7, int var8_8) {
        block18: {
            block19: {
                block17: {
                    block16: {
                        block15: {
                            EnumHolder135 = var9_9 = ((long)var3_3 << 48 | (long)var5_5 << 32 >>> 16 | (long)var8_8 << 48 >>> 48) ^ NameTags.f;
                            Proxy = EnumHolder135 ^ 76862148704125L;
                            var11_10 = (int)(Proxy >>> 48);
                            var12_11 = (int)(Proxy << 16 >>> 32);
                            var13_12 = (int)(Proxy << 48 >>> 48);
                            var14_13 = EnumHolder135 ^ 46638926505284L;
                            ShaderManager = EnumHolder135 ^ 27858402247442L;
                            var16_14 = (int)(ShaderManager >>> 32);
                            var17_15 = (int)(ShaderManager << 32 >>> 48);
                            var18_16 = (int)(ShaderManager << 48 >>> 48);
                            var19_17 = EnumHolder135 ^ 72779398176748L;
                            Internal36 = EnumHolder135 ^ 19167434071715L;
                            var21_18 = (int)(Internal36 >>> 48);
                            var22_19 = (int)(Internal36 << 16 >>> 32);
                            var23_20 = (int)(Internal36 << 48 >>> 48);
                            var24_21 = EnumHolder135 ^ 37840192769057L;
                            var26_22 = EnumHolder135 ^ 24191480008351L;
                            var28_23 = ReflectionInterop.a("A", (long)1698184057654189670L, (long)var9_9);
                            try {
                                try {
                                    if (this.Y((short)var11_10, var12_11, var13_12) == EnumHolder147.Dots) {
                                        if (!EntityUtil27.F(var16_14, (short)var17_15, var7_7, var18_16)) break block15;
                                    }
                                    ** GOTO lbl98
                                }
                                catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                    throw new RuntimeException();
                                }
                                EnumHolder136 = this.G(var24_21);
                                break block16;
                            }
                            catch (NoWhenBranchMatchedException EnumHolder137) {
                                throw new RuntimeException();
                            }
                        }
                        EnumHolder136 = this.U(var26_22);
                    }
                    var29_24 = EnumHolder136;
                    try {
                        ReflectionUtil157 = var2_2;
                        RenderUtil08 = j.CONTAINER;
                        if (var8_8 < 0 || var28_23 != null) break block17;
                        if (ReflectionUtil157 == RenderUtil08) {
                        }
                        ** GOTO lbl61
                    }
                    catch (NoWhenBranchMatchedException ItemUtil10) {
                        throw new RuntimeException();
                    }
                    v10 = var1Fixall.getMatrices();
                    Intrinsics.checkNotNullExpressionValue(v10, (String)NameTags.b("i", (int)23685, (long)(8249517369075867341L ^ var9_9)));
                    var30_25 = new Color[1];
                    try {
                        var30_25[0] = var29_24;
                        RenderUtil.E.r(v10, (short)var21_18, var4_4, 0.0f, var22_19, 7.0f, var23_20, 3.0f, var30_25);
                        if (var28_23 == null) break block18;
lbl61:
                        // WatermarkWidget sources

                        ReflectionUtil157 = var2_2;
                        RenderUtil08 = j.NORMAL;
                    }
                    catch (NoWhenBranchMatchedException v11) {
                        throw new RuntimeException();
                    }
                }
                try {
                    if (ReflectionUtil157 != RenderUtil08) break block18;
                    if (!var6_6) break block19;
                }
                catch (NoWhenBranchMatchedException v12) {
                    throw new RuntimeException();
                }
                v13 = var1Fixall.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v13, (String)NameTags.b("i", (int)23685, (long)(8249517369075867341L ^ var9_9)));
                var30_25 = new Color[]{this.a(var7_7.getHealth() + var7_7.getAbsorptionAmount(), var19_17)};
                RenderUtil.E.r(v13, (short)var21_18, var4_4, 0.0f, var22_19, 3.0f, var23_20, 3.0f, var30_25);
                v14 = var1Fixall.getMatrices();
                Intrinsics.checkNotNullExpressionValue(v14, (String)NameTags.b("i", (int)23685, (long)(8249517369075867341L ^ var9_9)));
                var30_25 = new Color[]{var29_24};
                RenderUtil.E.r(v14, (short)var21_18, (float)var4_4 + 3.0f, 0.0f, var22_19, 4.0f, var23_20, 3.0f, var30_25);
                v15 = var28_23;
                if (var8_8 <= 0) ** GOTO lbl97
                if (v15 == null) break block18;
            }
            v16 = var1Fixall.getMatrices();
            Intrinsics.checkNotNullExpressionValue(v16, (String)NameTags.b("i", (int)23685, (long)(8249517369075867341L ^ var9_9)));
            var30_25 = new Color[1];
            try {
                var30_25[0] = this.a(var7_7.getHealth() + var7_7.getAbsorptionAmount(), var19_17);
                RenderUtil.E.r(v16, (short)var21_18, var4_4, 0.0f, var22_19, 7.0f, var23_20, 3.0f, var30_25);
                if (var8_8 < 0) break block18;
                v15 = var28_23;
lbl97:
                // WatermarkWidget sources

                if (v15 == null) break block18;
lbl98:
                // WatermarkWidget sources

                var1Fixall.drawGuiTexture(RenderPipelines.GUI_TEXTURED, var2_2.Z(var6_6, var14_13), var4_4, 0, (int)NameTags.c("k", (int)5452, (long)(2060237775061377776L ^ var9_9)), (int)NameTags.c("k", (int)5452, (long)(2060237775061377776L ^ var9_9)));
            }
            catch (NoWhenBranchMatchedException v17) {
                throw new RuntimeException();
            }
        }
    }

    private final String S(long l10, float f10) {
        float f11;
        block11: {
            float f12;
            block12: {
                l10 = f ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)-8920651712427913788L, (long)l10);
                try {
                    try {
                        try {
                            try {
                                float f13 = f10 - 15.0f;
                                f11 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
                                if (callSite != null) break block11;
                                if (f11 > 0) break block12;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new RuntimeException();
                            }
                            float f14 = f10 - 7.0f;
                            f11 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
                            if (l10 <= 0L || callSite != null) break block11;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new RuntimeException();
                        }
                        if (f11 <= 0) break block12;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new RuntimeException();
                    }
                    return "" + Formatting.YELLOW;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new RuntimeException();
                }
            }
            f11 = (f12 = f10 - 15.0f) == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
        }
        try {
            if (f11 > 0) {
                return "" + Formatting.GREEN;
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new RuntimeException();
        }
        return "" + Formatting.RED;
    }

    private final String O(long l10, int n10) {
        block14: {
            Object object;
            int n11;
            block13: {
                CallSite callSite;
                long l11;
                block11: {
                    block12: {
                        l11 = (l10 = f ^ l10) ^ 0x78E4C8CB6A28L;
                        callSite = ReflectionInterop.a("A", (long)1027472504047830965L, (long)l10);
                        try {
                            try {
                                n11 = n10;
                                object = EntityUtil28.h(EntityUtil28.o, null, 1, l11, null);
                                if (callSite != null) break block11;
                                if (n11 <= object) break block12;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new RuntimeException();
                            }
                            return "" + Formatting.GREEN;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new RuntimeException();
                        }
                    }
                    n11 = n10;
                    object = EntityUtil28.h(EntityUtil28.o, null, 1, l11, null);
                }
                try {
                    try {
                        if (l10 <= 0L || callSite != null) break block13;
                        if (n11 > object) break block14;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new RuntimeException();
                    }
                    n11 = Math.abs(n10 - EntityUtil28.h(EntityUtil28.o, null, 1, l11, null));
                    object = NameTags.c("k", (int)20734, (long)(0x6ACCB03C8653E90L ^ l10));
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new RuntimeException();
                }
            }
            try {
                if (n11 < object) {
                    return "" + Formatting.YELLOW;
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new RuntimeException();
            }
        }
        return "" + Formatting.RED;
    }

    private final Color a(float f10, long l10) {
        float f11;
        block11: {
            float f12;
            block12: {
                l10 = f ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)-7098233030904114039L, (long)l10);
                try {
                    try {
                        try {
                            try {
                                float f13 = f10 - 15.0f;
                                f11 = f13 == 0.0f ? 0 : (f13 < 0.0f ? -1 : 1);
                                if (callSite != null) break block11;
                                if (f11 > 0) break block12;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new RuntimeException();
                            }
                            float f14 = f10 - 7.0f;
                            f11 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
                            if (l10 <= 0L || callSite != null) break block11;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new RuntimeException();
                        }
                        if (f11 <= 0) break block12;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new RuntimeException();
                    }
                    Color color = Color.YELLOW;
                    Intrinsics.checkNotNullExpressionValue(color, (String)((Object)NameTags.b("i", (int)28478, (long)(0x4FBE7AEAE624A7E4L ^ l10))));
                    return color;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new RuntimeException();
                }
            }
            f11 = (f12 = f10 - 15.0f) == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
        }
        try {
            if (f11 > 0) {
                Color color = Color.GREEN;
                Intrinsics.checkNotNullExpressionValue(color, (String)((Object)NameTags.b("i", (int)20023, (long)(0x47227F0C349906E2L ^ l10))));
                return color;
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new RuntimeException();
        }
        Color color = Color.RED;
        Intrinsics.checkNotNullExpressionValue(color, (String)((Object)NameTags.b("i", (int)13675, (long)(0x3A4162F68C0D7DCFL ^ l10))));
        return color;
    }

    public final float D(float value, long a10) {
        float f10;
        block10: {
            block11: {
                float f11;
                block8: {
                    a10 = f ^ a10;
                    CallSite callSite = ReflectionInterop.a("A", (long)3068127086148625251L, (long)a10);
                    try {
                        block9: {
                            try {
                                try {
                                    try {
                                        f11 = value;
                                        if (callSite != null) break block8;
                                        if (Float.isNaN(f11)) break block9;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new RuntimeException();
                                    }
                                    f10 = value;
                                    if (callSite != null) break block10;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new RuntimeException();
                                }
                                if (!Float.isInfinite(f10)) break block11;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new RuntimeException();
                            }
                        }
                        f11 = 1.0f;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new RuntimeException();
                    }
                }
                return f11;
            }
            f10 = new BigDecimal(value).setScale(1, RoundingMode.HALF_UP).floatValue();
        }
        return f10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final float M(int var1Fixall, DrawContext var2_2, float var3_3, float var4_4, char var5_5, PlayerEntity var6_6, short var7_7) {
        block17: {
            block15: {
                block16: {
                    EnumHolder135 = var8_8 = ((long)var1Fixall << 32 | (long)var5_5 << 48 >>> 32 | (long)var7_7 << 48 >>> 48) ^ NameTags.f;
                    Proxy = EnumHolder135 ^ 56490648521853L;
                    var10_9 = (int)(Proxy >>> 32);
                    var11_10 = (int)(Proxy << 32 >>> 48);
                    var12_11 = (int)(Proxy << 48 >>> 48);
                    var13_12 = EnumHolder135 ^ 82093397443640L;
                    var15_13 = EnumHolder135 ^ 39066186111839L;
                    var17_14 = EnumHolder135 ^ 39219003995062L;
                    var20_15 = var3_3;
                    var19_16 = ReflectionInterop.a("A", (long)-5204919047253574093L, (long)var8_8);
                    var21_17 = new ArrayList<E>(var6_6.getStatusEffects());
                    try {
                        try {
                            if (var19_16 != null) break block15;
                            if (!var21_17.isEmpty()) break block16;
                        }
                        catch (NoWhenBranchMatchedException ShaderManager) {
                            throw new RuntimeException();
                        }
                        return 0.0f;
                    }
                    catch (NoWhenBranchMatchedException Internal36) {
                        throw new RuntimeException();
                    }
                }
                var20_15 += (float)var21_17.size() * 12.5f;
            }
            var22_18 = 0.0f;
            for (StatusEffectInstance var24_20 : Ordering.natural().reverse().sortedCopy((Iterable)var21_17)) {
                block18: {
                    if (var5_5 >= '\u0000') {
                        ReflectionUtil156 = var20_15 - 25.0f;
                        if (var19_16 != null) break block17;
                        var20_15 = ReflectionUtil156;
                    }
                    var25_21 = "";
                    try {
                        if (var19_16 != null) break block18;
                    }
                    catch (NoWhenBranchMatchedException EnumHolder136) {
                        throw new RuntimeException();
                    }
                    {
                        ** switch (var24_20.getAmplifier())
                    }
lbl-1000:
                    // 1 sources

                    {
                        case 0: {
                            var25_21 = "I";
                            if (var5_5 < '\u0000') break;
                            if (var19_16 == null) ** GOTO lbl64
                        }
lbl50:
                        // WatermarkWidget sources

                        case 1: {
                            var25_21 = NameTags.b("i", (int)12858, (long)(6405017936876458066L ^ var8_8));
                            if (var5_5 < '\u0000') break;
                            if (var19_16 == null) ** GOTO lbl64
                        }
lbl54:
                        // WatermarkWidget sources

                        case WatermarkWidget: {
                            var25_21 = NameTags.b("i", (int)6152, (long)(5216773824327547398L ^ var8_8));
                            if (var1Fixall < 0) break;
                            if (var19_16 == null) ** GOTO lbl64
                        }
lbl58:
                        // WatermarkWidget sources

                        case 3: {
                            var25_21 = NameTags.b("i", (int)17623, (long)(6460125196997469903L ^ var8_8));
                            if (var7_7 > 0) break;
                            if (var19_16 == null) ** GOTO lbl64
                        }
lbl62:
                        // WatermarkWidget sources

                        case 4: {
                            var25_21 = "V";
                        }
lbl64:
                        // 6 sources

                        default: {
                            var2_2.getMatrices().pushMatrix();
                            var2_2.getMatrices().translate(var20_15, var4_4);
                            var2_2.drawGuiTexture(RenderPipelines.GUI_TEXTURED, InGameHud.getEffectTexture((RegistryEntry)var24_20.getEffectType()), 0, 0, (int)NameTags.c("k", (int)15286, (long)(1095667266312170506L ^ var8_8)), (int)NameTags.c("k", (int)15286, (long)(1095667266312170506L ^ var8_8)), -1);
                        }
                    }
                }
                Intrinsics.checkNotNull(var24_20);
                var26_22 = this.l(var24_20, var10_9, (short)var11_10, (char)var12_11);
                EnumHolder137 = ReflectionUtil61.D(var17_14);
                ReflectionUtil157 = var2_2.getMatrices();
                Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)NameTags.b("i", (int)23685, (long)(8249587939148971672L ^ var8_8)));
                LambdaFn10.X(EnumHolder137, ReflectionUtil157, var26_22, 9.0f - ReflectionUtil61.D(var17_14).e(var15_13, var26_22) / WatermarkWidget.0f, -8.0f, new Color(-1), false, 0, (int)NameTags.c("k", (int)13695, (long)(524424634072720072L ^ var8_8)), var13_12, null);
                RenderUtil08 = ReflectionUtil61.D(var17_14);
                ItemUtil10 = var2_2.getMatrices();
                Intrinsics.checkNotNullExpressionValue(ItemUtil10, (String)NameTags.b("i", (int)23685, (long)(8249587939148971672L ^ var8_8)));
                LambdaFn10.X(RenderUtil08, ItemUtil10, (String)var25_21, 9.0f - ReflectionUtil61.D(var17_14).e(var15_13, (String)var25_21) / WatermarkWidget.0f, -16.0f, new Color(-1), false, 0, (int)NameTags.c("k", (int)13695, (long)(524424634072720072L ^ var8_8)), var13_12, null);
                var2_2.getMatrices().popMatrix();
                var22_18 = 40.0f;
                if (var19_16 == null) continue;
            }
            ReflectionUtil156 = var22_18;
        }
        return ReflectionUtil156;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void A(DrawContext var1Fixall, long var2_2, ItemStack var4_3) {
        block24: {
            block25: {
                block22: {
                    block23: {
                        block21: {
                            block20: {
                                block19: {
                                    block18: {
                                        EnumHolder135 = var2_2 = NameTags.f ^ var2_2;
                                        Proxy = EnumHolder135 ^ 30525841029660L;
                                        var5_4 = (int)(Proxy >>> 48);
                                        var6_5 = (int)(Proxy << 16 >>> 48);
                                        var7_6 = (int)(Proxy << 32 >>> 32);
                                        var8_7 = EnumHolder135 ^ 75303119818049L;
                                        var10_8 = ReflectionInterop.a("A", (long)5287569923690512534L, (long)var2_2);
                                        try {
                                            try {
                                                if (var10_8 != null) break block18;
                                                ShaderManager = (ContainerComponent)var4_3.get(DataComponentTypes.CONTAINER);
                                                if (ShaderManager != null) break block19;
                                            }
                                            catch (NoWhenBranchMatchedException Internal36) {
                                                throw new RuntimeException();
                                            }
                                        }
                                        catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                            throw new RuntimeException();
                                        }
                                    }
                                    return;
                                }
                                var11_9 = ShaderManager;
                                EnumHolder136 = var4_3.getItem();
                                Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)NameTags.b("i", (int)12810, (long)(2952347991643729603L ^ var2_2)));
                                var12_10 = EnumHolder136;
                                try {
                                    try {
                                        EnumHolder137 = var12_10 instanceof BlockItem;
                                        ReflectionUtil157 = var10_8;
                                        if (var2_2 > 0L) {
                                            if (ReflectionUtil157 != null) break block20;
                                            if (EnumHolder137 == 0) break block21;
                                        }
                                        ** GOTO lbl53
                                    }
                                    catch (NoWhenBranchMatchedException RenderUtil08) {
                                        throw new RuntimeException();
                                    }
                                    EnumHolder137 = ((BlockItem)var12_10).getBlock() instanceof ShulkerBoxBlock;
                                }
                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                    throw new RuntimeException();
                                }
                            }
                            try {
                                ReflectionUtil157 = var10_8;
lbl53:
                                // WatermarkWidget sources

                                if (var2_2 >= 0L) {
                                    if (ReflectionUtil157 != null) break block22;
                                    if (EnumHolder137 != 0) break block23;
                                }
                                ** GOTO lbl69
                            }
                            catch (NoWhenBranchMatchedException v10) {
                                throw new RuntimeException();
                            }
                        }
                        return;
                    }
                    EnumHolder137 = var11_9.stream().toList().isEmpty();
                }
                try {
                    ReflectionUtil157 = var10_8;
lbl69:
                    // WatermarkWidget sources

                    if (ReflectionUtil157 != null) break block24;
                    if (EnumHolder137 == 0) break block25;
                }
                catch (NoWhenBranchMatchedException v11) {
                    throw new RuntimeException();
                }
                return;
            }
            v12 = var1Fixall.getMatrices();
            Intrinsics.checkNotNullExpressionValue(v12, (String)NameTags.b("i", (int)6474, (long)(201629301471872430L ^ var2_2)));
            ReflectionUtil86.W(NameTags.U, v12, var8_7, 12.0f, -79.0f, 169.0f, 60.0f, 0.0f, (int)NameTags.c("k", (int)14789, (long)(937409010569384190L ^ var2_2)), null);
            EnumHolder137 = 0;
        }
        var13_11 = EnumHolder137;
        var14_12 = 0;
        var15_13 = var11_9.stream().toList().iterator();
        while (true) {
            if (var15_13.hasNext()) {
                block26: {
                    block27: {
                        var16_14 = (ItemStack)var15_13.next();
                        try {
                            var1Fixall.drawItem(var16_14, (int)(NameTags.c("k", (int)4078, (long)(6061243767366264515L ^ var2_2)) + var14_12 * NameTags.c("k", (int)7194, (long)(288295299340285242L ^ var2_2))), (int)(NameTags.c("k", (int)9401, (long)(8779640135527861672L ^ var2_2)) + var13_11 * NameTags.c("k", (int)15286, (long)(1095719353751081647L ^ var2_2))));
                            var1Fixall.drawStackOverlay(Mc.H((short)((short)var5_4), (short)((short)var6_5), (int)var7_6).textRenderer, var16_14, (int)(NameTags.c("k", (int)1918, (long)(1949303732183150167L ^ var2_2)) + var14_12 * NameTags.c("k", (int)15286, (long)(1095719353751081647L ^ var2_2))), (int)(NameTags.c("k", (int)9693, (long)(1371106792373062855L ^ var2_2)) + var13_11 * NameTags.c("k", (int)15286, (long)(1095719353751081647L ^ var2_2))));
                            ++var14_12;
                            if (var2_2 <= 0L) break block26;
                            v13 = var14_12;
                            if (var10_8 != null) break block27;
                            if (v13 < NameTags.c("k", (int)4285, (long)(3798386597985499583L ^ var2_2))) continue;
                        }
                        catch (NoWhenBranchMatchedException v14) {
                            throw new RuntimeException();
                        }
                        v13 = 0;
                    }
                    var14_12 = v13;
                    ++var13_11;
                }
                if (var10_8 == null) continue;
            }
            if (var2_2 >= 0L) break;
        }
    }

    @NotNull
    public final String l(@NotNull StatusEffectInstance pe2, int a10, short a11, char a12) {
        CallSite callSite;
        block6: {
            int n10;
            long l10;
            block4: {
                block5: {
                    l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ f;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)3367059919300568909L, (long)l10);
                    Intrinsics.checkNotNullParameter(pe2, (String)((Object)NameTags.b("i", (int)8840, (long)(0x506BC5A224E1D9F0L ^ l10))));
                    CallSite callSite3 = callSite2;
                    try {
                        try {
                            n10 = pe2.isInfinite();
                            if (callSite3 != null) break block4;
                            if (n10 == 0) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new RuntimeException();
                        }
                        callSite = NameTags.b("i", (int)13755, (long)(0x2361FAC93A40CEECL ^ l10));
                        break block6;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new RuntimeException();
                    }
                }
                n10 = pe2.getDuration() / NameTags.c("k", (int)5488, (long)(0x7BF6E089BC915B9EL ^ l10));
            }
            CallSite callSite4 = NameTags.b("i", (int)24029, (long)(0x695837EEAA8F26D9L ^ l10));
            Object[] objectArray = new Object[]{pe2.getDuration() % NameTags.c("k", (int)9451, (long)(0x40AB4BD5AE166A03L ^ l10)) / NameTags.c("k", (int)23918, (long)(0x1440CDC0102F13D9L ^ l10))};
            String string = String.format((String)((Object)callSite4), Arrays.copyOf(objectArray, objectArray.length));
            Intrinsics.checkNotNullExpressionValue(string, (String)((Object)NameTags.b("i", (int)7425, (long)(0x16749AACF46DE639L ^ l10))));
            callSite = n10 + ":" + string;
        }
        return callSite;
    }

    private static final boolean b() {
        long l10 = f ^ 0x65B4B1953AE4L;
        long l11 = l10 ^ 0x52448885CE01L;
        return t.P(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            NameTags.f = KeyCombiner.a(7435673246193336925L, 2115704966949329988L, MethodHandles.lookup().lookupClass()).a(39291283247024L);
                            EnumHolder135 = var27 = NameTags.f ^ 71781885588638L;
                            var29Fixall = EnumHolder135 ^ 16863455040601L;
                            Proxy = EnumHolder135 ^ 84994490686410L;
                            var31_2 = (int)(Proxy >>> 32);
                            var32_3 = (int)(Proxy << 32 >>> 48);
                            var33_4 = (int)(Proxy << 48 >>> 48);
                            var34_5 = EnumHolder135 ^ 126494007532280L;
                            var36_6 = EnumHolder135 ^ 93903943861966L;
                            var38_7 = EnumHolder135 ^ 113616091103549L;
                            ShaderManager = EnumHolder135 ^ 77625703849638L;
                            var40_8 = (int)(ShaderManager >>> 32);
                            var41_9 = (int)(ShaderManager << 32 >>> 56);
                            var42_10 = (int)(ShaderManager << 40 >>> 40);
                            var43_11 = EnumHolder135 ^ 14018091124820L;
                            Internal36 = EnumHolder135 ^ 133661872999739L;
                            var45_12 = (int)(Internal36 >>> 48);
                            var46_13 = (int)(Internal36 << 16 >>> 48);
                            var47_14 = (int)(Internal36 << 32 >>> 32);
                            var48_15 = EnumHolder135 ^ 95998572570407L;
                            var50_16 = EnumHolder135 ^ 89164054248479L;
                            NameTags.n = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", (Object)new String[5], (long)-2265866115362031221L, (long)var27);
                            var18_17 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                            EnumHolder136 = new byte[8];
                            EnumHolder137 = EnumHolder136;
                            EnumHolder136[0] = (byte)(var27 >>> 56);
                            for (var19_18 = 1; var19_18 < 8; ++var19_18) {
                                EnumHolder137 = EnumHolder137;
                                EnumHolder137[var19_18] = (byte)(var27 << var19_18 * 8 >>> 56);
                            }
                            var18_17.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                            var25_19 = new String[112];
                            var23_20 = 0;
                            var22_21 = "a\u00a9s\u00a7\u00d0]\u0096.@Q\u0089r\u00af\u00f3\u00f1\u00ab5\u00d4\u0014\u00fb\u00bd3\u00ee\u00c2\u0092!\u00b7\u00e7\u008f\u00a9B\u0015\u0013)\u00e0\u00ab\u00a8l\u00be\u00d2\u00b6\u001fWZ\u00fa\u00be\u0017iz\u007f\u00f7]\u00f8\u00be^K \u00fd?C\u00dd\u0091\u00fe\u0082\u0095\u009e\u009f\u00c6\u00c4*\u00e4\u00b9\u0005\u00ee\u0093\u00031\u00a0\u00da\u00ed\u008e\u00f9d\u008c\u00af\u00da\u00f4\u0091@\u0018\u0094\u0084r\u00fbo\u00dc\u00a2\u00cd\u00d7U\u00c0<Y\u0007F\u0082\u00e6\u00bd\u00e9\u0082\u00d1\u00b77\u00cd ~\u00bc\u00a4\u00c5\u00a2u\u00ecU\u000b\u007f\u00d4\u00dc\u00bfRM\u0092\u008drc\u00ca\u00fdo9\u00c2\u00d4V\u00e1\u00bb\u00e9\u000e\u00c5j\u0010\u0096Z\u00e7\u00de\u00db^\u00894\u00b8Z\u00b6\u0081\u0083\u0019)\u00e1\u0018\u00cd\u00d2\u00979S\u00e4\u00acqk\u00a1\u0099LSDo\u009e;\u00ba\u00afX-\u0092\u00c9\u00d4\u0018\u00d6\u0007-\u00db\u0003<\u0097\u00e1\u00a8\Trigger\u00df=\bY\u001f\u00ec\u00fc\u00bc?\u00bf\u00e3\u000eB(\u00fd\u00e4Y\u00bf\u00fbC^\u0085\u0091\u0019?\u001dq\u0084\f\u00e61utAScc\u00ba\u00a8\u00f3%WatermarkWidget\u00b1\u00c7\u001f\u00c4\u008df\u00d8L\u00d4%\u00ac\u00ec\u0010\u00a2mJ\u00a3]\u0088+\u0017\u0090Q7\u00e5\u0091V\u00a8H \u0097E/\u00a8\u00a9\u00ec\u00a6\u00a0\u00c4\u0012~\u00dd!\u0014\u00dd\b\u0089\u00be\u00077\u00a1.\u00c5\u00efU\u00c7\u00a9\u009b\u00fea\u00b4\u0082\u0018\u0010\u00ceg\u0091\u00f9-\u00a6\u0084\u0012\u00cdQ%\u00f8Hou&\u001c[hg\u00dbk@ \u00b1\u00834\u00d2\u00e4EZ?\u00bb\u00cf\u00fd\u000bh\u0007\u009a\u009d\u00d6\u00ce\u0001\t\u00f8\u0010\u00dc1\u0094jf\u000eUu\u00d2~\u0018\u00bc\u0004J\f\u00bfQ\u00b5\u00ac\u00cd\u0000\u00d7\u0002\u00ca\nSv;\u00bb@\u00f6\u00d0\u00a7\u00f0X\u0018\u00adZ\u00e84:\u00d3\u0006\u008auT\u0001\u00f4\u0004 A\u00fc\u0082Z\u0084\u00af\u00c6\u0099fV\u0010\u00bdZ\u00ed\u00d5[7\u0086\u001bS\u00b1H\u00f2\r\u00f0\u009e\u00da\u0010\u0014\u00ae\u0094\u00ad\u00d63\u00bbJD\u00b1>/.\u00c1\u00cf\u00e60S\u00f6\u00fa\u00d5&\u00db\u00c3\u0082\u0091\u00cd\u00c8o\u0006\u00cd\u0015\u00ee\u00e9=\\\u00b2\u0015\u00a7O\u0015\u0085e\u001e\u0003!.?\u00e4d\u00e7\u00d62\u008b\u00fc\u00cd\u00c6\u00dd\u0016^\u00db\u0016\f+\u001d0\u00d4\u00b2\u0099l\u00c3\u00fa\u00cc\u00bc\u001e.r\u0003\u00ae\u001b!\u00f4T\u0089m\u00eb\u0003\u00e1\u0017\u00fa\u00ff\u00bb\u00b3x\u00e8\u0011R\u00cf\u00f8\u0005\u008e\u009c\u00dfy\u00dco\u00de\u00a8\u0000&u\u00d9\u009b\u00e8 (1\u00cd\u0000\u00c3\u00fc\u00e7DfD\u000bK<\u00b9\u00ea9+\u00e8A\u00da\tT\u0010P\u0097\u00ae\u0007\u0080\u009dX\u0098\u00fc\u0018+\u00ed\u0090\u0005\u00e5\u00bd\u00e8\u00d4\u00b5\u00bf\u00ff\u00a4\u00db\u00b2\u00e5\u0085[\u00cd=jV\u00a1+\\ \u00a7\u00f2\u00e8|\u00aclt\u00c9\u00d8l\u00e8\u00f2\u00e3\u009fM\u008d}H\\\u009b\u00ce\u0006*\u00dd\u00f6A\u00e8S\u00dcKP'8\u00b1\u00ddg\u00c5\u00aa\u00b2\u0000\u0014e\u00a7 \u00e91\u0092\u00b1\u0000\u00d6b\u00fcyF}6\u00a8D\u00dcr\u00e2\u009fM\u00f8\u00af\u00a5\f\u00b5\u00065\u000f\u009d\u00b3q\u00af\u00c5\u00bf\u00fdYE\u00aeX$N\u00e3,\u00f7\u008f\u00ca\u0010&\u00b26\u00d1\u00edB\u00a4\u009f\u00cao\u00d5\u00fc\u00b3\u00b7\u00fdY\u0010\u0019\u00ea\u008a\u0005l\u0005\u0090\u0000\u00f5\u00bc\u0091\u0093\u00e9\u0096k\u00eb j\u00a9W2\\1+\u00ce\u0099\u0005\u00c0\u009e8Y\u00baC$\n\u0095\u00d8t$mO'\u0097\u00d9e\u00b7\u00e7f\u00b0\u0018\u00d2\u0085\u0083\u00db\u00c3\u00fc\u009e\u0096\u0095D\u00e4\u00d7\u0097\u00d9\u000e\u00de\u0004~JI5\u00ee\u00dd\u0014 M\u008b2\b)\u00eb\u00c3\u0011\u00c26IS>7H'\u008cbp?\u0005d\u000f\u009e\u00e3\u00e4\u00e0U(\u00c34<\u0010 \u0081\u00d9(\u00ec`XE\u00eeJ-\u000e,o\u00b2\u00a20^\u00c0\u00f7\u00b4kTw?_]3\u00f1!\u001f\u00abq\u0006\u0001\u00ac(i\u009e\u00ffS\u00be\u0084U\u0081\u001e\u0096\u00de\u00f38\u0011\u009b\u00e4\u00e18\fn\OBFSTR\u0019\u00b4\u00f9\u00e9\u00a1\u0097 \u0085\u00f7\u000fs>b\u00ed\u00d6WA\u009f\u00db@\u0084\u00d1\u0004{u\u00e3\u00c2\u00da\u00be\u00f2\u00a0\u00bdzCV\u0019\b\u00ad\u00ff\u0018\u00d8n\u0088>\u00fe\u0001\u008e\u00c1\u0099p\u0086\u00c6\u00a9\u00b9v\u008e\u00b8\u0002eq\u00ae~s\u009f\u0010\u0080|\u0011\u00bf\u00b2\u00ee@.$\u00ca\u0090\u00f9\u00a5\u007fQ\u008f\u0010\u0019\u00b0\u0015\u00ab\u008f\u00bd\u00a7\u0018|y/\u00fb-!\u0093V \u00e2\u00a19\u00ba=\u0010/p\u00c0\u00fe\u0002\u00bb\u00d3\u00c2\u0000\u00cc\u0015\u00af\u00a1\u00b7P\u00a6\u009c\u00026\u00b3\u0082Yt9=\u0003 \u00be\u0084\u0015e\u00c7\"\u0087\u00dac\u00f9}\u00e9\u000b\u00bc\fz\u0012thl\u00ed\u00d6\u00b5\u00c1\u00a7\u00d5\u00ff\u00a3\u001e\u00d6\u00a2\u00fd@]/L?Q\u00c5\u00c8\u00e0\u00d8\u00b8Q\u00e8\u00f0\u000b\u00e6\u009e\u00c6\u00ff\u00b4\u00fc\u00a9\u00f0\u00f2\u00b9\u00f9\"^\u00b1TW\u00ec\u00a3\u0013\u00c7\u00ca\u00ef\u00ad\u000b\u00e0\u00da\u00f7\u00a2\u00b1\u00ab\u00df\u00echW\u00de\u00ebw\u0000Q\u00a2\u0085\u00b0\u009b2\u00b1\u00a1\u00ff\u00ab\r\u00f4 \n&\u009f\u00af`\u0086S\u00cd\u0097\u008du\u001c0\u0094`\u0087M\u00edmI\u00ef\u00b3\t\u0002\u0099W\u00bbi\u001b\u00eb\u00d43\u0010S\u00cf\u0099\u0095\u00fee\u00b0\u00d1\u0093\u00d1\u0095\u00af\u0091'c\u00cd \u00c2B\u00eb\u00d0V\u009c\u00c1\u0011~4\u007f-Yo6XQ\u00ad\u0018\u00f4\u00ac\u00c9&\u00f9\u00a8\u0082a\u00ca\u00fb)\u0000\u00eb8KV\u0010\u00a4i\r\u0092a\u00da\u001e\u00e4N\t\u0096%\u008d\u00b5xM\u00f7\u0000M\u00f9V\u008f\u00b3p~{\u00fb\u00c5\u0005\u00f1\u00844\u00e1I\u00be\u00d3N\u009a\u00adZr\u00fd%\u00ed\u0001\u00a7\u00b7\u00a0\u00f7\u00ae\u0017\u00d5\u00f5\u0010\u0081\u0085/+\u00f6K\u0010\u00a67\u0087\u001a\u00c0\u0096\u008e=WH\u0086\u0096\u00b1\u00e5\u00e6e\u0082Q\u009b\u001f9\u00dd\u0085\u0012\u00fd\u00c9\u0096)\rp\u00d6\u0007C\u00aa\u0085\u0017-AKr\u00e1\u00d1\u00fa\u00beEn\u00c3\u0099\u008c\u0011\u00c27z\u00bdZT\u0012\u0096\u001e\u0095Q\u00e9\u00b8KmG\u00e7gV\u001f\u001a\u0091\u00e7\u0088\u00f6\u00fc\u00bf\u00b4o\u0080\u008e\u00db \u0002B\u0012\u008een\u00eeB=\u00e0\u0091\u0087\u009c:\f_\u0014;r\n{\u001aa*\u00bf\u0081\f-\u00b3\u00f6M\u00b1 '\u00a2\u00eeS\n\u00afH\u00c1\u0084\u00ffX\u00d4T\u0097.WatermarkWidget)\u001b\u00e6\u0012\u008cj\u00bcGh\u00e4zQ\u00fd\u00d0\u00bdy \u00def\u000bW\u00ff\n\u00de\u00f4 |5\u00f3\u0089;E\u0081\u0083D\u00145\u00d3\u009a\u00e5QW\u009c\u0017\u001cM)\u0003I\u0010z\u00d3\u00c0\u00e9\u00eb\u00eb\u009fp\u00dc\u00c1\u00a95\u00fb\u00cc\u00e3\u0084 6to\u00c3\u0003>\u00ff+d[\n\u00b7O*z\u00d6sk\u0093\u00b0)Ol\u00fa\u00c2\u0014\u00ec\u008f\u00a4\u00de(F\u0010#$\u008eS\u00af\u00bcC\u0014\u00fe\u0090\u00f9E.-\u00de\u009a \u00b0\u00e9\u00e6C\b\u00ff3j\u0006P\u0084g\u00cb\u0006\u00d3\u00e8H\u00c5\u0017j70y$_\u00f8\u0085\u00cc\u0090Nj\u007f\u0018\u0098\u00c1\n\u0097\tpC\u00db\u009f\u0090\u000bk\u00b2r\u00bd2\u0099\u00fb\u0092\u00ec\u001ak\u00c9\u00e2 <\u00c0\u00f6\u00c1\u00ec\u00ba\u0083\u000e\u00ecm\u0001,f\u00d3\u00c9\u0094\u00eb\b\u0094U\u0091v\u00a6;rq\u009cP\u00c7^\u00cc\u0005(WatermarkWidget\u0085\u009aW\nP\u0086#D\u00ff\u00f9\u00f0\u0012hXc\u00daF\u009e}\u00a4D\u00e2\u00c0\u000bZ\u00fa\u00d3\u00bbp\u00b0\u0091IS\u00c1\u00de\u00a8\u009b\u00c6C\u0010\u00ea\u009b\u00b3W\u00b0\u001e\u00f4G\u00f4i>6\u008d\u00aa\u0014\u008c\u0018\u00ec\u00ab\u00b4S\u00beZ\u00c8\u000f\u00021\u00ecD#\u009a\u00fb\u00fe\u0082\u000b\u0005\u00ab\u009c\u00f7\u00f0\u0089\u0018\u00f6v\u009d\u00fdgz\u00ccw\u008e\u00c5\u00a4\u0092U\u00e4\u00f6\u00a0\bkP\u008c\u00b5\u0099\u00ad\u0002 q\u00c8}J\u00d4\u00b5\u00bb8\u00a6\u009aD\u0015\u00dct\u008d\u0088\u00b0eR6\u00d8\u0019\u00bc\u00b1\u00bf\r\u0017X\u00aa*\u00b4z\u0010'#\u00e0\u00ca\u00a8\bnO\u0087c\\X\u00a8\u00da\u00f5\u00b1(\u00de\u00b3,\u00e8\u00ef\u00c7\\f\u0083%'^\u00b2b!.\n\u00c3\u00bf8k\u00da\u00e6\u00d3B\f\u008eM_\u0017\u00d98DV\u00ef\u00dcgd\u00db\u00be\u00102\u001fS\u00b6\u00c1\u00b9\u00ce\u00ceB\u00bcw\u00aa\u00fe,\u001f\u00f5\u0018\u0082\u00f3N6d\u00bb\u000e\u00c2\u00cd\u0089\u00ac}\n~ul\u00baC\u0000\u00b8\u0084\u0089\u00ef\u000f\u0010qL\u00e1#\u00f6Z\u00984;\u00d2\u008b%\u0098\u00b8\u00a4\u00e9\u0010\u000f?\u0096\u0012\u00be\u0014\u00be\rFVoo\u001e\u0089OR\u0010\u00ac\u00a2\u00e8}\u0014b/ \u00fc\u00a9\"\u00c2'0\u00b6\u00958)o\u001a\u00b3`\u0013w\u00b9\u0093\u00bf\n\u0002\u0080\u00f5\u00fb\u0015\u0082\u0082\u00ce@\u00e1\u00ef\u00f4\u0002\u00ba)\u0001\u00fa\u0010\u00db#\u00aeW\u0013\u0081 \u00d9\u0002VZ=BTE\u00c0\u00cc\u00f5\u00bbR\u0003\u0019c}\u001a\u00b3\u00b3\u0010\u00e3\u0019Oh\u0006t7}I4Dl\u0018M\u008c\u00cf\u0018\u0013\u00b0\u00fe]\u00bf\u00b8\u00b3\u00ee;\u0096f\u00bbi\u0092\u0084$e\u0002\u008b5\u00d7\u00fdH\u000e\u0018\u00c0\u000bM;\u00dfD}\u00c4\u0088`\u009d\u00ae\u0000|Uk>\u0003Aw\u0089\u00ed\u00b00\u0010\u00af6d\u00cc\u009cl\u0016\u00f5C\u00a9\u00f7\u00981#\u00abo\u00102rbb&\u0088\u00dd\u00c5\u00da\u00bef\u00b8=\u00a1\u00d2\u00f9 x\u009b\u0093\u00e6z\u00d7z\u007ft\u00aa\u00f9\u00a8\u009fy\u00ba|\u009d\t\u009bl\u008c\u00e1\u00fe\u00da=A\u0099[1w\u00abS\u0010=\u00cd\u00f5\u00d9\u00d9\tN:y\u0017K\u0096\u00ccl\u00ed\u00fc\u0010@\u00b6U\u0002\u000f@\u00f4\u008d\u00a9b\u00b9Na\u00ab\u00cb8@\u008e\u00ab\u0087Z\u00adY\u00f2}\u00a9\u00bf=\u0086q\u0088O\u0083.\u00bbQ*\u009b\u00ba\bno\u00dc\u0015\u00a2;\u00f7\u0002\u009b\u00e9\u00d4f\u00ca#b\u001f\f&\u0014\u00c0\u00f0\u00f3\u0013\u00d1\u00b4\u001c\u0012Y\u00da\u00f0\u00d8\u009fV\u00d6\u00d4I@\u00f5\u001b\f$\u0010\u00a3\u00fc\u00b2\u00f8x}\u00a3\u00cbp\u00ab~\u00b3f\u0012\u0016\u00f5\u0018\fq\u0010\u000e/8iu\u00f9Dpa\u001f\u00d1\u00de5\u00ef>bi\b\u009f\Notifier@\u00cc\u0097(Y\u00a7\u00a4ht\b\b\u0089\u0097@5\u00a5 \u008c\u00bb\u00ce\u00a7o\u0097\u00f0\u009c\u0080i\u0086\u00fa\u008e\u008b*\r\u000b\u00b0\u00feM\u00a1\u001c\u00a2J\u009a\u0082\u0092\u0001\u00b8%\u009e\u00f0!\u00ee\u00b8\u00b2}\u0096\u00b2\u00e9]\u00a3\u00fb\u00d6]<1\u00a7 \u0086\u008d\u0007\u009c_?\u00ce\u00f97f\u00e9\u00f6S\u00edZ\u00efI!\u0091\u000b\u00bb3\u0093\u0097\u00ec\u00e5:!\u0088d\u0094\u00ef g\u0081\u00b4MDP9D;\u0016\u001a\u00d3\b\u00bc}\u0010@\u00d2|\u00dd\u00ae\u00b5\u00ed\u00c8\\vX\u001f\u00bb\u001d\u0003\u0081\u0010\u00d8\u0083\u00d0MLg\u00f6\OBFSTR\u00c6\u00eb&\u001dC\u00c6n\u0010\u008ehG\u00d5\f\u00b0vz\u001b\u00d6\u001a1\u001c\u00f6yJ \u00b2\u00d7L\u009a\u008f\bs\u00dd:I\u00a3\u00d7{\u00d0\u0083\u00c6\u001d\u0090\u00f49\u0081\u00e2\u00f1S\u00fa\u00bcO\u00ce\u00ff7\u00ba[\u0010LsW\u0002ho;\u00b0\u0093%\u0013\r2\u0010\u0007h8\u00ec\u0081|?[\u0003>\u0014\u00bcc@$g_\u00a9\\\u00cc\u00e0^>c\u00ae\u00a9r\u0092\u000eb\u001bk\u00efG\u00d7\u0083k\u00f23\u00e0\u00f0\u009c(\u00a1?\u0012\u00cd\u00ea\u00ff\u0014{\u0083\u00a4c\u00fe%,WatermarkWidget\u0087\u0018\u00a2!_\u00be\u001b-+\u007f\u00bdI!\u00199\r\u00e8\u00e6\u00f8mL\u0094\"G\u00ca\u000e \u0094\u00ad5\u00d5z\t\u008d\u00f7\u00adp\u0013\u001e\u008d\u00e7\u00a7nJ\u0001-6\u00a7\u009f\u00a6\u008c\u00f1R\u00a4\u0083\u001f\u00fb\u00e9\u00ed \u00e0\u00aa\u00a5l\u00d1\u00be\u00c4/\u00bb}\u00f0\u0083\u00e0\u0083\u00bd\u0017\u00bf7\u00c1\r\u0091OC\u00b9\u0018\u00a2\u00c7hx\u0012\u0017\u00af +\u000fF\u00852y\u008e\u008d\u00fd/v\u00d8\u00e7\u00c0hp<-V\u00a24\fE\u00e3\u00fd\u008bT\u00e9\u00e2\u0013\u00e3)\u0010\u009d-\u00f5\u0097\u00c5\u0098\u00ad\u0098\u0092d\u00e68\u0088J\u00aa!\u0010c\u0081\u0081\u00b9\u00f5f\u00d6{\u00f6\u0097; {\u0002\u00c5\u008a \u00f3a\u0012\u00aeR\n\u00ce\u0004\u00055\u00d1\u00a0\u00ec\u0097\u00d0\u0003=\u00cc\b\u0018\u000ea\u00c5\u0080\u00a1\u00d4S0\u0090_\u00f6Z \u001e\u00b9\u00b6\u0080<\u00ee\u00fcCH\u00af\u00af\u00fe,\u00e0\u00f1\u00ab\u00bc\u0083\u00a9t4\u0081\u00bc\u0003\u00a9U\u00f5\u009b\u0094\u00af\u00fdA\u0018\u00cd\u0000ZLab\u00f2}\u00b3 \u00b8?\u00e6'\u00fey\b_\u00f7\u00db\u0088\u0099\u00bf\u00c0\u0018\u001a\u0086\u0080\t\u00fe\u0015\u00cd\u00f8?z\u00ebL\u009d\u00f3\u00fa\u00a0\"C\u000bO\u00db\u0088\u00ad+ @\u00b0\u0011NJ\u00d8(+\u00f7\u00da\u009d\u00d4\u00c9Z\u00b8\u00efK\u0092\u008e\u009d\u00e9\u00b8\u00e2\tW\u00a7\u00b4\u00cbZ\u0090\u00dd\u0011\u0010\f\u00ccytm9\u00b91~W^\u008fo\u008d\u00aa\u00c4 \u0010\u001c2\u00ac/\u0018\u0083T\u00cc\u00f3\u00ea\u00cdO\fT\u00f4\u00a3\u00d9W)n\u00b9\u008d%\u00f5\u00d1y\u0017\u00b5u\bn \u0096Q\u00e4\u0088\u00ff\u00c1\u0003\u0018\b{<@\u000ec\u00bd\u00b1\u0089\u00c6\u00a9\\\u00ae\u00b8\u0002\u00ed\u0083\u00c1\u00da5\u0096\u00cd^<\u0010\u00a1\u00d8]u\u00ddBI\u0002\u00bb\u0006\u00b0\u00ad\u009b\u00b4\u0084> \u00a5\u0095\u00b3\u009cg\u0018\f9'\u00b6\u00b6\u00e7\u00d8\u00e35\u0098u\u00da\u00a8+\u00ef\f\u00b8\u0013\u00ccs\u00ac\u00d4\u0000M`\t\u0018<\u0093\u00d1\u00d5p\u00c2\u00f3\u001cn^\u00cb\u00e3\u00fd\u00ab\u00e9B\u00e0(\u00d8ru\u00e5\u0017\u0092((B\u0088\u00c4?~\"K^?\u0003F\u00a5*-\u0080A\u00e4\u0098\u00b4\u00966j\u00c9\u00c0\u00ff\u00c8\u00ff6\be\u001f\u00d5Z{\u008b\u00bb\u00f3\u00caN\u0010R\u00b7y\u008c\u00deS\u008dy\u0011@\u008f\u00e2x\u008f#-\u0010\u00f8\u0093H\u00c6\u0005\u0018\u00eb%\u0093\u00cas\u00ce\u00a0/\u001c|\u0010m\u00ffE\u00c9\u00a4\u0016\u000f\u009ah\r\u007ff1\u00a1\u008c\u00a1 \u00ac\u0090\u00e0{\u00e1t\u000b[z7\u000e,\u00a4\u0085\u00cal\u00151Z\u00e7\u00d6\u00e8,\u00f2ME0\u00f3\u00fa\u0088\u00af\u0011\u0010\u00f5\u00a3\u001c\u00f2\u0080\u00ea\u000f\u0083\u00cf\n\u00f9\u008d\u00f2Vu\u00f2\u0018r\u0089\u00f3\u0082\u0091]\u0095=\u0081\u001c\u0099\u00c0\u008bjo\u00d4r\u0097\u00b9\u0088\u0097kB\u00bb8y3\u00f7\tR\u001f\u000f#\u00a0v\r\u0084f\MessageAppend\u00ed\u00c6\u009da\u00ef\u0001\u00ff\u00f4(2F\u00a5\u00e8\u00af\u008bE\u00fe\u00a8\u001dJK\u0007s\u00cc\u00c7\u00b8\f\u00f2\u0019\u00a40\u008b\u00c0j\u00e7\u0010\u00cbT^E| \u00a7\u0088\u008c\u009d\\\u0080\u008e\u00a7\u00dc\u0087\u001e\u00d0\b\u0018\u0091\u00c2an\u00d8e\u0001\AutoEz\r\u009a.z('\u00c7?I\u0010k&\\\fN\u0089\u00e0\u0010\u008c\u00a4\rK\u0016*[U";
                            var24_22 = "a\u00a9s\u00a7\u00d0]\u0096.@Q\u0089r\u00af\u00f3\u00f1\u00ab5\u00d4\u0014\u00fb\u00bd3\u00ee\u00c2\u0092!\u00b7\u00e7\u008f\u00a9B\u0015\u0013)\u00e0\u00ab\u00a8l\u00be\u00d2\u00b6\u001fWZ\u00fa\u00be\u0017iz\u007f\u00f7]\u00f8\u00be^K \u00fd?C\u00dd\u0091\u00fe\u0082\u0095\u009e\u009f\u00c6\u00c4*\u00e4\u00b9\u0005\u00ee\u0093\u00031\u00a0\u00da\u00ed\u008e\u00f9d\u008c\u00af\u00da\u00f4\u0091@\u0018\u0094\u0084r\u00fbo\u00dc\u00a2\u00cd\u00d7U\u00c0<Y\u0007F\u0082\u00e6\u00bd\u00e9\u0082\u00d1\u00b77\u00cd ~\u00bc\u00a4\u00c5\u00a2u\u00ecU\u000b\u007f\u00d4\u00dc\u00bfRM\u0092\u008drc\u00ca\u00fdo9\u00c2\u00d4V\u00e1\u00bb\u00e9\u000e\u00c5j\u0010\u0096Z\u00e7\u00de\u00db^\u00894\u00b8Z\u00b6\u0081\u0083\u0019)\u00e1\u0018\u00cd\u00d2\u00979S\u00e4\u00acqk\u00a1\u0099LSDo\u009e;\u00ba\u00afX-\u0092\u00c9\u00d4\u0018\u00d6\u0007-\u00db\u0003<\u0097\u00e1\u00a8\Trigger\u00df=\bY\u001f\u00ec\u00fc\u00bc?\u00bf\u00e3\u000eB(\u00fd\u00e4Y\u00bf\u00fbC^\u0085\u0091\u0019?\u001dq\u0084\f\u00e61utAScc\u00ba\u00a8\u00f3%WatermarkWidget\u00b1\u00c7\u001f\u00c4\u008df\u00d8L\u00d4%\u00ac\u00ec\u0010\u00a2mJ\u00a3]\u0088+\u0017\u0090Q7\u00e5\u0091V\u00a8H \u0097E/\u00a8\u00a9\u00ec\u00a6\u00a0\u00c4\u0012~\u00dd!\u0014\u00dd\b\u0089\u00be\u00077\u00a1.\u00c5\u00efU\u00c7\u00a9\u009b\u00fea\u00b4\u0082\u0018\u0010\u00ceg\u0091\u00f9-\u00a6\u0084\u0012\u00cdQ%\u00f8Hou&\u001c[hg\u00dbk@ \u00b1\u00834\u00d2\u00e4EZ?\u00bb\u00cf\u00fd\u000bh\u0007\u009a\u009d\u00d6\u00ce\u0001\t\u00f8\u0010\u00dc1\u0094jf\u000eUu\u00d2~\u0018\u00bc\u0004J\f\u00bfQ\u00b5\u00ac\u00cd\u0000\u00d7\u0002\u00ca\nSv;\u00bb@\u00f6\u00d0\u00a7\u00f0X\u0018\u00adZ\u00e84:\u00d3\u0006\u008auT\u0001\u00f4\u0004 A\u00fc\u0082Z\u0084\u00af\u00c6\u0099fV\u0010\u00bdZ\u00ed\u00d5[7\u0086\u001bS\u00b1H\u00f2\r\u00f0\u009e\u00da\u0010\u0014\u00ae\u0094\u00ad\u00d63\u00bbJD\u00b1>/.\u00c1\u00cf\u00e60S\u00f6\u00fa\u00d5&\u00db\u00c3\u0082\u0091\u00cd\u00c8o\u0006\u00cd\u0015\u00ee\u00e9=\\\u00b2\u0015\u00a7O\u0015\u0085e\u001e\u0003!.?\u00e4d\u00e7\u00d62\u008b\u00fc\u00cd\u00c6\u00dd\u0016^\u00db\u0016\f+\u001d0\u00d4\u00b2\u0099l\u00c3\u00fa\u00cc\u00bc\u001e.r\u0003\u00ae\u001b!\u00f4T\u0089m\u00eb\u0003\u00e1\u0017\u00fa\u00ff\u00bb\u00b3x\u00e8\u0011R\u00cf\u00f8\u0005\u008e\u009c\u00dfy\u00dco\u00de\u00a8\u0000&u\u00d9\u009b\u00e8 (1\u00cd\u0000\u00c3\u00fc\u00e7DfD\u000bK<\u00b9\u00ea9+\u00e8A\u00da\tT\u0010P\u0097\u00ae\u0007\u0080\u009dX\u0098\u00fc\u0018+\u00ed\u0090\u0005\u00e5\u00bd\u00e8\u00d4\u00b5\u00bf\u00ff\u00a4\u00db\u00b2\u00e5\u0085[\u00cd=jV\u00a1+\\ \u00a7\u00f2\u00e8|\u00aclt\u00c9\u00d8l\u00e8\u00f2\u00e3\u009fM\u008d}H\\\u009b\u00ce\u0006*\u00dd\u00f6A\u00e8S\u00dcKP'8\u00b1\u00ddg\u00c5\u00aa\u00b2\u0000\u0014e\u00a7 \u00e91\u0092\u00b1\u0000\u00d6b\u00fcyF}6\u00a8D\u00dcr\u00e2\u009fM\u00f8\u00af\u00a5\f\u00b5\u00065\u000f\u009d\u00b3q\u00af\u00c5\u00bf\u00fdYE\u00aeX$N\u00e3,\u00f7\u008f\u00ca\u0010&\u00b26\u00d1\u00edB\u00a4\u009f\u00cao\u00d5\u00fc\u00b3\u00b7\u00fdY\u0010\u0019\u00ea\u008a\u0005l\u0005\u0090\u0000\u00f5\u00bc\u0091\u0093\u00e9\u0096k\u00eb j\u00a9W2\\1+\u00ce\u0099\u0005\u00c0\u009e8Y\u00baC$\n\u0095\u00d8t$mO'\u0097\u00d9e\u00b7\u00e7f\u00b0\u0018\u00d2\u0085\u0083\u00db\u00c3\u00fc\u009e\u0096\u0095D\u00e4\u00d7\u0097\u00d9\u000e\u00de\u0004~JI5\u00ee\u00dd\u0014 M\u008b2\b)\u00eb\u00c3\u0011\u00c26IS>7H'\u008cbp?\u0005d\u000f\u009e\u00e3\u00e4\u00e0U(\u00c34<\u0010 \u0081\u00d9(\u00ec`XE\u00eeJ-\u000e,o\u00b2\u00a20^\u00c0\u00f7\u00b4kTw?_]3\u00f1!\u001f\u00abq\u0006\u0001\u00ac(i\u009e\u00ffS\u00be\u0084U\u0081\u001e\u0096\u00de\u00f38\u0011\u009b\u00e4\u00e18\fn\OBFSTR\u0019\u00b4\u00f9\u00e9\u00a1\u0097 \u0085\u00f7\u000fs>b\u00ed\u00d6WA\u009f\u00db@\u0084\u00d1\u0004{u\u00e3\u00c2\u00da\u00be\u00f2\u00a0\u00bdzCV\u0019\b\u00ad\u00ff\u0018\u00d8n\u0088>\u00fe\u0001\u008e\u00c1\u0099p\u0086\u00c6\u00a9\u00b9v\u008e\u00b8\u0002eq\u00ae~s\u009f\u0010\u0080|\u0011\u00bf\u00b2\u00ee@.$\u00ca\u0090\u00f9\u00a5\u007fQ\u008f\u0010\u0019\u00b0\u0015\u00ab\u008f\u00bd\u00a7\u0018|y/\u00fb-!\u0093V \u00e2\u00a19\u00ba=\u0010/p\u00c0\u00fe\u0002\u00bb\u00d3\u00c2\u0000\u00cc\u0015\u00af\u00a1\u00b7P\u00a6\u009c\u00026\u00b3\u0082Yt9=\u0003 \u00be\u0084\u0015e\u00c7\"\u0087\u00dac\u00f9}\u00e9\u000b\u00bc\fz\u0012thl\u00ed\u00d6\u00b5\u00c1\u00a7\u00d5\u00ff\u00a3\u001e\u00d6\u00a2\u00fd@]/L?Q\u00c5\u00c8\u00e0\u00d8\u00b8Q\u00e8\u00f0\u000b\u00e6\u009e\u00c6\u00ff\u00b4\u00fc\u00a9\u00f0\u00f2\u00b9\u00f9\"^\u00b1TW\u00ec\u00a3\u0013\u00c7\u00ca\u00ef\u00ad\u000b\u00e0\u00da\u00f7\u00a2\u00b1\u00ab\u00df\u00echW\u00de\u00ebw\u0000Q\u00a2\u0085\u00b0\u009b2\u00b1\u00a1\u00ff\u00ab\r\u00f4 \n&\u009f\u00af`\u0086S\u00cd\u0097\u008du\u001c0\u0094`\u0087M\u00edmI\u00ef\u00b3\t\u0002\u0099W\u00bbi\u001b\u00eb\u00d43\u0010S\u00cf\u0099\u0095\u00fee\u00b0\u00d1\u0093\u00d1\u0095\u00af\u0091'c\u00cd \u00c2B\u00eb\u00d0V\u009c\u00c1\u0011~4\u007f-Yo6XQ\u00ad\u0018\u00f4\u00ac\u00c9&\u00f9\u00a8\u0082a\u00ca\u00fb)\u0000\u00eb8KV\u0010\u00a4i\r\u0092a\u00da\u001e\u00e4N\t\u0096%\u008d\u00b5xM\u00f7\u0000M\u00f9V\u008f\u00b3p~{\u00fb\u00c5\u0005\u00f1\u00844\u00e1I\u00be\u00d3N\u009a\u00adZr\u00fd%\u00ed\u0001\u00a7\u00b7\u00a0\u00f7\u00ae\u0017\u00d5\u00f5\u0010\u0081\u0085/+\u00f6K\u0010\u00a67\u0087\u001a\u00c0\u0096\u008e=WH\u0086\u0096\u00b1\u00e5\u00e6e\u0082Q\u009b\u001f9\u00dd\u0085\u0012\u00fd\u00c9\u0096)\rp\u00d6\u0007C\u00aa\u0085\u0017-AKr\u00e1\u00d1\u00fa\u00beEn\u00c3\u0099\u008c\u0011\u00c27z\u00bdZT\u0012\u0096\u001e\u0095Q\u00e9\u00b8KmG\u00e7gV\u001f\u001a\u0091\u00e7\u0088\u00f6\u00fc\u00bf\u00b4o\u0080\u008e\u00db \u0002B\u0012\u008een\u00eeB=\u00e0\u0091\u0087\u009c:\f_\u0014;r\n{\u001aa*\u00bf\u0081\f-\u00b3\u00f6M\u00b1 '\u00a2\u00eeS\n\u00afH\u00c1\u0084\u00ffX\u00d4T\u0097.WatermarkWidget)\u001b\u00e6\u0012\u008cj\u00bcGh\u00e4zQ\u00fd\u00d0\u00bdy \u00def\u000bW\u00ff\n\u00de\u00f4 |5\u00f3\u0089;E\u0081\u0083D\u00145\u00d3\u009a\u00e5QW\u009c\u0017\u001cM)\u0003I\u0010z\u00d3\u00c0\u00e9\u00eb\u00eb\u009fp\u00dc\u00c1\u00a95\u00fb\u00cc\u00e3\u0084 6to\u00c3\u0003>\u00ff+d[\n\u00b7O*z\u00d6sk\u0093\u00b0)Ol\u00fa\u00c2\u0014\u00ec\u008f\u00a4\u00de(F\u0010#$\u008eS\u00af\u00bcC\u0014\u00fe\u0090\u00f9E.-\u00de\u009a \u00b0\u00e9\u00e6C\b\u00ff3j\u0006P\u0084g\u00cb\u0006\u00d3\u00e8H\u00c5\u0017j70y$_\u00f8\u0085\u00cc\u0090Nj\u007f\u0018\u0098\u00c1\n\u0097\tpC\u00db\u009f\u0090\u000bk\u00b2r\u00bd2\u0099\u00fb\u0092\u00ec\u001ak\u00c9\u00e2 <\u00c0\u00f6\u00c1\u00ec\u00ba\u0083\u000e\u00ecm\u0001,f\u00d3\u00c9\u0094\u00eb\b\u0094U\u0091v\u00a6;rq\u009cP\u00c7^\u00cc\u0005(WatermarkWidget\u0085\u009aW\nP\u0086#D\u00ff\u00f9\u00f0\u0012hXc\u00daF\u009e}\u00a4D\u00e2\u00c0\u000bZ\u00fa\u00d3\u00bbp\u00b0\u0091IS\u00c1\u00de\u00a8\u009b\u00c6C\u0010\u00ea\u009b\u00b3W\u00b0\u001e\u00f4G\u00f4i>6\u008d\u00aa\u0014\u008c\u0018\u00ec\u00ab\u00b4S\u00beZ\u00c8\u000f\u00021\u00ecD#\u009a\u00fb\u00fe\u0082\u000b\u0005\u00ab\u009c\u00f7\u00f0\u0089\u0018\u00f6v\u009d\u00fdgz\u00ccw\u008e\u00c5\u00a4\u0092U\u00e4\u00f6\u00a0\bkP\u008c\u00b5\u0099\u00ad\u0002 q\u00c8}J\u00d4\u00b5\u00bb8\u00a6\u009aD\u0015\u00dct\u008d\u0088\u00b0eR6\u00d8\u0019\u00bc\u00b1\u00bf\r\u0017X\u00aa*\u00b4z\u0010'#\u00e0\u00ca\u00a8\bnO\u0087c\\X\u00a8\u00da\u00f5\u00b1(\u00de\u00b3,\u00e8\u00ef\u00c7\\f\u0083%'^\u00b2b!.\n\u00c3\u00bf8k\u00da\u00e6\u00d3B\f\u008eM_\u0017\u00d98DV\u00ef\u00dcgd\u00db\u00be\u00102\u001fS\u00b6\u00c1\u00b9\u00ce\u00ceB\u00bcw\u00aa\u00fe,\u001f\u00f5\u0018\u0082\u00f3N6d\u00bb\u000e\u00c2\u00cd\u0089\u00ac}\n~ul\u00baC\u0000\u00b8\u0084\u0089\u00ef\u000f\u0010qL\u00e1#\u00f6Z\u00984;\u00d2\u008b%\u0098\u00b8\u00a4\u00e9\u0010\u000f?\u0096\u0012\u00be\u0014\u00be\rFVoo\u001e\u0089OR\u0010\u00ac\u00a2\u00e8}\u0014b/ \u00fc\u00a9\"\u00c2'0\u00b6\u00958)o\u001a\u00b3`\u0013w\u00b9\u0093\u00bf\n\u0002\u0080\u00f5\u00fb\u0015\u0082\u0082\u00ce@\u00e1\u00ef\u00f4\u0002\u00ba)\u0001\u00fa\u0010\u00db#\u00aeW\u0013\u0081 \u00d9\u0002VZ=BTE\u00c0\u00cc\u00f5\u00bbR\u0003\u0019c}\u001a\u00b3\u00b3\u0010\u00e3\u0019Oh\u0006t7}I4Dl\u0018M\u008c\u00cf\u0018\u0013\u00b0\u00fe]\u00bf\u00b8\u00b3\u00ee;\u0096f\u00bbi\u0092\u0084$e\u0002\u008b5\u00d7\u00fdH\u000e\u0018\u00c0\u000bM;\u00dfD}\u00c4\u0088`\u009d\u00ae\u0000|Uk>\u0003Aw\u0089\u00ed\u00b00\u0010\u00af6d\u00cc\u009cl\u0016\u00f5C\u00a9\u00f7\u00981#\u00abo\u00102rbb&\u0088\u00dd\u00c5\u00da\u00bef\u00b8=\u00a1\u00d2\u00f9 x\u009b\u0093\u00e6z\u00d7z\u007ft\u00aa\u00f9\u00a8\u009fy\u00ba|\u009d\t\u009bl\u008c\u00e1\u00fe\u00da=A\u0099[1w\u00abS\u0010=\u00cd\u00f5\u00d9\u00d9\tN:y\u0017K\u0096\u00ccl\u00ed\u00fc\u0010@\u00b6U\u0002\u000f@\u00f4\u008d\u00a9b\u00b9Na\u00ab\u00cb8@\u008e\u00ab\u0087Z\u00adY\u00f2}\u00a9\u00bf=\u0086q\u0088O\u0083.\u00bbQ*\u009b\u00ba\bno\u00dc\u0015\u00a2;\u00f7\u0002\u009b\u00e9\u00d4f\u00ca#b\u001f\f&\u0014\u00c0\u00f0\u00f3\u0013\u00d1\u00b4\u001c\u0012Y\u00da\u00f0\u00d8\u009fV\u00d6\u00d4I@\u00f5\u001b\f$\u0010\u00a3\u00fc\u00b2\u00f8x}\u00a3\u00cbp\u00ab~\u00b3f\u0012\u0016\u00f5\u0018\fq\u0010\u000e/8iu\u00f9Dpa\u001f\u00d1\u00de5\u00ef>bi\b\u009f\Notifier@\u00cc\u0097(Y\u00a7\u00a4ht\b\b\u0089\u0097@5\u00a5 \u008c\u00bb\u00ce\u00a7o\u0097\u00f0\u009c\u0080i\u0086\u00fa\u008e\u008b*\r\u000b\u00b0\u00feM\u00a1\u001c\u00a2J\u009a\u0082\u0092\u0001\u00b8%\u009e\u00f0!\u00ee\u00b8\u00b2}\u0096\u00b2\u00e9]\u00a3\u00fb\u00d6]<1\u00a7 \u0086\u008d\u0007\u009c_?\u00ce\u00f97f\u00e9\u00f6S\u00edZ\u00efI!\u0091\u000b\u00bb3\u0093\u0097\u00ec\u00e5:!\u0088d\u0094\u00ef g\u0081\u00b4MDP9D;\u0016\u001a\u00d3\b\u00bc}\u0010@\u00d2|\u00dd\u00ae\u00b5\u00ed\u00c8\\vX\u001f\u00bb\u001d\u0003\u0081\u0010\u00d8\u0083\u00d0MLg\u00f6\OBFSTR\u00c6\u00eb&\u001dC\u00c6n\u0010\u008ehG\u00d5\f\u00b0vz\u001b\u00d6\u001a1\u001c\u00f6yJ \u00b2\u00d7L\u009a\u008f\bs\u00dd:I\u00a3\u00d7{\u00d0\u0083\u00c6\u001d\u0090\u00f49\u0081\u00e2\u00f1S\u00fa\u00bcO\u00ce\u00ff7\u00ba[\u0010LsW\u0002ho;\u00b0\u0093%\u0013\r2\u0010\u0007h8\u00ec\u0081|?[\u0003>\u0014\u00bcc@$g_\u00a9\\\u00cc\u00e0^>c\u00ae\u00a9r\u0092\u000eb\u001bk\u00efG\u00d7\u0083k\u00f23\u00e0\u00f0\u009c(\u00a1?\u0012\u00cd\u00ea\u00ff\u0014{\u0083\u00a4c\u00fe%,WatermarkWidget\u0087\u0018\u00a2!_\u00be\u001b-+\u007f\u00bdI!\u00199\r\u00e8\u00e6\u00f8mL\u0094\"G\u00ca\u000e \u0094\u00ad5\u00d5z\t\u008d\u00f7\u00adp\u0013\u001e\u008d\u00e7\u00a7nJ\u0001-6\u00a7\u009f\u00a6\u008c\u00f1R\u00a4\u0083\u001f\u00fb\u00e9\u00ed \u00e0\u00aa\u00a5l\u00d1\u00be\u00c4/\u00bb}\u00f0\u0083\u00e0\u0083\u00bd\u0017\u00bf7\u00c1\r\u0091OC\u00b9\u0018\u00a2\u00c7hx\u0012\u0017\u00af +\u000fF\u00852y\u008e\u008d\u00fd/v\u00d8\u00e7\u00c0hp<-V\u00a24\fE\u00e3\u00fd\u008bT\u00e9\u00e2\u0013\u00e3)\u0010\u009d-\u00f5\u0097\u00c5\u0098\u00ad\u0098\u0092d\u00e68\u0088J\u00aa!\u0010c\u0081\u0081\u00b9\u00f5f\u00d6{\u00f6\u0097; {\u0002\u00c5\u008a \u00f3a\u0012\u00aeR\n\u00ce\u0004\u00055\u00d1\u00a0\u00ec\u0097\u00d0\u0003=\u00cc\b\u0018\u000ea\u00c5\u0080\u00a1\u00d4S0\u0090_\u00f6Z \u001e\u00b9\u00b6\u0080<\u00ee\u00fcCH\u00af\u00af\u00fe,\u00e0\u00f1\u00ab\u00bc\u0083\u00a9t4\u0081\u00bc\u0003\u00a9U\u00f5\u009b\u0094\u00af\u00fdA\u0018\u00cd\u0000ZLab\u00f2}\u00b3 \u00b8?\u00e6'\u00fey\b_\u00f7\u00db\u0088\u0099\u00bf\u00c0\u0018\u001a\u0086\u0080\t\u00fe\u0015\u00cd\u00f8?z\u00ebL\u009d\u00f3\u00fa\u00a0\"C\u000bO\u00db\u0088\u00ad+ @\u00b0\u0011NJ\u00d8(+\u00f7\u00da\u009d\u00d4\u00c9Z\u00b8\u00efK\u0092\u008e\u009d\u00e9\u00b8\u00e2\tW\u00a7\u00b4\u00cbZ\u0090\u00dd\u0011\u0010\f\u00ccytm9\u00b91~W^\u008fo\u008d\u00aa\u00c4 \u0010\u001c2\u00ac/\u0018\u0083T\u00cc\u00f3\u00ea\u00cdO\fT\u00f4\u00a3\u00d9W)n\u00b9\u008d%\u00f5\u00d1y\u0017\u00b5u\bn \u0096Q\u00e4\u0088\u00ff\u00c1\u0003\u0018\b{<@\u000ec\u00bd\u00b1\u0089\u00c6\u00a9\\\u00ae\u00b8\u0002\u00ed\u0083\u00c1\u00da5\u0096\u00cd^<\u0010\u00a1\u00d8]u\u00ddBI\u0002\u00bb\u0006\u00b0\u00ad\u009b\u00b4\u0084> \u00a5\u0095\u00b3\u009cg\u0018\f9'\u00b6\u00b6\u00e7\u00d8\u00e35\u0098u\u00da\u00a8+\u00ef\f\u00b8\u0013\u00ccs\u00ac\u00d4\u0000M`\t\u0018<\u0093\u00d1\u00d5p\u00c2\u00f3\u001cn^\u00cb\u00e3\u00fd\u00ab\u00e9B\u00e0(\u00d8ru\u00e5\u0017\u0092((B\u0088\u00c4?~\"K^?\u0003F\u00a5*-\u0080A\u00e4\u0098\u00b4\u00966j\u00c9\u00c0\u00ff\u00c8\u00ff6\be\u001f\u00d5Z{\u008b\u00bb\u00f3\u00caN\u0010R\u00b7y\u008c\u00deS\u008dy\u0011@\u008f\u00e2x\u008f#-\u0010\u00f8\u0093H\u00c6\u0005\u0018\u00eb%\u0093\u00cas\u00ce\u00a0/\u001c|\u0010m\u00ffE\u00c9\u00a4\u0016\u000f\u009ah\r\u007ff1\u00a1\u008c\u00a1 \u00ac\u0090\u00e0{\u00e1t\u000b[z7\u000e,\u00a4\u0085\u00cal\u00151Z\u00e7\u00d6\u00e8,\u00f2ME0\u00f3\u00fa\u0088\u00af\u0011\u0010\u00f5\u00a3\u001c\u00f2\u0080\u00ea\u000f\u0083\u00cf\n\u00f9\u008d\u00f2Vu\u00f2\u0018r\u0089\u00f3\u0082\u0091]\u0095=\u0081\u001c\u0099\u00c0\u008bjo\u00d4r\u0097\u00b9\u0088\u0097kB\u00bb8y3\u00f7\tR\u001f\u000f#\u00a0v\r\u0084f\MessageAppend\u00ed\u00c6\u009da\u00ef\u0001\u00ff\u00f4(2F\u00a5\u00e8\u00af\u008bE\u00fe\u00a8\u001dJK\u0007s\u00cc\u00c7\u00b8\f\u00f2\u0019\u00a40\u008b\u00c0j\u00e7\u0010\u00cbT^E| \u00a7\u0088\u008c\u009d\\\u0080\u008e\u00a7\u00dc\u0087\u001e\u00d0\b\u0018\u0091\u00c2an\u00d8e\u0001\AutoEz\r\u009a.z('\u00c7?I\u0010k&\\\fN\u0089\u00e0\u0010\u008c\u00a4\rK\u0016*[U".length();
                            var21_23 = 56;
                            var20_24 = -1;
lbl44:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var20_24;
                                RenderUtil08 = var22_21.substring(ReflectionUtil157, ReflectionUtil157 + var21_23);
                                ItemUtil10 = -1;
                                break block20;
                                break;
                            }
lbl49:
                            // 1 sources

                            while (true) {
                                var25_19[var23_20++] = NameTags.b(var26_25).intern();
                                if ((var20_24 += var21_23) < var24_22) {
                                    var21_23 = var22_21.charAt(var20_24);
                                    ** continue;
                                }
                                var22_21 = "1^v\u008bp\u0083\u00f7\u00c7y\u0013^\u00df\u0081\u0001\u00d3\u0012\u00c5\u00d6\u0099\u00b8\u00ae\u0010Y6\f\u0001\u0086U\u00eeT\u009e\u00a5\u0018n\u00a0\u00c0d\u00ea\u00a9r,\u00a53\u00f3\u000e\u008f\u00cd\u0089,[\u00fc\u00e3\u00f3%P\u001e\u00ad";
                                var24_22 = "1^v\u008bp\u0083\u00f7\u00c7y\u0013^\u00df\u0081\u0001\u00d3\u0012\u00c5\u00d6\u0099\u00b8\u00ae\u0010Y6\f\u0001\u0086U\u00eeT\u009e\u00a5\u0018n\u00a0\u00c0d\u00ea\u00a9r,\u00a53\u00f3\u000e\u008f\u00cd\u0089,[\u00fc\u00e3\u00f3%P\u001e\u00ad".length();
                                var21_23 = 32;
                                var20_24 = -1;
lbl58:
                                // WatermarkWidget sources

                                while (true) {
                                    v10 = ++var20_24;
                                    RenderUtil08 = var22_21.substring(v10, v10 + var21_23);
                                    ItemUtil10 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl63:
                            // 1 sources

                            while (true) {
                                var25_19[var23_20++] = NameTags.b(var26_25).intern();
                                if ((var20_24 += var21_23) < var24_22) {
                                    var21_23 = var22_21.charAt(var20_24);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_25 = var18_17.doFinal(RenderUtil08.getBytes("ISO-8859-1"));
                        switch (ItemUtil10) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl75:
                            // 1 sources

                            ** continue;
                        }
                    }
                    NameTags.k = var25_19;
                    NameTags.l = new String[112];
                    NameTags.B = new HashMap<K, V>(13);
                    var7_26 = Cipher.getInstance("DES/CBC/NoPadding");
                    v11 = SecretKeyFactory.getInstance("DES");
                    v12 = new byte[8];
                    v13 = v12;
                    v12[0] = (byte)(var27 >>> 56);
                    for (var8_27 = 1; var8_27 < 8; ++var8_27) {
                        v13 = v13;
                        v13[var8_27] = (byte)(var27 << var8_27 * 8 >>> 56);
                    }
                    var7_26.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                    var13_28 = new long[106];
                    var10_29 = 0;
                    var11_30 = ":4P\u0093B\u00ff\u00e92U\f\u00be\u00fe,\u00bf~\u00ddB\u0001\u00e0\u0019#ZT\u00ff\u0099\u0017M*@M\u00d3\u0003[\u0085\u0085=\u00ab/RY\u0085E|\u00dc\u008d\u00c3\u00efG\u001f`\u00d1\u00b2l<\u0005\u00df\u00b3\u001d\"sU\u008e3+j7\u0092\u00c4\u0088\u00e1\u0003\u00e1\u00cd\u00a9\u001a\u00f0\u00a1H\u0019U\u009c\u00f9\u00d0\u0019\b\u00c9\\\u001a\u0000\u0003\u0096\u0089\u00f9\u00c9PY#\u009e\u0092<\u0086\u0091\u0081\u0097\u00edkp\n9\u00d4\u00ff\u00a3i\u00bc\u0011{\u0011\u00fd\u009a\u00c9&\u001d\u00d9\u00a8\u00bbnsP\f\u008b3A\u0007>\u001d\u00d3i,\u0099s\u0005X;\u000f\u0096\u000f\u000f\u00c5m';5m\u00d3]!\u00e0e\u00b3_\u0002\u00b1\u000bns7\u00f2\u00cc\u00f2\u00abx|[v\u0091)!\u00d3\u0017H\u00bdB1Q0\u0084d=\u00c0\u00e4\u00a5\u001c\u00b9\u00faVI\u008f\u00ab\u0002\u009b\u00d4\u001f\u001f\u0002ho6\u0082\u00d1Q\u00824\u00bd\u00f6{\u0017\u00caE\u0086\u00f4\u00f1[\u0015;\u001a\u00e4\u00fa\u0010\u008bP\u0019iAP\u008fa\u008e\u008dKl\u00b0\u00e9\u00cd\u00cf\u0095E(fx\u00b0\u00b1\u00c5:}\u001c\u00a4\u00f6\u00ecK\u00f2\u00f6 \u0002\u008fjm\u00b7!\u0006\u00d5.i\u0098\n\u00ffZ\u00fa\u00ca7\u007fE-\u00b4\u00db>\u00d8@F\u00a5\u00c9\u0086\u00bfO;\u00af\u0017\u00ef\u00ce\u0093\u001b\u00fb\u00f7\u001c\u00a2\u0016\u00eb\u00f9\u00f3\u00cd\u00a6\bH\r\u0015y\u00ee7\u00d9\u001b#\u00c1\u00960F\u00b4\u00b4\u0013gI\r\u0005\u00d7\u00e1Z\u00c3\u00feH\u0084\u00f7\u00f8]n\u000b\u008e @P\u00f8u\u009d\u00a8\u0094}>\u00b6\u009fc\u00c1\u00a8\u00f14S2b\u000b\u00f3cv\u0081f\u00e0\u00bd9Q-\u00d9\u00a1\u0015\u00b3\n53\u0004\u0099\u001c\u000b\u0017\u0095\u0012\u00d3\u00bcr\u00a3Z\u00ef'gh=\u00a25xe!\u0087t1\u00bf\u00bb\u00cf\u00b3\u0012\u00f2\u009a\u0094DR\u00ba\u009d\u00b3\u00e9\u00fa\u00bec$/S\u008f\u0099\u008d-\u00bd\u0011\u00ae\u00b1\u00c0\u00bbwf\u0015\u0016\u009d`\u00d6\b\u00ff\u00fe\u000bu\u0016\u00b9\u00c4]\u001d\u0013\u008e8o\u0081}\u00e80\u0093\u00b1NK[\u0010\u0012\\\u001d\u00c3\u00e0\u00b1\u00d4J\u00beI\u0013q\u0012!\u00f9|I?,\u00e1\u0013\u008a\u009fG\u0011\u009e\u0089G;\u009eQ\u009f\u0015\u00fe\u00b0\u00f7\tZ\u00a0\u00c8>\u00cd\u0005\u00efn\u0001\u00b07w\u00d6u\u00d0JJ\u00a4C\u00d9\u00df\u00c2\u0097\u008c\u001bO\u009a\u00d9\u008b\u00e3\u0096\u0097\u00b5\u00fd(\u00b1x\u001f\u0082\u00d4\u00bd\u0087\u0086~k\u009d\u001f\u0000mM%\u00e7T\u00d3\u008a\u00efi\u00d3\u0099\u0082*\u00cf\u0005esY\u0080\u00af\u00f3-_\u00a5$\u00a2{\b\b\u00b5W9s\u0097\u00ce\u00a1\u00a8\"1\u00ea\u00e41<p\u0082q\u00d8\u009f\u0016\u009f\u00d5\u0093\u00c87\u008e[E\u0090\u00f3\u00a6\u00eaS\u0092\u008f\u00f1\u00d8I\u00cel\u00fei\u00b0\u00d9\u0014\u00bb^>\u00e4\u0095\u00e8\u001c\u0084r}\u00f8&\u009b[:\u00ab\u0088\u00c6\u00ceb\u0098\u00af+\u00b5\u0013\u00c9D\u00c9\u001a\u00c7!\u0083t\u00d9\u00fe\u0095\u00d0\u008e\u009f(\u0001\u0091i\u0095\nOP\u00fc\u009dD\u00d0\u00b3\\\u0006\u00031B\u00a0@\u001d\u00ddEA\Offhand\u0005\u0093\u0016\u00fe\u00ed\u0094Z\u0086wu\u00ecOx;\u00a9?\u009e\u00ecU\u0089\u001b\u0088&\u008d\u00c6BfY\u00fcj\u00fdx\u0098\u001e\u00c4,\u00d9\u0000e~\u008f\u00f8\u0087\u00e5\t/\u00b0\u009806\u00fb\u0010+&%?^\u00e8\u008b\u00e4\u00d5<>m]\u0096\u00f7\u0083_\u00d7\u0082W\u0012L\u008b\u00e6\u00db\u00cc\u000ez\u00fbHv4\u00df\u0005\u001d\r\u00ae.Y\u00a3T\u00eb^\u0016Vk\u00c4Q\u00be\u00e2\u0003\u00e4\u00f0\u001e\u00ff\u00ff\u00f3\u0015/?\u0087.\u00c9\u0006\u0084\u0004\u00af\u00b9\u00f61\u0094\u0087\u00d9|\u00dd\u0082\u00ea\u0091{mB0Vr\u00d6\u00d7\u00a9\u00a9";
                    var12_31 = ":4P\u0093B\u00ff\u00e92U\f\u00be\u00fe,\u00bf~\u00ddB\u0001\u00e0\u0019#ZT\u00ff\u0099\u0017M*@M\u00d3\u0003[\u0085\u0085=\u00ab/RY\u0085E|\u00dc\u008d\u00c3\u00efG\u001f`\u00d1\u00b2l<\u0005\u00df\u00b3\u001d\"sU\u008e3+j7\u0092\u00c4\u0088\u00e1\u0003\u00e1\u00cd\u00a9\u001a\u00f0\u00a1H\u0019U\u009c\u00f9\u00d0\u0019\b\u00c9\\\u001a\u0000\u0003\u0096\u0089\u00f9\u00c9PY#\u009e\u0092<\u0086\u0091\u0081\u0097\u00edkp\n9\u00d4\u00ff\u00a3i\u00bc\u0011{\u0011\u00fd\u009a\u00c9&\u001d\u00d9\u00a8\u00bbnsP\f\u008b3A\u0007>\u001d\u00d3i,\u0099s\u0005X;\u000f\u0096\u000f\u000f\u00c5m';5m\u00d3]!\u00e0e\u00b3_\u0002\u00b1\u000bns7\u00f2\u00cc\u00f2\u00abx|[v\u0091)!\u00d3\u0017H\u00bdB1Q0\u0084d=\u00c0\u00e4\u00a5\u001c\u00b9\u00faVI\u008f\u00ab\u0002\u009b\u00d4\u001f\u001f\u0002ho6\u0082\u00d1Q\u00824\u00bd\u00f6{\u0017\u00caE\u0086\u00f4\u00f1[\u0015;\u001a\u00e4\u00fa\u0010\u008bP\u0019iAP\u008fa\u008e\u008dKl\u00b0\u00e9\u00cd\u00cf\u0095E(fx\u00b0\u00b1\u00c5:}\u001c\u00a4\u00f6\u00ecK\u00f2\u00f6 \u0002\u008fjm\u00b7!\u0006\u00d5.i\u0098\n\u00ffZ\u00fa\u00ca7\u007fE-\u00b4\u00db>\u00d8@F\u00a5\u00c9\u0086\u00bfO;\u00af\u0017\u00ef\u00ce\u0093\u001b\u00fb\u00f7\u001c\u00a2\u0016\u00eb\u00f9\u00f3\u00cd\u00a6\bH\r\u0015y\u00ee7\u00d9\u001b#\u00c1\u00960F\u00b4\u00b4\u0013gI\r\u0005\u00d7\u00e1Z\u00c3\u00feH\u0084\u00f7\u00f8]n\u000b\u008e @P\u00f8u\u009d\u00a8\u0094}>\u00b6\u009fc\u00c1\u00a8\u00f14S2b\u000b\u00f3cv\u0081f\u00e0\u00bd9Q-\u00d9\u00a1\u0015\u00b3\n53\u0004\u0099\u001c\u000b\u0017\u0095\u0012\u00d3\u00bcr\u00a3Z\u00ef'gh=\u00a25xe!\u0087t1\u00bf\u00bb\u00cf\u00b3\u0012\u00f2\u009a\u0094DR\u00ba\u009d\u00b3\u00e9\u00fa\u00bec$/S\u008f\u0099\u008d-\u00bd\u0011\u00ae\u00b1\u00c0\u00bbwf\u0015\u0016\u009d`\u00d6\b\u00ff\u00fe\u000bu\u0016\u00b9\u00c4]\u001d\u0013\u008e8o\u0081}\u00e80\u0093\u00b1NK[\u0010\u0012\\\u001d\u00c3\u00e0\u00b1\u00d4J\u00beI\u0013q\u0012!\u00f9|I?,\u00e1\u0013\u008a\u009fG\u0011\u009e\u0089G;\u009eQ\u009f\u0015\u00fe\u00b0\u00f7\tZ\u00a0\u00c8>\u00cd\u0005\u00efn\u0001\u00b07w\u00d6u\u00d0JJ\u00a4C\u00d9\u00df\u00c2\u0097\u008c\u001bO\u009a\u00d9\u008b\u00e3\u0096\u0097\u00b5\u00fd(\u00b1x\u001f\u0082\u00d4\u00bd\u0087\u0086~k\u009d\u001f\u0000mM%\u00e7T\u00d3\u008a\u00efi\u00d3\u0099\u0082*\u00cf\u0005esY\u0080\u00af\u00f3-_\u00a5$\u00a2{\b\b\u00b5W9s\u0097\u00ce\u00a1\u00a8\"1\u00ea\u00e41<p\u0082q\u00d8\u009f\u0016\u009f\u00d5\u0093\u00c87\u008e[E\u0090\u00f3\u00a6\u00eaS\u0092\u008f\u00f1\u00d8I\u00cel\u00fei\u00b0\u00d9\u0014\u00bb^>\u00e4\u0095\u00e8\u001c\u0084r}\u00f8&\u009b[:\u00ab\u0088\u00c6\u00ceb\u0098\u00af+\u00b5\u0013\u00c9D\u00c9\u001a\u00c7!\u0083t\u00d9\u00fe\u0095\u00d0\u008e\u009f(\u0001\u0091i\u0095\nOP\u00fc\u009dD\u00d0\u00b3\\\u0006\u00031B\u00a0@\u001d\u00ddEA\Offhand\u0005\u0093\u0016\u00fe\u00ed\u0094Z\u0086wu\u00ecOx;\u00a9?\u009e\u00ecU\u0089\u001b\u0088&\u008d\u00c6BfY\u00fcj\u00fdx\u0098\u001e\u00c4,\u00d9\u0000e~\u008f\u00f8\u0087\u00e5\t/\u00b0\u009806\u00fb\u0010+&%?^\u00e8\u008b\u00e4\u00d5<>m]\u0096\u00f7\u0083_\u00d7\u0082W\u0012L\u008b\u00e6\u00db\u00cc\u000ez\u00fbHv4\u00df\u0005\u001d\r\u00ae.Y\u00a3T\u00eb^\u0016Vk\u00c4Q\u00be\u00e2\u0003\u00e4\u00f0\u001e\u00ff\u00ff\u00f3\u0015/?\u0087.\u00c9\u0006\u0084\u0004\u00af\u00b9\u00f61\u0094\u0087\u00d9|\u00dd\u0082\u00ea\u0091{mB0Vr\u00d6\u00d7\u00a9\u00a9".length();
                    var9_32 = 0;
                    while (true) {
                        var14_33 = var11_30.substring(var9_32, var9_32 += 8).getBytes("ISO-8859-1");
                        v14 = var13_28;
                        v15 = var10_29++;
                        v16 = ((long)var14_33[0] & 255L) << 56 | ((long)var14_33[1] & 255L) << 48 | ((long)var14_33[WatermarkWidget] & 255L) << 40 | ((long)var14_33[3] & 255L) << 32 | ((long)var14_33[4] & 255L) << 24 | ((long)var14_33[5] & 255L) << 16 | ((long)var14_33[6] & 255L) << 8 | (long)var14_33[7] & 255L;
                        v17 = -1;
                        break block22;
                        break;
                    }
lbl102:
                    // 1 sources

                    while (true) {
                        v14[v15] = v18;
                        if (var9_32 < var12_31) ** continue;
                        var11_30 = "a\u00f5\u0082\u00a2z\u00a7k\u008a9l{d\u001d\u00b9\u00e5W";
                        var12_31 = "a\u00f5\u0082\u00a2z\u00a7k\u008a9l{d\u001d\u00b9\u00e5W".length();
                        var9_32 = 0;
                        while (true) {
                            var14_33 = var11_30.substring(var9_32, var9_32 += 8).getBytes("ISO-8859-1");
                            v14 = var13_28;
                            v15 = var10_29++;
                            v16 = ((long)var14_33[0] & 255L) << 56 | ((long)var14_33[1] & 255L) << 48 | ((long)var14_33[WatermarkWidget] & 255L) << 40 | ((long)var14_33[3] & 255L) << 32 | ((long)var14_33[4] & 255L) << 24 | ((long)var14_33[5] & 255L) << 16 | ((long)var14_33[6] & 255L) << 8 | (long)var14_33[7] & 255L;
                            v17 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl115:
                    // 1 sources

                    while (true) {
                        v14[v15] = v18;
                        if (var9_32 < var12_31) ** continue;
                        break block23;
                        break;
                    }
                }
                var15_34 = v16;
                var17_35 = var7_26.doFinal(new byte[]{(byte)(var15_34 >>> 56), (byte)(var15_34 >>> 48), (byte)(var15_34 >>> 40), (byte)(var15_34 >>> 32), (byte)(var15_34 >>> 24), (byte)(var15_34 >>> 16), (byte)(var15_34 >>> 8), (byte)var15_34});
                v18 = ((long)var17_35[0] & 255L) << 56 | ((long)var17_35[1] & 255L) << 48 | ((long)var17_35[WatermarkWidget] & 255L) << 40 | ((long)var17_35[3] & 255L) << 32 | ((long)var17_35[4] & 255L) << 24 | ((long)var17_35[5] & 255L) << 16 | ((long)var17_35[6] & 255L) << 8 | (long)var17_35[7] & 255L;
                switch (v17) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl128:
                    // 1 sources

                    ** continue;
                }
            }
            NameTags.v = var13_28;
            NameTags.A = new Integer[106];
            var2_36 = Cipher.getInstance("DES/CBC/NoPadding");
            v19 = SecretKeyFactory.getInstance("DES");
            v20 = new byte[8];
            v21 = v20;
            v20[0] = (byte)(var27 >>> 56);
            for (var3_37 = 1; var3_37 < 8; ++var3_37) {
                v21 = v21;
                v21[var3_37] = (byte)(var27 << var3_37 * 8 >>> 56);
            }
            break block24;
lbl142:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_36.init(WatermarkWidget, (Key)v19.generateSecret(new DESKeySpec(v21)), new IvParameterSpec(new byte[8]));
        var4_39 = 7057242180994198215L;
        var6_40 = var2_36.doFinal(new byte[]{(byte)(var4_39 >>> 56), (byte)(var4_39 >>> 48), (byte)(var4_39 >>> 40), (byte)(var4_39 >>> 32), (byte)(var4_39 >>> 24), (byte)(var4_39 >>> 16), (byte)(var4_39 >>> 8), (byte)var4_39});
        ** while (true)
        var0_38 = ((long)var6_40[0] & 255L) << 56 | ((long)var6_40[1] & 255L) << 48 | ((long)var6_40[WatermarkWidget] & 255L) << 40 | ((long)var6_40[3] & 255L) << 32 | ((long)var6_40[4] & 255L) << 24 | ((long)var6_40[5] & 255L) << 16 | ((long)var6_40[6] & 255L) << 8 | (long)var6_40[7] & 255L;
        2946357968308251367L ^ var27;
        var52_41 = new KProperty[22];
        8668961998964687354L ^ var27;
        635818308738377986L ^ var27;
        var52_41[0] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "seeCatleanUsers", "getSeeCatleanUsers()Lsu/catlean/EnumHolder125;", 0));
        353955682587377203L ^ var27;
        378241641563214410L ^ var27;
        var52_41[1] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "nameMode", "getNameMode()Lsu/catlean/EnumHolder21;", 0));
        2377358237692290695L ^ var27;
        3398541594149825655L ^ var27;
        var52_41[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "components", "getComponents()Lsu/catlean/SettingGroup;", 0));
        5112483746642246719L ^ var27;
        8611311390538931901L ^ var27;
        var52_41[3] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "gamemode", "getGamemode()Z", 0));
        6292627413624448261L ^ var27;
        6524198348734213845L ^ var27;
        var52_41[4] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "ping", "getPing()Z", 0));
        2565572831359463117L ^ var27;
        9058582993826759019L ^ var27;
        var52_41[5] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "hp", "getHp()Z", 0));
        7007619020000295803L ^ var27;
        355759440104544841L ^ var27;
        7432895094600560727L ^ var27;
        var52_41[6] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "distance", "getDistance()Z", 0));
        5338670532323825205L ^ var27;
        8978880552416165170L ^ var27;
        1342264846400456973L ^ var27;
        var52_41[7] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "pops", "getPops()Z", 0));
        8130539667096790101L ^ var27;
        6806382323918192129L ^ var27;
        4944484533037866932L ^ var27;
        var52_41[8] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "enchantss", "getEnchantss()Z", 0));
        2060149269682394456L ^ var27;
        6867997446371590906L ^ var27;
        6550367979318610028L ^ var27;
        var52_41[9] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "onlyHands", "getOnlyHands()Z", 0));
        696032861553117331L ^ var27;
        533766791504254896L ^ var27;
        3524270399755035193L ^ var27;
        var52_41[10] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "potions", "getPotions()Z", 0));
        3401179910633446439L ^ var27;
        3112261029804429123L ^ var27;
        6020447833697212484L ^ var27;
        var52_41[11] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "shulkers", "getShulkers()Z", 0));
        3999453522910913611L ^ var27;
        7992549563702669152L ^ var27;
        2613633731679528179L ^ var27;
        var52_41[12] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "selection", "getSelection()Lsu/catlean/SettingGroup;", 0));
        6392493361911134684L ^ var27;
        2425778479789387292L ^ var27;
        2821173604744329775L ^ var27;
        var52_41[13] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "spawners", "getSpawners()Z", 0));
        6055379628299158338L ^ var27;
        5183548406637590403L ^ var27;
        7177042820474693803L ^ var27;
        var52_41[14] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "entityOwner", "getEntityOwner()Z", 0));
        7412414485336838635L ^ var27;
        9210412988230205586L ^ var27;
        4386832365110158136L ^ var27;
        var52_41[15] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "fillColorA", "getFillColorA()Ljava/awt/Color;", 0));
        1949268461269747471L ^ var27;
        7336894382194609981L ^ var27;
        5901598897903213824L ^ var27;
        var52_41[16] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "outlineColor", "getOutlineColor()Ljava/awt/Color;", 0));
        4350878300535459011L ^ var27;
        7530890379304787977L ^ var27;
        4258342216034727842L ^ var27;
        var52_41[17] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "fillColorF", "getFillColorF()Ljava/awt/Color;", 0));
        1095684016207510519L ^ var27;
        6969803763508677476L ^ var27;
        863345736058025633L ^ var27;
        var52_41[18] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "friendOutlineColor", "getFriendOutlineColor()Ljava/awt/Color;", 0));
        2391282296030026583L ^ var27;
        2068853813900305181L ^ var27;
        9065743159064384085L ^ var27;
        var52_41[19] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "armorMode", "getArmorMode()Lsu/catlean/EnumHolder48;", 0));
        1459348799274868058L ^ var27;
        8617787436160953257L ^ var27;
        1698687222526890919L ^ var27;
        var52_41[20] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "health", "getHealth()Lsu/catlean/EnumHolder147;", 0));
        204927278338326233L ^ var27;
        177175772374806105L ^ var27;
        4529935285826004803L ^ var27;
        var52_41[21] = Reflection.property1(new PropertyReference1Impl(NameTags.class, "healthProvider", "getHealthProvider()Lsu/catlean/EnumHolder109;", 0));
        NameTags.q = var52_41;
        NameTags.t = new NameTags(var43_11);
        8035534534082009023L ^ var27;
        3999453522910913611L ^ var27;
        NameTags.r = SettingFactory.M((ModuleApi)NameTags.t, "see-catlean-users", EnumHolder125.ON, null, null, 12, null, var36_6);
        6525372446448939792L ^ var27;
        3999453522910913611L ^ var27;
        NameTags.s = SettingFactory.M((ModuleApi)NameTags.t, "name-mode", EnumHolder21.FULL, null, null, 12, null, var36_6);
        7755094022088332068L ^ var27;
        NameTags.K = SettingFactory.G(NameTags.t, "components", EnumHolder108.BOOLS, null, var34_5, 4, null);
        206648529793046140L ^ var27;
        8130539667096790101L ^ var27;
        NameTags.w = SettingFactory.R(NameTags.t, "gamemode", false, NameTags.t.A(var48_15), null, 8, var38_7, null);
        7200092164212530086L ^ var27;
        8130539667096790101L ^ var27;
        NameTags.I = SettingFactory.R(NameTags.t, "ping", false, NameTags.t.A(var48_15), null, 8, var38_7, null);
        2518669154172350204L ^ var27;
        8130539667096790101L ^ var27;
        NameTags.m = SettingFactory.R(NameTags.t, "h-p", true, NameTags.t.A(var48_15), null, 8, var38_7, null);
        6485182040182571911L ^ var27;
        8130539667096790101L ^ var27;
        NameTags.S = SettingFactory.R(NameTags.t, "distance", true, NameTags.t.A(var48_15), null, 8, var38_7, null);
        3418525288081714186L ^ var27;
        8130539667096790101L ^ var27;
        NameTags.C = SettingFactory.R(NameTags.t, "totem-pops", true, NameTags.t.A(var48_15), null, 8, var38_7, null);
        3968889608327555161L ^ var27;
        8130539667096790101L ^ var27;
        NameTags.i = SettingFactory.R(NameTags.t, "enchants", true, NameTags.t.A(var48_15), null, 8, var38_7, null);
        4230292610255484585L ^ var27;
        NameTags.X = SettingFactory.j(var31_2, (char)var32_3, NameTags.t, "only-hands-enchants", false, NameTags.t.A(var48_15), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, b(), ()Ljava/lang/Boolean;)(), (char)var33_4);
        7155772910207924801L ^ var27;
        8130539667096790101L ^ var27;
        NameTags.b = SettingFactory.R(NameTags.t, "potions", true, NameTags.t.A(var48_15), null, 8, var38_7, null);
        662644687469507027L ^ var27;
        8130539667096790101L ^ var27;
        NameTags.u = SettingFactory.R(NameTags.t, "shulkers", true, NameTags.t.A(var48_15), null, 8, var38_7, null);
        745862403885748793L ^ var27;
        NameTags.W = SettingFactory.G(NameTags.t, "selection", EnumHolder108.BOOLS, null, var34_5, 4, null);
        6903015165882019526L ^ var27;
        8130539667096790101L ^ var27;
        NameTags.Q = SettingFactory.R(NameTags.t, "spawners", false, NameTags.t.s(var40_8, (byte)var41_9, var42_10), null, 8, var38_7, null);
        2494828719193509144L ^ var27;
        8130539667096790101L ^ var27;
        NameTags.Y = SettingFactory.R(NameTags.t, "entity-owner", false, NameTags.t.s(var40_8, (byte)var41_9, var42_10), null, 8, var38_7, null);
        6077380629495747824L ^ var27;
        5601800041319841383L ^ var27;
        2064527882140314547L ^ var27;
        2064527882140314547L ^ var27;
        5638186595572464744L ^ var27;
        3999453522910913611L ^ var27;
        NameTags.T = SettingFactory.F(NameTags.t, "fill", new Color(150, 150, 150, 255), null, null, 12, var50_16, null);
        8174371437196765584L ^ var27;
        3999453522910913611L ^ var27;
        NameTags.z = SettingFactory.F(NameTags.t, "outline", new Color(-1), null, null, 12, var50_16, null);
        1348275097725719620L ^ var27;
        2064527882140314547L ^ var27;
        2064527882140314547L ^ var27;
        2064527882140314547L ^ var27;
        60022117016984008L ^ var27;
        3999453522910913611L ^ var27;
        NameTags.g = SettingFactory.F(NameTags.t, "friend-fill", new Color(150, 150, 150, 255), null, null, 12, var50_16, null);
        5134483417472289409L ^ var27;
        60022117016984008L ^ var27;
        60022117016984008L ^ var27;
        3999453522910913611L ^ var27;
        NameTags.y = SettingFactory.F(NameTags.t, "friend-outline", new Color(0, 255, 0, 255), null, null, 12, var50_16, null);
        2241208329345590012L ^ var27;
        3999453522910913611L ^ var27;
        NameTags.V = SettingFactory.M((ModuleApi)NameTags.t, "armor-mode", EnumHolder48.Full, null, null, 12, null, var36_6);
        5661119361465931193L ^ var27;
        3999453522910913611L ^ var27;
        NameTags.O = SettingFactory.M((ModuleApi)NameTags.t, "health", EnumHolder147.Number, null, null, 12, null, var36_6);
        783557208077926528L ^ var27;
        3999453522910913611L ^ var27;
        NameTags.L = SettingFactory.M((ModuleApi)NameTags.t, "health-provider", EnumHolder109.Entity, null, null, 12, null, var36_6);
        NameTags.x = new HashMap<K, V>();
        6305881285447325815L ^ var27;
        7412414485336838635L ^ var27;
        7412414485336838635L ^ var27;
        NameTags.o = new Icon("add-friend", var29Fixall, 15, 15);
        NameTags.R = new ClickGuiState(Easing.OUT_QUINT, var0_38, (short)var45_12, (short)var46_13, var47_14);
        NameTags.U = new ReflectionUtil86();
        NameTags.J = new ReflectionUtil86();
        var52_41 = new Pair[NameTags.c("k", (int)16580, (long)(111664618790076580L ^ var27))];
        1902704820645369632L ^ var27;
        3339664046011738435L ^ var27;
        var52_41[0] = TuplesKt.AutoArmor(Character.valueOf('\u1d00'), Character.valueOf('A'));
        1217533411282590377L ^ var27;
        901902394302463944L ^ var27;
        var52_41[1] = TuplesKt.AutoArmor(Character.valueOf('\u0299'), Character.valueOf('B'));
        406604905639789868L ^ var27;
        4346798881130831286L ^ var27;
        var52_41[WatermarkWidget] = TuplesKt.AutoArmor(Character.valueOf('\u1d04'), Character.valueOf('C'));
        5088349310281760329L ^ var27;
        132616047473498994L ^ var27;
        var52_41[3] = TuplesKt.AutoArmor(Character.valueOf('\u1d05'), Character.valueOf('D'));
        2082308322500554461L ^ var27;
        484370751506403451L ^ var27;
        var52_41[4] = TuplesKt.AutoArmor(Character.valueOf('\u1d07'), Character.valueOf('E'));
        2720415785958056978L ^ var27;
        6362494291418390464L ^ var27;
        var52_41[5] = TuplesKt.AutoArmor(Character.valueOf('\ua730'), Character.valueOf('F'));
        132886619518772648L ^ var27;
        103029343247926789L ^ var27;
        3239693276391091967L ^ var27;
        var52_41[6] = TuplesKt.AutoArmor(Character.valueOf('\u0262'), Character.valueOf('G'));
        5338670532323825205L ^ var27;
        1700845755236469380L ^ var27;
        5458410550677731297L ^ var27;
        var52_41[7] = TuplesKt.AutoArmor(Character.valueOf('\u029c'), Character.valueOf('H'));
        8130539667096790101L ^ var27;
        6015561492489343686L ^ var27;
        2495489959597652865L ^ var27;
        var52_41[8] = TuplesKt.AutoArmor(Character.valueOf('\u026a'), Character.valueOf('I'));
        2060149269682394456L ^ var27;
        5533266006753775928L ^ var27;
        5579759763358170531L ^ var27;
        var52_41[9] = TuplesKt.AutoArmor(Character.valueOf('\u1d0a'), Character.valueOf('J'));
        696032861553117331L ^ var27;
        8484024371279026336L ^ var27;
        7224923203695932669L ^ var27;
        var52_41[10] = TuplesKt.AutoArmor(Character.valueOf('\u1d0b'), Character.valueOf('K'));
        3401179910633446439L ^ var27;
        516095158189907972L ^ var27;
        8402352349351766089L ^ var27;
        var52_41[11] = TuplesKt.AutoArmor(Character.valueOf('\u029f'), Character.valueOf('L'));
        3999453522910913611L ^ var27;
        6642046549630755363L ^ var27;
        560472947192059296L ^ var27;
        var52_41[12] = TuplesKt.AutoArmor(Character.valueOf('\u1d0d'), Character.valueOf('M'));
        7889747341679648809L ^ var27;
        7651143919962087296L ^ var27;
        4137697159219710065L ^ var27;
        var52_41[13] = TuplesKt.AutoArmor(Character.valueOf('\u0274'), Character.valueOf('N'));
        3275043215650151580L ^ var27;
        7496636591300797421L ^ var27;
        2285326648777096296L ^ var27;
        var52_41[14] = TuplesKt.AutoArmor(Character.valueOf('\u1d0f'), Character.valueOf('O'));
        7412414485336838635L ^ var27;
        1171013272998044602L ^ var27;
        1578956141387872839L ^ var27;
        var52_41[15] = TuplesKt.AutoArmor(Character.valueOf('\u1d18'), Character.valueOf('P'));
        1949268461269747471L ^ var27;
        3073630220664797682L ^ var27;
        7973153358771656056L ^ var27;
        var52_41[16] = TuplesKt.AutoArmor(Character.valueOf('\ua7af'), Character.valueOf('Q'));
        4350878300535459011L ^ var27;
        7944085902931571928L ^ var27;
        2836072186071704418L ^ var27;
        var52_41[17] = TuplesKt.AutoArmor(Character.valueOf('\u0280'), Character.valueOf('R'));
        1095684016207510519L ^ var27;
        864539030427407835L ^ var27;
        7609822573425838839L ^ var27;
        var52_41[18] = TuplesKt.AutoArmor(Character.valueOf('\ua731'), Character.valueOf('S'));
        2391282296030026583L ^ var27;
        273108186591501727L ^ var27;
        5468134719202100599L ^ var27;
        var52_41[19] = TuplesKt.AutoArmor(Character.valueOf('\u1d1b'), Character.valueOf('T'));
        1459348799274868058L ^ var27;
        8958800603462621869L ^ var27;
        4102681976579249061L ^ var27;
        var52_41[20] = TuplesKt.AutoArmor(Character.valueOf('\u1d1c'), Character.valueOf('U'));
        4261057838977987661L ^ var27;
        360970856696618830L ^ var27;
        6510170642917365653L ^ var27;
        var52_41[21] = TuplesKt.AutoArmor(Character.valueOf('\u1d20'), Character.valueOf('V'));
        2997222463117727596L ^ var27;
        7093477215887833126L ^ var27;
        3365996686369295562L ^ var27;
        var52_41[22] = TuplesKt.AutoArmor(Character.valueOf('\u1d21'), Character.valueOf('W'));
        6424453870496296013L ^ var27;
        3070029940592302941L ^ var27;
        36799599746235111L ^ var27;
        var52_41[23] = TuplesKt.AutoArmor(Character.valueOf('\u028f'), Character.valueOf('Y'));
        4305352164814947190L ^ var27;
        7695866227351013050L ^ var27;
        275752531490201050L ^ var27;
        var52_41[24] = TuplesKt.AutoArmor(Character.valueOf('\u1d22'), Character.valueOf('Z'));
        NameTags.d = MapsKt.mapOf(var52_41);
        NameTags.c = "";
        NameTags.x.put(Enchantments.BLAST_PROTECTION, "B");
        NameTags.x.put(Enchantments.PROTECTION, "P");
        NameTags.x.put(Enchantments.SHARPNESS, "S");
        NameTags.x.put(Enchantments.EFFICIENCY, "E");
        NameTags.x.put(Enchantments.UNBREAKING, "U");
        4058803138143776637L ^ var27;
        NameTags.x.put(Enchantments.POWER, "PO");
        NameTags.x.put(Enchantments.THORNS, "T");
    }

    public static void o(String[] stringArray) {
        e = stringArray;
    }

    public static String[] y() {
        return e;
    }

    private static RuntimeException a(RuntimeException runtimeException) {
        return runtimeException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5420;
        if (l[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])n.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/NameTags", exception);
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
            NameTags.l[n11] = NameTags.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return l[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = NameTags.a(n10, l10);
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
            throw new RuntimeException("su/catlean/NameTags" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x61C9;
        if (A[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = v[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])B.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    B.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/NameTags", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            NameTags.A[n11] = n12;
        }
        return A[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = NameTags.b(n10, l10);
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
            throw new RuntimeException("su/catlean/NameTags" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NameTags.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NameTags.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

