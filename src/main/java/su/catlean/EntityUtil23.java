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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import net.minecraft.block.AirBlock;
import net.minecraft.block.FluidBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import su.catlean.MovementEngine;
import su.catlean.Internal17;
import su.catlean.KeyCombiner;
import su.catlean.Aura;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.AcGb7;

public final class EntityUtil23
implements Internal17 {
    @NotNull
    public static final EntityUtil23 V;
    private static int y;
    private static int K;
    private static int T;
    private static String A;
    private static final long a;
    private static final String b;
    private static final long[] c;
    private static final Integer[] d;
    private static final Map e;

    private EntityUtil23() {
    }

    public final int Z() {
        return y;
    }

    public final void p(int n10) {
        y = n10;
    }

    public final int o() {
        return K;
    }

    public final void Z(int n10) {
        K = n10;
    }

    public final int d() {
        return T;
    }

    public final void f(int n10) {
        T = n10;
    }

    @Override
    public void b(long l10) {
    }

    @Override
    public void r(long a10, @NotNull Rotation rotation) {
        int n10;
        CallSite callSite;
        block7: {
            long l10;
            block8: {
                long l11 = a10;
                long l12 = l11 ^ 0x70C06A22F8A3L;
                int n11 = (int)(l12 >>> 32);
                int n12 = (int)(l12 << 32 >>> 48);
                int n13 = (int)(l12 << 48 >>> 48);
                l10 = l11 ^ 0x29850A0FB631L;
                long l13 = l11 ^ 0x3C43B857A7F6L;
                long l14 = l11 ^ 0x2DAAC95CA800L;
                Intrinsics.checkNotNullParameter(rotation, b);
                int n14 = (int)(20.0f / (float)Aura.B.t(l14)) - 1;
                int n15 = (int)(20.0f / (float)Aura.B.h(n11, (char)n12, (char)n13)) - 1;
                int n16 = Math.min(n14, n15);
                callSite = ReflectionInterop.a("A", (long)3744178117275910009L, (long)a10);
                int n17 = Math.max(n14, n15);
                int n18 = T;
                try {
                    try {
                        T = n18 + 1;
                        n10 = Aura.B.hO(l13);
                        if (callSite == null) break block7;
                        if (n10 == 0) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = RangesKt.coerceIn((int)((double)RangesKt.random(new IntRange(n16, n17), (Random)Random.Default) + Math.sin((double)(Mc.Z() % (long)EntityUtil23.a("b", (int)4152, (long)(0x2D537AA10934C94CL ^ a10))) / 100.0 * (double)WatermarkWidget * Math.PI) * 1.5 + 1.5), n16, n17);
                    break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n10 = this.U(l10);
        }
        try {
            K = y = (int)n10;
            if (a10 > 0L && callSite == null) {
                ReflectionInterop.a("A", (Object)new int[5], (long)3615980320496415125L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Override
    public void v(int n10, int n11, int n12) {
        int n13 = y;
        y = n13 + -1;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final boolean w(long a, int offset) {
        block14: {
            block13: {
                block11: {
                    EnumHolder135 = a = EntityUtil23.a ^ a;
                    Proxy = EnumHolder135 ^ 18636976172822L;
                    var4_3 = (int)(Proxy >>> 32);
                    var5_4 = (int)(Proxy << 32 >>> 48);
                    var6_5 = (int)(Proxy << 48 >>> 48);
                    var7_6 = EnumHolder135 ^ 100528279366646L;
                    var9_7 = ReflectionInterop.a("A", (long)4608758038964433785L, (long)a);
                    try {
                        block12: {
                            try {
                                try {
                                    try {
                                        ShaderManager = this.J(var4_3, (short)var5_4, offset, (short)var6_5);
                                        if (var9_7 == null) break block11;
                                        if (ShaderManager) break block12;
                                    }
                                    catch (NumberFormatException Internal36) {
                                        throw new NumberFormatException();
                                    }
                                    ShaderManager = Aura.B.hO(var7_6);
                                    ReflectionUtil156 = var9_7;
                                    if (a > 0L) {
                                        if (ReflectionUtil156 == null) break block11;
                                    }
                                    ** GOTO lbl48
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw new NumberFormatException();
                                }
                                if (!ShaderManager) break block13;
                            }
                            catch (NumberFormatException EnumHolder137) {
                                throw new NumberFormatException();
                            }
                        }
                        ShaderManager = EntityUtil23.y - offset;
                    }
                    catch (NumberFormatException ReflectionUtil157) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    ReflectionUtil156 = var9_7;
lbl48:
                    // WatermarkWidget sources

                    if (ReflectionUtil156 == null) break block14;
                    if (ShaderManager > false) break block13;
                }
                catch (NumberFormatException RenderUtil08) {
                    throw new NumberFormatException();
                }
                ShaderManager = true;
                break block14;
            }
            ShaderManager = false;
        }
        return ShaderManager;
    }

    public static boolean A(EntityUtil23 mk2, int n10, int n11, Object object, long l10) {
        boolean bl2;
        block2: {
            long l11;
            block3: {
                l11 = (l10 = a ^ l10) ^ 0x13E535C14D85L;
                CallSite callSite = ReflectionInterop.a("A", (long)8780571685984875862L, (long)l10);
                try {
                    bl2 = n11 & 1;
                    if (callSite == null) break block2;
                    if (!bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 0;
            }
            bl2 = mk2.w(l11, n10);
        }
        return bl2;
    }

    public final boolean x(char c10, long l10) {
        int n10;
        block8: {
            block7: {
                CallSite callSite;
                block6: {
                    long l11;
                    long l12 = l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ a;
                    long l13 = l12 ^ 0x25E47FDC03D7L;
                    long l14 = l12 ^ 0x3483F75A22EDL;
                    callSite = ReflectionInterop.a("A", (long)84068206884769190L, (long)l11);
                    try {
                        try {
                            n10 = EntityUtil23.f(this, 0, 1, l14, null);
                            if (callSite == null) break block6;
                            if (n10 == 0) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        double d10 = (double)Mc.f(l13).getAttackCooldownProgress(0.5f) - 0.93;
                        n10 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (callSite == null) break block8;
                    if (n10 <= 0) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 1;
                break block8;
            }
            n10 = 0;
        }
        return n10 != 0;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final boolean J(int var1Fixall, short var2_2, int var3_3, short var4_4) {
        block127: {
            block128: {
                block136: {
                    block137: {
                        block133: {
                            block135: {
                                block134: {
                                    block132: {
                                        block130: {
                                            block131: {
                                                block129: {
                                                    block120: {
                                                        block121: {
                                                            block122: {
                                                                block126: {
                                                                    block123: {
                                                                        block124: {
                                                                            block118: {
                                                                                block119: {
                                                                                    block117: {
                                                                                        block110: {
                                                                                            block115: {
                                                                                                block114: {
                                                                                                    block116: {
                                                                                                        block113: {
                                                                                                            block111: {
                                                                                                                EnumHolder135 = var5_5 = ((long)var1Fixall << 32 | (long)var2_2 << 48 >>> 32 | (long)var4_4 << 48 >>> 48) ^ EntityUtil23.a;
                                                                                                                Proxy = EnumHolder135 ^ 59451633458177L;
                                                                                                                var7_6 = (int)(Proxy >>> 48);
                                                                                                                var8_7 = (int)(Proxy << 16 >>> 32);
                                                                                                                var9_8 = (int)(Proxy << 48 >>> 48);
                                                                                                                var10_9 = EnumHolder135 ^ 94600882231732L;
                                                                                                                var12_10 = EnumHolder135 ^ 124756970214619L;
                                                                                                                ShaderManager = EnumHolder135 ^ 128210964998503L;
                                                                                                                var14_11 = (int)(ShaderManager >>> 48);
                                                                                                                var15_12 = (int)(ShaderManager << 16 >>> 48);
                                                                                                                var16_13 = (int)(ShaderManager << 32 >>> 32);
                                                                                                                var17_14 = EnumHolder135 ^ 122625795069606L;
                                                                                                                var19_15 = EnumHolder135 ^ 35410818769819L;
                                                                                                                var21_16 = ReflectionInterop.a("A", (long)1966340736129587141L, (long)var5_5);
                                                                                                                try {
                                                                                                                    block112: {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    Internal36 = Mc.f(var10_9).isOnGround();
                                                                                                                                                    if (var21_16 == null) break block110;
                                                                                                                                                    if (Internal36 == 0) {
                                                                                                                                                    }
                                                                                                                                                    ** GOTO lbl139
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException ReflectionUtil156) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                                EnumHolder136 = MovementEngine.v.s();
                                                                                                                                                if (var21_16 == null) break block111;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                            if (var4_4 < 0) break block111;
                                                                                                                                            if (EnumHolder136 > 0.0) break block112;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                        cfr_temp_0 = Mc.f((long)var10_9).getVelocity().y - 0.0031;
                                                                                                                                        Internal36 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                                                                        if (var21_16 == null) break block110;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException RenderUtil08) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                    if (var2_2 >= 0) break block110;
                                                                                                                                    if (Internal36 < 0) {
                                                                                                                                    }
                                                                                                                                    ** GOTO lbl139
                                                                                                                                }
                                                                                                                                catch (NumberFormatException ItemUtil10) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                                Internal36 = var3_3;
                                                                                                                                v10 = var21_16;
                                                                                                                                if (var4_4 > 0) {
                                                                                                                                    if (v10 == null) break block110;
                                                                                                                                }
                                                                                                                                ** GOTO lbl148
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v11) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            if (var4_4 <= 0) break block110;
                                                                                                                            if (Internal36 != 0) {
                                                                                                                            }
                                                                                                                            ** GOTO lbl139
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v12) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    EnumHolder136 = MovementEngine.v.s();
                                                                                                                }
                                                                                                                catch (NumberFormatException v13) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            var23_17 = EnumHolder136;
                                                                                                            try {
                                                                                                                try {
                                                                                                                    cfr_tempFixall = 1.13 - var23_17;
                                                                                                                    Internal36 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                                                    v14 = var21_16;
                                                                                                                    if (var4_4 >= 0) {
                                                                                                                        if (v14 == null) break block113;
                                                                                                                        if (Internal36 > 0) break block114;
                                                                                                                    }
                                                                                                                    ** GOTO lbl117
                                                                                                                }
                                                                                                                catch (NumberFormatException v15) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                cfr_temp_2 = var23_17 - 1.146;
                                                                                                                Internal36 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                                                                            }
                                                                                                            catch (NumberFormatException v16) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                v14 = var21_16;
lbl117:
                                                                                                                // WatermarkWidget sources

                                                                                                                if (v14 == null) break block115;
                                                                                                                if (Internal36 > 0) break block116;
                                                                                                            }
                                                                                                            catch (NumberFormatException v17) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            Internal36 = 1;
                                                                                                            break block115;
                                                                                                        }
                                                                                                        catch (NumberFormatException v18) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    Internal36 = 0;
                                                                                                    break block115;
                                                                                                }
                                                                                                Internal36 = 0;
                                                                                            }
                                                                                            try {
                                                                                                if (var1Fixall <= 0) break block110;
                                                                                                if (Internal36 == 0) break block117;
lbl139:
                                                                                                // 4 sources

                                                                                                Internal36 = Mc.H((short)((short)var14_11), (short)((short)var15_12), (int)var16_13).options.jumpKey.isPressed();
                                                                                            }
                                                                                            catch (NumberFormatException v19) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            v10 = var21_16;
lbl148:
                                                                                            // WatermarkWidget sources

                                                                                            if (v10 == null) break block118;
                                                                                            if (Internal36 != 0) break block119;
                                                                                        }
                                                                                        catch (NumberFormatException v20) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    Internal36 = 1;
                                                                                    break block118;
                                                                                }
                                                                                Internal36 = 0;
                                                                            }
                                                                            var22_20 = Internal36;
                                                                            try {
                                                                                block125: {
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
                                                                                                                            try {
                                                                                                                                v21 = Mc.f(var10_9).isTouchingWater();
                                                                                                                                v22 = var21_16;
                                                                                                                                if (var2_2 < 0) {
                                                                                                                                    if (v22 == null) break block120;
                                                                                                                                    if (v21) break block121;
                                                                                                                                }
                                                                                                                                ** GOTO lbl344
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v23) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            v24 = Mc.f(var10_9).hasStatusEffect(StatusEffects.BLINDNESS);
                                                                                                                            if (var21_16 == null) break block122;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v25) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        if (v24) break block123;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v26) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    v24 = Mc.f(var10_9).hasStatusEffect(StatusEffects.LEVITATION);
                                                                                                                    if (var21_16 == null) break block122;
                                                                                                                }
                                                                                                                catch (NumberFormatException v27) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                if (v24) break block123;
                                                                                                            }
                                                                                                            catch (NumberFormatException v28) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            v24 = Mc.f(var10_9).isSubmergedIn(FluidTags.WATER);
                                                                                                            if (var21_16 == null) break block122;
                                                                                                        }
                                                                                                        catch (NumberFormatException v29) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        if (v24) break block123;
                                                                                                    }
                                                                                                    catch (NumberFormatException v30) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    v24 = Mc.f(var10_9).isInLava();
                                                                                                    v31 = var21_16;
                                                                                                    if (var4_4 > 0) {
                                                                                                        if (v31 == null) break block124;
                                                                                                    }
                                                                                                    ** GOTO lbl270
                                                                                                }
                                                                                                catch (NumberFormatException v32) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                if (var4_4 < 0) break block124;
                                                                                                if (!v24) break block125;
                                                                                            }
                                                                                            catch (NumberFormatException v33) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            v24 = Mc.f(var10_9).isSubmergedIn(FluidTags.LAVA);
                                                                                            if (var21_16 == null) break block122;
                                                                                        }
                                                                                        catch (NumberFormatException v34) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        if (v24) break block123;
                                                                                    }
                                                                                    catch (NumberFormatException v35) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                v24 = AcGb7.s.M((PlayerEntity)Mc.f(var10_9), var19_15);
                                                                            }
                                                                            catch (NumberFormatException v36) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    v31 = var21_16;
lbl270:
                                                                                                    // WatermarkWidget sources

                                                                                                    if (v31 == null) break block122;
                                                                                                    if (v24) break block123;
                                                                                                }
                                                                                                catch (NumberFormatException v37) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                v24 = AcGb7.s.x((PlayerEntity)Mc.f(var10_9), var12_10);
                                                                                                if (var21_16 == null) break block122;
                                                                                            }
                                                                                            catch (NumberFormatException v38) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            if (v24) break block123;
                                                                                        }
                                                                                        catch (NumberFormatException v39) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        v24 = Mc.f(var10_9).isHoldingOntoLadder();
                                                                                        if (var21_16 == null) break block122;
                                                                                    }
                                                                                    catch (NumberFormatException v40) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    if (v24) break block123;
                                                                                }
                                                                                catch (NumberFormatException v41) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v24 = Mc.f((long)var10_9).getAbilities().flying;
                                                                                if (var21_16 == null) break block122;
                                                                            }
                                                                            catch (NumberFormatException v42) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (!v24) break block126;
                                                                        }
                                                                        catch (NumberFormatException v43) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v24 = true;
                                                                    break block122;
                                                                }
                                                                v24 = false;
                                                            }
                                                            var23_18 = v24;
                                                            try {
                                                                try {
                                                                    v44 = var23_18;
                                                                    if (var21_16 == null) break block127;
                                                                    if (v44) break block128;
                                                                }
                                                                catch (NumberFormatException v45) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                return var22_20;
                                                            }
                                                            catch (NumberFormatException v46) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        v21 = Mc.f(var10_9).isSwimming();
                                                    }
                                                    try {
                                                        try {
                                                            v22 = var21_16;
lbl344:
                                                            // WatermarkWidget sources

                                                            if (var2_2 < 0) {
                                                                if (v22 == null) break block129;
                                                                if (!v21) {
                                                                }
                                                                break block130;
                                                            }
                                                            ** GOTO lbl364
                                                        }
                                                        catch (NumberFormatException v47) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v21 = Mc.i((char)var7_6, var8_7, (short)var9_8).getBlockState(BlockPos.ofFloored((Position)((Position)Aura.B.W(var17_14, (Entity)Mc.f(var10_9))))).getBlock() instanceof FluidBlock;
                                                    }
                                                    catch (NumberFormatException v48) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        v22 = var21_16;
lbl364:
                                                        // WatermarkWidget sources

                                                        if (var4_4 > 0) {
                                                            if (v22 == null) break block131;
                                                            if (v21) {
                                                            }
                                                            break block130;
                                                        }
                                                        ** GOTO lbl383
                                                    }
                                                    catch (NumberFormatException v49) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v21 = Mc.i((char)var7_6, var8_7, (short)var9_8).getBlockState(BlockPos.ofFloored((Position)((Position)Aura.B.W(var17_14, (Entity)Mc.f(var10_9)))).up()).getBlock() instanceof AirBlock;
                                                }
                                                catch (NumberFormatException v50) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                v22 = var21_16;
lbl383:
                                                // WatermarkWidget sources

                                                if (v22 == null) break block132;
                                                if (!v21) break block130;
                                            }
                                            catch (NumberFormatException v51) {
                                                throw new NumberFormatException();
                                            }
                                            v21 = true;
                                            break block132;
                                        }
                                        v21 = false;
                                    }
                                    var23_19 = v21;
                                    try {
                                        try {
                                            try {
                                                v52 = var23_19;
                                                if (var21_16 == null) break block133;
                                                if (!v52) break block134;
                                            }
                                            catch (NumberFormatException v53) {
                                                throw new NumberFormatException();
                                            }
                                            v52 = Mc.f((long)var10_9).getAbilities().flying;
                                            if (var21_16 == null) break block133;
                                        }
                                        catch (NumberFormatException v54) {
                                            throw new NumberFormatException();
                                        }
                                        if (!v52) break block135;
                                    }
                                    catch (NumberFormatException v55) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v52 = true;
                                break block133;
                            }
                            v52 = false;
                        }
                        var24_21 = v52;
                        try {
                            try {
                                try {
                                    try {
                                        v44 = Mc.f(var10_9).isSwimming();
                                        if (var21_16 == null) break block136;
                                        if (v44) break block137;
                                    }
                                    catch (NumberFormatException v56) {
                                        throw new NumberFormatException();
                                    }
                                    v44 = Mc.H((short)((short)var14_11), (short)((short)var15_12), (int)var16_13).options.jumpKey.isPressed();
                                    v57 = var21_16;
                                    if (var2_2 < 0) {
                                        if (v57 == null) break block136;
                                    }
                                    ** GOTO lbl466
                                }
                                catch (NumberFormatException v58) {
                                    throw new NumberFormatException();
                                }
                                if (v44) break block137;
                            }
                            catch (NumberFormatException v59) {
                                throw new NumberFormatException();
                            }
                            return true;
                        }
                        catch (NumberFormatException v60) {
                            throw new NumberFormatException();
                        }
                    }
                    v44 = var24_21;
                }
                try {
                    try {
                        v57 = var21_16;
lbl466:
                        // WatermarkWidget sources

                        if (v57 == null) break block127;
                        if (v44) break block128;
                    }
                    catch (NumberFormatException v61) {
                        throw new NumberFormatException();
                    }
                    return var22_20;
                }
                catch (NumberFormatException v62) {
                    throw new NumberFormatException();
                }
            }
            v44 = true;
        }
        return v44;
    }

    static boolean f(EntityUtil23 mk2, int n10, int n11, long l10, Object object) {
        boolean bl2;
        block2: {
            int n12;
            int n13;
            int n14;
            block3: {
                long l11 = (l10 = a ^ l10) ^ 0x476E737D388EL;
                n14 = (int)(l11 >>> 32);
                n13 = (int)(l11 << 32 >>> 48);
                n12 = (int)(l11 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)2913211693072278753L, (long)l10);
                try {
                    bl2 = n11 & 1;
                    if (callSite == null) break block2;
                    if (!bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = 0;
            }
            bl2 = mk2.J(n14, (short)n13, n10, (short)n12);
        }
        return bl2;
    }

    /*
     * Exception decompiling
     */
    private final int U(long var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [20[TRYBLOCK]], but top level block is 32[SWITCH]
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
     */
    static {
        block12: {
            block11: {
                block13: {
                    EntityUtil23.a = KeyCombiner.a(4547354655141679403L, 8905303356940807336L, MethodHandles.lookup().lookupClass()).a(113103518635935L);
                    var14 = EntityUtil23.a ^ 52489204387144L;
                    if ("r8rjlb" == null) {
                        ReflectionInterop.a("A", "r8rjlb", (long)-4106858014115111733L, (long)var14);
                    }
                    var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var14 >>> 56);
                    for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var12_2] = (byte)(var14 << var12_2 * 8 >>> 56);
                    }
                    break block13;
lbl17:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var13_3 = var11Fixall.doFinal("\u00acE\u00f50P[\u00d2h`\u009c\u00fa\u00efR\u00f6~\u000b".getBytes("ISO-8859-1"));
                ** while (true)
                EntityUtil23.b = EntityUtil23.a(var13_3).intern();
                EntityUtil23.e = new HashMap<K, V>(13);
                var0_4 = Cipher.getInstance("DES/CBC/NoPadding");
                Internal36 = SecretKeyFactory.getInstance("DES");
                ReflectionUtil156 = new byte[8];
                EnumHolder136 = ReflectionUtil156;
                ReflectionUtil156[0] = (byte)(var14 >>> 56);
                for (var1_5 = 1; var1_5 < 8; ++var1_5) {
                    EnumHolder136 = EnumHolder136;
                    EnumHolder136[var1_5] = (byte)(var14 << var1_5 * 8 >>> 56);
                }
                var0_4.init(WatermarkWidget, (Key)Internal36.generateSecret(new DESKeySpec(EnumHolder136)), new IvParameterSpec(new byte[8]));
                var6_6 = new long[9];
                var3_7 = 0;
                var4_8 = "g\u00b8NJ\u00f1\u00c0+\"\u0011u\u00d3\u00ee \u001c\u00e3h\u0010\u00b1\u00d5k\u00f4\u0013\u00ca\u00bb\u00fa\u0000&Y@/S\u00daA\u00f6\u00be\u0084t\u0082\u008b7|f\u00c3~|\u008emk\u0000C\u0099[\u009e\u00adM\u008c";
                var5_9 = "g\u00b8NJ\u00f1\u00c0+\"\u0011u\u00d3\u00ee \u001c\u00e3h\u0010\u00b1\u00d5k\u00f4\u0013\u00ca\u00bb\u00fa\u0000&Y@/S\u00daA\u00f6\u00be\u0084t\u0082\u008b7|f\u00c3~|\u008emk\u0000C\u0099[\u009e\u00adM\u008c".length();
                var2_10 = 0;
                while (true) {
                    var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                    EnumHolder137 = var6_6;
                    ReflectionUtil157 = var3_7++;
                    RenderUtil08 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[WatermarkWidget] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                    ItemUtil10 = -1;
                    break block11;
                    break;
                }
lbl48:
                // 1 sources

                while (true) {
                    EnumHolder137[ReflectionUtil157] = v10;
                    if (var2_10 < var5_9) ** continue;
                    var4_8 = "M\u00ba&\u009f\u00fe\u009bl\u00dc\u00a6\u008e\u00c7E\u008b\u000b4`";
                    var5_9 = "M\u00ba&\u009f\u00fe\u009bl\u00dc\u00a6\u008e\u00c7E\u008b\u000b4`".length();
                    var2_10 = 0;
                    while (true) {
                        var7_11 = var4_8.substring(var2_10, var2_10 += 8).getBytes("ISO-8859-1");
                        EnumHolder137 = var6_6;
                        ReflectionUtil157 = var3_7++;
                        RenderUtil08 = ((long)var7_11[0] & 255L) << 56 | ((long)var7_11[1] & 255L) << 48 | ((long)var7_11[WatermarkWidget] & 255L) << 40 | ((long)var7_11[3] & 255L) << 32 | ((long)var7_11[4] & 255L) << 24 | ((long)var7_11[5] & 255L) << 16 | ((long)var7_11[6] & 255L) << 8 | (long)var7_11[7] & 255L;
                        ItemUtil10 = 0;
                        break block11;
                        break;
                    }
                    break;
                }
lbl61:
                // 1 sources

                while (true) {
                    EnumHolder137[ReflectionUtil157] = v10;
                    if (var2_10 < var5_9) ** continue;
                    break block12;
                    break;
                }
            }
            var8_12 = RenderUtil08;
            var10_13 = var0_4.doFinal(new byte[]{(byte)(var8_12 >>> 56), (byte)(var8_12 >>> 48), (byte)(var8_12 >>> 40), (byte)(var8_12 >>> 32), (byte)(var8_12 >>> 24), (byte)(var8_12 >>> 16), (byte)(var8_12 >>> 8), (byte)var8_12});
            v10 = ((long)var10_13[0] & 255L) << 56 | ((long)var10_13[1] & 255L) << 48 | ((long)var10_13[WatermarkWidget] & 255L) << 40 | ((long)var10_13[3] & 255L) << 32 | ((long)var10_13[4] & 255L) << 24 | ((long)var10_13[5] & 255L) << 16 | ((long)var10_13[6] & 255L) << 8 | (long)var10_13[7] & 255L;
            switch (ItemUtil10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl74:
                // 1 sources

                ** continue;
            }
        }
        EntityUtil23.c = var6_6;
        EntityUtil23.d = new Integer[9];
        EntityUtil23.V = new EntityUtil23();
    }

    public static void c(String string) {
        A = string;
    }

    public static String S() {
        return A;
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

    private static int a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6A71;
        if (d[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = c[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])e.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EntityUtil23", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil23.d[n11] = n12;
        }
        return d[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil23.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/EntityUtil23" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil23.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

