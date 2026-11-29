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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundEvents;
import org.jetbrains.annotations.NotNull;
import su.catlean.LambdaFn01;
import su.catlean.RenderUtil01;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.AfterElytraEvent;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PreElytraEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.api.event.events.player.SetPoseEvent;
import su.catlean.api.event.events.world.FireWorkVectorEvent;
import su.catlean.api.event.events.world.FireWorkVelocityEvent;
import su.catlean.SXffI;
import su.catlean.ItemUtil;
import su.catlean.EnumHolder34;
import su.catlean.EntityUtil17;
import su.catlean.VN0csc;
import su.catlean.Internal14;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.Blink;
import su.catlean.GuiMove;
import su.catlean.ReflectionUtil98;
import su.catlean.FlightEngine;
import su.catlean.ElytraTarget;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ElytraSwap;
import su.catlean.ReflectionUtil165;
import su.catlean.InputManager;

public final class ElytraMoveUtil
implements Internal14 {
    @NotNull
    public static final ElytraMoveUtil F;
    private static float n;
    private static float y;
    @NotNull
    private static final n q;
    @NotNull
    private static final n D;
    @NotNull
    private static HashMap B;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private ElytraMoveUtil() {
    }

    @Override
    public void m(char a10, @NotNull PreSyncEvent e10, long a11) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void i(long a10, @NotNull PreElytraEvent e10) {
        block4: {
            int n10;
            int n11;
            int n12;
            long l10;
            block5: {
                long l11 = a10;
                long l12 = l11 ^ 0x69E55CC57811L;
                l10 = l11 ^ 0x474E4AE917F7L;
                long l13 = l11 ^ 0x7A98648BD84FL;
                int n13 = (int)(l13 >>> 48);
                int n14 = (int)(l13 << 16 >>> 32);
                int n15 = (int)(l13 << 48 >>> 48);
                long l14 = l11 ^ 0xA3855F659B5L;
                n12 = (int)(l14 >>> 48);
                n11 = (int)(l14 << 16 >>> 48);
                n10 = (int)(l14 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)1489343721593302539L, (long)a10);
                Intrinsics.checkNotNullParameter(e10, "e");
                n = Mc.f(l10).getYaw();
                y = Mc.f(l10).getPitch();
                CallSite callSite2 = callSite;
                try {
                    try {
                        Mc.f(l10).setYaw(this.j(l12));
                        if (callSite2 == null) break block4;
                        if (FlightEngine.k.jU((short)n13, n14, (short)n15)) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1441636666902799650L, (long)a10);
                    }
                    Mc.f(l10).setPitch(0.0f);
                }
                catch (NumberFormatException numberFormatException) {
                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)1441636666902799650L, (long)a10);
                }
            }
            Mc.f(l10).setPitch(this.p((char)n12, (short)n11, n10));
        }
    }

    @Override
    public void p(@NotNull AfterElytraEvent e10, long a10) {
        long l10 = a10 ^ 0x6156F66202A8L;
        Intrinsics.checkNotNullParameter(e10, "e");
        Mc.f(l10).setYaw(n);
        Mc.f(l10).setPitch(y);
    }

    @Override
    public void T(@NotNull MoveEvent e10, long a10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void y(long a10, @NotNull AfterSendPacket event) {
        Intrinsics.checkNotNullParameter(event, (String)((Object)ElytraMoveUtil.a("q", (int)30936, (long)(0x34262E41A5689BAAL ^ a10))));
    }

    @Override
    public void D(long a10, @NotNull ReceivePacket e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void n(int a, @NotNull PlayerUpdateEvent e, char a, int a) {
        block103: {
            block113: {
                block114: {
                    block111: {
                        block112: {
                            block109: {
                                block110: {
                                    block105: {
                                        block106: {
                                            block107: {
                                                block108: {
                                                    block104: {
                                                        block102: {
                                                            block97: {
                                                                block98: {
                                                                    block101: {
                                                                        block99: {
                                                                            block100: {
                                                                                block93: {
                                                                                    block94: {
                                                                                        block96: {
                                                                                            block95: {
                                                                                                block91: {
                                                                                                    block92: {
                                                                                                        block88: {
                                                                                                            block90: {
                                                                                                                block89: {
                                                                                                                    block87: {
                                                                                                                        block83: {
                                                                                                                            block84: {
                                                                                                                                block85: {
                                                                                                                                    block86: {
                                                                                                                                        EnumHolder135 = var5_5 = (long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48;
                                                                                                                                        var7_6 = EnumHolder135 ^ 11119027403837L;
                                                                                                                                        Proxy = EnumHolder135 ^ 68743992275170L;
                                                                                                                                        var9_7 = Proxy >>> 16;
                                                                                                                                        var11_8 = (int)(Proxy << 48 >>> 48);
                                                                                                                                        var12_9 = EnumHolder135 ^ 37187476768485L;
                                                                                                                                        ShaderManager = EnumHolder135 ^ 3577316292150L;
                                                                                                                                        var14_10 = (int)(ShaderManager >>> 48);
                                                                                                                                        var15_11 = (int)(ShaderManager << 16 >>> 48);
                                                                                                                                        var16_12 = (int)(ShaderManager << 32 >>> 32);
                                                                                                                                        Internal36 = EnumHolder135 ^ 92272180604775L;
                                                                                                                                        var17_13 = (int)(Internal36 >>> 32);
                                                                                                                                        var18_14 = Internal36 << 32 >>> 32;
                                                                                                                                        ReflectionUtil156 = EnumHolder135 ^ 7390842490071L;
                                                                                                                                        var20_15 = (int)(ReflectionUtil156 >>> 32);
                                                                                                                                        var21_16 = ReflectionUtil156 << 32 >>> 32;
                                                                                                                                        var23_17 = EnumHolder135 ^ 35581239284313L;
                                                                                                                                        EnumHolder136 = EnumHolder135 ^ 111530135592890L;
                                                                                                                                        var25_18 = (int)(EnumHolder136 >>> 32);
                                                                                                                                        var26_19 = (int)(EnumHolder136 << 32 >>> 48);
                                                                                                                                        var27_20 = (int)(EnumHolder136 << 48 >>> 48);
                                                                                                                                        var28_21 = EnumHolder135 ^ 10529219792446L;
                                                                                                                                        var30_22 = EnumHolder135 ^ 28658800912323L;
                                                                                                                                        var32_23 = EnumHolder135 ^ 120366259904549L;
                                                                                                                                        var34_24 = EnumHolder135 ^ 13600150451243L;
                                                                                                                                        var36_25 = EnumHolder135 ^ 16293145907642L;
                                                                                                                                        var38_26 = EnumHolder135 ^ 80673266632390L;
                                                                                                                                        var40_27 = EnumHolder135 ^ 14937254097885L;
                                                                                                                                        var42_28 = EnumHolder135 ^ 17014319720707L;
                                                                                                                                        var44_29 = EnumHolder135 ^ 45184560588667L;
                                                                                                                                        var46_30 = EnumHolder135 ^ 104228321624084L;
                                                                                                                                        EnumHolder137 = EnumHolder135 ^ 2399041162135L;
                                                                                                                                        var48_31 = (int)(EnumHolder137 >>> 56);
                                                                                                                                        var49_32 = (int)(EnumHolder137 << 8 >>> 32);
                                                                                                                                        var50_33 = (int)(EnumHolder137 << 40 >>> 40);
                                                                                                                                        var51_34 = EnumHolder135 ^ 69779831315256L;
                                                                                                                                        ReflectionUtil157 = EnumHolder135 ^ 119453732341927L;
                                                                                                                                        var53_35 = (int)(ReflectionUtil157 >>> 48);
                                                                                                                                        var54_36 = (int)(ReflectionUtil157 << 16 >>> 48);
                                                                                                                                        var55_37 = (int)(ReflectionUtil157 << 32 >>> 32);
                                                                                                                                        var56_38 = EnumHolder135 ^ 79205996824369L;
                                                                                                                                        RenderUtil08 = ReflectionInterop.a("A", (long)-4199236505887555815L, (long)var5_5);
                                                                                                                                        Intrinsics.checkNotNullParameter(e, "e");
                                                                                                                                        var58_39 = RenderUtil08;
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        ItemUtil10 = this.z(var9_7, (char)var11_8);
                                                                                                                                                        if (var58_39 == null) break block83;
                                                                                                                                                        if (ItemUtil10 != 0) break block84;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v10) {
                                                                                                                                                        throw ReflectionInterop.a("A", (Object)v10, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                                                    }
                                                                                                                                                    v11 = FlightEngine.k.Nl(var36_25);
                                                                                                                                                    v12 = EnumHolder34.BLOCK;
                                                                                                                                                    if (a < '\u0000' || var58_39 == null) break block85;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v13) {
                                                                                                                                                    throw ReflectionInterop.a("A", (Object)v13, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                                                }
                                                                                                                                                if (v11 != v12) break block86;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v14) {
                                                                                                                                                throw ReflectionInterop.a("A", (Object)v14, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                                            }
                                                                                                                                            e.cancel();
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v15) {
                                                                                                                                            throw ReflectionInterop.a("A", (Object)v15, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v11 = FlightEngine.k.Nl(var36_25);
                                                                                                                                    v12 = EnumHolder34.TIMER;
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    if (v11 == v12) {
                                                                                                                                        ReflectionUtil165.E.a(0.05f);
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v16) {
                                                                                                                                    throw ReflectionInterop.a("A", (Object)v16, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            ItemUtil10 = ItemUtil.I.p(var40_27);
                                                                                                                        }
                                                                                                                        var59_40 = ItemUtil10;
                                                                                                                        var61_41 = new Item[1];
                                                                                                                        Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, (String)ElytraMoveUtil.a("q", (int)29213, (long)(3139856516256572996L ^ var5_5)));
                                                                                                                        var60_43 = ItemUtil.I.Q(var25_18, (short)var26_19, var61_41, var27_20);
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                v17 /* !! */  = var59_40;
                                                                                                                                v18 = var58_39;
                                                                                                                                if (a >= 0) {
                                                                                                                                    if (v18 == null) break block87;
                                                                                                                                    if (v17 /* !! */  < 0) break block88;
                                                                                                                                }
                                                                                                                                ** GOTO lbl113
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v19) {
                                                                                                                                throw ReflectionInterop.a("A", (Object)v19, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                            }
                                                                                                                            v17 /* !! */  = (int)var60_43.y();
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v20) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v20, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            v18 = var58_39;
lbl113:
                                                                                                                            // WatermarkWidget sources

                                                                                                                            if (a > '\u0000') {
                                                                                                                                if (v18 == null) break block89;
                                                                                                                                if (v17 /* !! */  == 0) break block88;
                                                                                                                            }
                                                                                                                            ** GOTO lbl128
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v21) {
                                                                                                                            throw ReflectionInterop.a("A", (Object)v21, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                        }
                                                                                                                        v17 /* !! */  = (int)Mc.f(var12_9).isTouchingWater();
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v22) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v22, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        v18 = var58_39;
lbl128:
                                                                                                                        // WatermarkWidget sources

                                                                                                                        if (a > 0) {
                                                                                                                            if (v18 == null) break block90;
                                                                                                                            if (v17 /* !! */  != 0) break block88;
                                                                                                                        }
                                                                                                                        ** GOTO lbl142
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v23) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v23, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                    }
                                                                                                                    v17 /* !! */  = (int)Mc.f(var12_9).isInLava();
                                                                                                                }
                                                                                                                catch (NumberFormatException v24) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v24, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                }
                                                                                                            }
                                                                                                            try {
                                                                                                                v18 = var58_39;
lbl142:
                                                                                                                // WatermarkWidget sources

                                                                                                                if (a > '\u0000') {
                                                                                                                    if (v18 == null) break block91;
                                                                                                                    if (v17 /* !! */  == 0) break block92;
                                                                                                                }
                                                                                                                ** GOTO lbl161
                                                                                                            }
                                                                                                            catch (NumberFormatException v25) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v25, (long)-4245805428625787856L, (long)var5_5);
                                                                                                            }
                                                                                                        }
                                                                                                        return;
                                                                                                    }
                                                                                                    v17 /* !! */  = (int)FlightEngine.k.jk((byte)var48_31, var49_32, var50_33);
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        v18 = var58_39;
lbl161:
                                                                                                                        // WatermarkWidget sources

                                                                                                                        if (v18 == null) break block93;
                                                                                                                        if (v17 /* !! */  == 0) break block94;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v26) {
                                                                                                                        throw ReflectionInterop.a("A", (Object)v26, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                    }
                                                                                                                    v17 /* !! */  = (int)Mc.f(var12_9).isUsingItem();
                                                                                                                    if (var58_39 == null) break block93;
                                                                                                                }
                                                                                                                catch (NumberFormatException v27) {
                                                                                                                    throw ReflectionInterop.a("A", (Object)v27, (long)-4245805428625787856L, (long)var5_5);
                                                                                                                }
                                                                                                                if (v17 /* !! */  == 0) break block94;
                                                                                                            }
                                                                                                            catch (NumberFormatException v28) {
                                                                                                                throw ReflectionInterop.a("A", (Object)v28, (long)-4245805428625787856L, (long)var5_5);
                                                                                                            }
                                                                                                            v17 /* !! */  = (int)Mc.f(var12_9).getMainHandStack().getComponents().contains(DataComponentTypes.FOOD);
                                                                                                            v29 = var58_39;
                                                                                                            if (a > '\u0000') {
                                                                                                                if (v29 == null) break block95;
                                                                                                            }
                                                                                                            ** GOTO lbl194
                                                                                                        }
                                                                                                        catch (NumberFormatException v30) {
                                                                                                            throw ReflectionInterop.a("A", (Object)v30, (long)-4245805428625787856L, (long)var5_5);
                                                                                                        }
                                                                                                        if (v17 /* !! */  != 0) break block96;
                                                                                                    }
                                                                                                    catch (NumberFormatException v31) {
                                                                                                        throw ReflectionInterop.a("A", (Object)v31, (long)-4245805428625787856L, (long)var5_5);
                                                                                                    }
                                                                                                    v17 /* !! */  = (int)Mc.f(var12_9).getMainHandStack().getComponents().contains(DataComponentTypes.POTION_CONTENTS);
                                                                                                }
                                                                                                catch (NumberFormatException v32) {
                                                                                                    throw ReflectionInterop.a("A", (Object)v32, (long)-4245805428625787856L, (long)var5_5);
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                v29 = var58_39;
lbl194:
                                                                                                // WatermarkWidget sources

                                                                                                if (a > 0) {
                                                                                                    if (v29 == null) break block93;
                                                                                                    if (v17 /* !! */  == 0) break block94;
                                                                                                }
                                                                                                ** GOTO lbl211
                                                                                            }
                                                                                            catch (NumberFormatException v33) {
                                                                                                throw ReflectionInterop.a("A", (Object)v33, (long)-4245805428625787856L, (long)var5_5);
                                                                                            }
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    v17 /* !! */  = (int)Mc.f(var12_9).isOnGround();
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                v29 = var58_39;
lbl211:
                                                                                                // WatermarkWidget sources

                                                                                                if (a > 0) {
                                                                                                    if (v29 == null) break block97;
                                                                                                    if (v17 /* !! */  == 0) break block98;
                                                                                                }
                                                                                                ** GOTO lbl244
                                                                                            }
                                                                                            catch (NumberFormatException v34) {
                                                                                                throw ReflectionInterop.a("A", (Object)v34, (long)-4245805428625787856L, (long)var5_5);
                                                                                            }
                                                                                            if (a <= '\u0000') break block99;
                                                                                            v35 = Mc.H((short)((short)var14_10), (short)((short)var15_11), (int)var16_12).options.jumpKey;
                                                                                            if (var58_39 == null) break block100;
                                                                                        }
                                                                                        catch (NumberFormatException v36) {
                                                                                            throw ReflectionInterop.a("A", (Object)v36, (long)-4245805428625787856L, (long)var5_5);
                                                                                        }
                                                                                        if (v35.isPressed()) break block101;
                                                                                    }
                                                                                    catch (NumberFormatException v37) {
                                                                                        throw ReflectionInterop.a("A", (Object)v37, (long)-4245805428625787856L, (long)var5_5);
                                                                                    }
                                                                                    v35 = Mc.H((short)((short)var14_10), (short)((short)var15_11), (int)var16_12).options.jumpKey;
                                                                                }
                                                                                catch (NumberFormatException v38) {
                                                                                    throw ReflectionInterop.a("A", (Object)v38, (long)-4245805428625787856L, (long)var5_5);
                                                                                }
                                                                            }
                                                                            v35.setPressed(true);
                                                                        }
                                                                        LambdaFn01.K(LambdaFn01.V, 3, (byte)0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, Q(), ()V)(), (int)ElytraMoveUtil.b("m", (int)5904, (long)(8474885477542111616L ^ var5_5)), var28_21, null);
                                                                    }
                                                                    return;
                                                                }
                                                                v17 /* !! */  = (int)Mc.f(var12_9).isGliding();
                                                            }
                                                            try {
                                                                try {
                                                                    v29 = var58_39;
lbl244:
                                                                    // WatermarkWidget sources

                                                                    if (a >= 0) {
                                                                        if (v29 == null) break block102;
                                                                        if (v17 /* !! */  != 0) break block103;
                                                                    }
                                                                    ** GOTO lbl259
                                                                }
                                                                catch (NumberFormatException v39) {
                                                                    throw ReflectionInterop.a("A", (Object)v39, (long)-4245805428625787856L, (long)var5_5);
                                                                }
                                                                v17 /* !! */  = (int)ElytraMoveUtil.D.z(FlightEngine.k.i(var38_26), var51_34);
                                                            }
                                                            catch (NumberFormatException v40) {
                                                                throw ReflectionInterop.a("A", (Object)v40, (long)-4245805428625787856L, (long)var5_5);
                                                            }
                                                        }
                                                        try {
                                                            if (a <= 0) break block104;
                                                            v29 = var58_39;
lbl259:
                                                            // WatermarkWidget sources

                                                            if (v29 == null) break block104;
                                                            if (v17 /* !! */  == 0) break block103;
                                                        }
                                                        catch (NumberFormatException v41) {
                                                            throw ReflectionInterop.a("A", (Object)v41, (long)-4245805428625787856L, (long)var5_5);
                                                        }
                                                        v17 /* !! */  = var59_40;
                                                    }
                                                    try {
                                                        v42 /* !! */  = ElytraMoveUtil.b("m", (int)1568, (long)(3657972865797568695L ^ var5_5));
                                                        if (a < '\u0000' || var58_39 == null) break block105;
                                                        if (v17 /* !! */  < v42 /* !! */ ) break block106;
                                                    }
                                                    catch (NumberFormatException v43) {
                                                        throw ReflectionInterop.a("A", (Object)v43, (long)-4245805428625787856L, (long)var5_5);
                                                    }
                                                    GuiMove.t.A(true);
                                                    var61_42 = var59_40 - ElytraMoveUtil.b("m", (int)17763, (long)(8584153237730163704L ^ var5_5));
                                                    try {
                                                        try {
                                                            EntityUtil17.K((int)ElytraMoveUtil.b("m", (int)2242, (long)(3065369455513220684L ^ var5_5)), var61_42, SlotActionType.SWAP, true, var17_13, var18_14);
                                                            ElytraSwap.P.x(true);
                                                            Mc.f(var12_9).startGliding();
                                                            VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var12_9), ClientCommandC2SPacket.Mode.START_FALL_FLYING), var44_29);
                                                            if (a < 0) break block103;
                                                            v44 = ElytraMoveUtil.q.z(FlightEngine.k.ji(var30_22), var51_34);
                                                            if (var58_39 == null) break block107;
                                                            if (v44 != false) {
                                                            }
                                                            break block108;
                                                        }
                                                        catch (NumberFormatException v45) {
                                                            throw ReflectionInterop.a("A", (Object)v45, (long)-4245805428625787856L, (long)var5_5);
                                                        }
                                                        ElytraTarget.S.k(var32_23, FlightEngine.k.N9(var34_24), FlightEngine.k.j9(var56_38));
                                                    }
                                                    catch (NumberFormatException v46) {
                                                        throw ReflectionInterop.a("A", (Object)v46, (long)-4245805428625787856L, (long)var5_5);
                                                    }
                                                }
                                                v44 = ElytraMoveUtil.b("m", (int)2242, (long)(3065369455513220684L ^ var5_5));
                                            }
                                            EntityUtil17.K(v44, var61_42, SlotActionType.SWAP, true, var17_13, var18_14);
                                            GuiMove.t.A(false);
                                            break block103;
                                        }
                                        GuiMove.t.A(true);
                                        EntityUtil17.G(var59_40, 0, var20_15, null, false, (int)ElytraMoveUtil.b("m", (int)27540, (long)(6181839374881182984L ^ var5_5)), var21_16, null);
                                        v17 /* !! */  = (int)ElytraMoveUtil.b("m", (int)2242, (long)(3065369455513220684L ^ var5_5));
                                        v42 /* !! */  = (CallSite)false;
                                    }
                                    try {
                                        try {
                                            EntityUtil17.G(v17 /* !! */ , (int)v42 /* !! */ , var20_15, null, false, (int)ElytraMoveUtil.b("m", (int)25036, (long)(6199800779247542084L ^ var5_5)), var21_16, null);
                                            v47 = FlightEngine.k.C(var23_17);
                                            v48 = var58_39;
                                            if (a >= 0) {
                                                if (v48 == null) break block109;
                                                if (v47 != 0) break block110;
                                            }
                                            ** GOTO lbl330
                                        }
                                        catch (NumberFormatException v49) {
                                            throw ReflectionInterop.a("A", (Object)v49, (long)-4245805428625787856L, (long)var5_5);
                                        }
                                        EntityUtil17.G(var59_40, 0, var20_15, null, true, (int)ElytraMoveUtil.b("m", (int)2242, (long)(3065369455513220684L ^ var5_5)), var21_16, null);
                                    }
                                    catch (NumberFormatException v50) {
                                        throw ReflectionInterop.a("A", (Object)v50, (long)-4245805428625787856L, (long)var5_5);
                                    }
                                }
                                ElytraSwap.P.x(true);
                                Mc.f(var12_9).startGliding();
                                VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var12_9), ClientCommandC2SPacket.Mode.START_FALL_FLYING), var44_29);
                                v47 = (int)ElytraMoveUtil.q.z(FlightEngine.k.ji(var30_22), var51_34);
                            }
                            try {
                                try {
                                    v48 = var58_39;
lbl330:
                                    // WatermarkWidget sources

                                    if (a > 0) {
                                        if (v48 == null) break block111;
                                        if (v47 != 0) {
                                        }
                                        break block112;
                                    }
                                    ** GOTO lbl348
                                }
                                catch (NumberFormatException v51) {
                                    throw ReflectionInterop.a("A", (Object)v51, (long)-4245805428625787856L, (long)var5_5);
                                }
                                ElytraTarget.S.k(var32_23, FlightEngine.k.N9(var34_24), FlightEngine.k.j9(var56_38));
                            }
                            catch (NumberFormatException v52) {
                                throw ReflectionInterop.a("A", (Object)v52, (long)-4245805428625787856L, (long)var5_5);
                            }
                        }
                        v47 = FlightEngine.k.C(var23_17);
                    }
                    try {
                        try {
                            v48 = var58_39;
lbl348:
                            // WatermarkWidget sources

                            if (v48 == null) break block113;
                            if (v47 != 0) break block114;
                        }
                        catch (NumberFormatException v53) {
                            throw ReflectionInterop.a("A", (Object)v53, (long)-4245805428625787856L, (long)var5_5);
                        }
                        EntityUtil17.G(var59_40, 0, var20_15, null, false, (int)ElytraMoveUtil.b("m", (int)25036, (long)(6199800779247542084L ^ var5_5)), var21_16, null);
                    }
                    catch (NumberFormatException v54) {
                        throw ReflectionInterop.a("A", (Object)v54, (long)-4245805428625787856L, (long)var5_5);
                    }
                }
                EntityUtil17.G((int)ElytraMoveUtil.b("m", (int)2242, (long)(3065369455513220684L ^ var5_5)), 0, var20_15, null, false, (int)ElytraMoveUtil.b("m", (int)25036, (long)(6199800779247542084L ^ var5_5)), var21_16, null);
                v47 = var59_40;
            }
            EntityUtil17.G(v47, 0, var20_15, null, true, (int)ElytraMoveUtil.b("m", (int)2242, (long)(3065369455513220684L ^ var5_5)), var21_16, null);
            GuiMove.t.A(false);
        }
        InputManager.Z.j(var7_6, new Rotation(this.j(var42_28), this.p((char)var53_35, (short)var54_36, var55_37), var46_30, false, SXffI.FORCE, 4, null), 0);
    }

    @Override
    public void l(long l10) {
    }

    @Override
    public void y(long l10) {
    }

    private final boolean z(long l10, char c10) {
        boolean bl2;
        block22: {
            block24: {
                block23: {
                    long l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ a;
                    long l12 = l11 ^ 0x407A49E5E8A9L;
                    int n10 = (int)(l12 >>> 48);
                    int n11 = (int)(l12 << 16 >>> 48);
                    int n12 = (int)(l12 << 32 >>> 32);
                    CallSite callSite = ReflectionInterop.a("A", (long)-7267099371404566138L, (long)l11);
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
                                                                bl2 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.forwardKey.isPressed();
                                                                if (callSite == null) break block22;
                                                                if (bl2) break block23;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7238237535911351633L, (long)l11);
                                                            }
                                                            bl2 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.leftKey.isPressed();
                                                            if (callSite == null) break block22;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7238237535911351633L, (long)l11);
                                                        }
                                                        if (bl2) break block23;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7238237535911351633L, (long)l11);
                                                    }
                                                    bl2 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.rightKey.isPressed();
                                                    if (callSite == null) break block22;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7238237535911351633L, (long)l11);
                                                }
                                                if (bl2) break block23;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7238237535911351633L, (long)l11);
                                            }
                                            bl2 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.backKey.isPressed();
                                            if (callSite == null) break block22;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7238237535911351633L, (long)l11);
                                        }
                                        if (bl2) break block23;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7238237535911351633L, (long)l11);
                                    }
                                    bl2 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.jumpKey.isPressed();
                                    if (callSite == null) break block22;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7238237535911351633L, (long)l11);
                                }
                                if (bl2) break block23;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7238237535911351633L, (long)l11);
                            }
                            bl2 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.sneakKey.isPressed();
                            if (callSite == null) break block22;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7238237535911351633L, (long)l11);
                        }
                        if (!bl2) break block24;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-7238237535911351633L, (long)l11);
                    }
                }
                bl2 = true;
                break block22;
            }
            bl2 = false;
        }
        return bl2;
    }

    private final float j(long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x266EFB21ABC6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        return MovementEngine.ReflectionUtil155.W((char)n10, n11, n12);
    }

    private final float p(char c10, short s10, int n10) {
        float f10;
        block12: {
            boolean bl2;
            long l10;
            long l11;
            block13: {
                int n11;
                int n12;
                int n13;
                block14: {
                    CallSite callSite;
                    block10: {
                        int n14;
                        int n15;
                        int n16;
                        block11: {
                            long l12 = l11 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ a;
                            l10 = l12 ^ 0x30C90B6D603FL;
                            long l13 = l12 ^ 0x125B819010ECL;
                            n16 = (int)(l13 >>> 48);
                            n15 = (int)(l13 << 16 >>> 48);
                            n14 = (int)(l13 << 32 >>> 32);
                            long l14 = l12 ^ 0xD1F250FAF87L;
                            n13 = (int)(l14 >>> 48);
                            n12 = (int)(l14 << 16 >>> 32);
                            n11 = (int)(l14 << 48 >>> 48);
                            callSite = ReflectionInterop.a("A", (long)7161640117076138435L, (long)l11);
                            try {
                                try {
                                    bl2 = Mc.H((short)((short)n16), (short)((short)n15), (int)n14).options.jumpKey.isPressed();
                                    if (callSite == null) break block10;
                                    if (!bl2) break block11;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7190506352776516330L, (long)l11);
                                }
                                f10 = -90.0f;
                                break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7190506352776516330L, (long)l11);
                            }
                        }
                        bl2 = Mc.H((short)((short)n16), (short)((short)n15), (int)n14).options.sneakKey.isPressed();
                    }
                    try {
                        try {
                            if (s10 <= 0 || callSite == null) break block13;
                            if (!bl2) break block14;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7190506352776516330L, (long)l11);
                        }
                        f10 = 90.0f;
                        break block12;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7190506352776516330L, (long)l11);
                    }
                }
                bl2 = FlightEngine.k.jU((short)n13, n12, (short)n11);
            }
            try {
                f10 = !bl2 ? 0.0f : Mc.f(l10).getPitch();
            }
            catch (NumberFormatException numberFormatException) {
                throw ReflectionInterop.a("A", (Object)numberFormatException, (long)7190506352776516330L, (long)l11);
            }
        }
        return f10;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void B(long a, @NotNull FireWorkVelocityEvent e) {
        block39: {
            block46: {
                block45: {
                    block42: {
                        block43: {
                            block44: {
                                block40: {
                                    block41: {
                                        block37: {
                                            block38: {
                                                block36: {
                                                    block47: {
                                                        block35: {
                                                            block34: {
                                                                EnumHolder135 = a;
                                                                var4_3 = EnumHolder135 ^ 91481659002139L;
                                                                var6_4 = EnumHolder135 ^ 84215513068266L;
                                                                var8_5 = EnumHolder135 ^ 65968712364998L;
                                                                var10_6 = EnumHolder135 ^ 48640201459019L;
                                                                var12_7 = EnumHolder135 ^ 62341700097195L;
                                                                Proxy = ReflectionInterop.a("A", (long)-3582857300359629593L, (long)a);
                                                                Intrinsics.checkNotNullParameter(e, "e");
                                                                e.cancel();
                                                                var14_8 = Proxy;
                                                                try {
                                                                    try {
                                                                        ShaderManager = FireWorkVectorEvent.INSTANCE;
                                                                        if (var14_8 == null) break block34;
                                                                        Internal36 = Mc.f(var4_3).getRotationVector();
                                                                        Intrinsics.checkNotNullExpressionValue(Internal36, (String)ElytraMoveUtil.a("q", (int)26020, (long)(3150619694724823552L ^ a)));
                                                                        if (!ShaderManager.call(Internal36)) break block35;
                                                                    }
                                                                    catch (NumberFormatException ReflectionUtil156) {
                                                                        throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-3535980376989384754L, (long)a);
                                                                    }
                                                                    ShaderManager = FireWorkVectorEvent.INSTANCE;
                                                                }
                                                                catch (NumberFormatException EnumHolder136) {
                                                                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-3535980376989384754L, (long)a);
                                                                }
                                                            }
                                                            EnumHolder137 = ShaderManager.getVector();
                                                            break block47;
                                                        }
                                                        ReflectionUtil157 = Mc.f(var4_3).getRotationVector();
                                                        EnumHolder137 = ReflectionUtil157;
                                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil157, (String)ElytraMoveUtil.a("q", (int)32695, (long)(5219599876585201687L ^ a)));
                                                    }
                                                    var15_9 = EnumHolder137;
                                                    try {
                                                        if (a >= 0L && FlightEngine.k.jt(var6_4)) {
                                                            this.k(var12_7);
                                                        }
                                                    }
                                                    catch (NumberFormatException RenderUtil08) {
                                                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-3535980376989384754L, (long)a);
                                                    }
                                                    var16_10 = Math.abs((float)Math.toDegrees(-Math.atan2(var15_9.y, Math.hypot(var15_9.x, var15_9.z))));
                                                    try {
                                                        try {
                                                            ItemUtil10 = Blink.B.Z(var8_5);
                                                            v10 = var14_8;
                                                            if (a <= 0L) ** GOTO lbl62
                                                            if (v10 == null) break block36;
                                                            if (!ItemUtil10) {
                                                            }
                                                            ** GOTO lbl67
                                                        }
                                                        catch (NumberFormatException v11) {
                                                            throw ReflectionInterop.a("A", (Object)v11, (long)-3535980376989384754L, (long)a);
                                                        }
                                                        ItemUtil10 = FlightEngine.k.ja(var10_6);
                                                    }
                                                    catch (NumberFormatException v12) {
                                                        throw ReflectionInterop.a("A", (Object)v12, (long)-3535980376989384754L, (long)a);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (a < 0L) break block37;
                                                        v10 = var14_8;
lbl62:
                                                        // WatermarkWidget sources

                                                        if (v10 == null) break block37;
                                                        if (ItemUtil10) break block38;
                                                    }
                                                    catch (NumberFormatException v13) {
                                                        throw ReflectionInterop.a("A", (Object)v13, (long)-3535980376989384754L, (long)a);
                                                    }
lbl67:
                                                    // WatermarkWidget sources

                                                    v14 = 0.1f;
                                                    break block39;
                                                }
                                                catch (NumberFormatException v15) {
                                                    throw ReflectionInterop.a("A", (Object)v15, (long)-3535980376989384754L, (long)a);
                                                }
                                            }
                                            ItemUtil10 = FlightEngine.k.jt(var6_4);
                                        }
                                        try {
                                            v16 = ItemUtil10 != false ? ElytraMoveUtil.B : ElytraTarget.S.C();
                                        }
                                        catch (NumberFormatException v17) {
                                            throw ReflectionInterop.a("A", (Object)v17, (long)-3535980376989384754L, (long)a);
                                        }
                                        var19_11 = ((Map)v16).entrySet();
                                        var20_12 = var19_11.iterator();
                                        try {
                                            try {
                                                v18 = var20_12;
                                                if (var14_8 == null) break block40;
                                                if (v18.hasNext()) break block41;
                                            }
                                            catch (NumberFormatException v19) {
                                                throw ReflectionInterop.a("A", (Object)v19, (long)-3535980376989384754L, (long)a);
                                            }
                                            v20 = null;
                                            break block42;
                                        }
                                        catch (NumberFormatException v21) {
                                            throw ReflectionInterop.a("A", (Object)v21, (long)-3535980376989384754L, (long)a);
                                        }
                                    }
                                    v18 = var20_12.next();
                                }
                                var21_13 /* !! */  = v18;
                                try {
                                    try {
                                        v22 = var20_12;
                                        if (var14_8 == null) break block43;
                                        if (v22.hasNext()) break block44;
                                    }
                                    catch (NumberFormatException v23) {
                                        throw ReflectionInterop.a("A", (Object)v23, (long)-3535980376989384754L, (long)a);
                                    }
                                    v20 = var21_13 /* !! */ ;
                                    break block42;
                                }
                                catch (NumberFormatException v24) {
                                    throw ReflectionInterop.a("A", (Object)v24, (long)-3535980376989384754L, (long)a);
                                }
                            }
                            v22 = var21_13 /* !! */ ;
                        }
                        var22_14 = (Map.Entry)v22;
                        var23_16 = false;
                        var22_15 = Math.abs(var16_10 - ((Number)var22_14.getKey()).floatValue());
                        do {
                            var23_17 = var20_12.next();
                            var24_19 = (Map.Entry)var23_17;
                            var25_20 = false;
                            var24_18 = Math.abs(var16_10 - ((Number)var24_19.getKey()).floatValue());
                            if (Float.compare(var22_15, var24_18) <= 0) continue;
                            var21_13 /* !! */  = var23_17;
                            var22_15 = var24_18;
                        } while (var20_12.hasNext());
                        v20 = var21_13 /* !! */ ;
                    }
                    try {
                        try {
                            v25 /* !! */  = (Map.Entry)v20;
                            if (var14_8 == null) break block45;
                            v26 = v25 /* !! */ ;
                            if (v25 /* !! */  == null) break block46;
                        }
                        catch (NumberFormatException v27) {
                            throw ReflectionInterop.a("A", (Object)v27, (long)-3535980376989384754L, (long)a);
                        }
                        v25 /* !! */  = v26.getValue();
                    }
                    catch (NumberFormatException v28) {
                        throw ReflectionInterop.a("A", (Object)v28, (long)-3535980376989384754L, (long)a);
                    }
                }
                v14 = ((Number)v25 /* !! */ ).floatValue();
                break block39;
            }
            v14 = 0.1f;
        }
        var17_21 = v14;
        var18_22 = 1.5f;
        try {
            e.setVelocity(Mc.f(var4_3).getVelocity().add(var15_9.x * (double)var17_21 + (var15_9.x * (double)var18_22 - Mc.f((long)var4_3).getVelocity().x) * 0.5, var15_9.y * (double)var17_21 + (var15_9.y * (double)var18_22 - Mc.f((long)var4_3).getVelocity().y) * 0.5, var15_9.z * (double)var17_21 + (var15_9.z * (double)var18_22 - Mc.f((long)var4_3).getVelocity().z) * 0.5));
            if (a >= 0L && var14_8 == null) {
                ReflectionInterop.a("A", (Object)new int[1], (long)-3585523253559947898L, (long)a);
            }
        }
        catch (NumberFormatException v29) {
            throw ReflectionInterop.a("A", (Object)v29, (long)-3535980376989384754L, (long)a);
        }
    }

    @Override
    public void o(@NotNull SetPoseEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        e10.cancel();
        e10.setPose(EntityPose.STANDING);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void n(@NotNull ReceivePacket e, long a) {
        block43: {
            block50: {
                block49: {
                    block48: {
                        block47: {
                            block46: {
                                block45: {
                                    block44: {
                                        block42: {
                                            EnumHolder135 = ReflectionInterop.a("A", (long)-4621983245509704325L, (long)a);
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            var4_3 = EnumHolder135;
                                            try {
                                                try {
                                                    Proxy = e.getPacket();
                                                    if (var4_3 == null) break block42;
                                                    if (!(Proxy instanceof PlaySoundS2CPacket)) break block43;
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-4651685797278527918L, (long)a);
                                                }
                                                Proxy = e.getPacket();
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw ReflectionInterop.a("A", (Object)Internal36, (long)-4651685797278527918L, (long)a);
                                            }
                                        }
                                        ReflectionUtil156 = ((PlaySoundS2CPacket)Proxy).getSound();
                                        Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)ElytraMoveUtil.a("q", (int)7368, (long)(2446604734795264753L ^ a)));
                                        var5_4 = ReflectionUtil156;
                                        try {
                                            try {
                                                EnumHolder136 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_ELYTRA);
                                                EnumHolder137 = var4_3;
                                                if (a < 0L) ** GOTO lbl39
                                                if (EnumHolder137 == null) break block44;
                                                if (!EnumHolder136) {
                                                }
                                                ** GOTO lbl128
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-4651685797278527918L, (long)a);
                                            }
                                            EnumHolder136 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE);
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-4651685797278527918L, (long)a);
                                        }
                                    }
                                    try {
                                        try {
                                            EnumHolder137 = var4_3;
lbl39:
                                            // WatermarkWidget sources

                                            if (a < 0L) ** GOTO lbl54
                                            if (EnumHolder137 == null) break block45;
                                            if (!EnumHolder136) {
                                            }
                                            ** GOTO lbl128
                                        }
                                        catch (NumberFormatException ItemUtil10) {
                                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-4651685797278527918L, (long)a);
                                        }
                                        EnumHolder136 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND);
                                    }
                                    catch (NumberFormatException v10) {
                                        throw ReflectionInterop.a("A", (Object)v10, (long)-4651685797278527918L, (long)a);
                                    }
                                }
                                try {
                                    try {
                                        EnumHolder137 = var4_3;
lbl54:
                                        // WatermarkWidget sources

                                        if (a <= 0L) ** GOTO lbl69
                                        if (EnumHolder137 == null) break block46;
                                        if (!EnumHolder136) {
                                        }
                                        ** GOTO lbl128
                                    }
                                    catch (NumberFormatException v11) {
                                        throw ReflectionInterop.a("A", (Object)v11, (long)-4651685797278527918L, (long)a);
                                    }
                                    EnumHolder136 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_GOLD);
                                }
                                catch (NumberFormatException v12) {
                                    throw ReflectionInterop.a("A", (Object)v12, (long)-4651685797278527918L, (long)a);
                                }
                            }
                            try {
                                try {
                                    EnumHolder137 = var4_3;
lbl69:
                                    // WatermarkWidget sources

                                    if (a <= 0L) ** GOTO lbl84
                                    if (EnumHolder137 == null) break block47;
                                    if (!EnumHolder136) {
                                    }
                                    ** GOTO lbl128
                                }
                                catch (NumberFormatException v13) {
                                    throw ReflectionInterop.a("A", (Object)v13, (long)-4651685797278527918L, (long)a);
                                }
                                EnumHolder136 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_IRON);
                            }
                            catch (NumberFormatException v14) {
                                throw ReflectionInterop.a("A", (Object)v14, (long)-4651685797278527918L, (long)a);
                            }
                        }
                        try {
                            try {
                                EnumHolder137 = var4_3;
lbl84:
                                // WatermarkWidget sources

                                if (a <= 0L) ** GOTO lbl99
                                if (EnumHolder137 == null) break block48;
                                if (!EnumHolder136) {
                                }
                                ** GOTO lbl128
                            }
                            catch (NumberFormatException v15) {
                                throw ReflectionInterop.a("A", (Object)v15, (long)-4651685797278527918L, (long)a);
                            }
                            EnumHolder136 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_GENERIC);
                        }
                        catch (NumberFormatException v16) {
                            throw ReflectionInterop.a("A", (Object)v16, (long)-4651685797278527918L, (long)a);
                        }
                    }
                    try {
                        try {
                            EnumHolder137 = var4_3;
lbl99:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl115
                            if (EnumHolder137 == null) break block49;
                            if (!EnumHolder136) {
                            }
                            ** GOTO lbl128
                        }
                        catch (NumberFormatException v17) {
                            throw ReflectionInterop.a("A", (Object)v17, (long)-4651685797278527918L, (long)a);
                        }
                        EnumHolder136 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_CHAIN);
                    }
                    catch (NumberFormatException v18) {
                        throw ReflectionInterop.a("A", (Object)v18, (long)-4651685797278527918L, (long)a);
                    }
                }
                try {
                    try {
                        if (a < 0L) break block50;
                        EnumHolder137 = var4_3;
lbl115:
                        // WatermarkWidget sources

                        if (EnumHolder137 == null) break block50;
                        if (!EnumHolder136) {
                        }
                        ** GOTO lbl128
                    }
                    catch (NumberFormatException v19) {
                        throw ReflectionInterop.a("A", (Object)v19, (long)-4651685797278527918L, (long)a);
                    }
                    EnumHolder136 = Intrinsics.areEqual(var5_4, SoundEvents.ITEM_ARMOR_EQUIP_LEATHER);
                }
                catch (NumberFormatException v20) {
                    throw ReflectionInterop.a("A", (Object)v20, (long)-4651685797278527918L, (long)a);
                }
            }
            try {
                if (!EnumHolder136) break block43;
lbl128:
                // 8 sources

                e.cancel();
            }
            catch (NumberFormatException v21) {
                throw ReflectionInterop.a("A", (Object)v21, (long)-4651685797278527918L, (long)a);
            }
        }
    }

    private final void k(long l10) {
        long l11 = l10 = a ^ l10;
        long l12 = l11 ^ 0x21B2E04082DL;
        long l13 = l11 ^ 0x371616E1F686L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 32);
        int n12 = (int)(l13 << 48 >>> 48);
        long l14 = l11 ^ 0x2E5F85037861L;
        int n13 = (int)(l14 >>> 56);
        long l15 = l14 << 8 >>> 8;
        long l16 = l11 ^ 0x435F43A2D619L;
        long l17 = l11 ^ 0x4E76CDC40213L;
        long l18 = l11 ^ 0x52FE7B272E0L;
        int n14 = (int)(l18 >>> 32);
        int n15 = (int)(l18 << 32 >>> 32);
        long l19 = l11 ^ 0x73C4F3E48676L;
        long l20 = l19 >>> 16;
        int n16 = (int)(l19 << 48 >>> 48);
        long l21 = l11 ^ 0x7EAFD6C6AF5FL;
        long l22 = l11 ^ 0x21B998CC7C4BL;
        long l23 = l11 ^ 0x7A0DC1D07C87L;
        long l24 = l11 ^ 0x32F9003A0658L;
        int n17 = (int)(l24 >>> 32);
        int n18 = (int)(l24 << 32 >>> 48);
        int n19 = (int)(l24 << 48 >>> 48);
        long l25 = l11 ^ 0x20F005F7AF46L;
        int n20 = (int)(l25 >>> 32);
        int n21 = (int)(l25 << 32 >>> 48);
        int n22 = (int)(l25 << 48 >>> 48);
        long l26 = l11 ^ 0x28E1272FD265L;
        long l27 = l11 ^ 0x8F3EEDD347CL;
        long l28 = l11 ^ 0x88CD7D7D337L;
        long l29 = l11 ^ 0x63C4960C9EDDL;
        long l30 = l11 ^ 0x5A9D51B8572BL;
        int n23 = (int)(l30 >>> 32);
        int n24 = (int)(l30 << 32 >>> 48);
        int n25 = (int)(l30 << 48 >>> 48);
        long l31 = l11 ^ 0x3AB223BF27C0L;
        long l32 = l11 ^ 0x35548419E190L;
        Pair[] pairArray = new Pair[ElytraMoveUtil.b("m", (int)24139, (long)(0x32E4344A2627D1E7L ^ l10))];
        pairArray[0] = TuplesKt.AutoArmor(Float.valueOf(0.0f), Float.valueOf(FlightEngine.k.j7(l28)));
        pairArray[1] = TuplesKt.AutoArmor(Float.valueOf(5.0f), Float.valueOf(FlightEngine.k.N8(l32)));
        pairArray[WatermarkWidget] = TuplesKt.AutoArmor(Float.valueOf(10.0f), Float.valueOf(FlightEngine.k.Np(l29)));
        pairArray[3] = TuplesKt.AutoArmor(Float.valueOf(15.0f), Float.valueOf(FlightEngine.k.NS((byte)n13, l15)));
        pairArray[4] = TuplesKt.AutoArmor(Float.valueOf(20.0f), Float.valueOf(FlightEngine.k.jP((char)n10, n11, (char)n12)));
        pairArray[5] = TuplesKt.AutoArmor(Float.valueOf(25.0f), Float.valueOf(FlightEngine.k.jp(n23, n24, n25)));
        pairArray[ElytraMoveUtil.b("m", (int)2242, (long)(0x2A8A56AA9E3D0764L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(30.0f), Float.valueOf(FlightEngine.k.jo(l26)));
        pairArray[ElytraMoveUtil.b("m", (int)24282, (long)(0x5767AE8FE0A0516BL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(35.0f), Float.valueOf(FlightEngine.k.j8(l27)));
        pairArray[ElytraMoveUtil.b("m", (int)15300, (long)(0x47748270F53E3460L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(40.0f), Float.valueOf(FlightEngine.k.jC(l16)));
        pairArray[ElytraMoveUtil.b("m", (int)16737, (long)(0xF02E0DD5C04CECAL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(45.0f), Float.valueOf(FlightEngine.k.G(l20, (short)n16)));
        pairArray[ElytraMoveUtil.b("m", (int)7559, (long)(0x7EA0E7FD3136122AL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(50.0f), Float.valueOf(FlightEngine.k.NF(l31)));
        pairArray[ElytraMoveUtil.b("m", (int)28956, (long)(0x25BAC23112DCFEA9L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(55.0f), Float.valueOf(FlightEngine.k.jQ(n20, (char)n21, (short)n22)));
        pairArray[ElytraMoveUtil.b("m", (int)12714, (long)(0x38A6E3C314613E00L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(60.0f), Float.valueOf(FlightEngine.k.j6(l23)));
        pairArray[ElytraMoveUtil.b("m", (int)4254, (long)(0x3CE170E58B7F9F30L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(65.0f), Float.valueOf(FlightEngine.k.NB(n14, n15)));
        pairArray[ElytraMoveUtil.b("m", (int)25036, (long)(0x560A2A183632EE6CL ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(70.0f), Float.valueOf(FlightEngine.k.jH(l12)));
        pairArray[ElytraMoveUtil.b("m", (int)25599, (long)(0x656D7A51FBBBEC45L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(75.0f), Float.valueOf(FlightEngine.LambdaFn15.p(l17)));
        pairArray[ElytraMoveUtil.b("m", (int)4926, (long)(0x79A107CB26291C97L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(80.0f), Float.valueOf(FlightEngine.k.Q(l21)));
        pairArray[ElytraMoveUtil.b("m", (int)24923, (long)(0x5E48EF7C165AEEF8L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(85.0f), Float.valueOf(FlightEngine.k.NY(n17, (short)n18, n19)));
        pairArray[ElytraMoveUtil.b("m", (int)27649, (long)(0x2895363FB206E3A6L ^ l10))] = TuplesKt.AutoArmor(Float.valueOf(90.0f), Float.valueOf(FlightEngine.k.Nq(l22)));
        B = MapsKt.hashMapOf(pairArray);
    }

    private static final void Q() {
        long l10;
        long l11 = l10 = a ^ 0x71FCAAE498A6L;
        long l12 = l11 ^ 0x2639B9981673L;
        long l13 = l11 ^ 0x5F09CEEDC402L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        try {
            if (!RenderUtil01.O((int)ElytraMoveUtil.b("m", (int)1565, (long)(0x384F474E4A3BCAB1L ^ l10)), l12)) {
                Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.jumpKey.setPressed(false);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ReflectionInterop.a("A", (Object)numberFormatException, (long)-5249083645946051068L, (long)l10);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ElytraMoveUtil.a = KeyCombiner.a(6494401305949257687L, 6324111252386551799L, MethodHandles.lookup().lookupClass()).a(158026042866318L);
                        var20 = ElytraMoveUtil.a ^ 70035232268L;
                        EnumHolder135 = var20 ^ 51906109638933L;
                        var22Fixall = (int)(EnumHolder135 >>> 48);
                        var23_2 = (int)(EnumHolder135 << 16 >>> 32);
                        var24_3 = (int)(EnumHolder135 << 48 >>> 48);
                        ElytraMoveUtil.d = new HashMap<K, V>(13);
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
                        var18_6 = new String[5];
                        var16_7 = 0;
                        var15_8 = "O\u00d6\u00a8\u009fX\u0086\u00beB\u00a4\u0096\u00b7\u00fan+_L\u0007\u001c\u00ee\u00e4\u00cc\u00a0Z\u00c5\u0017\u00ae\u0090\u00a4\u0014|\u00cbD\u0098\u00f0\u001195\u008f\u00f3\u001d\u0018\u0017\u00ab\u00c0B\u0099Hj6C>\u00b0\u00f6w\u00ab\u0000lu)L\u00f8E9\u0085\u00f2\u0010\u0096\u001e\u000e\u00f1\u00d5$9\u00c3\u0012\u00ea\u0082\u00bc\u00d14WD";
                        var17_9 = "O\u00d6\u00a8\u009fX\u0086\u00beB\u00a4\u0096\u00b7\u00fan+_L\u0007\u001c\u00ee\u00e4\u00cc\u00a0Z\u00c5\u0017\u00ae\u0090\u00a4\u0014|\u00cbD\u0098\u00f0\u001195\u008f\u00f3\u001d\u0018\u0017\u00ab\u00c0B\u0099Hj6C>\u00b0\u00f6w\u00ab\u0000lu)L\u00f8E9\u0085\u00f2\u0010\u0096\u001e\u000e\u00f1\u00d5$9\u00c3\u0012\u00ea\u0082\u00bc\u00d14WD".length();
                        var14_10 = 40;
                        var13_11 = -1;
lbl26:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl31:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = ElytraMoveUtil.a(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u00e3\u00de\u00a6\t$\u0096\u00ef\u00c1\fU\u00ed8\u0011\u0000l\u00a6F\u00e1\u00a7T\u00c2\u00f7U\u00ab(\u0082T\u0097EA\u0099\u00be\u00f9\u00e3\f\u0080\u001a-o\u00f9\u00b4\u008a\u00f1-z83\u0006\u0002{\u001f\u00ceI\u00bbO\u0097\u00da\u00cc\u00d8\u00ed\u00f0\u00d3u*\u000e";
                            var17_9 = "\u00e3\u00de\u00a6\t$\u0096\u00ef\u00c1\fU\u00ed8\u0011\u0000l\u00a6F\u00e1\u00a7T\u00c2\u00f7U\u00ab(\u0082T\u0097EA\u0099\u00be\u00f9\u00e3\f\u0080\u001a-o\u00f9\u00b4\u008a\u00f1-z83\u0006\u0002{\u001f\u00ceI\u00bbO\u0097\u00da\u00cc\u00d8\u00ed\u00f0\u00d3u*\u000e".length();
                            var14_10 = 24;
                            var13_11 = -1;
lbl40:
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
lbl45:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = ElytraMoveUtil.a(var19_12).intern();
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
lbl57:
                        // 1 sources

                        ** continue;
                    }
                }
                ElytraMoveUtil.b = var18_6;
                ElytraMoveUtil.c = new String[5];
                ElytraMoveUtil.g = new HashMap<K, V>(13);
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
                var6_15 = new long[31];
                var3_16 = 0;
                var4_17 = "\u00f0\\\u0097\u00a8W\u0006\u00a1\u00e82`\u0084\u000f\u008a\u00dd\u00be\u00af\u0016\u0092\u0006@\u0015\u0089\u00f6\u00dc\rM\u00b0\u000f:\u001ci\u00c7\u00f6U\u00f6\u0016\u00883O\u0099\u0099\u00cb\u00bd3\u0080*\u0084&\u0003<\u00f6CL\u00cb\u00b1\u00c5\u00ac'\u00da\t\u0085\u00a8.\u00ab\u0089\u00b5\u00ce$k\u00d0j\u00ebe~\u00c2\u0002\u00f9^\u00f5r\u007f\u0004yZK5I\u00a6\u00b1\u008b\u0093\u000e\u00b8\u0015\u0015W\u00b2\u0004m\u00e5v\u00cc\u00e2;\u0012'\u00a2\u009d;IG\t\u009b\u00d5\u00cajv|O\u00f0\u00db\u00a8\u00d8 1Q\u0091\u00f8\u00da\u0091g\u00fe]%\u0093\u00f1\u00ado\u00c8\u0089\u009d=\f\u0099\u00d6\u009d=\u008a\u00a4\u009b\u00db\u00bb>!\u0016g\u00e7\u00ca\u00e2E\u001e\"UC$\u008e\u00bd\u00fdM\u00b7\u0082!)-\u00ba\u00ed\u00dd\u00e3l\u0091\u0003\u00e2\u00e5\u0095\u00b0\u00f1N>w\u001c\u00a9\u001c\u0089\u00d9\ElytraSwap\u00aeC\u00b7i\u00e6y\u0082\u00be\u0096\t\u00c2qF\u00b1\u0080\u00c45\u00a0\u00b4IR\u008c\u00b0\u00e6\u00bc\u00c4<\u008e{\u00c0\u00d5\u0093)\u00c8\u00e8+";
                var5_18 = "\u00f0\\\u0097\u00a8W\u0006\u00a1\u00e82`\u0084\u000f\u008a\u00dd\u00be\u00af\u0016\u0092\u0006@\u0015\u0089\u00f6\u00dc\rM\u00b0\u000f:\u001ci\u00c7\u00f6U\u00f6\u0016\u00883O\u0099\u0099\u00cb\u00bd3\u0080*\u0084&\u0003<\u00f6CL\u00cb\u00b1\u00c5\u00ac'\u00da\t\u0085\u00a8.\u00ab\u0089\u00b5\u00ce$k\u00d0j\u00ebe~\u00c2\u0002\u00f9^\u00f5r\u007f\u0004yZK5I\u00a6\u00b1\u008b\u0093\u000e\u00b8\u0015\u0015W\u00b2\u0004m\u00e5v\u00cc\u00e2;\u0012'\u00a2\u009d;IG\t\u009b\u00d5\u00cajv|O\u00f0\u00db\u00a8\u00d8 1Q\u0091\u00f8\u00da\u0091g\u00fe]%\u0093\u00f1\u00ado\u00c8\u0089\u009d=\f\u0099\u00d6\u009d=\u008a\u00a4\u009b\u00db\u00bb>!\u0016g\u00e7\u00ca\u00e2E\u001e\"UC$\u008e\u00bd\u00fdM\u00b7\u0082!)-\u00ba\u00ed\u00dd\u00e3l\u0091\u0003\u00e2\u00e5\u0095\u00b0\u00f1N>w\u001c\u00a9\u001c\u0089\u00d9\ElytraSwap\u00aeC\u00b7i\u00e6y\u0082\u00be\u0096\t\u00c2qF\u00b1\u0080\u00c45\u00a0\u00b4IR\u008c\u00b0\u00e6\u00bc\u00c4<\u008e{\u00c0\u00d5\u0093)\u00c8\u00e8+".length();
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
lbl84:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_19 < var5_18) ** continue;
                    var4_17 = "nZg\u008d\u00e9\u0081\u00e4\u00acr\u00d7\u0019\u00f6\u00fc\u00d0\u0082\u00c2";
                    var5_18 = "nZg\u008d\u00e9\u0081\u00e4\u00acr\u00d7\u0019\u00f6\u00fc\u00d0\u0082\u00c2".length();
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
lbl97:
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
lbl110:
                // 1 sources

                ** continue;
            }
        }
        ElytraMoveUtil.e = var6_15;
        ElytraMoveUtil.f = new Integer[31];
        ElytraMoveUtil.F = new ElytraMoveUtil();
        ElytraMoveUtil.q = new ReflectionUtil98((char)var22Fixall, var23_2, (char)var24_3);
        ElytraMoveUtil.D = new ReflectionUtil98((char)var22Fixall, var23_2, (char)var24_3);
        var25_23 = new Pair[ElytraMoveUtil.b("m", (int)11863, (long)(4290424796126325847L ^ var20))];
        var25_23[0] = TuplesKt.AutoArmor(Float.valueOf(0.0f), Float.valueOf(0.155f));
        var25_23[1] = TuplesKt.AutoArmor(Float.valueOf(5.0f), Float.valueOf(0.16f));
        var25_23[WatermarkWidget] = TuplesKt.AutoArmor(Float.valueOf(10.0f), Float.valueOf(0.19f));
        var25_23[3] = TuplesKt.AutoArmor(Float.valueOf(15.0f), Float.valueOf(0.22f));
        var25_23[4] = TuplesKt.AutoArmor(Float.valueOf(20.0f), Float.valueOf(0.22f));
        var25_23[5] = TuplesKt.AutoArmor(Float.valueOf(25.0f), Float.valueOf(0.27f));
        var25_23[ElytraMoveUtil.b("m", (int)2242, (long)(3065347032609557202L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(30.0f), Float.valueOf(0.28f));
        var25_23[ElytraMoveUtil.b("m", (int)1252, (long)(8609772637101426411L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(35.0f), Float.valueOf(0.34f));
        var25_23[ElytraMoveUtil.b("m", (int)25269, (long)(4237015289076768940L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(40.0f), Float.valueOf(0.37f));
        var25_23[ElytraMoveUtil.b("m", (int)19154, (long)(4654539730548574424L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(45.0f), Float.valueOf(0.37f));
        var25_23[ElytraMoveUtil.b("m", (int)572, (long)(1551691805336305711L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(50.0f), Float.valueOf(0.34f));
        var25_23[ElytraMoveUtil.b("m", (int)17071, (long)(8408631448518312123L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(55.0f), Float.valueOf(0.34f));
        var25_23[ElytraMoveUtil.b("m", (int)23698, (long)(6459007565286727308L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(60.0f), Float.valueOf(0.2f));
        var25_23[ElytraMoveUtil.b("m", (int)19611, (long)(174182272538005136L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(65.0f), Float.valueOf(0.18f));
        var25_23[ElytraMoveUtil.b("m", (int)25036, (long)(6199820958123058138L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(70.0f), Float.valueOf(0.16f));
        var25_23[ElytraMoveUtil.b("m", (int)20249, (long)(4528967036089322766L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(75.0f), Float.valueOf(0.16f));
        var25_23[ElytraMoveUtil.b("m", (int)21658, (long)(1711221437948024475L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(80.0f), Float.valueOf(0.13f));
        var25_23[ElytraMoveUtil.b("m", (int)17878, (long)(5644984926226958290L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(85.0f), Float.valueOf(0.13f));
        var25_23[ElytraMoveUtil.b("m", (int)16932, (long)(2950649903523282985L ^ var20))] = TuplesKt.AutoArmor(Float.valueOf(90.0f), Float.valueOf(0.13f));
        ElytraMoveUtil.B = MapsKt.hashMapOf(var25_23);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x10B5;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ElytraMoveUtil", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = b[n11].getBytes("ISO-8859-1");
            ElytraMoveUtil.c[n11] = ElytraMoveUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ElytraMoveUtil.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraMoveUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7A66;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ElytraMoveUtil", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ElytraMoveUtil.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ElytraMoveUtil.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraMoveUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ElytraMoveUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ElytraMoveUtil.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

