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
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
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
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Formatting;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.EntityUtil02;
import su.catlean.EnumHolder05;
import su.catlean.api.event.events.player.PickUpBlockEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.ItemUtil07;
import su.catlean.MovementEngine;
import su.catlean.LambdaFn14;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Trajectories;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn23;
import su.catlean.LambdaFn25;
import su.catlean.Mc;
import su.catlean.EntityUtil27;
import su.catlean.InputManager;
import su.catlean.EntityUtil31;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class MiddleClick
extends ModuleBase {
    @NotNull
    public static final MiddleClick g;
    static final KProperty[] b;
    @NotNull
    private static final LambdaFn41 n;
    @NotNull
    private static final LambdaFn41 A;
    @NotNull
    private static final LambdaFn41 u;
    @NotNull
    private static final LambdaFn41 R;
    @NotNull
    private static final BooleanSetting k;
    @NotNull
    private static final BooleanSetting K;
    @NotNull
    private static final LambdaFn29 x;
    @NotNull
    private static final BooleanSetting C;
    @NotNull
    private static final LambdaFn29 v;
    @NotNull
    private static final LambdaFn29 I;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final ReflectionUtil84 y;
    private static boolean U;
    private static final long c;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] i;
    private static final Integer[] l;
    private static final Map m;

    private MiddleClick(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x5ACAEC3E430EL;
        long cfr_ignored_0 = 0x794C2DC2965453A9L ^ l10;
        super(l11, "middle-click", CategoryRegistry.b(), null, 4, null);
    }

    private final EnumHolder05 H(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x283E762D3930L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder05)((Object)n.k((short)n10, this, b[0], (short)n11, n12));
    }

    private final EnumHolder05 f(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4C9BDA9111C4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder05)((Object)A.k((short)n10, this, b[1], (short)n11, n12));
    }

    private final EnumHolder05 k(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0xD64C2F877A4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder05)((Object)u.k((short)n10, this, b[WatermarkWidget], (short)n11, n12));
    }

    private final EnumHolder05 K(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0xB4DBEEFF7FAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder05)((Object)R.k((short)n10, this, b[3], (short)n11, n12));
    }

    private final boolean d(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x1073894AE90BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)k.k((short)n10, this, b[4], (short)n11, n12);
    }

    private final boolean m(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x34E30D304116L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)K.k((short)n10, this, b[5], (short)n11, n12);
    }

    private final int r(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x47C5EA2D9F5DL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        long cfr_ignored_0 = 0x15BEEF83238B37F4L ^ l10;
        return ((Number)x.k((short)n10, this, b[6], (short)n11, n12)).intValue();
    }

    private final boolean i(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x7AF89D9DBE13L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)C.k((short)n10, this, b[MiddleClick.c("o", (int)9421, (long)(0x63107AAA3DD5F1L ^ l10))], (short)n11, n12);
    }

    private final int h(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x76CA87EE4795L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)v.k((short)n10, this, b[MiddleClick.c("o", (int)30526, (long)(0x5A8F0619C879FF83L ^ l10))], (short)n11, n12)).intValue();
    }

    private final int b(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x220BF57FA7F9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)I.k((short)n10, this, b[MiddleClick.c("o", (int)4712, (long)(0x3BB2C0EE82A37AADL ^ l10))], (short)n11, n12)).intValue();
    }

    private final boolean C(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x49590BBBFA12L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, b[MiddleClick.c("o", (int)29607, (long)(0x2CCCE90D44EFC68DL ^ l10))], (short)n11, n12);
    }

    @Flow
    private final void H(PickUpBlockEvent pickUpBlockEvent) {
        pickUpBlockEvent.cancel();
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow(priority=-10)
    private final void f(PlayerUpdateEvent var1Fixall) {
        block68: {
            block79: {
                block80: {
                    block77: {
                        block76: {
                            block69: {
                                block74: {
                                    block72: {
                                        block70: {
                                            block67: {
                                                EnumHolder135 = var2_2 = MiddleClick.c ^ 100552227139665L;
                                                var4_3 = EnumHolder135 ^ 110944575894824L;
                                                Proxy = EnumHolder135 ^ 16605652040661L;
                                                var6_4 = (int)(Proxy >>> 48);
                                                var7_5 = (int)(Proxy << 16 >>> 32);
                                                var8_6 = (int)(Proxy << 48 >>> 48);
                                                var9_7 = EnumHolder135 ^ 122052761157216L;
                                                var11_8 = EnumHolder135 ^ 108637710103926L;
                                                ShaderManager = EnumHolder135 ^ 85294116605619L;
                                                var13_9 = (int)(ShaderManager >>> 48);
                                                var14_10 = (int)(ShaderManager << 16 >>> 48);
                                                var15_11 = (int)(ShaderManager << 32 >>> 32);
                                                var16_12 = EnumHolder135 ^ 40786425041736L;
                                                var18_13 = EnumHolder135 ^ 72284179823548L;
                                                var20_14 = ReflectionInterop.a("A", (long)-150113985501822297L, (long)var2_2);
                                                try {
                                                    try {
                                                        Internal36 = Mc.H((short)var13_9, (short)var14_10, var15_11);
                                                        if (var20_14 != null) break block67;
                                                        if (Internal36.currentScreen != null) break block68;
                                                    }
                                                    catch (NumberFormatException ReflectionUtil156) {
                                                        throw new NumberFormatException();
                                                    }
                                                    Internal36 = Mc.H((short)var13_9, (short)var14_10, var15_11);
                                                }
                                                catch (NumberFormatException EnumHolder136) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            var21_15 = Internal36.crosshairTarget;
                                            try {
                                                block71: {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    EnumHolder137 = Mc.H((short)((short)var13_9), (short)((short)var14_10), (int)var15_11).options.pickItemKey.isPressed();
                                                                    if (var20_14 != null) break block69;
                                                                    if (EnumHolder137) {
                                                                    }
                                                                    ** GOTO lbl166
                                                                }
                                                                catch (NumberFormatException ReflectionUtil157) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                MiddleClick.U = true;
                                                                RenderUtil08 = Mc.f(var9_7).isGliding();
                                                                if (var20_14 != null) break block70;
                                                            }
                                                            catch (NumberFormatException ItemUtil10) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (!RenderUtil08) break block71;
                                                        }
                                                        catch (NumberFormatException v10) {
                                                            throw new NumberFormatException();
                                                        }
                                                        this.K(var11_8).M().invoke();
                                                        if (var20_14 == null) break block68;
                                                    }
                                                    catch (NumberFormatException v11) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                RenderUtil08 = var21_15 instanceof EntityHitResult;
                                            }
                                            catch (NumberFormatException v12) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                block73: {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var20_14 != null) break block72;
                                                                    if (!RenderUtil08) break block73;
                                                                }
                                                                catch (NumberFormatException v13) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                RenderUtil08 = ((EntityHitResult)var21_15).getEntity() instanceof PlayerEntity;
                                                                if (var20_14 != null) break block72;
                                                            }
                                                            catch (NumberFormatException v14) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (!RenderUtil08) break block73;
                                                        }
                                                        catch (NumberFormatException v15) {
                                                            throw new NumberFormatException();
                                                        }
                                                        this.k(var4_3).M().invoke();
                                                        if (var20_14 == null) break block68;
                                                    }
                                                    catch (NumberFormatException v16) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v17 /* !! */  = var21_15;
                                                if (var20_14 != null) break block74;
                                            }
                                            catch (NumberFormatException v18) {
                                                throw new NumberFormatException();
                                            }
                                            RenderUtil08 = v17 /* !! */  instanceof BlockHitResult;
                                        }
                                        catch (NumberFormatException v19) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        block75: {
                                            try {
                                                try {
                                                    try {
                                                        if (!RenderUtil08) break block75;
                                                        v17 /* !! */  = Mc.i((char)var6_4, var7_5, (short)var8_6);
                                                        if (var20_14 != null) break block74;
                                                    }
                                                    catch (NumberFormatException v20) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (v17 /* !! */ .isAir(((BlockHitResult)var21_15).getBlockPos())) break block75;
                                                }
                                                catch (NumberFormatException v21) {
                                                    throw new NumberFormatException();
                                                }
                                                this.H(var18_13).M().invoke();
                                                if (var20_14 == null) break block68;
                                            }
                                            catch (NumberFormatException v22) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v17 /* !! */  = this.f(var16_12).M().invoke();
                                    }
                                    catch (NumberFormatException v23) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    if (var20_14 == null) break block68;
lbl166:
                                    // WatermarkWidget sources

                                    EnumHolder137 = MiddleClick.U;
                                }
                                catch (NumberFormatException v24) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (var20_14 != null) break block76;
                                    if (!EnumHolder137) break block68;
                                }
                                catch (NumberFormatException v25) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder137 = Mc.f(var9_7).isGliding();
                            }
                            catch (NumberFormatException v26) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            block78: {
                                try {
                                    try {
                                        if (var20_14 != null) break block77;
                                        if (!EnumHolder137) break block78;
                                    }
                                    catch (NumberFormatException v27) {
                                        throw new NumberFormatException();
                                    }
                                    this.K(var11_8).o().invoke();
                                    if (var20_14 == null) break block79;
                                }
                                catch (NumberFormatException v28) {
                                    throw new NumberFormatException();
                                }
                            }
                            EnumHolder137 = var21_15 instanceof EntityHitResult;
                        }
                        catch (NumberFormatException v29) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            block81: {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (var20_14 != null) break block80;
                                                if (!EnumHolder137) break block81;
                                            }
                                            catch (NumberFormatException v30) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder137 = ((EntityHitResult)var21_15).getEntity() instanceof PlayerEntity;
                                            if (var20_14 != null) break block80;
                                        }
                                        catch (NumberFormatException v31) {
                                            throw new NumberFormatException();
                                        }
                                        if (!EnumHolder137) break block81;
                                    }
                                    catch (NumberFormatException v32) {
                                        throw new NumberFormatException();
                                    }
                                    this.k(var4_3).o().invoke();
                                    if (var20_14 == null) break block79;
                                }
                                catch (NumberFormatException v33) {
                                    throw new NumberFormatException();
                                }
                            }
                            v34 /* !! */  = var21_15;
                            if (var20_14 != null) break block79;
                        }
                        catch (NumberFormatException v35) {
                            throw new NumberFormatException();
                        }
                        EnumHolder137 = v34 /* !! */  instanceof BlockHitResult;
                    }
                    catch (NumberFormatException v36) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block82: {
                        try {
                            try {
                                try {
                                    if (!EnumHolder137) break block82;
                                    v34 /* !! */  = Mc.i((char)var6_4, var7_5, (short)var8_6);
                                    if (var20_14 != null) break block79;
                                }
                                catch (NumberFormatException v37) {
                                    throw new NumberFormatException();
                                }
                                if (v34 /* !! */ .isAir(((BlockHitResult)var21_15).getBlockPos())) break block82;
                            }
                            catch (NumberFormatException v38) {
                                throw new NumberFormatException();
                            }
                            this.H(var18_13).o().invoke();
                            if (var20_14 == null) break block79;
                        }
                        catch (NumberFormatException v39) {
                            throw new NumberFormatException();
                        }
                    }
                    v34 /* !! */  = this.f(var16_12).o().invoke();
                }
                catch (NumberFormatException v40) {
                    throw new NumberFormatException();
                }
            }
            MiddleClick.U = false;
        }
    }

    @Flow
    private final void J(Render3DEvent render3DEvent) {
        block27: {
            int n10;
            int n11;
            int n12;
            int n13;
            int n14;
            int n15;
            long l10;
            long l11;
            block31: {
                EnumHolder05 ac2;
                EnumHolder05 ac3;
                block33: {
                    CallSite callSite;
                    long l12;
                    block32: {
                        long l13;
                        block30: {
                            MiddleClick tm2;
                            long l14;
                            long l15;
                            block29: {
                                boolean bl2;
                                block28: {
                                    MinecraftClient minecraftClient;
                                    long l16;
                                    block26: {
                                        long l17 = l11 = c ^ 0x5FFCEF69572AL;
                                        l13 = l17 ^ 0x606800A7D253L;
                                        l10 = l17 ^ 0x6B8ED3D6191BL;
                                        l12 = l17 ^ 0x66417CB0520DL;
                                        long l18 = l17 ^ 0x491C592B69C8L;
                                        int n16 = (int)(l18 >>> 48);
                                        int n17 = (int)(l18 << 16 >>> 48);
                                        int n18 = (int)(l18 << 32 >>> 32);
                                        l15 = l17 ^ 0x219718CEB433L;
                                        l14 = l17 ^ 0x4532B4729CC7L;
                                        long l19 = l17 ^ 0x2F33139CC044L;
                                        n15 = (int)(l19 >>> 32);
                                        n14 = (int)(l19 << 32 >>> 48);
                                        n13 = (int)(l19 << 48 >>> 48);
                                        l16 = l17 ^ 0x2455C9E45FE5L;
                                        long l20 = l17 ^ 0x347EA4EFDF0AL;
                                        n12 = (int)(l20 >>> 48);
                                        n11 = (int)(l20 << 16 >>> 32);
                                        n10 = (int)(l20 << 48 >>> 48);
                                        callSite = ReflectionInterop.a("A", (long)1914509982183089628L, (long)l11);
                                        try {
                                            try {
                                                minecraftClient = Mc.H((short)n16, (short)n17, n18);
                                                if (callSite != null) break block26;
                                                if (minecraftClient.currentScreen != null) break block27;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            minecraftClient = Mc.H((short)n16, (short)n17, n18);
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                bl2 = minecraftClient.options.pickItemKey.isPressed();
                                                if (callSite != null) break block28;
                                                if (!bl2) break block27;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            tm2 = this;
                                            if (callSite != null) break block29;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl2 = tm2.C(l16);
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                if (!bl2) break block27;
                                tm2 = this;
                            }
                            try {
                                try {
                                    ac3 = tm2.H(l14);
                                    ac2 = EnumHolder05.PEARL;
                                    if (callSite != null) break block30;
                                    if (ac3 == ac2) break block31;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                ac3 = this.f(l15);
                                ac2 = EnumHolder05.PEARL;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (callSite != null) break block32;
                                if (ac3 == ac2) break block31;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            ac3 = this.k(l13);
                            ac2 = EnumHolder05.PEARL;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            if (callSite != null) break block33;
                            if (ac3 == ac2) break block31;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        ac3 = this.K(l12);
                        ac2 = EnumHolder05.PEARL;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (ac3 != ac2) break block27;
            }
            Item[] itemArray = new Item[1];
            long cfr_ignored_0 = 0x7C4F4FF2AAC37303L ^ l11;
            Intrinsics.checkNotNullExpressionValue(Items.ENDER_PEARL, "ENDER_PEARL");
            boolean bl3 = ItemUtil.I.Q(n15, (short)n14, itemArray, n13).y();
            if (bl3) {
                PlayerEntity playerEntity = (PlayerEntity)Mc.f(l10);
                Item item = Items.ENDER_PEARL;
                long cfr_ignoredFixall = 0x7C4F4FF2AAC37303L ^ l11;
                Intrinsics.checkNotNullExpressionValue(item, "ENDER_PEARL");
                float f10 = Mc.f(l10).getYaw();
                Item item2 = item;
                Trajectories.B.W(playerEntity, (short)n12, item2, n11, f10, (char)n10);
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean T(long var1Fixall) {
        block25: {
            block26: {
                block24: {
                    block22: {
                        block23: {
                            block21: {
                                block20: {
                                    EnumHolder135 = var1Fixall = MiddleClick.c ^ var1Fixall;
                                    var3_2 = EnumHolder135 ^ 79533870903760L;
                                    var5_3 = EnumHolder135 ^ 131331307653396L;
                                    var7_4 = EnumHolder135 ^ 12144018246635L;
                                    var9_5 = EnumHolder135 ^ 60624236235863L;
                                    var11_6 = EnumHolder135 ^ 7943098937965L;
                                    var13_7 = EnumHolder135 ^ 50758396453874L;
                                    var15_8 = ReflectionInterop.a("A", (long)-3846451968854673965L, (long)var1Fixall);
                                    var16_9 = new Item[1];
                                    try {
                                        Intrinsics.checkNotNullExpressionValue(Items.EXPERIENCE_BOTTLE, (String)MiddleClick.b("b", (int)21718, (long)(1102014562544135248L ^ var1Fixall)));
                                        Proxy = ItemUtil.I.b((Item[])var16_9, var3_2).y();
                                        if (var15_8 != null) break block20;
                                        if (Proxy) break block21;
                                    }
                                    catch (NumberFormatException ShaderManager) {
                                        throw new NumberFormatException();
                                    }
                                    Proxy = false;
                                }
                                return Proxy;
                            }
                            var16_9 = EntityUtil31.w(var13_7, Mc.f(var5_3));
                            var17_10 = false;
                            try {
                                try {
                                    try {
                                        try {
                                            Internal36 = var16_9;
                                            if (var15_8 != null) break block22;
                                            if (!(Internal36 instanceof Collection)) break block23;
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                        Internal36 = (Collection)var16_9;
                                        if (var15_8 != null) break block22;
                                    }
                                    catch (NumberFormatException EnumHolder136) {
                                        throw new NumberFormatException();
                                    }
                                    if (!Internal36.isEmpty()) break block23;
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw new NumberFormatException();
                                }
                                ReflectionUtil157 = false;
                                break block24;
                            }
                            catch (NumberFormatException RenderUtil08) {
                                throw new NumberFormatException();
                            }
                        }
                        Internal36 = var16_9;
                    }
                    var18_11 = Internal36.iterator();
                    block14: while (var18_11.hasNext()) {
                        var19_12 = var18_11.next();
                        var20_13 = (ItemStack)var19_12;
                        var21_14 = false;
                        cfr_temp_0 = MovementEngine.v.Y(var9_5, var20_13) - (float)MiddleClick.g.h(var11_6);
                        ItemUtil10 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                        do {
                            v10 = var15_8;
                            do {
                                if (v10 == null) {
                                    ItemUtil10 = ItemUtil10 < 0 ? (float)true : (float)false;
                                }
                                if (ItemUtil10 == false) continue block14;
                                v11 = true;
                                v10 = var15_8;
                            } while (var1Fixall <= 0L);
                        } while (v10 != null);
                        break block24;
                    }
                    ReflectionUtil157 = false;
                }
                try {
                    if (var1Fixall > 0L) {
                        if (ReflectionUtil157) {
                            return true;
                        }
                    }
                    ** GOTO lbl93
                }
                catch (NumberFormatException v12) {
                    throw new NumberFormatException();
                }
                try {
                    ReflectionUtil157 = this.i(var7_4);
lbl93:
                    // WatermarkWidget sources

                    if (var15_8 != null) break block25;
                    if (ReflectionUtil157) break block26;
                }
                catch (NumberFormatException v13) {
                    throw new NumberFormatException();
                }
                ReflectionUtil157 = true;
                break block25;
            }
            ReflectionUtil157 = false;
        }
        return ReflectionUtil157;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void U(long var1Fixall) {
        block34: {
            block38: {
                block39: {
                    block35: {
                        block36: {
                            block37: {
                                block30: {
                                    block33: {
                                        block32: {
                                            block31: {
                                                EnumHolder135 = var1Fixall = MiddleClick.c ^ var1Fixall;
                                                var3_2 = EnumHolder135 ^ 45529621661521L;
                                                var5_3 = EnumHolder135 ^ 812684274290L;
                                                var7_4 = EnumHolder135 ^ 24518609518485L;
                                                var9_5 = EnumHolder135 ^ 95706176461860L;
                                                var11_6 = EnumHolder135 ^ 81526211455408L;
                                                var13_7 = EnumHolder135 ^ 77757458357771L;
                                                Proxy = EnumHolder135 ^ 91196907611850L;
                                                var15_8 = (int)(Proxy >>> 32);
                                                var16_9 = (int)(Proxy << 32 >>> 48);
                                                var17_10 = (int)(Proxy << 48 >>> 48);
                                                ShaderManager = EnumHolder135 ^ 100185562143474L;
                                                var18_11 = (int)(ShaderManager >>> 32);
                                                var19_12 = (int)(ShaderManager << 32 >>> 48);
                                                var20_13 = (int)(ShaderManager << 48 >>> 48);
                                                var21_14 = EnumHolder135 ^ 39778707522159L;
                                                Internal36 = EnumHolder135 ^ 130748031583392L;
                                                var23_15 = (int)(Internal36 >>> 32);
                                                var24_16 = (int)(Internal36 << 32 >>> 48);
                                                var25_17 = (int)(Internal36 << 48 >>> 48);
                                                var26_18 = EnumHolder135 ^ 55822964270208L;
                                                var28_19 = ReflectionInterop.a("A", (long)-4890969200008182958L, (long)var1Fixall);
                                                if (!MiddleClick.y.a(var13_7, (int)MiddleClick.c("o", (int)6190, (long)(5453503762493479002L ^ var1Fixall)))) break block34;
                                                var30_20 = new Item[1];
                                                Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, (String)MiddleClick.b("b", (int)9297, (long)(5778704101004913263L ^ var1Fixall)));
                                                var29_22 = ItemUtil.I.b(var30_20, var3_2).I();
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                ReflectionUtil156 = this.d(var5_3);
                                                                EnumHolder136 = var28_19;
                                                                if (var1Fixall < 0L) ** GOTO lbl108
                                                                if (EnumHolder136 != null) break block30;
                                                                if (ReflectionUtil156 != 0) {
                                                                }
                                                                ** GOTO lbl97
                                                            }
                                                            catch (NumberFormatException EnumHolder137) {
                                                                throw new NumberFormatException();
                                                            }
                                                            ReflectionUtil157 = this.m(var21_14);
                                                            RenderUtil08 = var28_19;
                                                            if (var1Fixall >= 0L) {
                                                                if (RenderUtil08 != null) break block31;
                                                            }
                                                            ** GOTO lbl73
                                                        }
                                                        catch (NumberFormatException ItemUtil10) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (ReflectionUtil157 != 0) {
                                                        }
                                                        ** GOTO lbl84
                                                    }
                                                    catch (NumberFormatException v10) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ReflectionUtil157 = (int)this.m(var21_14);
                                                }
                                                catch (NumberFormatException v11) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                if (var1Fixall <= 0L) break block32;
                                                RenderUtil08 = var28_19;
lbl73:
                                                // WatermarkWidget sources

                                                if (RenderUtil08 != null) break block32;
                                                if (ReflectionUtil157 == 0) break block33;
                                            }
                                            catch (NumberFormatException v12) {
                                                throw new NumberFormatException();
                                            }
                                            ReflectionUtil157 = var29_22;
                                        }
                                        try {
                                            if (ReflectionUtil157 == -1) break block33;
lbl84:
                                            // WatermarkWidget sources

                                            ItemUtil.I.G(var23_15, (char)var24_16, var29_22, this.b(var26_18), (char)var25_17);
                                            if (var28_19 == null) break block34;
                                        }
                                        catch (NumberFormatException v13) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    var30_20 = new Item[1];
                                    try {
                                        Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, (String)MiddleClick.b("b", (int)18357, (long)(1277583434586638752L ^ var1Fixall)));
                                        ItemUtil.I.n(var18_11, (short)var19_12, ItemUtil.I.Q(var15_8, (short)var16_9, var30_20, var17_10).I(), (short)var20_13);
                                        if (var28_19 == null) break block34;
lbl97:
                                        // WatermarkWidget sources

                                        ReflectionUtil156 = (int)this.m(var21_14);
                                    }
                                    catch (NumberFormatException v14) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            EnumHolder136 = var28_19;
lbl108:
                                            // WatermarkWidget sources

                                            if (EnumHolder136 != null) break block35;
                                            if (ReflectionUtil156 == 0) break block36;
                                        }
                                        catch (NumberFormatException v15) {
                                            throw new NumberFormatException();
                                        }
                                        ReflectionUtil156 = (int)this.m(var21_14);
                                        if (var1Fixall <= 0L || var28_19 != null) break block37;
                                    }
                                    catch (NumberFormatException v16) {
                                        throw new NumberFormatException();
                                    }
                                    if (ReflectionUtil156 == 0) break block38;
                                }
                                catch (NumberFormatException v17) {
                                    throw new NumberFormatException();
                                }
                                ReflectionUtil156 = var29_22;
                            }
                            try {
                                v18 = -1;
                                if (var1Fixall < 0L || var28_19 != null) break block39;
                                if (ReflectionUtil156 == v18) break block38;
                            }
                            catch (NumberFormatException v19) {
                                throw new NumberFormatException();
                            }
                        }
                        ReflectionUtil156 = var29_22;
                    }
                    v18 = -1;
                }
                try {
                    if (ReflectionUtil156 == v18) break block34;
                    new LambdaFn14(var11_6, var29_22, Mc.f(var7_4).getInventory().getSelectedSlot(), this.r(var9_5), false).start();
                    if (var28_19 == null) break block34;
                }
                catch (NumberFormatException v20) {
                    throw new NumberFormatException();
                }
            }
            var31_23 = new Item[1];
            Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, (String)MiddleClick.b("b", (int)18357, (long)(1277583434586638752L ^ var1Fixall)));
            var30_21 = ItemUtil.I.Q(var15_8, (short)var16_9, var31_23, var17_10).I();
            try {
                if (var1Fixall >= 0L && var30_21 != -1) {
                    new LambdaFn14(var11_6, var30_21, Mc.f(var7_4).getInventory().getSelectedSlot(), this.r(var9_5), true).start();
                }
            }
            catch (NumberFormatException v21) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void x(long var1Fixall) {
        block19: {
            block22: {
                block21: {
                    block20: {
                        block18: {
                            EnumHolder135 = var1Fixall = MiddleClick.c ^ var1Fixall;
                            var3_2 = EnumHolder135 ^ 3954785646669L;
                            Proxy = EnumHolder135 ^ 26283447532928L;
                            var5_3 = (int)(Proxy >>> 48);
                            var6_4 = (int)(Proxy << 16 >>> 48);
                            var7_5 = (int)(Proxy << 32 >>> 32);
                            var8_6 = EnumHolder135 ^ 111608548125901L;
                            ShaderManager = EnumHolder135 ^ 93237571557813L;
                            var10_7 = (int)(ShaderManager >>> 32);
                            var11_8 = (int)(ShaderManager << 32 >>> 48);
                            var12_9 = (int)(ShaderManager << 48 >>> 48);
                            var13_10 = EnumHolder135 ^ 131009786337600L;
                            Internal36 = EnumHolder135 ^ 5227401337470L;
                            var15_11 = (int)(Internal36 >>> 32);
                            var16_12 = (int)(Internal36 << 32 >>> 48);
                            var17_13 = (int)(Internal36 << 48 >>> 48);
                            var18_14 = EnumHolder135 ^ 42527612372127L;
                            var21_15 = ReflectionInterop.a("A", (long)-3541541982762389100L, (long)var1Fixall);
                            try {
                                try {
                                    try {
                                        ReflectionUtil156 = MiddleClick.y.a(var8_6, (int)MiddleClick.c("o", (int)16598, (long)(6141384210732397163L ^ var1Fixall)));
                                        if (var21_15 != null) break block18;
                                        if (ReflectionUtil156 == false) break block19;
                                    }
                                    catch (NumberFormatException EnumHolder136) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder137 = Mc.H((short)((short)var5_3), (short)((short)var6_4), (int)var7_5).crosshairTarget;
                                    if (var21_15 != null) break block20;
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                                ReflectionUtil156 = EnumHolder137 instanceof EntityHitResult;
                            }
                            catch (NumberFormatException RenderUtil08) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            if (var1Fixall >= 0L) {
                                if (ReflectionUtil156 == false) break block19;
                                ReflectionUtil156 = (short)var5_3;
                            }
                            ItemUtil10 = Mc.H((short)ReflectionUtil156, (short)((short)var6_4), (int)var7_5).crosshairTarget;
                            EnumHolder137 = ItemUtil10;
                            Intrinsics.checkNotNull(ItemUtil10, (String)MiddleClick.b("b", (int)3905, (long)(6987092768635122613L ^ var1Fixall)));
                        }
                        catch (NumberFormatException v10) {
                            throw new NumberFormatException();
                        }
                    }
                    var22_16 = (EntityHitResult)EnumHolder137;
                    try {
                        v11 = var22_16.getEntity() instanceof PlayerEntity;
                        v12 = var21_15;
                        if (var1Fixall >= 0L) {
                            if (v12 != null) break block21;
                            if (!v11) break block19;
                        }
                        ** GOTO lbl83
                    }
                    catch (NumberFormatException v13) {
                        throw new NumberFormatException();
                    }
                    v14 = var22_16.getEntity();
                    Intrinsics.checkNotNull(v14, (String)MiddleClick.b("b", (int)20128, (long)(1963548342915150437L ^ var1Fixall)));
                    var20_17 = (PlayerEntity)v14;
                    v11 = EntityUtil27.F(var15_11, (short)var16_12, var20_17, var17_13);
                }
                try {
                    block23: {
                        try {
                            try {
                                v12 = var21_15;
lbl83:
                                // WatermarkWidget sources

                                if (v12 != null) break block22;
                                if (!v11) break block23;
                            }
                            catch (NumberFormatException v15) {
                                throw new NumberFormatException();
                            }
                            v16 = var22_16.getEntity();
                            Intrinsics.checkNotNull(v16, (String)MiddleClick.b("b", (int)763, (long)(9190944060792634882L ^ var1Fixall)));
                            EntityUtil02.n.v((PlayerEntity)v16, var18_14);
                            ItemUtil07.F(this, var10_7, var11_8, Formatting.RED + var22_16.getEntity().getName().getString() + Formatting.GRAY + " " + ItemUtil07.r(this, (String)MiddleClick.b("b", (int)17686, (long)(4781230064625859046L ^ var1Fixall)), new Object[0], false, 4, var3_2, null), false, WatermarkWidget, null, var12_9);
                            if (var21_15 == null) break block19;
                        }
                        catch (NumberFormatException v17) {
                            throw new NumberFormatException();
                        }
                    }
                    v18 = var22_16.getEntity();
                    Intrinsics.checkNotNull(v18, (String)MiddleClick.b("b", (int)763, (long)(9190944060792634882L ^ var1Fixall)));
                    v11 = EntityUtil02.n.m((PlayerEntity)v18, var13_10);
                }
                catch (NumberFormatException v19) {
                    throw new NumberFormatException();
                }
            }
            ItemUtil07.F(this, var10_7, var11_8, Formatting.GREEN + var22_16.getEntity().getName().getString() + Formatting.GRAY + " " + ItemUtil07.r(this, (String)MiddleClick.b("b", (int)2719, (long)(75331434477418081L ^ var1Fixall)), new Object[0], false, 4, var3_2, null), false, WatermarkWidget, null, var12_9);
        }
    }

    private final void e(long l10) {
        block8: {
            int n10;
            int n11;
            long l11;
            long l12;
            long l13;
            long l14;
            block7: {
                int n12;
                int n13;
                block6: {
                    long l15 = l10 = c ^ l10;
                    l14 = l15 ^ 0x1C1627C85DD9L;
                    l13 = l15 ^ 0x5E98182CED81L;
                    long l16 = l15 ^ 0x4DFB2C81D1A1L;
                    l12 = l15 ^ 0x72DF336E6965L;
                    long l17 = l15 ^ 0x222BCDC3C8FBL;
                    l11 = l15 ^ 0xDC6DD2FAF94L;
                    long l18 = l15 ^ 0x3662F324B03AL;
                    int n14 = (int)(l18 >>> 32);
                    int n15 = (int)(l18 << 32 >>> 48);
                    int n16 = (int)(l18 << 48 >>> 48);
                    CallSite callSite = ReflectionInterop.a("A", (long)7705568796274988450L, (long)l10);
                    if (!y.a(l17, (int)MiddleClick.c("o", (int)8846, (long)(0xB63C35710EF403L ^ l10)))) break block8;
                    Item[] itemArray = new Item[1];
                    Intrinsics.checkNotNullExpressionValue(Items.ENDER_PEARL, (String)((Object)MiddleClick.b("b", (int)23425, (long)(0x7C4F56A34A7B037DL ^ l10))));
                    n11 = ItemUtil.I.b(itemArray, l16).I();
                    Item[] itemArray2 = new Item[1];
                    Intrinsics.checkNotNullExpressionValue(Items.ENDER_PEARL, (String)((Object)MiddleClick.b("b", (int)23425, (long)(0x7C4F56A34A7B037DL ^ l10))));
                    n10 = ItemUtil.I.Q(n14, (short)n15, itemArray2, n16).I();
                    try {
                        try {
                            n13 = n11;
                            n12 = -1;
                            if (callSite != null) break block6;
                            if (n13 != n12) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n13 = n10;
                        n12 = -1;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                if (n13 == n12) break block8;
            }
            Function0<Unit> function0 = () -> MiddleClick.r(n11, n10);
            CallSite callSite = MiddleClick.c("o", (int)29553, (long)(0x1AF46BABE11F25EFL ^ l10));
            Rotation qq2 = new Rotation(Mc.f(l12).getYaw(), Mc.f(l12).getPitch(), l11, false, null, (int)MiddleClick.c("o", (int)14824, (long)(0x1DA93590E793EF6DL ^ l10)), null);
            InputManager.Z.l(l13, new LambdaFn23(l14, qq2, (int)callSite, function0));
        }
    }

    private final void Q(long l10) {
        long l11 = l10 = c ^ l10;
        long l12 = l11 ^ 0xC83A4B8582DL;
        long l13 = l11 ^ 0x121FBA3359E6L;
        long l14 = l11 ^ 0x6EF73F4E981L;
        long l15 = l11 ^ 0x20C48FFADCC9L;
        long l16 = l11 ^ 0x5FDD61BB1A38L;
        if (this.T(l13)) {
            Function0<Unit> function0 = MiddleClick::M;
            CallSite callSite = MiddleClick.c("o", (int)5212, (long)(0x4EA3287F7F2F773L ^ l10));
            Rotation qq2 = new Rotation(Mc.f(l15).getYaw(), 90.0f, l16, false, null, (int)MiddleClick.c("o", (int)14824, (long)(0x1DA9678B5B075AC1L ^ l10)), null);
            InputManager.Z.l(l12, new LambdaFn25(l14, qq2, (int)callSite, function0));
        }
    }

    private static final boolean P() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = c ^ 0x2676B7249C77L;
                long l11 = l10 ^ 0x4F5135887A1L;
                CallSite callSite = ReflectionInterop.a("A", (long)-3329060464817885567L, (long)l10);
                try {
                    bl2 = g.d(l11);
                    if (callSite != null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private static final Unit r(int var0, int var1Fixall) {
        block39: {
            block43: {
                block42: {
                    block40: {
                        block41: {
                            block35: {
                                block38: {
                                    block37: {
                                        block36: {
                                            EnumHolder135 = var2_2 = MiddleClick.c ^ 51997994573909L;
                                            var4_3 = EnumHolder135 ^ 15157434710915L;
                                            var6_4 = EnumHolder135 ^ 29929567792740L;
                                            var8_5 = EnumHolder135 ^ 99503636319701L;
                                            var10_6 = EnumHolder135 ^ 78417086953537L;
                                            Proxy = EnumHolder135 ^ 105025993668411L;
                                            var12_7 = (int)(Proxy >>> 32);
                                            var13_8 = (int)(Proxy << 32 >>> 48);
                                            var14_9 = (int)(Proxy << 48 >>> 48);
                                            ShaderManager = EnumHolder135 ^ 95015121767171L;
                                            var15_10 = (int)(ShaderManager >>> 32);
                                            var16_11 = (int)(ShaderManager << 32 >>> 48);
                                            var17_12 = (int)(ShaderManager << 48 >>> 48);
                                            var18_13 = EnumHolder135 ^ 45464812016542L;
                                            Internal36 = EnumHolder135 ^ 135918798853457L;
                                            var20_14 = (int)(Internal36 >>> 32);
                                            var21_15 = (int)(Internal36 << 32 >>> 48);
                                            var22_16 = (int)(Internal36 << 48 >>> 48);
                                            var23_17 = EnumHolder135 ^ 70031081190769L;
                                            var25_18 = ReflectionInterop.a("A", (long)-5913573648091721053L, (long)var2_2);
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            ReflectionUtil156 = MiddleClick.g.d(var4_3);
                                                            if (var25_18 != null) break block35;
                                                            if (ReflectionUtil156 != 0) {
                                                            }
                                                            ** GOTO lbl87
                                                        }
                                                        catch (NumberFormatException EnumHolder136) {
                                                            throw new NumberFormatException();
                                                        }
                                                        EnumHolder137 = MiddleClick.g.m(var18_13);
                                                        if (var25_18 != null) break block36;
                                                    }
                                                    catch (NumberFormatException ReflectionUtil157) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (EnumHolder137 != 0) {
                                                    }
                                                    ** GOTO lbl71
                                                }
                                                catch (NumberFormatException RenderUtil08) {
                                                    throw new NumberFormatException();
                                                }
                                                EnumHolder137 = MiddleClick.g.m(var18_13);
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            if (var25_18 != null) break block37;
                                            if (EnumHolder137 == 0) break block38;
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                        EnumHolder137 = var0;
                                    }
                                    try {
                                        if (EnumHolder137 == -1) break block38;
lbl71:
                                        // WatermarkWidget sources

                                        ItemUtil.I.G(var20_14, (char)var21_15, var0, MiddleClick.DiscordRpcAssets.b(var23_17), (char)var22_16);
                                        if (var25_18 == null) break block39;
                                    }
                                    catch (NumberFormatException v11) {
                                        throw new NumberFormatException();
                                    }
                                }
                                var26_19 = new Item[1];
                                try {
                                    7866425449172274180L ^ var2_2;
                                    Intrinsics.checkNotNullExpressionValue(Items.ENDER_PEARL, "ENDER_PEARL");
                                    ItemUtil.I.n(var15_10, (short)var16_11, ItemUtil.I.Q(var12_7, (short)var13_8, var26_19, var14_9).I(), (short)var17_12);
                                    if (var25_18 == null) break block39;
lbl87:
                                    // WatermarkWidget sources

                                    ReflectionUtil156 = MiddleClick.g.m(var18_13);
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (var25_18 != null) break block40;
                                                if (ReflectionUtil156 == 0) break block41;
                                            }
                                            catch (NumberFormatException v13) {
                                                throw new NumberFormatException();
                                            }
                                            v14 = MiddleClick.g.m(var18_13);
                                            if (var25_18 != null) break block42;
                                        }
                                        catch (NumberFormatException v15) {
                                            throw new NumberFormatException();
                                        }
                                        if (v14 != 0) {
                                        }
                                        ** GOTO lbl148
                                    }
                                    catch (NumberFormatException v16) {
                                        throw new NumberFormatException();
                                    }
                                    v14 = var0;
                                    v17 = -1;
                                    if (var25_18 != null) break block43;
                                }
                                catch (NumberFormatException v18) {
                                    throw new NumberFormatException();
                                }
                                if (v14 != v17) {
                                }
                                ** GOTO lbl148
                            }
                            catch (NumberFormatException v19) {
                                throw new NumberFormatException();
                            }
                        }
                        ReflectionUtil156 = var0;
                    }
                    try {
                        try {
                            if (ReflectionUtil156 == -1) break block39;
                            new LambdaFn14(var10_6, var0, Mc.f(var6_4).getInventory().getSelectedSlot(), MiddleClick.g.r(var8_5), false).start();
                            if (var25_18 == null) break block39;
                        }
                        catch (NumberFormatException v20) {
                            throw new NumberFormatException();
                        }
lbl148:
                        // 3 sources

                        v14 = var1Fixall;
                    }
                    catch (NumberFormatException v21) {
                        throw new NumberFormatException();
                    }
                }
                v17 = -1;
            }
            try {
                if (v14 != v17) {
                    new LambdaFn14(var10_6, var1Fixall, Mc.f(var6_4).getInventory().getSelectedSlot(), MiddleClick.g.r(var8_5), true).start();
                }
            }
            catch (NumberFormatException v22) {
                throw new NumberFormatException();
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit M() {
        long l10;
        long l11 = l10 = c ^ 0x59DCD2C976D2L;
        long l12 = l11 ^ 0x528AF1998027L;
        long l13 = l11 ^ 0xD08648EC3D6L;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 48);
        int n12 = (int)(l13 << 48 >>> 48);
        long l14 = l11 ^ 0x49270A8023F6L;
        Item[] itemArray = new Item[1];
        long cfr_ignored_0 = 0x3ADECE9F8ED5D9D0L ^ l10;
        Intrinsics.checkNotNullExpressionValue(Items.EXPERIENCE_BOTTLE, "EXPERIENCE_BOTTLE");
        ItemUtil.I.G(n10, (char)n11, ItemUtil.I.b(itemArray, l12).I(), DiscordRpcAssets.b(l14), (char)n12);
        return Unit.INSTANCE;
    }

    public static final void s(int a10, MiddleClick $this, int a11, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x7C393E4F8195L;
        $this.U(l11);
    }

    public static final void e(MiddleClick $this, long a10) {
        long l10 = (a10 = c ^ a10) ^ 0x33F30AFD002L;
        $this.x(l10);
    }

    public static final boolean E(long a10, MiddleClick $this) {
        long l10 = (a10 = c ^ a10) ^ 0x30E05A816700L;
        return $this.C(l10);
    }

    public static final void G(long a10, MiddleClick $this) {
        long l10 = (a10 = c ^ a10) ^ 0x63C548C60837L;
        $this.e(l10);
    }

    public static final void Y(long a10, MiddleClick $this) {
        long l10 = (a10 = c ^ a10) ^ 0x9730808E5C9L;
        $this.Q(l10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        MiddleClick.c = KeyCombiner.a(-7866587576971539808L, 3582239425401411893L, MethodHandles.lookup().lookupClass()).a(96958237713981L);
                        EnumHolder135 = var20 = MiddleClick.c ^ 64735228145093L;
                        var22Fixall = EnumHolder135 ^ 26194029989784L;
                        var24_2 = EnumHolder135 ^ 60426372412855L;
                        var26_3 = EnumHolder135 ^ 2855500908205L;
                        var28_4 = EnumHolder135 ^ 53507254763870L;
                        MiddleClick.f = new HashMap<K, V>(13);
                        var11_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_6 = 1; var12_6 < 8; ++var12_6) {
                            Internal36 = Internal36;
                            Internal36[var12_6] = (byte)(var20 << var12_6 * 8 >>> 56);
                        }
                        var11_5.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_7 = new String[45];
                        var16_8 = 0;
                        var15_9 = "KK\u0002\f\u00e1\u00a9&\u00a7j\u00db\u008ey4\u00fa\u00de\u00fd\u0011\u00d2m~\u00b5\u0094\u00a3\u00c2\u0018\u008d\u00d2\u00d9\u00b5\u00ee\u00e1\u00b2IZ\u0015A\u0086Q\u0001\u000e\\C\u00ee1\u008c\u0090\u009b\u0010o \u00a3<q\u00bdb\u00fc1\u00ffu{{\u0013\u0019e\u00eb\u0004\u00aa\u00b7@\u0093\u00da\u00dd\u00c8U\u00f8\u0099D\u001a\u00af\u00e3!\u00ef\u0018\u00f7F\u00ba\u00c3\u00bf\u0003\u00d5\u00dd\u00ac\u00a1\u00b0\u00f4c\u00f8\u00b0\u00d5w\u00cc\u0011\u0010\u00eb\u00d7\u00fa\u00cc(\u0086\u00e5\u008c\u00cb\u0012&\u00e8e\u00be\u001b\u00b3w#\u00b0N\b\u0003\u0018)\n=\u00b7;\u0004\u00fa\u008b\fx\u0092\t\u0002_\u00a2\u00bf7\u0080\r\u00f6+4 \u00ddFM\u00fa\u0000r\u009dpg]\u00d1\u00c5\u00ca<lWu\u00e1\u00dfdI\u00b7\u00c2\u00fb\u0006\u0083\u0014\u00bap\u0091[\u0084 j\u0084\u0086\u0093\u0092\u000f\u001c\u00ad\u00b9\u0085\u00b36'\u001f\u00ed\u0089!A\u00b6\u00fd,\u00e3I\u00efl\u00be'\u0019m\u00e3\u00af\u00ea\u0018\u009a\u00f9(\u0015\u00df\u0012\u00fc\u00a2\u008e/\u00a4\u00c9\u00f8{\u00a1\u0089\u0088U}\u00ee\u0012\u0097[\u00ba\u0018\u0007t\u00f3y\u0095\u00be\u00d7Y\u0003\u00ee\u009c~7\u00b0G\u008b\u00e1\u00fd\u0003\u00179\u00c0\u00a3\u001a \u00f0\u0083\u0010\u00b3)-\u00e4f\u001c4\u00d7\fhD\u00d9\u009e-\u00b2O\u00fe\u008d\u00dd]\u0000\u00f3}\u00fb\u007f\u0015J\u0013\u00f4\u00100@\u008e\u0085F\u0003\u00e2\u00a3)\u00c4\u00e9\u00c4J6(\u00a5\u0010\u0017\u008dB@\u0095\u0094,C\u00ba\u00fc\u00f7\u0099\u00fdGA\u00a4\u0010g\u0007>z\u009a\u00efM[\u00de9\u0007y\u00c4\u00f1\u00c0\u00c5\u0018Y`\u0006\u00d0~\u008d;7\u00a6\u00ab\u0007\u00dd\u00c1\u00dd\u009ac\u00b7\u00aa\u0099\u0086\u00bc\u0003\u00a0\u001a\u0010\u00a2\u00c9\u00c5\u0010\u00ab\u00e8Ew\u001a\u001dM\u0003\u00e6o\u00d7\u001b\u0018\u001b:\u00f53\u00eab\u000f\u00e5\u00d6\u000b0\u0004\u0012\u00ce\u0012\u009e\u00fdL\u00a6GB\u00c9\u00b5\u00d1\u0018\u00af\u0089\u0001\u0004\u00bc\u00efC\u00a7\"\u00be\u00a8\u0082\u00d26\u00e1\u0091Q\t\u001e\u00bf\u007f!\u0087g(y\u009a\u00d8s\u00d9L\u00a9Y\u0089Lr;\u00f3\u0088O\u009fs\u00d7\u00c6?+vX\u00feC\u0098\u009d\u0018\u008e\u0004\u00b3\u00c1\"\u0082-\u0097-\u0010\bK8\u0093\u00ad\u008bx\u00f4\u00b1\u00a4I#E\u0014\u00c8\u00eedX23l\u00af-\u00a7/\u00c2\u0082}\u008d@H\u00cd-\u00abKi\u00b1\u00bd\u00e3e\u0095\t\u00b4\u00a0\u008c\u00ce}\u009a\u00e6\u00d7\u00b4{\u0095\u0094\u00fd\u0003\u0087=\u00b6(\r\u008f\u00c1,!Uby\u00c9\u0098\f$:d\u00d2\u00da\u0095\u00b2\u00db\u0097Zn\u00b98L\u00f0\u00ed\u00be\u00ca\t\u00dd\n\u00edaE\u00ab\u0080\u00cc\u00ef\u00da\u0010\u001b\u00a4\r\u00bd\u00c3\u00919\u00c6J\u00b6\u00b9\u0095\u00c0\"\u00c2\u00bc \u0004\u00f9\u00f83\u00fct\u00a9\u008a\u008b\u0083\u0097o,\u00dc6\u00b3)I4eFI#\u00dd\u00da\u00fb\u0083\u00b0\u00805\u00ceS ]\u001eC\u0092\u00e5\u00bd\u00ac\OBFSTR\u00c1\u0016a\t=\u00e5``\u008e\u009b\u00ee\u001a\u0086\b\u00e1\u00cb\u00e0i\u0095gr6\u00c9\u0080K=\u000b\u00c8x\u00d6.R\u00d7\r\u00e4k)\u0019'\u008d\u00d1\u0094/@FsR\u0002\u00fa^\u00bb\u00f2m\u00e0\u000e\u001e\u00c1\u008a\u00b2\u00c4J\u00d3\u00ff\u0012\u00c0S\u00c3\u00fe\u0096r&DE\u001c\u00bc1\u0097\u00df\n\f\u001d\u00bc\u00f1{\u00a6\u00cb\u00f8.\u00cf\u00c1\u00db\u00bd;\"\t\u00bc'OBFSTR\u0000\u00e4\u00ce[=W\u00ec\u00f8RE2\u00fb\u00dcl\u00ec\u000b\u0001\u0018+.\u00ccU\u00d0)@\u008fC\u0019\u00f9%\u00c3\u009e\u0013N\u0081%DH\u00a8\u009f\u00bb,X\u001eu5@\u00eeS+\u00ed\u000b  #Rphm\u0088;\u0017\u00df\u00cc\u00e2\u0002E\u00d3\u00dd\u00c0*T\u00e5\u0094G\u00c1\u00eb\u0012M\u0001#\u00af{\u00f6W\u00b2 \u001cXV\u00cb\u008f\u00a9\u00a33*g\u0094$\u0085$bY\u00e6\u00fe\u00e3{h\u00dc\u0012\u00d5\u00fa9\u008c\u00f2\u00acJ\u00adp\u0018J\u00aa\t\u00c7\u00ab\u0016\u00ddJ\u000eP\u00dekO\u0080\u00eb1x\u00ecEY\u00d97\u0019Y\u0018}\u0011PrE\u00a7\u008fe\u00f7\u00c0\u0092\u00fdOK\u0080\u00d4\u008e#\u00b0Y\u00b9\u0012\u00b2+8\u001e\u00877\u00bb\u00aa\u00e0\u0000\u00ec\u00a7\u00c6\u00ab\u0089t\n\u00f0\u00db\u00c4$m\u00a4s\u00fd\u0007\u00e7\u00b1\u0087m\u00ce2Qx6\u001b\u009dxV*\u0084\u00d4\u00d0\u00f6\u0088\u00bc\u00de8F<\u0006!\u000f\u0081X\u00da\u00d8]\u00a388(\u00c5\u001e\u0012\u00d4\u00b9\u0012\u00ad\u00c0K\u00da\u00be\u0095sX\u0005\u00ad\u00de\u00ce\u008b\u00bc~|J\u00e1\u00aa\u00fa\u00f3\u0018R:\u0003\u00f0\u0004m\u009aq\u0018\u007f\u0018\u007f\u00e8A\b\u00b5Y\u00fah\u00d7\u008a`[\u0015\u008b\u00f5\u0018\u0002\u0097\u0001\u00de\u009a\u00fe\u007f\u0087\u00aaP\b\u009a\u001ba\u001d\u001c\u00de\u00bd\u00c8\b\u009dV\u00f2\u00ef U!\u00848t\u00f3i\u001e\u00fa\u0011\u00b4p1\u000f\u00cd\u00c3\u00fdD\u009e\u000bq\u009f\u00d7\u00ec\u009c\u0016V>o\u00e2\u0012\u0088 \u000b\u008c*Eyb\u00cc\u00bf\b\u00c6\u0090\u0091h\u0012\u001f\u008e\u0090\u00c3\u00a6\u00fe\nSv3\u009aw\u00b7&\u0099\u00fb\u00dbx \u00f6/\u0014co\u00bd\u00f4&\u00a4\u008a\u00b8Z\u0083\u007f\u0089\u009a\u0092E\u00db\u00ac\u0099&*\t\u0087\u00c7Ie|8\u00cf\u009d\u0010\u008c:\u00a2\u00ac\u00b7\u0017;\u00c2Y x\u008c\u0014%+~\u0010\u00f3\u00a7\u00d0\u00d7`\u00a8\u00d1\u0013\u0019\u00cc\u00c9W~M\u00ff\u001d8:\u0017\u0081b\u00e9l\u0010\u00e2\u0007|\n\u0014\u00fc\r\u00ff\u00cf\u00cb]\u00aa\r\u00ca}n\u0085\u0013\u00da\rrRS\u00a9\u00c5X\u0098\u00d4\u00a6\u00c4\u00ef\u009d(8\u00abD\u00e0c}\u00b83 \u00cf\u0013\u00c8F\u00b2n\u008b \u00fc\u00b86\u00a7\u00ed*\u00b5\u00a9wy\u0012\u00a9M~\u00fca:\u0098\u00fc\f\u001cO\u00a7\u008a9\u00dd\u00fe\u00dd)B\u00b3\u009ax\u00d9\u0082l\u00e1\u0087\u0096\u008a\u00d5\u00e48\u0003K\u00e2e\u00cf\u00829\u00d9>T=\u001cs?\u00fb\u00c0\n\u00e0\u008b#s\u00a7\u00ddm\u0096\u00e7\u00a7\u008eR\u00f1\u00f3T\u00cfl~\u00a44G\u008d\u0086\u00b00^\u00d7\u00db\u00ad\u0091je\u0010\u00e4\u00e4PN\u0017\u0000<\u00c7\u00c4\u00b9\u00bey18M y\u00cd\u000b\u00d2@)>\u00a0\u0086\u0089\u000e\u00ca\u00f0\t\u009amuV\u001c\u00d8o\u0082\u00fd\u00fa\u001f'qN\u00d0\u0080S\u0005\u00c2\u00971 \u00d5\u00e8^\u00e4W\ba\u008e(\u00d5Y\u0006Sg$\u00c0\u00b5A\u00c7y\u00e1\u00e0\u001f\u0080K\u008c\u0010F\u0004\u0014g\u001cZ\u00f9\u00134\u00ff\u00d9\u00c4\u00d5/V\u009d{\u00e3\u00a0\u00c3\u00c4l(\u0091\u00b2\u00f1\u00e3\u00c2\u00e9\u00b0\u0088\u00a2\u0088^L\u0093)\u00b2,{\u00d9\u009d\u00ee\u00a7u\u00acO\u00ac\u009cw\u00fa\u008e\u0003\u00a6#\u00d39\u00d1_\u0002W\u0081\u00ce \u00e6@MaZqg\u00a4\u00f6\u0083o\u00f822\u0093\u00ed\u00ff\u00ee\u00f2\u00c7\u00f1u\u00efv|\u00d2 \u00c9s\u00b5\u0080I\u0018bSO\u00e4g\u000b\u0098s\b\u00ac\u00c9\u00f7\u00c6Fz\u00fd\u00fb\u000b\u00da\u00a8\u008b\u00f5\u00d0X";
                        var17_10 = "KK\u0002\f\u00e1\u00a9&\u00a7j\u00db\u008ey4\u00fa\u00de\u00fd\u0011\u00d2m~\u00b5\u0094\u00a3\u00c2\u0018\u008d\u00d2\u00d9\u00b5\u00ee\u00e1\u00b2IZ\u0015A\u0086Q\u0001\u000e\\C\u00ee1\u008c\u0090\u009b\u0010o \u00a3<q\u00bdb\u00fc1\u00ffu{{\u0013\u0019e\u00eb\u0004\u00aa\u00b7@\u0093\u00da\u00dd\u00c8U\u00f8\u0099D\u001a\u00af\u00e3!\u00ef\u0018\u00f7F\u00ba\u00c3\u00bf\u0003\u00d5\u00dd\u00ac\u00a1\u00b0\u00f4c\u00f8\u00b0\u00d5w\u00cc\u0011\u0010\u00eb\u00d7\u00fa\u00cc(\u0086\u00e5\u008c\u00cb\u0012&\u00e8e\u00be\u001b\u00b3w#\u00b0N\b\u0003\u0018)\n=\u00b7;\u0004\u00fa\u008b\fx\u0092\t\u0002_\u00a2\u00bf7\u0080\r\u00f6+4 \u00ddFM\u00fa\u0000r\u009dpg]\u00d1\u00c5\u00ca<lWu\u00e1\u00dfdI\u00b7\u00c2\u00fb\u0006\u0083\u0014\u00bap\u0091[\u0084 j\u0084\u0086\u0093\u0092\u000f\u001c\u00ad\u00b9\u0085\u00b36'\u001f\u00ed\u0089!A\u00b6\u00fd,\u00e3I\u00efl\u00be'\u0019m\u00e3\u00af\u00ea\u0018\u009a\u00f9(\u0015\u00df\u0012\u00fc\u00a2\u008e/\u00a4\u00c9\u00f8{\u00a1\u0089\u0088U}\u00ee\u0012\u0097[\u00ba\u0018\u0007t\u00f3y\u0095\u00be\u00d7Y\u0003\u00ee\u009c~7\u00b0G\u008b\u00e1\u00fd\u0003\u00179\u00c0\u00a3\u001a \u00f0\u0083\u0010\u00b3)-\u00e4f\u001c4\u00d7\fhD\u00d9\u009e-\u00b2O\u00fe\u008d\u00dd]\u0000\u00f3}\u00fb\u007f\u0015J\u0013\u00f4\u00100@\u008e\u0085F\u0003\u00e2\u00a3)\u00c4\u00e9\u00c4J6(\u00a5\u0010\u0017\u008dB@\u0095\u0094,C\u00ba\u00fc\u00f7\u0099\u00fdGA\u00a4\u0010g\u0007>z\u009a\u00efM[\u00de9\u0007y\u00c4\u00f1\u00c0\u00c5\u0018Y`\u0006\u00d0~\u008d;7\u00a6\u00ab\u0007\u00dd\u00c1\u00dd\u009ac\u00b7\u00aa\u0099\u0086\u00bc\u0003\u00a0\u001a\u0010\u00a2\u00c9\u00c5\u0010\u00ab\u00e8Ew\u001a\u001dM\u0003\u00e6o\u00d7\u001b\u0018\u001b:\u00f53\u00eab\u000f\u00e5\u00d6\u000b0\u0004\u0012\u00ce\u0012\u009e\u00fdL\u00a6GB\u00c9\u00b5\u00d1\u0018\u00af\u0089\u0001\u0004\u00bc\u00efC\u00a7\"\u00be\u00a8\u0082\u00d26\u00e1\u0091Q\t\u001e\u00bf\u007f!\u0087g(y\u009a\u00d8s\u00d9L\u00a9Y\u0089Lr;\u00f3\u0088O\u009fs\u00d7\u00c6?+vX\u00feC\u0098\u009d\u0018\u008e\u0004\u00b3\u00c1\"\u0082-\u0097-\u0010\bK8\u0093\u00ad\u008bx\u00f4\u00b1\u00a4I#E\u0014\u00c8\u00eedX23l\u00af-\u00a7/\u00c2\u0082}\u008d@H\u00cd-\u00abKi\u00b1\u00bd\u00e3e\u0095\t\u00b4\u00a0\u008c\u00ce}\u009a\u00e6\u00d7\u00b4{\u0095\u0094\u00fd\u0003\u0087=\u00b6(\r\u008f\u00c1,!Uby\u00c9\u0098\f$:d\u00d2\u00da\u0095\u00b2\u00db\u0097Zn\u00b98L\u00f0\u00ed\u00be\u00ca\t\u00dd\n\u00edaE\u00ab\u0080\u00cc\u00ef\u00da\u0010\u001b\u00a4\r\u00bd\u00c3\u00919\u00c6J\u00b6\u00b9\u0095\u00c0\"\u00c2\u00bc \u0004\u00f9\u00f83\u00fct\u00a9\u008a\u008b\u0083\u0097o,\u00dc6\u00b3)I4eFI#\u00dd\u00da\u00fb\u0083\u00b0\u00805\u00ceS ]\u001eC\u0092\u00e5\u00bd\u00ac\OBFSTR\u00c1\u0016a\t=\u00e5``\u008e\u009b\u00ee\u001a\u0086\b\u00e1\u00cb\u00e0i\u0095gr6\u00c9\u0080K=\u000b\u00c8x\u00d6.R\u00d7\r\u00e4k)\u0019'\u008d\u00d1\u0094/@FsR\u0002\u00fa^\u00bb\u00f2m\u00e0\u000e\u001e\u00c1\u008a\u00b2\u00c4J\u00d3\u00ff\u0012\u00c0S\u00c3\u00fe\u0096r&DE\u001c\u00bc1\u0097\u00df\n\f\u001d\u00bc\u00f1{\u00a6\u00cb\u00f8.\u00cf\u00c1\u00db\u00bd;\"\t\u00bc'OBFSTR\u0000\u00e4\u00ce[=W\u00ec\u00f8RE2\u00fb\u00dcl\u00ec\u000b\u0001\u0018+.\u00ccU\u00d0)@\u008fC\u0019\u00f9%\u00c3\u009e\u0013N\u0081%DH\u00a8\u009f\u00bb,X\u001eu5@\u00eeS+\u00ed\u000b  #Rphm\u0088;\u0017\u00df\u00cc\u00e2\u0002E\u00d3\u00dd\u00c0*T\u00e5\u0094G\u00c1\u00eb\u0012M\u0001#\u00af{\u00f6W\u00b2 \u001cXV\u00cb\u008f\u00a9\u00a33*g\u0094$\u0085$bY\u00e6\u00fe\u00e3{h\u00dc\u0012\u00d5\u00fa9\u008c\u00f2\u00acJ\u00adp\u0018J\u00aa\t\u00c7\u00ab\u0016\u00ddJ\u000eP\u00dekO\u0080\u00eb1x\u00ecEY\u00d97\u0019Y\u0018}\u0011PrE\u00a7\u008fe\u00f7\u00c0\u0092\u00fdOK\u0080\u00d4\u008e#\u00b0Y\u00b9\u0012\u00b2+8\u001e\u00877\u00bb\u00aa\u00e0\u0000\u00ec\u00a7\u00c6\u00ab\u0089t\n\u00f0\u00db\u00c4$m\u00a4s\u00fd\u0007\u00e7\u00b1\u0087m\u00ce2Qx6\u001b\u009dxV*\u0084\u00d4\u00d0\u00f6\u0088\u00bc\u00de8F<\u0006!\u000f\u0081X\u00da\u00d8]\u00a388(\u00c5\u001e\u0012\u00d4\u00b9\u0012\u00ad\u00c0K\u00da\u00be\u0095sX\u0005\u00ad\u00de\u00ce\u008b\u00bc~|J\u00e1\u00aa\u00fa\u00f3\u0018R:\u0003\u00f0\u0004m\u009aq\u0018\u007f\u0018\u007f\u00e8A\b\u00b5Y\u00fah\u00d7\u008a`[\u0015\u008b\u00f5\u0018\u0002\u0097\u0001\u00de\u009a\u00fe\u007f\u0087\u00aaP\b\u009a\u001ba\u001d\u001c\u00de\u00bd\u00c8\b\u009dV\u00f2\u00ef U!\u00848t\u00f3i\u001e\u00fa\u0011\u00b4p1\u000f\u00cd\u00c3\u00fdD\u009e\u000bq\u009f\u00d7\u00ec\u009c\u0016V>o\u00e2\u0012\u0088 \u000b\u008c*Eyb\u00cc\u00bf\b\u00c6\u0090\u0091h\u0012\u001f\u008e\u0090\u00c3\u00a6\u00fe\nSv3\u009aw\u00b7&\u0099\u00fb\u00dbx \u00f6/\u0014co\u00bd\u00f4&\u00a4\u008a\u00b8Z\u0083\u007f\u0089\u009a\u0092E\u00db\u00ac\u0099&*\t\u0087\u00c7Ie|8\u00cf\u009d\u0010\u008c:\u00a2\u00ac\u00b7\u0017;\u00c2Y x\u008c\u0014%+~\u0010\u00f3\u00a7\u00d0\u00d7`\u00a8\u00d1\u0013\u0019\u00cc\u00c9W~M\u00ff\u001d8:\u0017\u0081b\u00e9l\u0010\u00e2\u0007|\n\u0014\u00fc\r\u00ff\u00cf\u00cb]\u00aa\r\u00ca}n\u0085\u0013\u00da\rrRS\u00a9\u00c5X\u0098\u00d4\u00a6\u00c4\u00ef\u009d(8\u00abD\u00e0c}\u00b83 \u00cf\u0013\u00c8F\u00b2n\u008b \u00fc\u00b86\u00a7\u00ed*\u00b5\u00a9wy\u0012\u00a9M~\u00fca:\u0098\u00fc\f\u001cO\u00a7\u008a9\u00dd\u00fe\u00dd)B\u00b3\u009ax\u00d9\u0082l\u00e1\u0087\u0096\u008a\u00d5\u00e48\u0003K\u00e2e\u00cf\u00829\u00d9>T=\u001cs?\u00fb\u00c0\n\u00e0\u008b#s\u00a7\u00ddm\u0096\u00e7\u00a7\u008eR\u00f1\u00f3T\u00cfl~\u00a44G\u008d\u0086\u00b00^\u00d7\u00db\u00ad\u0091je\u0010\u00e4\u00e4PN\u0017\u0000<\u00c7\u00c4\u00b9\u00bey18M y\u00cd\u000b\u00d2@)>\u00a0\u0086\u0089\u000e\u00ca\u00f0\t\u009amuV\u001c\u00d8o\u0082\u00fd\u00fa\u001f'qN\u00d0\u0080S\u0005\u00c2\u00971 \u00d5\u00e8^\u00e4W\ba\u008e(\u00d5Y\u0006Sg$\u00c0\u00b5A\u00c7y\u00e1\u00e0\u001f\u0080K\u008c\u0010F\u0004\u0014g\u001cZ\u00f9\u00134\u00ff\u00d9\u00c4\u00d5/V\u009d{\u00e3\u00a0\u00c3\u00c4l(\u0091\u00b2\u00f1\u00e3\u00c2\u00e9\u00b0\u0088\u00a2\u0088^L\u0093)\u00b2,{\u00d9\u009d\u00ee\u00a7u\u00acO\u00ac\u009cw\u00fa\u008e\u0003\u00a6#\u00d39\u00d1_\u0002W\u0081\u00ce \u00e6@MaZqg\u00a4\u00f6\u0083o\u00f822\u0093\u00ed\u00ff\u00ee\u00f2\u00c7\u00f1u\u00efv|\u00d2 \u00c9s\u00b5\u0080I\u0018bSO\u00e4g\u000b\u0098s\b\u00ac\u00c9\u00f7\u00c6Fz\u00fd\u00fb\u000b\u00da\u00a8\u008b\u00f5\u00d0X".length();
                        var14_11 = 24;
                        var13_12 = -1;
lbl25:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_12;
                            EnumHolder136 = var15_9.substring(ReflectionUtil156, ReflectionUtil156 + var14_11);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = MiddleClick.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "/eGPnL\u00a7\u0098]5!\u00f8\u0002I\u00e9\u00ee\u00f1^\t\u00f3\u00c8\u00ae\u00c9\u00fb\u008f\u00d9\u00d8\u0090\u0000\u009a6*b\u00dbs\u0097&\u0092\u0017\u00d7\u0016\u0096,\u00a3\u00b8\u00d3\u00b4\u00cd\u00f2h7\u00d9\u000f\u00e1g{\u0012\u00a8\u0002\u0080\u0019=x\u0005\u0010\u008e\u0093\u00bf\\n\u0082\u00des]\u0085\u00e1i\u00cc\u00f9\u00baH\u00aa\u00a92\u00f4\u0097\u009b\u0095\u00a4\u000bu\u00f6\t\u00af1\u00a7\u00ad\u00f2<\u0019\u00ee\u0091\u00a7d*\u00a3>uw\u0014\u007fq\u008e\u00c1\u00fb\u00b8\u000edJ\u000b\u0010\u00dc\u00b2\u009f\u00da\u00d3\u00b7\u00b3\u00a9f\u00e4/j\u009a\u00af\u008e\u00f0";
                            var17_10 = "/eGPnL\u00a7\u0098]5!\u00f8\u0002I\u00e9\u00ee\u00f1^\t\u00f3\u00c8\u00ae\u00c9\u00fb\u008f\u00d9\u00d8\u0090\u0000\u009a6*b\u00dbs\u0097&\u0092\u0017\u00d7\u0016\u0096,\u00a3\u00b8\u00d3\u00b4\u00cd\u00f2h7\u00d9\u000f\u00e1g{\u0012\u00a8\u0002\u0080\u0019=x\u0005\u0010\u008e\u0093\u00bf\\n\u0082\u00des]\u0085\u00e1i\u00cc\u00f9\u00baH\u00aa\u00a92\u00f4\u0097\u009b\u0095\u00a4\u000bu\u00f6\t\u00af1\u00a7\u00ad\u00f2<\u0019\u00ee\u0091\u00a7d*\u00a3>uw\u0014\u007fq\u008e\u00c1\u00fb\u00b8\u000edJ\u000b\u0010\u00dc\u00b2\u009f\u00da\u00d3\u00b7\u00b3\u00a9f\u00e4/j\u009a\u00af\u008e\u00f0".length();
                            var14_11 = 120;
                            var13_12 = -1;
lbl39:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_12;
                                EnumHolder136 = var15_9.substring(ReflectionUtil157, ReflectionUtil157 + var14_11);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_7[var16_8++] = MiddleClick.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_13 = var11_5.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                MiddleClick.d = var18_7;
                MiddleClick.e = new String[45];
                MiddleClick.m = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v10 = v10;
                    v10[var1_15] = (byte)(var20 << var1_15 * 8 >>> 56);
                }
                var0_14.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[25];
                var3_17 = 0;
                var4_18 = "\u00ad\u00878a]\u000e\u00ca\u00ad\u000e\u00c0\u00fd\u00ab\u00cb\u00c7\u008f\u00db\u00fc\u00c39U\u0002\u00d88\u00c3Lp\u009a.\u0019\u00f7X\u00bce%zj\u00d6it\u0003\u00bb7\u00bd\u00ce\u0095\u00a6\u00b6'[wn\u001b\u000f?;R\u00cd\u0085,\u00b3\u008f\u0088N\u00827Z\"\u00be\u0094\u00da0\u0089\u00c5\u0017\u00ea\u00fdq\u00c3\u00cc\u00a6N\u001a\u00a8S&\u00e5m\u009eL\u00a14`\u0005\u008coW\u00b9\u00dd\u00d8\u00f4\u00fb\u00880\u001cy\u00c9\u00ccD{\u000b`\u0019\u00eed\u000f\u00adNs\u00f6$\u00b8\u00ab!f<\u00d88\u00f0\u00d7\u00c2v\u00cd\u00ec\u00b8\u0095a\t\u00b7_\u00bdgs\u0088\u00dc*\u0006\u00b03\u0007\u00ac\u00d7\u00bd\u00a7\u00d2\u0088\u00af\u00ae\u00b0\u008fo\u00e1W/\u001c\u0003p\u00d4eDWY\u00ca\u00dc\u008ay\u001e\u009e\u0099\u0018\u00bb\u001e(\u00f2\u0083";
                var5_19 = "\u00ad\u00878a]\u000e\u00ca\u00ad\u000e\u00c0\u00fd\u00ab\u00cb\u00c7\u008f\u00db\u00fc\u00c39U\u0002\u00d88\u00c3Lp\u009a.\u0019\u00f7X\u00bce%zj\u00d6it\u0003\u00bb7\u00bd\u00ce\u0095\u00a6\u00b6'[wn\u001b\u000f?;R\u00cd\u0085,\u00b3\u008f\u0088N\u00827Z\"\u00be\u0094\u00da0\u0089\u00c5\u0017\u00ea\u00fdq\u00c3\u00cc\u00a6N\u001a\u00a8S&\u00e5m\u009eL\u00a14`\u0005\u008coW\u00b9\u00dd\u00d8\u00f4\u00fb\u00880\u001cy\u00c9\u00ccD{\u000b`\u0019\u00eed\u000f\u00adNs\u00f6$\u00b8\u00ab!f<\u00d88\u00f0\u00d7\u00c2v\u00cd\u00ec\u00b8\u0095a\t\u00b7_\u00bdgs\u0088\u00dc*\u0006\u00b03\u0007\u00ac\u00d7\u00bd\u00a7\u00d2\u0088\u00af\u00ae\u00b0\u008fo\u00e1W/\u001c\u0003p\u00d4eDWY\u00ca\u00dc\u008ay\u001e\u009e\u0099\u0018\u00bb\u001e(\u00f2\u0083".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v11 = var6_16;
                    v12 = var3_17++;
                    v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl83:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "\u008c\rT\u00e4?4m\u00ae\u00b4\u008a~\u00c5c\u00f1\u00006";
                    var5_19 = "\u008c\rT\u00e4?4m\u00ae\u00b4\u008a~\u00c5c\u00f1\u00006".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v11 = var6_16;
                        v12 = var3_17++;
                        v13 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[WatermarkWidget] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl96:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_20 < var5_19) ** continue;
                    break block21;
                    break;
                }
            }
            var8_22 = v13;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v15 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[WatermarkWidget] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl109:
                // 1 sources

                ** continue;
            }
        }
        MiddleClick.i = var6_16;
        MiddleClick.l = new Integer[25];
        9208877019684115220L ^ var20;
        var30_24 = new KProperty[11];
        7308413979976355672L ^ var20;
        3565670795774278259L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(MiddleClick.class, "onBlock", "getOnBlock()Lsu/catlean/EnumHolder05;", 0));
        6383030441653874492L ^ var20;
        6080899634524148694L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(MiddleClick.class, "onAir", "getOnAir()Lsu/catlean/EnumHolder05;", 0));
        3209051192423560685L ^ var20;
        4120709910977571189L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(MiddleClick.class, "onEntity", "getOnEntity()Lsu/catlean/EnumHolder05;", 0));
        5167189273747671326L ^ var20;
        1908868253688699903L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(MiddleClick.class, "onFlying", "getOnFlying()Lsu/catlean/EnumHolder05;", 0));
        2898686921327753248L ^ var20;
        2507192387153127758L ^ var20;
        var30_24[4] = Reflection.property1(new PropertyReference1Impl(MiddleClick.class, "silent", "getSilent()Z", 0));
        2229685246241291518L ^ var20;
        7713492689413510194L ^ var20;
        var30_24[5] = Reflection.property1(new PropertyReference1Impl(MiddleClick.class, "inventory", "getInventory()Z", 0));
        5472859370090468486L ^ var20;
        3420420343545896912L ^ var20;
        4374490952582344766L ^ var20;
        var30_24[6] = Reflection.property1(new PropertyReference1Impl(MiddleClick.class, "swapDelay", "getSwapDelay()I", 0));
        1532232971466978206L ^ var20;
        4135455096239586684L ^ var20;
        9181476388857634569L ^ var20;
        var30_24[7] = Reflection.property1(new PropertyReference1Impl(MiddleClick.class, "antiWaste", "getAntiWaste()Z", 0));
        1260413723247911585L ^ var20;
        5943512937676288931L ^ var20;
        6388645092187597914L ^ var20;
        var30_24[8] = Reflection.property1(new PropertyReference1Impl(MiddleClick.class, "durability", "getDurability()I", 0));
        3458858690613643007L ^ var20;
        4103089401207215647L ^ var20;
        6512318706358013811L ^ var20;
        var30_24[9] = Reflection.property1(new PropertyReference1Impl(MiddleClick.class, "xpFactor", "getXpFactor()I", 0));
        2587893056043532834L ^ var20;
        1386941829434939175L ^ var20;
        8548527313791163071L ^ var20;
        var30_24[10] = Reflection.property1(new PropertyReference1Impl(MiddleClick.class, "pearlOnRelease", "getPearlOnRelease()Z", 0));
        MiddleClick.b = var30_24;
        MiddleClick.g = new MiddleClick(var24_2);
        2691599821888796499L ^ var20;
        8474518284792847261L ^ var20;
        MiddleClick.n = SettingFactory.M((ModuleApi)MiddleClick.g, "HighJump-block", EnumHolder05.XP, null, null, 12, null, var26_3);
        1658021947186529769L ^ var20;
        2137320714653787644L ^ var20;
        MiddleClick.A = SettingFactory.M((ModuleApi)MiddleClick.g, "HighJump-air", EnumHolder05.PEARL, null, null, 12, null, var26_3);
        2730066435904459120L ^ var20;
        2137320714653787644L ^ var20;
        MiddleClick.u = SettingFactory.M((ModuleApi)MiddleClick.g, "HighJump-entity", EnumHolder05.FRIEND, null, null, 12, null, var26_3);
        1540465082119246304L ^ var20;
        2137320714653787644L ^ var20;
        MiddleClick.R = SettingFactory.M((ModuleApi)MiddleClick.g, "HighJump-elytra", EnumHolder05.FIREWORK, null, null, 12, null, var26_3);
        6225701695286912256L ^ var20;
        2137320714653787644L ^ var20;
        MiddleClick.k = SettingFactory.R(MiddleClick.g, "silent", true, null, null, 12, var28_4, null);
        1864186741618075580L ^ var20;
        2137320714653787644L ^ var20;
        MiddleClick.K = SettingFactory.R(MiddleClick.g, "inventory", true, null, null, 12, var28_4, null);
        260646657268410868L ^ var20;
        138967161297696523L ^ var20;
        2572949345307136737L ^ var20;
        6525501910506482485L ^ var20;
        MiddleClick.x = SettingFactory.o(MiddleClick.g, "swap-delay", 100, new IntRange(0, 1000), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, P(), ()Ljava/lang/Boolean;)(), 8, null);
        5232210497806572409L ^ var20;
        2137320714653787644L ^ var20;
        MiddleClick.C = SettingFactory.R(MiddleClick.g, "anti-waste", true, null, null, 12, var28_4, null);
        4259864560665465708L ^ var20;
        5103877717433640662L ^ var20;
        1192196160819241906L ^ var20;
        6400670636625941200L ^ var20;
        MiddleClick.v = SettingFactory.o(MiddleClick.g, "stop-HighJump", 90, new IntRange(0, 100), var22Fixall, null, null, 24, null);
        8115940328554640102L ^ var20;
        8900775679518422499L ^ var20;
        9038170653133785949L ^ var20;
        MiddleClick.I = SettingFactory.o(MiddleClick.g, "xp-factor", 1, new IntRange(1, 16), var22Fixall, null, null, 24, null);
        4462899838032856744L ^ var20;
        2137320714653787644L ^ var20;
        MiddleClick.X = SettingFactory.R(MiddleClick.g, "pearl-HighJump-release", true, null, null, 12, var28_4, null);
        MiddleClick.y = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x338B;
        if (e[n11] == null) {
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
                throw new RuntimeException("su/catlean/MiddleClick", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            MiddleClick.e[n11] = MiddleClick.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MiddleClick.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MiddleClick" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3DE7;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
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
                throw new RuntimeException("su/catlean/MiddleClick", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MiddleClick.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = MiddleClick.b(n10, l10);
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
            throw new RuntimeException("su/catlean/MiddleClick" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MiddleClick.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MiddleClick.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

