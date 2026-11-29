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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.client.gui.screen.ingame.MerchantScreen;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.SelectMerchantTradeC2SPacket;
import net.minecraft.screen.MerchantScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.village.TradeOffer;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ClickGuiScreen;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.GuiMove;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn25;
import su.catlean.Mc;
import su.catlean.ItemsValue;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn32;
import su.catlean.BooleanSetting;

public final class AutoTrader
extends ModuleBase {
    @NotNull
    public static final AutoTrader k;
    static final KProperty[] V;
    @NotNull
    private static final BooleanSetting y;
    @NotNull
    private static final LambdaFn32 Y;
    @NotNull
    private static final BooleanSetting w;
    @NotNull
    private static final LambdaFn32 T;
    @NotNull
    private static final LambdaFn29 c;
    @NotNull
    private static final LambdaFn29 R;
    private static int q;
    private static int I;
    private static int W;
    @NotNull
    private static final Map K;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map l;

    private AutoTrader(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x56FD82A4EDF5L;
        long cfr_ignored_0 = 0x54885DC62D9ECCD5L ^ l10;
        super(l11, "auto-trader", CategoryRegistry.V(), null, 4, null);
    }

    private final boolean S(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x42554D6D2C70L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)y.k((short)n10, this, V[0], (short)n11, n12);
    }

    private final ItemsValue b(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x38E8DA0C33DFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (ItemsValue)Y.k((short)n10, this, V[1], (short)n11, n12);
    }

    private final void g(ItemsValue uj2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x61885226B8ABL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Y.P(this, n10, V[1], (short)n11, uj2, (short)n12);
    }

    private final boolean h(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ b;
        long l12 = l11 ^ 0x1826F6D8E02EL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)w.k((short)n10, this, V[WatermarkWidget], (short)n11, n12);
    }

    private final ItemsValue x(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x265B9B8442B3L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (ItemsValue)T.k((short)n12, this, V[3], (short)n13, n14);
    }

    private final void V(ItemsValue uj2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1BFA74718266L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        T.P(this, n10, V[3], (short)n11, uj2, (short)n12);
    }

    private final int L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7923C4C63DA0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)c.k((short)n10, this, V[4], (short)n11, n12)).intValue();
    }

    private final void M(char c10, int n10, long l10) {
        long l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x4D476A24CD58L;
        int n11 = (int)(l12 >>> 32);
        int n12 = (int)(l12 << 32 >>> 48);
        int n13 = (int)(l12 << 48 >>> 48);
        c.P(this, n11, V[4], (short)n12, n10, (short)n13);
    }

    private final int i(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5AEDD24FAC72L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)R.k((short)n10, this, V[5], (short)n11, n12)).intValue();
    }

    private final void d(int n10, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3471A6D471BL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        R.P(this, n11, V[5], (short)n12, n10, (short)n13);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void Q(PlayerUpdateEvent var1Fixall) {
        block63: {
            block72: {
                block73: {
                    block74: {
                        block70: {
                            block71: {
                                block65: {
                                    block64: {
                                        block57: {
                                            block58: {
                                                block55: {
                                                    block56: {
                                                        block53: {
                                                            block54: {
                                                                EnumHolder135 = var2_2 = AutoTrader.b ^ 131725553627535L;
                                                                var4_3 = EnumHolder135 ^ 34979315560224L;
                                                                var6_4 = EnumHolder135 ^ 49639973115352L;
                                                                Proxy = EnumHolder135 ^ 107173613999241L;
                                                                var8_5 = (int)(Proxy >>> 48);
                                                                var9_6 = (int)(Proxy << 16 >>> 32);
                                                                var10_7 = (int)(Proxy << 48 >>> 48);
                                                                ShaderManager = EnumHolder135 ^ 8809666440911L;
                                                                var11_8 = (int)(ShaderManager >>> 32);
                                                                var12_9 = (int)(ShaderManager << 32 >>> 48);
                                                                var13_10 = (int)(ShaderManager << 48 >>> 48);
                                                                var14_11 = EnumHolder135 ^ 1523097817404L;
                                                                Internal36 = EnumHolder135 ^ 39514056237551L;
                                                                var16_12 = (int)(Internal36 >>> 48);
                                                                var17_13 = (int)(Internal36 << 16 >>> 48);
                                                                var18_14 = (int)(Internal36 << 32 >>> 32);
                                                                ReflectionUtil156 = EnumHolder135 ^ 41816563456782L;
                                                                var19_15 = (int)(ReflectionUtil156 >>> 32);
                                                                var20_16 = ReflectionUtil156 << 32 >>> 32;
                                                                var22_17 = EnumHolder135 ^ 10619915694242L;
                                                                EnumHolder136 = EnumHolder135 ^ 112266202055288L;
                                                                var24_18 = (int)(EnumHolder136 >>> 48);
                                                                var25_19 = (int)(EnumHolder136 << 16 >>> 48);
                                                                var26_20 = (int)(EnumHolder136 << 32 >>> 32);
                                                                EnumHolder137 = EnumHolder135 ^ 127679348359229L;
                                                                var27_21 = (int)(EnumHolder137 >>> 56);
                                                                var28_22 = EnumHolder137 << 8 >>> 8;
                                                                var31_23 = ReflectionInterop.a("A", (long)5943426398947672626L, (long)var2_2);
                                                                try {
                                                                    ReflectionUtil157 = AutoTrader.q;
                                                                    if (var31_23 == false) break block53;
                                                                    if (ReflectionUtil157 <= 0) break block54;
                                                                }
                                                                catch (NumberFormatException RenderUtil08) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                var32_24 = AutoTrader.q;
                                                                AutoTrader.q = var32_24 + -1;
                                                            }
                                                            ReflectionUtil157 = AutoTrader.I;
                                                        }
                                                        try {
                                                            if (var31_23 == false) break block55;
                                                            if (ReflectionUtil157 <= 0) break block56;
                                                        }
                                                        catch (NumberFormatException ItemUtil10) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var32_24 = AutoTrader.I;
                                                        AutoTrader.I = var32_24 + -1;
                                                        return;
                                                    }
                                                    AutoTrader.K.entrySet().removeIf((Predicate<Object>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, T(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Z)((Function1<Map.Entry, Boolean>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, o(java.util.Map$Entry ), (Ljava/util/Map$Entry;)Ljava/lang/Boolean;)()));
                                                    ReflectionUtil157 = Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).currentScreen instanceof MerchantScreen;
                                                }
                                                try {
                                                    if (var31_23 == false) break block57;
                                                    if (ReflectionUtil157 != 0) {
                                                    }
                                                    ** GOTO lbl189
                                                }
                                                catch (NumberFormatException v10) {
                                                    throw new NumberFormatException();
                                                }
                                                v11 = Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).currentScreen;
                                                3274240587345047155L ^ var2_2;
                                                Intrinsics.checkNotNull(v11, "null cannot be cast AutoArmor non-null type net.minecraft.client.gui.screens.inventory.MerchantScreen");
                                                var32_25 = (MerchantScreen)v11;
                                                v12 = var32_25.getScreenHandler();
                                                5319648379780379362L ^ var2_2;
                                                Intrinsics.checkNotNullExpressionValue(v12, "getMenu(...)");
                                                var33_27 = (MerchantScreenHandler)v12;
                                                v13 = var33_27.getRecipes();
                                                9204432996330595911L ^ var2_2;
                                                Intrinsics.checkNotNullExpressionValue(v13, "getOffers(...)");
                                                var34_28 = v13;
                                                var36_32 = ((Collection)var34_28).size();
                                                for (var35_30 = 0; var35_30 < var36_32; ++var35_30) {
                                                    block61: {
                                                        block62: {
                                                            block59: {
                                                                block60: {
                                                                    v14 = var34_28.get(var35_30);
                                                                    2903511623884505090L ^ var2_2;
                                                                    Intrinsics.checkNotNullExpressionValue(v14, "get(...)");
                                                                    var37_34 = (TradeOffer)v14;
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (var31_23 == false) break block58;
                                                                                v15 = this.k(var11_8, var37_34, (short)var12_9, (char)var13_10);
                                                                                if (var31_23 == false) break block59;
                                                                            }
                                                                            catch (NumberFormatException v16) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (!v15) break block60;
                                                                        }
                                                                        catch (NumberFormatException v17) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        var33_27.switchTo(var35_30);
                                                                        var33_27.setRecipeIndex(var35_30);
                                                                        VN0csc.G((Packet)new SelectMerchantTradeC2SPacket(var35_30), var22_17);
                                                                        GuiMove.t.A(true);
                                                                        2937436452968851609L ^ var2_2;
                                                                        EntityUtil17.G(WatermarkWidget, 0, var19_15, SlotActionType.QUICK_MOVE, false, 8, var20_16, null);
                                                                        GuiMove.t.A(false);
                                                                        AutoTrader.I = this.i(var4_3);
                                                                        return;
                                                                    }
                                                                    catch (NumberFormatException v18) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                v15 = var33_27.getSlot(0).getStack().isEmpty();
                                                            }
                                                            try {
                                                                try {
                                                                    if (var31_23 == false) break block61;
                                                                    if (v15) break block62;
                                                                }
                                                                catch (NumberFormatException v19) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                GuiMove.t.A(true);
                                                                6935258556701203853L ^ var2_2;
                                                                EntityUtil17.G(0, 0, var19_15, SlotActionType.QUICK_MOVE, false, 8, var20_16, null);
                                                                GuiMove.t.A(false);
                                                                AutoTrader.I = this.i(var4_3);
                                                                return;
                                                            }
                                                            catch (NumberFormatException v20) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            v21 /* !! */  = var33_27.getSlot(1).getStack();
                                                            if (var31_23 == false) continue;
                                                            v15 = v21 /* !! */ .isEmpty();
                                                        }
                                                        catch (NumberFormatException v22) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        if (!v15) {
                                                            GuiMove.t.A(true);
                                                            6935258556701203853L ^ var2_2;
                                                            EntityUtil17.G(1, 0, var19_15, SlotActionType.QUICK_MOVE, false, 8, var20_16, null);
                                                            GuiMove.t.A(false);
                                                            AutoTrader.I = this.i(var4_3);
                                                            return;
                                                        }
                                                    }
                                                    catch (NumberFormatException v23) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v21 /* !! */  = AutoTrader.K.put(AutoTrader.W, Mc.f((long)var14_11).age);
                                                    if (var31_23 != false) continue;
                                                }
                                                Mc.f(var14_11).closeHandledScreen();
                                            }
                                            try {
                                                if (var31_23 != false) break block63;
lbl189:
                                                // WatermarkWidget sources

                                                ReflectionUtil157 = AutoTrader.q;
                                            }
                                            catch (NumberFormatException v24) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                if (var31_23 == false) break block64;
                                                if (ReflectionUtil157 > 0) break block63;
                                            }
                                            catch (NumberFormatException v25) {
                                                throw new NumberFormatException();
                                            }
                                            ReflectionUtil157 = Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).currentScreen instanceof ClickGuiScreen;
                                        }
                                        catch (NumberFormatException v26) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    if (ReflectionUtil157 != 0) break block63;
                                    v27 = Mc.i((char)var8_5, var9_6, (short)var10_7).getEntities();
                                    972117372679154575L ^ var2_2;
                                    Intrinsics.checkNotNullExpressionValue(v27, "entitiesForRendering(...)");
                                    var33_27 = v27;
                                    var34_29 = false;
                                    var35_31 = var33_27;
                                    var36_33 /* !! */  = new ArrayList<E>();
                                    var37_35 = false;
                                    var38_38 = var35_31.iterator();
                                    while (var38_38.hasNext()) {
                                        block69: {
                                            block67: {
                                                block68: {
                                                    block66: {
                                                        var39_41 = var38_38.next();
                                                        var40_44 = (Entity)var39_41;
                                                        var41_46 = false;
                                                        try {
                                                            try {
                                                                try {
                                                                    v28 = var40_44 instanceof VillagerEntity;
                                                                    if (var31_23 == false) break block65;
                                                                    if (var31_23 == false) break block66;
                                                                }
                                                                catch (NumberFormatException v29) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (!v28) break block67;
                                                            }
                                                            catch (NumberFormatException v30) {
                                                                throw new NumberFormatException();
                                                            }
                                                            cfr_temp_0 = Mc.f(var14_11).squaredDistanceTo(var40_44) - 16.0;
                                                            v31 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException v32) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (var31_23 == false) break block68;
                                                            if (v31 >= 0) break block67;
                                                        }
                                                        catch (NumberFormatException v33) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v31 = (int)AutoTrader.K.containsKey(((VillagerEntity)var40_44).getId());
                                                    }
                                                    catch (NumberFormatException v34) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    if (var31_23 == false) break block69;
                                                    if (v31 != 0) break block67;
                                                }
                                                catch (NumberFormatException v35) {
                                                    throw new NumberFormatException();
                                                }
                                                v31 = 1;
                                                break block69;
                                            }
                                            v31 = 0;
                                        }
                                        if (v31 == 0) continue;
                                        var36_33 /* !! */ .add(var39_41);
                                        if (var31_23 != false) continue;
                                        break;
                                    }
                                    var33_27 = (List)var36_33 /* !! */ ;
                                    v28 = false;
                                }
                                var34_29 = v28;
                                var35_31 = var33_27.iterator();
                                try {
                                    try {
                                        v36 = var35_31.hasNext();
                                        if (var31_23 == false) break block70;
                                        if (v36) break block71;
                                    }
                                    catch (NumberFormatException v37) {
                                        throw new NumberFormatException();
                                    }
                                    v38 = null;
                                    break block72;
                                }
                                catch (NumberFormatException v39) {
                                    throw new NumberFormatException();
                                }
                            }
                            var36_33 /* !! */  = var35_31.next();
                            try {
                                v40 = var35_31;
                                if (var31_23 == false) break block73;
                                v36 = v40.hasNext();
                            }
                            catch (NumberFormatException v41) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            if (v36) break block74;
                            v38 = var36_33 /* !! */ ;
                            break block72;
                        }
                        catch (NumberFormatException v42) {
                            throw new NumberFormatException();
                        }
                    }
                    v40 = var36_33 /* !! */ ;
                }
                var37_36 = (Entity)v40;
                var38_39 = false;
                var37_37 = var37_36.distanceTo((Entity)Mc.f(var14_11));
                block48: while (true) {
                    var38_40 = var35_31.next();
                    var39_42 = (Entity)var38_40;
                    var40_45 = false;
                    var39_43 = var39_42.distanceTo((Entity)Mc.f(var14_11));
                    if (Float.compare(var37_37, var39_43) <= 0) ** GOTO lbl346
                    var36_33 /* !! */  = var38_40;
                    do {
                        var37_37 = var39_43;
lbl346:
                        // WatermarkWidget sources

                        if (var35_31.hasNext()) continue block48;
                    } while (var31_23 == false);
                    break;
                }
                v38 = var36_33 /* !! */ ;
            }
            var32_26 = (Entity)v38;
            if (var32_26 != null) {
                v43 = var32_26.getEyePos().add(Math.random() * 0.WatermarkWidget, 0.0, Math.random() * 0.WatermarkWidget);
                2300849813404253517L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v43, "add(...)");
                var30_47 = v43;
                InputManager.Z.l(var6_4, new LambdaFn25((char)var24_18, Rotation.g.Q((byte)var27_21, var28_22, var30_47), 0, (char)var25_19, var26_20, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, X(net.minecraft.entity.Entity ), ()Lkotlin/Unit;)((Entity)var32_26), WatermarkWidget, null));
            }
        }
    }

    /*
     * Exception decompiling
     */
    private final boolean k(int var1Fixall, TradeOffer var2_2, short var3_3, char var4_4) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [46[UNCONDITIONALDOLOOP], 48[DOLOOP]], but top level block is 11[TRYBLOCK]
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

    private static final boolean o(Map.Entry entry) {
        int n10;
        block4: {
            block5: {
                long l10 = b ^ 0x2A10677D0E13L;
                long l11 = l10 ^ 0x5CBF461DAEA0L;
                long cfr_ignored_0 = 0x1952922E82C277C9L ^ l10;
                Intrinsics.checkNotNullParameter(entry, "<destruct>");
                int n11 = ((Number)entry.getValue()).intValue();
                CallSite callSite = ReflectionInterop.a("A", (long)-5915734244677812818L, (long)l10);
                try {
                    try {
                        n10 = Mc.f((long)l11).age - n11;
                        if (callSite == false) break block4;
                        long cfr_ignoredFixall = 0x7EAB4F9AC6188653L ^ l10;
                        if (n10 <= 160) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = 1;
                    break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    private static final boolean T(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final Unit X(Entity entity) {
        long l10;
        long l11 = l10 = b ^ 0x24D1D8666534L;
        long l12 = l11 ^ 0x6F023196AA49L;
        long l13 = l11 ^ 0x3CCA1DAEA827L;
        long l14 = l11 ^ 0x527EF906C587L;
        Mc.r(l13).interactEntity((PlayerEntity)Mc.f(l14), entity, Hand.MAIN_HAND);
        W = entity.getId();
        q = k.L(l12);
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
                        AutoTrader.b = KeyCombiner.a(5412938429262333305L, 6816762364405065733L, MethodHandles.lookup().lookupClass()).a(102120876393407L);
                        EnumHolder135 = var20 = AutoTrader.b ^ 92935489452352L;
                        var22Fixall = EnumHolder135 ^ 65325288093087L;
                        var24_2 = EnumHolder135 ^ 99749532723259L;
                        var26_3 = EnumHolder135 ^ 117159070696594L;
                        var28_4 = EnumHolder135 ^ 30860944669529L;
                        var30_5 = EnumHolder135 ^ 93063628066761L;
                        AutoTrader.f = new HashMap<K, V>(13);
                        var11_6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_7 = 1; var12_7 < 8; ++var12_7) {
                            Internal36 = Internal36;
                            Internal36[var12_7] = (byte)(var20 << var12_7 * 8 >>> 56);
                        }
                        var11_6.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_8 = new String[28];
                        var16_9 = 0;
                        var15_10 = "\u008b!\u00f5\u00e2\u000b\u0097\u00a90v\u00c3\u00a9\u0094\u009f\u00dd\"\u00f1\u00e7\u00e1\u0093cK\u00a8O\u0084E<\u0080\u00ee)\u001a\u00d6g\u0018\u00b52\u000e\u00c4\u00aa5\u00bc\u0080\u0000\u0010\u00f9\u00da\u00d4m\u00e5\u008e\u00cby\u00d1@LQ\u00a0\u00ba\u0018C\u00f05\u0090\u0085\u00e5\u0014\u00f3&\u00b3\u00a6\u00de\u00ac&N\u00fa6]\u00bf&\u0093\u0090\t\u00f78~V\u00a3\u00c5b\u00be\u00c8\u008b\u0089\u00b3f\u00c8\u00e0\u0006\u0003\u00f9v=5\u001c\u00e1\u000f16\u0004\u009d\u0082\u009a1q\u00f3\u00e1\u0083\u00fc4,5\u00d9\u000e\u001d\u001frT]\u0088p*\u00c84|\u00aeXK*KQ\u0018\u0089@\u00b8\u0080\u0006\u0089*\u00b6E\u008d\u00cc\u00fb5=\u001b\u0006\u0089\u00c1\f\u00e7a\u00f5L.\u0018\u00ff\u00d7\u00ef\u008dA\u009f\u00e2~\u00ea\u00b8\u00a7V\u00a9\u00f5\u0090^\u00a0\u0093\u0080\u001d\u00ea\u00a0\u0018\u00fa8Z\u00e2]4@\u00e9\u00e2)\u007f6\u00d5d\u0014!\u00e7i:\u00e0\u001b\u00ae\u00cc\u00f3|7\u008cJ\u0086m\u0001\u0082\u008a\u0091\u00ad\u0093&O\u0006d\u00c1L\u00cb\u00bf\u00ec\u00ee\u00de*NH\u00fc\u00e6\u00e3K(Hpw0\u00e3Jr\u0018s{\u00cf\u00bc*\u00ed\u00e2\u001a\u0011\u000b;\u00c0Od^\u0004\u00e1\t\u0006\u00fd_\u00aa\u008c:\u00df\u00c9!\u0093Se\u00bb\u00abf7\fW\u00a6\u0089N-\u00b7Y2\u00c6 \u0018\u0083x`\u00b3\u009e\u009d\r\u001dY\u009aE\u00aa\u00f3\u0016\u0094M\u00b83\u00d4CtgoO\u001e\u00d0\u000eD5CH\u0010\u00d8G0R\u00e4\u0086\u00d2(^m\u00e0m_\u0013\u00d7\u00d0 \u00a1\u00a4B\u0099Ud\u0093f+\u0018t\u0003L\u00c6^{\tH\u00ff\rq\u008e\u000e\u00ae$\u0085\u00c4\u00ff\u009a*\u00dd\u00d9 \u00a0c&h\u00f4\u00a2d[\u00ccBt,WatermarkWidget\u00bc\u00e7\u00f1\u0082uS\u00a6\u0012g\u00a6\u00d5\u00d8G\b\u00dfW\u008cY\u00b7\u0010\u00fe\u001e\u00ba\u00ab,\u00cd9.\u0097\u00a2g\u00c1F\u00aa\u001b,8\u00b8\u00815i\u0011\u00acI\u00d4\u00fc(\u009ec\u00a8m\u00e4\u0095\u00e4\u00b3AS1\u00de\u00acP\u00d0\u008a\u00ee.0\u008a\u00b7\u0085\u00c6\u00ca\u0094Ne`\u00f3:\u00a5\u00f8Rxv\u008bqf\u00e7\u00a2\u00e6\u00ab\u008d\u00e8\u00b9\u0099 \u00b8'|\u009eN\u00d3W\u0082X\u0080S\u0093\u00eex\u00d9<\u00f5\u0001[\u00d9\u009b\u00a5\u00d7\u00e0~R\u00c5\u0014\u0010\u00e1\u00d4\u001b\u0010\u00be\u00ad\u00e8}\u00f2\u0006_B\u0019j\u00b4\u00f3s\u00ea+\u00cb\u0010~?\u00dca\u00e5\u0099\u0085K\u00ff\u008a\u00f1\u0018 \u00eaP\u0013\u0018\u00cfF\u009ec\u00e5m\u00d3\u00b8\u007f\u00cb\u0018\u00e14\u00f5~\u00ea\u0017I)?\u00c4\u009e\u0095#\u0018\u00df\u00c8\u0012\u00eb<\u00ce\u0088\u00d5\u0087\u00b4P\u0010\u00cb\u00a9Q\u0001\u00b3\u0001\u00acAH\u0004\u008f\u00be(\u000e\u00d5|\u0086\u00faq]R\u0001\u0089\u0090\u0081\u00bb\u0005\u00b8+\u00e0}\u00cb\u00fbJ\u00f7\r\u0088\u009d\u00c4:\u00d5\u00da\u00a9\u00e3\u00e1\u00b2Jo\u00f6\u00f2\u00b5R\u0001\u0018\u00c9\u00a8h!\u0091\u00f6\u00b8\u00b3\u00867\u008a\u00f6A\u00bbv\u001cT\u0000\u00c0\u00c0\u0006a\u00a1\u00e9\u0018\u00bc\u00e12`^h`\u00ca\u00f2\u00e2+\u0081\u0083\u00bd\u00c4+\u0086\u00d6$\u0002\u0006\u00dd\u000e\u00a9\u0018\u00ab\u007f\u00e0\u00bc4\u00d0\u0003*\u00f7f \u00f6~\u00b2\u00c15D\u0087\u00c9\u009b\u00d1Y\u0010*\u0018\u00c3\u00ec\u00e2\u00edw\u00c0\f\u0003\u00de\u00efV\u00f4\u00d3\tW\u00d9\u00ba\u00ea\u00bf\u00a2q2\u00ed\u00c9\u0098I\u00f0\u009a\u00f2K\u00a6JX}\u00105\u00e7\u00cdIR\u00fbJ\u00e7\u00b8\u001b\u00f9\u00f1\u00d3rT\u0094U\nK\u00baOm\u00c0\u0005@f\u00d2\u00c4,\u00c8\u00ab\u00ea\u009a:\u0004a\u0086\u00c8,\u008d\u0000\u00af\u00eb\u00b6\u00fbd\u00d8<\u0088s\u00fa\u0014)d$\u00fc\u00ae\u008d\u00eb\u009c\u00ff]\u0011\u00a0\u0085\u0013\u0083\u008bLF\u00ef\u00d4\u00fb\u00bcg;\\\u00a2\u00c6b\u00ce8=\u00f3Z\u000f\u008a\u00f7\u009c$\u008cq\u00e6b\fRoFp\u00e2\u00aaq\u0097+\u00c6\u0011T\u00d31>3\u00f1eJ\u008eo\u001f\u00bc\u0084,\u00cf\u0011A\u00e9\t\f\u00abS\u0093\u008b[\u00d4\u00b4&\u001d\u00d0\u00bcM\u00d0g\u008fu\u0010\u009e\u00adQ\u0013+\r\u00e7\u00c4\u009f\u00e7\u0088\u00d0\u00a8\u00c9\u0092\u00ec";
                        var17_11 = "\u008b!\u00f5\u00e2\u000b\u0097\u00a90v\u00c3\u00a9\u0094\u009f\u00dd\"\u00f1\u00e7\u00e1\u0093cK\u00a8O\u0084E<\u0080\u00ee)\u001a\u00d6g\u0018\u00b52\u000e\u00c4\u00aa5\u00bc\u0080\u0000\u0010\u00f9\u00da\u00d4m\u00e5\u008e\u00cby\u00d1@LQ\u00a0\u00ba\u0018C\u00f05\u0090\u0085\u00e5\u0014\u00f3&\u00b3\u00a6\u00de\u00ac&N\u00fa6]\u00bf&\u0093\u0090\t\u00f78~V\u00a3\u00c5b\u00be\u00c8\u008b\u0089\u00b3f\u00c8\u00e0\u0006\u0003\u00f9v=5\u001c\u00e1\u000f16\u0004\u009d\u0082\u009a1q\u00f3\u00e1\u0083\u00fc4,5\u00d9\u000e\u001d\u001frT]\u0088p*\u00c84|\u00aeXK*KQ\u0018\u0089@\u00b8\u0080\u0006\u0089*\u00b6E\u008d\u00cc\u00fb5=\u001b\u0006\u0089\u00c1\f\u00e7a\u00f5L.\u0018\u00ff\u00d7\u00ef\u008dA\u009f\u00e2~\u00ea\u00b8\u00a7V\u00a9\u00f5\u0090^\u00a0\u0093\u0080\u001d\u00ea\u00a0\u0018\u00fa8Z\u00e2]4@\u00e9\u00e2)\u007f6\u00d5d\u0014!\u00e7i:\u00e0\u001b\u00ae\u00cc\u00f3|7\u008cJ\u0086m\u0001\u0082\u008a\u0091\u00ad\u0093&O\u0006d\u00c1L\u00cb\u00bf\u00ec\u00ee\u00de*NH\u00fc\u00e6\u00e3K(Hpw0\u00e3Jr\u0018s{\u00cf\u00bc*\u00ed\u00e2\u001a\u0011\u000b;\u00c0Od^\u0004\u00e1\t\u0006\u00fd_\u00aa\u008c:\u00df\u00c9!\u0093Se\u00bb\u00abf7\fW\u00a6\u0089N-\u00b7Y2\u00c6 \u0018\u0083x`\u00b3\u009e\u009d\r\u001dY\u009aE\u00aa\u00f3\u0016\u0094M\u00b83\u00d4CtgoO\u001e\u00d0\u000eD5CH\u0010\u00d8G0R\u00e4\u0086\u00d2(^m\u00e0m_\u0013\u00d7\u00d0 \u00a1\u00a4B\u0099Ud\u0093f+\u0018t\u0003L\u00c6^{\tH\u00ff\rq\u008e\u000e\u00ae$\u0085\u00c4\u00ff\u009a*\u00dd\u00d9 \u00a0c&h\u00f4\u00a2d[\u00ccBt,WatermarkWidget\u00bc\u00e7\u00f1\u0082uS\u00a6\u0012g\u00a6\u00d5\u00d8G\b\u00dfW\u008cY\u00b7\u0010\u00fe\u001e\u00ba\u00ab,\u00cd9.\u0097\u00a2g\u00c1F\u00aa\u001b,8\u00b8\u00815i\u0011\u00acI\u00d4\u00fc(\u009ec\u00a8m\u00e4\u0095\u00e4\u00b3AS1\u00de\u00acP\u00d0\u008a\u00ee.0\u008a\u00b7\u0085\u00c6\u00ca\u0094Ne`\u00f3:\u00a5\u00f8Rxv\u008bqf\u00e7\u00a2\u00e6\u00ab\u008d\u00e8\u00b9\u0099 \u00b8'|\u009eN\u00d3W\u0082X\u0080S\u0093\u00eex\u00d9<\u00f5\u0001[\u00d9\u009b\u00a5\u00d7\u00e0~R\u00c5\u0014\u0010\u00e1\u00d4\u001b\u0010\u00be\u00ad\u00e8}\u00f2\u0006_B\u0019j\u00b4\u00f3s\u00ea+\u00cb\u0010~?\u00dca\u00e5\u0099\u0085K\u00ff\u008a\u00f1\u0018 \u00eaP\u0013\u0018\u00cfF\u009ec\u00e5m\u00d3\u00b8\u007f\u00cb\u0018\u00e14\u00f5~\u00ea\u0017I)?\u00c4\u009e\u0095#\u0018\u00df\u00c8\u0012\u00eb<\u00ce\u0088\u00d5\u0087\u00b4P\u0010\u00cb\u00a9Q\u0001\u00b3\u0001\u00acAH\u0004\u008f\u00be(\u000e\u00d5|\u0086\u00faq]R\u0001\u0089\u0090\u0081\u00bb\u0005\u00b8+\u00e0}\u00cb\u00fbJ\u00f7\r\u0088\u009d\u00c4:\u00d5\u00da\u00a9\u00e3\u00e1\u00b2Jo\u00f6\u00f2\u00b5R\u0001\u0018\u00c9\u00a8h!\u0091\u00f6\u00b8\u00b3\u00867\u008a\u00f6A\u00bbv\u001cT\u0000\u00c0\u00c0\u0006a\u00a1\u00e9\u0018\u00bc\u00e12`^h`\u00ca\u00f2\u00e2+\u0081\u0083\u00bd\u00c4+\u0086\u00d6$\u0002\u0006\u00dd\u000e\u00a9\u0018\u00ab\u007f\u00e0\u00bc4\u00d0\u0003*\u00f7f \u00f6~\u00b2\u00c15D\u0087\u00c9\u009b\u00d1Y\u0010*\u0018\u00c3\u00ec\u00e2\u00edw\u00c0\f\u0003\u00de\u00efV\u00f4\u00d3\tW\u00d9\u00ba\u00ea\u00bf\u00a2q2\u00ed\u00c9\u0098I\u00f0\u009a\u00f2K\u00a6JX}\u00105\u00e7\u00cdIR\u00fbJ\u00e7\u00b8\u001b\u00f9\u00f1\u00d3rT\u0094U\nK\u00baOm\u00c0\u0005@f\u00d2\u00c4,\u00c8\u00ab\u00ea\u009a:\u0004a\u0086\u00c8,\u008d\u0000\u00af\u00eb\u00b6\u00fbd\u00d8<\u0088s\u00fa\u0014)d$\u00fc\u00ae\u008d\u00eb\u009c\u00ff]\u0011\u00a0\u0085\u0013\u0083\u008bLF\u00ef\u00d4\u00fb\u00bcg;\\\u00a2\u00c6b\u00ce8=\u00f3Z\u000f\u008a\u00f7\u009c$\u008cq\u00e6b\fRoFp\u00e2\u00aaq\u0097+\u00c6\u0011T\u00d31>3\u00f1eJ\u008eo\u001f\u00bc\u0084,\u00cf\u0011A\u00e9\t\f\u00abS\u0093\u008b[\u00d4\u00b4&\u001d\u00d0\u00bcM\u00d0g\u008fu\u0010\u009e\u00adQ\u0013+\r\u00e7\u00c4\u009f\u00e7\u0088\u00d0\u00a8\u00c9\u0092\u00ec".length();
                        var14_12 = 32;
                        var13_13 = -1;
lbl26:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_13;
                            EnumHolder136 = var15_10.substring(ReflectionUtil156, ReflectionUtil156 + var14_12);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl31:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = AutoTrader.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            var15_10 = ":\u00b1\u00d6\u008e\u009f\u00eb\u009fh\u00be\u00038\u00c7\u00a2\u0086t*\u0098\r\u0088\u00bd\u00fa!\u00d1\" \"\u00d9\u0094A\u008d7\u00b7\u0017[\u0090\u00e5\u0085X\u00d38\u000b\u00f6G@\u00d3\u008a\u00ca\u00bb\u00801\u00824rZu\u00b1I";
                            var17_11 = ":\u00b1\u00d6\u008e\u009f\u00eb\u009fh\u00be\u00038\u00c7\u00a2\u0086t*\u0098\r\u0088\u00bd\u00fa!\u00d1\" \"\u00d9\u0094A\u008d7\u00b7\u0017[\u0090\u00e5\u0085X\u00d38\u000b\u00f6G@\u00d3\u008a\u00ca\u00bb\u00801\u00824rZu\u00b1I".length();
                            var14_12 = 24;
                            var13_13 = -1;
lbl40:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_13;
                                EnumHolder136 = var15_10.substring(ReflectionUtil157, ReflectionUtil157 + var14_12);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl45:
                        // 1 sources

                        while (true) {
                            var18_8[var16_9++] = AutoTrader.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_14 = var11_6.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl57:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoTrader.d = var18_8;
                AutoTrader.e = new String[28];
                AutoTrader.l = new HashMap<K, V>(13);
                var0_15 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_16 = 1; var1_16 < 8; ++var1_16) {
                    v10 = v10;
                    v10[var1_16] = (byte)(var20 << var1_16 * 8 >>> 56);
                }
                var0_15.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_17 = new long[10];
                var3_18 = 0;
                var4_19 = "\u00b4\u00b1\u00fc\u00cb\t\u00f5n;t\u00b6\u00b9\u00da>\u0012\u0082\u000fi\u00d5#\u00d6\u00bdr/\u008bN\u00bbl\u0080\u00d4\u00b5a\"+\u0004tPf)HR\u00e8:\u00de3G\u00ceB\u0012(5\u00ed\u00be)\u0013\u0089\u0097\u00e3\u0098\u000fo\u00e9\u0095&[";
                var5_20 = "\u00b4\u00b1\u00fc\u00cb\t\u00f5n;t\u00b6\u00b9\u00da>\u0012\u0082\u000fi\u00d5#\u00d6\u00bdr/\u008bN\u00bbl\u0080\u00d4\u00b5a\"+\u0004tPf)HR\u00e8:\u00de3G\u00ceB\u0012(5\u00ed\u00be)\u0013\u0089\u0097\u00e3\u0098\u000fo\u00e9\u0095&[".length();
                var2_21 = 0;
                while (true) {
                    var7_22 = var4_19.substring(var2_21, var2_21 += 8).getBytes("ISO-8859-1");
                    v11 = var6_17;
                    v12 = var3_18++;
                    v13 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl84:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_21 < var5_20) ** continue;
                    var4_19 = "I*\u0084\u00bbu\u00ebQ2\u009e[\u00ebQ\u00c0\u00f2\u00b8\u00b4";
                    var5_20 = "I*\u0084\u00bbu\u00ebQ2\u009e[\u00ebQ\u00c0\u00f2\u00b8\u00b4".length();
                    var2_21 = 0;
                    while (true) {
                        var7_22 = var4_19.substring(var2_21, var2_21 += 8).getBytes("ISO-8859-1");
                        v11 = var6_17;
                        v12 = var3_18++;
                        v13 = ((long)var7_22[0] & 255L) << 56 | ((long)var7_22[1] & 255L) << 48 | ((long)var7_22[WatermarkWidget] & 255L) << 40 | ((long)var7_22[3] & 255L) << 32 | ((long)var7_22[4] & 255L) << 24 | ((long)var7_22[5] & 255L) << 16 | ((long)var7_22[6] & 255L) << 8 | (long)var7_22[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl97:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_21 < var5_20) ** continue;
                    break block21;
                    break;
                }
            }
            var8_23 = v13;
            var10_24 = var0_15.doFinal(new byte[]{(byte)(var8_23 >>> 56), (byte)(var8_23 >>> 48), (byte)(var8_23 >>> 40), (byte)(var8_23 >>> 32), (byte)(var8_23 >>> 24), (byte)(var8_23 >>> 16), (byte)(var8_23 >>> 8), (byte)var8_23});
            v15 = ((long)var10_24[0] & 255L) << 56 | ((long)var10_24[1] & 255L) << 48 | ((long)var10_24[WatermarkWidget] & 255L) << 40 | ((long)var10_24[3] & 255L) << 32 | ((long)var10_24[4] & 255L) << 24 | ((long)var10_24[5] & 255L) << 16 | ((long)var10_24[6] & 255L) << 8 | (long)var10_24[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl110:
                // 1 sources

                ** continue;
            }
        }
        AutoTrader.g = var6_17;
        AutoTrader.i = new Integer[10];
        679959487893251654L ^ var20;
        var32_25 = new KProperty[6];
        3434381848945527111L ^ var20;
        8899258450025120439L ^ var20;
        var32_25[0] = Reflection.property1(new PropertyReference1Impl(AutoTrader.class, "buy", "getBuy()Z", 0));
        5936216357913281858L ^ var20;
        4758444479919428187L ^ var20;
        var32_25[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoTrader.class, "buyItem", "getBuyItem()Lsu/catlean/ItemsValue;", 0));
        7086007383607378807L ^ var20;
        8015913892965637998L ^ var20;
        var32_25[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoTrader.class, "sell", "getSell()Z", 0));
        4437625261742464843L ^ var20;
        3320273137998737714L ^ var20;
        var32_25[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoTrader.class, "sellItem", "getSellItem()Lsu/catlean/ItemsValue;", 0));
        2450433333656596514L ^ var20;
        3641853830282506949L ^ var20;
        var32_25[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoTrader.class, "interactDelay", "getInteractDelay()I", 0));
        306674216698329917L ^ var20;
        35996260086128284L ^ var20;
        var32_25[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoTrader.class, "tradeDelay", "getTradeDelay()I", 0));
        AutoTrader.V = var32_25;
        AutoTrader.k = new AutoTrader(var30_5);
        2775956722014503865L ^ var20;
        1791585114155915153L ^ var20;
        AutoTrader.y = SettingFactory.R(AutoTrader.k, "buy", true, null, null, 12, var28_4, null);
        7779196720075329817L ^ var20;
        4315668530861678381L ^ var20;
        AutoTrader.Y = SettingFactory.M((ModuleApi)AutoTrader.k, "buy-item", new ItemsValue(var24_2, null, 1, null), null, null, var26_3, 12, null);
        2058294106475680228L ^ var20;
        4315668530861678381L ^ var20;
        AutoTrader.w = SettingFactory.R(AutoTrader.k, "sell", false, null, null, 12, var28_4, null);
        1674193521141040594L ^ var20;
        4315668530861678381L ^ var20;
        AutoTrader.T = SettingFactory.M((ModuleApi)AutoTrader.k, "sell-item", new ItemsValue(var24_2, null, 1, null), null, null, var26_3, 12, null);
        238911577324580605L ^ var20;
        4315668530861678381L ^ var20;
        4356207692289837203L ^ var20;
        7529734983095088186L ^ var20;
        AutoTrader.c = SettingFactory.o(AutoTrader.k, "open-delay", 12, new IntRange(0, 40), var22Fixall, null, null, 24, null);
        8480791196406800555L ^ var20;
        318241970181409557L ^ var20;
        6320726281834622305L ^ var20;
        AutoTrader.R = SettingFactory.o(AutoTrader.k, "trade-delay", 3, new IntRange(0, 40), var22Fixall, null, null, 24, null);
        AutoTrader.K = new LinkedHashMap<K, V>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6D1D;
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
                throw new RuntimeException("su/catlean/AutoTrader", exception);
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
            AutoTrader.e[n11] = AutoTrader.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoTrader.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoTrader" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1534;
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
                throw new RuntimeException("su/catlean/AutoTrader", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoTrader.i[n11] = n12;
        }
        return i[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoTrader.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoTrader" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoTrader.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoTrader.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

