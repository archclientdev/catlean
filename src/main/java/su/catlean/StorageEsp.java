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

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.BedBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BrewingStandBlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.DispenserBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.HopperBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.block.entity.TrappedChestBlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.vehicle.ChestMinecartEntity;
import net.minecraft.entity.vehicle.FurnaceMinecartEntity;
import net.minecraft.entity.vehicle.HopperMinecartEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.EnumHolder09;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EntityUtil28;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;
import su.catlean.LambdaFn43;

public final class StorageEsp
extends ModuleBase {
    @NotNull
    public static final StorageEsp A;
    static final KProperty[] W;
    @NotNull
    private static final LambdaFn41 I;
    @NotNull
    private static final BooleanSetting J;
    @NotNull
    private static final BooleanSetting C;
    @NotNull
    private static final LambdaFn43 Q;
    @NotNull
    private static final BooleanSetting S;
    @NotNull
    private static final LambdaFn43 g;
    @NotNull
    private static final BooleanSetting k;
    @NotNull
    private static final LambdaFn43 m;
    @NotNull
    private static final BooleanSetting B;
    @NotNull
    private static final LambdaFn43 U;
    @NotNull
    private static final BooleanSetting f;
    @NotNull
    private static final LambdaFn43 s;
    @NotNull
    private static final BooleanSetting t;
    @NotNull
    private static final LambdaFn43 c;
    @NotNull
    private static final BooleanSetting R;
    @NotNull
    private static final LambdaFn43 K;
    @NotNull
    private static final BooleanSetting M;
    @NotNull
    private static final LambdaFn43 o;
    @NotNull
    private static final BooleanSetting n;
    @NotNull
    private static final LambdaFn43 N;
    @NotNull
    private static final BooleanSetting V;
    @NotNull
    private static final LambdaFn43 y;
    @NotNull
    private static final BooleanSetting P;
    @NotNull
    private static final LambdaFn43 X;
    @NotNull
    private static final BooleanSetting l;
    @NotNull
    private static final LambdaFn43 w;
    @NotNull
    private static final BooleanSetting u;
    @NotNull
    private static final LambdaFn43 z;
    @NotNull
    private static final LambdaFn43 i;
    @NotNull
    private static final BooleanSetting L;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map q;
    private static final long[] r;
    private static final Integer[] v;
    private static final Map x;

    private StorageEsp(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x68440522FB2CL;
        long cfr_ignored_0 = 0x13980F0D9EF28B01L ^ l10;
        super(l11, "storage-esp", CategoryRegistry.W(), null, 4, null);
    }

    @NotNull
    public final EnumHolder09 L(long l10) {
        EnumHolder09 ar2;
        long l11 = (l10 = b ^ l10) ^ 0x3B2A67E05B19L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        CallSite callSite = ReflectionInterop.a("A", (long)-6288875439584473739L, (long)l10);
        try {
            ar2 = (EnumHolder09)((Object)I.k((short)n10, this, W[0], (short)n11, n12));
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[4], (long)-6275622422637876397L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return ar2;
    }

    private final boolean S(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x384B10199E99L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)J.k((short)n10, this, W[1], (short)n11, n12);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x39BEF886E88FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)C.k((short)n10, this, W[WatermarkWidget], (short)n11, n12);
    }

    private final Color I(int n10, short s10, int n11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x7D36DE13E6CAL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Color)Q.k((short)n12, this, W[3], (short)n13, n14);
    }

    private final boolean AutoShear(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x4030A37D4FD1L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)S.k((short)n12, this, W[4], (short)n13, n14);
    }

    private final Color yM(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x423775D0CAE3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)g.k((short)n10, this, W[5], (short)n11, n12);
    }

    private final boolean H(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x793F21697D78L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)k.k((short)n11, this, W[StorageEsp.c("c", (int)30408, (long)(0x7621BEEA33A66D70L ^ l10))], (short)n12, n13);
    }

    private final Color SpeedMine(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5CC4ED4ED124L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)m.k((short)n10, this, W[StorageEsp.c("c", (int)14978, (long)(0xA18F6F4A9610D45L ^ l10))], (short)n11, n12);
    }

    private final boolean f(int n10, int n11, char c10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x68E2D234A1BFL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)B.k((short)n12, this, W[StorageEsp.c("c", (int)19339, (long)(0x7841760867620CDFL ^ l10))], (short)n13, n14);
    }

    private final Color C(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7344F6DA52D9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)U.k((short)n10, this, W[StorageEsp.c("c", (int)3281, (long)(0x6D4D4C2A1D6F38ECL ^ l10))], (short)n11, n12);
    }

    private final boolean A(int n10, int n11, short s10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)s10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x366F3E115219L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)f.k((short)n12, this, W[StorageEsp.c("c", (int)16095, (long)(0x69E6FA001558A1AL ^ l10))], (short)n13, n14);
    }

    private final Color b(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5B0233EE50EDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)s.k((short)n10, this, W[StorageEsp.c("c", (int)22710, (long)(0x6D89C516D9E9EE91L ^ l10))], (short)n11, n12);
    }

    private final boolean M(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x373115A405BFL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)t.k((short)n11, this, W[StorageEsp.c("c", (int)20169, (long)(0xB37FC67A0342DA1L ^ l10))], (short)n12, n13);
    }

    private final Color v(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x29F78A708B35L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)c.k((short)n10, this, W[StorageEsp.c("c", (int)28633, (long)(0x54D3D686F61E0218L ^ l10))], (short)n11, n12);
    }

    private final boolean P(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x101D426A65ECL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)R.k((short)n10, this, W[StorageEsp.c("c", (int)28374, (long)(0x60A644A5C235EDDFL ^ l10))], (short)n11, n12);
    }

    private final Color T(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x66761F8C6DCCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)K.k((short)n10, this, W[StorageEsp.c("c", (int)11443, (long)(0x16FF115EEDA1A7ABL ^ l10))], (short)n11, n12);
    }

    private final boolean k(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x14E3DFE64EA3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)M.k((short)n10, this, W[StorageEsp.c("c", (int)5721, (long)(0x7D3B6188E3B8BE00L ^ l10))], (short)n11, n12);
    }

    private final Color m(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6FDA6CF10166L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)o.k((short)n10, this, W[StorageEsp.c("c", (int)19880, (long)(0x493E19EBF4832A3DL ^ l10))], (short)n11, n12);
    }

    private final boolean p(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x79E89A25A776L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n11, this, W[StorageEsp.c("c", (int)28569, (long)(0x76B5AFDB099C2E0DL ^ l10))], (short)n12, n13);
    }

    private final Color t(int n10, short s10, char c10) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x1F36F7E4632EL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Color)N.k((short)n11, this, W[StorageEsp.c("c", (int)32558, (long)(0x5BB2DF2DC6D3FAF6L ^ l10))], (short)n12, n13);
    }

    private final boolean R(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7086780500A8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)V.k((short)n10, this, W[StorageEsp.c("c", (int)20059, (long)(0x69360B9646CE280EL ^ l10))], (short)n11, n12);
    }

    private final Color yP(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1629726449E0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)y.k((short)n10, this, W[StorageEsp.c("c", (int)43, (long)(0x27080B265553AF0CL ^ l10))], (short)n11, n12);
    }

    private final boolean s(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x44E23CD4A0D9L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)P.k((short)n10, this, W[StorageEsp.c("c", (int)19790, (long)(0x1F8BDC7372AA8B4FL ^ l10))], (short)n11, n12);
    }

    private final Color h(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x1A179C24DC0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)X.k((short)n10, this, W[StorageEsp.c("c", (int)21311, (long)(0x42D6F188E1B6F818L ^ l10))], (short)n11, n12);
    }

    private final boolean yK(short s10, int n10, int n11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x203E1C6D277BL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)l.k((short)n12, this, W[StorageEsp.c("c", (int)32230, (long)(0x6C9A048C8C613C68L ^ l10))], (short)n13, n14);
    }

    private final Color yQ(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x76B08629EFE2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)w.k((short)n10, this, W[StorageEsp.c("c", (int)7060, (long)(0x6EC3D7D04F7712B8L ^ l10))], (short)n11, n12);
    }

    private final boolean u(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x262C472C178L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)u.k((short)n10, this, W[StorageEsp.c("c", (int)8794, (long)(0x68E527BD7D8385F8L ^ l10))], (short)n11, n12);
    }

    private final Color r(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x64F6D4A2FFAEL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Color)z.k((short)n11, this, W[StorageEsp.c("c", (int)24231, (long)(0x4B0BDDC9B8AA47E7L ^ l10))], (short)n12, n13);
    }

    private final Color x(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x35612288F6C3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Color)i.k((short)n10, this, W[StorageEsp.c("c", (int)46, (long)(0x4536FD3A9A0D9036L ^ l10))], (short)n11, n12);
    }

    private final boolean i(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6EB3470E4A92L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)L.k((short)n10, this, W[StorageEsp.c("c", (int)12386, (long)(0x3A898E61F5F1C3DL ^ l10))], (short)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void G(Render3DEvent var1Fixall) {
        EnumHolder135 = var2_2 = StorageEsp.b ^ 93866631914306L;
        Proxy = EnumHolder135 ^ 105539760812314L;
        var4_3 = (int)(Proxy >>> 48);
        var5_4 = (int)(Proxy << 16 >>> 32);
        var6_5 = (int)(Proxy << 48 >>> 48);
        var7_6 = EnumHolder135 ^ 77893161675931L;
        ShaderManager = EnumHolder135 ^ 17910278560850L;
        var9_7 = (int)(ShaderManager >>> 48);
        var10_8 = (int)(ShaderManager << 16 >>> 32);
        var11_9 = (int)(ShaderManager << 48 >>> 48);
        Internal36 = EnumHolder135 ^ 90998943426868L;
        var12_10 = (int)(Internal36 >>> 48);
        var13_11 = (int)(Internal36 << 16 >>> 48);
        var14_12 = (int)(Internal36 << 32 >>> 32);
        var15_13 = EnumHolder135 ^ 14195424118904L;
        var17_14 = EnumHolder135 ^ 105433837539078L;
        var19_15 = EnumHolder135 ^ 32515822642862L;
        var21_16 = EnumHolder135 ^ 106427206713700L;
        var29_17 = EntityUtil28.o.G().iterator();
        var28_18 = ReflectionInterop.a("A", (long)-2697544812990759076L, (long)var2_2);
        block10: while (true) {
            ReflectionUtil156 = var29_17.hasNext();
            while (ReflectionUtil156) {
                block22: {
                    block19: {
                        block20: {
                            block18: {
                                var30_24 = (BlockEntity)var29_17.next();
                                var31_25 = this.c(var30_24, var19_15);
                                try {
                                    try {
                                        EnumHolder136 = Intrinsics.areEqual(var31_25, Color.white);
                                        if (var28_18 == null) {
                                            if (var28_18 != null) break block18;
                                        }
                                        ** GOTO lbl165
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
                                    if (EnumHolder136) continue block10;
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                                RenderUtil08 = var30_24 instanceof BrewingStandBlockEntity;
                            }
                            try {
                                if (var28_18 != null) break block19;
                                if (!RenderUtil08) break block20;
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw new NumberFormatException();
                            }
                            var32_26 = new Box(((BrewingStandBlockEntity)var30_24).getPos());
                            v10 = var32_26.shrink(0.1, 0.9, 0.1).offset(0.05, 0.0, 0.05);
                            7442249895188946621L ^ var2_2;
                            Intrinsics.checkNotNullExpressionValue(v10, "move(...)");
                            var23_19 = null;
                            var24_20 = 4;
                            var25_21 = null;
                            var26_22 = var31_25;
                            var27_23 = v10;
                            ProjectionUtil.I(ProjectionUtil.A, var7_6, var27_23, var26_22, var25_21, var24_20, var23_19);
                            v11 = var32_26.shrink(0.9, 0.12, 0.9).offset(0.45, 0.0, 0.45);
                            674786358368648307L ^ var2_2;
                            Intrinsics.checkNotNullExpressionValue(v11, "move(...)");
                            var23_19 = null;
                            var24_20 = 4;
                            var25_21 = null;
                            var26_22 = var31_25;
                            var27_23 = v11;
                            v12 = ProjectionUtil.I(ProjectionUtil.A, var7_6, var27_23, var26_22, var25_21, var24_20, var23_19);
                            break block22;
                        }
                        try {
                            v13 = var30_24;
                            if (var28_18 == null) {
                                RenderUtil08 = v13 instanceof HopperBlockEntity;
                            }
                            ** GOTO lbl133
                        }
                        catch (NumberFormatException v14) {
                            throw new NumberFormatException();
                        }
                    }
                    if (RenderUtil08) {
                        var32_26 = new Box(((HopperBlockEntity)var30_24).getPos());
                        v15 = var32_26.shrink(0.0, 0.62, 0.0).offset(0.0, 0.62, 0.0);
                        674786358368648307L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(v15, "move(...)");
                        var23_19 = null;
                        var24_20 = 4;
                        var25_21 = null;
                        var26_22 = var31_25;
                        var27_23 = v15;
                        ProjectionUtil.I(ProjectionUtil.A, var7_6, var27_23, var26_22, var25_21, var24_20, var23_19);
                        v16 = var32_26.shrink(0.5, 0.63, 0.5).offset(0.25, 0.25, 0.25);
                        674786358368648307L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(v16, "move(...)");
                        var23_19 = null;
                        var24_20 = 4;
                        var25_21 = null;
                        var26_22 = var31_25;
                        var27_23 = v16;
                        ProjectionUtil.I(ProjectionUtil.A, var7_6, var27_23, var26_22, var25_21, var24_20, var23_19);
                        v17 = var32_26.shrink(0.76, 0.75, 0.75).offset(0.38, 0.0, 0.38);
                        674786358368648307L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(v17, "move(...)");
                        var23_19 = null;
                        var24_20 = 4;
                        var25_21 = null;
                        var26_22 = var31_25;
                        var27_23 = v17;
                        v12 = ProjectionUtil.I(ProjectionUtil.A, var7_6, var27_23, var26_22, var25_21, var24_20, var23_19);
                    } else {
                        v13 = var30_24;
lbl133:
                        // WatermarkWidget sources

                        674786358368648307L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(v13.getCachedState().getOutlineShape((BlockView)Mc.i((char)var9_7, var10_8, (short)var11_9), var30_24.getPos()).getBoundingBox().offset(var30_24.getPos()), "move(...)");
                        v12 = ProjectionUtil.I(ProjectionUtil.A, var7_6, var32_26, var31_25, null, 4, null);
                    }
                }
                ReflectionUtil156 = this.S(var17_14);
                if (var28_18 != null) continue;
                if (!ReflectionUtil156) continue block10;
                v18 = new Vec3d(0.0, 0.0, 75.0).rotateX(-((float)Math.toRadians(Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).gameRenderer.getCamera().getPitch()))).rotateY(-((float)Math.toRadians(Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).gameRenderer.getCamera().getYaw()))).add(Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).gameRenderer.getCamera().getCameraPos());
                48402688386239861L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v18, "add(...)");
                var32_26 = v18;
                v19 = (short)var4_3;
                v20 = var30_24.getPos().toCenterPos();
                1453897821784943419L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v20, "getCenter(...)");
                8665257270636545104L ^ var2_2;
                ProjectionUtil.P(ProjectionUtil.A, v19, var5_4, (Vec3d)var32_26, v20, RenderUtil.E.e(var15_13, var31_25, 1.0f), null, true, (short)var6_5, 8, null);
                if (var28_18 != null) break block10;
                continue block10;
            }
            break;
        }
        var29_17 = Mc.i((char)var9_7, var10_8, (short)var11_9).getEntities().iterator();
        block12: while (true) {
            EnumHolder136 = var29_17.hasNext();
            while (EnumHolder136) {
                block21: {
                    v21 = var29_17.next();
                    5995134875818648316L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(v21, "next(...)");
                    var30_24 = (Entity)v21;
                    var31_25 = this.i(var21_16, (Entity)var30_24);
                    try {
                        EnumHolder136 = Intrinsics.areEqual(var31_25, Color.white);
                        if (var28_18 != null) break block21;
                        if (EnumHolder136) continue block12;
                    }
                    catch (NumberFormatException v22) {
                        throw new NumberFormatException();
                    }
                    872440298886966516L ^ var2_2;
                    Intrinsics.checkNotNullExpressionValue(var30_24.getBoundingBox(), "getBoundingBox(...)");
                    var23_19 = null;
                    var24_20 = 4;
                    var25_21 = null;
                    var26_22 = var31_25;
                    ProjectionUtil.I(ProjectionUtil.A, var7_6, var27_23, var26_22, var25_21, var24_20, var23_19);
                    EnumHolder136 = this.S(var17_14);
                }
                if (var28_18 != null) continue;
                if (!EnumHolder136) continue block12;
                308804167885771599L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(new Vec3d(0.0, 0.0, 75.0).rotateX(-((float)Math.toRadians(Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).gameRenderer.getCamera().getPitch()))).rotateY(-((float)Math.toRadians(Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).gameRenderer.getCamera().getYaw()))).add(Mc.H((short)((short)var12_10), (short)((short)var13_11), (int)var14_12).gameRenderer.getCamera().getCameraPos()), "add(...)");
                v23 = (short)var4_3;
                v24 = var30_24.getBoundingBox().getCenter();
                1723319060028067996L ^ var2_2;
                Intrinsics.checkNotNullExpressionValue(v24, "getCenter(...)");
                8665257270636545104L ^ var2_2;
                ProjectionUtil.P(ProjectionUtil.A, v23, var5_4, (Vec3d)var32_26, v24, RenderUtil.E.e(var15_13, var31_25, 1.0f), null, true, (short)var6_5, 8, null);
                if (var28_18 != null) break block12;
                continue block12;
            }
            break;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final Color c(BlockEntity var1Fixall, long var2_2) {
        block108: {
            block107: {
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
                                                                                block87: {
                                                                                    block88: {
                                                                                        block109: {
                                                                                            block90: {
                                                                                                block89: {
                                                                                                    EnumHolder135 = var2_2 = StorageEsp.b ^ var2_2;
                                                                                                    var4_3 = EnumHolder135 ^ 25655390971665L;
                                                                                                    Proxy = EnumHolder135 ^ 96570286060262L;
                                                                                                    var6_4 = (int)(Proxy >>> 48);
                                                                                                    var7_5 = (int)(Proxy << 16 >>> 32);
                                                                                                    var8_6 = (int)(Proxy << 48 >>> 48);
                                                                                                    ShaderManager = EnumHolder135 ^ 77006461300257L;
                                                                                                    var9_7 = (int)(ShaderManager >>> 32);
                                                                                                    var10_8 = (int)(ShaderManager << 32 >>> 48);
                                                                                                    var11_9 = (int)(ShaderManager << 48 >>> 48);
                                                                                                    Internal36 = EnumHolder135 ^ 26957813161351L;
                                                                                                    var12_10 = (int)(Internal36 >>> 32);
                                                                                                    var13_11 = (int)(Internal36 << 32 >>> 48);
                                                                                                    var14_12 = (int)(Internal36 << 48 >>> 48);
                                                                                                    ReflectionUtil156 = EnumHolder135 ^ 54826651462832L;
                                                                                                    var15_13 = (int)(ReflectionUtil156 >>> 32);
                                                                                                    var16_14 = (int)(ReflectionUtil156 << 32 >>> 48);
                                                                                                    var17_15 = (int)(ReflectionUtil156 << 48 >>> 48);
                                                                                                    var18_16 = EnumHolder135 ^ 7817620702379L;
                                                                                                    var20_17 = EnumHolder135 ^ 119695657207165L;
                                                                                                    EnumHolder136 = EnumHolder135 ^ 121887003541583L;
                                                                                                    var22_18 = (int)(EnumHolder136 >>> 32);
                                                                                                    var23_19 = (int)(EnumHolder136 << 32 >>> 32);
                                                                                                    var24_20 = EnumHolder135 ^ 79842292638290L;
                                                                                                    var26_21 = EnumHolder135 ^ 125547426291386L;
                                                                                                    var28_22 = EnumHolder135 ^ 63808099287357L;
                                                                                                    var30_23 = EnumHolder135 ^ 103007579249991L;
                                                                                                    var32_24 = EnumHolder135 ^ 71682064699128L;
                                                                                                    EnumHolder137 = EnumHolder135 ^ 95671450626280L;
                                                                                                    var34_25 = (int)(EnumHolder137 >>> 32);
                                                                                                    var35_26 = (int)(EnumHolder137 << 32 >>> 48);
                                                                                                    var36_27 = (int)(EnumHolder137 << 48 >>> 48);
                                                                                                    var37_28 = EnumHolder135 ^ 129646123261811L;
                                                                                                    ReflectionUtil157 = EnumHolder135 ^ 92210714519892L;
                                                                                                    var39_29 = (int)(ReflectionUtil157 >>> 32);
                                                                                                    var40_30 = (int)(ReflectionUtil157 << 32 >>> 48);
                                                                                                    var41_31 = (int)(ReflectionUtil157 << 48 >>> 48);
                                                                                                    var42_32 = EnumHolder135 ^ 70750526473484L;
                                                                                                    RenderUtil08 = EnumHolder135 ^ 28427068754465L;
                                                                                                    var44_33 = (int)(RenderUtil08 >>> 48);
                                                                                                    var45_34 = (int)(RenderUtil08 << 16 >>> 32);
                                                                                                    var46_35 = (int)(RenderUtil08 << 48 >>> 48);
                                                                                                    var47_36 = EnumHolder135 ^ 69230151838322L;
                                                                                                    var49_37 = ReflectionInterop.a("A", (long)-8894279357259079331L, (long)var2_2);
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    ItemUtil10 = var1Fixall instanceof TrappedChestBlockEntity;
                                                                                                                    if (var49_37 != null) break block87;
                                                                                                                    if (!ItemUtil10) break block88;
                                                                                                                }
                                                                                                                catch (NumberFormatException v10) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                v11 = this;
                                                                                                                if (var49_37 != null) break block89;
                                                                                                            }
                                                                                                            catch (NumberFormatException v12) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            if (!v11.AutoShear(var22_18, var23_19)) break block90;
                                                                                                        }
                                                                                                        catch (NumberFormatException v13) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        v11 = this;
                                                                                                    }
                                                                                                    catch (NumberFormatException v14) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                v15 = v11.yM(var20_17);
                                                                                                break block109;
                                                                                            }
                                                                                            v16 = Color.WHITE;
                                                                                            v15 = v16;
                                                                                            Intrinsics.checkNotNullExpressionValue(v16, (String)StorageEsp.b("f", (int)2989, (long)(6678080737316119066L ^ var2_2)));
                                                                                        }
                                                                                        return v15;
                                                                                    }
                                                                                    ItemUtil10 = var1Fixall instanceof ChestBlockEntity;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (var49_37 != null) break block91;
                                                                                                if (!ItemUtil10) break block92;
                                                                                            }
                                                                                            catch (NumberFormatException v17) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            ItemUtil10 = this.e(var4_3);
                                                                                            v18 = var49_37;
                                                                                            if (var2_2 >= 0L) {
                                                                                                if (v18 != null) break block91;
                                                                                            }
                                                                                            ** GOTO lbl137
                                                                                        }
                                                                                        catch (NumberFormatException v19) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        if (!ItemUtil10) break block92;
                                                                                    }
                                                                                    catch (NumberFormatException v20) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    return this.I(var39_29, (short)var40_30, var41_31);
                                                                                }
                                                                                catch (NumberFormatException v21) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            ItemUtil10 = var1Fixall instanceof EnderChestBlockEntity;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        v18 = var49_37;
lbl137:
                                                                                        // WatermarkWidget sources

                                                                                        if (v18 != null) break block93;
                                                                                        if (!ItemUtil10) break block94;
                                                                                    }
                                                                                    catch (NumberFormatException v22) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    ItemUtil10 = this.H((char)var6_4, var7_5, (char)var8_6);
                                                                                    v23 = var49_37;
                                                                                    if (var2_2 > 0L) {
                                                                                        if (v23 != null) break block93;
                                                                                    }
                                                                                    ** GOTO lbl173
                                                                                }
                                                                                catch (NumberFormatException v24) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                if (!ItemUtil10) break block94;
                                                                            }
                                                                            catch (NumberFormatException v25) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            return this.SpeedMine(var26_21);
                                                                        }
                                                                        catch (NumberFormatException v26) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    ItemUtil10 = var1Fixall instanceof AbstractFurnaceBlockEntity;
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                v23 = var49_37;
lbl173:
                                                                                // WatermarkWidget sources

                                                                                if (v23 != null) break block95;
                                                                                if (!ItemUtil10) break block96;
                                                                            }
                                                                            catch (NumberFormatException v27) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            ItemUtil10 = this.f(var9_7, var10_8, (char)var11_9);
                                                                            v28 = var49_37;
                                                                            if (var2_2 >= 0L) {
                                                                                if (v28 != null) break block95;
                                                                            }
                                                                            ** GOTO lbl209
                                                                        }
                                                                        catch (NumberFormatException v29) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (!ItemUtil10) break block96;
                                                                    }
                                                                    catch (NumberFormatException v30) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    return this.C(var30_23);
                                                                }
                                                                catch (NumberFormatException v31) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            ItemUtil10 = var1Fixall instanceof DispenserBlockEntity;
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        v28 = var49_37;
lbl209:
                                                                        // WatermarkWidget sources

                                                                        if (v28 != null) break block97;
                                                                        if (!ItemUtil10) break block98;
                                                                    }
                                                                    catch (NumberFormatException v32) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    ItemUtil10 = this.A(var12_10, var13_11, (short)var14_12);
                                                                    v33 = var49_37;
                                                                    if (var2_2 > 0L) {
                                                                        if (v33 != null) break block97;
                                                                    }
                                                                    ** GOTO lbl245
                                                                }
                                                                catch (NumberFormatException v34) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (!ItemUtil10) break block98;
                                                            }
                                                            catch (NumberFormatException v35) {
                                                                throw new NumberFormatException();
                                                            }
                                                            return this.b(var37_28);
                                                        }
                                                        catch (NumberFormatException v36) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    ItemUtil10 = var1Fixall instanceof HopperBlockEntity;
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                v33 = var49_37;
lbl245:
                                                                // WatermarkWidget sources

                                                                if (v33 != null) break block99;
                                                                if (!ItemUtil10) break block100;
                                                            }
                                                            catch (NumberFormatException v37) {
                                                                throw new NumberFormatException();
                                                            }
                                                            ItemUtil10 = this.M((char)var44_33, var45_34, (char)var46_35);
                                                            v38 = var49_37;
                                                            if (var2_2 >= 0L) {
                                                                if (v38 != null) break block99;
                                                            }
                                                            ** GOTO lbl281
                                                        }
                                                        catch (NumberFormatException v39) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (!ItemUtil10) break block100;
                                                    }
                                                    catch (NumberFormatException v40) {
                                                        throw new NumberFormatException();
                                                    }
                                                    return this.v(var18_16);
                                                }
                                                catch (NumberFormatException v41) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            ItemUtil10 = var1Fixall instanceof ShulkerBoxBlockEntity;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        v38 = var49_37;
lbl281:
                                                        // WatermarkWidget sources

                                                        if (v38 != null) break block101;
                                                        if (!ItemUtil10) break block102;
                                                    }
                                                    catch (NumberFormatException v42) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ItemUtil10 = this.P(var47_36);
                                                    v43 = var49_37;
                                                    if (var2_2 >= 0L) {
                                                        if (v43 != null) break block101;
                                                    }
                                                    ** GOTO lbl317
                                                }
                                                catch (NumberFormatException v44) {
                                                    throw new NumberFormatException();
                                                }
                                                if (!ItemUtil10) break block102;
                                            }
                                            catch (NumberFormatException v45) {
                                                throw new NumberFormatException();
                                            }
                                            return this.T(var24_20);
                                        }
                                        catch (NumberFormatException v46) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ItemUtil10 = var1Fixall instanceof BrewingStandBlockEntity;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                v43 = var49_37;
lbl317:
                                                // WatermarkWidget sources

                                                if (v43 != null) break block103;
                                                if (!ItemUtil10) break block104;
                                            }
                                            catch (NumberFormatException v47) {
                                                throw new NumberFormatException();
                                            }
                                            ItemUtil10 = this.k(var28_22);
                                            v48 = var49_37;
                                            if (var2_2 > 0L) {
                                                if (v48 != null) break block103;
                                            }
                                            ** GOTO lbl353
                                        }
                                        catch (NumberFormatException v49) {
                                            throw new NumberFormatException();
                                        }
                                        if (!ItemUtil10) break block104;
                                    }
                                    catch (NumberFormatException v50) {
                                        throw new NumberFormatException();
                                    }
                                    return this.m(var32_24);
                                }
                                catch (NumberFormatException v51) {
                                    throw new NumberFormatException();
                                }
                            }
                            ItemUtil10 = var1Fixall instanceof BarrelBlockEntity;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        v48 = var49_37;
lbl353:
                                        // WatermarkWidget sources

                                        if (v48 != null) break block105;
                                        if (!ItemUtil10) break block106;
                                    }
                                    catch (NumberFormatException v52) {
                                        throw new NumberFormatException();
                                    }
                                    ItemUtil10 = this.p(var34_25, (short)var35_26, (short)var36_27);
                                    v53 = var49_37;
                                    if (var2_2 > 0L) {
                                        if (v53 != null) break block105;
                                    }
                                    ** GOTO lbl388
                                }
                                catch (NumberFormatException v54) {
                                    throw new NumberFormatException();
                                }
                                if (!ItemUtil10) break block106;
                            }
                            catch (NumberFormatException v55) {
                                throw new NumberFormatException();
                            }
                            return this.t(var15_13, (short)var16_14, (char)var17_15);
                        }
                        catch (NumberFormatException v56) {
                            throw new NumberFormatException();
                        }
                    }
                    ItemUtil10 = var1Fixall instanceof BedBlockEntity;
                }
                try {
                    try {
                        if (var2_2 <= 0L) break block107;
                        v53 = var49_37;
lbl388:
                        // WatermarkWidget sources

                        if (v53 != null) break block107;
                        if (!ItemUtil10) break block108;
                    }
                    catch (NumberFormatException v57) {
                        throw new NumberFormatException();
                    }
                    ItemUtil10 = this.i(var42_32);
                }
                catch (NumberFormatException v58) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (ItemUtil10) {
                    return new Color(((BedBlockEntity)var1Fixall).getColor().getEntityColor());
                }
            }
            catch (NumberFormatException v59) {
                throw new NumberFormatException();
            }
        }
        v60 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(v60, (String)StorageEsp.b("f", (int)19643, (long)(1451535145023137142L ^ var2_2)));
        return v60;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final Color i(long var1Fixall, Entity var3_2) {
        block45: {
            block46: {
                block44: {
                    block42: {
                        block43: {
                            block40: {
                                block41: {
                                    block38: {
                                        block39: {
                                            EnumHolder135 = var1Fixall = StorageEsp.b ^ var1Fixall;
                                            var4_3 = EnumHolder135 ^ 76536237695412L;
                                            var6_4 = EnumHolder135 ^ 90245599372692L;
                                            var8_5 = EnumHolder135 ^ 25635417376909L;
                                            var10_6 = EnumHolder135 ^ 40690772805558L;
                                            var12_7 = EnumHolder135 ^ 38710290934012L;
                                            var14_8 = EnumHolder135 ^ 89955092408620L;
                                            Proxy = EnumHolder135 ^ 127047637389103L;
                                            var16_9 = (int)(Proxy >>> 48);
                                            var17_10 = (int)(Proxy << 16 >>> 32);
                                            var18_11 = (int)(Proxy << 48 >>> 48);
                                            var19_12 = EnumHolder135 ^ 113059304447639L;
                                            ShaderManager = EnumHolder135 ^ 60766766241786L;
                                            var21_13 = (int)(ShaderManager >>> 48);
                                            var22_14 = (int)(ShaderManager << 16 >>> 32);
                                            var23_15 = (int)(ShaderManager << 48 >>> 48);
                                            var24_16 = ReflectionInterop.a("A", (long)-6675652595980401001L, (long)var1Fixall);
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            Internal36 = var3_2 instanceof ChestMinecartEntity;
                                                            if (var24_16 != null) break block38;
                                                            if (!Internal36) break block39;
                                                        }
                                                        catch (NumberFormatException ReflectionUtil156) {
                                                            throw new NumberFormatException();
                                                        }
                                                        Internal36 = this.R(var12_7);
                                                        EnumHolder136 = var24_16;
                                                        if (var1Fixall >= 0L) {
                                                            if (EnumHolder136 != null) break block38;
                                                        }
                                                        ** GOTO lbl62
                                                    }
                                                    catch (NumberFormatException EnumHolder137) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (!Internal36) break block39;
                                                }
                                                catch (NumberFormatException ReflectionUtil157) {
                                                    throw new NumberFormatException();
                                                }
                                                return this.yP(var4_3);
                                            }
                                            catch (NumberFormatException RenderUtil08) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        Internal36 = var3_2 instanceof FurnaceMinecartEntity;
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    EnumHolder136 = var24_16;
lbl62:
                                                    // WatermarkWidget sources

                                                    if (EnumHolder136 != null) break block40;
                                                    if (!Internal36) break block41;
                                                }
                                                catch (NumberFormatException ItemUtil10) {
                                                    throw new NumberFormatException();
                                                }
                                                Internal36 = this.s(var8_5);
                                                v10 = var24_16;
                                                if (var1Fixall > 0L) {
                                                    if (v10 != null) break block40;
                                                }
                                                ** GOTO lbl98
                                            }
                                            catch (NumberFormatException v11) {
                                                throw new NumberFormatException();
                                            }
                                            if (!Internal36) break block41;
                                        }
                                        catch (NumberFormatException v12) {
                                            throw new NumberFormatException();
                                        }
                                        return this.h(var6_4);
                                    }
                                    catch (NumberFormatException v13) {
                                        throw new NumberFormatException();
                                    }
                                }
                                Internal36 = var3_2 instanceof HopperMinecartEntity;
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            v10 = var24_16;
lbl98:
                                            // WatermarkWidget sources

                                            if (v10 != null) break block42;
                                            if (!Internal36) break block43;
                                        }
                                        catch (NumberFormatException v14) {
                                            throw new NumberFormatException();
                                        }
                                        Internal36 = this.yK((short)var16_9, var17_10, var18_11);
                                        v15 = var24_16;
                                        if (var1Fixall > 0L) {
                                            if (v15 != null) break block42;
                                        }
                                        ** GOTO lbl132
                                    }
                                    catch (NumberFormatException v16) {
                                        throw new NumberFormatException();
                                    }
                                    if (!Internal36) break block43;
                                }
                                catch (NumberFormatException v17) {
                                    throw new NumberFormatException();
                                }
                                return this.yQ(var10_6);
                            }
                            catch (NumberFormatException v18) {
                                throw new NumberFormatException();
                            }
                        }
                        Internal36 = var3_2 instanceof ItemFrameEntity;
                    }
                    try {
                        try {
                            v15 = var24_16;
lbl132:
                            // WatermarkWidget sources

                            if (var1Fixall > 0L) {
                                if (v15 != null) break block44;
                                if (!Internal36) break block45;
                            }
                            ** GOTO lbl152
                        }
                        catch (NumberFormatException v19) {
                            throw new NumberFormatException();
                        }
                        Internal36 = this.u(var14_8);
                    }
                    catch (NumberFormatException v20) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (var1Fixall <= 0L) break block46;
                        v15 = var24_16;
lbl152:
                        // WatermarkWidget sources

                        if (v15 != null) break block46;
                        if (!Internal36) break block45;
                    }
                    catch (NumberFormatException v21) {
                        throw new NumberFormatException();
                    }
                    Internal36 = ((ItemFrameEntity)var3_2).getHeldItemStack().isEmpty();
                }
                catch (NumberFormatException v22) {
                    throw new NumberFormatException();
                }
            }
            try {
                v23 = Internal36 != false ? this.r((short)var21_13, var22_14, (short)var23_15) : this.x(var19_12);
            }
            catch (NumberFormatException v24) {
                throw new NumberFormatException();
            }
            return v23;
        }
        v25 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(v25, (String)StorageEsp.b("f", (int)19643, (long)(1451459661471302332L ^ var1Fixall)));
        return v25;
    }

    private static final boolean Q() {
        long l10 = b ^ 0x6EBA9662AEF4L;
        long l11 = l10 ^ 0x65F443D2B4A6L;
        return A.e(l11);
    }

    private static final boolean K() {
        long l10 = b ^ 0x121EBA577ACFL;
        long l11 = l10 ^ 0x60DE341CC7C3L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 32);
        return A.AutoShear(n10, n11);
    }

    private static final boolean y() {
        long l10 = b ^ 0x63AC2B614477L;
        long l11 = l10 ^ 0x2863273ECBD2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        return A.H((char)n10, n11, (char)n12);
    }

    private static final boolean U() {
        long l10 = b ^ 0x36BF9A03F077L;
        long l11 = l10 ^ 0x6CAD6501A315L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        return A.f(n10, n11, (char)n12);
    }

    private static final boolean J() {
        long l10 = b ^ 0x211B8827B06L;
        long l11 = l10 ^ 0x68EABA5DBC2L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        return A.A(n10, n11, (short)n12);
    }

    private static final boolean V() {
        long l10 = b ^ 0x3161A5935A3AL;
        long l11 = l10 ^ 0x34A09D01AD58L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        return A.M((char)n10, n11, (char)n12);
    }

    private static final boolean Y() {
        long l10 = b ^ 0x4124EBA4CCAAL;
        long l11 = l10 ^ 0x63C984F85B9BL;
        return A.P(l11);
    }

    private static final boolean j() {
        long l10 = b ^ 0x633B3964AFCCL;
        long l11 = l10 ^ 0x4528CBB413B2L;
        return A.k(l11);
    }

    private static final boolean c() {
        long l10 = b ^ 0x49D9AF085C26L;
        long l11 = l10 ^ 0x2C1181B098DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        return A.p(n10, (short)n11, (short)n12);
    }

    private static final boolean d() {
        long l10 = b ^ 0x49D8768E6C45L;
        long l11 = l10 ^ 0xBAE23BD9E30L;
        return A.R(l11);
    }

    private static final boolean W() {
        long l10 = b ^ 0x18E76EB27CFFL;
        long l11 = l10 ^ 0x6EF57F502EFBL;
        return A.s(l11);
    }

    private static final boolean AirPlace() {
        long l10 = b ^ 0x6DD10D106EL;
        long l11 = l10 ^ 0x12A3E056C5C8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        return A.yK((short)n10, n11, n12);
    }

    private static final boolean G() {
        long l10 = b ^ 0x3CF83FE2EF90L;
        long l11 = l10 ^ 0xC6AD6A6DC35L;
        return A.u(l11);
    }

    private static final boolean w() {
        long l10 = b ^ 0xFE891BDA132L;
        long l11 = l10 ^ 0x3F7A78F99297L;
        return A.u(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        StorageEsp.b = KeyCombiner.a(-2668928719488001349L, 8005289733661385885L, MethodHandles.lookup().lookupClass()).a(118192799766684L);
                        EnumHolder135 = var20 = StorageEsp.b ^ 60272163464189L;
                        var22Fixall = EnumHolder135 ^ 9116500706221L;
                        var24_2 = EnumHolder135 ^ 35001081887745L;
                        var26_3 = EnumHolder135 ^ 50473029254130L;
                        var28_4 = EnumHolder135 ^ 30421186070224L;
                        StorageEsp.q = new HashMap<K, V>(13);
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
                        var18_7 = new String[101];
                        var16_8 = 0;
                        var15_9 = "->\u00ac\u00c0\u00e8 rD\u00e2c=3W\u00c2=\u0011o\u00a3\u0083\u00e9\u00f3N'\u00bd\u00c7i\u00bfr84:\u0090\u00bc\u00bc2\u00e5\t\u00ee\u00bba\u00aeZ\u00f6\u00b0YO]p\u00d1\u00a6)|K\u00f0\u00de\t\u0018\u008fo\u00b99\u0001c\u00edL~\u00a2R\u0013\u00c2\u00f8=Y\u0010\u00d1\u00a3s\u0085\u0005\u0099\u0087\u0010C[{\u00fe6\u00be\u0092\u0003M\u00dd\u00bb7Tub\u00de\u0010\u00b1a\b\u008f\u00f8\u00b5q\u00ded\u00fb\u0019\u00df'\u0094\u00fe\u00dc X\u00d0R\u008e\u00bb\u00c7\u00f2p\u00dd\u0002\u00ec\u00c8\u00a0c\u00ac\u00d3Yd\u00d8+\u0085\u0084}\u001a\u008a\u00e7R\u008f\u00de\u00db\u00d2a \u001e\u00a3\u00a8]-\u00cd\u008b6C&\u00e9r\u00c6\u00c9\u00e7\u008eB\u00fc\u00d7\n\u00a62!\u001fCO\u00ae\u0099f\u00cb\u009b*\u0010\u00de\u0085\u00ed\u00ee\u00ac\u0088t6\u008d\u0001\b\u001a\u00f9\u0019B\u00eb\u0010A\u0015\u00a5\u00f9\u0019n\u00de\u00f2w\"\u0092\u00cf?\u00bfj\u000b i\u00e1\u00be\u001aJ~(\u00c0Si0\u00a5Y\u00da,n\u00cc\u0081\u00d2\u00c1P\u00b1*\b\u00b4\u00e8Y\u00d0\u00e3\u001b\u008e\u0087 \u00b8JD?\u00c0\t\u00c2\u00e3\u000fo\u0004e'\u00ba\u00ea\u00c9\u00cc\u00b7\u008d\u00d9q\u00bd\u0088\u00cc}\u00a2\u00c7i\u00ea\u00d5\u00a6\u00ea\u0018V\u0087&\u00c5 '\u00bcW\u00f1I\u00a0{\u00f7\u009b\f\u00b2w\u00e2\u009e\u00d6\u0084o\u00a5\u00d7\u0018\u00e8\u0018\u00d1\u00b3\u00f3\u0014L\u00aa9F\u00be\u00a5\u00d0\u00fa\u00fd\u001d\u0003wC7\u0089\u008e\u00af\u00c3\u0010\u00fdA\u001a.\u00d8\u00b6@Kq\u00eeM_B\u00f7\u0095Z\u0010\u00d1Z\u00f7\u00e1\u00e7K\u00ea\u0016f\u00fe\u008d\u008c\u00ad\u0019\u00fd>8\u00e9\u00fd\u00e4/{\u00cb\u00d6\u00f2\u00a4s\u009c\u00cev\u00a0^7\u001bf$KQ`\u00ed\u00ca\u00a9\u00f6\u0005p\u00152\u00b4\u00b3{\u0011#r\u00a9n\u00aa\u008b\u00ebw\u00b4\u00d2\u0082\u00a1/azo\u008f\u00a2\u00b1\u00af}\u0091 \u00a2\u00e9\u00d6$\u00d1\u00a94\u00f2]\u0016o\u000fw$\u00fe\u0092\u0013\u00b6\u00d0\u00bc\u00c8\u00015\u0081e\u008a\u00b1\u0084\u0006_>E\u00104q\u00cf\u0011\u00ee\u00ab\u009b\u0084\u00c0z\u0004-g\u00b9\u008c40\u00f6\n[\u0096c \u009d\u00f5\u0094\u00e1*\u00a7\u00fa',\u0089\u00e4S,\u00e9\u00fe\u00d8\u0080vT\u00db\u00ee\u0015\u001c\u0014\u00dd\u00cc\u00ce\u00a0S\u0080\u000el@\u00f0\u00da,\u00a3\u00f8\u001b\u00a6u\u001c\u0018\u00eb>l~Hk\u00a6\u00b1\u0011%\u0019\u00e2\u00a5\u009a\u0081\u0010\u00f5h\u0097;\u009d0\u00b0X\u0018\u00bb\u00d2o\u000e\u00d9)x\u00f1\u00be\u00ae\u00d4<o\u000b\u0005\u00f8%>\u00df\u00a8\u00e5\u00eaJ\u00b1(\u00b7\u00c3Em#\u00f9-\u007f`\u008c\u00bf\n\u0084\u00aa6&\u00ae\u00c1&``3\u00e6\u001b\u00c5\u00e6V\u001c\u0098\u00ea\u00f5\u001f\u00fe7\u0089U\u001a\u00e2Z~\u0018O\u00ec=!\u009c\u00b7\u00d9\u0092\u00aet\u00a5RR-M\u00c6oW\nB\u00a3\u0006\u0083(\u0010\u00ce}\u0087p\u001e\u00b35\u0091\u00f9\u00a7\u009ai.\u008f\u00c1V\u0018\u00f8\u009f\u00f0*\u00ea\u00dbi(\u0006\u00b4R\u00fa\u00eexI\u00e3\u00caz\u00b7\u00c1\u00fd\u00a1\u00e2\u0003 \u00a2\u00fd\u00db\u001eM`\u00cb|Z#WatermarkWidget\u00d0\u00be\u00aeo\u00dd\u00d2\u008f\u00d3\u00fd`B\u00bd\u00c0Z\"\u000f5~0\u0013\u00c2 ~f$\u00a4_\u00e1\u0013\u00e5\u0010LE\u0018L\u00a2\u00ee\u00cd\u00dbV\u0005\u00e5\u00fc\u00c0z\u00d9D\u001f\u00d1A\u009a[\u00f0^ \u0012A,\u00b8,\u0010\u009d\u00e6\u00f4\u00c2\u00b0\u00ee\u00e7\u00df|\u0090\u0084\u001f\u00f9\u00d8\u0083\u00c1u\u00c9\u0086\u00f7\u0002\"f\u0007\u00c0\u00cb s\u000bt\u00a5\u00ff\r>\u0084\u00a2?L\flU\u0082\u00b0LE\u00f1E\u008fj\u0093\u00b0\u0001j\u00ba\u00a4\u0082A\u00dc\u00d8(\u0098\t\u0019\u0084X<_\u00b7\u00c5uz\u00e1\u00bfCy\u00bdG>\n\u00c4\u00bc\u0015\u0080\u00f4\u00c3\u0000\u00e9\u00e0a,\u0018\u0092\u00f3j\u00d8l\u00baT\u0000\u00e0\u00186\u00a3\u00d7\u001b\u00c7\u00ba.4\u0011\u008cp\u00bd,\u00b3\u00b9,K\u00ae\u00fe\u0012\u00a6d\u00df\u00c7\u0010\u0001\r\u00d6sVw\u00ef\u0097g\u0088\u00f2u\u00b9I\u0098V \u00b4\u00f8\u00e8\u00c6\u0018\u0002tO\u00d4\u00bc\"\u00d3\n\u00c5\u00e3Y\u008c\u00e8\u008e\u00a1\u00b9{\u00df9\u00aa\u00f3\u00f62\u0091,\u008b\u0081(\u00f6\u00c9\u0099\u00ac\u0083\u00d5\u0001Sw2\u0017\u009c\u00d6(\u0094eS\u00b6EM\u00e2'\u00d6\u0015\u00f9(\u00f2i\u0007xn\u0096\u001e*&\u0015<\u0011\u00bd\u0097 zF\u00eaS:\u00d3\u001d`\u0019\u00f8&\u00a1C\u0099\u00ae\u00e5\u00e0\u00c4d\u0094V\t|lM\u00c1\u000e\u0006\u0015\u00df.\u00b9\u0018\u008d+\u00abX\u00c0\u00dd3\u0091\u00d3A\u00b4\n;_\u00e3r\u00fa\u0091Fv\u0003\u0010<\u0094\u0010\u009a\u00f7Y}\u0084\u0098N+\u0086u\u00cbG\u009cl\u00edP\u0018\u0087\u00f3\u000f\rM\u0010\u00d0\u0012S\u001c\u00ab`\u00f5\u001a\u00ac\u00ff\u0099&5\u0006\u00c3\u00c0\u0096\u0094 \u00dc\u00daD\u00f3\u00ba\u0005T\u001c\b\u0082\u00ed\u0003v\u00f0[\u00b5\u00f1\u0017\u00fcl\f!\u0081\u00fbS\u00a0\u00b4/\u00edm\u0087\\ \u00c3\u00b8\u00ed#\u00a6b\u00ed>\u0097w\u00b8\u0097(\u00e6\u00dd^7[\u00e7\u00d3\u0002\u0080Q&\u008bP\u00c6\u00c5\t\u00e4tE(\u00cd*\u00d6\u0019\u0098B\u00f3;)Jw\u008b0q\u00eb-m\u00f9\u00be\u00b9\u0017n\u0006\u00f03\u00a8\u00c1\u00b9U\u00b3k\u00d3\u00c1\u00a5[\u00eeO[WatermarkWidget\u0007(\u008bX\u0082\u0095\u0000\u0003/!\u00dc<&H\u00a9\u000ed\u0012\u00b2\u00dd\u00e4\u00da\u00f4\u0090\u0090\u00b5\u00c9\n\u00d9\u00c8\u00eb\u00cc\u00d4\u009f{J+\u00f3\u00bd\u00c5\u00dd\u0016\u0018\u0086\u00e1_\u00ca\u0014\u00c4\u008b\u0094\u008f\u00b3\u0087\u0099-a}\u00e7\u0084\u00fd\u00a7\u00a2\u009e\u00caaQ@\u00f3\u00a6\u000e9W\u00b3K&&\u00d4\u00199\u00da\u0096\u00b3r|Y\"\u00c6\u00af\u0094\u00b8|XH,\u0082\u00f6\u0005\u00d5\u00e2\"\u0018T\u0099AN<5\u00a2\u00d6\u00d3\u00bc$,\u0094^\u0081Zq00\u0097\u00ac\u0083kK\u00bbb\";.\u00cc\u0018\u0087\u001b\u00c5\u00f6\u00fb\u00f0\u00f6\u001c\u008e\u00b5\u00d8\u009b\u00b0f\u0015\u0016\u00f4\u0094\u00ec\u00e7\u00b9Y\u00e4\u00a48\u00ecdj\"jw\u00a63Qpm\u001b\u00bf@OD\u0013F\u0091W'9\u00e5M\u0012\u00faM\u00be9\u00b3\u00b17[U\u007f\u00f8G\u00d3\u0000;cu\u0011u\u00f7Q&\u00ddy8=k\u00f0X\u00e1\u00d3\u0018A6\u0084t\u0013\u0086|\u00d9\u0016\u00af\u009b\u008dpU5\u0007\u00b3\u0089e\u000eF\u00d4N+8\f\u00b7X\n]=\u00be\u00ab\u00e3\u00a5\u00d5\u00ea\u00ef\u009d9w uX\u008d.X'\u00b7\u009a\u009b<j\u00b5co\u00d12\u0018\u009e I\u0089~+]\u00f0\u008d\u00f8\u00cf\u00ac\u009b\u00da\u00b7\u0082\u00f4\u00de\u00e7\u009c\u00d6\u00ad@\u00a1\u00f7]t\u00f7jP|\u009a:H[\u00b3[\f\u008f\u00ce\u0004\u00c6\n<a\u0000\u00a5\u00c7rfc\\\u0096\u00ad\u00c3IZ\u0097\u00a7\u00c7\u00862`vE\u00f8H\u0083\u000b(\u00ae{\u00ba\u0016K_\u00a8\u00cer\u00f8\u00e2.W\u00eeq\"\u0088@NG`Cq\u0018l\u00a8\u00cb\u00ac\u00eav\u009dO\u0099?\u008f\u00bbP@\u001c.a\u0001_\u0014\u00d0\u00d0M\u00de \u00a4:!\u0017\u0086$\u00dfA\u0081\u00f8\u00b7\t\u001b\f^\u00b8\u00f9\u001a\u00c9\u0016\u00e3c|n\u00cf\u0013I6\u0007'\u009c\u00c0\u00f3 \u008e3\u0091\u00be\u0085)\u00ea\u000fYve9l\u0081^\u0016g\u000e,\u00b3\u0099**}\u00c0\u00e3\u00a4\u008c\u00b8\u0019v\u00e9\u0010\u0001\u0011\u001f\u00ef2a\u00ec\u00aa]\u00acsv\u00be\u00c3\u00c1\u00e6\u0010\u00bbO2\u000eV\u00ef\u0013k\u00a6cXz\u00e7\u00d3M\u00ee\u0010\u008a\u00da\u00c9p\u00a04\u0001\u0015-D\u009d\u0089;\u00e3\u00d1H S\u0081a\f,a\u00fa\u0015v\u0096]\u000f\u0018\u00c4\u0013s\u00b3\u00f0\u00b2\u00c3\u00f6Me\u001e5m\u00be\u0015y\u00c0\n\u00a3(\u009a\r\u0098\u0099\u00fd@\u00ee\u0001\u00b8z!#g\u00848[\u00e1\u0093\u00ee\u00ed)\u00b1\u00a5JM\u00ef\u00b0m\u00f4\u00a9\u0001&\u00e8Qh\u00c7\u00a9\u00ebd\u0018 \u00e2\u00a0&y\u00ad-Xv\u00c0\u00b2\u00e5\u00e1\u00f8\u00f0\u0007\u00c8\u00f6\u0094>\u001a9\u00a26\u0017\u00b3\u0013\u00ff\u0006q\u00ad9\u00d4\u0010\u00cb_\u00a2\u00a5\u00bb\u00e9d\u00fe,\u00b4\u00c1\u00dd!g\u00d0-\u00184_\u0014\u00e8\nB\u0088\u00f9P\u00ef{'\u0096\u00c5\u0001usy\u0087P\u0015V_\u00a50\u00a2\u008b@\u00a1z;\u00bcGo\u00c2\u008d\u001c\u00d6\u00fc\u00a1\u00e6o7z\u00de4\u00ca\u0096\u00e1\u0095\u00a3\u00ff\u0006\u0010\u00a1fs\u00d7%E\u0088\u00daZ\u009e\u00c1\u00be`\u000b\u0084\u0084r\u0099C !O\u00cb\u0080g\u00d2\u00c5\u0084\u009bD!`5P\u00c9\u00f1\u0013){\u009a\u00cb\u009e\u00b1=\u0088\u0094\u00ac\u00ef\u0014(\u001dL8@\u00dc\\.*\u00a8b\u00fc\u00b91SJ\u00c3\u00bb\u00c0i\u00d9Q\u0002\u00b7=\b\u00ea\\\u00c6\u00d4\u00d6\u00bf\u0003\u0014\u0014E2\u000e\u0082\u00dc\u00a4+C\u0094]\u00c2\u00a4t\u001e\u00f5\u001fvi\u0001\u0011\u00e2M\u00b4$\u008a\u0010\u00ed\u000ee\u0082\u00ed\u0006\u00c9\u00d2\fH\u008cQ\u00e4\u00b3\u0007b\u0010\u00d9'\u00aa\"u\u00c4P\u0097\u007f\u00ee\u001e\u00d5$\u009c\u00eb\u0098 \u001c\u0019[\u00c4\n\u0005t\u0005\u001c\u0012\u00e5b9\u0083l\u009cD\u001e\u0013\u00f7Y\u0082\u00faY\u001d\u00ce\u008e\u00be'\u00dd\u0013\n \u00a3\u001a\u00b60\u0000y0\u0006{o>\\#\u00d7\u00a6\u00e1r\u00f7\u00da\u00f3/\u00ef\u009f\u00f5\u00b9\u001b \u00f3\u0002\u00ac\u0093\u00bc \b\u0081_h\u001b\u0095\u0091>`&\u00c7\u0082W\u001b\u00e0\u00f2\u001f\u00b6\u00a5?C\u00f4\u0003\u0087-\u00fee\u009cc\u00da\t40/0\u00c0\u0010\u00c5\u008f\u00ccL\u00ff\u00e9AP\fP\u007f\u00af}g\u00d9X\u000f\u00de\u00d5 \u009eZ\u00a5\u00c2\u0083%\u00c8D\u00de\u0089\u00a1\tI,\u00cb\u0081\u00a4\u00b7\u00c0\u0018.\u00ea\u00d7\u00c7\u0018\u00f1\n\u009c\u0090\u00b1`iF\u00e9C\u00ae\u00a8\u00e9\u00b18X\u0080\u00b6^\u00c1\u0085t\u00b6\u00e7\u0018q^yG\u000e\u001c\u0089H\u0002){No\u00ae:\u00dc\u007f.\u00ec\u008b\u00ad\u00d9\u0081, \u00e6\u0014V\u008e\u00b1\u0001~\u00c6r\t\u00a8\u0089\u00c1C\u00ca\u00a4\u00a9/\u00e4\u00e8\u00a7\u0010\u00dc\u00f7)\u0011\u00f6\u00fd^o\u007f\u00a48E\u00b5\u00e3T\u00aem\u0087 \n\u0019\u0014\u0000\u0006\u00ca\u00ef\u00cf7.\u00ed\u00ca%E\u001e8\u0094&\u00f7/\u00c3\u0084#\u00f7\u00a0\u0007\u00d3\u00cb;z\u008a\u001a\u00d9\u0093\u00a7C\u009a\u0007Y\u0017\u000bS\")\u0084\u0082[%(\u00ec\u00c3\u00e6\u00a99\u00d7\u009d\r\u00a9\u00df\u009d\u00d8\u0087\u00ae\u00f9>\u00b0#I\u00d2\u00dc\u00b3\u00e2\u0001\u0093B\u00c7?\u00a2i\u00dc\u00c8`9e\u00c6\u00d13\r#(\u00f7\u00d7\u00e9j\u0019\u00ec\u00b7\u00a0Y\u00af`\u00f0\u00e0 \u00a9l\u00d1\u0095w\u0019\u00d0\u001ef\u0081\u0010Uyp\n\u00bf\u00a7\u009c\u00b7<\u00b3$\u00ea\u00a2\u0006i\u0010I\u0003N*\u00e8\nR\u009a_7\u0082R\u00a0Z\u00da\u00cf@\u00ab6#_\u00f9\"Ub\u00f5s\u00bc\u0091i\u000fD\u008c\u00c2f\u000e\u00fd^F\u009aN\u00eb\u008dQ~(\u0014\u00a0g\u00b1o[\u00bd\u00da\u00a2k\u0090ki\u00956\u00aa\u00a2\u00ab\u0088\u0014I\u00eb\u009fW\u00e3\u000f\" \u00c3\u00c6\r \u00c0\u0011\u00d0 \u001am\u00a3\u00bc\u001e:h\u00bd\u001dX\u0004\u00cb\u00f4\u00a2z\u00b09\u00a2\u001b\u009b\u00e4{=\u00e2~&\u0013\u001b\u00c9Y\u0098\u00c8\u0018\u00d9N\u00af\u000f\u00db\u00f3\u00f4\u00ef\u00b8j\u00b1\u00f1\u00ab\u00cb\u00ac\u00b1\u00d0\u00f0,\u00ec\u00b5\u0002\u00aeK\u0010\u00a8\u00a6\u0007\u00f1\u0089\u00f1h\u00d9\u00ea.\u00f0^\u00d5\u000b\n,(\u0095}g;\u00cc\u00f33\u00a0\u00af\u0080R\u00ad\u00d6\u0082\u00c85\u0091>\u001b-y\u00e2\u00e4x]_\u00b6\u0091{K\u001dl\u00adm\u00d9\u00f4P\u00dc\u00d4\u00fe\u00108\rGv\u00a19Q\u00aa\u00c8\u00a6Y\u0091\u00d7S\u001d\u000b\u0010\u0095D\u00f2\u00d3\u0098$\u00ab\f\u00ce\u000f\u0085t3\u001d&\u000e N\u00ae\u009a\u00b0\u0012\u00a7\u00c22\u00b7\u0087\u00a7\u0093^\u00dc\u000b\u00b5\u0096\f\u0004\u00aeha4\u0080\f\u00cb|\u00c5\u00b1J\u009f\u00c0 y\u0001\u0098*\u00c3J\u00d5u)\u00daH\"\u00b2\u009a\u00dd\u0088<\u000e\u00d7\f\u00ab\u008b\u00fb\u0099\u00e8W\u0099\u00de\u0084\u00d8\u009a\u00d7 \u0019\u00d8\u00f1\u00f1\u0006`\u00c9\u000b\u00cf\u008fl;\u00ff\u000f\u00bf\u00e3\u00a9\u00ea\u00d8\u00e8\u0018EW\u008aA\u0096\u008523\u0012\u00fc\u00e8\u0018\u001a_\u0007s\u0090\u00a8!o\OBFSTR`\u00fa\\jo\u00ae\u00f0\u009cH\u0081\u00ca\u00e7Pj \u00ab\u0007\u00ec\u00c2\n|C\u00dc\u00ca\u0091y\u00d2\u00a3\u0082\u00f3\u00a7\u0080\u00a5\u00d0z\u00e0\u0014\u00eaD\u00df\u00b9\\\u0002\u009f<wu \u0082\u0006K\u00ef\u00fe\u00b2\u000e\u0017E\u0012\u000f\u00cbq=\u00d5\u0007iz>\u00fblu>U\u009c\u00e1\u00ee\u001b\u0004\u008ev\u00ba\u0018\u001d\u0007.\u00c0D\u0007\u0099\u00c3\u00b5\u00b9\u00bb\b\u0010%\u00f4\u0007T\u00a9EH\u000b\u0099\u00e7#\u0010\u00e6\u00f1>\u00ae=\u009fw\u00a8\u0014\u0094\u001e$H\u00db\u00f4\u0001\u0010C'\u0018\u0002\u0002\u00f3\u0007\u00a9\u001a~\u00a3\u00c6\u00fd|\u00e8V \u000f7\u00e6l\u0084\u00a5b\t.\u00d6\u0086\\\u0098\u00853\u0014\u00ad-\u001a\u008e\u00d9S@w9\u0000\bv\u00ec\u0000{70\u00be\u0084!\t\u0081\u0000\u0086\u009f\u00ea\u00b3\u00aa\u001d\u0013&\u00c8\u00b2\u00e2|H\u0084\u0019\u001at\u00aa\u001a\u00a2t\u00c2X!\u00a23\u00f41o\u001a\u00aa\u00c3&E\u00f6B\u001e\u00a9\u00de\u00a0\u00c2\u00de\u0010 a\u00b9\u00db\u00e6\u001c\u00a61p\u0013_\u00fe\u00f2\u00bb\u00cf\u00cd \u001c\u0010\u00cb/Bc&\u008b\u0018\u00d1\u00a08e\t\"\u00a3z7\u00e3\u008cgt\u008e\u00fex\u001e<\u0095t\u009e\u00aet\u0018\u008e\u00ebV\u00a0t5\u00b1J\u00b8\u00ab!\r}\u0011\u009aM\u0086-\u0094@\u00d0\u00a7\u009a\u009e(\u00bb\u00ac\t\u0001[\u00e6\u00e9\u00cb2+P\u0002\u000b4\u00ce\u00cbq\u009c\u0080[\u00a6#~\u00afo\u00e7\u0086P_\u00c8\u00f7\u0095\u00fd\u00fae\u00b0\u00f1\u00aa\u00cd  \u0091M\u0090#Y<\u00f9\u00aa\t\u0083o\"\u00b0\u009dQ\u00f0?\u00b9\u0098\u001bw\u00de\u00e6\u00aaa\u00cd$\r>\u000f\u00ca\u00d1\u0018,\u0083\u00fd\u00a6\u00e4\u0096>\u0005M\u00ad\u00d1\u0088\u00ef<\u00cd\u0091\u00eb\u00cd\u00e1\u00d2\u0096V\u00b5\u00c7\u0010\u0084\u00c6\u0098\u0094~\u00f3<s\t\u00e4g\u00ef\u0017:\u0086j";
                        var17_10 = "->\u00ac\u00c0\u00e8 rD\u00e2c=3W\u00c2=\u0011o\u00a3\u0083\u00e9\u00f3N'\u00bd\u00c7i\u00bfr84:\u0090\u00bc\u00bc2\u00e5\t\u00ee\u00bba\u00aeZ\u00f6\u00b0YO]p\u00d1\u00a6)|K\u00f0\u00de\t\u0018\u008fo\u00b99\u0001c\u00edL~\u00a2R\u0013\u00c2\u00f8=Y\u0010\u00d1\u00a3s\u0085\u0005\u0099\u0087\u0010C[{\u00fe6\u00be\u0092\u0003M\u00dd\u00bb7Tub\u00de\u0010\u00b1a\b\u008f\u00f8\u00b5q\u00ded\u00fb\u0019\u00df'\u0094\u00fe\u00dc X\u00d0R\u008e\u00bb\u00c7\u00f2p\u00dd\u0002\u00ec\u00c8\u00a0c\u00ac\u00d3Yd\u00d8+\u0085\u0084}\u001a\u008a\u00e7R\u008f\u00de\u00db\u00d2a \u001e\u00a3\u00a8]-\u00cd\u008b6C&\u00e9r\u00c6\u00c9\u00e7\u008eB\u00fc\u00d7\n\u00a62!\u001fCO\u00ae\u0099f\u00cb\u009b*\u0010\u00de\u0085\u00ed\u00ee\u00ac\u0088t6\u008d\u0001\b\u001a\u00f9\u0019B\u00eb\u0010A\u0015\u00a5\u00f9\u0019n\u00de\u00f2w\"\u0092\u00cf?\u00bfj\u000b i\u00e1\u00be\u001aJ~(\u00c0Si0\u00a5Y\u00da,n\u00cc\u0081\u00d2\u00c1P\u00b1*\b\u00b4\u00e8Y\u00d0\u00e3\u001b\u008e\u0087 \u00b8JD?\u00c0\t\u00c2\u00e3\u000fo\u0004e'\u00ba\u00ea\u00c9\u00cc\u00b7\u008d\u00d9q\u00bd\u0088\u00cc}\u00a2\u00c7i\u00ea\u00d5\u00a6\u00ea\u0018V\u0087&\u00c5 '\u00bcW\u00f1I\u00a0{\u00f7\u009b\f\u00b2w\u00e2\u009e\u00d6\u0084o\u00a5\u00d7\u0018\u00e8\u0018\u00d1\u00b3\u00f3\u0014L\u00aa9F\u00be\u00a5\u00d0\u00fa\u00fd\u001d\u0003wC7\u0089\u008e\u00af\u00c3\u0010\u00fdA\u001a.\u00d8\u00b6@Kq\u00eeM_B\u00f7\u0095Z\u0010\u00d1Z\u00f7\u00e1\u00e7K\u00ea\u0016f\u00fe\u008d\u008c\u00ad\u0019\u00fd>8\u00e9\u00fd\u00e4/{\u00cb\u00d6\u00f2\u00a4s\u009c\u00cev\u00a0^7\u001bf$KQ`\u00ed\u00ca\u00a9\u00f6\u0005p\u00152\u00b4\u00b3{\u0011#r\u00a9n\u00aa\u008b\u00ebw\u00b4\u00d2\u0082\u00a1/azo\u008f\u00a2\u00b1\u00af}\u0091 \u00a2\u00e9\u00d6$\u00d1\u00a94\u00f2]\u0016o\u000fw$\u00fe\u0092\u0013\u00b6\u00d0\u00bc\u00c8\u00015\u0081e\u008a\u00b1\u0084\u0006_>E\u00104q\u00cf\u0011\u00ee\u00ab\u009b\u0084\u00c0z\u0004-g\u00b9\u008c40\u00f6\n[\u0096c \u009d\u00f5\u0094\u00e1*\u00a7\u00fa',\u0089\u00e4S,\u00e9\u00fe\u00d8\u0080vT\u00db\u00ee\u0015\u001c\u0014\u00dd\u00cc\u00ce\u00a0S\u0080\u000el@\u00f0\u00da,\u00a3\u00f8\u001b\u00a6u\u001c\u0018\u00eb>l~Hk\u00a6\u00b1\u0011%\u0019\u00e2\u00a5\u009a\u0081\u0010\u00f5h\u0097;\u009d0\u00b0X\u0018\u00bb\u00d2o\u000e\u00d9)x\u00f1\u00be\u00ae\u00d4<o\u000b\u0005\u00f8%>\u00df\u00a8\u00e5\u00eaJ\u00b1(\u00b7\u00c3Em#\u00f9-\u007f`\u008c\u00bf\n\u0084\u00aa6&\u00ae\u00c1&``3\u00e6\u001b\u00c5\u00e6V\u001c\u0098\u00ea\u00f5\u001f\u00fe7\u0089U\u001a\u00e2Z~\u0018O\u00ec=!\u009c\u00b7\u00d9\u0092\u00aet\u00a5RR-M\u00c6oW\nB\u00a3\u0006\u0083(\u0010\u00ce}\u0087p\u001e\u00b35\u0091\u00f9\u00a7\u009ai.\u008f\u00c1V\u0018\u00f8\u009f\u00f0*\u00ea\u00dbi(\u0006\u00b4R\u00fa\u00eexI\u00e3\u00caz\u00b7\u00c1\u00fd\u00a1\u00e2\u0003 \u00a2\u00fd\u00db\u001eM`\u00cb|Z#WatermarkWidget\u00d0\u00be\u00aeo\u00dd\u00d2\u008f\u00d3\u00fd`B\u00bd\u00c0Z\"\u000f5~0\u0013\u00c2 ~f$\u00a4_\u00e1\u0013\u00e5\u0010LE\u0018L\u00a2\u00ee\u00cd\u00dbV\u0005\u00e5\u00fc\u00c0z\u00d9D\u001f\u00d1A\u009a[\u00f0^ \u0012A,\u00b8,\u0010\u009d\u00e6\u00f4\u00c2\u00b0\u00ee\u00e7\u00df|\u0090\u0084\u001f\u00f9\u00d8\u0083\u00c1u\u00c9\u0086\u00f7\u0002\"f\u0007\u00c0\u00cb s\u000bt\u00a5\u00ff\r>\u0084\u00a2?L\flU\u0082\u00b0LE\u00f1E\u008fj\u0093\u00b0\u0001j\u00ba\u00a4\u0082A\u00dc\u00d8(\u0098\t\u0019\u0084X<_\u00b7\u00c5uz\u00e1\u00bfCy\u00bdG>\n\u00c4\u00bc\u0015\u0080\u00f4\u00c3\u0000\u00e9\u00e0a,\u0018\u0092\u00f3j\u00d8l\u00baT\u0000\u00e0\u00186\u00a3\u00d7\u001b\u00c7\u00ba.4\u0011\u008cp\u00bd,\u00b3\u00b9,K\u00ae\u00fe\u0012\u00a6d\u00df\u00c7\u0010\u0001\r\u00d6sVw\u00ef\u0097g\u0088\u00f2u\u00b9I\u0098V \u00b4\u00f8\u00e8\u00c6\u0018\u0002tO\u00d4\u00bc\"\u00d3\n\u00c5\u00e3Y\u008c\u00e8\u008e\u00a1\u00b9{\u00df9\u00aa\u00f3\u00f62\u0091,\u008b\u0081(\u00f6\u00c9\u0099\u00ac\u0083\u00d5\u0001Sw2\u0017\u009c\u00d6(\u0094eS\u00b6EM\u00e2'\u00d6\u0015\u00f9(\u00f2i\u0007xn\u0096\u001e*&\u0015<\u0011\u00bd\u0097 zF\u00eaS:\u00d3\u001d`\u0019\u00f8&\u00a1C\u0099\u00ae\u00e5\u00e0\u00c4d\u0094V\t|lM\u00c1\u000e\u0006\u0015\u00df.\u00b9\u0018\u008d+\u00abX\u00c0\u00dd3\u0091\u00d3A\u00b4\n;_\u00e3r\u00fa\u0091Fv\u0003\u0010<\u0094\u0010\u009a\u00f7Y}\u0084\u0098N+\u0086u\u00cbG\u009cl\u00edP\u0018\u0087\u00f3\u000f\rM\u0010\u00d0\u0012S\u001c\u00ab`\u00f5\u001a\u00ac\u00ff\u0099&5\u0006\u00c3\u00c0\u0096\u0094 \u00dc\u00daD\u00f3\u00ba\u0005T\u001c\b\u0082\u00ed\u0003v\u00f0[\u00b5\u00f1\u0017\u00fcl\f!\u0081\u00fbS\u00a0\u00b4/\u00edm\u0087\\ \u00c3\u00b8\u00ed#\u00a6b\u00ed>\u0097w\u00b8\u0097(\u00e6\u00dd^7[\u00e7\u00d3\u0002\u0080Q&\u008bP\u00c6\u00c5\t\u00e4tE(\u00cd*\u00d6\u0019\u0098B\u00f3;)Jw\u008b0q\u00eb-m\u00f9\u00be\u00b9\u0017n\u0006\u00f03\u00a8\u00c1\u00b9U\u00b3k\u00d3\u00c1\u00a5[\u00eeO[WatermarkWidget\u0007(\u008bX\u0082\u0095\u0000\u0003/!\u00dc<&H\u00a9\u000ed\u0012\u00b2\u00dd\u00e4\u00da\u00f4\u0090\u0090\u00b5\u00c9\n\u00d9\u00c8\u00eb\u00cc\u00d4\u009f{J+\u00f3\u00bd\u00c5\u00dd\u0016\u0018\u0086\u00e1_\u00ca\u0014\u00c4\u008b\u0094\u008f\u00b3\u0087\u0099-a}\u00e7\u0084\u00fd\u00a7\u00a2\u009e\u00caaQ@\u00f3\u00a6\u000e9W\u00b3K&&\u00d4\u00199\u00da\u0096\u00b3r|Y\"\u00c6\u00af\u0094\u00b8|XH,\u0082\u00f6\u0005\u00d5\u00e2\"\u0018T\u0099AN<5\u00a2\u00d6\u00d3\u00bc$,\u0094^\u0081Zq00\u0097\u00ac\u0083kK\u00bbb\";.\u00cc\u0018\u0087\u001b\u00c5\u00f6\u00fb\u00f0\u00f6\u001c\u008e\u00b5\u00d8\u009b\u00b0f\u0015\u0016\u00f4\u0094\u00ec\u00e7\u00b9Y\u00e4\u00a48\u00ecdj\"jw\u00a63Qpm\u001b\u00bf@OD\u0013F\u0091W'9\u00e5M\u0012\u00faM\u00be9\u00b3\u00b17[U\u007f\u00f8G\u00d3\u0000;cu\u0011u\u00f7Q&\u00ddy8=k\u00f0X\u00e1\u00d3\u0018A6\u0084t\u0013\u0086|\u00d9\u0016\u00af\u009b\u008dpU5\u0007\u00b3\u0089e\u000eF\u00d4N+8\f\u00b7X\n]=\u00be\u00ab\u00e3\u00a5\u00d5\u00ea\u00ef\u009d9w uX\u008d.X'\u00b7\u009a\u009b<j\u00b5co\u00d12\u0018\u009e I\u0089~+]\u00f0\u008d\u00f8\u00cf\u00ac\u009b\u00da\u00b7\u0082\u00f4\u00de\u00e7\u009c\u00d6\u00ad@\u00a1\u00f7]t\u00f7jP|\u009a:H[\u00b3[\f\u008f\u00ce\u0004\u00c6\n<a\u0000\u00a5\u00c7rfc\\\u0096\u00ad\u00c3IZ\u0097\u00a7\u00c7\u00862`vE\u00f8H\u0083\u000b(\u00ae{\u00ba\u0016K_\u00a8\u00cer\u00f8\u00e2.W\u00eeq\"\u0088@NG`Cq\u0018l\u00a8\u00cb\u00ac\u00eav\u009dO\u0099?\u008f\u00bbP@\u001c.a\u0001_\u0014\u00d0\u00d0M\u00de \u00a4:!\u0017\u0086$\u00dfA\u0081\u00f8\u00b7\t\u001b\f^\u00b8\u00f9\u001a\u00c9\u0016\u00e3c|n\u00cf\u0013I6\u0007'\u009c\u00c0\u00f3 \u008e3\u0091\u00be\u0085)\u00ea\u000fYve9l\u0081^\u0016g\u000e,\u00b3\u0099**}\u00c0\u00e3\u00a4\u008c\u00b8\u0019v\u00e9\u0010\u0001\u0011\u001f\u00ef2a\u00ec\u00aa]\u00acsv\u00be\u00c3\u00c1\u00e6\u0010\u00bbO2\u000eV\u00ef\u0013k\u00a6cXz\u00e7\u00d3M\u00ee\u0010\u008a\u00da\u00c9p\u00a04\u0001\u0015-D\u009d\u0089;\u00e3\u00d1H S\u0081a\f,a\u00fa\u0015v\u0096]\u000f\u0018\u00c4\u0013s\u00b3\u00f0\u00b2\u00c3\u00f6Me\u001e5m\u00be\u0015y\u00c0\n\u00a3(\u009a\r\u0098\u0099\u00fd@\u00ee\u0001\u00b8z!#g\u00848[\u00e1\u0093\u00ee\u00ed)\u00b1\u00a5JM\u00ef\u00b0m\u00f4\u00a9\u0001&\u00e8Qh\u00c7\u00a9\u00ebd\u0018 \u00e2\u00a0&y\u00ad-Xv\u00c0\u00b2\u00e5\u00e1\u00f8\u00f0\u0007\u00c8\u00f6\u0094>\u001a9\u00a26\u0017\u00b3\u0013\u00ff\u0006q\u00ad9\u00d4\u0010\u00cb_\u00a2\u00a5\u00bb\u00e9d\u00fe,\u00b4\u00c1\u00dd!g\u00d0-\u00184_\u0014\u00e8\nB\u0088\u00f9P\u00ef{'\u0096\u00c5\u0001usy\u0087P\u0015V_\u00a50\u00a2\u008b@\u00a1z;\u00bcGo\u00c2\u008d\u001c\u00d6\u00fc\u00a1\u00e6o7z\u00de4\u00ca\u0096\u00e1\u0095\u00a3\u00ff\u0006\u0010\u00a1fs\u00d7%E\u0088\u00daZ\u009e\u00c1\u00be`\u000b\u0084\u0084r\u0099C !O\u00cb\u0080g\u00d2\u00c5\u0084\u009bD!`5P\u00c9\u00f1\u0013){\u009a\u00cb\u009e\u00b1=\u0088\u0094\u00ac\u00ef\u0014(\u001dL8@\u00dc\\.*\u00a8b\u00fc\u00b91SJ\u00c3\u00bb\u00c0i\u00d9Q\u0002\u00b7=\b\u00ea\\\u00c6\u00d4\u00d6\u00bf\u0003\u0014\u0014E2\u000e\u0082\u00dc\u00a4+C\u0094]\u00c2\u00a4t\u001e\u00f5\u001fvi\u0001\u0011\u00e2M\u00b4$\u008a\u0010\u00ed\u000ee\u0082\u00ed\u0006\u00c9\u00d2\fH\u008cQ\u00e4\u00b3\u0007b\u0010\u00d9'\u00aa\"u\u00c4P\u0097\u007f\u00ee\u001e\u00d5$\u009c\u00eb\u0098 \u001c\u0019[\u00c4\n\u0005t\u0005\u001c\u0012\u00e5b9\u0083l\u009cD\u001e\u0013\u00f7Y\u0082\u00faY\u001d\u00ce\u008e\u00be'\u00dd\u0013\n \u00a3\u001a\u00b60\u0000y0\u0006{o>\\#\u00d7\u00a6\u00e1r\u00f7\u00da\u00f3/\u00ef\u009f\u00f5\u00b9\u001b \u00f3\u0002\u00ac\u0093\u00bc \b\u0081_h\u001b\u0095\u0091>`&\u00c7\u0082W\u001b\u00e0\u00f2\u001f\u00b6\u00a5?C\u00f4\u0003\u0087-\u00fee\u009cc\u00da\t40/0\u00c0\u0010\u00c5\u008f\u00ccL\u00ff\u00e9AP\fP\u007f\u00af}g\u00d9X\u000f\u00de\u00d5 \u009eZ\u00a5\u00c2\u0083%\u00c8D\u00de\u0089\u00a1\tI,\u00cb\u0081\u00a4\u00b7\u00c0\u0018.\u00ea\u00d7\u00c7\u0018\u00f1\n\u009c\u0090\u00b1`iF\u00e9C\u00ae\u00a8\u00e9\u00b18X\u0080\u00b6^\u00c1\u0085t\u00b6\u00e7\u0018q^yG\u000e\u001c\u0089H\u0002){No\u00ae:\u00dc\u007f.\u00ec\u008b\u00ad\u00d9\u0081, \u00e6\u0014V\u008e\u00b1\u0001~\u00c6r\t\u00a8\u0089\u00c1C\u00ca\u00a4\u00a9/\u00e4\u00e8\u00a7\u0010\u00dc\u00f7)\u0011\u00f6\u00fd^o\u007f\u00a48E\u00b5\u00e3T\u00aem\u0087 \n\u0019\u0014\u0000\u0006\u00ca\u00ef\u00cf7.\u00ed\u00ca%E\u001e8\u0094&\u00f7/\u00c3\u0084#\u00f7\u00a0\u0007\u00d3\u00cb;z\u008a\u001a\u00d9\u0093\u00a7C\u009a\u0007Y\u0017\u000bS\")\u0084\u0082[%(\u00ec\u00c3\u00e6\u00a99\u00d7\u009d\r\u00a9\u00df\u009d\u00d8\u0087\u00ae\u00f9>\u00b0#I\u00d2\u00dc\u00b3\u00e2\u0001\u0093B\u00c7?\u00a2i\u00dc\u00c8`9e\u00c6\u00d13\r#(\u00f7\u00d7\u00e9j\u0019\u00ec\u00b7\u00a0Y\u00af`\u00f0\u00e0 \u00a9l\u00d1\u0095w\u0019\u00d0\u001ef\u0081\u0010Uyp\n\u00bf\u00a7\u009c\u00b7<\u00b3$\u00ea\u00a2\u0006i\u0010I\u0003N*\u00e8\nR\u009a_7\u0082R\u00a0Z\u00da\u00cf@\u00ab6#_\u00f9\"Ub\u00f5s\u00bc\u0091i\u000fD\u008c\u00c2f\u000e\u00fd^F\u009aN\u00eb\u008dQ~(\u0014\u00a0g\u00b1o[\u00bd\u00da\u00a2k\u0090ki\u00956\u00aa\u00a2\u00ab\u0088\u0014I\u00eb\u009fW\u00e3\u000f\" \u00c3\u00c6\r \u00c0\u0011\u00d0 \u001am\u00a3\u00bc\u001e:h\u00bd\u001dX\u0004\u00cb\u00f4\u00a2z\u00b09\u00a2\u001b\u009b\u00e4{=\u00e2~&\u0013\u001b\u00c9Y\u0098\u00c8\u0018\u00d9N\u00af\u000f\u00db\u00f3\u00f4\u00ef\u00b8j\u00b1\u00f1\u00ab\u00cb\u00ac\u00b1\u00d0\u00f0,\u00ec\u00b5\u0002\u00aeK\u0010\u00a8\u00a6\u0007\u00f1\u0089\u00f1h\u00d9\u00ea.\u00f0^\u00d5\u000b\n,(\u0095}g;\u00cc\u00f33\u00a0\u00af\u0080R\u00ad\u00d6\u0082\u00c85\u0091>\u001b-y\u00e2\u00e4x]_\u00b6\u0091{K\u001dl\u00adm\u00d9\u00f4P\u00dc\u00d4\u00fe\u00108\rGv\u00a19Q\u00aa\u00c8\u00a6Y\u0091\u00d7S\u001d\u000b\u0010\u0095D\u00f2\u00d3\u0098$\u00ab\f\u00ce\u000f\u0085t3\u001d&\u000e N\u00ae\u009a\u00b0\u0012\u00a7\u00c22\u00b7\u0087\u00a7\u0093^\u00dc\u000b\u00b5\u0096\f\u0004\u00aeha4\u0080\f\u00cb|\u00c5\u00b1J\u009f\u00c0 y\u0001\u0098*\u00c3J\u00d5u)\u00daH\"\u00b2\u009a\u00dd\u0088<\u000e\u00d7\f\u00ab\u008b\u00fb\u0099\u00e8W\u0099\u00de\u0084\u00d8\u009a\u00d7 \u0019\u00d8\u00f1\u00f1\u0006`\u00c9\u000b\u00cf\u008fl;\u00ff\u000f\u00bf\u00e3\u00a9\u00ea\u00d8\u00e8\u0018EW\u008aA\u0096\u008523\u0012\u00fc\u00e8\u0018\u001a_\u0007s\u0090\u00a8!o\OBFSTR`\u00fa\\jo\u00ae\u00f0\u009cH\u0081\u00ca\u00e7Pj \u00ab\u0007\u00ec\u00c2\n|C\u00dc\u00ca\u0091y\u00d2\u00a3\u0082\u00f3\u00a7\u0080\u00a5\u00d0z\u00e0\u0014\u00eaD\u00df\u00b9\\\u0002\u009f<wu \u0082\u0006K\u00ef\u00fe\u00b2\u000e\u0017E\u0012\u000f\u00cbq=\u00d5\u0007iz>\u00fblu>U\u009c\u00e1\u00ee\u001b\u0004\u008ev\u00ba\u0018\u001d\u0007.\u00c0D\u0007\u0099\u00c3\u00b5\u00b9\u00bb\b\u0010%\u00f4\u0007T\u00a9EH\u000b\u0099\u00e7#\u0010\u00e6\u00f1>\u00ae=\u009fw\u00a8\u0014\u0094\u001e$H\u00db\u00f4\u0001\u0010C'\u0018\u0002\u0002\u00f3\u0007\u00a9\u001a~\u00a3\u00c6\u00fd|\u00e8V \u000f7\u00e6l\u0084\u00a5b\t.\u00d6\u0086\\\u0098\u00853\u0014\u00ad-\u001a\u008e\u00d9S@w9\u0000\bv\u00ec\u0000{70\u00be\u0084!\t\u0081\u0000\u0086\u009f\u00ea\u00b3\u00aa\u001d\u0013&\u00c8\u00b2\u00e2|H\u0084\u0019\u001at\u00aa\u001a\u00a2t\u00c2X!\u00a23\u00f41o\u001a\u00aa\u00c3&E\u00f6B\u001e\u00a9\u00de\u00a0\u00c2\u00de\u0010 a\u00b9\u00db\u00e6\u001c\u00a61p\u0013_\u00fe\u00f2\u00bb\u00cf\u00cd \u001c\u0010\u00cb/Bc&\u008b\u0018\u00d1\u00a08e\t\"\u00a3z7\u00e3\u008cgt\u008e\u00fex\u001e<\u0095t\u009e\u00aet\u0018\u008e\u00ebV\u00a0t5\u00b1J\u00b8\u00ab!\r}\u0011\u009aM\u0086-\u0094@\u00d0\u00a7\u009a\u009e(\u00bb\u00ac\t\u0001[\u00e6\u00e9\u00cb2+P\u0002\u000b4\u00ce\u00cbq\u009c\u0080[\u00a6#~\u00afo\u00e7\u0086P_\u00c8\u00f7\u0095\u00fd\u00fae\u00b0\u00f1\u00aa\u00cd  \u0091M\u0090#Y<\u00f9\u00aa\t\u0083o\"\u00b0\u009dQ\u00f0?\u00b9\u0098\u001bw\u00de\u00e6\u00aaa\u00cd$\r>\u000f\u00ca\u00d1\u0018,\u0083\u00fd\u00a6\u00e4\u0096>\u0005M\u00ad\u00d1\u0088\u00ef<\u00cd\u0091\u00eb\u00cd\u00e1\u00d2\u0096V\u00b5\u00c7\u0010\u0084\u00c6\u0098\u0094~\u00f3<s\t\u00e4g\u00ef\u0017:\u0086j".length();
                        var14_11 = 56;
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
                            var18_7[var16_8++] = StorageEsp.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u0005\u00ee\u00c29\u0081D\u00a1\u00c6\u00e7\u00e3?y\u0002\u00e6`c\u0004DP\u001b\u001b\u0083Q\u00b4\u0081\u00d3L\u00ff\u0000\u00cd\u001cl\u0085\u00ab\u000b\u00d0\u0084\u00f3\u00fb\u00d6\u008f\u00fe\u00f07`\u00d7\u0019`(4\u00b5\u0014)\u0019\u001e\u00b84F\u007f\u00e8\u00ce\u00e2\u0085\u00f0\u0015\u007f\u0088\u009b/\u00e2\u00cb!Q\u00d7\u00e8\u00b6\u00cb\u00ef\u00f49_5\u00ed\u00f5k\r\u001c_ ";
                            var17_10 = "\u0005\u00ee\u00c29\u0081D\u00a1\u00c6\u00e7\u00e3?y\u0002\u00e6`c\u0004DP\u001b\u001b\u0083Q\u00b4\u0081\u00d3L\u00ff\u0000\u00cd\u001cl\u0085\u00ab\u000b\u00d0\u0084\u00f3\u00fb\u00d6\u008f\u00fe\u00f07`\u00d7\u0019`(4\u00b5\u0014)\u0019\u001e\u00b84F\u007f\u00e8\u00ce\u00e2\u0085\u00f0\u0015\u007f\u0088\u009b/\u00e2\u00cb!Q\u00d7\u00e8\u00b6\u00cb\u00ef\u00f49_5\u00ed\u00f5k\r\u001c_ ".length();
                            var14_11 = 48;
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
                            var18_7[var16_8++] = StorageEsp.b(var19_13).intern();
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
                StorageEsp.d = var18_7;
                StorageEsp.e = new String[101];
                StorageEsp.x = new HashMap<K, V>(13);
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
                var6_16 = new long[67];
                var3_17 = 0;
                var4_18 = "m\t\u0011\u00f2\u00fd\u00daJ\u00f4w\u00b6eht\u0081\u00b9\u00ac_\u00dd\u00d3\r\u00d3.\u00e5\u00e4\u00b4;l(\u00f6\u00e6\u008b\u00b2\u00d9F\u00c0\u001e==_\u00e7\u0019HKVi\u0005\u00cc\u00ef\u0086\u00d0\u00e6M\u00dc\u00de\u00df\u0091\u00ffO^0\u00d7\u0084\u00cc\u00bb?\u008bc\u00d2z\u00ecr\u00cc\\/Bg\u00c2\u009cU7\u00eeZM+ \u00e2Dt\u00c7\u0094\u00fa\u00f4r2\u009e\u00c9\u00ce\u00c7\u009d\u0016Uv\\f\u0097\u00cd\u00e5\u00f3\u00b1\u008e\u00a4\u00cc\u00c9\u00b2u\u00c3:\u0086\u00d5Ny\u00de\u00be$\u00a6\u00dd\u0003\u0092$;\u00e7\u0019\u0004\u00f4j\f\u00d4\u0015\u0096uM\u00f8\u00b5\u00e8\u00c2\u0096\u00c1\u00d1+\u00ad\u008f\u0092\u0007\u00c4\u001a\u0014\u00a1\u001d\u009a\"jQ}\u00a3\u001c}\u0019#S\u0086\u00e1\u00ae\u009d\u00a8Ao\u0099\u0015\u0017pd[WatermarkWidget\u0080\u00063\u0082\u00a1\u00d4\u001d,\u00c5\u00a2s\u008e\u0086ij\u0018\u0096\u0017KO\u0089\u00fa\u00e2\u00f13Ap\u0090\u00bc\u00ba\u00a9\u00e0\n\u00b8\u00e2d\u00cd\u0097W`\u0085\u0013f\u008f\r\u00f0\u0018\u00e3\u00f4\u0012\u008c/\u00be\u0094\u00de\u00be&gE0T\n)\u0089\u00db\u00bfo~}\u00f8\u001b\u00b6\u0086\u0014P\u00e6\u0015\u00b8\u00d6E\u00c3\u00f8n\u0013\u00da\u0007\u00a3\u00b2\u00f8\u00c0\u0097(Y[\u0086\u0017\u0083|\u001a#,`\u00d6\u00ed\u0016`r\u00e3\u00cc\u00d3\u00a0\u00b1\r\u00fa\u00fef\u00c2\u00f0\u001a\u009f\u0088\u0098)\u0080\u0005e\u00a0\u00da\u00f9\u00aa\u00bc\u0095\u00f8+gHJ\u00ea\u00b7l\u00a0\u00cf\u00dd\u00fai`\u00c0\u00c6\u000f\u00ff}\u008a\u00a6\bVk\u00ebd\u00e4P\u0083\u001b\u00b1\u00de.\u009d\u00dd\u00fe\u008b\u001dk\u00b9+\u00b0\u00c1\u009e\u0005||`\u00acb\u00e5^\u00e6\u0083\u001c\u00b5\u0088\u001db\u00f9\u0006\u00c3\u00b8+s2|\u00fc\u0001A7\u00866\u001b\u00ceQH\u00d4\f\u00d3[\u00f1\u00b8\u00cd\u00d0\u00fc\u0005WM)\u00cd \u009a\u0083\u0085T\u0098L\u00c7\u00cep\u00dd\u00e2\u00a8}\u00f1\u000f\u00d7\u0093\u00fe\u00c2((\u00c4[\u00f3c)\u009bk\u00a5 \u009c\u0093\u00c6\u00b0<\u00f3\u00f4y\u00fe>\tT\\\u00ac{\u0011-\u00947\u00cd\u00df\u00fa\u00a5\u00eb\u0094\u008cZ\u00bbNh\u008c\u0096^\u00c3G\u00964\u00c8o\u00951\u00e3/9\u008b\u009cc\u00edz|\u00da \u0099\u00c5!\u0094\u00f8s;\u009cq\u0083.\t\u00ec\u009b\u00130{\u00b4\u00feJ\u009f#\u00ea\u0088/\u00b4\u001c!\u00c1\u0019\u00bb";
                var5_19 = "m\t\u0011\u00f2\u00fd\u00daJ\u00f4w\u00b6eht\u0081\u00b9\u00ac_\u00dd\u00d3\r\u00d3.\u00e5\u00e4\u00b4;l(\u00f6\u00e6\u008b\u00b2\u00d9F\u00c0\u001e==_\u00e7\u0019HKVi\u0005\u00cc\u00ef\u0086\u00d0\u00e6M\u00dc\u00de\u00df\u0091\u00ffO^0\u00d7\u0084\u00cc\u00bb?\u008bc\u00d2z\u00ecr\u00cc\\/Bg\u00c2\u009cU7\u00eeZM+ \u00e2Dt\u00c7\u0094\u00fa\u00f4r2\u009e\u00c9\u00ce\u00c7\u009d\u0016Uv\\f\u0097\u00cd\u00e5\u00f3\u00b1\u008e\u00a4\u00cc\u00c9\u00b2u\u00c3:\u0086\u00d5Ny\u00de\u00be$\u00a6\u00dd\u0003\u0092$;\u00e7\u0019\u0004\u00f4j\f\u00d4\u0015\u0096uM\u00f8\u00b5\u00e8\u00c2\u0096\u00c1\u00d1+\u00ad\u008f\u0092\u0007\u00c4\u001a\u0014\u00a1\u001d\u009a\"jQ}\u00a3\u001c}\u0019#S\u0086\u00e1\u00ae\u009d\u00a8Ao\u0099\u0015\u0017pd[WatermarkWidget\u0080\u00063\u0082\u00a1\u00d4\u001d,\u00c5\u00a2s\u008e\u0086ij\u0018\u0096\u0017KO\u0089\u00fa\u00e2\u00f13Ap\u0090\u00bc\u00ba\u00a9\u00e0\n\u00b8\u00e2d\u00cd\u0097W`\u0085\u0013f\u008f\r\u00f0\u0018\u00e3\u00f4\u0012\u008c/\u00be\u0094\u00de\u00be&gE0T\n)\u0089\u00db\u00bfo~}\u00f8\u001b\u00b6\u0086\u0014P\u00e6\u0015\u00b8\u00d6E\u00c3\u00f8n\u0013\u00da\u0007\u00a3\u00b2\u00f8\u00c0\u0097(Y[\u0086\u0017\u0083|\u001a#,`\u00d6\u00ed\u0016`r\u00e3\u00cc\u00d3\u00a0\u00b1\r\u00fa\u00fef\u00c2\u00f0\u001a\u009f\u0088\u0098)\u0080\u0005e\u00a0\u00da\u00f9\u00aa\u00bc\u0095\u00f8+gHJ\u00ea\u00b7l\u00a0\u00cf\u00dd\u00fai`\u00c0\u00c6\u000f\u00ff}\u008a\u00a6\bVk\u00ebd\u00e4P\u0083\u001b\u00b1\u00de.\u009d\u00dd\u00fe\u008b\u001dk\u00b9+\u00b0\u00c1\u009e\u0005||`\u00acb\u00e5^\u00e6\u0083\u001c\u00b5\u0088\u001db\u00f9\u0006\u00c3\u00b8+s2|\u00fc\u0001A7\u00866\u001b\u00ceQH\u00d4\f\u00d3[\u00f1\u00b8\u00cd\u00d0\u00fc\u0005WM)\u00cd \u009a\u0083\u0085T\u0098L\u00c7\u00cep\u00dd\u00e2\u00a8}\u00f1\u000f\u00d7\u0093\u00fe\u00c2((\u00c4[\u00f3c)\u009bk\u00a5 \u009c\u0093\u00c6\u00b0<\u00f3\u00f4y\u00fe>\tT\\\u00ac{\u0011-\u00947\u00cd\u00df\u00fa\u00a5\u00eb\u0094\u008cZ\u00bbNh\u008c\u0096^\u00c3G\u00964\u00c8o\u00951\u00e3/9\u008b\u009cc\u00edz|\u00da \u0099\u00c5!\u0094\u00f8s;\u009cq\u0083.\t\u00ec\u009b\u00130{\u00b4\u00feJ\u009f#\u00ea\u0088/\u00b4\u001c!\u00c1\u0019\u00bb".length();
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
                    var4_18 = "\u00d6\u0007q\u0092\f+T\u00b6,\u00b64i]r\u00ed8";
                    var5_19 = "\u00d6\u0007q\u0092\f+T\u00b6,\u00b64i]r\u00ed8".length();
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
        StorageEsp.r = var6_16;
        StorageEsp.v = new Integer[67];
        3224175898278529920L ^ var20;
        var30_24 = new KProperty[30];
        2702469469777884298L ^ var20;
        468456600019947357L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "shaderMode", "getShaderMode()Lsu/catlean/EnumHolder09;", 0));
        6987233077726108328L ^ var20;
        8357925279833904886L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "tracers", "getTracers()Z", 0));
        6142679431751595901L ^ var20;
        3174298519742662861L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "chests", "getChests()Z", 0));
        1265438638430134885L ^ var20;
        3413931025789196774L ^ var20;
        var30_24[3] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "chest", "getChest()Ljava/awt/Color;", 0));
        7403487408173078831L ^ var20;
        3711332323874991689L ^ var20;
        var30_24[4] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "trappedChests", "getTrappedChests()Z", 0));
        217313267265907944L ^ var20;
        4188250744968665907L ^ var20;
        var30_24[5] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "trappedChest", "getTrappedChest()Ljava/awt/Color;", 0));
        3928154954007411249L ^ var20;
        6167906428436934707L ^ var20;
        2738668277949335220L ^ var20;
        var30_24[6] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "enderChests", "getEnderChests()Z", 0));
        9023479769857775089L ^ var20;
        827524294239754506L ^ var20;
        7197647303595887119L ^ var20;
        var30_24[7] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "enderChest", "getEnderChest()Ljava/awt/Color;", 0));
        1240103908857807224L ^ var20;
        8364786388608707029L ^ var20;
        8798667793377931802L ^ var20;
        var30_24[8] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "furnaces", "getFurnaces()Z", 0));
        5034015692936471001L ^ var20;
        4904151832026397525L ^ var20;
        6011747555947581841L ^ var20;
        var30_24[9] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "furnace", "getFurnace()Ljava/awt/Color;", 0));
        561451063879765853L ^ var20;
        7448375264389853422L ^ var20;
        2790742333451238460L ^ var20;
        var30_24[10] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "dispencers", "getDispencers()Z", 0));
        5594754581262784512L ^ var20;
        7589040267256141261L ^ var20;
        3329141403201491676L ^ var20;
        var30_24[11] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "dispencer", "getDispencer()Ljava/awt/Color;", 0));
        53682123563251950L ^ var20;
        1801236190634172699L ^ var20;
        4208398884860030385L ^ var20;
        var30_24[12] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "hoppers", "getHoppers()Z", 0));
        6526645954272788491L ^ var20;
        3387299572647028204L ^ var20;
        2844469616565019385L ^ var20;
        var30_24[13] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "hopper", "getHopper()Ljava/awt/Color;", 0));
        4980994359399172694L ^ var20;
        2916181879397880490L ^ var20;
        3105380933075198634L ^ var20;
        var30_24[14] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "shulkers", "getShulkers()Z", 0));
        3756619430291083790L ^ var20;
        5266350280425363722L ^ var20;
        2394510774251658045L ^ var20;
        var30_24[15] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "shulker", "getShulker()Ljava/awt/Color;", 0));
        9153719398554247811L ^ var20;
        3775649088229705434L ^ var20;
        2530606993732496339L ^ var20;
        var30_24[16] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "brewingStands", "getBrewingStands()Z", 0));
        5380475302741541534L ^ var20;
        6983077627694682023L ^ var20;
        5303794946035537310L ^ var20;
        var30_24[17] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "brewingStand", "getBrewingStand()Ljava/awt/Color;", 0));
        6496460323628976363L ^ var20;
        4683609920434813679L ^ var20;
        63032677167349116L ^ var20;
        var30_24[18] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "barrels", "getBarrels()Z", 0));
        8189037317909725706L ^ var20;
        7544560617472887747L ^ var20;
        5549795298321752065L ^ var20;
        var30_24[19] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "barrel", "getBarrel()Ljava/awt/Color;", 0));
        1358198314799504410L ^ var20;
        16907772894788273L ^ var20;
        4326750304603486955L ^ var20;
        var30_24[20] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "chestMinecarts", "getChestMinecarts()Z", 0));
        3928884521823943923L ^ var20;
        6194833341443129985L ^ var20;
        1698569168781651788L ^ var20;
        var30_24[21] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "chestMinecart", "getChestMinecart()Ljava/awt/Color;", 0));
        2192131338432264480L ^ var20;
        2628587783813952810L ^ var20;
        3560306435140825275L ^ var20;
        var30_24[22] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "furnaceMinecarts", "getFurnaceMinecarts()Z", 0));
        5387404324679198619L ^ var20;
        404966423916845254L ^ var20;
        8145769727730866387L ^ var20;
        var30_24[23] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "furnaceMinecart", "getFurnaceMinecart()Ljava/awt/Color;", 0));
        8661087224000492621L ^ var20;
        3871126520967462106L ^ var20;
        200934212669415753L ^ var20;
        var30_24[24] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "hopperMinecarts", "getHopperMinecarts()Z", 0));
        4808607399068329201L ^ var20;
        685460989657192467L ^ var20;
        1902394582756235978L ^ var20;
        var30_24[25] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "hopperMinecart", "getHopperMinecart()Ljava/awt/Color;", 0));
        8185413224321863706L ^ var20;
        2916187231177202898L ^ var20;
        1471030671482738687L ^ var20;
        var30_24[26] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "frames", "getFrames()Z", 0));
        3982087746372600801L ^ var20;
        4076819945914419128L ^ var20;
        3546554451526217457L ^ var20;
        var30_24[27] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "emptyFrame", "getEmptyFrame()Ljava/awt/Color;", 0));
        438210195553142681L ^ var20;
        645692406415156476L ^ var20;
        265110472578093037L ^ var20;
        var30_24[28] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "itemFrame", "getItemFrame()Ljava/awt/Color;", 0));
        480764852487915809L ^ var20;
        3138924383587597765L ^ var20;
        4554307890852452800L ^ var20;
        var30_24[29] = Reflection.property1(new PropertyReference1Impl(StorageEsp.class, "beds", "getBeds()Z", 0));
        StorageEsp.W = var30_24;
        StorageEsp.A = new StorageEsp(var22Fixall);
        6860908567629080770L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.I = SettingFactory.M((ModuleApi)StorageEsp.A, "shader-mode", EnumHolder09.DEFAULT, null, null, 12, null, var24_2);
        2442595089236461601L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.J = SettingFactory.R(StorageEsp.A, "tracers", false, null, null, 12, var26_3, null);
        3320297059938361990L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.C = SettingFactory.R(StorageEsp.A, "chests", true, null, null, 12, var26_3, null);
        1000673306073023324L ^ var20;
        6188076856077744093L ^ var20;
        1942551391071318057L ^ var20;
        6935804567123865802L ^ var20;
        3735112313166265287L ^ var20;
        StorageEsp.Q = SettingFactory.F(StorageEsp.A, "chest", new Color(255, 155, 75, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Q(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        955987320609941205L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.S = SettingFactory.R(StorageEsp.A, "trapped-chests", true, null, null, 12, var26_3, null);
        3065828189954171270L ^ var20;
        6723417846120895619L ^ var20;
        6723417846120895619L ^ var20;
        808285776290496913L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.g = SettingFactory.F(StorageEsp.A, "trapped-chest", new Color(255, 255, 12, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, K(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        5436481695036067040L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.k = SettingFactory.R(StorageEsp.A, "ender-chests", true, null, null, 12, var26_3, null);
        5885727317735788304L ^ var20;
        6723417846120895619L ^ var20;
        6112422110493499554L ^ var20;
        6723417846120895619L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.m = SettingFactory.F(StorageEsp.A, "ender-chest", new Color(255, 13, 255, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, y(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        2842477382927783447L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.B = SettingFactory.R(StorageEsp.A, "furnaces", true, null, null, 12, var26_3, null);
        8760348126903508000L ^ var20;
        7789577129371720763L ^ var20;
        3524311475036352627L ^ var20;
        3524311475036352627L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.U = SettingFactory.F(StorageEsp.A, "furnace", new Color(128, 128, 128, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, U(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        7602522479709457713L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.f = SettingFactory.R(StorageEsp.A, "dispencers", true, null, null, 12, var26_3, null);
        1991882397985737883L ^ var20;
        7097227938408290552L ^ var20;
        6138270198282322265L ^ var20;
        7520248642348908046L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.s = SettingFactory.F(StorageEsp.A, "dispencer", new Color(140, 140, 178, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        8333853467691384563L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.t = SettingFactory.R(StorageEsp.A, "hoppers", true, null, null, 12, var26_3, null);
        2925281171238780111L ^ var20;
        2349008186344016079L ^ var20;
        2866644667487736919L ^ var20;
        7966001779526379125L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.c = SettingFactory.F(StorageEsp.A, "hopper", new Color(115, 115, 155, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, V(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        562428808543791618L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.R = SettingFactory.R(StorageEsp.A, "shulkers", true, null, null, 12, var26_3, null);
        4386742110605411816L ^ var20;
        3524311475036352627L ^ var20;
        4715465812426562251L ^ var20;
        6723417846120895619L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.K = SettingFactory.F(StorageEsp.A, "shulker", new Color(128, 50, 255, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Y(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        6802446310626050588L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.M = SettingFactory.R(StorageEsp.A, "brewing-stands", true, null, null, 12, var26_3, null);
        2196730947078525241L ^ var20;
        3524311475036352627L ^ var20;
        9109199667603914347L ^ var20;
        4302214939682184970L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.o = SettingFactory.F(StorageEsp.A, "brewing-stand", new Color(128, 100, 50, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, j(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        7676523996114376589L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.n = SettingFactory.R(StorageEsp.A, "barrels", true, null, null, 12, var26_3, null);
        5782419382294514553L ^ var20;
        6723417846120895619L ^ var20;
        7966001779526379125L ^ var20;
        1372671021053332544L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.N = SettingFactory.F(StorageEsp.A, "barrel", new Color(255, 155, 75, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, c(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        7208803638102034170L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.V = SettingFactory.R(StorageEsp.A, "chest-minecarts", true, null, null, 12, var26_3, null);
        391163577572649990L ^ var20;
        6723417846120895619L ^ var20;
        8036300231451494749L ^ var20;
        1372671021053332544L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.y = SettingFactory.F(StorageEsp.A, "chest-minecart", new Color(255, 165, 75, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, d(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        3601234946398161934L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.P = SettingFactory.R(StorageEsp.A, "furnace-minecarts", true, null, null, 12, var26_3, null);
        6296545762613579499L ^ var20;
        3524311475036352627L ^ var20;
        3524311475036352627L ^ var20;
        3524311475036352627L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.X = SettingFactory.F(StorageEsp.A, "furnace-minecart", new Color(128, 128, 128, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, W(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        1476929819506449137L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.l = SettingFactory.R(StorageEsp.A, "hopper-minecarts", true, null, null, 12, var26_3, null);
        6429614616353579010L ^ var20;
        2866644667487736919L ^ var20;
        2866644667487736919L ^ var20;
        7966001779526379125L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.w = SettingFactory.F(StorageEsp.A, "hopper-minecart", new Color(115, 115, 155, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, AirPlace(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        7089072867315310864L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.u = SettingFactory.R(StorageEsp.A, "frames", true, null, null, 12, var26_3, null);
        4060881998402526420L ^ var20;
        2866644667487736919L ^ var20;
        7981488599499871445L ^ var20;
        7981488599499871445L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.z = SettingFactory.F(StorageEsp.A, "empty-frame", new Color(115, 25, 25, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        434933749592389023L ^ var20;
        2866644667487736919L ^ var20;
        7981488599499871445L ^ var20;
        7981488599499871445L ^ var20;
        9109199667603914347L ^ var20;
        StorageEsp.i = SettingFactory.F(StorageEsp.A, "item-frame", new Color(115, 25, 25, 100), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, w(), ()Ljava/lang/Boolean;)(), 4, var28_4, null);
        5603495147598705006L ^ var20;
        808285776290496913L ^ var20;
        StorageEsp.L = SettingFactory.R(StorageEsp.A, "beds", true, null, null, 12, var26_3, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2C78;
        if (e[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])q.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/StorageEsp", exception);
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
            StorageEsp.e[n11] = StorageEsp.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = StorageEsp.a(n10, l10);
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
            throw new RuntimeException("su/catlean/StorageEsp" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x140B;
        if (v[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = r[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])x.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    x.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/StorageEsp", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            StorageEsp.v[n11] = n12;
        }
        return v[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = StorageEsp.b(n10, l10);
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
            throw new RuntimeException("su/catlean/StorageEsp" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StorageEsp.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(StorageEsp.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

