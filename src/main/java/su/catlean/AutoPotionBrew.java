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
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BrewingStandBlockEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.AirBlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.BrewingStandScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder45;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn25;
import su.catlean.Mc;
import su.catlean.EnumHolder117;
import su.catlean.EntityUtil28;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AutoPotionBrew
extends ModuleBase {
    @NotNull
    public static final AutoPotionBrew C;
    static final KProperty[] u;
    @NotNull
    private static final LambdaFn41 d;
    @NotNull
    private static final LambdaFn29 O;
    @NotNull
    private static final BooleanSetting N;
    @NotNull
    private static final LambdaFn41 W;
    @NotNull
    private static final BooleanSetting i;
    @NotNull
    private static final ReflectionUtil84 n;
    @NotNull
    private static final Map X;
    @Nullable
    private static BlockPos c;
    private static final long b;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;
    private static final long[] k;
    private static final Integer[] l;
    private static final Map m;

    private AutoPotionBrew(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x54F2134CB776L;
        long cfr_ignored_0 = 0x49804DB1CB09DC15L ^ l10;
        super(l11, "auto-potion-brew", CategoryRegistry.V(), null, 4, null);
    }

    private final EnumHolder45 W(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x63E5A6E2EAD4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder45)((Object)d.k((short)n10, this, u[0], (short)n11, n12));
    }

    private final int m(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5B56ED2EF2BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)O.k((short)n10, this, u[1], (short)n11, n12)).intValue();
    }

    private final boolean J(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x299B8F57C1ABL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)N.k((short)n10, this, u[WatermarkWidget], (short)n11, n12);
    }

    private final EnumHolder117 C(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1CDB96FE62D5L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder117)((Object)W.k((short)n10, this, u[3], (short)n11, n12));
    }

    private final boolean G(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x56BF27520934L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)i.k((short)n10, this, u[4], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void K(PlayerUpdateEvent var1Fixall) {
        block183: {
            block152: {
                block184: {
                    block179: {
                        block180: {
                            block181: {
                                block182: {
                                    block177: {
                                        block178: {
                                            block174: {
                                                block176: {
                                                    block175: {
                                                        block170: {
                                                            block171: {
                                                                block172: {
                                                                    block173: {
                                                                        block167: {
                                                                            block169: {
                                                                                block168: {
                                                                                    block165: {
                                                                                        block166: {
                                                                                            block163: {
                                                                                                block164: {
                                                                                                    block161: {
                                                                                                        block162: {
                                                                                                            block156: {
                                                                                                                block153: {
                                                                                                                    block154: {
                                                                                                                        block155: {
                                                                                                                            EnumHolder135 = var2_2 = AutoPotionBrew.b ^ 45479377334918L;
                                                                                                                            var4_3 = EnumHolder135 ^ 25257182590302L;
                                                                                                                            var6_4 = EnumHolder135 ^ 33095906848624L;
                                                                                                                            var8_5 = EnumHolder135 ^ 15118622975496L;
                                                                                                                            var10_6 = EnumHolder135 ^ 139821035185625L;
                                                                                                                            var12_7 = EnumHolder135 ^ 132256906963599L;
                                                                                                                            Proxy = EnumHolder135 ^ 46912434318394L;
                                                                                                                            var14_8 = (int)(Proxy >>> 32);
                                                                                                                            var15_9 = Proxy << 32 >>> 32;
                                                                                                                            var17_10 = EnumHolder135 ^ 55213352305136L;
                                                                                                                            var19_11 = EnumHolder135 ^ 36437524335127L;
                                                                                                                            var21_12 = EnumHolder135 ^ 137251267799917L;
                                                                                                                            var23_13 = EnumHolder135 ^ 117082571741876L;
                                                                                                                            ShaderManager = EnumHolder135 ^ 132753708742409L;
                                                                                                                            var25_14 = (int)(ShaderManager >>> 56);
                                                                                                                            var26_15 = ShaderManager << 8 >>> 8;
                                                                                                                            var28_16 = EnumHolder135 ^ 36864767845100L;
                                                                                                                            Internal36 = EnumHolder135 ^ 8128840427552L;
                                                                                                                            var30_17 = (int)(Internal36 >>> 56);
                                                                                                                            var31_18 = (int)(Internal36 << 8 >>> 32);
                                                                                                                            var32_19 = (int)(Internal36 << 40 >>> 40);
                                                                                                                            ReflectionUtil156 = EnumHolder135 ^ 67375447933386L;
                                                                                                                            var33_20 = (int)(ReflectionUtil156 >>> 32);
                                                                                                                            var34_21 = (int)(ReflectionUtil156 << 32 >>> 48);
                                                                                                                            var35_22 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                                                                            var36_23 = EnumHolder135 ^ 84748097915247L;
                                                                                                                            EnumHolder136 = EnumHolder135 ^ 117345092285772L;
                                                                                                                            var38_24 = (int)(EnumHolder136 >>> 48);
                                                                                                                            var39_25 = (int)(EnumHolder136 << 16 >>> 48);
                                                                                                                            var40_26 = (int)(EnumHolder136 << 32 >>> 32);
                                                                                                                            var41_27 = EnumHolder135 ^ 109076348163050L;
                                                                                                                            var44_28 = ReflectionInterop.a("A", (long)-1910565672090146659L, (long)var2_2);
                                                                                                                            try {
                                                                                                                                EnumHolder137 = Mc.f((long)var8_5).currentScreenHandler instanceof BrewingStandScreenHandler;
                                                                                                                                if (var44_28 == false) break block152;
                                                                                                                                if (EnumHolder137) {
                                                                                                                                }
                                                                                                                                ** GOTO lbl568
                                                                                                                            }
                                                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                            }
                                                                                                                            RenderUtil08 = Mc.f((long)var8_5).currentScreenHandler;
                                                                                                                            8822763662618519321L ^ var2_2;
                                                                                                                            Intrinsics.checkNotNull(RenderUtil08, "null cannot be cast AutoArmor non-null type net.minecraft.world.inventory.BrewingStandMenu");
                                                                                                                            var45_29 = (BrewingStandScreenHandler)RenderUtil08;
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            ItemUtil10 = this.h(var21_12);
                                                                                                                                            if (var44_28 == false) break block153;
                                                                                                                                            if (ItemUtil10 == 0) break block154;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v10) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v10, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                        v11 = this;
                                                                                                                                        v12 = Items.BLAZE_POWDER;
                                                                                                                                        v13 = v12;
                                                                                                                                        225606831523158602L ^ var2_2;
                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v12, "BLAZE_POWDER");
                                                                                                                                        if (var44_28 == false) ** GOTO lbl88
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v14) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v14, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                                    }
                                                                                                                                    if (v11.j(v13, var4_3) == -1) break block155;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v15) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v15, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                                }
                                                                                                                                v11 = this;
                                                                                                                                v16 = Items.BLAZE_POWDER;
                                                                                                                                v13 = v16;
                                                                                                                                1692407524471628915L ^ var2_2;
                                                                                                                                Intrinsics.checkNotNullExpressionValue(v16, "BLAZE_POWDER");
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v17) {
                                                                                                                                throw ReflectionInterop.a("A", (Object)v17, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                            }
lbl88:
                                                                                                                            // WatermarkWidget sources

                                                                                                                            v11.a(var10_6, v13, 4);
                                                                                                                        }
                                                                                                                        return;
                                                                                                                    }
                                                                                                                    ItemUtil10 = var46_30 = 0;
                                                                                                                }
                                                                                                                while (var46_30 < 3) {
                                                                                                                    block159: {
                                                                                                                        block158: {
                                                                                                                            block160: {
                                                                                                                                block157: {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            v18 = Intrinsics.areEqual(((Slot)Mc.f((long)var8_5).currentScreenHandler.slots.get(var46_30)).getStack().getItem(), Items.AIR);
                                                                                                                                            if (var44_28 == false) break block156;
                                                                                                                                            if (var44_28 == false) break block157;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v19) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v19, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                        if (v18 == 0) break block158;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v20) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v20, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                                    }
                                                                                                                                    v21 = Potions.WATER.value();
                                                                                                                                    Intrinsics.checkNotNullExpressionValue(v21, (String)AutoPotionBrew.b("y", (int)19795, (long)(4083935983121691257L ^ var2_2)));
                                                                                                                                    var43_32 = (Potion)v21;
                                                                                                                                    v22 = this.I(var33_20, var34_21, var43_32, var35_22);
                                                                                                                                }
                                                                                                                                var47_33 = v22;
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                if (var44_28 == false) break block159;
                                                                                                                                                if (!AutoPotionBrew.ReflectionUtil98.C(this.m(var6_4), var41_27)) break block158;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v23) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)v23, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                                            }
                                                                                                                                            v24 = var47_33;
                                                                                                                                            v25 = -1;
                                                                                                                                            if (var44_28 == false) break block160;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v26) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v26, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                                        }
                                                                                                                                        if (v24 == v25) break block158;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v27) {
                                                                                                                                        throw ReflectionInterop.a("A", (Object)v27, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                                    }
                                                                                                                                    EntityUtil17.G(var47_33, 0, var14_8, null, false, (int)AutoPotionBrew.c("f", (int)18693, (long)(5983091593480367852L ^ var2_2)), var15_9, null);
                                                                                                                                    EntityUtil17.G(var46_30, 0, var14_8, null, false, (int)AutoPotionBrew.c("f", (int)12904, (long)(7472211134355707266L ^ var2_2)), var15_9, null);
                                                                                                                                    v24 = var47_33;
                                                                                                                                    v25 = 0;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v28) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v28, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            EntityUtil17.G(v24, v25, var14_8, null, false, (int)AutoPotionBrew.c("f", (int)12904, (long)(7472211134355707266L ^ var2_2)), var15_9, null);
                                                                                                                            AutoPotionBrew.ReflectionUtil98.a();
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        ++var46_30;
                                                                                                                    }
                                                                                                                    if (var44_28 != false) continue;
                                                                                                                }
                                                                                                                v29 = Potions.WATER.value();
                                                                                                                Intrinsics.checkNotNullExpressionValue(v29, (String)AutoPotionBrew.b("y", (int)19795, (long)(4083935983121691257L ^ var2_2)));
                                                                                                                v18 = this.a(var19_11, (Potion)v29);
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (var44_28 == false) break block161;
                                                                                                                                    if (v18 == 0) break block162;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v30) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v30, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                                }
                                                                                                                                v31 = Items.NETHER_WART;
                                                                                                                                8691122499716358150L ^ var2_2;
                                                                                                                                Intrinsics.checkNotNullExpressionValue(v31, "NETHER_WART");
                                                                                                                                v18 = this.j(v31, var4_3);
                                                                                                                                if (var44_28 == false) break block161;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v32) {
                                                                                                                                throw ReflectionInterop.a("A", (Object)v32, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                            }
                                                                                                                            if (v18 == -1) break block162;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v33) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v33, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                        }
                                                                                                                        v18 = (int)Intrinsics.areEqual(((Slot)Mc.f((long)var8_5).currentScreenHandler.slots.get(3)).getStack().getItem(), Items.NETHER_WART);
                                                                                                                        if (var44_28 == false) break block161;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v34) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v34, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                    }
                                                                                                                    if (v18 != 0) break block162;
                                                                                                                }
                                                                                                                catch (NumberFormatException v35) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v35, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                }
                                                                                                                v36 = Items.NETHER_WART;
                                                                                                                3625328082634579294L ^ var2_2;
                                                                                                                Intrinsics.checkNotNullExpressionValue(v36, "NETHER_WART");
                                                                                                                this.a(var10_6, v36, 3);
                                                                                                                return;
                                                                                                            }
                                                                                                            catch (NumberFormatException v37) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v37, (long)-1882099352155529578L, (long)var2_2);
                                                                                                            }
                                                                                                        }
                                                                                                        v38 = Potions.AWKWARD.value();
                                                                                                        Intrinsics.checkNotNullExpressionValue(v38, (String)AutoPotionBrew.b("y", (int)19795, (long)(4083935983121691257L ^ var2_2)));
                                                                                                        v18 = (int)this.a(var19_11, (Potion)v38);
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            if (var44_28 == false) break block163;
                                                                                                                            if (v18 == 0) break block164;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v39) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v39, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                        }
                                                                                                                        v18 = this.j(this.W(var12_7).I(), var4_3);
                                                                                                                        if (var44_28 == false) break block163;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v40) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v40, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                    }
                                                                                                                    if (v18 == -1) break block164;
                                                                                                                }
                                                                                                                catch (NumberFormatException v41) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v41, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                }
                                                                                                                v18 = (int)Intrinsics.areEqual(((Slot)Mc.f((long)var8_5).currentScreenHandler.slots.get(3)).getStack().getItem(), this.W(var12_7).I());
                                                                                                                if (var44_28 == false) break block163;
                                                                                                            }
                                                                                                            catch (NumberFormatException v42) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v42, (long)-1882099352155529578L, (long)var2_2);
                                                                                                            }
                                                                                                            if (v18 == 0) {
                                                                                                            }
                                                                                                            break block164;
                                                                                                        }
                                                                                                        catch (NumberFormatException v43) {
                                                                                                            throw ReflectionInterop.a("A", (Object)v43, (long)-1882099352155529578L, (long)var2_2);
                                                                                                        }
                                                                                                        this.a(var10_6, this.W(var12_7).I(), 3);
                                                                                                        return;
                                                                                                    }
                                                                                                    catch (NumberFormatException v44) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v44, (long)-1882099352155529578L, (long)var2_2);
                                                                                                    }
                                                                                                }
                                                                                                v45 = Potions.NIGHT_VISION.value();
                                                                                                Intrinsics.checkNotNullExpressionValue(v45, (String)AutoPotionBrew.b("y", (int)19795, (long)(4083935983121691257L ^ var2_2)));
                                                                                                v18 = (int)this.a(var19_11, (Potion)v45);
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            if (var44_28 == false) break block165;
                                                                                                                            if (v18 == 0) break block166;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v46) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v46, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                        }
                                                                                                                        v18 = (int)Intrinsics.areEqual(this.W(var12_7).A(), Items.AIR);
                                                                                                                        if (var44_28 == false) break block165;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v47) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v47, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                    }
                                                                                                                    if (v18 != 0) break block166;
                                                                                                                }
                                                                                                                catch (NumberFormatException v48) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v48, (long)-1882099352155529578L, (long)var2_2);
                                                                                                                }
                                                                                                                v18 = this.j(this.W(var12_7).A(), var4_3);
                                                                                                                if (var44_28 == false) break block165;
                                                                                                            }
                                                                                                            catch (NumberFormatException v49) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v49, (long)-1882099352155529578L, (long)var2_2);
                                                                                                            }
                                                                                                            if (v18 == -1) break block166;
                                                                                                        }
                                                                                                        catch (NumberFormatException v50) {
                                                                                                            throw ReflectionInterop.a("A", (Object)v50, (long)-1882099352155529578L, (long)var2_2);
                                                                                                        }
                                                                                                        v18 = (int)Intrinsics.areEqual(((Slot)Mc.f((long)var8_5).currentScreenHandler.slots.get(3)).getStack().getItem(), this.W(var12_7).A());
                                                                                                        if (var44_28 == false) break block165;
                                                                                                    }
                                                                                                    catch (NumberFormatException v51) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v51, (long)-1882099352155529578L, (long)var2_2);
                                                                                                    }
                                                                                                    if (v18 == 0) {
                                                                                                    }
                                                                                                    break block166;
                                                                                                }
                                                                                                catch (NumberFormatException v52) {
                                                                                                    throw ReflectionInterop.a("A", (Object)v52, (long)-1882099352155529578L, (long)var2_2);
                                                                                                }
                                                                                                this.a(var10_6, this.W(var12_7).A(), 3);
                                                                                                return;
                                                                                            }
                                                                                            catch (NumberFormatException v53) {
                                                                                                throw ReflectionInterop.a("A", (Object)v53, (long)-1882099352155529578L, (long)var2_2);
                                                                                            }
                                                                                        }
                                                                                        v54 = Potions.STRENGTH.value();
                                                                                        Intrinsics.checkNotNullExpressionValue(v54, (String)AutoPotionBrew.b("y", (int)19795, (long)(4083935983121691257L ^ var2_2)));
                                                                                        v18 = (int)this.a(var19_11, (Potion)v54);
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (var44_28 == false) break block167;
                                                                                                                if (v18 != 0) break block168;
                                                                                                            }
                                                                                                            catch (NumberFormatException v55) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v55, (long)-1882099352155529578L, (long)var2_2);
                                                                                                            }
                                                                                                            v56 = Potions.SWIFTNESS.value();
                                                                                                            Intrinsics.checkNotNullExpressionValue(v56, (String)AutoPotionBrew.b("y", (int)19795, (long)(4083935983121691257L ^ var2_2)));
                                                                                                            v18 = (int)this.a(var19_11, (Potion)v56);
                                                                                                            if (var44_28 == false) break block167;
                                                                                                        }
                                                                                                        catch (NumberFormatException v57) {
                                                                                                            throw ReflectionInterop.a("A", (Object)v57, (long)-1882099352155529578L, (long)var2_2);
                                                                                                        }
                                                                                                        if (v18 != 0) break block168;
                                                                                                    }
                                                                                                    catch (NumberFormatException v58) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v58, (long)-1882099352155529578L, (long)var2_2);
                                                                                                    }
                                                                                                    v59 = Potions.SWIFTNESS.value();
                                                                                                    Intrinsics.checkNotNullExpressionValue(v59, (String)AutoPotionBrew.b("y", (int)19795, (long)(4083935983121691257L ^ var2_2)));
                                                                                                    v18 = (int)this.a(var19_11, (Potion)v59);
                                                                                                    if (var44_28 == false) break block167;
                                                                                                }
                                                                                                catch (NumberFormatException v60) {
                                                                                                    throw ReflectionInterop.a("A", (Object)v60, (long)-1882099352155529578L, (long)var2_2);
                                                                                                }
                                                                                                if (v18 != 0) break block168;
                                                                                            }
                                                                                            catch (NumberFormatException v61) {
                                                                                                throw ReflectionInterop.a("A", (Object)v61, (long)-1882099352155529578L, (long)var2_2);
                                                                                            }
                                                                                            v62 = Potions.INVISIBILITY.value();
                                                                                            Intrinsics.checkNotNullExpressionValue(v62, (String)AutoPotionBrew.b("y", (int)19795, (long)(4083935983121691257L ^ var2_2)));
                                                                                            v18 = (int)this.a(var19_11, (Potion)v62);
                                                                                            if (var44_28 == false) break block167;
                                                                                        }
                                                                                        catch (NumberFormatException v63) {
                                                                                            throw ReflectionInterop.a("A", (Object)v63, (long)-1882099352155529578L, (long)var2_2);
                                                                                        }
                                                                                        if (v18 == 0) break block169;
                                                                                    }
                                                                                    catch (NumberFormatException v64) {
                                                                                        throw ReflectionInterop.a("A", (Object)v64, (long)-1882099352155529578L, (long)var2_2);
                                                                                    }
                                                                                }
                                                                                v18 = 1;
                                                                                break block167;
                                                                            }
                                                                            v18 = 0;
                                                                        }
                                                                        var46_30 = v18;
                                                                        var47_33 = 1;
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                v65 = var46_30;
                                                                                                if (var44_28 == false) break block170;
                                                                                                if (v65 == 0) break block171;
                                                                                            }
                                                                                            catch (NumberFormatException v66) {
                                                                                                throw ReflectionInterop.a("A", (Object)v66, (long)-1882099352155529578L, (long)var2_2);
                                                                                            }
                                                                                            v65 = (int)Intrinsics.areEqual(((Slot)Mc.f((long)var8_5).currentScreenHandler.slots.get(3)).getStack().getItem(), this.W(var12_7).t());
                                                                                            if (var44_28 == false) break block170;
                                                                                        }
                                                                                        catch (NumberFormatException v67) {
                                                                                            throw ReflectionInterop.a("A", (Object)v67, (long)-1882099352155529578L, (long)var2_2);
                                                                                        }
                                                                                        if (v65 != 0) break block171;
                                                                                    }
                                                                                    catch (NumberFormatException v68) {
                                                                                        throw ReflectionInterop.a("A", (Object)v68, (long)-1882099352155529578L, (long)var2_2);
                                                                                    }
                                                                                    v69 = this.j(this.W(var12_7).t(), var4_3);
                                                                                    if (var44_28 == false) break block172;
                                                                                }
                                                                                catch (NumberFormatException v70) {
                                                                                    throw ReflectionInterop.a("A", (Object)v70, (long)-1882099352155529578L, (long)var2_2);
                                                                                }
                                                                                if (v69 != -1) {
                                                                                }
                                                                                break block173;
                                                                            }
                                                                            catch (NumberFormatException v71) {
                                                                                throw ReflectionInterop.a("A", (Object)v71, (long)-1882099352155529578L, (long)var2_2);
                                                                            }
                                                                            this.a(var10_6, this.W(var12_7).t(), 3);
                                                                            return;
                                                                        }
                                                                        catch (NumberFormatException v72) {
                                                                            throw ReflectionInterop.a("A", (Object)v72, (long)-1882099352155529578L, (long)var2_2);
                                                                        }
                                                                    }
                                                                    v69 = 0;
                                                                }
                                                                var47_33 = v69;
                                                            }
                                                            v73 = Potions.STRONG_STRENGTH.value();
                                                            Intrinsics.checkNotNullExpressionValue(v73, (String)AutoPotionBrew.b("y", (int)19795, (long)(4083935983121691257L ^ var2_2)));
                                                            v65 = (int)this.a(var19_11, (Potion)v73);
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (var44_28 == false) break block174;
                                                                                    if (v65 != 0) break block175;
                                                                                }
                                                                                catch (NumberFormatException v74) {
                                                                                    throw ReflectionInterop.a("A", (Object)v74, (long)-1882099352155529578L, (long)var2_2);
                                                                                }
                                                                                v75 = Potions.STRONG_SWIFTNESS.value();
                                                                                Intrinsics.checkNotNullExpressionValue(v75, (String)AutoPotionBrew.b("y", (int)19795, (long)(4083935983121691257L ^ var2_2)));
                                                                                v65 = (int)this.a(var19_11, (Potion)v75);
                                                                                if (var44_28 == false) break block174;
                                                                            }
                                                                            catch (NumberFormatException v76) {
                                                                                throw ReflectionInterop.a("A", (Object)v76, (long)-1882099352155529578L, (long)var2_2);
                                                                            }
                                                                            if (v65 != 0) break block175;
                                                                        }
                                                                        catch (NumberFormatException v77) {
                                                                            throw ReflectionInterop.a("A", (Object)v77, (long)-1882099352155529578L, (long)var2_2);
                                                                        }
                                                                        v78 = Potions.LONG_FIRE_RESISTANCE.value();
                                                                        Intrinsics.checkNotNullExpressionValue(v78, (String)AutoPotionBrew.b("y", (int)19795, (long)(4083935983121691257L ^ var2_2)));
                                                                        v65 = (int)this.a(var19_11, (Potion)v78);
                                                                        if (var44_28 == false) break block174;
                                                                    }
                                                                    catch (NumberFormatException v79) {
                                                                        throw ReflectionInterop.a("A", (Object)v79, (long)-1882099352155529578L, (long)var2_2);
                                                                    }
                                                                    if (v65 != 0) break block175;
                                                                }
                                                                catch (NumberFormatException v80) {
                                                                    throw ReflectionInterop.a("A", (Object)v80, (long)-1882099352155529578L, (long)var2_2);
                                                                }
                                                                v81 = Potions.LONG_INVISIBILITY.value();
                                                                Intrinsics.checkNotNullExpressionValue(v81, (String)AutoPotionBrew.b("y", (int)19795, (long)(4083935983121691257L ^ var2_2)));
                                                                v65 = (int)this.a(var19_11, (Potion)v81);
                                                                if (var44_28 == false) break block174;
                                                            }
                                                            catch (NumberFormatException v82) {
                                                                throw ReflectionInterop.a("A", (Object)v82, (long)-1882099352155529578L, (long)var2_2);
                                                            }
                                                            if (v65 == 0) break block176;
                                                        }
                                                        catch (NumberFormatException v83) {
                                                            throw ReflectionInterop.a("A", (Object)v83, (long)-1882099352155529578L, (long)var2_2);
                                                        }
                                                    }
                                                    v65 = 1;
                                                    break block174;
                                                }
                                                v65 = 0;
                                            }
                                            var48_35 = v65;
                                            try {
                                                try {
                                                    try {
                                                        v84 = var46_30;
                                                        if (var44_28 == false) break block177;
                                                        if (v84 == 0) break block178;
                                                    }
                                                    catch (NumberFormatException v85) {
                                                        throw ReflectionInterop.a("A", (Object)v85, (long)-1882099352155529578L, (long)var2_2);
                                                    }
                                                    v84 = var47_33;
                                                    if (var44_28 == false) break block177;
                                                }
                                                catch (NumberFormatException v86) {
                                                    throw ReflectionInterop.a("A", (Object)v86, (long)-1882099352155529578L, (long)var2_2);
                                                }
                                                if (v84 != 0) break block178;
                                            }
                                            catch (NumberFormatException v87) {
                                                throw ReflectionInterop.a("A", (Object)v87, (long)-1882099352155529578L, (long)var2_2);
                                            }
                                            var48_35 = 1;
                                        }
                                        v84 = var48_35;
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
                                                                            if (var44_28 == false) break block179;
                                                                            if (v84 == 0) break block180;
                                                                        }
                                                                        catch (NumberFormatException v88) {
                                                                            throw ReflectionInterop.a("A", (Object)v88, (long)-1882099352155529578L, (long)var2_2);
                                                                        }
                                                                        v89 = this;
                                                                        if (var44_28 == false) break block181;
                                                                    }
                                                                    catch (NumberFormatException v90) {
                                                                        throw ReflectionInterop.a("A", (Object)v90, (long)-1882099352155529578L, (long)var2_2);
                                                                    }
                                                                    if (!v89.J(var17_10)) break block182;
                                                                }
                                                                catch (NumberFormatException v91) {
                                                                    throw ReflectionInterop.a("A", (Object)v91, (long)-1882099352155529578L, (long)var2_2);
                                                                }
                                                                v89 = this;
                                                                if (var44_28 == false) break block181;
                                                            }
                                                            catch (NumberFormatException v92) {
                                                                throw ReflectionInterop.a("A", (Object)v92, (long)-1882099352155529578L, (long)var2_2);
                                                            }
                                                            v93 = Items.GUNPOWDER;
                                                            6223515585105029801L ^ var2_2;
                                                            Intrinsics.checkNotNullExpressionValue(v93, "GUNPOWDER");
                                                            if (v89.j(v93, var4_3) == -1) break block182;
                                                        }
                                                        catch (NumberFormatException v94) {
                                                            throw ReflectionInterop.a("A", (Object)v94, (long)-1882099352155529578L, (long)var2_2);
                                                        }
                                                        v89 = this;
                                                        if (var44_28 == false) break block181;
                                                    }
                                                    catch (NumberFormatException v95) {
                                                        throw ReflectionInterop.a("A", (Object)v95, (long)-1882099352155529578L, (long)var2_2);
                                                    }
                                                    if (v89.i(var23_13)) break block182;
                                                }
                                                catch (NumberFormatException v96) {
                                                    throw ReflectionInterop.a("A", (Object)v96, (long)-1882099352155529578L, (long)var2_2);
                                                }
                                                v84 = (int)Intrinsics.areEqual(((Slot)Mc.f((long)var8_5).currentScreenHandler.slots.get(3)).getStack().getItem(), Items.GUNPOWDER);
                                                if (var44_28 == false) break block179;
                                            }
                                            catch (NumberFormatException v97) {
                                                throw ReflectionInterop.a("A", (Object)v97, (long)-1882099352155529578L, (long)var2_2);
                                            }
                                            if (v84 != 0) break block180;
                                        }
                                        catch (NumberFormatException v98) {
                                            throw ReflectionInterop.a("A", (Object)v98, (long)-1882099352155529578L, (long)var2_2);
                                        }
                                        v99 = Items.GUNPOWDER;
                                        6049619708289171853L ^ var2_2;
                                        Intrinsics.checkNotNullExpressionValue(v99, "GUNPOWDER");
                                        this.a(var10_6, v99, 3);
                                        return;
                                    }
                                    catch (NumberFormatException v100) {
                                        throw ReflectionInterop.a("A", (Object)v100, (long)-1882099352155529578L, (long)var2_2);
                                    }
                                }
                                v89 = this;
                            }
                            v89.H((byte)var30_17, var31_18, var32_19);
                            return;
                        }
                        v84 = var45_29.getBrewTime();
                    }
                    try {
                        try {
                            try {
                                if (v84 <= 0) break block183;
                                v101 /* !! */  = AutoPotionBrew.c;
                                if (var44_28 == false) break block184;
                            }
                            catch (NumberFormatException v102) {
                                throw ReflectionInterop.a("A", (Object)v102, (long)-1882099352155529578L, (long)var2_2);
                            }
                            if (v101 /* !! */  == null) break block183;
                        }
                        catch (NumberFormatException v103) {
                            throw ReflectionInterop.a("A", (Object)v103, (long)-1882099352155529578L, (long)var2_2);
                        }
                        Mc.f(var8_5).closeHandledScreen();
                        v104 = AutoPotionBrew.c;
                        Intrinsics.checkNotNull(v104);
                        v101 /* !! */  = AutoPotionBrew.X.put(v104, Mc.f((long)var8_5).age + var45_29.getBrewTime());
                    }
                    catch (NumberFormatException v105) {
                        throw ReflectionInterop.a("A", (Object)v105, (long)-1882099352155529578L, (long)var2_2);
                    }
                }
                try {
                    if (var44_28 != false) break block183;
lbl568:
                    // WatermarkWidget sources

                    EnumHolder137 = this.G(var36_23);
                }
                catch (NumberFormatException v106) {
                    throw ReflectionInterop.a("A", (Object)v106, (long)-1882099352155529578L, (long)var2_2);
                }
            }
            if (EnumHolder137) {
                var45_29 = EntityUtil28.o.G().iterator();
                block145: while (true) {
                    v107 = var45_29.hasNext();
                    while (v107 != 0) {
                        block188: {
                            block187: {
                                block186: {
                                    block185: {
                                        var46_31 = (BlockEntity)var45_29.next();
                                        try {
                                            v108 = var46_31 instanceof BrewingStandBlockEntity;
                                            if (var44_28 == false) break block185;
                                            if (v108 == 0) continue block145;
                                        }
                                        catch (NumberFormatException v109) {
                                            throw ReflectionInterop.a("A", (Object)v109, (long)-1882099352155529578L, (long)var2_2);
                                        }
                                        try {
                                            v110 /* !! */  = Mc.f(var8_5);
                                            if (var44_28 == false) break block186;
                                            cfr_temp_0 = v110 /* !! */ .squaredDistanceTo(((BrewingStandBlockEntity)var46_31).getPos().toCenterPos()) - Mc.f(var8_5).getBlockInteractionRange() * Mc.f(var8_5).getBlockInteractionRange();
                                            v108 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                        }
                                        catch (NumberFormatException v111) {
                                            throw ReflectionInterop.a("A", (Object)v111, (long)-1882099352155529578L, (long)var2_2);
                                        }
                                    }
                                    if (v108 > 0) continue block145;
                                    v110 /* !! */  = AutoPotionBrew.X.get(((BrewingStandBlockEntity)var46_31).getPos());
                                }
                                try {
                                    try {
                                        if (v110 /* !! */  == null) break block187;
                                        v112 = Mc.f((long)var8_5).age;
                                        v113 = AutoPotionBrew.X.get(((BrewingStandBlockEntity)var46_31).getPos());
                                        Intrinsics.checkNotNull(v113);
                                        v107 = v112 - ((Number)v113).intValue();
                                        if (var44_28 == false) break block188;
                                    }
                                    catch (NumberFormatException v114) {
                                        throw ReflectionInterop.a("A", (Object)v114, (long)-1882099352155529578L, (long)var2_2);
                                    }
                                    if (v107 <= 0) continue block145;
                                }
                                catch (NumberFormatException v115) {
                                    throw ReflectionInterop.a("A", (Object)v115, (long)-1882099352155529578L, (long)var2_2);
                                }
                            }
                            v107 = Mc.f((long)var8_5).age % AutoPotionBrew.c("f", (int)24794, (long)(4643526821966628665L ^ var2_2));
                        }
                        if (var44_28 == false) continue;
                        if (v107 != 0) continue block145;
                        var47_34 = new BlockHitResult(new Vec3d((double)((BrewingStandBlockEntity)var46_31).getPos().getX() + (double)0.5f, (double)((BrewingStandBlockEntity)var46_31).getPos().getY() + 0.125, (double)((BrewingStandBlockEntity)var46_31).getPos().getZ() + (double)0.5f), Direction.UP, ((BrewingStandBlockEntity)var46_31).getPos(), false);
                        221414038967671751L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(var47_34.getPos(), "getLocation(...)");
                        InputManager.Z.l(var28_16, new LambdaFn25((char)var38_24, Rotation.g.Q((byte)var25_14, var26_15, (Vec3d)var43_32), 0, (char)var39_25, var40_26, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v(net.minecraft.util.hit.BlockHitResult net.minecraft.block.entity.BlockEntity ), ()Lkotlin/Unit;)((BlockHitResult)var47_34, (BlockEntity)var46_31), WatermarkWidget, null));
                        if (var44_28 == false) break block145;
                        continue block145;
                    }
                    break;
                }
            }
        }
    }

    /*
     * Exception decompiling
     */
    private final void H(byte var1Fixall, int var2_2, int var3_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
    private final boolean i(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    private final boolean a(long l10, Potion potion) {
        long l11 = (l10 = b ^ l10) ^ 0x79A7C116BA9BL;
        int n10 = 0;
        CallSite callSite = ReflectionInterop.a("A", (long)-5048752047962016754L, (long)l10);
        while (n10 < 3) {
            CallSite callSite2;
            block12: {
                block13: {
                    block14: {
                        boolean bl2;
                        block11: {
                            block10: {
                                PotionContentsComponent potionContentsComponent;
                                PotionContentsComponent potionContentsComponent2;
                                block9: {
                                    ItemStack itemStack;
                                    Intrinsics.checkNotNullExpressionValue(((Slot)Mc.f((long)l11).currentScreenHandler.slots.get(n10)).getStack(), (String)((Object)AutoPotionBrew.b("y", (int)5506, (long)(0x1850F4B17FFAF623L ^ l10))));
                                    potionContentsComponent2 = (PotionContentsComponent)itemStack.get(DataComponentTypes.POTION_CONTENTS);
                                    try {
                                        potionContentsComponent = potionContentsComponent2;
                                        if (l10 < 0L || callSite == false) break block9;
                                        if (potionContentsComponent == null) break block10;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5083995550043962875L, (long)l10);
                                    }
                                    potionContentsComponent = potionContentsComponent2;
                                }
                                try {
                                    bl2 = potionContentsComponent.potion().isPresent();
                                    if (callSite == false) break block11;
                                    if (!bl2) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5083995550043962875L, (long)l10);
                                }
                                Object object = ((RegistryEntry)potionContentsComponent2.potion().get()).value();
                                Intrinsics.checkNotNullExpressionValue(object, (String)((Object)AutoPotionBrew.b("y", (int)19795, (long)(0x38AD7A4442572EEAL ^ l10))));
                                Potion potioPhaseWidget = (Potion)object;
                                try {
                                    try {
                                        callSite2 = callSite;
                                        if (l10 < 0L) break block12;
                                        if (callSite2 == false) break block13;
                                        if (Intrinsics.areEqual(potioPhaseWidget, potion)) break block14;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5083995550043962875L, (long)l10);
                                    }
                                    return false;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5083995550043962875L, (long)l10);
                                }
                            }
                            bl2 = false;
                        }
                        return bl2;
                    }
                    ++n10;
                }
                callSite2 = callSite;
            }
            if (callSite2 != false) continue;
        }
        return true;
    }

    private final int I(int n10, int n11, Potion potion, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x65C315037146L;
        int n13 = 5;
        CallSite callSite = ReflectionInterop.a("A", (long)8220803925841711285L, (long)l10);
        while (n13 < AutoPotionBrew.c("f", (int)8094, (long)(0x4AAE4A0F4283AF3BL ^ l10))) {
            CallSite callSite2;
            block16: {
                block13: {
                    block14: {
                        Object object;
                        block15: {
                            ItemStack itemStack;
                            Intrinsics.checkNotNullExpressionValue(((Slot)Mc.f((long)l11).currentScreenHandler.slots.get(n13)).getStack(), (String)((Object)AutoPotionBrew.b("y", (int)26152, (long)(0x62880B818CC4CE5DL ^ l10))));
                            PotionContentsComponent potionContentsComponent = (PotionContentsComponent)itemStack.get(DataComponentTypes.POTION_CONTENTS);
                            try {
                                try {
                                    try {
                                        try {
                                            if (callSite != false) break block13;
                                            if (potionContentsComponent == null) break block14;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8263850914237073880L, (long)l10);
                                        }
                                        object = potionContentsComponent.potion();
                                        if (callSite != false) break block15;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8263850914237073880L, (long)l10);
                                    }
                                    if (!((Optional)object).isPresent()) break block14;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8263850914237073880L, (long)l10);
                                }
                                Object object2 = ((RegistryEntry)potionContentsComponent.potion().get()).value();
                                object = object2;
                                Intrinsics.checkNotNullExpressionValue(object2, (String)((Object)AutoPotionBrew.b("y", (int)3387, (long)(0x56C8A1F1E40AA552L ^ l10))));
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8263850914237073880L, (long)l10);
                            }
                        }
                        Potion potioPhaseWidget = (Potion)object;
                        try {
                            try {
                                callSite2 = callSite;
                                if (n12 < 0) break block16;
                                if (callSite2 != false) break block13;
                                if (!Intrinsics.areEqual(potioPhaseWidget, potion)) break block14;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8263850914237073880L, (long)l10);
                            }
                            return n13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)8263850914237073880L, (long)l10);
                        }
                    }
                    ++n13;
                }
                callSite2 = callSite;
            }
            if (callSite2 == false) continue;
        }
        return -1;
    }

    private final void a(long l10, Item item, int n10) {
        block9: {
            Object object;
            int n11;
            int n12;
            long l11;
            block10: {
                int n13;
                block11: {
                    int n14;
                    CallSite callSite;
                    block8: {
                        long l12 = l10 = b ^ l10;
                        long l13 = l12 ^ 0x347732669C2DL;
                        long l14 = l12 ^ 0x3C962AC68603L;
                        long l15 = l12 ^ 0xC429585F67L;
                        n13 = (int)(l15 >>> 32);
                        l11 = l15 << 32 >>> 32;
                        long l16 = l12 ^ 0x495ADF5FA0B7L;
                        callSite = ReflectionInterop.a("A", (long)1594666563366099904L, (long)l10);
                        try {
                            try {
                                n14 = ReflectionUtil98.C(this.m(l13), l16);
                                if (callSite == false) break block8;
                                if (n14 == 0) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1638284363733216715L, (long)l10);
                            }
                            n14 = this.j(item, l14);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1638284363733216715L, (long)l10);
                        }
                    }
                    int n15 = n14;
                    try {
                        try {
                            n12 = n15;
                            n11 = -1;
                            object = callSite;
                            if (l10 <= 0L) break block10;
                            if (object == false) break block11;
                            if (n12 == n11) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1638284363733216715L, (long)l10);
                        }
                        EntityUtil17.G(n15, 0, n13, null, false, (int)AutoPotionBrew.c("f", (int)12904, (long)(0x67B28A01625E66DFL ^ l10)), l11, null);
                        EntityUtil17.G(n10, 1, n13, null, false, (int)AutoPotionBrew.c("f", (int)31851, (long)(0x86C877F3E15A8DEL ^ l10)), l11, null);
                        n12 = n15;
                        n11 = 0;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1638284363733216715L, (long)l10);
                    }
                }
                object = n13;
            }
            EntityUtil17.G(n12, n11, (int)object, null, false, (int)AutoPotionBrew.c("f", (int)12904, (long)(0x67B28A01625E66DFL ^ l10)), l11, null);
            ReflectionUtil98.a();
        }
    }

    private final boolean h(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x245049A89BE1L;
        return ((Slot)Mc.f((long)l11).currentScreenHandler.slots.get(4)).getStack().getItem() instanceof AirBlockItem;
    }

    /*
     * Exception decompiling
     */
    private final int j(Item var1Fixall, long var2_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    private static final Unit v(BlockHitResult blockHitResult, BlockEntity blockEntity) {
        long l10;
        long l11 = l10 = b ^ 0x4C27015CCCB4L;
        long l12 = l11 ^ 0x60F0FF3359AL;
        long l13 = l11 ^ 0x68BBEB5B583AL;
        Mc.r(l12).interactBlock(Mc.f(l13), Hand.MAIN_HAND, blockHitResult);
        c = ((BrewingStandBlockEntity)blockEntity).getPos();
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
                        AutoPotionBrew.b = KeyCombiner.a(-7363723881037015170L, 835311527520165229L, MethodHandles.lookup().lookupClass()).a(206376256755792L);
                        EnumHolder135 = var20 = AutoPotionBrew.b ^ 112178243901106L;
                        var22Fixall = EnumHolder135 ^ 100995137056336L;
                        var24_2 = EnumHolder135 ^ 86384132024165L;
                        var26_3 = EnumHolder135 ^ 137035871887510L;
                        Proxy = EnumHolder135 ^ 110136704285368L;
                        var28_4 = (int)(Proxy >>> 32);
                        var29_5 = (int)(Proxy << 32 >>> 32);
                        AutoPotionBrew.g = new HashMap<K, V>(13);
                        var11_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_7 = 1; var12_7 < 8; ++var12_7) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_7] = (byte)(var20 << var12_7 * 8 >>> 56);
                        }
                        var11_6.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_8 = new String[28];
                        var16_9 = 0;
                        var15_10 = "\u00a3\u00b3\u00ac\u00f0V\u0081\u00db\u0003j\n\u00aa\u00b4V\f*YHEX\u00b3\u00faD\u0019\u00d1u\u000e\u0082(\u0093\u00c4\u0080\u00c4\u0018\f\u00eb\u00b1c(o\u0003\u00e5\u0087\u00cb\u0014{\u009a\u0004 :\u00f5d\u0095\u001e/\u008d\u00f0\u00e9\u0018\u0089\u00a6\u00ec\u00b1\u00a2\u009c\u001e\u001ed^`\\%\u009c\u00c2\u000bA\n\u00f0d\u0093W r \u009d|\u00d4qzr\u00e8\u000bB\u00ecN\u00b52y\u00aa+\u00db\u001b_\u001a\u00bfr\u00f7'Xa\u000fO\u00b8;=\u00b2\u0010\u001c3\u00e9\u0080o\u00a3p\u0004r\u0013\u00bd![{\u00f3\u008c \u00d0b\u0092=<\u00e7|\u00d0\u00ff\u0091\u00ed\u0017$s\u001f/\u00f0tW\u001f\b\u00f7\u00da\u0093\u0099\u00b92=\u00ff \u00dae\u0088\u00ac\u0084\u00c0\u009a\u00dd|\u009a\u0006\u0088R\u00eb\u0011{\u0099}\u00af,\u0015\u00e5\u00cc\u00e5\u00a4R\u00a8\u00c0^`\u00e5[\u0017\u00a6\u00fa\u0011m\u00cc\u0089\u000e+\u00fd:\u00c2\u0098&\u0019\u00d0>\u00a5\u009c\u00e3\u00da\u00924\u00cdwi\u00a8\u00bb\u00c3n^\u00e2\u00c6\u00c9%\u000f\u00e3\u009f\u00be\u00f2Hu\u00bc=\u0017\u0001\u0005K#\u00d6I\u00b1Y\u00d3\u00b3\u0086A\u0080\u00cc\u0085w\u00e1\u00bd\u00af\u0013>\u00b9\u00ee\u00c62\"\u00ec\u00e87\u00fc\u0083\u00da\u00b5\u00d5\u0019\u00adx\u0098\u00be\\Iy\u00cc\u00ee\u008c?o7Z\u00da\u00c8\u00c6\u0088qV5\f]\u008bP\r:(\u00c1\b\u00ea\\\u00b5\u00ba\u00db\u001bss\u00ac_\u008c\u0088\u00a0\u00bb\u00d3\u00da\u0004\u0006ah\u00d3\u00ceW%M\u00abD\u00a9\u0093\u0013\u0006\u00a6y\u00be %X\u00c2\u0018\u00bas\u00d1\u00b0_N\u00e1\u0080P\u00df\u00e8\u00be\u00a8\u00bcS`#\u00d3\u00b9\u0006\u00cd\u00cc\u00e8=8\u00fd/<\u00f5F\u00e7\u00a5\u00e4\u00c5\u00a2\u0096\u00d6\u0000\u00b6\u001c\u009eU;\u00f6\u000f\u00fa%K!9\u0012\u0019(\u00cfe\u0019\u0002\u00e7r\u0082\u0086\u0095S\u0092\u00e3H\u00912\u0081\u00feI\u007f\u0092\u008f\u00b6k\u00dc\u00c6\u00a8\u00bf9\u0018Fr(\u00c6VG{a\u00a1lQ\u00ae\u00e5\u008dr\u00fe`\u00a4\u008d\u00f1\u00b1\u00c0\u00dd\u00ca\u0010}\u00f7\u00c2\u00b5\u008axmi\u00a1\u00ad\u00a1\u00f4\u008b\u00ef\u00a6n\u0010\u00b0\u009ea\u00ddA\u00af\u00fby\u008e\u0091\u00edv\u00f9|\f\n@\u00bbE\u00dd?\u00a4jC*\u00f1x\u00bb3Gmc&}\u0017%\u00c5eeao\u00de\u0082\u0083\u00cd\u00bb\u00d0\u00e6\u0017#aJT&6\u0019\u009c\u00c7\u00b7Pcw:\u00e3\u009eI \u00f4.N\u00cc\rnl?i\u00a8j\u0097!\u00ac\u0018\u008d\u00af|\u00fb\u00d5(i\u00c7!6[X\u00afN\u00echw\u00938\u00fc\u00aco\u00ba\u0089 \u008c\u00e2\u0011\u009d|\u00bc\u0087e\u00f3\u00c4\u0092\u009dck8v\u008c\u00bb\u0018qk\u0089%\u00e9@\u00f7r\u00afI%ub\u0010\u00b2\u0085/\u00ec|]5]\u00b0\t\u00b9\u0092\u00bb\u00c5\u00a4m\u0010\u0091eHu\u00c5\u00eb\u0099\u00b0E\u00ca&bR\u009b\r\u00fa\u0018n&[ |\u00b2\u00c6$\u000b\u00c7\u00b5n\u00a4t\u00ef%^\u00f6\u00ce\u00f3\u00a8\u00cb\u0096\u00d9 \u00fa\u0096\u00aa!\b\u00d7\u009e\u0019*\u00fc%\u0010\u0088\u0017\u00ff\u0095B3\u009af\t\u00de\u0000\r\u00ae;\u00beU\u008d\u0002Yw\u0010Z\u0012\u00d7l\u009e\u00ad\u00c4)\u00b1'\u008d>A\u00fe\u00ddd(\u0090*\u00c1AJ9\u00fdI37\u00b2V@\u0098Z\u00921\u0090\u008a\u001b\u00da.\u00c6\u00c0\u00d8\u00ab\u00efw\u00ead\u00d4&\u000e\u00b2u\u0011\u00d3\u00fb\u00d2\u00d3 \u0014\u00f9\u00cf\u00cd\u00e4\u0014\u0098\u0010\u00c7\u00fatW\u00ec\u000f\u00bc\u0099\f\u00e0\u0018\u0016\u00abI$\b\u0013\u00f5\u00b3~\u0091|LegitStrafe\u0018.\u00de\u00f9\u0082 \u00aa_\u0005+\u00dc\u00cd\u00c4\u00f5\u0082R\u0084\u00b9\u00d3M.V\u00ae\u0004\u00c1(\u00aa\u00846\u00c9\u00cc5\u00aeu0\u00c7^WatermarkWidget\u00f9\u00ef\u0018\u00cdn\u00ad\u0014\u00f6\u00f3\u0093\u00ed!GX\u0005\u00f5\u0083WF=\fs\u0012S\u0096*cd \u00ac5\u0090kd\u00e4\u008fhP\u0014ff%\u00a2\u0091\u001br;\u0088vm\u008a0\u00ec\u00d7\u0085\u00e9\u00e5h\u00ae\u00fd\u009f";
                        var17_11 = "\u00a3\u00b3\u00ac\u00f0V\u0081\u00db\u0003j\n\u00aa\u00b4V\f*YHEX\u00b3\u00faD\u0019\u00d1u\u000e\u0082(\u0093\u00c4\u0080\u00c4\u0018\f\u00eb\u00b1c(o\u0003\u00e5\u0087\u00cb\u0014{\u009a\u0004 :\u00f5d\u0095\u001e/\u008d\u00f0\u00e9\u0018\u0089\u00a6\u00ec\u00b1\u00a2\u009c\u001e\u001ed^`\\%\u009c\u00c2\u000bA\n\u00f0d\u0093W r \u009d|\u00d4qzr\u00e8\u000bB\u00ecN\u00b52y\u00aa+\u00db\u001b_\u001a\u00bfr\u00f7'Xa\u000fO\u00b8;=\u00b2\u0010\u001c3\u00e9\u0080o\u00a3p\u0004r\u0013\u00bd![{\u00f3\u008c \u00d0b\u0092=<\u00e7|\u00d0\u00ff\u0091\u00ed\u0017$s\u001f/\u00f0tW\u001f\b\u00f7\u00da\u0093\u0099\u00b92=\u00ff \u00dae\u0088\u00ac\u0084\u00c0\u009a\u00dd|\u009a\u0006\u0088R\u00eb\u0011{\u0099}\u00af,\u0015\u00e5\u00cc\u00e5\u00a4R\u00a8\u00c0^`\u00e5[\u0017\u00a6\u00fa\u0011m\u00cc\u0089\u000e+\u00fd:\u00c2\u0098&\u0019\u00d0>\u00a5\u009c\u00e3\u00da\u00924\u00cdwi\u00a8\u00bb\u00c3n^\u00e2\u00c6\u00c9%\u000f\u00e3\u009f\u00be\u00f2Hu\u00bc=\u0017\u0001\u0005K#\u00d6I\u00b1Y\u00d3\u00b3\u0086A\u0080\u00cc\u0085w\u00e1\u00bd\u00af\u0013>\u00b9\u00ee\u00c62\"\u00ec\u00e87\u00fc\u0083\u00da\u00b5\u00d5\u0019\u00adx\u0098\u00be\\Iy\u00cc\u00ee\u008c?o7Z\u00da\u00c8\u00c6\u0088qV5\f]\u008bP\r:(\u00c1\b\u00ea\\\u00b5\u00ba\u00db\u001bss\u00ac_\u008c\u0088\u00a0\u00bb\u00d3\u00da\u0004\u0006ah\u00d3\u00ceW%M\u00abD\u00a9\u0093\u0013\u0006\u00a6y\u00be %X\u00c2\u0018\u00bas\u00d1\u00b0_N\u00e1\u0080P\u00df\u00e8\u00be\u00a8\u00bcS`#\u00d3\u00b9\u0006\u00cd\u00cc\u00e8=8\u00fd/<\u00f5F\u00e7\u00a5\u00e4\u00c5\u00a2\u0096\u00d6\u0000\u00b6\u001c\u009eU;\u00f6\u000f\u00fa%K!9\u0012\u0019(\u00cfe\u0019\u0002\u00e7r\u0082\u0086\u0095S\u0092\u00e3H\u00912\u0081\u00feI\u007f\u0092\u008f\u00b6k\u00dc\u00c6\u00a8\u00bf9\u0018Fr(\u00c6VG{a\u00a1lQ\u00ae\u00e5\u008dr\u00fe`\u00a4\u008d\u00f1\u00b1\u00c0\u00dd\u00ca\u0010}\u00f7\u00c2\u00b5\u008axmi\u00a1\u00ad\u00a1\u00f4\u008b\u00ef\u00a6n\u0010\u00b0\u009ea\u00ddA\u00af\u00fby\u008e\u0091\u00edv\u00f9|\f\n@\u00bbE\u00dd?\u00a4jC*\u00f1x\u00bb3Gmc&}\u0017%\u00c5eeao\u00de\u0082\u0083\u00cd\u00bb\u00d0\u00e6\u0017#aJT&6\u0019\u009c\u00c7\u00b7Pcw:\u00e3\u009eI \u00f4.N\u00cc\rnl?i\u00a8j\u0097!\u00ac\u0018\u008d\u00af|\u00fb\u00d5(i\u00c7!6[X\u00afN\u00echw\u00938\u00fc\u00aco\u00ba\u0089 \u008c\u00e2\u0011\u009d|\u00bc\u0087e\u00f3\u00c4\u0092\u009dck8v\u008c\u00bb\u0018qk\u0089%\u00e9@\u00f7r\u00afI%ub\u0010\u00b2\u0085/\u00ec|]5]\u00b0\t\u00b9\u0092\u00bb\u00c5\u00a4m\u0010\u0091eHu\u00c5\u00eb\u0099\u00b0E\u00ca&bR\u009b\r\u00fa\u0018n&[ |\u00b2\u00c6$\u000b\u00c7\u00b5n\u00a4t\u00ef%^\u00f6\u00ce\u00f3\u00a8\u00cb\u0096\u00d9 \u00fa\u0096\u00aa!\b\u00d7\u009e\u0019*\u00fc%\u0010\u0088\u0017\u00ff\u0095B3\u009af\t\u00de\u0000\r\u00ae;\u00beU\u008d\u0002Yw\u0010Z\u0012\u00d7l\u009e\u00ad\u00c4)\u00b1'\u008d>A\u00fe\u00ddd(\u0090*\u00c1AJ9\u00fdI37\u00b2V@\u0098Z\u00921\u0090\u008a\u001b\u00da.\u00c6\u00c0\u00d8\u00ab\u00efw\u00ead\u00d4&\u000e\u00b2u\u0011\u00d3\u00fb\u00d2\u00d3 \u0014\u00f9\u00cf\u00cd\u00e4\u0014\u0098\u0010\u00c7\u00fatW\u00ec\u000f\u00bc\u0099\f\u00e0\u0018\u0016\u00abI$\b\u0013\u00f5\u00b3~\u0091|LegitStrafe\u0018.\u00de\u00f9\u0082 \u00aa_\u0005+\u00dc\u00cd\u00c4\u00f5\u0082R\u0084\u00b9\u00d3M.V\u00ae\u0004\u00c1(\u00aa\u00846\u00c9\u00cc5\u00aeu0\u00c7^WatermarkWidget\u00f9\u00ef\u0018\u00cdn\u00ad\u0014\u00f6\u00f3\u0093\u00ed!GX\u0005\u00f5\u0083WF=\fs\u0012S\u0096*cd \u00ac5\u0090kd\u00e4\u008fhP\u0014ff%\u00a2\u0091\u001br;\u0088vm\u008a0\u00ec\u00d7\u0085\u00e9\u00e5h\u00ae\u00fd\u009f".length();
                        var14_12 = 32;
                        var13_13 = -1;
lbl28:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_13;
                            EnumHolder137 = var15_10.substring(EnumHolder136, EnumHolder136 + var14_12);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl33:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = AutoPotionBrew.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            var15_10 = "\u0010!0\u00da:\u00aa\u00a8\u0003X\u0090\u00ef\u009e\u008c\u001d\u0089\u00f0;\u00dd7\u00ad\u0012\u0088\u00b9\u0015\u00aa\u00b7\u0000L\u0090\u00b2#\u0093 \u008b?\u0011?\u0000(O\u00e9\u00e9\u000b%7\u00dd\u001d%\u0002\u008c \u00be\u001dWG\u00f4\t\u00d9\u00117\u00e9\u00a3\u00ef\u0096\u0004";
                            var17_11 = "\u0010!0\u00da:\u00aa\u00a8\u0003X\u0090\u00ef\u009e\u008c\u001d\u0089\u00f0;\u00dd7\u00ad\u0012\u0088\u00b9\u0015\u00aa\u00b7\u0000L\u0090\u00b2#\u0093 \u008b?\u0011?\u0000(O\u00e9\u00e9\u000b%7\u00dd\u001d%\u0002\u008c \u00be\u001dWG\u00f4\t\u00d9\u00117\u00e9\u00a3\u00ef\u0096\u0004".length();
                            var14_12 = 32;
                            var13_13 = -1;
lbl42:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_13;
                                EnumHolder137 = var15_10.substring(RenderUtil08, RenderUtil08 + var14_12);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl47:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = AutoPotionBrew.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_14 = var11_6.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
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
                AutoPotionBrew.e = var18_8;
                AutoPotionBrew.f = new String[28];
                AutoPotionBrew.m = new HashMap<K, V>(13);
                var0_15 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_16 = 1; var1_16 < 8; ++var1_16) {
                    v11 = v11;
                    v11[var1_16] = (byte)(var20 << var1_16 * 8 >>> 56);
                }
                var0_15.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_17 = new long[12];
                var3_18 = 0;
                var4_19 = "\u00c04\u00c8\u0011\u0093e-\u00e5\u0013lZj\u00bb^\u0019ZxP\u00f3\u00c3\u00adg\u00c9\u00a8\ft\u00acL\b \u0002\u0012HSb/\\f\u00a7l\u009d-\u008b\u00be\u00ebu\u008c\u00c4\u00fcs\u000bJ\u00da\u00ee\u0092\u008c\u007ff\u0084\u0088\u00b5:\u008d\u00c4!\PingSpoof\u00dc*,\u0017\u00b1\u00d5\u00047;\u00c0F\u00e1A";
                var5_20 = "\u00c04\u00c8\u0011\u0093e-\u00e5\u0013lZj\u00bb^\u0019ZxP\u00f3\u00c3\u00adg\u00c9\u00a8\ft\u00acL\b \u0002\u0012HSb/\\f\u00a7l\u009d-\u008b\u00be\u00ebu\u008c\u00c4\u00fcs\u000bJ\u00da\u00ee\u0092\u008c\u007ff\u0084\u0088\u00b5:\u008d\u00c4!\PingSpoof\u00dc*,\u0017\u00b1\u00d5\u00047;\u00c0F\u00e1A".length();
                var2_21 = 0;
                while (true) {
                    var7_22 = var4_19.substring(var2_21, var2_21 += 8).getBytes("ISO-8859-1");
                    v12 = var6_17;
                    v13 = var3_18++;
                    v14 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl86:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_21 < var5_20) ** continue;
                    var4_19 = "\u00e7\u0080\u00a7\u0095\u0087\u00ac\u00fb\u00be\u009a\u0012B\u00c6'\u00e5\u001c\u00bd";
                    var5_20 = "\u00e7\u0080\u00a7\u0095\u0087\u00ac\u00fb\u00be\u009a\u0012B\u00c6'\u00e5\u001c\u00bd".length();
                    var2_21 = 0;
                    while (true) {
                        var7_22 = var4_19.substring(var2_21, var2_21 += 8).getBytes("ISO-8859-1");
                        v12 = var6_17;
                        v13 = var3_18++;
                        v14 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl99:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_21 < var5_20) ** continue;
                    break block21;
                    break;
                }
            }
            var8_23 = v14;
            var10_24 = var0_15.doFinal(new byte[]{(byte)(var8_23 >>> 56), (byte)(var8_23 >>> 48), (byte)(var8_23 >>> 40), (byte)(var8_23 >>> 32), (byte)(var8_23 >>> 24), (byte)(var8_23 >>> 16), (byte)(var8_23 >>> 8), (byte)var8_23});
            v16 = ((long)var10_24[0] & 255L) << 56 | ((long)var10_24[1] & 255L) << 48 | ((long)var10_24[WatermarkWidget] & 255L) << 40 | ((long)var10_24[3] & 255L) << 32 | ((long)var10_24[4] & 255L) << 24 | ((long)var10_24[5] & 255L) << 16 | ((long)var10_24[6] & 255L) << 8 | (long)var10_24[7] & 255L;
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
        AutoPotionBrew.k = var6_17;
        AutoPotionBrew.l = new Integer[12];
        var30_25 = new KProperty[5];
        654469751693728501L ^ var20;
        4869377378019348964L ^ var20;
        var30_25[0] = Reflection.property1(new PropertyReference1Impl(AutoPotionBrew.class, "mode", "getMode()Lsu/catlean/EnumHolder45;", 0));
        2546966598541671003L ^ var20;
        663345284496344500L ^ var20;
        var30_25[1] = Reflection.property1(new PropertyReference1Impl(AutoPotionBrew.class, "delay", "getDelay()I", 0));
        1914958065262456322L ^ var20;
        5906892162534659922L ^ var20;
        var30_25[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoPotionBrew.class, "addGunpowder", "getAddGunpowder()Z", 0));
        7005373176991970084L ^ var20;
        6283974423138548944L ^ var20;
        var30_25[3] = Reflection.property1(new PropertyReference1Impl(AutoPotionBrew.class, "afterComplete", "getAfterComplete()Lsu/catlean/EnumHolder117;", 0));
        6611898995120340015L ^ var20;
        4343671981089082805L ^ var20;
        var30_25[4] = Reflection.property1(new PropertyReference1Impl(AutoPotionBrew.class, "open", "getOpen()Z", 0));
        AutoPotionBrew.u = var30_25;
        AutoPotionBrew.C = new AutoPotionBrew(var28_4, var29_5);
        4242468155517579218L ^ var20;
        AutoPotionBrew.d = SettingFactory.M((ModuleApi)AutoPotionBrew.C, "potion", EnumHolder45.STRENGTH, null, null, (int)AutoPotionBrew.c("f", (int)6801, (long)(3660013394274572609L ^ var20)), null, var24_2);
        203000301749278668L ^ var20;
        AutoPotionBrew.O = SettingFactory.o(AutoPotionBrew.C, "delay", (int)AutoPotionBrew.c("f", (int)3769, (long)(4451247766461271403L ^ var20)), new IntRange(0, (int)AutoPotionBrew.c("f", (int)3101, (long)(9067446669687902158L ^ var20))), var22Fixall, null, null, (int)AutoPotionBrew.c("f", (int)2894, (long)(8857468895322720411L ^ var20)), null);
        2815742035734915813L ^ var20;
        AutoPotionBrew.N = SettingFactory.R(AutoPotionBrew.C, "throwable", true, null, null, (int)AutoPotionBrew.c("f", (int)31851, (long)(607108864893403063L ^ var20)), var26_3, null);
        AutoPotionBrew.W = SettingFactory.M((ModuleApi)AutoPotionBrew.C, (String)AutoPotionBrew.b("y", (int)19898, (long)(56735646282847909L ^ var20)), EnumHolder117.TAKE, null, null, (int)AutoPotionBrew.c("f", (int)31851, (long)(607108864893403063L ^ var20)), null, var24_2);
        2105908568410838387L ^ var20;
        AutoPotionBrew.i = SettingFactory.R(AutoPotionBrew.C, "open", true, null, null, (int)AutoPotionBrew.c("f", (int)31851, (long)(607108864893403063L ^ var20)), var26_3, null);
        AutoPotionBrew.n = new ReflectionUtil84();
        AutoPotionBrew.X = new LinkedHashMap<K, V>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5B33;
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
                throw new RuntimeException("su/catlean/AutoPotionBrew", exception);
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
            AutoPotionBrew.f[n11] = AutoPotionBrew.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoPotionBrew.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoPotionBrew" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x43E1;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = k[n11];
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
                throw new RuntimeException("su/catlean/AutoPotionBrew", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoPotionBrew.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoPotionBrew.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoPotionBrew" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoPotionBrew.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoPotionBrew.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

