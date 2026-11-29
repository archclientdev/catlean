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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ReconfiguringScreen;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.profiler.Profilers;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.client.InputEvent;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.FreecamStateEvent;
import su.catlean.api.event.events.player.KeyboardInputEvent;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.UpdateCrosshairTarget;
import su.catlean.api.event.events.render.SetupTerrainEvent;
import su.catlean.RenderUtil;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.mixins.accessors.KeyMappingAccessor;
import su.catlean.CategoryRegistry;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.InputManager;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;

public final class FreeCam
extends ModuleBase {
    @NotNull
    public static final FreeCam N;
    static final KProperty[] Q;
    @NotNull
    private static final LambdaFn33 C;
    @NotNull
    private static final LambdaFn33 n;
    @NotNull
    private static final BooleanSetting m;
    private static float P;
    private static float z;
    private static float T;
    private static float g;
    @NotNull
    private static Vec3d O;
    @NotNull
    private static Vec3d w;
    private static float K;
    private static float d;
    private static float U;
    @NotNull
    private static Vec3d i;
    @NotNull
    private static Rotation l;
    private static final long b;
    private static final String[] c;
    private static final String[] e;
    private static final Map f;
    private static final long[] k;
    private static final Integer[] o;
    private static final Map q;

    private FreeCam(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2DD69EBC21F6L;
        long cfr_ignored_0 = 0x3634D78DAAD8D86L ^ l10;
        super(l11, "free-cam", CategoryRegistry.m(), null, 4, null);
    }

    private final float w(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x2EFE0C40B659L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)C.k((short)n10, this, Q[0], (short)n11, n12)).floatValue();
    }

    private final float y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5AA665A2731EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)n.k((short)n10, this, Q[1], (short)n11, n12)).floatValue();
    }

    private final boolean v(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x398B690AE930L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (Boolean)m.k((short)n10, this, Q[WatermarkWidget], (short)n11, n12);
    }

    @Override
    public void n(long l10) {
        ClientPlayerEntity clientPlayerEntity;
        long l11;
        long l12;
        block8: {
            block9: {
                block7: {
                    MinecraftClient minecraftClient;
                    CallSite callSite;
                    block6: {
                        long l13 = l10;
                        l12 = l13 ^ 0x5D8B83D8A190L;
                        long l14 = l13 ^ 0x7F190925D143L;
                        int n10 = (int)(l14 >>> 48);
                        int n11 = (int)(l14 << 16 >>> 48);
                        int n12 = (int)(l14 << 32 >>> 32);
                        l11 = l13 ^ 0x22926D996761L;
                        callSite = ReflectionInterop.a("A", (long)-6737218643987558558L, (long)l10);
                        try {
                            try {
                                minecraftClient = Mc.H((short)n10, (short)n11, n12);
                                if (callSite == false) break block6;
                                if (minecraftClient.world == null) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            minecraftClient = Mc.H((short)n10, (short)n11, n12);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        clientPlayerEntity = minecraftClient.player;
                        if (callSite == false) break block8;
                        if (clientPlayerEntity != null) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                return;
            }
            Mc.H((short)((short)n10), (short)((short)n11), (int)n12).chunkCullingEnabled = false;
            z = Mc.f(l12).getPitch();
            P = Mc.f(l12).getYaw();
            g = z;
            T = P;
            O = new Vec3d(Mc.f(l12).getX(), Mc.f(l12).getY() + (double)Mc.f(l12).getEyeHeight(Mc.f(l12).getPose()), Mc.f(l12).getZ());
            w = new Vec3d(Mc.f(l12).getX(), Mc.f(l12).getY(), Mc.f(l12).getZ());
            clientPlayerEntity = Mc.f(l12);
        }
        Vec3d vec3d = clientPlayerEntity.getVelocity();
        Intrinsics.checkNotNullExpressionValue(vec3d, (String)((Object)FreeCam.b("g", (int)30103, (long)(0x433650FBEE7531D6L ^ l10))));
        i = vec3d;
        l = new Rotation(Mc.f(l12).getYaw(), Mc.f(l12).getPitch(), l11, false, null, (int)FreeCam.c("u", (int)28464, (long)(0x5345B02E6E510C76L ^ l10)), null);
    }

    @Override
    public void a(long l10) {
        block9: {
            long l11;
            block8: {
                Object object;
                block6: {
                    CallSite callSite;
                    long l12;
                    int n10;
                    block7: {
                        long l13 = l10;
                        long l14 = l13 ^ 0x5362FBB17FC1L;
                        n10 = (int)(l14 >>> 48);
                        l12 = l14 << 16 >>> 16;
                        l11 = l13 ^ 0xEF0A5DD38BAL;
                        long l15 = l13 ^ 0x2C622F204869L;
                        int n11 = (int)(l15 >>> 48);
                        int n12 = (int)(l15 << 16 >>> 48);
                        int n13 = (int)(l15 << 32 >>> 32);
                        long l16 = l13 ^ 0x7E98941CB19DL;
                        callSite = ReflectionInterop.a("A", (long)4299464494129485384L, (long)l10);
                        try {
                            object = this.O(l16);
                            if (callSite == false) break block6;
                            if (object) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        return;
                    }
                    try {
                        Mc.H((short)((short)n11), (short)((short)n12), (int)n13).chunkCullingEnabled = true;
                        object = callSite;
                        if (l10 < 0L) break block6;
                        if (!object) break block8;
                        object = this.v((short)n10, l12);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (!object) break block9;
                    Mc.f(l11).setVelocity(i);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            Mc.f(l11).rotate(l.M(), false, l.C(), false);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow(priority=10)
    private final void A(PlayerUpdateEvent var1Fixall) {
        block29: {
            block28: {
                block27: {
                    block26: {
                        block24: {
                            block25: {
                                block22: {
                                    EnumHolder135 = var2_2 = FreeCam.b ^ 136874727243804L;
                                    Proxy = EnumHolder135 ^ 625877682636L;
                                    var4_3 = (int)(Proxy >>> 32);
                                    var5_4 = (int)(Proxy << 32 >>> 40);
                                    var6_5 = (int)(Proxy << 56 >>> 56);
                                    var7_6 = EnumHolder135 ^ 1490367620690L;
                                    var9_7 = EnumHolder135 ^ 46822578936970L;
                                    ShaderManager = EnumHolder135 ^ 8826993650777L;
                                    var11_8 = (int)(ShaderManager >>> 48);
                                    var12_9 = (int)(ShaderManager << 16 >>> 48);
                                    var13_10 = (int)(ShaderManager << 32 >>> 32);
                                    var14_11 = EnumHolder135 ^ 53462405062950L;
                                    Internal36 = EnumHolder135 ^ 79502897278336L;
                                    var16_12 = (int)(Internal36 >>> 32);
                                    var17_13 = (int)(Internal36 << 32 >>> 48);
                                    var18_14 = (int)(Internal36 << 48 >>> 48);
                                    var19_15 = EnumHolder135 ^ 106044890629272L;
                                    ReflectionUtil156 = EnumHolder135 ^ 105452430904715L;
                                    var21_16 = (int)(ReflectionUtil156 >>> 56);
                                    var22_17 = ReflectionUtil156 << 8 >>> 8;
                                    var25_18 = 45;
                                    try {
                                        block23: {
                                            try {
                                                try {
                                                    try {
                                                        if (var25_18 == 0) break block22;
                                                        if (Mc.H((short)((short)var11_8), (short)((short)var12_9), (int)var13_10).world == null) break block23;
                                                    }
                                                    catch (NumberFormatException EnumHolder136) {
                                                        throw new NumberFormatException();
                                                    }
                                                    EnumHolder137 = Mc.H((short)var11_8, (short)var12_9, var13_10);
                                                    if (var25_18 == 0) break block24;
                                                }
                                                catch (NumberFormatException ReflectionUtil157) {
                                                    throw new NumberFormatException();
                                                }
                                                if (EnumHolder137.player != null) break block25;
                                            }
                                            catch (NumberFormatException RenderUtil08) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        this.l(var4_3, var5_4, (byte)var6_5);
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new NumberFormatException();
                                    }
                                }
                                return;
                            }
                            EnumHolder137 = Mc.H((short)var11_8, (short)var12_9, var13_10);
                        }
                        try {
                            try {
                                v10 = EnumHolder137.currentScreen instanceof LevelLoadingScreen;
                                if (var25_18 == 0) break block26;
                                if (!v10) {
                                }
                                ** GOTO lbl85
                            }
                            catch (NumberFormatException v11) {
                                throw new NumberFormatException();
                            }
                            v10 = Mc.H((short)((short)var11_8), (short)((short)var12_9), (int)var13_10).currentScreen instanceof ReconfiguringScreen;
                        }
                        catch (NumberFormatException v12) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        if (!v10) break block27;
lbl85:
                        // WatermarkWidget sources

                        this.l(var4_3, var5_4, (byte)var6_5);
                    }
                    catch (NumberFormatException v13) {
                        throw new NumberFormatException();
                    }
                }
                FreeCam.T = FreeCam.P;
                FreeCam.g = FreeCam.z;
                FreeCam.P = Mc.f(var9_7).getYaw();
                FreeCam.z = Mc.f(var9_7).getPitch();
                5564324538512344130L ^ var2_2;
                var26_19 = MovementEngine.H(MovementEngine.v, this.w(var19_15), false, FreeCam.K, FreeCam.d, 0.0f, 16, var14_11, null);
                try {
                    try {
                        FreeCam.w = FreeCam.O;
                        v14 = FreeCam.O.add(var26_19[0], (double)FreeCam.U, var26_19[1]);
                        4370959478671642952L ^ var2_2;
                        Intrinsics.checkNotNullExpressionValue(v14, "add(...)");
                        FreeCam.O = v14;
                        v15 = Mc.H((short)((short)var11_8), (short)((short)var12_9), (int)var13_10).crosshairTarget;
                        if (var25_18 == 0) break block28;
                        if (v15 == null) break block29;
                    }
                    catch (NumberFormatException v16) {
                        throw new NumberFormatException();
                    }
                    v17 = Mc.H((short)((short)var11_8), (short)((short)var12_9), (int)var13_10).crosshairTarget;
                    v15 = v17;
                    Intrinsics.checkNotNull(v17);
                }
                catch (NumberFormatException v18) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (v15.getPos() == null || MovementEngine.v.Y(var16_12, (short)var17_13, (short)var18_14)) break block29;
            }
            catch (NumberFormatException v19) {
                throw new NumberFormatException();
            }
            v20 = Mc.H((short)((short)var11_8), (short)((short)var12_9), (int)var13_10).crosshairTarget;
            Intrinsics.checkNotNull(v20);
            v21 = v20.getPos();
            1724312062223314370L ^ var2_2;
            Intrinsics.checkNotNullExpressionValue(v21, "getLocation(...)");
            var24_20 = v21;
            InputManager.Z.j(var7_6, Rotation.g.Q((byte)var21_16, var22_17, var24_20), 0);
        }
    }

    @Flow
    private final void T(SetupTerrainEvent setupTerrainEvent) {
        block8: {
            block6: {
                long l10;
                long l11 = l10 = b ^ 0x5E10807B56D0L;
                long l12 = l11 ^ 0x22FD9833DF00L;
                int n10 = (int)(l12 >>> 32);
                int n11 = (int)(l12 << 32 >>> 40);
                int n12 = (int)(l12 << 56 >>> 56);
                long l13 = l11 ^ 0x2A6B10D67A95L;
                int n13 = (int)(l13 >>> 48);
                int n14 = (int)(l13 << 16 >>> 48);
                int n15 = (int)(l13 << 32 >>> 32);
                int n16 = 45;
                try {
                    block7: {
                        try {
                            try {
                                if (n16 == 0) break block6;
                                if (Mc.H((short)((short)n13), (short)((short)n14), (int)n15).world == null) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (Mc.H((short)((short)n13), (short)((short)n14), (int)n15).player != null) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    this.l(n10, n11, (byte)n12);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            return;
        }
        setupTerrainEvent.cancel();
    }

    @Flow
    private final void G(FreecamStateEvent freecamStateEvent) {
        long l10;
        int n10;
        int n11;
        int n12;
        long l11;
        long l12;
        long l13;
        block8: {
            block6: {
                long l14;
                long l15 = l14 = b ^ 0x2ACDB2C0ADL;
                long l16 = l15 ^ 0x7CC7D5FA497DL;
                int n13 = (int)(l16 >>> 32);
                int n14 = (int)(l16 << 32 >>> 40);
                int n15 = (int)(l16 << 56 >>> 56);
                l13 = l15 ^ 0x2C5874DE93A5L;
                l12 = l15 ^ 0x735E536FED7CL;
                l11 = l15 ^ 0xE577BE7A550L;
                long l17 = l15 ^ 0x6736228722DBL;
                n12 = (int)(l17 >>> 48);
                n11 = (int)(l17 << 16 >>> 32);
                n10 = (int)(l17 << 48 >>> 48);
                l10 = l15 ^ 0x800C254CC54L;
                long l18 = l15 ^ 0x74515D1FECE8L;
                int n16 = (int)(l18 >>> 48);
                int n17 = (int)(l18 << 16 >>> 48);
                int n18 = (int)(l18 << 32 >>> 32);
                int n19 = 45;
                try {
                    block7: {
                        try {
                            try {
                                if (n19 == 0) break block6;
                                if (Mc.H((short)((short)n16), (short)((short)n17), (int)n18).world == null) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (Mc.H((short)((short)n16), (short)((short)n17), (int)n18).player != null) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    this.l(n13, n14, (byte)n15);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            return;
        }
        freecamStateEvent.cancel();
        freecamStateEvent.setX(this.h(l12));
        freecamStateEvent.setY(this.H(l11));
        freecamStateEvent.setZ(this.J((short)n12, n11, (char)n10));
        freecamStateEvent.setYaw(this.u(l13));
        freecamStateEvent.setPitch(this.e(l10));
    }

    @Flow
    private final void L(UpdateCrosshairTarget updateCrosshairTarget) {
        long l10;
        int n10;
        int n11;
        int n12;
        long l11;
        long l12;
        long l13;
        long l14;
        block10: {
            MinecraftClient minecraftClient;
            int n13;
            int n14;
            int n15;
            block11: {
                block8: {
                    long l15;
                    long l16 = l15 = b ^ 0x7D09CF697703L;
                    long l17 = l16 ^ 0x1E4D721FED3L;
                    int n16 = (int)(l17 >>> 32);
                    int n17 = (int)(l17 << 32 >>> 40);
                    int n18 = (int)(l17 << 56 >>> 56);
                    l14 = l16 ^ 0x517B7605240BL;
                    l13 = l16 ^ 0xE7D51B45AD2L;
                    l12 = l16 ^ 0x7374793C12FEL;
                    l11 = l16 ^ 0x7523C08F7BFAL;
                    long l18 = l16 ^ 0x1A15205C9575L;
                    n12 = (int)(l18 >>> 48);
                    n11 = (int)(l18 << 16 >>> 32);
                    n10 = (int)(l18 << 48 >>> 48);
                    long l19 = l16 ^ 0x9725FC45B46L;
                    n15 = (int)(l19 >>> 48);
                    n14 = (int)(l19 << 16 >>> 48);
                    n13 = (int)(l19 << 32 >>> 32);
                    l10 = l16 ^ 0x1BE0B4AF5A4AL;
                    int n19 = 45;
                    try {
                        block9: {
                            try {
                                try {
                                    try {
                                        if (n19 == 0) break block8;
                                        if (Mc.H((short)((short)n15), (short)((short)n14), (int)n13).world == null) break block9;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    minecraftClient = Mc.H((short)n15, (short)n14, n13);
                                    if (n19 == 0) break block10;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (minecraftClient.player != null) break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        this.l(n16, n17, (byte)n18);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                return;
            }
            Profilers.get().pop();
            updateCrosshairTarget.cancel();
            minecraftClient = Mc.H((short)n15, (short)n14, n13);
        }
        minecraftClient.crosshairTarget = MovementEngine.v.Q(this.u(l14), this.e(l11), this.h(l13), this.H(l12), l10, this.J((short)n12, n11, (char)n10));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void D(InputEvent var1Fixall) {
        block152: {
            block151: {
                block150: {
                    block149: {
                        block148: {
                            block147: {
                                block146: {
                                    block135: {
                                        block144: {
                                            block145: {
                                                block142: {
                                                    block143: {
                                                        block140: {
                                                            block141: {
                                                                block138: {
                                                                    block139: {
                                                                        block136: {
                                                                            block137: {
                                                                                block123: {
                                                                                    block124: {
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
                                                                                                                                block122: {
                                                                                                                                    block120: {
                                                                                                                                        block121: {
                                                                                                                                            block118: {
                                                                                                                                                block119: {
                                                                                                                                                    block116: {
                                                                                                                                                        block117: {
                                                                                                                                                            block114: {
                                                                                                                                                                block115: {
                                                                                                                                                                    block112: {
                                                                                                                                                                        block113: {
                                                                                                                                                                            block111: {
                                                                                                                                                                                block109: {
                                                                                                                                                                                    block110: {
                                                                                                                                                                                        block108: {
                                                                                                                                                                                            block106: {
                                                                                                                                                                                                EnumHolder135 = var2_2 = FreeCam.b ^ 41554209896272L;
                                                                                                                                                                                                Proxy = EnumHolder135 ^ 98020006035072L;
                                                                                                                                                                                                var4_3 = (int)(Proxy >>> 32);
                                                                                                                                                                                                var5_4 = (int)(Proxy << 32 >>> 40);
                                                                                                                                                                                                var6_5 = (int)(Proxy << 56 >>> 56);
                                                                                                                                                                                                var7_6 = EnumHolder135 ^ 85338307425939L;
                                                                                                                                                                                                ShaderManager = EnumHolder135 ^ 89818625628949L;
                                                                                                                                                                                                var9_7 = (int)(ShaderManager >>> 48);
                                                                                                                                                                                                var10_8 = (int)(ShaderManager << 16 >>> 48);
                                                                                                                                                                                                var11_9 = (int)(ShaderManager << 32 >>> 32);
                                                                                                                                                                                                Internal36 = EnumHolder135 ^ 26896263789655L;
                                                                                                                                                                                                var12_10 = (int)(Internal36 >>> 48);
                                                                                                                                                                                                var13_11 = (int)(Internal36 << 16 >>> 48);
                                                                                                                                                                                                var14_12 = (int)(Internal36 << 32 >>> 32);
                                                                                                                                                                                                var15_13 = 45;
                                                                                                                                                                                                try {
                                                                                                                                                                                                    block107: {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                if (var15_13 == 0) break block106;
                                                                                                                                                                                                                if (Mc.H((short)((short)var9_7), (short)((short)var10_8), (int)var11_9).world == null) break block107;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            catch (NumberFormatException ReflectionUtil156) {
                                                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                                                            }
                                                                                                                                                                                                            if (Mc.H((short)((short)var9_7), (short)((short)var10_8), (int)var11_9).player != null) break block108;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (NumberFormatException EnumHolder136) {
                                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                    this.l(var4_3, var5_4, (byte)var6_5);
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (NumberFormatException EnumHolder137) {
                                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                            return;
                                                                                                                                                                                        }
                                                                                                                                                                                        try {
                                                                                                                                                                                            ReflectionUtil157 = var1Fixall.getKey();
                                                                                                                                                                                            RenderUtil08 = -1;
                                                                                                                                                                                            if (var15_13 == 0) break block109;
                                                                                                                                                                                            if (ReflectionUtil157 != RenderUtil08) break block110;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (NumberFormatException ItemUtil10) {
                                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                                        }
                                                                                                                                                                                        return;
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        v10 = Mc.H((short)((short)var9_7), (short)((short)var10_8), (int)var11_9).options.forwardKey;
                                                                                                                                                                                        76123479491504146L ^ var2_2;
                                                                                                                                                                                        Intrinsics.checkNotNull(v10, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.KeyMappingAccessor");
                                                                                                                                                                                        ReflectionUtil157 = ((KeyMappingAccessor)v10).getKey().getCode();
                                                                                                                                                                                        if (var15_13 == 0) break block111;
                                                                                                                                                                                        RenderUtil08 = var1Fixall.getKey();
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (NumberFormatException v11) {
                                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                                ReflectionUtil157 = ReflectionUtil157 == RenderUtil08 ? 1 : 0;
                                                                                                                                                                            }
                                                                                                                                                                            var16_14 = ReflectionUtil157;
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    v12 = Mc.H((short)((short)var9_7), (short)((short)var10_8), (int)var11_9).options.backKey;
                                                                                                                                                                                    3396509980906695502L ^ var2_2;
                                                                                                                                                                                    Intrinsics.checkNotNull(v12, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.KeyMappingAccessor");
                                                                                                                                                                                    v13 = ((KeyMappingAccessor)v12).getKey().getCode();
                                                                                                                                                                                    if (var15_13 == 0) break block112;
                                                                                                                                                                                    if (v13 != var1Fixall.getKey()) break block113;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException v14) {
                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                }
                                                                                                                                                                                v13 = 1;
                                                                                                                                                                                break block112;
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException v15) {
                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        v13 = 0;
                                                                                                                                                                    }
                                                                                                                                                                    var17_15 = v13;
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            v16 = Mc.H((short)((short)var9_7), (short)((short)var10_8), (int)var11_9).options.leftKey;
                                                                                                                                                                            3396509980906695502L ^ var2_2;
                                                                                                                                                                            Intrinsics.checkNotNull(v16, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.KeyMappingAccessor");
                                                                                                                                                                            v17 = ((KeyMappingAccessor)v16).getKey().getCode();
                                                                                                                                                                            if (var15_13 == 0) break block114;
                                                                                                                                                                            if (v17 != var1Fixall.getKey()) break block115;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException v18) {
                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                        }
                                                                                                                                                                        v17 = 1;
                                                                                                                                                                        break block114;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NumberFormatException v19) {
                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                v17 = 0;
                                                                                                                                                            }
                                                                                                                                                            var18_16 = v17;
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    v20 = Mc.H((short)((short)var9_7), (short)((short)var10_8), (int)var11_9).options.rightKey;
                                                                                                                                                                    3396509980906695502L ^ var2_2;
                                                                                                                                                                    Intrinsics.checkNotNull(v20, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.KeyMappingAccessor");
                                                                                                                                                                    v21 = ((KeyMappingAccessor)v20).getKey().getCode();
                                                                                                                                                                    if (var15_13 == 0) break block116;
                                                                                                                                                                    if (v21 != var1Fixall.getKey()) break block117;
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException v22) {
                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                }
                                                                                                                                                                v21 = 1;
                                                                                                                                                                break block116;
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException v23) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        v21 = 0;
                                                                                                                                                    }
                                                                                                                                                    var19_17 = v21;
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            v24 = Mc.H((short)((short)var9_7), (short)((short)var10_8), (int)var11_9).options.jumpKey;
                                                                                                                                                            3396509980906695502L ^ var2_2;
                                                                                                                                                            Intrinsics.checkNotNull(v24, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.KeyMappingAccessor");
                                                                                                                                                            v25 = ((KeyMappingAccessor)v24).getKey().getCode();
                                                                                                                                                            if (var15_13 == 0) break block118;
                                                                                                                                                            if (v25 != var1Fixall.getKey()) break block119;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException v26) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        v25 = 1;
                                                                                                                                                        break block118;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException v27) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                v25 = 0;
                                                                                                                                            }
                                                                                                                                            var20_18 = v25;
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    v28 = Mc.H((short)((short)var9_7), (short)((short)var10_8), (int)var11_9).options.sneakKey;
                                                                                                                                                    3396509980906695502L ^ var2_2;
                                                                                                                                                    Intrinsics.checkNotNull(v28, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.KeyMappingAccessor");
                                                                                                                                                    v29 = ((KeyMappingAccessor)v28).getKey().getCode();
                                                                                                                                                    if (var15_13 == 0) break block120;
                                                                                                                                                    if (v29 != var1Fixall.getKey()) break block121;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException v30) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                                v29 = 1;
                                                                                                                                                break block120;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v31) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        v29 = 0;
                                                                                                                                    }
                                                                                                                                    var21_19 = v29;
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            v32 = var1Fixall.getAction();
                                                                                                                                            v33 = InputEvent.Action.Press;
                                                                                                                                            if (var15_13 == 0) break block122;
                                                                                                                                            if (v32 != v33) {
                                                                                                                                            }
                                                                                                                                            ** GOTO lbl234
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v34) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                        v32 = var1Fixall.getAction();
                                                                                                                                        v33 = InputEvent.Action.Hold;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v35) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                if (var15_13 == 0) break block123;
                                                                                                                                                if (v32 != v33) break block124;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException v36) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
lbl234:
                                                                                                                                            // WatermarkWidget sources

                                                                                                                                            v37 = var16_14;
                                                                                                                                            if (var15_13 == 0) break block125;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException v38) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                        if (v37 == 0) break block126;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException v39) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                    FreeCam.K = 1.0f;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException v40) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                            }
                                                                                                                            v37 = var17_15;
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                if (var15_13 == 0) break block127;
                                                                                                                                if (v37 == 0) break block128;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException v41) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                            FreeCam.K = -1.0f;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v42) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v37 = var18_16;
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (var15_13 == 0) break block129;
                                                                                                                        if (v37 == 0) break block130;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v43) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    FreeCam.d = 1.0f;
                                                                                                                }
                                                                                                                catch (NumberFormatException v44) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            v37 = var19_17;
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (var15_13 == 0) break block131;
                                                                                                                if (v37 == 0) break block132;
                                                                                                            }
                                                                                                            catch (NumberFormatException v45) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            FreeCam.d = -1.0f;
                                                                                                        }
                                                                                                        catch (NumberFormatException v46) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    v37 = var20_18;
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        if (var15_13 == 0) break block133;
                                                                                                        if (v37 == 0) break block134;
                                                                                                    }
                                                                                                    catch (NumberFormatException v47) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    FreeCam.U = this.y(var7_6);
                                                                                                }
                                                                                                catch (NumberFormatException v48) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            v37 = var21_19;
                                                                                        }
                                                                                        try {
                                                                                            if (v37 != 0) {
                                                                                                FreeCam.U = -this.y(var7_6);
                                                                                            }
                                                                                        }
                                                                                        catch (NumberFormatException v49) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    v32 = var1Fixall.getAction();
                                                                                    v33 = InputEvent.Action.Release;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            if (v32 != v33) break block135;
                                                                                            v50 = var16_14;
                                                                                            if (var15_13 == 0) break block136;
                                                                                        }
                                                                                        catch (NumberFormatException v51) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        if (v50 == 0) break block137;
                                                                                    }
                                                                                    catch (NumberFormatException v52) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    FreeCam.K = 0.0f;
                                                                                }
                                                                                catch (NumberFormatException v53) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            v50 = var17_15;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (var15_13 == 0) break block138;
                                                                                if (v50 == 0) break block139;
                                                                            }
                                                                            catch (NumberFormatException v54) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            FreeCam.K = 0.0f;
                                                                        }
                                                                        catch (NumberFormatException v55) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v50 = var18_16;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (var15_13 == 0) break block140;
                                                                        if (v50 == 0) break block141;
                                                                    }
                                                                    catch (NumberFormatException v56) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    FreeCam.d = 0.0f;
                                                                }
                                                                catch (NumberFormatException v57) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            v50 = var19_17;
                                                        }
                                                        try {
                                                            try {
                                                                if (var15_13 == 0) break block142;
                                                                if (v50 == 0) break block143;
                                                            }
                                                            catch (NumberFormatException v58) {
                                                                throw new NumberFormatException();
                                                            }
                                                            FreeCam.d = 0.0f;
                                                        }
                                                        catch (NumberFormatException v59) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    v50 = var20_18;
                                                }
                                                try {
                                                    try {
                                                        if (var15_13 == 0) break block144;
                                                        if (v50 == 0) break block145;
                                                    }
                                                    catch (NumberFormatException v60) {
                                                        throw new NumberFormatException();
                                                    }
                                                    FreeCam.U = 0.0f;
                                                }
                                                catch (NumberFormatException v61) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v50 = var21_19;
                                        }
                                        try {
                                            try {
                                                if (var15_13 == 0) break block146;
                                                if (v50 == 0) break block135;
                                            }
                                            catch (NumberFormatException v62) {
                                                throw new NumberFormatException();
                                            }
                                            FreeCam.U = 0.0f;
                                        }
                                        catch (NumberFormatException v63) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    MovementEngine.v.q((char)var12_10, (short)var13_11, var14_12);
                                    v50 = var16_14;
                                }
                                try {
                                    if (var15_13 == 0) break block147;
                                    if (v50 == 0) {
                                    }
                                    ** GOTO lbl514
                                }
                                catch (NumberFormatException v64) {
                                    throw new NumberFormatException();
                                }
                                v50 = var17_15;
                            }
                            try {
                                if (var15_13 == 0) break block148;
                                if (v50 == 0) {
                                }
                                ** GOTO lbl514
                            }
                            catch (NumberFormatException v65) {
                                throw new NumberFormatException();
                            }
                            v50 = var18_16;
                        }
                        try {
                            if (var15_13 == 0) break block149;
                            if (v50 == 0) {
                            }
                            ** GOTO lbl514
                        }
                        catch (NumberFormatException v66) {
                            throw new NumberFormatException();
                        }
                        v50 = var19_17;
                    }
                    try {
                        if (var15_13 == 0) break block150;
                        if (v50 == 0) {
                        }
                        ** GOTO lbl514
                    }
                    catch (NumberFormatException v67) {
                        throw new NumberFormatException();
                    }
                    v50 = var20_18;
                }
                try {
                    if (var15_13 == 0) break block151;
                    if (v50 == 0) {
                    }
                    ** GOTO lbl514
                }
                catch (NumberFormatException v68) {
                    throw new NumberFormatException();
                }
                v50 = var21_19;
            }
            try {
                if (v50 == 0) break block152;
lbl514:
                // 6 sources

                var1Fixall.cancel();
            }
            catch (NumberFormatException v69) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    public final void K(@NotNull KeyboardInputEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        e10.cancel();
    }

    @Flow(priority=-10)
    private final void S(MoveEvent moveEvent) {
        long l10;
        int n10;
        block11: {
            block9: {
                long l11;
                long l12 = l11 = b ^ 0x41CED58CC55L;
                long l13 = l12 ^ 0x78F1F5104585L;
                int n11 = (int)(l13 >>> 32);
                int n12 = (int)(l13 << 32 >>> 40);
                int n13 = (int)(l13 << 56 >>> 56);
                long l14 = l12 ^ 0xF67A964D7B8L;
                n10 = (int)(l14 >>> 48);
                l10 = l14 << 16 >>> 16;
                long l15 = l12 ^ 0x70677DF5E010L;
                int n14 = (int)(l15 >>> 48);
                int n15 = (int)(l15 << 16 >>> 48);
                int n16 = (int)(l15 << 32 >>> 32);
                int n17 = 0;
                try {
                    block10: {
                        try {
                            try {
                                if (n17 != 0) break block9;
                                if (Mc.H((short)((short)n14), (short)((short)n15), (int)n16).world == null) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (Mc.H((short)((short)n14), (short)((short)n15), (int)n16).player != null) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    this.l(n11, n12, (byte)n13);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            return;
        }
        try {
            if (this.v((short)n10, l10)) {
                moveEvent.setX(0.0);
                moveEvent.setY(0.0);
                moveEvent.setZ(0.0);
                moveEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void o(SendPacket sendPacket) {
        block19: {
            SendPacket sendPacket2;
            block21: {
                boolean bl2;
                int n10;
                block20: {
                    MinecraftClient minecraftClient;
                    long l10;
                    int n11;
                    block18: {
                        long l11;
                        long l12 = l11 = b ^ 0x29DDBB2E2901L;
                        long l13 = l12 ^ 0x22A6FF1232ECL;
                        n11 = (int)(l13 >>> 48);
                        l10 = l13 << 16 >>> 16;
                        long l14 = l12 ^ 0x5DA62B830544L;
                        int n12 = (int)(l14 >>> 48);
                        int n13 = (int)(l14 << 16 >>> 48);
                        int n14 = (int)(l14 << 32 >>> 32);
                        n10 = 45;
                        try {
                            try {
                                minecraftClient = Mc.H((short)n12, (short)n13, n14);
                                if (n10 == 0) break block18;
                                if (minecraftClient.player == null) break block19;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            minecraftClient = Mc.H((short)n12, (short)n13, n14);
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                try {
                                    if (minecraftClient.world == null) break block19;
                                    bl2 = this.v((short)n11, l10);
                                    if (n10 == 0) break block20;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (!bl2) break block19;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            sendPacket2 = sendPacket;
                            if (n10 == 0) break block21;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = sendPacket2.getPacket() instanceof PlayerMoveC2SPacket;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    block22: {
                        try {
                            try {
                                if (bl2) break block22;
                                sendPacket2 = sendPacket;
                                if (n10 == 0) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!(sendPacket2.getPacket() instanceof PlayerInputC2SPacket)) break block19;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    sendPacket2 = sendPacket;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            sendPacket2.cancel();
        }
    }

    private final float u(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5668D3FE46DDL;
        return RenderUtil.E.i(T, P, ProjectionUtil.A.s(l11));
    }

    private final float e(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x72306574192CL;
        return RenderUtil.E.i(g, z, ProjectionUtil.A.s(l11));
    }

    private final double h(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x96EF44F3804L;
        return RenderUtil.E.s(FreeCam.w.x, FreeCam.O.x, ProjectionUtil.A.s(l11));
    }

    private final double H(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7467DCC77028L;
        return RenderUtil.E.s(FreeCam.w.y, FreeCam.O.y, ProjectionUtil.A.s(l11));
    }

    private final double J(short s10, int n10, char c10) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)c10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x1D0685A7F7A3L;
        return RenderUtil.E.s(FreeCam.w.z, FreeCam.O.z, ProjectionUtil.A.s(l11));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        FreeCam.b = KeyCombiner.a(-7831168808539999015L, 4160754055701438418L, MethodHandles.lookup().lookupClass()).a(139159848759504L);
                        EnumHolder135 = var20 = FreeCam.b ^ 137134783747811L;
                        var22Fixall = EnumHolder135 ^ 8452908870761L;
                        var24_2 = EnumHolder135 ^ 70830874399944L;
                        var26_3 = EnumHolder135 ^ 93775678655620L;
                        var28_4 = EnumHolder135 ^ 22438793685215L;
                        FreeCam.f = new HashMap<K, V>(13);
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
                        var18_7 = new String[17];
                        var16_8 = 0;
                        var15_9 = "\u00ef\u00185|r\u0011\u00aa\u0089\nO\u00b6\u00ef\u0017;~\u0005\u0010\u0000\u0019@!+>\u0080\u00af\u009ac\n\u0011x\u009f`U\u0010\u008b\u0088\u00fc\u00e8\u00b04\u00048z\u00bdCU\u00b8\u0000i[\u0010oo\u00f7\u00beO\u00c9$_\u00f0lE\u00afg\u0003g\u00a3 \u00fb2\u008fg7\u0080\u0091\u00ab\u00c7\u00f9\u00e2\u0018\u00ccy\u00aa\u0004\u008e\u008e\u00c7S,1\u00aa\u00d8\u001f\u00a7\u00d4\u00f5\u0019\u00ef\u00d8\u0000\u0010\u00b7\u00f1\u00fc\u00d3nSq\u009b\u00b1\u0019\u00e4\ToolSaver\u00b0\u00d9\u0001(\u00aa\u00cd\u0019\u00b5%j\u009dj3\u00cfQ7+vhQ\u00d7\u00fd\u0016pD\b\u000e\u00e1(m3O\u00d83\u001e\u00da\u00f69\u000f\u008b-\u00e5YF\u0010]\u0098\u00cd\u00b0\u00be\u00b9\u00d2\u00d0pt\u00bb\u00eb\u00b7UKc\u0018\u00fe%u\u00be\u00d9W2Yx\u00d7a$\u00a8^\u00fb\u00d8\u009b\u00f0\u008e7>p\u0093\u00b0\u0018\u00f0f\u0094\u008a\u00ad5c-\u0006\u00c8\u0099s\u0010\u000eo\u00ff=<\u00c0\u008a\u0091\u00fb\u00dd.(:]\u00f0\u00f4(\u00c66\u00f0\u008b\u008eU\u00fe>\u00e2\u00da\u0082\u009f\u00e3\u00ac\b\u0086\u00cf1\u00eb9w\u00e5:\u00ff\u0018RT\u00ea>j[c\u00f8w\u0085 &\u001a\u0014\u00ce\u001d=\u00b3\u00cbik\u00d7}H\u00dcc\u00aaM@\u00b4VN\u00ef\u0089\u00bf\u00c3\u0088\u00cbT\u00ae\u00ed^r .\u00d5H\u0094L\u00fen\u00ccx\u001e\u0010\u0080\u00c4\u00e2.]X\b\u00e2\u00d1\u00aa\u0013\u0090\u00129\u00d7\u0081Y\u00d8\u00d3\u0084\u00c5\u0080\u0099\u00c9D \u0018\u00bc}\u0004\u00b1lZ\u00dc.\u00a0\u0010\u0094d(?\u00a2\u009b\u00bd\u00de\u00c1\u0015\u00fa\u00bd\u00adY`n\u009dW\u00a3jF\u00ba\u0019br\u00ea\u00996\u00db\u0010#\u001f:\u00af\u0019ck\u00d4\u0000\u0007G\u00dd\u00c8Z\u0005%\u0010\u0085+\u00e8\u00f61\u00f1\\ej\u00e0\u00c1\u00b3\u00ec`\u008b\u0081\r\u00a9\u00cbJ5\u00e4v.+\u0081\u0095\u00ba\u009aE\u0012\u00d6\u00f3\u00f4\u0010\u0018sm\u00a39\u00ad\"\u00e0\u00fdON\u00e8WL\u0095\u00ac\u00edq\b\u00050\u0004#\u00b64\u00e1]\u00cb1\u000e\u00e9\u0010\u008d\u0001X\u007f|y\u0012p\u009e\u0080uJ\u00834k\u0082";
                        var17_10 = "\u00ef\u00185|r\u0011\u00aa\u0089\nO\u00b6\u00ef\u0017;~\u0005\u0010\u0000\u0019@!+>\u0080\u00af\u009ac\n\u0011x\u009f`U\u0010\u008b\u0088\u00fc\u00e8\u00b04\u00048z\u00bdCU\u00b8\u0000i[\u0010oo\u00f7\u00beO\u00c9$_\u00f0lE\u00afg\u0003g\u00a3 \u00fb2\u008fg7\u0080\u0091\u00ab\u00c7\u00f9\u00e2\u0018\u00ccy\u00aa\u0004\u008e\u008e\u00c7S,1\u00aa\u00d8\u001f\u00a7\u00d4\u00f5\u0019\u00ef\u00d8\u0000\u0010\u00b7\u00f1\u00fc\u00d3nSq\u009b\u00b1\u0019\u00e4\ToolSaver\u00b0\u00d9\u0001(\u00aa\u00cd\u0019\u00b5%j\u009dj3\u00cfQ7+vhQ\u00d7\u00fd\u0016pD\b\u000e\u00e1(m3O\u00d83\u001e\u00da\u00f69\u000f\u008b-\u00e5YF\u0010]\u0098\u00cd\u00b0\u00be\u00b9\u00d2\u00d0pt\u00bb\u00eb\u00b7UKc\u0018\u00fe%u\u00be\u00d9W2Yx\u00d7a$\u00a8^\u00fb\u00d8\u009b\u00f0\u008e7>p\u0093\u00b0\u0018\u00f0f\u0094\u008a\u00ad5c-\u0006\u00c8\u0099s\u0010\u000eo\u00ff=<\u00c0\u008a\u0091\u00fb\u00dd.(:]\u00f0\u00f4(\u00c66\u00f0\u008b\u008eU\u00fe>\u00e2\u00da\u0082\u009f\u00e3\u00ac\b\u0086\u00cf1\u00eb9w\u00e5:\u00ff\u0018RT\u00ea>j[c\u00f8w\u0085 &\u001a\u0014\u00ce\u001d=\u00b3\u00cbik\u00d7}H\u00dcc\u00aaM@\u00b4VN\u00ef\u0089\u00bf\u00c3\u0088\u00cbT\u00ae\u00ed^r .\u00d5H\u0094L\u00fen\u00ccx\u001e\u0010\u0080\u00c4\u00e2.]X\b\u00e2\u00d1\u00aa\u0013\u0090\u00129\u00d7\u0081Y\u00d8\u00d3\u0084\u00c5\u0080\u0099\u00c9D \u0018\u00bc}\u0004\u00b1lZ\u00dc.\u00a0\u0010\u0094d(?\u00a2\u009b\u00bd\u00de\u00c1\u0015\u00fa\u00bd\u00adY`n\u009dW\u00a3jF\u00ba\u0019br\u00ea\u00996\u00db\u0010#\u001f:\u00af\u0019ck\u00d4\u0000\u0007G\u00dd\u00c8Z\u0005%\u0010\u0085+\u00e8\u00f61\u00f1\\ej\u00e0\u00c1\u00b3\u00ec`\u008b\u0081\r\u00a9\u00cbJ5\u00e4v.+\u0081\u0095\u00ba\u009aE\u0012\u00d6\u00f3\u00f4\u0010\u0018sm\u00a39\u00ad\"\u00e0\u00fdON\u00e8WL\u0095\u00ac\u00edq\b\u00050\u0004#\u00b64\u00e1]\u00cb1\u000e\u00e9\u0010\u008d\u0001X\u007f|y\u0012p\u009e\u0080uJ\u00834k\u0082".length();
                        var14_11 = 16;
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
                            var18_7[var16_8++] = FreeCam.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u0089\u00fc\f\u0096\u00d3\u00b6\u00d2c\u0091\u00f2\u00e1}\u00ac\u0083\u00f2w\u00de\u00ed\u008bZ\u00cf\u00ee\u0004\u00e2ep\u00f9\u00c1\u001dr\u0095p\u0084\u00b5b3\u00b9?\u00ec\u0013I\u00f5\u00cf\u00f5\u0081*9\u00d1.\u00a9\u00b3-C\u00b8DwyC\u00b7\u0084\u00aeq\u00fa\u0016J\u00d2`AutoMine\u00ae@B\u00ba\u00dd\u0094\u00baHW\u0014\u00fcI\u009bN\u00bd\u00c4_e\u00b4#\u00ea\u00d8q\u0011\u00c0}e\b\u009f\u00beU+\u00a8\u00a1GI\u001b\u0080\u00ed^\u00d1<\u00c1!\u00c1x\u0090\u0004U\u00b2A/\u00b6\u00a3\u00ef=\r\u00d9\u00d1\u008bT\u0086\u00fa\u0010\u008e\u00f1\u00d9\u0010\t<\u0019$\u00cd\u007f\u00f8\b`\u00baH\u0092\u0001\u0098\u0014 ";
                            var17_10 = "\u0089\u00fc\f\u0096\u00d3\u00b6\u00d2c\u0091\u00f2\u00e1}\u00ac\u0083\u00f2w\u00de\u00ed\u008bZ\u00cf\u00ee\u0004\u00e2ep\u00f9\u00c1\u001dr\u0095p\u0084\u00b5b3\u00b9?\u00ec\u0013I\u00f5\u00cf\u00f5\u0081*9\u00d1.\u00a9\u00b3-C\u00b8DwyC\u00b7\u0084\u00aeq\u00fa\u0016J\u00d2`AutoMine\u00ae@B\u00ba\u00dd\u0094\u00baHW\u0014\u00fcI\u009bN\u00bd\u00c4_e\u00b4#\u00ea\u00d8q\u0011\u00c0}e\b\u009f\u00beU+\u00a8\u00a1GI\u001b\u0080\u00ed^\u00d1<\u00c1!\u00c1x\u0090\u0004U\u00b2A/\u00b6\u00a3\u00ef=\r\u00d9\u00d1\u008bT\u0086\u00fa\u0010\u008e\u00f1\u00d9\u0010\t<\u0019$\u00cd\u007f\u00f8\b`\u00baH\u0092\u0001\u0098\u0014 ".length();
                            var14_11 = 136;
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
                            var18_7[var16_8++] = FreeCam.b(var19_13).intern();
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
                FreeCam.c = var18_7;
                FreeCam.e = new String[17];
                FreeCam.q = new HashMap<K, V>(13);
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
                var6_16 = new long[5];
                var3_17 = 0;
                var4_18 = "g|\u00c4\u001e\u007f\u0015\u0085\u00a1v\u0083\u00d2I/.\u0094\u009b\u0011K\u00c5\u00e9\u0011\u0081\u00b8\u0019";
                var5_19 = "g|\u00c4\u001e\u007f\u0015\u0085\u00a1v\u0083\u00d2I/.\u0094\u009b\u0011K\u00c5\u00e9\u0011\u0081\u00b8\u0019".length();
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
                    var4_18 = "0s\u0003|\u00c5\u0091\u00d2\u00de\u00a8\u008a\u00fc\u00f5|)^\u00c2";
                    var5_19 = "0s\u0003|\u00c5\u0091\u00d2\u00de\u00a8\u008a\u00fc\u00f5|)^\u00c2".length();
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
        FreeCam.k = var6_16;
        FreeCam.o = new Integer[5];
        var30_24 = new KProperty[3];
        5249922750155020420L ^ var20;
        5732789209733075196L ^ var20;
        var30_24[0] = Reflection.property1(new PropertyReference1Impl(FreeCam.class, "speed", "getSpeed()F", 0));
        4099941548479283254L ^ var20;
        6739572257066931527L ^ var20;
        var30_24[1] = Reflection.property1(new PropertyReference1Impl(FreeCam.class, "hspeed", "getHspeed()F", 0));
        4683936816763721049L ^ var20;
        6890175041690929648L ^ var20;
        var30_24[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(FreeCam.class, "freeze", "getFreeze()Z", 0));
        FreeCam.Q = var30_24;
        FreeCam.N = new FreeCam(var22Fixall);
        3590270483878886394L ^ var20;
        5464049659197677311L ^ var20;
        FreeCam.C = SettingFactory.g(FreeCam.N, "h-speed", 1.0f, RangesKt.rangeTo(0.1f, 3.0f), null, null, 24, var24_2, null);
        3886951336271489201L ^ var20;
        7454762907935084564L ^ var20;
        FreeCam.n = SettingFactory.g(FreeCam.N, "v-speed", 0.42f, RangesKt.rangeTo(0.1f, 3.0f), null, null, 24, var24_2, null);
        6911369948099921439L ^ var20;
        795269331530385837L ^ var20;
        FreeCam.m = SettingFactory.R(FreeCam.N, "freeze", true, null, null, 12, var28_4, null);
        v16 = Vec3d.ZERO;
        2254946676180335025L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v16, "ZERO");
        FreeCam.O = v16;
        v17 = Vec3d.ZERO;
        8367389937652861281L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v17, "ZERO");
        FreeCam.w = v17;
        v18 = Vec3d.ZERO;
        8367389937652861281L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v18, "ZERO");
        FreeCam.i = v18;
        795269331530385837L ^ var20;
        FreeCam.l = new Rotation(0.0f, 0.0f, var26_3, false, null, 12, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x67D1;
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
                throw new RuntimeException("su/catlean/FreeCam", exception);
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
            FreeCam.e[n11] = FreeCam.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = FreeCam.a(n10, l10);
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
            throw new RuntimeException("su/catlean/FreeCam" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x40DC;
        if (o[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = k[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])q.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/FreeCam", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            FreeCam.o[n11] = n12;
        }
        return o[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = FreeCam.b(n10, l10);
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
            throw new RuntimeException("su/catlean/FreeCam" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FreeCam.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FreeCam.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

