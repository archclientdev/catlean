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
import su.catlean.MacroConfig;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil46
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil46 v;
    @NotNull
    private static final SerialDescriptor o;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil46() {
    }

    public final void u(@NotNull Encoder encoder, long a10, @NotNull MacroConfig value) {
        long l10 = (a10 = a ^ a10) ^ 0x4866DA2454AFL;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil46.a("f", (int)6892, (long)(0x4C7FCC909BEFB4A7L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil46.a("f", (int)10297, (long)(0x6E45BFEBF8A8677L ^ a10))));
        SerialDescriptor serialDescriptor = o;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        MacroConfig.t(value, l10, compositeEncoder, serialDescriptor);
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
    public final MacroConfig G(@NotNull Decoder decoder, long a) {
        block22: {
            block21: {
                var4_3 = (a = JsonUtil46.a ^ a) ^ 59505404761660L;
                EnumHolder135 = ReflectionInterop.a("A", (long)50570053664595129L, (long)a);
                Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil46.a("f", (int)3808, (long)(7946512644619716543L ^ a)));
                var7_4 = JsonUtil46.o;
                var8_5 = true;
                var10_6 = 0;
                var11_7 = null;
                var12_8 = null;
                var13_9 = null;
                var14_10 = decoder.beginStructure(var7_4);
                var15_11 = MacroConfig.H();
                var6_12 = EnumHolder135;
                try {
                    try {
                        Proxy = var14_10;
                        if (var6_12 != false) break block21;
                        if (!Proxy.decodeSequentially()) break block22;
                    }
                    catch (UnknownFieldException ShaderManager) {
                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)57973752889271579L, (long)a);
                    }
                    Proxy = var14_10.decodeSerializableElement(var7_4, 0, (DeserializationStrategy)var15_11[0].getValue(), var11_7);
                }
                catch (UnknownFieldException Internal36) {
                    throw ReflectionInterop.a("A", (Object)Internal36, (long)57973752889271579L, (long)a);
                }
            }
            var11_7 = (List)Proxy;
            var10_6 |= 1;
            var12_8 = var14_10.decodeSerializableElement(var7_4, 1, (DeserializationStrategy)var15_11[1].getValue(), var12_8);
            var10_6 |= WatermarkWidget;
            var13_9 = var14_10.decodeSerializableElement(var7_4, WatermarkWidget, (DeserializationStrategy)var15_11[WatermarkWidget].getValue(), var13_9);
            var10_6 |= 4;
            try {
                ReflectionUtil156 /* !! */  = var6_12;
                if (a <= 0L) ** GOTO lbl44
                if (ReflectionUtil156 /* !! */ ) {
                }
                ** GOTO lbl76
            }
            catch (UnknownFieldException EnumHolder136) {
                throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)57973752889271579L, (long)a);
            }
        }
        block16: do lbl-1000:
        // 5 sources

        {
            block25: {
                block23: {
                    ReflectionUtil156 /* !! */  = var8_5;
lbl44:
                    // WatermarkWidget sources

                    if (!ReflectionUtil156 /* !! */ ) ** GOTO lbl76
                    var9_13 = var14_10.decodeElementIndex(var7_4);
                    try {
                        try {
                            block24: {
                                EnumHolder137 /* !! */  = var6_12;
                                if (a < 0L) break block24;
                                if (EnumHolder137 /* !! */  != false) ** GOTO lbl77
                                EnumHolder137 /* !! */  = (CallSite)var9_13;
                            }
                            if (a < 0L) ** GOTO lbl69
                            if (var6_12 == false) {
                                break block23;
                            }
                            ** GOTO lbl67
                        }
                        catch (UnknownFieldException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)57973752889271579L, (long)a);
                        }
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)57973752889271579L, (long)a);
                    }
                }
                cfr_temp_0 = -2147483648;
                while (true) {
                    switch (cfr_temp_0 == -2147483648 ? EnumHolder137 /* !! */  : cfr_temp_0) {
                        case -1: {
                            ItemUtil10 = false;
lbl67:
                            // WatermarkWidget sources

                            var8_5 = ItemUtil10;
                            EnumHolder137 /* !! */  = var6_12;
lbl69:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl82
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 0: {
                            v10 = var14_10.decodeSerializableElement(var7_4, 0, (DeserializationStrategy)var15_11[0].getValue(), var11_7);
                            ** break;
                        }
                        default: {
                            break block16;
                        }
lbl76:
                        // WatermarkWidget sources

                        var14_10.endStructure(var7_4);
lbl77:
                        // WatermarkWidget sources

                        return new MacroConfig(var10_6, var11_7, var12_8, var13_9, null, var4_3);
lbl78:
                        // WatermarkWidget sources

                        while (true) {
                            var11_7 = (List)v10;
                            var10_6 |= 1;
                            EnumHolder137 /* !! */  = var6_12;
lbl82:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl89
                            cfr_temp_0 = 1;
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                            break;
                        }
                        case 1: {
                            var12_8 = var14_10.decodeSerializableElement(var7_4, 1, (DeserializationStrategy)var15_11[1].getValue(), var12_8);
                            var10_6 |= WatermarkWidget;
                            EnumHolder137 /* !! */  = var6_12;
lbl89:
                            // WatermarkWidget sources

                            if (a <= 0L) continue block16;
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case WatermarkWidget: 
                    }
                    break;
                }
                break block25;
                if (true) ** continue;
            }
            var13_9 = var14_10.decodeSerializableElement(var7_4, WatermarkWidget, (DeserializationStrategy)var15_11[WatermarkWidget].getValue(), var13_9);
            var10_6 |= 4;
            EnumHolder137 /* !! */  = var6_12;
        } while (EnumHolder137 /* !! */  == false);
        v10 = new UnknownFieldException(var9_13);
        ** while (a <= 0L)
lbl101:
        // 1 sources

        throw v10;
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return o;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArray = MacroConfig.H();
        KSerializer[] kSerializerArray = new KSerializer[]{lazyArray[0].getValue(), lazyArray[1].getValue(), lazyArray[WatermarkWidget].getValue()};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x288FB5D4B0B1L;
        long l11 = l10 ^ 0x5DFCC8E56D9L;
        this.u(encoder, l11, (MacroConfig)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x6908789E8748L;
        long l11 = l10 ^ 0x6D0C3EC58637L;
        return this.G(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil46.a = KeyCombiner.a(4353227847329644504L, 302864684986523952L, MethodHandles.lookup().lookupClass()).a(237107304276953L);
                var9 = JsonUtil46.a ^ 63991482403508L;
                JsonUtil46.d = new HashMap<K, V>(13);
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
                var4_5 = "l\u0087\u00d2\u009c\u00d5O,\u00f7\u00d5\u001b\u00e0\u00bd/0\u00a0\u00b2\u0018\u0090$-\u00ef\u00f6\u00dcu\u00ceO\u00f7\u00ef\u0098\u00baY\u00f3\\\nV\u00dd\u00e9\u000eW#F\u0018\u008b\u0087\t\u00e1\u0080(\u00b4G\u00dc\u00ac\u00c9\u0097\u00bf\Spammer\u0018\u00b9\u000b\u00eb\u00beG\u0001r\u0091\u0010\u00ee\f\u00cc\u00b3]$\u0080K\u00cb\u00f4\u00c7\u00d9\u00f5\u0011\u0018*\u0018,UU\u0093\u00c0V\u0018\u00f3\u00bfr\u007fJs\u00adMQJ\u0013t\u00fb'0\"\u0001";
                var6_6 = "l\u0087\u00d2\u009c\u00d5O,\u00f7\u00d5\u001b\u00e0\u00bd/0\u00a0\u00b2\u0018\u0090$-\u00ef\u00f6\u00dcu\u00ceO\u00f7\u00ef\u0098\u00baY\u00f3\\\nV\u00dd\u00e9\u000eW#F\u0018\u008b\u0087\t\u00e1\u0080(\u00b4G\u00dc\u00ac\u00c9\u0097\u00bf\Spammer\u0018\u00b9\u000b\u00eb\u00beG\u0001r\u0091\u0010\u00ee\f\u00cc\u00b3]$\u0080K\u00cb\u00f4\u00c7\u00d9\u00f5\u0011\u0018*\u0018,UU\u0093\u00c0V\u0018\u00f3\u00bfr\u007fJs\u00adMQJ\u0013t\u00fb'0\"\u0001".length();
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
                    var7_3[var5_4++] = JsonUtil46.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "Q\u00e3\u00dd\u0014{\u00ad\u009ej\u00ab\u00a2D\u00a5\u008f\u00fa\u00b8\u00dc 4\u00b5\u00c0\u00e6b\u007f\u0000 \u009cjP\u00f4 \u0000\u0000!a\u0002Q\u001aD\u009cGM\u00a7\u00cb\u00d0z1\u00d7\u0088\u00a4";
                    var6_6 = "Q\u00e3\u00dd\u0014{\u00ad\u009ej\u00ab\u00a2D\u00a5\u008f\u00fa\u00b8\u00dc 4\u00b5\u00c0\u00e6b\u007f\u0000 \u009cjP\u00f4 \u0000\u0000!a\u0002Q\u001aD\u009cGM\u00a7\u00cb\u00d0z1\u00d7\u0088\u00a4".length();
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
                    var7_3[var5_4++] = JsonUtil46.a(var8_9).intern();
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
        JsonUtil46.b = var7_3;
        JsonUtil46.c = new String[7];
        JsonUtil46.v = new JsonUtil46();
        4487195073239471422L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.MacroConfig", JsonUtil46.v, 3);
        858011775754765780L ^ var9;
        var11_10.addElement("settingMacros", true);
        5554909103366819209L ^ var9;
        var11_10.addElement("chatMacros", true);
        6378435080818279078L ^ var9;
        var11_10.addElement("itemMacros", true);
        JsonUtil46.o = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4823;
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
                throw new RuntimeException("su/catlean/JsonUtil46", exception);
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
            JsonUtil46.c[n11] = JsonUtil46.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil46.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil46" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil46.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

