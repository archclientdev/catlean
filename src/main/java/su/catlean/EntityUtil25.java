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
import net.minecraft.entity.Entity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.network.AfterSendPacket;
import su.catlean.api.event.events.network.ReceivePacket;
import su.catlean.api.event.events.player.AfterElytraEvent;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.PreElytraEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.api.event.events.player.SetPoseEvent;
import su.catlean.api.event.events.world.FireWorkVelocityEvent;
import su.catlean.VN0csc;
import su.catlean.Internal14;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.FlightEngine;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ElytraSwap;
import su.catlean.ReflectionUtil165;

public final class EntityUtil25
implements Internal14 {
    @NotNull
    public static final EntityUtil25 O;
    private static final String a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;

    private EntityUtil25() {
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void m(char a, @NotNull PreSyncEvent e, long a) {
        block51: {
            block58: {
                block57: {
                    block56: {
                        block55: {
                            block53: {
                                block54: {
                                    block52: {
                                        block50: {
                                            block48: {
                                                block49: {
                                                    EnumHolder135 = var5_4 = (long)a << 48 | a << 16 >>> 16;
                                                    var7_5 = EnumHolder135 ^ 57592916318603L;
                                                    var9_6 = EnumHolder135 ^ 33924611847019L;
                                                    var11_7 = EnumHolder135 ^ 24260316304117L;
                                                    Proxy = EnumHolder135 ^ 71512471407954L;
                                                    var13_8 = (int)(Proxy >>> 48);
                                                    var14_9 = (int)(Proxy << 16 >>> 48);
                                                    var15_10 = (int)(Proxy << 32 >>> 32);
                                                    var16_11 = EnumHolder135 ^ 123346975622793L;
                                                    ShaderManager = EnumHolder135 ^ 4464776442328L;
                                                    var18_12 = (int)(ShaderManager >>> 48);
                                                    var19_13 = (int)(ShaderManager << 16 >>> 32);
                                                    var20_14 = (int)(ShaderManager << 48 >>> 48);
                                                    Internal36 = ReflectionInterop.a("A", (long)3474368429188696727L, (long)var5_4);
                                                    Intrinsics.checkNotNullParameter(e, "e");
                                                    var21_15 = Internal36;
                                                    try {
                                                        try {
                                                            ReflectionUtil156 = Mc.f(var9_6).isOnGround();
                                                            if (var21_15 == null) break block48;
                                                            if (ReflectionUtil156 == 0) break block49;
                                                        }
                                                        catch (NumberFormatException EnumHolder136) {
                                                            throw new NumberFormatException();
                                                        }
                                                        FlightEngine.k.q(true);
                                                    }
                                                    catch (NumberFormatException EnumHolder137) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                ReflectionUtil156 = Mc.f(var9_6).isGliding();
                                            }
                                            try {
                                                try {
                                                    ReflectionUtil157 = var21_15;
                                                    if (a > 0L) {
                                                        if (ReflectionUtil157 == null) break block50;
                                                        if (ReflectionUtil156 != 0) break block51;
                                                    }
                                                    ** GOTO lbl61
                                                }
                                                catch (NumberFormatException RenderUtil08) {
                                                    throw new NumberFormatException();
                                                }
                                                ReflectionUtil156 = FlightEngine.k.h((short)var13_8, (short)var14_9, var15_10);
                                            }
                                            catch (NumberFormatException ItemUtil10) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                ReflectionUtil157 = var21_15;
lbl61:
                                                // WatermarkWidget sources

                                                if (a > 0L) {
                                                    if (ReflectionUtil157 == null) break block52;
                                                    if (ReflectionUtil156 == 0) break block51;
                                                }
                                                ** GOTO lbl86
                                            }
                                            catch (NumberFormatException v10) {
                                                throw new NumberFormatException();
                                            }
                                            ReflectionUtil156 = FlightEngine.k.Nn();
                                        }
                                        catch (NumberFormatException v11) {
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
                                                                    ReflectionUtil157 = var21_15;
lbl86:
                                                                    // WatermarkWidget sources

                                                                    if (ReflectionUtil157 == null) break block53;
                                                                    if (ReflectionUtil156 == 0) break block54;
                                                                }
                                                                catch (NumberFormatException v12) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                ReflectionUtil156 = Mc.f(var9_6).isOnGround();
                                                                if (var21_15 == null) break block53;
                                                            }
                                                            catch (NumberFormatException v13) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (ReflectionUtil156 != 0) break block54;
                                                        }
                                                        catch (NumberFormatException v14) {
                                                            throw new NumberFormatException();
                                                        }
                                                        cfr_temp_0 = MovementEngine.v.s() - 0.0;
                                                        ReflectionUtil156 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                        if (var21_15 == null) break block53;
                                                    }
                                                    catch (NumberFormatException v15) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (ReflectionUtil156 <= 0) break block54;
                                                }
                                                catch (NumberFormatException v16) {
                                                    throw new NumberFormatException();
                                                }
                                                ReflectionUtil156 = (int)FlightEngine.k.N_(var7_5);
                                                v17 = var21_15;
                                                if (a >= '\u0000') {
                                                    if (v17 == null) break block53;
                                                }
                                                ** GOTO lbl148
                                            }
                                            catch (NumberFormatException v18) {
                                                throw new NumberFormatException();
                                            }
                                            if (ReflectionUtil156 == 0) break block54;
                                        }
                                        catch (NumberFormatException v19) {
                                            throw new NumberFormatException();
                                        }
                                        ReflectionUtil165.E.a(0.3f);
                                    }
                                    catch (NumberFormatException v20) {
                                        throw new NumberFormatException();
                                    }
                                }
                                ReflectionUtil156 = Mc.f(var9_6).isOnGround();
                            }
                            try {
                                try {
                                    v17 = var21_15;
lbl148:
                                    // WatermarkWidget sources

                                    if (a >= 0L) {
                                        if (v17 == null) break block55;
                                        if (ReflectionUtil156 != 0) break block51;
                                    }
                                    ** GOTO lbl167
                                }
                                catch (NumberFormatException v21) {
                                    throw new NumberFormatException();
                                }
                                ReflectionUtil156 = (int)FlightEngine.k.N_(var7_5);
                            }
                            catch (NumberFormatException v22) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                v17 = var21_15;
lbl167:
                                // WatermarkWidget sources

                                if (a >= '\u0000') {
                                    if (v17 == null) break block56;
                                    if (ReflectionUtil156 == 0) break block51;
                                }
                                ** GOTO lbl188
                            }
                            catch (NumberFormatException v23) {
                                throw new NumberFormatException();
                            }
                            cfr_tempFixall = Mc.f(var9_6).getVelocity().getY() - 0.0;
                            ReflectionUtil156 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                        }
                        catch (NumberFormatException v24) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                v17 = var21_15;
lbl188:
                                // WatermarkWidget sources

                                if (v17 == null) break block57;
                                if (ReflectionUtil156 >= 0) break block51;
                            }
                            catch (NumberFormatException v25) {
                                throw new NumberFormatException();
                            }
                            v26 = FlightEngine.k.ju();
                            if (var21_15 == null) break block58;
                        }
                        catch (NumberFormatException v27) {
                            throw new NumberFormatException();
                        }
                        ReflectionUtil156 = (int)v26.C((int)((float)EntityUtil25.a("n", (int)23341, (long)(2437977274467139525L ^ var5_4)) * FlightEngine.k.jA((char)var18_12, var19_13, (char)var20_14)), var16_11);
                    }
                    catch (NumberFormatException v28) {
                        throw new NumberFormatException();
                    }
                }
                if (ReflectionUtil156 == 0) {
                    return;
                }
                FlightEngine.k.ju().a();
                ElytraSwap.P.x(true);
                VN0csc.G((Packet)new ClientCommandC2SPacket((Entity)Mc.f(var9_6), ClientCommandC2SPacket.Mode.START_FALL_FLYING), var11_7);
                FlightEngine.k.q(false);
                v26 = FlightEngine.k.jD();
            }
            v26.a();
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
        block44: {
            block45: {
                block38: {
                    block43: {
                        block42: {
                            block41: {
                                block39: {
                                    block40: {
                                        block36: {
                                            block37: {
                                                block47: {
                                                    block35: {
                                                        block34: {
                                                            block46: {
                                                                block33: {
                                                                    block32: {
                                                                        EnumHolder135 = a;
                                                                        var4_3 = EnumHolder135 ^ 78897469006228L;
                                                                        var6_4 = EnumHolder135 ^ 96408999653272L;
                                                                        var8_5 = EnumHolder135 ^ 106484297376100L;
                                                                        var10_6 = EnumHolder135 ^ 27402027415705L;
                                                                        var12_7 = EnumHolder135 ^ 43163650186002L;
                                                                        Proxy = EnumHolder135 ^ 72886740406711L;
                                                                        var14_8 = (int)(Proxy >>> 48);
                                                                        var15_9 = (int)(Proxy << 16 >>> 48);
                                                                        var16_10 = (int)(Proxy << 32 >>> 32);
                                                                        ShaderManager = EnumHolder135 ^ 102318483369692L;
                                                                        var17_11 = (int)(ShaderManager >>> 48);
                                                                        var18_12 = (int)(ShaderManager << 16 >>> 32);
                                                                        var19_13 = (int)(ShaderManager << 48 >>> 48);
                                                                        var20_14 = EnumHolder135 ^ 135046023273672L;
                                                                        var22_15 = EnumHolder135 ^ 95870392352516L;
                                                                        Internal36 = EnumHolder135 ^ 2215135940718L;
                                                                        var24_16 = (int)(Internal36 >>> 32);
                                                                        var25_17 = (int)(Internal36 << 32 >>> 48);
                                                                        var26_18 = (int)(Internal36 << 48 >>> 48);
                                                                        var27_19 = EnumHolder135 ^ 25403351302326L;
                                                                        ReflectionUtil156 = ReflectionInterop.a("A", (long)2465740242898376856L, (long)a);
                                                                        Intrinsics.checkNotNullParameter(e, "e");
                                                                        var29_20 = ReflectionUtil156;
                                                                        try {
                                                                            try {
                                                                                EnumHolder136 = Intrinsics.areEqual(Mc.f(var8_5).getInventory().getStack((int)EntityUtil25.a("n", (int)9963, (long)(8288454054471815182L ^ a))).getItem(), Items.ELYTRA);
                                                                                if (var29_20 == null) break block32;
                                                                                if (!EnumHolder136) break block33;
                                                                            }
                                                                            catch (NumberFormatException EnumHolder137) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            EnumHolder136 = Mc.f(var8_5).isGliding();
                                                                        }
                                                                        catch (NumberFormatException ReflectionUtil157) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    if (EnumHolder136) break block46;
                                                                }
                                                                return;
                                                            }
                                                            try {
                                                                try {
                                                                    RenderUtil08 = MovementEngine.v;
                                                                    ItemUtil10 = FlightEngine.k.jY(var4_3);
                                                                    v10 = FlightEngine.k;
                                                                    if (var29_20 == null) break block34;
                                                                    if (!v10.NP(var12_7)) break block35;
                                                                }
                                                                catch (NumberFormatException v11) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v10 = FlightEngine.k;
                                                            }
                                                            catch (NumberFormatException v12) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        var32_21 = v10.Ng(var27_19);
                                                        var36_22 = ItemUtil10;
                                                        var35_23 = RenderUtil08;
                                                        var33_24 = false;
                                                        FlightEngine.k.Y(FlightEngine.k.jI() + var32_21);
                                                        var37_26 = FlightEngine.k.jI();
                                                        RenderUtil08 = var35_23;
                                                        ItemUtil10 = var36_22;
                                                        var31_27 = var37_26 / 100.0f;
                                                        var33_25 = 1.0;
                                                        v13 = Math.min(var31_27, var33_25);
                                                        break block47;
                                                    }
                                                    v13 = 1.0;
                                                }
                                                var30_28 = MovementEngine.H(RenderUtil08, ItemUtil10 * (float)v13, false, 0.0f, 0.0f, 0.0f, (int)EntityUtil25.a("n", (int)24190, (long)(1817684991906850968L ^ a)), var20_14, null);
                                                try {
                                                    try {
                                                        e.setX(var30_28[0]);
                                                        v14 = e;
                                                        v15 = Mc.H((short)((short)var14_8), (short)((short)var15_9), (int)var16_10).options.jumpKey.isPressed();
                                                        v16 = var29_20;
                                                        if (a > 0L) {
                                                            if (v16 == null) break block36;
                                                            if (!v15) break block37;
                                                        }
                                                        ** GOTO lbl113
                                                    }
                                                    catch (NumberFormatException v17) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v18 = FlightEngine.k.I(var6_4);
                                                    break block38;
                                                }
                                                catch (NumberFormatException v19) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v15 = Mc.H((short)((short)var14_8), (short)((short)var15_9), (int)var16_10).options.sneakKey.isPressed();
                                        }
                                        try {
                                            try {
                                                v16 = var29_20;
lbl113:
                                                // WatermarkWidget sources

                                                if (a >= 0L) {
                                                    if (v16 == null) break block39;
                                                    if (!v15) break block40;
                                                }
                                                ** GOTO lbl135
                                            }
                                            catch (NumberFormatException v20) {
                                                throw new NumberFormatException();
                                            }
                                            v18 = -((double)FlightEngine.k.Nv(var10_6));
                                            break block38;
                                        }
                                        catch (NumberFormatException v21) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v15 = FlightEngine.k.jU((short)var17_11, var18_12, (short)var19_13);
                                }
                                try {
                                    try {
                                        if (a < 0L) break block41;
                                        v16 = var29_20;
lbl135:
                                        // WatermarkWidget sources

                                        if (v16 == null) break block41;
                                        if (!v15) break block42;
                                    }
                                    catch (NumberFormatException v22) {
                                        throw new NumberFormatException();
                                    }
                                    v15 = MovementEngine.v.Y(var24_16, (short)var25_17, (short)var26_18);
                                }
                                catch (NumberFormatException v23) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                if (!v15) break block42;
                                v24 = (double)Mc.f(var8_5).getPitch() / 90.0 * (double)(-FlightEngine.k.I(var6_4)) * (double)Math.signum(Mc.f((long)var8_5).input.getMovementInput().y);
                                break block43;
                            }
                            catch (NumberFormatException v25) {
                                throw new NumberFormatException();
                            }
                        }
                        v24 = 0.0;
                    }
                    v18 = v24 - 0.08 * (double)FlightEngine.k.j4(var22_15);
                }
                try {
                    try {
                        v14.setY(v18);
                        e.setZ(var30_28[1]);
                        if (var29_20 == null) break block44;
                        if (MovementEngine.v.Y(var24_16, (short)var25_17, (short)var26_18)) break block45;
                    }
                    catch (NumberFormatException v26) {
                        throw new NumberFormatException();
                    }
                    FlightEngine.k.Y(0.0f);
                }
                catch (NumberFormatException v27) {
                    throw new NumberFormatException();
                }
            }
            Mc.f(var8_5).setVelocity(e.getX(), e.getY(), e.getZ());
            e.cancel();
        }
    }

    @Override
    public void y(long a10, @NotNull AfterSendPacket event) {
        Intrinsics.checkNotNullParameter(event, a);
    }

    @Override
    public void D(long a10, @NotNull ReceivePacket e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    @Override
    public void n(int a10, @NotNull PlayerUpdateEvent e10, char a11, int a12) {
        Intrinsics.checkNotNullParameter(e10, "e");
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

    @Override
    public void n(@NotNull ReceivePacket e10, long a10) {
        Intrinsics.checkNotNullParameter(e10, "e");
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l10 = KeyCombiner.a(2990809080287671657L, 694213128700152353L, MethodHandles.lookup().lookupClass()).a(250140768129250L) ^ 0x221AFA18D325L;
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
        byte[] byArray3 = cipher.doFinal("\u0006\u00bf4\u0018g\u00e5\u00ec\u00ca".getBytes("ISO-8859-1"));
        a = EntityUtil25.a(byArray3).intern();
        d = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l10 >>> 56);
        for (int i11 = 1; i11 < 8; ++i11) {
            byArray5 = byArray5;
            byArray5[i11] = (byte)(l10 << i11 * 8 >>> 56);
        }
        cipher2.init(WatermarkWidget, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n10 = 0;
        String string = "4\\Q\u0011:L\u0086.g\u0095^\u0091\u0080 \u008c\u00c0\u000fQ\n\u00af\u0003ufh";
        int n11 = "4\\Q\u0011:L\u0086.g\u0095^\u0091\u0080 \u008c\u00c0\u000fQ\n\u00af\u0003ufh".length();
        int n12 = 0;
        do {
            byte[] byArray6 = string.substring(n12, n12 += 8).getBytes("ISO-8859-1");
            int n13 = n10++;
            long l11 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
            lArray[n13] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n12 < n11);
        b = lArray;
        c = new Integer[3];
        O = new EntityUtil25();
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

    private static int a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5589;
        if (c[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = b[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/EntityUtil25", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            EntityUtil25.c[n11] = n12;
        }
        return c[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = EntityUtil25.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/EntityUtil25" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil25.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

