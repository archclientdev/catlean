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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ScaffoldingBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import org.jetbrains.annotations.NotNull;
import su.catlean.CrystalDamageCalc;
import su.catlean.api.event.events.player.CollisionEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil;
import su.catlean.EntityUtil17;
import su.catlean.EnumHolder49;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.InteractUtil;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn25;
import su.catlean.SearchInvResult;
import su.catlean.Mc;
import su.catlean.EnumHolder122;
import su.catlean.EnumHolder134;
import su.catlean.EnumHolder135;
import su.catlean.InputManager;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class Phase
extends ModuleBase {
    @NotNull
    public static final Phase A;
    static final KProperty[] w;
    @NotNull
    private static final LambdaFn41 d;
    @NotNull
    private static final BooleanSetting g;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final BooleanSetting X;
    @NotNull
    private static final BooleanSetting N;
    @NotNull
    private static final BooleanSetting n;
    @NotNull
    private static final LambdaFn41 I;
    @NotNull
    private static final ReflectionUtil84 x;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] i;
    private static final Integer[] k;
    private static final Map l;

    private Phase(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x625B4CD125B9L;
        long cfr_ignored_0 = 0x7AD6C4B266A50F72L ^ l10;
        super(l11, "phase", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder49 u(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xB23505E0D16L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder49)((Object)d.k((short)n10, this, w[0], (short)n11, n12));
    }

    private final boolean I(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x46DD08DDAF02L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)g.k((short)n10, this, w[1], (short)n11, n12);
    }

    private final boolean f(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5908E240EEFFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n10, this, w[WatermarkWidget], (short)n11, n12);
    }

    private final boolean c(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x62CAAB63C5AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)X.k((short)n10, this, w[3], (short)n11, n12);
    }

    private final boolean K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x50ED456CF586L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)N.k((short)n10, this, w[4], (short)n11, n12);
    }

    private final boolean r(byte by2, int n10, int n11) {
        long l10 = ((long)by2 << 56 | (long)n10 << 32 >>> 8 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x4E1D41E47F3FL;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (Boolean)n.k((short)n12, this, w[5], (short)n13, n14);
    }

    private final EnumHolder134 i(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4243BD18AD5EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder134)((Object)I.k((short)n10, this, w[Phase.c("w", (int)22485, (long)(0x40844106382C7CA2L ^ l10))], (short)n11, n12));
    }

    private final void q(EnumHolder134 uw2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x60F87B2A3F02L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        I.P(this, n10, w[Phase.c("w", (int)19883, (long)(0x63358D286339C496L ^ l10))], (short)n11, (Object)uw2, (short)n12);
    }

    @Flow
    private final void x(CollisionEvent collisionEvent) {
        block8: {
            CollisionEvent collisionEvent2;
            long l10;
            block9: {
                long l11 = l10 = b ^ 0x621416C722C0L;
                long l12 = l11 ^ 0x1B320FDFE2E9L;
                long l13 = l11 ^ 0x39A08522923AL;
                int n10 = (int)(l13 >>> 48);
                int n11 = (int)(l13 << 16 >>> 48);
                int n12 = (int)(l13 << 32 >>> 32);
                long l14 = l11 ^ 0x22BCFED06DFBL;
                long l15 = l11 ^ 0x5BC76BAFDD0BL;
                BlockPos blockPos = BlockPos.ofFloored((Position)((Position)this.W(l14, (Entity)Mc.f(l12))));
                long cfr_ignored_0 = 0x8A2C37055CFC6D9L ^ l10;
                Intrinsics.checkNotNullExpressionValue(blockPos, "containing(...)");
                BlockPos blockPos2 = blockPos;
                String string = "[I@2c43eb8";
                try {
                    block10: {
                        try {
                            try {
                                try {
                                    if (this.u(l15) != EnumHolder49.VANILLA) break block8;
                                    collisionEvent2 = collisionEvent;
                                    if (string == null) break block9;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!Intrinsics.areEqual(collisionEvent2.getPos(), blockPos2.down())) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.sneakKey.isPressed()) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    collisionEvent2 = collisionEvent;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            BlockState blockState = Blocks.AIR.getDefaultState();
            long cfr_ignoredFixall = 0x33AB9DE50657D813L ^ l10;
            Intrinsics.checkNotNullExpressionValue(blockState, "defaultBlockState(...)");
            collisionEvent2.setState(blockState);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void n(long var1Fixall) {
        block20: {
            block25: {
                block23: {
                    block22: {
                        block24: {
                            block21: {
                                block19: {
                                    EnumHolder135 = var1Fixall;
                                    var3_2 = EnumHolder135 ^ 102853793849744L;
                                    Proxy = EnumHolder135 ^ 139745504383299L;
                                    var5_3 = (int)(Proxy >>> 48);
                                    var6_4 = (int)(Proxy << 16 >>> 48);
                                    var7_5 = (int)(Proxy << 32 >>> 32);
                                    var8_6 = EnumHolder135 ^ 95791720428863L;
                                    ShaderManager = EnumHolder135 ^ 17698055212295L;
                                    var10_7 = (int)(ShaderManager >>> 48);
                                    var11_8 = (int)(ShaderManager << 16 >>> 48);
                                    var12_9 = (int)(ShaderManager << 32 >>> 32);
                                    var13_10 = EnumHolder135 ^ 93740750438414L;
                                    var15_11 = EnumHolder135 ^ 119284852810401L;
                                    var17_12 = EnumHolder135 ^ 32430889672306L;
                                    var19_13 = ReflectionInterop.a("A", (long)-6670243048062734462L, (long)var1Fixall);
                                    try {
                                        try {
                                            Internal36 = Mc.H((short)((short)var5_3), (short)((short)var6_4), (int)var7_5).player;
                                            if (var19_13 == null) break block19;
                                            if (Internal36 == null) break block20;
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                        Internal36 = Mc.f(var3_2);
                                    }
                                    catch (NumberFormatException EnumHolder136) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    if (!Internal36.isOnGround() || this.u(var17_12) != EnumHolder49.STEP) break block20;
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw new NumberFormatException();
                                }
                                var20_14 = MovementEngine.v.R((char)var10_7, (short)var11_8, var12_9, 0.44);
                                var22_15 = Mc.f(var3_2).getYaw() % (float)Phase.c("w", (int)32010, (long)(3956543478129011297L ^ var1Fixall));
                                try {
                                    try {
                                        cfr_temp_0 = 35.0f - var22_15;
                                        ReflectionUtil157 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                        RenderUtil08 = var19_13;
                                        if (var1Fixall >= 0L) {
                                            if (RenderUtil08 == null) break block21;
                                            if (ReflectionUtil157 > 0) break block22;
                                        }
                                        ** GOTO lbl70
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new NumberFormatException();
                                    }
                                    cfr_tempFixall = var22_15 - 55.0f;
                                    ReflectionUtil157 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall < 0.0f ? -1 : 1);
                                }
                                catch (NumberFormatException v10) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    RenderUtil08 = var19_13;
lbl70:
                                    // WatermarkWidget sources

                                    if (RenderUtil08 == null) break block23;
                                    if (ReflectionUtil157 > 0) break block24;
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                                ReflectionUtil157 = (float)true;
                                break block23;
                            }
                            catch (NumberFormatException v12) {
                                throw new NumberFormatException();
                            }
                        }
                        ReflectionUtil157 = (float)false;
                        break block23;
                    }
                    ReflectionUtil157 = (float)false;
                }
                var21_16 = ReflectionUtil157;
                VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var3_2), ClientCommandC2SPacket.Mode.START_SPRINTING), var13_10);
                if (var21_16 == false) break block25;
                var23_17 = MovementEngine.v.R((char)var10_7, (short)var11_8, var12_9, 0.51);
                var24_18 = false;
                Phase.A.F(var15_11, var20_14, var23_17);
                Phase.A.p(var20_14, var23_17, var8_6);
                if (var1Fixall <= 0L || var19_13 != null) break block20;
            }
            var23_17 = MovementEngine.v.R((char)var10_7, (short)var11_8, var12_9, 0.57);
            var24_18 = false;
            Phase.A.F(var15_11, var20_14, var23_17);
            Mc.f(var3_2).setPosition(Mc.f(var3_2).getX() + var23_17[0], Mc.f(var3_2).getY(), Mc.f(var3_2).getZ() + var23_17[1]);
            VN0csc.G((Packet)new PlayerMoveC2SPacket.PositionAndOnGround(Mc.f(var3_2).getX(), Mc.f(var3_2).getY(), Mc.f(var3_2).getZ(), true, Mc.f((long)var3_2).horizontalCollision), var13_10);
            Phase.A.p(var20_14, var23_17, var8_6);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void F(long var1Fixall, double[] var3_2, double[] var4_3) {
        block13: {
            EnumHolder135 = var1Fixall = Phase.b ^ var1Fixall;
            Proxy = EnumHolder135 ^ 88065914825736L;
            var5_4 = (int)(Proxy >>> 32);
            var6_5 = (int)(Proxy << 32 >>> 48);
            var7_6 = (int)(Proxy << 48 >>> 48);
            var8_7 = EnumHolder135 ^ 62707780878610L;
            var10_8 = EnumHolder135 ^ 54711188725900L;
            var19_9 = ReflectionInterop.a("A", (long)282862328497180416L, (long)var1Fixall);
            if (var19_9 != null) {
                block14: {
                    ShaderManager = Mc.f(var8_7).getEyePos();
                    Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)Phase.b("p", (int)6142, (long)(7540233161473280259L ^ var1Fixall)));
                    Internal36 = Mc.f(var8_7).getEyePos().add(var3_2[0], 0.0, var3_2[1]);
                    Intrinsics.checkNotNullExpressionValue(Internal36, (String)Phase.b("p", (int)17605, (long)(6000251743997205031L ^ var1Fixall)));
                    var12_10 = null;
                    var13_11 = Phase.c("w", (int)18649, (long)(5182239470493450040L ^ var1Fixall));
                    var14_12 = false;
                    var15_13 = null;
                    var16_14 = false;
                    var17_15 = Internal36;
                    var18_16 = ShaderManager;
                    try {
                        try {
                            try {
                                ReflectionUtil156 = CrystalDamageCalc.S(CrystalDamageCalc.O, var5_4, var18_16, var17_15, var16_14, var15_13, var14_12, (short)var6_5, (int)var13_11, var7_6, var12_10);
                                if (var1Fixall >= 0L) {
                                    ReflectionUtil156 = ReflectionUtil156;
                                    if (ReflectionUtil156 == null) ** break block12
                                }
                                EnumHolder136 = (int)ReflectionUtil156.equals((Object)HitResult.Type.MISS);
                                if (var19_9 == null) break block13;
                            }
                            catch (NumberFormatException EnumHolder137) {
                                throw new NumberFormatException();
                            }
                            if (EnumHolder136 != 1) break block14;
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                        EnumHolder136 = 1;
                        break block13;
                    }
                    catch (NumberFormatException RenderUtil08) {
                        throw new NumberFormatException();
                    }
                }
                EnumHolder136 = 0;
            } else {
                EnumHolder136 = 0;
            }
        }
        try {
            if (var1Fixall >= 0L) {
                EnumHolder136 = EnumHolder136 != 0 ? 1 : WatermarkWidget;
            }
        }
        catch (NumberFormatException ItemUtil10) {
            throw new NumberFormatException();
        }
        var20_17 = EnumHolder136;
        Mc.f(var8_7).setPosition(Mc.f(var8_7).getX() + var4_3[0], Mc.f(var8_7).getY() + (double)var20_17, Mc.f(var8_7).getZ() + var4_3[1]);
        VN0csc.G((Packet)new PlayerMoveC2SPacket.PositionAndOnGround(Mc.f(var8_7).getX(), Mc.f(var8_7).getY(), Mc.f(var8_7).getZ(), true, Mc.f((long)var8_7).horizontalCollision), var10_8);
    }

    private final void p(double[] dArray, double[] dArray2, long l10) {
        int n10;
        long l11;
        long l12;
        block2: {
            block3: {
                long l13 = l10 = b ^ l10;
                long l14 = l13 ^ 0x62718DB4D339L;
                int n11 = (int)(l14 >>> 48);
                int n12 = (int)(l14 << 16 >>> 32);
                int n13 = (int)(l14 << 48 >>> 48);
                l12 = l13 ^ 0x26A5F31968CL;
                l11 = l13 ^ 0xAA064C8B712L;
                long l15 = l13 ^ 0x3BE4AE3E199EL;
                CallSite callSite = ReflectionInterop.a("A", (long)-7749895991333316450L, (long)l10);
                try {
                    n10 = Mc.i((char)n11, n12, (short)n13).isAir(BlockPos.ofFloored((Position)((Position)this.W(l15, (Entity)Mc.f(l12)).add(dArray[0], -WatermarkWidget.0, dArray[1]))));
                    if (callSite == null) break block2;
                    if (n10 == 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n10 = WatermarkWidget;
                break block2;
            }
            n10 = 1;
        }
        int n14 = n10;
        Mc.f(l12).setPosition(Mc.f(l12).getX() + dArray2[0], Mc.f(l12).getY() - (double)n14, Mc.f(l12).getZ() + dArray2[1]);
        VN0csc.G((Packet)new PlayerMoveC2SPacket.PositionAndOnGround(Mc.f(l12).getX(), Mc.f(l12).getY(), Mc.f(l12).getZ(), true, Mc.f((long)l12).horizontalCollision), l11);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Flow(priority=-10)
    private final void g(PlayerUpdateEvent playerUpdateEvent) {
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        int n10;
        long l16;
        long l17;
        int n11;
        int n12;
        int n13;
        long l18;
        long l19;
        block85: {
            int n14;
            String string;
            long l20;
            long l21;
            block83: {
                int n15;
                long l22;
                int n16;
                int n17;
                int n18;
                int n19;
                block81: {
                    block80: {
                        block79: {
                            int n20;
                            block78: {
                                int n21;
                                int n22;
                                int n23;
                                block76: {
                                    block77: {
                                        int n24;
                                        block75: {
                                            block73: {
                                                block74: {
                                                    block72: {
                                                        int n25;
                                                        long l23;
                                                        block71: {
                                                            block70: {
                                                                Phase or2;
                                                                long l24;
                                                                block68: {
                                                                    long l26 = l19 = b ^ 0x2B13EEE2D065L;
                                                                    l26 = l26 ^ 0x322E257F55F9L;
                                                                    n19 = (int)(l26 >>> 48);
                                                                    n18 = (int)(l26 << 16 >>> 32);
                                                                    n17 = (int)(l26 << 48 >>> 48);
                                                                    l18 = l25 ^ 0x5235F7FA104CL;
                                                                    l21 = l25 ^ 0x3C8113527DECL;
                                                                    long l27 = l25 ^ 0x70A77D07609FL;
                                                                    n13 = (int)(l27 >>> 48);
                                                                    n12 = (int)(l27 << 16 >>> 48);
                                                                    n11 = (int)(l27 << 32 >>> 32);
                                                                    l24 = l25 ^ 0x1FCF69621EE2L;
                                                                    l17 = l25 ^ 0x483FE37CEDE0L;
                                                                    l16 = l25 ^ 0x5BA07ECC8FE6L;
                                                                    long l28 = l25 ^ 0x2748C27A014DL;
                                                                    n10 = (int)(l28 >>> 56);
                                                                    l15 = l28 << 8 >>> 8;
                                                                    long l29 = l25 ^ 0x12C0938A2FAEL;
                                                                    l14 = l25 ^ 0x6BEB5F6FA20CL;
                                                                    l13 = l25 ^ 0x7E72DCB894A8L;
                                                                    long l30 = l25 ^ 0x5F3ECB098DBAL;
                                                                    n16 = (int)(l30 >>> 48);
                                                                    l22 = l30 << 16 >>> 16;
                                                                    long l31 = l25 ^ 0x71406E28D94L;
                                                                    n23 = (int)(l31 >>> 32);
                                                                    n22 = (int)(l31 << 32 >>> 48);
                                                                    n21 = (int)(l31 << 48 >>> 48);
                                                                    l12 = l25 ^ 0x741E0BF42504L;
                                                                    l11 = l25 ^ 0x54A8CEE0547AL;
                                                                    l10 = l25 ^ 0x2D2C19BBD6BDL;
                                                                    l20 = l25 ^ 0x6BBB06F59F5EL;
                                                                    l23 = l25 ^ 0x3CC1B320A5AEL;
                                                                    string = "[I@2c43eb8";
                                                                    try {
                                                                        try {
                                                                            or2 = this;
                                                                            if (string == null) break block68;
                                                                            if (or2.u(l29) != EnumHolder49.PEARL) {
                                                                                return;
                                                                            }
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    or2 = this;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (!or2.c(l24) || Mc.f(l18).getPose() != EntityPose.SWIMMING) break block70;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    n25 = 1;
                                                                    break block71;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            n25 = 0;
                                                        }
                                                        n15 = n25;
                                                        try {
                                                            try {
                                                                long cfr_ignoredFixall = 0x66D5B540793149BDL ^ l19;
                                                                n24 = x.C(500, l23);
                                                                if (string == null) break block72;
                                                                if (n24 == 0) break block73;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            n24 = Mc.f(l18).getItemCooldownManager().isCoolingDown(Items.ENDER_PEARL.getDefaultStack());
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (string == null) break block74;
                                                            if (n24 != 0) break block73;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        n24 = Mc.f((long)l18).age;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (string == null) break block75;
                                                        long cfr_ignored_2 = 0x41EF367B3EEF61C7L ^ l19;
                                                        if (n24 <= 60) break block73;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    n24 = 1;
                                                    break block75;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            n24 = 0;
                                        }
                                        n20 = n24;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        n14 = Mc.f(l18).isOnGround();
                                                        if (string == null) break block76;
                                                        if (n14 == 0) break block77;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    n14 = n15;
                                                    if (string == null) break block76;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                if (n14 == 0) break block77;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            Mc.f(l18).jump();
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    n14 = Mc.f((long)l18).horizontalCollision;
                                }
                                try {
                                    try {
                                        if (string == null) break block78;
                                        if (n14 == 0) return;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n14 = this.S(n23, (short)n22, (char)n21) ? 1 : 0;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (string == null) break block79;
                                if (n14 != 0) return;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            n14 = n20;
                        }
                        try {
                            try {
                                if (string == null) break block80;
                                if (n14 == 0) return;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            double d10 = MovementEngine.v.s() - 0.0;
                            n14 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        block82: {
                            try {
                                try {
                                    try {
                                        if (string == null) break block81;
                                        if (n14 > 0) break block82;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n14 = n15;
                                    if (string == null) break block81;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (n14 != 0) return;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        n14 = Mc.f(l18).isOnGround() ? 1 : 0;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block84: {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            if (string == null) break block83;
                                            if (n14 != 0) break block84;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        n14 = this.I((short)n16, l22) ? 1 : 0;
                                        if (string == null) break block83;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (n14 == 0) break block84;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                n14 = n15;
                                if (string == null) break block83;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (n14 == 0) return;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n14 = Mc.i((char)n19, n18, (short)n17).getBlockState(BlockPos.ofFloored((Position)((Position)this.W(l20, (Entity)Mc.f(l18))))).getBlock() instanceof ScaffoldingBlock;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                try {
                    if (string == null || n14 == 0) break block85;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                n14 = Mc.r(l21).attackBlock(BlockPos.ofFloored((Position)((Position)this.W(l20, (Entity)Mc.f(l18)))), Direction.UP) ? 1 : 0;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        long cfr_ignored_3 = 0x26ED85F1772F6268L ^ l19;
        double[] dArray = MovementEngine.H(MovementEngine.v, 0.5f, true, 0.0f, 0.0f, 0.0f, 28, l17, null);
        BlockPos blockPos = BlockPos.ofFloored((double)(Mc.f(l18).getX() + dArray[0]), (double)Mc.f(l18).getY(), (double)(Mc.f(l18).getZ() + dArray[1]));
        long cfr_ignored_4 = 0x11369BD2BD01946EL ^ l19;
        Intrinsics.checkNotNullExpressionValue(blockPos, "containing(...)");
        BlockPos blockPos2 = blockPos;
        try {
            if (Mc.H((short)((short)n13), (short)((short)n12), (int)n11).options.sneakKey.isPressed()) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Vec3d vec3d = blockPos2.toCenterPos();
        long cfr_ignored_5 = 0x619E4CCE3D7689F9L ^ l19;
        Intrinsics.checkNotNullExpressionValue(vec3d, "getCenter(...)");
        Vec3d vec3d2 = vec3d;
        objectRef.element = Rotation.g.Q((byte)n10, l15, vec3d2);
        long cfr_ignored_6 = 0xB47BDD5940088A1L ^ l19;
        objectRef.element = new Rotation(((Rotation)objectRef.element).M(), this.A(l11), l10, false, null, 12, null);
        SearchInvResult s12 = ItemUtil.I.M(Phase::m, l14, this.i(l16));
        try {
            if (!s12.y()) return;
            long cfr_ignored_7 = 0x660E145C0EF7AAA9L ^ l19;
            InputManager.Z.l(l13, new LambdaFn25(l12, (Rotation)objectRef.element, 201, () -> Phase.C(blockPos2, objectRef, s12)));
            return;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final void y(char c10, BlockPos blockPos, int n10, int n11) {
        block8: {
            long l10;
            long l11 = l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
            long l12 = l11 ^ 0x3115BDEA4A2EL;
            long l13 = l11 ^ 0x68D0C7FABDDBL;
            int n12 = (int)(l13 >>> 48);
            int n13 = (int)(l13 << 16 >>> 32);
            int n14 = (int)(l13 << 48 >>> 48);
            long l14 = l11 ^ 0x8CB157FF86EL;
            long l15 = l11 ^ 0xD0060B5B5A5L;
            int n15 = (int)(l15 >>> 56);
            int n16 = (int)(l15 << 8 >>> 32);
            int n17 = (int)(l15 << 40 >>> 40);
            long l16 = l11 ^ 0x45D04E60123CL;
            int n18 = (int)(l16 >>> 32);
            int n19 = (int)(l16 << 32 >>> 56);
            int n20 = (int)(l16 << 40 >>> 40);
            long l17 = l11 ^ 0x15E9C4967C4L;
            long l18 = l11 ^ 0x2B9E93FD2310L;
            int n21 = (int)(l18 >>> 56);
            int n22 = (int)(l18 << 8 >>> 32);
            int n23 = (int)(l18 << 40 >>> 40);
            BlockState blockState = Mc.i((char)n12, n13, (short)n14).getBlockState(blockPos);
            Intrinsics.checkNotNullExpressionValue(blockState, (String)((Object)Phase.b("p", (int)25354, (long)(0x10F8F36D22F64491L ^ l10))));
            BlockState blockState2 = blockState;
            if (blockState2.isReplaceable()) {
                EnumHolder122 st2;
                int n24;
                BlockPos blockPos2;
                InteractUtil ml2;
                SearchInvResult s12;
                block10: {
                    block9: {
                        s12 = ItemUtil.I.M(Phase::h, l12, this.i(l17));
                        try {
                            try {
                                if (c10 >= '\u0000' && !s12.y()) break block8;
                                ml2 = InteractUtil.j;
                                blockPos2 = blockPos;
                                n24 = -1;
                                if (!this.r((byte)n15, n16, n17)) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            st2 = EnumHolder122.GRIM;
                            break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    st2 = EnumHolder122.Strict;
                }
                Object var25_23 = null;
                CallSite callSite = Phase.c("w", (int)7871, (long)(0x1DD31AA8FCD7102CL ^ l10));
                List list = null;
                float f10 = (float)Mc.f(l14).getBlockInteractionRange();
                float f11 = (float)Mc.f(l14).getBlockInteractionRange();
                EnumHolder135 v02 = EnumHolder135.ALL;
                EnumHolder122 st3 = st2;
                int n25 = n24;
                BlockPos blockPos3 = blockPos2;
                BlockHitResult blockHitResult = InteractUtil.e(ml2, (byte)n21, blockPos3, n25, st3, v02, f11, f10, n22, n23, list, (int)callSite, var25_23);
                try {
                    if (n10 >= 0 && blockHitResult != null) {
                        ItemUtil.I.X(s12.I(), n18, (byte)n19, n20, this.i(l17), () -> Phase.u(blockHitResult));
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
        }
    }

    private final float A(long l10) {
        double d10;
        block7: {
            long l11;
            long l12;
            int n10;
            int n11;
            int n12;
            block8: {
                long l13 = l10 = b ^ l10;
                long l14 = l13 ^ 0x6E780801C3A0L;
                n12 = (int)(l14 >>> 48);
                n11 = (int)(l14 << 16 >>> 32);
                n10 = (int)(l14 << 48 >>> 48);
                l12 = l13 ^ 0xE63DA848615L;
                l11 = l13 ^ 0x37ED2B8B0907L;
                CallSite callSite = ReflectionInterop.a("A", (long)-8868754653669521401L, (long)l10);
                try {
                    try {
                        double d11 = Math.abs(Mc.f(l12).getY()) - Math.floor(Mc.f(l12).getY()) - 0.1;
                        d10 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                        if (callSite == null) break block7;
                        if (d10 <= 0) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return 81.0f;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            d10 = (double)Intrinsics.areEqual(Mc.i((char)n12, n11, (short)n10).getBlockState(BlockPos.ofFloored((Position)((Position)this.W(l11, (Entity)Mc.f(l12))))), Blocks.LADDER);
        }
        try {
            if (d10 != false) {
                return 80.0f;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return 85.0f;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean S(int var1Fixall, short var2_2, char var3_3) {
        block21: {
            block19: {
                block20: {
                    block18: {
                        block16: {
                            block17: {
                                block14: {
                                    block15: {
                                        EnumHolder135 = var4_4 = ((long)var1Fixall << 32 | (long)var2_2 << 48 >>> 32 | (long)var3_3 << 48 >>> 48) ^ Phase.b;
                                        Proxy = EnumHolder135 ^ 67915244313166L;
                                        var6_5 = (int)(Proxy >>> 48);
                                        var7_6 = (int)(Proxy << 16 >>> 32);
                                        var8_7 = (int)(Proxy << 48 >>> 48);
                                        var9_8 = EnumHolder135 ^ 103212669886459L;
                                        ShaderManager = BlockPos.ofFloored((double)Mc.f(var9_8).getX(), (double)MathKt.roundToInt(Mc.f(var9_8).getY()), (double)Mc.f(var9_8).getZ());
                                        Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)Phase.b("p", (int)31693, (long)(622206609104731083L ^ var4_4)));
                                        var12_9 = ShaderManager;
                                        Internal36 = ReflectionInterop.a("A", (long)6702914379600187881L, (long)var4_4);
                                        ReflectionUtil156 = Mc.i((char)var6_5, var7_6, (short)var8_7).getBlockState(var12_9);
                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)Phase.b("p", (int)31559, (long)(8899979198129896270L ^ var4_4)));
                                        var13_10 = ReflectionUtil156;
                                        var11_11 = Internal36;
                                        EnumHolder136 = Mc.i((char)var6_5, var7_6, (short)var8_7).getBlockState(var12_9);
                                        Intrinsics.checkNotNullExpressionValue(EnumHolder136, (String)Phase.b("p", (int)25354, (long)(1222910338074141444L ^ var4_4)));
                                        var14_12 = EnumHolder136;
                                        try {
                                            EnumHolder137 = Intrinsics.areEqual(var13_10.getCollisionShape((BlockView)Mc.i((char)var6_5, var7_6, (short)var8_7), var12_9), VoxelShapes.empty());
                                            if (var11_11 == null) break block14;
                                            if (EnumHolder137) break block15;
                                        }
                                        catch (NumberFormatException ReflectionUtil157) {
                                            throw new NumberFormatException();
                                        }
                                        EnumHolder137 = true;
                                        break block14;
                                    }
                                    EnumHolder137 = false;
                                }
                                var15_13 = EnumHolder137;
                                try {
                                    RenderUtil08 = Intrinsics.areEqual(var14_12.getCollisionShape((BlockView)Mc.i((char)var6_5, var7_6, (short)var8_7), var12_9.up()), VoxelShapes.empty());
                                    if (var11_11 == null) break block16;
                                    if (RenderUtil08) break block17;
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new NumberFormatException();
                                }
                                RenderUtil08 = true;
                                break block16;
                            }
                            RenderUtil08 = false;
                        }
                        var16_14 = RenderUtil08;
                        try {
                            v10 = var15_13;
                            v11 = var11_11;
                            if (var1Fixall > 0) {
                                if (v11 == null) break block18;
                                if (!v10) break block19;
                            }
                            ** GOTO lbl67
                        }
                        catch (NumberFormatException v12) {
                            throw new NumberFormatException();
                        }
                        v10 = var16_14;
                    }
                    try {
                        try {
                            v11 = var11_11;
lbl67:
                            // WatermarkWidget sources

                            if (var2_2 >= 0) {
                                if (v11 == null) break block20;
                                if (v10) break block19;
                            }
                            ** GOTO lbl85
                        }
                        catch (NumberFormatException v13) {
                            throw new NumberFormatException();
                        }
                        v10 = Intrinsics.areEqual(var13_10.getBlock(), Blocks.LADDER);
                    }
                    catch (NumberFormatException v14) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    v11 = var11_11;
lbl85:
                    // WatermarkWidget sources

                    if (v11 == null) break block21;
                    if (v10) break block19;
                }
                catch (NumberFormatException v15) {
                    throw new NumberFormatException();
                }
                v10 = true;
                break block21;
            }
            v10 = false;
        }
        return v10;
    }

    private static final boolean Q() {
        boolean bl2;
        long l10 = b ^ 0x3104C70A8FA6L;
        long l11 = l10 ^ 0x8D7BA62706DL;
        try {
            bl2 = A.u(l11) == EnumHolder49.PEARL;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean J() {
        boolean bl2;
        long l10 = b ^ 0x149F46971B6AL;
        long l11 = l10 ^ 0x2D4C3BFFE4A1L;
        try {
            bl2 = A.u(l11) == EnumHolder49.PEARL;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean L() {
        boolean bl2;
        long l10 = b ^ 0x50C22A21D033L;
        long l11 = l10 ^ 0x691157492FF8L;
        try {
            bl2 = A.u(l11) == EnumHolder49.PEARL;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean H() {
        boolean bl2;
        long l10 = b ^ 0x6C1FDBA29943L;
        long l11 = l10 ^ 0x55CCA6CA6688L;
        try {
            bl2 = A.u(l11) == EnumHolder49.PEARL;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean W() {
        boolean bl2;
        block8: {
            block7: {
                Phase or2;
                String string;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = b ^ 0x5CB0D22D7E9L;
                    l10 = l12 ^ 0x67D66578D0B2L;
                    long l13 = l12 ^ 0x3C18704A2822L;
                    string = "[I@2c43eb8";
                    try {
                        try {
                            or2 = A;
                            if (string == null) break block6;
                            if (or2.u(l13) != EnumHolder49.PEARL) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        or2 = A;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    bl2 = or2.K(l10);
                    if (string == null) break block8;
                    if (!bl2) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block8;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean j() {
        boolean bl2;
        long l10 = b ^ 0x4A86E16C20DFL;
        long l11 = l10 ^ 0x73559C04DF14L;
        try {
            bl2 = A.u(l11) == EnumHolder49.PEARL;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean m(ItemStack itemStack) {
        long l10 = b ^ 0x7C6DFC6173D6L;
        long cfr_ignored_0 = 0x5833813D3F02CF05L ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return Intrinsics.areEqual(itemStack.getItem(), Items.ENDER_PEARL);
    }

    private static final Unit M() {
        long l10;
        long l11 = l10 = b ^ 0x3FBD53C23647L;
        long l12 = l11 ^ 0x4E517123D7F0L;
        long l13 = l11 ^ 0x31FCDFFFAAC0L;
        int n10 = (int)(l13 >>> 48);
        long l14 = l13 << 16 >>> 16;
        long cfr_ignored_0 = 0x6335E20B16404D37L ^ l10;
        EntityUtil17.f(Hand.MAIN_HAND, 0.0f, 0.0f, (char)n10, 6, l14, null);
        VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), l12);
        return Unit.INSTANCE;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private static final Unit C(BlockPos var0, Ref.ObjectRef var1Fixall, SearchInvResult var2_2) {
        block26: {
            block27: {
                block28: {
                    block25: {
                        block23: {
                            block24: {
                                block22: {
                                    block21: {
                                        EnumHolder135 = var3_3 = Phase.b ^ 58526696358630L;
                                        Proxy = EnumHolder135 ^ 112256854677385L;
                                        var5_4 = (int)(Proxy >>> 32);
                                        var6_5 = (int)(Proxy << 32 >>> 40);
                                        var7_6 = (int)(Proxy << 56 >>> 56);
                                        ShaderManager = EnumHolder135 ^ 83739531786370L;
                                        var8_7 = (int)(ShaderManager >>> 48);
                                        var9_8 = (int)(ShaderManager << 16 >>> 32);
                                        var10_9 = (int)(ShaderManager << 48 >>> 48);
                                        var11_10 = EnumHolder135 ^ 95827811386813L;
                                        var13_11 = EnumHolder135 ^ 38105809874799L;
                                        var15_12 = EnumHolder135 ^ 83686765265615L;
                                        var17_13 = EnumHolder135 ^ 104262944861241L;
                                        var19_14 = EnumHolder135 ^ 75689874400081L;
                                        Internal36 = EnumHolder135 ^ 1131941292189L;
                                        var21_15 = (int)(Internal36 >>> 32);
                                        var22_16 = (int)(Internal36 << 32 >>> 56);
                                        var23_17 = (int)(Internal36 << 40 >>> 40);
                                        var24_18 = EnumHolder135 ^ 76456304319845L;
                                        var26_19 = EnumHolder135 ^ 104187342118596L;
                                        var29_20 = "[I@2c43eb8";
                                        try {
                                            ReflectionUtil156 = Phase.A;
                                            if (var29_20 == null) break block21;
                                            if (!ReflectionUtil156.K(var11_10)) break block22;
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                        EnumHolder137 = var0.down();
                                        8967512846900908470L ^ var3_3;
                                        Intrinsics.checkNotNullExpressionValue(EnumHolder137, "below(...)");
                                        var28_21 = EnumHolder137;
                                        Phase.A.y((char)var8_7, var28_21, var9_8, var10_9);
                                        ReflectionUtil156 = Phase.A;
                                    }
                                    ReflectionUtil156.y((char)var8_7, var0, var9_8, var10_9);
                                }
                                ReflectionUtil157 = MovementEngine.v.f(((Rotation)var1Fixall.element).M(), ((Rotation)var1Fixall.element).C(), 3.0f, var17_13, false, false);
                                if (ReflectionUtil157 == null) break block28;
                                var30_22 = ReflectionUtil157;
                                var31_23 = false;
                                try {
                                    try {
                                        try {
                                            try {
                                                RenderUtil08 = var30_22 instanceof ItemFrameEntity;
                                                if (var29_20 == null) break block23;
                                                if (!RenderUtil08) break block24;
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                            RenderUtil08 = ((ItemFrameEntity)var30_22).getHeldItemStack().isEmpty();
                                            if (var29_20 == null) break block23;
                                        }
                                        catch (NumberFormatException v10) {
                                            throw new NumberFormatException();
                                        }
                                        if (RenderUtil08) break block24;
                                    }
                                    catch (NumberFormatException v11) {
                                        throw new NumberFormatException();
                                    }
                                    Mc.r(var13_11).attackEntity((PlayerEntity)Mc.f(var15_12), var30_22);
                                    VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), var19_14);
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                            }
                            RenderUtil08 = var30_22 instanceof ItemFrameEntity;
                        }
                        try {
                            try {
                                if (var29_20 == null) break block25;
                                if (!RenderUtil08) {
                                }
                                ** GOTO lbl106
                            }
                            catch (NumberFormatException v13) {
                                throw new NumberFormatException();
                            }
                            RenderUtil08 = var30_22 instanceof EndCrystalEntity;
                        }
                        catch (NumberFormatException v14) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (!RenderUtil08) ** GOTO lbl113
lbl106:
                        // WatermarkWidget sources

                        Mc.r(var13_11).attackEntity((PlayerEntity)Mc.f(var15_12), var30_22);
                        VN0csc.G((Packet)new HandSwingC2SPacket(Hand.MAIN_HAND), var19_14);
                    }
                    catch (NumberFormatException v15) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        ItemUtil.I.X(var2_2.I(), var21_15, (byte)var22_16, var23_17, Phase.A.i(var24_18), (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, M(), ()Lkotlin/Unit;)());
                        if (var29_20 == null) break block26;
                        if (!Phase.A.f(var26_19)) break block27;
                    }
                    catch (NumberFormatException v16) {
                        throw new NumberFormatException();
                    }
                    Phase.A.l(var5_4, var6_5, (byte)var7_6);
                }
                catch (NumberFormatException v17) {
                    throw new NumberFormatException();
                }
            }
            Phase.LambdaFn27.a();
        }
        return Unit.INSTANCE;
    }

    private static final boolean h(ItemStack itemStack) {
        long l10 = b ^ 0x57A036D9C5F5L;
        long cfr_ignored_0 = 0x76EFF4128ACC786DL ^ l10;
        Intrinsics.checkNotNullParameter(itemStack, "it");
        return Intrinsics.areEqual(itemStack.getItem(), Items.OBSIDIAN);
    }

    private static final Unit u(BlockHitResult blockHitResult) {
        long l10;
        long l11 = l10 = b ^ 0x3F2BBEA0091BL;
        long l12 = l11 ^ 0x28B94310A492L;
        long l13 = l11 ^ 0x460DA7B8C932L;
        Mc.r(l12).interactBlock(Mc.f(l13), Hand.MAIN_HAND, blockHitResult);
        Mc.f(l13).swingHand(Hand.MAIN_HAND);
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
                        Phase.b = KeyCombiner.a(2329416698407246926L, 4882803438321427331L, MethodHandles.lookup().lookupClass()).a(5713420313469L);
                        EnumHolder135 = var20 = Phase.b ^ 134209048963228L;
                        var22Fixall = EnumHolder135 ^ 16644580494828L;
                        var24_2 = EnumHolder135 ^ 67146037660191L;
                        var26_3 = EnumHolder135 ^ 86359417968217L;
                        Phase.f = new HashMap<K, V>(13);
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
                        var18_6 = new String[33];
                        var16_7 = 0;
                        var15_8 = "$\u0011B\u00a9w\u00f1\u0018\u0018\u000ejx\u0090\u008a\u0085V\u00b0\u0089+\u0099\u00f3\u0096~\u00e60\u009c8\u00c31\u00f0I`_\u0095\u0016\u0086\u00f5\u00dfHL\u00d8s\u0013\u00eb\u00b4\u0014\u00f8uD\u0010\u00d5 ;\u00e1t\u00bbV\u0001\u00f5\u00ca\u00fb{9\u00fdl\u00a6\u0010s\u00e8z\u0093\u00b8\u00fe*z\u00d2p\u001b\u0093~\\\u00c6\u0019 \u00dd\u00aa7 sJ\u00f0\u00ce\u00ee\r\u00af\u0000\u0016c\u00ad2\u00aa\u00aa%\u0094\u00f9lX\u00a1\u0095xmPB\u00cfp\u001a\u0018\u00d1\u00b9\u007f\u00e0\u0088\u0007\u00dc-.q\u00ee\u00b3\u00b7*:\u0013\u00a4|\u009cg\u0084a!\u00b5(f)\u000f\u001e\u0007.\u0080\u008dA\u0081\u00a5=\u00d4\u008d(e\u00e5\fdj\u0007m\u0098\u00eb-uR\u00c0\u0094?\u0007e\u007fP\u00a6#\u00ba\u00b7\u00f6\u000e \u0001\u00f0\u00fb\u000f\\5\u0080\u0002\u0090\u00b3\u00a7\u00db6\u008b\u009c\u00a1\u0002\u00e7\u008b\u0019H\u00a3\u00ae5\u00be\u0003\u00ba\u00b0\u0088`\u0088\u0095(\u00aa\u00d8\u009b9\u00cc\u00e2c\u00985\u0000o\u00ed!(K\u000eZ\u00a9\u00adG`\u00c2\u00e9Y\rt\u00af\u00f3\u00fbr\u00f4\u00a1\u00f1\u0001>\u00d9\u00f2Z f\u0010\f\u00e4\u009a\u00f5\u00b4v6\u001e\u00edV\r't\u000b>\u00ae(\u00e5/'\u0004\u00e2\u00bc\f\u0013l\u00b5\u00b2\u00ee\t\u00da\u00fb\u00d1)\u00a6\u0098\u00a59\u00eb\u009ap\u00f7\u00ba\u00d5\u00fc\u00fbl\u00d6\u00d3\u009d\u00df\u00faX@\u00a46\u00f0\u0018\u00bdu\u0000\n\u00c4\u00ea\u000b0\u00a0\u00d1\u0089rm\u0097t\u0088-r!\u00b0\u00e5\u000f\u0005~\u0018\u00e3\u00cb\u008cY\u00b1du\u0015,1/\u00db\tG\u0016mP\u00a1\u008cA\u0091\u00f8\u00d8\u00f8\u0010\u00c2\u000b\u00c3\u0019\u00ed\u00d9\u009e\u00c6\u00ee\u0000\u00f0\u009b\t\u00e2\u00e4-\u0010\u0094\u00979\u00df\u00c2\u0002\u0097\u00a6\u0015g\u001c<l\u0003\u0006M(~O>\u00c1\u00e4 Z\u000f\u00d5c\u00fa%\u00d1g0\u00f1\u0090e\u00d2|s\u009b\"\u007f\u00ee_\u00d0\u00c42\u0082%\u00d2\u0098\u00f1\u00e3&\u00b4\u00fb\u0084\u00ef \u00fb\u0005Noa2\u00a5D\u0017\u00e8\u00d2\u0005\u0083\u00b4\u0089\u001e\u00abB\u000e\u008a\u00e1\u0000\u00dc\u00edc\u00b5\\\u001e\\\u00b7mX \u00abB\u00f1\u00c9b\u00ca\u00bek\u00f9;\u00d5\u00a9^\u00eb\u00af\u00dc\u00ae\u00bd\u0096hQ$'pFQ\u00d7\u000e+md\u00a88\u00ae{\u00f4F\u00d9\u001c\u00e1\u0091\"\u00ec\"F\u00dd\u00c1\u00f8\u00e3\u00eaAb\u00c6\u008fX\u009c\u00fc)6\u00c5\u00b2T\u00fd\u000b\u007fl\u00f8\u00b8\u009c\u0084B\u00ab\u00b7\u00b3\u00fct\u00c9\u00e0q\u00d67\u0084d\u00ce\u00ce\u00cc\u00e0W\u0093\u0018EF=\u0007\u0080)b\u00bc\u00b6l=\u00b9\u00ca\u001a\u00ac\u00b9%G\u00cc\u00d5q\u00d0\u00dc\u00c0 \u0013y\u00b51\u0093!)f\u00ae1\u00a2r<\u00e8l\r&\u009b6\u008e\u00d5\u00e8K\u00de%YTrQ<\u00b3\u00c1(c\u00b0\u00e3\u00f4\u00864\u00fa\u00d7[\u0012:\u008a\u00bf\b\u00e6r\u00e2\u001c9BT\u00d8\u00f4\u009a\u00f2w\u00b7\u00d0\u0093.\u0092\u00ef5H\u00b5\u00ff\u00b2\u00bci\u00b6\u0018\u0001\u00efh\u00f5\u00d0\u0093\u0016\u00ba\u008b]>MJ\u00c3`\u0098\u00fb\f\u00bb:WatermarkWidget\u00de\u00ea. \u008c0s\"NYbv\u00c0\\\u009f\u00c7\u0080\u0003\u0095+y\u00ee\u0094V\u009f\u00f2R\u008f\u00a9\u00be\u001db\u00c1\u0089-\u00ac(\u00a8\u00cd\u00861\u00f8\u0015g$\u0081=\u00c5\u009b\u00ffx\u0093\u0002\u0081\u0086It\u00e6=@\u00ec.\u008d&\u0096\u00f73o\u008b\u00b4\u00e1\u00eb?;\u0098\u00f8\u00fb \u0088\u00ee\u0092\u00b2f&e\u00fa\b\u009ej\u009e\u00195\u00edbRB\u0018\u00d2z\u0097\u0097\u00a2\u00af\u0095\u00da\u0003\u00d2\u00a9\u0012E \u0016\u00bb\u00ed\u00b6\u0080\u00b5}\u008cq\u008a\u00f0\u00d2\u00a7Q\u00bbn\u00ed\u00049\u001djp\u0007:>\u0001\u009f\n\u0000\t\u00b8&\u0010KJ\u000f\\\u00b1\u00dc\u00cauf\u0017k<\u00b0|\u00b1m\u0010\u00b37\u00dafG\u00ec\u0016k\u00ca\b\u00e1\u00e45}\u0096% C\u00e0\u00a7J\u000f\u00a8\u00c7}?\u00f3\u00d2\u00f4\u00a4F\u00c9c\u00d3\u0085\u00f8N9 j\u00d9\u00e0\u00ff\u00a3\u00cf\u00d0\u0080\u00b8- \u008an\u0006\u00b9V\u0007\"\u0017\u00cdT\f\u00dez~\u00fa\u001933DS\u00c3\u00c2\u009e\u00ce\u00e4\u00d3\u00e9<0\u009c\u00d12\u0010\u00eb\u00d3j&\\m X\u009fQ K\u0003k\u00b9\u00db";
                        var17_9 = "$\u0011B\u00a9w\u00f1\u0018\u0018\u000ejx\u0090\u008a\u0085V\u00b0\u0089+\u0099\u00f3\u0096~\u00e60\u009c8\u00c31\u00f0I`_\u0095\u0016\u0086\u00f5\u00dfHL\u00d8s\u0013\u00eb\u00b4\u0014\u00f8uD\u0010\u00d5 ;\u00e1t\u00bbV\u0001\u00f5\u00ca\u00fb{9\u00fdl\u00a6\u0010s\u00e8z\u0093\u00b8\u00fe*z\u00d2p\u001b\u0093~\\\u00c6\u0019 \u00dd\u00aa7 sJ\u00f0\u00ce\u00ee\r\u00af\u0000\u0016c\u00ad2\u00aa\u00aa%\u0094\u00f9lX\u00a1\u0095xmPB\u00cfp\u001a\u0018\u00d1\u00b9\u007f\u00e0\u0088\u0007\u00dc-.q\u00ee\u00b3\u00b7*:\u0013\u00a4|\u009cg\u0084a!\u00b5(f)\u000f\u001e\u0007.\u0080\u008dA\u0081\u00a5=\u00d4\u008d(e\u00e5\fdj\u0007m\u0098\u00eb-uR\u00c0\u0094?\u0007e\u007fP\u00a6#\u00ba\u00b7\u00f6\u000e \u0001\u00f0\u00fb\u000f\\5\u0080\u0002\u0090\u00b3\u00a7\u00db6\u008b\u009c\u00a1\u0002\u00e7\u008b\u0019H\u00a3\u00ae5\u00be\u0003\u00ba\u00b0\u0088`\u0088\u0095(\u00aa\u00d8\u009b9\u00cc\u00e2c\u00985\u0000o\u00ed!(K\u000eZ\u00a9\u00adG`\u00c2\u00e9Y\rt\u00af\u00f3\u00fbr\u00f4\u00a1\u00f1\u0001>\u00d9\u00f2Z f\u0010\f\u00e4\u009a\u00f5\u00b4v6\u001e\u00edV\r't\u000b>\u00ae(\u00e5/'\u0004\u00e2\u00bc\f\u0013l\u00b5\u00b2\u00ee\t\u00da\u00fb\u00d1)\u00a6\u0098\u00a59\u00eb\u009ap\u00f7\u00ba\u00d5\u00fc\u00fbl\u00d6\u00d3\u009d\u00df\u00faX@\u00a46\u00f0\u0018\u00bdu\u0000\n\u00c4\u00ea\u000b0\u00a0\u00d1\u0089rm\u0097t\u0088-r!\u00b0\u00e5\u000f\u0005~\u0018\u00e3\u00cb\u008cY\u00b1du\u0015,1/\u00db\tG\u0016mP\u00a1\u008cA\u0091\u00f8\u00d8\u00f8\u0010\u00c2\u000b\u00c3\u0019\u00ed\u00d9\u009e\u00c6\u00ee\u0000\u00f0\u009b\t\u00e2\u00e4-\u0010\u0094\u00979\u00df\u00c2\u0002\u0097\u00a6\u0015g\u001c<l\u0003\u0006M(~O>\u00c1\u00e4 Z\u000f\u00d5c\u00fa%\u00d1g0\u00f1\u0090e\u00d2|s\u009b\"\u007f\u00ee_\u00d0\u00c42\u0082%\u00d2\u0098\u00f1\u00e3&\u00b4\u00fb\u0084\u00ef \u00fb\u0005Noa2\u00a5D\u0017\u00e8\u00d2\u0005\u0083\u00b4\u0089\u001e\u00abB\u000e\u008a\u00e1\u0000\u00dc\u00edc\u00b5\\\u001e\\\u00b7mX \u00abB\u00f1\u00c9b\u00ca\u00bek\u00f9;\u00d5\u00a9^\u00eb\u00af\u00dc\u00ae\u00bd\u0096hQ$'pFQ\u00d7\u000e+md\u00a88\u00ae{\u00f4F\u00d9\u001c\u00e1\u0091\"\u00ec\"F\u00dd\u00c1\u00f8\u00e3\u00eaAb\u00c6\u008fX\u009c\u00fc)6\u00c5\u00b2T\u00fd\u000b\u007fl\u00f8\u00b8\u009c\u0084B\u00ab\u00b7\u00b3\u00fct\u00c9\u00e0q\u00d67\u0084d\u00ce\u00ce\u00cc\u00e0W\u0093\u0018EF=\u0007\u0080)b\u00bc\u00b6l=\u00b9\u00ca\u001a\u00ac\u00b9%G\u00cc\u00d5q\u00d0\u00dc\u00c0 \u0013y\u00b51\u0093!)f\u00ae1\u00a2r<\u00e8l\r&\u009b6\u008e\u00d5\u00e8K\u00de%YTrQ<\u00b3\u00c1(c\u00b0\u00e3\u00f4\u00864\u00fa\u00d7[\u0012:\u008a\u00bf\b\u00e6r\u00e2\u001c9BT\u00d8\u00f4\u009a\u00f2w\u00b7\u00d0\u0093.\u0092\u00ef5H\u00b5\u00ff\u00b2\u00bci\u00b6\u0018\u0001\u00efh\u00f5\u00d0\u0093\u0016\u00ba\u008b]>MJ\u00c3`\u0098\u00fb\f\u00bb:WatermarkWidget\u00de\u00ea. \u008c0s\"NYbv\u00c0\\\u009f\u00c7\u0080\u0003\u0095+y\u00ee\u0094V\u009f\u00f2R\u008f\u00a9\u00be\u001db\u00c1\u0089-\u00ac(\u00a8\u00cd\u00861\u00f8\u0015g$\u0081=\u00c5\u009b\u00ffx\u0093\u0002\u0081\u0086It\u00e6=@\u00ec.\u008d&\u0096\u00f73o\u008b\u00b4\u00e1\u00eb?;\u0098\u00f8\u00fb \u0088\u00ee\u0092\u00b2f&e\u00fa\b\u009ej\u009e\u00195\u00edbRB\u0018\u00d2z\u0097\u0097\u00a2\u00af\u0095\u00da\u0003\u00d2\u00a9\u0012E \u0016\u00bb\u00ed\u00b6\u0080\u00b5}\u008cq\u008a\u00f0\u00d2\u00a7Q\u00bbn\u00ed\u00049\u001djp\u0007:>\u0001\u009f\n\u0000\t\u00b8&\u0010KJ\u000f\\\u00b1\u00dc\u00cauf\u0017k<\u00b0|\u00b1m\u0010\u00b37\u00dafG\u00ec\u0016k\u00ca\b\u00e1\u00e45}\u0096% C\u00e0\u00a7J\u000f\u00a8\u00c7}?\u00f3\u00d2\u00f4\u00a4F\u00c9c\u00d3\u0085\u00f8N9 j\u00d9\u00e0\u00ff\u00a3\u00cf\u00d0\u0080\u00b8- \u008an\u0006\u00b9V\u0007\"\u0017\u00cdT\f\u00dez~\u00fa\u001933DS\u00c3\u00c2\u009e\u00ce\u00e4\u00d3\u00e9<0\u009c\u00d12\u0010\u00eb\u00d3j&\\m X\u009fQ K\u0003k\u00b9\u00db".length();
                        var14_10 = 48;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = Phase.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u0016\"\u00aaK\u00d3f8\u00efvh\u0082\u0096Q\u0087\u0080\u00d8\u00a0\u0094\u0099</(`\u00c0\u00102Q\u0098$j\u0016\u0000\u00e9\u00bd\u00af\u0090\u00e2\u00b3\u0010\u00fa\u009b";
                            var17_9 = "\u0016\"\u00aaK\u00d3f8\u00efvh\u0082\u0096Q\u0087\u0080\u00d8\u00a0\u0094\u0099</(`\u00c0\u00102Q\u0098$j\u0016\u0000\u00e9\u00bd\u00af\u0090\u00e2\u00b3\u0010\u00fa\u009b".length();
                            var14_10 = 24;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = Phase.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block19;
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
                Phase.c = var18_6;
                Phase.e = new String[33];
                Phase.l = new HashMap<K, V>(13);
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
                var6_15 = new long[12];
                var3_16 = 0;
                var4_17 = "Y\u00b0\u00b5\u0005P*\u00b7)\u0002gc\u00c7P\u00eejU\n^\u0006!\u00d6\u001f\u00c2\u00ac\u00161\u00dc|1s\u00fc$\u00cf6n&\u00078\u009c]\u00ca\u0017\u001e\u00e5\u00b18\u0002k\u00b1\u00ae\u00c7\u0087\u00f1\u0002\u0092\u00e5\u00da\u0080\u008b\f\u0086\u00d4\u00db$\u00bd\u00f3\u00d69(/#\u0012zS\u00bf\u00ee}\u00ab\u00e6\u00aa";
                var5_18 = "Y\u00b0\u00b5\u0005P*\u00b7)\u0002gc\u00c7P\u00eejU\n^\u0006!\u00d6\u001f\u00c2\u00ac\u00161\u00dc|1s\u00fc$\u00cf6n&\u00078\u009c]\u00ca\u0017\u001e\u00e5\u00b18\u0002k\u00b1\u00ae\u00c7\u0087\u00f1\u0002\u0092\u00e5\u00da\u0080\u008b\f\u0086\u00d4\u00db$\u00bd\u00f3\u00d69(/#\u0012zS\u00bf\u00ee}\u00ab\u00e6\u00aa".length();
                var2_19 = 0;
                while (true) {
                    var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                    v11 = var6_15;
                    v12 = var3_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "\u0005\u00db\u0098\u00d2\u00b3\u0002\u00d5Un#\u00d2\u00d6 60\u00c8";
                    var5_18 = "\u0005\u00db\u0098\u00d2\u00b3\u0002\u00d5Un#\u00d2\u00d6 60\u00c8".length();
                    var2_19 = 0;
                    while (true) {
                        var7_20 = var4_17.substring(var2_19, var2_19 += 8).getBytes("ISO-8859-1");
                        v11 = var6_15;
                        v12 = var3_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var0_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl108:
                // 1 sources

                ** continue;
            }
        }
        Phase.i = var6_15;
        Phase.k = new Integer[12];
        5166134945935239751L ^ var20;
        var28_23 = new KProperty[7];
        7110432284019521144L ^ var20;
        1719471223049129340L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(Phase.class, "mode", "getMode()Lsu/catlean/EnumHolder49;", 0));
        8420732029465333965L ^ var20;
        4997291455533676647L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(Phase.class, "onlyOnGround", "getOnlyOnGround()Z", 0));
        2479260984416893388L ^ var20;
        6646643342352783397L ^ var20;
        var28_23[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Phase.class, "autoDisable", "getAutoDisable()Z", 0));
        2792853261827747596L ^ var20;
        2078251894732340666L ^ var20;
        var28_23[3] = Reflection.property1(new PropertyReference1Impl(Phase.class, "antiSwim", "getAntiSwim()Z", 0));
        2958644600800130501L ^ var20;
        2836254467776804200L ^ var20;
        var28_23[4] = Reflection.property1(new PropertyReference1Impl(Phase.class, "fill", "getFill()Z", 0));
        1833504866387340175L ^ var20;
        2322011503124145479L ^ var20;
        var28_23[5] = Reflection.property1(new PropertyReference1Impl(Phase.class, "grim", "getGrim()Z", 0));
        7148804399739048940L ^ var20;
        7215884383854313698L ^ var20;
        488175463585795650L ^ var20;
        var28_23[6] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Phase.class, "switchMode", "getSwitchMode()Lsu/catlean/EnumHolder134;", 0));
        Phase.w = var28_23;
        Phase.A = new Phase(var26_3);
        4558660540947679681L ^ var20;
        6462033302740620959L ^ var20;
        Phase.d = SettingFactory.M((ModuleApi)Phase.A, "mode", EnumHolder49.VANILLA, null, null, 12, null, var22Fixall);
        8014172930782783723L ^ var20;
        Phase.g = SettingFactory.R(Phase.A, "only-HighJump-ground", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Q(), ()Ljava/lang/Boolean;)(), 4, var24_2, null);
        4852528020560836411L ^ var20;
        Phase.W = SettingFactory.R(Phase.A, "auto-disable", false, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), 4, var24_2, null);
        5906406615350463717L ^ var20;
        Phase.X = SettingFactory.R(Phase.A, "anti-swim", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, L(), ()Ljava/lang/Boolean;)(), 4, var24_2, null);
        4483113659550205444L ^ var20;
        Phase.N = SettingFactory.R(Phase.A, "fill", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, H(), ()Ljava/lang/Boolean;)(), 4, var24_2, null);
        8815395990622090038L ^ var20;
        Phase.n = SettingFactory.R(Phase.A, "grim", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, W(), ()Ljava/lang/Boolean;)(), 4, var24_2, null);
        2627689951077536922L ^ var20;
        Phase.I = SettingFactory.M((ModuleApi)Phase.A, "switch", EnumHolder134.SILENT_FULL, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, j(), ()Ljava/lang/Boolean;)(), 4, null, var22Fixall);
        Phase.x = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5DF1;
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
                throw new RuntimeException("su/catlean/Phase", exception);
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
            Phase.e[n11] = Phase.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Phase.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Phase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x74F3;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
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
                throw new RuntimeException("su/catlean/Phase", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Phase.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Phase.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Phase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Phase.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Phase.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

