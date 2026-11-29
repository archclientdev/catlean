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
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.optionals.OptionalsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.EnumHolder08;
import su.catlean.api.event.events.client.TickEvent;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.network.SendPacket;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.render.Render3DEvent;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.Bind;
import su.catlean.CategoryRegistry;
import su.catlean.SettingGroup;
import su.catlean.ProjectionUtil;
import su.catlean.SettingFactory;
import su.catlean.EnumHolder108;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn30;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn36;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class Blink
extends ModuleBase {
    @NotNull
    public static final Blink B;
    static final KProperty[] w;
    @NotNull
    private static final LambdaFn29 s;
    @NotNull
    private static final LambdaFn41 O;
    @NotNull
    private static final LambdaFn41 Q;
    @NotNull
    private static final LambdaFn30 C;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final BooleanSetting t;
    @NotNull
    private static final BooleanSetting M;
    @NotNull
    private static final BooleanSetting v;
    @NotNull
    private static final LambdaFn33 e;
    @NotNull
    private static final LambdaFn36 N;
    @NotNull
    private static final BooleanSetting L;
    @NotNull
    private static final BooleanSetting T;
    @NotNull
    private static final BooleanSetting q;
    @NotNull
    private static Vec3d A;
    private static float x;
    private static boolean V;
    @NotNull
    private static final Queue U;
    @NotNull
    private static final Queue n;
    @NotNull
    private static final AtomicBoolean X;
    @Nullable
    private static Input o;
    @Nullable
    private static Vec3d f;
    private static boolean z;
    private static int Y;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final long[] i;
    private static final Integer[] k;
    private static final Map l;

    private Blink(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7B397D596806L;
        super(l11, (String)((Object)Blink.b("s", (int)2311, (long)(0x383CCA5A41D2CC38L ^ l10))), CategoryRegistry.c(), null, 4, null);
    }

    private final int w(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x292BFDBF2504L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)s.k((short)n10, this, w[0], (short)n11, n12)).intValue();
    }

    private final void Y(int n10, long l10, char c10) {
        long l11 = (l10 << 16 | (long)c10 << 48 >>> 48) ^ b;
        long l12 = l11 ^ 0x4920723CAC2FL;
        int n11 = (int)(l12 >>> 32);
        int n12 = (int)(l12 << 32 >>> 48);
        int n13 = (int)(l12 << 48 >>> 48);
        s.P(this, n11, w[0], (short)n12, n10, (short)n13);
    }

    @NotNull
    public final EnumHolder08 U(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x479C405A016L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder08)((Object)O.k((short)n10, this, w[1], (short)n11, n12));
    }

    public final void P(int a10, short a11, @NotNull EnumHolder08 ao2, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x6D18236C9DFCL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        CallSite callSite = ReflectionInterop.a("A", (long)-2402878428191584254L, (long)l10);
        Intrinsics.checkNotNullParameter((Object)ao2, (String)((Object)Blink.b("s", (int)31464, (long)(0x775CDFAA732A93A2L ^ l10))));
        CallSite callSite2 = callSite;
        try {
            O.P(this, n10, w[1], (short)n11, (Object)ao2, (short)n12);
            if (callSite2 == false) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-2443239138279547476L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private final EnumHolder08 W(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x7756C60942CEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder08)((Object)Q.k((short)n10, this, w[WatermarkWidget], (short)n11, n12));
    }

    private final void Y(int n10, byte by2, int n11, EnumHolder08 ao2) {
        long l10 = ((long)n10 << 32 | (long)by2 << 56 >>> 32 | (long)n11 << 40 >>> 40) ^ b;
        long l11 = l10 ^ 0x54945325CD97L;
        int n12 = (int)(l11 >>> 32);
        int n13 = (int)(l11 << 32 >>> 48);
        int n14 = (int)(l11 << 48 >>> 48);
        Q.P(this, n12, w[WatermarkWidget], (short)n13, (Object)ao2, (short)n14);
    }

    private final Bind P(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x582A7D8F81ABL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Bind)C.k((short)n10, this, w[3], (short)n11, n12);
    }

    private final boolean M(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6D025DAB6E0L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n10, this, w[4], (short)n11, n12);
    }

    private final boolean x(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4CA419D45CF1L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)t.k((short)n10, this, w[5], (short)n11, n12);
    }

    private final boolean f(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x46425226A3C7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)M.k((short)n10, this, w[Blink.c("g", (int)8818, (long)(0x7903A18D721ACBE5L ^ l10))], (short)n11, n12);
    }

    private final boolean e(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6D6984069DCDL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)v.k((short)n10, this, w[Blink.c("g", (int)15727, (long)(0x1E77B4B0B7D16AFCL ^ l10))], (short)n11, n12);
    }

    private final float r(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6F5DF8D3C553L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)e.k((short)n10, this, w[Blink.c("g", (int)17422, (long)(0x63C6A1554CDB4B1BL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final SettingGroup m(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x4BCCB24DBF37L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return (SettingGroup)N.k((short)n12, this, w[Blink.c("g", (int)25733, (long)(0x6462EAF031B691E7L ^ l10))], (short)n13, n14);
    }

    private final boolean y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x62F561D5632FL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)L.k((short)n10, this, w[Blink.c("g", (int)10303, (long)(0x65B4068CB5EF8155L ^ l10))], (short)n11, n12);
    }

    private final boolean K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x17603282F2C6L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)T.k((short)n10, this, w[Blink.c("g", (int)12536, (long)(0xBFB6FD6CCAE8867L ^ l10))], (short)n11, n12);
    }

    private final boolean J(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x2702F5878DE0L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return (Boolean)q.k((short)n11, this, w[Blink.c("g", (int)32202, (long)(0x65F800EF90BE3A7DL ^ l10))], (short)n12, n13);
    }

    @Nullable
    public final Vec3d p() {
        return f;
    }

    public final void Q(@Nullable Vec3d vec3d) {
        f = vec3d;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void n(long var1Fixall) {
        block24: {
            block25: {
                block22: {
                    block23: {
                        block20: {
                            block21: {
                                EnumHolder135 = var1Fixall;
                                Proxy = EnumHolder135 ^ 131458240902358L;
                                var3_2 = (int)(Proxy >>> 32);
                                var4_3 = (int)(Proxy << 32 >>> 40);
                                var5_4 = (int)(Proxy << 56 >>> 56);
                                var6_5 = EnumHolder135 ^ 102853793849744L;
                                ShaderManager = EnumHolder135 ^ 139745504383299L;
                                var8_6 = (int)(ShaderManager >>> 48);
                                var9_7 = (int)(ShaderManager << 16 >>> 48);
                                var10_8 = (int)(ShaderManager << 32 >>> 32);
                                var11_9 = EnumHolder135 ^ 109974564318850L;
                                var13_10 = EnumHolder135 ^ 112558296044150L;
                                var15_11 = ReflectionInterop.a("A", (long)-6706146256156070353L, (long)var1Fixall);
                                try {
                                    try {
                                        try {
                                            try {
                                                if (var15_11 != false) break block20;
                                                if (Mc.H((short)((short)var8_6), (short)((short)var9_7), (int)var10_8).player != null) {
                                                }
                                                ** GOTO lbl63
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw new NumberFormatException();
                                            }
                                            ReflectionUtil156 = Mc.H((short)var8_6, (short)var9_7, var10_8);
                                            if (var1Fixall <= 0L || var15_11 != false) break block21;
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                        if (ReflectionUtil156.world != null) {
                                        }
                                        ** GOTO lbl63
                                    }
                                    catch (NumberFormatException EnumHolder137) {
                                        throw new NumberFormatException();
                                    }
                                    ReflectionUtil156 = Mc.H((short)var8_6, (short)var9_7, var10_8);
                                }
                                catch (NumberFormatException ReflectionUtil157) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    RenderUtil08 = ReflectionUtil156.isIntegratedServerRunning();
                                    ItemUtil10 = var15_11;
                                    if (var1Fixall > 0L) {
                                        if (ItemUtil10 != false) break block22;
                                        if (!RenderUtil08) break block23;
                                    }
                                    ** GOTO lbl78
                                }
                                catch (NumberFormatException v10) {
                                    throw new NumberFormatException();
                                }
lbl63:
                                // 3 sources

                                this.l(var3_2, var4_3, (byte)var5_4);
                            }
                            catch (NumberFormatException v11) {
                                throw new NumberFormatException();
                            }
                        }
                        return;
                    }
                    Blink.n.clear();
                    RenderUtil08 = this.e(var13_10);
                }
                try {
                    try {
                        ItemUtil10 = var15_11;
lbl78:
                        // WatermarkWidget sources

                        if (ItemUtil10 != false) break block24;
                        if (!RenderUtil08) {
                        }
                        break block25;
                    }
                    catch (NumberFormatException v12) {
                        throw new NumberFormatException();
                    }
                    Blink.f = this.W(var11_9, (Entity)Mc.f(var6_5));
                }
                catch (NumberFormatException v13) {
                    throw new NumberFormatException();
                }
            }
            v14 = Mc.f(var6_5).getVelocity();
            Intrinsics.checkNotNullExpressionValue(v14, (String)Blink.b("s", (int)9263, (long)(2384430199615926745L ^ var1Fixall)));
            Blink.A = v14;
            Blink.x = Mc.f(var6_5).getYaw();
            RenderUtil08 = Mc.f(var6_5).isSprinting();
        }
        Blink.V = RenderUtil08;
        Mc.f((long)var6_5).input;
        Blink.X.set(false);
        Blink.U.clear();
        Blink.o = Mc.f((long)var6_5).input;
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void a(long var1Fixall) {
        block11: {
            block10: {
                EnumHolder135 = var1Fixall;
                var3_2 = EnumHolder135 ^ 139193785037213L;
                var5_3 = EnumHolder135 ^ 6848831035684L;
                var7_4 = ReflectionInterop.a("A", (long)4263897726775326089L, (long)var1Fixall);
                try {
                    try {
                        Proxy /* !! */  = this.O(var3_2);
                        if (var7_4 == false) break block10;
                        if (!Proxy /* !! */ ) break block11;
                    }
                    catch (NumberFormatException ShaderManager) {
                        throw new NumberFormatException();
                    }
                    while (true) {
                        Proxy /* !! */  = Blink.U.isEmpty();
                        break;
                    }
                }
                catch (NumberFormatException Internal36) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (var1Fixall > 0L) {
                    if (Proxy /* !! */ ) break block11;
                    ReflectionUtil156 = Blink.U.poll();
                    Intrinsics.checkNotNullExpressionValue(ReflectionUtil156, (String)Blink.b("s", (int)1572, (long)(4066636395037100766L ^ var1Fixall)));
                    VN0csc.G((Packet)ReflectionUtil156, var5_3);
                    Proxy /* !! */  = var7_4;
                }
                if (Proxy /* !! */ ) ** continue;
                if (var1Fixall > 0L) {
                    // empty if block
                }
            }
            catch (NumberFormatException EnumHolder136) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Flow
    private final void J(ReceivePacket var1Fixall) {
        block65: {
            block66: {
                block64: {
                    block56: {
                        block57: {
                            block62: {
                                block63: {
                                    block60: {
                                        block61: {
                                            block58: {
                                                block59: {
                                                    block54: {
                                                        block55: {
                                                            block52: {
                                                                block53: {
                                                                    EnumHolder135 = var2_2 = Blink.b ^ 63636984688806L;
                                                                    Proxy = EnumHolder135 ^ 131570122717462L;
                                                                    var4_3 = (int)(Proxy >>> 32);
                                                                    var5_4 = (int)(Proxy << 32 >>> 40);
                                                                    var6_5 = (int)(Proxy << 56 >>> 56);
                                                                    var7_6 = EnumHolder135 ^ 102999967247440L;
                                                                    var9_7 = EnumHolder135 ^ 31270522974397L;
                                                                    ShaderManager = EnumHolder135 ^ 48457891745691L;
                                                                    var11_8 = (int)(ShaderManager >>> 48);
                                                                    var12_9 = (int)(ShaderManager << 16 >>> 48);
                                                                    var13_10 = (int)(ShaderManager << 32 >>> 32);
                                                                    var14_11 = EnumHolder135 ^ 116436282270036L;
                                                                    var16_12 = 0;
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    Internal36 = var1Fixall.getPacket() instanceof PlayerPositionLookS2CPacket;
                                                                                    if (var16_12 != 0) break block52;
                                                                                    if (Internal36 == 0) break block53;
                                                                                }
                                                                                catch (NumberFormatException ReflectionUtil156) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                Internal36 = this.K(var9_7);
                                                                                if (var16_12 != 0) break block52;
                                                                            }
                                                                            catch (NumberFormatException EnumHolder136) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (Internal36 == 0) break block53;
                                                                        }
                                                                        catch (NumberFormatException EnumHolder137) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        this.l(var4_3, var5_4, (byte)var6_5);
                                                                    }
                                                                    catch (NumberFormatException ReflectionUtil157) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                Internal36 = var1Fixall.getPacket() instanceof EntityVelocityUpdateS2CPacket;
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (var16_12 != 0) break block54;
                                                                                    if (Internal36 == 0) break block55;
                                                                                }
                                                                                catch (NumberFormatException RenderUtil08) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                Internal36 = ((EntityVelocityUpdateS2CPacket)var1Fixall.getPacket()).getEntityId();
                                                                                if (var16_12 != 0) break block54;
                                                                            }
                                                                            catch (NumberFormatException ItemUtil10) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (Internal36 != Mc.f(var7_6).getId()) break block55;
                                                                        }
                                                                        catch (NumberFormatException v10) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        Internal36 = (int)this.y(var14_11);
                                                                        if (var16_12 != 0) break block54;
                                                                    }
                                                                    catch (NumberFormatException v11) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    if (Internal36 == 0) break block55;
                                                                }
                                                                catch (NumberFormatException v12) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                this.l(var4_3, var5_4, (byte)var6_5);
                                                            }
                                                            catch (NumberFormatException v13) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        Internal36 = var1Fixall.getPacket() instanceof ExplosionS2CPacket;
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (var16_12 != 0) break block56;
                                                                    if (Internal36 == 0) break block57;
                                                                }
                                                                catch (NumberFormatException v14) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                Internal36 = (int)this.y(var14_11);
                                                                if (var16_12 != 0) break block56;
                                                            }
                                                            catch (NumberFormatException v15) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (Internal36 == 0) break block57;
                                                        }
                                                        catch (NumberFormatException v16) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v17 = ((ExplosionS2CPacket)var1Fixall.getPacket()).playerKnockback();
                                                        1455703438820793838L ^ var2_2;
                                                        Intrinsics.checkNotNullExpressionValue(v17, "playerKnockback(...)");
                                                        v18 = (Vec3d)OptionalsKt.getOrNull(v17);
                                                        if (v18 == null) break block57;
                                                    }
                                                    catch (NumberFormatException v19) {
                                                        throw new NumberFormatException();
                                                    }
                                                    var17_13 = v18;
                                                    var18_14 = false;
                                                    try {
                                                        cfr_temp_0 = var17_13.x - 0.0;
                                                        v20 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                        if (var16_12 != 0) break block58;
                                                        if (v20 != false) break block59;
                                                    }
                                                    catch (NumberFormatException v21) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v20 = (double)true;
                                                    break block58;
                                                }
                                                v20 = (double)false;
                                            }
                                            try {
                                                try {
                                                    if (v20 != false) {
                                                        cfr_tempFixall = var17_13.y - 0.0;
                                                        v22 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                        if (var16_12 != 0) break block60;
                                                    }
                                                    ** GOTO lbl202
                                                }
                                                catch (NumberFormatException v23) {
                                                    throw new NumberFormatException();
                                                }
                                                if (v22 != false) break block61;
                                            }
                                            catch (NumberFormatException v24) {
                                                throw new NumberFormatException();
                                            }
                                            v22 = (double)true;
                                            break block60;
                                        }
                                        v22 = (double)false;
                                    }
                                    try {
                                        try {
                                            if (v22 != false) {
                                                cfr_temp_2 = var17_13.z - 0.0;
                                                v25 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                                if (var16_12 != 0) break block62;
                                            }
                                            ** GOTO lbl202
                                        }
                                        catch (NumberFormatException v26) {
                                            throw new NumberFormatException();
                                        }
                                        if (v25 != false) break block63;
                                    }
                                    catch (NumberFormatException v27) {
                                        throw new NumberFormatException();
                                    }
                                    v25 = (double)true;
                                    break block62;
                                }
                                v25 = (double)false;
                            }
                            try {
                                if (v25 != false) ** GOTO lbl208
lbl202:
                                // 3 sources

                                Blink.B.l(var4_3, var5_4, (byte)var6_5);
                            }
                            catch (NumberFormatException v28) {
                                throw new NumberFormatException();
                            }
                        }
                        Internal36 = var1Fixall.getPacket() instanceof OpenScreenS2CPacket;
                    }
                    try {
                        try {
                            try {
                                if (var16_12 != 0) break block64;
                                if (Internal36 == 0) break block65;
                            }
                            catch (NumberFormatException v29) {
                                throw new NumberFormatException();
                            }
                            v30 = this;
                            if (var16_12 != 0) break block66;
                        }
                        catch (NumberFormatException v31) {
                            throw new NumberFormatException();
                        }
                        Internal36 = (int)v30.J((char)var11_8, (short)var12_9, var13_10);
                    }
                    catch (NumberFormatException v32) {
                        throw new NumberFormatException();
                    }
                }
                if (Internal36 == 0) break block65;
                v30 = this;
            }
            v30.l(var4_3, var5_4, (byte)var6_5);
        }
    }

    /*
     * WARNING - void declaration
     */
    public final void i(char c10, int n10, char c11) {
        long l10;
        long l12 = l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ b;
        l12 = l12 ^ 0x50ADAFCEA750L;
        int n11 = (int)(l12 >>> 32);
        int n12 = (int)(l12 << 32 >>> 56);
        int n13 = (int)(l12 << 40 >>> 40);
        long l13 = l11 ^ 0x4D198ED7C6E8L;
        long l14 = l13 >>> 16;
        int n14 = (int)(l13 << 48 >>> 48);
        CallSite callSite = ReflectionInterop.a("A", (long)8613414548198964041L, (long)l10);
        this.Y((int)Blink.c("g", (int)26131, (long)(0x1D26F040D586A861L ^ l10)), l14, (char)n14);
        this.Y(n11, (byte)n12, n13, EnumHolder08.OFF);
        CallSite callSite2 = callSite;
        try {
            if (ReflectionInterop.a("A", (long)8587187161080099393L, (long)l10) == null) {
                void var12_11;
                ReflectionInterop.a("A", (int)(++var12_11), (long)8601979729732422660L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void g(SendPacket var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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

    @Flow
    private final void m(TickEvent tickEvent) {
        block8: {
            Blink kp2;
            int n10;
            int n11;
            int n12;
            block6: {
                long l10;
                long l11 = l10 = b ^ 0x51A89154196BL;
                long l12 = l11 ^ 0x1FE1BCE490DBL;
                n12 = (int)(l12 >>> 32);
                n11 = (int)(l12 << 32 >>> 40);
                n10 = (int)(l12 << 56 >>> 56);
                long l13 = l11 ^ 0x35E5BEFC459DL;
                long l14 = l11 ^ 0x458D8F3DCCBAL;
                int n13 = 0;
                try {
                    block7: {
                        try {
                            try {
                                kp2 = this;
                                if (n13 != 0) break block6;
                                if (!kp2.O(l14)) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!Mc.f(l13).isDead()) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    kp2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            kp2.l(n12, n11, (byte)n10);
        }
    }

    /*
     * Exception decompiling
     */
    @Flow
    private final void b(PlayerUpdateEvent var1Fixall) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [8[CASE]], but top level block is 6[TRYBLOCK]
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

    private final void L(long l10) {
        block11: {
            long l11 = l10 = b ^ l10;
            long l12 = l11 ^ 0x7754DF105D76L;
            long l13 = l11 ^ 0x73CEED1D451L;
            long l14 = l11 ^ 0x7F9EE4E97CE8L;
            CallSite callSite = ReflectionInterop.a("A", (long)6836483751917424709L, (long)l10);
            try {
                if (!this.O(l13)) {
                    return;
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            X.set(true);
            block6: while (true) {
                boolean bl2 = U.isEmpty();
                while (!bl2) {
                    CallSite callSite2;
                    block12: {
                        block13: {
                            Packet packet = (Packet)U.poll();
                            try {
                                try {
                                    Intrinsics.checkNotNull(packet);
                                    VN0csc.G(packet, l14);
                                    callSite2 = callSite;
                                    if (l10 >= 0L) {
                                        if (callSite2 == false) break block11;
                                        callSite2 = callSite;
                                    }
                                    if (l10 <= 0L) break block12;
                                    if (callSite2 == false) break block13;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl2 = packet instanceof PlayerMoveC2SPacket;
                                if (l10 <= 0L) continue;
                                if (!bl2) continue block6;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            f = new Vec3d(((PlayerMoveC2SPacket)packet).getX(Mc.f(l12).getX()), ((PlayerMoveC2SPacket)packet).getY(Mc.f(l12).getY()), ((PlayerMoveC2SPacket)packet).getZ(Mc.f(l12).getZ()));
                        }
                        callSite2 = callSite;
                    }
                    if (callSite2 == false) break block6;
                    continue block6;
                }
                break;
            }
            X.set(false);
            U.clear();
            if (l10 > 0L) {
                // empty if block
            }
        }
    }

    private final void v(long l10) {
        block12: {
            CallSite callSite;
            long l11;
            block11: {
                block10: {
                    long l12 = l10 = b ^ l10;
                    long l13 = l12 ^ 0x601B41CBB035L;
                    long l14 = l12 ^ 0x4289CB36C0E6L;
                    int n10 = (int)(l14 >>> 48);
                    int n11 = (int)(l14 << 16 >>> 48);
                    int n12 = (int)(l14 << 32 >>> 32);
                    l11 = l12 ^ 0x68D17A3291ABL;
                    CallSite callSite2 = ReflectionInterop.a("A", (long)-5502547104857359098L, (long)l10);
                    U.clear();
                    callSite = callSite2;
                    try {
                        ClientPlayerEntity clientPlayerEntity;
                        try {
                            ClientPlayerEntity clientPlayerEntity2 = Mc.f(l13);
                            Vec3d vec3d = f;
                            Intrinsics.checkNotNull(vec3d);
                            double d10 = vec3d.getX();
                            Vec3d vec3d2 = f;
                            Intrinsics.checkNotNull(vec3d2);
                            double d11 = vec3d2.getY();
                            Vec3d vec3d3 = f;
                            Intrinsics.checkNotNull(vec3d3);
                            clientPlayerEntity2.setPos(d10, d11, vec3d3.getZ());
                            Mc.f(l13).setVelocity(A);
                            Mc.f(l13).setYaw(x);
                            Mc.f(l13).setSprinting(V);
                            clientPlayerEntity = Mc.f(l13);
                            if (callSite == false) break block10;
                            clientPlayerEntity.setSneaking(false);
                            Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.sneakKey.setPressed(false);
                            if (o == null) break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        clientPlayerEntity = Mc.f(l13);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                Input input = o;
                Intrinsics.checkNotNull(input);
                clientPlayerEntity.input = input;
            }
            X.set(true);
            block6: while (!n.isEmpty()) {
                try {
                    Object e10 = n.poll();
                    Intrinsics.checkNotNullExpressionValue(e10, (String)((Object)Blink.b("s", (int)27316, (long)(0x6DCC49D8F500EEF3L ^ l10))));
                    VN0csc.G((Packet)e10, l11);
                    do {
                        CallSite callSite3 = callSite;
                        if (l10 > 0L) {
                            if (callSite3 == false) break block12;
                            callSite3 = callSite;
                        }
                        if (callSite3 != false) continue block6;
                    } while (l10 < 0L);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            X.set(false);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps AutoArmor return sites
     */
    @Flow
    private final void B(Render3DEvent render3DEvent) {
        Vec3d vec3d;
        boolean bl2;
        int n10;
        long l10;
        long l11;
        long l12;
        long l13;
        block10: {
            long l14 = l13 = b ^ 0x74773E19B791L;
            long l15 = l14 ^ 0x405736F5F3ACL;
            l12 = l14 ^ 0x545F6DA0F028L;
            l11 = l14 ^ 0x103A11B1EB67L;
            long l16 = l14 ^ 0x605220706240L;
            l10 = l14 ^ 0x29B4E0BE6475L;
            n10 = 0;
            try {
                try {
                    bl2 = this.O(l16);
                    if (n10 != 0) break block10;
                    if (!bl2) return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = this.M(l15);
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if (!bl2) return;
            vec3d = f;
            if (vec3d == null) return;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Vec3d vec3d2 = vec3d;
        boolean bl3 = false;
        try {
            try {
                if (n10 != 0) return;
                if (Intrinsics.areEqual(f, B.W(l10, (Entity)Mc.f(l11)))) return;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            long cfr_ignored_0 = 0x74D0F0F2494B0D86L ^ l13;
            ProjectionUtil.R(ProjectionUtil.A, render3DEvent.getStack(), vec3d2, (PlayerEntity)Mc.f(l11), 0.45f, false, l12, 16, null);
            return;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private static final boolean R() {
        boolean bl2;
        block2: {
            block3: {
                long l10 = b ^ 0x4B4A80A4DA5L;
                long l11 = l10 ^ 0x7AE09CE8E389L;
                int n10 = 0;
                try {
                    bl2 = B.x(l11);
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

    private static final boolean H() {
        long l10 = b ^ 0x228D869842A0L;
        long l11 = l10 ^ 0x7D142FA82DB0L;
        return B.e(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Blink.b = KeyCombiner.a(98884795912328237L, 5916610669508834209L, MethodHandles.lookup().lookupClass()).a(835692541188L);
                        EnumHolder135 = var20 = Blink.b ^ 74036123867907L;
                        var22Fixall = EnumHolder135 ^ 68549529267097L;
                        Proxy = EnumHolder135 ^ 107643716562882L;
                        var24_2 = (int)(Proxy >>> 32);
                        var25_3 = (int)(Proxy << 32 >>> 48);
                        var26_4 = (int)(Proxy << 48 >>> 48);
                        var27_5 = EnumHolder135 ^ 121715976530041L;
                        ShaderManager = EnumHolder135 ^ 26203801326411L;
                        var29_6 = (int)(ShaderManager >>> 32);
                        var30_7 = (int)(ShaderManager << 32 >>> 48);
                        var31_8 = (int)(ShaderManager << 48 >>> 48);
                        var32_9 = EnumHolder135 ^ 14836625194650L;
                        var34_10 = EnumHolder135 ^ 47358231650988L;
                        var36_11 = EnumHolder135 ^ 84814366300488L;
                        Internal36 = EnumHolder135 ^ 64224787584745L;
                        var38_12 = (int)(Internal36 >>> 32);
                        var39_13 = (int)(Internal36 << 32 >>> 32);
                        var40_14 = EnumHolder135 ^ 27627568293215L;
                        Blink.g = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)0, (long)4962770311212504929L, (long)var20);
                        var11_15 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ReflectionUtil156 = SecretKeyFactory.getInstance("DES");
                        EnumHolder136 = new byte[8];
                        EnumHolder137 = EnumHolder136;
                        EnumHolder136[0] = (byte)(var20 >>> 56);
                        for (var12_16 = 1; var12_16 < 8; ++var12_16) {
                            EnumHolder137 = EnumHolder137;
                            EnumHolder137[var12_16] = (byte)(var20 << var12_16 * 8 >>> 56);
                        }
                        var11_15.init(WatermarkWidget, (Key)ReflectionUtil156.generateSecret(new DESKeySpec(EnumHolder137)), new IvParameterSpec(new byte[8]));
                        var18_17 = new String[46];
                        var16_18 = 0;
                        var15_19 = "3\u00fc}\u00ce\u00f6\u00da\u00ce\u00ad\u0084`\u00aaS\u00f6\u007fy\u008c\u00b1\u00bd\u00e5\u0019\u00b72\u0011(\u000e\u00ba\u00f4\u00e7\u00f5\u00ee\u009e&\u00182\u00d1\u00df\u00be\u008az\u00d8\u00e0\u00b0\u00ad\u0099\u00ddm\u0005\u00ed\u00d8Q\u00ffDu\u00d2./\u00f2\u0018\u00a9\u000f\u00ab\u0081Z\u00dd\u0000\u0088\u00a7\u00b4\b\u00c9G\u00e9\u008eg\u009b\u00b0 \u00d4\u00ee\u00b6\u0011\u001d8\u00e18\u00ac$\u00cb\u008fB\u009b\u00d5\u00a9\u0000\u00cf\u00dd\u00e7>\u00deu\u0001\u0004\u000eI\u009ct\u00ec\u00cdg\u00b6!\u00a3\u00b2p\u00c7\u00ea\r]Mu9\u00bd\u0003T\u0011\u008c\u00e5\u00ae\u00f5\u00ef\u00de6c\u00f7\t=@X\u001e\u0010\u009b\u009bx\u0094GQ\u0002P\u00cbq\\I\u00a9\u00b9\u009f\u00fa\u0018\u00c2z'\u00ff8H\u00e4\bf\u00f7R\u00e1\u00d0\u008d\u00fb\u00c4\u0082\u0082j\u00a1B\u009f\u00f1\u00f7(h\u009d}\u00161)z\u00b6\u0084\u0002;_\u00e0l\u0012\u00d8\u00ce\u00f5k\u00da\u00fb\u00ec?KUM\u001a\u00bc\t\u0010T\u00bc{'\r\u00c3\u00b5\u00b1\u0082\u00fc %\u008d\u00b1\u00aeY]\u00dc\u0011y&\u0003\u009c\u00b5U\u00a0J\u0085\u0003n\u00e33\u00e4\u00c1z\u00bc\u00d6\u008aMa*\u00d6\u008a\u0098\u009eq\u00f4@\u00fd\u009d(=I\u009fyU\u00e2\u009b\u00d2\u00b4\u0092\"\u0083V6\u0012Re\u00b0\u00b5\u0084\u0084G\u00fd\u009c\u001a\u00fe\u00b0x\u00b2vE\u00ef\u0094u\u00fe\u00d1N1\u00ea\u0005[\u00b8\u001dF\u0003\u00ab\u00fc\u00ab\u00a1\u00b2\u0097\u001a\u00df~\u00bc\u00c0\u00d6C\u00b7\u00dc\u0094\u00e5\u00f6}\u0013\u0018\u00e9\u00f5\u00b94T+[\u00f9</\u00fe\u00bb\u0015\u00a0\u00bd\u00ea\u00f0?\u00e9\f<Jxq\u00ebv\u00aa\u00ed\u00f6\u00c8\u00b0\u00bd\u00d4\u00aeU\u00cc-\u0093\u009f\u00fe\u00cb\u00c4\u000b\u0093{\u0092\u0010`\u00be\u0083\u0001h\u0000\u00cd\u00f5\u00e4\u00b3]\u00c4^_\u0091a\u00a9\u00b4E\u00de\u0093h\u0091\u0081V\u00b9\u00d1\u0013\u00ed\u008f\u0003\u008d(\u00feD\u0011FD\u00d3\u00f8\u00e7\u009d\u00e3\u00cb\u00ae\u00f7:V0w2*mR\u008f\u001e\u00b1\u00b6\u00c9m\u00a4\u00d8/\u00ba6\u007f\u0087\u0012Q\u00a8q\u00bd\u00bd\u0010\u00c8\u008e\u009e>\u00d4\u0095F\u00c3\u00ce&,\u00cc\u00978\u001f\u00e0(u\u00e1_q/f\u00dc3\u0003a\u00cb\u0007\u00a7\u00d9$zr\u0019\u00fc\u009f\u00d9\r\u00b6ki2\u0094\u00ef\u00d9\u0010\u00ce\u00e8\u00cd\u00c2\u00b5\u0080'\u00b1\u00aai\u0010}\u007f\u00ebu\u00fc!\f\u0095\u009bW>,\u00f3L\u00a9\u00ea \u00ab\u00d4H\u00bd!i\u0088\u0097\u0007}V\u0083\u008a\u00bc\u008bB\u0097\u008f\u00cf`\u00ca-D\u001f^f-V\u00a9\u00f9\u0018A\u0018\u0001\u00b2\u0097h\u0098\u00a4\u00ea\u00b5\u008b\u00c4\u0080l\"\u00d8\u00d9\u001e\u00be\u00a1\u00eb\u00b7\u0097\u0095%H\u0018\u00e1=C\u001e\u00bd\u00e1\u00cc\u008e}\u00a8e\u00f0\u00aa\u00b3}\r\u00c9x=\u0095\u00b9\u00b8|\u00e5@:\u0007\u0000\u00cf=\u000e\u0085T\u0093\u00b4\u001c\u00a9X\u001dj\u00dfn\u00d2Z%\u00fc\u00dc\u0084\u0013$&\u00cd\u00ab^\u00c7 \u00faQ\u0012\u0004r\u00f6k\u00a6\u0083\\\u00ac\u009f\u00b601\u0096\"\r\u00d0\u00ee\u000e\u00fd\u0004\u00f5\u00b3\u001e\u00b9\u0019?\u00b2\u00c0\u00ba\u00a8 \u00fe\u00d6=\u009c\u00b6\u00f3rE\u0002\u00fe\"\u00fb}f\u000f\u0080^\u0010\u001b\u0002v\u00c7\u00cf\u00c9\u0085\u001a\u0097\u00a7\u0095\u0002\u001e\u00db \u00e8\u00e9\u00eb\u00f5Q\u00ae\\\u00d9\u0003\u00be\u0002\u0096\u000ek\u00db\u00e0\u0004\u00bac\u0097\u00cf\u0006\u00c3\u00c1!\u0095\u001fZ\u00b5\u00f6G\u00bb(rg\u0091\u0018\u0083q\u00ce\u0095o\u00b3\u00eb\u00e4\u008a\u00b6\u0087\u008c\u0084\b\u00b6\u001d\u00a7\u00d3*\u007f\u008d}\u0098\u00ea\u00c7\u00b0^Br\u00cd\u00a9\u000e\u00dd\u00f7\u00d3@ \u00b3NAJ`\u0090\r\u00d4a/<\u00d2\u00c9\u00c2\u00e2\u00echz\u007f\u009b%\u00b2Hu\u0002\u0098>f\u00aa\u0000_\u001b\u0018\u00d1h\u00c9\u0007\u009e\u001a\u00aa_\u00b4x\u00cc\u0010\u008b\u00ea`2f\u00f9\u00f1\u00b0\u0016\u00c7q\u00e7\u0010\u00b8\u008f\u00ca\u0016:\u00f3\u009e\u008c\u00e5\u00e0Mm\u00af\u001e\"\u00000\u00ca\u00ef\u00c9V#r\u001dm\u009a\f\u00ae:h\u0080\u008a\u00ab\u00e4;\u00bak\u00b8\u001c\u00db\u00ff\u0090\u00e2\u000f\u0087|\u00f5w\u0003\u00f8\n\u00f0S_\u0007\u00e4d\u00874W5\u00b4\u00b6g-\u0018\u00c7\u00b2\u00b5\u00dc\u0081\u0096fz\u0012\u00f7\u00c8\u009b\u0086\u009b\u0015Ut\u00eez\u000eat\u0099\u00ce \u00d8\u001e\u0086-\n}\u00d0\u00b28\u0018\t?k\u00e3\u00e9\u00eb,\u00c9\u00aaH\u0019k<K]\\\u00061\u00e9\u0003K]\u0010\u0086$7\u0082T\u001a\u00181\u00ec3\u00e9Yf\u00ae\u00e5\u008c \u00bd\u001eG\u00a0R\u00a0\u0098z\u008aF,\u0010\u001d\u0082\n\u00b6\u00aa\u00be.v\u0087\u00d4\u00bb\u009a\u00c3\u009e\u00c3\u00e1?\u00c5L:(n\u00e2\u00d6\u00a6\u0098\u009e\u00aeJu\u00d1D\u0082\u0093\u00da#\u00c1\u007f\u00e4%M\u00d4\u0089\u00d7\u00f4n\u00c3d\u00a5:N\u0095\u001b\u009a\u00d0\u00d6*`e}\u007f KPj\u00b84\u0016D\u00d3\u008c\u0089\u00b1\u00e2\u00c1\u00b0P\u00b5q\u00b3\u00e0RS\u001c\u0082\u008a\u00e1Sh\u0082\r.\u0094\u00b1(\u00d8\u00b4\u00f2D.\bZ\u00d6\u00ad\u00d2\u00e8\u00cf\u00a1\u008d8\u00eb\u0012c\u00e4\u0006\u00d2\u00bb\u008a8\u0012\u0082\u00e9W\u00e6w=\u00c8\u00aa\u001dL8\u00cf-\u00b3\u00f5 \u00fa\u0002\u0002$v \u0084\u00edb\b)\u0014\u00c3M+\u00a4o\u008f\u00ad\u00f3~RPC\u009e\u009bP\u00e1I\u000e9\"\u001b8\u0007\u0005\u00fcf/\u00ff5\u001e\u0091.\u00ef\u00f3\u0001'AI\u00d9\u00b3Lo`(\u00d9\u000b85\u00c5\u00b2n\u0006\u00e7\u00ae\u00ab \u00de\r%\u0097\u0019n\u00c5\u0084\u00a0\u00fcS\u00d6C\u00bf\u0017p\u0019\u00fd\u00c4\u008e\u00a2\u0010 ce\u00fe\u00f3\u00ca\u00819\t\u008d/7\u00d1\u0084\u00f7\u001c7\u00b8\u00c9C\u0091q\u0018\u00f6a\u00c6\u001aI\u00cc\u00d1\u00fe\u00d5\u00d4\u0010\u0018\u009e\u00ca\u00fe\u00b2\u0011\u00cd\u00dd\u00919\u0092$8g@\t8m\u0015\u00f2\u00bc\u0007~\u0085\u00e8\u0093\u0004\u00c5\u00df+\u00dd\u0013E\u00f5J\u00c4t\u00f7l\u00cfG\u00b8\u00edR9\u00a7u\u00ec\u00c3\u0092w\u008b\u00b4S\u00d8\u008dB\u00d5\u000e\u00fc\u00c0S\t\u00aa\u00d9\u00aa\u00e5\u0085\u0091\u00a7\u00d1\u0010; !V\r\u008f\u00bd\u00af\u0089\u008d(L\u00ac}3@\u009bM\u00b8#\u00d74\u00dd\u00bf\u009dQK\u00b9!Q\n\u00f5D\u00fa\u0010L@\u00ea\u000f>F<p%\u0096\u00d8\u008b\u0083\u00fa+\u00ae\u0010Cj_s\t:\u001fW\u0097\u00f4\u00fdK.\u0000\u00ad\u001f8\u00c6\f\u00f3\u00ff\u00e2\u00cf\u001c\u00e5\u00c9\u00bcA]:yRt\u00e1\u008fg\u00e4\u00f3\u00c8\u00a74O7\u0002\u009f\u0019\u00d5\u00f0r\u008e):M\u00fde\t\fy/\u00ddz\u00c1-O0\u0011\u0014\u00bd\u0099\u00d5\u0081\u0089^ \u001bOh\u00fe`\u008a\u0004\u00bcAp\u00bb\u0096;8\u00e48\u00b0S\u0081\u00d2\u00f5\u00d3@\u00bdBV\u00cf\u00ab=\u00c3$\u00c7 .\u009dRUWd\u001c\u001a&5\u00db\u00c9]\u00d2\u008c\u00a5T\u00e8\ro\u00bdok\u00be\u00f3;e\u00f3\u00aa\u00d8\u00ed\u0096\u0010Q\u0019\u00ea`\u001bV\u00a1\u00fdzG\u00f4\u000e\u00b9f\u00c3\u0099 T\b\u000e\u00a9\u00bac\u0011\u00c4\u00b8\u00a6\u0006\u0006_\u00e5/\u00efvC\u00e5f\u0011<\u0013Lt\u00b5>\u00f2\u00d6]\u00f4\u0087";
                        var17_20 = "3\u00fc}\u00ce\u00f6\u00da\u00ce\u00ad\u0084`\u00aaS\u00f6\u007fy\u008c\u00b1\u00bd\u00e5\u0019\u00b72\u0011(\u000e\u00ba\u00f4\u00e7\u00f5\u00ee\u009e&\u00182\u00d1\u00df\u00be\u008az\u00d8\u00e0\u00b0\u00ad\u0099\u00ddm\u0005\u00ed\u00d8Q\u00ffDu\u00d2./\u00f2\u0018\u00a9\u000f\u00ab\u0081Z\u00dd\u0000\u0088\u00a7\u00b4\b\u00c9G\u00e9\u008eg\u009b\u00b0 \u00d4\u00ee\u00b6\u0011\u001d8\u00e18\u00ac$\u00cb\u008fB\u009b\u00d5\u00a9\u0000\u00cf\u00dd\u00e7>\u00deu\u0001\u0004\u000eI\u009ct\u00ec\u00cdg\u00b6!\u00a3\u00b2p\u00c7\u00ea\r]Mu9\u00bd\u0003T\u0011\u008c\u00e5\u00ae\u00f5\u00ef\u00de6c\u00f7\t=@X\u001e\u0010\u009b\u009bx\u0094GQ\u0002P\u00cbq\\I\u00a9\u00b9\u009f\u00fa\u0018\u00c2z'\u00ff8H\u00e4\bf\u00f7R\u00e1\u00d0\u008d\u00fb\u00c4\u0082\u0082j\u00a1B\u009f\u00f1\u00f7(h\u009d}\u00161)z\u00b6\u0084\u0002;_\u00e0l\u0012\u00d8\u00ce\u00f5k\u00da\u00fb\u00ec?KUM\u001a\u00bc\t\u0010T\u00bc{'\r\u00c3\u00b5\u00b1\u0082\u00fc %\u008d\u00b1\u00aeY]\u00dc\u0011y&\u0003\u009c\u00b5U\u00a0J\u0085\u0003n\u00e33\u00e4\u00c1z\u00bc\u00d6\u008aMa*\u00d6\u008a\u0098\u009eq\u00f4@\u00fd\u009d(=I\u009fyU\u00e2\u009b\u00d2\u00b4\u0092\"\u0083V6\u0012Re\u00b0\u00b5\u0084\u0084G\u00fd\u009c\u001a\u00fe\u00b0x\u00b2vE\u00ef\u0094u\u00fe\u00d1N1\u00ea\u0005[\u00b8\u001dF\u0003\u00ab\u00fc\u00ab\u00a1\u00b2\u0097\u001a\u00df~\u00bc\u00c0\u00d6C\u00b7\u00dc\u0094\u00e5\u00f6}\u0013\u0018\u00e9\u00f5\u00b94T+[\u00f9</\u00fe\u00bb\u0015\u00a0\u00bd\u00ea\u00f0?\u00e9\f<Jxq\u00ebv\u00aa\u00ed\u00f6\u00c8\u00b0\u00bd\u00d4\u00aeU\u00cc-\u0093\u009f\u00fe\u00cb\u00c4\u000b\u0093{\u0092\u0010`\u00be\u0083\u0001h\u0000\u00cd\u00f5\u00e4\u00b3]\u00c4^_\u0091a\u00a9\u00b4E\u00de\u0093h\u0091\u0081V\u00b9\u00d1\u0013\u00ed\u008f\u0003\u008d(\u00feD\u0011FD\u00d3\u00f8\u00e7\u009d\u00e3\u00cb\u00ae\u00f7:V0w2*mR\u008f\u001e\u00b1\u00b6\u00c9m\u00a4\u00d8/\u00ba6\u007f\u0087\u0012Q\u00a8q\u00bd\u00bd\u0010\u00c8\u008e\u009e>\u00d4\u0095F\u00c3\u00ce&,\u00cc\u00978\u001f\u00e0(u\u00e1_q/f\u00dc3\u0003a\u00cb\u0007\u00a7\u00d9$zr\u0019\u00fc\u009f\u00d9\r\u00b6ki2\u0094\u00ef\u00d9\u0010\u00ce\u00e8\u00cd\u00c2\u00b5\u0080'\u00b1\u00aai\u0010}\u007f\u00ebu\u00fc!\f\u0095\u009bW>,\u00f3L\u00a9\u00ea \u00ab\u00d4H\u00bd!i\u0088\u0097\u0007}V\u0083\u008a\u00bc\u008bB\u0097\u008f\u00cf`\u00ca-D\u001f^f-V\u00a9\u00f9\u0018A\u0018\u0001\u00b2\u0097h\u0098\u00a4\u00ea\u00b5\u008b\u00c4\u0080l\"\u00d8\u00d9\u001e\u00be\u00a1\u00eb\u00b7\u0097\u0095%H\u0018\u00e1=C\u001e\u00bd\u00e1\u00cc\u008e}\u00a8e\u00f0\u00aa\u00b3}\r\u00c9x=\u0095\u00b9\u00b8|\u00e5@:\u0007\u0000\u00cf=\u000e\u0085T\u0093\u00b4\u001c\u00a9X\u001dj\u00dfn\u00d2Z%\u00fc\u00dc\u0084\u0013$&\u00cd\u00ab^\u00c7 \u00faQ\u0012\u0004r\u00f6k\u00a6\u0083\\\u00ac\u009f\u00b601\u0096\"\r\u00d0\u00ee\u000e\u00fd\u0004\u00f5\u00b3\u001e\u00b9\u0019?\u00b2\u00c0\u00ba\u00a8 \u00fe\u00d6=\u009c\u00b6\u00f3rE\u0002\u00fe\"\u00fb}f\u000f\u0080^\u0010\u001b\u0002v\u00c7\u00cf\u00c9\u0085\u001a\u0097\u00a7\u0095\u0002\u001e\u00db \u00e8\u00e9\u00eb\u00f5Q\u00ae\\\u00d9\u0003\u00be\u0002\u0096\u000ek\u00db\u00e0\u0004\u00bac\u0097\u00cf\u0006\u00c3\u00c1!\u0095\u001fZ\u00b5\u00f6G\u00bb(rg\u0091\u0018\u0083q\u00ce\u0095o\u00b3\u00eb\u00e4\u008a\u00b6\u0087\u008c\u0084\b\u00b6\u001d\u00a7\u00d3*\u007f\u008d}\u0098\u00ea\u00c7\u00b0^Br\u00cd\u00a9\u000e\u00dd\u00f7\u00d3@ \u00b3NAJ`\u0090\r\u00d4a/<\u00d2\u00c9\u00c2\u00e2\u00echz\u007f\u009b%\u00b2Hu\u0002\u0098>f\u00aa\u0000_\u001b\u0018\u00d1h\u00c9\u0007\u009e\u001a\u00aa_\u00b4x\u00cc\u0010\u008b\u00ea`2f\u00f9\u00f1\u00b0\u0016\u00c7q\u00e7\u0010\u00b8\u008f\u00ca\u0016:\u00f3\u009e\u008c\u00e5\u00e0Mm\u00af\u001e\"\u00000\u00ca\u00ef\u00c9V#r\u001dm\u009a\f\u00ae:h\u0080\u008a\u00ab\u00e4;\u00bak\u00b8\u001c\u00db\u00ff\u0090\u00e2\u000f\u0087|\u00f5w\u0003\u00f8\n\u00f0S_\u0007\u00e4d\u00874W5\u00b4\u00b6g-\u0018\u00c7\u00b2\u00b5\u00dc\u0081\u0096fz\u0012\u00f7\u00c8\u009b\u0086\u009b\u0015Ut\u00eez\u000eat\u0099\u00ce \u00d8\u001e\u0086-\n}\u00d0\u00b28\u0018\t?k\u00e3\u00e9\u00eb,\u00c9\u00aaH\u0019k<K]\\\u00061\u00e9\u0003K]\u0010\u0086$7\u0082T\u001a\u00181\u00ec3\u00e9Yf\u00ae\u00e5\u008c \u00bd\u001eG\u00a0R\u00a0\u0098z\u008aF,\u0010\u001d\u0082\n\u00b6\u00aa\u00be.v\u0087\u00d4\u00bb\u009a\u00c3\u009e\u00c3\u00e1?\u00c5L:(n\u00e2\u00d6\u00a6\u0098\u009e\u00aeJu\u00d1D\u0082\u0093\u00da#\u00c1\u007f\u00e4%M\u00d4\u0089\u00d7\u00f4n\u00c3d\u00a5:N\u0095\u001b\u009a\u00d0\u00d6*`e}\u007f KPj\u00b84\u0016D\u00d3\u008c\u0089\u00b1\u00e2\u00c1\u00b0P\u00b5q\u00b3\u00e0RS\u001c\u0082\u008a\u00e1Sh\u0082\r.\u0094\u00b1(\u00d8\u00b4\u00f2D.\bZ\u00d6\u00ad\u00d2\u00e8\u00cf\u00a1\u008d8\u00eb\u0012c\u00e4\u0006\u00d2\u00bb\u008a8\u0012\u0082\u00e9W\u00e6w=\u00c8\u00aa\u001dL8\u00cf-\u00b3\u00f5 \u00fa\u0002\u0002$v \u0084\u00edb\b)\u0014\u00c3M+\u00a4o\u008f\u00ad\u00f3~RPC\u009e\u009bP\u00e1I\u000e9\"\u001b8\u0007\u0005\u00fcf/\u00ff5\u001e\u0091.\u00ef\u00f3\u0001'AI\u00d9\u00b3Lo`(\u00d9\u000b85\u00c5\u00b2n\u0006\u00e7\u00ae\u00ab \u00de\r%\u0097\u0019n\u00c5\u0084\u00a0\u00fcS\u00d6C\u00bf\u0017p\u0019\u00fd\u00c4\u008e\u00a2\u0010 ce\u00fe\u00f3\u00ca\u00819\t\u008d/7\u00d1\u0084\u00f7\u001c7\u00b8\u00c9C\u0091q\u0018\u00f6a\u00c6\u001aI\u00cc\u00d1\u00fe\u00d5\u00d4\u0010\u0018\u009e\u00ca\u00fe\u00b2\u0011\u00cd\u00dd\u00919\u0092$8g@\t8m\u0015\u00f2\u00bc\u0007~\u0085\u00e8\u0093\u0004\u00c5\u00df+\u00dd\u0013E\u00f5J\u00c4t\u00f7l\u00cfG\u00b8\u00edR9\u00a7u\u00ec\u00c3\u0092w\u008b\u00b4S\u00d8\u008dB\u00d5\u000e\u00fc\u00c0S\t\u00aa\u00d9\u00aa\u00e5\u0085\u0091\u00a7\u00d1\u0010; !V\r\u008f\u00bd\u00af\u0089\u008d(L\u00ac}3@\u009bM\u00b8#\u00d74\u00dd\u00bf\u009dQK\u00b9!Q\n\u00f5D\u00fa\u0010L@\u00ea\u000f>F<p%\u0096\u00d8\u008b\u0083\u00fa+\u00ae\u0010Cj_s\t:\u001fW\u0097\u00f4\u00fdK.\u0000\u00ad\u001f8\u00c6\f\u00f3\u00ff\u00e2\u00cf\u001c\u00e5\u00c9\u00bcA]:yRt\u00e1\u008fg\u00e4\u00f3\u00c8\u00a74O7\u0002\u009f\u0019\u00d5\u00f0r\u008e):M\u00fde\t\fy/\u00ddz\u00c1-O0\u0011\u0014\u00bd\u0099\u00d5\u0081\u0089^ \u001bOh\u00fe`\u008a\u0004\u00bcAp\u00bb\u0096;8\u00e48\u00b0S\u0081\u00d2\u00f5\u00d3@\u00bdBV\u00cf\u00ab=\u00c3$\u00c7 .\u009dRUWd\u001c\u001a&5\u00db\u00c9]\u00d2\u008c\u00a5T\u00e8\ro\u00bdok\u00be\u00f3;e\u00f3\u00aa\u00d8\u00ed\u0096\u0010Q\u0019\u00ea`\u001bV\u00a1\u00fdzG\u00f4\u000e\u00b9f\u00c3\u0099 T\b\u000e\u00a9\u00bac\u0011\u00c4\u00b8\u00a6\u0006\u0006_\u00e5/\u00efvC\u00e5f\u0011<\u0013Lt\u00b5>\u00f2\u00d6]\u00f4\u0087".length();
                        var14_21 = 32;
                        var13_22 = -1;
lbl42:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var13_22;
                            RenderUtil08 = var15_19.substring(ReflectionUtil157, ReflectionUtil157 + var14_21);
                            ItemUtil10 = -1;
                            break block18;
                            break;
                        }
lbl47:
                        // 1 sources

                        while (true) {
                            var18_17[var16_18++] = Blink.b(var19_23).intern();
                            if ((var13_22 += var14_21) < var17_20) {
                                var14_21 = var15_19.charAt(var13_22);
                                ** continue;
                            }
                            var15_19 = "\u00feB\u00ffp{L\u00b2Ds\u00a0@\u00de\u00d4\u00f272g\u00b6\u00fdu\u00b4\u00ed\u001c~0\u0098[\u00ad\u0010\u0083\u00f6\u00e7N\u00e1\u00d9\u00b8\u008c~:s\u0018+\u0094\u00e8<\u000b\u008d\u00833\u00dbC\"\u00a3\u00a6\u0097x\u00c2\u00f3\u00ee\u009eU\u00d4D\u009f\u00bb";
                            var17_20 = "\u00feB\u00ffp{L\u00b2Ds\u00a0@\u00de\u00d4\u00f272g\u00b6\u00fdu\u00b4\u00ed\u001c~0\u0098[\u00ad\u0010\u0083\u00f6\u00e7N\u00e1\u00d9\u00b8\u008c~:s\u0018+\u0094\u00e8<\u000b\u008d\u00833\u00dbC\"\u00a3\u00a6\u0097x\u00c2\u00f3\u00ee\u009eU\u00d4D\u009f\u00bb".length();
                            var14_21 = 40;
                            var13_22 = -1;
lbl56:
                            // WatermarkWidget sources

                            while (true) {
                                v10 = ++var13_22;
                                RenderUtil08 = var15_19.substring(v10, v10 + var14_21);
                                ItemUtil10 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl61:
                        // 1 sources

                        while (true) {
                            var18_17[var16_18++] = Blink.b(var19_23).intern();
                            if ((var13_22 += var14_21) < var17_20) {
                                var14_21 = var15_19.charAt(var13_22);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_23 = var11_15.doFinal(RenderUtil08.getBytes("ISO-8859-1"));
                    switch (ItemUtil10) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl73:
                        // 1 sources

                        ** continue;
                    }
                }
                Blink.c = var18_17;
                Blink.d = new String[46];
                Blink.l = new HashMap<K, V>(13);
                var0_24 = Cipher.getInstance("DES/CBC/NoPadding");
                v11 = SecretKeyFactory.getInstance("DES");
                v12 = new byte[8];
                v13 = v12;
                v12[0] = (byte)(var20 >>> 56);
                for (var1_25 = 1; var1_25 < 8; ++var1_25) {
                    v13 = v13;
                    v13[var1_25] = (byte)(var20 << var1_25 * 8 >>> 56);
                }
                var0_24.init(WatermarkWidget, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
                var6_26 = new long[21];
                var3_27 = 0;
                var4_28 = "\u0014\u00ff\"Y#F;h\u00c8\u00df\u00ee\u00c6;z\u0019ckCT\u0094\u00cd\u00fa\u00d6\u008b\u00ff\u00859\u00e3\u001a`\u00ca+8=L\u00dc\u0002WT\u00c1\u00cbs\u0013A\u00c6Pqx\u00f1\u00a6\u0016\u0081us\u00f3l\u00f1IS&\u0092\u0094\u00a5\u00c7\u00a8(8;~L\u008d\u009e\u00a2\u0099]\u00cc0\u00c0\u00ef\u00e8%0o\u00c0\u00cb\u00ed\u00ac\u00b7\u0010\u00c2\u0098\u0016\u001dr\u001a\u00e2W\u0089\u00d0\u00f1\u00af\u0002,yO\u0000\u00b3\u009a\u00e4)\u00bf\u008doLD\u0086\u0096E\u00f8W3\u00f2\u00f5\u008d7\u0010\u00c7\u009a\u00a3Rj?*'\u00a4\u0017\u00d2f\u00be\u00a4\u001a\u00d1\u00de\u00c7\u0087\f\u00df.g*\u00bd\u000b";
                var5_29 = "\u0014\u00ff\"Y#F;h\u00c8\u00df\u00ee\u00c6;z\u0019ckCT\u0094\u00cd\u00fa\u00d6\u008b\u00ff\u00859\u00e3\u001a`\u00ca+8=L\u00dc\u0002WT\u00c1\u00cbs\u0013A\u00c6Pqx\u00f1\u00a6\u0016\u0081us\u00f3l\u00f1IS&\u0092\u0094\u00a5\u00c7\u00a8(8;~L\u008d\u009e\u00a2\u0099]\u00cc0\u00c0\u00ef\u00e8%0o\u00c0\u00cb\u00ed\u00ac\u00b7\u0010\u00c2\u0098\u0016\u001dr\u001a\u00e2W\u0089\u00d0\u00f1\u00af\u0002,yO\u0000\u00b3\u009a\u00e4)\u00bf\u008doLD\u0086\u0096E\u00f8W3\u00f2\u00f5\u008d7\u0010\u00c7\u009a\u00a3Rj?*'\u00a4\u0017\u00d2f\u00be\u00a4\u001a\u00d1\u00de\u00c7\u0087\f\u00df.g*\u00bd\u000b".length();
                var2_30 = 0;
                while (true) {
                    var7_31 = var4_28.substring(var2_30, var2_30 += 8).getBytes("ISO-8859-1");
                    v14 = var6_26;
                    v15 = var3_27++;
                    v16 = ((long)var7_31[0] & 255L) << 56 | ((long)var7_31[1] & 255L) << 48 | ((long)var7_31[WatermarkWidget] & 255L) << 40 | ((long)var7_31[3] & 255L) << 32 | ((long)var7_31[4] & 255L) << 24 | ((long)var7_31[5] & 255L) << 16 | ((long)var7_31[6] & 255L) << 8 | (long)var7_31[7] & 255L;
                    v17 = -1;
                    break block20;
                    break;
                }
lbl100:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_30 < var5_29) ** continue;
                    var4_28 = "\u00c9\u0084\u00fd\u0094NSH\u00f4\u00b3U\u00f2\u00e0\u001f\u00cbtU";
                    var5_29 = "\u00c9\u0084\u00fd\u0094NSH\u00f4\u00b3U\u00f2\u00e0\u001f\u00cbtU".length();
                    var2_30 = 0;
                    while (true) {
                        var7_31 = var4_28.substring(var2_30, var2_30 += 8).getBytes("ISO-8859-1");
                        v14 = var6_26;
                        v15 = var3_27++;
                        v16 = ((long)var7_31[0] & 255L) << 56 | ((long)var7_31[1] & 255L) << 48 | ((long)var7_31[WatermarkWidget] & 255L) << 40 | ((long)var7_31[3] & 255L) << 32 | ((long)var7_31[4] & 255L) << 24 | ((long)var7_31[5] & 255L) << 16 | ((long)var7_31[6] & 255L) << 8 | (long)var7_31[7] & 255L;
                        v17 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl113:
                // 1 sources

                while (true) {
                    v14[v15] = v18;
                    if (var2_30 < var5_29) ** continue;
                    break block21;
                    break;
                }
            }
            var8_32 = v16;
            var10_33 = var0_24.doFinal(new byte[]{(byte)(var8_32 >>> 56), (byte)(var8_32 >>> 48), (byte)(var8_32 >>> 40), (byte)(var8_32 >>> 32), (byte)(var8_32 >>> 24), (byte)(var8_32 >>> 16), (byte)(var8_32 >>> 8), (byte)var8_32});
            v18 = ((long)var10_33[0] & 255L) << 56 | ((long)var10_33[1] & 255L) << 48 | ((long)var10_33[WatermarkWidget] & 255L) << 40 | ((long)var10_33[3] & 255L) << 32 | ((long)var10_33[4] & 255L) << 24 | ((long)var10_33[5] & 255L) << 16 | ((long)var10_33[6] & 255L) << 8 | (long)var10_33[7] & 255L;
            switch (v17) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl126:
                // 1 sources

                ** continue;
            }
        }
        Blink.i = var6_26;
        Blink.k = new Integer[21];
        6595048535624339702L ^ var20;
        var49_34 = new KProperty[13];
        2209678402132526399L ^ var20;
        7655745817425123628L ^ var20;
        var49_34[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Blink.class, "limit", "getLimit()I", 0));
        4018437343327996359L ^ var20;
        2459732099658772933L ^ var20;
        var49_34[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Blink.class, "attackAction", "getAttackAction()Lsu/catlean/EnumHolder08;", 0));
        3347266593647107085L ^ var20;
        2016680354121284561L ^ var20;
        var49_34[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Blink.class, "limitAction", "getLimitAction()Lsu/catlean/client/features/modules/movement/rage/blink/Blink$LimitAction;", 0));
        8567090471052497771L ^ var20;
        2019460412485786912L ^ var20;
        var49_34[3] = Reflection.property1(new PropertyReference1Impl(Blink.class, "cancel", "getCancel()Lsu/catlean/Bind;", 0));
        2575634315591002135L ^ var20;
        4926886064009506986L ^ var20;
        var49_34[4] = Reflection.property1(new PropertyReference1Impl(Blink.class, "showPosition", "getShowPosition()Z", 0));
        780500129432433088L ^ var20;
        6068626721291397603L ^ var20;
        var49_34[5] = Reflection.property1(new PropertyReference1Impl(Blink.class, "delayOnlyMove", "getDelayOnlyMove()Z", 0));
        3716282560551837679L ^ var20;
        4745663719548989943L ^ var20;
        5558391655440341711L ^ var20;
        var49_34[6] = Reflection.property1(new PropertyReference1Impl(Blink.class, "ignoreInventoryActions", "getIgnoreInventoryActions()Z", 0));
        6135009131512441906L ^ var20;
        5451936185503489257L ^ var20;
        2673762146751289814L ^ var20;
        var49_34[7] = Reflection.property1(new PropertyReference1Impl(Blink.class, "onlyInRange", "getOnlyInRange()Z", 0));
        5875788273249140514L ^ var20;
        195717949325868401L ^ var20;
        4556479284718627382L ^ var20;
        var49_34[8] = Reflection.property1(new PropertyReference1Impl(Blink.class, "range", "getRange()F", 0));
        2459423716046969557L ^ var20;
        9171888428139948834L ^ var20;
        7533053015366458927L ^ var20;
        var49_34[9] = Reflection.property1(new PropertyReference1Impl(Blink.class, "resetOn", "getResetOn()Lsu/catlean/SettingGroup;", 0));
        3822702198114747338L ^ var20;
        446625953960179623L ^ var20;
        3885639567917639984L ^ var20;
        var49_34[10] = Reflection.property1(new PropertyReference1Impl(Blink.class, "velocityReset", "getVelocityReset()Z", 0));
        6566766808198810439L ^ var20;
        6383620758336843125L ^ var20;
        6170766052398242691L ^ var20;
        var49_34[11] = Reflection.property1(new PropertyReference1Impl(Blink.class, "lagBackReset", "getLagBackReset()Z", 0));
        7440850222748091435L ^ var20;
        1764775417056073142L ^ var20;
        5713788423031012806L ^ var20;
        var49_34[12] = Reflection.property1(new PropertyReference1Impl(Blink.class, "openScreenReset", "getOpenScreenReset()Z", 0));
        Blink.w = var49_34;
        Blink.B = new Blink(var27_5);
        7065506949080996720L ^ var20;
        4770768887841670242L ^ var20;
        458554592293674894L ^ var20;
        5259954576470529619L ^ var20;
        Blink.s = SettingFactory.o(Blink.B, "limit", 15, new IntRange(1, 600), var22Fixall, null, null, 24, null);
        33358891493122443L ^ var20;
        7347697410635464895L ^ var20;
        Blink.O = SettingFactory.M((ModuleApi)Blink.B, "attack-action", EnumHolder08.NONE, null, null, 12, null, var34_10);
        1274030837072677663L ^ var20;
        7347697410635464895L ^ var20;
        Blink.Q = SettingFactory.M((ModuleApi)Blink.B, "limit-action", EnumHolder08.NONE, null, null, 12, null, var34_10);
        7152575096806742082L ^ var20;
        1279360987944138112L ^ var20;
        8719958435715211008L ^ var20;
        7347697410635464895L ^ var20;
        var42_35 = null;
        var43_36 = 12;
        var44_37 = null;
        var45_38 = null;
        var46_39 = new Bind(340, var29_6, (char)var30_7, false, (char)var31_8, false, 6, null);
        var47_40 = "cancel-button";
        var48_41 = Blink.B;
        Blink.C = SettingFactory.b(var24_2, var48_41, var47_40, (char)var25_3, var46_39, var45_38, var44_37, var43_36, var42_35, (short)var26_4);
        7751764224111669947L ^ var20;
        7347697410635464895L ^ var20;
        Blink.W = SettingFactory.R(Blink.B, "show-position", true, null, null, 12, var40_14, null);
        9219923225148052523L ^ var20;
        7347697410635464895L ^ var20;
        Blink.t = SettingFactory.R(Blink.B, "delay-only-move", false, null, null, 12, var40_14, null);
        6458499470054204122L ^ var20;
        Blink.M = SettingFactory.R(Blink.B, "ignore-inventory-actions", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, R(), ()Ljava/lang/Boolean;)(), 4, var40_14, null);
        1146134539486429027L ^ var20;
        7347697410635464895L ^ var20;
        Blink.v = SettingFactory.R(Blink.B, "only-in-range", false, null, null, 12, var40_14, null);
        7920634138341781128L ^ var20;
        7189621015537596778L ^ var20;
        Blink.e = SettingFactory.g(Blink.B, "range", 5.0f, RangesKt.rangeTo(WatermarkWidget.0f, 10.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, H(), ()Ljava/lang/Boolean;)(), 8, var36_11, null);
        8195429818077962699L ^ var20;
        Blink.N = SettingFactory.G(Blink.B, "reset-HighJump", EnumHolder108.BOOLS, null, var32_9, 4, null);
        3577427355799557395L ^ var20;
        7189621015537596778L ^ var20;
        Blink.L = SettingFactory.R(Blink.B, "velocity", true, Blink.B.m(var38_12, var39_13), null, 8, var40_14, null);
        3875084207353630664L ^ var20;
        7189621015537596778L ^ var20;
        Blink.T = SettingFactory.R(Blink.B, "lag-back", true, Blink.B.m(var38_12, var39_13), null, 8, var40_14, null);
        3052812083217760746L ^ var20;
        7189621015537596778L ^ var20;
        Blink.q = SettingFactory.R(Blink.B, "open-screen", true, Blink.B.m(var38_12, var39_13), null, 8, var40_14, null);
        v19 = Vec3d.ZERO;
        3055378383943921851L ^ var20;
        Intrinsics.checkNotNullExpressionValue(v19, "ZERO");
        Blink.A = v19;
        Blink.U = new LinkedList<E>();
        Blink.n = new LinkedList<E>();
        Blink.X = new AtomicBoolean();
    }

    public static void l(int n10) {
        Y = n10;
    }

    public static int C() {
        return Y;
    }

    public static int V() {
        int n10 = Blink.C();
        try {
            if (n10 == 0) {
                return 56;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw Blink.a(numberFormatException);
        }
        return 0;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3667;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Blink", exception);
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
            Blink.d[n11] = Blink.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Blink.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Blink" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3888;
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
                throw new RuntimeException("su/catlean/Blink", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Blink.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Blink.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Blink" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Blink.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Blink.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

