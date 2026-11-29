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
import net.minecraft.item.Item;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.SettingGroup;
import su.catlean.ReflectionInterop;
import su.catlean.ItemsValue;
import su.catlean.SettingBase;

public final class LambdaFn32
extends SettingBase {
    private static final long b;
    private static final String[] d;
    private static final String[] h;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] k;
    private static final Map l;

    public LambdaFn32(long a10, @NotNull String id2, @NotNull ItemsValue defaultValue, @Nullable SettingGroup group, @NotNull Function0 visible) {
        long l10 = (a10 = b ^ a10) ^ 0x7216769C7B78L;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)LambdaFn32.b("i", (int)22726, (long)(0x3A4CAC839584BFF5L ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)LambdaFn32.b("i", (int)20645, (long)(0x14A691715495B794L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)LambdaFn32.b("i", (int)28783, (long)(0x5A91EBD1CCF0175FL ^ a10))));
        super(id2, defaultValue, null, l10, group, visible, 4, null);
    }

    public LambdaFn32(String string, ItemsValue uj2, SettingGroup pj2, Function0 function0, int n10, long l10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = b ^ l10) ^ 0x475B6963D33CL;
        if ((n10 & 4) != 0) {
            pj2 = null;
        }
        if ((n10 & LambdaFn32.d("g", (int)31202, (long)(0x108AC1AAE991B7AEL ^ l10))) != 0) {
            function0 = LambdaFn32::I;
        }
        this(l11, string, uj2, pj2, function0);
    }

    @Override
    public void n(long a10, @NotNull String setting) {
        Collection collection;
        LambdaFn32 z_2;
        int n10;
        int n11;
        int n12;
        block6: {
            long l10 = a10 ^ 0x65E4DE31C50EL;
            n12 = (int)(l10 >>> 32);
            n11 = (int)(l10 << 32 >>> 48);
            n10 = (int)(l10 << 48 >>> 48);
            Intrinsics.checkNotNullParameter(setting, (String)((Object)LambdaFn32.b("i", (int)19664, (long)(0x38B72B09F1FABFB0L ^ a10))));
            CallSite callSite = ReflectionInterop.a("A", (long)-4766163499249553399L, (long)a10);
            Object object = SettingBase.m.c();
            String string = setting;
            boolean bl2 = false;
            ((Json)object).getSerializersModule();
            object = (Iterable)((Json)object).decodeFromString((DeserializationStrategy)new ArrayListSerializer<String>(StringSerializer.INSTANCE), string);
            z_2 = this;
            boolean bl3 = false;
            Object object2 = object;
            CallSite callSite2 = callSite;
            collection = new ArrayList();
            boolean bl4 = false;
            Object object3 = object2;
            boolean bl5 = false;
            Iterator iterator2 = object3.iterator();
            while (iterator2.hasNext()) {
                Object v322;
                block7: {
                    Object t10;
                    Object t11 = t10 = iterator2.next();
                    boolean bl6 = false;
                    String string2 = (String)t11;
                    boolean bl7 = false;
                    DefaultedRegistry defaultedRegistry = Registries.ITEM;
                    Intrinsics.checkNotNullExpressionValue(defaultedRegistry, (String)((Object)LambdaFn32.b("i", (int)23407, (long)(0x5BA5833271AEA808L ^ a10))));
                    Iterable iterable = (Iterable)defaultedRegistry;
                    boolean bl8 = false;
                    if (callSite2 == null) break block6;
                    block1: for (Object v322 : iterable) {
                        block2: while (true) {
                            Object var24_26;
                            Object v42 = var24_26 = v322;
                            do {
                                Item item = v42;
                                boolean bl9 = false;
                                if (!Intrinsics.areEqual(item.getTranslationKey(), string2)) continue block1;
                                v322 = var24_26;
                                if (a10 <= 0L) continue block2;
                            } while (callSite2 == null);
                            break;
                        }
                        break block7;
                    }
                    v322 = null;
                }
                if ((Item)v322 != null) {
                    Item item;
                    boolean bl10 = false;
                    collection.add(item);
                }
                if (callSite2 != null) continue;
                break;
            }
            if (a10 >= 0L) {
                // empty if block
            }
        }
        List list = CollectionsKt.toMutableList((List)collection);
        z_2.v(new ItemsValue(n12, (short)n11, (short)n10, list));
    }

    @NotNull
    public String toString() {
        Collection collection;
        boolean bl2;
        Iterable iterable;
        Json json;
        block2: {
            long l10 = b ^ 0x3B1CC6F40232L;
            json = SettingBase.m.c();
            iterable = ((ItemsValue)this.B()).m();
            bl2 = false;
            Iterable iterable2 = iterable;
            String string = "[I@31a136a6";
            long cfr_ignored_0 = 0x44FBE782DAD4142AL ^ l10;
            Collection collectioPhaseWidget = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            boolean bl3 = false;
            for (Object t10 : iterable2) {
                collection = collectioPhaseWidget;
                Item item = (Item)t10;
                if (string != null) {
                    Collection collection3 = collection;
                    boolean bl4 = false;
                    collection3.add(item.getTranslationKey());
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

    private static final boolean I() {
        return true;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        LambdaFn32.b = KeyCombiner.a(-1878152087715037652L, 6447981049039530584L, MethodHandles.lookup().lookupClass()).a(41782285998202L);
                        LambdaFn32.i = new HashMap<K, V>(13);
                        var11 = LambdaFn32.b ^ 128972202896229L;
                        var13Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[5];
                        var18_4 = 0;
                        var17_5 = "\u00b7\u0080tegT\u00953\u00dc(q\u00f9r\u00de\u00c6e\\\u00f0\u0088\\s\u00c6|\u00c7\u0010!\u008eD\u00a19\u0088\u00c1\u00b6\u0090\u00fe\u00f4UM-MultiTask\u0010\u0088\u009c \"Vn\u00b2\u00aa\u009cz\u00e3P\u00a8e\u001e=";
                        var19_6 = "\u00b7\u0080tegT\u00953\u00dc(q\u00f9r\u00de\u00c6e\\\u00f0\u0088\\s\u00c6|\u00c7\u0010!\u008eD\u00a19\u0088\u00c1\u00b6\u0090\u00fe\u00f4UM-MultiTask\u0010\u0088\u009c \"Vn\u00b2\u00aa\u009cz\u00e3P\u00a8e\u001e=".length();
                        var16_7 = 24;
                        var15_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var15_8;
                            ReflectionUtil156 = var17_5.substring(Internal36, Internal36 + var16_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = LambdaFn32.b(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0091\u00a5\u008b\u008dL\u00cb\u0081 \u00d4xP\u00b8O\u00cbVd\u0010\u001bC\u00129\u00bb@\"\u0017\u00fd\r\\\u0007\u00b6\u001c\u00c0\u00b7";
                            var19_6 = "\u0091\u00a5\u008b\u008dL\u00cb\u0081 \u00d4xP\u00b8O\u00cbVd\u0010\u001bC\u00129\u00bb@\"\u0017\u00fd\r\\\u0007\u00b6\u001c\u00c0\u00b7".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var15_8;
                                ReflectionUtil156 = var17_5.substring(EnumHolder137, EnumHolder137 + var16_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = LambdaFn32.b(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var21_9 = var13Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                LambdaFn32.d = var20_3;
                LambdaFn32.h = new String[5];
                LambdaFn32.l = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\u00cf\u0084\u009fb\u008f\u00e1\u0013{\u0091\u008eD\u001bn\u0091\u009f\u00de";
                var5_15 = "\u00cf\u0084\u009fb\u008f\u00e1\u0013{\u0091\u008eD\u001bn\u0091\u009f\u00de".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl73:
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
        LambdaFn32.j = var6_12;
        LambdaFn32.k = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4F0B;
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
                throw new RuntimeException("su/catlean/LambdaFn32", exception);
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
            LambdaFn32.h[n11] = LambdaFn32.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn32.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn32" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2ABE;
        if (k[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])l.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    l.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/LambdaFn32", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn32.k[n11] = n12;
        }
        return k[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn32.d(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn32" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn32.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn32.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

