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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.AirBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.CalcBlockBreakingDeltaEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil03;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.BooleanSetting;

public final class AutoTool
extends ModuleBase {
    @NotNull
    public static final AutoTool o;
    static final /* synthetic */ KProperty[] N;
    @NotNull
    private static final BooleanSetting y;
    @NotNull
    private static final BooleanSetting K;
    @NotNull
    private static final BooleanSetting C;
    @NotNull
    private static final BooleanSetting U;
    private static int W;
    private static boolean i;
    private static long Y;
    @NotNull
    private static final List l;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map k;

    private AutoTool(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x647D8AC4751DL;
        long cfr_ignored_0 = 0x78E0DF70F3942CE4L ^ l10;
        super(l11, "auto-tool", CategoryRegistry.b(), null, 4, null);
    }

    private final boolean h(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x73A363075DFDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)y.k((short)n10, this, N[0], (short)n11, n12);
    }

    private final boolean k(int n10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x458CF7B5B5F6L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)K.k((short)n12, this, N[1], (short)n13, n14);
    }

    private final boolean S(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xCE7074FBFBFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)C.k((short)n10, this, N[WatermarkWidget], (short)n11, n12);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x73DB5B20FE30L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)U.k((short)n10, this, N[3], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    public final void W(@NotNull PlayerUpdateEvent e) {
        block60: {
            block68: {
                block65: {
                    block64: {
                        block62: {
                            block63: {
                                block61: {
                                    block57: {
                                        block59: {
                                            block58: {
                                                block55: {
                                                    block56: {
                                                        block53: {
                                                            block54: {
                                                                EnumHolder135 = var2_2 = AutoTool.b ^ 21277831398309L;
                                                                Proxy = EnumHolder135 ^ 79748458672124L;
                                                                var4_3 = (int)(Proxy >>> 48);
                                                                var5_4 = (int)(Proxy << 16 >>> 32);
                                                                var6_5 = (int)(Proxy << 48 >>> 48);
                                                                var7_6 = EnumHolder135 ^ 90200481246341L;
                                                                ShaderManager = EnumHolder135 ^ 110118584075406L;
                                                                var9_7 = (int)(ShaderManager >>> 32);
                                                                var10_8 = (int)(ShaderManager << 32 >>> 56);
                                                                var11_9 = (int)(ShaderManager << 40 >>> 40);
                                                                var12_10 = EnumHolder135 ^ 44651285949001L;
                                                                Internal36 = EnumHolder135 ^ 11058382428826L;
                                                                var14_11 = (int)(Internal36 >>> 48);
                                                                var15_12 = (int)(Internal36 << 16 >>> 48);
                                                                var16_13 = (int)(Internal36 << 32 >>> 32);
                                                                ReflectionUtil156 = EnumHolder135 ^ 93212845063070L;
                                                                var17_14 = (int)(ReflectionUtil156 >>> 48);
                                                                var18_15 = (int)(ReflectionUtil156 << 16 >>> 32);
                                                                var19_16 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                EnumHolder136 = EnumHolder135 ^ 125775842913519L;
                                                                var20_17 = (int)(EnumHolder136 >>> 56);
                                                                var21_18 = (int)(EnumHolder136 << 8 >>> 32);
                                                                var22_19 = (int)(EnumHolder136 << 40 >>> 40);
                                                                Intrinsics.checkNotNullParameter(e, "e");
                                                                var23_20 = "HDhNpc";
                                                                try {
                                                                    try {
                                                                        EnumHolder137 = Mc.H((short)((short)var14_11), (short)((short)var15_12), (int)var16_13).crosshairTarget;
                                                                        if (var23_20 == null) break block53;
                                                                        if (EnumHolder137 instanceof BlockHitResult) break block54;
                                                                    }
                                                                    catch (NumberFormatException ReflectionUtil157) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    return;
                                                                }
                                                                catch (NumberFormatException RenderUtil08) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            ItemUtil10 = Mc.H((short)((short)var14_11), (short)((short)var15_12), (int)var16_13).crosshairTarget;
                                                            EnumHolder137 = ItemUtil10;
                                                            5925833717269434590L ^ var2_2;
                                                            Intrinsics.checkNotNull(ItemUtil10, "null cannot be cast AutoArmor non-null type net.minecraft.world.phys.BlockHitResult");
                                                        }
                                                        var24_21 = (BlockHitResult)EnumHolder137;
                                                        v10 = var24_21.getBlockPos();
                                                        2442515918993072661L ^ var2_2;
                                                        Intrinsics.checkNotNullExpressionValue(v10, "getBlockPos(...)");
                                                        var25_22 = v10;
                                                        try {
                                                            v11 = Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(var25_22).isAir();
                                                            if (var23_20 == null) break block55;
                                                            if (v11 == 0) break block56;
                                                        }
                                                        catch (NumberFormatException v12) {
                                                            throw new NumberFormatException();
                                                        }
                                                        return;
                                                    }
                                                    v11 = this.b((char)var17_14, var18_15, var25_22, (char)var19_16);
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (var23_20 == null) break block57;
                                                                        if (v11 != -1) {
                                                                        }
                                                                        ** GOTO lbl141
                                                                    }
                                                                    catch (NumberFormatException v13) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v11 = (int)Mc.H((short)((short)var14_11), (short)((short)var15_12), (int)var16_13).options.attackKey.isPressed();
                                                                    if (var23_20 == null) break block57;
                                                                }
                                                                catch (NumberFormatException v14) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (v11 != 0) {
                                                                }
                                                                ** GOTO lbl141
                                                            }
                                                            catch (NumberFormatException v15) {
                                                                throw new NumberFormatException();
                                                            }
                                                            AutoTool.l.add(Mc.f(var12_10).getInventory().getSelectedSlot());
                                                            if (var23_20 == null) break block58;
                                                        }
                                                        catch (NumberFormatException v16) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (this.h(var7_6)) {
                                                        }
                                                        ** GOTO lbl129
                                                    }
                                                    catch (NumberFormatException v17) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ItemUtil.I.W((byte)var20_17, this.b((char)var17_14, var18_15, var25_22, (char)var19_16), var21_18, var22_19);
                                                }
                                                catch (NumberFormatException v18) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                if (var23_20 != null) break block59;
lbl129:
                                                // WatermarkWidget sources

                                                Mc.f(var12_10).getInventory().setSelectedSlot(this.b((char)var17_14, var18_15, var25_22, (char)var19_16));
                                            }
                                            catch (NumberFormatException v19) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            AutoTool.W = this.b((char)var17_14, var18_15, var25_22, (char)var19_16);
                                            AutoTool.i = true;
                                            AutoTool.Y = Mc.Z();
                                            if (var23_20 != null) break block60;
lbl141:
                                            // 3 sources

                                            v11 = (int)AutoTool.i;
                                        }
                                        catch (NumberFormatException v20) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            if (var23_20 == null) break block61;
                                            if (v11 == 0) break block60;
                                        }
                                        catch (NumberFormatException v21) {
                                            throw new NumberFormatException();
                                        }
                                        v11 = (int)((Collection)AutoTool.l).isEmpty();
                                    }
                                    catch (NumberFormatException v22) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    if (var23_20 == null) break block62;
                                    if (v11 != 0) break block63;
                                }
                                catch (NumberFormatException v23) {
                                    throw new NumberFormatException();
                                }
                                v11 = 1;
                                break block62;
                            }
                            v11 = 0;
                        }
                        try {
                            try {
                                try {
                                    if (v11 == 0) break block60;
                                    548319146846745236L ^ var2_2;
                                    cfr_temp_0 = Mc.Z() - (AutoTool.Y + (long)300);
                                    v24 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                                    if (var23_20 == null) break block64;
                                }
                                catch (NumberFormatException v25) {
                                    throw new NumberFormatException();
                                }
                                if (v24 < 0) break block60;
                            }
                            catch (NumberFormatException v26) {
                                throw new NumberFormatException();
                            }
                            v24 = (long)this.k(var9_7, (byte)var10_8, var11_9);
                        }
                        catch (NumberFormatException v27) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        block66: {
                            try {
                                try {
                                    try {
                                        if (var23_20 == null) break block65;
                                        if (v24 != false) break block66;
                                    }
                                    catch (NumberFormatException v28) {
                                        throw new NumberFormatException();
                                    }
                                    v24 = (long)this.h(var7_6);
                                    if (var23_20 == null) break block65;
                                }
                                catch (NumberFormatException v29) {
                                    throw new NumberFormatException();
                                }
                                if (v24 == false) break block60;
                            }
                            catch (NumberFormatException v30) {
                                throw new NumberFormatException();
                            }
                        }
                        v24 = (long)this.h(var7_6);
                    }
                    catch (NumberFormatException v31) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block67: {
                        try {
                            if (v24 == false) break block67;
                            ItemUtil.I.W((byte)var20_17, ((Number)AutoTool.l.get(0)).intValue(), var21_18, var22_19);
                            if (var23_20 != null) break block68;
                        }
                        catch (NumberFormatException v32) {
                            throw new NumberFormatException();
                        }
                    }
                    Mc.f(var12_10).getInventory().setSelectedSlot(((Number)AutoTool.l.get(0)).intValue());
                }
                catch (NumberFormatException v33) {
                    throw new NumberFormatException();
                }
            }
            AutoTool.W = ((Number)AutoTool.l.get(0)).intValue();
            AutoTool.l.clear();
            AutoTool.i = false;
        }
        try {
            if ("[I@b8e246c" == null) {
                ReflectionInterop.a("A", "eNcf8", (long)-6260643472649080641L, (long)var2_2);
            }
        }
        catch (NumberFormatException v34) {
            throw new NumberFormatException();
        }
    }

    @Flow
    public final void B(@NotNull CalcBlockBreakingDeltaEvent event) {
        block13: {
            float f10;
            CalcBlockBreakingDeltaEvent calcBlockBreakingDeltaEvent;
            float f11;
            float f12;
            long l10;
            block14: {
                float f13;
                long l11;
                long l12;
                block15: {
                    CalcBlockBreakingDeltaEvent calcBlockBreakingDeltaEvent2;
                    String string;
                    int n10;
                    int n11;
                    int n12;
                    block12: {
                        long l13 = l12 = b ^ 0x6F70E63952E9L;
                        long l14 = l13 ^ 0x34AD2520BEB0L;
                        n12 = (int)(l14 >>> 48);
                        n11 = (int)(l14 << 16 >>> 32);
                        n10 = (int)(l14 << 48 >>> 48);
                        long l15 = l13 ^ 0x2E23A808FDC9L;
                        l10 = l13 ^ 0x54B6F7A5FB05L;
                        l11 = l13 ^ 0x295F1AE557EEL;
                        string = "HDhNpc";
                        try {
                            try {
                                calcBlockBreakingDeltaEvent2 = event;
                                if (string == null) break block12;
                                long cfr_ignored_0 = 0x361F2BC315DB2A74L ^ l12;
                                Intrinsics.checkNotNullParameter(calcBlockBreakingDeltaEvent2, "event");
                                if (!this.h(l15)) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            calcBlockBreakingDeltaEvent2 = event;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    f13 = calcBlockBreakingDeltaEvent2.getState().getHardness((BlockView)Mc.i((char)n12, n11, (short)n10), event.getBlockPos());
                    try {
                        try {
                            try {
                                f12 = f13;
                                f11 = 0.0f;
                                if (string == null) break block14;
                                if (!(f12 < f11)) break block15;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            event.setDelta(0.0f);
                            if (string != null) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-566417691665745000L, (long)l12);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                BlockState blockState = event.getState();
                ItemStack itemStack = Mc.f(l10).getInventory().getStack(W);
                long cfr_ignoredFixall = 0x4847E2279837ED6FL ^ l12;
                Intrinsics.checkNotNullExpressionValue(itemStack, "getItem(...)");
                f12 = this.r(blockState, l11, itemStack);
                f11 = f13;
            }
            float f14 = f12 / f11;
            try {
                calcBlockBreakingDeltaEvent = event;
                f10 = Mc.f(l10).getInventory().getStack(W).isSuitableFor(event.getState()) ? f14 / 30.0f : f14 / 100.0f;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            calcBlockBreakingDeltaEvent.setDelta(f10);
            event.cancel();
        }
    }

    private final float r(BlockState blockState, long l10, ItemStack itemStack) {
        double d10;
        double d11;
        block6: {
            block5: {
                double d12;
                block4: {
                    long l11 = (l10 = b ^ l10) ^ 0x1D1B4990BEB1L;
                    double d13 = itemStack.getMiningSpeedMultiplier(blockState);
                    CallSite callSite = ReflectionInterop.a("A", (long)302994176250124225L, (long)l10);
                    RegistryKey registryKey = Enchantments.EFFICIENCY;
                    Intrinsics.checkNotNullExpressionValue(registryKey, (String)((Object)AutoTool.b("u", (int)8219, (long)(0x34CC491B6EE917CEL ^ l10))));
                    int n10 = su.catlean.ItemUtil03.F(itemStack, l11, registryKey);
                    CallSite callSite2 = callSite;
                    try {
                        try {
                            d11 = d13;
                            double d14 = d13 - 1.0;
                            d12 = d14 == 0.0 ? 0 : (d14 > 0.0 ? 1 : -1);
                            if (callSite2 == null) break block4;
                            if (d12 <= 0) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        d12 = n10 * n10;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                d10 = (double)d12 + 1.0;
                break block6;
            }
            d10 = 0.0;
        }
        return (float)Math.max(d11 + d10, 0.0);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final int b(char var1Fixall, int var2_2, BlockPos var3_3, char var4_4) {
        block42: {
            EnumHolder135 = var5_5 = ((long)var1Fixall << 48 | (long)var2_2 << 32 >>> 16 | (long)var4_4 << 48 >>> 48) ^ AutoTool.b;
            Proxy = EnumHolder135 ^ 94969361792900L;
            var7_6 = (int)(Proxy >>> 48);
            var8_7 = (int)(Proxy << 16 >>> 32);
            var9_8 = (int)(Proxy << 48 >>> 48);
            var10_9 = EnumHolder135 ^ 119953336844088L;
            var12_10 = EnumHolder135 ^ 59666047941169L;
            var14_11 = EnumHolder135 ^ 56715822390975L;
            var16_12 = EnumHolder135 ^ 31509396128653L;
            var18_13 = EnumHolder135 ^ 84290647695152L;
            var21_14 = -1;
            var22_15 = 1.0f;
            var20_16 = ReflectionInterop.a("A", (long)-5113711852036347139L, (long)var5_5);
            var23_17 = 0;
            while (var23_17 < AutoTool.c("i", (int)21852, (long)(3383306321110113554L ^ var5_5))) {
                block40: {
                    block41: {
                        block43: {
                            block53: {
                                block50: {
                                    block52: {
                                        block51: {
                                            block48: {
                                                block49: {
                                                    block45: {
                                                        block47: {
                                                            block46: {
                                                                block44: {
                                                                    Intrinsics.checkNotNullExpressionValue(Mc.f(var12_10).getInventory().getStack(var23_17), (String)AutoTool.b("u", (int)7080, (long)(9031526988069900614L ^ var5_5)));
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        ShaderManager = var20_16;
                                                                                        if (var4_4 < '\u0000') break block40;
                                                                                        if (ShaderManager == null) break block41;
                                                                                        Internal36 = (int)Intrinsics.areEqual(var24_18, ItemStack.EMPTY);
                                                                                        if (var20_16 == null) break block42;
                                                                                    }
                                                                                    catch (NumberFormatException ReflectionUtil156) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    if (Internal36 != 0) break block43;
                                                                                }
                                                                                catch (NumberFormatException EnumHolder136) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                EnumHolder137 = Mc.f(var12_10).getInventory().getStack(var23_17).getMaxDamage() - Mc.f(var12_10).getInventory().getStack(var23_17).getDamage();
                                                                                if (var2_2 <= 0 || var20_16 == null) break block44;
                                                                            }
                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            RenderUtil08 /* !! */  = (int)AutoTool.c("i", (int)19320, (long)(8215138039103685428L ^ var5_5));
                                                                            if (var4_4 < '\u0000') break block45;
                                                                            if (EnumHolder137 > RenderUtil08 /* !! */ ) break block46;
                                                                        }
                                                                        catch (NumberFormatException ItemUtil10) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        EnumHolder137 = (char)this.S(var14_11);
                                                                    }
                                                                    catch (NumberFormatException v10) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    if (var2_2 <= 0) break block47;
                                                                    if (EnumHolder137 != '\u0000' && var20_16 != null) break block43;
                                                                }
                                                                catch (NumberFormatException v11) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            EnumHolder137 = (char)var7_6;
                                                        }
                                                        RenderUtil08 /* !! */  = var8_7;
                                                    }
                                                    Intrinsics.checkNotNullExpressionValue(Mc.i(EnumHolder137, RenderUtil08 /* !! */ , (short)var9_8).getBlockState(var3_3), (String)AutoTool.b("u", (int)8894, (long)(5619679187806005325L ^ var5_5)));
                                                    v12 = Enchantments.EFFICIENCY;
                                                    Intrinsics.checkNotNullExpressionValue(v12, (String)AutoTool.b("u", (int)21613, (long)(478947432849202839L ^ var5_5)));
                                                    var26_20 = su.catlean.ItemUtil03.F(var24_18, var16_12, v12);
                                                    var27_21 = var24_18.getMiningSpeedMultiplier(var25_19);
                                                    try {
                                                        try {
                                                            v13 = var25_19.getBlock() instanceof AirBlock;
                                                            v14 = var20_16;
                                                            if (var1Fixall >= '\u0000') {
                                                                if (v14 == null) break block48;
                                                                if (v13 == 0) break block49;
                                                            }
                                                            ** GOTO lbl109
                                                        }
                                                        catch (NumberFormatException v15) {
                                                            throw new NumberFormatException();
                                                        }
                                                        return -1;
                                                    }
                                                    catch (NumberFormatException v16) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v13 = var25_19.getBlock() instanceof EnderChestBlock;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    v14 = var20_16;
lbl109:
                                                                    // WatermarkWidget sources

                                                                    if (v14 == null) break block50;
                                                                    if (v13 != 0) {
                                                                    }
                                                                    ** GOTO lbl177
                                                                }
                                                                catch (NumberFormatException v17) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v13 = (int)this.e(var18_13);
                                                                v18 = var20_16;
                                                                if (var2_2 > 0) {
                                                                    if (v18 == null) break block50;
                                                                }
                                                                ** GOTO lbl186
                                                            }
                                                            catch (NumberFormatException v19) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (var2_2 < 0) break block50;
                                                            if (v13 != 0) {
                                                            }
                                                            ** GOTO lbl177
                                                        }
                                                        catch (NumberFormatException v20) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v21 = Enchantments.SILK_TOUCH;
                                                        Intrinsics.checkNotNullExpressionValue(v21, (String)AutoTool.b("u", (int)25739, (long)(2573002368064482941L ^ var5_5)));
                                                        v22 = su.catlean.ItemUtil03.Q(var24_18, var10_9, v21);
                                                        v23 = var20_16;
                                                        if (var4_4 > '\u0000') {
                                                            if (v23 == null) break block51;
                                                        }
                                                        ** GOTO lbl164
                                                    }
                                                    catch (NumberFormatException v24) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (v22 == 0) break block43;
                                                }
                                                catch (NumberFormatException v25) {
                                                    throw new NumberFormatException();
                                                }
                                                cfr_temp_0 = (float)var26_20 + var27_21 - var22_15;
                                                v22 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                            }
                                            catch (NumberFormatException v26) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            v23 = var20_16;
lbl164:
                                            // WatermarkWidget sources

                                            if (v23 == null) break block52;
                                            if (v22 <= 0) break block43;
                                        }
                                        catch (NumberFormatException v27) {
                                            throw new NumberFormatException();
                                        }
                                        var22_15 = (float)var26_20 + var27_21;
                                        v22 = var23_17;
                                    }
                                    var21_14 = v22;
                                    try {
                                        if (var20_16 != null) break block43;
lbl177:
                                        // 3 sources

                                        v13 = (cfr_tempFixall = (float)var26_20 + var27_21 - var22_15) == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                    }
                                    catch (NumberFormatException v28) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    v18 = var20_16;
lbl186:
                                    // WatermarkWidget sources

                                    if (v18 == null) break block53;
                                    if (v13 <= 0) break block43;
                                }
                                catch (NumberFormatException v29) {
                                    throw new NumberFormatException();
                                }
                                var22_15 = (float)var26_20 + var27_21;
                                v13 = var23_17;
                            }
                            var21_14 = v13;
                        }
                        ++var23_17;
                    }
                    ShaderManager = var20_16;
                }
                if (ShaderManager != null) continue;
            }
            Internal36 = var21_14;
        }
        return Internal36;
    }

    private static final boolean V() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x3D3D5040E3DEL;
                long l11 = l10 ^ 0x7C6E1E714CFEL;
                String string = "HDhNpc";
                try {
                    bl2 = o.h(l11);
                    if (string == null) break block2;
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
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoTool.b = KeyCombiner.a(1131295685194695614L, 8643887112355720017L, MethodHandles.lookup().lookupClass()).a(208624160081237L);
                        EnumHolder135 = var20 = AutoTool.b ^ 10910863687151L;
                        var22Fixall = EnumHolder135 ^ 13272382863017L;
                        var24_2 = EnumHolder135 ^ 65207282701198L;
                        AutoTool.e = new HashMap<K, V>(13);
                        var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                            Internal36 = Internal36;
                            Internal36[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                        }
                        var11_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_5 = new String[22];
                        var16_6 = 0;
                        var15_7 = "s\u00f6\u0001\u0083\u0005\u00c5\u00a5\u0018K\u00a3\u00e4]\u00f7\u00fdN\u00a0\u0097\u00dd\u00e7x\u009f\u00a3\u0001m s\u00ee}%\u00af\\\u0002\u00fb\u00ec\u00fd\u00856\u0019\u00e8\u00ad\u00c0\u008b\u0084\u000f=\u00a86\\\u00e0\u00cf\u00ec\u00fd\u00fb\u00d4\u007f\u00d2m\u0018\u00c2\u009c\u0019\u0084h\n\u00da\u00fccU\u00b2&\u00bf\u0004\u00b8\u00894J\u000f_\u008c\u00f0q\u00e9\u0018\u00c1\u00a1`D\u0082\u00cb\u00b8\u00c6\u0005U\n\u0098\u00b3\u0093\u00e0f\u00df\u00ef6?\u00e1Y\u00c4\u00d4(\u0002\u0000K\u0016\u00d6\u00b7\u0012\u00e1\u0090\u00b4\u00c2\u00ddTEe\u00e4\u00940p\u00b7t\u00cb2?R,\u00137$\u0095]\u00a2f\u00d7\u00fb\"1\u0014\u00a9\u0083(\u0080\u0087\u001dc\u008a\u0098}\u00f8Ol4r1\u00cf!\u00c5\u00f5\u001e\u00814B\u0004\u00fc\u0007\u00fb\u00c0\u0083\u00c9\u000b\u00ea\u0095\u00a3\u00b5\u00ceB3w\n\u00de\u0087 \u00b2\u00c2\u00e4]\u0081n\u00d5qUJ,\u00cca3\u00f7$\u00fb1v\u008b\u0017rF\\-\u00b1\u00da\u00ae\u0018v\u0094\u00fc\u0018[T \u0012vk.\u00ab\u008f\u001b3/\u0011C\u00c1gD\u00892\u009b\u00b1\u001a\u00f5\u00fc j\u0007\u00010\u00ed~~\u00af\u00f8\u00d4\u000bc\u0088\u00e1\u00b8\u00b9\u0011\u00bf\u0013\u00a5\u00cc\u00eb\\\u00f5\u0092W/\u00caK\u00b8(\u00dc(Q\u00e0\u00c5\u00dc\u00a6[\u00dc!\u009a\u00fa\\h\u001fS\u0083\u00d7#\u0097#L\u00e0S\u00a78=\u00fae\u00d2\u0011\\\u00fck\u00b4\u0089\u00eb_\u008e\u00c1\u00ab\u0080 s\u00af\u0012\u00b2\u001c[\u0085\u00c1Mc\u00c3n\b$~\u00d2S\u00a6\u00ec\u008a\u0002``\u00a7\u00d7\u008b\u0004\u00ac\u00d1\u00bc\u008e\u00e9\u0018\u00e6\u0016Y\u00e4\u0010\u00c1\u00dc\u00b7\u0010Z\u00c9R\u0001\u00e3\u00be\u00f6M\u00f0_2\u00ea\u0082\n?\u0018)x\u00f9\u00ed\u00eeP\"\n\u0087\u00d4\u00ea\u000f\u00c5+9\u00f6\u0087s\u00ee1\u0092@\u00f9\u00edx\u00cf\u00e47\u0000\u0084*\u00bd\u00c04\u0001 \u0011\u00cb\u00cf\u00ae3#\u0000{\u00ea\u00c3Je.K\u0092+\u0091\u00ef\u00b8i\u0014\u00ad\u0082\u0018\u0001\u00ae\u00ad\u00a5\u00ed\bF\u001b\u008a\u00b3\u00b9\u00b7\u00d5U(\u00e9&\u0019g0\u00bdF\u0014\u00ba\u0093\u00ca|\u00dc\u0095\u0001\u00f62S\u00b5Pfd\u00dcN\u008e\t\u00bf/\u009a>\u0010\u000fJ;\b@\u001f\u00a1\u001e\u00fc\u00cc\u00dd\u00bf\u00c0ve\u00ae\u00dd\u00ab\u00e1\u00b0\u00079\u0080\u008d\u00e0=\u001b\u00db3\u00eb\u00a7\u00f7\u00d6y\u00a9\bw.A \u00f4\u00deZh\"\u0000\u00f1\u00c3\u00b2\u0089\u00c6J\u00b7\u0086\u00b0\u00e2\u00ce\u001f\u0087\u00eaO\u0099\u0005\u00b0{\u00e6\f\u00f3\u0019&\u00dc\u00be z<\u00b1\u0007N\u00df\u00ac?B~\u00a1\u009d003\u0003\u00d5\u0082\u00ee\u00cbA\u00bfrG\u0083\u0089\u0085\u00desut\u00f9 \u00f0\u00dc\u0093\u00e9G\u00bc\u0096\\\u00f5n\u0096\u00a7\u00e6\u00e1#\u00f0\u00f2\u0090X\u007fh~\u00f8\u0000\u0015\u0015\u00ed\u009b\u00fbY\u009fn\u0010\u00cc1o\u00fa\u0017\u00d7\u00d3h\u00d0\u00fc\u00b0\u00f1\u00971v>\u0010\u00c6\u0094\u00b2\u0097\u00da\u0099\"[PF\u0096g\u00a4\u00f1\u00ae;\u0018\u00b5\u00c3\u0091'\u0096\u00bct\u00dba\u00e6\u0083{Fv\u00ae\u0005O\u00b6GffR\u009du";
                        var17_8 = "s\u00f6\u0001\u0083\u0005\u00c5\u00a5\u0018K\u00a3\u00e4]\u00f7\u00fdN\u00a0\u0097\u00dd\u00e7x\u009f\u00a3\u0001m s\u00ee}%\u00af\\\u0002\u00fb\u00ec\u00fd\u00856\u0019\u00e8\u00ad\u00c0\u008b\u0084\u000f=\u00a86\\\u00e0\u00cf\u00ec\u00fd\u00fb\u00d4\u007f\u00d2m\u0018\u00c2\u009c\u0019\u0084h\n\u00da\u00fccU\u00b2&\u00bf\u0004\u00b8\u00894J\u000f_\u008c\u00f0q\u00e9\u0018\u00c1\u00a1`D\u0082\u00cb\u00b8\u00c6\u0005U\n\u0098\u00b3\u0093\u00e0f\u00df\u00ef6?\u00e1Y\u00c4\u00d4(\u0002\u0000K\u0016\u00d6\u00b7\u0012\u00e1\u0090\u00b4\u00c2\u00ddTEe\u00e4\u00940p\u00b7t\u00cb2?R,\u00137$\u0095]\u00a2f\u00d7\u00fb\"1\u0014\u00a9\u0083(\u0080\u0087\u001dc\u008a\u0098}\u00f8Ol4r1\u00cf!\u00c5\u00f5\u001e\u00814B\u0004\u00fc\u0007\u00fb\u00c0\u0083\u00c9\u000b\u00ea\u0095\u00a3\u00b5\u00ceB3w\n\u00de\u0087 \u00b2\u00c2\u00e4]\u0081n\u00d5qUJ,\u00cca3\u00f7$\u00fb1v\u008b\u0017rF\\-\u00b1\u00da\u00ae\u0018v\u0094\u00fc\u0018[T \u0012vk.\u00ab\u008f\u001b3/\u0011C\u00c1gD\u00892\u009b\u00b1\u001a\u00f5\u00fc j\u0007\u00010\u00ed~~\u00af\u00f8\u00d4\u000bc\u0088\u00e1\u00b8\u00b9\u0011\u00bf\u0013\u00a5\u00cc\u00eb\\\u00f5\u0092W/\u00caK\u00b8(\u00dc(Q\u00e0\u00c5\u00dc\u00a6[\u00dc!\u009a\u00fa\\h\u001fS\u0083\u00d7#\u0097#L\u00e0S\u00a78=\u00fae\u00d2\u0011\\\u00fck\u00b4\u0089\u00eb_\u008e\u00c1\u00ab\u0080 s\u00af\u0012\u00b2\u001c[\u0085\u00c1Mc\u00c3n\b$~\u00d2S\u00a6\u00ec\u008a\u0002``\u00a7\u00d7\u008b\u0004\u00ac\u00d1\u00bc\u008e\u00e9\u0018\u00e6\u0016Y\u00e4\u0010\u00c1\u00dc\u00b7\u0010Z\u00c9R\u0001\u00e3\u00be\u00f6M\u00f0_2\u00ea\u0082\n?\u0018)x\u00f9\u00ed\u00eeP\"\n\u0087\u00d4\u00ea\u000f\u00c5+9\u00f6\u0087s\u00ee1\u0092@\u00f9\u00edx\u00cf\u00e47\u0000\u0084*\u00bd\u00c04\u0001 \u0011\u00cb\u00cf\u00ae3#\u0000{\u00ea\u00c3Je.K\u0092+\u0091\u00ef\u00b8i\u0014\u00ad\u0082\u0018\u0001\u00ae\u00ad\u00a5\u00ed\bF\u001b\u008a\u00b3\u00b9\u00b7\u00d5U(\u00e9&\u0019g0\u00bdF\u0014\u00ba\u0093\u00ca|\u00dc\u0095\u0001\u00f62S\u00b5Pfd\u00dcN\u008e\t\u00bf/\u009a>\u0010\u000fJ;\b@\u001f\u00a1\u001e\u00fc\u00cc\u00dd\u00bf\u00c0ve\u00ae\u00dd\u00ab\u00e1\u00b0\u00079\u0080\u008d\u00e0=\u001b\u00db3\u00eb\u00a7\u00f7\u00d6y\u00a9\bw.A \u00f4\u00deZh\"\u0000\u00f1\u00c3\u00b2\u0089\u00c6J\u00b7\u0086\u00b0\u00e2\u00ce\u001f\u0087\u00eaO\u0099\u0005\u00b0{\u00e6\f\u00f3\u0019&\u00dc\u00be z<\u00b1\u0007N\u00df\u00ac?B~\u00a1\u009d003\u0003\u00d5\u0082\u00ee\u00cbA\u00bfrG\u0083\u0089\u0085\u00desut\u00f9 \u00f0\u00dc\u0093\u00e9G\u00bc\u0096\\\u00f5n\u0096\u00a7\u00e6\u00e1#\u00f0\u00f2\u0090X\u007fh~\u00f8\u0000\u0015\u0015\u00ed\u009b\u00fbY\u009fn\u0010\u00cc1o\u00fa\u0017\u00d7\u00d3h\u00d0\u00fc\u00b0\u00f1\u00971v>\u0010\u00c6\u0094\u00b2\u0097\u00da\u0099\"[PF\u0096g\u00a4\u00f1\u00ae;\u0018\u00b5\u00c3\u0091'\u0096\u00bct\u00dba\u00e6\u0083{Fv\u00ae\u0005O\u00b6GffR\u009du".length();
                        var14_9 = 24;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = AutoTool.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "pK}&\u00de\u0096%Q\u00c1\u00d6\u00d5\u0017>\u00a1.z\u00c0$\u00cd\u00ae\u00f8Q\u00f0j\u00107_\u00a1\u008e\u00a5s*\u008e\b\u00b3v\u00fc\\\u00bc|\u00f4";
                            var17_8 = "pK}&\u00de\u0096%Q\u00c1\u00d6\u00d5\u0017>\u00a1.z\u00c0$\u00cd\u00ae\u00f8Q\u00f0j\u00107_\u00a1\u008e\u00a5s*\u008e\b\u00b3v\u00fc\\\u00bc|\u00f4".length();
                            var14_9 = 24;
                            var13_10 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = AutoTool.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_11 = var11_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoTool.c = var18_5;
                AutoTool.d = new String[22];
                AutoTool.k = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v10 = v10;
                    v10[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[5];
                var3_15 = 0;
                var4_16 = "\u00da\u00ee\u0082?\u00d1\u0099\u008e\u00ca\u00e8V\u00a9\u00b5\u00a5\u00f5\t\u0010\u001f\u00fc\u00b7\u0087\u00b2\u008d\u00a6\u00ec";
                var5_17 = "\u00da\u00ee\u0082?\u00d1\u0099\u008e\u00ca\u00e8V\u00a9\u00b5\u00a5\u00f5\t\u0010\u001f\u00fc\u00b7\u0087\u00b2\u008d\u00a6\u00ec".length();
                var2_18 = 0;
                while (true) {
                    var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                    v11 = var6_14;
                    v12 = var3_15++;
                    v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    var4_16 = "\u00ef\u0002\u00e6_\u0085\u009f\u007fD\u00bf]WatermarkWidget\u008a\u00e1\u0095}\u00c1";
                    var5_17 = "\u00ef\u0002\u00e6_\u0085\u009f\u007fD\u00bf]WatermarkWidget\u008a\u00e1\u0095}\u00c1".length();
                    var2_18 = 0;
                    while (true) {
                        var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                        v11 = var6_14;
                        v12 = var3_15++;
                        v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    break block21;
                    break;
                }
            }
            var8_20 = v13;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            v15 = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        AutoTool.f = var6_14;
        AutoTool.g = new Integer[5];
        var26_22 = new KProperty[4];
        3724147114075574113L ^ var20;
        1494007610000577452L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(AutoTool.class, "silent", "getSilent()Z", 0));
        5052387235378592248L ^ var20;
        4889319068974794681L ^ var20;
        var26_22[1] = Reflection.property1(new PropertyReference1Impl(AutoTool.class, "swapBack", "getSwapBack()Z", 0));
        7108741198237911621L ^ var20;
        8519707424523490723L ^ var20;
        var26_22[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoTool.class, "saveItem", "getSaveItem()Z", 0));
        186717355957499138L ^ var20;
        5218807480763752999L ^ var20;
        var26_22[3] = Reflection.property1(new PropertyReference1Impl(AutoTool.class, "echestSilk", "getEchestSilk()Z", 0));
        AutoTool.N = var26_22;
        AutoTool.o = new AutoTool(var24_2);
        1968879664542637402L ^ var20;
        2667702988107845025L ^ var20;
        AutoTool.y = SettingFactory.R(AutoTool.o, "silent", false, null, null, 12, var22Fixall, null);
        6362800525162575798L ^ var20;
        AutoTool.K = SettingFactory.R(AutoTool.o, "swap-back", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, V(), ()Ljava/lang/Boolean;)(), 4, var22Fixall, null);
        5481971337083833894L ^ var20;
        6116305557577322182L ^ var20;
        AutoTool.C = SettingFactory.R(AutoTool.o, "save-item", true, null, null, 12, var22Fixall, null);
        3102959134899291029L ^ var20;
        6116305557577322182L ^ var20;
        AutoTool.U = SettingFactory.R(AutoTool.o, "echest-silk", true, null, null, 12, var22Fixall, null);
        AutoTool.l = new ArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x32C1;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoTool", exception);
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
            AutoTool.d[n11] = AutoTool.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoTool.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoTool" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7075;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoTool", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoTool.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoTool.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoTool" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoTool.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoTool.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

