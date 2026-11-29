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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil04;
import su.catlean.ItemUtil;
import su.catlean.gofra.Flow;
import su.catlean.ODEWc;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.InteractUtil;
import su.catlean.ReflectionUtil98;
import su.catlean.Comparator10;
import su.catlean.CategoryRegistry;
import su.catlean.EnumHolder99;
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
import su.catlean.Comparator24;

public final class AutoLand
extends ModuleBase {
    @NotNull
    public static final AutoLand I;
    static final KProperty[] g;
    @NotNull
    private static final LambdaFn41 b;
    @NotNull
    private static final LambdaFn29 M;
    @NotNull
    private static final LambdaFn36 k;
    @NotNull
    private static final BooleanSetting d;
    @NotNull
    private static final BooleanSetting R;
    @NotNull
    private static final BooleanSetting r;
    @NotNull
    private static final BooleanSetting z;
    @NotNull
    private static final BooleanSetting u;
    @NotNull
    private static final BooleanSetting x;
    @NotNull
    private static final BooleanSetting n;
    @NotNull
    private static final BooleanSetting o;
    @NotNull
    private static final n X;
    private static final long c;
    private static final String[] e;
    private static final String[] f;
    private static final Map i;
    private static final long[] l;
    private static final Integer[] m;
    private static final Map q;

    private AutoLand(char c10, int n10, short s10) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x32F9DB8F711DL;
        long cfr_ignored_0 = 0x1065DE09D2C9EC9EL ^ l10;
        super(l11, "auto-land", CategoryRegistry.m(), null, 4, null);
    }

    private final EnumHolder134 A(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0xB4825088272L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder134)((Object)b.k((short)n10, this, g[0], (short)n11, n12));
    }

    private final void k(EnumHolder134 uw2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x60230F3267FDL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        b.P(this, n10, g[0], (short)n11, (Object)uw2, (short)n12);
    }

    private final int K(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x48B8B2C71D93L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)M.k((short)n10, this, g[1], (short)n11, n12)).intValue();
    }

    private final void x(long l10, int n10) {
        long l11 = (l10 = c ^ l10) ^ 0x2F2358595665L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        M.P(this, n11, g[1], (short)n12, n10, (short)n13);
    }

    private final SettingGroup J(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x7D1F41B209ACL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)k.k((short)n10, this, g[WatermarkWidget], (short)n11, n12);
    }

    private final boolean P(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6B13B2899ED3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)d.k((short)n10, this, g[3], (short)n11, n12);
    }

    private final void m(boolean bl2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x499B68CB8470L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        d.P(this, n10, g[3], (short)n11, bl2, (short)n12);
    }

    private final boolean T(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x651E4113CAC6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)R.k((short)n10, this, g[4], (short)n11, n12);
    }

    private final void G(boolean bl2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x59E38EEE795DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        R.P(this, n10, g[4], (short)n11, bl2, (short)n12);
    }

    private final boolean p(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x27A0A3E17971L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)r.k((short)n10, this, g[5], (short)n11, n12);
    }

    private final void t(char c10, boolean bl2, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x6DAFA4CE04F7L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        r.P(this, n11, g[5], (short)n12, bl2, (short)n13);
    }

    private final boolean u(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x794812DBF774L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)z.k((short)n10, this, g[AutoLand.c("o", (int)7622, (long)(0x1C9BEFB122BAE3AEL ^ l10))], (short)n11, n12);
    }

    private final void F(boolean bl2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x72D7BFE61C9DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        z.P(this, n10, g[AutoLand.c("o", (int)7826, (long)(0x16C040B9655B3B0DL ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean i(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x43DAFBF68970L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)u.k((short)n10, this, g[AutoLand.c("o", (int)18759, (long)(0x45AA62E4D967C92EL ^ l10))], (short)n11, n12);
    }

    private final void M(boolean bl2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x6E3286CE71F9L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        u.P(this, n10, g[AutoLand.c("o", (int)8489, (long)(0x7B665E75AA1869DBL ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean c(short s10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x6E67F2A39B22L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)x.k((short)n12, this, g[AutoLand.c("o", (int)5298, (long)(0x702E8F12E3D20684L ^ l10))], (short)n13, n14);
    }

    private final void O(long l10, boolean bl2) {
        long l11 = (l10 = c ^ l10) ^ 0xC80103AB2CBL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        x.P(this, n10, g[AutoLand.c("o", (int)24274, (long)(0x5EBA6F9445495510L ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean H(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4F7AC2106355L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n10, this, g[AutoLand.c("o", (int)1485, (long)(0x32269EA73F56EF85L ^ l10))], (short)n11, n12);
    }

    private final void u(long l10, boolean bl2) {
        long l11 = (l10 = c ^ l10) ^ 0x7C10433F6096L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        n.P(this, n10, g[AutoLand.c("o", (int)15908, (long)(0x57EA07D871B8E7B7L ^ l10))], (short)n11, bl2, (short)n12);
    }

    private final boolean t(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x2C9CBABADC97L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)o.k((short)n10, this, g[AutoLand.c("o", (int)14710, (long)(0x4D6E4EF3CE8DECF3L ^ l10))], (short)n11, n12);
    }

    private final void x(boolean bl2, int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x4B6C6E3E6475L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        o.P(this, n12, g[AutoLand.c("o", (int)14710, (long)(0x4D6E236B8930E40BL ^ l10))], (short)n13, bl2, (short)n14);
    }

    @Flow
    private final void H(PlayerUpdateEvent playerUpdateEvent) {
        block17: {
            boolean bl2;
            CallSite callSite;
            long l10;
            int n10;
            long l11;
            block20: {
                long l12;
                block21: {
                    long l13;
                    block18: {
                        long l14;
                        block19: {
                            block16: {
                                long l15 = l11 = c ^ 0x6FF73A4B0204L;
                                long l16 = l15 ^ 0x15BFA5BAED4AL;
                                l14 = l15 ^ 0x127DD56D938CL;
                                l13 = l15 ^ 0x38D5F59EDE8BL;
                                long l17 = l15 ^ 0x19559F15476L;
                                l12 = l15 ^ 0x719BADC72C4EL;
                                long l18 = l15 ^ 0x190C6ABCD3BFL;
                                long l19 = l15 ^ 0x76278907EE88L;
                                n10 = (int)(l19 >>> 56);
                                l10 = l19 << 8 >>> 8;
                                callSite = ReflectionInterop.a("A", (long)-3608584152162084733L, (long)l11);
                                try {
                                    try {
                                        bl2 = X.z(this.K(l16), l18);
                                        if (callSite == null) break block16;
                                        if (!bl2) break block17;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3703941092534559476L, (long)l11);
                                    }
                                    bl2 = this.x(l17);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3703941092534559476L, (long)l11);
                                }
                            }
                            try {
                                if (callSite == null) break block18;
                                if (!bl2) break block19;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3703941092534559476L, (long)l11);
                            }
                            return;
                        }
                        bl2 = this.H(l14);
                    }
                    try {
                        try {
                            try {
                                if (callSite == null) break block20;
                                if (!bl2) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3703941092534559476L, (long)l11);
                            }
                            bl2 = this.e(l13);
                            if (callSite == null) break block20;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3703941092534559476L, (long)l11);
                        }
                        if (!bl2) break block21;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3703941092534559476L, (long)l11);
                    }
                    return;
                }
                bl2 = this.t(l12);
            }
            try {
                try {
                    if (callSite == null || !bl2) break block17;
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3703941092534559476L, (long)l11);
                }
                bl2 = this.w((byte)n10, l10);
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-3703941092534559476L, (long)l11);
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean x(long var1Fixall) {
        block41: {
            block42: {
                block39: {
                    block37: {
                        block38: {
                            block31: {
                                block32: {
                                    EnumHolder135 = var1Fixall = AutoLand.c ^ var1Fixall;
                                    var3_2 = EnumHolder135 ^ 86162440775857L;
                                    var5_3 = EnumHolder135 ^ 42211771803192L;
                                    var7_4 = EnumHolder135 ^ 57164714397852L;
                                    Proxy = EnumHolder135 ^ 140330736882125L;
                                    var9_5 = (int)(Proxy >>> 48);
                                    var10_6 = (int)(Proxy << 16 >>> 32);
                                    var11_7 = (int)(Proxy << 48 >>> 48);
                                    var12_8 = EnumHolder135 ^ 110328317926444L;
                                    var14_9 = EnumHolder135 ^ 34886295245944L;
                                    var16_10 = EnumHolder135 ^ 118107156042152L;
                                    ShaderManager = EnumHolder135 ^ 117405829055865L;
                                    var18_11 = (int)(ShaderManager >>> 56);
                                    var19_12 = ShaderManager << 8 >>> 8;
                                    var21_13 = EnumHolder135 ^ 90285762806276L;
                                    var26_14 = InteractUtil.j.e(var12_8);
                                    var24_15 = ReflectionInterop.a("A", (long)6337026227385123481L, (long)var1Fixall);
                                    var27_16 = false;
                                    var28_18 = var26_14;
                                    var29_19 = new ArrayList<E>();
                                    var30_20 = false;
                                    for (T var32_22 : var28_18) {
                                        block36: {
                                            block34: {
                                                block35: {
                                                    block33: {
                                                        var33_23 = (BlockPos)var32_22;
                                                        var34_24 = false;
                                                        7519080596231999965L ^ var1Fixall;
                                                        Intrinsics.checkNotNullExpressionValue(Mc.i((char)var9_5, var10_6, (short)var11_7).getBlockState(var33_23).getBlock(), "getBlock(...)");
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var1Fixall < 0L) break block31;
                                                                    Internal36 = Intrinsics.areEqual(var35_25, Blocks.FARMLAND);
                                                                    if (var24_15 == null) break block32;
                                                                    ReflectionUtil156 = var24_15;
                                                                    if (var1Fixall >= 0L) {
                                                                        if (ReflectionUtil156 == null) break block33;
                                                                    }
                                                                    ** GOTO lbl59
                                                                }
                                                                catch (NumberFormatException EnumHolder136) {
                                                                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)6233805560984684310L, (long)var1Fixall);
                                                                }
                                                                if (!Internal36) break block34;
                                                            }
                                                            catch (NumberFormatException EnumHolder137) {
                                                                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)6233805560984684310L, (long)var1Fixall);
                                                            }
                                                            cfr_temp_0 = Mc.f(var14_9).getEyePos().distanceTo(var33_23.toCenterPos().add(0.0, 0.4375, 0.0)) - Mc.f(var14_9).getBlockInteractionRange();
                                                            ReflectionUtil157 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException RenderUtil08) {
                                                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)6233805560984684310L, (long)var1Fixall);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            ReflectionUtil156 = var24_15;
lbl59:
                                                            // WatermarkWidget sources

                                                            if (var1Fixall > 0L) {
                                                                if (ReflectionUtil156 == null) break block35;
                                                                if (ReflectionUtil157 >= 0) break block34;
                                                            }
                                                            ** GOTO lbl73
                                                        }
                                                        catch (NumberFormatException ItemUtil10) {
                                                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)6233805560984684310L, (long)var1Fixall);
                                                        }
                                                        ReflectionUtil157 = (int)Mc.i((char)var9_5, var10_6, (short)var11_7).getBlockState(var33_23.up()).isAir();
                                                    }
                                                    catch (NumberFormatException v10) {
                                                        throw ReflectionInterop.a("A", (Object)v10, (long)6233805560984684310L, (long)var1Fixall);
                                                    }
                                                }
                                                try {
                                                    ReflectionUtil156 = var24_15;
lbl73:
                                                    // WatermarkWidget sources

                                                    if (ReflectionUtil156 == null) break block36;
                                                    if (ReflectionUtil157 == 0) break block34;
                                                }
                                                catch (NumberFormatException v11) {
                                                    throw ReflectionInterop.a("A", (Object)v11, (long)6233805560984684310L, (long)var1Fixall);
                                                }
                                                ReflectionUtil157 = 1;
                                                break block36;
                                            }
                                            ReflectionUtil157 = 0;
                                        }
                                        if (ReflectionUtil157 == 0) continue;
                                        var29_19.add(var32_22);
                                        if (var24_15 != null) continue;
                                        break;
                                    }
                                    var26_14 = (List)var29_19;
                                    var27_16 = false;
                                    var28_18 = var26_14;
                                    var29_19 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var26_14, (int)AutoLand.c("o", (int)14710, (long)(5579466245691643083L ^ var1Fixall))));
                                    if (var1Fixall < 0L) break block31;
                                    Internal36 = false;
                                }
                                var30_20 = Internal36;
                            }
                            block23: for (T var32_22 : var28_18) {
                                v12 = var29_19;
                                var33_23 = (BlockPos)var32_22;
                                if (var1Fixall < 0L) break block37;
                                var36_26 = v12;
                                var34_24 = false;
                                try {
                                    var36_26.add(new BlockHitResult(var33_23.toCenterPos().add(0.0, 0.4375, 0.0), Direction.UP, var33_23, false));
                                    while (var24_15 != null) {
                                        if (var24_15 != null) continue block23;
                                        if (var1Fixall < 0L) continue;
                                        break block23;
                                    }
                                    break block38;
                                }
                                catch (NumberFormatException v13) {
                                    throw ReflectionInterop.a("A", (Object)v13, (long)6233805560984684310L, (long)var1Fixall);
                                }
                            }
                            var26_14 = (List)var29_19;
                            var27_16 = false;
                        }
                        v12 = var26_14;
                    }
                    var25_27 = CollectionsKt.sortedWith(v12, new Comparator24());
                    var26_14 = this.f(var16_10);
                    var27_17 = ItemUtil.I.M((ItemUtil04)LambdaMetafactory.metafactory(null, null, null, (Lnet/minecraft/item/ItemStack;)Z, p(java.util.List net.minecraft.item.ItemStack ), (Lnet/minecraft/item/ItemStack;)Z)((List)var26_14), var5_3, this.A(var3_2));
                    try {
                        block40: {
                            try {
                                try {
                                    try {
                                        v14 = var25_27.isEmpty();
                                        if (var24_15 == null) break block39;
                                        if (v14) break block40;
                                    }
                                    catch (NumberFormatException v15) {
                                        throw ReflectionInterop.a("A", (Object)v15, (long)6233805560984684310L, (long)var1Fixall);
                                    }
                                    v16 /* !! */  = var27_17;
                                    if (var24_15 == null) break block41;
                                }
                                catch (NumberFormatException v17) {
                                    throw ReflectionInterop.a("A", (Object)v17, (long)6233805560984684310L, (long)var1Fixall);
                                }
                                if (v16 /* !! */ .y()) break block42;
                            }
                            catch (NumberFormatException v18) {
                                throw ReflectionInterop.a("A", (Object)v18, (long)6233805560984684310L, (long)var1Fixall);
                            }
                        }
                        v14 = false;
                    }
                    catch (NumberFormatException v19) {
                        throw ReflectionInterop.a("A", (Object)v19, (long)6233805560984684310L, (long)var1Fixall);
                    }
                }
                return v14;
            }
            v16 /* !! */  = CollectionsKt.first(var25_27);
        }
        var28_18 = (BlockHitResult)v16 /* !! */ ;
        v20 = var28_18.getPos();
        1283358230377837436L ^ var1Fixall;
        Intrinsics.checkNotNullExpressionValue(v20, "getLocation(...)");
        var23_28 = v20;
        InputManager.Z.l(var7_4, new LambdaFn23(Rotation.g.Q((byte)var18_11, var19_12, var23_28), var21_13, 0, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U(su.catlean.SearchInvResult net.minecraft.util.hit.BlockHitResult ), ()Lkotlin/Unit;)((SearchInvResult)var27_17, (BlockHitResult)var28_18), WatermarkWidget, null));
        return true;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean w(byte var1Fixall, long var2_2) {
        block41: {
            block42: {
                block39: {
                    block37: {
                        block38: {
                            block31: {
                                block32: {
                                    EnumHolder135 = var4_3 = ((long)var1Fixall << 56 | var2_2 << 8 >>> 8) ^ AutoLand.c;
                                    var6_4 = EnumHolder135 ^ 63701098582607L;
                                    var8_5 = EnumHolder135 ^ 89983345974470L;
                                    var10_6 = EnumHolder135 ^ 75107746212450L;
                                    Proxy = EnumHolder135 ^ 8880303090483L;
                                    var12_7 = (int)(Proxy >>> 48);
                                    var13_8 = (int)(Proxy << 16 >>> 32);
                                    var14_9 = (int)(Proxy << 48 >>> 48);
                                    var15_10 = EnumHolder135 ^ 21874281309906L;
                                    var17_11 = EnumHolder135 ^ 114384807063174L;
                                    ShaderManager = EnumHolder135 ^ 32390433668999L;
                                    var19_12 = (int)(ShaderManager >>> 56);
                                    var20_13 = ShaderManager << 8 >>> 8;
                                    var22_14 = EnumHolder135 ^ 41436135602426L;
                                    var27_15 = InteractUtil.j.e(var15_10);
                                    var25_16 = ReflectionInterop.a("A", (long)-1364638560687654809L, (long)var4_3);
                                    var28_17 = false;
                                    var29_19 = var27_15;
                                    var30_20 = new ArrayList<E>();
                                    var31_21 = false;
                                    for (T var33_23 : var29_19) {
                                        block36: {
                                            block34: {
                                                block35: {
                                                    block33: {
                                                        var34_24 = (BlockPos)var33_23;
                                                        var35_25 = false;
                                                        7519133704829430563L ^ var4_3;
                                                        Intrinsics.checkNotNullExpressionValue(Mc.i((char)var12_7, var13_8, (short)var14_9).getBlockState(var34_24).getBlock(), "getBlock(...)");
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var1Fixall < 0) break block31;
                                                                    Internal36 = Intrinsics.areEqual(var36_26, Blocks.SOUL_SAND);
                                                                    if (var25_16 == null) break block32;
                                                                    ReflectionUtil156 = var25_16;
                                                                    if (var1Fixall >= 0) {
                                                                        if (ReflectionUtil156 == null) break block33;
                                                                    }
                                                                    ** GOTO lbl58
                                                                }
                                                                catch (NumberFormatException EnumHolder136) {
                                                                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-1406079023239496216L, (long)var4_3);
                                                                }
                                                                if (!Internal36) break block34;
                                                            }
                                                            catch (NumberFormatException EnumHolder137) {
                                                                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-1406079023239496216L, (long)var4_3);
                                                            }
                                                            cfr_temp_0 = Mc.f(var17_11).getEyePos().distanceTo(var34_24.toCenterPos().add(0.0, 0.5, 0.0)) - Mc.f(var17_11).getBlockInteractionRange();
                                                            ReflectionUtil157 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException RenderUtil08) {
                                                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-1406079023239496216L, (long)var4_3);
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            ReflectionUtil156 = var25_16;
lbl58:
                                                            // WatermarkWidget sources

                                                            if (var2_2 >= 0L) {
                                                                if (ReflectionUtil156 == null) break block35;
                                                                if (ReflectionUtil157 >= 0) break block34;
                                                            }
                                                            ** GOTO lbl72
                                                        }
                                                        catch (NumberFormatException ItemUtil10) {
                                                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-1406079023239496216L, (long)var4_3);
                                                        }
                                                        ReflectionUtil157 = (int)Mc.i((char)var12_7, var13_8, (short)var14_9).getBlockState(var34_24.up()).isAir();
                                                    }
                                                    catch (NumberFormatException v10) {
                                                        throw ReflectionInterop.a("A", (Object)v10, (long)-1406079023239496216L, (long)var4_3);
                                                    }
                                                }
                                                try {
                                                    ReflectionUtil156 = var25_16;
lbl72:
                                                    // WatermarkWidget sources

                                                    if (ReflectionUtil156 == null) break block36;
                                                    if (ReflectionUtil157 == 0) break block34;
                                                }
                                                catch (NumberFormatException v11) {
                                                    throw ReflectionInterop.a("A", (Object)v11, (long)-1406079023239496216L, (long)var4_3);
                                                }
                                                ReflectionUtil157 = 1;
                                                break block36;
                                            }
                                            ReflectionUtil157 = 0;
                                        }
                                        if (ReflectionUtil157 == 0) continue;
                                        var30_20.add(var33_23);
                                        if (var25_16 != null) continue;
                                        break;
                                    }
                                    var27_15 = (List)var30_20;
                                    var28_17 = false;
                                    var29_19 = var27_15;
                                    var30_20 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var27_15, (int)AutoLand.c("o", (int)14710, (long)(5579477595940793909L ^ var4_3))));
                                    if (var1Fixall < 0) break block31;
                                    Internal36 = false;
                                }
                                var31_21 = Internal36;
                            }
                            block23: for (T var33_23 : var29_19) {
                                v12 = var30_20;
                                var34_24 = (BlockPos)var33_23;
                                if (var1Fixall < 0) break block37;
                                var37_27 = v12;
                                var35_25 = false;
                                try {
                                    var37_27.add(new BlockHitResult(var34_24.toCenterPos().add(0.0, 0.5, 0.0), Direction.UP, var34_24, false));
                                    while (var25_16 != null) {
                                        if (var25_16 != null) continue block23;
                                        if (var1Fixall < 0) continue;
                                        break block23;
                                    }
                                    break block38;
                                }
                                catch (NumberFormatException v13) {
                                    throw ReflectionInterop.a("A", (Object)v13, (long)-1406079023239496216L, (long)var4_3);
                                }
                            }
                            var27_15 = (List)var30_20;
                            var28_17 = false;
                        }
                        v12 = var27_15;
                    }
                    var26_28 = CollectionsKt.sortedWith(v12, new ODEWc());
                    var27_15 = ItemUtil.I.M((ItemUtil04)LambdaMetafactory.metafactory(null, null, null, (Lnet/minecraft/item/ItemStack;)Z, i(net.minecraft.item.ItemStack ), (Lnet/minecraft/item/ItemStack;)Z)(), var8_5, this.A(var6_4));
                    try {
                        block40: {
                            try {
                                try {
                                    try {
                                        v14 = var26_28.isEmpty();
                                        if (var25_16 == null) break block39;
                                        if (v14) break block40;
                                    }
                                    catch (NumberFormatException v15) {
                                        throw ReflectionInterop.a("A", (Object)v15, (long)-1406079023239496216L, (long)var4_3);
                                    }
                                    v16 = var27_15;
                                    if (var25_16 == null) break block41;
                                }
                                catch (NumberFormatException v17) {
                                    throw ReflectionInterop.a("A", (Object)v17, (long)-1406079023239496216L, (long)var4_3);
                                }
                                if (v16.y()) break block42;
                            }
                            catch (NumberFormatException v18) {
                                throw ReflectionInterop.a("A", (Object)v18, (long)-1406079023239496216L, (long)var4_3);
                            }
                        }
                        v14 = false;
                    }
                    catch (NumberFormatException v19) {
                        throw ReflectionInterop.a("A", (Object)v19, (long)-1406079023239496216L, (long)var4_3);
                    }
                }
                return v14;
            }
            v16 = CollectionsKt.first(var26_28);
        }
        var28_18 = (BlockHitResult)v16;
        v20 = var28_18.getPos();
        1283262217198242178L ^ var4_3;
        Intrinsics.checkNotNullExpressionValue(v20, "getLocation(...)");
        var24_29 = v20;
        InputManager.Z.l(var10_6, new LambdaFn23(Rotation.g.Q((byte)var19_12, var20_13, var24_29), var22_14, 0, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, O(su.catlean.SearchInvResult net.minecraft.util.hit.BlockHitResult ), ()Lkotlin/Unit;)((SearchInvResult)var27_15, (BlockHitResult)var28_18), WatermarkWidget, null));
        return true;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean e(long var1Fixall) {
        block83: {
            block84: {
                block81: {
                    block79: {
                        block80: {
                            block64: {
                                block65: {
                                    EnumHolder135 = var1Fixall = AutoLand.c ^ var1Fixall;
                                    var3_2 = EnumHolder135 ^ 130970426761804L;
                                    var5_3 = EnumHolder135 ^ 34242126310597L;
                                    var7_4 = EnumHolder135 ^ 11807369550433L;
                                    Proxy = EnumHolder135 ^ 77936071187248L;
                                    var9_5 = (int)(Proxy >>> 48);
                                    var10_6 = (int)(Proxy << 16 >>> 32);
                                    var11_7 = (int)(Proxy << 48 >>> 48);
                                    var12_8 = EnumHolder135 ^ 102355452122833L;
                                    var14_9 = EnumHolder135 ^ 42856078368389L;
                                    ShaderManager = EnumHolder135 ^ 91839299571588L;
                                    var16_10 = (int)(ShaderManager >>> 56);
                                    var17_11 = ShaderManager << 8 >>> 8;
                                    var19_12 = EnumHolder135 ^ 118051047311609L;
                                    var24_13 = InteractUtil.j.e(var12_8);
                                    var25_14 = false;
                                    var26_16 = var24_13;
                                    var27_17 = new ArrayList<E>();
                                    var28_18 = false;
                                    var29_19 = var26_16.iterator();
                                    var22_20 = ReflectionInterop.a("A", (long)-2518468182903076764L, (long)var1Fixall);
                                    while (var29_19.hasNext()) {
                                        block78: {
                                            block76: {
                                                block77: {
                                                    block75: {
                                                        block73: {
                                                            block74: {
                                                                block67: {
                                                                    block69: {
                                                                        block68: {
                                                                            block66: {
                                                                                var30_21 = var29_19.next();
                                                                                var31_22 = (BlockPos)var30_21;
                                                                                var32_23 = false;
                                                                                365629810177433273L ^ var1Fixall;
                                                                                Intrinsics.checkNotNullExpressionValue(Mc.i((char)var9_5, var10_6, (short)var11_7).getBlockState(var31_22).getBlock(), "getBlock(...)");
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            if (var1Fixall <= 0L) break block64;
                                                                                            Internal36 = Intrinsics.areEqual(var33_24, Blocks.SAND);
                                                                                            if (var22_20 == null) break block65;
                                                                                            ReflectionUtil156 = var22_20;
                                                                                            if (var1Fixall >= 0L) {
                                                                                                if (ReflectionUtil156 == null) break block66;
                                                                                            }
                                                                                            ** GOTO lbl59
                                                                                        }
                                                                                        catch (NumberFormatException EnumHolder136) {
                                                                                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-2558092548078350869L, (long)var1Fixall);
                                                                                        }
                                                                                        if (Internal36) break block67;
                                                                                    }
                                                                                    catch (NumberFormatException EnumHolder137) {
                                                                                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-2558092548078350869L, (long)var1Fixall);
                                                                                    }
                                                                                    ReflectionUtil157 = Intrinsics.areEqual(var33_24, Blocks.DIRT);
                                                                                }
                                                                                catch (NumberFormatException RenderUtil08) {
                                                                                    throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-2558092548078350869L, (long)var1Fixall);
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    ReflectionUtil156 = var22_20;
lbl59:
                                                                                    // WatermarkWidget sources

                                                                                    if (var1Fixall > 0L) {
                                                                                        if (ReflectionUtil156 == null) break block68;
                                                                                        if (ReflectionUtil157) break block67;
                                                                                    }
                                                                                    ** GOTO lbl74
                                                                                }
                                                                                catch (NumberFormatException ItemUtil10) {
                                                                                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-2558092548078350869L, (long)var1Fixall);
                                                                                }
                                                                                ReflectionUtil157 = Intrinsics.areEqual(var33_24, Blocks.GRASS_BLOCK);
                                                                            }
                                                                            catch (NumberFormatException v10) {
                                                                                throw ReflectionInterop.a("A", (Object)v10, (long)-2558092548078350869L, (long)var1Fixall);
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                ReflectionUtil156 = var22_20;
lbl74:
                                                                                // WatermarkWidget sources

                                                                                if (ReflectionUtil156 == null) break block69;
                                                                                if (ReflectionUtil157) break block67;
                                                                            }
                                                                            catch (NumberFormatException v11) {
                                                                                throw ReflectionInterop.a("A", (Object)v11, (long)-2558092548078350869L, (long)var1Fixall);
                                                                            }
                                                                            ReflectionUtil157 = Intrinsics.areEqual(var33_24, Blocks.RED_SAND);
                                                                        }
                                                                        catch (NumberFormatException v12) {
                                                                            throw ReflectionInterop.a("A", (Object)v12, (long)-2558092548078350869L, (long)var1Fixall);
                                                                        }
                                                                    }
                                                                    if (!ReflectionUtil157) break block76;
                                                                }
                                                                var34_25 = EnumHolder99.x;
                                                                var35_26 = false;
                                                                var36_27 = var34_25;
                                                                var37_28 = new ArrayList<E>();
                                                                var38_29 = false;
                                                                var39_31 = var36_27.iterator();
                                                                block49: while (var39_31.hasNext()) {
                                                                    v13 /* !! */  = var39_31.next();
                                                                    while (true) {
                                                                        block72: {
                                                                            block71: {
                                                                                block70: {
                                                                                    var40_33 = v13 /* !! */ ;
                                                                                    var41_34 = (Direction)var40_33;
                                                                                    var42_35 = false;
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (var1Fixall <= 0L) ** GOTO lbl232
                                                                                                v14 /* !! */  = var41_34;
                                                                                                if (var22_20 != null) {
                                                                                                    v15 = Direction.UP;
                                                                                                    if (var1Fixall <= 0L || var22_20 == null) break block70;
                                                                                                }
                                                                                                ** GOTO lbl-1000
                                                                                            }
                                                                                            catch (NumberFormatException v16) {
                                                                                                throw ReflectionInterop.a("A", (Object)v16, (long)-2558092548078350869L, (long)var1Fixall);
                                                                                            }
                                                                                            if (v14 /* !! */  == v15) break block71;
                                                                                        }
                                                                                        catch (NumberFormatException v17) {
                                                                                            throw ReflectionInterop.a("A", (Object)v17, (long)-2558092548078350869L, (long)var1Fixall);
                                                                                        }
                                                                                        v18 = var41_34;
                                                                                        v15 = Direction.DOWN;
                                                                                    }
                                                                                    catch (NumberFormatException v19) {
                                                                                        throw ReflectionInterop.a("A", (Object)v19, (long)-2558092548078350869L, (long)var1Fixall);
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    if (v18 == v15) break block71;
                                                                                    v20 = true;
                                                                                    break block72;
                                                                                }
                                                                                catch (NumberFormatException v21) {
                                                                                    throw ReflectionInterop.a("A", (Object)v21, (long)-2558092548078350869L, (long)var1Fixall);
                                                                                }
                                                                            }
                                                                            v20 = false;
                                                                        }
                                                                        if (!v20) continue block49;
                                                                        var37_28.add(var40_33);
                                                                        if (var22_20 != null) continue block49;
                                                                        break;
                                                                    }
                                                                    break;
                                                                }
                                                                var34_25 = (List)var37_28;
                                                                v22 = false;
                                                                if (var1Fixall <= 0L) ** GOTO lbl148
                                                                var35_26 = v22;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                v13 /* !! */  = var34_25;
                                                                                if (var1Fixall < 0L) ** continue;
                                                                                if (var22_20 == null) break block73;
                                                                                v22 = v13 /* !! */  instanceof Collection;
lbl148:
                                                                                // WatermarkWidget sources

                                                                                if (!v22) break block74;
                                                                            }
                                                                            catch (NumberFormatException v23) {
                                                                                throw ReflectionInterop.a("A", (Object)v23, (long)-2558092548078350869L, (long)var1Fixall);
                                                                            }
                                                                            v24 = (Collection)var34_25;
                                                                            if (var22_20 == null) break block73;
                                                                        }
                                                                        catch (NumberFormatException v25) {
                                                                            throw ReflectionInterop.a("A", (Object)v25, (long)-2558092548078350869L, (long)var1Fixall);
                                                                        }
                                                                        if (!v24.isEmpty()) break block74;
                                                                    }
                                                                    catch (NumberFormatException v26) {
                                                                        throw ReflectionInterop.a("A", (Object)v26, (long)-2558092548078350869L, (long)var1Fixall);
                                                                    }
                                                                    v27 = 0;
                                                                    break block75;
                                                                }
                                                                catch (NumberFormatException v28) {
                                                                    throw ReflectionInterop.a("A", (Object)v28, (long)-2558092548078350869L, (long)var1Fixall);
                                                                }
                                                            }
                                                            v24 = var34_25;
                                                        }
                                                        for (Collection<T> var37_28 : v24) {
                                                            var38_30 = (Direction)var37_28;
                                                            var39_32 = false;
                                                            v29 = Intrinsics.areEqual(Mc.i((char)var9_5, var10_6, (short)var11_7).getBlockState(var31_22.offset(var38_30)).getBlock(), Blocks.WATER);
                                                            while (v29) {
                                                                v29 = true;
                                                                if (var1Fixall <= 0L || var22_20 == null) continue;
                                                                break block75;
                                                            }
                                                        }
                                                        v27 = 0;
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                if (var1Fixall > 0L) {
                                                                    if (v27 == 0) break block76;
                                                                    cfr_temp_0 = Mc.f(var14_9).getEyePos().distanceTo(var31_22.toCenterPos().add(0.0, 0.5, 0.0)) - Mc.f(var14_9).getBlockInteractionRange();
                                                                    v27 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                }
                                                                v30 = var22_20;
                                                                if (var1Fixall >= 0L) {
                                                                    if (v30 == null) break block77;
                                                                }
                                                                ** GOTO lbl204
                                                            }
                                                            catch (NumberFormatException v31) {
                                                                throw ReflectionInterop.a("A", (Object)v31, (long)-2558092548078350869L, (long)var1Fixall);
                                                            }
                                                            if (v27 >= 0) break block76;
                                                        }
                                                        catch (NumberFormatException v32) {
                                                            throw ReflectionInterop.a("A", (Object)v32, (long)-2558092548078350869L, (long)var1Fixall);
                                                        }
                                                        v27 = (int)Mc.i((char)var9_5, var10_6, (short)var11_7).getBlockState(var31_22.up()).isAir();
                                                    }
                                                    catch (NumberFormatException v33) {
                                                        throw ReflectionInterop.a("A", (Object)v33, (long)-2558092548078350869L, (long)var1Fixall);
                                                    }
                                                }
                                                try {
                                                    v30 = var22_20;
lbl204:
                                                    // WatermarkWidget sources

                                                    if (v30 == null) break block78;
                                                    if (v27 == 0) break block76;
                                                }
                                                catch (NumberFormatException v34) {
                                                    throw ReflectionInterop.a("A", (Object)v34, (long)-2558092548078350869L, (long)var1Fixall);
                                                }
                                                v27 = 1;
                                                break block78;
                                            }
                                            v27 = 0;
                                        }
                                        if (v27 == 0) continue;
                                        var27_17.add(var30_21);
                                        if (var22_20 != null) continue;
                                        break;
                                    }
                                    var24_13 = (List)var27_17;
                                    var25_14 = false;
                                    var26_16 = var24_13;
                                    var27_17 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault(var24_13, (int)AutoLand.c("o", (int)21709, (long)(4281686770922484612L ^ var1Fixall))));
                                    if (var1Fixall < 0L) break block64;
                                    Internal36 = false;
                                }
                                var28_18 = Internal36;
                            }
                            block53: for (T v14 : var26_16) lbl-1000:
                            // WatermarkWidget sources

                            {
                                var30_21 = v14 /* !! */ ;
lbl232:
                                // WatermarkWidget sources

                                v35 = var27_17;
                                var31_22 = (BlockPos)var30_21;
                                if (var1Fixall < 0L) break block79;
                                var43_36 = v35;
                                var32_23 = false;
                                try {
                                    var43_36.add(new BlockHitResult(var31_22.toCenterPos().add(0.0, 0.5, 0.0), Direction.UP, var31_22, false));
                                    while (var22_20 != null) {
                                        if (var22_20 != null) continue block53;
                                        if (var1Fixall < 0L) continue;
                                        break block53;
                                    }
                                    break block80;
                                }
                                catch (NumberFormatException v36) {
                                    throw ReflectionInterop.a("A", (Object)v36, (long)-2558092548078350869L, (long)var1Fixall);
                                }
                            }
                            var24_13 = (List)var27_17;
                            var25_14 = false;
                        }
                        v35 = var24_13;
                    }
                    var23_37 = CollectionsKt.sortedWith(v35, new Comparator10());
                    var24_13 = ItemUtil.I.M((ItemUtil04)LambdaMetafactory.metafactory(null, null, null, (Lnet/minecraft/item/ItemStack;)Z, R(net.minecraft.item.ItemStack ), (Lnet/minecraft/item/ItemStack;)Z)(), var5_3, this.A(var3_2));
                    try {
                        block82: {
                            try {
                                try {
                                    try {
                                        v37 = var23_37.isEmpty();
                                        if (var22_20 == null) break block81;
                                        if (v37) break block82;
                                    }
                                    catch (NumberFormatException v38) {
                                        throw ReflectionInterop.a("A", (Object)v38, (long)-2558092548078350869L, (long)var1Fixall);
                                    }
                                    v39 = var24_13;
                                    if (var22_20 == null) break block83;
                                }
                                catch (NumberFormatException v40) {
                                    throw ReflectionInterop.a("A", (Object)v40, (long)-2558092548078350869L, (long)var1Fixall);
                                }
                                if (v39.y()) break block84;
                            }
                            catch (NumberFormatException v41) {
                                throw ReflectionInterop.a("A", (Object)v41, (long)-2558092548078350869L, (long)var1Fixall);
                            }
                        }
                        v37 = false;
                    }
                    catch (NumberFormatException v42) {
                        throw ReflectionInterop.a("A", (Object)v42, (long)-2558092548078350869L, (long)var1Fixall);
                    }
                }
                return v37;
            }
            v39 = CollectionsKt.first(var23_37);
        }
        var25_15 = (BlockHitResult)v39;
        v43 = var25_15.getPos();
        42183965344189599L ^ var1Fixall;
        Intrinsics.checkNotNullExpressionValue(v43, "getLocation(...)");
        var21_38 = v43;
        InputManager.Z.l(var7_4, new LambdaFn23(Rotation.g.Q((byte)var16_10, var17_11, var21_38), var19_12, 0, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, R(su.catlean.SearchInvResult net.minecraft.util.hit.BlockHitResult ), ()Lkotlin/Unit;)((SearchInvResult)var24_13, (BlockHitResult)var25_15), WatermarkWidget, null));
        return true;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final List f(long var1Fixall) {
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
                                                    EnumHolder135 = var1Fixall = AutoLand.c ^ var1Fixall;
                                                    var3_2 = EnumHolder135 ^ 17970587307126L;
                                                    var5_3 = EnumHolder135 ^ 86520694538867L;
                                                    Proxy = EnumHolder135 ^ 98540696890917L;
                                                    var7_4 = (int)(Proxy >>> 48);
                                                    var8_5 = (int)(Proxy << 16 >>> 32);
                                                    var9_6 = (int)(Proxy << 48 >>> 48);
                                                    var10_7 = EnumHolder135 ^ 102164572793812L;
                                                    var12_8 = EnumHolder135 ^ 91151965863873L;
                                                    var14_9 = EnumHolder135 ^ 127690492279927L;
                                                    var17_10 = new ArrayList<E>();
                                                    var16_11 = ReflectionInterop.a("A", (long)5203294925007084893L, (long)var1Fixall);
                                                    try {
                                                        try {
                                                            ShaderManager = this.P(var10_7);
                                                            if (var16_11 == null) break block28;
                                                            if (!ShaderManager) break block29;
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw ReflectionInterop.a("A", (Object)Internal36, (long)5280083315693770962L, (long)var1Fixall);
                                                        }
                                                        ReflectionUtil156 = Items.WHEAT_SEEDS;
                                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)AutoLand.b("q", (int)3231, (long)(1634153480822856506L ^ var1Fixall)));
                                                        var17_10.add(ReflectionUtil156);
                                                    }
                                                    catch (NumberFormatException EnumHolder136) {
                                                        throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)5280083315693770962L, (long)var1Fixall);
                                                    }
                                                }
                                                ShaderManager = this.T(var12_8);
                                            }
                                            try {
                                                try {
                                                    EnumHolder137 = var16_11;
                                                    if (var1Fixall > 0L) {
                                                        if (EnumHolder137 == null) break block30;
                                                        if (!ShaderManager) break block31;
                                                    }
                                                    ** GOTO lbl56
                                                }
                                                catch (NumberFormatException ReflectionUtil157) {
                                                    throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)5280083315693770962L, (long)var1Fixall);
                                                }
                                                RenderUtil08 = Items.CARROT;
                                                Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)AutoLand.b("q", (int)15116, (long)(6926749838181969061L ^ var1Fixall)));
                                                var17_10.add(RenderUtil08);
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)5280083315693770962L, (long)var1Fixall);
                                            }
                                        }
                                        ShaderManager = this.p(var3_2);
                                    }
                                    try {
                                        try {
                                            EnumHolder137 = var16_11;
lbl56:
                                            // WatermarkWidget sources

                                            if (var1Fixall >= 0L) {
                                                if (EnumHolder137 == null) break block32;
                                                if (!ShaderManager) break block33;
                                            }
                                            ** GOTO lbl76
                                        }
                                        catch (NumberFormatException v10) {
                                            throw ReflectionInterop.a("A", (Object)v10, (long)5280083315693770962L, (long)var1Fixall);
                                        }
                                        v11 = Items.POTATO;
                                        Intrinsics.checkNotNullExpressionValue(v11, (String)AutoLand.b("q", (int)1991, (long)(4318600714049359984L ^ var1Fixall)));
                                        var17_10.add(v11);
                                    }
                                    catch (NumberFormatException v12) {
                                        throw ReflectionInterop.a("A", (Object)v12, (long)5280083315693770962L, (long)var1Fixall);
                                    }
                                }
                                ShaderManager = this.i(var14_9);
                            }
                            try {
                                try {
                                    EnumHolder137 = var16_11;
lbl76:
                                    // WatermarkWidget sources

                                    if (var1Fixall > 0L) {
                                        if (EnumHolder137 == null) break block34;
                                        if (!ShaderManager) break block35;
                                    }
                                    ** GOTO lbl96
                                }
                                catch (NumberFormatException v13) {
                                    throw ReflectionInterop.a("A", (Object)v13, (long)5280083315693770962L, (long)var1Fixall);
                                }
                                v14 = Items.PUMPKIN_SEEDS;
                                Intrinsics.checkNotNullExpressionValue(v14, (String)AutoLand.b("q", (int)12845, (long)(4900433518746117533L ^ var1Fixall)));
                                var17_10.add(v14);
                            }
                            catch (NumberFormatException v15) {
                                throw ReflectionInterop.a("A", (Object)v15, (long)5280083315693770962L, (long)var1Fixall);
                            }
                        }
                        ShaderManager = this.u(var5_3);
                    }
                    try {
                        try {
                            EnumHolder137 = var16_11;
lbl96:
                            // WatermarkWidget sources

                            if (var1Fixall > 0L) {
                                if (EnumHolder137 == null) break block36;
                                if (!ShaderManager) break block37;
                            }
                            ** GOTO lbl116
                        }
                        catch (NumberFormatException v16) {
                            throw ReflectionInterop.a("A", (Object)v16, (long)5280083315693770962L, (long)var1Fixall);
                        }
                        v17 = Items.MELON_SEEDS;
                        Intrinsics.checkNotNullExpressionValue(v17, (String)AutoLand.b("q", (int)3305, (long)(4315841589600918346L ^ var1Fixall)));
                        var17_10.add(v17);
                    }
                    catch (NumberFormatException v18) {
                        throw ReflectionInterop.a("A", (Object)v18, (long)5280083315693770962L, (long)var1Fixall);
                    }
                }
                ShaderManager = this.c((short)var7_4, var8_5, var9_6);
            }
            try {
                try {
                    EnumHolder137 = var16_11;
lbl116:
                    // WatermarkWidget sources

                    if (EnumHolder137 == null || !ShaderManager) break block38;
                }
                catch (NumberFormatException v19) {
                    throw ReflectionInterop.a("A", (Object)v19, (long)5280083315693770962L, (long)var1Fixall);
                }
                v20 = Items.BEETROOT_SEEDS;
                Intrinsics.checkNotNullExpressionValue(v20, (String)AutoLand.b("q", (int)19014, (long)(3439215746509102566L ^ var1Fixall)));
                ShaderManager = var17_10.add(v20);
            }
            catch (NumberFormatException v21) {
                throw ReflectionInterop.a("A", (Object)v21, (long)5280083315693770962L, (long)var1Fixall);
            }
        }
        return var17_10;
    }

    private static final boolean p(List list, ItemStack itemStack) {
        long l10 = c ^ 0x587AF354592AL;
        long cfr_ignored_0 = 0x54AE8176DAE915EAL ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return list.contains(itemStack.getItem());
    }

    private static final Unit A(BlockHitResult blockHitResult) {
        long l10;
        long l11 = l10 = c ^ 0x5F41B30C1E24L;
        long l12 = l11 ^ 0x59AA870ABFE2L;
        long l13 = l11 ^ 0x371E63A2D242L;
        Mc.r(l12).interactBlock(Mc.f(l13), Hand.MAIN_HAND, blockHitResult);
        Mc.f(l13).swingHand(Hand.MAIN_HAND);
        return Unit.INSTANCE;
    }

    private static final Unit U(SearchInvResult s12, BlockHitResult blockHitResult) {
        long l10;
        long l11 = l10 = c ^ 0x4CB6E81A2C2DL;
        long l12 = l11 ^ 0x750EE0245C82L;
        long l13 = l11 ^ 0x69F263AB0A19L;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 56);
        int n12 = (int)(l13 << 40 >>> 40);
        ItemUtil.I.X(s12.I(), n10, (byte)n11, n12, I.A(l12), () -> AutoLand.A(blockHitResult));
        return Unit.INSTANCE;
    }

    private static final boolean i(ItemStack itemStack) {
        long l10 = c ^ 0x7FC851B15990L;
        long cfr_ignored_0 = 0x6B30F75B97285D6BL ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return Intrinsics.areEqual(itemStack.getItem(), Items.NETHER_WART);
    }

    private static final Unit y(BlockHitResult blockHitResult) {
        long l10;
        long l11 = l10 = c ^ 0x3CB00261FE0L;
        long l12 = l11 ^ 0x5203420BE26L;
        long l13 = l11 ^ 0x6B94D088D386L;
        Mc.r(l12).interactBlock(Mc.f(l13), Hand.MAIN_HAND, blockHitResult);
        Mc.f(l13).swingHand(Hand.MAIN_HAND);
        return Unit.INSTANCE;
    }

    private static final Unit O(SearchInvResult s12, BlockHitResult blockHitResult) {
        long l10;
        long l11 = l10 = c ^ 0x1FF1144F992BL;
        long l12 = l11 ^ 0x26491C71E984L;
        long l13 = l11 ^ 0x3AB59FFEBF1FL;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 56);
        int n12 = (int)(l13 << 40 >>> 40);
        ItemUtil.I.X(s12.I(), n10, (byte)n11, n12, I.A(l12), () -> AutoLand.y(blockHitResult));
        return Unit.INSTANCE;
    }

    private static final boolean R(ItemStack itemStack) {
        long l10 = c ^ 0x397D262933B5L;
        long cfr_ignored_0 = 0x54AEE0710F947F75L ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return Intrinsics.areEqual(itemStack.getItem(), Items.SUGAR_CANE);
    }

    private static final Unit d(BlockHitResult blockHitResult) {
        long l10;
        long l11 = l10 = c ^ 0x263AFAA8B2BDL;
        long l12 = l11 ^ 0x20D1CEAE137BL;
        long l13 = l11 ^ 0x4E652A067EDBL;
        Mc.r(l12).interactBlock(Mc.f(l13), Hand.MAIN_HAND, blockHitResult);
        Mc.f(l13).swingHand(Hand.MAIN_HAND);
        return Unit.INSTANCE;
    }

    private static final Unit R(SearchInvResult s12, BlockHitResult blockHitResult) {
        long l10;
        long l11 = l10 = c ^ 0x4D819A2F7CA2L;
        long l12 = l11 ^ 0x743992110C0DL;
        long l13 = l11 ^ 0x68C5119E5A96L;
        int n10 = (int)(l13 >>> 32);
        int n11 = (int)(l13 << 32 >>> 56);
        int n12 = (int)(l13 << 40 >>> 40);
        ItemUtil.I.X(s12.I(), n10, (byte)n11, n12, I.A(l12), () -> AutoLand.d(blockHitResult));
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
                        AutoLand.c = KeyCombiner.a(-1783720318549369514L, 8546445476211085042L, MethodHandles.lookup().lookupClass()).a(226349165954870L);
                        EnumHolder135 = var20 = AutoLand.c ^ 54767371679867L;
                        var22Fixall = EnumHolder135 ^ 71266194626673L;
                        Proxy = EnumHolder135 ^ 94463346840090L;
                        var24_2 = (int)(Proxy >>> 48);
                        var25_3 = (int)(Proxy << 16 >>> 32);
                        var26_4 = (int)(Proxy << 48 >>> 48);
                        var27_5 = EnumHolder135 ^ 127504453356914L;
                        var29_6 = EnumHolder135 ^ 94123821584708L;
                        ShaderManager = EnumHolder135 ^ 135045058119539L;
                        var31_7 = (int)(ShaderManager >>> 48);
                        var32_8 = (int)(ShaderManager << 16 >>> 32);
                        var33_9 = (int)(ShaderManager << 48 >>> 48);
                        var34_10 = EnumHolder135 ^ 138679817274122L;
                        var36_11 = EnumHolder135 ^ 113971537680055L;
                        AutoLand.i = new HashMap<K, V>(13);
                        var11_12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Internal36 = SecretKeyFactory.getInstance("DES");
                        ReflectionUtil156 = new byte[8];
                        EnumHolder136 = ReflectionUtil156;
                        ReflectionUtil156[0] = (byte)(var20 >>> 56);
                        for (var12_13 = 1; var12_13 < 8; ++var12_13) {
                            EnumHolder136 = EnumHolder136;
                            EnumHolder136[var12_13] = (byte)(var20 << var12_13 * 8 >>> 56);
                        }
                        var11_12.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                        var18_14 = new String[46];
                        var16_15 = 0;
                        var15_16 = "\u00d1\u0098;\t\u0003\u0094\u00f1{\u00de\u00bd\u0002\u00e2\u00fe\u008d\u00fc\u00f1\u0010A_M\u00f2\n\u008f5 \u00fb\u0004\u00c3,\u00b8\n\u00f7\u00ad\u0010X\u00ff\u00e3`\u008f\u00deZ\u00c7\u00d9\u009a\u0019\u00c6=\u0013K\u0082\u0010k\u00b0\u00d5_\u00b7L\u00e1\u0099\u00b4\u00e7|\u0080\u00ae\u009ex, \u0090p\u0018\u00bbA-\u000e\u00c4\\\u00b9\u00a6x\u000e\u00d3\u00a9\u00d4U\\I\u008f\u00f9,\u00d3\u00edg;\u009b !\u009eR\u000e\u00100E&\u00e1\u00fa1\u001cBv\u00d2\u00c1\u00b4\u00a0\u00da\u00da\u00c5\u0010P\u009b\u00f1b\u00fe1\u0015<D\u0012z\u00db*\u00eb\u0015F\u0010(\u009e\u00fa\u00bb(\u008d^\u0084~\u00c42~\u001d/j\u0082\u0010=\u0081#:\u00e3\u0001\u00bf\u0082\u0091\u00b1v\u00db\u001b]\u0005D\u0018\u0012\u00a4\u00f9x#$[\u00aeY\u00ce\u00b3t\u0017\u0003\u008b\u00ff>\u0088\u000eW\u008co\u00ff\u00b6\u0018'tGAN\\\u00ec\u0012\fh \u0019\u00fc\u00fa\u00a3\u00820\u00f0\u0001\u0004%\u00cfVt\u0010s9wB\u00d7U\u00c6\u00ab\u00db@\u008f\u00c1x`\u00c6\n \u00ceq\u0080^\u00042\u00fasG:\u00b5!\u0080$\u00e7\u009d\u008a\u00f6\u00a07\u00ab\u00c8\u00a2Eh\u0012\u00e7\u009d\u0018\u00a6>\u0094 \u00d2s\u00a3 ]\n]\u00c6P\u007fJ\u009b\u00ddikG\u0013\u000e\u00eb0\u00d8\u00eeQ\u0084\r\u00d6\u001d9\u001f\u00c5\u00a4\u00b1 5\u00a0\u00e6\u000e\u0082['P\u0085\u00fbz\u00a5\u0081\u00bf\u0018\u00a5\u001f0r\u001d\n\u00a8m\u0002\u009b\u00f0\u00e5\u0095\u00c0\u0017\u0006\u00ad\u0018\u00fd-\u00bd\u00c1\u00ea\u00ad\u00d080\u00efs\u00ee\u00fc\u007f\u0007\u00870\u001d\u00b7\u00f1>\u0091\u00ed\u00c1\u0010\u00ad\u00f1\u00a1\u0085\u0004\u0011\u00df\u0098!\u00daB0\u00d2\u00d5\u00be(\u0010R;\u00aa\u0092I6\u00d0r,`f\u00aae\u00c4U\r(\u00a2|\u00a0\u00dc\u0017\r~\u008ct\u00bf~?\u00c3\u001d.\u0083\u0012pz\u00e51\u0094j\u00eb\u001cLi\u00ediuT\u00d9\u0097\u009c\u00b7U\u00fe\u0091\u0089\u001e\u0010\u008eo\u0010\u00ad\u00f9=\u00ba\u00fdF)/\u00db\u0081\u00dba\u00c9 \u0011+]k\u0019\u00ba\u00fb\u0082\u00e0z\u0017\u00c2\u00ac\u000b\u0089W\u00d0.!}\u00f4\u0084\rU\u00a0\u0097\b\u00e5\\TP\u00b00\u00ce;R\u00cd_L\u008a\u00bf8\u00d9<~6)\u00ff\u00a1\u0001\u00b1_n!5\u00c8\"l\t \u00bf%\u00cf\u0017\u00b9E\u00cf\u0003\u001e\u00bf\u00d2\u000b\u0000$\u0085\u0086\u00bf\u001cN\u0094\u00b9\u0018]\u009f\u000b<\u00f0\u00f2!@\u0099\u00c0\u008em\u0091_b\u00b3\u000b\u008a\u00a3\u00b1\u00ca/r\u0092\u0018\u0086\u00f5\u00ed?@\u009d\u0005V\u008c&\u00f6\u00cajf\u00e3aa1\u00e0M2]z\u00bf \u0086 \u00fc\u0011\u00c6\u00de?\u00af\u0085\u00cai\u00bb>7\u0089j\u00f3\u00d5\u00a5j{\u00daY\"\u001b\u0012\u00a0|\u00ec(\u00e1\u0019\u00185\u00b8\u00e5\u00b0\u0098\u00d2\u00dc\ngNV8>`\u009c\u00ea\u00b6\u00f6\u0089D\u00f8n\u00008 K1\u00c7>\u00f0\u00c2\u0006\u00b0a\u00d3\u008c>^\u0087\u00ab\u0083ZHi\u008a\u00b5t\u00e7\u00c1\u0082\u00e8$g\u001d\u00c7\u00a9\u008c\u0010\u007f\u00f1\ru\u00b4k\u00d8\u00cd\u0090{**4\u00b5\u00fci\u0018\u00bf\u00f9\u00dal\u00be\u0087\u00b9\u00f0\u0000\u008eKE\u00f3\u00e8\u00e8\u0018V-\u00cf\u0001\u00beP\u00e2\u000f\u0010\u0002\r\u00ec\u00e4j \u00c7\u0004\b\u00924\u00b2\u00b1+\u00bb\u00f2 \u0094\ro\u00d8O\u0099\u00d8\u00d3\u0098x\u00f0\u0001\u00ef0\u00d8\u0088\u00f7\u0090\u00d6\u00d7\u00d4\u00dbp\u00e7D\u00ee\u00ed76>\u0081\u00d9 \u00d5\u00b5\u0081\u001d-)u7\u00fd\u00dc\u00ca\u00145\u00f1\u00a3\u00e9\u00eb\u00a0sY\u00ef\u00cb-\u00e2\u000bL\u00b0\u0002g\u00f4\n\u00eb0=\f\u00bf\u00b7\u00ec\u008f\u0005\u00fe\u00c4n\u00e9\u00e7\u0003\u00c0\f_\u00db,\u0087\u00e7+\n\u00b9=),\u0096\u00d5\u008f\u001at\r\u00be\u00fde\u00b8\u009f\u00fa~\u0083k\u00d4\u00ab\u00bc\u00b5Q\u00aa| \u00f4\u00c0y\u00c5[\u00df\u008aX\u00e1\u0002\u0098\u0014\u00a6\u009eD\u00d5\u001f\u00e5\u0094\u0099-y(H\u0091\u00d8\u00a4\u00d6M|\u00a2 \u0018k?d\u00ed\u001bc]D\u00f3\u00c2f\u0019\u00dbD\u00b3\u0093 \fw\u00f1\u0084b\u00e7\\ \u009d\u00ef_<\u00ad\u00f8sh\u00b3\u0096,\u00b3<\u00fc\u001e\u00da\u009d_\u00e7\u00aa\u00af\u0012\u0005\u00d0\u00f3\u00cd\u0012\u00d6`c\u00b5\u0007\u0010\u0015\u00f3\u00ea\u00faS\u00bdO\u00a0\u00acVb\u00d9t\\n\u0088\u0018\u0087\n\u0090\u001d\u00c5\u00ddAD\u0090D \u00f7\u00d5M1\b\u00afx\u00c8,\u0090\u00a6A\u00a8 \u0092L\u0015W\u00bb\u0099\u00b3\u00a9*[\u00c8\u0013D'\u00cf1y\u0097\u00fdTm\u00c7\u001f\u009f\u00a5\u00d4\u0002\u0014o\u00c4z\u001c\u0010\u00c9\u00e6G\u00fa\u00b0\u001bf\u00fe\u00e1f\u0097\u00ce\u0098C\u0099\u00f3(`e\u001f\u00a3\u00af~\u001f\u0016\u00c4\u0096\u009c\u00daK\u00e4\u00de\u00cd\u008d\u00c1\u001e\u0002\u00b3\u0091\u00d8s\u00b7\u0091\u00d0\u0015:\u00fd!\u0012\u00d1\u00c3\u0091\u00e8e\u00e5\u00ffm\u0010\u00b1\u00bau\u00ad\u00a4~\u00abhk\u0082\u00f3\u00e2[;\u00f8,\u0010Y\u0084^0\u00afe\u00c9\u00d4\u0011a\u00eb\u0089;K\u00b9}(\u00e4d=\u00fb\u0012\u00f2\u0096\u009a/d\u0005\u0000\u00fa\u0003X\u00b3\u00b3\u00b0O#\u008b\u00ef\u00e8\f\u008da\u00f7\u000f\u00e8N9\u0096~\u009eFc\u009a}\u0096\b";
                        var17_17 = "\u00d1\u0098;\t\u0003\u0094\u00f1{\u00de\u00bd\u0002\u00e2\u00fe\u008d\u00fc\u00f1\u0010A_M\u00f2\n\u008f5 \u00fb\u0004\u00c3,\u00b8\n\u00f7\u00ad\u0010X\u00ff\u00e3`\u008f\u00deZ\u00c7\u00d9\u009a\u0019\u00c6=\u0013K\u0082\u0010k\u00b0\u00d5_\u00b7L\u00e1\u0099\u00b4\u00e7|\u0080\u00ae\u009ex, \u0090p\u0018\u00bbA-\u000e\u00c4\\\u00b9\u00a6x\u000e\u00d3\u00a9\u00d4U\\I\u008f\u00f9,\u00d3\u00edg;\u009b !\u009eR\u000e\u00100E&\u00e1\u00fa1\u001cBv\u00d2\u00c1\u00b4\u00a0\u00da\u00da\u00c5\u0010P\u009b\u00f1b\u00fe1\u0015<D\u0012z\u00db*\u00eb\u0015F\u0010(\u009e\u00fa\u00bb(\u008d^\u0084~\u00c42~\u001d/j\u0082\u0010=\u0081#:\u00e3\u0001\u00bf\u0082\u0091\u00b1v\u00db\u001b]\u0005D\u0018\u0012\u00a4\u00f9x#$[\u00aeY\u00ce\u00b3t\u0017\u0003\u008b\u00ff>\u0088\u000eW\u008co\u00ff\u00b6\u0018'tGAN\\\u00ec\u0012\fh \u0019\u00fc\u00fa\u00a3\u00820\u00f0\u0001\u0004%\u00cfVt\u0010s9wB\u00d7U\u00c6\u00ab\u00db@\u008f\u00c1x`\u00c6\n \u00ceq\u0080^\u00042\u00fasG:\u00b5!\u0080$\u00e7\u009d\u008a\u00f6\u00a07\u00ab\u00c8\u00a2Eh\u0012\u00e7\u009d\u0018\u00a6>\u0094 \u00d2s\u00a3 ]\n]\u00c6P\u007fJ\u009b\u00ddikG\u0013\u000e\u00eb0\u00d8\u00eeQ\u0084\r\u00d6\u001d9\u001f\u00c5\u00a4\u00b1 5\u00a0\u00e6\u000e\u0082['P\u0085\u00fbz\u00a5\u0081\u00bf\u0018\u00a5\u001f0r\u001d\n\u00a8m\u0002\u009b\u00f0\u00e5\u0095\u00c0\u0017\u0006\u00ad\u0018\u00fd-\u00bd\u00c1\u00ea\u00ad\u00d080\u00efs\u00ee\u00fc\u007f\u0007\u00870\u001d\u00b7\u00f1>\u0091\u00ed\u00c1\u0010\u00ad\u00f1\u00a1\u0085\u0004\u0011\u00df\u0098!\u00daB0\u00d2\u00d5\u00be(\u0010R;\u00aa\u0092I6\u00d0r,`f\u00aae\u00c4U\r(\u00a2|\u00a0\u00dc\u0017\r~\u008ct\u00bf~?\u00c3\u001d.\u0083\u0012pz\u00e51\u0094j\u00eb\u001cLi\u00ediuT\u00d9\u0097\u009c\u00b7U\u00fe\u0091\u0089\u001e\u0010\u008eo\u0010\u00ad\u00f9=\u00ba\u00fdF)/\u00db\u0081\u00dba\u00c9 \u0011+]k\u0019\u00ba\u00fb\u0082\u00e0z\u0017\u00c2\u00ac\u000b\u0089W\u00d0.!}\u00f4\u0084\rU\u00a0\u0097\b\u00e5\\TP\u00b00\u00ce;R\u00cd_L\u008a\u00bf8\u00d9<~6)\u00ff\u00a1\u0001\u00b1_n!5\u00c8\"l\t \u00bf%\u00cf\u0017\u00b9E\u00cf\u0003\u001e\u00bf\u00d2\u000b\u0000$\u0085\u0086\u00bf\u001cN\u0094\u00b9\u0018]\u009f\u000b<\u00f0\u00f2!@\u0099\u00c0\u008em\u0091_b\u00b3\u000b\u008a\u00a3\u00b1\u00ca/r\u0092\u0018\u0086\u00f5\u00ed?@\u009d\u0005V\u008c&\u00f6\u00cajf\u00e3aa1\u00e0M2]z\u00bf \u0086 \u00fc\u0011\u00c6\u00de?\u00af\u0085\u00cai\u00bb>7\u0089j\u00f3\u00d5\u00a5j{\u00daY\"\u001b\u0012\u00a0|\u00ec(\u00e1\u0019\u00185\u00b8\u00e5\u00b0\u0098\u00d2\u00dc\ngNV8>`\u009c\u00ea\u00b6\u00f6\u0089D\u00f8n\u00008 K1\u00c7>\u00f0\u00c2\u0006\u00b0a\u00d3\u008c>^\u0087\u00ab\u0083ZHi\u008a\u00b5t\u00e7\u00c1\u0082\u00e8$g\u001d\u00c7\u00a9\u008c\u0010\u007f\u00f1\ru\u00b4k\u00d8\u00cd\u0090{**4\u00b5\u00fci\u0018\u00bf\u00f9\u00dal\u00be\u0087\u00b9\u00f0\u0000\u008eKE\u00f3\u00e8\u00e8\u0018V-\u00cf\u0001\u00beP\u00e2\u000f\u0010\u0002\r\u00ec\u00e4j \u00c7\u0004\b\u00924\u00b2\u00b1+\u00bb\u00f2 \u0094\ro\u00d8O\u0099\u00d8\u00d3\u0098x\u00f0\u0001\u00ef0\u00d8\u0088\u00f7\u0090\u00d6\u00d7\u00d4\u00dbp\u00e7D\u00ee\u00ed76>\u0081\u00d9 \u00d5\u00b5\u0081\u001d-)u7\u00fd\u00dc\u00ca\u00145\u00f1\u00a3\u00e9\u00eb\u00a0sY\u00ef\u00cb-\u00e2\u000bL\u00b0\u0002g\u00f4\n\u00eb0=\f\u00bf\u00b7\u00ec\u008f\u0005\u00fe\u00c4n\u00e9\u00e7\u0003\u00c0\f_\u00db,\u0087\u00e7+\n\u00b9=),\u0096\u00d5\u008f\u001at\r\u00be\u00fde\u00b8\u009f\u00fa~\u0083k\u00d4\u00ab\u00bc\u00b5Q\u00aa| \u00f4\u00c0y\u00c5[\u00df\u008aX\u00e1\u0002\u0098\u0014\u00a6\u009eD\u00d5\u001f\u00e5\u0094\u0099-y(H\u0091\u00d8\u00a4\u00d6M|\u00a2 \u0018k?d\u00ed\u001bc]D\u00f3\u00c2f\u0019\u00dbD\u00b3\u0093 \fw\u00f1\u0084b\u00e7\\ \u009d\u00ef_<\u00ad\u00f8sh\u00b3\u0096,\u00b3<\u00fc\u001e\u00da\u009d_\u00e7\u00aa\u00af\u0012\u0005\u00d0\u00f3\u00cd\u0012\u00d6`c\u00b5\u0007\u0010\u0015\u00f3\u00ea\u00faS\u00bdO\u00a0\u00acVb\u00d9t\\n\u0088\u0018\u0087\n\u0090\u001d\u00c5\u00ddAD\u0090D \u00f7\u00d5M1\b\u00afx\u00c8,\u0090\u00a6A\u00a8 \u0092L\u0015W\u00bb\u0099\u00b3\u00a9*[\u00c8\u0013D'\u00cf1y\u0097\u00fdTm\u00c7\u001f\u009f\u00a5\u00d4\u0002\u0014o\u00c4z\u001c\u0010\u00c9\u00e6G\u00fa\u00b0\u001bf\u00fe\u00e1f\u0097\u00ce\u0098C\u0099\u00f3(`e\u001f\u00a3\u00af~\u001f\u0016\u00c4\u0096\u009c\u00daK\u00e4\u00de\u00cd\u008d\u00c1\u001e\u0002\u00b3\u0091\u00d8s\u00b7\u0091\u00d0\u0015:\u00fd!\u0012\u00d1\u00c3\u0091\u00e8e\u00e5\u00ffm\u0010\u00b1\u00bau\u00ad\u00a4~\u00abhk\u0082\u00f3\u00e2[;\u00f8,\u0010Y\u0084^0\u00afe\u00c9\u00d4\u0011a\u00eb\u0089;K\u00b9}(\u00e4d=\u00fb\u0012\u00f2\u0096\u009a/d\u0005\u0000\u00fa\u0003X\u00b3\u00b3\u00b0O#\u008b\u00ef\u00e8\f\u008da\u00f7\u000f\u00e8N9\u0096~\u009eFc\u009a}\u0096\b".length();
                        var14_18 = 16;
                        var13_19 = -1;
lbl36:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var13_19;
                            ReflectionUtil157 = var15_16.substring(EnumHolder137, EnumHolder137 + var14_18);
                            RenderUtil08 = -1;
                            break block18;
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var18_14[var16_15++] = AutoLand.b(var19_20).intern();
                            if ((var13_19 += var14_18) < var17_17) {
                                var14_18 = var15_16.charAt(var13_19);
                                ** continue;
                            }
                            var15_16 = "\u00cb\u00d8\u00ed\u00e4\u00ea\u00f3|9\u00f5}D>\u00b0?\u0098\u00fd\u00d2\u0099T\u00d1\u0012\u0093\u00cb\u00d6\b\u00c0\u00e2aI`\u00e2\u00ba y\u00d30\u00a39D\u00a1\u0017\u00e91\u00de\u0097\u0011\u00ce\u00b0\u00e5\u00f6\u0018\u0099\u0000\u00ed\u00ac\u0011\u0012\u0080\b\u0082-\u009eH\u009a\u001c";
                            var17_17 = "\u00cb\u00d8\u00ed\u00e4\u00ea\u00f3|9\u00f5}D>\u00b0?\u0098\u00fd\u00d2\u0099T\u00d1\u0012\u0093\u00cb\u00d6\b\u00c0\u00e2aI`\u00e2\u00ba y\u00d30\u00a39D\u00a1\u0017\u00e91\u00de\u0097\u0011\u00ce\u00b0\u00e5\u00f6\u0018\u0099\u0000\u00ed\u00ac\u0011\u0012\u0080\b\u0082-\u009eH\u009a\u001c".length();
                            var14_18 = 32;
                            var13_19 = -1;
lbl50:
                            // WatermarkWidget sources

                            while (true) {
                                ItemUtil10 = ++var13_19;
                                ReflectionUtil157 = var15_16.substring(ItemUtil10, ItemUtil10 + var14_18);
                                RenderUtil08 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl55:
                        // 1 sources

                        while (true) {
                            var18_14[var16_15++] = AutoLand.b(var19_20).intern();
                            if ((var13_19 += var14_18) < var17_17) {
                                var14_18 = var15_16.charAt(var13_19);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_20 = var11_12.doFinal(ReflectionUtil157.getBytes("ISO-8859-1"));
                    switch (RenderUtil08) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl67:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoLand.e = var18_14;
                AutoLand.f = new String[46];
                AutoLand.q = new HashMap<K, V>(13);
                var0_21 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var20 >>> 56);
                for (var1_22 = 1; var1_22 < 8; ++var1_22) {
                    v12 = v12;
                    v12[var1_22] = (byte)(var20 << var1_22 * 8 >>> 56);
                }
                var0_21.init(WatermarkWidget, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_23 = new long[13];
                var3_24 = 0;
                var4_25 = "\u0003\u0088t(\u0095\u00f7\u00f1\u00fe\u00c2\u0082`\u00c9\u008b{\u00aa\u00af\u00a7F\u00b3i5\u00dcVg>\u00df\u007f{8\u00b6n\u00a3\u00c6\u00afVi\u00a98\\f\u00b8\u0018=g\u00a5\u00e8\u00ef_\u0011\u00f1Q\u00ee\r\u00c8\u009b\u00da\u00b4}\f\u00faw\u00fd\u00e9\u0098\n\u00ed\u00de\u00ebw\u007f~i\u00da\u001e\u00f2\u0099\u0083>\u00ed\u0000t\u00bd\u0015\u007fr\tP\b";
                var5_26 = "\u0003\u0088t(\u0095\u00f7\u00f1\u00fe\u00c2\u0082`\u00c9\u008b{\u00aa\u00af\u00a7F\u00b3i5\u00dcVg>\u00df\u007f{8\u00b6n\u00a3\u00c6\u00afVi\u00a98\\f\u00b8\u0018=g\u00a5\u00e8\u00ef_\u0011\u00f1Q\u00ee\r\u00c8\u009b\u00da\u00b4}\f\u00faw\u00fd\u00e9\u0098\n\u00ed\u00de\u00ebw\u007f~i\u00da\u001e\u00f2\u0099\u0083>\u00ed\u0000t\u00bd\u0015\u007fr\tP\b".length();
                var2_27 = 0;
                while (true) {
                    var7_28 = var4_25.substring(var2_27, var2_27 += 8).getBytes("ISO-8859-1");
                    v13 = var6_23;
                    v14 = var3_24++;
                    v15 = ((long)var7_28[0] & 255L) << 56 | ((long)var7_28[1] & 255L) << 48 | ((long)var7_28[WatermarkWidget] & 255L) << 40 | ((long)var7_28[3] & 255L) << 32 | ((long)var7_28[4] & 255L) << 24 | ((long)var7_28[5] & 255L) << 16 | ((long)var7_28[6] & 255L) << 8 | (long)var7_28[7] & 255L;
                    v16 = -1;
                    break block20;
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_27 < var5_26) ** continue;
                    var4_25 = "\u00a4\u00b0\u00e9\u001f|\u00d3\u0082^\u00e2X\u008bO\u008a@\u00e75";
                    var5_26 = "\u00a4\u00b0\u00e9\u001f|\u00d3\u0082^\u00e2X\u008bO\u008a@\u00e75".length();
                    var2_27 = 0;
                    while (true) {
                        var7_28 = var4_25.substring(var2_27, var2_27 += 8).getBytes("ISO-8859-1");
                        v13 = var6_23;
                        v14 = var3_24++;
                        v15 = ((long)var7_28[0] & 255L) << 56 | ((long)var7_28[1] & 255L) << 48 | ((long)var7_28[WatermarkWidget] & 255L) << 40 | ((long)var7_28[3] & 255L) << 32 | ((long)var7_28[4] & 255L) << 24 | ((long)var7_28[5] & 255L) << 16 | ((long)var7_28[6] & 255L) << 8 | (long)var7_28[7] & 255L;
                        v16 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl107:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_27 < var5_26) ** continue;
                    break block21;
                    break;
                }
            }
            var8_29 = v15;
            var10_30 = var0_21.doFinal(new byte[]{(byte)(var8_29 >>> 56), (byte)(var8_29 >>> 48), (byte)(var8_29 >>> 40), (byte)(var8_29 >>> 32), (byte)(var8_29 >>> 24), (byte)(var8_29 >>> 16), (byte)(var8_29 >>> 8), (byte)var8_29});
            v17 = ((long)var10_30[0] & 255L) << 56 | ((long)var10_30[1] & 255L) << 48 | ((long)var10_30[WatermarkWidget] & 255L) << 40 | ((long)var10_30[3] & 255L) << 32 | ((long)var10_30[4] & 255L) << 24 | ((long)var10_30[5] & 255L) << 16 | ((long)var10_30[6] & 255L) << 8 | (long)var10_30[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl120:
                // 1 sources

                ** continue;
            }
        }
        AutoLand.l = var6_23;
        AutoLand.m = new Integer[13];
        var38_31 = new KProperty[AutoLand.c("o", (int)3880, (long)(9007058756019766008L ^ var20))];
        9222267925195135620L ^ var20;
        6725672053402334222L ^ var20;
        var38_31[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoLand.class, "switchMode", "getSwitchMode()Lsu/catlean/EnumHolder134;", 0));
        1594629913209573086L ^ var20;
        3669746130714628257L ^ var20;
        var38_31[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoLand.class, "delay", "getDelay()I", 0));
        5873169994264163295L ^ var20;
        627199203160291001L ^ var20;
        var38_31[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(AutoLand.class, "group", "getGroup()Lsu/catlean/SettingGroup;", 0));
        4351936168653672711L ^ var20;
        164141230946552506L ^ var20;
        var38_31[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoLand.class, "wheat", "getWheat()Z", 0));
        2353925841010157853L ^ var20;
        var38_31[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoLand.class, "carrot", (String)AutoLand.b("q", (int)24106, (long)(3009562338939155980L ^ var20)), 0));
        5635241863969592919L ^ var20;
        4350075367119309071L ^ var20;
        var38_31[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoLand.class, "potato", "getPotato()Z", 0));
        3691259595451148402L ^ var20;
        609152294688535768L ^ var20;
        var38_31[AutoLand.c("o", (int)7622, (long)(2061395468252139536L ^ var20))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoLand.class, "melon", "getMelon()Z", 0));
        4015036079365692894L ^ var20;
        7338935068456095927L ^ var20;
        var38_31[AutoLand.c("o", (int)8489, (long)(8891830348230061298L ^ var20))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoLand.class, "pumpkin", "getPumpkin()Z", 0));
        1091424667844341180L ^ var20;
        4701159648882773573L ^ var20;
        var38_31[AutoLand.c("o", (int)24274, (long)(6825895472040743691L ^ var20))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoLand.class, "beetRoot", "getBeetRoot()Z", 0));
        7533426864884955929L ^ var20;
        5370812597541971672L ^ var20;
        var38_31[AutoLand.c("o", (int)1485, (long)(3613799387809138714L ^ var20))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoLand.class, "sugarCane", "getSugarCane()Z", 0));
        4663047831150239239L ^ var20;
        var38_31[AutoLand.c("o", (int)14710, (long)(5579529857308751022L ^ var20))] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoLand.class, (String)AutoLand.b("q", (int)21384, (long)(6647881383815953327L ^ var20)), "getNetherWart()Z", 0));
        AutoLand.g = var38_31;
        AutoLand.I = new AutoLand((char)var24_2, var25_3, (short)var26_4);
        8231290696549655994L ^ var20;
        AutoLand.b = SettingFactory.M((ModuleApi)AutoLand.I, "switch", EnumHolder134.SILENT_FULL, null, null, (int)AutoLand.c("o", (int)6747, (long)(6847817284548810639L ^ var20)), null, var29_6);
        2875948799185646951L ^ var20;
        AutoLand.M = SettingFactory.o(AutoLand.I, "delay", 0, new IntRange(0, (int)AutoLand.c("o", (int)14710, (long)(5579529857308751022L ^ var20))), var22Fixall, null, null, (int)AutoLand.c("o", (int)32742, (long)(5754152862323388988L ^ var20)), null);
        6927900582580143341L ^ var20;
        AutoLand.k = SettingFactory.G(AutoLand.I, "selection", EnumHolder108.BOOLS, null, var27_5, 4, null);
        3631720843751534417L ^ var20;
        AutoLand.d = SettingFactory.R(AutoLand.I, "wheat", true, AutoLand.I.J(var34_10), null, (int)AutoLand.c("o", (int)24274, (long)(6825895472040743691L ^ var20)), var36_11, null);
        4738600341313742584L ^ var20;
        AutoLand.R = SettingFactory.R(AutoLand.I, "carrot", true, AutoLand.I.J(var34_10), null, (int)AutoLand.c("o", (int)24274, (long)(6825895472040743691L ^ var20)), var36_11, null);
        3756071700743730447L ^ var20;
        AutoLand.r = SettingFactory.R(AutoLand.I, "potato", true, AutoLand.I.J(var34_10), null, (int)AutoLand.c("o", (int)24274, (long)(6825895472040743691L ^ var20)), var36_11, null);
        167519435639688364L ^ var20;
        AutoLand.z = SettingFactory.R(AutoLand.I, "melon", false, AutoLand.I.J(var34_10), null, (int)AutoLand.c("o", (int)24274, (long)(6825895472040743691L ^ var20)), var36_11, null);
        3244440169157573261L ^ var20;
        AutoLand.u = SettingFactory.R(AutoLand.I, "pumpkin", false, AutoLand.I.J(var34_10), null, (int)AutoLand.c("o", (int)24274, (long)(6825895472040743691L ^ var20)), var36_11, null);
        264568585417652796L ^ var20;
        AutoLand.x = SettingFactory.R(AutoLand.I, "beetroot", false, AutoLand.I.J(var34_10), null, (int)AutoLand.c("o", (int)24274, (long)(6825895472040743691L ^ var20)), var36_11, null);
        2094934065525410396L ^ var20;
        AutoLand.n = SettingFactory.R(AutoLand.I, "sugar-cane", false, AutoLand.I.J(var34_10), null, (int)AutoLand.c("o", (int)24274, (long)(6825895472040743691L ^ var20)), var36_11, null);
        198596369991439382L ^ var20;
        AutoLand.o = SettingFactory.R(AutoLand.I, "nether-wart", false, AutoLand.I.J(var34_10), null, (int)AutoLand.c("o", (int)24274, (long)(6825895472040743691L ^ var20)), var36_11, null);
        AutoLand.X = new ReflectionUtil98((char)var31_7, var32_8, (char)var33_9);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5E1C;
        if (f[n11] == null) {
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
                throw new RuntimeException("su/catlean/AutoLand", exception);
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
            AutoLand.f[n11] = AutoLand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoLand.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoLand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7BC5;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = l[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])q.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoLand", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoLand.m[n11] = n12;
        }
        return m[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoLand.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoLand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoLand.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoLand.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

