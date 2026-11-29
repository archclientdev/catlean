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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.LambdaFn01;
import su.catlean.RenderUtil01;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.world.EntitySpawn;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.MinecraftAccessor;
import su.catlean.Bind;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn30;
import su.catlean.BooleanSetting;

public final class CrystalBind
extends ModuleBase {
    @NotNull
    public static final CrystalBind K;
    static final KProperty[] R;
    @NotNull
    private static final LambdaFn29 W;
    @NotNull
    private static final LambdaFn30 C;
    @NotNull
    private static final BooleanSetting b;
    @NotNull
    private static final BooleanSetting m;
    @NotNull
    private static final BooleanSetting y;
    @NotNull
    private static Vec3d d;
    @NotNull
    private static ReflectionUtil84 A;
    private static final long c;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] k;
    private static final Map l;

    private CrystalBind(char c10, long l10) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ c;
        long l12 = l11 ^ 0x2AF9B7ED8549L;
        super(l12, (String)((Object)CrystalBind.b("l", (int)9536, (long)(0x51EDD844F0266729L ^ l11))), CategoryRegistry.w(), null, 4, null);
    }

    private final int m(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x7D58716BC84L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)W.k((short)n10, this, R[0], (short)n11, n12)).intValue();
    }

    private final Bind k(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x18E7C9846A76L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)C.k((short)n10, this, R[1], (short)n11, n12);
    }

    private final boolean L(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x142FAB70D81AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)b.k((short)n10, this, R[WatermarkWidget], (short)n11, n12);
    }

    private final boolean b(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x49CEC87EDC8AL;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 48);
        int n15 = (int)(l11 << 32 >>> 32);
        return (Boolean)m.k((short)n13, this, R[3], (short)n14, n15);
    }

    private final boolean u(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4F6B285B6F2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)y.k((short)n10, this, R[4], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void g(PlayerUpdateEvent var1Fixall) {
        block68: {
            block82: {
                block83: {
                    block80: {
                        block81: {
                            block79: {
                                block84: {
                                    block76: {
                                        block78: {
                                            block77: {
                                                block73: {
                                                    block75: {
                                                        block74: {
                                                            block71: {
                                                                block72: {
                                                                    block69: {
                                                                        block70: {
                                                                            block66: {
                                                                                block65: {
                                                                                    block67: {
                                                                                        block64: {
                                                                                            block63: {
                                                                                                block62: {
                                                                                                    block61: {
                                                                                                        EnumHolder135 = var2_2 = CrystalBind.c ^ 132159914242991L;
                                                                                                        Proxy = EnumHolder135 ^ 103525795917429L;
                                                                                                        var4_3 = (int)(Proxy >>> 48);
                                                                                                        var5_4 = (int)(Proxy << 16 >>> 32);
                                                                                                        var6_5 = (int)(Proxy << 48 >>> 48);
                                                                                                        ShaderManager = EnumHolder135 ^ 97113002774626L;
                                                                                                        var7_6 = (int)(ShaderManager >>> 48);
                                                                                                        var8_7 = ShaderManager << 16 >>> 16;
                                                                                                        var10_8 = EnumHolder135 ^ 111732857473378L;
                                                                                                        var12_9 = EnumHolder135 ^ 84762431438326L;
                                                                                                        var14_10 = EnumHolder135 ^ 1203515724548L;
                                                                                                        var16_11 = EnumHolder135 ^ 88548475094624L;
                                                                                                        var18_12 = EnumHolder135 ^ 68428103625664L;
                                                                                                        var20_13 = EnumHolder135 ^ 90318935386884L;
                                                                                                        Internal36 = EnumHolder135 ^ 31536371096339L;
                                                                                                        var22_14 = (int)(Internal36 >>> 48);
                                                                                                        var23_15 = (int)(Internal36 << 16 >>> 48);
                                                                                                        var24_16 = (int)(Internal36 << 32 >>> 32);
                                                                                                        var25_17 = EnumHolder135 ^ 121808869296734L;
                                                                                                        ReflectionUtil156 = EnumHolder135 ^ 110794598952294L;
                                                                                                        var27_18 = (int)(ReflectionUtil156 >>> 56);
                                                                                                        var28_19 = (int)(ReflectionUtil156 << 8 >>> 32);
                                                                                                        var29_20 = (int)(ReflectionUtil156 << 40 >>> 40);
                                                                                                        var30_21 = EnumHolder135 ^ 24729565995803L;
                                                                                                        var32_22 = 0;
                                                                                                        try {
                                                                                                            try {
                                                                                                                EnumHolder136 = Mc.H((short)((short)var22_14), (short)((short)var23_15), (int)var24_16).crosshairTarget instanceof EntityHitResult;
                                                                                                                if (var32_22 != 0) break block61;
                                                                                                                if (EnumHolder136 == 0) break block62;
                                                                                                            }
                                                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            ReflectionUtil157 = Mc.H((short)((short)var22_14), (short)((short)var23_15), (int)var24_16).crosshairTarget;
                                                                                                            3912398810889089144L ^ var2_2;
                                                                                                            Intrinsics.checkNotNull(ReflectionUtil157, "null cannot be cast AutoArmor non-null type net.minecraft.world.phys.EntityHitResult");
                                                                                                            EnumHolder136 = ((EntityHitResult)ReflectionUtil157).getEntity() instanceof EndCrystalEntity;
                                                                                                        }
                                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        if (var32_22 != 0) break block63;
                                                                                                        if (EnumHolder136 == 0) break block62;
                                                                                                    }
                                                                                                    catch (NumberFormatException ItemUtil10) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    EnumHolder136 = 1;
                                                                                                    break block63;
                                                                                                }
                                                                                                EnumHolder136 = 0;
                                                                                            }
                                                                                            var33_23 = EnumHolder136;
                                                                                            try {
                                                                                                try {
                                                                                                    v10 = Mc.H((short)((short)var22_14), (short)((short)var23_15), (int)var24_16).crosshairTarget instanceof BlockHitResult;
                                                                                                    if (var32_22 != 0) break block64;
                                                                                                    if (v10 == 0) break block65;
                                                                                                }
                                                                                                catch (NumberFormatException v11) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                v12 = Mc.i((char)var4_3, var5_4, (short)var6_5);
                                                                                                v13 = Mc.H((short)((short)var22_14), (short)((short)var23_15), (int)var24_16).crosshairTarget;
                                                                                                1381539926786700210L ^ var2_2;
                                                                                                Intrinsics.checkNotNull(v13, "null cannot be cast AutoArmor non-null type net.minecraft.world.phys.BlockHitResult");
                                                                                                v10 = (int)Intrinsics.areEqual(v12.getBlockState(((BlockHitResult)v13).getBlockPos()).getBlock(), Blocks.OBSIDIAN);
                                                                                            }
                                                                                            catch (NumberFormatException v14) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    if (var32_22 != 0) break block66;
                                                                                                    if (v10 != 0) break block67;
                                                                                                }
                                                                                                catch (NumberFormatException v15) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                v16 = Mc.i((char)var4_3, var5_4, (short)var6_5);
                                                                                                v17 = Mc.H((short)((short)var22_14), (short)((short)var23_15), (int)var24_16).crosshairTarget;
                                                                                                6354406482082653376L ^ var2_2;
                                                                                                Intrinsics.checkNotNull(v17, "null cannot be cast AutoArmor non-null type net.minecraft.world.phys.BlockHitResult");
                                                                                                v10 = (int)Intrinsics.areEqual(v16.getBlockState(((BlockHitResult)v17).getBlockPos()).getBlock(), Blocks.BEDROCK);
                                                                                                if (var32_22 != 0) break block66;
                                                                                            }
                                                                                            catch (NumberFormatException v18) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            if (v10 == 0) break block65;
                                                                                        }
                                                                                        catch (NumberFormatException v19) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    v10 = 1;
                                                                                    break block66;
                                                                                }
                                                                                v10 = 0;
                                                                            }
                                                                            var34_24 = v10;
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (!RenderUtil01.O(this.k(var20_13).y(), var10_8)) break block68;
                                                                                        v20 = CrystalBind.A;
                                                                                        v21 = this.m(var12_9);
                                                                                        v22 = var33_23;
                                                                                        if (var32_22 != 0) break block69;
                                                                                    }
                                                                                    catch (NumberFormatException v23) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    if (v22 == 0) break block70;
                                                                                }
                                                                                catch (NumberFormatException v24) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v22 = 1;
                                                                                break block71;
                                                                            }
                                                                            catch (NumberFormatException v25) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        v22 = var34_24;
                                                                    }
                                                                    try {
                                                                        if (var32_22 != 0) break block71;
                                                                        if (v22 == 0) break block72;
                                                                    }
                                                                    catch (NumberFormatException v26) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v22 = WatermarkWidget;
                                                                    break block71;
                                                                }
                                                                v22 = 4;
                                                            }
                                                            if (!v20.a(var25_17, v21 * v22)) break block68;
                                                            var36_25 = new Item[1];
                                                            4662066995113495980L ^ var2_2;
                                                            Intrinsics.checkNotNullExpressionValue(Items.END_CRYSTAL, "END_CRYSTAL");
                                                            var35_27 = ItemUtil.I.b(var36_25, var14_10).I();
                                                            var37_28 = new Block[1];
                                                            9003373401394873486L ^ var2_2;
                                                            Intrinsics.checkNotNullExpressionValue(Blocks.OBSIDIAN, "OBSIDIAN");
                                                            var36_26 = ItemUtil.I.d(var37_28, (char)var7_6, var8_7).I();
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                v27 = var36_26;
                                                                                v28 = -1;
                                                                                if (var32_22 != 0) break block73;
                                                                                if (v27 != v28) break block74;
                                                                            }
                                                                            catch (NumberFormatException v29) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v27 = var34_24;
                                                                            if (var32_22 != 0) break block75;
                                                                        }
                                                                        catch (NumberFormatException v30) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (v27 != 0) break block74;
                                                                    }
                                                                    catch (NumberFormatException v31) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v27 = var33_23;
                                                                    if (var32_22 != 0) break block75;
                                                                }
                                                                catch (NumberFormatException v32) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (v27 == 0) break block76;
                                                            }
                                                            catch (NumberFormatException v33) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        v27 = var35_27;
                                                    }
                                                    v28 = -1;
                                                }
                                                try {
                                                    try {
                                                        if (var32_22 != 0) break block77;
                                                        if (v27 == v28) break block76;
                                                    }
                                                    catch (NumberFormatException v34) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v27 = var35_27;
                                                    6570455370345248934L ^ var2_2;
                                                    v28 = 9;
                                                }
                                                catch (NumberFormatException v35) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        if (var32_22 != 0) break block78;
                                                        if (v27 >= v28) break block76;
                                                    }
                                                    catch (NumberFormatException v36) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v27 = var36_26;
                                                    if (var32_22 != 0) break block79;
                                                }
                                                catch (NumberFormatException v37) {
                                                    throw new NumberFormatException();
                                                }
                                                4099814507321469886L ^ var2_2;
                                                v28 = 9;
                                            }
                                            catch (NumberFormatException v38) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        if (v27 < v28) break block84;
                                    }
                                    return;
                                }
                                v27 = var33_23;
                            }
                            try {
                                try {
                                    if (var32_22 != 0) break block80;
                                    if (v27 == 0) break block81;
                                }
                                catch (NumberFormatException v39) {
                                    throw new NumberFormatException();
                                }
                                v40 = Mc.r(var16_11);
                                v41 = (PlayerEntity)Mc.f(var18_12);
                                v42 = Mc.H((short)((short)var22_14), (short)((short)var23_15), (int)var24_16).crosshairTarget;
                                6770708863455658162L ^ var2_2;
                                Intrinsics.checkNotNull(v42, "null cannot be cast AutoArmor non-null type net.minecraft.world.phys.EntityHitResult");
                                v40.attackEntity(v41, ((EntityHitResult)v42).getEntity());
                                Mc.f(var18_12).swingHand(Hand.MAIN_HAND);
                                return;
                            }
                            catch (NumberFormatException v43) {
                                throw new NumberFormatException();
                            }
                        }
                        v27 = Mc.f(var18_12).getInventory().getSelectedSlot();
                    }
                    var37_29 = v27;
                    try {
                        try {
                            try {
                                if (var32_22 != 0) break block82;
                                if (var34_24 == 0) {
                                }
                                ** GOTO lbl341
                            }
                            catch (NumberFormatException v44) {
                                throw new NumberFormatException();
                            }
                            if (Mc.f(var18_12).getInventory().getSelectedSlot() == var36_26) break block83;
                        }
                        catch (NumberFormatException v45) {
                            throw new NumberFormatException();
                        }
                        ItemUtil.I.W((byte)var27_18, var36_26, var28_19, var29_20);
                    }
                    catch (NumberFormatException v46) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    v47 = Mc.H((short)var22_14, (short)var23_15, var24_16);
                    8048937498992141268L ^ var2_2;
                    Intrinsics.checkNotNull(v47, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.MinecraftAccessor");
                    ((MinecraftAccessor)v47).idoItemUse();
                    LambdaFn01.K(LambdaFn01.V, this.m(var12_9), (byte)0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, H(int int ), ()V)((int)var35_27, (int)var37_29), WatermarkWidget, var30_21, null);
                    if (var32_22 == 0) break block68;
lbl341:
                    // WatermarkWidget sources

                    ItemUtil.I.W((byte)var27_18, var35_27, var28_19, var29_20);
                }
                catch (NumberFormatException v48) {
                    throw new NumberFormatException();
                }
            }
            LambdaFn01.K(LambdaFn01.V, this.m(var12_9), (byte)0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, V(int ), ()V)((int)var37_29), WatermarkWidget, var30_21, null);
        }
    }

    @Flow
    private final void b(EntitySpawn entitySpawn) {
        block18: {
            int n10;
            int n11;
            int n12;
            int n13;
            long l10;
            block21: {
                int n14;
                int n15;
                int n16;
                long l11;
                long l12;
                block22: {
                    int n17;
                    long l13;
                    long l14;
                    int n18;
                    long l15;
                    block20: {
                        long l16;
                        block19: {
                            block17: {
                                long l18 = l10 = c ^ 0x5B548A2CDC1FL;
                                l18 = l18 ^ 0x7D4190DB41C5L;
                                n13 = (int)(l18 >>> 48);
                                n12 = (int)(l18 << 16 >>> 32);
                                n11 = (int)(l18 << 48 >>> 48);
                                l12 = l17 ^ 0x1D5A425E0470L;
                                l11 = l17 ^ 0x73EEA6F669D0L;
                                l16 = l17 ^ 0x7D8B0C6AF6D8L;
                                l15 = l17 ^ 0x24D4B3518B62L;
                                long l19 = l17 ^ 0x206A6F64F248L;
                                n16 = (int)(l19 >>> 32);
                                n15 = (int)(l19 << 32 >>> 48);
                                n14 = (int)(l19 << 48 >>> 48);
                                long l20 = l17 ^ 0x682777DE1571L;
                                n18 = (int)(l20 >>> 56);
                                l14 = l20 << 8 >>> 8;
                                l13 = l17 ^ 0xF5BDB1D2A1DL;
                                n17 = 57;
                                try {
                                    try {
                                        n10 = entitySpawn.getEntity() instanceof EndCrystalEntity;
                                        if (n17 == 0) break block17;
                                        if (n10 == 0) break block18;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n10 = Intrinsics.areEqual(d, Vec3d.ZERO);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (n17 == 0) break block19;
                                    if (n10 != 0) break block18;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                double d10 = entitySpawn.getEntity().squaredDistanceTo(d) - 4.0;
                                n10 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (n17 == 0) break block20;
                                if (n10 >= 0) break block18;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Vec3d vec3d = Vec3d.ZERO;
                            long cfr_ignoredFixall = 0x69155631306D8B3BL ^ l10;
                            Intrinsics.checkNotNullExpressionValue(vec3d, "ZERO");
                            d = vec3d;
                            n10 = this.L(l16) ? 1 : 0;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (n17 == 0) break block21;
                        if (n10 == 0) break block22;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    ClientPlayerEntity clientPlayerEntity = Mc.f(l12);
                    Vec3d vec3d = this.W(l15, entitySpawn.getEntity()).add(0.0, 0.15, 0.0);
                    long cfr_ignored_2 = 0x2E4C54647A8141C6L ^ l10;
                    Intrinsics.checkNotNullExpressionValue(vec3d, "add(...)");
                    Vec3d vec3d2 = vec3d;
                    clientPlayerEntity.setPitch(Rotation.g.Q((byte)n18, l14, vec3d2).I(l13).C());
                }
                Mc.r(l11).attackEntity((PlayerEntity)Mc.f(l12), entitySpawn.getEntity());
                Mc.f(l12).swingHand(Hand.MAIN_HAND);
                n10 = this.b(n16, n15, n14) ? 1 : 0;
            }
            try {
                if (n10 != 0) {
                    ClientWorld clientWorld = Mc.i((char)n13, n12, (short)n11);
                    Entity entity = entitySpawn.getEntity();
                    long cfr_ignored_3 = 0x21C5B3F21C36E0A6L ^ l10;
                    Intrinsics.checkNotNull(entity, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.boss.enderdragon.EndCrystal");
                    clientWorld.removeEntity(((EndCrystalEntity)entity).getId(), Entity.RemovalReason.KILLED);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    private static final void s(int n10) {
        long l10 = c ^ 0x1E400989EA81L;
        long l11 = l10 ^ 0x2B68982B448L;
        int n11 = (int)(l11 >>> 56);
        int n12 = (int)(l11 << 8 >>> 32);
        int n13 = (int)(l11 << 40 >>> 40);
        ItemUtil.I.W((byte)n11, n10, n12, n13);
    }

    private static final void U(int n10) {
        Vec3d vec3d;
        long l10;
        long l11;
        long l12;
        block11: {
            Vec3d vec3d2;
            long l13;
            block10: {
                block9: {
                    long l14 = l13 = c ^ 0x3C1AAE82E870L;
                    l12 = l14 ^ 0x93F04A2A629L;
                    long l15 = l14 ^ 0x5886EC0D40CCL;
                    int n11 = (int)(l15 >>> 48);
                    int n12 = (int)(l15 << 16 >>> 48);
                    int n13 = (int)(l15 << 32 >>> 32);
                    l11 = l14 ^ 0xA1C3131AC5FL;
                    l10 = l14 ^ 0x525582C038C4L;
                    MinecraftClient minecraftClient = Mc.H((short)n11, (short)n12, n13);
                    long cfr_ignored_0 = 0x6FB3D62AD080780BL ^ l13;
                    Intrinsics.checkNotNull(minecraftClient, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.MinecraftAccessor");
                    ((MinecraftAccessor)minecraftClient).idoItemUse();
                    int n14 = 57;
                    try {
                        try {
                            try {
                                if (n14 == 0 || (vec3d = Mc.H((short)((short)n11), (short)((short)n12), (int)n13).crosshairTarget) == null) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Vec3d vec3d3 = vec3d.getPos();
                            vec3d2 = vec3d3;
                            vec3d = vec3d3;
                            if (n14 == 0) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (vec3d2 != null) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                Vec3d vec3d4 = Vec3d.ZERO;
                vec3d2 = vec3d4;
                vec3d = vec3d4;
            }
            long cfr_ignoredFixall = 0x6915317F14C3BF54L ^ l13;
            Intrinsics.checkNotNullExpressionValue(vec3d2, "ZERO");
        }
        try {
            d = vec3d;
            if (K.u(l11)) {
                LambdaFn01.K(LambdaFn01.V, K.m(l12), (byte)0, false, () -> CrystalBind.s(n10), WatermarkWidget, l10, null);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private static final void H(int n10, int n11) {
        long l10;
        long l11 = l10 = c ^ 0x6E4870C5A4FAL;
        long l12 = l11 ^ 0x5B6DDAE5EAA3L;
        long l13 = l11 ^ 0x72BEF0CEFA33L;
        int n12 = (int)(l13 >>> 56);
        int n13 = (int)(l13 << 8 >>> 32);
        int n14 = (int)(l13 << 40 >>> 40);
        long l14 = l11 ^ 0x75C87744EL;
        ItemUtil.I.W((byte)n12, n10, n13, n14);
        LambdaFn01.K(LambdaFn01.V, K.m(l12), (byte)0, false, () -> CrystalBind.U(n11), WatermarkWidget, l14, null);
    }

    private static final void e(int n10) {
        long l10 = c ^ 0x16E2171A2192L;
        long l11 = l10 ^ 0xA1497117F5BL;
        int n11 = (int)(l11 >>> 56);
        int n12 = (int)(l11 << 8 >>> 32);
        int n13 = (int)(l11 << 40 >>> 40);
        ItemUtil.I.W((byte)n11, n10, n12, n13);
    }

    private static final void V(int n10) {
        Vec3d vec3d;
        long l10;
        long l11;
        long l12;
        block11: {
            Vec3d vec3d2;
            long l13;
            block10: {
                block9: {
                    long l14 = l13 = c ^ 0x655787830967L;
                    l12 = l14 ^ 0x50722DA3473EL;
                    long l15 = l14 ^ 0x1CBC50CA1DBL;
                    int n11 = (int)(l15 >>> 48);
                    int n12 = (int)(l15 << 16 >>> 48);
                    int n13 = (int)(l15 << 32 >>> 32);
                    l11 = l14 ^ 0x535118304D48L;
                    l10 = l14 ^ 0xB18ABC1D9D3L;
                    MinecraftClient minecraftClient = Mc.H((short)n11, (short)n12, n13);
                    long cfr_ignored_0 = 0x128F6152857E85CCL ^ l13;
                    Intrinsics.checkNotNull(minecraftClient, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.MinecraftAccessor");
                    ((MinecraftAccessor)minecraftClient).idoItemUse();
                    int n14 = 0;
                    try {
                        try {
                            try {
                                if (n14 != 0 || (vec3d = Mc.H((short)((short)n11), (short)((short)n12), (int)n13).crosshairTarget) == null) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Vec3d vec3d3 = vec3d.getPos();
                            vec3d2 = vec3d3;
                            vec3d = vec3d3;
                            if (n14 != 0) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (vec3d2 != null) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                Vec3d vec3d4 = Vec3d.ZERO;
                vec3d2 = vec3d4;
                vec3d = vec3d4;
            }
            long cfr_ignoredFixall = 0x5A8F7B5E44896B66L ^ l13;
            Intrinsics.checkNotNullExpressionValue(vec3d2, "ZERO");
        }
        try {
            d = vec3d;
            if (K.u(l11)) {
                LambdaFn01.K(LambdaFn01.V, K.m(l12), (byte)0, false, () -> CrystalBind.e(n10), WatermarkWidget, l10, null);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        CrystalBind.c = KeyCombiner.a(2745495021735007005L, 8312944967092699343L, MethodHandles.lookup().lookupClass()).a(109238707311867L);
                        EnumHolder135 = var20 = CrystalBind.c ^ 61582244581497L;
                        var22Fixall = EnumHolder135 ^ 113577499354234L;
                        Proxy = EnumHolder135 ^ 62616289108001L;
                        var24_2 = (int)(Proxy >>> 32);
                        var25_3 = (int)(Proxy << 32 >>> 48);
                        var26_4 = (int)(Proxy << 48 >>> 48);
                        ShaderManager = EnumHolder135 ^ 86591650569384L;
                        var27_5 = (int)(ShaderManager >>> 32);
                        var28_6 = (int)(ShaderManager << 32 >>> 48);
                        var29_7 = (int)(ShaderManager << 48 >>> 48);
                        Internal36 = EnumHolder135 ^ 74922016804428L;
                        var30_8 = (int)(Internal36 >>> 48);
                        var31_9 = Internal36 << 16 >>> 16;
                        var33_10 = EnumHolder135 ^ 70595164465852L;
                        CrystalBind.g = new HashMap<K, V>(13);
                        var11_11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                        EnumHolder136 = new byte[8];
                        EnumHolder137 = EnumHolder136;
                        EnumHolder136[0] = (byte)(var20 >>> 56);
                        for (var12_12 = 1; var12_12 < 8; ++var12_12) {
                            EnumHolder137 = EnumHolder137;
                            EnumHolder137[var12_12] = (byte)(var20 << var12_12 * 8 >>> 56);
                        }
                        var11_11.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                        var18_13 = new String[28];
                        var16_14 = 0;
                        var15_15 = "\u00c2\u00b6+,\u00d3|n\u000b\u00e6\u0017\u0080;\u00e5\u0005\u00cfV\u001a\u00de\u000fG\u00b2\u0097Z5\u00e4\u00d4\u000f\u0010\u00ec\u00a1\u0084\u00ba\u00d0\u009bUWG\u00ad33\u0085\u0097C\u009e\u0017\u00ec\u0097\u00a5\u0014\u00c1\u00c8\r\u0080\u008d'Q\u0090\u00c4t\u00ceEyH\f]\u0001\u00d8p\OBFSTR\u00bc\u009e\u0089\u00cb\u00e9\u00d1\u00a9\u00cej\u00bb+\u00c8\u0093@\u009a}\u0087l9\u0012\"\u0087uM\u0082pik\u00f9\u00fcL\u00f5P\u0013\u00f6\u00f1z\u00bd\u00e1Vl_\u00f5r\u00b1TU\r\u0005\u0012(\u00b5\u00c0\u0080\u00d1\n\\\u00fa\u001a\u00ed\u008a\u008d\u00d8\u00d57c\u00dcj\u00f6\u00f3\u00f4-\u0012\u008a\u00de\u009b\u00eagL\u009b8s\u00ba\u0082\u00a5\u000eI\u00f2<\u0096\u00ef(\u0011L\u000e\u00fd$\u00be\u00c4\u0095H]\u009f\u00d6l\u009c\u008f\u0091\u0094\u0019\\\u00b9k \u009c\u00f6;\u00b8\u00a0\u00ec\u0012\u00bb\u0081p\u00ea\u00a9\u00b5U\u00da\"\u00dcF\u0080R\u00c3q\u00c0\u00f4\u0012\u009bZ\u00ed\u0096[\u00cf~\u00de\u00c4[\u00102*\u009a\u0087\u00e7u\u00ff\u00811\u00c2f\u0007\u00cc4\f\b\u009bT\u009c\u00cebY5\u00f98\u00cai\u00f4\u008a\u000b3\u00a9>\u00b8\u00d2FGQ#P\u00ce\u00c8\u0080\u0090\u0086Q\u00f8\u00cbY\u0005\u00ea\u0090]\u009a\u0081)P\u00de[\u00ec\u00ef\u0085\u00e9\u00c4\u00c1\u00a9\u00a8I\u001fl\u00aa\"\u001e\u0080o\u00de\u00bd5\u00ec\u00fc\u00e3\u0082w\u0004\u001a\u00df;\"\u0084I/\u00ad$\u00b0\u008b\\\u00c4\u00d6R$\u0089\u00b6\u0081ajI\u00bd'z\u00cd\u001e(\u00f4{\u00a9\u008dB\u00a3\u00ebN\u00a9\u00ed\u009e\u00a48\u00bav\u00bd\u0000\u0000m\u00dc\f\u00fe\u00f2\u0002\n/\u0005)\u00d6\f\u00c9\u00e7\u008e\u00c0H\u00f9\u00a8\u0013\u00b9\u00e5 \u001e{\u00b4\u00f6{\u00e9B\u00bf\u00af-\u00c9Uk\u00cd\u00ad\u009fH\u00c4\t\u00c5\u00c9#`S\u00c4\u00bda\u00be\u00001\u00ef\u0086(s\u00c4\u00d0\u00af\u0083\u008b\u0093\u001aR\u00f0\u0010\u00af\u00a69\u00e6z\u00e5\u00d8\u00d3\u00cc\u0085:cQ\u00fa\u00f6\u001dv\u008d\u00a4\u00ac!\u00eb`\u00e3\u00d4}\u00aa\u00f8i\u0090\u00cb\u00e1m\u00d6\u0003\t\bs\u0006\u00dbw\f}\u00fd\"\u0004\u00a0z\u00bb\u0099\u00cb\u0006\u00a7`G\u0001\u008a\u0082\u00ea\u00a1\u009a\u0004Y\u0013\n\u00bb\u00a8\u0082\b\u0089\u00f5cC(S\u0088q>\u0018\u00e8\u00da\u0001\u00c2\u00cf\u008a\u0095\u00ee\u001e!\u00a1O\u00e6\u0099)\u00ee?\u00fa\u009d\u00ebE\u0006\u0095\u00f7\u0088\u001f\u00b9\u00d0;\u0097'fu\u0018\u00b8\u00a6\u00fe\u00e7\u00c0H4\u00a3\u00f4#,\u0090 #\u00892MJZ`T\u00fc\u00b5\u00a1\u00b7\u00c0\u00b0\u00e4:v\u00ab\u00ad\u00ed\u00f3\u00cd&:Y\u00b7\u00cd\u00f8\u0095X\u00d4#F\u00f7y\u009a\u00b14\u00d7\u0007\u0095e7\u00b8\u00c7\u00b0\u009a\" \u00ef*W\u0019&\f=\u0004xDZ\u00ac\u008e?\u0000A\u001a\u00b1\u00075\u00f05>0f\u0000\u0082\u0088\u001f\u00c3\u0095\u009a8\u00c4\u00ad\u0006@I\u0001I>\u00a9\u00c5\u00fd'\u00fe\u00f5MaU\b]\u00e7-~g\u00ea\u00ccZ\u0001\u001c\u00aeuY\u00a1\u007f\u0085\u00c3\u0093\u00ca9v\u00c8\u00f2\u0099\u00ab\u00cb\u0010\u0016\u0012*v\u00e8\u00e6%\u00a4}K\u00e5\u0088\t\u0005T-\u00fc\u00e4\u00b7C:\u001e\u00ba\u0019c\u0014\u0086|\u00a4&&ho2\u0006\u00a35\u00e0\u0089\u00c9\u00df(\u0099\u0095x\f\u00eb\u00da\u0097\u00ff\u00c2\u0006M\u001c\u009e\u000f\u00f3\u00b7TI\u00c2e\u009egO\u0005C\u00cf\u00c3+V\u0007<]M[:\u000f\u00e6\u0014\u00cd\u00ceQf?\u00da]<\u008d\u0081\b\u00e7\u0019\"!\u00ae/\u00aa\u000f\u00e2Q\u00e9\u00adp\u009d\u00e9\u00977k[\u00d7\u00e6\u008bu\u00f4\u00c6[\u00feR\u0090\u0086\u00d84O\u00cd=\u0091\u00bc5\u008c\u00b5\u00b5i\u00c9`\u00d16;0\u00a5KN6\u00a9\"/\u00de\u00e2 \u00f1\u00c0\u00df\u00e1\u00c0\u001a\u00cd\u0004\u00f3\u00e1w\u0099\u00f4\u009b\u0092L\u0098c\u00bcA\u00ectT\u00b30?\u00cd\u00ceG\u00e0\u00a4\" \u00c5J\u00f3jy\u00e8\u00ddO\u00c2]\u00d6\u00c8Wd\u0093\u00e7c\u009b\t`\u00a0q\u00a7\u00aak\u00bfK35\u008c\u0084\u0091\u0088\u00f1\t\u0094\u00b1\u00dc\u00feP\u008bY8nd\u00f89\u00a25\u009c8C\u00fa6\u00ae6R\u00b8n\u00c7\u00e45\u0098-\u00cdS\u00a5\u00b0K\u00ca\u00077\u00ff\u00ad+\u00eaE\u0015\u001b\u0093\u0094\u00a0\u00bd\u008b\u00b3\u0017\u00d1\u00c0F\u00af\u00f3\u008a\u0010\\\u0001\u00aa\u00d5\u008f\u009a/i\u00e6~\u00f8B?!{b=\u00173\u00d5\u00a7`\u001c\u00d2\u00f1+\u00d5\u00dc\u00f4V\u008b\u00152\u0014\u0083\u0018\u00e6\u00ea\u00a7\u0010\u00b0\u00ac\u0095#\u00fe\u0005\u00ad\u00de\u00f5l\u00c6A\u0004\u00a1\u00a9\u008c\u009aX\u00d0`\u00e9\u00cc\u00c5\u00bac42\u0081\u00d8\u008d\u00e5\u001d\u00a2\u0006\u00b4\u0096 \u0019g\u00a5\u0085\u001c\u001c\u0083h`\u008fy\u00f9-\u00e0\u00f7\u009d\u00feVu)t\u00101\u0084\u00da*A\u00f0\u0088\u0017\u007f\u00da \u00b9\u00cc\u00a9\u00e1$\u00b0d\u00a5\u00d6\u001d\u00fc7\u00c3\u009e\b\u008a\u00d6!\u00bb\u00edBE?\u00c1FX>y\u00a0\u008e\u00eeY\u0010(t\u00cfqA\u00db\u00b58\u00f6iKIy\u0016\u00e5\u001d \u00a67Ar\u0094dn\u00f3\u00ec*\\\u008b\u00b0c\u000e\u00a8\u00c7\u00f3\u0082Y\u00a2\u00ee\u0018\u00d8\u00b8>\n\u00ea\u00a12\u00d6\u00a9\u0010\u00b7\u009b\u00c7\u0002H*\u00b1\u00d2\t\u008bs\u00deVW\u0099f\u00105 5\u009d}\u00f8h`\t\u00c9,\t\u00d6\u00c1\u00f9}\u0018{\u0088a(\u00b3\u0080\u00d9i<\r*\u00a4b\u00f7bqk\u00ae\u00e02\u00f6\u00b5\n\u00b4x\u00829\u0010F\u00df\u0097\u0003w\u00da\u0088\u00f4\u0005\u0083\u00a3i\u0003\u00dct&\u0081Vf\u000e\u00060\u00c9\u00b4\u00c4o>\u0087ZE\u00fd\u00ee\u00b9\u00a0\u009e\u00be\u00e7;\u00a9\u008e\u00faF\u0007\u00b0x\u00cd\u00a8H\u00d1\u0094\\\u00dd\u00fb\u00a1#h\u00e6\u00f88\u0084\u00e4\u0007\u0086\u00b8[\f\u00ae\u008c>\u00c9\u009cL6\u00fc\u00d1\u00a5\u00f0]B\u00fc\u00f6$\u00f6@\u00faVZ~\u009e\u00f6 \u0013Rv_|\u00e7M\u00e1\u00c4b\u0001\f\f\u00cf\u00ebj\u00fd9I\u00fe{8Q\u00be\u00a4\u0007\u00189\u0098#\u00af\u00e7|:$\u0089\u00d2X5b\u00ca\u00dev\u00a5v\u00d6\u0095\u00ebW\u00a4\n \u009f\u0012\u0096\u00c7\u0012T\u00c4F\u00a2D%\\\u00f9Q\u00e9\u00cd\u00c2\u00a6}K\u0099\u009b_q\u00ed\u009b#p\u00e0-\u00ec\u00dc\u0018|W<\u0098\u009e\u00ef<!\u009d\u00f1\u00d9\u00ce\u001f6\"\u00a3h7\u00f5\u00d5\u00d0\u001c\u0098- X\u00a2|\u0013\u00dc\u00c1\u0098\u0005\u00f8\u008d3\u0010\u009e\u00fcOx\u000e\u0099F\u0094\r\u0015t\u00bc\u00caRD9\u00be\u00ca\u00aa;";
                        var17_16 = "\u00c2\u00b6+,\u00d3|n\u000b\u00e6\u0017\u0080;\u00e5\u0005\u00cfV\u001a\u00de\u000fG\u00b2\u0097Z5\u00e4\u00d4\u000f\u0010\u00ec\u00a1\u0084\u00ba\u00d0\u009bUWG\u00ad33\u0085\u0097C\u009e\u0017\u00ec\u0097\u00a5\u0014\u00c1\u00c8\r\u0080\u008d'Q\u0090\u00c4t\u00ceEyH\f]\u0001\u00d8p\OBFSTR\u00bc\u009e\u0089\u00cb\u00e9\u00d1\u00a9\u00cej\u00bb+\u00c8\u0093@\u009a}\u0087l9\u0012\"\u0087uM\u0082pik\u00f9\u00fcL\u00f5P\u0013\u00f6\u00f1z\u00bd\u00e1Vl_\u00f5r\u00b1TU\r\u0005\u0012(\u00b5\u00c0\u0080\u00d1\n\\\u00fa\u001a\u00ed\u008a\u008d\u00d8\u00d57c\u00dcj\u00f6\u00f3\u00f4-\u0012\u008a\u00de\u009b\u00eagL\u009b8s\u00ba\u0082\u00a5\u000eI\u00f2<\u0096\u00ef(\u0011L\u000e\u00fd$\u00be\u00c4\u0095H]\u009f\u00d6l\u009c\u008f\u0091\u0094\u0019\\\u00b9k \u009c\u00f6;\u00b8\u00a0\u00ec\u0012\u00bb\u0081p\u00ea\u00a9\u00b5U\u00da\"\u00dcF\u0080R\u00c3q\u00c0\u00f4\u0012\u009bZ\u00ed\u0096[\u00cf~\u00de\u00c4[\u00102*\u009a\u0087\u00e7u\u00ff\u00811\u00c2f\u0007\u00cc4\f\b\u009bT\u009c\u00cebY5\u00f98\u00cai\u00f4\u008a\u000b3\u00a9>\u00b8\u00d2FGQ#P\u00ce\u00c8\u0080\u0090\u0086Q\u00f8\u00cbY\u0005\u00ea\u0090]\u009a\u0081)P\u00de[\u00ec\u00ef\u0085\u00e9\u00c4\u00c1\u00a9\u00a8I\u001fl\u00aa\"\u001e\u0080o\u00de\u00bd5\u00ec\u00fc\u00e3\u0082w\u0004\u001a\u00df;\"\u0084I/\u00ad$\u00b0\u008b\\\u00c4\u00d6R$\u0089\u00b6\u0081ajI\u00bd'z\u00cd\u001e(\u00f4{\u00a9\u008dB\u00a3\u00ebN\u00a9\u00ed\u009e\u00a48\u00bav\u00bd\u0000\u0000m\u00dc\f\u00fe\u00f2\u0002\n/\u0005)\u00d6\f\u00c9\u00e7\u008e\u00c0H\u00f9\u00a8\u0013\u00b9\u00e5 \u001e{\u00b4\u00f6{\u00e9B\u00bf\u00af-\u00c9Uk\u00cd\u00ad\u009fH\u00c4\t\u00c5\u00c9#`S\u00c4\u00bda\u00be\u00001\u00ef\u0086(s\u00c4\u00d0\u00af\u0083\u008b\u0093\u001aR\u00f0\u0010\u00af\u00a69\u00e6z\u00e5\u00d8\u00d3\u00cc\u0085:cQ\u00fa\u00f6\u001dv\u008d\u00a4\u00ac!\u00eb`\u00e3\u00d4}\u00aa\u00f8i\u0090\u00cb\u00e1m\u00d6\u0003\t\bs\u0006\u00dbw\f}\u00fd\"\u0004\u00a0z\u00bb\u0099\u00cb\u0006\u00a7`G\u0001\u008a\u0082\u00ea\u00a1\u009a\u0004Y\u0013\n\u00bb\u00a8\u0082\b\u0089\u00f5cC(S\u0088q>\u0018\u00e8\u00da\u0001\u00c2\u00cf\u008a\u0095\u00ee\u001e!\u00a1O\u00e6\u0099)\u00ee?\u00fa\u009d\u00ebE\u0006\u0095\u00f7\u0088\u001f\u00b9\u00d0;\u0097'fu\u0018\u00b8\u00a6\u00fe\u00e7\u00c0H4\u00a3\u00f4#,\u0090 #\u00892MJZ`T\u00fc\u00b5\u00a1\u00b7\u00c0\u00b0\u00e4:v\u00ab\u00ad\u00ed\u00f3\u00cd&:Y\u00b7\u00cd\u00f8\u0095X\u00d4#F\u00f7y\u009a\u00b14\u00d7\u0007\u0095e7\u00b8\u00c7\u00b0\u009a\" \u00ef*W\u0019&\f=\u0004xDZ\u00ac\u008e?\u0000A\u001a\u00b1\u00075\u00f05>0f\u0000\u0082\u0088\u001f\u00c3\u0095\u009a8\u00c4\u00ad\u0006@I\u0001I>\u00a9\u00c5\u00fd'\u00fe\u00f5MaU\b]\u00e7-~g\u00ea\u00ccZ\u0001\u001c\u00aeuY\u00a1\u007f\u0085\u00c3\u0093\u00ca9v\u00c8\u00f2\u0099\u00ab\u00cb\u0010\u0016\u0012*v\u00e8\u00e6%\u00a4}K\u00e5\u0088\t\u0005T-\u00fc\u00e4\u00b7C:\u001e\u00ba\u0019c\u0014\u0086|\u00a4&&ho2\u0006\u00a35\u00e0\u0089\u00c9\u00df(\u0099\u0095x\f\u00eb\u00da\u0097\u00ff\u00c2\u0006M\u001c\u009e\u000f\u00f3\u00b7TI\u00c2e\u009egO\u0005C\u00cf\u00c3+V\u0007<]M[:\u000f\u00e6\u0014\u00cd\u00ceQf?\u00da]<\u008d\u0081\b\u00e7\u0019\"!\u00ae/\u00aa\u000f\u00e2Q\u00e9\u00adp\u009d\u00e9\u00977k[\u00d7\u00e6\u008bu\u00f4\u00c6[\u00feR\u0090\u0086\u00d84O\u00cd=\u0091\u00bc5\u008c\u00b5\u00b5i\u00c9`\u00d16;0\u00a5KN6\u00a9\"/\u00de\u00e2 \u00f1\u00c0\u00df\u00e1\u00c0\u001a\u00cd\u0004\u00f3\u00e1w\u0099\u00f4\u009b\u0092L\u0098c\u00bcA\u00ectT\u00b30?\u00cd\u00ceG\u00e0\u00a4\" \u00c5J\u00f3jy\u00e8\u00ddO\u00c2]\u00d6\u00c8Wd\u0093\u00e7c\u009b\t`\u00a0q\u00a7\u00aak\u00bfK35\u008c\u0084\u0091\u0088\u00f1\t\u0094\u00b1\u00dc\u00feP\u008bY8nd\u00f89\u00a25\u009c8C\u00fa6\u00ae6R\u00b8n\u00c7\u00e45\u0098-\u00cdS\u00a5\u00b0K\u00ca\u00077\u00ff\u00ad+\u00eaE\u0015\u001b\u0093\u0094\u00a0\u00bd\u008b\u00b3\u0017\u00d1\u00c0F\u00af\u00f3\u008a\u0010\\\u0001\u00aa\u00d5\u008f\u009a/i\u00e6~\u00f8B?!{b=\u00173\u00d5\u00a7`\u001c\u00d2\u00f1+\u00d5\u00dc\u00f4V\u008b\u00152\u0014\u0083\u0018\u00e6\u00ea\u00a7\u0010\u00b0\u00ac\u0095#\u00fe\u0005\u00ad\u00de\u00f5l\u00c6A\u0004\u00a1\u00a9\u008c\u009aX\u00d0`\u00e9\u00cc\u00c5\u00bac42\u0081\u00d8\u008d\u00e5\u001d\u00a2\u0006\u00b4\u0096 \u0019g\u00a5\u0085\u001c\u001c\u0083h`\u008fy\u00f9-\u00e0\u00f7\u009d\u00feVu)t\u00101\u0084\u00da*A\u00f0\u0088\u0017\u007f\u00da \u00b9\u00cc\u00a9\u00e1$\u00b0d\u00a5\u00d6\u001d\u00fc7\u00c3\u009e\b\u008a\u00d6!\u00bb\u00edBE?\u00c1FX>y\u00a0\u008e\u00eeY\u0010(t\u00cfqA\u00db\u00b58\u00f6iKIy\u0016\u00e5\u001d \u00a67Ar\u0094dn\u00f3\u00ec*\\\u008b\u00b0c\u000e\u00a8\u00c7\u00f3\u0082Y\u00a2\u00ee\u0018\u00d8\u00b8>\n\u00ea\u00a12\u00d6\u00a9\u0010\u00b7\u009b\u00c7\u0002H*\u00b1\u00d2\t\u008bs\u00deVW\u0099f\u00105 5\u009d}\u00f8h`\t\u00c9,\t\u00d6\u00c1\u00f9}\u0018{\u0088a(\u00b3\u0080\u00d9i<\r*\u00a4b\u00f7bqk\u00ae\u00e02\u00f6\u00b5\n\u00b4x\u00829\u0010F\u00df\u0097\u0003w\u00da\u0088\u00f4\u0005\u0083\u00a3i\u0003\u00dct&\u0081Vf\u000e\u00060\u00c9\u00b4\u00c4o>\u0087ZE\u00fd\u00ee\u00b9\u00a0\u009e\u00be\u00e7;\u00a9\u008e\u00faF\u0007\u00b0x\u00cd\u00a8H\u00d1\u0094\\\u00dd\u00fb\u00a1#h\u00e6\u00f88\u0084\u00e4\u0007\u0086\u00b8[\f\u00ae\u008c>\u00c9\u009cL6\u00fc\u00d1\u00a5\u00f0]B\u00fc\u00f6$\u00f6@\u00faVZ~\u009e\u00f6 \u0013Rv_|\u00e7M\u00e1\u00c4b\u0001\f\f\u00cf\u00ebj\u00fd9I\u00fe{8Q\u00be\u00a4\u0007\u00189\u0098#\u00af\u00e7|:$\u0089\u00d2X5b\u00ca\u00dev\u00a5v\u00d6\u0095\u00ebW\u00a4\n \u009f\u0012\u0096\u00c7\u0012T\u00c4F\u00a2D%\\\u00f9Q\u00e9\u00cd\u00c2\u00a6}K\u0099\u009b_q\u00ed\u009b#p\u00e0-\u00ec\u00dc\u0018|W<\u0098\u009e\u00ef<!\u009d\u00f1\u00d9\u00ce\u001f6\"\u00a3h7\u00f5\u00d5\u00d0\u001c\u0098- X\u00a2|\u0013\u00dc\u00c1\u0098\u0005\u00f8\u008d3\u0010\u009e\u00fcOx\u000e\u0099F\u0094\r\u0015t\u00bc\u00caRD9\u00be\u00ca\u00aa;".length();
                        var14_17 = 120;
                        var13_18 = -1;
lbl37:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var13_18;
                            RenderUtil08 = var15_15.substring(ReflectionUtil157, ReflectionUtil157 + var14_17);
                            ItemUtil10 = -1;
                            break block18;
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_13[var16_14++] = CrystalBind.b(var19_19).intern();
                            if ((var13_18 += var14_17) < var17_16) {
                                var14_17 = var15_15.charAt(var13_18);
                                ** continue;
                            }
                            var15_15 = "y\u00a7\u00ec\f\u00d57k\u00d7\u0015\u00ce\u0019~\u008as\u00fbI\u00bd\u00e6\u00ce\u00c6$%\u00e2'\u008e\u008a8\u00a8\u00e4\u0095QhX\u00d4)\u00a3\u0080\u00d9\n?\u0080\u009fv\u0091\u00eb\u00cc~\f\u007f\"\u00f3E\u00b5\u00022\u00a0D\u009e\u008c\u0098\u00a8W\u0016W\u00b0\u00c7\u00d3\u00e0\u00a0\u0001\u00dcQ\u009f\u00a0\u00fc\u00aa\u008aE\u0086\u00b9\u00e3i\u000fI\u00dcY\u00b5\u00d1\u00e5\u0096\u0006(Z\u0004\u001eL*\u00b5u\u00d9\u008bO\u00c2\u00f4\u00f7C\u00ad\u0093\u0093\u00fbwv#\u008c\u00a9\u00b4\u0017\u00f0\u0084\u00c6\u00dd;\u0007b\u00e8D\\p6\u00fbm\u001f6$8\u0099\u00d7\u0092\u008a)[\u0016\u00ad\u0007\u00c4\u001f\u00f0\u00fb:\u00b7\u00d0\u00abT\u00f7\u0017p\u00ade\u0011c\u0086\u00a0`\u00ab\u0090\u0098\u001fu~";
                            var17_16 = "y\u00a7\u00ec\f\u00d57k\u00d7\u0015\u00ce\u0019~\u008as\u00fbI\u00bd\u00e6\u00ce\u00c6$%\u00e2'\u008e\u008a8\u00a8\u00e4\u0095QhX\u00d4)\u00a3\u0080\u00d9\n?\u0080\u009fv\u0091\u00eb\u00cc~\f\u007f\"\u00f3E\u00b5\u00022\u00a0D\u009e\u008c\u0098\u00a8W\u0016W\u00b0\u00c7\u00d3\u00e0\u00a0\u0001\u00dcQ\u009f\u00a0\u00fc\u00aa\u008aE\u0086\u00b9\u00e3i\u000fI\u00dcY\u00b5\u00d1\u00e5\u0096\u0006(Z\u0004\u001eL*\u00b5u\u00d9\u008bO\u00c2\u00f4\u00f7C\u00ad\u0093\u0093\u00fbwv#\u008c\u00a9\u00b4\u0017\u00f0\u0084\u00c6\u00dd;\u0007b\u00e8D\\p6\u00fbm\u001f6$8\u0099\u00d7\u0092\u008a)[\u0016\u00ad\u0007\u00c4\u001f\u00f0\u00fb:\u00b7\u00d0\u00abT\u00f7\u0017p\u00ade\u0011c\u0086\u00a0`\u00ab\u0090\u0098\u001fu~".length();
                            var14_17 = 40;
                            var13_18 = -1;
lbl51:
                            // WatermarkWidget sources

                            while (true) {
                                v10 = ++var13_18;
                                RenderUtil08 = var15_15.substring(v10, v10 + var14_17);
                                ItemUtil10 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl56:
                        // 1 sources

                        while (true) {
                            var18_13[var16_14++] = CrystalBind.b(var19_19).intern();
                            if ((var13_18 += var14_17) < var17_16) {
                                var14_17 = var15_15.charAt(var13_18);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_19 = var11_11.doFinal(RenderUtil08.getBytes("ISO-8859-1"));
                    switch (ItemUtil10) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl68:
                        // 1 sources

                        ** continue;
                    }
                }
                CrystalBind.e = var18_13;
                CrystalBind.f = new String[28];
                CrystalBind.l = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v11 = SecretKeyFactory.getInstance("DES");
                v12 = new byte[8];
                v13 = v12;
                v12[0] = (byte)(var20 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v13 = v13;
                    v13[var1_21] = (byte)(var20 << var1_21 * 8 >>> 56);
                }
                var0_20.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[7];
                var3_23 = 0;
                var4_24 = "\u00ad\u001cQB\u00d7\u00a3\u0087\u008c;\u00cc\u00f5ae\u00b1\u0012\u00f7[Q#Z\u00f6\u00a5\u00e6e\u007f\r\u009e\u00c9\u00feT\u0017T\u00da\u00da\u00cf\u00c6c1\u00df\u009e";
                var5_25 = "\u00ad\u001cQB\u00d7\u00a3\u0087\u008c;\u00cc\u00f5ae\u00b1\u0012\u00f7[Q#Z\u00f6\u00a5\u00e6e\u007f\r\u009e\u00c9\u00feT\u0017T\u00da\u00da\u00cf\u00c6c1\u00df\u009e".length();
                var2_26 = 0;
                while (true) {
                    var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                    v14 = var6_22;
                    v15 = var3_23++;
                    v16 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                    v17 = -1;
                    break block20;
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_26 < var5_25) ** continue;
                    var4_24 = "g\u00ad\u00f7`\u00ba\u0005\u00a3\u0099fUG\u0002\u008d\u00a3\u00daO";
                    var5_25 = "g\u00ad\u00f7`\u00ba\u0005\u00a3\u0099fUG\u0002\u008d\u00a3\u00daO".length();
                    var2_26 = 0;
                    while (true) {
                        var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
                        v14 = var6_22;
                        v15 = var3_23++;
                        v16 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
                        v17 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl108:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_26 < var5_25) ** continue;
                    break block21;
                    break;
                }
            }
            var8_28 = v16;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            v18 = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[WatermarkWidget] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
            switch (v17) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl121:
                // 1 sources

                ** continue;
            }
        }
        CrystalBind.i = var6_22;
        CrystalBind.k = new Integer[7];
        var42_30 = new KProperty[5];
        8562397698963195424L ^ var20;
        4457868743473710271L ^ var20;
        var42_30[0] = Reflection.property1(new PropertyReference1Impl(CrystalBind.class, "crystalDelay", "getCrystalDelay()I", 0));
        3901366133571959330L ^ var20;
        7366177785795533969L ^ var20;
        var42_30[1] = Reflection.property1(new PropertyReference1Impl(CrystalBind.class, "crystalBind", "getCrystalBind()Lsu/catlean/Bind;", 0));
        7940395465081076639L ^ var20;
        6122964753013554388L ^ var20;
        var42_30[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(CrystalBind.class, "changePitch", "getChangePitch()Z", 0));
        448634664664957323L ^ var20;
        519562411542155893L ^ var20;
        var42_30[3] = Reflection.property1(new PropertyReference1Impl(CrystalBind.class, "crystalOptimizer", "getCrystalOptimizer()Z", 0));
        50579543451562056L ^ var20;
        4540313843047035096L ^ var20;
        var42_30[4] = Reflection.property1(new PropertyReference1Impl(CrystalBind.class, "switchBack", "getSwitchBack()Z", 0));
        CrystalBind.R = var42_30;
        CrystalBind.K = new CrystalBind((char)var30_8, var31_9);
        4523426428430526309L ^ var20;
        4799365889908643215L ^ var20;
        3111712818861979543L ^ var20;
        CrystalBind.W = SettingFactory.o(CrystalBind.K, "delay", 0, new IntRange(0, 250), var22Fixall, null, null, 24, null);
        2447608702602657249L ^ var20;
        155110510868270029L ^ var20;
        1501537080929948177L ^ var20;
        var35_31 = null;
        var36_32 = 12;
        var37_33 = null;
        var38_34 = null;
        var39_35 = new Bind(0, var27_5, (char)var28_6, false, (char)var29_7, false, 7, null);
        var40_36 = "crystal-bind";
        var41_37 = CrystalBind.K;
        CrystalBind.C = SettingFactory.b(var24_2, var41_37, var40_36, (char)var25_3, var39_35, var38_34, var37_33, var36_32, var35_31, (short)var26_4);
        5942817276042761950L ^ var20;
        9022547658559890961L ^ var20;
        CrystalBind.b = SettingFactory.R(CrystalBind.K, "change-pitch", false, null, null, 12, var33_10, null);
        530089946006544044L ^ var20;
        9022547658559890961L ^ var20;
        CrystalBind.m = SettingFactory.R(CrystalBind.K, "optimizer", false, null, null, 12, var33_10, null);
        4435844814192567610L ^ var20;
        9022547658559890961L ^ var20;
        CrystalBind.y = SettingFactory.R(CrystalBind.K, "switch-back", false, null, null, 12, var33_10, null);
        v19 = Vec3d.ZERO;
        7572017067165042525L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v19, "ZERO");
        CrystalBind.d = v19;
        CrystalBind.A = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5C57;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/CrystalBind", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            CrystalBind.f[n11] = CrystalBind.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = CrystalBind.a(n10, l10);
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
            throw new RuntimeException("su/catlean/CrystalBind" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x71F0;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])l.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    l.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/CrystalBind", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            CrystalBind.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = CrystalBind.b(n10, l10);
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
            throw new RuntimeException("su/catlean/CrystalBind" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CrystalBind.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CrystalBind.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

