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
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.ZombifiedPiglinEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.ShulkerBulletEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.EntityUtil03;
import su.catlean.MovementEngine;
import su.catlean.interfaces.Resolvable;
import su.catlean.KeyCombiner;
import su.catlean.EnumHolder91;
import su.catlean.Aura;
import su.catlean.MaceElytraTarget;
import su.catlean.ElytraTarget;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil27;
import su.catlean.Internal36;
import su.catlean.EntityUtil31;

public final class AttackEngine {
    @NotNull
    public static final AttackEngine k;
    @NotNull
    private static final Set G;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private AttackEngine() {
    }

    @NotNull
    public final Set z() {
        return G;
    }

    @Nullable
    public final Entity s(long a10, @Nullable Entity currentTraget) {
        block14: {
            Entity entity;
            block12: {
                long l10 = a10 = a ^ a10;
                long l11 = l10 ^ 0x1C09A26B215BL;
                long l12 = l10 ^ 0x3F1C5B1B7D93L;
                int n10 = (int)(l12 >>> 56);
                int n11 = (int)(l12 << 8 >>> 32);
                int n12 = (int)(l12 << 40 >>> 40);
                long l13 = l10 ^ 0x5C27A2F62B02L;
                int n13 = (int)(l13 >>> 32);
                int n14 = (int)(l13 << 32 >>> 40);
                int n15 = (int)(l13 << 56 >>> 56);
                Entity entity2 = this.u(l11);
                CallSite callSite = ReflectionInterop.a("A", (long)-4286870583661445757L, (long)a10);
                try {
                    block13: {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            entity = currentTraget;
                                            if (callSite == null) break block12;
                                            if (entity == null) break block13;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4291814242807555417L, (long)a10);
                                        }
                                        if (Aura.B.W((byte)n10, n11, n12) == EnumHolder91.FOV) break block13;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4291814242807555417L, (long)a10);
                                    }
                                    entity = entity2;
                                    if (callSite == null) break block12;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4291814242807555417L, (long)a10);
                                }
                                if (a10 < 0L) break block12;
                                if (entity instanceof ProjectileEntity) break block13;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4291814242807555417L, (long)a10);
                            }
                            if (!this.N(currentTraget, n13, n14, (byte)n15)) break block14;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4291814242807555417L, (long)a10);
                        }
                    }
                    entity = entity2;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)-4291814242807555417L, (long)a10);
                }
            }
            return entity;
        }
        return currentTraget;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final Entity u(long var1Fixall) {
        block76: {
            EnumHolder135 = var1Fixall = AttackEngine.a ^ var1Fixall;
            Proxy = EnumHolder135 ^ 42840319824740L;
            var3_2 = (int)(Proxy >>> 48);
            var4_3 = (int)(Proxy << 16 >>> 48);
            var5_4 = (int)(Proxy << 32 >>> 32);
            ShaderManager = EnumHolder135 ^ 128389614572727L;
            var6_5 = (int)(ShaderManager >>> 48);
            var7_6 = (int)(ShaderManager << 16 >>> 32);
            var8_7 = (int)(ShaderManager << 48 >>> 48);
            var9_8 = EnumHolder135 ^ 22947403911426L;
            var11_9 = EnumHolder135 ^ 140142572255557L;
            Internal36 = EnumHolder135 ^ 55514257255206L;
            var13_10 = (int)(Internal36 >>> 56);
            var14_11 = (int)(Internal36 << 8 >>> 32);
            var15_12 = (int)(Internal36 << 40 >>> 40);
            var16_13 = EnumHolder135 ^ 33762755006917L;
            ReflectionUtil156 = EnumHolder135 ^ 89363546914231L;
            var18_14 = (int)(ReflectionUtil156 >>> 32);
            var19_15 = (int)(ReflectionUtil156 << 32 >>> 40);
            var20_16 = (int)(ReflectionUtil156 << 56 >>> 56);
            var21_17 = EnumHolder135 ^ 120599769779870L;
            var24_18 = new ArrayList<E>();
            var23_19 = ReflectionInterop.a("A", (long)-3299743746731037898L, (long)var1Fixall);
            block55: for (T EnumHolder136 : Mc.i((char)var6_5, var7_6, (short)var8_7).getEntities()) {
                EnumHolder137 = EnumHolder136;
                ReflectionUtil157 /* !! */  = EnumHolder136;
                do {
                    block82: {
                        block81: {
                            block79: {
                                block80: {
                                    block77: {
                                        Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)AttackEngine.a("s", (int)12648, (long)(7940538803443462936L ^ var1Fixall)));
                                        var26_21 = (Entity)ReflectionUtil157 /* !! */ ;
                                        try {
                                            block78: {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                RenderUtil08 /* !! */  = var26_21 instanceof ShulkerBulletEntity;
                                                                ItemUtil10 = var23_19;
                                                                if (var1Fixall >= 0L) {
                                                                    if (ItemUtil10 == null) break block76;
                                                                    ItemUtil10 = var23_19;
                                                                }
                                                                if (var1Fixall > 0L) {
                                                                    if (ItemUtil10 == null) break block77;
                                                                }
                                                                ** GOTO lbl78
                                                            }
                                                            catch (NoWhenBranchMatchedException v10) {
                                                                throw ReflectionInterop.a("A", (Object)v10, (long)-3259087917931279342L, (long)var1Fixall);
                                                            }
                                                            if (var1Fixall < 0L) break block77;
                                                            if (RenderUtil08 /* !! */  != false) break block78;
                                                        }
                                                        catch (NoWhenBranchMatchedException v11) {
                                                            throw ReflectionInterop.a("A", (Object)v11, (long)-3259087917931279342L, (long)var1Fixall);
                                                        }
                                                        v12 = var26_21 instanceof FireballEntity;
                                                        if (var23_19 == null) break block79;
                                                    }
                                                    catch (NoWhenBranchMatchedException v13) {
                                                        throw ReflectionInterop.a("A", (Object)v13, (long)-3259087917931279342L, (long)var1Fixall);
                                                    }
                                                    if (!v12) break block80;
                                                }
                                                catch (NoWhenBranchMatchedException v14) {
                                                    throw ReflectionInterop.a("A", (Object)v14, (long)-3259087917931279342L, (long)var1Fixall);
                                                }
                                            }
                                            v12 = ((ProjectileEntity)var26_21).isAlive();
                                        }
                                        catch (NoWhenBranchMatchedException v15) {
                                            throw ReflectionInterop.a("A", (Object)v15, (long)-3259087917931279342L, (long)var1Fixall);
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            ItemUtil10 = var23_19;
lbl78:
                                                            // WatermarkWidget sources

                                                            if (ItemUtil10 == null) break block79;
                                                            if (!v12) break block80;
                                                        }
                                                        catch (NoWhenBranchMatchedException v16) {
                                                            throw ReflectionInterop.a("A", (Object)v16, (long)-3259087917931279342L, (long)var1Fixall);
                                                        }
                                                        v12 = this.q(var26_21, var16_13);
                                                        if (var23_19 == null) break block79;
                                                    }
                                                    catch (NoWhenBranchMatchedException v17) {
                                                        throw ReflectionInterop.a("A", (Object)v17, (long)-3259087917931279342L, (long)var1Fixall);
                                                    }
                                                    if (!v12) break block80;
                                                }
                                                catch (NoWhenBranchMatchedException v18) {
                                                    throw ReflectionInterop.a("A", (Object)v18, (long)-3259087917931279342L, (long)var1Fixall);
                                                }
                                                v12 = Aura.B.e((short)var3_2, (short)var4_3, var5_4);
                                                v19 = var23_19;
                                                if (var1Fixall >= 0L) {
                                                    if (v19 == null) break block79;
                                                }
                                                ** GOTO lbl112
                                            }
                                            catch (NoWhenBranchMatchedException v20) {
                                                throw ReflectionInterop.a("A", (Object)v20, (long)-3259087917931279342L, (long)var1Fixall);
                                            }
                                            if (!v12) break block80;
                                        }
                                        catch (NoWhenBranchMatchedException v21) {
                                            throw ReflectionInterop.a("A", (Object)v21, (long)-3259087917931279342L, (long)var1Fixall);
                                        }
                                        return var26_21;
                                    }
                                    catch (NoWhenBranchMatchedException v22) {
                                        throw ReflectionInterop.a("A", (Object)v22, (long)-3259087917931279342L, (long)var1Fixall);
                                    }
                                }
                                v12 = this.N(var26_21, var18_14, var19_15, (byte)var20_16);
                            }
                            try {
                                v19 = var23_19;
lbl112:
                                // WatermarkWidget sources

                                if (var1Fixall >= 0L) {
                                    if (v19 == null) break block81;
                                    if (v12) continue block55;
                                }
                                ** GOTO lbl123
                            }
                            catch (NoWhenBranchMatchedException v23) {
                                throw ReflectionInterop.a("A", (Object)v23, (long)-3259087917931279342L, (long)var1Fixall);
                            }
                            v12 = var26_21 instanceof LivingEntity;
                        }
                        try {
                            v19 = var23_19;
lbl123:
                            // WatermarkWidget sources

                            if (v19 == null) break block82;
                            if (!v12) continue block55;
                        }
                        catch (NoWhenBranchMatchedException v24) {
                            throw ReflectionInterop.a("A", (Object)v24, (long)-3259087917931279342L, (long)var1Fixall);
                        }
                        v12 = var24_18.add(var26_21);
                    }
                    if (var23_19 != null) continue block55;
                    EnumHolder137 = Aura.B.W((byte)var13_10, var14_11, var15_12);
                    ReflectionUtil157 /* !! */  = (T)Internal36.y;
                } while (var1Fixall <= 0L);
            }
            RenderUtil08 /* !! */  = ReflectionUtil157 /* !! */ [EnumHolder137.ordinal()];
        }
        switch (RenderUtil08 /* !! */ ) {
            case 1: {
                var27_22 = var24_18;
                var28_25 = false;
                var29_28 = var27_22.iterator();
                try {
                    try {
                        v25 = var29_28;
                        if (var23_19 == null) ** GOTO lbl155
                        if (!v25.hasNext()) {
                        }
                        ** GOTO lbl154
                    }
                    catch (NoWhenBranchMatchedException v26) {
                        throw ReflectionInterop.a("A", (Object)v26, (long)-3259087917931279342L, (long)var1Fixall);
                    }
                    v27 = null;
                    ** GOTO lbl189
                }
                catch (NoWhenBranchMatchedException v28) {
                    throw ReflectionInterop.a("A", (Object)v28, (long)-3259087917931279342L, (long)var1Fixall);
                }
lbl154:
                // 1 sources

                v25 = var29_28.next();
lbl155:
                // WatermarkWidget sources

                var30_31 /* !! */  = v25;
                try {
                    try {
                        v29 = var29_28;
                        if (var23_19 == null) ** GOTO lbl170
                        if (!v29.hasNext()) {
                        }
                        ** GOTO lbl169
                    }
                    catch (NoWhenBranchMatchedException v30) {
                        throw ReflectionInterop.a("A", (Object)v30, (long)-3259087917931279342L, (long)var1Fixall);
                    }
                    v27 = var30_31 /* !! */ ;
                    ** GOTO lbl189
                }
                catch (NoWhenBranchMatchedException v31) {
                    throw ReflectionInterop.a("A", (Object)v31, (long)-3259087917931279342L, (long)var1Fixall);
                }
lbl169:
                // 1 sources

                v29 = var30_31 /* !! */ ;
lbl170:
                // WatermarkWidget sources

                var31_34 = (LivingEntity)v29;
                var33_40 = false;
                var31_35 = Mc.f(var9_8).squaredDistanceTo(EntityUtil03.R(var11_9, (Entity)var31_34));
                block57: while (true) {
                    var33_41 = var29_28.next();
                    var34_47 = (LivingEntity)var33_41;
                    var36_52 = false;
                    var34_46 = Mc.f(var9_8).squaredDistanceTo(EntityUtil03.R(var11_9, (Entity)var34_47));
                    if (Double.compare(var31_35, var34_46) <= 0) ** GOTO lbl184
                    v32 /* !! */  = var33_41;
                    block58: while (true) {
                        var30_31 /* !! */  = v32 /* !! */ ;
                        do {
                            var31_35 = var34_46;
lbl184:
                            // WatermarkWidget sources

                            if (var29_28.hasNext()) continue block57;
                            v32 /* !! */  = var23_19;
                            if (var1Fixall <= 0L) continue block58;
                        } while (v32 /* !! */  == null);
                        break;
                    }
                    break;
                }
                v27 = var30_31 /* !! */ ;
lbl189:
                // 3 sources

                v33 = (Entity)v27;
                break;
            }
            case WatermarkWidget: {
                var27_23 = var24_18;
                var28_26 = false;
                var29_29 = var27_23.iterator();
                try {
                    try {
                        v34 = var29_29;
                        if (var23_19 == null) ** GOTO lbl209
                        if (!v34.hasNext()) {
                        }
                        ** GOTO lbl208
                    }
                    catch (NoWhenBranchMatchedException v35) {
                        throw ReflectionInterop.a("A", (Object)v35, (long)-3259087917931279342L, (long)var1Fixall);
                    }
                    v36 = null;
                    ** GOTO lbl243
                }
                catch (NoWhenBranchMatchedException v37) {
                    throw ReflectionInterop.a("A", (Object)v37, (long)-3259087917931279342L, (long)var1Fixall);
                }
lbl208:
                // 1 sources

                v34 = var29_29.next();
lbl209:
                // WatermarkWidget sources

                var30_32 /* !! */  = v34;
                try {
                    try {
                        v38 = var29_29;
                        if (var23_19 == null) ** GOTO lbl224
                        if (!v38.hasNext()) {
                        }
                        ** GOTO lbl223
                    }
                    catch (NoWhenBranchMatchedException v39) {
                        throw ReflectionInterop.a("A", (Object)v39, (long)-3259087917931279342L, (long)var1Fixall);
                    }
                    v36 = var30_32 /* !! */ ;
                    ** GOTO lbl243
                }
                catch (NoWhenBranchMatchedException v40) {
                    throw ReflectionInterop.a("A", (Object)v40, (long)-3259087917931279342L, (long)var1Fixall);
                }
lbl223:
                // 1 sources

                v38 = var30_32 /* !! */ ;
lbl224:
                // WatermarkWidget sources

                var31_36 = (LivingEntity)v38;
                var33_42 = false;
                var31_37 = AttackEngine.k.d(var31_36, var21_17);
                block60: while (true) {
                    var33_43 = var29_29.next();
                    var34_49 = (LivingEntity)var33_43;
                    var36_53 = false;
                    var34_48 = AttackEngine.k.d(var34_49, var21_17);
                    if (Float.compare(var31_37, var34_48) <= 0) ** GOTO lbl238
                    v41 /* !! */  = var33_43;
                    block61: while (true) {
                        var30_32 /* !! */  = v41 /* !! */ ;
                        do {
                            var31_37 = var34_48;
lbl238:
                            // WatermarkWidget sources

                            if (var29_29.hasNext()) continue block60;
                            v41 /* !! */  = var23_19;
                            if (var1Fixall < 0L) continue block61;
                        } while (v41 /* !! */  == null);
                        break;
                    }
                    break;
                }
                v36 = var30_32 /* !! */ ;
lbl243:
                // 3 sources

                v33 = (Entity)v36;
                break;
            }
            case 3: {
                var27_24 = var24_18;
                var28_27 = false;
                var29_30 = var27_24.iterator();
                try {
                    try {
                        v42 = var29_30;
                        if (var23_19 == null) ** GOTO lbl263
                        if (!v42.hasNext()) {
                        }
                        ** GOTO lbl262
                    }
                    catch (NoWhenBranchMatchedException v43) {
                        throw ReflectionInterop.a("A", (Object)v43, (long)-3259087917931279342L, (long)var1Fixall);
                    }
                    v44 = null;
                    ** GOTO lbl297
                }
                catch (NoWhenBranchMatchedException v45) {
                    throw ReflectionInterop.a("A", (Object)v45, (long)-3259087917931279342L, (long)var1Fixall);
                }
lbl262:
                // 1 sources

                v42 = var29_30.next();
lbl263:
                // WatermarkWidget sources

                var30_33 /* !! */  = v42;
                try {
                    try {
                        v46 = var29_30;
                        if (var23_19 == null) ** GOTO lbl278
                        if (!v46.hasNext()) {
                        }
                        ** GOTO lbl277
                    }
                    catch (NoWhenBranchMatchedException v47) {
                        throw ReflectionInterop.a("A", (Object)v47, (long)-3259087917931279342L, (long)var1Fixall);
                    }
                    v44 = var30_33 /* !! */ ;
                    ** GOTO lbl297
                }
                catch (NoWhenBranchMatchedException v48) {
                    throw ReflectionInterop.a("A", (Object)v48, (long)-3259087917931279342L, (long)var1Fixall);
                }
lbl277:
                // 1 sources

                v46 = var30_33 /* !! */ ;
lbl278:
                // WatermarkWidget sources

                var31_38 = (LivingEntity)v46;
                var33_44 = false;
                var31_39 = var31_38.getHealth() + var31_38.getAbsorptionAmount();
                block63: while (true) {
                    var33_45 = var29_30.next();
                    var34_51 = (LivingEntity)var33_45;
                    var36_54 = false;
                    var34_50 = var34_51.getHealth() + var34_51.getAbsorptionAmount();
                    if (Float.compare(var31_39, var34_50) <= 0) ** GOTO lbl292
                    v49 /* !! */  = var33_45;
                    block64: while (true) {
                        var30_33 /* !! */  = v49 /* !! */ ;
                        do {
                            var31_39 = var34_50;
lbl292:
                            // WatermarkWidget sources

                            if (var29_30.hasNext()) continue block63;
                            v49 /* !! */  = var23_19;
                            if (var1Fixall < 0L) continue block64;
                        } while (v49 /* !! */  == null);
                        break;
                    }
                    break;
                }
                v44 = var30_33 /* !! */ ;
lbl297:
                // 3 sources

                v33 = (Entity)v44;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return v33;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean N(Entity var1Fixall, int var2_2, int var3_3, byte var4_4) {
        block137: {
            block140: {
                block138: {
                    block139: {
                        block125: {
                            block126: {
                                block135: {
                                    block136: {
                                        block133: {
                                            block134: {
                                                block131: {
                                                    block132: {
                                                        block129: {
                                                            block130: {
                                                                block127: {
                                                                    block128: {
                                                                        block123: {
                                                                            block124: {
                                                                                block121: {
                                                                                    block122: {
                                                                                        block120: {
                                                                                            block118: {
                                                                                                block119: {
                                                                                                    block117: {
                                                                                                        block116: {
                                                                                                            block114: {
                                                                                                                block115: {
                                                                                                                    block112: {
                                                                                                                        block113: {
                                                                                                                            block110: {
                                                                                                                                block111: {
                                                                                                                                    block108: {
                                                                                                                                        block109: {
                                                                                                                                            block106: {
                                                                                                                                                block107: {
                                                                                                                                                    block104: {
                                                                                                                                                        block105: {
                                                                                                                                                            EnumHolder135 = var5_5 = ((long)var2_2 << 32 | (long)var3_3 << 40 >>> 32 | (long)var4_4 << 56 >>> 56) ^ AttackEngine.a;
                                                                                                                                                            var7_6 = EnumHolder135 ^ 61341560789658L;
                                                                                                                                                            var9_7 = EnumHolder135 ^ 93393447738203L;
                                                                                                                                                            Proxy = EnumHolder135 ^ 84018626043814L;
                                                                                                                                                            var11_8 = (int)(Proxy >>> 32);
                                                                                                                                                            var12_9 = (int)(Proxy << 32 >>> 32);
                                                                                                                                                            ShaderManager = EnumHolder135 ^ 65753804891952L;
                                                                                                                                                            var13_10 = ShaderManager >>> 32;
                                                                                                                                                            var15_11 = (int)(ShaderManager << 32 >>> 32);
                                                                                                                                                            Internal36 = EnumHolder135 ^ 89897079573296L;
                                                                                                                                                            var16_12 = Internal36 >>> 8;
                                                                                                                                                            var18_13 = (int)(Internal36 << 56 >>> 56);
                                                                                                                                                            var19_14 = EnumHolder135 ^ 69662165545756L;
                                                                                                                                                            var21_15 = EnumHolder135 ^ 75104990311710L;
                                                                                                                                                            var23_16 = EnumHolder135 ^ 57011799953226L;
                                                                                                                                                            var25_17 = EnumHolder135 ^ 44558322737240L;
                                                                                                                                                            var27_18 = EnumHolder135 ^ 428469509799L;
                                                                                                                                                            var29_19 = EnumHolder135 ^ 129140589316611L;
                                                                                                                                                            ReflectionUtil156 = EnumHolder135 ^ 111346478763126L;
                                                                                                                                                            var31_20 = (int)(ReflectionUtil156 >>> 32);
                                                                                                                                                            var32_21 = (int)(ReflectionUtil156 << 32 >>> 48);
                                                                                                                                                            var33_22 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                                                                                                            var34_23 = EnumHolder135 ^ 104019839802268L;
                                                                                                                                                            var36_24 = ReflectionInterop.a("A", (long)-2851424365896359569L, (long)var5_5);
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    EnumHolder136 = this.y(var1Fixall, var11_8, var12_9);
                                                                                                                                                                    if (var36_24 == null) break block104;
                                                                                                                                                                    if (!EnumHolder136) break block105;
                                                                                                                                                                }
                                                                                                                                                                catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                                                                                                                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-2838353119192201653L, (long)var5_5);
                                                                                                                                                                }
                                                                                                                                                                return false;
                                                                                                                                                            }
                                                                                                                                                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                                                                                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-2838353119192201653L, (long)var5_5);
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        EnumHolder136 = var1Fixall instanceof LivingEntity;
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            RenderUtil08 = var36_24;
                                                                                                                                                            if (var3_3 >= 0) {
                                                                                                                                                                if (RenderUtil08 == null) break block106;
                                                                                                                                                                if (EnumHolder136) break block107;
                                                                                                                                                            }
                                                                                                                                                            ** GOTO lbl64
                                                                                                                                                        }
                                                                                                                                                        catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                                                                                                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-2838353119192201653L, (long)var5_5);
                                                                                                                                                        }
                                                                                                                                                        return true;
                                                                                                                                                    }
                                                                                                                                                    catch (NoWhenBranchMatchedException v10) {
                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v10, (long)-2838353119192201653L, (long)var5_5);
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                EnumHolder136 = ((LivingEntity)var1Fixall).isDead();
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        RenderUtil08 = var36_24;
lbl64:
                                                                                                                                                        // WatermarkWidget sources

                                                                                                                                                        if (RenderUtil08 == null) break block108;
                                                                                                                                                        if (EnumHolder136) break block109;
                                                                                                                                                    }
                                                                                                                                                    catch (NoWhenBranchMatchedException v11) {
                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v11, (long)-2838353119192201653L, (long)var5_5);
                                                                                                                                                    }
                                                                                                                                                    v12 = ((LivingEntity)var1Fixall).isAlive();
                                                                                                                                                    v13 = var36_24;
                                                                                                                                                    if (var4_4 <= 0) {
                                                                                                                                                        if (v13 == null) break block110;
                                                                                                                                                    }
                                                                                                                                                    ** GOTO lbl91
                                                                                                                                                }
                                                                                                                                                catch (NoWhenBranchMatchedException v14) {
                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v14, (long)-2838353119192201653L, (long)var5_5);
                                                                                                                                                }
                                                                                                                                                if (v12 != 0) break block111;
                                                                                                                                            }
                                                                                                                                            catch (NoWhenBranchMatchedException v15) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)v15, (long)-2838353119192201653L, (long)var5_5);
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        EnumHolder136 = true;
                                                                                                                                    }
                                                                                                                                    return EnumHolder136;
                                                                                                                                }
                                                                                                                                v12 = var1Fixall instanceof ArmorStandEntity;
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    v13 = var36_24;
lbl91:
                                                                                                                                    // WatermarkWidget sources

                                                                                                                                    if (var3_3 >= 0) {
                                                                                                                                        if (v13 == null) break block112;
                                                                                                                                        if (v12 == 0) break block113;
                                                                                                                                    }
                                                                                                                                    ** GOTO lbl107
                                                                                                                                }
                                                                                                                                catch (NoWhenBranchMatchedException v16) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v16, (long)-2838353119192201653L, (long)var5_5);
                                                                                                                                }
                                                                                                                                return true;
                                                                                                                            }
                                                                                                                            catch (NoWhenBranchMatchedException v17) {
                                                                                                                                throw ReflectionInterop.a("A", (Object)v17, (long)-2838353119192201653L, (long)var5_5);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        v12 = var1Fixall instanceof CatEntity;
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v13 = var36_24;
lbl107:
                                                                                                                            // WatermarkWidget sources

                                                                                                                            if (var4_4 <= 0) {
                                                                                                                                if (v13 == null) break block114;
                                                                                                                                if (v12 == 0) break block115;
                                                                                                                            }
                                                                                                                            ** GOTO lbl122
                                                                                                                        }
                                                                                                                        catch (NoWhenBranchMatchedException v18) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v18, (long)-2838353119192201653L, (long)var5_5);
                                                                                                                        }
                                                                                                                        return true;
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v19) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v19, (long)-2838353119192201653L, (long)var5_5);
                                                                                                                    }
                                                                                                                }
                                                                                                                v12 = var1Fixall.age;
                                                                                                            }
                                                                                                            try {
                                                                                                                v13 = var36_24;
lbl122:
                                                                                                                // WatermarkWidget sources

                                                                                                                if (v13 == null) break block116;
                                                                                                                if (v12 >= 0) break block117;
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v20) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v20, (long)-2838353119192201653L, (long)var5_5);
                                                                                                            }
                                                                                                            v12 = 1;
                                                                                                        }
                                                                                                        return (boolean)v12;
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            v21 = MovementEngine.v;
                                                                                                            v22 = EntityUtil03.R(var19_14, var1Fixall);
                                                                                                            v23 = Aura.B;
                                                                                                            if (var36_24 == null) break block118;
                                                                                                            if (v23.hW(var13_10, var15_11) != 1) break block119;
                                                                                                        }
                                                                                                        catch (NoWhenBranchMatchedException v24) {
                                                                                                            throw ReflectionInterop.a("A", (Object)v24, (long)-2838353119192201653L, (long)var5_5);
                                                                                                        }
                                                                                                        v25 /* !! */  = (int)AttackEngine.b("b", (int)12763, (long)(4314889138325501377L ^ var5_5));
                                                                                                        break block120;
                                                                                                    }
                                                                                                    catch (NoWhenBranchMatchedException v26) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v26, (long)-2838353119192201653L, (long)var5_5);
                                                                                                    }
                                                                                                }
                                                                                                v23 = Aura.B;
                                                                                            }
                                                                                            v25 /* !! */  = v23.hW(var13_10, var15_11);
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                v27 = v21.N(v22, v25 /* !! */ , var25_17);
                                                                                                v28 = var36_24;
                                                                                                if (var2_2 > 0) {
                                                                                                    if (v28 == null) break block121;
                                                                                                    if (v27 != 0) break block122;
                                                                                                }
                                                                                                ** GOTO lbl170
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v29) {
                                                                                                throw ReflectionInterop.a("A", (Object)v29, (long)-2838353119192201653L, (long)var5_5);
                                                                                            }
                                                                                            return true;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v30) {
                                                                                            throw ReflectionInterop.a("A", (Object)v30, (long)-2838353119192201653L, (long)var5_5);
                                                                                        }
                                                                                    }
                                                                                    v27 = this.r(var1Fixall, var29_19);
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        v28 = var36_24;
lbl170:
                                                                                        // WatermarkWidget sources

                                                                                        if (var3_3 > 0) {
                                                                                            if (v28 == null) break block123;
                                                                                            if (v27 == 0) break block124;
                                                                                        }
                                                                                        ** GOTO lbl189
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v31) {
                                                                                        throw ReflectionInterop.a("A", (Object)v31, (long)-2838353119192201653L, (long)var5_5);
                                                                                    }
                                                                                    return true;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v32) {
                                                                                    throw ReflectionInterop.a("A", (Object)v32, (long)-2838353119192201653L, (long)var5_5);
                                                                                }
                                                                            }
                                                                            v27 = var1Fixall instanceof PlayerEntity;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            v28 = var36_24;
lbl189:
                                                                                            // WatermarkWidget sources

                                                                                            if (v28 == null) break block125;
                                                                                            if (v27 == 0) break block126;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v33) {
                                                                                            throw ReflectionInterop.a("A", (Object)v33, (long)-2838353119192201653L, (long)var5_5);
                                                                                        }
                                                                                        v34 = Intrinsics.areEqual(var1Fixall, Mc.f(var9_7));
                                                                                        if (var36_24 == null) break block127;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v35) {
                                                                                        throw ReflectionInterop.a("A", (Object)v35, (long)-2838353119192201653L, (long)var5_5);
                                                                                    }
                                                                                    if (v34) break block128;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v36) {
                                                                                    throw ReflectionInterop.a("A", (Object)v36, (long)-2838353119192201653L, (long)var5_5);
                                                                                }
                                                                                v27 = EntityUtil27.F(var31_20, (short)var32_21, (PlayerEntity)var1Fixall, var33_22);
                                                                                v37 = var36_24;
                                                                                if (var3_3 >= 0) {
                                                                                    if (v37 == null) break block129;
                                                                                }
                                                                                ** GOTO lbl227
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v38) {
                                                                                throw ReflectionInterop.a("A", (Object)v38, (long)-2838353119192201653L, (long)var5_5);
                                                                            }
                                                                            if (v27 == 0) break block130;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v39) {
                                                                            throw ReflectionInterop.a("A", (Object)v39, (long)-2838353119192201653L, (long)var5_5);
                                                                        }
                                                                    }
                                                                    v34 = true;
                                                                }
                                                                return v34;
                                                            }
                                                            v27 = (int)((PlayerEntity)var1Fixall).isCreative();
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        v37 = var36_24;
lbl227:
                                                                        // WatermarkWidget sources

                                                                        if (v37 == null) break block131;
                                                                        if (v27 == 0) break block132;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v40) {
                                                                        throw ReflectionInterop.a("A", (Object)v40, (long)-2838353119192201653L, (long)var5_5);
                                                                    }
                                                                    v27 = (int)Aura.B.f(var27_18);
                                                                    v41 = var36_24;
                                                                    if (var2_2 > 0) {
                                                                        if (v41 == null) break block131;
                                                                    }
                                                                    ** GOTO lbl255
                                                                }
                                                                catch (NoWhenBranchMatchedException v42) {
                                                                    throw ReflectionInterop.a("A", (Object)v42, (long)-2838353119192201653L, (long)var5_5);
                                                                }
                                                                if (v27 == 0) break block132;
                                                            }
                                                            catch (NoWhenBranchMatchedException v43) {
                                                                throw ReflectionInterop.a("A", (Object)v43, (long)-2838353119192201653L, (long)var5_5);
                                                            }
                                                            return true;
                                                        }
                                                        catch (NoWhenBranchMatchedException v44) {
                                                            throw ReflectionInterop.a("A", (Object)v44, (long)-2838353119192201653L, (long)var5_5);
                                                        }
                                                    }
                                                    v27 = ((PlayerEntity)var1Fixall).getArmor();
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                v41 = var36_24;
lbl255:
                                                                // WatermarkWidget sources

                                                                if (v41 == null) break block133;
                                                                if (v27 != 0) break block134;
                                                            }
                                                            catch (NoWhenBranchMatchedException v45) {
                                                                throw ReflectionInterop.a("A", (Object)v45, (long)-2838353119192201653L, (long)var5_5);
                                                            }
                                                            v27 = (int)Aura.B.M(var7_6);
                                                            v46 = var36_24;
                                                            if (var3_3 >= 0) {
                                                                if (v46 == null) break block133;
                                                            }
                                                            ** GOTO lbl283
                                                        }
                                                        catch (NoWhenBranchMatchedException v47) {
                                                            throw ReflectionInterop.a("A", (Object)v47, (long)-2838353119192201653L, (long)var5_5);
                                                        }
                                                        if (v27 == 0) break block134;
                                                    }
                                                    catch (NoWhenBranchMatchedException v48) {
                                                        throw ReflectionInterop.a("A", (Object)v48, (long)-2838353119192201653L, (long)var5_5);
                                                    }
                                                    return true;
                                                }
                                                catch (NoWhenBranchMatchedException v49) {
                                                    throw ReflectionInterop.a("A", (Object)v49, (long)-2838353119192201653L, (long)var5_5);
                                                }
                                            }
                                            v27 = (int)((PlayerEntity)var1Fixall).isInvisible();
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        v46 = var36_24;
lbl283:
                                                        // WatermarkWidget sources

                                                        if (v46 == null) break block135;
                                                        if (v27 == 0) break block136;
                                                    }
                                                    catch (NoWhenBranchMatchedException v50) {
                                                        throw ReflectionInterop.a("A", (Object)v50, (long)-2838353119192201653L, (long)var5_5);
                                                    }
                                                    v27 = (int)Aura.B.hc(var21_15);
                                                    v51 = var36_24;
                                                    if (var3_3 >= 0) {
                                                        if (v51 == null) break block135;
                                                    }
                                                    ** GOTO lbl313
                                                }
                                                catch (NoWhenBranchMatchedException v52) {
                                                    throw ReflectionInterop.a("A", (Object)v52, (long)-2838353119192201653L, (long)var5_5);
                                                }
                                                if (v27 == 0) break block136;
                                            }
                                            catch (NoWhenBranchMatchedException v53) {
                                                throw ReflectionInterop.a("A", (Object)v53, (long)-2838353119192201653L, (long)var5_5);
                                            }
                                            return true;
                                        }
                                        catch (NoWhenBranchMatchedException v54) {
                                            throw ReflectionInterop.a("A", (Object)v54, (long)-2838353119192201653L, (long)var5_5);
                                        }
                                    }
                                    v27 = ((PlayerEntity)var1Fixall).getTeamColorValue();
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        v51 = var36_24;
lbl313:
                                                        // WatermarkWidget sources

                                                        if (v51 == null) break block125;
                                                        if (v27 != Mc.f(var9_7).getTeamColorValue()) break block126;
                                                    }
                                                    catch (NoWhenBranchMatchedException v55) {
                                                        throw ReflectionInterop.a("A", (Object)v55, (long)-2838353119192201653L, (long)var5_5);
                                                    }
                                                    v27 = (int)Aura.B.C(var23_16);
                                                    if (var36_24 == null) break block125;
                                                }
                                                catch (NoWhenBranchMatchedException v56) {
                                                    throw ReflectionInterop.a("A", (Object)v56, (long)-2838353119192201653L, (long)var5_5);
                                                }
                                                if (v27 == 0) break block126;
                                            }
                                            catch (NoWhenBranchMatchedException v57) {
                                                throw ReflectionInterop.a("A", (Object)v57, (long)-2838353119192201653L, (long)var5_5);
                                            }
                                            v27 = Mc.f(var9_7).getTeamColorValue();
                                            v58 = var36_24;
                                            if (var4_4 < 0) {
                                                if (v58 == null) break block125;
                                            }
                                            ** GOTO lbl350
                                        }
                                        catch (NoWhenBranchMatchedException v59) {
                                            throw ReflectionInterop.a("A", (Object)v59, (long)-2838353119192201653L, (long)var5_5);
                                        }
                                        if (v27 == AttackEngine.b("b", (int)18518, (long)(4066760673494715464L ^ var5_5))) break block126;
                                    }
                                    catch (NoWhenBranchMatchedException v60) {
                                        throw ReflectionInterop.a("A", (Object)v60, (long)-2838353119192201653L, (long)var5_5);
                                    }
                                    return true;
                                }
                                catch (NoWhenBranchMatchedException v61) {
                                    throw ReflectionInterop.a("A", (Object)v61, (long)-2838353119192201653L, (long)var5_5);
                                }
                            }
                            v27 = this.q(var1Fixall, var34_23);
                        }
                        try {
                            try {
                                try {
                                    try {
                                        v58 = var36_24;
lbl350:
                                        // WatermarkWidget sources

                                        if (v58 == null) break block137;
                                        if (v27 == 0) break block138;
                                    }
                                    catch (NoWhenBranchMatchedException v62) {
                                        throw ReflectionInterop.a("A", (Object)v62, (long)-2838353119192201653L, (long)var5_5);
                                    }
                                    v27 = var1Fixall.hasCustomName();
                                    v63 = var36_24;
                                    if (var3_3 >= 0) {
                                        if (v63 == null) break block139;
                                    }
                                    ** GOTO lbl374
                                }
                                catch (NoWhenBranchMatchedException v64) {
                                    throw ReflectionInterop.a("A", (Object)v64, (long)-2838353119192201653L, (long)var5_5);
                                }
                                if (v27 == 0) break block140;
                            }
                            catch (NoWhenBranchMatchedException v65) {
                                throw ReflectionInterop.a("A", (Object)v65, (long)-2838353119192201653L, (long)var5_5);
                            }
                            v27 = Aura.B.p(var16_12, (byte)var18_13);
                        }
                        catch (NoWhenBranchMatchedException v66) {
                            throw ReflectionInterop.a("A", (Object)v66, (long)-2838353119192201653L, (long)var5_5);
                        }
                    }
                    try {
                        v63 = var36_24;
lbl374:
                        // WatermarkWidget sources

                        if (v63 == null) break block137;
                        if (v27 == 0) break block140;
                    }
                    catch (NoWhenBranchMatchedException v67) {
                        throw ReflectionInterop.a("A", (Object)v67, (long)-2838353119192201653L, (long)var5_5);
                    }
                }
                v27 = 1;
                break block137;
            }
            v27 = 0;
        }
        return (boolean)v27;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean y(Entity var1Fixall, int var2_2, int var3_3) {
        block26: {
            block23: {
                block25: {
                    block24: {
                        block21: {
                            EnumHolder135 = var4_4 = ((long)var2_2 << 32 | (long)var3_3 << 32 >>> 32) ^ AttackEngine.a;
                            Proxy = EnumHolder135 ^ 65807559143797L;
                            var6_5 = (int)(Proxy >>> 48);
                            var7_6 = (int)(Proxy << 16 >>> 48);
                            var8_7 = (int)(Proxy << 32 >>> 32);
                            var9_8 = EnumHolder135 ^ 11412352452743L;
                            var11_9 = EnumHolder135 ^ 108138453310292L;
                            var13_10 = EnumHolder135 ^ 8294520969158L;
                            var15_11 = ReflectionInterop.a("A", (long)-1142250026993219289L, (long)var4_4);
                            try {
                                block22: {
                                    try {
                                        try {
                                            try {
                                                ShaderManager = var1Fixall instanceof ShulkerBulletEntity;
                                                if (var15_11 == null) break block21;
                                                if (ShaderManager != 0) break block22;
                                            }
                                            catch (NoWhenBranchMatchedException Internal36) {
                                                throw ReflectionInterop.a("A", (Object)Internal36, (long)-1093114794320040445L, (long)var4_4);
                                            }
                                            ShaderManager = var1Fixall instanceof FireballEntity;
                                            ReflectionUtil156 = var15_11;
                                            if (var2_2 >= 0) {
                                                if (ReflectionUtil156 == null) break block21;
                                            }
                                            ** GOTO lbl43
                                        }
                                        catch (NoWhenBranchMatchedException EnumHolder136) {
                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-1093114794320040445L, (long)var4_4);
                                        }
                                        if (ShaderManager == 0) break block23;
                                    }
                                    catch (NoWhenBranchMatchedException EnumHolder137) {
                                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-1093114794320040445L, (long)var4_4);
                                    }
                                }
                                ShaderManager = ((ProjectileEntity)var1Fixall).isAlive();
                            }
                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-1093114794320040445L, (long)var4_4);
                            }
                        }
                        try {
                            try {
                                ReflectionUtil156 = var15_11;
lbl43:
                                // WatermarkWidget sources

                                if (var2_2 >= 0) {
                                    if (ReflectionUtil156 == null) break block24;
                                    if (ShaderManager == 0) break block23;
                                }
                                ** GOTO lbl59
                            }
                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-1093114794320040445L, (long)var4_4);
                            }
                            cfr_temp_0 = MovementEngine.v.y(EntityUtil03.R(var11_9, var1Fixall), var9_8) - this.T(var13_10);
                            ShaderManager = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                        }
                        catch (NoWhenBranchMatchedException ItemUtil10) {
                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-1093114794320040445L, (long)var4_4);
                        }
                    }
                    try {
                        try {
                            ReflectionUtil156 = var15_11;
lbl59:
                            // WatermarkWidget sources

                            if (var2_2 >= 0) {
                                if (ReflectionUtil156 == null) break block25;
                                if (ShaderManager >= 0) break block23;
                            }
                            ** GOTO lbl73
                        }
                        catch (NoWhenBranchMatchedException v10) {
                            throw ReflectionInterop.a("A", (Object)v10, (long)-1093114794320040445L, (long)var4_4);
                        }
                        ShaderManager = (int)Aura.B.e((short)var6_5, (short)var7_6, var8_7);
                    }
                    catch (NoWhenBranchMatchedException v11) {
                        throw ReflectionInterop.a("A", (Object)v11, (long)-1093114794320040445L, (long)var4_4);
                    }
                }
                try {
                    ReflectionUtil156 = var15_11;
lbl73:
                    // WatermarkWidget sources

                    if (ReflectionUtil156 == null) break block26;
                    if (ShaderManager == 0) break block23;
                }
                catch (NoWhenBranchMatchedException v12) {
                    throw ReflectionInterop.a("A", (Object)v12, (long)-1093114794320040445L, (long)var4_4);
                }
                ShaderManager = 1;
                break block26;
            }
            ShaderManager = 0;
        }
        return (boolean)ShaderManager;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean r(Entity var1Fixall, long var2_2) {
        block102: {
            block101: {
                block100: {
                    block98: {
                        block99: {
                            block96: {
                                block97: {
                                    block94: {
                                        block95: {
                                            block92: {
                                                block93: {
                                                    block86: {
                                                        block87: {
                                                            block85: {
                                                                block104: {
                                                                    block103: {
                                                                        EnumHolder135 = var2_2 = AttackEngine.a ^ var2_2;
                                                                        var4_3 = EnumHolder135 ^ 31555430005452L;
                                                                        var6_4 = EnumHolder135 ^ 56392809652096L;
                                                                        var8_5 = EnumHolder135 ^ 122594313640788L;
                                                                        var10_6 = EnumHolder135 ^ 87093174721521L;
                                                                        var12_7 = EnumHolder135 ^ 14926462788967L;
                                                                        var14_8 = EnumHolder135 ^ 113120147956096L;
                                                                        var16_9 = EnumHolder135 ^ 110591955800674L;
                                                                        var18_10 = EnumHolder135 ^ 135443063418696L;
                                                                        var20_11 = ReflectionInterop.a("A", (long)2702389295159467138L, (long)var2_2);
                                                                        Proxy = var1Fixall instanceof HostileEntity;
                                                                        if (var20_11 == null) ** GOTO lbl44
                                                                        if (!Proxy) break block85;
                                                                        break block103;
                                                                        catch (Exception ShaderManager) {
                                                                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)2698009099215027110L, (long)var2_2);
                                                                        }
                                                                    }
                                                                    Proxy = Aura.B.S(var12_7);
                                                                    Internal36 = var20_11;
                                                                    if (var2_2 < 0L) ** GOTO lbl45
                                                                    if (Internal36 == null) ** GOTO lbl44
                                                                    break block104;
                                                                    catch (Exception ReflectionUtil156) {
                                                                        throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)2698009099215027110L, (long)var2_2);
                                                                    }
                                                                }
                                                                try {
                                                                    block105: {
                                                                        if (Proxy) break block85;
                                                                        break block105;
                                                                        catch (Exception EnumHolder136) {
                                                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)2698009099215027110L, (long)var2_2);
                                                                        }
                                                                    }
                                                                    return true;
                                                                }
                                                                catch (Exception EnumHolder137) {
                                                                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)2698009099215027110L, (long)var2_2);
                                                                }
                                                            }
                                                            try {
                                                                block115: {
                                                                    block114: {
                                                                        block90: {
                                                                            block91: {
                                                                                block112: {
                                                                                    block111: {
                                                                                        block88: {
                                                                                            block89: {
                                                                                                block109: {
                                                                                                    block108: {
                                                                                                        block107: {
                                                                                                            block106: {
                                                                                                                Proxy = Aura.B.u(var18_10);
lbl44:
                                                                                                                // 4 sources

                                                                                                                Internal36 = var20_11;
lbl45:
                                                                                                                // WatermarkWidget sources

                                                                                                                if (Internal36 == null) break block86;
                                                                                                                if (!Proxy) break block87;
                                                                                                                break block106;
                                                                                                                catch (Exception ReflectionUtil157) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)2698009099215027110L, (long)var2_2);
                                                                                                                }
                                                                                                            }
                                                                                                            Proxy = var1Fixall instanceof EndermanEntity;
                                                                                                            if (var20_11 == null) break block88;
                                                                                                            break block107;
                                                                                                            catch (Exception RenderUtil08) {
                                                                                                                throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)2698009099215027110L, (long)var2_2);
                                                                                                            }
                                                                                                        }
                                                                                                        if (!Proxy) break block89;
                                                                                                        break block108;
                                                                                                        catch (Exception ItemUtil10) {
                                                                                                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)2698009099215027110L, (long)var2_2);
                                                                                                        }
                                                                                                    }
                                                                                                    Proxy = ((EndermanEntity)var1Fixall).isAngry();
                                                                                                    v10 = var20_11;
                                                                                                    if (var2_2 < 0L) ** GOTO lbl88
                                                                                                    if (v10 == null) break block88;
                                                                                                    break block109;
                                                                                                    catch (Exception v11) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v11, (long)2698009099215027110L, (long)var2_2);
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    block110: {
                                                                                                        if (Proxy) break block89;
                                                                                                        break block110;
                                                                                                        catch (Exception v12) {
                                                                                                            throw ReflectionInterop.a("A", (Object)v12, (long)2698009099215027110L, (long)var2_2);
                                                                                                        }
                                                                                                    }
                                                                                                    return true;
                                                                                                }
                                                                                                catch (Exception v13) {
                                                                                                    throw ReflectionInterop.a("A", (Object)v13, (long)2698009099215027110L, (long)var2_2);
                                                                                                }
                                                                                            }
                                                                                            Proxy = var1Fixall instanceof ZombifiedPiglinEntity;
                                                                                        }
                                                                                        v10 = var20_11;
lbl88:
                                                                                        // WatermarkWidget sources

                                                                                        if (v10 == null) break block90;
                                                                                        if (!Proxy) break block91;
                                                                                        break block111;
                                                                                        catch (Exception v14) {
                                                                                            throw ReflectionInterop.a("A", (Object)v14, (long)2698009099215027110L, (long)var2_2);
                                                                                        }
                                                                                    }
                                                                                    Proxy = ((ZombifiedPiglinEntity)var1Fixall).isAttacking();
                                                                                    v15 = var20_11;
                                                                                    if (var2_2 <= 0L) ** GOTO lbl118
                                                                                    if (v15 == null) break block90;
                                                                                    break block112;
                                                                                    catch (Exception v16) {
                                                                                        throw ReflectionInterop.a("A", (Object)v16, (long)2698009099215027110L, (long)var2_2);
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    block113: {
                                                                                        if (Proxy) break block91;
                                                                                        break block113;
                                                                                        catch (Exception v17) {
                                                                                            throw ReflectionInterop.a("A", (Object)v17, (long)2698009099215027110L, (long)var2_2);
                                                                                        }
                                                                                    }
                                                                                    return true;
                                                                                }
                                                                                catch (Exception v18) {
                                                                                    throw ReflectionInterop.a("A", (Object)v18, (long)2698009099215027110L, (long)var2_2);
                                                                                }
                                                                            }
                                                                            Proxy = var1Fixall instanceof WolfEntity;
                                                                        }
                                                                        v15 = var20_11;
lbl118:
                                                                        // WatermarkWidget sources

                                                                        if (v15 == null) break block86;
                                                                        if (!Proxy) break block87;
                                                                        break block114;
                                                                        catch (Exception v19) {
                                                                            throw ReflectionInterop.a("A", (Object)v19, (long)2698009099215027110L, (long)var2_2);
                                                                        }
                                                                    }
                                                                    Proxy = ((WolfEntity)var1Fixall).isAttacking();
                                                                    v20 = var20_11;
                                                                    if (var2_2 < 0L) ** GOTO lbl153
                                                                    if (v20 == null) break block86;
                                                                    break block115;
                                                                    catch (Exception v21) {
                                                                        throw ReflectionInterop.a("A", (Object)v21, (long)2698009099215027110L, (long)var2_2);
                                                                    }
                                                                }
                                                                try {
                                                                    block116: {
                                                                        if (Proxy) break block87;
                                                                        break block116;
                                                                        catch (Exception v22) {
                                                                            throw ReflectionInterop.a("A", (Object)v22, (long)2698009099215027110L, (long)var2_2);
                                                                        }
                                                                    }
                                                                    return true;
                                                                }
                                                                catch (Exception v23) {
                                                                    throw ReflectionInterop.a("A", (Object)v23, (long)2698009099215027110L, (long)var2_2);
                                                                }
                                                            }
                                                            catch (Exception var21_12) {
                                                                // empty catch block
                                                            }
                                                        }
                                                        Proxy = var1Fixall instanceof PlayerEntity;
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    v20 = var20_11;
lbl153:
                                                                    // WatermarkWidget sources

                                                                    if (v20 == null) break block92;
                                                                    if (!Proxy) break block93;
                                                                }
                                                                catch (Exception v24) {
                                                                    throw ReflectionInterop.a("A", (Object)v24, (long)2698009099215027110L, (long)var2_2);
                                                                }
                                                                Proxy = Aura.B.K(var10_6);
                                                                v25 = var20_11;
                                                                if (var2_2 > 0L) {
                                                                    if (v25 == null) break block92;
                                                                }
                                                                ** GOTO lbl183
                                                            }
                                                            catch (Exception v26) {
                                                                throw ReflectionInterop.a("A", (Object)v26, (long)2698009099215027110L, (long)var2_2);
                                                            }
                                                            if (Proxy) break block93;
                                                        }
                                                        catch (Exception v27) {
                                                            throw ReflectionInterop.a("A", (Object)v27, (long)2698009099215027110L, (long)var2_2);
                                                        }
                                                        return true;
                                                    }
                                                    catch (Exception v28) {
                                                        throw ReflectionInterop.a("A", (Object)v28, (long)2698009099215027110L, (long)var2_2);
                                                    }
                                                }
                                                Proxy = var1Fixall instanceof PlayerEntity;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    v25 = var20_11;
lbl183:
                                                                    // WatermarkWidget sources

                                                                    if (v25 == null) break block94;
                                                                    if (!Proxy) break block95;
                                                                }
                                                                catch (Exception v29) {
                                                                    throw ReflectionInterop.a("A", (Object)v29, (long)2698009099215027110L, (long)var2_2);
                                                                }
                                                                Proxy = Aura.B.J(var14_8);
                                                                if (var20_11 == null) break block94;
                                                            }
                                                            catch (Exception v30) {
                                                                throw ReflectionInterop.a("A", (Object)v30, (long)2698009099215027110L, (long)var2_2);
                                                            }
                                                            if (!Proxy) break block95;
                                                        }
                                                        catch (Exception v31) {
                                                            throw ReflectionInterop.a("A", (Object)v31, (long)2698009099215027110L, (long)var2_2);
                                                        }
                                                        Proxy = this.a(var8_5, (PlayerEntity)var1Fixall);
                                                        v32 = var20_11;
                                                        if (var2_2 >= 0L) {
                                                            if (v32 == null) break block94;
                                                        }
                                                        ** GOTO lbl220
                                                    }
                                                    catch (Exception v33) {
                                                        throw ReflectionInterop.a("A", (Object)v33, (long)2698009099215027110L, (long)var2_2);
                                                    }
                                                    if (!Proxy) break block95;
                                                }
                                                catch (Exception v34) {
                                                    throw ReflectionInterop.a("A", (Object)v34, (long)2698009099215027110L, (long)var2_2);
                                                }
                                                return true;
                                            }
                                            catch (Exception v35) {
                                                throw ReflectionInterop.a("A", (Object)v35, (long)2698009099215027110L, (long)var2_2);
                                            }
                                        }
                                        Proxy = var1Fixall instanceof VillagerEntity;
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    v32 = var20_11;
lbl220:
                                                    // WatermarkWidget sources

                                                    if (v32 == null) break block96;
                                                    if (!Proxy) break block97;
                                                }
                                                catch (Exception v36) {
                                                    throw ReflectionInterop.a("A", (Object)v36, (long)2698009099215027110L, (long)var2_2);
                                                }
                                                Proxy = Aura.B.hZ(var4_3);
                                                v37 = var20_11;
                                                if (var2_2 >= 0L) {
                                                    if (v37 == null) break block96;
                                                }
                                                ** GOTO lbl248
                                            }
                                            catch (Exception v38) {
                                                throw ReflectionInterop.a("A", (Object)v38, (long)2698009099215027110L, (long)var2_2);
                                            }
                                            if (Proxy) break block97;
                                        }
                                        catch (Exception v39) {
                                            throw ReflectionInterop.a("A", (Object)v39, (long)2698009099215027110L, (long)var2_2);
                                        }
                                        return true;
                                    }
                                    catch (Exception v40) {
                                        throw ReflectionInterop.a("A", (Object)v40, (long)2698009099215027110L, (long)var2_2);
                                    }
                                }
                                Proxy = var1Fixall instanceof MobEntity;
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            v37 = var20_11;
lbl248:
                                            // WatermarkWidget sources

                                            if (v37 == null) break block98;
                                            if (!Proxy) break block99;
                                        }
                                        catch (Exception v41) {
                                            throw ReflectionInterop.a("A", (Object)v41, (long)2698009099215027110L, (long)var2_2);
                                        }
                                        Proxy = Aura.B.hX(var16_9);
                                        v42 = var20_11;
                                        if (var2_2 >= 0L) {
                                            if (v42 == null) break block98;
                                        }
                                        ** GOTO lbl274
                                    }
                                    catch (Exception v43) {
                                        throw ReflectionInterop.a("A", (Object)v43, (long)2698009099215027110L, (long)var2_2);
                                    }
                                    if (Proxy) break block99;
                                }
                                catch (Exception v44) {
                                    throw ReflectionInterop.a("A", (Object)v44, (long)2698009099215027110L, (long)var2_2);
                                }
                                return true;
                            }
                            catch (Exception v45) {
                                throw ReflectionInterop.a("A", (Object)v45, (long)2698009099215027110L, (long)var2_2);
                            }
                        }
                        Proxy = var1Fixall instanceof AnimalEntity;
                    }
                    try {
                        try {
                            v42 = var20_11;
lbl274:
                            // WatermarkWidget sources

                            if (var2_2 >= 0L) {
                                if (v42 == null) break block100;
                                if (!Proxy) break block101;
                            }
                            ** GOTO lbl288
                        }
                        catch (Exception v46) {
                            throw ReflectionInterop.a("A", (Object)v46, (long)2698009099215027110L, (long)var2_2);
                        }
                        Proxy = Aura.B.hH(var6_4);
                    }
                    catch (Exception v47) {
                        throw ReflectionInterop.a("A", (Object)v47, (long)2698009099215027110L, (long)var2_2);
                    }
                }
                try {
                    v42 = var20_11;
lbl288:
                    // WatermarkWidget sources

                    if (v42 == null) break block102;
                    if (Proxy) break block101;
                }
                catch (Exception v48) {
                    throw ReflectionInterop.a("A", (Object)v48, (long)2698009099215027110L, (long)var2_2);
                }
                Proxy = true;
                break block102;
            }
            Proxy = false;
        }
        return Proxy;
    }

    private final boolean q(Entity entity, long l10) {
        float f10;
        block2: {
            block3: {
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x189038F30CBDL;
                long l13 = l11 ^ 0x36FD2AC7F9D0L;
                long l14 = l11 ^ 0x420C9D44A952L;
                int n10 = (int)(l14 >>> 48);
                int n11 = (int)(l14 << 16 >>> 48);
                int n12 = (int)(l14 << 32 >>> 32);
                long l15 = l11 ^ 0x157A2A3C13FCL;
                CallSite callSite = ReflectionInterop.a("A", (long)3755996961533480221L, (long)l10);
                try {
                    float f11 = MovementEngine.v.y(Aura.B.hI((char)n10, (short)n11, n12).k().V(l13, entity), l12) - this.T(l15);
                    f10 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                    if (callSite == null) break block2;
                    if (f10 > 0) break block3;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)3814103667067431481L, (long)l10);
                }
                f10 = 1.0f;
                break block2;
            }
            f10 = 0.0f;
        }
        return (boolean)f10;
    }

    private final float d(LivingEntity livingEntity, long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x68191B4EE872L;
        return (float)Math.abs(MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(livingEntity.getZ() - Mc.f(l11).getZ(), livingEntity.getX() - Mc.f(l11).getX())) - 90.0)) - (double)MathHelper.wrapDegrees((float)Mc.f(l11).getYaw()));
    }

    private final float T(long l10) {
        float f10;
        block15: {
            Aura od2;
            long l11;
            block14: {
                boolean bl2;
                block12: {
                    CallSite callSite;
                    long l12;
                    block13: {
                        block11: {
                            block10: {
                                long l13 = l10 = a ^ l10;
                                long l14 = l13 ^ 0x1F11F0E3133BL;
                                l12 = l13 ^ 0x58B755890351L;
                                l11 = l13 ^ 0x4576F098BDFCL;
                                long l15 = l13 ^ 0x77DDC2806DE6L;
                                f10 = Aura.B.ho(l11) + WatermarkWidget.0f;
                                callSite = ReflectionInterop.a("A", (long)1156861349603535119L, (long)l10);
                                try {
                                    try {
                                        bl2 = Mc.f(l14).isGliding();
                                        if (callSite == null) break block10;
                                        if (bl2) break block11;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1223975250917101099L, (long)l10);
                                    }
                                    bl2 = MaceElytraTarget.Q.Z(l15);
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1223975250917101099L, (long)l10);
                                }
                            }
                            try {
                                if (callSite == null) break block12;
                                if (!bl2) break block13;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1223975250917101099L, (long)l10);
                            }
                        }
                        f10 += 64.0f;
                    }
                    try {
                        od2 = Aura.B;
                        if (callSite == null) break block14;
                        bl2 = od2.G(l12).k().w();
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)1223975250917101099L, (long)l10);
                    }
                }
                if (bl2) break block15;
                od2 = Aura.B;
            }
            f10 = od2.ho(l11);
        }
        return f10;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void j(long a, @NotNull Function0 action) {
        block14: {
            block15: {
                EnumHolder135 = a = AttackEngine.a ^ a;
                Proxy = EnumHolder135 ^ 101396529616884L;
                var4_3 = (int)(Proxy >>> 48);
                var5_4 = (int)(Proxy << 16 >>> 32);
                var6_5 = (int)(Proxy << 48 >>> 48);
                var7_6 = EnumHolder135 ^ 25477171909220L;
                var9_7 = EnumHolder135 ^ 133630860141527L;
                ShaderManager = ReflectionInterop.a("A", (long)5870403041873111157L, (long)a);
                Intrinsics.checkNotNullParameter(action, (String)AttackEngine.a("s", (int)13370, (long)(5456989820892345608L ^ a)));
                var11_8 = ShaderManager;
                Internal36 = Mc.i((char)var4_3, var5_4, (short)var6_5).getPlayers();
                Intrinsics.checkNotNullExpressionValue(Internal36, (String)AttackEngine.a("s", (int)12795, (long)(7403843545741619402L ^ a)));
                var13_9 = Internal36;
                var14_10 = false;
                var15_11 = var13_9;
                var16_12 /* !! */  = new ArrayList<E>();
                var17_13 = false;
                var18_16 = var15_11.iterator();
                block6: while (var18_16.hasNext()) {
                    block13: {
                        var19_19 = var18_16.next();
                        try {
                            if (a <= 0L) break block13;
                            ReflectionUtil156 /* !! */  = var19_19;
                            while (true) {
                                EnumHolder136 = ReflectionUtil156 /* !! */  instanceof OtherClientPlayerEntity;
                                if (var11_8 == null) break block13;
                                if (!EnumHolder136) continue block6;
                                break;
                            }
                        }
                        catch (NoWhenBranchMatchedException EnumHolder137) {
                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)5874466547599134545L, (long)a);
                        }
                        EnumHolder136 = var16_12 /* !! */ .add(var19_19);
                    }
                    if (var11_8 != null) continue;
                    ReflectionUtil156 /* !! */  = (T)new int[3];
                    if (a < 0L) ** continue;
                    ReflectionInterop.a("A", ReflectionUtil156 /* !! */ , (long)5865875332875522780L, (long)a);
                    break;
                }
                var12_20 = (List)var16_12 /* !! */ ;
                var13_9 = var12_20;
                var14_10 = false;
                var15_11 = var13_9.iterator();
                block8: while (var15_11.hasNext()) {
                    ReflectionUtil157 = var15_11;
                    if (a <= 0L) break block14;
                    var16_12 /* !! */  = ReflectionUtil157.next();
                    var17_14 = (OtherClientPlayerEntity)var16_12 /* !! */ ;
                    var18_17 = false;
                    try {
                        AttackEngine.k.u((PlayerEntity)var17_14, var9_7);
                        while (var11_8 != null) {
                            if (var11_8 != null) continue block8;
                            if (a < 0L) continue;
                            break block8;
                        }
                        break block15;
                    }
                    catch (NoWhenBranchMatchedException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)5874466547599134545L, (long)a);
                    }
                }
                action.invoke();
                var13_9 = var12_20;
                var14_10 = false;
            }
            ReflectionUtil157 = var15_11 = var13_9.iterator();
        }
        block10: while (var15_11.hasNext()) {
            var16_12 /* !! */  = var15_11.next();
            var17_15 = (OtherClientPlayerEntity)var16_12 /* !! */ ;
            var18_18 = false;
            try {
                AttackEngine.k.e((PlayerEntity)var17_15, var7_6);
                do {
                    ItemUtil10 = var11_8;
                    if (a >= 0L) {
                        if (ItemUtil10 == null) break block10;
                        ItemUtil10 = var11_8;
                    }
                    if (ItemUtil10 != null) continue block10;
                } while (a < 0L);
                break;
            }
            catch (NoWhenBranchMatchedException v10) {
                throw ReflectionInterop.a("A", (Object)v10, (long)5874466547599134545L, (long)a);
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void u(PlayerEntity var1Fixall, long var2_2) {
        block26: {
            block28: {
                block27: {
                    block25: {
                        block22: {
                            block23: {
                                block24: {
                                    EnumHolder135 = var2_2 = AttackEngine.a ^ var2_2;
                                    var4_3 = EnumHolder135 ^ 68779988749568L;
                                    var6_4 = EnumHolder135 ^ 66031126132901L;
                                    var8_5 = EnumHolder135 ^ 25772158323914L;
                                    var10_6 = EnumHolder135 ^ 69722424290879L;
                                    Proxy = EnumHolder135 ^ 101479880663941L;
                                    var12_7 = (int)(Proxy >>> 32);
                                    var13_8 = (int)(Proxy << 32 >>> 48);
                                    var14_9 = (int)(Proxy << 48 >>> 48);
                                    var15_10 = ReflectionInterop.a("A", (long)4994127599416261708L, (long)var2_2);
                                    try {
                                        try {
                                            try {
                                                ShaderManager = this.b(var4_3, var1Fixall);
                                                if (var15_10 == null) break block22;
                                                if (ShaderManager != 0) break block23;
                                            }
                                            catch (NoWhenBranchMatchedException Internal36) {
                                                throw ReflectionInterop.a("A", (Object)Internal36, (long)5025776196476590952L, (long)var2_2);
                                            }
                                            Intrinsics.checkNotNull(var1Fixall, (String)AttackEngine.a("s", (int)31901, (long)(3038709317926824336L ^ var2_2)));
                                            ((Resolvable)var1Fixall).savePosition(Vec3d.ZERO);
                                            if (!Intrinsics.areEqual(Aura.B.hL(), var1Fixall)) break block24;
                                        }
                                        catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                            throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)5025776196476590952L, (long)var2_2);
                                        }
                                        EnumHolder136 = ((Entity)var1Fixall).getBoundingBox();
                                        Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)AttackEngine.a("s", (int)12489, (long)(8823369405284312518L ^ var2_2)));
                                        ElytraTarget.S.P(var8_5, EnumHolder136);
                                    }
                                    catch (NoWhenBranchMatchedException EnumHolder137) {
                                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)5025776196476590952L, (long)var2_2);
                                    }
                                }
                                return;
                            }
                            Intrinsics.checkNotNull(var1Fixall, (String)AttackEngine.a("s", (int)30953, (long)(7271564082196164069L ^ var2_2)));
                            ((Resolvable)var1Fixall).savePosition(EntityUtil03.R(var10_6, (Entity)var1Fixall));
                            ShaderManager = (int)((LivingEntity)var1Fixall).isGliding();
                        }
                        try {
                            try {
                                ReflectionUtil157 = var15_10;
                                if (var2_2 > 0L) {
                                    if (ReflectionUtil157 == null) break block25;
                                    if (ShaderManager == 0) break block26;
                                }
                                ** GOTO lbl62
                            }
                            catch (NoWhenBranchMatchedException RenderUtil08) {
                                throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)5025776196476590952L, (long)var2_2);
                            }
                            ShaderManager = (int)ElytraTarget.S.Z(var6_4);
                        }
                        catch (NoWhenBranchMatchedException ItemUtil10) {
                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)5025776196476590952L, (long)var2_2);
                        }
                    }
                    try {
                        try {
                            try {
                                if (var2_2 <= 0L) break block27;
                                ReflectionUtil157 = var15_10;
lbl62:
                                // WatermarkWidget sources

                                if (ReflectionUtil157 == null) break block27;
                                if (ShaderManager == 0) break block26;
                            }
                            catch (NoWhenBranchMatchedException v10) {
                                throw ReflectionInterop.a("A", (Object)v10, (long)5025776196476590952L, (long)var2_2);
                            }
                            v11 = ElytraTarget.S.Uv(var12_7, (char)var13_8, (char)var14_9);
                            if (var15_10 == null) break block28;
                        }
                        catch (NoWhenBranchMatchedException v12) {
                            throw ReflectionInterop.a("A", (Object)v12, (long)5025776196476590952L, (long)var2_2);
                        }
                        cfr_temp_0 = v11 - 0.0f;
                        ShaderManager = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                    }
                    catch (NoWhenBranchMatchedException v13) {
                        throw ReflectionInterop.a("A", (Object)v13, (long)5025776196476590952L, (long)var2_2);
                    }
                }
                try {
                    if (ShaderManager <= 0) break block26;
                    v11 = ElytraTarget.S.Uv(var12_7, (char)var13_8, (char)var14_9);
                }
                catch (NoWhenBranchMatchedException v14) {
                    throw ReflectionInterop.a("A", (Object)v14, (long)5025776196476590952L, (long)var2_2);
                }
            }
            var16_11 = v11;
            var17_12 = ((Entity)var1Fixall).getX() + (((Entity)var1Fixall).getX() - var1Fixall.lastX) * (double)var16_11;
            var19_13 = ((Entity)var1Fixall).getY() + (((Entity)var1Fixall).getY() - var1Fixall.lastY) * (double)var16_11;
            var21_14 = ((Entity)var1Fixall).getZ() + (((Entity)var1Fixall).getZ() - var1Fixall.lastZ) * (double)var16_11;
            try {
                var1Fixall.setPosition(var17_12, var19_13, var21_14);
                if (var2_2 > 0L && Intrinsics.areEqual(Aura.B.hL(), var1Fixall)) {
                    ElytraTarget.S.P(var8_5, new Box(var17_12 - 0.3, var19_13 + 0.0, var21_14 - 0.3, var17_12 + 0.3, var19_13 + 0.6, var21_14 + 0.3));
                }
            }
            catch (NoWhenBranchMatchedException v15) {
                throw ReflectionInterop.a("A", (Object)v15, (long)5025776196476590952L, (long)var2_2);
            }
        }
    }

    private final void e(PlayerEntity playerEntity, long l10) {
        block5: {
            Resolvable resolvable;
            block4: {
                l10 = a ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)8430134002703470079L, (long)l10);
                Intrinsics.checkNotNull(playerEntity, (String)((Object)AttackEngine.a("s", (int)30953, (long)(0x64E9A7A326F19C56L ^ l10))));
                CallSite callSite2 = callSite;
                try {
                    try {
                        resolvable = (Resolvable)playerEntity;
                        if (callSite2 == null) break block4;
                        if (Intrinsics.areEqual(resolvable.getSavedPosition(), Vec3d.ZERO)) break block5;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8362140453715503835L, (long)l10);
                    }
                    playerEntity.setPosition(((Resolvable)playerEntity).getSavedPosition());
                    resolvable = (Resolvable)playerEntity;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)8362140453715503835L, (long)l10);
                }
            }
            resolvable.savePosition(Vec3d.ZERO);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean a(long var1Fixall, PlayerEntity var3_2) {
        block76: {
            block72: {
                block75: {
                    block74: {
                        block73: {
                            block71: {
                                block69: {
                                    block70: {
                                        block68: {
                                            block66: {
                                                block67: {
                                                    block65: {
                                                        block63: {
                                                            block64: {
                                                                block60: {
                                                                    block58: {
                                                                        block59: {
                                                                            block56: {
                                                                                block57: {
                                                                                    EnumHolder135 = var1Fixall = AttackEngine.a ^ var1Fixall;
                                                                                    var4_3 = EnumHolder135 ^ 86846641080844L;
                                                                                    var6_4 = EnumHolder135 ^ 65442856777413L;
                                                                                    var8_5 = ReflectionInterop.a("A", (long)665035939532075064L, (long)var1Fixall);
                                                                                    try {
                                                                                        try {
                                                                                            Proxy = var3_2;
                                                                                            if (var8_5 == null) break block56;
                                                                                            if (!Intrinsics.areEqual(Proxy, Mc.f(var4_3))) break block57;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException ShaderManager) {
                                                                                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)705726949998892828L, (long)var1Fixall);
                                                                                        }
                                                                                        return false;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException Internal36) {
                                                                                        throw ReflectionInterop.a("A", (Object)Internal36, (long)705726949998892828L, (long)var1Fixall);
                                                                                    }
                                                                                }
                                                                                Proxy = var3_2;
                                                                            }
                                                                            var9_6 = CollectionsKt.toList(EntityUtil31.V(Proxy, var6_4));
                                                                            var11_7 = var9_6;
                                                                            var12_9 = false;
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            ReflectionUtil156 = var11_7;
                                                                                            if (var8_5 == null) break block58;
                                                                                            if (!(ReflectionUtil156 instanceof Collection)) break block59;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException EnumHolder136) {
                                                                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)705726949998892828L, (long)var1Fixall);
                                                                                        }
                                                                                        ReflectionUtil156 = (Collection)var11_7;
                                                                                        if (var8_5 == null) break block58;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)705726949998892828L, (long)var1Fixall);
                                                                                    }
                                                                                    if (!ReflectionUtil156.isEmpty()) break block59;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                                    throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)705726949998892828L, (long)var1Fixall);
                                                                                }
                                                                                RenderUtil08 = true;
                                                                                break block60;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)705726949998892828L, (long)var1Fixall);
                                                                            }
                                                                        }
                                                                        ReflectionUtil156 = var11_7;
                                                                    }
                                                                    block44: for (Object var14_14 : ReflectionUtil156) {
                                                                        var15_16 /* !! */  = (ItemStack)var14_14;
                                                                        var16_18 = false;
                                                                        v10 = Intrinsics.areEqual(var15_16 /* !! */ .getItem(), Items.AIR);
                                                                        do {
                                                                            v11 = var8_5;
                                                                            do {
                                                                                block62: {
                                                                                    block61: {
                                                                                        if (v11 != null) {
                                                                                            try {
                                                                                                if (v10) break block61;
                                                                                                v10 = var15_16 /* !! */ .isDamaged();
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v12) {
                                                                                                throw ReflectionInterop.a("A", (Object)v12, (long)705726949998892828L, (long)var1Fixall);
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            if (var8_5 == null) break block62;
                                                                                            if (v10) break block61;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v13) {
                                                                                            throw ReflectionInterop.a("A", (Object)v13, (long)705726949998892828L, (long)var1Fixall);
                                                                                        }
                                                                                        v10 = true;
                                                                                        break block62;
                                                                                    }
                                                                                    v10 = false;
                                                                                }
                                                                                if (v10) continue block44;
                                                                                v14 = false;
                                                                                v11 = var8_5;
                                                                            } while (var1Fixall < 0L);
                                                                        } while (v11 == null);
                                                                        break block60;
                                                                    }
                                                                    RenderUtil08 = true;
                                                                }
                                                                var10_21 = RenderUtil08;
                                                                var12_10 = var9_6;
                                                                var13_13 = false;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                v15 = var12_10;
                                                                                if (var8_5 == null) break block63;
                                                                                if (!(v15 instanceof Collection)) break block64;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v16) {
                                                                                throw ReflectionInterop.a("A", (Object)v16, (long)705726949998892828L, (long)var1Fixall);
                                                                            }
                                                                            v15 = (Collection)var12_10;
                                                                            if (var8_5 == null) break block63;
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v17) {
                                                                            throw ReflectionInterop.a("A", (Object)v17, (long)705726949998892828L, (long)var1Fixall);
                                                                        }
                                                                        if (!v15.isEmpty()) break block64;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v18) {
                                                                        throw ReflectionInterop.a("A", (Object)v18, (long)705726949998892828L, (long)var1Fixall);
                                                                    }
                                                                    v19 = true;
                                                                    break block65;
                                                                }
                                                                catch (NoWhenBranchMatchedException v20) {
                                                                    throw ReflectionInterop.a("A", (Object)v20, (long)705726949998892828L, (long)var1Fixall);
                                                                }
                                                            }
                                                            v15 = var12_10;
                                                        }
                                                        var14_14 = v15.iterator();
                                                        while (var14_14.hasNext()) {
                                                            var16_19 /* !! */  = var15_16 /* !! */  = var14_14.next();
                                                            var17_22 = false;
                                                            v21 = var16_19 /* !! */ .isEnchantable();
                                                            while (!v21) {
                                                                v21 = false;
                                                                if (var1Fixall <= 0L || var8_5 == null) continue;
                                                                break block65;
                                                            }
                                                        }
                                                        v19 = true;
                                                    }
                                                    var11_8 = v19;
                                                    var12_11 = Intrinsics.areEqual(var3_2.getOffHandStack().getItem(), Items.AIR);
                                                    var14_14 = var9_6;
                                                    var15_17 = false;
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    v22 = var14_14;
                                                                    if (var8_5 == null) break block66;
                                                                    if (!(v22 instanceof Collection)) break block67;
                                                                }
                                                                catch (NoWhenBranchMatchedException v23) {
                                                                    throw ReflectionInterop.a("A", (Object)v23, (long)705726949998892828L, (long)var1Fixall);
                                                                }
                                                                v22 = (Collection)var14_14;
                                                                if (var8_5 == null) break block66;
                                                            }
                                                            catch (NoWhenBranchMatchedException v24) {
                                                                throw ReflectionInterop.a("A", (Object)v24, (long)705726949998892828L, (long)var1Fixall);
                                                            }
                                                            if (!v22.isEmpty()) break block67;
                                                        }
                                                        catch (NoWhenBranchMatchedException v25) {
                                                            throw ReflectionInterop.a("A", (Object)v25, (long)705726949998892828L, (long)var1Fixall);
                                                        }
                                                        v26 = false;
                                                        break block68;
                                                    }
                                                    catch (NoWhenBranchMatchedException v27) {
                                                        throw ReflectionInterop.a("A", (Object)v27, (long)705726949998892828L, (long)var1Fixall);
                                                    }
                                                }
                                                v22 = var14_14;
                                            }
                                            var16_20 = v22.iterator();
                                            while (var16_20.hasNext()) {
                                                var17_23 = var16_20.next();
                                                var18_24 = (ItemStack)var17_23;
                                                var19_25 = false;
                                                v28 = AttackEngine.G.contains(var18_24.getItem());
                                                while (v28) {
                                                    v28 = true;
                                                    if (var1Fixall <= 0L || var8_5 == null) continue;
                                                    break block68;
                                                }
                                            }
                                            v26 = false;
                                        }
                                        var13_13 = v26;
                                        try {
                                            v29 = Intrinsics.areEqual(var3_2.getMainHandStack().getItem(), Items.AIR);
                                            if (var8_5 == null) break block69;
                                            if (v29) break block70;
                                        }
                                        catch (NoWhenBranchMatchedException v30) {
                                            throw ReflectionInterop.a("A", (Object)v30, (long)705726949998892828L, (long)var1Fixall);
                                        }
                                        v29 = true;
                                        break block69;
                                    }
                                    v29 = false;
                                }
                                var14_15 = v29;
                                try {
                                    v31 = var10_21;
                                    v32 = var8_5;
                                    if (var1Fixall >= 0L) {
                                        if (v32 == null) break block71;
                                        if (!v31) break block72;
                                    }
                                    ** GOTO lbl195
                                }
                                catch (NoWhenBranchMatchedException v33) {
                                    throw ReflectionInterop.a("A", (Object)v33, (long)705726949998892828L, (long)var1Fixall);
                                }
                                v31 = var11_8;
                            }
                            try {
                                v32 = var8_5;
lbl195:
                                // WatermarkWidget sources

                                if (var1Fixall >= 0L) {
                                    if (v32 == null) break block73;
                                    if (!v31) break block72;
                                }
                                ** GOTO lbl206
                            }
                            catch (NoWhenBranchMatchedException v34) {
                                throw ReflectionInterop.a("A", (Object)v34, (long)705726949998892828L, (long)var1Fixall);
                            }
                            v31 = var12_11;
                        }
                        try {
                            v32 = var8_5;
lbl206:
                            // WatermarkWidget sources

                            if (var1Fixall >= 0L) {
                                if (v32 == null) break block74;
                                if (!v31) break block72;
                            }
                            ** GOTO lbl217
                        }
                        catch (NoWhenBranchMatchedException v35) {
                            throw ReflectionInterop.a("A", (Object)v35, (long)705726949998892828L, (long)var1Fixall);
                        }
                        v31 = var13_13;
                    }
                    try {
                        v32 = var8_5;
lbl217:
                        // WatermarkWidget sources

                        if (var1Fixall > 0L) {
                            if (v32 == null) break block75;
                            if (!v31) break block72;
                        }
                        ** GOTO lbl228
                    }
                    catch (NoWhenBranchMatchedException v36) {
                        throw ReflectionInterop.a("A", (Object)v36, (long)705726949998892828L, (long)var1Fixall);
                    }
                    v31 = var14_15;
                }
                try {
                    v32 = var8_5;
lbl228:
                    // WatermarkWidget sources

                    if (v32 == null) break block76;
                    if (!v31) break block72;
                }
                catch (NoWhenBranchMatchedException v37) {
                    throw ReflectionInterop.a("A", (Object)v37, (long)705726949998892828L, (long)var1Fixall);
                }
                v31 = true;
                break block76;
            }
            v31 = false;
        }
        return v31;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final boolean b(long a, @NotNull PlayerEntity player) {
        block26: {
            block20: {
                block25: {
                    block23: {
                        block24: {
                            block21: {
                                block22: {
                                    block18: {
                                        block19: {
                                            a = AttackEngine.a ^ a;
                                            EnumHolder135 = ReflectionInterop.a("A", (long)9196521352784709282L, (long)a);
                                            Intrinsics.checkNotNullParameter(player, (String)AttackEngine.a("s", (int)5029, (long)(6701268616107621442L ^ a)));
                                            var4_3 = EnumHolder135;
                                            try {
                                                cfr_temp_0 = player.getX() - player.lastX;
                                                Proxy = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                if (var4_3 == null) break block18;
                                                if (Proxy != false) break block19;
                                            }
                                            catch (NoWhenBranchMatchedException ShaderManager) {
                                                throw ReflectionInterop.a("A", (Object)ShaderManager, (long)9174126234629628294L, (long)a);
                                            }
                                            Proxy = (double)true;
                                            break block18;
                                        }
                                        Proxy = (double)false;
                                    }
                                    try {
                                        try {
                                            if (a < 0L) break block20;
                                            if (Proxy != false) {
                                                cfr_tempFixall = player.getY() - player.lastY;
                                                Proxy = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                if (var4_3 == null) break block21;
                                            }
                                            ** GOTO lbl61
                                        }
                                        catch (NoWhenBranchMatchedException Internal36) {
                                            throw ReflectionInterop.a("A", (Object)Internal36, (long)9174126234629628294L, (long)a);
                                        }
                                        if (Proxy != false) break block22;
                                    }
                                    catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                        throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)9174126234629628294L, (long)a);
                                    }
                                    Proxy = (double)true;
                                    break block21;
                                }
                                Proxy = (double)false;
                            }
                            try {
                                try {
                                    if (a < 0L) break block20;
                                    if (Proxy != false) {
                                        cfr_temp_2 = player.getZ() - player.lastZ;
                                        Proxy = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                        if (var4_3 == null) break block23;
                                    }
                                    ** GOTO lbl61
                                }
                                catch (NoWhenBranchMatchedException EnumHolder136) {
                                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)9174126234629628294L, (long)a);
                                }
                                if (Proxy != false) break block24;
                            }
                            catch (NoWhenBranchMatchedException EnumHolder137) {
                                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)9174126234629628294L, (long)a);
                            }
                            Proxy = (double)true;
                            break block23;
                        }
                        Proxy = (double)false;
                    }
                    try {
                        if (a <= 0L) break block20;
                        if (Proxy != false) break block25;
lbl61:
                        // 3 sources

                        Proxy = (double)true;
                        break block20;
                    }
                    catch (NoWhenBranchMatchedException ReflectionUtil157) {
                        throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)9174126234629628294L, (long)a);
                    }
                }
                Proxy = (double)false;
            }
            try {
                RenderUtil08 = ReflectionInterop.a("A", (long)9172692183662098977L, (long)a);
                if (a >= 0L) {
                    if (RenderUtil08 != null) break block26;
                    RenderUtil08 = new int[WatermarkWidget];
                }
                ReflectionInterop.a("A", (Object)RenderUtil08, (long)9192973106690881701L, (long)a);
            }
            catch (NoWhenBranchMatchedException ItemUtil10) {
                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)9174126234629628294L, (long)a);
            }
        }
        return (boolean)Proxy;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AttackEngine.a = KeyCombiner.a(1269064735213104929L, 4692659957260635870L, MethodHandles.lookup().lookupClass()).a(236574847562039L);
                        var20 = AttackEngine.a ^ 24965156453704L;
                        AttackEngine.d = new HashMap<K, V>(13);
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
                        var18_3 = new String[7];
                        var16_4 = 0;
                        var15_5 = "\u0015M\u00e2\u001d\u0095\u00af\u00bf0y\u009e\u0015N\u001a{>\u00dc \u0099\u0082\u00ee\u0080\u00c2\u000fK\u00d1^\u00a1\u00c0\u00d5\b\u00ee@\u00dc\u0002\u00fa\u008f\u00d9&\u0099\u00ac\b\u00b3\u0085L\u00cf;8\u00b3\u00ab\u0010W\u0089D#\u00cb\u00cf\"\u0089\u0094\u00c1\u00bc\u00e3\u00f0EG\u00ec \b\u0091\u00dd\u00a0\u00faG\u00ec\u00bd\u00f8\u00b9\u0014\u00ae`*\u00884\u000e([\u000b\u00d1\u00a4\u00ebA\u00a7\nG\u00c1\u0085\u00c1\u00dalx\u0003\u00b8\u00a2\u001d\u00ecV\u00daC\u00eaA\u001eM\u008f\u00ca=\\\u00bb!r\u0087\u00cf\u001dJ\u00e7\u00d9b\u00eao:57L\u0082\u00db\u00e3\u00d0\u0092\u00d7F\u00a6\u0004\u00d2~S\u0096\u0088\u00e2D)_\u00ec`F\u00dc\u00e0]^\u00c5\u00d7NZ\u00d3PM\u001c\u008f\u0014\u001b\u0003 \u00a3\u008f} \f\u001d\rO\u00ca(\f\u00d1\u00df\u0098)\u001fFl\u00d6\u008f\u00f4\u00de\u00f0:\u00c3\u00bfs\u00c6\u00ebl\u00dc8.a7\u000e\u0088\u00dc\u00d7\u00f8\u00dd\u00a3\u00d5\u008b\n\u00dd\u00b4\u0080\u001f\u008c";
                        var17_6 = "\u0015M\u00e2\u001d\u0095\u00af\u00bf0y\u009e\u0015N\u001a{>\u00dc \u0099\u0082\u00ee\u0080\u00c2\u000fK\u00d1^\u00a1\u00c0\u00d5\b\u00ee@\u00dc\u0002\u00fa\u008f\u00d9&\u0099\u00ac\b\u00b3\u0085L\u00cf;8\u00b3\u00ab\u0010W\u0089D#\u00cb\u00cf\"\u0089\u0094\u00c1\u00bc\u00e3\u00f0EG\u00ec \b\u0091\u00dd\u00a0\u00faG\u00ec\u00bd\u00f8\u00b9\u0014\u00ae`*\u00884\u000e([\u000b\u00d1\u00a4\u00ebA\u00a7\nG\u00c1\u0085\u00c1\u00dalx\u0003\u00b8\u00a2\u001d\u00ecV\u00daC\u00eaA\u001eM\u008f\u00ca=\\\u00bb!r\u0087\u00cf\u001dJ\u00e7\u00d9b\u00eao:57L\u0082\u00db\u00e3\u00d0\u0092\u00d7F\u00a6\u0004\u00d2~S\u0096\u0088\u00e2D)_\u00ec`F\u00dc\u00e0]^\u00c5\u00d7NZ\u00d3PM\u001c\u008f\u0014\u001b\u0003 \u00a3\u008f} \f\u001d\rO\u00ca(\f\u00d1\u00df\u0098)\u001fFl\u00d6\u008f\u00f4\u00de\u00f0:\u00c3\u00bfs\u00c6\u00ebl\u00dc8.a7\u000e\u0088\u00dc\u00d7\u00f8\u00dd\u00a3\u00d5\u008b\n\u00dd\u00b4\u0080\u001f\u008c".length();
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
                            var18_3[var16_4++] = AttackEngine.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0093o\u0080\u00da\u00bd\u0080\u00a3\u0005R)\u0083\u0087/sH\u00ec\u0019]\u00fb\u0081\u00f8\u0003\u0002\u00b9Z\u0093Q.\u000bvt\u00b3\u0099\u008b\u00f8\u00e8\u00c9\u00c9\u00f7\u00cf\u0010O\u0007\u00b1qQF\u008aq\u008f\u00ee\u00f5p&\u001d\u00bdJ\u00da9h\u0086\u0088\u001e\u001e$\u00a9\u001f\u008eT\u00c5U\u00e9\u000b@\n\u0016u\u00ed\u0005\u008d\u00f4\u009f\u0085\u00a1]Z\u008a|\\\u00d9w\u00b9\u00ef\u0001\u00fb\u00f4_q\u008f\u00edU\u00a9\u0018GMa\u0007\u00a3P\u00ec\u009d\u00cc(\u00a9\u00ddxS}\u0016\u00a1D$\u00e3\u0011I\u00ca\u0097\u0095\u009e\u00dd\u00ea\\\u00b1\u00f8p\u00ab\u000fy$\u00c3\u0018\u001a\u0094mnu\u000f\u00b7V\n>&\u00ba";
                            var17_6 = "\u0093o\u0080\u00da\u00bd\u0080\u00a3\u0005R)\u0083\u0087/sH\u00ec\u0019]\u00fb\u0081\u00f8\u0003\u0002\u00b9Z\u0093Q.\u000bvt\u00b3\u0099\u008b\u00f8\u00e8\u00c9\u00c9\u00f7\u00cf\u0010O\u0007\u00b1qQF\u008aq\u008f\u00ee\u00f5p&\u001d\u00bdJ\u00da9h\u0086\u0088\u001e\u001e$\u00a9\u001f\u008eT\u00c5U\u00e9\u000b@\n\u0016u\u00ed\u0005\u008d\u00f4\u009f\u0085\u00a1]Z\u008a|\\\u00d9w\u00b9\u00ef\u0001\u00fb\u00f4_q\u008f\u00edU\u00a9\u0018GMa\u0007\u00a3P\u00ec\u009d\u00cc(\u00a9\u00ddxS}\u0016\u00a1D$\u00e3\u0011I\u00ca\u0097\u0095\u009e\u00dd\u00ea\\\u00b1\u00f8p\u00ab\u000fy$\u00c3\u0018\u001a\u0094mnu\u000f\u00b7V\n>&\u00ba".length();
                            var14_7 = 112;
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
                            var18_3[var16_4++] = AttackEngine.a(var19_9).intern();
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
                AttackEngine.b = var18_3;
                AttackEngine.c = new String[7];
                AttackEngine.g = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u0090\u00ea\u00df\u00b3\u00d4L\u00abg\u0086\u00eb*\u009f-\u00dc\u00faRF\u00ff~0>\u00e2_\u00b3";
                var5_15 = "\u0090\u00ea\u00df\u00b3\u00d4L\u00abg\u0086\u00eb*\u009f-\u00dc\u00faRF\u00ff~0>\u00e2_\u00b3".length();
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
                    var4_14 = "\u00dd\u00fd\u00b0\u00f0=\u008d\u007fhet\u00c5@\u00a2\u0001Us";
                    var5_15 = "\u00dd\u00fd\u00b0\u00f0=\u008d\u007fhet\u00c5@\u00a2\u0001Us".length();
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
        AttackEngine.e = var6_12;
        AttackEngine.f = new Integer[5];
        AttackEngine.k = new AttackEngine();
        var22_20 = new Item[AttackEngine.b("b", (int)21839, (long)(8634575326630249127L ^ var20))];
        var22_20[0] = Items.LEATHER_BOOTS;
        var22_20[1] = Items.LEATHER_LEGGINGS;
        var22_20[WatermarkWidget] = Items.LEATHER_CHESTPLATE;
        var22_20[3] = Items.LEATHER_HELMET;
        var22_20[4] = Items.IRON_BOOTS;
        var22_20[5] = Items.IRON_LEGGINGS;
        var22_20[AttackEngine.b("b", (int)18447, (long)(6837925437823950821L ^ var20))] = Items.IRON_CHESTPLATE;
        var22_20[AttackEngine.b("b", (int)6824, (long)(4944158832431746371L ^ var20))] = Items.IRON_HELMET;
        AttackEngine.G = SetsKt.setOf(var22_20);
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x117B;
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
                throw new RuntimeException("su/catlean/AttackEngine", exception);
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
            AttackEngine.c[n11] = AttackEngine.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AttackEngine.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AttackEngine" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5D4F;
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
                throw new RuntimeException("su/catlean/AttackEngine", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AttackEngine.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AttackEngine.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AttackEngine" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AttackEngine.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AttackEngine.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

