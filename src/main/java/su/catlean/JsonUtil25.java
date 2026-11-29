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
import java.util.List;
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
import su.catlean.JsonUtil18;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil25
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil25 W;
    @NotNull
    private static final SerialDescriptor Y;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil25() {
    }

    public final void f(long a10, @NotNull Encoder encoder, @NotNull JsonUtil18 value) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil25.a("v", (int)20785, (long)(0x39525DB8C858B445L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil25.a("v", (int)784, (long)(0x642A3F92342AE666L ^ a10))));
        SerialDescriptor serialDescriptor = Y;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        JsonUtil18.E(value, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final JsonUtil18 b(int a, @NotNull Decoder decoder, int a, char a) {
        block22: {
            block21: {
                block20: {
                    var5_5 = ((long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48) ^ JsonUtil25.a;
                    EnumHolder135 = var5_5 ^ 116453219624427L;
                    var7_6 = (int)(EnumHolder135 >>> 48);
                    var8_7 = (int)(EnumHolder135 << 16 >>> 32);
                    var9_8 = (int)(EnumHolder135 << 48 >>> 48);
                    Proxy = ReflectionInterop.a("A", (long)3838999039918696780L, (long)var5_5);
                    Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil25.a("v", (int)4703, (long)(7855669210511426244L ^ var5_5)));
                    var10_9 = Proxy;
                    var11_10 = JsonUtil25.Y;
                    var12_11 = true;
                    var14_12 = 0;
                    var15_13 = null;
                    var16_14 = decoder.beginStructure(var11_10);
                    var17_15 = JsonUtil18.S();
                    try {
                        try {
                            ShaderManager = var16_14;
                            if (var10_9 != false) break block20;
                            if (ShaderManager.decodeSequentially()) {
                            }
                            ** GOTO lbl38
                        }
                        catch (UnknownFieldException Internal36) {
                            throw ReflectionInterop.a("A", (Object)Internal36, (long)3846200489665809869L, (long)var5_5);
                        }
                        ShaderManager = var16_14.decodeSerializableElement(var11_10, 0, (DeserializationStrategy)var17_15[0].getValue(), var15_13);
                    }
                    catch (UnknownFieldException ReflectionUtil156) {
                        throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)3846200489665809869L, (long)var5_5);
                    }
                }
                var15_13 = (List)ShaderManager;
                var14_12 |= 1;
                try {
                    EnumHolder136 /* !! */  = var10_9;
                    if (a > 0) {
                        if (!EnumHolder136 /* !! */ ) break block21;
                    }
                    ** GOTO lbl40
lbl38:
                    // 4 sources

                    while (true) {
                        EnumHolder136 /* !! */  = var12_11;
lbl40:
                        // WatermarkWidget sources

                        if (!EnumHolder136 /* !! */ ) break block21;
                        break;
                    }
                }
                catch (UnknownFieldException EnumHolder137) {
                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)3846200489665809869L, (long)var5_5);
                }
                var13_16 = var16_14.decodeElementIndex(var11_10);
                try {
                    try {
                        ReflectionUtil157 /* !! */  = var10_9;
                        if (a >= '\u0000') {
                            if (ReflectionUtil157 /* !! */  != false) break block22;
                            ReflectionUtil157 /* !! */  = (CallSite)var13_16;
                        }
                        if (a <= '\u0000') ** GOTO lbl64
                        if (var10_9 == false) {
                        }
                        ** GOTO lbl62
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)3846200489665809869L, (long)var5_5);
                    }
                }
                catch (UnknownFieldException ItemUtil10) {
                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)3846200489665809869L, (long)var5_5);
                }
                {
                    ** switch (ReflectionUtil157 /* !! */ )
                }
lbl-1000:
                // 1 sources

                {
                    case -1: {
                        v10 = false;
lbl62:
                        // WatermarkWidget sources

                        var12_11 = v10;
                        ReflectionUtil157 /* !! */  = var10_9;
lbl64:
                        // WatermarkWidget sources

                        if (a <= 0) ** GOTO lbl72
                        if (ReflectionUtil157 /* !! */  == false) ** GOTO lbl38
                    }
lbl66:
                    // WatermarkWidget sources

                    case 0: {
                        v11 = var16_14.decodeSerializableElement(var11_10, 0, (DeserializationStrategy)var17_15[0].getValue(), var15_13);
lbl68:
                        // WatermarkWidget sources

                        while (true) {
                            var15_13 = (List)v11;
                            var14_12 |= 1;
                            ReflectionUtil157 /* !! */  = var10_9;
lbl72:
                            // WatermarkWidget sources

                            if (ReflectionUtil157 /* !! */  == false) ** continue;
                            break;
                        }
                    }
                }
lbl73:
                // WatermarkWidget sources

                v11 = new UnknownFieldException(var13_16);
                ** while (a <= 0)
lbl75:
                // 1 sources

                throw v11;
            }
            var16_14.endStructure(var11_10);
        }
        return new JsonUtil18((short)var7_6, var14_12, var15_13, var8_7, (char)var9_8, null);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return Y;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArray = JsonUtil18.S();
        KSerializer[] kSerializerArray = new KSerializer[]{lazyArray[0].getValue()};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x26D65A1E5B71L;
        long l11 = l10 ^ 0x64732A99DA11L;
        this.f(l11, encoder, (JsonUtil18)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x3F88C2565A61L;
        long l11 = l10 ^ 0x4FF7D3956EEBL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        return this.b(n10, decoder, n11, (char)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil25.a = KeyCombiner.a(81218583556307398L, 5811167815218441347L, MethodHandles.lookup().lookupClass()).a(122390387217844L);
                var9 = JsonUtil25.a ^ 84953615039388L;
                JsonUtil25.d = new HashMap<K, V>(13);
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
                var7_3 = new String[5];
                var5_4 = 0;
                var4_5 = "\u00ae\u00de\u00e8\u001f~;\u0095\u00fez6M\u0089\n\u0012\u00f6a\u00f4j\u0015\u00a0u\u0089\u0084\OBFSTR\u00e3\u00adW\u00c0\u0011\u0096\u0001\u0010\u0092\u008e\u0083\u00a2\u00ddx\u00cb\u00feD\u00d88\u007f?kD\u00f2 \u00c5\u0094\"WatermarkWidget\u0092\u00b26\u00b5\u00d3#\u00d1\u00c2\u00be\u0000\u008e2\u0082\u008e\u0002`\u00fc\u008d\u00ec\u00ba\u0092\u0086\u00c2\u00d8}5)\"";
                var6_6 = "\u00ae\u00de\u00e8\u001f~;\u0095\u00fez6M\u0089\n\u0012\u00f6a\u00f4j\u0015\u00a0u\u0089\u0084\OBFSTR\u00e3\u00adW\u00c0\u0011\u0096\u0001\u0010\u0092\u008e\u0083\u00a2\u00ddx\u00cb\u00feD\u00d88\u007f?kD\u00f2 \u00c5\u0094\"WatermarkWidget\u0092\u00b26\u00b5\u00d3#\u00d1\u00c2\u00be\u0000\u008e2\u0082\u008e\u0002`\u00fc\u008d\u00ec\u00ba\u0092\u0086\u00c2\u00d8}5)\"".length();
                var3_7 = 32;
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
                    var7_3[var5_4++] = JsonUtil25.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u001eX\u0097+\u00cb\tO\u000f\u00cem\u0080W\u00c2h\u000f~\u0010\u0085vv\u00f3dp\u008a`;\u007f \u00ea\u00c1\u00a2\"\u00de";
                    var6_6 = "\u001eX\u0097+\u00cb\tO\u000f\u00cem\u0080W\u00c2h\u000f~\u0010\u0085vv\u00f3dp\u008a`;\u007f \u00ea\u00c1\u00a2\"\u00de".length();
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
                    var7_3[var5_4++] = JsonUtil25.a(var8_9).intern();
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
        JsonUtil25.b = var7_3;
        JsonUtil25.c = new String[5];
        JsonUtil25.W = new JsonUtil25();
        5132157318461901762L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.JsonUtil18", JsonUtil25.W, 1);
        6382918580207396877L ^ var9;
        var11_10.addElement("wayPoints", false);
        JsonUtil25.Y = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6415;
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
                throw new RuntimeException("su/catlean/JsonUtil25", exception);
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
            JsonUtil25.c[n11] = JsonUtil25.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil25.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil25" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil25.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

