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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.TerrainCacheService;
import su.catlean.ItemUtil;
import su.catlean.CrystalConfigState;
import su.catlean.EntityUtil16;
import su.catlean.EntityUtil19;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.MoveFix;
import su.catlean.AntiKnockBack;
import su.catlean.LambdaFn17;
import su.catlean.DamageComparatorResult;
import su.catlean.InteractUtil;
import su.catlean.AutoCrystal;
import su.catlean.DamageData;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil140;
import su.catlean.EntityUtil30;

public final class RayTraceUtil {
    private static final double r = 0.05;
    private static final double t = 0.95;
    private static final double f = 0.5;
    @NotNull
    private static final Map O;
    @NotNull
    private static final List z;
    private static String[] J;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] g;
    private static final Map h;

    @NotNull
    public static final Map c() {
        return O;
    }

    @NotNull
    public static final List i() {
        return z;
    }

    @Nullable
    public static final DamageData S(int a10, @NotNull AutoCrystal $this$calcPosition, @NotNull CrystalConfigState configState, long a11) {
        long l10;
        long l11 = l10 = ((long)a10 << 32 | a11 << 32 >>> 32) ^ a;
        long l12 = l11 ^ 0x55ABA1D2CFE7L;
        long l13 = l11 ^ 0x16869ABB7329L;
        Intrinsics.checkNotNullParameter($this$calcPosition, (String)((Object)RayTraceUtil.a("t", (int)9550, (long)(0x6FA2F40FCC8297BBL ^ l10))));
        Intrinsics.checkNotNullParameter(configState, (String)((Object)RayTraceUtil.a("t", (int)8834, (long)(0x269682FB56B71067L ^ l10))));
        boolean bl2 = false;
        long l14 = Mc.Z();
        boolean bl3 = false;
        Pair<DamageData, Long> pair = TuplesKt.AutoArmor(EntityUtil30.y(configState, l12, RayTraceUtil.L($this$calcPosition, l13, configState, false, false, (int)RayTraceUtil.b("v", (int)2278, (long)(0x6B1C53CEA8DC2F8AL ^ l10)), null)), Mc.Z() - l14);
        DamageData pk2 = pair.component1();
        l14 = ((Number)pair.component2()).longValue();
        $this$calcPosition.L(l14);
        return pk2;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public static final BlockHitResult t(int a, int a, @NotNull AutoCrystal $this$calcBasePosition, short a, boolean onlyNoPositions, boolean sponges) {
        block44: {
            block43: {
                block42: {
                    block41: {
                        block40: {
                            block37: {
                                block38: {
                                    block39: {
                                        block36: {
                                            block35: {
                                                EnumHolder135 = var6_6 = ((long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48) ^ RayTraceUtil.a;
                                                var8_7 = EnumHolder135 ^ 109610044866423L;
                                                var10_8 = EnumHolder135 ^ 4670706934646L;
                                                var12_9 = EnumHolder135 ^ 98972062420090L;
                                                Intrinsics.checkNotNullParameter($this$calcBasePosition, (String)RayTraceUtil.a("t", (int)9550, (long)(8044173969953372970L ^ var6_6)));
                                                var15_10 = 0.0f;
                                                var16_11 = 0.0f;
                                                var14_12 = ReflectionInterop.a("A", (long)3754171435360452354L, (long)var6_6);
                                                var17_13 = $this$calcBasePosition.m(var8_7);
                                                try {
                                                    if (var14_12 != null) break block35;
                                                    Proxy = EntityUtil30.y(var17_13, var10_8, RayTraceUtil.E($this$calcBasePosition, var17_13, var12_9, false, sponges));
                                                    if (Proxy == null) break block35;
                                                }
                                                catch (NoSuchElementException ShaderManager) {
                                                    throw new NoSuchElementException();
                                                }
                                                var20_15 = var19_14 = Proxy;
                                                var21_16 = false;
                                                var16_11 = var20_15.R().e();
                                            }
                                            try {
                                                try {
                                                    Internal36 = onlyNoPositions;
                                                    ReflectionUtil156 = var14_12;
                                                    if (a >= 0) {
                                                        if (ReflectionUtil156 != null) break block36;
                                                        if (!Internal36) break block37;
                                                    }
                                                    ** GOTO lbl48
                                                }
                                                catch (NoSuchElementException EnumHolder136) {
                                                    throw new NoSuchElementException();
                                                }
                                                cfr_temp_0 = var16_11 - 0.0f;
                                                Internal36 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                            }
                                            catch (NoSuchElementException EnumHolder137) {
                                                throw new NoSuchElementException();
                                            }
                                        }
                                        try {
                                            ReflectionUtil156 = var14_12;
lbl48:
                                            // WatermarkWidget sources

                                            if (ReflectionUtil156 != null) break block38;
                                            if (Internal36) break block39;
                                        }
                                        catch (NoSuchElementException ReflectionUtil157) {
                                            throw new NoSuchElementException();
                                        }
                                        Internal36 = true;
                                        break block38;
                                    }
                                    Internal36 = false;
                                }
                                try {
                                    if (!Internal36) {
                                        return null;
                                    }
                                }
                                catch (NoSuchElementException RenderUtil08) {
                                    throw new NoSuchElementException();
                                }
                            }
                            ItemUtil10 = EntityUtil30.y(var17_13, var10_8, RayTraceUtil.E($this$calcBasePosition, var17_13, var12_9, true, sponges));
                            if (ItemUtil10 != null) {
                                var22_18 = var21_17 = ItemUtil10;
                                var23_19 = false;
                                var15_10 = var22_18.R().e();
                                v10 = (BlockHitResult)var21_17.C();
                            } else {
                                v10 = null;
                            }
                            var18_20 = v10;
                            try {
                                try {
                                    try {
                                        v11 = var15_10;
                                        v12 /* !! */  = var14_12;
                                        if (a > 0) {
                                            if (v12 /* !! */  != null) break block40;
                                            v12 /* !! */  = $this$calcBasePosition.A8().get();
                                        }
                                        if ((v13 = (DamageData)v12 /* !! */ ) == null) break block40;
                                    }
                                    catch (NoSuchElementException v14) {
                                        throw new NoSuchElementException();
                                    }
                                    if ((v13 = v13.R()) == null) break block40;
                                }
                                catch (NoSuchElementException v15) {
                                    throw new NoSuchElementException();
                                }
                                v16 = v13.e();
                                break block41;
                            }
                            catch (NoSuchElementException v17) {
                                throw new NoSuchElementException();
                            }
                        }
                        v16 = 0.0f;
                    }
                    try {
                        try {
                            cfr_tempFixall = v11 - v16;
                            v18 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                            v19 = var14_12;
                            if (a < 0) ** GOTO lbl132
                            if (v19 != null) break block42;
                            if (v18 > 0) {
                            }
                            ** GOTO lbl150
                        }
                        catch (NoSuchElementException v20) {
                            throw new NoSuchElementException();
                        }
                        v18 = var16_11 == var15_10 ? 0 : (var16_11 > var15_10 ? 1 : -1);
                    }
                    catch (NoSuchElementException v21) {
                        throw new NoSuchElementException();
                    }
                }
                try {
                    try {
                        if (a <= 0) break block43;
                        v19 = var14_12;
lbl132:
                        // WatermarkWidget sources

                        if (v19 != null) break block43;
                        if (v18 < 0) {
                        }
                        ** GOTO lbl150
                    }
                    catch (NoSuchElementException v22) {
                        throw new NoSuchElementException();
                    }
                    cfr_temp_2 = Math.abs(var15_10 - var16_11) - 1.0f;
                    v18 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                }
                catch (NoSuchElementException v23) {
                    throw new NoSuchElementException();
                }
            }
            try {
                if (v18 > 0) break block44;
lbl150:
                // 3 sources

                return null;
            }
            catch (NoSuchElementException v24) {
                throw new NoSuchElementException();
            }
        }
        return var18_20;
    }

    private static final List E(AutoCrystal o62, CrystalConfigState ej2, long l10, boolean bl2, boolean bl3) {
        List list;
        block8: {
            Collection collection;
            block9: {
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x5B508D1E962CL;
                long l13 = l11 ^ 0x33AF47C595CBL;
                long l14 = l11 ^ 0x93079021BD6L;
                BlockPos blockPos = BlockPos.ofFloored((Position)((Position)Mc.f(l12).getEyePos()));
                Intrinsics.checkNotNullExpressionValue(blockPos, (String)((Object)RayTraceUtil.a("t", (int)8857, (long)(0x2805814EAD169DC3L ^ l10))));
                BlockPos blockPos2 = blockPos;
                Vec3d vec3d = EntityUtil19.Y.x(l14, (PlayerEntity)Mc.f(l12), 1);
                int n10 = (int)Math.ceil(ej2.F());
                IntRange intRange = new IntRange(blockPos2.getX() - n10, blockPos2.getX() + n10);
                IntRange intRange2 = new IntRange(blockPos2.getY() - n10, blockPos2.getY() + n10);
                IntRange intRange3 = new IntRange(blockPos2.getZ() - n10, blockPos2.getZ() + n10);
                Iterable iterable = intRange;
                boolean bl4 = false;
                Iterable iterable2 = iterable;
                Collection collectioPhaseWidget = new ArrayList();
                boolean bl5 = false;
                CallSite callSite = ReflectionInterop.a("A", (long)-7694909424615465427L, (long)l10);
                Iterator iterator2 = iterable2.iterator();
                block2: while (true) {
                    Iterator iterator3 = iterator2;
                    block3: while (iterator3.hasNext()) {
                        int n11;
                        int n12 = n11 = ((IntIterator)iterator2).nextInt();
                        boolean bl6 = false;
                        Iterable iterable3 = intRange2;
                        boolean bl7 = false;
                        Iterable iterable4 = iterable3;
                        list = new ArrayList();
                        if (l10 <= 0L) break block8;
                        collection = list;
                        if (callSite != null) break block9;
                        Collection collection3 = collection;
                        boolean bl8 = false;
                        Iterator iterator4 = iterable4.iterator();
                        while (iterator4.hasNext()) {
                            Collection collection4;
                            block10: {
                                int n13;
                                int n14 = n13 = ((IntIterator)iterator4).nextInt();
                                boolean bl9 = false;
                                Iterable iterable5 = intRange3;
                                boolean bl10 = false;
                                Iterable iterable6 = iterable5;
                                collection4 = new ArrayList();
                                boolean bl11 = false;
                                Iterable iterable7 = iterable6;
                                boolean bl12 = false;
                                iterator3 = iterable7.iterator();
                                if (callSite != null) continue block3;
                                Iterator iterator5 = iterator3;
                                while (iterator5.hasNext()) {
                                    block11: {
                                        DamageData pk2;
                                        int n15;
                                        int n16 = n15 = ((IntIterator)iterator5).nextInt();
                                        boolean bl13 = false;
                                        int n17 = n16;
                                        boolean bl14 = false;
                                        try {
                                            if (callSite != null) break block10;
                                            pk2 = RayTraceUtil.X(o62, new BlockPos(n12, n14, n17), l13, vec3d, ej2, bl2, bl3);
                                            if (pk2 == null) break block11;
                                        }
                                        catch (NoSuchElementException noSuchElementException) {
                                            throw new NoSuchElementException();
                                        }
                                        DamageData pk3 = pk2;
                                        boolean bl15 = false;
                                        collection4.add(pk3);
                                    }
                                    if (callSite == null) continue;
                                    break;
                                }
                                if (l10 > 0L) {
                                    // empty if block
                                }
                            }
                            Iterable iterable8 = (List)collection4;
                            CollectionsKt.addAll(collection3, iterable8);
                            if (callSite == null) continue;
                            break;
                        }
                        Iterable iterable9 = (List)collection3;
                        CollectionsKt.addAll(collectioPhaseWidget, iterable9);
                        if (l10 >= 0L && callSite == null) continue block2;
                    }
                    break;
                }
                collection = collectioPhaseWidget;
                if (l10 > 0L) {
                    // empty if block
                }
            }
            list = (List)collection;
        }
        return list;
    }

    /*
     * WARNING - void declaration
     */
    static List L(AutoCrystal o62, long l10, CrystalConfigState ej2, boolean bl2, boolean bl3, int n10, Object object) {
        boolean bl4;
        long l11;
        block7: {
            boolean bl5;
            block6: {
                CallSite callSite;
                block4: {
                    void var6_6;
                    block5: {
                        l11 = (l10 = a ^ l10) ^ 0x8B020D4FE97L;
                        callSite = ReflectionInterop.a("A", (long)5112761728976326127L, (long)l10);
                        try {
                            bl5 = var6_6 & WatermarkWidget;
                            if (callSite != null) break block4;
                            if (!bl5) break block5;
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                        bl2 = false;
                    }
                    bl5 = var6_6 & 4;
                }
                try {
                    if (callSite != null) break block6;
                    if (!bl5) break block7;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
                bl5 = false;
            }
            bl4 = bl5;
        }
        return RayTraceUtil.E(o62, ej2, l11, bl2, bl4);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public static final DamageData X(@NotNull AutoCrystal $this$getPlaceData, @NotNull BlockPos EnumHolder17, long a, @NotNull Vec3d predictedPlayerPos, @NotNull CrystalConfigState configState, boolean basePlace, boolean sponges) {
        block153: {
            block152: {
                block154: {
                    block150: {
                        block151: {
                            block149: {
                                block142: {
                                    block148: {
                                        block143: {
                                            block146: {
                                                block147: {
                                                    block144: {
                                                        block145: {
                                                            block133: {
                                                                block134: {
                                                                    block141: {
                                                                        block139: {
                                                                            block140: {
                                                                                block136: {
                                                                                    block138: {
                                                                                        block137: {
                                                                                            block135: {
                                                                                                block132: {
                                                                                                    block131: {
                                                                                                        block130: {
                                                                                                            block128: {
                                                                                                                block129: {
                                                                                                                    block126: {
                                                                                                                        block127: {
                                                                                                                            block125: {
                                                                                                                                block123: {
                                                                                                                                    block124: {
                                                                                                                                        block121: {
                                                                                                                                            block122: {
                                                                                                                                                EnumHolder135 = a = RayTraceUtil.a ^ a;
                                                                                                                                                var8_7 = EnumHolder135 ^ 8650546903456L;
                                                                                                                                                Proxy = EnumHolder135 ^ 32185456225031L;
                                                                                                                                                var10_8 = (int)(Proxy >>> 48);
                                                                                                                                                var11_9 = (int)(Proxy << 16 >>> 32);
                                                                                                                                                var12_10 = (int)(Proxy << 48 >>> 48);
                                                                                                                                                ShaderManager = EnumHolder135 ^ 74851110936731L;
                                                                                                                                                var13_11 = (int)(ShaderManager >>> 48);
                                                                                                                                                var14_12 = ShaderManager << 16 >>> 16;
                                                                                                                                                var16_13 = EnumHolder135 ^ 73092018050678L;
                                                                                                                                                var18_14 = EnumHolder135 ^ 111694945656869L;
                                                                                                                                                var20_15 = EnumHolder135 ^ 128667934643759L;
                                                                                                                                                Internal36 = EnumHolder135 ^ 92402733148566L;
                                                                                                                                                var22_16 = (int)(Internal36 >>> 32);
                                                                                                                                                var23_17 = (int)(Internal36 << 32 >>> 48);
                                                                                                                                                var24_18 = (int)(Internal36 << 48 >>> 48);
                                                                                                                                                var25_19 = EnumHolder135 ^ 113773198394384L;
                                                                                                                                                ReflectionUtil156 = EnumHolder135 ^ 57209378196461L;
                                                                                                                                                var27_20 = (int)(ReflectionUtil156 >>> 56);
                                                                                                                                                var28_21 = ReflectionUtil156 << 8 >>> 8;
                                                                                                                                                var30_22 = EnumHolder135 ^ 75663921226144L;
                                                                                                                                                var32_23 = EnumHolder135 ^ 58398274074725L;
                                                                                                                                                Intrinsics.checkNotNullParameter($this$getPlaceData, (String)RayTraceUtil.a("t", (int)9550, (long)(8044216424989303451L ^ a)));
                                                                                                                                                EnumHolder136 = ReflectionInterop.a("A", (long)3289904452895106739L, (long)a);
                                                                                                                                                Intrinsics.checkNotNullParameter(EnumHolder17, (String)RayTraceUtil.a("t", (int)26144, (long)(6918145968251658730L ^ a)));
                                                                                                                                                Intrinsics.checkNotNullParameter(predictedPlayerPos, (String)RayTraceUtil.a("t", (int)4700, (long)(3793548264630162846L ^ a)));
                                                                                                                                                var38_24 = EnumHolder136;
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        Intrinsics.checkNotNullParameter(configState, (String)RayTraceUtil.a("t", (int)8834, (long)(2780615168540550471L ^ a)));
                                                                                                                                                        EnumHolder137 = TerrainCacheService.J.o((byte)var27_20, EnumHolder17, var28_21);
                                                                                                                                                        if (var38_24 != null) break block121;
                                                                                                                                                        if (EnumHolder137 == '\u0000') break block122;
                                                                                                                                                    }
                                                                                                                                                    catch (NoSuchElementException ReflectionUtil157) {
                                                                                                                                                        throw new NoSuchElementException();
                                                                                                                                                    }
                                                                                                                                                    return null;
                                                                                                                                                }
                                                                                                                                                catch (NoSuchElementException RenderUtil08) {
                                                                                                                                                    throw new NoSuchElementException();
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            EnumHolder137 = configState.H();
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        if (var38_24 != null) break block123;
                                                                                                                                                        if (EnumHolder137 == '\u0000') break block124;
                                                                                                                                                    }
                                                                                                                                                    catch (NoSuchElementException ItemUtil10) {
                                                                                                                                                        throw new NoSuchElementException();
                                                                                                                                                    }
                                                                                                                                                    EnumHolder137 = (char)RayTraceUtil.P(var22_16, EnumHolder17, var23_17, var24_18, configState.O());
                                                                                                                                                    if (a < 0L || var38_24 != null) break block123;
                                                                                                                                                }
                                                                                                                                                catch (NoSuchElementException v10) {
                                                                                                                                                    throw new NoSuchElementException();
                                                                                                                                                }
                                                                                                                                                if (EnumHolder137 == '\u0000') break block124;
                                                                                                                                            }
                                                                                                                                            catch (NoSuchElementException v11) {
                                                                                                                                                throw new NoSuchElementException();
                                                                                                                                            }
                                                                                                                                            return null;
                                                                                                                                        }
                                                                                                                                        catch (NoSuchElementException v12) {
                                                                                                                                            throw new NoSuchElementException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    EnumHolder137 = (char)((cfr_temp_0 = $this$getPlaceData.W(var30_22, (Entity)configState.O()).distanceTo(EnumHolder17.toCenterPos().add(0.0, 0.5, 0.0)) - 12.0) == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1));
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    if (a <= 0L) break block125;
                                                                                                                                    if (EnumHolder137 > '\u0000') {
                                                                                                                                        return null;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                catch (NoSuchElementException v13) {
                                                                                                                                    throw new NoSuchElementException();
                                                                                                                                }
                                                                                                                                EnumHolder137 = (char)var10_8;
                                                                                                                            }
                                                                                                                            v14 = Mc.i(EnumHolder137, var11_9, (short)var12_10).getBlockState(EnumHolder17);
                                                                                                                            Intrinsics.checkNotNullExpressionValue(v14, (String)RayTraceUtil.a("t", (int)20555, (long)(3243352558096045964L ^ a)));
                                                                                                                            var39_25 = v14;
                                                                                                                            v15 = var39_25.getBlock();
                                                                                                                            Intrinsics.checkNotNullExpressionValue(v15, (String)RayTraceUtil.a("t", (int)2848, (long)(1338807311092681971L ^ a)));
                                                                                                                            var40_26 = v15;
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    v16 = Intrinsics.areEqual(var40_26, Blocks.OBSIDIAN);
                                                                                                                                                    if (var38_24 != null) break block126;
                                                                                                                                                    if (v16 != false) break block127;
                                                                                                                                                }
                                                                                                                                                catch (NoSuchElementException v17) {
                                                                                                                                                    throw new NoSuchElementException();
                                                                                                                                                }
                                                                                                                                                v16 = Intrinsics.areEqual(var40_26, Blocks.BEDROCK);
                                                                                                                                                if (var38_24 != null) break block126;
                                                                                                                                            }
                                                                                                                                            catch (NoSuchElementException v18) {
                                                                                                                                                throw new NoSuchElementException();
                                                                                                                                            }
                                                                                                                                            if (v16 != false) break block127;
                                                                                                                                        }
                                                                                                                                        catch (NoSuchElementException v19) {
                                                                                                                                            throw new NoSuchElementException();
                                                                                                                                        }
                                                                                                                                        v16 = basePlace;
                                                                                                                                        v20 = var38_24;
                                                                                                                                        if (a > 0L) {
                                                                                                                                            if (v20 != null) break block126;
                                                                                                                                        }
                                                                                                                                        ** GOTO lbl157
                                                                                                                                    }
                                                                                                                                    catch (NoSuchElementException v21) {
                                                                                                                                        throw new NoSuchElementException();
                                                                                                                                    }
                                                                                                                                    if (v16 != '\u0000') break block127;
                                                                                                                                }
                                                                                                                                catch (NoSuchElementException v22) {
                                                                                                                                    throw new NoSuchElementException();
                                                                                                                                }
                                                                                                                                return null;
                                                                                                                            }
                                                                                                                            catch (NoSuchElementException v23) {
                                                                                                                                throw new NoSuchElementException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        v16 = basePlace;
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    v20 = var38_24;
lbl157:
                                                                                                                                    // WatermarkWidget sources

                                                                                                                                    if (v20 != null) break block128;
                                                                                                                                    if (v16 == false) break block129;
                                                                                                                                }
                                                                                                                                catch (NoSuchElementException v24) {
                                                                                                                                    throw new NoSuchElementException();
                                                                                                                                }
                                                                                                                                v16 = var39_25.isReplaceable();
                                                                                                                                v25 = var38_24;
                                                                                                                                if (a > 0L) {
                                                                                                                                    if (v25 != null) break block128;
                                                                                                                                }
                                                                                                                                ** GOTO lbl192
                                                                                                                            }
                                                                                                                            catch (NoSuchElementException v26) {
                                                                                                                                throw new NoSuchElementException();
                                                                                                                            }
                                                                                                                            if (v16 != '\u0000') break block129;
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
                                                                                                                v16 = basePlace;
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (a <= 0L) break block130;
                                                                                                                    v25 = var38_24;
lbl192:
                                                                                                                    // WatermarkWidget sources

                                                                                                                    if (v25 != null) break block130;
                                                                                                                    if (v16 == false) break block131;
                                                                                                                }
                                                                                                                catch (NoSuchElementException v29) {
                                                                                                                    throw new NoSuchElementException();
                                                                                                                }
                                                                                                                v16 = (char)LambdaFn17.q.k((char)var13_11, EnumHolder17, var14_12);
                                                                                                            }
                                                                                                            catch (NoSuchElementException v30) {
                                                                                                                throw new NoSuchElementException();
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            if (a < 0L) break block132;
                                                                                                            if (v16 == '\u0000') {
                                                                                                                return null;
                                                                                                            }
                                                                                                        }
                                                                                                        catch (NoSuchElementException v31) {
                                                                                                            throw new NoSuchElementException();
                                                                                                        }
                                                                                                    }
                                                                                                    v16 = (char)var10_8;
                                                                                                }
                                                                                                v32 = Mc.i(v16, var11_9, (short)var12_10).getBlockState(EnumHolder17.up());
                                                                                                Intrinsics.checkNotNullExpressionValue(v32, (String)RayTraceUtil.a("t", (int)895, (long)(827312314627654834L ^ a)));
                                                                                                var41_27 = v32;
                                                                                                var42_28 = false;
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                v33 = configState.G();
                                                                                                                if (var38_24 != null) break block133;
                                                                                                                if (!v33) break block134;
                                                                                                            }
                                                                                                            catch (NoSuchElementException v34) {
                                                                                                                throw new NoSuchElementException();
                                                                                                            }
                                                                                                            v33 = Intrinsics.areEqual(var41_27.getBlock(), Blocks.LAVA);
                                                                                                            v35 = var38_24;
                                                                                                            if (a >= 0L) {
                                                                                                                if (v35 != null) break block135;
                                                                                                            }
                                                                                                            ** GOTO lbl260
                                                                                                        }
                                                                                                        catch (NoSuchElementException v36) {
                                                                                                            throw new NoSuchElementException();
                                                                                                        }
                                                                                                        if (v33) break block136;
                                                                                                    }
                                                                                                    catch (NoSuchElementException v37) {
                                                                                                        throw new NoSuchElementException();
                                                                                                    }
                                                                                                    v33 = Intrinsics.areEqual(var41_27.getBlock(), Blocks.TRIPWIRE);
                                                                                                }
                                                                                                catch (NoSuchElementException v38) {
                                                                                                    throw new NoSuchElementException();
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    v35 = var38_24;
lbl260:
                                                                                                    // WatermarkWidget sources

                                                                                                    if (a >= 0L) {
                                                                                                        if (v35 != null) break block137;
                                                                                                        if (v33) break block136;
                                                                                                    }
                                                                                                    ** GOTO lbl279
                                                                                                }
                                                                                                catch (NoSuchElementException v39) {
                                                                                                    throw new NoSuchElementException();
                                                                                                }
                                                                                                v33 = Intrinsics.areEqual(var41_27.getBlock(), Blocks.REDSTONE_WIRE);
                                                                                            }
                                                                                            catch (NoSuchElementException v40) {
                                                                                                throw new NoSuchElementException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                v35 = var38_24;
lbl279:
                                                                                                // WatermarkWidget sources

                                                                                                if (a > 0L) {
                                                                                                    if (v35 != null) break block138;
                                                                                                    if (v33) break block136;
                                                                                                }
                                                                                                ** GOTO lbl297
                                                                                            }
                                                                                            catch (NoSuchElementException v41) {
                                                                                                throw new NoSuchElementException();
                                                                                            }
                                                                                            v33 = Intrinsics.areEqual(var41_27.getBlock(), Blocks.TORCH);
                                                                                        }
                                                                                        catch (NoSuchElementException v42) {
                                                                                            throw new NoSuchElementException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        v35 = var38_24;
lbl297:
                                                                                        // WatermarkWidget sources

                                                                                        if (a > 0L) {
                                                                                            if (v35 != null) break block133;
                                                                                            if (!v33) break block134;
                                                                                        }
                                                                                        ** GOTO lbl356
                                                                                    }
                                                                                    catch (NoSuchElementException v43) {
                                                                                        throw new NoSuchElementException();
                                                                                    }
                                                                                }
                                                                                var44_29 = new Item[1];
                                                                                Intrinsics.checkNotNullExpressionValue(Items.STRING, (String)RayTraceUtil.a("t", (int)22269, (long)(4168456659299324205L ^ a)));
                                                                                var43_30 = ItemUtil.I.b((Item[])var44_29, var16_13);
                                                                                var45_32 /* !! */  = new Item[1];
                                                                                Intrinsics.checkNotNullExpressionValue(Items.REDSTONE, (String)RayTraceUtil.a("t", (int)32508, (long)(3583861263820126510L ^ a)));
                                                                                var44_29 = ItemUtil.I.b((Item[])var45_32 /* !! */ , var16_13);
                                                                                var46_33 = new Item[1];
                                                                                Intrinsics.checkNotNullExpressionValue(Items.TORCH, (String)RayTraceUtil.a("t", (int)15751, (long)(71016310942612036L ^ a)));
                                                                                var45_32 /* !! */  = ItemUtil.I.b(var46_33, var16_13);
                                                                                try {
                                                                                    try {
                                                                                        v44 = var43_30.y();
                                                                                        if (var38_24 != null) break block139;
                                                                                        if (!v44) break block140;
                                                                                    }
                                                                                    catch (NoSuchElementException v45) {
                                                                                        throw new NoSuchElementException();
                                                                                    }
                                                                                    v46 = var43_30;
                                                                                    break block141;
                                                                                }
                                                                                catch (NoSuchElementException v47) {
                                                                                    throw new NoSuchElementException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                v46 = var44_29;
                                                                                if (var38_24 != null) break block141;
                                                                                v44 = v46.y();
                                                                            }
                                                                            catch (NoSuchElementException v48) {
                                                                                throw new NoSuchElementException();
                                                                            }
                                                                        }
                                                                        v46 = v44 != false ? var44_29 : var45_32 /* !! */ ;
                                                                    }
                                                                    var46_33 = v46;
                                                                    var42_28 = var46_33.y();
                                                                }
                                                                v33 = var41_27.isAir();
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                v35 = var38_24;
lbl356:
                                                                                // WatermarkWidget sources

                                                                                if (v35 != null) break block142;
                                                                                if (v33) break block143;
                                                                            }
                                                                            catch (NoSuchElementException v49) {
                                                                                throw new NoSuchElementException();
                                                                            }
                                                                            v33 = Intrinsics.areEqual(var41_27.getBlock(), Blocks.FIRE);
                                                                            v50 = var38_24;
                                                                            if (a >= 0L) {
                                                                                if (v50 != null) break block144;
                                                                            }
                                                                            ** GOTO lbl399
                                                                        }
                                                                        catch (NoSuchElementException v51) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                        if (!v33) break block145;
                                                                    }
                                                                    catch (NoSuchElementException v52) {
                                                                        throw new NoSuchElementException();
                                                                    }
                                                                    v33 = configState.m();
                                                                    if (var38_24 != null) break block142;
                                                                }
                                                                catch (NoSuchElementException v53) {
                                                                    throw new NoSuchElementException();
                                                                }
                                                                if (v33) break block143;
                                                            }
                                                            catch (NoSuchElementException v54) {
                                                                throw new NoSuchElementException();
                                                            }
                                                        }
                                                        v33 = sponges;
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                v50 = var38_24;
lbl399:
                                                                // WatermarkWidget sources

                                                                if (a >= 0L) {
                                                                    if (v50 != null) break block146;
                                                                    if (!v33) break block147;
                                                                }
                                                                ** GOTO lbl426
                                                            }
                                                            catch (NoSuchElementException v55) {
                                                                throw new NoSuchElementException();
                                                            }
                                                            v33 = Intrinsics.areEqual(var41_27.getBlock(), Blocks.WATER);
                                                            if (var38_24 != null) break block142;
                                                        }
                                                        catch (NoSuchElementException v56) {
                                                            throw new NoSuchElementException();
                                                        }
                                                        if (v33) break block143;
                                                    }
                                                    catch (NoSuchElementException v57) {
                                                        throw new NoSuchElementException();
                                                    }
                                                }
                                                v33 = var42_28;
                                            }
                                            try {
                                                v50 = var38_24;
lbl426:
                                                // WatermarkWidget sources

                                                if (v50 != null) break block142;
                                                if (!v33) break block148;
                                            }
                                            catch (NoSuchElementException v58) {
                                                throw new NoSuchElementException();
                                            }
                                        }
                                        v33 = true;
                                        break block142;
                                    }
                                    v33 = false;
                                }
                                var43_31 = v33;
                                try {
                                    try {
                                        v59 = var43_31;
                                        v60 = var38_24;
                                        if (a < 0L) ** GOTO lbl465
                                        if (v60 != null) break block149;
                                        if (v59) {
                                        }
                                        ** GOTO lbl485
                                    }
                                    catch (NoSuchElementException v61) {
                                        throw new NoSuchElementException();
                                    }
                                    v59 = configState.l();
                                }
                                catch (NoSuchElementException v62) {
                                    throw new NoSuchElementException();
                                }
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            v60 = var38_24;
lbl465:
                                            // WatermarkWidget sources

                                            if (v60 != null) break block150;
                                            if (!v59) break block151;
                                        }
                                        catch (NoSuchElementException v63) {
                                            throw new NoSuchElementException();
                                        }
                                        v59 = Mc.i((char)var10_8, var11_9, (short)var12_10).isAir(EnumHolder17.up(WatermarkWidget));
                                        if (a < 0L || var38_24 != null) break block150;
                                    }
                                    catch (NoSuchElementException v64) {
                                        throw new NoSuchElementException();
                                    }
                                    if (v59) break block151;
                                }
                                catch (NoSuchElementException v65) {
                                    throw new NoSuchElementException();
                                }
lbl485:
                                // WatermarkWidget sources

                                return null;
                            }
                            catch (NoSuchElementException v66) {
                                throw new NoSuchElementException();
                            }
                        }
                        v67 = $this$getPlaceData;
                        v68 = EnumHolder17;
                        if (a < 0L || var38_24 != null) break block154;
                        var34_34 = configState;
                        var35_35 = true;
                        var36_37 = v68;
                        v59 = RayTraceUtil.r(v67, var32_23, var36_37, var35_35, var34_34);
                    }
                    try {
                        if (v59) {
                            return null;
                        }
                    }
                    catch (NoSuchElementException v69) {
                        throw new NoSuchElementException();
                    }
                    v67 = $this$getPlaceData;
                    v68 = EnumHolder17;
                }
                try {
                    if (EntityUtil30.S(v67, v68, configState, var18_14, false, true, basePlace) == null) {
                        return null;
                    }
                }
                catch (NoSuchElementException v70) {
                    throw new NoSuchElementException();
                }
                var44_29 = v71;
                try {
                    try {
                        if (var38_24 != null) break block152;
                        v72 = RayTraceUtil.j(EnumHolder17, configState, basePlace, var8_7);
                        if (v72 != null) break block153;
                    }
                    catch (NoSuchElementException v73) {
                        throw new NoSuchElementException();
                    }
                }
                catch (NoSuchElementException v74) {
                    throw new NoSuchElementException();
                }
            }
            return null;
        }
        var45_32 /* !! */  = v72;
        v75 = var45_32 /* !! */ .getPos();
        Intrinsics.checkNotNullExpressionValue(v75, (String)RayTraceUtil.a("t", (int)31077, (long)(2523572153650642622L ^ a)));
        var34_34 = configState;
        var35_36 = predictedPlayerPos;
        var36_37 = EnumHolder17;
        var37_38 = v75;
        try {
            if (!RayTraceUtil.c(var25_19, var37_38, var36_37, var35_36, var34_34)) {
                return null;
            }
        }
        catch (NoSuchElementException v76) {
            throw new NoSuchElementException();
        }
        return new DamageData(var20_15, var45_32 /* !! */ , (DamageComparatorResult)var44_29);
    }

    /*
     * WARNING - void declaration
     */
    public static DamageData I(AutoCrystal o62, BlockPos blockPos, Vec3d vec3d, CrystalConfigState ej2, boolean bl2, boolean bl3, int n10, long l10, Object object) {
        boolean bl4;
        long l11;
        block7: {
            boolean bl5;
            block6: {
                CallSite callSite;
                block4: {
                    void var6_7;
                    long l12;
                    block5: {
                        l11 = (l12 = a ^ l12) ^ 0x243617E2631L;
                        callSite = ReflectionInterop.a("A", (long)2795610885631438295L, (long)l12);
                        try {
                            bl5 = var6_7 & RayTraceUtil.b("v", (int)19685, (long)(0x2E548E91AA8C55C7L ^ l12));
                            if (callSite != null) break block4;
                            if (!bl5) break block5;
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                        bl2 = false;
                    }
                    bl5 = var6_7 & RayTraceUtil.b("v", (int)6742, (long)(0x71F3945D9FEA0371L ^ l12));
                }
                try {
                    if (callSite != null) break block6;
                    if (!bl5) break block7;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
                bl5 = false;
            }
            bl4 = bl5;
        }
        return RayTraceUtil.X(o62, blockPos, l11, vec3d, ej2, bl2, bl4);
    }

    @Nullable
    public static final BlockHitResult j(@NotNull BlockPos bp2, @NotNull CrystalConfigState configState, boolean basePlace, long a10) {
        BlockHitResult blockHitResult;
        block6: {
            BlockPos blockPos;
            long l10;
            block4: {
                block5: {
                    long l11 = a10 = a ^ a10;
                    long l12 = l11 ^ 0x3DB3D30E7284L;
                    long l13 = l12 >>> 16;
                    int n10 = (int)(l12 << 48 >>> 48);
                    l10 = l11 ^ 0x2347F62A451CL;
                    CallSite callSite = ReflectionInterop.a("A", (long)8745151362519446086L, (long)a10);
                    try {
                        try {
                            blockPos = bp2;
                            if (callSite != null) break block4;
                            Intrinsics.checkNotNullParameter(blockPos, (String)((Object)RayTraceUtil.a("t", (int)32442, (long)(0xB68ED29839AAD83L ^ a10))));
                            Intrinsics.checkNotNullParameter(configState, (String)((Object)RayTraceUtil.a("t", (int)8834, (long)(0x2696A8BCB7DB71B2L ^ a10))));
                            if (!configState.I()) break block5;
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                        blockHitResult = RayTraceUtil.I(l13, bp2, (char)n10, configState, basePlace);
                        break block6;
                    }
                    catch (NoSuchElementException noSuchElementException) {
                        throw new NoSuchElementException();
                    }
                }
                blockPos = bp2;
            }
            blockHitResult = RayTraceUtil.s(l10, blockPos, configState);
        }
        return blockHitResult;
    }

    /*
     * WARNING - void declaration
     */
    public static BlockHitResult N(BlockPos blockPos, long l10, CrystalConfigState ej2, boolean bl2, int n10, Object object) {
        boolean bl3;
        long l11;
        block3: {
            boolean bl4;
            block2: {
                l11 = (l10 = a ^ l10) ^ 0x389A87ED467FL;
                CallSite callSite = ReflectionInterop.a("A", (long)1330578324755503468L, (long)l10);
                try {
                    void var5_5;
                    bl4 = var5_5 & 4;
                    if (callSite != null) break block2;
                    if (!bl4) break block3;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
                bl4 = false;
            }
            bl3 = bl4;
        }
        return RayTraceUtil.j(blockPos, ej2, bl3, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private static final BlockHitResult s(long var0, BlockPos var2Fixall, CrystalConfigState var3_2) {
        block67: {
            block61: {
                block66: {
                    block64: {
                        block65: {
                            block62: {
                                block63: {
                                    block60: {
                                        block53: {
                                            block54: {
                                                block59: {
                                                    block57: {
                                                        block58: {
                                                            block55: {
                                                                block56: {
                                                                    block51: {
                                                                        block52: {
                                                                            EnumHolder135 = var0 = RayTraceUtil.a ^ var0;
                                                                            Proxy = EnumHolder135 ^ 63617731090363L;
                                                                            var4_3 = (int)(Proxy >>> 48);
                                                                            var5_4 = (int)(Proxy << 16 >>> 32);
                                                                            var6_5 = (int)(Proxy << 48 >>> 48);
                                                                            var7_6 = EnumHolder135 ^ 98715440648718L;
                                                                            var9_7 = EnumHolder135 ^ 99319140002202L;
                                                                            var11_8 = EnumHolder135 ^ 53926680685779L;
                                                                            var13_9 = EnumHolder135 ^ 79585756862184L;
                                                                            var15_10 = EnumHolder135 ^ 110113134334827L;
                                                                            var18_11 = var3_2.F();
                                                                            var19_12 = null;
                                                                            var17_13 = ReflectionInterop.a("A", (long)1230663791615007247L, (long)var0);
                                                                            try {
                                                                                try {
                                                                                    ShaderManager = MoveFix.J.Z(var11_8);
                                                                                    if (var17_13 != null) break block51;
                                                                                    if (ShaderManager == 0) break block52;
                                                                                }
                                                                                catch (NoSuchElementException Internal36) {
                                                                                    throw new NoSuchElementException();
                                                                                }
                                                                                ShaderManager = var2Fixall.up().getY();
                                                                                break block51;
                                                                            }
                                                                            catch (NoSuchElementException ReflectionUtil156) {
                                                                                throw new NoSuchElementException();
                                                                            }
                                                                        }
                                                                        ShaderManager = var2Fixall.getY();
                                                                    }
                                                                    var20_14 = ShaderManager;
                                                                    try {
                                                                        cfr_temp_0 = Mc.f((long)var7_6).getEyePos().y - (double)var20_14;
                                                                        EnumHolder136 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                        if (var17_13 != null) break block53;
                                                                        if (EnumHolder136 <= 0) break block54;
                                                                    }
                                                                    catch (NoSuchElementException EnumHolder137) {
                                                                        throw new NoSuchElementException();
                                                                    }
                                                                    var22_15 = RayTraceUtil.z;
                                                                    var23_16 = false;
                                                                    var24_18 = var22_15.iterator();
                                                                    try {
                                                                        try {
                                                                            ReflectionUtil157 = var24_18;
                                                                            if (var17_13 != null) break block55;
                                                                            if (ReflectionUtil157.hasNext()) break block56;
                                                                        }
                                                                        catch (NoSuchElementException RenderUtil08) {
                                                                            throw new NoSuchElementException();
                                                                        }
                                                                        throw new NoSuchElementException();
                                                                    }
                                                                    catch (NoSuchElementException ItemUtil10) {
                                                                        throw new NoSuchElementException();
                                                                    }
                                                                }
                                                                ReflectionUtil157 = var24_18.next();
                                                            }
                                                            var25_20 /* !! */  = ReflectionUtil157;
                                                            try {
                                                                try {
                                                                    v10 = var24_18;
                                                                    if (var17_13 != null) break block57;
                                                                    if (v10.hasNext()) break block58;
                                                                }
                                                                catch (NoSuchElementException v11) {
                                                                    throw new NoSuchElementException();
                                                                }
                                                                v12 = var25_20 /* !! */ ;
                                                                break block59;
                                                            }
                                                            catch (NoSuchElementException v13) {
                                                                throw new NoSuchElementException();
                                                            }
                                                        }
                                                        v10 = var25_20 /* !! */ ;
                                                    }
                                                    var26_21 = (Vec3d)v10;
                                                    var27_24 = false;
                                                    var26_22 = MovementEngine.v.y(new Vec3d((double)var2Fixall.getX() + var26_21.x, (double)var2Fixall.getY() + var26_21.y + 1.0, (double)var2Fixall.getZ() + var26_21.z), var9_7);
                                                    block40: while (true) {
                                                        var27_25 = var24_18.next();
                                                        var28_28 = (Vec3d)var27_25;
                                                        var29_30 = false;
                                                        var28_27 = MovementEngine.v.y(new Vec3d((double)var2Fixall.getX() + var28_28.x, (double)var2Fixall.getY() + var28_28.y + 1.0, (double)var2Fixall.getZ() + var28_28.z), var9_7);
                                                        if (Float.compare(var26_22, var28_27) <= 0) ** GOTO lbl103
                                                        v14 /* !! */  = var27_25;
                                                        block41: while (true) {
                                                            var25_20 /* !! */  = v14 /* !! */ ;
                                                            do {
                                                                var26_22 = var28_27;
lbl103:
                                                                // WatermarkWidget sources

                                                                if (var24_18.hasNext()) continue block40;
                                                                v14 /* !! */  = var17_13;
                                                                if (var0 < 0L) continue block41;
                                                            } while (v14 /* !! */  != null);
                                                            break;
                                                        }
                                                        break;
                                                    }
                                                    v12 = var25_20 /* !! */ ;
                                                }
                                                var21_31 = (Vec3d)v12;
                                                var22_15 = new Vec3d((double)var2Fixall.getX() + var21_31.x, (double)var2Fixall.getY() + 1.0, (double)var2Fixall.getZ() + var21_31.z);
                                                try {
                                                    try {
                                                        cfr_tempFixall = var22_15.squaredDistanceTo(InteractUtil.j.d(var15_10, (Entity)Mc.f(var7_6))) - (double)(var3_2.F() * var3_2.F());
                                                        EnumHolder136 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                        v15 = var17_13;
                                                        if (var0 > 0L) {
                                                            if (v15 != null) break block53;
                                                            if (EnumHolder136 > 0) break block54;
                                                        }
                                                        ** GOTO lbl137
                                                    }
                                                    catch (NoSuchElementException v16) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    return new BlockHitResult((Vec3d)var22_15, Direction.UP, var2Fixall, false);
                                                }
                                                catch (NoSuchElementException v17) {
                                                    throw new NoSuchElementException();
                                                }
                                            }
                                            EnumHolder136 = (cfr_temp_2 = Mc.f((long)var7_6).getEyePos().y - (double)var2Fixall.getY()) == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                        }
                                        try {
                                            try {
                                                v15 = var17_13;
lbl137:
                                                // WatermarkWidget sources

                                                if (v15 != null) break block60;
                                                if (EnumHolder136 >= 0) break block61;
                                            }
                                            catch (NoSuchElementException v18) {
                                                throw new NoSuchElementException();
                                            }
                                            EnumHolder136 = (double)Mc.i((char)var4_3, var5_4, (short)var6_5).isAir(var2Fixall.down());
                                        }
                                        catch (NoSuchElementException v19) {
                                            throw new NoSuchElementException();
                                        }
                                    }
                                    if (EnumHolder136 == false) break block61;
                                    var22_15 = RayTraceUtil.z;
                                    var23_16 = false;
                                    var24_18 = var22_15.iterator();
                                    try {
                                        try {
                                            v20 = var24_18;
                                            if (var17_13 != null) break block62;
                                            if (v20.hasNext()) break block63;
                                        }
                                        catch (NoSuchElementException v21) {
                                            throw new NoSuchElementException();
                                        }
                                        throw new NoSuchElementException();
                                    }
                                    catch (NoSuchElementException v22) {
                                        throw new NoSuchElementException();
                                    }
                                }
                                v20 = var24_18.next();
                            }
                            var25_20 /* !! */  = v20;
                            try {
                                try {
                                    v23 = var24_18;
                                    if (var17_13 != null) break block64;
                                    if (v23.hasNext()) break block65;
                                }
                                catch (NoSuchElementException v24) {
                                    throw new NoSuchElementException();
                                }
                                v25 = var25_20 /* !! */ ;
                                break block66;
                            }
                            catch (NoSuchElementException v26) {
                                throw new NoSuchElementException();
                            }
                        }
                        v23 = var25_20 /* !! */ ;
                    }
                    var26_23 = (Vec3d)v23;
                    var27_26 = false;
                    var26_22 = MovementEngine.v.y(new Vec3d((double)var2Fixall.getX() + var26_23.x, (double)var2Fixall.getY() + var26_23.y, (double)var2Fixall.getZ() + var26_23.z), var9_7);
                    block43: while (true) {
                        var27_25 = var24_18.next();
                        var28_29 = (Vec3d)var27_25;
                        var29_30 = false;
                        var28_27 = MovementEngine.v.y(new Vec3d((double)var2Fixall.getX() + var28_29.x, (double)var2Fixall.getY() + var28_29.y, (double)var2Fixall.getZ() + var28_29.z), var9_7);
                        if (Float.compare(var26_22, var28_27) <= 0) ** GOTO lbl209
                        v27 /* !! */  = var27_25;
                        block44: while (true) {
                            var25_20 /* !! */  = v27 /* !! */ ;
                            do {
                                var26_22 = var28_27;
lbl209:
                                // WatermarkWidget sources

                                if (var24_18.hasNext()) continue block43;
                                v27 /* !! */  = var17_13;
                                if (var0 <= 0L) continue block44;
                            } while (v27 /* !! */  != null);
                            break;
                        }
                        break;
                    }
                    v25 = var25_20 /* !! */ ;
                }
                var21_31 = (Vec3d)v25;
                var22_15 = new Vec3d((double)var2Fixall.getX() + var21_31.x, (double)var2Fixall.getY(), (double)var2Fixall.getZ() + var21_31.z);
                try {
                    v28 = var15_10;
                    if (var22_15.squaredDistanceTo(InteractUtil.j.d(v28, (Entity)Mc.f(var7_6))) <= (double)(var3_2.F() * var3_2.F())) {
                        return new BlockHitResult((Vec3d)var22_15, Direction.DOWN, var2Fixall, false);
                    }
                }
                catch (NoSuchElementException v29) {
                    throw new NoSuchElementException();
                }
            }
            var21_31 = InteractUtil.j.k(var13_9, var2Fixall).iterator();
            block46: while (true) {
                v30 = var21_31.hasNext();
                while (v30) {
                    block69: {
                        block68: {
                            var22_15 = (Direction)var21_31.next();
                            try {
                                try {
                                    v31 = var22_15;
                                    if (var0 < 0L || var17_13 != null) break block67;
                                    v32 = Direction.UP;
                                    if (var17_13 != null) break block68;
                                }
                                catch (NoSuchElementException v33) {
                                    throw new NoSuchElementException();
                                }
                                if (v31 == v32) continue block46;
                            }
                            catch (NoSuchElementException v34) {
                                throw new NoSuchElementException();
                            }
                            v35 = var22_15;
                            v32 = Direction.DOWN;
                        }
                        if (v35 == v32) continue block46;
                        var23_17 = new Vec3d((double)var2Fixall.getX() + 0.5 + (double)var22_15.getVector().getX() * 0.5, (double)var2Fixall.getY() + 0.99, (double)var2Fixall.getZ() + 0.5 + (double)var22_15.getVector().getZ() * 0.5);
                        v30 = Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(var2Fixall.offset((Direction)var22_15)).isReplaceable();
                        if (var17_13 != null) continue;
                        if (!v30) continue block46;
                        var24_19 = MovementEngine.v.y(var23_17, var9_7);
                        try {
                            if (var0 <= 0L) break block69;
                            v36 = var18_11;
                            if (var17_13 != null) break block69;
                            if (!(v36 > var24_19)) continue block46;
                        }
                        catch (NoSuchElementException v37) {
                            throw new NoSuchElementException();
                        }
                        var19_12 = var22_15;
                        v36 = var18_11 = var24_19;
                    }
                    if (var17_13 != null) break block46;
                    continue block46;
                }
                break;
            }
            v31 = var19_12;
        }
        try {
            if (v31 == null) {
                return null;
            }
        }
        catch (NoSuchElementException v38) {
            throw new NoSuchElementException();
        }
        v39 = var2Fixall.toCenterPos().add((double)var19_12.getVector().getX() * 0.5, (double)var19_12.getVector().getY() * 0.5, (double)var19_12.getVector().getZ() * 0.5);
        Intrinsics.checkNotNullExpressionValue(v39, (String)RayTraceUtil.a("t", (int)25694, (long)(1310861249216667434L ^ var0)));
        var21_31 = v39;
        return new BlockHitResult(var21_31, (Direction)var19_12, var2Fixall, false);
    }

    /*
     * Exception decompiling
     */
    private static final BlockHitResult I(long var0, BlockPos var2Fixall, char var3_2, CrystalConfigState var4_3, boolean var5_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [15[DOLOOP]], but top level block is 5[TRYBLOCK]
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
    private static final boolean c(long var0, Vec3d var2Fixall, BlockPos var3_2, Vec3d var4_3, CrystalConfigState var5_4) {
        block14: {
            block17: {
                block15: {
                    block16: {
                        block11: {
                            block12: {
                                block13: {
                                    EnumHolder135 = var0 = RayTraceUtil.a ^ var0;
                                    var6_5 = EnumHolder135 ^ 17068901025783L;
                                    var8_6 = EnumHolder135 ^ 122905899044262L;
                                    Proxy = EnumHolder135 ^ 101364692040448L;
                                    var10_7 = (int)(Proxy >>> 48);
                                    var11_8 = (int)(Proxy << 16 >>> 48);
                                    var12_9 = (int)(Proxy << 32 >>> 32);
                                    ShaderManager = ReflectionInterop.a("A", (long)4966736410924781558L, (long)var0);
                                    Internal36 = var4_3.add(0.0, (double)Mc.f(var6_5).getEyeHeight(Mc.f(var6_5).getPose()), 0.0);
                                    Intrinsics.checkNotNullExpressionValue(Internal36, (String)RayTraceUtil.a("t", (int)24784, (long)(378797842525064787L ^ var0)));
                                    var16_10 = Internal36;
                                    var15_11 = ShaderManager;
                                    try {
                                        try {
                                            try {
                                                ReflectionUtil156 = var5_4.I();
                                                if (var15_11 != null) break block11;
                                                if (!ReflectionUtil156) break block12;
                                            }
                                            catch (NoSuchElementException EnumHolder136) {
                                                throw new NoSuchElementException();
                                            }
                                            EnumHolder137 = var3_2.toCenterPos().add(0.0, 0.5, 0.0);
                                            Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)RayTraceUtil.a("t", (int)25694, (long)(1310911557528193747L ^ var0)));
                                            if (EntityUtil16.X.K(EnumHolder137, var5_4, var8_6, var16_10) == null) break block13;
                                        }
                                        catch (NoSuchElementException ReflectionUtil157) {
                                            throw new NoSuchElementException();
                                        }
                                        ReflectionUtil156 = true;
                                        break block14;
                                    }
                                    catch (NoSuchElementException RenderUtil08) {
                                        throw new NoSuchElementException();
                                    }
                                }
                                ReflectionUtil156 = false;
                                break block14;
                            }
                            ReflectionUtil156 = var5_4.U();
                        }
                        try {
                            ItemUtil10 = var15_11;
                            if (var0 >= 0L) {
                                if (ItemUtil10 != null) break block15;
                                if (!ReflectionUtil156) break block16;
                            }
                            ** GOTO lbl69
                        }
                        catch (NoSuchElementException v10) {
                            throw new NoSuchElementException();
                        }
                        v11 = var3_2.toCenterPos().add(0.0, 0.5, 0.0);
                        Intrinsics.checkNotNullExpressionValue(v11, (String)RayTraceUtil.a("t", (int)25694, (long)(1310911557528193747L ^ var0)));
                        var13_12 = var2Fixall;
                        var14_13 = v11;
                        ReflectionUtil156 = ReflectionUtil140.j.m((short)var10_7, var14_13, (short)var11_8, var12_9, var13_12);
                        break block14;
                    }
                    cfr_temp_0 = var16_10.distanceTo(var2Fixall) - (double)var5_4.Z();
                    ReflectionUtil156 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                }
                try {
                    ItemUtil10 = var15_11;
lbl69:
                    // WatermarkWidget sources

                    if (ItemUtil10 != null) break block14;
                    if (ReflectionUtil156 > false) break block17;
                }
                catch (NoSuchElementException v12) {
                    throw new NoSuchElementException();
                }
                ReflectionUtil156 = true;
                break block14;
            }
            ReflectionUtil156 = false;
        }
        return ReflectionUtil156;
    }

    /*
     * Exception decompiling
     */
    public static final boolean r(@NotNull AutoCrystal $this$isPositionBlockedByEntity, long a, @NotNull BlockPos base, boolean calcPhase, @NotNull CrystalConfigState configState) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [109[DOLOOP]], but top level block is 47[TRYBLOCK]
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

    public static final boolean P(int a10, @NotNull BlockPos bp2, int a11, int a12, @NotNull PlayerEntity target) {
        double d10;
        block18: {
            block19: {
                PlayerEntity playerEntity;
                CallSite callSite;
                long l10;
                long l11;
                block16: {
                    block17: {
                        boolean bl2;
                        block14: {
                            block15: {
                                l11 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
                                l10 = l11 ^ 0x57B0BC16563L;
                                Intrinsics.checkNotNullParameter(bp2, (String)((Object)RayTraceUtil.a("t", (int)26144, (long)(0x600270B147142529L ^ l11))));
                                CallSite callSite2 = ReflectionInterop.a("A", (long)-1627111179745942928L, (long)l11);
                                Intrinsics.checkNotNullParameter(target, (String)((Object)RayTraceUtil.a("t", (int)6848, (long)(0xC7592B320AC59CCL ^ l11))));
                                callSite = callSite2;
                                try {
                                    try {
                                        bl2 = target.isUsingItem();
                                        if (callSite != null) break block14;
                                        if (bl2) break block15;
                                    }
                                    catch (NoSuchElementException noSuchElementException) {
                                        throw new NoSuchElementException();
                                    }
                                    return false;
                                }
                                catch (NoSuchElementException noSuchElementException) {
                                    throw new NoSuchElementException();
                                }
                            }
                            try {
                                playerEntity = target;
                                if (callSite != null) break block16;
                                bl2 = Intrinsics.areEqual(playerEntity.getOffHandStack().getItem(), Items.SHIELD);
                            }
                            catch (NoSuchElementException noSuchElementException) {
                                throw new NoSuchElementException();
                            }
                        }
                        try {
                            try {
                                try {
                                    if (bl2) break block17;
                                    playerEntity = target;
                                    if (callSite != null) break block16;
                                }
                                catch (NoSuchElementException noSuchElementException) {
                                    throw new NoSuchElementException();
                                }
                                if (Intrinsics.areEqual(playerEntity.getMainHandStack().getItem(), Items.SHIELD)) break block17;
                            }
                            catch (NoSuchElementException noSuchElementException) {
                                throw new NoSuchElementException();
                            }
                            return false;
                        }
                        catch (NoSuchElementException noSuchElementException) {
                            throw new NoSuchElementException();
                        }
                    }
                    playerEntity = target;
                }
                Vec3d vec3d = playerEntity.getRotationVector(0.0f, target.headYaw);
                Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)RayTraceUtil.a("t", (int)21157, (long)(0x46D8234970C691A6L ^ l11))));
                Vec3d vec3d2 = vec3d;
                Vec3d vec3d3 = bp2.toCenterPos().add(0.0, 0.5, 0.0).relativize(AntiKnockBack.Y.W(l10, (Entity)target));
                Intrinsics.checkNotNullExpressionValue(vec3d3, (String)((Object)RayTraceUtil.a("t", (int)12877, (long)(0x29F4B22DB282F147L ^ l11))));
                Vec3d vec3d4 = vec3d3;
                try {
                    double d11 = new Vec3d(vec3d4.x, 0.0, vec3d4.z).normalize().dotProduct(vec3d2) - 0.0;
                    d10 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                    if (callSite != null) break block18;
                    if (d10 >= 0) break block19;
                }
                catch (NoSuchElementException noSuchElementException) {
                    throw new NoSuchElementException();
                }
                d10 = 1.0;
                break block18;
            }
            d10 = 0.0;
        }
        return (boolean)d10;
    }

    private static final Float e(BlockPos blockPos, Vec3d vec3d) {
        long l10 = a ^ 0x69C3E0D57CE9L;
        long l11 = l10 ^ 0xE29B06B6822L;
        return Float.valueOf(MovementEngine.v.y(new Vec3d((double)blockPos.getX() + vec3d.x, (double)blockPos.getY() + vec3d.y, (double)blockPos.getZ() + vec3d.z), l11));
    }

    private static final Float X(Function1 function1, Object object) {
        return (Float)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        RayTraceUtil.a = KeyCombiner.a(693003697999168167L, 6827361337313784482L, MethodHandles.lookup().lookupClass()).a(137582235930909L);
                        var20 = RayTraceUtil.a ^ 18002577584166L;
                        RayTraceUtil.d = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", null, (long)-2483616655589433891L, (long)var20);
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
                        var18_3 = new String[25];
                        var16_4 = 0;
                        var15_5 = "\u00bfi\u0092\u00a8\u0006\u00e9\u0017\u00deU\u007f\u00f0\u00e3\u00ec\u0096\u00fd\u007f(i\u0000\u0003,\u001e\u00c4\u00ea\u00e6\u00ad\u008f;},E\u0010\u00d4{\u008f\\\u0000\u0098\u00afB\u00e5q\u00df\u00a7M}\u0007\u00f7\u00acOt!\u008f\u00adfB|\u0018s\u009e\u009e\u0006\u00db\u00c9\u00c3\u0081\u00e8\u008d\u00bf%\u00c7`\u001a\u00a4\u0084\u00b7\u00ba\u00ec\u00b3\u0017*\u00ef89\u00f2\u00ae\u00c5G\u0010\u00c4\u00d3\u00e8\n\u0017\u00b3\u0093\u00fbyu5W\u00e2\u0095\u00ac\u00ea\u00c5\u0000W\u0086\u00db\u00b6\u00b9\u0016\u0000I\u001a@ \n0j\u00bf[].Q.\u00e9\n\u009d\u00b3P=\u0081\u00a8V\u00ceO\u008c(\u00c3)\u008daO\u007fB\u001a^.^\u00da\u00e0:(\u00b4\u001a\u00cb\u007f\u00f6m\u009e\u0096c\u0004QQ\u00bfOs\u00ac\f\u00e0\u00e3\u00d0\u0098\u00fb\u0080\u00d2\u00d4 \u001e\u0012P+\u00b3\u00a9\u000b\u0092\u00f3T2\u00bfo\u00d7\u00be_n\u0080nV\u00e45\u0003\u0017mY\u00f8+\u008e\u00dc\u0098f\u0018\u00e9\u00c5v\u00a9\u00a1\u00c9hR\u00a9T\u00a62\u0015d~`\u00bd\u0093\u00a8\u0094p\r\u00ba\u0016 7=\u0015\u0018y;\u000f\u009b\u00cd5egm\u0082\u00cfy\u0081\u00d3\u00ef.\u0016\u00d8~u\u001b\u00aaM?\u00e4J\u00d8\u00d7\u00107w\u00a0\u008ea\u00b4(\u001e\u00c3\u008d\u0097Eg%\u0096+\u0010\u00d7Jj\u00b9T\u00ab\u0082\u0099\u00ea\u00e8\u00b2\u00d4c\u008b\u00c9g PI?\u00d5\u0017\u008d|\u001fP\u00e7\u00df\u00f1]8\u00a0 \u0086)\u009a>\u00cd\u0003\u00c75\u00c9>\u00f8\u00ea\u00ebt`\u0090\u0018JZ\u00b5\u00dc \u00f1\u00a5\u0093t\u00db\u00c5\u00b2\u00a2\u00fc\u0001\u0085\u00c8\u00d8\u00a0\u00da\u00bb\u0097 \u00d5\u0010\u001aa\u00e9\u00fb\u00c5\u00d4\u00dc\u00c4\u0091\u00b2\u00c6\u00b0\u00b2f\"\\\u0018'\u00bcX*<E '\u00a4\u00ae\u00d5[\u00c5\u0002\u001bt\\\u001b\u0007k\f\u00c9-\u00f9(l\u0080HKP\u0005\u00188\u00ca\u0007\u00ab\u00c3\u00ac#\u00ac\u001f|\u00e6^\u00b0%\u00ff\u0012\u00e5g\u0018\u00b0\u001df\u008d\u00c9\u00d1\u0015\u00bc\u00a5h\u00f4\u00e5f\u009d\u0010\u00eb\u0084\u00d5\u0091mQ\u00d6\u00a0\u00bc\u00c7quv\u0094:0\u0018`\u00a9\u00a4\u00bc\u00e3\u000f0\u0002\u009f\u008e\u00e2\u00acs\u0006?\u00fbn\u0012^\u00d2i<\u00b2b <\u00d9\u00cc\u00ac'{z\u00da\u00d5\u00e2\u009a\u001d\u00f3\u00ba\u00c4\u00ab\u00af\u00af{\u0091\u00a4u\u0003\u001c\u00c4\u00a1O\u0085\u0085\u00f2L\u0001\u0010> \u00d2\u00f9\b\u00e5\u0000\u00a8f\u00ce\u0097\u00d8\u00b3\u001cPh\u0010\u00db\u00e2P\u0087C\u00f1Jk\u0084\u00b0}\u009a\u0010\u00ec>\u00cd\u0010\r\u0088\u00d5#1\u000e\u00cf@z5|?\u0080l\u0010|\u0010\u00fb\u00d4[0}H2\u00f5f:\u009b\u00e5*\u00ce\u009d(\u0010br\u0001\u00f9\u00cc\u008al]\u00f9\u00bde9\u0083\u00b2^\u00c8";
                        var17_6 = "\u00bfi\u0092\u00a8\u0006\u00e9\u0017\u00deU\u007f\u00f0\u00e3\u00ec\u0096\u00fd\u007f(i\u0000\u0003,\u001e\u00c4\u00ea\u00e6\u00ad\u008f;},E\u0010\u00d4{\u008f\\\u0000\u0098\u00afB\u00e5q\u00df\u00a7M}\u0007\u00f7\u00acOt!\u008f\u00adfB|\u0018s\u009e\u009e\u0006\u00db\u00c9\u00c3\u0081\u00e8\u008d\u00bf%\u00c7`\u001a\u00a4\u0084\u00b7\u00ba\u00ec\u00b3\u0017*\u00ef89\u00f2\u00ae\u00c5G\u0010\u00c4\u00d3\u00e8\n\u0017\u00b3\u0093\u00fbyu5W\u00e2\u0095\u00ac\u00ea\u00c5\u0000W\u0086\u00db\u00b6\u00b9\u0016\u0000I\u001a@ \n0j\u00bf[].Q.\u00e9\n\u009d\u00b3P=\u0081\u00a8V\u00ceO\u008c(\u00c3)\u008daO\u007fB\u001a^.^\u00da\u00e0:(\u00b4\u001a\u00cb\u007f\u00f6m\u009e\u0096c\u0004QQ\u00bfOs\u00ac\f\u00e0\u00e3\u00d0\u0098\u00fb\u0080\u00d2\u00d4 \u001e\u0012P+\u00b3\u00a9\u000b\u0092\u00f3T2\u00bfo\u00d7\u00be_n\u0080nV\u00e45\u0003\u0017mY\u00f8+\u008e\u00dc\u0098f\u0018\u00e9\u00c5v\u00a9\u00a1\u00c9hR\u00a9T\u00a62\u0015d~`\u00bd\u0093\u00a8\u0094p\r\u00ba\u0016 7=\u0015\u0018y;\u000f\u009b\u00cd5egm\u0082\u00cfy\u0081\u00d3\u00ef.\u0016\u00d8~u\u001b\u00aaM?\u00e4J\u00d8\u00d7\u00107w\u00a0\u008ea\u00b4(\u001e\u00c3\u008d\u0097Eg%\u0096+\u0010\u00d7Jj\u00b9T\u00ab\u0082\u0099\u00ea\u00e8\u00b2\u00d4c\u008b\u00c9g PI?\u00d5\u0017\u008d|\u001fP\u00e7\u00df\u00f1]8\u00a0 \u0086)\u009a>\u00cd\u0003\u00c75\u00c9>\u00f8\u00ea\u00ebt`\u0090\u0018JZ\u00b5\u00dc \u00f1\u00a5\u0093t\u00db\u00c5\u00b2\u00a2\u00fc\u0001\u0085\u00c8\u00d8\u00a0\u00da\u00bb\u0097 \u00d5\u0010\u001aa\u00e9\u00fb\u00c5\u00d4\u00dc\u00c4\u0091\u00b2\u00c6\u00b0\u00b2f\"\\\u0018'\u00bcX*<E '\u00a4\u00ae\u00d5[\u00c5\u0002\u001bt\\\u001b\u0007k\f\u00c9-\u00f9(l\u0080HKP\u0005\u00188\u00ca\u0007\u00ab\u00c3\u00ac#\u00ac\u001f|\u00e6^\u00b0%\u00ff\u0012\u00e5g\u0018\u00b0\u001df\u008d\u00c9\u00d1\u0015\u00bc\u00a5h\u00f4\u00e5f\u009d\u0010\u00eb\u0084\u00d5\u0091mQ\u00d6\u00a0\u00bc\u00c7quv\u0094:0\u0018`\u00a9\u00a4\u00bc\u00e3\u000f0\u0002\u009f\u008e\u00e2\u00acs\u0006?\u00fbn\u0012^\u00d2i<\u00b2b <\u00d9\u00cc\u00ac'{z\u00da\u00d5\u00e2\u009a\u001d\u00f3\u00ba\u00c4\u00ab\u00af\u00af{\u0091\u00a4u\u0003\u001c\u00c4\u00a1O\u0085\u0085\u00f2L\u0001\u0010> \u00d2\u00f9\b\u00e5\u0000\u00a8f\u00ce\u0097\u00d8\u00b3\u001cPh\u0010\u00db\u00e2P\u0087C\u00f1Jk\u0084\u00b0}\u009a\u0010\u00ec>\u00cd\u0010\r\u0088\u00d5#1\u000e\u00cf@z5|?\u0080l\u0010|\u0010\u00fb\u00d4[0}H2\u00f5f:\u009b\u00e5*\u00ce\u009d(\u0010br\u0001\u00f9\u00cc\u008al]\u00f9\u00bde9\u0083\u00b2^\u00c8".length();
                        var14_7 = 16;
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
                            var18_3[var16_4++] = RayTraceUtil.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0093\u00d6\u00e6\u00c3\u00ec2\u00ad\u0093\u001b8\u0081\u00bb\u00f7xz\u0097zE\u00bf\u00890\u00a8)\u00ed\u00e622'\u00a7/>\n(\u00d0\u008b\u00ec\u00ff\\\u00b5\u0096\u00bd\u00b2e?\u00ae\u00b4\u0017\u00d0B\u00a3\u009a\u00ca\u00cf\u00a3?\u00d6\u0004<\u0016o/&\u00be\u00e9M\u00f9\u0086\u0099\u00bd\u00cd\u00e9\u00a68";
                            var17_6 = "\u0093\u00d6\u00e6\u00c3\u00ec2\u00ad\u0093\u001b8\u0081\u00bb\u00f7xz\u0097zE\u00bf\u00890\u00a8)\u00ed\u00e622'\u00a7/>\n(\u00d0\u008b\u00ec\u00ff\\\u00b5\u0096\u00bd\u00b2e?\u00ae\u00b4\u0017\u00d0B\u00a3\u009a\u00ca\u00cf\u00a3?\u00d6\u0004<\u0016o/&\u00be\u00e9M\u00f9\u0086\u0099\u00bd\u00cd\u00e9\u00a68".length();
                            var14_7 = 32;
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
                            var18_3[var16_4++] = RayTraceUtil.a(var19_9).intern();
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
                RayTraceUtil.b = var18_3;
                RayTraceUtil.c = new String[25];
                RayTraceUtil.h = new HashMap<K, V>(13);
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
                var6_12 = new long[14];
                var3_13 = 0;
                var4_14 = "\u0083\u009e\u00a8/\u00a9\u0019\u00ad\u008b]\u00f6O\u0007WA\u0086\u0092\u00f6\u00f7Q\u0018G\u00d5\u00d3+L\u0003\u00d35\u00a3q\u0005\u00ee\u00da\u0094\u00d4\u00b0\u00f2\u00e2E\t\u00eb\u00c7\u008f\u009b<\u0016\u00c8\u00ea\u0005\\\u0014(\u0083;\u00a5\u00beD\u00ed\u0003\u0006\t\u0083\u0083\u00eev\u00db\u00a0\u00e1@^\u00fa`\u0081+\u00cd\u0087,\u00eb\u0004JY\u00b6QFy<i*\u00d6\u00d2^\u00d7V\u00d7u@";
                var5_15 = "\u0083\u009e\u00a8/\u00a9\u0019\u00ad\u008b]\u00f6O\u0007WA\u0086\u0092\u00f6\u00f7Q\u0018G\u00d5\u00d3+L\u0003\u00d35\u00a3q\u0005\u00ee\u00da\u0094\u00d4\u00b0\u00f2\u00e2E\t\u00eb\u00c7\u008f\u009b<\u0016\u00c8\u00ea\u0005\\\u0014(\u0083;\u00a5\u00beD\u00ed\u0003\u0006\t\u0083\u0083\u00eev\u00db\u00a0\u00e1@^\u00fa`\u0081+\u00cd\u0087,\u00eb\u0004JY\u00b6QFy<i*\u00d6\u00d2^\u00d7V\u00d7u@".length();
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
                    var4_14 = "q\u0094&\u00a534\u00850\u00b5\u00bc\u009e(%>\u00d0\u00d7";
                    var5_15 = "q\u0094&\u00a534\u00850\u00b5\u00bc\u009e(%>\u00d0\u00d7".length();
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
        RayTraceUtil.e = var6_12;
        RayTraceUtil.g = new Integer[14];
        5608068484327287858L ^ var20;
        var22_20 = new Pair[14];
        var22_20[0] = TuplesKt.AutoArmor(new Vec3d(0.5, 1.0, 0.5), true);
        var22_20[1] = TuplesKt.AutoArmor(new Vec3d(0.5, 0.0, 0.5), true);
        var22_20[WatermarkWidget] = TuplesKt.AutoArmor(new Vec3d(0.5, 0.5, 0.0), true);
        var22_20[3] = TuplesKt.AutoArmor(new Vec3d(0.5, 0.5, 1.0), true);
        var22_20[4] = TuplesKt.AutoArmor(new Vec3d(0.0, 0.5, 0.5), true);
        var22_20[5] = TuplesKt.AutoArmor(new Vec3d(1.0, 0.5, 0.5), true);
        5697262869367265466L ^ var20;
        var22_20[6] = TuplesKt.AutoArmor(new Vec3d(0.05, 0.05, 0.05), false);
        8454967109456415375L ^ var20;
        var22_20[7] = TuplesKt.AutoArmor(new Vec3d(0.05, 0.05, 0.95), false);
        4836726672364944838L ^ var20;
        var22_20[8] = TuplesKt.AutoArmor(new Vec3d(0.05, 0.95, 0.05), false);
        8850371734445963912L ^ var20;
        var22_20[9] = TuplesKt.AutoArmor(new Vec3d(0.05, 0.95, 0.95), false);
        5292250669260180780L ^ var20;
        var22_20[10] = TuplesKt.AutoArmor(new Vec3d(0.95, 0.05, 0.05), false);
        807302784670397310L ^ var20;
        var22_20[11] = TuplesKt.AutoArmor(new Vec3d(0.95, 0.05, 0.95), false);
        8580487072569695081L ^ var20;
        var22_20[12] = TuplesKt.AutoArmor(new Vec3d(0.95, 0.95, 0.05), false);
        9218228897112483997L ^ var20;
        var22_20[13] = TuplesKt.AutoArmor(new Vec3d(0.95, 0.95, 0.95), false);
        RayTraceUtil.O = MapsKt.mapOf(var22_20);
        1855147574351497444L ^ var20;
        var22_20 = new Vec3d[9];
        var22_20[0] = new Vec3d(0.51, 0.0, 0.49);
        var22_20[1] = new Vec3d(0.05, 0.0, 0.05);
        var22_20[WatermarkWidget] = new Vec3d(0.05, 0.0, 0.95);
        var22_20[3] = new Vec3d(0.95, 0.0, 0.05);
        var22_20[4] = new Vec3d(0.95, 0.0, 0.95);
        var22_20[5] = new Vec3d(0.475, 0.0, 0.95);
        7718152224285125473L ^ var20;
        var22_20[6] = new Vec3d(0.475, 0.0, 0.05);
        2696021703086934003L ^ var20;
        var22_20[7] = new Vec3d(0.95, 0.0, 0.025);
        4836726672364944838L ^ var20;
        var22_20[8] = new Vec3d(0.05, 0.0, 0.475);
        RayTraceUtil.z = CollectionsKt.listOf(var22_20);
    }

    public static void K(String[] stringArray) {
        J = stringArray;
    }

    public static String[] t() {
        return J;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2B7B;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/RayTraceUtil", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = b[n11].getBytes("ISO-8859-1");
            RayTraceUtil.c[n11] = RayTraceUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = RayTraceUtil.a(n10, l10);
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
            throw new RuntimeException("su/catlean/RayTraceUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3EFC;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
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
                throw new RuntimeException("su/catlean/RayTraceUtil", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RayTraceUtil.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = RayTraceUtil.b(n10, l10);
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
            throw new RuntimeException("su/catlean/RayTraceUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RayTraceUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RayTraceUtil.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

