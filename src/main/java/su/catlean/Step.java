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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.gofra.Flow;
import su.catlean.VN0csc;
import su.catlean.EnumHolder65;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil165;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class Step
extends ModuleBase {
    @NotNull
    public static final Step o;
    static final KProperty[] Y;
    @NotNull
    private static final LambdaFn41 V;
    @NotNull
    private static final LambdaFn33 c;
    @NotNull
    private static final BooleanSetting W;
    @NotNull
    private static final BooleanSetting i;
    private static final long b;
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] k;
    private static final Map l;

    private Step(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x71C803EEAC90L;
        long cfr_ignored_0 = 0x67C1863BF27DA85DL ^ l10;
        super(l11, "step", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder65 k(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x57070CCA4F36L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder65)((Object)V.k((short)n10, this, Y[0], (short)n11, n12));
    }

    private final void U(short s10, EnumHolder65 hc2, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x79B5B95A21FAL;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        V.P(this, n11, Y[0], (short)n12, (Object)hc2, (short)n13);
    }

    private final float K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4BBE72A4529AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)c.k((short)n10, this, Y[1], (short)n11, n12)).floatValue();
    }

    private final void Y(float f10, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x185035888475L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        c.P(this, n10, Y[1], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final boolean d(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x75C77E8EBFDEL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)W.k((short)n10, this, Y[WatermarkWidget], (short)n11, n12);
    }

    private final void c(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5EA4EFEE5466L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        W.P(this, n10, Y[WatermarkWidget], (short)n11, bl2, (short)n12);
    }

    private final boolean m(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x114D994E5F37L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)i.k((short)n10, this, Y[3], (short)n11, n12);
    }

    private final void p(long l10, boolean bl2) {
        long l11 = (l10 = b ^ l10) ^ 0x252329196B35L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        i.P(this, n10, Y[3], (short)n11, bl2, (short)n12);
    }

    @Override
    public void a(long l10) {
        long l11 = l10 ^ 0x2E65CFE96813L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        this.I((short)n10, n11, n12, 0.6f);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    public final void N(@NotNull PreSyncEvent e) {
        block90: {
            block92: {
                block93: {
                    block91: {
                        block89: {
                            block94: {
                                block88: {
                                    block87: {
                                        block86: {
                                            block85: {
                                                block84: {
                                                    block80: {
                                                        block83: {
                                                            block81: {
                                                                block82: {
                                                                    block78: {
                                                                        block79: {
                                                                            block77: {
                                                                                block76: {
                                                                                    block75: {
                                                                                        block73: {
                                                                                            block71: {
                                                                                                block72: {
                                                                                                    EnumHolder135 = var2_2 = Step.b ^ 46914259479335L;
                                                                                                    var4_3 = EnumHolder135 ^ 120517864269348L;
                                                                                                    var6_4 = EnumHolder135 ^ 28329234534576L;
                                                                                                    var8_5 = EnumHolder135 ^ 16059308361567L;
                                                                                                    Proxy = EnumHolder135 ^ 48419643307916L;
                                                                                                    var10_6 = (int)(Proxy >>> 48);
                                                                                                    var11_7 = (int)(Proxy << 16 >>> 48);
                                                                                                    var12_8 = (int)(Proxy << 32 >>> 32);
                                                                                                    var13_9 = EnumHolder135 ^ 87257398236876L;
                                                                                                    var15_10 = EnumHolder135 ^ 6945543546561L;
                                                                                                    var17_11 = EnumHolder135 ^ 9992908162765L;
                                                                                                    ShaderManager = EnumHolder135 ^ 50639600785398L;
                                                                                                    var19_12 = (int)(ShaderManager >>> 48);
                                                                                                    var20_13 = (int)(ShaderManager << 16 >>> 32);
                                                                                                    var21_14 = (int)(ShaderManager << 48 >>> 48);
                                                                                                    var22_15 = EnumHolder135 ^ 92244293438304L;
                                                                                                    Intrinsics.checkNotNullParameter(e, "e");
                                                                                                    var25_16 = true;
                                                                                                    try {
                                                                                                        try {
                                                                                                            Internal36 = this;
                                                                                                            if (!var25_16) break block71;
                                                                                                            if (Internal36.k(var13_9) != EnumHolder65.NCP_2) break block72;
                                                                                                        }
                                                                                                        catch (NumberFormatException ReflectionUtil156) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        return;
                                                                                                    }
                                                                                                    catch (NumberFormatException EnumHolder136) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                Internal36 = this;
                                                                                            }
                                                                                            try {
                                                                                                block74: {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                EnumHolder137 = Internal36.m(var17_11);
                                                                                                                if (!var25_16) break block73;
                                                                                                                if (!EnumHolder137) break block74;
                                                                                                            }
                                                                                                            catch (NumberFormatException ReflectionUtil157) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            EnumHolder137 = Mc.H((short)((short)var10_6), (short)((short)var11_7), (int)var12_8).options.sneakKey.isPressed();
                                                                                                            if (!var25_16) break block73;
                                                                                                        }
                                                                                                        catch (NumberFormatException RenderUtil08) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        if (!EnumHolder137) {
                                                                                                        }
                                                                                                        ** GOTO lbl136
                                                                                                    }
                                                                                                    catch (NumberFormatException ItemUtil10) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                EnumHolder137 = Mc.f((long)var8_5).getAbilities().flying;
                                                                                            }
                                                                                            catch (NumberFormatException v10) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                if (!var25_16) break block75;
                                                                                                if (!EnumHolder137) {
                                                                                                }
                                                                                                ** GOTO lbl136
                                                                                            }
                                                                                            catch (NumberFormatException v11) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            EnumHolder137 = Mc.f(var8_5).isRiding();
                                                                                        }
                                                                                        catch (NumberFormatException v12) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            if (!var25_16) break block76;
                                                                                            if (!EnumHolder137) {
                                                                                            }
                                                                                            ** GOTO lbl136
                                                                                        }
                                                                                        catch (NumberFormatException v13) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        EnumHolder137 = Mc.f(var8_5).isTouchingWater();
                                                                                    }
                                                                                    catch (NumberFormatException v14) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (!var25_16) break block77;
                                                                                        if (!EnumHolder137) {
                                                                                        }
                                                                                        ** GOTO lbl136
                                                                                    }
                                                                                    catch (NumberFormatException v15) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    EnumHolder137 = Mc.f(var8_5).isGliding();
                                                                                }
                                                                                catch (NumberFormatException v16) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    if (!var25_16) break block78;
                                                                                    if (!EnumHolder137) break block79;
                                                                                }
                                                                                catch (NumberFormatException v17) {
                                                                                    throw new NumberFormatException();
                                                                                }
lbl136:
                                                                                // 5 sources

                                                                                this.I((short)var19_12, var20_13, var21_14, 0.6f);
                                                                                return;
                                                                            }
                                                                            catch (NumberFormatException v18) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        EnumHolder137 = Mc.f(var8_5).isOnGround();
                                                                    }
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (!EnumHolder137) break block80;
                                                                                v19 = this;
                                                                                v20 = this;
                                                                                if (!var25_16) break block81;
                                                                            }
                                                                            catch (NumberFormatException v21) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            if (v20.k(var13_9) != EnumHolder65.STRICT_NCP) break block82;
                                                                        }
                                                                        catch (NumberFormatException v22) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        v23 = 1.0f;
                                                                        break block83;
                                                                    }
                                                                    catch (NumberFormatException v24) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                v20 = this;
                                                            }
                                                            v23 = v20.K(var22_15);
                                                        }
                                                        var24_17 = v23;
                                                        try {
                                                            v19.I((short)var19_12, var20_13, var21_14, var24_17);
                                                            if (var25_16) break block84;
                                                            ReflectionInterop.a("A", (Object)new int[1], (long)-4289128675930077246L, (long)var2_2);
                                                        }
                                                        catch (NumberFormatException v25) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    this.I((short)var19_12, var20_13, var21_14, 0.6f);
                                                }
                                                try {
                                                    try {
                                                        v26 = this.k(var13_9);
                                                        v27 = EnumHolder65.NCP;
                                                        if (!var25_16) break block85;
                                                        if (v26 == v27) break block86;
                                                    }
                                                    catch (NumberFormatException v28) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v26 = this.k(var13_9);
                                                    v27 = EnumHolder65.STRICT_NCP;
                                                }
                                                catch (NumberFormatException v29) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            if (v26 != v27) break block90;
                                        }
                                        var26_18 = Mc.f(var8_5).getY() - Mc.f((long)var8_5).lastY;
                                        try {
                                            try {
                                                cfr_temp_0 = var26_18 - 0.75;
                                                v30 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                if (!var25_16) break block87;
                                                if (v30 <= 0) break block88;
                                            }
                                            catch (NumberFormatException v31) {
                                                throw new NumberFormatException();
                                            }
                                            cfr_tempFixall = var26_18 - (double)this.K(var22_15);
                                            v30 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall > 0.0 ? 1 : -1);
                                        }
                                        catch (NumberFormatException v32) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    if (v30 <= 0) break block94;
                                }
                                return;
                            }
                            var28_19 = this.t(var26_18, var6_4);
                            try {
                                v33 = var28_19;
                                if (!var25_16) break block89;
                                if (v33 == null) break block90;
                            }
                            catch (NumberFormatException v34) {
                                throw new NumberFormatException();
                            }
                            v33 = var28_19;
                        }
                        try {
                            try {
                                v35 = v33.length;
                                if (!var25_16) break block91;
                                if (v35 <= 1) break block90;
                            }
                            catch (NumberFormatException v36) {
                                throw new NumberFormatException();
                            }
                            v35 = (int)this.d(var4_3);
                        }
                        catch (NumberFormatException v37) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            if (!var25_16) break block92;
                            if (v35 == 0) break block93;
                        }
                        catch (NumberFormatException v38) {
                            throw new NumberFormatException();
                        }
                        ReflectionUtil165.E.a(1.0f / (float)var28_19.length);
                    }
                    catch (NumberFormatException v39) {
                        throw new NumberFormatException();
                    }
                }
                v35 = 0;
            }
            var30_21 = var28_19.length;
            for (var29_20 = v701305; var29_20 < var30_21; ++var29_20) {
                var31_22 = var28_19[var29_20];
                try {
                    VN0csc.G((Packet)new PlayerMoveC2SPacket.PositionAndOnGround(Mc.f((long)var8_5).lastX, Mc.f((long)var8_5).lastY + var31_22, Mc.f((long)var8_5).lastZ, false, Mc.f((long)var8_5).horizontalCollision), var15_10);
                    if (var25_16) {
                        if (var25_16) continue;
                        break;
                    }
                    break block90;
                }
                catch (NumberFormatException v40) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (this.k(var13_9) == EnumHolder65.STRICT_NCP) {
                    VN0csc.G((Packet)new PlayerMoveC2SPacket.PositionAndOnGround(Mc.f((long)var8_5).lastX, Mc.f((long)var8_5).lastY + var26_18, Mc.f((long)var8_5).lastZ, false, Mc.f((long)var8_5).horizontalCollision), var15_10);
                }
            }
            catch (NumberFormatException v41) {
                throw new NumberFormatException();
            }
        }
    }

    @Flow
    private final void e(MoveEvent moveEvent) {
        block32: {
            block38: {
                double d10;
                boolean bl2;
                block42: {
                    block43: {
                        boolean bl3;
                        block39: {
                            block40: {
                                block36: {
                                    block34: {
                                        Step om2;
                                        long l10;
                                        int n10;
                                        int n11;
                                        int n12;
                                        long l11;
                                        block33: {
                                            long l12;
                                            long l13 = l12 = b ^ 0x604BD83F0597L;
                                            l11 = l13 ^ 0x447BD2A4A9EFL;
                                            long l14 = l13 ^ 0x66E95859D93CL;
                                            n12 = (int)(l14 >>> 48);
                                            n11 = (int)(l14 << 16 >>> 48);
                                            n10 = (int)(l14 << 32 >>> 32);
                                            long l15 = l13 ^ 0x5BCF9C3B87CL;
                                            l10 = l13 ^ 0x43F66C47A87DL;
                                            bl2 = false;
                                            try {
                                                try {
                                                    try {
                                                        if (!Mc.f((long)l11).horizontalCollision) break block32;
                                                        om2 = this;
                                                        if (bl2) break block33;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (om2.k(l15) != EnumHolder65.NCP_2) break block32;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                om2 = this;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            block35: {
                                                try {
                                                    try {
                                                        try {
                                                            bl3 = om2.m(l10);
                                                            if (bl2) break block34;
                                                            if (!bl3) break block35;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        bl3 = Mc.H((short)((short)n12), (short)((short)n11), (int)n10).options.sneakKey.isPressed();
                                                        if (bl2) break block34;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (bl3) break block32;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            bl3 = Mc.f(l11).isOnGround();
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        double d11;
                                        block37: {
                                            try {
                                                try {
                                                    if (bl2) break block36;
                                                    if (!bl3) break block37;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                moveEvent.setY(0.42);
                                                if (!bl2) break block38;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        bl3 = (d11 = moveEvent.getY() - -0.1552320045166016) == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    if (bl2) break block39;
                                    if (bl3) break block40;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                bl3 = true;
                                break block39;
                            }
                            bl3 = false;
                        }
                        try {
                            try {
                                double d12;
                                block41: {
                                    try {
                                        if (!bl3) break block41;
                                        moveEvent.setY(0.333);
                                        if (!bl2) break block38;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                d10 = (d12 = moveEvent.getY() - -0.230527368912964) == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                                if (bl2) break block42;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (d10 != false) break block43;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        d10 = 1.0;
                        break block42;
                    }
                    d10 = 0.0;
                }
                try {
                    block44: {
                        try {
                            if (d10 == false) break block44;
                            moveEvent.setY(0.25);
                            if (!bl2) break block38;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            moveEvent.cancel();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final double[] t(double var1Fixall, long var3_2) {
        var3_2 = Step.b ^ var3_2;
        var5_3 = ReflectionInterop.a("A", (long)8761192923376485628L, (long)var3_2);
        try {
            EnumHolder135 = (int)(var1Fixall * (double)Step.c("v", (int)17511, (long)(7230329531549799067L ^ var3_2)));
            if (var5_3 == false) {
            }
            ** GOTO lbl15
        }
        catch (NumberFormatException Proxy) {
            throw new NumberFormatException();
        }
        {
            ** switch (EnumHolder135)
        }
lbl-1000:
        // 1 sources

        {
            case 7500: 
            case 10000: {
                EnumHolder135 = WatermarkWidget;
lbl15:
                // WatermarkWidget sources

                var6_4 = new double[EnumHolder135];
                var6_4[0] = 0.42;
                var6_4[1] = 0.753;
                ShaderManager = var6_4;
                break;
            }
lbl20:
            // 1 sources

            case 8125: 
            case 8750: {
                var6_5 = new double[]{0.39, 0.7};
                ShaderManager = var6_5;
                break;
            }
lbl24:
            // 1 sources

            case 15000: {
                var6_6 = new double[Step.c("v", (int)7500, (long)(9037383272538508218L ^ var3_2))];
                var6_6[0] = 0.42;
                var6_6[1] = 0.75;
                var6_6[WatermarkWidget] = 1.0;
                var6_6[3] = 1.16;
                var6_6[4] = 1.23;
                var6_6[5] = 1.WatermarkWidget;
                ShaderManager = var6_6;
                break;
            }
lbl34:
            // 1 sources

            case 20000: {
                var6_7 = new double[Step.c("v", (int)24956, (long)(7972989892006475657L ^ var3_2))];
                var6_7[0] = 0.42;
                var6_7[1] = 0.78;
                var6_7[WatermarkWidget] = 0.63;
                var6_7[3] = 0.51;
                var6_7[4] = 0.9;
                var6_7[5] = 1.21;
                var6_7[Step.c("v", (int)17451, (long)(5331458867529437919L ^ var3_2))] = 1.45;
                var6_7[Step.c("v", (int)12474, (long)(5982981875575891522L ^ var3_2))] = 1.43;
                ShaderManager = var6_7;
                break;
            }
lbl46:
            // 1 sources

            case 25000: {
                var6_8 = new double[Step.c("v", (int)26052, (long)(935819646533366586L ^ var3_2))];
                var6_8[0] = 0.425;
                var6_8[1] = 0.821;
                var6_8[WatermarkWidget] = 0.699;
                var6_8[3] = 0.599;
                var6_8[4] = 1.022;
                var6_8[5] = 1.372;
                var6_8[Step.c("v", (int)17451, (long)(5331458867529437919L ^ var3_2))] = 1.652;
                var6_8[Step.c("v", (int)14360, (long)(8373544573588483809L ^ var3_2))] = 1.869;
                var6_8[Step.c("v", (int)8680, (long)(8241924338785695507L ^ var3_2))] = WatermarkWidget.019;
                var6_8[Step.c("v", (int)8976, (long)(4528911398095271407L ^ var3_2))] = 1.907;
                ShaderManager = var6_8;
                break;
            }
lbl60:
            // 1 sources

            default: {
                ShaderManager = null;
            }
        }
        return ShaderManager;
    }

    private final void I(short s10, int n10, int n11, float f10) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x757D9A29FEDBL;
        EntityAttributeInstance entityAttributeInstance = Mc.f(l11).getAttributeInstance(EntityAttributes.STEP_HEIGHT);
        Intrinsics.checkNotNull(entityAttributeInstance);
        entityAttributeInstance.setBaseValue((double)f10);
    }

    private static final boolean J() {
        boolean bl2;
        block8: {
            block7: {
                EnumHolder65 hc2;
                EnumHolder65 hc3;
                block6: {
                    long l10 = b ^ 0x5BFAA5A44910L;
                    long l11 = l10 ^ 0x3E0D8458F4FBL;
                    boolean bl3 = true;
                    try {
                        try {
                            hc3 = o.k(l11);
                            hc2 = EnumHolder65.STRICT_NCP;
                            if (!bl3) break block6;
                            if (hc3 == hc2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        hc3 = o.k(l11);
                        hc2 = EnumHolder65.NCP_2;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (hc3 == hc2) break block7;
                    bl2 = true;
                    break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean C() {
        boolean bl2;
        block8: {
            block7: {
                EnumHolder65 hc2;
                EnumHolder65 hc3;
                block6: {
                    long l10 = b ^ 0x1044C97621B3L;
                    long l11 = l10 ^ 0x75B3E88A9C58L;
                    boolean bl3 = true;
                    try {
                        try {
                            hc3 = o.k(l11);
                            hc2 = EnumHolder65.VANILLA;
                            if (!bl3) break block6;
                            if (hc3 == hc2) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        hc3 = o.k(l11);
                        hc2 = EnumHolder65.NCP_2;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (hc3 == hc2) break block7;
                    bl2 = true;
                    break block8;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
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
                        Step.b = KeyCombiner.a(4557289316951231598L, 8556122861018643864L, MethodHandles.lookup().lookupClass()).a(26389869533012L);
                        EnumHolder135 = var20 = Step.b ^ 28709187893687L;
                        var22Fixall = EnumHolder135 ^ 55142406680726L;
                        var24_2 = EnumHolder135 ^ 92461102795634L;
                        var26_3 = EnumHolder135 ^ 86678976357L;
                        var28_4 = EnumHolder135 ^ 67120860991067L;
                        Step.f = new HashMap<K, V>(13);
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
                        var18_7 = new String[13];
                        var16_8 = 0;
                        var15_9 = "\\G\u00b87\u00f7\u0084Bj\nlM\u0099gW\u00adv\u00b1K\u00fd?A\u00bc\u0006\u00e4 6\u000fj\u00f1\u000bn^\u0086\u00ad\u0086\u0090\u00c5\u00a6\u00d1N\u00bf\u00b7\u00ea\u00c8\u00d5\u0010\u0003\u00cc\u00fc\u00dd\u001a\u00ea\\-\u00ee\u000b>\u0010rn:O@^B\u001e\u00968p\u0012\u0002`\u00c6\u0007\u0010X9\u00b4r\b\u00d0\u0001\u001e\u009e\u00a1\u00b5\u00b45\"\bi8\u00ba\u00c8\u0084\u00b5\u00956\u00d4\u00b8\u008f}\u00bf\u0015\u009c\u001dV\u00d9c\u00a19^\u00a2\u00e4@8 \u00f6\u00cd\u00db\u00b3\u00a5\u0099\u00be_\u00b9T\u00db\u00a1M\u009a%\u0099\u00f5\u00d2\u00e9\u00cfR\u0002\u008f/k\u00ab|f\u00fc~\u0017\u0010\u00b1\u0088JX\u00d4\u00f1g\u00c1|\u0001\u00a8W\u00e8K\u0084\u00f0\u0010Z\u00d8\u0088\u00af\u00d2\u00e4\u0087\u0091\u000eo$\u0006\u00d4\u00b7\u0011\u00a4\u0010\u00c4\u00c5H\u00e2\u00af vr|\u00a1\u001bf\u00c2\u00cf\u00c8\u000b\u0018z\u00a3\u00e2\u000et4\u00ba=\u00e23\u0019\u00fa\u00cb.\u0083\u00d9>\u00af8_\u00fc\u0005\nQ\u0018\u00bb\u008c\u00f0>9p\u0081\f\u009d\u0087\u00c6j\u00d2\u00ad\u0010z\u00af\u0097P\u00bc\u00d99Y\u0089\u0010\u00c99\u009fM\u00e0\u00c8\u00fb\u00a5\u00e0c%\u00e7\u00b0;\nB";
                        var17_10 = "\\G\u00b87\u00f7\u0084Bj\nlM\u0099gW\u00adv\u00b1K\u00fd?A\u00bc\u0006\u00e4 6\u000fj\u00f1\u000bn^\u0086\u00ad\u0086\u0090\u00c5\u00a6\u00d1N\u00bf\u00b7\u00ea\u00c8\u00d5\u0010\u0003\u00cc\u00fc\u00dd\u001a\u00ea\\-\u00ee\u000b>\u0010rn:O@^B\u001e\u00968p\u0012\u0002`\u00c6\u0007\u0010X9\u00b4r\b\u00d0\u0001\u001e\u009e\u00a1\u00b5\u00b45\"\bi8\u00ba\u00c8\u0084\u00b5\u00956\u00d4\u00b8\u008f}\u00bf\u0015\u009c\u001dV\u00d9c\u00a19^\u00a2\u00e4@8 \u00f6\u00cd\u00db\u00b3\u00a5\u0099\u00be_\u00b9T\u00db\u00a1M\u009a%\u0099\u00f5\u00d2\u00e9\u00cfR\u0002\u008f/k\u00ab|f\u00fc~\u0017\u0010\u00b1\u0088JX\u00d4\u00f1g\u00c1|\u0001\u00a8W\u00e8K\u0084\u00f0\u0010Z\u00d8\u0088\u00af\u00d2\u00e4\u0087\u0091\u000eo$\u0006\u00d4\u00b7\u0011\u00a4\u0010\u00c4\u00c5H\u00e2\u00af vr|\u00a1\u001bf\u00c2\u00cf\u00c8\u000b\u0018z\u00a3\u00e2\u000et4\u00ba=\u00e23\u0019\u00fa\u00cb.\u0083\u00d9>\u00af8_\u00fc\u0005\nQ\u0018\u00bb\u008c\u00f0>9p\u0081\f\u009d\u0087\u00c6j\u00d2\u00ad\u0010z\u00af\u0097P\u00bc\u00d99Y\u0089\u0010\u00c99\u009fM\u00e0\u00c8\u00fb\u00a5\u00e0c%\u00e7\u00b0;\nB".length();
                        var14_11 = 24;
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
                            var18_7[var16_8++] = Step.b(var19_13).intern();
                            if ((var13_12 += var14_11) < var17_10) {
                                var14_11 = var15_9.charAt(var13_12);
                                ** continue;
                            }
                            var15_9 = "\u00ca\u0085\u00cd\u00c1\u00f7\u001aS\u00a6v\u00f1\u000bG\u0012\u00c8`\u0019E\u008f\u0084T\u0017N\u009bc\u00df4\u008e\u008b9\u00a7#\u00e4Xoz /\u00bd\b\u00fc \u00df\u00c3\u0085\u009e\u00a6\u0019b|\u0084B\u0090E\u00d8\u0094\n\u00c8\u0084\u00f0\u00c5\u008c\u00e2:\u00e56\u00ce-\u0092\u0096\u0019\u00fcC\u00f8";
                            var17_10 = "\u00ca\u0085\u00cd\u00c1\u00f7\u001aS\u00a6v\u00f1\u000bG\u0012\u00c8`\u0019E\u008f\u0084T\u0017N\u009bc\u00df4\u008e\u008b9\u00a7#\u00e4Xoz /\u00bd\b\u00fc \u00df\u00c3\u0085\u009e\u00a6\u0019b|\u0084B\u0090E\u00d8\u0094\n\u00c8\u0084\u00f0\u00c5\u008c\u00e2:\u00e56\u00ce-\u0092\u0096\u0019\u00fcC\u00f8".length();
                            var14_11 = 40;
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
                            var18_7[var16_8++] = Step.b(var19_13).intern();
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
                Step.d = var18_7;
                Step.e = new String[13];
                Step.l = new HashMap<K, V>(13);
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
                var6_16 = new long[11];
                var3_17 = 0;
                var4_18 = "\u00ff\u0015\u0088\u00ce6\u00bf[j\u00d5\"\u001cH\u009d3\u0012\u001b(\u0014n\u00d4\u00c4\OBFSTR\fI?!6\u001ad/`\u00aeYsq\u009c:\u001b\u00b3l\u0086\u00fei\u00a6\u0096\u00bf\u00bcG\u00bc\u001db9\u00f7\u00e1/\u00e7P\u00fdV\u00cf\u00b5\u00b0g#J\u0014\u00c16q\u00fc1";
                var5_19 = "\u00ff\u0015\u0088\u00ce6\u00bf[j\u00d5\"\u001cH\u009d3\u0012\u001b(\u0014n\u00d4\u00c4\OBFSTR\fI?!6\u001ad/`\u00aeYsq\u009c:\u001b\u00b3l\u0086\u00fei\u00a6\u0096\u00bf\u00bcG\u00bc\u001db9\u00f7\u00e1/\u00e7P\u00fdV\u00cf\u00b5\u00b0g#J\u0014\u00c16q\u00fc1".length();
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
                    var4_18 = "[\u00bc\u0098\u00dc\u00c8\u00bc\u0004\u00ddTF\u0011\u00cd|WatermarkWidget\u00db\u00f9";
                    var5_19 = "[\u00bc\u0098\u00dc\u00c8\u00bc\u0004\u00ddTF\u0011\u00cd|WatermarkWidget\u00db\u00f9".length();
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
        Step.g = var6_16;
        Step.k = new Integer[11];
        var30_24 = new KProperty[4];
        5491043723359936975L ^ var20;
        6106289201081138094L ^ var20;
        var30_24[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Step.class, "mode", "getMode()Lsu/catlean/EnumHolder65;", 0));
        8019503423154959464L ^ var20;
        7878677250417093433L ^ var20;
        var30_24[1] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Step.class, "height", "getHeight()F", 0));
        5688837545125478244L ^ var20;
        2968235920595397893L ^ var20;
        var30_24[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Step.class, "useTimer", "getUseTimer()Z", 0));
        2675353081516341643L ^ var20;
        1367184159544257441L ^ var20;
        var30_24[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Step.class, "pauseIfShift", "getPauseIfShift()Z", 0));
        Step.Y = var30_24;
        Step.o = new Step(var28_4);
        5397605132440288657L ^ var20;
        1463953229526287023L ^ var20;
        Step.V = SettingFactory.M((ModuleApi)Step.o, "mode", EnumHolder65.NCP, null, null, 12, null, var22Fixall);
        6705510369201857091L ^ var20;
        8241954661610511169L ^ var20;
        Step.c = SettingFactory.g(Step.o, "height", WatermarkWidget.0f, RangesKt.rangeTo(1.0f, WatermarkWidget.5f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, J(), ()Ljava/lang/Boolean;)(), 8, var24_2, null);
        4553097768127505909L ^ var20;
        Step.W = SettingFactory.R(Step.o, "timer", true, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, C(), ()Ljava/lang/Boolean;)(), 4, var26_3, null);
        4636493509958292403L ^ var20;
        1388240091146854620L ^ var20;
        Step.i = SettingFactory.R(Step.o, "pause-if-shift", false, null, null, 12, var26_3, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7CBA;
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
                throw new RuntimeException("su/catlean/Step", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            Step.e[n11] = Step.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Step.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Step" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6D6B;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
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
                throw new RuntimeException("su/catlean/Step", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Step.k[n11] = n12;
        }
        return k[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Step.b(n10, l10);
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
            throw new RuntimeException("su/catlean/Step" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Step.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Step.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

