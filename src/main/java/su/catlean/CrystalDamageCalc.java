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

import ReflectionUtil82.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import java.lang.invoke.CallSite;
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
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.DamageUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.Difficulty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.ExcludeFlow;
import su.catlean.ExcludeIndy;
import su.catlean.api.event.events.network.PostTasksProcessEvent;
import su.catlean.ItemUtil03;
import su.catlean.EntityUtil19;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.InteractUtil;
import su.catlean.AutoCrystal;
import su.catlean.Mc;
import su.catlean.EntityUtil31;
import su.catlean.IClientService;

@ExcludeFlow
@ExcludeIndy
public final class CrystalDamageCalc
implements IClientService {
    @NotNull
    public static final CrystalDamageCalc O;
    public static final double A = -1.0E-7;
    @NotNull
    private static final Long2ByteOpenHashMap w;
    @NotNull
    private static final VoxelShape s;
    @Nullable
    private static DamageSource I;
    private static boolean F;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private CrystalDamageCalc() {
    }

    public final boolean C() {
        return F;
    }

    public final void s(boolean bl2) {
        F = bl2;
    }

    @Flow
    private final void i(PostTasksProcessEvent postTasksProcessEvent) {
        w.clear();
    }

    public final float p(@NotNull Vec3d explosionPos, @NotNull PlayerEntity target, int predictTicks, boolean ignoreTerrain, @NotNull List ghost, boolean solid, long a10) {
        double d10;
        Box box;
        long l10;
        long l11;
        block11: {
            Box box2;
            int n10;
            int n11;
            int n12;
            block9: {
                block8: {
                    long l12 = a10 = a ^ a10;
                    long l13 = l12 ^ 0x3D927B9FF55EL;
                    n12 = (int)(l13 >>> 48);
                    n11 = (int)(l13 << 16 >>> 32);
                    n10 = (int)(l13 << 48 >>> 48);
                    l11 = l12 ^ 0x450623BAB667L;
                    l10 = l12 ^ 0x5F1958A63E4FL;
                    long l14 = l12 ^ 0x67D0727E971EL;
                    try {
                        Intrinsics.checkNotNullParameter(explosionPos, (String)((Object)CrystalDamageCalc.a("t", (int)12347, (long)(0x3B640164B9B6C5FEL ^ a10))));
                        Intrinsics.checkNotNullParameter(target, (String)((Object)CrystalDamageCalc.a("t", (int)6050, (long)(0x3E0C035D0BFD6269L ^ a10))));
                        Intrinsics.checkNotNullParameter(ghost, (String)((Object)CrystalDamageCalc.a("t", (int)6386, (long)(0x129BA30494396D32L ^ a10))));
                        if (predictTicks <= 0) break block8;
                        box2 = EntityUtil19.Y.s(target, l14, predictTicks);
                        break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                Box box3 = target.getBoundingBox();
                box2 = box3;
                Intrinsics.checkNotNullExpressionValue(box3, (String)((Object)CrystalDamageCalc.a("t", (int)27055, (long)(0x6DBFD430F2A79C66L ^ a10))));
            }
            box = box2;
            d10 = box.getCenter().add(0.0, -box.getLengthY() / WatermarkWidget.0, 0.0).distanceTo(explosionPos) / 12.0;
            try {
                block10: {
                    try {
                        try {
                            if (Mc.i((char)n12, n11, (short)n10).getDifficulty() == Difficulty.PEACEFUL || d10 > 1.0) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (!target.isCreative()) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                return 0.0f;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return this.G(target, d10, l10, this.c(explosionPos, box, ignoreTerrain, l11, ghost, solid));
    }

    public static float X(CrystalDamageCalc ab2, long l10, Vec3d vec3d, PlayerEntity playerEntity, int n10, boolean bl2, List list, boolean bl3, int n11, Object object) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x4CD132557778L;
        long l13 = l11 ^ 0x79C3ACF0D9C8L;
        if ((n11 & WatermarkWidget) != 0) {
            playerEntity = (PlayerEntity)Mc.f(l12);
        }
        if ((n11 & 4) != 0) {
            n10 = 0;
        }
        if ((n11 & CrystalDamageCalc.b("r", (int)10593, (long)(0x5438DD5FFE52AF59L ^ l10))) != 0) {
            bl2 = false;
        }
        if ((n11 & CrystalDamageCalc.b("r", (int)21886, (long)(0x291C3A7888375344L ^ l10))) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n11 & CrystalDamageCalc.b("r", (int)31942, (long)(0x39ABE7FA6E2E7AF8L ^ l10))) != 0) {
            bl3 = false;
        }
        return ab2.p(vec3d, playerEntity, n10, bl2, list, bl3, l13);
    }

    private final float G(PlayerEntity playerEntity, double d10, long l10, double d11) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0xA101486D54AL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x6A0BC60390FFL;
        long l14 = l11 ^ 0x4F40B74BE63L;
        long l15 = l11 ^ 0x4B49E25E739AL;
        long l16 = l11 ^ 0x1F725309AC36L;
        try {
            if (I == null) {
                I = new DamageSource((RegistryEntry)Mc.i((char)((char)n10), (int)n11, (short)((short)n12)).getDamageSources().registry.getOrThrow(DamageTypes.EXPLOSION), null, null);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        float f10 = this.G(d10, d11);
        if (Mc.i((char)n10, n11, (short)n12).getDifficulty() == Difficulty.EASY) {
            f10 = (float)Math.min((double)f10 / WatermarkWidget.0 + 1.0, (double)f10);
        } else if (Mc.i((char)n10, n11, (short)n12).getDifficulty() == Difficulty.HARD) {
            f10 *= 1.5f;
        }
        LivingEntity livingEntity = (LivingEntity)playerEntity;
        DamageSource damageSource = I;
        Intrinsics.checkNotNull(damageSource);
        float f11 = playerEntity.getArmor();
        EntityAttributeInstance entityAttributeInstance = playerEntity.getAttributeInstance(EntityAttributes.ARMOR_TOUGHNESS);
        Intrinsics.checkNotNull(entityAttributeInstance);
        f10 = DamageUtil.getDamageLeft((LivingEntity)livingEntity, (float)f10, (DamageSource)damageSource, (float)f11, (float)((float)entityAttributeInstance.getValue()));
        if (playerEntity.hasStatusEffect(StatusEffects.RESISTANCE)) {
            CallSite callSite = CrystalDamageCalc.b("r", (int)15576, (long)(0x3231CDEC8AE25D60L ^ l10));
            StatusEffectInstance statusEffectInstance = playerEntity.getStatusEffect(StatusEffects.RESISTANCE);
            Intrinsics.checkNotNull(statusEffectInstance);
            reference var20_13 = callSite - (statusEffectInstance.getAmplifier() + 1) * 5;
            f10 = (float)Math.max((double)(f10 * (float)var20_13 / 25.0f), 0.0);
        }
        if (f10 <= 0.0f) {
            f10 = 0.0f;
        } else {
            float f12;
            block15: {
                float f13;
                block14: {
                    try {
                        try {
                            if (!AutoCrystal.V.AY(l15) || Intrinsics.areEqual(playerEntity, Mc.f(l13))) break block14;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f13 = this.l(EntityUtil31.V(playerEntity, l16));
                        break block15;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                f13 = f12 = (float)this.L(EntityUtil31.V(playerEntity, l16), l14);
            }
            if (f12 > 0.0f) {
                f10 = DamageUtil.getInflictedDamage((float)f10, (float)f12);
            }
        }
        return f10;
    }

    private final float l(Iterable iterable) {
        float f10 = 0.0f;
        Iterable iterable2 = iterable;
        boolean bl2 = false;
        for (Object t10 : iterable2) {
            ItemStack itemStack = (ItemStack)t10;
            boolean bl3 = false;
            if (itemStack.isEmpty()) continue;
            f10 += 8.0f;
        }
        return f10;
    }

    private final float G(double d10, double d11) {
        double d12 = (1.0 - d10) * d11;
        return (float)((d12 * d12 + d12) / WatermarkWidget.0 * 7.0 * 12.0 + 1.0);
    }

    private final float c(Vec3d vec3d, Box box, boolean bl2, long l10, List list, boolean bl3) {
        block20: {
            boolean bl4;
            boolean bl5;
            long l11 = l10 = a ^ l10;
            long l12 = l11 ^ 0x494B5999B2DDL;
            long l13 = l11 ^ 0x4E9C7CAEFD08L;
            Pair pair = this.x(l12, vec3d, box, bl2, list, bl3);
            try {
                bl5 = (float)((Number)pair.getFirst()).intValue() / (float)((Number)pair.getSecond()).intValue() == 1.0f;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            try {
                if (bl5) {
                    return 1.0f;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            try {
                bl4 = (float)((Number)pair.getFirst()).intValue() / (float)((Number)pair.getSecond()).intValue() == 0.0f;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            try {
                if (bl4) {
                    return 0.0f;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            double d10 = 1.0 / ((box.maxX - box.minX) * WatermarkWidget.0 + 1.0);
            double d11 = 1.0 / ((box.maxY - box.minY) * WatermarkWidget.0 + 1.0);
            double d12 = 1.0 / ((box.maxZ - box.minZ) * WatermarkWidget.0 + 1.0);
            double d13 = (1.0 - Math.floor(1.0 / d10) * d10) / WatermarkWidget.0;
            double d14 = (1.0 - Math.floor(1.0 / d12) * d12) / WatermarkWidget.0;
            try {
                try {
                    if (!(d10 >= 0.0) || !(d11 >= 0.0)) break block20;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                if (!(d12 >= 0.0)) break block20;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            int n10 = ((Number)pair.getFirst()).intValue();
            int n11 = ((Number)pair.getSecond()).intValue();
            for (double d15 = 0.0; d15 <= 1.0; d15 += d10) {
                for (double d16 = 0.0; d16 <= 1.0; d16 += d11) {
                    for (double d17 = 0.0; d17 <= 1.0; d17 += d12) {
                        double d18 = MathHelper.lerp((double)d15, (double)box.minX, (double)box.maxX);
                        double d19 = MathHelper.lerp((double)d16, (double)box.minY, (double)box.maxY);
                        double d20 = MathHelper.lerp((double)d17, (double)box.minZ, (double)box.maxZ);
                        if (this.B(d15, d16, d17)) continue;
                        boolean bl6 = bl3;
                        List list2 = list;
                        boolean bl7 = bl2;
                        Vec3d vec3d2 = vec3d;
                        Vec3d vec3d3 = new Vec3d(d18 + d13, d19, d20 + d14);
                        try {
                            if (this.w(l13, vec3d3, vec3d2, bl7, list2, bl6) == null) {
                                ++n10;
                            }
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        ++n11;
                    }
                }
            }
            return (float)n10 / (float)n11;
        }
        return 0.0f;
    }

    static float C(CrystalDamageCalc ab2, Vec3d vec3d, Box box, boolean bl2, List list, boolean bl3, long l10, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x5FF1E7B4C920L;
        if ((n10 & CrystalDamageCalc.b("r", (int)10593, (long)(0x5438D6F0A113178DL ^ l10))) != 0) {
            list = CollectionsKt.emptyList();
        }
        return ab2.c(vec3d, box, bl2, l11, list, bl3);
    }

    private final boolean B(double d10, double d11, double d12) {
        for (int i10 = 0; i10 < WatermarkWidget; ++i10) {
            block15: for (int i11 = 0; i11 < WatermarkWidget; ++i11) {
                int n10 = 0;
                while (true) {
                    block20: {
                        boolean bl2;
                        block24: {
                            block23: {
                                boolean bl3;
                                block22: {
                                    block21: {
                                        boolean bl4;
                                        block19: {
                                            block18: {
                                                try {
                                                    try {
                                                        if (n10 >= WatermarkWidget) continue block15;
                                                        if (d10 != (double)i10) break block18;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw CrystalDamageCalc.a(numberFormatException);
                                                    }
                                                    bl4 = true;
                                                    break block19;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw CrystalDamageCalc.a(numberFormatException);
                                                }
                                            }
                                            bl4 = false;
                                        }
                                        try {
                                            try {
                                                if (!bl4) break block20;
                                                if (d11 != (double)i11) break block21;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw CrystalDamageCalc.a(numberFormatException);
                                            }
                                            bl3 = true;
                                            break block22;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw CrystalDamageCalc.a(numberFormatException);
                                        }
                                    }
                                    bl3 = false;
                                }
                                try {
                                    try {
                                        if (!bl3) break block20;
                                        if (d12 != (double)n10) break block23;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw CrystalDamageCalc.a(numberFormatException);
                                    }
                                    bl2 = true;
                                    break block24;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw CrystalDamageCalc.a(numberFormatException);
                                }
                            }
                            bl2 = false;
                        }
                        try {
                            if (bl2) {
                                return true;
                            }
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw CrystalDamageCalc.a(numberFormatException);
                        }
                    }
                    ++n10;
                }
            }
        }
        return false;
    }

    private final Pair x(long l10, Vec3d vec3d, Box box, boolean bl2, List list, boolean bl3) {
        long l11 = (l10 = a ^ l10) ^ 0x6F4C1288518EL;
        double d10 = 1.0 / ((box.maxX - box.minX) * WatermarkWidget.0 + 1.0);
        double d11 = 1.0 / ((box.maxZ - box.minZ) * WatermarkWidget.0 + 1.0);
        double d12 = (1.0 - Math.floor(1.0 / d10) * d10) / WatermarkWidget.0;
        double d13 = (1.0 - Math.floor(1.0 / d11) * d11) / WatermarkWidget.0;
        int n10 = 0;
        int n11 = 0;
        for (double d14 = 0.0; d14 <= 1.0; d14 += 1.0) {
            for (double d15 = 0.0; d15 <= 1.0; d15 += 1.0) {
                for (double d16 = 0.0; d16 <= 1.0; d16 += 1.0) {
                    double d17 = MathHelper.lerp((double)d14, (double)box.minX, (double)box.maxX);
                    double d18 = MathHelper.lerp((double)d15, (double)box.minY, (double)box.maxY);
                    double d19 = MathHelper.lerp((double)d16, (double)box.minZ, (double)box.maxZ);
                    Vec3d vec3d2 = new Vec3d(d17 + d12, d18, d19 + d13);
                    try {
                        if (this.w(l11, vec3d2, vec3d, bl2, list, bl3) == null) {
                            ++n10;
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    ++n11;
                }
            }
        }
        return new Pair<Integer, Integer>(n10, n11);
    }

    static Pair z(CrystalDamageCalc ab2, Vec3d vec3d, Box box, boolean bl2, List list, boolean bl3, int n10, long l10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x2540A20219B8L;
        if ((n10 & CrystalDamageCalc.b("r", (int)10593, (long)(0x54388D918A836B93L ^ l10))) != 0) {
            list = CollectionsKt.emptyList();
        }
        return ab2.x(l11, vec3d, box, bl2, list, bl3);
    }

    private final BlockHitResult l(BlockPos blockPos, Vec3d vec3d, Vec3d vec3d2, boolean bl2, List list, boolean bl3, long l10) {
        VoxelShape voxelShape;
        block20: {
            float f10;
            block19: {
                BlockState blockState;
                long l11;
                block18: {
                    int n10;
                    int n11;
                    int n12;
                    block17: {
                        block14: {
                            BlockHitResult blockHitResult;
                            block16: {
                                block15: {
                                    long l12 = (l10 = a ^ l10) ^ 0x77CD3032E71EL;
                                    n12 = (int)(l12 >>> 48);
                                    n11 = (int)(l12 << 16 >>> 32);
                                    n10 = (int)(l12 << 48 >>> 48);
                                    voxelShape = null;
                                    f10 = 0.0f;
                                    try {
                                        try {
                                            if (!list.contains(blockPos)) break block14;
                                            if (!bl3) break block15;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        blockHitResult = VoxelShapes.fullCube().raycast(vec3d, vec3d2, blockPos);
                                        break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                blockHitResult = null;
                            }
                            return blockHitResult;
                        }
                        l11 = blockPos.asLong();
                        byte by2 = ReflectionUtil163.get(l11);
                        try {
                            if (!F || by2 == 0) break block17;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        voxelShape = this.w(by2);
                        f10 = this.x(by2);
                        break block19;
                    }
                    BlockState blockState2 = Mc.i((char)n12, n11, (short)n10).getBlockState(blockPos);
                    Intrinsics.checkNotNullExpressionValue(blockState2, (String)((Object)CrystalDamageCalc.a("t", (int)31448, (long)(0x5E4DF0EE37F9D56L ^ l10))));
                    blockState = blockState2;
                    VoxelShape voxelShape2 = blockState.getCollisionShape((BlockView)Mc.i((char)n12, n11, (short)n10), blockPos);
                    Intrinsics.checkNotNullExpressionValue(voxelShape2, (String)((Object)CrystalDamageCalc.a("t", (int)30702, (long)(0x3C901E4D44EB1062L ^ l10))));
                    voxelShape = voxelShape2;
                    f10 = blockState.getBlock().getBlastResistance();
                    try {
                        try {
                            if (voxelShape.isEmpty() || Intrinsics.areEqual(blockState.getBlock(), Blocks.ENDER_CHEST)) break block18;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (!Intrinsics.areEqual(voxelShape, VoxelShapes.fullCube())) break block19;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                Map map = (Map)w;
                Long l13 = l11;
                Block block = blockState.getBlock();
                Intrinsics.checkNotNullExpressionValue(block, (String)((Object)CrystalDamageCalc.a("t", (int)1947, (long)(0x4535DE80B4DC6013L ^ l10))));
                Byte by3 = this.u(block, voxelShape.isEmpty());
                map.put(l13, by3);
            }
            try {
                try {
                    if (!(f10 < 600.0f) || !bl2) break block20;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                return null;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return voxelShape.raycast(vec3d, vec3d2, blockPos);
    }

    static BlockHitResult n(CrystalDamageCalc ab2, long l10, BlockPos blockPos, Vec3d vec3d, Vec3d vec3d2, boolean bl2, List list, boolean bl3, int n10, Object object) {
        long l11 = (l10 = a ^ l10) ^ 0x57C88B34145CL;
        if ((n10 & CrystalDamageCalc.b("r", (int)28609, (long)(0x24703D759E533628L ^ l10))) != 0) {
            bl2 = false;
        }
        if ((n10 & CrystalDamageCalc.b("r", (int)32273, (long)(0x20C833C0451F27F9L ^ l10))) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n10 & CrystalDamageCalc.b("r", (int)14132, (long)(0x14777B6A1A5B6ED9L ^ l10))) != 0) {
            bl3 = true;
        }
        return ab2.l(blockPos, vec3d, vec3d2, bl2, list, bl3, l11);
    }

    private final float x(byte by2) {
        float f10;
        block5: {
            block4: {
                byte by3 = by2;
                try {
                    try {
                        if (by3 != 1 && by3 != WatermarkWidget) break block4;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw CrystalDamageCalc.a(numberFormatException);
                    }
                    f10 = 0.0f;
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw CrystalDamageCalc.a(numberFormatException);
                }
            }
            f10 = 600.0f;
        }
        return f10;
    }

    private final VoxelShape w(byte by2) {
        VoxelShape voxelShape;
        block5: {
            byte by3;
            block4: {
                by3 = by2;
                try {
                    if (by3 != 1) break block4;
                    voxelShape = VoxelShapes.empty();
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw CrystalDamageCalc.a(numberFormatException);
                }
            }
            try {
                voxelShape = by3 == 4 ? s : VoxelShapes.fullCube();
            }
            catch (NumberFormatException numberFormatException) {
                throw CrystalDamageCalc.a(numberFormatException);
            }
        }
        VoxelShape voxelShape2 = voxelShape;
        Intrinsics.checkNotNull(voxelShape2);
        return voxelShape2;
    }

    private final byte u(Block block, boolean bl2) {
        try {
            if (bl2) {
                return 1;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw CrystalDamageCalc.a(numberFormatException);
        }
        try {
            if (Intrinsics.areEqual(block, Blocks.ENDER_CHEST)) {
                return 4;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw CrystalDamageCalc.a(numberFormatException);
        }
        try {
            if (block.getBlastResistance() >= 600.0f) {
                return 3;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw CrystalDamageCalc.a(numberFormatException);
        }
        return WatermarkWidget;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Nullable
    public final BlockHitResult w(long a, @NotNull Vec3d start, @NotNull Vec3d end, boolean ignoreTerrain, @NotNull List ghost, boolean solid) {
        block27: {
            var8_7 = (a = CrystalDamageCalc.a ^ a) ^ 45484291278708L;
            try {
                Intrinsics.checkNotNullParameter(start, (String)CrystalDamageCalc.a("t", (int)13738, (long)(4865416825948834570L ^ a)));
                Intrinsics.checkNotNullParameter(end, (String)CrystalDamageCalc.a("t", (int)14401, (long)(1965937225868248809L ^ a)));
                Intrinsics.checkNotNullParameter(ghost, (String)CrystalDamageCalc.a("t", (int)31862, (long)(4431799124869628639L ^ a)));
                if (Intrinsics.areEqual(start, end)) {
                    return null;
                }
            }
            catch (NumberFormatException EnumHolder135) {
                throw new NumberFormatException();
            }
            var10_8 = MathHelper.lerp((double)-1.0E-7, (double)end.x, (double)start.x);
            var12_9 = MathHelper.lerp((double)-1.0E-7, (double)end.y, (double)start.y);
            var14_10 = MathHelper.lerp((double)-1.0E-7, (double)end.z, (double)start.z);
            var16_11 = MathHelper.lerp((double)-1.0E-7, (double)start.x, (double)end.x);
            var18_12 = MathHelper.lerp((double)-1.0E-7, (double)start.y, (double)end.y);
            var20_13 = MathHelper.lerp((double)-1.0E-7, (double)start.z, (double)end.z);
            var22_14 = MathHelper.floor((double)var16_11);
            var23_15 = MathHelper.floor((double)var18_12);
            var24_16 = MathHelper.floor((double)var20_13);
            var25_17 = new BlockPos.Mutable(var22_14, var23_15, var24_16);
            var26_18 = this.l((BlockPos)var25_17, start, end, ignoreTerrain, ghost, solid, var8_7);
            try {
                if (var26_18 != null) {
                    return var26_18;
                }
            }
            catch (NumberFormatException Proxy) {
                throw new NumberFormatException();
            }
            var27_19 = var10_8 - var16_11;
            var29_20 = var12_9 - var18_12;
            var31_21 = var14_10 - var20_13;
            var33_22 = MathHelper.sign((double)var27_19);
            var34_23 = MathHelper.sign((double)var29_20);
            var35_24 = MathHelper.sign((double)var31_21);
            try {
                ShaderManager = var33_22 == 0 ? 1.7976931348623157E308 : (double)var33_22 / var27_19;
            }
            catch (NumberFormatException Internal36) {
                throw new NumberFormatException();
            }
            var36_25 = ShaderManager;
            try {
                ReflectionUtil156 = var34_23 == 0 ? 1.7976931348623157E308 : (double)var34_23 / var29_20;
            }
            catch (NumberFormatException EnumHolder136) {
                throw new NumberFormatException();
            }
            var38_26 = ReflectionUtil156;
            try {
                EnumHolder137 = var35_24 == 0 ? 1.7976931348623157E308 : (double)var35_24 / var31_21;
            }
            catch (NumberFormatException ReflectionUtil157) {
                throw new NumberFormatException();
            }
            var40_27 = EnumHolder137;
            try {
                RenderUtil08 = var36_25;
                ItemUtil10 = var33_22 > 0 ? 1.0 - MathHelper.fractionalPart((double)var16_11) : MathHelper.fractionalPart((double)var16_11);
            }
            catch (NumberFormatException v10) {
                throw new NumberFormatException();
            }
            var42_28 = RenderUtil08 * ItemUtil10;
            try {
                v11 = var38_26;
                v12 = var34_23 > 0 ? 1.0 - MathHelper.fractionalPart((double)var18_12) : MathHelper.fractionalPart((double)var18_12);
            }
            catch (NumberFormatException v13) {
                throw new NumberFormatException();
            }
            var44_29 = v11 * v12;
            try {
                v14 = var40_27;
                v15 = var35_24 > 0 ? 1.0 - MathHelper.fractionalPart((double)var20_13) : MathHelper.fractionalPart((double)var20_13);
            }
            catch (NumberFormatException v16) {
                throw new NumberFormatException();
            }
            var46_30 = v14 * v15;
            do {
                block30: {
                    block28: {
                        block29: {
                            if (var42_28 <= 1.0) ** GOTO lbl95
                            try {
                                try {
                                    try {
                                        if (!(var44_29 <= 1.0) && !(var46_30 <= 1.0)) break block27;
                                    }
                                    catch (NumberFormatException v17) {
                                        throw new NumberFormatException();
                                    }
lbl95:
                                    // WatermarkWidget sources

                                    if (!(var42_28 < var44_29)) break block28;
                                }
                                catch (NumberFormatException v18) {
                                    throw new NumberFormatException();
                                }
                                if (!(var42_28 < var46_30)) break block29;
                            }
                            catch (NumberFormatException v19) {
                                throw new NumberFormatException();
                            }
                            var22_14 += var33_22;
                            var42_28 += var36_25;
                            break block30;
                        }
                        var24_16 += var35_24;
                        var46_30 += var40_27;
                        break block30;
                    }
                    if (var44_29 < var46_30) {
                        var23_15 += var34_23;
                        var44_29 += var38_26;
                    } else {
                        var24_16 += var35_24;
                        var46_30 += var40_27;
                    }
                }
                v20 = var25_17.set(var22_14, var23_15, var24_16);
                Intrinsics.checkNotNullExpressionValue(v20, (String)CrystalDamageCalc.a("t", (int)1600, (long)(7987502007241390309L ^ a)));
            } while ((var48_31 = this.l((BlockPos)v20, start, end, ignoreTerrain, ghost, solid, var8_7)) == null);
            var49_32 = var48_31;
            var50_33 = false;
            return var49_32;
        }
        return null;
    }

    public static BlockHitResult S(CrystalDamageCalc ab2, int n10, Vec3d vec3d, Vec3d vec3d2, boolean bl2, List list, boolean bl3, short s10, int n11, int n12, Object object) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x3F03CC9E169EL;
        if ((n11 & 4) != 0) {
            bl2 = false;
        }
        if ((n11 & CrystalDamageCalc.b("r", (int)10593, (long)(0x54389005C1282B60L ^ l10))) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n11 & CrystalDamageCalc.b("r", (int)21886, (long)(0x291C7722B74DD77DL ^ l10))) != 0) {
            bl3 = true;
        }
        return ab2.w(l11, vec3d, vec3d2, bl2, list, bl3);
    }

    public final boolean o(short a10, char a11, int a12, @NotNull Vec3d point) {
        boolean bl2;
        BlockHitResult blockHitResult;
        block6: {
            long l10;
            long l11 = l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
            long l12 = l11 ^ 0xF6F30E4A635L;
            int n10 = (int)(l12 >>> 32);
            int n11 = (int)(l12 << 32 >>> 48);
            int n12 = (int)(l12 << 48 >>> 48);
            long l13 = l11 ^ 0x667F0A744B2FL;
            long l14 = l11 ^ 0x5B9D46F38A4AL;
            try {
                try {
                    Intrinsics.checkNotNullParameter(point, (String)((Object)CrystalDamageCalc.a("t", (int)22279, (long)(0x5136FE12ED84590EL ^ l10))));
                    blockHitResult = CrystalDamageCalc.S(this, n10, InteractUtil.j.d(l14, (Entity)Mc.f(l13)), point, false, null, false, (short)n11, (int)CrystalDamageCalc.b("r", (int)20410, (long)(0x68D9F55D677475D6L ^ l10)), n12, null);
                    if (blockHitResult != null && (blockHitResult = blockHitResult.getType()) != null) break block6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                blockHitResult = HitResult.Type.MISS;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            bl2 = blockHitResult == HitResult.Type.MISS;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private final int L(Iterable iterable, long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x5DC5A61821E0L;
        int n10 = 0;
        Iterable iterable2 = iterable;
        boolean bl2 = false;
        for (Object t10 : iterable2) {
            ItemStack itemStack = (ItemStack)t10;
            boolean bl3 = false;
            n10 += O.n(l11, itemStack);
        }
        return n10;
    }

    private final int n(long l10, ItemStack itemStack) {
        long l11;
        block4: {
            l11 = (l10 = a ^ l10) ^ 0x19D624A5B6C0L;
            try {
                try {
                    if (itemStack != null && !itemStack.isEmpty()) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                return 0;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        RegistryKey registryKey = Enchantments.BLAST_PROTECTION;
        Intrinsics.checkNotNullExpressionValue(registryKey, (String)((Object)CrystalDamageCalc.a("t", (int)17464, (long)(0x5C13782E117A8E6EL ^ l10))));
        int n10 = su.catlean.ItemUtil03.F(itemStack, l11, registryKey);
        RegistryKey registryKey2 = Enchantments.PROTECTION;
        Intrinsics.checkNotNullExpressionValue(registryKey2, (String)((Object)CrystalDamageCalc.a("t", (int)23674, (long)(0x722D47B1041162EL ^ l10))));
        int n11 = su.catlean.ItemUtil03.F(itemStack, l11, registryKey2);
        return n10 * WatermarkWidget + n11;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        CrystalDamageCalc.a = KeyCombiner.a(8347201888056457595L, 5079767464823320721L, MethodHandles.lookup().lookupClass()).a(15072607899251L);
                        var20 = CrystalDamageCalc.a ^ 27174487873466L;
                        CrystalDamageCalc.d = new HashMap<K, V>(13);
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
                        var18_3 = new String[15];
                        var16_4 = 0;
                        var15_5 = "Tj\u00b2\u00b5;\u008c\u00a9a\u009e\u00dc\u00de\u00c1\u009a\u00db\u008aF(\u00f0G\u00ca\u001a\u00bak\u008fn\u00c6\u009dP\u0091\u00bd\b\u00d5\\FQ\u00ef\u00fba\u0015\u009bPU\u0090i\u008b5y@\u00be\u00e0\u000b\u00fe\u00ebs\u00a5.\t\u0010\u008f\u00a2Py\u00e0\u001b\u0093>\u00cf\u0019J\u00f9Q\u00e27Q0RAE\u00e2\f\u00e8\u0003HC<\u0003O\u00d9\u000f\u00fe:\u0017 \u0080\u00be\u00a0\u0081\u0080\u001e\u000bA\u0098\u00c1\u0086\u00c9r\u0003p\u0091\u007f\u00ee\u0000Y2\u00f3\u0093\u0080\u00da\u00c5\u00eey\u00c8O(\u00bd e\u00bc1.4\u00ffj>-\u00a3\u00fe\u009d\u001aH\u001dg\u00db\u00fb\u00a9p\u001fU\u00e5\u001bS\u00977\u00a9\u0091N\u0006&l\u0099\u00ca\u00be\u0095\u0003\u0018N\u0099j\u0095\u001aJ\u00c6\u008f\u00d4\u0086\u00ba\u0096J\u00f9\u00c3\u00e4{Dw_0^\u00d1)\u0010\u0013\u0003w\u009d0b\u00b7';\u0004\u00f08\u00c2Ol\u00e2 \u0080\u0094\u001f\u0001WDj\u00f5DvSVm\u00da\u00e5\u00a71\u00d1\u0019y\u009e\u0090\u00d3KD\u00ea\u00b5:F\u00c7ui\u0018\u00dc\u00b67p\u000ede\b\u0097o\u001c\u00a7\u0093]\u00de/\u00e1x\u00ae^\u00ce\u0091z\u00f8 x\nS:\u0006\u00cb\u00e83'8\u0011\u00b8x\u001a;\u009c\u00c5f|\u00a5\u00c0\u0006\u00b7_\u0010\u00dd\u0091\u00d7\u0093\u00b6\u0004v\u0010T\u00cc{\u0094m\u00b6\u008b\u0002\u00cd\r\u00ed\u000b'\u00d3\u00a7V\u0010\u0092\u00b6\u00b1\u00f0?\u000fl\u00ffP0\u00dbY\u0007\u00d8\u0091\u00c2(\u00dd\u00f0\u00efg\u00ebd\u00b8\u00bfS\u00981xK\u00d9u\u0094\u00bc|Y\u0005\u00cd\u00e5\u00a3\u00f9B)W\u001b\u00ba\u00da\u0099htM\u00d8\u0089\u0097J\u00cd6";
                        var17_6 = "Tj\u00b2\u00b5;\u008c\u00a9a\u009e\u00dc\u00de\u00c1\u009a\u00db\u008aF(\u00f0G\u00ca\u001a\u00bak\u008fn\u00c6\u009dP\u0091\u00bd\b\u00d5\\FQ\u00ef\u00fba\u0015\u009bPU\u0090i\u008b5y@\u00be\u00e0\u000b\u00fe\u00ebs\u00a5.\t\u0010\u008f\u00a2Py\u00e0\u001b\u0093>\u00cf\u0019J\u00f9Q\u00e27Q0RAE\u00e2\f\u00e8\u0003HC<\u0003O\u00d9\u000f\u00fe:\u0017 \u0080\u00be\u00a0\u0081\u0080\u001e\u000bA\u0098\u00c1\u0086\u00c9r\u0003p\u0091\u007f\u00ee\u0000Y2\u00f3\u0093\u0080\u00da\u00c5\u00eey\u00c8O(\u00bd e\u00bc1.4\u00ffj>-\u00a3\u00fe\u009d\u001aH\u001dg\u00db\u00fb\u00a9p\u001fU\u00e5\u001bS\u00977\u00a9\u0091N\u0006&l\u0099\u00ca\u00be\u0095\u0003\u0018N\u0099j\u0095\u001aJ\u00c6\u008f\u00d4\u0086\u00ba\u0096J\u00f9\u00c3\u00e4{Dw_0^\u00d1)\u0010\u0013\u0003w\u009d0b\u00b7';\u0004\u00f08\u00c2Ol\u00e2 \u0080\u0094\u001f\u0001WDj\u00f5DvSVm\u00da\u00e5\u00a71\u00d1\u0019y\u009e\u0090\u00d3KD\u00ea\u00b5:F\u00c7ui\u0018\u00dc\u00b67p\u000ede\b\u0097o\u001c\u00a7\u0093]\u00de/\u00e1x\u00ae^\u00ce\u0091z\u00f8 x\nS:\u0006\u00cb\u00e83'8\u0011\u00b8x\u001a;\u009c\u00c5f|\u00a5\u00c0\u0006\u00b7_\u0010\u00dd\u0091\u00d7\u0093\u00b6\u0004v\u0010T\u00cc{\u0094m\u00b6\u008b\u0002\u00cd\r\u00ed\u000b'\u00d3\u00a7V\u0010\u0092\u00b6\u00b1\u00f0?\u000fl\u00ffP0\u00dbY\u0007\u00d8\u0091\u00c2(\u00dd\u00f0\u00efg\u00ebd\u00b8\u00bfS\u00981xK\u00d9u\u0094\u00bc|Y\u0005\u00cd\u00e5\u00a3\u00f9B)W\u001b\u00ba\u00da\u0099htM\u00d8\u0089\u0097J\u00cd6".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = CrystalDamageCalc.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u000bt\u0099T%]\u0090SUz\u00165F2s\u00eb \u00d0\u0080\u00bb\u00c9\u00c9\u00c2fm\u00b0\u00aa\u0098\u0088D_\u0019\u00d9\u00c8T\u00f1\u00eb\u009c\u0002\u00ced\u007f\u008f|\u00a3b\u0090\u0005x";
                            var17_6 = "\u000bt\u0099T%]\u0090SUz\u00165F2s\u00eb \u00d0\u0080\u00bb\u00c9\u00c9\u00c2fm\u00b0\u00aa\u0098\u0088D_\u0019\u00d9\u00c8T\u00f1\u00eb\u009c\u0002\u00ced\u007f\u008f|\u00a3b\u0090\u0005x".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl34:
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
lbl39:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = CrystalDamageCalc.a(var19_9).intern();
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
lbl51:
                        // 1 sources

                        ** continue;
                    }
                }
                CrystalDamageCalc.b = var18_3;
                CrystalDamageCalc.c = new String[15];
                CrystalDamageCalc.g = new HashMap<K, V>(13);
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
                var6_12 = new long[8];
                var3_13 = 0;
                var4_14 = "/\u0094\u0003PRF\u00f0\u00c1N\u0015\u00a2\u00ed\u008b\u00bc\u00d6\u009a\u00a1\u0084\u0017y\u00a1P\u0095\u00e8\u00f7*wC\u00c3~o\u00af\u000b\u00b6\u00a9q;\u00d9c\u00bf\u00c0\u0085\u00c7\u00fc\u00ffL\u0095 ";
                var5_15 = "/\u0094\u0003PRF\u00f0\u00c1N\u0015\u00a2\u00ed\u008b\u00bc\u00d6\u009a\u00a1\u0084\u0017y\u00a1P\u0095\u00e8\u00f7*wC\u00c3~o\u00af\u000b\u00b6\u00a9q;\u00d9c\u00bf\u00c0\u0085\u00c7\u00fc\u00ffL\u0095 ".length();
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
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00fb\u00d1\u00007\u001f\u008dx\u00bb\u008e\u0090Bo\\\u00e2\u001b\b";
                    var5_15 = "\u00fb\u00d1\u00007\u001f\u008dx\u00bb\u008e\u0090Bo\\\u00e2\u001b\b".length();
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
lbl91:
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
lbl104:
                // 1 sources

                ** continue;
            }
        }
        CrystalDamageCalc.e = var6_12;
        CrystalDamageCalc.f = new Integer[8];
        CrystalDamageCalc.O = new CrystalDamageCalc();
        CrystalDamageCalc.w = new Long2ByteOpenHashMap();
        v15 = Block.createColumnShape((double)14.0, (double)0.0, (double)14.0);
        835811798405211489L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v15, "column(...)");
        CrystalDamageCalc.s = v15;
        CrystalDamageCalc.F = true;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x472C;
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
                throw new RuntimeException("su/catlean/CrystalDamageCalc", exception);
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
            CrystalDamageCalc.c[n11] = CrystalDamageCalc.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = CrystalDamageCalc.a(n10, l10);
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
            throw new RuntimeException("su/catlean/CrystalDamageCalc" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x734E;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/CrystalDamageCalc", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            CrystalDamageCalc.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = CrystalDamageCalc.b(n10, l10);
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
            throw new RuntimeException("su/catlean/CrystalDamageCalc" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CrystalDamageCalc.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CrystalDamageCalc.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

