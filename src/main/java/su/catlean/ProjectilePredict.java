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

import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.entity.projectile.WindChargeEntity;
import net.minecraft.entity.projectile.thrown.EggEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import org.jetbrains.annotations.NotNull;
import org.joml.Quaternionfc;
import su.catlean.EnumHolder01;
import su.catlean.ReflectionUtil04;
import su.catlean.RenderTargets;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.api.event.events.world.EntityRemove;
import su.catlean.MatrixUtil;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.PolygonRenderPass;
import su.catlean.RotationUtil;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.ProjectionUtil;
import su.catlean.EnumHolder105;
import su.catlean.SettingFactory;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ShaderManager;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class ProjectilePredict
extends ModuleBase {
    @NotNull
    public static final ProjectilePredict z;
    static final KProperty[] r;
    @NotNull
    private static final LambdaFn36 O;
    @NotNull
    private static final BooleanSetting R;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final BooleanSetting i;
    @NotNull
    private static final BooleanSetting U;
    @NotNull
    private static final BooleanSetting A;
    @NotNull
    private static final BooleanSetting M;
    @NotNull
    private static final BooleanSetting V;
    @NotNull
    private static final BooleanSetting e;
    @NotNull
    private static final BooleanSetting B;
    @NotNull
    private static final BooleanSetting S;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final LambdaFn41 k;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] l;
    private static final Map m;

    private ProjectilePredict(short s10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x2B1983751E7BL;
        long cfr_ignored_0 = 0x1B44E55C5914008CL ^ l10;
        super(l11, "projectile-predict", CategoryRegistry.W(), null, 4, null);
    }

    private final SettingGroup W(long l10, char c10) {
        long l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x6C1869B3469EL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (SettingGroup)O.k((short)n10, this, r[0], (short)n11, n12);
    }

    private final boolean s(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3BA5ADA9CE11L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)R.k((short)n10, this, r[1], (short)n11, n12);
    }

    private final boolean Y(byte by2, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x77F68BA9AE1L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n12, this, r[WatermarkWidget], (short)n13, n14);
    }

    private final boolean u(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x43D64F4FFA1BL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)i.k((short)n11, this, r[3], (short)n12, n13);
    }

    private final boolean t(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2C8248812D7FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)U.k((short)n10, this, r[4], (short)n11, n12);
    }

    private final boolean R(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x87FB93CFB3FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)A.k((short)n10, this, r[5], (short)n11, n12);
    }

    private final boolean k(short s10, int n10, char c10) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x2857576278AFL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)M.k((short)n11, this, r[ProjectilePredict.c("s", (int)26975, (long)(0x5E8C3BC81D07FF59L ^ l10))], (short)n12, n13);
    }

    private final boolean H(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x51194DF5359EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)V.k((short)n10, this, r[ProjectilePredict.c("s", (int)12748, (long)(0x1F4CACD92F5D6AEBL ^ l10))], (short)n11, n12);
    }

    private final boolean M(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x165F46AD9A02L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)e.k((short)n10, this, r[ProjectilePredict.c("s", (int)1514, (long)(0x408014FEF7F1715AL ^ l10))], (short)n11, n12);
    }

    private final boolean i(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ b;
        long l12 = l11 ^ 0x32FC79310E95L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)B.k((short)n10, this, r[ProjectilePredict.c("s", (int)14969, (long)(0x7C7C1629C76C5A5DL ^ l11))], (short)n11, n12);
    }

    private final boolean L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x206087E1C61L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)S.k((short)n10, this, r[ProjectilePredict.c("s", (int)27982, (long)(0xEB5215E73B21F87L ^ l10))], (short)n11, n12);
    }

    private final boolean Q(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1B17550B19CFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x46C94F2C1A34BCAL ^ l10;
        return (Boolean)v.k((short)n10, this, r[11], (short)n11, n12);
    }

    private final EnumHolder01 j(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x49F91549AF21L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder01)((Object)k.k((short)n10, this, r[ProjectilePredict.c("s", (int)32280, (long)(0x1201D52F471FBF9AL ^ l10))], (short)n11, n12));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void L(Render3DEvent var1Fixall) {
        block113: {
            block114: {
                block112: {
                    block111: {
                        EnumHolder135 = var2_2 = ProjectilePredict.b ^ 59255217280474L;
                        Proxy = EnumHolder135 ^ 74964911945109L;
                        var4_3 = (int)(Proxy >>> 48);
                        var5_4 = (int)(Proxy << 16 >>> 32);
                        var6_5 = (int)(Proxy << 48 >>> 48);
                        ShaderManager = EnumHolder135 ^ 460293488102L;
                        var7_6 = (int)(ShaderManager >>> 56);
                        var8_7 = (int)(ShaderManager << 8 >>> 32);
                        var9_8 = (int)(ShaderManager << 40 >>> 40);
                        Internal36 = EnumHolder135 ^ 7316351631603L;
                        var10_9 = (int)(Internal36 >>> 48);
                        var11_10 = (int)(Internal36 << 16 >>> 48);
                        var12_11 = (int)(Internal36 << 32 >>> 32);
                        var13_12 = EnumHolder135 ^ 108898677830405L;
                        var15_13 = EnumHolder135 ^ 94614085079705L;
                        ReflectionUtil156 = EnumHolder135 ^ 59271524559250L;
                        var17_14 = (int)(ReflectionUtil156 >>> 56);
                        var18_15 = ReflectionUtil156 << 8 >>> 8;
                        var20_16 = EnumHolder135 ^ 47923439766136L;
                        EnumHolder136 = EnumHolder135 ^ 51965152845736L;
                        var22_17 = (int)(EnumHolder136 >>> 48);
                        var23_18 = (int)(EnumHolder136 << 16 >>> 32);
                        var24_19 = (int)(EnumHolder136 << 48 >>> 48);
                        var25_20 = EnumHolder135 ^ 34426835165219L;
                        var27_21 = EnumHolder135 ^ 66734911547670L;
                        var29_22 = EnumHolder135 ^ 16956432800824L;
                        var31_23 = EnumHolder135 ^ 86781262432294L;
                        EnumHolder137 = EnumHolder135 ^ 4984283223810L;
                        var33_24 = (int)(EnumHolder137 >>> 48);
                        var34_25 = (int)(EnumHolder137 << 16 >>> 48);
                        var35_26 = (int)(EnumHolder137 << 32 >>> 32);
                        ReflectionUtil157 = EnumHolder135 ^ 75600221199644L;
                        var36_27 = (int)(ReflectionUtil157 >>> 48);
                        var37_28 = (int)(ReflectionUtil157 << 16 >>> 32);
                        var38_29 = (int)(ReflectionUtil157 << 48 >>> 48);
                        var1Fixall.getStack().push();
                        RenderUtil08 = Mc.i((char)var4_3, var5_4, (short)var6_5).getEntities();
                        2835811664265112258L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(RenderUtil08, "entitiesForRendering(...)");
                        var41_30 = RenderUtil08;
                        var42_31 = false;
                        var43_33 = var41_30;
                        var44_36 = new ArrayList<E>();
                        var45_37 = false;
                        var39_39 = "AcGb7";
                        for (T var47_41 : var43_33) {
                            block110: {
                                block109: {
                                    block95: {
                                        block108: {
                                            block106: {
                                                block104: {
                                                    block102: {
                                                        block100: {
                                                            block98: {
                                                                block96: {
                                                                    block93: {
                                                                        var48_43 = (Entity)var47_41;
                                                                        var49_44 = false;
                                                                        try {
                                                                            block94: {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            ItemUtil10 = ProjectilePredict.z.s(var27_21);
                                                                                            if (var39_39 == null) break block93;
                                                                                            if (!ItemUtil10) break block94;
                                                                                        }
                                                                                        catch (NumberFormatException v10) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        ItemUtil10 = var48_43 instanceof EnderPearlEntity;
                                                                                        if (var39_39 == null) break block95;
                                                                                    }
                                                                                    catch (NumberFormatException v11) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    if (!ItemUtil10) {
                                                                                    }
                                                                                    ** GOTO lbl348
                                                                                }
                                                                                catch (NumberFormatException v12) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            ItemUtil10 = ProjectilePredict.z.Y((byte)var7_6, var8_7, var9_8);
                                                                        }
                                                                        catch (NumberFormatException v13) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        block97: {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (var39_39 == null) break block96;
                                                                                                if (!ItemUtil10) break block97;
                                                                                            }
                                                                                            catch (NumberFormatException v14) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            ItemUtil10 = var48_43 instanceof PersistentProjectileEntity;
                                                                                            if (var39_39 == null) break block96;
                                                                                        }
                                                                                        catch (NumberFormatException v15) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        if (!ItemUtil10) break block97;
                                                                                    }
                                                                                    catch (NumberFormatException v16) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    ItemUtil10 = ((PersistentProjectileEntity)var48_43).isPushedByFluids();
                                                                                    if (var39_39 == null) break block95;
                                                                                }
                                                                                catch (NumberFormatException v17) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (!ItemUtil10) {
                                                                                }
                                                                                ** GOTO lbl348
                                                                            }
                                                                            catch (NumberFormatException v18) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        ItemUtil10 = ProjectilePredict.z.u((short)var36_27, var37_28, (short)var38_29);
                                                                    }
                                                                    catch (NumberFormatException v19) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    block99: {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            if (var39_39 == null) break block98;
                                                                                            if (!ItemUtil10) break block99;
                                                                                        }
                                                                                        catch (NumberFormatException v20) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        ItemUtil10 = var48_43 instanceof TridentEntity;
                                                                                        if (var39_39 == null) break block98;
                                                                                    }
                                                                                    catch (NumberFormatException v21) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    if (!ItemUtil10) break block99;
                                                                                }
                                                                                catch (NumberFormatException v22) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                ItemUtil10 = ((TridentEntity)var48_43).isPushedByFluids();
                                                                                if (var39_39 == null) break block95;
                                                                            }
                                                                            catch (NumberFormatException v23) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (!ItemUtil10) {
                                                                            }
                                                                            ** GOTO lbl348
                                                                        }
                                                                        catch (NumberFormatException v24) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    ItemUtil10 = ProjectilePredict.z.R(var29_22);
                                                                }
                                                                catch (NumberFormatException v25) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                block101: {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (var39_39 == null) break block100;
                                                                                if (!ItemUtil10) break block101;
                                                                            }
                                                                            catch (NumberFormatException v26) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            ItemUtil10 = var48_43 instanceof WindChargeEntity;
                                                                            if (var39_39 == null) break block95;
                                                                        }
                                                                        catch (NumberFormatException v27) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (!ItemUtil10) {
                                                                        }
                                                                        ** GOTO lbl348
                                                                    }
                                                                    catch (NumberFormatException v28) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                ItemUtil10 = ProjectilePredict.z.t(var20_16);
                                                            }
                                                            catch (NumberFormatException v29) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            block103: {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (var39_39 == null) break block102;
                                                                            if (!ItemUtil10) break block103;
                                                                        }
                                                                        catch (NumberFormatException v30) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        ItemUtil10 = var48_43 instanceof EggEntity;
                                                                        if (var39_39 == null) break block95;
                                                                    }
                                                                    catch (NumberFormatException v31) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (!ItemUtil10) {
                                                                    }
                                                                    ** GOTO lbl348
                                                                }
                                                                catch (NumberFormatException v32) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            ItemUtil10 = ProjectilePredict.z.k((short)var22_17, var23_18, (char)var24_19);
                                                        }
                                                        catch (NumberFormatException v33) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        block105: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (var39_39 == null) break block104;
                                                                        if (!ItemUtil10) break block105;
                                                                    }
                                                                    catch (NumberFormatException v34) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    ItemUtil10 = var48_43 instanceof SnowballEntity;
                                                                    if (var39_39 == null) break block95;
                                                                }
                                                                catch (NumberFormatException v35) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (!ItemUtil10) {
                                                                }
                                                                ** GOTO lbl348
                                                            }
                                                            catch (NumberFormatException v36) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        ItemUtil10 = ProjectilePredict.z.H(var15_13);
                                                    }
                                                    catch (NumberFormatException v37) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    block107: {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var39_39 == null) break block106;
                                                                    if (!ItemUtil10) break block107;
                                                                }
                                                                catch (NumberFormatException v38) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                ItemUtil10 = var48_43 instanceof PotionEntity;
                                                                if (var39_39 == null) break block95;
                                                            }
                                                            catch (NumberFormatException v39) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (!ItemUtil10) {
                                                            }
                                                            ** GOTO lbl348
                                                        }
                                                        catch (NumberFormatException v40) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    ItemUtil10 = ProjectilePredict.z.i((byte)var17_14, var18_15);
                                                }
                                                catch (NumberFormatException v41) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    if (var39_39 == null) break block108;
                                                    if (!ItemUtil10) break block109;
                                                }
                                                catch (NumberFormatException v42) {
                                                    throw new NumberFormatException();
                                                }
                                                ItemUtil10 = var48_43 instanceof ItemEntity;
                                            }
                                            catch (NumberFormatException v43) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                if (var39_39 == null) break block95;
                                                if (!ItemUtil10) break block109;
                                            }
                                            catch (NumberFormatException v44) {
                                                throw new NumberFormatException();
                                            }
lbl348:
                                            // 8 sources

                                            ItemUtil10 = var48_43.isOnGround();
                                        }
                                        catch (NumberFormatException v45) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        if (var39_39 == null) break block110;
                                        if (ItemUtil10) break block109;
                                    }
                                    catch (NumberFormatException v46) {
                                        throw new NumberFormatException();
                                    }
                                    ItemUtil10 = true;
                                    break block110;
                                }
                                ItemUtil10 = false;
                            }
                            if (!ItemUtil10) continue;
                            var44_36.add(var47_41);
                            if (var39_39 != null) continue;
                            break;
                        }
                        var40_45 = (List)var44_36;
                        try {
                            if (this.j(var31_23) != EnumHolder01.DEFAULT) break block111;
                            v47 = null;
                            break block112;
                        }
                        catch (NumberFormatException v48) {
                            throw new NumberFormatException();
                        }
                    }
                    v49 = VertexFormats.POSITION_TEXTURE_COLOR;
                    3539745568182960706L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(v49, "POSITION_TEX_COLOR");
                    1415623435083876426L ^ var2_2;
                    v47 = new PolygonRenderPass(v49, var40_45.size() * 100, false, 4, var25_20, null);
                }
                var41_30 = v47;
                var42_32 = var40_45;
                var43_34 = false;
                for (E var45_38 : var42_32) {
                    var46_40 = (Entity)var45_38;
                    var47_42 = false;
                    try {
                        v50 = var1Fixall.getStack();
                        Intrinsics.checkNotNull(var46_40);
                        ProjectilePredict.z.X(v50, (short)var33_24, (char)var34_25, var46_40, (PolygonRenderPass)var41_30, var35_26);
                        if (var39_39 != null && var39_39 != null) continue;
                        break;
                    }
                    catch (NumberFormatException v51) {
                        throw new NumberFormatException();
                    }
                }
                v52 = Mc.H((short)var10_9, (short)var11_10, var12_11).getTextureManager().getTexture(ReflectionUtil04.o()).getGlTextureView();
                4820282740286754689L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v52, "getTextureView(...)");
                var42_32 = v52;
                v53 = Mc.H((short)((short)var10_9), (short)((short)var11_10), (int)var12_11).gameRenderer.getCamera();
                8151792743627946037L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v53, "getMainCamera(...)");
                var43_35 = v53;
                try {
                    try {
                        try {
                            var1Fixall.getStack().multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(-var43_35.getYaw() + 180.0f));
                            var1Fixall.getStack().multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-var43_35.getPitch()));
                            if (var39_39 == null) break block113;
                            if (this.j(var31_23) != EnumHolder01.DOT) break block114;
                        }
                        catch (NumberFormatException v54) {
                            throw new NumberFormatException();
                        }
                        v55 = var41_30;
                        if (v55 == null) break block114;
                    }
                    catch (NumberFormatException v56) {
                        throw new NumberFormatException();
                    }
                    v57 = ShaderManager.S.t();
                    v58 = Mc.H((short)var10_9, (short)var11_10, var12_11).getFramebuffer();
                    9123484845015466800L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(v58, "getMainRenderTarget(...)");
                    624913306251955584L ^ var2_2;
                    4615953234916263659L ^ var2_2;
                    PolygonRenderPass.j((PolygonRenderPass)v55, v57, v58, var13_12, null, var1Fixall.getStack().peek().getPositionMatrix(), null, MapsKt.mapOf(TuplesKt.AutoArmor("Sampler0", var42_32)), 20, null);
                }
                catch (NumberFormatException v59) {
                    throw new NumberFormatException();
                }
            }
            var1Fixall.getStack().pop();
        }
    }

    @Flow
    private final void f(EntityRemove entityRemove) {
        block8: {
            int n10;
            String string;
            long l10;
            long l11;
            long l12;
            long l13;
            block9: {
                block7: {
                    long l14 = l13 = b ^ 0x69C607802C88L;
                    l12 = l14 ^ 0x381C39C4A52AL;
                    l11 = l14 ^ 0x4E90C1BEEAA3L;
                    long l15 = l14 ^ 0x40217FBDC79AL;
                    l10 = l14 ^ 0x41996AD5C660L;
                    string = "AcGb7";
                    try {
                        try {
                            n10 = this.Q(l15);
                            if (string == null) break block7;
                            if (n10 == 0) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = entityRemove.getEntity() instanceof EnderPearlEntity;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (string == null) break block9;
                    if (n10 == 0) break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                long cfr_ignored_0 = 0x348EB1EDA196C344L ^ l13;
                n10 = 25;
            }
            int n11 = n10;
            int n12 = 0;
            while (n12 < n11) {
                int n13 = n12++;
                boolean bl2 = false;
                Entity entity = entityRemove.getEntity();
                Intrinsics.checkNotNull(entity);
                long cfr_ignoredFixall = 0x1201A7E91E3CA91EL ^ l13;
                long cfr_ignored_2 = 0xEB5186737A6BA43L ^ l13;
                long cfr_ignored_3 = 0x6797EF44708DE07CL ^ l13;
                RotationUtil.l.y(new MatrixUtil(EnumHolder105.FIREFLY, z.W(l10, entity), 0.0f, 0.25f, l11, 12, new Vec3d(Math.random() / (double)WatermarkWidget.0f - (double)0.25f, Math.random() / (double)4.0f, Math.random() / (double)WatermarkWidget.0f - (double)0.25f), ColorPalette.I.Z(l12, n13 * 10), 0.0f, 0.0f, false, 896, null));
                if (string != null) continue;
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void X(MatrixStack var1Fixall, short var2_2, char var3_3, Entity var4_4, PolygonRenderPass var5_5, int var6_6) {
        EnumHolder135 = var7_7 = ((long)var2_2 << 48 | (long)var3_3 << 48 >>> 16 | (long)var6_6 << 32 >>> 32) ^ ProjectilePredict.b;
        var9_8 = EnumHolder135 ^ 29557523299711L;
        Proxy = EnumHolder135 ^ 122156729575471L;
        var11_9 = (int)(Proxy >>> 48);
        var12_10 = (int)(Proxy << 16 >>> 32);
        var13_11 = (int)(Proxy << 48 >>> 48);
        ShaderManager = EnumHolder135 ^ 35936935101799L;
        var14_12 = (int)(ShaderManager >>> 48);
        var15_13 = (int)(ShaderManager << 16 >>> 32);
        var16_14 = (int)(ShaderManager << 48 >>> 48);
        var17_15 = EnumHolder135 ^ 82972238747405L;
        var19_16 = EnumHolder135 ^ 71145777070290L;
        var21_17 = EnumHolder135 ^ 49598648360044L;
        var23_18 = EnumHolder135 ^ 66022618730829L;
        var25_19 = EnumHolder135 ^ 821561126026L;
        var27_20 = EnumHolder135 ^ 107285394721684L;
        var29_21 = EnumHolder135 ^ 133290481323968L;
        var31_22 = EnumHolder135 ^ 46644668152020L;
        var33_23 = EnumHolder135 ^ 129510930648567L;
        Internal36 = ReflectionInterop.a("A", (long)257825944157319609L, (long)var7_7);
        ReflectionUtil156 = var4_4.getVelocity();
        Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)ProjectilePredict.b("e", (int)2044, (long)(1955862705098933722L ^ var7_7)));
        var36_24 = ReflectionUtil156;
        var37_25 = this.W(var29_21, var4_4);
        var35_26 = Internal36;
        var38_27 = 0;
        var39_28 = null;
        var40_29 = 0;
        block64: while (var40_29 < ProjectilePredict.c("s", (int)29384, (long)(360672256869067872L ^ var7_7))) {
            var39_28 = var37_25;
            do {
                block102: {
                    block103: {
                        block101: {
                            block95: {
                                block96: {
                                    block99: {
                                        block100: {
                                            block97: {
                                                block98: {
                                                    block93: {
                                                        block94: {
                                                            block92: {
                                                                block89: {
                                                                    block91: {
                                                                        block90: {
                                                                            block88: {
                                                                                block86: {
                                                                                    block87: {
                                                                                        block85: {
                                                                                            block84: {
                                                                                                block82: {
                                                                                                    block79: {
                                                                                                        block83: {
                                                                                                            block80: {
                                                                                                                block81: {
                                                                                                                    block78: {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                EnumHolder136 = Intrinsics.areEqual(Mc.i((char)var14_12, var15_13, (short)var16_14).getBlockState(BlockPos.ofFloored((Position)((Position)var37_25))).getBlock(), Blocks.WATER);
                                                                                                                                EnumHolder137 = var35_26;
                                                                                                                                if (var2_2 >= 0) {
                                                                                                                                    if (EnumHolder137 == null) break block78;
                                                                                                                                    if (!EnumHolder136) break block79;
                                                                                                                                }
                                                                                                                                ** GOTO lbl59
                                                                                                                            }
                                                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            EnumHolder136 = var4_4 instanceof TridentEntity;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            if (var3_3 <= '\u0000') break block80;
                                                                                                                            EnumHolder137 = var35_26;
lbl59:
                                                                                                                            // WatermarkWidget sources

                                                                                                                            if (EnumHolder137 == null) break block80;
                                                                                                                            if (!EnumHolder136) break block81;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException ItemUtil10) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        v10 = 0.99;
                                                                                                                        break block82;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v11) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                }
                                                                                                                EnumHolder136 = var4_4 instanceof EnderPearlEntity;
                                                                                                            }
                                                                                                            try {
                                                                                                                if (!EnumHolder136) break block83;
                                                                                                                v10 = 0.8;
                                                                                                                break block82;
                                                                                                            }
                                                                                                            catch (NumberFormatException v12) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                        }
                                                                                                        v10 = 0.6;
                                                                                                        break block82;
                                                                                                    }
                                                                                                    v10 = 0.99;
                                                                                                }
                                                                                                var41_30 = v10;
                                                                                                v13 = var36_24.add(0.0, -var4_4.getFinalGravity(), 0.0);
                                                                                                Intrinsics.checkNotNullExpressionValue(v13, (String)ProjectilePredict.b("e", (int)29270, (long)(7734594424186024014L ^ var7_7)));
                                                                                                var36_24 = v13;
                                                                                                v14 = var36_24.multiply(var41_30);
                                                                                                Intrinsics.checkNotNullExpressionValue(v14, (String)ProjectilePredict.b("e", (int)32413, (long)(1668648866549382291L ^ var7_7)));
                                                                                                var36_24 = v14;
                                                                                                Intrinsics.checkNotNullExpressionValue(var37_25.add(var36_24), (String)ProjectilePredict.b("e", (int)3839, (long)(2205223590693850360L ^ var7_7)));
                                                                                                Intrinsics.checkNotNullExpressionValue(Mc.i((char)var14_12, var15_13, (short)var16_14).raycast(new RaycastContext(var39_28, var37_25, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)Mc.f(var19_16))), (String)ProjectilePredict.b("e", (int)1895, (long)(8690532231378126159L ^ var7_7)));
                                                                                                try {
                                                                                                    try {
                                                                                                        v15 = var43_31.getType();
                                                                                                        v16 = HitResult.Type.BLOCK;
                                                                                                        if (var6_6 < 0 || var35_26 == null) break block84;
                                                                                                        if (v15 != v16) {
                                                                                                        }
                                                                                                        ** GOTO lbl122
                                                                                                    }
                                                                                                    catch (NumberFormatException v17) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    v15 = var43_31.getType();
                                                                                                    v16 = HitResult.Type.ENTITY;
                                                                                                }
                                                                                                catch (NumberFormatException v18) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        if (v15 != v16) ** GOTO lbl269
lbl122:
                                                                                                        // WatermarkWidget sources

                                                                                                        v19 = this;
                                                                                                        if (var2_2 < 0 || var35_26 == null) break block85;
                                                                                                    }
                                                                                                    catch (NumberFormatException v20) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    if (v19.j(var31_22) == EnumHolder01.DOT) {
                                                                                                    }
                                                                                                    ** GOTO lbl182
                                                                                                }
                                                                                                catch (NumberFormatException v21) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                v19 = this;
                                                                                            }
                                                                                            catch (NumberFormatException v22) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    v23 = v19.M(var33_23);
                                                                                                    if (var35_26 == null) break block86;
                                                                                                    if (!v23) break block87;
                                                                                                }
                                                                                                catch (NumberFormatException v24) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                v23 = var4_4.isOnGround();
                                                                                                v25 = var35_26;
                                                                                                if (var3_3 > '\u0000') {
                                                                                                    if (v25 == null) break block86;
                                                                                                }
                                                                                                ** GOTO lbl201
                                                                                            }
                                                                                            catch (NumberFormatException v26) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            if (v23) break block87;
                                                                                        }
                                                                                        catch (NumberFormatException v27) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        var44_32 = ProjectionUtil.A;
                                                                                        var45_34 = ReflectionUtil04.o();
                                                                                        Intrinsics.checkNotNullExpressionValue(var43_31.getPos().add(0.0, 0.01, 0.0), (String)ProjectilePredict.b("e", (int)3839, (long)(2205223590693850360L ^ var7_7)));
                                                                                        var47_37 = ColorPalette.I.Z(var25_19, 0);
                                                                                        var48_38 = EnumHolder105.CIRCLE.Z();
                                                                                        var49_39 = EnumHolder105.CIRCLE.n();
                                                                                        var50_40 = EnumHolder105.CIRCLE.q();
                                                                                        var51_41 = EnumHolder105.CIRCLE.k();
                                                                                        try {
                                                                                            ProjectionUtil.b(var44_32, var45_34, var46_36, 0.0f, 90.0f, 0.0f, 1.0f, var47_37, false, null, var48_38, var9_8, var50_40, var49_39, var51_41, false, (int)ProjectilePredict.c("s", (int)30392, (long)(70432068459784203L ^ var7_7)), null);
                                                                                            if (var3_3 < '\u0000' || var35_26 != null) break block87;
lbl182:
                                                                                            // WatermarkWidget sources

                                                                                            v28 = (short)var11_9;
                                                                                            v29 = var43_31.getPos().add(0.0, 0.01, 0.0);
                                                                                            Intrinsics.checkNotNullExpressionValue(v29, (String)ProjectilePredict.b("e", (int)3839, (long)(2205223590693850360L ^ var7_7)));
                                                                                            ProjectionUtil.P(ProjectionUtil.A, v28, var12_10, var39_28, v29, ColorPalette.I.Z(var25_19, var40_29 * ProjectilePredict.c("s", (int)27982, (long)(1059789314687890403L ^ var7_7))), null, false, (short)var13_11, (int)ProjectilePredict.c("s", (int)26778, (long)(5081929449987044907L ^ var7_7)), null);
                                                                                        }
                                                                                        catch (NumberFormatException v30) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    v23 = this.L(var27_20);
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            if (var6_6 <= 0) break block88;
                                                                                            v25 = var35_26;
lbl201:
                                                                                            // WatermarkWidget sources

                                                                                            if (v25 == null) break block88;
                                                                                            if (!v23) break block89;
                                                                                        }
                                                                                        catch (NumberFormatException v31) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        v32 = var4_4;
                                                                                        v33 = var35_26;
                                                                                        if (var3_3 > '\u0000') {
                                                                                            if (v33 == null) break block90;
                                                                                        }
                                                                                        ** GOTO lbl238
                                                                                    }
                                                                                    catch (NumberFormatException v34) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    v23 = v32 instanceof EnderPearlEntity;
                                                                                }
                                                                                catch (NumberFormatException v35) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                if (!v23) break block89;
                                                                                v32 = ((EnderPearlEntity)var4_4).getOwner();
                                                                            }
                                                                            catch (NumberFormatException v36) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (var2_2 < 0) break block91;
                                                                                v33 = var35_26;
lbl238:
                                                                                // WatermarkWidget sources

                                                                                if (v33 == null) break block91;
                                                                                if (v32 == null) break block89;
                                                                            }
                                                                            catch (NumberFormatException v37) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v32 = ((EnderPearlEntity)var4_4).getOwner();
                                                                        }
                                                                        catch (NumberFormatException v38) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        if (v32 instanceof PlayerEntity) {
                                                                            v39 = var43_31.getPos();
                                                                            Intrinsics.checkNotNullExpressionValue(v39, (String)ProjectilePredict.b("e", (int)25334, (long)(2815587633833615554L ^ var7_7)));
                                                                            v40 = ((EnderPearlEntity)var4_4).getOwner();
                                                                            Intrinsics.checkNotNull(v40);
                                                                            this.G(var21_17, var1Fixall, v39, (PlayerEntity)v40, ((float)var4_4.age + ProjectionUtil.A.s(var17_15)) / (float)(var4_4.age + var38_27));
                                                                        }
                                                                    }
                                                                    catch (NumberFormatException v41) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (var6_6 > 0 && var35_26 != null) continue;
lbl269:
                                                                            // WatermarkWidget sources

                                                                            v42 = (cfr_temp_0 = var37_25.y - -65.0) == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                            v43 = var35_26;
                                                                            if (var3_3 > '\u0000') {
                                                                                if (v43 == null) break block92;
                                                                            }
                                                                            ** GOTO lbl295
                                                                        }
                                                                        catch (NumberFormatException v44) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (v42 <= 0) continue;
                                                                    }
                                                                    catch (NumberFormatException v45) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    cfr_tempFixall = var4_4.getVelocity().x - 0.0;
                                                                    v42 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                }
                                                                catch (NumberFormatException v46) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                v43 = var35_26;
lbl295:
                                                                // WatermarkWidget sources

                                                                if (v43 == null) break block93;
                                                                if (v42 != false) break block94;
                                                            }
                                                            catch (NumberFormatException v47) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v42 = (double)true;
                                                            break block93;
                                                        }
                                                        v42 = (double)false;
                                                    }
                                                    try {
                                                        try {
                                                            if (var2_2 < 0) break block95;
                                                            if (v42 == false) break block96;
                                                            cfr_temp_2 = var4_4.getVelocity().y - 0.0;
                                                            v42 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                            if (var35_26 == null) break block97;
                                                        }
                                                        catch (NumberFormatException v48) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (v42 != false) break block98;
                                                    }
                                                    catch (NumberFormatException v49) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v42 = (double)true;
                                                    break block97;
                                                }
                                                v42 = (double)false;
                                            }
                                            try {
                                                try {
                                                    if (var6_6 <= 0) break block95;
                                                    if (v42 == false) break block96;
                                                    cfr_temp_3 = var4_4.getVelocity().z - 0.0;
                                                    v50 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                    if (var35_26 == null) break block99;
                                                }
                                                catch (NumberFormatException v51) {
                                                    throw new NumberFormatException();
                                                }
                                                if (v50 != false) break block100;
                                            }
                                            catch (NumberFormatException v52) {
                                                throw new NumberFormatException();
                                            }
                                            v50 = (double)true;
                                            break block99;
                                        }
                                        v50 = (double)false;
                                    }
                                    if (v50 != false) break block103;
                                }
                                ++var38_27;
                                v42 = var40_29;
                            }
                            var44_33 = ((Number)RangesKt.coerceIn((Comparable)Float.valueOf((float)v42 / 8.0f), RangesKt.rangeTo(0.0f, 1.0f))).floatValue();
                            var45_35 = ((Number)RangesKt.coerceIn((Comparable)Float.valueOf((float)(var40_29 + 1) / 8.0f), RangesKt.rangeTo(0.0f, 1.0f))).floatValue();
                            try {
                                try {
                                    v53 = var35_26;
                                    if (var6_6 <= 0) ** GOTO lbl381
                                    if (v53 == null) break block101;
                                    if (this.j(var31_22) == EnumHolder01.DOT) {
                                    }
                                    ** GOTO lbl387
                                }
                                catch (NumberFormatException v54) {
                                    throw new NumberFormatException();
                                }
                                ProjectionUtil.b(ProjectionUtil.A, ReflectionUtil04.o(), var37_25, 0.0f, 0.0f, 0.0f, 0.3f, RenderUtil.E.e(var23_18, ColorPalette.I.Z(var25_19, var40_29 * ProjectilePredict.c("s", (int)27982, (long)(1059789314687890403L ^ var7_7))), var44_33), false, var5_5, EnumHolder105.FIREFLY.Z(), var9_8, EnumHolder105.FIREFLY.q(), EnumHolder105.FIREFLY.n(), EnumHolder105.FIREFLY.k(), false, (int)ProjectilePredict.c("s", (int)31331, (long)(1408100815588484312L ^ var7_7)), null);
                            }
                            catch (NumberFormatException v55) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            v53 = var35_26;
lbl381:
                            // WatermarkWidget sources

                            if (var3_3 <= '\u0000') break block102;
                            if (v53 != null) break block103;
lbl387:
                            // WatermarkWidget sources

                            ProjectionUtil.P(ProjectionUtil.A, (short)var11_9, var12_10, var39_28, var37_25, RenderUtil.E.e(var23_18, ColorPalette.I.Z(var25_19, var40_29 * ProjectilePredict.c("s", (int)27982, (long)(1059789314687890403L ^ var7_7))), var44_33), RenderUtil.E.e(var23_18, ColorPalette.I.Z(var25_19, var40_29 * ProjectilePredict.c("s", (int)27982, (long)(1059789314687890403L ^ var7_7))), var45_35), false, (short)var13_11, (int)ProjectilePredict.c("s", (int)26130, (long)(8185006384192452797L ^ var7_7)), null);
                        }
                        catch (NumberFormatException v56) {
                            throw new NumberFormatException();
                        }
                    }
                    ++var40_29;
                    v53 = var35_26;
                }
                if (v53 != null) continue block64;
            } while (var2_2 < 0);
        }
    }

    private final void G(long l10, MatrixStack matrixStack, Vec3d vec3d, PlayerEntity playerEntity, float f10) {
        long l11;
        long l12;
        long l13;
        long l14;
        block4: {
            long l15;
            block5: {
                long l16 = l10 = b ^ l10;
                l15 = l16 ^ 0x49C4E5D96001L;
                long l17 = l16 ^ 0xDA199C87B4EL;
                l14 = l16 ^ 0x4875772A134EL;
                l13 = l16 ^ 0x36DBF4F8AB4DL;
                l12 = l16 ^ 0x4A9E98BD786BL;
                l11 = l16 ^ 0x7691F1F575ABL;
                CallSite callSite = ReflectionInterop.a("A", (long)8651333803591928357L, (long)l10);
                try {
                    try {
                        if (callSite == null) break block4;
                        if (!(Mc.f(l17).squaredDistanceTo(vec3d) < 1.0)) break block5;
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
            ProjectionUtil.R(ProjectionUtil.A, matrixStack, vec3d, playerEntity, 0.45f, false, l15, (int)ProjectilePredict.c("s", (int)12299, (long)(0x363E526952F75539L ^ l10)), null);
        }
        VertexFormat vertexFormat = VertexFormats.POSITION_COLOR;
        Intrinsics.checkNotNullExpressionValue(vertexFormat, (String)((Object)ProjectilePredict.b("e", (int)29604, (long)(0x63A28D0911BFCA25L ^ l10))));
        PolygonRenderPass ib2 = new PolygonRenderPass(vertexFormat, (int)ProjectilePredict.c("s", (int)26975, (long)(0x5E8C5D16041D0C6FL ^ l10)), false, 4, l13, null);
        float f11 = 1.8f;
        float f12 = f10 * f11;
        Box box = new Box(vec3d.x - (double)0.6f, vec3d.y + (double)f12, vec3d.z - (double)0.6f, vec3d.x + (double)0.6f, vec3d.y + (double)f11 + (double)0.5f, vec3d.z + (double)0.6f);
        Color color = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color, (String)((Object)ProjectilePredict.b("e", (int)32124, (long)(0x6BC111297D6444EDL ^ l10))));
        Color color2 = Color.BLACK;
        Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)ProjectilePredict.b("e", (int)13875, (long)(0x71DB6312EEDA0F80L ^ l10))));
        RenderTargets.w.b(ib2, box, color, l11, color2);
        PolygonRenderPass.j(ib2, ShaderManager.S.c(), null, l12, null, matrixStack.peek().getPositionMatrix(), null, null, (int)ProjectilePredict.c("s", (int)11749, (long)(0x58D2EE88361548DEL ^ l10)), null);
        ProjectionUtil.A.m(matrixStack, vec3d, playerEntity, 1.0f, true, l14);
    }

    private static final boolean b() {
        long l10 = b ^ 0x228A081D3B5L;
        long l11 = l10 ^ 0xB7D201EEF79L;
        return z.s(l11);
    }

    private static final boolean w() {
        long l10 = b ^ 0x709E1158C345L;
        long l11 = l10 ^ 0x79CB91C7FF89L;
        return z.s(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ProjectilePredict.b = KeyCombiner.a(-3870854433844252564L, 106494930125778186L, MethodHandles.lookup().lookupClass()).a(109234093134613L);
                        EnumHolder135 = var20 = ProjectilePredict.b ^ 85160602748942L;
                        Proxy = EnumHolder135 ^ 53557504232713L;
                        var22Fixall = (int)(Proxy >>> 48);
                        var23_2 = (int)(Proxy << 16 >>> 32);
                        var24_3 = (int)(Proxy << 48 >>> 48);
                        var25_4 = EnumHolder135 ^ 130587533825179L;
                        var27_5 = EnumHolder135 ^ 88686222231725L;
                        var29_6 = EnumHolder135 ^ 108414222077790L;
                        ShaderManager = EnumHolder135 ^ 21559594744909L;
                        var31_7 = ShaderManager >>> 16;
                        var33_8 = (int)(ShaderManager << 48 >>> 48);
                        ProjectilePredict.f = new HashMap<K, V>(13);
                        var11_9 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_10 = 1; var12_10 < 8; ++var12_10) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_10] = (byte)(var20 << var12_10 * 8 >>> 56);
                        }
                        var11_9.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_11 = new String[55];
                        var16_12 = 0;
                        var15_13 = "\u00f7\u00aaN\u0013\u00ef\u0099j\u0003\u00ce\u0089\u00c0\r&\u00c4\u00ab\u0006Z\u00c2\"\u0012k\u00ad\t\u009d\u00acx\u00ec\u0080q\u0096\u00ba`\u0010X\u00af\u00a5I\u00154\u009e\u00d9r\u00f8>\u00ad\u00f2\u00fa\u00a5\u00c7\u0010b\u0014\u0082\u00f1\u0087\u00c9\u00ce\t\u00e2\u0012Ov&\u00edOW y\u00be\u00b6\u0093\u00d7\u0016\u008fG\u001a\u001f\u00f3\u0012\u007f\u0017\u0085\u00ee\u0087o\u00a0\u000e=\u00de\u00ea\u0084>\u0014\u0094\u001b\u0016\fn\u00b3\u0010\u00c1*\u0099\u00d9f;\u00de\u00149&\u00dc\u00b8i\u00c7\u00b1m\u0018;@\u00eb\bf\u00ba{xg\u00f4\u00d1#*\u00f9\r\u00f5\u0000A\u00cd\u00ba\u0080\u001b\u00b3\u00e1 C\u00e0\u00d2/\u00f40X\u0092z\u00b8_\u00bd\u0010at\u0099\u00a4\u00ccp\u0084\u0089\u00b83.\u00028\u00e1]\u008f\u0003QN\u0018\u00ab\r\u00a4V\u008a>\u00c7\u0002[\u00f1g\u0012O~\u0096\u0098\u00af\u00cc\u0085\u0003Z\u00bd \u00cb(r\u009d\u0000NPDe\u0094\u0086A\f.\u0098)\u0017\u0086l\u0006\u0011\u00af4kR\u0011\u0088hw\u00dcb\t\u00f8\u00e9\u00ea/r8\u00d8\u001d\u008aK \u0000\u000b\u00bc\u000bQ\u001d@\u009bI\u009am\u0081a\u00c0\u00f1\u0003\u00d2W\u00f0\u0002\n\u00c9\u0006+\u0099\u00d6\u00ec1J<\u008cB(\u00cc\u00c6\u00f4\u00da\u00dft$\u0099$)(\u001d\u009cJP\u0088dg\u00b8\u00c0\u00e6\u00a5\b\u00f13\u00bb\u00ba\u00f9Q\\\u00b81\u0080\u0002\u0096\u00e9\u00c0\u0083\u00e2\u00b4\u0010\u00e5l&[OO\u0018g\u00ef8.\u00c3\u0084\u00da\u00ed\u00e2\u0018.C\u00eb\u00be.\u00a6\u00ab;S0,\u00cbhg\u0019\u00138-h\rh\u00d9g\u00c5\u0018\u00e8(\u0093\u00b2,b,l\u00a5\u00ea \u0011\u00f4\u00b7]\u00e4\u00bf\u0091\u00dd\u00bb\u00d4\u00f4\u00bdD0}\u00b3\u0017\u0084\u00ea\u0087p\u00ben\u00d0\u0085\u00ed\u00deM4\f\u00d4jV\u00ddX\u00f4\u00e7D\u0095\u00c2\u00f12\u009d\u00da\u00f9\u00cd\u00ab\u00a6\u00ccv\u00f8\u00bf\u00d6\u00cfM\u00a0\u0004\u00bc-\u0087\u0016\u00fc\u0010\u00dd\u00ba^\u0007\u00be\u0006\u00ef\u000e\u001dP9B\u00b12I\u0094\u0010^\u00d4\u0087\u00fb\u00b4=e\u001a\u0095>\u00cb\u00d4\u00bb\u00e7T\u00ae \u0005\u0015\u00ff\u0005 \u00ab\u00ce\u00ad\u00c5\u00db\u009c\u00df\u00b6\u009f\u00b7\u00cd\u00b1\n\u0098\u007f\u009dQpN\u00ff\u00be\u00bc@\u00e5r_\u0006(\u009ex\u00ec\u00cb\u0015\u0086h\u00f9\u0013]\u00b6\u00a2\u00c6<\u00a9\u00ea\u0091!&d\u00a4\u000e\u00a4R\u00af$\f1\u00be\u00b5\u0099IC\b\u00ae\u000f\u00ce\u0093w\u00e0\u0018\u0002\u0097/b2\u00f1F~\u007fe\u00db\u001e\u00a2\u00b6l\u0085\u0083T\u0085\ft\u0090\u00d51\u0010\u00fe\u00a9\u00c7fx\u008fi?S\u00acIl\u0013\u00fd\u00b48(oX>p\u008c\u00dba@\u00fb\u008ck\u00b4\u00d5\u00b2L\u009e7aG-\u001d\u008f\u00dd\u00d2\u00e2\u00a9\u00b5_\u009f\u008fK\u00be\u00ea\u00995\u0005p\u00a1\u00ad\u00c60M\u0014w\u0014\u00f3f4\u00f1\u0081L\u0085\u00fb\u009d\u00bb,<\u00d8`o?,\u00cf\u00baLA\\\u00deG\u000e&-\u00d3\u0080k\u008b\u00bf\u00f0\u00cc}\u00af,\u001a)@\u0095N\u00ff\u00ed\u0018FVG\u00c7\\=\u00a1\u0007%y\u008aO]\u00dch\u00b9\u0099\u000e\u00f9\u00b3\u001b\u007f\u00e3\u0082(h\u0085\u00ee\u00e7\u001e\u00a1\u009b;\u0002\u00a4;\u0090gs\u00e3\u00c0Q\u00e2\u00b3aS\u00b0\u000b\u0095Ep\u007f\u009aS\u00c6<\u0095\u00f5p\u00f1NH2XB \u00ee\u009fY\u00f6\u00b9\u001a\u0095L\u00e1\u001d\u0080\u00c74\u00f8\bR0\u00e6\u00aaBg\n\u00c5\u00be\u00ca_\u00b8\u0007u?\u000e\u00ab(\u0097d\u008ap\u00a5\u00aa\u00af-\u0091\t\u0090y|\u00ba\u00ba0\u00cc\u00b3\u000b.N;\u00fdZ\u001c\n\u008c5c6\u009f\u00ed\u00e2\u00d7\u00f7\u00c2\u00ab\u0016\u00a2\u00b8(\u00ff\u00da\u0097,\u00f6\u00ffB\u00ednc\u00b4\u001bew\u00b1\u00f69\u0002\u00faQ\u0010F\u00cfn\u00ca\u0012Tx\u00ba8\u00cf\u00b5\u00c2\u00d6T,\u00d4WU. \u00aeV\u000b\u00a5\u00d6\u00c4/\u00d1\u00fe\u0093\u000b\u00ec\u00ccq\\\u00ce\u008f\u00a5\u00a5\u00cb)\u00bbO\u0006W\u00e5\u00be\u00df.\u0089m\u00f4 \u00f1\u00d5t\u00e0b\u000f\u00df\u00f9\u00d5\u00b0@\u00d2q~\u00b4(\u0092\u00ad\u0007d\u00f8\u001e>\u009bm\u00cc3\u00d6\u00a7\u00cc\u00e9\u0003 \u00c9$\u00a4\u00e0A\u00b2\u00bd\u00c7\u00d6\u00d2\u00e2\u00a1\r\u00dd\u00e0\u00bb\u00aa\u00c6\u00d9M\u00e7+\b\u008c\u00d0\u0093\u00e3Gi\u00fb\u00d49\u0018o\u00c2Tp\u00f3n\u001e\u00bf\u009f}W\u008c\u00e9\u00da3\u0017\u00f7r#\u00fb\u00f7\u0099\u00a3\u00c7 \u0093\u00d7\u0089`\u009aU\u00e2x\u0013\u0018Q\u001a5\u009d,\u009f0\u00be\u00c7\u00b9M\u00b7\u00ca\u00c3j`\u0011\u0086y\u00ce\u00ba\u0084 \u00b6\u0090\u00b7\u008d\u00dc\u00da\u00ac[\u00ae\u00bcq\u00db\u00a8\u00fe\u00bb#\u00ae\u00d6\u000fw\u0018\u008e\u00cb$\u008bY\u00f9\u00d3\u009eN-\u0013\u0010\u0098\u00f4(\u0099\u00cdw\u00b2\u00d3\"\u00ccP1?\u001a\u00dd\r\u0010\u00a1X\u00ec\u00abD\u008a\u0080B\u00d2\fP\u0018*7\u00e9^ %\u00bb\u00ca]\u00e8\u00f7&\u009fY\u0018{\u00d7%\\\u00e4\u007f ~AB\u001d\u0016\u00de`\u0094\u00a8\u0099\u00e5\u00c7n(\u00e9 \u001b\u00ce#p\u00f22\u0090*\u0085@F> \u00fd\u00fa\u00a2\u00f9\u001fa\u00ac\u00b9\u008e\u009c\u008b\u009f\u00fb\u0080\u00f6\u00ef\u00e9\u00e6\u009f\u0018\u0092\u0086\u00a0\u00fd\u001b6V\u00f2\u0013?=\u00cd\u00beB_\u00122\u00c3\u0097\u00f5\u00870FH\u0010!B\u009f\u008d\u00ef\u00f5Nh`\u0099h\u00c2#\u0012\r\u00940=\u00e69\u00d1\u00e6;\u001d/,\b\u00f6l\u00c9\u00f9w0\r\u00fd;'\u0090}\u0002\f\u00fe\u00b1BY_\u00a7\u00f8\u0013;,\u0089\u00bd:\u0092\u009dG\u00d6\u00baq\u00d9\u00da\u00fb\u0004\u0088 zGF\u0083G\u008b\u0082\u00fa\u00e4\u00c5\u00d5\u0097\u009d\u0080\u00c9\u00ae\u0001Z/\u0003\u0089\u0093X\u00cf\u0015H\u0017\u00b8\u00ab\u00b2\u00de'\u00b0g\u00a7v\u00b4\u00de`\u00c3\u00e1\u0004\u00cfl\u00c5\u008f\u0099Y\u0083\u00a6h]\u00b1ybw\u008ew\u00fa\u00cd\\\u00e3\u008d\u00c5\u008e\u000f0\u001d\u00db\u00c9\u001e\u00ecu$\u0095p\u00b0\u0014w\u001c\u00ad\u00db\u00c6\u00bbi\u00f2\u00b6\\\u00e8\u0089\u00f5=\u008b\u00d0\u00bd\u0000S\u0090\u00a0\u0014G\u008dl\u00bc\u008d\u00af\fPk\u00fc\u00143R\u00eeF\u00ff7\u0086\u0011\u009f\u0085\u00dd\n\u0004Y\u00f7\u00f2\u00f8\u00fbT}!\u00e7\u00e8\\\u0012\u00d8\u00b3\u00cc\u0096,\u0081\u00b9\u00d5\u00f7\u00a1\u0092\u001e\u00f6+\u00c4f\u00fa\u0090\u0090j^!\u00d10\u00b4\u0093IU\u00d22[\u00bd\u00e9\u00d0\u00dbAX\u0083\u00a0\u00a8\u00a2\u00a9\u0017R\u00a9\u00ca\u0002\u00fcA\u00b4\u00b8\u0090&urh\u00df\u00f6\u001d9X\u00caS\u008a\u00d9h\u00ce Y\u008at\u0090C\u0010\u00e4\u00ca\u00b4\u009ac\u0011\u00afh\u00c5\u00c9\u00c8\u00e9\u00e8f%\u009e L\u00a8*\u0095\u0091\u00aaH\u00ed\u0017I\u0092En?\u0098>\u0006\u00c5\u00cdS\u001d\\Reach\u00bc\u001b\u0097\u00a2i\u00f2\u00f4\u00ae\u0010\b5j\u00f8g>\u00e92,\u00f5rUh\u0083\u00c9\u00ab0\u008c\u00ff\u00b2\u0084gHz\u00ab\u00e6N\u00b9\u00e3\u00d7\u00ad2\u000e<6,n\u00b1\u00d6\u00c90\u0081\u00ab;/\u00e9Lku\u00f8\u00ce${v\u00ba\u00e9\u0002&n\u00c7.[r\u00aaE8O;\u001d\u00a9Q\u0007\u0003\u00ff6\u00f4E\u0004'{\u00aa\u0096:\u001ap}9\u00ba\u00dc\u007f\u00d7\u00fb\u00cc\u0011\u0092\u00d8\u00f6V\u00e8~\u00cd\u001f\u001e3\u00ecJQF\u00dd/u\u00c9l6q\u00e8P\u00d2\u00f5B\u00e5\u00b3 \u0011\u00a2j\u00fb\u00de\u008f\u001aX\u000f\u00e8\u00e3\u00f6F\u00a9\u00de>\u00e9\u007f\u008d\"n\u0013?T\u0090z-g2=x\u008b \u0002]\u00e0\u00c90\u0015\u0000\u00f4\u0012@l\u0017I|b\u00f7\u001c\u0019`\u0003\u0098\u0019C-|T\n#|\u00bf\u0089\u009d\u0010\u00f23h\u00ac\u00a5\u0014\u00b7XjO\u00a3#\u00a17p\u0088 \u00e5Rbi~\u00bf\u000f\u0019\u00c5\u00c7\u00f0\t\u0012\u00b7\u00e6v\"#*\u0098Q\u00e0\u00c8;\u00baP\u0010K\u00ba\u0013a\u00d0 @\u00ec=ak\u00aa*\u00f4\u000fg\u00bb\u007f\u00a4\u0006\u00fb\u00dc\u0083\u00f2?\u0013\u00f3Y\u0019\u00e5\u000b~\u00d2i\u00c0&d\u001c";
                        var17_14 = "\u00f7\u00aaN\u0013\u00ef\u0099j\u0003\u00ce\u0089\u00c0\r&\u00c4\u00ab\u0006Z\u00c2\"\u0012k\u00ad\t\u009d\u00acx\u00ec\u0080q\u0096\u00ba`\u0010X\u00af\u00a5I\u00154\u009e\u00d9r\u00f8>\u00ad\u00f2\u00fa\u00a5\u00c7\u0010b\u0014\u0082\u00f1\u0087\u00c9\u00ce\t\u00e2\u0012Ov&\u00edOW y\u00be\u00b6\u0093\u00d7\u0016\u008fG\u001a\u001f\u00f3\u0012\u007f\u0017\u0085\u00ee\u0087o\u00a0\u000e=\u00de\u00ea\u0084>\u0014\u0094\u001b\u0016\fn\u00b3\u0010\u00c1*\u0099\u00d9f;\u00de\u00149&\u00dc\u00b8i\u00c7\u00b1m\u0018;@\u00eb\bf\u00ba{xg\u00f4\u00d1#*\u00f9\r\u00f5\u0000A\u00cd\u00ba\u0080\u001b\u00b3\u00e1 C\u00e0\u00d2/\u00f40X\u0092z\u00b8_\u00bd\u0010at\u0099\u00a4\u00ccp\u0084\u0089\u00b83.\u00028\u00e1]\u008f\u0003QN\u0018\u00ab\r\u00a4V\u008a>\u00c7\u0002[\u00f1g\u0012O~\u0096\u0098\u00af\u00cc\u0085\u0003Z\u00bd \u00cb(r\u009d\u0000NPDe\u0094\u0086A\f.\u0098)\u0017\u0086l\u0006\u0011\u00af4kR\u0011\u0088hw\u00dcb\t\u00f8\u00e9\u00ea/r8\u00d8\u001d\u008aK \u0000\u000b\u00bc\u000bQ\u001d@\u009bI\u009am\u0081a\u00c0\u00f1\u0003\u00d2W\u00f0\u0002\n\u00c9\u0006+\u0099\u00d6\u00ec1J<\u008cB(\u00cc\u00c6\u00f4\u00da\u00dft$\u0099$)(\u001d\u009cJP\u0088dg\u00b8\u00c0\u00e6\u00a5\b\u00f13\u00bb\u00ba\u00f9Q\\\u00b81\u0080\u0002\u0096\u00e9\u00c0\u0083\u00e2\u00b4\u0010\u00e5l&[OO\u0018g\u00ef8.\u00c3\u0084\u00da\u00ed\u00e2\u0018.C\u00eb\u00be.\u00a6\u00ab;S0,\u00cbhg\u0019\u00138-h\rh\u00d9g\u00c5\u0018\u00e8(\u0093\u00b2,b,l\u00a5\u00ea \u0011\u00f4\u00b7]\u00e4\u00bf\u0091\u00dd\u00bb\u00d4\u00f4\u00bdD0}\u00b3\u0017\u0084\u00ea\u0087p\u00ben\u00d0\u0085\u00ed\u00deM4\f\u00d4jV\u00ddX\u00f4\u00e7D\u0095\u00c2\u00f12\u009d\u00da\u00f9\u00cd\u00ab\u00a6\u00ccv\u00f8\u00bf\u00d6\u00cfM\u00a0\u0004\u00bc-\u0087\u0016\u00fc\u0010\u00dd\u00ba^\u0007\u00be\u0006\u00ef\u000e\u001dP9B\u00b12I\u0094\u0010^\u00d4\u0087\u00fb\u00b4=e\u001a\u0095>\u00cb\u00d4\u00bb\u00e7T\u00ae \u0005\u0015\u00ff\u0005 \u00ab\u00ce\u00ad\u00c5\u00db\u009c\u00df\u00b6\u009f\u00b7\u00cd\u00b1\n\u0098\u007f\u009dQpN\u00ff\u00be\u00bc@\u00e5r_\u0006(\u009ex\u00ec\u00cb\u0015\u0086h\u00f9\u0013]\u00b6\u00a2\u00c6<\u00a9\u00ea\u0091!&d\u00a4\u000e\u00a4R\u00af$\f1\u00be\u00b5\u0099IC\b\u00ae\u000f\u00ce\u0093w\u00e0\u0018\u0002\u0097/b2\u00f1F~\u007fe\u00db\u001e\u00a2\u00b6l\u0085\u0083T\u0085\ft\u0090\u00d51\u0010\u00fe\u00a9\u00c7fx\u008fi?S\u00acIl\u0013\u00fd\u00b48(oX>p\u008c\u00dba@\u00fb\u008ck\u00b4\u00d5\u00b2L\u009e7aG-\u001d\u008f\u00dd\u00d2\u00e2\u00a9\u00b5_\u009f\u008fK\u00be\u00ea\u00995\u0005p\u00a1\u00ad\u00c60M\u0014w\u0014\u00f3f4\u00f1\u0081L\u0085\u00fb\u009d\u00bb,<\u00d8`o?,\u00cf\u00baLA\\\u00deG\u000e&-\u00d3\u0080k\u008b\u00bf\u00f0\u00cc}\u00af,\u001a)@\u0095N\u00ff\u00ed\u0018FVG\u00c7\\=\u00a1\u0007%y\u008aO]\u00dch\u00b9\u0099\u000e\u00f9\u00b3\u001b\u007f\u00e3\u0082(h\u0085\u00ee\u00e7\u001e\u00a1\u009b;\u0002\u00a4;\u0090gs\u00e3\u00c0Q\u00e2\u00b3aS\u00b0\u000b\u0095Ep\u007f\u009aS\u00c6<\u0095\u00f5p\u00f1NH2XB \u00ee\u009fY\u00f6\u00b9\u001a\u0095L\u00e1\u001d\u0080\u00c74\u00f8\bR0\u00e6\u00aaBg\n\u00c5\u00be\u00ca_\u00b8\u0007u?\u000e\u00ab(\u0097d\u008ap\u00a5\u00aa\u00af-\u0091\t\u0090y|\u00ba\u00ba0\u00cc\u00b3\u000b.N;\u00fdZ\u001c\n\u008c5c6\u009f\u00ed\u00e2\u00d7\u00f7\u00c2\u00ab\u0016\u00a2\u00b8(\u00ff\u00da\u0097,\u00f6\u00ffB\u00ednc\u00b4\u001bew\u00b1\u00f69\u0002\u00faQ\u0010F\u00cfn\u00ca\u0012Tx\u00ba8\u00cf\u00b5\u00c2\u00d6T,\u00d4WU. \u00aeV\u000b\u00a5\u00d6\u00c4/\u00d1\u00fe\u0093\u000b\u00ec\u00ccq\\\u00ce\u008f\u00a5\u00a5\u00cb)\u00bbO\u0006W\u00e5\u00be\u00df.\u0089m\u00f4 \u00f1\u00d5t\u00e0b\u000f\u00df\u00f9\u00d5\u00b0@\u00d2q~\u00b4(\u0092\u00ad\u0007d\u00f8\u001e>\u009bm\u00cc3\u00d6\u00a7\u00cc\u00e9\u0003 \u00c9$\u00a4\u00e0A\u00b2\u00bd\u00c7\u00d6\u00d2\u00e2\u00a1\r\u00dd\u00e0\u00bb\u00aa\u00c6\u00d9M\u00e7+\b\u008c\u00d0\u0093\u00e3Gi\u00fb\u00d49\u0018o\u00c2Tp\u00f3n\u001e\u00bf\u009f}W\u008c\u00e9\u00da3\u0017\u00f7r#\u00fb\u00f7\u0099\u00a3\u00c7 \u0093\u00d7\u0089`\u009aU\u00e2x\u0013\u0018Q\u001a5\u009d,\u009f0\u00be\u00c7\u00b9M\u00b7\u00ca\u00c3j`\u0011\u0086y\u00ce\u00ba\u0084 \u00b6\u0090\u00b7\u008d\u00dc\u00da\u00ac[\u00ae\u00bcq\u00db\u00a8\u00fe\u00bb#\u00ae\u00d6\u000fw\u0018\u008e\u00cb$\u008bY\u00f9\u00d3\u009eN-\u0013\u0010\u0098\u00f4(\u0099\u00cdw\u00b2\u00d3\"\u00ccP1?\u001a\u00dd\r\u0010\u00a1X\u00ec\u00abD\u008a\u0080B\u00d2\fP\u0018*7\u00e9^ %\u00bb\u00ca]\u00e8\u00f7&\u009fY\u0018{\u00d7%\\\u00e4\u007f ~AB\u001d\u0016\u00de`\u0094\u00a8\u0099\u00e5\u00c7n(\u00e9 \u001b\u00ce#p\u00f22\u0090*\u0085@F> \u00fd\u00fa\u00a2\u00f9\u001fa\u00ac\u00b9\u008e\u009c\u008b\u009f\u00fb\u0080\u00f6\u00ef\u00e9\u00e6\u009f\u0018\u0092\u0086\u00a0\u00fd\u001b6V\u00f2\u0013?=\u00cd\u00beB_\u00122\u00c3\u0097\u00f5\u00870FH\u0010!B\u009f\u008d\u00ef\u00f5Nh`\u0099h\u00c2#\u0012\r\u00940=\u00e69\u00d1\u00e6;\u001d/,\b\u00f6l\u00c9\u00f9w0\r\u00fd;'\u0090}\u0002\f\u00fe\u00b1BY_\u00a7\u00f8\u0013;,\u0089\u00bd:\u0092\u009dG\u00d6\u00baq\u00d9\u00da\u00fb\u0004\u0088 zGF\u0083G\u008b\u0082\u00fa\u00e4\u00c5\u00d5\u0097\u009d\u0080\u00c9\u00ae\u0001Z/\u0003\u0089\u0093X\u00cf\u0015H\u0017\u00b8\u00ab\u00b2\u00de'\u00b0g\u00a7v\u00b4\u00de`\u00c3\u00e1\u0004\u00cfl\u00c5\u008f\u0099Y\u0083\u00a6h]\u00b1ybw\u008ew\u00fa\u00cd\\\u00e3\u008d\u00c5\u008e\u000f0\u001d\u00db\u00c9\u001e\u00ecu$\u0095p\u00b0\u0014w\u001c\u00ad\u00db\u00c6\u00bbi\u00f2\u00b6\\\u00e8\u0089\u00f5=\u008b\u00d0\u00bd\u0000S\u0090\u00a0\u0014G\u008dl\u00bc\u008d\u00af\fPk\u00fc\u00143R\u00eeF\u00ff7\u0086\u0011\u009f\u0085\u00dd\n\u0004Y\u00f7\u00f2\u00f8\u00fbT}!\u00e7\u00e8\\\u0012\u00d8\u00b3\u00cc\u0096,\u0081\u00b9\u00d5\u00f7\u00a1\u0092\u001e\u00f6+\u00c4f\u00fa\u0090\u0090j^!\u00d10\u00b4\u0093IU\u00d22[\u00bd\u00e9\u00d0\u00dbAX\u0083\u00a0\u00a8\u00a2\u00a9\u0017R\u00a9\u00ca\u0002\u00fcA\u00b4\u00b8\u0090&urh\u00df\u00f6\u001d9X\u00caS\u008a\u00d9h\u00ce Y\u008at\u0090C\u0010\u00e4\u00ca\u00b4\u009ac\u0011\u00afh\u00c5\u00c9\u00c8\u00e9\u00e8f%\u009e L\u00a8*\u0095\u0091\u00aaH\u00ed\u0017I\u0092En?\u0098>\u0006\u00c5\u00cdS\u001d\\Reach\u00bc\u001b\u0097\u00a2i\u00f2\u00f4\u00ae\u0010\b5j\u00f8g>\u00e92,\u00f5rUh\u0083\u00c9\u00ab0\u008c\u00ff\u00b2\u0084gHz\u00ab\u00e6N\u00b9\u00e3\u00d7\u00ad2\u000e<6,n\u00b1\u00d6\u00c90\u0081\u00ab;/\u00e9Lku\u00f8\u00ce${v\u00ba\u00e9\u0002&n\u00c7.[r\u00aaE8O;\u001d\u00a9Q\u0007\u0003\u00ff6\u00f4E\u0004'{\u00aa\u0096:\u001ap}9\u00ba\u00dc\u007f\u00d7\u00fb\u00cc\u0011\u0092\u00d8\u00f6V\u00e8~\u00cd\u001f\u001e3\u00ecJQF\u00dd/u\u00c9l6q\u00e8P\u00d2\u00f5B\u00e5\u00b3 \u0011\u00a2j\u00fb\u00de\u008f\u001aX\u000f\u00e8\u00e3\u00f6F\u00a9\u00de>\u00e9\u007f\u008d\"n\u0013?T\u0090z-g2=x\u008b \u0002]\u00e0\u00c90\u0015\u0000\u00f4\u0012@l\u0017I|b\u00f7\u001c\u0019`\u0003\u0098\u0019C-|T\n#|\u00bf\u0089\u009d\u0010\u00f23h\u00ac\u00a5\u0014\u00b7XjO\u00a3#\u00a17p\u0088 \u00e5Rbi~\u00bf\u000f\u0019\u00c5\u00c7\u00f0\t\u0012\u00b7\u00e6v\"#*\u0098Q\u00e0\u00c8;\u00baP\u0010K\u00ba\u0013a\u00d0 @\u00ec=ak\u00aa*\u00f4\u000fg\u00bb\u007f\u00a4\u0006\u00fb\u00dc\u0083\u00f2?\u0013\u00f3Y\u0019\u00e5\u000b~\u00d2i\u00c0&d\u001c".length();
                        var14_15 = 32;
                        var13_16 = -1;
lbl33:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_16;
                            ReflectionUtil157 = var15_13.substring(EnumHolder137, EnumHolder137 + var14_15);
                            RenderUtil08 = -1;
                            break block18;
                            break;
                        }
lbl38:
                        // 1 sources

                        while (true) {
                            var18_11[var16_12++] = ProjectilePredict.b(var19_17).intern();
                            if ((var13_16 += var14_15) < var17_14) {
                                var14_15 = var15_13.charAt(var13_16);
                                ** continue;
                            }
                            var15_13 = "\u00e3\u00e1\u00c6S\u0005\u0096\\|\u0014O}i\u001fqk\u00bc\u0018\u00fb2\u001b\u008bq\u00f8N\u008c\u0003|\u00b4>\u00b5\u00d9Yx\u00ef~\u00a3w\u00c6\u00c6\u00a07";
                            var17_14 = "\u00e3\u00e1\u00c6S\u0005\u0096\\|\u0014O}i\u001fqk\u00bc\u0018\u00fb2\u001b\u008bq\u00f8N\u008c\u0003|\u00b4>\u00b5\u00d9Yx\u00ef~\u00a3w\u00c6\u00c6\u00a07".length();
                            var14_15 = 16;
                            var13_16 = -1;
lbl47:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_16;
                                ReflectionUtil157 = var15_13.substring(ItemUtil10, ItemUtil10 + var14_15);
                                RenderUtil08 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl52:
                        // 1 sources

                        while (true) {
                            var18_11[var16_12++] = ProjectilePredict.b(var19_17).intern();
                            if ((var13_16 += var14_15) < var17_14) {
                                var14_15 = var15_13.charAt(var13_16);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_17 = var11_9.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl64:
                        // 1 sources

                        ** continue;
                    }
                }
                ProjectilePredict.c = var18_11;
                ProjectilePredict.d = new String[55];
                ProjectilePredict.m = new HashMap<K, V>(13);
                var0_18 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var1_19 = 1; var1_19 < 8; ++var1_19) {
                    v12 = v12;
                    v12[var1_19] = (byte)(var20 << var1_19 * 8 >>> 56);
                }
                var0_18.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_20 = new long[26];
                var3_21 = 0;
                var4_22 = "\u00fa3\u001e\u00e3C\u00b5\u0019E\u00fc\u000b<\u00b6\u00a6\u00f9\u00aa%\u00e2\u00b1\u0011\u00af\u001d5\u00d4\u0001\u0007\u00d5\u00f2\u009b\u0011\u00ecZ\u00b2\u001f\u00a7V\u00e5!J\u00d9/l \u00fa \u009c\u00ae\u00f2.\\,G\u0010\u00c4\u00e3\u00cb\u008b\\\u00d1\u00a3\u008a\u008coF\u009aU\u00b75\u00bc\u00e8\u00b7\u00ed\u00d7\u009a,\u00bd+\u001a\u00ae\u00e4\u00c98IH\u008e\u0019\u00a0\u0004\u00ca\u000e\u00d2'\u0005\u00ef\u0085\u00d4\u0091\u009a\u0006\u00db<\f\u0087}9\u00f6\u00f3[n\u0098\u00b30L \u00c0]\u00eczes\u0094\u00f3U\u00f8r\u00bd\u008f\u00b7$\u009a|V\u00ba\u0001\u001e0\u0006h\u00d4R\u00b6\u00be\u009f\u00a1\u0001\u0090\u00e9\u00fa\u0007\u00b0\u00a9\u0090\u00fcJ\u000e\u00ea \u001a\u0002\u0097\u0015\u00fb\u00c6\u00dag\u00ee\u008aF\u00e9\u00b9\u00de<W~\u00a8\u00c8NlC~:\u00beS\u00da6\u0081\u0001\u00f1mR\u000f\u001c:";
                var5_23 = "\u00fa3\u001e\u00e3C\u00b5\u0019E\u00fc\u000b<\u00b6\u00a6\u00f9\u00aa%\u00e2\u00b1\u0011\u00af\u001d5\u00d4\u0001\u0007\u00d5\u00f2\u009b\u0011\u00ecZ\u00b2\u001f\u00a7V\u00e5!J\u00d9/l \u00fa \u009c\u00ae\u00f2.\\,G\u0010\u00c4\u00e3\u00cb\u008b\\\u00d1\u00a3\u008a\u008coF\u009aU\u00b75\u00bc\u00e8\u00b7\u00ed\u00d7\u009a,\u00bd+\u001a\u00ae\u00e4\u00c98IH\u008e\u0019\u00a0\u0004\u00ca\u000e\u00d2'\u0005\u00ef\u0085\u00d4\u0091\u009a\u0006\u00db<\f\u0087}9\u00f6\u00f3[n\u0098\u00b30L \u00c0]\u00eczes\u0094\u00f3U\u00f8r\u00bd\u008f\u00b7$\u009a|V\u00ba\u0001\u001e0\u0006h\u00d4R\u00b6\u00be\u009f\u00a1\u0001\u0090\u00e9\u00fa\u0007\u00b0\u00a9\u0090\u00fcJ\u000e\u00ea \u001a\u0002\u0097\u0015\u00fb\u00c6\u00dag\u00ee\u008aF\u00e9\u00b9\u00de<W~\u00a8\u00c8NlC~:\u00beS\u00da6\u0081\u0001\u00f1mR\u000f\u001c:".length();
                var2_24 = 0;
                while (true) {
                    var7_25 = var4_22.substring(var2_24, var2_24 += 8).getBytes("ISO-8859-1");
                    v13 = var6_20;
                    v14 = var3_21++;
                    v15 = ((long)var7_25[0] & 255L) << 56 | ((long)var7_25[1] & 255L) << 48 | ((long)var7_25[WatermarkWidget] & 255L) << 40 | ((long)var7_25[3] & 255L) << 32 | ((long)var7_25[4] & 255L) << 24 | ((long)var7_25[5] & 255L) << 16 | ((long)var7_25[6] & 255L) << 8 | (long)var7_25[7] & 255L;
                    v16 = -1;
                    break block20;
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_24 < var5_23) ** continue;
                    var4_22 = "{\u0098\u00fc`\u00f3[D\u009c\u0011\u00fa\u00ce\u00c4]e\u000e=";
                    var5_23 = "{\u0098\u00fc`\u00f3[D\u009c\u0011\u00fa\u00ce\u00c4]e\u000e=".length();
                    var2_24 = 0;
                    while (true) {
                        var7_25 = var4_22.substring(var2_24, var2_24 += 8).getBytes("ISO-8859-1");
                        v13 = var6_20;
                        v14 = var3_21++;
                        v15 = ((long)var7_25[0] & 255L) << 56 | ((long)var7_25[1] & 255L) << 48 | ((long)var7_25[WatermarkWidget] & 255L) << 40 | ((long)var7_25[3] & 255L) << 32 | ((long)var7_25[4] & 255L) << 24 | ((long)var7_25[5] & 255L) << 16 | ((long)var7_25[6] & 255L) << 8 | (long)var7_25[7] & 255L;
                        v16 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl104:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_24 < var5_23) ** continue;
                    break block21;
                    break;
                }
            }
            var8_26 = v15;
            var10_27 = var0_18.doFinal(new byte[]{(byte)(var8_26 >>> 56), (byte)(var8_26 >>> 48), (byte)(var8_26 >>> 40), (byte)(var8_26 >>> 32), (byte)(var8_26 >>> 24), (byte)(var8_26 >>> 16), (byte)(var8_26 >>> 8), (byte)var8_26});
            v17 = ((long)var10_27[0] & 255L) << 56 | ((long)var10_27[1] & 255L) << 48 | ((long)var10_27[WatermarkWidget] & 255L) << 40 | ((long)var10_27[3] & 255L) << 32 | ((long)var10_27[4] & 255L) << 24 | ((long)var10_27[5] & 255L) << 16 | ((long)var10_27[6] & 255L) << 8 | (long)var10_27[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl117:
                // 1 sources

                ** continue;
            }
        }
        ProjectilePredict.g = var6_20;
        ProjectilePredict.l = new Integer[26];
        8439750795676445514L ^ var20;
        var34_28 = new KProperty[13];
        3905078739759979256L ^ var20;
        610878878928890206L ^ var20;
        var34_28[0] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "group", "getGroup()Lsu/catlean/SettingGroup;", 0));
        4578971814223104995L ^ var20;
        4695007498373465605L ^ var20;
        var34_28[1] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "pearls", "getPearls()Z", 0));
        3250217956674010565L ^ var20;
        6460562616386285969L ^ var20;
        var34_28[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "arrows", "getArrows()Z", 0));
        6290164933105050686L ^ var20;
        5750213237206101991L ^ var20;
        var34_28[3] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "tridents", "getTridents()Z", 0));
        8131408044370154581L ^ var20;
        7402333032838171835L ^ var20;
        var34_28[4] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "eggs", "getEggs()Z", 0));
        4044776517980427380L ^ var20;
        6742724648708969107L ^ var20;
        var34_28[5] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "windcharges", "getWindcharges()Z", 0));
        57991827604491634L ^ var20;
        874517864270690778L ^ var20;
        4910640854865500791L ^ var20;
        var34_28[6] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "snowBalls", "getSnowBalls()Z", 0));
        5450900555224304414L ^ var20;
        6892536007505159393L ^ var20;
        4324779822211784617L ^ var20;
        var34_28[7] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "potions", "getPotions()Z", 0));
        8138287883043679729L ^ var20;
        3745579854784835604L ^ var20;
        6192128314320829716L ^ var20;
        var34_28[8] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "drawCircle", "getDrawCircle()Z", 0));
        9086812009762827393L ^ var20;
        3382979166486526690L ^ var20;
        3911584376192852968L ^ var20;
        var34_28[9] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "items", "getItems()Z", 0));
        1852115833041879240L ^ var20;
        2370839402814552006L ^ var20;
        7506723989401287551L ^ var20;
        var34_28[10] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "drawPlayer", "getDrawPlayer()Z", 0));
        4166583764511616699L ^ var20;
        3498308188125136123L ^ var20;
        4648498926652314162L ^ var20;
        var34_28[11] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "drawHit", "getDrawHit()Z", 0));
        1277725487229939303L ^ var20;
        2817854567771705171L ^ var20;
        845802911088651573L ^ var20;
        var34_28[12] = Reflection.property1(new PropertyReference1Impl(ProjectilePredict.class, "lineType", "getLineType()Lsu/catlean/client/features/modules/visual/esp/pearlpredict/ProjectilePredict$LineType;", 0));
        ProjectilePredict.r = var34_28;
        ProjectilePredict.z = new ProjectilePredict((short)var22Fixall, var23_2, var24_3);
        1617720798489435420L ^ var20;
        ProjectilePredict.O = SettingFactory.G(ProjectilePredict.z, "selection", EnumHolder108.BOOLS, null, var25_4, 4, null);
        7102950450323485583L ^ var20;
        4647746886064649851L ^ var20;
        ProjectilePredict.R = SettingFactory.R(ProjectilePredict.z, "pearls", true, ProjectilePredict.z.W(var31_7, (char)var33_8), null, 8, var29_6, null);
        5129378803794022576L ^ var20;
        4647746886064649851L ^ var20;
        ProjectilePredict.W = SettingFactory.R(ProjectilePredict.z, "arrows", true, ProjectilePredict.z.W(var31_7, (char)var33_8), null, 8, var29_6, null);
        6236424774097363010L ^ var20;
        4647746886064649851L ^ var20;
        ProjectilePredict.i = SettingFactory.R(ProjectilePredict.z, "tridents", true, ProjectilePredict.z.W(var31_7, (char)var33_8), null, 8, var29_6, null);
        6526961532041902241L ^ var20;
        4647746886064649851L ^ var20;
        ProjectilePredict.U = SettingFactory.R(ProjectilePredict.z, "eggs", true, ProjectilePredict.z.W(var31_7, (char)var33_8), null, 8, var29_6, null);
        1048281480380004969L ^ var20;
        4647746886064649851L ^ var20;
        ProjectilePredict.A = SettingFactory.R(ProjectilePredict.z, "windcharges", true, ProjectilePredict.z.W(var31_7, (char)var33_8), null, 8, var29_6, null);
        7048783023494723280L ^ var20;
        4647746886064649851L ^ var20;
        ProjectilePredict.M = SettingFactory.R(ProjectilePredict.z, "snowballs", true, ProjectilePredict.z.W(var31_7, (char)var33_8), null, 8, var29_6, null);
        8152831463880449352L ^ var20;
        4647746886064649851L ^ var20;
        ProjectilePredict.V = SettingFactory.R(ProjectilePredict.z, "potions", true, ProjectilePredict.z.W(var31_7, (char)var33_8), null, 8, var29_6, null);
        4684116225789838559L ^ var20;
        4647746886064649851L ^ var20;
        ProjectilePredict.e = SettingFactory.R(ProjectilePredict.z, "draw-circle", true, ProjectilePredict.z.W(var31_7, (char)var33_8), null, 8, var29_6, null);
        5167771535786774241L ^ var20;
        4647746886064649851L ^ var20;
        ProjectilePredict.B = SettingFactory.R(ProjectilePredict.z, "items", true, ProjectilePredict.z.W(var31_7, (char)var33_8), null, 8, var29_6, null);
        4084580774099226998L ^ var20;
        ProjectilePredict.S = SettingFactory.R(ProjectilePredict.z, "draw-player", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, b(), ()Ljava/lang/Boolean;)(), 4, var29_6, null);
        1587420216382363382L ^ var20;
        ProjectilePredict.v = SettingFactory.R(ProjectilePredict.z, "draw-hit", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, w(), ()Ljava/lang/Boolean;)(), 4, var29_6, null);
        4378000158829599315L ^ var20;
        1297462602691333528L ^ var20;
        ProjectilePredict.k = SettingFactory.M((ModuleApi)ProjectilePredict.z, "line-type", EnumHolder01.DOT, null, null, 12, null, var27_5);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x40F6;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ProjectilePredict", exception);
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
            ProjectilePredict.d[n11] = ProjectilePredict.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ProjectilePredict.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ProjectilePredict" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1C66;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ProjectilePredict", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ProjectilePredict.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ProjectilePredict.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ProjectilePredict" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ProjectilePredict.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ProjectilePredict.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

