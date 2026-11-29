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
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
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
import su.catlean.JsonUtil06;
import su.catlean.JsonUtil23;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.JsonUtil55;

@Serializable
public final class ModuleValue {
    @NotNull
    public static final JsonUtil06 R;
    @NotNull
    private final String g;
    @NotNull
    private final List c;
    @JvmField
    @NotNull
    private static final Lazy[] Z;
    private static String[] p;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;
    private static final long f;

    public ModuleValue(char a10, @NotNull String id2, @NotNull List settings, short a11, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ModuleValue.a("o", (int)14338, (long)(0x51E58D4A51ADEF48L ^ l10))));
        Intrinsics.checkNotNullParameter(settings, (String)((Object)ModuleValue.a("o", (int)4022, (long)(0x3C62E91815B358FEL ^ l10))));
        this.g = id2;
        this.c = settings;
    }

    @NotNull
    public final String k() {
        return this.g;
    }

    @NotNull
    public final List a() {
        return this.c;
    }

    @NotNull
    public final String J() {
        return this.g;
    }

    @NotNull
    public final List z() {
        return this.c;
    }

    @NotNull
    public final ModuleValue L(@NotNull String id2, long a10, @NotNull List settings) {
        long l10 = (a10 = a ^ a10) ^ 0x372D6777B196L;
        int n10 = (int)(l10 >>> 48);
        int n11 = (int)(l10 << 16 >>> 48);
        int n12 = (int)(l10 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(id2, (String)((Object)ModuleValue.a("o", (int)10620, (long)(0x7CDEB3D6C7466FDAL ^ a10))));
        Intrinsics.checkNotNullParameter(settings, (String)((Object)ModuleValue.a("o", (int)15785, (long)(0x231EB8711630FB0AL ^ a10))));
        return new ModuleValue((char)n10, id2, settings, (short)n11, n12);
    }

    public static ModuleValue c(ModuleValue bj2, char c10, short s10, String string, List list, int n10, int n11, Object object) {
        int n12;
        long l10;
        block3: {
            block4: {
                long l11 = ((long)c10 << 48 | (long)s10 << 48 >>> 16 | (long)n11 << 32 >>> 32) ^ a;
                l10 = l11 ^ 0x6B89B0D436BEL;
                CallSite callSite = ReflectionInterop.a("A", (long)8292441511342856896L, (long)l11);
                try {
                    n12 = n10 & 1;
                    if (callSite == false) break block3;
                    if (n12 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                string = bj2.g;
            }
            n12 = n10 & WatermarkWidget;
        }
        if (n12 != 0) {
            list = bj2.c;
        }
        return bj2.L(string, l10, list);
    }

    @NotNull
    public String toString() {
        long l10 = a ^ 0x7116A6B6D2FEL;
        long cfr_ignored_0 = 0x63D10CC99E9E4085L ^ l10;
        long cfr_ignoredFixall = 0x3A0FC36F01506568L ^ l10;
        return "ModuleValue(id=" + this.g + ", settings=" + this.c + ")";
    }

    public int hashCode() {
        long l10 = a ^ 0x13E54D29370AL;
        int n10 = this.g.hashCode();
        n10 = n10 * (int)f + ((Object)this.c).hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                int n10;
                block20: {
                    ModuleValue bj2;
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = a ^ 0x6023EAB1CF1BL;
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
                                        if (object instanceof ModuleValue) break block19;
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
                        bj2 = (ModuleValue)object;
                        try {
                            try {
                                bl2 = Intrinsics.areEqual(this.g, bj2.g);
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
                    bl2 = Intrinsics.areEqual(this.c, bj2.c);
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
    public static final void f(ModuleValue self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy[] lazyArray = Z;
        output.encodeStringElement(serialDesc, 0, self.g);
        output.encodeSerializableElement(serialDesc, 1, (SerializationStrategy)lazyArray[1].getValue(), self.c);
    }

    public ModuleValue(int seen0, int a10, String id2, int a11, List settings, SerializationConstructorMarker serializationConstructorMarker, short a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, JsonUtil23.H.getDescriptor());
        }
        this.g = id2;
        this.c = settings;
    }

    private static final KSerializer Y() {
        return new ArrayListSerializer(z.v);
    }

    public static final Lazy[] e() {
        return Z;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ModuleValue.a = KeyCombiner.a(4215334118448518244L, 3696080986350564266L, MethodHandles.lookup().lookupClass()).a(175251906418155L);
                    var14 = ModuleValue.a ^ 30890893953707L;
                    ModuleValue.e = new HashMap<K, V>(13);
                    ReflectionInterop.a("A", (Object)new String[4], (long)-1471978949849488744L, (long)var14);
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
                    var12_3 = new String[6];
                    var10_4 = 0;
                    var9_5 = "Lf\u00e0\u0013\u00ff\u0081\u0010\\h\u00c8\u00fa\u00b0'\u00e27\u009c\u0010\u008cxC\u00a4\u00f4\u00a8\u00bd\u00d7N:\u00efW\u008c\u0087\u00del\u0018\u00ba}\u00abq\u0091HF\u0014U!*\u007f\u00d3a\u001c\u00a3\u00a1\u00b9\u0016`N\u00d8\u00f9\u00ba\u0018\u0012:\u00b5\u0098\u00ae&\u008c\u00c9v\u00c87\nhQ>\u00d7vx\u0010\u00c0&\u00d7\u00e4\u0019";
                    var11_6 = "Lf\u00e0\u0013\u00ff\u0081\u0010\\h\u00c8\u00fa\u00b0'\u00e27\u009c\u0010\u008cxC\u00a4\u00f4\u00a8\u00bd\u00d7N:\u00efW\u008c\u0087\u00del\u0018\u00ba}\u00abq\u0091HF\u0014U!*\u007f\u00d3a\u001c\u00a3\u00a1\u00b9\u0016`N\u00d8\u00f9\u00ba\u0018\u0012:\u00b5\u0098\u00ae&\u008c\u00c9v\u00c87\nhQ>\u00d7vx\u0010\u00c0&\u00d7\u00e4\u0019".length();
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
                        var12_3[var10_4++] = ModuleValue.a(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = ",x\u009c\u00e3n\u00d9\u00b2Q\u00b7\u0007\u00b5f\u00bc\u00d1\u00ec\t\u00b4Q\u00f9\u00e4\u00ec\u00e0]\u009b\u00a0\u00dc:\u00e6/4\u00d1\u0090 \u00c2\u001d\u00e8\u008e\u00cdt\u001c\u00bf|\u009a\u00bc)\u00be\u00b3\u008b:\u00d9\u0002\u00ef\u0011,`*A\\\u00f3\bP4\u00a7\u0011\u0002";
                        var11_6 = ",x\u009c\u00e3n\u00d9\u00b2Q\u00b7\u0007\u00b5f\u00bc\u00d1\u00ec\t\u00b4Q\u00f9\u00e4\u00ec\u00e0]\u009b\u00a0\u00dc:\u00e6/4\u00d1\u0090 \u00c2\u001d\u00e8\u008e\u00cdt\u001c\u00bf|\u009a\u00bc)\u00be\u00b3\u008b:\u00d9\u0002\u00ef\u0011,`*A\\\u00f3\bP4\u00a7\u0011\u0002".length();
                        var8_7 = 32;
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
                        var12_3[var10_4++] = ModuleValue.a(var13_9).intern();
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
            ModuleValue.b = var12_3;
            ModuleValue.d = new String[6];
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
        var2_12 = 8312054341381348210L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ModuleValue.f = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        ModuleValue.R = new JsonUtil06(null);
        var16_14 = new Lazy[]{null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, Y(), ()Lkotlinx/serialization/KSerializer;)())};
        ModuleValue.Z = var16_14;
    }

    public static void y(String[] stringArray) {
        p = stringArray;
    }

    public static String[] Z() {
        return p;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2216;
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
                throw new RuntimeException("su/catlean/ModuleValue", exception);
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
            ModuleValue.d[n11] = ModuleValue.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ModuleValue.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ModuleValue" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleValue.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

