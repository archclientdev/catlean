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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.TimingMode;
import su.catlean.LambdaFn09;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder58;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EnumHolder86;
import su.catlean.InteractUtil;
import su.catlean.EnumHolder95;
import su.catlean.CategoryRegistry;
import su.catlean.EnumHolder104;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn25;
import su.catlean.Mc;
import su.catlean.EnumHolder122;
import su.catlean.EnumHolder135;
import su.catlean.EnumHolder143;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AutoWither
extends ModuleBase {
    @NotNull
    public static final AutoWither f;
    static final KProperty[] b;
    @NotNull
    private static final LambdaFn41 B;
    @NotNull
    private static final LambdaFn29 O;
    @NotNull
    private static final LambdaFn29 o;
    @NotNull
    private static final BooleanSetting U;
    @NotNull
    private static final LambdaFn41 t;
    @NotNull
    private static final LambdaFn41 W;
    @NotNull
    private static final LambdaFn41 T;
    @NotNull
    private static final LambdaFn33 i;
    @NotNull
    private static final LambdaFn33 d;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final LambdaFn41 I;
    @NotNull
    private static final List w;
    private static int X;
    @NotNull
    private static ReflectionUtil84 z;
    private static final long c;
    private static final String[] e;
    private static final String[] g;
    private static final Map k;
    private static final long[] l;
    private static final Integer[] m;
    private static final Map n;

    private AutoWither(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x472D419EEC63L;
        long cfr_ignored_0 = 0x5C6A8B2D65F19909L ^ l10;
        super(l11, "auto-wither", CategoryRegistry.m(), null, 4, null);
    }

    private final TimingMode K(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x7980B5673EDCL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (TimingMode)((Object)B.k((short)n11, this, b[0], (short)n12, n13));
    }

    private final void m(long l10, TimingMode ds2) {
        long l11 = (l10 = c ^ l10) ^ 0x55A75F61C51CL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        B.P(this, n10, b[0], (short)n11, (Object)ds2, (short)n12);
    }

    private final int H(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x78E677E0A193L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)O.k((short)n10, this, b[1], (short)n11, n12)).intValue();
    }

    private final void w(int n10, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x27E01C74182EL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        O.P(this, n11, b[1], (short)n12, n10, (short)n13);
    }

    private final int P(int n10, char c10, short s10) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ c;
        long l11 = l10 ^ 0x25482743178L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)o.k((short)n11, this, b[WatermarkWidget], (short)n12, n13)).intValue();
    }

    private final void d(int n10, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x3380F05E4501L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        o.P(this, n11, b[WatermarkWidget], (short)n12, n10, (short)n13);
    }

    private final boolean p(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0xEF3163C904CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)U.k((short)n10, this, b[3], (short)n11, n12);
    }

    private final void h(long l10, boolean bl2) {
        long l11 = (l10 = c ^ l10) ^ 0x3EC6E93C9F3DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        U.P(this, n10, b[3], (short)n11, bl2, (short)n12);
    }

    private final EnumHolder86 W(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x45ADEA9399FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder86)((Object)t.k((short)n10, this, b[4], (short)n11, n12));
    }

    private final void V(long l10, EnumHolder86 m72) {
        long l11 = (l10 = c ^ l10) ^ 0x40802D20CAE6L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        t.P(this, n10, b[4], (short)n11, (Object)m72, (short)n12);
    }

    private final EnumHolder122 G(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x6B5DEC876127L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (EnumHolder122)((Object)W.k((short)n11, this, b[5], (short)n12, n13));
    }

    private final void R(EnumHolder122 st2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x635C756E03FCL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        W.P(this, n10, b[5], (short)n11, (Object)st2, (short)n12);
    }

    private final EnumHolder58 r(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x75500093189FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder58)((Object)T.k((short)n10, this, b[AutoWither.c("a", (int)14458, (long)(0x26203DE7E986750DL ^ l10))], (short)n11, n12));
    }

    private final void u(EnumHolder58 gt2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4B8142FEE9B1L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        T.P(this, n10, b[AutoWither.c("a", (int)29396, (long)(0x1DF55E7D2DCB7E9CL ^ l10))], (short)n11, (Object)gt2, (short)n12);
    }

    private final float b(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0xEEB940D0745L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)i.k((short)n10, this, b[AutoWither.c("a", (int)6768, (long)(0x99A7E671167C8DCL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void U(float f10, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x79A21082126AL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        i.P(this, n10, b[AutoWither.c("a", (int)18512, (long)(0x1C1D2C905FB8BFDEL ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float k(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x28AB74F6B5FAL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)d.k((short)n10, this, b[AutoWither.c("a", (int)1854, (long)(0x4084730D378B672EL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void V(int n10, float f10, byte by2, int n11) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ c;
        long l11 = l10 ^ 0x309CA2815DF3L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        d.P(this, n12, b[AutoWither.c("a", (int)4080, (long)(0x3230A2A88A84B7FCL ^ l10))], (short)n13, Float.valueOf(f10), (short)n14);
    }

    private final boolean Q(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x750FAD28ED8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)v.k((short)n10, this, b[AutoWither.c("a", (int)11656, (long)(0x1EF16158463776B4L ^ l10))], (short)n11, n12);
    }

    private final void S(char c10, char c11, boolean bl2, int n10) {
        long l10 = ((long)c10 << 48 | (long)c11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ c;
        long l11 = l10 ^ 0x4B6463E067B2L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        v.P(this, n11, b[AutoWither.c("a", (int)11656, (long)(0x1EF127044C3C2FC4L ^ l10))], (short)n12, bl2, (short)n13);
    }

    private final EnumHolder95 T(long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x4F41CA2D4177L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder95)((Object)I.k((short)n10, this, b[AutoWither.c("a", (int)9145, (long)(0x102AE56A54393723L ^ l10))], (short)n11, n12));
    }

    private final void W(EnumHolder95 nr2, long l10) {
        long l11 = (l10 = c ^ l10) ^ 0x147F97DAC9EAL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        I.P(this, n10, b[AutoWither.c("a", (int)9145, (long)(0x102AB43C9AF70FA4L ^ l10))], (short)n11, (Object)nr2, (short)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void D(PlayerUpdateEvent var1Fixall) {
        block53: {
            block54: {
                block51: {
                    block52: {
                        block45: {
                            block46: {
                                block50: {
                                    block49: {
                                        block48: {
                                            block47: {
                                                EnumHolder135 = var2_2 = AutoWither.c ^ 138609297960985L;
                                                var4_3 = EnumHolder135 ^ 57201030980439L;
                                                var6_4 = EnumHolder135 ^ 26700986245858L;
                                                var8_5 = EnumHolder135 ^ 43348318706214L;
                                                Proxy = EnumHolder135 ^ 64709121380913L;
                                                var10_6 = (int)(Proxy >>> 48);
                                                var11_7 = (int)(Proxy << 16 >>> 48);
                                                var12_8 = (int)(Proxy << 32 >>> 32);
                                                ShaderManager = EnumHolder135 ^ 43695861015523L;
                                                var13_9 = (int)(ShaderManager >>> 48);
                                                var14_10 = (int)(ShaderManager << 16 >>> 48);
                                                var15_11 = (int)(ShaderManager << 32 >>> 32);
                                                Internal36 = EnumHolder135 ^ 58690286025752L;
                                                var16_12 = (int)(Internal36 >>> 48);
                                                var17_13 = (int)(Internal36 << 16 >>> 32);
                                                var18_14 = (int)(Internal36 << 48 >>> 48);
                                                var19_15 = EnumHolder135 ^ 34935982258972L;
                                                var21_16 = EnumHolder135 ^ 110273892972350L;
                                                ReflectionUtil156 = EnumHolder135 ^ 86538536186812L;
                                                var23_17 = (int)(ReflectionUtil156 >>> 32);
                                                var24_18 = (int)(ReflectionUtil156 << 32 >>> 48);
                                                var25_19 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                var26_20 = EnumHolder135 ^ 63429424601691L;
                                                var28_21 = EnumHolder135 ^ 79966090328923L;
                                                var30_22 = EnumHolder135 ^ 72618313794945L;
                                                EnumHolder136 = EnumHolder135 ^ 38095626028201L;
                                                var32_23 = (int)(EnumHolder136 >>> 32);
                                                var33_24 = (int)(EnumHolder136 << 32 >>> 56);
                                                var34_25 = (int)(EnumHolder136 << 40 >>> 40);
                                                EnumHolder137 = EnumHolder135 ^ 47873184469997L;
                                                var35_26 = (int)(EnumHolder137 >>> 56);
                                                var36_27 = EnumHolder137 << 8 >>> 8;
                                                var38_28 = EnumHolder135 ^ 79973102732156L;
                                                var41_29 = 106;
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                ReflectionUtil157 = Mc.H((short)((short)var10_6), (short)((short)var11_7), (int)var12_8).options.useKey.isPressed();
                                                                                if (var41_29 == 0) break block45;
                                                                                if (ReflectionUtil157 == 0) break block46;
                                                                            }
                                                                            catch (NumberFormatException RenderUtil08) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            8521079371040153017L ^ var2_2;
                                                                            ReflectionUtil157 = (int)AutoWither.JsonUtil55.a(var38_28, 250);
                                                                            if (var41_29 == 0) break block45;
                                                                        }
                                                                        catch (NumberFormatException ItemUtil10) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (ReflectionUtil157 == 0) break block46;
                                                                    }
                                                                    catch (NumberFormatException v10) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    ReflectionUtil157 = (int)Intrinsics.areEqual(Mc.f(var6_4).getMainHandStack().getItem(), Items.SOUL_SAND);
                                                                    if (var41_29 == 0) break block45;
                                                                }
                                                                catch (NumberFormatException v11) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (ReflectionUtil157 == 0) break block46;
                                                            }
                                                            catch (NumberFormatException v12) {
                                                                throw new NumberFormatException();
                                                            }
                                                            AutoWither.w.clear();
                                                            if (var41_29 == 0) break block47;
                                                        }
                                                        catch (NumberFormatException v13) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v14 = Mc.H((short)((short)var10_6), (short)((short)var11_7), (int)var12_8).crosshairTarget;
                                                        if (v14 != null) break block48;
                                                    }
                                                    catch (NumberFormatException v15) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                catch (NumberFormatException v16) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            return;
                                        }
                                        var42_30 = v14;
                                        try {
                                            try {
                                                v17 = var42_30;
                                                if (var41_29 == 0) break block49;
                                                if (v17.getType() == HitResult.Type.BLOCK) {
                                                }
                                                ** GOTO lbl131
                                            }
                                            catch (NumberFormatException v18) {
                                                throw new NumberFormatException();
                                            }
                                            v17 = var42_30;
                                        }
                                        catch (NumberFormatException v19) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        if (v17 instanceof BlockHitResult) break block50;
lbl131:
                                        // WatermarkWidget sources

                                        return;
                                    }
                                    catch (NumberFormatException v20) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v21 = ((BlockHitResult)var42_30).getBlockPos().offset(((BlockHitResult)var42_30).getSide());
                                4381766244016951109L ^ var2_2;
                                Intrinsics.checkNotNullExpressionValue(v21, "relative(...)");
                                var40_33 = v21;
                                this.E((byte)var35_26, var36_27, var40_33);
                            }
                            ReflectionUtil157 = AutoWither.X;
                        }
                        try {
                            if (var41_29 == 0) break block51;
                            if (ReflectionUtil157 <= 0) break block52;
                        }
                        catch (NumberFormatException v22) {
                            throw new NumberFormatException();
                        }
                        var42_31 = AutoWither.X;
                        AutoWither.X = var42_31 + -1;
                        return;
                    }
                    ReflectionUtil157 = (int)AutoWither.w.isEmpty();
                }
                try {
                    if (var41_29 == 0) break block53;
                    if (ReflectionUtil157 == 0) break block54;
                }
                catch (NumberFormatException v23) {
                    throw new NumberFormatException();
                }
                return;
            }
            ReflectionUtil157 = 0;
        }
        var42_32 = ReflectionUtil157;
        var42_32 = this.H(var4_3);
        var43_34 = AutoWither.w.iterator();
        while (var43_34.hasNext()) {
            block55: {
                block56: {
                    var44_35 = (Pair)var43_34.next();
                    try {
                        if (var42_32 <= 0 && var41_29 != 0) break;
                    }
                    catch (NumberFormatException v24) {
                        throw new NumberFormatException();
                    }
                    var46_37 /* !! */  = new Item[1];
                    try {
                        v25 = var46_37 /* !! */ ;
                        v26 = 0;
                        v27 = (Boolean)var44_35.getSecond() != false ? Items.SOUL_SAND : Items.WITHER_SKELETON_SKULL;
                    }
                    catch (NumberFormatException v28) {
                        throw new NumberFormatException();
                    }
                    var47_38 = v27;
                    Intrinsics.checkNotNull(var47_38);
                    v25[v26] = var47_38;
                    var45_36 = ItemUtil.I.b(var46_37 /* !! */ , var8_5).I();
                    try {
                        if (var45_36 == -1 && var41_29 != 0) continue;
                    }
                    catch (NumberFormatException v29) {
                        throw new NumberFormatException();
                    }
                    45177132815204923L ^ var2_2;
                    1271867403127353851L ^ var2_2;
                    var46_37 /* !! */  = InteractUtil.o(InteractUtil.j, (BlockPos)var44_35.getFirst(), var45_36, this.G((char)var13_9, (short)var14_10, var15_11), var32_23, this.W(var28_21), EnumHolder135.ALL, this.b(var30_22), this.k(var21_16), 150, this.r(var26_20), null, false, 1536, (byte)var33_24, var34_25, null);
                    try {
                        if (var41_29 == 0 || var46_37 /* !! */  == null) break block55;
                    }
                    catch (NumberFormatException v30) {
                        throw new NumberFormatException();
                    }
                    var48_39 /* !! */  = var46_37 /* !! */ ;
                    var49_40 = false;
                    try {
                        AutoWither.f.e((BlockPos)var44_35.getFirst(), (LambdaFn25)var48_39 /* !! */ , var19_15);
                        var43_34.remove();
                        v31 = AutoWither.f;
                        if (var41_29 == 0) break block56;
                        if (v31.K((char)var16_12, var17_13, (char)var18_14) == TimingMode.Instant) {
                        }
                        ** GOTO lbl241
                    }
                    catch (NumberFormatException v32) {
                        throw new NumberFormatException();
                    }
                    var42_32 += -1;
                    v31 = AutoWither.f;
                }
                try {
                    block57: {
                        try {
                            AutoWither.X = v31.P(var23_17, (char)var24_18, (short)var25_19);
                            if (var41_29 != 0) break block57;
lbl241:
                            // WatermarkWidget sources

                            if (var41_29 != 0) break;
                        }
                        catch (NumberFormatException v33) {
                            throw new NumberFormatException();
                        }
                    }
                    if (var41_29 != 0) continue;
                }
                catch (NumberFormatException v34) {
                    throw new NumberFormatException();
                }
            }
            if (var41_29 != 0) continue;
        }
    }

    /*
     * Exception decompiling
     */
    private final void E(byte var1Fixall, long var2_2, BlockPos var4_3) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [14[CASE]], but top level block is 6[TRYBLOCK]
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

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void e(BlockPos var1Fixall, LambdaFn25 var2_2, long var3_3) {
        block20: {
            block19: {
                EnumHolder135 = var3_3 = AutoWither.c ^ var3_3;
                var5_4 = EnumHolder135 ^ 66286494993899L;
                var7_5 = EnumHolder135 ^ 17569402037336L;
                var9_6 = EnumHolder135 ^ 99381142008340L;
                var11_7 = EnumHolder135 ^ 74727219619825L;
                var13_8 = EnumHolder135 ^ 86605771816592L;
                var15_9 = EnumHolder135 ^ 119530311899280L;
                Proxy = EnumHolder135 ^ 67235680147445L;
                var17_10 = (int)(Proxy >>> 48);
                var18_11 = (int)(Proxy << 16 >>> 32);
                var19_12 = (int)(Proxy << 48 >>> 48);
                var20_13 = EnumHolder135 ^ 81729562835301L;
                var23_14 = var2_2;
                var22_15 = ReflectionInterop.a("A", (long)5261541151933313552L, (long)var3_3);
                var24_16 = false;
                try {
                    block16: {
                        try {
                            block17: {
                                block18: {
                                    try {
                                        try {
                                            try {
                                                ShaderManager /* !! */  = AutoWither.f;
                                                if (var22_15 == false) ** GOTO lbl67
                                                if (!ShaderManager /* !! */ .p(var20_13)) break block16;
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw new NumberFormatException();
                                            }
                                            if (var3_3 <= 0L) break block17;
                                            if (AutoWither.GuiUtil17.K((char)var17_10, var18_11, (char)var19_12) != TimingMode.Instant) break block18;
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                        InputManager.Z.o(var2_2, var13_8);
                                        EnumHolder136 /* !! */  = var22_15;
                                        if (var3_3 > 0L) {
                                            if (EnumHolder136 /* !! */  != false) break block19;
                                        }
                                        ** GOTO lbl72
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
                                }
                                InputManager.Z.l(var5_4, var2_2);
                            }
                            EnumHolder136 /* !! */  = var22_15;
                            if (var3_3 > 0L) {
                                if (EnumHolder136 /* !! */  != false) break block19;
                            }
                            ** GOTO lbl72
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                    }
                    ShaderManager /* !! */  = var2_2.D().invoke();
                }
                catch (NumberFormatException RenderUtil08) {
                    throw new NumberFormatException();
                }
lbl67:
                // WatermarkWidget sources

                var2_2.L(var9_6, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Lkotlin/Unit;)());
            }
            try {
                if (var3_3 < 0L) break block20;
                EnumHolder136 /* !! */  = (CallSite)AutoWither.f.Q(var11_7);
lbl72:
                // 3 sources

                if (EnumHolder136 /* !! */  != false) {
                    LambdaFn09.A.u(var1Fixall, RenderUtil.E.e(var15_9, ColorPalette.I.O(), 1.0f), RenderUtil.E.e(var15_9, ColorPalette.I.O(), 1.0f), var7_5, EnumHolder104.Fade, EnumHolder143.BOTH);
                }
            }
            catch (NumberFormatException ItemUtil10) {
                throw new NumberFormatException();
            }
        }
    }

    private static final boolean s() {
        boolean bl2;
        long l10 = c ^ 0xB7898BF8940L;
        long l11 = l10 ^ 0x400800EE4541L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        try {
            bl2 = GuiUtil17.K((char)n10, n11, (char)n12) == TimingMode.Instant;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean w() {
        boolean bl2;
        long l10 = c ^ 0x5D17A1FB3233L;
        long l11 = l10 ^ 0x166739AAFE32L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        try {
            bl2 = GuiUtil17.K((char)n10, n11, (char)n12) == TimingMode.Instant;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final Unit J() {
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
                        AutoWither.c = KeyCombiner.a(-5646519663513853277L, 6252347236113844930L, MethodHandles.lookup().lookupClass()).a(69317829261047L);
                        EnumHolder135 = var20 = AutoWither.c ^ 36576902445969L;
                        var22Fixall = EnumHolder135 ^ 53561745935502L;
                        var24_2 = EnumHolder135 ^ 103749957682438L;
                        var26_3 = EnumHolder135 ^ 82558794320947L;
                        var28_4 = EnumHolder135 ^ 49646183659479L;
                        var30_5 = EnumHolder135 ^ 133198988970944L;
                        AutoWither.k = new HashMap<K, V>(13);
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
                        var18_8 = new String[35];
                        var16_9 = 0;
                        var15_10 = "\u00ae\u0013\u0004\u00d6\u00b8b\u00caJ\u00d56me\u00a8\u00c4\u0019\u00f8\u0010\u00bbf$\u00ac|.e\u00a4\u00ddC\u00ff\u00dc\u0083\u0011\u00b0f(\u00bb\u00a0\u00a2\u00ca\u00e1\u0018\u0097\u00ec?b\u0001\u00c5\u00bc\u0095p\u0006\u00b9+\u0093S%\u00caX\u0001\u00c1\u0098\u00d4\u0005\u0092'\u00f0V\u0016i\u000e\u00d7\u0080\n!\u00aa \u00c2$+\u00e8m#/\u00d9\u00b5\u009d\u00b5dFC\"\u00ef\u00f2\u00c2\u00fa\u00eb\u00d6\u0095O\\\u00c2\u00db1\u0096\u0094j.C\u0010\u00a2E\u00c2\u00fegJ2G@/U\u00c9B\u00a0\u00d6\u0011(4\u00c3\u0099\u00f2\u00ac]\u00acx\b\u00a7O@\u00f5\b;)\u000e\u0087P\u00ea\u00e4\u00b1\u00be\u00ecF\u00ef\u00d4\u0001f\u00fdR\u0081\u00ae\u0014\u0099\u00e1 \u00bfV\u00d8\u0018\u0089P\u00a8\u00c5\u00b7\u00dd\u00c1\u00df\u00f0\u0004}u\u00b6=\u00cf!>\u00c8\u00e8-\u0004\u00bdG\u000b(h\u0089\u00cc\u0004\u00f3\u00f3\u001dt\u0011\u00e2\u0099\u00ed)'\u00f9\u00a1\u00ab\u00cb\u0004V\u009dY\u00e1\u00e6\u00cdnw\u00c7!\u00c40\u000f6t\u0097t\u00ce\u00ff~\u001f8\u00efd\n\u00f1\u00b4\u00c6\u00c3\u00c2\u00c2\u00bd\u008d\n\u00e6\u0018\u00f8\u000b\u001a\t\u00ec\u00c4\u0007\u00e9Na\u00b4\u0012\u008a\u00a2\u00bdnJ\u00fdn\u001ft(\u0002b7\u00cd\u0092\u00c4\u00fcx\u00bfG\u00a1\u0095\u007f\u0014\u001aZ\u009e\u00a4\u00efv '\u00c5L\u00faW\u00c3\u00e8\u0096C\u00ae\u00a3\u00d2IG\u00c0'\u0097\u00db\u00bf\u00a0\u0094b{\u00ce\u00968yb\u00bf\u0094\u00e2\u00ec\u0010\u00e0z\u00ca;\u00c8\u0005\u00d00\u001bKp\u00d4[\u00f3\u00ae,\u0010%I6\u00a0\u00c4\u009fp\u00b1)\u00c6\u00c34\u00ce\f\u00f1\u00d6 \u00f0!\u0084\u008d\b$\u0001\u00ce\u000b\u00c6\u0000L\u000b\u00fc\u0085\u0082\u0082\u001fN\u0080,\u00b9\u00a1\u00ec\u0015\u00aeY\u009f\u00e90\u00b9\u00a6\u0018\u00cf&\u0000N$)U`!\u00dd\u00cb0\u0093\u00c4\u0010\u00f1\u00ee\u0015\u00b2u\u00f4!U\u00cb\u0018J\u00b9C\u00ab\u0013T\u001b\u0019\u00e7\u0081\u00c0L\u00af\u0004\u009f\u001c\u008e\u00d3\u0099\u00b6\u00b4Ryn\u0010\u000b~\u001a\u0013\u008a\u00f8V\u00b6l\u00d3<V>\u00e5\u0016\u00a1 K\"\u0086\u0095\u001b\u0082g\u008a\u00f5w\u00c1\u00fby\u00c5@\u00f9\u00b8\u0081\t\u00e1\u00cc\u00a2\u00c2,\u0098\u008fe:z\u001a\u0091\u00cb(\u00a4[\u001c\u00ba\u008e\u0081\u00880Cu\u00ef\u001a0NG\u00cf\u0000\u00fcr\u00ca\u00b55oZ\u0004\u00c4fwV\u0092\u007f\u00d1u}T\u0006\u00ce\u001dX\u00a40\u0085\u00a7\u00c9\u00c4\u009f'\u00bd^\u00b5\u00be35\OBFSTR\u00da\u0005\u00ff\u00f9\u00f6H\u00fe\"J-\u0005U\u00b6\u00a5\u00b1\u00ab\u0013\u009d6\u00b8\u00e7;/\f\u0014(~S\u0016\r\u00ff<Speed\u0010\u000b\u00a7m\u0002\u00ad}\u00e0}\u00b1d\u00f6\u000e\u00ca\u00e93\u00b9\u0018\u00cc\u00c5\u009a}g\u0091l\u00b2\u001f\u00ed\u00e0D\u00cb\u0090\u00c4\u00b0\u00f8vM\u00c2'\u00f2\u008d\u0012\u0018p\u001cCUL\u00c1\u00acR\u009aQ\u00a5Q\u0004T#0\u00c5\u0005\u00aeCtC\u00d8w\u0018E6\u00df\u0014A\u0007\u0002*\u008f\u00f6\u0016\u00b1\u00a9\u001d\u0015~\u00b5\u00a8\u007f\u00d0\u00c0)\u00fb\u00178\u00ad%\u00ea\u00b9\u0082\u00d5'jT\u00aew\u0011\u0015+dws\u00ca=\u00d5UTsY\u00d3\u00b9-P\u00c8\u000b\t\u00a0\u0011\u00be\u00f2Al\u0005&;\u008c;^\u00f3A:\u00c7p\u0015\u00e2\u0011\u00a8\u0082\u0081\u00bc\u00c28\u00f9F\u008c\u00e6\u009b\u008d\u00cd\u007f\u00ed\u00f7\u0002B\u00ff\u0090\u00d9Uy\u00d0\u0012\u00895Z~\u001b\u0011[l\u000fT\u0018\\\u000e\u00bex\u00e9~\u000f\u00bbq\u009bk\u00d8\u00bc\u00fb\u0091\u000e\u00a7V\u00b7\u0080D\"\u00ac\u00c0g\u0095\u0018\u00b5C\u00aa\u000bRa\u00a9\u008c\u0097\u00e7\u00ef*\u0087\u0089\u0011\u001a;s%\u00d9Y\u00a1\u00e3k\u0010\u00e2\nqd\u001e\rj\u0002\u00fd\u00df\u000f\u0015t1\f\u009f\u0010\u001c\u000b\u00e8(k\u0083\b\u00b1\u00db\u0082{\u00ba\u00d4\u007f\u008dd\u0010\u0086\u00b2\u00e6\u0097\u00c8\u0001\u00faE\u00df\u00b3\u00cc\u008bb\u00a9\u00c59\u0010\u00ee6[\u009f\u00ea\u00b9eH\u00d47\u0006>s(\u0007\u00ae \u0016Q\u00ad\u0097\u00c3F\u0088n\u00e0LP\u00fb\u00dd[\u00b3<\u0010\u0083\u00a0\u00bb\u00f3\u00ce6\u00f73\u00ca\u00dd\u00fc\u00e6\u009e\u00cf>0\u00aa\u00ab\u00c6f\u000eF\r\bd\u00b1Y\u00df\u009e\u0080\u00fdz7\u0081\u007f5r\u0092\u00bc\u00d6^\u00a0\u00050a\u00b3\u000eIu\u001b\u00f7\u00ab\u00cf\u00ab]3wr0\u0091@J\u001b1 \u00c0\u00a9\u00a9^)\u00cd\u008e\u0000Im~\u001ej\u0089?\u00b5U\u00b1=\r\u00b7\u0094gP\u0081E\u0012a2\u00de\u00e6\u00dd";
                        var17_11 = "\u00ae\u0013\u0004\u00d6\u00b8b\u00caJ\u00d56me\u00a8\u00c4\u0019\u00f8\u0010\u00bbf$\u00ac|.e\u00a4\u00ddC\u00ff\u00dc\u0083\u0011\u00b0f(\u00bb\u00a0\u00a2\u00ca\u00e1\u0018\u0097\u00ec?b\u0001\u00c5\u00bc\u0095p\u0006\u00b9+\u0093S%\u00caX\u0001\u00c1\u0098\u00d4\u0005\u0092'\u00f0V\u0016i\u000e\u00d7\u0080\n!\u00aa \u00c2$+\u00e8m#/\u00d9\u00b5\u009d\u00b5dFC\"\u00ef\u00f2\u00c2\u00fa\u00eb\u00d6\u0095O\\\u00c2\u00db1\u0096\u0094j.C\u0010\u00a2E\u00c2\u00fegJ2G@/U\u00c9B\u00a0\u00d6\u0011(4\u00c3\u0099\u00f2\u00ac]\u00acx\b\u00a7O@\u00f5\b;)\u000e\u0087P\u00ea\u00e4\u00b1\u00be\u00ecF\u00ef\u00d4\u0001f\u00fdR\u0081\u00ae\u0014\u0099\u00e1 \u00bfV\u00d8\u0018\u0089P\u00a8\u00c5\u00b7\u00dd\u00c1\u00df\u00f0\u0004}u\u00b6=\u00cf!>\u00c8\u00e8-\u0004\u00bdG\u000b(h\u0089\u00cc\u0004\u00f3\u00f3\u001dt\u0011\u00e2\u0099\u00ed)'\u00f9\u00a1\u00ab\u00cb\u0004V\u009dY\u00e1\u00e6\u00cdnw\u00c7!\u00c40\u000f6t\u0097t\u00ce\u00ff~\u001f8\u00efd\n\u00f1\u00b4\u00c6\u00c3\u00c2\u00c2\u00bd\u008d\n\u00e6\u0018\u00f8\u000b\u001a\t\u00ec\u00c4\u0007\u00e9Na\u00b4\u0012\u008a\u00a2\u00bdnJ\u00fdn\u001ft(\u0002b7\u00cd\u0092\u00c4\u00fcx\u00bfG\u00a1\u0095\u007f\u0014\u001aZ\u009e\u00a4\u00efv '\u00c5L\u00faW\u00c3\u00e8\u0096C\u00ae\u00a3\u00d2IG\u00c0'\u0097\u00db\u00bf\u00a0\u0094b{\u00ce\u00968yb\u00bf\u0094\u00e2\u00ec\u0010\u00e0z\u00ca;\u00c8\u0005\u00d00\u001bKp\u00d4[\u00f3\u00ae,\u0010%I6\u00a0\u00c4\u009fp\u00b1)\u00c6\u00c34\u00ce\f\u00f1\u00d6 \u00f0!\u0084\u008d\b$\u0001\u00ce\u000b\u00c6\u0000L\u000b\u00fc\u0085\u0082\u0082\u001fN\u0080,\u00b9\u00a1\u00ec\u0015\u00aeY\u009f\u00e90\u00b9\u00a6\u0018\u00cf&\u0000N$)U`!\u00dd\u00cb0\u0093\u00c4\u0010\u00f1\u00ee\u0015\u00b2u\u00f4!U\u00cb\u0018J\u00b9C\u00ab\u0013T\u001b\u0019\u00e7\u0081\u00c0L\u00af\u0004\u009f\u001c\u008e\u00d3\u0099\u00b6\u00b4Ryn\u0010\u000b~\u001a\u0013\u008a\u00f8V\u00b6l\u00d3<V>\u00e5\u0016\u00a1 K\"\u0086\u0095\u001b\u0082g\u008a\u00f5w\u00c1\u00fby\u00c5@\u00f9\u00b8\u0081\t\u00e1\u00cc\u00a2\u00c2,\u0098\u008fe:z\u001a\u0091\u00cb(\u00a4[\u001c\u00ba\u008e\u0081\u00880Cu\u00ef\u001a0NG\u00cf\u0000\u00fcr\u00ca\u00b55oZ\u0004\u00c4fwV\u0092\u007f\u00d1u}T\u0006\u00ce\u001dX\u00a40\u0085\u00a7\u00c9\u00c4\u009f'\u00bd^\u00b5\u00be35\OBFSTR\u00da\u0005\u00ff\u00f9\u00f6H\u00fe\"J-\u0005U\u00b6\u00a5\u00b1\u00ab\u0013\u009d6\u00b8\u00e7;/\f\u0014(~S\u0016\r\u00ff<Speed\u0010\u000b\u00a7m\u0002\u00ad}\u00e0}\u00b1d\u00f6\u000e\u00ca\u00e93\u00b9\u0018\u00cc\u00c5\u009a}g\u0091l\u00b2\u001f\u00ed\u00e0D\u00cb\u0090\u00c4\u00b0\u00f8vM\u00c2'\u00f2\u008d\u0012\u0018p\u001cCUL\u00c1\u00acR\u009aQ\u00a5Q\u0004T#0\u00c5\u0005\u00aeCtC\u00d8w\u0018E6\u00df\u0014A\u0007\u0002*\u008f\u00f6\u0016\u00b1\u00a9\u001d\u0015~\u00b5\u00a8\u007f\u00d0\u00c0)\u00fb\u00178\u00ad%\u00ea\u00b9\u0082\u00d5'jT\u00aew\u0011\u0015+dws\u00ca=\u00d5UTsY\u00d3\u00b9-P\u00c8\u000b\t\u00a0\u0011\u00be\u00f2Al\u0005&;\u008c;^\u00f3A:\u00c7p\u0015\u00e2\u0011\u00a8\u0082\u0081\u00bc\u00c28\u00f9F\u008c\u00e6\u009b\u008d\u00cd\u007f\u00ed\u00f7\u0002B\u00ff\u0090\u00d9Uy\u00d0\u0012\u00895Z~\u001b\u0011[l\u000fT\u0018\\\u000e\u00bex\u00e9~\u000f\u00bbq\u009bk\u00d8\u00bc\u00fb\u0091\u000e\u00a7V\u00b7\u0080D\"\u00ac\u00c0g\u0095\u0018\u00b5C\u00aa\u000bRa\u00a9\u008c\u0097\u00e7\u00ef*\u0087\u0089\u0011\u001a;s%\u00d9Y\u00a1\u00e3k\u0010\u00e2\nqd\u001e\rj\u0002\u00fd\u00df\u000f\u0015t1\f\u009f\u0010\u001c\u000b\u00e8(k\u0083\b\u00b1\u00db\u0082{\u00ba\u00d4\u007f\u008dd\u0010\u0086\u00b2\u00e6\u0097\u00c8\u0001\u00faE\u00df\u00b3\u00cc\u008bb\u00a9\u00c59\u0010\u00ee6[\u009f\u00ea\u00b9eH\u00d47\u0006>s(\u0007\u00ae \u0016Q\u00ad\u0097\u00c3F\u0088n\u00e0LP\u00fb\u00dd[\u00b3<\u0010\u0083\u00a0\u00bb\u00f3\u00ce6\u00f73\u00ca\u00dd\u00fc\u00e6\u009e\u00cf>0\u00aa\u00ab\u00c6f\u000eF\r\bd\u00b1Y\u00df\u009e\u0080\u00fdz7\u0081\u007f5r\u0092\u00bc\u00d6^\u00a0\u00050a\u00b3\u000eIu\u001b\u00f7\u00ab\u00cf\u00ab]3wr0\u0091@J\u001b1 \u00c0\u00a9\u00a9^)\u00cd\u008e\u0000Im~\u001ej\u0089?\u00b5U\u00b1=\r\u00b7\u0094gP\u0081E\u0012a2\u00de\u00e6\u00dd".length();
                        var14_12 = 16;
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
                            var18_8[var16_9++] = AutoWither.b(var19_14).intern();
                            if ((var13_13 += var14_12) < var17_11) {
                                var14_12 = var15_10.charAt(var13_13);
                                ** continue;
                            }
                            var15_10 = "\u008e\u0087\u0098\u008b\u000e\u009e\u001el\u00ef\u00e0b\t\u00f1\u0094\u00d0\u0005\u00184\u00934X\u00b5\r\u0010Z\u00ee4\u0005z\u0004\u0093\u00bb\u00fe\u00d6\u00d7wZoI\u00d0\u001f";
                            var17_11 = "\u008e\u0087\u0098\u008b\u000e\u009e\u001el\u00ef\u00e0b\t\u00f1\u0094\u00d0\u0005\u00184\u00934X\u00b5\r\u0010Z\u00ee4\u0005z\u0004\u0093\u00bb\u00fe\u00d6\u00d7wZoI\u00d0\u001f".length();
                            var14_12 = 16;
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
                            var18_8[var16_9++] = AutoWither.b(var19_14).intern();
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
                AutoWither.e = var18_8;
                AutoWither.g = new String[35];
                AutoWither.n = new HashMap<K, V>(13);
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
                var6_17 = new long[18];
                var3_18 = 0;
                var4_19 = "}\u0089\u00f0\u0080\u00af\u009a&\u0019j\u009c\u0098[9B\u008d1\u00cfX\u00b1-\u00b0\u00ef\u00d9/{\u00a5\u001f\u00a0\u0012x\u0080\u00eb<sdxb\u00f1|\u0096\u00af\u00f2\u00ba\u000b\u001f\u00a8\u00e6\u00cav\u00a9\u00ad\u0006\u00ca\u00c0\u00ec\u00b1\u0092\u0016\u00b9\u00f0\u00fd\u008a\u00dewx(\u00ad\u00b5\u001fD\u00c0\u00bdO\u0003\u0080Y\u0088\u00f2\u00a5\u00cb\u0097\u001c\u000b\u00c0\u0005\u0001\u0085\u00e7\u000e\u00b0\u00a7\r\u00d3\u00ab\u0003\u00d5:KR2\u00d9\u00b6\u009e\u00a6\u00e0\u00e6\u0091\u008bS\u001e\u001b\u00fbk\u00e7\u00f2?/*\u00c3B\u00d7U\u008b\u0095\u00bc\t{B";
                var5_20 = "}\u0089\u00f0\u0080\u00af\u009a&\u0019j\u009c\u0098[9B\u008d1\u00cfX\u00b1-\u00b0\u00ef\u00d9/{\u00a5\u001f\u00a0\u0012x\u0080\u00eb<sdxb\u00f1|\u0096\u00af\u00f2\u00ba\u000b\u001f\u00a8\u00e6\u00cav\u00a9\u00ad\u0006\u00ca\u00c0\u00ec\u00b1\u0092\u0016\u00b9\u00f0\u00fd\u008a\u00dewx(\u00ad\u00b5\u001fD\u00c0\u00bdO\u0003\u0080Y\u0088\u00f2\u00a5\u00cb\u0097\u001c\u000b\u00c0\u0005\u0001\u0085\u00e7\u000e\u00b0\u00a7\r\u00d3\u00ab\u0003\u00d5:KR2\u00d9\u00b6\u009e\u00a6\u00e0\u00e6\u0091\u008bS\u001e\u001b\u00fbk\u00e7\u00f2?/*\u00c3B\u00d7U\u008b\u0095\u00bc\t{B".length();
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
                    var4_19 = "\u00d6L1\u000b\u0087\u0013=,(-\u008e:o\u00b8i\u00f9";
                    var5_20 = "\u00d6L1\u000b\u0087\u0013=,(-\u008e:o\u00b8i\u00f9".length();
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
        AutoWither.l = var6_17;
        AutoWither.m = new Integer[18];
        4546841953490369454L ^ var20;
        var32_25 = new KProperty[11];
        3631894082445811079L ^ var20;
        1951095117111556043L ^ var20;
        var32_25[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWither.class, "timing", "getTiming()Lsu/catlean/TimingMode;", 0));
        4947879785298605631L ^ var20;
        3453228089123001087L ^ var20;
        var32_25[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWither.class, "blocksPerAction", "getBlocksPerAction()I", 0));
        3354172703204348312L ^ var20;
        3772925763058684806L ^ var20;
        var32_25[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWither.class, "delayPerAction", "getDelayPerAction()I", 0));
        5318745066220608820L ^ var20;
        5828153192813950798L ^ var20;
        var32_25[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWither.class, "rotate", "getRotate()Z", 0));
        1444737674749299081L ^ var20;
        8721244809326660734L ^ var20;
        var32_25[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWither.class, "placeMode", "getPlaceMode()Lsu/catlean/EnumHolder86;", 0));
        5418490776525581872L ^ var20;
        7462113580966232998L ^ var20;
        var32_25[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWither.class, "interact", "getInteract()Lsu/catlean/EnumHolder122;", 0));
        2158661973116550794L ^ var20;
        5319166590393379446L ^ var20;
        6304110034433964984L ^ var20;
        var32_25[6] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWither.class, "switch", "getSwitch()Lsu/catlean/EnumHolder58;", 0));
        2025875937568900115L ^ var20;
        439985492312398425L ^ var20;
        3031887559150237326L ^ var20;
        var32_25[7] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWither.class, "range", "getRange()F", 0));
        3616562475143594920L ^ var20;
        3222877235873928372L ^ var20;
        7328023279646023003L ^ var20;
        var32_25[8] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWither.class, "wallRange", "getWallRange()F", 0));
        5314816559611524152L ^ var20;
        3437436381311491134L ^ var20;
        5268356596089719788L ^ var20;
        var32_25[9] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWither.class, "render", "getRender()Z", 0));
        5963195117312706282L ^ var20;
        4190122434898913113L ^ var20;
        97503322524875837L ^ var20;
        var32_25[10] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoWither.class, "pose", "getPose()Lsu/catlean/EnumHolder95;", 0));
        AutoWither.b = var32_25;
        AutoWither.f = new AutoWither(var22_1);
        3199324821111645119L ^ var20;
        9034756141614512539L ^ var20;
        AutoWither.B = SettingFactory.M((ModuleApi)AutoWither.f, "timing", TimingMode.Vanilla, null, null, 12, null, var26_3);
        7243818861551107759L ^ var20;
        2158661973116550794L ^ var20;
        2158661973116550794L ^ var20;
        3616562475143594920L ^ var20;
        AutoWither.O = SettingFactory.o(AutoWither.f, "blocks-per-action", 6, new IntRange(WatermarkWidget, 6), var24_2, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, s(), ()Ljava/lang/Boolean;)(), 8, null);
        563427453063319455L ^ var20;
        1164934905081704425L ^ var20;
        3616562475143594920L ^ var20;
        AutoWither.o = SettingFactory.o(AutoWither.f, "delay-per-action", 0, new IntRange(0, 10), var24_2, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, w(), ()Ljava/lang/Boolean;)(), 8, null);
        8811922401307939680L ^ var20;
        8404632938485995368L ^ var20;
        AutoWither.U = SettingFactory.R(AutoWither.f, "rotate", true, null, null, 12, var30_5, null);
        3766626454032338985L ^ var20;
        8404632938485995368L ^ var20;
        AutoWither.t = SettingFactory.M((ModuleApi)AutoWither.f, "place-mode", EnumHolder86.Normal, null, null, 12, null, var26_3);
        9198047619345364707L ^ var20;
        8404632938485995368L ^ var20;
        AutoWither.W = SettingFactory.M((ModuleApi)AutoWither.f, "interact", EnumHolder122.Strict, null, null, 12, null, var26_3);
        355023787352547919L ^ var20;
        8404632938485995368L ^ var20;
        AutoWither.T = SettingFactory.M((ModuleApi)AutoWither.f, "switch", EnumHolder58.Silent, null, null, 12, null, var26_3);
        7638835851014225660L ^ var20;
        634946470304287L ^ var20;
        AutoWither.i = SettingFactory.g(AutoWither.f, "range", 4.0f, RangesKt.rangeTo(WatermarkWidget.0f, 10.0f), null, null, 24, var28_4, null);
        8375173504212585509L ^ var20;
        1378013742587202422L ^ var20;
        AutoWither.d = SettingFactory.g(AutoWither.f, "wall-range", 4.0f, RangesKt.rangeTo(WatermarkWidget.0f, 10.0f), null, null, 24, var28_4, null);
        519059019040382012L ^ var20;
        8404632938485995368L ^ var20;
        AutoWither.v = SettingFactory.R(AutoWither.f, "render", true, null, null, 12, var30_5, null);
        5566297208745535440L ^ var20;
        8404632938485995368L ^ var20;
        AutoWither.I = SettingFactory.M((ModuleApi)AutoWither.f, "pose", EnumHolder95.LYING, null, null, 12, null, var26_3);
        AutoWither.w = new ArrayList<E>();
        AutoWither.z = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x56B1;
        if (g[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])k.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoWither", exception);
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
            AutoWither.g[n11] = AutoWither.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoWither.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoWither" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2733;
        if (m[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = l[n11];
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
                throw new RuntimeException("su/catlean/AutoWither", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoWither.m[n11] = n12;
        }
        return m[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoWither.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoWither" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoWither.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoWither.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

