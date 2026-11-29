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

import com.google.common.collect.Lists;
import java.awt.Color;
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
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.EndCrystalItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.TerrainCacheService;
import su.catlean.ClickGuiState;
import su.catlean.CrystalDamageCalc;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PostSyncEvent;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.render.RenderEntityEvent;
import su.catlean.api.event.events.world.AfterEntitySpawn;
import su.catlean.ReflectionUtil16;
import su.catlean.ReflectionUtil22;
import su.catlean.RenderPosition;
import su.catlean.ItemUtil;
import su.catlean.EnumHolder35;
import su.catlean.CrystalConfigState;
import su.catlean.EntityUtil16;
import su.catlean.CrystalWrapper;
import su.catlean.EntityUtil17;
import su.catlean.ReflectionUtil60;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder57;
import su.catlean.VN0csc;
import su.catlean.ItemUtil07;
import su.catlean.MovementEngine;
import su.catlean.EnumHolder72;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.RayTraceUtil;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Blink;
import su.catlean.EnumHolder84;
import su.catlean.WorldUtil04;
import su.catlean.mixins.accessors.ClientboundEntityEventPacketAccessor;
import su.catlean.InteractUtil;
import su.catlean.ReflectionUtil98;
import su.catlean.EnumHolder93;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.DamageData;
import su.catlean.EnumHolder103;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder113;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ReflectionUtil138;
import su.catlean.Offhand;
import su.catlean.EnumHolder127;
import su.catlean.EnumHolder128;
import su.catlean.EnumHolder129;
import su.catlean.UiEnum;
import su.catlean.Internal35;
import su.catlean.ServerPlayers;
import su.catlean.RenderUtil08;
import su.catlean.EntityUtil28;
import su.catlean.TextureUtil;
import su.catlean.InputManager;
import su.catlean.SpeedMine;
import su.catlean.AutoMend;
import su.catlean.LambdaFn29;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn36;
import su.catlean.LambdaFn37;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.EnumHolder157;

public final class AutoCrystal
extends ModuleBase {
    @NotNull
    public static final AutoCrystal V;
    static final KProperty[] x;
    @NotNull
    private static final LambdaFn36 ReflectionUtil59;
    @NotNull
    private static final LambdaFn41 I;
    @NotNull
    private static final BooleanSetting gA;
    @NotNull
    private static final LambdaFn41 t;
    @NotNull
    private static final LambdaFn41 gF;
    @NotNull
    private static final BooleanSetting gW;
    @NotNull
    private static final BooleanSetting z;
    @NotNull
    private static final BooleanSetting ClientCommands;
    @NotNull
    private static final BooleanSetting gB;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final LambdaFn41 m;
    @NotNull
    private static final LambdaFn29 d;
    @NotNull
    private static final LambdaFn36 b;
    @NotNull
    private static final BooleanSetting Internal12;
    @NotNull
    private static final LambdaFn29 gR;
    @NotNull
    private static final LambdaFn33 gK;
    @NotNull
    private static final BooleanSetting ReflectionUtil60;
    @NotNull
    private static final BooleanSetting WorldUtil02;
    @NotNull
    private static final BooleanSetting EnumHolder57;
    @NotNull
    private static final LambdaFn36 T;
    @NotNull
    private static final LambdaFn29 EntityUtil19;
    @NotNull
    private static final BooleanSetting gN;
    @NotNull
    private static final LambdaFn33 gU;
    @NotNull
    private static final BooleanSetting e;
    @NotNull
    private static final BooleanSetting gI;
    @NotNull
    private static final LambdaFn36 n;
    @NotNull
    private static final BooleanSetting i;
    @NotNull
    private static final BooleanSetting J;
    @NotNull
    private static final BooleanSetting gX;
    @NotNull
    private static final LambdaFn29 EntityUtil18;
    @NotNull
    private static final LambdaFn29 w;
    @NotNull
    private static final LambdaFn36 ReflectionUtil65;
    @NotNull
    private static final BooleanSetting ReflectionUtil68;
    @NotNull
    private static final LambdaFn33 M;
    @NotNull
    private static final LambdaFn33 X;
    @NotNull
    private static final LambdaFn33 o;
    @NotNull
    private static final LambdaFn29 A;
    @NotNull
    private static final BooleanSetting g;
    @NotNull
    private static final BooleanSetting gP;
    @NotNull
    private static final LambdaFn33 PacketData;
    @NotNull
    private static final LambdaFn33 EnumHolder55;
    @NotNull
    private static final BooleanSetting S;
    @NotNull
    private static final BooleanSetting N;
    @NotNull
    private static final BooleanSetting ReflectionUtil62;
    @NotNull
    private static final BooleanSetting gH;
    @NotNull
    private static final LambdaFn41 Comparator06;
    @NotNull
    private static final BooleanSetting K;
    @NotNull
    private static final LambdaFn41 O;
    @NotNull
    private static final BooleanSetting EnumHolder60;
    @NotNull
    private static final BooleanSetting Y;
    @NotNull
    private static final LambdaFn33 R;
    @NotNull
    private static final BooleanSetting gD;
    @NotNull
    private static final LambdaFn33 gV;
    @NotNull
    private static final LambdaFn36 ReflectionUtil66;
    @NotNull
    private static final BooleanSetting y;
    @NotNull
    private static final LambdaFn41 ReflectionUtil61;
    @NotNull
    private static final LambdaFn41 gQ;
    @NotNull
    private static final LambdaFn36 EnumHolder58;
    @NotNull
    private static final BooleanSetting Internal11;
    @NotNull
    private static final LambdaFn29 P;
    @NotNull
    private static final LambdaFn29 EnumHolder51;
    @NotNull
    private static final LambdaFn29 gM;
    @NotNull
    private static final BooleanSetting l;
    @NotNull
    private static final BooleanSetting gL;
    @NotNull
    private static final BooleanSetting mA;
    @NotNull
    private static final LambdaFn36 gT;
    @NotNull
    private static final LambdaFn41 gJ;
    @NotNull
    private static final BooleanSetting EnumHolder52;
    @NotNull
    private static final BooleanSetting gG;
    @NotNull
    private static final LambdaFn36 EnumHolder59;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final LambdaFn29 Comparator07;
    @NotNull
    private static final LambdaFn41 gC;
    @NotNull
    private static final LambdaFn41 gY;
    @NotNull
    private static final LambdaFn37 ReflectionUtil67;
    @NotNull
    private static final LambdaFn33 C;
    @Nullable
    private static PlayerEntity u;
    @NotNull
    private static AtomicReference RenderUtil;
    @NotNull
    private static AtomicReference Q;
    @NotNull
    private static AtomicBoolean gE;
    @NotNull
    private static final n k;
    @NotNull
    private static final n Selector;
    @NotNull
    private static final ReflectionUtil84 ReflectionUtil69;
    @NotNull
    private static final n s;
    @NotNull
    private static final n JsonUtil22;
    private static int RenderShapeBatch;
    private static int gO;
    private static int gS;
    private static int Dm2EBc;
    @Nullable
    private static RenderPosition EnumHolder54;
    @Nullable
    private static Function0 r;
    @Nullable
    private static Function0 gZ;
    private static volatile boolean JsonUtil21;
    private static volatile boolean f;
    private static volatile boolean U;
    private static long SoundEntry;
    private static long W;
    private static volatile int ReflectionUtil63;
    @NotNull
    private static final Map JsonUtil31;
    @NotNull
    private static final LinkedList q;
    @NotNull
    private static AtomicReference B;
    private static volatile boolean EnumHolder56;
    @NotNull
    private static ReflectionUtil84 ReflectionUtil64;
    @NotNull
    private static final ClickGuiState L;
    private static int[] EnumHolder53;
    private static final long CrystalDamageCalc;
    private static final String[] UniformBuffer;
    private static final String[] ODEWc;
    private static final Map PolygonRenderPass;
    private static final long[] jb;
    private static final Integer[] obfMemberC;
    private static final Map Reach;
    private static final long[] ClientIdentity;
    private static final Long[] JsonUtil39;
    private static final Map ReflectionInterop;

    private AutoCrystal(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x76C81516372EL;
        super(l11, (String)((Object)AutoCrystal.b("i", (int)20288, (long)(0xC529EA66872899BL ^ l10))), CategoryRegistry.Q(), null, 4, null);
    }

    private final SettingGroup As(int n10, char c10, short s10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x4475605E7F5DL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)ReflectionUtil59.k((short)n11, this, x[0], (short)n12, n13);
    }

    private final EnumHolder35 AG(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x73AA849C1980L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder35)((Object)I.k((short)n10, this, x[1], (short)n11, n12));
    }

    private final boolean U(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x429BB74A7105L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)gA.k((short)n10, this, x[WatermarkWidget], (short)n11, n12);
    }

    private final EnumHolder128 AS(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x23DBFEECE8EDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder128)((Object)t.k((short)n10, this, x[3], (short)n11, n12));
    }

    private final EnumHolder72 Av(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x2518044C42FCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder72)((Object)gF.k((short)n10, this, x[4], (short)n11, n12));
    }

    private final boolean Ak(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x76DD05581B7DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)gW.k((short)n10, this, x[5], (short)n11, n12);
    }

    private final boolean rb(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x33F4BDBE3615L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)z.k((short)n10, this, x[AutoCrystal.c("b", (int)11267, (long)(0x595187B35954F811L ^ l10))], (short)n11, n12);
    }

    private final boolean Ar(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x156C400C2E86L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)ClientCommands.k((short)n10, this, x[AutoCrystal.c("b", (int)18826, (long)(0xA7B2E6B3ED1056EL ^ l10))], (short)n11, n12);
    }

    private final boolean A_(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4BDF7EF0E018L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)gB.k((short)n10, this, x[AutoCrystal.c("b", (int)3754, (long)(0x22AD20F918B98CD4L ^ l10))], (short)n11, n12);
    }

    public final boolean AN(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1D832D7D3E4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, x[AutoCrystal.c("b", (int)11911, (long)(0x12A6D70BD4929FC2L ^ l10))], (short)n11, n12);
    }

    private final UiEnum A4(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x61B64822E192L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (UiEnum)((Object)m.k((short)n10, this, x[AutoCrystal.c("b", (int)13306, (long)(0xC1292F7B7F7306DL ^ l10))], (short)n11, n12));
    }

    private final int R(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x13EC37F7CD8AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)d.k((short)n10, this, x[AutoCrystal.c("b", (int)340, (long)(0x4F15AA7B15F92EBFL ^ l10))], (short)n11, n12)).intValue();
    }

    private final SettingGroup M(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x433329E9C471L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)b.k((short)n10, this, x[AutoCrystal.c("b", (int)9965, (long)(0x61C57759480A8031L ^ l10))], (short)n11, n12);
    }

    private final boolean AH(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x60950C073B0DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Internal12.k((short)n10, this, x[AutoCrystal.c("b", (int)9449, (long)(0x6E271DA924DDFDD7L ^ l10))], (short)n11, n12);
    }

    private final int c(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4D6B0B6F38AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)gR.k((short)n10, this, x[AutoCrystal.c("b", (int)23112, (long)(0x484497D572D3CBB3L ^ l10))], (short)n11, n12)).intValue();
    }

    private final float P(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x66FC02D0352L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)gK.k((short)n10, this, x[AutoCrystal.c("b", (int)16480, (long)(0x30EC868911892125L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final boolean A5(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x5C5C0D8FAFB6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)ReflectionUtil60.k((short)n10, this, x[AutoCrystal.c("b", (int)30061, (long)(0x6E7A9B2EBE2C389AL ^ l10))], (short)n11, n12);
    }

    private final boolean AP(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x6289BBC32BA9L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)WorldUtil02.k((short)n11, this, x[AutoCrystal.c("b", (int)31404, (long)(0x39849347401733B2L ^ l10))], (short)n12, n13);
    }

    private final boolean Ay(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x5D28C7DEFCC7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)EnumHolder57.k((short)n10, this, x[AutoCrystal.c("b", (int)24254, (long)(0x241B208AE4FDC016L ^ l10))], (short)n11, n12);
    }

    private final SettingGroup v(long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x427D34500316L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (SettingGroup)T.k((short)n10, this, x[AutoCrystal.c("b", (int)20831, (long)(0x537C57CB510BB057L ^ l11))], (short)n11, n12);
    }

    private final int AB(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x55ECC2C01187L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)EntityUtil19.k((short)n10, this, x[AutoCrystal.c("b", (int)18390, (long)(0x25393B43FCF73400L ^ l10))], (short)n11, n12)).intValue();
    }

    private final boolean AM(char c10, int n10, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x414D383DF36EL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)gN.k((short)n12, this, x[AutoCrystal.c("b", (int)15280, (long)(0x348B07840C002AC3L ^ l10))], (short)n13, n14);
    }

    private final float T(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x45D07E91FC0DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)gU.k((short)n10, this, x[AutoCrystal.c("b", (int)13070, (long)(0x433520827127AD33L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final boolean Ab(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7F8449F12484L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)e.k((short)n10, this, x[AutoCrystal.c("b", (int)25690, (long)(0x5724415A4351A2D2L ^ l10))], (short)n11, n12);
    }

    public final boolean AZ(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x3178DF05FCEDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)gI.k((short)n10, this, x[AutoCrystal.c("b", (int)23184, (long)(0x50A9E71581BAC46BL ^ l10))], (short)n11, n12);
    }

    private final SettingGroup A6(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x67784CEE6FBEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)n.k((short)n10, this, x[AutoCrystal.c("b", (int)12478, (long)(0xB4FB7EE777A3D5CL ^ l10))], (short)n11, n12);
    }

    private final boolean V(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x27AC94C940BDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)i.k((short)n10, this, x[AutoCrystal.c("b", (int)29729, (long)(0x233493731BFE568DL ^ l10))], (short)n11, n12);
    }

    private final boolean i(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x300C9A67804BL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)J.k((short)n10, this, x[AutoCrystal.c("b", (int)3853, (long)(0x215BE5C7D0ACED45L ^ l11))], (short)n11, n12);
    }

    private final boolean j(char c10, char c11, int n10) {
        long l10 = ((long)c10 << 48 | (long)c11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x5C00311970A5L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)gX.k((short)n11, this, x[AutoCrystal.c("b", (int)8402, (long)(0x6682ABA512173252L ^ l10))], (short)n12, n13);
    }

    private final int K(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4642CF647F90L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)EntityUtil18.k((short)n10, this, x[AutoCrystal.c("b", (int)14885, (long)(0x49C916E53317271FL ^ l10))], (short)n11, n12)).intValue();
    }

    private final int Q(int n10, char c10, short s10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x57B7BA8DEBBCL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)w.k((short)n11, this, x[AutoCrystal.c("b", (int)2713, (long)(0x51408F36B20F0359L ^ l10))], (short)n12, n13)).intValue();
    }

    private final SettingGroup Az(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x571480A0DAADL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)ReflectionUtil65.k((short)n12, this, x[AutoCrystal.c("b", (int)9101, (long)(0x4E49F146CD669B5FL ^ l10))], (short)n13, n14);
    }

    public final boolean AY(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x28B239764188L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)ReflectionUtil68.k((short)n10, this, x[AutoCrystal.c("b", (int)27291, (long)(0x6A0F5C7B6D5A4954L ^ l10))], (short)n11, n12);
    }

    private final float u(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1CA12230491DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)M.k((short)n10, this, x[AutoCrystal.c("b", (int)8994, (long)(0x4C3B4FE3F80C0815L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float f(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x356E3EE5B509L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)X.k((short)n10, this, x[AutoCrystal.c("b", (int)23198, (long)(0x5A36A0BBF7A40DAAL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final float G(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x790717C1FFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)o.k((short)n10, this, x[AutoCrystal.c("b", (int)27070, (long)(0x17CCC00449C14A14L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final int AT(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7FD3CCF37D63L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)A.k((short)n10, this, x[AutoCrystal.c("b", (int)8704, (long)(0x621E029BBA563D2AL ^ l10))], (short)n11, n12)).intValue();
    }

    private final boolean AK(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x342CA2B51D78L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)g.k((short)n10, this, x[AutoCrystal.c("b", (int)16608, (long)(0x71259790F6B73FD3L ^ l10))], (short)n11, n12);
    }

    private final boolean Ao(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4845D68F2508L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)gP.k((short)n10, this, x[AutoCrystal.c("b", (int)18544, (long)(0x642AA3D5E3628F5EL ^ l10))], (short)n11, n12);
    }

    private final float A3(int n10, short s10, char c10) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x44218E0EB192L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)PacketData.k((short)n11, this, x[AutoCrystal.c("b", (int)21555, (long)(0x39ED26A626F7870DL ^ l10))], (short)n12, n13)).floatValue();
    }

    private final float AO(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x2244DFBB3731L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)EnumHolder55.k((short)n10, this, x[AutoCrystal.c("b", (int)19003, (long)(0x17641985AFC91F45L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final boolean AV(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x6651E1073172L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)S.k((short)n10, this, x[AutoCrystal.c("b", (int)24871, (long)(0xBCB86B22D2DB262L ^ l10))], (short)n11, n12);
    }

    private final boolean A(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x2E2E646B7B51L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)N.k((short)n10, this, x[AutoCrystal.c("b", (int)12974, (long)(0x46693B828F242B57L ^ l10))], (short)n11, n12);
    }

    private final boolean Y(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x5BFC84E7E6DEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)ReflectionUtil62.k((short)n10, this, x[AutoCrystal.c("b", (int)17432, (long)(0x594F8E137CDBC069L ^ l10))], (short)n11, n12);
    }

    public final boolean AR(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7412C5D3A237L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)gH.k((short)n10, this, x[AutoCrystal.c("b", (int)22462, (long)(0x61EC57DE55C097F9L ^ l10))], (short)n11, n12);
    }

    private final EnumHolder129 AL(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x44B24B77F03BL;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return (EnumHolder129)((Object)Comparator06.k((short)n11, this, x[AutoCrystal.c("b", (int)9356, (long)(0x1113C541778DB613L ^ l11))], (short)n12, n13));
    }

    private final boolean Aw(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x78BA3F03AA50L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)K.k((short)n10, this, x[AutoCrystal.c("b", (int)18234, (long)(0x718A0C08F8CA8FC9L ^ l10))], (short)n11, n12);
    }

    private final EnumHolder157 Am(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x251E1B0978E8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder157)((Object)O.k((short)n10, this, x[AutoCrystal.c("b", (int)4493, (long)(0x51DC7D9509A80B4DL ^ l10))], (short)n11, n12));
    }

    private final boolean At(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x6310BA0605BCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)EnumHolder60.k((short)n10, this, x[AutoCrystal.c("b", (int)7258, (long)(0x43C9BC5BEF38FBCAL ^ l10))], (short)n11, n12);
    }

    private final boolean J(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x55E153CEAC2FL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)Y.k((short)n11, this, x[AutoCrystal.c("b", (int)25737, (long)(0x2D471632CB2FAABAL ^ l10))], (short)n12, n13);
    }

    private final float Aa(char c10, long l10) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x367FAE222140L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)R.k((short)n10, this, x[AutoCrystal.c("b", (int)12765, (long)(0x58EF5CF9FA4972D9L ^ l11))], (short)n11, n12)).floatValue();
    }

    private final boolean h(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x5ED551894FD3L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)gD.k((short)n11, this, x[AutoCrystal.c("b", (int)13170, (long)(0x3FE4CE53F6AB1EEFL ^ l10))], (short)n12, n13);
    }

    private final float Ac(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x24208D1AA9C2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)gV.k((short)n10, this, x[AutoCrystal.c("b", (int)5334, (long)(0x75BD058A60B65F39L ^ l10))], (short)n11, n12)).floatValue();
    }

    private final SettingGroup Ag(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x17317BB6449BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)ReflectionUtil66.k((short)n10, this, x[AutoCrystal.c("b", (int)19013, (long)(0x6D51AEC53CDCECD4L ^ l10))], (short)n11, n12);
    }

    private final boolean r(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x795B2495510L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)y.k((short)n10, this, x[AutoCrystal.c("b", (int)756, (long)(0x646CCAA0F28335BDL ^ l10))], (short)n11, n12);
    }

    private final EnumHolder93 AD(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x33A28A9E4191L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder93)((Object)ReflectionUtil61.k((short)n10, this, x[AutoCrystal.c("b", (int)7176, (long)(0x77F74B99EDEFBFA8L ^ l10))], (short)n11, n12));
    }

    private final EnumHolder93 C(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x397908D4D8EEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder93)((Object)gQ.k((short)n10, this, x[AutoCrystal.c("b", (int)27115, (long)(0x5D2757DBA02C53B1L ^ l10))], (short)n11, n12));
    }

    private final SettingGroup Aq(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x5F97A44BBB73L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)EnumHolder58.k((short)n10, this, x[AutoCrystal.c("b", (int)1840, (long)(0x685D59ACB3985E18L ^ l10))], (short)n11, n12);
    }

    private final boolean S(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1DAC08F28BF0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Internal11.k((short)n10, this, x[AutoCrystal.c("b", (int)26167, (long)(0x489C4D0292320FB2L ^ l10))], (short)n11, n12);
    }

    private final int rS(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x45B5167B0F3AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)P.k((short)n10, this, x[AutoCrystal.c("b", (int)17148, (long)(0x34DE358671A8AFA2L ^ l10))], (short)n11, n12)).intValue();
    }

    private final int s(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x2E1EA8B8D88BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)EnumHolder51.k((short)n10, this, x[AutoCrystal.c("b", (int)12662, (long)(0x4EF1DB9CB7598BE9L ^ l10))], (short)n11, n12)).intValue();
    }

    private final int AQ(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1BB4708E64C0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)gM.k((short)n10, this, x[AutoCrystal.c("b", (int)4463, (long)(0x7EA3CF9506397F9L ^ l10))], (short)n11, n12)).intValue();
    }

    private final boolean I(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x3F301CBC93E9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)l.k((short)n10, this, x[AutoCrystal.c("b", (int)31274, (long)(0x4300A0558DC60B93L ^ l10))], (short)n11, n12);
    }

    private final boolean L(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x44AAE5370652L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)gL.k((short)n10, this, x[AutoCrystal.c("b", (int)24746, (long)(0x35A916C51B5A84A7L ^ l11))], (short)n11, n12);
    }

    private final boolean Aj(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x16B3D57AED53L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)mA.k((short)n10, this, x[AutoCrystal.c("b", (int)32229, (long)(0x5636E33178A37283L ^ l10))], (short)n11, n12);
    }

    private final SettingGroup Ae(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x488A8E45F897L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)gT.k((short)n12, this, x[AutoCrystal.c("b", (int)1500, (long)(0x2918A1AF40471F22L ^ l10))], (short)n13, n14);
    }

    private final EnumHolder113 k(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x337D5B7859DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder113)((Object)gJ.k((short)n10, this, x[AutoCrystal.c("b", (int)22974, (long)(0x32987E3D130F3E85L ^ l10))], (short)n11, n12));
    }

    private final boolean x(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x10C0423D6043L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)EnumHolder52.k((short)n10, this, x[AutoCrystal.c("b", (int)15994, (long)(0x2EFA3B4B9DEDBC03L ^ l10))], (short)n11, n12);
    }

    private final boolean AX(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7CA49B2D12F3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)gG.k((short)n10, this, x[AutoCrystal.c("b", (int)3101, (long)(0x556DFAC19FE27C95L ^ l10))], (short)n11, n12);
    }

    private final SettingGroup A0(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7907091E5391L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)EnumHolder59.k((short)n10, this, x[AutoCrystal.c("b", (int)18610, (long)(0x586B9CBEC4E87996L ^ l10))], (short)n11, n12);
    }

    private final boolean ro(short s10, char c10, int n10) {
        long l10 = ((long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x46F6704A23D4L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)v.k((short)n11, this, x[AutoCrystal.c("b", (int)23213, (long)(0x409C7038F6219B78L ^ l10))], (short)n12, n13);
    }

    private final int w(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x29508F2FCCFFL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)Comparator07.k((short)n11, this, x[AutoCrystal.c("b", (int)16257, (long)(0x3F8D7777D12D917CL ^ l10))], (short)n12, n13)).intValue();
    }

    private final EnumHolder57 p(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x95BB3D362A5L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder57)((Object)gC.k((short)n12, this, x[AutoCrystal.c("b", (int)3480, (long)(0x6C1F3794EA058D1DL ^ l10))], (short)n13, n14));
    }

    private final EnumHolder127 A1(short s10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x2B6E32147FD3L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder127)((Object)gY.k((short)n12, this, x[AutoCrystal.c("b", (int)7709, (long)(0x625AE224519403D5L ^ l10))], (short)n13, n14));
    }

    private final String ru(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x792539E75CC5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (String)ReflectionUtil67.k((short)n10, this, x[AutoCrystal.c("b", (int)240, (long)(0x6415E769ED87BE58L ^ l10))], (short)n11, n12);
    }

    private final float Ap(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7D40A23001E6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)C.k((short)n10, this, x[AutoCrystal.c("b", (int)25740, (long)(0x598403166540873EL ^ l10))], (short)n11, n12)).floatValue();
    }

    @Nullable
    public final PlayerEntity A7() {
        return u;
    }

    public final void d(@Nullable PlayerEntity playerEntity) {
        u = playerEntity;
    }

    @NotNull
    public final AtomicReference A8() {
        return RenderUtil;
    }

    public final void V(@NotNull AtomicReference atomicReference, long a10) {
        a10 = CrystalDamageCalc ^ a10;
        Intrinsics.checkNotNullParameter(atomicReference, (String)((Object)AutoCrystal.b("i", (int)10067, (long)(0x4DE54BCF734C3E7FL ^ a10))));
        RenderUtil = atomicReference;
    }

    @NotNull
    public final AtomicBoolean An() {
        return gE;
    }

    public final void T(@NotNull AtomicBoolean atomicBoolean, long a10) {
        a10 = CrystalDamageCalc ^ a10;
        Intrinsics.checkNotNullParameter(atomicBoolean, (String)((Object)AutoCrystal.b("i", (int)10067, (long)(0x4DE52DAB8C6750F3L ^ a10))));
        gE = atomicBoolean;
    }

    public final int AE() {
        return Dm2EBc;
    }

    public final void V(int n10) {
        Dm2EBc = n10;
    }

    public final long AA() {
        return SoundEntry;
    }

    public final void D(long l10) {
        SoundEntry = l10;
    }

    public final long Au() {
        return W;
    }

    public final void L(long l10) {
        W = l10;
    }

    @NotNull
    public final Map W() {
        return JsonUtil31;
    }

    @NotNull
    public final LinkedList AF() {
        return q;
    }

    @NotNull
    public final AtomicReference b() {
        return B;
    }

    public final void B(long a10, @NotNull AtomicReference atomicReference) {
        a10 = CrystalDamageCalc ^ a10;
        Intrinsics.checkNotNullParameter(atomicReference, (String)((Object)AutoCrystal.b("i", (int)10067, (long)(0x4DE513B8E4B5E0F5L ^ a10))));
        B = atomicReference;
    }

    public final boolean Al() {
        return EnumHolder56;
    }

    public final void B(boolean bl2) {
        EnumHolder56 = bl2;
    }

    @NotNull
    public final ReflectionUtil84 e() {
        return ReflectionUtil64;
    }

    public final void T(@NotNull ReflectionUtil84 iv2, long a10) {
        a10 = CrystalDamageCalc ^ a10;
        Intrinsics.checkNotNullParameter(iv2, (String)((Object)AutoCrystal.b("i", (int)10997, (long)(0x327CB5F2A6C9F4ACL ^ a10))));
        ReflectionUtil64 = iv2;
    }

    @Override
    public void n(long l10) {
        long l11 = l10 ^ 0x4D38E46CC4A8L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this.d(n10, (short)n11, n12);
    }

    @Override
    public void a(long l10) {
        long l11 = l10 ^ 0x1E43C2695D82L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this.d(n10, (short)n11, n12);
    }

    private final void d(int n10, short s10, int n11) {
        long l10;
        long l11 = l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x78C47467D904L;
        long l13 = l11 ^ 0x4B9B93488AE2L;
        TerrainCacheService.J.S();
        q.clear();
        Selector.S(l12);
        k.S(l12);
        s.E((int)AutoCrystal.c("b", (int)18390, (long)(0x253977EC44A8E252L ^ l10)), l13);
        JsonUtil21 = false;
        Q.set(null);
        RenderUtil.set(null);
        EnumHolder54 = null;
        u = null;
        SoundEntry = 0L;
        ReflectionUtil63 = 0;
        Dm2EBc = 0;
        r = null;
        gZ = null;
    }

    @Flow
    private final void f(PlayerUpdateEvent playerUpdateEvent) {
        block72: {
            Vec3d vec3d;
            Object object;
            Object object2;
            CallSite callSite;
            long l10;
            long l11;
            int n10;
            long l12;
            long l13;
            block71: {
                int n11;
                block69: {
                    long l14;
                    long l15;
                    block70: {
                        long l16;
                        block67: {
                            int n12;
                            block68: {
                                long l17;
                                long l18;
                                int n13;
                                int n14;
                                int n15;
                                long l19;
                                long l20;
                                block66: {
                                    AutoCrystal o62;
                                    Object object3;
                                    long l21;
                                    block64: {
                                        block65: {
                                            long l22;
                                            long l23;
                                            block63: {
                                                block62: {
                                                    PlayerEntity playerEntity;
                                                    block60: {
                                                        float f10;
                                                        long l24;
                                                        long l25;
                                                        long l26;
                                                        long l27;
                                                        block61: {
                                                            int n16;
                                                            long l28;
                                                            block59: {
                                                                AutoCrystal o63;
                                                                long l29;
                                                                long l30;
                                                                long l31;
                                                                block56: {
                                                                    block57: {
                                                                        long l32 = l13 = CrystalDamageCalc ^ 0x4849CF3E505AL;
                                                                        l27 = l32 ^ 0x798E37BF271AL;
                                                                        l26 = l32 ^ 0x6A79A035C2C4L;
                                                                        l12 = l32 ^ 0x588744D97AB2L;
                                                                        l20 = l32 ^ 0x7349FF23006AL;
                                                                        l19 = l32 ^ 0x4C6DE0CCB8AEL;
                                                                        l23 = l32 ^ 0x40B819A881EL;
                                                                        long l33 = l32 ^ 0x51DB75DE70B9L;
                                                                        n15 = (int)(l33 >>> 48);
                                                                        n14 = (int)(l33 << 16 >>> 48);
                                                                        n13 = (int)(l33 << 32 >>> 32);
                                                                        l18 = l32 ^ 0x71F9004300D0L;
                                                                        l25 = l32 ^ 0x427395DEC4F6L;
                                                                        l22 = l32 ^ 0x31669CF8429FL;
                                                                        l15 = l32 ^ 0xC64E750B9FAL;
                                                                        l31 = l32 ^ 0x7CD62225A1D5L;
                                                                        l28 = l32 ^ 0x12913F11FF9AL;
                                                                        long l34 = l32 ^ 0x634CAA3116BL;
                                                                        n10 = (int)(l34 >>> 56);
                                                                        l11 = l34 << 8 >>> 8;
                                                                        l14 = l32 ^ 0x367266446777L;
                                                                        long l35 = l32 ^ 0x51D7D01CDD54L;
                                                                        int n17 = (int)(l35 >>> 48);
                                                                        int n18 = (int)(l35 << 16 >>> 32);
                                                                        int n19 = (int)(l35 << 48 >>> 48);
                                                                        l17 = l32 ^ 0x7D2C5041F797L;
                                                                        l24 = l32 ^ 0x61D7925B074L;
                                                                        l16 = l32 ^ 0x5BB3F91B2F1FL;
                                                                        l30 = l32 ^ 0x3F699C995E8AL;
                                                                        l29 = l32 ^ 0x5AE4222067AEL;
                                                                        l21 = l32 ^ 0x5B71334EB071L;
                                                                        l10 = l32 ^ 0x1DBDBBF9B588L;
                                                                        callSite = su.catlean.ReflectionInterop.a("A", (long)255460605898929414L, (long)l13);
                                                                        try {
                                                                            try {
                                                                                o63 = this;
                                                                                if (callSite == false) break block56;
                                                                                if (o63.A1((short)n17, n18, n19) != EnumHolder127.TECHNO) break block57;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                                            }
                                                                            TextureUtil.E.u();
                                                                        }
                                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                                        }
                                                                    }
                                                                    o63 = this;
                                                                }
                                                                f10 = Math.max(o63.P(l31), this.T(l30)) + 12.0f;
                                                                object3 = new HashMap(JsonUtil31);
                                                                n12 = 0;
                                                                object2 = object3.entrySet().iterator();
                                                                while (object2.hasNext()) {
                                                                    block58: {
                                                                        Map.Entry entry;
                                                                        Map.Entry entry2 = entry = object2.next();
                                                                        boolean bl2 = false;
                                                                        BlockPos blockPos = (BlockPos)entry2.getKey();
                                                                        Long l36 = (Long)entry2.getValue();
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (callSite == false) break block58;
                                                                                    long l37 = Mc.Z();
                                                                                    Intrinsics.checkNotNull(l36);
                                                                                    float f11 = (float)(l37 - l36) - (float)Math.max((int)AutoCrystal.c("b", (int)27006, (long)(0x42205B8FAF897BF5L ^ l13)), EntityUtil28.h(EntityUtil28.o, null, 1, l29, null)) * WatermarkWidget.0f;
                                                                                    n16 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                                                                                    if (callSite == false) break block59;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                                                }
                                                                                if (n16 > 0) {
                                                                                }
                                                                                break block58;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                                            }
                                                                            JsonUtil31.remove(blockPos);
                                                                        }
                                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                                        }
                                                                    }
                                                                    if (callSite != false) continue;
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            playerEntity = u;
                                                                            if (callSite == false) break block60;
                                                                            if (playerEntity == null) break block61;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                                        }
                                                                        PlayerEntity playerEntity = u;
                                                                        playerEntity = playerEntity;
                                                                        Intrinsics.checkNotNull(playerEntity2);
                                                                        if (callSite == false) break block60;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                                    }
                                                                    n16 = playerEntity.isDead();
                                                                }
                                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                                }
                                                            }
                                                            try {
                                                                if (n16 != 0) {
                                                                    ReflectionUtil22.x.E(l28, true);
                                                                    u = null;
                                                                    return;
                                                                }
                                                            }
                                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                            }
                                                        }
                                                        try {
                                                            u = ServerPlayers.c.i(f10, l25, this.k(l27), this.AX(l24), this.x(l26));
                                                            if (callSite == false) break block62;
                                                            playerEntity = u;
                                                        }
                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                        }
                                                    }
                                                    try {
                                                        if (playerEntity != null) break block63;
                                                        RenderUtil.set(null);
                                                        su.catlean.ReflectionUtil60.GuiUtil17.Y();
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                    }
                                                }
                                                return;
                                            }
                                            object3 = this.m(l23);
                                            try {
                                                try {
                                                    o62 = this;
                                                    if (callSite == false) break block64;
                                                    if (!o62.A_(l22)) break block65;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                }
                                                new Thread(() -> AutoCrystal.T((CrystalConfigState)object3)).start();
                                                if (callSite != false) break block66;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                            }
                                        }
                                        o62 = this;
                                    }
                                    o62.H(l21, (CrystalConfigState)object3);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            EnumHolder56 = false;
                                                            n11 = Intrinsics.areEqual(Mc.f(l20).getOffHandStack().getItem(), Items.END_CRYSTAL);
                                                            if (callSite == false) break block67;
                                                            if (n11 != 0) break block68;
                                                        }
                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                        }
                                                        n11 = this.r(l17);
                                                        if (callSite == false) break block67;
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                    }
                                                    if (n11 == 0) break block68;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                                }
                                                n11 = Mc.H((short)((short)n15), (short)((short)n14), (int)n13).options.useKey.isPressed() ? 1 : 0;
                                                if (callSite == false) break block67;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                            }
                                            if (n11 == 0) break block68;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                        }
                                        n11 = Intrinsics.areEqual(Mc.f(l20).getMainHandStack().getItem(), Items.END_CRYSTAL) ? 1 : 0;
                                        if (callSite == false) break block67;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                    }
                                    if (n11 == 0) break block68;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                                }
                                Item[] itemArray = new Item[1];
                                Intrinsics.checkNotNullExpressionValue(Items.ENCHANTED_GOLDEN_APPLE, (String)((Object)AutoCrystal.b("i", (int)19172, (long)(0x22D1E3F3620AA21BL ^ l13))));
                                ItemUtil.I.b(itemArray, l19).t(l18);
                            }
                            n12 = gS;
                            gS = n12 + 1;
                            n11 = n12;
                        }
                        try {
                            try {
                                if (callSite == false) break block69;
                                if (n11 < AutoCrystal.c("b", (int)18390, (long)(0x25395ECE16A4D53AL ^ l13))) break block70;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                            }
                            Item item = Items.END_CRYSTAL;
                            Intrinsics.checkNotNullExpressionValue(item, (String)((Object)AutoCrystal.b("i", (int)4294, (long)(0x1D65910CD3DEF846L ^ l13))));
                            gO = MathHelper.clamp((int)(RenderShapeBatch - ItemUtil.v(ItemUtil.I, item, false, WatermarkWidget, null, l16)), (int)0, (int)AutoCrystal.c("b", (int)22946, (long)(0x11EFC92D123E4B0AL ^ l13)));
                            Item item2 = Items.END_CRYSTAL;
                            Intrinsics.checkNotNullExpressionValue(item2, (String)((Object)AutoCrystal.b("i", (int)4294, (long)(0x1D65910CD3DEF846L ^ l13))));
                            RenderShapeBatch = ItemUtil.v(ItemUtil.I, item2, false, WatermarkWidget, null, l16);
                            gS = 0;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                        }
                    }
                    try {
                        this.rw(l14);
                        object = this;
                        if (callSite == false) break block71;
                        n11 = super.Ak(l15) ? 1 : 0;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                    }
                }
                try {
                    if (n11 == 0) break block72;
                    object = B.get();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                }
            }
            if ((vec3d = (Vec3d)object) != null) {
                block73: {
                    object2 = Rotation.g.Q((byte)n10, l11, vec3d);
                    try {
                        try {
                            InputManager.Z.j(l12, (Rotation)object2, (int)AutoCrystal.c("b", (int)31811, (long)(0x240271F182786ED5L ^ l13)));
                            if (callSite == false) break block73;
                            if (!ReflectionUtil64.C((int)AutoCrystal.c("b", (int)25047, (long)(0xF5ECD8EC0C87358L ^ l13)), l10)) break block72;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                        }
                        B.lazySet(null);
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)281526316083189007L, (long)l13);
                    }
                }
                EnumHolder54 = null;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Flow
    private final void a(PostSyncEvent postSyncEvent) {
        block9: {
            CallSite callSite;
            long l10;
            block8: {
                l10 = CrystalDamageCalc ^ 0x5F4D6F6BAAA0L;
                callSite = su.catlean.ReflectionInterop.a("A", (long)-472452355705286660L, (long)l10);
                try {
                    Function0 function0;
                    Function0 function02;
                    try {
                        function02 = gZ;
                        if (callSite == false) break block8;
                        function0 = function02;
                        if (function02 == null) break block8;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-499273155890253835L, (long)l10);
                    }
                    function02 = function0.invoke();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-499273155890253835L, (long)l10);
                }
            }
            try {
                Function0 function0;
                Function0 function03;
                try {
                    gZ = null;
                    function03 = r;
                    if (callSite == false) break block9;
                    function0 = function03;
                    if (function03 == null) break block9;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-499273155890253835L, (long)l10);
                }
                function03 = function0.invoke();
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-499273155890253835L, (long)l10);
            }
        }
        r = null;
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void V(Render3DEvent var1Fixall) {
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
    private final void W(Render2DEvent render2DEvent) {
        long l10;
        long l11 = l10 = CrystalDamageCalc ^ 0x7894C4C96407L;
        long l12 = l11 ^ 0x16A5078D751EL;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 40);
        int n12 = (int)(l12 << 56 >>> 56);
        long l13 = l11 ^ 0x433F5A2CF47FL;
        int n13 = (int)(l13 >>> 32);
        int n14 = (int)(l13 << 32 >>> 48);
        int n15 = (int)(l13 << 48 >>> 48);
        try {
            if (u == null) {
                return;
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4014148093869498706L, (long)l10);
        }
        try {
            if (Internal35.R[this.p(n13, (char)n14, n15).ordinal()] == WatermarkWidget) {
                RenderUtil08.M.z(n10, n11, (byte)n12);
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)4014148093869498706L, (long)l10);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Flow
    private final void Z(AfterEntitySpawn afterEntitySpawn) {
        block8: {
            AutoCrystal o62;
            AfterEntitySpawn afterEntitySpawPhaseWidget;
            long l10;
            long l11;
            block9: {
                long l12;
                long l13 = l12 = CrystalDamageCalc ^ 0x540BE623D952L;
                l11 = l13 ^ 0x28B6D77416E5L;
                l10 = l13 ^ 0x568527310670L;
                long l14 = l13 ^ 0x43E3CF596973L;
                afterEntitySpawPhaseWidget = afterEntitySpawn;
                boolean bl2 = false;
                CallSite callSite = su.catlean.ReflectionInterop.a("A", (long)-8465772982756983794L, (long)l12);
                try {
                    try {
                        try {
                            try {
                                if (callSite == false || !(afterEntitySpawPhaseWidget.getEntity() instanceof EndCrystalEntity)) break block8;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8439689681225016313L, (long)l12);
                            }
                            o62 = V;
                            if (callSite == false) break block9;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8439689681225016313L, (long)l12);
                        }
                        if (o62.Av(l14) != EnumHolder72.ADD_TO_WORLD) break block8;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8439689681225016313L, (long)l12);
                    }
                    o62 = V;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8439689681225016313L, (long)l12);
                }
            }
            o62.S(afterEntitySpawPhaseWidget.getEntity().getId(), l11, V.W(l10, afterEntitySpawPhaseWidget.getEntity()));
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void X(ReceivePacket var1Fixall) {
        block76: {
            EnumHolder135 = var2_2 = AutoCrystal.ab ^ 10000883336807L;
            Proxy = EnumHolder135 ^ 90174474245090L;
            var4_3 = (int)(Proxy >>> 48);
            var5_4 = (int)(Proxy << 16 >>> 32);
            var6_5 = (int)(Proxy << 48 >>> 48);
            var7_6 = EnumHolder135 ^ 123385029809314L;
            ShaderManager = EnumHolder135 ^ 91951997239985L;
            var9_7 = (int)(ShaderManager >>> 32);
            var10_8 = (int)(ShaderManager << 32 >>> 48);
            var11_9 = (int)(ShaderManager << 48 >>> 48);
            var12_10 = EnumHolder135 ^ 1833151280629L;
            var14_11 = EnumHolder135 ^ 129354521545168L;
            var16_12 = EnumHolder135 ^ 34018999662150L;
            var18_13 = su.catlean.ReflectionInterop.a("A", (long)1564672391421961019L, (long)var2_2);
            try {
                block78: {
                    block77: {
                        block75: {
                            block73: {
                                block74: {
                                    block93: {
                                        block92: {
                                            block91: {
                                                block90: {
                                                    block89: {
                                                        block68: {
                                                            block69: {
                                                                block64: {
                                                                    block65: {
                                                                        block85: {
                                                                            block86: {
                                                                                block67: {
                                                                                    block66: {
                                                                                        block82: {
                                                                                            block81: {
                                                                                                block80: {
                                                                                                    block79: {
                                                                                                        var20_14 = var1Fixall.getPacket();
                                                                                                        var21_15 = false;
                                                                                                        Internal36 = var20_14 instanceof EntitySpawnS2CPacket;
                                                                                                        if (var18_13 == false) break block64;
                                                                                                        if (Internal36 == 0) break block65;
                                                                                                        break block79;
                                                                                                        catch (Exception ReflectionUtil156) {
                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)1573286653457793842L, (long)var2_2);
                                                                                                        }
                                                                                                    }
                                                                                                    ReflectionUtil16.J.x(((EntitySpawnS2CPacket)var20_14).getEntityId(), var12_10);
                                                                                                    Internal36 = (byte)Intrinsics.areEqual(((EntitySpawnS2CPacket)var20_14).getEntityType(), EntityType.END_CRYSTAL);
                                                                                                    if (var18_13 == false) break block64;
                                                                                                    break block80;
                                                                                                    catch (Exception EnumHolder136) {
                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)EnumHolder136, (long)1573286653457793842L, (long)var2_2);
                                                                                                    }
                                                                                                }
                                                                                                if (Internal36 == 0) break block65;
                                                                                                break block81;
                                                                                                catch (Exception EnumHolder137) {
                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)EnumHolder137, (long)1573286653457793842L, (long)var2_2);
                                                                                                }
                                                                                            }
                                                                                            ReflectionUtil157 = AutoCrystal.V;
                                                                                            if (var18_13 == false) break block66;
                                                                                            break block82;
                                                                                            catch (Exception RenderUtil08) {
                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)RenderUtil08, (long)1573286653457793842L, (long)var2_2);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            block83: {
                                                                                                if (AutoCrystal.u == null) break block65;
                                                                                                break block83;
                                                                                                catch (Exception ItemUtil10) {
                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)ItemUtil10, (long)1573286653457793842L, (long)var2_2);
                                                                                                }
                                                                                            }
                                                                                            ReflectionUtil157 = AutoCrystal.V;
                                                                                        }
                                                                                        catch (Exception v10) {
                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v10, (long)1573286653457793842L, (long)var2_2);
                                                                                        }
                                                                                    }
                                                                                    if (var18_13 == false) break block67;
                                                                                    try {
                                                                                        block84: {
                                                                                            if (ReflectionUtil157.Av(var16_12) != EnumHolder72.PACKET) break block65;
                                                                                            break block84;
                                                                                            catch (Exception v11) {
                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v11, (long)1573286653457793842L, (long)var2_2);
                                                                                            }
                                                                                        }
                                                                                        ReflectionUtil157 = AutoCrystal.V;
                                                                                    }
                                                                                    catch (Exception v12) {
                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v12, (long)1573286653457793842L, (long)var2_2);
                                                                                    }
                                                                                }
                                                                                if (var18_13 == false) break block85;
                                                                                if (!ReflectionUtil157.A_(var7_6)) ** GOTO lbl91
                                                                                break block86;
                                                                                catch (Exception v13) {
                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v13, (long)1573286653457793842L, (long)var2_2);
                                                                                }
                                                                            }
                                                                            try {
                                                                                block87: {
                                                                                    new Thread((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, a(net.minecraft.network.packet.Packet ), ()V)(var20_14)).start();
                                                                                    if (var18_13 != false) break block65;
                                                                                    break block87;
                                                                                    catch (Exception v14) {
                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v14, (long)1573286653457793842L, (long)var2_2);
                                                                                    }
                                                                                }
                                                                                ReflectionUtil157 = AutoCrystal.V;
                                                                            }
                                                                            catch (Exception v15) {
                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v15, (long)1573286653457793842L, (long)var2_2);
                                                                            }
                                                                        }
                                                                        v16 = var14_11;
                                                                        ReflectionUtil157.S(((EntitySpawnS2CPacket)var20_14).getEntityId(), v16, new Vec3d(((EntitySpawnS2CPacket)var20_14).getX(), ((EntitySpawnS2CPacket)var20_14).getY(), ((EntitySpawnS2CPacket)var20_14).getZ()));
                                                                    }
                                                                    Internal36 = var20_14 instanceof ExplosionS2CPacket;
                                                                }
                                                                try {
                                                                    if (var18_13 == false) break block68;
                                                                    if (Internal36 == 0) break block69;
                                                                }
                                                                catch (Exception v17) {
                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v17, (long)1573286653457793842L, (long)var2_2);
                                                                }
                                                                v18 = Lists.newArrayList((Iterable)Mc.i((char)var4_3, var5_4, (short)var6_5).getEntities()).iterator();
                                                                Intrinsics.checkNotNullExpressionValue(v18, (String)AutoCrystal.b("i", (int)5848, (long)(2400481409874323575L ^ var2_2)));
                                                                var22_16 = v18;
                                                                while (var22_16.hasNext()) {
                                                                    block72: {
                                                                        block71: {
                                                                            block70: {
                                                                                v19 = var22_16.next();
                                                                                Intrinsics.checkNotNullExpressionValue(v19, (String)AutoCrystal.b("i", (int)17290, (long)(2319698419895745948L ^ var2_2)));
                                                                                var23_17 = (Entity)v19;
                                                                                Internal36 = var23_17 instanceof EndCrystalEntity;
                                                                                if (var18_13 == false) break block68;
                                                                                try {
                                                                                    block88: {
                                                                                        if (var18_13 == false) break block70;
                                                                                        break block88;
                                                                                        catch (Exception v20) {
                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v20, (long)1573286653457793842L, (long)var2_2);
                                                                                        }
                                                                                    }
                                                                                    if (Internal36 == 0) continue;
                                                                                }
                                                                                catch (Exception v21) {
                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v21, (long)1573286653457793842L, (long)var2_2);
                                                                                }
                                                                                cfr_temp_0 = var23_17.squaredDistanceTo(((ExplosionS2CPacket)var20_14).center().x, ((ExplosionS2CPacket)var20_14).center().y, ((ExplosionS2CPacket)var20_14).center().z) - 144.0;
                                                                                v22 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                            }
                                                                            try {
                                                                                if (var18_13 == false) break block71;
                                                                                if (v22 > 0) continue;
                                                                            }
                                                                            catch (Exception v23) {
                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v23, (long)1573286653457793842L, (long)var2_2);
                                                                            }
                                                                            try {
                                                                                v24 = TerrainCacheService.J;
                                                                                v25 = ((EndCrystalEntity)var23_17).getId();
                                                                                if (var18_13 == false) break block72;
                                                                                v22 = v24.p(v25);
                                                                            }
                                                                            catch (Exception v26) {
                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v26, (long)1573286653457793842L, (long)var2_2);
                                                                            }
                                                                        }
                                                                        if (v22) continue;
                                                                        v24 = TerrainCacheService.J;
                                                                        v25 = ((EndCrystalEntity)var23_17).getId();
                                                                    }
                                                                    v24.R(v25, Mc.Z());
                                                                    if (var18_13 != false) continue;
                                                                }
                                                            }
                                                            Internal36 = var20_14 instanceof EntityStatusS2CPacket;
                                                        }
                                                        if (var18_13 == false) break block73;
                                                        if (Internal36 == 0) break block74;
                                                        break block89;
                                                        catch (Exception v27) {
                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v27, (long)1573286653457793842L, (long)var2_2);
                                                        }
                                                    }
                                                    Internal36 = ((EntityStatusS2CPacket)var20_14).getStatus();
                                                    if (var18_13 == false) break block73;
                                                    break block90;
                                                    catch (Exception v28) {
                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v28, (long)1573286653457793842L, (long)var2_2);
                                                    }
                                                }
                                                if (Internal36 != 3) break block74;
                                                break block91;
                                                catch (Exception v29) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v29, (long)1573286653457793842L, (long)var2_2);
                                                }
                                            }
                                            if (AutoCrystal.u == null) break block74;
                                            break block92;
                                            catch (Exception v30) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)v30, (long)1573286653457793842L, (long)var2_2);
                                            }
                                        }
                                        Internal36 = (byte)((ClientboundEntityEventPacketAccessor)var20_14).getEntityId();
                                        if (var18_13 == false) break block73;
                                        break block93;
                                        catch (Exception v31) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)v31, (long)1573286653457793842L, (long)var2_2);
                                        }
                                    }
                                    try {
                                        block94: {
                                            v32 = AutoCrystal.u;
                                            Intrinsics.checkNotNull(v32);
                                            if (Internal36 != v32.getId()) break block74;
                                            break block94;
                                            catch (Exception v33) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)v33, (long)1573286653457793842L, (long)var2_2);
                                            }
                                        }
                                        AutoCrystal.gw.a();
                                    }
                                    catch (Exception v34) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)v34, (long)1573286653457793842L, (long)var2_2);
                                    }
                                }
                                Internal36 = var20_14 instanceof PlaySoundS2CPacket;
                            }
                            if (var18_13 == false) break block75;
                            try {
                                block95: {
                                    if (Internal36 == 0) break block76;
                                    break block95;
                                    catch (Exception v35) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)v35, (long)1573286653457793842L, (long)var2_2);
                                    }
                                }
                                Internal36 = (byte)Intrinsics.areEqual(((PlaySoundS2CPacket)var20_14).getSound().value(), SoundEvents.BLOCK_ANVIL_PLACE);
                            }
                            catch (Exception v36) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)v36, (long)1573286653457793842L, (long)var2_2);
                            }
                        }
                        if (var18_13 == false) break block77;
                        try {
                            block96: {
                                if (Internal36 != 0) ** GOTO lbl249
                                break block96;
                                catch (Exception v37) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)v37, (long)1573286653457793842L, (long)var2_2);
                                }
                            }
                            Internal36 = (byte)Intrinsics.areEqual(((PlaySoundS2CPacket)var20_14).getSound().value(), SoundEvents.BLOCK_ANVIL_LAND);
                        }
                        catch (Exception v38) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)v38, (long)1573286653457793842L, (long)var2_2);
                        }
                    }
                    if (var18_13 == false) break block78;
                    try {
                        block97: {
                            if (Internal36 != 0) ** GOTO lbl249
                            break block97;
                            catch (Exception v39) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)v39, (long)1573286653457793842L, (long)var2_2);
                            }
                        }
                        Internal36 = (byte)Intrinsics.areEqual(((PlaySoundS2CPacket)var20_14).getSound().value(), SoundEvents.BLOCK_ANVIL_FALL);
                    }
                    catch (Exception v40) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)v40, (long)1573286653457793842L, (long)var2_2);
                    }
                }
                try {
                    if (Internal36 == 0) break block76;
lbl249:
                    // 3 sources

                    su.catlean.ReflectionUtil60.f.o();
                }
                catch (Exception v41) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)v41, (long)1573286653457793842L, (long)var2_2);
                }
            }
            catch (Exception var19_18) {
                ItemUtil07.F(this, var9_7, var10_8, (String)AutoCrystal.b("i", (int)28617, (long)(1809351781568090441L ^ var2_2)), false, WatermarkWidget, null, var11_9);
                var19_18.printStackTrace();
            }
        }
    }

    @Flow
    private final void K(SendPacket sendPacket) {
        block5: {
            long l10;
            block7: {
                int n10;
                block6: {
                    CallSite callSite;
                    long l11;
                    block4: {
                        l11 = CrystalDamageCalc ^ 0x77413082E689L;
                        l10 = l11 ^ 0x6EEED9D758BFL;
                        callSite = su.catlean.ReflectionInterop.a("A", (long)-5379361628027714603L, (long)l11);
                        try {
                            n10 = sendPacket.getPacket() instanceof UpdateSelectedSlotC2SPacket;
                            if (callSite == false) break block4;
                            if (n10 == 0) break block5;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5387693040289930276L, (long)l11);
                        }
                        n10 = ReflectionUtil63;
                    }
                    try {
                        if (callSite == false) break block6;
                        if (n10 <= 0) break block7;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5387693040289930276L, (long)l11);
                    }
                    n10 = ReflectionUtil63;
                }
                int n11 = n10;
                ReflectionUtil63 = n11 + -1;
                return;
            }
            JsonUtil22.S(l10);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void S(int var1Fixall, long var2_2, Vec3d var4_3) {
        block45: {
            block52: {
                block51: {
                    block50: {
                        block49: {
                            block48: {
                                block47: {
                                    block46: {
                                        block44: {
                                            block43: {
                                                EnumHolder135 = var2_2 = AutoCrystal.ab ^ var2_2;
                                                var5_4 = EnumHolder135 ^ 59292191265725L;
                                                var7_5 = EnumHolder135 ^ 289479105754L;
                                                var9_6 = EnumHolder135 ^ 43216633497533L;
                                                var11_7 = EnumHolder135 ^ 76899434266234L;
                                                var13_8 = EnumHolder135 ^ 91538557610441L;
                                                var15_9 = EnumHolder135 ^ 130969854592591L;
                                                var17_10 = EnumHolder135 ^ 125657113850925L;
                                                var19_11 = EnumHolder135 ^ 89580472270551L;
                                                var21_12 = EnumHolder135 ^ 30223339856683L;
                                                var23_13 = EnumHolder135 ^ 77027582418517L;
                                                var25_14 = EnumHolder135 ^ 116384614146056L;
                                                var27_15 = EnumHolder135 ^ 29351060514835L;
                                                var29_16 = EnumHolder135 ^ 51232825560356L;
                                                var31_17 = EnumHolder135 ^ 34562999987086L;
                                                var33_18 = su.catlean.ReflectionInterop.a("A", (long)-3576726454307325743L, (long)var2_2);
                                                try {
                                                    try {
                                                        if (var33_18 == false) break block43;
                                                        Proxy = TerrainCacheService.J.G(var31_17, var4_3);
                                                        if (Proxy != null) break block44;
                                                    }
                                                    catch (NoWhenBranchMatchedException ShaderManager) {
                                                        throw su.catlean.ReflectionInterop.a("A", (Object)ShaderManager, (long)-3585058141682607912L, (long)var2_2);
                                                    }
                                                }
                                                catch (NoWhenBranchMatchedException Internal36) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)Internal36, (long)-3585058141682607912L, (long)var2_2);
                                                }
                                            }
                                            return;
                                        }
                                        var34_19 = Proxy;
                                        AutoCrystal.g6 = Mc.Z() - var34_19.w();
                                        ReflectionUtil138.v.C(var15_9);
                                        var35_20 = AutoCrystal.u;
                                        var36_21 = false;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (var33_18 == false || var35_20 == null) break block45;
                                                        }
                                                        catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                            throw su.catlean.ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-3585058141682607912L, (long)var2_2);
                                                        }
                                                        if (var2_2 < 0L) break block45;
                                                        if (!AutoCrystal.gq.s(var27_15, AutoCrystal.V.AB(var19_11))) break block45;
                                                    }
                                                    catch (NoWhenBranchMatchedException EnumHolder136) {
                                                        throw su.catlean.ReflectionInterop.a("A", (Object)EnumHolder136, (long)-3585058141682607912L, (long)var2_2);
                                                    }
                                                    EnumHolder137 = AutoCrystal.V;
                                                    if (var2_2 < 0L || var33_18 == false) break block46;
                                                }
                                                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-3585058141682607912L, (long)var2_2);
                                                }
                                                if (EnumHolder137.AS(var9_6) == EnumHolder128.NO_REACTION) break block45;
                                            }
                                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)RenderUtil08, (long)-3585058141682607912L, (long)var2_2);
                                            }
                                            EnumHolder137 = AutoCrystal.V;
                                        }
                                        catch (NoWhenBranchMatchedException ItemUtil10) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)ItemUtil10, (long)-3585058141682607912L, (long)var2_2);
                                        }
                                    }
                                    try {
                                        try {
                                            v10 = EnumHolder137.obfMemberA(var11_7);
                                            v11 = var33_18;
                                            if (var2_2 > 0L) {
                                                if (v11 == false) break block47;
                                                if (v10) break block45;
                                            }
                                            ** GOTO lbl85
                                        }
                                        catch (NoWhenBranchMatchedException v12) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)v12, (long)-3585058141682607912L, (long)var2_2);
                                        }
                                        v10 = AutoCrystal.V.U(var23_13);
                                    }
                                    catch (NoWhenBranchMatchedException v13) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)v13, (long)-3585058141682607912L, (long)var2_2);
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            v11 = var33_18;
lbl85:
                                            // WatermarkWidget sources

                                            if (v11 == false) break block48;
                                            if (!v10) break block45;
                                        }
                                        catch (NoWhenBranchMatchedException v14) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)v14, (long)-3585058141682607912L, (long)var2_2);
                                        }
                                        v15 = AutoCrystal.V;
                                        if (var33_18 == false) break block49;
                                    }
                                    catch (NoWhenBranchMatchedException v16) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)v16, (long)-3585058141682607912L, (long)var2_2);
                                    }
                                    v10 = v15.AZ(var5_4);
                                }
                                catch (NoWhenBranchMatchedException v17) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)v17, (long)-3585058141682607912L, (long)var2_2);
                                }
                            }
                            if (v10) break block45;
                            v15 = AutoCrystal.V;
                        }
                        var37_22 = v15.J(var35_20, var21_12);
                        try {
                            try {
                                v18 = AutoCrystal.V;
                                if (var33_18 == false) break block50;
                                if (!v18.Ak(var17_10)) break block51;
                            }
                            catch (NoWhenBranchMatchedException v19) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)v19, (long)-3585058141682607912L, (long)var2_2);
                            }
                            v18 = AutoCrystal.V;
                        }
                        catch (NoWhenBranchMatchedException v20) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)v20, (long)-3585058141682607912L, (long)var2_2);
                        }
                    }
                    v18.f(var4_3);
                }
                try {
                    if (var2_2 >= 0L && EntityUtil16.X.c(AutoCrystal.V, var4_3, var37_22, false, var25_14, 0) != null) {
                        AutoCrystal.V.o(var1Fixall, var4_3, var13_8, true);
                    }
                }
                catch (NoWhenBranchMatchedException v21) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)v21, (long)-3585058141682607912L, (long)var2_2);
                }
                try {
                    try {
                        try {
                            try {
                                if (var2_2 <= 0L || AutoCrystal.V.AS(var9_6) != EnumHolder128.ACTION_X) break block45;
                                v22 /* !! */  = AutoCrystal.k;
                                if (var33_18 != false) {
                                }
                                break block52;
                            }
                            catch (NoWhenBranchMatchedException v23) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)v23, (long)-3585058141682607912L, (long)var2_2);
                            }
                            if (v22 /* !! */ .s(var27_15, AutoCrystal.V.c(var7_5))) {
                            }
                            break block45;
                        }
                        catch (NoWhenBranchMatchedException v24) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)v24, (long)-3585058141682607912L, (long)var2_2);
                        }
                        if (var33_18 == false) break block45;
                    }
                    catch (NoWhenBranchMatchedException v25) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)v25, (long)-3585058141682607912L, (long)var2_2);
                    }
                    v22 /* !! */  = AutoCrystal.gk.get();
                }
                catch (NoWhenBranchMatchedException v26) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)v26, (long)-3585058141682607912L, (long)var2_2);
                }
            }
            v27 = (DamageData)v22 /* !! */ ;
            if (v27 != null) {
                var38_23 = v27;
                var39_24 = false;
                AutoCrystal.V.W(var29_16, (BlockHitResult)var38_23.C(), true);
            }
        }
    }

    @Flow
    private final void B(RenderEntityEvent renderEntityEvent) {
        block17: {
            long l10;
            long l11;
            block21: {
                block20: {
                    block22: {
                        CallSite callSite;
                        block19: {
                            PlayerEntity playerEntity;
                            int n10;
                            int n11;
                            int n12;
                            int n13;
                            int n14;
                            int n15;
                            block18: {
                                long l12 = l11 = CrystalDamageCalc ^ 0x6026A215F07EL;
                                long l13 = l12 ^ 0x1420FF692177L;
                                int n16 = (int)(l13 >>> 48);
                                int n17 = (int)(l13 << 16 >>> 48);
                                int n18 = (int)(l13 << 32 >>> 32);
                                long l14 = l12 ^ 0x81F1B7BE0F2L;
                                n15 = (int)(l14 >>> 32);
                                n14 = (int)(l14 << 32 >>> 56);
                                n13 = (int)(l14 << 40 >>> 40);
                                long l15 = l12 ^ 0x7B86000CCE5CL;
                                n12 = (int)(l15 >>> 48);
                                n11 = (int)(l15 << 16 >>> 32);
                                n10 = (int)(l15 << 48 >>> 48);
                                callSite = su.catlean.ReflectionInterop.a("A", (long)-6679427830071185346L, (long)l11);
                                try {
                                    try {
                                        try {
                                            if (!this.ro((short)n16, (char)n17, n18)) break block17;
                                            playerEntity = u;
                                            if (callSite != false) break block18;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6643927799520578261L, (long)l11);
                                        }
                                        if (playerEntity == null) break block17;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6643927799520578261L, (long)l11);
                                    }
                                    playerEntity = renderEntityEvent.getState();
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6643927799520578261L, (long)l11);
                                }
                            }
                            if (playerEntity == null) break block17;
                            int n19 = this.w((char)n12, n11, (char)n10);
                            long l16 = Mc.Z();
                            Entity entity = renderEntityEvent.getState();
                            Intrinsics.checkNotNull(entity);
                            long l17 = l16 - TerrainCacheService.J.m(entity.getId(), n15, (byte)n14, n13);
                            try {
                                try {
                                    long l18 = (long)n19 - l17;
                                    l10 = l18 == 0L ? 0 : (l18 < 0L ? -1 : 1);
                                    if (callSite != false) break block19;
                                    if (l10 > 0) break block20;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6643927799520578261L, (long)l11);
                                }
                                long l19 = l17 - AutoCrystal.e("a", (int)4919, (long)(0x46412AD7456AF27CL ^ l11));
                                l10 = l19 == 0L ? 0 : (l19 < 0L ? -1 : 1);
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6643927799520578261L, (long)l11);
                            }
                        }
                        try {
                            try {
                                if (callSite != false) break block21;
                                if (l10 >= 0) break block22;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6643927799520578261L, (long)l11);
                            }
                            l10 = 1;
                            break block21;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6643927799520578261L, (long)l11);
                        }
                    }
                    l10 = 0;
                    break block21;
                }
                l10 = 0;
            }
            try {
                if (l10 != false) {
                    renderEntityEvent.cancel();
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6643927799520578261L, (long)l11);
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void rw(long var1Fixall) {
        block36: {
            block37: {
                block33: {
                    EnumHolder135 = var1Fixall = AutoCrystal.ab ^ var1Fixall;
                    var3_2 = EnumHolder135 ^ 3049399608384L;
                    var5_3 = EnumHolder135 ^ 78572456478432L;
                    var7_4 = EnumHolder135 ^ 89912507912531L;
                    var9_5 = EnumHolder135 ^ 75355094116047L;
                    var11_6 = EnumHolder135 ^ 59844513217077L;
                    var13_7 = EnumHolder135 ^ 26625771360393L;
                    var15_8 = EnumHolder135 ^ 92357032117837L;
                    var17_9 = EnumHolder135 ^ 48507535996350L;
                    var20_10 = (DamageData)AutoCrystal.gk.get();
                    var21_11 = (CrystalWrapper)AutoCrystal.Q.get();
                    var19_12 = su.catlean.ReflectionInterop.a("A", (long)3901440001942693207L, (long)var1Fixall);
                    try {
                        try {
                            Proxy = this.obfMemberA(var5_3);
                            if (var19_12 != false) break block33;
                            if (!Proxy) {
                            }
                            ** GOTO lbl36
                        }
                        catch (NoWhenBranchMatchedException ShaderManager) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)ShaderManager, (long)3937643728575864898L, (long)var1Fixall);
                        }
                        Proxy = this.U(var9_5);
                    }
                    catch (NoWhenBranchMatchedException Internal36) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)Internal36, (long)3937643728575864898L, (long)var1Fixall);
                    }
                }
                try {
                    block34: {
                        try {
                            try {
                                try {
                                    block35: {
                                        try {
                                            try {
                                                try {
                                                    if (Proxy) break block34;
lbl36:
                                                    // WatermarkWidget sources

                                                    if (var1Fixall <= 0L || var21_11 == null) break block35;
                                                }
                                                catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)3937643728575864898L, (long)var1Fixall);
                                                }
                                                if (var1Fixall >= 0L) {
                                                    if (AutoCrystal.gq.s(var13_7, this.AB(var15_8))) {
                                                    }
                                                }
                                                break block35;
                                            }
                                            catch (NoWhenBranchMatchedException EnumHolder136) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)EnumHolder136, (long)3937643728575864898L, (long)var1Fixall);
                                            }
                                            this.o(var21_11.z().getId(), this.W(var11_6, (Entity)var21_11.z()), var7_4, false);
                                            if (var19_12 == false) break block36;
                                        }
                                        catch (NoWhenBranchMatchedException EnumHolder137) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)EnumHolder137, (long)3937643728575864898L, (long)var1Fixall);
                                        }
                                    }
                                    if (var20_10 != null) {
                                    }
                                    break block36;
                                }
                                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)3937643728575864898L, (long)var1Fixall);
                                }
                                if (AutoCrystal.k.s(var13_7, this.c(var3_2))) {
                                }
                                break block36;
                            }
                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)RenderUtil08, (long)3937643728575864898L, (long)var1Fixall);
                            }
                            this.W(var17_9, (BlockHitResult)var20_10.C(), false);
                            if (var19_12 == false) break block36;
                        }
                        catch (NoWhenBranchMatchedException ItemUtil10) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)ItemUtil10, (long)3937643728575864898L, (long)var1Fixall);
                        }
                    }
                    if ((v10 = var21_11) == null) break block37;
                }
                catch (NoWhenBranchMatchedException v11) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)v11, (long)3937643728575864898L, (long)var1Fixall);
                }
                var22_13 = v10;
                var23_14 = false;
                try {
                    try {
                        v12 /* !! */  = var19_12;
                        if (var1Fixall > 0L) {
                            if (v12 /* !! */  != false) ** GOTO lbl90
                            v12 /* !! */  = (CallSite)AutoCrystal.gq.s(var13_7, AutoCrystal.V.AB(var15_8));
                        }
                        if (v12 /* !! */  == false) ** GOTO lbl90
                    }
                    catch (NoWhenBranchMatchedException v13) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)v13, (long)3937643728575864898L, (long)var1Fixall);
                    }
                    AutoCrystal.V.o(var22_13.z().getId(), AutoCrystal.V.W(var11_6, (Entity)var22_13.z()), var7_4, false);
                }
                catch (NoWhenBranchMatchedException v14) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)v14, (long)3937643728575864898L, (long)var1Fixall);
                }
            }
            v15 = var20_10;
            if (v15 == null) break block36;
            var22_13 = v15;
            var23_14 = false;
            try {
                try {
                    v16 /* !! */  = var19_12;
                    if (var1Fixall >= 0L) {
                        if (v16 /* !! */  != false) ** GOTO lbl110
                        v16 /* !! */  = (CallSite)AutoCrystal.k.s(var13_7, AutoCrystal.V.c(var3_2));
                    }
                    if (v16 /* !! */  == false) ** GOTO lbl110
                }
                catch (NoWhenBranchMatchedException v17) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)v17, (long)3937643728575864898L, (long)var1Fixall);
                }
                AutoCrystal.V.W(var17_9, (BlockHitResult)var22_13.C(), false);
            }
            catch (NoWhenBranchMatchedException v18) {
                throw su.catlean.ReflectionInterop.a("A", (Object)v18, (long)3937643728575864898L, (long)var1Fixall);
            }
        }
    }

    private final void H(long l10, CrystalConfigState ej2) {
        long l11 = l10 = CrystalDamageCalc ^ l10;
        long l12 = l11 ^ 0x3227EB76D4E6L;
        int n10 = (int)(l12 >>> 32);
        long l13 = l12 << 32 >>> 32;
        long l14 = l11 ^ 0x71808145503BL;
        int n11 = (int)(l14 >>> 48);
        int n12 = (int)(l14 << 16 >>> 32);
        int n13 = (int)(l14 << 48 >>> 48);
        RenderUtil.set(RayTraceUtil.S(n10, this, ej2, l13));
        Q.set(EntityUtil16.X.y(this, (short)n11, n12, ej2, n13));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean obfMemberA(long var1Fixall) {
        block41: {
            block39: {
                block40: {
                    block38: {
                        block35: {
                            block37: {
                                block36: {
                                    block34: {
                                        block33: {
                                            block31: {
                                                EnumHolder135 = var1Fixall = AutoCrystal.ab ^ var1Fixall;
                                                Proxy = EnumHolder135 ^ 118050140196071L;
                                                var3_2 = (int)(Proxy >>> 32);
                                                var4_3 = (int)(Proxy << 32 >>> 48);
                                                var5_4 = (int)(Proxy << 48 >>> 48);
                                                var6_5 = EnumHolder135 ^ 2532054983165L;
                                                var8_6 = EnumHolder135 ^ 70024185979032L;
                                                var10_7 = EnumHolder135 ^ 61886899516677L;
                                                var13_8 = (DamageData)AutoCrystal.gk.get();
                                                var12_9 = su.catlean.ReflectionInterop.a("A", (long)-2153594642465434479L, (long)var1Fixall);
                                                try {
                                                    block32: {
                                                        try {
                                                            try {
                                                                ShaderManager = this.rb(var10_7);
                                                                if (var12_9 == false) break block31;
                                                                if (!ShaderManager) break block32;
                                                            }
                                                            catch (NoWhenBranchMatchedException Internal36) {
                                                                throw su.catlean.ReflectionInterop.a("A", (Object)Internal36, (long)-2125875267765275496L, (long)var1Fixall);
                                                            }
                                                            if (var13_8 != null) break block33;
                                                        }
                                                        catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                                            throw su.catlean.ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-2125875267765275496L, (long)var1Fixall);
                                                        }
                                                    }
                                                    ShaderManager = false;
                                                }
                                                catch (NoWhenBranchMatchedException EnumHolder136) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)EnumHolder136, (long)-2125875267765275496L, (long)var1Fixall);
                                                }
                                            }
                                            return ShaderManager;
                                        }
                                        var14_10 = InteractUtil.j.d(var8_6, (Entity)Mc.f(var6_5));
                                        EnumHolder137 = ((BlockHitResult)var13_8.C()).getPos();
                                        Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)AutoCrystal.b("i", (int)20454, (long)(5765605223835977279L ^ var1Fixall)));
                                        var15_11 = EnumHolder137;
                                        ReflectionUtil157 = ((BlockHitResult)var13_8.C()).getBlockPos().toCenterPos().add(0.0, 0.5, 0.0);
                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)AutoCrystal.b("i", (int)12553, (long)(3208923253684746266L ^ var1Fixall)));
                                        var16_12 = ReflectionUtil157;
                                        var17_13 = new Box(var16_12.x - (double)1.0f, var16_12.y, var16_12.z - (double)1.0f, var16_12.x + (double)1.0f, var16_12.y + (double)WatermarkWidget.0f, var16_12.z + (double)1.0f);
                                        try {
                                            try {
                                                RenderUtil08 = var17_13.raycast(var14_10, var15_11).isEmpty();
                                                ItemUtil10 = var12_9;
                                                if (var1Fixall > 0L) {
                                                    if (ItemUtil10 == false) break block34;
                                                    if (!RenderUtil08) break block35;
                                                }
                                                ** GOTO lbl61
                                            }
                                            catch (NoWhenBranchMatchedException v10) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)v10, (long)-2125875267765275496L, (long)var1Fixall);
                                            }
                                            RenderUtil08 = var17_13.contains(var14_10);
                                        }
                                        catch (NoWhenBranchMatchedException v11) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)v11, (long)-2125875267765275496L, (long)var1Fixall);
                                        }
                                    }
                                    try {
                                        try {
                                            ItemUtil10 = var12_9;
lbl61:
                                            // WatermarkWidget sources

                                            if (var1Fixall > 0L) {
                                                if (ItemUtil10 == false) break block36;
                                                if (RenderUtil08) break block35;
                                            }
                                            ** GOTO lbl75
                                        }
                                        catch (NoWhenBranchMatchedException v12) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)v12, (long)-2125875267765275496L, (long)var1Fixall);
                                        }
                                        RenderUtil08 = var17_13.contains(var15_11);
                                    }
                                    catch (NoWhenBranchMatchedException v13) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)v13, (long)-2125875267765275496L, (long)var1Fixall);
                                    }
                                }
                                try {
                                    ItemUtil10 = var12_9;
lbl75:
                                    // WatermarkWidget sources

                                    if (ItemUtil10 == false) break block37;
                                    if (RenderUtil08) break block35;
                                }
                                catch (NoWhenBranchMatchedException v14) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)v14, (long)-2125875267765275496L, (long)var1Fixall);
                                }
                                RenderUtil08 = true;
                            }
                            return RenderUtil08;
                        }
                        var18_14 = su.catlean.CrystalDamageCalc.S(su.catlean.CrystalDamageCalc.O, var3_2, var14_10, var15_11, false, null, false, (short)var4_3, (int)AutoCrystal.c("b", (int)8402, (long)(7386667276713481181L ^ var1Fixall)), var5_4, null);
                        try {
                            v15 = var18_14;
                            v16 = var12_9;
                            if (var1Fixall > 0L) {
                                if (v16 == false) break block38;
                                if (v15 == null) break block39;
                            }
                            ** GOTO lbl101
                        }
                        catch (NoWhenBranchMatchedException v17) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)v17, (long)-2125875267765275496L, (long)var1Fixall);
                        }
                        v15 = var18_14;
                    }
                    try {
                        try {
                            if (var1Fixall < 0L) break block40;
                            v16 = var12_9;
lbl101:
                            // WatermarkWidget sources

                            if (v16 == false) break block40;
                            if (v15.getType() == HitResult.Type.MISS) break block39;
                        }
                        catch (NoWhenBranchMatchedException v18) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)v18, (long)-2125875267765275496L, (long)var1Fixall);
                        }
                        v15 = var18_14;
                    }
                    catch (NoWhenBranchMatchedException v19) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)v19, (long)-2125875267765275496L, (long)var1Fixall);
                    }
                }
                try {
                    block42: {
                        try {
                            try {
                                v20 = Intrinsics.areEqual(v15.getBlockPos(), ((BlockHitResult)var13_8.C()).getBlockPos());
                                if (var12_9 == false) break block41;
                                if (!v20) break block42;
                            }
                            catch (NoWhenBranchMatchedException v21) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)v21, (long)-2125875267765275496L, (long)var1Fixall);
                            }
                            if (var18_14.getSide() == ((BlockHitResult)var13_8.C()).getSide()) break block39;
                        }
                        catch (NoWhenBranchMatchedException v22) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)v22, (long)-2125875267765275496L, (long)var1Fixall);
                        }
                    }
                    v20 = true;
                    break block41;
                }
                catch (NoWhenBranchMatchedException v23) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)v23, (long)-2125875267765275496L, (long)var1Fixall);
                }
            }
            v20 = false;
        }
        return v20;
    }

    private final void R(long l10, MatrixStack matrixStack, String string, Box box) {
        block12: {
            int n10;
            int n11;
            int n12;
            long l11;
            block13: {
                EnumHolder127 u_2;
                EnumHolder127 u_3;
                CallSite callSite;
                Color color;
                long l12;
                long l13;
                long l14;
                long l15;
                block10: {
                    long l16 = l10 = CrystalDamageCalc ^ l10;
                    l15 = l16 ^ 0x150C5FDE8AB4L;
                    long l17 = l16 ^ 0x3B2BFDA304C2L;
                    l14 = l16 ^ 0x791D75CC12B5L;
                    long l18 = l16 ^ 0x2F33E5E86C80L;
                    int n13 = (int)(l18 >>> 48);
                    int n14 = (int)(l18 << 16 >>> 32);
                    int n15 = (int)(l18 << 48 >>> 48);
                    l11 = l16 ^ 0x711536AE2021L;
                    long l19 = l16 ^ 0x33384A0C144CL;
                    n12 = (int)(l19 >>> 32);
                    n11 = (int)(l19 << 32 >>> 48);
                    n10 = (int)(l19 << 48 >>> 48);
                    l13 = l16 ^ 0x359A9540F76AL;
                    l12 = l16 ^ 0x55BCF79787A5L;
                    color = ColorPalette.I.O();
                    callSite = su.catlean.ReflectionInterop.a("A", (long)-5593493872148577070L, (long)l10);
                    try {
                        block11: {
                            try {
                                try {
                                    u_3 = this.A1((short)n13, n14, n15);
                                    u_2 = EnumHolder127.SHADER;
                                    if (callSite == false) break block10;
                                    if (u_3 != u_2) break block11;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5603515508929026853L, (long)l10);
                                }
                                ProjectionUtil.I(ProjectionUtil.A, l17, box, su.catlean.RenderUtil.E.e(l11, color, this.Ap(l14) * L.a()), null, 4, null);
                                if (l10 <= 0L) break block12;
                                if (callSite != false) break block13;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5603515508929026853L, (long)l10);
                            }
                        }
                        u_3 = this.A1((short)n13, n14, n15);
                        u_2 = EnumHolder127.DEAFULT;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5603515508929026853L, (long)l10);
                    }
                }
                try {
                    block14: {
                        try {
                            if (u_3 != u_2) break block14;
                            ProjectionUtil.Y(ProjectionUtil.A, box, su.catlean.RenderUtil.E.e(l11, color, this.Ap(l14) * L.a()), null, 4, null, l13);
                            ProjectionUtil.B(ProjectionUtil.A, box, su.catlean.RenderUtil.E.e(l11, color, L.a()), null, 4, null, l12);
                            if (l10 < 0L) break block12;
                            if (callSite != false) break block13;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5603515508929026853L, (long)l10);
                        }
                    }
                    TextureUtil.E.G(matrixStack, l15, box);
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-5603515508929026853L, (long)l10);
                }
            }
            Vec3d vec3d = box.getCenter();
            Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)AutoCrystal.b("i", (int)11416, (long)(0x1116FFE147E57575L ^ l10))));
            ProjectionUtil.Q(ProjectionUtil.A, string, vec3d, n12, su.catlean.RenderUtil.E.e(l11, ColorPalette.I.M(), L.a()), 0.0f, (char)n11, 0.0f, (short)n10, false, null, (int)AutoCrystal.c("b", (int)16360, (long)(0x630FAA7C825D1CEBL ^ l10)), null);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean i(long var1Fixall, boolean var3_2) {
        block185: {
            block186: {
                block187: {
                    block183: {
                        block184: {
                            block181: {
                                block182: {
                                    block165: {
                                        block166: {
                                            block179: {
                                                block180: {
                                                    block177: {
                                                        block178: {
                                                            block173: {
                                                                block174: {
                                                                    block176: {
                                                                        block175: {
                                                                            block172: {
                                                                                block171: {
                                                                                    block167: {
                                                                                        block168: {
                                                                                            block170: {
                                                                                                block169: {
                                                                                                    block163: {
                                                                                                        block164: {
                                                                                                            block161: {
                                                                                                                block162: {
                                                                                                                    block159: {
                                                                                                                        block160: {
                                                                                                                            block157: {
                                                                                                                                block158: {
                                                                                                                                    block155: {
                                                                                                                                        block156: {
                                                                                                                                            block153: {
                                                                                                                                                block154: {
                                                                                                                                                    block151: {
                                                                                                                                                        block152: {
                                                                                                                                                            block148: {
                                                                                                                                                                block150: {
                                                                                                                                                                    block149: {
                                                                                                                                                                        EnumHolder135 = var1Fixall = AutoCrystal.ab ^ var1Fixall;
                                                                                                                                                                        var4_3 = EnumHolder135 ^ 18429475462738L;
                                                                                                                                                                        var6_4 = EnumHolder135 ^ 139045657048050L;
                                                                                                                                                                        var8_5 = EnumHolder135 ^ 52668877317782L;
                                                                                                                                                                        var10_6 = EnumHolder135 ^ 68850401180674L;
                                                                                                                                                                        var12_7 = EnumHolder135 ^ 132004749631631L;
                                                                                                                                                                        Proxy = EnumHolder135 ^ 55321203306113L;
                                                                                                                                                                        var14_8 = (int)(Proxy >>> 48);
                                                                                                                                                                        var15_9 = (int)(Proxy << 16 >>> 48);
                                                                                                                                                                        var16_10 = (int)(Proxy << 32 >>> 32);
                                                                                                                                                                        ShaderManager = EnumHolder135 ^ 86334579463939L;
                                                                                                                                                                        var17_11 = (int)(ShaderManager >>> 32);
                                                                                                                                                                        var18_12 = (int)(ShaderManager << 32 >>> 48);
                                                                                                                                                                        var19_13 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                                                                        Internal36 = EnumHolder135 ^ 92905278293773L;
                                                                                                                                                                        var20_14 = (int)(Internal36 >>> 32);
                                                                                                                                                                        var21_15 = (int)(Internal36 << 32 >>> 48);
                                                                                                                                                                        var22_16 = (int)(Internal36 << 48 >>> 48);
                                                                                                                                                                        ReflectionUtil156 = EnumHolder135 ^ 76084781796378L;
                                                                                                                                                                        var23_17 = (int)(ReflectionUtil156 >>> 48);
                                                                                                                                                                        var24_18 = (int)(ReflectionUtil156 << 16 >>> 48);
                                                                                                                                                                        var25_19 = (int)(ReflectionUtil156 << 32 >>> 32);
                                                                                                                                                                        var26_20 = EnumHolder135 ^ 24032815897818L;
                                                                                                                                                                        EnumHolder136 = EnumHolder135 ^ 45348229397748L;
                                                                                                                                                                        var28_21 = (int)(EnumHolder136 >>> 56);
                                                                                                                                                                        var29_22 = EnumHolder136 << 8 >>> 8;
                                                                                                                                                                        var31_23 = EnumHolder135 ^ 104935179502383L;
                                                                                                                                                                        var33_24 = EnumHolder135 ^ 33704172087727L;
                                                                                                                                                                        var35_25 = EnumHolder135 ^ 46799673064750L;
                                                                                                                                                                        var37_26 = EnumHolder135 ^ 138773455973296L;
                                                                                                                                                                        var39_27 = EnumHolder135 ^ 7794997492732L;
                                                                                                                                                                        var42_28 = Mc.f(var4_3).getOffHandStack().getItem() instanceof EndCrystalItem;
                                                                                                                                                                        var43_29 = Mc.f(var4_3).getMainHandStack().getItem() instanceof EndCrystalItem;
                                                                                                                                                                        var41_30 = su.catlean.ReflectionInterop.a("A", (long)-7083045547023291586L, (long)var1Fixall);
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    EnumHolder137 = Intrinsics.areEqual(Mc.f(var4_3).getMainHandStack().getItem(), Items.ENCHANTED_GOLDEN_APPLE);
                                                                                                                                                                                    if (var41_30 == false) break block148;
                                                                                                                                                                                    if (EnumHolder137) break block149;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                                                                }
                                                                                                                                                                                EnumHolder137 = Intrinsics.areEqual(Mc.f(var4_3).getMainHandStack().getItem(), Items.GOLDEN_APPLE);
                                                                                                                                                                                if (var41_30 == false) break block148;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                                                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)RenderUtil08, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                                                            }
                                                                                                                                                                            if (!EnumHolder137) break block150;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)ItemUtil10, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    EnumHolder137 = true;
                                                                                                                                                                    break block148;
                                                                                                                                                                }
                                                                                                                                                                EnumHolder137 = false;
                                                                                                                                                            }
                                                                                                                                                            var44_31 = EnumHolder137;
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    v10 = AutoCrystal.gw.C((int)AutoCrystal.c("b", (int)25047, (long)(1107513898329566560L ^ var1Fixall)), var37_26);
                                                                                                                                                                    v11 = var41_30;
                                                                                                                                                                    if (var1Fixall >= 0L) {
                                                                                                                                                                        if (v11 == false) break block151;
                                                                                                                                                                        if (v10 != false) break block152;
                                                                                                                                                                    }
                                                                                                                                                                    ** GOTO lbl86
                                                                                                                                                                }
                                                                                                                                                                catch (NoWhenBranchMatchedException v12) {
                                                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v12, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                                                }
                                                                                                                                                                return true;
                                                                                                                                                            }
                                                                                                                                                            catch (NoWhenBranchMatchedException v13) {
                                                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v13, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        v10 = AutoMend.W.b();
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            v11 = var41_30;
lbl86:
                                                                                                                                                            // WatermarkWidget sources

                                                                                                                                                            if (var1Fixall >= 0L) {
                                                                                                                                                                if (v11 == false) break block153;
                                                                                                                                                                if (v10 == false) break block154;
                                                                                                                                                            }
                                                                                                                                                            ** GOTO lbl102
                                                                                                                                                        }
                                                                                                                                                        catch (NoWhenBranchMatchedException v14) {
                                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v14, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                                        }
                                                                                                                                                        return true;
                                                                                                                                                    }
                                                                                                                                                    catch (NoWhenBranchMatchedException v15) {
                                                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v15, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                v10 = Blink.B.Z(var12_7);
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    v11 = var41_30;
lbl102:
                                                                                                                                                    // WatermarkWidget sources

                                                                                                                                                    if (var1Fixall > 0L) {
                                                                                                                                                        if (v11 == false) break block155;
                                                                                                                                                        if (v10 == false) break block156;
                                                                                                                                                    }
                                                                                                                                                    ** GOTO lbl118
                                                                                                                                                }
                                                                                                                                                catch (NoWhenBranchMatchedException v16) {
                                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v16, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                                }
                                                                                                                                                return true;
                                                                                                                                            }
                                                                                                                                            catch (NoWhenBranchMatchedException v17) {
                                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v17, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        v10 = SpeedMine.m.A().get();
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            v11 = var41_30;
lbl118:
                                                                                                                                            // WatermarkWidget sources

                                                                                                                                            if (var1Fixall >= 0L) {
                                                                                                                                                if (v11 == false) break block157;
                                                                                                                                                if (v10 == false) break block158;
                                                                                                                                            }
                                                                                                                                            ** GOTO lbl138
                                                                                                                                        }
                                                                                                                                        catch (NoWhenBranchMatchedException v18) {
                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v18, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                        }
                                                                                                                                        return true;
                                                                                                                                    }
                                                                                                                                    catch (NoWhenBranchMatchedException v19) {
                                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v19, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                v10 = Mc.r(var6_4).isBreakingBlock();
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    v11 = var41_30;
lbl138:
                                                                                                                                                    // WatermarkWidget sources

                                                                                                                                                    if (v11 == false) break block159;
                                                                                                                                                    if (v10 == false) break block160;
                                                                                                                                                }
                                                                                                                                                catch (NoWhenBranchMatchedException v20) {
                                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v20, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                                }
                                                                                                                                                v10 = var42_28;
                                                                                                                                                if (var41_30 == false) break block159;
                                                                                                                                            }
                                                                                                                                            catch (NoWhenBranchMatchedException v21) {
                                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v21, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                            }
                                                                                                                                            if (v10 != false) break block160;
                                                                                                                                        }
                                                                                                                                        catch (NoWhenBranchMatchedException v22) {
                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v22, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                        }
                                                                                                                                        v10 = this.V(var10_6);
                                                                                                                                        v23 = var41_30;
                                                                                                                                        if (var1Fixall >= 0L) {
                                                                                                                                            if (v23 == false) break block159;
                                                                                                                                        }
                                                                                                                                        ** GOTO lbl177
                                                                                                                                    }
                                                                                                                                    catch (NoWhenBranchMatchedException v24) {
                                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v24, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                    }
                                                                                                                                    if (v10 == 0) break block160;
                                                                                                                                }
                                                                                                                                catch (NoWhenBranchMatchedException v25) {
                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v25, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                }
                                                                                                                                return true;
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException v26) {
                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v26, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        v10 = var3_2;
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            v23 = var41_30;
lbl177:
                                                                                                                                            // WatermarkWidget sources

                                                                                                                                            if (v23 == false) break block161;
                                                                                                                                            if (v10 != false) break block162;
                                                                                                                                        }
                                                                                                                                        catch (NoWhenBranchMatchedException v27) {
                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v27, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                        }
                                                                                                                                        v10 = this.K(var31_23);
                                                                                                                                        if (var41_30 == false) break block161;
                                                                                                                                    }
                                                                                                                                    catch (NoWhenBranchMatchedException v28) {
                                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v28, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                    }
                                                                                                                                    if (v10 > 0) {
                                                                                                                                    }
                                                                                                                                    break block162;
                                                                                                                                }
                                                                                                                                catch (NoWhenBranchMatchedException v29) {
                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v29, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                                }
                                                                                                                                v10 = (int)AutoCrystal.gx.s(var39_27, this.K(var31_23));
                                                                                                                                v30 = var41_30;
                                                                                                                                if (var1Fixall >= 0L) {
                                                                                                                                    if (v30 == false) break block161;
                                                                                                                                }
                                                                                                                                ** GOTO lbl215
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException v31) {
                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v31, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                            }
                                                                                                                            if (v10 != 0) break block162;
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v32) {
                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v32, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                        }
                                                                                                                        return true;
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v33) {
                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v33, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                    }
                                                                                                                }
                                                                                                                v10 = this.Q(var17_11, (char)var18_12, (short)var19_13);
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v30 = var41_30;
lbl215:
                                                                                                                            // WatermarkWidget sources

                                                                                                                            if (v30 == false) break block163;
                                                                                                                            if (v10 <= 0) break block164;
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v34) {
                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v34, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                        }
                                                                                                                        v10 = 5 - Offhand.t.u();
                                                                                                                        v35 = var41_30;
                                                                                                                        if (var1Fixall > 0L) {
                                                                                                                            if (v35 == false) break block163;
                                                                                                                        }
                                                                                                                        ** GOTO lbl244
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v36) {
                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v36, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                    }
                                                                                                                    if (v10 >= this.Q(var17_11, (char)var18_12, (short)var19_13)) break block164;
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException v37) {
                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v37, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                }
                                                                                                                return true;
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v38) {
                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v38, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                            }
                                                                                                        }
                                                                                                        v10 = (int)var3_2;
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        v35 = var41_30;
lbl244:
                                                                                                                        // WatermarkWidget sources

                                                                                                                        if (v35 == false) break block165;
                                                                                                                        if (v10 == 0) break block166;
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v39) {
                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v39, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                    }
                                                                                                                    v40 = this.AD(var35_25);
                                                                                                                    v41 = EnumHolder93.NONE;
                                                                                                                    v42 = var41_30;
                                                                                                                    if (var1Fixall > 0L) {
                                                                                                                        if (v42 == false) break block167;
                                                                                                                    }
                                                                                                                    ** GOTO lbl293
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException v43) {
                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v43, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                                }
                                                                                                                if (v40 != v41) break block168;
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v44) {
                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v44, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                            }
                                                                                                            v45 = var42_28;
                                                                                                            v46 = var41_30;
                                                                                                            if (var1Fixall > 0L) {
                                                                                                                if (v46 == false) break block169;
                                                                                                            }
                                                                                                            ** GOTO lbl278
                                                                                                        }
                                                                                                        catch (NoWhenBranchMatchedException v47) {
                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v47, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                        }
                                                                                                        if (v45) break block168;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v48) {
                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v48, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                    }
                                                                                                    v45 = var43_29;
                                                                                                }
                                                                                                try {
                                                                                                    v46 = var41_30;
lbl278:
                                                                                                    // WatermarkWidget sources

                                                                                                    if (v46 == false) break block170;
                                                                                                    if (v45) break block168;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v49) {
                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v49, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                                }
                                                                                                v45 = true;
                                                                                            }
                                                                                            return v45;
                                                                                        }
                                                                                        v40 = this.AD(var35_25);
                                                                                        v41 = EnumHolder93.SILENT;
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            v42 = var41_30;
lbl293:
                                                                                            // WatermarkWidget sources

                                                                                            if (var1Fixall > 0L) {
                                                                                                if (v42 == false) break block171;
                                                                                                if (v40 == v41) break block172;
                                                                                            }
                                                                                            ** GOTO lbl308
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v50) {
                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v50, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                        }
                                                                                        v40 = this.AD(var35_25);
                                                                                        v41 = EnumHolder93.NORMAL;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v51) {
                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v51, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    v42 = var41_30;
lbl308:
                                                                                    // WatermarkWidget sources

                                                                                    if (v42 == false) break block173;
                                                                                    if (v40 != v41) break block174;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v52) {
                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v52, (long)-7075070101277013193L, (long)var1Fixall);
                                                                                }
                                                                            }
                                                                            var45_32 = new Item[1];
                                                                            try {
                                                                                Intrinsics.checkNotNullExpressionValue(Items.END_CRYSTAL, (String)AutoCrystal.b("i", (int)4294, (long)(2118365865117967998L ^ var1Fixall)));
                                                                                v53 = ItemUtil.I.b(var45_32, var8_5).y();
                                                                                v54 = var41_30;
                                                                                if (var1Fixall >= 0L) {
                                                                                    if (v54 == false) break block175;
                                                                                    if (v53) break block174;
                                                                                }
                                                                                ** GOTO lbl330
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v55) {
                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v55, (long)-7075070101277013193L, (long)var1Fixall);
                                                                            }
                                                                            v53 = var42_28;
                                                                        }
                                                                        try {
                                                                            v54 = var41_30;
lbl330:
                                                                            // WatermarkWidget sources

                                                                            if (v54 == false) break block176;
                                                                            if (v53) break block174;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v56) {
                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v56, (long)-7075070101277013193L, (long)var1Fixall);
                                                                        }
                                                                        v53 = true;
                                                                    }
                                                                    return v53;
                                                                }
                                                                v40 = this.AD(var35_25);
                                                                v41 = EnumHolder93.INVENTORY;
                                                            }
                                                            if (v40 != v41) break block178;
                                                            var45_32 = new Item[1];
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            Intrinsics.checkNotNullExpressionValue(Items.END_CRYSTAL, (String)AutoCrystal.b("i", (int)4294, (long)(2118365865117967998L ^ var1Fixall)));
                                                                            v10 = (int)ItemUtil.I.Q(var20_14, (short)var21_15, var45_32, var22_16).y();
                                                                            if (var41_30 == false) break block177;
                                                                            if (v10 != 0) break block178;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v57) {
                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v57, (long)-7075070101277013193L, (long)var1Fixall);
                                                                        }
                                                                        v10 = (int)var42_28;
                                                                        v58 = var41_30;
                                                                        if (var1Fixall > 0L) {
                                                                            if (v58 == false) break block177;
                                                                        }
                                                                        ** GOTO lbl376
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v59) {
                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v59, (long)-7075070101277013193L, (long)var1Fixall);
                                                                    }
                                                                    if (v10 != 0) break block178;
                                                                }
                                                                catch (NoWhenBranchMatchedException v60) {
                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v60, (long)-7075070101277013193L, (long)var1Fixall);
                                                                }
                                                                return true;
                                                            }
                                                            catch (NoWhenBranchMatchedException v61) {
                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v61, (long)-7075070101277013193L, (long)var1Fixall);
                                                            }
                                                        }
                                                        v10 = (int)SpeedMine.e(SpeedMine.m, false, 1, var26_20, null).isEmpty();
                                                    }
                                                    try {
                                                        try {
                                                            v58 = var41_30;
lbl376:
                                                            // WatermarkWidget sources

                                                            if (var1Fixall >= 0L) {
                                                                if (v58 == false) break block179;
                                                                if (v10 == 0) break block180;
                                                            }
                                                            ** GOTO lbl393
                                                        }
                                                        catch (NoWhenBranchMatchedException v62) {
                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v62, (long)-7075070101277013193L, (long)var1Fixall);
                                                        }
                                                        AutoCrystal.gE.set(false);
                                                    }
                                                    catch (NoWhenBranchMatchedException v63) {
                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v63, (long)-7075070101277013193L, (long)var1Fixall);
                                                    }
                                                }
                                                v10 = (int)AutoCrystal.gE.get();
                                            }
                                            try {
                                                try {
                                                    v58 = var41_30;
lbl393:
                                                    // WatermarkWidget sources

                                                    if (var1Fixall >= 0L) {
                                                        if (v58 == false) break block165;
                                                        if (v10 == 0) break block166;
                                                    }
                                                    ** GOTO lbl411
                                                }
                                                catch (NoWhenBranchMatchedException v64) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v64, (long)-7075070101277013193L, (long)var1Fixall);
                                                }
                                                return true;
                                            }
                                            catch (NoWhenBranchMatchedException v65) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)v65, (long)-7075070101277013193L, (long)var1Fixall);
                                            }
                                        }
                                        v10 = (int)Mc.f(var4_3).isUsingItem();
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    v58 = var41_30;
lbl411:
                                                    // WatermarkWidget sources

                                                    if (v58 == false) break block181;
                                                    if (v10 == 0) break block182;
                                                }
                                                catch (NoWhenBranchMatchedException v66) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v66, (long)-7075070101277013193L, (long)var1Fixall);
                                                }
                                                v10 = (int)this.i((byte)var28_21, var29_22);
                                                v67 = var41_30;
                                                if (var1Fixall > 0L) {
                                                    if (v67 == false) break block181;
                                                }
                                                ** GOTO lbl439
                                            }
                                            catch (NoWhenBranchMatchedException v68) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)v68, (long)-7075070101277013193L, (long)var1Fixall);
                                            }
                                            if (v10 == 0) break block182;
                                        }
                                        catch (NoWhenBranchMatchedException v69) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)v69, (long)-7075070101277013193L, (long)var1Fixall);
                                        }
                                        return true;
                                    }
                                    catch (NoWhenBranchMatchedException v70) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)v70, (long)-7075070101277013193L, (long)var1Fixall);
                                    }
                                }
                                v10 = (int)this.j((char)var23_17, (char)var24_18, var25_19);
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            v67 = var41_30;
lbl439:
                                            // WatermarkWidget sources

                                            if (v67 == false) break block183;
                                            if (v10 == 0) break block184;
                                        }
                                        catch (NoWhenBranchMatchedException v71) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)v71, (long)-7075070101277013193L, (long)var1Fixall);
                                        }
                                        v10 = (int)MovementEngine.v.Z();
                                        v72 = var41_30;
                                        if (var1Fixall > 0L) {
                                            if (v72 == false) break block183;
                                        }
                                        ** GOTO lbl473
                                    }
                                    catch (NoWhenBranchMatchedException v73) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)v73, (long)-7075070101277013193L, (long)var1Fixall);
                                    }
                                    if (v10 == 0) break block184;
                                }
                                catch (NoWhenBranchMatchedException v74) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)v74, (long)-7075070101277013193L, (long)var1Fixall);
                                }
                                return true;
                            }
                            catch (NoWhenBranchMatchedException v75) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)v75, (long)-7075070101277013193L, (long)var1Fixall);
                            }
                        }
                        v10 = var42_28;
                    }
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
                                                            v72 = var41_30;
lbl473:
                                                            // WatermarkWidget sources

                                                            if (v72 == false) break block185;
                                                            if (v10 != 0) break block186;
                                                        }
                                                        catch (NoWhenBranchMatchedException v76) {
                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v76, (long)-7075070101277013193L, (long)var1Fixall);
                                                        }
                                                        v10 = (int)this.r(var33_24);
                                                        if (var41_30 == false) break block185;
                                                    }
                                                    catch (NoWhenBranchMatchedException v77) {
                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v77, (long)-7075070101277013193L, (long)var1Fixall);
                                                    }
                                                    if (v10 == 0) break block186;
                                                }
                                                catch (NoWhenBranchMatchedException v78) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v78, (long)-7075070101277013193L, (long)var1Fixall);
                                                }
                                                v10 = (int)Mc.H((short)((short)var14_8), (short)((short)var15_9), (int)var16_10).options.useKey.isPressed();
                                                if (var41_30 == false) break block185;
                                            }
                                            catch (NoWhenBranchMatchedException v79) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)v79, (long)-7075070101277013193L, (long)var1Fixall);
                                            }
                                            if (v10 == 0) break block186;
                                        }
                                        catch (NoWhenBranchMatchedException v80) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)v80, (long)-7075070101277013193L, (long)var1Fixall);
                                        }
                                        v10 = (int)var44_31;
                                        if (var41_30 == false) break block185;
                                    }
                                    catch (NoWhenBranchMatchedException v81) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)v81, (long)-7075070101277013193L, (long)var1Fixall);
                                    }
                                    if (v10 == 0) break block186;
                                }
                                catch (NoWhenBranchMatchedException v82) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)v82, (long)-7075070101277013193L, (long)var1Fixall);
                                }
                                v83 = this.AD(var35_25);
                                v84 = EnumHolder93.SILENT;
                                if (var1Fixall < 0L || var41_30 == false) break block187;
                            }
                            catch (NoWhenBranchMatchedException v85) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)v85, (long)-7075070101277013193L, (long)var1Fixall);
                            }
                            if (v83 == v84) break block186;
                        }
                        catch (NoWhenBranchMatchedException v86) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)v86, (long)-7075070101277013193L, (long)var1Fixall);
                        }
                        v83 = this.AD(var35_25);
                        v84 = EnumHolder93.INVENTORY;
                    }
                    catch (NoWhenBranchMatchedException v87) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)v87, (long)-7075070101277013193L, (long)var1Fixall);
                    }
                }
                try {
                    if (v83 != v84) {
                        return true;
                    }
                }
                catch (NoWhenBranchMatchedException v88) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)v88, (long)-7075070101277013193L, (long)var1Fixall);
                }
            }
            v10 = 0;
        }
        return (boolean)v10;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    private final void o(int n10, Vec3d vec3d, long l10, boolean bl2) {
        block47: {
            int n11;
            CallSite callSite;
            long l11;
            block39: {
                block40: {
                    Vec3d vec3d2;
                    AutoCrystal o62;
                    block46: {
                        block45: {
                            boolean bl3;
                            long l12;
                            block44: {
                                long l13;
                                block41: {
                                    boolean bl4;
                                    block42: {
                                        block43: {
                                            long l14;
                                            block38: {
                                                boolean bl5;
                                                block36: {
                                                    long l15 = l10 = CrystalDamageCalc ^ l10;
                                                    long l16 = l15 ^ 0x6289AEA5B027L;
                                                    l13 = l15 ^ 0x861A758BA25L;
                                                    l12 = l15 ^ 0x14FDFA7F364EL;
                                                    long l17 = l15 ^ 0x4EE7C2B2FA26L;
                                                    l14 = l15 ^ 0x6BD0E20C8FDEL;
                                                    l11 = l15 ^ 0x6EA763C88D23L;
                                                    callSite = su.catlean.ReflectionInterop.a("A", (long)3840910897539720766L, (long)l10);
                                                    try {
                                                        block37: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        bl5 = TerrainCacheService.J.p(n10);
                                                                        if (callSite != false) break block36;
                                                                        if (!bl5) break block37;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                                                    }
                                                                    bl5 = this.Ab(l16);
                                                                    if (l10 <= 0L || callSite != false) break block36;
                                                                }
                                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                                                }
                                                                if (bl5) return;
                                                            }
                                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                                            }
                                                        }
                                                        bl5 = this.i(l17, false);
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (!bl5 && u != null) break block38;
                                                        return;
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                                    }
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    n11 = this.Ak(l14);
                                                                    if (callSite != false) break block39;
                                                                    if (n11 == 0) break block40;
                                                                }
                                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                                                }
                                                                n11 = bl2 ? 1 : 0;
                                                                if (l10 < 0L || callSite != false) break block39;
                                                            }
                                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                                            }
                                                            if (n11 != 0) break block40;
                                                        }
                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                                        }
                                                        if (this.AG(l11) != EnumHolder35.VANILLA) break block41;
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                                    }
                                                    bl4 = U;
                                                    if (callSite != false) break block42;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                                }
                                                if (bl4) break block43;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                            }
                                            bl4 = true;
                                            break block42;
                                        }
                                        bl4 = false;
                                    }
                                    U = bl4;
                                }
                                Box box = new Box(vec3d.subtract(1.0, 0.0, 1.0), vec3d.add(1.0, WatermarkWidget.0, 1.0));
                                try {
                                    try {
                                        o62 = this;
                                        bl3 = this.Ar(l13);
                                        if (l10 < 0L || callSite != false) break block44;
                                        if (!bl3) break block45;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                    }
                                    bl3 = box.contains(Mc.f(l12).getEyePos());
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                                }
                            }
                            try {
                                if (bl3) break block45;
                                vec3d2 = new Vec3d(RangesKt.coerceIn(Mc.f((long)l12).getEyePos().x, vec3d.x - 1.0, vec3d.x + 1.0), RangesKt.coerceIn(Mc.f((long)l12).getEyePos().y, vec3d.y, vec3d.y + WatermarkWidget.0), RangesKt.coerceIn(Mc.f((long)l12).getEyePos().z, vec3d.z - 1.0, vec3d.z + 1.0));
                                break block46;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                            }
                        }
                        Vec3d vec3d2 = vec3d.add(0.0, 0.5, 0.0);
                        vec3d2 = vec3d2;
                        Intrinsics.checkNotNullExpressionValue(vec3d3, (String)((Object)AutoCrystal.b("i", (int)11827, (long)(0x406C4D50E2F4703FL ^ l10))));
                    }
                    o62.f(vec3d2);
                    EnumHolder56 = true;
                }
                n11 = n10;
            }
            try {
                EnumHolder35 e82;
                block48: {
                    try {
                        try {
                            gZ = () -> AutoCrystal.b(n11, vec3d);
                            if (l10 <= 0L) break block47;
                            e82 = this.AG(l11);
                            if (callSite != false) break block47;
                            if (e82 == EnumHolder35.VANILLA) break block48;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                        }
                        if (!bl2) return;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
                    }
                }
                Function0 function0 = gZ;
                Intrinsics.checkNotNull(function0);
                e82 = function0.invoke();
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3876553666765529899L, (long)l10);
            }
        }
        gZ = null;
    }

    /*
     * Exception decompiling
     */
    private final void N(long var1Fixall, Function0 var3_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [11[CASE]], but top level block is 9[TRYBLOCK]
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
    public final void W(long a, @NotNull BlockHitResult bhr, boolean instant) {
        block64: {
            block63: {
                block57: {
                    block58: {
                        block59: {
                            block60: {
                                block61: {
                                    block62: {
                                        block55: {
                                            block56: {
                                                block53: {
                                                    block54: {
                                                        block52: {
                                                            block51: {
                                                                block50: {
                                                                    block49: {
                                                                        block48: {
                                                                            block47: {
                                                                                block45: {
                                                                                    block46: {
                                                                                        EnumHolder135 = a = AutoCrystal.ab ^ a;
                                                                                        var5_4 = EnumHolder135 ^ 89804833983651L;
                                                                                        Proxy = EnumHolder135 ^ 86221119375885L;
                                                                                        var7_5 = (int)(Proxy >>> 32);
                                                                                        var8_6 = (int)(Proxy << 32 >>> 48);
                                                                                        var9_7 = (int)(Proxy << 48 >>> 48);
                                                                                        ShaderManager = EnumHolder135 ^ 58501178186849L;
                                                                                        var10_8 = (int)(ShaderManager >>> 48);
                                                                                        var11_9 = (int)(ShaderManager << 16 >>> 48);
                                                                                        var12_10 = (int)(ShaderManager << 32 >>> 32);
                                                                                        Internal36 = EnumHolder135 ^ 95288683221262L;
                                                                                        var13_11 = (int)(Internal36 >>> 48);
                                                                                        var14_12 = Internal36 << 16 >>> 16;
                                                                                        var16_13 = EnumHolder135 ^ 33431718025943L;
                                                                                        var18_14 = EnumHolder135 ^ 24225954360115L;
                                                                                        var20_15 = EnumHolder135 ^ 66561317593080L;
                                                                                        var22_16 = EnumHolder135 ^ 76740684023974L;
                                                                                        var24_17 = EnumHolder135 ^ 4145519621618L;
                                                                                        var26_18 = EnumHolder135 ^ 56348559089355L;
                                                                                        var28_19 = EnumHolder135 ^ 136840544729427L;
                                                                                        var30_20 = EnumHolder135 ^ 21436360255950L;
                                                                                        var32_21 = EnumHolder135 ^ 36728066753652L;
                                                                                        var34_22 = EnumHolder135 ^ 122418562690883L;
                                                                                        ReflectionUtil156 = su.catlean.ReflectionInterop.a("A", (long)-3341435885372325165L, (long)a);
                                                                                        Intrinsics.checkNotNullParameter(bhr, (String)AutoCrystal.b("i", (int)703, (long)(8133725020018194460L ^ a)));
                                                                                        var39_23 = ReflectionUtil156;
                                                                                        try {
                                                                                            EnumHolder136 = this.i(var26_18, true);
                                                                                            if (var39_23 != false) break block45;
                                                                                            if (!EnumHolder136) break block46;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)EnumHolder137, (long)-3377360121538033722L, (long)a);
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    try {
                                                                                        ReflectionUtil157 = TerrainCacheService.J;
                                                                                        if (var39_23 != false) break block47;
                                                                                        RenderUtil08 = bhr.getBlockPos();
                                                                                        Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)AutoCrystal.b("i", (int)11726, (long)(568606135726446439L ^ a)));
                                                                                        EnumHolder136 = ReflectionUtil157.q(RenderUtil08, var7_5, this.A5(var20_15), var8_6, (short)var9_7);
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)ItemUtil10, (long)-3377360121538033722L, (long)a);
                                                                                    }
                                                                                }
                                                                                if (EnumHolder136) {
                                                                                    return;
                                                                                }
                                                                                ReflectionUtil157 = AutoCrystal.gk.get();
                                                                            }
                                                                            var40_24 = (DamageData)ReflectionUtil157;
                                                                            try {
                                                                                try {
                                                                                    v10 = su.catlean.ReflectionUtil60.f;
                                                                                    if (var39_23 != false || (v11 = var40_24) == null) break block48;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v12) {
                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v12, (long)-3377360121538033722L, (long)a);
                                                                                }
                                                                                v13 = v11.R();
                                                                                break block49;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v14) {
                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v14, (long)-3377360121538033722L, (long)a);
                                                                            }
                                                                        }
                                                                        v13 = null;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            v15 = this.AZ(var5_4);
                                                                            v16 = var39_23;
                                                                            if (a >= 0L) {
                                                                                if (v16 != false) break block50;
                                                                                if (!v15) break block51;
                                                                            }
                                                                            ** GOTO lbl87
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v17) {
                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v17, (long)-3377360121538033722L, (long)a);
                                                                        }
                                                                        v15 = AutoCrystal.gj % 5;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v18) {
                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v18, (long)-3377360121538033722L, (long)a);
                                                                    }
                                                                }
                                                                try {
                                                                    v16 = var39_23;
lbl87:
                                                                    // WatermarkWidget sources

                                                                    if (v16 != false) break block52;
                                                                    if (v15) break block51;
                                                                }
                                                                catch (NoWhenBranchMatchedException v19) {
                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v19, (long)-3377360121538033722L, (long)a);
                                                                }
                                                                v15 = true;
                                                                break block52;
                                                            }
                                                            v15 = false;
                                                        }
                                                        try {
                                                            v20 = v10.T(v13, v15, this.Am(var22_16), this.At(var24_17), this.J((char)var10_8, (short)var11_9, var12_10), this.Aa((char)var13_11, var14_12), var34_22, this.u(var28_19));
                                                            v21 = var39_23;
                                                            if (a >= 0L) {
                                                                if (v21 != false) break block53;
                                                                if (v20) break block54;
                                                            }
                                                            ** GOTO lbl120
                                                        }
                                                        catch (NoWhenBranchMatchedException v22) {
                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v22, (long)-3377360121538033722L, (long)a);
                                                        }
                                                        return;
                                                    }
                                                    v23 = bhr.getBlockPos();
                                                    Intrinsics.checkNotNullExpressionValue(v23, (String)AutoCrystal.b("i", (int)9764, (long)(7842770981014314013L ^ a)));
                                                    var36_25 = this.m(var16_13);
                                                    var37_26 = false;
                                                    var38_27 = v23;
                                                    v20 = RayTraceUtil.r(this, var32_21, var38_27, var37_26, var36_25);
                                                }
                                                try {
                                                    if (a < 0L) break block55;
                                                    v21 = var39_23;
lbl120:
                                                    // WatermarkWidget sources

                                                    if (v21 != false) break block55;
                                                    if (!v20) break block56;
                                                }
                                                catch (NoWhenBranchMatchedException v24) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v24, (long)-3377360121538033722L, (long)a);
                                                }
                                                return;
                                            }
                                            try {
                                                v25 = this;
                                                if (a < 0L || var39_23 != false) break block57;
                                                v20 = v25.Ak(var18_14);
                                            }
                                            catch (NoWhenBranchMatchedException v26) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)v26, (long)-3377360121538033722L, (long)a);
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (a > 0L) {
                                                                if (!v20) break block58;
                                                                v20 = AutoCrystal.gi;
                                                            }
                                                            if (v20) break block58;
                                                        }
                                                        catch (NoWhenBranchMatchedException v27) {
                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v27, (long)-3377360121538033722L, (long)a);
                                                        }
                                                        v28 = this;
                                                        if (var39_23 != false) break block59;
                                                    }
                                                    catch (NoWhenBranchMatchedException v29) {
                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v29, (long)-3377360121538033722L, (long)a);
                                                    }
                                                    if (v28.AG(var30_20) != EnumHolder35.SEQUENTIAL) break block60;
                                                }
                                                catch (NoWhenBranchMatchedException v30) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v30, (long)-3377360121538033722L, (long)a);
                                                }
                                                v31 = AutoCrystal.U;
                                                if (var39_23 != false) break block61;
                                            }
                                            catch (NoWhenBranchMatchedException v32) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)v32, (long)-3377360121538033722L, (long)a);
                                            }
                                            if (v31) break block62;
                                        }
                                        catch (NoWhenBranchMatchedException v33) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)v33, (long)-3377360121538033722L, (long)a);
                                        }
                                        v31 = true;
                                        break block61;
                                    }
                                    v31 = false;
                                }
                                AutoCrystal.U = v31;
                            }
                            v28 = this;
                        }
                        v34 = bhr.getPos();
                        Intrinsics.checkNotNullExpressionValue(v34, (String)AutoCrystal.b("i", (int)1235, (long)(8683553792110083616L ^ a)));
                        v28.f(v34);
                    }
                    try {
                        v35 = (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Q(net.minecraft.util.hit.BlockHitResult su.catlean.DamageData ), ()Lkotlin/Unit;)((BlockHitResult)bhr, (DamageData)var40_24);
                        v36 = var39_23;
                        if (a > 0L) {
                            if (v36 != false) break block63;
                            AutoCrystal.r = v35;
                            v25 = this;
                        }
                        ** GOTO lbl204
                    }
                    catch (NoWhenBranchMatchedException v37) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)v37, (long)-3377360121538033722L, (long)a);
                    }
                }
                try {
                    try {
                        if (v25.AG(var30_20) != EnumHolder35.VANILLA && !instant) break block64;
                    }
                    catch (NoWhenBranchMatchedException v38) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)v38, (long)-3377360121538033722L, (long)a);
                    }
                    v35 = AutoCrystal.r;
                }
                catch (NoWhenBranchMatchedException v39) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)v39, (long)-3377360121538033722L, (long)a);
                }
            }
            try {
                try {
                    v36 = var39_23;
lbl204:
                    // WatermarkWidget sources

                    if (v36 != false) ** GOTO lbl214
                    v40 = v35;
                    if (v35 == null) ** GOTO lbl214
                }
                catch (NoWhenBranchMatchedException v41) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)v41, (long)-3377360121538033722L, (long)a);
                }
                v35 = v40.invoke();
            }
            catch (NoWhenBranchMatchedException v42) {
                throw su.catlean.ReflectionInterop.a("A", (Object)v42, (long)-3377360121538033722L, (long)a);
            }
lbl214:
            // 3 sources

            AutoCrystal.r = null;
        }
    }

    /*
     * Exception decompiling
     */
    private final int E(long var1Fixall, SearchInvResult var3_2, SearchInvResult var4_3, EnumHolder93 var5_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 4[SWITCH]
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
    private final void O(int var1Fixall, char var2_2, int var3_3, short var4_4, int var5_5, boolean var6_6, boolean var7_7) {
        block21: {
            block24: {
                block26: {
                    block25: {
                        block23: {
                            block22: {
                                block20: {
                                    block19: {
                                        EnumHolder135 = var8_8 = ((long)var2_2 << 48 | (long)var3_3 << 32 >>> 16 | (long)var4_4 << 48 >>> 48) ^ AutoCrystal.ab;
                                        var10_9 = EnumHolder135 ^ 46137956675840L;
                                        Proxy = EnumHolder135 ^ 100948850464898L;
                                        var12_10 = (int)(Proxy >>> 32);
                                        var13_11 = Proxy << 32 >>> 32;
                                        var15_12 = EnumHolder135 ^ 21598370353788L;
                                        ShaderManager = EnumHolder135 ^ 126504453093286L;
                                        var17_13 = (int)(ShaderManager >>> 56);
                                        var18_14 = (int)(ShaderManager << 8 >>> 32);
                                        var19_15 = (int)(ShaderManager << 40 >>> 40);
                                        var20_16 = su.catlean.ReflectionInterop.a("A", (long)-5556933214602165140L, (long)var8_8);
                                        try {
                                            try {
                                                if (this.AD(var15_12) == EnumHolder93.SILENT) break block19;
                                                Internal36 = var6_6;
                                                ReflectionUtil156 = var20_16;
                                                if (var2_2 >= '\u0000') {
                                                    if (ReflectionUtil156 == false) break block20;
                                                }
                                                ** GOTO lbl36
                                            }
                                            catch (NoWhenBranchMatchedException EnumHolder136) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)EnumHolder136, (long)-5583772981106596763L, (long)var8_8);
                                            }
                                            if (Internal36 == 0) break block21;
                                        }
                                        catch (NoWhenBranchMatchedException EnumHolder137) {
                                            throw su.catlean.ReflectionInterop.a("A", (Object)EnumHolder137, (long)-5583772981106596763L, (long)var8_8);
                                        }
                                    }
                                    Internal36 = var1Fixall;
                                }
                                try {
                                    try {
                                        ReflectionUtil156 = var20_16;
lbl36:
                                        // WatermarkWidget sources

                                        if (var3_3 >= 0) {
                                            if (ReflectionUtil156 == false) break block22;
                                            if (Internal36 == -1) break block21;
                                        }
                                        ** GOTO lbl50
                                    }
                                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-5583772981106596763L, (long)var8_8);
                                    }
                                    Internal36 = var6_6;
                                }
                                catch (NoWhenBranchMatchedException RenderUtil08) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)RenderUtil08, (long)-5583772981106596763L, (long)var8_8);
                                }
                            }
                            try {
                                ReflectionUtil156 = var20_16;
lbl50:
                                // WatermarkWidget sources

                                if (var3_3 < 0) ** GOTO lbl63
                                if (ReflectionUtil156 == false) break block23;
                                if (Internal36 != 0) {
                                }
                                ** GOTO lbl82
                            }
                            catch (NoWhenBranchMatchedException ItemUtil10) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)ItemUtil10, (long)-5583772981106596763L, (long)var8_8);
                            }
                            Internal36 = var5_5;
                        }
                        try {
                            try {
                                if (var4_4 > 0) break block24;
                                ReflectionUtil156 = AutoCrystal.c("b", (int)11911, (long)(1343968304539176433L ^ var8_8));
lbl63:
                                // WatermarkWidget sources

                                if (var20_16 == false) break block25;
                                if (Internal36 >= ReflectionUtil156) break block26;
                            }
                            catch (NoWhenBranchMatchedException v10) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)v10, (long)-5583772981106596763L, (long)var8_8);
                            }
                            v11 = var5_5;
                            ReflectionUtil156 = AutoCrystal.c("b", (int)8704, (long)(7070114402150711710L ^ var8_8));
                        }
                        catch (NoWhenBranchMatchedException v12) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)v12, (long)-5583772981106596763L, (long)var8_8);
                        }
                    }
                    Internal36 = v11 + ReflectionUtil156;
                    break block24;
                }
                Internal36 = var5_5;
            }
            try {
                EntityUtil17.K(Internal36, Mc.f(var10_9).getInventory().getSelectedSlot(), SlotActionType.SWAP, true, var12_10, var13_11);
                if (var20_16 != false) break block21;
lbl82:
                // WatermarkWidget sources

                if (this.AD(var15_12) != EnumHolder93.SILENT) break block21;
            }
            catch (NoWhenBranchMatchedException v13) {
                throw su.catlean.ReflectionInterop.a("A", (Object)v13, (long)-5583772981106596763L, (long)var8_8);
            }
            var21_17 = AutoCrystal.g8;
            AutoCrystal.g8 = var21_17 + 1;
            ItemUtil.I.W((byte)var17_13, var1Fixall, var18_14, var19_15);
        }
    }

    private final void n(short s10, short s11, BlockHitResult blockHitResult, int n10) {
        block15: {
            long l10;
            block14: {
                Object object;
                CallSite callSite;
                Item[] itemArray;
                long l11;
                long l12;
                long l13;
                long l14;
                long l15;
                block13: {
                    boolean bl2;
                    Object object2;
                    Object object3;
                    block11: {
                        block12: {
                            long l16 = l15 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
                            long l17 = l16 ^ 0x1D00146E53ACL;
                            l14 = l16 ^ 0x4C90EF2986C8L;
                            l13 = l16 ^ 0x22240B81EB68L;
                            l12 = l16 ^ 0x2AEE3078CAF6L;
                            l11 = l16 ^ 0x3040337DE070L;
                            l10 = l16 ^ 0x61B7F9B95C52L;
                            CallSite callSite2 = su.catlean.ReflectionInterop.a("A", (long)-1690603045645918716L, (long)l15);
                            object3 = new Item[1];
                            Intrinsics.checkNotNullExpressionValue(Items.STRING, (String)((Object)AutoCrystal.b("i", (int)13945, (long)(0x6C12B25ADDEDB577L ^ l15))));
                            SearchInvResult s12 = ItemUtil.I.b((Item[])object3, l17);
                            object2 = new Item[1];
                            Intrinsics.checkNotNullExpressionValue(Items.REDSTONE, (String)((Object)AutoCrystal.b("i", (int)24359, (long)(0x7500CE8AE3275C3CL ^ l15))));
                            object3 = ItemUtil.I.b((Item[])object2, l17);
                            itemArray = new Item[1];
                            Intrinsics.checkNotNullExpressionValue(Items.TORCH, (String)((Object)AutoCrystal.b("i", (int)31751, (long)(0x30BBE45C92B8FFEBL ^ l15))));
                            object2 = ItemUtil.I.b(itemArray, l17);
                            callSite = callSite2;
                            try {
                                try {
                                    bl2 = s12.y();
                                    if (callSite == false) break block11;
                                    if (!bl2) break block12;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-1663376526978908659L, (long)l15);
                                }
                                object = s12;
                                break block13;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-1663376526978908659L, (long)l15);
                            }
                        }
                        try {
                            object = object3;
                            if (callSite == false) break block13;
                            bl2 = ((SearchInvResult)object).y();
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-1663376526978908659L, (long)l15);
                        }
                    }
                    object = bl2 ? object3 : object2;
                }
                itemArray = object;
                try {
                    boolean bl3;
                    try {
                        if (n10 < 0) break block14;
                        bl3 = itemArray.y();
                        if (callSite == false) break block14;
                        if (bl3) {
                        }
                        break block15;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-1663376526978908659L, (long)l15);
                    }
                    ItemUtil.I.T(l11, itemArray.I());
                    Mc.r(l14).interactBlock(Mc.f(l13), Hand.MAIN_HAND, new BlockHitResult(blockHitResult.getBlockPos().toCenterPos().add(0.0, 0.5, 0.0), Direction.UP, blockHitResult.getBlockPos(), false));
                    VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), l12);
                    VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, blockHitResult.getBlockPos().up(), Direction.UP), l12);
                    bl3 = Mc.r(l14).breakBlock(blockHitResult.getBlockPos().up());
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-1663376526978908659L, (long)l15);
                }
            }
            ItemUtil.I.q(l10);
        }
    }

    public final boolean d(@NotNull BlockPos base, @NotNull ArrayList entities, long a10) {
        boolean bl2;
        a10 = CrystalDamageCalc ^ a10;
        CallSite callSite = su.catlean.ReflectionInterop.a("A", (long)-8285285962715579511L, (long)a10);
        Intrinsics.checkNotNullParameter(base, (String)((Object)AutoCrystal.b("i", (int)20643, (long)(0x34B56D98F76F36A7L ^ a10))));
        Intrinsics.checkNotNullParameter(entities, (String)((Object)AutoCrystal.b("i", (int)554, (long)(0x5C7ECA3E8E2A640DL ^ a10))));
        CallSite callSite2 = callSite;
        Box box = new Box(base.up());
        try {
            bl2 = entities.stream().anyMatch(arg_0 -> AutoCrystal.p(arg_0 -> AutoCrystal.d(box, arg_0), arg_0));
            if (callSite2 == false) {
                su.catlean.ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-8231492004165824904L, (long)a10);
            }
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8257496218999415936L, (long)a10);
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void z(boolean offHand, long a, boolean attack) {
        block11: {
            block13: {
                block12: {
                    block10: {
                        block9: {
                            EnumHolder135 = a = AutoCrystal.ab ^ a;
                            var5_4 = EnumHolder135 ^ 116635619137686L;
                            var7_5 = EnumHolder135 ^ 108707289282824L;
                            var9_6 = su.catlean.ReflectionInterop.a("A", (long)-7235640874802968346L, (long)a);
                            try {
                                try {
                                    if (!attack) {
                                        Proxy = Mc.f(var5_4);
                                        if (!offHand) break block9;
                                    }
                                    ** GOTO lbl26
                                }
                                catch (NoWhenBranchMatchedException ShaderManager) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)ShaderManager, (long)-7272126008212943373L, (long)a);
                                }
                                Internal36 = Hand.OFF_HAND;
                                break block10;
                            }
                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-7272126008212943373L, (long)a);
                            }
                        }
                        Internal36 = Hand.MAIN_HAND;
                    }
                    try {
                        try {
                            Proxy.swingHand(Internal36);
                            if (a >= 0L && var9_6 == false) break block11;
lbl26:
                            // WatermarkWidget sources

                            EnumHolder136 = EnumHolder137;
                            ReflectionUtil157 = EnumHolder137;
                            if (!offHand) break block12;
                        }
                        catch (NoWhenBranchMatchedException RenderUtil08) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)RenderUtil08, (long)-7272126008212943373L, (long)a);
                        }
                        ItemUtil10 = Hand.OFF_HAND;
                        break block13;
                    }
                    catch (NoWhenBranchMatchedException v10) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)v10, (long)-7272126008212943373L, (long)a);
                    }
                }
                ItemUtil10 = Hand.MAIN_HAND;
            }
            v5(ItemUtil10);
            VN0csc.G((Packet)ReflectionUtil157, var7_5);
        }
    }

    /*
     * Exception decompiling
     */
    public final int AW(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is WatermarkWidget[SWITCH]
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
    public final int U(long a, boolean place) {
        EnumHolder135 = a = AutoCrystal.ab ^ a;
        var4_3 = EnumHolder135 ^ 102049816172414L;
        var6_4 = EnumHolder135 ^ 51170993240934L;
        var8_5 = EnumHolder135 ^ 32142914548677L;
        var10_6 = su.catlean.ReflectionInterop.a("A", (long)-7565334377170434959L, (long)a);
        try {
            Proxy = Internal35.J[this.A4(var4_3).ordinal()];
            if (var10_6 == false) {
            }
            ** GOTO lbl17
        }
        catch (NoWhenBranchMatchedException ShaderManager) {
            throw su.catlean.ReflectionInterop.a("A", (Object)ShaderManager, (long)-7529058228312702620L, (long)a);
        }
        {
            ** switch (Proxy)
        }
lbl-1000:
        // 1 sources

        {
            case 1: {
                Proxy = (int)place;
lbl17:
                // WatermarkWidget sources

                try {
                    try {
                        if (var10_6 != false) break;
                        if (Proxy != 0) {
                        }
                        ** GOTO lbl29
                    }
                    catch (NoWhenBranchMatchedException Internal36) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)Internal36, (long)-7529058228312702620L, (long)a);
                    }
                    Proxy = Math.min((int)Math.floor((double)EntityUtil28.h(EntityUtil28.o, null, 1, var8_5, null) / 50.0), (int)AutoCrystal.c("b", (int)13306, (long)(869903909565936937L ^ a)));
                    break;
                }
                catch (NoWhenBranchMatchedException ReflectionUtil156) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-7529058228312702620L, (long)a);
                }
lbl29:
                // 1 sources

                Proxy = 0;
                break;
            }
lbl31:
            // 1 sources

            case WatermarkWidget: {
                try {
                    try {
                        Proxy = (int)place;
                        if (var10_6 != false) break;
                        if (Proxy != 0) {
                        }
                        ** GOTO lbl45
                    }
                    catch (NoWhenBranchMatchedException EnumHolder136) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)EnumHolder136, (long)-7529058228312702620L, (long)a);
                    }
                    Proxy = this.R(var6_4);
                    break;
                }
                catch (NoWhenBranchMatchedException EnumHolder137) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)EnumHolder137, (long)-7529058228312702620L, (long)a);
                }
lbl45:
                // 1 sources

                Proxy = 0;
                break;
            }
lbl47:
            // 1 sources

            case 3: {
                Proxy = 0;
                break;
            }
lbl50:
            // 1 sources

            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        try {
            if (a >= 0L && su.catlean.ReflectionInterop.a("A", (long)-7503914781351963978L, (long)a) == null) {
                su.catlean.ReflectionInterop.a("A", (int)(++var10_6), (long)-7524791731806884233L, (long)a);
            }
        }
        catch (NoWhenBranchMatchedException ReflectionUtil157) {
            throw su.catlean.ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-7529058228312702620L, (long)a);
        }
        return Proxy;
    }

    /*
     * Exception decompiling
     */
    public final boolean AU(short var1Fixall, short var2_2, int var3_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [24[DOLOOP], 22[UNCONDITIONALDOLOOP]], but top level block is 9[TRYBLOCK]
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

    public final void f(@NotNull Vec3d v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        ReflectionUtil64.a();
        B.set(v10);
    }

    private final CrystalConfigState J(PlayerEntity playerEntity, long l10) {
        long l11 = l10 = CrystalDamageCalc ^ l10;
        long l12 = l11 ^ 0x3CDA38A07919L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x1183BC796E7AL;
        int n13 = (int)(l13 >>> 32);
        long l14 = l13 << 32 >>> 32;
        long l15 = l11 ^ 0x1D742181BB49L;
        long l16 = l11 ^ 0x33601609AF33L;
        long l17 = l11 ^ 0x777528B5A970L;
        long l18 = l11 ^ 0x2A52124C2A33L;
        long l19 = l11 ^ 0x35A4FB09A54CL;
        long l20 = l11 ^ 0xBE4A687D192L;
        int n14 = (int)(l20 >>> 48);
        int n15 = (int)(l20 << 16 >>> 32);
        int n16 = (int)(l20 << 48 >>> 48);
        long l21 = l11 ^ 0x2D8BC80D3411L;
        long l22 = l11 ^ 0x2AE23BFDE322L;
        long l23 = l11 ^ 0x71117A143783L;
        long l24 = l11 ^ 0x535E37239D13L;
        long l25 = l11 ^ 0x212332DD3C76L;
        long l26 = l11 ^ 0x5548F0195FBEL;
        long l27 = l11 ^ 0x10E1899F624CL;
        long l28 = l11 ^ 0x66C54AB0A854L;
        long l29 = l11 ^ 0x37B84CCDB5E8L;
        int n17 = (int)(l29 >>> 48);
        int n18 = (int)(l29 << 16 >>> 48);
        int n19 = (int)(l29 << 32 >>> 32);
        long l30 = l11 ^ 0x81930D06286L;
        long l31 = l11 ^ 0x611D55BB8339L;
        long l32 = l11 ^ 0xECD73E9789FL;
        long l33 = l11 ^ 0x147CCF336D2FL;
        int n20 = (int)(l33 >>> 48);
        int n21 = (int)(l33 << 16 >>> 32);
        int n22 = (int)(l33 << 48 >>> 48);
        long l34 = l11 ^ 0x111079002FD3L;
        int n23 = (int)(l34 >>> 32);
        int n24 = (int)(l34 << 32 >>> 48);
        int n25 = (int)(l34 << 48 >>> 48);
        long l35 = l11 ^ 0x605FC9EB2B48L;
        long l36 = l11 ^ 0x4990D53ED75CL;
        long l37 = l11 ^ 0x7B1F9365E510L;
        ArrayList arrayList = Lists.newArrayList((Iterable)Mc.i((char)n10, n11, (short)n12).getEntities());
        Intrinsics.checkNotNullExpressionValue(arrayList, (String)((Object)AutoCrystal.b("i", (int)139, (long)(0x4D4B3DE66D455416L ^ l10))));
        return new CrystalConfigState(arrayList, playerEntity, this.P(l24), l18, this.T(l27), this.f(l35), this.u(l36), this.AH(l19), this.A3(n23, (short)n24, (char)n25), this.AO(l17), this.AK(l31), this.G(l26), this.rb(l28), this.AL(n13, l14), this.AP((short)n17, (short)n18, n19), this.AR(l25), this.AT(l22), this.h((char)n14, n15, (char)n16), this.Ac(l23), this.Aw(l21), this.Ay(l30), this.AM((char)n20, n21, n22), this.AV(l16), this.A(l37), this.Y(l32), this.Ao(l15));
    }

    @NotNull
    public final CrystalConfigState m(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x2B83949CB4D8L;
        PlayerEntity playerEntity = u;
        Intrinsics.checkNotNull(playerEntity);
        return this.J(playerEntity, l11);
    }

    private static final boolean y() {
        boolean bl2;
        long l10 = CrystalDamageCalc ^ 0x26705CDED93BL;
        long l11 = l10 ^ 0x753639CACA74L;
        try {
            bl2 = V.A4(l11) == UiEnum.CUSTOM;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-8464163067730551698L, (long)l10);
        }
        return bl2;
    }

    private static final boolean Ax() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = CrystalDamageCalc ^ 0x7BA0D0F0B2D0L;
                long l11 = l10 ^ 0x81DC5FBB363L;
                int n10 = (int)(l11 >>> 48);
                int n11 = (int)(l11 << 16 >>> 32);
                int n12 = (int)(l11 << 48 >>> 48);
                CallSite callSite = su.catlean.ReflectionInterop.a("A", (long)-2169613237625359728L, (long)l10);
                try {
                    bl2 = V.AM((char)n10, n11, n12);
                    if (callSite != false) break block2;
                    if (bl2) break block3;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2206168601535252603L, (long)l10);
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean Ai() {
        long l10 = CrystalDamageCalc ^ 0x18B775D11EB4L;
        long l11 = l10 ^ 0x62028E68C961L;
        return V.Ao(l11);
    }

    private static final boolean AI() {
        long l10 = CrystalDamageCalc ^ 0x72DC03B299CL;
        long l11 = l10 ^ 0x7D983B82FE49L;
        return V.Ao(l11);
    }

    private static final boolean Af() {
        long l10 = CrystalDamageCalc ^ 0x27E29437E800L;
        long l11 = l10 ^ 0x5D576F8E3FD5L;
        return V.Ao(l11);
    }

    private static final boolean Ad() {
        long l10 = CrystalDamageCalc ^ 0x7C8FD48CB1B9L;
        long l11 = l10 ^ 0x63A2F35666CL;
        return V.Ao(l11);
    }

    private static final boolean A2() {
        long l10 = CrystalDamageCalc ^ 0x7441E120BEFL;
        long l11 = l10 ^ 0x7DF1E5ABDC3AL;
        return V.Ao(l11);
    }

    private static final boolean Ah() {
        boolean bl2;
        long l10 = CrystalDamageCalc ^ 0x354A1E75ED4BL;
        long l11 = l10 ^ 0x22A4284A677EL;
        try {
            bl2 = V.Am(l11) == EnumHolder157.CONDITIONS;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4685621910374209506L, (long)l10);
        }
        return bl2;
    }

    private static final boolean AC() {
        boolean bl2;
        long l10 = CrystalDamageCalc ^ 0x13C108B58B21L;
        long l11 = l10 ^ 0x42F3E8A0114L;
        try {
            bl2 = V.Am(l11) == EnumHolder157.CONDITIONS;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-2840798049471836556L, (long)l10);
        }
        return bl2;
    }

    private static final boolean t() {
        boolean bl2;
        block8: {
            block7: {
                AutoCrystal o62;
                CallSite callSite;
                int n10;
                int n11;
                int n12;
                long l10;
                block6: {
                    long l11 = l10 = CrystalDamageCalc ^ 0x4741185FF33FL;
                    long l12 = l11 ^ 0x205066A7ADCDL;
                    n12 = (int)(l12 >>> 48);
                    n11 = (int)(l12 << 16 >>> 48);
                    n10 = (int)(l12 << 32 >>> 32);
                    long l13 = l11 ^ 0x50AF2E60790AL;
                    callSite = su.catlean.ReflectionInterop.a("A", (long)-6913939531541138561L, (long)l10);
                    try {
                        try {
                            o62 = V;
                            if (callSite != false) break block6;
                            if (o62.Am(l13) != EnumHolder157.CONDITIONS) break block7;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6877803974411307414L, (long)l10);
                        }
                        o62 = V;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6877803974411307414L, (long)l10);
                    }
                }
                try {
                    bl2 = o62.J((char)n12, (short)n11, n10);
                    if (callSite != false) break block8;
                    if (!bl2) break block7;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-6877803974411307414L, (long)l10);
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean H() {
        long l10 = CrystalDamageCalc ^ 0x2CC90BC0E0B8L;
        long l11 = l10 ^ 0x40EC777F5DB6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        return V.h((char)n10, n11, (char)n12);
    }

    private static final boolean A9() {
        long l10 = CrystalDamageCalc ^ 0x7A2072C223E7L;
        long l11 = l10 ^ 0xE262FBEF2EEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return V.ro((short)n10, (char)n11, n12);
    }

    private static final void T(CrystalConfigState ej2) {
        long l10 = CrystalDamageCalc ^ 0x5BDC4F23893EL;
        long l11 = l10 ^ 0x48E4B3536915L;
        V.H(l11, ej2);
    }

    private static final void a(Packet packet) {
        long l10 = CrystalDamageCalc ^ 0x5A5F2539F29DL;
        long l11 = l10 ^ 0x26E2146E3D2AL;
        V.S(((EntitySpawnS2CPacket)packet).getEntityId(), l11, new Vec3d(((EntitySpawnS2CPacket)packet).getX(), ((EntitySpawnS2CPacket)packet).getY(), ((EntitySpawnS2CPacket)packet).getZ()));
    }

    /*
     * Exception decompiling
     */
    private static final Unit b(int var0, Vec3d var1Fixall) {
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

    private static final Packet e(boolean bl2, BlockHitResult blockHitResult, int n10) {
        Hand hand;
        PlayerInteractBlockC2SPacket playerInteractBlockC2SPacket;
        PlayerInteractBlockC2SPacket playerInteractBlockC2SPacket2;
        long l10 = CrystalDamageCalc ^ 0x560BA479962BL;
        try {
            PlayerInteractBlockC2SPacket playerInteractBlockC2SPacket3;
            playerInteractBlockC2SPacket2 = playerInteractBlockC2SPacket3;
            playerInteractBlockC2SPacket = playerInteractBlockC2SPacket3;
            hand = bl2 ? Hand.OFF_HAND : Hand.MAIN_HAND;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4208278556392303746L, (long)l10);
        }
        playerInteractBlockC2SPacket2(hand, blockHitResult, n10);
        return (Packet)playerInteractBlockC2SPacket;
    }

    /*
     * Unable AutoArmor fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit Q(BlockHitResult var0, DamageData var1Fixall) {
        block190: {
            block189: {
                block188: {
                    block179: {
                        block186: {
                            block187: {
                                block183: {
                                    block184: {
                                        block185: {
                                            block180: {
                                                block181: {
                                                    block182: {
                                                        block178: {
                                                            block176: {
                                                                block177: {
                                                                    block192: {
                                                                        block175: {
                                                                            block174: {
                                                                                block172: {
                                                                                    block171: {
                                                                                        block170: {
                                                                                            block169: {
                                                                                                block164: {
                                                                                                    block163: {
                                                                                                        block162: {
                                                                                                            block168: {
                                                                                                                block191: {
                                                                                                                    block167: {
                                                                                                                        block166: {
                                                                                                                            block165: {
                                                                                                                                block161: {
                                                                                                                                    block160: {
                                                                                                                                        block158: {
                                                                                                                                            block159: {
                                                                                                                                                block154: {
                                                                                                                                                    block155: {
                                                                                                                                                        block156: {
                                                                                                                                                            block157: {
                                                                                                                                                                block152: {
                                                                                                                                                                    block153: {
                                                                                                                                                                        block150: {
                                                                                                                                                                            block151: {
                                                                                                                                                                                block148: {
                                                                                                                                                                                    block149: {
                                                                                                                                                                                        block145: {
                                                                                                                                                                                            block147: {
                                                                                                                                                                                                block146: {
                                                                                                                                                                                                    EnumHolder135 = var2_2 = AutoCrystal.ab ^ 134638493724555L;
                                                                                                                                                                                                    Proxy = EnumHolder135 ^ 36730913651214L;
                                                                                                                                                                                                    var4_3 = (int)(Proxy >>> 48);
                                                                                                                                                                                                    var5_4 = (int)(Proxy << 16 >>> 32);
                                                                                                                                                                                                    var6_5 = (int)(Proxy << 48 >>> 48);
                                                                                                                                                                                                    var7_6 = EnumHolder135 ^ 822451236256L;
                                                                                                                                                                                                    var9_7 = EnumHolder135 ^ 65448802721782L;
                                                                                                                                                                                                    var11_8 = EnumHolder135 ^ 91498543577494L;
                                                                                                                                                                                                    var13_9 = EnumHolder135 ^ 112826410157533L;
                                                                                                                                                                                                    var15_10 = EnumHolder135 ^ 49108379192406L;
                                                                                                                                                                                                    var17_11 = EnumHolder135 ^ 11720423106759L;
                                                                                                                                                                                                    ShaderManager = EnumHolder135 ^ 109873462633093L;
                                                                                                                                                                                                    var19_12 = (int)(ShaderManager >>> 48);
                                                                                                                                                                                                    var20_13 = (int)(ShaderManager << 16 >>> 32);
                                                                                                                                                                                                    var21_14 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                                                                                                    var22_15 = EnumHolder135 ^ 81063153180197L;
                                                                                                                                                                                                    var24_16 = EnumHolder135 ^ 33574419364439L;
                                                                                                                                                                                                    var26_17 = EnumHolder135 ^ 108364676054818L;
                                                                                                                                                                                                    Internal36 = EnumHolder135 ^ 46224071898879L;
                                                                                                                                                                                                    var28_18 = (int)(Internal36 >>> 48);
                                                                                                                                                                                                    var29_19 = (int)(Internal36 << 16 >>> 48);
                                                                                                                                                                                                    var30_20 = (int)(Internal36 << 32 >>> 32);
                                                                                                                                                                                                    ReflectionUtil156 = EnumHolder135 ^ 55256348155859L;
                                                                                                                                                                                                    var31_21 = (int)(ReflectionUtil156 >>> 48);
                                                                                                                                                                                                    var32_22 = (int)(ReflectionUtil156 << 16 >>> 48);
                                                                                                                                                                                                    var33_23 = (int)(ReflectionUtil156 << 32 >>> 32);
                                                                                                                                                                                                    var34_24 = EnumHolder135 ^ 23824678478225L;
                                                                                                                                                                                                    var36_25 = EnumHolder135 ^ 71965524770747L;
                                                                                                                                                                                                    var38_26 = EnumHolder135 ^ 138915757787007L;
                                                                                                                                                                                                    var40_27 = EnumHolder135 ^ 52532334449179L;
                                                                                                                                                                                                    var42_28 = EnumHolder135 ^ 103560517480453L;
                                                                                                                                                                                                    var44_29 = EnumHolder135 ^ 64389293561783L;
                                                                                                                                                                                                    EnumHolder136 = EnumHolder135 ^ 129530396991031L;
                                                                                                                                                                                                    var46_30 = (int)(EnumHolder136 >>> 32);
                                                                                                                                                                                                    var47_31 = (int)(EnumHolder136 << 32 >>> 48);
                                                                                                                                                                                                    var48_32 = (int)(EnumHolder136 << 48 >>> 48);
                                                                                                                                                                                                    EnumHolder137 = EnumHolder135 ^ 56394788230713L;
                                                                                                                                                                                                    var49_33 = (int)(EnumHolder137 >>> 32);
                                                                                                                                                                                                    var50_34 = EnumHolder137 << 32 >>> 32;
                                                                                                                                                                                                    var52_35 = EnumHolder135 ^ 131614006644415L;
                                                                                                                                                                                                    ReflectionUtil157 = EnumHolder135 ^ 6382451484388L;
                                                                                                                                                                                                    var54_36 = (int)(ReflectionUtil157 >>> 32);
                                                                                                                                                                                                    var55_37 = (int)(ReflectionUtil157 << 32 >>> 48);
                                                                                                                                                                                                    var56_38 = (int)(ReflectionUtil157 << 48 >>> 48);
                                                                                                                                                                                                    var57_39 = EnumHolder135 ^ 75224853314867L;
                                                                                                                                                                                                    RenderUtil08 = EnumHolder135 ^ 30286229518621L;
                                                                                                                                                                                                    var59_40 = (int)(RenderUtil08 >>> 56);
                                                                                                                                                                                                    var60_41 = (int)(RenderUtil08 << 8 >>> 32);
                                                                                                                                                                                                    var61_42 = (int)(RenderUtil08 << 40 >>> 40);
                                                                                                                                                                                                    var62_43 = EnumHolder135 ^ 14529016271468L;
                                                                                                                                                                                                    ItemUtil10 = EnumHolder135 ^ 37784330296449L;
                                                                                                                                                                                                    var64_44 = (int)(ItemUtil10 >>> 48);
                                                                                                                                                                                                    var65_45 = (int)(ItemUtil10 << 16 >>> 32);
                                                                                                                                                                                                    var66_46 = (int)(ItemUtil10 << 48 >>> 48);
                                                                                                                                                                                                    var67_47 = EnumHolder135 ^ 43679738889992L;
                                                                                                                                                                                                    var69_48 = EnumHolder135 ^ 107474404570391L;
                                                                                                                                                                                                    var71_49 = EnumHolder135 ^ 135383010499783L;
                                                                                                                                                                                                    v10 = EnumHolder135 ^ 45694267197161L;
                                                                                                                                                                                                    var73_50 = (int)(v10 >>> 48);
                                                                                                                                                                                                    var74_51 = (int)(v10 << 16 >>> 48);
                                                                                                                                                                                                    var75_52 = (int)(v10 << 32 >>> 32);
                                                                                                                                                                                                    var76_53 = EnumHolder135 ^ 109797060039101L;
                                                                                                                                                                                                    v11 = EnumHolder135 ^ 13371300027140L;
                                                                                                                                                                                                    var78_54 = (int)(v11 >>> 56);
                                                                                                                                                                                                    var79_55 = v11 << 8 >>> 8;
                                                                                                                                                                                                    var81_56 = EnumHolder135 ^ 93663880484518L;
                                                                                                                                                                                                    v12 = EnumHolder135 ^ 123694128373864L;
                                                                                                                                                                                                    var83_57 = (int)(v12 >>> 32);
                                                                                                                                                                                                    var84_58 = (int)(v12 << 32 >>> 32);
                                                                                                                                                                                                    v13 = su.catlean.ReflectionInterop.a("A", (long)4375525842575241163L, (long)var2_2);
                                                                                                                                                                                                    v14 = Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(var0.getBlockPos().up()).getBlock();
                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(v14, (String)AutoCrystal.b("i", (int)23602, (long)(3455858963109940102L ^ var2_2)));
                                                                                                                                                                                                    var87_59 = v14;
                                                                                                                                                                                                    var88_60 = -1;
                                                                                                                                                                                                    var86_61 = v13;
                                                                                                                                                                                                    var89_62 = Mc.f(var36_25).getOffHandStack().getItem() instanceof EndCrystalItem;
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                v15 = Mc.f(var36_25).getMainHandStack().getItem() instanceof EndCrystalItem;
                                                                                                                                                                                                                if (var86_61 != false) break block145;
                                                                                                                                                                                                                if (v15 != 0) break block146;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NoWhenBranchMatchedException v16) {
                                                                                                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v16, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                                            }
                                                                                                                                                                                                            v15 = var89_62;
                                                                                                                                                                                                            if (var86_61 != false) break block145;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NoWhenBranchMatchedException v17) {
                                                                                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v17, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        if (v15 == 0) break block147;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NoWhenBranchMatchedException v18) {
                                                                                                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v18, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                v15 = 1;
                                                                                                                                                                                                break block145;
                                                                                                                                                                                            }
                                                                                                                                                                                            v15 = 0;
                                                                                                                                                                                        }
                                                                                                                                                                                        var90_63 = v15;
                                                                                                                                                                                        var92_64 = new Item[1];
                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(Items.END_CRYSTAL, (String)AutoCrystal.b("i", (int)26557, (long)(1920085487503552661L ^ var2_2)));
                                                                                                                                                                                        var91_66 = ItemUtil.I.b(var92_64, var38_26).I();
                                                                                                                                                                                        try {
                                                                                                                                                                                            v19 = AutoCrystal.V.AD(var71_49) == EnumHolder93.INVENTORY ? 1 : 0;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NoWhenBranchMatchedException v20) {
                                                                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v20, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                        }
                                                                                                                                                                                        var92_65 = v19;
                                                                                                                                                                                        var93_67 = false;
                                                                                                                                                                                        var94_68 = false;
                                                                                                                                                                                        try {
                                                                                                                                                                                            try {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        v21 = AutoCrystal.V.AP((short)var28_18, (short)var29_19, var30_20);
                                                                                                                                                                                                        if (var86_61 != false) break block148;
                                                                                                                                                                                                        if (v21 == 0) break block149;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NoWhenBranchMatchedException v22) {
                                                                                                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v22, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                                    }
                                                                                                                                                                                                    v21 = Intrinsics.areEqual(var87_59, Blocks.FIRE);
                                                                                                                                                                                                    if (var86_61 != false) break block148;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NoWhenBranchMatchedException v23) {
                                                                                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v23, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                                }
                                                                                                                                                                                                if (v21 == 0) break block149;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NoWhenBranchMatchedException v24) {
                                                                                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v24, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                            }
                                                                                                                                                                                            VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, var0.getBlockPos().up(), Direction.UP), var22_15);
                                                                                                                                                                                            VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), var22_15);
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NoWhenBranchMatchedException v25) {
                                                                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v25, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    v21 = AutoCrystal.V.Ay(var34_24);
                                                                                                                                                                                }
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            try {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        if (var86_61 != false) break block150;
                                                                                                                                                                                                        if (v21 == 0) break block151;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NoWhenBranchMatchedException v26) {
                                                                                                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v26, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                                    }
                                                                                                                                                                                                    v21 = AutoCrystal.V.AP((short)var28_18, (short)var29_19, var30_20);
                                                                                                                                                                                                    if (var86_61 != false) break block150;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NoWhenBranchMatchedException v27) {
                                                                                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v27, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                                }
                                                                                                                                                                                                if (v21 == 0) break block151;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NoWhenBranchMatchedException v28) {
                                                                                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v28, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                            }
                                                                                                                                                                                            v21 = Intrinsics.areEqual(var87_59, Blocks.TRIPWIRE);
                                                                                                                                                                                            if (var86_61 != false) break block150;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NoWhenBranchMatchedException v29) {
                                                                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v29, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                        }
                                                                                                                                                                                        if (v21 == 0) break block151;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NoWhenBranchMatchedException v30) {
                                                                                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v30, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                    }
                                                                                                                                                                                    VN0csc.G((Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, var0.getBlockPos().up(), Direction.UP), var22_15);
                                                                                                                                                                                    Mc.r(var40_27).breakBlock(var0.getBlockPos().up());
                                                                                                                                                                                    VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), var22_15);
                                                                                                                                                                                }
                                                                                                                                                                                catch (NoWhenBranchMatchedException v31) {
                                                                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v31, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            v21 = AutoCrystal.V.Ay(var34_24);
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (var86_61 != false) break block152;
                                                                                                                                                                                        if (v21 == 0) break block153;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NoWhenBranchMatchedException v32) {
                                                                                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v32, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                    }
                                                                                                                                                                                    v21 = Intrinsics.areEqual(var87_59, Blocks.LAVA);
                                                                                                                                                                                    if (var86_61 != false) break block152;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NoWhenBranchMatchedException v33) {
                                                                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v33, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                                }
                                                                                                                                                                                if (v21 == 0) break block153;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NoWhenBranchMatchedException v34) {
                                                                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v34, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                            }
                                                                                                                                                                            AutoCrystal.V.n((short)var73_50, (short)var74_51, var0, var75_52);
                                                                                                                                                                        }
                                                                                                                                                                        catch (NoWhenBranchMatchedException v35) {
                                                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v35, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    v21 = var90_63;
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            if (var86_61 != false) break block154;
                                                                                                                                                                            if (v21 != 0) break block155;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NoWhenBranchMatchedException v36) {
                                                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v36, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                        }
                                                                                                                                                                        v37 = ((Collection)SpeedMine.e(SpeedMine.m, false, 1, var57_39, null)).isEmpty();
                                                                                                                                                                        if (var86_61 != false) break block156;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NoWhenBranchMatchedException v38) {
                                                                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v38, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                    }
                                                                                                                                                                    if (v37) break block157;
                                                                                                                                                                }
                                                                                                                                                                catch (NoWhenBranchMatchedException v39) {
                                                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v39, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                }
                                                                                                                                                                v37 = true;
                                                                                                                                                                break block156;
                                                                                                                                                            }
                                                                                                                                                            v37 = false;
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    if (!v37) break block155;
                                                                                                                                                                    v21 = (int)SpeedMine.m.S(var46_30, (char)var47_31, var48_32);
                                                                                                                                                                    if (var86_61 != false) break block154;
                                                                                                                                                                }
                                                                                                                                                                catch (NoWhenBranchMatchedException v40) {
                                                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v40, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                                }
                                                                                                                                                                if (v21 == 0) break block155;
                                                                                                                                                            }
                                                                                                                                                            catch (NoWhenBranchMatchedException v41) {
                                                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v41, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                            }
                                                                                                                                                            if (SpeedMine.m.Nx(var15_10) != EnumHolder84.Alternative) break block155;
                                                                                                                                                        }
                                                                                                                                                        catch (NoWhenBranchMatchedException v42) {
                                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v42, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                        }
                                                                                                                                                        var94_68 = true;
                                                                                                                                                        var92_65 = 1;
                                                                                                                                                    }
                                                                                                                                                    v21 = var92_65;
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                if (var86_61 != false) break block158;
                                                                                                                                                                if (v21 == 0) break block159;
                                                                                                                                                            }
                                                                                                                                                            catch (NoWhenBranchMatchedException v43) {
                                                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v43, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                            }
                                                                                                                                                            v21 = (int)Mc.f((long)var36_25).currentScreenHandler.getCursorStack().isEmpty();
                                                                                                                                                            if (var86_61 != false) break block158;
                                                                                                                                                        }
                                                                                                                                                        catch (NoWhenBranchMatchedException v44) {
                                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v44, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                        }
                                                                                                                                                        if (v21 == 0) {
                                                                                                                                                            return Unit.INSTANCE;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    catch (NoWhenBranchMatchedException v45) {
                                                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v45, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                catch (NoWhenBranchMatchedException v46) {
                                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v46, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            v21 = var92_65;
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            if (var86_61 != false) break block160;
                                                                                                                                            if (v21 == 0) break block161;
                                                                                                                                        }
                                                                                                                                        catch (NoWhenBranchMatchedException v47) {
                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v47, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                        v21 = var91_66;
                                                                                                                                    }
                                                                                                                                    if (v21 == -1) {
                                                                                                                                        var95_69 = new Item[1];
                                                                                                                                        Intrinsics.checkNotNullExpressionValue(Items.END_CRYSTAL, (String)AutoCrystal.b("i", (int)4294, (long)(2118278656021743511L ^ var2_2)));
                                                                                                                                        var91_66 = ItemUtil.I.Q(var54_36, (short)var55_37, var95_69, var56_38).I();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                if (AutoCrystal.V.AD(var71_49) == EnumHolder93.NONE) break block162;
                                                                                                                                                v48 = var90_63;
                                                                                                                                                if (var86_61 != false) break block163;
                                                                                                                                            }
                                                                                                                                            catch (NoWhenBranchMatchedException v49) {
                                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v49, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                            }
                                                                                                                                            if (v48 != 0) break block162;
                                                                                                                                        }
                                                                                                                                        catch (NoWhenBranchMatchedException v50) {
                                                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v50, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                        v48 = var91_66;
                                                                                                                                        v51 = -1;
                                                                                                                                        if (var86_61 != false) break block164;
                                                                                                                                    }
                                                                                                                                    catch (NoWhenBranchMatchedException v52) {
                                                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v52, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                    }
                                                                                                                                    if (v48 == v51) break block162;
                                                                                                                                }
                                                                                                                                catch (NoWhenBranchMatchedException v53) {
                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v53, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                }
                                                                                                                                var88_60 = Mc.f(var36_25).getInventory().getSelectedSlot();
                                                                                                                                try {
                                                                                                                                    v54 = var92_65;
                                                                                                                                    if (var86_61 != false) break block165;
                                                                                                                                    if (v54 != 0) {
                                                                                                                                    }
                                                                                                                                    ** GOTO lbl357
                                                                                                                                }
                                                                                                                                catch (NoWhenBranchMatchedException v55) {
                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v55, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                }
                                                                                                                                v54 = var91_66;
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    v56 = AutoCrystal.c("b", (int)11911, (long)(1343995223532864330L ^ var2_2));
                                                                                                                                    if (var86_61 != false) break block166;
                                                                                                                                    if (v54 >= v56) break block167;
                                                                                                                                }
                                                                                                                                catch (NoWhenBranchMatchedException v57) {
                                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v57, (long)4339531100779522782L, (long)var2_2);
                                                                                                                                }
                                                                                                                                v54 = var91_66;
                                                                                                                                v56 = AutoCrystal.c("b", (int)8704, (long)(7070228186321096485L ^ var2_2));
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException v58) {
                                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v58, (long)4339531100779522782L, (long)var2_2);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        v59 = v54 + v56;
                                                                                                                        break block191;
                                                                                                                    }
                                                                                                                    v59 = var91_66;
                                                                                                                }
                                                                                                                EntityUtil17.K(v59, Mc.f(var36_25).getInventory().getSelectedSlot(), SlotActionType.SWAP, true, var49_33, var50_34);
                                                                                                                var93_67 = true;
                                                                                                                try {
                                                                                                                    AutoCrystal.gE.set(var94_68);
                                                                                                                    if (var86_61 == false) break block162;
lbl357:
                                                                                                                    // WatermarkWidget sources

                                                                                                                    if (AutoCrystal.V.AD(var71_49) != EnumHolder93.SILENT) break block168;
                                                                                                                }
                                                                                                                catch (NoWhenBranchMatchedException v60) {
                                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v60, (long)4339531100779522782L, (long)var2_2);
                                                                                                                }
                                                                                                                var95_70 = AutoCrystal.g8;
                                                                                                                AutoCrystal.g8 = var95_70 + 1;
                                                                                                            }
                                                                                                            ItemUtil.I.W((byte)var59_40, var91_66, var60_41, var61_42);
                                                                                                        }
                                                                                                        v48 = var91_66;
                                                                                                    }
                                                                                                    try {
                                                                                                        if (var86_61 != false) break block169;
                                                                                                        v51 = -1;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v61) {
                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v61, (long)4339531100779522782L, (long)var2_2);
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        if (v48 != v51 && AutoCrystal.V.AD(var71_49) != EnumHolder93.NONE) break block170;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v62) {
                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v62, (long)4339531100779522782L, (long)var2_2);
                                                                                                    }
                                                                                                    v48 = var90_63;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v63) {
                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v63, (long)4339531100779522782L, (long)var2_2);
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    if (var86_61 != false) break block171;
                                                                                                    if (v48 == 0) {
                                                                                                        return Unit.INSTANCE;
                                                                                                    }
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v64) {
                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v64, (long)4339531100779522782L, (long)var2_2);
                                                                                                }
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v65) {
                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v65, (long)4339531100779522782L, (long)var2_2);
                                                                                            }
                                                                                        }
                                                                                        v48 = Mc.f(var36_25).getMainHandStack().getItem() instanceof EndCrystalItem;
                                                                                    }
                                                                                    try {
                                                                                        block173: {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (var86_61 != false) break block172;
                                                                                                                if (v48 != 0) break block173;
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v66) {
                                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v66, (long)4339531100779522782L, (long)var2_2);
                                                                                                            }
                                                                                                            v48 = var89_62;
                                                                                                            if (var86_61 != false) break block172;
                                                                                                        }
                                                                                                        catch (NoWhenBranchMatchedException v67) {
                                                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v67, (long)4339531100779522782L, (long)var2_2);
                                                                                                        }
                                                                                                        if (v48 != 0) break block173;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v68) {
                                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v68, (long)4339531100779522782L, (long)var2_2);
                                                                                                    }
                                                                                                    v69 = AutoCrystal.V;
                                                                                                    if (var86_61 != false) break block174;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v70) {
                                                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v70, (long)4339531100779522782L, (long)var2_2);
                                                                                                }
                                                                                                if (v69.AD(var71_49) != EnumHolder93.SILENT) return Unit.INSTANCE;
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v71) {
                                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v71, (long)4339531100779522782L, (long)var2_2);
                                                                                            }
                                                                                        }
                                                                                        v72 = var0.getBlockPos();
                                                                                        Intrinsics.checkNotNullExpressionValue(v72, (String)AutoCrystal.b("i", (int)9764, (long)(7842797688537444613L ^ var2_2)));
                                                                                        TerrainCacheService.J.n(v72, var24_16);
                                                                                        v48 = var89_62;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v73) {
                                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v73, (long)4339531100779522782L, (long)var2_2);
                                                                                    }
                                                                                }
                                                                                VN0csc.n((SequencedPacketCreator)LambdaMetafactory.metafactory(null, null, null, (I)Lnet/minecraft/network/packet/Packet;, e(boolean net.minecraft.util.hit.BlockHitResult int ), (I)Lnet/minecraft/network/packet/Packet;)((boolean)v48, (BlockHitResult)var0), var67_47);
                                                                                v69 = AutoCrystal.V;
                                                                            }
                                                                            try {
                                                                                v74 = v75;
                                                                                v76 = v75;
                                                                                v77 = var0.getBlockPos();
                                                                                v78 = v77;
                                                                                Intrinsics.checkNotNullExpressionValue(v77, (String)AutoCrystal.b("i", (int)9764, (long)(7842797688537444613L ^ var2_2)));
                                                                                v79 = var0.getSide();
                                                                                v80 = v79;
                                                                                Intrinsics.checkNotNullExpressionValue(v79, (String)AutoCrystal.b("i", (int)10993, (long)(6505829388546702633L ^ var2_2)));
                                                                                v81 = var1Fixall;
                                                                                if (v81 == null || (v81 = v81.R()) == null) break block175;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v82) {
                                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v82, (long)4339531100779522782L, (long)var2_2);
                                                                            }
                                                                            v83 = v81.e();
                                                                            break block192;
                                                                        }
                                                                        v83 = 1.0f;
                                                                    }
                                                                    v74(v78, v80, v83, (v84 = var1Fixall) != null && (v84 = v84.R()) != null ? v84.X() : 1.0f, var7_6);
                                                                    AutoCrystal.gd = v76;
                                                                    AutoCrystal.V.z((boolean)var89_62, var69_48, false);
                                                                    v85 = var0.getBlockPos();
                                                                    Intrinsics.checkNotNullExpressionValue(v85, (String)AutoCrystal.b("i", (int)9764, (long)(7842797688537444613L ^ var2_2)));
                                                                    WorldUtil04.s.K(v85, var17_11);
                                                                    var95_71 = EnumHolder103.E;
                                                                    var96_72 = false;
                                                                    for (T var98_74 : var95_71) {
                                                                        var99_75 = (Direction)var98_74;
                                                                        var100_76 = false;
                                                                        try {
                                                                            v86 = var0.getBlockPos().offset(var99_75);
                                                                            Intrinsics.checkNotNullExpressionValue(v86, (String)AutoCrystal.b("i", (int)5544, (long)(94690497247199873L ^ var2_2)));
                                                                            WorldUtil04.s.K(v86, var17_11);
                                                                            if (var86_61 == false && var86_61 == false) continue;
                                                                            break;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v87) {
                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v87, (long)4339531100779522782L, (long)var2_2);
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            v88 = AutoCrystal.V;
                                                                            if (var86_61 != false) break block176;
                                                                            if (v88.A1((short)var19_12, var20_13, var21_14) != EnumHolder127.TECHNO) break block177;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v89) {
                                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v89, (long)4339531100779522782L, (long)var2_2);
                                                                        }
                                                                        TextureUtil.E.p(var83_57, var84_58);
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v90) {
                                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v90, (long)4339531100779522782L, (long)var2_2);
                                                                    }
                                                                }
                                                                v88 = AutoCrystal.V;
                                                            }
                                                            try {
                                                                try {
                                                                    v91 = v88.S(var81_56);
                                                                    if (var86_61 != false) break block178;
                                                                    if (!v91) break block179;
                                                                }
                                                                catch (NoWhenBranchMatchedException v92) {
                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v92, (long)4339531100779522782L, (long)var2_2);
                                                                }
                                                                v91 = AutoCrystal.V.I(var52_35);
                                                            }
                                                            catch (NoWhenBranchMatchedException v93) {
                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v93, (long)4339531100779522782L, (long)var2_2);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var86_61 != false) break block180;
                                                                    if (v91) {
                                                                    }
                                                                    ** GOTO lbl534
                                                                }
                                                                catch (NoWhenBranchMatchedException v94) {
                                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v94, (long)4339531100779522782L, (long)var2_2);
                                                                }
                                                                cfr_temp_0 = Mc.i((char)var4_3, var5_4, (short)var6_5).getWorldBorder().getSize() - 100.0;
                                                                v95 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                if (var86_61 != false) break block181;
                                                            }
                                                            catch (NoWhenBranchMatchedException v96) {
                                                                throw su.catlean.ReflectionInterop.a("A", (Object)v96, (long)4339531100779522782L, (long)var2_2);
                                                            }
                                                            if (v95 != false) break block182;
                                                        }
                                                        catch (NoWhenBranchMatchedException v97) {
                                                            throw su.catlean.ReflectionInterop.a("A", (Object)v97, (long)4339531100779522782L, (long)var2_2);
                                                        }
                                                        v95 = (double)true;
                                                        break block181;
                                                    }
                                                    v95 = (double)false;
                                                }
                                                try {
                                                    if (v95 == false) break block179;
lbl534:
                                                    // WatermarkWidget sources

                                                    v91 = AutoCrystal.V.Aj(var42_28);
                                                }
                                                catch (NoWhenBranchMatchedException v98) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v98, (long)4339531100779522782L, (long)var2_2);
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        if (var86_61 != false) break block183;
                                                        if (v91) {
                                                        }
                                                        ** GOTO lbl565
                                                    }
                                                    catch (NoWhenBranchMatchedException v99) {
                                                        throw su.catlean.ReflectionInterop.a("A", (Object)v99, (long)4339531100779522782L, (long)var2_2);
                                                    }
                                                    v100 = ((Collection)SpeedMine.m.D(var9_7, false)).isEmpty();
                                                    if (var86_61 != false) break block184;
                                                }
                                                catch (NoWhenBranchMatchedException v101) {
                                                    throw su.catlean.ReflectionInterop.a("A", (Object)v101, (long)4339531100779522782L, (long)var2_2);
                                                }
                                                if (v100) break block185;
                                            }
                                            catch (NoWhenBranchMatchedException v102) {
                                                throw su.catlean.ReflectionInterop.a("A", (Object)v102, (long)4339531100779522782L, (long)var2_2);
                                            }
                                            v100 = true;
                                            break block184;
                                        }
                                        v100 = false;
                                    }
                                    try {
                                        if (!v100) break block179;
lbl565:
                                        // WatermarkWidget sources

                                        ReflectionUtil16.J.f(AutoCrystal.V.rS(var62_43), var44_29, AutoCrystal.V.s(var13_9), AutoCrystal.V.AQ(var11_8), AutoCrystal.V.L((byte)var78_54, var79_55));
                                        v91 = AutoCrystal.f;
                                    }
                                    catch (NoWhenBranchMatchedException v103) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)v103, (long)4339531100779522782L, (long)var2_2);
                                    }
                                }
                                try {
                                    try {
                                        if (var86_61 != false) break block186;
                                        if (v91) break block187;
                                    }
                                    catch (NoWhenBranchMatchedException v104) {
                                        throw su.catlean.ReflectionInterop.a("A", (Object)v104, (long)4339531100779522782L, (long)var2_2);
                                    }
                                    AutoCrystal.f = true;
                                    AutoCrystal.V.W(var26_17, var0, true);
                                }
                                catch (NoWhenBranchMatchedException v105) {
                                    throw su.catlean.ReflectionInterop.a("A", (Object)v105, (long)4339531100779522782L, (long)var2_2);
                                }
                            }
                            v91 = false;
                        }
                        AutoCrystal.f = v91;
                    }
                    try {
                        try {
                            try {
                                AutoCrystal.k.S(var76_53);
                                v106 = su.catlean.ReflectionUtil60.f;
                                if (var86_61 != false || (v107 = var1Fixall) == null) break block188;
                            }
                            catch (NoWhenBranchMatchedException v108) {
                                throw su.catlean.ReflectionInterop.a("A", (Object)v108, (long)4339531100779522782L, (long)var2_2);
                            }
                            if ((v107 = v107.R()) == null) break block188;
                        }
                        catch (NoWhenBranchMatchedException v109) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)v109, (long)4339531100779522782L, (long)var2_2);
                        }
                        v110 = v107.e();
                        break block189;
                    }
                    catch (NoWhenBranchMatchedException v111) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)v111, (long)4339531100779522782L, (long)var2_2);
                    }
                }
                v110 = 0.0f;
            }
            var85_77 = v110;
            v106.g((char)var31_21, (char)var32_22, var33_23, var85_77);
            AutoCrystal.q.add(var0.getBlockPos());
            while (AutoCrystal.q.size() > AutoCrystal.c("b", (int)13306, (long)(870022776032796307L ^ var2_2))) {
                try {
                    AutoCrystal.q.poll();
                    if (var86_61 == false) {
                        if (var86_61 == false) continue;
                        break;
                    }
                    break block190;
                }
                catch (NoWhenBranchMatchedException v112) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)v112, (long)4339531100779522782L, (long)var2_2);
                }
            }
            AutoCrystal.L.T(1.0f);
        }
        AutoCrystal.V.O(var88_60, (char)var64_44, var65_45, (short)var66_46, var91_66, var93_67, var94_68);
        return Unit.INSTANCE;
    }

    private static final boolean d(Box box, Entity entity) {
        boolean bl2;
        block11: {
            block9: {
                CallSite callSite;
                long l10;
                block10: {
                    Entity entity2;
                    block8: {
                        l10 = CrystalDamageCalc ^ 0x65F5415B572AL;
                        callSite = su.catlean.ReflectionInterop.a("A", (long)295515830239696746L, (long)l10);
                        try {
                            entity2 = entity;
                            if (callSite != false) break block8;
                            if (entity2 == null) break block9;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)331017930998616703L, (long)l10);
                        }
                        entity2 = entity;
                    }
                    try {
                        try {
                            bl2 = entity2.getBoundingBox().intersects(box);
                            if (callSite != false) break block10;
                            if (!bl2) break block9;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)331017930998616703L, (long)l10);
                        }
                        bl2 = entity instanceof EndCrystalEntity;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)331017930998616703L, (long)l10);
                    }
                }
                try {
                    if (callSite != false) break block11;
                    if (!bl2) break block9;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw su.catlean.ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)331017930998616703L, (long)l10);
                }
                bl2 = true;
                break block11;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean p(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    static {
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                AutoCrystal.ab = KeyCombiner.a(-6413313241842781077L, 7799405258589465122L, MethodHandles.lookup().lookupClass()).a(273572278604403L);
                                EnumHolder135 = var31 = AutoCrystal.ab ^ 77614466131413L;
                                var33Fixall = EnumHolder135 ^ 26030117628760L;
                                Proxy = EnumHolder135 ^ 104272193734283L;
                                var35_2 = (int)(Proxy >>> 48);
                                var36_3 = (int)(Proxy << 16 >>> 32);
                                var37_4 = (int)(Proxy << 48 >>> 48);
                                var38_5 = EnumHolder135 ^ 60833957794681L;
                                ShaderManager = EnumHolder135 ^ 59485830255646L;
                                var40_6 = ShaderManager >>> 16;
                                var42_7 = (int)(ShaderManager << 48 >>> 48);
                                Internal36 = EnumHolder135 ^ 102712668035913L;
                                var43_8 = (int)(Internal36 >>> 48);
                                var44_9 = (int)(Internal36 << 16 >>> 48);
                                var45_10 = (int)(Internal36 << 32 >>> 32);
                                ReflectionUtil156 = EnumHolder135 ^ 66991387701151L;
                                var46_11 = (int)(ReflectionUtil156 >>> 32);
                                var47_12 = (int)(ReflectionUtil156 << 32 >>> 48);
                                var48_13 = (int)(ReflectionUtil156 << 48 >>> 48);
                                EnumHolder136 = EnumHolder135 ^ 115760781166249L;
                                var49_14 = EnumHolder136 >>> 16;
                                var51_15 = (int)(EnumHolder136 << 48 >>> 48);
                                var52_16 = EnumHolder135 ^ 109222363550611L;
                                var54_17 = EnumHolder135 ^ 14706547246233L;
                                var56_18 = EnumHolder135 ^ 110877123647881L;
                                var58_19 = EnumHolder135 ^ 21025600731318L;
                                EnumHolder137 = EnumHolder135 ^ 116236546379192L;
                                var60_20 = (int)(EnumHolder137 >>> 32);
                                var61_21 = (int)(EnumHolder137 << 32 >>> 48);
                                var62_22 = (int)(EnumHolder137 << 48 >>> 48);
                                var63_23 = EnumHolder135 ^ 96695048260746L;
                                var65_24 = EnumHolder135 ^ 124921461461180L;
                                var67_25 = EnumHolder135 ^ 48312205159547L;
                                var69_26 = EnumHolder135 ^ 91284220062757L;
                                var71_27 = EnumHolder135 ^ 74420821563215L;
                                var73_28 = EnumHolder135 ^ 112703091231111L;
                                ReflectionUtil157 = EnumHolder135 ^ 52855138838613L;
                                var75_29 = (int)(ReflectionUtil157 >>> 32);
                                var76_30 = (int)(ReflectionUtil157 << 32 >>> 48);
                                var77_31 = (int)(ReflectionUtil157 << 48 >>> 48);
                                RenderUtil08 = EnumHolder135 ^ 1168380804155L;
                                var78_32 = (int)(RenderUtil08 >>> 32);
                                var79_33 = (int)(RenderUtil08 << 32 >>> 48);
                                var80_34 = (int)(RenderUtil08 << 48 >>> 48);
                                ItemUtil10 = EnumHolder135 ^ 38979700837797L;
                                var81_35 = (int)(ItemUtil10 >>> 32);
                                var82_36 = (int)(ItemUtil10 << 32 >>> 56);
                                var83_37 = (int)(ItemUtil10 << 40 >>> 40);
                                AutoCrystal.ib = new HashMap<K, V>(13);
                                su.catlean.ReflectionInterop.a("A", null, (long)-5272427324075865726L, (long)var31);
                                var22_38 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                v10 = SecretKeyFactory.getInstance("DES");
                                v11 = new byte[8];
                                v12 = v11;
                                v11[0] = (byte)(var31 >>> 56);
                                for (var23_39 = 1; var23_39 < 8; ++var23_39) {
                                    v12 = v12;
                                    v12[var23_39] = (byte)(var31 << var23_39 * 8 >>> 56);
                                }
                                var22_38.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                                var29_40 = new String[261];
                                var27_41 = 0;
                                var26_42 = "p\u00f8\u00e3V\u0019\u00860\u00baE\u00c1V\u00bd\u00fd&\u0084R\u00f2U=\u00fe\u00e0s\u008f\u00bb\u00a8\u009dd\u001c\u008c\u0091R=\u00a8\u0097Eq\r\u00db\u00bbS\u0010\u00a1CE\u00b4[\u0016\u00cc\u00df\u009a\u007f\u0088T-\u00b7\u00d4\u00c90\u0090\u00d5\u0001\u00a7\f\u00bd\u00c9\u00a6U)\u0084S\u00c04|\u0000\u00da\u0092\u00ec\u00d8p\u0096\u00f0\u00c7y;\u00f6\u00fe\u00ba\nq\u00b5\u00ed\u007f\t\u00eb\u0083\u00b8\u00dc\u00d3\u00b7\u0090v\u00013\u0016RS(W\u0084\u00f97\u00e8!\u00f6\u00b7[\u0084\u0097\u00d5t\u00e0\u00e7G8\u00ceDU3B\u00f4,+\u00c6zG\u001d#U\u00c9\u00f7A\u00a9\u00ed[\u00c5\u00f3\u00db(\u0080YI*nR\u0093\u0005\u00d9\nGX\u00e9WCR\u0019L\u00f3\u0091\u0082V\u0084n\u00fa\u00f9O\u0000\u001d\u0010g\fc\u00efM^\u00c4B\u00e5y(r<\u00aa\u00fd)\u001a\u0010\u00e3E\u00ec\u0097b\u00d0\u00863\u008cO;\u00c1\u00da\u0004\u00a2\u009d\u00f8K\u008e\u00e7.\u00ec\u00b8>&\u00ca\u0095`\u00ef\u0089\u00c9\u00d5h\u0018\n\u00bd\u0004\u00a1y\u000f@U/z\u0087\u0091\u0086L\u00de\u00f6\u0012\u00fe\u00bbtP\u00ce\u00a5g(p\u00de\u00dfp\u008d\u00c3x\u00bc\u00ab\u00a5\u00a8\u00d2\u00c0\u00c7\u00a5\u00cdc4\u008a\u0093\u0001@\u008a\u00ca1\u008c\u0085\u00d5\u00dc\u00d2j\tU[R\u00c3\u00975\u00e6N(\u008b\u0084Tt\u0081\u0004\u00a2H\u0017\u00fdY''\u00e8\u00e9\u00abWqUHj^\\?\u0014\u00cd<\u0090$\u00ce\u00c6\u0016\u009a\u001b|=\u00e6\u0093\u008dC % \u00bd\u008eNK\u008d\u0085j\u00f6\u000fT\u0099a4\u00c4\u001f\u001c\u00ed\u0013o\r2\u0014\u0099!\u0085\u00df$\u00bd\u00e7\u009a\u0010\u00aa\u0007\u000e\u0007Ov\u009f\u00edM\u00b6V \u009b\u0082z\u00c8 WatermarkWidget;7 ~\u0016\u00cda\u0010\u00d2M\u00b8\u00d1*\u0087\u00f5\u00c2h\u00d1D\u00c7\u00af,0\u00bf\u00a2\u00f8\u00d9\u008d\u0080)\u0095(<%\u00fa?\u00e984\obfMemberA\u00bb\u0086\u00f0\u00a1@\u00f8)\u0084(\u001c\u00db\u00ff\u008e\u00e3\u00b4\u00ed\u00f34\u0014\"\u00ee\u00e0\u00bd\u00cc\u001f\u008b_\u00c7\u00famL \u001b'e1=\u00a3<\u0001\n\u0002=\u0084\u00b1\u00cc\u008d\u00bcX\u00be\u00b7\u0006&l\u00cb\u0098\u00a1r/A\u00b2\u0090\u00b8\u009d C\u00cc?O!\u00e8~Z\u00b3mV\u00eexN4j\u00f9Y\u0094\u00af]\u007f\u0003\u0098\n+\u00d2\u0081i\u00e1\u00ef2\u0010\u00fcE\u00e9\u00bd\u008f\u0082\u0090p\u009b\u00a7\u00a4\u009b\u0082\u0091\u00bal(\u001f\u0007\u0012\u00c9\u00f6F\u00c8\u009e\u00bb\u0087\u008c(\u00ce\u00b8\u0088\u00158\u00b2\u00bb\u00ed\u0083T\u00ef=\u0083G\u00f1\MiddleClick\u00b3\u00e5\u00ecT=9^\u001e)\u00e2\u00f1(\u00b1{\u0011\f\u0083\u00c2\u0015.a\u00a9\u00ab\u0090\u0082\u00cb\u00e2\u00a5U\u00dc\u0002\u00c0&{%\u00c8?VG\u0019;\u00faX\u001b\u0014MaC\u00a4;\u00bd[(/\u00fdE\u008ait6\u0085X\u0001\u0082\u008eD\u00dd\u00ec\u00f2\u0085\u0013\u0088~\u00f5<\u00a8t<\u00a5a#\u00d8\u008c\u00f7\u00c9N;\u00abZ\u001e\u001d\u0016O\u0010\u009cj\u00dd\u00de\u00d9\u0081]\u00e9\f\u00cf \u00ca\u00f9%N\u00d4 \n\u00e9\u00bc_\u00d6|\u009aH\u00dc\u0085NI\u0012$\u00fa\u00ec\u008e\u009c\u00cf7\u00d7\u000b\u00d1k}-\u008b\\\u0004\u00d9Y\u0090 0\u00ce\u0082\u00b7\u009b\u0018\u0007\u009f\u0007<},N\u00ce\u00c6\u0085\u00b7\u00df=\u00e3[\u00fd\u00be\u00f9\u0092\u0097\u00cb\u00f1\u008e\u0003d\u00a8 \u00ec\u0001+A\u00c4W\u00e2\u00c2\u00ea(\u0016\u00acJ\u0003\u00a8\u00d9\u00de\u00cf\u00e93BcLe\u00c9\u001d\u009e\u00ec\nryH\u0018\u00e3#&\u00dc\u00a93\u0094\u00e4KB\u00b3\u00e6\u00e8ZH\u0016\u00c6s6:\u0088\u00d9\u00f2\u0007(\u00b1\u00e2\u00f5\u0082\u0084-\u0080\u00c1\u00c8\u00a9X\u00f9\u00b2V\u00eavi\u00f9Z\u00dd\u00f1fS\u00a9\u00c8\u0090\u00e7\u00fa\u0096e\u001e\u001e\u00e0\u0092\u001d\u0090p\u00b8\u00afg MMN\u00d0r\ff\u0012\u008d^V\u0099\u00cf\u001b-}\u00f0\u009c?\u00c0\u00f7\u0092}S;\u00bf\u00c2\u00c8t\u0098\u0080c \u00fd\u00f6\u001b|\u00c0\"\u00bc\u0092\u00bf\u00c2B\u009d/\u00bf\u00f3\u00ba\u00c6\u00c3\u00d4\t\u001c\u00f9M\u00c6\u009d\u000f\u009d\u00ee2\u001c(\u00b1(xF\u00c7@\u00f1\u00d1\u00bdp\rY\u00b4\u00d8\u0000J?KI~\u0019\u00bf5\u00ea\u001cr\u0092\u00cdP=_)\u0097*?K\u00e6o\u0089\u00ff=\u0095 -r\u00cd\u00c9ob\u0089*Q\u00b4\u00ad8\u008d45\u00b6\u00f4v\u00d1\u00b6\t\u0013\u00e89\u007f.p\u00a7JT\u009a\u0098\u0018e\u0011\u00edp\u00b0D\u001f/\u00aa\u00d9\u00e8\u00e9,\u0001\u001a\u00ffe\u0013\u00d4\u0087\u0019T\u0080\u00ea\u0018\u00a1\u0012\u00074d)u\u0093f5E\u00dch\u00dc\u0011<\u000f\u00a2`\u0092\u0082\u0087\u00d3\u009d(\u00db\u00e3\u00c6\u000e'l\u00ac\u001c*\u00cc\u00c2\u00d8\u00fae\u00dc\u00c6\u00af\u00b6\u008a@m#\u00c2{\u0096\u009f\u0083\u0084\u00d2p\u00949\u009e\u0000Y\u00e0\u00a1\u00d2E\u00d9\u0010\u00168> \u00e7\u00ab\u0019Y\u0093\u00e5\u00e1\u00ba\u00ca\u00ec1\u00bb(\u00e6\u008d\u00c8v\u001e\u00ae\u00ce\u00a5\r*\u00f4j\u00cbW\u00a2\u00d3\u0016\u00a0W\u0091\u0006=|;\u008ev\u009a\u00e03\u00a1\u00b8q9\u00fe\u00a2w\u000e\t\u0091\u00be(\u00f6\u00ca(v\u00d3\u00f3\u00c6\u00b6\u00c7\u0002\u00e9\u00c9\u0017\u0003%\u0096\u001d\u00ceL\u00e4sETZ \u00cd_\u00ff\u00bd\u00ec\u0092\u0093\u00a7\u0001nm\u0086\u00fa)\u00fd \u0098M\u00cd\u00d5\u0088L\u0004\u0000n9\u00fe\u00fe\u0080\u00b2$\u0089\u00fc\u00dai2\u00f9BE\u00fa\u00aa\u00e7q\u0084!\u00d1}s0a\u00a7 WatermarkWidget\u0016S\u0006\u000b\u0013,\u00b9\u00d3\u00e4\u0011\u00fc_\u008aN\u0016\u00d7\u00f1Da\u0088I8\u00bc\u00f5\u00ad\u008b\u009c\u00ba\b\u00ba<~X\u0089\u0007e[8\u00ec\u00d4\u00e4;jo <\u00b24:\u0006\u00a191\u00f9\u00a0D\u00c8*\u00bc\u0003\u00cf*\"\u009bM\u00d0\u00ac&\u0001\u00bfJ\u00e1\u00d8\u00db\u00f85\u0001(\u00c3\u008e\u00e6\u0093\u0084\u00df\u009b\u00f9I\u0087\u00dd\u00d5~\u00f6*\u001e\u008dv\u0092\u008f\u00c2j\u00e7\u0016\u00dfrD5C\u0005\u00ff\u00ces\u001fF?\u00cc\u0007`B \u009b\u00f8jn\u00d6\u00f3{.\u0006\u00ad>\u00ed\u001f\u00b7\u0015\u00c0\u001d~\u00fd\u0006\u00fbS\u008b{X^\u00f37\u00d1\t\u00c4\u00e4 S3Ly\u0000fch@\u00bfE\u00b3y\u00cb\u00e6\u00e5\u001aq\u00d9\u00f2}\u0003N\u0007\b\u00bb[\u00e9\u00cd*\u009b\u001a\u0010q\u00e9\u00a1\u0096sZ\u00bb\u008e\u00d7\u00d2H\u00d7\u0096\u0090\f7\u0018\u0004\u00ad\u00e7\u0013g\u00aff\u0093M\u00eb\u00f6?\u00b8<\u0003[\u00b7\u00aan\u00d3\u00b6Dw\u0099(-`\u001eU\u009a\u0010\u00f5\u00be\u00fd\u00f1\u00a1\u0002\u00bcS\u00eb\u008d?\u00f3H\u00eaE!\u00a1\u0010\u0089\u00e0MU\u00e6c\\,\u0096\u00cd\u0097o\u000b\u0016\u00d9T8\u0093J3\u00e0a\u0016c\u00fa\u00fa\u008d\u00c5\u0083q\u00b7\u0017^,0~\u00c7j\u00cf%\u008aE\u00c1\u00e4\u00e6\u00e3]AHX\u00bfV\u00ecY\u00c6\bt^\u00b1\u00dbi0\u0093\u00b7\u0001\u00df\u00bc\u00d5>\u00ae\u00eb\u00a2\u00d7\u0018m\u00e5s\u00ff4\u00027&\u00bfQ\u00ac\u009a\u00a6\u008e\u00b5\u0016\u00b3p\u00d5\u00a17zFb \u00d1\u00ca\u00da\u00cf\u00cf\u008b\u000f\u0082\u00cd\u00e8\u00e9\u00a4\u0095p\u0088;\u00f0\u00c2\u0007sr-}\u0080\u00f3\u0013+\u007f\u00adnE\u00ed(\u0002\u00detwq\u00fc\u001b\u00ad\u001e`\u00c5\u0006\u00fe\u00c0\u00c3\u00d2(\u0082\u0081\u0000\u00a8\t\u00d8x\u00e6\u00f5@\u00b2\u00ed\u00f3\u001f\u00e0\u00d2\u00edDO.\u00b6\u00de\u00ff\u0018\u00b0\\\u00a6RI7\u0012j\u001c\u0014\u0019r\u00a0\u0017=\u0080'4\u00d2Qi\u00e3\u00be\u008b8n:\u00b3\u0003\u009b\u0091\u00a17\u00d0_(k\u00ca\u00e4\u00a1\u00fa\u00e6\u001c(\u00ddj\u00b5\u00b5\u00cdo\u00fd\u0014\u0012\u0084\u00e9P\u0013X\u00e1\u0087\u00f8\u009f\u0089G\u00a2\u009fr\u00da\u00a7\u00f4b\u0090\u00b0\u000b\u00b0\u008eD\u0091\u0016\u00c4\u009c \u00a6:]\u0091\u0006\u00d9d\u009eA[\u00c7\u00e3i\u0089\u0091P?6N\u009e\u0014'R>\u000bh\u0005\r\u001f\u008d<\u00c60X\u00b5\u00cd\u00ef%\u00d1\u00e0\u00af\u0015=r\u00a8>\\uO\u00a0\u00c5\u00c8\u00f3\u008b7V\u00b3}{\u0098?\u0095\u00dcz7\u00aa\u00c3\u0002\u00af\u00fd*\u00f2\u0004i'\u00c3h%T.M [g2\u00d3\u0016\u00c6\u00b6L\"\u00a7w\u00cb$\u0081\u0004J-\u00f8P\u00be\u0010\"G\u009a5OoH\u00e8+-\u0005(\u008b$E\u00d4\u00c0\u00cb\u009b\u00c1\u0085\u00a2\u00e1\u00ad\u00c3{\u0088\u009f\u00e4\u00a6\u00dck9a\u0087J\u00fd\u00fb\u00db\u00d6\u00c5\u009f\u00dc\u00d7\u0017\u0002e{\u00ea3N$8\u009f\u00fe\u00f0\u00f6\u0092\r5+\u00c5W\u0091\u00ed\u00a5\u00c1\u00c7\u00b0\u00f5\u009d\u00e0c%(\u009c\b\u001c+_D\u00a5\u0007z#\u0012\u00aalXL\u000eB1T;\u00c2|\u00f1\u00b0\u00e4\u0095\u00e1\u00e7\u0085\u0016P\u00d2q\u00bf(&z9aK\u0018H\u00ef\u00bb\u0082L\u0099\u00cbFwv\u0082\u0089\u00c3U\u00f6[\u009c\u000ebm\u00ba&\u008bN.\u001b\u00de\u001dy~\u00ea\u00e4\u009eW `\u00e1TR\u00894\u0088\u00af\u0094\u00a3\u00f1b\u00f7A\u009e\u008aX~=\u00e3|\u00da*\u001b\u00a4\u00eb/\u00af\u00eaR~\u00d7 \u00af\u0080H\u0004\u00c1}\u0012\u001f\u00dcSy\u00cb\u00d2S\u00ce\u00de\u00ed\u00e7\r=v\u00d5/\u0093m\u00f9\u00aaa\u008bR9\u00fe\u0018Q\u0006\u0013s\u00c99\u00e8Tr\u008d\u00b4=\u00e4\u00ef\u0082;(!\u00fb\u00d07\u0004\u0099\u0084 [\u00f1\u0000\u00dfY\u00b6x\u00cb\u0090\u00bb%\u00e9\u00ff%\u00a4\u001du\u00cc\u00e6\u00bc,\u00e9\u0086\r\u0081\u00d4\u0092\u0094\u00e4\u00077i \u0014\n\u00ab\u0016\u00b78\u0096\u00af%\u00be*\u00f7GT\u00d16l\u00ea\u00d0\u00be\u009bv\u0082\u009f\u00ca&\u00d4\u0093k\u00ae\u00b3\u001c\u0010<l\u0099UI\u009cMf^6\u00aa\"\u0082\u00e8\u00c4\u0090 \u00b0\u00bf\u00baI\u00d6\u0088\u00e5\u008f/\u00e8\u00c5\u009d-XZ\u00df\u0019\u008a\u00a3\u0001\u00b7g\u00b5$(\u00d5i-\u0015\u0013>\u0083 \u00b1\u000et\u00f1\u00b3)f\u00b4\u00a1\u00cf:d\u00ef\u0001\u001e\u0082\u009f\u00adY\\\u00cb.L\u00fa\u001d\u00d0\u00cb\u00dd\u001el\u009d\u0085\u0018Y\u0003\u0092|~\u00e3F\u0091\u00c0\u00d9n\"\u00f0\u00a1a\u00bf\u00a2/\u008e\u00e2\u007ff\u00fd/\u0010\u00ee\u00dc\u00a7C\u008c\u00c2_[\r\u00dfm\u00ce\u0083\u0080U\u0086(\u00e2\u00bd\u0099f|\u0013$\u008a\u0097z\u00bc9\f\u0013\u00f3\u008b0\u00ae\u00d4\u00d8\u00d6 \u00ed\u00f1\u0096\u00ee2\u0095\u0089D\u0002J\u008a\u00cad\u00ef\u000b\u000b\u0085\u008d\u0018X\u0099[C6\u0013\u00af\u0012-\u00d8\u0094\u008dA\u009fg\u0003bj\u00f1\u00e9\u00b9\u00fd!\u00cb8\u00f6\u00c3\u00e6\u001fe\u00db+H\u0092 \u00a7\u0013E\u0007\u00c2r\u0097\u00a9>\u00ea\u00d9x\u0017&\u00cd\u00a3\u00f4S\u00c9\u0012\u00f0\u001fp\u00e9\u00ce^\u0006\u00b0\u00ed\u00cf;\b\u00c0\u00ad\u00c3_\u00fa\u0091\u00bbC'\u008d\u00a1\u00f9\u00d5[ \u00f5\u00a6\u00c0\u00b6_a\u000eL\u00a1TQ\u00bfv\b\u00d8\u00b8\u00ad\u00b6\u00b4y\u00b5\u00a0*\u00a4\"o\u00ba\u008bY\u00b9]\u00f4\u0018\u00b7\u00a5\u00cb-\u00ec\u00b9\"\u00a2\u0000H\u00e8\u00ad\u00be\u00f3*\u0015rKk\u00f5'\r\u00e5s\u0018?]1d\u0081:]U\u00f7X\t\u00c15:\u000e\u00daY\u00a4\u00b0kD%\u0096y\u0018\u009f\u00ec\u00a9\u00b7\u00f0\u00f4\u0013k\u001d\u00f5\u0092|\u00e4\u0089H_5\u0096t\u00df\u0000\u00adK\u00c2 \u00bfN\u008e%z\u0080\u0014Q\u00e7|\u0086\u0004\u00a9\u00c1\u00e7\u00a5\u00c9\u001ar\u0000\u00bc\u00c7c\u00b5\u00b6\u00f5\u0006\u00e9\u0018\u00e4\u00e5\u00a7 \u00cb/Wh\u0082\u0002T\u0083\u00cc\u00ecA\u00cd\u00f0\u00cd\u00ebd\u0004\u00efz-F\u00f1\u00d0\u00d9-WatermarkWidget\u00d9\u0001\u000b\u0010P\b XP\u0001\u0015\u00e1]M^\u001a][U\u00b0\u00f6\u00e4s\u00dfJ~0\u00b6\u009a^bZ\u00e1=-\u00907\u009f\u00ce(r\u00b5\u00d0\u001dB\u0093!iWY'\u00f7\u00c1J\u00ec\u00ba\u00c7\u00daH1\u0014\u00b5\u0010\u00a2\u00da\u00dd1A\u00e5\u00ae\u00e9\u0088\u00ed\u0083\u001b\u00d1\u001b\u00e3\u00137(\u00d8[W!\u001fhv\u00bd\u00e9 \u00deE\u001fL+\u0006G\u00ed\u00abk\u00ecC#\u00aa@j\u008a\u0099\u000eG\u009b3\u0004\u008dV\u0015\u00de\u001fQ\u0085 B\u0087ao\u0013[\u001e\u007f\u0085gh\u0015\u0095\u00a3\u00bc\u00f7C=\u00da\u00e1A\u00fb\u00ae\u008cf\u00bf\u00e1VO\u00ae\u00dfn\u0018\u00a0\u00af\u009dP\u0097\u00b3JIc\u00ee\u0017q\u00b0\u0005]4\u00abc\u00a9\u00a7\u00da\u0081~*\u0018\u00ee\u00c9\u008fk\u00f2q\f\u001c\u0016\u00b2\u00b0\u00d2\u001d>\u00bf\u000fu\u0088\u00c3\u00d5\u00d7c\u00ac\u00d0 \u00fa*\u0004CR\u00bcN\u00ab\u00e9O\u0088\u00bf\u001fE\u0086<\u00d6o\u00cf1\u0086RD)\u008f\u0092\u0089U\u00df>\u0081\u00c4@,l\u00e6Np\u0002\u00a7\u00be\u00f0\u0011`-\u00c1\u00dc\u00ab{\n*\u00c3\u009c[\u00ce\u00e0;4\u00c4\u0086\u00baX\u00bd\u00ba\u00e8Ha@o\u00818\u00c1m\u0010#\u00dbc\u00be\u00d1\u009d{\u00d80\u009b\u00c6\u0090\u00de\u0097\u00e8\u00f6\u000f4:'\u000b\u00b6[0eV\u001d\u00a4\u008flq\u00c4\u00dd\u0099\u00fc\u0017\u0019r'J\u009d\u00ff\u008cg\u00f8{\u00fapE\u00ec\u008d\u0012]MP\u00eene\u0011\u0017\u0097\u00c1bE\u00cc\u0091dQ\u00ef~Gv(\u00e3\u0003t\u0092/o\u00f3\u0001\u00ebc\u0006\u00c0\u0001g\u0017)\u00d2\u000b\u00c3\u001d\u00fc\u00caW\u00b53\u00bd9Xy\u00a9\u00d1\u0096\u009d\u0014\u009e'f\u00e5=@(\u00dd\u00f7\u009a]R\u00e2\u00f2z\u00den\u0003I\u008f*\u0006\u008b\u0015qf\u00daC\u001e\u00e9\u00de\u00d3\u00b2\u0087;\u00e7\u0002\u00b4<\"#b\u008e{6\u00d2+ \u00dc\t\u00c0\u0019E_5\u00dc\u009e|7\u0011gq_\u00e4I\u0006\u009b\u00e0h\u009b:\u00979W\u00e0q*\u00c0\u00cb{ \u0011\u00fe\u00a2\u00c4\u0091\u00f3\u00f0\u00b9\u0000W\u0088\u0091a\u0001f\u00d4\u0090\u0013DK\u00eb\u0094\u00b6&\u00b6\u00d5!j1\u00eah\u00aa \u0015\u00d1\u0098\u00d5\r\u00cf\u00b9\u00dac\u001a\u0018\u0098\u00a0\u001a\u0002\u00d9$nC\u00d1m\u008a\u00b5\u00ec\u008e\u00dc\u00c6\u00b9\u00e7\u00be\u00f2|(\u00a2[\u00cc\u00e3h+\u00f8~PV\u00f1\u00b2\t\u00f0\u00ca\u00a5\u0005a\u00d5oc\u009d,\u0014,\u008f\u00a0\u00dd?y\u0090\u00e1\u00ed\f\u0089\u00aa\u0004\u00db\u000f\u00f8\u0010@\u009d\u00a6~C\u00c3,C\u00cdY\u009fx,\u00ee\u00e0v\u0018\u00b0\\\u008a\u00ac\u00e5_^\u00fa@\u00b6\u00bbz\u00eb\u00d5\u0080\u0002\u00fc\u0087I\u0012\u0001\u0011\u008d\u00a5(\u00a5\u009b^i\u00c1\u00fe\u00b1\u009a#\u00f3\u00c9zh\u00d4\u00be\u00ca\u00f8d\u00f8\u0091\u00b3i\t\u00df\u00a5\u0084M[s\u0084\"v\u00a8j\u0011\u00dbN\u0087\u00d6\u00d6 \u00dc\u00e7-\u00a9\u001e\u00bf\u00f8\u00c1\u001f$^\u0010\u00a7f~\u00ba\u008e{]^\u00bb9\u0018\u00fa\u0000\u001b\u00d9\u0018\u00b7?F\u00fd \u00a9R\u00a8\u00cd!\u00eb\u00f6\u008a\u00d0\u008c\u00d5N\u00e5\u00e8\u001e\u0010.m\u0080*\u00c4\u000e\u00e1\u00d31a\u00e9\u0019\u00dc \u0002\u00fc wOI\u00d7\u0093\u00a8\u00d3z\u00e9\u00bb\u0089\u0012T\u001fj\u0006\u001b\u00a7\u0015\u00c5\u00b1+\u00a6@\u0019\u001fs#\u009fQz\u001b 6k\u00ac\u001c\b\u00f9e<\u00c3\u00aa:\u00car\u0091\u00deP\u00b3\u00a1\u0096\u0013\u00b0\u0000U\u00ea\u00ae\u001c\u001fe\u00c5i\u00e6a \u00da\u00d5\u0018,.(x6>\u0081Z\u0014\u00a0\u00d9@\u00a1J\u00b8\u00ed\u0087\u00b5#\u0011\f<\u00a4\u00b9Dn\u008b\u001fp8\u00fb\u009b\u00fe\u00a0\u00b7\u0089)\u00dc\b\u0016.\u00ff\u008b\u00f4\u0006\u00dc\u0088k\u0081\u00ba\u0000\u00cb\u00856\u00ab\u00f8\u00b1\b\u00899p\u00da.\u00cdB\u0015o%\u0099\u001eu\u00ac\u001b\u001e\u007f11\u009fH 3 \u00b0\u00ea@\u00d5(\u00bc\u0018<\r\u0018\u00eb\u00da\u008e\u0019\u00f5\u00fc\u0095\u00e8\u00a0\u00ac\u00ef\u00e4\u00fd@k\u00a7\u0002M\u0016\u00f3;\u00c0\u00c5\u00e7\u00f2\u0089\u0000\u0011\u0011X\u0014\u000b\u00db\u009f\u00a4\u0010\u00f4\u001a\u00a7\u00e5\u00adi\u00e4\u00f6\u00a0\u0085\u00cfX\u00c9\u00ef\u0092\u00be\u0018T\u00e9\u00d65\u008e\u00fb\u00b7\u007f\u00b9\u0016\u00e5\u008a\u00b7\u00a3+\u0086o=?\u00da}<\u00e3_ C\u00b4 6\u00fa*WatermarkWidget\u00f9\u00a1\u00cc\u00f4\u00b2#\u00c9\u0014\u001eA\u0097\u00b46|\u0016\u0095\u00b1\u00f2\u00f1\r\u00a5)\u00bf\u00ec\u0018(\u008c~\u001d\u008c\u00f8\u00bf2\u00e84\u00f2\u00db<\u0015\u00b4t>\u0000\u0085o~iL\u0006-\u00edd\u0014\u00f3\u0002\u00b8A\u009bS\b\u0085\u0002\u0090v\u00d3\u00db\u0010\u00df<S\u0091?\u00a4C\u0098\u00dc\u00d4\u008d\u00c2qZL\u00ca\u0010\u00d6\u00c1\u00d1\u00e3\u00b9;\u0019\u00c8k\u000bx\u00b6\u0090R\u00a5m\u0010[\u00f1eB-\u0019f\u00dc6\u00f0\u00e9\u00f5\u001b\u000e\u001a\u0099 a\u00bb\u00a9\u00c6\u00c8\u0010\u000f\u00ba\u00c0b\u00b8\u00fa\u000fmR\u0015)\u00cd\u00b3N\u0097M\u00ff\u00ba\u00ae\u00a4\u008b\u00a8\u00c13%N87^~\u00e1\u008ba1BSh\u00bf\u001d\u00a9}\u0099\u00c6\u0083(\u0014\u00ca\u0001X\u00ff:\u00fa\u00f8\u00e0\f2\u00e1 \"\u0082\u00bc\u00e3\u00e1\u00c3L\u00cb\u0011\u00ac<\u00ba\u0090\u00fd\u000f\u0089Q\\\u008c\u0014\u00b5\u0007\u007f\u009f\u00cc0N\u00c1F\u0084Cd\u0010\u0010\u00b0\u008d\u00f4\u0005V\u008c\u0094\u00fbv\u00ce2y\u00bd\u00a0ax\u00d0,\u0082\u00a0\u00f9\u0091n\u00f2\u0010lsA\u00eeK\u00bfq\u0003!K\u0099^A\u0001/(\u00d7\u0019 \u00e5s\u0083\u00c4\u00e9%bZ\u0017\u00fe\u0093U\u00fc\u00eb\u0011\u00f7\u0090~\u00e7\u0090\u009a7\u00adUP|\u00e1\u00ed\u0081\u00de\u00cc|\u00fc\u001c\u00ef\u0003\u0001 !g\u00fa\u00e4\u00b8m\u00ea\u00c0\u0001\u0094x\u00c7\u00bd\u0006\u0006\u00fd\u00a4vz\u0018\u00f5\u00b9_[\u00c4Vt\u00e4\u00bdl\u00f7\u0096(\u00d1%4;a\u0017\u00b8IG\u0010\u00b3\u00f6\u0016\u0087\\\u00b8\u0011\fp\u00f2\u00eb\u00fd\u00b9\u0017n\u00ba\u008a1&y\u00dd\u0084wOss\u00bd\u001d\u008d\u0089 \u0012S\u00f2\u00cc\u00a1;N\u00ff\u00cb\u00abl\u000f\u00f7\u00d7@l\u000f-\u0087\u00b7\u000e\u00ec\u00e2\u00d9\u008e4F\u00a8\u00f2\u00f8\u0006\u0006 \u0004\\6\u00c5\u00f2\u0015Q3\u00bfe\u000b!\u00159\u008cA{\u00a3;lF\u00e6\u00da\u009df\u00f4o-\u00be\u00f3r) L\u0002\u0006\u00fb#\u0095\u00c5\u008af\u00ef[<\u00a4\u00b6J\u00a9\u00feC.\u00df\u0090\u0087\u00b2\u00b2\u00a5\u0010\u0080Jf\u0096g\u0014 s\u00c8ohr\u0011.p<\u00cdGN\u00cb:\u00b81\u00f8\u00d5YDF\u0017n)CH]dt\u0015\u001f\u0091(\u00ee\u00dde:\u00b3~\u00c6\u00d3\u008a(M\u00d1\u0086b\u0005\u00ea\u0001\u00d0\u00e31\u00e8\u00f1\u00bcC\u00d5\u00f6\u0007\u009a\u009a\u0095\u00b85\u00dbC,~8\u00e1\u001fz0\u0004c\u00d40\u00dey\u00d5\u00faP\u00b2+X_\u009c\u00fa\u00b9\u0086\u00a7\u00b3w?\u00c2\u008f}\u001a\u00b4z\u00bf\u00af\u00010C\u00e3L+\u0090R\u00868\u00fb\u00dc\u00e8p\u00e4\u000bXo\u00e5\u0010\u00f4\u008b4P\u00cc\u00c9\u00e1S\u00f8\u00f8\u00ec\u00ec\u00ffo\u00c07(9\u0089\u0018\u007f\u00b5\u00c0D\u0010\u009cm\u00ac\u00c8RQ\u00e08\u0084t>\u00e0`\u0013\u00c1F\u00adN\"1\u00f1\u00a9\u00d5U\u0097m-\u001f\u00b6\u00d2\u0012\u00a0($H\u0000\u001f\u00f5\u00e5\u00e1\u00c0\u00d3\u0013\u00b3\u0084\u0098\u0007\u00e3\rN\u0003\\\u0084M\u009e'\u0002\u000b\u009d\u00fd\u00a1\u00da\u00c7\u009e%\u00ec`\u00cb\u00a8\u00a4Mn\u00a8(\u0017\u0004\u0006~\u00ce\u00bd%\u00f9\u0004\u00dd\u00ce<#\u009b\u0002S\u00c3\u00e1\u000e[I\u00c6\u000f$\u00c0*w\u00de\u00a2{\u0003\u00cfx\f\u00b4=%%DW |\u0097\u00cdx\r\u00a8\u0003d\u00ef\u0088\u009a\u0010\u001a\u00fb(\u0003\u009b2L\u007f\u00fe\u00bb^\u00e4\u0016\u00fc\t\u0007M\u0014\u00c5\u00c4 \u00fd\u00df;\u0088\u00a9\u0016;\u00b4[\u008bS\u008eV\u00fe&)-Xm\u00ee\u00f3\u00f0/X\u00d9\u00cc,\u0000d\u00bd\u00cc\u00a2\u0018C\u0091\u0094Qn\u00d7\u00cf6\u0081{-\u0000\u009c\u009c;\u00cc\u00aa\u0000\u00f1\u00c7\u00d7\u00ab~\u00a2(q{\u00d2\f\u000f\u0097`\u0092\u00f7\u00b9\u00f3\u00e0\u009c\u001fQ\u00ef,~h\u00b7\u0019\u00bc?\u00b1`\u00db\u00e6\u00e4\u00d3\u0014\u001cy|o\u0018(\u00be\u00b3\u000f\u00e9 \u0002}+8\u00ffB\u00b8;\u0098l\u00ea\f3[\u0095,obfMemberA\u0007\u00ac\u0093\u00e4\u00cd\u00a6\u00c5\t\u0014\u00f9\u00874\u00db\u00a3\u0018\f\u0092\u00de\u00ac!\u00ceJ\u00cb\u00d5ZA\u008d\u001c\u00cb\u00a6\u00faw\u00fb\u007f\u00b9\u00a0\u0004\u0098\u0082 \u008a\u0090\u0090dK\u0082C\u00b9\u00e7\u0081\u00d1d\u0019\u00ff\u0001\u00139m\u00db\u00d9\u00c4\u00cd\u00f0\u00ad\u00ad\u00ef5!\u009c\u0093\u00b8/ '\f\u00e7\u00af\u0014\u0018T\u00aa\u0083+\u00f9X\u00b2\u00f4*h\u00bbVl\u00ccr\u00bcV.\u00d2\u0085\u00ab\u00db\u00d2\u00b5c\u00c6 ''\u001e\n\u0095\u00d1P\u0090\u00ab\\\u00e3\u00fb\\\u00fbb\u00a0\u00df\u0017\u0017\u00c2v\u00f8J\u00cd\u00d4$MH\u00ee'\u009fG \u00a5q\u000e\u00dd\u00fcp\u00d7\u00ef\u00ff\\Ry\u00e1+*$\u00d9-\u0005s\u00b5<\u00a8\u00dd\u00de\u00b6\u00b9\u00cc\u00d8\u00c7aH\u0010\u0002\u0093p\u00e6j;\u00ff\u0016\u001a\u00a3?8\u008e;\nV\u0010Gg)\u00fc*\u0001|lH\u00bb\"`\u009a\u00fb\u00ec\u00ab \u00a2:0\u00b8\u00d58\u00d95\u00f1<\u00f2\u001er\u00aaA\u00fc\u00c8\f\u0013\u00dd\u0000\u00b14\u00fb\u00bc\u00fa\u0003\u0002\u00a8-\u009f\u0015\u0010\u009a\u00cf\u00f5\u00a3ip4\\Q-WatermarkWidget\u00c5Ug\\\u00ea \u0098\u0015\u00e1\u008ed,\u0083e\u00ce\u008e\u00f3\u008d\u0084o\u00cev\u00c5\u0006\u0093\u00a0\u0082rR\u0097\u0004O\u00875/\u00fdBM \u0098\u00f0mVe\f\u00cb\u00f0o\u0015\u00ba\u0083\u00edt\u0099\u00a4\u009a\u00f6\u00ae0{|\u0090\u007f\u00fag\u00e0\u00eb\u00ee\u008c\u00acE@\u000f\u0080\u00b1\u00ae&W\u008e\u0098\u007f*!\u0081o\u009asuB\u00d6\u009b\u0012\u00b1Su\u0018\u00f6\u00fbb\u007f|\u00bb\u0017\u00b8\u0096\u00d6\u008b\u0018\u00da\u00c2\u0013\u0005\u00cf\u0094\u009e\u001b\u0085\u00170\u000eQ\u00a7\u00a2\u00a7\u00c9d\u0002\u0001\u00a1\u001cC\f\u00dct\u00f5y(\u00a8\u009d\u00c3\u008b\u009e\u000e\u00ab\u0003\u00b1\u00af\u00a1\u00b8\u0085\u0094*\u00ddP\u00bb\u00b3\u00ec\u00e3k\u008a@\u00cf\u00c7\u00ac\u008a4\u00986f\u00e1P\u000e\u0010W\u00e1=\u0013\u0018\u00da\u00f61\u009a\u009f\u00ebL\t\u00cb\u00d9}\u008ceO\u00ff+DuE\u00dar9\u00b8K 0\u00b2\u0000\u00c9\u00f1+\u0089c\u008e._\u00a7_,\u00d7\u0094\f\u0082\u00f8P&z\u0095uz\u00de7<\u00a4H\u00aa\u00cb(U\u00c5\u00fd|\u00e2\u00c0\u0089 a\u00b1\u00f41|\u00c8W\u0087\u00e9%\u00f4\u009fs\u00a5\u00c8d\u0082\u00cc$c\u0090k\u0012\u0004\u0018[\u00c0\u00cdH\u00f2\u00d1\u00c7(|t}\u00bd\u00aeg\u00e7\u0019\u00bc0\u00c1\u001f`\"x\u0004\u00fdZ \u009c\u0083\u00bdU%\u00f1cx\u0003\u0002:\u000f\u00b3\u00c6\u0006r~\u00c0\u00c5\u00db\u0003 \u00c6\u00e8+. \u000b\u00ed\u00fb\u0002f\u0092\u0015\u0090\u00a4C\u00a4\u00d6\u00b1\f\u00aeO\u00c8\u00e5\u00bb\u00bau4\u0000\u0007\u00b0\u00e2d\u0018yF\u00ff\u00f0\u0084t\u0018\u00f0\u00be\u00e4\u00c1\u00c5\u00bc\u000b\u00bf^}\u0003do\u009e\u00d5\u000fr0u\u00b7|\u00d6\u00c3\u00c2\u009a#\u001f\u0015\u00b5\u00b6Si\u0001\u00a2\u00c1\u001f\u00ab\u00d1\n\u008d1\u00e9\u00deU>/\u0081G6D?\u0086;\u00d4\u00d7\u00d3\u00a7j\u00bb\u00f6\u00a6\"z\u00a89@(\u00c0\u00c1\u00d0\u00e9\u0006\MessageAppend\u0002A\u00c8\u0089\u00e4GX\u000e(\u00ac\u0001\u007f\u00b9\u008c\u009d\u00e8\"\u00c3\u00d5~\u00c4uv\u00c3\u00d4Y\u00bc\u00f9\u00072\u00c2]\u00fc\u0010T\u00af\u00af\u00e1y]\u00f4\u008f\u0096\u00c5\u009f\u00b9\u00e5\u00f9\u0092`(Ox<\u00a9PD\u00ef\u00a0\u0016\u00b7k\u0015\f[\u0004\u00a7\u00df4\u0000\u00bd\u00f9\u0013\u00bd\u00d5\u00b4\u00c9\u00c6\u00d7`\u00b9\u007fE\u0097\u000b\u00839\u00b7\u008c\u0004\u00cc8\u00ba\u00d7\u001d+\u00b0\u000b1\u0084\u001d\u00b3\u001b\u00ebLB2\u0019\u00d5\u0088\u0000\u0096\u00c0*\u00cc\u0098\u00df Y\u00a9Z\u00dez\u0005nN\u0012\u00ce\u000b\u00d2d\f\u00a1\u00c2\u00eev\")|30a\u001cn\u00c1\u00a5\u00ab0(\u00d0B\u00f9\u00ea\u00fb\u0015\u0082\r\u00a3\u0012\u00b6\u00cd3T\u00e7.\u00bb\u0014\u00b9\u009aP=Cl\u000e\u0002\u00c2\u000769\u00a5\u00b6\u00bd{\u008b\u00ef .\u00fe\u001c\u0010\u00ef\u009cv_.\u0086\u009f\u00c9\u00d9\u00f5\u00cdS\u00bf\u0089\u00b2\u000b\u0010\u0015d\u00e7\u0003E\u00e4\u0097?\u0007\u008c\u00b3\u00bc\u00dd\u00c4\u00ce@0n\u00b7\u00abHc\u00e4\u00e8Z\u0097\u009d\u008cH8;h\u000e2\u008b\u0097w%\u0087\\\u00cd5f\u00cbl\u00c8\u008e0\u0015\u00d7\u00e5\u00d2Y\u00066\u00c0\u0002\u00bf\u00fds\u008eB\u0090R\u0017\u0010f\u0092\u000f\u00c1\u00dc\u00f1\u00b7\u00bc\u00a7\u001b\u00e2\u0094\u00c5jv\u00b7(\u00f35{\u00e6\u00e7\u00da\u00ee\u00c34h\u00ec\u0085\u0007\u0016=\u00b0\u001a\u00ae\u0094\u00b8\u0016]U\u00b76rhDJ2\u00d0(uk\u00988f\u00d5\u00aa\u001f(\u00ea\u0093YIj\u00d6\u001c`\u001d\u00a9\u00edoUm\u00ba\u0096\u00a3\u00ca\u008e2jL\u0089;\u00a0\u0086*;ws\u0019\u00b3I\u0087\u00bbu+\u0010\u00c9\u0012\u0018k;\u0017\u00d3\u009b!\u0085\u009f\u009b\u00a8\u00can\u00fev\u00a2Z\u00e4\u00ddi\u00b9\u00f4'\u00a20\u0018 \u0007^\u00b2\u00c0\u00ee\f\u00e6\u00df\u00d0\u009b\u008d\u0011\u00b1\u00c9\u0019O\u0016DU\u001d\u00adX\u00d2({\u008cT?(,\u00e0\u0007\u00fa\u00d2\u008e\u00901N\u00fdy\u00f8W\u0095\fR\u000bB\u0002\u0090\u0016\u00ff\u00f3=\u00b1T AutoSign \u0095\u00db\tS\u00fa8\u00a3\u0016s.9\u009a\u00e6O\u000f\u00a04\u0088U\u0002\u00d3\u00fbq\u001eA|5\u00ad4\u00cd\u00f1\u0000\u00a9\u0098,-p\u00e8\f5\u001e\u00b3I(\u0000R\u00e2j\u000b#p\u00fb\u007f\u00da\u00cdGwf\u0001\u00b0\u00fcB(\u00c3\u00d7cO\u00d6\u000bF\u00c0\u00b4\u009a\u00bcl!\u0010\u001aLV\u009a\u0090`\u001b`\u00db\u00b7\u00a7j;\u00f7\u00cd9\u00f6\u00a3Q\u00d7\u00bb/|\u00dc\u00ff5 S\u00ee\u001d\u00f0\u00c4\u00f7*\u00ed\u00f7\u00d2\u0086\u00dd+\u0082Y\u00c6p\u00ef\u0018\u008b{\u00af\u0014n\u00da\u00dc\u00e7\u00f4\u0084\u00ea\u00d6\u00d5(\u0088\u00c9\u0015B\u00b0>I\u0094C \u001eG+\u00df\u00ef\u00fcWry\b\u00d8l=\u00f3\u00f1\u0088\u00a0\u00fa\u00c8\u0099Y\u00aa\u00af{\u00cfNH\u00d4D\u00d1 \u0093\u00f9\u00fc\u00a9t\u008e\f\u0094\u0083!\u008d0\n\u00f5K\u00e2fAu\u0087\u00e4bD!Rj\u00f8\u008dk\u00e1e\u0001(\n\u009d\u00cf/S\u0014\u00e1\u00ef\u00f1\u00af\n\u00f7\u0007\u0091\\\u00c3\u0005\u00e06\u00d7^\u009b\u00a61\u00a9}v\u00f3\u00f5\u008c\u0004\u00d5\u00ef]\u0094\u0010\u00f1\u0016\u00ee\u00e38\"m\u00e4\u00eeB\u00bc\u0082\u001b\u00deB\u00b3\u0018\u0099\u00d9\u00b1P_T\u00db\n\u00b3\u00f7\u00f3\u00ed\u00c7\u00065\u00fd\u0007\u00a0W\u00e0j^1 \u00ec\u0000\u00ef\u0092\u00dc\u00e8~\b\u00be\u009f}E\u0090\u00c9\u00d8\u001d\u00e5\u0005\u00b2j \u0094\u0017\u00de0\u0099\u00ef+R\u00afm\u001c\u007fw\u00f0N\u00fe\u0002\u00b3t\u00edX\u0003\u00fe\u0001^\u0003\u00c6\u00ec\u00a8\u001b\u00ba@\u0018C8a\u0085\u00f4\u0006T\u008d\u00bf\u00a1a\u00f2\u00bc\u00ccy\u00a2\u00c9r\u009e\u00c9G\u00bf\u00b7\u0001\u0010\u0083\u00cc\u00ce[\u0000\u00af\u00d7\u00ce~\u00d7\u0083\u0091?\u00ef\u0097{ i\u0002X\"~\u00e8w\u00b1\fQ\u00a8\u0017\u00b7br\u00b4t\r\u00e0O5(\u00b8\u00fb\u00d3N~}\u00d3\u00d4p\u00d4\u00180\u00efQ\u00a7\u00ca\u0010\u00d83T\u00c5\u00bd\u00c3\u009cl\u00d3S\u008b\u00dd\u00c6\u0091\u000f\u00e1\u00e0\u009a\u0018y8qvZ\u008a]\u0080:\u00c2h\u00f5\u008a!-\u00d9{\u00d5\u00d3\u00b4^\u00a4S\u00c8(\u009f\u00e0\u00b8\u001d-.\u00cb\u00dcp\u00c3\u00ee\u00d3|h\u00aa`\u00d8D\u001c\u00b4d\u000e_p\u0084\u00c7\u00ca\u00db\u00c6<J\u008ce\u000f\u00c2:\u00c2\u00d8\u00c2\u0086\u0018\u00bd\u00ff\u00b3\t\u000b\u00f57-\u00ab\u00df=\u00bb\u00c2R\u008f\u00c3\u00d1\tH\u0015\u00be\u00a8\u00d5\u00fa \u009a\u00db\u0000,\u0011i\u00e5T\u009c\u000f\u0088Z\u000fP\f\u0018W\u001fR\u00e7O\u009a-+\u0015\u009e\u00fc\u00c9\u0083\u0088\u00b4\u0012 \u00d0A\u00a7\u00ce\u0014\u00dfQ\u000f\u001e04>\u00fe,\u00a2\u00d8kJ\u00a4)\u0011ub\u0095\u000b\u00b3\u000b;\u001b\u00f3\u00eb& \u00d7\u008a\u00fb\u00c8Z\u00c2\u008c\u009c\u00b9]\u0003[\u009a\u00fc\u00d3\u00b2\u00b0b\u00b1\u00b47\u00eaAR\u00e9G\u00be\u009c\u00ec\u00f3U_(\u00cf\f1\u0084l\u00c9n\u00ea\u001b\u00ae\u0011\u00e8i\u00cf\u00fa\u00c6\u00bb\u00b5\u007f\u0003\u0006W\u0003\u00e4\u00cd\u00a2\u009b\u0012S\u00db\u00ad.mzz*}\u00ee\u00be= \u0017\u0082k\u000b^,6\u001e\u00dc\u0096%Bp5\u00f2\u0007\u00e2\u00a6.\u00e1\u00bf$|\u00f6\u00b4\u009b\u001e\u00b4\u007f\u0003\u00d0.([\u0092\u0085\u00d2\u008f\u007f\u00f0\u00cc\u0081&\u00f8\u0010\u0096n\u00a2Y}\u0017\u00c4@=MainhandTotem\u00b2\u00f9\r\"\u0083\u00dcIMO<\u0002\u00d6I\u00f5\u0089:\u00f2\u0018\u00f5jA\u00deI]\u00e4_rG\u00ee\u00e5,&\u00f1\u00a8\u001d\u0018\rm#\u00c2\u00c2\u001d\u0018\u0090U=\u00d6uQe\u0081\u00f5\u00b8*\u00cf\u00f3\u00e3^\u00be\u0088_\u00be\u00c1\n>\u0096\u00ac(\u008f\u00b1\u008b\u0080\u00ce0\u0004\u00c7\u00c16\u0084\u0010\u0014\u001d\u00cb\u00dfY\u00de\u00b7+dN\u00198\u0001\u00b9\n\u00f9>gm\u00b7\u00ddu\u0099\u0086\u0017\u00fa[*0r\u0086\u00ae\u00db\u00fd\u008e\u0097\u00c5\u0098\u000e\u00f5\u00be\u009b\u009c8\u00c2\u0081\u0000O\u00f2\u0084\u00df\u000f\u0005\u008d\u00d2\u00d6\u00ff\u000bkM\u0084\u00b7\u0086{\u00a2\u0088%\u00d77\u00c8i\u00c6\u00dfv\u00a2\u00b7\u0093\u0018\u00b0\u00d3\u00ea\u0087\u0010\b\u00d1A8\u00d3\u00ba\u000f\u0015\u00a4\u00ae`\u00ebC\u0096\u00f5f\u00f6N\u00e3\u0010\u0080\u001e\u008cIM\u007f\u00e4\u00f5\u00a4\u001a\u0089\u00bc9\u0083v\u0014 \u001e\u00ba/\u00cb\u00fe\u0092\u00bf\u00b4\u0092\f8q\u00ed]FTpKj\u00bfh.^k%\n\u00f9B\u00d92\u00cb_(G\u00c4\u00e1lRQt\u00fa\u00ddX\u00bfrzQU\u00ad\u001ec\u0092\u0095\u00d3\u0099l\u009d\u00d9hdQyC\u00cf\u001e\u00e0\u0081C&\u0097\u0087\u00eeF ?\u0085\u008c\u009aw\u00c7\u0004C\b1\u0004\u00c5T2p\u00ebO2k\u00cf.@bL\u008fSk\u00ce\u00a6'-\u00c7(\u00dd\u0014O\u00b4\u009c\u00b9\u00b9\u00b61\u00e8\u00a1\u0013y\u009c\u00ed\u00ad.\u00f9\u00bby\u00f0&\u008cz2X\u001c\u00f1\u00bb6d&\u008a\u00b8J*\u0014\u00e1\fq o\u00ady2\u00cdFV\u00f6R\u00c01\u00e5v\u00ae\u00b7*[B\u001c\u00e7O\u00fa5\u000e7'-\u001e\u00fd\u00f9\u0098\u00bf \u00aa}^\u0010\u0019\u007f\r\u00c6\u009ecS\u00fc=Uj\u0098\u0085\u00abf>\u00d7qo\u00dc\u00a4\u00a1\u00ac^V0\u00c9\u0086\u0018\u00c9ZrLW\u00b3\u00c6\u000fV\u0001\u00a84\u00d29\u00bc%\u0099$\u00b4\u00eam\u00beuZ \u00c9&\u00a5\u00f5S\u00ae\u0016\u00f9\u0085\u00f2\u00d7a\u00ee7\u00000>o\u00da>]\u00ee\u00e5\u00e4:\u0016\u000b|l\u0096b\u00dd \u0087\u00bc\u009c\u00f0W^dpAb2?\\\u00c0Zr-K\u0002\\\u0099\u00c6\u0093\u00d4\u00fd\u00c6}H\u009b\bR\u008d l*\u0005az&\u0099\u00de\u0019(\u0019X\u00ac\u0016\u008c3\u00c2\u00a2\u00c9\u00d9\u00a5\u00e7\u0097\u00f7\u00da\u00dbi9_\u00f9\u00c1\u00d4\u0018\u00cf\u000eW\u0010\u00ffz\u00f9J{\u0098\u00capbH\u00a2\u00e4\u00e8\u0081\u00e2=v\u0001*a(A~\u00ac\u0000`\u00bf\u00f3\u001b@F`\u00ba\u00ffE x\u0016\u00ca\u00ee\u00c9\u00d8;i\u00eb+O\u00ca\u00b72\u00a9\u00d0\u00e5\u0088\u00a5\u0089\u0012\u00a2\u0080\u00bb\u00f3 \u00eb\u0007\u0083\u00a5\u009a\u00b3\u00d9\u00b9\u00912C\u00bc\u00db\u00ff\u008fq\u00bd\u009a\u00f2~j\u001a\u0016X\u00a6o\u00e0K&\u0088uU\u0010$\u0088\u00ac-P\u00cd\u00a7\u00a6\u00b3\u00baY\u00dd\u0081\u00a0\u008a\u0004\u0018q\u0098\u0086'D\u0088\u0011\u0005`\u00e7\u0093\u009fx1\u00a6y\u00c05<\u00959's\u008c \u00f4\u00b7\u00e5\u009a\u00ab\u00a7\u001a\u0094\u00be^\nA%ya5.`\u009e;\u00917\u00c2\u0007\f\u009ax\u00af\u0005,R\u00cd \u00cc(\u00da\u0090\u00d5yf\u0010\u00d2pq\u00aa\u00aa\nVZ\u0090\u00ee]\u0099:\u00c9H\u000fGM\u00fa\u0098\u0081\u00d4\"\u00eb \u00ddV\u00b0\u007fbu\u00e9guuV\u0018\u0018\u000e\u0097_;nc\u00d2\u0010\u00ed\u00ab\u00a0\u00be\u00c8\u00c3vk\u0097\u0089\u00d0( ,s\u0090\u00ccz3\u00fb\u00f0\u00fd\u0003\u00c7\bA\u0084\u00f5\u00d04\u000e\u00c7H\u00adW u\u0018bw\u0091w\u00d1\u0014\u00e7G\u0097F\u00b6\u0094\u0083\u00c8(+M\u00fb\u00d1WZ\u0096\u009d[\u0011\u00f1L$\u00fe\u00af\u0016\u0001\u00ef/\u00c5#\u00e7<)\u00f4\u0006\u0087\u000b\u0081\u009a\u001a\u0012U@n\u0007@\u0007\u00b2r0\u001c\u00de\u00cb\u00a7\u00b4/\u00af-\u00a7\u00a9\u0095>\u00eff@`\u00b0FHR3\r\u0095\u00ce\u00f6=\u00a2\u0097\u00e1<\u001bxP\u000f\u0019\u00e0[<\u0012:\u0086-\u00f6l,\u008d\u00e4\u0005(\u00dc\u00d8}\u0099a\u00e5\u008e4I\u00f9]\u0090B\u00baE\u00fe\u0087x\u00da\u00ec\u0081\u00c6\u0012\u0095!=z\u00e2\u0091\u000b1}j\u00aa\u00f5Z\u0000\u00c0\u00bf|\u0010~\u008f>0\u00d9\u00c1\u00e60\u0093\u0019\u00a1\u0093d\u00f1\u00ff\u0017 \u00dc6\u00bbzw\u008f\u0016|\u00d2s\u0012\fd\u00ab\u00d7\u00d6\u00c4\u009f\u00e1\u00bd\u00c4z\u0088\u0085\u000b\u00ce\u00c4`B+\u00fd\u00f10\u00c8\u009a\u0004=bD\\<\u00df2\u00a1\u00b5r\u00d2b$-\u00c5X\u00bbO\u00e7`9\u00ac\u0090\fB\u000f\u001d\u00ec0\u00b9;\u001d{g\u00c2/d\u0011\u00d7\u00b4\u00d5\u00b2\u00cbVz W\u001a\u0080\u00a3L\u00de_\u00a8H\u00a6\u00cfy\f\u00bd{\u0089\u0093frF\u0014\u00c6*\u00edf\u0087o@\u0097F$=01\u0082\u00cc\u0001P\u0005\u0089\u00aav\u00ccJ\u00bd\u0082\u00fc\rz\u0091\u00cc\u00e1\u00d2\u00f5n\u00e2}\u00bbi0>\u0000\u00a5IHx\u00b0a\u00a8\u001d\u00b3M\u0083\u00e2\u0005G\u00b0\u001c`\u00be\u00898\u00df'\u00dcv\u000b\u007fHSj5\u00f7\u0098\u000e\u00f2\u0004\u0087\u00be\u0014/\u00d6\u00ca9\u00e9\u00d9\u00b8 ~T4\u0088x\u009aT\u00e9\u0093t\u00ec\u0087\u0085\u00ecl\u00acT sA\u00d1\u00ff\u00052}\n\u0004>\u009e\u00ef(V\u00fa\u0016\u00cc\u00f1\u0018I\u00b2\u00fbo\u0003[v_\u009f\u00be\u00a5)T)q\u00ef\u00b1\u00bc\u00be\u00a5zDs\u008c\u00b0\u00c6 \nQ\u0007\u0083ma\u00fb\u0018\"\u00bd\u00cbl\u001a\u00bb\u009d\u0087\u008d\u00b9\u0099\u00a7P\u009a\nL\u00dcdXoM\u000e8\u00c3 ai\\\u00d2\u00ea\u00f3*\u00b5/\u0092j\u00d5\u0085\u0005H\u00ee!\u00e65\u00baUO[\u00b0h\u00ad\u00bb\u0080\u0019\u008a\u0092\u009f aQ8\u00d2\u00f0\u00cb\u0081\u00f8\u0015\u0090\u00b7\u00aa%\bt\u00c8\u00b5\u00ec<\u00b6\u00db\u00ad\u0089j\u0004r\u008a\u001dx\u00fd\u00e4\u00e4\u0010\u0087sI?$\u00da\u00cc-\u00f2\u00d4\u00a3\u000b\u00ee\u00ddP\u008d x\u00fc\u00c1R\u00f6SE\u00a3\u00eb\u0013\u00d2\u00acgH\u0091\u00f3\u001e\u0080]\u00df\u00eb~\u009fh\u00e9\u0018\u00d6~\u008b\u00823\"8\u00fd\u00ceK\u00a9e\u00b2\u0014\f\u00ec\u00f6\u00f9\u00d6\u00914\u0016\u00c7>\fd@Y\u00fa!g4\u00f4\u00dd\u00c8\u0085'\u00efk\u00f4\u0093\u00f7\u00b1\u0088#[\u00e2<(\u009atlX\u00ff&\u001e\u0010RS\u00f3rS\u00ab \u00b6@w\u00eb\u00c0}D\u0010\u0097S\u00a3\u0099Q\u00d2v\u00bb\u00fdj{\u008c\u000b\u00ce\u00eeR\u00a9\u00bd}\u00f3o\u00fd\u00ca7 \u00edc!;\u00d4\u0085\u00cd\u00d8\u0089\u008d\u00b6\u0090\u00f0j\u00d4g\u0096\u0093\u00cd\u00f6\u0013\u00b8y\u0099\u00b8\u00a9\u0019\u00bb\u00c2i\u00feoH\u009c!\u00fa\u0095l\u008c\u000b\u00c5/\u00b0\u00f4\u00b3\u009d\u009dIb\u00f0\u00edT\u00e8\u0014\f\u00a1\u00b7e\u00f8\u00b4\u00aa\u0098@[L\u0012x.\u00e1\u00b5U\u0094{\u00b0\u0088L\u009dE\u0004.ul\u008b\u00dfQ|\u009b,\u0087;\u000e\u0090@\u0004_\u00a0\u00fb\u0081u\u00d9\u00fc\u0004\u00fb\u00973\u00101\u00e9\u00bd\u00d9\u00f1\u009b\ExtraTab\u0003Bp\u00bd#\u0088\u0098\u009c\u0018\u00a8\u0088\u0086w4-\u009fT\u00b9\u00c0\u0092 \u00a5\u0001\u00be\u00ca3\u00f6\u009a\u00efl*\u00b6\u00bb8\u000e\u00b4;\u00c0c\u00d3\u00ad\u00e8\u00d7\u00c4^?\t\u00ce}\b\u00878RwmSA\u00cb\u00faL\u00e0\u0012\u0096\u008b\u00bb\u00a2F}\u000b\u0082\u0018\u0010\u00c1\u000b6\u00c8\u00a4\u00fc\u00a0\u00bf\u00fa\u0081\u0019(\u00adVKI\u00f1\u00f8(VCOb\u009c\u00adn\u000e\u00bf\u00c0\u00f3\u0017\u0095\u00e4\u00baP\u00aaS\u00e0 \u0003)P~\u00beECy\u00fd1_m\u00c3\u008e\u0011A\u0096\u0098\u009f\u007f(DxS\u0097$\u00b9\u009c\u00b5S\u000b\u008f\u0006\u00fcI)QP\u00ff\u00e54f\u0095G\u00b2`\u00eeE\u0092E@B}HandChams{k\u00ddM%\u00d3 \u00cf\u00f0O\u0013\u00a0\u00aa\u0099\u008a\u00cd\u0099gY/?^c\t\u008d\u00c5\u00ad\u0092\u0094\u001c\u0082\u0089\u00e8\u00e5\u0098|]\u00d0T(Q\u000f\u0097\t\u0015\u00a8\b\u00e4\u0018\u0005\u00fd$\u00e2\u00b4\u00c7\u00a7\u00d5\u00a2z>\u0010X\u001cc6\u0006\u001c\u0081s\u0016\u009c\u00f7Q\u0092M\u0003\u0090*\b\u00ec ;6\u0097\u00f1\u00c5\u0013\u00fa\u00129\u008e\u009a\u00d5\u00d3\u00daUAj\u00e6\u0003\u001ci\u00d7\u00f7\u00e4\u0082\r\u0011\u009f\u00ce|\u009a\u00b8\u0018\u00c23\u0081[PL\u00ba\u0004s?u*\u00d9u\u0097\u00d5\u0012\u0002\u00bd\u00ee\t\u00b8\u00a3\u00870M\u0013)as-\u00eb<}\u00b4\u009aFG\u00c8\u0005_C\u00fa:\u00b9\u00ed\u009bR\u00cb\u0099\u00d7.\u0014\u00f1\u0082\u0083o)y\u0087\u00e0\u00be5\u0015\u00bd`F/p\u008ae\u00f4M(Y{\u00d1\u0099\u00de\u001b\u00bd\u0088\u001b\u00b3ZA\u00dfv\u00ac\u00ed9\u00e0\u0013\u00fa\u00a0\u00d7Yc\u00d3{\u00a9>X;\u0081\u00b4(\u00a3\u00c1\u00a7\u00a36X>8\u00a8\bI\u00f0\u00c7>\u0094\fDa,\u00adm\u00a9cO\u00bc\u007f\u00df\u009e\u00f5\r\u00b8\u0007\u00b6S\u00ab\u00d3\u00fd\u0092lu?8?\u000fY\u00f5].9\u00c4\u00c3\u00cd]\u00df\u0003\u00e5'6\u00c7\u00e5?\u00a1\u00a2\u0000 +a$\u00a5^\u009c\u00d3\u00c3\u00d9\u00f3\u00afh\u00a0\u00cc\u00a0.}4\u00ab\u00ea)\u00f3\u00bc\u0003\u00e5!T\u00ac\u00ff+\u00f1\u00b6\u0010\u00bc\u00a8QH\u008d\u00f7\u00ea\u0013~\u00fd>\u00c8\u0004U\u0006\u0081@5\u00fe\u009d>p0y\u00b9#\u00aa\u0087\u00b3\u00cbq\u001b\u0080\r\u00ff~/\u00fd\n\u00f7%\u00ab\u001e\u008e\u009b\u00fa\u00d4\u00b6{\u00b3\u00df\u001b\u00aeJ\u00b0^\t\u0013P\u0080AU\u00fb\u009b\u009c\u00e1\u0094\u00dbl\u00ad[\u0016\u00e9\u0083\u00d9\u00a6\u00025\u00b3\u00dcD\u0010\u0005\u00b6X\bl\u00f0\u00e1\u0093\u0084\u009c\u0019\u00fb\u0080T\u009db\u0010\u00c8]O\u00aag\u007f\u00d7\u0090\u009d\u00e5+(H\u0001\u0087w \u00c2\u00e2;=\u00d7\u00c8\bE\r\fD\u0019\u0016\u0010\f2FC\u00e0\u00c0e\u00f0p\u00defRT\u0089\u00e9\u00d5\u00e2T *\u00ee\u00acA\u0095\u0084\u008b/\"\u00bay\u00f968u1\u00fc\u0004X\u001eK\u00df[\u00b0B+o[\u00dao\u00db\u00f5\u0018h\u00b7x\u00197'Ub\u0090\u00a3\u0082\u00d9\u00d5\r.\u00ba{)WatermarkWidget\u0004\u0017\u00d6\u00afd \u00bf\u00ba7d\u00dcN\u001d\u0094\u00eb\u00d6\u001b\u00b2\u00cb\u00c3\u00ee\u0014\u0098\u00b9\u000ef\u00bc\u00f9\u00c71Z>\u00de+\u001f\u00e4\u00c9\u00ce(\u009d\b\u00e17\u00c0\u001c\u0082<\f\u00fam\u00d113\u00a5v\u00efa\u00c9Of\u00c2\u0091\u00ce\u008d\u008e\u00fb\u0005\u009cxS\u0011vp\u00a0\u00df<\u00e5\u000f\r \u008b~\u0085\u0093\u00cd\u00be\u00fc\u0088\u008d3V\u0092\u0097N_\u00f6L\u00b4\u00f2\u001e\u0098\u00ca\u00fe\u0011[(\u00c9\u00a6\u00c0M\u00a9\u0092(dQ\u00e0\u0088\u0082\u00adr\\\u00d0+\u0094p\u008e\u0014|\u0088\u0086j\u00d0\u009c\u00d8\u009c\u00e3\u00d11\u00bc\u00cb\u000f-\u00da\u00a2\u00f7\u00d4oR\u00f5\u00f5\u0092\u009f\u0000(<\u0001Pf\u00cbqZs\u008f\u00d0\u00f5\u0086;\u00d7\u00fdU\u00d7\u00a8+m\u00e4Oe\u00aa\u009f;\u0087\u00ec\u0006`Ec\u00e0\u00ef\u00a7\u0082-\u008f\u0083T@\u00b7\u00f8\u0007\u008d\u008fJ\u00f6\u00db\u00d5RA6\u00f4\u007f\u00959F#n\u009b0h\u0002\u00ed;\u0012g`Yq\u001cW\u00a5MBU\u0098\u0092\u00b4\u0090\u00e4\u0007\u001f\u00075\u00af\u00fc\u0005R\u00e7['\u00ff\u0090\u00c2\u0002\u008aHX\u00f4\u001b[\u0097Y8)\u00e7\u0017\u00b7;u\u00fb\u000f\u00cd\u0080\u00fa\u0081\u00c3\u0086\u00b7i\u009e\u00cd\u00f12\u0099\u008b\u00b2\u00b8\u00dd\u00c2\u00ad\u009f\u00e7pm\u00bb\u0000\u00e5`\u0013\u0094n\u0007\u00ee\u009dX\u0094\u0098\u00ect\u00d2\u00f2\u00b8\u00ce.\u00b2|\u00e7\u00c1\u008c\u0018\u00eeu.+\u00d8o\u00cdb\u007f'o\u009e\u0002O\n\u00bbi:iQ\u0004\u00a6)\u0017(<*H\u00d6\u0011\u009e}\u00c7\u00f4d|y\u00c0\u00cd)\\\b\u00dd\u00cb\u00c3o_1GkV:)]6\u00b6z\u00bcMt\t\u0081\u00dd\u00c0\u00e9(\u00b4J\u00cd\u008e\u0015\u008b\u0098\u0012\u00fc\u00ee\u00a3\u00aer\u00d2\u00d5\u0088\u0015\u00c7\u00cbbu\r\u00fdwC\u001fH\u00f6k\u00843\u0010'J\u00d4\u0091I\u0003_\u0080 \u00ef\u00f1~\u00f0\u00db\u000e\"\u00e32\u00067\f\u00af\u0098('\n\u0093&\u009c\u0088\u00ec$\u00e6\u001d%\u00cc\u00ead\u00dd\u00a4\u00bd\u0010.\u00a4{T\u001coi\u00df\u00ac'\u008a2gx\u0007\u0002";
                                var28_43 = "p\u00f8\u00e3V\u0019\u00860\u00baE\u00c1V\u00bd\u00fd&\u0084R\u00f2U=\u00fe\u00e0s\u008f\u00bb\u00a8\u009dd\u001c\u008c\u0091R=\u00a8\u0097Eq\r\u00db\u00bbS\u0010\u00a1CE\u00b4[\u0016\u00cc\u00df\u009a\u007f\u0088T-\u00b7\u00d4\u00c90\u0090\u00d5\u0001\u00a7\f\u00bd\u00c9\u00a6U)\u0084S\u00c04|\u0000\u00da\u0092\u00ec\u00d8p\u0096\u00f0\u00c7y;\u00f6\u00fe\u00ba\nq\u00b5\u00ed\u007f\t\u00eb\u0083\u00b8\u00dc\u00d3\u00b7\u0090v\u00013\u0016RS(W\u0084\u00f97\u00e8!\u00f6\u00b7[\u0084\u0097\u00d5t\u00e0\u00e7G8\u00ceDU3B\u00f4,+\u00c6zG\u001d#U\u00c9\u00f7A\u00a9\u00ed[\u00c5\u00f3\u00db(\u0080YI*nR\u0093\u0005\u00d9\nGX\u00e9WCR\u0019L\u00f3\u0091\u0082V\u0084n\u00fa\u00f9O\u0000\u001d\u0010g\fc\u00efM^\u00c4B\u00e5y(r<\u00aa\u00fd)\u001a\u0010\u00e3E\u00ec\u0097b\u00d0\u00863\u008cO;\u00c1\u00da\u0004\u00a2\u009d\u00f8K\u008e\u00e7.\u00ec\u00b8>&\u00ca\u0095`\u00ef\u0089\u00c9\u00d5h\u0018\n\u00bd\u0004\u00a1y\u000f@U/z\u0087\u0091\u0086L\u00de\u00f6\u0012\u00fe\u00bbtP\u00ce\u00a5g(p\u00de\u00dfp\u008d\u00c3x\u00bc\u00ab\u00a5\u00a8\u00d2\u00c0\u00c7\u00a5\u00cdc4\u008a\u0093\u0001@\u008a\u00ca1\u008c\u0085\u00d5\u00dc\u00d2j\tU[R\u00c3\u00975\u00e6N(\u008b\u0084Tt\u0081\u0004\u00a2H\u0017\u00fdY''\u00e8\u00e9\u00abWqUHj^\\?\u0014\u00cd<\u0090$\u00ce\u00c6\u0016\u009a\u001b|=\u00e6\u0093\u008dC % \u00bd\u008eNK\u008d\u0085j\u00f6\u000fT\u0099a4\u00c4\u001f\u001c\u00ed\u0013o\r2\u0014\u0099!\u0085\u00df$\u00bd\u00e7\u009a\u0010\u00aa\u0007\u000e\u0007Ov\u009f\u00edM\u00b6V \u009b\u0082z\u00c8 WatermarkWidget;7 ~\u0016\u00cda\u0010\u00d2M\u00b8\u00d1*\u0087\u00f5\u00c2h\u00d1D\u00c7\u00af,0\u00bf\u00a2\u00f8\u00d9\u008d\u0080)\u0095(<%\u00fa?\u00e984\obfMemberA\u00bb\u0086\u00f0\u00a1@\u00f8)\u0084(\u001c\u00db\u00ff\u008e\u00e3\u00b4\u00ed\u00f34\u0014\"\u00ee\u00e0\u00bd\u00cc\u001f\u008b_\u00c7\u00famL \u001b'e1=\u00a3<\u0001\n\u0002=\u0084\u00b1\u00cc\u008d\u00bcX\u00be\u00b7\u0006&l\u00cb\u0098\u00a1r/A\u00b2\u0090\u00b8\u009d C\u00cc?O!\u00e8~Z\u00b3mV\u00eexN4j\u00f9Y\u0094\u00af]\u007f\u0003\u0098\n+\u00d2\u0081i\u00e1\u00ef2\u0010\u00fcE\u00e9\u00bd\u008f\u0082\u0090p\u009b\u00a7\u00a4\u009b\u0082\u0091\u00bal(\u001f\u0007\u0012\u00c9\u00f6F\u00c8\u009e\u00bb\u0087\u008c(\u00ce\u00b8\u0088\u00158\u00b2\u00bb\u00ed\u0083T\u00ef=\u0083G\u00f1\MiddleClick\u00b3\u00e5\u00ecT=9^\u001e)\u00e2\u00f1(\u00b1{\u0011\f\u0083\u00c2\u0015.a\u00a9\u00ab\u0090\u0082\u00cb\u00e2\u00a5U\u00dc\u0002\u00c0&{%\u00c8?VG\u0019;\u00faX\u001b\u0014MaC\u00a4;\u00bd[(/\u00fdE\u008ait6\u0085X\u0001\u0082\u008eD\u00dd\u00ec\u00f2\u0085\u0013\u0088~\u00f5<\u00a8t<\u00a5a#\u00d8\u008c\u00f7\u00c9N;\u00abZ\u001e\u001d\u0016O\u0010\u009cj\u00dd\u00de\u00d9\u0081]\u00e9\f\u00cf \u00ca\u00f9%N\u00d4 \n\u00e9\u00bc_\u00d6|\u009aH\u00dc\u0085NI\u0012$\u00fa\u00ec\u008e\u009c\u00cf7\u00d7\u000b\u00d1k}-\u008b\\\u0004\u00d9Y\u0090 0\u00ce\u0082\u00b7\u009b\u0018\u0007\u009f\u0007<},N\u00ce\u00c6\u0085\u00b7\u00df=\u00e3[\u00fd\u00be\u00f9\u0092\u0097\u00cb\u00f1\u008e\u0003d\u00a8 \u00ec\u0001+A\u00c4W\u00e2\u00c2\u00ea(\u0016\u00acJ\u0003\u00a8\u00d9\u00de\u00cf\u00e93BcLe\u00c9\u001d\u009e\u00ec\nryH\u0018\u00e3#&\u00dc\u00a93\u0094\u00e4KB\u00b3\u00e6\u00e8ZH\u0016\u00c6s6:\u0088\u00d9\u00f2\u0007(\u00b1\u00e2\u00f5\u0082\u0084-\u0080\u00c1\u00c8\u00a9X\u00f9\u00b2V\u00eavi\u00f9Z\u00dd\u00f1fS\u00a9\u00c8\u0090\u00e7\u00fa\u0096e\u001e\u001e\u00e0\u0092\u001d\u0090p\u00b8\u00afg MMN\u00d0r\ff\u0012\u008d^V\u0099\u00cf\u001b-}\u00f0\u009c?\u00c0\u00f7\u0092}S;\u00bf\u00c2\u00c8t\u0098\u0080c \u00fd\u00f6\u001b|\u00c0\"\u00bc\u0092\u00bf\u00c2B\u009d/\u00bf\u00f3\u00ba\u00c6\u00c3\u00d4\t\u001c\u00f9M\u00c6\u009d\u000f\u009d\u00ee2\u001c(\u00b1(xF\u00c7@\u00f1\u00d1\u00bdp\rY\u00b4\u00d8\u0000J?KI~\u0019\u00bf5\u00ea\u001cr\u0092\u00cdP=_)\u0097*?K\u00e6o\u0089\u00ff=\u0095 -r\u00cd\u00c9ob\u0089*Q\u00b4\u00ad8\u008d45\u00b6\u00f4v\u00d1\u00b6\t\u0013\u00e89\u007f.p\u00a7JT\u009a\u0098\u0018e\u0011\u00edp\u00b0D\u001f/\u00aa\u00d9\u00e8\u00e9,\u0001\u001a\u00ffe\u0013\u00d4\u0087\u0019T\u0080\u00ea\u0018\u00a1\u0012\u00074d)u\u0093f5E\u00dch\u00dc\u0011<\u000f\u00a2`\u0092\u0082\u0087\u00d3\u009d(\u00db\u00e3\u00c6\u000e'l\u00ac\u001c*\u00cc\u00c2\u00d8\u00fae\u00dc\u00c6\u00af\u00b6\u008a@m#\u00c2{\u0096\u009f\u0083\u0084\u00d2p\u00949\u009e\u0000Y\u00e0\u00a1\u00d2E\u00d9\u0010\u00168> \u00e7\u00ab\u0019Y\u0093\u00e5\u00e1\u00ba\u00ca\u00ec1\u00bb(\u00e6\u008d\u00c8v\u001e\u00ae\u00ce\u00a5\r*\u00f4j\u00cbW\u00a2\u00d3\u0016\u00a0W\u0091\u0006=|;\u008ev\u009a\u00e03\u00a1\u00b8q9\u00fe\u00a2w\u000e\t\u0091\u00be(\u00f6\u00ca(v\u00d3\u00f3\u00c6\u00b6\u00c7\u0002\u00e9\u00c9\u0017\u0003%\u0096\u001d\u00ceL\u00e4sETZ \u00cd_\u00ff\u00bd\u00ec\u0092\u0093\u00a7\u0001nm\u0086\u00fa)\u00fd \u0098M\u00cd\u00d5\u0088L\u0004\u0000n9\u00fe\u00fe\u0080\u00b2$\u0089\u00fc\u00dai2\u00f9BE\u00fa\u00aa\u00e7q\u0084!\u00d1}s0a\u00a7 WatermarkWidget\u0016S\u0006\u000b\u0013,\u00b9\u00d3\u00e4\u0011\u00fc_\u008aN\u0016\u00d7\u00f1Da\u0088I8\u00bc\u00f5\u00ad\u008b\u009c\u00ba\b\u00ba<~X\u0089\u0007e[8\u00ec\u00d4\u00e4;jo <\u00b24:\u0006\u00a191\u00f9\u00a0D\u00c8*\u00bc\u0003\u00cf*\"\u009bM\u00d0\u00ac&\u0001\u00bfJ\u00e1\u00d8\u00db\u00f85\u0001(\u00c3\u008e\u00e6\u0093\u0084\u00df\u009b\u00f9I\u0087\u00dd\u00d5~\u00f6*\u001e\u008dv\u0092\u008f\u00c2j\u00e7\u0016\u00dfrD5C\u0005\u00ff\u00ces\u001fF?\u00cc\u0007`B \u009b\u00f8jn\u00d6\u00f3{.\u0006\u00ad>\u00ed\u001f\u00b7\u0015\u00c0\u001d~\u00fd\u0006\u00fbS\u008b{X^\u00f37\u00d1\t\u00c4\u00e4 S3Ly\u0000fch@\u00bfE\u00b3y\u00cb\u00e6\u00e5\u001aq\u00d9\u00f2}\u0003N\u0007\b\u00bb[\u00e9\u00cd*\u009b\u001a\u0010q\u00e9\u00a1\u0096sZ\u00bb\u008e\u00d7\u00d2H\u00d7\u0096\u0090\f7\u0018\u0004\u00ad\u00e7\u0013g\u00aff\u0093M\u00eb\u00f6?\u00b8<\u0003[\u00b7\u00aan\u00d3\u00b6Dw\u0099(-`\u001eU\u009a\u0010\u00f5\u00be\u00fd\u00f1\u00a1\u0002\u00bcS\u00eb\u008d?\u00f3H\u00eaE!\u00a1\u0010\u0089\u00e0MU\u00e6c\\,\u0096\u00cd\u0097o\u000b\u0016\u00d9T8\u0093J3\u00e0a\u0016c\u00fa\u00fa\u008d\u00c5\u0083q\u00b7\u0017^,0~\u00c7j\u00cf%\u008aE\u00c1\u00e4\u00e6\u00e3]AHX\u00bfV\u00ecY\u00c6\bt^\u00b1\u00dbi0\u0093\u00b7\u0001\u00df\u00bc\u00d5>\u00ae\u00eb\u00a2\u00d7\u0018m\u00e5s\u00ff4\u00027&\u00bfQ\u00ac\u009a\u00a6\u008e\u00b5\u0016\u00b3p\u00d5\u00a17zFb \u00d1\u00ca\u00da\u00cf\u00cf\u008b\u000f\u0082\u00cd\u00e8\u00e9\u00a4\u0095p\u0088;\u00f0\u00c2\u0007sr-}\u0080\u00f3\u0013+\u007f\u00adnE\u00ed(\u0002\u00detwq\u00fc\u001b\u00ad\u001e`\u00c5\u0006\u00fe\u00c0\u00c3\u00d2(\u0082\u0081\u0000\u00a8\t\u00d8x\u00e6\u00f5@\u00b2\u00ed\u00f3\u001f\u00e0\u00d2\u00edDO.\u00b6\u00de\u00ff\u0018\u00b0\\\u00a6RI7\u0012j\u001c\u0014\u0019r\u00a0\u0017=\u0080'4\u00d2Qi\u00e3\u00be\u008b8n:\u00b3\u0003\u009b\u0091\u00a17\u00d0_(k\u00ca\u00e4\u00a1\u00fa\u00e6\u001c(\u00ddj\u00b5\u00b5\u00cdo\u00fd\u0014\u0012\u0084\u00e9P\u0013X\u00e1\u0087\u00f8\u009f\u0089G\u00a2\u009fr\u00da\u00a7\u00f4b\u0090\u00b0\u000b\u00b0\u008eD\u0091\u0016\u00c4\u009c \u00a6:]\u0091\u0006\u00d9d\u009eA[\u00c7\u00e3i\u0089\u0091P?6N\u009e\u0014'R>\u000bh\u0005\r\u001f\u008d<\u00c60X\u00b5\u00cd\u00ef%\u00d1\u00e0\u00af\u0015=r\u00a8>\\uO\u00a0\u00c5\u00c8\u00f3\u008b7V\u00b3}{\u0098?\u0095\u00dcz7\u00aa\u00c3\u0002\u00af\u00fd*\u00f2\u0004i'\u00c3h%T.M [g2\u00d3\u0016\u00c6\u00b6L\"\u00a7w\u00cb$\u0081\u0004J-\u00f8P\u00be\u0010\"G\u009a5OoH\u00e8+-\u0005(\u008b$E\u00d4\u00c0\u00cb\u009b\u00c1\u0085\u00a2\u00e1\u00ad\u00c3{\u0088\u009f\u00e4\u00a6\u00dck9a\u0087J\u00fd\u00fb\u00db\u00d6\u00c5\u009f\u00dc\u00d7\u0017\u0002e{\u00ea3N$8\u009f\u00fe\u00f0\u00f6\u0092\r5+\u00c5W\u0091\u00ed\u00a5\u00c1\u00c7\u00b0\u00f5\u009d\u00e0c%(\u009c\b\u001c+_D\u00a5\u0007z#\u0012\u00aalXL\u000eB1T;\u00c2|\u00f1\u00b0\u00e4\u0095\u00e1\u00e7\u0085\u0016P\u00d2q\u00bf(&z9aK\u0018H\u00ef\u00bb\u0082L\u0099\u00cbFwv\u0082\u0089\u00c3U\u00f6[\u009c\u000ebm\u00ba&\u008bN.\u001b\u00de\u001dy~\u00ea\u00e4\u009eW `\u00e1TR\u00894\u0088\u00af\u0094\u00a3\u00f1b\u00f7A\u009e\u008aX~=\u00e3|\u00da*\u001b\u00a4\u00eb/\u00af\u00eaR~\u00d7 \u00af\u0080H\u0004\u00c1}\u0012\u001f\u00dcSy\u00cb\u00d2S\u00ce\u00de\u00ed\u00e7\r=v\u00d5/\u0093m\u00f9\u00aaa\u008bR9\u00fe\u0018Q\u0006\u0013s\u00c99\u00e8Tr\u008d\u00b4=\u00e4\u00ef\u0082;(!\u00fb\u00d07\u0004\u0099\u0084 [\u00f1\u0000\u00dfY\u00b6x\u00cb\u0090\u00bb%\u00e9\u00ff%\u00a4\u001du\u00cc\u00e6\u00bc,\u00e9\u0086\r\u0081\u00d4\u0092\u0094\u00e4\u00077i \u0014\n\u00ab\u0016\u00b78\u0096\u00af%\u00be*\u00f7GT\u00d16l\u00ea\u00d0\u00be\u009bv\u0082\u009f\u00ca&\u00d4\u0093k\u00ae\u00b3\u001c\u0010<l\u0099UI\u009cMf^6\u00aa\"\u0082\u00e8\u00c4\u0090 \u00b0\u00bf\u00baI\u00d6\u0088\u00e5\u008f/\u00e8\u00c5\u009d-XZ\u00df\u0019\u008a\u00a3\u0001\u00b7g\u00b5$(\u00d5i-\u0015\u0013>\u0083 \u00b1\u000et\u00f1\u00b3)f\u00b4\u00a1\u00cf:d\u00ef\u0001\u001e\u0082\u009f\u00adY\\\u00cb.L\u00fa\u001d\u00d0\u00cb\u00dd\u001el\u009d\u0085\u0018Y\u0003\u0092|~\u00e3F\u0091\u00c0\u00d9n\"\u00f0\u00a1a\u00bf\u00a2/\u008e\u00e2\u007ff\u00fd/\u0010\u00ee\u00dc\u00a7C\u008c\u00c2_[\r\u00dfm\u00ce\u0083\u0080U\u0086(\u00e2\u00bd\u0099f|\u0013$\u008a\u0097z\u00bc9\f\u0013\u00f3\u008b0\u00ae\u00d4\u00d8\u00d6 \u00ed\u00f1\u0096\u00ee2\u0095\u0089D\u0002J\u008a\u00cad\u00ef\u000b\u000b\u0085\u008d\u0018X\u0099[C6\u0013\u00af\u0012-\u00d8\u0094\u008dA\u009fg\u0003bj\u00f1\u00e9\u00b9\u00fd!\u00cb8\u00f6\u00c3\u00e6\u001fe\u00db+H\u0092 \u00a7\u0013E\u0007\u00c2r\u0097\u00a9>\u00ea\u00d9x\u0017&\u00cd\u00a3\u00f4S\u00c9\u0012\u00f0\u001fp\u00e9\u00ce^\u0006\u00b0\u00ed\u00cf;\b\u00c0\u00ad\u00c3_\u00fa\u0091\u00bbC'\u008d\u00a1\u00f9\u00d5[ \u00f5\u00a6\u00c0\u00b6_a\u000eL\u00a1TQ\u00bfv\b\u00d8\u00b8\u00ad\u00b6\u00b4y\u00b5\u00a0*\u00a4\"o\u00ba\u008bY\u00b9]\u00f4\u0018\u00b7\u00a5\u00cb-\u00ec\u00b9\"\u00a2\u0000H\u00e8\u00ad\u00be\u00f3*\u0015rKk\u00f5'\r\u00e5s\u0018?]1d\u0081:]U\u00f7X\t\u00c15:\u000e\u00daY\u00a4\u00b0kD%\u0096y\u0018\u009f\u00ec\u00a9\u00b7\u00f0\u00f4\u0013k\u001d\u00f5\u0092|\u00e4\u0089H_5\u0096t\u00df\u0000\u00adK\u00c2 \u00bfN\u008e%z\u0080\u0014Q\u00e7|\u0086\u0004\u00a9\u00c1\u00e7\u00a5\u00c9\u001ar\u0000\u00bc\u00c7c\u00b5\u00b6\u00f5\u0006\u00e9\u0018\u00e4\u00e5\u00a7 \u00cb/Wh\u0082\u0002T\u0083\u00cc\u00ecA\u00cd\u00f0\u00cd\u00ebd\u0004\u00efz-F\u00f1\u00d0\u00d9-WatermarkWidget\u00d9\u0001\u000b\u0010P\b XP\u0001\u0015\u00e1]M^\u001a][U\u00b0\u00f6\u00e4s\u00dfJ~0\u00b6\u009a^bZ\u00e1=-\u00907\u009f\u00ce(r\u00b5\u00d0\u001dB\u0093!iWY'\u00f7\u00c1J\u00ec\u00ba\u00c7\u00daH1\u0014\u00b5\u0010\u00a2\u00da\u00dd1A\u00e5\u00ae\u00e9\u0088\u00ed\u0083\u001b\u00d1\u001b\u00e3\u00137(\u00d8[W!\u001fhv\u00bd\u00e9 \u00deE\u001fL+\u0006G\u00ed\u00abk\u00ecC#\u00aa@j\u008a\u0099\u000eG\u009b3\u0004\u008dV\u0015\u00de\u001fQ\u0085 B\u0087ao\u0013[\u001e\u007f\u0085gh\u0015\u0095\u00a3\u00bc\u00f7C=\u00da\u00e1A\u00fb\u00ae\u008cf\u00bf\u00e1VO\u00ae\u00dfn\u0018\u00a0\u00af\u009dP\u0097\u00b3JIc\u00ee\u0017q\u00b0\u0005]4\u00abc\u00a9\u00a7\u00da\u0081~*\u0018\u00ee\u00c9\u008fk\u00f2q\f\u001c\u0016\u00b2\u00b0\u00d2\u001d>\u00bf\u000fu\u0088\u00c3\u00d5\u00d7c\u00ac\u00d0 \u00fa*\u0004CR\u00bcN\u00ab\u00e9O\u0088\u00bf\u001fE\u0086<\u00d6o\u00cf1\u0086RD)\u008f\u0092\u0089U\u00df>\u0081\u00c4@,l\u00e6Np\u0002\u00a7\u00be\u00f0\u0011`-\u00c1\u00dc\u00ab{\n*\u00c3\u009c[\u00ce\u00e0;4\u00c4\u0086\u00baX\u00bd\u00ba\u00e8Ha@o\u00818\u00c1m\u0010#\u00dbc\u00be\u00d1\u009d{\u00d80\u009b\u00c6\u0090\u00de\u0097\u00e8\u00f6\u000f4:'\u000b\u00b6[0eV\u001d\u00a4\u008flq\u00c4\u00dd\u0099\u00fc\u0017\u0019r'J\u009d\u00ff\u008cg\u00f8{\u00fapE\u00ec\u008d\u0012]MP\u00eene\u0011\u0017\u0097\u00c1bE\u00cc\u0091dQ\u00ef~Gv(\u00e3\u0003t\u0092/o\u00f3\u0001\u00ebc\u0006\u00c0\u0001g\u0017)\u00d2\u000b\u00c3\u001d\u00fc\u00caW\u00b53\u00bd9Xy\u00a9\u00d1\u0096\u009d\u0014\u009e'f\u00e5=@(\u00dd\u00f7\u009a]R\u00e2\u00f2z\u00den\u0003I\u008f*\u0006\u008b\u0015qf\u00daC\u001e\u00e9\u00de\u00d3\u00b2\u0087;\u00e7\u0002\u00b4<\"#b\u008e{6\u00d2+ \u00dc\t\u00c0\u0019E_5\u00dc\u009e|7\u0011gq_\u00e4I\u0006\u009b\u00e0h\u009b:\u00979W\u00e0q*\u00c0\u00cb{ \u0011\u00fe\u00a2\u00c4\u0091\u00f3\u00f0\u00b9\u0000W\u0088\u0091a\u0001f\u00d4\u0090\u0013DK\u00eb\u0094\u00b6&\u00b6\u00d5!j1\u00eah\u00aa \u0015\u00d1\u0098\u00d5\r\u00cf\u00b9\u00dac\u001a\u0018\u0098\u00a0\u001a\u0002\u00d9$nC\u00d1m\u008a\u00b5\u00ec\u008e\u00dc\u00c6\u00b9\u00e7\u00be\u00f2|(\u00a2[\u00cc\u00e3h+\u00f8~PV\u00f1\u00b2\t\u00f0\u00ca\u00a5\u0005a\u00d5oc\u009d,\u0014,\u008f\u00a0\u00dd?y\u0090\u00e1\u00ed\f\u0089\u00aa\u0004\u00db\u000f\u00f8\u0010@\u009d\u00a6~C\u00c3,C\u00cdY\u009fx,\u00ee\u00e0v\u0018\u00b0\\\u008a\u00ac\u00e5_^\u00fa@\u00b6\u00bbz\u00eb\u00d5\u0080\u0002\u00fc\u0087I\u0012\u0001\u0011\u008d\u00a5(\u00a5\u009b^i\u00c1\u00fe\u00b1\u009a#\u00f3\u00c9zh\u00d4\u00be\u00ca\u00f8d\u00f8\u0091\u00b3i\t\u00df\u00a5\u0084M[s\u0084\"v\u00a8j\u0011\u00dbN\u0087\u00d6\u00d6 \u00dc\u00e7-\u00a9\u001e\u00bf\u00f8\u00c1\u001f$^\u0010\u00a7f~\u00ba\u008e{]^\u00bb9\u0018\u00fa\u0000\u001b\u00d9\u0018\u00b7?F\u00fd \u00a9R\u00a8\u00cd!\u00eb\u00f6\u008a\u00d0\u008c\u00d5N\u00e5\u00e8\u001e\u0010.m\u0080*\u00c4\u000e\u00e1\u00d31a\u00e9\u0019\u00dc \u0002\u00fc wOI\u00d7\u0093\u00a8\u00d3z\u00e9\u00bb\u0089\u0012T\u001fj\u0006\u001b\u00a7\u0015\u00c5\u00b1+\u00a6@\u0019\u001fs#\u009fQz\u001b 6k\u00ac\u001c\b\u00f9e<\u00c3\u00aa:\u00car\u0091\u00deP\u00b3\u00a1\u0096\u0013\u00b0\u0000U\u00ea\u00ae\u001c\u001fe\u00c5i\u00e6a \u00da\u00d5\u0018,.(x6>\u0081Z\u0014\u00a0\u00d9@\u00a1J\u00b8\u00ed\u0087\u00b5#\u0011\f<\u00a4\u00b9Dn\u008b\u001fp8\u00fb\u009b\u00fe\u00a0\u00b7\u0089)\u00dc\b\u0016.\u00ff\u008b\u00f4\u0006\u00dc\u0088k\u0081\u00ba\u0000\u00cb\u00856\u00ab\u00f8\u00b1\b\u00899p\u00da.\u00cdB\u0015o%\u0099\u001eu\u00ac\u001b\u001e\u007f11\u009fH 3 \u00b0\u00ea@\u00d5(\u00bc\u0018<\r\u0018\u00eb\u00da\u008e\u0019\u00f5\u00fc\u0095\u00e8\u00a0\u00ac\u00ef\u00e4\u00fd@k\u00a7\u0002M\u0016\u00f3;\u00c0\u00c5\u00e7\u00f2\u0089\u0000\u0011\u0011X\u0014\u000b\u00db\u009f\u00a4\u0010\u00f4\u001a\u00a7\u00e5\u00adi\u00e4\u00f6\u00a0\u0085\u00cfX\u00c9\u00ef\u0092\u00be\u0018T\u00e9\u00d65\u008e\u00fb\u00b7\u007f\u00b9\u0016\u00e5\u008a\u00b7\u00a3+\u0086o=?\u00da}<\u00e3_ C\u00b4 6\u00fa*WatermarkWidget\u00f9\u00a1\u00cc\u00f4\u00b2#\u00c9\u0014\u001eA\u0097\u00b46|\u0016\u0095\u00b1\u00f2\u00f1\r\u00a5)\u00bf\u00ec\u0018(\u008c~\u001d\u008c\u00f8\u00bf2\u00e84\u00f2\u00db<\u0015\u00b4t>\u0000\u0085o~iL\u0006-\u00edd\u0014\u00f3\u0002\u00b8A\u009bS\b\u0085\u0002\u0090v\u00d3\u00db\u0010\u00df<S\u0091?\u00a4C\u0098\u00dc\u00d4\u008d\u00c2qZL\u00ca\u0010\u00d6\u00c1\u00d1\u00e3\u00b9;\u0019\u00c8k\u000bx\u00b6\u0090R\u00a5m\u0010[\u00f1eB-\u0019f\u00dc6\u00f0\u00e9\u00f5\u001b\u000e\u001a\u0099 a\u00bb\u00a9\u00c6\u00c8\u0010\u000f\u00ba\u00c0b\u00b8\u00fa\u000fmR\u0015)\u00cd\u00b3N\u0097M\u00ff\u00ba\u00ae\u00a4\u008b\u00a8\u00c13%N87^~\u00e1\u008ba1BSh\u00bf\u001d\u00a9}\u0099\u00c6\u0083(\u0014\u00ca\u0001X\u00ff:\u00fa\u00f8\u00e0\f2\u00e1 \"\u0082\u00bc\u00e3\u00e1\u00c3L\u00cb\u0011\u00ac<\u00ba\u0090\u00fd\u000f\u0089Q\\\u008c\u0014\u00b5\u0007\u007f\u009f\u00cc0N\u00c1F\u0084Cd\u0010\u0010\u00b0\u008d\u00f4\u0005V\u008c\u0094\u00fbv\u00ce2y\u00bd\u00a0ax\u00d0,\u0082\u00a0\u00f9\u0091n\u00f2\u0010lsA\u00eeK\u00bfq\u0003!K\u0099^A\u0001/(\u00d7\u0019 \u00e5s\u0083\u00c4\u00e9%bZ\u0017\u00fe\u0093U\u00fc\u00eb\u0011\u00f7\u0090~\u00e7\u0090\u009a7\u00adUP|\u00e1\u00ed\u0081\u00de\u00cc|\u00fc\u001c\u00ef\u0003\u0001 !g\u00fa\u00e4\u00b8m\u00ea\u00c0\u0001\u0094x\u00c7\u00bd\u0006\u0006\u00fd\u00a4vz\u0018\u00f5\u00b9_[\u00c4Vt\u00e4\u00bdl\u00f7\u0096(\u00d1%4;a\u0017\u00b8IG\u0010\u00b3\u00f6\u0016\u0087\\\u00b8\u0011\fp\u00f2\u00eb\u00fd\u00b9\u0017n\u00ba\u008a1&y\u00dd\u0084wOss\u00bd\u001d\u008d\u0089 \u0012S\u00f2\u00cc\u00a1;N\u00ff\u00cb\u00abl\u000f\u00f7\u00d7@l\u000f-\u0087\u00b7\u000e\u00ec\u00e2\u00d9\u008e4F\u00a8\u00f2\u00f8\u0006\u0006 \u0004\\6\u00c5\u00f2\u0015Q3\u00bfe\u000b!\u00159\u008cA{\u00a3;lF\u00e6\u00da\u009df\u00f4o-\u00be\u00f3r) L\u0002\u0006\u00fb#\u0095\u00c5\u008af\u00ef[<\u00a4\u00b6J\u00a9\u00feC.\u00df\u0090\u0087\u00b2\u00b2\u00a5\u0010\u0080Jf\u0096g\u0014 s\u00c8ohr\u0011.p<\u00cdGN\u00cb:\u00b81\u00f8\u00d5YDF\u0017n)CH]dt\u0015\u001f\u0091(\u00ee\u00dde:\u00b3~\u00c6\u00d3\u008a(M\u00d1\u0086b\u0005\u00ea\u0001\u00d0\u00e31\u00e8\u00f1\u00bcC\u00d5\u00f6\u0007\u009a\u009a\u0095\u00b85\u00dbC,~8\u00e1\u001fz0\u0004c\u00d40\u00dey\u00d5\u00faP\u00b2+X_\u009c\u00fa\u00b9\u0086\u00a7\u00b3w?\u00c2\u008f}\u001a\u00b4z\u00bf\u00af\u00010C\u00e3L+\u0090R\u00868\u00fb\u00dc\u00e8p\u00e4\u000bXo\u00e5\u0010\u00f4\u008b4P\u00cc\u00c9\u00e1S\u00f8\u00f8\u00ec\u00ec\u00ffo\u00c07(9\u0089\u0018\u007f\u00b5\u00c0D\u0010\u009cm\u00ac\u00c8RQ\u00e08\u0084t>\u00e0`\u0013\u00c1F\u00adN\"1\u00f1\u00a9\u00d5U\u0097m-\u001f\u00b6\u00d2\u0012\u00a0($H\u0000\u001f\u00f5\u00e5\u00e1\u00c0\u00d3\u0013\u00b3\u0084\u0098\u0007\u00e3\rN\u0003\\\u0084M\u009e'\u0002\u000b\u009d\u00fd\u00a1\u00da\u00c7\u009e%\u00ec`\u00cb\u00a8\u00a4Mn\u00a8(\u0017\u0004\u0006~\u00ce\u00bd%\u00f9\u0004\u00dd\u00ce<#\u009b\u0002S\u00c3\u00e1\u000e[I\u00c6\u000f$\u00c0*w\u00de\u00a2{\u0003\u00cfx\f\u00b4=%%DW |\u0097\u00cdx\r\u00a8\u0003d\u00ef\u0088\u009a\u0010\u001a\u00fb(\u0003\u009b2L\u007f\u00fe\u00bb^\u00e4\u0016\u00fc\t\u0007M\u0014\u00c5\u00c4 \u00fd\u00df;\u0088\u00a9\u0016;\u00b4[\u008bS\u008eV\u00fe&)-Xm\u00ee\u00f3\u00f0/X\u00d9\u00cc,\u0000d\u00bd\u00cc\u00a2\u0018C\u0091\u0094Qn\u00d7\u00cf6\u0081{-\u0000\u009c\u009c;\u00cc\u00aa\u0000\u00f1\u00c7\u00d7\u00ab~\u00a2(q{\u00d2\f\u000f\u0097`\u0092\u00f7\u00b9\u00f3\u00e0\u009c\u001fQ\u00ef,~h\u00b7\u0019\u00bc?\u00b1`\u00db\u00e6\u00e4\u00d3\u0014\u001cy|o\u0018(\u00be\u00b3\u000f\u00e9 \u0002}+8\u00ffB\u00b8;\u0098l\u00ea\f3[\u0095,obfMemberA\u0007\u00ac\u0093\u00e4\u00cd\u00a6\u00c5\t\u0014\u00f9\u00874\u00db\u00a3\u0018\f\u0092\u00de\u00ac!\u00ceJ\u00cb\u00d5ZA\u008d\u001c\u00cb\u00a6\u00faw\u00fb\u007f\u00b9\u00a0\u0004\u0098\u0082 \u008a\u0090\u0090dK\u0082C\u00b9\u00e7\u0081\u00d1d\u0019\u00ff\u0001\u00139m\u00db\u00d9\u00c4\u00cd\u00f0\u00ad\u00ad\u00ef5!\u009c\u0093\u00b8/ '\f\u00e7\u00af\u0014\u0018T\u00aa\u0083+\u00f9X\u00b2\u00f4*h\u00bbVl\u00ccr\u00bcV.\u00d2\u0085\u00ab\u00db\u00d2\u00b5c\u00c6 ''\u001e\n\u0095\u00d1P\u0090\u00ab\\\u00e3\u00fb\\\u00fbb\u00a0\u00df\u0017\u0017\u00c2v\u00f8J\u00cd\u00d4$MH\u00ee'\u009fG \u00a5q\u000e\u00dd\u00fcp\u00d7\u00ef\u00ff\\Ry\u00e1+*$\u00d9-\u0005s\u00b5<\u00a8\u00dd\u00de\u00b6\u00b9\u00cc\u00d8\u00c7aH\u0010\u0002\u0093p\u00e6j;\u00ff\u0016\u001a\u00a3?8\u008e;\nV\u0010Gg)\u00fc*\u0001|lH\u00bb\"`\u009a\u00fb\u00ec\u00ab \u00a2:0\u00b8\u00d58\u00d95\u00f1<\u00f2\u001er\u00aaA\u00fc\u00c8\f\u0013\u00dd\u0000\u00b14\u00fb\u00bc\u00fa\u0003\u0002\u00a8-\u009f\u0015\u0010\u009a\u00cf\u00f5\u00a3ip4\\Q-WatermarkWidget\u00c5Ug\\\u00ea \u0098\u0015\u00e1\u008ed,\u0083e\u00ce\u008e\u00f3\u008d\u0084o\u00cev\u00c5\u0006\u0093\u00a0\u0082rR\u0097\u0004O\u00875/\u00fdBM \u0098\u00f0mVe\f\u00cb\u00f0o\u0015\u00ba\u0083\u00edt\u0099\u00a4\u009a\u00f6\u00ae0{|\u0090\u007f\u00fag\u00e0\u00eb\u00ee\u008c\u00acE@\u000f\u0080\u00b1\u00ae&W\u008e\u0098\u007f*!\u0081o\u009asuB\u00d6\u009b\u0012\u00b1Su\u0018\u00f6\u00fbb\u007f|\u00bb\u0017\u00b8\u0096\u00d6\u008b\u0018\u00da\u00c2\u0013\u0005\u00cf\u0094\u009e\u001b\u0085\u00170\u000eQ\u00a7\u00a2\u00a7\u00c9d\u0002\u0001\u00a1\u001cC\f\u00dct\u00f5y(\u00a8\u009d\u00c3\u008b\u009e\u000e\u00ab\u0003\u00b1\u00af\u00a1\u00b8\u0085\u0094*\u00ddP\u00bb\u00b3\u00ec\u00e3k\u008a@\u00cf\u00c7\u00ac\u008a4\u00986f\u00e1P\u000e\u0010W\u00e1=\u0013\u0018\u00da\u00f61\u009a\u009f\u00ebL\t\u00cb\u00d9}\u008ceO\u00ff+DuE\u00dar9\u00b8K 0\u00b2\u0000\u00c9\u00f1+\u0089c\u008e._\u00a7_,\u00d7\u0094\f\u0082\u00f8P&z\u0095uz\u00de7<\u00a4H\u00aa\u00cb(U\u00c5\u00fd|\u00e2\u00c0\u0089 a\u00b1\u00f41|\u00c8W\u0087\u00e9%\u00f4\u009fs\u00a5\u00c8d\u0082\u00cc$c\u0090k\u0012\u0004\u0018[\u00c0\u00cdH\u00f2\u00d1\u00c7(|t}\u00bd\u00aeg\u00e7\u0019\u00bc0\u00c1\u001f`\"x\u0004\u00fdZ \u009c\u0083\u00bdU%\u00f1cx\u0003\u0002:\u000f\u00b3\u00c6\u0006r~\u00c0\u00c5\u00db\u0003 \u00c6\u00e8+. \u000b\u00ed\u00fb\u0002f\u0092\u0015\u0090\u00a4C\u00a4\u00d6\u00b1\f\u00aeO\u00c8\u00e5\u00bb\u00bau4\u0000\u0007\u00b0\u00e2d\u0018yF\u00ff\u00f0\u0084t\u0018\u00f0\u00be\u00e4\u00c1\u00c5\u00bc\u000b\u00bf^}\u0003do\u009e\u00d5\u000fr0u\u00b7|\u00d6\u00c3\u00c2\u009a#\u001f\u0015\u00b5\u00b6Si\u0001\u00a2\u00c1\u001f\u00ab\u00d1\n\u008d1\u00e9\u00deU>/\u0081G6D?\u0086;\u00d4\u00d7\u00d3\u00a7j\u00bb\u00f6\u00a6\"z\u00a89@(\u00c0\u00c1\u00d0\u00e9\u0006\MessageAppend\u0002A\u00c8\u0089\u00e4GX\u000e(\u00ac\u0001\u007f\u00b9\u008c\u009d\u00e8\"\u00c3\u00d5~\u00c4uv\u00c3\u00d4Y\u00bc\u00f9\u00072\u00c2]\u00fc\u0010T\u00af\u00af\u00e1y]\u00f4\u008f\u0096\u00c5\u009f\u00b9\u00e5\u00f9\u0092`(Ox<\u00a9PD\u00ef\u00a0\u0016\u00b7k\u0015\f[\u0004\u00a7\u00df4\u0000\u00bd\u00f9\u0013\u00bd\u00d5\u00b4\u00c9\u00c6\u00d7`\u00b9\u007fE\u0097\u000b\u00839\u00b7\u008c\u0004\u00cc8\u00ba\u00d7\u001d+\u00b0\u000b1\u0084\u001d\u00b3\u001b\u00ebLB2\u0019\u00d5\u0088\u0000\u0096\u00c0*\u00cc\u0098\u00df Y\u00a9Z\u00dez\u0005nN\u0012\u00ce\u000b\u00d2d\f\u00a1\u00c2\u00eev\")|30a\u001cn\u00c1\u00a5\u00ab0(\u00d0B\u00f9\u00ea\u00fb\u0015\u0082\r\u00a3\u0012\u00b6\u00cd3T\u00e7.\u00bb\u0014\u00b9\u009aP=Cl\u000e\u0002\u00c2\u000769\u00a5\u00b6\u00bd{\u008b\u00ef .\u00fe\u001c\u0010\u00ef\u009cv_.\u0086\u009f\u00c9\u00d9\u00f5\u00cdS\u00bf\u0089\u00b2\u000b\u0010\u0015d\u00e7\u0003E\u00e4\u0097?\u0007\u008c\u00b3\u00bc\u00dd\u00c4\u00ce@0n\u00b7\u00abHc\u00e4\u00e8Z\u0097\u009d\u008cH8;h\u000e2\u008b\u0097w%\u0087\\\u00cd5f\u00cbl\u00c8\u008e0\u0015\u00d7\u00e5\u00d2Y\u00066\u00c0\u0002\u00bf\u00fds\u008eB\u0090R\u0017\u0010f\u0092\u000f\u00c1\u00dc\u00f1\u00b7\u00bc\u00a7\u001b\u00e2\u0094\u00c5jv\u00b7(\u00f35{\u00e6\u00e7\u00da\u00ee\u00c34h\u00ec\u0085\u0007\u0016=\u00b0\u001a\u00ae\u0094\u00b8\u0016]U\u00b76rhDJ2\u00d0(uk\u00988f\u00d5\u00aa\u001f(\u00ea\u0093YIj\u00d6\u001c`\u001d\u00a9\u00edoUm\u00ba\u0096\u00a3\u00ca\u008e2jL\u0089;\u00a0\u0086*;ws\u0019\u00b3I\u0087\u00bbu+\u0010\u00c9\u0012\u0018k;\u0017\u00d3\u009b!\u0085\u009f\u009b\u00a8\u00can\u00fev\u00a2Z\u00e4\u00ddi\u00b9\u00f4'\u00a20\u0018 \u0007^\u00b2\u00c0\u00ee\f\u00e6\u00df\u00d0\u009b\u008d\u0011\u00b1\u00c9\u0019O\u0016DU\u001d\u00adX\u00d2({\u008cT?(,\u00e0\u0007\u00fa\u00d2\u008e\u00901N\u00fdy\u00f8W\u0095\fR\u000bB\u0002\u0090\u0016\u00ff\u00f3=\u00b1T AutoSign \u0095\u00db\tS\u00fa8\u00a3\u0016s.9\u009a\u00e6O\u000f\u00a04\u0088U\u0002\u00d3\u00fbq\u001eA|5\u00ad4\u00cd\u00f1\u0000\u00a9\u0098,-p\u00e8\f5\u001e\u00b3I(\u0000R\u00e2j\u000b#p\u00fb\u007f\u00da\u00cdGwf\u0001\u00b0\u00fcB(\u00c3\u00d7cO\u00d6\u000bF\u00c0\u00b4\u009a\u00bcl!\u0010\u001aLV\u009a\u0090`\u001b`\u00db\u00b7\u00a7j;\u00f7\u00cd9\u00f6\u00a3Q\u00d7\u00bb/|\u00dc\u00ff5 S\u00ee\u001d\u00f0\u00c4\u00f7*\u00ed\u00f7\u00d2\u0086\u00dd+\u0082Y\u00c6p\u00ef\u0018\u008b{\u00af\u0014n\u00da\u00dc\u00e7\u00f4\u0084\u00ea\u00d6\u00d5(\u0088\u00c9\u0015B\u00b0>I\u0094C \u001eG+\u00df\u00ef\u00fcWry\b\u00d8l=\u00f3\u00f1\u0088\u00a0\u00fa\u00c8\u0099Y\u00aa\u00af{\u00cfNH\u00d4D\u00d1 \u0093\u00f9\u00fc\u00a9t\u008e\f\u0094\u0083!\u008d0\n\u00f5K\u00e2fAu\u0087\u00e4bD!Rj\u00f8\u008dk\u00e1e\u0001(\n\u009d\u00cf/S\u0014\u00e1\u00ef\u00f1\u00af\n\u00f7\u0007\u0091\\\u00c3\u0005\u00e06\u00d7^\u009b\u00a61\u00a9}v\u00f3\u00f5\u008c\u0004\u00d5\u00ef]\u0094\u0010\u00f1\u0016\u00ee\u00e38\"m\u00e4\u00eeB\u00bc\u0082\u001b\u00deB\u00b3\u0018\u0099\u00d9\u00b1P_T\u00db\n\u00b3\u00f7\u00f3\u00ed\u00c7\u00065\u00fd\u0007\u00a0W\u00e0j^1 \u00ec\u0000\u00ef\u0092\u00dc\u00e8~\b\u00be\u009f}E\u0090\u00c9\u00d8\u001d\u00e5\u0005\u00b2j \u0094\u0017\u00de0\u0099\u00ef+R\u00afm\u001c\u007fw\u00f0N\u00fe\u0002\u00b3t\u00edX\u0003\u00fe\u0001^\u0003\u00c6\u00ec\u00a8\u001b\u00ba@\u0018C8a\u0085\u00f4\u0006T\u008d\u00bf\u00a1a\u00f2\u00bc\u00ccy\u00a2\u00c9r\u009e\u00c9G\u00bf\u00b7\u0001\u0010\u0083\u00cc\u00ce[\u0000\u00af\u00d7\u00ce~\u00d7\u0083\u0091?\u00ef\u0097{ i\u0002X\"~\u00e8w\u00b1\fQ\u00a8\u0017\u00b7br\u00b4t\r\u00e0O5(\u00b8\u00fb\u00d3N~}\u00d3\u00d4p\u00d4\u00180\u00efQ\u00a7\u00ca\u0010\u00d83T\u00c5\u00bd\u00c3\u009cl\u00d3S\u008b\u00dd\u00c6\u0091\u000f\u00e1\u00e0\u009a\u0018y8qvZ\u008a]\u0080:\u00c2h\u00f5\u008a!-\u00d9{\u00d5\u00d3\u00b4^\u00a4S\u00c8(\u009f\u00e0\u00b8\u001d-.\u00cb\u00dcp\u00c3\u00ee\u00d3|h\u00aa`\u00d8D\u001c\u00b4d\u000e_p\u0084\u00c7\u00ca\u00db\u00c6<J\u008ce\u000f\u00c2:\u00c2\u00d8\u00c2\u0086\u0018\u00bd\u00ff\u00b3\t\u000b\u00f57-\u00ab\u00df=\u00bb\u00c2R\u008f\u00c3\u00d1\tH\u0015\u00be\u00a8\u00d5\u00fa \u009a\u00db\u0000,\u0011i\u00e5T\u009c\u000f\u0088Z\u000fP\f\u0018W\u001fR\u00e7O\u009a-+\u0015\u009e\u00fc\u00c9\u0083\u0088\u00b4\u0012 \u00d0A\u00a7\u00ce\u0014\u00dfQ\u000f\u001e04>\u00fe,\u00a2\u00d8kJ\u00a4)\u0011ub\u0095\u000b\u00b3\u000b;\u001b\u00f3\u00eb& \u00d7\u008a\u00fb\u00c8Z\u00c2\u008c\u009c\u00b9]\u0003[\u009a\u00fc\u00d3\u00b2\u00b0b\u00b1\u00b47\u00eaAR\u00e9G\u00be\u009c\u00ec\u00f3U_(\u00cf\f1\u0084l\u00c9n\u00ea\u001b\u00ae\u0011\u00e8i\u00cf\u00fa\u00c6\u00bb\u00b5\u007f\u0003\u0006W\u0003\u00e4\u00cd\u00a2\u009b\u0012S\u00db\u00ad.mzz*}\u00ee\u00be= \u0017\u0082k\u000b^,6\u001e\u00dc\u0096%Bp5\u00f2\u0007\u00e2\u00a6.\u00e1\u00bf$|\u00f6\u00b4\u009b\u001e\u00b4\u007f\u0003\u00d0.([\u0092\u0085\u00d2\u008f\u007f\u00f0\u00cc\u0081&\u00f8\u0010\u0096n\u00a2Y}\u0017\u00c4@=MainhandTotem\u00b2\u00f9\r\"\u0083\u00dcIMO<\u0002\u00d6I\u00f5\u0089:\u00f2\u0018\u00f5jA\u00deI]\u00e4_rG\u00ee\u00e5,&\u00f1\u00a8\u001d\u0018\rm#\u00c2\u00c2\u001d\u0018\u0090U=\u00d6uQe\u0081\u00f5\u00b8*\u00cf\u00f3\u00e3^\u00be\u0088_\u00be\u00c1\n>\u0096\u00ac(\u008f\u00b1\u008b\u0080\u00ce0\u0004\u00c7\u00c16\u0084\u0010\u0014\u001d\u00cb\u00dfY\u00de\u00b7+dN\u00198\u0001\u00b9\n\u00f9>gm\u00b7\u00ddu\u0099\u0086\u0017\u00fa[*0r\u0086\u00ae\u00db\u00fd\u008e\u0097\u00c5\u0098\u000e\u00f5\u00be\u009b\u009c8\u00c2\u0081\u0000O\u00f2\u0084\u00df\u000f\u0005\u008d\u00d2\u00d6\u00ff\u000bkM\u0084\u00b7\u0086{\u00a2\u0088%\u00d77\u00c8i\u00c6\u00dfv\u00a2\u00b7\u0093\u0018\u00b0\u00d3\u00ea\u0087\u0010\b\u00d1A8\u00d3\u00ba\u000f\u0015\u00a4\u00ae`\u00ebC\u0096\u00f5f\u00f6N\u00e3\u0010\u0080\u001e\u008cIM\u007f\u00e4\u00f5\u00a4\u001a\u0089\u00bc9\u0083v\u0014 \u001e\u00ba/\u00cb\u00fe\u0092\u00bf\u00b4\u0092\f8q\u00ed]FTpKj\u00bfh.^k%\n\u00f9B\u00d92\u00cb_(G\u00c4\u00e1lRQt\u00fa\u00ddX\u00bfrzQU\u00ad\u001ec\u0092\u0095\u00d3\u0099l\u009d\u00d9hdQyC\u00cf\u001e\u00e0\u0081C&\u0097\u0087\u00eeF ?\u0085\u008c\u009aw\u00c7\u0004C\b1\u0004\u00c5T2p\u00ebO2k\u00cf.@bL\u008fSk\u00ce\u00a6'-\u00c7(\u00dd\u0014O\u00b4\u009c\u00b9\u00b9\u00b61\u00e8\u00a1\u0013y\u009c\u00ed\u00ad.\u00f9\u00bby\u00f0&\u008cz2X\u001c\u00f1\u00bb6d&\u008a\u00b8J*\u0014\u00e1\fq o\u00ady2\u00cdFV\u00f6R\u00c01\u00e5v\u00ae\u00b7*[B\u001c\u00e7O\u00fa5\u000e7'-\u001e\u00fd\u00f9\u0098\u00bf \u00aa}^\u0010\u0019\u007f\r\u00c6\u009ecS\u00fc=Uj\u0098\u0085\u00abf>\u00d7qo\u00dc\u00a4\u00a1\u00ac^V0\u00c9\u0086\u0018\u00c9ZrLW\u00b3\u00c6\u000fV\u0001\u00a84\u00d29\u00bc%\u0099$\u00b4\u00eam\u00beuZ \u00c9&\u00a5\u00f5S\u00ae\u0016\u00f9\u0085\u00f2\u00d7a\u00ee7\u00000>o\u00da>]\u00ee\u00e5\u00e4:\u0016\u000b|l\u0096b\u00dd \u0087\u00bc\u009c\u00f0W^dpAb2?\\\u00c0Zr-K\u0002\\\u0099\u00c6\u0093\u00d4\u00fd\u00c6}H\u009b\bR\u008d l*\u0005az&\u0099\u00de\u0019(\u0019X\u00ac\u0016\u008c3\u00c2\u00a2\u00c9\u00d9\u00a5\u00e7\u0097\u00f7\u00da\u00dbi9_\u00f9\u00c1\u00d4\u0018\u00cf\u000eW\u0010\u00ffz\u00f9J{\u0098\u00capbH\u00a2\u00e4\u00e8\u0081\u00e2=v\u0001*a(A~\u00ac\u0000`\u00bf\u00f3\u001b@F`\u00ba\u00ffE x\u0016\u00ca\u00ee\u00c9\u00d8;i\u00eb+O\u00ca\u00b72\u00a9\u00d0\u00e5\u0088\u00a5\u0089\u0012\u00a2\u0080\u00bb\u00f3 \u00eb\u0007\u0083\u00a5\u009a\u00b3\u00d9\u00b9\u00912C\u00bc\u00db\u00ff\u008fq\u00bd\u009a\u00f2~j\u001a\u0016X\u00a6o\u00e0K&\u0088uU\u0010$\u0088\u00ac-P\u00cd\u00a7\u00a6\u00b3\u00baY\u00dd\u0081\u00a0\u008a\u0004\u0018q\u0098\u0086'D\u0088\u0011\u0005`\u00e7\u0093\u009fx1\u00a6y\u00c05<\u00959's\u008c \u00f4\u00b7\u00e5\u009a\u00ab\u00a7\u001a\u0094\u00be^\nA%ya5.`\u009e;\u00917\u00c2\u0007\f\u009ax\u00af\u0005,R\u00cd \u00cc(\u00da\u0090\u00d5yf\u0010\u00d2pq\u00aa\u00aa\nVZ\u0090\u00ee]\u0099:\u00c9H\u000fGM\u00fa\u0098\u0081\u00d4\"\u00eb \u00ddV\u00b0\u007fbu\u00e9guuV\u0018\u0018\u000e\u0097_;nc\u00d2\u0010\u00ed\u00ab\u00a0\u00be\u00c8\u00c3vk\u0097\u0089\u00d0( ,s\u0090\u00ccz3\u00fb\u00f0\u00fd\u0003\u00c7\bA\u0084\u00f5\u00d04\u000e\u00c7H\u00adW u\u0018bw\u0091w\u00d1\u0014\u00e7G\u0097F\u00b6\u0094\u0083\u00c8(+M\u00fb\u00d1WZ\u0096\u009d[\u0011\u00f1L$\u00fe\u00af\u0016\u0001\u00ef/\u00c5#\u00e7<)\u00f4\u0006\u0087\u000b\u0081\u009a\u001a\u0012U@n\u0007@\u0007\u00b2r0\u001c\u00de\u00cb\u00a7\u00b4/\u00af-\u00a7\u00a9\u0095>\u00eff@`\u00b0FHR3\r\u0095\u00ce\u00f6=\u00a2\u0097\u00e1<\u001bxP\u000f\u0019\u00e0[<\u0012:\u0086-\u00f6l,\u008d\u00e4\u0005(\u00dc\u00d8}\u0099a\u00e5\u008e4I\u00f9]\u0090B\u00baE\u00fe\u0087x\u00da\u00ec\u0081\u00c6\u0012\u0095!=z\u00e2\u0091\u000b1}j\u00aa\u00f5Z\u0000\u00c0\u00bf|\u0010~\u008f>0\u00d9\u00c1\u00e60\u0093\u0019\u00a1\u0093d\u00f1\u00ff\u0017 \u00dc6\u00bbzw\u008f\u0016|\u00d2s\u0012\fd\u00ab\u00d7\u00d6\u00c4\u009f\u00e1\u00bd\u00c4z\u0088\u0085\u000b\u00ce\u00c4`B+\u00fd\u00f10\u00c8\u009a\u0004=bD\\<\u00df2\u00a1\u00b5r\u00d2b$-\u00c5X\u00bbO\u00e7`9\u00ac\u0090\fB\u000f\u001d\u00ec0\u00b9;\u001d{g\u00c2/d\u0011\u00d7\u00b4\u00d5\u00b2\u00cbVz W\u001a\u0080\u00a3L\u00de_\u00a8H\u00a6\u00cfy\f\u00bd{\u0089\u0093frF\u0014\u00c6*\u00edf\u0087o@\u0097F$=01\u0082\u00cc\u0001P\u0005\u0089\u00aav\u00ccJ\u00bd\u0082\u00fc\rz\u0091\u00cc\u00e1\u00d2\u00f5n\u00e2}\u00bbi0>\u0000\u00a5IHx\u00b0a\u00a8\u001d\u00b3M\u0083\u00e2\u0005G\u00b0\u001c`\u00be\u00898\u00df'\u00dcv\u000b\u007fHSj5\u00f7\u0098\u000e\u00f2\u0004\u0087\u00be\u0014/\u00d6\u00ca9\u00e9\u00d9\u00b8 ~T4\u0088x\u009aT\u00e9\u0093t\u00ec\u0087\u0085\u00ecl\u00acT sA\u00d1\u00ff\u00052}\n\u0004>\u009e\u00ef(V\u00fa\u0016\u00cc\u00f1\u0018I\u00b2\u00fbo\u0003[v_\u009f\u00be\u00a5)T)q\u00ef\u00b1\u00bc\u00be\u00a5zDs\u008c\u00b0\u00c6 \nQ\u0007\u0083ma\u00fb\u0018\"\u00bd\u00cbl\u001a\u00bb\u009d\u0087\u008d\u00b9\u0099\u00a7P\u009a\nL\u00dcdXoM\u000e8\u00c3 ai\\\u00d2\u00ea\u00f3*\u00b5/\u0092j\u00d5\u0085\u0005H\u00ee!\u00e65\u00baUO[\u00b0h\u00ad\u00bb\u0080\u0019\u008a\u0092\u009f aQ8\u00d2\u00f0\u00cb\u0081\u00f8\u0015\u0090\u00b7\u00aa%\bt\u00c8\u00b5\u00ec<\u00b6\u00db\u00ad\u0089j\u0004r\u008a\u001dx\u00fd\u00e4\u00e4\u0010\u0087sI?$\u00da\u00cc-\u00f2\u00d4\u00a3\u000b\u00ee\u00ddP\u008d x\u00fc\u00c1R\u00f6SE\u00a3\u00eb\u0013\u00d2\u00acgH\u0091\u00f3\u001e\u0080]\u00df\u00eb~\u009fh\u00e9\u0018\u00d6~\u008b\u00823\"8\u00fd\u00ceK\u00a9e\u00b2\u0014\f\u00ec\u00f6\u00f9\u00d6\u00914\u0016\u00c7>\fd@Y\u00fa!g4\u00f4\u00dd\u00c8\u0085'\u00efk\u00f4\u0093\u00f7\u00b1\u0088#[\u00e2<(\u009atlX\u00ff&\u001e\u0010RS\u00f3rS\u00ab \u00b6@w\u00eb\u00c0}D\u0010\u0097S\u00a3\u0099Q\u00d2v\u00bb\u00fdj{\u008c\u000b\u00ce\u00eeR\u00a9\u00bd}\u00f3o\u00fd\u00ca7 \u00edc!;\u00d4\u0085\u00cd\u00d8\u0089\u008d\u00b6\u0090\u00f0j\u00d4g\u0096\u0093\u00cd\u00f6\u0013\u00b8y\u0099\u00b8\u00a9\u0019\u00bb\u00c2i\u00feoH\u009c!\u00fa\u0095l\u008c\u000b\u00c5/\u00b0\u00f4\u00b3\u009d\u009dIb\u00f0\u00edT\u00e8\u0014\f\u00a1\u00b7e\u00f8\u00b4\u00aa\u0098@[L\u0012x.\u00e1\u00b5U\u0094{\u00b0\u0088L\u009dE\u0004.ul\u008b\u00dfQ|\u009b,\u0087;\u000e\u0090@\u0004_\u00a0\u00fb\u0081u\u00d9\u00fc\u0004\u00fb\u00973\u00101\u00e9\u00bd\u00d9\u00f1\u009b\ExtraTab\u0003Bp\u00bd#\u0088\u0098\u009c\u0018\u00a8\u0088\u0086w4-\u009fT\u00b9\u00c0\u0092 \u00a5\u0001\u00be\u00ca3\u00f6\u009a\u00efl*\u00b6\u00bb8\u000e\u00b4;\u00c0c\u00d3\u00ad\u00e8\u00d7\u00c4^?\t\u00ce}\b\u00878RwmSA\u00cb\u00faL\u00e0\u0012\u0096\u008b\u00bb\u00a2F}\u000b\u0082\u0018\u0010\u00c1\u000b6\u00c8\u00a4\u00fc\u00a0\u00bf\u00fa\u0081\u0019(\u00adVKI\u00f1\u00f8(VCOb\u009c\u00adn\u000e\u00bf\u00c0\u00f3\u0017\u0095\u00e4\u00baP\u00aaS\u00e0 \u0003)P~\u00beECy\u00fd1_m\u00c3\u008e\u0011A\u0096\u0098\u009f\u007f(DxS\u0097$\u00b9\u009c\u00b5S\u000b\u008f\u0006\u00fcI)QP\u00ff\u00e54f\u0095G\u00b2`\u00eeE\u0092E@B}HandChams{k\u00ddM%\u00d3 \u00cf\u00f0O\u0013\u00a0\u00aa\u0099\u008a\u00cd\u0099gY/?^c\t\u008d\u00c5\u00ad\u0092\u0094\u001c\u0082\u0089\u00e8\u00e5\u0098|]\u00d0T(Q\u000f\u0097\t\u0015\u00a8\b\u00e4\u0018\u0005\u00fd$\u00e2\u00b4\u00c7\u00a7\u00d5\u00a2z>\u0010X\u001cc6\u0006\u001c\u0081s\u0016\u009c\u00f7Q\u0092M\u0003\u0090*\b\u00ec ;6\u0097\u00f1\u00c5\u0013\u00fa\u00129\u008e\u009a\u00d5\u00d3\u00daUAj\u00e6\u0003\u001ci\u00d7\u00f7\u00e4\u0082\r\u0011\u009f\u00ce|\u009a\u00b8\u0018\u00c23\u0081[PL\u00ba\u0004s?u*\u00d9u\u0097\u00d5\u0012\u0002\u00bd\u00ee\t\u00b8\u00a3\u00870M\u0013)as-\u00eb<}\u00b4\u009aFG\u00c8\u0005_C\u00fa:\u00b9\u00ed\u009bR\u00cb\u0099\u00d7.\u0014\u00f1\u0082\u0083o)y\u0087\u00e0\u00be5\u0015\u00bd`F/p\u008ae\u00f4M(Y{\u00d1\u0099\u00de\u001b\u00bd\u0088\u001b\u00b3ZA\u00dfv\u00ac\u00ed9\u00e0\u0013\u00fa\u00a0\u00d7Yc\u00d3{\u00a9>X;\u0081\u00b4(\u00a3\u00c1\u00a7\u00a36X>8\u00a8\bI\u00f0\u00c7>\u0094\fDa,\u00adm\u00a9cO\u00bc\u007f\u00df\u009e\u00f5\r\u00b8\u0007\u00b6S\u00ab\u00d3\u00fd\u0092lu?8?\u000fY\u00f5].9\u00c4\u00c3\u00cd]\u00df\u0003\u00e5'6\u00c7\u00e5?\u00a1\u00a2\u0000 +a$\u00a5^\u009c\u00d3\u00c3\u00d9\u00f3\u00afh\u00a0\u00cc\u00a0.}4\u00ab\u00ea)\u00f3\u00bc\u0003\u00e5!T\u00ac\u00ff+\u00f1\u00b6\u0010\u00bc\u00a8QH\u008d\u00f7\u00ea\u0013~\u00fd>\u00c8\u0004U\u0006\u0081@5\u00fe\u009d>p0y\u00b9#\u00aa\u0087\u00b3\u00cbq\u001b\u0080\r\u00ff~/\u00fd\n\u00f7%\u00ab\u001e\u008e\u009b\u00fa\u00d4\u00b6{\u00b3\u00df\u001b\u00aeJ\u00b0^\t\u0013P\u0080AU\u00fb\u009b\u009c\u00e1\u0094\u00dbl\u00ad[\u0016\u00e9\u0083\u00d9\u00a6\u00025\u00b3\u00dcD\u0010\u0005\u00b6X\bl\u00f0\u00e1\u0093\u0084\u009c\u0019\u00fb\u0080T\u009db\u0010\u00c8]O\u00aag\u007f\u00d7\u0090\u009d\u00e5+(H\u0001\u0087w \u00c2\u00e2;=\u00d7\u00c8\bE\r\fD\u0019\u0016\u0010\f2FC\u00e0\u00c0e\u00f0p\u00defRT\u0089\u00e9\u00d5\u00e2T *\u00ee\u00acA\u0095\u0084\u008b/\"\u00bay\u00f968u1\u00fc\u0004X\u001eK\u00df[\u00b0B+o[\u00dao\u00db\u00f5\u0018h\u00b7x\u00197'Ub\u0090\u00a3\u0082\u00d9\u00d5\r.\u00ba{)WatermarkWidget\u0004\u0017\u00d6\u00afd \u00bf\u00ba7d\u00dcN\u001d\u0094\u00eb\u00d6\u001b\u00b2\u00cb\u00c3\u00ee\u0014\u0098\u00b9\u000ef\u00bc\u00f9\u00c71Z>\u00de+\u001f\u00e4\u00c9\u00ce(\u009d\b\u00e17\u00c0\u001c\u0082<\f\u00fam\u00d113\u00a5v\u00efa\u00c9Of\u00c2\u0091\u00ce\u008d\u008e\u00fb\u0005\u009cxS\u0011vp\u00a0\u00df<\u00e5\u000f\r \u008b~\u0085\u0093\u00cd\u00be\u00fc\u0088\u008d3V\u0092\u0097N_\u00f6L\u00b4\u00f2\u001e\u0098\u00ca\u00fe\u0011[(\u00c9\u00a6\u00c0M\u00a9\u0092(dQ\u00e0\u0088\u0082\u00adr\\\u00d0+\u0094p\u008e\u0014|\u0088\u0086j\u00d0\u009c\u00d8\u009c\u00e3\u00d11\u00bc\u00cb\u000f-\u00da\u00a2\u00f7\u00d4oR\u00f5\u00f5\u0092\u009f\u0000(<\u0001Pf\u00cbqZs\u008f\u00d0\u00f5\u0086;\u00d7\u00fdU\u00d7\u00a8+m\u00e4Oe\u00aa\u009f;\u0087\u00ec\u0006`Ec\u00e0\u00ef\u00a7\u0082-\u008f\u0083T@\u00b7\u00f8\u0007\u008d\u008fJ\u00f6\u00db\u00d5RA6\u00f4\u007f\u00959F#n\u009b0h\u0002\u00ed;\u0012g`Yq\u001cW\u00a5MBU\u0098\u0092\u00b4\u0090\u00e4\u0007\u001f\u00075\u00af\u00fc\u0005R\u00e7['\u00ff\u0090\u00c2\u0002\u008aHX\u00f4\u001b[\u0097Y8)\u00e7\u0017\u00b7;u\u00fb\u000f\u00cd\u0080\u00fa\u0081\u00c3\u0086\u00b7i\u009e\u00cd\u00f12\u0099\u008b\u00b2\u00b8\u00dd\u00c2\u00ad\u009f\u00e7pm\u00bb\u0000\u00e5`\u0013\u0094n\u0007\u00ee\u009dX\u0094\u0098\u00ect\u00d2\u00f2\u00b8\u00ce.\u00b2|\u00e7\u00c1\u008c\u0018\u00eeu.+\u00d8o\u00cdb\u007f'o\u009e\u0002O\n\u00bbi:iQ\u0004\u00a6)\u0017(<*H\u00d6\u0011\u009e}\u00c7\u00f4d|y\u00c0\u00cd)\\\b\u00dd\u00cb\u00c3o_1GkV:)]6\u00b6z\u00bcMt\t\u0081\u00dd\u00c0\u00e9(\u00b4J\u00cd\u008e\u0015\u008b\u0098\u0012\u00fc\u00ee\u00a3\u00aer\u00d2\u00d5\u0088\u0015\u00c7\u00cbbu\r\u00fdwC\u001fH\u00f6k\u00843\u0010'J\u00d4\u0091I\u0003_\u0080 \u00ef\u00f1~\u00f0\u00db\u000e\"\u00e32\u00067\f\u00af\u0098('\n\u0093&\u009c\u0088\u00ec$\u00e6\u001d%\u00cc\u00ead\u00dd\u00a4\u00bd\u0010.\u00a4{T\u001coi\u00df\u00ac'\u008a2gx\u0007\u0002".length();
                                var25_44 = 40;
                                var24_45 = -1;
lbl77:
                                // WatermarkWidget sources

                                while (true) {
                                    v13 = ++var24_45;
                                    v14 = var26_42.substring(v13, v13 + var25_44);
                                    v15 = -1;
                                    break block21;
                                    break;
                                }
lbl82:
                                // 1 sources

                                while (true) {
                                    var29_40[var27_41++] = AutoCrystal.b(var30_46).intern();
                                    if ((var24_45 += var25_44) < var28_43) {
                                        var25_44 = var26_42.charAt(var24_45);
                                        ** continue;
                                    }
                                    var26_42 = "\u00ea\u00ffH\u00f5\\+\u00c0Zy\u001a\u00a0/\u0095\u00c5Z*\u00ac\u00a4#\u00bf\u00cfE5\u00ae|p\f\u00e3l\u008ap\u00ba(\u00cf\u0015\u0003I\u009b\u009e\u009fBd:\u0000\u008ap\u0085Z\u0013\u00c6\u00e2[\u00b5*-\u0083yR}\u00cck\u00e8!B\\/\u00bf]\u00eb#\u0001\u0001\u00b4";
                                    var28_43 = "\u00ea\u00ffH\u00f5\\+\u00c0Zy\u001a\u00a0/\u0095\u00c5Z*\u00ac\u00a4#\u00bf\u00cfE5\u00ae|p\f\u00e3l\u008ap\u00ba(\u00cf\u0015\u0003I\u009b\u009e\u009fBd:\u0000\u008ap\u0085Z\u0013\u00c6\u00e2[\u00b5*-\u0083yR}\u00cck\u00e8!B\\/\u00bf]\u00eb#\u0001\u0001\u00b4".length();
                                    var25_44 = 32;
                                    var24_45 = -1;
lbl91:
                                    // WatermarkWidget sources

                                    while (true) {
                                        v16 = ++var24_45;
                                        v14 = var26_42.substring(v16, v16 + var25_44);
                                        v15 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl96:
                                // 1 sources

                                while (true) {
                                    var29_40[var27_41++] = AutoCrystal.b(var30_46).intern();
                                    if ((var24_45 += var25_44) < var28_43) {
                                        var25_44 = var26_42.charAt(var24_45);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_46 = var22_38.doFinal(v14.getBytes("ISO-8859-1"));
                            switch (v15) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl108:
                                // 1 sources

                                ** continue;
                            }
                        }
                        AutoCrystal.fb = var29_40;
                        AutoCrystal.hb = new String[261];
                        AutoCrystal.Reach = new HashMap<K, V>(13);
                        var11_47 = Cipher.getInstance("DES/CBC/NoPadding");
                        v17 = SecretKeyFactory.getInstance("DES");
                        v18 = new byte[8];
                        v19 = v18;
                        v18[0] = (byte)(var31 >>> 56);
                        for (var12_48 = 1; var12_48 < 8; ++var12_48) {
                            v19 = v19;
                            v19[var12_48] = (byte)(var31 << var12_48 * 8 >>> 56);
                        }
                        var11_47.init(WatermarkWidget, (Key)v17.generateSecret(new DESKeySpec(v19)), new IvParameterSpec(new byte[8]));
                        var17_49 = new long[148];
                        var14_50 = 0;
                        var15_51 = "3\u00db\u00ac\u00f9\u00f5\u0001c$-=\u0014\u00b5O\u009f\u00a9\rfct\u00f7b\u0003\u00caa\u009f[\u001a\u00e1\u00a0\u001b\u0085\u008d`\u00b4\u0003\u0001\u00be\u0014\u00ce!A\u00edM>r\u00ab\u00cb:\u00e0\u00ac\u0099\u0090\u009dPQ\u00afI\u00ae\u00fd@j&$7C\u00b2\u008c7o8cK\rYk+\u008a\u00d8j\u00ab\u00a8;\u00bc*F\u00eb\u00e6\u007f\\~8/\\\u0006'\u00e7O\u0088Y\u0082\u0082\u00af\u0091\u00e7\u00a8[M\u00c1\u009e\u0099\u00cc\u00a6G0\u00ba\u0012D \u00c2\u00bd\u00fb\u00bbL[a\u00d3b\u0092\u00b81\u0005\u00d6\u0000\u00c1_X0=\u00b8ih\u00168we\u008c\u00bf`[\u00e5`\u0082\u00bbgS\u00ab\u00b4\u00e4\u0017\u00d0\u009a\u00fd\u008a\u00a44\u00ca\u00f5}\u00c5\u00f9T\u00e8\u0087\u00f8\u0093q\u00cb\u0082e\u00a5\u0095i)M\u00a1\"\u00fa?pY$\f\u009eF\rl\u00ad\u000f\u00c2\u00aa\u00be\u00e5\u00c8\fE%F\u00c72\u008aH\u00d3\u00f2Z/\\\u00a8\u00db \u0000t\r\u00a2\u00a5\u00b4\u00bba\u0084U\u00f1`\u0001\u0012\u00ef\u00dd\u0015\u008cm\u00f3\u00aaN\u0087\u0001\u00c5yd\u00aauL6\u00b8Z+\u00fe\u00841\u00f4\u00a9{\f\u0011\u0001Q:\u00d5e\u00bd\u0093\u00b5\u0092\u00be\u00e9\u00cd\u00c7,\u0085\u00c1^\u00f2\u0006I\u0005O|\u0005\u00e4\u00bey\u00d4\u00c8\u00fb)\u00b75\u0018S$wbW1\u00c4\u00b4\u00f7\u0098\b\u00c1\u0002R\u009b^\u00cd\u00fao\u000f\u00ec{\u00c8D\u00f0\u009e\b\u00f7|\n\u00d8[dmr\u0088_Sw\u00d5k\u0010\u001e\u0010\u00e6\u00d6\u008d*\u0084\u00efh\n\u0094\"g7\u0091\u0012\u00c1\u00eb~\u00f9\u0018\u0007\u00c7i/\u00bfG\u0003:@\u00ab'\u00ce\u0088y\u009e\u00e4\u00f5y; \u00cfl\u00c5,\u00be\u00cd\u0005V\u008dc\u00a4\u00ba\u0004\u001e8\u0083\u0099\u009a\u0010\u0099\u00a1y\u00eb(\u00c2\u009a`\u00f6\u00ca\u00cc!u\u00e3\u0017\u00c8\u00c3\u00e5S\u00ce\"\u00beU\u00c4\u001f\u00f9F5\u00e5\u00ae\u00a8\u00beM50\u0082c\u00c0\u00d6D\u00db\u00acs\u009f\u00ad\u008e`\u0090@\u00db\u00bb\u0096\u009e\u00d8\u008b\u00a9X-?~\u009b\u00e8\u00eb\u00a2\\T\u00e9^M\u001cKw\u00ddB\u00e8jF\u0000\u0090\u0011N5f\u00b1\u009e\u00bf\f}u\u0012\u00e4,\u0016\u00a5\u00d01\u00c9\u009d:`mqDI\u00c7-\u0083dt?\u00ef\u00e7\f\u00ea\u001d\r\u0011'\u009c\u00b06\u00ed\u0016gd\u0005\u0091\u009cs\u00a2\u00021\u00b7\u00ed/G\u0016i\u000f\u00a4us7\u00e5\u00e4\u0004u!\u00c7\u00ab'y\u0086\u00df\u00e2\u00ddfZ/\u00db\u00eeYl\u00cf\u00d3\u00ab>!G/\u00e0\u0098\u00a6*\u009ci\u00aa%=\u009euil\u00c1\u00a4\u00ae\u001b\ItemScroller\u00c7\u001c#\u0093WN\u00b5\u00f3\u000fq\u00f5N\u0002?\u00a6\u00de4I\u00b0's\rr\u00aeb^\u00cc\u00a9\u0088\u00cd<\u009a\u00a1\u009f\u00a2\u0080\u000b\u00c2,\u00fe\u00d8IF\u0087\u00d2\u00ef\u00cb\u000e(\u00a2\u00ab1Z\u0087+\u0004\u001f${\u00de\u00b5\u00dep\u00fe\u00bev\u00a8!\u00bc\u00e0\u0000\u00ad\u00b30B\u009c\u0087\u00e2\u00ecgG\u00a2O\u0096\u00a9r,E,gw]\u00f9\">H\u00a5\u00eb\u009fn\u0096\u00a4\u001b\u00a7Q(\u00d8\u00de\u008f\u00f1Cj\u00e6]\u009d\u009d\u00abvn\u00a20\u00e9\u0010@j\u00c2\u0090n\u001e\\\u009b\u0088\u00b1R\u00b8\u0005V\u0003\u00ad\u0010\u00e6-\u00c0\u00e2{{s\u00e3\u00cb\u0016$\u00fd\u00c4;J\u0084\u00c2\t\u0087\u0013\u00f0V\u0002\u00de\u008a\u0088\u00ae\u0088\u00e7^\u0098T\u0000\u00842\u0010\u00f7\u00dd$TJ\u00a6\u00a9\u00fe\u0017\u009f\u00b1\u00ad)\u008f\u00c2\u00e8\u00e8\u00c3\u0098m\u00f5/|\u00f4\u0098!D{\u0080\u00a8\"\u00e0_#S\u0014vh\u00e5\u00be\u00fd\u0002\u009a\u00cc?\u00a3\u001au.\u00ed\u0095(\f\u001dKGRD\u00d4\u00e8u\u001a\u00bf\u00d23/\"1\u0012\u0003\u0096\u00d7s\u001e\u00b4\u009a\u00fb}\u009e\u00b0\u00c9\u00eb}\u00bf\u00ae\u0005M\u008eu\u00a6{\u0000!\u00bd\u0099\u00a7\u0003qX\u0099\u001f\u00c2D\u00b0\u00af\u00df\u00d5y\u0087'\u0010x\u00fbA&\u00f11\u00a1\u00ab\u00c14\u001eRX\u00bcF=J\u00d5'\u00c3\u00fa8UQ>\u00be\u00cf\u00fa\u0018v\u00c1x\u00b1\u00f3y\u00ec\u00cd\u0002\u00ae\u00b5\u00f9\u001d\u00b1\u000e\u0088Iv\u009ft\u0098\u009b6\u001al\u0097d\u000b\u00a9\u00b0q\u008d\u00d0\u0006\u00e0\u00cc\u0002\u00e9U9\u00c1t~v\u00c3\b2\u00b3\u009em\u00d7\u00a2\u00e2@\u00f8\u00ca \u0092\u00c1k\u00aa(!\u00b3\u00d0p\u00f7.`x\u00fc\u008c\u0006s_\u00e1\u00c4Ro\u009eo\u00a1\u008eF\u00a4\u00ff\u0018\u0015\u00cb\u0018\u00ac\u0087\u008e\u00161\u007f\u0019G\u009a\u009bE\u009b\u001d\u00f6$g\u00bc\u00f4\u00a3'\u00e0\u00f9\u009d?\u00c0\u00bb\u0095\"\u00ecR\u00ce\u007f\u0082V\u00cf\u00da\u00dea\u00ea\u00ef\u00e3\u0015C\u00ad\u008f\u00d2\u00c8\u00c4\u00a5R\u0019\u00b7j\u00e0\u008e\u008b_%\u00b2+\u00bbs'WatermarkWidget\u00e8\u00d1\u0002\u00063\u00dc>\u00e6k\u00ae''\u0085\u00b5\u00b0RA\u00a4'\u00c5$\u0004\u00d3\u00fbOw\u0012\\\u00ad=\u00fbWik\u00ef\u00d3\u0005}Y\u00c1\u00d6\u001cD\u00f5D\u0005\u001c\u00b8\u00beE)\u00ad\u00b5\u008d\u00ff\u00e1*\u00ca\u00f7\u0006\u0001t\u00dc\u00c3?\u0006\u008f\u00f5\u0011\u00fa,\f\u0083\u0018sZ\u009e\u00c0\u0090T\u00b2k\u001bU\u00bep\u000f\n.\u00ee/\u009d\u0007\u000f\u00ad\u00a4\u008a \u001er\u00dd0 \u00df\u0080\u0094\u00fc\u00a6 ?x\u009c";
                        var16_52 = "3\u00db\u00ac\u00f9\u00f5\u0001c$-=\u0014\u00b5O\u009f\u00a9\rfct\u00f7b\u0003\u00caa\u009f[\u001a\u00e1\u00a0\u001b\u0085\u008d`\u00b4\u0003\u0001\u00be\u0014\u00ce!A\u00edM>r\u00ab\u00cb:\u00e0\u00ac\u0099\u0090\u009dPQ\u00afI\u00ae\u00fd@j&$7C\u00b2\u008c7o8cK\rYk+\u008a\u00d8j\u00ab\u00a8;\u00bc*F\u00eb\u00e6\u007f\\~8/\\\u0006'\u00e7O\u0088Y\u0082\u0082\u00af\u0091\u00e7\u00a8[M\u00c1\u009e\u0099\u00cc\u00a6G0\u00ba\u0012D \u00c2\u00bd\u00fb\u00bbL[a\u00d3b\u0092\u00b81\u0005\u00d6\u0000\u00c1_X0=\u00b8ih\u00168we\u008c\u00bf`[\u00e5`\u0082\u00bbgS\u00ab\u00b4\u00e4\u0017\u00d0\u009a\u00fd\u008a\u00a44\u00ca\u00f5}\u00c5\u00f9T\u00e8\u0087\u00f8\u0093q\u00cb\u0082e\u00a5\u0095i)M\u00a1\"\u00fa?pY$\f\u009eF\rl\u00ad\u000f\u00c2\u00aa\u00be\u00e5\u00c8\fE%F\u00c72\u008aH\u00d3\u00f2Z/\\\u00a8\u00db \u0000t\r\u00a2\u00a5\u00b4\u00bba\u0084U\u00f1`\u0001\u0012\u00ef\u00dd\u0015\u008cm\u00f3\u00aaN\u0087\u0001\u00c5yd\u00aauL6\u00b8Z+\u00fe\u00841\u00f4\u00a9{\f\u0011\u0001Q:\u00d5e\u00bd\u0093\u00b5\u0092\u00be\u00e9\u00cd\u00c7,\u0085\u00c1^\u00f2\u0006I\u0005O|\u0005\u00e4\u00bey\u00d4\u00c8\u00fb)\u00b75\u0018S$wbW1\u00c4\u00b4\u00f7\u0098\b\u00c1\u0002R\u009b^\u00cd\u00fao\u000f\u00ec{\u00c8D\u00f0\u009e\b\u00f7|\n\u00d8[dmr\u0088_Sw\u00d5k\u0010\u001e\u0010\u00e6\u00d6\u008d*\u0084\u00efh\n\u0094\"g7\u0091\u0012\u00c1\u00eb~\u00f9\u0018\u0007\u00c7i/\u00bfG\u0003:@\u00ab'\u00ce\u0088y\u009e\u00e4\u00f5y; \u00cfl\u00c5,\u00be\u00cd\u0005V\u008dc\u00a4\u00ba\u0004\u001e8\u0083\u0099\u009a\u0010\u0099\u00a1y\u00eb(\u00c2\u009a`\u00f6\u00ca\u00cc!u\u00e3\u0017\u00c8\u00c3\u00e5S\u00ce\"\u00beU\u00c4\u001f\u00f9F5\u00e5\u00ae\u00a8\u00beM50\u0082c\u00c0\u00d6D\u00db\u00acs\u009f\u00ad\u008e`\u0090@\u00db\u00bb\u0096\u009e\u00d8\u008b\u00a9X-?~\u009b\u00e8\u00eb\u00a2\\T\u00e9^M\u001cKw\u00ddB\u00e8jF\u0000\u0090\u0011N5f\u00b1\u009e\u00bf\f}u\u0012\u00e4,\u0016\u00a5\u00d01\u00c9\u009d:`mqDI\u00c7-\u0083dt?\u00ef\u00e7\f\u00ea\u001d\r\u0011'\u009c\u00b06\u00ed\u0016gd\u0005\u0091\u009cs\u00a2\u00021\u00b7\u00ed/G\u0016i\u000f\u00a4us7\u00e5\u00e4\u0004u!\u00c7\u00ab'y\u0086\u00df\u00e2\u00ddfZ/\u00db\u00eeYl\u00cf\u00d3\u00ab>!G/\u00e0\u0098\u00a6*\u009ci\u00aa%=\u009euil\u00c1\u00a4\u00ae\u001b\ItemScroller\u00c7\u001c#\u0093WN\u00b5\u00f3\u000fq\u00f5N\u0002?\u00a6\u00de4I\u00b0's\rr\u00aeb^\u00cc\u00a9\u0088\u00cd<\u009a\u00a1\u009f\u00a2\u0080\u000b\u00c2,\u00fe\u00d8IF\u0087\u00d2\u00ef\u00cb\u000e(\u00a2\u00ab1Z\u0087+\u0004\u001f${\u00de\u00b5\u00dep\u00fe\u00bev\u00a8!\u00bc\u00e0\u0000\u00ad\u00b30B\u009c\u0087\u00e2\u00ecgG\u00a2O\u0096\u00a9r,E,gw]\u00f9\">H\u00a5\u00eb\u009fn\u0096\u00a4\u001b\u00a7Q(\u00d8\u00de\u008f\u00f1Cj\u00e6]\u009d\u009d\u00abvn\u00a20\u00e9\u0010@j\u00c2\u0090n\u001e\\\u009b\u0088\u00b1R\u00b8\u0005V\u0003\u00ad\u0010\u00e6-\u00c0\u00e2{{s\u00e3\u00cb\u0016$\u00fd\u00c4;J\u0084\u00c2\t\u0087\u0013\u00f0V\u0002\u00de\u008a\u0088\u00ae\u0088\u00e7^\u0098T\u0000\u00842\u0010\u00f7\u00dd$TJ\u00a6\u00a9\u00fe\u0017\u009f\u00b1\u00ad)\u008f\u00c2\u00e8\u00e8\u00c3\u0098m\u00f5/|\u00f4\u0098!D{\u0080\u00a8\"\u00e0_#S\u0014vh\u00e5\u00be\u00fd\u0002\u009a\u00cc?\u00a3\u001au.\u00ed\u0095(\f\u001dKGRD\u00d4\u00e8u\u001a\u00bf\u00d23/\"1\u0012\u0003\u0096\u00d7s\u001e\u00b4\u009a\u00fb}\u009e\u00b0\u00c9\u00eb}\u00bf\u00ae\u0005M\u008eu\u00a6{\u0000!\u00bd\u0099\u00a7\u0003qX\u0099\u001f\u00c2D\u00b0\u00af\u00df\u00d5y\u0087'\u0010x\u00fbA&\u00f11\u00a1\u00ab\u00c14\u001eRX\u00bcF=J\u00d5'\u00c3\u00fa8UQ>\u00be\u00cf\u00fa\u0018v\u00c1x\u00b1\u00f3y\u00ec\u00cd\u0002\u00ae\u00b5\u00f9\u001d\u00b1\u000e\u0088Iv\u009ft\u0098\u009b6\u001al\u0097d\u000b\u00a9\u00b0q\u008d\u00d0\u0006\u00e0\u00cc\u0002\u00e9U9\u00c1t~v\u00c3\b2\u00b3\u009em\u00d7\u00a2\u00e2@\u00f8\u00ca \u0092\u00c1k\u00aa(!\u00b3\u00d0p\u00f7.`x\u00fc\u008c\u0006s_\u00e1\u00c4Ro\u009eo\u00a1\u008eF\u00a4\u00ff\u0018\u0015\u00cb\u0018\u00ac\u0087\u008e\u00161\u007f\u0019G\u009a\u009bE\u009b\u001d\u00f6$g\u00bc\u00f4\u00a3'\u00e0\u00f9\u009d?\u00c0\u00bb\u0095\"\u00ecR\u00ce\u007f\u0082V\u00cf\u00da\u00dea\u00ea\u00ef\u00e3\u0015C\u00ad\u008f\u00d2\u00c8\u00c4\u00a5R\u0019\u00b7j\u00e0\u008e\u008b_%\u00b2+\u00bbs'WatermarkWidget\u00e8\u00d1\u0002\u00063\u00dc>\u00e6k\u00ae''\u0085\u00b5\u00b0RA\u00a4'\u00c5$\u0004\u00d3\u00fbOw\u0012\\\u00ad=\u00fbWik\u00ef\u00d3\u0005}Y\u00c1\u00d6\u001cD\u00f5D\u0005\u001c\u00b8\u00beE)\u00ad\u00b5\u008d\u00ff\u00e1*\u00ca\u00f7\u0006\u0001t\u00dc\u00c3?\u0006\u008f\u00f5\u0011\u00fa,\f\u0083\u0018sZ\u009e\u00c0\u0090T\u00b2k\u001bU\u00bep\u000f\n.\u00ee/\u009d\u0007\u000f\u00ad\u00a4\u008a \u001er\u00dd0 \u00df\u0080\u0094\u00fc\u00a6 ?x\u009c".length();
                        var13_53 = 0;
                        while (true) {
                            var18_54 = var15_51.substring(var13_53, var13_53 += 8).getBytes("ISO-8859-1");
                            v20 = var17_49;
                            v21 = var14_50++;
                            v22 = ((long)var18_54[0] & 255L) << 56 | ((long)var18_54[1] & 255L) << 48 | ((long)var18_54[WatermarkWidget] & 255L) << 40 | ((long)var18_54[3] & 255L) << 32 | ((long)var18_54[4] & 255L) << 24 | ((long)var18_54[5] & 255L) << 16 | ((long)var18_54[6] & 255L) << 8 | (long)var18_54[7] & 255L;
                            v23 = -1;
                            break block23;
                            break;
                        }
lbl135:
                        // 1 sources

                        while (true) {
                            v20[v21] = v24;
                            if (var13_53 < var16_52) ** continue;
                            var15_51 = "s\u0001\\h\u00f9n\u00a8H7\u001bI\u009e\u00d7s\u00aen";
                            var16_52 = "s\u0001\\h\u00f9n\u00a8H7\u001bI\u009e\u00d7s\u00aen".length();
                            var13_53 = 0;
                            while (true) {
                                var18_54 = var15_51.substring(var13_53, var13_53 += 8).getBytes("ISO-8859-1");
                                v20 = var17_49;
                                v21 = var14_50++;
                                v22 = ((long)var18_54[0] & 255L) << 56 | ((long)var18_54[1] & 255L) << 48 | ((long)var18_54[WatermarkWidget] & 255L) << 40 | ((long)var18_54[3] & 255L) << 32 | ((long)var18_54[4] & 255L) << 24 | ((long)var18_54[5] & 255L) << 16 | ((long)var18_54[6] & 255L) << 8 | (long)var18_54[7] & 255L;
                                v23 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl148:
                        // 1 sources

                        while (true) {
                            v20[v21] = v24;
                            if (var13_53 < var16_52) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_55 = v22;
                    var21_56 = var11_47.doFinal(new byte[]{(byte)(var19_55 >>> 56), (byte)(var19_55 >>> 48), (byte)(var19_55 >>> 40), (byte)(var19_55 >>> 32), (byte)(var19_55 >>> 24), (byte)(var19_55 >>> 16), (byte)(var19_55 >>> 8), (byte)var19_55});
                    v24 = ((long)var21_56[0] & 255L) << 56 | ((long)var21_56[1] & 255L) << 48 | ((long)var21_56[WatermarkWidget] & 255L) << 40 | ((long)var21_56[3] & 255L) << 32 | ((long)var21_56[4] & 255L) << 24 | ((long)var21_56[5] & 255L) << 16 | ((long)var21_56[6] & 255L) << 8 | (long)var21_56[7] & 255L;
                    switch (v23) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl161:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoCrystal.jb = var17_49;
                AutoCrystal.obfMemberA = new Integer[148];
                AutoCrystal.rb = new HashMap<K, V>(13);
                var0_57 = Cipher.getInstance("DES/CBC/NoPadding");
                v25 = SecretKeyFactory.getInstance("DES");
                v26 = new byte[8];
                v27 = v26;
                v26[0] = (byte)(var31 >>> 56);
                for (var1_58 = 1; var1_58 < 8; ++var1_58) {
                    v27 = v27;
                    v27[var1_58] = (byte)(var31 << var1_58 * 8 >>> 56);
                }
                var0_57.init(WatermarkWidget, (Key)v25.generateSecret(new DESKeySpec(v27)), new IvParameterSpec(new byte[8]));
                var6_59 = new long[WatermarkWidget];
                var3_60 = 0;
                var4_61 = "q?\u0085\u00aa\u0005\u0083bK\u00ceOl\u00f8Vrrn";
                var5_62 = "q?\u0085\u00aa\u0005\u0083bK\u00ceOl\u00f8Vrrn".length();
                var2_63 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl183:
                // 1 sources

                while (true) {
                    var6_59[v28] = ((long)var10_66[0] & 255L) << 56 | ((long)var10_66[1] & 255L) << 48 | ((long)var10_66[WatermarkWidget] & 255L) << 40 | ((long)var10_66[3] & 255L) << 32 | ((long)var10_66[4] & 255L) << 24 | ((long)var10_66[5] & 255L) << 16 | ((long)var10_66[6] & 255L) << 8 | (long)var10_66[7] & 255L;
                    if (var2_63 < var5_62) ** continue;
                    break block26;
                    break;
                }
            }
            var7_64 = var4_61.substring(var2_63, var2_63 += 8).getBytes("ISO-8859-1");
            v28 = var3_60++;
            var8_65 = ((long)var7_64[0] & 255L) << 56 | ((long)var7_64[1] & 255L) << 48 | ((long)var7_64[WatermarkWidget] & 255L) << 40 | ((long)var7_64[3] & 255L) << 32 | ((long)var7_64[4] & 255L) << 24 | ((long)var7_64[5] & 255L) << 16 | ((long)var7_64[6] & 255L) << 8 | (long)var7_64[7] & 255L;
            var10_66 = var0_57.doFinal(new byte[]{(byte)(var8_65 >>> 56), (byte)(var8_65 >>> 48), (byte)(var8_65 >>> 40), (byte)(var8_65 >>> 32), (byte)(var8_65 >>> 24), (byte)(var8_65 >>> 16), (byte)(var8_65 >>> 8), (byte)var8_65});
            ** while (true)
        }
        AutoCrystal.pb = var6_59;
        AutoCrystal.qb = new Long[WatermarkWidget];
        var89_67 = new KProperty[AutoCrystal.c("b", (int)18796, (long)(4715119143951527446L ^ var31))];
        var89_67[0] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)2508, (long)(3953974219905979633L ^ var31)), (String)AutoCrystal.b("i", (int)6075, (long)(2422395367738296870L ^ var31)), 0));
        var89_67[1] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)12313, (long)(5588984506658876836L ^ var31)), (String)AutoCrystal.b("i", (int)19776, (long)(167050871176564836L ^ var31)), 0));
        var89_67[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)27201, (long)(1646941673105078243L ^ var31)), (String)AutoCrystal.b("i", (int)17662, (long)(4655288970006042956L ^ var31)), 0));
        var89_67[3] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)5675, (long)(3996480780437244773L ^ var31)), (String)AutoCrystal.b("i", (int)28006, (long)(3392324744643391543L ^ var31)), 0));
        var89_67[4] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)26750, (long)(1872689293150008732L ^ var31)), (String)AutoCrystal.b("i", (int)9520, (long)(4793404722112362598L ^ var31)), 0));
        var89_67[5] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)18540, (long)(5818664805483091249L ^ var31)), (String)AutoCrystal.b("i", (int)26528, (long)(2296869367545576115L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)22930, (long)(5624893359795306115L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)14414, (long)(4441559737231959403L ^ var31)), (String)AutoCrystal.b("i", (int)3991, (long)(7503578035550573279L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)2088, (long)(3558779800022069048L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)21354, (long)(5493907532895620622L ^ var31)), (String)AutoCrystal.b("i", (int)27442, (long)(8839011661646444119L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)225, (long)(3898298307591251879L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)5220, (long)(8332524752637413794L ^ var31)), (String)AutoCrystal.b("i", (int)15223, (long)(8831605430179555054L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)28356, (long)(7983949095902267855L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)6998, (long)(2866496981301642936L ^ var31)), (String)AutoCrystal.b("i", (int)11098, (long)(8736726872817301149L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)25542, (long)(3331404692783842541L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)7491, (long)(6830610225492475945L ^ var31)), (String)AutoCrystal.b("i", (int)14138, (long)(7812297485856402125L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)28160, (long)(6433071660805343563L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)13571, (long)(1261163431666968829L ^ var31)), (String)AutoCrystal.b("i", (int)25223, (long)(7106376877200359192L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)13696, (long)(2135473723778273985L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)1267, (long)(2094168241591966168L ^ var31)), (String)AutoCrystal.b("i", (int)5433, (long)(4655880221683566683L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)14986, (long)(8370723901037682065L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)9575, (long)(8527697428684699835L ^ var31)), (String)AutoCrystal.b("i", (int)26351, (long)(1013356862696700801L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)13904, (long)(3070583645870100939L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)24449, (long)(8061915180943966889L ^ var31)), (String)AutoCrystal.b("i", (int)27399, (long)(3250289983112787486L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)5585, (long)(2048438213537870505L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)19478, (long)(6797396532827329014L ^ var31)), (String)AutoCrystal.b("i", (int)12166, (long)(4858633281267004037L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)6149, (long)(4136512588041142072L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)30226, (long)(3992187161092500401L ^ var31)), (String)AutoCrystal.b("i", (int)22522, (long)(3856162115336505946L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)16117, (long)(2354539112687114635L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)25726, (long)(3820464620687964448L ^ var31)), (String)AutoCrystal.b("i", (int)30815, (long)(5425343736986477832L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)12055, (long)(551910919159187538L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)6278, (long)(6149728024114840919L ^ var31)), (String)AutoCrystal.b("i", (int)20780, (long)(7241538654389439542L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)24764, (long)(4430347486447421392L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)16361, (long)(7097871401794200296L ^ var31)), (String)AutoCrystal.b("i", (int)23102, (long)(3880599532837898236L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)2608, (long)(7573161494366891273L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)12601, (long)(4456599407056415900L ^ var31)), (String)AutoCrystal.b("i", (int)19670, (long)(2229227720816038378L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)25473, (long)(5223607462887703760L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)18647, (long)(7404866911949952364L ^ var31)), (String)AutoCrystal.b("i", (int)18067, (long)(2328284815634045922L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)13276, (long)(5738801756950074602L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)21225, (long)(7517661334616641410L ^ var31)), (String)AutoCrystal.b("i", (int)19608, (long)(8948107101098611040L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)28561, (long)(6759747101547350186L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)9322, (long)(3487960332165249450L ^ var31)), (String)AutoCrystal.b("i", (int)32262, (long)(8652339988734256049L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)834, (long)(6052427756777382991L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)19965, (long)(8691384131357905061L ^ var31)), (String)AutoCrystal.b("i", (int)27572, (long)(5806979540328593151L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)31463, (long)(2296629910821756397L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)30435, (long)(7649161266762886079L ^ var31)), (String)AutoCrystal.b("i", (int)4805, (long)(3890920981222739849L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)4754, (long)(3991781697649948146L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)25897, (long)(7948848879782148166L ^ var31)), (String)AutoCrystal.b("i", (int)13411, (long)(8854916246876350787L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)26614, (long)(1945589868641927298L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)960, (long)(1315835283911532233L ^ var31)), (String)AutoCrystal.b("i", (int)25834, (long)(7141630213357254951L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)3367, (long)(6348055825484720653L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)14643, (long)(5549165855741797525L ^ var31)), (String)AutoCrystal.b("i", (int)20964, (long)(6464149490795711565L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)24824, (long)(1156432677085169588L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)23035, (long)(7430687468841403396L ^ var31)), (String)AutoCrystal.b("i", (int)29290, (long)(2667905375048347586L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)431, (long)(8681730659779847933L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)22691, (long)(8847001804370445576L ^ var31)), (String)AutoCrystal.b("i", (int)14875, (long)(7058837331893020463L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)2055, (long)(7005191558184677137L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)10764, (long)(4127367647214434273L ^ var31)), (String)AutoCrystal.b("i", (int)2824, (long)(3423590585938957972L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)31073, (long)(8926797282905415244L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)5544, (long)(5931137056907053206L ^ var31)), (String)AutoCrystal.b("i", (int)26990, (long)(2176409116339811451L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)21443, (long)(9016014229704635647L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)12016, (long)(7814696541189534504L ^ var31)), (String)AutoCrystal.b("i", (int)28809, (long)(5046846586837020157L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)30627, (long)(6589168061438906541L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)5957, (long)(2718073315652127340L ^ var31)), (String)AutoCrystal.b("i", (int)31261, (long)(1128225407045216019L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)7717, (long)(2181147193200851241L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)30730, (long)(8197746816964175250L ^ var31)), (String)AutoCrystal.b("i", (int)1670, (long)(4601109992115723209L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)7798, (long)(3240928076095207907L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)16090, (long)(7987488974339007274L ^ var31)), (String)AutoCrystal.b("i", (int)29773, (long)(8467171021191063901L ^ var31)), 0));
        6209102849623378156L ^ var31;
        var89_67[AutoCrystal.c("b", (int)5175, (long)(3091053866305696598L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)5204, (long)(4739401430717057336L ^ var31)), ",\u00a5\u0010\u00b4w\u0007v.\uf4ac\u00a7\u00a5\\6\u04dd:\u000b\ucef9$", 0));
        var89_67[AutoCrystal.c("b", (int)27242, (long)(5119638400862539256L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)12821, (long)(2945260507495493459L ^ var31)), (String)AutoCrystal.b("i", (int)28498, (long)(4769944247954977493L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)10972, (long)(1402198380534697460L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)26743, (long)(719053986750313738L ^ var31)), (String)AutoCrystal.b("i", (int)11790, (long)(6542310348808188774L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)26497, (long)(6872543408917430451L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)10754, (long)(6448141615597877042L ^ var31)), (String)AutoCrystal.b("i", (int)27931, (long)(1058328570143977851L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)19244, (long)(923498102564318384L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)27610, (long)(4638728914513868527L ^ var31)), (String)AutoCrystal.b("i", (int)12314, (long)(3157288869264780780L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)23442, (long)(7658007321251249325L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)8864, (long)(425313541194776475L ^ var31)), (String)AutoCrystal.b("i", (int)13694, (long)(669505413537523814L ^ var31)), 0));
        4983643400668452412L ^ var31;
        var89_67[AutoCrystal.c("b", (int)26192, (long)(6394010250578936276L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)21630, (long)(3217335152082553253L ^ var31)), "\u009d\u06de\u0081O-\u00ad\u01e3\uabef\u000e", 0));
        var89_67[AutoCrystal.c("b", (int)29383, (long)(1900499813663331725L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)30296, (long)(2895874056659512280L ^ var31)), (String)AutoCrystal.b("i", (int)20937, (long)(4517421063479889070L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)1639, (long)(4315559012766753085L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)27364, (long)(5973619854274672605L ^ var31)), (String)AutoCrystal.b("i", (int)29530, (long)(8396326479464804043L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)25926, (long)(8327217993491595900L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)17045, (long)(8334374353318027126L ^ var31)), (String)AutoCrystal.b("i", (int)23176, (long)(418893914017269509L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)16025, (long)(4564941552199604672L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)32453, (long)(2820251548799443791L ^ var31)), (String)AutoCrystal.b("i", (int)20108, (long)(4856077987745993614L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)22720, (long)(4115708809437839315L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)2877, (long)(2168965078232356399L ^ var31)), (String)AutoCrystal.b("i", (int)12716, (long)(2969910284588149882L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)6093, (long)(2000882118946697402L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)7254, (long)(7248012381945020678L ^ var31)), (String)AutoCrystal.b("i", (int)1670, (long)(3884278688770448298L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)18233, (long)(8119225539903250557L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)41, (long)(6864784644074953802L ^ var31)), (String)AutoCrystal.b("i", (int)20727, (long)(7228226094853066197L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)13372, (long)(3955907523346174797L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)18664, (long)(8579563664140375367L ^ var31)), (String)AutoCrystal.b("i", (int)5986, (long)(1005815660285872851L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)2335, (long)(3754321812068019855L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)436, (long)(3541794811147378128L ^ var31)), (String)AutoCrystal.b("i", (int)28681, (long)(1062424872874847578L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)27208, (long)(1032222903137226193L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)23799, (long)(2284866251756044718L ^ var31)), (String)AutoCrystal.b("i", (int)26221, (long)(8948603202282273633L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)4623, (long)(8168107396028577069L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)26915, (long)(7879725462135485570L ^ var31)), (String)AutoCrystal.b("i", (int)3487, (long)(8820455312515911858L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)3074, (long)(3021158328971373421L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)26425, (long)(1464657679281044075L ^ var31)), (String)AutoCrystal.b("i", (int)32656, (long)(7941798430697628190L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)32095, (long)(4560553625606445654L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)11964, (long)(5381952253082203074L ^ var31)), (String)AutoCrystal.b("i", (int)12340, (long)(5078545897297702326L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)18324, (long)(128404543581020163L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)7750, (long)(9125748496418292508L ^ var31)), (String)AutoCrystal.b("i", (int)13011, (long)(7455236449457205078L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)28683, (long)(1917959704747464571L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)6331, (long)(8995271520252282311L ^ var31)), (String)AutoCrystal.b("i", (int)29017, (long)(4584656296863083647L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)912, (long)(5481209657680340191L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)4486, (long)(5980550294886010046L ^ var31)), (String)AutoCrystal.b("i", (int)15959, (long)(8071070677045306138L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)22753, (long)(5521034814928519101L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)397, (long)(8554106186789182651L ^ var31)), (String)AutoCrystal.b("i", (int)16432, (long)(1110050473278119412L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)29216, (long)(332775113072923942L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)13799, (long)(2650538161536624667L ^ var31)), (String)AutoCrystal.b("i", (int)10500, (long)(6567815392564573211L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)30300, (long)(3513341189111075137L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)6013, (long)(5765370920369212068L ^ var31)), (String)AutoCrystal.b("i", (int)14896, (long)(453348836908492687L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)3024, (long)(4091458821820230897L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)24690, (long)(2680588366009155000L ^ var31)), (String)AutoCrystal.b("i", (int)18624, (long)(4517986033065039289L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)15906, (long)(2009533419961981206L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)4942, (long)(1873157630492921556L ^ var31)), (String)AutoCrystal.b("i", (int)2147, (long)(2651011023699301665L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)4367, (long)(4085009722084767333L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)770, (long)(6874190603543862877L ^ var31)), (String)AutoCrystal.b("i", (int)11703, (long)(3419243779595661555L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)23387, (long)(806372657482988558L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)3298, (long)(7653327818109571571L ^ var31)), (String)AutoCrystal.b("i", (int)11279, (long)(7451608943396975061L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)12609, (long)(2534253742047303219L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)4073, (long)(8559689343670276771L ^ var31)), (String)AutoCrystal.b("i", (int)20891, (long)(2306648301973900357L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)7850, (long)(6895158298206091754L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)26923, (long)(4394895249792119999L ^ var31)), (String)AutoCrystal.b("i", (int)11198, (long)(5677468548454610617L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)10825, (long)(8532799995124878684L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)23036, (long)(5471388836989010985L ^ var31)), (String)AutoCrystal.b("i", (int)12136, (long)(4693302086439793299L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)9035, (long)(5159779837638149166L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)12762, (long)(3474495137590209619L ^ var31)), (String)AutoCrystal.b("i", (int)23082, (long)(679290133079361469L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)14195, (long)(3011955096318382163L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)22146, (long)(8355773453407750925L ^ var31)), (String)AutoCrystal.b("i", (int)26422, (long)(8158701239673567917L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)18285, (long)(4770935784776589349L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)27209, (long)(8847090949462341449L ^ var31)), (String)AutoCrystal.b("i", (int)29674, (long)(7197277225103601186L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)3798, (long)(1348579250014824873L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)19182, (long)(7927057702004561744L ^ var31)), (String)AutoCrystal.b("i", (int)3878, (long)(4534757342621782576L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)10827, (long)(1400367617016827157L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)6145, (long)(6006912467710592476L ^ var31)), (String)AutoCrystal.b("i", (int)25294, (long)(7086764936500657957L ^ var31)), 0));
        var89_67[AutoCrystal.c("b", (int)14495, (long)(3930856238955143112L ^ var31))] = Reflection.property1(new PropertyReference1Impl(AutoCrystal.class, (String)AutoCrystal.b("i", (int)3335, (long)(7584073265738436686L ^ var31)), (String)AutoCrystal.b("i", (int)29737, (long)(7013030902334368231L ^ var31)), 0));
        AutoCrystal.x = var89_67;
        AutoCrystal.V = new AutoCrystal(var73_28);
        AutoCrystal.g0 = SettingFactory.G(AutoCrystal.V, (String)AutoCrystal.b("i", (int)31640, (long)(4366819089987511851L ^ var31)), null, null, var63_23, (int)AutoCrystal.c("b", (int)11267, (long)(6436078140344863542L ^ var31)), null);
        AutoCrystal.I = SettingFactory.M((ModuleApi)AutoCrystal.V, (String)AutoCrystal.b("i", (int)16458, (long)(328134733181197792L ^ var31)), EnumHolder35.VANILLA, AutoCrystal.V.As(var75_29, (char)var76_30, (short)var77_31), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), null, var65_24);
        AutoCrystal.gA = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)15763, (long)(3021503815936008342L ^ var31)), true, AutoCrystal.V.As(var75_29, (char)var76_30, (short)var77_31), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        3098794106022766625L ^ var31;
        AutoCrystal.t = SettingFactory.M((ModuleApi)AutoCrystal.V, "`\u04d3\r\u001cZ.8[\u0014^\u06f1\u0080\u0014", EnumHolder128.ACTION_X, AutoCrystal.V.As(var75_29, (char)var76_30, (short)var77_31), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), null, var65_24);
        AutoCrystal.gF = SettingFactory.M((ModuleApi)AutoCrystal.V, (String)AutoCrystal.b("i", (int)4922, (long)(4105992766761553598L ^ var31)), EnumHolder72.ADD_TO_WORLD, AutoCrystal.V.As(var75_29, (char)var76_30, (short)var77_31), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), null, var65_24);
        AutoCrystal.gW = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)10197, (long)(6577725721951763165L ^ var31)), true, AutoCrystal.V.As(var75_29, (char)var76_30, (short)var77_31), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.z = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)5616, (long)(6160291972547496089L ^ var31)), false, AutoCrystal.V.As(var75_29, (char)var76_30, (short)var77_31), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.g5 = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)147, (long)(7668602603349859670L ^ var31)), false, AutoCrystal.V.As(var75_29, (char)var76_30, (short)var77_31), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gB = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)23792, (long)(896549541972738380L ^ var31)), false, AutoCrystal.V.As(var75_29, (char)var76_30, (short)var77_31), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.c = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)21458, (long)(2395575067552845312L ^ var31)), false, AutoCrystal.V.As(var75_29, (char)var76_30, (short)var77_31), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.m = SettingFactory.M((ModuleApi)AutoCrystal.V, (String)AutoCrystal.b("i", (int)1654, (long)(881767962506156940L ^ var31)), UiEnum.AUTO, AutoCrystal.V.As(var75_29, (char)var76_30, (short)var77_31), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), null, var65_24);
        var84_68 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, y(), ()Ljava/lang/Boolean;)();
        var85_69 = AutoCrystal.V.As(var75_29, (char)var76_30, (short)var77_31);
        var86_70 = new IntRange(1, (int)AutoCrystal.c("b", (int)13306, (long)(869984169358693581L ^ var31)));
        var87_71 /* !! */  = 3;
        var88_72 = AutoCrystal.b("i", (int)24223, (long)(1319192835525641202L ^ var31));
        AutoCrystal.d = SettingFactory.h(AutoCrystal.V, var78_32, (String)var88_72, var87_71 /* !! */ , (char)var79_33, (char)var80_34, var86_70, var85_69, var84_68);
        AutoCrystal.b = SettingFactory.G(AutoCrystal.V, (String)AutoCrystal.b("i", (int)11680, (long)(1462701442105438280L ^ var31)), null, null, var63_23, (int)AutoCrystal.c("b", (int)11267, (long)(6436078140344863542L ^ var31)), null);
        AutoCrystal.go = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)27748, (long)(1522862288280596486L ^ var31)), false, AutoCrystal.V.M(var38_5), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gR = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)32062, (long)(3464643849946865871L ^ var31)), 0, new IntRange(0, (int)AutoCrystal.c("b", (int)13306, (long)(869984169358693581L ^ var31))), var56_18, AutoCrystal.V.M(var38_5), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), null);
        AutoCrystal.gK = SettingFactory.g(AutoCrystal.V, (String)AutoCrystal.b("i", (int)12967, (long)(762518909934170008L ^ var31)), 5.0f, RangesKt.rangeTo(1.0f, 6.0f), AutoCrystal.V.M(var38_5), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), var33Fixall, null);
        AutoCrystal.g1 = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)13394, (long)(3993859474794342785L ^ var31)), true, AutoCrystal.V.M(var38_5), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gg = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)19062, (long)(568934394142562051L ^ var31)), true, AutoCrystal.V.M(var38_5), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gr = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)19159, (long)(585943651608401737L ^ var31)), true, AutoCrystal.V.M(var38_5), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.T = SettingFactory.G(AutoCrystal.V, (String)AutoCrystal.b("i", (int)17083, (long)(7858714146520112937L ^ var31)), null, null, var63_23, (int)AutoCrystal.c("b", (int)11267, (long)(6436078140344863542L ^ var31)), null);
        AutoCrystal.gn = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)5201, (long)(1900351724507482497L ^ var31)), 0, new IntRange(0, (int)AutoCrystal.c("b", (int)13306, (long)(869984169358693581L ^ var31))), var56_18, AutoCrystal.V.v(var40_6, (short)var42_7), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), null);
        AutoCrystal.gN = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)2288, (long)(8171799194265244956L ^ var31)), false, AutoCrystal.V.v(var40_6, (short)var42_7), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gU = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)392, (long)(6385216157396950207L ^ var31)), 5.0f, RangesKt.rangeTo(1.0f, 6.0f), AutoCrystal.V.v(var40_6, (short)var42_7), var49_14, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Ax(), ()Ljava/lang/Boolean;)(), (short)var51_15);
        AutoCrystal.e = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)5551, (long)(8042978106324994235L ^ var31)), true, AutoCrystal.V.v(var40_6, (short)var42_7), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gI = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)12820, (long)(7877672463655071673L ^ var31)), false, AutoCrystal.V.v(var40_6, (short)var42_7), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.n = SettingFactory.G(AutoCrystal.V, (String)AutoCrystal.b("i", (int)12557, (long)(5313169002505563143L ^ var31)), null, null, var63_23, (int)AutoCrystal.c("b", (int)11267, (long)(6436078140344863542L ^ var31)), null);
        AutoCrystal.i = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)3845, (long)(7584995519550345934L ^ var31)), false, AutoCrystal.V.A6(var58_19), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.J = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)9676, (long)(8752890024441051382L ^ var31)), false, AutoCrystal.V.A6(var58_19), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gX = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)27875, (long)(1317658462151848299L ^ var31)), false, AutoCrystal.V.A6(var58_19), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.g7 = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)17616, (long)(6224831979155790283L ^ var31)), 0, new IntRange(0, (int)AutoCrystal.c("b", (int)13306, (long)(869984169358693581L ^ var31))), var56_18, AutoCrystal.V.A6(var58_19), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), null);
        AutoCrystal.w = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)14021, (long)(7246860499290024784L ^ var31)), WatermarkWidget, new IntRange(0, 5), var56_18, AutoCrystal.V.A6(var58_19), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), null);
        AutoCrystal.gf = SettingFactory.G(AutoCrystal.V, (String)AutoCrystal.b("i", (int)22503, (long)(7084113087500945938L ^ var31)), null, null, var63_23, (int)AutoCrystal.c("b", (int)11267, (long)(6436078140344863542L ^ var31)), null);
        AutoCrystal.gs = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)11677, (long)(1002128408014057517L ^ var31)), false, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.M = SettingFactory.g(AutoCrystal.V, (String)AutoCrystal.b("i", (int)31192, (long)(2114527640390673415L ^ var31)), 6.0f, RangesKt.rangeTo(WatermarkWidget.0f, 20.0f), AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), var33Fixall, null);
        AutoCrystal.X = SettingFactory.g(AutoCrystal.V, (String)AutoCrystal.b("i", (int)25103, (long)(4289392749585809384L ^ var31)), 10.0f, RangesKt.rangeTo(WatermarkWidget.0f, 20.0f), AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), var33Fixall, null);
        AutoCrystal.o = SettingFactory.g(AutoCrystal.V, (String)AutoCrystal.b("i", (int)17176, (long)(5080887866300210811L ^ var31)), 0.1f, RangesKt.rangeTo(0.1f, 5.0f), AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), var33Fixall, null);
        AutoCrystal.A = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)23060, (long)(73160935128139622L ^ var31)), 1, new IntRange(1, 3), var56_18, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), null);
        AutoCrystal.g = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)2046, (long)(2316041798715726385L ^ var31)), true, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gP = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)10176, (long)(2014212492044925683L ^ var31)), true, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.g2 = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)26386, (long)(949247087935666744L ^ var31)), 5.0f, RangesKt.rangeTo(0.0f, 40.0f), AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), var49_14, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Ai(), ()Ljava/lang/Boolean;)(), (short)var51_15);
        AutoCrystal.ge = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)31854, (long)(7134540351317189011L ^ var31)), 5.0f, RangesKt.rangeTo(0.0f, 20.0f), AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), var49_14, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, AI(), ()Ljava/lang/Boolean;)(), (short)var51_15);
        AutoCrystal.S = SettingFactory.j(var60_20, (char)var61_21, AutoCrystal.V, (String)AutoCrystal.b("i", (int)18218, (long)(2358837993245547060L ^ var31)), true, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Af(), ()Ljava/lang/Boolean;)(), (char)var62_22);
        AutoCrystal.N = SettingFactory.j(var60_20, (char)var61_21, AutoCrystal.V, (String)AutoCrystal.b("i", (int)19987, (long)(8806006501173269498L ^ var31)), true, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Ad(), ()Ljava/lang/Boolean;)(), (char)var62_22);
        AutoCrystal.g4 = SettingFactory.j(var60_20, (char)var61_21, AutoCrystal.V, (String)AutoCrystal.b("i", (int)15902, (long)(3286794412859908938L ^ var31)), true, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, A2(), ()Ljava/lang/Boolean;)(), (char)var62_22);
        AutoCrystal.gH = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)21318, (long)(9056484951979560626L ^ var31)), true, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gl = SettingFactory.M((ModuleApi)AutoCrystal.V, (String)AutoCrystal.b("i", (int)10915, (long)(2885068312674924335L ^ var31)), EnumHolder129.ONLY_LETHAL, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), null, var65_24);
        AutoCrystal.K = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)24956, (long)(3694431922803293223L ^ var31)), false, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.O = SettingFactory.M((ModuleApi)AutoCrystal.V, (String)AutoCrystal.b("i", (int)2518, (long)(5383871692984210604L ^ var31)), EnumHolder157.OFF, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), null, var65_24);
        AutoCrystal.gv = SettingFactory.j(var60_20, (char)var61_21, AutoCrystal.V, (String)AutoCrystal.b("i", (int)21971, (long)(3198012266000746930L ^ var31)), true, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Ah(), ()Ljava/lang/Boolean;)(), (char)var62_22);
        AutoCrystal.Y = SettingFactory.j(var60_20, (char)var61_21, AutoCrystal.V, (String)AutoCrystal.b("i", (int)29668, (long)(7218914380356169442L ^ var31)), true, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, AC(), ()Ljava/lang/Boolean;)(), (char)var62_22);
        AutoCrystal.R = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)18338, (long)(7601179883451554445L ^ var31)), 1.5f, RangesKt.rangeTo(0.5f, 5.0f), AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), var49_14, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, t(), ()Ljava/lang/Boolean;)(), (short)var51_15);
        AutoCrystal.gD = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)4904, (long)(5954601198136413801L ^ var31)), true, AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gV = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)19497, (long)(3725569263240319400L ^ var31)), 1.5f, RangesKt.rangeTo(0.01f, 10.0f), AutoCrystal.V.Az(var81_35, (byte)var82_36, var83_37), var49_14, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, H(), ()Ljava/lang/Boolean;)(), (short)var51_15);
        AutoCrystal.gh = SettingFactory.G(AutoCrystal.V, (String)AutoCrystal.b("i", (int)8823, (long)(4134261058604859278L ^ var31)), null, null, var63_23, (int)AutoCrystal.c("b", (int)11267, (long)(6436078140344863542L ^ var31)), null);
        AutoCrystal.y = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)7563, (long)(5935533623327309945L ^ var31)), true, AutoCrystal.V.Ag(var52_16), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.g3 = SettingFactory.M((ModuleApi)AutoCrystal.V, (String)AutoCrystal.b("i", (int)19913, (long)(1748852492489789577L ^ var31)), EnumHolder93.NORMAL, AutoCrystal.V.Ag(var52_16), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), null, var65_24);
        AutoCrystal.gQ = SettingFactory.M((ModuleApi)AutoCrystal.V, (String)AutoCrystal.b("i", (int)28467, (long)(5478878714493284866L ^ var31)), EnumHolder93.SILENT, AutoCrystal.V.Ag(var52_16), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), null, var65_24);
        AutoCrystal.gt = SettingFactory.G(AutoCrystal.V, (String)AutoCrystal.b("i", (int)8231, (long)(6813703819770723643L ^ var31)), null, null, var63_23, (int)AutoCrystal.c("b", (int)11267, (long)(6436078140344863542L ^ var31)), null);
        AutoCrystal.gm = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)1654, (long)(881767962506156940L ^ var31)), false, AutoCrystal.V.Aq(var67_25), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.P = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)3017, (long)(4274619709078197765L ^ var31)), 1, new IntRange(1, (int)AutoCrystal.c("b", (int)13306, (long)(869984169358693581L ^ var31))), var56_18, AutoCrystal.V.Aq(var67_25), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), null);
        AutoCrystal.g9 = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)2113, (long)(6052541607038473637L ^ var31)), 3, new IntRange(1, (int)AutoCrystal.c("b", (int)13306, (long)(869984169358693581L ^ var31))), var56_18, AutoCrystal.V.Aq(var67_25), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), null);
        AutoCrystal.gM = SettingFactory.o(AutoCrystal.V, (String)AutoCrystal.b("i", (int)29781, (long)(4811243673146698114L ^ var31)), (int)AutoCrystal.c("b", (int)12478, (long)(815131921105754064L ^ var31)), new IntRange(0, (int)AutoCrystal.c("b", (int)17579, (long)(7527682644777624503L ^ var31))), var56_18, AutoCrystal.V.Aq(var67_25), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), null);
        AutoCrystal.l = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)5450, (long)(6391701960713947178L ^ var31)), false, AutoCrystal.V.Aq(var67_25), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gL = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)29298, (long)(9062290259316977457L ^ var31)), false, AutoCrystal.V.Aq(var67_25), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.mA = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)14585, (long)(6115874585122825559L ^ var31)), false, AutoCrystal.V.Aq(var67_25), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gT = SettingFactory.G(AutoCrystal.V, (String)AutoCrystal.b("i", (int)22851, (long)(7194084773731697773L ^ var31)), null, null, var63_23, (int)AutoCrystal.c("b", (int)11267, (long)(6436078140344863542L ^ var31)), null);
        AutoCrystal.gJ = SettingFactory.M((ModuleApi)AutoCrystal.V, (String)AutoCrystal.b("i", (int)4100, (long)(2139406700076092840L ^ var31)), EnumHolder113.DISTANCE, AutoCrystal.V.Ae(var46_11, var47_12, (short)var48_13), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), null, var65_24);
        AutoCrystal.ga = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)25947, (long)(6196044228714641647L ^ var31)), true, AutoCrystal.V.Ae(var46_11, var47_12, (short)var48_13), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gG = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)15704, (long)(1970405167999148243L ^ var31)), false, AutoCrystal.V.Ae(var46_11, var47_12, (short)var48_13), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        AutoCrystal.gu = SettingFactory.G(AutoCrystal.V, (String)AutoCrystal.b("i", (int)31162, (long)(8715597567262139433L ^ var31)), null, null, var63_23, (int)AutoCrystal.c("b", (int)11267, (long)(6436078140344863542L ^ var31)), null);
        AutoCrystal.v = SettingFactory.R(AutoCrystal.V, (String)AutoCrystal.b("i", (int)12504, (long)(1968789471614659937L ^ var31)), false, AutoCrystal.V.A0(var54_17), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), var71_27, null);
        var84_68 = (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, A9(), ()Ljava/lang/Boolean;)();
        var85_69 = AutoCrystal.V.A0(var54_17);
        var86_70 = new IntRange(0, (int)AutoCrystal.c("b", (int)9037, (long)(19968773380867109L ^ var31)));
        var87_71 /* !! */  = (int)AutoCrystal.c("b", (int)12765, (long)(6408433401604871851L ^ var31));
        var88_72 = AutoCrystal.b("i", (int)24668, (long)(3406489053088824603L ^ var31));
        AutoCrystal.gy = SettingFactory.h(AutoCrystal.V, var78_32, (String)var88_72, var87_71 /* !! */ , (char)var79_33, (char)var80_34, var86_70, var85_69, var84_68);
        AutoCrystal.gC = SettingFactory.M((ModuleApi)AutoCrystal.V, (String)AutoCrystal.b("i", (int)2289, (long)(2733226439049860354L ^ var31)), su.catlean.EnumHolder57.COMETS, AutoCrystal.V.A0(var54_17), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), null, var65_24);
        AutoCrystal.gY = SettingFactory.M((ModuleApi)AutoCrystal.V, (String)AutoCrystal.b("i", (int)9354, (long)(5699713551784311247L ^ var31)), EnumHolder127.SHADER, AutoCrystal.V.A0(var54_17), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), null, var65_24);
        AutoCrystal.gp = SettingFactory.P(AutoCrystal.V, (String)AutoCrystal.b("i", (int)10218, (long)(1874322071411096099L ^ var31)), var69_26, (String)AutoCrystal.b("i", (int)25849, (long)(5757422383351281944L ^ var31)), AutoCrystal.V.A0(var54_17), null, (int)AutoCrystal.c("b", (int)3754, (long)(2498747486148635134L ^ var31)), null);
        AutoCrystal.C = SettingFactory.g(AutoCrystal.V, (String)AutoCrystal.b("i", (int)26857, (long)(7331776926404785529L ^ var31)), 0.4f, RangesKt.rangeTo(0.0f, 1.0f), AutoCrystal.V.A0(var54_17), null, (int)AutoCrystal.c("b", (int)30061, (long)(7960949951580656158L ^ var31)), var33Fixall, null);
        AutoCrystal.gk = new AtomicReference<Object>(null);
        AutoCrystal.Q = new AtomicReference<Object>(null);
        AutoCrystal.gE = new AtomicBoolean();
        AutoCrystal.k = new ReflectionUtil98((char)var35_2, var36_3, (char)var37_4);
        AutoCrystal.gq = new ReflectionUtil98((char)var35_2, var36_3, (char)var37_4);
        AutoCrystal.gw = new ReflectionUtil84();
        AutoCrystal.s = new ReflectionUtil98((char)var35_2, var36_3, (char)var37_4);
        AutoCrystal.gx = new ReflectionUtil98((char)var35_2, var36_3, (char)var37_4);
        AutoCrystal.m4 = new LinkedHashMap<K, V>();
        AutoCrystal.q = new LinkedList<E>();
        AutoCrystal.B = new AtomicReference<V>();
        AutoCrystal.gc = new ReflectionUtil84();
        AutoCrystal.L = new ClickGuiState(Easing.OUT_BACK, (long)AutoCrystal.e("a", (int)9185, (long)(2930145363839047424L ^ var31)), (short)var43_8, (short)var44_9, var45_10);
    }

    public static void w(int[] nArray) {
        EnumHolder53 = nArray;
    }

    public static int[] AJ() {
        return EnumHolder53;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6A8F;
        if (ODEWc[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])PolygonRenderPass.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    PolygonRenderPass.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoCrystal", exception);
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
            AutoCrystal.hb[n11] = AutoCrystal.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return ODEWc[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoCrystal.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoCrystal" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x10FA;
        if (obfMemberA[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = jb[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])Reach.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    Reach.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoCrystal", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoCrystal.obfMemberA[n11] = n12;
        }
        return obfMemberA[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoCrystal.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoCrystal" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x430F;
        if (JsonUtil39[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = ClientIdentity[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])ReflectionInterop.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    ReflectionInterop.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoCrystal", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            AutoCrystal.qb[n11] = l13;
        }
        return JsonUtil39[n11];
    }

    private static long e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = AutoCrystal.d(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoCrystal" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoCrystal.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoCrystal.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoCrystal.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

