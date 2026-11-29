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
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.player.PlayerUpdateEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.Mc;
import su.catlean.EntityUtil28;
import su.catlean.ReflectionUtil165;
import su.catlean.BooleanSetting;

public final class TpsSync
extends ModuleBase {
    @NotNull
    public static final TpsSync v;
    static final /* synthetic */ KProperty[] R;
    @NotNull
    private static final BooleanSetting o;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long k;

    private TpsSync(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x50331A2332A6L;
        long cfr_ignored_0 = 0x19561FDF67F5374FL ^ l10;
        super(l11, "tps-sync", CategoryRegistry.m(), null, 4, null);
    }

    private final boolean P(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x40D2DFA671E3L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        return (Boolean)o.k((short)n10, this, R[0], (short)n11, n12);
    }

    private final void p(boolean bl2, long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x49E4D51C0A0EL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        o.P(this, n10, R[0], (short)n11, bl2, (short)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Flow
    private final void J(PlayerUpdateEvent var1Fixall) {
        block39: {
            block43: {
                block42: {
                    block41: {
                        block40: {
                            block38: {
                                block36: {
                                    block37: {
                                        EnumHolder135 = var2_2 = TpsSync.b ^ 96702119898267L;
                                        var4_3 = EnumHolder135 ^ 111772214575066L;
                                        var6_4 = EnumHolder135 ^ 28999065057494L;
                                        Proxy = EnumHolder135 ^ 78294935949065L;
                                        var8_5 = (int)(Proxy >>> 48);
                                        var9_6 = (int)(Proxy << 16 >>> 48);
                                        var10_7 = (int)(Proxy << 32 >>> 32);
                                        var11_8 = EnumHolder135 ^ 41582884679589L;
                                        var13_9 = "[Ljava.lang.String;@10fb4575";
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                cfr_temp_0 = EntityUtil28.o.V() - 18.0f;
                                                                ShaderManager = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                if (var13_9 == null) break block36;
                                                                if (ShaderManager >= 0) break block37;
                                                            }
                                                            catch (NumberFormatException Internal36) {
                                                                throw new NumberFormatException();
                                                            }
                                                            ShaderManager = Mc.f((long)var4_3).age;
                                                            if (var13_9 == null) break block36;
                                                        }
                                                        catch (NumberFormatException ReflectionUtil156) {
                                                            throw new NumberFormatException();
                                                        }
                                                        4047299594512123751L ^ var2_2;
                                                        if (ShaderManager <= 100) break block37;
                                                    }
                                                    catch (NumberFormatException EnumHolder136) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ShaderManager = (float)EntityUtil28.o.h(var6_4);
                                                    if (var13_9 == null) break block36;
                                                }
                                                catch (NumberFormatException EnumHolder137) {
                                                    throw new NumberFormatException();
                                                }
                                                if (ShaderManager != false) break block37;
                                            }
                                            catch (NumberFormatException ReflectionUtil157) {
                                                throw new NumberFormatException();
                                            }
                                            ReflectionUtil165.E.a(EntityUtil28.o.V() / 20.0f);
                                        }
                                        catch (NumberFormatException RenderUtil08) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    ShaderManager = (float)this.P(var11_8);
                                }
                                try {
                                    try {
                                        if (var13_9 == null) break block38;
                                        if (ShaderManager == false) break block39;
                                    }
                                    catch (NumberFormatException ItemUtil10) {
                                        throw new NumberFormatException();
                                    }
                                    ShaderManager = Mc.f((long)var4_3).age;
                                }
                                catch (NumberFormatException v10) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    if (var13_9 == null) break block40;
                                    6260578922190509108L ^ var2_2;
                                    if (ShaderManager <= 1200) break block39;
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                                cfr_tempFixall = EntityUtil28.o.v() - TpsSync.k;
                                ShaderManager = cfr_tempFixall == 0L ? 0 : (cfr_tempFixall < 0L ? -1 : 1);
                            }
                            catch (NumberFormatException v12) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                if (var13_9 == null) break block41;
                                if (ShaderManager <= 0) break block39;
                            }
                            catch (NumberFormatException v13) {
                                throw new NumberFormatException();
                            }
                            ShaderManager = (float)Mc.H((short)var8_5, (short)var9_6, var10_7).isInSingleplayer();
                        }
                        catch (NumberFormatException v14) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            if (var13_9 == null) break block42;
                            if (ShaderManager != false) break block39;
                        }
                        catch (NumberFormatException v15) {
                            throw new NumberFormatException();
                        }
                        ShaderManager = (float)Mc.f(var4_3).isOnGround();
                    }
                    catch (NumberFormatException v16) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    try {
                        if (var13_9 == null) break block43;
                        if (ShaderManager == false) {
                        }
                        ** GOTO lbl154
                    }
                    catch (NumberFormatException v17) {
                        throw new NumberFormatException();
                    }
                    ShaderManager = (float)Mc.f(var4_3).isGliding();
                }
                catch (NumberFormatException v18) {
                    throw new NumberFormatException();
                }
            }
            try {
                if (ShaderManager == false) break block39;
lbl154:
                // WatermarkWidget sources

                var1Fixall.cancel();
            }
            catch (NumberFormatException v19) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block19: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            TpsSync.b = KeyCombiner.a(4028695892042717238L, 6397263168728326539L, MethodHandles.lookup().lookupClass()).a(104765523263464L);
                            EnumHolder135 = var25 = TpsSync.b ^ 107531230333739L;
                            var27Fixall = EnumHolder135 ^ 120534440131264L;
                            var29_2 = EnumHolder135 ^ 113387722072817L;
                            TpsSync.e = new HashMap<K, V>(13);
                            var16_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            Proxy = SecretKeyFactory.getInstance("DES");
                            ShaderManager = new byte[8];
                            Internal36 = ShaderManager;
                            ShaderManager[0] = (byte)(var25 >>> 56);
                            for (var17_4 = 1; var17_4 < 8; ++var17_4) {
                                Internal36 = Internal36;
                                Internal36[var17_4] = (byte)(var25 << var17_4 * 8 >>> 56);
                            }
                            var16_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                            var23_5 = new String[4];
                            var21_6 = 0;
                            var20_7 = "\u0090\u00b3!z[\u001aha\u0002\u00ae\u00c7\u0085\u00d8\u00f2\u00a5\b\u000e0\u0096U\u00e8\u00f5rm\u00a9>\u00af\u0087\u008eSW\u008e(\u00b3%%\u0010\u0099\u008b,\u00e3\u00a3\"w=R'i\u0019.$WatermarkWidget;gJt\u00f4\u0006\u00b1w\u00e8\u00b0\u00cdc/\\\u0088\u001a\u00b8\f\u00fc}\"";
                            var22_8 = "\u0090\u00b3!z[\u001aha\u0002\u00ae\u00c7\u0085\u00d8\u00f2\u00a5\b\u000e0\u0096U\u00e8\u00f5rm\u00a9>\u00af\u0087\u008eSW\u008e(\u00b3%%\u0010\u0099\u008b,\u00e3\u00a3\"w=R'i\u0019.$WatermarkWidget;gJt\u00f4\u0006\u00b1w\u00e8\u00b0\u00cdc/\\\u0088\u001a\u00b8\f\u00fc}\"".length();
                            var19_9 = 32;
                            var18_10 = -1;
lbl23:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil156 = ++var18_10;
                                EnumHolder136 = var20_7.substring(ReflectionUtil156, ReflectionUtil156 + var19_9);
                                EnumHolder137 = -1;
                                break block15;
                                break;
                            }
lbl28:
                            // 1 sources

                            while (true) {
                                var23_5[var21_6++] = TpsSync.b(var24_11).intern();
                                if ((var18_10 += var19_9) < var22_8) {
                                    var19_9 = var20_7.charAt(var18_10);
                                    ** continue;
                                }
                                var20_7 = "\u00fci\u00bf\u0083\u00bdA\u000f\u00cck\u00fb1i\u001e\t;\u00e6\u0013\u00f3\u00a1\u0080\u00d6y|R\u00aa4P\u0003\u00f05(\u00d5\u0018\u00b3\u007fM\u00c1\u00b6\u00a82\u00b8g?Y~Xi\u00c8\u0096V \u0086\u00d0x\u00b4]\u00f6";
                                var22_8 = "\u00fci\u00bf\u0083\u00bdA\u000f\u00cck\u00fb1i\u001e\t;\u00e6\u0013\u00f3\u00a1\u0080\u00d6y|R\u00aa4P\u0003\u00f05(\u00d5\u0018\u00b3\u007fM\u00c1\u00b6\u00a82\u00b8g?Y~Xi\u00c8\u0096V \u0086\u00d0x\u00b4]\u00f6".length();
                                var19_9 = 32;
                                var18_10 = -1;
lbl37:
                                // WatermarkWidget sources

                                while (true) {
                                    ReflectionUtil157 = ++var18_10;
                                    EnumHolder136 = var20_7.substring(ReflectionUtil157, ReflectionUtil157 + var19_9);
                                    EnumHolder137 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl42:
                            // 1 sources

                            while (true) {
                                var23_5[var21_6++] = TpsSync.b(var24_11).intern();
                                if ((var18_10 += var19_9) < var22_8) {
                                    var19_9 = var20_7.charAt(var18_10);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var24_11 = var16_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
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
                    TpsSync.c = var23_5;
                    TpsSync.d = new String[4];
                    TpsSync.i = new HashMap<K, V>(13);
                    var5_12 = Cipher.getInstance("DES/CBC/NoPadding");
                    RenderUtil08 = SecretKeyFactory.getInstance("DES");
                    ItemUtil10 = new byte[8];
                    v10 = ItemUtil10;
                    ItemUtil10[0] = (byte)(var25 >>> 56);
                    for (var6_13 = 1; var6_13 < 8; ++var6_13) {
                        v10 = v10;
                        v10[var6_13] = (byte)(var25 << var6_13 * 8 >>> 56);
                    }
                    var5_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                    var11_14 = new long[3];
                    var8_15 = 0;
                    var9_16 = "/\u0013\u00cbT\u00ad\u001b\u009be\u0006\u00df\u00aaD\u00d0N\u00d3\u00d4zx\u00b1\u00e66\u001c\u00a1p";
                    var10_17 = "/\u0013\u00cbT\u00ad\u001b\u009be\u0006\u00df\u00aaD\u00d0N\u00d3\u00d4zx\u00b1\u00e66\u001c\u00a1p".length();
                    var7_18 = 0;
                    while (true) {
                        break block17;
                        break;
                    }
lbl76:
                    // 1 sources

                    while (true) {
                        var11_14[v11] = ((long)var15_21[0] & 255L) << 56 | ((long)var15_21[1] & 255L) << 48 | ((long)var15_21[WatermarkWidget] & 255L) << 40 | ((long)var15_21[3] & 255L) << 32 | ((long)var15_21[4] & 255L) << 24 | ((long)var15_21[5] & 255L) << 16 | ((long)var15_21[6] & 255L) << 8 | (long)var15_21[7] & 255L;
                        if (var7_18 < var10_17) ** continue;
                        break block18;
                        break;
                    }
                }
                var12_19 = var9_16.substring(var7_18, var7_18 += 8).getBytes("ISO-8859-1");
                v11 = var8_15++;
                var13_20 = ((long)var12_19[0] & 255L) << 56 | ((long)var12_19[1] & 255L) << 48 | ((long)var12_19[WatermarkWidget] & 255L) << 40 | ((long)var12_19[3] & 255L) << 32 | ((long)var12_19[4] & 255L) << 24 | ((long)var12_19[5] & 255L) << 16 | ((long)var12_19[6] & 255L) << 8 | (long)var12_19[7] & 255L;
                var15_21 = var5_12.doFinal(new byte[]{(byte)(var13_20 >>> 56), (byte)(var13_20 >>> 48), (byte)(var13_20 >>> 40), (byte)(var13_20 >>> 32), (byte)(var13_20 >>> 24), (byte)(var13_20 >>> 16), (byte)(var13_20 >>> 8), (byte)var13_20});
                ** while (true)
            }
            TpsSync.f = var11_14;
            TpsSync.g = new Integer[3];
            var0_22 = Cipher.getInstance("DES/CBC/NoPadding");
            v12 = SecretKeyFactory.getInstance("DES");
            v13 = new byte[8];
            v14 = v13;
            v13[0] = (byte)(var25 >>> 56);
            for (var1_23 = 1; var1_23 < 8; ++var1_23) {
                v14 = v14;
                v14[var1_23] = (byte)(var25 << var1_23 * 8 >>> 56);
            }
            break block19;
lbl102:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_22.init(WatermarkWidget, (Key)v12.generateSecret(new DESKeySpec(v14)), new IvParameterSpec(new byte[8]));
        var2_24 = 4806679534398386252L;
        var4_25 = var0_22.doFinal(new byte[]{(byte)(var2_24 >>> 56), (byte)(var2_24 >>> 48), (byte)(var2_24 >>> 40), (byte)(var2_24 >>> 32), (byte)(var2_24 >>> 24), (byte)(var2_24 >>> 16), (byte)(var2_24 >>> 8), (byte)var2_24});
        ** while (true)
        TpsSync.k = ((long)var4_25[0] & 255L) << 56 | ((long)var4_25[1] & 255L) << 48 | ((long)var4_25[WatermarkWidget] & 255L) << 40 | ((long)var4_25[3] & 255L) << 32 | ((long)var4_25[4] & 255L) << 24 | ((long)var4_25[5] & 255L) << 16 | ((long)var4_25[6] & 255L) << 8 | (long)var4_25[7] & 255L;
        var31_26 = new KProperty[1];
        4899264450952419543L ^ var25;
        1603445871387870468L ^ var25;
        var31_26[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(TpsSync.class, "protection", "getProtection()Z", 0));
        TpsSync.R = var31_26;
        TpsSync.v = new TpsSync(var29_2);
        7117032605242929449L ^ var25;
        4921756670728598702L ^ var25;
        TpsSync.o = SettingFactory.R(TpsSync.v, "kick-protection", true, null, null, 12, var27Fixall, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x690C;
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
                throw new RuntimeException("su/catlean/TpsSync", exception);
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
            TpsSync.d[n11] = TpsSync.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = TpsSync.a(n10, l10);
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
            throw new RuntimeException("su/catlean/TpsSync" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6D76;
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
                throw new RuntimeException("su/catlean/TpsSync", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            TpsSync.g[n11] = n12;
        }
        return g[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = TpsSync.b(n10, l10);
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
            throw new RuntimeException("su/catlean/TpsSync" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TpsSync.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TpsSync.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

