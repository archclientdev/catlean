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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.Blocks;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.LeverBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.CrystalDamageCalc;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EntityUtil03;
import su.catlean.ReflectionUtil31;
import su.catlean.ReflectionUtil58;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder58;
import su.catlean.ReflectionUtil69;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.WorldUtil04;
import su.catlean.EnumHolder86;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn24;
import su.catlean.LambdaFn25;
import su.catlean.Mc;
import su.catlean.EnumHolder120;
import su.catlean.EnumHolder122;
import su.catlean.WorldUtil08;
import su.catlean.EnumHolder135;
import su.catlean.EntityUtil28;
import su.catlean.BoxShrinker;
import su.catlean.IClientService;

public final class InteractUtil
implements IClientService {
    @NotNull
    public static final InteractUtil j;
    @NotNull
    private static final Map b;
    @NotNull
    private static final Map G;
    @NotNull
    private static Vec3d L;
    private static int w;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map h;

    private InteractUtil() {
    }

    @NotNull
    public final Map w() {
        return G;
    }

    @Flow(priority=10)
    public final void A(@NotNull PlayerUpdateEvent e10) {
        block8: {
            long l10;
            long l11 = l10 = a ^ 0x91A604432AEL;
            long l12 = l11 ^ 0x5D52767BAC26L;
            long l13 = l11 ^ 0x74FFAB78CBE2L;
            Intrinsics.checkNotNullParameter(e10, "e");
            Map map = new HashMap(G);
            boolean bl2 = false;
            int n10 = 37;
            Iterator iterator2 = map.entrySet().iterator();
            while (iterator2.hasNext()) {
                block9: {
                    Map.Entry entry;
                    Map.Entry entry2 = entry = iterator2.next();
                    boolean bl3 = false;
                    BlockPos blockPos = (BlockPos)entry2.getKey();
                    long l14 = ((Number)entry2.getValue()).longValue();
                    try {
                        try {
                            try {
                                if (n10 == 0) break block8;
                                if (n10 == 0) break block9;
                            }
                            catch (NoSuchElementException noSuchElementException) {
                                throw new NoSuchElementException();
                            }
                            if ((float)(System.currentTimeMillis() - l14) > (float)EntityUtil28.h(EntityUtil28.o, null, 1, l13, null) * WatermarkWidget.0f) {
                            }
                            break block9;
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                        G.remove(blockPos);
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                }
                if (n10 != 0) continue;
                break;
            }
            Vec3d vec3d = Mc.f(l12).getEyePos();
            long cfr_ignored_0 = 0x1BCE8E56A36CE1D2L ^ l10;
            Intrinsics.checkNotNullExpressionValue(vec3d, "getEyePosition(...)");
            L = vec3d;
        }
    }

    public final boolean G(long a10, @NotNull Vec3d vec) {
        boolean bl2;
        long l10 = (a10 = a ^ a10) ^ 0x7D6E1DC4973DL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        try {
            Intrinsics.checkNotNullParameter(vec, (String)((Object)InteractUtil.a("b", (int)11067, (long)(0x2E4642686FB7E39FL ^ a10))));
            bl2 = CrystalDamageCalc.S(CrystalDamageCalc.O, n10, L, vec, false, null, false, (short)n11, (int)InteractUtil.b("u", (int)809, (long)(0x1D1829AAE8798433L ^ a10)), n12, null) == null;
        }
        catch (NoSuchElementException noSuchElementException) {
            throw new NoSuchElementException();
        }
        return bl2;
    }

    @NotNull
    public final Vec3d d(long a10, @NotNull Entity entity) {
        Entity entity2;
        block4: {
            block5: {
                long l10 = (a10 = a ^ a10) ^ 0x1872A03E5DE7L;
                CallSite callSite = ReflectionInterop.a("A", (long)6801727037629710122L, (long)a10);
                Intrinsics.checkNotNullParameter(entity, (String)((Object)InteractUtil.a("b", (int)16757, (long)(0x6BA5BF85B9382E0EL ^ a10))));
                CallSite callSite2 = callSite;
                try {
                    try {
                        entity2 = entity;
                        if (callSite2 == false) break block4;
                        if (!Intrinsics.areEqual(entity2, Mc.f(l10))) break block5;
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                    return L;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
            }
            entity2 = entity;
        }
        Vec3d vec3d = entity2.getEyePos();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)InteractUtil.a("b", (int)4207, (long)(0x11F4930D7855FF1BL ^ a10))));
        return vec3d;
    }

    @Nullable
    public final LambdaFn25 p(@NotNull BlockPos bp2, int slot, @NotNull EnumHolder122 interact, @NotNull EnumHolder86 mode, @NotNull EnumHolder135 ignore, float range, long a10, float wallRange, int priority, @NotNull EnumHolder58 gt2, @NotNull List calcGhost, boolean grim) {
        LambdaFn25 rx2;
        BlockHitResult blockHitResult;
        long l10;
        int n10;
        int n11;
        int n12;
        int n13;
        long l11;
        block7: {
            block6: {
                long l12 = a10 = a ^ a10;
                l11 = l12 ^ 0x273EF5069D02L;
                long l13 = l12 ^ 0x8032F5A47D7L;
                n13 = (int)(l13 >>> 32);
                n12 = (int)(l13 << 32 >>> 40);
                n11 = (int)(l13 << 56 >>> 56);
                long l14 = l12 ^ 0x3E25D6DF2327L;
                long l15 = l12 ^ 0x74683C88B94BL;
                n10 = (int)(l15 >>> 56);
                l10 = l15 << 8 >>> 8;
                Intrinsics.checkNotNullParameter(bp2, (String)((Object)InteractUtil.a("b", (int)2057, (long)(0x345BF82382B412FBL ^ a10))));
                Intrinsics.checkNotNullParameter((Object)interact, (String)((Object)InteractUtil.a("b", (int)28018, (long)(0x228E676A34E1F7BCL ^ a10))));
                CallSite callSite = ReflectionInterop.a("A", (long)-6068160884220343673L, (long)a10);
                Intrinsics.checkNotNullParameter((Object)mode, (String)((Object)InteractUtil.a("b", (int)2952, (long)(0x6CFC9135DDE21145L ^ a10))));
                CallSite callSite2 = callSite;
                try {
                    try {
                        Intrinsics.checkNotNullParameter((Object)ignore, (String)((Object)InteractUtil.a("b", (int)19130, (long)(0x68AB24EC6BDBD04AL ^ a10))));
                        Intrinsics.checkNotNullParameter((Object)gt2, (String)((Object)InteractUtil.a("b", (int)12651, (long)(0x3C95C8ADCBCDAB89L ^ a10))));
                        Intrinsics.checkNotNullParameter(calcGhost, (String)((Object)InteractUtil.a("b", (int)28646, (long)(0x169FE2A210EE7505L ^ a10))));
                        if (callSite2 == false) break block6;
                        blockHitResult = this.l(bp2, slot, interact, ignore, l14, range, wallRange, calcGhost);
                        if (blockHitResult != null) break block7;
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
            }
            return null;
        }
        BlockHitResult blockHitResult2 = blockHitResult;
        Function0<Unit> function0 = () -> InteractUtil.G(slot, gt2, blockHitResult2, mode, bp2);
        if (interact == EnumHolder122.GRIM) {
            Vec3d vec3d = blockHitResult2.getPos();
            Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)InteractUtil.a("b", (int)2618, (long)(0x745AF229502990EFL ^ a10))));
            Vec3d vec3d2 = vec3d;
            rx2 = new LambdaFn24(n13, Rotation.g.Q((byte)n10, l10, vec3d2).g(grim), priority, function0, n12, (byte)n11);
        } else {
            Vec3d vec3d = blockHitResult2.getPos();
            Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)InteractUtil.a("b", (int)2618, (long)(0x745AF229502990EFL ^ a10))));
            Vec3d vec3d3 = vec3d;
            LambdaFn25 rx3 = new LambdaFn25(l11, Rotation.g.Q((byte)n10, l10, vec3d3).g(grim), priority, function0);
            rx2 = rx3;
        }
        return rx2;
    }

    /*
     * WARNING - void declaration
     */
    public static LambdaFn25 o(InteractUtil ml2, BlockPos blockPos, int n10, EnumHolder122 st2, int n11, EnumHolder86 m72, EnumHolder135 v02, float f10, float f11, int n12, EnumHolder58 gt2, List list, boolean bl2, int n13, byte by2, int n14, Object object) {
        boolean bl3;
        long l10;
        block7: {
            boolean bl4;
            block6: {
                CallSite callSite;
                block4: {
                    void var13_14;
                    long l11;
                    block5: {
                        void var15_16;
                        void var14_15;
                        l11 = ((long)n11 << 32 | (long)var14_15 << 56 >>> 32 | (long)var15_16 << 40 >>> 40) ^ a;
                        l10 = l11 ^ 0x3BF813858E01L;
                        callSite = ReflectionInterop.a("A", (long)-5068633190836729204L, (long)l11);
                        try {
                            bl4 = var13_14 & InteractUtil.b("u", (int)27785, (long)(0x636443FC457AB7CL ^ l11));
                            if (callSite != false) break block4;
                            if (!bl4) break block5;
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                        list = new ArrayList();
                    }
                    bl4 = var13_14 & InteractUtil.b("u", (int)20654, (long)(0x41C24D92B167975EL ^ l11));
                }
                try {
                    if (callSite != false) break block6;
                    if (!bl4) break block7;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
                bl4 = false;
            }
            bl3 = bl4;
        }
        return ml2.p(blockPos, n10, st2, m72, v02, f10, l10, f11, n12, gt2, list, bl3);
    }

    public final boolean T(int a10, @NotNull BlockPos bp2, @NotNull EnumHolder122 interact, @NotNull EnumHolder135 ignore, float range, int a11, float wallRange) {
        boolean bl2;
        int n10;
        int n11;
        int n12;
        long l10;
        block5: {
            boolean bl3;
            block4: {
                l10 = ((long)a10 << 32 | (long)a11 << 32 >>> 32) ^ a;
                long l11 = l10 ^ 0xDA4673896A9L;
                n12 = (int)(l11 >>> 56);
                n11 = (int)(l11 << 8 >>> 32);
                n10 = (int)(l11 << 40 >>> 40);
                Intrinsics.checkNotNullParameter(bp2, (String)((Object)InteractUtil.a("b", (int)2057, (long)(0x345BD7C76A06F766L ^ l10))));
                Intrinsics.checkNotNullParameter((Object)interact, (String)((Object)InteractUtil.a("b", (int)28018, (long)(0x228E488EDC531221L ^ l10))));
                CallSite callSite = ReflectionInterop.a("A", (long)5671907129366347154L, (long)l10);
                Intrinsics.checkNotNullParameter((Object)ignore, (String)((Object)InteractUtil.a("b", (int)19130, (long)(0x68AB0B08836935D7L ^ l10))));
                CallSite callSite2 = callSite;
                try {
                    bl3 = G.containsKey(bp2);
                    if (callSite2 != false) break block4;
                    if (!bl3) break block5;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
                bl3 = false;
            }
            return bl3;
        }
        try {
            bl2 = InteractUtil.e(this, (byte)n12, bp2, -1, interact, ignore, range, wallRange, n11, n10, null, (int)InteractUtil.b("u", (int)16877, (long)(0x15DBAAE3361B7102L ^ l10)), null) != null;
        }
        catch (NoSuchElementException noSuchElementException) {
            throw new NoSuchElementException();
        }
        return bl2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void L(long a10, @NotNull SequencedPacketCreator packetCreator) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x2B5D99DF89E4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x4B464B5ACC51L;
        Intrinsics.checkNotNullParameter(packetCreator, (String)((Object)InteractUtil.a("b", (int)26855, (long)(0x45B43B7C5E7D1617L ^ a10))));
        AutoCloseable autoCloseable = (AutoCloseable)Mc.i((char)n10, n11, (short)n12).getPendingUpdateManager().incrementSequence();
        Throwable throwable = null;
        try {
            Object object = (PendingUpdateManager)autoCloseable;
            boolean bl2 = false;
            Mc.f((long)l12).networkHandler.sendPacket(packetCreator.predict(object.getSequence()));
            object = Unit.INSTANCE;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            AutoCloseableKt.closeFinally(autoCloseable, throwable);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    public final BlockHitResult l(@NotNull BlockPos EnumHolder17, int slot, @NotNull EnumHolder122 interact, @NotNull EnumHolder135 ignore, long a, float range, float wallRange, @NotNull List calcGhost) {
        block119: {
            block117: {
                block118: {
                    block115: {
                        block116: {
                            block113: {
                                block112: {
                                    block114: {
                                        block111: {
                                            block104: {
                                                block105: {
                                                    block110: {
                                                        block98: {
                                                            block99: {
                                                                block96: {
                                                                    block97: {
                                                                        block103: {
                                                                            EnumHolder135 = a = InteractUtil.a ^ a;
                                                                            var10_9 = EnumHolder135 ^ 35721834727973L;
                                                                            Proxy = EnumHolder135 ^ 134947367768666L;
                                                                            var12_10 = (int)(Proxy >>> 48);
                                                                            var13_11 = (int)(Proxy << 16 >>> 32);
                                                                            var14_12 = (int)(Proxy << 48 >>> 48);
                                                                            var15_13 = EnumHolder135 ^ 29275359942639L;
                                                                            var17_14 = EnumHolder135 ^ 125808199690546L;
                                                                            var19_15 = EnumHolder135 ^ 12119482061577L;
                                                                            var21_16 = EnumHolder135 ^ 104393232350812L;
                                                                            var23_17 = EnumHolder135 ^ 103487306949246L;
                                                                            var25_18 = EnumHolder135 ^ 37668534316486L;
                                                                            var27_19 = EnumHolder135 ^ 43166567356042L;
                                                                            ShaderManager = ReflectionInterop.a("A", (long)1481294133283170218L, (long)a);
                                                                            Intrinsics.checkNotNullParameter(EnumHolder17, (String)InteractUtil.a("b", (int)2057, (long)(3772859349338336606L ^ a)));
                                                                            var34_20 = ShaderManager;
                                                                            try {
                                                                                Intrinsics.checkNotNullParameter((Object)interact, (String)InteractUtil.a("b", (int)3381, (long)(2666481358609328219L ^ a)));
                                                                                Intrinsics.checkNotNullParameter((Object)ignore, (String)InteractUtil.a("b", (int)16231, (long)(1689865550604540471L ^ a)));
                                                                                Intrinsics.checkNotNullParameter(calcGhost, (String)InteractUtil.a("b", (int)28646, (long)(1630295468024580768L ^ a)));
                                                                                if (WorldUtil04.s.p(var21_16, EnumHolder17)) {
                                                                                    return null;
                                                                                }
                                                                            }
                                                                            catch (NoSuchElementException Internal36) {
                                                                                throw new NoSuchElementException();
                                                                            }
                                                                            try {
                                                                                ReflectionUtil156 = Mc.i((char)var12_10, var13_11, (short)var14_12);
                                                                                EnumHolder136 = Entity.class;
                                                                                EnumHolder137 = BoxShrinker.M.Z(var17_14) != false ? new Box(EnumHolder17).expand(-1.0E-12, 0.0, -1.0E-12) : new Box(EnumHolder17);
                                                                            }
                                                                            catch (NoSuchElementException ReflectionUtil157) {
                                                                                throw new NoSuchElementException();
                                                                            }
                                                                            RenderUtil08 = Lists.newArrayList((Iterable)ReflectionUtil156.getNonSpectatingEntities(EnumHolder136, EnumHolder137));
                                                                            Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)InteractUtil.a("b", (int)12603, (long)(7002498379159934074L ^ a)));
                                                                            var35_21 = RenderUtil08;
                                                                            try {
                                                                                ItemUtil10 = ignore;
                                                                                v10 = EnumHolder135.ALL;
                                                                                if (var34_20 != false) break block96;
                                                                                if (ItemUtil10 != v10) break block97;
                                                                            }
                                                                            catch (NoSuchElementException v11) {
                                                                                throw new NoSuchElementException();
                                                                            }
                                                                            var37_22 = var35_21;
                                                                            var38_23 = false;
                                                                            var39_25 = var37_22;
                                                                            var40_26 = new ArrayList<E>();
                                                                            var41_27 = false;
                                                                            var42_29 = var39_25.iterator();
                                                                            while (var42_29.hasNext()) {
                                                                                block102: {
                                                                                    block101: {
                                                                                        block100: {
                                                                                            var43_30 = var42_29.next();
                                                                                            var44_31 = (Entity)var43_30;
                                                                                            var45_32 = false;
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        if (a <= 0L) break block98;
                                                                                                        v12 = var44_31 instanceof ItemEntity;
                                                                                                        if (var34_20 != false) break block99;
                                                                                                        v13 = var34_20;
                                                                                                        if (a > 0L) {
                                                                                                            if (v13 != false) break block100;
                                                                                                        }
                                                                                                        ** GOTO lbl91
                                                                                                    }
                                                                                                    catch (NoSuchElementException v14) {
                                                                                                        throw new NoSuchElementException();
                                                                                                    }
                                                                                                    if (v12) break block101;
                                                                                                }
                                                                                                catch (NoSuchElementException v15) {
                                                                                                    throw new NoSuchElementException();
                                                                                                }
                                                                                                v16 = var44_31 instanceof ExperienceOrbEntity;
                                                                                            }
                                                                                            catch (NoSuchElementException v17) {
                                                                                                throw new NoSuchElementException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            v13 = var34_20;
lbl91:
                                                                                            // WatermarkWidget sources

                                                                                            if (v13 != false) break block102;
                                                                                            if (v16) break block101;
                                                                                        }
                                                                                        catch (NoSuchElementException v18) {
                                                                                            throw new NoSuchElementException();
                                                                                        }
                                                                                        v16 = true;
                                                                                        break block102;
                                                                                    }
                                                                                    v16 = false;
                                                                                }
                                                                                if (!v16) continue;
                                                                                var40_26.add(var43_30);
                                                                                if (var34_20 == false) continue;
                                                                                break;
                                                                            }
                                                                            var36_33 = ((List)var40_26).iterator();
                                                                            try {
                                                                                try {
                                                                                    v19 = var36_33;
                                                                                    v20 = var34_20;
                                                                                    if (a > 0L) {
                                                                                        if (v20 != false) break block103;
                                                                                        if (!v19.hasNext()) break block97;
                                                                                    }
                                                                                    ** GOTO lbl228
                                                                                }
                                                                                catch (NoSuchElementException v21) {
                                                                                    throw new NoSuchElementException();
                                                                                }
                                                                                v22 = var36_33.next();
                                                                                v23 = v22;
                                                                                Intrinsics.checkNotNullExpressionValue(v22, (String)InteractUtil.a("b", (int)31586, (long)(5209253400764538376L ^ a)));
                                                                            }
                                                                            catch (NoSuchElementException v24) {
                                                                                throw new NoSuchElementException();
                                                                            }
                                                                        }
                                                                        var37_22 = (Entity)v23;
                                                                        return null;
                                                                    }
                                                                    ItemUtil10 = ignore;
                                                                    v10 = EnumHolder135.ONLY_CRYSTALS;
                                                                }
                                                                if (ItemUtil10 != v10) break block105;
                                                                var37_22 = var35_21;
                                                                var38_23 = false;
                                                                var39_25 = var37_22;
                                                                var40_26 = new ArrayList<E>();
                                                                v12 = false;
                                                            }
                                                            var41_27 = v12;
                                                        }
                                                        var42_29 = var39_25.iterator();
                                                        block75: while (var42_29.hasNext()) {
                                                            v19 = var42_29.next();
                                                            while (true) {
                                                                block109: {
                                                                    block107: {
                                                                        block108: {
                                                                            block106: {
                                                                                var43_30 = v19;
                                                                                var44_31 = (Entity)var43_30;
                                                                                var45_32 = false;
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            v25 /* !! */  = (char)var34_20;
                                                                                            if (a <= 0L) break block104;
                                                                                            if (v25 /* !! */  != '\u0000') break block105;
                                                                                            v26 = var44_31 instanceof EndCrystalEntity;
                                                                                            v27 = var34_20;
                                                                                            if (a > 0L) {
                                                                                                if (v27 != false) break block106;
                                                                                            }
                                                                                            ** GOTO lbl186
                                                                                        }
                                                                                        catch (NoSuchElementException v28) {
                                                                                            throw new NoSuchElementException();
                                                                                        }
                                                                                        if (v26) break block107;
                                                                                    }
                                                                                    catch (NoSuchElementException v29) {
                                                                                        throw new NoSuchElementException();
                                                                                    }
                                                                                    v26 = var44_31 instanceof ItemEntity;
                                                                                }
                                                                                catch (NoSuchElementException v30) {
                                                                                    throw new NoSuchElementException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    v27 = var34_20;
lbl186:
                                                                                    // WatermarkWidget sources

                                                                                    if (a > 0L) {
                                                                                        if (v27 != false) break block108;
                                                                                        if (v26) break block107;
                                                                                    }
                                                                                    ** GOTO lbl204
                                                                                }
                                                                                catch (NoSuchElementException v31) {
                                                                                    throw new NoSuchElementException();
                                                                                }
                                                                                v26 = var44_31 instanceof ExperienceOrbEntity;
                                                                            }
                                                                            catch (NoSuchElementException v32) {
                                                                                throw new NoSuchElementException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            v27 = var34_20;
lbl204:
                                                                            // WatermarkWidget sources

                                                                            if (v27 != false) break block109;
                                                                            if (v26) break block107;
                                                                        }
                                                                        catch (NoSuchElementException v33) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                        v26 = true;
                                                                        break block109;
                                                                    }
                                                                    v26 = false;
                                                                }
                                                                if (!v26) continue block75;
                                                                var40_26.add(var43_30);
                                                                if (var34_20 == false) continue block75;
                                                                break;
                                                            }
                                                            break;
                                                        }
                                                        var36_33 = ((List)var40_26).iterator();
                                                        try {
                                                            try {
                                                                v19 = var36_33;
                                                                if (a < 0L) ** continue;
                                                                v20 = var34_20;
lbl228:
                                                                // WatermarkWidget sources

                                                                if (v20 != false) break block110;
                                                                if (!v19.hasNext()) break block105;
                                                            }
                                                            catch (NoSuchElementException v34) {
                                                                throw new NoSuchElementException();
                                                            }
                                                            v35 = var36_33.next();
                                                            v36 = v35;
                                                            Intrinsics.checkNotNullExpressionValue(v35, (String)InteractUtil.a("b", (int)749, (long)(796583498734708636L ^ a)));
                                                        }
                                                        catch (NoSuchElementException v37) {
                                                            throw new NoSuchElementException();
                                                        }
                                                    }
                                                    var37_22 = (Entity)v36;
                                                    return null;
                                                }
                                                v25 /* !! */  = (char)var12_10;
                                            }
                                            v38 = Mc.i(v25 /* !! */ , var13_11, (short)var14_12).getBlockState(EnumHolder17);
                                            Intrinsics.checkNotNullExpressionValue(v38, (String)InteractUtil.a("b", (int)23655, (long)(8928119799849548067L ^ a)));
                                            var36_33 = v38;
                                            try {
                                                if (!var36_33.isReplaceable()) {
                                                    return null;
                                                }
                                            }
                                            catch (NoSuchElementException v39) {
                                                throw new NoSuchElementException();
                                            }
                                            if (interact == EnumHolder122.AirPlace) {
                                                var29_34 = null;
                                                var30_35 = 4;
                                                var31_36 = null;
                                                var32_37 = EnumHolder17;
                                                var33_38 = new RaycastContext(this.d(var27_19, (Entity)Mc.f(var15_13)), EnumHolder17.toCenterPos(), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)Mc.f(var15_13));
                                                return InteractUtil.m(this, var23_17, var33_38, var32_37, var31_36, var30_35, var29_34);
                                            }
                                            var37_22 = this.D(EnumHolder17, var10_9, calcGhost);
                                            try {
                                                try {
                                                    try {
                                                        v40 = 0;
                                                        v41 /* !! */  = slot;
                                                        if (a <= 0L || var34_20 != false) break block111;
                                                        if (v40 > v41 /* !! */ ) break block112;
                                                    }
                                                    catch (NoSuchElementException v42) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    v40 = slot;
                                                    if (var34_20 != false) break block113;
                                                }
                                                catch (NoSuchElementException v43) {
                                                    throw new NoSuchElementException();
                                                }
                                                v41 /* !! */  = (int)InteractUtil.b("u", (int)25068, (long)(1868645516528814909L ^ a));
                                            }
                                            catch (NoSuchElementException v44) {
                                                throw new NoSuchElementException();
                                            }
                                        }
                                        try {
                                            if (v40 >= v41 /* !! */ ) break block114;
                                            v40 = 1;
                                            break block113;
                                        }
                                        catch (NoSuchElementException v45) {
                                            throw new NoSuchElementException();
                                        }
                                    }
                                    v40 = 0;
                                    break block113;
                                }
                                v40 = 0;
                            }
                            try {
                                v46 = v40 != 0 ? Mc.f(var15_13).getInventory().getStack(slot).getItem() : Items.OBSIDIAN;
                            }
                            catch (NoSuchElementException v47) {
                                throw new NoSuchElementException();
                            }
                            var39_25 = v46;
                            Intrinsics.checkNotNull(var39_25);
                            var38_24 = var39_25;
                            try {
                                try {
                                    v48 = Intrinsics.areEqual(var38_24, Items.ITEM_FRAME);
                                    v49 = var34_20;
                                    if (a >= 0L) {
                                        if (v49 != false) break block115;
                                        if (!v48) break block116;
                                    }
                                    ** GOTO lbl346
                                }
                                catch (NoSuchElementException v50) {
                                    throw new NoSuchElementException();
                                }
                                var37_22.removeIf((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, m(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1<WorldUtil08, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, l(su.catlean.WorldUtil08 ), (Lsu/catlean/WorldUtil08;)Ljava/lang/Boolean;)()));
                            }
                            catch (NoSuchElementException v51) {
                                throw new NoSuchElementException();
                            }
                        }
                        v48 = Intrinsics.areEqual(var38_24, Items.VINE);
                    }
                    try {
                        try {
                            try {
                                try {
                                    v49 = var34_20;
lbl346:
                                    // WatermarkWidget sources

                                    if (v49 != false) break block117;
                                    if (!v48) break block118;
                                }
                                catch (NoSuchElementException v52) {
                                    throw new NoSuchElementException();
                                }
                                v48 = Intrinsics.areEqual(var36_33.getBlock(), Blocks.VINE);
                                v53 = var34_20;
                                if (a >= 0L) {
                                    if (v53 != false) break block117;
                                }
                                ** GOTO lbl380
                            }
                            catch (NoSuchElementException v54) {
                                throw new NoSuchElementException();
                            }
                            if (v48) {
                                return null;
                            }
                        }
                        catch (NoSuchElementException v55) {
                            throw new NoSuchElementException();
                        }
                    }
                    catch (NoSuchElementException v56) {
                        throw new NoSuchElementException();
                    }
                }
                v48 = Intrinsics.areEqual(var38_24, Items.LADDER);
            }
            try {
                try {
                    v53 = var34_20;
lbl380:
                    // WatermarkWidget sources

                    if (v53 != false || !v48) break block119;
                }
                catch (NoSuchElementException v57) {
                    throw new NoSuchElementException();
                }
                v48 = var37_22.removeIf((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, i(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1<WorldUtil08, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, f(java.util.ArrayList su.catlean.WorldUtil08 ), (Lsu/catlean/WorldUtil08;)Ljava/lang/Boolean;)((ArrayList)var35_21)));
            }
            catch (NoSuchElementException v58) {
                throw new NoSuchElementException();
            }
        }
        var39_25 = var37_22.iterator();
        block77: while (true) {
            v59 /* !! */  = var39_25.hasNext();
            block78: while (true) {
                if (v59 /* !! */  == false) return null;
                v60 /* !! */  = var39_25.next();
                do {
                    block126: {
                        block125: {
                            block124: {
                                block122: {
                                    block121: {
                                        block120: {
                                            var40_26 = (WorldUtil08)v60 /* !! */ ;
                                            try {
                                                try {
                                                    v61 = interact;
                                                    v62 = EnumHolder122.Strict;
                                                    if (var34_20 != false) break block120;
                                                    if (v61 == v62) break block121;
                                                }
                                                catch (NoSuchElementException v63) {
                                                    throw new NoSuchElementException();
                                                }
                                                v61 = interact;
                                                v62 = EnumHolder122.GRIM;
                                            }
                                            catch (NoSuchElementException v64) {
                                                throw new NoSuchElementException();
                                            }
                                        }
                                        if (v61 != v62) break block124;
                                    }
                                    var41_28 = this.k(var19_15, var40_26.i());
                                    try {
                                        try {
                                            v59 /* !! */  = var41_28.isEmpty();
                                            if (a <= 0L || var34_20 != false) break block122;
                                            if (v59 /* !! */ ) {
                                                return null;
                                            }
                                        }
                                        catch (NoSuchElementException v65) {
                                            throw new NoSuchElementException();
                                        }
                                    }
                                    catch (NoSuchElementException v66) {
                                        throw new NoSuchElementException();
                                    }
                                    v59 /* !! */  = var41_28.contains(var40_26.O());
                                }
                                try {
                                    if (a > 0L) {
                                        if (v59 /* !! */ ) break block124;
                                        v59 /* !! */  = var34_20;
                                    }
                                    if (a < 0L) continue block78;
                                    if (!v59 /* !! */ ) continue block77;
                                }
                                catch (NoSuchElementException v67) {
                                    throw new NoSuchElementException();
                                }
                            }
                            try {
                                v68 = this;
                                v69 = var40_26.O();
                                v70 = var40_26.i();
                                v71 = wallRange;
                                v72 = range;
                                if (interact != EnumHolder122.GRIM) break block125;
                                v73 = true;
                                break block126;
                            }
                            catch (NoSuchElementException v74) {
                                throw new NoSuchElementException();
                            }
                        }
                        v73 = false;
                    }
                    if ((var41_28 = v68.j(v69, v70, v71, v72, var25_18, v73)) != null) ** break;
                    continue block77;
                    v60 /* !! */  = new BlockHitResult((Vec3d)var41_28, var40_26.O(), var40_26.i(), false);
                } while (a < 0L);
                break;
            }
            break;
        }
        return v60 /* !! */ ;
    }

    public static BlockHitResult e(InteractUtil ml2, byte by2, BlockPos blockPos, int n10, EnumHolder122 st2, EnumHolder135 v02, float f10, float f11, int n11, int n12, List list, int n13, Object object) {
        long l10 = ((long)by2 << 56 | (long)n11 << 32 >>> 8 | (long)n12 << 40 >>> 40) ^ a;
        long l11 = l10 ^ 0x39F5B5ECCC91L;
        if ((n13 & InteractUtil.b("u", (int)18341, (long)(0x7A9E5ADF793AFD66L ^ l10))) != 0) {
            list = new ArrayList();
        }
        return ml2.l(blockPos, n10, st2, v02, l11, f10, f11, list);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final List D(@NotNull BlockPos EnumHolder17, long a, @NotNull List calcGhost) {
        block19: {
            EnumHolder135 = a = InteractUtil.a ^ a;
            Proxy = EnumHolder135 ^ 121868102271938L;
            var5_4 = Proxy >>> 16;
            var7_5 = (int)(Proxy << 48 >>> 48);
            ShaderManager = EnumHolder135 ^ 140008117224701L;
            var8_6 = (int)(ShaderManager >>> 48);
            var9_7 = (int)(ShaderManager << 16 >>> 32);
            var10_8 = (int)(ShaderManager << 48 >>> 48);
            Intrinsics.checkNotNullParameter(EnumHolder17, (String)InteractUtil.a("b", (int)2057, (long)(3772862530807806969L ^ a)));
            Internal36 = ReflectionInterop.a("A", (long)-9021957400210807931L, (long)a);
            Intrinsics.checkNotNullParameter(calcGhost, (String)InteractUtil.a("b", (int)8117, (long)(4234815776683633776L ^ a)));
            var11_9 = Internal36;
            var12_10 = InteractUtil.b;
            var13_11 = false;
            var14_12 = var12_10;
            var15_13 = new ArrayList<E>();
            var16_14 = false;
            var17_15 = var14_12;
            var18_16 = false;
            var19_17 = var17_15.entrySet().iterator();
            while (var19_17.hasNext()) {
                block23: {
                    block22: {
                        block21: {
                            block20: {
                                var21_19 = var20_18 = var19_17.next();
                                var22_20 = false;
                                var23_21 = var21_19;
                                var24_22 = false;
                                var25_23 = (Direction)var23_21.getKey();
                                var26_24 = (BlockPos)var23_21.getValue();
                                Intrinsics.checkNotNullExpressionValue(EnumHolder17.add((Vec3i)var26_24), (String)InteractUtil.a("b", (int)10810, (long)(7788904529454995940L ^ a)));
                                try {
                                    try {
                                        try {
                                            ReflectionUtil156 /* !! */  = var11_9;
                                            if (a > 0L) {
                                                if (ReflectionUtil156 /* !! */  == false) break block19;
                                                ReflectionUtil156 /* !! */  = (CallSite)Mc.i((char)var8_6, var9_7, (short)var10_8).getBlockState(var27_25).isReplaceable();
                                            }
                                            EnumHolder136 = var11_9;
                                            if (a >= 0L) {
                                                if (EnumHolder136 == false) break block20;
                                            }
                                            ** GOTO lbl66
                                        }
                                        catch (NoSuchElementException EnumHolder137) {
                                            throw new NoSuchElementException();
                                        }
                                        if (ReflectionUtil156 /* !! */  != false) {
                                        }
                                        ** GOTO lbl83
                                    }
                                    catch (NoSuchElementException ReflectionUtil157) {
                                        throw new NoSuchElementException();
                                    }
                                    ReflectionUtil156 /* !! */  = (CallSite)InteractUtil.G.containsKey(var27_25);
                                }
                                catch (NoSuchElementException RenderUtil08) {
                                    throw new NoSuchElementException();
                                }
                            }
                            try {
                                try {
                                    if (a <= 0L) break block21;
                                    EnumHolder136 = var11_9;
lbl66:
                                    // WatermarkWidget sources

                                    if (EnumHolder136 == false) break block21;
                                    if (ReflectionUtil156 /* !! */  == false) {
                                    }
                                    ** GOTO lbl83
                                }
                                catch (NoSuchElementException ItemUtil10) {
                                    throw new NoSuchElementException();
                                }
                                ReflectionUtil156 /* !! */  = (CallSite)calcGhost.contains(var27_25);
                            }
                            catch (NoSuchElementException v10) {
                                throw new NoSuchElementException();
                            }
                        }
                        try {
                            if (ReflectionUtil156 /* !! */  == false) break block22;
lbl83:
                            // 3 sources

                            v11 = new WorldUtil08(var27_25, var5_4, var25_23, (short)var7_5);
                            break block23;
                        }
                        catch (NoSuchElementException v12) {
                            throw new NoSuchElementException();
                        }
                    }
                    v11 = null;
                }
                if (v11 != null) {
                    var28_26 = v11;
                    var29_27 = false;
                    var15_13.add(var28_26);
                }
                if (var11_9 != false) continue;
                break;
            }
            if (a > 0L) {
                // empty if block
            }
        }
        return CollectionsKt.toMutableList((List)var15_13);
    }

    @Nullable
    public final WorldUtil08 i(long a10, @NotNull BlockPos blockPos) {
        block9: {
            long l10 = a10 = a ^ a10;
            long l11 = l10 ^ 0x49DF7DBCE21L;
            long l12 = l11 >>> 16;
            int n10 = (int)(l11 << 48 >>> 48);
            long l13 = l10 ^ 0x151D793E091EL;
            int n11 = (int)(l13 >>> 48);
            int n12 = (int)(l13 << 16 >>> 32);
            int n13 = (int)(l13 << 48 >>> 48);
            Intrinsics.checkNotNullParameter(blockPos, (String)((Object)InteractUtil.a("b", (int)13507, (long)(0x5633CAE7B50BCAC2L ^ a10))));
            Map map = b;
            boolean bl2 = false;
            Iterator iterator2 = map.entrySet().iterator();
            CallSite callSite = ReflectionInterop.a("A", (long)5704085730831347302L, (long)a10);
            while (iterator2.hasNext()) {
                CallSite callSite2;
                block10: {
                    block11: {
                        Map.Entry entry;
                        Map.Entry entry2 = entry = iterator2.next();
                        boolean bl3 = false;
                        Direction direction = (Direction)entry2.getKey();
                        BlockPos blockPos2 = (BlockPos)entry2.getValue();
                        Intrinsics.checkNotNullExpressionValue(blockPos.add((Vec3i)blockPos2), (String)((Object)InteractUtil.a("b", (int)9587, (long)(0x8E47862EC54DB52L ^ a10))));
                        try {
                            BlockPos blockPos3;
                            try {
                                try {
                                    callSite2 = callSite;
                                    if (a10 >= 0L) {
                                        if (callSite2 == false) break block9;
                                        callSite2 = callSite;
                                    }
                                    if (a10 < 0L) break block10;
                                    if (callSite2 == false) break block11;
                                }
                                catch (NoSuchElementException noSuchElementException) {
                                    throw new NoSuchElementException();
                                }
                                if (a10 <= 0L || Mc.i((char)n11, n12, (short)n13).getBlockState(blockPos3).isReplaceable()) break block11;
                            }
                            catch (NoSuchElementException noSuchElementException) {
                                throw new NoSuchElementException();
                            }
                            return new WorldUtil08(blockPos3, l12, direction, (short)n10);
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != false) continue;
                break;
            }
            if (a10 > 0L) {
                // empty if block
            }
        }
        return null;
    }

    public final float P(long a10, @NotNull Vec3d vec) {
        long l10 = (a10 = a ^ a10) ^ 0x3C77F05954ABL;
        Intrinsics.checkNotNullParameter(vec, (String)((Object)InteractUtil.a("b", (int)13923, (long)(0x63B177B4BE60D074L ^ a10))));
        return (float)vec.squaredDistanceTo(Mc.f(l10).getEyePos());
    }

    public final float k(@NotNull Vec3d vec, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x502CD04480F2L;
        Intrinsics.checkNotNullParameter(vec, (String)((Object)InteractUtil.a("b", (int)11067, (long)(0x2E46063A98A7194AL ^ a10))));
        double d10 = vec.x - Mc.f(l10).getX();
        double d11 = vec.z - Mc.f(l10).getZ();
        return (float)(d10 * d10 + d11 * d11);
    }

    @NotNull
    public final ReflectionUtil31 d(@NotNull BlockPos bp2, long a10) {
        long l10 = a10 = a ^ a10;
        long l11 = l10 ^ 0x3E00EEEF2A3DL;
        long l12 = l10 ^ 0x3E2A268EB58L;
        Intrinsics.checkNotNullParameter(bp2, (String)((Object)InteractUtil.a("b", (int)2057, (long)(0x345BC7366553908CL ^ a10))));
        Vec3d vec3d = bp2.toCenterPos();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)InteractUtil.a("b", (int)22481, (long)(0x6C03D76B8E07CF41L ^ a10))));
        Vec3d vec3d2 = vec3d;
        return new ReflectionUtil31(this.d((long)l12, (Entity)((Entity)Mc.f((long)l11))).x - vec3d2.add((double)0.5, (double)0.0, (double)0.0).x, this.d((long)l12, (Entity)((Entity)Mc.f((long)l11))).x - vec3d2.add((double)-0.5, (double)0.0, (double)0.0).x, this.d((long)l12, (Entity)((Entity)Mc.f((long)l11))).z - vec3d2.add((double)0.0, (double)0.0, (double)0.5).z, this.d((long)l12, (Entity)((Entity)Mc.f((long)l11))).z - vec3d2.add((double)0.0, (double)0.0, (double)-0.5).z, this.d((long)l12, (Entity)((Entity)Mc.f((long)l11))).y - vec3d2.add((double)0.0, (double)0.5, (double)0.0).y, this.d((long)l12, (Entity)((Entity)Mc.f((long)l11))).y - vec3d2.add((double)0.0, (double)-0.5, (double)0.0).y);
    }

    public final boolean Q(long a10, @NotNull BlockPos bp2) {
        boolean bl2;
        block6: {
            block8: {
                block7: {
                    long l10 = (a10 = a ^ a10) ^ 0x358B23D91034L;
                    int n10 = (int)(l10 >>> 48);
                    int n11 = (int)(l10 << 16 >>> 32);
                    int n12 = (int)(l10 << 48 >>> 48);
                    CallSite callSite = ReflectionInterop.a("A", (long)6260234494310409668L, (long)a10);
                    Intrinsics.checkNotNullParameter(bp2, (String)((Object)InteractUtil.a("b", (int)2057, (long)(0x345BACA67AE0EF30L ^ a10))));
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            try {
                                bl2 = Mc.i((char)n10, n11, (short)n12).getBlockState(bp2).isReplaceable();
                                if (callSite2 != false) break block6;
                                if (!bl2) break block7;
                            }
                            catch (NoSuchElementException noSuchElementException) {
                                throw new NoSuchElementException();
                            }
                            bl2 = G.containsKey(bp2);
                            if (callSite2 != false) break block6;
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                        if (!bl2) break block8;
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                }
                bl2 = true;
                break block6;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final List k(long a, @NotNull BlockPos EnumHolder17) {
        block65: {
            block64: {
                block62: {
                    block63: {
                        block60: {
                            block61: {
                                block58: {
                                    block59: {
                                        block56: {
                                            block57: {
                                                block54: {
                                                    block55: {
                                                        EnumHolder135 = a = InteractUtil.a ^ a;
                                                        Proxy = EnumHolder135 ^ 92559837666769L;
                                                        var4_3 = (int)(Proxy >>> 48);
                                                        var5_4 = (int)(Proxy << 16 >>> 32);
                                                        var6_5 = (int)(Proxy << 48 >>> 48);
                                                        var7_6 = EnumHolder135 ^ 52386067214043L;
                                                        ShaderManager = ReflectionInterop.a("A", (long)-2664525970058024927L, (long)a);
                                                        Intrinsics.checkNotNullParameter(EnumHolder17, (String)InteractUtil.a("b", (int)2057, (long)(3772834528256025301L ^ a)));
                                                        var9_7 = ShaderManager;
                                                        var10_8 = new ArrayList<E>();
                                                        var11_9 = this.d(EnumHolder17, var7_6);
                                                        var12_10 = false;
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        cfr_temp_0 = var11_9.g() - 0.0;
                                                                        Internal36 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                        if (var9_7 != false) break block54;
                                                                        if (Internal36 <= 0) break block55;
                                                                    }
                                                                    catch (NoSuchElementException ReflectionUtil156) {
                                                                        throw new NoSuchElementException();
                                                                    }
                                                                    Internal36 = (double)Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(EnumHolder17.east()).isReplaceable();
                                                                    EnumHolder136 = var9_7;
                                                                    if (a > 0L) {
                                                                        if (EnumHolder136 != false) break block54;
                                                                    }
                                                                    ** GOTO lbl59
                                                                }
                                                                catch (NoSuchElementException EnumHolder137) {
                                                                    throw new NoSuchElementException();
                                                                }
                                                                if (Internal36 == false) break block55;
                                                            }
                                                            catch (NoSuchElementException ReflectionUtil157) {
                                                                throw new NoSuchElementException();
                                                            }
                                                            var10_8.add(Direction.EAST);
                                                        }
                                                        catch (NoSuchElementException RenderUtil08) {
                                                            throw new NoSuchElementException();
                                                        }
                                                    }
                                                    Internal36 = (cfr_tempFixall = var11_9.I() - 0.0) == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                EnumHolder136 = var9_7;
lbl59:
                                                                // WatermarkWidget sources

                                                                if (EnumHolder136 != false) break block56;
                                                                if (Internal36 >= 0) break block57;
                                                            }
                                                            catch (NoSuchElementException ItemUtil10) {
                                                                throw new NoSuchElementException();
                                                            }
                                                            Internal36 = (double)Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(EnumHolder17.west()).isReplaceable();
                                                            v10 = var9_7;
                                                            if (a >= 0L) {
                                                                if (v10 != false) break block56;
                                                            }
                                                            ** GOTO lbl97
                                                        }
                                                        catch (NoSuchElementException v11) {
                                                            throw new NoSuchElementException();
                                                        }
                                                        if (Internal36 == false) break block57;
                                                    }
                                                    catch (NoSuchElementException v12) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    var10_8.add(Direction.WEST);
                                                }
                                                catch (NoSuchElementException v13) {
                                                    throw new NoSuchElementException();
                                                }
                                            }
                                            Internal36 = (cfr_temp_2 = var11_9.e() - 0.0) == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        v10 = var9_7;
lbl97:
                                                        // WatermarkWidget sources

                                                        if (v10 != false) break block58;
                                                        if (Internal36 <= 0) break block59;
                                                    }
                                                    catch (NoSuchElementException v14) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    Internal36 = (double)Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(EnumHolder17.south()).isReplaceable();
                                                    v15 = var9_7;
                                                    if (a > 0L) {
                                                        if (v15 != false) break block58;
                                                    }
                                                    ** GOTO lbl135
                                                }
                                                catch (NoSuchElementException v16) {
                                                    throw new NoSuchElementException();
                                                }
                                                if (Internal36 == false) break block59;
                                            }
                                            catch (NoSuchElementException v17) {
                                                throw new NoSuchElementException();
                                            }
                                            var10_8.add(Direction.SOUTH);
                                        }
                                        catch (NoSuchElementException v18) {
                                            throw new NoSuchElementException();
                                        }
                                    }
                                    Internal36 = (cfr_temp_3 = var11_9.P() - 0.0) == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                v15 = var9_7;
lbl135:
                                                // WatermarkWidget sources

                                                if (v15 != false) break block60;
                                                if (Internal36 >= 0) break block61;
                                            }
                                            catch (NoSuchElementException v19) {
                                                throw new NoSuchElementException();
                                            }
                                            Internal36 = (double)Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(EnumHolder17.north()).isReplaceable();
                                            v20 = var9_7;
                                            if (a > 0L) {
                                                if (v20 != false) break block60;
                                            }
                                            ** GOTO lbl173
                                        }
                                        catch (NoSuchElementException v21) {
                                            throw new NoSuchElementException();
                                        }
                                        if (Internal36 == false) break block61;
                                    }
                                    catch (NoSuchElementException v22) {
                                        throw new NoSuchElementException();
                                    }
                                    var10_8.add(Direction.NORTH);
                                }
                                catch (NoSuchElementException v23) {
                                    throw new NoSuchElementException();
                                }
                            }
                            Internal36 = (cfr_temp_4 = var11_9.q() - 0.0) == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                        }
                        try {
                            try {
                                try {
                                    try {
                                        v20 = var9_7;
lbl173:
                                        // WatermarkWidget sources

                                        if (v20 != false) break block62;
                                        if (Internal36 <= 0) break block63;
                                    }
                                    catch (NoSuchElementException v24) {
                                        throw new NoSuchElementException();
                                    }
                                    Internal36 = (double)Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(EnumHolder17.up()).isReplaceable();
                                    v25 = var9_7;
                                    if (a >= 0L) {
                                        if (v25 != false) break block62;
                                    }
                                    ** GOTO lbl209
                                }
                                catch (NoSuchElementException v26) {
                                    throw new NoSuchElementException();
                                }
                                if (Internal36 == false) break block63;
                            }
                            catch (NoSuchElementException v27) {
                                throw new NoSuchElementException();
                            }
                            var10_8.add(Direction.UP);
                        }
                        catch (NoSuchElementException v28) {
                            throw new NoSuchElementException();
                        }
                    }
                    Internal36 = (cfr_temp_5 = var11_9.U() - 0.0) == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                }
                try {
                    try {
                        v25 = var9_7;
lbl209:
                        // WatermarkWidget sources

                        if (a >= 0L) {
                            if (v25 != false) break block64;
                            if (Internal36 >= 0) break block65;
                        }
                        ** GOTO lbl228
                    }
                    catch (NoSuchElementException v29) {
                        throw new NoSuchElementException();
                    }
                    Internal36 = (double)Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(EnumHolder17.down()).isReplaceable();
                }
                catch (NoSuchElementException v30) {
                    throw new NoSuchElementException();
                }
            }
            try {
                try {
                    v25 = var9_7;
lbl228:
                    // WatermarkWidget sources

                    if (v25 != false) ** GOTO lbl241
                    if (Internal36 == false) ** GOTO lbl241
                }
                catch (NoSuchElementException v31) {
                    throw new NoSuchElementException();
                }
                Internal36 = (double)var10_8.add(Direction.DOWN);
            }
            catch (NoSuchElementException v32) {
                throw new NoSuchElementException();
            }
        }
        return var10_8;
    }

    @Nullable
    public final ReflectionUtil58 C(long a10, @NotNull BlockPos bp2, @NotNull EnumHolder122 interact) {
        block44: {
            Vec3d vec3d;
            Direction direction;
            long l10;
            block45: {
                Vec3d vec3d2;
                block36: {
                    CallSite callSite;
                    long l11;
                    long l12;
                    block35: {
                        EnumHolder122 st2;
                        EnumHolder122 st3;
                        block34: {
                            block32: {
                                block33: {
                                    long l13 = a10 = a ^ a10;
                                    l12 = l13 ^ 0x4DE84734D2F5L;
                                    l10 = l13 ^ 0x3828B0CAADC8L;
                                    l11 = l13 ^ 0x20BBEAFF2215L;
                                    CallSite callSite2 = ReflectionInterop.a("A", (long)-1630937660563957127L, (long)a10);
                                    Intrinsics.checkNotNullParameter(bp2, (String)((Object)InteractUtil.a("b", (int)2057, (long)(0x345BC06A7DA3508DL ^ a10))));
                                    Intrinsics.checkNotNullParameter((Object)interact, (String)((Object)InteractUtil.a("b", (int)28018, (long)(0x228E5F23CBF6B5CAL ^ a10))));
                                    callSite = callSite2;
                                    try {
                                        try {
                                            st3 = interact;
                                            st2 = EnumHolder122.Vanilla;
                                            if (callSite != false) break block32;
                                            if (st3 != st2) break block33;
                                        }
                                        catch (NoSuchElementException noSuchElementException) {
                                            throw new NoSuchElementException();
                                        }
                                        Vec3d vec3d3 = bp2.toCenterPos().add(0.0, 0.5, 0.0);
                                        Intrinsics.checkNotNullExpressionValue(vec3d3, (String)((Object)InteractUtil.a("b", (int)28306, (long)(0x321129A089AC360BL ^ a10))));
                                        return new ReflectionUtil58(l10, Direction.UP, vec3d3);
                                    }
                                    catch (NoSuchElementException noSuchElementException) {
                                        throw new NoSuchElementException();
                                    }
                                }
                                st3 = interact;
                                st2 = EnumHolder122.Strict;
                            }
                            try {
                                try {
                                    if (callSite != false) break block34;
                                    if (st3 == st2) break block35;
                                }
                                catch (NoSuchElementException noSuchElementException) {
                                    throw new NoSuchElementException();
                                }
                                st3 = interact;
                                st2 = EnumHolder122.GRIM;
                            }
                            catch (NoSuchElementException noSuchElementException) {
                                throw new NoSuchElementException();
                            }
                        }
                        if (st3 != st2) break block44;
                    }
                    float f10 = 999.0f;
                    direction = Direction.UP;
                    vec3d = null;
                    Iterator iterator2 = EnumHolder120.v.iterator();
                    block26: while (true) {
                        int n10 = iterator2.hasNext();
                        while (n10 != 0) {
                            block43: {
                                float f11;
                                Vec3d vec3d4;
                                double d10;
                                double d11;
                                double d12;
                                double d13;
                                double d14;
                                Direction directioPhaseWidget;
                                block41: {
                                    block42: {
                                        double d15;
                                        double d16;
                                        block39: {
                                            block40: {
                                                double d17;
                                                double d18;
                                                block37: {
                                                    block38: {
                                                        directioPhaseWidget = (Direction)iterator2.next();
                                                        d18 = (double)directioPhaseWidget.getVector().getX() * 0.5;
                                                        d16 = (double)directioPhaseWidget.getVector().getY() * 0.5;
                                                        d14 = (double)directioPhaseWidget.getVector().getZ() * 0.5;
                                                        try {
                                                            try {
                                                                vec3d2 = bp2.toCenterPos();
                                                                if (a10 <= 0L || callSite != false) break block36;
                                                                double d19 = Math.abs(d18) - 0.5;
                                                                d17 = d19 == 0.0 ? 0 : (d19 < 0.0 ? -1 : 1);
                                                                if (callSite != false) break block37;
                                                            }
                                                            catch (NoSuchElementException noSuchElementException) {
                                                                throw new NoSuchElementException();
                                                            }
                                                            if (d17 != false) break block38;
                                                        }
                                                        catch (NoSuchElementException noSuchElementException) {
                                                            throw new NoSuchElementException();
                                                        }
                                                        d17 = 1.0;
                                                        break block37;
                                                    }
                                                    d17 = 0.0;
                                                }
                                                try {
                                                    d13 = d17 != false ? d18 : ReflectionUtil69.g(RangesKt.rangeTo(-0.1, 0.1), false, WatermarkWidget, null, l12);
                                                }
                                                catch (NoSuchElementException noSuchElementException) {
                                                    throw new NoSuchElementException();
                                                }
                                                try {
                                                    double d20 = Math.abs(d16) - 0.5;
                                                    d15 = d20 == 0.0 ? 0 : (d20 < 0.0 ? -1 : 1);
                                                    if (callSite != false) break block39;
                                                    if (d15 != false) break block40;
                                                }
                                                catch (NoSuchElementException noSuchElementException) {
                                                    throw new NoSuchElementException();
                                                }
                                                d15 = 1.0;
                                                break block39;
                                            }
                                            d15 = 0.0;
                                        }
                                        try {
                                            d12 = d15 != false ? d16 : ReflectionUtil69.g(RangesKt.rangeTo(-0.1, 0.1), false, WatermarkWidget, null, l12);
                                        }
                                        catch (NoSuchElementException noSuchElementException) {
                                            throw new NoSuchElementException();
                                        }
                                        try {
                                            double d21 = Math.abs(d14) - 0.5;
                                            d11 = d21 == 0.0 ? 0 : (d21 < 0.0 ? -1 : 1);
                                            if (callSite != false) break block41;
                                            if (d11 != false) break block42;
                                        }
                                        catch (NoSuchElementException noSuchElementException) {
                                            throw new NoSuchElementException();
                                        }
                                        d11 = 1.0;
                                        break block41;
                                    }
                                    d11 = 0.0;
                                }
                                try {
                                    d10 = d11 != false ? d14 : ReflectionUtil69.g(RangesKt.rangeTo(-0.1, 0.1), false, WatermarkWidget, null, l12);
                                }
                                catch (NoSuchElementException noSuchElementException) {
                                    throw new NoSuchElementException();
                                }
                                Intrinsics.checkNotNullExpressionValue(vec3d2.add(d13, d12, d10), (String)((Object)InteractUtil.a("b", (int)28306, (long)(0x321129A089AC360BL ^ a10))));
                                float f12 = this.P(l11, vec3d4);
                                try {
                                    if (a10 <= 0L) break block43;
                                    f11 = f10;
                                    if (callSite != false) break block43;
                                    float f13 = f11 - f12;
                                    n10 = f13 == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
                                    if (a10 <= 0L) continue;
                                    if (n10 <= 0) continue block26;
                                }
                                catch (NoSuchElementException noSuchElementException) {
                                    throw new NoSuchElementException();
                                }
                                direction = directioPhaseWidget;
                                vec3d = vec3d4;
                                f11 = f10 = f12;
                            }
                            if (callSite != false) break block26;
                            continue block26;
                        }
                        break;
                    }
                    if (a10 <= 0L) break block45;
                    vec3d2 = vec3d;
                }
                try {
                    if (vec3d2 == null) {
                        return null;
                    }
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
            }
            return new ReflectionUtil58(l10, direction, vec3d);
        }
        return null;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Vec3d j(@NotNull Direction dir, @NotNull BlockPos EnumHolder17, float wallRange, float range, long a, boolean random) {
        block75: {
            block72: {
                block70: {
                    block71: {
                        block68: {
                            block69: {
                                block67: {
                                    block63: {
                                        block65: {
                                            block66: {
                                                block61: {
                                                    block62: {
                                                        block58: {
                                                            block74: {
                                                                block56: {
                                                                    block57: {
                                                                        block53: {
                                                                            block73: {
                                                                                block51: {
                                                                                    block52: {
                                                                                        EnumHolder135 = a = InteractUtil.a ^ a;
                                                                                        Proxy = EnumHolder135 ^ 12256538209816L;
                                                                                        var8_7 = (int)(Proxy >>> 32);
                                                                                        var9_8 = (int)(Proxy << 32 >>> 40);
                                                                                        var10_9 = (int)(Proxy << 56 >>> 56);
                                                                                        var11_10 = EnumHolder135 ^ 32378622633643L;
                                                                                        var13_11 = EnumHolder135 ^ 111066181742125L;
                                                                                        Intrinsics.checkNotNullParameter(dir, (String)InteractUtil.a("b", (int)8114, (long)(411103244403362705L ^ a)));
                                                                                        Intrinsics.checkNotNullParameter(EnumHolder17, (String)InteractUtil.a("b", (int)2057, (long)(3772860094500330522L ^ a)));
                                                                                        var16_12 = this.m(dir, var13_11);
                                                                                        var15_13 = ReflectionInterop.a("A", (long)-1934133637622266778L, (long)a);
                                                                                        var17_14 = new ArrayList<E>();
                                                                                        try {
                                                                                            cfr_temp_0 = var16_12.maxX - var16_12.minX - 0.0;
                                                                                            ShaderManager = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                            if (var15_13 == false) break block51;
                                                                                            if (ShaderManager != false) break block52;
                                                                                        }
                                                                                        catch (NoSuchElementException Internal36) {
                                                                                            throw new NoSuchElementException();
                                                                                        }
                                                                                        ShaderManager = (double)true;
                                                                                        break block51;
                                                                                    }
                                                                                    ShaderManager = (double)false;
                                                                                }
                                                                                if (ShaderManager == false) break block73;
                                                                                var18_15 = var16_12.minY;
                                                                                block32: while (true) {
                                                                                    ReflectionUtil156 /* !! */  = (cfr_tempFixall = var18_15 - var16_12.maxY) == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                    block33: while (ReflectionUtil156 /* !! */  < 0) {
                                                                                        EnumHolder136 = var16_12.minZ;
                                                                                        if (a <= 0L || var15_13 == false) break block53;
                                                                                        var20_17 = EnumHolder136;
                                                                                        while (var20_17 < var16_12.maxZ) {
                                                                                            block54: {
                                                                                                block55: {
                                                                                                    var22_19 = new Vec3d((double)EnumHolder17.getX() + var16_12.minX, (double)EnumHolder17.getY() + var18_15, (double)EnumHolder17.getZ() + var20_17);
                                                                                                    try {
                                                                                                        EnumHolder137 = var15_13;
                                                                                                        if (a <= 0L) break block54;
                                                                                                        if (EnumHolder137 == false) break block55;
                                                                                                        ReflectionUtil156 /* !! */  = (double)this.J(var22_19, EnumHolder17, wallRange, var8_7, var9_8, range, (byte)var10_9);
                                                                                                        if (var15_13 == false) continue block33;
                                                                                                        if (a >= 0L) {
                                                                                                        }
                                                                                                        ** GOTO lbl80
                                                                                                    }
                                                                                                    catch (NoSuchElementException ReflectionUtil157) {
                                                                                                        throw new NoSuchElementException();
                                                                                                    }
                                                                                                    try {
                                                                                                        if (a >= 0L && ReflectionUtil156 /* !! */  == false) {
                                                                                                            ((Collection)var17_14).add(var22_19);
                                                                                                        }
                                                                                                    }
                                                                                                    catch (NoSuchElementException RenderUtil08) {
                                                                                                        throw new NoSuchElementException();
                                                                                                    }
                                                                                                    var20_17 += 0.1;
                                                                                                }
                                                                                                EnumHolder137 = var15_13;
                                                                                            }
                                                                                            if (EnumHolder137 != false) continue;
                                                                                        }
                                                                                        var18_15 += 0.1;
                                                                                        ReflectionUtil156 /* !! */  = (double)var15_13;
                                                                                        if (a <= 0L) continue;
                                                                                        if (ReflectionUtil156 /* !! */  != false) continue block32;
                                                                                    }
                                                                                    break;
                                                                                }
                                                                            }
                                                                            EnumHolder136 = var16_12.maxY;
                                                                            ItemUtil10 = var16_12.minY;
                                                                            if (a <= 0L) ** GOTO lbl79
                                                                            EnumHolder136 = EnumHolder136 - ItemUtil10;
                                                                        }
                                                                        try {
                                                                            ItemUtil10 = 0.0;
lbl79:
                                                                            // WatermarkWidget sources

                                                                            v10 = (cfr_temp_2 = EnumHolder136 - ItemUtil10) == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
lbl80:
                                                                            // WatermarkWidget sources

                                                                            if (var15_13 == false) break block56;
                                                                            if (v10 != false) break block57;
                                                                        }
                                                                        catch (NoSuchElementException v11) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                        v10 = (double)true;
                                                                        break block56;
                                                                    }
                                                                    v10 = (double)false;
                                                                }
                                                                if (v10 == false) break block74;
                                                                var18_15 = var16_12.minX;
                                                                block35: while (true) {
                                                                    v12 /* !! */  = (cfr_temp_3 = var18_15 - var16_12.maxX) == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                                    block36: while (v12 /* !! */  < 0) {
                                                                        v13 = var16_12.minZ;
                                                                        if (a <= 0L || var15_13 == false) break block58;
                                                                        var20_17 = v13;
                                                                        while (var20_17 < var16_12.maxZ) {
                                                                            block59: {
                                                                                block60: {
                                                                                    var22_19 = new Vec3d((double)EnumHolder17.getX() + var18_15, (double)EnumHolder17.getY() + var16_12.minY, (double)EnumHolder17.getZ() + var20_17);
                                                                                    try {
                                                                                        v14 = var15_13;
                                                                                        if (a <= 0L) break block59;
                                                                                        if (v14 == false) break block60;
                                                                                        v12 /* !! */  = (double)this.J(var22_19, EnumHolder17, wallRange, var8_7, var9_8, range, (byte)var10_9);
                                                                                        if (var15_13 == false) continue block36;
                                                                                        if (a > 0L) {
                                                                                        }
                                                                                        ** GOTO lbl142
                                                                                    }
                                                                                    catch (NoSuchElementException v15) {
                                                                                        throw new NoSuchElementException();
                                                                                    }
                                                                                    try {
                                                                                        if (a > 0L && v12 /* !! */  == false) {
                                                                                            ((Collection)var17_14).add(var22_19);
                                                                                        }
                                                                                    }
                                                                                    catch (NoSuchElementException v16) {
                                                                                        throw new NoSuchElementException();
                                                                                    }
                                                                                    var20_17 += 0.1;
                                                                                }
                                                                                v14 = var15_13;
                                                                            }
                                                                            if (v14 != false) continue;
                                                                        }
                                                                        var18_15 += 0.1;
                                                                        v12 /* !! */  = (double)var15_13;
                                                                        if (a <= 0L) continue;
                                                                        if (v12 /* !! */  != false) continue block35;
                                                                    }
                                                                    break;
                                                                }
                                                            }
                                                            v13 = var16_12.maxZ;
                                                            v17 = var16_12.minZ;
                                                            if (a <= 0L) ** GOTO lbl141
                                                            v13 = v13 - v17;
                                                        }
                                                        try {
                                                            v17 = 0.0;
lbl141:
                                                            // WatermarkWidget sources

                                                            v18 = (cfr_temp_4 = v13 - v17) == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
lbl142:
                                                            // WatermarkWidget sources

                                                            if (var15_13 == false) break block61;
                                                            if (v18 != false) break block62;
                                                        }
                                                        catch (NoSuchElementException v19) {
                                                            throw new NoSuchElementException();
                                                        }
                                                        v18 = (double)true;
                                                        break block61;
                                                    }
                                                    v18 = (double)false;
                                                }
                                                if (v18 != false) {
                                                    var18_15 = var16_12.minX;
                                                    block38: while (true) {
                                                        v20 /* !! */  = (cfr_temp_5 = var18_15 - var16_12.maxX) == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                        block39: while (v20 /* !! */  < 0) {
                                                            v21 /* !! */  = var16_12;
                                                            if (var15_13 == false) break block63;
                                                            var20_17 = v21 /* !! */ .minY;
                                                            block40: while (true) {
                                                                v22 = (cfr_temp_6 = var20_17 - var16_12.maxY) == 0.0 ? 0 : (cfr_temp_6 < 0.0 ? -1 : 1);
                                                                while (v22 < 0) {
                                                                    block64: {
                                                                        var22_19 = new Vec3d((double)EnumHolder17.getX() + var18_15, (double)EnumHolder17.getY() + var20_17, (double)EnumHolder17.getZ() + var16_12.minZ);
                                                                        try {
                                                                            v23 = var15_13;
                                                                            if (a < 0L) continue block40;
                                                                            if (v23 == false) break block64;
                                                                            v20 /* !! */  = (double)this.J(var22_19, EnumHolder17, wallRange, var8_7, var9_8, range, (byte)var10_9);
                                                                            if (var15_13 == false) continue block39;
                                                                            if (a < 0L) continue;
                                                                        }
                                                                        catch (NoSuchElementException v24) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                        try {
                                                                            if (a >= 0L && v20 /* !! */  == false) {
                                                                                ((Collection)var17_14).add(var22_19);
                                                                            }
                                                                        }
                                                                        catch (NoSuchElementException v25) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                        var20_17 += 0.1;
                                                                    }
                                                                    v23 = var15_13;
                                                                    if (v23 != false) continue block40;
                                                                }
                                                                break;
                                                            }
                                                            var18_15 += 0.1;
                                                            v20 /* !! */  = (double)var15_13;
                                                            if (a < 0L) continue;
                                                            if (v20 /* !! */  != false) continue block38;
                                                        }
                                                        break;
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v21 /* !! */  = var17_14;
                                                        if (a <= 0L) break block63;
                                                        v26 = v21 /* !! */ .isEmpty();
                                                        if (a < 0L || var15_13 == false) break block65;
                                                        if (!v26) break block66;
                                                    }
                                                    catch (NoSuchElementException v27) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    return null;
                                                }
                                                catch (NoSuchElementException v28) {
                                                    throw new NoSuchElementException();
                                                }
                                            }
                                            v26 = random;
                                        }
                                        try {
                                            if (!v26) break block67;
                                            v21 /* !! */  = CollectionsKt.random(var17_14, Random.Default);
                                        }
                                        catch (NoSuchElementException v29) {
                                            throw new NoSuchElementException();
                                        }
                                    }
                                    v30 = (Vec3d)v21 /* !! */ ;
                                    break block75;
                                }
                                var18_16 = var17_14;
                                var19_21 = false;
                                var20_18 = var18_16.iterator();
                                try {
                                    try {
                                        v31 = var20_18;
                                        if (var15_13 == false) break block68;
                                        if (v31.hasNext()) break block69;
                                    }
                                    catch (NoSuchElementException v32) {
                                        throw new NoSuchElementException();
                                    }
                                    throw new NoSuchElementException();
                                }
                                catch (NoSuchElementException v33) {
                                    throw new NoSuchElementException();
                                }
                            }
                            v31 = var20_18.next();
                        }
                        var21_22 /* !! */  = v31;
                        try {
                            try {
                                v34 = var20_18;
                                if (var15_13 == false) break block70;
                                if (v34.hasNext()) break block71;
                            }
                            catch (NoSuchElementException v35) {
                                throw new NoSuchElementException();
                            }
                            v36 = var21_22 /* !! */ ;
                            break block72;
                        }
                        catch (NoSuchElementException v37) {
                            throw new NoSuchElementException();
                        }
                    }
                    v34 = var21_22 /* !! */ ;
                }
                var22_19 = (Vec3d)v34;
                var24_23 = false;
                var22_20 = Mc.f(var11_10).getEyePos().squaredDistanceTo(var22_19);
                block42: while (true) {
                    var24_24 = var20_18.next();
                    var25_26 = (Vec3d)var24_24;
                    var27_27 = false;
                    var25_25 = Mc.f(var11_10).getEyePos().squaredDistanceTo(var25_26);
                    if (Double.compare(var22_20, var25_25) <= 0) ** GOTO lbl280
                    var21_22 /* !! */  = var24_24;
                    do {
                        var22_20 = var25_25;
lbl280:
                        // WatermarkWidget sources

                        v38 /* !! */  = var20_18.hasNext();
                        do {
                            if (v38 /* !! */ ) continue block42;
                            v38 /* !! */  = var15_13;
                        } while (a < 0L);
                    } while (!v38 /* !! */ );
                    break;
                }
                v36 = var21_22 /* !! */ ;
            }
            v30 = (Vec3d)v36;
        }
        return v30;
    }

    /*
     * Exception decompiling
     */
    @NotNull
    public final Box m(@NotNull Direction dir, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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
    public final boolean J(@NotNull Vec3d point, @NotNull BlockPos EnumHolder17, float wallRange, int a, int a, float range, byte a) {
        block18: {
            block19: {
                block17: {
                    block16: {
                        block15: {
                            EnumHolder135 = var8_8 = ((long)a << 32 | (long)a << 40 >>> 32 | (long)a << 56 >>> 56) ^ InteractUtil.a;
                            Proxy = EnumHolder135 ^ 92205178622340L;
                            var10_9 = (int)(Proxy >>> 48);
                            var11_10 = (int)(Proxy << 16 >>> 32);
                            var12_11 = (int)(Proxy << 48 >>> 48);
                            var13_12 = EnumHolder135 ^ 56933590389809L;
                            var15_13 = EnumHolder135 ^ 15555011122516L;
                            var17_14 = EnumHolder135 ^ 46321198079000L;
                            ShaderManager = ReflectionInterop.a("A", (long)6319321040812422908L, (long)var8_8);
                            Intrinsics.checkNotNullParameter(point, (String)InteractUtil.a("b", (int)25688, (long)(2842609518543307479L ^ var8_8)));
                            Intrinsics.checkNotNullParameter(EnumHolder17, (String)InteractUtil.a("b", (int)17202, (long)(2302697412742489475L ^ var8_8)));
                            var20_15 = new RaycastContext(this.d(var15_13, (Entity)Mc.f(var13_12)), point, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)Mc.f(var13_12));
                            Internal36 = Mc.i((char)var10_9, var11_10, (short)var12_11).raycast(var20_15);
                            Intrinsics.checkNotNullExpressionValue(Internal36, (String)InteractUtil.a("b", (int)8182, (long)(8165318764862208359L ^ var8_8)));
                            var21_16 = Internal36;
                            var19_17 = ShaderManager;
                            var22_18 = this.P(var17_14, point);
                            try {
                                try {
                                    ReflectionUtil156 = var21_16;
                                    if (var19_17 == false) break block15;
                                    if (ReflectionUtil156.getType() != HitResult.Type.BLOCK) break block16;
                                }
                                catch (NoSuchElementException EnumHolder136) {
                                    throw new NoSuchElementException();
                                }
                                ReflectionUtil156 = var21_16;
                            }
                            catch (NoSuchElementException EnumHolder137) {
                                throw new NoSuchElementException();
                            }
                        }
                        try {
                            try {
                                try {
                                    try {
                                        ReflectionUtil157 = Intrinsics.areEqual(ReflectionUtil156.getBlockPos(), EnumHolder17);
                                        if (var19_17 == false) break block17;
                                        if (ReflectionUtil157 != 0) break block16;
                                    }
                                    catch (NoSuchElementException RenderUtil08) {
                                        throw new NoSuchElementException();
                                    }
                                    cfr_temp_0 = var22_18 - wallRange * wallRange;
                                    ReflectionUtil157 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                    ItemUtil10 = var19_17;
                                    if (a <= 0) {
                                        if (ItemUtil10 == false) break block17;
                                    }
                                    ** GOTO lbl77
                                }
                                catch (NoSuchElementException v10) {
                                    throw new NoSuchElementException();
                                }
                                if (ReflectionUtil157 <= 0) break block16;
                            }
                            catch (NoSuchElementException v11) {
                                throw new NoSuchElementException();
                            }
                            return true;
                        }
                        catch (NoSuchElementException v12) {
                            throw new NoSuchElementException();
                        }
                    }
                    ReflectionUtil157 = (cfr_tempFixall = var22_18 - range * range) == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                }
                try {
                    ItemUtil10 = var19_17;
lbl77:
                    // WatermarkWidget sources

                    if (ItemUtil10 == false) break block18;
                    if (ReflectionUtil157 <= 0) break block19;
                }
                catch (NoSuchElementException v13) {
                    throw new NoSuchElementException();
                }
                ReflectionUtil157 = 1;
                break block18;
            }
            ReflectionUtil157 = 0;
        }
        return (boolean)ReflectionUtil157;
    }

    public final boolean n(long a10, @NotNull Block b10) {
        boolean bl2;
        block22: {
            block24: {
                block23: {
                    a10 = a ^ a10;
                    CallSite callSite = ReflectionInterop.a("A", (long)1548339765272310834L, (long)a10);
                    Intrinsics.checkNotNullParameter(b10, "b");
                    CallSite callSite2 = callSite;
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
                                                            try {
                                                                bl2 = b10 instanceof BlockWithEntity;
                                                                if (callSite2 == false) break block22;
                                                                if (bl2) break block23;
                                                            }
                                                            catch (NoSuchElementException noSuchElementException) {
                                                                throw new NoSuchElementException();
                                                            }
                                                            bl2 = Intrinsics.areEqual(b10, Blocks.CRAFTING_TABLE);
                                                            if (callSite2 == false) break block22;
                                                        }
                                                        catch (NoSuchElementException noSuchElementException) {
                                                            throw new NoSuchElementException();
                                                        }
                                                        if (bl2) break block23;
                                                    }
                                                    catch (NoSuchElementException noSuchElementException) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    bl2 = b10 instanceof TrapdoorBlock;
                                                    if (callSite2 == false) break block22;
                                                }
                                                catch (NoSuchElementException noSuchElementException) {
                                                    throw new NoSuchElementException();
                                                }
                                                if (bl2) break block23;
                                            }
                                            catch (NoSuchElementException noSuchElementException) {
                                                throw new NoSuchElementException();
                                            }
                                            bl2 = b10 instanceof LeverBlock;
                                            if (callSite2 == false) break block22;
                                        }
                                        catch (NoSuchElementException noSuchElementException) {
                                            throw new NoSuchElementException();
                                        }
                                        if (bl2) break block23;
                                    }
                                    catch (NoSuchElementException noSuchElementException) {
                                        throw new NoSuchElementException();
                                    }
                                    bl2 = b10 instanceof ButtonBlock;
                                    if (callSite2 == false) break block22;
                                }
                                catch (NoSuchElementException noSuchElementException) {
                                    throw new NoSuchElementException();
                                }
                                if (bl2) break block23;
                            }
                            catch (NoSuchElementException noSuchElementException) {
                                throw new NoSuchElementException();
                            }
                            bl2 = b10 instanceof DoorBlock;
                            if (callSite2 == false) break block22;
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                        if (!bl2) break block24;
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                }
                bl2 = true;
                break block22;
            }
            bl2 = false;
        }
        return bl2;
    }

    public final boolean M(@NotNull Vec3d pos, int fov, long a10) {
        double d10;
        block2: {
            block3: {
                long l10 = (a10 = a ^ a10) ^ 0x1AF19FC35DE0L;
                Intrinsics.checkNotNullParameter(pos, (String)((Object)InteractUtil.a("b", (int)24231, (long)(0x3462AFBDFB8331E4L ^ a10))));
                double d11 = pos.getX() - Mc.f(l10).getX();
                double d12 = pos.getZ() - Mc.f(l10).getZ();
                float f10 = MathHelper.wrapDegrees((float)((float)MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(d12, d11)) - 90.0)) - MathHelper.wrapDegrees((float)Mc.f(l10).getYaw())));
                CallSite callSite = ReflectionInterop.a("A", (long)6801442826722459437L, (long)a10);
                try {
                    double d13 = Math.abs((double)f10) - (double)fov;
                    d10 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                    if (callSite == false) break block2;
                    if (d10 > 0) break block3;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
                d10 = 1.0;
                break block2;
            }
            d10 = 0.0;
        }
        return (boolean)d10;
    }

    @NotNull
    public final BlockHitResult Z(@NotNull RaycastContext context, @NotNull BlockPos block, long a10, @NotNull BlockState state) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(context, (String)((Object)InteractUtil.a("b", (int)9442, (long)(0x36F7CE2907D2FD10L ^ a10))));
        Intrinsics.checkNotNullParameter(block, (String)((Object)InteractUtil.a("b", (int)703, (long)(0x51191AC469DB5B66L ^ a10))));
        Intrinsics.checkNotNullParameter(state, (String)((Object)InteractUtil.a("b", (int)9092, (long)(0x448EB1A762C47A44L ^ a10))));
        Object object = BlockView.raycast((Vec3d)context.getStart(), (Vec3d)context.getEnd(), (Object)context, (arg_0, argFixall) -> InteractUtil.S(block, state, arg_0, argFixall), InteractUtil::s);
        Intrinsics.checkNotNullExpressionValue(object, (String)((Object)InteractUtil.a("b", (int)18750, (long)(0x4241142BB97310D3L ^ a10))));
        return (BlockHitResult)object;
    }

    public static BlockHitResult m(InteractUtil ml2, long l10, RaycastContext raycastContext, BlockPos blockPos, BlockState blockState, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x54BCB3669EECL;
        if ((n10 & 4) != 0) {
            BlockState blockState2 = Blocks.OBSIDIAN.getDefaultState();
            Intrinsics.checkNotNullExpressionValue(blockState2, (String)((Object)InteractUtil.a("b", (int)16012, (long)(0x500C56C89E756506L ^ l10))));
            blockState = blockState2;
        }
        return ml2.Z(raycastContext, blockPos, l11, blockState);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final boolean G(@NotNull Entity entity, long a, @NotNull Rotation rotation, float distance, boolean rayTrace) {
        block29: {
            block28: {
                block27: {
                    block24: {
                        block26: {
                            block32: {
                                block33: {
                                    block30: {
                                        block31: {
                                            EnumHolder135 = a = InteractUtil.a ^ a;
                                            Proxy = EnumHolder135 ^ 57961808733636L;
                                            var7_6 = Proxy >>> 32;
                                            var9_7 = (int)(Proxy << 32 >>> 32);
                                            var10_8 = EnumHolder135 ^ 11340231756923L;
                                            var12_9 = EnumHolder135 ^ 107734919488572L;
                                            var14_10 = EnumHolder135 ^ 65400189304085L;
                                            Intrinsics.checkNotNullParameter(entity, (String)InteractUtil.a("b", (int)8098, (long)(412981424655327565L ^ a)));
                                            Intrinsics.checkNotNullParameter(rotation, (String)InteractUtil.a("b", (int)500, (long)(2713738948914577181L ^ a)));
                                            var17_11 = distance;
                                            var19_12 = MathHelper.square((double)var17_11);
                                            var16_13 = ReflectionInterop.a("A", (long)5700024246221470782L, (long)a);
                                            ShaderManager = EntityUtil03.R(var12_9, (Entity)Mc.f(var10_8)).add(0.0, (double)Mc.f(var10_8).getEyeHeight(Mc.f(var10_8).getPose()), 0.0);
                                            Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)InteractUtil.a("b", (int)5303, (long)(3906353161472076369L ^ a)));
                                            var21_14 = ShaderManager;
                                            var22_15 = null;
                                            var23_16 = 0.0;
                                            if (!rayTrace) break block30;
                                            Internal36 = var22_15 = MovementEngine.v.u(distance, rotation.M(), rotation.C(), var7_6, var9_7);
                                            if (a <= 0L) break block31;
                                            ReflectionUtil156 = Internal36.getPos();
                                            if (var16_13 != false) break block32;
                                            var23_16 = ReflectionUtil156.squaredDistanceTo(var21_14);
                                            if (a < 0L) break block33;
                                            Internal36 = var22_15;
                                        }
                                        if (Internal36.getType() != HitResult.Type.MISS) {
                                            var19_12 = var23_16;
                                            var17_11 = Math.sqrt(var23_16);
                                        }
                                        break block33;
                                    }
                                    var22_15 = null;
                                }
                                ReflectionUtil156 = MovementEngine.v.b(rotation.C(), rotation.M());
                            }
                            var25_17 = ReflectionUtil156;
                            EnumHolder136 = var21_14.add(var25_17.x * var17_11, var25_17.y * var17_11, var25_17.z * var17_11);
                            Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)InteractUtil.a("b", (int)28306, (long)(3607694103171534924L ^ a)));
                            var26_18 = EnumHolder136;
                            EnumHolder137 = Mc.f(var10_8).getBoundingBox().stretch(var25_17.multiply(var17_11)).expand(1.0, 1.0, 1.0);
                            Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)InteractUtil.a("b", (int)30489, (long)(2333795276066785786L ^ a)));
                            var27_19 = EnumHolder137;
                            var28_20 = ProjectileUtil.raycast((Entity)((Entity)Mc.f(var10_8)), (Vec3d)var21_14, (Vec3d)var26_18, (Box)var27_19, (Predicate<Entity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, F(net.minecraft.entity.Entity net.minecraft.entity.Entity ), (Lnet/minecraft/entity/Entity;)Z)((Entity)entity), (double)var19_12);
                            try {
                                if (a >= 0L && var28_20 == null) {
                                    return false;
                                }
                            }
                            catch (NoSuchElementException ReflectionUtil157) {
                                throw new NoSuchElementException();
                            }
                            try {
                                block25: {
                                    try {
                                        try {
                                            try {
                                                RenderUtil08 = this;
                                                ItemUtil10 = var22_15;
                                                if (var16_13 != false) break block24;
                                                if (ItemUtil10 == null) break block25;
                                            }
                                            catch (NoSuchElementException v10) {
                                                throw new NoSuchElementException();
                                            }
                                            ItemUtil10 = var28_20;
                                            if (var16_13 != false) break block24;
                                        }
                                        catch (NoSuchElementException v11) {
                                            throw new NoSuchElementException();
                                        }
                                        if (!(ItemUtil10.getPos().squaredDistanceTo(var21_14) < var23_16)) break block26;
                                    }
                                    catch (NoSuchElementException v12) {
                                        throw new NoSuchElementException();
                                    }
                                }
                                ItemUtil10 = (HitResult)var28_20;
                                break block24;
                            }
                            catch (NoSuchElementException v13) {
                                throw new NoSuchElementException();
                            }
                        }
                        ItemUtil10 = var22_15;
                    }
                    var29_21 = RenderUtil08.z(ItemUtil10, var14_10, var21_14, distance);
                    try {
                        try {
                            v14 = var29_21 instanceof EntityHitResult;
                            v15 = var16_13;
                            if (a > 0L) {
                                if (v15 != false) break block27;
                                if (!v14) break block28;
                            }
                            ** GOTO lbl115
                        }
                        catch (NoSuchElementException v16) {
                            throw new NoSuchElementException();
                        }
                        v14 = Intrinsics.areEqual(((EntityHitResult)var29_21).getEntity(), entity);
                    }
                    catch (NoSuchElementException v17) {
                        throw new NoSuchElementException();
                    }
                }
                try {
                    v15 = var16_13;
lbl115:
                    // WatermarkWidget sources

                    if (v15 != false) break block29;
                    if (!v14) break block28;
                }
                catch (NoSuchElementException v18) {
                    throw new NoSuchElementException();
                }
                v14 = true;
                break block29;
            }
            v14 = false;
        }
        try {
            if (a >= 0L && ReflectionInterop.a("A", (long)5739419385954126540L, (long)a) == null) {
                ReflectionInterop.a("A", (int)(++var16_13), (long)5710814841485705029L, (long)a);
            }
        }
        catch (NoSuchElementException v19) {
            throw new NoSuchElementException();
        }
        return v14;
    }

    private final HitResult z(HitResult hitResult, long l10, Vec3d vec3d, float f10) {
        HitResult hitResult2;
        block2: {
            block3: {
                l10 = a ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)-1265623108121784543L, (long)l10);
                try {
                    hitResult2 = hitResult;
                    if (callSite == false) break block2;
                    if (hitResult2.getPos().isInRange((Position)vec3d, (double)f10)) break block3;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
                Vec3d vec3d2 = hitResult.getPos();
                Intrinsics.checkNotNullExpressionValue(vec3d2, (String)((Object)InteractUtil.a("b", (int)15431, (long)(0x4CF18264EC1CE327L ^ l10))));
                Vec3d vec3d3 = vec3d2;
                BlockHitResult blockHitResult = BlockHitResult.createMissed((Vec3d)vec3d3, (Direction)Direction.getFacing((double)(vec3d3.x - vec3d.x), (double)(vec3d3.y - vec3d.y), (double)(vec3d3.z - vec3d.z)), (BlockPos)BlockPos.ofFloored((Position)((Position)vec3d3)));
                Intrinsics.checkNotNullExpressionValue(blockHitResult, (String)((Object)InteractUtil.a("b", (int)8371, (long)(0x462395B7FA317FFDL ^ l10))));
                return (HitResult)blockHitResult;
            }
            hitResult2 = hitResult;
        }
        return hitResult2;
    }

    /*
     * Exception decompiling
     */
    @NotNull
    public final List e(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [3[DOLOOP]], but top level block is 5[WHILELOOP]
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
    @NotNull
    public final Rotation U(char a, int a, int a, @NotNull Direction direction) {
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

    private static final Packet x(BlockHitResult blockHitResult, int n10) {
        return (Packet)new PlayerInteractBlockC2SPacket(Hand.MAIN_HAND, blockHitResult, n10);
    }

    /*
     * Exception decompiling
     */
    private static final Unit G(int var0, EnumHolder58 var1Fixall, BlockHitResult var2_2, EnumHolder86 var3_3, BlockPos var4_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 16[SWITCH]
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
    private static final boolean l(WorldUtil08 sv2) {
        Direction direction;
        Direction directioPhaseWidget;
        block6: {
            long l10 = a ^ 0x72050F55501AL;
            long cfr_ignored_0 = 0x7B3DAA761F8736CBL ^ l10;
            Intrinsics.checkNotNullParameter(sv2, "it");
            int n10 = 0;
            try {
                try {
                    directioPhaseWidget = sv2.O();
                    direction = Direction.UP;
                    if (n10 != 0) break block6;
                    if (directioPhaseWidget == direction) return true;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
                directioPhaseWidget = sv2.O();
                direction = Direction.DOWN;
            }
            catch (NoSuchElementException noSuchElementException) {
                throw new NoSuchElementException();
            }
        }
        try {
            if (directioPhaseWidget != direction) return false;
            return true;
        }
        catch (NoSuchElementException noSuchElementException) {
            throw new NoSuchElementException();
        }
    }

    private static final boolean m(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final boolean f(ArrayList arrayList, WorldUtil08 sv2) {
        boolean bl2;
        block13: {
            Iterable iterable;
            int n10;
            block11: {
                Iterable iterable2;
                block12: {
                    long l10 = a ^ 0x64C68946298CL;
                    Intrinsics.checkNotNullParameter(sv2, "s");
                    iterable2 = arrayList;
                    boolean bl3 = false;
                    n10 = 37;
                    try {
                        try {
                            try {
                                try {
                                    iterable = iterable2;
                                    if (n10 == 0) break block11;
                                    if (!(iterable instanceof Collection)) break block12;
                                }
                                catch (NoSuchElementException noSuchElementException) {
                                    throw new NoSuchElementException();
                                }
                                iterable = (Collection)iterable2;
                                if (n10 == 0) break block11;
                            }
                            catch (NoSuchElementException noSuchElementException) {
                                throw new NoSuchElementException();
                            }
                            if (!iterable.isEmpty()) break block12;
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                        bl2 = false;
                        break block13;
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                }
                iterable = iterable2;
            }
            block8: for (Object t10 : iterable) {
                Entity entity = (Entity)t10;
                boolean bl4 = false;
                double d10 = entity.squaredDistanceTo(sv2.i().toCenterPos().offset(sv2.O(), 0.5)) - 0.5;
                double d11 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                do {
                    if (n10 != 0) {
                        d11 = d11 < 0 ? 1.0 : 0.0;
                    }
                    if (d11 == false) continue block8;
                    boolean bl5 = true;
                } while (n10 == 0);
                break block13;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean i(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final BlockHitResult S(BlockPos blockPos, BlockState blockState, RaycastContext raycastContext, BlockPos blockPos2) {
        BlockHitResult blockHitResult;
        double d10;
        double d11;
        BlockState blockState2;
        long l10 = a ^ 0x30CB2B07235BL;
        long l11 = l10 ^ 0x498EFBDF866L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        try {
            long cfr_ignored_0 = 0x7CF7540D158C37A6L ^ l10;
            Intrinsics.checkNotNullParameter(raycastContext, "rayCastContext");
            long cfr_ignoredFixall = 0x5A63FEB118D2CA1L ^ l10;
            Intrinsics.checkNotNullParameter(blockPos2, "blockPos");
            blockState2 = !blockPos2.equals((Object)blockPos) ? Blocks.AIR.getDefaultState() : blockState;
        }
        catch (NoSuchElementException noSuchElementException) {
            throw new NoSuchElementException();
        }
        BlockState blockState3 = blockState2;
        Intrinsics.checkNotNull(blockState3);
        BlockState blockState4 = blockState3;
        Vec3d vec3d = raycastContext.getStart();
        long cfr_ignored_2 = 0x2808B7601685A00EL ^ l10;
        Intrinsics.checkNotNullExpressionValue(vec3d, "getFrom(...)");
        blockState3 = vec3d;
        Vec3d vec3d2 = raycastContext.getEnd();
        long cfr_ignored_3 = 0x3F5397B0ACA7E72FL ^ l10;
        Intrinsics.checkNotNullExpressionValue(vec3d2, "getTo(...)");
        Vec3d vec3d3 = vec3d2;
        VoxelShape voxelShape = raycastContext.getBlockShape(blockState4, (BlockView)Mc.i((char)n10, n11, (short)n12), blockPos2);
        long cfr_ignored_4 = 0x5AAC548EA623500CL ^ l10;
        Intrinsics.checkNotNullExpressionValue(voxelShape, "getBlockShape(...)");
        VoxelShape voxelShape2 = voxelShape;
        BlockHitResult blockHitResult2 = Mc.i((char)n10, n11, (short)n12).raycastBlock((Vec3d)blockState3, vec3d3, blockPos2, voxelShape2, blockState4);
        VoxelShape voxelShape3 = VoxelShapes.empty();
        long cfr_ignored_5 = 0x14E9DFBC63913DABL ^ l10;
        Intrinsics.checkNotNullExpressionValue(voxelShape3, "empty(...)");
        VoxelShape voxelShape4 = voxelShape3;
        BlockHitResult blockHitResult3 = voxelShape4.raycast((Vec3d)blockState3, vec3d3, blockPos2);
        try {
            d11 = blockHitResult2 == null ? Double.MAX_VALUE : raycastContext.getStart().squaredDistanceTo(blockHitResult2.getPos());
        }
        catch (NoSuchElementException noSuchElementException) {
            throw new NoSuchElementException();
        }
        double d12 = d11;
        try {
            d10 = blockHitResult3 == null ? Double.MAX_VALUE : raycastContext.getStart().squaredDistanceTo(blockHitResult3.getPos());
        }
        catch (NoSuchElementException noSuchElementException) {
            throw new NoSuchElementException();
        }
        double d13 = d10;
        try {
            blockHitResult = d12 <= d13 ? blockHitResult2 : blockHitResult3;
        }
        catch (NoSuchElementException noSuchElementException) {
            throw new NoSuchElementException();
        }
        return blockHitResult;
    }

    private static final BlockHitResult s(RaycastContext raycastContext) {
        long l10 = a ^ 0x71B3730AD378L;
        long cfr_ignored_0 = 0x7B3DA9C063D8B5A9L ^ l10;
        Intrinsics.checkNotNullParameter(raycastContext, "it");
        Vec3d vec3d = raycastContext.getStart().subtract(raycastContext.getEnd());
        long cfr_ignoredFixall = 0x1293CAB3187057DL ^ l10;
        Intrinsics.checkNotNullExpressionValue(vec3d, "subtract(...)");
        Vec3d vec3d2 = vec3d;
        return BlockHitResult.createMissed((Vec3d)raycastContext.getEnd(), (Direction)Direction.getFacing((double)vec3d2.x, (double)vec3d2.y, (double)vec3d2.z), (BlockPos)BlockPos.ofFloored((Position)((Position)raycastContext.getEnd())));
    }

    private static final boolean F(Entity entity, Entity entity2) {
        boolean bl2;
        block8: {
            block7: {
                int n10;
                block6: {
                    long l10 = a ^ 0x7EDF89418B18L;
                    long cfr_ignored_0 = 0x69701026C2070F9BL ^ l10;
                    Intrinsics.checkNotNullParameter(entity2, "it");
                    n10 = 37;
                    try {
                        try {
                            bl2 = entity2.canHit();
                            if (n10 == 0) break block6;
                            if (!bl2) break block7;
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                        bl2 = Intrinsics.areEqual(entity2, entity);
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                }
                try {
                    if (n10 == 0) break block8;
                    if (!bl2) break block7;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
                bl2 = true;
                break block8;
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
                        InteractUtil.a = KeyCombiner.a(1437760316326242514L, 3072095498347289466L, MethodHandles.lookup().lookupClass()).a(78190940494321L);
                        var20 = InteractUtil.a ^ 115828015758144L;
                        InteractUtil.e = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)0, (long)7412109589114759090L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[56];
                        var16_4 = 0;
                        var15_5 = "\u00cbs\u00be5\u00bc\u0090Cp\u00e1P\u007f\u0012\u009f\\\u00c47\u00dc\u00dc\u00d3\u008b]\u00c5b%\u009d;\u0017\u00e1\u00ba\u00b7;\u00a9(\u00fec\u00e5e\u0017\u00ab%\u00f7e\u00c0\u0007\u009a\u00f6jBYC\u0003\u0088Vi\u00aa\u0099\u00d8\u00bf\u00b7l?\u00d5\u00b9\u00ceW\u0016\u0010\u0015\u009b0:\u0016p\u0010oS\u009b\u00cf<\u0087M\u00c5\b\u00ab|b\u0095\u00b1\u0006W d\t\u0004M\u0086tM\u00edF\u000bn\"C\u00c8Ip\u009dP\u0090\u008b\u000e)\u008b\u0086flw\u00cftV\u00cdT\u0010E@\u00d1\u00e8 Oq\u0095I\u007f_\u00bb3\u0095x-\u0010*L\u00b9-\u00b5\n\u00ab&\u00ce%\u00e7T\u00ee\u00c8\u00cc\u00830w\u00e8\u00d4D4\u00a5\u00d7X\u00b3\u00c09\u0086;\u00c4#\u0081\u00a5\u00a9\u00c3\u0091w\u0081\u00c7\u00a7\u00c5A\u00cc\u00048\u0016\u0095\u00d3\u00f7m\u00b5\u001f\u00d6T\u00fb\u009aB\u00d7a\u00cb\u00a4\u00ae\u00a5\u0004\u0018/\u00f5\bU\u0099\u00cf,\u00ce\u00e4\u00c4 \u00f7\u00db\u00a4*lG\u0011GC\u008e\u0019G\u00b6 \u0019\u00f6G\u0083\u00a62b\u00ef\b!\u007f\u00cf\u00cb\u00a7d\u00e4>P\u00e4\u00f5\u00a9\u0086\u00bc\u0096\u00c2E\u0006\u0092\u0088\u00bc\u008aZ\u0018\u0080\u00ae\u00a3\u00e2\u00fcs\u00a9\u00e1v\u00e9\u0094l\u0085\u00f4\u0085\u0089B93tu&7\u00de\u0010\u00d4j0^\u00a7\u00cb\u00a0\u00e3\u0019s\u0000\u00a3\u00d7l\u00bb\u00f7\u0010\u000bq\u00c44\u00d3\u0016\u0013}\u00a2O\u001a\u00e6\u008a\u009a\u0007\u00b8\u0018\u00a6\u00cau\u0013\u00fa\u00f4\u00c5G\u00ca\u00bc\u009a9M\u00f0;\u0004\u00ed\u0082\u00ce=\u001a\u00ef:\u00d5\u0010\fC\u00c5\u00d2\u00d4\u00de\u00d7$AJLOB\u0016`\u00ab\u0010\u00ebh\u0090s\u00bf^\u00be\u001f-'\u00c5)\u0080}\\\u00fe &+\u00a6\u00b4\u0001<T\u00102\u001b\u00e5s~\u0097\u00c8G`\u00aeG\u00c4\u00ac\u00ce[9\u0092\u001e\u00cb\u00e4=\r\u00eb8 \u00d7\u0082<x\u00b36\u0012\u0093q\u001b&5O\u0095t\byi\u009d\u0019\u00eb\u0013\u00dc\u008bHU\u00b0\u0018\u00aa/\u00f7H\u0010ny\u00be\f^%\u0097\u0004\t\u00ed\u00cfIT!K\u00c5(c\u0012K\u008b.\u00ddfU\u009b\u0002\u00df\r\u00d2\u0085\u00e2\u001c+\u00dd\u0086\u00c8\u00ed\u00d0\u00f2\u0013\u0091\u0015\u009e$\u0082<\u00f6\u00f1\u00a4\u00a5\u00d3T\u008at\u00cb~ \u00d6\u00da\u00efR\u009c\u00b5;\u00a6V\u00d837\u00e6\u008e\u00d7\u00b9\u00eaB\u00eb\u00c6W\u00d2\u00f5\u00cc\u00de\u00c7\u00ed\u00a4\u0005.1\u0001(G\u000e\u00bd\u00ab6\u00b6\u00e0\u009f7\u0010\u008a\u0019/\u00c1\u00fd\u00f5\u0099\u0016\u0010,\u0082w&\u00cc\u0005Fk\u000e\u00aeW\u0088i\u00a3\u00c7\u00fc_\u0002\u00a0!\u0092\u0018\u00db\n\u0000\u00c2fZ\u00c8M\u00bd\u0007\u00a6D\u00eb\u00fb\u0089\u00ab\u009b\u00eb\u00b3\u00cc\u0089\u00c3\u009e&\u0010\u008f\u00d5\u0007\u00d6\u00b90\u000bb>\u0081$FH\u0082<6\u0010/\u00fd\u008c\u008c\u00b1\u001e\u00c0\u001c\u0098\u00b5\u0095\u00a1\u00c4b'O \u0087\u0018\u00f1\u00f7Y\u0086\u00bc\u00c5G\u00bc\u000f+\u0084V\b\u00fd\u0005\u00a4\u00c5 -p\u00e6o\u00b4~i\u00a2\u008bI\u00d1\u00b9\u0010\u00ff\u00df(}]\u0081\u00e3E0\u00ad/\u0085W\u00f8\u00b0R\u0018\u00d4\u00a0\u00c7\u00b4\u0002r\u00c7\u00e1\u009c\u00c9S\u0012\u00c4h\u0003\u0081\u00caS_\u00c2\u00e3\u009e^\u0092 \u00ed\u0098\u00b4X\u00d4\u0015\u00c0\u0083wr\u00954`\u00f3\u0090\f\u00a5\u0085\u00c5\u008f\u0080I\u00ed\u00a9\u0081\u00d0\u00bf\\\u001d\u0091\u0092' \u00e1\u00cf\u00dbT3\u00aa\u00b4\u00e7\u00ad\u00b09!\u001d\u0084\u0083\u00d1\u00ed\u00d8\u00ab\u00b4@-\\\u0098\u008dl\u009d\u00cc\u0011\u0095h\u00e2(p\u00ed\u00d57\u00b1\u0013\u0085\u00bf\u00ed\u00ed#C\u00cfu\u00e2\u009div\"\u00e5\u0015&+\u00e3\u00df\u00c8\u00de\u00ef\u00a1C\u001f\u00e0J\u0006o\u00e3\u00d7M\"\u0095(Z\b\u0092\u0001\u00c9\u00f10^&\u00aa\u008a\"\u00d1\u00fa0\u00ec\u00f5\u001d\u00ad\u00c6.\u008c\u008b\u001f\u00f6\u00a9\u00f1\u0012\u00e4F\u00d3\u00ec\u0000\u00fb\u0092\u008e\u00a8W W\u0018\u0001\u00f5_\u001f*\u009d.\u0002\u00ee.\u00b3\u00a0\f)\u0013c-p\u00a2\u00fd\u00ccLp\u008a \tD\u00ea\u0000\u00a7\u00beutq<|G\u0087V\u00ff\u00d6\u00b0Q\u008b]|\u0005}\u009b\u0003\u00c2\u0086\u00c5~\u008d\u0093\u00eb \u007fR\u00faQ\u008a\u001a\u001e\u00fd\u009d\u009c\r\u00a6\u0005\u0016\u001b#6uZ\u00c5\u0093c\u0001\u0091\u009b\u00db\u000f#\u008a\u001f\u0099\u00ca \u00f7\u00dd\u00a2\u00cb\b\u00f7\u00bevc\u00a7\u00e3vO\u00ef\u00f8\u00e9E\u008f\u00cb\u00be\u00e4\u00be\u009f\u00951\r8U\u00e4\u0088\u00c6@0\u009f\u0083f\u00ef\u0096t\u000e\u0000\u00efA\u0084K0\u0006\u00f1\"\u009c\u008b\u00f1\u0013\u00d9/@Dx?\u00b5M\u0017\u0091\u008a\u000eE\u00fe\u008c\u0083\u00ab\u00da\u0087\u00c5\u009b\u00dd\u0005\u00d1\t:\u0085y \u001e(\u0080/\u00e6\u00a1\u00cb7\u0001n0^\u0088[\u00d4\u00ef\u00a5t\u0085{-.\u00fc\u00c2\u00ea\u00ef\u000ezdL\u00efm\u0010\u00aeOu\u00edxU\u0011\u008bS\u0007[\u00a9\u008b\u00df\u00db\u0015(\u009f\u00fe\u001f\u00f7\u00fc-\u008cu\\d\u0015\u001e\u00e3\u0094\u0089\u009fSo&\u009c\f\u0087*k\u0082G)\u00f38\u00db)\u0011\u00df/\b-[\u00b9'$ \u00ae\u00c8\u00b3*.\u00aax8}P\u00d8\u00d9(F[d\r\u00f0\u00f7}\u00e8\u00a5\u00109\u00a5\u00b3o3\u0091Nh\u00a8 \u0001\\&<\u00bb\u00af\u00db\u00d0\u009b`\u00c4\u00c9\u00a8\u0017\u008e\u00aeTy\u00b7\u00ec\u00c1\u00ce\u00bbm\u00deq\u0091\u00d3\u00b4U\u008b\r\u0010J\u008e#\u00af\u00c0\u008f,\u00c4c\u00a5\u00bfE\u00dd\u00ae\u00be?\u0018\u00f3}J\u00b4\u008c\u00e4\u0004G\u00f3\u001ax\u00da\u008e,m\u00fa\u00b1\u00b2\u00b3\u008b\u00f6\u0082<\u00c3\u0018\u0084SY\u0091\b?X\u00c1\u00a0\u0088\u00fd\u008a\u00a7m3\u0098\u00db`\r+\u00b1\u0092v\u0018 \u0094\u000b+)\u00d1i\u00bc\u00f6BU\u00f3\u0011$\u00d0\u00e1\u00a5J\u0091\u000b\u00d2Ta\u0081G\u009f\u00be\u0088\u0007\u0086\u0080\u0004\u008d \u00efD\u00fc\u00ad\u00a8\u00d1\u00df\u00f7_&Bw\u00a3C\u00c0<.K\u00e1g.\u00b2\u00d0\u00e5\u00df\u00eb\u00cb\u001c\u00aa\u0095\u0006\u00b1\u0010\u00df#[\u0081:\u00b0\u0014O\u008f\u0005S\u00f0z\u00ef\u00a9A\u00184\u00c3'\u0013\u00ce.a\u0098\u00ca\u00a3\u00f5\u008eW\u00ca(.\u00cb\u00a5\u000f\u00ee\u00bb\u0085&\u000f\u0010\u00f3m\u00bcA\u00c0\u00ac\u0001\u0007\u0092\u00c0\u00fe\n\u00e0\u00e9\u00b5!\u0010)\u00fd\u0002\u0005JXOYs\u00cd->\u008fI\u00bf%\u0010\\W\u00fb\u00e2E7MU\u0005^\u00f9\u00a4\u00d0\u0099O\u00ea\u0010\u00c3E\r\u0005Q\u00dd\u009a\u0081A~u;\u00bc\u00c7\u0012\u00ea(`\u00a5\u00c0Im\u00ff14\u00f1\u0016\u00bcZ\u0007\u009dC\u008a\u0012\u00d8;\f\u009fW\u0091U|%\u00e6D\u009d\u00f7|\u0006\u00b2J\u00ebN\u008c\u001b\u00c4=\u0010n\u00b4,\u00f1Zq!i\u00e7 6G\u00aa'\u00b5\u00fe";
                        var17_6 = "\u00cbs\u00be5\u00bc\u0090Cp\u00e1P\u007f\u0012\u009f\\\u00c47\u00dc\u00dc\u00d3\u008b]\u00c5b%\u009d;\u0017\u00e1\u00ba\u00b7;\u00a9(\u00fec\u00e5e\u0017\u00ab%\u00f7e\u00c0\u0007\u009a\u00f6jBYC\u0003\u0088Vi\u00aa\u0099\u00d8\u00bf\u00b7l?\u00d5\u00b9\u00ceW\u0016\u0010\u0015\u009b0:\u0016p\u0010oS\u009b\u00cf<\u0087M\u00c5\b\u00ab|b\u0095\u00b1\u0006W d\t\u0004M\u0086tM\u00edF\u000bn\"C\u00c8Ip\u009dP\u0090\u008b\u000e)\u008b\u0086flw\u00cftV\u00cdT\u0010E@\u00d1\u00e8 Oq\u0095I\u007f_\u00bb3\u0095x-\u0010*L\u00b9-\u00b5\n\u00ab&\u00ce%\u00e7T\u00ee\u00c8\u00cc\u00830w\u00e8\u00d4D4\u00a5\u00d7X\u00b3\u00c09\u0086;\u00c4#\u0081\u00a5\u00a9\u00c3\u0091w\u0081\u00c7\u00a7\u00c5A\u00cc\u00048\u0016\u0095\u00d3\u00f7m\u00b5\u001f\u00d6T\u00fb\u009aB\u00d7a\u00cb\u00a4\u00ae\u00a5\u0004\u0018/\u00f5\bU\u0099\u00cf,\u00ce\u00e4\u00c4 \u00f7\u00db\u00a4*lG\u0011GC\u008e\u0019G\u00b6 \u0019\u00f6G\u0083\u00a62b\u00ef\b!\u007f\u00cf\u00cb\u00a7d\u00e4>P\u00e4\u00f5\u00a9\u0086\u00bc\u0096\u00c2E\u0006\u0092\u0088\u00bc\u008aZ\u0018\u0080\u00ae\u00a3\u00e2\u00fcs\u00a9\u00e1v\u00e9\u0094l\u0085\u00f4\u0085\u0089B93tu&7\u00de\u0010\u00d4j0^\u00a7\u00cb\u00a0\u00e3\u0019s\u0000\u00a3\u00d7l\u00bb\u00f7\u0010\u000bq\u00c44\u00d3\u0016\u0013}\u00a2O\u001a\u00e6\u008a\u009a\u0007\u00b8\u0018\u00a6\u00cau\u0013\u00fa\u00f4\u00c5G\u00ca\u00bc\u009a9M\u00f0;\u0004\u00ed\u0082\u00ce=\u001a\u00ef:\u00d5\u0010\fC\u00c5\u00d2\u00d4\u00de\u00d7$AJLOB\u0016`\u00ab\u0010\u00ebh\u0090s\u00bf^\u00be\u001f-'\u00c5)\u0080}\\\u00fe &+\u00a6\u00b4\u0001<T\u00102\u001b\u00e5s~\u0097\u00c8G`\u00aeG\u00c4\u00ac\u00ce[9\u0092\u001e\u00cb\u00e4=\r\u00eb8 \u00d7\u0082<x\u00b36\u0012\u0093q\u001b&5O\u0095t\byi\u009d\u0019\u00eb\u0013\u00dc\u008bHU\u00b0\u0018\u00aa/\u00f7H\u0010ny\u00be\f^%\u0097\u0004\t\u00ed\u00cfIT!K\u00c5(c\u0012K\u008b.\u00ddfU\u009b\u0002\u00df\r\u00d2\u0085\u00e2\u001c+\u00dd\u0086\u00c8\u00ed\u00d0\u00f2\u0013\u0091\u0015\u009e$\u0082<\u00f6\u00f1\u00a4\u00a5\u00d3T\u008at\u00cb~ \u00d6\u00da\u00efR\u009c\u00b5;\u00a6V\u00d837\u00e6\u008e\u00d7\u00b9\u00eaB\u00eb\u00c6W\u00d2\u00f5\u00cc\u00de\u00c7\u00ed\u00a4\u0005.1\u0001(G\u000e\u00bd\u00ab6\u00b6\u00e0\u009f7\u0010\u008a\u0019/\u00c1\u00fd\u00f5\u0099\u0016\u0010,\u0082w&\u00cc\u0005Fk\u000e\u00aeW\u0088i\u00a3\u00c7\u00fc_\u0002\u00a0!\u0092\u0018\u00db\n\u0000\u00c2fZ\u00c8M\u00bd\u0007\u00a6D\u00eb\u00fb\u0089\u00ab\u009b\u00eb\u00b3\u00cc\u0089\u00c3\u009e&\u0010\u008f\u00d5\u0007\u00d6\u00b90\u000bb>\u0081$FH\u0082<6\u0010/\u00fd\u008c\u008c\u00b1\u001e\u00c0\u001c\u0098\u00b5\u0095\u00a1\u00c4b'O \u0087\u0018\u00f1\u00f7Y\u0086\u00bc\u00c5G\u00bc\u000f+\u0084V\b\u00fd\u0005\u00a4\u00c5 -p\u00e6o\u00b4~i\u00a2\u008bI\u00d1\u00b9\u0010\u00ff\u00df(}]\u0081\u00e3E0\u00ad/\u0085W\u00f8\u00b0R\u0018\u00d4\u00a0\u00c7\u00b4\u0002r\u00c7\u00e1\u009c\u00c9S\u0012\u00c4h\u0003\u0081\u00caS_\u00c2\u00e3\u009e^\u0092 \u00ed\u0098\u00b4X\u00d4\u0015\u00c0\u0083wr\u00954`\u00f3\u0090\f\u00a5\u0085\u00c5\u008f\u0080I\u00ed\u00a9\u0081\u00d0\u00bf\\\u001d\u0091\u0092' \u00e1\u00cf\u00dbT3\u00aa\u00b4\u00e7\u00ad\u00b09!\u001d\u0084\u0083\u00d1\u00ed\u00d8\u00ab\u00b4@-\\\u0098\u008dl\u009d\u00cc\u0011\u0095h\u00e2(p\u00ed\u00d57\u00b1\u0013\u0085\u00bf\u00ed\u00ed#C\u00cfu\u00e2\u009div\"\u00e5\u0015&+\u00e3\u00df\u00c8\u00de\u00ef\u00a1C\u001f\u00e0J\u0006o\u00e3\u00d7M\"\u0095(Z\b\u0092\u0001\u00c9\u00f10^&\u00aa\u008a\"\u00d1\u00fa0\u00ec\u00f5\u001d\u00ad\u00c6.\u008c\u008b\u001f\u00f6\u00a9\u00f1\u0012\u00e4F\u00d3\u00ec\u0000\u00fb\u0092\u008e\u00a8W W\u0018\u0001\u00f5_\u001f*\u009d.\u0002\u00ee.\u00b3\u00a0\f)\u0013c-p\u00a2\u00fd\u00ccLp\u008a \tD\u00ea\u0000\u00a7\u00beutq<|G\u0087V\u00ff\u00d6\u00b0Q\u008b]|\u0005}\u009b\u0003\u00c2\u0086\u00c5~\u008d\u0093\u00eb \u007fR\u00faQ\u008a\u001a\u001e\u00fd\u009d\u009c\r\u00a6\u0005\u0016\u001b#6uZ\u00c5\u0093c\u0001\u0091\u009b\u00db\u000f#\u008a\u001f\u0099\u00ca \u00f7\u00dd\u00a2\u00cb\b\u00f7\u00bevc\u00a7\u00e3vO\u00ef\u00f8\u00e9E\u008f\u00cb\u00be\u00e4\u00be\u009f\u00951\r8U\u00e4\u0088\u00c6@0\u009f\u0083f\u00ef\u0096t\u000e\u0000\u00efA\u0084K0\u0006\u00f1\"\u009c\u008b\u00f1\u0013\u00d9/@Dx?\u00b5M\u0017\u0091\u008a\u000eE\u00fe\u008c\u0083\u00ab\u00da\u0087\u00c5\u009b\u00dd\u0005\u00d1\t:\u0085y \u001e(\u0080/\u00e6\u00a1\u00cb7\u0001n0^\u0088[\u00d4\u00ef\u00a5t\u0085{-.\u00fc\u00c2\u00ea\u00ef\u000ezdL\u00efm\u0010\u00aeOu\u00edxU\u0011\u008bS\u0007[\u00a9\u008b\u00df\u00db\u0015(\u009f\u00fe\u001f\u00f7\u00fc-\u008cu\\d\u0015\u001e\u00e3\u0094\u0089\u009fSo&\u009c\f\u0087*k\u0082G)\u00f38\u00db)\u0011\u00df/\b-[\u00b9'$ \u00ae\u00c8\u00b3*.\u00aax8}P\u00d8\u00d9(F[d\r\u00f0\u00f7}\u00e8\u00a5\u00109\u00a5\u00b3o3\u0091Nh\u00a8 \u0001\\&<\u00bb\u00af\u00db\u00d0\u009b`\u00c4\u00c9\u00a8\u0017\u008e\u00aeTy\u00b7\u00ec\u00c1\u00ce\u00bbm\u00deq\u0091\u00d3\u00b4U\u008b\r\u0010J\u008e#\u00af\u00c0\u008f,\u00c4c\u00a5\u00bfE\u00dd\u00ae\u00be?\u0018\u00f3}J\u00b4\u008c\u00e4\u0004G\u00f3\u001ax\u00da\u008e,m\u00fa\u00b1\u00b2\u00b3\u008b\u00f6\u0082<\u00c3\u0018\u0084SY\u0091\b?X\u00c1\u00a0\u0088\u00fd\u008a\u00a7m3\u0098\u00db`\r+\u00b1\u0092v\u0018 \u0094\u000b+)\u00d1i\u00bc\u00f6BU\u00f3\u0011$\u00d0\u00e1\u00a5J\u0091\u000b\u00d2Ta\u0081G\u009f\u00be\u0088\u0007\u0086\u0080\u0004\u008d \u00efD\u00fc\u00ad\u00a8\u00d1\u00df\u00f7_&Bw\u00a3C\u00c0<.K\u00e1g.\u00b2\u00d0\u00e5\u00df\u00eb\u00cb\u001c\u00aa\u0095\u0006\u00b1\u0010\u00df#[\u0081:\u00b0\u0014O\u008f\u0005S\u00f0z\u00ef\u00a9A\u00184\u00c3'\u0013\u00ce.a\u0098\u00ca\u00a3\u00f5\u008eW\u00ca(.\u00cb\u00a5\u000f\u00ee\u00bb\u0085&\u000f\u0010\u00f3m\u00bcA\u00c0\u00ac\u0001\u0007\u0092\u00c0\u00fe\n\u00e0\u00e9\u00b5!\u0010)\u00fd\u0002\u0005JXOYs\u00cd->\u008fI\u00bf%\u0010\\W\u00fb\u00e2E7MU\u0005^\u00f9\u00a4\u00d0\u0099O\u00ea\u0010\u00c3E\r\u0005Q\u00dd\u009a\u0081A~u;\u00bc\u00c7\u0012\u00ea(`\u00a5\u00c0Im\u00ff14\u00f1\u0016\u00bcZ\u0007\u009dC\u008a\u0012\u00d8;\f\u009fW\u0091U|%\u00e6D\u009d\u00f7|\u0006\u00b2J\u00ebN\u008c\u001b\u00c4=\u0010n\u00b4,\u00f1Zq!i\u00e7 6G\u00aa'\u00b5\u00fe".length();
                        var14_7 = 32;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = InteractUtil.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0002\u00ca\u0094n\u00d1\u008b\u0019\b\u0080\u00dds\u00ee=p\u00be4i\u00fd\u00b6\"\u001f`\u00a7\u00dc\u0010CY\u0083bVdw\u00b9\u00b9\u008b\u00f31\u0013\u00b9\u00dcN";
                            var17_6 = "\u0002\u00ca\u0094n\u00d1\u008b\u0019\b\u0080\u00dds\u00ee=p\u00be4i\u00fd\u00b6\"\u001f`\u00a7\u00dc\u0010CY\u0083bVdw\u00b9\u00b9\u008b\u00f31\u0013\u00b9\u00dcN".length();
                            var14_7 = 24;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = InteractUtil.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl52:
                        // 1 sources

                        ** continue;
                    }
                }
                InteractUtil.c = var18_3;
                InteractUtil.d = new String[56];
                InteractUtil.h = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[9];
                var3_13 = 0;
                var4_14 = "'\u00be\u00f3\u0097x?\u00cb\u00d0$\u0081\u009b\u00bf\u00a0\u0089\u0091\u00fb\u001f\u00a6b\u00e4\u00ad\u0085\u00a1\u00f5\u0092\u00c7B\u001a\u00bbd&F\u00c8jEr\u00dfS\n3t \u00cb\u00d8=\u0091\u0014\u00d0\u00f0w:\u00c4}\u0093\u0096 ";
                var5_15 = "'\u00be\u00f3\u0097x?\u00cb\u00d0$\u0081\u009b\u00bf\u00a0\u0089\u0091\u00fb\u001f\u00a6b\u00e4\u00ad\u0085\u00a1\u00f5\u0092\u00c7B\u001a\u00bbd&F\u00c8jEr\u00dfS\n3t \u00cb\u00d8=\u0091\u0014\u00d0\u00f0w:\u00c4}\u0093\u0096 ".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl79:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u001b\u00006\u00a5\u00d80\u00cf]\u00a8k\u00df\u001e>ftR";
                    var5_15 = "\u001b\u00006\u00a5\u00d80\u00cf]\u00a8k\u00df\u001e>ftR".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl92:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl105:
                // 1 sources

                ** continue;
            }
        }
        InteractUtil.f = var6_12;
        InteractUtil.g = new Integer[9];
        InteractUtil.j = new InteractUtil();
        2123674490159740278L ^ var20;
        var22_20 = new Pair[]{TuplesKt.AutoArmor(Direction.UP, new BlockPos(0, -1, 0)), TuplesKt.AutoArmor(Direction.DOWN, new BlockPos(0, 1, 0)), TuplesKt.AutoArmor(Direction.EAST, new BlockPos(-1, 0, 0)), TuplesKt.AutoArmor(Direction.WEST, new BlockPos(1, 0, 0)), TuplesKt.AutoArmor(Direction.NORTH, new BlockPos(0, 0, 1)), TuplesKt.AutoArmor(Direction.SOUTH, new BlockPos(0, 0, -1))};
        InteractUtil.b = MapsKt.mapOf(var22_20);
        InteractUtil.G = new LinkedHashMap<K, V>();
        v15 = Vec3d.ZERO;
        9106163607754126096L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v15, "ZERO");
        InteractUtil.L = v15;
    }

    public static void v(int n10) {
        w = n10;
    }

    public static int U() {
        return w;
    }

    public static int t() {
        int n10 = InteractUtil.U();
        try {
            if (n10 == 0) {
                return 24;
            }
        }
        catch (NoSuchElementException noSuchElementException) {
            throw InteractUtil.a(noSuchElementException);
        }
        return 0;
    }

    private static NoSuchElementException a(NoSuchElementException noSuchElementException) {
        return noSuchElementException;
    }

    private static String a(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3087;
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
                throw new RuntimeException("su/catlean/InteractUtil", exception);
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
            InteractUtil.d[n11] = InteractUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = InteractUtil.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/InteractUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7F34;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/InteractUtil", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            InteractUtil.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = InteractUtil.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/InteractUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(InteractUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(InteractUtil.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

