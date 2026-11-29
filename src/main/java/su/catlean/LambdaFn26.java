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
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;

public final class LambdaFn26 {
    @NotNull
    public static final LambdaFn26 G;
    @NotNull
    private static final Map c;
    private static String[] P;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long f;

    private LambdaFn26() {
    }

    @NotNull
    public final Map k() {
        return c;
    }

    public final void E(int samples, long a10) {
        Object object;
        Iterable iterable;
        block9: {
            char c10;
            char c11;
            Object object2;
            Object object3;
            CallSite callSite;
            int n10;
            int n11;
            block7: {
                long l10 = a10 = a ^ a10;
                long l11 = l10 ^ 0x663D5BEF6ABL;
                int n12 = (int)(l11 >>> 48);
                n11 = (int)(l11 << 16 >>> 32);
                n10 = (int)(l11 << 48 >>> 48);
                long l12 = l10 ^ 0x6CE50F1720E8L;
                List list = Mc.i((char)n12, n11, (short)n10).getPlayers();
                Intrinsics.checkNotNullExpressionValue(list, (String)((Object)LambdaFn26.a("k", (int)19150, (long)(0x41EB89F2F507A347L ^ a10))));
                iterable = list;
                boolean bl2 = false;
                Iterator iterator2 = iterable.iterator();
                callSite = ReflectionInterop.a("A", (long)-5756333348223028838L, (long)a10);
                block2: while (iterator2.hasNext()) {
                    block8: {
                        object3 = iterator2.next();
                        object2 = (AbstractClientPlayerEntity)object3;
                        c11 = '\u0000';
                        if (a10 < 0L) break block7;
                        c10 = c11;
                        try {
                            Intrinsics.checkNotNull(object2);
                            G.i((PlayerEntity)object2, samples, l12);
                            while (callSite == null) {
                                if (callSite == null) continue block2;
                                if (a10 <= 0L) continue;
                                break block8;
                            }
                            break;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    ReflectionInterop.a("A", (Object)new int[3], (long)-5748672495538769021L, (long)a10);
                    break;
                }
                c11 = (char)n12;
            }
            List list = Mc.i(c11, n11, (short)n10).getPlayers();
            Intrinsics.checkNotNullExpressionValue(list, (String)((Object)LambdaFn26.a("k", (int)9652, (long)(0x7AB2A5FEEF924C39L ^ a10))));
            Iterable iterable2 = list;
            boolean bl3 = false;
            object3 = iterable2;
            object2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, (int)f));
            c10 = '\u0000';
            Iterator iterator3 = object3.iterator();
            block4: while (iterator3.hasNext()) {
                object = iterator3.next();
                do {
                    Object object4 = object;
                    object = object2;
                    Object object5 = object4;
                    if (callSite == null) {
                        Object object6 = object;
                        boolean bl4 = false;
                        object6.add(object5.getId());
                        if (callSite == null) continue block4;
                    }
                    break block9;
                    object = object2;
                } while (a10 <= 0L);
            }
        }
        iterable = (List)object;
        c.keySet().removeIf(arg_0 -> LambdaFn26.d(arg_0 -> LambdaFn26.g((List)iterable, arg_0), arg_0));
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final void i(PlayerEntity var1Fixall, int var2_2, long var3_3) {
        var3_3 = LambdaFn26.a ^ var3_3;
        EnumHolder135 = ReflectionInterop.a("A", (long)-7163427029250384623L, (long)var3_3);
        Proxy = LambdaFn26.c.computeIfAbsent(var1Fixall.getId(), (Function<Object, ArrayDeque>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, B(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Ljava/util/ArrayDeque;)((Function1<Integer, ArrayDeque>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, k(java.lang.Integer ), (Ljava/lang/Integer;)Ljava/util/ArrayDeque;)()));
        Intrinsics.checkNotNullExpressionValue(Proxy, (String)LambdaFn26.a("k", (int)32762, (long)(6228699036612573950L ^ var3_3)));
        var6_4 = Proxy;
        var5_5 = EnumHolder135;
        var6_4.addLast(var1Fixall.getBoundingBox().expand(0.0));
        while (var6_4.size() > var2_2) {
            var6_4.removeFirst();
lbl11:
            // WatermarkWidget sources

            ** while (var5_5 != null)
lbl12:
            // 1 sources

        }
lbl13:
        // WatermarkWidget sources

        if (var3_3 <= 0L) ** GOTO lbl11
    }

    private static final boolean g(List list, Integer n10) {
        boolean bl2;
        block2: {
            block3: {
                long l10 = a ^ 0x718FF718D84AL;
                CallSite callSite = ReflectionInterop.a("A", (long)-3089346370760665945L, (long)l10);
                long cfr_ignored_0 = 0x20AAB94123C9DE19L ^ l10;
                Intrinsics.checkNotNullParameter(n10, "id");
                CallSite callSite2 = callSite;
                try {
                    bl2 = list.contains(n10);
                    if (callSite2 != null) break block2;
                    if (bl2) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block2;
            }
            bl2 = false;
        }
        return bl2;
    }

    private static final boolean d(Function1 function1, Object object) {
        return (Boolean)function1.invoke(object);
    }

    private static final ArrayDeque k(Integer n10) {
        long l10 = a ^ 0x5BC2F66F52EEL;
        long cfr_ignored_0 = 0xF32C036CA006FB7L ^ l10;
        Intrinsics.checkNotNullParameter(n10, "<unused var>");
        return new ArrayDeque();
    }

    private static final ArrayDeque B(Function1 function1, Object object) {
        return (ArrayDeque)function1.invoke(object);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    LambdaFn26.a = KeyCombiner.a(5520340585396876179L, 511053129187755487L, MethodHandles.lookup().lookupClass()).a(50983833473727L);
                    var14 = LambdaFn26.a ^ 62683807000956L;
                    LambdaFn26.e = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", null, (long)-6488399821367390797L, (long)var14);
                    var5Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    EnumHolder135 = SecretKeyFactory.getInstance("DES");
                    Proxy = new byte[8];
                    ShaderManager = Proxy;
                    Proxy[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        ShaderManager = ShaderManager;
                        ShaderManager[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[5];
                    var10_4 = 0;
                    var9_5 = "EOs\u00ab\u00afp\u008a\u00f4jK\t!\u00a4\u00115\u00cb\u0092n\u00a7\u00a3TN\u00b8\u000f\f\u00fd\u00e3p\u00c4x\u0016\u00b1 +\u001e#\u00fb\u00bbBd}\u0016\u001a#\u00f01w\"\u00e9\u00c5\u00ec\u00a3\u001d\u00c8i\u00f3\u00d5\u00d7c]\u001e\u009b3'S0\u008b\u0083\u00e2I\u00bb\u001ahG\u001d\u000f\u00fd\u00edc \u00f3\u00c3LE\u0091[,K\\\u00e9j\u0011:R#\u00b6\u00d5x\u0007\u00a5'\u00c3\u00bfZ\u00fe,\u00c1\u00fc\u00e2\u0081WbR\u00ec";
                    var11_6 = "EOs\u00ab\u00afp\u008a\u00f4jK\t!\u00a4\u00115\u00cb\u0092n\u00a7\u00a3TN\u00b8\u000f\f\u00fd\u00e3p\u00c4x\u0016\u00b1 +\u001e#\u00fb\u00bbBd}\u0016\u001a#\u00f01w\"\u00e9\u00c5\u00ec\u00a3\u001d\u00c8i\u00f3\u00d5\u00d7c]\u001e\u009b3'S0\u008b\u0083\u00e2I\u00bb\u001ahG\u001d\u000f\u00fd\u00edc \u00f3\u00c3LE\u0091[,K\\\u00e9j\u0011:R#\u00b6\u00d5x\u0007\u00a5'\u00c3\u00bfZ\u00fe,\u00c1\u00fc\u00e2\u0081WbR\u00ec".length();
                    var8_7 = 32;
                    var7_8 = -1;
lbl21:
                    // WatermarkWidget sources

                    while (true) {
                        Internal36 = ++var7_8;
                        ReflectionUtil156 = var9_5.substring(Internal36, Internal36 + var8_7);
                        EnumHolder136 = -1;
                        break block12;
                        break;
                    }
lbl26:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = LambdaFn26.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u0088\u0099\u001d\u000b[\u00df\u0014\u00f1\u00a0\u00848\u008c%\u00af\u00c6= \u00bf^\u008a\u00ed\t\u0080R\u0012\u00ad_>>P\u0099F\u0004\u009e\u00f6\u00f2u\u00c9\u00d5\u009c\u00c1n-\u009b\u00cf\u001a\u0003\u00e8\u00e8";
                        var11_6 = "\u0088\u0099\u001d\u000b[\u00df\u0014\u00f1\u00a0\u00848\u008c%\u00af\u00c6= \u00bf^\u008a\u00ed\t\u0080R\u0012\u00ad_>>P\u0099F\u0004\u009e\u00f6\u00f2u\u00c9\u00d5\u009c\u00c1n-\u009b\u00cf\u001a\u0003\u00e8\u00e8".length();
                        var8_7 = 16;
                        var7_8 = -1;
lbl35:
                        // WatermarkWidget sources

                        while (true) {
                            EnumHolder137 = ++var7_8;
                            ReflectionUtil156 = var9_5.substring(EnumHolder137, EnumHolder137 + var8_7);
                            EnumHolder136 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl40:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = LambdaFn26.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                switch (EnumHolder136) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl52:
                    // 1 sources

                    ** continue;
                }
            }
            LambdaFn26.b = var12_3;
            LambdaFn26.d = new String[5];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
            RenderUtil08 = new byte[8];
            ItemUtil10 = RenderUtil08;
            RenderUtil08[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                ItemUtil10 = ItemUtil10;
                ItemUtil10[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl66:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
        var2_12 = -2869640299439531762L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        LambdaFn26.f = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        LambdaFn26.G = new LambdaFn26();
        LambdaFn26.c = new LinkedHashMap<K, V>();
    }

    public static void e(String[] stringArray) {
        P = stringArray;
    }

    public static String[] U() {
        return P;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5899;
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
                throw new RuntimeException("su/catlean/LambdaFn26", exception);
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
            LambdaFn26.d[n11] = LambdaFn26.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn26.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn26" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn26.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

