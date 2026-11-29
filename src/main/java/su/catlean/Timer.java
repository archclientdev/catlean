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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.ReflectionUtil84;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil165;
import su.catlean.LambdaFn29;
import su.catlean.LambdaFn33;
import su.catlean.BooleanSetting;

public final class Timer
extends ModuleBase {
    @NotNull
    public static final Timer z;
    static final /* synthetic */ KProperty[] o;
    @NotNull
    private static final LambdaFn33 e;
    @NotNull
    private static final BooleanSetting d;
    @NotNull
    private static final LambdaFn29 n;
    @NotNull
    private static final ReflectionUtil84 r;
    private static final long b;
    private static final String[] c;
    private static final String[] f;
    private static final Map g;

    private Timer(short s10, int n10, short s11) {
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x2FEEE7B00B07L;
        long cfr_ignored_0 = 0x65BA8633BB88D243L ^ l10;
        super(l11, "timer", CategoryRegistry.c(), null, 4, null);
    }

    public final float j(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x71DE3AE595AFL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return ((Number)e.k((short)n10, this, o[0], (short)n11, n12)).floatValue();
    }

    /*
     * WARNING - void declaration
     */
    public final boolean G(long l10) {
        boolean bl2;
        long l11 = (l10 = b ^ l10) ^ 0x729249DA169AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        CallSite callSite = ReflectionInterop.a("A", (long)-1905305785216302871L, (long)l10);
        try {
            bl2 = (Boolean)d.k((short)n10, this, o[1], (short)n11, n12);
            if (ReflectionInterop.a("A", (long)-1904819855213731590L, (long)l10) == null) {
                void var6_6;
                ReflectionInterop.a("A", (int)(++var6_6), (long)-1891544652625609462L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return bl2;
    }

    public final int i(long l10) {
        int n10;
        long l11 = (l10 = b ^ l10) ^ 0x1E62CBC67CA6L;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        CallSite callSite = ReflectionInterop.a("A", (long)-8092244454033593643L, (long)l10);
        try {
            n10 = ((Number)n.k((short)n11, this, o[WatermarkWidget], (short)n12, n13)).intValue();
            if (callSite != false) {
                ReflectionInterop.a("A", (Object)new int[5], (long)-8117835219876754196L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return n10;
    }

    @NotNull
    public final ReflectionUtil84 v() {
        return r;
    }

    @Override
    public void n(long l10) {
        ConfigManager.a();
    }

    @Flow
    private final void D(PlayerUpdateEvent playerUpdateEvent) {
        block8: {
            boolean bl2;
            int n10;
            int n11;
            int n12;
            block7: {
                long l10;
                long l11 = l10 = b ^ 0x5670872B8748L;
                long l12 = l11 ^ 0x4A2915679BF4L;
                n12 = (int)(l12 >>> 32);
                n11 = (int)(l12 << 32 >>> 40);
                n10 = (int)(l12 << 56 >>> 56);
                long l13 = l11 ^ 0x7AE261DB0933L;
                long l14 = l11 ^ 0x1612E3C7630FL;
                long l15 = l11 ^ 0x155E90F8E03AL;
                long l16 = l11 ^ 0xED953A5FB50L;
                ReflectionUtil165.E.a(this.j(l15));
                int n13 = 0;
                try {
                    try {
                        bl2 = this.G(l14);
                        if (n13 != 0) break block7;
                        if (!bl2) break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    bl2 = r.C(this.i(l13), l16);
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (bl2) {
                    this.l(n12, n11, (byte)n10);
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
    }

    private static final boolean f() {
        long l10 = b ^ 0x61E76CC2E5DDL;
        long l11 = l10 ^ 0x2185082E019AL;
        return z.G(l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Timer.b = KeyCombiner.a(865760691568969141L, 6669670469303790582L, MethodHandles.lookup().lookupClass()).a(159976193030334L);
                        EnumHolder135 = var20 = Timer.b ^ 115887771210641L;
                        var22Fixall = EnumHolder135 ^ 77494230791687L;
                        var24_2 = EnumHolder135 ^ 58274189837526L;
                        var26_3 = EnumHolder135 ^ 106669491796161L;
                        Proxy = EnumHolder135 ^ 17967841592298L;
                        var28_4 = (int)(Proxy >>> 48);
                        var29_5 = (int)(Proxy << 16 >>> 32);
                        var30_6 = (int)(Proxy << 48 >>> 48);
                        Timer.g = new HashMap<K, V>(13);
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
                        var18_9 = new String[10];
                        var16_10 = 0;
                        var15_11 = "\u00eb\u00af\u009a\u00bd\u001d\u0090\u00b2|\u00e8\u00c6\u00d4|\u00e6\u00b0\u00e5\u0004\u0010\u00ca\u009aj\u0010\u00a3\u001eJD\u0096c\u0091\u00cd\u000e\u008eH\u009d\u0010\u00c8\u00de\u00f8\u00e1MF\u0019@6,C6\u00a5\u00b9\u001f\u00c0\u0010\u00ab\u00fePutHL\u00aeZQ\u008b\f\u0089\u00bb\u001c\u00b5\u0010\u008b\u0007\u00db/$\u0002y\u00b4\u0086\u00b5V)\u00f3x\u0084\u00aa(\u001d\u00995\u00c7\u00a5\n\u001dV\u00a7\u008b\u00fe\u0097\u00d4\u00be\u00a7\u0090#e\u00b4n\u0004$\u0000w\u0087\u00b8P\u00f0\u00a0Q\u0016m\u008f\u00dc\u00d0\u00ef5\u00cd\u0000\u00ed\u0018\u00ca2\u00c6\u00bb\u00cc\u0085\u00d7\u00beG|'Z\u00aeK\u0092i\u00bf\u0097\u009b\u00f3?\u00f5!'\u0018}\u0002\u009d\u00dd\u0014\u0091\u0094\u0015\u00d5Vk\u00d8P3\u00f4\u00eb\u00f1w^\u007f\u00d6\u00a8\u00d06";
                        var17_12 = "\u00eb\u00af\u009a\u00bd\u001d\u0090\u00b2|\u00e8\u00c6\u00d4|\u00e6\u00b0\u00e5\u0004\u0010\u00ca\u009aj\u0010\u00a3\u001eJD\u0096c\u0091\u00cd\u000e\u008eH\u009d\u0010\u00c8\u00de\u00f8\u00e1MF\u0019@6,C6\u00a5\u00b9\u001f\u00c0\u0010\u00ab\u00fePutHL\u00aeZQ\u008b\f\u0089\u00bb\u001c\u00b5\u0010\u008b\u0007\u00db/$\u0002y\u00b4\u0086\u00b5V)\u00f3x\u0084\u00aa(\u001d\u00995\u00c7\u00a5\n\u001dV\u00a7\u008b\u00fe\u0097\u00d4\u00be\u00a7\u0090#e\u00b4n\u0004$\u0000w\u0087\u00b8P\u00f0\u00a0Q\u0016m\u008f\u00dc\u00d0\u00ef5\u00cd\u0000\u00ed\u0018\u00ca2\u00c6\u00bb\u00cc\u0085\u00d7\u00beG|'Z\u00aeK\u0092i\u00bf\u0097\u009b\u00f3?\u00f5!'\u0018}\u0002\u009d\u00dd\u0014\u0091\u0094\u0015\u00d5Vk\u00d8P3\u00f4\u00eb\u00f1w^\u007f\u00d6\u00a8\u00d06".length();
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
                            var18_9[var16_10++] = Timer.b(var19_15).intern();
                            if ((var13_14 += var14_13) < var17_12) {
                                var14_13 = var15_11.charAt(var13_14);
                                ** continue;
                            }
                            var15_11 = "<[B\u00a0\u0015vC\u00ac \u0093\u00de\u00e6'\u0088\u0083K\u00ea\u00a7\u00a8{\u00c4\u00fa\u0088\u008f_\u00de\u00f1[\u0082J\u0093v\u00180xx`\u00a1\u00b8Ms\u00fc\u0004\u00ee\u0004u\u0087\u00a4\u00c9\u00d5(Y\u0089-E\\y";
                            var17_12 = "<[B\u00a0\u0015vC\u00ac \u0093\u00de\u00e6'\u0088\u0083K\u00ea\u00a7\u00a8{\u00c4\u00fa\u0088\u008f_\u00de\u00f1[\u0082J\u0093v\u00180xx`\u00a1\u00b8Ms\u00fc\u0004\u00ee\u0004u\u0087\u00a4\u00c9\u00d5(Y\u0089-E\\y".length();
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
                            var18_9[var16_10++] = Timer.b(var19_15).intern();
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
                Timer.c = var18_9;
                Timer.f = new String[10];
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
                var5_20 = "\u00f3\u001e\u0015\u00dd\u0012\u00f5\u00b9O\u000b\u00c9~G\u00fd\u00d3~+";
                var6_21 = "\u00f3\u001e\u0015\u00dd\u0012\u00f5\u00b9O\u000b\u00c9~G\u00fd\u00d3~+".length();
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
                    var5_20 = "5\u00b8\u00f6\u00c80J\u00f1l\u00f9\u00d6\u00ea\u000f\u00fcP\u00ab\u00d8";
                    var6_21 = "5\u00b8\u00f6\u00c80J\u00f1l\u00f9\u00d6\u00ea\u000f\u00fcP\u00ab\u00d8".length();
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
        var31_26 = new KProperty[3];
        3776276935292633064L ^ var20;
        8348810499138777555L ^ var20;
        var31_26[0] = Reflection.property1(new PropertyReference1Impl(Timer.class, "value", "getValue()F", 0));
        2096494803894992621L ^ var20;
        7887316408767139875L ^ var20;
        var31_26[1] = Reflection.property1(new PropertyReference1Impl(Timer.class, "timeOut", "getTimeOut()Z", 0));
        4891726312943650220L ^ var20;
        6111590628587866093L ^ var20;
        var31_26[WatermarkWidget] = Reflection.property1(new PropertyReference1Impl(Timer.class, "timeOutValue", "getTimeOutValue()I", 0));
        Timer.o = var31_26;
        Timer.z = new Timer((short)var28_4, var29_5, (short)var30_6);
        5860117269391906409L ^ var20;
        Timer.e = SettingFactory.g(Timer.z, "value", 1.0f, RangesKt.rangeTo(0.1f, 10.0f), null, null, (int)var0_18[WatermarkWidget], var24_2, null);
        1216149841702416682L ^ var20;
        Timer.d = SettingFactory.R(Timer.z, "timeout", false, null, null, (int)var0_18[1], var26_3, null);
        4547313795401026227L ^ var20;
        Timer.n = SettingFactory.o(Timer.z, "timeout-value", 1, new IntRange(1, (int)var0_18[0]), var22Fixall, null, (Function0<Boolean>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, f(), ()Ljava/lang/Boolean;)(), (int)var0_18[3], null);
        Timer.r = new ReflectionUtil84();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4C25;
        if (f[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Timer", exception);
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
            Timer.f[n11] = Timer.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Timer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Timer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Timer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

