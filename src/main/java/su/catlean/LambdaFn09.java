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

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.BlockRenderData;
import su.catlean.KeyCombiner;
import su.catlean.EnumHolder104;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.EnumHolder143;

public final class LambdaFn09 {
    @NotNull
    public static final LambdaFn09 A;
    @NotNull
    private static final Map D;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private LambdaFn09() {
    }

    @NotNull
    public final Map w() {
        return D;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public final void g(long a, @NotNull MatrixStack matrixStack) {
        block14: {
            var4_3 = (a = LambdaFn09.a ^ a) ^ 44577718271262L;
            EnumHolder135 = ReflectionInterop.a("A", (long)-3884822433090962679L, (long)a);
            Intrinsics.checkNotNullParameter(matrixStack, (String)LambdaFn09.a("q", (int)12401, (long)(6511712919895747816L ^ a)));
            var7_4 = LambdaFn09.D;
            var8_5 = false;
            var9_6 = var7_4.entrySet().iterator();
            var6_7 = EnumHolder135;
            while (var9_6.hasNext()) {
                block17: {
                    block16: {
                        block15: {
                            var11_9 = var10_8 = var9_6.next();
                            var12_10 = false;
                            var13_11 = (BlockRenderData)var11_9.getKey();
                            var14_12 = ((Number)var11_9.getValue()).longValue();
                            try {
                                try {
                                    try {
                                        Proxy = var6_7;
                                        if (a > 0L) {
                                            if (Proxy != null) break block14;
                                            Proxy = var6_7;
                                        }
                                        if (a >= 0L) {
                                            if (Proxy != null) break block15;
                                        }
                                        ** GOTO lbl47
                                    }
                                    catch (NumberFormatException ShaderManager) {
                                        throw new NumberFormatException();
                                    }
                                    if (a <= 0L) break block16;
                                    if ((float)(Mc.Z() - var14_12) > 300.0f) {
                                    }
                                    ** GOTO lbl49
                                }
                                catch (NumberFormatException Internal36) {
                                    throw new NumberFormatException();
                                }
                                LambdaFn09.D.remove(var13_11);
                            }
                            catch (NumberFormatException ReflectionUtil156) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            Proxy = var6_7;
lbl47:
                            // WatermarkWidget sources

                            if (a < 0L) break block17;
                            if (Proxy == null) break block16;
lbl49:
                            // WatermarkWidget sources

                            var13_11.I(Mc.Z() - var14_12, matrixStack, var4_3);
                        }
                        catch (NumberFormatException EnumHolder136) {
                            throw new NumberFormatException();
                        }
                    }
                    Proxy = var6_7;
                }
                if (Proxy == null) continue;
                break;
            }
            if (a > 0L) {
                // empty if block
            }
        }
    }

    public final void u(@NotNull BlockPos pos, @NotNull Color lineColor, @NotNull Color fillColor, long a10, @NotNull EnumHolder104 animationMode, @NotNull EnumHolder143 renderMode) {
        block4: {
            Object object;
            long l10;
            block5: {
                l10 = (a10 = a ^ a10) ^ 0x15DE003CD91EL;
                Intrinsics.checkNotNullParameter(pos, (String)((Object)LambdaFn09.a("q", (int)19471, (long)(0x26B6FBA6D844E2D3L ^ a10))));
                Intrinsics.checkNotNullParameter(lineColor, (String)((Object)LambdaFn09.a("q", (int)641, (long)(0x5EF0C83771C1AC5CL ^ a10))));
                CallSite callSite = ReflectionInterop.a("A", (long)8670604472198187339L, (long)a10);
                Intrinsics.checkNotNullParameter(fillColor, (String)((Object)LambdaFn09.a("q", (int)4575, (long)(0x583CAE01E10EBF07L ^ a10))));
                Intrinsics.checkNotNullParameter((Object)animationMode, (String)((Object)LambdaFn09.a("q", (int)15806, (long)(0x62E99EFA91D79360L ^ a10))));
                Intrinsics.checkNotNullParameter((Object)renderMode, (String)((Object)LambdaFn09.a("q", (int)10688, (long)(0x2694048DDE24071FL ^ a10))));
                CallSite callSite2 = callSite;
                try {
                    try {
                        object = renderMode;
                        if (callSite2 != null) break block4;
                        if (object != EnumHolder143.NONE) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            object = D.put(new BlockRenderData(pos, lineColor, fillColor, animationMode, renderMode, l10), Mc.Z());
        }
    }

    public final boolean O(@NotNull BlockPos pos, long a10, short a11) {
        long l10 = (a10 << 16 | (long)a11 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(pos, (String)((Object)LambdaFn09.a("q", (int)29925, (long)(0x7AE19D2B3F86E3EL ^ l10))));
        return D.keySet().stream().anyMatch(arg_0 -> LambdaFn09.a(arg_0 -> LambdaFn09.c(pos, arg_0), arg_0));
    }

    private static final boolean c(BlockPos blockPos, BlockRenderData hm2) {
        return Intrinsics.areEqual(hm2.p(), blockPos);
    }

    private static final boolean a(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                LambdaFn09.a = KeyCombiner.a(5725783215491266187L, 7587853716793087687L, MethodHandles.lookup().lookupClass()).a(114156467870712L);
                LambdaFn09.d = new HashMap<K, V>(13);
                var0 = LambdaFn09.a ^ 110885628677585L;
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
                var9_3 = new String[7];
                var7_4 = 0;
                var6_5 = "\u00b5\u00b6+\"\u0000\u00de7&6\u009ae|}\u0001\nm\u00cf\u00d8\u009a\u009c\u00cf\u00e5\u00a1ko:\u00b8\u000e@,\u00edY\u0018u\u00abR\u0002\u00b8\u00e0\u00f7l\u00d0s\u00ban\u00dc\u00fcU\u00af\u00bbS\n\u00b4?j\u00b4\u00be\u00103\u0007\u00ee=z\u001bsJ\u00d3ty\u0081\u00bb_hw \u00a0A\u0005\u00d0\u00f1\u00c1\u00ee\u00be\u00e3\u00af\u0090\u00a3\u00f4\u0010\u00a2\u00b0\u0011w1\u0080\u00f4\u00ca3\u0082\u0014{\u0002\u00c9\u00e1\u008f}[\u0010}\u00b5_\u00ba\u00ae\u00f7\u00e0\u00c9\u0001\u00e1$\b\u00ff\u00d1G\u0083";
                var8_6 = "\u00b5\u00b6+\"\u0000\u00de7&6\u009ae|}\u0001\nm\u00cf\u00d8\u009a\u009c\u00cf\u00e5\u00a1ko:\u00b8\u000e@,\u00edY\u0018u\u00abR\u0002\u00b8\u00e0\u00f7l\u00d0s\u00ban\u00dc\u00fcU\u00af\u00bbS\n\u00b4?j\u00b4\u00be\u00103\u0007\u00ee=z\u001bsJ\u00d3ty\u0081\u00bb_hw \u00a0A\u0005\u00d0\u00f1\u00c1\u00ee\u00be\u00e3\u00af\u0090\u00a3\u00f4\u0010\u00a2\u00b0\u0011w1\u0080\u00f4\u00ca3\u0082\u0014{\u0002\u00c9\u00e1\u008f}[\u0010}\u00b5_\u00ba\u00ae\u00f7\u00e0\u00c9\u0001\u00e1$\b\u00ff\u00d1G\u0083".length();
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
                    var9_3[var7_4++] = LambdaFn09.a(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "@u@\u0003\u008d\u00ae\u00ab\u00ca\u00e0\u0097\u00d8\u00a8&\u009f\u0085\\=\u00af\u0096\b\u00d6S\u009f\u008cP\u00a3\u00d4\u0080\u00c7\u00b9\u00d2\u0091 \u00b2\u0099\u00e4d\u00f9\u0097d\u0010MSM\u00bf\bo\u00d5\u00a6\u0083\\\u0012\u008fA\u00ad\u00d5Y\u00d4'\u0086\u00e0\u00d1\u00a3z\u001e";
                    var8_6 = "@u@\u0003\u008d\u00ae\u00ab\u00ca\u00e0\u0097\u00d8\u00a8&\u009f\u0085\\=\u00af\u0096\b\u00d6S\u009f\u008cP\u00a3\u00d4\u0080\u00c7\u00b9\u00d2\u0091 \u00b2\u0099\u00e4d\u00f9\u0097d\u0010MSM\u00bf\bo\u00d5\u00a6\u0083\\\u0012\u008fA\u00ad\u00d5Y\u00d4'\u0086\u00e0\u00d1\u00a3z\u001e".length();
                    var5_7 = 32;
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
                    var9_3[var7_4++] = LambdaFn09.a(var10_9).intern();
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
        LambdaFn09.b = var9_3;
        LambdaFn09.c = new String[7];
        LambdaFn09.A = new LambdaFn09();
        LambdaFn09.D = new ConcurrentHashMap<K, V>();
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x571E;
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
                throw new RuntimeException("su/catlean/LambdaFn09", exception);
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
            LambdaFn09.c[n11] = LambdaFn09.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn09.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn09" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn09.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

