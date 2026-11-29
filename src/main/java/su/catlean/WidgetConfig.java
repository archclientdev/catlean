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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil03;
import su.catlean.JsonUtil23;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;
import su.catlean.JsonUtil41;

@Serializable
public final class WidgetConfig {
    @NotNull
    public static final JsonUtil41 Z;
    @NotNull
    private final String N;
    @NotNull
    private List P;
    @JvmField
    @NotNull
    private static final Lazy[] n;
    private static ModuleBase[] z;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public WidgetConfig(@NotNull String id2, long a10, @NotNull List widgets) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)WidgetConfig.a("f", (int)12745, (long)(0x5F7FFCC11020386FL ^ a10))));
        Intrinsics.checkNotNullParameter(widgets, (String)((Object)WidgetConfig.a("f", (int)19108, (long)(0x399B156ED1B54303L ^ a10))));
        this.N = id2;
        this.P = widgets;
    }

    public WidgetConfig(String string, List list, int n10, long l10, DefaultConstructorMarker defaultConstructorMarker) {
        long l11 = (l10 = a ^ l10) ^ 0x48752DB08082L;
        if ((n10 & WatermarkWidget) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(string, l11, list);
    }

    @NotNull
    public final String X() {
        return this.N;
    }

    @NotNull
    public final List j() {
        return this.P;
    }

    public final void X(@NotNull List list, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)WidgetConfig.a("f", (int)5000, (long)(0x2BBEFBE85C37708AL ^ a10))));
        this.P = list;
    }

    @NotNull
    public final String Z() {
        return this.N;
    }

    @NotNull
    public final List I() {
        return this.P;
    }

    @NotNull
    public final WidgetConfig J(int a10, short a11, @NotNull String id2, @NotNull List widgets, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        long l11 = l10 ^ 0x6AFBF14EEAEAL;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)WidgetConfig.a("f", (int)12298, (long)(0x1DBBBD1829AD73A5L ^ l10))));
        Intrinsics.checkNotNullParameter(widgets, (String)((Object)WidgetConfig.a("f", (int)17445, (long)(0xDA57BDFCCFC878EL ^ l10))));
        return new WidgetConfig(id2, l11, widgets);
    }

    public static WidgetConfig l(WidgetConfig ru2, String string, long l10, List list, int n10, Object object) {
        int n11;
        int n12;
        int n13;
        int n14;
        block3: {
            block4: {
                long l11 = (l10 = a ^ l10) ^ 0x6B6A0BAC9487L;
                n14 = (int)(l11 >>> 32);
                n13 = (int)(l11 << 32 >>> 48);
                n12 = (int)(l11 << 48 >>> 48);
                CallSite callSite = ReflectionInterop.a("A", (long)-7608328137945006147L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite == false) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                string = ru2.N;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            list = ru2.P;
        }
        return ru2.J(n14, (short)n13, string, list, (char)n12);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x1176F2E9154EL;
        long cfr_ignored_0 = 0x381D4FDD783AC4F5L ^ l10;
        long cfr_ignoredFixall = 0x6064ED8220761C8FL ^ l10;
        return "WidgetConfig(id=" + this.N + ", widgets=" + this.P + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x58C9E1982B47L;
        int n10 = this.N.hashCode();
        n10 = n10 * (int)e + ((Object)this.P).hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                int n10;
                block20: {
                    WidgetConfig ru2;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x74EB5B370A93L;
                                        n10 = 0;
                                        try {
                                            try {
                                                object = this;
                                                if (n10 != 0) break block16;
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
                                        if (n10 != 0) break block18;
                                        if (object instanceof WidgetConfig) break block19;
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
                        ru2 = (WidgetConfig)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.N, ru2.N);
                                if (n10 != 0) break block20;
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
                    bl2 = Intrinsics.areEqual(this.P, ru2.P);
                }
                try {
                    try {
                        if (n10 != 0) break block22;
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
    public static final void s(WidgetConfig self, long a10, CompositeEncoder output, SerialDescriptor serialDesc) {
        boolean bl2;
        Lazy[] lazyArray;
        block11: {
            block12: {
                CallSite callSite;
                block9: {
                    block10: {
                        a10 = a ^ a10;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)1426665964144709574L, (long)a10);
                        lazyArray = n;
                        output.encodeStringElement(serialDesc, 0, self.N);
                        callSite = callSite2;
                        try {
                            try {
                                bl2 = output.shouldEncodeElementDefault(serialDesc, 1);
                                if (callSite != false) break block9;
                                if (!bl2) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            bl2 = true;
                            break block11;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    bl2 = Intrinsics.areEqual(self.P, CollectionsKt.emptyList());
                }
                try {
                    if (callSite != false) break block11;
                    if (bl2) break block12;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                bl2 = true;
                break block11;
            }
            bl2 = false;
        }
        try {
            if (bl2) {
                output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy)lazyArray[1].getValue(), self.P);
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    public WidgetConfig(long a, int seen0, String RotationUtil, List widgets, SerializationConstructorMarker serializationConstructorMarker) {
        block9: {
            block10: {
                a = WidgetConfig.a ^ a;
                var7_6 = ReflectionInterop.a("A", (long)971891051159179638L, (long)a);
                if (1 != (1 & seen0)) {
                    PluginExceptionsKt.throwMissingFieldException(seen0, 1, JsonUtil03.I.getDescriptor());
                }
                super();
                if (a < 0L) ** GOTO lbl12
                EnumHolder135 = this;
                if (var7_6 != false) break block10;
                try {
                    block8: {
                        try {
                            EnumHolder135.N = RotationUtil;
lbl12:
                            // WatermarkWidget sources

                            Proxy /* !! */  = seen0 & WatermarkWidget;
                            if (a >= 0L) {
                                if (Proxy /* !! */  != 0) break block8;
                                this.P = CollectionsKt.emptyList();
                                Proxy /* !! */  = (int)var7_6;
                            }
                            if (Proxy /* !! */  == 0) break block9;
                        }
                        catch (NumberFormatException ShaderManager) {
                            throw new NumberFormatException();
                        }
                    }
                    EnumHolder135 = this;
                }
                catch (NumberFormatException Internal36) {
                    throw new NumberFormatException();
                }
            }
            EnumHolder135.P = widgets;
        }
    }

    private static final KSerializer v() {
        return new ArrayListSerializer(JsonUtil23.H);
    }

    public static final Lazy[] Y() {
        return n;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    WidgetConfig.a = KeyCombiner.a(4823368588809768369L, 6872278156000688674L, MethodHandles.lookup().lookupClass()).a(55866025055852L);
                    var14 = WidgetConfig.a ^ 69289505428778L;
                    WidgetConfig.d = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", null, (long)-5388190972007712718L, (long)var14);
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
                    var12_3 = new String[7];
                    var10_4 = 0;
                    var9_5 = "\u00fd\u00efGE\u00ab\u0019\u0080\u00d0\u0011}\tR\u00daQ\u0015\u00f2\u0018\f\u0081\u0017\u00ea\u00d8\u0004\u00f2\u0012\\\u0018\u00ea\u00e4\u0092\u009c\u000f\u00b0\u0091\u00f6@s\u0002\u0080W\u00e3\u0010\u00c4\u0018\u00a9X9\u00f0y#\u00a5k\n+\u0081~\u00b5\u00e4\u0010\u0019\u009c\u00a1*@\u00b8:\u0092\u00fa\u00d2]:\u00a1(\u00b9r\u0010 {5\u0007\u00c4\u008d!Bm\u00a0\u008f\u00a1\u00ba\u00f9\u00f2\u00e6";
                    var11_6 = "\u00fd\u00efGE\u00ab\u0019\u0080\u00d0\u0011}\tR\u00daQ\u0015\u00f2\u0018\f\u0081\u0017\u00ea\u00d8\u0004\u00f2\u0012\\\u0018\u00ea\u00e4\u0092\u009c\u000f\u00b0\u0091\u00f6@s\u0002\u0080W\u00e3\u0010\u00c4\u0018\u00a9X9\u00f0y#\u00a5k\n+\u0081~\u00b5\u00e4\u0010\u0019\u009c\u00a1*@\u00b8:\u0092\u00fa\u00d2]:\u00a1(\u00b9r\u0010 {5\u0007\u00c4\u008d!Bm\u00a0\u008f\u00a1\u00ba\u00f9\u00f2\u00e6".length();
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
                        var12_3[var10_4++] = WidgetConfig.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u009b\u0088ZA\u00a3\u00d3\u00b2\u00e9\u0096\u00b1N\n^q\u00a7+(\u00f1&\u0018\u0007d\u0082\u00a8\u008e\u00a9\u001dy\u000f\u00c4}\u00a4 \u0091.I\u00c0\u00cd\u00b3\u00b87\u00df\u00f6\u00d9\u00d9X\u00b7\u00fd\u001d@V\u00d3\r\u0081C\u00b0\u0096";
                        var11_6 = "\u009b\u0088ZA\u00a3\u00d3\u00b2\u00e9\u0096\u00b1N\n^q\u00a7+(\u00f1&\u0018\u0007d\u0082\u00a8\u008e\u00a9\u001dy\u000f\u00c4}\u00a4 \u0091.I\u00c0\u00cd\u00b3\u00b87\u00df\u00f6\u00d9\u00d9X\u00b7\u00fd\u001d@V\u00d3\r\u0081C\u00b0\u0096".length();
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
                        var12_3[var10_4++] = WidgetConfig.a(var13_9).intern();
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
            WidgetConfig.b = var12_3;
            WidgetConfig.c = new String[7];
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
        var2_12 = 6555632008841047372L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        WidgetConfig.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        WidgetConfig.Z = new JsonUtil41(null);
        var16_14 = new Lazy[]{null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, v(), ()Lkotlinx/serialization/KSerializer;)())};
        WidgetConfig.n = var16_14;
    }

    public static void g(ModuleBase[] k9Array) {
        z = k9Array;
    }

    public static ModuleBase[] C() {
        return z;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x60C0;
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
                throw new RuntimeException("su/catlean/WidgetConfig", exception);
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
            WidgetConfig.c[n11] = WidgetConfig.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WidgetConfig.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WidgetConfig" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WidgetConfig.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

