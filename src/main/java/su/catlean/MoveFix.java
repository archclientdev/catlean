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
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.EnumHolder07;
import su.catlean.ModuleApi;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.CategoryRegistry;
import su.catlean.SettingFactory;
import su.catlean.ReflectionInterop;
import su.catlean.LambdaFn41;

public final class MoveFix
extends ModuleBase {
    @NotNull
    public static final MoveFix J;
    static final KProperty[] X;
    @NotNull
    private static final LambdaFn41 r;
    private static ModuleBase[] N;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private MoveFix(long l10) {
        long l11 = (l10 = b ^ l10) ^ 0x5888E785A763L;
        long cfr_ignored_0 = 0x374C3FDA01927D1CL ^ l10;
        super(l11, "move-fix", CategoryRegistry.E(), null, 4, null);
    }

    @NotNull
    public final EnumHolder07 s(short s10, int n10, short s11) {
        EnumHolder07 aPhaseWidget;
        long l10 = ((long)s10 << 48 | (long)n10 << 32 >>> 16 | (long)s11 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x508EB80E5A7EL;
        int n11 = (int)(l11 >>> 48);
        int n12 = (int)(l11 << 16 >>> 48);
        int n13 = (int)(l11 << 32 >>> 32);
        CallSite callSite = ReflectionInterop.a("A", (long)-6223675928070782633L, (long)l10);
        try {
            aPhaseWidget = (EnumHolder07)((Object)r.k((short)n11, this, X[0], (short)n12, n13));
            if (callSite == null) {
                ReflectionInterop.a("A", (Object)new int[4], (long)-6228503518158820812L, (long)l10);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        return aPhaseWidget;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    MoveFix.b = KeyCombiner.a(3221232455408464628L, 1173653512037758157L, MethodHandles.lookup().lookupClass()).a(187930709506782L);
                    EnumHolder135 = var16 = MoveFix.b ^ 61727256721424L;
                    var18Fixall = EnumHolder135 ^ 59874809414671L;
                    var20_2 = EnumHolder135 ^ 16975859896159L;
                    MoveFix.e = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", (Object)new ModuleBase[4], (long)2947029476883443706L, (long)var16);
                    var7_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    Proxy = SecretKeyFactory.getInstance("DES");
                    ShaderManager = new byte[8];
                    Internal36 = ShaderManager;
                    ShaderManager[0] = (byte)(var16 >>> 56);
                    for (var8_4 = 1; var8_4 < 8; ++var8_4) {
                        Internal36 = Internal36;
                        Internal36[var8_4] = (byte)(var16 << var8_4 * 8 >>> 56);
                    }
                    var7_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                    var14_5 = new String[4];
                    var12_6 = 0;
                    var11_7 = "\u00f0\u00fe\u00e6e.\u0083@\n\u0093\u0006\u00b7\u0006\f\u0089j\u00ef\u009ch~\u00c3\u00d1\f\r\u00e6zC\u009ev\u00da\u0088\u00bfm\u0010,\u0004\"\u00daz\u001a\u00e6\u0090\u00d62:d\u00c3\u00d0\u0082\u0015";
                    var13_8 = "\u00f0\u00fe\u00e6e.\u0083@\n\u0093\u0006\u00b7\u0006\f\u0089j\u00ef\u009ch~\u00c3\u00d1\f\r\u00e6zC\u009ev\u00da\u0088\u00bfm\u0010,\u0004\"\u00daz\u001a\u00e6\u0090\u00d62:d\u00c3\u00d0\u0082\u0015".length();
                    var10_9 = 32;
                    var9_10 = -1;
lbl24:
                    // WatermarkWidget sources

                    while (true) {
                        ReflectionUtil156 = ++var9_10;
                        EnumHolder136 = var11_7.substring(ReflectionUtil156, ReflectionUtil156 + var10_9);
                        EnumHolder137 = -1;
                        break block12;
                        break;
                    }
lbl29:
                    // 1 sources

                    while (true) {
                        var14_5[var12_6++] = MoveFix.b(var15_11).intern();
                        if ((var9_10 += var10_9) < var13_8) {
                            var10_9 = var11_7.charAt(var9_10);
                            ** continue;
                        }
                        var11_7 = "\u00dc\u00c2uv\u00f6\u00a5g+v\u00d6\u00a3~\u00a8\u0002\u00c6\u00ff1\u0097\u00fc ?\u00c6\u00d4\u00f6\n\u0093.\u0092\u0098\u00f2~\u0002\u009d\u00efk\u00bf\u008cH\u00d3\u00b6\u00c1\u00ae\u001c\u0005\u00d9r\u00ec\u0088\u0010$s\u00a9DL\u00f6\u00d2\\*\u00e7\u00c2\u00c5t\u00a9\u0089Y";
                        var13_8 = "\u00dc\u00c2uv\u00f6\u00a5g+v\u00d6\u00a3~\u00a8\u0002\u00c6\u00ff1\u0097\u00fc ?\u00c6\u00d4\u00f6\n\u0093.\u0092\u0098\u00f2~\u0002\u009d\u00efk\u00bf\u008cH\u00d3\u00b6\u00c1\u00ae\u001c\u0005\u00d9r\u00ec\u0088\u0010$s\u00a9DL\u00f6\u00d2\\*\u00e7\u00c2\u00c5t\u00a9\u0089Y".length();
                        var10_9 = 48;
                        var9_10 = -1;
lbl38:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil157 = ++var9_10;
                            EnumHolder136 = var11_7.substring(ReflectionUtil157, ReflectionUtil157 + var10_9);
                            EnumHolder137 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl43:
                    // 1 sources

                    while (true) {
                        var14_5[var12_6++] = MoveFix.b(var15_11).intern();
                        if ((var9_10 += var10_9) < var13_8) {
                            var10_9 = var11_7.charAt(var9_10);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_11 = var7_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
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
            MoveFix.c = var14_5;
            MoveFix.d = new String[4];
            var2_12 = Cipher.getInstance("DES/CBC/NoPadding");
            RenderUtil08 = SecretKeyFactory.getInstance("DES");
            ItemUtil10 = new byte[8];
            v10 = ItemUtil10;
            ItemUtil10[0] = (byte)(var16 >>> 56);
            for (var3_13 = 1; var3_13 < 8; ++var3_13) {
                v10 = v10;
                v10[var3_13] = (byte)(var16 << var3_13 * 8 >>> 56);
            }
            break block14;
lbl69:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var2_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
        var4_15 = 3026326596424043419L;
        var6_16 = var2_12.doFinal(new byte[]{(byte)(var4_15 >>> 56), (byte)(var4_15 >>> 48), (byte)(var4_15 >>> 40), (byte)(var4_15 >>> 32), (byte)(var4_15 >>> 24), (byte)(var4_15 >>> 16), (byte)(var4_15 >>> 8), (byte)var4_15});
        ** while (true)
        var0_14 = ((long)var6_16[0] & 255L) << 56 | ((long)var6_16[1] & 255L) << 48 | ((long)var6_16[WatermarkWidget] & 255L) << 40 | ((long)var6_16[3] & 255L) << 32 | ((long)var6_16[4] & 255L) << 24 | ((long)var6_16[5] & 255L) << 16 | ((long)var6_16[6] & 255L) << 8 | (long)var6_16[7] & 255L;
        var22_17 = new KProperty[1];
        5458936121450717073L ^ var16;
        5147543386804856813L ^ var16;
        var22_17[0] = Reflection.property1(new PropertyReference1Impl(MoveFix.class, "mode", "getMode()Lsu/catlean/EnumHolder07;", 0));
        MoveFix.X = var22_17;
        MoveFix.J = new MoveFix(var18Fixall);
        2974067189630526062L ^ var16;
        MoveFix.r = SettingFactory.M((ModuleApi)MoveFix.J, "mode", EnumHolder07.FREE, null, null, (int)var0_14, null, var20_2);
    }

    public static void b(ModuleBase[] k9Array) {
        N = k9Array;
    }

    public static ModuleBase[] C() {
        return N;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7C24;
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
                throw new RuntimeException("su/catlean/MoveFix", exception);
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
            MoveFix.d[n11] = MoveFix.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = MoveFix.a(n10, l10);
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
            throw new RuntimeException("su/catlean/MoveFix" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MoveFix.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

