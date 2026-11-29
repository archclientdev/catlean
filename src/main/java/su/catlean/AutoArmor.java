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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ArmorData;
import su.catlean.ItemUtil;
import su.catlean.ItemUtil05;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionUtil98;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder110;
import su.catlean.Mc;
import su.catlean.EnumHolder141;
import su.catlean.LambdaFn29;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AutoArmor
extends ModuleBase {
    @NotNull
    public static final AutoArmor J;
    static final KProperty[] X;
    @NotNull
    private static final LambdaFn41 N;
    @NotNull
    private static final LambdaFn41 d;
    @NotNull
    private static final LambdaFn41 m;
    @NotNull
    private static final LambdaFn41 z;
    @NotNull
    private static final LambdaFn41 n;
    @NotNull
    private static final LambdaFn29 w;
    @NotNull
    private static final BooleanSetting M;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final BooleanSetting f;
    @NotNull
    private static final BooleanSetting Y;
    @NotNull
    private static final BooleanSetting L;
    @NotNull
    private static n A;
    @NotNull
    private static n t;
    @NotNull
    private static final List g;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map i;
    private static final long[] k;
    private static final Integer[] l;
    private static final Map o;

    private AutoArmor(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5F9747A35750L;
        super(l11, (String)((Object)AutoArmor.b("b", (int)24878, (long)(0x10DBB0E8E613B0A4L ^ l10))), CategoryRegistry.b(), null, 4, null);
    }

    private final EnumHolder110 h(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x81594A8F9DBL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder110)((Object)N.k((short)n10, this, X[0], (short)n11, n12));
    }

    private final EnumHolder110 U(long l10, byte by2) {
        long l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ b;
        long l12 = l11 ^ 0x70D17EFEEA1FL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (EnumHolder110)((Object)d.k((short)n10, this, X[1], (short)n11, n12));
    }

    private final EnumHolder110 i(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6EC1AA7006L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder110)((Object)m.k((short)n10, this, X[WatermarkWidget], (short)n11, n12));
    }

    private final EnumHolder110 W(long l10, short s10) {
        long l11 = (l10 << 16 | (long)s10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x6E9D5073CB54L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (EnumHolder110)((Object)z.k((short)n10, this, X[3], (short)n11, n12));
    }

    private final EnumHolder141 V(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x48C63A5BFF12L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder141)((Object)n.k((short)n10, this, X[4], (short)n11, n12));
    }

    private final int J(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3A97A05841B6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)w.k((short)n10, this, X[5], (short)n11, n12)).intValue();
    }

    private final boolean A(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x110D74C4E0E6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)M.k((short)n10, this, X[AutoArmor.c("g", (int)9106, (long)(0x1FC622B98917B796L ^ l10))], (short)n11, n12);
    }

    private final boolean f(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5E0016CF451L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, X[AutoArmor.c("g", (int)11186, (long)(0x2410B57C85532B11L ^ l10))], (short)n11, n12);
    }

    private final boolean I(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x342ACA3FEDC7L;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 48);
        int n15 = (int)(l11 << 32 >>> 32);
        return (Boolean)f.k((short)n13, this, X[AutoArmor.c("g", (int)18901, (long)(0x592E363D72D450FFL ^ l10))], (short)n14, n15);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6445D1B77996L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)Y.k((short)n10, this, X[AutoArmor.c("g", (int)11366, (long)(0x270EA4834C56211FL ^ l10))], (short)n11, n12);
    }

    private final boolean j(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x31660EDBBB15L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)L.k((short)n10, this, X[AutoArmor.c("g", (int)14729, (long)(0x78241D35F4D2766DL ^ l10))], (short)n11, n12);
    }

    @NotNull
    public final n K() {
        return A;
    }

    public final void k(@NotNull n n10, long a10) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(n10, (String)((Object)AutoArmor.b("b", (int)23417, (long)(0x707E70F24EB83CBFL ^ a10))));
        A = n10;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow(priority=-10)
    private final void E(PlayerUpdateEvent var1Fixall) {
        block77: {
            block78: {
                block76: {
                    block75: {
                        EnumHolder135 = var2_2 = AutoArmor.b ^ 135083380203133L;
                        var4_3 = EnumHolder135 ^ 120850432908718L;
                        var6_4 = EnumHolder135 ^ 133374556051381L;
                        var8_5 = EnumHolder135 ^ 23554836660617L;
                        Proxy = EnumHolder135 ^ 87390335184253L;
                        var10_6 = (int)(Proxy >>> 48);
                        var11_7 = (int)(Proxy << 16 >>> 48);
                        var12_8 = (int)(Proxy << 32 >>> 32);
                        ShaderManager = EnumHolder135 ^ 34978343957548L;
                        var13_9 = (int)(ShaderManager >>> 32);
                        var14_10 = ShaderManager << 32 >>> 32;
                        Internal36 = EnumHolder135 ^ 81927000463260L;
                        var16_11 = (int)(Internal36 >>> 32);
                        var17_12 = Internal36 << 32 >>> 32;
                        var19_13 = EnumHolder135 ^ 15963318796056L;
                        var21_14 = EnumHolder135 ^ 140246115407542L;
                        var23_15 = EnumHolder135 ^ 126151805299990L;
                        var25_16 = EnumHolder135 ^ 51103083752084L;
                        ReflectionUtil156 = EnumHolder135 ^ 87133571463343L;
                        var27_17 = ReflectionUtil156 >>> 8;
                        var29_18 = (int)(ReflectionUtil156 << 56 >>> 56);
                        var30_19 = EnumHolder135 ^ 98023318637638L;
                        var32_20 = EnumHolder135 ^ 85536970529009L;
                        var34_21 = EnumHolder135 ^ 85125144687495L;
                        EnumHolder136 = EnumHolder135 ^ 136345547522407L;
                        var36_22 = (int)(EnumHolder136 >>> 32);
                        var37_23 = (int)(EnumHolder136 << 32 >>> 48);
                        var38_24 = (int)(EnumHolder136 << 48 >>> 48);
                        var39_25 = EnumHolder135 ^ 111203496426544L;
                        var41_26 = EnumHolder135 ^ 87164051731368L;
                        EnumHolder137 = EnumHolder135 ^ 16710136753316L;
                        var43_27 = (int)(EnumHolder137 >>> 32);
                        var44_28 = (int)(EnumHolder137 << 32 >>> 48);
                        var45_29 = (int)(EnumHolder137 << 48 >>> 48);
                        var46_30 = EnumHolder135 ^ 134405486491648L;
                        ReflectionUtil157 = EnumHolder135 ^ 29198164590848L;
                        var48_31 = (int)(ReflectionUtil157 >>> 48);
                        var49_32 = ReflectionUtil157 << 16 >>> 16;
                        var55_33 = ReflectionInterop.a("A", (long)-2393420462776159411L, (long)var2_2);
                        try {
                            try {
                                try {
                                    try {
                                        if (Mc.H((short)((short)var10_6), (short)((short)var11_7), (int)var12_8).currentScreen == null) break block75;
                                        RenderUtil08 = this.f(var32_20);
                                        if (var55_33 != null) break block76;
                                    }
                                    catch (NoWhenBranchMatchedException ItemUtil10) {
                                        throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-2414249817326536569L, (long)var2_2);
                                    }
                                    if (!RenderUtil08) break block75;
                                }
                                catch (NoWhenBranchMatchedException v10) {
                                    throw ReflectionInterop.a("A", (Object)v10, (long)-2414249817326536569L, (long)var2_2);
                                }
                                RenderUtil08 = Mc.H((short)((short)var10_6), (short)((short)var11_7), (int)var12_8).currentScreen instanceof ChatScreen;
                                if (var55_33 != null) break block76;
                            }
                            catch (NoWhenBranchMatchedException v11) {
                                throw ReflectionInterop.a("A", (Object)v11, (long)-2414249817326536569L, (long)var2_2);
                            }
                            if (RenderUtil08) break block75;
                        }
                        catch (NoWhenBranchMatchedException v12) {
                            throw ReflectionInterop.a("A", (Object)v12, (long)-2414249817326536569L, (long)var2_2);
                        }
                        return;
                    }
                    RenderUtil08 = AutoArmor.A.s(var46_30, this.J(var23_15));
                }
                if (!RenderUtil08) {
                    return;
                }
                var56_34 = AutoArmor.g;
                var57_37 = false;
                for (Object var59_43 : var56_34) {
                    var60_45 = (ArmorData)var59_43;
                    var61_46 = false;
                    try {
                        var60_45.O(var19_13);
                        if (var55_33 == null && var55_33 == null) continue;
                        break;
                    }
                    catch (NoWhenBranchMatchedException v13) {
                        throw ReflectionInterop.a("A", (Object)v13, (long)-2414249817326536569L, (long)var2_2);
                    }
                }
                try {
                    try {
                        try {
                            try {
                                v14 = Mc.f((long)var4_3).age % AutoArmor.c("g", (int)14729, (long)(8657047211993391105L ^ var2_2));
                                if (var55_33 != null) break block77;
                                if (v14 != 0) break block78;
                            }
                            catch (NoWhenBranchMatchedException v15) {
                                throw ReflectionInterop.a("A", (Object)v15, (long)-2414249817326536569L, (long)var2_2);
                            }
                            v14 = (int)this.j(var6_4);
                            if (var55_33 != null) break block77;
                        }
                        catch (NoWhenBranchMatchedException v16) {
                            throw ReflectionInterop.a("A", (Object)v16, (long)-2414249817326536569L, (long)var2_2);
                        }
                        if (v14 == 0) break block78;
                    }
                    catch (NoWhenBranchMatchedException v17) {
                        throw ReflectionInterop.a("A", (Object)v17, (long)-2414249817326536569L, (long)var2_2);
                    }
                    EntityUtil17.K(5, 0, SlotActionType.QUICK_MOVE, true, var13_9, var14_10);
                    AutoArmor.t.S(var41_26);
                }
                catch (NoWhenBranchMatchedException v18) {
                    throw ReflectionInterop.a("A", (Object)v18, (long)-2414249817326536569L, (long)var2_2);
                }
            }
            v14 = 0;
        }
        var56_35 = v14;
        block67: while (true) {
            v19 = var56_35;
            block68: while (v19 < AutoArmor.c("g", (int)32244, (long)(441796312393229431L ^ var2_2))) {
                block79: {
                    Intrinsics.checkNotNullExpressionValue(Mc.f(var4_3).getInventory().getStack(var56_35), (String)AutoArmor.b("b", (int)21306, (long)(7171232062426386736L ^ var2_2)));
                    var58_41 = this.Y(var8_5, var57_38);
                    try {
                        if (var55_33 != null) continue block67;
                        if (var58_41 <= 0) break block79;
                    }
                    catch (NoWhenBranchMatchedException v20) {
                        throw ReflectionInterop.a("A", (Object)v20, (long)-2414249817326536569L, (long)var2_2);
                    }
                    var59_43 = AutoArmor.g.iterator();
                    block69: while (true) {
                        v21 = var59_43.hasNext();
                        while (v21 != 0) {
                            block83: {
                                block82: {
                                    block81: {
                                        block80: {
                                            var60_45 = (ArmorData)var59_43.next();
                                            v19 = (int)this.j(var6_4);
                                            if (var55_33 != null) continue block68;
                                            try {
                                                try {
                                                    if (var55_33 != null) break block80;
                                                    if (v19 == 0) break block81;
                                                }
                                                catch (NoWhenBranchMatchedException v22) {
                                                    throw ReflectionInterop.a("A", (Object)v22, (long)-2414249817326536569L, (long)var2_2);
                                                }
                                                v23 = AutoArmor.t.s(var46_30, 1);
                                            }
                                            catch (NoWhenBranchMatchedException v24) {
                                                throw ReflectionInterop.a("A", (Object)v24, (long)-2414249817326536569L, (long)var2_2);
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    if (v23) break block81;
                                                    v25 = var60_45.f();
                                                    if (var55_33 != null) break block82;
                                                }
                                                catch (NoWhenBranchMatchedException v26) {
                                                    throw ReflectionInterop.a("A", (Object)v26, (long)-2414249817326536569L, (long)var2_2);
                                                }
                                                if (v25 != EquipmentSlot.HEAD) break block81;
                                            }
                                            catch (NoWhenBranchMatchedException v27) {
                                                throw ReflectionInterop.a("A", (Object)v27, (long)-2414249817326536569L, (long)var2_2);
                                            }
                                            if (var55_33 == null) continue block69;
                                        }
                                        catch (NoWhenBranchMatchedException v28) {
                                            throw ReflectionInterop.a("A", (Object)v28, (long)-2414249817326536569L, (long)var2_2);
                                        }
                                    }
                                    v25 = var60_45.f();
                                }
                                try {
                                    v29 = ItemUtil05.H(var34_21, var57_38) != false ? this.M(var27_17, var57_38, (byte)var29_18) : EquipmentSlot.CHEST;
                                }
                                catch (NoWhenBranchMatchedException v30) {
                                    throw ReflectionInterop.a("A", (Object)v30, (long)-2414249817326536569L, (long)var2_2);
                                }
                                if (v25 != v29) continue block69;
                                try {
                                    v21 = var58_41;
                                    v31 = var60_45.r();
                                    if (var55_33 != null) break block83;
                                    if (v21 <= v31) continue block69;
                                }
                                catch (NoWhenBranchMatchedException v32) {
                                    throw ReflectionInterop.a("A", (Object)v32, (long)-2414249817326536569L, (long)var2_2);
                                }
                                v21 = var58_41;
                                if (var55_33 != null) continue;
                                v31 = var60_45.R();
                            }
                            if (v21 <= v31) continue block69;
                            var60_45.j(var56_35);
                            var60_45.l(var58_41);
                            if (var55_33 != null) break block69;
                            continue block69;
                        }
                        break;
                    }
                }
                ++var56_35;
                if (var55_33 == null) continue block67;
            }
            break;
        }
        for (ArmorData var57_39 : AutoArmor.g) {
            v33 = var58_42 = var57_39.t();
            v34 = -1;
            while (v33 != v34) {
                block95: {
                    block88: {
                        block93: {
                            block94: {
                                block96: {
                                    block92: {
                                        block91: {
                                            block89: {
                                                block90: {
                                                    block86: {
                                                        block84: {
                                                            v33 = var57_39.r();
                                                            v34 = -1;
                                                            if (var55_33 != null) continue;
                                                            try {
                                                                try {
                                                                    block85: {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (var55_33 != null) break block84;
                                                                                    if (v33 == v34) break block85;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v35) {
                                                                                    throw ReflectionInterop.a("A", (Object)v35, (long)-2414249817326536569L, (long)var2_2);
                                                                                }
                                                                                v36 /* !! */  = (int)this.A(var30_19);
                                                                                if (var55_33 != null) break block86;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v37) {
                                                                                throw ReflectionInterop.a("A", (Object)v37, (long)-2414249817326536569L, (long)var2_2);
                                                                            }
                                                                            if (v36 /* !! */  == 0) {
                                                                            }
                                                                            ** GOTO lbl243
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v38) {
                                                                            throw ReflectionInterop.a("A", (Object)v38, (long)-2414249817326536569L, (long)var2_2);
                                                                        }
                                                                    }
                                                                    v36 /* !! */  = var58_42;
                                                                    if (var55_33 != null) break block86;
                                                                }
                                                                catch (NoWhenBranchMatchedException v39) {
                                                                    throw ReflectionInterop.a("A", (Object)v39, (long)-2414249817326536569L, (long)var2_2);
                                                                }
                                                                v40 = AutoArmor.c("g", (int)11366, (long)(2814448534832444912L ^ var2_2));
                                                            }
                                                            catch (NoWhenBranchMatchedException v41) {
                                                                throw ReflectionInterop.a("A", (Object)v41, (long)-2414249817326536569L, (long)var2_2);
                                                            }
                                                        }
                                                        try {
                                                            block87: {
                                                                try {
                                                                    if (v36 /* !! */  >= v40) break block87;
                                                                    ItemUtil.I.T(var21_14, var58_42);
                                                                    EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)var48_31, (int)AutoArmor.c("g", (int)9106, (long)(2289549851152382473L ^ var2_2)), var49_32, null);
                                                                    VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), var39_25);
                                                                    ItemUtil.I.q(var25_16);
                                                                    if (var55_33 == null) break block88;
                                                                }
                                                                catch (NoWhenBranchMatchedException v42) {
                                                                    throw ReflectionInterop.a("A", (Object)v42, (long)-2414249817326536569L, (long)var2_2);
                                                                }
                                                            }
                                                            v36 /* !! */  = (int)MovementEngine.v.Y(var43_27, (short)var44_28, (short)var45_29);
                                                        }
                                                        catch (NoWhenBranchMatchedException v43) {
                                                            throw ReflectionInterop.a("A", (Object)v43, (long)-2414249817326536569L, (long)var2_2);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                if (var55_33 != null) break block89;
                                                                if (v36 /* !! */  == 0) break block90;
                                                            }
                                                            catch (NoWhenBranchMatchedException v44) {
                                                                throw ReflectionInterop.a("A", (Object)v44, (long)-2414249817326536569L, (long)var2_2);
                                                            }
                                                            v36 /* !! */  = (int)this.I(var36_22, var37_23, var38_24);
                                                            if (var55_33 != null) break block89;
                                                        }
                                                        catch (NoWhenBranchMatchedException v45) {
                                                            throw ReflectionInterop.a("A", (Object)v45, (long)-2414249817326536569L, (long)var2_2);
                                                        }
                                                        if (v36 /* !! */  == 0) break block90;
                                                    }
                                                    catch (NoWhenBranchMatchedException v46) {
                                                        throw ReflectionInterop.a("A", (Object)v46, (long)-2414249817326536569L, (long)var2_2);
                                                    }
                                                    return;
                                                }
                                                v36 /* !! */  = var58_42;
                                            }
                                            try {
                                                try {
                                                    v47 /* !! */  = AutoArmor.c("g", (int)11366, (long)(2814448534832444912L ^ var2_2));
                                                    if (var55_33 != null) break block91;
                                                    if (v36 /* !! */  >= v47 /* !! */ ) break block92;
                                                }
                                                catch (NoWhenBranchMatchedException v48) {
                                                    throw ReflectionInterop.a("A", (Object)v48, (long)-2414249817326536569L, (long)var2_2);
                                                }
                                                v36 /* !! */  = (int)AutoArmor.c("g", (int)32244, (long)(441796312393229431L ^ var2_2));
                                                v47 /* !! */  = (CallSite)var58_42;
                                            }
                                            catch (NoWhenBranchMatchedException v49) {
                                                throw ReflectionInterop.a("A", (Object)v49, (long)-2414249817326536569L, (long)var2_2);
                                            }
                                        }
                                        v50 = v36 /* !! */  + v47 /* !! */ ;
                                        break block96;
                                    }
                                    v50 = var58_42;
                                }
                                var59_44 = v50;
                                try {
                                    try {
                                        EntityUtil17.G(var59_44, 0, var16_11, null, false, (int)AutoArmor.c("g", (int)13788, (long)(7167551046112177225L ^ var2_2)), var17_12, null);
                                        v51 = var57_39.F() - AutoArmor.c("g", (int)14816, (long)(5283350022276833405L ^ var2_2)) + (AutoArmor.c("g", (int)9137, (long)(1263688179538688545L ^ var2_2)) - var57_39.F()) * WatermarkWidget;
                                        v52 = 0;
                                        v53 = null;
                                        v54 = var57_39.r();
                                        if (var55_33 != null) break block93;
                                        if (v54 != -1 != 0) break block94;
                                    }
                                    catch (NoWhenBranchMatchedException v55) {
                                        throw ReflectionInterop.a("A", (Object)v55, (long)-2414249817326536569L, (long)var2_2);
                                    }
                                    v54 = true;
                                    break block93;
                                }
                                catch (NoWhenBranchMatchedException v56) {
                                    throw ReflectionInterop.a("A", (Object)v56, (long)-2414249817326536569L, (long)var2_2);
                                }
                            }
                            v54 = false;
                        }
                        var51_47 = null;
                        var52_48 = AutoArmor.c("g", (int)9106, (long)(2289549851152382473L ^ var2_2));
                        var53_49 = v54;
                        var54_50 = v53;
                        try {
                            try {
                                EntityUtil17.G(v51, v52, var16_11, var54_50, var53_49, (int)var52_48, var17_12, var51_47);
                                if (var55_33 != null) break block95;
                                if (var57_39.r() == -1) break block88;
                            }
                            catch (NoWhenBranchMatchedException v57) {
                                throw ReflectionInterop.a("A", (Object)v57, (long)-2414249817326536569L, (long)var2_2);
                            }
                            EntityUtil17.G(var59_44, 0, var16_11, null, true, (int)AutoArmor.c("g", (int)9106, (long)(2289549851152382473L ^ var2_2)), var17_12, null);
                        }
                        catch (NoWhenBranchMatchedException v58) {
                            throw ReflectionInterop.a("A", (Object)v58, (long)-2414249817326536569L, (long)var2_2);
                        }
                    }
                    AutoArmor.A.S(var41_26);
                }
                return;
            }
        }
    }

    /*
     * Exception decompiling
     */
    private final int Y(long var1Fixall, ItemStack var3_2) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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

    private final EquipmentSlot M(long l10, ItemStack itemStack, byte by2) {
        EquipmentSlot equipmentSlot;
        block13: {
            int n10;
            block11: {
                CallSite callSite;
                long l11;
                block12: {
                    l11 = (l10 << 8 | (long)by2 << 56 >>> 56) ^ b;
                    callSite = ReflectionInterop.a("A", (long)7475681883150207547L, (long)l11);
                    try {
                        try {
                            n10 = itemStack.contains(DataComponentTypes.GLIDER);
                            if (callSite != null) break block11;
                            if (n10 == 0) break block12;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7424453643427742193L, (long)l11);
                        }
                        return EquipmentSlot.CHEST;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7424453643427742193L, (long)l11);
                    }
                }
                try {
                    Object object = itemStack.get(DataComponentTypes.EQUIPPABLE);
                    Intrinsics.checkNotNull(object);
                    equipmentSlot = ((EquippableComponent)object).slot();
                    if (callSite != null) break block13;
                    n10 = equipmentSlot.getEntitySlotId();
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw ReflectionInterop.a("A", (Object)noWhenBranchMatchedException, (long)7424453643427742193L, (long)l11);
                }
            }
            switch (n10) {
                case 0: {
                    equipmentSlot = EquipmentSlot.FEET;
                    break;
                }
                case 1: {
                    equipmentSlot = EquipmentSlot.LEGS;
                    break;
                }
                case WatermarkWidget: {
                    equipmentSlot = EquipmentSlot.CHEST;
                    break;
                }
                default: {
                    equipmentSlot = EquipmentSlot.HEAD;
                }
            }
        }
        return equipmentSlot;
    }

    public static final int N(int a10, char a11, AutoArmor $this, short a12, ItemStack stack) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x7E5C6687E50AL;
        return $this.Y(l11, stack);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoArmor.b = KeyCombiner.a(857530771249794043L, 3800509767674566253L, MethodHandles.lookup().lookupClass()).a(231857674553090L);
                        EnumHolder135 = var20 = AutoArmor.b ^ 127978715001039L;
                        var22Fixall = EnumHolder135 ^ 134242944229232L;
                        var24_2 = EnumHolder135 ^ 137635221011683L;
                        Proxy = EnumHolder135 ^ 101684182364124L;
                        var26_3 = (int)(Proxy >>> 32);
                        var27_4 = (int)(Proxy << 32 >>> 32);
                        var28_5 = EnumHolder135 ^ 122448507131461L;
                        ShaderManager = EnumHolder135 ^ 70461279027314L;
                        var30_6 = (int)(ShaderManager >>> 48);
                        var31_7 = (int)(ShaderManager << 16 >>> 32);
                        var32_8 = (int)(ShaderManager << 48 >>> 48);
                        var33_9 = EnumHolder135 ^ 102732299145654L;
                        AutoArmor.i = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_11] = (byte)(var20 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_12 = new String[40];
                        var16_13 = 0;
                        var15_14 = "\u009b\u0094Z<M\u00b6\u00ae\u00a7O\u00b9\u00e6\u0099\u0001\u00a0\u00a9\u0014\u00eb\u00d9m;W{\u0013@\u00868\r\u0015\u00af\u00e7\u00f5\u00b34\u00d4\u00d5\u00a7\u0092V\u0092PZ\u00eb\u00c0mo\u0001\u00c5\u00de \u00f0\u00e0:\u00cd0+\u00baVk\u00c2\u00ba|#Z\u0088\r\u0011\u009dm\u00c5r\u001cV\u00fb\u0018\u00cf\u00de\u00ae\u00fd.\u0088.\u0010\u0016S\u00cc\u00ea}\u0014\u00ed\u008a\u00b9\u0019\u009a\u00da\u00a5\u0092\b< 'g\u000e\u00b6b\u00ae\u00b6\u0084\u00bd\u0000\u0098[0\u00ad\u00a9\u00e347N\u000e\u0083\u0015\u00db\u008b\u00a0\u00e4\u00d0*(\u0094\u00c7\u00be \u00a3\u0012\u00f5f\u0098Z\u0098\u0000\u009dat\u0087\u008f`e\u001f\u0086\u00f5\u00c4a\u009d\u0088\u00d6\u00bbc!\u0004\u00fc\u008c\u000fE<\u0010\nh\u009a\u0016\u00b0\u00d1\u00de\u00d2\\\u0090\u00f0\u009fqk\u007f\u00bc `.\u0095\u0016d\u00c6a\u00dd\u0099\u00ac\u00b0R\u0093\n\"\u00b7\u0097\u00f1r\u001c|\u00c2\u00ca\u0014\u00b7\u0011\u00d3\u00c6\u00e6\u00c7\u00b6\u00a5\u0010\u00ef\u00bb|\u0006\u00fc\u0094M\u001d%\u00ba\u00ec@\u00da?\u0087: c\u00d6\u00ed\u00c7\u0082\u00d5Nx\u0094a\u00afs\u00b9\u00d4\u00c2S\u00be\u00f1\u00d5#\u00e5#n\u00da\u0005N7r\u00dd\u00e9s0(\u00cc\u008b\u00d4\u001d\u0095v\u00a6\u008f\u00daR\u00fa\u0012\u00db\u0015:\u00ca\u0081\u00cd\u00cc\u00e0\u0081\u0085\u0080n\u00a4\u0004\u00e8\u001fN\u00d0\u00a6 T\u001e-\u0091\u00f7\bq7(\u00df\u0016\u0010\u0097>\u0006\"M\u00e6\u00ce\u00ef!\u0002\u0011\u00d7%}~\u008bmXFbFr\u00a1b\u00ec\u00e3C\u000b\u00d2\u00ab$\u0086Q\u0081\u00fb\u00a62@\u000e@\u00af\u008fq\u001b\u008b\u00a6)\u0093\u0010\u0092\u00ef\u00f9\u0094\u00da\u001aC\b\u00bc\u00f03\u00c43\"+\u008b\u008b1\u001e\u00d5L\u009c\u00b8[\u00e0\u0097M\u000b\u0000\u00f9\u00b2\u00ec\u00a6-\u0004rW\u00ae\u00cf\u00a3\u00d7^\u00de\n!F\u0011\u00dfv\u00e5\u009a\\\u00fd8\\\u00dd\u0080\u0007\u00c2\u00bc\u00efJ\u00a0\u00b6\u00ca\u00fd\u00df\u00f78\u00f5\u00e90\u00e0.N\r2\u00fed\u0093Q\u00d31\u00de\u008d\u008e\f\u001f\u0012\u00ea\u00ef\u00c9)\u00b6\u0089\u00eb\u00ael\u00a1\u00e6\u00e0\u0092\u00a7\u00a4aX\"\u0005\u00e5\u00d38\u0016\u0099H'LS^\u00f3\u0014\u0090\u000e'\t\u0007T\u00ff\u00e72\u00a8\u00c6\u00ec\u0017\u00d3\u00fa\u00bf\u00aao\u00ae\u00fe\u00a4\u0010\u00f9\u00f2!]\u008c+O|G'\u00b9\u00f8\u009e])\u00c1\u00ac!\u0011I\u00ac\u00ae\u00bb\n\u00f0\u0010.\u00d9v\u0080\u0099\u00d1g\u0098\u00e1H\u0010{I\u0099\u008f\u0081\u0010wdJu0\u00b8,\u00c8\u0000\u0097\u001f\u00aa&\u00aa\u00b8\u001e \u00def\u00d2-\u00ff\u00052\u00c9\u0011\u0015S\u00f7d\u00cc\u00e2\u00f4Dk7a\u00f7oJP5C\u00a5\u00b6\u0093v\u00d4\u0007\u0010\u00e2Is\u0000^l\u0016\u00f5)h\u00f0x\u00ac\u00a7\u00ca- 6;\u00cc,/>\u00cf7\u0081\u00b9 \u001a\u001b~\u00a0S\u00ef\u0017>D\u0002&D\u00f9\u00d6o\u00cd\u00b6(\u00f5k\u00a4\u0010\u0005!\u00c0\u00b6\u00bbX\u008a\u0017P\u00a7v+\u001f\u00b2\u0003\t\u0010K\u00a7h\u0090\u0092\u0005)\u00d12E[\u0000+\u00e5\u00e7R \u00da\u00e5x\u00ca\u00aa&,\u00873\u0096\u0087\u00f8\u001c\u0006\u00c7\u0005|\u00b5\u00d3\u00f9tq\u00eb\u00b0f\u00a8\u00b7\u00a8\u000f\u0098\u00d4\u00ef \u00ea\u00ce+(Y\u008d\u0081k}nM\u008fS\u0091\u00af\u00ca%i\u0013\u008a\u00b8\u00d2\u00e8!M\u0014\u00e58F\u00ddv]8\u00c1\u00cd{g`7\u00ecie\u001d\u0093b\u0006\u00fe\t\u00e2\u00c8^\u00acE\u00e8\u00a9p\u009ck\u008e\u00e1B\u00d6@\u0093\u009a\u00baq\rC\u0002\u000e\u00cer\u0081\u0080\u00ff\u00beQ\u0013\u00a7\u0014(\u00d3\u00cd\u0001\u00a1\u00a7vC\u0010r\u00c3?\u0093\u00e4\u0082V\u0010\u00f4\u001f\u000e\u0097\u00f0\u00ea\u00aa\u00d3\u0010mw\u001fy\u00945\u008d\u00c3\u00ab\u00dbeL\u0083\u008e\u0015\u00d4 \u00c8\u00e8\u001a{\u0001\u0005k\u00adZ\u008e\u00a5\u00d1\u00c7\u00dbm\u00d7AH\u00e7\u00f2\u0087\u00b1\u00f5\u00cb\u00fb\u00ca\u0090\u001f_\u00da\u00cc*\u0018\u008f\u00d0\u008f\u00c2(\u00e5\u00df\u0096\u0007\u001eT\u001d|\u00934y\u00a7\u00c2;J\u00b8}2H\u0010\u00d9#\u00dc\u001f\u0094\u00808\u00de%\u00f0\u00cb\u00f8V1\u00dd\u00a3(\u00be\u00ac{\u00f5\u00de4\u0005\u00d6>=\u00d8\u008c\u00b8v\u00ef\u00d8\u00c2\u00d5@R\u00c5\u0019u~;\u001e;.\u00d8\u00fc\u00de\u0091=\u00b6\u00b5N$\u00ed\u0092\u0004 p<\u0080~ \u0001\u00a1\u00e6\u0011o\u00aa\u0095B\u0081\u0094\u001e\u00f8\u00ad\u0014\u00a5T\u00b4]\u00e3\u009a\u0007\u00b7n\u00ce\u007fQ\u000f8.\u00f1\u00c1\u00a9/\u00fa\u00ee\u0088\u0014\u001e\u0004\u00b0R\u008e)\u00d3+-\u0080\u00ec\u00b61)\u0013\u0085\u00bb\u00cc\u00d2\u00e4d\u00d7\u0090\u00bdb\u001c\u0090\n\u00e6\u00fe#s\u00ef\u00c8\u00fe\u0095\u00f2\u0081\u00f6\u00b3\u0091n\u00c8s\u0088x\u000b\u0018\u00a3\u0097\u00b5N2\u00a4\r\u00ea,L\u008ek\u00b6\u00d4T3 \u0001\u001c \u00e2\u008b|\u0097 \u00e1\u00a9\u00bd\u00a5@\u0088\u00a2\u00af)m\u000b\u0087\u00e7i+\u00d6\u0086))\u0095d9\u0091\u0018\u0012\u0006\u00e6\u008e\u0083\u0088j\u00a3\u0010H\u0099\u00e4\u00ef\u00ff\u00a4\u0019\u007f_\u00df}\u009d\u0089,\u00de\u00ad \u00e1\u00a9\u0013Qh\u00ee\u00c9\u0015$\u0011\u00bc\u0099\u00c6P\u00c8\u0083\u00ad\u00b8\u0092^h\u0095y\u00bdPt\u00a7\u00c0\u00af9W\u0012 \u00f0\u0001K\u0098\u00e2'\u00ef\u0015,\u00b6\u0089=\u0083\u0093\u00f1\u00c4\u00bf\t\u00fc\u0014 \u00ef4\u00f7\u00e3\u00e1\\\u000e\u00af\u001d\u0012f(\u00fe\u00ba3\u00f2W\u00acTm\u0085\u00f0\u0080\u0001\u00e8\u0015Io\u0001\u00e2\u00968\"\u0097u\u008d\u00f1\u0099>~\u008e0\u009a\u00aa_g\u00c3\u00ff\u00c5h\u0018\u0017";
                        var17_15 = "\u009b\u0094Z<M\u00b6\u00ae\u00a7O\u00b9\u00e6\u0099\u0001\u00a0\u00a9\u0014\u00eb\u00d9m;W{\u0013@\u00868\r\u0015\u00af\u00e7\u00f5\u00b34\u00d4\u00d5\u00a7\u0092V\u0092PZ\u00eb\u00c0mo\u0001\u00c5\u00de \u00f0\u00e0:\u00cd0+\u00baVk\u00c2\u00ba|#Z\u0088\r\u0011\u009dm\u00c5r\u001cV\u00fb\u0018\u00cf\u00de\u00ae\u00fd.\u0088.\u0010\u0016S\u00cc\u00ea}\u0014\u00ed\u008a\u00b9\u0019\u009a\u00da\u00a5\u0092\b< 'g\u000e\u00b6b\u00ae\u00b6\u0084\u00bd\u0000\u0098[0\u00ad\u00a9\u00e347N\u000e\u0083\u0015\u00db\u008b\u00a0\u00e4\u00d0*(\u0094\u00c7\u00be \u00a3\u0012\u00f5f\u0098Z\u0098\u0000\u009dat\u0087\u008f`e\u001f\u0086\u00f5\u00c4a\u009d\u0088\u00d6\u00bbc!\u0004\u00fc\u008c\u000fE<\u0010\nh\u009a\u0016\u00b0\u00d1\u00de\u00d2\\\u0090\u00f0\u009fqk\u007f\u00bc `.\u0095\u0016d\u00c6a\u00dd\u0099\u00ac\u00b0R\u0093\n\"\u00b7\u0097\u00f1r\u001c|\u00c2\u00ca\u0014\u00b7\u0011\u00d3\u00c6\u00e6\u00c7\u00b6\u00a5\u0010\u00ef\u00bb|\u0006\u00fc\u0094M\u001d%\u00ba\u00ec@\u00da?\u0087: c\u00d6\u00ed\u00c7\u0082\u00d5Nx\u0094a\u00afs\u00b9\u00d4\u00c2S\u00be\u00f1\u00d5#\u00e5#n\u00da\u0005N7r\u00dd\u00e9s0(\u00cc\u008b\u00d4\u001d\u0095v\u00a6\u008f\u00daR\u00fa\u0012\u00db\u0015:\u00ca\u0081\u00cd\u00cc\u00e0\u0081\u0085\u0080n\u00a4\u0004\u00e8\u001fN\u00d0\u00a6 T\u001e-\u0091\u00f7\bq7(\u00df\u0016\u0010\u0097>\u0006\"M\u00e6\u00ce\u00ef!\u0002\u0011\u00d7%}~\u008bmXFbFr\u00a1b\u00ec\u00e3C\u000b\u00d2\u00ab$\u0086Q\u0081\u00fb\u00a62@\u000e@\u00af\u008fq\u001b\u008b\u00a6)\u0093\u0010\u0092\u00ef\u00f9\u0094\u00da\u001aC\b\u00bc\u00f03\u00c43\"+\u008b\u008b1\u001e\u00d5L\u009c\u00b8[\u00e0\u0097M\u000b\u0000\u00f9\u00b2\u00ec\u00a6-\u0004rW\u00ae\u00cf\u00a3\u00d7^\u00de\n!F\u0011\u00dfv\u00e5\u009a\\\u00fd8\\\u00dd\u0080\u0007\u00c2\u00bc\u00efJ\u00a0\u00b6\u00ca\u00fd\u00df\u00f78\u00f5\u00e90\u00e0.N\r2\u00fed\u0093Q\u00d31\u00de\u008d\u008e\f\u001f\u0012\u00ea\u00ef\u00c9)\u00b6\u0089\u00eb\u00ael\u00a1\u00e6\u00e0\u0092\u00a7\u00a4aX\"\u0005\u00e5\u00d38\u0016\u0099H'LS^\u00f3\u0014\u0090\u000e'\t\u0007T\u00ff\u00e72\u00a8\u00c6\u00ec\u0017\u00d3\u00fa\u00bf\u00aao\u00ae\u00fe\u00a4\u0010\u00f9\u00f2!]\u008c+O|G'\u00b9\u00f8\u009e])\u00c1\u00ac!\u0011I\u00ac\u00ae\u00bb\n\u00f0\u0010.\u00d9v\u0080\u0099\u00d1g\u0098\u00e1H\u0010{I\u0099\u008f\u0081\u0010wdJu0\u00b8,\u00c8\u0000\u0097\u001f\u00aa&\u00aa\u00b8\u001e \u00def\u00d2-\u00ff\u00052\u00c9\u0011\u0015S\u00f7d\u00cc\u00e2\u00f4Dk7a\u00f7oJP5C\u00a5\u00b6\u0093v\u00d4\u0007\u0010\u00e2Is\u0000^l\u0016\u00f5)h\u00f0x\u00ac\u00a7\u00ca- 6;\u00cc,/>\u00cf7\u0081\u00b9 \u001a\u001b~\u00a0S\u00ef\u0017>D\u0002&D\u00f9\u00d6o\u00cd\u00b6(\u00f5k\u00a4\u0010\u0005!\u00c0\u00b6\u00bbX\u008a\u0017P\u00a7v+\u001f\u00b2\u0003\t\u0010K\u00a7h\u0090\u0092\u0005)\u00d12E[\u0000+\u00e5\u00e7R \u00da\u00e5x\u00ca\u00aa&,\u00873\u0096\u0087\u00f8\u001c\u0006\u00c7\u0005|\u00b5\u00d3\u00f9tq\u00eb\u00b0f\u00a8\u00b7\u00a8\u000f\u0098\u00d4\u00ef \u00ea\u00ce+(Y\u008d\u0081k}nM\u008fS\u0091\u00af\u00ca%i\u0013\u008a\u00b8\u00d2\u00e8!M\u0014\u00e58F\u00ddv]8\u00c1\u00cd{g`7\u00ecie\u001d\u0093b\u0006\u00fe\t\u00e2\u00c8^\u00acE\u00e8\u00a9p\u009ck\u008e\u00e1B\u00d6@\u0093\u009a\u00baq\rC\u0002\u000e\u00cer\u0081\u0080\u00ff\u00beQ\u0013\u00a7\u0014(\u00d3\u00cd\u0001\u00a1\u00a7vC\u0010r\u00c3?\u0093\u00e4\u0082V\u0010\u00f4\u001f\u000e\u0097\u00f0\u00ea\u00aa\u00d3\u0010mw\u001fy\u00945\u008d\u00c3\u00ab\u00dbeL\u0083\u008e\u0015\u00d4 \u00c8\u00e8\u001a{\u0001\u0005k\u00adZ\u008e\u00a5\u00d1\u00c7\u00dbm\u00d7AH\u00e7\u00f2\u0087\u00b1\u00f5\u00cb\u00fb\u00ca\u0090\u001f_\u00da\u00cc*\u0018\u008f\u00d0\u008f\u00c2(\u00e5\u00df\u0096\u0007\u001eT\u001d|\u00934y\u00a7\u00c2;J\u00b8}2H\u0010\u00d9#\u00dc\u001f\u0094\u00808\u00de%\u00f0\u00cb\u00f8V1\u00dd\u00a3(\u00be\u00ac{\u00f5\u00de4\u0005\u00d6>=\u00d8\u008c\u00b8v\u00ef\u00d8\u00c2\u00d5@R\u00c5\u0019u~;\u001e;.\u00d8\u00fc\u00de\u0091=\u00b6\u00b5N$\u00ed\u0092\u0004 p<\u0080~ \u0001\u00a1\u00e6\u0011o\u00aa\u0095B\u0081\u0094\u001e\u00f8\u00ad\u0014\u00a5T\u00b4]\u00e3\u009a\u0007\u00b7n\u00ce\u007fQ\u000f8.\u00f1\u00c1\u00a9/\u00fa\u00ee\u0088\u0014\u001e\u0004\u00b0R\u008e)\u00d3+-\u0080\u00ec\u00b61)\u0013\u0085\u00bb\u00cc\u00d2\u00e4d\u00d7\u0090\u00bdb\u001c\u0090\n\u00e6\u00fe#s\u00ef\u00c8\u00fe\u0095\u00f2\u0081\u00f6\u00b3\u0091n\u00c8s\u0088x\u000b\u0018\u00a3\u0097\u00b5N2\u00a4\r\u00ea,L\u008ek\u00b6\u00d4T3 \u0001\u001c \u00e2\u008b|\u0097 \u00e1\u00a9\u00bd\u00a5@\u0088\u00a2\u00af)m\u000b\u0087\u00e7i+\u00d6\u0086))\u0095d9\u0091\u0018\u0012\u0006\u00e6\u008e\u0083\u0088j\u00a3\u0010H\u0099\u00e4\u00ef\u00ff\u00a4\u0019\u007f_\u00df}\u009d\u0089,\u00de\u00ad \u00e1\u00a9\u0013Qh\u00ee\u00c9\u0015$\u0011\u00bc\u0099\u00c6P\u00c8\u0083\u00ad\u00b8\u0092^h\u0095y\u00bdPt\u00a7\u00c0\u00af9W\u0012 \u00f0\u0001K\u0098\u00e2'\u00ef\u0015,\u00b6\u0089=\u0083\u0093\u00f1\u00c4\u00bf\t\u00fc\u0014 \u00ef4\u00f7\u00e3\u00e1\\\u000e\u00af\u001d\u0012f(\u00fe\u00ba3\u00f2W\u00acTm\u0085\u00f0\u0080\u0001\u00e8\u0015Io\u0001\u00e2\u00968\"\u0097u\u008d\u00f1\u0099>~\u008e0\u009a\u00aa_g\u00c3\u00ff\u00c5h\u0018\u0017".length();
                        var14_16 = 48;
                        var13_17 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_17;
                            ReflectionUtil157 = var15_14.substring(EnumHolder137, EnumHolder137 + var14_16);
                            RenderUtil08 = -1;
                            break block18;
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = AutoArmor.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            var15_14 = "\u00b5\u008b\u00bd&Q\u00ed\u00ad\u00f5\u00be\u008bz\u0088\u00bdU\u0019\u00e0Uu\u009e\u00f7\u00b9M4\u00c3\u0010\u0004\u0014\u008e.\u00c1\u00a0\u00b1\u0010\u00dc\u00e95ZR\u00d0\u0010\u00e32Y\u0016\u008b\u00bd\u00fa\n\b";
                            var17_15 = "\u00b5\u008b\u00bd&Q\u00ed\u00ad\u00f5\u00be\u008bz\u0088\u00bdU\u0019\u00e0Uu\u009e\u00f7\u00b9M4\u00c3\u0010\u0004\u0014\u008e.\u00c1\u00a0\u00b1\u0010\u00dc\u00e95ZR\u00d0\u0010\u00e32Y\u0016\u008b\u00bd\u00fa\n\b".length();
                            var14_16 = 32;
                            var13_17 = -1;
lbl48:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_17;
                                ReflectionUtil157 = var15_14.substring(ItemUtil10, ItemUtil10 + var14_16);
                                RenderUtil08 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl53:
                        // 1 sources

                        while (true) {
                            var18_12[var16_13++] = AutoArmor.b(var19_18).intern();
                            if ((var13_17 += var14_16) < var17_15) {
                                var14_16 = var15_14.charAt(var13_17);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_18 = var11_10.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl65:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoArmor.c = var18_12;
                AutoArmor.e = new String[40];
                AutoArmor.o = new HashMap<K, V>(13);
                var0_19 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var1_20 = 1; var1_20 < 8; ++var1_20) {
                    v12 = v12;
                    v12[var1_20] = (byte)(var20 << var1_20 * 8 >>> 56);
                }
                var0_19.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_21 = new long[25];
                var3_22 = 0;
                var4_23 = "T\u00d8\u00d0\u0016f'*\u00f5N\u00b7\u00e8)d\u0095\u00d0x\u0001\u00e3a;\u00e5\u00f2\u00c1l\u00b5\"\u009a\u00a5\u00db\u0086\u0017\u0006\u00ca\u00d6l?\u00e9\u008c\u00e1\u0081\u0087\u001c\u0088\u00f5\u00ef\u00fb8\u000b\u00c4\u00c5\u00ce\u00b1$U\u00f6 \u00c5\u00f0n\u00f3\u0091\u00f2\u00bd\u00db\u00bd\u009f\u00acFH\u00fb\u0018\u00d74\u0096k\u000f\u000e\u00ab\u00ce8\u00fe\u00e10\u00cc\u001b\u00e6\u00aa[=\u00fc3P\u00f9\u008a\u000b\u00db\u00b26\u00e8\raO\u00be\u0012\u008dyg\u0002\u0000\u00f9\u0011@\u00b6\u00bb8Z\u00ce\u008b21\u0083\u001c\u000b\u00f7\u0086\u0089f\u00cc\u00b1\u00d5&8\u00f9\u00a4enEo\u00b1\u00f9'\u00c6\u0088Zum\u00a9\u00e09c\u00810\u008f\u00dd\u0002\u00c2\u00a1\u0082RSL\u00a2=g\u008e8\ns_}\u008bl\n^\u00deg\u00b6\u008fosy\u00de^:";
                var5_24 = "T\u00d8\u00d0\u0016f'*\u00f5N\u00b7\u00e8)d\u0095\u00d0x\u0001\u00e3a;\u00e5\u00f2\u00c1l\u00b5\"\u009a\u00a5\u00db\u0086\u0017\u0006\u00ca\u00d6l?\u00e9\u008c\u00e1\u0081\u0087\u001c\u0088\u00f5\u00ef\u00fb8\u000b\u00c4\u00c5\u00ce\u00b1$U\u00f6 \u00c5\u00f0n\u00f3\u0091\u00f2\u00bd\u00db\u00bd\u009f\u00acFH\u00fb\u0018\u00d74\u0096k\u000f\u000e\u00ab\u00ce8\u00fe\u00e10\u00cc\u001b\u00e6\u00aa[=\u00fc3P\u00f9\u008a\u000b\u00db\u00b26\u00e8\raO\u00be\u0012\u008dyg\u0002\u0000\u00f9\u0011@\u00b6\u00bb8Z\u00ce\u008b21\u0083\u001c\u000b\u00f7\u0086\u0089f\u00cc\u00b1\u00d5&8\u00f9\u00a4enEo\u00b1\u00f9'\u00c6\u0088Zum\u00a9\u00e09c\u00810\u008f\u00dd\u0002\u00c2\u00a1\u0082RSL\u00a2=g\u008e8\ns_}\u008bl\n^\u00deg\u00b6\u008fosy\u00de^:".length();
                var2_25 = 0;
                while (true) {
                    var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
                    v13 = var6_21;
                    v14 = var3_22++;
                    v15 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                    v16 = -1;
                    break block20;
                    break;
                }
lbl92:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_25 < var5_24) ** continue;
                    var4_23 = "\u00b5t\u0006e\u0094\u0098,\u00ech\u00ae\u00db\u00c4\u00d8ly\u0084";
                    var5_24 = "\u00b5t\u0006e\u0094\u0098,\u00ech\u00ae\u00db\u00c4\u00d8ly\u0084".length();
                    var2_25 = 0;
                    while (true) {
                        var7_26 = var4_23.substring(var2_25, var2_25 += 8).getBytes("ISO-8859-1");
                        v13 = var6_21;
                        v14 = var3_22++;
                        v15 = ((long)var7_26[0] & 255L) << 56 | ((long)var7_26[1] & 255L) << 48 | ((long)var7_26[WatermarkWidget] & 255L) << 40 | ((long)var7_26[3] & 255L) << 32 | ((long)var7_26[4] & 255L) << 24 | ((long)var7_26[5] & 255L) << 16 | ((long)var7_26[6] & 255L) << 8 | (long)var7_26[7] & 255L;
                        v16 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl105:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_25 < var5_24) ** continue;
                    break block21;
                    break;
                }
            }
            var8_27 = v15;
            var10_28 = var0_19.doFinal(new byte[]{(byte)(var8_27 >>> 56), (byte)(var8_27 >>> 48), (byte)(var8_27 >>> 40), (byte)(var8_27 >>> 32), (byte)(var8_27 >>> 24), (byte)(var8_27 >>> 16), (byte)(var8_27 >>> 8), (byte)var8_27});
            v17 = ((long)var10_28[0] & 255L) << 56 | ((long)var10_28[1] & 255L) << 48 | ((long)var10_28[WatermarkWidget] & 255L) << 40 | ((long)var10_28[3] & 255L) << 32 | ((long)var10_28[4] & 255L) << 24 | ((long)var10_28[5] & 255L) << 16 | ((long)var10_28[6] & 255L) << 8 | (long)var10_28[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl118:
                // 1 sources

                ** continue;
            }
        }
        AutoArmor.k = var6_21;
        AutoArmor.l = new Integer[25];
        var35_29 = new KProperty[AutoArmor.c("g", (int)21208, (long)(4143758018071946745L ^ var20))];
        var35_29[0] = Reflection.property1(new PropertyReference1Impl(AutoArmor.class, (String)AutoArmor.b("b", (int)25707, (long)(1129397059124840664L ^ var20)), (String)AutoArmor.b("b", (int)26818, (long)(1476649029100848232L ^ var20)), 0));
        var35_29[1] = Reflection.property1(new PropertyReference1Impl(AutoArmor.class, (String)AutoArmor.b("b", (int)17415, (long)(4783424993316366526L ^ var20)), (String)AutoArmor.b("b", (int)22411, (long)(3720982360219712310L ^ var20)), 0));
        var35_29[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoArmor.class, (String)AutoArmor.b("b", (int)8661, (long)(1225399036016528728L ^ var20)), (String)AutoArmor.b("b", (int)8378, (long)(1793441143590423581L ^ var20)), 0));
        var35_29[3] = Reflection.property1(new PropertyReference1Impl(AutoArmor.class, (String)AutoArmor.b("b", (int)6485, (long)(7929789802396988899L ^ var20)), (String)AutoArmor.b("b", (int)894, (long)(3807015745701621720L ^ var20)), 0));
        var35_29[4] = Reflection.property1(new PropertyReference1Impl(AutoArmor.class, (String)AutoArmor.b("b", (int)13908, (long)(3506028374597802746L ^ var20)), (String)AutoArmor.b("b", (int)27844, (long)(2478090006063792229L ^ var20)), 0));
        var35_29[5] = Reflection.property1(new PropertyReference1Impl(AutoArmor.class, (String)AutoArmor.b("b", (int)11666, (long)(8268594165730378025L ^ var20)), (String)AutoArmor.b("b", (int)9128, (long)(4000574207057334051L ^ var20)), 0));
        var35_29[AutoArmor.c("g", (int)20727, (long)(4330975722392512474L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoArmor.class, (String)AutoArmor.b("b", (int)12239, (long)(9184024875484054381L ^ var20)), (String)AutoArmor.b("b", (int)2024, (long)(2069071840007465831L ^ var20)), 0));
        var35_29[AutoArmor.c("g", (int)3153, (long)(728901845657074546L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoArmor.class, (String)AutoArmor.b("b", (int)20403, (long)(2822139612729795335L ^ var20)), (String)AutoArmor.b("b", (int)1719, (long)(7674198005751261696L ^ var20)), 0));
        var35_29[AutoArmor.c("g", (int)16761, (long)(4013256527767336516L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoArmor.class, (String)AutoArmor.b("b", (int)14325, (long)(7236083995101829978L ^ var20)), (String)AutoArmor.b("b", (int)17878, (long)(5318656397666838872L ^ var20)), 0));
        var35_29[AutoArmor.c("g", (int)22971, (long)(4955566857501929118L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoArmor.class, (String)AutoArmor.b("b", (int)1477, (long)(3826907999135115641L ^ var20)), (String)AutoArmor.b("b", (int)18766, (long)(5469733760900228589L ^ var20)), 0));
        var35_29[AutoArmor.c("g", (int)26152, (long)(1364547316531777815L ^ var20))] = Reflection.property1(new PropertyReference1Impl(AutoArmor.class, (String)AutoArmor.b("b", (int)2515, (long)(6174577262374430047L ^ var20)), (String)AutoArmor.b("b", (int)9816, (long)(8429163492544908024L ^ var20)), 0));
        AutoArmor.X = var35_29;
        AutoArmor.J = new AutoArmor(var24_2);
        AutoArmor.N = SettingFactory.M((ModuleApi)AutoArmor.J, (String)AutoArmor.b("b", (int)8676, (long)(6033259866938215756L ^ var20)), EnumHolder110.PROTECTION, null, null, (int)AutoArmor.c("g", (int)15479, (long)(3358501519598979932L ^ var20)), null, var28_5);
        AutoArmor.d = SettingFactory.M((ModuleApi)AutoArmor.J, (String)AutoArmor.b("b", (int)28288, (long)(5743815921816650277L ^ var20)), EnumHolder110.PROTECTION, null, null, (int)AutoArmor.c("g", (int)22153, (long)(4846980794788405687L ^ var20)), null, var28_5);
        AutoArmor.m = SettingFactory.M((ModuleApi)AutoArmor.J, (String)AutoArmor.b("b", (int)13160, (long)(6034246853071118284L ^ var20)), EnumHolder110.PROTECTION, null, null, (int)AutoArmor.c("g", (int)22153, (long)(4846980794788405687L ^ var20)), null, var28_5);
        AutoArmor.z = SettingFactory.M((ModuleApi)AutoArmor.J, (String)AutoArmor.b("b", (int)8691, (long)(5458955313414835550L ^ var20)), EnumHolder110.PROTECTION, null, null, (int)AutoArmor.c("g", (int)22153, (long)(4846980794788405687L ^ var20)), null, var28_5);
        AutoArmor.n = SettingFactory.M((ModuleApi)AutoArmor.J, (String)AutoArmor.b("b", (int)32115, (long)(791491510042808780L ^ var20)), EnumHolder141.IGNORE, null, null, (int)AutoArmor.c("g", (int)22153, (long)(4846980794788405687L ^ var20)), null, var28_5);
        AutoArmor.w = SettingFactory.o(AutoArmor.J, (String)AutoArmor.b("b", (int)8002, (long)(2197728004188451786L ^ var20)), 1, new IntRange(0, (int)AutoArmor.c("g", (int)14729, (long)(8657057768233635507L ^ var20))), var22Fixall, null, null, (int)AutoArmor.c("g", (int)4657, (long)(2973593032637523231L ^ var20)), null);
        AutoArmor.M = SettingFactory.R(AutoArmor.J, (String)AutoArmor.b("b", (int)28407, (long)(8959685714342527579L ^ var20)), false, null, null, (int)AutoArmor.c("g", (int)22153, (long)(4846980794788405687L ^ var20)), var33_9, null);
        AutoArmor.T = SettingFactory.R(AutoArmor.J, (String)AutoArmor.b("b", (int)16302, (long)(1866487028014715655L ^ var20)), false, null, null, (int)AutoArmor.c("g", (int)22153, (long)(4846980794788405687L ^ var20)), var33_9, null);
        AutoArmor.f = SettingFactory.R(AutoArmor.J, (String)AutoArmor.b("b", (int)25353, (long)(780388804782510011L ^ var20)), false, null, null, (int)AutoArmor.c("g", (int)22153, (long)(4846980794788405687L ^ var20)), var33_9, null);
        AutoArmor.Y = SettingFactory.R(AutoArmor.J, (String)AutoArmor.b("b", (int)20826, (long)(5905374988168134112L ^ var20)), true, null, null, (int)AutoArmor.c("g", (int)22153, (long)(4846980794788405687L ^ var20)), var33_9, null);
        AutoArmor.L = SettingFactory.R(AutoArmor.J, (String)AutoArmor.b("b", (int)17473, (long)(1608621345215473864L ^ var20)), false, null, null, (int)AutoArmor.c("g", (int)22153, (long)(4846980794788405687L ^ var20)), var33_9, null);
        AutoArmor.A = new ReflectionUtil98((char)var30_6, var31_7, (char)var32_8);
        AutoArmor.t = new ReflectionUtil98((char)var30_6, var31_7, (char)var32_8);
        var35_29 = new ArmorData[]{new ArmorData(EquipmentSlot.FEET, (int)AutoArmor.c("g", (int)9826, (long)(8569559796735971678L ^ var20)), -1, -1, -1, var26_3, var27_4), new ArmorData(EquipmentSlot.LEGS, (int)AutoArmor.c("g", (int)18789, (long)(8935884448486456925L ^ var20)), -1, -1, -1, var26_3, var27_4), new ArmorData(EquipmentSlot.CHEST, (int)AutoArmor.c("g", (int)7978, (long)(5027807007527446545L ^ var20)), -1, -1, -1, var26_3, var27_4), new ArmorData(EquipmentSlot.HEAD, (int)AutoArmor.c("g", (int)14886, (long)(3817487743592041742L ^ var20)), -1, -1, -1, var26_3, var27_4)};
        AutoArmor.g = CollectionsKt.listOf(var35_29);
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1DBC;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoArmor", exception);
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
            AutoArmor.e[n11] = AutoArmor.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoArmor.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoArmor" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x63F;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = k[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])o.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    o.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoArmor", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoArmor.l[n11] = n12;
        }
        return l[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoArmor.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoArmor" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoArmor.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoArmor.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

