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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.block.FluidBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.MoveEvent;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.SprintEvent;
import su.catlean.gofra.Flow;
import su.catlean.MovementEngine;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder139;
import su.catlean.LambdaFn33;
import su.catlean.LambdaFn41;

public final class WaterSpeed
extends ModuleBase {
    @NotNull
    public static final WaterSpeed K;
    static final KProperty[] O;
    @NotNull
    private static final LambdaFn41 W;
    @NotNull
    private static final LambdaFn33 N;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private WaterSpeed(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x136C4271D217L;
        long cfr_ignored_0 = 0x539DC05605847B1CL ^ l10;
        super(l11, "water-speed", CategoryRegistry.c(), null, 4, null);
    }

    private final EnumHolder139 S(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5A61DAB12557L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (EnumHolder139)((Object)W.k((short)n10, this, O[0], (short)n11, n12));
    }

    private final float K(char c10, short s10, int n10) {
        long l10 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x93C430ABEAEL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        return ((Number)N.k((short)n11, this, O[1], (short)n12, n13)).floatValue();
    }

    @Override
    public void a(long l10) {
        long l11 = l10;
        long l12 = l11 ^ 0xEF0A5DD38BAL;
        long l13 = l11 ^ 0x9EE13644169L;
        try {
            if (this.S(l13) == EnumHolder139.DolphinGrace) {
                Mc.f(l12).removeStatusEffect(StatusEffects.DOLPHINS_GRACE);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void R(PlayerUpdateEvent playerUpdateEvent) {
        block6: {
            boolean bl2;
            ClientPlayerEntity clientPlayerEntity;
            block7: {
                long l10;
                block8: {
                    long l11;
                    long l12 = l11 = b ^ 0x7E140AFDEC76L;
                    l10 = l12 ^ 0x119B4BC3422FL;
                    long l13 = l12 ^ 0x1685FD7A3BFCL;
                    CallSite callSite = ReflectionInterop.a("A", (long)4752188209768105976L, (long)l11);
                    try {
                        try {
                            try {
                                if (this.S(l13) != EnumHolder139.DolphinGrace) break block6;
                                clientPlayerEntity = Mc.f(l10);
                                if (callSite != null) break block7;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (!clientPlayerEntity.isSwimming()) break block8;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = Mc.f(l10).addStatusEffect(new StatusEffectInstance(StatusEffects.DOLPHINS_GRACE, WatermarkWidget, WatermarkWidget));
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                clientPlayerEntity = Mc.f(l10);
            }
            bl2 = clientPlayerEntity.removeStatusEffect(StatusEffects.DOLPHINS_GRACE);
        }
    }

    @Flow
    private final void u(MoveEvent moveEvent) {
        block4: {
            long l10;
            long l11 = l10 = b ^ 0x2DB8257D1F0FL;
            long l12 = l11 ^ 0x42376443B156L;
            long l13 = l11 ^ 0x16744B41537CL;
            int n10 = (int)(l13 >>> 48);
            int n11 = (int)(l13 << 16 >>> 48);
            int n12 = (int)(l13 << 32 >>> 32);
            long l14 = l11 ^ 0x3B30586BF327L;
            long l15 = l11 ^ 0x4529D2FAC885L;
            try {
                try {
                    if (this.S(l15) != EnumHolder139.Vanilla || !Mc.f(l12).isSwimming()) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                MovementEngine.v.m(l14, moveEvent, this.K((char)n10, (short)n11, n12));
                moveEvent.cancel();
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void d(SprintEvent var1Fixall) {
        block21: {
            block23: {
                block22: {
                    block20: {
                        EnumHolder135 = var2_2 = WaterSpeed.b ^ 94823854572103L;
                        Proxy = EnumHolder135 ^ 98584356776363L;
                        var4_3 = (int)(Proxy >>> 48);
                        var5_4 = (int)(Proxy << 16 >>> 32);
                        var6_5 = (int)(Proxy << 48 >>> 48);
                        var7_6 = EnumHolder135 ^ 63439470177310L;
                        ShaderManager = EnumHolder135 ^ 29825023139021L;
                        var9_7 = (int)(ShaderManager >>> 48);
                        var10_8 = (int)(ShaderManager << 16 >>> 48);
                        var11_9 = (int)(ShaderManager << 32 >>> 32);
                        var12_10 = EnumHolder135 ^ 89604115321539L;
                        var14_11 = EnumHolder135 ^ 68908751836621L;
                        var16_12 = EnumHolder135 ^ 259142591244L;
                        var18_13 = ReflectionInterop.a("A", (long)-5782056951717172791L, (long)var2_2);
                        try {
                            try {
                                Internal36 = Mc.H((short)var9_7, (short)var10_8, var11_9);
                                if (var18_13 != null) break block20;
                                if (Internal36.player == null) break block21;
                            }
                            catch (NumberFormatException ReflectionUtil156) {
                                throw new NumberFormatException();
                            }
                            Internal36 = Mc.H((short)var9_7, (short)var10_8, var11_9);
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            try {
                                if (Internal36.world == null) break block21;
                                EnumHolder137 = this;
                                if (var18_13 != null) break block22;
                            }
                            catch (NumberFormatException ReflectionUtil157) {
                                throw new NumberFormatException();
                            }
                            if (!EnumHolder137.Z(var12_10)) break block21;
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw new NumberFormatException();
                        }
                        EnumHolder137 = this;
                    }
                    catch (NumberFormatException ItemUtil10) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        try {
                            if (EnumHolder137.S(var14_11) != EnumHolder139.Legit) break block21;
                            v10 = Mc.f(var7_6).isTouchingWater();
                            if (var18_13 != null) break block23;
                        }
                        catch (NumberFormatException v11) {
                            throw new NumberFormatException();
                        }
                        if (!v10) {
                        }
                        ** GOTO lbl86
                    }
                    catch (NumberFormatException v12) {
                        throw new NumberFormatException();
                    }
                    v10 = Mc.i((char)var4_3, var5_4, (short)var6_5).getBlockState(BlockPos.ofFloored((Position)((Position)this.W(var16_12, (Entity)Mc.f(var7_6)).add(0.0, -0.5, 0.0)))).getBlock() instanceof FluidBlock;
                }
                catch (NumberFormatException v13) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (!v10) break block21;
lbl86:
                // WatermarkWidget sources

                var1Fixall.setSprinting(true);
            }
            catch (NumberFormatException v14) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        WaterSpeed.b = KeyCombiner.a(-2699021006187770349L, 796542766330809330L, MethodHandles.lookup().lookupClass()).a(80853259655635L);
                        EnumHolder135 = var20 = WaterSpeed.b ^ 40929799608682L;
                        var22Fixall = EnumHolder135 ^ 77774525190762L;
                        var24_2 = EnumHolder135 ^ 35791477516686L;
                        var26_3 = EnumHolder135 ^ 106147370782721L;
                        WaterSpeed.e = new HashMap<K, V>(13);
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
                        var18_6 = new String[7];
                        var16_7 = 0;
                        var15_8 = "\u000bX\u001b\u0097P\u001bfO>nF\u00dfH\u00c16\u0085\u0010\u00ae\u00ba\u00f2\u008b\u0095J\u00a9r\u00d67'\u00d32m-{ \u0001ZU\\\u00faZ\u009e\u00fe\u00eau\u00e1\u0018\u00a8\u00e0\u0089\u00105\u0005X!6yH\u00baylA?%\u0081\u0000&8\u00d0\u0095n\u00e0\u00c2\u00b3\u0013\u00ea<\u00b8\u00b2\u0011\u00d8\u007f\u0095o\u001c\u00a0\u00ac\u00c4\u008b\u00fa\u00eb\u0087\u00aeX9\u00ae\n\u00abU\u00ca\u0089\u0093\u0001\u00f7k\u00c0\u001c\u000b\u00f1\u009d\u0083\u001c9\u00b2\u00e5\u008b\u00cf\u00ffRf\u00da\u00c8_y\u0010\u00f8GZ\u00a1'\u00b3&\u00d7la\u008c3\u0010\u00fe~\u00be";
                        var17_9 = "\u000bX\u001b\u0097P\u001bfO>nF\u00dfH\u00c16\u0085\u0010\u00ae\u00ba\u00f2\u008b\u0095J\u00a9r\u00d67'\u00d32m-{ \u0001ZU\\\u00faZ\u009e\u00fe\u00eau\u00e1\u0018\u00a8\u00e0\u0089\u00105\u0005X!6yH\u00baylA?%\u0081\u0000&8\u00d0\u0095n\u00e0\u00c2\u00b3\u0013\u00ea<\u00b8\u00b2\u0011\u00d8\u007f\u0095o\u001c\u00a0\u00ac\u00c4\u008b\u00fa\u00eb\u0087\u00aeX9\u00ae\n\u00abU\u00ca\u0089\u0093\u0001\u00f7k\u00c0\u001c\u000b\u00f1\u009d\u0083\u001c9\u00b2\u00e5\u008b\u00cf\u00ffRf\u00da\u00c8_y\u0010\u00f8GZ\u00a1'\u00b3&\u00d7la\u008c3\u0010\u00fe~\u00be".length();
                        var14_10 = 16;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = WaterSpeed.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u0098\u00e8)\u00efR\u00b8\u00c2G5/\u008af\u00f4\u00c8D\u00e6\u0018\u00d2AV\u0007\u00d0\u00d8z&^\u00c9\u0099\u0018\u00a63C\u00cc\u0092\\{\u00ae\u0086\u0098\u0010\u00cb";
                            var17_9 = "\u0098\u00e8)\u00efR\u00b8\u00c2G5/\u008af\u00f4\u00c8D\u00e6\u0018\u00d2AV\u0007\u00d0\u00d8z&^\u00c9\u0099\u0018\u00a63C\u00cc\u0092\\{\u00ae\u0086\u0098\u0010\u00cb".length();
                            var14_10 = 16;
                            var13_11 = -1;
lbl38:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_11;
                                EnumHolder136 = var15_8.substring(ReflectionUtil157, ReflectionUtil157 + var14_10);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = WaterSpeed.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_12 = var11_4.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                WaterSpeed.c = var18_6;
                WaterSpeed.d = new String[7];
                var1_13 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var2_14 = 1; var2_14 < 8; ++var2_14) {
                    v10 = v10;
                    v10[var2_14] = (byte)(var20 << var2_14 * 8 >>> 56);
                }
                var1_13.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var0_15 = new long[WatermarkWidget];
                var4_16 = 0;
                var5_17 = "\u00cd#\u00ac\u00bfW\u009c\u0081\u00ee\u00c8\u00cf8Bc\u00cd@}";
                var6_18 = "\u00cd#\u00ac\u00bfW\u009c\u0081\u00ee\u00c8\u00cf8Bc\u00cd@}".length();
                var3_19 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var0_15[v11] = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
                    if (var3_19 < var6_18) ** continue;
                    break block16;
                    break;
                }
            }
            var7_20 = var5_17.substring(var3_19, var3_19 += 8).getBytes("ISO-8859-1");
            v11 = var4_16++;
            var8_21 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
            var10_22 = var1_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            ** while (true)
        }
        var28_23 = new KProperty[WatermarkWidget];
        8064307143736147377L ^ var20;
        3319689977698153048L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(WaterSpeed.class, "mode", "getMode()Lsu/catlean/EnumHolder139;", 0));
        4000667653964247027L ^ var20;
        8608937878389556432L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(WaterSpeed.class, "speed", "getSpeed()F", 0));
        WaterSpeed.O = var28_23;
        WaterSpeed.K = new WaterSpeed(var26_3);
        4139504127979293148L ^ var20;
        WaterSpeed.W = SettingFactory.M((ModuleApi)WaterSpeed.K, "mode", EnumHolder139.DolphinGrace, null, null, (int)var0_15[1], null, var22Fixall);
        1004578313114720053L ^ var20;
        WaterSpeed.N = SettingFactory.g(WaterSpeed.K, "speed", WatermarkWidget.0f, RangesKt.rangeTo(1.0f, 10.0f), null, null, (int)var0_15[0], var24_2, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x47E7;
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
                throw new RuntimeException("su/catlean/WaterSpeed", exception);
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
            WaterSpeed.d[n11] = WaterSpeed.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WaterSpeed.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WaterSpeed" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WaterSpeed.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

