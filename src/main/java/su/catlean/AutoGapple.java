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
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.api.event.events.player.StopUsingItemEvent;
import su.catlean.api.event.events.player.UsingItemEvent;
import su.catlean.EntityUtil17;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Mc;
import su.catlean.LambdaFn33;

public final class AutoGapple
extends ModuleBase {
    @NotNull
    public static final AutoGapple r;
    static final /* synthetic */ KProperty[] L;
    @NotNull
    private static final LambdaFn33 C;
    private static boolean t;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private AutoGapple(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x6AABAB2D5849L;
        long cfr_ignored_0 = 0xA8F97A98DF078D6L ^ l10;
        super(l11, "auto-gapple", CategoryRegistry.N(), null, 4, null);
    }

    private final float T(short s10, long l10) {
        long l11 = ((long)s10 << 48 | l10 << 16 >>> 16) ^ b;
        long l12 = l11 ^ 0x42F904FDBC04L;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        return ((Number)C.k((short)n10, this, L[0], (short)n11, n12)).floatValue();
    }

    @Flow(priority=-10)
    private final void m(PlayerUpdateEvent playerUpdateEvent) {
        block38: {
            int n10;
            block40: {
                block41: {
                    Hand hand;
                    long l10;
                    int n11;
                    long l11;
                    block43: {
                        block42: {
                            int n12;
                            String string;
                            block39: {
                                long l12;
                                block36: {
                                    int n13;
                                    long l13;
                                    int n14;
                                    block33: {
                                        block35: {
                                            block34: {
                                                int n15;
                                                block30: {
                                                    block32: {
                                                        block31: {
                                                            long l14 = l11 = b ^ 0x3500412A4DB6L;
                                                            l12 = l14 ^ 0x3C9952C3AB5AL;
                                                            long l15 = l14 ^ 0x450968E1036FL;
                                                            n14 = (int)(l15 >>> 48);
                                                            l13 = l15 << 16 >>> 16;
                                                            long l16 = l14 ^ 0x4BFEC7E6F7F4L;
                                                            n11 = (int)(l16 >>> 48);
                                                            l10 = l16 << 16 >>> 16;
                                                            t = false;
                                                            string = "[Lsu.catlean.ModuleBase;@32d5279";
                                                            try {
                                                                try {
                                                                    try {
                                                                        n15 = Intrinsics.areEqual(Mc.f(l12).getOffHandStack().getItem(), Items.GOLDEN_APPLE);
                                                                        if (string == null) break block30;
                                                                        if (n15 != 0) break block31;
                                                                    }
                                                                    catch (NumberFormatException numberFormatException) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    n15 = Intrinsics.areEqual(Mc.f(l12).getOffHandStack().getItem(), Items.ENCHANTED_GOLDEN_APPLE);
                                                                    if (string == null) break block30;
                                                                }
                                                                catch (NumberFormatException numberFormatException) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (n15 == 0) break block32;
                                                            }
                                                            catch (NumberFormatException numberFormatException) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        n15 = 1;
                                                        break block30;
                                                    }
                                                    n15 = 0;
                                                }
                                                n12 = n15;
                                                try {
                                                    try {
                                                        try {
                                                            n13 = Intrinsics.areEqual(Mc.f(l12).getMainHandStack().getItem(), Items.GOLDEN_APPLE);
                                                            if (string == null) break block33;
                                                            if (n13 != 0) break block34;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        n13 = Intrinsics.areEqual(Mc.f(l12).getMainHandStack().getItem(), Items.ENCHANTED_GOLDEN_APPLE);
                                                        if (string == null) break block33;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (n13 == 0) break block35;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            n13 = 1;
                                            break block33;
                                        }
                                        n13 = 0;
                                    }
                                    int n16 = n13;
                                    try {
                                        float f10;
                                        block37: {
                                            try {
                                                try {
                                                    try {
                                                        n10 = n12;
                                                        if (string == null) break block36;
                                                        if (n10 != 0) break block37;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    n10 = n16;
                                                    if (string == null) break block36;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                if (n10 == 0) break block38;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        n10 = (f10 = Mc.f(l12).getHealth() + Mc.f(l12).getAbsorptionAmount() - this.T((short)n14, l13)) == 0.0f ? 0 : (f10 < 0.0f ? -1 : 1);
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        if (string == null) break block39;
                                        if (n10 > 0) break block38;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    n10 = Mc.f(l12).isUsingItem() ? 1 : 0;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    try {
                                        if (string == null) break block40;
                                        if (n10 != 0) break block41;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (n12 == 0) break block42;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                hand = Hand.OFF_HAND;
                                break block43;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        hand = Hand.MAIN_HAND;
                    }
                    long cfr_ignoredFixall = 0x761D7DB364258926L ^ l11;
                    EntityUtil17.f(hand, 0.0f, 0.0f, (char)n11, 6, l10, null);
                }
                n10 = 1;
            }
            t = n10;
        }
    }

    @Flow
    private final void p(UsingItemEvent usingItemEvent) {
        long l10 = b ^ 0x479593EBCA03L;
        try {
            if (t) {
                usingItemEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void K(StopUsingItemEvent stopUsingItemEvent) {
        long l10 = b ^ 0x5B4ABD6D39F4L;
        try {
            if (t) {
                stopUsingItemEvent.cancel();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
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
                        AutoGapple.b = KeyCombiner.a(-6034368665938427848L, 4429203443958999512L, MethodHandles.lookup().lookupClass()).a(165571200104458L);
                        EnumHolder135 = var20 = AutoGapple.b ^ 89795084181570L;
                        var22Fixall = EnumHolder135 ^ 120804800602999L;
                        var24_2 = EnumHolder135 ^ 55017233455123L;
                        AutoGapple.e = new HashMap<K, V>(13);
                        var11_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var12_4 = 1; var12_4 < 8; ++var12_4) {
                            Internal36 = Internal36;
                            Internal36[var12_4] = (byte)(var20 << var12_4 * 8 >>> 56);
                        }
                        var11_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var18_5 = new String[4];
                        var16_6 = 0;
                        var15_7 = "\u00d9xh\u00d2\u00e3V\u00a6\u0017\u0018\u0098\u0097\u001d\u007f\u008b\u009c\u00c40\\\EcExploit\u00a7\u00b1\u00c5c\r\u00f6\u0083\u001bmk\u0094\u00d6\u0010\u00fe`r\u0000\u0005e2!YB\u00c2\u00c40\u00d9\u0080B";
                        var17_8 = "\u00d9xh\u00d2\u00e3V\u00a6\u0017\u0018\u0098\u0097\u001d\u007f\u008b\u009c\u00c40\\\EcExploit\u00a7\u00b1\u00c5c\r\u00f6\u0083\u001bmk\u0094\u00d6\u0010\u00fe`r\u0000\u0005e2!YB\u00c2\u00c40\u00d9\u0080B".length();
                        var14_9 = 32;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = AutoGapple.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u00faFFA\u00a4\u0005\u00b2\u00d7\u00c1\u0011\u00949\u00ac\u00b0\u00d6\u009e\u00b3\u00b0\u00dc|\"AutoNetheriteScrap\u00e7\u0085/B\u0007\u00f0\u0013\u0098\u00d5\u0010N]\u009csFw\u00ad\u00f5c\u001a@V*\u00f6H\u00a2";
                            var17_8 = "\u00faFFA\u00a4\u0005\u00b2\u00d7\u00c1\u0011\u00949\u00ac\u00b0\u00d6\u009e\u00b3\u00b0\u00dc|\"AutoNetheriteScrap\u00e7\u0085/B\u0007\u00f0\u0013\u0098\u00d5\u0010N]\u009csFw\u00ad\u00f5c\u001a@V*\u00f6H\u00a2".length();
                            var14_9 = 32;
                            var13_10 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = AutoGapple.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_11 = var11_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoGapple.c = var18_5;
                AutoGapple.d = new String[4];
                AutoGapple.i = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v10 = v10;
                    v10[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[WatermarkWidget];
                var3_15 = 0;
                var4_16 = "F`Q\u00ads\u0013\u0098\u001d\u00c3\u00af\u0012\u00d94V\u00d2J";
                var5_17 = "F`Q\u00ads\u0013\u0098\u001d\u00c3\u00af\u0012\u00d94V\u00d2J".length();
                var2_18 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_14[v11] = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
                    if (var2_18 < var5_17) ** continue;
                    break block16;
                    break;
                }
            }
            var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
            v11 = var3_15++;
            var8_20 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            ** while (true)
        }
        AutoGapple.f = var6_14;
        AutoGapple.g = new Integer[WatermarkWidget];
        var26_22 = new KProperty[1];
        3254143925821237451L ^ var20;
        6467323314099273501L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(AutoGapple.class, "health", "getHealth()F", 0));
        AutoGapple.L = var26_22;
        AutoGapple.r = new AutoGapple(var22Fixall);
        5187035488121890432L ^ var20;
        7811109461981189103L ^ var20;
        AutoGapple.C = SettingFactory.g(AutoGapple.r, "health", 15.0f, RangesKt.rangeTo(1.0f, 36.0f), null, null, 24, var24_2, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3320;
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
                throw new RuntimeException("su/catlean/AutoGapple", exception);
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
            AutoGapple.d[n11] = AutoGapple.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AutoGapple.a(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoGapple" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6FDE;
        if (g[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = f[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AutoGapple", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AutoGapple.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AutoGapple.b(n10, l10);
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
            throw new RuntimeException("su/catlean/AutoGapple" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoGapple.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoGapple.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

