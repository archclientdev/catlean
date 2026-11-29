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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.entity.player.PlayerEntity;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PreSyncEvent;
import su.catlean.gofra.Flow;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ReflectionUtil165;
import su.catlean.AcGb7;
import su.catlean.EnumHolder153;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;
import su.catlean.LambdaFn41;

public final class ReverseStep
extends ModuleBase {
    @NotNull
    public static final ReverseStep X;
    static final KProperty[] l;
    @NotNull
    private static final LambdaFn41 Q;
    @NotNull
    private static final LambdaFn33 u;
    @NotNull
    private static final LambdaFn33 B;
    @NotNull
    private static final BooleanSetting f;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private ReverseStep(int n10, int n11, char c10) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x7D8255784372L;
        long cfr_ignored_0 = 0x5861CF17BDB0899L ^ l10;
        super(l11, "reverse-step", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder153 i(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x4C64F12A80F8L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder153)((Object)Q.k((short)n10, this, l[0], (short)n11, n12));
    }

    private final float L(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x45EE2AFBAED2L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)u.k((short)n10, this, l[1], (short)n11, n12)).floatValue();
    }

    private final float K(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x41D3C6252447L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)B.k((short)n10, this, l[WatermarkWidget], (short)n11, n12)).floatValue();
    }

    private final boolean h(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x3859B3FA4580L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)f.k((short)n10, this, l[3], (short)n11, n12);
    }

    @Flow
    public final void h(@NotNull PreSyncEvent e10) {
        boolean bl2;
        long l10;
        block63: {
            int n10;
            long l11;
            long l12;
            long l13;
            block62: {
                block61: {
                    int n11;
                    int n12;
                    int n13;
                    long l14;
                    block64: {
                        block55: {
                            boolean bl3;
                            block60: {
                                long l15;
                                block59: {
                                    block58: {
                                        block57: {
                                            block56: {
                                                block53: {
                                                    long l16 = l10 = b ^ 0x690001273A89L;
                                                    l13 = l16 ^ 0x1794DD3B48ACL;
                                                    long l17 = l16 ^ 0x63A99FEB8DD4L;
                                                    l12 = l16 ^ 0x7808AC22E3E5L;
                                                    l14 = l16 ^ 0x1E1E06EA6686L;
                                                    long l18 = l16 ^ 0x5A9A26DF9336L;
                                                    n13 = (int)(l18 >>> 48);
                                                    n12 = (int)(l18 << 16 >>> 48);
                                                    n11 = (int)(l18 << 32 >>> 32);
                                                    l15 = l16 ^ 0xE35EE9FD9CAL;
                                                    l11 = l16 ^ 0x1A23EA34EC13L;
                                                    Intrinsics.checkNotNullParameter(e10, "e");
                                                    bl2 = true;
                                                    try {
                                                        block54: {
                                                            try {
                                                                try {
                                                                    try {
                                                                        bl3 = this.h(l17);
                                                                        if (!bl2) break block53;
                                                                        if (!bl3) break block54;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    bl3 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).options.sneakKey.isPressed();
                                                                    if (!bl2) break block53;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (bl3) break block55;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        bl3 = Mc.f(l12).isTouchingWater();
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (!bl2) break block56;
                                                        if (bl3) break block55;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    bl3 = Mc.f(l12).isSubmergedInWater();
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    if (!bl2) break block57;
                                                    if (bl3) break block55;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                bl3 = Mc.f(l12).isInLava();
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                if (!bl2) break block58;
                                                if (bl3) break block55;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            bl3 = Mc.f(l12).isGliding();
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    try {
                                        try {
                                            if (!bl2) break block59;
                                            if (bl3) break block55;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        bl3 = Mc.f((long)l12).getAbilities().flying;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        if (!bl2) break block60;
                                        if (bl3) break block55;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    bl3 = AcGb7.s.M((PlayerEntity)Mc.f(l12), l15);
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            if (!bl3) break block64;
                        }
                        return;
                    }
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                if (this.i(l13) != EnumHolder153.Timer) break block61;
                                                n10 = Mc.H((short)((short)n13), (short)((short)n12), (int)n11).options.jumpKey.isPressed();
                                                if (!bl2) break block62;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            if (n10 != 0) break block61;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        n10 = Mc.f(l12).isOnGround();
                                        if (!bl2) break block62;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (n10 != 0) break block61;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                double d10 = Mc.f(l12).getVelocity().getY() - -0.1;
                                n10 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                                if (!bl2) break block62;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (n10 >= 0) break block61;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        ReflectionUtil165.E.a(this.L(l14));
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                n10 = Mc.f(l12).isOnGround();
            }
            try {
                try {
                    if (n10 == 0 || this.i(l13) != EnumHolder153.Motion) break block63;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                Mc.f(l12).setVelocity(Mc.f(l12).getVelocity().add(0.0, -((double)this.K(l11)), 0.0));
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        try {
            if (!bl2) {
                ReflectionInterop.a("A", (Object)new int[3], (long)-2250811755951086728L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    private static final boolean k() {
        boolean bl2;
        long l10 = b ^ 0x73DBF2ED3700L;
        long l11 = l10 ^ 0xD4F2EF14525L;
        try {
            bl2 = X.i(l11) == EnumHolder153.Timer;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    private static final boolean H() {
        boolean bl2;
        long l10 = b ^ 0x7A2CD6894B76L;
        long l11 = l10 ^ 0x4B80A953953L;
        try {
            bl2 = X.i(l11) == EnumHolder153.Motion;
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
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
                        ReverseStep.b = KeyCombiner.a(5334017494848968412L, 7081722181735012260L, MethodHandles.lookup().lookupClass()).a(63998672720907L);
                        EnumHolder135 = var20 = ReverseStep.b ^ 90576811196976L;
                        var22Fixall = EnumHolder135 ^ 87287128636933L;
                        var24_2 = EnumHolder135 ^ 45432414946785L;
                        var26_3 = EnumHolder135 ^ 137790733711862L;
                        Proxy = EnumHolder135 ^ 133302696499774L;
                        var28_4 = (int)(Proxy >>> 32);
                        var29_5 = (int)(Proxy << 32 >>> 48);
                        var30_6 = (int)(Proxy << 48 >>> 48);
                        ReverseStep.e = new HashMap<K, V>(13);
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
                        var18_9 = new String[13];
                        var16_10 = 0;
                        var15_11 = "\u00a9\u00e06:i\u001f\u00af(\u00161D\u00ef\u00b7\u00bc\u00e3\u00c2\u0010p\u00cf\u00ab\u00a4!\u0097\u00e1\u00c0/\u0004cS\u00e7\u00afU\u00ba\u0018K\u008cH\u00e1\u0090\u0091.0\u00c2\u0080\u00e7\u00f8\u00ca\u00dd\u00b9:\u001f\u001b\u00ca$\u00ce{Ud8\u00a65\u00e0KRC\u008do\u00f5\u00de\u00af\u00f4\u00be\u009c\u00bc(m\u00e9]\u00aa\u0088HiJ\u00b9\u009d\u00c6\u0004\u00eb\u008a\u00e6I1$R\u00cb\u00eaD\b\u008f\u0002U\u00f7\u0089\u0097\u00c7\u00a6:\u0017\u0004\u00e4O\u00e2\u00ed.\u00cf\u0018)\u00e5\u00ed\u00d1\u0001:\u00cc\u00c4P\u00feo\u00adN.\t\u0002\u00af\u0097?\u001f\u00ab \u00a7\u00cf\u0010\u00a2%\u00d0\u00c5\u00c6\u00f4\u0017(\u00f6\u0091>o\u0007\u00d9\n\u00e3\u0010\u00c2\u00d9\u001b\u0013QW\u00d4\u0087\n \u008a\u00ccMn\u00c0\u0088(\u000b,\u00b5\u008b\u00b9\u008b\u00a4\u00e6\u00e0\u0015d\u00ed\u00d9\u001c\u009c3\u001d\u00c6\u00ceL\u00fb\u008b+,v\u00ed\u0087\\\u00fb\u00c5\u00fa\u00f9W!\u00c8O\u00a7\u00da \u00aa \u00c5\u00d2\u00e0\u00a5\u00cai\u0017B\u001f~\u00e3\u00cf\u00df\u0084\u0080\u0086\u0017\u0092\"\u00c9\u00a0%\u00c4\u00eaS\u0011\u0001\u001b\u00df\u0080\u00ed! \u00ecs\u0093\u00c0~\u00e1\u00a8\u0096\u008c\t@\u0085\u00b9@\u00f5\t\u0011\u00e8\u00d2MT@_\u0098y/~i\u00b3\u007fgk\u0010\u0085\u00a6;\u0099\u0019%aE8\u001a:\u001d\u00d7\u00bf0\u0001";
                        var17_12 = "\u00a9\u00e06:i\u001f\u00af(\u00161D\u00ef\u00b7\u00bc\u00e3\u00c2\u0010p\u00cf\u00ab\u00a4!\u0097\u00e1\u00c0/\u0004cS\u00e7\u00afU\u00ba\u0018K\u008cH\u00e1\u0090\u0091.0\u00c2\u0080\u00e7\u00f8\u00ca\u00dd\u00b9:\u001f\u001b\u00ca$\u00ce{Ud8\u00a65\u00e0KRC\u008do\u00f5\u00de\u00af\u00f4\u00be\u009c\u00bc(m\u00e9]\u00aa\u0088HiJ\u00b9\u009d\u00c6\u0004\u00eb\u008a\u00e6I1$R\u00cb\u00eaD\b\u008f\u0002U\u00f7\u0089\u0097\u00c7\u00a6:\u0017\u0004\u00e4O\u00e2\u00ed.\u00cf\u0018)\u00e5\u00ed\u00d1\u0001:\u00cc\u00c4P\u00feo\u00adN.\t\u0002\u00af\u0097?\u001f\u00ab \u00a7\u00cf\u0010\u00a2%\u00d0\u00c5\u00c6\u00f4\u0017(\u00f6\u0091>o\u0007\u00d9\n\u00e3\u0010\u00c2\u00d9\u001b\u0013QW\u00d4\u0087\n \u008a\u00ccMn\u00c0\u0088(\u000b,\u00b5\u008b\u00b9\u008b\u00a4\u00e6\u00e0\u0015d\u00ed\u00d9\u001c\u009c3\u001d\u00c6\u00ceL\u00fb\u008b+,v\u00ed\u0087\\\u00fb\u00c5\u00fa\u00f9W!\u00c8O\u00a7\u00da \u00aa \u00c5\u00d2\u00e0\u00a5\u00cai\u0017B\u001f~\u00e3\u00cf\u00df\u0084\u0080\u0086\u0017\u0092\"\u00c9\u00a0%\u00c4\u00eaS\u0011\u0001\u001b\u00df\u0080\u00ed! \u00ecs\u0093\u00c0~\u00e1\u00a8\u0096\u008c\t@\u0085\u00b9@\u00f5\t\u0011\u00e8\u00d2MT@_\u0098y/~i\u00b3\u007fgk\u0010\u0085\u00a6;\u0099\u0019%aE8\u001a:\u001d\u00d7\u00bf0\u0001".length();
                        var14_13 = 16;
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
                            var18_9[var16_10++] = ReverseStep.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            var15_11 = "v9\u0015\u0081\u0093\u00bd;\u00c0\u009c\u0007-.\u00e3f[\u00b2\u001b\u00cc\u00ef\u00e3a\u00ab\u00c1\u0083:B\u00c2)\u00d8H~F\u0010=9z\u00fddO3\u009bx\rVS\u0089yQ\u00ae";
                            var17_12 = "v9\u0015\u0081\u0093\u00bd;\u00c0\u009c\u0007-.\u00e3f[\u00b2\u001b\u00cc\u00ef\u00e3a\u00ab\u00c1\u0083:B\u00c2)\u00d8H~F\u0010=9z\u00fddO3\u009bx\rVS\u0089yQ\u00ae".length();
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
                            var18_9[var16_10++] = ReverseStep.b(var19_15).intern();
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
                ReverseStep.c = var18_9;
                ReverseStep.d = new String[13];
                var1_16 = Cipher.getInstance("DES/CBC/NoPadding");
                ItemUtil10 = SecretKeyFactory.getInstance("DES");
                v10 = new byte[8];
                v11 = v10;
                v10[0] = (byte)(var20 >>> 56);
                for (var2_17 = 1; var2_17 < 8; ++var2_17) {
                    v11 = v11;
                    v11[var2_17] = (byte)(var20 << var2_17 * 8 >>> 56);
                }
                var1_16.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
                var0_18 = new long[4];
                var4_19 = 0;
                var5_20 = "\"\u0016\u0017c\u0096\u00d3\u00a35+)\u0090\u00c3\u00b0\u0096r/";
                var6_21 = "\"\u0016\u0017c\u0096\u00d3\u00a35+)\u0090\u00c3\u00b0\u0096r/".length();
                var3_22 = 0;
                while (true) {
                    var7_23 = var5_20.substring(var3_22, var3_22 += 8).getBytes("ISO-8859-1");
                    v12 = var0_18;
                    v13 = var4_19++;
                    v14 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                    v15 = -1;
                    break block20;
                    break;
                }
lbl86:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var3_22 < var6_21) ** continue;
                    var5_20 = "$\n\u00ea\u00b8\u00deU\u009f\u0000W\u009aI\u00a6c\u000f\u0013a";
                    var6_21 = "$\n\u00ea\u00b8\u00deU\u009f\u0000W\u009aI\u00a6c\u000f\u0013a".length();
                    var3_22 = 0;
                    while (true) {
                        var7_23 = var5_20.substring(var3_22, var3_22 += 8).getBytes("ISO-8859-1");
                        v12 = var0_18;
                        v13 = var4_19++;
                        v14 = ((long)var7_23[0] & 255L) << 56 | ((long)var7_23[1] & 255L) << 48 | ((long)var7_23[WatermarkWidget] & 255L) << 40 | ((long)var7_23[3] & 255L) << 32 | ((long)var7_23[4] & 255L) << 24 | ((long)var7_23[5] & 255L) << 16 | ((long)var7_23[6] & 255L) << 8 | (long)var7_23[7] & 255L;
                        v15 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl99:
                // 1 sources

                while (true) {
                    v12[v13] = v16;
                    if (var3_22 < var6_21) ** continue;
                    break block21;
                    break;
                }
            }
            var8_24 = v14;
            var10_25 = var1_16.doFinal(new byte[]{(byte)(var8_24 >>> 56), (byte)(var8_24 >>> 48), (byte)(var8_24 >>> 40), (byte)(var8_24 >>> 32), (byte)(var8_24 >>> 24), (byte)(var8_24 >>> 16), (byte)(var8_24 >>> 8), (byte)var8_24});
            v16 = ((long)var10_25[0] & 255L) << 56 | ((long)var10_25[1] & 255L) << 48 | ((long)var10_25[WatermarkWidget] & 255L) << 40 | ((long)var10_25[3] & 255L) << 32 | ((long)var10_25[4] & 255L) << 24 | ((long)var10_25[5] & 255L) << 16 | ((long)var10_25[6] & 255L) << 8 | (long)var10_25[7] & 255L;
            switch (v15) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl112:
                // 1 sources

                ** continue;
            }
        }
        var31_26 = new KProperty[4];
        6222444738201774229L ^ var20;
        8558490227495095027L ^ var20;
        var31_26[0] = Reflection.property1(new PropertyReference1Impl(ReverseStep.class, "mode", "getMode()Lsu/catlean/EnumHolder153;", 0));
        9112987029428323211L ^ var20;
        3151921276659437449L ^ var20;
        var31_26[1] = Reflection.property1(new PropertyReference1Impl(ReverseStep.class, "timer", "getTimer()F", 0));
        6012433746086743495L ^ var20;
        793506243289054299L ^ var20;
        var31_26[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(ReverseStep.class, "motion", "getMotion()F", 0));
        2057824561844026025L ^ var20;
        6849359679013650904L ^ var20;
        var31_26[3] = Reflection.property1(new PropertyReference1Impl(ReverseStep.class, "pauseIfShift", "getPauseIfShift()Z", 0));
        ReverseStep.l = var31_26;
        ReverseStep.X = new ReverseStep(var28_4, var29_5, (char)var30_6);
        6863839217199258722L ^ var20;
        ReverseStep.Q = SettingFactory.M((ModuleApi)ReverseStep.X, "mode", EnumHolder153.Motion, null, null, (int)var0_18[3], null, var22Fixall);
        9196732915725819985L ^ var20;
        ReverseStep.u = SettingFactory.g(ReverseStep.X, "timer", 3.0f, RangesKt.rangeTo(1.0f, 5.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, k(), ()Ljava/lang/Boolean;)(), (int)var0_18[0], var24_2, null);
        692987834340657555L ^ var20;
        ReverseStep.B = SettingFactory.g(ReverseStep.X, "motion", 1.0f, RangesKt.rangeTo(0.1f, WatermarkWidget.0f), null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, H(), ()Ljava/lang/Boolean;)(), (int)var0_18[WatermarkWidget], var24_2, null);
        6146142173470223855L ^ var20;
        ReverseStep.f = SettingFactory.R(ReverseStep.X, "pause-if-shift", false, null, null, (int)var0_18[1], var26_3, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x37B3;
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
                throw new RuntimeException("su/catlean/ReverseStep", exception);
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
            ReverseStep.d[n11] = ReverseStep.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReverseStep.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ReverseStep" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReverseStep.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

