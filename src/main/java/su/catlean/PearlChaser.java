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
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.FluidBlock;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.world.AfterEntitySpawn;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.AutoCrystal;
import su.catlean.Aura;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn25;
import su.catlean.Mc;
import su.catlean.EnumHolder134;
import su.catlean.InputManager;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class PearlChaser
extends ModuleBase {
    @NotNull
    public static final PearlChaser N;
    static final KProperty[] u;
    @NotNull
    private static final BooleanSetting U;
    @NotNull
    private static final LambdaFn41 I;
    @NotNull
    private static final ReflectionUtil84 S;
    @Nullable
    private static BlockPos C;
    private static int t;
    private static int T;
    @NotNull
    private static final HashMap m;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long k;

    private PearlChaser(char c10, char c11, int n10) {
        long l10 = ((long)c10 << 48 | (long)c11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x75E72F6E213EL;
        long cfr_ignored_0 = 0x1F4677B148013D35L ^ l10;
        super(l11, "pearl-chaser", CategoryRegistry.m(), null, 4, null);
    }

    private final boolean d(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x24CD852D2962L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)U.k((short)n10, this, u[0], (short)n11, n12);
    }

    private final EnumHolder134 u(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3E2764077048L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder134)((Object)I.k((short)n10, this, u[1], (short)n11, n12));
    }

    @Flow
    private final void n(AfterEntitySpawn afterEntitySpawn) {
        long l10 = b ^ 0x11A3F0B83F89L;
        long l11 = l10 ^ 0x2D0E2B19FFE0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        try {
            if (afterEntitySpawn.getEntity() instanceof EnderPearlEntity) {
                Mc.i((char)n10, n11, (short)n12).getPlayers().stream().min(Comparator.comparingDouble(arg_0 -> PearlChaser.e(arg_0 -> PearlChaser.D(afterEntitySpawn, arg_0), arg_0))).ifPresent(arg_0 -> PearlChaser.g(arg_0 -> PearlChaser.v(afterEntitySpawn, arg_0), arg_0));
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Flow(priority=-10)
    private final void R(PlayerUpdateEvent playerUpdateEvent) {
        BlockPos blockPos;
        float f10;
        float f11;
        BlockPos blockPos2;
        long l10;
        long l11;
        long l12;
        long l13;
        block124: {
            double d10;
            CallSite callSite;
            long l14;
            long l15;
            int n10;
            int n11;
            int n12;
            int n13;
            block110: {
                int n14;
                long l16;
                long l17;
                long l18;
                long l19;
                int n15;
                int n16;
                int n17;
                block109: {
                    long l20;
                    block97: {
                        float f12;
                        block98: {
                            Map map;
                            Object object;
                            block107: {
                                block105: {
                                    PlayerEntity playerEntity;
                                    block106: {
                                        AutoCrystal o62;
                                        block104: {
                                            long l21;
                                            block103: {
                                                PlayerEntity playerEntity2;
                                                block125: {
                                                    block100: {
                                                        Entity entity;
                                                        block102: {
                                                            boolean bl2;
                                                            block101: {
                                                                Aura od2;
                                                                block99: {
                                                                    long l22 = l13 = b ^ 0x4B9EBC8FDBDL;
                                                                    long l23 = l22 ^ 0x381430693DD4L;
                                                                    n17 = (int)(l23 >>> 48);
                                                                    n16 = (int)(l23 << 16 >>> 32);
                                                                    n15 = (int)(l23 << 48 >>> 48);
                                                                    l19 = l22 ^ 0x580FE2EC7861L;
                                                                    l21 = l22 ^ 0x30C3D08F06BCL;
                                                                    long l24 = l22 ^ 0x170D8BFCD218L;
                                                                    n13 = (int)(l24 >>> 32);
                                                                    n12 = (int)(l24 << 32 >>> 48);
                                                                    n11 = (int)(l24 << 48 >>> 48);
                                                                    l18 = l22 ^ 0x128443D32602L;
                                                                    long l25 = l22 ^ 0x2D72D76C6960L;
                                                                    n10 = (int)(l25 >>> 56);
                                                                    l15 = l25 << 8 >>> 8;
                                                                    l12 = l22 ^ 0x7448C9AEFC85L;
                                                                    l11 = l22 ^ 0x7E241EE24D29L;
                                                                    l10 = l22 ^ 0x27160CADBE90L;
                                                                    l17 = l22 ^ 0x618113E3F773L;
                                                                    l16 = l22 ^ 0x63C5436A598FL;
                                                                    l20 = l22 ^ 0x36FBA636CD83L;
                                                                    l14 = l22 ^ 0xCEB87E842CEL;
                                                                    C = null;
                                                                    callSite = ReflectionInterop.a("A", (long)8888453075337327576L, (long)l13);
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    n14 = this.d(l18);
                                                                                    if (callSite != null) break block97;
                                                                                    if (n14 == 0) break block98;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                od2 = Aura.B;
                                                                                if (callSite != null) break block99;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (od2.hL() == null) break block100;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        od2 = Aura.B;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            bl2 = od2.Z(l21);
                                                                            if (callSite != null) break block101;
                                                                            if (!bl2) break block100;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        entity = Aura.B.hL();
                                                                        if (callSite != null) break block102;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    bl2 = entity instanceof PlayerEntity;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                if (!bl2) break block100;
                                                                Entity entity2 = Aura.B.hL();
                                                                entity = entity2;
                                                                long cfr_ignored_4 = 0x2EF21FB1BEA505BDL ^ l13;
                                                                Intrinsics.checkNotNull(entity2, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.player.Player");
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        playerEntity2 = (PlayerEntity)entity;
                                                        if (callSite == null) {
                                                            object = playerEntity2;
                                                            try {
                                                                if (!m.containsKey(object)) {
                                                                    ((Map)m).put(object, Mc.Z());
                                                                }
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        break block125;
                                                    }
                                                    try {
                                                        o62 = AutoCrystal.V;
                                                        if (callSite != null) break block103;
                                                        playerEntity2 = o62.A7();
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                if (playerEntity2 == null) break block105;
                                                o62 = AutoCrystal.V;
                                            }
                                            try {
                                                try {
                                                    if (callSite != null) break block104;
                                                    if (!o62.Z(l21)) break block105;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                o62 = AutoCrystal.V;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                playerEntity = o62.A7();
                                                if (callSite != null) break block106;
                                                if (playerEntity == null) break block105;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            PlayerEntity playerEntity3 = AutoCrystal.V.A7();
                                            playerEntity = playerEntity3;
                                            long cfr_ignored_5 = 0x1E87C7DE09EAB5BL ^ l13;
                                            Intrinsics.checkNotNull(playerEntity3, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.player.Player");
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    object = playerEntity;
                                    try {
                                        try {
                                            map = m;
                                            if (callSite != null) break block107;
                                            if (((HashMap)map).containsKey(object)) break block105;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        ((Map)m).put(object, Mc.Z());
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                map = new HashMap(m);
                            }
                            object = map;
                            boolean bl3 = false;
                            blockPos2 = object.entrySet().iterator();
                            while (blockPos2.hasNext()) {
                                block108: {
                                    Map.Entry entry;
                                    Map.Entry entry2 = entry = blockPos2.next();
                                    boolean bl4 = false;
                                    try {
                                        try {
                                            try {
                                                if (callSite != null) break block108;
                                                long l26 = Mc.Z();
                                                Object v10 = entry2.getValue();
                                                long cfr_ignored_6 = 0x7D96DE45AD7A24F1L ^ l13;
                                                Intrinsics.checkNotNullExpressionValue(v10, "<get-value>(...)");
                                                long l27 = l26 - ((Number)v10).longValue() - k;
                                                n14 = l27 == 0L ? 0 : (l27 < 0L ? -1 : 1);
                                                if (callSite != null) break block97;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            if (n14 <= 0) break block108;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        m.remove(entry2.getKey());
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                if (callSite == null) continue;
                                break;
                            }
                        }
                        n14 = (f12 = Mc.f(l19).getHealth() - 5.0f) == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
                    }
                    try {
                        if (callSite != null) break block109;
                        if (n14 < 0) {
                            return;
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    long cfr_ignored_7 = 0x4AA66E882D6DC449L ^ l13;
                    n14 = S.C(500, l20) ? 1 : 0;
                }
                if (n14 == 0) {
                    return;
                }
                for (Object t10 : Mc.i((char)n17, n16, (short)n15).getEntities()) {
                    block123: {
                        Collection collection;
                        Entity entity;
                        block120: {
                            Object object;
                            Collection collectioPhaseWidget;
                            Object object2;
                            block121: {
                                block122: {
                                    boolean bl5;
                                    block118: {
                                        block119: {
                                            void var38_32;
                                            boolean bl6;
                                            boolean bl7;
                                            block113: {
                                                int n18;
                                                int n19;
                                                block112: {
                                                    block111: {
                                                        long cfr_ignored_8 = 0x588F9C91FA80F5B2L ^ l13;
                                                        Intrinsics.checkNotNullExpressionValue(t10, "next(...)");
                                                        entity = (Entity)t10;
                                                        try {
                                                            try {
                                                                d10 = (double)(entity instanceof EnderPearlEntity);
                                                                if (callSite != null) break block110;
                                                                if (callSite != null) break block111;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (d10 == false) continue;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        n19 = ((EnderPearlEntity)entity).getId();
                                                    }
                                                    try {
                                                        n18 = t;
                                                        if (callSite != null) break block112;
                                                        if (n19 == n18) continue;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    n19 = ((EnderPearlEntity)entity).getId();
                                                    n18 = T;
                                                }
                                                if (n19 == n18) continue;
                                                List list = Mc.i((char)n17, n16, (short)n15).getPlayers();
                                                long cfr_ignored_9 = 0x47258B4BE2CC0284L ^ l13;
                                                Intrinsics.checkNotNullExpressionValue(list, "players(...)");
                                                Iterable iterable = list;
                                                bl7 = false;
                                                object2 = iterable;
                                                collectioPhaseWidget = new ArrayList();
                                                boolean bl8 = false;
                                                Iterator iterator2 = object2.iterator();
                                                while (iterator2.hasNext()) {
                                                    boolean bl9;
                                                    Object t11;
                                                    block117: {
                                                        block116: {
                                                            block114: {
                                                                t11 = iterator2.next();
                                                                AbstractClientPlayerEntity abstractClientPlayerEntity = (AbstractClientPlayerEntity)t11;
                                                                boolean bl10 = false;
                                                                try {
                                                                    block115: {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        bl6 = m.containsKey(abstractClientPlayerEntity);
                                                                                        if (callSite != null) break block113;
                                                                                        if (callSite != null) break block114;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    if (bl6) break block115;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                bl9 = N.d(l18);
                                                                                if (callSite != null) break block114;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (bl9) break block116;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    bl9 = Intrinsics.areEqual(abstractClientPlayerEntity, Mc.f(l19));
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                if (callSite != null) break block117;
                                                                if (bl9) break block116;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            bl9 = true;
                                                            break block117;
                                                        }
                                                        bl9 = false;
                                                    }
                                                    if (!bl9) continue;
                                                    collectioPhaseWidget.add(t11);
                                                    if (callSite == null) continue;
                                                    break;
                                                }
                                                Iterable iterable2 = (List)collectioPhaseWidget;
                                                bl6 = false;
                                            }
                                            bl7 = bl6;
                                            object2 = var38_32.iterator();
                                            try {
                                                try {
                                                    bl5 = object2.hasNext();
                                                    if (callSite != null) break block118;
                                                    if (bl5) break block119;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                collection = null;
                                                break block120;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        collectioPhaseWidget = object2.next();
                                        try {
                                            object = object2;
                                            if (callSite != null) break block121;
                                            bl5 = object.hasNext();
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        if (bl5) break block122;
                                        collection = collectioPhaseWidget;
                                        break block120;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                object = collectioPhaseWidget;
                            }
                            AbstractClientPlayerEntity abstractClientPlayerEntity = (AbstractClientPlayerEntity)object;
                            boolean bl11 = false;
                            double d11 = abstractClientPlayerEntity.squaredDistanceTo(N.W(l17, entity));
                            block81: while (true) {
                                Object e10 = object2.next();
                                AbstractClientPlayerEntity abstractClientPlayerEntity2 = (AbstractClientPlayerEntity)e10;
                                boolean bl12 = false;
                                boolean bl13 = true;
                                do {
                                    block127: {
                                        double d12;
                                        block126: {
                                            if (!bl13 || (bl13 = false)) break block126;
                                            d12 = abstractClientPlayerEntity2.squaredDistanceTo(N.W(l17, entity));
                                            if (Double.compare(d11, d12) <= 0) break block127;
                                            collectioPhaseWidget = e10;
                                        }
                                        d11 = d12;
                                    }
                                    if (object2.hasNext()) continue block81;
                                } while (callSite != null);
                                break;
                            }
                            collection = collectioPhaseWidget;
                        }
                        blockPos2 = (AbstractClientPlayerEntity)collection;
                        try {
                            if (callSite != null || blockPos2 == null) break block123;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        BlockPos blockPos3 = blockPos2;
                        boolean bl14 = false;
                        Vec3d vec3d = ((EnderPearlEntity)entity).getVelocity();
                        long cfr_ignored_10 = 0x48504E986C4D8DBBL ^ l13;
                        Intrinsics.checkNotNullExpressionValue(vec3d, "getDeltaMovement(...)");
                        C = N.e(l16, N.W(l17, entity), vec3d);
                        t = ((EnderPearlEntity)entity).getId();
                        continue;
                    }
                    if (callSite == null) continue;
                }
                try {
                    if (C == null) {
                        return;
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                ClientPlayerEntity clientPlayerEntity = Mc.f(l19);
                BlockPos blockPos4 = C;
                Intrinsics.checkNotNull(blockPos4);
                double d13 = clientPlayerEntity.squaredDistanceTo(blockPos4.toCenterPos()) - 49.0;
                d10 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
            }
            if (d10 < 0) {
                return;
            }
            BlockPos blockPos5 = C;
            Intrinsics.checkNotNull(blockPos5);
            Vec3d vec3d = blockPos5.toCenterPos();
            long cfr_ignored_11 = 0x7C1747B63725E63EL ^ l13;
            Intrinsics.checkNotNullExpressionValue(vec3d, "getCenter(...)");
            Vec3d vec3d2 = vec3d;
            f11 = Rotation.g.Q((byte)n10, l15, vec3d2).M();
            BlockPos blockPos6 = C;
            Intrinsics.checkNotNull(blockPos6);
            f10 = this.R(blockPos6, l14, f11);
            try {
                if (Float.isNaN(f10)) {
                    return;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            blockPos2 = this.T(n13, f11, (char)n12, f10, n11);
            try {
                try {
                    blockPos = blockPos2;
                    if (callSite != null) break block124;
                    if (blockPos == null) return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                BlockPos blockPos7 = C;
                blockPos = blockPos7;
                Intrinsics.checkNotNull(blockPos7);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if (blockPos.getSquaredDistance((Position)blockPos2.toCenterPos()) > 36.0) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        long cfr_ignored_12 = 0x30BD2EE8EC7074E2L ^ l13;
        Rotation qq2 = new Rotation(f11, Math.clamp(f10, -89.0f, 89.0f), l10, false, null, 12, null);
        long cfr_ignored_13 = 0xA587FDFA4BEFC5BL ^ l13;
        InputManager.Z.l(l12, new LambdaFn25(l11, qq2, 150, () -> PearlChaser.K(qq2)));
        C = null;
        S.a();
    }

    /*
     * Exception decompiling
     */
    private final float R(BlockPos var1Fixall, long var2_2, float var4_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [29[UNCONDITIONALDOLOOP]], but top level block is 7[TRYBLOCK]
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

    private final BlockPos T(int n10, float f10, char c10, float f11, int n11) {
        long l10;
        long l11 = l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x626C9AB22DAFL;
        long l13 = l11 ^ 0x62F5C8D886CEL;
        int n12 = (int)(l13 >>> 48);
        int n13 = (int)(l13 << 16 >>> 48);
        int n14 = (int)(l13 << 32 >>> 32);
        long l14 = l11 ^ 0x59A63B340C41L;
        Vec3d vec3d = Mc.f(l12).getEyePos();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)PearlChaser.b("h", (int)29384, (long)(0x1C324403CC1345FL ^ l10))));
        return this.e(l14, vec3d, this.b((short)n12, (char)n13, f11, f10, n14));
    }

    /*
     * Exception decompiling
     */
    private final BlockPos e(long var1Fixall, Vec3d var3_2, Vec3d var4_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [13[UNCONDITIONALDOLOOP]], but top level block is 14[WHILELOOP]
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

    private final Vec3d L(Vec3d vec3d, long l10, Vec3d vec3d2) {
        double d10;
        Vec3d vec3d3;
        long l11 = (l10 = b ^ l10) ^ 0x7213A5F6F9E3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        try {
            vec3d3 = vec3d;
            d10 = Mc.i((char)n10, n11, (short)n12).getBlockState(BlockPos.ofFloored((Position)((Position)vec3d2))).getBlock() instanceof FluidBlock ? 0.8 : 0.99;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Vec3d vec3d4 = vec3d3.multiply(d10);
        Intrinsics.checkNotNullExpressionValue(vec3d4, (String)((Object)PearlChaser.b("h", (int)18121, (long)(0x31535F817FDE91ADL ^ l10))));
        return vec3d4;
    }

    private final Vec3d b(short s10, char c10, float f10, float f11, int n10) {
        double d10;
        double d11;
        Vec3d vec3d;
        long l10;
        long l11;
        block6: {
            ClientPlayerEntity clientPlayerEntity;
            block4: {
                block5: {
                    l11 = ((long)s10 << 48 | (long)c10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
                    l10 = l11 ^ 0x2DF7A1C82CB7L;
                    double d12 = Math.PI / 180;
                    double d13 = -Math.sin((double)f11 * d12) * Math.cos((double)f10 * d12);
                    CallSite callSite = ReflectionInterop.a("A", (long)3426206887309338382L, (long)l11);
                    double d14 = -Math.sin((double)f10 * d12);
                    double d15 = Math.cos((double)f11 * d12) * Math.cos((double)f10 * d12);
                    try {
                        try {
                            vec3d = new Vec3d(d13, d14, d15).multiply(1.5);
                            d11 = Mc.f((long)l10).getMovement().x;
                            clientPlayerEntity = Mc.f(l10);
                            if (callSite != null) break block4;
                            if (!clientPlayerEntity.isOnGround()) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        d10 = 0.0;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                clientPlayerEntity = Mc.f(l10);
            }
            d10 = clientPlayerEntity.getMovement().y;
        }
        Vec3d vec3d2 = vec3d.add(d11, d10, Mc.f((long)l10).getMovement().z);
        Intrinsics.checkNotNullExpressionValue(vec3d2, (String)((Object)PearlChaser.b("h", (int)15124, (long)(0x67D3EA71BC7F7C98L ^ l11))));
        return vec3d2;
    }

    private static final double D(AfterEntitySpawn afterEntitySpawn, AbstractClientPlayerEntity abstractClientPlayerEntity) {
        long l10 = b ^ 0x45C6738A93D8L;
        long l11 = l10 ^ 0x20FE8BA19916L;
        return abstractClientPlayerEntity.squaredDistanceTo(N.W(l11, afterEntitySpawn.getEntity()));
    }

    private static final double e(Function1 function1, Object object) {
        return ((Number)function1.invoke(object)).doubleValue();
    }

    private static final Unit v(AfterEntitySpawn afterEntitySpawn, AbstractClientPlayerEntity abstractClientPlayerEntity) {
        block6: {
            int n10;
            block5: {
                long l10 = b ^ 0x8378083C191L;
                long l11 = l10 ^ 0x548189A7444DL;
                CallSite callSite = ReflectionInterop.a("A", (long)5149352104791281652L, (long)l10);
                long cfr_ignored_0 = 0x4D8735AC368A23ECL ^ l10;
                Intrinsics.checkNotNullParameter(abstractClientPlayerEntity, "it");
                CallSite callSite2 = callSite;
                try {
                    try {
                        n10 = Intrinsics.areEqual(abstractClientPlayerEntity, Mc.f(l11));
                        if (callSite2 != null) break block5;
                        if (n10 != 0) {
                        }
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = afterEntitySpawn.getEntity().getId();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            T = n10;
        }
        return Unit.INSTANCE;
    }

    private static final void g(Function1 function1, Object object) {
        function1.invoke(object);
    }

    private static final Unit Z(Rotation qq2) {
        long l10;
        long l11 = l10 = b ^ 0x371FAC906741L;
        long l12 = l11 ^ 0x63639E4DC303L;
        long l13 = l11 ^ 0x737EE717F1C1L;
        EntityUtil17.y(Hand.MAIN_HAND, l13, qq2.M(), qq2.C());
        VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), l12);
        return Unit.INSTANCE;
    }

    private static final Unit K(Rotation qq2) {
        long l10;
        long l11 = l10 = b ^ 0x465FAAC5A35EL;
        long l12 = l11 ^ 0x3BF169ECA5F7L;
        long l13 = l11 ^ 0x4A88E3F421CBL;
        Item item = Items.ENDER_PEARL;
        long cfr_ignored_0 = 0x2AE70178B461AF23L ^ l10;
        Intrinsics.checkNotNullExpressionValue(item, "ENDER_PEARL");
        ItemUtil.I.Z(item, N.u(l13), () -> PearlChaser.Z(qq2), l12);
        return Unit.INSTANCE;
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
                            PearlChaser.b = KeyCombiner.a(-313090713709974914L, 8989237802051835496L, MethodHandles.lookup().lookupClass()).a(98409482576857L);
                            EnumHolder135 = var25 = PearlChaser.b ^ 17980976562484L;
                            var27Fixall = EnumHolder135 ^ 71357416759729L;
                            Proxy = EnumHolder135 ^ 56496047635318L;
                            var29_2 = (int)(Proxy >>> 48);
                            var30_3 = (int)(Proxy << 16 >>> 48);
                            var31_4 = (int)(Proxy << 32 >>> 32);
                            var32_5 = EnumHolder135 ^ 126258223359554L;
                            PearlChaser.e = new HashMap<K, V>(13);
                            var16_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            ShaderManager = SecretKeyFactory.getInstance("DES");
                            Internal36 = new byte[8];
                            ReflectionUtil156 = Internal36;
                            Internal36[0] = (byte)(var25 >>> 56);
                            for (var17_7 = 1; var17_7 < 8; ++var17_7) {
                                ReflectionUtil156 = ReflectionUtil156;
                                ReflectionUtil156[var17_7] = (byte)(var25 << var17_7 * 8 >>> 56);
                            }
                            var16_6.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                            var23_8 = new String[24];
                            var21_9 = 0;
                            var20_10 = "\u00dc\u00c9\u0087\u0000\u009f\u009dp{5\u0013;\u00b6\u008d\u001f\u00a22\u00cd\u00f0\u00cc\u00a1\u00d5`X\u00e5\u00de\u0003\u00bc\u00ed\u009c\u00c0\u00bb\u00bc\u00f7\u009a\r\u0091\u0082\u0098\u00a0\u00f4\u00c5\u0010\u00e6\u00d4\u00b2\u000f\u00bc\u00f3a_\u000eu\\\f\u000eT\u00dd\u00dc\u00d528\u00f2\u0001\u00efv\u009cy\u00fe\u009f\u00d2\u00ef\u0094K\u00dbP\b\u00dd\u00cb\f\u0081\u00f7@\u0099\b>\u00c3wJ\u00a4\u00e9\u00e3\u00d7Q:G\u00e3\u008c\u00be\u0093\u00aa\u0016\u00bf\u000fCmF\u00cf\u00d1\\ \u00d1*\u00b5%d\u0005\u00c6{\u00b7\u000f\u00ca\u00cf\u00b6>\u00f5\u009c\u00f9\u00b0(\u00db*\u00c2-<\OBFSTR)\u00a8 \u0001n\u00a5s\u0010\u00b8H\u0088\u00ea\u00b1\u00b3\u001c\u00fa\u0018<[i\u00e9>8Z\u001d\u00d5qjC\u00c6\u00bb\u0083\u00e2 \u00d4\u009c\u00c2\u00dbb\u00c9^\u00cf\u00fe\u0081\u0090Z\u00c6\f\u0090L,\u0013\u00d5\u00a9K\u00c2\u0001\u009dy\u00ea\u00f0\u00fe\u0007\u0089\u00be\r\u0018\u0015dP\u00ed=\u00ed\u009d<:\u00b2(\u00c6\u0087\u00ce{\u00f1m\u0090a\u008bHU\r\u00f3(h\u0014\f\u00aa\u00bf \u0097\u001eO\u00c3\u00e3Q\u0086\u0015\u00f2\u0097\u009c\fP\u00ec4\u00dfvcHq\u00a1\u00fc\u00f5\u00ce\u00b4\u0096=\u000b\u00d6\u00ea\u001a\u00b1}\u00e5\u0080 8\u00d0j\u00c6\u00e8\u0086\u009a\u00deC\u0091SAY\u0014\u008a\u0015\u00d3\u0092@\u00a0|\u00ca\u00f21_\u00a2.\f\u00c4\u00bc\u00ce\u00b1\u00d0kf;\u00e9\u00b1\u0084\u0097N\u00b4\u001a\u0011\u00f2ix\u0011\u0087\u00e8\u00d4u\n\u00a2\u00a4FHA\u0084E\u009ciL\bX\u0094\u0096w\t\u00f8\u00ac\u00ba\u00c1\u0007\u00f6I\u0017\u0088\u0097\u009c\u00d5!\u00b6p\u000f\u00e6\u00f5m\u00ff\u00b3<H\u001d\u001aG\u00f7\u00b1[k;\u00bfr\u0094\u00aa$D\u001aw*0)>\u00c1\u00f2\u00f3(4\u0099\u00b9\u00d19W\\\u008a\u00a6\u00c4w\u0010\u009f\u00c2,/\f\u00da\u00d8?Y\u0001\u0095\u00b2:jH\u00f5\u0018\u00c6w\u009f\b)W9\u00b6\u0097\u0087\u00b6\u0001\u009eM*\u0011\\\u00d7W}\u00f5\u008f\u0015\u001d(\u00a7g\u008c\u00e1\u00e3cY\u00df\u001cSC\u0091\u00aev\u0005\u00fe\u00f2 3\u0081r^\u00d4\u00c9\u00c1\t\u00ec,\u00aed\u009a\u000fk\u000f/\u00bf\u00f1\t\u009e` \n\u008c\u00a0?\u009b\u009c\u00c09\u00aa\u00b0%\u0087fL8\u0085\u008b\u00ed!9\u00ce\u00ca\u00e4\u00c1\u008e\u001d\u00dc]\u0005\u00c7w\u000e(h\u00b5\u0004E/\f\u00de\u00dfL7\u00bf\u00fa\u00d2&\u009b6\u00c2\u00ea\u001c\u00bd\u008fo\u000b\u0096\u00b5\u00c5\u0005E\u008fLET\u00ed\u00b3\u00f4\u00aa\u0001[\u0089W )\u00e1\u0014\u00a5F\u0013\u00e3\u00ef\u0013\u00dc\u00e0P\u0093\u00f8Z\u009d\u0094\u00d4\u001f\u0000\u0089\u00f1\u00d1\u0007\u00978\u00ed\u00bd\u008ex\u000f\u0005 \n\u00f9ootG\u0012x\u0002\u00f0\u00fe\u0015\"\u0014.\u008b\u00e9Rw\u0001(\u00dc\u0011\u0014~PDxom!+0\u009c\u00fbY@\u0001\u009d\u0083zL6\u00a9K\u00bee\u00b9j\u00d9\u00ca\u00c8\u0094\u00d6\f(\u0011\u00b4\u0096\u008dp\u0006\t\u0011v\u00a42\u00a2\n\u008eVR\f\u0018\u00be\u0001M\u00bc\u00e2y/\u0018e\u008d\u00c0\u0016\u00ebT|;\u00d9\u008c]\u0089\u00c0\u0001\u00a9\u0005\u008c\\\u00b3q\u00e4\u001d\u00b2\r\u0010@*\u00e9\u00e8\u00df\u00b1Q\u00df\u00ba\u00c2\u001d\u00cdV\u00a0z&\u0018\u009eb\u0083\u00a2X^\u0005\u00d5\u00c2;\u00fb\u00b3\u00be\u00daT2\u00f6)LpZ\u00889\u0084 f\u00b93\u00ccu\u0097m\u00a7\u00d7\u00ef\u0091 \tI+\u0018m\u00ec\n\u00ca\u00fe\u0088\u00016\u00aa\u00e0\u00a6\u000e#\u00ab\u0010l \u00c5\u0095pq\u00af~D\u00820S\u0002d\u00c4\u00ad\u00df\u00c5\u00faLC\u00e8\u0089$e\u00a6g\u00ee\u00d8\u0017Ex\u00ff\u00f3 R\u00f2\u001a+WP\u00aa\u00c5\u00e2\u00d6\u0094\u00fc\u0019M\u0010\u00de\u00ec\u00afB\u009e\u00de\n\u00ab\u00e9\u00d1\u00f5'\u0014P.\u0000\u00e9\u0010\u0083\u00a9\u00c0)\u0002\u0001\u00ef\u00ac\u00a10&d\u0085/\u001d\u0097 y\u0016\u00d3$J\u00a4\u00e1\u0080\u00fb\u00d0\u00de\u00e9o\u00d4W\u00e0\u00c1\u00d9\u00ff\u008dC\u00cf\u00dc5\u0085\r\u0098\u00f3\u00f0\u00d3\u00a1L";
                            var22_11 = "\u00dc\u00c9\u0087\u0000\u009f\u009dp{5\u0013;\u00b6\u008d\u001f\u00a22\u00cd\u00f0\u00cc\u00a1\u00d5`X\u00e5\u00de\u0003\u00bc\u00ed\u009c\u00c0\u00bb\u00bc\u00f7\u009a\r\u0091\u0082\u0098\u00a0\u00f4\u00c5\u0010\u00e6\u00d4\u00b2\u000f\u00bc\u00f3a_\u000eu\\\f\u000eT\u00dd\u00dc\u00d528\u00f2\u0001\u00efv\u009cy\u00fe\u009f\u00d2\u00ef\u0094K\u00dbP\b\u00dd\u00cb\f\u0081\u00f7@\u0099\b>\u00c3wJ\u00a4\u00e9\u00e3\u00d7Q:G\u00e3\u008c\u00be\u0093\u00aa\u0016\u00bf\u000fCmF\u00cf\u00d1\\ \u00d1*\u00b5%d\u0005\u00c6{\u00b7\u000f\u00ca\u00cf\u00b6>\u00f5\u009c\u00f9\u00b0(\u00db*\u00c2-<\OBFSTR)\u00a8 \u0001n\u00a5s\u0010\u00b8H\u0088\u00ea\u00b1\u00b3\u001c\u00fa\u0018<[i\u00e9>8Z\u001d\u00d5qjC\u00c6\u00bb\u0083\u00e2 \u00d4\u009c\u00c2\u00dbb\u00c9^\u00cf\u00fe\u0081\u0090Z\u00c6\f\u0090L,\u0013\u00d5\u00a9K\u00c2\u0001\u009dy\u00ea\u00f0\u00fe\u0007\u0089\u00be\r\u0018\u0015dP\u00ed=\u00ed\u009d<:\u00b2(\u00c6\u0087\u00ce{\u00f1m\u0090a\u008bHU\r\u00f3(h\u0014\f\u00aa\u00bf \u0097\u001eO\u00c3\u00e3Q\u0086\u0015\u00f2\u0097\u009c\fP\u00ec4\u00dfvcHq\u00a1\u00fc\u00f5\u00ce\u00b4\u0096=\u000b\u00d6\u00ea\u001a\u00b1}\u00e5\u0080 8\u00d0j\u00c6\u00e8\u0086\u009a\u00deC\u0091SAY\u0014\u008a\u0015\u00d3\u0092@\u00a0|\u00ca\u00f21_\u00a2.\f\u00c4\u00bc\u00ce\u00b1\u00d0kf;\u00e9\u00b1\u0084\u0097N\u00b4\u001a\u0011\u00f2ix\u0011\u0087\u00e8\u00d4u\n\u00a2\u00a4FHA\u0084E\u009ciL\bX\u0094\u0096w\t\u00f8\u00ac\u00ba\u00c1\u0007\u00f6I\u0017\u0088\u0097\u009c\u00d5!\u00b6p\u000f\u00e6\u00f5m\u00ff\u00b3<H\u001d\u001aG\u00f7\u00b1[k;\u00bfr\u0094\u00aa$D\u001aw*0)>\u00c1\u00f2\u00f3(4\u0099\u00b9\u00d19W\\\u008a\u00a6\u00c4w\u0010\u009f\u00c2,/\f\u00da\u00d8?Y\u0001\u0095\u00b2:jH\u00f5\u0018\u00c6w\u009f\b)W9\u00b6\u0097\u0087\u00b6\u0001\u009eM*\u0011\\\u00d7W}\u00f5\u008f\u0015\u001d(\u00a7g\u008c\u00e1\u00e3cY\u00df\u001cSC\u0091\u00aev\u0005\u00fe\u00f2 3\u0081r^\u00d4\u00c9\u00c1\t\u00ec,\u00aed\u009a\u000fk\u000f/\u00bf\u00f1\t\u009e` \n\u008c\u00a0?\u009b\u009c\u00c09\u00aa\u00b0%\u0087fL8\u0085\u008b\u00ed!9\u00ce\u00ca\u00e4\u00c1\u008e\u001d\u00dc]\u0005\u00c7w\u000e(h\u00b5\u0004E/\f\u00de\u00dfL7\u00bf\u00fa\u00d2&\u009b6\u00c2\u00ea\u001c\u00bd\u008fo\u000b\u0096\u00b5\u00c5\u0005E\u008fLET\u00ed\u00b3\u00f4\u00aa\u0001[\u0089W )\u00e1\u0014\u00a5F\u0013\u00e3\u00ef\u0013\u00dc\u00e0P\u0093\u00f8Z\u009d\u0094\u00d4\u001f\u0000\u0089\u00f1\u00d1\u0007\u00978\u00ed\u00bd\u008ex\u000f\u0005 \n\u00f9ootG\u0012x\u0002\u00f0\u00fe\u0015\"\u0014.\u008b\u00e9Rw\u0001(\u00dc\u0011\u0014~PDxom!+0\u009c\u00fbY@\u0001\u009d\u0083zL6\u00a9K\u00bee\u00b9j\u00d9\u00ca\u00c8\u0094\u00d6\f(\u0011\u00b4\u0096\u008dp\u0006\t\u0011v\u00a42\u00a2\n\u008eVR\f\u0018\u00be\u0001M\u00bc\u00e2y/\u0018e\u008d\u00c0\u0016\u00ebT|;\u00d9\u008c]\u0089\u00c0\u0001\u00a9\u0005\u008c\\\u00b3q\u00e4\u001d\u00b2\r\u0010@*\u00e9\u00e8\u00df\u00b1Q\u00df\u00ba\u00c2\u001d\u00cdV\u00a0z&\u0018\u009eb\u0083\u00a2X^\u0005\u00d5\u00c2;\u00fb\u00b3\u00be\u00daT2\u00f6)LpZ\u00889\u0084 f\u00b93\u00ccu\u0097m\u00a7\u00d7\u00ef\u0091 \tI+\u0018m\u00ec\n\u00ca\u00fe\u0088\u00016\u00aa\u00e0\u00a6\u000e#\u00ab\u0010l \u00c5\u0095pq\u00af~D\u00820S\u0002d\u00c4\u00ad\u00df\u00c5\u00faLC\u00e8\u0089$e\u00a6g\u00ee\u00d8\u0017Ex\u00ff\u00f3 R\u00f2\u001a+WP\u00aa\u00c5\u00e2\u00d6\u0094\u00fc\u0019M\u0010\u00de\u00ec\u00afB\u009e\u00de\n\u00ab\u00e9\u00d1\u00f5'\u0014P.\u0000\u00e9\u0010\u0083\u00a9\u00c0)\u0002\u0001\u00ef\u00ac\u00a10&d\u0085/\u001d\u0097 y\u0016\u00d3$J\u00a4\u00e1\u0080\u00fb\u00d0\u00de\u00e9o\u00d4W\u00e0\u00c1\u00d9\u00ff\u008dC\u00cf\u00dc5\u0085\r\u0098\u00f3\u00f0\u00d3\u00a1L".length();
                            var19_12 = 128;
                            var18_13 = -1;
lbl28:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder136 = ++var18_13;
                                EnumHolder137 = var20_10.substring(EnumHolder136, EnumHolder136 + var19_12);
                                ReflectionUtil157 = -1;
                                break block20;
                                break;
                            }
lbl33:
                            // 1 sources

                            while (true) {
                                var23_8[var21_9++] = PearlChaser.b(var24_14).intern();
                                if ((var18_13 += var19_12) < var22_11) {
                                    var19_12 = var20_10.charAt(var18_13);
                                    ** continue;
                                }
                                var20_10 = "\u00a3\u009a\r-\u0088\u0091r\u00a2\u00e7)\u00d8B7\u00b8\u00cc\"\u000e\u0019)\f\u001c\u00855H\u0007\u00c1\u0006\u00e6C\u00e3\u00c0z0.\u00c7J\u00d93c\u00a43\u00d8\u00c3-;\u0019j\u00ae*\u00a4\u00f8\u0002\u0007\u009c\u0011\u00a7\u009d\u00ba\u00ffv`\u0085\u00c8{\u00beu\b\u00f9\u00ff\u00ff\u00b5\u0007\u00af#<U\u00ca~\u00e0{\u00a4";
                                var22_11 = "\u00a3\u009a\r-\u0088\u0091r\u00a2\u00e7)\u00d8B7\u00b8\u00cc\"\u000e\u0019)\f\u001c\u00855H\u0007\u00c1\u0006\u00e6C\u00e3\u00c0z0.\u00c7J\u00d93c\u00a43\u00d8\u00c3-;\u0019j\u00ae*\u00a4\u00f8\u0002\u0007\u009c\u0011\u00a7\u009d\u00ba\u00ffv`\u0085\u00c8{\u00beu\b\u00f9\u00ff\u00ff\u00b5\u0007\u00af#<U\u00ca~\u00e0{\u00a4".length();
                                var19_12 = 32;
                                var18_13 = -1;
lbl42:
                                // WatermarkWidget sources

                                while (true) {
                                    RenderUtil08 = ++var18_13;
                                    EnumHolder137 = var20_10.substring(RenderUtil08, RenderUtil08 + var19_12);
                                    ReflectionUtil157 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl47:
                            // 1 sources

                            while (true) {
                                var23_8[var21_9++] = PearlChaser.b(var24_14).intern();
                                if ((var18_13 += var19_12) < var22_11) {
                                    var19_12 = var20_10.charAt(var18_13);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_14 = var16_6.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                        switch (ReflectionUtil157) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl59:
                            // 1 sources

                            ** continue;
                        }
                    }
                    PearlChaser.c = var23_8;
                    PearlChaser.d = new String[24];
                    PearlChaser.i = new HashMap<K, V>(13);
                    var5_15 = Cipher.getInstance("DES/CBC/NoPadding");
                    ItemUtil10 = SecretKeyFactory.getInstance("DES");
                    v10 = new byte[8];
                    v11 = v10;
                    v10[0] = (byte)(var25 >>> 56);
                    for (var6_16 = 1; var6_16 < 8; ++var6_16) {
                        v11 = v11;
                        v11[var6_16] = (byte)(var25 << var6_16 * 8 >>> 56);
                    }
                    var5_15.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                    var11_17 = new long[8];
                    var8_18 = 0;
                    var9_19 = "\u0089#\u00ee+\u00e3\u00ec\u0094\u0088\u0004\u0082\u00b0:QV\u00df\u00c5\u00fds\u00ac&\u0098\u00c8\u00ec\u0099\u00ae\u00d7\u008b\u001d\u00be\u00e8\u00f7ka\u00a08\u00f8$\u00c2J\u00e8\u00c1'\u00f9\u00d0\u00acx$;";
                    var10_20 = "\u0089#\u00ee+\u00e3\u00ec\u0094\u0088\u0004\u0082\u00b0:QV\u00df\u00c5\u00fds\u00ac&\u0098\u00c8\u00ec\u0099\u00ae\u00d7\u008b\u001d\u00be\u00e8\u00f7ka\u00a08\u00f8$\u00c2J\u00e8\u00c1'\u00f9\u00d0\u00acx$;".length();
                    var7_21 = 0;
                    while (true) {
                        var12_22 = var9_19.substring(var7_21, var7_21 += 8).getBytes("ISO-8859-1");
                        v12 = var11_17;
                        v13 = var8_18++;
                        v14 = ((long)var12_22[0] & 255L) << 56 | ((long)var12_22[1] & 255L) << 48 | ((long)var12_22[WatermarkWidget] & 255L) << 40 | ((long)var12_22[3] & 255L) << 32 | ((long)var12_22[4] & 255L) << 24 | ((long)var12_22[5] & 255L) << 16 | ((long)var12_22[6] & 255L) << 8 | (long)var12_22[7] & 255L;
                        v15 = -1;
                        break block22;
                        break;
                    }
lbl86:
                    // 1 sources

                    while (true) {
                        v12[v13] = v16;
                        if (var7_21 < var10_20) ** continue;
                        var9_19 = "\u0090\u0004\u0003\u00c8\u00f9I5*\u009c(\u00be\u00e0\u0019\u00f1_b";
                        var10_20 = "\u0090\u0004\u0003\u00c8\u00f9I5*\u009c(\u00be\u00e0\u0019\u00f1_b".length();
                        var7_21 = 0;
                        while (true) {
                            var12_22 = var9_19.substring(var7_21, var7_21 += 8).getBytes("ISO-8859-1");
                            v12 = var11_17;
                            v13 = var8_18++;
                            v14 = ((long)var12_22[0] & 255L) << 56 | ((long)var12_22[1] & 255L) << 48 | ((long)var12_22[WatermarkWidget] & 255L) << 40 | ((long)var12_22[3] & 255L) << 32 | ((long)var12_22[4] & 255L) << 24 | ((long)var12_22[5] & 255L) << 16 | ((long)var12_22[6] & 255L) << 8 | (long)var12_22[7] & 255L;
                            v15 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl99:
                    // 1 sources

                    while (true) {
                        v12[v13] = v16;
                        if (var7_21 < var10_20) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_23 = v14;
                var15_24 = var5_15.doFinal(new byte[]{(byte)(var13_23 >>> 56), (byte)(var13_23 >>> 48), (byte)(var13_23 >>> 40), (byte)(var13_23 >>> 32), (byte)(var13_23 >>> 24), (byte)(var13_23 >>> 16), (byte)(var13_23 >>> 8), (byte)var13_23});
                v16 = ((long)var15_24[0] & 255L) << 56 | ((long)var15_24[1] & 255L) << 48 | ((long)var15_24[WatermarkWidget] & 255L) << 40 | ((long)var15_24[3] & 255L) << 32 | ((long)var15_24[4] & 255L) << 24 | ((long)var15_24[5] & 255L) << 16 | ((long)var15_24[6] & 255L) << 8 | (long)var15_24[7] & 255L;
                switch (v15) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl112:
                    // 1 sources

                    ** continue;
                }
            }
            PearlChaser.f = var11_17;
            PearlChaser.g = new Integer[8];
            var0_25 = Cipher.getInstance("DES/CBC/NoPadding");
            v17 = SecretKeyFactory.getInstance("DES");
            v18 = new byte[8];
            v19 = v18;
            v18[0] = (byte)(var25 >>> 56);
            for (var1_26 = 1; var1_26 < 8; ++var1_26) {
                v19 = v19;
                v19[var1_26] = (byte)(var25 << var1_26 * 8 >>> 56);
            }
            break block24;
lbl126:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_25.init(WatermarkWidget, (Key)v17.generateSecret(new DESKeySpec(v19)), new IvParameterSpec(new byte[8]));
        var2_27 = -5077326393560261821L;
        var4_28 = var0_25.doFinal(new byte[]{(byte)(var2_27 >>> 56), (byte)(var2_27 >>> 48), (byte)(var2_27 >>> 40), (byte)(var2_27 >>> 32), (byte)(var2_27 >>> 24), (byte)(var2_27 >>> 16), (byte)(var2_27 >>> 8), (byte)var2_27});
        ** while (true)
        PearlChaser.k = ((long)var4_28[0] & 255L) << 56 | ((long)var4_28[1] & 255L) << 48 | ((long)var4_28[WatermarkWidget] & 255L) << 40 | ((long)var4_28[3] & 255L) << 32 | ((long)var4_28[4] & 255L) << 24 | ((long)var4_28[5] & 255L) << 16 | ((long)var4_28[6] & 255L) << 8 | (long)var4_28[7] & 255L;
        var34_29 = new KProperty[WatermarkWidget];
        4479684208500601650L ^ var25;
        7682172836564399406L ^ var25;
        var34_29[0] = Reflection.property1(new PropertyReference1Impl(PearlChaser.class, "onlyTarget", "getOnlyTarget()Z", 0));
        428779783272754889L ^ var25;
        5227069238852168107L ^ var25;
        var34_29[1] = Reflection.property1(new PropertyReference1Impl(PearlChaser.class, "switch", "getSwitch()Lsu/catlean/EnumHolder134;", 0));
        PearlChaser.u = var34_29;
        PearlChaser.N = new PearlChaser((char)var29_2, (char)var30_3, var31_4);
        1207604301768478858L ^ var25;
        7917993943526313685L ^ var25;
        PearlChaser.U = SettingFactory.R(PearlChaser.N, "only-target", false, null, null, 12, var32_5, null);
        7465996972264077593L ^ var25;
        3512027105518946411L ^ var25;
        PearlChaser.I = SettingFactory.M((ModuleApi)PearlChaser.N, "switch", EnumHolder134.SILENT_FULL, null, null, 12, null, var27Fixall);
        PearlChaser.S = new ReflectionUtil84();
        PearlChaser.m = new HashMap<K, V>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x693A;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PearlChaser", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            PearlChaser.d[n11] = PearlChaser.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = PearlChaser.a(n10, l10);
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
            throw new RuntimeException("su/catlean/PearlChaser" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2E08;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/PearlChaser", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            PearlChaser.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = PearlChaser.b(n10, l10);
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
            throw new RuntimeException("su/catlean/PearlChaser" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PearlChaser.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PearlChaser.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

