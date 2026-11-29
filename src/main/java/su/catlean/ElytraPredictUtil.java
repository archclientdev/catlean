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
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.Entity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import su.catlean.RenderUtil01;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.AfterElytraEvent;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PreElytraEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.api.event.events.player.SetPoseEvent;
import su.catlean.api.event.events.world.FireWorkVelocityEvent;
import su.catlean.RenderUtil;
import su.catlean.VN0csc;
import su.catlean.Internal14;
import su.catlean.MovementEngine;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.FlightEngine;
import su.catlean.ReflectionInterop;
import su.catlean.EnumHolder112;
import su.catlean.Mc;
import su.catlean.ElytraSwap;
import su.catlean.ReflectionUtil165;

public final class ElytraPredictUtil
implements Internal14 {
    @NotNull
    public static final ElytraPredictUtil a;
    @NotNull
    private static final ReflectionUtil84 p;
    @NotNull
    private static final ReflectionUtil84 w;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private ElytraPredictUtil() {
    }

    @NotNull
    public final ReflectionUtil84 J() {
        return p;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void m(char a, @NotNull PreSyncEvent e, long a) {
        block67: {
            block74: {
                block73: {
                    block72: {
                        block71: {
                            block69: {
                                block70: {
                                    block68: {
                                        block66: {
                                            block64: {
                                                block65: {
                                                    block62: {
                                                        block63: {
                                                            block60: {
                                                                block61: {
                                                                    EnumHolder135 = var5_4 = (long)a << 48 | a << 16 >>> 16;
                                                                    Proxy = EnumHolder135 ^ 11238785791461L;
                                                                    var7_5 = (int)(Proxy >>> 48);
                                                                    var8_6 = (int)(Proxy << 16 >>> 32);
                                                                    var9_7 = (int)(Proxy << 48 >>> 48);
                                                                    var10_8 = EnumHolder135 ^ 53815098814048L;
                                                                    var12_9 = EnumHolder135 ^ 57592916318603L;
                                                                    var14_10 = EnumHolder135 ^ 33924611847019L;
                                                                    var16_11 = EnumHolder135 ^ 24260316304117L;
                                                                    var18_12 = EnumHolder135 ^ 67548156809357L;
                                                                    ShaderManager = EnumHolder135 ^ 71512471407954L;
                                                                    var20_13 = (int)(ShaderManager >>> 48);
                                                                    var21_14 = (int)(ShaderManager << 16 >>> 48);
                                                                    var22_15 = (int)(ShaderManager << 32 >>> 32);
                                                                    var23_16 = EnumHolder135 ^ 123346975622793L;
                                                                    Internal36 = EnumHolder135 ^ 4464776442328L;
                                                                    var25_17 = (int)(Internal36 >>> 48);
                                                                    var26_18 = (int)(Internal36 << 16 >>> 32);
                                                                    var27_19 = (int)(Internal36 << 48 >>> 48);
                                                                    ReflectionUtil156 = ReflectionInterop.a("A", (long)3474368429188696727L, (long)var5_4);
                                                                    Intrinsics.checkNotNullParameter(e, "e");
                                                                    var28_20 = ReflectionUtil156;
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                EnumHolder136 = FlightEngine.k.N1((char)var7_5, var8_6, var9_7);
                                                                                if (var28_20 == null) break block60;
                                                                                if (EnumHolder136 == 0) break block61;
                                                                            }
                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (FlightEngine.k.jJ(var10_8) != EnumHolder112.BOOST) break block61;
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        return;
                                                                    }
                                                                    catch (NumberFormatException RenderUtil08) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                EnumHolder136 = Mc.f(var14_10).isOnGround();
                                                            }
                                                            try {
                                                                try {
                                                                    ItemUtil10 = var28_20;
                                                                    if (a >= '\u0000') {
                                                                        if (ItemUtil10 == null) break block62;
                                                                        if (EnumHolder136 == 0) break block63;
                                                                    }
                                                                    ** GOTO lbl76
                                                                }
                                                                catch (NumberFormatException v10) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                FlightEngine.k.q(true);
                                                            }
                                                            catch (NumberFormatException v11) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        EnumHolder136 = FlightEngine.k.d(var18_12);
                                                    }
                                                    try {
                                                        try {
                                                            ItemUtil10 = var28_20;
lbl76:
                                                            // WatermarkWidget sources

                                                            if (a >= 0L) {
                                                                if (ItemUtil10 == null) break block64;
                                                                if (EnumHolder136 != 0) break block65;
                                                            }
                                                            ** GOTO lbl97
                                                        }
                                                        catch (NumberFormatException v12) {
                                                            throw new NumberFormatException();
                                                        }
                                                        FlightEngine.k.m((float)Mc.f(var14_10).getY());
                                                    }
                                                    catch (NumberFormatException v13) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                EnumHolder136 = Mc.f(var14_10).isGliding();
                                            }
                                            try {
                                                try {
                                                    ItemUtil10 = var28_20;
lbl97:
                                                    // WatermarkWidget sources

                                                    if (a >= '\u0000') {
                                                        if (ItemUtil10 == null) break block66;
                                                        if (EnumHolder136 != 0) break block67;
                                                    }
                                                    ** GOTO lbl116
                                                }
                                                catch (NumberFormatException v14) {
                                                    throw new NumberFormatException();
                                                }
                                                EnumHolder136 = FlightEngine.k.h((short)var20_13, (short)var21_14, var22_15);
                                            }
                                            catch (NumberFormatException v15) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                ItemUtil10 = var28_20;
lbl116:
                                                // WatermarkWidget sources

                                                if (a >= '\u0000') {
                                                    if (ItemUtil10 == null) break block68;
                                                    if (EnumHolder136 == 0) break block67;
                                                }
                                                ** GOTO lbl141
                                            }
                                            catch (NumberFormatException v16) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder136 = FlightEngine.k.Nn();
                                        }
                                        catch (NumberFormatException v17) {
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
                                                                try {
                                                                    ItemUtil10 = var28_20;
lbl141:
                                                                    // WatermarkWidget sources

                                                                    if (ItemUtil10 == null) break block69;
                                                                    if (EnumHolder136 == 0) break block70;
                                                                }
                                                                catch (NumberFormatException v18) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                EnumHolder136 = Mc.f(var14_10).isOnGround();
                                                                if (var28_20 == null) break block69;
                                                            }
                                                            catch (NumberFormatException v19) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (EnumHolder136 != 0) break block70;
                                                        }
                                                        catch (NumberFormatException v20) {
                                                            throw new NumberFormatException();
                                                        }
                                                        cfr_temp_0 = MovementEngine.v.s() - 0.0;
                                                        EnumHolder136 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                        if (var28_20 == null) break block69;
                                                    }
                                                    catch (NumberFormatException v21) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (EnumHolder136 <= 0) break block70;
                                                }
                                                catch (NumberFormatException v22) {
                                                    throw new NumberFormatException();
                                                }
                                                EnumHolder136 = (int)FlightEngine.k.N_(var12_9);
                                                v23 = var28_20;
                                                if (a > 0L) {
                                                    if (v23 == null) break block69;
                                                }
                                                ** GOTO lbl203
                                            }
                                            catch (NumberFormatException v24) {
                                                throw new NumberFormatException();
                                            }
                                            if (EnumHolder136 == 0) break block70;
                                        }
                                        catch (NumberFormatException v25) {
                                            throw new NumberFormatException();
                                        }
                                        ReflectionUtil165.E.a(0.3f);
                                    }
                                    catch (NumberFormatException v26) {
                                        throw new NumberFormatException();
                                    }
                                }
                                EnumHolder136 = Mc.f(var14_10).isOnGround();
                            }
                            try {
                                try {
                                    v23 = var28_20;
lbl203:
                                    // WatermarkWidget sources

                                    if (a >= '\u0000') {
                                        if (v23 == null) break block71;
                                        if (EnumHolder136 != 0) break block67;
                                    }
                                    ** GOTO lbl222
                                }
                                catch (NumberFormatException v27) {
                                    throw new NumberFormatException();
                                }
                                EnumHolder136 = (int)FlightEngine.k.N_(var12_9);
                            }
                            catch (NumberFormatException v28) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                v23 = var28_20;
lbl222:
                                // WatermarkWidget sources

                                if (a >= '\u0000') {
                                    if (v23 == null) break block72;
                                    if (EnumHolder136 == 0) break block67;
                                }
                                ** GOTO lbl243
                            }
                            catch (NumberFormatException v29) {
                                throw new NumberFormatException();
                            }
                            cfr_tempFixall = Mc.f(var14_10).getVelocity().getY() - 0.0;
                            EnumHolder136 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                        }
                        catch (NumberFormatException v30) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                v23 = var28_20;
lbl243:
                                // WatermarkWidget sources

                                if (v23 == null) break block73;
                                if (EnumHolder136 >= 0) break block67;
                            }
                            catch (NumberFormatException v31) {
                                throw new NumberFormatException();
                            }
                            v32 = FlightEngine.k.ju();
                            if (var28_20 == null) break block74;
                        }
                        catch (NumberFormatException v33) {
                            throw new NumberFormatException();
                        }
                        EnumHolder136 = (int)v32.C((int)((float)ElytraPredictUtil.b("o", (int)15511, (long)(436168900240046686L ^ var5_4)) * FlightEngine.k.jA((char)var25_17, var26_18, (char)var27_19)), var23_16);
                    }
                    catch (NumberFormatException v34) {
                        throw new NumberFormatException();
                    }
                }
                if (EnumHolder136 == 0) {
                    return;
                }
                FlightEngine.k.ju().a();
                ElytraSwap.P.x(true);
                VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var14_10), ClientCommandC2SPacket.Mode.START_FALL_FLYING), var16_11);
                FlightEngine.k.q(false);
                v32 = FlightEngine.k.jD();
            }
            v32.a();
        }
    }

    @Override
    public void i(long a10, @NotNull PreElytraEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void p(@NotNull AfterElytraEvent e10, long a10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void T(@NotNull MoveEvent e, long a) {
        block171: {
            block172: {
                block162: {
                    block163: {
                        block175: {
                            block161: {
                                block170: {
                                    block167: {
                                        block168: {
                                            block169: {
                                                block165: {
                                                    block166: {
                                                        block164: {
                                                            block160: {
                                                                block158: {
                                                                    block159: {
                                                                        block156: {
                                                                            block157: {
                                                                                block154: {
                                                                                    block155: {
                                                                                        block150: {
                                                                                            block152: {
                                                                                                block153: {
                                                                                                    block151: {
                                                                                                        block149: {
                                                                                                            block136: {
                                                                                                                block174: {
                                                                                                                    block137: {
                                                                                                                        block148: {
                                                                                                                            block144: {
                                                                                                                                block142: {
                                                                                                                                    block143: {
                                                                                                                                        block141: {
                                                                                                                                            block139: {
                                                                                                                                                block140: {
                                                                                                                                                    block138: {
                                                                                                                                                        block135: {
                                                                                                                                                            block173: {
                                                                                                                                                                block132: {
                                                                                                                                                                    block134: {
                                                                                                                                                                        block133: {
                                                                                                                                                                            block131: {
                                                                                                                                                                                EnumHolder135 = a;
                                                                                                                                                                                Proxy = EnumHolder135 ^ 127795763980266L;
                                                                                                                                                                                var4_3 = (int)(Proxy >>> 48);
                                                                                                                                                                                var5_4 = (int)(Proxy << 16 >>> 32);
                                                                                                                                                                                var6_5 = (int)(Proxy << 48 >>> 48);
                                                                                                                                                                                var7_6 = EnumHolder135 ^ 106484297376100L;
                                                                                                                                                                                var9_7 = EnumHolder135 ^ 35953817780215L;
                                                                                                                                                                                var11_8 = EnumHolder135 ^ 36522906720723L;
                                                                                                                                                                                var13_9 = EnumHolder135 ^ 7077439758760L;
                                                                                                                                                                                ShaderManager = EnumHolder135 ^ 72886740406711L;
                                                                                                                                                                                var15_10 = (int)(ShaderManager >>> 48);
                                                                                                                                                                                var16_11 = (int)(ShaderManager << 16 >>> 48);
                                                                                                                                                                                var17_12 = (int)(ShaderManager << 32 >>> 32);
                                                                                                                                                                                Internal36 = EnumHolder135 ^ 25917754814584L;
                                                                                                                                                                                var18_13 = (int)(Internal36 >>> 48);
                                                                                                                                                                                var19_14 = (int)(Internal36 << 16 >>> 32);
                                                                                                                                                                                var20_15 = (int)(Internal36 << 48 >>> 48);
                                                                                                                                                                                var21_16 = EnumHolder135 ^ 38872822448053L;
                                                                                                                                                                                ReflectionUtil156 = EnumHolder135 ^ 8673723567635L;
                                                                                                                                                                                var23_17 = (int)(ReflectionUtil156 >>> 32);
                                                                                                                                                                                var24_18 = (int)(ReflectionUtil156 << 32 >>> 56);
                                                                                                                                                                                var25_19 = (int)(ReflectionUtil156 << 40 >>> 40);
                                                                                                                                                                                EnumHolder136 = EnumHolder135 ^ 69304493842269L;
                                                                                                                                                                                var26_20 = (int)(EnumHolder136 >>> 48);
                                                                                                                                                                                var27_21 = (int)(EnumHolder136 << 16 >>> 48);
                                                                                                                                                                                var28_22 = (int)(EnumHolder136 << 32 >>> 32);
                                                                                                                                                                                var29_23 = EnumHolder135 ^ 35833880998866L;
                                                                                                                                                                                var31_24 = EnumHolder135 ^ 64489317471579L;
                                                                                                                                                                                var33_25 = EnumHolder135 ^ 1219861461960L;
                                                                                                                                                                                EnumHolder137 = EnumHolder135 ^ 49804091313651L;
                                                                                                                                                                                var35_26 = (int)(EnumHolder137 >>> 48);
                                                                                                                                                                                var36_27 = (int)(EnumHolder137 << 16 >>> 48);
                                                                                                                                                                                var37_28 = (int)(EnumHolder137 << 32 >>> 32);
                                                                                                                                                                                var38_29 = EnumHolder135 ^ 114430633378042L;
                                                                                                                                                                                var40_30 = EnumHolder135 ^ 74136389698178L;
                                                                                                                                                                                ReflectionUtil157 = EnumHolder135 ^ 60777617588821L;
                                                                                                                                                                                var42_31 = (int)(ReflectionUtil157 >>> 32);
                                                                                                                                                                                var43_32 = (int)(ReflectionUtil157 << 32 >>> 48);
                                                                                                                                                                                var44_33 = (int)(ReflectionUtil157 << 48 >>> 48);
                                                                                                                                                                                var45_34 = EnumHolder135 ^ 15584463066246L;
                                                                                                                                                                                var47_35 = EnumHolder135 ^ 52451753316084L;
                                                                                                                                                                                RenderUtil08 = ReflectionInterop.a("A", (long)2465740242898376856L, (long)a);
                                                                                                                                                                                Intrinsics.checkNotNullParameter(e, "e");
                                                                                                                                                                                var49_36 = RenderUtil08;
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        ItemUtil10 = Intrinsics.areEqual(Mc.f(var7_6).getInventory().getStack((int)ElytraPredictUtil.b("o", (int)23026, (long)(1765720854428749107L ^ a))).getItem(), Items.ELYTRA);
                                                                                                                                                                                        if (var49_36 == null) break block131;
                                                                                                                                                                                        if (!ItemUtil10) break block132;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v10) {
                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                    }
                                                                                                                                                                                    ItemUtil10 = Mc.f(var7_6).isGliding();
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v11) {
                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    v12 = var49_36;
                                                                                                                                                                                    if (a >= 0L) {
                                                                                                                                                                                        if (v12 == null) break block133;
                                                                                                                                                                                        if (!ItemUtil10) break block132;
                                                                                                                                                                                    }
                                                                                                                                                                                    ** GOTO lbl93
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v13) {
                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                }
                                                                                                                                                                                ItemUtil10 = Mc.f(var7_6).isTouchingWater();
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v14) {
                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    v12 = var49_36;
lbl93:
                                                                                                                                                                                    // WatermarkWidget sources

                                                                                                                                                                                    if (v12 == null) break block134;
                                                                                                                                                                                    if (ItemUtil10) break block132;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v15) {
                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                }
                                                                                                                                                                                v16 = Mc.f(var7_6);
                                                                                                                                                                                if (var49_36 == null) break block135;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v17) {
                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                            }
                                                                                                                                                                            ItemUtil10 = v16.isInLava();
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v18) {
                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    if (!ItemUtil10) break block173;
                                                                                                                                                                }
                                                                                                                                                                return;
                                                                                                                                                            }
                                                                                                                                                            v16 = Mc.f(var7_6);
                                                                                                                                                        }
                                                                                                                                                        var50_37 = v16.input.getMovementInput().y;
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    v19 = FlightEngine.k.d(var40_30);
                                                                                                                                                                    v20 = var49_36;
                                                                                                                                                                    if (a >= 0L) {
                                                                                                                                                                        if (v20 == null) break block136;
                                                                                                                                                                        if (!v19) break block137;
                                                                                                                                                                    }
                                                                                                                                                                    ** GOTO lbl292
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException v21) {
                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                }
                                                                                                                                                                v22 = Mc.H((short)((short)var15_10), (short)((short)var16_11), (int)var17_12).options.jumpKey.isPressed();
                                                                                                                                                                v23 = var49_36;
                                                                                                                                                                if (a >= 0L) {
                                                                                                                                                                    if (v23 == null) break block138;
                                                                                                                                                                }
                                                                                                                                                                ** GOTO lbl167
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v24) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                            if (v22) {
                                                                                                                                                            }
                                                                                                                                                            ** GOTO lbl158
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v25) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        var51_38 = FlightEngine.k.jT();
                                                                                                                                                        try {
                                                                                                                                                            v26 = FlightEngine.k;
                                                                                                                                                            if (a <= 0L) break block139;
                                                                                                                                                            v26.m(var51_38 + 1.0f);
                                                                                                                                                            if (var49_36 != null) break block140;
lbl158:
                                                                                                                                                            // WatermarkWidget sources

                                                                                                                                                            v22 = Mc.H((short)((short)var15_10), (short)((short)var16_11), (int)var17_12).options.sneakKey.isPressed();
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v27) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        v23 = var49_36;
lbl167:
                                                                                                                                                        // WatermarkWidget sources

                                                                                                                                                        if (a > 0L) {
                                                                                                                                                            if (v23 == null) break block141;
                                                                                                                                                            if (!v22) break block140;
                                                                                                                                                        }
                                                                                                                                                        ** GOTO lbl186
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v28) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                    var51_38 = FlightEngine.k.jT();
                                                                                                                                                    FlightEngine.k.m(var51_38 + -1.0f);
                                                                                                                                                }
                                                                                                                                                v26 = FlightEngine.k;
                                                                                                                                            }
                                                                                                                                            v22 = v26.jX(var9_7);
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                v23 = var49_36;
lbl186:
                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                if (a >= 0L) {
                                                                                                                                                    if (v23 == null) break block142;
                                                                                                                                                    if (!v22) break block143;
                                                                                                                                                }
                                                                                                                                                ** GOTO lbl210
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v29) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                            FlightEngine.k.m(FlightEngine.k.jg(var33_25));
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v30) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v22 = FlightEngine.k.N1((char)var4_3, var5_4, var6_5);
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    block145: {
                                                                                                                                        try {
                                                                                                                                            block146: {
                                                                                                                                                block147: {
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                v23 = var49_36;
lbl210:
                                                                                                                                                                // WatermarkWidget sources

                                                                                                                                                                if (v23 == null) break block144;
                                                                                                                                                                if (!v22) break block145;
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v31) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                            if (a < 0L) break block146;
                                                                                                                                                            if (!(MovementEngine.v.h() >= FlightEngine.k.M(var31_24))) break block147;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v32) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        Mc.f(var7_6).setPitch((float)MathHelper.clamp((double)MathHelper.wrapDegrees((double)Math.toDegrees(Math.atan2(((double)FlightEngine.k.jT() - Mc.f(var7_6).getY()) * -1.0, 10.0))), (double)-50.0, (double)50.0));
                                                                                                                                                        if (var49_36 != null) break block137;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v33) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                Mc.f(var7_6).setPitch(0.25f);
                                                                                                                                            }
                                                                                                                                            if (var49_36 != null) break block137;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v34) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    v22 = true;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v35) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                            }
                                                                                                                            var51_39 = (double)v22 - Math.sqrt(MathHelper.clamp((double)((double)MovementEngine.v.h() / 1.7), (double)0.0, (double)1.0));
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    v36 = MovementEngine.v.h();
                                                                                                                                    if (var49_36 == null) break block148;
                                                                                                                                    if (v36 >= FlightEngine.k.M(var31_24)) {
                                                                                                                                    }
                                                                                                                                    ** GOTO lbl275
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v37) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                                if (FlightEngine.k.ju().C((int)((float)ElytraPredictUtil.b("o", (int)26288, (long)(8245427055410197111L ^ a)) * FlightEngine.k.c(var13_9)), var45_34)) {
                                                                                                                                }
                                                                                                                                ** GOTO lbl275
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v38) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            var53_43 = -(44.4 * var51_39 + 0.6);
                                                                                                                            v39 = FlightEngine.k;
                                                                                                                            if (a <= 0L) break block174;
                                                                                                                            var55_44 = ((double)(v39.jT() + (float)true) - Mc.f(var7_6).getY()) * (double)WatermarkWidget;
                                                                                                                            var57_45 = -Math.toDegrees(Math.atan2(Math.abs(var55_44), (double)MovementEngine.v.h() * 30.0)) * Math.signum(var55_44);
                                                                                                                            try {
                                                                                                                                Mc.f(var7_6).setPitch((float)(var53_43 + (var57_45 - var53_43) * MathHelper.clamp((double)Math.abs(var55_44), (double)0.0, (double)1.0)));
                                                                                                                                if (var49_36 != null) break block137;
lbl275:
                                                                                                                                // 3 sources

                                                                                                                                Mc.f(var7_6).setPitch(0.25f);
                                                                                                                                v36 = 1.0f;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v40) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        var50_37 = v36;
                                                                                                                    }
                                                                                                                    v39 = FlightEngine.k;
                                                                                                                }
                                                                                                                v19 = v39.N1((char)var4_3, var5_4, var6_5);
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    v20 = var49_36;
lbl292:
                                                                                                                    // WatermarkWidget sources

                                                                                                                    if (a >= 0L) {
                                                                                                                        if (v20 == null) break block149;
                                                                                                                        if (!v19) break block150;
                                                                                                                    }
                                                                                                                    ** GOTO lbl311
                                                                                                                }
                                                                                                                catch (NumberFormatException v41) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                v19 = Mc.H((short)((short)var15_10), (short)((short)var16_11), (int)var17_12).options.jumpKey.isPressed();
                                                                                                            }
                                                                                                            catch (NumberFormatException v42) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                v20 = var49_36;
lbl311:
                                                                                                                // WatermarkWidget sources

                                                                                                                if (a >= 0L) {
                                                                                                                    if (v20 == null) break block151;
                                                                                                                    if (v19) break block152;
                                                                                                                }
                                                                                                                ** GOTO lbl330
                                                                                                            }
                                                                                                            catch (NumberFormatException v43) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            v19 = FlightEngine.k.R(var23_17, (byte)var24_18, var25_19);
                                                                                                        }
                                                                                                        catch (NumberFormatException v44) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            v20 = var49_36;
lbl330:
                                                                                                            // WatermarkWidget sources

                                                                                                            if (v20 == null) break block153;
                                                                                                            if (!v19) break block152;
                                                                                                        }
                                                                                                        catch (NumberFormatException v45) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        v19 = FlightEngine.k.d(var40_30);
                                                                                                    }
                                                                                                    catch (NumberFormatException v46) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                if (!v19) break block161;
                                                                                            }
                                                                                            var51_40 = MovementEngine.v.R((char)var35_26, (short)var36_27, var37_28, (double)FlightEngine.k.T(var42_31, (short)var43_32, var44_33) / 10.0);
                                                                                            e.setX(e.getX() + var51_40[0]);
                                                                                            e.setZ(e.getZ() + var51_40[1]);
                                                                                            v47 = e;
                                                                                            if (a <= 0L) break block175;
                                                                                            v47.setY(e.getY() + 0.003);
                                                                                            if (var49_36 != null) break block161;
                                                                                        }
                                                                                        v48 = Mc.f(var7_6).getRotationVec(RenderUtil.E.h(var47_35));
                                                                                        Intrinsics.checkNotNullExpressionValue(v48, (String)ElytraPredictUtil.a("y", (int)27623, (long)(6047562201759471640L ^ a)));
                                                                                        var51_41 = v48;
                                                                                        var52_46 = Math.hypot(var51_41.x, var51_41.z);
                                                                                        var54_47 = Math.hypot(e.getX(), e.getZ());
                                                                                        var56_48 = (float)(Math.pow(Math.cos(Math.toRadians(Mc.f(var7_6).getPitch())), WatermarkWidget.0) * Math.min(1.0, var51_41.length() / 0.4));
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    e.setY(e.getY() + (-0.08 + (double)var56_48 * 0.06));
                                                                                                    cfr_temp_0 = e.getY() - 0.0;
                                                                                                    v49 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                                    if (var49_36 == null) break block154;
                                                                                                    if (v49 >= 0) break block155;
                                                                                                }
                                                                                                catch (NumberFormatException v50) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                cfr_tempFixall = var52_46 - 0.0;
                                                                                                v49 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall > 0.0 ? 1 : -1);
                                                                                                v51 = var49_36;
                                                                                                if (a >= 0L) {
                                                                                                    if (v51 == null) break block154;
                                                                                                }
                                                                                                ** GOTO lbl402
                                                                                            }
                                                                                            catch (NumberFormatException v52) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            if (v49 <= 0) break block155;
                                                                                        }
                                                                                        catch (NumberFormatException v53) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        var57_45 = e.getY() * -0.1 * (double)var56_48;
                                                                                        e.setY(e.getY() + var57_45);
                                                                                        e.setX(e.getX() + var51_41.x * var57_45 / var52_46);
                                                                                        e.setZ(e.getZ() + var51_41.z * var57_45 / var52_46);
                                                                                    }
                                                                                    v49 = (cfr_temp_2 = Mc.f(var7_6).getPitch() - 0.0f) == 0.0f ? 0 : (cfr_temp_2 < 0.0f ? -1 : 1);
                                                                                }
                                                                                try {
                                                                                    v51 = var49_36;
lbl402:
                                                                                    // WatermarkWidget sources

                                                                                    if (a >= 0L) {
                                                                                        if (v51 == null) break block156;
                                                                                        if (v49 >= 0) break block157;
                                                                                    }
                                                                                    ** GOTO lbl421
                                                                                }
                                                                                catch (NumberFormatException v54) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                var57_45 = var54_47 * -Math.sin(Math.toRadians(Mc.f(var7_6).getPitch())) * 0.04;
                                                                                e.setY(e.getY() + var57_45 * 3.WatermarkWidget);
                                                                                e.setX(e.getX() - var51_41.x * var57_45 / var52_46);
                                                                                e.setZ(e.getZ() - var51_41.z * var57_45 / var52_46);
                                                                            }
                                                                            v49 = (cfr_temp_3 = var52_46 - 0.0) == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                                                                        }
                                                                        try {
                                                                            try {
                                                                                v51 = var49_36;
lbl421:
                                                                                // WatermarkWidget sources

                                                                                if (a >= 0L) {
                                                                                    if (v51 == null) break block158;
                                                                                    if (v49 <= 0) break block159;
                                                                                }
                                                                                ** GOTO lbl445
                                                                            }
                                                                            catch (NumberFormatException v55) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            e.setX(e.getX() + (var51_41.x / var52_46 * var54_47 - e.getX()) * 0.1);
                                                                            e.setZ(e.getZ() + (var51_41.z / var52_46 * var54_47 - e.getZ()) * 0.1);
                                                                        }
                                                                        catch (NumberFormatException v56) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v49 = (cfr_temp_4 = Mc.f(var7_6).getPitch() - 0.0f) == 0.0f ? 0 : (cfr_temp_4 > 0.0f ? 1 : -1);
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (a < 0L) break block160;
                                                                            v51 = var49_36;
lbl445:
                                                                            // WatermarkWidget sources

                                                                            if (v51 == null) break block160;
                                                                            if (v49 <= 0) break block161;
                                                                        }
                                                                        catch (NumberFormatException v57) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        v58 = e.getY();
                                                                        if (a <= 0L) break block162;
                                                                        v59 = 0.0;
                                                                        if (var49_36 == null) break block163;
                                                                    }
                                                                    catch (NumberFormatException v60) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    cfr_temp_5 = v58 - v59;
                                                                    v49 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 < 0.0 ? -1 : 1);
                                                                }
                                                                catch (NumberFormatException v61) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (a > 0L) {
                                                                            if (v49 >= 0) break block161;
                                                                            v49 = (double)FlightEngine.k.h((short)var26_20, (short)var27_21, var28_22);
                                                                        }
                                                                        v62 = var49_36;
                                                                        if (a >= 0L) {
                                                                            if (v62 == null) break block164;
                                                                        }
                                                                        ** GOTO lbl500
                                                                    }
                                                                    catch (NumberFormatException v63) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (v49 == false) break block161;
                                                                }
                                                                catch (NumberFormatException v64) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                cfr_temp_6 = var50_37 - 0.0f;
                                                                v49 = cfr_temp_6 == 0.0f ? 0 : (cfr_temp_6 < 0.0f ? -1 : 1);
                                                            }
                                                            catch (NumberFormatException v65) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            v62 = var49_36;
lbl500:
                                                            // WatermarkWidget sources

                                                            if (v62 == null) break block165;
                                                            if (v49 != false) break block166;
                                                        }
                                                        catch (NumberFormatException v66) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v49 = (double)true;
                                                        break block165;
                                                    }
                                                    v49 = (double)false;
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            block176: {
                                                                                if (a <= 0L) break block176;
                                                                                if (v49 != false) ** GOTO lbl579
                                                                                v49 = (double)FlightEngine.k.ju().C((int)((float)ElytraPredictUtil.b("o", (int)28214, (long)(6300820627915455218L ^ a)) * FlightEngine.k.c(var13_9)), var45_34);
                                                                            }
                                                                            if (var49_36 == null) break block167;
                                                                        }
                                                                        catch (NumberFormatException v67) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        if (v49 != false) {
                                                                        }
                                                                        ** GOTO lbl579
                                                                    }
                                                                    catch (NumberFormatException v68) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v49 = (double)ElytraPredictUtil.p.C((int)((float)ElytraPredictUtil.b("o", (int)22579, (long)(1825635222661336310L ^ a)) * FlightEngine.k.Nc((short)var18_13, var19_14, var20_15)), var45_34);
                                                                    if (a <= 0L || var49_36 == null) break block167;
                                                                }
                                                                catch (NumberFormatException v69) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (v49 != false) {
                                                                }
                                                                ** GOTO lbl579
                                                            }
                                                            catch (NumberFormatException v70) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v71 = FlightEngine.k;
                                                            if (a <= 0L || var49_36 == null) break block168;
                                                        }
                                                        catch (NumberFormatException v72) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (!v71.Y(var11_8)) break block169;
                                                    }
                                                    catch (NumberFormatException v73) {
                                                        throw new NumberFormatException();
                                                    }
                                                    e.setX(0.0);
                                                    e.setZ(0.0);
                                                }
                                                catch (NumberFormatException v74) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v71 = FlightEngine.k;
                                        }
                                        try {
                                            try {
                                                v71.ju().a();
                                                VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var7_6), ClientCommandC2SPacket.Mode.START_FALL_FLYING), var38_29);
                                                if (a >= 0L && var49_36 != null) break block161;
lbl579:
                                                // 4 sources

                                                v75 = FlightEngine.k.ju();
                                                if (var49_36 == null) break block170;
                                            }
                                            catch (NumberFormatException v76) {
                                                throw new NumberFormatException();
                                            }
                                            v49 = (double)v75.C((int)((float)ElytraPredictUtil.b("o", (int)28214, (long)(6300820627915455218L ^ a)) * FlightEngine.k.c(var13_9)), var45_34);
                                        }
                                        catch (NumberFormatException v77) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        if (v49 != false) break block161;
                                        e.setX(e.getX() - (double)var50_37 * Math.sin(Math.toRadians(Mc.f(var7_6).getYaw())) * (double)FlightEngine.k.T(var42_31, (short)var43_32, var44_33) / (double)20.0f);
                                        e.setZ(e.getZ() + (double)var50_37 * Math.cos(Math.toRadians(Mc.f(var7_6).getYaw())) * (double)FlightEngine.k.T(var42_31, (short)var43_32, var44_33) / (double)20.0f);
                                        v75 = ElytraPredictUtil.p;
                                    }
                                    catch (NumberFormatException v78) {
                                        throw new NumberFormatException();
                                    }
                                }
                                v75.a();
                            }
                            v47 = e;
                        }
                        v79 = v47.getX();
                        v59 = e.getZ();
                    }
                    v58 = Math.hypot(v79, v59);
                }
                var51_42 = v58;
                try {
                    try {
                        try {
                            if (var49_36 == null) break block171;
                            if (!FlightEngine.k.jL(var21_16)) break block172;
                        }
                        catch (NumberFormatException v80) {
                            throw new NumberFormatException();
                        }
                        if (a < 0L) break block171;
                        if (!(var51_42 > (double)FlightEngine.k.S(var29_23))) break block172;
                    }
                    catch (NumberFormatException v81) {
                        throw new NumberFormatException();
                    }
                    e.setX(e.getX() * (double)FlightEngine.k.S(var29_23) / var51_42);
                    e.setZ(e.getZ() * (double)FlightEngine.k.S(var29_23) / var51_42);
                }
                catch (NumberFormatException v82) {
                    throw new NumberFormatException();
                }
            }
            Mc.f(var7_6).setVelocity(e.getX(), e.getY(), e.getZ());
            e.cancel();
        }
    }

    @Override
    public void y(long a10, @NotNull AfterSendPacket event) {
        Intrinsics.checkNotNullParameter(event, (String)((Object)ElytraPredictUtil.a("y", (int)14225, (long)(0x2B6CAE6D3EC154C4L ^ a10))));
    }

    @Override
    public void D(long a10, @NotNull ReceivePacket e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void n(int a, @NotNull PlayerUpdateEvent e, char a, int a) {
        block27: {
            block26: {
                block25: {
                    block24: {
                        block23: {
                            block22: {
                                EnumHolder135 = var5_5 = (long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48;
                                Proxy = EnumHolder135 ^ 58482052186219L;
                                var7_6 = (int)(Proxy >>> 48);
                                var8_7 = (int)(Proxy << 16 >>> 32);
                                var9_8 = (int)(Proxy << 48 >>> 48);
                                var10_9 = EnumHolder135 ^ 134624137143367L;
                                var12_10 = EnumHolder135 ^ 37187476768485L;
                                var14_11 = EnumHolder135 ^ 49282346955065L;
                                var16_12 = EnumHolder135 ^ 45184560588667L;
                                ShaderManager = ReflectionInterop.a("A", (long)-4199236505887555815L, (long)var5_5);
                                Intrinsics.checkNotNullParameter(e, "e");
                                var18_13 = ShaderManager;
                                try {
                                    try {
                                        Internal36 = FlightEngine.k.N1((char)var7_6, var8_7, var9_8);
                                        if (var18_13 == null) break block22;
                                        if (Internal36 != 0) {
                                        }
                                        ** GOTO lbl97
                                    }
                                    catch (NumberFormatException ReflectionUtil156) {
                                        throw new NumberFormatException();
                                    }
                                    Internal36 = (int)RenderUtil01.O(FlightEngine.k.j(var14_11).y(), var10_9);
                                }
                                catch (NumberFormatException EnumHolder136) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    EnumHolder137 = var18_13;
                                    if (a <= 0) ** GOTO lbl58
                                    if (EnumHolder137 == null) break block23;
                                    if (Internal36 != 0) {
                                    }
                                    ** GOTO lbl97
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                                cfr_temp_0 = MovementEngine.v.s() - 0.0;
                                Internal36 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                            }
                            catch (NumberFormatException RenderUtil08) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                try {
                                    if (a <= 0) break block24;
                                    EnumHolder137 = var18_13;
lbl58:
                                    // WatermarkWidget sources

                                    if (EnumHolder137 == null) break block24;
                                    if (Internal36 > 0) {
                                    }
                                    ** GOTO lbl97
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new NumberFormatException();
                                }
                                v10 = Mc.f(var12_10);
                                if (var18_13 == null) break block25;
                            }
                            catch (NumberFormatException v11) {
                                throw new NumberFormatException();
                            }
                            Internal36 = (int)v10.isGliding();
                        }
                        catch (NumberFormatException v12) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (Internal36 != 0) break block26;
                        ElytraSwap.P.x(true);
                        VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var12_10), ClientCommandC2SPacket.Mode.START_FALL_FLYING), var16_12);
                        v10 = Mc.f(var12_10);
                    }
                    catch (NumberFormatException v13) {
                        throw new NumberFormatException();
                    }
                }
                v10.startGliding();
            }
            var19_14 = 0.05 * (double)Math.min((float)(Mc.Z() - ElytraPredictUtil.w.D()) / 100.0f, 1.0f);
            try {
                Mc.f(var12_10).setVelocity(0.0, Math.min(Mc.f((long)var12_10).getVelocity().y + var19_14, 1.0), 0.0);
                if (a <= '\u0000' || var18_13 != null) break block27;
lbl97:
                // 4 sources

                ElytraPredictUtil.ReflectionUtil163.a();
            }
            catch (NumberFormatException v14) {
                throw new NumberFormatException();
            }
        }
    }

    @Override
    public void l(long l10) {
    }

    @Override
    public void y(long l10) {
    }

    @Override
    public void B(long a10, @NotNull FireWorkVelocityEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void o(@NotNull SetPoseEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void n(@NotNull ReceivePacket e, long a) {
        block20: {
            block23: {
                block24: {
                    block22: {
                        block21: {
                            block19: {
                                EnumHolder135 = a;
                                var4_3 = EnumHolder135 ^ 70833019100709L;
                                var6_4 = EnumHolder135 ^ 30575427173511L;
                                var8_5 = EnumHolder135 ^ 25078178171739L;
                                Proxy = ReflectionInterop.a("A", (long)-4621983245509704325L, (long)a);
                                Intrinsics.checkNotNullParameter(e, "e");
                                var10_6 = Proxy;
                                try {
                                    try {
                                        ShaderManager = e.getPacket() instanceof EntityTrackerUpdateS2CPacket;
                                        if (var10_6 == null) break block19;
                                        if (ShaderManager == 0) break block20;
                                    }
                                    catch (NumberFormatException Internal36) {
                                        throw new NumberFormatException();
                                    }
                                    ShaderManager = ((EntityTrackerUpdateS2CPacket)e.getPacket()).id();
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    EnumHolder136 = var10_6;
                                    if (a >= 0L) {
                                        if (EnumHolder136 == null) break block21;
                                        if (ShaderManager != Mc.f(var6_4).getId()) break block20;
                                    }
                                    ** GOTO lbl48
                                }
                                catch (NumberFormatException EnumHolder137) {
                                    throw new NumberFormatException();
                                }
                                ShaderManager = (int)RenderUtil01.O(FlightEngine.k.j(var8_5).y(), var4_3);
                            }
                            catch (NumberFormatException ReflectionUtil157) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                EnumHolder136 = var10_6;
lbl48:
                                // WatermarkWidget sources

                                if (a >= 0L) {
                                    if (EnumHolder136 == null) break block22;
                                    if (ShaderManager == 0) break block20;
                                }
                                ** GOTO lbl68
                            }
                            catch (NumberFormatException RenderUtil08) {
                                throw new NumberFormatException();
                            }
                            ItemUtil10 = ((EntityTrackerUpdateS2CPacket)e.getPacket()).trackedValues();
                            Intrinsics.checkNotNullExpressionValue(ItemUtil10, (String)ElytraPredictUtil.a("y", (int)28352, (long)(7412451266170765534L ^ a)));
                            ShaderManager = (int)((Collection)ItemUtil10).isEmpty();
                        }
                        catch (NumberFormatException v10) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        EnumHolder136 = var10_6;
lbl68:
                        // WatermarkWidget sources

                        if (EnumHolder136 == null) break block23;
                        if (ShaderManager != 0) break block24;
                    }
                    catch (NumberFormatException v11) {
                        throw new NumberFormatException();
                    }
                    ShaderManager = 1;
                    break block23;
                }
                ShaderManager = 0;
            }
            try {
                if (ShaderManager != 0) {
                    e.cancel();
                }
            }
            catch (NumberFormatException v12) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ElytraPredictUtil.d = new HashMap<K, V>(13);
                    var11 = KeyCombiner.a(6600730889063710465L, 1087773660313870864L, MethodHandles.lookup().lookupClass()).a(169832359113824L) ^ 132453980695589L;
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
                    var20_3 = new String[3];
                    var18_4 = 0;
                    var17_5 = "wv(\u00be\u0096\u009ek\u00db\r\u00b5\u0090\u00ed\u00bbwXR\u00a8\u00bf\u00a9\u00d5\u00e4\u001cU\u00c9\u00b5\u0010\u00a4\u00d6o\"J\u00a5\f\u00ae\u00af\u00f7\u00901\u00dcK\u0010\u00b2l~\u0007\u00cd\u00bem\u00ed\u00a9\u0081\u0003\u00a8\u0087\u00af\u00de\u00da(@\u0098<\u00dc\u0082~\u00b1A\u00cd\u00fe\u0085s\u00b5\u00dc\u00d2\u00a9\u00ef\u0002}\u0082\u00de\u0018\u000b@\u0005\b\u00e4NO_:\u00a1j\u0099\u00e3\f\u00f3\u00cc0\u001e";
                    var19_6 = "wv(\u00be\u0096\u009ek\u00db\r\u00b5\u0090\u00ed\u00bbwXR\u00a8\u00bf\u00a9\u00d5\u00e4\u001cU\u00c9\u00b5\u0010\u00a4\u00d6o\"J\u00a5\f\u00ae\u00af\u00f7\u00901\u00dcK\u0010\u00b2l~\u0007\u00cd\u00bem\u00ed\u00a9\u0081\u0003\u00a8\u0087\u00af\u00de\u00da(@\u0098<\u00dc\u0082~\u00b1A\u00cd\u00fe\u0085s\u00b5\u00dc\u00d2\u00a9\u00ef\u0002}\u0082\u00de\u0018\u000b@\u0005\b\u00e4NO_:\u00a1j\u0099\u00e3\f\u00f3\u00cc0\u001e".length();
                    var16_7 = 40;
                    var15_8 = -1;
lbl19:
                    // WatermarkWidget sources

                    while (true) {
                        continue;
                        break;
                    }
lbl21:
                    // 1 sources

                    while (true) {
                        var20_3[var18_4++] = ElytraPredictUtil.a(var21_9).intern();
                        if ((var15_8 += var16_7) < var19_6) {
                            var16_7 = var17_5.charAt(var15_8);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    Internal36 = ++var15_8;
                    var21_9 = var13Fixall.doFinal(var17_5.substring(Internal36, Internal36 + var16_7).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                ElytraPredictUtil.b = var20_3;
                ElytraPredictUtil.c = new String[3];
                ElytraPredictUtil.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                EnumHolder136 = new byte[8];
                EnumHolder137 = EnumHolder136;
                EnumHolder136[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    EnumHolder137 = EnumHolder137;
                    EnumHolder137[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "[>PC\u00a6X1?\u00c0\u00ce}FI\u00da\u001e\u0002\\\u0087\u001f+\u009a\u00a6\u00ee\u00e3";
                var5_15 = "[>PC\u00a6X1?\u00c0\u00ce}FI\u00da\u001e\u0002\\\u0087\u001f+\u009a\u00a6\u00ee\u00e3".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    ReflectionUtil157 = var6_12;
                    RenderUtil08 = var3_13++;
                    ItemUtil10 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl57:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "WatermarkWidget\u00c9\t\u0081V\blg\n\u00a9 \u00f8\t\u0019}-";
                    var5_15 = "WatermarkWidget\u00c9\t\u0081V\blg\n\u00a9 \u00f8\t\u0019}-".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        ReflectionUtil157 = var6_12;
                        RenderUtil08 = var3_13++;
                        ItemUtil10 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl70:
                // 1 sources

                while (true) {
                    ReflectionUtil157[RenderUtil08] = v11;
                    if (var2_16 < var5_15) ** continue;
                    break block14;
                    break;
                }
            }
            var8_18 = ItemUtil10;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v11 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl83:
                // 1 sources

                ** continue;
            }
        }
        ElytraPredictUtil.e = var6_12;
        ElytraPredictUtil.f = new Integer[5];
        ElytraPredictUtil.a = new ElytraPredictUtil();
        ElytraPredictUtil.p = new ReflectionUtil84();
        ElytraPredictUtil.w = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1091;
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
                throw new RuntimeException("su/catlean/ElytraPredictUtil", exception);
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
            ElytraPredictUtil.c[n11] = ElytraPredictUtil.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ElytraPredictUtil.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraPredictUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x77AB;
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
                throw new RuntimeException("su/catlean/ElytraPredictUtil", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ElytraPredictUtil.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ElytraPredictUtil.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ElytraPredictUtil" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ElytraPredictUtil.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ElytraPredictUtil.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

