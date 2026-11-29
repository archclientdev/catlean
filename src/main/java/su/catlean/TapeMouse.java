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
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.render.Render2DEvent;
import su.catlean.gofra.Flow;
import su.catlean.EnumHolder75;
import su.catlean.ModuleApi;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn41;

public final class TapeMouse
extends ModuleBase {
    @NotNull
    public static final TapeMouse q;
    static final KProperty[] m;
    @NotNull
    private static final LambdaFn41 u;
    @NotNull
    private static final LambdaFn29 K;
    @NotNull
    private static final LambdaFn29 B;
    @NotNull
    private static final ReflectionUtil84 N;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private TapeMouse(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x124142E3D716L;
        long cfr_ignored_0 = 0x1802523C172EC6E2L ^ l10;
        super(l11, "tape-mouse", CategoryRegistry.V(), null, 4, null);
    }

    private final EnumHolder75 I(byte by2, long l10) {
        long l11 = ((long)by2 << 56 | l10 << 8 >>> 8) ^ b;
        long l12 = l11 ^ 0x4C2991C3CD3CL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return (EnumHolder75)((Object)u.k((short)n10, this, m[0], (short)n11, n12));
    }

    private final int v(int n10, int n11, int n12) {
        long l10 = ((long)n10 << 32 | (long)n11 << 48 >>> 32 | (long)n12 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x52B5371094F9L;
        int n13 = (int)(l11 >>> 48);
        int n14 = (int)(l11 << 16 >>> 48);
        int n15 = (int)(l11 << 32 >>> 32);
        return ((Number)K.k((short)n13, this, m[1], (short)n14, n15)).intValue();
    }

    private final int M(int n10, long l10) {
        long l11 = ((long)n10 << 32 | l10 << 32 >>> 32) ^ b;
        long l12 = l11 ^ 0x35FA152FEC21L;
        int n11 = (int)(l12 >>> 48);
        int n12 = (int)(l12 << 16 >>> 48);
        int n13 = (int)(l12 << 32 >>> 32);
        return ((Number)B.k((short)n11, this, m[WatermarkWidget], (short)n12, n13)).intValue();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    public final void K(@NotNull Render2DEvent event) {
        block36: {
            block44: {
                block42: {
                    block40: {
                        block41: {
                            block38: {
                                block39: {
                                    block37: {
                                        EnumHolder135 = var2_2 = TapeMouse.b ^ 52760943409990L;
                                        Proxy = EnumHolder135 ^ 71075747126920L;
                                        var4_3 = (int)(Proxy >>> 48);
                                        var5_4 = (int)(Proxy << 16 >>> 32);
                                        var6_5 = (int)(Proxy << 48 >>> 48);
                                        ShaderManager = EnumHolder135 ^ 45038727013818L;
                                        var7_6 = (int)(ShaderManager >>> 32);
                                        var8_7 = ShaderManager << 32 >>> 32;
                                        Internal36 = EnumHolder135 ^ 89223143031975L;
                                        var10_8 = (int)(Internal36 >>> 56);
                                        var11_9 = Internal36 << 8 >>> 8;
                                        var13_10 = EnumHolder135 ^ 85812012512925L;
                                        var15_11 = EnumHolder135 ^ 36006022454077L;
                                        ReflectionUtil156 = EnumHolder135 ^ 2395598810094L;
                                        var17_12 = (int)(ReflectionUtil156 >>> 48);
                                        var18_13 = (int)(ReflectionUtil156 << 16 >>> 48);
                                        var19_14 = (int)(ReflectionUtil156 << 32 >>> 32);
                                        var20_15 = EnumHolder135 ^ 123470386051747L;
                                        EnumHolder136 = EnumHolder135 ^ 87657185828194L;
                                        var22_16 = (int)(EnumHolder136 >>> 32);
                                        var23_17 = (int)(EnumHolder136 << 32 >>> 48);
                                        var24_18 = (int)(EnumHolder136 << 48 >>> 48);
                                        8144784907369454509L ^ var2_2;
                                        Intrinsics.checkNotNullParameter(event, "event");
                                        var25_19 = "[I@16681017";
                                        try {
                                            try {
                                                if (!TapeMouse.N.a(var20_15, this.v(var22_16, var23_17, var24_18) + (int)((double)this.M(var7_6, var8_7) * Random.Default.nextDouble()))) break block36;
                                                EnumHolder137 = Mc.H((short)((short)var17_12), (short)((short)var18_13), (int)var19_14).crosshairTarget;
                                                if (EnumHolder137 != null) break block37;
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
                                    var26_20 = EnumHolder137;
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (this.I((byte)var10_8, var11_9) == EnumHolder75.LEFT) {
                                                        ItemUtil10 = var26_20 instanceof EntityHitResult;
                                                        if (var25_19 == null) break block38;
                                                    }
                                                    ** GOTO lbl126
                                                }
                                                catch (NumberFormatException v10) {
                                                    throw new NumberFormatException();
                                                }
                                                if (!ItemUtil10) break block39;
                                            }
                                            catch (NumberFormatException v11) {
                                                throw new NumberFormatException();
                                            }
                                            Mc.r(var13_10).attackEntity((PlayerEntity)Mc.f(var15_11), ((EntityHitResult)var26_20).getEntity());
                                            if (var25_19 != null) break block40;
                                        }
                                        catch (NumberFormatException v12) {
                                            throw new NumberFormatException();
                                        }
                                        ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-7486150167611286624L, (long)var2_2);
                                    }
                                    catch (NumberFormatException v13) {
                                        throw new NumberFormatException();
                                    }
                                }
                                ItemUtil10 = var26_20 instanceof BlockHitResult;
                            }
                            try {
                                try {
                                    if (var25_19 == null) break block41;
                                    if (!ItemUtil10) break block40;
                                }
                                catch (NumberFormatException v14) {
                                    throw new NumberFormatException();
                                }
                                ItemUtil10 = Mc.i((char)var4_3, var5_4, (short)var6_5).isAir(((BlockHitResult)var26_20).getBlockPos());
                            }
                            catch (NumberFormatException v15) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (var25_19 == null || ItemUtil10) break block40;
                            }
                            catch (NumberFormatException v16) {
                                throw new NumberFormatException();
                            }
                            ItemUtil10 = Mc.r(var13_10).attackBlock(((BlockHitResult)var26_20).getBlockPos(), ((BlockHitResult)var26_20).getSide());
                        }
                        catch (NumberFormatException v17) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        block43: {
                            try {
                                try {
                                    try {
                                        Mc.f(var15_11).swingHand(Hand.MAIN_HAND);
                                        if (var25_19 != null) break block36;
lbl126:
                                        // WatermarkWidget sources

                                        v18 = var26_20 instanceof EntityHitResult;
                                        if (var25_19 == null) break block42;
                                    }
                                    catch (NumberFormatException v19) {
                                        throw new NumberFormatException();
                                    }
                                    if (!v18) break block43;
                                }
                                catch (NumberFormatException v20) {
                                    throw new NumberFormatException();
                                }
                                Mc.r(var13_10).interactEntity((PlayerEntity)Mc.f(var15_11), ((EntityHitResult)var26_20).getEntity(), Hand.MAIN_HAND);
                                if (var25_19 != null) break block36;
                            }
                            catch (NumberFormatException v21) {
                                throw new NumberFormatException();
                            }
                        }
                        v18 = var26_20 instanceof BlockHitResult;
                    }
                    catch (NumberFormatException v22) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (var25_19 == null) break block44;
                        if (!v18) break block36;
                    }
                    catch (NumberFormatException v23) {
                        throw new NumberFormatException();
                    }
                    v18 = Mc.i((char)var4_3, var5_4, (short)var6_5).isAir(((BlockHitResult)var26_20).getBlockPos());
                }
                catch (NumberFormatException v24) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (!v18) {
                    Mc.r(var13_10).interactBlock(Mc.f(var15_11), Hand.MAIN_HAND, (BlockHitResult)var26_20);
                    Mc.f(var15_11).swingHand(Hand.MAIN_HAND);
                }
            }
            catch (NumberFormatException v25) {
                throw new NumberFormatException();
            }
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
                        TapeMouse.b = KeyCombiner.a(8498432821793512267L, 7425511676373019663L, MethodHandles.lookup().lookupClass()).a(25077542588097L);
                        EnumHolder135 = var20 = TapeMouse.b ^ 32139156972377L;
                        var22Fixall = EnumHolder135 ^ 12340670852942L;
                        var24_2 = EnumHolder135 ^ 98561209675571L;
                        var26_3 = EnumHolder135 ^ 33480705123963L;
                        TapeMouse.e = new HashMap<K, V>(13);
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
                        var18_6 = new String[11];
                        var16_7 = 0;
                        var15_8 = "p\u008f\u0097\u001cDR\u0007`\u0000\u00e6\u00bb\u00c9\u001d\u0080Ok\u0010|,\u009b&c\u0086H\u001f\u00df\u00cb\u00cf\u00d8\u00f2\u00c1\u00bf$ U-\u0089\u0089\u0017\u00bd\u00ec\u0019\u0013\u00db\u00ea\u00f0\u0016\u0016\u0018\u00ce\u0095R\u0002@\u00d5\n\u00a6:g\u00a6d\u001d-;\u0007\u009a\u0010\u00c2[\u00ba\u0007\u00a9\u00a9\u00a0\u00c3@\u0080\u00f7F\u0087N-\r\u0010\u00a0+a\u00cd\u00d0\u00fe2\u00d99\u001eD2\u00d2\u0098\tR\u0018\u009d\u00c5d(\u00c5\u00ec\u0082\u0006}\u0095v\u00f0\u0092}\u0010\u00f0\u00d6\u00a3\u00dck\u00d0\u00d1\u0086j ^@\u0000\u00e5\u0097\u00aa\u00dbP\u00da\u0084\u00cd'\u00f5GMU\u00ddQ\u000b\u00f9,\u0011\u0082\u00a1\u00cc[~\u0004hS\u0014\b0\u0085\u0011\u0097#j\u00ce\u00a3*\u008b\u00b0\u00f6\u00f6w*\u00d8\u00cd\u00e6SC\u007f*\"_`\u001e\u0092\u00c7\u0084\u00bfQ<\u00d3/\\C)\u00b4n\u00ee\u00cc\u009f\u00a1V\u0081\u0097\u0013\u00cd\u0093\u0010P\u00f5\u00a4$t\u00a4}_\u00e0Ew\u000e\u0087A\u0095\u00ea";
                        var17_9 = "p\u008f\u0097\u001cDR\u0007`\u0000\u00e6\u00bb\u00c9\u001d\u0080Ok\u0010|,\u009b&c\u0086H\u001f\u00df\u00cb\u00cf\u00d8\u00f2\u00c1\u00bf$ U-\u0089\u0089\u0017\u00bd\u00ec\u0019\u0013\u00db\u00ea\u00f0\u0016\u0016\u0018\u00ce\u0095R\u0002@\u00d5\n\u00a6:g\u00a6d\u001d-;\u0007\u009a\u0010\u00c2[\u00ba\u0007\u00a9\u00a9\u00a0\u00c3@\u0080\u00f7F\u0087N-\r\u0010\u00a0+a\u00cd\u00d0\u00fe2\u00d99\u001eD2\u00d2\u0098\tR\u0018\u009d\u00c5d(\u00c5\u00ec\u0082\u0006}\u0095v\u00f0\u0092}\u0010\u00f0\u00d6\u00a3\u00dck\u00d0\u00d1\u0086j ^@\u0000\u00e5\u0097\u00aa\u00dbP\u00da\u0084\u00cd'\u00f5GMU\u00ddQ\u000b\u00f9,\u0011\u0082\u00a1\u00cc[~\u0004hS\u0014\b0\u0085\u0011\u0097#j\u00ce\u00a3*\u008b\u00b0\u00f6\u00f6w*\u00d8\u00cd\u00e6SC\u007f*\"_`\u001e\u0092\u00c7\u0084\u00bfQ<\u00d3/\\C)\u00b4n\u00ee\u00cc\u009f\u00a1V\u0081\u0097\u0013\u00cd\u0093\u0010P\u00f5\u00a4$t\u00a4}_\u00e0Ew\u000e\u0087A\u0095\u00ea".length();
                        var14_10 = 16;
                        var13_11 = -1;
lbl24:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_11;
                            EnumHolder136 = var15_8.substring(ReflectionUtil156, ReflectionUtil156 + var14_10);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = TapeMouse.b(var19_12).intern();
                            if ((var13_11 += var14_10) < var17_9) {
                                var14_10 = var15_8.charAt(var13_11);
                                ** continue;
                            }
                            var15_8 = "\u0019k^x\u00b4\u00bf\u00d6\u00c2!\u00fb\u00ee1\u00ff\u00b6\u008b4\u001fM\u00f9|R\u0089\u00bc\u0002C=\u00a8\u0093\u00dc3\u009a^ >R\u0013\u00a6\u00bb\u009c\u009eM\u0090;\u00a5\u00f4\u00bb\u0092{\u0014-\n\u0092i\u00066\u00adW.\u00b7S\u0080]\u00e0\u00f8\u00e1";
                            var17_9 = "\u0019k^x\u00b4\u00bf\u00d6\u00c2!\u00fb\u00ee1\u00ff\u00b6\u008b4\u001fM\u00f9|R\u0089\u00bc\u0002C=\u00a8\u0093\u00dc3\u009a^ >R\u0013\u00a6\u00bb\u009c\u009eM\u0090;\u00a5\u00f4\u00bb\u0092{\u0014-\n\u0092i\u00066\u00adW.\u00b7S\u0080]\u00e0\u00f8\u00e1".length();
                            var14_10 = 32;
                            var13_11 = -1;
lbl38:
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
lbl43:
                        // 1 sources

                        while (true) {
                            var18_6[var16_7++] = TapeMouse.b(var19_12).intern();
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
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                TapeMouse.c = var18_6;
                TapeMouse.d = new String[11];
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
                var0_15 = new long[7];
                var4_16 = 0;
                var5_17 = "\u00dd\u0091\u008d\u008d\u00ea\u0091\u0096*\u0017~\u00ec\u00b6\u0096\u0084e\u0085\u0089Y\u00a7\u00f9_\u0090;\u0015\u0003\u00df\u00ddy\u00c13Y\u00f0U\u00ae\u00d2\u00cb\u0080\u00e7Y|";
                var6_18 = "\u00dd\u0091\u008d\u008d\u00ea\u0091\u0096*\u0017~\u00ec\u00b6\u0096\u0084e\u0085\u0089Y\u00a7\u00f9_\u0090;\u0015\u0003\u00df\u00ddy\u00c13Y\u00f0U\u00ae\u00d2\u00cb\u0080\u00e7Y|".length();
                var3_19 = 0;
                while (true) {
                    var7_20 = var5_17.substring(var3_19, var3_19 += 8).getBytes("ISO-8859-1");
                    v11 = var0_15;
                    v12 = var4_16++;
                    v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var3_19 < var6_18) ** continue;
                    var5_17 = "\u00f8H'm\u00b8W\u00d1\u0096\u001a{tM\b5\u009d\u00bb";
                    var6_18 = "\u00f8H'm\u00b8W\u00d1\u0096\u001a{tM\b5\u009d\u00bb".length();
                    var3_19 = 0;
                    while (true) {
                        var7_20 = var5_17.substring(var3_19, var3_19 += 8).getBytes("ISO-8859-1");
                        v11 = var0_15;
                        v12 = var4_16++;
                        v13 = ((long)var7_20[0] & 255L) << 56 | ((long)var7_20[1] & 255L) << 48 | ((long)var7_20[WatermarkWidget] & 255L) << 40 | ((long)var7_20[3] & 255L) << 32 | ((long)var7_20[4] & 255L) << 24 | ((long)var7_20[5] & 255L) << 16 | ((long)var7_20[6] & 255L) << 8 | (long)var7_20[7] & 255L;
                        v14 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var3_19 < var6_18) ** continue;
                    break block21;
                    break;
                }
            }
            var8_21 = v13;
            var10_22 = var1_13.doFinal(new byte[]{(byte)(var8_21 >>> 56), (byte)(var8_21 >>> 48), (byte)(var8_21 >>> 40), (byte)(var8_21 >>> 32), (byte)(var8_21 >>> 24), (byte)(var8_21 >>> 16), (byte)(var8_21 >>> 8), (byte)var8_21});
            v15 = ((long)var10_22[0] & 255L) << 56 | ((long)var10_22[1] & 255L) << 48 | ((long)var10_22[WatermarkWidget] & 255L) << 40 | ((long)var10_22[3] & 255L) << 32 | ((long)var10_22[4] & 255L) << 24 | ((long)var10_22[5] & 255L) << 16 | ((long)var10_22[6] & 255L) << 8 | (long)var10_22[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        var28_23 = new KProperty[3];
        6323642791209821841L ^ var20;
        991482536398781616L ^ var20;
        var28_23[0] = Reflection.property1(new PropertyReference1Impl(TapeMouse.class, "mode", "getMode()Lsu/catlean/EnumHolder75;", 0));
        2123144646150311572L ^ var20;
        1304694882316537313L ^ var20;
        var28_23[1] = Reflection.property1(new PropertyReference1Impl(TapeMouse.class, "delay", "getDelay()I", 0));
        2263005743798928387L ^ var20;
        7550676992147782813L ^ var20;
        var28_23[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(TapeMouse.class, "randomize", "getRandomize()I", 0));
        TapeMouse.m = var28_23;
        TapeMouse.q = new TapeMouse(var24_2);
        7740104475357926239L ^ var20;
        TapeMouse.u = SettingFactory.M((ModuleApi)TapeMouse.q, "button", EnumHolder75.LEFT, null, null, (int)var0_15[4], null, var26_3);
        8425403211634788208L ^ var20;
        TapeMouse.K = SettingFactory.o(TapeMouse.q, "delay", (int)var0_15[6], new IntRange(0, (int)var0_15[5]), var22Fixall, null, null, (int)var0_15[1], null);
        6060753917506346615L ^ var20;
        TapeMouse.B = SettingFactory.o(TapeMouse.q, "randomize", (int)var0_15[0], new IntRange(0, (int)var0_15[WatermarkWidget]), var22Fixall, null, null, (int)var0_15[3], null);
        TapeMouse.N = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x620E;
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
                throw new RuntimeException("su/catlean/TapeMouse", exception);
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
            TapeMouse.d[n11] = TapeMouse.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = TapeMouse.a(n10, l10);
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
            throw new RuntimeException("su/catlean/TapeMouse" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TapeMouse.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

