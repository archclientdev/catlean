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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil11;
import su.catlean.JsonUtil22;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil31;
import su.catlean.ReflectionInterop;

@Serializable
public final class InventorySnapshot {
    @NotNull
    public static final JsonUtil31 z;
    @NotNull
    private String q;
    @NotNull
    private Map e;
    @JvmField
    @NotNull
    private static final Lazy[] r;
    private static int[] n;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long f;

    public InventorySnapshot(@NotNull String id2, long a10, @NotNull Map items) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)InventorySnapshot.a("a", (int)14859, (long)(0x7ADDA30C05F455FEL ^ a10))));
        Intrinsics.checkNotNullParameter(items, (String)((Object)InventorySnapshot.a("a", (int)22301, (long)(0x25FC6EF44E0DB8EAL ^ a10))));
        this.q = id2;
        this.e = items;
    }

    @NotNull
    public final String h() {
        return this.q;
    }

    public final void f(long a10, @NotNull String string) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)InventorySnapshot.a("a", (int)17589, (long)(0x60D85AF891D5C115L ^ a10))));
        this.q = string;
    }

    @NotNull
    public final Map X() {
        return this.e;
    }

    public final void c(long a10, @NotNull Map map) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(map, (String)((Object)InventorySnapshot.a("a", (int)6932, (long)(0x53821792C6CD694DL ^ a10))));
        this.e = map;
    }

    @NotNull
    public final String J() {
        return this.q;
    }

    @NotNull
    public final Map D() {
        return this.e;
    }

    @NotNull
    public final InventorySnapshot T(@NotNull String id2, long a10, @NotNull Map items) {
        long l10 = (a10 = a ^ a10) ^ 0x53EE2B733E9FL;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)InventorySnapshot.a("a", (int)14622, (long)(0x673263D16DE61797L ^ a10))));
        Intrinsics.checkNotNullParameter(items, (String)((Object)InventorySnapshot.a("a", (int)26547, (long)(0x4F406365BAD3493EL ^ a10))));
        return new InventorySnapshot(id2, l10, items);
    }

    public static InventorySnapshot u(InventorySnapshot f62, String string, long l10, Map map, int n10, Object object) {
        int n11;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = a ^ l10) ^ 0x1D89A1C1C4B8L;
                CallSite callSite = ReflectionInterop.a("A", (long)-3525193037133475283L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite == null) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                string = f62.q;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            map = f62.e;
        }
        return f62.T(string, l11, map);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x7678F712872AL;
        long cfr_ignored_0 = 0x5876A48D56F37FDBL ^ l10;
        long cfr_ignoredFixall = 0x5EC6647297327A91L ^ l10;
        return "InventorySnapshot(id=" + this.q + ", items=" + this.e + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x51A27A9FAB99L;
        int n10 = this.q.hashCode();
        n10 = n10 * (int)f + ((Object)this.e).hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                String string;
                block20: {
                    InventorySnapshot f62;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x28A2A68953C1L;
                                        string = "[I@21ae657b";
                                        try {
                                            try {
                                                object = this;
                                                if (string == null) break block16;
                                                if (object != other) break block17;
                                            }
                                            catch (NumberFormatException numberFormatException) {
                                                throw new NumberFormatException();
                                            }
                                            return true;
                                        }
                                        catch (NumberFormatException numberFormatException) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    object = other;
                                }
                                try {
                                    try {
                                        if (string == null) break block18;
                                        if (object instanceof InventorySnapshot) break block19;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    return false;
                                }
                                catch (NumberFormatException numberFormatException) {
                                    throw new NumberFormatException();
                                }
                            }
                            object = other;
                        }
                        f62 = (InventorySnapshot)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.q, f62.q);
                                if (string == null) break block20;
                                if (bl2) break block21;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            return false;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = Intrinsics.areEqual(this.e, f62.e);
                }
                try {
                    try {
                        if (string == null) break block22;
                        if (bl2) break block23;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    return false;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            bl2 = true;
        }
        return bl2;
    }

    @JvmStatic
    public static final void S(InventorySnapshot self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy[] lazyArray = r;
        output.encodeStringElement(serialDesc, 0, self.q);
        output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy)lazyArray[1].getValue(), self.e);
    }

    public InventorySnapshot(int seen0, String id2, Map items, long a10, SerializationConstructorMarker serializationConstructorMarker) {
        a10 = a ^ a10;
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, JsonUtil11.c.getDescriptor());
        }
        this.q = id2;
        this.e = items;
    }

    private static final KSerializer j() {
        long l10 = a ^ 0x1C8A10A4021FL;
        long l11 = l10 ^ 0x51221BC16617L;
        return new LinkedHashMapSerializer(IntSerializer.INSTANCE, new JsonUtil22(l11));
    }

    public static final Lazy[] x() {
        return r;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    InventorySnapshot.a = KeyCombiner.a(3023496689139152022L, 3071881184178190622L, MethodHandles.lookup().lookupClass()).a(250956425784727L);
                    var14 = InventorySnapshot.a ^ 17208620952557L;
                    InventorySnapshot.d = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", (Object)new int[1], (long)6195528420858840310L, (long)var14);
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
                    var12_3 = new String[8];
                    var10_4 = 0;
                    var9_5 = ")\u00fe\u00bdC\u00d8\u0007\u008d\u00adj\u0014+\u0000MRu\u00b4\u0010c=D\u001c\u0081\u00db\u00aeG\u00d4\u0014\u00a3G\u00a1\u00f1\u00a7\u0004\u0010\u00e2\u0016\u00e8\u00af\u00ed\u0000\"\t_m\u00fa\u00daK\u00cc\\\u0089 \u00fc\u000b+\u00e7d4\u00d43\u00f8(k\u0003\u00af\u00d0\u00cf\u00b9k\u00f4\u00a1z\u00a5\u00e9'A)\u00cc\u00cbZ\u00cc\\\u00f5K(\u00b2\u008fd)\u00b5\u00d458\u00ecv\u00da-Y\u0012#?\u00dd\u009d$\u00a5\u001c\u0006\u00b8\u00ff\u008b\ElytraSwap\u009b6N\u00f8\u00c2q\u00ea\u00f6>\u00b9I\u00d8\u009a\u0010w\u00b9\u008d\u009c\u00a8\u00e6\u00d0>\u000b*^\u0084\u00ec\u0000\u00f3\u00df";
                    var11_6 = ")\u00fe\u00bdC\u00d8\u0007\u008d\u00adj\u0014+\u0000MRu\u00b4\u0010c=D\u001c\u0081\u00db\u00aeG\u00d4\u0014\u00a3G\u00a1\u00f1\u00a7\u0004\u0010\u00e2\u0016\u00e8\u00af\u00ed\u0000\"\t_m\u00fa\u00daK\u00cc\\\u0089 \u00fc\u000b+\u00e7d4\u00d43\u00f8(k\u0003\u00af\u00d0\u00cf\u00b9k\u00f4\u00a1z\u00a5\u00e9'A)\u00cc\u00cbZ\u00cc\\\u00f5K(\u00b2\u008fd)\u00b5\u00d458\u00ecv\u00da-Y\u0012#?\u00dd\u009d$\u00a5\u001c\u0006\u00b8\u00ff\u008b\ElytraSwap\u009b6N\u00f8\u00c2q\u00ea\u00f6>\u00b9I\u00d8\u009a\u0010w\u00b9\u008d\u009c\u00a8\u00e6\u00d0>\u000b*^\u0084\u00ec\u0000\u00f3\u00df".length();
                    var8_7 = 16;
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
                        var12_3[var10_4++] = InventorySnapshot.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u00b9\u00e4\u00dc5\u00a2\u001f\u00ca\u00ef\u00ce\u0091\u00aamB\n/\u0019\u0010\u008a\u00bd\u00c9\"= \u00c7\u00ab\u00be\u0010A\u00d0~!\u000f\u0089";
                        var11_6 = "\u00b9\u00e4\u00dc5\u00a2\u001f\u00ca\u00ef\u00ce\u0091\u00aamB\n/\u0019\u0010\u008a\u00bd\u00c9\"= \u00c7\u00ab\u00be\u0010A\u00d0~!\u000f\u0089".length();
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
                        var12_3[var10_4++] = InventorySnapshot.a(var13_9).intern();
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
            InventorySnapshot.b = var12_3;
            InventorySnapshot.c = new String[8];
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
        var2_12 = 503286069786401960L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        InventorySnapshot.f = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        InventorySnapshot.z = new JsonUtil31(null);
        var16_14 = new Lazy[]{null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, j(), ()Lkotlinx/serialization/KSerializer;)())};
        InventorySnapshot.r = var16_14;
    }

    public static void P(int[] nArray) {
        n = nArray;
    }

    public static int[] t() {
        return n;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5BE9;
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
                throw new RuntimeException("su/catlean/InventorySnapshot", exception);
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
            InventorySnapshot.c[n11] = InventorySnapshot.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = InventorySnapshot.a(n10, l10);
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
            throw new RuntimeException("su/catlean/InventorySnapshot" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(InventorySnapshot.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

