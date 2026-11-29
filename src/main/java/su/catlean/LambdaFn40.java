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
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import net.minecraft.block.Block;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.J05z9;
import su.catlean.SettingGroup;
import su.catlean.ReflectionInterop;
import su.catlean.SettingBase;

public final class LambdaFn40
extends SettingBase {
    private static int l;
    private static final long b;
    private static final String[] d;
    private static final String[] h;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] k;
    private static final Map n;

    public LambdaFn40(long a10, @NotNull String id2, @NotNull J05z9 defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible) {
        long l10 = (a10 = b ^ a10) ^ 0x67D3E1A0A12BL;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)LambdaFn40.b("r", (int)5078, (long)(0x2102928690C3EE8EL ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)LambdaFn40.b("r", (int)22216, (long)(0x67E39AAA2CABAB91L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)LambdaFn40.b("r", (int)6752, (long)(0x7F682154355AE73FL ^ a10))));
        super(id2, defaultValue, null, l10, group, visible, 4, null);
    }

    public LambdaFn40(String string, short s10, J05z9 kq2, SettingGroup pj2, short s11, int n10, Function0 function0, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        long l10 = ((long)s10 << 48 | (long)s11 << 48 >>> 16 | (long)n10 << 32 >>> 32) ^ b;
        long l11 = l10 ^ 0x31AA4CF5675BL;
        if ((n11 & 4) != 0) {
            pj2 = null;
        }
        if ((n11 & LambdaFn40.d("f", (int)11916, (long)(0x3B293FD1D74DD9AAL ^ l10))) != 0) {
            function0 = LambdaFn40::H;
        }
        this(l11, string, kq2, pj2, function0);
    }

    @Override
    public void n(long a10, @NotNull String setting) {
        block13: {
            Object object;
            block12: {
                Collection collection;
                LambdaFn40 zq2;
                int n10;
                int n11;
                int n12;
                block10: {
                    long l10 = a10 ^ 0x15782CB2C585L;
                    n12 = (int)(l10 >>> 48);
                    n11 = (int)(l10 << 16 >>> 32);
                    n10 = (int)(l10 << 48 >>> 48);
                    Intrinsics.checkNotNullParameter(setting, (String)((Object)LambdaFn40.b("r", (int)287, (long)(0xA0C8DEDD93B242L ^ a10))));
                    Object object2 = SettingBase.m.c();
                    String string = setting;
                    boolean bl2 = false;
                    ((Json)object2).getSerializersModule();
                    object2 = (Iterable)((Json)object2).decodeFromString((DeserializationStrategy)new ArrayListSerializer<String>(StringSerializer.INSTANCE), string);
                    zq2 = this;
                    boolean bl3 = false;
                    Object object3 = object2;
                    collection = new ArrayList();
                    boolean bl4 = false;
                    Object object4 = object3;
                    boolean bl5 = false;
                    Iterator iterator2 = object4.iterator();
                    CallSite callSite = ReflectionInterop.a("A", (long)-4766163499249553399L, (long)a10);
                    while (iterator2.hasNext()) {
                        Object v222;
                        block11: {
                            Object t10;
                            Object t11 = t10 = iterator2.next();
                            boolean bl6 = false;
                            String string2 = (String)t11;
                            boolean bl7 = false;
                            DefaultedRegistry defaultedRegistry = Registries.BLOCK;
                            Intrinsics.checkNotNullExpressionValue(defaultedRegistry, (String)((Object)LambdaFn40.b("r", (int)32633, (long)(0x7E264BEDFD8F4C25L ^ a10))));
                            Iterable iterable = (Iterable)defaultedRegistry;
                            boolean bl8 = false;
                            if (callSite == null) break block10;
                            block1: for (Object v222 : iterable) {
                                block2: while (true) {
                                    Object var24_26;
                                    Object v32 = var24_26 = v222;
                                    do {
                                        Block block = v32;
                                        boolean bl9 = false;
                                        if (!Intrinsics.areEqual(block.getTranslationKey(), string2)) continue block1;
                                        v222 = var24_26;
                                        if (a10 < 0L) continue block2;
                                    } while (callSite == null);
                                    break;
                                }
                                break block11;
                            }
                            v222 = null;
                        }
                        if ((Block)v222 != null) {
                            Block block;
                            boolean bl10 = false;
                            collection.add(block);
                        }
                        if (callSite != null) continue;
                        break;
                    }
                    if (a10 > 0L) {
                        // empty if block
                    }
                }
                List list = CollectionsKt.toMutableList((List)collection);
                zq2.v(new J05z9((short)n12, n11, list, (char)n10));
                object = ReflectionInterop.a("A", (long)-4775848615119308590L, (long)a10);
                if (a10 <= 0L) break block12;
                if (object != null) break block13;
                object = new int[4];
            }
            ReflectionInterop.a("A", (Object)object, (long)-4862271791286883739L, (long)a10);
        }
    }

    @NotNull
    public String toString() {
        Collection collection;
        boolean bl2;
        Iterable iterable;
        Json json;
        block2: {
            long l10 = b ^ 0x4B98F3265ABCL;
            json = SettingBase.m.c();
            iterable = ((J05z9)this.B()).G();
            bl2 = false;
            Iterable iterable2 = iterable;
            long cfr_ignored_0 = 0x5A4BFB5567DFA27FL ^ l10;
            Collection collectioPhaseWidget = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            String string = "[I@31a136a6";
            boolean bl3 = false;
            for (Object t10 : iterable2) {
                collection = collectioPhaseWidget;
                Block block = (Block)t10;
                if (string != null) {
                    Collection collection3 = collection;
                    boolean bl4 = false;
                    collection3.add(block.getTranslationKey());
                    if (string != null) continue;
                }
                break block2;
            }
            collection = collectioPhaseWidget;
        }
        iterable = (List)collection;
        bl2 = false;
        json.getSerializersModule();
        return json.encodeToString((SerializationStrategy)new ArrayListSerializer<String>(StringSerializer.INSTANCE), iterable);
    }

    private static final boolean H() {
        return true;
    }

    public static void l(int n10) {
        l = n10;
    }

    public static int a() {
        return l;
    }

    public static int w() {
        int n10 = LambdaFn40.a();
        try {
            if (n10 == 0) {
                return 77;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw LambdaFn40.b(numberFormatException);
        }
        return 0;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        LambdaFn40.b = KeyCombiner.a(-6619726715329116945L, 2506943221251399438L, MethodHandles.lookup().lookupClass()).a(21523238771374L);
                        var20 = LambdaFn40.b ^ 99797175850494L;
                        LambdaFn40.i = new HashMap<K, V>(13);
                        ReflectionInterop.a("A", (int)0, (long)3595194885491641317L, (long)var20);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[5];
                        var16_4 = 0;
                        var15_5 = "\u00003\u00c3}\u0010\u00af~\u00dew\u009a\u00de\u0084\u00a2\u00ce\u00f9\u00a9\u0010R)~\u0088S\u008c\f\u000b^]\u00a9\u0099u\u0002\u0081\u0090\u0018\u00b7j\u000bg\u00f4=\u00fe\u00cdW \u00d0|\u001a\u0084Em\u00b6\u00826:\u00e4\u008fd\u001a";
                        var17_6 = "\u00003\u00c3}\u0010\u00af~\u00dew\u009a\u00de\u0084\u00a2\u00ce\u00f9\u00a9\u0010R)~\u0088S\u008c\f\u000b^]\u00a9\u0099u\u0002\u0081\u0090\u0018\u00b7j\u000bg\u00f4=\u00fe\u00cdW \u00d0|\u001a\u0084Em\u00b6\u00826:\u00e4\u008fd\u001a".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl21:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl26:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = LambdaFn40.b(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0081\u00bf_mc\u001a\u00dci\u000b~\u001d\u0010n\u00b5}\u009b\u0010\u00f2\u00d6\u0003\f\u00cdm\u00fd\u00891\tZ\u00b6$a\u00d2b";
                            var17_6 = "\u0081\u00bf_mc\u001a\u00dci\u000b~\u001d\u0010n\u00b5}\u009b\u0010\u00f2\u00d6\u0003\f\u00cdm\u00fd\u00891\tZ\u00b6$a\u00d2b".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl35:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl40:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = LambdaFn40.b(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                LambdaFn40.d = var18_3;
                LambdaFn40.h = new String[5];
                LambdaFn40.n = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\u0097\u008fON\u0002\u000f(\u0080Q\u009eUV\u001a\u00c6\u009a\u00ce";
                var5_15 = "\u0097\u008fON\u0002\u000f(\u0080Q\u009eUV\u001a\u00c6\u009a\u00ce".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl74:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        LambdaFn40.j = var6_12;
        LambdaFn40.k = new Integer[WatermarkWidget];
    }

    private static NumberFormatException b(NumberFormatException numberFormatException) {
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xF32;
        if (h[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn40", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = d[n11].getBytes("ISO-8859-1");
            LambdaFn40.h[n11] = LambdaFn40.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn40.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn40" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6F7;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])n.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    n.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn40", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn40.k[n11] = n12;
        }
        return k[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn40.d(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/LambdaFn40" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn40.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn40.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

