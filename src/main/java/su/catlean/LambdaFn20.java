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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.ReflectionUtil27;
import su.catlean.ZseI1b;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil119;
import su.catlean.ReflectionInterop;

public final class LambdaFn20 {
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public static final boolean i(char a10, @NotNull ReflectionUtil27 $this$saveDraft, int a11, int a12, @NotNull Function1 block) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x650EE17E3D78L;
        Intrinsics.checkNotNullParameter($this$saveDraft, (String)((Object)LambdaFn20.a("g", (int)12879, (long)(0x6FE818B5CE419C57L ^ l10))));
        Intrinsics.checkNotNullParameter(block, (String)((Object)LambdaFn20.a("g", (int)22699, (long)(0x1094F41D1E2B76B2L ^ l10))));
        List list = ZseI1b.e.y();
        ReflectionUtil119 qt2 = new ReflectionUtil119(null, null, null, null, null, null, null, l11, (int)e, null);
        block.invoke(qt2);
        return list.add(qt2);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    public static final void l(long a, @NotNull ReflectionUtil27 $this$setDraft, @NotNull Object draftId) {
        block16: {
            block14: {
                block15: {
                    block13: {
                        var4_3 = (a = LambdaFn20.a ^ a) ^ 53738463243809L;
                        Intrinsics.checkNotNullParameter($this$setDraft, (String)LambdaFn20.a("g", (int)24487, (long)(6472137584385720706L ^ a)));
                        EnumHolder135 = ReflectionInterop.a("A", (long)-7838719759723648343L, (long)a);
                        Intrinsics.checkNotNullParameter(draftId, (String)LambdaFn20.a("g", (int)18060, (long)(5991602137790912682L ^ a)));
                        var6_4 = EnumHolder135;
                        var7_5 = ZseI1b.e.y();
                        var8_6 = false;
                        block8: for (T var10_8 : var7_5) {
                            var11_10 = (ReflectionUtil119)var10_8;
                            var12_11 = false;
                            Proxy = var11_10.b();
                            block9: while (true) {
                                ShaderManager = draftId;
                                while (Intrinsics.areEqual(Proxy, ShaderManager)) {
                                    Proxy = var10_8;
                                    ShaderManager = var6_4;
                                    if (a <= 0L) continue;
                                    if (ShaderManager == null) continue block9;
                                }
                                continue block8;
                                break;
                            }
                            {
                                break block13;
                                break;
                            }
                        }
                        Proxy = null;
                    }
                    try {
                        Internal36 = (ReflectionUtil119)Proxy;
                        ReflectionUtil156 = var6_4;
                        if (a < 0L) break block14;
                        if (ReflectionUtil156 == null) break block15;
                        EnumHolder136 = Internal36;
                        if (Internal36 != null) {
                        }
                        ** GOTO lbl62
                    }
                    catch (NumberFormatException EnumHolder137) {
                        throw new NumberFormatException();
                    }
                    var9_7 = EnumHolder136;
                    var10_9 = false;
                    var12_12 = var11_10 = ReflectionUtil27.P;
                    var13_13 = false;
                    try {
                        try {
                            var12_12.L(var9_7.M());
                            var12_12.P(var9_7.x());
                            var12_12.f(var9_7.Q());
                            var12_12.E(var9_7.l());
                            var12_12.A(var9_7.O());
                            var12_12.i(var9_7.q(), var4_3);
                            if (a <= 0L || var6_4 == null) break block16;
                            ReflectionUtil157 = var11_10;
                            EnumHolder136 = ReflectionUtil157;
                            if (ReflectionUtil157 != null) break block16;
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw new NumberFormatException();
                        }
lbl62:
                        // WatermarkWidget sources

                        Internal36 = draftId;
                    }
                    catch (NumberFormatException ItemUtil10) {
                        throw new NumberFormatException();
                    }
                }
                ReflectionUtil156 = LambdaFn20.a("g", (int)21218, (long)(3914521104655092934L ^ a));
            }
            System.out.println((Object)((String)ReflectionUtil156 + Internal36 + (String)LambdaFn20.a("g", (int)27913, (long)(4353584865097528110L ^ a))));
            EnumHolder136 = Unit.INSTANCE;
        }
        try {
            if (a >= 0L && ReflectionInterop.a("A", (long)-7921017046799640712L, (long)a) == null) {
                ReflectionInterop.a("A", "vtUPt", (long)-7865115013505771690L, (long)a);
            }
        }
        catch (NumberFormatException v10) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    LambdaFn20.a = KeyCombiner.a(5191479589810137502L, 5978699715700646493L, MethodHandles.lookup().lookupClass()).a(129429879933261L);
                    LambdaFn20.d = new HashMap<K, V>(13);
                    var5 = LambdaFn20.a ^ 53903479699352L;
                    var7Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[6];
                    var12_4 = 0;
                    var11_5 = "\u00c60\u00c0{\u00d7\u0018cO\u0081\u00bb2bq\u001f\u00a2S\u00daE\u00e9\u00b53\u0002\u00a2\u0007W\u008d\u0098\u00fd\u008cIr\u00a3\u0001Eg\u00daT\u0003\u00db\u0092\u0089\u0015R\u00f00i?.\u0010\u000b\u0007\u001c\u00d4V\u0019P?\u00e8R.\u0017h8:)\u00105\u007f$\u00a5\u00b60s\u00f9\u00bd\u000e=\u0082\u008e9\u00b8\u00c8 8\u0098\u00e3Y\u0093F\u00b0E\u00de\u0080Kt\u00831*\u00aa\u00e44\nL\u00c4\u00d6\u0019,\u0089\u008b\u0002\u00d3P\u0090OI";
                    var13_6 = "\u00c60\u00c0{\u00d7\u0018cO\u0081\u00bb2bq\u001f\u00a2S\u00daE\u00e9\u00b53\u0002\u00a2\u0007W\u008d\u0098\u00fd\u008cIr\u00a3\u0001Eg\u00daT\u0003\u00db\u0092\u0089\u0015R\u00f00i?.\u0010\u000b\u0007\u001c\u00d4V\u0019P?\u00e8R.\u0017h8:)\u00105\u007f$\u00a5\u00b60s\u00f9\u00bd\u000e=\u0082\u008e9\u00b8\u00c8 8\u0098\u00e3Y\u0093F\u00b0E\u00de\u0080Kt\u00831*\u00aa\u00e44\nL\u00c4\u00d6\u0019,\u0089\u008b\u0002\u00d3P\u0090OI".length();
                    var10_7 = 48;
                    var9_8 = -1;
lbl20:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var9_8;
                        ReflectionUtil156 = var11_5.substring(Internal36, Internal36 + var10_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl25:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = LambdaFn20.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u0084\u00e1\u00edlBO\u00b8\u001f\u00fd\u00ad\u008b\u00aa!\u00fa>B\u0010\u009c\u00be\u000b8\u00e5\u00aa\u00b6_\u00be\u008f\u000e\u00f9\u001e\u00e5\f\u00c8";
                        var13_6 = "\u0084\u00e1\u00edlBO\u00b8\u001f\u00fd\u00ad\u008b\u00aa!\u00fa>B\u0010\u009c\u00be\u000b8\u00e5\u00aa\u00b6_\u00be\u008f\u000e\u00f9\u001e\u00e5\f\u00c8".length();
                        var10_7 = 16;
                        var9_8 = -1;
lbl34:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var9_8;
                            ReflectionUtil156 = var11_5.substring(EnumHolder137, EnumHolder137 + var10_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl39:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = LambdaFn20.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
            LambdaFn20.b = var14_3;
            LambdaFn20.c = new String[6];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl65:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -7575161603809358819L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        LambdaFn20.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4DE1;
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
                throw new RuntimeException("su/catlean/LambdaFn20", exception);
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
            LambdaFn20.c[n11] = LambdaFn20.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn20.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn20" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn20.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

