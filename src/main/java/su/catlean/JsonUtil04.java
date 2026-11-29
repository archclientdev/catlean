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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.ServiceConfig;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil04
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil04 Y;
    @NotNull
    private static final SerialDescriptor w;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil04() {
    }

    public final void V(short a10, @NotNull Encoder encoder, long a11, @NotNull ServiceConfig value) {
        long l10 = ((long)a10 << 48 | a11 << 16 >>> 16) ^ a;
        long l11 = l10 ^ 0x20BED1FF7DBFL;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil04.a("i", (int)20491, (long)(0x4B93C69E5986D1FAL ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil04.a("i", (int)17541, (long)(0x7243DBF557B0C573L ^ l10))));
        SerialDescriptor serialDescriptor = w;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        ServiceConfig.A(value, compositeEncoder, serialDescriptor, l11);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final ServiceConfig F(@NotNull Decoder decoder, long a) {
        block23: {
            block22: {
                block21: {
                    var4_3 = (a = JsonUtil04.a ^ a) ^ 47687613729885L;
                    Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil04.a("i", (int)4365, (long)(2865147978412656400L ^ a)));
                    var7_4 = JsonUtil04.w;
                    var8_5 = true;
                    var10_6 = 0;
                    var11_7 = null;
                    var6_8 = ReflectionInterop.a("A", (long)900017775696749993L, (long)a);
                    var12_9 = null;
                    var13_10 = decoder.beginStructure(var7_4);
                    var14_11 = ServiceConfig.s();
                    try {
                        try {
                            EnumHolder135 = var13_10;
                            if (var6_8 == false) break block21;
                            if (EnumHolder135.decodeSequentially()) {
                            }
                            ** GOTO lbl35
                        }
                        catch (UnknownFieldException Proxy) {
                            throw ReflectionInterop.a("A", (Object)Proxy, (long)869095103226501821L, (long)a);
                        }
                        EnumHolder135 = var13_10;
                    }
                    catch (UnknownFieldException ShaderManager) {
                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)869095103226501821L, (long)a);
                    }
                }
                var11_7 = EnumHolder135.decodeStringElement(var7_4, 0);
                var10_6 |= 1;
                var12_9 = var13_10.decodeSerializableElement(var7_4, 1, (DeserializationStrategy)var14_11[1].getValue(), var12_9);
                var10_6 |= WatermarkWidget;
                try {
                    Internal36 /* !! */  = var6_8;
                    if (a >= 0L) {
                        if (Internal36 /* !! */ ) break block22;
                    }
                    ** GOTO lbl37
lbl35:
                    // 5 sources

                    while (true) {
                        Internal36 /* !! */  = var8_5;
lbl37:
                        // WatermarkWidget sources

                        if (!Internal36 /* !! */ ) break block22;
                        break;
                    }
                }
                catch (UnknownFieldException ReflectionUtil156) {
                    throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)869095103226501821L, (long)a);
                }
                var9_12 = var13_10.decodeElementIndex(var7_4);
                try {
                    try {
                        EnumHolder136 /* !! */  = var6_8;
                        if (a > 0L) {
                            if (EnumHolder136 /* !! */  == false) break block23;
                            EnumHolder136 /* !! */  = (CallSite)var9_12;
                        }
                        if (a <= 0L) ** GOTO lbl61
                        if (var6_8 != false) {
                        }
                        ** GOTO lbl59
                    }
                    catch (UnknownFieldException EnumHolder137) {
                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)869095103226501821L, (long)a);
                    }
                }
                catch (UnknownFieldException ReflectionUtil157) {
                    throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)869095103226501821L, (long)a);
                }
                {
                    ** switch (EnumHolder136 /* !! */ )
                }
lbl-1000:
                // 1 sources

                {
                    case -1: {
                        RenderUtil08 = false;
lbl59:
                        // WatermarkWidget sources

                        var8_5 = RenderUtil08;
                        EnumHolder136 /* !! */  = var6_8;
lbl61:
                        // WatermarkWidget sources

                        if (a < 0L) ** GOTO lbl67
                        if (EnumHolder136 /* !! */  != false) ** GOTO lbl35
                    }
lbl63:
                    // WatermarkWidget sources

                    case 0: {
                        var11_7 = var13_10.decodeStringElement(var7_4, 0);
                        var10_6 |= 1;
                        EnumHolder136 /* !! */  = var6_8;
lbl67:
                        // WatermarkWidget sources

                        if (a < 0L) ** GOTO lbl75
                        if (EnumHolder136 /* !! */  != false) ** GOTO lbl35
                    }
lbl69:
                    // WatermarkWidget sources

                    case 1: {
                        ItemUtil10 = var13_10.decodeSerializableElement(var7_4, 1, (DeserializationStrategy)var14_11[1].getValue(), var12_9);
lbl71:
                        // WatermarkWidget sources

                        while (true) {
                            var12_9 = (List)ItemUtil10;
                            var10_6 |= WatermarkWidget;
                            EnumHolder136 /* !! */  = var6_8;
lbl75:
                            // WatermarkWidget sources

                            if (EnumHolder136 /* !! */  != false) ** continue;
                            break;
                        }
                    }
                }
lbl76:
                // WatermarkWidget sources

                ItemUtil10 = new UnknownFieldException(var9_12);
                ** while (a < 0L)
lbl78:
                // 1 sources

                throw ItemUtil10;
            }
            var13_10.endStructure(var7_4);
        }
        return new ServiceConfig(var10_6, var11_7, var4_3, var12_9, null);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return w;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArray = ServiceConfig.s();
        KSerializer[] kSerializerArray = new KSerializer[]{StringSerializer.INSTANCE, lazyArray[1].getValue()};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x4D8154E8A218L;
        long l11 = l10 ^ 0x183F1CE3B8EEL;
        int n10 = (int)(l11 >>> 48);
        long l12 = l11 << 16 >>> 16;
        this.V((short)n10, encoder, l12, (ServiceConfig)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x20CEA6283809L;
        long l11 = l10 ^ 0x71EAEAD43515L;
        return this.F(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil04.a = KeyCombiner.a(2243708490850885095L, 1646046868176587779L, MethodHandles.lookup().lookupClass()).a(152514035653049L);
                var9 = JsonUtil04.a ^ 125580447806976L;
                JsonUtil04.d = new HashMap<K, V>(13);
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
                var4_5 = " je\u00ceR\\\u00fb;\u000b\u00d3\u00ab\u00aa`\u000e\u0011s\b\u00bf\u009a\u00a7\u0004\u00c1\u00c8\u008cL6!\u00a6\u00c7\u0019\u00f2\u00bf\u0010\u00dc$<\u00f11\u0092\u00c6z\u00fd\u00e7^\u00f3\\~\u00b0%\u0010\u001c\u00031f.\u00cd\u00f8\u00a1\u0096.Z\u00d5\u0086\u00dd\f\u00cb\u0010\u00bc\u00d2EX\u00e9D\u00f2\u00a8\u00a8%#\u00f1\u00c8\u00e8\u00ac\u00d6";
                var6_6 = " je\u00ceR\\\u00fb;\u000b\u00d3\u00ab\u00aa`\u000e\u0011s\b\u00bf\u009a\u00a7\u0004\u00c1\u00c8\u008cL6!\u00a6\u00c7\u0019\u00f2\u00bf\u0010\u00dc$<\u00f11\u0092\u00c6z\u00fd\u00e7^\u00f3\\~\u00b0%\u0010\u001c\u00031f.\u00cd\u00f8\u00a1\u0096.Z\u00d5\u0086\u00dd\f\u00cb\u0010\u00bc\u00d2EX\u00e9D\u00f2\u00a8\u00a8%#\u00f1\u00c8\u00e8\u00ac\u00d6".length();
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
                    var7_3[var5_4++] = JsonUtil04.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00ec\u00a7\u00b0\u00f3t8_\u00d3\u00d8\u0095(\u00ba\u00fbs\u00e5n\u0010CEo\u00d0\u00b1\u00c9\u0083\u00cf\u00ba\u00db\u00d4\u001f\u00ed\u0010\u00c3\u009a";
                    var6_6 = "\u00ec\u00a7\u00b0\u00f3t8_\u00d3\u00d8\u0095(\u00ba\u00fbs\u00e5n\u0010CEo\u00d0\u00b1\u00c9\u0083\u00cf\u00ba\u00db\u00d4\u001f\u00ed\u0010\u00c3\u009a".length();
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
                    var7_3[var5_4++] = JsonUtil04.a(var8_9).intern();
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
        JsonUtil04.b = var7_3;
        JsonUtil04.c = new String[6];
        JsonUtil04.Y = new JsonUtil04();
        5133385339867775530L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.ServiceConfig", JsonUtil04.Y, WatermarkWidget);
        7649809859473102304L ^ var9;
        var11_10.addElement("id", false);
        373476127660414493L ^ var9;
        var11_10.addElement("modules", true);
        JsonUtil04.w = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1B05;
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
                throw new RuntimeException("su/catlean/JsonUtil04", exception);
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
            JsonUtil04.c[n11] = JsonUtil04.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil04.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil04" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil04.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

