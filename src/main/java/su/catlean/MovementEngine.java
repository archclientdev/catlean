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
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.RenderUtil01;
import su.catlean.api.event.GofraState;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.StopUsingItemEvent;
import su.catlean.EntityUtil03;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.Avoid;
import su.catlean.Blink;
import su.catlean.AntiWeb;
import su.catlean.mixins.accessors.KeyMappingAccessor;
import su.catlean.mixins.accessors.LocalPlayerAccessor;
import su.catlean.InteractUtil;
import su.catlean.Phase;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.SpeedMine;

public final class MovementEngine {
    @NotNull
    public static final MovementEngine v;
    private static int h;
    private static float l;
    private static float X;
    private static boolean K;
    private static boolean y;
    private static long t;
    private static long W;
    private static long A;
    private static double Q;
    private static boolean b;
    private static int m;
    private static final long a;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long[] j;
    private static final Long[] k;
    private static final Map n;

    private MovementEngine() {
    }

    public final int e() {
        return h;
    }

    public final void Z(int n10) {
        h = n10;
    }

    public final float h() {
        return l;
    }

    public final void l(float f10) {
        l = f10;
    }

    public final float b() {
        return X;
    }

    public final void W(float f10) {
        X = f10;
    }

    public final boolean P() {
        return K;
    }

    public final void o(boolean bl2) {
        K = bl2;
    }

    public final boolean Z() {
        return y;
    }

    public final void W(boolean bl2) {
        y = bl2;
    }

    public final long L() {
        return t;
    }

    public final void T(long l10) {
        t = l10;
    }

    public final long f() {
        return W;
    }

    public final void F(long l10) {
        W = l10;
    }

    public final long J() {
        return A;
    }

    public final void w(long l10) {
        A = l10;
    }

    public final double s() {
        return Q;
    }

    public final void n(double d10) {
        Q = d10;
    }

    public final boolean u() {
        return b;
    }

    public final void u(boolean bl2) {
        b = bl2;
    }

    public final float V(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x234CC58AB208L;
        ClientPlayerEntity clientPlayerEntity = Mc.f(l11);
        Intrinsics.checkNotNull(clientPlayerEntity, (String)((Object)MovementEngine.a("t", (int)28462, (long)(0x4E73E109409654DDL ^ l10))));
        return ((LocalPlayerAccessor)clientPlayerEntity).getLastYaw();
    }

    public final float C(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0xB6605AD6E15L;
        ClientPlayerEntity clientPlayerEntity = Mc.f(l11);
        Intrinsics.checkNotNull(clientPlayerEntity, (String)((Object)MovementEngine.a("t", (int)12198, (long)(0x5D03116BF058C85FL ^ l10))));
        return ((LocalPlayerAccessor)clientPlayerEntity).getLastPitch();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @NotNull
    public final Vec3d a(long l10) {
        Vec3d vec3d;
        long l11;
        long l12;
        block9: {
            Blink kp2;
            CallSite callSite;
            block8: {
                long l13 = l10 = a ^ l10;
                l12 = l13 ^ 0x5AC6CA7F8F02L;
                long l14 = l13 ^ 0x320AF81CF1DFL;
                l11 = l13 ^ 0x316D6D98E745L;
                callSite = ReflectionInterop.a("A", (long)-8322137538674856497L, (long)l10);
                try {
                    try {
                        kp2 = Blink.B;
                        if (callSite == false) break block8;
                        if (!kp2.Z(l14)) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    kp2 = Blink.B;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                try {
                    vec3d = kp2.p();
                    if (callSite == false) return vec3d;
                    if (vec3d == null) break block9;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Vec3d vec3d2 = Blink.B.p();
                vec3d = vec3d2;
                Intrinsics.checkNotNull(vec3d2);
                return vec3d;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        vec3d = EntityUtil03.R(l11, (Entity)Mc.f(l12));
        return vec3d;
    }

    @Flow
    private final void Y(SendPacket sendPacket) {
        block38: {
            boolean bl2;
            block37: {
                int n10;
                long l10;
                block35: {
                    block36: {
                        block33: {
                            block34: {
                                block28: {
                                    ClientCommandC2SPacket clientCommandC2SPacket;
                                    block32: {
                                        block29: {
                                            ClientCommandC2SPacket.Mode mode;
                                            ClientCommandC2SPacket.Mode mode2;
                                            block30: {
                                                block31: {
                                                    long l11 = a ^ 0x1932B9EB14EL;
                                                    l10 = l11 ^ 0x5BA5C966DC86L;
                                                    n10 = 37;
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    bl2 = sendPacket.getPacket() instanceof ClientCommandC2SPacket;
                                                                    if (n10 == 0) break block28;
                                                                    if (!bl2) break block29;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                mode2 = ((ClientCommandC2SPacket)sendPacket.getPacket()).getMode();
                                                                mode = ClientCommandC2SPacket.Mode.START_SPRINTING;
                                                                if (n10 == 0) break block30;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (mode2 != mode) break block31;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        K = true;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    clientCommandC2SPacket = (ClientCommandC2SPacket)sendPacket.getPacket();
                                                    if (n10 == 0) break block32;
                                                    mode2 = clientCommandC2SPacket.getMode();
                                                    mode = ClientCommandC2SPacket.Mode.STOP_SPRINTING;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                if (mode2 == mode) {
                                                    K = false;
                                                }
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        clientCommandC2SPacket = sendPacket.getPacket();
                                    }
                                    bl2 = clientCommandC2SPacket instanceof ClickSlotC2SPacket;
                                }
                                try {
                                    try {
                                        if (n10 == 0) break block33;
                                        if (!bl2) break block34;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    y = true;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            bl2 = sendPacket.getPacket() instanceof CloseHandledScreenC2SPacket;
                        }
                        try {
                            try {
                                if (n10 == 0) break block35;
                                if (!bl2) break block36;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            y = false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = sendPacket.getPacket() instanceof PlayerInteractItemC2SPacket;
                }
                try {
                    try {
                        if (n10 == 0) break block37;
                        if (!bl2) break block38;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = Intrinsics.areEqual(Mc.f(l10).getActiveItem().getItem(), Items.CHORUS_FRUIT);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2) {
                    A = Mc.Z();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void R(StopUsingItemEvent stopUsingItemEvent) {
        long l10 = a ^ 0x73123A66F04BL;
        long l11 = l10 ^ 0x2924D89E9D83L;
        try {
            if (Intrinsics.areEqual(Mc.f(l11).getActiveItem().getItem(), Items.CHORUS_FRUIT)) {
                A = Mc.Z();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void p(ReceivePacket receivePacket) {
        block33: {
            int n10;
            block32: {
                int n11;
                block30: {
                    block31: {
                        long l10;
                        long l11;
                        block28: {
                            block29: {
                                long l12 = l11 = a ^ 0x5DD38BB486F3L;
                                l10 = l12 ^ 0x7E5694CEB3BL;
                                long l13 = l12 ^ 0x6C4ECEAB837CL;
                                n11 = 37;
                                try {
                                    try {
                                        try {
                                            try {
                                                n10 = receivePacket.getPacket() instanceof PlayerPositionLookS2CPacket;
                                                if (n11 == 0) break block28;
                                                if (n10 != 0) {
                                                }
                                                break block29;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            double d10 = ((PlayerPositionLookS2CPacket)receivePacket.getPacket()).change().position().distanceTo(EntityUtil03.R(l13, (Entity)Mc.f(l10))) - 3.0;
                                            n10 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                                            if (n11 == 0) break block28;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (n10 <= 0) break block29;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    W = Mc.Z();
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            n10 = receivePacket.getPacket() instanceof PlayerPositionLookS2CPacket;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (n11 == 0) break block30;
                                                if (n10 == 0) break block31;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            long cfr_ignored_2 = 0x5F85981525304810L ^ l11;
                                            long l14 = Mc.Z() - A - 10000L;
                                            n10 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                                            if (n11 == 0) break block30;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        if (n10 <= 0) break block31;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n10 = Mc.f((long)l10).age;
                                    if (n11 == 0) break block30;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                long cfr_ignored_3 = 0x723A364865120BE3L ^ l11;
                                if (n10 <= 20) break block31;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            t = Mc.Z();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = receivePacket.getPacket() instanceof PlaySoundS2CPacket;
                }
                try {
                    try {
                        if (n11 == 0) break block32;
                        if (n10 == 0) break block33;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n10 = Intrinsics.areEqual(((PlaySoundS2CPacket)receivePacket.getPacket()).getSound().value(), SoundEvents.ENTITY_ENDER_PEARL_THROW) ? 1 : 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (n10 != 0) {
                    A = Mc.Z();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void s(TickEvent var1Fixall) {
        block34: {
            block33: {
                block30: {
                    block32: {
                        block31: {
                            EnumHolder135 = var2_2 = MovementEngine.a ^ 51061397232544L;
                            var4_3 = EnumHolder135 ^ 8294712253486L;
                            var6_4 = EnumHolder135 ^ 127845247088232L;
                            Proxy = EnumHolder135 ^ 95471761917627L;
                            var8_5 = (int)(Proxy >>> 48);
                            var9_6 = (int)(Proxy << 16 >>> 48);
                            var10_7 = (int)(Proxy << 32 >>> 32);
                            var11_8 = EnumHolder135 ^ 31381059700917L;
                            var13_9 = 0;
                            try {
                                if (Mc.H((short)((short)var8_5), (short)((short)var9_6), (int)var10_7).player == null) {
                                    return;
                                }
                            }
                            catch (NumberFormatException ShaderManager) {
                                throw new NumberFormatException();
                            }
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        Internal36 = GofraState.INSTANCE;
                                                        ReflectionUtil156 = Avoid.C.Z(var11_8);
                                                        if (var13_9 != 0) break block30;
                                                        if (ReflectionUtil156) break block31;
                                                    }
                                                    catch (NumberFormatException EnumHolder136) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ReflectionUtil156 = AntiWeb.R.Z(var11_8);
                                                    if (var13_9 != 0) break block30;
                                                }
                                                catch (NumberFormatException EnumHolder137) {
                                                    throw new NumberFormatException();
                                                }
                                                if (ReflectionUtil156) break block31;
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                            ReflectionUtil156 = Phase.A.Z(var11_8);
                                            if (var13_9 != 0) break block30;
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                        if (ReflectionUtil156) break block31;
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new NumberFormatException();
                                    }
                                    ReflectionUtil156 = SpeedMine.m.H(var4_3);
                                    if (var13_9 != 0) break block30;
                                }
                                catch (NumberFormatException v10) {
                                    throw new NumberFormatException();
                                }
                                if (!ReflectionUtil156) break block32;
                            }
                            catch (NumberFormatException v11) {
                                throw new NumberFormatException();
                            }
                        }
                        ReflectionUtil156 = true;
                        break block30;
                    }
                    ReflectionUtil156 = false;
                }
                Internal36.setModifyCollisions(ReflectionUtil156);
                var14_10 = Mc.f(var6_4).getX() - Mc.f((long)var6_4).lastX;
                var16_11 = Mc.f(var6_4).getY() - Mc.f((long)var6_4).lastY;
                var18_12 = Mc.f(var6_4).getZ() - Mc.f((long)var6_4).lastZ;
                try {
                    try {
                        try {
                            MovementEngine.l = (float)Math.hypot(var14_10, var18_12);
                            MovementEngine.X = (float)Math.sqrt(var14_10 * var14_10 + var16_11 * var16_11 + var18_12 * var18_12);
                            v12 = Mc.f(var6_4).isGliding();
                            if (var13_9 != 0) break block33;
                            if (v12) {
                            }
                            ** GOTO lbl120
                        }
                        catch (NumberFormatException v13) {
                            throw new NumberFormatException();
                        }
                        v12 = Intrinsics.areEqual(Mc.f(var6_4).getEquippedStack(EquipmentSlot.CHEST).getItem(), Items.ELYTRA);
                        if (var13_9 != 0) break block33;
                    }
                    catch (NumberFormatException v14) {
                        throw new NumberFormatException();
                    }
                    if (v12) {
                    }
                    ** GOTO lbl120
                }
                catch (NumberFormatException v15) {
                    throw new NumberFormatException();
                }
                var20_13 = MovementEngine.h;
                try {
                    MovementEngine.h = var20_13 + 1;
                    if (var13_9 == 0) break block34;
lbl120:
                    // 3 sources

                    v12 = false;
                }
                catch (NumberFormatException v16) {
                    throw new NumberFormatException();
                }
            }
            MovementEngine.h = (int)v12;
        }
        try {
            if (Mc.H((short)((short)var8_5), (short)((short)var9_6), (int)var10_7).currentScreen == null) {
                MovementEngine.y = false;
            }
        }
        catch (NumberFormatException v17) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void T(MoveEvent var1Fixall) {
        block22: {
            block23: {
                block20: {
                    block21: {
                        block19: {
                            block18: {
                                var2_2 = MovementEngine.a ^ 81803778206517L;
                                var4_3 = var2_2 ^ 17938197006077L;
                                var6_4 = 37;
                                try {
                                    try {
                                        EnumHolder135 = Mc.f(var4_3).isOnGround();
                                        if (var6_4 == 0) break block18;
                                        if (EnumHolder135 == 0) {
                                        }
                                        ** GOTO lbl60
                                    }
                                    catch (NumberFormatException Proxy) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder135 = Mc.f(var4_3).isInFluid();
                                }
                                catch (NumberFormatException ShaderManager) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (var6_4 == 0) break block19;
                                    if (EnumHolder135 == 0) {
                                    }
                                    ** GOTO lbl60
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                                cfr_temp_0 = var1Fixall.getY() - 0.0;
                                EnumHolder135 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                            }
                            catch (NumberFormatException ReflectionUtil156) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    if (var6_4 == 0) break block20;
                                    if (EnumHolder135 >= 0) break block21;
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw new NumberFormatException();
                                }
                                MovementEngine.Q -= var1Fixall.getY();
                                if (var6_4 != 0) break block21;
                            }
                            catch (NumberFormatException EnumHolder137) {
                                throw new NumberFormatException();
                            }
lbl60:
                            // 3 sources

                            MovementEngine.Q = 0.0;
                        }
                        catch (NumberFormatException ReflectionUtil157) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder135 = (cfr_tempFixall = MovementEngine.Q - 0.0) == 0.0 ? 0 : (cfr_tempFixall > 0.0 ? 1 : -1);
                }
                try {
                    if (var6_4 == 0) break block22;
                    if (EnumHolder135 <= 0) break block23;
                }
                catch (NumberFormatException RenderUtil08) {
                    throw new NumberFormatException();
                }
                EnumHolder135 = 1;
                break block22;
            }
            EnumHolder135 = 0;
        }
        MovementEngine.b = EnumHolder135;
    }

    public final long l() {
        return System.currentTimeMillis() - t;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    public final boolean Y(int n10, short s10, short s11) {
        boolean bl2;
        block17: {
            block18: {
                CallSite callSite;
                long l10;
                block15: {
                    block16: {
                        MinecraftClient minecraftClient;
                        block14: {
                            long l11;
                            long l12 = l11 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ a;
                            l10 = l12 ^ 0x493516A25EC8L;
                            long l13 = l12 ^ 0x6BA79C5F2E1BL;
                            int n11 = (int)(l13 >>> 48);
                            int n12 = (int)(l13 << 16 >>> 48);
                            int n13 = (int)(l13 << 32 >>> 32);
                            callSite = ReflectionInterop.a("A", (long)6749152837868646029L, (long)l11);
                            try {
                                try {
                                    minecraftClient = Mc.H((short)n11, (short)n12, n13);
                                    if (callSite != false) break block14;
                                    if (minecraftClient.player == null) return false;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                minecraftClient = Mc.H((short)n11, (short)n12, n13);
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (minecraftClient.world == null) return false;
                                float f10 = Mc.f((long)l10).input.getMovementInput().y - 0.0f;
                                bl2 = f10 == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
                                if (callSite != false) break block15;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (bl2) break block16;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = true;
                        break block15;
                    }
                    bl2 = false;
                }
                try {
                    try {
                        if (s11 < 0) return bl2;
                        if (!bl2) return true;
                        float f11 = Mc.f((long)l10).input.getMovementInput().x - 0.0f;
                        bl2 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                        if (callSite != false) break block17;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    if (bl2) break block18;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block17;
            }
            bl2 = false;
        }
        try {
            if (s11 <= 0) return bl2;
            if (bl2) return false;
            return true;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @NotNull
    public final double[] U(float d10, boolean moveFix, float forward, long a10, float sideways, float yaw) {
        float f10;
        float f11;
        float f12;
        block49: {
            float f13;
            block57: {
                block58: {
                    CallSite callSite;
                    block52: {
                        float f14;
                        float f15;
                        block55: {
                            float f16;
                            block53: {
                                block54: {
                                    block56: {
                                        float f17;
                                        block50: {
                                            block51: {
                                                block47: {
                                                    block48: {
                                                        block40: {
                                                            float f18;
                                                            block46: {
                                                                boolean bl2;
                                                                block44: {
                                                                    int n10;
                                                                    int n11;
                                                                    int n12;
                                                                    block45: {
                                                                        float f19;
                                                                        block43: {
                                                                            boolean bl3;
                                                                            block41: {
                                                                                block42: {
                                                                                    block39: {
                                                                                        long l10 = (a10 = a ^ a10) ^ 0x15FC75AAAFFFL;
                                                                                        n12 = (int)(l10 >>> 48);
                                                                                        n11 = (int)(l10 << 16 >>> 48);
                                                                                        n10 = (int)(l10 << 32 >>> 32);
                                                                                        f12 = forward;
                                                                                        f11 = sideways;
                                                                                        callSite = ReflectionInterop.a("A", (long)-2544611131113128479L, (long)a10);
                                                                                        try {
                                                                                            try {
                                                                                                bl3 = moveFix;
                                                                                                if (callSite == false) break block39;
                                                                                                if (!bl3) break block40;
                                                                                            }
                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            bl3 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.forwardKey.isPressed();
                                                                                        }
                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            if (a10 <= 0L || callSite == false) break block41;
                                                                                            if (!bl3) break block42;
                                                                                        }
                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        f19 = 1.0f;
                                                                                        break block43;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                bl3 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.backKey.isPressed();
                                                                            }
                                                                            try {
                                                                                f19 = bl3 ? -1.0f : 0.0f;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        f12 = f19;
                                                                        try {
                                                                            try {
                                                                                bl2 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.leftKey.isPressed();
                                                                                if (a10 <= 0L || callSite == false) break block44;
                                                                                if (!bl2) break block45;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            f18 = 1.0f;
                                                                            break block46;
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    bl2 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.rightKey.isPressed();
                                                                }
                                                                try {
                                                                    f18 = bl2 ? -1.0f : 0.0f;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            f11 = f18;
                                                        }
                                                        f10 = yaw;
                                                        try {
                                                            float f20 = f12 - 0.0f;
                                                            f17 = f20 == 0.0f ? 0 : (f20 < 0.0f ? -1 : 1);
                                                            if (callSite == false) break block47;
                                                            if (f17 != false) break block48;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        f17 = 1.0f;
                                                        break block47;
                                                    }
                                                    f17 = 0.0f;
                                                }
                                                try {
                                                    try {
                                                        if (a10 >= 0L) {
                                                            if (f17 != false) break block49;
                                                            float f21 = f11 - 0.0f;
                                                            f17 = f21 == 0.0f ? 0 : (f21 < 0.0f ? -1 : 1);
                                                        }
                                                        if (callSite == false) break block50;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (f17 != false) break block51;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                f17 = 1.0f;
                                                break block50;
                                            }
                                            f17 = 0.0f;
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (f17 != false) break block52;
                                                            f15 = f10;
                                                            float f22 = f11 - 0.0f;
                                                            f16 = f22 == 0.0f ? 0 : (f22 > 0.0f ? 1 : -1);
                                                            if (callSite == false) break block53;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (f16 <= 0) break block54;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    f14 = f12;
                                                    if (callSite == false) break block55;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                if (!(f14 > 0.0f)) break block56;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            f14 = -45.0f;
                                            break block55;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    f14 = 45.0f;
                                    break block55;
                                }
                                try {
                                    f14 = f12;
                                    if (callSite == false) break block55;
                                    float f23 = f14 - 0.0f;
                                    f16 = f23 == 0.0f ? 0 : (f23 > 0.0f ? 1 : -1);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            f14 = f16 > 0 ? 45.0f : -45.0f;
                        }
                        f10 = f15 + f14;
                        f11 = 0.0f;
                    }
                    try {
                        try {
                            f13 = f12;
                            if (callSite == false) break block57;
                            if (!(f13 > 0.0f)) break block58;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        f13 = 1.0f;
                        break block57;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                f13 = -1.0f;
            }
            f12 = f13;
        }
        double d11 = Math.sin(Math.toRadians(f10 + 90.0f));
        double d12 = Math.cos(Math.toRadians(f10 + 90.0f));
        double d13 = (double)(f12 * d10) * d12 + (double)(f11 * d10) * d11;
        double d14 = (double)(f12 * d10) * d11 - (double)(f11 * d10) * d12;
        double[] dArray = new double[]{d13, d14};
        return dArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static double[] H(MovementEngine var0, float var1Fixall, boolean var2_2, float var3_3, float var4_4, float var5_5, int var6_6, long var7_7, Object var9_8) {
        block12: {
            block13: {
                block10: {
                    block11: {
                        block8: {
                            block9: {
                                EnumHolder135 = var7_7 = MovementEngine.a ^ var7_7;
                                var10_9 = EnumHolder135 ^ 54855539921518L;
                                var12_10 = EnumHolder135 ^ 49911476331136L;
                                var14_11 = ReflectionInterop.a("A", (long)-7931473213600534365L, (long)var7_7);
                                try {
                                    Proxy = var6_6 & WatermarkWidget;
                                    if (var14_11 == false) break block8;
                                    if (Proxy == 0) break block9;
                                }
                                catch (NumberFormatException ShaderManager) {
                                    throw new NumberFormatException();
                                }
                                var2_2 = false;
                            }
                            Proxy = var6_6 & 4;
                        }
                        try {
                            Internal36 = var14_11;
                            if (var7_7 > 0L) {
                                if (Internal36 == false) break block10;
                                if (Proxy == 0) break block11;
                            }
                            ** GOTO lbl36
                        }
                        catch (NumberFormatException ReflectionUtil156) {
                            throw new NumberFormatException();
                        }
                        var3_3 = Mc.f((long)var10_9).input.getMovementInput().y;
                    }
                    Proxy = var6_6 & MovementEngine.b("j", (int)23910, (long)(3699029279053521846L ^ var7_7));
                }
                try {
                    Internal36 = var14_11;
lbl36:
                    // WatermarkWidget sources

                    if (Internal36 == false) break block12;
                    if (Proxy == 0) break block13;
                }
                catch (NumberFormatException EnumHolder136) {
                    throw new NumberFormatException();
                }
                var4_4 = Mc.f((long)var10_9).input.getMovementInput().x;
            }
            Proxy = var6_6 & MovementEngine.b("j", (int)10700, (long)(1389515939501430557L ^ var7_7));
        }
        if (Proxy != 0) {
            var5_5 = Mc.f(var10_9).getYaw();
        }
        return var0.U(var1Fixall, var2_2, var3_3, var12_10, var4_4, var5_5);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final void m(long a, @NotNull MoveEvent event, double d) {
        block47: {
            block60: {
                block50: {
                    block59: {
                        block56: {
                            block54: {
                                block55: {
                                    block57: {
                                        block58: {
                                            block51: {
                                                block52: {
                                                    block53: {
                                                        block48: {
                                                            block49: {
                                                                block43: {
                                                                    block44: {
                                                                        block41: {
                                                                            block42: {
                                                                                EnumHolder135 = (a = MovementEngine.a ^ a) ^ 123676513754464L;
                                                                                var6_4 = (int)(EnumHolder135 >>> 48);
                                                                                var7_5 = (int)(EnumHolder135 << 16 >>> 48);
                                                                                var8_6 = (int)(EnumHolder135 << 32 >>> 32);
                                                                                Intrinsics.checkNotNullParameter(event, (String)MovementEngine.a("t", (int)16473, (long)(6955442240071787520L ^ a)));
                                                                                Proxy = ReflectionInterop.a("A", (long)3373993693794967030L, (long)a);
                                                                                ShaderManager = Mc.H((short)((short)var6_4), (short)((short)var7_5), (int)var8_6).player;
                                                                                Intrinsics.checkNotNull(ShaderManager);
                                                                                var10_7 = ShaderManager.input.getMovementInput().y;
                                                                                var9_8 = Proxy;
                                                                                Internal36 = Mc.H((short)((short)var6_4), (short)((short)var7_5), (int)var8_6).player;
                                                                                Intrinsics.checkNotNull(Internal36);
                                                                                var12_9 = Internal36.input.getMovementInput().x;
                                                                                ReflectionUtil156 = Mc.H((short)((short)var6_4), (short)((short)var7_5), (int)var8_6).player;
                                                                                Intrinsics.checkNotNull(ReflectionUtil156);
                                                                                var14_10 = ReflectionUtil156.getYaw();
                                                                                try {
                                                                                    cfr_temp_0 = var10_7 - 0.0;
                                                                                    EnumHolder136 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                    if (var9_8 != false) break block41;
                                                                                    if (EnumHolder136 != false) break block42;
                                                                                }
                                                                                catch (NumberFormatException EnumHolder137) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                EnumHolder136 = (double)true;
                                                                                break block41;
                                                                            }
                                                                            EnumHolder136 = (double)false;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (a < 0L) ** GOTO lbl73
                                                                                if (EnumHolder136 != false) {
                                                                                    cfr_tempFixall = var12_9 - 0.0;
                                                                                    EnumHolder136 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                    if (var9_8 != false) break block43;
                                                                                }
                                                                                ** GOTO lbl71
                                                                            }
                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (EnumHolder136 != false) break block44;
                                                                        }
                                                                        catch (NumberFormatException RenderUtil08) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        EnumHolder136 = (double)true;
                                                                        break block43;
                                                                    }
                                                                    EnumHolder136 = (double)false;
                                                                }
                                                                try {
                                                                    try {
                                                                        block45: {
                                                                            block46: {
                                                                                try {
                                                                                    if (a < 0L) break block45;
                                                                                    if (EnumHolder136 == false) break block46;
                                                                                    event.setX(0.0);
                                                                                    event.setZ(0.0);
                                                                                    if (var9_8 == false) break block47;
                                                                                }
                                                                                catch (NumberFormatException ItemUtil10) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            EnumHolder136 = (cfr_temp_2 = var10_7 - 0.0) == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                                        }
                                                                        if (var9_8 != false) break block48;
                                                                    }
                                                                    catch (NumberFormatException v10) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (EnumHolder136 != false) break block49;
                                                                }
                                                                catch (NumberFormatException v11) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                EnumHolder136 = (double)true;
                                                                break block48;
                                                            }
                                                            EnumHolder136 = (double)false;
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (a >= 0L) {
                                                                            if (EnumHolder136 != false) break block50;
                                                                            cfr_temp_3 = var12_9 - 0.0;
                                                                            EnumHolder136 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                                                                        }
                                                                        v12 = var9_8;
                                                                        if (a >= 0L) {
                                                                            if (v12 != false) break block51;
                                                                        }
                                                                        ** GOTO lbl151
                                                                    }
                                                                    catch (NumberFormatException v13) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (a < 0L) break block51;
                                                                    if (EnumHolder136 > 0) {
                                                                    }
                                                                    ** GOTO lbl140
                                                                }
                                                                catch (NumberFormatException v14) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v15 = var14_10;
                                                                cfr_temp_4 = var10_7 - 0.0;
                                                                v16 /* !! */  = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                                                                if (var9_8 != false) break block52;
                                                            }
                                                            catch (NumberFormatException v17) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (v16 /* !! */  <= 0) break block53;
                                                        }
                                                        catch (NumberFormatException v18) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v16 /* !! */  = (double)MovementEngine.b("j", (int)7527, (long)(4354953420025912431L ^ a));
                                                        break block52;
                                                    }
                                                    v16 /* !! */  = (double)MovementEngine.b("j", (int)32693, (long)(965895560776826556L ^ a));
                                                }
                                                var14_10 = v15 + (float)v16 /* !! */ ;
                                                try {
                                                    if (a <= 0L) break block54;
                                                    if (var9_8 == false) break block55;
lbl140:
                                                    // WatermarkWidget sources

                                                    EnumHolder136 = (cfr_temp_5 = var12_9 - 0.0) == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                }
                                                catch (NumberFormatException v19) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    try {
                                                        v12 = var9_8;
lbl151:
                                                        // WatermarkWidget sources

                                                        if (a >= 0L) {
                                                            if (v12 != false) break block56;
                                                            if (EnumHolder136 >= 0) break block55;
                                                        }
                                                        ** GOTO lbl188
                                                    }
                                                    catch (NumberFormatException v20) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v21 = var14_10;
                                                    cfr_temp_6 = var10_7 - 0.0;
                                                    v22 /* !! */  = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
                                                    if (var9_8 != false) break block57;
                                                }
                                                catch (NumberFormatException v23) {
                                                    throw new NumberFormatException();
                                                }
                                                if (v22 /* !! */  <= 0) break block58;
                                            }
                                            catch (NumberFormatException v24) {
                                                throw new NumberFormatException();
                                            }
                                            v22 /* !! */  = (double)MovementEngine.b("j", (int)1517, (long)(8917749037099566311L ^ a));
                                            break block57;
                                        }
                                        v22 /* !! */  = (double)MovementEngine.b("j", (int)20724, (long)(4158161939011310074L ^ a));
                                    }
                                    var14_10 = v21 + (float)v22 /* !! */ ;
                                }
                                var12_9 = 0.0;
                            }
                            EnumHolder136 = (cfr_temp_7 = var10_7 - 0.0) == 0.0 ? 0 : (cfr_temp_7 > 0.0 ? 1 : -1);
                        }
                        try {
                            v12 = var9_8;
lbl188:
                            // WatermarkWidget sources

                            if (v12 != false) break block59;
                            if (EnumHolder136 > 0) {
                            }
                            ** GOTO lbl202
                        }
                        catch (NumberFormatException v25) {
                            throw new NumberFormatException();
                        }
                        v26 = 1.0;
                        if (a < 0L) break block60;
                        var10_7 = v26;
                        try {
                            try {
                                if (var9_8 == false) break block50;
lbl202:
                                // WatermarkWidget sources

                                v26 = var10_7;
                                if (var9_8 != false) break block60;
                            }
                            catch (NumberFormatException v27) {
                                throw new NumberFormatException();
                            }
                            cfr_temp_8 = v26 - 0.0;
                            EnumHolder136 = cfr_temp_8 == 0.0 ? 0 : (cfr_temp_8 < 0.0 ? -1 : 1);
                        }
                        catch (NumberFormatException v28) {
                            throw new NumberFormatException();
                        }
                    }
                    if (EnumHolder136 < 0) {
                        var10_7 = -1.0;
                    }
                }
                v26 = Math.sin(Math.toRadians(var14_10 + 90.0f));
            }
            var15_11 = v26;
            var17_12 = Math.cos(Math.toRadians(var14_10 + 90.0f));
            event.setX(var10_7 * d * var17_12 + var12_9 * d * var15_11);
            event.setZ(var10_7 * d * var15_11 - var12_9 * d * var17_12);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final float W(char var1Fixall, int var2_2, int var3_3) {
        block103: {
            block101: {
                block102: {
                    block99: {
                        block100: {
                            block98: {
                                block91: {
                                    block95: {
                                        block97: {
                                            block96: {
                                                block92: {
                                                    block94: {
                                                        block93: {
                                                            block89: {
                                                                block90: {
                                                                    block86: {
                                                                        block87: {
                                                                            block88: {
                                                                                block84: {
                                                                                    block85: {
                                                                                        block81: {
                                                                                            block82: {
                                                                                                block83: {
                                                                                                    block80: {
                                                                                                        block79: {
                                                                                                            block77: {
                                                                                                                block78: {
                                                                                                                    block76: {
                                                                                                                        block74: {
                                                                                                                            block75: {
                                                                                                                                var4_4 = ((long)var1Fixall << 48 | (long)var2_2 << 32 >>> 16 | (long)var3_3 << 48 >>> 48) ^ MovementEngine.a;
                                                                                                                                EnumHolder135 = var4_4 ^ 136367023387980L;
                                                                                                                                var6_5 = (int)(EnumHolder135 >>> 48);
                                                                                                                                var7_6 = (int)(EnumHolder135 << 16 >>> 48);
                                                                                                                                var8_7 = (int)(EnumHolder135 << 32 >>> 32);
                                                                                                                                var9_8 = ReflectionInterop.a("A", (long)-8719293102778927654L, (long)var4_4);
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        Proxy = Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).options.forwardKey.isPressed();
                                                                                                                                        if (var9_8 != false) break block74;
                                                                                                                                        if (!Proxy) break block75;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException ShaderManager) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                    Internal36 = 1.0;
                                                                                                                                    break block76;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException ReflectionUtil156) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                            }
                                                                                                                            Proxy = Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).options.backKey.isPressed();
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            Internal36 = Proxy != false ? -1.0 : 0.0;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException EnumHolder136) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    var10_9 = Internal36;
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            EnumHolder137 = Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).options.leftKey.isPressed();
                                                                                                                            if (var2_2 <= 0 || var9_8 != false) break block77;
                                                                                                                            if (!EnumHolder137) break block78;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        RenderUtil08 = 1.0;
                                                                                                                        break block79;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException ItemUtil10) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                }
                                                                                                                EnumHolder137 = Mc.H((short)((short)var6_5), (short)((short)var7_6), (int)var8_7).options.rightKey.isPressed();
                                                                                                            }
                                                                                                            try {
                                                                                                                RenderUtil08 = EnumHolder137 != false ? -1.0 : 0.0;
                                                                                                            }
                                                                                                            catch (NumberFormatException v10) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                        }
                                                                                                        var12_10 = RenderUtil08;
                                                                                                        try {
                                                                                                            cfr_temp_0 = var12_10 - 0.0;
                                                                                                            v11 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                                                            if (var9_8 != false) break block80;
                                                                                                            if (v11 > 0) {
                                                                                                            }
                                                                                                            ** GOTO lbl80
                                                                                                        }
                                                                                                        catch (NumberFormatException v12) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        var12_10 = 1.0;
                                                                                                        try {
                                                                                                            try {
                                                                                                                v13 /* !! */  = (short)var9_8;
                                                                                                                if (var2_2 < 0) break block81;
                                                                                                                if (v13 /* !! */  == 0) break block82;
lbl80:
                                                                                                                // WatermarkWidget sources

                                                                                                                v14 = var12_10;
                                                                                                                if (var9_8 != false) break block83;
                                                                                                            }
                                                                                                            catch (NumberFormatException v15) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            cfr_tempFixall = v14 - 0.0;
                                                                                                            v11 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                                                                        }
                                                                                                        catch (NumberFormatException v16) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    if (v11 >= 0) break block82;
                                                                                                    v14 = -1.0;
                                                                                                }
                                                                                                var12_10 = v14;
                                                                                            }
                                                                                            v13 /* !! */  = (short)var6_5;
                                                                                        }
                                                                                        v17 = Mc.H((short)v13 /* !! */ , (short)((short)var7_6), (int)var8_7).player;
                                                                                        Intrinsics.checkNotNull(v17);
                                                                                        var14_11 = v17.getYaw();
                                                                                        try {
                                                                                            cfr_temp_2 = var10_9 - 0.0;
                                                                                            v18 /* !! */  = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                                                            if (var9_8 != false) break block84;
                                                                                            if (v18 /* !! */  != false) break block85;
                                                                                        }
                                                                                        catch (NumberFormatException v19) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        v18 /* !! */  = (double)true;
                                                                                        break block84;
                                                                                    }
                                                                                    v18 /* !! */  = (double)false;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (var2_2 >= 0) {
                                                                                            if (v18 /* !! */  == false) break block86;
                                                                                            cfr_temp_3 = var12_10 - 0.0;
                                                                                            v18 /* !! */  = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                                                                            if (var9_8 != false) break block87;
                                                                                        }
                                                                                        ** GOTO lbl158
                                                                                    }
                                                                                    catch (NumberFormatException v20) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    if (v18 /* !! */  != false) break block88;
                                                                                }
                                                                                catch (NumberFormatException v21) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v18 /* !! */  = (double)true;
                                                                                break block87;
                                                                            }
                                                                            v18 /* !! */  = (double)false;
                                                                        }
                                                                        try {
                                                                            if (var3_3 >= 0) {
                                                                                if (v18 /* !! */  != false) {
                                                                                    return var14_11;
                                                                                }
                                                                            }
                                                                            ** GOTO lbl158
                                                                        }
                                                                        catch (NumberFormatException v22) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    try {
                                                                        cfr_temp_4 = var10_9 - 0.0;
                                                                        v18 /* !! */  = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 < 0.0 ? -1 : 1);
lbl158:
                                                                        // 3 sources

                                                                        if (var9_8 != false) break block89;
                                                                        if (v18 /* !! */  != false) break block90;
                                                                    }
                                                                    catch (NumberFormatException v23) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v18 /* !! */  = (double)true;
                                                                    break block89;
                                                                }
                                                                v18 /* !! */  = (double)false;
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (var2_2 >= 0) {
                                                                                if (v18 /* !! */  != false) break block91;
                                                                                cfr_temp_5 = var12_10 - 0.0;
                                                                                v18 /* !! */  = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 > 0.0 ? 1 : -1);
                                                                            }
                                                                            v24 = var9_8;
                                                                            if (var1Fixall >= '\u0000') {
                                                                                if (v24 != false) break block92;
                                                                            }
                                                                            ** GOTO lbl227
                                                                        }
                                                                        catch (NumberFormatException v25) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (var2_2 <= 0) break block92;
                                                                        if (v18 /* !! */  > 0) {
                                                                        }
                                                                        ** GOTO lbl216
                                                                    }
                                                                    catch (NumberFormatException v26) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v27 = var14_11;
                                                                    if (!(var10_9 > 0.0)) break block93;
                                                                }
                                                                catch (NumberFormatException v28) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v29 = -45.0f;
                                                                break block94;
                                                            }
                                                            catch (NumberFormatException v30) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        v29 = -135.0f;
                                                    }
                                                    var14_11 = v27 + v29;
                                                    try {
                                                        v18 /* !! */  = (double)var9_8;
                                                        if (var1Fixall < '\u0000') break block92;
                                                        if (v18 /* !! */  == false) break block91;
lbl216:
                                                        // WatermarkWidget sources

                                                        v18 /* !! */  = (cfr_temp_6 = var12_10 - 0.0) == 0.0 ? 0 : (cfr_temp_6 < 0.0 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException v31) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            v24 = var9_8;
lbl227:
                                                            // WatermarkWidget sources

                                                            if (var3_3 <= 0) ** GOTO lbl266
                                                            if (v24 != false) break block95;
                                                            if (v18 /* !! */  < 0) {
                                                            }
                                                            ** GOTO lbl257
                                                        }
                                                        catch (NumberFormatException v32) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v33 = var14_11;
                                                        if (!(var10_9 > 0.0)) break block96;
                                                    }
                                                    catch (NumberFormatException v34) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v35 = 45.0f;
                                                    break block97;
                                                }
                                                catch (NumberFormatException v36) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v35 = 135.0f;
                                        }
                                        var14_11 = v33 + v35;
                                        try {
                                            v18 /* !! */  = (double)var9_8;
                                            if (var1Fixall < '\u0000') break block95;
                                            if (v18 /* !! */  == false) break block91;
lbl257:
                                            // WatermarkWidget sources

                                            v18 /* !! */  = (cfr_temp_7 = var10_9 - 0.0) == 0.0 ? 0 : (cfr_temp_7 < 0.0 ? -1 : 1);
                                        }
                                        catch (NumberFormatException v37) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        v24 = var9_8;
lbl266:
                                        // WatermarkWidget sources

                                        if (var2_2 >= 0) {
                                            if (v24 != false) break block98;
                                            if (v18 /* !! */  >= 0) break block91;
                                        }
                                        ** GOTO lbl281
                                    }
                                    catch (NumberFormatException v38) {
                                        throw new NumberFormatException();
                                    }
                                    var14_11 += 180.0f;
                                }
                                v18 /* !! */  = (cfr_temp_8 = var10_9 - 0.0) == 0.0 ? 0 : (cfr_temp_8 < 0.0 ? -1 : 1);
                            }
                            try {
                                v24 = var9_8;
lbl281:
                                // WatermarkWidget sources

                                if (v24 != false) break block99;
                                if (v18 /* !! */  != false) break block100;
                            }
                            catch (NumberFormatException v39) {
                                throw new NumberFormatException();
                            }
                            v18 /* !! */  = (double)true;
                            break block99;
                        }
                        v18 /* !! */  = (double)false;
                    }
                    try {
                        if (var2_2 > 0) {
                            if (v18 /* !! */  == false) break block101;
                            cfr_temp_9 = var12_10 - 0.0;
                            v18 /* !! */  = cfr_temp_9 == 0.0 ? 0 : (cfr_temp_9 > 0.0 ? 1 : -1);
                        }
                        if (v18 /* !! */  <= 0) break block102;
                    }
                    catch (NumberFormatException v40) {
                        throw new NumberFormatException();
                    }
                    v41 = var14_11 - 90.0f;
                    if (var1Fixall < '\u0000') break block103;
                    var14_11 = v41;
                    if (var9_8 == false) break block101;
                }
                var14_11 += 90.0f;
            }
            v41 = var14_11;
        }
        return v41;
    }

    @NotNull
    public final double[] R(char a10, short a11, int a12, double d10) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        long l11 = l10 ^ 0x44EFB710F386L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        ClientPlayerEntity clientPlayerEntity = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player;
        Intrinsics.checkNotNull(clientPlayerEntity);
        float f10 = clientPlayerEntity.getYaw();
        double d11 = d10 * Math.cos(Math.toRadians(f10 + 90.0f));
        double d12 = d10 * Math.sin(Math.toRadians(f10 + 90.0f));
        double[] dArray = new double[]{d11, d12};
        return dArray;
    }

    @Nullable
    public final Entity f(float yaw, float pitch, float distance, long a10, boolean ignoreWalls, boolean onlyLiving) {
        block12: {
            double d10;
            Vec3d vec3d;
            HitResult hitResult;
            long l10;
            block11: {
                HitResult hitResult2;
                block10: {
                    HitResult hitResult3;
                    long l11 = a10 = a ^ a10;
                    long l12 = l11 ^ 0x7C64727288BL;
                    long l13 = l12 >>> 32;
                    int n10 = (int)(l12 << 32 >>> 32);
                    l10 = l11 ^ 0x3921545E4134L;
                    long l14 = l11 ^ 0x528AF3B92973L;
                    CallSite callSite = ReflectionInterop.a("A", (long)4779936221592220017L, (long)a10);
                    try {
                        hitResult3 = ignoreWalls ? null : this.u(distance, yaw, pitch, l13, n10);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    hitResult = hitResult3;
                    Vec3d vec3d2 = EntityUtil03.R(l14, (Entity)Mc.f(l10)).add(0.0, (double)Mc.f(l10).getEyeHeight(Mc.f(l10).getPose()), 0.0);
                    Intrinsics.checkNotNullExpressionValue(vec3d2, (String)((Object)MovementEngine.a("t", (int)1056, (long)(0x5F746EBE6A564CEBL ^ a10))));
                    vec3d = vec3d2;
                    d10 = (float)Math.pow(distance, WatermarkWidget);
                    try {
                        hitResult2 = hitResult;
                        if (callSite != false) break block10;
                        if (hitResult2 == null) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    hitResult2 = hitResult;
                }
                d10 = hitResult2.getPos().squaredDistanceTo(vec3d);
            }
            Vec3d vec3d3 = this.b(pitch, yaw);
            Vec3d vec3d4 = vec3d.add(vec3d3.x * (double)distance, vec3d3.y * (double)distance, vec3d3.z * (double)distance);
            Intrinsics.checkNotNullExpressionValue(vec3d4, (String)((Object)MovementEngine.a("t", (int)1056, (long)(0x5F746EBE6A564CEBL ^ a10))));
            Vec3d vec3d5 = vec3d4;
            Box box = Mc.f(l10).getBoundingBox().stretch(vec3d3.multiply((double)distance)).expand(1.0, 1.0, 1.0);
            Intrinsics.checkNotNullExpressionValue(box, (String)((Object)MovementEngine.a("t", (int)11917, (long)(0x31B6ED8A5986650L ^ a10))));
            Box box2 = box;
            EntityHitResult entityHitResult = ProjectileUtil.raycast((Entity)((Entity)Mc.f(l10)), (Vec3d)vec3d, (Vec3d)vec3d5, (Box)box2, arg_0 -> MovementEngine.G(onlyLiving, arg_0), (double)d10);
            try {
                block13: {
                    try {
                        try {
                            if (entityHitResult == null) break block12;
                            if (vec3d.squaredDistanceTo(entityHitResult.getPos()) < d10) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (hitResult != null) break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                return entityHitResult.getEntity();
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public static Entity Y(MovementEngine i42, float f10, float f11, long l10, float f12, boolean bl2, boolean bl3, int n10, Object object) {
        boolean bl4;
        long l11;
        block3: {
            boolean bl5;
            block2: {
                l11 = (l10 = a ^ l10) ^ 0x5C73679AEF31L;
                CallSite callSite = ReflectionInterop.a("A", (long)-4420624748726029950L, (long)l10);
                try {
                    void var8_8;
                    bl5 = var8_8 & MovementEngine.b("j", (int)17192, (long)(0x77958D4236F2EE53L ^ l10));
                    if (callSite != false) break block2;
                    if (!bl5) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl5 = true;
            }
            bl4 = bl5;
        }
        return i42.f(f10, f11, f12, l11, bl2, bl4);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final HitResult Q(float yaw, float pitch, double x, double y, long a, double z) {
        block28: {
            block24: {
                block25: {
                    block26: {
                        block23: {
                            block22: {
                                EnumHolder135 = a = MovementEngine.a ^ a;
                                var11_7 = EnumHolder135 ^ 30711061421597L;
                                var13_8 = EnumHolder135 ^ 50461725837889L;
                                var16_9 = this.W(5.0f, var13_8, yaw, pitch, (float)x, (float)y, (float)z);
                                Proxy = ReflectionInterop.a("A", (long)2134307276624821456L, (long)a);
                                ShaderManager = new Vec3d(x, y, z).add(0.0, (double)Mc.f(var11_7).getEyeHeight(Mc.f(var11_7).getPose()), 0.0);
                                Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)MovementEngine.a("t", (int)1056, (long)(6878206580322472898L ^ a)));
                                var17_10 = ShaderManager;
                                var15_11 = Proxy;
                                var18_12 = 25.0;
                                try {
                                    try {
                                        Internal36 = var16_9;
                                        if (var15_11 == false) break block22;
                                        if (Internal36.getType() == HitResult.Type.MISS) break block23;
                                    }
                                    catch (NumberFormatException ReflectionUtil156) {
                                        throw new NumberFormatException();
                                    }
                                    Internal36 = var16_9;
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw new NumberFormatException();
                                }
                            }
                            var18_12 = Internal36.getPos().squaredDistanceTo(var17_10);
                        }
                        var20_13 = this.b(pitch, yaw);
                        EnumHolder137 = var17_10.add(var20_13.x * (double)5, var20_13.y * (double)5, var20_13.z * (double)5);
                        Intrinsics.checkNotNullExpressionValue(EnumHolder137, (String)MovementEngine.a("t", (int)1056, (long)(6878206580322472898L ^ a)));
                        var21_14 = EnumHolder137;
                        ReflectionUtil157 = new Box(x - 0.3, y, z - 0.3, x + 0.3, y + 1.8, z + 0.3).stretch(var20_13.multiply(5.0)).expand(1.0, 1.0, 1.0);
                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)MovementEngine.a("t", (int)10894, (long)(5002184324890213748L ^ a)));
                        var22_15 = ReflectionUtil157;
                        var23_16 = ProjectileUtil.raycast((Entity)((Entity)Mc.f(var11_7)), (Vec3d)var17_10, (Vec3d)var21_14, (Box)var22_15, (Predicate<Entity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, o(net.minecraft.entity.Entity ), (Lnet/minecraft/entity/Entity;)Z)(), (double)var18_12);
                        try {
                            RenderUtil08 = var23_16;
                            if (var15_11 == false) break block24;
                            if (RenderUtil08 == null) break block25;
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw new NumberFormatException();
                        }
                        v10 = var23_16.getEntity();
                        Intrinsics.checkNotNullExpressionValue(v10, (String)MovementEngine.a("t", (int)29863, (long)(2112352905022432087L ^ a)));
                        var24_17 = v10;
                        v11 = var23_16.getPos();
                        Intrinsics.checkNotNullExpressionValue(v11, (String)MovementEngine.a("t", (int)27093, (long)(3583075149674937908L ^ a)));
                        var25_18 = v11;
                        var26_19 = var17_10.squaredDistanceTo(var25_18);
                        try {
                            block27: {
                                try {
                                    try {
                                        try {
                                            v12 = var26_19 == var18_12 ? 0 : (var26_19 < var18_12 ? -1 : 1);
                                            if (a < 0L || var15_11 == false) break block26;
                                            if (v12 < 0) break block27;
                                        }
                                        catch (NumberFormatException v13) {
                                            throw new NumberFormatException();
                                        }
                                        RenderUtil08 = var16_9;
                                        v14 /* !! */  = var15_11;
                                        if (a >= 0L) {
                                            if (v14 /* !! */  == false) break block24;
                                        }
                                        ** GOTO lbl104
                                    }
                                    catch (NumberFormatException v15) {
                                        throw new NumberFormatException();
                                    }
                                    if (RenderUtil08.getType() != HitResult.Type.MISS) break block25;
                                }
                                catch (NumberFormatException v16) {
                                    throw new NumberFormatException();
                                }
                            }
                            v12 = (double)(var24_17 instanceof LivingEntity);
                        }
                        catch (NumberFormatException v17) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (v12 != false) {
                            return (HitResult)var23_16;
                        }
                    }
                    catch (NumberFormatException v18) {
                        throw new NumberFormatException();
                    }
                }
                RenderUtil08 = var16_9;
            }
            try {
                v14 /* !! */  = var15_11;
lbl104:
                // WatermarkWidget sources

                if (a >= 0L) {
                    if (v14 /* !! */  != false) break block28;
                    v14 /* !! */  = (CallSite)WatermarkWidget;
                }
                ReflectionInterop.a("A", (Object)new int[v14 /* !! */ ], (long)2106524936314674816L, (long)a);
            }
            catch (NumberFormatException v19) {
                throw new NumberFormatException();
            }
        }
        return RenderUtil08;
    }

    @NotNull
    public final Vec3d b(float yaw, float pitch) {
        return new Vec3d((double)((float)Math.sin(-pitch * ((float)Math.PI / 180)) * (float)Math.cos(yaw * ((float)Math.PI / 180))), -((double)((float)Math.sin(yaw * ((float)Math.PI / 180)))), (double)((float)Math.cos(-pitch * ((float)Math.PI / 180)) * (float)Math.cos(yaw * ((float)Math.PI / 180))));
    }

    @NotNull
    public final HitResult u(float dst, float yaw, float pitch, long a10, int a11) {
        long l10;
        long l11 = l10 = (a10 << 32 | (long)a11 << 32 >>> 32) ^ a;
        long l12 = l11 ^ 0x7512D98243C8L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x15090B07067DL;
        Vec3d vec3d = Mc.f(l13).getCameraPosVec(1.0f);
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)MovementEngine.a("t", (int)24117, (long)(0x6BD4BA45615851ABL ^ l10))));
        Vec3d vec3d2 = vec3d;
        Vec3d vec3d3 = this.b(pitch, yaw);
        Vec3d vec3d4 = vec3d2.add(vec3d3.x * (double)dst, vec3d3.y * (double)dst, vec3d3.z * (double)dst);
        Intrinsics.checkNotNullExpressionValue(vec3d4, (String)((Object)MovementEngine.a("t", (int)5124, (long)(0x5804282AB5449B81L ^ l10))));
        Vec3d vec3d5 = vec3d4;
        BlockHitResult blockHitResult = Mc.i((char)n10, n11, (short)n12).raycast(new RaycastContext(vec3d2, vec3d5, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, (Entity)Mc.f(l13)));
        Intrinsics.checkNotNullExpressionValue(blockHitResult, (String)((Object)MovementEngine.a("t", (int)24326, (long)(0x4CDF4EB264B05093L ^ l10))));
        return (HitResult)blockHitResult;
    }

    private final HitResult W(float f10, long l10, float f11, float f12, float f13, float f14, float f15) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x7DFEBA2D7E2BL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x1DE568A83B9EL;
        Vec3d vec3d = new Vec3d((double)f13, (double)f14, (double)f15);
        Vec3d vec3d2 = this.b(f12, f11);
        Vec3d vec3d3 = vec3d.add(vec3d2.x * (double)f10, vec3d2.y * (double)f10, vec3d2.z * (double)f10);
        Intrinsics.checkNotNullExpressionValue(vec3d3, (String)((Object)MovementEngine.a("t", (int)1056, (long)(0x5F744A7A56A03641L ^ l10))));
        Vec3d vec3d4 = vec3d3;
        BlockHitResult blockHitResult = Mc.i((char)n10, n11, (short)n12).raycast(new RaycastContext(vec3d, vec3d4, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, (Entity)Mc.f(l13)));
        Intrinsics.checkNotNullExpressionValue(blockHitResult, (String)((Object)MovementEngine.a("t", (int)24326, (long)(0x4CDF465E071F6D70L ^ l10))));
        return (HitResult)blockHitResult;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public final double O(short var1Fixall, char var2_2, int var3_3) {
        block21: {
            block20: {
                block18: {
                    block19: {
                        block16: {
                            block17: {
                                block14: {
                                    block15: {
                                        EnumHolder135 = var4_4 = ((long)var1Fixall << 48 | (long)var2_2 << 48 >>> 16 | (long)var3_3 << 32 >>> 32) ^ MovementEngine.a;
                                        var6_5 = EnumHolder135 ^ 60549009145948L;
                                        Proxy = EnumHolder135 ^ 23652935659663L;
                                        var8_6 = (int)(Proxy >>> 48);
                                        var9_7 = (int)(Proxy << 16 >>> 48);
                                        var10_8 = (int)(Proxy << 32 >>> 32);
                                        var12_9 = 0;
                                        var11_10 = ReflectionInterop.a("A", (long)-8989835097511940071L, (long)var4_4);
                                        var13_11 = 0.2873;
                                        try {
                                            try {
                                                ShaderManager = Mc.H((short)((short)var8_6), (short)((short)var9_7), (int)var10_8).player;
                                                if (var11_10 != false) break block14;
                                                if (ShaderManager != null) break block15;
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw new NumberFormatException();
                                            }
                                            return 0.0;
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ShaderManager = Mc.f(var6_5);
                                }
                                try {
                                    EnumHolder136 = ShaderManager.hasStatusEffect(StatusEffects.SPEED);
                                    EnumHolder137 = var11_10;
                                    if (var1Fixall >= 0) {
                                        if (EnumHolder137 != false) break block16;
                                        if (EnumHolder136 == 0) break block17;
                                    }
                                    ** GOTO lbl51
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                                RenderUtil08 = Mc.f(var6_5).getStatusEffect(StatusEffects.SPEED);
                                Intrinsics.checkNotNull(RenderUtil08);
                                var12_9 = RenderUtil08.getAmplifier();
                                var13_11 *= 1.0 + 0.WatermarkWidget * (double)(var12_9 + 1);
                            }
                            EnumHolder136 = Mc.f(var6_5).hasStatusEffect(StatusEffects.JUMP_BOOST);
                        }
                        try {
                            EnumHolder137 = var11_10;
lbl51:
                            // WatermarkWidget sources

                            if (var1Fixall >= 0) {
                                if (EnumHolder137 != false) break block18;
                                if (EnumHolder136 == 0) break block19;
                            }
                            ** GOTO lbl70
                        }
                        catch (NumberFormatException ItemUtil10) {
                            throw new NumberFormatException();
                        }
                        v10 = Mc.f(var6_5).getStatusEffect(StatusEffects.JUMP_BOOST);
                        Intrinsics.checkNotNull(v10);
                        var12_9 = v10.getAmplifier();
                        var13_11 /= 1.0 + 0.WatermarkWidget * (double)(var12_9 + 1);
                    }
                    EnumHolder136 = Mc.f(var6_5).hasStatusEffect(StatusEffects.SLOWNESS);
                }
                try {
                    try {
                        EnumHolder137 = var11_10;
lbl70:
                        // WatermarkWidget sources

                        if (EnumHolder137 != false) break block20;
                        if (EnumHolder136 == 0) break block21;
                    }
                    catch (NumberFormatException v11) {
                        throw new NumberFormatException();
                    }
                    v12 = Mc.f(var6_5).getStatusEffect(StatusEffects.SLOWNESS);
                    Intrinsics.checkNotNull(v12);
                    EnumHolder136 = v12.getAmplifier();
                }
                catch (NumberFormatException v13) {
                    throw new NumberFormatException();
                }
            }
            var12_9 = EnumHolder136;
            var13_11 /= 1.0 + 0.WatermarkWidget * (double)(var12_9 + 1);
        }
        return var13_11;
    }

    public final double i(long l10) {
        double d10;
        block5: {
            int n10;
            block4: {
                long l11 = (l10 = a ^ l10) ^ 0x455DFDF4A206L;
                d10 = 0.3999999463558197;
                CallSite callSite = ReflectionInterop.a("A", (long)-6816265279364132285L, (long)l10);
                try {
                    try {
                        n10 = Mc.f(l11).hasStatusEffect(StatusEffects.JUMP_BOOST);
                        if (callSite != false) break block4;
                        if (n10 == 0) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    StatusEffectInstance statusEffectInstance = Mc.f(l11).getStatusEffect(StatusEffects.JUMP_BOOST);
                    Intrinsics.checkNotNull(statusEffectInstance);
                    n10 = statusEffectInstance.getAmplifier();
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            double d11 = n10;
            d10 += (d11 + 1.0) * 0.1;
        }
        return d10;
    }

    public final float Y(long a10, @NotNull ItemStack stack) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(stack, (String)((Object)MovementEngine.a("t", (int)552, (long)(0x3100AAA95BA7E147L ^ a10))));
        return (float)(stack.getMaxDamage() - stack.getDamage()) / (float)stack.getMaxDamage() * 100.0f;
    }

    public final float y(@NotNull Vec3d targetPos, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x1DCDD88C194AL;
        Intrinsics.checkNotNullParameter(targetPos, (String)((Object)MovementEngine.a("t", (int)22438, (long)(0xCFE8F4481DB0A16L ^ a10))));
        return (float)Math.sqrt(this.z(targetPos, l10));
    }

    public final float z(@NotNull Vec3d targetPos, long a10) {
        Vec3d vec3d;
        block4: {
            long l10;
            long l11;
            block5: {
                long l12 = a10 = a ^ a10;
                l11 = l12 ^ 0x1E5EA84522DEL;
                long l13 = l12 ^ 0x3CCC22B8520DL;
                int n10 = (int)(l13 >>> 48);
                int n11 = (int)(l13 << 16 >>> 48);
                int n12 = (int)(l13 << 32 >>> 32);
                l10 = l12 ^ 0x23BCE4C2E3BBL;
                CallSite callSite = ReflectionInterop.a("A", (long)2431831463459394203L, (long)a10);
                try {
                    try {
                        vec3d = targetPos;
                        if (callSite != false) break block4;
                        Intrinsics.checkNotNullParameter(vec3d, (String)((Object)MovementEngine.a("t", (int)29947, (long)(0x7695A75F7D2C5FC7L ^ a10))));
                        if (Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player != null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return 0.0f;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            vec3d = InteractUtil.j.d(l10, (Entity)Mc.f(l11));
        }
        Vec3d vec3d2 = vec3d;
        double d10 = targetPos.x - vec3d2.x;
        double d11 = targetPos.y - vec3d2.y;
        double d12 = targetPos.z - vec3d2.z;
        return (float)(d10 * d10 + d11 * d11 + d12 * d12);
    }

    public final boolean N(@NotNull Vec3d pos, int fov, long a10) {
        double d10;
        block2: {
            block3: {
                long l10 = (a10 = a ^ a10) ^ 0x750AC33A6412L;
                int n10 = (int)(l10 >>> 48);
                int n11 = (int)(l10 << 16 >>> 48);
                int n12 = (int)(l10 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)1702589434951607428L, (long)a10);
                Intrinsics.checkNotNullParameter(pos, (String)((Object)MovementEngine.a("t", (int)26209, (long)(0x1530ED7969BA7B5AL ^ a10))));
                double d11 = pos.getX() - Mc.H((short)((short)n10), (short)((short)n11), (int)n12).gameRenderer.getCamera().getCameraPos().x;
                double d12 = pos.getZ() - Mc.H((short)((short)n10), (short)((short)n11), (int)n12).gameRenderer.getCamera().getCameraPos().z;
                CallSite callSite2 = callSite;
                float f10 = MathHelper.wrapDegrees((float)((float)MathHelper.wrapDegrees((double)(Math.toDegrees(Math.atan2(d12, d11)) - 90.0)) - MathHelper.wrapDegrees((float)Mc.H((short)((short)n10), (short)((short)n11), (int)n12).gameRenderer.getCamera().getYaw())));
                try {
                    double d13 = Math.abs((double)f10) - (double)fov;
                    d10 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                    if (callSite2 != false) break block2;
                    if (d10 > 0) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                d10 = 1.0;
                break block2;
            }
            d10 = 0.0;
        }
        return (boolean)d10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final boolean S(long var1Fixall) {
        block20: {
            block19: {
                block17: {
                    block15: {
                        block16: {
                            EnumHolder135 = var1Fixall = MovementEngine.a ^ var1Fixall;
                            var3_2 = EnumHolder135 ^ 53594433713332L;
                            Proxy = EnumHolder135 ^ 19984077259879L;
                            var5_3 = (int)(Proxy >>> 48);
                            var6_4 = (int)(Proxy << 16 >>> 48);
                            var7_5 = (int)(Proxy << 32 >>> 32);
                            var8_6 = ReflectionInterop.a("A", (long)-632827796057090439L, (long)var1Fixall);
                            try {
                                try {
                                    ShaderManager = Mc.H((short)((short)var5_3), (short)((short)var6_4), (int)var7_5).player;
                                    if (var8_6 == false) break block15;
                                    if (ShaderManager != null) break block16;
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                                return false;
                            }
                            catch (NumberFormatException ReflectionUtil156) {
                                throw new NumberFormatException();
                            }
                        }
                        ShaderManager = Mc.f(var3_2);
                    }
                    try {
                        block18: {
                            try {
                                try {
                                    try {
                                        EnumHolder136 = ShaderManager.getMainHandStack().getComponents().contains(DataComponentTypes.FOOD);
                                        if (var8_6 == false) break block17;
                                        if (EnumHolder136) break block18;
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder136 = Mc.f(var3_2).getOffHandStack().getComponents().contains(DataComponentTypes.FOOD);
                                    ReflectionUtil157 = var8_6;
                                    if (var1Fixall >= 0L) {
                                        if (ReflectionUtil157 == false) break block17;
                                    }
                                    ** GOTO lbl66
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new NumberFormatException();
                                }
                                if (!EnumHolder136) break block19;
                            }
                            catch (NumberFormatException ItemUtil10) {
                                throw new NumberFormatException();
                            }
                        }
                        EnumHolder136 = Mc.f(var3_2).isUsingItem();
                    }
                    catch (NumberFormatException v10) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    ReflectionUtil157 = var8_6;
lbl66:
                    // WatermarkWidget sources

                    if (ReflectionUtil157 == false) break block20;
                    if (!EnumHolder136) break block19;
                }
                catch (NumberFormatException v11) {
                    throw new NumberFormatException();
                }
                EnumHolder136 = true;
                break block20;
            }
            EnumHolder136 = false;
        }
        return EnumHolder136;
    }

    @Nullable
    public final Vec3d A(float yaw, long a10, float pitch, float distance) {
        Vec3d vec3d;
        block5: {
            block4: {
                long l10 = a10 = a ^ a10;
                long l11 = l10 ^ 0x387553F9A730L;
                long l12 = l10 ^ 0x1AE7D904D7E3L;
                int n10 = (int)(l12 >>> 48);
                int n11 = (int)(l12 << 16 >>> 48);
                int n12 = (int)(l12 << 32 >>> 32);
                long l13 = l10 ^ 0x53DEF41ECF77L;
                ClientPlayerEntity clientPlayerEntity = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player;
                Intrinsics.checkNotNull(clientPlayerEntity);
                Vec3d vec3d2 = EntityUtil03.R(l13, (Entity)clientPlayerEntity).add(0.0, (double)Mc.f(l11).getEyeHeight(Mc.f(l11).getPose()), 0.0);
                Intrinsics.checkNotNullExpressionValue(vec3d2, (String)((Object)MovementEngine.a("t", (int)1056, (long)(0x5F746FEA6DF1AAEFL ^ a10))));
                Vec3d vec3d3 = vec3d2;
                float f10 = (float)Math.pow(distance, WatermarkWidget.0f);
                CallSite callSite = ReflectionInterop.a("A", (long)-6578713747205831171L, (long)a10);
                Vec3d vec3d4 = this.b(pitch, yaw);
                Vec3d vec3d5 = vec3d3.add(vec3d4.x * (double)distance, vec3d4.y * (double)distance, vec3d4.z * (double)distance);
                Intrinsics.checkNotNullExpressionValue(vec3d5, (String)((Object)MovementEngine.a("t", (int)1056, (long)(0x5F746FEA6DF1AAEFL ^ a10))));
                Vec3d vec3d6 = vec3d5;
                Box box = Mc.f(l11).getBoundingBox().stretch(vec3d4.multiply((double)distance)).expand(1.0, 1.0, 1.0);
                Intrinsics.checkNotNullExpressionValue(box, (String)((Object)MovementEngine.a("t", (int)10894, (long)(0x456B77BF200A0459L ^ a10))));
                Box box2 = box;
                CallSite callSite2 = callSite;
                EntityHitResult entityHitResult = ProjectileUtil.raycast((Entity)((Entity)Mc.f(l11)), (Vec3d)vec3d3, (Vec3d)vec3d6, (Box)box2, MovementEngine::C, (double)f10);
                try {
                    EntityHitResult entityHitResult2;
                    try {
                        if (callSite2 == false || (entityHitResult2 = entityHitResult) == null) break block4;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    vec3d = entityHitResult2.getPos();
                    break block5;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            vec3d = null;
        }
        return vec3d;
    }

    public final float Z(char a10, double x10, double z10, int a11, int a12) {
        ClientPlayerEntity clientPlayerEntity;
        long l10;
        block4: {
            block5: {
                long l11;
                long l12 = l11 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
                l10 = l12 ^ 0x1648D30150B3L;
                long l13 = l12 ^ 0x34DA59FC2060L;
                int n10 = (int)(l13 >>> 48);
                int n11 = (int)(l13 << 16 >>> 48);
                int n12 = (int)(l13 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)5994458841061372542L, (long)l11);
                try {
                    try {
                        clientPlayerEntity = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).player;
                        if (callSite == false) break block4;
                        if (clientPlayerEntity != null) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return 0.0f;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            clientPlayerEntity = Mc.f(l10);
        }
        double d10 = clientPlayerEntity.getX() - x10;
        double d11 = Mc.f(l10).getZ() - z10;
        return (float)(d10 * d10 + d11 * d11);
    }

    public final float w(double x10, long a10, double z10) {
        long l10 = (a10 = a ^ a10) ^ 0x714506EF1A39L;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 32);
        int n12 = (int)(l10 << 48 >>> 48);
        return (float)Math.sqrt(this.Z((char)n10, x10, z10, n11, n12));
    }

    public final void x(long l10) {
        block5: {
            block4: {
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x7233DA42EBFBL;
                long l13 = l11 ^ 0x1236697D660CL;
                CallSite callSite = ReflectionInterop.a("A", (long)-1685764933043987522L, (long)l10);
                try {
                    try {
                        if (callSite != false) break block4;
                        if (!K) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Mc.Y(l13).sendPacket((Packet)new ClientCommandC2SPacket((Entity)Mc.f(l12), ClientCommandC2SPacket.Mode.STOP_SPRINTING));
                    Mc.f(l12).setSprinting(false);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Mc.f((long)l12).lastSprinting = false;
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final HitResult t(int a, double blockInteractionRange, double entityInteractionRange, float yaw, long a, float pitch) {
        block13: {
            block12: {
                block11: {
                    block10: {
                        block9: {
                            EnumHolder135 = var10_7 = ((long)a << 32 | a << 32 >>> 32) ^ MovementEngine.a;
                            var12_8 = EnumHolder135 ^ 27412758397932L;
                            var14_9 = EnumHolder135 ^ 124594916083983L;
                            var16_10 = EnumHolder135 ^ 46001587584440L;
                            var19_11 = Math.max(blockInteractionRange, entityInteractionRange);
                            var18_12 = ReflectionInterop.a("A", (long)-3859876406679930550L, (long)var10_7);
                            var21_13 = MathHelper.square((double)var19_11);
                            Proxy = Mc.f(var14_9).getEyePos();
                            Intrinsics.checkNotNullExpressionValue(Proxy, (String)MovementEngine.a("t", (int)351, (long)(8744232583228703167L ^ var10_7)));
                            var23_14 = Proxy;
                            var24_15 = this.Y(var16_10, blockInteractionRange, yaw, pitch);
                            var25_16 = var24_15.getPos().squaredDistanceTo(var23_14);
                            try {
                                if (var18_12 != false) break block9;
                                if (var24_15.getType() == HitResult.Type.MISS) break block10;
                            }
                            catch (NumberFormatException ShaderManager) {
                                throw new NumberFormatException();
                            }
                            var21_13 = var25_16;
                        }
                        var19_11 = Math.sqrt(var25_16);
                    }
                    var27_17 = this.b(pitch, yaw);
                    Internal36 = var23_14.add(var27_17.x * var19_11, var27_17.y * var19_11, var27_17.z * var19_11);
                    Intrinsics.checkNotNullExpressionValue(Internal36, (String)MovementEngine.a("t", (int)1056, (long)(6878165200290104528L ^ var10_7)));
                    var28_18 = Internal36;
                    ReflectionUtil156 = Mc.f(var14_9).getBoundingBox().stretch(var27_17.multiply(var19_11)).expand(1.0, 1.0, 1.0);
                    Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)MovementEngine.a("t", (int)10894, (long)(5002160650597001830L ^ var10_7)));
                    var29_19 = ReflectionUtil156;
                    var30_20 = ProjectileUtil.raycast((Entity)((Entity)Mc.f(var14_9)), (Vec3d)var23_14, (Vec3d)var28_18, (Box)var29_19, (Predicate)EntityPredicates.CAN_HIT, (double)var21_13);
                    try {
                        EnumHolder136 = var30_20;
                        EnumHolder137 = var18_12;
                        if (a > 0L) {
                            if (EnumHolder137 != false) break block11;
                            if (EnumHolder136 == null) break block12;
                        }
                        ** GOTO lbl51
                    }
                    catch (NumberFormatException ReflectionUtil157) {
                        throw new NumberFormatException();
                    }
                    EnumHolder136 = var30_20;
                }
                try {
                    try {
                        EnumHolder137 = var18_12;
lbl51:
                        // WatermarkWidget sources

                        if (EnumHolder137 != false) break block13;
                        if (!(EnumHolder136.getPos().squaredDistanceTo(var23_14) < var25_16)) break block12;
                    }
                    catch (NumberFormatException RenderUtil08) {
                        throw new NumberFormatException();
                    }
                    EnumHolder136 = this.f((HitResult)var30_20, var12_8, var23_14, entityInteractionRange);
                    break block13;
                }
                catch (NumberFormatException ItemUtil10) {
                    throw new NumberFormatException();
                }
            }
            EnumHolder136 = this.f(var24_15, var12_8, var23_14, blockInteractionRange);
        }
        return EnumHolder136;
    }

    private final HitResult f(HitResult hitResult, long l10, Vec3d vec3d, double d10) {
        block5: {
            Vec3d vec3d2;
            Vec3d vec3d3;
            block4: {
                l10 = a ^ l10;
                CallSite callSite = ReflectionInterop.a("A", (long)-6466951519153810076L, (long)l10);
                Vec3d vec3d4 = hitResult.getPos();
                Intrinsics.checkNotNullExpressionValue(vec3d4, (String)((Object)MovementEngine.a("t", (int)20048, (long)(0xB9DFB82E602628CL ^ l10))));
                Vec3d vec3d5 = vec3d4;
                CallSite callSite2 = callSite;
                try {
                    try {
                        vec3d3 = vec3d5;
                        vec3d2 = vec3d;
                        if (callSite2 != false) break block4;
                        if (vec3d3.isInRange((Position)vec3d2, d10)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    Vec3d vec3d6 = hitResult.getPos();
                    vec3d2 = vec3d6;
                    vec3d3 = vec3d6;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Intrinsics.checkNotNullExpressionValue(vec3d2, (String)((Object)MovementEngine.a("t", (int)20048, (long)(0xB9DFB82E602628CL ^ l10))));
            Vec3d vec3d7 = vec3d3;
            Direction direction = Direction.getFacing((double)(vec3d7.x - vec3d.x), (double)(vec3d7.y - vec3d.y), (double)(vec3d7.z - vec3d.z));
            Intrinsics.checkNotNullExpressionValue(direction, (String)((Object)MovementEngine.a("t", (int)17634, (long)(0xC562222269CE83AL ^ l10))));
            Direction directioPhaseWidget = direction;
            BlockHitResult blockHitResult = BlockHitResult.createMissed((Vec3d)vec3d7, (Direction)directioPhaseWidget, (BlockPos)BlockPos.ofFloored((Position)((Position)vec3d7)));
            Intrinsics.checkNotNullExpressionValue(blockHitResult, (String)((Object)MovementEngine.a("t", (int)13528, (long)(0x461904881E90981CL ^ l10))));
            return (HitResult)blockHitResult;
        }
        return hitResult;
    }

    @NotNull
    public final HitResult Y(long a10, double l10, float yaw, float pitch) {
        long l11 = a10 = a ^ a10;
        long l12 = l11 ^ 0x1372DD049EC0L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 32);
        int n12 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x73690F81DB75L;
        Vec3d vec3d = this.b(pitch, yaw).multiply(l10);
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)MovementEngine.a("t", (int)1466, (long)(0x61F19F12F88B5739L ^ a10))));
        Vec3d vec3d2 = vec3d;
        BlockHitResult blockHitResult = Mc.i((char)n10, n11, (short)n12).raycast(new RaycastContext(Mc.f(l13).getEyePos(), Mc.f(l13).getEyePos().add(vec3d2), RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, (Entity)Mc.f(l13)));
        Intrinsics.checkNotNullExpressionValue(blockHitResult, (String)((Object)MovementEngine.a("t", (int)26266, (long)(0x49C5749F21B3B40FL ^ a10))));
        return (HitResult)blockHitResult;
    }

    public final void q(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
        long l11 = l10 ^ 0x6228D9078880L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        Mc.H((short)((short)n11), (short)((short)n12), (int)n13).options.forwardKey.setPressed(false);
        Mc.H((short)((short)n11), (short)((short)n12), (int)n13).options.backKey.setPressed(false);
        Mc.H((short)((short)n11), (short)((short)n12), (int)n13).options.leftKey.setPressed(false);
        Mc.H((short)((short)n11), (short)((short)n12), (int)n13).options.rightKey.setPressed(false);
        Mc.H((short)((short)n11), (short)((short)n12), (int)n13).options.jumpKey.setPressed(false);
        Mc.H((short)((short)n11), (short)((short)n12), (int)n13).options.sneakKey.setPressed(false);
    }

    public final void B(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x3F6682EAA14L;
        long l13 = l11 ^ 0x7AC61F5B7865L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        KeyBinding keyBinding = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.forwardKey;
        KeyBinding keyBinding2 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.forwardKey;
        Intrinsics.checkNotNull(keyBinding2, (String)((Object)MovementEngine.a("t", (int)8400, (long)(0x3AC2F67C56212182L ^ l10))));
        keyBinding.setPressed(RenderUtil01.O(((KeyMappingAccessor)keyBinding2).getKey().getCode(), l12));
        KeyBinding keyBinding3 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.backKey;
        KeyBinding keyBinding4 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.backKey;
        Intrinsics.checkNotNull(keyBinding4, (String)((Object)MovementEngine.a("t", (int)29534, (long)(0x3344388176857216L ^ l10))));
        keyBinding3.setPressed(RenderUtil01.O(((KeyMappingAccessor)keyBinding4).getKey().getCode(), l12));
        KeyBinding keyBinding5 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.leftKey;
        KeyBinding keyBinding6 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.leftKey;
        Intrinsics.checkNotNull(keyBinding6, (String)((Object)MovementEngine.a("t", (int)29534, (long)(0x3344388176857216L ^ l10))));
        keyBinding5.setPressed(RenderUtil01.O(((KeyMappingAccessor)keyBinding6).getKey().getCode(), l12));
        KeyBinding keyBinding7 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.rightKey;
        KeyBinding keyBinding8 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.rightKey;
        Intrinsics.checkNotNull(keyBinding8, (String)((Object)MovementEngine.a("t", (int)29534, (long)(0x3344388176857216L ^ l10))));
        keyBinding7.setPressed(RenderUtil01.O(((KeyMappingAccessor)keyBinding8).getKey().getCode(), l12));
        KeyBinding keyBinding9 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.jumpKey;
        KeyBinding keyBinding10 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.jumpKey;
        Intrinsics.checkNotNull(keyBinding10, (String)((Object)MovementEngine.a("t", (int)29534, (long)(0x3344388176857216L ^ l10))));
        keyBinding9.setPressed(RenderUtil01.O(((KeyMappingAccessor)keyBinding10).getKey().getCode(), l12));
        KeyBinding keyBinding11 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.sneakKey;
        KeyBinding keyBinding12 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.sneakKey;
        Intrinsics.checkNotNull(keyBinding12, (String)((Object)MovementEngine.a("t", (int)29534, (long)(0x3344388176857216L ^ l10))));
        keyBinding11.setPressed(RenderUtil01.O(((KeyMappingAccessor)keyBinding12).getKey().getCode(), l12));
    }

    private static final boolean G(boolean bl2, Entity entity) {
        boolean bl3;
        block17: {
            block15: {
                block18: {
                    int n10;
                    block16: {
                        block14: {
                            long l10 = a ^ 0x689D0ABA01DDL;
                            long cfr_ignored_0 = 0x4625866BD701CB5FL ^ l10;
                            Intrinsics.checkNotNullParameter(entity, "it");
                            n10 = 37;
                            try {
                                try {
                                    bl3 = entity.isSpectator();
                                    if (n10 == 0) break block14;
                                    if (bl3) break block15;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl3 = entity.canHit();
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (n10 == 0) break block16;
                                if (!bl3) break block15;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl3 = entity instanceof LivingEntity;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (n10 == 0) break block17;
                                if (bl3) break block18;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl3 = bl2;
                            if (n10 == 0) break block17;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (bl3) break block15;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl3 = true;
                break block17;
            }
            bl3 = false;
        }
        return bl3;
    }

    private static final boolean o(Entity entity) {
        boolean bl2;
        block8: {
            block7: {
                int n10;
                block6: {
                    long l10 = a ^ 0x37005627B02DL;
                    long cfr_ignored_0 = 0x7EC74DE60B7EC31FL ^ l10;
                    Intrinsics.checkNotNullParameter(entity, "it");
                    n10 = 0;
                    try {
                        try {
                            bl2 = entity.isSpectator();
                            if (n10 != 0) break block6;
                            if (bl2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = entity.canHit();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (n10 != 0) break block8;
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

    private static final boolean C(Entity entity) {
        boolean bl2;
        block2: {
            block3: {
                long l10 = a ^ 0x219C434F112DL;
                long cfr_ignored_0 = 0x4625CF6A9EF4DBAFL ^ l10;
                Intrinsics.checkNotNullParameter(entity, "it");
                int n10 = 0;
                try {
                    bl2 = entity.isSpectator();
                    if (n10 != 0) break block2;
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
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                MovementEngine.a = KeyCombiner.a(5027626251710897574L, 2399695268485356754L, MethodHandles.lookup().lookupClass()).a(112116914750143L);
                                var31 = MovementEngine.a ^ 123482638376477L;
                                MovementEngine.e = new HashMap<K, V>(13);
                                ReflectionInterop.a("A", (int)37, (long)-5697400976872881941L, (long)var31);
                                var22Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                                Proxy = new byte[8];
                                ShaderManager = Proxy;
                                Proxy[0] = (byte)(var31 >>> 56);
                                for (var23_2 = 1; var23_2 < 8; ++var23_2) {
                                    ShaderManager = ShaderManager;
                                    ShaderManager[var23_2] = (byte)(var31 << var23_2 * 8 >>> 56);
                                }
                                var22Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                                var29_3 = new String[25];
                                var27_4 = 0;
                                var26_5 = "U\u008f\u0014\u0092\u0097\u0015\u00ce\u00a8\u0000/\u0017\u0086\u00f41\u0001\u008c(|\u00de\u00ed\u00ce-\u00b3\u0093^\u00ff\u00cc\u00c4=k\u0092s\u0095*\u008dz\u00d5Io&p\u0087A\u00b4Y\u00d3\u0098\u00b3\u00e4\rHq\u00bd\u00dbC\u00b7\u0017\u0088f5\u001b,j\u001cL\u00f9\u0002Q\u00fc\u00d3#\u00ec\u00e7\u000e\u0080?8\u00d43\u0010\u008cl\u0099Lt\u000f}{\u0096\u007f\u00dc\u0086\u00e6\u008ax\u00da\u00ff\u00d3\u00cd\u00d0\u00cd[\u00d4Y\u00f1\u0082\u00eb\u00d0P\u00ec+8.mN\u00a6\u00b9\u00c5\u00da\u00ce\u00b2\u00f0\r>K\u00c4c4nD\u00990h\u0013\u00ec\u00c2li\u008eZpByAA\u00c5\u00ce7\u00dd\u00bf\u009e\u00ed\u00ba\u00d1\u00ae\u00d63\u00fa{\u001e\u0089\u00c1'\u009a\u00be\u00a7<& '\u00ba\u00e0\u00ca\u0087\u0084Sp$\u001a\u009b\u009d&\u00e2/\u0007\u0095\u00f6\u00ef\u00e8\u0090\u00df\u00b7R\u0085\u0018\u00b4;\u001f\u0014\u001f?\u00eb\u00fc\u00fc\u00f6Mom\u00b7\t\u0088!.WatermarkWidget\bntE\u00d2\u0010\u00e01\u0001\u0090\u00a5\u0095.\u0005b\u009e\u0090BJ\r\u00a1\u00fd\u0010}\u0006\u00c7\u00dc{\u00d3\u00ca\u001f\u0086c\u00f9\u00da\u0087\u00dd\u009e\u0013 \u00dd\u00c3R\"\u00c5yt{\u008f\u00af=\u0091\u00fd\u00c62\u00c3\u0007\u00ca\u00f1\u00f7!\u00e5\u001d\u00e35\u00c5\u00b9\u00bd\u00afq\u00b2\u00d2 \u0014\u00c6\u00b6\u00b8\u0092\u00f4Sa|\u0006sy.v\u009a\u00ea\u00f5\u00fb\u00b2p\u0099\u00cc\u0091\u00ce\u00e1\u0083\u00b2\u00da\u00af\u00ca[\u001c \u00f2\u00c8\u00a2\u00db,N\u00f9\u0089\u001c\u00dc&\t\u0092J\u001e\u00f7\u00fd\u0082\u0081\u00e0\u00fd\u00f8\u00fe\u00ce\u00a8\u000b~r\u0019\u008e$\u00c6 \u00d0\u009c;\u00bd\u00eeM@\u00cf\u0003@\u0006p\u00b8gP7\u00a42e\u00a3\u0006(q\u00dbiR0\u00ad\u00dd[\u0010\u0083\u0090\u00fb\u00b9r:E\u00d1\u0084*=\u00b8y7\u00db\u00d2m7kt\u009fv\u00b1\u00c2\u0000qJ\u00f7e%\u00df\u00eb8\u00f2\u00b1h~'\u00e9\u00054T\u00b7\u0089A\u00bfq\u00b5\u0080\u00e4\u00ac$\u00de\u0000\u00fe)\u00cb7g\u00ec\u00bb\u00f5\u00a3\u0097\u00a9\u0099{\u0093O\u0091\u00f9\u0013\"\u00c9\u00a6\u0017\b\u00d0S\u00d1\u0086s\u00c1\u00aa'Q7>\u008em\u00f20\b>.\u0004T\u0000\u00a6(T\u00bb\u00a2AsE2\u008c\u00d4\u00f02\u009a\u00d8\u00fa\u0007p\u001a\u0018n\u008f\"(\u00bfC\u001b%\u0018\u00e3\u00f4@{7\u00cf\u00057H\u00da\u0099\u009f\u00b1D\u00f3\u0082\u00d2`\u00e1 D\u009efi\u00f6\u00e7FE\u00f8Dx\u00c2Gm6\u00ee\u00adN1\u00e1\u0012+\u00b06\u00c8Kf7\u0096\u001f\u00cbF\u0018h\u009a\u00c8\u00b88\u00ba\u008e\u001a=\u001f\u00c6LVh\u00e9r3o\u00d4\u000e\\\u00a6\u0017\u00d6(t.\u0080\r^|\u00d8\u0007\u00d4\u00b4\u00ed,\u00b4\u00b6l8\u00c3Zc\u0019FJ\u00f3\u0089\u008e\\\u0088\u0012\u00fc\u00c5u@\u0006*\u00a1\u001a\u0014\u00c0\u00eb\u0011\u0018\u00a2\u0015\u00a5\u00d8+s\u00a0Y}\u00b5\u0010\u00bf\u0081s\u0086Z:\u00fc\u00d1\u00f6?\u000f\u00d2\u00c9\u0010_{<Gb\u001cKQ\u0007\u00c2gt\u0097\u0000\r\u00b0\u0080\u0091I\u0086\u00e8-\u00cbV_J\u00f4N\u00a4\u0015\u0085\u00b9\u00d4\u00e0\u00c5i\u00ab\u00f9n{\u0011\u000e\u00f1J\u00b8\u00c66<\u00afK\u00dd\u00e0\u000e\u009fgK=\u00f8\f\u00e0f\u00d1\u00d4-\u00f3?c\u00c3y\u00f9\u00cf\u00ec\u00a2\u0099l:~\u00e8\u00f21\u0003\u008b\u00b7\u00c6\u00a8\u00f1&q\u0015\u009d\u0012\u0012\u00eb\u007fO\u00ee\u0019\u00ea\u00a8\r\u001e\u0085\u00c4z\u00d1U\u00fe?3:d+\u0017\u0015\u00ca\u009e\u00bc\u00f1:\u00ae\u0084O0AJ\u00ec;\u00ad\u00c15\u0017\u00cf=\u0002\u00b6%\u00a5\u00f0W]|A7i\u00a2\u00181\u00d6\u00b3\u00c7\u001c%\u00a6#\u00db\u00d7\u00a5e_\u00f2\u00f5\u0013]\u00eb2\u00cc[\u0089\u00dc\u000b(\u000b\u0085\u00c0\u0007eP\u0007MD6\u00a6zR\u0011\u00d9$A9\u0092\u00e8\u00a6/\u000b\u00f0\u0007\u00b7#U9q\u00ac\u00cb\u008do*p\u00ca\\\u0089\u00bf(\u001a?\u0082\u0088\u008e\u008f\u00f5\u00b7P|\u00ad,\u00aaZ\u00b1,\u009d}\u00f2\u0092\u0095\u00e1\u0099\u008d\u0086\u00ed\u0012\\\u0007_\u00b1\"\u008f\u008aV\u00ae\u00a4\u00d1\u00fb\u001d\u0010,\u008f~p\u0090\u0006\u00fbY\u00cc\u001aS\u00ae\u001e\u00c3\u00e30\u0098\u0013\u00ee\u000f\u0016\u0090\u00a8\u008b\u00c6\u00db\u00dep\u00a0\u00b3NY\u00b1j\u00b4\u00da\u00af+\u009e\u001c\u0017\u00de\u00c5\u00a5\u008a\u00c2z\u00d5\u0082A\u0012z(\u00e9^\u00d9\u00c6\u00ae\u00de\u00df\u001eFjuY\u00e5\u000b.\u00fd\u0084\u00ceX\u00bb^\u00fd\u001b\u00f5\"\u00a1\u00824Q\u0087i\u00aa\u001d\u0018\u00abF\u0091\u0086\u00b7+\u00d0\r\u00a8\u00f5\u00bd\u0007\u0002d\u00c3\u00bb\u00a2%\u00ac\b\u00cdUT*\u00de6\u001d\u0095\u00a3'\u00e3l\u00ce\u00b7\u0016D\u0006\u00cb\u00ced\u008a\u00d9\u00c9m\u00d3\u00c3\u0006\u00d1\u0013\u00f4%\u008eO)n\u00ad\u00f9\n=3]\u0093\u0090p\u00f4\u00985\u007f\u008c\u0011\u009b&\u00a68\u00be\u0082\u00b6\u00bf\u00dc$t\u0002\u0018\u00c9u\u00d9\u00ee\u00df:\u00a04HHh\u001c$\u00b16\u00e1\u0007\u00ab\u001c%#\u0092Y\u0098";
                                var28_6 = "U\u008f\u0014\u0092\u0097\u0015\u00ce\u00a8\u0000/\u0017\u0086\u00f41\u0001\u008c(|\u00de\u00ed\u00ce-\u00b3\u0093^\u00ff\u00cc\u00c4=k\u0092s\u0095*\u008dz\u00d5Io&p\u0087A\u00b4Y\u00d3\u0098\u00b3\u00e4\rHq\u00bd\u00dbC\u00b7\u0017\u0088f5\u001b,j\u001cL\u00f9\u0002Q\u00fc\u00d3#\u00ec\u00e7\u000e\u0080?8\u00d43\u0010\u008cl\u0099Lt\u000f}{\u0096\u007f\u00dc\u0086\u00e6\u008ax\u00da\u00ff\u00d3\u00cd\u00d0\u00cd[\u00d4Y\u00f1\u0082\u00eb\u00d0P\u00ec+8.mN\u00a6\u00b9\u00c5\u00da\u00ce\u00b2\u00f0\r>K\u00c4c4nD\u00990h\u0013\u00ec\u00c2li\u008eZpByAA\u00c5\u00ce7\u00dd\u00bf\u009e\u00ed\u00ba\u00d1\u00ae\u00d63\u00fa{\u001e\u0089\u00c1'\u009a\u00be\u00a7<& '\u00ba\u00e0\u00ca\u0087\u0084Sp$\u001a\u009b\u009d&\u00e2/\u0007\u0095\u00f6\u00ef\u00e8\u0090\u00df\u00b7R\u0085\u0018\u00b4;\u001f\u0014\u001f?\u00eb\u00fc\u00fc\u00f6Mom\u00b7\t\u0088!.WatermarkWidget\bntE\u00d2\u0010\u00e01\u0001\u0090\u00a5\u0095.\u0005b\u009e\u0090BJ\r\u00a1\u00fd\u0010}\u0006\u00c7\u00dc{\u00d3\u00ca\u001f\u0086c\u00f9\u00da\u0087\u00dd\u009e\u0013 \u00dd\u00c3R\"\u00c5yt{\u008f\u00af=\u0091\u00fd\u00c62\u00c3\u0007\u00ca\u00f1\u00f7!\u00e5\u001d\u00e35\u00c5\u00b9\u00bd\u00afq\u00b2\u00d2 \u0014\u00c6\u00b6\u00b8\u0092\u00f4Sa|\u0006sy.v\u009a\u00ea\u00f5\u00fb\u00b2p\u0099\u00cc\u0091\u00ce\u00e1\u0083\u00b2\u00da\u00af\u00ca[\u001c \u00f2\u00c8\u00a2\u00db,N\u00f9\u0089\u001c\u00dc&\t\u0092J\u001e\u00f7\u00fd\u0082\u0081\u00e0\u00fd\u00f8\u00fe\u00ce\u00a8\u000b~r\u0019\u008e$\u00c6 \u00d0\u009c;\u00bd\u00eeM@\u00cf\u0003@\u0006p\u00b8gP7\u00a42e\u00a3\u0006(q\u00dbiR0\u00ad\u00dd[\u0010\u0083\u0090\u00fb\u00b9r:E\u00d1\u0084*=\u00b8y7\u00db\u00d2m7kt\u009fv\u00b1\u00c2\u0000qJ\u00f7e%\u00df\u00eb8\u00f2\u00b1h~'\u00e9\u00054T\u00b7\u0089A\u00bfq\u00b5\u0080\u00e4\u00ac$\u00de\u0000\u00fe)\u00cb7g\u00ec\u00bb\u00f5\u00a3\u0097\u00a9\u0099{\u0093O\u0091\u00f9\u0013\"\u00c9\u00a6\u0017\b\u00d0S\u00d1\u0086s\u00c1\u00aa'Q7>\u008em\u00f20\b>.\u0004T\u0000\u00a6(T\u00bb\u00a2AsE2\u008c\u00d4\u00f02\u009a\u00d8\u00fa\u0007p\u001a\u0018n\u008f\"(\u00bfC\u001b%\u0018\u00e3\u00f4@{7\u00cf\u00057H\u00da\u0099\u009f\u00b1D\u00f3\u0082\u00d2`\u00e1 D\u009efi\u00f6\u00e7FE\u00f8Dx\u00c2Gm6\u00ee\u00adN1\u00e1\u0012+\u00b06\u00c8Kf7\u0096\u001f\u00cbF\u0018h\u009a\u00c8\u00b88\u00ba\u008e\u001a=\u001f\u00c6LVh\u00e9r3o\u00d4\u000e\\\u00a6\u0017\u00d6(t.\u0080\r^|\u00d8\u0007\u00d4\u00b4\u00ed,\u00b4\u00b6l8\u00c3Zc\u0019FJ\u00f3\u0089\u008e\\\u0088\u0012\u00fc\u00c5u@\u0006*\u00a1\u001a\u0014\u00c0\u00eb\u0011\u0018\u00a2\u0015\u00a5\u00d8+s\u00a0Y}\u00b5\u0010\u00bf\u0081s\u0086Z:\u00fc\u00d1\u00f6?\u000f\u00d2\u00c9\u0010_{<Gb\u001cKQ\u0007\u00c2gt\u0097\u0000\r\u00b0\u0080\u0091I\u0086\u00e8-\u00cbV_J\u00f4N\u00a4\u0015\u0085\u00b9\u00d4\u00e0\u00c5i\u00ab\u00f9n{\u0011\u000e\u00f1J\u00b8\u00c66<\u00afK\u00dd\u00e0\u000e\u009fgK=\u00f8\f\u00e0f\u00d1\u00d4-\u00f3?c\u00c3y\u00f9\u00cf\u00ec\u00a2\u0099l:~\u00e8\u00f21\u0003\u008b\u00b7\u00c6\u00a8\u00f1&q\u0015\u009d\u0012\u0012\u00eb\u007fO\u00ee\u0019\u00ea\u00a8\r\u001e\u0085\u00c4z\u00d1U\u00fe?3:d+\u0017\u0015\u00ca\u009e\u00bc\u00f1:\u00ae\u0084O0AJ\u00ec;\u00ad\u00c15\u0017\u00cf=\u0002\u00b6%\u00a5\u00f0W]|A7i\u00a2\u00181\u00d6\u00b3\u00c7\u001c%\u00a6#\u00db\u00d7\u00a5e_\u00f2\u00f5\u0013]\u00eb2\u00cc[\u0089\u00dc\u000b(\u000b\u0085\u00c0\u0007eP\u0007MD6\u00a6zR\u0011\u00d9$A9\u0092\u00e8\u00a6/\u000b\u00f0\u0007\u00b7#U9q\u00ac\u00cb\u008do*p\u00ca\\\u0089\u00bf(\u001a?\u0082\u0088\u008e\u008f\u00f5\u00b7P|\u00ad,\u00aaZ\u00b1,\u009d}\u00f2\u0092\u0095\u00e1\u0099\u008d\u0086\u00ed\u0012\\\u0007_\u00b1\"\u008f\u008aV\u00ae\u00a4\u00d1\u00fb\u001d\u0010,\u008f~p\u0090\u0006\u00fbY\u00cc\u001aS\u00ae\u001e\u00c3\u00e30\u0098\u0013\u00ee\u000f\u0016\u0090\u00a8\u008b\u00c6\u00db\u00dep\u00a0\u00b3NY\u00b1j\u00b4\u00da\u00af+\u009e\u001c\u0017\u00de\u00c5\u00a5\u008a\u00c2z\u00d5\u0082A\u0012z(\u00e9^\u00d9\u00c6\u00ae\u00de\u00df\u001eFjuY\u00e5\u000b.\u00fd\u0084\u00ceX\u00bb^\u00fd\u001b\u00f5\"\u00a1\u00824Q\u0087i\u00aa\u001d\u0018\u00abF\u0091\u0086\u00b7+\u00d0\r\u00a8\u00f5\u00bd\u0007\u0002d\u00c3\u00bb\u00a2%\u00ac\b\u00cdUT*\u00de6\u001d\u0095\u00a3'\u00e3l\u00ce\u00b7\u0016D\u0006\u00cb\u00ced\u008a\u00d9\u00c9m\u00d3\u00c3\u0006\u00d1\u0013\u00f4%\u008eO)n\u00ad\u00f9\n=3]\u0093\u0090p\u00f4\u00985\u007f\u008c\u0011\u009b&\u00a68\u00be\u0082\u00b6\u00bf\u00dc$t\u0002\u0018\u00c9u\u00d9\u00ee\u00df:\u00a04HHh\u001c$\u00b16\u00e1\u0007\u00ab\u001c%#\u0092Y\u0098".length();
                                var25_7 = 16;
                                var24_8 = -1;
lbl21:
                                // WatermarkWidget sources

                                while (true) {
                                    Internal36 = ++var24_8;
                                    ReflectionUtil156 = var26_5.substring(Internal36, Internal36 + var25_7);
                                    EnumHolder136 = -1;
                                    break block21;
                                    break;
                                }
lbl26:
                                // 1 sources

                                while (true) {
                                    var29_3[var27_4++] = MovementEngine.a(var30_9).intern();
                                    if ((var24_8 += var25_7) < var28_6) {
                                        var25_7 = var26_5.charAt(var24_8);
                                        ** continue;
                                    }
                                    var26_5 = "\u00eaH&\b\u0011\u00a6X\u00c9\u0091'p\"\u00e6h\u00ef\u00c3\u0012!\u00d9\u001c&B\u0002~\u00c7\MainhandTotem\u00a2#\u00a3\u0089\u000b\u00920\f/\u00d4Mf\u00ea\u009e\u00a3t|\u00f9\t~\u0012X\u00a6r\u0095\u000b\u009c@\u00e1 \u0017\u00f7\u00c1\u009don[\u00ee\u00df\u00aeZ\u00daR\u00b0d\u00a3NF6\u001f\u00ecX\u00d9'\u00f1\u00d9u\u0089\u0016\u00f2:\u00aa";
                                    var28_6 = "\u00eaH&\b\u0011\u00a6X\u00c9\u0091'p\"\u00e6h\u00ef\u00c3\u0012!\u00d9\u001c&B\u0002~\u00c7\MainhandTotem\u00a2#\u00a3\u0089\u000b\u00920\f/\u00d4Mf\u00ea\u009e\u00a3t|\u00f9\t~\u0012X\u00a6r\u0095\u000b\u009c@\u00e1 \u0017\u00f7\u00c1\u009don[\u00ee\u00df\u00aeZ\u00daR\u00b0d\u00a3NF6\u001f\u00ecX\u00d9'\u00f1\u00d9u\u0089\u0016\u00f2:\u00aa".length();
                                    var25_7 = 56;
                                    var24_8 = -1;
lbl35:
                                    // WatermarkWidget sources

                                    while (true) {
                                        EnumHolder137 = ++var24_8;
                                        ReflectionUtil156 = var26_5.substring(EnumHolder137, EnumHolder137 + var25_7);
                                        EnumHolder136 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl40:
                                // 1 sources

                                while (true) {
                                    var29_3[var27_4++] = MovementEngine.a(var30_9).intern();
                                    if ((var24_8 += var25_7) < var28_6) {
                                        var25_7 = var26_5.charAt(var24_8);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_9 = var22Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                            switch (EnumHolder136) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl52:
                                // 1 sources

                                ** continue;
                            }
                        }
                        MovementEngine.c = var29_3;
                        MovementEngine.d = new String[25];
                        MovementEngine.i = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                        RenderUtil08 = new byte[8];
                        ItemUtil10 = RenderUtil08;
                        RenderUtil08[0] = (byte)(var31 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            ItemUtil10 = ItemUtil10;
                            ItemUtil10[var12_11] = (byte)(var31 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[8];
                        var14_13 = 0;
                        var15_14 = "9\u00d32\u00e3\u00bf\u00b4\u00ed\u00ae\u00a4\u00e9\u001am\u0003\u00ed\u00ab\u00b9^z\u00aa\u00c4%\u00c3\u00f6\u0092\u0013\u008aO1g;CM\u00ea\u00d7\u008cy\u00eb\u00a0w\u0096J\u00f9\u00fa\u00e1e\u00fd\u00be\u0006";
                        var16_15 = "9\u00d32\u00e3\u00bf\u00b4\u00ed\u00ae\u00a4\u00e9\u001am\u0003\u00ed\u00ab\u00b9^z\u00aa\u00c4%\u00c3\u00f6\u0092\u0013\u008aO1g;CM\u00ea\u00d7\u008cy\u00eb\u00a0w\u0096J\u00f9\u00fa\u00e1e\u00fd\u00be\u0006".length();
                        var13_16 = 0;
                        while (true) {
                            var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                            v10 = var17_12;
                            v11 = var14_13++;
                            v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[WatermarkWidget] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                            v13 = -1;
                            break block23;
                            break;
                        }
lbl79:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "18\u007f\u0015\u00a1b\u00bb\u00f4\u00a5;O\u0089ty\u0083\u009e";
                            var16_15 = "18\u007f\u0015\u00a1b\u00bb\u00f4\u00a5;O\u0089ty\u0083\u009e".length();
                            var13_16 = 0;
                            while (true) {
                                var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                                v10 = var17_12;
                                v11 = var14_13++;
                                v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[WatermarkWidget] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                                v13 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl92:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_18 = v12;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    v14 = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[WatermarkWidget] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
                    switch (v13) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl105:
                        // 1 sources

                        ** continue;
                    }
                }
                MovementEngine.f = var17_12;
                MovementEngine.g = new Integer[8];
                MovementEngine.n = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v15 = SecretKeyFactory.getInstance("DES");
                v16 = new byte[8];
                v17 = v16;
                v16[0] = (byte)(var31 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v17 = v17;
                    v17[var1_21] = (byte)(var31 << var1_21 * 8 >>> 56);
                }
                var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[3];
                var3_23 = 0;
                var4_24 = "\u00c1\u00dc\n\u009e~\u0086\u00ea\u0019L\u0084A\u00be\u0016\u008e\u00cb\u0006\"\u00fd\u00fe\u00d7;\u0002 e";
                var5_25 = "\u00c1\u00dc\n\u009e~\u0086\u00ea\u0019L\u0084A\u00be\u0016\u008e\u00cb\u0006\"\u00fd\u00fe\u00d7;\u0002 e".length();
                var2_26 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl127:
                // 1 sources

                while (true) {
                    var6_22[v18] = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[WatermarkWidget] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
                    if (var2_26 < var5_25) ** continue;
                    break block26;
                    break;
                }
            }
            var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
            v18 = var3_23++;
            var8_28 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            ** while (true)
        }
        MovementEngine.j = var6_22;
        MovementEngine.k = new Long[3];
        MovementEngine.v = new MovementEngine();
        8916925267918447085L ^ var31;
        MovementEngine.t = -1L;
        1135670871803558067L ^ var31;
        MovementEngine.W = -1L;
        1135670871803558067L ^ var31;
        MovementEngine.A = -1L;
    }

    public static void v(int n10) {
        m = n10;
    }

    public static int D() {
        return m;
    }

    public static int H() {
        int n10 = MovementEngine.D();
        try {
            if (n10 == 0) {
                return 101;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw MovementEngine.a(numberFormatException);
        }
        return 0;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xBE4;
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
                throw new RuntimeException("su/catlean/MovementEngine", exception);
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
            MovementEngine.d[n11] = MovementEngine.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MovementEngine.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MovementEngine" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6EB0;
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
                throw new RuntimeException("su/catlean/MovementEngine", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            MovementEngine.g[n11] = n12;
        }
        return g[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = MovementEngine.b(n10, l10);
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
            throw new RuntimeException("su/catlean/MovementEngine" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2FE;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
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
                throw new RuntimeException("su/catlean/MovementEngine", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            MovementEngine.k[n11] = l13;
        }
        return k[n11];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = MovementEngine.c(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/MovementEngine" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MovementEngine.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MovementEngine.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(MovementEngine.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

