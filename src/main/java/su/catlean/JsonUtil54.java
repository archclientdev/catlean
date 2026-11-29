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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import su.catlean.JsonUtil08;
import su.catlean.DISPATCH;
import su.catlean.KeyCombiner;
import su.catlean.LambdaFn21;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil54
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil54 x;
    @NotNull
    private static final SerialDescriptor q;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil54() {
    }

    public final void m(long a10, @NotNull Encoder encoder, @NotNull LambdaFn21 value) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil54.a("d", (int)2782, (long)(0x2216DB0885B6789EL ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil54.a("d", (int)29053, (long)(0x7E88ACCF5EA9033CL ^ a10))));
        SerialDescriptor serialDescriptor = q;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        LambdaFn21.l(value, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Handled duff style switch with additional control
     * Unable AutoArmor fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @NotNull
    public final LambdaFn21 p(@NotNull Decoder decoder, long a) {
        block21: {
            block20: {
                EnumHolder135 = (a = JsonUtil54.a ^ a) ^ 108041961490427L;
                var4_3 = (int)(EnumHolder135 >>> 48);
                var5_4 = (int)(EnumHolder135 << 16 >>> 32);
                var6_5 = (int)(EnumHolder135 << 48 >>> 48);
                Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil54.a("d", (int)31294, (long)(8029756648157349054L ^ a)));
                var8_6 = JsonUtil54.q;
                var9_7 = 1;
                var11_8 = 0;
                var12_9 = null;
                var13_10 = null;
                var14_11 = decoder.beginStructure(var8_6);
                var7_12 = ReflectionInterop.a("A", (long)3801557990325034970L, (long)a);
                var15_13 = LambdaFn21.W();
                try {
                    try {
                        Proxy /* !! */  = var14_11;
                        if (var7_12 != null) break block20;
                        if (!Proxy /* !! */ .decodeSequentially()) break block21;
                    }
                    catch (UnknownFieldException ShaderManager) {
                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)3814135167312957102L, (long)a);
                    }
                    Proxy /* !! */  = var14_11.decodeSerializableElement(var8_6, 0, (DeserializationStrategy)var15_13[0].getValue(), var12_9);
                }
                catch (UnknownFieldException Internal36) {
                    throw ReflectionInterop.a("A", (Object)Internal36, (long)3814135167312957102L, (long)a);
                }
            }
            var12_9 = (DISPATCH)Proxy /* !! */ ;
            var13_10 = var14_11.decodeSerializableElement(var8_6, 1, JsonUtil08.i, var13_10);
            ReflectionUtil156 = (var11_8 |= 1) | WatermarkWidget;
            if (a < 0L) ** GOTO lbl43
            var11_8 = ReflectionUtil156;
            try {
                if (var7_12 != null) {
                }
                ** GOTO lbl71
            }
            catch (UnknownFieldException EnumHolder136) {
                throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)3814135167312957102L, (long)a);
            }
        }
        block15: do lbl-1000:
        // 4 sources

        {
            block23: {
                block22: {
                    ReflectionUtil156 = var9_7;
lbl43:
                    // WatermarkWidget sources

                    if (ReflectionUtil156 == 0) ** GOTO lbl71
                    var10_14 = var14_11.decodeElementIndex(var8_6);
                    try {
                        try {
                            if (var7_12 != null) ** GOTO lbl72
                            EnumHolder137 = var10_14;
                            if (var7_12 == null) {
                                break block22;
                            }
                            ** GOTO lbl62
                        }
                        catch (UnknownFieldException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)3814135167312957102L, (long)a);
                        }
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)3814135167312957102L, (long)a);
                    }
                }
                cfr_temp_0 = -2147483648;
                while (true) {
                    switch (cfr_temp_0 == -2147483648 ? EnumHolder137 : cfr_temp_0) {
                        case -1: {
                            EnumHolder137 = 0;
lbl62:
                            // WatermarkWidget sources

                            var9_7 = EnumHolder137;
                            ItemUtil10 = var7_12;
                            if (a <= 0L) ** GOTO lbl77
                            if (ItemUtil10 == null) ** GOTO lbl-1000
                        }
                        case 0: {
                            v10 /* !! */  = var14_11.decodeSerializableElement(var8_6, 0, (DeserializationStrategy)var15_13[0].getValue(), var12_9);
                            ** break;
                        }
                        default: {
                            break block15;
                        }
lbl71:
                        // WatermarkWidget sources

                        var14_11.endStructure(var8_6);
lbl72:
                        // WatermarkWidget sources

                        return new LambdaFn21((char)var4_3, var11_8, var12_9, var5_4, var6_5, var13_10, null);
lbl73:
                        // WatermarkWidget sources

                        while (true) {
                            var12_9 = (DISPATCH)v10 /* !! */ ;
                            var11_8 |= 1;
                            ItemUtil10 = var7_12;
lbl77:
                            // WatermarkWidget sources

                            if (a <= 0L) continue block15;
                            cfr_temp_0 = 1;
                            if (ItemUtil10 == null) ** GOTO lbl-1000
                            break;
                        }
                        case 1: 
                    }
                    break;
                }
                break block23;
                if (true) ** continue;
            }
            var13_10 = var14_11.decodeSerializableElement(var8_6, 1, JsonUtil08.i, var13_10);
            var11_8 |= WatermarkWidget;
            ItemUtil10 = var7_12;
        } while (ItemUtil10 == null);
        v10 /* !! */  = new UnknownFieldException(var10_14);
        ** while (a < 0L)
lbl90:
        // 1 sources

        throw v10 /* !! */ ;
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return q;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArray = LambdaFn21.W();
        KSerializer[] kSerializerArray = new KSerializer[]{lazyArray[0].getValue(), JsonUtil08.i};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x751AC6672CD7L;
        long l11 = l10 ^ 0x2EB6C91695E2L;
        this.m(l11, encoder, (LambdaFn21)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x156F9E0B50B9L;
        long l11 = l10 ^ 0x38B601A26549L;
        return this.p(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil54.a = KeyCombiner.a(1473727088189881414L, 7129775181239848937L, MethodHandles.lookup().lookupClass()).a(66290263834628L);
                var9 = JsonUtil54.a ^ 44534361842348L;
                JsonUtil54.d = new HashMap<K, V>(13);
                var0Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                Proxy = new byte[8];
                ShaderManager = Proxy;
                Proxy[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    ShaderManager = ShaderManager;
                    ShaderManager[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[6];
                var5_4 = 0;
                var4_5 = "\u00c4~q\u00ca5\u00f2\u00aef^\u0011\u0096\u0013jv\u0004\\\u0010\u0096\u00f9%\u0096L\u00d3mE(\u00e7\u00f5w\u00a5\u007fh\u00bd\u0010AG\t\u00c9\u0017\u00b3\u0085\u00d9\u0081\u00ae\u00f7D:FreeCam\u0083\u0018g\u0007\u008c\u00f4\u001d\u000f\u008aGl\u0002/)W\u00de\u0000\u00c4\u00a9\u0089\u00eb3k\u0089>\u00bf";
                var6_6 = "\u00c4~q\u00ca5\u00f2\u00aef^\u0011\u0096\u0013jv\u0004\\\u0010\u0096\u00f9%\u0096L\u00d3mE(\u00e7\u00f5w\u00a5\u007fh\u00bd\u0010AG\t\u00c9\u0017\u00b3\u0085\u00d9\u0081\u00ae\u00f7D:FreeCam\u0083\u0018g\u0007\u008c\u00f4\u001d\u000f\u008aGl\u0002/)W\u00de\u0000\u00c4\u00a9\u0089\u00eb3k\u0089>\u00bf".length();
                var3_7 = 16;
                var2_8 = -1;
lbl20:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_8;
                    ReflectionUtil156 = var4_5.substring(Internal36, Internal36 + var3_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl25:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = JsonUtil54.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "'\u0015\u00c9\u00a25\u008e\u00e3\u009c\u00a1\u00ac.\u00c4ik\u00a4\b\u0010\u00fb\u00ed5\u00d4\u00f9R\u0005Q+\u00f1\u001e8\u0097\u001dj\u0088";
                    var6_6 = "'\u0015\u00c9\u00a25\u008e\u00e3\u009c\u00a1\u00ac.\u00c4ik\u00a4\b\u0010\u00fb\u00ed5\u00d4\u00f9R\u0005Q+\u00f1\u001e8\u0097\u001dj\u0088".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl34:
                    // WatermarkWidget sources

                    while (true) {
                        EnumHolder137 = ++var2_8;
                        ReflectionUtil156 = var4_5.substring(EnumHolder137, EnumHolder137 + var3_7);
                        EnumHolder136 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl39:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = JsonUtil54.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
        JsonUtil54.b = var7_3;
        JsonUtil54.c = new String[6];
        JsonUtil54.x = new JsonUtil54();
        6508159728884877059L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.LambdaFn21", JsonUtil54.x, WatermarkWidget);
        4914312405366570249L ^ var9;
        var11_10.addElement("cmd", false);
        3282388215959797945L ^ var9;
        var11_10.addElement("args", false);
        JsonUtil54.q = var11_10;
    }

    private static UnknownFieldException a(UnknownFieldException unknownFieldException) {
        return unknownFieldException;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4B70;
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
                throw new RuntimeException("su/catlean/JsonUtil54", exception);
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
            JsonUtil54.c[n11] = JsonUtil54.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil54.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil54" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil54.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

