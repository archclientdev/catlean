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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.event.events.render.BasicProjectionMatrixEvent;
import su.catlean.gofra.Flow;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn33;

public final class Aspect
extends ModuleBase {
    @NotNull
    public static final Aspect U;
    static final /* synthetic */ KProperty[] I;
    @NotNull
    private static final LambdaFn33 f;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private Aspect(int n10, char c10, int n11) {
        long l10 = ((long)n10 << 32 | (long)c10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x7C9D0BBCC80FL;
        long cfr_ignored_0 = 0x55DC2A26639C1226L ^ l10;
        super(l11, "aspect", CategoryRegistry.g(), null, 4, null);
    }

    public final float J(char c10, long l10) {
        float f10;
        block4: {
            boolean bl2;
            long l11;
            block6: {
                block5: {
                    l11 = ((long)c10 << 48 | l10 << 16 >>> 16) ^ b;
                    long l12 = l11 ^ 0x4DC2B1836F9EL;
                    int n10 = (int)(l12 >>> 48);
                    int n11 = (int)(l12 << 16 >>> 48);
                    int n12 = (int)(l12 << 32 >>> 32);
                    CallSite callSite = ReflectionInterop.a("A", (long)-7138303467302020296L, (long)l11);
                    try {
                        try {
                            f10 = ((Number)f.k((short)n10, this, I[0], (short)n11, n12)).floatValue();
                            if (ReflectionInterop.a("A", (long)-7163952398685791746L, (long)l11) != null) break block4;
                            if (callSite == false) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        bl2 = false;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                bl2 = true;
            }
            ReflectionInterop.a("A", (boolean)bl2, (long)-7082587551602743751L, (long)l11);
        }
        return f10;
    }

    public final void O(float f10, long a10) {
        long l10 = (a10 = b ^ a10) ^ 0x455BA3B6CDDBL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        CallSite callSite = ReflectionInterop.a("A", (long)-8164845664433731225L, (long)a10);
        try {
            f.P(this, n10, I[0], (short)n11, Float.valueOf(f10), (short)n12);
            if (callSite != false) {
                ReflectionInterop.a("A", (Object)new int[WatermarkWidget], (long)-8200783679939785333L, (long)a10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Flow
    private final void N(BasicProjectionMatrixEvent basicProjectionMatrixEvent) {
        long l10 = b ^ 0x3DD5E7A9B811L;
        long l11 = l10 ^ 0x42E77B1C2552L;
        int n10 = (int)(l11 >>> 48);
        long l12 = l11 << 16 >>> 16;
        basicProjectionMatrixEvent.setRatio(this.J((char)n10, l12));
        basicProjectionMatrixEvent.cancel();
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    Aspect.b = KeyCombiner.a(-2746608946502342069L, 3674560023635166045L, MethodHandles.lookup().lookupClass()).a(30186079895664L);
                    EnumHolder135 = var16 = Aspect.b ^ 2219266585851L;
                    Proxy = EnumHolder135 ^ 44281467987848L;
                    var18Fixall = (int)(Proxy >>> 32);
                    var19_2 = (int)(Proxy << 32 >>> 48);
                    var20_3 = (int)(Proxy << 48 >>> 48);
                    var21_4 = EnumHolder135 ^ 23419281909273L;
                    Aspect.e = new HashMap<K, V>(13);
                    var7_5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    ShaderManager = SecretKeyFactory.getInstance("DES");
                    Internal36 = new byte[8];
                    ReflectionUtil156 = Internal36;
                    Internal36[0] = (byte)(var16 >>> 56);
                    for (var8_6 = 1; var8_6 < 8; ++var8_6) {
                        ReflectionUtil156 = ReflectionUtil156;
                        ReflectionUtil156[var8_6] = (byte)(var16 << var8_6 * 8 >>> 56);
                    }
                    var7_5.init(WatermarkWidget, (Key)ShaderManager.generateSecret(new DESKeySpec(ReflectionUtil156)), new IvParameterSpec(new byte[8]));
                    var14_7 = new String[4];
                    var12_8 = 0;
                    var11_9 = "\u00d3\u00ce\u008dL\u0012\u0004\u00ad\u009b}\u00a8\u0091;\u00b2\u00cc\u009c.\u0010D\u008cr\u009c\u0007#:\u00f1p\u00a5{\u00b4\u00f6NA\u00bd";
                    var13_10 = "\u00d3\u00ce\u008dL\u0012\u0004\u00ad\u009b}\u00a8\u0091;\u00b2\u00cc\u009c.\u0010D\u008cr\u009c\u0007#:\u00f1p\u00a5{\u00b4\u00f6NA\u00bd".length();
                    var10_11 = 16;
                    var9_12 = -1;
lbl27:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder136 = ++var9_12;
                        EnumHolder137 = var11_9.substring(EnumHolder136, EnumHolder136 + var10_11);
                        ReflectionUtil157 = -1;
                        break block12;
                        break;
                    }
lbl32:
                    // 1 sources

                    while (true) {
                        var14_7[var12_8++] = Aspect.b(var15_13).intern();
                        if ((var9_12 += var10_11) < var13_10) {
                            var10_11 = var11_9.charAt(var9_12);
                            ** continue;
                        }
                        var11_9 = "\u009e>\u0084\u00ef\u00e0c\u00bb\u0006(Qt`\u00f4\u0087/r\u0018\u00d9z\u00a2\u00d3US\u0084\u00c8\u00e8Y;\u00134\u0000~\u00af\u00c3\u0091\u0099\u00fc\u0096\u00be\u0091(";
                        var13_10 = "\u009e>\u0084\u00ef\u00e0c\u00bb\u0006(Qt`\u00f4\u0087/r\u0018\u00d9z\u00a2\u00d3US\u0084\u00c8\u00e8Y;\u00134\u0000~\u00af\u00c3\u0091\u0099\u00fc\u0096\u00be\u0091(".length();
                        var10_11 = 16;
                        var9_12 = -1;
lbl41:
                        // WatermarkWidget sources

                        while (true) {
                            RenderUtil08 = ++var9_12;
                            EnumHolder137 = var11_9.substring(RenderUtil08, RenderUtil08 + var10_11);
                            ReflectionUtil157 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl46:
                    // 1 sources

                    while (true) {
                        var14_7[var12_8++] = Aspect.b(var15_13).intern();
                        if ((var9_12 += var10_11) < var13_10) {
                            var10_11 = var11_9.charAt(var9_12);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_13 = var7_5.doFinal(EnumHolder137.getBytes("ISO-8859-1"));
                switch (ReflectionUtil157) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl58:
                    // 1 sources

                    ** continue;
                }
            }
            Aspect.c = var14_7;
            Aspect.d = new String[4];
            var2_14 = Cipher.getInstance("DES/CBC/NoPadding");
            ItemUtil10 = SecretKeyFactory.getInstance("DES");
            v10 = new byte[8];
            v11 = v10;
            v10[0] = (byte)(var16 >>> 56);
            for (var3_15 = 1; var3_15 < 8; ++var3_15) {
                v11 = v11;
                v11[var3_15] = (byte)(var16 << var3_15 * 8 >>> 56);
            }
            break block14;
lbl72:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_14.init(WatermarkWidget, (Key)ItemUtil10.generateSecret(new DESKeySpec(v11)), new IvParameterSpec(new byte[8]));
        var4_17 = -4389381861518018050L;
        var6_18 = var2_14.doFinal(new byte[]{(byte)(var4_17 >>> 56), (byte)(var4_17 >>> 48), (byte)(var4_17 >>> 40), (byte)(var4_17 >>> 32), (byte)(var4_17 >>> 24), (byte)(var4_17 >>> 16), (byte)(var4_17 >>> 8), (byte)var4_17});
        ** while (true)
        var0_16 = ((long)var6_18[0] & 255L) << 56 | ((long)var6_18[1] & 255L) << 48 | ((long)var6_18[WatermarkWidget] & 255L) << 40 | ((long)var6_18[3] & 255L) << 32 | ((long)var6_18[4] & 255L) << 24 | ((long)var6_18[5] & 255L) << 16 | ((long)var6_18[6] & 255L) << 8 | (long)var6_18[7] & 255L;
        var23_19 = new KProperty[1];
        3421694806876921705L ^ var16;
        8689950422068054640L ^ var16;
        var23_19[0] = Reflection.mutableProperty1(new MutablePropertyReference1Impl(Aspect.class, "ratio", "getRatio()F", 0));
        Aspect.I = var23_19;
        Aspect.U = new Aspect(var18Fixall, (char)var19_2, var20_3);
        7968172637351707543L ^ var16;
        Aspect.f = SettingFactory.g(Aspect.U, "ratio", 1.0f, RangesKt.rangeTo(0.1f, 10.0f), null, null, (int)var0_16, var21_4, null);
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4588;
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
                throw new RuntimeException("su/catlean/Aspect", exception);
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
            Aspect.d[n11] = Aspect.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = Aspect.a(n10, l10);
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
            throw new RuntimeException("su/catlean/Aspect" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Aspect.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

