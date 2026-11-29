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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.Bind;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil53
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil53 v;
    @NotNull
    private static final SerialDescriptor z;
    private static String w;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil53() {
    }

    public final void P(@NotNull Encoder encoder, long a10, @NotNull Bind value) {
        long l10 = (a10 = a ^ a10) ^ 0xDAD6689D9B7L;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil53.a("v", (int)26451, (long)(0x4730FFDF963ECF2BL ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil53.a("v", (int)1680, (long)(0x342298E97C0FAEEDL ^ a10))));
        SerialDescriptor serialDescriptor = z;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        Bind.b(value, compositeEncoder, l10, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final Bind h(@NotNull Decoder decoder, long a) {
        block21: {
            block22: {
                block20: {
                    block19: {
                        var4_3 = (a = JsonUtil53.a ^ a) ^ 70463859877396L;
                        Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil53.a("v", (int)31004, (long)(4440890617523902882L ^ a)));
                        var7_4 = JsonUtil53.z;
                        var8_5 = 1;
                        var10_6 = 0;
                        var11_7 = 0;
                        var12_8 = false;
                        var13_9 = false;
                        var6_10 = ReflectionInterop.a("A", (long)-1277600329678225773L, (long)a);
                        var14_11 = decoder.beginStructure(var7_4);
                        try {
                            EnumHolder135 = var14_11.decodeSequentially();
                            if (var6_10 != null) {
                                if (EnumHolder135 == 0) break block19;
                            }
                            ** GOTO lbl39
                        }
                        catch (UnknownFieldException Proxy) {
                            throw ReflectionInterop.a("A", (Object)Proxy, (long)-1280385067720209718L, (long)a);
                        }
                        var11_7 = var14_11.decodeIntElement(var7_4, 0);
                        var10_6 |= 1;
                        var12_8 = var14_11.decodeBooleanElement(var7_4, 1);
                        var10_6 |= WatermarkWidget;
                        ShaderManager = var14_11;
                        Internal36 = var7_4;
                        if (a > 0L) {
                            var13_9 = ShaderManager.decodeBooleanElement(Internal36, WatermarkWidget);
                            var10_6 |= 4;
                            try {
                                if (var6_10 != null) break block20;
                                ReflectionInterop.a("A", (Object)new int[3], (long)-1261991055109509689L, (long)a);
                            }
                            catch (UnknownFieldException ReflectionUtil156) {
                                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-1280385067720209718L, (long)a);
                            }
                        }
                        break block22;
                    }
                    block14: while (true) lbl-1000:
                    // 5 sources

                    {
                        EnumHolder135 = var8_5;
lbl39:
                        // WatermarkWidget sources

                        if (EnumHolder135 == 0) break block20;
                        var9_12 = var14_11.decodeElementIndex(var7_4);
                        try {
                            try {
                                if (var6_10 == null) break block21;
                                EnumHolder136 = var9_12;
                                if (var6_10 != null) {
                                }
                                ** GOTO lbl55
                            }
                            catch (UnknownFieldException EnumHolder137) {
                                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-1280385067720209718L, (long)a);
                            }
                        }
                        catch (UnknownFieldException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-1280385067720209718L, (long)a);
                        }
                        {
                            ** switch (EnumHolder136)
                        }
lbl-1000:
                        // 1 sources

                        {
                            case -1: {
                                EnumHolder136 = 0;
lbl55:
                                // WatermarkWidget sources

                                var8_5 = EnumHolder136;
                                RenderUtil08 = var6_10;
                                if (a <= 0L) ** GOTO lbl63
                                if (RenderUtil08 != null) ** GOTO lbl-1000
                            }
lbl59:
                            // WatermarkWidget sources

                            case 0: {
                                var11_7 = var14_11.decodeIntElement(var7_4, 0);
                                var10_6 |= 1;
                                RenderUtil08 = var6_10;
lbl63:
                                // WatermarkWidget sources

                                if (a <= 0L) ** GOTO lbl69
                                if (RenderUtil08 != null) ** GOTO lbl-1000
                            }
lbl65:
                            // WatermarkWidget sources

                            case 1: {
                                var12_8 = var14_11.decodeBooleanElement(var7_4, 1);
                                var10_6 |= WatermarkWidget;
                                RenderUtil08 = var6_10;
lbl69:
                                // WatermarkWidget sources

                                if (a <= 0L) continue block14;
                                if (RenderUtil08 != null) ** GOTO lbl-1000
                            }
lbl71:
                            // WatermarkWidget sources

                            case WatermarkWidget: {
                                var13_9 = var14_11.decodeBooleanElement(var7_4, WatermarkWidget);
                                var10_6 |= 4;
                                RenderUtil08 = var6_10;
                                if (RenderUtil08 != null) continue block14;
                            }
                        }
                        break;
                    }
lbl76:
                    // WatermarkWidget sources

                    if (a > 0L) {
                        throw new UnknownFieldException(var9_12);
                    }
                }
                ShaderManager = var14_11;
                Internal36 = var7_4;
            }
            ShaderManager.endStructure(Internal36);
        }
        return new Bind(var10_6, var11_7, var12_8, var13_9, null, var4_3);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return z;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArray = new KSerializer[]{IntSerializer.INSTANCE, BooleanSerializer.INSTANCE, BooleanSerializer.INSTANCE};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x360A81BC1281L;
        long l11 = l10 ^ 0x56FAE892B516L;
        this.P(encoder, l11, (Bind)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0xB73939595C0L;
        long l11 = l10 ^ 0x1D381087A90L;
        return this.h(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil53.a = KeyCombiner.a(1333114189947609488L, 8374172013011701984L, MethodHandles.lookup().lookupClass()).a(132464560432819L);
                var9 = JsonUtil53.a ^ 29272781752851L;
                JsonUtil53.d = new HashMap<K, V>(13);
                ReflectionInterop.a("A", null, (long)4703016783017006602L, (long)var9);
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
                var7_3 = new String[7];
                var5_4 = 0;
                var4_5 = "\u00c2J\u00ca\u00dc\u00aamA\u00cd\u00c3.ud\u00a9vl\u00c7\u0010\u00a4\u00b4o\u00f4b\u00ac\u00cdEP\u007f\f+\u00fe\u00c2d\u00ba\u0018\u0015X\u00e0(\u00c4\u00e0K\u000f\u00a3^b\\\u00ab\u00d4\u001b\u00bd\u00f2&h\u00b6\u00c9\u00da\u0004C\u0010H\u009f\u009c\u0011(\u0089\u00c1P\u0093 \u00ebY7\t\u00f9\u0007\u0010\u00a2\u00a3k\u0093\u00f57\u00b5\u0015\u009e\t\u00a3\u00ef\u00bc\u00b8\u0096{";
                var6_6 = "\u00c2J\u00ca\u00dc\u00aamA\u00cd\u00c3.ud\u00a9vl\u00c7\u0010\u00a4\u00b4o\u00f4b\u00ac\u00cdEP\u007f\f+\u00fe\u00c2d\u00ba\u0018\u0015X\u00e0(\u00c4\u00e0K\u000f\u00a3^b\\\u00ab\u00d4\u001b\u00bd\u00f2&h\u00b6\u00c9\u00da\u0004C\u0010H\u009f\u009c\u0011(\u0089\u00c1P\u0093 \u00ebY7\t\u00f9\u0007\u0010\u00a2\u00a3k\u0093\u00f57\u00b5\u0015\u009e\t\u00a3\u00ef\u00bc\u00b8\u0096{".length();
                var3_7 = 16;
                var2_8 = -1;
lbl21:
                // WatermarkWidget sources

                while (true) {
                    Internal36 = ++var2_8;
                    ReflectionUtil156 = var4_5.substring(Internal36, Internal36 + var3_7);
                    EnumHolder136 = -1;
                    break block10;
                    break;
                }
lbl26:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = JsonUtil53.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "4D\u00e6\u00a9\u00d6\u000e!\u009f\u00df\u00b9\u00e2\u00bf'5b?\u0010\u00b1\u00a8\u0088\u00f3\u00f2\u00d9\u00ed\u00b0\u0094\u00ab|\u0010L\u00bfN\u0080";
                    var6_6 = "4D\u00e6\u00a9\u00d6\u000e!\u009f\u00df\u00b9\u00e2\u00bf'5b?\u0010\u00b1\u00a8\u0088\u00f3\u00f2\u00d9\u00ed\u00b0\u0094\u00ab|\u0010L\u00bfN\u0080".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl35:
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
lbl40:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = JsonUtil53.a(var8_9).intern();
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
lbl52:
                // 1 sources

                ** continue;
            }
        }
        JsonUtil53.b = var7_3;
        JsonUtil53.c = new String[7];
        JsonUtil53.v = new JsonUtil53();
        3907990626768783830L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.Bind", JsonUtil53.v, 3);
        124656750956428944L ^ var9;
        var11_10.addElement("key", true);
        1568432970912134730L ^ var9;
        var11_10.addElement("hold", true);
        1924178218193726213L ^ var9;
        var11_10.addElement("mouse", true);
        JsonUtil53.z = var11_10;
    }

    public static void W(String string) {
        w = string;
    }

    public static String Y() {
        return w;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xFEA;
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
                throw new RuntimeException("su/catlean/JsonUtil53", exception);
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
            JsonUtil53.c[n11] = JsonUtil53.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil53.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil53" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil53.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

