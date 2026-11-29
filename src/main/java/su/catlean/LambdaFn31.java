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
import net.minecraft.entity.EntityType;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.KeyCombiner;
import su.catlean.SettingGroup;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil158;
import su.catlean.SettingBase;

public final class LambdaFn31
extends SettingBase {
    private static final long b;
    private static final String[] d;
    private static final String[] h;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] k;
    private static final Map l;

    public LambdaFn31(@NotNull String id2, @NotNull ReflectionUtil158 defaultValue, @Nullable SettingGroup group, long a10, @NotNull Function0 visible) {
        long l10 = (a10 = b ^ a10) ^ 0x6773865A7F7L;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)LambdaFn31.b("b", (int)23726, (long)(0x3C45B3446C51D523L ^ a10))));
        Intrinsics.checkNotNullParameter(defaultValue, (String)((Object)LambdaFn31.b("b", (int)13034, (long)(0x4B6316003A5A3B65L ^ a10))));
        Intrinsics.checkNotNullParameter(visible, (String)((Object)LambdaFn31.b("b", (int)16895, (long)(0x4C23A4EC3A084871L ^ a10))));
        super(id2, defaultValue, null, l10, group, visible, 4, null);
    }

    public LambdaFn31(char c10, String string, ReflectionUtil158 vh2, SettingGroup pj2, int n10, short s10, Function0 function0, int n11, DefaultConstructorMarker defaultConstructorMarker) {
        long l10 = ((long)c10 << 48 | (long)n10 << 32 >>> 16 | (long)s10 << 48 >>> 48) ^ b;
        long l11 = l10 ^ 0x63A617942244L;
        if ((n11 & 4) != 0) {
            pj2 = null;
        }
        if ((n11 & LambdaFn31.d("y", (int)31053, (long)(0xFCB37556718CFC2L ^ l10))) != 0) {
            function0 = LambdaFn31::n;
        }
        this(string, vh2, pj2, l11, function0);
    }

    @Override
    public void n(long a10, @NotNull String setting) {
        long l10 = a10 ^ 0x7EEFE1152915L;
        Intrinsics.checkNotNullParameter(setting, (String)((Object)LambdaFn31.b("b", (int)23583, (long)(0x303E8C23FA371D4EL ^ a10))));
        Object object = SettingBase.m.c();
        String string = setting;
        boolean bl2 = false;
        ((Json)object).getSerializersModule();
        object = (Iterable)((Json)object).decodeFromString((DeserializationStrategy)new ArrayListSerializer<String>(StringSerializer.INSTANCE), string);
        LambdaFn31 z92 = this;
        boolean bl3 = false;
        Object object2 = object;
        Collection collection = new ArrayList();
        CallSite callSite = ReflectionInterop.a("A", (long)-4766163499249553399L, (long)a10);
        boolean bl4 = false;
        Object object3 = object2;
        boolean bl5 = false;
        Iterator iterator2 = object3.iterator();
        block0: while (iterator2.hasNext()) {
            Object t10;
            Object t11 = t10 = iterator2.next();
            boolean bl6 = false;
            String string2 = (String)t11;
            boolean bl7 = false;
            DefaultedRegistry defaultedRegistry = Registries.ENTITY_TYPE;
            Intrinsics.checkNotNullExpressionValue(defaultedRegistry, (String)((Object)LambdaFn31.b("b", (int)12233, (long)(0x6708CF8263FB6E9FL ^ a10))));
            Iterable iterable = (Iterable)defaultedRegistry;
            boolean bl8 = false;
            Object object4 = callSite;
            while (object4 != null) {
                Object v222;
                block6: {
                    block2: for (Object v222 : iterable) {
                        block3: while (true) {
                            Object var23_24;
                            Object v32 = var23_24 = v222;
                            do {
                                EntityType entityType = v32;
                                boolean bl9 = false;
                                if (!Intrinsics.areEqual(entityType.getTranslationKey(), string2)) continue block2;
                                v222 = var23_24;
                                if (a10 <= 0L) continue block3;
                            } while (callSite == null);
                            break;
                        }
                        break block6;
                    }
                    v222 = null;
                }
                if ((EntityType)v222 != null) {
                    EntityType entityType;
                    boolean bl10 = false;
                    collection.add(entityType);
                }
                if (callSite != null) continue block0;
                object4 = new int[4];
                if (a10 < 0L) continue;
                ReflectionInterop.a("A", (Object)object4, (long)-4808800399398961416L, (long)a10);
                break;
            }
            break;
        }
        List list = CollectionsKt.toMutableList((List)collection);
        z92.v(new ReflectionUtil158(list, l10));
    }

    @NotNull
    public String toString() {
        Collection collection;
        boolean bl2;
        Iterable iterable;
        Json json;
        block2: {
            long l10 = b ^ 0x493D5663134BL;
            json = SettingBase.m.c();
            iterable = ((ReflectionUtil158)this.B()).L();
            bl2 = false;
            String string = "[I@31a136a6";
            Iterable iterable2 = iterable;
            long cfr_ignored_0 = 0x342446815654B7E1L ^ l10;
            Collection collectioPhaseWidget = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            boolean bl3 = false;
            for (Object t10 : iterable2) {
                collection = collectioPhaseWidget;
                EntityType entityType = (EntityType)t10;
                if (string != null) {
                    Collection collection3 = collection;
                    boolean bl4 = false;
                    collection3.add(entityType.getTranslationKey());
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

    private static final boolean n() {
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
                        LambdaFn31.b = KeyCombiner.a(8420631588493040680L, 7647879141517878393L, MethodHandles.lookup().lookupClass()).a(125610815193378L);
                        LambdaFn31.i = new HashMap<K, V>(13);
                        var11 = LambdaFn31.b ^ 134783494283920L;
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
                        var17_5 = "rI\u00dd\u00d3\u00f1\f\u00c1\u00d1\u00ef\u00bb\u009di\u00c0d\u00e2#>\u00ac\u00d9\u00cb\u0093@J)\u0011\u00b1\u0087\\y\u00f3t-\u0010\u00cd>\u00af\u0095\u00d1\u00d1\u0090\u00f6\u00cfz\u00f36\u00b7\u008e\u0011\u009d\u0010F_\u0007N\u00e5^\u0014=\f\u0098\u0083\u009aN\u0085\u00c0\u00e1";
                        var19_6 = "rI\u00dd\u00d3\u00f1\f\u00c1\u00d1\u00ef\u00bb\u009di\u00c0d\u00e2#>\u00ac\u00d9\u00cb\u0093@J)\u0011\u00b1\u0087\\y\u00f3t-\u0010\u00cd>\u00af\u0095\u00d1\u00d1\u0090\u00f6\u00cfz\u00f36\u00b7\u008e\u0011\u009d\u0010F_\u0007N\u00e5^\u0014=\f\u0098\u0083\u009aN\u0085\u00c0\u00e1".length();
                        var16_7 = 32;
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
                            var20_3[var18_4++] = LambdaFn31.b(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00e2\\\u0095\u00f3L\u0088W\u008b\u00be\u0096!\u00171]T\u0099\u00f1\u00c5\"`3\u00a3\u00c0\u00ed\u00100:w\u0081\u00ab$\u0089\u008b\u00f9k\u00fc\u0014\u00e0f\u008a]";
                            var19_6 = "\u00e2\\\u0095\u00f3L\u0088W\u008b\u00be\u0096!\u00171]T\u0099\u00f1\u00c5\"`3\u00a3\u00c0\u00ed\u00100:w\u0081\u00ab$\u0089\u008b\u00f9k\u00fc\u0014\u00e0f\u008a]".length();
                            var16_7 = 24;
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
                            var20_3[var18_4++] = LambdaFn31.b(var21_9).intern();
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
                LambdaFn31.d = var20_3;
                LambdaFn31.h = new String[5];
                LambdaFn31.l = new HashMap<K, V>(13);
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
                var4_14 = "Z\u00ed\u00d7\u008a'>\u00f8\u00ec\u00bb\u009a\u009c\u00c2\u00d8\u001e\u001e\u00e1";
                var5_15 = "Z\u00ed\u00d7\u008a'>\u00f8\u00ec\u00bb\u009a\u009c\u00c2\u00d8\u001e\u001e\u00e1".length();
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
        LambdaFn31.j = var6_12;
        LambdaFn31.k = new Integer[WatermarkWidget];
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7D3A;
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
                throw new RuntimeException("su/catlean/LambdaFn31", exception);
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
            LambdaFn31.h[n11] = LambdaFn31.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn31.b(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn31" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x86B;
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
                throw new RuntimeException("su/catlean/LambdaFn31", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            LambdaFn31.k[n11] = n12;
        }
        return k[n11];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = LambdaFn31.d(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn31" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn31.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LambdaFn31.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

