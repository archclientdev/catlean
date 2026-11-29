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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.player.PlayerEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder129;

public final class CrystalConfigState {
    @NotNull
    private final List H;
    @NotNull
    private final PlayerEntity r;
    private final float s;
    private final float S;
    private final float F;
    private final float X;
    private final boolean n;
    private final float D;
    private final float q;
    private final boolean K;
    private final float z;
    private final boolean W;
    @NotNull
    private final EnumHolder129 o;
    private final boolean l;
    private final boolean u;
    private final int a;
    private final boolean Y;
    private final float V;
    private final boolean h;
    private final boolean I;
    private final boolean J;
    private final boolean Z;
    private final boolean i;
    private final boolean x;
    private final boolean L;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map j;

    public CrystalConfigState(@NotNull List entities, @NotNull PlayerEntity target, float placeRange, long a10, float explodeRange, float maxSelfDamage, float minDamage, boolean oldVer, float armorScale, float facePlaceHp, boolean overrideSelfDamage, float efficiencyFactor, boolean rayTrace, @NotNull EnumHolder129 friendProtection, boolean breakFire, boolean ignoreTerrain, int lethalMultiplier, boolean minimizeSelfDamage, float maxDamageReduction, boolean calcShields, boolean stringWaterRemove, boolean grimBreakRange, boolean explodeEChestFarm, boolean antiPortal, boolean antiQuiver, boolean overrideMinDamage) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter(entities, (String)((Object)CrystalConfigState.a("a", (int)3348, (long)(0x514C83A088EDC2A4L ^ a10))));
        Intrinsics.checkNotNullParameter(target, (String)((Object)CrystalConfigState.a("a", (int)31509, (long)(0x65B10EA7ED1134BDL ^ a10))));
        Intrinsics.checkNotNullParameter((Object)friendProtection, (String)((Object)CrystalConfigState.a("a", (int)11083, (long)(0x4881D7AFD6B9E4EAL ^ a10))));
        this.H = entities;
        this.r = target;
        this.s = placeRange;
        this.S = explodeRange;
        this.F = maxSelfDamage;
        this.X = minDamage;
        this.n = oldVer;
        this.D = armorScale;
        this.q = facePlaceHp;
        this.K = overrideSelfDamage;
        this.z = efficiencyFactor;
        this.W = rayTrace;
        this.o = friendProtection;
        this.l = breakFire;
        this.u = ignoreTerrain;
        this.a = lethalMultiplier;
        this.Y = minimizeSelfDamage;
        this.V = maxDamageReduction;
        this.h = calcShields;
        this.I = stringWaterRemove;
        this.J = grimBreakRange;
        this.Z = explodeEChestFarm;
        this.i = antiPortal;
        this.x = antiQuiver;
        this.L = overrideMinDamage;
    }

    @NotNull
    public final List V() {
        return this.H;
    }

    @NotNull
    public final PlayerEntity O() {
        return this.r;
    }

    public final float F() {
        return this.s;
    }

    public final float Z() {
        return this.S;
    }

    public final float J() {
        return this.F;
    }

    public final float D() {
        return this.X;
    }

    public final boolean l() {
        return this.n;
    }

    public final float K() {
        return this.D;
    }

    public final float s() {
        return this.q;
    }

    public final boolean x() {
        return this.K;
    }

    public final float o() {
        return this.z;
    }

    public final boolean I() {
        return this.W;
    }

    @NotNull
    public final EnumHolder129 b() {
        return this.o;
    }

    public final boolean m() {
        return this.l;
    }

    public final boolean A() {
        return this.u;
    }

    public final int g() {
        return this.a;
    }

    public final boolean w() {
        return this.Y;
    }

    public final float E() {
        return this.V;
    }

    public final boolean H() {
        return this.h;
    }

    public final boolean G() {
        return this.I;
    }

    public final boolean U() {
        return this.J;
    }

    public final boolean T() {
        return this.Z;
    }

    public final boolean R() {
        return this.i;
    }

    public final boolean v() {
        return this.x;
    }

    public final boolean M() {
        return this.L;
    }

    @NotNull
    public final List y() {
        return this.H;
    }

    @NotNull
    public final PlayerEntity d() {
        return this.r;
    }

    public final float L() {
        return this.s;
    }

    public final float n() {
        return this.S;
    }

    public final float e() {
        return this.F;
    }

    public final float P() {
        return this.X;
    }

    public final boolean a() {
        return this.n;
    }

    public final float j() {
        return this.D;
    }

    public final float c() {
        return this.q;
    }

    public final boolean X() {
        return this.K;
    }

    public final float Q() {
        return this.z;
    }

    public final boolean t() {
        return this.W;
    }

    @NotNull
    public final EnumHolder129 h() {
        return this.o;
    }

    public final boolean i() {
        return this.l;
    }

    public final boolean S() {
        return this.u;
    }

    public final int C() {
        return this.a;
    }

    public final boolean N() {
        return this.Y;
    }

    public final float B() {
        return this.V;
    }

    public final boolean u() {
        return this.h;
    }

    public final boolean q() {
        return this.I;
    }

    public final boolean r() {
        return this.J;
    }

    public final boolean f() {
        return this.Z;
    }

    public final boolean z() {
        return this.i;
    }

    public final boolean Y() {
        return this.x;
    }

    public final boolean k() {
        return this.L;
    }

    @NotNull
    public final CrystalConfigState w(@NotNull List entities, @NotNull PlayerEntity target, float placeRange, float explodeRange, float maxSelfDamage, float minDamage, boolean oldVer, float armorScale, float facePlaceHp, boolean overrideSelfDamage, float efficiencyFactor, boolean rayTrace, @NotNull EnumHolder129 friendProtection, boolean breakFire, boolean ignoreTerrain, long a10, int lethalMultiplier, boolean minimizeSelfDamage, float maxDamageReduction, boolean calcShields, boolean stringWaterRemove, boolean grimBreakRange, boolean explodeEChestFarm, boolean antiPortal, boolean antiQuiver, boolean overrideMinDamage) {
        long l10 = (a10 = b ^ a10) ^ 0x7583728B4E3AL;
        Intrinsics.checkNotNullParameter(entities, (String)((Object)CrystalConfigState.a("a", (int)15895, (long)(0x1BC66B1EC11695F8L ^ a10))));
        Intrinsics.checkNotNullParameter(target, (String)((Object)CrystalConfigState.a("a", (int)19090, (long)(0x6A6A960274ECE17EL ^ a10))));
        Intrinsics.checkNotNullParameter((Object)friendProtection, (String)((Object)CrystalConfigState.a("a", (int)18400, (long)(0x6934975B0978EC10L ^ a10))));
        return new CrystalConfigState(entities, target, placeRange, l10, explodeRange, maxSelfDamage, minDamage, oldVer, armorScale, facePlaceHp, overrideSelfDamage, efficiencyFactor, rayTrace, friendProtection, breakFire, ignoreTerrain, lethalMultiplier, minimizeSelfDamage, maxDamageReduction, calcShields, stringWaterRemove, grimBreakRange, explodeEChestFarm, antiPortal, antiQuiver, overrideMinDamage);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public static CrystalConfigState c(CrystalConfigState var0, List var1Fixall, PlayerEntity var2_2, float var3_3, float var4_4, float var5_5, float var6_6, boolean var7_7, float var8_8, float var9_9, boolean var10_10, float var11_11, boolean var12_12, EnumHolder129 var13_13, boolean var14_14, boolean var15_15, long var16_16, int var18_17, boolean var19_18, float var20_19, boolean var21_20, boolean var22_21, boolean var23_22, boolean var24_23, boolean var25_24, boolean var26_25, boolean var27_26, int var28_27, Object var29_28) {
        block129: {
            block131: {
                block130: {
                    block128: {
                        block127: {
                            block125: {
                                block126: {
                                    block123: {
                                        block124: {
                                            block121: {
                                                block122: {
                                                    block119: {
                                                        block120: {
                                                            block117: {
                                                                block118: {
                                                                    block115: {
                                                                        block116: {
                                                                            block113: {
                                                                                block114: {
                                                                                    block111: {
                                                                                        block112: {
                                                                                            block109: {
                                                                                                block110: {
                                                                                                    block107: {
                                                                                                        block108: {
                                                                                                            block105: {
                                                                                                                block106: {
                                                                                                                    block103: {
                                                                                                                        block104: {
                                                                                                                            block101: {
                                                                                                                                block102: {
                                                                                                                                    block99: {
                                                                                                                                        block100: {
                                                                                                                                            block97: {
                                                                                                                                                block98: {
                                                                                                                                                    block95: {
                                                                                                                                                        block96: {
                                                                                                                                                            block93: {
                                                                                                                                                                block94: {
                                                                                                                                                                    block91: {
                                                                                                                                                                        block92: {
                                                                                                                                                                            block89: {
                                                                                                                                                                                block90: {
                                                                                                                                                                                    block87: {
                                                                                                                                                                                        block88: {
                                                                                                                                                                                            block85: {
                                                                                                                                                                                                block86: {
                                                                                                                                                                                                    block83: {
                                                                                                                                                                                                        block84: {
                                                                                                                                                                                                            block81: {
                                                                                                                                                                                                                block82: {
                                                                                                                                                                                                                    block79: {
                                                                                                                                                                                                                        block80: {
                                                                                                                                                                                                                            var30_29 = (var16_16 = CrystalConfigState.b ^ var16_16) ^ 106834321814905L;
                                                                                                                                                                                                                            var32_30 = ReflectionInterop.a("A", (long)-4259744803079125768L, (long)var16_16);
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                EnumHolder135 = var28_27 & 1;
                                                                                                                                                                                                                                if (var32_30 == false) break block79;
                                                                                                                                                                                                                                if (EnumHolder135 == 0) break block80;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            catch (NumberFormatException Proxy) {
                                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            var1Fixall = var0.H;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        EnumHolder135 = var28_27 & WatermarkWidget;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        ShaderManager = var32_30;
                                                                                                                                                                                                                        if (var16_16 > 0L) {
                                                                                                                                                                                                                            if (ShaderManager == false) break block81;
                                                                                                                                                                                                                            if (EnumHolder135 == 0) break block82;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        ** GOTO lbl34
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (NumberFormatException Internal36) {
                                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    var2_2 = var0.r;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                EnumHolder135 = var28_27 & 4;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                ShaderManager = var32_30;
lbl34:
                                                                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                                                                if (var16_16 >= 0L) {
                                                                                                                                                                                                                    if (ShaderManager == false) break block83;
                                                                                                                                                                                                                    if (EnumHolder135 == 0) break block84;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                ** GOTO lbl49
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NumberFormatException ReflectionUtil156) {
                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                            }
                                                                                                                                                                                                            var3_3 = var0.s;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)19463, (long)(1054784685674036772L ^ var16_16));
                                                                                                                                                                                                    }
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        ShaderManager = var32_30;
lbl49:
                                                                                                                                                                                                        // WatermarkWidget sources

                                                                                                                                                                                                        if (var16_16 > 0L) {
                                                                                                                                                                                                            if (ShaderManager == false) break block85;
                                                                                                                                                                                                            if (EnumHolder135 == 0) break block86;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        ** GOTO lbl64
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NumberFormatException EnumHolder136) {
                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                    }
                                                                                                                                                                                                    var4_4 = var0.S;
                                                                                                                                                                                                }
                                                                                                                                                                                                EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)9754, (long)(2038169508986885167L ^ var16_16));
                                                                                                                                                                                            }
                                                                                                                                                                                            try {
                                                                                                                                                                                                ShaderManager = var32_30;
lbl64:
                                                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                                                if (var16_16 >= 0L) {
                                                                                                                                                                                                    if (ShaderManager == false) break block87;
                                                                                                                                                                                                    if (EnumHolder135 == 0) break block88;
                                                                                                                                                                                                }
                                                                                                                                                                                                ** GOTO lbl79
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                            }
                                                                                                                                                                                            var5_5 = var0.F;
                                                                                                                                                                                        }
                                                                                                                                                                                        EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)20107, (long)(2581683158696393917L ^ var16_16));
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        ShaderManager = var32_30;
lbl79:
                                                                                                                                                                                        // WatermarkWidget sources

                                                                                                                                                                                        if (var16_16 >= 0L) {
                                                                                                                                                                                            if (ShaderManager == false) break block89;
                                                                                                                                                                                            if (EnumHolder135 == 0) break block90;
                                                                                                                                                                                        }
                                                                                                                                                                                        ** GOTO lbl94
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException ReflectionUtil157) {
                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                    }
                                                                                                                                                                                    var6_6 = var0.X;
                                                                                                                                                                                }
                                                                                                                                                                                EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)10057, (long)(214101422406178171L ^ var16_16));
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                ShaderManager = var32_30;
lbl94:
                                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                                if (var16_16 > 0L) {
                                                                                                                                                                                    if (ShaderManager == false) break block91;
                                                                                                                                                                                    if (EnumHolder135 == 0) break block92;
                                                                                                                                                                                }
                                                                                                                                                                                ** GOTO lbl109
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException RenderUtil08) {
                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                            }
                                                                                                                                                                            var7_7 = var0.n;
                                                                                                                                                                        }
                                                                                                                                                                        EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)12116, (long)(6454063715494141307L ^ var16_16));
                                                                                                                                                                    }
                                                                                                                                                                    try {
                                                                                                                                                                        ShaderManager = var32_30;
lbl109:
                                                                                                                                                                        // WatermarkWidget sources

                                                                                                                                                                        if (var16_16 > 0L) {
                                                                                                                                                                            if (ShaderManager == false) break block93;
                                                                                                                                                                            if (EnumHolder135 == 0) break block94;
                                                                                                                                                                        }
                                                                                                                                                                        ** GOTO lbl124
                                                                                                                                                                    }
                                                                                                                                                                    catch (NumberFormatException ItemUtil10) {
                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                    }
                                                                                                                                                                    var8_8 = var0.D;
                                                                                                                                                                }
                                                                                                                                                                EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)9758, (long)(7866545152989172793L ^ var16_16));
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                ShaderManager = var32_30;
lbl124:
                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                if (var16_16 >= 0L) {
                                                                                                                                                                    if (ShaderManager == false) break block95;
                                                                                                                                                                    if (EnumHolder135 == 0) break block96;
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl139
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v10) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                            var9_9 = var0.q;
                                                                                                                                                        }
                                                                                                                                                        EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)22886, (long)(979387830126799691L ^ var16_16));
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        ShaderManager = var32_30;
lbl139:
                                                                                                                                                        // WatermarkWidget sources

                                                                                                                                                        if (var16_16 > 0L) {
                                                                                                                                                            if (ShaderManager == false) break block97;
                                                                                                                                                            if (EnumHolder135 == 0) break block98;
                                                                                                                                                        }
                                                                                                                                                        ** GOTO lbl154
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v11) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                    var10_10 = var0.K;
                                                                                                                                                }
                                                                                                                                                EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)2510, (long)(4074411651694017515L ^ var16_16));
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                ShaderManager = var32_30;
lbl154:
                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                if (var16_16 > 0L) {
                                                                                                                                                    if (ShaderManager == false) break block99;
                                                                                                                                                    if (EnumHolder135 == 0) break block100;
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl169
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v12) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                            var11_11 = var0.z;
                                                                                                                                        }
                                                                                                                                        EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)12940, (long)(8640761649472012460L ^ var16_16));
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        ShaderManager = var32_30;
lbl169:
                                                                                                                                        // WatermarkWidget sources

                                                                                                                                        if (var16_16 > 0L) {
                                                                                                                                            if (ShaderManager == false) break block101;
                                                                                                                                            if (EnumHolder135 == 0) break block102;
                                                                                                                                        }
                                                                                                                                        ** GOTO lbl184
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v13) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                    var12_12 = var0.W;
                                                                                                                                }
                                                                                                                                EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)10721, (long)(1001138920638815179L ^ var16_16));
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                ShaderManager = var32_30;
lbl184:
                                                                                                                                // WatermarkWidget sources

                                                                                                                                if (var16_16 > 0L) {
                                                                                                                                    if (ShaderManager == false) break block103;
                                                                                                                                    if (EnumHolder135 == 0) break block104;
                                                                                                                                }
                                                                                                                                ** GOTO lbl199
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v14) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            var13_13 = var0.o;
                                                                                                                        }
                                                                                                                        EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)25665, (long)(5055999902745253481L ^ var16_16));
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        ShaderManager = var32_30;
lbl199:
                                                                                                                        // WatermarkWidget sources

                                                                                                                        if (var16_16 > 0L) {
                                                                                                                            if (ShaderManager == false) break block105;
                                                                                                                            if (EnumHolder135 == 0) break block106;
                                                                                                                        }
                                                                                                                        ** GOTO lbl214
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v15) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    var14_14 = var0.l;
                                                                                                                }
                                                                                                                EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)2209, (long)(5712640040357706384L ^ var16_16));
                                                                                                            }
                                                                                                            try {
                                                                                                                ShaderManager = var32_30;
lbl214:
                                                                                                                // WatermarkWidget sources

                                                                                                                if (var16_16 > 0L) {
                                                                                                                    if (ShaderManager == false) break block107;
                                                                                                                    if (EnumHolder135 == 0) break block108;
                                                                                                                }
                                                                                                                ** GOTO lbl229
                                                                                                            }
                                                                                                            catch (NumberFormatException v16) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            var15_15 = var0.u;
                                                                                                        }
                                                                                                        EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)20779, (long)(9203996418006016795L ^ var16_16));
                                                                                                    }
                                                                                                    try {
                                                                                                        ShaderManager = var32_30;
lbl229:
                                                                                                        // WatermarkWidget sources

                                                                                                        if (var16_16 > 0L) {
                                                                                                            if (ShaderManager == false) break block109;
                                                                                                            if (EnumHolder135 == 0) break block110;
                                                                                                        }
                                                                                                        ** GOTO lbl244
                                                                                                    }
                                                                                                    catch (NumberFormatException v17) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    var18_17 = var0.a;
                                                                                                }
                                                                                                EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)2342, (long)(7575868662316841735L ^ var16_16));
                                                                                            }
                                                                                            try {
                                                                                                ShaderManager = var32_30;
lbl244:
                                                                                                // WatermarkWidget sources

                                                                                                if (var16_16 >= 0L) {
                                                                                                    if (ShaderManager == false) break block111;
                                                                                                    if (EnumHolder135 == 0) break block112;
                                                                                                }
                                                                                                ** GOTO lbl259
                                                                                            }
                                                                                            catch (NumberFormatException v18) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            var19_18 = var0.Y;
                                                                                        }
                                                                                        EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)4846, (long)(2483568243894395084L ^ var16_16));
                                                                                    }
                                                                                    try {
                                                                                        ShaderManager = var32_30;
lbl259:
                                                                                        // WatermarkWidget sources

                                                                                        if (var16_16 >= 0L) {
                                                                                            if (ShaderManager == false) break block113;
                                                                                            if (EnumHolder135 == 0) break block114;
                                                                                        }
                                                                                        ** GOTO lbl274
                                                                                    }
                                                                                    catch (NumberFormatException v19) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    var20_19 = var0.V;
                                                                                }
                                                                                EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)23011, (long)(3131151869505498055L ^ var16_16));
                                                                            }
                                                                            try {
                                                                                ShaderManager = var32_30;
lbl274:
                                                                                // WatermarkWidget sources

                                                                                if (var16_16 >= 0L) {
                                                                                    if (ShaderManager == false) break block115;
                                                                                    if (EnumHolder135 == 0) break block116;
                                                                                }
                                                                                ** GOTO lbl289
                                                                            }
                                                                            catch (NumberFormatException v20) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            var21_20 = var0.h;
                                                                        }
                                                                        EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)2107, (long)(8832763706333215240L ^ var16_16));
                                                                    }
                                                                    try {
                                                                        ShaderManager = var32_30;
lbl289:
                                                                        // WatermarkWidget sources

                                                                        if (var16_16 >= 0L) {
                                                                            if (ShaderManager == false) break block117;
                                                                            if (EnumHolder135 == 0) break block118;
                                                                        }
                                                                        ** GOTO lbl304
                                                                    }
                                                                    catch (NumberFormatException v21) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    var22_21 = var0.I;
                                                                }
                                                                EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)4993, (long)(6346585522583151018L ^ var16_16));
                                                            }
                                                            try {
                                                                ShaderManager = var32_30;
lbl304:
                                                                // WatermarkWidget sources

                                                                if (var16_16 > 0L) {
                                                                    if (ShaderManager == false) break block119;
                                                                    if (EnumHolder135 == 0) break block120;
                                                                }
                                                                ** GOTO lbl319
                                                            }
                                                            catch (NumberFormatException v22) {
                                                                throw new NumberFormatException();
                                                            }
                                                            var23_22 = var0.J;
                                                        }
                                                        EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)6412, (long)(4953606691135171365L ^ var16_16));
                                                    }
                                                    try {
                                                        ShaderManager = var32_30;
lbl319:
                                                        // WatermarkWidget sources

                                                        if (var16_16 >= 0L) {
                                                            if (ShaderManager == false) break block121;
                                                            if (EnumHolder135 == 0) break block122;
                                                        }
                                                        ** GOTO lbl334
                                                    }
                                                    catch (NumberFormatException v23) {
                                                        throw new NumberFormatException();
                                                    }
                                                    var24_23 = var0.Z;
                                                }
                                                EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)14559, (long)(7736927995084409576L ^ var16_16));
                                            }
                                            try {
                                                ShaderManager = var32_30;
lbl334:
                                                // WatermarkWidget sources

                                                if (var16_16 >= 0L) {
                                                    if (ShaderManager == false) break block123;
                                                    if (EnumHolder135 == 0) break block124;
                                                }
                                                ** GOTO lbl349
                                            }
                                            catch (NumberFormatException v24) {
                                                throw new NumberFormatException();
                                            }
                                            var25_24 = var0.i;
                                        }
                                        EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)20121, (long)(2488974509035682997L ^ var16_16));
                                    }
                                    try {
                                        ShaderManager = var32_30;
lbl349:
                                        // WatermarkWidget sources

                                        if (var16_16 >= 0L) {
                                            if (ShaderManager == false) break block125;
                                            if (EnumHolder135 == 0) break block126;
                                        }
                                        ** GOTO lbl365
                                    }
                                    catch (NumberFormatException v25) {
                                        throw new NumberFormatException();
                                    }
                                    var26_25 = var0.x;
                                }
                                EnumHolder135 = var28_27 & CrystalConfigState.b("s", (int)3495, (long)(6159510596543692691L ^ var16_16));
                            }
                            try {
                                try {
                                    ShaderManager = var32_30;
lbl365:
                                    // WatermarkWidget sources

                                    if (ShaderManager == false) break block127;
                                    if (EnumHolder135 == 0) break block128;
                                }
                                catch (NumberFormatException v26) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder135 = (int)var0.L;
                            }
                            catch (NumberFormatException v27) {
                                throw new NumberFormatException();
                            }
                        }
                        var27_26 = EnumHolder135;
                    }
                    try {
                        try {
                            v28 = var0.w(var1Fixall, var2_2, var3_3, var4_4, var5_5, var6_6, var7_7, var8_8, var9_9, var10_10, var11_11, var12_12, var13_13, var14_14, var15_15, var30_29, var18_17, var19_18, var20_19, var21_20, var22_21, var23_22, var24_23, var25_24, var26_25, var27_26);
                            if (ReflectionInterop.a("A", (long)-4289116574316707565L, (long)var16_16) != null) break block129;
                            if (var32_30 == false) break block130;
                        }
                        catch (NumberFormatException v29) {
                            throw new NumberFormatException();
                        }
                        v30 = false;
                        break block131;
                    }
                    catch (NumberFormatException v31) {
                        throw new NumberFormatException();
                    }
                }
                v30 = true;
            }
            ReflectionInterop.a("A", (boolean)v30, (long)-4321645546268189604L, (long)var16_16);
        }
        return v28;
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0x57E2BFA141DDL;
        boolean bl2 = this.L;
        boolean bl3 = this.x;
        boolean bl4 = this.i;
        boolean bl5 = this.Z;
        boolean bl6 = this.J;
        boolean bl7 = this.I;
        boolean bl8 = this.h;
        float f10 = this.V;
        boolean bl9 = this.Y;
        int n10 = this.a;
        boolean bl10 = this.u;
        boolean bl11 = this.l;
        EnumHolder129 uf2 = this.o;
        boolean bl12 = this.W;
        float f11 = this.z;
        boolean bl13 = this.K;
        float f12 = this.q;
        float f13 = this.D;
        boolean bl14 = this.n;
        float f14 = this.X;
        float f15 = this.F;
        float f16 = this.S;
        float f17 = this.s;
        PlayerEntity playerEntity = this.r;
        List list = this.H;
        long cfr_ignored_0 = 0x34873E19D9B73814L ^ l10;
        long cfr_ignoredFixall = 0x1C23C9F764F9C5D3L ^ l10;
        long cfr_ignored_2 = 0x352AD0CBF75D94C3L ^ l10;
        long cfr_ignored_3 = 0x4F86C80B830B86B6L ^ l10;
        long cfr_ignored_4 = 0x6826DF07A2814595L ^ l10;
        long cfr_ignored_5 = 0x5F258FBADDF74D96L ^ l10;
        long cfr_ignored_6 = 0x71AECA12AB84B0A8L ^ l10;
        long cfr_ignored_7 = 0xA5011B24D152AC9L ^ l10;
        long cfr_ignored_8 = 0x295A163416E0AA42L ^ l10;
        long cfr_ignored_9 = 0x476DA0D17430A83CL ^ l10;
        long cfr_ignored_10 = 0x181B53740B8803D8L ^ l10;
        long cfr_ignored_11 = 0x49D4A43790E5AD85L ^ l10;
        long cfr_ignored_12 = 0x7FAA862737695D7EL ^ l10;
        long cfr_ignored_13 = 0x49EAF08E76BC9527L ^ l10;
        long cfr_ignored_14 = 0x5209709367096A44L ^ l10;
        long cfr_ignored_15 = 0x231E34929BF50805L ^ l10;
        long cfr_ignored_16 = 0x46FD7446FD386818L ^ l10;
        long cfr_ignored_17 = 0xAAAD94C1BC31E69L ^ l10;
        long cfr_ignored_18 = 0xE7129F24DB7992L ^ l10;
        long cfr_ignored_19 = 0x1BE459EAEE1FB18EL ^ l10;
        long cfr_ignored_20 = 0x723F2EDEFF4422C7L ^ l10;
        long cfr_ignored_21 = 0x27DE3B7A2EA3702AL ^ l10;
        long cfr_ignored_22 = 0x34CB547A8EA32EAFL ^ l10;
        long cfr_ignored_23 = 0xF6536703797E48L ^ l10;
        long cfr_ignored_24 = 0x5D3557C6E81CC2EL ^ l10;
        return "ConfigState(entities=" + list + ", target=" + playerEntity + ", placeRange=" + f17 + ", explodeRange=" + f16 + ", maxSelfDamage=" + f15 + ", minDamage=" + f14 + ", oldVer=" + bl14 + ", armorScale=" + f13 + ", facePlaceHp=" + f12 + ", overrideSelfDamage=" + bl13 + ", efficiencyFactor=" + f11 + ", rayTrace=" + bl12 + ", friendProtection=" + uf2 + ", breakFire=" + bl11 + ", ignoreTerrain=" + bl10 + ", lethalMultiplier=" + n10 + ", minimizeSelfDamage=" + bl9 + ", maxDamageReduction=" + f10 + ", calcShields=" + bl8 + ", stringWaterRemove=" + bl7 + ", grimBreakRange=" + bl6 + ", explodeEChestFarm=" + bl5 + ", antiPortal=" + bl4 + ", antiQuiver=" + bl3 + ", overrideMinDamage=" + bl2 + ")";
    }

    public int hashCode() {
        int n10;
        long l10 = b ^ 0x3EDD698F7252L;
        int n11 = ((Object)this.H).hashCode();
        long cfr_ignored_0 = 0x5E3501142CAD5CCCL ^ l10;
        n11 = n11 * 31 + this.r.hashCode();
        long cfr_ignoredFixall = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.s);
        long cfr_ignored_2 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.S);
        long cfr_ignored_3 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.F);
        long cfr_ignored_4 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.X);
        long cfr_ignored_5 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.n);
        long cfr_ignored_6 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.D);
        long cfr_ignored_7 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.q);
        long cfr_ignored_8 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.K);
        long cfr_ignored_9 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.z);
        long cfr_ignored_10 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.W);
        long cfr_ignored_11 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + this.o.hashCode();
        long cfr_ignored_12 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.l);
        long cfr_ignored_13 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.u);
        long cfr_ignored_14 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Integer.hashCode(this.a);
        long cfr_ignored_15 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.Y);
        long cfr_ignored_16 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Float.hashCode(this.V);
        long cfr_ignored_17 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.h);
        long cfr_ignored_18 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.I);
        boolean bl2 = true;
        long cfr_ignored_19 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.J);
        long cfr_ignored_20 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.Z);
        long cfr_ignored_21 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.i);
        long cfr_ignored_22 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.x);
        long cfr_ignored_23 = 0x6472A335AE911B01L ^ l10;
        n11 = n11 * 31 + Boolean.hashCode(this.L);
        try {
            n10 = n11;
            if (!bl2) {
                ReflectionInterop.a("A", (Object)new int[5], (long)-2808379801731196227L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        int n10;
        block161: {
            int n11;
            block159: {
                CrystalConfigState ej2;
                boolean bl2;
                block160: {
                    block157: {
                        block158: {
                            block155: {
                                block156: {
                                    block153: {
                                        block154: {
                                            block151: {
                                                block152: {
                                                    block149: {
                                                        block150: {
                                                            block147: {
                                                                block148: {
                                                                    block146: {
                                                                        int n12;
                                                                        block144: {
                                                                            block145: {
                                                                                block142: {
                                                                                    block143: {
                                                                                        block140: {
                                                                                            block141: {
                                                                                                CrystalConfigState ej3;
                                                                                                block138: {
                                                                                                    block139: {
                                                                                                        block137: {
                                                                                                            int n13;
                                                                                                            block135: {
                                                                                                                block136: {
                                                                                                                    block133: {
                                                                                                                        block134: {
                                                                                                                            block131: {
                                                                                                                                block132: {
                                                                                                                                    block129: {
                                                                                                                                        block130: {
                                                                                                                                            block127: {
                                                                                                                                                block128: {
                                                                                                                                                    block125: {
                                                                                                                                                        block126: {
                                                                                                                                                            block123: {
                                                                                                                                                                block124: {
                                                                                                                                                                    block121: {
                                                                                                                                                                        block122: {
                                                                                                                                                                            block119: {
                                                                                                                                                                                block120: {
                                                                                                                                                                                    block117: {
                                                                                                                                                                                        block118: {
                                                                                                                                                                                            block115: {
                                                                                                                                                                                                block116: {
                                                                                                                                                                                                    Object object;
                                                                                                                                                                                                    block113: {
                                                                                                                                                                                                        block114: {
                                                                                                                                                                                                            block111: {
                                                                                                                                                                                                                block112: {
                                                                                                                                                                                                                    long l10 = b ^ 0x99EAE5789E2L;
                                                                                                                                                                                                                    bl2 = true;
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            object = this;
                                                                                                                                                                                                                            if (!bl2) break block111;
                                                                                                                                                                                                                            if (object != other) break block112;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        return true;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                                object = other;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    if (!bl2) break block113;
                                                                                                                                                                                                                    if (object instanceof CrystalConfigState) break block114;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                                }
                                                                                                                                                                                                                return false;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                        object = other;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    ej2 = (CrystalConfigState)object;
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            n13 = Intrinsics.areEqual(this.H, ej2.H);
                                                                                                                                                                                                            if (!bl2) break block115;
                                                                                                                                                                                                            if (n13 != 0) break block116;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                                        }
                                                                                                                                                                                                        return false;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                n13 = Intrinsics.areEqual(this.r, ej2.r);
                                                                                                                                                                                            }
                                                                                                                                                                                            try {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    if (!bl2) break block117;
                                                                                                                                                                                                    if (n13 != 0) break block118;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                }
                                                                                                                                                                                                return false;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                        n13 = Float.compare(this.s, ej2.s);
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            if (!bl2) break block119;
                                                                                                                                                                                            if (n13 == 0) break block120;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                        }
                                                                                                                                                                                        return false;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                                n13 = Float.compare(this.S, ej2.S);
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    if (!bl2) break block121;
                                                                                                                                                                                    if (n13 == 0) break block122;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                }
                                                                                                                                                                                return false;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        n13 = Float.compare(this.F, ej2.F);
                                                                                                                                                                    }
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            if (!bl2) break block123;
                                                                                                                                                                            if (n13 == 0) break block124;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                        }
                                                                                                                                                                        return false;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                n13 = Float.compare(this.X, ej2.X);
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    if (!bl2) break block125;
                                                                                                                                                                    if (n13 == 0) break block126;
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                }
                                                                                                                                                                return false;
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        n13 = this.n ? 1 : 0;
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            if (!bl2) break block127;
                                                                                                                                                            if (n13 == ej2.n) break block128;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        return false;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                n13 = Float.compare(this.D, ej2.D);
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    if (!bl2) break block129;
                                                                                                                                                    if (n13 == 0) break block130;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                                return false;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        n13 = Float.compare(this.q, ej2.q);
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            if (!bl2) break block131;
                                                                                                                                            if (n13 == 0) break block132;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                        return false;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                n13 = this.K ? 1 : 0;
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (!bl2) break block133;
                                                                                                                                    if (n13 == ej2.K) break block134;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                                return false;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        n13 = Float.compare(this.z, ej2.z);
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            if (!bl2) break block135;
                                                                                                                            if (n13 == 0) break block136;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        return false;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    ej3 = this;
                                                                                                                    if (!bl2) break block137;
                                                                                                                    n13 = ej3.W ? 1 : 0;
                                                                                                                }
                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            try {
                                                                                                                if (n13 != ej2.W) {
                                                                                                                    return false;
                                                                                                                }
                                                                                                            }
                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            ej3 = this;
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (!bl2) break block138;
                                                                                                                if (ej3.o == ej2.o) break block139;
                                                                                                            }
                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            return false;
                                                                                                        }
                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    ej3 = this;
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        int n12 = ej3.l;
                                                                                                        n12 = ej2.l;
                                                                                                        if (!bl2) break block140;
                                                                                                        if (n10 == n12) break block141;
                                                                                                    }
                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    return false;
                                                                                                }
                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            int n12 = this.u;
                                                                                            n12 = ej2.u;
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                if (!bl2) break block142;
                                                                                                if (n10 == n12) break block143;
                                                                                            }
                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            return false;
                                                                                        }
                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    int n12 = this.a;
                                                                                    n12 = ej2.a;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (!bl2) break block144;
                                                                                        if (n10 == n12) break block145;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    return false;
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                n10 = this.Y ? 1 : 0;
                                                                                if (!bl2) break block146;
                                                                                n12 = ej2.Y ? 1 : 0;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            if (n10 != n12) {
                                                                                return false;
                                                                            }
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        n10 = Float.compare(this.V, ej2.V);
                                                                    }
                                                                    try {
                                                                        try {
                                                                            if (!bl2) break block147;
                                                                            if (n10 == 0) break block148;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        return false;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                n10 = this.h ? 1 : 0;
                                                            }
                                                            try {
                                                                try {
                                                                    n11 = ej2.h;
                                                                    if (!bl2) break block149;
                                                                    if (n10 == n11) break block150;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                return false;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        int n11 = this.I ? 1 : 0;
                                                        n11 = ej2.I ? 1 : 0;
                                                    }
                                                    try {
                                                        try {
                                                            if (!bl2) break block151;
                                                            if (n10 == n11) break block152;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        return false;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                int n11 = this.J ? 1 : 0;
                                                n11 = ej2.J ? 1 : 0;
                                            }
                                            try {
                                                try {
                                                    if (!bl2) break block153;
                                                    if (n10 == n11) break block154;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                return false;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        int n11 = this.Z ? 1 : 0;
                                        n11 = ej2.Z ? 1 : 0;
                                    }
                                    try {
                                        try {
                                            if (!bl2) break block155;
                                            if (n10 == n11) break block156;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        return false;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                int n11 = this.i ? 1 : 0;
                                n11 = ej2.i ? 1 : 0;
                            }
                            try {
                                try {
                                    if (!bl2) break block157;
                                    if (n10 == n11) break block158;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                return false;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        int n11 = this.x ? 1 : 0;
                        n11 = ej2.x ? 1 : 0;
                    }
                    try {
                        try {
                            if (!bl2) break block159;
                            if (n10 == n11) break block160;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        return false;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    n10 = this.L ? 1 : 0;
                    if (!bl2) break block161;
                    n11 = ej2.L ? 1 : 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (n10 != n11) {
                    return false;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            n10 = 1;
        }
        return n10 != 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        CrystalConfigState.b = KeyCombiner.a(3868260025249906111L, 5124986198664653375L, MethodHandles.lookup().lookupClass()).a(105941916313707L);
                        CrystalConfigState.e = new HashMap<K, V>(13);
                        var11 = CrystalConfigState.b ^ 105969804104414L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[31];
                        var18_4 = 0;
                        var17_5 = "\u00ef1\u008c\u00d43\u00e7B?\u00b4&m!\u001f\u0082Y\u00fa%Iv\u0013\u00813PK \f\u00b3\u00cb\u009e\u00d8\u00dd\u00f3\u0001\u00b0Xf)X\u00be68\u001a\u00fd\u008bs\u00963I\u0082\u00d41\u000bE\u00c0,\u00cc\u00b0(\u0010U\u00fa\u00ecgG\u00d4\u009f\u00c36V\u00db|\u00ed \u00e6\u00a5\u000e\u0094\u00f7 -\u00dcs\u00de\u00ea3\u00d2g\u00fc\u0007\t\u00f1\u00c2T\u0085\u00d6\rj\u0018\u0018`\u00a41\u0082\u00d192\u00b5\u00b9U\u0092\u00fal\u00cc\u00a8\nqv\u0010\u0086\u00d6\u00ed\u00e2s(f_YP\u00b8\u0091T\u00d73\u009b\u00a9B\u00d6\u00f1\u0004\u00d3\u0003?\u00be\u001dP7VY\u0091\u0019\u0081\u00d9\u00b3\u00ce\u008b\u00c3\u00bf\u00eb0~rdEe0X\u0018'\n\u00f0\u00a9\u00bd\u00f4\u0096Q\u00ea\u00e5f\u00c7\u00fa\"\u00d4\u007f\u0000\u0092\u00f5(#\u001c\u00eb\u00b2V\u009a;zRIyJ\u0016uF~\u001acu\u00b1yW\u0098\u0013\u00c7+\u0018\u00da=]6D\u00b0^\u00a0\u0005\u0087R\u008a\u00a6\u00b7\u00bdym\u00ab\u0091\u0011T\u00ad\u009e\u00a8 \u00e8\"\u00c0\u00bd\u00f48\t\u0092\u00f9`\u0088g:d<8\u00f0\u0019\u00bb^P\u00f8\nX\u00d7u\u00dfK\u00e4\u0006\r\u0093(,\u008d\t\u0010\u00d6a\u0012\u00efj\u00eb\u00cfF\u00a7*\u0006^z\u00f7\u00f7\u00c8\f\u0012[\u0013r\u0098\u00cf\u00a8zl\u00f9\u00c5\u000eW\u00ce\u00c0\u0097-98 \u00ab\u00f9{q(j\u00e5\u00d9\r\u00ab\t\u001a\u00b42\u00e0\u00d1\u00e2k\u00fd\u0091X\u0090\u0003\u00dfZ\u008fR\u00b6\u00d16\u00ad^(\u00daOTZ\u00ebs\u007feA\u00bd\u00f5\u00cd\u00af\u00b4\u00a6\u00d3\u008d\u00cd\u0085/\u0097\u000f\u00ac.\u001d\u00d0\u00b2\u00daME\u001f0{\u00bc\u00ffN7\u00cd_6 R\u00a1fFC\u00d6g\u00d0\ExtraTab\u00d0\u0007f\u00ddT\u00c9#<\u00d3\u00f3\u000e\u00db|\u00ff\u00f9\u00c2Y@\u00f12\u00eer(\u00fe\u0089U\u00e6\u0003\u00edgxb7\u00f9 \u0086\u0016\u00e5!9-\u00a4\u0002\u00bf\u00f9:\u00ec\u009bK\u0003\f^~<\u00c6\u00da\u00b14:\u00b9\u007f \u00e2 \u00b0A\u00daG\u00b0\u00c9\u0097\u0081\u0082\u0091\u001f\u00ea\u008f\u00b5{k\u00fc\u00cdP\u0097\u00bc\u00a1I}:7\u0014\u001aJ\u00b8\"l(\u0081m9\u00b02}\u00fei\u00e0\u009f'[:\u0086\u000et\u00b5\"\u00daf\u00f8H\u0090\r?0!?e\u0088_\u00bc\u0095\u008a\u00ael\u00bb\u0015%\u00d6 h\u00e2\u001c;\u00bb\f<\u00c3\u00c6\u00a0n]\u00acaX\u00d2\u00d4\u00c6\u0011\u001aJ\u0017\u00bb\u009c[;\u00ab\u00fa\u00c3\u0082\u00f86 \u00beD\u0082\u00b0k\u00bbf\u0098\u00a7h\u00ef\u001e\u0012\u00b9\u00fc\u00b0T\u00f4\u00d4\u00bd\u00ff>\nF\u00ce\u00ed\u008cM\u00a0.#=(\u00d2n\u000f\u00c7\u00a42\nT\u00a8\u00b7\u0012\u00ce\u0016\u00ae\u008e`\u00ef\u0005Db\u0011p7\u0091\u00d4e\u00d8nN\u00ee=\u00abi\u00a3\u00c7[T\u00c39%(\u0010X\u008d\u0085\u00b6\u00ec\u0084z\u00d6%A\u00f2ipl\u0005\u00e7x\u0016\u00eaw\u00f5\u00f1\u00f2\u00fbn\u00d4\u0091x\u009aNK/\u00ce\u00fbP\u0099\u00db\u00ca\u00ca\u0018\u0015\u00e0\u0080\u0005n9\u0088\u009b\u00f7\u00dd\u00cc\u0083\u00d6X\u0000\u00c3\u0004\u00ed\u00f8\u00e2>\u00eb`l\u0018\u008c\u00d2\u00c9O\u008d\u00f6]\u00c7\u007fuL\u0012\u00cd\u00d1,\u0011?\u001ds\u00dbZ\\ \u00d7(\u00e8\u0098r\u0081m\u00fe\u00a16i\u0087\u00a0\u00863Q?\u00ec$p\u009d\u00adV\u009a\u00ff/,j\u0092\u00b1D\u00af\u00abrM\u00ba\u0096A\"C\u00eb~(\u00fc\u0096\u001c\u00fa\u00e3P|\u00fc`\"<\u0099_X\u0012w\u00abw\u00ae\u00c7\u0088\u0018\u00aa1hq;\u00e1\u00801i\u00ced`\u00f4W\u00f2\u00d0\u0097A(S${4\u00abl\u00af\u00ce3\u0088xM\u008c\u0018D\u00d7\u0010+\u0091w\u0014\u001c\u00a6\u00c9c\u00e65C\r\u00c4\u007f\u0002\u00e8t\u001a\u0013\u00c4\u0003\u00f4\u0018\u0010,\u001fT\u00b1\u00f6_\u00faA\u00ff\u00f2\u00e4\u00c9\u00da(]\u0001\u0018J\u00de\u00d0\u00a9\u001ai\u008f\u00c7e\u00a8\r#\u0010\u008b\u0098\u00ef\u00c5\u0080\u000e\u00ed\u00e4F\u0015\u00cd(\u0089\u0098\u00b2_i\u00b8\u000fF\u0007}\u00fa\u00b0\u00ea\u00bb`\u001fW\u009c.\u00dd\u00a9\u00c1\u00c7\t\u00d73\u0005EC{\u0007\u00f9\u00e7\u00e6\u0010M\u00d5\u001ak\u0085(x>\u00ce \\\u008c|&,\u001a&a\u0000\u00cf#OBFSTR\u00e7}\f\u001a+-8\u0080\u009cn\u00cf#\u00ef\u00a3\u00a5\u00bf\u00fb\u0091\u00abx\u00da?;(R|C\u001f\u0093m\u00db\u0004\u008b~F\u009e\u00fa\u009f\u001b\u00b7\u0090\u007f\u00f5\u00d7Yz\u001e(c\u0096\u00d4Gz\u00a2&$\u00104\u00ac\f\u00a4\u00cb\u00fc?";
                        var19_6 = "\u00ef1\u008c\u00d43\u00e7B?\u00b4&m!\u001f\u0082Y\u00fa%Iv\u0013\u00813PK \f\u00b3\u00cb\u009e\u00d8\u00dd\u00f3\u0001\u00b0Xf)X\u00be68\u001a\u00fd\u008bs\u00963I\u0082\u00d41\u000bE\u00c0,\u00cc\u00b0(\u0010U\u00fa\u00ecgG\u00d4\u009f\u00c36V\u00db|\u00ed \u00e6\u00a5\u000e\u0094\u00f7 -\u00dcs\u00de\u00ea3\u00d2g\u00fc\u0007\t\u00f1\u00c2T\u0085\u00d6\rj\u0018\u0018`\u00a41\u0082\u00d192\u00b5\u00b9U\u0092\u00fal\u00cc\u00a8\nqv\u0010\u0086\u00d6\u00ed\u00e2s(f_YP\u00b8\u0091T\u00d73\u009b\u00a9B\u00d6\u00f1\u0004\u00d3\u0003?\u00be\u001dP7VY\u0091\u0019\u0081\u00d9\u00b3\u00ce\u008b\u00c3\u00bf\u00eb0~rdEe0X\u0018'\n\u00f0\u00a9\u00bd\u00f4\u0096Q\u00ea\u00e5f\u00c7\u00fa\"\u00d4\u007f\u0000\u0092\u00f5(#\u001c\u00eb\u00b2V\u009a;zRIyJ\u0016uF~\u001acu\u00b1yW\u0098\u0013\u00c7+\u0018\u00da=]6D\u00b0^\u00a0\u0005\u0087R\u008a\u00a6\u00b7\u00bdym\u00ab\u0091\u0011T\u00ad\u009e\u00a8 \u00e8\"\u00c0\u00bd\u00f48\t\u0092\u00f9`\u0088g:d<8\u00f0\u0019\u00bb^P\u00f8\nX\u00d7u\u00dfK\u00e4\u0006\r\u0093(,\u008d\t\u0010\u00d6a\u0012\u00efj\u00eb\u00cfF\u00a7*\u0006^z\u00f7\u00f7\u00c8\f\u0012[\u0013r\u0098\u00cf\u00a8zl\u00f9\u00c5\u000eW\u00ce\u00c0\u0097-98 \u00ab\u00f9{q(j\u00e5\u00d9\r\u00ab\t\u001a\u00b42\u00e0\u00d1\u00e2k\u00fd\u0091X\u0090\u0003\u00dfZ\u008fR\u00b6\u00d16\u00ad^(\u00daOTZ\u00ebs\u007feA\u00bd\u00f5\u00cd\u00af\u00b4\u00a6\u00d3\u008d\u00cd\u0085/\u0097\u000f\u00ac.\u001d\u00d0\u00b2\u00daME\u001f0{\u00bc\u00ffN7\u00cd_6 R\u00a1fFC\u00d6g\u00d0\ExtraTab\u00d0\u0007f\u00ddT\u00c9#<\u00d3\u00f3\u000e\u00db|\u00ff\u00f9\u00c2Y@\u00f12\u00eer(\u00fe\u0089U\u00e6\u0003\u00edgxb7\u00f9 \u0086\u0016\u00e5!9-\u00a4\u0002\u00bf\u00f9:\u00ec\u009bK\u0003\f^~<\u00c6\u00da\u00b14:\u00b9\u007f \u00e2 \u00b0A\u00daG\u00b0\u00c9\u0097\u0081\u0082\u0091\u001f\u00ea\u008f\u00b5{k\u00fc\u00cdP\u0097\u00bc\u00a1I}:7\u0014\u001aJ\u00b8\"l(\u0081m9\u00b02}\u00fei\u00e0\u009f'[:\u0086\u000et\u00b5\"\u00daf\u00f8H\u0090\r?0!?e\u0088_\u00bc\u0095\u008a\u00ael\u00bb\u0015%\u00d6 h\u00e2\u001c;\u00bb\f<\u00c3\u00c6\u00a0n]\u00acaX\u00d2\u00d4\u00c6\u0011\u001aJ\u0017\u00bb\u009c[;\u00ab\u00fa\u00c3\u0082\u00f86 \u00beD\u0082\u00b0k\u00bbf\u0098\u00a7h\u00ef\u001e\u0012\u00b9\u00fc\u00b0T\u00f4\u00d4\u00bd\u00ff>\nF\u00ce\u00ed\u008cM\u00a0.#=(\u00d2n\u000f\u00c7\u00a42\nT\u00a8\u00b7\u0012\u00ce\u0016\u00ae\u008e`\u00ef\u0005Db\u0011p7\u0091\u00d4e\u00d8nN\u00ee=\u00abi\u00a3\u00c7[T\u00c39%(\u0010X\u008d\u0085\u00b6\u00ec\u0084z\u00d6%A\u00f2ipl\u0005\u00e7x\u0016\u00eaw\u00f5\u00f1\u00f2\u00fbn\u00d4\u0091x\u009aNK/\u00ce\u00fbP\u0099\u00db\u00ca\u00ca\u0018\u0015\u00e0\u0080\u0005n9\u0088\u009b\u00f7\u00dd\u00cc\u0083\u00d6X\u0000\u00c3\u0004\u00ed\u00f8\u00e2>\u00eb`l\u0018\u008c\u00d2\u00c9O\u008d\u00f6]\u00c7\u007fuL\u0012\u00cd\u00d1,\u0011?\u001ds\u00dbZ\\ \u00d7(\u00e8\u0098r\u0081m\u00fe\u00a16i\u0087\u00a0\u00863Q?\u00ec$p\u009d\u00adV\u009a\u00ff/,j\u0092\u00b1D\u00af\u00abrM\u00ba\u0096A\"C\u00eb~(\u00fc\u0096\u001c\u00fa\u00e3P|\u00fc`\"<\u0099_X\u0012w\u00abw\u00ae\u00c7\u0088\u0018\u00aa1hq;\u00e1\u00801i\u00ced`\u00f4W\u00f2\u00d0\u0097A(S${4\u00abl\u00af\u00ce3\u0088xM\u008c\u0018D\u00d7\u0010+\u0091w\u0014\u001c\u00a6\u00c9c\u00e65C\r\u00c4\u007f\u0002\u00e8t\u001a\u0013\u00c4\u0003\u00f4\u0018\u0010,\u001fT\u00b1\u00f6_\u00faA\u00ff\u00f2\u00e4\u00c9\u00da(]\u0001\u0018J\u00de\u00d0\u00a9\u001ai\u008f\u00c7e\u00a8\r#\u0010\u008b\u0098\u00ef\u00c5\u0080\u000e\u00ed\u00e4F\u0015\u00cd(\u0089\u0098\u00b2_i\u00b8\u000fF\u0007}\u00fa\u00b0\u00ea\u00bb`\u001fW\u009c.\u00dd\u00a9\u00c1\u00c7\t\u00d73\u0005EC{\u0007\u00f9\u00e7\u00e6\u0010M\u00d5\u001ak\u0085(x>\u00ce \\\u008c|&,\u001a&a\u0000\u00cf#OBFSTR\u00e7}\f\u001a+-8\u0080\u009cn\u00cf#\u00ef\u00a3\u00a5\u00bf\u00fb\u0091\u00abx\u00da?;(R|C\u001f\u0093m\u00db\u0004\u008b~F\u009e\u00fa\u009f\u001b\u00b7\u0090\u007f\u00f5\u00d7Yz\u001e(c\u0096\u00d4Gz\u00a2&$\u00104\u00ac\f\u00a4\u00cb\u00fc?".length();
                        var16_7 = 24;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = CrystalConfigState.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00c4\u00ce\u00af\u001c\u0081\u00af\u00b0,\u00c4*\u00a5\u00819 T\u0012z\u0012\u0088\t\u00dc\u00e1\u00fe\u00d86y\u00c6\u0087t\u00d0\u00ce\u00f8\u0010\u0090\u00a2\u00e7\u00f8\u00aa\u0019\u00d2C\u00c6E\u00c9;\u00e0\u00cfa_";
                            var19_6 = "\u00c4\u00ce\u00af\u001c\u0081\u00af\u00b0,\u00c4*\u00a5\u00819 T\u0012z\u0012\u0088\t\u00dc\u00e1\u00fe\u00d86y\u00c6\u0087t\u00d0\u00ce\u00f8\u0010\u0090\u00a2\u00e7\u00f8\u00aa\u0019\u00d2C\u00c6E\u00c9;\u00e0\u00cfa_".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = CrystalConfigState.a(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                    switch (EnumHolder136) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl51:
                        // 1 sources

                        ** continue;
                    }
                }
                CrystalConfigState.c = var20_3;
                CrystalConfigState.d = new String[31];
                CrystalConfigState.j = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[24];
                var3_13 = 0;
                var4_14 = "\u0014nhr\u0098\u00d0\u00fb\u00b0\u00bb4Es\u00db\u00cd\u0093\u001f\u0010'\u0000\u00fa\u00a0\u00e1\u0005\u0091xR\u00aa\u00c7@%\u009a=\u00f93-\u009b\u00c8,\u00d6\u0082\u008d\f7\u00e3\u00c7\u00dd\u00f2\u00e91_8\u0082\u00ff\u00d9<V\f\u0081\u008f\u00d7:=\u00cc\u0016\u00b7x\u00b8/\u0001\u0094#\u00ad\u00b8\u00d7\u00ce\u0010\u00ffT\u00111\u00f6\u00b3e\u00c3j\u00eaI&\u00ac\u0095\t*\u0016\u00fa\u00dbf\u0093\u0096\u00b4>T 'C`\u00d8$\u00af\u001eq\u001c\tma\u00fca\u00f5\u00ea\u00ef8R\u00b9\u0000\u0095o\u00eft\u0098\u00f1{\u00842\u00b3\u0099[\u0087q\u00b3W\u00f1\u008d\u00c3\u0016\u009flG\u00faV(l\u00d4u\u00f8\u009ef)\u00f4\u00f94\u007f\u001b\u00ec\u0099\r1\u00e0o60\u00f9\u0000m\u00d9/\u00fc\u00ea";
                var5_15 = "\u0014nhr\u0098\u00d0\u00fb\u00b0\u00bb4Es\u00db\u00cd\u0093\u001f\u0010'\u0000\u00fa\u00a0\u00e1\u0005\u0091xR\u00aa\u00c7@%\u009a=\u00f93-\u009b\u00c8,\u00d6\u0082\u008d\f7\u00e3\u00c7\u00dd\u00f2\u00e91_8\u0082\u00ff\u00d9<V\f\u0081\u008f\u00d7:=\u00cc\u0016\u00b7x\u00b8/\u0001\u0094#\u00ad\u00b8\u00d7\u00ce\u0010\u00ffT\u00111\u00f6\u00b3e\u00c3j\u00eaI&\u00ac\u0095\t*\u0016\u00fa\u00dbf\u0093\u0096\u00b4>T 'C`\u00d8$\u00af\u001eq\u001c\tma\u00fca\u00f5\u00ea\u00ef8R\u00b9\u0000\u0095o\u00eft\u0098\u00f1{\u00842\u00b3\u0099[\u0087q\u00b3W\u00f1\u008d\u00c3\u0016\u009flG\u00faV(l\u00d4u\u00f8\u009ef)\u00f4\u00f94\u007f\u001b\u00ec\u0099\r1\u00e0o60\u00f9\u0000m\u00d9/\u00fc\u00ea".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00f4\u00d3\u0095\u00b4\u00d9V0\u008a4m\u00dc\u001f\u0099v\u009b}";
                    var5_15 = "\u00f4\u00d3\u0095\u00b4\u00d9V0\u008a4m\u00dc\u001f\u0099v\u009b}".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl104:
                // 1 sources

                ** continue;
            }
        }
        CrystalConfigState.f = var6_12;
        CrystalConfigState.g = new Integer[24];
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x715D;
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
                throw new RuntimeException("su/catlean/CrystalConfigState", exception);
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
            CrystalConfigState.d[n11] = CrystalConfigState.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = CrystalConfigState.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/CrystalConfigState" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x778C;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/CrystalConfigState", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            CrystalConfigState.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = CrystalConfigState.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/CrystalConfigState" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CrystalConfigState.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CrystalConfigState.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

