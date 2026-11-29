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
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.item.AxeItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShovelItem;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.ItemUtil05;
import su.catlean.gofra.Flow;
import su.catlean.ItemUtil07;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.LambdaFn29;

public final class ToolSaver
extends ModuleBase {
    @NotNull
    public static final ToolSaver N;
    static final /* synthetic */ KProperty[] V;
    @NotNull
    private static final LambdaFn29 v;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;

    private ToolSaver(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0xD805C3DDE9AL;
        long cfr_ignored_0 = 0x440C76A8DCAB462L ^ l10;
        super(l11, "tool-saver", CategoryRegistry.b(), null, 4, null);
    }

    private final int Y(char c10, int n10, int n11) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x3668A87B550L;
        int n12 = (int)(l11 >>> 48);
        int n13 = (int)(l11 << 16 >>> 48);
        int n14 = (int)(l11 << 32 >>> 32);
        return ((Number)v.k((short)n12, this, V[0], (short)n13, n14)).intValue();
    }

    @Flow
    public final void R(@NotNull PlayerUpdateEvent e10) {
        CallSite callSite;
        long l10;
        block28: {
            int n10;
            int n11;
            int n12;
            long l11;
            block27: {
                int n13;
                ItemStack itemStack;
                int n14;
                int n15;
                int n16;
                long l12;
                block25: {
                    block26: {
                        long l13 = l10 = b ^ 0x2D89B3E942A7L;
                        l11 = l13 ^ 0x4300B7AA16B7L;
                        long l14 = l13 ^ 0x7C83A16F7F66L;
                        l12 = l13 ^ 0x75ED614D23A9L;
                        long l15 = l13 ^ 0x1C1F1458052AL;
                        n16 = (int)(l15 >>> 48);
                        n15 = (int)(l15 << 16 >>> 32);
                        n14 = (int)(l15 << 48 >>> 48);
                        long l16 = l13 ^ 0x284014EC2BE9L;
                        int n17 = (int)(l16 >>> 32);
                        int n18 = (int)(l16 << 32 >>> 40);
                        int n19 = (int)(l16 << 56 >>> 56);
                        long l17 = l13 ^ 0x1454EC68F74FL;
                        n12 = (int)(l17 >>> 32);
                        n11 = (int)(l17 << 32 >>> 48);
                        n10 = (int)(l17 << 48 >>> 48);
                        CallSite callSite2 = ReflectionInterop.a("A", (long)2400445199169369109L, (long)l10);
                        Intrinsics.checkNotNullParameter(e10, "e");
                        callSite = callSite2;
                        ItemStack itemStack2 = Mc.f(l12).getMainHandStack();
                        long cfr_ignored_0 = 0x6143BA3C23B8CE3EL ^ l10;
                        Intrinsics.checkNotNullExpressionValue(itemStack2, "getMainHandItem(...)");
                        itemStack = itemStack2;
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            n13 = ItemUtil05.U(n17, itemStack, n18, (byte)n19);
                                                            if (callSite != null) break block25;
                                                            if (n13 != 0) break block26;
                                                        }
                                                        catch (NumberFormatException numberFormatException) {
                                                            throw new NumberFormatException();
                                                        }
                                                        n13 = ItemUtil05.P(l14, itemStack);
                                                        if (callSite != null) break block25;
                                                    }
                                                    catch (NumberFormatException numberFormatException) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (n13 != 0) break block26;
                                                }
                                                catch (NumberFormatException numberFormatException) {
                                                    throw new NumberFormatException();
                                                }
                                                n13 = itemStack.getItem() instanceof AxeItem;
                                                if (callSite != null) break block25;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            if (n13 != 0) break block26;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                        n13 = itemStack.getItem() instanceof HoeItem;
                                        if (callSite != null) break block25;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    if (n13 != 0) break block26;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                                n13 = itemStack.getItem() instanceof ShovelItem;
                                if (callSite != null) break block25;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            if (n13 != 0) break block26;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        return;
                    }
                    n13 = itemStack.getMaxDamage() - itemStack.getDamage();
                }
                float f10 = n13;
                int n20 = (int)(f10 / (float)itemStack.getMaxDamage() * 100.0f);
                try {
                    try {
                        if (callSite != null) break block27;
                        if (n20 > this.Y((char)n16, n15, n14)) break block28;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    long cfr_ignoredFixall = 0x5B04982F7C6F258DL ^ l10;
                    Mc.f(l12).getInventory().setSelectedSlot((Mc.f(l12).getInventory().getSelectedSlot() + 1) % 8);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            long cfr_ignored_2 = 0x79B47186A5EE3062L ^ l10;
            ItemUtil07.F(this, n12, n11, ItemUtil07.r(this, "switch-message", new Object[0], false, 4, l11, null), false, WatermarkWidget, null, n10);
        }
        try {
            if (callSite != null) {
                ReflectionInterop.a("A", (Object)new int[3], (long)2346251469531702068L, (long)l10);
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
        block21: {
            block20: {
                block19: {
                    block18: {
                        ToolSaver.b = KeyCombiner.a(2264031474793800565L, 3908920701205046433L, MethodHandles.lookup().lookupClass()).a(174037236440588L);
                        EnumHolder135 = var20 = ToolSaver.b ^ 47819632239348L;
                        var22Fixall = EnumHolder135 ^ 116932962889622L;
                        var24_2 = EnumHolder135 ^ 123291666982674L;
                        ToolSaver.e = new HashMap<K, V>(13);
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
                        var18_5 = new String[6];
                        var16_6 = 0;
                        var15_7 = "\u00dc\u00d88\u00956\u0005W\u00e5\u00c4\u00cc\u00d3pG\u0092\u00d3\u0088Z\u0001F&_\u00cf\u00bcz\u008c\u00abe\u00efE\u00ad\u00c2\u0091(>\rL\u00f7pJ\u00c9\u00c6\u0080\u008b\u001b\u00b5\u00e9\u00aep\u00af\u0013N\u00f9\u0089\u00f7G\u00efB\u00ee{\u00f8\u00cd\u00c8\u0090\u00b7i\u00c3w\u000e\u0095Hp\u00af3(*\u0003\u000f\u008b\u00d9\u00e0\u00eci>O\u001f\u0082*\u0003\u0002<\u00c9\u0011Y\u00ba\u00df\u008c\u009f\u00dd\u008cB\u00b2\u0006\u00fb\u0019\u00e1\u00e9\u000b*\u00edeE\u00edt7 \u00b2?\u0093\u0012_\u0016\u0096s@\u00f7\u00c9H\u00da\u009711\u00c3\u000b\u00b7K\u00d9\u0012\u009f\u0093\u00a0\u00a6q\u00cco\u0095\"\u009d";
                        var17_8 = "\u00dc\u00d88\u00956\u0005W\u00e5\u00c4\u00cc\u00d3pG\u0092\u00d3\u0088Z\u0001F&_\u00cf\u00bcz\u008c\u00abe\u00efE\u00ad\u00c2\u0091(>\rL\u00f7pJ\u00c9\u00c6\u0080\u008b\u001b\u00b5\u00e9\u00aep\u00af\u0013N\u00f9\u0089\u00f7G\u00efB\u00ee{\u00f8\u00cd\u00c8\u0090\u00b7i\u00c3w\u000e\u0095Hp\u00af3(*\u0003\u000f\u008b\u00d9\u00e0\u00eci>O\u001f\u0082*\u0003\u0002<\u00c9\u0011Y\u00ba\u00df\u008c\u009f\u00dd\u008cB\u00b2\u0006\u00fb\u0019\u00e1\u00e9\u000b*\u00edeE\u00edt7 \u00b2?\u0093\u0012_\u0016\u0096s@\u00f7\u00c9H\u00da\u009711\u00c3\u000b\u00b7K\u00d9\u0012\u009f\u0093\u00a0\u00a6q\u00cco\u0095\"\u009d".length();
                        var14_9 = 32;
                        var13_10 = -1;
lbl23:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var13_10;
                            EnumHolder136 = var15_7.substring(ReflectionUtil156, ReflectionUtil156 + var14_9);
                            EnumHolder137 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = ToolSaver.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u00fa\u00f8\u009c\u00c3R\u008c\u00ad\u00fe\u00c4w\u0017R\u00b4\u0097\u00ad\u001e\u00d6\u00fa\u000f \u00e7\u00d6DK r\u0005^\"\u00a0\u0094\u0018\u00d0wF:\u000f\u00ce\f\u008a\u00e3;\u00bc\u0091\u00cc\u00ce\u0015S\u00c7\u0002\u00b6\u0002\u00bc\u00e18\u0088\u008e";
                            var17_8 = "\u00fa\u00f8\u009c\u00c3R\u008c\u00ad\u00fe\u00c4w\u0017R\u00b4\u0097\u00ad\u001e\u00d6\u00fa\u000f \u00e7\u00d6DK r\u0005^\"\u00a0\u0094\u0018\u00d0wF:\u000f\u00ce\f\u008a\u00e3;\u00bc\u0091\u00cc\u00ce\u0015S\u00c7\u0002\u00b6\u0002\u00bc\u00e18\u0088\u008e".length();
                            var14_9 = 24;
                            var13_10 = -1;
lbl37:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var13_10;
                                EnumHolder136 = var15_7.substring(ReflectionUtil157, ReflectionUtil157 + var14_9);
                                EnumHolder137 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_5[var16_6++] = ToolSaver.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            break block19;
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
                ToolSaver.c = var18_5;
                ToolSaver.d = new String[6];
                ToolSaver.i = new HashMap<K, V>(13);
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
                var6_14 = new long[4];
                var3_15 = 0;
                var4_16 = "/A\u00f7\u00a62\u00ef\u00ce!\u0012\u00f0`\u00a0\u0086Y\u00ae_";
                var5_17 = "/A\u00f7\u00a62\u00ef\u00ce!\u0012\u00f0`\u00a0\u0086Y\u00ae_".length();
                var2_18 = 0;
                while (true) {
                    var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                    v11 = var6_14;
                    v12 = var3_15++;
                    v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                    v14 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    var4_16 = "D\u0094\r\u00b4\u00ce\u00e6\u00aeE<\u0003<\u0018\u00ce\u00d1\u001a\u00f2";
                    var5_17 = "D\u0094\r\u00b4\u00ce\u00e6\u00aeE<\u0003<\u0018\u00ce\u00d1\u001a\u00f2".length();
                    var2_18 = 0;
                    while (true) {
                        var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                        v11 = var6_14;
                        v12 = var3_15++;
                        v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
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
                    if (var2_18 < var5_17) ** continue;
                    break block21;
                    break;
                }
            }
            var8_20 = v13;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            v15 = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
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
        ToolSaver.f = var6_14;
        ToolSaver.g = new Integer[4];
        var26_22 = new KProperty[1];
        5294094886993304836L ^ var20;
        4333560272046005620L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(ToolSaver.class, "savePercent", "getSavePercent()I", 0));
        ToolSaver.V = var26_22;
        ToolSaver.N = new ToolSaver(var24_2);
        6394172588244173987L ^ var20;
        7360672911034287835L ^ var20;
        1104973878100173288L ^ var20;
        3111785890856598055L ^ var20;
        ToolSaver.v = SettingFactory.o(ToolSaver.N, "save-percent", 10, new IntRange(1, 50), var22Fixall, null, null, 24, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6354;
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
                throw new RuntimeException("su/catlean/ToolSaver", exception);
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
            ToolSaver.d[n11] = ToolSaver.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ToolSaver.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ToolSaver" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2CAF;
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
                throw new RuntimeException("su/catlean/ToolSaver", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ToolSaver.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ToolSaver.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ToolSaver" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ToolSaver.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ToolSaver.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

