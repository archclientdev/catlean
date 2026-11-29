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
import su.catlean.JsonUtil04;
import su.catlean.JsonUtil23;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.JsonUtil42;

@Serializable
public final class ServiceConfig {
    @NotNull
    public static final JsonUtil42 C;
    @NotNull
    private final String r;
    @NotNull
    private List F;
    @JvmField
    @NotNull
    private static final Lazy[] v;
    private static boolean i;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;

    public ServiceConfig(long a10, @NotNull String id2, @NotNull List modules) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ServiceConfig.a("v", (int)20873, (long)(0x6A8EB11E8BEFD940L ^ a10))));
        Intrinsics.checkNotNullParameter(modules, (String)((Object)ServiceConfig.a("v", (int)21708, (long)(0x36D43C812A3FDC03L ^ a10))));
        this.r = id2;
        this.F = modules;
    }

    public ServiceConfig(String string, List list, int n10, DefaultConstructorMarker defaultConstructorMarker, long l10) {
        long l11 = (l10 = a ^ l10) ^ 0x448E167F794AL;
        if ((n10 & WatermarkWidget) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(l11, string, list);
    }

    @NotNull
    public final String b() {
        return this.r;
    }

    @NotNull
    public final List M() {
        return this.F;
    }

    public final void z(long a10, @NotNull List list) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(list, (String)((Object)ServiceConfig.a("v", (int)16481, (long)(0x389AB399FE09CA26L ^ a10))));
        this.F = list;
    }

    @NotNull
    public final String T() {
        return this.r;
    }

    @NotNull
    public final List L() {
        return this.F;
    }

    @NotNull
    public final ServiceConfig p(@NotNull String id2, @NotNull List modules, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x2B4C88F089B5L;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ServiceConfig.a("v", (int)5283, (long)(0x17CC44B02F42B68L ^ a10))));
        Intrinsics.checkNotNullParameter(modules, (String)((Object)ServiceConfig.a("v", (int)1120, (long)(0x70AE2F562FEA3BAFL ^ a10))));
        return new ServiceConfig(l10, id2, modules);
    }

    public static ServiceConfig P(ServiceConfig hs2, long l10, String string, List list, int n10, Object object) {
        int n11;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = a ^ l10) ^ 0x1E6B06F0C24EL;
                CallSite callSite = ReflectionInterop.a("A", (long)5608843598638944732L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite != false) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                string = hs2.r;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            list = hs2.F;
        }
        return hs2.p(string, list, l11);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x26C1243E3FD8L;
        long cfr_ignored_0 = 0xE1A703906733E81L ^ l10;
        long cfr_ignoredFixall = 0x1EFA0DE5063E5127L ^ l10;
        return "ServiceConfig(id=" + this.r + ", modules=" + this.F + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x7202402C0BA8L;
        int n10 = this.r.hashCode();
        n10 = n10 * (int)e + ((Object)this.F).hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                int n10;
                block20: {
                    ServiceConfig hs2;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x393706DF4E61L;
                                        n10 = 0;
                                        try {
                                            try {
                                                object = this;
                                                if (n10 == 0) break block16;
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
                                        if (n10 == 0) break block18;
                                        if (object instanceof ServiceConfig) break block19;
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
                        hs2 = (ServiceConfig)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.r, hs2.r);
                                if (n10 == 0) break block20;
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
                    bl2 = Intrinsics.areEqual(this.F, hs2.F);
                }
                try {
                    try {
                        if (n10 == 0) break block22;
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
    public static final void A(ServiceConfig self, CompositeEncoder output, SerialDescriptor serialDesc, long a10) {
        boolean bl2;
        Lazy[] lazyArray;
        block11: {
            block12: {
                CallSite callSite;
                block9: {
                    block10: {
                        a10 = a ^ a10;
                        lazyArray = v;
                        CallSite callSite2 = ReflectionInterop.a("A", (long)-2837602043167248054L, (long)a10);
                        output.encodeStringElement(serialDesc, 0, self.r);
                        callSite = callSite2;
                        try {
                            try {
                                bl2 = output.shouldEncodeElementDefault(serialDesc, 1);
                                if (callSite == false) break block9;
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
                    bl2 = Intrinsics.areEqual(self.F, CollectionsKt.emptyList());
                }
                try {
                    if (callSite == false) break block11;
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
                output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy)lazyArray[1].getValue(), self.F);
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
    public ServiceConfig(int seen0, String RotationUtil, long a, List modules, SerializationConstructorMarker serializationConstructorMarker) {
        block9: {
            block10: {
                a = ServiceConfig.a ^ a;
                var7_6 = ReflectionInterop.a("A", (long)9121689760624629570L, (long)a);
                if (1 != (1 & seen0)) {
                    PluginExceptionsKt.throwMissingFieldException(seen0, 1, JsonUtil04.Y.getDescriptor());
                }
                super();
                if (a <= 0L) ** GOTO lbl12
                EnumHolder135 = this;
                if (var7_6 == false) break block10;
                try {
                    block8: {
                        try {
                            EnumHolder135.r = RotationUtil;
lbl12:
                            // WatermarkWidget sources

                            Proxy /* !! */  = seen0 & WatermarkWidget;
                            if (a >= 0L) {
                                if (Proxy /* !! */  != 0) break block8;
                                this.F = CollectionsKt.emptyList();
                                Proxy /* !! */  = (int)var7_6;
                            }
                            if (Proxy /* !! */  != 0) break block9;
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
            EnumHolder135.F = modules;
        }
    }

    private static final KSerializer c() {
        return new ArrayListSerializer(JsonUtil23.H);
    }

    public static final Lazy[] s() {
        return v;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ServiceConfig.a = KeyCombiner.a(3081027487713414416L, 359818318743047261L, MethodHandles.lookup().lookupClass()).a(240537371019150L);
                    var14 = ServiceConfig.a ^ 113601837974067L;
                    ServiceConfig.d = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", (boolean)true, (long)9049407818851484225L, (long)var14);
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
                    var9_5 = "M\u00c6\u009d\u000b\u00ef\u0010\u00f2z?\u0019\u00b6\u00e1\u0017l\u008a\u0085\u0010\u000b \u00df\r\u00de\u00cf\u00a4\u008e\u00d1\u0010)\u0084 {\u00df\u00ea(\u00bd\u0091\u00a9\b\u0003\u00d8:\u000e\u00b8\u0082A\u009aK\u00c5\u00b6\u0002\u0003g\\\u00fb\u008f\u0091\n\u00fd\u00b8\u009d\u00d9\u00e4\u000eJ\u00f5\u00a60\u009e\u00a5\u00da\u000et\\\\ *\u00bb')\u0017\u00eb\u00ee\u00fbN$\u00a8\u00c3|\u000b\u00ffH\u00a0W\\\u00e5\u0090\u00ab\u00aas\u00c0\u00e3\u00d8\u00f6\u00bd\u00aa\u00f5\u00c3\u0010,Burrow\u00b4\u0083\u00e2$\u00e3\u0086\u00e9\u0007\u0018\u000f\u00ee\u0003w";
                    var11_6 = "M\u00c6\u009d\u000b\u00ef\u0010\u00f2z?\u0019\u00b6\u00e1\u0017l\u008a\u0085\u0010\u000b \u00df\r\u00de\u00cf\u00a4\u008e\u00d1\u0010)\u0084 {\u00df\u00ea(\u00bd\u0091\u00a9\b\u0003\u00d8:\u000e\u00b8\u0082A\u009aK\u00c5\u00b6\u0002\u0003g\\\u00fb\u008f\u0091\n\u00fd\u00b8\u009d\u00d9\u00e4\u000eJ\u00f5\u00a60\u009e\u00a5\u00da\u000et\\\\ *\u00bb')\u0017\u00eb\u00ee\u00fbN$\u00a8\u00c3|\u000b\u00ffH\u00a0W\\\u00e5\u0090\u00ab\u00aas\u00c0\u00e3\u00d8\u00f6\u00bd\u00aa\u00f5\u00c3\u0010,Burrow\u00b4\u0083\u00e2$\u00e3\u0086\u00e9\u0007\u0018\u000f\u00ee\u0003w".length();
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
                        var12_3[var10_4++] = ServiceConfig.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u00f7\u008b\u00cb\u001b\u00dat\u00a6x&\u0090\u008b\u00c3>5\u0087\u00e0\u0010\u00a8\u00de\u00c8\u00d0-\u00d9\u00ad\u00de\u0091\u00e0,5\u0005\u0019\u00ac|";
                        var11_6 = "\u00f7\u008b\u00cb\u001b\u00dat\u00a6x&\u0090\u008b\u00c3>5\u0087\u00e0\u0010\u00a8\u00de\u00c8\u00d0-\u00d9\u00ad\u00de\u0091\u00e0,5\u0005\u0019\u00ac|".length();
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
                        var12_3[var10_4++] = ServiceConfig.a(var13_9).intern();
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
            ServiceConfig.b = var12_3;
            ServiceConfig.c = new String[7];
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
        var2_12 = 1178686892343381315L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ServiceConfig.e = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        ServiceConfig.C = new JsonUtil42(null);
        var16_14 = new Lazy[]{null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, c(), ()Lkotlinx/serialization/KSerializer;)())};
        ServiceConfig.v = var16_14;
    }

    public static void d(boolean bl2) {
        i = bl2;
    }

    public static boolean U() {
        return i;
    }

    public static boolean Q() {
        boolean bl2 = ServiceConfig.U();
        try {
            if (!bl2) {
                return true;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw ServiceConfig.a(numberFormatException);
        }
        return false;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xF28;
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
                throw new RuntimeException("su/catlean/ServiceConfig", exception);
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
            ServiceConfig.c[n11] = ServiceConfig.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ServiceConfig.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ServiceConfig" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServiceConfig.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

