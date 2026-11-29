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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.LambdaFn01;
import su.catlean.EnumHolder42;
import su.catlean.MovementEngine;
import su.catlean.Internal17;
import su.catlean.KeyCombiner;
import su.catlean.Sprint;
import su.catlean.mixins.accessors.KeyMappingAccessor;
import su.catlean.EntityUtil23;
import su.catlean.Aura;
import su.catlean.Rotation;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn28;

public final class V513Cb
implements Internal17 {
    @NotNull
    public static final V513Cb f;
    private static boolean O;
    private static boolean C;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    private V513Cb() {
    }

    public final boolean n() {
        return C;
    }

    public final void K(boolean bl2) {
        C = bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void b(long var1Fixall) {
        block25: {
            block28: {
                block29: {
                    block27: {
                        block26: {
                            block24: {
                                block23: {
                                    block22: {
                                        block21: {
                                            EnumHolder135 = var1Fixall;
                                            var3_2 = EnumHolder135 ^ 65784666237756L;
                                            var5_3 = EnumHolder135 ^ 126554907529743L;
                                            var7_4 = EnumHolder135 ^ 21012849713144L;
                                            var9_5 = EnumHolder135 ^ 14109049978807L;
                                            var11_6 = ReflectionInterop.a("A", (long)-3390368932986119042L, (long)var1Fixall);
                                            try {
                                                try {
                                                    Proxy = MovementEngine.v.P();
                                                    if (var11_6 == null) break block21;
                                                    if (!Proxy) break block22;
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new NumberFormatException();
                                                }
                                                Proxy = Mc.f(var5_3).isSwimming();
                                            }
                                            catch (NumberFormatException Internal36) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            if (var11_6 == null) break block23;
                                            if (Proxy) break block22;
                                        }
                                        catch (NumberFormatException ReflectionUtil156) {
                                            throw new NumberFormatException();
                                        }
                                        Proxy = true;
                                        break block23;
                                    }
                                    Proxy = false;
                                }
                                var12_7 = Proxy;
                                try {
                                    try {
                                        try {
                                            EnumHolder136 = var12_7;
                                            if (var11_6 == null) break block24;
                                            if (!EnumHolder136) break block25;
                                        }
                                        catch (NumberFormatException EnumHolder137) {
                                            throw new NumberFormatException();
                                        }
                                        ReflectionUtil157 = Aura.B;
                                        if (var1Fixall <= 0L || var11_6 == null) break block26;
                                    }
                                    catch (NumberFormatException RenderUtil08) {
                                        throw new NumberFormatException();
                                    }
                                    EnumHolder136 = ReflectionUtil157.V(var9_5);
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new NumberFormatException();
                                }
                            }
                            if (EnumHolder136) break block25;
                            ReflectionUtil157 = Aura.B;
                        }
                        try {
                            try {
                                v10 = ReflectionUtil157.v(var3_2);
                                v11 = EnumHolder42.NORMAL;
                                if (var1Fixall < 0L || var11_6 == null) break block27;
                                if (v10 != v11) {
                                }
                                ** GOTO lbl90
                            }
                            catch (NumberFormatException v12) {
                                throw new NumberFormatException();
                            }
                            v10 = Aura.B.v(var3_2);
                            v11 = EnumHolder42.HVH;
                        }
                        catch (NumberFormatException v13) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            if (v10 != v11) break block25;
lbl90:
                            // WatermarkWidget sources

                            v14 = Mc.f(var5_3);
                            if (var1Fixall <= 0L) break block28;
                            v15 = v14.isOnGround();
                            if (var11_6 == null) break block29;
                        }
                        catch (NumberFormatException v16) {
                            throw new NumberFormatException();
                        }
                        if (v15) break block25;
                    }
                    catch (NumberFormatException v17) {
                        throw new NumberFormatException();
                    }
                    v15 = true;
                }
                V513Cb.O = v15;
                v14 = Mc.f(var5_3);
            }
            v14.setSprinting(false);
            Mc.Y(var7_4).sendPacket((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var5_3), ClientCommandC2SPacket.Mode.STOP_SPRINTING));
        }
    }

    @Override
    public void r(long a10, @NotNull Rotation rotation) {
        block24: {
            EnumHolder42 ep2;
            EnumHolder42 ep3;
            int n10;
            int n11;
            int n12;
            long l10;
            long l11;
            block22: {
                boolean bl2;
                CallSite callSite;
                int n13;
                int n14;
                long l12;
                block20: {
                    block21: {
                        long l13 = a10;
                        l11 = l13 ^ 0x3E14A44567CL;
                        l12 = l13 ^ 0x3896B47B483BL;
                        l10 = l13 ^ 0x705BC79C3108L;
                        long l14 = l13 ^ 0x66F16F56DF5BL;
                        n14 = (int)(l14 >>> 32);
                        n13 = (int)(l14 << 32 >>> 32);
                        long l15 = l13 ^ 0x52C94D6141DBL;
                        n12 = (int)(l15 >>> 48);
                        n11 = (int)(l15 << 16 >>> 48);
                        n10 = (int)(l15 << 32 >>> 32);
                        long l16 = l13 ^ 0x105E74A3BCFFL;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)3744178117275910009L, (long)a10);
                        Intrinsics.checkNotNullParameter(rotation, (String)((Object)V513Cb.a("c", (int)4686, (long)(0x22E8CFEE94B95CECL ^ a10))));
                        callSite = callSite2;
                        try {
                            try {
                                bl2 = O;
                                if (callSite == null) break block20;
                                if (!bl2) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            Mc.f(l10).setSprinting(true);
                            Mc.Y(l16).sendPacket((Packet)new ClientCommandC2SPacket((Entity)Mc.f(l10), ClientCommandC2SPacket.Mode.START_SPRINTING));
                            O = false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = false;
                }
                try {
                    block23: {
                        try {
                            try {
                                try {
                                    try {
                                        C = bl2;
                                        ep3 = Aura.B.v(l12);
                                        ep2 = EnumHolder42.LEGIT_EXTRA;
                                        if (callSite == null) break block22;
                                        if (ep3 == ep2) break block23;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    ep3 = Aura.B.v(l12);
                                    ep2 = EnumHolder42.LEGIT;
                                    if (a10 < 0L || callSite == null) break block22;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (a10 < 0L) break block22;
                                if (ep3 == ep2) break block23;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (a10 <= 0L || !this.W(n14, n13)) break block24;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    ep3 = Aura.B.v(l12);
                    ep2 = EnumHolder42.LEGIT_EXTRA;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (ep3 == ep2) {
                    MovementEngine.v.B(l11);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            ClientPlayerEntity clientPlayerEntity = Mc.f(l10);
            Window window = Mc.H((short)n12, (short)n11, n10).getWindow();
            KeyBinding keyBinding = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.forwardKey;
            Intrinsics.checkNotNull(keyBinding, (String)((Object)V513Cb.a("c", (int)5350, (long)(0x61AA401F6C495A45L ^ a10))));
            clientPlayerEntity.setSprinting(InputUtil.isKeyPressed((Window)window, (int)((KeyMappingAccessor)keyBinding).getKey().getCode()));
        }
        try {
            if (a10 > 0L && ReflectionInterop.a("A", (long)3663108261443876799L, (long)a10) == null) {
                ReflectionInterop.a("A", "V513Cb", (long)3666490675253291307L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Override
    public void v(int n10, int n11, int n12) {
    }

    public final void j(boolean hvh, long a10) {
        block9: {
            ClientPlayerEntity clientPlayerEntity;
            block10: {
                boolean bl2;
                long l10;
                block8: {
                    l10 = (a10 = a ^ a10) ^ 0x5FC886DD55CL;
                    CallSite callSite = ReflectionInterop.a("A", (long)-2908890440961582291L, (long)a10);
                    try {
                        try {
                            try {
                                bl2 = hvh;
                                if (callSite == null) break block8;
                                if (!bl2) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            clientPlayerEntity = Mc.f(l10);
                            if (callSite == null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = clientPlayerEntity.isSwimming();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (bl2) break block9;
                    clientPlayerEntity = Mc.f(l10);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
            boolean bl3 = false;
            clientPlayerEntity2.setVelocity(clientPlayerEntity2.getVelocity().x / 0.6, clientPlayerEntity2.getVelocity().y, clientPlayerEntity2.getVelocity().z / 0.6);
            clientPlayerEntity2.setSprinting(true);
        }
    }

    public final boolean W(int n10, int n11) {
        int n12;
        block10: {
            block9: {
                CallSite callSite;
                block8: {
                    long l10;
                    long l11 = l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ a;
                    long l12 = l11 ^ 0x5A9A59E662C5L;
                    long l13 = l11 ^ 0x449E807779B4L;
                    callSite = ReflectionInterop.a("A", (long)-2958384328489723267L, (long)l10);
                    try {
                        try {
                            n12 = Aura.B.V(l13);
                            if (callSite == null) break block8;
                            if (n12 == 0) break block9;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n12 = LambdaFn28.R.u(l12);
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (callSite == null) break block10;
                        if (n12 == -1) break block9;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    n12 = 1;
                    break block10;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            n12 = 0;
        }
        return n12 != 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final boolean s(boolean can, long a) {
        block39: {
            block40: {
                block44: {
                    block45: {
                        block46: {
                            block47: {
                                block42: {
                                    block41: {
                                        EnumHolder135 = a = V513Cb.a ^ a;
                                        var4_3 = EnumHolder135 ^ 140575510216590L;
                                        var6_4 = EnumHolder135 ^ 125264920965151L;
                                        var8_5 = EnumHolder135 ^ 62813644687660L;
                                        Proxy = EnumHolder135 ^ 52271231559551L;
                                        var10_6 = (int)(Proxy >>> 32);
                                        var11_7 = (int)(Proxy << 32 >>> 32);
                                        ShaderManager = EnumHolder135 ^ 30453365471743L;
                                        var12_8 = (int)(ShaderManager >>> 48);
                                        var13_9 = (int)(ShaderManager << 16 >>> 48);
                                        var14_10 = (int)(ShaderManager << 32 >>> 32);
                                        Internal36 = EnumHolder135 ^ 90661315288765L;
                                        var15_11 = (int)(Internal36 >>> 48);
                                        var16_12 = (int)(Internal36 << 16 >>> 48);
                                        var17_13 = (int)(Internal36 << 32 >>> 32);
                                        var18_14 = EnumHolder135 ^ 101416956759339L;
                                        var20_15 = EnumHolder135 ^ 19108658315767L;
                                        var23_16 = can;
                                        var22_17 = ReflectionInterop.a("A", (long)-8371708668560554147L, (long)a);
                                        try {
                                            ReflectionUtil156 = Aura.B.v(var6_4) == EnumHolder42.LEGIT_EXTRA;
                                        }
                                        catch (NumberFormatException EnumHolder136) {
                                            throw new NumberFormatException();
                                        }
                                        var24_18 = ReflectionUtil156;
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                EnumHolder137 = EntityUtil23.V.w(var4_3, 1);
                                                                if (var22_17 == null) break block39;
                                                                if (EnumHolder137 == 0) break block40;
                                                            }
                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                throw new NumberFormatException();
                                                            }
                                                            cfr_temp_0 = Mc.f((long)var8_5).getVelocity().y - -0.07;
                                                            EnumHolder137 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                            if (var22_17 == null) break block39;
                                                        }
                                                        catch (NumberFormatException RenderUtil08) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (EnumHolder137 >= 0) break block40;
                                                    }
                                                    catch (NumberFormatException ItemUtil10) {
                                                        throw new NumberFormatException();
                                                    }
                                                    EnumHolder137 = (int)Mc.f(var8_5).isSprinting();
                                                    v10 = var22_17;
                                                    if (a > 0L) {
                                                        if (v10 == null) break block41;
                                                    }
                                                    ** GOTO lbl90
                                                }
                                                catch (NumberFormatException v11) {
                                                    throw new NumberFormatException();
                                                }
                                                if (EnumHolder137 == 0) {
                                                }
                                                ** GOTO lbl110
                                            }
                                            catch (NumberFormatException v12) {
                                                throw new NumberFormatException();
                                            }
                                            EnumHolder137 = (int)this.W(var10_6, var11_7);
                                        }
                                        catch (NumberFormatException v13) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            v10 = var22_17;
lbl90:
                                                            // WatermarkWidget sources

                                                            if (v10 == null) break block39;
                                                            if (EnumHolder137 == 0) break block40;
                                                        }
                                                        catch (NumberFormatException v14) {
                                                            throw new NumberFormatException();
                                                        }
                                                        EnumHolder137 = (int)Mc.H((short)((short)var12_8), (short)((short)var13_9), (int)var14_10).options.jumpKey.isPressed();
                                                        if (var22_17 == null) break block39;
                                                    }
                                                    catch (NumberFormatException v15) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (EnumHolder137 == 0) break block40;
                                                }
                                                catch (NumberFormatException v16) {
                                                    throw new NumberFormatException();
                                                }
lbl110:
                                                // WatermarkWidget sources

                                                v17 = Aura.B.v(var6_4);
                                                v18 = EnumHolder42.LEGIT;
                                                if (a <= 0L || var22_17 == null) break block42;
                                            }
                                            catch (NumberFormatException v19) {
                                                throw new NumberFormatException();
                                            }
                                            if (v17 != v18) {
                                            }
                                            ** GOTO lbl152
                                        }
                                        catch (NumberFormatException v20) {
                                            throw new NumberFormatException();
                                        }
                                        v17 = Aura.B.v(var6_4);
                                        v18 = EnumHolder42.LEGIT_EXTRA;
                                    }
                                    catch (NumberFormatException v21) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        try {
                                            block43: {
                                                try {
                                                    try {
                                                        if (v17 == v18) break block43;
                                                        EnumHolder137 = (int)this.W(var10_6, var11_7);
                                                        if (var22_17 == null) break block39;
                                                    }
                                                    catch (NumberFormatException v22) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (EnumHolder137 == 0) break block40;
                                                }
                                                catch (NumberFormatException v23) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            if (a <= 0L) break block44;
                                            v24 = var24_18;
                                            if (var22_17 == null) break block45;
                                        }
                                        catch (NumberFormatException v25) {
                                            throw new NumberFormatException();
                                        }
                                        if (a <= 0L) break block46;
                                        if (!v24) break block47;
                                    }
                                    catch (NumberFormatException v26) {
                                        throw new NumberFormatException();
                                    }
                                    MovementEngine.v.q((char)var15_11, (short)var16_12, var17_13);
                                }
                                catch (NumberFormatException v27) {
                                    throw new NumberFormatException();
                                }
                            }
                            Mc.f(var8_5).setSprinting(false);
                            Sprint.R.M(true);
                            var23_16 = 0;
                            v28 = (short)var12_8;
                        }
                        Mc.H((short)v28, (short)((short)var13_9), (int)var14_10).options.sprintKey.setPressed(false);
                        v24 = true;
                    }
                    V513Cb.C = v24;
                    LambdaFn28.R.q(var18_14);
                }
                LambdaFn01.K(LambdaFn01.V, 3, (byte)0, false, (Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, z(boolean ), ()V)((boolean)var24_18), (int)V513Cb.e, var20_15, null);
            }
            EnumHolder137 = var23_16;
        }
        return (boolean)EnumHolder137;
    }

    private static final void z(boolean bl2) {
        long l10;
        long l11 = l10 = a ^ 0x1809B7D3DD17L;
        long l12 = l11 ^ 0x379330978236L;
        long l13 = l11 ^ 0x66BB37B29591L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        try {
            C = false;
            KeyBinding keyBinding = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.sprintKey;
            Window window = Mc.H((short)n10, (short)n11, n12).getWindow();
            KeyBinding keyBinding2 = Mc.H((short)((short)n10), (short)((short)n11), (int)n12).options.sprintKey;
            long cfr_ignored_0 = 0x142DA600886991D9L ^ l10;
            Intrinsics.checkNotNull(keyBinding2, "null cannot be cast AutoArmor non-null type su.catlean.mixins.accessors.KeyMappingAccessor");
            keyBinding.setPressed(InputUtil.isKeyPressed((Window)window, (int)((KeyMappingAccessor)keyBinding2).getKey().getCode()));
            if (bl2) {
                MovementEngine.v.B(l12);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = KeyCombiner.a(3265215993503041312L, 9201316094380776480L, MethodHandles.lookup().lookupClass()).a(186875492548220L);
        d = new HashMap(13);
        long l10 = a ^ 0x287F0A8C214AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l10 >>> 56);
        for (int i10 = 1; i10 < 8; ++i10) {
            byArray2 = byArray2;
            byArray2[i10] = (byte)(l10 << i10 * 8 >>> 56);
        }
        cipher.init(WatermarkWidget, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n10 = 0;
        String string = "oL\u008bY\u00ae\u0014\u00a4\u00f7\u00ca\u00fd:B\u00c8\u00b9c\u00165\u0015Ln@\u00e89\u00dc\u0088/\"\u0005\u0002\\\u00d9\u00d0\u00ceW}\u0089V\u00fb\u00daM\u0096G\u00fb\u00e5\u00f4a\u00e4\u00b03\u00ae\u009f\u00cc\u00cf\u00cd\u00f0\u00aff\u0005\u0001\u008d\u00f0e\u00d8\u00abs\u00e6\u0094\u00bf\u0088\u00a7\u00d0\u0005\"\"\u00e4\u00f9\u00c7\u00a9\u0086\u0087\u00bb\u00f8\u001f+~FF\u0003\u00b0<n\u0091}\"\u00aaJ\u00c7\u00a5\u00f3\u00c4\u0098C\u0011V\u0016l\u00fd\u00e3\u0099\u008e\u008d\u0086\u0089{\u00d6\u00d1\u008a\u00b1\u00db\u0089\u009e\u000e\u00cf?\u00ddc<oYb\u00ef\u009b\u00d7*ZTZ\u00c1\u000f\u00d9\u00bbb\u00b8\u00eaz\u001en\u00ce\n\u0082\u00bc\u001e!\u0007\u0092\u000e\u00c0\u00d9\u008c<\u00c4\u0088i\u00d9\u009b\u00cd1`\u00f1\\\u0084p\u0006lJ}\u00adL\u00d9\u00efD\u001b\u00dc\u0012\u009062\u008e\u00e3\u00b4B\u00a9\u00bd\u00e4\u00b0/k\u0018\u009c{\u001a\u00bd\u00ae\u00f9\u00c7W\u00e2C\u00ca\u00d2\u00a8\u008f%\u00a5\u00e1\u0006\u0002\u00ff\u0093`C\u00b4.\u00bf\u0095^\u001f`\u00cdv\u0006mO9\u0086\u00c6J\t\u00ea\u0084ys5\u000e\u009b9\u00fd\u008b\u00cd3\u00a1S\u00c2\u00c7\u00c4\u00b5\u008e!(\u00f0\u0004\u0097\u000e5kHH\u00deJ\u0018s\u00efY\u00ec\u00d8\u00d6\u00a6\u0096i\u00ael\u00afu\u00a5!\u0010\u00d1Y\u00e4\u0088\u00f2\u00f2>\u00a8\u0012\u00b9\u000e\u00a7";
        int n11 = "oL\u008bY\u00ae\u0014\u00a4\u00f7\u00ca\u00fd:B\u00c8\u00b9c\u00165\u0015Ln@\u00e89\u00dc\u0088/\"\u0005\u0002\\\u00d9\u00d0\u00ceW}\u0089V\u00fb\u00daM\u0096G\u00fb\u00e5\u00f4a\u00e4\u00b03\u00ae\u009f\u00cc\u00cf\u00cd\u00f0\u00aff\u0005\u0001\u008d\u00f0e\u00d8\u00abs\u00e6\u0094\u00bf\u0088\u00a7\u00d0\u0005\"\"\u00e4\u00f9\u00c7\u00a9\u0086\u0087\u00bb\u00f8\u001f+~FF\u0003\u00b0<n\u0091}\"\u00aaJ\u00c7\u00a5\u00f3\u00c4\u0098C\u0011V\u0016l\u00fd\u00e3\u0099\u008e\u008d\u0086\u0089{\u00d6\u00d1\u008a\u00b1\u00db\u0089\u009e\u000e\u00cf?\u00ddc<oYb\u00ef\u009b\u00d7*ZTZ\u00c1\u000f\u00d9\u00bbb\u00b8\u00eaz\u001en\u00ce\n\u0082\u00bc\u001e!\u0007\u0092\u000e\u00c0\u00d9\u008c<\u00c4\u0088i\u00d9\u009b\u00cd1`\u00f1\\\u0084p\u0006lJ}\u00adL\u00d9\u00efD\u001b\u00dc\u0012\u009062\u008e\u00e3\u00b4B\u00a9\u00bd\u00e4\u00b0/k\u0018\u009c{\u001a\u00bd\u00ae\u00f9\u00c7W\u00e2C\u00ca\u00d2\u00a8\u008f%\u00a5\u00e1\u0006\u0002\u00ff\u0093`C\u00b4.\u00bf\u0095^\u001f`\u00cdv\u0006mO9\u0086\u00c6J\t\u00ea\u0084ys5\u000e\u009b9\u00fd\u008b\u00cd3\u00a1S\u00c2\u00c7\u00c4\u00b5\u008e!(\u00f0\u0004\u0097\u000e5kHH\u00deJ\u0018s\u00efY\u00ec\u00d8\u00d6\u00a6\u0096i\u00ael\u00afu\u00a5!\u0010\u00d1Y\u00e4\u0088\u00f2\u00f2>\u00a8\u0012\u00b9\u000e\u00a7".length();
        int n12 = 24;
        int n13 = -1;
        while (true) {
            int n14 = ++n13;
            byte[] byArray3 = cipher.doFinal(string.substring(n14, n14 + n12).getBytes("ISO-8859-1"));
            stringArray[n10++] = V513Cb.a(byArray3).intern();
            if ((n13 += n12) >= n11) break;
            n12 = string.charAt(n13);
        }
        b = stringArray;
        c = new String[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        int n15 = 1;
        while (true) {
            if (n15 >= 8) {
                cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l11 = -8064825719299870291L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                e = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                f = new V513Cb();
                return;
            }
            byArray5 = byArray5;
            byArray5[n15] = (byte)(l10 << n15 * 8 >>> 56);
            ++n15;
        }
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7DA0;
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
                throw new RuntimeException("su/catlean/V513Cb", exception);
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
            V513Cb.c[n11] = V513Cb.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = V513Cb.a(n10, l10);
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
            throw new RuntimeException("su/catlean/V513Cb" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(V513Cb.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

