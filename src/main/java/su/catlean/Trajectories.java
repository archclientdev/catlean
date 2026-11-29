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
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.EggItem;
import net.minecraft.item.EnderPearlItem;
import net.minecraft.item.ExperienceBottleItem;
import net.minecraft.item.Item;
import net.minecraft.item.LingeringPotionItem;
import net.minecraft.item.SnowballItem;
import net.minecraft.item.SplashPotionItem;
import net.minecraft.item.TridentItem;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.RenderUtil01;
import su.catlean.ClickGuiState;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.api.event.events.player.FreecamStateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.ItemUtil03;
import su.catlean.ReflectionUtil53;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Bind;
import su.catlean.BowMinecart;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.LambdaFn30;
import su.catlean.ColorPalette;
import su.catlean.BooleanSetting;

public final class Trajectories
extends ModuleBase {
    @NotNull
    public static final Trajectories B;
    static final KProperty[] t;
    @NotNull
    private static final LambdaFn30 J;
    @NotNull
    private static final BooleanSetting A;
    @Nullable
    private static Vec3d O;
    @NotNull
    private static final ClickGuiState z;
    @NotNull
    private static Vec3d X;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private Trajectories(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7B745A96253CL;
        super(l11, (String)((Object)Trajectories.b("a", (int)4234, (long)(0x5A95DBEA23810886L ^ l10))), CategoryRegistry.g(), null, 4, null);
    }

    private final Bind j(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5851B652855CL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)J.k((short)n10, this, t[0], (short)n11, n12);
    }

    private final void g(char c10, int n10, Bind n_2, short s10) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x397F0339BAA3L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        J.P(this, n11, t[0], (short)n12, n_2, (short)n13);
    }

    private final boolean p(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x74134498B8CFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)A.k((short)n10, this, t[1], (short)n11, n12);
    }

    private final void I(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x60308F783423L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        A.P(this, n10, t[1], (short)n11, bl2, (short)n12);
    }

    private final boolean F(Item item, long l10) {
        boolean bl2;
        block26: {
            block28: {
                block27: {
                    l10 = b ^ l10;
                    CallSite callSite = ReflectionInterop.a("A", (long)-4379550255188875102L, (long)l10);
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
                                                                try {
                                                                    try {
                                                                        bl2 = item instanceof EnderPearlItem;
                                                                        if (callSite == null) break block26;
                                                                        if (bl2) break block27;
                                                                    }
                                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    bl2 = item instanceof TridentItem;
                                                                    if (callSite == null) break block26;
                                                                }
                                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                if (bl2) break block27;
                                                            }
                                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            bl2 = item instanceof ExperienceBottleItem;
                                                            if (callSite == null) break block26;
                                                        }
                                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        if (bl2) break block27;
                                                    }
                                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    bl2 = item instanceof SnowballItem;
                                                    if (callSite == null) break block26;
                                                }
                                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (bl2) break block27;
                                            }
                                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            bl2 = item instanceof EggItem;
                                            if (callSite == null) break block26;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (bl2) break block27;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    bl2 = item instanceof SplashPotionItem;
                                    if (callSite == null) break block26;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (bl2) break block27;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            bl2 = item instanceof LingeringPotionItem;
                            if (callSite == null) break block26;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (!bl2) break block28;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                bl2 = true;
                break block26;
            }
            bl2 = false;
        }
        return bl2;
    }

    private final float Y(long l10, Item item) {
        float f10;
        l10 = b ^ l10;
        try {
            f10 = item instanceof BowItem ? 1.0f : 0.4f;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
        return f10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final float V(Item var1Fixall, long var2_2) {
        block20: {
            block21: {
                block18: {
                    block19: {
                        block17: {
                            var2_2 = Trajectories.b ^ var2_2;
                            var4_3 = ReflectionInterop.a("A", (long)4981713845899128504L, (long)var2_2);
                            try {
                                try {
                                    EnumHolder135 = var1Fixall instanceof SplashPotionItem;
                                    if (var4_3 == null) break block17;
                                    if (!EnumHolder135) {
                                    }
                                    ** GOTO lbl33
                                }
                                catch (NoWhenBranchMatchedException Proxy) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                EnumHolder135 = var1Fixall instanceof LingeringPotionItem;
                            }
                            catch (NoWhenBranchMatchedException ShaderManager) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        try {
                            try {
                                Internal36 = var4_3;
                                if (var2_2 >= 0L) {
                                    if (Internal36 == null) break block18;
                                    if (!EnumHolder135) break block19;
                                }
                                ** GOTO lbl45
                            }
                            catch (NoWhenBranchMatchedException ReflectionUtil156) {
                                throw new NoWhenBranchMatchedException();
                            }
lbl33:
                            // WatermarkWidget sources

                            return 0.39f;
                        }
                        catch (NoWhenBranchMatchedException EnumHolder136) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    EnumHolder135 = var1Fixall instanceof ExperienceBottleItem;
                }
                try {
                    try {
                        if (var2_2 <= 0L) break block20;
                        Internal36 = var4_3;
lbl45:
                        // WatermarkWidget sources

                        if (Internal36 == null) break block20;
                        if (!EnumHolder135) break block21;
                    }
                    catch (NoWhenBranchMatchedException EnumHolder137) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return 0.59f;
                }
                catch (NoWhenBranchMatchedException ReflectionUtil157) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            EnumHolder135 = var1Fixall instanceof TridentItem;
        }
        try {
            if (EnumHolder135) {
                return WatermarkWidget.0f;
            }
        }
        catch (NoWhenBranchMatchedException RenderUtil08) {
            throw new NoWhenBranchMatchedException();
        }
        return 1.5f;
    }

    private final int n(long l10, Item item) {
        Object object;
        block10: {
            block13: {
                int n10;
                block12: {
                    block11: {
                        l10 = b ^ l10;
                        CallSite callSite = ReflectionInterop.a("A", (long)-4009058760291064890L, (long)l10);
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            object = item instanceof SplashPotionItem;
                                            if (callSite == null) break block10;
                                            if (object != 0) break block11;
                                        }
                                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        object = item instanceof LingeringPotionItem;
                                        if (callSite == null) break block10;
                                    }
                                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (l10 <= 0L) break block12;
                                    if (object != 0) break block11;
                                }
                                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                object = item instanceof ExperienceBottleItem;
                                if (callSite == null) break block10;
                            }
                            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if (object == 0) break block13;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    n10 = 30797;
                }
                object = Trajectories.c("i", (int)n10, (long)(0xC941AF548E2E464L ^ l10));
                break block10;
            }
            object = 0;
        }
        return object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    private final float R(Item item, long l10) {
        boolean bl2;
        block11: {
            CallSite callSite;
            block10: {
                l10 = b ^ l10;
                callSite = ReflectionInterop.a("A", (long)4213831761061745120L, (long)l10);
                try {
                    try {
                        bl2 = item instanceof SplashPotionItem;
                        if (callSite == null) break block10;
                        if (bl2) return 4.0f;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    bl2 = item instanceof LingeringPotionItem;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                try {
                    if (l10 <= 0L || callSite == null) break block11;
                    if (bl2) return 4.0f;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
                bl2 = item instanceof ExperienceBottleItem;
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
        try {
            if (!bl2) return 0.5f;
            return 4.0f;
        }
        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
            throw new NoWhenBranchMatchedException();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow
    private final void m(FreecamStateEvent freecamStateEvent) {
        long l10;
        int n10;
        int n11;
        int n12;
        long l11;
        long l12;
        block11: {
            int n13;
            block10: {
                long l13 = l12 = b ^ 0xA8033D86EF5L;
                long l14 = l13 ^ 0x27F313F0C369L;
                l11 = l13 ^ 0x7C51EE7861CBL;
                long l15 = l13 ^ 0x5EC364851118L;
                n12 = (int)(l15 >>> 48);
                n11 = (int)(l15 << 16 >>> 48);
                n10 = (int)(l15 << 32 >>> 32);
                l10 = l13 ^ 0x6719D0039C21L;
                long l16 = l13 ^ 0x6021A8BC1974L;
                String string = "[Lsu.catlean.ModuleBase;@5a50d9fc";
                try {
                    try {
                        try {
                            if (O == null) return;
                            n13 = this.j(l16).y();
                            if (string == null) break block10;
                        }
                        catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (n13 == -1) return;
                    }
                    catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                        throw new NoWhenBranchMatchedException();
                    }
                    n13 = RenderUtil01.O(this.j(l16).y(), l14) ? 1 : 0;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            try {
                try {
                    if (n13 != 0 && Mc.H((short)n12, (short)n11, n10).getCameraEntity() != null) break block11;
                    return;
                }
                catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
        }
        freecamStateEvent.cancel();
        Vec3d vec3d = Mc.f(l11).getEyePos();
        long cfr_ignored_0 = 0x7A3E6FC1EA4A5CDBL ^ l12;
        Intrinsics.checkNotNullExpressionValue(vec3d, "getEyePosition(...)");
        Vec3d vec3d2 = O;
        Intrinsics.checkNotNull(vec3d2);
        Vec3d vec3d3 = vec3d2.add(0.0, (double)Mc.f(l11).getEyeHeight(Mc.f(l11).getPose()), 0.0);
        long cfr_ignoredFixall = 0x4D87DD7C71C2425CL ^ l12;
        Intrinsics.checkNotNullExpressionValue(vec3d3, "add(...)");
        Vec3d vec3d4 = ProjectionUtil.A.J(vec3d, vec3d3, JsonUtil55.a(), l10);
        freecamStateEvent.setX(vec3d4.x);
        freecamStateEvent.setY(vec3d4.y);
        freecamStateEvent.setZ(vec3d4.z);
        Entity entity = Mc.H((short)n12, (short)n11, n10).getCameraEntity();
        Intrinsics.checkNotNull(entity);
        freecamStateEvent.setYaw(entity.getYaw());
        freecamStateEvent.setPitch(0.0f);
    }

    @Flow
    private final void j(TickEvent tickEvent) {
        block2: {
            ClientPlayerEntity clientPlayerEntity;
            long l10 = b ^ 0x4F43EC5E188EL;
            long l11 = l10 ^ 0x1B00BB036763L;
            int n10 = (int)(l11 >>> 48);
            int n11 = (int)(l11 << 16 >>> 48);
            int n12 = (int)(l11 << 32 >>> 32);
            String string = "[Lsu.catlean.ModuleBase;@5a50d9fc";
            try {
                if (string == null) break block2;
                clientPlayerEntity = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player;
                if (clientPlayerEntity == null) break block2;
            }
            catch (NoWhenBranchMatchedException noWhenBranchMatchedException) {
                throw new NoWhenBranchMatchedException();
            }
            ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
            boolean bl2 = false;
            Vec3d vec3d = clientPlayerEntity2.getVelocity();
            long cfr_ignored_0 = 0x7F77D8C5CD37953BL ^ l10;
            Intrinsics.checkNotNullExpressionValue(vec3d, "getDeltaMovement(...)");
            X = vec3d;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void d(Render3DEvent var1Fixall) {
        block47: {
            EnumHolder135 = var2_2 = Trajectories.b ^ 133602305842388L;
            var4_3 = EnumHolder135 ^ 19184822228501L;
            Proxy = EnumHolder135 ^ 122358163461727L;
            var6_4 = (int)(Proxy >>> 48);
            var7_5 = (int)(Proxy << 16 >>> 32);
            var8_6 = (int)(Proxy << 48 >>> 48);
            var9_7 = EnumHolder135 ^ 92426316584675L;
            var11_8 = EnumHolder135 ^ 93396577530184L;
            ShaderManager = EnumHolder135 ^ 50310754493241L;
            var13_9 = (int)(ShaderManager >>> 48);
            var14_10 = (int)(ShaderManager << 16 >>> 48);
            var15_11 = (int)(ShaderManager << 32 >>> 32);
            var16_12 = EnumHolder135 ^ 82707380166266L;
            var18_13 = EnumHolder135 ^ 21041826982741L;
            var20_14 = EnumHolder135 ^ 66382616145195L;
            Internal36 = EnumHolder135 ^ 88661536462331L;
            var22_15 = (int)(Internal36 >>> 48);
            var23_16 = (int)(Internal36 << 16 >>> 32);
            var24_17 = (int)(Internal36 << 48 >>> 48);
            var25_18 = "[Lsu.catlean.ModuleBase;@5a50d9fc";
            try {
                ReflectionUtil156 = Trajectories.z;
                EnumHolder136 = RenderUtil01.O(this.j(var18_13).y(), var11_8) != false ? 1.0f : 0.0f;
            }
            catch (NoWhenBranchMatchedException EnumHolder137) {
                throw new NoWhenBranchMatchedException();
            }
            ReflectionUtil156.j(EnumHolder136, var4_3);
            Trajectories.O = null;
            ReflectionUtil157 = Mc.H((short)((short)var13_9), (short)((short)var14_10), (int)var15_11).options.getBobView().getValue();
            6913061882659698123L ^ var2_2;
            Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, "get(...)");
            var26_19 = (Boolean)ReflectionUtil157;
            Mc.H((short)((short)var13_9), (short)((short)var14_10), (int)var15_11).options.getBobView().setValue((Object)false);
            for (AbstractClientPlayerEntity var28_21 : Mc.i((char)var6_4, var7_5, (short)var8_6).getPlayers()) {
                block58: {
                    block57: {
                        block55: {
                            block52: {
                                block54: {
                                    block53: {
                                        block50: {
                                            block51: {
                                                block49: {
                                                    block48: {
                                                        2955012407138104615L ^ var2_2;
                                                        Intrinsics.checkNotNullExpressionValue(var28_21.getMainHandStack(), "getMainHandItem(...)");
                                                        7979118125294308739L ^ var2_2;
                                                        Intrinsics.checkNotNullExpressionValue(var28_21.getOffHandStack(), "getOffhandItem(...)");
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var25_18 == null) break block47;
                                                                    RenderUtil08 = var29_22.getItem() instanceof BowItem;
                                                                    if (var25_18 == null) break block48;
                                                                }
                                                                catch (NoWhenBranchMatchedException ItemUtil10) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                                if (!RenderUtil08) {
                                                                }
                                                                ** GOTO lbl108
                                                            }
                                                            catch (NoWhenBranchMatchedException v10) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            RenderUtil08 = var29_22.getItem() instanceof CrossbowItem;
                                                        }
                                                        catch (NoWhenBranchMatchedException v11) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (var25_18 == null) break block49;
                                                            if (!RenderUtil08) {
                                                            }
                                                            ** GOTO lbl108
                                                        }
                                                        catch (NoWhenBranchMatchedException v12) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        v13 = var29_22.getItem();
                                                        3297917078258595897L ^ var2_2;
                                                        Intrinsics.checkNotNullExpressionValue(v13, "getItem(...)");
                                                        RenderUtil08 = this.F(v13, var16_12);
                                                    }
                                                    catch (NoWhenBranchMatchedException v14) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var25_18 == null) break block50;
                                                        if (!RenderUtil08) break block51;
                                                    }
                                                    catch (NoWhenBranchMatchedException v15) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
lbl108:
                                                    // 3 sources

                                                    v16 = Hand.MAIN_HAND;
                                                    break block52;
                                                }
                                                catch (NoWhenBranchMatchedException v17) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            }
                                            RenderUtil08 = var30_23.getItem() instanceof BowItem;
                                        }
                                        try {
                                            try {
                                                if (var25_18 == null) break block53;
                                                if (!RenderUtil08) {
                                                }
                                                ** GOTO lbl158
                                            }
                                            catch (NoWhenBranchMatchedException v18) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            RenderUtil08 = var30_23.getItem() instanceof CrossbowItem;
                                        }
                                        catch (NoWhenBranchMatchedException v19) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    }
                                    try {
                                        try {
                                            if (var25_18 == null) break block54;
                                            if (!RenderUtil08) {
                                            }
                                            ** GOTO lbl158
                                        }
                                        catch (NoWhenBranchMatchedException v20) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        v21 = var30_23.getItem();
                                        8189107989556609308L ^ var2_2;
                                        Intrinsics.checkNotNullExpressionValue(v21, "getItem(...)");
                                        RenderUtil08 = this.F(v21, var16_12);
                                    }
                                    catch (NoWhenBranchMatchedException v22) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                try {
                                    if (!RenderUtil08) continue;
lbl158:
                                    // 3 sources

                                    v16 = Hand.OFF_HAND;
                                }
                                catch (NoWhenBranchMatchedException v23) {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            var31_24 = v16;
                            try {
                                v24 = var31_24 == Hand.OFF_HAND ? var30_23.getItem() : var29_22.getItem();
                            }
                            catch (NoWhenBranchMatchedException v25) {
                                throw new NoWhenBranchMatchedException();
                            }
                            var33_27 = v24;
                            Intrinsics.checkNotNull(var33_27);
                            var32_25 = var33_27;
                            v26 = Enchantments.MULTISHOT;
                            6198132915640645495L ^ var2_2;
                            Intrinsics.checkNotNullExpressionValue(v26, "MULTISHOT");
                            var33_26 = su.catlean.ItemUtil03.Q(var30_23, var9_7, v26);
                            v27 = Enchantments.MULTISHOT;
                            3354113958933889565L ^ var2_2;
                            Intrinsics.checkNotNullExpressionValue(v27, "MULTISHOT");
                            var34_28 = su.catlean.ItemUtil03.Q(var29_22, var9_7, v27);
                            var35_29 = RenderUtil.E.j(var20_14, var28_21.lastYaw, var28_21.getYaw());
                            try {
                                block56: {
                                    try {
                                        try {
                                            try {
                                                v28 = var30_23.getItem() instanceof CrossbowItem;
                                                if (var25_18 == null) break block55;
                                                if (!v28) break block56;
                                            }
                                            catch (NoWhenBranchMatchedException v29) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            v28 = var33_26;
                                            if (var25_18 == null) break block55;
                                        }
                                        catch (NoWhenBranchMatchedException v30) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (!v28) {
                                        }
                                        ** GOTO lbl237
                                    }
                                    catch (NoWhenBranchMatchedException v31) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                v28 = var29_22.getItem() instanceof CrossbowItem;
                            }
                            catch (NoWhenBranchMatchedException v32) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        try {
                            if (var25_18 == null) break block57;
                            if (!v28) break block58;
                        }
                        catch (NoWhenBranchMatchedException v33) {
                            throw new NoWhenBranchMatchedException();
                        }
                        v28 = var34_28;
                    }
                    try {
                        if (!v28) break block58;
lbl237:
                        // WatermarkWidget sources

                        Intrinsics.checkNotNull(var28_21);
                        3669100917675061772L ^ var2_2;
                        this.W((PlayerEntity)var28_21, (short)var22_15, var32_25, var23_16, var35_29 - (float)10, (char)var24_17);
                        this.W((PlayerEntity)var28_21, (short)var22_15, var32_25, var23_16, var35_29, (char)var24_17);
                        3669100917675061772L ^ var2_2;
                        this.W((PlayerEntity)var28_21, (short)var22_15, var32_25, var23_16, var35_29 + (float)10, (char)var24_17);
                        if (var25_18 != null) continue;
                    }
                    catch (NoWhenBranchMatchedException v34) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                Intrinsics.checkNotNull(var28_21);
                this.W((PlayerEntity)var28_21, (short)var22_15, var32_25, var23_16, var35_29, (char)var24_17);
                if (var25_18 != null) continue;
            }
            Mc.H((short)((short)var13_9), (short)((short)var14_10), (int)var15_11).options.getBobView().setValue((Object)var26_19);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void W(@NotNull PlayerEntity player, short a, @NotNull Item item, int a, float yaw, char a) {
        block150: {
            block148: {
                block146: {
                    block147: {
                        block184: {
                            block142: {
                                block143: {
                                    block144: {
                                        block145: {
                                            block139: {
                                                block141: {
                                                    block140: {
                                                        block138: {
                                                            EnumHolder135 = var7_7 = ((long)a << 48 | (long)a << 32 >>> 16 | (long)a << 48 >>> 48) ^ Trajectories.b;
                                                            var9_8 = EnumHolder135 ^ 60707559560412L;
                                                            var11_9 = EnumHolder135 ^ 37403992742136L;
                                                            var13_10 = EnumHolder135 ^ 116825348031472L;
                                                            Proxy = EnumHolder135 ^ 62545504931472L;
                                                            var15_11 = (int)(Proxy >>> 48);
                                                            var16_12 = (int)(Proxy << 16 >>> 32);
                                                            var17_13 = (int)(Proxy << 48 >>> 48);
                                                            var18_14 = EnumHolder135 ^ 97827814361893L;
                                                            var20_15 = EnumHolder135 ^ 38504086241271L;
                                                            ShaderManager = EnumHolder135 ^ 134603652381686L;
                                                            var22_16 = (int)(ShaderManager >>> 48);
                                                            var23_17 = (int)(ShaderManager << 16 >>> 48);
                                                            var24_18 = (int)(ShaderManager << 32 >>> 32);
                                                            var25_19 = EnumHolder135 ^ 53828796776623L;
                                                            var27_20 = EnumHolder135 ^ 106438140136945L;
                                                            var29_21 = EnumHolder135 ^ 998267419966L;
                                                            var31_22 = EnumHolder135 ^ 115224914005513L;
                                                            Internal36 = EnumHolder135 ^ 131204517192664L;
                                                            var33_23 = (int)(Internal36 >>> 48);
                                                            var34_24 = (int)(Internal36 << 16 >>> 32);
                                                            var35_25 = (int)(Internal36 << 48 >>> 48);
                                                            var36_26 = EnumHolder135 ^ 139142215992109L;
                                                            var38_27 = EnumHolder135 ^ 39864483863226L;
                                                            var40_28 = EnumHolder135 ^ 27431721314173L;
                                                            var42_29 = EnumHolder135 ^ 102124223925713L;
                                                            var44_30 = EnumHolder135 ^ 9953524961046L;
                                                            var46_31 = EnumHolder135 ^ 118703501211108L;
                                                            ReflectionUtil156 = ReflectionInterop.a("A", (long)-3982961471718956253L, (long)var7_7);
                                                            Intrinsics.checkNotNullParameter(player, (String)Trajectories.b("a", (int)19823, (long)(1962123785596707337L ^ var7_7)));
                                                            Intrinsics.checkNotNullParameter(item, (String)Trajectories.b("a", (int)5696, (long)(6756458502914177324L ^ var7_7)));
                                                            Trajectories.O = null;
                                                            var49_32 = RenderUtil.E.w(player.lastX, var9_8, player.getX());
                                                            var51_33 = RenderUtil.E.w(player.lastY, var9_8, player.getY());
                                                            var48_34 = ReflectionUtil156;
                                                            var53_35 = RenderUtil.E.w(player.lastZ, var9_8, player.getZ());
                                                            var51_33 += (double)player.getEyeHeight(player.getPose());
                                                            try {
                                                                EnumHolder136 = this.p(var31_22);
                                                                if (var48_34 == null) break block138;
                                                                if (!EnumHolder136) break block139;
                                                            }
                                                            catch (NoWhenBranchMatchedException EnumHolder137) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            var51_33 -= 0.1;
                                                            EnumHolder136 = Intrinsics.areEqual(player, Mc.H((short)((short)var22_16), (short)((short)var23_17), (int)var24_18).player);
                                                        }
                                                        try {
                                                            try {
                                                                if (var48_34 == null) break block140;
                                                                if (!EnumHolder136) break block139;
                                                            }
                                                            catch (NoWhenBranchMatchedException ReflectionUtil157) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            EnumHolder136 = Intrinsics.areEqual(item, player.getOffHandStack().getItem());
                                                        }
                                                        catch (NoWhenBranchMatchedException RenderUtil08) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    if (EnumHolder136) {
                                                        var49_32 += (double)((float)Math.cos(yaw / 180.0f * 3.1415927f) * 0.16f);
                                                        var53_35 += (double)((float)Math.sin(yaw / 180.0f * 3.1415927f) * 0.16f);
                                                        try {
                                                            if (a <= '\u0000') break block141;
                                                            if (var48_34 != null) break block139;
                                                            ReflectionInterop.a("A", (Object)new int[3], (long)-4034202360027935816L, (long)var7_7);
                                                        }
                                                        catch (NoWhenBranchMatchedException ItemUtil10) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                }
                                                var49_32 -= (double)((float)Math.cos(yaw / 180.0f * 3.1415927f) * 0.16f);
                                                var53_35 -= (double)((float)Math.sin(yaw / 180.0f * 3.1415927f) * 0.16f);
                                            }
                                            var55_36 = RenderUtil.E.j(var46_31, player.lastPitch, player.getPitch());
                                            var56_37 = this.Y(var13_10, item);
                                            var57_38 = -((float)Math.sin(yaw / 180.0f * 3.1415927f)) * (float)Math.cos(var55_36 / 180.0f * 3.1415927f) * var56_37;
                                            var59_39 = -((float)Math.sin((var55_36 - (float)this.n(var42_29, item)) / 180.0f * 3.141593f)) * var56_37;
                                            var61_40 = (float)Math.cos(yaw / 180.0f * 3.1415927f) * (float)Math.cos(var55_36 / 180.0f * 3.1415927f) * var56_37;
                                            var63_41 = RenderUtil.E.j(var46_31, Math.max(0.0f, (float)player.getItemUseTime() - 1.0f), player.getItemUseTime()) / 20.0f;
                                            v10 = var63_41 * var63_41 + var63_41 * WatermarkWidget.0f;
                                            v11 = 3.0f;
                                            if (a < 0) ** GOTO lbl107
                                            var63_41 = v10 / v11;
                                            try {
                                                try {
                                                    try {
                                                        v10 = var63_41;
                                                        if (var48_34 == null) break block142;
                                                        v11 = 1.0f;
lbl107:
                                                        // WatermarkWidget sources

                                                        if (v10 > v11) break block143;
                                                    }
                                                    catch (NoWhenBranchMatchedException v12) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                    cfr_temp_0 = var63_41 - 0.0f;
                                                    v13 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                    if (var48_34 == null) break block144;
                                                }
                                                catch (NoWhenBranchMatchedException v14) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                if (v13 != false) break block145;
                                            }
                                            catch (NoWhenBranchMatchedException v15) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            v13 = (float)true;
                                            break block144;
                                        }
                                        v13 = (float)false;
                                    }
                                    if (v13 == false) break block184;
                                }
                                v10 = 1.0f;
                            }
                            var63_41 = v10;
                        }
                        var64_42 = MathHelper.sqrt((float)((float)(var57_38 * var57_38 + var59_39 * var59_39 + var61_40 * var61_40)));
                        var57_38 /= (double)var64_42;
                        var59_39 /= (double)var64_42;
                        var61_40 /= (double)var64_42;
                        try {
                            try {
                                v16 = item instanceof BowItem;
                                if (a < '\u0000' || var48_34 == null) break block146;
                                if (!v16) break block147;
                            }
                            catch (NoWhenBranchMatchedException v17) {
                                throw new NoWhenBranchMatchedException();
                            }
                            v18 = var63_41 * WatermarkWidget.0f;
                            break block148;
                        }
                        catch (NoWhenBranchMatchedException v19) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    v16 = item instanceof CrossbowItem;
                }
                try {
                    v18 = v16 != false ? WatermarkWidget.2f : 1.0f;
                }
                catch (NoWhenBranchMatchedException v20) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            var65_43 = v18 * this.V(item, var25_19);
            var57_38 *= (double)var65_43;
            var59_39 *= (double)var65_43;
            v21 = var61_40 * (double)var65_43;
            if (a >= '\u0000') {
                block149: {
                    var61_40 = v21;
                    try {
                        if (var48_34 == null) break block149;
                        if (Intrinsics.areEqual(player, Mc.H((short)((short)var22_16), (short)((short)var23_17), (int)var24_18).player)) {
                        }
                        break block150;
                    }
                    catch (NoWhenBranchMatchedException v22) {
                        throw new NoWhenBranchMatchedException();
                    }
                    var57_38 += RenderUtil.E.w(Trajectories.X.x, var9_8, player.getVelocity().x);
                    var59_39 += RenderUtil.E.w(Trajectories.X.y, var9_8, player.getVelocity().y);
                }
                v21 = var61_40 + RenderUtil.E.w(Trajectories.X.z, var9_8, player.getVelocity().z);
            }
            var61_40 = v21;
        }
        var66_44 = null;
        var67_45 = 0;
        block102: while (true) {
            v23 = var67_45;
            block103: while (v23 < Trajectories.c("i", (int)22716, (long)(4381205363596543095L ^ var7_7))) {
                var66_44 = new Vec3d(var49_32, var51_33, var53_35);
                var49_32 += var57_38;
                var51_33 += var59_39;
                v24 = var53_35 + var61_40;
                if (a <= '\u0000') ** GOTO lbl220
                var53_35 = v24;
                do {
                    block179: {
                        block182: {
                            block183: {
                                block180: {
                                    block181: {
                                        block177: {
                                            block178: {
                                                block176: {
                                                    block174: {
                                                        block170: {
                                                            block156: {
                                                                block163: {
                                                                    block162: {
                                                                        block161: {
                                                                            block159: {
                                                                                block158: {
                                                                                    block160: {
                                                                                        block157: {
                                                                                            block155: {
                                                                                                block153: {
                                                                                                    block154: {
                                                                                                        block185: {
                                                                                                            block151: {
                                                                                                                block152: {
                                                                                                                    try {
                                                                                                                        if (var48_34 == null) break block151;
                                                                                                                        if (!Intrinsics.areEqual(Mc.i((char)var15_11, var16_12, (short)var17_13).getBlockState(BlockPos.ofFloored((double)var49_32, (double)var51_33, (double)var53_35)).getBlock(), Blocks.WATER)) break block152;
                                                                                                                    }
                                                                                                                    catch (NoWhenBranchMatchedException v25) {
                                                                                                                        throw new NoWhenBranchMatchedException();
                                                                                                                    }
                                                                                                                    var57_38 *= 0.8;
                                                                                                                    var59_39 *= 0.8;
                                                                                                                    var61_40 *= 0.8;
                                                                                                                    if (a < 0 || var48_34 != null) break block185;
                                                                                                                }
                                                                                                                var57_38 *= 0.99;
                                                                                                                var59_39 *= 0.99;
                                                                                                            }
                                                                                                            v24 = var61_40 * 0.99;
lbl220:
                                                                                                            // WatermarkWidget sources

                                                                                                            var61_40 = v24;
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                v26 = var59_39;
                                                                                                                v27 = item instanceof BowItem;
                                                                                                                if (a < 0 || var48_34 == null) break block153;
                                                                                                                if (!v27) break block154;
                                                                                                            }
                                                                                                            catch (NoWhenBranchMatchedException v28) {
                                                                                                                throw new NoWhenBranchMatchedException();
                                                                                                            }
                                                                                                            v29 = 0.05000000074505806;
                                                                                                            break block155;
                                                                                                        }
                                                                                                        catch (NoWhenBranchMatchedException v30) {
                                                                                                            throw new NoWhenBranchMatchedException();
                                                                                                        }
                                                                                                    }
                                                                                                    v27 = player.getMainHandStack().getItem() instanceof CrossbowItem;
                                                                                                }
                                                                                                try {
                                                                                                    v29 = v27 != false ? 0.05000000074505806 : 0.03;
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v31) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                            }
                                                                                            var59_39 = v26 - v29;
                                                                                            var68_46 = new Vec3d(var49_32, var51_33, var53_35);
                                                                                            Intrinsics.checkNotNullExpressionValue(Mc.i((char)var15_11, var16_12, (short)var17_13).raycast(new RaycastContext(var66_44, var68_46, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, (Entity)player)), (String)Trajectories.b("a", (int)32339, (long)(3783468806560223550L ^ var7_7)));
                                                                                            try {
                                                                                                if (var69_47.getType() != HitResult.Type.BLOCK) break block156;
                                                                                                if (BowMinecart.u.G(var36_26)) {
                                                                                                }
                                                                                                ** GOTO lbl326
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v32) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                            Intrinsics.checkNotNullExpressionValue(new Box(var69_47.getBlockPos().up()).withMaxY((double)var69_47.getBlockPos().up().getY() + 0.125), (String)Trajectories.b("a", (int)32659, (long)(6900260176639267053L ^ var7_7)));
                                                                                            v33 = Mc.H((short)((short)var22_16), (short)((short)var23_17), (int)var24_18).player;
                                                                                            Intrinsics.checkNotNull(v33);
                                                                                            var72_52 = (float)v33.getBlockInteractionRange();
                                                                                            var73_55 = Mc.f(var18_14).getEyePos().distanceTo(var69_47.getBlockPos().toCenterPos());
                                                                                            try {
                                                                                                try {
                                                                                                    cfr_tempFixall = WatermarkWidget.299999952316284 - var73_55;
                                                                                                    v34 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                                    v35 = var48_34;
                                                                                                    if (a >= 0) {
                                                                                                        if (v35 == null) break block157;
                                                                                                        if (v34 > 0) break block158;
                                                                                                    }
                                                                                                    ** GOTO lbl291
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v36) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                                cfr_temp_2 = var73_55 - (double)var72_52;
                                                                                                v34 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v37) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                v35 = var48_34;
lbl291:
                                                                                                // WatermarkWidget sources

                                                                                                if (v35 == null) break block159;
                                                                                                if (v34 > 0) break block160;
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v38) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                            v34 = (double)true;
                                                                                            break block159;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v39) {
                                                                                            throw new NoWhenBranchMatchedException();
                                                                                        }
                                                                                    }
                                                                                    v34 = (double)false;
                                                                                    break block159;
                                                                                }
                                                                                v34 = (double)false;
                                                                            }
                                                                            try {
                                                                                v40 = v34 != false ? ColorPalette.I.Z(var40_28, 0) : Color.RED;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v41) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                            var71_50 = v40;
                                                                            try {
                                                                                Intrinsics.checkNotNull(var71_50);
                                                                                ProjectionUtil.B(ProjectionUtil.A, var70_48 /* !! */ , (Color)var71_50, null, 4, null, var29_21);
                                                                                ProjectionUtil.Y(ProjectionUtil.A, var70_48 /* !! */ , RenderUtil.E.e(var38_27, (Color)var71_50, RenderUtil.E.D(var44_30, (Color)var71_50) / 4.0f), null, 4, null, var27_20);
                                                                                if (a >= '\u0000') {
                                                                                    if (var48_34 != null) break block161;
                                                                                }
                                                                                ** GOTO lbl347
lbl326:
                                                                                // WatermarkWidget sources

                                                                                v42 = var69_47.getPos();
                                                                                Intrinsics.checkNotNullExpressionValue(v42, (String)Trajectories.b("a", (int)21027, (long)(88725592690179400L ^ var7_7)));
                                                                                v43 = this.R(item, var20_15);
                                                                                v44 = var69_47.getSide();
                                                                                Intrinsics.checkNotNullExpressionValue(v44, (String)Trajectories.b("a", (int)26652, (long)(1296382764494030697L ^ var7_7)));
                                                                                this.G(v42, v43, v44, var11_9, ColorPalette.I.Z(var40_28, var67_45 * Trajectories.c("i", (int)13835, (long)(3669048803216861891L ^ var7_7))));
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v45) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                v46 = (short)var33_23;
                                                                                v47 = var69_47.getPos();
                                                                                Intrinsics.checkNotNullExpressionValue(v47, (String)Trajectories.b("a", (int)7661, (long)(6527118966768628369L ^ var7_7)));
                                                                                ProjectionUtil.P(ProjectionUtil.A, v46, var34_24, var66_44, v47, ColorPalette.I.Z(var40_28, var67_45), null, false, (short)var35_25, (int)Trajectories.c("i", (int)23644, (long)(5900880769060749466L ^ var7_7)), null);
lbl347:
                                                                                // WatermarkWidget sources

                                                                                v48 = item instanceof EnderPearlItem;
                                                                                if (a < 0 || var48_34 == null) break block162;
                                                                                if (!v48) break block163;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v49) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                            v48 = Intrinsics.areEqual(player, Mc.H((short)((short)var22_16), (short)((short)var23_17), (int)var24_18).player);
                                                                        }
                                                                        catch (NoWhenBranchMatchedException v50) {
                                                                            throw new NoWhenBranchMatchedException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        if (v48) {
                                                                            Trajectories.O = var69_47.getPos();
                                                                        }
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v51) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                }
                                                                if (var48_34 != null) continue;
                                                            }
                                                            v52 = Mc.i((char)var15_11, var16_12, (short)var17_13).getEntities();
                                                            v53 = v52;
                                                            Intrinsics.checkNotNullExpressionValue(v52, (String)Trajectories.b("a", (int)27115, (long)(5522948973259032221L ^ var7_7)));
                                                            do {
                                                                var71_50 = v53;
                                                                var72_53 = false;
                                                                var73_56 = var71_50;
                                                                var74_57 = new ArrayList<E>();
                                                                var75_58 = false;
                                                                block106: for (T var77_61 : var73_56) {
                                                                    var78_63 = (Entity)var77_61;
                                                                    var79_64 = false;
                                                                    v23 = var78_63 instanceof ProjectileEntity;
                                                                    v54 = var48_34;
                                                                    while (v54 != null) {
                                                                        block167: {
                                                                            block165: {
                                                                                block168: {
                                                                                    block166: {
                                                                                        block164: {
                                                                                            try {
                                                                                                try {
                                                                                                    v54 = var48_34;
                                                                                                    if (a <= 0) continue;
                                                                                                    if (a >= '\u0000') {
                                                                                                        if (v54 == null) break block164;
                                                                                                        if (v23 != 0) break block165;
                                                                                                    }
                                                                                                    ** GOTO lbl412
                                                                                                }
                                                                                                catch (NoWhenBranchMatchedException v55) {
                                                                                                    throw new NoWhenBranchMatchedException();
                                                                                                }
                                                                                                v56 = (int)Intrinsics.areEqual(var78_63, Mc.H((short)((short)var22_16), (short)((short)var23_17), (int)var24_18).player);
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v57) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                v58 = var48_34;
lbl412:
                                                                                                // WatermarkWidget sources

                                                                                                if (a > '\u0000') {
                                                                                                    if (v58 == null) break block166;
                                                                                                    if (v56 != 0) break block165;
                                                                                                }
                                                                                                ** GOTO lbl433
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v59) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                            cfr_temp_3 = var78_63.squaredDistanceTo(var68_46) - 25.0;
                                                                                            v56 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v60) {
                                                                                            throw new NoWhenBranchMatchedException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                v58 = var48_34;
lbl433:
                                                                                                // WatermarkWidget sources

                                                                                                if (v58 == null) break block167;
                                                                                                if (v56 < 0) break block168;
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v61) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                            cfr_temp_4 = var78_63.squaredDistanceTo(var66_44) - 25.0;
                                                                                            v56 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
                                                                                            if (var48_34 == null) break block167;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v62) {
                                                                                            throw new NoWhenBranchMatchedException();
                                                                                        }
                                                                                        if (v56 >= 0) break block165;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v63) {
                                                                                        throw new NoWhenBranchMatchedException();
                                                                                    }
                                                                                }
                                                                                v56 = 1;
                                                                                break block167;
                                                                            }
                                                                            v56 = 0;
                                                                        }
                                                                        if (v56 == 0) continue block106;
                                                                        var74_57.add(var77_61);
                                                                        if (var48_34 != null) continue block106;
                                                                        break block106;
                                                                    }
                                                                    continue block103;
                                                                }
                                                                var70_48 /* !! */  = (List)var74_57;
                                                                var71_49 = 0;
                                                                var72_51 = (Iterable)var70_48 /* !! */ ;
                                                                var73_54 = false;
                                                                v53 = var72_51;
                                                            } while (a <= '\u0000');
                                                            for (E var75_59 : v53) {
                                                                block172: {
                                                                    block169: {
                                                                        block173: {
                                                                            block171: {
                                                                                var76_60 = (Entity)var75_59;
                                                                                var77_62 = false;
                                                                                Intrinsics.checkNotNullExpressionValue(var76_60.getBoundingBox(), (String)Trajectories.b("a", (int)31577, (long)(5343243331670905907L ^ var7_7)));
                                                                                var79_65 = var78_63.raycast(var66_44, var68_46);
                                                                                var80_66 = false;
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (var48_34 == null) break block169;
                                                                                                v64 = (int)var79_65.isPresent();
                                                                                                v65 = var48_34;
                                                                                                if (a >= '\u0000') {
                                                                                                    if (v65 == null) break block170;
                                                                                                }
                                                                                                ** GOTO lbl573
                                                                                            }
                                                                                            catch (NoWhenBranchMatchedException v66) {
                                                                                                throw new NoWhenBranchMatchedException();
                                                                                            }
                                                                                            if (v64 == 0) break block169;
                                                                                        }
                                                                                        catch (NoWhenBranchMatchedException v67) {
                                                                                            throw new NoWhenBranchMatchedException();
                                                                                        }
                                                                                        v68 = var71_49;
                                                                                        if (a < 0 || var48_34 == null) break block171;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v69) {
                                                                                        throw new NoWhenBranchMatchedException();
                                                                                    }
                                                                                    if (v68 != 0) break block169;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v70) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                                v71 = (short)var33_23;
                                                                                v72 = var79_65.get();
                                                                                Intrinsics.checkNotNullExpressionValue(v72, (String)Trajectories.b("a", (int)12815, (long)(8163090400183377256L ^ var7_7)));
                                                                                ProjectionUtil.P(ProjectionUtil.A, v71, var34_24, var66_44, (Vec3d)v72, ColorPalette.I.Z(var40_28, var67_45), null, false, (short)var35_25, (int)Trajectories.c("i", (int)23644, (long)(5900880769060749466L ^ var7_7)), null);
                                                                                var71_49 = 1;
                                                                                try {
                                                                                    v73 = var48_34;
                                                                                    if (a < 0) break block172;
                                                                                    if (v73 == null) break block169;
                                                                                    v68 = item instanceof EnderPearlItem;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v74) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (v68 == 0) break block169;
                                                                                        v75 = player;
                                                                                        if (var48_34 == null) break block173;
                                                                                    }
                                                                                    catch (NoWhenBranchMatchedException v76) {
                                                                                        throw new NoWhenBranchMatchedException();
                                                                                    }
                                                                                    if (Intrinsics.areEqual(v75, Mc.H((short)((short)var22_16), (short)((short)var23_17), (int)var24_18).player)) {
                                                                                    }
                                                                                    break block169;
                                                                                }
                                                                                catch (NoWhenBranchMatchedException v77) {
                                                                                    throw new NoWhenBranchMatchedException();
                                                                                }
                                                                                v75 = var76_60;
                                                                            }
                                                                            catch (NoWhenBranchMatchedException v78) {
                                                                                throw new NoWhenBranchMatchedException();
                                                                            }
                                                                        }
                                                                        Trajectories.O = v75.getBoundingBox().getCenter();
                                                                    }
                                                                    v73 = var48_34;
                                                                }
                                                                if (v73 != null) continue;
                                                                break;
                                                            }
                                                            if (a <= 0) break block179;
                                                            v64 = var71_49;
                                                        }
                                                        try {
                                                            block175: {
                                                                try {
                                                                    try {
                                                                        v65 = var48_34;
lbl573:
                                                                        // WatermarkWidget sources

                                                                        if (a >= '\u0000') {
                                                                            if (v65 == null) break block174;
                                                                            if (v64 == 0) break block175;
                                                                        }
                                                                        ** GOTO lbl599
                                                                    }
                                                                    catch (NoWhenBranchMatchedException v79) {
                                                                        throw new NoWhenBranchMatchedException();
                                                                    }
                                                                    if (var48_34 != null) continue;
                                                                }
                                                                catch (NoWhenBranchMatchedException v80) {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                            }
                                                            v64 = (cfr_temp_5 = var51_33 - -65.0) == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                        }
                                                        catch (NoWhenBranchMatchedException v81) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            v65 = var48_34;
lbl599:
                                                            // WatermarkWidget sources

                                                            if (a >= '\u0000') {
                                                                if (v65 == null) break block176;
                                                                if (v64 <= 0) continue;
                                                            }
                                                            ** GOTO lbl618
                                                        }
                                                        catch (NoWhenBranchMatchedException v82) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        cfr_temp_6 = var57_38 - 0.0;
                                                        v64 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 < 0.0 ? -1 : 1);
                                                    }
                                                    catch (NoWhenBranchMatchedException v83) {
                                                        throw new NoWhenBranchMatchedException();
                                                    }
                                                }
                                                try {
                                                    v65 = var48_34;
lbl618:
                                                    // WatermarkWidget sources

                                                    if (v65 == null) break block177;
                                                    if (v64 != 0) break block178;
                                                }
                                                catch (NoWhenBranchMatchedException v84) {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                                v64 = 1;
                                                break block177;
                                            }
                                            v64 = 0;
                                        }
                                        try {
                                            try {
                                                if (a < '\u0000') break block179;
                                                if (v64 != 0) {
                                                    cfr_temp_7 = var59_39 - 0.0;
                                                    v64 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
                                                    if (var48_34 == null) break block180;
                                                }
                                                ** GOTO lbl681
                                            }
                                            catch (NoWhenBranchMatchedException v85) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            if (v64 != 0) break block181;
                                        }
                                        catch (NoWhenBranchMatchedException v86) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        v64 = 1;
                                        break block180;
                                    }
                                    v64 = 0;
                                }
                                try {
                                    try {
                                        if (a <= '\u0000') break block179;
                                        if (v64 != 0) {
                                            cfr_temp_8 = var61_40 - 0.0;
                                            v64 = cfr_temp_8 == 0.0 ? 0 : (cfr_temp_8 < 0.0 ? -1 : 1);
                                            if (var48_34 == null) break block182;
                                        }
                                        ** GOTO lbl681
                                    }
                                    catch (NoWhenBranchMatchedException v87) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    if (v64 != 0) break block183;
                                }
                                catch (NoWhenBranchMatchedException v88) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                v64 = 1;
                                break block182;
                            }
                            v64 = 0;
                        }
                        try {
                            if (a < 0) break block179;
                            if (v64 != 0) break block179;
lbl681:
                            // 3 sources

                            v64 = (int)ProjectionUtil.P(ProjectionUtil.A, (short)var33_23, var34_24, var66_44, var68_46, ColorPalette.I.Z(var40_28, var67_45), null, false, (short)var35_25, (int)Trajectories.c("i", (int)23644, (long)(5900880769060749466L ^ var7_7)), null);
                        }
                        catch (NoWhenBranchMatchedException v89) {
                            throw new NoWhenBranchMatchedException();
                        }
                    }
                    ++var67_45;
                    if (var48_34 != null) continue block102;
                } while (a <= 0);
            }
            break;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void G(Vec3d var1Fixall, float var2_2, Direction var3_3, long var4_4, Color var6_5) {
        block19: {
            block17: {
                block18: {
                    EnumHolder135 = (var4_4 = Trajectories.b ^ var4_4) ^ 90544390190612L;
                    var7_6 = (int)(EnumHolder135 >>> 48);
                    var8_7 = (int)(EnumHolder135 << 16 >>> 32);
                    var9_8 = (int)(EnumHolder135 << 48 >>> 48);
                    var11_9 = new ArrayList<E>();
                    var12_10 = var1Fixall.x;
                    var10_11 = ReflectionInterop.a("A", (long)-7100618977905559825L, (long)var4_4);
                    var14_12 = var1Fixall.y;
                    var16_13 = var1Fixall.z;
                    var18_14 = Trajectories.c("i", (int)5667, (long)(3357428080108494629L ^ var4_4));
                    var19_15 = 0;
                    var20_16 = ProgressionUtilKt.getProgressionLastElement(0, (int)Trajectories.c("i", (int)27780, (long)(2652396603716019590L ^ var4_4)), (int)var18_14);
                    try {
                        Proxy = var19_15;
                        ShaderManager = var20_16;
                        if (var10_11 == null) break block17;
                        if (Proxy > ShaderManager) break block18;
                    }
                    catch (NoWhenBranchMatchedException Internal36) {
                        throw new NoWhenBranchMatchedException();
                    }
                    do {
                        var21_17 = (double)var19_15 * 3.141592653589793 / 180.0;
                        switch (ReflectionUtil53.m[var3_3.ordinal()]) {
                            case 1: {
                                ReflectionUtil156 = new Triple<Double, Double, Double>(Math.sin(var21_17) * (double)var2_2, Math.cos(var21_17) * (double)var2_2, 0.0);
                                break;
                            }
                            case WatermarkWidget: {
                                ReflectionUtil156 = new Triple<Double, Double, Double>(Math.sin(var21_17) * (double)var2_2, Math.cos(var21_17) * (double)var2_2, 0.0);
                                break;
                            }
                            case 3: {
                                ReflectionUtil156 = new Triple<Double, Double, Double>(0.0, Math.sin(var21_17) * (double)var2_2, -Math.cos(var21_17) * (double)var2_2);
                                break;
                            }
                            case 4: {
                                ReflectionUtil156 = new Triple<Double, Double, Double>(0.0, Math.sin(var21_17) * (double)var2_2, -Math.cos(var21_17) * (double)var2_2);
                                break;
                            }
                            case 5: {
                                ReflectionUtil156 = new Triple<Double, Double, Double>(Math.cos(var21_17) * (double)var2_2, 0.0, Math.sin(var21_17) * (double)var2_2);
                                break;
                            }
                            case 6: {
                                ReflectionUtil156 = new Triple<Double, Double, Double>(Math.cos(var21_17) * (double)var2_2, 0.0, Math.sin(var21_17) * (double)var2_2);
                                break;
                            }
                            default: {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        var23_18 = ReflectionUtil156;
                        var24_19 = ((Number)var23_18.component1()).doubleValue();
                        var26_20 = ((Number)var23_18.component2()).doubleValue();
                        var28_21 = ((Number)var23_18.component3()).doubleValue();
                        try {
                            var11_9.add(new Vec3d(var12_10 + var24_19, var14_12 + var26_20, var16_13 + var28_21));
                            Proxy = var19_15;
                            if (var4_4 <= 0L) break block19;
                            ShaderManager = var20_16;
                            if (var10_11 == null) break block17;
                            if (Proxy == ShaderManager) break;
                        }
                        catch (NoWhenBranchMatchedException EnumHolder136) {
                            throw new NoWhenBranchMatchedException();
                        }
                        var19_15 += var18_14;
                    } while (var10_11 != null);
                }
                var19_15 = 0;
                Proxy = var11_9.size();
                if (var4_4 <= 0L) break block19;
                ShaderManager = 1;
            }
            Proxy = var20_16 = Proxy - ShaderManager;
        }
        while (var19_15 < var20_16) {
            ProjectionUtil.P(ProjectionUtil.A, (short)var7_6, var8_7, (Vec3d)var11_9.get(var19_15), (Vec3d)var11_9.get(var19_15 + 1), var6_5, null, false, (short)var9_8, (int)Trajectories.c("i", (int)30590, (long)(437948044256132733L ^ var4_4)), null);
            ++var19_15;
lbl79:
            // WatermarkWidget sources

            ** while (var10_11 == null)
lbl80:
            // 1 sources

        }
lbl81:
        // WatermarkWidget sources

        if (var4_4 <= 0L) ** GOTO lbl79
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            Trajectories.b = KeyCombiner.a(5606445742960187212L, 7640775771355479511L, MethodHandles.lookup().lookupClass()).a(15062295797637L);
                            EnumHolder135 = var27 = Trajectories.b ^ 57578142513277L;
                            Proxy = EnumHolder135 ^ 4888328314740L;
                            var29Fixall = (int)(Proxy >>> 32);
                            var30_2 = (int)(Proxy << 32 >>> 48);
                            var31_3 = (int)(Proxy << 48 >>> 48);
                            ShaderManager = EnumHolder135 ^ 125627427152893L;
                            var32_4 = (int)(ShaderManager >>> 32);
                            var33_5 = (int)(ShaderManager << 32 >>> 48);
                            var34_6 = (int)(ShaderManager << 48 >>> 48);
                            var35_7 = EnumHolder135 ^ 137114365367785L;
                            var37_8 = EnumHolder135 ^ 28544455542333L;
                            Internal36 = EnumHolder135 ^ 108240553581039L;
                            var39_9 = (int)(Internal36 >>> 48);
                            var40_10 = (int)(Internal36 << 16 >>> 48);
                            var41_11 = (int)(Internal36 << 32 >>> 32);
                            Trajectories.e = new HashMap<K, V>(13);
                            var18_12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                            EnumHolder136 = new byte[8];
                            EnumHolder137 = EnumHolder136;
                            EnumHolder136[0] = (byte)(var27 >>> 56);
                            for (var19_13 = 1; var19_13 < 8; ++var19_13) {
                                EnumHolder137 = EnumHolder137;
                                EnumHolder137[var19_13] = (byte)(var27 << var19_13 * 8 >>> 56);
                            }
                            var18_12.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                            var25_14 = new String[28];
                            var23_15 = 0;
                            var22_16 = "\u0085\u00d4\u00fc*\u00a0\u00f3z*\u0087\u00d7rC\u0084\u00abx]\u00b8\u00ed\u00bc\u0088\u00d9P\u00afz(\u0016\u00acE-V\u00f3\u00b1vm\u00a0\u0013lw\u00c4\u00c1\u00e8\u00f7\u0087\u00c4OU\u00c5%\u0080\u00992H\u00f2N\u00ff\u001f\u00e8\u001f\u00c9\u0004Ls\u00e1\u00a35\u0010\u00f3c\u00e6^5\u00a5P\u00d2\u00ca\u00ac\u00db/\"8\u00fd\u001b \u00ccg\u00a7\u00eb*\u0006\u00e6\u001e\u009f\u00bd\u00d4\u00d1\u00a0\u00e6q\u00c5k\u0002YT\u000e\u0014\u00d2bP\n>\u00fc\u00ab[\u0093\u00ed(}\u007f\u0011\u0013\u0003\u00b1v\u0083\u00ae\u0099\u00bbq\u001f^h\u0097\u000b\u00e0KBf\u00c2\u0081\u00163\u0096\f\u0086\u0096xN\u0092\u00a1\u00ae\u00dd7<|\u00a8\u00bd(\u009c(\u00f4YH\u0007h\u00ef\u00f08B\u00c1\u00d7\u0002\u00dc\u00bcl\u008c\u00ff\u00caK\u00b0\u00cf\u00da\u0095\u00b6W\r\u00db\u0016\u0088/\u0003\u00d4q\u00cft\u0004@\u00a9 \u00881\u00c62X\u00ee\u008fn\u00e6\u0087P\u009b\u00b6\u00afa-\u00c8\f>-c\"\u00f2F\u0003\u00c6\u008d\u00c0!|\u009a\u00ea\u0018\u0002\u00bc^\r\u00b5\u0018X\u00f0\u008f\u009e\u00cb\u00b7\u008e'\u008d\u00db\u00aa1\r\u00f8F\u00b8\u0019\u0082\u0010\u0093\u00fdc1\u00eb\u00f4t7`\u0011\u000e\u00ae\u00b5\u0093\u008a\u00b7\u0018\u00f1$N\u00fa\u00c9\u0010\u0006\u00d3\u0083\u00bf\u00b7b\u00f7\u00c6\b\u0017\r\b\u000b\u00f6z\u00e7H} _\u00f15\u00f6GU#\u00a4-\u00d5u\u0002x\u00a5\u00afkq\u0099eE\u00c2C\u00d4\u00d8\u00ce\u0099\u00d4\u0090\u0007\u001em\u00ec0\u0089\t\u00f9\u00a7\u00b2\u00ec\u008c\u00f3\u00e5BO\u00fe\u00b0\AutoTrader\b\u00f3z\u00de;M\u00fa\u00f6\u00a4\u00f9\u00a9\u009e\u00c6\u00b6\u00b2\u00ec\u0092\u001d/x_G\u00c4s\fd]\f\u0090\u00fa\u00984\u0019\u0018\u008f\u00ba\u00b2\u0090\u00fe\u0004\u00e5\u00cb\u00f6\u00d57;\u00de6\u0018\u00bb\u00fd9\u00f0\u00ab\u00a3\u0016\u00e1]\u0018\u00c7g?xl\u0084\u00d8y\u0085So}\u00dfr\u000b\u001cw\u009d\r\u00d5\u00d7\u009d.\u00e3(\u00ceb\u00f6\u00bc\u0012\u0093\u00f0\u0097\u008d\u00df\u001f-`gQ\u0098e\u009a\u00ad\u00ee\u00c1K\u00da\u00eb\u00c6\u00cd\u00f6|\u00a8\u00ebr.:\u00c7\u0007\u00a1\u00cb;\u00f32\u0018\u0011\u00b2\u00dbq0\u00eak&\u00c6u;9Q\u00fdc\u00eb\u00ab\u0081\u0095\u00e1D\u009f\u00f9\u00a7 \u00af\u0085^\u0019\u00eb\u001b\u00e0\u0001\r\u00b7\u00f7\u00ab\u009eU{ZKExJ\u00ab\u008ax\b\u00ba\u000e\u00a3o\u001a\b>g\u0010\u00d2\u00bf\u00a4\u00bf\u00f5\u001bV\u00ee3b\u0002\u0014gt<\u00c1(Jd\u001a\u00fd\u00af\u00fd\u001c\u0018\u001d\u009b5\u001b\u0017\u001fp[\".\u00c4\"\u00ae\u0083'\u0089\\La8\u00ef\u0086!\u00b7\u00dc\u00f4\u0004\u00e9\rnq\u008c\u0010\u009d\u00884\u0084'l\u0082\u00a2Rvep\u00fe\\:x(P\u00f9Z\u00bc#\u00c7\u001a,\u0081\u009f\u00d9\u00fa;:\u000e!*\u00cb\u00ce0e\u00b7=\u0007\u00dc\u00dc\u0017\u00a3<`X\u00fd\u00ce%\u0092\u007f\u00996\n\u00e2(V\u00ac\u00dd\u00b1\u00a6`tv1\u00fc^\u00c3\u009b]\u0019\u00a8X\u00d1\u00fb\u00e5\u0081\u00b8\u000ecdo\u0099J\u00f3\u00d1\u00b0\u0083Q\u0011V\u0007\u0005\u00a5\u00c5\u0096  T\u00ac\u0096\u00eaE\u008bj>\u00c1\u00d3\u007f\u001e\u0014\u00aa\n~\u008c\u0010\u00fb\u00b3\u00f4PLs\u0080\u00d9\u009e\u0017\u0097\u009f\u0006(\u008f\u0094M\u0004O\u0001\u0096F\u00de\u00bd#\u00d0\u0083\u00b1\u0097\u00d7\u00df\u0093\u0016!\u00d1\u008fS\u00c47\u00da\u00d1\u0096P\u009e6\u00d5\u00d4#z\u0099\u00ec\u00f0\u00e5\u00028C\u00f0nO}-\u00f7u\u0099p\u00b3S\u0019.&\u00f8P\u008f\u00b6\u00b81\u00c4\u00f8\u00a0\u009b=\u0098\u00a7mq%\u00e7!\u009e\u000f\u00d5\u0001\u00fd\u00da+\u0012\u0012\u0017\u00a0\u0082y\u00ba\u00d3Iy\u0095j\b\u0014\u0080\u001e\u0018s\u00ffK9\u00f5\u000e\f\u001f:\u00b9\u00bb\u001c3\u00f7\u00f7\u00ac\u00d0\u00c7\u00d4\u00d1\u00c6\u00eb\u007fB";
                            var24_17 = "\u0085\u00d4\u00fc*\u00a0\u00f3z*\u0087\u00d7rC\u0084\u00abx]\u00b8\u00ed\u00bc\u0088\u00d9P\u00afz(\u0016\u00acE-V\u00f3\u00b1vm\u00a0\u0013lw\u00c4\u00c1\u00e8\u00f7\u0087\u00c4OU\u00c5%\u0080\u00992H\u00f2N\u00ff\u001f\u00e8\u001f\u00c9\u0004Ls\u00e1\u00a35\u0010\u00f3c\u00e6^5\u00a5P\u00d2\u00ca\u00ac\u00db/\"8\u00fd\u001b \u00ccg\u00a7\u00eb*\u0006\u00e6\u001e\u009f\u00bd\u00d4\u00d1\u00a0\u00e6q\u00c5k\u0002YT\u000e\u0014\u00d2bP\n>\u00fc\u00ab[\u0093\u00ed(}\u007f\u0011\u0013\u0003\u00b1v\u0083\u00ae\u0099\u00bbq\u001f^h\u0097\u000b\u00e0KBf\u00c2\u0081\u00163\u0096\f\u0086\u0096xN\u0092\u00a1\u00ae\u00dd7<|\u00a8\u00bd(\u009c(\u00f4YH\u0007h\u00ef\u00f08B\u00c1\u00d7\u0002\u00dc\u00bcl\u008c\u00ff\u00caK\u00b0\u00cf\u00da\u0095\u00b6W\r\u00db\u0016\u0088/\u0003\u00d4q\u00cft\u0004@\u00a9 \u00881\u00c62X\u00ee\u008fn\u00e6\u0087P\u009b\u00b6\u00afa-\u00c8\f>-c\"\u00f2F\u0003\u00c6\u008d\u00c0!|\u009a\u00ea\u0018\u0002\u00bc^\r\u00b5\u0018X\u00f0\u008f\u009e\u00cb\u00b7\u008e'\u008d\u00db\u00aa1\r\u00f8F\u00b8\u0019\u0082\u0010\u0093\u00fdc1\u00eb\u00f4t7`\u0011\u000e\u00ae\u00b5\u0093\u008a\u00b7\u0018\u00f1$N\u00fa\u00c9\u0010\u0006\u00d3\u0083\u00bf\u00b7b\u00f7\u00c6\b\u0017\r\b\u000b\u00f6z\u00e7H} _\u00f15\u00f6GU#\u00a4-\u00d5u\u0002x\u00a5\u00afkq\u0099eE\u00c2C\u00d4\u00d8\u00ce\u0099\u00d4\u0090\u0007\u001em\u00ec0\u0089\t\u00f9\u00a7\u00b2\u00ec\u008c\u00f3\u00e5BO\u00fe\u00b0\AutoTrader\b\u00f3z\u00de;M\u00fa\u00f6\u00a4\u00f9\u00a9\u009e\u00c6\u00b6\u00b2\u00ec\u0092\u001d/x_G\u00c4s\fd]\f\u0090\u00fa\u00984\u0019\u0018\u008f\u00ba\u00b2\u0090\u00fe\u0004\u00e5\u00cb\u00f6\u00d57;\u00de6\u0018\u00bb\u00fd9\u00f0\u00ab\u00a3\u0016\u00e1]\u0018\u00c7g?xl\u0084\u00d8y\u0085So}\u00dfr\u000b\u001cw\u009d\r\u00d5\u00d7\u009d.\u00e3(\u00ceb\u00f6\u00bc\u0012\u0093\u00f0\u0097\u008d\u00df\u001f-`gQ\u0098e\u009a\u00ad\u00ee\u00c1K\u00da\u00eb\u00c6\u00cd\u00f6|\u00a8\u00ebr.:\u00c7\u0007\u00a1\u00cb;\u00f32\u0018\u0011\u00b2\u00dbq0\u00eak&\u00c6u;9Q\u00fdc\u00eb\u00ab\u0081\u0095\u00e1D\u009f\u00f9\u00a7 \u00af\u0085^\u0019\u00eb\u001b\u00e0\u0001\r\u00b7\u00f7\u00ab\u009eU{ZKExJ\u00ab\u008ax\b\u00ba\u000e\u00a3o\u001a\b>g\u0010\u00d2\u00bf\u00a4\u00bf\u00f5\u001bV\u00ee3b\u0002\u0014gt<\u00c1(Jd\u001a\u00fd\u00af\u00fd\u001c\u0018\u001d\u009b5\u001b\u0017\u001fp[\".\u00c4\"\u00ae\u0083'\u0089\\La8\u00ef\u0086!\u00b7\u00dc\u00f4\u0004\u00e9\rnq\u008c\u0010\u009d\u00884\u0084'l\u0082\u00a2Rvep\u00fe\\:x(P\u00f9Z\u00bc#\u00c7\u001a,\u0081\u009f\u00d9\u00fa;:\u000e!*\u00cb\u00ce0e\u00b7=\u0007\u00dc\u00dc\u0017\u00a3<`X\u00fd\u00ce%\u0092\u007f\u00996\n\u00e2(V\u00ac\u00dd\u00b1\u00a6`tv1\u00fc^\u00c3\u009b]\u0019\u00a8X\u00d1\u00fb\u00e5\u0081\u00b8\u000ecdo\u0099J\u00f3\u00d1\u00b0\u0083Q\u0011V\u0007\u0005\u00a5\u00c5\u0096  T\u00ac\u0096\u00eaE\u008bj>\u00c1\u00d3\u007f\u001e\u0014\u00aa\n~\u008c\u0010\u00fb\u00b3\u00f4PLs\u0080\u00d9\u009e\u0017\u0097\u009f\u0006(\u008f\u0094M\u0004O\u0001\u0096F\u00de\u00bd#\u00d0\u0083\u00b1\u0097\u00d7\u00df\u0093\u0016!\u00d1\u008fS\u00c47\u00da\u00d1\u0096P\u009e6\u00d5\u00d4#z\u0099\u00ec\u00f0\u00e5\u00028C\u00f0nO}-\u00f7u\u0099p\u00b3S\u0019.&\u00f8P\u008f\u00b6\u00b81\u00c4\u00f8\u00a0\u009b=\u0098\u00a7mq%\u00e7!\u009e\u000f\u00d5\u0001\u00fd\u00da+\u0012\u0012\u0017\u00a0\u0082y\u00ba\u00d3Iy\u0095j\b\u0014\u0080\u001e\u0018s\u00ffK9\u00f5\u000e\f\u001f:\u00b9\u00bb\u001c3\u00f7\u00f7\u00ac\u00d0\u00c7\u00d4\u00d1\u00c6\u00eb\u007fB".length();
                            var21_18 = 24;
                            var20_19 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var20_19;
                                RenderUtil08 = var22_16.substring(ReflectionUtil157, ReflectionUtil157 + var21_18);
                                ItemUtil10 = -1;
                                break block20;
                                break;
                            }
lbl43:
                            // 1 sources

                            while (true) {
                                var25_14[var23_15++] = Trajectories.b(var26_20).intern();
                                if ((var20_19 += var21_18) < var24_17) {
                                    var21_18 = var22_16.charAt(var20_19);
                                    ** continue;
                                }
                                var22_16 = "\u00cb\u001ey\u0003\u009dj\u001e\u00e16\"O|\u00bcm&h\u00e3\u001ftY\u00f3\u00ec\u00ff\u001e\u009aRZ\u00cc\u0019\u0007\u00b7\u000b(N\u00ed\u00ec\u00f6Ays\u001a\u007f\u0083X\u00f3\u00c9\u0003f\u00f308H@\u0088\u00a3~\u00e6\u00f3\u00bc\u009d/\u00b8\u000e\u00dcF\u00d6v_\u00a2}613";
                                var24_17 = "\u00cb\u001ey\u0003\u009dj\u001e\u00e16\"O|\u00bcm&h\u00e3\u001ftY\u00f3\u00ec\u00ff\u001e\u009aRZ\u00cc\u0019\u0007\u00b7\u000b(N\u00ed\u00ec\u00f6Ays\u001a\u007f\u0083X\u00f3\u00c9\u0003f\u00f308H@\u0088\u00a3~\u00e6\u00f3\u00bc\u009d/\u00b8\u000e\u00dcF\u00d6v_\u00a2}613".length();
                                var21_18 = 32;
                                var20_19 = -1;
lbl52:
                                // WatermarkWidget sources

                                while (true) {
                                    v10 = ++var20_19;
                                    RenderUtil08 = var22_16.substring(v10, v10 + var21_18);
                                    ItemUtil10 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl57:
                            // 1 sources

                            while (true) {
                                var25_14[var23_15++] = Trajectories.b(var26_20).intern();
                                if ((var20_19 += var21_18) < var24_17) {
                                    var21_18 = var22_16.charAt(var20_19);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_20 = var18_12.doFinal(RenderUtil08.getBytes("ISO-8859-1"));
                        switch (ItemUtil10) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl69:
                            // 1 sources

                            ** continue;
                        }
                    }
                    Trajectories.c = var25_14;
                    Trajectories.d = new String[28];
                    Trajectories.i = new HashMap<K, V>(13);
                    var7_21 = Cipher.getInstance("DES/CBC/NoPadding");
                    v11 = SecretKeyFactory.getInstance("DES");
                    v12 = new byte[8];
                    v13 = v12;
                    v12[0] = (byte)(var27 >>> 56);
                    for (var8_22 = 1; var8_22 < 8; ++var8_22) {
                        v13 = v13;
                        v13[var8_22] = (byte)(var27 << var8_22 * 8 >>> 56);
                    }
                    var7_21.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                    var13_23 = new long[10];
                    var10_24 = 0;
                    var11_25 = "g\u00a8\u00bc\u0090\\\u001fc\u00c7\u00d9\u00ca\u00d4\u00f9\u00012\u00d9\u00beh\u0017\u00b6\u000f%5\u00bd\u00c3\u00ed\u00ee\u0019\u00ee\u00c9\u00ec\u0013\u00ea\u00990\u00d5\u00a4\u00d2\u008fG:\u00e0\u00c0\u00dc\u00d3QA\u00d9\u0095e\u00be\u00a9\u00be^\u00fd\u00c4\u0014\u000b\u00c7\u00c4\t\u00fa\u0007\u00c9t";
                    var12_26 = "g\u00a8\u00bc\u0090\\\u001fc\u00c7\u00d9\u00ca\u00d4\u00f9\u00012\u00d9\u00beh\u0017\u00b6\u000f%5\u00bd\u00c3\u00ed\u00ee\u0019\u00ee\u00c9\u00ec\u0013\u00ea\u00990\u00d5\u00a4\u00d2\u008fG:\u00e0\u00c0\u00dc\u00d3QA\u00d9\u0095e\u00be\u00a9\u00be^\u00fd\u00c4\u0014\u000b\u00c7\u00c4\t\u00fa\u0007\u00c9t".length();
                    var9_27 = 0;
                    while (true) {
                        var14_28 = var11_25.substring(var9_27, var9_27 += 8).getBytes("ISO-8859-1");
                        v14 = var13_23;
                        v15 = var10_24++;
                        v16 = ((long)var14_28[0] & 255L) << 56 | ((long)var14_28[1] & 255L) << 48 | ((long)var14_28[WatermarkWidget] & 255L) << 40 | ((long)var14_28[3] & 255L) << 32 | ((long)var14_28[4] & 255L) << 24 | ((long)var14_28[5] & 255L) << 16 | ((long)var14_28[6] & 255L) << 8 | (long)var14_28[7] & 255L;
                        v17 = -1;
                        break block22;
                        break;
                    }
lbl96:
                    // 1 sources

                    while (true) {
                        v14[v15] = v18;
                        if (var9_27 < var12_26) ** continue;
                        var11_25 = "\u00e1\u0014\u0012\t\u00faI\u00fbR`\u00b5\u00a1Wo\u0003\r\u00d4";
                        var12_26 = "\u00e1\u0014\u0012\t\u00faI\u00fbR`\u00b5\u00a1Wo\u0003\r\u00d4".length();
                        var9_27 = 0;
                        while (true) {
                            var14_28 = var11_25.substring(var9_27, var9_27 += 8).getBytes("ISO-8859-1");
                            v14 = var13_23;
                            v15 = var10_24++;
                            v16 = ((long)var14_28[0] & 255L) << 56 | ((long)var14_28[1] & 255L) << 48 | ((long)var14_28[WatermarkWidget] & 255L) << 40 | ((long)var14_28[3] & 255L) << 32 | ((long)var14_28[4] & 255L) << 24 | ((long)var14_28[5] & 255L) << 16 | ((long)var14_28[6] & 255L) << 8 | (long)var14_28[7] & 255L;
                            v17 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl109:
                    // 1 sources

                    while (true) {
                        v14[v15] = v18;
                        if (var9_27 < var12_26) ** continue;
                        break block23;
                        break;
                    }
                }
                var15_29 = v16;
                var17_30 = var7_21.doFinal(new byte[]{(byte)(var15_29 >>> 56), (byte)(var15_29 >>> 48), (byte)(var15_29 >>> 40), (byte)(var15_29 >>> 32), (byte)(var15_29 >>> 24), (byte)(var15_29 >>> 16), (byte)(var15_29 >>> 8), (byte)var15_29});
                v18 = ((long)var17_30[0] & 255L) << 56 | ((long)var17_30[1] & 255L) << 48 | ((long)var17_30[WatermarkWidget] & 255L) << 40 | ((long)var17_30[3] & 255L) << 32 | ((long)var17_30[4] & 255L) << 24 | ((long)var17_30[5] & 255L) << 16 | ((long)var17_30[6] & 255L) << 8 | (long)var17_30[7] & 255L;
                switch (v17) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl122:
                    // 1 sources

                    ** continue;
                }
            }
            Trajectories.f = var13_23;
            Trajectories.g = new Integer[10];
            var2_31 = Cipher.getInstance("DES/CBC/NoPadding");
            v19 = SecretKeyFactory.getInstance("DES");
            v20 = new byte[8];
            v21 = v20;
            v20[0] = (byte)(var27 >>> 56);
            for (var3_32 = 1; var3_32 < 8; ++var3_32) {
                v21 = v21;
                v21[var3_32] = (byte)(var27 << var3_32 * 8 >>> 56);
            }
            break block24;
lbl136:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_31.init(WatermarkWidget, (Key)v19.generateSecret(new DESKeySpec(v21)), new IvParameterSpec(new byte[8]));
        var4_34 = 24142909855784309L;
        var6_35 = var2_31.doFinal(new byte[]{(byte)(var4_34 >>> 56), (byte)(var4_34 >>> 48), (byte)(var4_34 >>> 40), (byte)(var4_34 >>> 32), (byte)(var4_34 >>> 24), (byte)(var4_34 >>> 16), (byte)(var4_34 >>> 8), (byte)var4_34});
        ** while (true)
        var0_33 = ((long)var6_35[0] & 255L) << 56 | ((long)var6_35[1] & 255L) << 48 | ((long)var6_35[WatermarkWidget] & 255L) << 40 | ((long)var6_35[3] & 255L) << 32 | ((long)var6_35[4] & 255L) << 24 | ((long)var6_35[5] & 255L) << 16 | ((long)var6_35[6] & 255L) << 8 | (long)var6_35[7] & 255L;
        var49_36 = new KProperty[WatermarkWidget];
        2207780990949097388L ^ var27;
        2593425687248627615L ^ var27;
        var49_36[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Trajectories.class, "previewBind", "getPreviewBind()Lsu/catlean/Bind;", 0));
        8602933484309489265L ^ var27;
        6915888147961037748L ^ var27;
        var49_36[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Trajectories.class, "handOffset", "getHandOffset()Z", 0));
        Trajectories.t = var49_36;
        Trajectories.B = new Trajectories(var37_8);
        7097702907385224629L ^ var27;
        8549417717092483573L ^ var27;
        5877600908013670761L ^ var27;
        var42_37 = null;
        var43_38 = 12;
        var44_39 = null;
        var45_40 = null;
        var46_41 = new Bind(0, var32_4, (char)var33_5, false, (char)var34_6, false, 7, null);
        var47_42 = "preview";
        var48_43 = Trajectories.B;
        Trajectories.J = SettingFactory.b(var29Fixall, var48_43, var47_42, (char)var30_2, var46_41, var45_40, var44_39, var43_38, var42_37, (short)var31_3);
        3148216432068111618L ^ var27;
        2959451435032641565L ^ var27;
        Trajectories.A = SettingFactory.R(Trajectories.B, "hand-offset", false, null, null, 12, var35_7, null);
        Trajectories.z = new ClickGuiState(Easing.OUT_QUINT, var0_33, (short)var39_9, (short)var40_10, var41_11);
        v22 = Vec3d.ZERO;
        7363058441653973845L ^ var27;
        Intrinsics.checkNotNullExpressionValue(v22, "ZERO");
        Trajectories.X = v22;
    }

    private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException noWhenBranchMatchedException) {
        return noWhenBranchMatchedException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2641;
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
                throw new RuntimeException("su/catlean/Trajectories", exception);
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
            Trajectories.d[n11] = Trajectories.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Trajectories.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Trajectories" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x55E1;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Trajectories", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Trajectories.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Trajectories.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Trajectories" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Trajectories.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Trajectories.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

