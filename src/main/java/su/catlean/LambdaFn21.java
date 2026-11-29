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
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.JsonUtil08;
import su.catlean.ReflectionUtil49;
import su.catlean.DISPATCH;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.JsonUtil51;
import su.catlean.JsonUtil54;

@Serializable
public final class LambdaFn21 {
    @NotNull
    public static final JsonUtil51 a;
    @NotNull
    private final DISPATCH M;
    @NotNull
    private final ReflectionUtil49 l;
    @JvmField
    @NotNull
    private static final Lazy[] U;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final long f;

    public LambdaFn21(@NotNull DISPATCH cmd, long a10, @NotNull ReflectionUtil49 args) {
        a10 = b ^ a10;
        Intrinsics.checkNotNullParameter((Object)cmd, (String)((Object)LambdaFn21.a("k", (int)26766, (long)(0x5ADC3448EB1D56F0L ^ a10))));
        Intrinsics.checkNotNullParameter(args, (String)((Object)LambdaFn21.a("k", (int)22926, (long)(0x69182D51A5F2E7F7L ^ a10))));
        this.M = cmd;
        this.l = args;
    }

    @NotNull
    public final DISPATCH Y() {
        return this.M;
    }

    @NotNull
    public final ReflectionUtil49 z() {
        return this.l;
    }

    @NotNull
    public final DISPATCH c() {
        return this.M;
    }

    @NotNull
    public final ReflectionUtil49 H() {
        return this.l;
    }

    @NotNull
    public final LambdaFn21 n(@NotNull DISPATCH cmd, @NotNull ReflectionUtil49 args, long a10) {
        long l10 = (a10 = b ^ a10) ^ 0x58005169F751L;
        Intrinsics.checkNotNullParameter((Object)cmd, (String)((Object)LambdaFn21.a("k", (int)2035, (long)(0xA16752A102A0FA0L ^ a10))));
        Intrinsics.checkNotNullParameter(args, (String)((Object)LambdaFn21.a("k", (int)8968, (long)(0xBA05054E73F2B59L ^ a10))));
        return new LambdaFn21(cmd, l10, args);
    }

    public static LambdaFn21 A(LambdaFn21 qp2, DISPATCH hd2, long l10, ReflectionUtil49 f42, int n10, Object object) {
        int n11;
        long l11;
        block3: {
            block4: {
                l11 = (l10 = b ^ l10) ^ 0x4F2E88675AEDL;
                CallSite callSite = ReflectionInterop.a("A", (long)2823742515911789620L, (long)l10);
                try {
                    n11 = n10 & 1;
                    if (callSite != null) break block3;
                    if (n11 == 0) break block4;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
                hd2 = qp2.M;
            }
            n11 = n10 & WatermarkWidget;
        }
        if (n11 != 0) {
            f42 = qp2.l;
        }
        return qp2.n(hd2, f42, l11);
    }

    @NotNull
    public String toString() {
        long l10 = b ^ 0xA7080ABCBEDL;
        long cfr_ignored_0 = 0x37E4BE130D716A1EL ^ l10;
        long cfr_ignoredFixall = 0x4A36E9C02A5563FBL ^ l10;
        return "FramePayload(cmd=" + this.M + ", args=" + this.l + ")";
    }

    public int hashCode() {
        long l10 = b ^ 0x2872B59EAEAAL;
        int n10 = this.M.hashCode();
        n10 = n10 * (int)f + this.l.hashCode();
        return n10;
    }

    public boolean equals(@Nullable Object other) {
        boolean bl2;
        block22: {
            block23: {
                LambdaFn21 qp2;
                LambdaFn21 qp3;
                CallSite callSite;
                block20: {
                    block21: {
                        Object object;
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l10 = b ^ 0xC94898D1556L;
                                        callSite = ReflectionInterop.a("A", (long)6133863417402260996L, (long)l10);
                                        try {
                                            try {
                                                object = this;
                                                if (callSite != null) break block16;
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
                                        if (callSite != null) break block18;
                                        if (object instanceof LambdaFn21) break block19;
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
                        qp3 = (LambdaFn21)object;
                        try {
                            try {
                                qp2 = this;
                                if (callSite != null) break block20;
                                if (qp2.M == qp3.M) break block21;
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
                    qp2 = this;
                }
                try {
                    try {
                        bl2 = Intrinsics.areEqual(qp2.l, qp3.l);
                        if (callSite != null) break block22;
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
    public static final void l(LambdaFn21 self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy[] lazyArray = U;
        output.encodeSerializableElement(serialDesc, 0, (SerializationStrategy)lazyArray[0].getValue(), self.M);
        output.encodeSerializableElement(serialDesc, 1, JsonUtil08.i, self.l);
    }

    public LambdaFn21(char a10, int seen0, DISPATCH cmd, int a11, int a12, ReflectionUtil49 args, SerializationConstructorMarker serializationConstructorMarker) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ b;
        if (3 != (3 & seen0)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 3, JsonUtil54.x.getDescriptor());
        }
        this.M = cmd;
        this.l = args;
    }

    private static final KSerializer M() {
        return DISPATCH.Companion.j();
    }

    public static final Lazy[] W() {
        return U;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    LambdaFn21.b = KeyCombiner.a(8329052571814683009L, 3052630607833329730L, MethodHandles.lookup().lookupClass()).a(192756407631401L);
                    LambdaFn21.e = new HashMap<K, V>(13);
                    var5 = LambdaFn21.b ^ 4842631792143L;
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
                    var11_5 = "\u0094\u0089K\u00be\u00ad7\u00e1|\u00e7\u00cdL\u00dc\u008a\u009d[\u00d3(\b\u0012\u00b6\u00c0\u00e5\u00f3@A\u0012\u007fj\u0095\u00a3b\u00dfQ *\u00be\u008e\u0010\u0017\u00df\u00a8\u0019(\n<Q8KV\u00d9\u00c58\u008d\u00fe\u001av\u0003\u0010\u00a8J*\bd6/4\f\u00aa\u00dd\u0016\u00d0\u00b5\u0005\u00de\u0010\u00cb\u00c7\u0000\u0097\f\u00a6\u00e8\u0003\u0090\u00bc\u00e7YWM\u009b\u000b";
                    var13_6 = "\u0094\u0089K\u00be\u00ad7\u00e1|\u00e7\u00cdL\u00dc\u008a\u009d[\u00d3(\b\u0012\u00b6\u00c0\u00e5\u00f3@A\u0012\u007fj\u0095\u00a3b\u00dfQ *\u00be\u008e\u0010\u0017\u00df\u00a8\u0019(\n<Q8KV\u00d9\u00c58\u008d\u00fe\u001av\u0003\u0010\u00a8J*\bd6/4\f\u00aa\u00dd\u0016\u00d0\u00b5\u0005\u00de\u0010\u00cb\u00c7\u0000\u0097\f\u00a6\u00e8\u0003\u0090\u00bc\u00e7YWM\u009b\u000b".length();
                    var10_7 = 16;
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
                        var14_3[var12_4++] = LambdaFn21.a(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "X\u008f\u00a0|p9MN,\u0007I\u00e3,rL\u00c2\u0010\t\u0002\u001d\u00f7B&d%\u00a1+\t\u0017\u0007,\u00bd\u000f";
                        var13_6 = "X\u008f\u00a0|p9MN,\u0007I\u00e3,rL\u00c2\u0010\t\u0002\u001d\u00f7B&d%\u00a1+\t\u0017\u0007,\u00bd\u000f".length();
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
                        var14_3[var12_4++] = LambdaFn21.a(var15_9).intern();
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
            LambdaFn21.c = var14_3;
            LambdaFn21.d = new String[6];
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
        var2_12 = 9144167877209849551L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        LambdaFn21.f = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[WatermarkWidget] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        LambdaFn21.a = new JsonUtil51(null);
        var16_14 = new Lazy[]{LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<KSerializer>)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, M(), ()Lkotlinx/serialization/KSerializer;)()), null};
        LambdaFn21.U = var16_14;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x35D8;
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
                throw new RuntimeException("su/catlean/LambdaFn21", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            LambdaFn21.d[n11] = LambdaFn21.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = LambdaFn21.a(n10, l10);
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
            throw new RuntimeException("su/catlean/LambdaFn21" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LambdaFn21.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

