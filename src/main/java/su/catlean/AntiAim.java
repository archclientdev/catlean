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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil69;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.EnumHolder96;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Rotation;
import su.catlean.Mc;
import su.catlean.InputManager;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class AntiAim
extends ModuleBase {
    @NotNull
    public static final AntiAim c;
    static final KProperty[] I;
    @NotNull
    private static final LambdaFn41 V;
    @NotNull
    private static final LambdaFn41 L;
    @NotNull
    private static final LambdaFn29 J;
    @NotNull
    private static final LambdaFn29 b;
    @NotNull
    private static final LambdaFn33 U;
    @NotNull
    private static final LambdaFn33 x;
    @NotNull
    private static final LambdaFn33 u;
    @NotNull
    private static final BooleanSetting q;
    private static float k;
    private static float i;
    private static float g;
    private static float o;
    private static final long d;
    private static final String[] e;
    private static final String[] f;
    private static final Map l;
    private static final long[] m;
    private static final Integer[] n;
    private static final Map r;

    private AntiAim(char c10, int n10, char c11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)c11 << 48 >>> 48) ^ d;
        long l11 = l10 ^ 0x569D086AC0A8L;
        long cfr_ignored_0 = 0x366695569AE1D72DL ^ l10;
        super(l11, "anti-aim", CategoryRegistry.e(), null, 4, null);
    }

    private final p p(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x7A3917A5D5C3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (p)((Object)V.k((short)n10, this, I[0], (short)n11, n12));
    }

    private final p G(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x35079E374E6AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (p)((Object)L.k((short)n10, this, I[1], (short)n11, n12));
    }

    private final int i(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x4421767F56ECL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)J.k((short)n10, this, I[WatermarkWidget], (short)n11, n12)).intValue();
    }

    private final void w(int n10, long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x34A9A326ECC4L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        J.P(this, n11, I[WatermarkWidget], (short)n12, n10, (short)n13);
    }

    private final int H(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x6C4C5F2BCDCFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)b.k((short)n10, this, I[3], (short)n11, n12)).intValue();
    }

    private final void I(int n10, long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x34F0EC562402L;
        int n11 = (int)(l11 >>> 32);
        int n12 = (int)(l11 << 32 >>> 48);
        int n13 = (int)(l11 << 48 >>> 48);
        b.P(this, n11, I[3], (short)n12, n10, (short)n13);
    }

    private final float U(int n10, short s10, short s11) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ d;
        long l11 = l10 ^ 0x63CE6933DC46L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)U.k((short)n11, this, I[4], (short)n12, n13)).floatValue();
    }

    private final void c(float f10, long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x58307A8F0196L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        U.P(this, n10, I[4], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float c(char c10, char c11, int n10) {
        long l10 = ((long)c10 << 48 | (long)c11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ d;
        long l11 = l10 ^ 0x545C05264327L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)x.k((short)n11, this, I[5], (short)n12, n13)).floatValue();
    }

    private final void i(float f10, long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x2ADB3E306AF8L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        x.P(this, n10, I[5], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final float P(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x7999CA2C6FBL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)u.k((short)n10, this, I[AntiAim.c("c", (int)16455, (long)(0x6F6BAF3EA7AE6F8BL ^ l10))], (short)n11, n12)).floatValue();
    }

    private final void h(float f10, long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x5DBC893F03FFL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        u.P(this, n10, I[AntiAim.c("c", (int)16455, (long)(0x6F6BFF73210A1A95L ^ l10))], (short)n11, Float.valueOf(f10), (short)n12);
    }

    private final boolean m(long l10) {
        long l11 = (l10 = d ^ l10) ^ 0x11BB9F52104L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)q.k((short)n10, this, I[AntiAim.c("c", (int)17754, (long)(0x27132E32BEC50D6AL ^ l10))], (short)n11, n12);
    }

    @Flow(priority=10)
    private final void p(PlayerUpdateEvent playerUpdateEvent) {
        float f10;
        float f11;
        p p10;
        p p11;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        block149: {
            long l15;
            block150: {
                int n10;
                long l16;
                long l17;
                int n11;
                int n12;
                int n13;
                block151: {
                    int n14;
                    block152: {
                        int n15;
                        block145: {
                            block146: {
                                int n16;
                                long l18;
                                int n17;
                                int n18;
                                int n19;
                                block147: {
                                    int n20;
                                    block148: {
                                        p p12;
                                        p p13;
                                        block143: {
                                            block144: {
                                                block141: {
                                                    block142: {
                                                        block139: {
                                                            block140: {
                                                                block137: {
                                                                    block138: {
                                                                        block135: {
                                                                            block136: {
                                                                                block129: {
                                                                                    block130: {
                                                                                        float f12;
                                                                                        block134: {
                                                                                            int n21;
                                                                                            block132: {
                                                                                                block133: {
                                                                                                    block131: {
                                                                                                        block123: {
                                                                                                            block124: {
                                                                                                                float f13;
                                                                                                                block128: {
                                                                                                                    int n22;
                                                                                                                    block126: {
                                                                                                                        block127: {
                                                                                                                            block125: {
                                                                                                                                block121: {
                                                                                                                                    block122: {
                                                                                                                                        long l19;
                                                                                                                                        block119: {
                                                                                                                                            block120: {
                                                                                                                                                AntiAim yf2;
                                                                                                                                                block118: {
                                                                                                                                                    block117: {
                                                                                                                                                        boolean bl2;
                                                                                                                                                        block116: {
                                                                                                                                                            long l20;
                                                                                                                                                            block114: {
                                                                                                                                                                block115: {
                                                                                                                                                                    block113: {
                                                                                                                                                                        block112: {
                                                                                                                                                                            long l21 = l14 = d ^ 0x7A905C1848DBL;
                                                                                                                                                                            l13 = l21 ^ 0x49DD02A70091L;
                                                                                                                                                                            long l22 = l21 ^ 0x2BAE181D6640L;
                                                                                                                                                                            n13 = (int)(l22 >>> 32);
                                                                                                                                                                            n12 = (int)(l22 << 32 >>> 48);
                                                                                                                                                                            n11 = (int)(l22 << 48 >>> 48);
                                                                                                                                                                            l17 = l21 ^ 0xC410751ECEAL;
                                                                                                                                                                            l12 = l21 ^ 0x6213B95D7A49L;
                                                                                                                                                                            l19 = l21 ^ 0x32E8B18B195AL;
                                                                                                                                                                            long l23 = l21 ^ 0x1C3C7408F921L;
                                                                                                                                                                            n19 = (int)(l23 >>> 48);
                                                                                                                                                                            n18 = (int)(l23 << 16 >>> 48);
                                                                                                                                                                            n17 = (int)(l23 << 32 >>> 32);
                                                                                                                                                                            long l24 = l21 ^ 0x408133A00A9AL;
                                                                                                                                                                            int n23 = (int)(l24 >>> 48);
                                                                                                                                                                            int n24 = (int)(l24 << 16 >>> 48);
                                                                                                                                                                            int n25 = (int)(l24 << 32 >>> 32);
                                                                                                                                                                            l16 = l21 ^ 0x4FF9ED8C7CFDL;
                                                                                                                                                                            l20 = l21 ^ 0x497BC8DB9B02L;
                                                                                                                                                                            l11 = l21 ^ 0x7D67EF19F46CL;
                                                                                                                                                                            l10 = l21 ^ 0x1D0A571CBCB8L;
                                                                                                                                                                            l15 = l21 ^ 0x3259668B6FC5L;
                                                                                                                                                                            l18 = l21 ^ 0x242C2E0577C9L;
                                                                                                                                                                            n15 = 0;
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    bl2 = Mc.H((short)((short)n23), (short)((short)n24), (int)n25).options.attackKey.isPressed();
                                                                                                                                                                                    if (n15 == 0) break block112;
                                                                                                                                                                                    if (bl2) break block113;
                                                                                                                                                                                }
                                                                                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                                }
                                                                                                                                                                                bl2 = Mc.H((short)((short)n23), (short)((short)n24), (int)n25).options.useKey.isPressed();
                                                                                                                                                                            }
                                                                                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                        try {
                                                                                                                                                                            if (n15 == 0) break block114;
                                                                                                                                                                            if (!bl2) break block115;
                                                                                                                                                                        }
                                                                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    return;
                                                                                                                                                                }
                                                                                                                                                                bl2 = Mc.f(l12).isOnGround();
                                                                                                                                                            }
                                                                                                                                                            try {
                                                                                                                                                                try {
                                                                                                                                                                    try {
                                                                                                                                                                        if (n15 == 0) break block116;
                                                                                                                                                                        if (!bl2) break block117;
                                                                                                                                                                    }
                                                                                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                                    }
                                                                                                                                                                    yf2 = this;
                                                                                                                                                                    if (n15 == 0) break block118;
                                                                                                                                                                }
                                                                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                                }
                                                                                                                                                                bl2 = yf2.m(l20);
                                                                                                                                                            }
                                                                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                                                                throw new NumberFormatException();
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        if (bl2) {
                                                                                                                                                            return;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    yf2 = this;
                                                                                                                                                }
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            p13 = yf2.G(l11);
                                                                                                                                                            p12 = p.RANDOM;
                                                                                                                                                            if (n15 == 0) break block119;
                                                                                                                                                            if (p13 != p12) break block120;
                                                                                                                                                        }
                                                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                                                            throw new NumberFormatException();
                                                                                                                                                        }
                                                                                                                                                        if (Mc.f((long)l12).age % this.H(l18) == 0) {
                                                                                                                                                        }
                                                                                                                                                        break block120;
                                                                                                                                                    }
                                                                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                                                                        throw new NumberFormatException();
                                                                                                                                                    }
                                                                                                                                                    i = ReflectionUtil69.h(l19, RangesKt.rangeTo(90.0f, -90.0f), false, WatermarkWidget, null);
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            p13 = this.p(l15);
                                                                                                                                            p12 = p.RANDOM;
                                                                                                                                        }
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    if (n15 == 0) break block121;
                                                                                                                                                    if (p13 != p12) break block122;
                                                                                                                                                }
                                                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                                                    throw new NumberFormatException();
                                                                                                                                                }
                                                                                                                                                if (Mc.f((long)l12).age % this.i(l17) == 0) {
                                                                                                                                                }
                                                                                                                                                break block122;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                            k = ReflectionUtil69.h(l19, RangesKt.rangeTo(0.0f, 360.0f), false, WatermarkWidget, null);
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    p13 = this.p(l15);
                                                                                                                                    p12 = p.SPIN;
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                if (n15 == 0) break block123;
                                                                                                                                                if (p13 != p12) break block124;
                                                                                                                                            }
                                                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                                                throw new NumberFormatException();
                                                                                                                                            }
                                                                                                                                            n22 = Mc.f((long)l12).age % this.i(l17);
                                                                                                                                            if (n15 == 0) break block125;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                        if (n22 != 0) break block124;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                    float f14 = (k += this.U(n13, (short)n12, (short)n11)) - 360.0f;
                                                                                                                                    n22 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
                                                                                                                                }
                                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (n15 == 0) break block126;
                                                                                                                                    if (n22 <= 0) break block127;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                                k = 0.0f;
                                                                                                                            }
                                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                                throw new NumberFormatException();
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            f13 = k;
                                                                                                                            if (n15 == 0) break block128;
                                                                                                                            float f15 = f13 - 0.0f;
                                                                                                                            n22 = f15 == 0.0f ? 0 : (f15 < 0.0f ? -1 : 1);
                                                                                                                        }
                                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                    }
                                                                                                                    if (n22 >= 0) break block124;
                                                                                                                    f13 = 360.0f;
                                                                                                                }
                                                                                                                k = f13;
                                                                                                            }
                                                                                                            p13 = this.G(l11);
                                                                                                            p12 = p.SPIN;
                                                                                                        }
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (n15 == 0) break block129;
                                                                                                                        if (p13 != p12) break block130;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    n21 = Mc.f((long)l12).age % this.H(l18);
                                                                                                                    if (n15 == 0) break block131;
                                                                                                                }
                                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                                if (n21 != 0) break block130;
                                                                                                            }
                                                                                                            catch (NumberFormatException numberFormatException) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            float f16 = (i += this.c((char)n19, (char)n18, n17)) - 90.0f;
                                                                                                            n21 = f16 == 0.0f ? 0 : (f16 > 0.0f ? 1 : -1);
                                                                                                        }
                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (n15 == 0) break block132;
                                                                                                            if (n21 <= 0) break block133;
                                                                                                        }
                                                                                                        catch (NumberFormatException numberFormatException) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        i = -90.0f;
                                                                                                    }
                                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    f12 = i;
                                                                                                    if (n15 == 0) break block134;
                                                                                                    float f17 = f12 - -90.0f;
                                                                                                    n21 = f17 == 0.0f ? 0 : (f17 < 0.0f ? -1 : 1);
                                                                                                }
                                                                                                catch (NumberFormatException numberFormatException) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            if (n21 >= 0) break block130;
                                                                                            f12 = 90.0f;
                                                                                        }
                                                                                        i = f12;
                                                                                    }
                                                                                    p13 = this.G(l11);
                                                                                    p12 = p.SIN;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (n15 == 0) break block135;
                                                                                        if (p13 != p12) break block136;
                                                                                    }
                                                                                    catch (NumberFormatException numberFormatException) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    i = (float)((double)Mc.f(l12).getPitch() + (double)this.c((char)n19, (char)n18, n17) * Math.sin(g += (float)this.H(l18) / 10.0f));
                                                                                    i = RangesKt.coerceIn(i, -90.0f, 90.0f);
                                                                                }
                                                                                catch (NumberFormatException numberFormatException) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            p13 = this.p(l15);
                                                                            p12 = p.SIN;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (n15 == 0) break block137;
                                                                                if (p13 != p12) break block138;
                                                                            }
                                                                            catch (NumberFormatException numberFormatException) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            k = (float)((double)Mc.f(l12).getYaw() + (double)this.U(n13, (short)n12, (short)n11) * Math.sin(o += (float)this.i(l17) / 10.0f) + (double)this.P(l16));
                                                                        }
                                                                        catch (NumberFormatException numberFormatException) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    p13 = this.G(l11);
                                                                    p12 = p.FIX;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (n15 == 0) break block139;
                                                                        if (p13 != p12) break block140;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    i = this.c((char)n19, (char)n18, n17);
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            p13 = this.p(l15);
                                                            p12 = p.FIX;
                                                        }
                                                        try {
                                                            try {
                                                                if (n15 == 0) break block141;
                                                                if (p13 != p12) break block142;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                            k = this.U(n13, (short)n12, (short)n11);
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    p13 = this.G(l11);
                                                    p12 = p.STATIC;
                                                }
                                                try {
                                                    try {
                                                        if (n15 == 0) break block143;
                                                        if (p13 != p12) break block144;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    i = Mc.f(l12).getPitch() + this.c((char)n19, (char)n18, n17);
                                                    i = RangesKt.coerceIn(i, -90.0f, 90.0f);
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            p13 = this.p(l15);
                                            p12 = p.STATIC;
                                        }
                                        try {
                                            if (p13 == p12) {
                                                long cfr_ignored_4 = 0x5119B6EEA52A3E7CL ^ l14;
                                                k = Mc.f(l12).getYaw() % (float)360 + this.U(n13, (short)n12, (short)n11);
                                            }
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        n20 = Mc.f((long)l12).age % (this.i(l17) * WatermarkWidget);
                                        n14 = Mc.f((long)l12).age % (this.H(l18) * WatermarkWidget);
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        p11 = this.G(l11);
                                                        p10 = p.JITTER;
                                                        if (n15 == 0) break block145;
                                                        if (p11 != p10) break block146;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    n16 = n20;
                                                    if (n15 == 0) break block147;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                if (n16 != 0) break block148;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            i = this.c((char)n19, (char)n18, n17) / WatermarkWidget.0f;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    n16 = n20;
                                }
                                try {
                                    if (n16 == this.H(l18)) {
                                        i = this.c((char)n19, (char)n18, n17) / -WatermarkWidget.0f;
                                    }
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            p11 = this.p(l15);
                            p10 = p.JITTER;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (n15 == 0) break block149;
                                        if (p11 != p10) break block150;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n10 = n14;
                                    if (n15 == 0) break block151;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                if (n10 != 0) break block152;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            k = this.U(n13, (short)n12, (short)n11) / WatermarkWidget.0f + this.P(l16) + Mc.f(l12).getYaw();
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    n10 = n14;
                }
                try {
                    if (n10 == this.i(l17)) {
                        k = this.U(n13, (short)n12, (short)n11) / -WatermarkWidget.0f + this.P(l16) + Mc.f(l12).getYaw();
                    }
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            p11 = this.p(l15);
            p10 = p.OFF;
        }
        try {
            f11 = p11 != p10 ? k : Mc.f(l12).getYaw();
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        float f18 = f11;
        try {
            f10 = this.G(l11) != p.OFF ? i : Mc.f(l12).getPitch();
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        float f19 = f10;
        long cfr_ignored_5 = 0x2520312EA8118630L ^ l14;
        InputManager.Z.j(l13, new Rotation(f18, f19, l10, false, null, 12, null), 0);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AntiAim.d = KeyCombiner.a(4369804726046923126L, 3212839184083307035L, MethodHandles.lookup().lookupClass()).a(278405090207868L);
                        EnumHolder135 = var20 = AntiAim.d ^ 47867846448960L;
                        var22Fixall = EnumHolder135 ^ 46498886502846L;
                        Proxy = EnumHolder135 ^ 48153992498324L;
                        var24_2 = (int)(Proxy >>> 48);
                        var25_3 = (int)(Proxy << 16 >>> 32);
                        var26_4 = (int)(Proxy << 48 >>> 48);
                        var27_5 = EnumHolder135 ^ 69270328869003L;
                        var29_6 = EnumHolder135 ^ 98068362394479L;
                        var31_7 = EnumHolder135 ^ 14511498020728L;
                        AntiAim.l = new HashMap<K, V>(13);
                        var11_8 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        ShaderManager = SecretKeyFactory.getInstance("DES");
                        Internal36 = new byte[8];
                        ReflectionUtil156 = Internal36;
                        Internal36[0] = (byte)(var20 >>> 56);
                        for (var12_9 = 1; var12_9 < 8; ++var12_9) {
                            ReflectionUtil156 = ReflectionUtil156;
                            ReflectionUtil156[var12_9] = (byte)(var20 << var12_9 * 8 >>> 56);
                        }
                        var11_8.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                        var18_10 = new String[25];
                        var16_11 = 0;
                        var15_12 = "i\u00be4\u0084\u00e9\u008eH9\u0086\u00f8\u0080\u0081\u00b0\f\u0087s\u000f\f{\u00064\u00cb\u00ac\u00cc\u0010\u008d\u0085Mv}c\u00a2,\u00f9(\u0010\u00c7m\u009d\u00acG\u0018\u00a0\u00c7\u00a5Lc\u00058\u00c6\u00be\u00a7\u00df%\u00ff\u00b7W\u00c3\u0000(\u009e\u0000M\u00a6\u00e9\u0086(_j\u00fb\u0014-\u00dc\u00fd\u0099\u00b9\u001a\u00e8:\u00dc\u0081\u0090\u00acSa\u00bf\u00d1qD;\u00dax\u0083\u0098v\u00f9\u00aaJ\u009f\u00b3\u0010\f^8\u00e21'\u0018G\u00ce\u00eb\u008d*.\u00f7\u0090\u00de\u00ae\u00eaC\u00956a\u00f2e\u00da\u00f8\u00ce\u00db\u0090\u00f2A\u00181Q]\u00bfV\u00bb\u0094\u0099o;:\u00ff\u00ac\f\u00af\u0014\u009b\u00d7\u00af\u009e\u001e\u00e4-(\u0018\u001a\u00ec\u00da\u0012\u00dcj\u0085\"_#\u0003\u00df\u00fd/|;#\u007f|\u00ee\u00a1:\u00e9\u00dd\u0018\u0007\u001f\u00c9\u00a7\u00efTU\u0006,z\u00f7C\n\u00e2\u001d\u0080\u00e6\u00af(\u00dc\u009f8\u00c2\u008e F\u00ce\u008fE\u00ed6\u00b4\u009b\u00e3g\u00e9\u00da6\u0098\u00de]\u00cfL\u00ff\u0012(\u00eb\u00c9\u00d6\u00f36\u009d\u00bb\u0089\u00a2\u0098\u0089\u001882$p\u0013\u001bUH=\u001b\u001c\u0019\u00a6\u001a\u00b8\u00a3\u009cat(\u00c2\u00a4\u00df( YWCl\u00b8S\u00cc\u00b9\u00e8Q\u00f9TG\u00a5\u0014^wn\u0006\u0082\u00e2\u00f2p\u00e9\u00dd\u001c<B,\u0090\u000f\u007f *T1\u00fb\u0001\u00b4\u00b4\u00e6f\u00bfn\u0011\u00cb\u00a4\u00bcFf\u00c8jz\f\u001dk\u00d6\u00ad\u00a7\u00ff\u00f0\u00fdw\u00b4\u0098 \u00e1\u00c0\u00c12^\AutoLeave\u0007\u00de\u00f0\u00cd{\u00f8\u00a3T\u00c0\u00ce4\u00c1\u00b4Q\u00d1\u00d1?\u009a\u00ecO\u00c7\u0084N\u00fc\u00dc\u0018\u00c2\u00ca*\u00e4\u00cb\u00e9\u00a7\u00e9\u00ced_}\u0011t\u009f\u0005\u0082%=\u00db\u0094\u00b0\u00a4N \u00cf\u00d3\u00f9n\u008e#\u0093\u00bc>\u00ac\u00ac2\u0005X&\u00de\u0096\u008f\u00ee\u0011\u0090E\u001f\u0019D\u00fb\u008a\u00e8S\u0012\u00a7\u00f2\u0010\u0083\u00db+hs>\u001aa*!\u0007\u00efU\u0087\u00b9D \u00cf\u00eeV\u00c4\u0086\u008a&\u0098\u008elIz\u001e\u00b0\u00e32\u00ad\u00c4\u0000\u0005O\"\u0097~\u00b0\u0084\u00c2\u00b9<\u00a4\u00c0X(6 \u0090|\u009f7!\u00d8\u00ae+\u00de\u0007%\u001b\u00df\u00dfn\u0018\u0086\u00fdph\u00ff\u0093\u00f6l\u008cfqa\u00b1.\u0081\u00be1\u0014\u00e6\u00f0u6 O\u00fb\u00f5h\u0005\u0017\u00d0\u0097\u00cb\u00c0T\u00b97\u001a\u00ad\u00ce\u008d\u008c\u00a86\u00bf\u00af9\u00c8\u00ba\u0014i\u0095\u008c\u00ae\u00e9s0 \u00da\u00a9\u009a\u000e\u0093\u008a\u0087\u00e7\u00ced\u00f8\u00fcEh9~\u00b60\u00c3\u00e1m\u00d4\u00a9\u008c\u00ed%8\u00aaN\t\u007f\u0005s\u00ef\u0001=\u00b7o\u00bc\u00b2\u000bx\u00f2<p\u001c\u00a8 TZp\u0001\u00f8\u009d\u000e\u0016\u00ec\u00c71\u00cb\u008c\u001c0}f\u007f\u00ec\u00f8#\u00d1\u009c\n\u00fd\u00a2\u00b6 i\u00df\u00de\u00c1(\u00e9~\u00c4\u0000#kO)&\u00a0t\u00f6\u0090\n\u00ff\u00e2\u0083\u0088\u00aaj\u00e7s\u0089X\u00f3\u0018\u0093wre\u00aa\u00ff#R\u0003|\u00fc\u00d7\u000f]8DG\u00f4\u000e\u00d7\u00bc1h\u00c9\u00fd\u00e3\u0088\u000f\u00b2_\u00ef\u00ac\u007f\u00e8\u0012\u00d3\u0091N\u00fcQ\u00fa\u008eN\u0017\u00d5\u0082\u008c!\u00a4z\u0005P\u0096*C\u00a5\u00f4\u00fc\u00e6\u00ff\u00fd\u00d0u\u00b8\f\u0092W\u000b\u00d5EL";
                        var17_13 = "i\u00be4\u0084\u00e9\u008eH9\u0086\u00f8\u0080\u0081\u00b0\f\u0087s\u000f\f{\u00064\u00cb\u00ac\u00cc\u0010\u008d\u0085Mv}c\u00a2,\u00f9(\u0010\u00c7m\u009d\u00acG\u0018\u00a0\u00c7\u00a5Lc\u00058\u00c6\u00be\u00a7\u00df%\u00ff\u00b7W\u00c3\u0000(\u009e\u0000M\u00a6\u00e9\u0086(_j\u00fb\u0014-\u00dc\u00fd\u0099\u00b9\u001a\u00e8:\u00dc\u0081\u0090\u00acSa\u00bf\u00d1qD;\u00dax\u0083\u0098v\u00f9\u00aaJ\u009f\u00b3\u0010\f^8\u00e21'\u0018G\u00ce\u00eb\u008d*.\u00f7\u0090\u00de\u00ae\u00eaC\u00956a\u00f2e\u00da\u00f8\u00ce\u00db\u0090\u00f2A\u00181Q]\u00bfV\u00bb\u0094\u0099o;:\u00ff\u00ac\f\u00af\u0014\u009b\u00d7\u00af\u009e\u001e\u00e4-(\u0018\u001a\u00ec\u00da\u0012\u00dcj\u0085\"_#\u0003\u00df\u00fd/|;#\u007f|\u00ee\u00a1:\u00e9\u00dd\u0018\u0007\u001f\u00c9\u00a7\u00efTU\u0006,z\u00f7C\n\u00e2\u001d\u0080\u00e6\u00af(\u00dc\u009f8\u00c2\u008e F\u00ce\u008fE\u00ed6\u00b4\u009b\u00e3g\u00e9\u00da6\u0098\u00de]\u00cfL\u00ff\u0012(\u00eb\u00c9\u00d6\u00f36\u009d\u00bb\u0089\u00a2\u0098\u0089\u001882$p\u0013\u001bUH=\u001b\u001c\u0019\u00a6\u001a\u00b8\u00a3\u009cat(\u00c2\u00a4\u00df( YWCl\u00b8S\u00cc\u00b9\u00e8Q\u00f9TG\u00a5\u0014^wn\u0006\u0082\u00e2\u00f2p\u00e9\u00dd\u001c<B,\u0090\u000f\u007f *T1\u00fb\u0001\u00b4\u00b4\u00e6f\u00bfn\u0011\u00cb\u00a4\u00bcFf\u00c8jz\f\u001dk\u00d6\u00ad\u00a7\u00ff\u00f0\u00fdw\u00b4\u0098 \u00e1\u00c0\u00c12^\AutoLeave\u0007\u00de\u00f0\u00cd{\u00f8\u00a3T\u00c0\u00ce4\u00c1\u00b4Q\u00d1\u00d1?\u009a\u00ecO\u00c7\u0084N\u00fc\u00dc\u0018\u00c2\u00ca*\u00e4\u00cb\u00e9\u00a7\u00e9\u00ced_}\u0011t\u009f\u0005\u0082%=\u00db\u0094\u00b0\u00a4N \u00cf\u00d3\u00f9n\u008e#\u0093\u00bc>\u00ac\u00ac2\u0005X&\u00de\u0096\u008f\u00ee\u0011\u0090E\u001f\u0019D\u00fb\u008a\u00e8S\u0012\u00a7\u00f2\u0010\u0083\u00db+hs>\u001aa*!\u0007\u00efU\u0087\u00b9D \u00cf\u00eeV\u00c4\u0086\u008a&\u0098\u008elIz\u001e\u00b0\u00e32\u00ad\u00c4\u0000\u0005O\"\u0097~\u00b0\u0084\u00c2\u00b9<\u00a4\u00c0X(6 \u0090|\u009f7!\u00d8\u00ae+\u00de\u0007%\u001b\u00df\u00dfn\u0018\u0086\u00fdph\u00ff\u0093\u00f6l\u008cfqa\u00b1.\u0081\u00be1\u0014\u00e6\u00f0u6 O\u00fb\u00f5h\u0005\u0017\u00d0\u0097\u00cb\u00c0T\u00b97\u001a\u00ad\u00ce\u008d\u008c\u00a86\u00bf\u00af9\u00c8\u00ba\u0014i\u0095\u008c\u00ae\u00e9s0 \u00da\u00a9\u009a\u000e\u0093\u008a\u0087\u00e7\u00ced\u00f8\u00fcEh9~\u00b60\u00c3\u00e1m\u00d4\u00a9\u008c\u00ed%8\u00aaN\t\u007f\u0005s\u00ef\u0001=\u00b7o\u00bc\u00b2\u000bx\u00f2<p\u001c\u00a8 TZp\u0001\u00f8\u009d\u000e\u0016\u00ec\u00c71\u00cb\u008c\u001c0}f\u007f\u00ec\u00f8#\u00d1\u009c\n\u00fd\u00a2\u00b6 i\u00df\u00de\u00c1(\u00e9~\u00c4\u0000#kO)&\u00a0t\u00f6\u0090\n\u00ff\u00e2\u0083\u0088\u00aaj\u00e7s\u0089X\u00f3\u0018\u0093wre\u00aa\u00ff#R\u0003|\u00fc\u00d7\u000f]8DG\u00f4\u000e\u00d7\u00bc1h\u00c9\u00fd\u00e3\u0088\u000f\u00b2_\u00ef\u00ac\u007f\u00e8\u0012\u00d3\u0091N\u00fcQ\u00fa\u008eN\u0017\u00d5\u0082\u008c!\u00a4z\u0005P\u0096*C\u00a5\u00f4\u00fc\u00e6\u00ff\u00fd\u00d0u\u00b8\f\u0092W\u000b\u00d5EL".length();
                        var14_14 = 24;
                        var13_15 = -1;
lbl30:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder136 = ++var13_15;
                            EnumHolder137 = var15_12.substring(EnumHolder136, EnumHolder136 + var14_14);
                            ReflectionUtil157 = -1;
                            break block18;
                            break;
                        }
lbl35:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = AntiAim.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            var15_12 = "$IV&\u00dd\u00fdy0\u00a0\u00e3C\u00d5\u00bcgp\u0081 \u0086\u00dd\u00c8Uj\u00ac\u00e5\u00d6\u00d3\u008b\u00e4$D\u001d\u00b9\u0083Pk-@\"\u00b2\u001c}\u00f5\u00d7\u0090\u00fa\u00aa\u0014D\u00c3";
                            var17_13 = "$IV&\u00dd\u00fdy0\u00a0\u00e3C\u00d5\u00bcgp\u0081 \u0086\u00dd\u00c8Uj\u00ac\u00e5\u00d6\u00d3\u008b\u00e4$D\u001d\u00b9\u0083Pk-@\"\u00b2\u001c}\u00f5\u00d7\u0090\u00fa\u00aa\u0014D\u00c3".length();
                            var14_14 = 16;
                            var13_15 = -1;
lbl44:
                            // WatermarkWidget sources

                            while (true) {
                                RenderUtil08 = ++var13_15;
                                EnumHolder137 = var15_12.substring(RenderUtil08, RenderUtil08 + var14_14);
                                ReflectionUtil157 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl49:
                        // 1 sources

                        while (true) {
                            var18_10[var16_11++] = AntiAim.b(var19_16).intern();
                            if ((var13_15 += var14_14) < var17_13) {
                                var14_14 = var15_12.charAt(var13_15);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_16 = var11_8.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                    switch (ReflectionUtil157) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl61:
                        // 1 sources

                        ** continue;
                    }
                }
                AntiAim.e = var18_10;
                AntiAim.f = new String[25];
                AntiAim.r = new HashMap<K, V>(13);
                var0_17 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var1_18 = 1; var1_18 < 8; ++var1_18) {
                    v11 = v11;
                    v11[var1_18] = (byte)(var20 << var1_18 * 8 >>> 56);
                }
                var0_17.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var6_19 = new long[12];
                var3_20 = 0;
                var4_21 = "\u0090\u00c2\u00d4\u008b!\u001eR\u001bo\u009b\u0094O\u00a0_\u00c06\u00e5\u00c4t\"\r\u00ae\u00ee2\u0003\u008cz\u00aa\u00b6N\u00e22\u00bc~\u00e7}\u00c9\u001d\u00c2\u00c7\u0015\u009c\u00a5\"\u00cd\u00a06\u00a9\u00e9\u00a5,\u0083\u00efW\u000e\u0000\u0011X\u00b2\u00c2O\u00ec\u00c3\u0012\u00cc\u00dc\u00d7\u0007Q\u00d4\u0088\u0094,\u0083\u0091)b0\u00e8e";
                var5_22 = "\u0090\u00c2\u00d4\u008b!\u001eR\u001bo\u009b\u0094O\u00a0_\u00c06\u00e5\u00c4t\"\r\u00ae\u00ee2\u0003\u008cz\u00aa\u00b6N\u00e22\u00bc~\u00e7}\u00c9\u001d\u00c2\u00c7\u0015\u009c\u00a5\"\u00cd\u00a06\u00a9\u00e9\u00a5,\u0083\u00efW\u000e\u0000\u0011X\u00b2\u00c2O\u00ec\u00c3\u0012\u00cc\u00dc\u00d7\u0007Q\u00d4\u0088\u0094,\u0083\u0091)b0\u00e8e".length();
                var2_23 = 0;
                while (true) {
                    var7_24 = var4_21.substring(var2_23, var2_23 += 8).getBytes("ISO-8859-1");
                    v12 = var6_19;
                    v13 = var3_20++;
                    v14 = ((long)var7_24[0] & 255L) << 56 | ((long)var7_24[1] & 255L) << 48 | ((long)var7_24[WatermarkWidget] & 255L) << 40 | ((long)var7_24[3] & 255L) << 32 | ((long)var7_24[4] & 255L) << 24 | ((long)var7_24[5] & 255L) << 16 | ((long)var7_24[6] & 255L) << 8 | (long)var7_24[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl88:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_23 < var5_22) ** continue;
                    var4_21 = "3\u001c\u00d3d\u00b0p\u0090\u00ed$\u00fd\u0004-'\u0080\u00ae\u00c2";
                    var5_22 = "3\u001c\u00d3d\u00b0p\u0090\u00ed$\u00fd\u0004-'\u0080\u00ae\u00c2".length();
                    var2_23 = 0;
                    while (true) {
                        var7_24 = var4_21.substring(var2_23, var2_23 += 8).getBytes("ISO-8859-1");
                        v12 = var6_19;
                        v13 = var3_20++;
                        v14 = ((long)var7_24[0] & 255L) << 56 | ((long)var7_24[1] & 255L) << 48 | ((long)var7_24[WatermarkWidget] & 255L) << 40 | ((long)var7_24[3] & 255L) << 32 | ((long)var7_24[4] & 255L) << 24 | ((long)var7_24[5] & 255L) << 16 | ((long)var7_24[6] & 255L) << 8 | (long)var7_24[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl101:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var2_23 < var5_22) ** continue;
                    break block21;
                    break;
                }
            }
            var8_25 = v14;
            var10_26 = var0_17.doFinal(new byte[]{(byte)(var8_25 >>> 56), (byte)(var8_25 >>> 48), (byte)(var8_25 >>> 40), (byte)(var8_25 >>> 32), (byte)(var8_25 >>> 24), (byte)(var8_25 >>> 16), (byte)(var8_25 >>> 8), (byte)var8_25});
            v16 = ((long)var10_26[0] & 255L) << 56 | ((long)var10_26[1] & 255L) << 48 | ((long)var10_26[WatermarkWidget] & 255L) << 40 | ((long)var10_26[3] & 255L) << 32 | ((long)var10_26[4] & 255L) << 24 | ((long)var10_26[5] & 255L) << 16 | ((long)var10_26[6] & 255L) << 8 | (long)var10_26[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl114:
                // 1 sources

                ** continue;
            }
        }
        AntiAim.m = var6_19;
        AntiAim.n = new Integer[12];
        1631908548062510486L ^ var20;
        var33_27 = new KProperty[8];
        8823181163939294347L ^ var20;
        1196778266889798159L ^ var20;
        var33_27[0] = Reflection.property1(new PropertyReference1Impl(AntiAim.class, "yawMode", "getYawMode()Lsu/catlean/EnumHolder96;", 0));
        4313960860216575400L ^ var20;
        2166266995570898837L ^ var20;
        var33_27[1] = Reflection.property1(new PropertyReference1Impl(AntiAim.class, "pitchMode", "getPitchMode()Lsu/catlean/EnumHolder96;", 0));
        8638410830619679460L ^ var20;
        7077571840218536560L ^ var20;
        var33_27[WatermarkWidget] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiAim.class, "yawDelay", "getYawDelay()I", 0));
        4119991797074792141L ^ var20;
        3716508252758711405L ^ var20;
        var33_27[3] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiAim.class, "pitchDelay", "getPitchDelay()I", 0));
        4750361482439760013L ^ var20;
        1170749667536100869L ^ var20;
        var33_27[4] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiAim.class, "yawDelta", "getYawDelta()F", 0));
        6767816900680682074L ^ var20;
        6763401250982335667L ^ var20;
        var33_27[5] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiAim.class, "pitchDelta", "getPitchDelta()F", 0));
        5592543412688717798L ^ var20;
        715371838885366510L ^ var20;
        7541894449643741417L ^ var20;
        var33_27[6] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(AntiAim.class, "yawOffset", "getYawOffset()F", 0));
        5414186334308540234L ^ var20;
        8471497386753232883L ^ var20;
        6758585889729081141L ^ var20;
        var33_27[7] = Reflection.property1(new PropertyReference1Impl(AntiAim.class, "offGroundOnly", "getOffGroundOnly()Z", 0));
        AntiAim.I = var33_27;
        AntiAim.c = new AntiAim((char)var24_2, var25_3, (char)var26_4);
        7989423039661877918L ^ var20;
        7657210522865385611L ^ var20;
        AntiAim.V = SettingFactory.M((ModuleApi)AntiAim.c, "yaw", p.OFF, null, null, 12, null, var27_5);
        3498371112641108154L ^ var20;
        2675243971989608875L ^ var20;
        AntiAim.L = SettingFactory.M((ModuleApi)AntiAim.c, "pitch", p.OFF, null, null, 12, null, var27_5);
        587997415248185791L ^ var20;
        9028503573990170041L ^ var20;
        1149338246417282375L ^ var20;
        AntiAim.J = SettingFactory.o(AntiAim.c, "pitch-delay", 1, new IntRange(1, 180), var22Fixall, null, null, 24, null);
        8007783550508653201L ^ var20;
        8501073865501794107L ^ var20;
        2952946301156692611L ^ var20;
        AntiAim.b = SettingFactory.o(AntiAim.c, "yaw-delay", 1, new IntRange(1, 180), var22Fixall, null, null, 24, null);
        3593409661454501270L ^ var20;
        2952946301156692611L ^ var20;
        AntiAim.U = SettingFactory.g(AntiAim.c, "yaw-delta", 60.0f, RangesKt.rangeTo(-360.0f, 360.0f), null, null, 24, var29_6, null);
        235356845197950583L ^ var20;
        2952946301156692611L ^ var20;
        AntiAim.x = SettingFactory.g(AntiAim.c, "pitch-delta", 10.0f, RangesKt.rangeTo(-90.0f, 90.0f), null, null, 24, var29_6, null);
        8213841419284873586L ^ var20;
        2952946301156692611L ^ var20;
        AntiAim.u = SettingFactory.g(AntiAim.c, "yaw-offset", 0.0f, RangesKt.rangeTo(-180.0f, 180.0f), null, null, 24, var29_6, null);
        6560121571497157279L ^ var20;
        2675243971989608875L ^ var20;
        AntiAim.q = SettingFactory.R(AntiAim.c, "off-ground-only", true, null, null, 12, var31_7, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x79C5;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])l.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    l.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AntiAim", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = e[n11].getBytes("ISO-8859-1");
            AntiAim.f[n11] = AntiAim.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AntiAim.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AntiAim" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1BE3;
        if (n[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = m[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])r.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    r.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AntiAim", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AntiAim.n[n11] = n12;
        }
        return n[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AntiAim.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AntiAim" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AntiAim.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AntiAim.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

