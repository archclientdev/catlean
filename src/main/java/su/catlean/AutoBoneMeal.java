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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.Comparator06;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.InteractUtil;
import su.catlean.ReflectionUtil98;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn23;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.EnumHolder134;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AutoBoneMeal
extends ModuleBase {
    @NotNull
    public static final AutoBoneMeal u;
    static final KProperty[] k;
    @NotNull
    private static final LambdaFn41 n;
    @NotNull
    private static final LambdaFn29 e;
    @NotNull
    private static final LambdaFn36 V;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final BooleanSetting U;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final BooleanSetting B;
    @NotNull
    private static final BooleanSetting m;
    @NotNull
    private static final n W;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map l;

    private AutoBoneMeal(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x774DA828905AL;
        super(l11, (String)((Object)AutoBoneMeal.b("i", (int)32443, (long)(0x7759F60ED7E0A188L ^ l10))), CategoryRegistry.m(), null, 4, null);
    }

    private final EnumHolder134 f(short s10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x741B76C55F75L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (EnumHolder134)((Object)n.k((short)n12, this, k[0], (short)n13, n14));
    }

    private final void T(char c10, int n10, short s10, EnumHolder134 uw2) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x7FAB3012B000L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        n.P(this, n11, k[0], (short)n12, (Object)uw2, (short)n13);
    }

    private final int S(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x69F44E9EDE5CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)e.k((short)n10, this, k[1], (short)n11, n12)).intValue();
    }

    private final void N(long l10, int n10) {
        long l11 = (l10 = b ^ l10) ^ 0x75F1ECAD5337L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        e.P(this, n11, k[1], (short)n12, n10, (short)n13);
    }

    private final SettingGroup R(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1CD066507D71L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)V.k((short)n10, this, k[WatermarkWidget], (short)n11, n12);
    }

    private final boolean M(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x650AF5DC19C6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n10, this, k[3], (short)n11, n12);
    }

    private final void l(long l10, byte by2, boolean bl2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ b;
        long l12 = l11 ^ 0x7C09166473F9L;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        x.P(this, n10, k[3], (short)n11, bl2, (short)n12);
    }

    private final boolean Q(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ b;
        long l12 = l11 ^ 0x4A783A80BF37L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)U.k((short)n10, this, k[4], (short)n11, n12);
    }

    private final void A(boolean bl2, long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x11276EA7A8D1L;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 48);
        int n12 = (int)(l12 << 48 >>> 48);
        U.P(this, n10, k[4], (short)n11, bl2, (short)n12);
    }

    private final boolean C(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x27D26A7FB828L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)v.k((short)n10, this, k[5], (short)n11, n12);
    }

    private final void Y(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5D0501CA162AL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        v.P(this, n10, k[5], (short)n11, bl2, (short)n12);
    }

    private final boolean U(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3945F111229BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, k[AutoBoneMeal.c("y", (int)799, (long)(0x51A93B9D7B3206E3L ^ l10))], (short)n11, n12);
    }

    private final void i(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7A8686C2A5F8L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        T.P(this, n10, k[AutoBoneMeal.c("y", (int)799, (long)(0x51A972369FD8319AL ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean r(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x35B07A35775BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)B.k((short)n10, this, k[AutoBoneMeal.c("y", (int)13950, (long)(0xF77D9B9D4CE64DL ^ l10))], (short)n11, n12);
    }

    private final void W(long l10, boolean bl2) {
        long l11 = (l10 = b ^ l10) ^ 0x485B47BC1EF2L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        B.P(this, n10, k[AutoBoneMeal.c("y", (int)20856, (long)(0x5E327C0C1D40D8FAL ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean J(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x13DF3D373BA5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)m.k((short)n10, this, k[AutoBoneMeal.c("y", (int)24145, (long)(0x523CC87E28AEC299L ^ l10))], (short)n11, n12);
    }

    private final void f(long l10, boolean bl2) {
        long l11 = (l10 = b ^ l10) ^ 0x677099AA2D7BL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        m.P(this, n10, k[AutoBoneMeal.c("y", (int)24145, (long)(0x523CB6B91F0A645DL ^ l10))], (short)n11, bl2, (short)n12);
    }

    @Flow
    private final void A(PlayerUpdateEvent playerUpdateEvent) {
        block38: {
            Object object;
            Object object2;
            long l10;
            long l11;
            int n10;
            long l12;
            long l13;
            block37: {
                List list;
                block39: {
                    block36: {
                        boolean bl2;
                        block35: {
                            CallSite callSite;
                            int n11;
                            int n12;
                            int n13;
                            long l14;
                            block34: {
                                boolean bl3;
                                boolean bl4;
                                BlockPos blockPos;
                                boolean bl5;
                                Collection collection;
                                Iterable iterable;
                                boolean bl6;
                                block29: {
                                    long l15 = l13 = b ^ 0xB7C21FC6CA8L;
                                    l14 = l15 ^ 0x501799B79896L;
                                    l12 = l15 ^ 0x458E1A60AE32L;
                                    long l16 = l15 ^ 0x9D2E3A76F63L;
                                    int n14 = (int)(l16 >>> 48);
                                    int n15 = (int)(l16 << 16 >>> 32);
                                    int n16 = (int)(l16 << 48 >>> 48);
                                    long l17 = l15 ^ 0x1224782CA282L;
                                    long l18 = l15 ^ 0x69C931222AD6L;
                                    long l19 = l15 ^ 0x507842544029L;
                                    long l20 = l15 ^ 0x1E8489851F73L;
                                    long l21 = l20 >>> 8;
                                    int n17 = (int)(l20 << 56 >>> 56);
                                    long l22 = l15 ^ 0x776DB17B370BL;
                                    long l23 = l15 ^ 0x1CB404A23BD7L;
                                    n10 = (int)(l23 >>> 56);
                                    l11 = l23 << 8 >>> 8;
                                    long l24 = l15 ^ 0x4D977A0FC100L;
                                    n13 = (int)(l24 >>> 48);
                                    n12 = (int)(l24 << 16 >>> 32);
                                    n11 = (int)(l24 << 48 >>> 48);
                                    l10 = l15 ^ 0x246EE2CC7CAAL;
                                    callSite = ReflectionInterop.a("A", (long)2960627161748988000L, (long)l13);
                                    if (!W.z(this.S(l19), l22)) break block38;
                                    object2 = InteractUtil.j.e(l17);
                                    bl6 = false;
                                    iterable = object2;
                                    collection = new ArrayList();
                                    bl5 = false;
                                    for (Object t10 : iterable) {
                                        int n18;
                                        block33: {
                                            block31: {
                                                BlockState blockState;
                                                block32: {
                                                    block30: {
                                                        blockPos = (BlockPos)t10;
                                                        bl4 = false;
                                                        long cfr_ignoredFixall = 0x1124B45DFD20D80CL ^ l13;
                                                        Intrinsics.checkNotNullExpressionValue(Mc.i((char)n14, n15, (short)n16).getBlockState(blockPos), "getBlockState(...)");
                                                        try {
                                                            try {
                                                                try {
                                                                    bl3 = u.u(l21, (byte)n17).contains(blockState.getBlock());
                                                                    if (callSite == false) break block29;
                                                                    if (callSite == false) break block30;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2999355735735103841L, (long)l13);
                                                                }
                                                                if (!bl3) break block31;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2999355735735103841L, (long)l13);
                                                            }
                                                            double d10 = Mc.f(l18).getEyePos().distanceTo(blockPos.toCenterPos().add(0.0, 0.4375, 0.0)) - Mc.f(l18).getBlockInteractionRange();
                                                            n18 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2999355735735103841L, (long)l13);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (callSite == false) break block32;
                                                            if (n18 >= 0) break block31;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2999355735735103841L, (long)l13);
                                                        }
                                                        Block block = blockState.getBlock();
                                                        long cfr_ignored_2 = 0x32C2AFA98219888CL ^ l13;
                                                        Intrinsics.checkNotNull(block, "null cannot be cast AutoArmor non-null type net.minecraft.world.level.block.CropBlock");
                                                        n18 = ((CropBlock)block).getAge(blockState);
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2999355735735103841L, (long)l13);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (callSite == false) break block33;
                                                        Block block = blockState.getBlock();
                                                        long cfr_ignored_3 = 0x7B81C689669704C2L ^ l13;
                                                        Intrinsics.checkNotNull(block, "null cannot be cast AutoArmor non-null type net.minecraft.world.level.block.CropBlock");
                                                        if (n18 == ((CropBlock)block).getMaxAge()) break block31;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2999355735735103841L, (long)l13);
                                                    }
                                                    n18 = 1;
                                                    break block33;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2999355735735103841L, (long)l13);
                                                }
                                            }
                                            n18 = 0;
                                        }
                                        if (n18 == 0) continue;
                                        collection.add(t10);
                                        if (callSite != false) continue;
                                        break;
                                    }
                                    object2 = (List)collection;
                                    bl6 = false;
                                    iterable = object2;
                                    collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(object2, (int)AutoBoneMeal.c("y", (int)4545, (long)(0x19152CD30533ECAFL ^ l13))));
                                    bl3 = false;
                                }
                                bl5 = bl3;
                                for (Object t10 : iterable) {
                                    blockPos = (BlockPos)t10;
                                    Collection collectioPhaseWidget = collection;
                                    bl4 = false;
                                    try {
                                        collectioPhaseWidget.add(new BlockHitResult(blockPos.toCenterPos().add(0.0, 0.4375, 0.0), Direction.UP, blockPos, false));
                                        if (callSite != false) {
                                            if (callSite != false) continue;
                                            break;
                                        }
                                        break block34;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2999355735735103841L, (long)l13);
                                    }
                                }
                                object2 = (List)collection;
                                bl6 = false;
                            }
                            list = CollectionsKt.sortedWith(object2, new Comparator06());
                            object2 = ItemUtil.I.M(AutoBoneMeal::c, l14, this.f((short)n13, n12, n11));
                            try {
                                try {
                                    try {
                                        bl2 = list.isEmpty();
                                        if (callSite == false) break block35;
                                        if (bl2) break block36;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2999355735735103841L, (long)l13);
                                    }
                                    object = object2;
                                    if (callSite == false) break block37;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2999355735735103841L, (long)l13);
                                }
                                bl2 = ((SearchInvResult)object).y();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)2999355735735103841L, (long)l13);
                            }
                        }
                        if (bl2) break block39;
                    }
                    return;
                }
                object = CollectionsKt.first(list);
            }
            BlockHitResult blockHitResult = (BlockHitResult)object;
            Vec3d vec3d = blockHitResult.getPos();
            long cfr_ignored_4 = 0x24234CAC5EEF9B7BL ^ l13;
            Intrinsics.checkNotNullExpressionValue(vec3d, "getLocation(...)");
            Vec3d vec3d2 = vec3d;
            InputManager.Z.l(l12, new LambdaFn23(Rotation.g.Q((byte)n10, l11, vec3d2), l10, 0, () -> AutoBoneMeal.p((SearchInvResult)object2, blockHitResult), WatermarkWidget, null));
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final List u(long var1Fixall, byte var3_2) {
        block38: {
            block36: {
                block37: {
                    block34: {
                        block35: {
                            block32: {
                                block33: {
                                    block30: {
                                        block31: {
                                            block28: {
                                                block29: {
                                                    EnumHolder135 = var4_3 = (var1Fixall << 8 | (long)var3_2 << 56 >>> 56) ^ AutoBoneMeal.b;
                                                    var6_4 = EnumHolder135 ^ 89539780271284L;
                                                    var8_5 = EnumHolder135 ^ 43681195294423L;
                                                    var10_6 = EnumHolder135 ^ 21676790676826L;
                                                    Proxy = EnumHolder135 ^ 138664455141957L;
                                                    var12_7 = (int)(Proxy >>> 56);
                                                    var13_8 = Proxy << 8 >>> 8;
                                                    var15_9 = EnumHolder135 ^ 14433741367273L;
                                                    var17_10 = EnumHolder135 ^ 2014694257193L;
                                                    var20_11 = new ArrayList<E>();
                                                    var19_12 = ReflectionInterop.a("A", (long)8258335987436333093L, (long)var4_3);
                                                    try {
                                                        try {
                                                            ShaderManager = this.M(var6_4);
                                                            if (var19_12 != false) break block28;
                                                            if (!ShaderManager) break block29;
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw ReflectionInterop.a("A", (Object)Internal36, (long)8257587201317546598L, (long)var4_3);
                                                        }
                                                        ReflectionUtil156 = Blocks.WHEAT;
                                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)AutoBoneMeal.b("i", (int)13634, (long)(7329474519431549595L ^ var4_3)));
                                                        var20_11.add(ReflectionUtil156);
                                                    }
                                                    catch (NumberFormatException EnumHolder136) {
                                                        throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)8257587201317546598L, (long)var4_3);
                                                    }
                                                }
                                                ShaderManager = this.Q((byte)var12_7, var13_8);
                                            }
                                            try {
                                                try {
                                                    EnumHolder137 = var19_12;
                                                    if (var1Fixall >= 0L) {
                                                        if (EnumHolder137 != false) break block30;
                                                        if (!ShaderManager) break block31;
                                                    }
                                                    ** GOTO lbl55
                                                }
                                                catch (NumberFormatException ReflectionUtil157) {
                                                    throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)8257587201317546598L, (long)var4_3);
                                                }
                                                RenderUtil08 = Blocks.CARROTS;
                                                Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)AutoBoneMeal.b("i", (int)27777, (long)(4641300975469382493L ^ var4_3)));
                                                var20_11.add(RenderUtil08);
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)8257587201317546598L, (long)var4_3);
                                            }
                                        }
                                        ShaderManager = this.C(var10_6);
                                    }
                                    try {
                                        try {
                                            EnumHolder137 = var19_12;
lbl55:
                                            // WatermarkWidget sources

                                            if (var1Fixall > 0L) {
                                                if (EnumHolder137 != false) break block32;
                                                if (!ShaderManager) break block33;
                                            }
                                            ** GOTO lbl75
                                        }
                                        catch (NumberFormatException v10) {
                                            throw ReflectionInterop.a("A", (Object)v10, (long)8257587201317546598L, (long)var4_3);
                                        }
                                        v11 = Blocks.POTATOES;
                                        Intrinsics.checkNotNullExpressionValue(v11, (String)AutoBoneMeal.b("i", (int)4536, (long)(1570080586403100271L ^ var4_3)));
                                        var20_11.add(v11);
                                    }
                                    catch (NumberFormatException v12) {
                                        throw ReflectionInterop.a("A", (Object)v12, (long)8257587201317546598L, (long)var4_3);
                                    }
                                }
                                ShaderManager = this.r(var17_10);
                            }
                            try {
                                try {
                                    EnumHolder137 = var19_12;
lbl75:
                                    // WatermarkWidget sources

                                    if (var3_2 < 0) {
                                        if (EnumHolder137 != false) break block34;
                                        if (!ShaderManager) break block35;
                                    }
                                    ** GOTO lbl95
                                }
                                catch (NumberFormatException v13) {
                                    throw ReflectionInterop.a("A", (Object)v13, (long)8257587201317546598L, (long)var4_3);
                                }
                                v14 = Blocks.PUMPKIN_STEM;
                                Intrinsics.checkNotNullExpressionValue(v14, (String)AutoBoneMeal.b("i", (int)15852, (long)(5673154759597234750L ^ var4_3)));
                                var20_11.add(v14);
                            }
                            catch (NumberFormatException v15) {
                                throw ReflectionInterop.a("A", (Object)v15, (long)8257587201317546598L, (long)var4_3);
                            }
                        }
                        ShaderManager = this.U(var15_9);
                    }
                    try {
                        try {
                            EnumHolder137 = var19_12;
lbl95:
                            // WatermarkWidget sources

                            if (var1Fixall > 0L) {
                                if (EnumHolder137 != false) break block36;
                                if (!ShaderManager) break block37;
                            }
                            ** GOTO lbl115
                        }
                        catch (NumberFormatException v16) {
                            throw ReflectionInterop.a("A", (Object)v16, (long)8257587201317546598L, (long)var4_3);
                        }
                        v17 = Blocks.MELON_STEM;
                        Intrinsics.checkNotNullExpressionValue(v17, (String)AutoBoneMeal.b("i", (int)24221, (long)(8616774907320826202L ^ var4_3)));
                        var20_11.add(v17);
                    }
                    catch (NumberFormatException v18) {
                        throw ReflectionInterop.a("A", (Object)v18, (long)8257587201317546598L, (long)var4_3);
                    }
                }
                ShaderManager = this.J(var8_5);
            }
            try {
                try {
                    EnumHolder137 = var19_12;
lbl115:
                    // WatermarkWidget sources

                    if (EnumHolder137 != false || !ShaderManager) break block38;
                }
                catch (NumberFormatException v19) {
                    throw ReflectionInterop.a("A", (Object)v19, (long)8257587201317546598L, (long)var4_3);
                }
                v20 = Blocks.BEETROOTS;
                Intrinsics.checkNotNullExpressionValue(v20, (String)AutoBoneMeal.b("i", (int)7792, (long)(8222843822878439853L ^ var4_3)));
                ShaderManager = var20_11.add(v20);
            }
            catch (NumberFormatException v21) {
                throw ReflectionInterop.a("A", (Object)v21, (long)8257587201317546598L, (long)var4_3);
            }
        }
        return var20_11;
    }

    private static final boolean c(ItemStack itemStack) {
        long l10 = b ^ 0x403E9730FA32L;
        long cfr_ignored_0 = 0x142DAF4840D912EBL ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return Intrinsics.areEqual(itemStack.getItem(), Items.BONE_MEAL);
    }

    private static final Unit V(BlockHitResult blockHitResult) {
        long l10;
        long l11 = l10 = b ^ 0x19CAE00080D3L;
        long l12 = l11 ^ 0x15CB1476AB0DL;
        long l13 = l11 ^ 0x7B7FF0DEC6ADL;
        Mc.r(l12).interactBlock(Mc.f(l13), Hand.MAIN_HAND, blockHitResult);
        Mc.f(l13).swingHand(Hand.MAIN_HAND);
        return Unit.INSTANCE;
    }

    private static final Unit p(SearchInvResult s12, BlockHitResult blockHitResult) {
        long l10;
        long l11 = l10 = b ^ 0x671BDF2F207FL;
        long l12 = l11 ^ 0x48B594EE8C53L;
        int n10 = (int)(l12 >>> 32);
        int n11 = (int)(l12 << 32 >>> 56);
        int n12 = (int)(l12 << 40 >>> 40);
        long l13 = l11 ^ 0x21F084DC8DD7L;
        int n13 = (int)(l13 >>> 48);
        int n14 = (int)(l13 << 16 >>> 32);
        int n15 = (int)(l13 << 48 >>> 48);
        ItemUtil.I.X(s12.I(), n10, (byte)n11, n12, u.f((short)n13, n14, n15), () -> AutoBoneMeal.V(blockHitResult));
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoBoneMeal.b = KeyCombiner.a(2633394140573352803L, 6614319075421882861L, MethodHandles.lookup().lookupClass()).a(205877751312935L);
                        EnumHolder135 = var20 = AutoBoneMeal.b ^ 69405123827724L;
                        var22Fixall = EnumHolder135 ^ 75772118970910L;
                        var24_2 = EnumHolder135 ^ 131718454273821L;
                        var26_3 = EnumHolder135 ^ 89747887782699L;
                        Proxy = EnumHolder135 ^ 139536084299036L;
                        var28_4 = (int)(Proxy >>> 48);
                        var29_5 = (int)(Proxy << 16 >>> 32);
                        var30_6 = (int)(Proxy << 48 >>> 48);
                        var31_7 = EnumHolder135 ^ 18966183860128L;
                        var33_8 = EnumHolder135 ^ 109482861378776L;
                        var35_9 = EnumHolder135 ^ 33593689101098L;
                        AutoBoneMeal.f = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_11] = (byte)(var20 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_12 = new String[39];
                        var16_13 = 0;
                        var15_14 = "A\u00c7\u00ab\u00ca\u00fe\u009b\u00f3\u0083\u00a3H\u0011p\u008d\u00b8\u0015\u00ef \u008d\u00e7\u00dd\u00e8s9\u001c(\u0019\u009b\u0014\u0093F\u00af5a\u00af5\u0087\u00c4\u00de\u0004\f\u00a5z\u007f\rb9\u009eAl\u0018\u00aaV\u0004A\u00a1y,\u00af\u008aD\u00c6g\u00d1\u00e3{\u00b0\u00abBPvO\u007fV-(^\u00c9\u00d0\u00d6P\u00f5\u0012&\u0014b\u0019e\u00e8\u0086#\u00fe\u0007\u009dl\u0013K0\u00f7S\u00f9\u00ab\u009av\u00012\u000e\u00bf\u009c\u00f6\u00d74\u00ee\u0081K\f \u000fP(\u0016\u00dc\u00bdM\u0086\u00ae\u00b6\u00f0\u00f2\u001eJkW.\u00f0>A\u0012p'5.p\u00a2/U\u00a8\u0007\u007f \u00f8B\u0097P\u00ef\u00c4\u00c8\u00b1!L\u0085\u0092\u00d2v9'XR\u0080\u00f1g\u001e\u008a\u00f6\u00f8\u008cD\u009bT#BS\u0010\u0082\u00b2RX\u00dd\b\u008d\u00b7\b\u008eq|\u00f6\u001aK\u00e4\u0010\u00d0\u0012\u009f'!\u008cy\u00e4\u00e4\u00c9\u00ca5\u00ca\u00ba\u00be\u00c9 \"\u008e\u00ff\u00dc\u0006\u00d9\u007fg\tT\u00fe\u0017\u00ef\u00eb\u00e4\fF5\u0013\u008d\n\u00b00\u00e4\u00e5U\u00ae\u00f4\u00b5S\u00d7\u0007\u0010\u00a0W&\u008ci|\u00f5NY\u0099\u0004p\u00f5\u0098lH\u0010C\u00f6\u00b2w\u00fd6\u008bN\u001a\u0091\f\u00f1\u009e\u00f6\u0098\u0099\u0010\u00a9\u00a9.\u00f0\nD\u00ab\u0096`\u00a8\u00e4\u001e\u00feI\u0002\u00c4\u0010\u00d7\u0086\r~`\u0095\u00aa\u00cb\u00bfT\u00aa\u0006*\u00ba\u00e30\u0010[x\u0010\u00a0X\u00c4p\u00ea.ZF\u00bbC\u00d1g\u00ce \u00f7\u00f5,\u0019\u00bfV\u0016\u00b3a\u00bb3\u00dbI\u0010\u00bfQAB-p\nH\u0099\u00c8\u00f4u\u0094\u00ef\u00d6\u0092fk\u0010\u0096\u00bb\u000b#M\u00b1e\u00cb\u0002\u008a\u00a5Pac\u0011\u00e0\u0018\u0084\u00d2\u0089j\u00e3\u00b6\u00c9\r[\u00df\"\u00ab\u0085\u00e2\u00ab\u00f2ul8\u00dc\u00ce\u00fdz\u00a1\u0010\u0004t\u00893\u0019.AiX\u00a5\u00f4\u001a\u00e1L\u0092\u00e4\u0010\u00cb\u0001,\u00d8NE\u0002RQv\u00b2\u00adPB\u00dd\u0092\u0018q\u001e\u00a4\u00e0p\u00e8\u00ea\u0083\u00ed\fq\u00f1\u001c(hb\u00c3m\u001c\u00a8\u0093\u0089\u00aa\u00fc \u0004\u0084`\u00e6n\u00c1#\u00ad\u00d8\r_B*\u008dw\u00d4\u0082\u009c\r\u0002\u00a9`\u001b\u0011[\u00f6\u00ad\u008a6\u001a;y )WatermarkWidget\"\u00d4?\u00e7\u001c\u00c3`RE\u00e6\u00a0\u00a7A\u00b34s\u00fcy\"\u008e+I\u009a\u00c4@\u00b3\f\u001b\u00ae\u0082x\u00a2\u00e0/\u00c5\u0086\u0085/\u0088\u00aa:\u00b1\u009cI\u00b1f\u0089\u0001\u009d\u00e1\u00dfV&\u0002JS\u0086\u00cdp\f\u009eY%.\u00ef\u00eaq\u00a4\u00b7\u001a\u00a7B\u0018\u0086z\u0003 \u00e35;4;\u00c3f\u0084\u00cf\u0012\u00dd\u00de^r\u00112@\u00cd\u00f0u\u00fd\u00e9\u0011\u0088\u00b4\u0095\u0016\u00e5\u0081\u00c9\u0000z\u00e2b\u0019^\u0092%\u00ff\u00b7\u00b99Yc\u00d6=\u001e\u0004\u0092\u00ce\u0019\u008b\u0089\u00a9\u0013\u00c1\u001f\u00d0\u009fMV\u001b\u00d4R\u00e0\u00bd}\u00db\u00b6\u00a6\u00f7\u00adGW\u0080\u00eau\u00bb\u00f7)\u0003\u00ac\u00b2\u00f6\u00f3o\u00eb/\\\u00f45\u008d\u0012\u00d1\u00a3\u0095=\u00eb\u0005\u00f8\u00c3\u00fc\u00f4}C\u0088%\u00d1\u00ca-m\u00a9\u00f8\u00d61\u00b4\u00a0$es\u00c5\u0012q\u00e0\u00d7\u0016eSw\u0081\u00b1y\u00e3\u00ba\u0088.\u000f\u00e31\u008e\u00f3B\u00f9j\u00f5\u00e1P\u00b4\u0085L\"Xn\u0080\u00e6B\u0091x\u0091\u00d0p-\u00ee\u00bbr\u00c3_\u00ee\u0089I\u00d8n\u0013k\u00c1$\u00b1sM\u00a2\u0013\u00aa\u00a8\u00fd\u0012\u00b6u*\u0090\u00f09\u00adT\u00949?\u009bi\u0001\u00ae\u00ae\u001fy0k{\u009f\u00cb\u008d\u0092SJ\u008cE\u001fl\u00efO\u00cfX\u000fdH\u0099\u00a3MF\u00ee&\u00cb\u00c8\u00dekNP<f>ene\u008f\u00f9\u00f4h\u00e9\u00e2\u00d8/\u00e8#\u008d\u0010<\u009cw\u00de\u00e9\u0013\u00a1t\u00dd\u00f2\u00fb\u0089\u00b4)\u00a9m \u00aa#\u00e5\u00d7\u009a\u00046\u008b\\\u0082\u0080\f\u001c\u00e0x\u0094p\u001c\u00aa\u00ee\u0084\u00e9\u00ff\u00fd\u00ee\u00beP\u00f8W\u00ea\n\u00d4 \u0087\u00c2\u008c\u00b2\u00ec\u0086\u00a9=\u00d3k\u001a R\u009bI\u00dc\u0086SSsTg\u0089|\u00e1\u0005\u00dc\u0002p.\u00d0\u00c1 \u008e!\u00ac\u00d1u\\\u00d6]Y\u00dc\u0095\u0082,'\u00be(\u00b0]\u0096.\u0001\u0085B0\u00de\u00dd.\u001d\u00a8\u00a2B\u00e3\u0018kq\u0010\u00c9\u00a7\u0013\u00d7\u00f4\u0081\u00ef\u00ef\u008b\u00a0\u0086\u0090\t\u00cd\u008c\t\u0091T\u0080\u00cf\u000f0\u009a\u0094j\u00b2#\u008c\u00f3w\u00cf\u009b\u0092\u0006|W\u00ae\u00a8\u00f0\r\u00ed1Y/\u00e1k\n\u00aeb\u001d\u000b_\u00ed\u0095l\u00d8u\u00fc\u0005\u00d9>\u00a2n\u001d\u00a6\u008c\u0099aM$(\u00f8\u000b \u001d<\bd\u0099\u0088NY\u00d6\u00b7\u00c8e\n\u0007;\u00fb\u00f1!\u00abr}\u00e1\u00c4\u0081r\u00dea\u00a5\u00ef\u00a0\u00c0\u0019\u00fc\u0014\u00e5p\u00c4\u0010y\rc\u00ddr\u0007=P\r\u00dc7\u00bfo8|\u00e7\u0010n\u0017\u00eczI`\u0094`WatermarkWidget\u0088Tu\u008f\u00d3W\u00de\u0010\u00d4j\u00ec\u00f7@\u00b2\u009f\u00aem\f\u00e4\u00a9\u008c#\u0090\u00c6\u0010x}\u00c89U\u00bbp\u00dc,%X\u00ed\u00a2I\u009d\u00ed\u0010*\u00d9\u0018P\u00d0\u0004\u009f\u00bf\u0006\u00d2\u0005s\u0089\u00ba\u009b;";
                        var17_15 = "A\u00c7\u00ab\u00ca\u00fe\u009b\u00f3\u0083\u00a3H\u0011p\u008d\u00b8\u0015\u00ef \u008d\u00e7\u00dd\u00e8s9\u001c(\u0019\u009b\u0014\u0093F\u00af5a\u00af5\u0087\u00c4\u00de\u0004\f\u00a5z\u007f\rb9\u009eAl\u0018\u00aaV\u0004A\u00a1y,\u00af\u008aD\u00c6g\u00d1\u00e3{\u00b0\u00abBPvO\u007fV-(^\u00c9\u00d0\u00d6P\u00f5\u0012&\u0014b\u0019e\u00e8\u0086#\u00fe\u0007\u009dl\u0013K0\u00f7S\u00f9\u00ab\u009av\u00012\u000e\u00bf\u009c\u00f6\u00d74\u00ee\u0081K\f \u000fP(\u0016\u00dc\u00bdM\u0086\u00ae\u00b6\u00f0\u00f2\u001eJkW.\u00f0>A\u0012p'5.p\u00a2/U\u00a8\u0007\u007f \u00f8B\u0097P\u00ef\u00c4\u00c8\u00b1!L\u0085\u0092\u00d2v9'XR\u0080\u00f1g\u001e\u008a\u00f6\u00f8\u008cD\u009bT#BS\u0010\u0082\u00b2RX\u00dd\b\u008d\u00b7\b\u008eq|\u00f6\u001aK\u00e4\u0010\u00d0\u0012\u009f'!\u008cy\u00e4\u00e4\u00c9\u00ca5\u00ca\u00ba\u00be\u00c9 \"\u008e\u00ff\u00dc\u0006\u00d9\u007fg\tT\u00fe\u0017\u00ef\u00eb\u00e4\fF5\u0013\u008d\n\u00b00\u00e4\u00e5U\u00ae\u00f4\u00b5S\u00d7\u0007\u0010\u00a0W&\u008ci|\u00f5NY\u0099\u0004p\u00f5\u0098lH\u0010C\u00f6\u00b2w\u00fd6\u008bN\u001a\u0091\f\u00f1\u009e\u00f6\u0098\u0099\u0010\u00a9\u00a9.\u00f0\nD\u00ab\u0096`\u00a8\u00e4\u001e\u00feI\u0002\u00c4\u0010\u00d7\u0086\r~`\u0095\u00aa\u00cb\u00bfT\u00aa\u0006*\u00ba\u00e30\u0010[x\u0010\u00a0X\u00c4p\u00ea.ZF\u00bbC\u00d1g\u00ce \u00f7\u00f5,\u0019\u00bfV\u0016\u00b3a\u00bb3\u00dbI\u0010\u00bfQAB-p\nH\u0099\u00c8\u00f4u\u0094\u00ef\u00d6\u0092fk\u0010\u0096\u00bb\u000b#M\u00b1e\u00cb\u0002\u008a\u00a5Pac\u0011\u00e0\u0018\u0084\u00d2\u0089j\u00e3\u00b6\u00c9\r[\u00df\"\u00ab\u0085\u00e2\u00ab\u00f2ul8\u00dc\u00ce\u00fdz\u00a1\u0010\u0004t\u00893\u0019.AiX\u00a5\u00f4\u001a\u00e1L\u0092\u00e4\u0010\u00cb\u0001,\u00d8NE\u0002RQv\u00b2\u00adPB\u00dd\u0092\u0018q\u001e\u00a4\u00e0p\u00e8\u00ea\u0083\u00ed\fq\u00f1\u001c(hb\u00c3m\u001c\u00a8\u0093\u0089\u00aa\u00fc \u0004\u0084`\u00e6n\u00c1#\u00ad\u00d8\r_B*\u008dw\u00d4\u0082\u009c\r\u0002\u00a9`\u001b\u0011[\u00f6\u00ad\u008a6\u001a;y )WatermarkWidget\"\u00d4?\u00e7\u001c\u00c3`RE\u00e6\u00a0\u00a7A\u00b34s\u00fcy\"\u008e+I\u009a\u00c4@\u00b3\f\u001b\u00ae\u0082x\u00a2\u00e0/\u00c5\u0086\u0085/\u0088\u00aa:\u00b1\u009cI\u00b1f\u0089\u0001\u009d\u00e1\u00dfV&\u0002JS\u0086\u00cdp\f\u009eY%.\u00ef\u00eaq\u00a4\u00b7\u001a\u00a7B\u0018\u0086z\u0003 \u00e35;4;\u00c3f\u0084\u00cf\u0012\u00dd\u00de^r\u00112@\u00cd\u00f0u\u00fd\u00e9\u0011\u0088\u00b4\u0095\u0016\u00e5\u0081\u00c9\u0000z\u00e2b\u0019^\u0092%\u00ff\u00b7\u00b99Yc\u00d6=\u001e\u0004\u0092\u00ce\u0019\u008b\u0089\u00a9\u0013\u00c1\u001f\u00d0\u009fMV\u001b\u00d4R\u00e0\u00bd}\u00db\u00b6\u00a6\u00f7\u00adGW\u0080\u00eau\u00bb\u00f7)\u0003\u00ac\u00b2\u00f6\u00f3o\u00eb/\\\u00f45\u008d\u0012\u00d1\u00a3\u0095=\u00eb\u0005\u00f8\u00c3\u00fc\u00f4}C\u0088%\u00d1\u00ca-m\u00a9\u00f8\u00d61\u00b4\u00a0$es\u00c5\u0012q\u00e0\u00d7\u0016eSw\u0081\u00b1y\u00e3\u00ba\u0088.\u000f\u00e31\u008e\u00f3B\u00f9j\u00f5\u00e1P\u00b4\u0085L\"Xn\u0080\u00e6B\u0091x\u0091\u00d0p-\u00ee\u00bbr\u00c3_\u00ee\u0089I\u00d8n\u0013k\u00c1$\u00b1sM\u00a2\u0013\u00aa\u00a8\u00fd\u0012\u00b6u*\u0090\u00f09\u00adT\u00949?\u009bi\u0001\u00ae\u00ae\u001fy0k{\u009f\u00cb\u008d\u0092SJ\u008cE\u001fl\u00efO\u00cfX\u000fdH\u0099\u00a3MF\u00ee&\u00cb\u00c8\u00dekNP<f>ene\u008f\u00f9\u00f4h\u00e9\u00e2\u00d8/\u00e8#\u008d\u0010<\u009cw\u00de\u00e9\u0013\u00a1t\u00dd\u00f2\u00fb\u0089\u00b4)\u00a9m \u00aa#\u00e5\u00d7\u009a\u00046\u008b\\\u0082\u0080\f\u001c\u00e0x\u0094p\u001c\u00aa\u00ee\u0084\u00e9\u00ff\u00fd\u00ee\u00beP\u00f8W\u00ea\n\u00d4 \u0087\u00c2\u008c\u00b2\u00ec\u0086\u00a9=\u00d3k\u001a R\u009bI\u00dc\u0086SSsTg\u0089|\u00e1\u0005\u00dc\u0002p.\u00d0\u00c1 \u008e!\u00ac\u00d1u\\\u00d6]Y\u00dc\u0095\u0082,'\u00be(\u00b0]\u0096.\u0001\u0085B0\u00de\u00dd.\u001d\u00a8\u00a2B\u00e3\u0018kq\u0010\u00c9\u00a7\u0013\u00d7\u00f4\u0081\u00ef\u00ef\u008b\u00a0\u0086\u0090\t\u00cd\u008c\t\u0091T\u0080\u00cf\u000f0\u009a\u0094j\u00b2#\u008c\u00f3w\u00cf\u009b\u0092\u0006|W\u00ae\u00a8\u00f0\r\u00ed1Y/\u00e1k\n\u00aeb\u001d\u000b_\u00ed\u0095l\u00d8u\u00fc\u0005\u00d9>\u00a2n\u001d\u00a6\u008c\u0099aM$(\u00f8\u000b \u001d<\bd\u0099\u0088NY\u00d6\u00b7\u00c8e\n\u0007;\u00fb\u00f1!\u00abr}\u00e1\u00c4\u0081r\u00dea\u00a5\u00ef\u00a0\u00c0\u0019\u00fc\u0014\u00e5p\u00c4\u0010y\rc\u00ddr\u0007=P\r\u00dc7\u00bfo8|\u00e7\u0010n\u0017\u00eczI`\u0094`WatermarkWidget\u0088Tu\u008f\u00d3W\u00de\u0010\u00d4j\u00ec\u00f7@\u00b2\u009f\u00aem\f\u00e4\u00a9\u008c#\u0090\u00c6\u0010x}\u00c89U\u00bbp\u00dc,%X\u00ed\u00a2I\u009d\u00ed\u0010*\u00d9\u0018P\u00d0\u0004\u009f\u00bf\u0006\u00d2\u0005s\u0089\u00ba\u009b;".length();
                        var14_16 = 16;
                        var13_17 = -1;
lbl32:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_17;
                            EnumHolder137 = var15_14.substring(EnumHolder136, EnumHolder136 + var14_16);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl37:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = AutoBoneMeal.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            var15_14 = "\u0088\u00b5\u001ey9p\u00f3Y\u00d1\u00a9x:\u0002\u0015\u00d4{\u0011\u001e\"\u00b6\u0014\u00a6\u00aasF\u000b\u00bb~\u0003J[\u00de \u0000\u00b4\u0015\u00c5\u0088z7\u00e7#\u0019\u00d2\u00f7\u00bb\u00fc4\u00dc@\n\u00fa\u00ed\u009fP\u0098C\u0000=SG\u00cf[\u0098\u00b8";
                            var17_15 = "\u0088\u00b5\u001ey9p\u00f3Y\u00d1\u00a9x:\u0002\u0015\u00d4{\u0011\u001e\"\u00b6\u0014\u00a6\u00aasF\u000b\u00bb~\u0003J[\u00de \u0000\u00b4\u0015\u00c5\u0088z7\u00e7#\u0019\u00d2\u00f7\u00bb\u00fc4\u00dc@\n\u00fa\u00ed\u009fP\u0098C\u0000=SG\u00cf[\u0098\u00b8".length();
                            var14_16 = 32;
                            var13_17 = -1;
lbl46:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_17;
                                EnumHolder137 = var15_14.substring(RenderUtil08, RenderUtil08 + var14_16);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl51:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = AutoBoneMeal.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_18 = var11_10.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl63:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoBoneMeal.c = var18_12;
                AutoBoneMeal.d = new String[39];
                AutoBoneMeal.l = new HashMap<K, V>(13);
                var0_19 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_20 = 1; var1_20 < 8; ++var1_20) {
                    v11 = v11;
                    v11[var1_20] = (byte)(var20 << var1_20 * 8 >>> 56);
                }
                var0_19.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_21 = new long[11];
                var3_22 = 0;
                var4_23 = "\u00d4|\u00b1\u000b\u0095=\u00fbZ\u001f\u001c\u0084s\u00f5!'H\u00f7I\u0006.L|\u00c7\u00a5\u001d\u00ed<\u00df\u00bb**\u00c3\u00c7#\u00e7\u00ba\b\u00a8\u00ad\u000e\u00fc\u00fe\u0011\u00adS\u00b5\u00f9\u00bat\u00848\u00ea\u00ab\u008fZ\u00a5\u0007\u00c5\u0019\u0010\u0092\u0088\u00d1q\u00cb\u00eb1\u00ba\u00d4\u00e3\u00a7\u00a4";
                var5_24 = "\u00d4|\u00b1\u000b\u0095=\u00fbZ\u001f\u001c\u0084s\u00f5!'H\u00f7I\u0006.L|\u00c7\u00a5\u001d\u00ed<\u00df\u00bb**\u00c3\u00c7#\u00e7\u00ba\b\u00a8\u00ad\u000e\u00fc\u00fe\u0011\u00adS\u00b5\u00f9\u00bat\u00848\u00ea\u00ab\u008fZ\u00a5\u0007\u00c5\u0019\u0010\u0092\u0088\u00d1q\u00cb\u00eb1\u00ba\u00d4\u00e3\u00a7\u00a4".length();
                var2_25 = 0;
                while (true) {
                    var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
                    v12 = var6_21;
                    v13 = var3_22++;
                    v14 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl90:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_25 < var5_24) ** continue;
                    var4_23 = "\u00ae\u0002>\u0016\u000f=\u00da\u0001v\u00d8K;\u008bd\u00c6\u00e2";
                    var5_24 = "\u00ae\u0002>\u0016\u000f=\u00da\u0001v\u00d8K;\u008bd\u00c6\u00e2".length();
                    var2_25 = 0;
                    while (true) {
                        var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
                        v12 = var6_21;
                        v13 = var3_22++;
                        v14 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl103:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_25 < var5_24) ** continue;
                    break block21;
                    break;
                }
            }
            var8_27 = v14;
            var10_28 = var0_19.doFinal(new byte[]{(byte)(var8_27 >>> 56), (byte)(var8_27 >>> 48), (byte)(var8_27 >>> 40), (byte)(var8_27 >>> 32), (byte)(var8_27 >>> 24), (byte)(var8_27 >>> 16), (byte)(var8_27 >>> 8), (byte)var8_27});
            v16 = ((long)var10_28[0] & 255L) << 56 | ((long)var10_28[1] & 255L) << 48 | ((long)var10_28[WatermarkWidget] & 255L) << 40 | ((long)var10_28[3] & 255L) << 32 | ((long)var10_28[4] & 255L) << 24 | ((long)var10_28[5] & 255L) << 16 | ((long)var10_28[6] & 255L) << 8 | (long)var10_28[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl116:
                // 1 sources

                ** continue;
            }
        }
        AutoBoneMeal.g = var6_21;
        AutoBoneMeal.i = new Integer[11];
        var37_29 = new KProperty[AutoBoneMeal.c("y", (int)22626, (long)(6516573825107988899L ^ var20))];
        7371588687689526356L ^ var20;
        3266292480252780346L ^ var20;
        var37_29[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoBoneMeal.class, "switchMode", "getSwitchMode()Lsu/catlean/EnumHolder134;", 0));
        436523725863731336L ^ var20;
        var37_29[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoBoneMeal.class, "delay", (String)AutoBoneMeal.b("i", (int)26409, (long)(8810671933854822271L ^ var20)), 0));
        7287937765505395812L ^ var20;
        8759770222815020544L ^ var20;
        var37_29[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoBoneMeal.class, "group", "getGroup()Lsu/catlean/SettingGroup;", 0));
        6369372907799450295L ^ var20;
        2422732204393271031L ^ var20;
        var37_29[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoBoneMeal.class, "wheat", "getWheat()Z", 0));
        6814907846230874843L ^ var20;
        1585115520439823099L ^ var20;
        var37_29[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoBoneMeal.class, "carrot", "getCarrot()Z", 0));
        491417788255774842L ^ var20;
        1238734647278108361L ^ var20;
        var37_29[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoBoneMeal.class, "potato", "getPotato()Z", 0));
        870505565552863263L ^ var20;
        2410230988287530659L ^ var20;
        var37_29[AutoBoneMeal.c("y", (int)3360, (long)(1375143578205209833L ^ var20))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoBoneMeal.class, "melon", "getMelon()Z", 0));
        8113402002874842391L ^ var20;
        var37_29[AutoBoneMeal.c("y", (int)20856, (long)(6787523587431176375L ^ var20))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoBoneMeal.class, "pumpkin", (String)AutoBoneMeal.b("i", (int)6440, (long)(8349346112880464253L ^ var20)), 0));
        1356665684597172150L ^ var20;
        142025132115210621L ^ var20;
        var37_29[AutoBoneMeal.c("y", (int)13270, (long)(2420293544096528925L ^ var20))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoBoneMeal.class, "beetRoot", "getBeetRoot()Z", 0));
        AutoBoneMeal.k = var37_29;
        AutoBoneMeal.u = new AutoBoneMeal(var35_9);
        3782524415827923077L ^ var20;
        AutoBoneMeal.n = SettingFactory.M((ModuleApi)AutoBoneMeal.u, "switch", EnumHolder134.SILENT_FULL, null, null, (int)AutoBoneMeal.c("y", (int)22663, (long)(8714554025480393031L ^ var20)), null, var26_3);
        849381658067764325L ^ var20;
        AutoBoneMeal.e = SettingFactory.o(AutoBoneMeal.u, "delay", 0, new IntRange(0, (int)AutoBoneMeal.c("y", (int)13928, (long)(3170593944083660710L ^ var20))), var22Fixall, null, null, (int)AutoBoneMeal.c("y", (int)14062, (long)(5160897334234611490L ^ var20)), null);
        3107460183450492970L ^ var20;
        AutoBoneMeal.V = SettingFactory.G(AutoBoneMeal.u, "selection", EnumHolder108.BOOLS, null, var24_2, 4, null);
        4097270799806826584L ^ var20;
        AutoBoneMeal.x = SettingFactory.R(AutoBoneMeal.u, "wheat", true, AutoBoneMeal.u.R(var31_7), null, (int)AutoBoneMeal.c("y", (int)24145, (long)(5925827965726693273L ^ var20)), var33_8, null);
        8386164745838780188L ^ var20;
        AutoBoneMeal.U = SettingFactory.R(AutoBoneMeal.u, "carrot", true, AutoBoneMeal.u.R(var31_7), null, (int)AutoBoneMeal.c("y", (int)24145, (long)(5925827965726693273L ^ var20)), var33_8, null);
        564745388707726835L ^ var20;
        AutoBoneMeal.v = SettingFactory.R(AutoBoneMeal.u, "potato", true, AutoBoneMeal.u.R(var31_7), null, (int)AutoBoneMeal.c("y", (int)24145, (long)(5925827965726693273L ^ var20)), var33_8, null);
        1923867318244720072L ^ var20;
        AutoBoneMeal.T = SettingFactory.R(AutoBoneMeal.u, "melon", false, AutoBoneMeal.u.R(var31_7), null, (int)AutoBoneMeal.c("y", (int)24145, (long)(5925827965726693273L ^ var20)), var33_8, null);
        65034594654507756L ^ var20;
        AutoBoneMeal.B = SettingFactory.R(AutoBoneMeal.u, "pumpkin", false, AutoBoneMeal.u.R(var31_7), null, (int)AutoBoneMeal.c("y", (int)24145, (long)(5925827965726693273L ^ var20)), var33_8, null);
        3075371844101154280L ^ var20;
        AutoBoneMeal.m = SettingFactory.R(AutoBoneMeal.u, "beetroot", false, AutoBoneMeal.u.R(var31_7), null, (int)AutoBoneMeal.c("y", (int)24145, (long)(5925827965726693273L ^ var20)), var33_8, null);
        AutoBoneMeal.W = new ReflectionUtil98((char)var28_4, var29_5, (char)var30_6);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5408;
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
                throw new RuntimeException("su/catlean/AutoBoneMeal", exception);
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
            AutoBoneMeal.d[n11] = AutoBoneMeal.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoBoneMeal.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoBoneMeal" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x55B0;
        if (i[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/AutoBoneMeal", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoBoneMeal.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoBoneMeal.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoBoneMeal" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoBoneMeal.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoBoneMeal.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

