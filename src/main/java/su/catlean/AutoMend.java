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
import java.util.List;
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
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.AsyncTerrainLoader;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil03;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil19;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.AutoCrystal;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.DamageData;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn25;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.EntityUtil28;
import su.catlean.InputManager;
import su.catlean.EntityUtil31;
import su.catlean.SpeedMine;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;

public final class AutoMend
extends ModuleBase {
    @NotNull
    public static final AutoMend W;
    static final KProperty[] R;
    @NotNull
    private static final LambdaFn29 J;
    @NotNull
    private static final LambdaFn29 d;
    @NotNull
    private static final BooleanSetting P;
    @NotNull
    private static final LambdaFn29 L;
    @NotNull
    private static final LambdaFn36 U;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final BooleanSetting l;
    @NotNull
    private static final BooleanSetting i;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final ReflectionUtil84 M;
    private static boolean m;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] k;
    private static final Map n;

    private AutoMend(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2BAD9802F024L;
        long cfr_ignored_0 = 0x19A8FD602FA1C9AAL ^ l10;
        super(l11, "auto-mend", CategoryRegistry.e(), null, 4, null);
    }

    private final int s(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4E51A602EF82L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)J.k((short)n10, this, R[0], (short)n11, n12)).intValue();
    }

    private final int x(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x49B1F39B8833L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)d.k((short)n10, this, R[1], (short)n11, n12)).intValue();
    }

    private final boolean M(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x526AFDE5A2C7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)P.k((short)n10, this, R[WatermarkWidget], (short)n11, n12);
    }

    private final int H(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x147B78735E6BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)L.k((short)n10, this, R[3], (short)n11, n12)).intValue();
    }

    private final SettingGroup y(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x48E533DABEE4L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)U.k((short)n12, this, R[4], (short)n13, n14);
    }

    private final boolean U(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x23C7D1CE6B4BL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, R[5], (short)n11, n12);
    }

    private final boolean k(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x343EF9A7F837L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)l.k((short)n10, this, R[AutoMend.c("y", (int)5485, (long)(0x36879285DB14960EL ^ l10))], (short)n11, n12);
    }

    private final boolean d(byte by2, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x5687311C90A1L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)i.k((short)n12, this, R[AutoMend.c("y", (int)21187, (long)(0x56FE5B9D20843930L ^ l10))], (short)n13, n14);
    }

    private final boolean w(long l10, int n10) {
        long l11 = (l10 << 32 | (long)n10 << 32 >>> 32) ^ b;
        long l12 = l11 ^ 0x4CC5F3DEB2D5L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return (Boolean)x.k((short)n11, this, R[AutoMend.c("y", (int)28798, (long)(0x27BA8A736BEA39F1L ^ l11))], (short)n12, n13);
    }

    @NotNull
    public final ReflectionUtil84 C() {
        return M;
    }

    public final boolean b() {
        return m;
    }

    public final void Z(boolean bl2) {
        m = bl2;
    }

    @Override
    public void a(long l10) {
        m = false;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow(priority=-10)
    private final void k(PlayerUpdateEvent var1Fixall) {
        block190: {
            block191: {
                block186: {
                    block187: {
                        block188: {
                            block179: {
                                block180: {
                                    block185: {
                                        block184: {
                                            block183: {
                                                block181: {
                                                    block182: {
                                                        block172: {
                                                            block173: {
                                                                block178: {
                                                                    block177: {
                                                                        block176: {
                                                                            block174: {
                                                                                block175: {
                                                                                    block170: {
                                                                                        block168: {
                                                                                            block169: {
                                                                                                block167: {
                                                                                                    block165: {
                                                                                                        block166: {
                                                                                                            block162: {
                                                                                                                block160: {
                                                                                                                    block161: {
                                                                                                                        block158: {
                                                                                                                            block155: {
                                                                                                                                block157: {
                                                                                                                                    block156: {
                                                                                                                                        block154: {
                                                                                                                                            block153: {
                                                                                                                                                block151: {
                                                                                                                                                    block152: {
                                                                                                                                                        block149: {
                                                                                                                                                            block150: {
                                                                                                                                                                block147: {
                                                                                                                                                                    block148: {
                                                                                                                                                                        block145: {
                                                                                                                                                                            block146: {
                                                                                                                                                                                block141: {
                                                                                                                                                                                    block139: {
                                                                                                                                                                                        block142: {
                                                                                                                                                                                            block143: {
                                                                                                                                                                                                block140: {
                                                                                                                                                                                                    EnumHolder135 = var2_2 = AutoMend.b ^ 129175652094832L;
                                                                                                                                                                                                    Proxy = EnumHolder135 ^ 42337422954182L;
                                                                                                                                                                                                    var4_3 = (int)(Proxy >>> 48);
                                                                                                                                                                                                    var5_4 = (int)(Proxy << 16 >>> 48);
                                                                                                                                                                                                    var6_5 = (int)(Proxy << 32 >>> 32);
                                                                                                                                                                                                    ShaderManager = EnumHolder135 ^ 110722882047445L;
                                                                                                                                                                                                    var7_6 = (int)(ShaderManager >>> 48);
                                                                                                                                                                                                    var8_7 = (int)(ShaderManager << 16 >>> 32);
                                                                                                                                                                                                    var9_8 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                                                                                                    var10_9 = EnumHolder135 ^ 95419284866458L;
                                                                                                                                                                                                    var12_10 = EnumHolder135 ^ 24126433687325L;
                                                                                                                                                                                                    var14_11 = EnumHolder135 ^ 45008435170436L;
                                                                                                                                                                                                    var16_12 = EnumHolder135 ^ 37948192390440L;
                                                                                                                                                                                                    var18_13 = EnumHolder135 ^ 24081278174058L;
                                                                                                                                                                                                    var20_14 = EnumHolder135 ^ 67235792504690L;
                                                                                                                                                                                                    var22_15 = EnumHolder135 ^ 116944314465666L;
                                                                                                                                                                                                    var24_16 = EnumHolder135 ^ 15658686753182L;
                                                                                                                                                                                                    var26_17 = EnumHolder135 ^ 49502208372644L;
                                                                                                                                                                                                    Internal36 = EnumHolder135 ^ 12411687080824L;
                                                                                                                                                                                                    var28_18 = Internal36 >>> 32;
                                                                                                                                                                                                    var30_19 = (int)(Internal36 << 32 >>> 32);
                                                                                                                                                                                                    var31_20 = EnumHolder135 ^ 65474149183652L;
                                                                                                                                                                                                    var33_21 = EnumHolder135 ^ 116671043904960L;
                                                                                                                                                                                                    var35_22 = EnumHolder135 ^ 5121690355808L;
                                                                                                                                                                                                    ReflectionUtil156 = EnumHolder135 ^ 52867260885484L;
                                                                                                                                                                                                    var37_23 = (int)(ReflectionUtil156 >>> 32);
                                                                                                                                                                                                    var38_24 = (int)(ReflectionUtil156 << 32 >>> 48);
                                                                                                                                                                                                    var39_25 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                                                                                                                                                    var40_26 = EnumHolder135 ^ 110277314202342L;
                                                                                                                                                                                                    var42_27 = EnumHolder135 ^ 119178076599997L;
                                                                                                                                                                                                    var44_28 = EnumHolder135 ^ 127211970124186L;
                                                                                                                                                                                                    EnumHolder136 = EnumHolder135 ^ 18739226554636L;
                                                                                                                                                                                                    var46_29 = (int)(EnumHolder136 >>> 56);
                                                                                                                                                                                                    var47_30 = (int)(EnumHolder136 << 8 >>> 32);
                                                                                                                                                                                                    var48_31 = (int)(EnumHolder136 << 40 >>> 40);
                                                                                                                                                                                                    EnumHolder137 = EnumHolder135 ^ 125160867289441L;
                                                                                                                                                                                                    var49_32 = (int)(EnumHolder137 >>> 56);
                                                                                                                                                                                                    var50_33 = EnumHolder137 << 8 >>> 8;
                                                                                                                                                                                                    var52_34 = EnumHolder135 ^ 105504681971049L;
                                                                                                                                                                                                    ReflectionUtil157 = EnumHolder135 ^ 112646025443690L;
                                                                                                                                                                                                    var54_35 = (int)(ReflectionUtil157 >>> 32);
                                                                                                                                                                                                    var55_36 = (int)(ReflectionUtil157 << 32 >>> 48);
                                                                                                                                                                                                    var56_37 = (int)(ReflectionUtil157 << 48 >>> 48);
                                                                                                                                                                                                    var57_38 = EnumHolder135 ^ 10847073029679L;
                                                                                                                                                                                                    var59_39 = EnumHolder135 ^ 103300729447046L;
                                                                                                                                                                                                    var64_40 = new Item[1];
                                                                                                                                                                                                    5712566096270759547L ^ var2_2;
                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(Items.EXPERIENCE_BOTTLE, "EXPERIENCE_BOTTLE");
                                                                                                                                                                                                    var63_42 = ItemUtil.I.b(var64_40, var31_20);
                                                                                                                                                                                                    var62_43 = "[Ljava.lang.String;@14fc9bd";
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    RenderUtil08 = this.k(var44_28);
                                                                                                                                                                                                                    if (var62_43 == null) break block139;
                                                                                                                                                                                                                    if (RenderUtil08) {
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    ** GOTO lbl126
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (NumberFormatException ItemUtil10) {
                                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                                }
                                                                                                                                                                                                                v10 = Mc.r(var33_21).isBreakingBlock();
                                                                                                                                                                                                                if (var62_43 == null) break block140;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NumberFormatException v11) {
                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                            }
                                                                                                                                                                                                            if (v10) break block141;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException v12) {
                                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v10 = ((Collection)SpeedMine.m.k()).isEmpty();
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NumberFormatException v13) {
                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                try {
                                                                                                                                                                                                    if (var62_43 == null) break block142;
                                                                                                                                                                                                    if (v10) break block143;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v14) {
                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                }
                                                                                                                                                                                                v10 = true;
                                                                                                                                                                                                break block142;
                                                                                                                                                                                            }
                                                                                                                                                                                            v10 = false;
                                                                                                                                                                                        }
                                                                                                                                                                                        try {
                                                                                                                                                                                            block144: {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        if (!v10) break block144;
                                                                                                                                                                                                        RenderUtil08 = SpeedMine.m.S(var37_23, (char)var38_24, var39_25);
                                                                                                                                                                                                        if (var62_43 == null) break block139;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NumberFormatException v15) {
                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (RenderUtil08) break block141;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException v16) {
                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            8540235222907379865L ^ var2_2;
                                                                                                                                                                                            RenderUtil08 = AutoMend.M.C(500, var22_15);
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NumberFormatException v17) {
                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (var62_43 == null) break block145;
                                                                                                                                                                                        if (RenderUtil08) break block146;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v18) {
                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                                return;
                                                                                                                                                                            }
                                                                                                                                                                            RenderUtil08 = this.U(var40_26);
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    if (var62_43 == null) break block147;
                                                                                                                                                                                    if (!RenderUtil08) break block148;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v19) {
                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                }
                                                                                                                                                                                RenderUtil08 = MovementEngine.v.Y(var54_35, (short)var55_36, (short)var56_37);
                                                                                                                                                                                if (var62_43 == null) break block147;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v20) {
                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                            }
                                                                                                                                                                            if (!RenderUtil08) break block148;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v21) {
                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                        }
                                                                                                                                                                        return;
                                                                                                                                                                    }
                                                                                                                                                                    RenderUtil08 = this.d((byte)var46_29, var47_30, var48_31);
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            if (var62_43 == null) break block149;
                                                                                                                                                                            if (!RenderUtil08) break block150;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v22) {
                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                        }
                                                                                                                                                                        RenderUtil08 = Mc.f(var35_22).isUsingItem();
                                                                                                                                                                        if (var62_43 == null) break block149;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NumberFormatException v23) {
                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                    }
                                                                                                                                                                    if (!RenderUtil08) break block150;
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException v24) {
                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                }
                                                                                                                                                                return;
                                                                                                                                                            }
                                                                                                                                                            RenderUtil08 = this.w(var28_18, var30_19);
                                                                                                                                                        }
                                                                                                                                                        try {
                                                                                                                                                            if (var62_43 == null) break block151;
                                                                                                                                                            if (RenderUtil08) {
                                                                                                                                                            }
                                                                                                                                                            break block152;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v25) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        v26 = BlockPos.ofFloored((Position)((Position)this.W(var20_14, (Entity)Mc.f(var35_22))));
                                                                                                                                                        3099446011286263604L ^ var2_2;
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v26, "containing(...)");
                                                                                                                                                        var61_44 = v26;
                                                                                                                                                        try {
                                                                                                                                                            RenderUtil08 = AsyncTerrainLoader.f.F((char)var4_3, (short)var5_4, var6_5, var61_44);
                                                                                                                                                            if (var62_43 == null) break block151;
                                                                                                                                                            if (RenderUtil08) break block152;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v27) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        return;
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        v28 = AutoCrystal.V;
                                                                                                                                                        if (var62_43 == null) break block153;
                                                                                                                                                        RenderUtil08 = v28.Z(var42_27);
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v29) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                if (!RenderUtil08) break block155;
                                                                                                                                                v28 = AutoCrystal.V;
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    v30 /* !! */  = v28.A7();
                                                                                                                                                    if (var62_43 == null) break block154;
                                                                                                                                                    if (v30 /* !! */  == null) break block155;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v31) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                                v30 /* !! */  = AutoCrystal.V.A8().get();
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v32) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                if (var62_43 == null) break block156;
                                                                                                                                                if (v30 /* !! */  == null) break block155;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v33) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                            v34 = AutoCrystal.V.A8().get();
                                                                                                                                            v30 /* !! */  = v34;
                                                                                                                                            Intrinsics.checkNotNull(v34);
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v35) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        cfr_temp_0 = ((DamageData)v30 /* !! */ ).R().e() - 4.0f;
                                                                                                                                        v36 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                                                                                                        if (var62_43 == null) break block157;
                                                                                                                                        if (v36 <= 0) break block155;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v37) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                    v36 = (float)false;
                                                                                                                                }
                                                                                                                                AutoMend.m = v36;
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            v38 = Mc.i((char)var7_6, var8_7, (short)var9_8).getEntities();
                                                                                                                            1377614822382246743L ^ var2_2;
                                                                                                                            Intrinsics.checkNotNullExpressionValue(v38, "entitiesForRendering(...)");
                                                                                                                            var65_45 = v38;
                                                                                                                            var66_47 = false;
                                                                                                                            var67_49 = var65_45;
                                                                                                                            var68_50 = new ArrayList<E>();
                                                                                                                            var69_51 = false;
                                                                                                                            var70_54 = var67_49.iterator();
                                                                                                                            while (var70_54.hasNext()) {
                                                                                                                                block159: {
                                                                                                                                    var71_57 = var70_54.next();
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            v39 = var71_57 instanceof ItemEntity;
                                                                                                                                            if (var62_43 == null) break block158;
                                                                                                                                            if (var62_43 == null) break block159;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v40) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                        if (!v39) continue;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v41) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                    var68_50.add(var71_57);
                                                                                                                                }
                                                                                                                                if (var62_43 != null) continue;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            var65_45 = (List)var68_50;
                                                                                                                            var66_47 = false;
                                                                                                                            try {
                                                                                                                                v42 = var65_45;
                                                                                                                                if (var62_43 == null) break block160;
                                                                                                                                v39 = v42 instanceof Collection;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v43) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (!v39) break block161;
                                                                                                                                    v42 = (Collection)var65_45;
                                                                                                                                    if (var62_43 == null) break block160;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v44) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                                if (!v42.isEmpty()) break block161;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v45) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            v46 = 0;
                                                                                                                            break block162;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v47) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v42 = var65_45;
                                                                                                                }
                                                                                                                block123: for (Iterable<E> var68_50 : v42) {
                                                                                                                    var69_52 = (ItemEntity)var68_50;
                                                                                                                    var70_55 = false;
                                                                                                                    v48 = Intrinsics.areEqual(var69_52.getStack().getItem(), Items.EXPERIENCE_BOTTLE);
                                                                                                                    do {
                                                                                                                        block164: {
                                                                                                                            block163: {
                                                                                                                                if (var62_43 != null) {
                                                                                                                                    try {
                                                                                                                                        if (v48 == 0) break block163;
                                                                                                                                        cfr_tempFixall = AutoMend.W.W(var20_14, (Entity)var69_52).distanceTo(AutoMend.W.W(var20_14, (Entity)Mc.f(var35_22))) - 1.0;
                                                                                                                                        v48 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v49) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    if (var62_43 == null) break block164;
                                                                                                                                    if (v48 >= 0) break block163;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v50) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                                v48 = 1;
                                                                                                                                break block164;
                                                                                                                            }
                                                                                                                            v48 = 0;
                                                                                                                        }
                                                                                                                        if (v48 == 0) continue block123;
                                                                                                                        v51 = true;
                                                                                                                    } while (var62_43 == null);
                                                                                                                    break block162;
                                                                                                                }
                                                                                                                v46 = 0;
                                                                                                            }
                                                                                                            var64_41 = v46;
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v52 = var64_41;
                                                                                                                            if (var62_43 == null) break block165;
                                                                                                                            if (v52 == 0) break block166;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v53) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        v52 = (int)this.M(var18_13);
                                                                                                                        if (var62_43 == null) break block165;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v54) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    if (v52 == 0) break block166;
                                                                                                                }
                                                                                                                catch (NumberFormatException v55) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                v56 = 100.0f;
                                                                                                                break block167;
                                                                                                            }
                                                                                                            catch (NumberFormatException v57) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                        }
                                                                                                        v52 = this.x(var24_16);
                                                                                                    }
                                                                                                    v56 = v52;
                                                                                                }
                                                                                                var65_46 = v56;
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                v58 = var64_41;
                                                                                                                if (var62_43 == null) break block168;
                                                                                                                if (v58 == 0) break block169;
                                                                                                            }
                                                                                                            catch (NumberFormatException v59) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            v58 = (int)this.M(var18_13);
                                                                                                            if (var62_43 == null) break block168;
                                                                                                        }
                                                                                                        catch (NumberFormatException v60) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        if (v58 == 0) break block169;
                                                                                                    }
                                                                                                    catch (NumberFormatException v61) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    v62 = 100.0f;
                                                                                                    break block170;
                                                                                                }
                                                                                                catch (NumberFormatException v63) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            v58 = this.s(var57_38);
                                                                                        }
                                                                                        v62 = v58;
                                                                                    }
                                                                                    var66_48 = v62;
                                                                                    var68_50 = EntityUtil31.w(var59_39, Mc.f(var35_22));
                                                                                    var69_53 = false;
                                                                                    var70_56 = var68_50;
                                                                                    var71_57 = new ArrayList<E>();
                                                                                    var72_61 = false;
                                                                                    var73_66 = var70_56.iterator();
                                                                                    while (var73_66.hasNext()) {
                                                                                        block171: {
                                                                                            var74_69 = var73_66.next();
                                                                                            var75_70 = (ItemStack)var74_69;
                                                                                            var76_71 = false;
                                                                                            try {
                                                                                                v64 = Enchantments.MENDING;
                                                                                                2661229036314662183L ^ var2_2;
                                                                                                Intrinsics.checkNotNullExpressionValue(v64, "MENDING");
                                                                                                v65 = su.catlean.ItemUtil03.Q(var75_70, var52_34, v64);
                                                                                                if (var62_43 == null) break block171;
                                                                                                if (!v65) continue;
                                                                                            }
                                                                                            catch (NumberFormatException v66) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            v65 = var71_57.add(var74_69);
                                                                                        }
                                                                                        if (var62_43 != null) continue;
                                                                                        break;
                                                                                    }
                                                                                    var67_49 = (List)var71_57;
                                                                                    try {
                                                                                        v67 = AutoMend.m;
                                                                                        if (var62_43 == null) break block172;
                                                                                        if (v67 != 0) break block173;
                                                                                    }
                                                                                    catch (NumberFormatException v68) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    var70_56 = ((Iterable)var67_49).iterator();
                                                                                    try {
                                                                                        try {
                                                                                            v69 = var70_56;
                                                                                            if (var62_43 == null) break block174;
                                                                                            if (v69.hasNext()) break block175;
                                                                                        }
                                                                                        catch (NumberFormatException v70) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        v71 = null;
                                                                                        break block176;
                                                                                    }
                                                                                    catch (NumberFormatException v72) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                v69 = var70_56.next();
                                                                            }
                                                                            var71_57 = (ItemStack)v69;
                                                                            var72_61 = false;
                                                                            var71_58 = AutoMend.W.d((ItemStack)var71_57, var12_10);
                                                                            while (var70_56.hasNext()) {
                                                                                var72_62 = (ItemStack)var70_56.next();
                                                                                var73_67 = false;
                                                                                var72_63 = AutoMend.W.d(var72_62, var12_10);
                                                                                var71_58 = Math.min(var71_58, var72_63);
                                                                                try {
                                                                                    if (var62_43 != null) {
                                                                                        if (var62_43 != null) continue;
                                                                                        break;
                                                                                    }
                                                                                    break block177;
                                                                                }
                                                                                catch (NumberFormatException v73) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            v71 = Float.valueOf(var71_58);
                                                                        }
                                                                        try {
                                                                            if (v71 == null) break block177;
                                                                            v74 = v71.floatValue();
                                                                            break block178;
                                                                        }
                                                                        catch (NumberFormatException v75) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v74 = 100.0f;
                                                                }
                                                                try {
                                                                    try {
                                                                        cfr_temp_2 = v74 - var66_48;
                                                                        v67 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                                                        if (var62_43 == null) break block172;
                                                                        if (v67 >= 0) break block173;
                                                                    }
                                                                    catch (NumberFormatException v76) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    AutoMend.m = true;
                                                                }
                                                                catch (NumberFormatException v77) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            v67 = AutoMend.m;
                                                        }
                                                        try {
                                                            if (var62_43 == null) break block179;
                                                            if (v67 == 0) break block180;
                                                        }
                                                        catch (NumberFormatException v78) {
                                                            throw new NumberFormatException();
                                                        }
                                                        var70_56 = ((Iterable)var67_49).iterator();
                                                        try {
                                                            try {
                                                                v79 = var70_56;
                                                                if (var62_43 == null) break block181;
                                                                if (v79.hasNext()) break block182;
                                                            }
                                                            catch (NumberFormatException v80) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v81 = null;
                                                            break block183;
                                                        }
                                                        catch (NumberFormatException v82) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    v79 = var70_56.next();
                                                }
                                                var71_59 = (ItemStack)v79;
                                                var72_61 = false;
                                                var71_60 = AutoMend.W.d(var71_59, var12_10);
                                                while (var70_56.hasNext()) {
                                                    var72_64 = (ItemStack)var70_56.next();
                                                    var73_68 = false;
                                                    var72_65 = AutoMend.W.d(var72_64, var12_10);
                                                    var71_60 = Math.min(var71_60, var72_65);
                                                    try {
                                                        if (var62_43 != null) {
                                                            if (var62_43 != null) continue;
                                                            break;
                                                        }
                                                        break block184;
                                                    }
                                                    catch (NumberFormatException v83) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v81 = Float.valueOf(var71_60);
                                            }
                                            try {
                                                if (v81 == null) break block184;
                                                v84 = v81.floatValue();
                                                break block185;
                                            }
                                            catch (NumberFormatException v85) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v84 = 100.0f;
                                    }
                                    try {
                                        try {
                                            cfr_temp_3 = v84 - var65_46;
                                            v67 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1);
                                            if (var62_43 == null) break block179;
                                            if (v67 < 0) break block180;
                                        }
                                        catch (NumberFormatException v86) {
                                            throw new NumberFormatException();
                                        }
                                        AutoMend.m = false;
                                    }
                                    catch (NumberFormatException v87) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v67 = Mc.f(var35_22).isGliding();
                            }
                            try {
                                block189: {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (var62_43 == null) break block186;
                                                        if (v67 == 0) {
                                                        }
                                                        break block187;
                                                    }
                                                    catch (NumberFormatException v88) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v89 = Mc.i((char)var7_6, var8_7, (short)var9_8).getBlockState(BlockPos.ofFloored((Position)((Position)this.W(var20_14, (Entity)Mc.f(var35_22)))).down()).isReplaceable();
                                                    if (var62_43 == null) break block188;
                                                }
                                                catch (NumberFormatException v90) {
                                                    throw new NumberFormatException();
                                                }
                                                if (v89) {
                                                }
                                                break block189;
                                            }
                                            catch (NumberFormatException v91) {
                                                throw new NumberFormatException();
                                            }
                                            v67 = (int)Mc.i((char)var7_6, var8_7, (short)var9_8).getBlockState(BlockPos.ofFloored((Position)((Position)this.W(var20_14, (Entity)Mc.f(var35_22)))).down(WatermarkWidget)).isReplaceable();
                                            if (var62_43 == null) break block186;
                                        }
                                        catch (NumberFormatException v92) {
                                            throw new NumberFormatException();
                                        }
                                        if (v67 != 0) break block187;
                                    }
                                    catch (NumberFormatException v93) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v89 = var63_42.y();
                            }
                            catch (NumberFormatException v94) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            if (var62_43 == null) break block190;
                            if (v89) break block191;
                        }
                        catch (NumberFormatException v95) {
                            throw new NumberFormatException();
                        }
                    }
                    v67 = 0;
                }
                AutoMend.m = v67;
            }
            v89 = AutoMend.m;
        }
        if (v89) {
            var68_50 = EntityUtil19.Y.x(var10_9, (PlayerEntity)Mc.f(var35_22), (int)Math.ceil((float)EntityUtil28.h(EntityUtil28.o, null, 1, var26_17, null) / 50.0f));
            8952317205328818809L ^ var2_2;
            InputManager.Z.l(var14_11, new LambdaFn25(var16_12, Rotation.g.Q((byte)var49_32, var50_33, (Vec3d)var68_50), 150, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, x(su.catlean.SearchInvResult ), ()Lkotlin/Unit;)((SearchInvResult)var63_42)));
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    private final float d(ItemStack itemStack, long l10) {
        int n10;
        block9: {
            CallSite callSite;
            block8: {
                l10 = b ^ l10;
                callSite = ReflectionInterop.a("A", (long)2636531496244913765L, (long)l10);
                try {
                    try {
                        n10 = itemStack.isEmpty();
                        if (callSite == null) break block8;
                        if (n10 != 0) return 100.0f;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = itemStack.getMaxDamage();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                try {
                    if (callSite == null) return (float)n10 / (float)itemStack.getMaxDamage() * 100.0f;
                    if (n10 != 0) break block9;
                    return 100.0f;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        n10 = itemStack.getMaxDamage() - itemStack.getDamage();
        return (float)n10 / (float)itemStack.getMaxDamage() * 100.0f;
    }

    private static final Unit x(SearchInvResult s12) {
        long l10;
        long l11 = l10 = b ^ 0x2CEE4DDBA3EEL;
        long l12 = l11 ^ 0xA65189E0F58L;
        long l13 = l11 ^ 0x3D9CB770C3CBL;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 48);
        int n12 = (int)(l13 << 48 >>> 48);
        ItemUtil.I.G(n10, (char)n11, s12.I(), W.H(l12), (char)n12);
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
                        AutoMend.b = KeyCombiner.a(7561386438464491122L, 6976881431748854919L, MethodHandles.lookup().lookupClass()).a(250084407642337L);
                        EnumHolder135 = var20 = AutoMend.b ^ 4764328252686L;
                        var22Fixall = EnumHolder135 ^ 119578758111858L;
                        var24_2 = EnumHolder135 ^ 105448375531377L;
                        var26_3 = EnumHolder135 ^ 133210425671254L;
                        var28_4 = EnumHolder135 ^ 83260027038900L;
                        Proxy = EnumHolder135 ^ 138814802336055L;
                        var30_5 = (int)(Proxy >>> 32);
                        var31_6 = (int)(Proxy << 32 >>> 48);
                        var32_7 = (int)(Proxy << 48 >>> 48);
                        AutoMend.f = new HashMap<K, V>(13);
                        var11_8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_9 = 1; var12_9 < 8; ++var12_9) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_9] = (byte)(var20 << var12_9 * 8 >>> 56);
                        }
                        var11_8.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_10 = new String[32];
                        var16_11 = 0;
                        var15_12 = "6\u0085+\u00edk\u00c6I\u00a0S\u00f9\u00bdF\u00042\u00eb\u00c1(z\u00e74\u00c3\u00aa_\u0082\u00be\u0014\u0094\u00d0?\u00f24\u00c6t\n&\u0001\u00d7\u00ae>\u00f4\u00e2\u0010\u00bfI{]\u00eb\u00e1O\u0086\u0018\u00dc\u00c4\u00b0\u000f\u0017\u00ab(m\u000fa=\u00aa\u00fb.z\u00f7(\b\u000e\u00f4\u0005\u00ff\u00f2i\u00e3\u0010\u0082#4\u000e\u0016(\u00b8 3v\u00b5W\u00bfBo\u0097\u00e0\u00dab\u00d7\u00a9 \u00aeL\u00fe\u00a6BGP\u009a\u00c0\u00a7MC\u00c8\u00bf\u00e6\u00d9\u007fO@\u00f5\u00de!\"\u0001\u00d2B\u00d6\u00d4\u00fa\u0095\u0016\u009d\u0010\u00caby+\u00e0\u00c4P\u0086b\u00d4*\u0087\u0088\u008c\u00c9\u00fa8\u00f27\u0083\u00f4\u00bfU\u0003\u0091V\u001c\u0001\u000eN\u0080\u00f1F\u0083\u000b\u0017\u0000K\u00e2\u00eff?\u0013\u00bc\u00de\u00b4\n\u00c0\u009c0\u0095\u00fd\u0095\u0083\u0014a\u00bf\u0088G\u009b\u0082\u0002R]\u00c6\u00a3~\u00f4\u0094Q\u0006\u009by0\u00e3\u00e2\u0004\u0000\u0003\u00d5o\u0013\u00c2\u008f\u000f*\NoServerSlot\u00bbt\u00b4\u0088\u0088\u00c7\u00ee\u00b9k\u00b3\u0013\u00e6\u00a3\u001c}\u00e9k\u00ad*\u00f8\u00f0u\u008eQ;Y\u00aaO\u00cf\u00a4]e<\u0084\u0018\u00af\u00a2j\u0001\u00e4\u00c8\u008c\u00fb\u0091\u0096\u00cc\u00a1@y|x\u00d6'\u00edh8:8\u00a4\u0018\f\b\u0095\u00f5\u00cf\u00d0\u00d2\u00f6\u0013\u00f6-\u00c1\u00a9\u00d7\u00b5C\u00afz\u00d3<>=W\u0084 I\u00d9\u00ff\u00b7\u00c9\u00c6\u00baV\u0086\u0085\u0014\u00ea\u00e0j\u000b\u00a1~\u0006\u00ba\u00e0\u00d0\u0090\u00a2u>7\u00a1\u00d3^\\\u00f9/\u0018\u00ab\u00c5M\u00186\n\u00a9t\u00d3\u00dd\u00f6\u0086\u00ef\u009d\u00cc\u00ff\u00da\u00fcRh\u00df\u00c6\u00df\u0095 V\u00ed\u0016\"\u00c3b\u001fJ\u00c5\u00e5\f\u00a0\u00f6\u0093\u009e\u0001\u00c6\u0090\u0001j?g^S\u00a3I\u00c9 \u008dQ\f' \u00ed#??AF[\u00e8\u00eac\u001cT+\u00e7u2E\u00aa\u008cp\u00d7\u00b6\u00f2\u00036W\u0017\u00c9\u0097M^\u00c2 \u00b7\u0094C\u00e811(^\u0089\u0086nS\u0014\u00b3\u00f1#lub\u00b2\u0012l\u00cbMO\u00b9]\u0098\u008a\u00aa\u001eV(j\u00a9%\u0004\u000eJ\u00be>y\u0001@ \u00ae\u008c\u00db\u00c0h\u00b7\u001d\u00cc\u00e6\u0096\u00cc\u0085'\u00d5\u00e0\u00f1^(\u0082\u00a0\u00da\u008at\u00d2xK\u001d\u0090 TV\u0097U\u00bah\u00cf\u0013J\u00a0d\u00e1\u009d_\u0090NJ<\u00eeK\u009d\u00e9-\u00c3\u00e5\u00c6,f\u00dcMQ\u00db(\u0081\u0004=:\u00b0\u0017(\u00aaw\u0096\u0005\u0093\u00b0\u00ba\u00b8\u000b*hK\u00a6\u00ef\u00ba\u0016\u008a\u00d4h\u00d1\u00d3\u00c1\u009b\u001d\u001e\u0019\u0094\u00b1oMN\u0092\u00f3 0\u00c2c\u00fa\u00daT\u00ba\u00b8\u00d0\u0005\u00ba`\u001b\u00e7yh\u0002`BC\u00a0\u00c8<Tx\u001f\u009aS\u0012vN\u0082\u0010\u001dT\u00c46r\u00e8\u0098\u00a9\u00e7_PDM\u0089\u008d\u00db \u009b\u0014\u009e\u008a\u009e\u00ebz\u00b5\u008b\u00a5J\u0092\u00db\u00f5x\u00fd\u00f6O\u0013\u00cf\u00a2N.+'<\u00b5\u00a8zB\u00c5\u0006\u0018P\fEQ\u0018]\u009f\u00f7\u00cf\u0096\u00bc\u00d9k\u0000\u00e4\u001f\u00bc\u00b4Y\u0012\u0080\u00c9\u00d2\u00b8\u0018\u00d6\u00b6\u001b\u00f51@\u00ed}O\"0\t\u00e8\u009b\u00ca\u001b\u00bf\u00fe]\u00bd\u00c8\u007fm\u0006(K\u0006?\u00ed\u00d4\u000b\u0080\u00baHcv\u00a8x\u008c~\u001a\u008b\u00b1y\u001c\u00d2\u0001-\u001b\u008d\u009c=&\u0099\"\u00d8\u00a8a\u00b6\u0097\u00b0-U\u00bdE\u0018\u000e\u0099\u00fen\u00b6\u00ab\u00c1\u00c5a<\u00f0T\u000e\u00e9a:E\r\u001b\u00f3g\u00b8\u0000\u008c\u0018\u00b1\u00b7rf@\u0003\u00ec\u00bc\u00bc\u0091\u00db\u0010\u00b9&N\u00d1\u0001pTQm\u0082\u001c\u0014\u0018)S\u009d\u0018\u00f7\u0007Q\u00a0\u00cb\u00d4\u00ecz\u00fc\u00b2\u00e2\u00a5\u009e\u00ba\u00dd\u00e40Z\u00aaj(rpH\u0006rb\u0006\u00beX\u0007\u00ef\u00afNc\u00e4\u00d4l-mzI\u00b6P\u00bf\u00de\u00a3\u00d8\u00f5jv)\u0082\u00cb\u00e8\u00d4_\u009c\u00da\u00e3< \u0080\u00f1\u009bQ\u00eb\u00c8\u009dY\u00b4\u001e\u00c1c\u009a\u009a\u00fb\u00aesJ\u0010\u0003\u00d0K\u0010\u00c9'\u00ff\u0013$\u0017\u0097\u0090\u00d6\u0010\u0089\u00c4\u001b\u009cPd\u00d6\u0088!V\u00c9^\u00e4@i  ?\u0091%5\u00a8\u00e6\u00d4\u0087&\u00c4\u0019\u00f2\u00b4\u00ff\u00a7\u00a0\u00d3:\u0015?N\u008cU\u00ae\u0098\u00ae\u00d9><\u00a0\u0006\u00c5";
                        var17_13 = "6\u0085+\u00edk\u00c6I\u00a0S\u00f9\u00bdF\u00042\u00eb\u00c1(z\u00e74\u00c3\u00aa_\u0082\u00be\u0014\u0094\u00d0?\u00f24\u00c6t\n&\u0001\u00d7\u00ae>\u00f4\u00e2\u0010\u00bfI{]\u00eb\u00e1O\u0086\u0018\u00dc\u00c4\u00b0\u000f\u0017\u00ab(m\u000fa=\u00aa\u00fb.z\u00f7(\b\u000e\u00f4\u0005\u00ff\u00f2i\u00e3\u0010\u0082#4\u000e\u0016(\u00b8 3v\u00b5W\u00bfBo\u0097\u00e0\u00dab\u00d7\u00a9 \u00aeL\u00fe\u00a6BGP\u009a\u00c0\u00a7MC\u00c8\u00bf\u00e6\u00d9\u007fO@\u00f5\u00de!\"\u0001\u00d2B\u00d6\u00d4\u00fa\u0095\u0016\u009d\u0010\u00caby+\u00e0\u00c4P\u0086b\u00d4*\u0087\u0088\u008c\u00c9\u00fa8\u00f27\u0083\u00f4\u00bfU\u0003\u0091V\u001c\u0001\u000eN\u0080\u00f1F\u0083\u000b\u0017\u0000K\u00e2\u00eff?\u0013\u00bc\u00de\u00b4\n\u00c0\u009c0\u0095\u00fd\u0095\u0083\u0014a\u00bf\u0088G\u009b\u0082\u0002R]\u00c6\u00a3~\u00f4\u0094Q\u0006\u009by0\u00e3\u00e2\u0004\u0000\u0003\u00d5o\u0013\u00c2\u008f\u000f*\NoServerSlot\u00bbt\u00b4\u0088\u0088\u00c7\u00ee\u00b9k\u00b3\u0013\u00e6\u00a3\u001c}\u00e9k\u00ad*\u00f8\u00f0u\u008eQ;Y\u00aaO\u00cf\u00a4]e<\u0084\u0018\u00af\u00a2j\u0001\u00e4\u00c8\u008c\u00fb\u0091\u0096\u00cc\u00a1@y|x\u00d6'\u00edh8:8\u00a4\u0018\f\b\u0095\u00f5\u00cf\u00d0\u00d2\u00f6\u0013\u00f6-\u00c1\u00a9\u00d7\u00b5C\u00afz\u00d3<>=W\u0084 I\u00d9\u00ff\u00b7\u00c9\u00c6\u00baV\u0086\u0085\u0014\u00ea\u00e0j\u000b\u00a1~\u0006\u00ba\u00e0\u00d0\u0090\u00a2u>7\u00a1\u00d3^\\\u00f9/\u0018\u00ab\u00c5M\u00186\n\u00a9t\u00d3\u00dd\u00f6\u0086\u00ef\u009d\u00cc\u00ff\u00da\u00fcRh\u00df\u00c6\u00df\u0095 V\u00ed\u0016\"\u00c3b\u001fJ\u00c5\u00e5\f\u00a0\u00f6\u0093\u009e\u0001\u00c6\u0090\u0001j?g^S\u00a3I\u00c9 \u008dQ\f' \u00ed#??AF[\u00e8\u00eac\u001cT+\u00e7u2E\u00aa\u008cp\u00d7\u00b6\u00f2\u00036W\u0017\u00c9\u0097M^\u00c2 \u00b7\u0094C\u00e811(^\u0089\u0086nS\u0014\u00b3\u00f1#lub\u00b2\u0012l\u00cbMO\u00b9]\u0098\u008a\u00aa\u001eV(j\u00a9%\u0004\u000eJ\u00be>y\u0001@ \u00ae\u008c\u00db\u00c0h\u00b7\u001d\u00cc\u00e6\u0096\u00cc\u0085'\u00d5\u00e0\u00f1^(\u0082\u00a0\u00da\u008at\u00d2xK\u001d\u0090 TV\u0097U\u00bah\u00cf\u0013J\u00a0d\u00e1\u009d_\u0090NJ<\u00eeK\u009d\u00e9-\u00c3\u00e5\u00c6,f\u00dcMQ\u00db(\u0081\u0004=:\u00b0\u0017(\u00aaw\u0096\u0005\u0093\u00b0\u00ba\u00b8\u000b*hK\u00a6\u00ef\u00ba\u0016\u008a\u00d4h\u00d1\u00d3\u00c1\u009b\u001d\u001e\u0019\u0094\u00b1oMN\u0092\u00f3 0\u00c2c\u00fa\u00daT\u00ba\u00b8\u00d0\u0005\u00ba`\u001b\u00e7yh\u0002`BC\u00a0\u00c8<Tx\u001f\u009aS\u0012vN\u0082\u0010\u001dT\u00c46r\u00e8\u0098\u00a9\u00e7_PDM\u0089\u008d\u00db \u009b\u0014\u009e\u008a\u009e\u00ebz\u00b5\u008b\u00a5J\u0092\u00db\u00f5x\u00fd\u00f6O\u0013\u00cf\u00a2N.+'<\u00b5\u00a8zB\u00c5\u0006\u0018P\fEQ\u0018]\u009f\u00f7\u00cf\u0096\u00bc\u00d9k\u0000\u00e4\u001f\u00bc\u00b4Y\u0012\u0080\u00c9\u00d2\u00b8\u0018\u00d6\u00b6\u001b\u00f51@\u00ed}O\"0\t\u00e8\u009b\u00ca\u001b\u00bf\u00fe]\u00bd\u00c8\u007fm\u0006(K\u0006?\u00ed\u00d4\u000b\u0080\u00baHcv\u00a8x\u008c~\u001a\u008b\u00b1y\u001c\u00d2\u0001-\u001b\u008d\u009c=&\u0099\"\u00d8\u00a8a\u00b6\u0097\u00b0-U\u00bdE\u0018\u000e\u0099\u00fen\u00b6\u00ab\u00c1\u00c5a<\u00f0T\u000e\u00e9a:E\r\u001b\u00f3g\u00b8\u0000\u008c\u0018\u00b1\u00b7rf@\u0003\u00ec\u00bc\u00bc\u0091\u00db\u0010\u00b9&N\u00d1\u0001pTQm\u0082\u001c\u0014\u0018)S\u009d\u0018\u00f7\u0007Q\u00a0\u00cb\u00d4\u00ecz\u00fc\u00b2\u00e2\u00a5\u009e\u00ba\u00dd\u00e40Z\u00aaj(rpH\u0006rb\u0006\u00beX\u0007\u00ef\u00afNc\u00e4\u00d4l-mzI\u00b6P\u00bf\u00de\u00a3\u00d8\u00f5jv)\u0082\u00cb\u00e8\u00d4_\u009c\u00da\u00e3< \u0080\u00f1\u009bQ\u00eb\u00c8\u009dY\u00b4\u001e\u00c1c\u009a\u009a\u00fb\u00aesJ\u0010\u0003\u00d0K\u0010\u00c9'\u00ff\u0013$\u0017\u0097\u0090\u00d6\u0010\u0089\u00c4\u001b\u009cPd\u00d6\u0088!V\u00c9^\u00e4@i  ?\u0091%5\u00a8\u00e6\u00d4\u0087&\u00c4\u0019\u00f2\u00b4\u00ff\u00a7\u00a0\u00d3:\u0015?N\u008cU\u00ae\u0098\u00ae\u00d9><\u00a0\u0006\u00c5".length();
                        var14_14 = 16;
                        var13_15 = -1;
lbl30:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_15;
                            EnumHolder137 = var15_12.substring(EnumHolder136, EnumHolder136 + var14_14);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl35:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = AutoMend.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            var15_12 = "\u009cLH\u00ab\u0019\u00030\u00c2p\u00e7\u009cn%!\u00d9a\u009di\u00a6\u0096\u0099\u0083<8 \u00e6\u0004N.\u00c6\u008a\u00ecy\u00c9\u00a5\u00d4\u000b\u00be\u009a\r\u00bd\u0018\u00f2\u00a8\u00d1uE|\u00b4\u00d59-\u00e7\u00b9\u001cA\u00e5";
                            var17_13 = "\u009cLH\u00ab\u0019\u00030\u00c2p\u00e7\u009cn%!\u00d9a\u009di\u00a6\u0096\u0099\u0083<8 \u00e6\u0004N.\u00c6\u008a\u00ecy\u00c9\u00a5\u00d4\u000b\u00be\u009a\r\u00bd\u0018\u00f2\u00a8\u00d1uE|\u00b4\u00d59-\u00e7\u00b9\u001cA\u00e5".length();
                            var14_14 = 24;
                            var13_15 = -1;
lbl44:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_15;
                                EnumHolder137 = var15_12.substring(RenderUtil08, RenderUtil08 + var14_14);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl49:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = AutoMend.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_16 = var11_8.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl61:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoMend.c = var18_10;
                AutoMend.e = new String[32];
                AutoMend.n = new HashMap<K, V>(13);
                var0_17 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_18 = 1; var1_18 < 8; ++var1_18) {
                    v11 = v11;
                    v11[var1_18] = (byte)(var20 << var1_18 * 8 >>> 56);
                }
                var0_17.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_19 = new long[17];
                var3_20 = 0;
                var4_21 = "Q;\u007f\u00dfv\u00e2\u00a4\u00e2\u00ac\u00e6\u001e\u0018Vg\u00a1\u00a4\u00b2:\u0002)\u0092\u00adJ\u00e4Q\u001cz~^\u00a2\u00a0v\u009a\t\u00e09a\u00b7\u008b\u00c2\u00b3\u00c6-\u00eb\u00b3:(\u00c6Q\u000b\u009e\u00afb\u00a1Q\u00b5\u008b\u00aa\u00bb\u00a6t\u00ea\u00fc\u00e3P\u0003 $\u0083E\u0094\u00a0'\u00fd\u00f1Jw\u0081W\u00d4b\u00ea|N]\u00b4(\u00a8\u00d3?\u0087\u00f1\u00d4\u00db\u0015v\u00dd\u001e\u0096\u00ef{\u00ee\u00b7[\u00d8\u00f8\u0017u\u00d2\u00a7\u00dd\u0015]\u00f4B7\u00e7&T\u00b6";
                var5_22 = "Q;\u007f\u00dfv\u00e2\u00a4\u00e2\u00ac\u00e6\u001e\u0018Vg\u00a1\u00a4\u00b2:\u0002)\u0092\u00adJ\u00e4Q\u001cz~^\u00a2\u00a0v\u009a\t\u00e09a\u00b7\u008b\u00c2\u00b3\u00c6-\u00eb\u00b3:(\u00c6Q\u000b\u009e\u00afb\u00a1Q\u00b5\u008b\u00aa\u00bb\u00a6t\u00ea\u00fc\u00e3P\u0003 $\u0083E\u0094\u00a0'\u00fd\u00f1Jw\u0081W\u00d4b\u00ea|N]\u00b4(\u00a8\u00d3?\u0087\u00f1\u00d4\u00db\u0015v\u00dd\u001e\u0096\u00ef{\u00ee\u00b7[\u00d8\u00f8\u0017u\u00d2\u00a7\u00dd\u0015]\u00f4B7\u00e7&T\u00b6".length();
                var2_23 = 0;
                while (true) {
                    var7_24 = var4_21.substring(var2_23, var2_23 += 8).getBytes("ISO-8859-1");
                    v12 = var6_19;
                    v13 = var3_20++;
                    v14 = ((long)var7_24[0] & 255L) << 56 | ((long)var7_24[1] & 255L) << 48 | ((long)var7_24[WatermarkWidget] & 255L) << 40 | ((long)var7_24[3] & 255L) << 32 | ((long)var7_24[4] & 255L) << 24 | ((long)var7_24[5] & 255L) << 16 | ((long)var7_24[6] & 255L) << 8 | (long)var7_24[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl88:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_23 < var5_22) ** continue;
                    var4_21 = "\u000b\u0084\u001b\u0089q]6\u0006\u00a6\u00c7\u00a6U\u0087\u008e'\u0097";
                    var5_22 = "\u000b\u0084\u001b\u0089q]6\u0006\u00a6\u00c7\u00a6U\u0087\u008e'\u0097".length();
                    var2_23 = 0;
                    while (true) {
                        var7_24 = var4_21.substring(var2_23, var2_23 += 8).getBytes("ISO-8859-1");
                        v12 = var6_19;
                        v13 = var3_20++;
                        v14 = ((long)var7_24[0] & 255L) << 56 | ((long)var7_24[1] & 255L) << 48 | ((long)var7_24[WatermarkWidget] & 255L) << 40 | ((long)var7_24[3] & 255L) << 32 | ((long)var7_24[4] & 255L) << 24 | ((long)var7_24[5] & 255L) << 16 | ((long)var7_24[6] & 255L) << 8 | (long)var7_24[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl101:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_23 < var5_22) ** continue;
                    break block21;
                    break;
                }
            }
            var8_25 = v14;
            var10_26 = var0_17.doFinal(new byte[]{(byte)(var8_25 >>> 56), (byte)(var8_25 >>> 48), (byte)(var8_25 >>> 40), (byte)(var8_25 >>> 32), (byte)(var8_25 >>> 24), (byte)(var8_25 >>> 16), (byte)(var8_25 >>> 8), (byte)var8_25});
            v16 = ((long)var10_26[0] & 255L) << 56 | ((long)var10_26[1] & 255L) << 48 | ((long)var10_26[WatermarkWidget] & 255L) << 40 | ((long)var10_26[3] & 255L) << 32 | ((long)var10_26[4] & 255L) << 24 | ((long)var10_26[5] & 255L) << 16 | ((long)var10_26[6] & 255L) << 8 | (long)var10_26[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl114:
                // 1 sources

                ** continue;
            }
        }
        AutoMend.g = var6_19;
        AutoMend.k = new Integer[17];
        6493759108363335041L ^ var20;
        var33_27 = new KProperty[9];
        3107552746870886827L ^ var20;
        8097588682034713236L ^ var20;
        var33_27[0] = Reflection.property1(new PropertyReference1Impl(AutoMend.class, "minDurability", "getMinDurability()I", 0));
        4638166577053481604L ^ var20;
        3077159579188407727L ^ var20;
        var33_27[1] = Reflection.property1(new PropertyReference1Impl(AutoMend.class, "maxDurability", "getMaxDurability()I", 0));
        8379059844012082500L ^ var20;
        4253586855789107280L ^ var20;
        var33_27[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoMend.class, "overrideOnLoot", "getOverrideOnLoot()Z", 0));
        1314437840885664648L ^ var20;
        6580605884428263397L ^ var20;
        var33_27[3] = Reflection.property1(new PropertyReference1Impl(AutoMend.class, "xpFactor", "getXpFactor()I", 0));
        452135829379471598L ^ var20;
        345078457350685455L ^ var20;
        var33_27[4] = Reflection.property1(new PropertyReference1Impl(AutoMend.class, "pauseGroup", "getPauseGroup()Lsu/catlean/SettingGroup;", 0));
        8807706285346229149L ^ var20;
        3601060270287133487L ^ var20;
        var33_27[5] = Reflection.property1(new PropertyReference1Impl(AutoMend.class, "ifMove", "getIfMove()Z", 0));
        173178225251471665L ^ var20;
        903138382818026257L ^ var20;
        1464860164495364362L ^ var20;
        var33_27[6] = Reflection.property1(new PropertyReference1Impl(AutoMend.class, "ifMining", "getIfMining()Z", 0));
        3516667741537727986L ^ var20;
        5594506857826725177L ^ var20;
        5591951337869560466L ^ var20;
        var33_27[7] = Reflection.property1(new PropertyReference1Impl(AutoMend.class, "ifEating", "getIfEating()Z", 0));
        8397424352357003212L ^ var20;
        5477288771945044295L ^ var20;
        2050535079605527652L ^ var20;
        var33_27[8] = Reflection.property1(new PropertyReference1Impl(AutoMend.class, "ifNotInHole", "getIfNotInHole()Z", 0));
        AutoMend.R = var33_27;
        AutoMend.W = new AutoMend(var26_3);
        2253036858261587435L ^ var20;
        5050872990481134759L ^ var20;
        1566045777689395912L ^ var20;
        3795466917609560070L ^ var20;
        AutoMend.J = SettingFactory.o(AutoMend.W, "min-durability", 30, new IntRange(0, 100), var22Fixall, null, null, 24, null);
        1248565986421432847L ^ var20;
        8202368490923652929L ^ var20;
        4458317144641203912L ^ var20;
        3034592555040067203L ^ var20;
        AutoMend.d = SettingFactory.o(AutoMend.W, "max-durability", 90, new IntRange(0, 100), var22Fixall, null, null, 24, null);
        8815900685663640030L ^ var20;
        5188707249887233623L ^ var20;
        AutoMend.P = SettingFactory.R(AutoMend.W, "override-HighJump-loot", true, null, null, 12, var28_4, null);
        6810064820343910858L ^ var20;
        4071205448585226916L ^ var20;
        3034592555040067203L ^ var20;
        AutoMend.L = SettingFactory.o(AutoMend.W, "xp-factor", 1, new IntRange(1, 16), var22Fixall, null, null, 24, null);
        367169220813704281L ^ var20;
        AutoMend.U = SettingFactory.G(AutoMend.W, "pause", EnumHolder108.BOOLS, null, var24_2, 4, null);
        4472921504702748819L ^ var20;
        2862864531091109357L ^ var20;
        AutoMend.X = SettingFactory.R(AutoMend.W, "if-move", true, AutoMend.W.y(var30_5, (short)var31_6, var32_7), null, 8, var28_4, null);
        6209717970182690853L ^ var20;
        2862864531091109357L ^ var20;
        AutoMend.l = SettingFactory.R(AutoMend.W, "if-mining", false, AutoMend.W.y(var30_5, (short)var31_6, var32_7), null, 8, var28_4, null);
        652045295318356478L ^ var20;
        2862864531091109357L ^ var20;
        AutoMend.i = SettingFactory.R(AutoMend.W, "if-eating", false, AutoMend.W.y(var30_5, (short)var31_6, var32_7), null, 8, var28_4, null);
        2400097038417262506L ^ var20;
        2862864531091109357L ^ var20;
        AutoMend.x = SettingFactory.R(AutoMend.W, "if-not-in-hole", false, AutoMend.W.y(var30_5, (short)var31_6, var32_7), null, 8, var28_4, null);
        AutoMend.M = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2397;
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
                throw new RuntimeException("su/catlean/AutoMend", exception);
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
            AutoMend.e[n11] = AutoMend.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoMend.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoMend" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x987;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])n.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoMend", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoMend.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoMend.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoMend" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoMend.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoMend.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

