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
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import su.catlean.MovementEngine;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class ReflectionUtil140 {
    @NotNull
    public static final ReflectionUtil140 j;
    @NotNull
    private static final Float[] r;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private ReflectionUtil140() {
    }

    @NotNull
    public final Float[] o() {
        return r;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final boolean m(short a, @NotNull Vec3d pos, short a, int a, @NotNull Vec3d interactVec) {
        block26: {
            EnumHolder135 = var6_6 = ((long)a << 48 | (long)a << 48 >>> 16 | (long)a << 32 >>> 32) ^ ReflectionUtil140.a;
            var8_7 = EnumHolder135 ^ 49106828995187L;
            var10_8 = EnumHolder135 ^ 102809724308147L;
            Intrinsics.checkNotNullParameter(pos, (String)ReflectionUtil140.a("d", (int)20982, (long)(6286529007879453300L ^ var6_6)));
            Intrinsics.checkNotNullParameter(interactVec, (String)ReflectionUtil140.a("d", (int)2031, (long)(1026506452392914024L ^ var6_6)));
            var13_9 = new Box(pos.subtract(1.0, 0.0, 1.0), pos.add(1.0, WatermarkWidget.0, 1.0));
            Proxy = ReflectionInterop.a("A", (long)2978381930150095056L, (long)var6_6);
            var14_10 = Mc.f(var8_7).getEntityInteractionRange();
            var26_11 = 0.0;
            var26_11 = 1.7976931348623157E308;
            ShaderManager = interactVec.subtract(Mc.f(var8_7).getEyePos()).normalize().multiply(var14_10);
            Intrinsics.checkNotNullExpressionValue(ShaderManager, (String)ReflectionUtil140.a("d", (int)6782, (long)(6663832026079080958L ^ var6_6)));
            var16_12 = ShaderManager;
            var17_13 = MovementEngine.ReflectionUtil155.a(var10_8);
            var18_14 = ReflectionUtil140.r;
            var12_15 = Proxy;
            var19_16 = 0;
            var20_17 = var18_14.length;
            while (var19_16 < var20_17) {
                block23: {
                    block24: {
                        block25: {
                            block21: {
                                block22: {
                                    block19: {
                                        var21_18 = var18_14[var19_16].floatValue();
                                        Intrinsics.checkNotNullExpressionValue(var17_13.add(0.0, (double)var21_18, 0.0), (String)ReflectionUtil140.a("d", (int)20371, (long)(8018481745976812560L ^ var6_6)));
                                        Intrinsics.checkNotNullExpressionValue(var22_19.add(var16_12), (String)ReflectionUtil140.a("d", (int)14717, (long)(2231137143887696636L ^ var6_6)));
                                        try {
                                            block20: {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                Internal36 = (int)var13_9.contains(var23_20);
                                                                ReflectionUtil156 = var12_15;
                                                                if (a >= 0) {
                                                                    if (ReflectionUtil156 != false) break block18;
                                                                    if (var12_15 != false) break block19;
                                                                }
                                                                ** GOTO lbl100
                                                            }
                                                            catch (NumberFormatException EnumHolder136) {
                                                                throw new NumberFormatException();
                                                            }
                                                            if (a <= 0) break block19;
                                                            if (Internal36 != 0) break block20;
                                                        }
                                                        catch (NumberFormatException EnumHolder137) {
                                                            throw new NumberFormatException();
                                                        }
                                                        ReflectionUtil157 = var13_9;
                                                        RenderUtil08 = var22_19;
                                                        if (var12_15 != false) break block21;
                                                    }
                                                    catch (NumberFormatException ItemUtil10) {
                                                        throw new NumberFormatException();
                                                    }
                                                    if (!ReflectionUtil157.contains(RenderUtil08)) break block22;
                                                }
                                                catch (NumberFormatException v10) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            v11 = true;
                                        }
                                        catch (NumberFormatException v12) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    return v11;
                                }
                                ReflectionUtil157 = var13_9;
                                RenderUtil08 = var22_19;
                            }
                            var24_21 = ReflectionUtil157.raycast(RenderUtil08, var23_20);
                            var25_22 = false;
                            try {
                                v13 = var12_15;
                                if (a < 0) break block23;
                                if (v13 != false) break block24;
                                if (!var24_21.isPresent()) break block25;
                            }
                            catch (NumberFormatException v14) {
                                throw new NumberFormatException();
                            }
                            var26_11 = Math.min(var26_11, var22_19.squaredDistanceTo((Vec3d)var24_21.get()));
                        }
                        ++var19_16;
                    }
                    v13 = var12_15;
                }
                if (v13 == false) continue;
            }
            if (a >= 0) {
                block18: {
                    cfr_temp_0 = var26_11 - var14_10 * var14_10;
                    Internal36 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                }
                try {
                    ReflectionUtil156 = var12_15;
lbl100:
                    // WatermarkWidget sources

                    if (ReflectionUtil156 != false) break block26;
                    if (Internal36 > 0) ** break block27
                }
                catch (NumberFormatException v15) {
                    throw new NumberFormatException();
                }
                Internal36 = 1;
            } else {
                Internal36 = 0;
            }
        }
        return (boolean)Internal36;
    }

    public static boolean K(ReflectionUtil140 su2, Vec3d vec3d, Vec3d vec3d2, int n10, long l10, Object object) {
        boolean bl2;
        block2: {
            int n11;
            int n12;
            int n13;
            block3: {
                long l11 = (l10 = a ^ l10) ^ 0x6D8C32B0F861L;
                n13 = (int)(l11 >>> 48);
                n12 = (int)(l11 << 16 >>> 48);
                n11 = (int)(l11 << 32 >>> 32);
                CallSite callSite = ReflectionInterop.a("A", (long)-8669354487474928075L, (long)l10);
                try {
                    bl2 = n10 & WatermarkWidget;
                    if (callSite != false) break block2;
                    if (!bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                vec3d2 = vec3d;
            }
            bl2 = su2.m((short)n13, vec3d, (short)n12, n11, vec3d2);
        }
        return bl2;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                ReflectionUtil140.a = KeyCombiner.a(1549009486998625793L, 3370790861942542853L, MethodHandles.lookup().lookupClass()).a(108679712626789L);
                ReflectionUtil140.d = new HashMap<K, V>(13);
                var0 = ReflectionUtil140.a ^ 126667857579074L;
                var2Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[5];
                var7_4 = 0;
                var6_5 = "\u00c9\u00c0\u00f7\u001b\u009cC\u00f1\u0089\u000ejc\u00c5\u00b0\u00a8V\u00a1\u00e1\u00fa\u0084\u00f6't\u00ddtL\u0086\u00ed\u0093\u00bd\u000e[\u0003\u0010/\u00b9\u0092\u00ab\u00d7n$\u00ac\t\u00d11\u00b5H\r\u009f\u00e9\u001889\f\u00db\u001f\u00c1\r\u00c3H2?\f \u00b7\u0004\u00bc\u00d6W\u00e9\u00af\u00a3\u00d75:";
                var8_6 = "\u00c9\u00c0\u00f7\u001b\u009cC\u00f1\u0089\u000ejc\u00c5\u00b0\u00a8V\u00a1\u00e1\u00fa\u0084\u00f6't\u00ddtL\u0086\u00ed\u0093\u00bd\u000e[\u0003\u0010/\u00b9\u0092\u00ab\u00d7n$\u00ac\t\u00d11\u00b5H\r\u009f\u00e9\u001889\f\u00db\u001f\u00c1\r\u00c3H2?\f \u00b7\u0004\u00bc\u00d6W\u00e9\u00af\u00a3\u00d75:".length();
                var5_7 = 32;
                var4_8 = -1;
lbl20:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var4_8;
                    ReflectionUtil156 = var6_5.substring(Internal36, Internal36 + var5_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ReflectionUtil140.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0011_\u00fd\u0004\u0080{!\u008b\u00b1\u00da\u00a0\u00ec\u00de|R\u001d\u0085`\u00c9\\ \u0086\u00ac\u00fd !fD\u00f1\u008a\u0011\u00b5.;\u009eS\u00984j\u00eeH\\\u0095d\u00fa\u00c4\u00c2\u00f6MqXl\u00e4\u00ad\u00fc\u00ecU";
                    var8_6 = "\u0011_\u00fd\u0004\u0080{!\u008b\u00b1\u00da\u00a0\u00ec\u00de|R\u001d\u0085`\u00c9\\ \u0086\u00ac\u00fd !fD\u00f1\u008a\u0011\u00b5.;\u009eS\u00984j\u00eeH\\\u0095d\u00fa\u00c4\u00c2\u00f6MqXl\u00e4\u00ad\u00fc\u00ecU".length();
                    var5_7 = 24;
                    var4_8 = -1;
lbl34:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var4_8;
                        ReflectionUtil156 = var6_5.substring(EnumHolder137, EnumHolder137 + var5_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = ReflectionUtil140.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
            switch (EnumHolder136) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl51:
                // 1 sources

                ** continue;
            }
        }
        ReflectionUtil140.b = var9_3;
        ReflectionUtil140.c = new String[5];
        ReflectionUtil140.j = new ReflectionUtil140();
        var11_10 = new Float[]{Float.valueOf(1.62f), Float.valueOf(0.4f)};
        ReflectionUtil140.r = var11_10;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String a(byte[] byArray) {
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3FA;
        if (c[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ReflectionUtil140", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = b[n11].getBytes("ISO-8859-1");
            ReflectionUtil140.c[n11] = ReflectionUtil140.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ReflectionUtil140.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ReflectionUtil140" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ReflectionUtil140.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

