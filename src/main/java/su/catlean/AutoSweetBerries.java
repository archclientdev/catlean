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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.GrassBlock;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.EnumHolder37;
import su.catlean.EntityUtil19;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.AutoActionBase;
import su.catlean.AutoCrystal;
import su.catlean.Aura;
import su.catlean.EnumHolder97;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder113;
import su.catlean.Mc;
import su.catlean.EntityUtil27;
import su.catlean.ServerPlayers;
import su.catlean.EnumHolder135;
import su.catlean.AcGb7;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AutoSweetBerries
extends AutoActionBase {
    @NotNull
    public static final AutoSweetBerries P;
    static final KProperty[] k;
    @NotNull
    private static final LambdaFn41 Q;
    @NotNull
    private static final BooleanSetting c;
    private static final long e;
    private static final String[] m;
    private static final String[] q;
    private static final Map s;
    private static final long[] y;
    private static final Integer[] z;
    private static final Map A;

    private AutoSweetBerries(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x1B18F7A46CA7L;
        long cfr_ignored_0 = 0x3A4891610CE24019L ^ l10;
        long cfr_ignoredFixall = 0x1CBD893894ACF98L ^ l10;
        super("auto-sweet-berries", l11, CategoryRegistry.Q(), 0, false, 12, null);
    }

    private final EnumHolder97 i(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x2D1F1D00A344L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder97)((Object)Q.k((short)n10, this, k[0], (short)n11, n12));
    }

    private final void m(long l10, EnumHolder97 p42) {
        long l11 = (l10 = e ^ l10) ^ 0x5ED25EE9D8BFL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        Q.P(this, n10, k[0], (short)n11, (Object)p42, (short)n12);
    }

    private final boolean m(long l10) {
        long l11 = (l10 = e ^ l10) ^ 0x1DA5EF276A0CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)c.k((short)n10, this, k[1], (short)n11, n12);
    }

    private final void W(long l10, boolean bl2) {
        long l11 = (l10 = e ^ l10) ^ 0x68D838DE9168L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        c.P(this, n10, k[1], (short)n11, bl2, (short)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void c(PlayerUpdateEvent var1Fixall) {
        block54: {
            block42: {
                block49: {
                    block47: {
                        block48: {
                            block46: {
                                block43: {
                                    block44: {
                                        block45: {
                                            EnumHolder135 = var2_2 = AutoSweetBerries.e ^ 96390028461781L;
                                            Proxy = EnumHolder135 ^ 114748527563708L;
                                            var4_3 = (int)(Proxy >>> 32);
                                            var5_4 = (int)(Proxy << 32 >>> 48);
                                            var6_5 = (int)(Proxy << 48 >>> 48);
                                            var7_6 = EnumHolder135 ^ 79464367019852L;
                                            ShaderManager = EnumHolder135 ^ 82763664670402L;
                                            var9_7 = (int)(ShaderManager >>> 48);
                                            var10_8 = (int)(ShaderManager << 16 >>> 32);
                                            var11_9 = (int)(ShaderManager << 48 >>> 48);
                                            var12_10 = EnumHolder135 ^ 106901788753989L;
                                            var14_11 = EnumHolder135 ^ 74294515402154L;
                                            Internal36 = EnumHolder135 ^ 10774775663524L;
                                            var16_12 = (int)(Internal36 >>> 48);
                                            var17_13 = (int)(Internal36 << 16 >>> 48);
                                            var18_14 = (int)(Internal36 << 32 >>> 32);
                                            ReflectionUtil156 = EnumHolder135 ^ 29593335950426L;
                                            var19_15 = (int)(ReflectionUtil156 >>> 32);
                                            var20_16 = (int)(ReflectionUtil156 << 32 >>> 48);
                                            var21_17 = (int)(ReflectionUtil156 << 48 >>> 48);
                                            var22_18 = EnumHolder135 ^ 18683372881479L;
                                            var24_19 = EnumHolder135 ^ 136270433561745L;
                                            7434351585868411864L ^ var2_2;
                                            var27_20 = ServerPlayers.q(ServerPlayers.c, this.G(var24_19), EnumHolder113.FOV, false, false, 12, null, var22_18);
                                            var26_21 = ReflectionInterop.a("A", (long)8697559711898822120L, (long)var2_2);
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (this.i(var7_6) != EnumHolder97.AUTO) break block42;
                                                                EnumHolder136 = Aura.B.Z(var14_11);
                                                                if (var26_21 != null) break block43;
                                                            }
                                                            catch (NumberFormatException EnumHolder137) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (!EnumHolder136) break block44;
                                                        }
                                                        catch (NumberFormatException ReflectionUtil157) {
                                                            throw new NumberFormatException();
                                                        }
                                                        RenderUtil08 = Aura.B.hL();
                                                        if (var26_21 != null) break block45;
                                                    }
                                                    catch (NumberFormatException ItemUtil10) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (RenderUtil08 == null) break block44;
                                                }
                                                catch (NumberFormatException v10) {
                                                    throw new NumberFormatException();
                                                }
                                                RenderUtil08 = Aura.B.hL();
                                            }
                                            catch (NumberFormatException v11) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            EnumHolder136 = RenderUtil08 instanceof PlayerEntity;
                                            if (var26_21 != null) break block43;
                                            if (!EnumHolder136) break block44;
                                        }
                                        catch (NumberFormatException v12) {
                                            throw new NumberFormatException();
                                        }
                                        v13 = Aura.B.hL();
                                        7529777326053446613L ^ var2_2;
                                        Intrinsics.checkNotNull(v13, "null cannot be cast AutoArmor non-null type net.minecraft.world.entity.player.Player");
                                        var27_20 = (PlayerEntity)v13;
                                    }
                                    try {
                                        v14 = AutoCrystal.V;
                                        if (var26_21 != null) break block46;
                                        EnumHolder136 = v14.Z(var14_11);
                                    }
                                    catch (NumberFormatException v15) {
                                        throw new NumberFormatException();
                                    }
                                }
                                if (!EnumHolder136) break block48;
                                v14 = AutoCrystal.V;
                            }
                            try {
                                v16 = v14.A7();
                                if (var26_21 != null) break block47;
                                if (v16 == null) break block48;
                            }
                            catch (NumberFormatException v17) {
                                throw new NumberFormatException();
                            }
                            v18 = AutoCrystal.V.A7();
                            Intrinsics.checkNotNull(v18);
                            var27_20 = v18;
                        }
                        v16 = var27_20;
                    }
                    try {
                        try {
                            if (v16 != null && !AcGb7.s.j(var4_3, var27_20, (char)var5_4, (short)var6_5)) break block49;
                        }
                        catch (NumberFormatException v19) {
                            throw new NumberFormatException();
                        }
                        return;
                    }
                    catch (NumberFormatException v20) {
                        throw new NumberFormatException();
                    }
                }
                this.s(var27_20, var12_10);
                if (var26_21 == null) break block54;
            }
            for (AbstractClientPlayerEntity var29_23 : Mc.i((char)var9_7, var10_8, (short)var11_9).getPlayers()) {
                block53: {
                    block52: {
                        block51: {
                            block50: {
                                try {
                                    try {
                                        v21 = Intrinsics.areEqual(var29_23, Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).player);
                                        if (var26_21 != null) break block50;
                                        if (v21 == 0) {
                                        }
                                        ** GOTO lbl192
                                    }
                                    catch (NumberFormatException v22) {
                                        throw new NumberFormatException();
                                    }
                                    Intrinsics.checkNotNull(var29_23);
                                    v21 = (int)EntityUtil27.F(var19_15, (short)var20_16, (PlayerEntity)var29_23, var21_17);
                                }
                                catch (NumberFormatException v23) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (var26_21 != null) break block51;
                                    if (v21 == 0) {
                                    }
                                    ** GOTO lbl192
                                }
                                catch (NumberFormatException v24) {
                                    throw new NumberFormatException();
                                }
                                v25 = Mc.H((short)((short)var16_12), (short)((short)var17_13), (int)var18_14).player;
                                Intrinsics.checkNotNull(v25);
                                cfr_temp_0 = var29_23.distanceTo((Entity)v25) - this.G(var24_19);
                                v21 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                            }
                            catch (NumberFormatException v26) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (var26_21 != null) break block52;
                                if (v21 <= 0) {
                                }
                                ** GOTO lbl192
                            }
                            catch (NumberFormatException v27) {
                                throw new NumberFormatException();
                            }
                            v21 = (int)AcGb7.s.j(var4_3, (PlayerEntity)var29_23, (char)var5_4, (short)var6_5);
                        }
                        catch (NumberFormatException v28) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (v21 == 0) break block53;
lbl192:
                        // 4 sources

                        if (var26_21 == null) continue;
                    }
                    catch (NumberFormatException v29) {
                        throw new NumberFormatException();
                    }
                }
                this.s((PlayerEntity)var29_23, var12_10);
                if (var26_21 == null) continue;
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void s(PlayerEntity var1Fixall, long var2_2) {
        block50: {
            block51: {
                block48: {
                    block49: {
                        block46: {
                            EnumHolder135 = var2_2 = AutoSweetBerries.e ^ var2_2;
                            Proxy = EnumHolder135 ^ 43240225915183L;
                            var4_3 = (int)(Proxy >>> 48);
                            var5_4 = (int)(Proxy << 16 >>> 32);
                            var6_5 = (int)(Proxy << 48 >>> 48);
                            ShaderManager = EnumHolder135 ^ 115180414386932L;
                            var7_6 = (int)(ShaderManager >>> 56);
                            var8_7 = ShaderManager << 8 >>> 8;
                            Internal36 = EnumHolder135 ^ 111991242257481L;
                            var10_8 = (int)(Internal36 >>> 48);
                            var11_9 = (int)(Internal36 << 16 >>> 48);
                            var12_10 = (int)(Internal36 << 32 >>> 32);
                            ReflectionUtil156 = EnumHolder135 ^ 19458058860414L;
                            var13_11 = (int)(ReflectionUtil156 >>> 32);
                            var14_12 = (int)(ReflectionUtil156 << 32 >>> 56);
                            var15_13 = (int)(ReflectionUtil156 << 40 >>> 40);
                            var16_14 = EnumHolder135 ^ 139391112874888L;
                            var18_15 = EnumHolder135 ^ 22991025136105L;
                            EnumHolder136 = EnumHolder135 ^ 114836769081520L;
                            var20_16 = (int)(EnumHolder136 >>> 32);
                            var21_17 = (int)(EnumHolder136 << 32 >>> 56);
                            var22_18 = (int)(EnumHolder136 << 40 >>> 40);
                            var24_19 = new ArrayList<BlockPos>();
                            var23_20 = ReflectionInterop.a("A", (long)531033809800468997L, (long)var2_2);
                            EnumHolder137 = BlockPos.ofFloored((Position)((Position)EntityUtil19.Y.P(var1Fixall, var13_11, (byte)var14_12, AcGb7.s.d((byte)var7_6, var8_7, var1Fixall), var15_13)));
                            Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)AutoSweetBerries.c("s", (int)17823, (long)(6878485000355266894L ^ var2_2)));
                            var25_21 = EnumHolder137;
                            ReflectionUtil157 = Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(var25_21);
                            Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)AutoSweetBerries.c("s", (int)5933, (long)(7778222061616534520L ^ var2_2)));
                            var26_22 = ReflectionUtil157;
                            RenderUtil08 = Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(var25_21.down());
                            Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)AutoSweetBerries.c("s", (int)153, (long)(1732517785974637646L ^ var2_2)));
                            var27_23 = RenderUtil08;
                            try {
                                block47: {
                                    try {
                                        try {
                                            try {
                                                ItemUtil10 = var27_23.getBlock() instanceof GrassBlock;
                                                if (var23_20 != null) break block46;
                                                if (ItemUtil10) break block47;
                                            }
                                            catch (NumberFormatException v10) {
                                                throw new NumberFormatException();
                                            }
                                            ItemUtil10 = Intrinsics.areEqual(var27_23.getBlock(), Blocks.DIRT);
                                            if (var23_20 != null) break block48;
                                        }
                                        catch (NumberFormatException v11) {
                                            throw new NumberFormatException();
                                        }
                                        if (!ItemUtil10) break block49;
                                    }
                                    catch (NumberFormatException v12) {
                                        throw new NumberFormatException();
                                    }
                                }
                                ItemUtil10 = var26_22.getBlock() instanceof FluidBlock;
                            }
                            catch (NumberFormatException v13) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (var23_20 != null) break block48;
                                        if (ItemUtil10) break block49;
                                    }
                                    catch (NumberFormatException v14) {
                                        throw new NumberFormatException();
                                    }
                                    v15 = Mc.H((short)((short)var10_8), (short)((short)var11_9), (int)var12_10).player;
                                    Intrinsics.checkNotNull(v15);
                                    ItemUtil10 = Intrinsics.areEqual(var25_21, BlockPos.ofFloored((Position)((Position)this.W(var16_14, (Entity)v15))));
                                    v16 = var23_20;
                                    if (var2_2 >= 0L) {
                                        if (v16 != null) break block48;
                                    }
                                    ** GOTO lbl115
                                }
                                catch (NumberFormatException v17) {
                                    throw new NumberFormatException();
                                }
                                if (ItemUtil10) break block49;
                            }
                            catch (NumberFormatException v18) {
                                throw new NumberFormatException();
                            }
                            var24_19.add(var25_21);
                        }
                        catch (NumberFormatException v19) {
                            throw new NumberFormatException();
                        }
                    }
                    ItemUtil10 = this.m(var18_15);
                }
                try {
                    v16 = var23_20;
lbl115:
                    // WatermarkWidget sources

                    if (v16 != null) break block50;
                    if (!ItemUtil10) break block51;
                }
                catch (NumberFormatException v20) {
                    throw new NumberFormatException();
                }
                var29_24 = EnumHolder37.h;
                var30_25 = false;
                var31_27 = var29_24;
                var32_28 = new ArrayList<E>();
                var33_29 = false;
                block38: for (Object v21 : var31_27) lbl-1000:
                // WatermarkWidget sources

                {
                    while (true) {
                        block54: {
                            block53: {
                                block52: {
                                    var35_31 = v21;
                                    var36_32 = (Direction)var35_31;
                                    var37_33 = false;
                                    try {
                                        try {
                                            try {
                                                if (var23_20 != null) break block50;
                                                v22 = var36_32;
                                                v23 = Direction.UP;
                                                if (var2_2 <= 0L || var23_20 != null) break block52;
                                            }
                                            catch (NumberFormatException v24) {
                                                throw new NumberFormatException();
                                            }
                                            if (v22 == v23) break block53;
                                        }
                                        catch (NumberFormatException v25) {
                                            throw new NumberFormatException();
                                        }
                                        v22 = var36_32;
                                        v23 = Direction.DOWN;
                                    }
                                    catch (NumberFormatException v26) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    if (v22 == v23) break block53;
                                    v27 = true;
                                    break block54;
                                }
                                catch (NumberFormatException v28) {
                                    throw new NumberFormatException();
                                }
                            }
                            v27 = false;
                        }
                        if (!v27) continue block38;
                        var32_28.add(var35_31);
                        if (var23_20 == null) continue block38;
                        break;
                    }
                    break;
                }
                v21 = ((List)var32_28).iterator();
                ** while (var2_2 <= 0L)
lbl177:
                // 1 sources

                var28_34 = v21;
                while (var28_34.hasNext()) {
                    block58: {
                        block57: {
                            block55: {
                                block56: {
                                    var29_24 = (Direction)var28_34.next();
                                    Intrinsics.checkNotNullExpressionValue(var25_21.offset((Direction)var29_24), (String)AutoSweetBerries.c("s", (int)2879, (long)(3851796262579703787L ^ var2_2)));
                                    Intrinsics.checkNotNullExpressionValue(Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(var30_26), (String)AutoSweetBerries.c("s", (int)153, (long)(1732517785974637646L ^ var2_2)));
                                    Intrinsics.checkNotNullExpressionValue(Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(var30_26.down()), (String)AutoSweetBerries.c("s", (int)153, (long)(1732517785974637646L ^ var2_2)));
                                    try {
                                        try {
                                            try {
                                                try {
                                                    ItemUtil10 = var32_28.getBlock() instanceof GrassBlock;
                                                    v29 = var23_20;
                                                    if (var2_2 >= 0L) {
                                                        if (v29 != null) break block50;
                                                        v29 = var23_20;
                                                    }
                                                    if (v29 != null) break block55;
                                                }
                                                catch (NumberFormatException v30) {
                                                    throw new NumberFormatException();
                                                }
                                                if (ItemUtil10) break block56;
                                            }
                                            catch (NumberFormatException v31) {
                                                throw new NumberFormatException();
                                            }
                                            v32 = Intrinsics.areEqual(var32_28.getBlock(), Blocks.DIRT);
                                            v33 = var23_20;
                                            if (var2_2 > 0L) {
                                                if (v33 != null) break block55;
                                            }
                                            ** GOTO lbl225
                                        }
                                        catch (NumberFormatException v34) {
                                            throw new NumberFormatException();
                                        }
                                        if (!v32) continue;
                                    }
                                    catch (NumberFormatException v35) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v32 = var31_27.getBlock() instanceof FluidBlock;
                            }
                            try {
                                v33 = var23_20;
lbl225:
                                // WatermarkWidget sources

                                if (var2_2 >= 0L) {
                                    if (v33 != null) break block57;
                                    if (v32) continue;
                                }
                                ** GOTO lbl241
                            }
                            catch (NumberFormatException v36) {
                                throw new NumberFormatException();
                            }
                            v37 = Mc.H((short)((short)var10_8), (short)((short)var11_9), (int)var12_10).player;
                            Intrinsics.checkNotNull(v37);
                            v32 = Intrinsics.areEqual(var30_26, BlockPos.ofFloored((Position)((Position)this.W(var16_14, (Entity)v37))));
                        }
                        try {
                            v33 = var23_20;
lbl241:
                            // WatermarkWidget sources

                            if (v33 != null) break block58;
                            if (v32) continue;
                        }
                        catch (NumberFormatException v38) {
                            throw new NumberFormatException();
                        }
                        v32 = var24_19.add(var30_26);
                    }
                    if (var23_20 == null) continue;
                }
            }
            if (var2_2 > 0L) {
                ItemUtil10 = AutoActionBase.X(this, var24_19, false, var20_16, (byte)var21_17, var22_18, false, null, false, (int)AutoSweetBerries.f("m", (int)29208, (long)(178264474311535790L ^ var2_2)), null);
            }
        }
    }

    @Override
    @NotNull
    protected List W(long l10) {
        return CollectionsKt.listOf(Blocks.SWEET_BERRY_BUSH);
    }

    @Override
    @NotNull
    protected EnumHolder135 c() {
        return EnumHolder135.NONE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        AutoSweetBerries.e = KeyCombiner.a(4907393071767540002L, 3562186962950880990L, MethodHandles.lookup().lookupClass()).a(75222138314599L);
                        EnumHolder135 = var20 = AutoSweetBerries.e ^ 134519300217903L;
                        var22Fixall = EnumHolder135 ^ 122386331710569L;
                        var24_2 = EnumHolder135 ^ 11709150708948L;
                        var26_3 = EnumHolder135 ^ 62211631547175L;
                        AutoSweetBerries.s = new HashMap<K, V>(13);
                        var11_4 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_5 = 1; var12_5 < 8; ++var12_5) {
                            Internal36 = Internal36;
                            Internal36[var12_5] = (byte)(var20 << var12_5 * 8 >>> 56);
                        }
                        var11_4.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_6 = new String[12];
                        var16_7 = 0;
                        var15_8 = "\u009a\u00c4\u00cb\u0089\u0099|?8x+\u0006\u0091\u00a8\u0011|\u00c3\u00e7\u00ee\u00f8\u00e5\u00b6\u000e\u00bfe(!\u00b2`d\u0018\u00fb\u00bc\u001f\u00df(Y\u0007\u0006\u0006\u00ceD\u00d8n\u0003\u00bcN\u00e1-\u00fa\u00c7\u00ff\u00e7B/\u0010\u00d0-\u0003'\u00af\u00bcl\u0015S> B\u00f7lRz\u00cd\u00abe\u00c2q$#.*_VX\u00acp\u009d\u00f5oa\u00afW%\u00ed\u001f\u00cb[\u00b8\t(\u00a1U\u008d\u00e5\u0005\u009e\u00e5h\u008f\u00c7\u00ad\u00e8\u00a7\u00b1x\u00a5\u00b0\u00f2\u0085\u00cb\u0092\u0090\u00f5`j\u0082;%\u00d30\u00b2\u00ef\u0092\u00f3?\t:\u0003\u00e7m\u0018\u00b1\u00fd\u00b5}<\u00b8\u000f,\u00f0\r\u0097\u00ce&\u00cb!Hn\u00bd\u00c3c\u00ec\u00f9\u00be\u009d\u0080\u00c5+\u009e.\u0089\u00c8\u00f1\u001da\u00a2\u008cn\u00d8j\u00abw\u00f3\u00cc\u00c6A\u0082\u00c0D$\u00f8\u00f9\u00a8_rG\u00f3Y\u00c4\u00f8\u00a0\u00f9/\u00d5,\u00aa?\u0015\u00ad_\u00a0\u00cf\u0017\u00a3qC\u00e0\u00151V\u00b5\u0012\u00c8\u0011\u00db\u0004\u00a2}\u0014\u000eN\u0092\u00c49\u0019;\u00ac\u00de\u00049\u00c9\u00a0\u00a3L\u008b\u000f\u00fc\u00ba\u00cf\u0084\u00db\b\u00d0\u00d2\u001f\u0012\u0081#%\u00bc\u0002\u00c9\u00b8\u0094\u00ea\u00ed^\u009e\u00e5c\u00f5\u00a8$/\u0019\u009a'\u00a7+\u00b6\u00c6\u0016\u008f\u00c7=M\u00cc\u00d3j\MessageAppend\u00c4\u00d7\u001b v\u000f\u009f6\u0017\u0083\u00e8\u00d3\u0006N\u009d\u00ef~\u0098\u00f5\u0015\u008ar,!`\u00f5pr\u0006;\u0013\u00b3*\u000e\u0016F a\r$\u00a6U\u00bc\u00bf\n\u0018@@\u00db\u0083]\u001a\u00e0x\u00c0\u00fb\u00e2\u009f.\u00eb\u009bx\u00eb\u001c\u00a7o\"\fM(\u0001\\\u0098\u0013\u00b9\u00df\u0002E\u00c6\u00eae\u00ff\b\u0081\u00b2\b\u00f0\u0091\u0003\u00a9\u00d4\u0093\u001f\u00bc\u00b3\u00f7\u0094N]D\u00a5h\u00eb/\u00f9\u00d4\u0010\u00a42\u0014 \u00a7\u008a#k\u00eei\u00ff\u001e\u00cf\u00acW\u001b\u00ccy\u0080_\u0018_\u00a6\u0087\u00e9|\u00a6\u00c1\u0001\u00f7\u0007\u00b5\u0010E\u00b0\u0082";
                        var17_9 = "\u009a\u00c4\u00cb\u0089\u0099|?8x+\u0006\u0091\u00a8\u0011|\u00c3\u00e7\u00ee\u00f8\u00e5\u00b6\u000e\u00bfe(!\u00b2`d\u0018\u00fb\u00bc\u001f\u00df(Y\u0007\u0006\u0006\u00ceD\u00d8n\u0003\u00bcN\u00e1-\u00fa\u00c7\u00ff\u00e7B/\u0010\u00d0-\u0003'\u00af\u00bcl\u0015S> B\u00f7lRz\u00cd\u00abe\u00c2q$#.*_VX\u00acp\u009d\u00f5oa\u00afW%\u00ed\u001f\u00cb[\u00b8\t(\u00a1U\u008d\u00e5\u0005\u009e\u00e5h\u008f\u00c7\u00ad\u00e8\u00a7\u00b1x\u00a5\u00b0\u00f2\u0085\u00cb\u0092\u0090\u00f5`j\u0082;%\u00d30\u00b2\u00ef\u0092\u00f3?\t:\u0003\u00e7m\u0018\u00b1\u00fd\u00b5}<\u00b8\u000f,\u00f0\r\u0097\u00ce&\u00cb!Hn\u00bd\u00c3c\u00ec\u00f9\u00be\u009d\u0080\u00c5+\u009e.\u0089\u00c8\u00f1\u001da\u00a2\u008cn\u00d8j\u00abw\u00f3\u00cc\u00c6A\u0082\u00c0D$\u00f8\u00f9\u00a8_rG\u00f3Y\u00c4\u00f8\u00a0\u00f9/\u00d5,\u00aa?\u0015\u00ad_\u00a0\u00cf\u0017\u00a3qC\u00e0\u00151V\u00b5\u0012\u00c8\u0011\u00db\u0004\u00a2}\u0014\u000eN\u0092\u00c49\u0019;\u00ac\u00de\u00049\u00c9\u00a0\u00a3L\u008b\u000f\u00fc\u00ba\u00cf\u0084\u00db\b\u00d0\u00d2\u001f\u0012\u0081#%\u00bc\u0002\u00c9\u00b8\u0094\u00ea\u00ed^\u009e\u00e5c\u00f5\u00a8$/\u0019\u009a'\u00a7+\u00b6\u00c6\u0016\u008f\u00c7=M\u00cc\u00d3j\MessageAppend\u00c4\u00d7\u001b v\u000f\u009f6\u0017\u0083\u00e8\u00d3\u0006N\u009d\u00ef~\u0098\u00f5\u0015\u008ar,!`\u00f5pr\u0006;\u0013\u00b3*\u000e\u0016F a\r$\u00a6U\u00bc\u00bf\n\u0018@@\u00db\u0083]\u001a\u00e0x\u00c0\u00fb\u00e2\u009f.\u00eb\u009bx\u00eb\u001c\u00a7o\"\fM(\u0001\\\u0098\u0013\u00b9\u00df\u0002E\u00c6\u00eae\u00ff\b\u0081\u00b2\b\u00f0\u0091\u0003\u00a9\u00d4\u0093\u001f\u00bc\u00b3\u00f7\u0094N]D\u00a5h\u00eb/\u00f9\u00d4\u0010\u00a42\u0014 \u00a7\u008a#k\u00eei\u00ff\u001e\u00cf\u00acW\u001b\u00ccy\u0080_\u0018_\u00a6\u0087\u00e9|\u00a6\u00c1\u0001\u00f7\u0007\u00b5\u0010E\u00b0\u0082".length();
                        var14_10 = 24;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = AutoSweetBerries.c(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\f\u00c7.\u0096P\u0018\u0001\u00dd\u0017v\u00e5~\u0010\u0088HUH%\u00a1Am\u00ee\u00a9\u0012wN\u00a1\u00c2M\u00f6M\u00a8\u009e\u00a3\\\u00b87@\u00d8\u00a38\u00e6f~\u00c2$p \u00c3\u00ab'7\u00c2\u00e6#HUy\u00b4\t}\u00aa4,\u00fbl\u008d\u00a3\u008b\u0004\u00ab\u00a9F\u0084\u0090\u0014\u00d02,\u000e\u00cb\u0084{\u00f7\u00dd\u00b6\u009bKX\u00adLb\u00f7\u0000\u0081\u00f9\u00a6";
                            var17_9 = "\f\u00c7.\u0096P\u0018\u0001\u00dd\u0017v\u00e5~\u0010\u0088HUH%\u00a1Am\u00ee\u00a9\u0012wN\u00a1\u00c2M\u00f6M\u00a8\u009e\u00a3\\\u00b87@\u00d8\u00a38\u00e6f~\u00c2$p \u00c3\u00ab'7\u00c2\u00e6#HUy\u00b4\t}\u00aa4,\u00fbl\u008d\u00a3\u008b\u0004\u00ab\u00a9F\u0084\u0090\u0014\u00d02,\u000e\u00cb\u0084{\u00f7\u00dd\u00b6\u009bKX\u00adLb\u00f7\u0000\u0081\u00f9\u00a6".length();
                            var14_10 = 40;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = AutoSweetBerries.c(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoSweetBerries.m = var18_6;
                AutoSweetBerries.q = new String[12];
                AutoSweetBerries.A = new HashMap<K, V>(13);
                var0_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_14 = 1; var1_14 < 8; ++var1_14) {
                    v10 = v10;
                    v10[var1_14] = (byte)(var20 << var1_14 * 8 >>> 56);
                }
                var0_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_15 = new long[3];
                var3_16 = 0;
                var4_17 = "\u00e7.DL\u00f1\u00e9\u00f2\u0018b\u00dd\u00e1N\u00ebpZ\u00cfZy\u00c7\u0098\u00011\u00ea\u0006";
                var5_18 = "\u00e7.DL\u00f1\u00e9\u00f2\u0018b\u00dd\u00e1N\u00ebpZ\u00cfZy\u00c7\u0098\u00011\u00ea\u0006".length();
                var2_19 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl77:
                // 1 sources

                while (true) {
                    var6_15[v11] = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
                    if (var2_19 < var5_18) ** continue;
                    break block16;
                    break;
                }
            }
            var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
            v11 = var3_16++;
            var8_21 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            ** while (true)
        }
        AutoSweetBerries.y = var6_15;
        AutoSweetBerries.z = new Integer[3];
        var28_23 = new KProperty[WatermarkWidget];
        2527116242380063259L ^ var20;
        5423033149261115709L ^ var20;
        var28_23[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoSweetBerries.class, "targetMode", "getTargetMode()Lsu/catlean/EnumHolder97;", 0));
        8453412265396111444L ^ var20;
        3246650900248049875L ^ var20;
        var28_23[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AutoSweetBerries.class, "directions", "getDirections()Z", 0));
        AutoSweetBerries.k = var28_23;
        AutoSweetBerries.P = new AutoSweetBerries(var22Fixall);
        2504396009983147338L ^ var20;
        129402556666807385L ^ var20;
        AutoSweetBerries.Q = SettingFactory.M((ModuleApi)AutoSweetBerries.P, "target-mode", EnumHolder97.AUTO, null, null, 12, null, var24_2);
        5161857008908382277L ^ var20;
        129402556666807385L ^ var20;
        AutoSweetBerries.c = SettingFactory.R(AutoSweetBerries.P, "directions", false, null, null, 12, var26_3, null);
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String c(byte[] byArray) {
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x246;
        if (q[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])s.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    s.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoSweetBerries", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = m[n11].getBytes("ISO-8859-1");
            AutoSweetBerries.q[n11] = AutoSweetBerries.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return q[n11];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoSweetBerries.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AutoSweetBerries" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5824;
        if (z[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = y[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])A.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    A.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoSweetBerries", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoSweetBerries.z[n11] = n12;
        }
        return z[n11];
    }

    private static int f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoSweetBerries.e(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AutoSweetBerries" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoSweetBerries.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoSweetBerries.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

