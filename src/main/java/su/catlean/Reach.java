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
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.ReachStateEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.LambdaFn33;

public final class Reach
extends ModuleBase {
    @NotNull
    public static final Reach O;
    static final /* synthetic */ KProperty[] R;
    @NotNull
    private static final LambdaFn33 P;
    @NotNull
    private static final LambdaFn33 i;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private Reach(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x66BACDFB5EC5L;
        long cfr_ignored_0 = 0x30FC757F90F42C76L ^ l10;
        super(l11, "reach", CategoryRegistry.w(), null, 4, null);
    }

    private final float x(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x57BE13FA31CCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)P.k((short)n10, this, R[0], (short)n11, n12)).floatValue();
    }

    private final float Y(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x351B41740B49L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)i.k((short)n10, this, R[1], (short)n11, n12)).floatValue();
    }

    @Flow
    private final void N(ReachStateEvent reachStateEvent) {
        long l10;
        long l11 = l10 = b ^ 0x70BC926E1720L;
        long l12 = l11 ^ 0x15F2ACA2D431L;
        long l13 = l11 ^ 0x7757FE2CEEB4L;
        reachStateEvent.setBlockRange(this.x(l12));
        reachStateEvent.setEntityRange(this.Y(l13));
        reachStateEvent.cancel();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        Reach.b = KeyCombiner.a(4291957978220713053L, 4887339483346637181L, MethodHandles.lookup().lookupClass()).a(261004206830349L);
                        EnumHolder135 = var20 = Reach.b ^ 125872130585472L;
                        var22Fixall = EnumHolder135 ^ 72703165150777L;
                        var24_2 = EnumHolder135 ^ 34355008851169L;
                        Reach.e = new HashMap<K, V>(13);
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
                        var18_5 = new String[7];
                        var16_6 = 0;
                        var15_7 = "p\u00e3\OBFSTR\u00c3\u00af\u00b3\u00ef@\u00b1\u00f5\u00b8\u0003B%c \u00ab\u0010Z$>\u000f\u00c0rS\u0014\u00e3\u00d2\u00e6\u0004\u00de\u001f3\u0086\u0016\u00e6|\u00c8\u00b9G#\u001b\u00bac\u009d\u00b4\u008a\u000b \u00f5\u00068\u00ae\u00d0\u0006J\u00c3\u001c\u0012Bt\u0096lB\u00a0\b>\u00ba\u0085\u00fd\u009f$\u00f0\u00a0\t\u00f6A)x\u00a5\u00f3\u0010&\u00fa\u00ee\u0007#\u00f9\u001c\rd\u00d6\u009c\u00c5\u0095P\u008c\u0098(\u00b3\u0087\u00e2G|i\u0098\u001b\u009b\u00a5\u00f8\u00b0^^\u00af-\u00a3\u00c8\bh\u0082\u00ad[0\u0093\u00c0\u0081\u0097[\u00d3\u00caF\u008a*\u00ee\u00d46ufX";
                        var17_8 = "p\u00e3\OBFSTR\u00c3\u00af\u00b3\u00ef@\u00b1\u00f5\u00b8\u0003B%c \u00ab\u0010Z$>\u000f\u00c0rS\u0014\u00e3\u00d2\u00e6\u0004\u00de\u001f3\u0086\u0016\u00e6|\u00c8\u00b9G#\u001b\u00bac\u009d\u00b4\u008a\u000b \u00f5\u00068\u00ae\u00d0\u0006J\u00c3\u001c\u0012Bt\u0096lB\u00a0\b>\u00ba\u0085\u00fd\u009f$\u00f0\u00a0\t\u00f6A)x\u00a5\u00f3\u0010&\u00fa\u00ee\u0007#\u00f9\u001c\rd\u00d6\u009c\u00c5\u0095P\u008c\u0098(\u00b3\u0087\u00e2G|i\u0098\u001b\u009b\u00a5\u00f8\u00b0^^\u00af-\u00a3\u00c8\bh\u0082\u00ad[0\u0093\u00c0\u0081\u0097[\u00d3\u00caF\u008a*\u00ee\u00d46ufX".length();
                        var14_9 = 16;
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
                            var18_5[var16_6++] = Reach.b(var19_11).intern();
                            if ((var13_10 += var14_9) < var17_8) {
                                var14_9 = var15_7.charAt(var13_10);
                                ** continue;
                            }
                            var15_7 = "\u00fe\u00f9\u0085V%\u00bf\u00f1\t\u00cc\u00b2\u00f1\u00c2\u00d6\u0095\u0014\u001e\u00cc\u0015]\u00ce\u0012\u008e\u00d8\u000f @$\u0080\u00ed\u001eJ\u00d0\u0012\u00ea\u00e1\u008f\u00c7\u00e7R\u0085\u001e\u0087/\u0005M\u0001\t\u0015a\u00ea\u00ad0Bl=b|";
                            var17_8 = "\u00fe\u00f9\u0085V%\u00bf\u00f1\t\u00cc\u00b2\u00f1\u00c2\u00d6\u0095\u0014\u001e\u00cc\u0015]\u00ce\u0012\u008e\u00d8\u000f @$\u0080\u00ed\u001eJ\u00d0\u0012\u00ea\u00e1\u008f\u00c7\u00e7R\u0085\u001e\u0087/\u0005M\u0001\t\u0015a\u00ea\u00ad0Bl=b|".length();
                            var14_9 = 24;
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
                            var18_5[var16_6++] = Reach.b(var19_11).intern();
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
                Reach.c = var18_5;
                Reach.d = new String[7];
                var1_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var2_13 = 1; var2_13 < 8; ++var2_13) {
                    v10 = v10;
                    v10[var2_13] = (byte)(var20 << var2_13 * 8 >>> 56);
                }
                var1_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var0_14 = new long[WatermarkWidget];
                var4_15 = 0;
                var5_16 = "He\u00e1\u001c2\u00ec\u00d5E\u009c\u00a2\b\u00deK\u00f0z\u008c";
                var6_17 = "He\u00e1\u001c2\u00ec\u00d5E\u009c\u00a2\b\u00deK\u00f0z\u008c".length();
                var3_18 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    var0_14[v11] = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
                    if (var3_18 < var6_17) ** continue;
                    break block16;
                    break;
                }
            }
            var7_19 = var5_16.substring(var3_18, var3_18 += 8).getBytes("ISO-8859-1");
            v11 = var4_15++;
            var8_20 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
            var10_21 = var1_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            ** while (true)
        }
        var26_22 = new KProperty[WatermarkWidget];
        4966813651557014925L ^ var20;
        4903682657653579374L ^ var20;
        var26_22[0] = Reflection.property1(new PropertyReference1Impl(Reach.class, "blocksRange", "getBlocksRange()F", 0));
        1227676908035192932L ^ var20;
        1462638383003228950L ^ var20;
        var26_22[1] = Reflection.property1(new PropertyReference1Impl(Reach.class, "entity", "getEntity()F", 0));
        Reach.R = var26_22;
        Reach.O = new Reach(var22Fixall);
        1039919744449709145L ^ var20;
        Reach.P = SettingFactory.g(Reach.O, "blocks-range", 3.0f, RangesKt.rangeTo(0.1f, 10.0f), null, null, (int)var0_14[0], var24_2, null);
        8205447592805236950L ^ var20;
        Reach.i = SettingFactory.g(Reach.O, "entity-range", 3.0f, RangesKt.rangeTo(0.1f, 10.0f), null, null, (int)var0_14[1], var24_2, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x76A6;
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
                throw new RuntimeException("su/catlean/Reach", exception);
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
            Reach.d[n11] = Reach.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Reach.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Reach" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Reach.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

