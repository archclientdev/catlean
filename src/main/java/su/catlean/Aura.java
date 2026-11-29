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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.Notifications;
import su.catlean.EntityTracker;
import su.catlean.EnumHolder08;
import su.catlean.api.event.events.client.PostTickEvent;
import su.catlean.api.event.events.network.PostTasksProcessEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.SprintEvent;
import su.catlean.api.event.events.player.UpdateCrosshairTarget;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.EnumHolder11;
import su.catlean.ReflectionUtil22;
import su.catlean.EntityUtil08;
import su.catlean.ItemUtil04;
import su.catlean.ItemUtil;
import su.catlean.AttackEngine;
import su.catlean.EnumHolder41;
import su.catlean.EnumHolder42;
import su.catlean.ItemUtil06;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder57;
import su.catlean.EntityUtil20;
import su.catlean.MovementEngine;
import su.catlean.EnumHolder78;
import su.catlean.ModuleApi;
import su.catlean.Internal17;
import su.catlean.V513Cb;
import su.catlean.ReflectionUtil85;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Sprint;
import su.catlean.Blink;
import su.catlean.GuiMove;
import su.catlean.EnumHolder85;
import su.catlean.EntityUtil23;
import su.catlean.InteractUtil;
import su.catlean.EnumHolder91;
import su.catlean.MaceElytraTarget;
import su.catlean.ElytraTarget;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn23;
import su.catlean.Mc;
import su.catlean.EnumHolder137;
import su.catlean.RenderUtil08;
import su.catlean.Internal38;
import su.catlean.InputManager;
import su.catlean.LambdaFn28;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class Aura
extends ModuleBase {
    @NotNull
    public static final Aura B;
    static final KProperty[] r;
    @NotNull
    private static final LambdaFn33 A;
    @NotNull
    private static final BooleanSetting t;
    @NotNull
    private static final LambdaFn29 Is;
    @NotNull
    private static final LambdaFn41 y;
    @NotNull
    private static final BooleanSetting g;
    @NotNull
    private static final LambdaFn41 X;
    @NotNull
    private static final BooleanSetting R;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final LambdaFn29 l;
    @NotNull
    private static final LambdaFn29 T;
    @NotNull
    private static final BooleanSetting c;
    @NotNull
    private static final BooleanSetting V;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final LambdaFn29 K;
    @NotNull
    private static final LambdaFn29 O;
    @NotNull
    private static final BooleanSetting Q;
    @NotNull
    private static final BooleanSetting w;
    @NotNull
    private static final LambdaFn41 d;
    @NotNull
    private static final BooleanSetting M;
    @NotNull
    private static final BooleanSetting I;
    @NotNull
    private static final BooleanSetting Ii;
    @NotNull
    private static final BooleanSetting n;
    @NotNull
    private static final LambdaFn41 m;
    @NotNull
    private static final LambdaFn41 IC;
    @NotNull
    private static final LambdaFn41 v;
    @NotNull
    private static final LambdaFn41 S;
    @NotNull
    private static final LambdaFn36 Ie;
    @NotNull
    private static final BooleanSetting N;
    @NotNull
    private static final BooleanSetting C;
    @NotNull
    private static final BooleanSetting o;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final BooleanSetting f;
    @NotNull
    private static final BooleanSetting L;
    @NotNull
    private static final BooleanSetting z;
    @NotNull
    private static final BooleanSetting Y;
    @NotNull
    private static final BooleanSetting Im;
    @NotNull
    private static final BooleanSetting i;
    @NotNull
    private static final BooleanSetting P;
    @NotNull
    private static final BooleanSetting u;
    @NotNull
    private static final BooleanSetting q;
    @Nullable
    private static Entity k;
    @NotNull
    private static List J;
    @NotNull
    private static Rotation e;
    private static boolean s;
    private static String U;
    private static final long CrystalDamageCalc;
    private static final String[] UniformBuffer;
    private static final String[] EnumHolder53;
    private static final Map ODEWc;
    private static final long[] PolygonRenderPass;
    private static final Integer[] jb;
    private static final Map obfMemberC;

    private Aura(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x2B5866EEFB9CL;
        long cfr_ignored_0 = 0x71917991813A6E68L ^ l10;
        super(l11, "aura", CategoryRegistry.Q(), null, 4, null);
    }

    public final float ho(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1767378157BCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)A.k((short)n10, this, r[0], (short)n11, n12)).floatValue();
    }

    public final boolean m(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1CD41C4DD40EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)t.k((short)n10, this, r[1], (short)n11, n12);
    }

    public final int hW(long l10, int n10) {
        long l11 = (l10 << 32 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x223D6C92C510L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return ((Number)Is.k((short)n11, this, r[WatermarkWidget], (short)n12, n13)).intValue();
    }

    @NotNull
    public final EnumHolder41 hI(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x140FE2846700L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (EnumHolder41)((Object)y.k((short)n11, this, r[3], (short)n12, n13));
    }

    public final boolean hN(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7171B045C47BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)g.k((short)n10, this, r[4], (short)n11, n12);
    }

    @NotNull
    public final EnumHolder85 U(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x58DE8F7CA038L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder85)((Object)X.k((short)n10, this, r[5], (short)n11, n12));
    }

    public final boolean hh(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x332EDA2FA4ACL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x94791839EE32769L ^ l10;
        return (Boolean)R.k((short)n11, this, r[6], (short)n12, n13);
    }

    public final boolean hO(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x11848316F85L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n10, this, r[Aura.c("r", (int)17286, (long)(0x10CDC16088950886L ^ l10))], (short)n11, n12);
    }

    public final int t(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x10F1393A6073L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)l.k((short)n10, this, r[Aura.c("r", (int)1833, (long)(0x508206F100AC38CL ^ l10))], (short)n11, n12)).intValue();
    }

    public final int h(int n10, char c10, char c11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)c11 << 48 >>> 48) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x4D9B9A4430D0L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)T.k((short)n11, this, r[Aura.c("r", (int)13125, (long)(0x5E17977F5CF42777L ^ l10))], (short)n12, n13)).intValue();
    }

    public final boolean h4(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x6A7DCE6A5C59L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, r[Aura.c("r", (int)15949, (long)(0x7BB419930962C6EDL ^ l10))], (short)n11, n12);
    }

    public final boolean hw(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x652CF36A1D2DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)V.k((short)n10, this, r[Aura.c("r", (int)3946, (long)(0x7AF796CA0485B689L ^ l10))], (short)n11, n12);
    }

    public final boolean w(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x388BF514E044L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x5A50EAB94D4621A5L ^ l10;
        return (Boolean)b.k((short)n10, this, r[12], (short)n11, n12);
    }

    public final int hm(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x984D959AE4AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)K.k((short)n10, this, r[Aura.c("r", (int)19471, (long)(0xE443C0EC96DC68FL ^ l10))], (short)n11, n12)).intValue();
    }

    public final int x(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x482D27E1B933L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)O.k((short)n10, this, r[Aura.c("r", (int)10144, (long)(0x48B42E4D0D31BA68L ^ l10))], (short)n11, n12)).intValue();
    }

    public final boolean k(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x9AC6C6ABB75L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Q.k((short)n10, this, r[Aura.c("r", (int)29838, (long)(0x6E71D5807A936B20L ^ l10))], (short)n11, n12);
    }

    public final boolean d(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x27D2FB4D745BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)w.k((short)n10, this, r[Aura.c("r", (int)23970, (long)(0x4993A0EB0B0D8D7BL ^ l10))], (short)n11, n12);
    }

    @NotNull
    public final EnumHolder78 h6(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x22FA263D777AL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (EnumHolder78)((Object)d.k((short)n10, this, r[Aura.c("r", (int)14914, (long)(0x371EA2714098E9B4L ^ l11))], (short)n11, n12));
    }

    public final boolean A(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4183193C4B3BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)M.k((short)n10, this, r[Aura.c("r", (int)19115, (long)(0x4236FFB9C9332574L ^ l10))], (short)n11, n12);
    }

    public final boolean i(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x6947D1F9F9F7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)I.k((short)n10, this, r[Aura.c("r", (int)8949, (long)(0x7B6C0DA9165CFFF1L ^ l10))], (short)n11, n12);
    }

    public final boolean Q(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x3E8635BC0621L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Ii.k((short)n10, this, r[Aura.c("r", (int)26247, (long)(0x4FD1C048F0034479L ^ l10))], (short)n11, n12);
    }

    public final boolean V(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x32CCEF5D54C3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n10, this, r[Aura.c("r", (int)32606, (long)(0x189D47DBFDB30F5EL ^ l10))], (short)n11, n12);
    }

    @NotNull
    public final EnumHolder11 L(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x58E80DFD7351L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder11)((Object)m.k((short)n10, this, r[Aura.c("r", (int)7463, (long)(0x68DD021493AC4A93L ^ l10))], (short)n11, n12));
    }

    @NotNull
    public final EnumHolder42 v(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x5CD441D8048L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder42)((Object)IC.k((short)n10, this, r[Aura.c("r", (int)31990, (long)(0x77DB97654887585DL ^ l10))], (short)n11, n12));
    }

    @NotNull
    public final EnumHolder57 s(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x201FA60B7686L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x64264E5421B1176DL ^ l10;
        return (EnumHolder57)((Object)v.k((short)n10, this, r[24], (short)n11, n12));
    }

    @NotNull
    public final EnumHolder91 W(byte by2, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x6BA387B4435FL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder91)((Object)S.k((short)n12, this, r[Aura.c("r", (int)3363, (long)(0x542961B63642EAB1L ^ l10))], (short)n13, n14));
    }

    @NotNull
    public final SettingGroup hQ(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x11DB96311AE2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x54516481CE0355B7L ^ l10;
        return (SettingGroup)Ie.k((short)n10, this, r[26], (short)n11, n12);
    }

    public final boolean J(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x1B0A4A96BE4DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)N.k((short)n10, this, r[Aura.c("r", (int)24840, (long)(0x74FEFF9F2AF87BC1L ^ l10))], (short)n11, n12);
    }

    public final boolean K(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x32DE6917043CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)C.k((short)n10, this, r[Aura.c("r", (int)17551, (long)(0x49436CB32C796447L ^ l10))], (short)n11, n12);
    }

    public final boolean hX(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x197EAE974DAFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)o.k((short)n10, this, r[Aura.c("r", (int)8797, (long)(0x17D63DB119674B1CL ^ l10))], (short)n11, n12);
    }

    public final boolean hH(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x4EA265C9C04DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n10, this, r[Aura.c("r", (int)10486, (long)(0x2148FCC8210F4C77L ^ l10))], (short)n11, n12);
    }

    public final boolean hZ(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x61588E98E501L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)f.k((short)n10, this, r[Aura.c("r", (int)9360, (long)(0x14685436A2996566L ^ l10))], (short)n11, n12);
    }

    public final boolean S(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x7078CA29FAAAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)L.k((short)n10, this, r[Aura.c("r", (int)8555, (long)(0x4C4E9C1F75DEFF01L ^ l10))], (short)n11, n12);
    }

    public final boolean u(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x6C4D7047085L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)z.k((short)n10, this, r[Aura.c("r", (int)10754, (long)(0x444DC5796824FE6FL ^ l10))], (short)n11, n12);
    }

    public final boolean e(short s10, short s11, int n10) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ CrystalDamageCalc;
        long l11 = l10 ^ 0x7F28662ABB1DL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)Y.k((short)n11, this, r[Aura.c("r", (int)32674, (long)(0x7C198E8CDB716078L ^ l10))], (short)n12, n13);
    }

    public final boolean hc(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x5DBE52F8973EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Im.k((short)n10, this, r[Aura.c("r", (int)3055, (long)(0x7C9294B112F1B801L ^ l10))], (short)n11, n12);
    }

    public final boolean p(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ CrystalDamageCalc;
        long l12 = l11 ^ 0x483227C2A910L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)i.k((short)n10, this, r[Aura.c("r", (int)27534, (long)(0x8275A05178D664BL ^ l11))], (short)n11, n12);
    }

    public final boolean C(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x2A2AF4A9AD6AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)P.k((short)n10, this, r[Aura.c("r", (int)27449, (long)(0x6DA9D1D7005062A2L ^ l10))], (short)n11, n12);
    }

    public final boolean f(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x19932E79FC87L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)u.k((short)n10, this, r[Aura.c("r", (int)29580, (long)(0x49B23B7895772BF3L ^ l10))], (short)n11, n12);
    }

    public final boolean M(long l10) {
        long l11 = (l10 = CrystalDamageCalc ^ l10) ^ 0x2E3ADD4CF8BAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)q.k((short)n10, this, r[Aura.c("r", (int)11627, (long)(0x424A431F5B4EF109L ^ l10))], (short)n11, n12);
    }

    @Nullable
    public final Entity hL() {
        return k;
    }

    public final void F(@Nullable Entity entity) {
        k = entity;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void P(PlayerUpdateEvent var1Fixall) {
        block32: {
            block33: {
                block31: {
                    block26: {
                        block27: {
                            block28: {
                                block29: {
                                    block30: {
                                        EnumHolder135 = var2_2 = Aura.ab ^ 106429197760353L;
                                        var4_3 = EnumHolder135 ^ 34342026525895L;
                                        var6_4 = EnumHolder135 ^ 117304728004088L;
                                        var8_5 = EnumHolder135 ^ 55459168639336L;
                                        Proxy = EnumHolder135 ^ 96667275792394L;
                                        var10_6 = (int)(Proxy >>> 32);
                                        var11_7 = (int)(Proxy << 32 >>> 48);
                                        var12_8 = (int)(Proxy << 48 >>> 48);
                                        var13_9 = EnumHolder135 ^ 105699380787766L;
                                        var15_10 = EnumHolder135 ^ 75732801589457L;
                                        var17_11 = EnumHolder135 ^ 119562797073309L;
                                        ShaderManager = EnumHolder135 ^ 135338446441025L;
                                        var19_12 = (int)(ShaderManager >>> 32);
                                        var20_13 = (int)(ShaderManager << 32 >>> 48);
                                        var21_14 = (int)(ShaderManager << 48 >>> 48);
                                        var22_15 = EnumHolder135 ^ 139513967428407L;
                                        var24_16 = true;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                Internal36 = this.c(var15_10);
                                                                if (!var24_16) break block26;
                                                                if (!Internal36) break block27;
                                                            }
                                                            catch (NumberFormatException ReflectionUtil156) {
                                                                throw new NumberFormatException();
                                                            }
                                                            Mc.f((long)var4_3).upwardSpeed;
                                                            Aura.k = null;
                                                            if (!var24_16) break block28;
                                                        }
                                                        catch (NumberFormatException EnumHolder136) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (!this.Q(var17_11)) break block29;
                                                    }
                                                    catch (NumberFormatException EnumHolder137) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ReflectionUtil157 = Aura.s;
                                                    if (!var24_16) break block30;
                                                }
                                                catch (NumberFormatException RenderUtil08) {
                                                    throw new NumberFormatException();
                                                }
                                                if (!ReflectionUtil157) break block29;
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                            Mc.f(var4_3).rotate(Aura.e.M(), false, Aura.e.C(), false);
                                            ReflectionUtil157 = false;
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    Aura.s = ReflectionUtil157;
                                }
                                1125432213519372469L ^ var2_2;
                                Aura.e = new Rotation(Mc.f(var4_3).getYaw(), Mc.f(var4_3).getPitch(), var13_9, false, null, 12, null);
                            }
                            var25_17 = Aura.J;
                            var26_18 = false;
                            for (T var28_20 : var25_17) {
                                var29_21 = (Internal17)var28_20;
                                var30_22 = false;
                                try {
                                    var29_21.v(var19_12, var20_13, var21_14);
                                    if (var24_16 && var24_16) continue;
                                    break;
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                            }
                            return;
                        }
                        Internal36 = this.w(var6_4);
                    }
                    try {
                        if (Internal36) {
                            EntityTracker.V.p(var10_6, (short)var11_7, var12_8);
                        }
                    }
                    catch (NumberFormatException v12) {
                        throw new NumberFormatException();
                    }
                    try {
                        v13 = Aura.k;
                        if (!var24_16) break block31;
                        if (v13 == null) break block32;
                    }
                    catch (NumberFormatException v14) {
                        throw new NumberFormatException();
                    }
                    v13 = Aura.k;
                }
                try {
                    try {
                        v15 = v13 instanceof LivingEntity;
                        if (!var24_16) break block33;
                        if (!v15) break block32;
                    }
                    catch (NumberFormatException v16) {
                        throw new NumberFormatException();
                    }
                    v17 = Aura.k;
                    8019463087406028164L ^ var2_2;
                    Intrinsics.checkNotNull(v17, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.LivingEntity");
                    v15 = ((LivingEntity)v17).isDead();
                }
                catch (NumberFormatException v18) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (!v15) ** GOTO lbl147
                ReflectionUtil22.x.E(var22_15, false);
            }
            catch (NumberFormatException v19) {
                throw new NumberFormatException();
            }
        }
        AttackEngine.k.j(var8_5, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, P(), ()Lkotlin/Unit;)());
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void j(SprintEvent var1Fixall) {
        block9: {
            block8: {
                var2_2 = Aura.ab ^ 48272388420906L;
                var4_3 = true;
                try {
                    try {
                        EnumHolder135 = V513Cb.f.n();
                        if (!var4_3) break block8;
                        if (!EnumHolder135) {
                        }
                        ** GOTO lbl25
                    }
                    catch (NumberFormatException Proxy) {
                        throw new NumberFormatException();
                    }
                    EnumHolder135 = Sprint.R.J();
                }
                catch (NumberFormatException ShaderManager) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (!EnumHolder135) break block9;
lbl25:
                // WatermarkWidget sources

                var1Fixall.setSprinting(false);
            }
            catch (NumberFormatException Internal36) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void R(PostTickEvent postTickEvent) {
        LambdaFn28.R.N();
    }

    @Flow
    private final void R(ReceivePacket receivePacket) {
        int n10;
        long l10;
        block31: {
            long l11;
            block32: {
                int n11;
                boolean bl2;
                long l12;
                int n12;
                int n13;
                int n14;
                long l13;
                int n15;
                int n16;
                int n17;
                long l14;
                block33: {
                    block36: {
                        block34: {
                            Entity entity;
                            int n18;
                            int n19;
                            int n20;
                            block35: {
                                long l16 = l14 = CrystalDamageCalc ^ 0x5FF0654AE09EL;
                                l16 = l16 ^ 0x401BAD03AE8DL;
                                n17 = (int)(l16 >>> 48);
                                n16 = (int)(l16 << 16 >>> 32);
                                n15 = (int)(l16 << 48 >>> 48);
                                long l17 = l15 ^ 0x137248A8682BL;
                                n20 = (int)(l17 >>> 32);
                                n19 = (int)(l17 << 32 >>> 40);
                                n18 = (int)(l17 << 56 >>> 56);
                                l13 = l15 ^ 0x20007F86EB38L;
                                long l18 = l15 ^ 0x277EDA97E5E4L;
                                n14 = (int)(l18 >>> 32);
                                n13 = (int)(l18 << 32 >>> 48);
                                n12 = (int)(l18 << 48 >>> 48);
                                l11 = l15 ^ 0x558BBD68F207L;
                                l10 = l15 ^ 0x478C52C2BACL;
                                l12 = l15 ^ 0x2C8351405978L;
                                bl2 = true;
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        n10 = receivePacket.getPacket() instanceof EntityStatusS2CPacket;
                                                        if (!bl2) break block31;
                                                        if (n10 == 0) break block32;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    n10 = ((EntityStatusS2CPacket)receivePacket.getPacket()).getStatus();
                                                    long cfr_ignored_0 = 0x347682582C63C951L ^ l14;
                                                    n11 = 48;
                                                    if (!bl2) break block33;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                if (n10 != n11) break block34;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            entity = k;
                                            if (!bl2) break block35;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (entity == null) break block34;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    entity = ((EntityStatusS2CPacket)receivePacket.getPacket()).getEntity((World)Mc.i((char)n17, n16, (short)n15));
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    n10 = Intrinsics.areEqual(entity, k) ? 1 : 0;
                                    if (!bl2) break block36;
                                    if (n10 == 0) break block34;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                long cfr_ignoredFixall = 0x6FA7A50BE05938B6L ^ l14;
                                Entity entity2 = k;
                                Intrinsics.checkNotNull(entity2);
                                long cfr_ignored_3 = 0x57CE8A3559FE5055L ^ l14;
                                cfr_ignored_3 = 0x65A7CEA5F66B06CFL ^ l14;
                                Notifications.m(Notifications.e, n20, "Aura", n19, "\u0423\u0441\u043f\u0435\u0448\u043d\u043e \u0441\u043b\u043e\u043c\u0430\u043b\u0438 \u0449\u0438\u0442 \u0438\u0433\u0440\u043e\u043a\u0443 " + entity2.getName().getString(), WatermarkWidget, EnumHolder137.SUCCESS, null, 16, null, (byte)n18);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        n10 = ((EntityStatusS2CPacket)receivePacket.getPacket()).getStatus();
                    }
                    try {
                        if (!bl2) break block31;
                        n11 = 3;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        try {
                            try {
                                try {
                                    if (n10 != n11) break block32;
                                    n10 = Intrinsics.areEqual(((EntityStatusS2CPacket)receivePacket.getPacket()).getEntity((World)Mc.i((char)n17, n16, (short)n15)), Mc.f(l13)) ? 1 : 0;
                                    if (!bl2) break block31;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (n10 == 0) break block32;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n10 = this.A(l12) ? 1 : 0;
                            if (!bl2) break block31;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (n10 == 0) break block32;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    long cfr_ignored_4 = 0x9D84AC9C03CBBB5L ^ l14;
                    this.K(n14, (char)n13, (short)n12, "Disabling due AutoArmor death!");
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = this.w(l11);
        }
        try {
            if (n10 != 0) {
                EntityTracker.V.a(receivePacket, l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void t(PostTasksProcessEvent postTasksProcessEvent) {
        long l10;
        long l11 = l10 = CrystalDamageCalc ^ 0x6D57F2691C2FL;
        long l12 = l11 ^ 0x421329BAE42AL;
        long l13 = l11 ^ 0x672C2A4B0EB6L;
        try {
            if (this.w(l13)) {
                EntityTracker.V.Q(l12);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void g(Render3DEvent var1Fixall) {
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
    private final void d(Render2DEvent render2DEvent) {
        int n10;
        int n11;
        int n12;
        long l10;
        block7: {
            long l11;
            long l12 = l11 = CrystalDamageCalc ^ 0x68094F176E62L;
            l10 = l12 ^ 0x7AE6C42AEA39L;
            long l13 = l12 ^ 0x69D7B80E3813L;
            int n13 = (int)(l13 >>> 48);
            int n14 = (int)(l13 << 16 >>> 32);
            int n15 = (int)(l13 << 48 >>> 48);
            long l14 = l12 ^ 0x49249CBB3DB2L;
            long l15 = l12 ^ 0x42C8A68224EDL;
            n12 = (int)(l15 >>> 32);
            n11 = (int)(l15 << 32 >>> 40);
            n10 = (int)(l15 << 56 >>> 56);
            long l16 = l12 ^ 0x227ED5D3C87L;
            try {
                try {
                    if (ItemUtil06.Z.X(this.hh((short)n13, n14, (short)n15), this.U(l16), l14) && k != null) break block7;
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
            if (Internal38.j[this.s(l10).ordinal()] == 3) {
                RenderUtil08.M.z(n12, n11, (byte)n10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void J(UpdateCrosshairTarget updateCrosshairTarget) {
        block18: {
            Entity entity;
            block22: {
                block21: {
                    HitResult hitResult;
                    block20: {
                        MinecraftClient minecraftClient;
                        boolean bl2;
                        long l10;
                        int n10;
                        int n11;
                        int n12;
                        int n13;
                        long l11;
                        long l12;
                        block19: {
                            block17: {
                                block16: {
                                    long l13;
                                    long l14 = l13 = CrystalDamageCalc ^ 0x12195C9288B9L;
                                    l12 = l14 ^ 0x6DE9465E831FL;
                                    l11 = l14 ^ 0x378E46252DD8L;
                                    long l15 = l14 ^ 0x4F7BCCA3F3CCL;
                                    n13 = (int)(l15 >>> 48);
                                    n12 = (int)(l15 << 16 >>> 48);
                                    n11 = (int)(l15 << 32 >>> 32);
                                    long l16 = l14 ^ 0x3756DD9625D2L;
                                    n10 = (int)(l16 >>> 32);
                                    l10 = l16 << 32 >>> 32;
                                    long l17 = l14 ^ 0x49AEA05D8393L;
                                    bl2 = false;
                                    try {
                                        try {
                                            if (k != null && this.i(l17)) break block16;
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
                                    try {
                                        Profilers.get().pop();
                                        updateCrosshairTarget.cancel();
                                        minecraftClient = Mc.H((short)n13, (short)n12, n11);
                                        if (bl2) break block17;
                                        if (minecraftClient.getCameraEntity() == null) break block18;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    minecraftClient = Mc.H((short)n13, (short)n12, n11);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (bl2) break block19;
                                    if (minecraftClient.world == null) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                minecraftClient = Mc.H((short)n13, (short)n12, n11);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        if (minecraftClient.player == null) break block18;
                        HitResult hitResult2 = MovementEngine.v.t(n10, Mc.f(l12).getBlockInteractionRange(), this.ho(l11), e.M(), l10, e.C());
                        try {
                            try {
                                Mc.H((short)((short)n13), (short)((short)n12), (int)n11).crosshairTarget = hitResult2;
                                MinecraftClient minecraftClient2 = Mc.H((short)n13, (short)n12, n11);
                                hitResult = hitResult2;
                                if (bl2) break block20;
                                if (!(hitResult instanceof EntityHitResult)) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            hitResult = hitResult2;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    entity = ((EntityHitResult)hitResult).getEntity();
                    break block22;
                }
                entity = null;
            }
            minecraftClient2.targetedEntity = entity;
        }
    }

    @Override
    public void n(long l10) {
        long l11 = l10 ^ 0x543D986EEB8EL;
        this.T(l11);
    }

    @Override
    public void a(long l10) {
        Aura od2;
        long l11;
        block8: {
            block9: {
                ClientPlayerEntity clientPlayerEntity;
                block10: {
                    long l12 = l10;
                    long l13 = l12 ^ 0xEF0A5DD38BAL;
                    long l14 = l12 ^ 0x2C622F204869L;
                    int n10 = (int)(l14 >>> 48);
                    int n11 = (int)(l14 << 16 >>> 48);
                    int n12 = (int)(l14 << 32 >>> 32);
                    l11 = l12 ^ 0x746BE6B72A4L;
                    long l15 = l12 ^ 0x7D76A79BC7E0L;
                    CallSite callSite = ReflectionInterop.a("A", (long)4318180976974673345L, (long)l10);
                    try {
                        try {
                            try {
                                try {
                                    od2 = this;
                                    if (callSite != false) break block8;
                                    if (!od2.Q(l15)) break block9;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                clientPlayerEntity = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player;
                                if (callSite != false) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (clientPlayerEntity == null) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        clientPlayerEntity = Mc.f(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                clientPlayerEntity.rotate(e.M(), false, e.C(), false);
            }
            od2 = this;
        }
        od2.T(l11);
    }

    public final boolean Y(long l10) {
        boolean bl2;
        block7: {
            block6: {
                long l11 = l10 = CrystalDamageCalc ^ l10;
                long l12 = l11 ^ 0x6BD9E8BC5167L;
                int n10 = (int)(l12 >>> 48);
                int n11 = (int)(l12 << 16 >>> 32);
                int n12 = (int)(l12 << 48 >>> 48);
                long l13 = l11 ^ 0x4B2ACC0954C6L;
                long l14 = l11 ^ 0x7D3B370A726DL;
                long l15 = l11 ^ 0x29BDEF55F3L;
                CallSite callSite = ReflectionInterop.a("A", (long)1145983310969209291L, (long)l10);
                try {
                    try {
                        try {
                            if (!this.Z(l14) || k == null) break block6;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = ItemUtil06.Z.X(this.hh((short)n10, n11, (short)n12), this.U(l15), l13);
                        if (callSite != false) break block7;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    if (!bl2) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block7;
            }
            bl2 = false;
        }
        return bl2;
    }

    public final void T(long l10) {
        block4: {
            long l11;
            long l12;
            block5: {
                long l13 = l10 = CrystalDamageCalc ^ l10;
                l12 = l13 ^ 0x79EFBFC43B2L;
                long l14 = l13 ^ 0x250C71013361L;
                int n10 = (int)(l14 >>> 48);
                int n11 = (int)(l14 << 16 >>> 48);
                int n12 = (int)(l14 << 32 >>> 32);
                l11 = l13 ^ 0x788715BD8543L;
                k = null;
                CallSite callSite = ReflectionInterop.a("A", (long)4676227170963410633L, (long)l10);
                try {
                    try {
                        EntityTracker.V.o();
                        if (callSite != false) break block4;
                        if (Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player != null) break block5;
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
            e = new Rotation(Mc.f(l12).getYaw(), Mc.f(l12).getPitch(), l11, false, null, (int)Aura.c("r", (int)30766, (long)(0xF9E4E07B22C6FC0L ^ l10)), null);
            V513Cb.GuiUtil17.K(false);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean j(long var1Fixall) {
        block41: {
            block42: {
                block40: {
                    block38: {
                        block39: {
                            block36: {
                                block37: {
                                    block35: {
                                        block33: {
                                            block34: {
                                                block31: {
                                                    block32: {
                                                        EnumHolder135 = var1Fixall = Aura.ab ^ var1Fixall;
                                                        Proxy = EnumHolder135 ^ 118660032970096L;
                                                        var3_2 = (int)(Proxy >>> 32);
                                                        var4_3 = (int)(Proxy << 32 >>> 48);
                                                        var5_4 = (int)(Proxy << 48 >>> 48);
                                                        var6_5 = EnumHolder135 ^ 71634295725168L;
                                                        var8_6 = EnumHolder135 ^ 52305393643984L;
                                                        ShaderManager = EnumHolder135 ^ 56208238835186L;
                                                        var10_7 = (int)(ShaderManager >>> 32);
                                                        var11_8 = ShaderManager << 32 >>> 32;
                                                        var13_9 = EnumHolder135 ^ 112542392301906L;
                                                        var15_10 = EnumHolder135 ^ 91545352804200L;
                                                        var17_11 = EnumHolder135 ^ 2977938582346L;
                                                        var19_12 = 1;
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            Internal36 = this.h4(var13_9);
                                                                            if (var19_12 == 0) break block31;
                                                                            if (!Internal36) break block32;
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil156) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        Internal36 = Aura.k instanceof PlayerEntity;
                                                                        if (var19_12 == 0) break block31;
                                                                    }
                                                                    catch (NumberFormatException EnumHolder136) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (!Internal36) break block32;
                                                                }
                                                                catch (NumberFormatException EnumHolder137) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                ReflectionUtil157 = Aura.k;
                                                                4337287762179589072L ^ var1Fixall;
                                                                Intrinsics.checkNotNull(ReflectionUtil157, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.player.Player");
                                                                RenderUtil08 = ((PlayerEntity)ReflectionUtil157).isUsingItem();
                                                                ItemUtil10 = var19_12;
                                                                if (var1Fixall > 0L) {
                                                                    if (ItemUtil10 == 0) break block33;
                                                                }
                                                                ** GOTO lbl82
                                                            }
                                                            catch (NumberFormatException v10) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (RenderUtil08) break block34;
                                                        }
                                                        catch (NumberFormatException v11) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    Internal36 = false;
                                                }
                                                return Internal36;
                                            }
                                            v12 = Aura.k;
                                            7510139275134272014L ^ var1Fixall;
                                            Intrinsics.checkNotNull(v12, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.player.Player");
                                            RenderUtil08 = Intrinsics.areEqual(((PlayerEntity)v12).getOffHandStack().getItem(), Items.SHIELD);
                                        }
                                        try {
                                            try {
                                                ItemUtil10 = var19_12;
lbl82:
                                                // WatermarkWidget sources

                                                if (var1Fixall >= 0L) {
                                                    if (ItemUtil10 == 0) break block35;
                                                    if (RenderUtil08) break block36;
                                                }
                                                ** GOTO lbl105
                                            }
                                            catch (NumberFormatException v13) {
                                                throw new NumberFormatException();
                                            }
                                            v14 = Aura.k;
                                            7510139275134272014L ^ var1Fixall;
                                            Intrinsics.checkNotNull(v14, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.player.Player");
                                            RenderUtil08 = Intrinsics.areEqual(((PlayerEntity)v14).getMainHandStack().getItem(), Items.SHIELD);
                                        }
                                        catch (NumberFormatException v15) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        ItemUtil10 = var19_12;
lbl105:
                                        // WatermarkWidget sources

                                        if (ItemUtil10 == 0) break block37;
                                        if (RenderUtil08) break block36;
                                    }
                                    catch (NumberFormatException v16) {
                                        throw new NumberFormatException();
                                    }
                                    RenderUtil08 = false;
                                }
                                return RenderUtil08;
                            }
                            var20_13 = ItemUtil.I.q(var3_2, (short)var4_3, (char)var5_4, (ItemUtil04)LambdaMetafactory.metafactory(null, null, null, (Lnet/minecraft/item/ItemStack;)Z, Q(net.minecraft.item.ItemStack ), (Lnet/minecraft/item/ItemStack;)Z)());
                            try {
                                try {
                                    v17 = var20_13.y();
                                    v18 = var19_12;
                                    if (var1Fixall >= 0L) {
                                        if (v18 == 0) break block38;
                                        if (v17 != 0) break block39;
                                    }
                                    ** GOTO lbl144
                                }
                                catch (NumberFormatException v19) {
                                    throw new NumberFormatException();
                                }
                                return false;
                            }
                            catch (NumberFormatException v20) {
                                throw new NumberFormatException();
                            }
                        }
                        v17 = var20_13.I();
                    }
                    try {
                        try {
                            6941273666587782739L ^ var1Fixall;
                            v18 = 8;
lbl144:
                            // WatermarkWidget sources

                            if (var1Fixall < 0L || var19_12 == 0) break block40;
                            if (v17 > v18) {
                            }
                            ** GOTO lbl175
                        }
                        catch (NumberFormatException v21) {
                            throw new NumberFormatException();
                        }
                        GuiMove.t.A(true);
                        EntityUtil17.K(var20_13.I(), Mc.f(var6_5).getInventory().getSelectedSlot(), SlotActionType.SWAP, true, var10_7, var11_8);
                        v22 = Mc.r(var8_6);
                        v23 = (PlayerEntity)Mc.f(var6_5);
                        v24 = Aura.k;
                        Intrinsics.checkNotNull(v24);
                        v22.attackEntity(v23, v24);
                        Mc.f(var6_5).swingHand(Hand.MAIN_HAND);
                        v17 = var20_13.I();
                        v18 = Mc.f(var6_5).getInventory().getSelectedSlot();
                    }
                    catch (NumberFormatException v25) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    EntityUtil17.K(v17, v18, SlotActionType.SWAP, true, var10_7, var11_8);
                    GuiMove.t.A(false);
                    v26 = var19_12;
                    if (var1Fixall <= 0L) break block41;
                    if (v26 != 0) break block42;
lbl175:
                    // WatermarkWidget sources

                    ItemUtil.I.T(var15_10, var20_13.I());
                    v27 = Mc.r(var8_6);
                    v28 = (PlayerEntity)Mc.f(var6_5);
                    v29 = Aura.k;
                    Intrinsics.checkNotNull(v29);
                    v27.attackEntity(v28, v29);
                    Mc.f(var6_5).swingHand(Hand.MAIN_HAND);
                    ItemUtil.I.q(var17_11);
                }
                catch (NumberFormatException v30) {
                    throw new NumberFormatException();
                }
            }
            5318219739830525399L ^ var1Fixall;
            EntityUtil23.V.p(10);
            v26 = 1;
        }
        return (boolean)v26;
    }

    /*
     * Exception decompiling
     */
    private final void w(long var1Fixall, char var3_2, Entity var4_3, Rotation var5_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [27[DOLOOP]], but top level block is 30[SIMPLE_IF_TAKEN]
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

    public final boolean y(long l10) {
        boolean bl2;
        long l11 = l10 = CrystalDamageCalc ^ l10;
        long l12 = l11 ^ 0x2EBC431CA10CL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x4EA79199E4B9L;
        CallSite callSite = ReflectionInterop.a("A", (long)-1734445578887599678L, (long)l10);
        try {
            bl2 = Mc.i((char)n10, n11, (short)n12).getBlockCollisions((Entity)Mc.f(l13), Mc.f(l13).getBoundingBox().expand(-0.25, 1.0, -0.25)).iterator().hasNext();
            if (callSite != false) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-1756487361120164828L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean c(long var1Fixall) {
        block47: {
            block55: {
                block48: {
                    block54: {
                        block52: {
                            block53: {
                                block49: {
                                    block51: {
                                        block45: {
                                            EnumHolder135 = var1Fixall = Aura.ab ^ var1Fixall;
                                            Proxy = EnumHolder135 ^ 48228312119405L;
                                            var3_2 = (int)(Proxy >>> 48);
                                            var4_3 = (int)(Proxy << 16 >>> 32);
                                            var5_4 = (int)(Proxy << 48 >>> 48);
                                            var6_5 = EnumHolder135 ^ 12292798053836L;
                                            var8_6 = EnumHolder135 ^ 69411604768922L;
                                            var10_7 = EnumHolder135 ^ 19102692042676L;
                                            var12_8 = EnumHolder135 ^ 94506103612858L;
                                            var14_9 = EnumHolder135 ^ 67344430750567L;
                                            var16_10 = EnumHolder135 ^ 7933545360263L;
                                            var18_11 = EnumHolder135 ^ 70563397270777L;
                                            ShaderManager = EnumHolder135 ^ 63814548302779L;
                                            var20_12 = (int)(ShaderManager >>> 56);
                                            var21_13 = ShaderManager << 8 >>> 8;
                                            var23_14 = ReflectionInterop.a("A", (long)2780176417734718907L, (long)var1Fixall);
                                            try {
                                                block46: {
                                                    try {
                                                        try {
                                                            try {
                                                                Internal36 = MovementEngine.v.Z();
                                                                if (var23_14 == false) break block45;
                                                                if (!Internal36) break block46;
                                                            }
                                                            catch (NumberFormatException ReflectionUtil156) {
                                                                throw new NumberFormatException();
                                                            }
                                                            Internal36 = this.d(var8_6);
                                                            if (var23_14 == false) break block47;
                                                        }
                                                        catch (NumberFormatException EnumHolder136) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (Internal36) break block48;
                                                    }
                                                    catch (NumberFormatException EnumHolder137) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                Internal36 = Mc.f(var12_8).isUsingItem();
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            block50: {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var23_14 == false) break block49;
                                                                    if (!Internal36) break block50;
                                                                }
                                                                catch (NumberFormatException RenderUtil08) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                Internal36 = this.k(var10_7);
                                                                ItemUtil10 = var23_14;
                                                                if (var1Fixall > 0L) {
                                                                    if (ItemUtil10 == false) break block49;
                                                                }
                                                                ** GOTO lbl110
                                                            }
                                                            catch (NumberFormatException v10) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (!Internal36) break block50;
                                                        }
                                                        catch (NumberFormatException v11) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v12 = Mc.f(var12_8);
                                                        if (var23_14 == false) break block51;
                                                    }
                                                    catch (NumberFormatException v13) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (v12.getActiveItem().get(DataComponentTypes.BLOCKS_ATTACKS) == null) break block48;
                                                }
                                                catch (NumberFormatException v14) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v12 = Mc.f(var12_8);
                                        }
                                        catch (NumberFormatException v15) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    Internal36 = v12.isUsingItem();
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                ItemUtil10 = var23_14;
lbl110:
                                                // WatermarkWidget sources

                                                if (var1Fixall <= 0L) ** GOTO lbl154
                                                if (ItemUtil10 == false) break block52;
                                                if (Internal36) {
                                                }
                                                ** GOTO lbl142
                                            }
                                            catch (NumberFormatException v16) {
                                                throw new NumberFormatException();
                                            }
                                            v17 /* !! */  = this.h6((byte)var20_12, var21_13);
                                            if (var1Fixall <= 0L || var23_14 == false) break block53;
                                        }
                                        catch (NumberFormatException v18) {
                                            throw new NumberFormatException();
                                        }
                                        if (v17 /* !! */  == EnumHolder78.PAUSE) {
                                        }
                                        ** GOTO lbl142
                                    }
                                    catch (NumberFormatException v19) {
                                        throw new NumberFormatException();
                                    }
                                    v17 /* !! */  = Mc.f(var12_8).getActiveItem().get(DataComponentTypes.BLOCKS_ATTACKS);
                                }
                                catch (NumberFormatException v20) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (v17 /* !! */  != null) break block48;
lbl142:
                                // 3 sources

                                Internal36 = ItemUtil06.Z.X(this.hh((short)var3_2, var4_3, (short)var5_4), this.U(var18_11), var6_5);
                            }
                            catch (NumberFormatException v21) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    try {
                                        ItemUtil10 = var23_14;
lbl154:
                                        // WatermarkWidget sources

                                        if (ItemUtil10 == false) break block47;
                                        if (!Internal36) break block48;
                                    }
                                    catch (NumberFormatException v22) {
                                        throw new NumberFormatException();
                                    }
                                    v23 = Blink.B;
                                    if (var1Fixall <= 0L || var23_14 == false) break block54;
                                }
                                catch (NumberFormatException v24) {
                                    throw new NumberFormatException();
                                }
                                if (!v23.Z(var14_9)) break block55;
                            }
                            catch (NumberFormatException v25) {
                                throw new NumberFormatException();
                            }
                            v23 = Blink.B;
                        }
                        catch (NumberFormatException v26) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            if (v23.U(var16_10) != EnumHolder08.NONE) break block55;
                            Internal36 = ElytraTarget.S.Z(var14_9);
                            if (var23_14 == false) break block47;
                        }
                        catch (NumberFormatException v27) {
                            throw new NumberFormatException();
                        }
                        if (Internal36) break block55;
                    }
                    catch (NumberFormatException v28) {
                        throw new NumberFormatException();
                    }
                }
                Internal36 = true;
                break block47;
            }
            Internal36 = false;
        }
        return Internal36;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final EnumHolder41 G(long var1Fixall) {
        block19: {
            block21: {
                block20: {
                    block18: {
                        block17: {
                            block15: {
                                EnumHolder135 = var1Fixall = Aura.ab ^ var1Fixall;
                                var3_2 = EnumHolder135 ^ 80875393915334L;
                                var5_3 = EnumHolder135 ^ 36569352464155L;
                                Proxy = EnumHolder135 ^ 18148658939837L;
                                var7_4 = (int)(Proxy >>> 48);
                                var8_5 = (int)(Proxy << 16 >>> 48);
                                var9_6 = (int)(Proxy << 32 >>> 32);
                                var10_7 = ReflectionInterop.a("A", (long)1914317667398948029L, (long)var1Fixall);
                                try {
                                    block16: {
                                        try {
                                            try {
                                                try {
                                                    ShaderManager = ElytraTarget.S.Z(var5_3);
                                                    if (var10_7 != false) break block15;
                                                    if (!ShaderManager) break block16;
                                                }
                                                catch (NumberFormatException Internal36) {
                                                    throw new NumberFormatException();
                                                }
                                                ShaderManager = Mc.f(var3_2).isGliding();
                                                if (var1Fixall < 0L || var10_7 != false) break block15;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new NumberFormatException();
                                            }
                                            if (!ShaderManager) {
                                            }
                                            ** GOTO lbl47
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ShaderManager = MaceElytraTarget.Q.Z(var5_3);
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (!ShaderManager) break block17;
lbl47:
                                // WatermarkWidget sources

                                ReflectionUtil157 = EnumHolder41.DEFAULT;
                                break block18;
                            }
                            catch (NumberFormatException RenderUtil08) {
                                throw new NumberFormatException();
                            }
                        }
                        ReflectionUtil157 = this.hI((char)var7_4, (short)var8_5, var9_6);
                    }
                    try {
                        try {
                            if (ReflectionInterop.a("A", (long)1881308769847418737L, (long)var1Fixall) != null) break block19;
                            if (var10_7 == false) break block20;
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw new NumberFormatException();
                        }
                        v10 = false;
                        break block21;
                    }
                    catch (NumberFormatException v11) {
                        throw new NumberFormatException();
                    }
                }
                v10 = true;
            }
            ReflectionInterop.a("A", (boolean)v10, (long)1933747813744001180L, (long)var1Fixall);
        }
        return ReflectionUtil157;
    }

    private static final boolean b() {
        boolean bl2;
        long l10 = CrystalDamageCalc ^ 0x912A4C699D5L;
        long l11 = l10 ^ 0x2FED6B740C08L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        try {
            bl2 = B.hI((char)n10, (short)n11, n12) == EnumHolder41.SNAP;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean r() {
        long l10 = CrystalDamageCalc ^ 0x21DBE8AB8D28L;
        long l11 = l10 ^ 0x12338DAC1070L;
        return B.hO(l11);
    }

    private static final boolean hj() {
        long l10 = CrystalDamageCalc ^ 0x4DF0DD5C9F18L;
        long l11 = l10 ^ 0x7E18B85B0240L;
        return B.hO(l11);
    }

    private static final boolean H() {
        long l10 = CrystalDamageCalc ^ 0x3DB1FF575E57L;
        long l11 = l10 ^ 0x37CA27754CCEL;
        return B.w(l11);
    }

    private static final boolean I() {
        long l10 = CrystalDamageCalc ^ 0x7D03C818AF0CL;
        long l11 = l10 ^ 0x3F8B2F07A77BL;
        return B.S(l11);
    }

    private static final Unit i(boolean bl2, boolean bl3) {
        block11: {
            Aura od2;
            int n10;
            long l10;
            block13: {
                boolean bl4;
                block12: {
                    boolean bl5;
                    long l11;
                    block10: {
                        long l12;
                        long l13 = l12 = CrystalDamageCalc ^ 0x363F866DD9ADL;
                        l11 = l13 ^ 0x6C1D42BC7D7L;
                        long l14 = l13 ^ 0x4D2B700C8888L;
                        l10 = l14 >>> 16;
                        n10 = (int)(l14 << 48 >>> 48);
                        s = true;
                        bl5 = true;
                        try {
                            bl4 = bl2;
                            if (!bl5) break block10;
                            if (!bl4) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl4 = bl3;
                    }
                    try {
                        try {
                            try {
                                if (!bl5) break block12;
                                if (!bl4) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            od2 = B;
                            if (!bl5) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl4 = od2.j(l11);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (bl4) break block11;
                    od2 = B;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Entity entity = k;
            Intrinsics.checkNotNull(entity);
            Rotation qq2 = e;
            Entity entity2 = entity;
            od2.w(l10, (char)n10, entity2, qq2);
        }
        return Unit.INSTANCE;
    }

    private static final Unit P() {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        long l10;
        long l11;
        long l12;
        block48: {
            block50: {
                block49: {
                    boolean bl5;
                    long l13;
                    block44: {
                        long l14;
                        block45: {
                            boolean bl6;
                            float f10;
                            Rotation qq2;
                            Entity entity;
                            InteractUtil ml2;
                            long l15;
                            block46: {
                                block47: {
                                    Rotation qq3;
                                    long l16;
                                    long l17;
                                    block43: {
                                        Aura od2;
                                        long l18;
                                        block41: {
                                            block42: {
                                                Aura od3;
                                                long l19;
                                                long l20;
                                                long l21;
                                                int n10;
                                                int n11;
                                                int n12;
                                                long l22;
                                                int n13;
                                                long l23;
                                                block36: {
                                                    block37: {
                                                        block38: {
                                                            Aura od4;
                                                            block39: {
                                                                boolean bl7;
                                                                block40: {
                                                                    long l24;
                                                                    block35: {
                                                                        long l25 = l12 = CrystalDamageCalc ^ 0x312F7985DCBFL;
                                                                        l11 = l25 ^ 0x201677EFE3A5L;
                                                                        l15 = l25 ^ 0x611FD58C07E0L;
                                                                        l14 = l25 ^ 0x4EDF6349D719L;
                                                                        long l26 = l25 ^ 0x21E23821EB72L;
                                                                        l23 = l26 >>> 32;
                                                                        n13 = (int)(l26 << 32 >>> 32);
                                                                        long l27 = l25 ^ 0x2AF27305219FL;
                                                                        int n14 = (int)(l27 >>> 32);
                                                                        int n15 = (int)(l27 << 32 >>> 48);
                                                                        int n16 = (int)(l27 << 48 >>> 48);
                                                                        l18 = l25 ^ 0x1815CF783E37L;
                                                                        l22 = l25 ^ 0x5A0763A9646AL;
                                                                        l13 = l25 ^ 0x1F0B48FEFA6CL;
                                                                        long l28 = l25 ^ 0x46081AF92740L;
                                                                        l10 = l25 ^ 0x6298480B53FDL;
                                                                        l17 = l25 ^ 0x979C623C773L;
                                                                        l16 = l25 ^ 0x14B8633279DEL;
                                                                        long l29 = l25 ^ 0x63D58F1DAA6L;
                                                                        n12 = (int)(l29 >>> 32);
                                                                        n11 = (int)(l29 << 32 >>> 48);
                                                                        n10 = (int)(l29 << 48 >>> 48);
                                                                        l21 = l25 ^ 0x31C68D0811E8L;
                                                                        l24 = l25 ^ 0x3D59610F2843L;
                                                                        l20 = l25 ^ 0x4A4C3922A794L;
                                                                        l19 = l25 ^ 0x5B01DBCF8E5AL;
                                                                        k = AttackEngine.k.s(l28, k);
                                                                        Iterable iterable = J;
                                                                        bl4 = false;
                                                                        bl5 = false;
                                                                        for (Object t10 : iterable) {
                                                                            Internal17 im2 = (Internal17)t10;
                                                                            boolean bl8 = false;
                                                                            try {
                                                                                im2.v(n14, n15, n16);
                                                                                if (!bl5) {
                                                                                    if (!bl5) continue;
                                                                                    break;
                                                                                }
                                                                                break block35;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            od3 = B;
                                                                            if (bl5) break block36;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (k != null) break block37;
                                                                                        od4 = B;
                                                                                        if (bl5) break block38;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    if (!od4.Q(l24)) break block39;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                bl7 = s;
                                                                                if (bl5) break block40;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (!bl7) break block39;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        Mc.f(l14).rotate(e.M(), false, e.C(), false);
                                                                        bl7 = false;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                s = bl7;
                                                            }
                                                            od4 = B;
                                                        }
                                                        long cfr_ignored_0 = 0xF9E07462A99FB6BL ^ l12;
                                                        e = new Rotation(Mc.f(l14).getYaw(), Mc.f(l14).getPitch(), l21, false, null, 12, null);
                                                        return Unit.INSTANCE;
                                                    }
                                                    od3 = B;
                                                }
                                                try {
                                                    if (od3.U(l19) == EnumHolder85.NORMAL) {
                                                        ItemUtil06.W(ItemUtil06.Z, false, n12, (char)n11, 1, (char)n10, null);
                                                    }
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                bl3 = V513Cb.f.s(EntityUtil23.A(EntityUtil23.V, 0, 1, null, l20), l22);
                                                try {
                                                    try {
                                                        od2 = B;
                                                        if (bl5) break block41;
                                                        if (od2.hW(l23, n13) != 1) break block42;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    long cfr_ignoredFixall = 0xF9E07462A99FB6BL ^ l12;
                                                    qq3 = new Rotation(Mc.f(l14).getYaw(), Mc.f(l14).getPitch(), l21, false, null, 12, null);
                                                    break block43;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            od2 = B;
                                        }
                                        EntityUtil08 c62 = od2.G(l17).k();
                                        Entity entity2 = k;
                                        Intrinsics.checkNotNull(entity2);
                                        qq3 = c62.J(entity2, e, l18, bl3);
                                    }
                                    try {
                                        try {
                                            try {
                                                e = qq3;
                                                bl2 = B.G(l17).k().r();
                                                if (bl5) break block44;
                                                if (!bl2) break block45;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            ml2 = InteractUtil.j;
                                            Entity entity3 = k;
                                            entity = entity3;
                                            Intrinsics.checkNotNull(entity3);
                                            qq2 = e;
                                            f10 = B.ho(l16);
                                            bl6 = B.m(l13);
                                            if (bl5) break block46;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (bl6) break block47;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    bl6 = true;
                                    break block46;
                                }
                                bl6 = false;
                            }
                            boolean bl9 = bl6;
                            float f11 = f10;
                            Rotation qq4 = qq2;
                            bl2 = ml2.G(entity, l15, qq4, f11, bl9);
                            break block48;
                        }
                        ClientPlayerEntity clientPlayerEntity = Mc.f(l14);
                        Entity entity = k;
                        Intrinsics.checkNotNull(entity);
                        bl2 = clientPlayerEntity.canSee(entity);
                    }
                    try {
                        try {
                            try {
                                if (bl5) break block48;
                                if (bl2) break block49;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = B.m(l13);
                            if (bl5) break block48;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (!bl2) break block50;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
                break block48;
            }
            bl2 = false;
        }
        bl4 = bl2;
        long cfr_ignored_2 = 0x150A45021EEF3E09L ^ l12;
        InputManager.Z.l(l10, new LambdaFn23(l11, e, 130, () -> Aura.i(bl3, bl4)));
        return Unit.INSTANCE;
    }

    private static final boolean Q(ItemStack itemStack) {
        long l10 = CrystalDamageCalc ^ 0x5ACC08574FE7L;
        long cfr_ignored_0 = 0x288D4BE3516D328BL ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return itemStack.getItem() instanceof AxeItem;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Aura.ab = KeyCombiner.a(8721079635795395869L, 7179285690535356171L, MethodHandles.lookup().lookupClass()).a(220424017988401L);
                        EnumHolder135 = var20 = Aura.ab ^ 76216052708358L;
                        var22Fixall = EnumHolder135 ^ 39452853490636L;
                        var24_2 = EnumHolder135 ^ 112677757688889L;
                        var26_3 = EnumHolder135 ^ 62494464709862L;
                        Proxy = EnumHolder135 ^ 21126864476024L;
                        var28_4 = (int)(Proxy >>> 32);
                        var29_5 = Proxy << 32 >>> 32;
                        ShaderManager = EnumHolder135 ^ 51132337375229L;
                        var31_6 = (int)(ShaderManager >>> 32);
                        var32_7 = (int)(ShaderManager << 32 >>> 48);
                        var33_8 = (int)(ShaderManager << 48 >>> 48);
                        var34_9 = EnumHolder135 ^ 18450386781903L;
                        var36_10 = EnumHolder135 ^ 88625998651677L;
                        var38_11 = EnumHolder135 ^ 60111449299705L;
                        var40_12 = EnumHolder135 ^ 76659163314513L;
                        var42_13 = EnumHolder135 ^ 5055988292874L;
                        Aura.hb = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)8996379074815699185L, (long)var20);
                        var11_14 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_15 = 1; var12_15 < 8; ++var12_15) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_15] = (byte)(var20 << var12_15 * 8 >>> 56);
                        }
                        var11_14.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_16 = new String[130];
                        var16_17 = 0;
                        var15_18 = "D\u00aa!\u00b9i\u001aEf\u00e7\u00e4M\u009f\u00b9nr\u00e3\u0010q\u0085\u00fd\u00e3E5\"\u0019\u00b6\u00df\u00ab\u001e\u00e6U\u00aa\u008a(\u00c3\u001a\u00a3\u00d3#\u00a6\u00ca!hZ\u0000(u\u00f5\u008bZ\u00d7% K\u00b3b\u00fb\u00c3\u00eep\u00ad\u0085\u00acyEz\u0083\u008fUR\u00f2\u00a9}\u00b5\u00883\u009c+\u00bd\u00f2\u007f\u00be'QT\u00b0\u00a1\u00e0,\u00cb+BcYV\u00d9\u00fb:=)Mu\u00c2l\u0012\u00f8\u0016\u00ff\u0099\u009d\u0001\u008e\u00fc~\u00e8\u0088\\KA\u0092H\u00faaA\u00f5\u001bQ\u009c\u00d6\u0012A\u001c\u00a0\u00dc e\u00bbn(\u0014/\u00c8Zi\u00b7Y\u000f\u00f9\u00bb\u0094>\u00d6h'6E\u00b5\u001bhDwYlQ>\u00ea\u00ef :\u00d5i,\u009c|\u008e\u0002f\u00d89q\u000b\u00e1\u000bq\u00fe\u00d8p\u00e1\u008bK2\"\u000b\u008a#\u00c6de\u0001\u007f\u00e6\u0007\u00fd/l\u009cJ\u0013K\u001fF(^`\u0090\u00fa`\u0090jvs{H\u00c2\u00d6\u00cbm\u0087\u00edQu\u00ca\u008a\u00c1\u00eb\u00f1c\u000fU\u00c6\u00c7\u0095\u00e1\u00dc\u00baX\u00e6\u009d]#\u00eb<\u0018+\u008a\u00f4\u00f4\u00af\u008e\u0012\u0014G\fkJ\u00e3i]\u00dc\u00f1I\u00f1p\u00c7\u0091)A\u0018h\u00990\u00b2`\u00f5V\u0001\u00a1\u00aa\u00fc&\u00c2\u0086\u00a9\u0082\u0018\u00cb\u007fv\u00f1\u0093\u00dc \u0018\u0092\u00e0\u00ed\u00bd\u00a6SyO\u0090 o\u00c1\u00f0M0\t\u00822@'\u0089\u0004O\u00cd(\u00a9F\u00ea\u00c7\u00f0`\u00a3\u00b6\u00cc[\u001f\u00b5\u0089\u00cd\u001a_\u00cavj\u00e6\u00b1\u00fc\u0018?\u0092Y\u00fa\u0011\u00c8Aq\u0097\u00d0\u001d!=\u0091\u00f5\u00bc\u00d0 r\u0095\u00e5z\u00b2AX0\u00b7\u00ec\u00e7J$\u00f8\u00ccydwt0\u00a0W\u00e1\u001a\u00a5\u0086\u008e\u00e5\u008f\u0098PQ\u0018\u00ff\u00d58\b\u00ad%\u0081\u00fe\u009d\u00923\u0004\u00ed\u00df\u00c2\u00f7\"k&\u0003P`\u00a3k\u0018\u00b4\u00cc\u0005<\u0017\u00edJ\n\u00ed\u00cc\u00a4\u009d\u0090a\u0087k\u00ee\u0090\u00d8\u00d3\u001c\u0005\u00c3\u00a70\u00b5\u0083\u00e6\u0083\u00ce\u001c\u0084>\u007f\u0006\u0090^\u0092\n\u0011(\u0080\u0011\u00d2\u00aaw\u009e0\u00dd\u00a5m\u00f5\u00b0WY\u0006\u00d8\bJ\u00b2\u009c g\u0085\"#\u0085\u00d2\u00bes\u00bd\u00de\u00b3@c\u00a7C\u0080\u00cc\u00afj\b\u00ef\u00ab\u00d3Bq \u00d9\u00e9/\u00f60M2\u00a6\u00de\u0017~\u00e8\u00a0\u00c6.\u001c\u0087\u008d=~\u0083\u00a3\u00d3\u00f5d\"\u00d1,+\u00f3\u0099S\u0019\u0082\u00bb'*\u0002k\u00ad\u0003\b\n\u00aa\u00d7\u00bfS\u0094\u00ea\u0017(\u00ee\u00c5\u00ba\u00f8\u00d9\u00ca\u00b1\u0096\u0000R:\u0002\u007f\u008du\u00f8\u008a3\u00f0\u007f\u00fb \u0081\\O\u00dfJ\u0086Hv\u001d\u00bf\u00e5\u0082*\u009c\u0012i8\u00e2\u0010\u008b\u008a\u009b\u00ac\u00a2MC\u00f0A\u00d0|lJ4Z\u0016\u0010\u00fb~=\u00ee\u00f1>\u00981\u0087\u00eb\"\u00e3q\u00ba\u0000_H\u0019\u00ffCp%\u0090\u00b74t\u00b4\u00df\u00d5\u00aa\u00d3\u00beCY\u0085\u00a8\u00ce\u00ff\u001c\u00a9\u00de\u008a\u000f/\u00c6b\u009a\u00e8\u0012\u00e9\u008a\u0016\u00c0:'\u00e4\u0098NF\u00b0Bze|\u000b[\u00a6\u00cas\u000f\u00f7\u00f0\u0095k\u0013,Y\u00afP\u00f1\u00c4_>X\u00a04\u00f0\u00d4< \u00d1\u00b1\u00fc\u00ca\u00b9TNB\u00efc\u00f4\u00b0\u00a1\u001a\u009d\u0086h~p\u00af\f\u00ef\u009bC\u00a9Q_\u008b\u00d3\u00bbH^\u0010\u00d5\u00f3k\u0003\u009b\u00e0\t\u00c6\u00c5C\u00e7\n\u00d4*|\u00ab\u0010\u00fd+0\u008e\u008b\u0004\u00cav\u00da\u00e7\u00a5\u0013\u008fD\u00bd8(\u00ff\u0082\u00deq\u001c\u0099X\u00dbk\u0011\u000b\u00cb BowSpam\u00ddc\u00b7t0IT\u00c0\u0099\u00a3>d\u00ffG\u00eb7#\u00a1\u0087\u00c7\u0004\u00f8\u009eK\u0019(\u00051\u00f2V\u0097\u00e3\u0001\u0091\u00c1\u00c6\u00c57\u0012\u008d\u008c\u00abI\u008f\u00a7\u00d6\u001c\u00edp\u00bd\u00de\u0084l\u0097Q\u009e`E\u00e9\u00e1dP\u00d6\u00e5s\u00e9(m\u00d3\u00c6\u00df\t\u009d\u0096\u00b0\u009c\u0088;\u00fb\u00b0\u00f3\u00de\u00e2\u0005\u0005t\u00d6\u00f9\u00a8\u0012#f\u001eN\u0094|\u00b84\u00e73\u0083\u0096\u00bd\u00ab[dS \u001c\u00cdj\u0003H\u0090\n\u0003\u001a\u00ff\\\u00c7\u0091\u00c9-+\u00d6\u00d9a[\u0090V\u00a9d\u00a1>\u00ffF@SzR\u0018\u00ea\u008b[\u00a2\u00b4\u00c6\u0007\u00a7\u0083\u00b4Z\u00ae37\u00b9\u00eaC\u00ef\u0006\u00a9Uu\u00b4r\u00187iM8~\u00988\u00e4c\u00064\u0093\u00e4\u009b\u0082\u00ea\u00b6Fn\u00a8\u00e1Ce\\ \u00f56\u00a5)\u00b2.@\u00ec\u00e7\u00bf5\u0087\u00db\u00b1\u0015\u0091\u0019\u00ee\u00de\u00c9\t/Q8\u008f\u00e3\u0087\u000f\u0093$\u00bf\u00bd\u0018\u00c2o\u00f9\u0095,>\u0080\u00ef%\u00f1\u00be\u00abt\u008eE6i\u00a2\u00d7\u00d8vW\u001e\u00d0 \u00dd\u00b3q\u009c\u008dc[\u00cb\u00e4\u00ad\u0007G\u00eb\u00dc\u00c8\u00d3\u00c8\r\u00a3\u0006\u00da\u00d4\u008b\u00f0\b\u008d\u00c6\u008aM\u0019i@ jk\u00c6K\u0088Q\u00e0\u009ct\u0087K-\u008c@\u00d7'\u0095\u00ba\u00f2x\u009a\u00b5Y\u008d\\\u00be\u00b8[\u00bb\u0011'\u00e1\u0010\u0088SW\u00a6I\u00e0\u00c6\u008b\u00ce\u00af\u00adQ\u00d0R#\u0001\u0018r\u00e8\u0096E1\u008b\u0006\u00b7\u00bd\u00c1'\u0088M\u00e22EQ\u00a4Fx\u00a8\u0097\u00bdW8&W\u0002\u00ef\u008ee\u00f6L\u00e4\u0099\u00da\u00e3\u0017s\u00c8\u00d7jL\u0094g\u00af\u0005\u0018\u00be\u0016\u00d90\u000f+M,\u0013V\u0082\u00eb\u0086\u00ee\u0015\u00d0\u0099\u009a)\u00bd!\u00db\u00cf\u0010\u00bd\u00f6\u00c3\u00de<\u00be\u00bc\u000f\u00dc(KI\u001b6\u00a2>\u00df\u00d2-\"B\u009a|\u00f8\u00d6\u00cet|#l\u00af\u009a\u001es\u00a4\u00ed<\u00a2\u0006n\u00a1\u0004G6\u00dd\u00fe\u00186e\u0010\u0010j(O\u00c9\u00b2\u00e75\u00c6\u00fd\u00c0\u00b2t-i\u00ab\u00c3\u0018\u00bc(\u00e9^\u00a3L\u00b1-\u001f\u00c5e$\u0099\u00dckr\u00a7\u00e9\u00a9\u0086\u00deO\u00ef\u008bx\u00b4\b\u000b{\u0013F\u008b\u00f1\u00e6w\u0013\u00e4\u00e0m\u000f\u00db\u009b\r\r\u008c\u001b\u008f\u00bf\u008c\u00dc\u00caf\u00ca\u0090\u0098\u00d5\u00d1\u008a\u00b7\f\u009f\u00bd\u00ca5\u00b3\u00f6\u00d9\u0083\u0091\u00feV\u00d9\u00ef\u00f3-\u00fbH\u00cb\u00e1W\u00e8\u0006b\u000b\u00e38\u00e3\u0000\u0084\u00d8\u00bf\u00af\u00c2\u00bc\u00e5u\u00cb\u00c0\u0010\u00f3{Y\u001d\u00fbm3\u00bf4U\u00f7O1t\u00e2\u0011wU\u00ea3\u00fe\u00ba\u0096\u00b5jX\u0015\u00d9\u001a\\D\u00cc8\u008e\u00c9\u00b1\u00e9T\u0013f\u0095 \u000b\u00e5\u00aa\u00b48\u0098;1\u009d\u0007g\u0013\u0090\u00c3v\u00c9\u00a1\u00a0\u00ac#0\u00ef\u00c16j S\u00c5~\u001e/\b0\u00bbO\u00fe\u00a27\u00c3\u00a4=\u009d\u0013t14\u00d2\u00cc\u00c3\u008d\u00cd\t\u00cc\u00f6\u00e6\"\u00a6\u00acA\"S(CND@*\u008fe;\u00c0\u008f;\u00d6\u00cd\u00cb\u00d5b\u00cb\u00c8\u00ee\u007f\u000f{\u0003%\u0001-\u00cc55\u0014\u001f6\u00fd\u0013\u00a8\u0086>G,\u00ae\u0010+\u00d4\u0011s\u00d7\u0010\u00a1\u00bf\u00e5\u00fa\bSB\u00d9\u00b9\u00db()\u00eb\u0091\u00fd\u009e\u00a7\u00ee6G\u0093\u009c,b\u00ecSv\u00ae\u00d4\u00ef\u0003\u0006\u00b1\u00f2\u00c8DHzT\r\u00c2\u009d\u00fe\u00a6\u00f8v\r\u0010\u00976@\u0010lu\u00c0# \u0088\u00c2M\u00d1BA\u00f4@MG\u0099`\u001c\u001d[\u0081\u00bd\u00d1\u0099$\u0092\u001bvRb\u00d0\u00d0q9\u0015\u001b\u00e2k\u001c[\u00f8\u00f1G\u009a.O\u00c1\u00bb\u00f9U\b0!!18\u0016\u00b8\u00c9~\u0001\u00dfhn\u00f1DO\u001c\rdR;\u00bf\u00829\u00e4\u00be8W\u00d9\u00b7\u00e8n\u001b\u00ec\u0000\u0080.\u00e8\u00a2w\u008eH\u0081K\u00e4\u00ccCE\u00cd\u00d7\u00cd\u00ea`\u0099\u00c0\u0095\u0098\u0011\u00ac:\u00e0M(\u00c6n\u00b2p\u009a\u00b9\u00d2\u00a5\u00b8\u00a7\u00a3\u00dc\u00d4\r GUi\u009b\n\u00d0\\U\u00a8\u00f6\u009dd\r\u00cbB\u008c \u00fb\u00fch\u00c0\u00f5\u00b9*l\u0018\u00c112e\"\u00d3\u00cd=h\u00a1\u00f6\u00838\u0088\u00d5,\u00fc\u00d1\u00fc\u00ddKA1\u00d0\u0010V\u00cb\u00da\u0097\u0089@^sd^\u001co+\u0097?\u009c\u0018v\u0005C\u00db>\u00e97pV\u009f\u000bIW\u00ccJn\u009e\u0092\b\u00dbz\u00c2\u00a8Y\u00109\u00b7csx<\u00fa\u00fb\u00d9\u0017\u00c6t\u0094\u009eEH\u0018\u00f6\u0088\u0084\u00a3\u0014M\u00d3\u008a\u00e4:\u00e7|\u00besE\u00e7\u00d90\u008f\u00e2\u00dd\u00b0\u00d5\u00f7\u0010/>\u009d}\"\u00aa!\u00e9\u009e\u001b\u009fm1y\u00ed\u00f5\u0018\n\u000bH\u00a8gM\u0015\u00bd~e\u0011\u00f6\u00b1U\u00bd>\u00e2a\u00ad\u00e8g\u00ad\u00e3\u00c6 \u0002\u0098\u00af\u001a}\u00b2.\u00edf\u0004\u0013\u00d9\u0084}\u00d2\u00f0@-j\u009cp\u00a8\u009e\u00b3`\u009bM}\u0019\u00f2zJ\u0018\u00e6\u00b0\u00ed\u00b9\b\u00b4\u00c3\u00ad\r\u00c9=H\u00e4\u0015^+\u00d4z\u009f5\u00a59\u00fb\u00ec\u0018Rd\u00bd\u00c1'\u00dfZ\u008ae>9\u001d\u00f4h%\u00b1\u00f6\u00da+\u0096\u00df\u00a6Q\u0088\u0010R\u00ab\u00d8\u009aLMqQ\u00afu\u0001P\u0012\u001f_\u0000(V\u001bbl\u0087\u0083\u009b\u00b1\u00dfx\u00f2\u0088\u00b8\u00a6\u00dbe\u00ca\u0089W\u00b7\u0098\u00d2U\u00ad\u0017\u00c1?\u00bcu\ndP\u0000\u00fd\u00bb(\rl\u00ee`\u0018\u00a7=\u00c5HO,\"\u00d5\u00b4&\u00be\u001f\u00ff\u00bc(\u00ae\u00f7\u00e9\u00b5\u009f\u00a9\u00fcv\u0011(v\u00e4]\u00d9\u00fa\u00bb\u0094\u00d7\u00f1t\u00a7\u0099X\u00aa\u00dcl\u00d9\u007fS\u00c1^,\u000e\u0083\u00fd\u00c1\u00d4\u0081\u00a3\u007fD\u00b0\u0019\u00fd\u0099\u00c4%\u00b9)\u00f6 5\u00a2\u0014\u001dJ\u009c]\u00d4l\u0014\u00bc\u00e4o\u0093_,M\u00dc\u0095\u001c\u00f9\u00dc\u00e3p\u00b4.\u00e6\u00d9t\u00fc\u00b4\u00ed ?\u00db\u00e1\u0098\u00ac\u00e0\u00f3K\u00e52\u00dc\u00d4\u00a5\u00d7\u009a\u0088\u00e5nWB,\u00e1\r\u00f0\u00d5\u00bdC\u00c7\u009e\u00cd\u00dcD(\u001e\u00ed\u0098\n\u00df\u00c9\u00f8\u0011I\u00dd\u00f7\u0014x2]\u00aby\u00ba\"\u001e\u0082\u00d1~\u001fz\"\u001e3\u00d4Rj3\u00d6\u00ab\u000f(v~\u00da\u00b8\u0010V\u008c Jh5q\u00bf9\u00a4\u0005\u00a4\u00a0M\u0092\u0083 \u00a5q:\u00e9\u00d2\u00f8|\u00ba\u0016 a3\u0091\u00bb\u00c6~\u00c5\nC\u0090\u00bf\u00eb\u000e\u0095\u0005\u00dd\u0088^\u00df\u00d2\u00d7\u00bc\u0018\u00d3}r{\u00d3y\u00e1\u008f\u0093\u00f4\\r\u00c9\u00a2\u0099\u00efAT\u00ca/\u00c4+\u00b3\u00c4(\u0007\u00ff\u00a3\u00cd\u00e8\u00e294\u00d8\u00ef\u00ee\u007f\u0099if@PIDe\u00ea\u009e-\u0014G\u0015.#\u008e\u0094j\u00b1'\u00a5\u00a5xN\u00a3\u00ad\u00b5 \u00cbM$\u007f\\8\\\u00f4_Z\u0099M\u0097Zkp\u00b0\u00a0\u00ff\u009a\u00ef\u00bb\u00ca<\u00a4\u0019\u00c4\u0098\u00b3\u009c#\u00ac \u0093j\u0094l\u00bb\u00d1\u00e4,)\u00f5\u00a8S\u00e6\u0019\u00c0k_./p\"\u00ac\u008ey\u00ec\u00daR\u00b0zH\u009eh(\u00e0\u00d9\u0097\u0083$\u00b4R\u00aa\u0003\u0011r\u00bd]M\u00f0\n\u0096xay,}\u00b9JH\u00ef\u00f0\u00bc._\u001e5\u008e\u00a4\u00cc\u00d02\u00f6}H(+\u009a\u001d\u0095\u00c3\u00b1\u00dcm\u00d9q\u00c8\u00faz\u000f\u008c!\u00ac\u00b2L\u0003\u0081u\u00bf@I\u00fd\u0080\u00b8\u00e5\u00acFX\r\u0080\u00e1O\u0018\u007f\u00f3\u00aa\u0010\u00a2\u00cb'\u0018e\r\u0006\u00bd\u00e3>\u00a2\u00a9$\u00f0\u00f9\u00cd \u00f0$\u00f5\u0081\u008c4\u00ec\u001c\\\u00b8cL\u0013\u000321\u00d6D\u00bf\nm~\u00fd\u00db\f\u00bd;\u00fcW\u00b5\u0017\u001e\u0010j$\u00bf\"\u00fc:4\u00d5s\u00ee\u00c1\u00c9\u00ec\u00a1=\u00a6\u00180+\u0081I18hP\u00ee*\u0088\u00f7+\"\u00b0c0h\u00d1*0H7\u00bd\u0018q\u0001!\u00ca\u00f4L`\u00bb\u00cd\u0096\u00b8~a\u0001c8\u00e9\u00a5\u0005\u008d\u00a1\u00efH\u00ba \t\u0091\u00fd\u0085^E\u001b\u0013\u0092\u00cc\u00d7\u00e3uN\u00be\u00e5\u00fck\u00f9\u00bd\u00ae\u0093\u0000h\u0012g@\u0019\u00e0e\u00ec\u00a2\u0018)\u00d7I\u00e5\u00cc\u0019oC\u00bf\u00b5;\u0001\u0080\u00a81G\u00b1\u00b6?\u0006\u00de}I\u00b3\u0010\u008f\u00d2\u0089@aKY`\u007f\u00a04\u00d7;GFD\u0018p\u0005\u001c\u0012\u00ac\u008e\u00cd_\u0082\u0083\u00cfN\u00b7\u00b5\u00bf\u00b0\u00c7\u00b2\u00acb\u0019\u0010:7\u0010\b!xr\u0092\u008a\u0098\u00fcl\u00872p\u00aa\u00e8g\u00fa\u0018\u00fbr\u00ae4\u00d2=LG\u00eb\u0018,Hw\u008c T\u00b6\u0018v\u0006\u0003\u00fd\u00d8\u00be(\u00b7\u0015o\u008as\u001d\u001b\u00das[\u0013\u001fi\u0085\u00aa\u00e0\t@\u00ee\u0088\u00af\u00a3\u00a0\fW\u00fd&\u00b8\u00e7U\u0010\u0090\u001d_\u00f1*\u00a4\r\u00d4C\u0018\u00c6@\u0081\u008e\u00da\u0019)\u0015\u0007\u00a9\u00e9,C\u0016\u00f7$,\u00ce\u00f3k\u00a7k]\u00fa \u00d4\u00c2\u00c4\u0007\u00dc\u00b9\u00f0\u00e9\u00c23\u00e1\u0001=\u00dd4R\u0001\u00ad\u00dc\u00edzR\u00e9\u00a3\u00f2\u008c\u00cc\u00aaF\u0001K.\u0018\u0088\u0011\u000f\u00a6\u00ff\u00a8\u0018\u00dd\u0012\u00e8kU\u001e\u009d\u00b6\u00c4)\u00d7\u0082\u0094'\u00f7\u0093N \u00f58\u0080\u00af\u000e\bz\u000f\u0010{\u00afv*wF\u00db\u00f8\u00af\u00e4^\u00fc\u00fc\u00e365\u00a3\u00e75*Q\u009e\u00a6(\u0080'8\u00c2\u00bc\u0013Qf\u00a7\u00c2 \u009c\u0088\u00ee\u00cb=4\u00bc\u0099\u00da\u00fd\u000f$\u00ae\u0086\u00ae\u00c7\u00a7\u00ae\u00ec\u00fd\u00ca\n\u00ae\u00b8\u00faz\u00dc^\" \u00b8C\r3-an\u00ba\u00d1\u0098\u00e9Y\u000eF\u00e4@\u00ddp\u0084\b\r_\f\u0007\u00af\u008f#\u00f6\u00ae\u00ad\r\t \u00c30\u00cc\u00b5\u0015\u00fe\u009a5\u00e8'\u00ea\u000b\u00ef\u0000\u0091\u00ce\u00ecx\u00150\u00d7E\u00be\u0096\u000b\u00df\u00f4\u001a\u00e9\u00a1KY(\u000ex\u00c4t\u00c2v\u0080\u009f\u00be1\u00d6]\u00ed\u00df=\u00ca\u00f6\u0091\u0080F\u00eb^\u00a28O\u00a0K\u001e$\u0098-\u008b\u0001\u00ad\u0007\u00bc\u00a7\u00a2\u0000\u008f\u0010I\u0083\u0018@\u00ef]ah5\u00b3\u00bf\u0019\u0095\u0005\u00944 \u00da\u00a2\u001aE\u0003\u001e1\u0010\u0084\u00f5\u001bM\u0006\u0011\u0082\u0014\u00c9\u008bd\u00e2x\u00a3\u00f2\u001d\r\u0082\u00dc\u009b0Z\u00c0\u00bb(\u00be\u0093*\u00a7\u007f\u00c5\u00ad\u007f\u00c9\u0087\u0082\u00a7\n\u0011O\u000e\u000e\u0083d\u00b7AU+\u00eb\u00a3\u00e6\u0014Au\u00d3\u00e2\u00cb~r\u0089'\u001c\u00b6\u00bbS\u0018sA\f\u001d\u00cb{yXx\u0095\u0096\u00ca\u00b2\u0018\u00cb\u00c2\u00c7\u00ff\u008cE\u00ba\u009a\u00e19(\u001d\u0083-\u001c5(;\u0002\rkw\u00bb \u0081\u00d5\u00c9bG\u0086\u0084\u00a5&\r?\b\u00ce{3%\u00a9\u000e\u0081\u00b5\u009f\u0092\u0097\u00fc\u00b62\u0000\u0010\u0088\u00f6\u0003P\u00f5\u00bf\u001e5L\u00d4\u000e\u008cMz\u001c\u00dd(\u00a1\u00ac\u001e&\u001b\u00e7\u0092+M0\u00c9XE\u00b0\u00cd\u0091\u0098`\u00bc\u001f\u00a3\u00e6\u00c7<\u00a5\"\u00ae\u00dd\u0086l,\u001dH\u00c6\u00e6x\u00ac\u00b3\u00ab\u00c1\u0018\u00f5\u00f0v\u00a6\u00ef\u00c42\u0081\u00cb\u007f\u00cbKp\u0089d\"5ba\u00a5\u008co\u0080\u00f40\u00e9,f\u00ea\u00f4?\u00e5\u00a7f\u001d\u00bc\u00ff\u0082\u000f\u00b6\u0094\u00be`\u0097f\u00de\u00e1PLI[\u00f1-\u00f9_\u00eb\u008a\u00d4X\u00a8\u00d4\u0014\u008du5\u00c9r\u00ea'wg\u0001\u00bd8f\u00f4\u00c1H\u00bez\u0098\u0088k\u00b3P\t\u0098\u00b5\u00b1\u0002\nC\u00d6\u00fd>K%mG\u00ef\u00da[\u00dc\u009f\u00daa\u00c5\u00ff\u00e9\u00c1\u009c\u0080\u00c2 \u00e4\u00a8\u0092\u00d2\u00bf\u00d5\u00f6\u00f2\u00d3s\u00c4\u00acIQ\u00ec\u00c7\u0018\t\u00ee\u0095\u0005\u008a\u001c'\u008a\u00c9TOv\b\u0000\u00954\u001dN\u00b7\u00d5Zs\u009c\u00d9\u0010\u00f1\u00fcu\u00cdl1;t\u00ba\u009a\u00ee\u00ca\u0097\u0017v\u000b\u0010\u00f1\u000fH\u009e\u0085A\u0099\u00a7\u00df5_v\f\u009ft\u00dc\u0010>\u00a1\u009aOS\u0096}qA ,\t\u0013\u00a8\u008f% \u00cb\u00ef'\u00fc\u0015\u00f8\u00ea\u0011\u00e5\u00b6\u000f\u0017r\u0010k\u00aa\u00e8\u0012\u00a3\u0003\u0085\u00e2\u00a3W\u0019\u00ed\u00ba_\u0098\u008bm\u00c4(.b\u000e\u0085\u00a8g\u00c8'\u0088\u00b1\u00b3]9\u00e8\u00ec\u00af\u001a\u00a7\u0016\u00cd\u001dxm\u00d1w\u00dc\u007f\t?*:k\u0015|+\u00db\u00b9cs\u009b(\u00ba\u00054\u00a8\u00a4$M|\"\u00c8I.\u00ff\u0091\u00a8p\u007f^\u00b8\u0013\u00d6N+\u00f7Iq\u000e\u00df\u00ed\u00b1\u00f4\u00a2\u008d\u00b0\u000eb\u00b2e0\u0092\u0018\u00a4\u0086\u008e\u00cc\u00aa\u00efV\u0086\u00b2f\u00ef\u0098%\u0015Ys8\u00a5\u00e8\u00db\f\u00d8\u0088\u00f7\u0010i\u00b6~\u009e\u00ad\u00169y\u00f9\u00c7\u0000\u00bb|\u008eO\u00ebx\u00d2\r\u00e2\u009e{\u00c4\u00d8t\u00aa\u0098\u0011\u00a6\u001c\u00ef\u00e2\u00f9\u00d4u_\u008b^\u00be:\u0011\u0015\u0091\u008f\u00f3\u00dcV\u00d2\u00ea\u00d2\u00f8\u00f0\n\u0088\u009e\u0091\u000e\u00b7F\u0099L\u001a\u00be\u00aa\"\f\u00c8=\u001b-\u00df\u00c17\u00fa\u00c7\u00ff[\u00be\u001c\u009b\u00a3\u00a2>32KH\u00ed\u0016\u00d8\u0083\u0080\u00d6\u008b\u00d8\u00a1ElC\u0098\u0003HE}\u00e0\u000b\u0088C\u00c1\u00afj!\u00afb\u009c4\u00a44\u00a7\u009e\u00d4*WatermarkWidget\u0097\u00c2\u00b7\u00eb)\u00f7\u00bfN9\u00ec}\u00f7\u0085\t(\u00c8-\u00c0\u00dd\u001e\u00e3F\u00c1\u0012n\u00d1\u0099P\u008a'\u00e0\rg>\u00a5>\u00f8\u00f3w_s\u00cf\u0092h\u00d0L\u00041v\u0001\u00df\u00f0\u00f6\u00f9\u0086 \u00d6\u007f\u00a5\u008f\u0001\u0080KbM\u008c\u0088\u0091iw\t\u008a\u0093\u00de\u00a0\u00a0\"r\u00a0\u009c>\u00bc\u00d6@\u00042(\u0007(\u00ef\rH\u00ce5}\u0098\"\u00d6k\u0083\u00d7[ \u00c2\u000e\u00a0^b\u009fs\u009f6\u00c5\u0019o\u0002\u00f5\u00b3\u008a Q\u00f4&\u008d\u00caZ\u00b2\u00c6\u00828\u00ce\u00e8,O\u001d\u0011\u00f4O\u0095.\u00ec\u00e4a\u00eb\u00d5h\u00e1 m&V\u0097\u00ed\u00e7!\u0089\u00a1\u00bc7}\u00e8\u0007\u0012\u0084Y<\u00e0E\u00b7\u0018\u00f5\u00c37\u00c9\u0088q\u00ecH\u00a5\u0093Ht\u0010\u0089h-\u0018\u0088\u00b1_)rf\u0093\u0003z\u00f5\u00a0\u009d5\f\u009c3L\u00fb^\u0082\u00e4ss\u0094\u0018z\u0089\u00f7nhY\\N\u0002\u00b1\u00b8\u00d0u7?\u00f6\u00e1\u00bfo\u00f6\u00df7\u0017\u00a7 \u0016\u0000M\u00f2\u00d0\u00da\u00e4\u00d9\u00a9\u00ffG\nh\u001a\u008a\u00afK\u001d,w\u00a3*\u00f1\u00e2p%x2\u00cb\u00b3q\u00d1\u0018\u00f0\u0089\u00ae>\u00ec\u00ca\u00e1\f\u00f0\u00d6\u00e0Kb*\u008f\u00ad\u0086\u00ae<\u00bf\u00aa\t\u0098\u008a \u0010\u00a8\u00bcUH\\)\u00a6\u008a\u00ac\u00ef\u00f8\u0084|\u00d04\u00d9.s\u00f1\u00f9\u00b6\u00ce\u00b2bC\u000fs\u0091\u00cd\u00bc6(xf\u0003\u00e5\u001c\u00f7\u0017\u0018\u0017e\u0015n\u00e8\u00cf\u00fd/\u00cfb\u009a\u00f4\u00f9\u0083[\r@\u00c3\u00fd:'\u00de*\u00b9\u00faL$<\u00b3NDS@}\u00a5GD\u0088@\u00de$D\u0018\u00b1\u00ea\u000b\nol\u00cf8\u00cb*\u008e\u0092\u00bc\u00fa\u0088m\u00ac%Q\u008b+9y\u00c0\f?\u00b9\u00ff\u001c\u0097o\u0014\u001e~5\r\u0083\u00bb\u00b9\u00fc)\u0015L\u00cbF\u00bf\u00d2\u00c7\u0084\u0085R\u00b7\u009b\u0087\u0010\u0007\u00f4\u001d~\u0019/\u00c5\u00eaL\u00d3usi\u00f0@\u00f6\u0018\u00fb.\bR\\\u00b0e\u0015\u00b0\r\u00a9\u00ef\u00c9\u0088\u00d9\u00d7\u00cc\u000b\u0086\u0007\u00b4\u0088\u0007\u00cd(\u0081q\u00a5\u00c3\u00b5t\u00a4\u007f\u0000\u00f8mm\u00b2\u00968\u008c\u00ca$\u00f0_\u00e1B\u00f1\u00ba\u0000:alw\u00deDH\u00f4E',fqA\u0087 u\u00ec\u00fb\u001d\u00f9\u00a1\EcExploit\u00e8\u00a4\u00c4\u00a2\u009a\f\u00e2\u00d9\u00dd\u0096l_\u00c7p\u00e7} \u00b2\u0098\u00c6\u00ebY&\u009c8\u0087\u0004\u00cb\u0017\u00e9\u0018wWx\u00d6\u00c1\u0089\u008f\r\u00e3\u00ab\u00e3\u00ef.\u00ab\u00f1z\u00cd\u0016%\u00a0\u0003\u00c8\u00cd\u00e4\u00b5^\u007f)\u00a4\u00a5\u0088X\u00e0\u0090Hw\u00c1`X\f\u008eS\\\u00138{\u0007\u00ba\u0001) (\u00ba\u00a6\u00c0+PYq\u00ba\u0011\u00fa\u00abD\u00ac\u00f72>\u008b\u00f0C\u0099\u00d5\u00f6x\u00d0\u00ef'\u00dd<\u009c\u000e\u00e2(k\u001a\u0000\u00b8\u00c1\u00bd\u00c9\u00daX\u00b1\u00e9\u0085\u00b8\u00d9n\u0006\u00d1\u00d8C\u00d7vO\u00dd\u00a6\u00f7X9\u007f\u00c7\u00c1g\u0086\u0088\u00b7\u0092:4\u00e1Tq";
                        var17_19 = "D\u00aa!\u00b9i\u001aEf\u00e7\u00e4M\u009f\u00b9nr\u00e3\u0010q\u0085\u00fd\u00e3E5\"\u0019\u00b6\u00df\u00ab\u001e\u00e6U\u00aa\u008a(\u00c3\u001a\u00a3\u00d3#\u00a6\u00ca!hZ\u0000(u\u00f5\u008bZ\u00d7% K\u00b3b\u00fb\u00c3\u00eep\u00ad\u0085\u00acyEz\u0083\u008fUR\u00f2\u00a9}\u00b5\u00883\u009c+\u00bd\u00f2\u007f\u00be'QT\u00b0\u00a1\u00e0,\u00cb+BcYV\u00d9\u00fb:=)Mu\u00c2l\u0012\u00f8\u0016\u00ff\u0099\u009d\u0001\u008e\u00fc~\u00e8\u0088\\KA\u0092H\u00faaA\u00f5\u001bQ\u009c\u00d6\u0012A\u001c\u00a0\u00dc e\u00bbn(\u0014/\u00c8Zi\u00b7Y\u000f\u00f9\u00bb\u0094>\u00d6h'6E\u00b5\u001bhDwYlQ>\u00ea\u00ef :\u00d5i,\u009c|\u008e\u0002f\u00d89q\u000b\u00e1\u000bq\u00fe\u00d8p\u00e1\u008bK2\"\u000b\u008a#\u00c6de\u0001\u007f\u00e6\u0007\u00fd/l\u009cJ\u0013K\u001fF(^`\u0090\u00fa`\u0090jvs{H\u00c2\u00d6\u00cbm\u0087\u00edQu\u00ca\u008a\u00c1\u00eb\u00f1c\u000fU\u00c6\u00c7\u0095\u00e1\u00dc\u00baX\u00e6\u009d]#\u00eb<\u0018+\u008a\u00f4\u00f4\u00af\u008e\u0012\u0014G\fkJ\u00e3i]\u00dc\u00f1I\u00f1p\u00c7\u0091)A\u0018h\u00990\u00b2`\u00f5V\u0001\u00a1\u00aa\u00fc&\u00c2\u0086\u00a9\u0082\u0018\u00cb\u007fv\u00f1\u0093\u00dc \u0018\u0092\u00e0\u00ed\u00bd\u00a6SyO\u0090 o\u00c1\u00f0M0\t\u00822@'\u0089\u0004O\u00cd(\u00a9F\u00ea\u00c7\u00f0`\u00a3\u00b6\u00cc[\u001f\u00b5\u0089\u00cd\u001a_\u00cavj\u00e6\u00b1\u00fc\u0018?\u0092Y\u00fa\u0011\u00c8Aq\u0097\u00d0\u001d!=\u0091\u00f5\u00bc\u00d0 r\u0095\u00e5z\u00b2AX0\u00b7\u00ec\u00e7J$\u00f8\u00ccydwt0\u00a0W\u00e1\u001a\u00a5\u0086\u008e\u00e5\u008f\u0098PQ\u0018\u00ff\u00d58\b\u00ad%\u0081\u00fe\u009d\u00923\u0004\u00ed\u00df\u00c2\u00f7\"k&\u0003P`\u00a3k\u0018\u00b4\u00cc\u0005<\u0017\u00edJ\n\u00ed\u00cc\u00a4\u009d\u0090a\u0087k\u00ee\u0090\u00d8\u00d3\u001c\u0005\u00c3\u00a70\u00b5\u0083\u00e6\u0083\u00ce\u001c\u0084>\u007f\u0006\u0090^\u0092\n\u0011(\u0080\u0011\u00d2\u00aaw\u009e0\u00dd\u00a5m\u00f5\u00b0WY\u0006\u00d8\bJ\u00b2\u009c g\u0085\"#\u0085\u00d2\u00bes\u00bd\u00de\u00b3@c\u00a7C\u0080\u00cc\u00afj\b\u00ef\u00ab\u00d3Bq \u00d9\u00e9/\u00f60M2\u00a6\u00de\u0017~\u00e8\u00a0\u00c6.\u001c\u0087\u008d=~\u0083\u00a3\u00d3\u00f5d\"\u00d1,+\u00f3\u0099S\u0019\u0082\u00bb'*\u0002k\u00ad\u0003\b\n\u00aa\u00d7\u00bfS\u0094\u00ea\u0017(\u00ee\u00c5\u00ba\u00f8\u00d9\u00ca\u00b1\u0096\u0000R:\u0002\u007f\u008du\u00f8\u008a3\u00f0\u007f\u00fb \u0081\\O\u00dfJ\u0086Hv\u001d\u00bf\u00e5\u0082*\u009c\u0012i8\u00e2\u0010\u008b\u008a\u009b\u00ac\u00a2MC\u00f0A\u00d0|lJ4Z\u0016\u0010\u00fb~=\u00ee\u00f1>\u00981\u0087\u00eb\"\u00e3q\u00ba\u0000_H\u0019\u00ffCp%\u0090\u00b74t\u00b4\u00df\u00d5\u00aa\u00d3\u00beCY\u0085\u00a8\u00ce\u00ff\u001c\u00a9\u00de\u008a\u000f/\u00c6b\u009a\u00e8\u0012\u00e9\u008a\u0016\u00c0:'\u00e4\u0098NF\u00b0Bze|\u000b[\u00a6\u00cas\u000f\u00f7\u00f0\u0095k\u0013,Y\u00afP\u00f1\u00c4_>X\u00a04\u00f0\u00d4< \u00d1\u00b1\u00fc\u00ca\u00b9TNB\u00efc\u00f4\u00b0\u00a1\u001a\u009d\u0086h~p\u00af\f\u00ef\u009bC\u00a9Q_\u008b\u00d3\u00bbH^\u0010\u00d5\u00f3k\u0003\u009b\u00e0\t\u00c6\u00c5C\u00e7\n\u00d4*|\u00ab\u0010\u00fd+0\u008e\u008b\u0004\u00cav\u00da\u00e7\u00a5\u0013\u008fD\u00bd8(\u00ff\u0082\u00deq\u001c\u0099X\u00dbk\u0011\u000b\u00cb BowSpam\u00ddc\u00b7t0IT\u00c0\u0099\u00a3>d\u00ffG\u00eb7#\u00a1\u0087\u00c7\u0004\u00f8\u009eK\u0019(\u00051\u00f2V\u0097\u00e3\u0001\u0091\u00c1\u00c6\u00c57\u0012\u008d\u008c\u00abI\u008f\u00a7\u00d6\u001c\u00edp\u00bd\u00de\u0084l\u0097Q\u009e`E\u00e9\u00e1dP\u00d6\u00e5s\u00e9(m\u00d3\u00c6\u00df\t\u009d\u0096\u00b0\u009c\u0088;\u00fb\u00b0\u00f3\u00de\u00e2\u0005\u0005t\u00d6\u00f9\u00a8\u0012#f\u001eN\u0094|\u00b84\u00e73\u0083\u0096\u00bd\u00ab[dS \u001c\u00cdj\u0003H\u0090\n\u0003\u001a\u00ff\\\u00c7\u0091\u00c9-+\u00d6\u00d9a[\u0090V\u00a9d\u00a1>\u00ffF@SzR\u0018\u00ea\u008b[\u00a2\u00b4\u00c6\u0007\u00a7\u0083\u00b4Z\u00ae37\u00b9\u00eaC\u00ef\u0006\u00a9Uu\u00b4r\u00187iM8~\u00988\u00e4c\u00064\u0093\u00e4\u009b\u0082\u00ea\u00b6Fn\u00a8\u00e1Ce\\ \u00f56\u00a5)\u00b2.@\u00ec\u00e7\u00bf5\u0087\u00db\u00b1\u0015\u0091\u0019\u00ee\u00de\u00c9\t/Q8\u008f\u00e3\u0087\u000f\u0093$\u00bf\u00bd\u0018\u00c2o\u00f9\u0095,>\u0080\u00ef%\u00f1\u00be\u00abt\u008eE6i\u00a2\u00d7\u00d8vW\u001e\u00d0 \u00dd\u00b3q\u009c\u008dc[\u00cb\u00e4\u00ad\u0007G\u00eb\u00dc\u00c8\u00d3\u00c8\r\u00a3\u0006\u00da\u00d4\u008b\u00f0\b\u008d\u00c6\u008aM\u0019i@ jk\u00c6K\u0088Q\u00e0\u009ct\u0087K-\u008c@\u00d7'\u0095\u00ba\u00f2x\u009a\u00b5Y\u008d\\\u00be\u00b8[\u00bb\u0011'\u00e1\u0010\u0088SW\u00a6I\u00e0\u00c6\u008b\u00ce\u00af\u00adQ\u00d0R#\u0001\u0018r\u00e8\u0096E1\u008b\u0006\u00b7\u00bd\u00c1'\u0088M\u00e22EQ\u00a4Fx\u00a8\u0097\u00bdW8&W\u0002\u00ef\u008ee\u00f6L\u00e4\u0099\u00da\u00e3\u0017s\u00c8\u00d7jL\u0094g\u00af\u0005\u0018\u00be\u0016\u00d90\u000f+M,\u0013V\u0082\u00eb\u0086\u00ee\u0015\u00d0\u0099\u009a)\u00bd!\u00db\u00cf\u0010\u00bd\u00f6\u00c3\u00de<\u00be\u00bc\u000f\u00dc(KI\u001b6\u00a2>\u00df\u00d2-\"B\u009a|\u00f8\u00d6\u00cet|#l\u00af\u009a\u001es\u00a4\u00ed<\u00a2\u0006n\u00a1\u0004G6\u00dd\u00fe\u00186e\u0010\u0010j(O\u00c9\u00b2\u00e75\u00c6\u00fd\u00c0\u00b2t-i\u00ab\u00c3\u0018\u00bc(\u00e9^\u00a3L\u00b1-\u001f\u00c5e$\u0099\u00dckr\u00a7\u00e9\u00a9\u0086\u00deO\u00ef\u008bx\u00b4\b\u000b{\u0013F\u008b\u00f1\u00e6w\u0013\u00e4\u00e0m\u000f\u00db\u009b\r\r\u008c\u001b\u008f\u00bf\u008c\u00dc\u00caf\u00ca\u0090\u0098\u00d5\u00d1\u008a\u00b7\f\u009f\u00bd\u00ca5\u00b3\u00f6\u00d9\u0083\u0091\u00feV\u00d9\u00ef\u00f3-\u00fbH\u00cb\u00e1W\u00e8\u0006b\u000b\u00e38\u00e3\u0000\u0084\u00d8\u00bf\u00af\u00c2\u00bc\u00e5u\u00cb\u00c0\u0010\u00f3{Y\u001d\u00fbm3\u00bf4U\u00f7O1t\u00e2\u0011wU\u00ea3\u00fe\u00ba\u0096\u00b5jX\u0015\u00d9\u001a\\D\u00cc8\u008e\u00c9\u00b1\u00e9T\u0013f\u0095 \u000b\u00e5\u00aa\u00b48\u0098;1\u009d\u0007g\u0013\u0090\u00c3v\u00c9\u00a1\u00a0\u00ac#0\u00ef\u00c16j S\u00c5~\u001e/\b0\u00bbO\u00fe\u00a27\u00c3\u00a4=\u009d\u0013t14\u00d2\u00cc\u00c3\u008d\u00cd\t\u00cc\u00f6\u00e6\"\u00a6\u00acA\"S(CND@*\u008fe;\u00c0\u008f;\u00d6\u00cd\u00cb\u00d5b\u00cb\u00c8\u00ee\u007f\u000f{\u0003%\u0001-\u00cc55\u0014\u001f6\u00fd\u0013\u00a8\u0086>G,\u00ae\u0010+\u00d4\u0011s\u00d7\u0010\u00a1\u00bf\u00e5\u00fa\bSB\u00d9\u00b9\u00db()\u00eb\u0091\u00fd\u009e\u00a7\u00ee6G\u0093\u009c,b\u00ecSv\u00ae\u00d4\u00ef\u0003\u0006\u00b1\u00f2\u00c8DHzT\r\u00c2\u009d\u00fe\u00a6\u00f8v\r\u0010\u00976@\u0010lu\u00c0# \u0088\u00c2M\u00d1BA\u00f4@MG\u0099`\u001c\u001d[\u0081\u00bd\u00d1\u0099$\u0092\u001bvRb\u00d0\u00d0q9\u0015\u001b\u00e2k\u001c[\u00f8\u00f1G\u009a.O\u00c1\u00bb\u00f9U\b0!!18\u0016\u00b8\u00c9~\u0001\u00dfhn\u00f1DO\u001c\rdR;\u00bf\u00829\u00e4\u00be8W\u00d9\u00b7\u00e8n\u001b\u00ec\u0000\u0080.\u00e8\u00a2w\u008eH\u0081K\u00e4\u00ccCE\u00cd\u00d7\u00cd\u00ea`\u0099\u00c0\u0095\u0098\u0011\u00ac:\u00e0M(\u00c6n\u00b2p\u009a\u00b9\u00d2\u00a5\u00b8\u00a7\u00a3\u00dc\u00d4\r GUi\u009b\n\u00d0\\U\u00a8\u00f6\u009dd\r\u00cbB\u008c \u00fb\u00fch\u00c0\u00f5\u00b9*l\u0018\u00c112e\"\u00d3\u00cd=h\u00a1\u00f6\u00838\u0088\u00d5,\u00fc\u00d1\u00fc\u00ddKA1\u00d0\u0010V\u00cb\u00da\u0097\u0089@^sd^\u001co+\u0097?\u009c\u0018v\u0005C\u00db>\u00e97pV\u009f\u000bIW\u00ccJn\u009e\u0092\b\u00dbz\u00c2\u00a8Y\u00109\u00b7csx<\u00fa\u00fb\u00d9\u0017\u00c6t\u0094\u009eEH\u0018\u00f6\u0088\u0084\u00a3\u0014M\u00d3\u008a\u00e4:\u00e7|\u00besE\u00e7\u00d90\u008f\u00e2\u00dd\u00b0\u00d5\u00f7\u0010/>\u009d}\"\u00aa!\u00e9\u009e\u001b\u009fm1y\u00ed\u00f5\u0018\n\u000bH\u00a8gM\u0015\u00bd~e\u0011\u00f6\u00b1U\u00bd>\u00e2a\u00ad\u00e8g\u00ad\u00e3\u00c6 \u0002\u0098\u00af\u001a}\u00b2.\u00edf\u0004\u0013\u00d9\u0084}\u00d2\u00f0@-j\u009cp\u00a8\u009e\u00b3`\u009bM}\u0019\u00f2zJ\u0018\u00e6\u00b0\u00ed\u00b9\b\u00b4\u00c3\u00ad\r\u00c9=H\u00e4\u0015^+\u00d4z\u009f5\u00a59\u00fb\u00ec\u0018Rd\u00bd\u00c1'\u00dfZ\u008ae>9\u001d\u00f4h%\u00b1\u00f6\u00da+\u0096\u00df\u00a6Q\u0088\u0010R\u00ab\u00d8\u009aLMqQ\u00afu\u0001P\u0012\u001f_\u0000(V\u001bbl\u0087\u0083\u009b\u00b1\u00dfx\u00f2\u0088\u00b8\u00a6\u00dbe\u00ca\u0089W\u00b7\u0098\u00d2U\u00ad\u0017\u00c1?\u00bcu\ndP\u0000\u00fd\u00bb(\rl\u00ee`\u0018\u00a7=\u00c5HO,\"\u00d5\u00b4&\u00be\u001f\u00ff\u00bc(\u00ae\u00f7\u00e9\u00b5\u009f\u00a9\u00fcv\u0011(v\u00e4]\u00d9\u00fa\u00bb\u0094\u00d7\u00f1t\u00a7\u0099X\u00aa\u00dcl\u00d9\u007fS\u00c1^,\u000e\u0083\u00fd\u00c1\u00d4\u0081\u00a3\u007fD\u00b0\u0019\u00fd\u0099\u00c4%\u00b9)\u00f6 5\u00a2\u0014\u001dJ\u009c]\u00d4l\u0014\u00bc\u00e4o\u0093_,M\u00dc\u0095\u001c\u00f9\u00dc\u00e3p\u00b4.\u00e6\u00d9t\u00fc\u00b4\u00ed ?\u00db\u00e1\u0098\u00ac\u00e0\u00f3K\u00e52\u00dc\u00d4\u00a5\u00d7\u009a\u0088\u00e5nWB,\u00e1\r\u00f0\u00d5\u00bdC\u00c7\u009e\u00cd\u00dcD(\u001e\u00ed\u0098\n\u00df\u00c9\u00f8\u0011I\u00dd\u00f7\u0014x2]\u00aby\u00ba\"\u001e\u0082\u00d1~\u001fz\"\u001e3\u00d4Rj3\u00d6\u00ab\u000f(v~\u00da\u00b8\u0010V\u008c Jh5q\u00bf9\u00a4\u0005\u00a4\u00a0M\u0092\u0083 \u00a5q:\u00e9\u00d2\u00f8|\u00ba\u0016 a3\u0091\u00bb\u00c6~\u00c5\nC\u0090\u00bf\u00eb\u000e\u0095\u0005\u00dd\u0088^\u00df\u00d2\u00d7\u00bc\u0018\u00d3}r{\u00d3y\u00e1\u008f\u0093\u00f4\\r\u00c9\u00a2\u0099\u00efAT\u00ca/\u00c4+\u00b3\u00c4(\u0007\u00ff\u00a3\u00cd\u00e8\u00e294\u00d8\u00ef\u00ee\u007f\u0099if@PIDe\u00ea\u009e-\u0014G\u0015.#\u008e\u0094j\u00b1'\u00a5\u00a5xN\u00a3\u00ad\u00b5 \u00cbM$\u007f\\8\\\u00f4_Z\u0099M\u0097Zkp\u00b0\u00a0\u00ff\u009a\u00ef\u00bb\u00ca<\u00a4\u0019\u00c4\u0098\u00b3\u009c#\u00ac \u0093j\u0094l\u00bb\u00d1\u00e4,)\u00f5\u00a8S\u00e6\u0019\u00c0k_./p\"\u00ac\u008ey\u00ec\u00daR\u00b0zH\u009eh(\u00e0\u00d9\u0097\u0083$\u00b4R\u00aa\u0003\u0011r\u00bd]M\u00f0\n\u0096xay,}\u00b9JH\u00ef\u00f0\u00bc._\u001e5\u008e\u00a4\u00cc\u00d02\u00f6}H(+\u009a\u001d\u0095\u00c3\u00b1\u00dcm\u00d9q\u00c8\u00faz\u000f\u008c!\u00ac\u00b2L\u0003\u0081u\u00bf@I\u00fd\u0080\u00b8\u00e5\u00acFX\r\u0080\u00e1O\u0018\u007f\u00f3\u00aa\u0010\u00a2\u00cb'\u0018e\r\u0006\u00bd\u00e3>\u00a2\u00a9$\u00f0\u00f9\u00cd \u00f0$\u00f5\u0081\u008c4\u00ec\u001c\\\u00b8cL\u0013\u000321\u00d6D\u00bf\nm~\u00fd\u00db\f\u00bd;\u00fcW\u00b5\u0017\u001e\u0010j$\u00bf\"\u00fc:4\u00d5s\u00ee\u00c1\u00c9\u00ec\u00a1=\u00a6\u00180+\u0081I18hP\u00ee*\u0088\u00f7+\"\u00b0c0h\u00d1*0H7\u00bd\u0018q\u0001!\u00ca\u00f4L`\u00bb\u00cd\u0096\u00b8~a\u0001c8\u00e9\u00a5\u0005\u008d\u00a1\u00efH\u00ba \t\u0091\u00fd\u0085^E\u001b\u0013\u0092\u00cc\u00d7\u00e3uN\u00be\u00e5\u00fck\u00f9\u00bd\u00ae\u0093\u0000h\u0012g@\u0019\u00e0e\u00ec\u00a2\u0018)\u00d7I\u00e5\u00cc\u0019oC\u00bf\u00b5;\u0001\u0080\u00a81G\u00b1\u00b6?\u0006\u00de}I\u00b3\u0010\u008f\u00d2\u0089@aKY`\u007f\u00a04\u00d7;GFD\u0018p\u0005\u001c\u0012\u00ac\u008e\u00cd_\u0082\u0083\u00cfN\u00b7\u00b5\u00bf\u00b0\u00c7\u00b2\u00acb\u0019\u0010:7\u0010\b!xr\u0092\u008a\u0098\u00fcl\u00872p\u00aa\u00e8g\u00fa\u0018\u00fbr\u00ae4\u00d2=LG\u00eb\u0018,Hw\u008c T\u00b6\u0018v\u0006\u0003\u00fd\u00d8\u00be(\u00b7\u0015o\u008as\u001d\u001b\u00das[\u0013\u001fi\u0085\u00aa\u00e0\t@\u00ee\u0088\u00af\u00a3\u00a0\fW\u00fd&\u00b8\u00e7U\u0010\u0090\u001d_\u00f1*\u00a4\r\u00d4C\u0018\u00c6@\u0081\u008e\u00da\u0019)\u0015\u0007\u00a9\u00e9,C\u0016\u00f7$,\u00ce\u00f3k\u00a7k]\u00fa \u00d4\u00c2\u00c4\u0007\u00dc\u00b9\u00f0\u00e9\u00c23\u00e1\u0001=\u00dd4R\u0001\u00ad\u00dc\u00edzR\u00e9\u00a3\u00f2\u008c\u00cc\u00aaF\u0001K.\u0018\u0088\u0011\u000f\u00a6\u00ff\u00a8\u0018\u00dd\u0012\u00e8kU\u001e\u009d\u00b6\u00c4)\u00d7\u0082\u0094'\u00f7\u0093N \u00f58\u0080\u00af\u000e\bz\u000f\u0010{\u00afv*wF\u00db\u00f8\u00af\u00e4^\u00fc\u00fc\u00e365\u00a3\u00e75*Q\u009e\u00a6(\u0080'8\u00c2\u00bc\u0013Qf\u00a7\u00c2 \u009c\u0088\u00ee\u00cb=4\u00bc\u0099\u00da\u00fd\u000f$\u00ae\u0086\u00ae\u00c7\u00a7\u00ae\u00ec\u00fd\u00ca\n\u00ae\u00b8\u00faz\u00dc^\" \u00b8C\r3-an\u00ba\u00d1\u0098\u00e9Y\u000eF\u00e4@\u00ddp\u0084\b\r_\f\u0007\u00af\u008f#\u00f6\u00ae\u00ad\r\t \u00c30\u00cc\u00b5\u0015\u00fe\u009a5\u00e8'\u00ea\u000b\u00ef\u0000\u0091\u00ce\u00ecx\u00150\u00d7E\u00be\u0096\u000b\u00df\u00f4\u001a\u00e9\u00a1KY(\u000ex\u00c4t\u00c2v\u0080\u009f\u00be1\u00d6]\u00ed\u00df=\u00ca\u00f6\u0091\u0080F\u00eb^\u00a28O\u00a0K\u001e$\u0098-\u008b\u0001\u00ad\u0007\u00bc\u00a7\u00a2\u0000\u008f\u0010I\u0083\u0018@\u00ef]ah5\u00b3\u00bf\u0019\u0095\u0005\u00944 \u00da\u00a2\u001aE\u0003\u001e1\u0010\u0084\u00f5\u001bM\u0006\u0011\u0082\u0014\u00c9\u008bd\u00e2x\u00a3\u00f2\u001d\r\u0082\u00dc\u009b0Z\u00c0\u00bb(\u00be\u0093*\u00a7\u007f\u00c5\u00ad\u007f\u00c9\u0087\u0082\u00a7\n\u0011O\u000e\u000e\u0083d\u00b7AU+\u00eb\u00a3\u00e6\u0014Au\u00d3\u00e2\u00cb~r\u0089'\u001c\u00b6\u00bbS\u0018sA\f\u001d\u00cb{yXx\u0095\u0096\u00ca\u00b2\u0018\u00cb\u00c2\u00c7\u00ff\u008cE\u00ba\u009a\u00e19(\u001d\u0083-\u001c5(;\u0002\rkw\u00bb \u0081\u00d5\u00c9bG\u0086\u0084\u00a5&\r?\b\u00ce{3%\u00a9\u000e\u0081\u00b5\u009f\u0092\u0097\u00fc\u00b62\u0000\u0010\u0088\u00f6\u0003P\u00f5\u00bf\u001e5L\u00d4\u000e\u008cMz\u001c\u00dd(\u00a1\u00ac\u001e&\u001b\u00e7\u0092+M0\u00c9XE\u00b0\u00cd\u0091\u0098`\u00bc\u001f\u00a3\u00e6\u00c7<\u00a5\"\u00ae\u00dd\u0086l,\u001dH\u00c6\u00e6x\u00ac\u00b3\u00ab\u00c1\u0018\u00f5\u00f0v\u00a6\u00ef\u00c42\u0081\u00cb\u007f\u00cbKp\u0089d\"5ba\u00a5\u008co\u0080\u00f40\u00e9,f\u00ea\u00f4?\u00e5\u00a7f\u001d\u00bc\u00ff\u0082\u000f\u00b6\u0094\u00be`\u0097f\u00de\u00e1PLI[\u00f1-\u00f9_\u00eb\u008a\u00d4X\u00a8\u00d4\u0014\u008du5\u00c9r\u00ea'wg\u0001\u00bd8f\u00f4\u00c1H\u00bez\u0098\u0088k\u00b3P\t\u0098\u00b5\u00b1\u0002\nC\u00d6\u00fd>K%mG\u00ef\u00da[\u00dc\u009f\u00daa\u00c5\u00ff\u00e9\u00c1\u009c\u0080\u00c2 \u00e4\u00a8\u0092\u00d2\u00bf\u00d5\u00f6\u00f2\u00d3s\u00c4\u00acIQ\u00ec\u00c7\u0018\t\u00ee\u0095\u0005\u008a\u001c'\u008a\u00c9TOv\b\u0000\u00954\u001dN\u00b7\u00d5Zs\u009c\u00d9\u0010\u00f1\u00fcu\u00cdl1;t\u00ba\u009a\u00ee\u00ca\u0097\u0017v\u000b\u0010\u00f1\u000fH\u009e\u0085A\u0099\u00a7\u00df5_v\f\u009ft\u00dc\u0010>\u00a1\u009aOS\u0096}qA ,\t\u0013\u00a8\u008f% \u00cb\u00ef'\u00fc\u0015\u00f8\u00ea\u0011\u00e5\u00b6\u000f\u0017r\u0010k\u00aa\u00e8\u0012\u00a3\u0003\u0085\u00e2\u00a3W\u0019\u00ed\u00ba_\u0098\u008bm\u00c4(.b\u000e\u0085\u00a8g\u00c8'\u0088\u00b1\u00b3]9\u00e8\u00ec\u00af\u001a\u00a7\u0016\u00cd\u001dxm\u00d1w\u00dc\u007f\t?*:k\u0015|+\u00db\u00b9cs\u009b(\u00ba\u00054\u00a8\u00a4$M|\"\u00c8I.\u00ff\u0091\u00a8p\u007f^\u00b8\u0013\u00d6N+\u00f7Iq\u000e\u00df\u00ed\u00b1\u00f4\u00a2\u008d\u00b0\u000eb\u00b2e0\u0092\u0018\u00a4\u0086\u008e\u00cc\u00aa\u00efV\u0086\u00b2f\u00ef\u0098%\u0015Ys8\u00a5\u00e8\u00db\f\u00d8\u0088\u00f7\u0010i\u00b6~\u009e\u00ad\u00169y\u00f9\u00c7\u0000\u00bb|\u008eO\u00ebx\u00d2\r\u00e2\u009e{\u00c4\u00d8t\u00aa\u0098\u0011\u00a6\u001c\u00ef\u00e2\u00f9\u00d4u_\u008b^\u00be:\u0011\u0015\u0091\u008f\u00f3\u00dcV\u00d2\u00ea\u00d2\u00f8\u00f0\n\u0088\u009e\u0091\u000e\u00b7F\u0099L\u001a\u00be\u00aa\"\f\u00c8=\u001b-\u00df\u00c17\u00fa\u00c7\u00ff[\u00be\u001c\u009b\u00a3\u00a2>32KH\u00ed\u0016\u00d8\u0083\u0080\u00d6\u008b\u00d8\u00a1ElC\u0098\u0003HE}\u00e0\u000b\u0088C\u00c1\u00afj!\u00afb\u009c4\u00a44\u00a7\u009e\u00d4*WatermarkWidget\u0097\u00c2\u00b7\u00eb)\u00f7\u00bfN9\u00ec}\u00f7\u0085\t(\u00c8-\u00c0\u00dd\u001e\u00e3F\u00c1\u0012n\u00d1\u0099P\u008a'\u00e0\rg>\u00a5>\u00f8\u00f3w_s\u00cf\u0092h\u00d0L\u00041v\u0001\u00df\u00f0\u00f6\u00f9\u0086 \u00d6\u007f\u00a5\u008f\u0001\u0080KbM\u008c\u0088\u0091iw\t\u008a\u0093\u00de\u00a0\u00a0\"r\u00a0\u009c>\u00bc\u00d6@\u00042(\u0007(\u00ef\rH\u00ce5}\u0098\"\u00d6k\u0083\u00d7[ \u00c2\u000e\u00a0^b\u009fs\u009f6\u00c5\u0019o\u0002\u00f5\u00b3\u008a Q\u00f4&\u008d\u00caZ\u00b2\u00c6\u00828\u00ce\u00e8,O\u001d\u0011\u00f4O\u0095.\u00ec\u00e4a\u00eb\u00d5h\u00e1 m&V\u0097\u00ed\u00e7!\u0089\u00a1\u00bc7}\u00e8\u0007\u0012\u0084Y<\u00e0E\u00b7\u0018\u00f5\u00c37\u00c9\u0088q\u00ecH\u00a5\u0093Ht\u0010\u0089h-\u0018\u0088\u00b1_)rf\u0093\u0003z\u00f5\u00a0\u009d5\f\u009c3L\u00fb^\u0082\u00e4ss\u0094\u0018z\u0089\u00f7nhY\\N\u0002\u00b1\u00b8\u00d0u7?\u00f6\u00e1\u00bfo\u00f6\u00df7\u0017\u00a7 \u0016\u0000M\u00f2\u00d0\u00da\u00e4\u00d9\u00a9\u00ffG\nh\u001a\u008a\u00afK\u001d,w\u00a3*\u00f1\u00e2p%x2\u00cb\u00b3q\u00d1\u0018\u00f0\u0089\u00ae>\u00ec\u00ca\u00e1\f\u00f0\u00d6\u00e0Kb*\u008f\u00ad\u0086\u00ae<\u00bf\u00aa\t\u0098\u008a \u0010\u00a8\u00bcUH\\)\u00a6\u008a\u00ac\u00ef\u00f8\u0084|\u00d04\u00d9.s\u00f1\u00f9\u00b6\u00ce\u00b2bC\u000fs\u0091\u00cd\u00bc6(xf\u0003\u00e5\u001c\u00f7\u0017\u0018\u0017e\u0015n\u00e8\u00cf\u00fd/\u00cfb\u009a\u00f4\u00f9\u0083[\r@\u00c3\u00fd:'\u00de*\u00b9\u00faL$<\u00b3NDS@}\u00a5GD\u0088@\u00de$D\u0018\u00b1\u00ea\u000b\nol\u00cf8\u00cb*\u008e\u0092\u00bc\u00fa\u0088m\u00ac%Q\u008b+9y\u00c0\f?\u00b9\u00ff\u001c\u0097o\u0014\u001e~5\r\u0083\u00bb\u00b9\u00fc)\u0015L\u00cbF\u00bf\u00d2\u00c7\u0084\u0085R\u00b7\u009b\u0087\u0010\u0007\u00f4\u001d~\u0019/\u00c5\u00eaL\u00d3usi\u00f0@\u00f6\u0018\u00fb.\bR\\\u00b0e\u0015\u00b0\r\u00a9\u00ef\u00c9\u0088\u00d9\u00d7\u00cc\u000b\u0086\u0007\u00b4\u0088\u0007\u00cd(\u0081q\u00a5\u00c3\u00b5t\u00a4\u007f\u0000\u00f8mm\u00b2\u00968\u008c\u00ca$\u00f0_\u00e1B\u00f1\u00ba\u0000:alw\u00deDH\u00f4E',fqA\u0087 u\u00ec\u00fb\u001d\u00f9\u00a1\EcExploit\u00e8\u00a4\u00c4\u00a2\u009a\f\u00e2\u00d9\u00dd\u0096l_\u00c7p\u00e7} \u00b2\u0098\u00c6\u00ebY&\u009c8\u0087\u0004\u00cb\u0017\u00e9\u0018wWx\u00d6\u00c1\u0089\u008f\r\u00e3\u00ab\u00e3\u00ef.\u00ab\u00f1z\u00cd\u0016%\u00a0\u0003\u00c8\u00cd\u00e4\u00b5^\u007f)\u00a4\u00a5\u0088X\u00e0\u0090Hw\u00c1`X\f\u008eS\\\u00138{\u0007\u00ba\u0001) (\u00ba\u00a6\u00c0+PYq\u00ba\u0011\u00fa\u00abD\u00ac\u00f72>\u008b\u00f0C\u0099\u00d5\u00f6x\u00d0\u00ef'\u00dd<\u009c\u000e\u00e2(k\u001a\u0000\u00b8\u00c1\u00bd\u00c9\u00daX\u00b1\u00e9\u0085\u00b8\u00d9n\u0006\u00d1\u00d8C\u00d7vO\u00dd\u00a6\u00f7X9\u007f\u00c7\u00c1g\u0086\u0088\u00b7\u0092:4\u00e1Tq".length();
                        var14_20 = 16;
                        var13_21 = -1;
lbl39:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_21;
                            ReflectionUtil157 = var15_18.substring(EnumHolder137, EnumHolder137 + var14_20);
                            RenderUtil08 = -1;
                            break block18;
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_16[var16_17++] = Aura.b(var19_22).intern();
                            if ((var13_21 += var14_20) < var17_19) {
                                var14_20 = var15_18.charAt(var13_21);
                                ** continue;
                            }
                            var15_18 = "\u0090:\u0093bN\u008b5$%\u0019\u0010\u00b0\u0012z\u00d5m\u00e8\u00e9\u0013\rB\u00b2\u00fdg\u00b2\u000f\fn\u0000\u001e;I \u00d8\u00d9C\n\u00de\u001br)\u00d2w\u00f6\u00f5\u000f)\u00b7}8\u00a5\u00d9\u00bd\u0099\u00d5i.\u00d1\u00c3v\u00c2\u00abf\u00879";
                            var17_19 = "\u0090:\u0093bN\u008b5$%\u0019\u0010\u00b0\u0012z\u00d5m\u00e8\u00e9\u0013\rB\u00b2\u00fdg\u00b2\u000f\fn\u0000\u001e;I \u00d8\u00d9C\n\u00de\u001br)\u00d2w\u00f6\u00f5\u000f)\u00b7}8\u00a5\u00d9\u00bd\u0099\u00d5i.\u00d1\u00c3v\u00c2\u00abf\u00879".length();
                            var14_20 = 32;
                            var13_21 = -1;
lbl53:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_21;
                                ReflectionUtil157 = var15_18.substring(ItemUtil10, ItemUtil10 + var14_20);
                                RenderUtil08 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl58:
                        // 1 sources

                        while (true) {
                            var18_16[var16_17++] = Aura.b(var19_22).intern();
                            if ((var13_21 += var14_20) < var17_19) {
                                var14_20 = var15_18.charAt(var13_21);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_22 = var11_14.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl70:
                        // 1 sources

                        ** continue;
                    }
                }
                Aura.fb = var18_16;
                Aura.gb = new String[130];
                Aura.obfMemberA = new HashMap<K, V>(13);
                var0_23 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var1_24 = 1; var1_24 < 8; ++var1_24) {
                    v12 = v12;
                    v12[var1_24] = (byte)(var20 << var1_24 * 8 >>> 56);
                }
                var0_23.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_25 = new long[78];
                var3_26 = 0;
                var4_27 = "\u00b9i\u00e5\u00ba\u0018\u00f9\u0012\u00bd/\u00c3^`&\u0003\u00ae\u00d8\u00ea\u0018\u00feo?\u009e5\u0088\u0019\u00c2d\u00aa\u009b\u00deNq+S\u0087\u00f2\u00c0\u00c1J\"\u00c3\u00a1\u000bQ\u00ad\u0015\u00d1\u001e\u000b\u00d1*z7j\u00a1\u00ea\u00b6\u00fd\u00b5k\u0002\u00c8N8\u0081\u0094\u00f6\u00fc\u00a8WCr:L,\u00f5\u0016\u0085\f\u00c3\u00ee\u00fe\u00f0B\u00eb\u00f7Ph\u00b0\u00eaD\u009a\u0091\r<3 \u0082\u008f\u00c5\u00e3<\u00a8;\u0014\u00d4\u001e\u0087I\u00b5\u00d3\u00e6\u00f8\u0019\u00cd@r\u0005\u0082-\u00cc\u00b8R\u0092\u0011\u0086\u00a4Dl\u00b7H8\u0000F\u0097\u008a\u001e\u00fa\u00f4B\u00aa`K\u0018\u00ea/\u00ad\u00f1\u00e2J\u00c2{\u00a1x\u00bd\u00e4\u009e\u00bes\u007f\u0003\u0097\u00a6\u00f1\u0003\f\u00c9\u0091\u0002yy[v\u00ac\u0084S\u00c6G\u0004\u00e3\u00da\u0010\u00e1\u00db\u0089\u00c2D\u00a1\u0016\u008f\u0004\u00a8 \u00a0\u00d8\u0006\u00e9\u00f8sO{\u008cL\u00cd\"\u00ad\u00e2k*\u0018\u00b4\u00d3\u00ef\u00fd!\u0082\u00b8'\u0098\u00a9\u00bf_\u0099(%\u0000i\u0084\u00baeF\u00c30\u001c5\u00f1\u00ccr\u000b\u0011[\u00b5P\u0005\u0093\u00db\u00d4\u00ce\u00e8H\u0098\u00e3j\u00a8\u00cb\u00d1R\f\u0090\u0015($\u00ecU\u009f+;\u008cf\u00d3\u0000y3\u00bf\u00fd\u00dbj\u0090\u00bc\u0011\u00bf\u009a&\u0081\u00fd\u00f0X\u00fe-F[y\u00c4\u00a9\u00f9\u00e7!\u0085\u001b\u00ea\u0093}\u00e6\u00cbU\u00c1d,m\u00a9\u00b7\u000bB\u001c\u00a3\u00cb\u00b9m\u00d4\u000bQl-\u00bb\n\u00ef\u00ea4\u00a3CR/Wo\u00a0\u0095=\u00e7\u00c3Iyc\u0000t\u00e8N\rO\r\u008b\u00aeD\u00c5,\u00c1;\u0096\u00fc\u00a9l\u00ae\u00bf\u0096s\u00c9\u00bdY\u008f\u0012=Z\u00c6\u00166\u00ed\u00ca\u00b5*-}\u0095\u0089\r\u00c8\u00ab\u0085\u00f0\u00fb0X}\u00ab\u008c\u0088\u00a4\u00c9k\u00e7[\u009a&\u00beU\u0001\u00dax\u001e\u00b0\u00bf\u00ff]\u0010O$\u009c\u0003\u00b9M\u00a2\r\u00a0A\u00fb8\u00b3\u0098\u00e8\u001c\u00df\\6\u0097\u001b\u00a0\u00c4\u0083\u00a70\u00f5k\u00a9\u0015\u00b6\u00b4\u008c\u009fV\u009eLYLYls\u00e0\u00acu\u00ac\u008f^\u00d0\u0080\u007f=zc\u00f01U\u0002\u00be\u00cb\u000fE+\u00a4\u00ea\u00fd\u00ea\u00db?r]1\u007f.Nx\u0011\u0013\u0099\u00bf2\u00e7\u00c71\u0000f\u00f3\u00d5XAB\u0012z\u00a4J\u008a\u00aak2\u00a0O\u0012Aa\n\u00dfh\u00ffc**\u00a3\u00a6X3/\u0002\u0015%\u00c3\u0096T\u00dc$`\u00f8z\u00e1\u00b01\u000e]\u00b3\u00f8\u00d5^\u000eR\u000e\u008f\u0083\u001dUJT\u001a\u0000#Tg\u0000\u00d8\u009c\u00dd\u0018\u00c9\u0084\u0080\u0012c\u00a4\u00b4\u00d3\u00f0k@&\u000f,\u00a5\u00a6X\u0010\u0019M#\u0010\n\u00d9\u001b\u00cd=z\u0082\u00f3\u0080\u00f5K\u00ad\u00cc\u00c5V\u00ce.\u00c0\u0093";
                var5_28 = "\u00b9i\u00e5\u00ba\u0018\u00f9\u0012\u00bd/\u00c3^`&\u0003\u00ae\u00d8\u00ea\u0018\u00feo?\u009e5\u0088\u0019\u00c2d\u00aa\u009b\u00deNq+S\u0087\u00f2\u00c0\u00c1J\"\u00c3\u00a1\u000bQ\u00ad\u0015\u00d1\u001e\u000b\u00d1*z7j\u00a1\u00ea\u00b6\u00fd\u00b5k\u0002\u00c8N8\u0081\u0094\u00f6\u00fc\u00a8WCr:L,\u00f5\u0016\u0085\f\u00c3\u00ee\u00fe\u00f0B\u00eb\u00f7Ph\u00b0\u00eaD\u009a\u0091\r<3 \u0082\u008f\u00c5\u00e3<\u00a8;\u0014\u00d4\u001e\u0087I\u00b5\u00d3\u00e6\u00f8\u0019\u00cd@r\u0005\u0082-\u00cc\u00b8R\u0092\u0011\u0086\u00a4Dl\u00b7H8\u0000F\u0097\u008a\u001e\u00fa\u00f4B\u00aa`K\u0018\u00ea/\u00ad\u00f1\u00e2J\u00c2{\u00a1x\u00bd\u00e4\u009e\u00bes\u007f\u0003\u0097\u00a6\u00f1\u0003\f\u00c9\u0091\u0002yy[v\u00ac\u0084S\u00c6G\u0004\u00e3\u00da\u0010\u00e1\u00db\u0089\u00c2D\u00a1\u0016\u008f\u0004\u00a8 \u00a0\u00d8\u0006\u00e9\u00f8sO{\u008cL\u00cd\"\u00ad\u00e2k*\u0018\u00b4\u00d3\u00ef\u00fd!\u0082\u00b8'\u0098\u00a9\u00bf_\u0099(%\u0000i\u0084\u00baeF\u00c30\u001c5\u00f1\u00ccr\u000b\u0011[\u00b5P\u0005\u0093\u00db\u00d4\u00ce\u00e8H\u0098\u00e3j\u00a8\u00cb\u00d1R\f\u0090\u0015($\u00ecU\u009f+;\u008cf\u00d3\u0000y3\u00bf\u00fd\u00dbj\u0090\u00bc\u0011\u00bf\u009a&\u0081\u00fd\u00f0X\u00fe-F[y\u00c4\u00a9\u00f9\u00e7!\u0085\u001b\u00ea\u0093}\u00e6\u00cbU\u00c1d,m\u00a9\u00b7\u000bB\u001c\u00a3\u00cb\u00b9m\u00d4\u000bQl-\u00bb\n\u00ef\u00ea4\u00a3CR/Wo\u00a0\u0095=\u00e7\u00c3Iyc\u0000t\u00e8N\rO\r\u008b\u00aeD\u00c5,\u00c1;\u0096\u00fc\u00a9l\u00ae\u00bf\u0096s\u00c9\u00bdY\u008f\u0012=Z\u00c6\u00166\u00ed\u00ca\u00b5*-}\u0095\u0089\r\u00c8\u00ab\u0085\u00f0\u00fb0X}\u00ab\u008c\u0088\u00a4\u00c9k\u00e7[\u009a&\u00beU\u0001\u00dax\u001e\u00b0\u00bf\u00ff]\u0010O$\u009c\u0003\u00b9M\u00a2\r\u00a0A\u00fb8\u00b3\u0098\u00e8\u001c\u00df\\6\u0097\u001b\u00a0\u00c4\u0083\u00a70\u00f5k\u00a9\u0015\u00b6\u00b4\u008c\u009fV\u009eLYLYls\u00e0\u00acu\u00ac\u008f^\u00d0\u0080\u007f=zc\u00f01U\u0002\u00be\u00cb\u000fE+\u00a4\u00ea\u00fd\u00ea\u00db?r]1\u007f.Nx\u0011\u0013\u0099\u00bf2\u00e7\u00c71\u0000f\u00f3\u00d5XAB\u0012z\u00a4J\u008a\u00aak2\u00a0O\u0012Aa\n\u00dfh\u00ffc**\u00a3\u00a6X3/\u0002\u0015%\u00c3\u0096T\u00dc$`\u00f8z\u00e1\u00b01\u000e]\u00b3\u00f8\u00d5^\u000eR\u000e\u008f\u0083\u001dUJT\u001a\u0000#Tg\u0000\u00d8\u009c\u00dd\u0018\u00c9\u0084\u0080\u0012c\u00a4\u00b4\u00d3\u00f0k@&\u000f,\u00a5\u00a6X\u0010\u0019M#\u0010\n\u00d9\u001b\u00cd=z\u0082\u00f3\u0080\u00f5K\u00ad\u00cc\u00c5V\u00ce.\u00c0\u0093".length();
                var2_29 = 0;
                while (true) {
                    var7_30 = var4_27.substring(var2_29, var2_29 += 8).getBytes("ISO-8859-1");
                    v13 = var6_25;
                    v14 = var3_26++;
                    v15 = ((long)var7_30[0] & 255L) << 56 | ((long)var7_30[1] & 255L) << 48 | ((long)var7_30[WatermarkWidget] & 255L) << 40 | ((long)var7_30[3] & 255L) << 32 | ((long)var7_30[4] & 255L) << 24 | ((long)var7_30[5] & 255L) << 16 | ((long)var7_30[6] & 255L) << 8 | (long)var7_30[7] & 255L;
                    v16 = -1;
                    break block20;
                    break;
                }
lbl97:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_29 < var5_28) ** continue;
                    var4_27 = "\u00f2\u00a7\u00bf\u00d2\u00ac*PZ;^6\u008dgD\u00e2r";
                    var5_28 = "\u00f2\u00a7\u00bf\u00d2\u00ac*PZ;^6\u008dgD\u00e2r".length();
                    var2_29 = 0;
                    while (true) {
                        var7_30 = var4_27.substring(var2_29, var2_29 += 8).getBytes("ISO-8859-1");
                        v13 = var6_25;
                        v14 = var3_26++;
                        v15 = ((long)var7_30[0] & 255L) << 56 | ((long)var7_30[1] & 255L) << 48 | ((long)var7_30[WatermarkWidget] & 255L) << 40 | ((long)var7_30[3] & 255L) << 32 | ((long)var7_30[4] & 255L) << 24 | ((long)var7_30[5] & 255L) << 16 | ((long)var7_30[6] & 255L) << 8 | (long)var7_30[7] & 255L;
                        v16 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl110:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_29 < var5_28) ** continue;
                    break block21;
                    break;
                }
            }
            var8_31 = v15;
            var10_32 = var0_23.doFinal(new byte[]{(byte)(var8_31 >>> 56), (byte)(var8_31 >>> 48), (byte)(var8_31 >>> 40), (byte)(var8_31 >>> 32), (byte)(var8_31 >>> 24), (byte)(var8_31 >>> 16), (byte)(var8_31 >>> 8), (byte)var8_31});
            v17 = ((long)var10_32[0] & 255L) << 56 | ((long)var10_32[1] & 255L) << 48 | ((long)var10_32[WatermarkWidget] & 255L) << 40 | ((long)var10_32[3] & 255L) << 32 | ((long)var10_32[4] & 255L) << 24 | ((long)var10_32[5] & 255L) << 16 | ((long)var10_32[6] & 255L) << 8 | (long)var10_32[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl123:
                // 1 sources

                ** continue;
            }
        }
        Aura.ib = var6_25;
        Aura.jb = new Integer[78];
        7861543497492133174L ^ var20;
        var44_33 = new KProperty[40];
        3991743440826857796L ^ var20;
        2686801173732090834L ^ var20;
        var44_33[0] = Reflection.property1(new PropertyReference1Impl(Aura.class, "attackRange", "getAttackRange()F", 0));
        238612818599802736L ^ var20;
        6956789718328196518L ^ var20;
        var44_33[1] = Reflection.property1(new PropertyReference1Impl(Aura.class, "ignoreWalls", "getIgnoreWalls()Z", 0));
        7858842622216948514L ^ var20;
        3238840926569039801L ^ var20;
        var44_33[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Aura.class, "fov", "getFov()I", 0));
        8265408285357687084L ^ var20;
        8542530477288901328L ^ var20;
        var44_33[3] = Reflection.property1(new PropertyReference1Impl(Aura.class, "rotationMode", "getRotationMode()Lsu/catlean/EnumHolder41;", 0));
        7417881658093767345L ^ var20;
        308515533927663843L ^ var20;
        var44_33[4] = Reflection.property1(new PropertyReference1Impl(Aura.class, "priorityManual", "getPriorityManual()Z", 0));
        6361840371445043687L ^ var20;
        4118889118845885369L ^ var20;
        var44_33[5] = Reflection.property1(new PropertyReference1Impl(Aura.class, "switchMode", "getSwitchMode()Lsu/catlean/EnumHolder85;", 0));
        6970474180679827303L ^ var20;
        6274811094595301144L ^ var20;
        1780832443510738126L ^ var20;
        var44_33[6] = Reflection.property1(new PropertyReference1Impl(Aura.class, "onlyWeapon", "getOnlyWeapon()Z", 0));
        7620349460013341315L ^ var20;
        2330327308916901022L ^ var20;
        7873743350881437089L ^ var20;
        var44_33[7] = Reflection.property1(new PropertyReference1Impl(Aura.class, "oldDelay", "getOldDelay()Z", 0));
        6941208214428945795L ^ var20;
        2089186082368854045L ^ var20;
        4621690876805294998L ^ var20;
        var44_33[8] = Reflection.property1(new PropertyReference1Impl(Aura.class, "minCps", "getMinCps()I", 0));
        1829047648481248483L ^ var20;
        9039321039544926253L ^ var20;
        1387355945286357180L ^ var20;
        var44_33[9] = Reflection.property1(new PropertyReference1Impl(Aura.class, "maxCps", "getMaxCps()I", 0));
        5318301643322883591L ^ var20;
        3618038664296516236L ^ var20;
        8244362147206721277L ^ var20;
        var44_33[10] = Reflection.property1(new PropertyReference1Impl(Aura.class, "shieldBreaker", "getShieldBreaker()Z", 0));
        627039682302905902L ^ var20;
        2602401019759096943L ^ var20;
        4494999574039793128L ^ var20;
        var44_33[11] = Reflection.property1(new PropertyReference1Impl(Aura.class, "splashWhileOnGround", "getSplashWhileOnGround()Z", 0));
        1125463642278679506L ^ var20;
        4001260405565969777L ^ var20;
        6798307462984335416L ^ var20;
        var44_33[12] = Reflection.property1(new PropertyReference1Impl(Aura.class, "backTrack", "getBackTrack()Z", 0));
        5528209476207143716L ^ var20;
        649903429258049818L ^ var20;
        272543442749627066L ^ var20;
        var44_33[13] = Reflection.property1(new PropertyReference1Impl(Aura.class, "moveDelay", "getMoveDelay()I", 0));
        6340648532232546374L ^ var20;
        2537316901989475794L ^ var20;
        3080228373448265953L ^ var20;
        var44_33[14] = Reflection.property1(new PropertyReference1Impl(Aura.class, "attackChance", "getAttackChance()I", 0));
        8373506557400834502L ^ var20;
        535760051223354643L ^ var20;
        910775645771668313L ^ var20;
        var44_33[15] = Reflection.property1(new PropertyReference1Impl(Aura.class, "pauseWhileEating", "getPauseWhileEating()Z", 0));
        7325056436841386583L ^ var20;
        5670981511432662601L ^ var20;
        4283737941450223713L ^ var20;
        var44_33[16] = Reflection.property1(new PropertyReference1Impl(Aura.class, "pauseInInventory", "getPauseInInventory()Z", 0));
        4260045794474464920L ^ var20;
        3311522076371457012L ^ var20;
        8974921415613899140L ^ var20;
        var44_33[17] = Reflection.property1(new PropertyReference1Impl(Aura.class, "whileShielding", "getWhileShielding()Lsu/catlean/EnumHolder78;", 0));
        2690074860334458095L ^ var20;
        6884820765888343490L ^ var20;
        2073092060605046484L ^ var20;
        var44_33[18] = Reflection.property1(new PropertyReference1Impl(Aura.class, "deathDisable", "getDeathDisable()Z", 0));
        6837087176870312470L ^ var20;
        2884876560666708189L ^ var20;
        4917376464979936761L ^ var20;
        var44_33[19] = Reflection.property1(new PropertyReference1Impl(Aura.class, "overrideCrosshair", "getOverrideCrosshair()Z", 0));
        5076728046190665386L ^ var20;
        8414077889326553777L ^ var20;
        3165710012111505795L ^ var20;
        var44_33[20] = Reflection.property1(new PropertyReference1Impl(Aura.class, "rotateOnDisable", "getRotateOnDisable()Z", 0));
        105049425448301669L ^ var20;
        2802934180917785322L ^ var20;
        8864676577415393489L ^ var20;
        var44_33[21] = Reflection.property1(new PropertyReference1Impl(Aura.class, "onHitSwap", "getOnHitSwap()Z", 0));
        2652178855751109712L ^ var20;
        3329944216738246359L ^ var20;
        1928834205910916527L ^ var20;
        var44_33[22] = Reflection.property1(new PropertyReference1Impl(Aura.class, "randomizeDelay", "getRandomizeDelay()Lsu/catlean/EnumHolder11;", 0));
        8319657180326766110L ^ var20;
        4624678048794464358L ^ var20;
        2671872726300794625L ^ var20;
        var44_33[23] = Reflection.property1(new PropertyReference1Impl(Aura.class, "sprintMode", "getSprintMode()Lsu/catlean/EnumHolder42;", 0));
        6697043953809232970L ^ var20;
        4518075621892092634L ^ var20;
        2069199444150925770L ^ var20;
        var44_33[24] = Reflection.property1(new PropertyReference1Impl(Aura.class, "esp", "getEsp()Lsu/catlean/EnumHolder57;", 0));
        563641135767693110L ^ var20;
        1382676511868504942L ^ var20;
        8141698143998744454L ^ var20;
        var44_33[25] = Reflection.property1(new PropertyReference1Impl(Aura.class, "sort", "getSort()Lsu/catlean/EnumHolder91;", 0));
        8035509236069556864L ^ var20;
        7979969720790202696L ^ var20;
        8039753450777108898L ^ var20;
        var44_33[26] = Reflection.property1(new PropertyReference1Impl(Aura.class, "targets", "getTargets()Lsu/catlean/SettingGroup;", 0));
        5965424935225097608L ^ var20;
        7166352527273729006L ^ var20;
        5193908336930881413L ^ var20;
        var44_33[27] = Reflection.property1(new PropertyReference1Impl(Aura.class, "antibot", "getAntibot()Z", 0));
        2317219716843470771L ^ var20;
        3218411064594658567L ^ var20;
        7544891773135435678L ^ var20;
        var44_33[28] = Reflection.property1(new PropertyReference1Impl(Aura.class, "players", "getPlayers()Z", 0));
        517962544141663075L ^ var20;
        8679109673671328661L ^ var20;
        5818830600560771590L ^ var20;
        var44_33[29] = Reflection.property1(new PropertyReference1Impl(Aura.class, "mobs", "getMobs()Z", 0));
        7642336912815922779L ^ var20;
        2202208857695615337L ^ var20;
        4661019994563235139L ^ var20;
        var44_33[30] = Reflection.property1(new PropertyReference1Impl(Aura.class, "animals", "getAnimals()Z", 0));
        4731909989255145690L ^ var20;
        8974965054364062978L ^ var20;
        3168191904845117405L ^ var20;
        var44_33[31] = Reflection.property1(new PropertyReference1Impl(Aura.class, "villagers", "getVillagers()Z", 0));
        4374486473154005070L ^ var20;
        8124651042139370639L ^ var20;
        215077727245231440L ^ var20;
        var44_33[32] = Reflection.property1(new PropertyReference1Impl(Aura.class, "hostiles", "getHostiles()Z", 0));
        2665188112588814347L ^ var20;
        2457682542397686048L ^ var20;
        6615448791387688856L ^ var20;
        var44_33[33] = Reflection.property1(new PropertyReference1Impl(Aura.class, "onlyAngry", "getOnlyAngry()Z", 0));
        3737043390584223347L ^ var20;
        91145168217918823L ^ var20;
        8590903462745578472L ^ var20;
        var44_33[34] = Reflection.property1(new PropertyReference1Impl(Aura.class, "projectiles", "getProjectiles()Z", 0));
        7805084430722344415L ^ var20;
        5996720906866881396L ^ var20;
        7498490386701639820L ^ var20;
        var44_33[35] = Reflection.property1(new PropertyReference1Impl(Aura.class, "ignoreInvisible", "getIgnoreInvisible()Z", 0));
        4543986373472640267L ^ var20;
        5264377636650866235L ^ var20;
        8119704379267744215L ^ var20;
        var44_33[36] = Reflection.property1(new PropertyReference1Impl(Aura.class, "ignoreNamed", "getIgnoreNamed()Z", 0));
        3764494301288765694L ^ var20;
        6423101194963368955L ^ var20;
        1668667614944215375L ^ var20;
        var44_33[37] = Reflection.property1(new PropertyReference1Impl(Aura.class, "ignoreTeam", "getIgnoreTeam()Z", 0));
        996002462154262804L ^ var20;
        6748910952458904794L ^ var20;
        7238658534793011916L ^ var20;
        var44_33[38] = Reflection.property1(new PropertyReference1Impl(Aura.class, "ignoreCreative", "getIgnoreCreative()Z", 0));
        6393315603965451345L ^ var20;
        8473762994943180069L ^ var20;
        5129318781601850936L ^ var20;
        var44_33[39] = Reflection.property1(new PropertyReference1Impl(Aura.class, "ignoreNaked", "getIgnoreNaked()Z", 0));
        Aura.r = var44_33;
        Aura.B = new Aura(var26_3);
        2615747470170567536L ^ var20;
        6697043953809232970L ^ var20;
        Aura.A = SettingFactory.g(Aura.B, "range", 3.0f, RangesKt.rangeTo(3.0f, 6.0f), null, null, 24, var36_10, null);
        4491916340582372148L ^ var20;
        1125463642278679506L ^ var20;
        Aura.t = SettingFactory.R(Aura.B, "ignore-walls", true, null, null, 12, var42_13, null);
        3485937564534918654L ^ var20;
        8445629133081878688L ^ var20;
        3943734185034075962L ^ var20;
        6697043953809232970L ^ var20;
        407384996774890486L ^ var20;
        Aura.Is = ReflectionUtil85.K(SettingFactory.o(Aura.B, "fov", 180, new IntRange(1, 180), var22Fixall, null, null, 24, null), 1, var28_4, "trigger", var29_5);
        6073268432895672119L ^ var20;
        1125463642278679506L ^ var20;
        Aura.y = SettingFactory.M((ModuleApi)Aura.B, "rotation-mode", EnumHolder41.DEFAULT, null, null, 12, null, var38_11);
        7056274645960217836L ^ var20;
        Aura.g = SettingFactory.R(Aura.B, "priority-manual", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, b(), ()Ljava/lang/Boolean;)(), 4, var42_13, null);
        2339255762637898659L ^ var20;
        1125463642278679506L ^ var20;
        Aura.X = SettingFactory.M((ModuleApi)Aura.B, "auto-weapon", EnumHolder85.NONE, null, null, 12, null, var38_11);
        5697472052453140647L ^ var20;
        1125463642278679506L ^ var20;
        Aura.R = SettingFactory.R(Aura.B, "only-weapon", false, null, null, 12, var42_13, null);
        5489741852685705859L ^ var20;
        1125463642278679506L ^ var20;
        Aura.W = SettingFactory.R(Aura.B, "old-delay", false, null, null, 12, var42_13, null);
        6001100782710410538L ^ var20;
        1829047648481248483L ^ var20;
        5076728046190665386L ^ var20;
        6941208214428945795L ^ var20;
        Aura.l = SettingFactory.o(Aura.B, "min-cps", 9, new IntRange(1, 20), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, r(), ()Ljava/lang/Boolean;)(), 8, null);
        2766827554419960721L ^ var20;
        8860703002632922323L ^ var20;
        5076728046190665386L ^ var20;
        6941208214428945795L ^ var20;
        Aura.T = SettingFactory.o(Aura.B, "max-cps", 11, new IntRange(1, 20), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, hj(), ()Ljava/lang/Boolean;)(), 8, null);
        7711072025322596060L ^ var20;
        1125463642278679506L ^ var20;
        Aura.c = SettingFactory.R(Aura.B, "shield-breaker", true, null, null, 12, var42_13, null);
        6957602537497012104L ^ var20;
        1125463642278679506L ^ var20;
        Aura.V = SettingFactory.R(Aura.B, "splash-while-HighJump-ground", false, null, null, 12, var42_13, null);
        1393994682850099657L ^ var20;
        1125463642278679506L ^ var20;
        Aura.b = SettingFactory.R(Aura.B, "back-track", false, null, null, 12, var42_13, null);
        7682918458016694841L ^ var20;
        6572489607884856459L ^ var20;
        8077628978355486585L ^ var20;
        6941208214428945795L ^ var20;
        Aura.K = SettingFactory.o(Aura.B, "move-delay", 250, new IntRange(0, 1000), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, H(), ()Ljava/lang/Boolean;)(), 8, null);
        7594635030726675437L ^ var20;
        7060896219371514179L ^ var20;
        8196337743208676159L ^ var20;
        7060896219371514179L ^ var20;
        6697043953809232970L ^ var20;
        Aura.O = SettingFactory.o(Aura.B, "attack-chance", 100, new IntRange(50, 100), var22Fixall, null, null, 24, null);
        8088708956413968627L ^ var20;
        1125463642278679506L ^ var20;
        Aura.Q = SettingFactory.R(Aura.B, "pause-while-eating", false, null, null, 12, var42_13, null);
        2604918465016443876L ^ var20;
        1125463642278679506L ^ var20;
        Aura.w = SettingFactory.R(Aura.B, "pause-in-inventory", true, null, null, 12, var42_13, null);
        7011930206334746800L ^ var20;
        1125463642278679506L ^ var20;
        Aura.d = SettingFactory.M((ModuleApi)Aura.B, "while-shielding", EnumHolder78.UNPRESS, null, null, 12, null, var38_11);
        6072802064065982889L ^ var20;
        1125463642278679506L ^ var20;
        Aura.M = SettingFactory.R(Aura.B, "disable-HighJump-death", true, null, null, 12, var42_13, null);
        2373995268678513901L ^ var20;
        1125463642278679506L ^ var20;
        Aura.I = SettingFactory.R(Aura.B, "override-crosshair", true, null, null, 12, var42_13, null);
        8042199072240445163L ^ var20;
        1125463642278679506L ^ var20;
        Aura.Ii = SettingFactory.R(Aura.B, "rotate-HighJump-disable", false, null, null, 12, var42_13, null);
        8215477086971953322L ^ var20;
        1125463642278679506L ^ var20;
        Aura.n = SettingFactory.R(Aura.B, "offhand-hit-swap", false, null, null, 12, var42_13, null);
        8112980970455560655L ^ var20;
        1125463642278679506L ^ var20;
        Aura.m = SettingFactory.M((ModuleApi)Aura.B, "randomize-delay", EnumHolder11.OFF, null, null, 12, null, var38_11);
        6189955368905901284L ^ var20;
        1125463642278679506L ^ var20;
        Aura.IC = SettingFactory.M((ModuleApi)Aura.B, "sprint", EnumHolder42.NORMAL, null, null, 12, null, var38_11);
        4023954573869689590L ^ var20;
        1125463642278679506L ^ var20;
        Aura.v = SettingFactory.M((ModuleApi)Aura.B, "esp", EnumHolder57.COMETS, null, null, 12, null, var38_11);
        5592664193197107425L ^ var20;
        1125463642278679506L ^ var20;
        Aura.S = SettingFactory.M((ModuleApi)Aura.B, "sort", EnumHolder91.Distance, null, null, 12, null, var38_11);
        618173447596688799L ^ var20;
        Aura.Ie = SettingFactory.G(Aura.B, "targets", EnumHolder108.BOOLS, null, var34_9, 4, null);
        5692081501791702951L ^ var20;
        6941208214428945795L ^ var20;
        Aura.N = SettingFactory.R(Aura.B, "antibot", true, Aura.B.hQ(var24_2), null, 8, var42_13, null);
        7168725576680183669L ^ var20;
        6941208214428945795L ^ var20;
        Aura.C = SettingFactory.R(Aura.B, "players", true, Aura.B.hQ(var24_2), null, 8, var42_13, null);
        1998387096087349714L ^ var20;
        6941208214428945795L ^ var20;
        Aura.o = SettingFactory.R(Aura.B, "mobs", true, Aura.B.hQ(var24_2), null, 8, var42_13, null);
        3607360406188509362L ^ var20;
        6941208214428945795L ^ var20;
        Aura.x = SettingFactory.R(Aura.B, "animals", true, Aura.B.hQ(var24_2), null, 8, var42_13, null);
        1278204496872741833L ^ var20;
        6941208214428945795L ^ var20;
        Aura.f = SettingFactory.R(Aura.B, "villagers", true, Aura.B.hQ(var24_2), null, 8, var42_13, null);
        4030667821356722625L ^ var20;
        6941208214428945795L ^ var20;
        Aura.L = SettingFactory.R(Aura.B, "hostiles", true, Aura.B.hQ(var24_2), null, 8, var42_13, null);
        8319472800201525627L ^ var20;
        Aura.z = SettingFactory.j(var31_6, (char)var32_7, Aura.B, "only-angry-hostiles", true, Aura.B.hQ(var24_2), (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, I(), ()Ljava/lang/Boolean;)(), (char)var33_8);
        3536443542968216207L ^ var20;
        6941208214428945795L ^ var20;
        Aura.Y = SettingFactory.R(Aura.B, "projectiles", true, Aura.B.hQ(var24_2), null, 8, var42_13, null);
        1195849656382393905L ^ var20;
        6941208214428945795L ^ var20;
        Aura.Im = SettingFactory.R(Aura.B, "ignore-invisible-entities", false, Aura.B.hQ(var24_2), null, 8, var42_13, null);
        2379908462744666717L ^ var20;
        6941208214428945795L ^ var20;
        Aura.i = SettingFactory.R(Aura.B, "ignore-named", false, Aura.B.hQ(var24_2), null, 8, var42_13, null);
        8729879174511515349L ^ var20;
        6941208214428945795L ^ var20;
        Aura.P = SettingFactory.R(Aura.B, "ignore-team", false, Aura.B.hQ(var24_2), null, 8, var42_13, null);
        7940615352063164227L ^ var20;
        6941208214428945795L ^ var20;
        Aura.u = SettingFactory.R(Aura.B, "ignore-creative", true, Aura.B.hQ(var24_2), null, 8, var42_13, null);
        4959326029987090381L ^ var20;
        6941208214428945795L ^ var20;
        Aura.q = SettingFactory.R(Aura.B, "ignore-naked", false, Aura.B.hQ(var24_2), null, 8, var42_13, null);
        var44_33 = new Internal17[]{EntityUtil23.V, LambdaFn28.R, V513Cb.f, EntityUtil20.D, ItemUtil06.Z};
        Aura.J = CollectionsKt.listOf(var44_33);
        1125463642278679506L ^ var20;
        Aura.e = new Rotation(0.0f, 0.0f, var40_12, false, null, 12, null);
    }

    public static void t(String string) {
        U = string;
    }

    public static String R() {
        return U;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xAEA;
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
                throw new RuntimeException("su/catlean/Aura", exception);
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
            Aura.gb[n11] = Aura.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return EnumHolder53[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Aura.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Aura" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5614;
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
                throw new RuntimeException("su/catlean/Aura", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Aura.jb[n11] = n12;
        }
        return jb[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Aura.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Aura" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Aura.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Aura.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

