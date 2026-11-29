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

import com.mojang.authlib.GameProfile;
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
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.CrystalDamageCalc;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil131;
import su.catlean.Mc;
import su.catlean.LambdaFn37;
import su.catlean.LambdaFn39;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn42;

public final class FakePlayer
extends ModuleBase {
    @NotNull
    public static final FakePlayer i;
    static final KProperty[] s;
    @NotNull
    private static final LambdaFn39 w;
    @NotNull
    private static final LambdaFn39 t;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final LambdaFn37 o;
    @Nullable
    private static OtherClientPlayerEntity J;
    @NotNull
    private static final List R;
    private static int g;
    private static boolean e;
    private static boolean d;
    private static final long b;
    private static final String[] c;
    private static final String[] f;
    private static final Map k;
    private static final long[] l;
    private static final Integer[] m;
    private static final Map n;

    private FakePlayer(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x512C8FC7B47BL;
        long cfr_ignored_0 = 0x36F06F0BAFF77ABL ^ l10;
        super(l11, "fake-player", CategoryRegistry.m(), null, 4, null);
    }

    private final LambdaFn42 W(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x3ADF6E9A53F8L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (LambdaFn42)w.k((short)n11, this, s[0], (short)n12, n13);
    }

    private final LambdaFn42 K(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x3B76B4513707L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (LambdaFn42)t.k((short)n10, this, s[1], (short)n11, n12);
    }

    private final boolean j(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xD1DA9120ABEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)v.k((short)n10, this, s[WatermarkWidget], (short)n11, n12);
    }

    private final String e(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ b;
        long l12 = l11 ^ 0x54D428D9858L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return (String)o.k((short)n11, this, s[3], (short)n12, n13);
    }

    @Nullable
    public final OtherClientPlayerEntity Q() {
        return J;
    }

    public final void Y(@Nullable OtherClientPlayerEntity otherClientPlayerEntity) {
        J = otherClientPlayerEntity;
    }

    @Override
    public void n(long l10) {
        block14: {
            boolean bl2;
            int n10;
            int n11;
            int n12;
            block15: {
                CallSite callSite;
                long l11;
                long l12;
                block12: {
                    long l13;
                    int n13;
                    block13: {
                        long l14 = l10;
                        long l15 = l14 ^ 0x3D90515DE425L;
                        n12 = (int)(l15 >>> 48);
                        n11 = (int)(l15 << 16 >>> 32);
                        n10 = (int)(l15 << 48 >>> 48);
                        long l16 = l14 ^ 0x15DE2DF82D81L;
                        n13 = (int)(l16 >>> 32);
                        l13 = l16 << 32 >>> 32;
                        l12 = l14 ^ 0x5D8B83D8A190L;
                        long l17 = l14 ^ 0x7F190925D143L;
                        int n14 = (int)(l17 >>> 48);
                        int n15 = (int)(l17 << 16 >>> 48);
                        int n16 = (int)(l17 << 32 >>> 32);
                        l11 = l14 ^ 0x1D8EC667BF67L;
                        callSite = ReflectionInterop.a("A", (long)-6724807565151459236L, (long)l10);
                        try {
                            try {
                                if (callSite == null) break block12;
                                if (Mc.H((short)((short)n14), (short)((short)n15), (int)n16).player != null) break block13;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    OtherClientPlayerEntity otherClientPlayerEntity = J = new OtherClientPlayerEntity(Mc.i((char)n12, n11, (short)n10), new GameProfile(UUID.fromString((String)((Object)FakePlayer.b("e", (int)24889, (long)(0xECBE7CA18087AE0L ^ l10)))), this.e(n13, l13)));
                    Intrinsics.checkNotNull(otherClientPlayerEntity);
                    otherClientPlayerEntity.copyPositionAndRotation((Entity)Mc.f(l12));
                }
                try {
                    if (l10 <= 0L) break block14;
                    bl2 = this.j(l11);
                    if (callSite == null) break block14;
                    if (!bl2) break block15;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                OtherClientPlayerEntity otherClientPlayerEntity = J;
                Intrinsics.checkNotNull(otherClientPlayerEntity);
                otherClientPlayerEntity.setStackInHand(Hand.MAIN_HAND, Mc.f(l12).getMainHandStack().copy());
                OtherClientPlayerEntity otherClientPlayerEntity2 = J;
                Intrinsics.checkNotNull(otherClientPlayerEntity2);
                otherClientPlayerEntity2.setStackInHand(Hand.OFF_HAND, Mc.f(l12).getOffHandStack().copy());
                int n17 = 4;
                int n18 = 0;
                block8: while (n18 < n17) {
                    int n19 = n18++;
                    boolean bl3 = false;
                    try {
                        OtherClientPlayerEntity otherClientPlayerEntity3 = J;
                        Intrinsics.checkNotNull(otherClientPlayerEntity3);
                        otherClientPlayerEntity3.getInventory().setStack((int)(FakePlayer.c("h", (int)11427, (long)(0x483EBE8DE0CFFDC8L ^ l10)) + n19), Mc.f(l12).getInventory().getStack((int)(FakePlayer.c("h", (int)11427, (long)(0x483EBE8DE0CFFDC8L ^ l10)) + n19)).copy());
                        do {
                            CallSite callSite2 = callSite;
                            if (l10 >= 0L) {
                                if (callSite2 == null) break block14;
                                callSite2 = callSite;
                            }
                            if (callSite2 != null) continue block8;
                        } while (l10 <= 0L);
                        break;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                OtherClientPlayerEntity otherClientPlayerEntity4 = J;
                Intrinsics.checkNotNull(otherClientPlayerEntity4);
                otherClientPlayerEntity4.getAttributes().setFrom(Mc.f(l12).getAttributes());
            }
            ClientWorld clientWorld = Mc.i((char)n12, n11, (short)n10);
            OtherClientPlayerEntity otherClientPlayerEntity = J;
            Intrinsics.checkNotNull(otherClientPlayerEntity);
            clientWorld.addEntity((Entity)otherClientPlayerEntity);
            OtherClientPlayerEntity otherClientPlayerEntity5 = J;
            Intrinsics.checkNotNull(otherClientPlayerEntity5);
            otherClientPlayerEntity5.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, (int)FakePlayer.c("h", (int)21110, (long)(0x531A0ED1837B0319L ^ l10)), WatermarkWidget));
            OtherClientPlayerEntity otherClientPlayerEntity6 = J;
            Intrinsics.checkNotNull(otherClientPlayerEntity6);
            otherClientPlayerEntity6.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, (int)FakePlayer.c("h", (int)7673, (long)(0x7323D8A51E27CC91L ^ l10)), 4));
            OtherClientPlayerEntity otherClientPlayerEntity7 = J;
            Intrinsics.checkNotNull(otherClientPlayerEntity7);
            bl2 = otherClientPlayerEntity7.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, (int)FakePlayer.c("h", (int)7673, (long)(0x7323D8A51E27CC91L ^ l10)), 1));
        }
    }

    @Flow
    private final void U(ReceivePacket receivePacket) {
        block11: {
            int n10;
            OtherClientPlayerEntity otherClientPlayerEntity;
            long l10;
            block13: {
                OtherClientPlayerEntity otherClientPlayerEntity2;
                String string;
                long l11;
                int n11;
                int n12;
                int n13;
                block12: {
                    long l12 = l10 = b ^ 0x16B0B5EC6707L;
                    long l13 = l12 ^ 0x943A6F2C426L;
                    n13 = (int)(l13 >>> 48);
                    n12 = (int)(l13 << 16 >>> 32);
                    n11 = (int)(l13 << 48 >>> 48);
                    l11 = l12 ^ 0x4D12719DE8B0L;
                    otherClientPlayerEntity = J;
                    string = "[Ljava.lang.String;@6ccac6f4";
                    boolean bl2 = false;
                    try {
                        try {
                            try {
                                if (string == null || !(receivePacket.getPacket() instanceof ExplosionS2CPacket)) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            otherClientPlayerEntity2 = otherClientPlayerEntity;
                            if (string == null) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        if (otherClientPlayerEntity2 == null) break block11;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    otherClientPlayerEntity2 = otherClientPlayerEntity;
                }
                try {
                    n10 = otherClientPlayerEntity2.hurtTime;
                    if (string == null) break block13;
                    if (n10 != 0) break block11;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                otherClientPlayerEntity.onDamaged(Mc.i((char)n13, n12, (short)n11).getDamageSources().generic());
                float f10 = otherClientPlayerEntity.getHealth();
                float f11 = otherClientPlayerEntity.getAbsorptionAmount();
                Vec3d vec3d = ((ExplosionS2CPacket)receivePacket.getPacket()).center();
                long cfr_ignored_0 = 0x27A51C9DD94F03BAL ^ l10;
                Intrinsics.checkNotNullExpressionValue(vec3d, "center(...)");
                long cfr_ignoredFixall = 0x29C870CD5BF72941L ^ l10;
                Object var9_10 = null;
                int n14 = 60;
                boolean bl3 = false;
                List list = null;
                boolean bl4 = false;
                int n15 = 0;
                PlayerEntity playerEntity = (PlayerEntity)otherClientPlayerEntity;
                Vec3d vec3d2 = vec3d;
                try {
                    otherClientPlayerEntity.setHealth(f10 + (f11 - CrystalDamageCalc.X(CrystalDamageCalc.O, l11, vec3d2, playerEntity, n15, bl4, list, bl3, n14, var9_10)));
                    if (string == null) break block11;
                    n10 = otherClientPlayerEntity.isDead() ? 1 : 0;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            if (n10 != 0) {
                otherClientPlayerEntity.setHealth(10.0f);
                OtherClientPlayerEntity otherClientPlayerEntity3 = J;
                Intrinsics.checkNotNull(otherClientPlayerEntity3);
                long cfr_ignored_2 = 0x2CD5BC36BAF77D56L ^ l10;
                EntityStatusS2CPacket entityStatusS2CPacket = new EntityStatusS2CPacket((Entity)otherClientPlayerEntity3, 35);
                new ReceivePacket((Packet)entityStatusS2CPacket).call();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void k(PreSyncEvent var1Fixall) {
        block49: {
            block48: {
                block47: {
                    block42: {
                        block46: {
                            block45: {
                                block43: {
                                    block44: {
                                        block40: {
                                            block41: {
                                                block38: {
                                                    block39: {
                                                        block37: {
                                                            block36: {
                                                                block35: {
                                                                    EnumHolder135 = var2_2 = FakePlayer.b ^ 107631843648391L;
                                                                    Proxy = EnumHolder135 ^ 57240074424405L;
                                                                    var4_3 = (int)(Proxy >>> 32);
                                                                    var5_4 = (int)(Proxy << 32 >>> 40);
                                                                    var6_5 = (int)(Proxy << 56 >>> 56);
                                                                    var7_6 = EnumHolder135 ^ 33033605694739L;
                                                                    var9_7 = EnumHolder135 ^ 43455629412865L;
                                                                    var11_8 = "[Ljava.lang.String;@6ccac6f4";
                                                                    try {
                                                                        try {
                                                                            ShaderManager = FakePlayer.e;
                                                                            if (var11_8 == null) break block35;
                                                                            if (!ShaderManager) break block36;
                                                                        }
                                                                        catch (NumberFormatException Internal36) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        ShaderManager = FakePlayer.R.add(new ReflectionUtil131(Mc.f(var7_6).getX(), Mc.f(var7_6).getY(), Mc.f(var7_6).getZ(), Mc.f(var7_6).getYaw(), Mc.f(var7_6).getPitch()));
                                                                    }
                                                                    catch (NumberFormatException ReflectionUtil156) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                return;
                                                            }
                                                            try {
                                                                try {
                                                                    EnumHolder136 = FakePlayer.J;
                                                                    if (var11_8 == null) break block37;
                                                                    if (EnumHolder136 != null) {
                                                                    }
                                                                    ** GOTO lbl195
                                                                }
                                                                catch (NumberFormatException EnumHolder137) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                ReflectionUtil157 = FakePlayer.J;
                                                                EnumHolder136 = ReflectionUtil157;
                                                                Intrinsics.checkNotNull(ReflectionUtil157);
                                                            }
                                                            catch (NumberFormatException RenderUtil08) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            6845370917835616712L ^ var2_2;
                                                            ItemUtil10 = EnumHolder136.age % 8;
                                                            if (var11_8 == null) break block38;
                                                            if (ItemUtil10 != 0) break block39;
                                                        }
                                                        catch (NumberFormatException v10) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v11 = FakePlayer.J;
                                                        Intrinsics.checkNotNull(v11);
                                                        var12_9 = v11;
                                                        var12_9.setHealth(var12_9.getHealth() + 0.5f);
                                                    }
                                                    v12 = FakePlayer.J;
                                                    Intrinsics.checkNotNull(v12);
                                                    cfr_temp_0 = this.W(var9_7, (Entity)v12).squaredDistanceTo(this.W(var9_7, (Entity)Mc.f(var7_6))) - 400.0;
                                                    ItemUtil10 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                }
                                                try {
                                                    try {
                                                        if (var11_8 == null) break block40;
                                                        if (ItemUtil10 <= 0) break block41;
                                                    }
                                                    catch (NumberFormatException v13) {
                                                        throw new NumberFormatException();
                                                    }
                                                    this.l(var4_3, var5_4, (byte)var6_5);
                                                    return;
                                                }
                                                catch (NumberFormatException v14) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            ItemUtil10 = (int)FakePlayer.d;
                                        }
                                        try {
                                            try {
                                                try {
                                                    if (var11_8 == null) break block42;
                                                    if (ItemUtil10 != 0) {
                                                    }
                                                    ** GOTO lbl162
                                                }
                                                catch (NumberFormatException v15) {
                                                    throw new NumberFormatException();
                                                }
                                                v16 = ((Collection)FakePlayer.R).isEmpty();
                                                if (var11_8 == null) break block43;
                                            }
                                            catch (NumberFormatException v17) {
                                                throw new NumberFormatException();
                                            }
                                            if (v16) break block44;
                                        }
                                        catch (NumberFormatException v18) {
                                            throw new NumberFormatException();
                                        }
                                        v16 = true;
                                        break block43;
                                    }
                                    v16 = false;
                                }
                                if (!v16) ** GOTO lbl162
                                var12_10 = FakePlayer.g;
                                try {
                                    try {
                                        v19 = FakePlayer.g = var12_10 + 1;
                                        if (var11_8 == null) break block45;
                                        if (v19 < FakePlayer.R.size()) break block46;
                                    }
                                    catch (NumberFormatException v20) {
                                        throw new NumberFormatException();
                                    }
                                    v19 = 0;
                                }
                                catch (NumberFormatException v21) {
                                    throw new NumberFormatException();
                                }
                            }
                            FakePlayer.g = v19;
                            return;
                        }
                        var12_11 = (ReflectionUtil131)FakePlayer.R.get(FakePlayer.g);
                        try {
                            v22 = FakePlayer.J;
                            Intrinsics.checkNotNull(v22);
                            v22.setYaw(var12_11.W());
                            v23 = FakePlayer.J;
                            Intrinsics.checkNotNull(v23);
                            v23.setPitch(var12_11.l());
                            Intrinsics.checkNotNull(FakePlayer.J);
                            FakePlayer.J.headYaw = var12_11.W();
                            v24 = FakePlayer.J;
                            Intrinsics.checkNotNull(v24);
                            v24.updateTrackedPosition(var12_11.M(), var12_11.K(), var12_11.x());
                            v25 = FakePlayer.J;
                            Intrinsics.checkNotNull(v25);
                            v25.updateTrackedPositionAndAngles(new Vec3d(var12_11.M(), var12_11.K(), var12_11.x()), var12_11.W(), var12_11.l());
                            if (var11_8 != null) break block47;
lbl162:
                            // 3 sources

                            ItemUtil10 = 0;
                        }
                        catch (NumberFormatException v26) {
                            throw new NumberFormatException();
                        }
                    }
                    FakePlayer.g = ItemUtil10;
                }
                try {
                    try {
                        v27 = FakePlayer.J;
                        v28 = v27;
                        Intrinsics.checkNotNull(v27);
                        if (var11_8 == null) break block48;
                        if (Intrinsics.areEqual(v28.getOffHandStack().getItem(), Items.TOTEM_OF_UNDYING)) break block49;
                    }
                    catch (NumberFormatException v29) {
                        throw new NumberFormatException();
                    }
                    v30 = FakePlayer.J;
                    v28 = v30;
                    Intrinsics.checkNotNull(v30);
                }
                catch (NumberFormatException v31) {
                    throw new NumberFormatException();
                }
            }
            try {
                v28.setStackInHand(Hand.OFF_HAND, new ItemStack((ItemConvertible)Items.TOTEM_OF_UNDYING));
                if (var11_8 != null) break block49;
lbl195:
                // WatermarkWidget sources

                this.l(var4_3, var5_4, (byte)var6_5);
            }
            catch (NumberFormatException v32) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public void a(long l10) {
        block2: {
            OtherClientPlayerEntity otherClientPlayerEntity;
            block3: {
                block4: {
                    CallSite callSite = ReflectionInterop.a("A", (long)4289393171719008630L, (long)l10);
                    try {
                        if (l10 < 0L) break block2;
                        otherClientPlayerEntity = J;
                        if (callSite == null) break block3;
                        if (otherClientPlayerEntity != null) break block4;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return;
                }
                OtherClientPlayerEntity otherClientPlayerEntity2 = J;
                Intrinsics.checkNotNull(otherClientPlayerEntity2);
                otherClientPlayerEntity2.setRemoved(Entity.RemovalReason.KILLED);
                OtherClientPlayerEntity otherClientPlayerEntity3 = J;
                otherClientPlayerEntity = otherClientPlayerEntity3;
                Intrinsics.checkNotNull(otherClientPlayerEntity3);
            }
            otherClientPlayerEntity.onRemoved();
            J = null;
            R.clear();
        }
    }

    private static final Unit V() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x7E8409020B92L;
                String string = "[Ljava.lang.String;@6ccac6f4";
                try {
                    bl2 = e;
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
        e = bl2;
        return Unit.INSTANCE;
    }

    private static final boolean d() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x7F698D7203EBL;
                String string = "[Ljava.lang.String;@6ccac6f4";
                try {
                    bl2 = d;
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

    private static final Unit G() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x544891FA09EFL;
                String string = "[Ljava.lang.String;@6ccac6f4";
                try {
                    bl2 = d;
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
        d = bl2;
        return Unit.INSTANCE;
    }

    private static final boolean R() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x6213DBFCA7FEL;
                String string = "[Ljava.lang.String;@6ccac6f4";
                try {
                    bl2 = e;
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
                        FakePlayer.b = KeyCombiner.a(-8915915506461567562L, 7033601232343596085L, MethodHandles.lookup().lookupClass()).a(123756429987190L);
                        EnumHolder135 = var20 = FakePlayer.b ^ 132743178713715L;
                        var22Fixall = EnumHolder135 ^ 139953821177204L;
                        var24_2 = EnumHolder135 ^ 45907205260583L;
                        var26_3 = EnumHolder135 ^ 63128159731277L;
                        Proxy = EnumHolder135 ^ 95948647190099L;
                        var28_4 = (int)(Proxy >>> 56);
                        var29_5 = (int)(Proxy << 8 >>> 32);
                        var30_6 = (int)(Proxy << 40 >>> 40);
                        FakePlayer.k = new HashMap<K, V>(13);
                        var11_7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_8 = 1; var12_8 < 8; ++var12_8) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_8] = (byte)(var20 << var12_8 * 8 >>> 56);
                        }
                        var11_7.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_9 = new String[16];
                        var16_10 = 0;
                        var15_11 = "\u00a9\u00b7q\u0010.\u00ca\u001fuK\u0013S\u0086\u00c1\u00c5\u00f0\u00929t\u00a9h?\r+\u00fea\u0097\u00aeE\u00e1\u00a3&\u00df\u0018\u0099\u0015.\u001c\u00d2\u00e3\u00ac\u0083g\u00f4\u0007\u00e2\u00f6\u00de\u0014\u00d0Np\u00d5\u009d\u00fd\u0096W' \u00a4\u00dd\u00b3#\u00eaZq \u00ff\u0089\u00cb\u00aa\u00d8m0\u009d\u00d6\u00de#h\u00c7\u00ed\u0004^\u00d3o\u0014\u00c9>\u009c\u00db\u0099\u0010!\u001f\u00f8\u00cb>\u00dc\u0096\u0003\u009b\u00b1\u0092r\u00e3CQl\u0010\u0015\u0082#.\u00be\u00b1\u00c8i\u0097[\u0098\u00f1\u00ad\u001d\u0095\u00a0(\PingSpoof^\u00da\f\u009ej\u00a0\u009eRYH\u0017P\u0001P\u00e1\u00f8\u008ch\"\u0096\u0019\u00b0\u0099\u008a\u00fd\u0096~\u0012\u00eeB\u00d8\u009b\u00c2\u0014\u00bf\u0097\u00d0\u00e50\u00b8\u0081#\u0097\u00e3G\u0084|Q*\u00e03\u00a8\u00a4\u0087\u008b\u001c\u001de\u0018\u00ce\u001d\u00a7\u00e0\u0097\u0005\u0012iR]\u0087iN\u00ebX\u0011h\u00dc\u00b7\u0013\u00af\u00cd\u00c0\u001d\u001b\u00aaRy\u0018\u00c5\u00a8\u00d5\u0083\u00fa\u00ef\u00a5\u00e3\u0019\u00f4\u008d3i-\u00e0z\u00bfBK\u0001BP2\u00c8\u0010\u00a4Cj?\u0019V.\u00d1;n\u00db\n\u00b6\u009e}\u00a2\u0010\u000b\u001f+N\u008d\u00e7e\u001bN\u00e2\u00f2L\u0003\f\u00bd\u00a50\u00063Z\u00fc\u00c1\u00a6n\u00a8\u00f4\r\u00e2\u00ee\u0086\u00e1\u00f1A&e\u00f7J\u001d\u00bb6sX\u0091J:\u00e7E\u0000\u0011&\u00f9\u00ec\u00a3l;7\u00af\u001a\u0097\u001b\u00dfS\f>\u00b5 @\u0001\bm.\u00f7\u00a2\u00d9Zs@,WatermarkWidget\u00a4q\u008b\u0084v\u00d4\u00a94^\u00f2\u00b9\u00de\u008a\u00e9\u00d1a\u00f7\"\u00bf@\u00e05\u00c6\u00c2P\u00aeM\u008d\u008dv3\u00c4\u00188H\u0087dE\u00cc\u0095x\u00e7\u00b6\u00f8\u00a0\u00adA\u00ee\u00bb\u00a9\u0014\u00f5\u000b\u00edSy\u0019sQ(W\u00d6\u00d8\u00bf\u00df\u00ff\u001e\u00d5\u00dd\r\u000205\u00ef\u008b\u009do;\u00b8Vg\u0015\u001d\u00ab@_\u008b\u00fe\u00db4\u0004\u0089FT\u008f\u00044\u001ch>\u0001:\u00df\u0080\u0097#y\u00cd;7\u00a5\u00b3\u001e\u00eds\u00b4~\u0018\u0090JF\u00b8\u00ab\u00a8T\u00fe\u00c3\u00a9\f\u00ca\u008b\u0094Q\b\u00f0\u00f4\u00c2\u00a9]\u00b2\u0088\n\u008c\u00b4\u00e1\u008c\u00ca~\u0006";
                        var17_12 = "\u00a9\u00b7q\u0010.\u00ca\u001fuK\u0013S\u0086\u00c1\u00c5\u00f0\u00929t\u00a9h?\r+\u00fea\u0097\u00aeE\u00e1\u00a3&\u00df\u0018\u0099\u0015.\u001c\u00d2\u00e3\u00ac\u0083g\u00f4\u0007\u00e2\u00f6\u00de\u0014\u00d0Np\u00d5\u009d\u00fd\u0096W' \u00a4\u00dd\u00b3#\u00eaZq \u00ff\u0089\u00cb\u00aa\u00d8m0\u009d\u00d6\u00de#h\u00c7\u00ed\u0004^\u00d3o\u0014\u00c9>\u009c\u00db\u0099\u0010!\u001f\u00f8\u00cb>\u00dc\u0096\u0003\u009b\u00b1\u0092r\u00e3CQl\u0010\u0015\u0082#.\u00be\u00b1\u00c8i\u0097[\u0098\u00f1\u00ad\u001d\u0095\u00a0(\PingSpoof^\u00da\f\u009ej\u00a0\u009eRYH\u0017P\u0001P\u00e1\u00f8\u008ch\"\u0096\u0019\u00b0\u0099\u008a\u00fd\u0096~\u0012\u00eeB\u00d8\u009b\u00c2\u0014\u00bf\u0097\u00d0\u00e50\u00b8\u0081#\u0097\u00e3G\u0084|Q*\u00e03\u00a8\u00a4\u0087\u008b\u001c\u001de\u0018\u00ce\u001d\u00a7\u00e0\u0097\u0005\u0012iR]\u0087iN\u00ebX\u0011h\u00dc\u00b7\u0013\u00af\u00cd\u00c0\u001d\u001b\u00aaRy\u0018\u00c5\u00a8\u00d5\u0083\u00fa\u00ef\u00a5\u00e3\u0019\u00f4\u008d3i-\u00e0z\u00bfBK\u0001BP2\u00c8\u0010\u00a4Cj?\u0019V.\u00d1;n\u00db\n\u00b6\u009e}\u00a2\u0010\u000b\u001f+N\u008d\u00e7e\u001bN\u00e2\u00f2L\u0003\f\u00bd\u00a50\u00063Z\u00fc\u00c1\u00a6n\u00a8\u00f4\r\u00e2\u00ee\u0086\u00e1\u00f1A&e\u00f7J\u001d\u00bb6sX\u0091J:\u00e7E\u0000\u0011&\u00f9\u00ec\u00a3l;7\u00af\u001a\u0097\u001b\u00dfS\f>\u00b5 @\u0001\bm.\u00f7\u00a2\u00d9Zs@,WatermarkWidget\u00a4q\u008b\u0084v\u00d4\u00a94^\u00f2\u00b9\u00de\u008a\u00e9\u00d1a\u00f7\"\u00bf@\u00e05\u00c6\u00c2P\u00aeM\u008d\u008dv3\u00c4\u00188H\u0087dE\u00cc\u0095x\u00e7\u00b6\u00f8\u00a0\u00adA\u00ee\u00bb\u00a9\u0014\u00f5\u000b\u00edSy\u0019sQ(W\u00d6\u00d8\u00bf\u00df\u00ff\u001e\u00d5\u00dd\r\u000205\u00ef\u008b\u009do;\u00b8Vg\u0015\u001d\u00ab@_\u008b\u00fe\u00db4\u0004\u0089FT\u008f\u00044\u001ch>\u0001:\u00df\u0080\u0097#y\u00cd;7\u00a5\u00b3\u001e\u00eds\u00b4~\u0018\u0090JF\u00b8\u00ab\u00a8T\u00fe\u00c3\u00a9\f\u00ca\u008b\u0094Q\b\u00f0\u00f4\u00c2\u00a9]\u00b2\u0088\n\u008c\u00b4\u00e1\u008c\u00ca~\u0006".length();
                        var14_13 = 32;
                        var13_14 = -1;
lbl29:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_14;
                            EnumHolder137 = var15_11.substring(EnumHolder136, EnumHolder136 + var14_13);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl34:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = FakePlayer.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            var15_11 = "\u00be\u001d,\u00c6Z2\u009b\u00df\u00de\u0000v\u00bc\u00ad\u00f3\u00e1n\u00a7.\u008fHDo\u0087tin\u00c7\u008aw|r\u00c5\u0018\u00d5o\u00e1\u0018\u00b6\u00ebOb\u009c^F\u00da\u00d5b\u00cd\u00bb2K\"8\u00b9\u0007\u0083\u001c";
                            var17_12 = "\u00be\u001d,\u00c6Z2\u009b\u00df\u00de\u0000v\u00bc\u00ad\u00f3\u00e1n\u00a7.\u008fHDo\u0087tin\u00c7\u008aw|r\u00c5\u0018\u00d5o\u00e1\u0018\u00b6\u00ebOb\u009c^F\u00da\u00d5b\u00cd\u00bb2K\"8\u00b9\u0007\u0083\u001c".length();
                            var14_13 = 32;
                            var13_14 = -1;
lbl43:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_14;
                                EnumHolder137 = var15_11.substring(RenderUtil08, RenderUtil08 + var14_13);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl48:
                        // 1 sources

                        while (true) {
                            var18_9[var16_10++] = FakePlayer.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_15 = var11_7.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl60:
                        // 1 sources

                        ** continue;
                    }
                }
                FakePlayer.c = var18_9;
                FakePlayer.f = new String[16];
                FakePlayer.n = new HashMap<K, V>(13);
                var0_16 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_17 = 1; var1_17 < 8; ++var1_17) {
                    v11 = v11;
                    v11[var1_17] = (byte)(var20 << var1_17 * 8 >>> 56);
                }
                var0_16.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_18 = new long[8];
                var3_19 = 0;
                var4_20 = "\u0014\u00ad\u009c\u00cf\u0016\u00fb\u009c\u00dcQY\u0000a\f\u0011\u00bfg\u0090\u0095\u00c2\u0006K\u00ab\u00b0\u00bfiZ\u00d8\u00da\u00e6\u00d8\u00d7J\u00e8\u0018w\u0091\u0093\u00b9i\u00d7u\u00b9I\u009d\u00fb\u00d0&P";
                var5_21 = "\u0014\u00ad\u009c\u00cf\u0016\u00fb\u009c\u00dcQY\u0000a\f\u0011\u00bfg\u0090\u0095\u00c2\u0006K\u00ab\u00b0\u00bfiZ\u00d8\u00da\u00e6\u00d8\u00d7J\u00e8\u0018w\u0091\u0093\u00b9i\u00d7u\u00b9I\u009d\u00fb\u00d0&P".length();
                var2_22 = 0;
                while (true) {
                    var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
                    v12 = var6_18;
                    v13 = var3_19++;
                    v14 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl87:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_22 < var5_21) ** continue;
                    var4_20 = "\u00a8hmb?\u0002J76aq\u008d\u0001\u000f\u00f5\u00d7";
                    var5_21 = "\u00a8hmb?\u0002J76aq\u008d\u0001\u000f\u00f5\u00d7".length();
                    var2_22 = 0;
                    while (true) {
                        var7_23 = var4_20.substring(var2_22, var2_22 += 8).getBytes("ISO-8859-1");
                        v12 = var6_18;
                        v13 = var3_19++;
                        v14 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl100:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_22 < var5_21) ** continue;
                    break block21;
                    break;
                }
            }
            var8_24 = v14;
            var10_25 = var0_16.doFinal(new byte[]{(byte)(var8_24 >>> 56), (byte)(var8_24 >>> 48), (byte)(var8_24 >>> 40), (byte)(var8_24 >>> 32), (byte)(var8_24 >>> 24), (byte)(var8_24 >>> 16), (byte)(var8_24 >>> 8), (byte)var8_24});
            v16 = ((long)var10_25[0] & 255L) << 56 | ((long)var10_25[1] & 255L) << 48 | ((long)var10_25[WatermarkWidget] & 255L) << 40 | ((long)var10_25[3] & 255L) << 32 | ((long)var10_25[4] & 255L) << 24 | ((long)var10_25[5] & 255L) << 16 | ((long)var10_25[6] & 255L) << 8 | (long)var10_25[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl113:
                // 1 sources

                ** continue;
            }
        }
        FakePlayer.l = var6_18;
        FakePlayer.m = new Integer[8];
        var31_26 = new KProperty[4];
        2936136532516081200L ^ var20;
        4874795164641202991L ^ var20;
        var31_26[0] = Reflection.property1(new PropertyReference1Impl(FakePlayer.class, "recordButton", "getRecordButton()Lsu/catlean/LambdaFn42;", 0));
        6487152462401365631L ^ var20;
        5681100727634527505L ^ var20;
        var31_26[1] = Reflection.property1(new PropertyReference1Impl(FakePlayer.class, "button", "getButton()Lsu/catlean/LambdaFn42;", 0));
        3432498017864750538L ^ var20;
        4477442970305229359L ^ var20;
        var31_26[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(FakePlayer.class, "copyInventory", "getCopyInventory()Z", 0));
        2349764199384679674L ^ var20;
        1881719681756429173L ^ var20;
        var31_26[3] = Reflection.property1(new PropertyReference1Impl(FakePlayer.class, "name", "getName()Ljava/lang/String;", 0));
        FakePlayer.s = var31_26;
        FakePlayer.i = new FakePlayer(var22Fixall);
        185351456277627066L ^ var20;
        FakePlayer.w = SettingFactory.w(FakePlayer.i, "record-/-stop", (byte)var28_4, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, V(), ()Lkotlin/Unit;)(), null, var29_5, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, d(), ()Ljava/lang/Boolean;)(), 4, var30_6, null);
        3039324909009863164L ^ var20;
        FakePlayer.t = SettingFactory.w(FakePlayer.i, "play-/-stop", (byte)var28_4, (Function0<Unit>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, G(), ()Lkotlin/Unit;)(), null, var29_5, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, R(), ()Ljava/lang/Boolean;)(), 4, var30_6, null);
        480106479833987514L ^ var20;
        1664039032595657158L ^ var20;
        FakePlayer.v = SettingFactory.R(FakePlayer.i, "copy-inventory", true, null, null, 12, var26_3, null);
        8391286607825900562L ^ var20;
        1088582477321072880L ^ var20;
        4158663622841627844L ^ var20;
        FakePlayer.o = SettingFactory.P(FakePlayer.i, "name", var24_2, "OLD_GOD", null, null, 12, null);
        FakePlayer.R = new ArrayList<E>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x384F;
        if (f[n11] == null) {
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
                throw new RuntimeException("su/catlean/FakePlayer", exception);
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
            FakePlayer.f[n11] = FakePlayer.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = FakePlayer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/FakePlayer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x72F5;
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
                throw new RuntimeException("su/catlean/FakePlayer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            FakePlayer.m[n11] = n12;
        }
        return m[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = FakePlayer.b(n10, l10);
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
            throw new RuntimeException("su/catlean/FakePlayer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FakePlayer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FakePlayer.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

