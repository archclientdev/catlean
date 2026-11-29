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
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionUtil118;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil43
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil43 a;
    @NotNull
    private static final SerialDescriptor w;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map e;

    private JsonUtil43() {
    }

    public final void W(short a10, @NotNull Encoder encoder, char a11, @NotNull ReflectionUtil118 value, int a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ b;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil43.a("p", (int)21507, (long)(0x4CAD5909F7BC81B7L ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil43.a("p", (int)18859, (long)(0x5537BC5F4DA99C1EL ^ l10))));
        SerialDescriptor serialDescriptor = w;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        ReflectionUtil118.Q(value, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final ReflectionUtil118 z(long a, @NotNull Decoder decoder) {
        block19: {
            block18: {
                block17: {
                    var4_3 = (a = JsonUtil43.b ^ a) ^ 140676760100888L;
                    Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil43.a("p", (int)11187, (long)(9210007196273348745L ^ a)));
                    var7_4 = JsonUtil43.w;
                    var8_5 = 1;
                    var10_6 = 0;
                    var11_7 = 0;
                    var12_8 = null;
                    var13_9 = decoder.beginStructure(var7_4);
                    var6_10 = ReflectionInterop.a("A", (long)3461527805877361426L, (long)a);
                    try {
                        EnumHolder135 = var13_9.decodeSequentially();
                        if (var6_10 != null) break block17;
                        if (EnumHolder135 != 0) {
                        }
                        ** GOTO lbl29
                    }
                    catch (UnknownFieldException Proxy) {
                        throw ReflectionInterop.a("A", (Object)Proxy, (long)3523727688967487318L, (long)a);
                    }
                    var11_7 = var13_9.decodeIntElement(var7_4, 0);
                    EnumHolder135 = var10_6 | 1;
                }
                var10_6 = EnumHolder135;
                var12_8 = var13_9.decodeStringElement(var7_4, 1);
                ShaderManager = var10_6 | WatermarkWidget;
                if (a <= 0L) ** GOTO lbl31
                var10_6 = ShaderManager;
                try {
                    if (var6_10 == null) break block18;
lbl29:
                    // 5 sources

                    while (true) {
                        ShaderManager = var8_5;
lbl31:
                        // WatermarkWidget sources

                        if (ShaderManager == 0) break block18;
                        break;
                    }
                }
                catch (UnknownFieldException Internal36) {
                    throw ReflectionInterop.a("A", (Object)Internal36, (long)3523727688967487318L, (long)a);
                }
                var9_11 = var13_9.decodeElementIndex(var7_4);
                do {
                    try {
                        try {
                            if (var6_10 != null) break block19;
                            ReflectionUtil156 = var9_11;
                            if (var6_10 == null) {
                            }
                            ** GOTO lbl51
                        }
                        catch (UnknownFieldException EnumHolder136) {
                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)3523727688967487318L, (long)a);
                        }
                    }
                    catch (UnknownFieldException EnumHolder137) {
                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)3523727688967487318L, (long)a);
                    }
                    {
                        ** switch (ReflectionUtil156)
                    }
lbl-1000:
                    // 1 sources

                    {
                        case -1: {
                            ReflectionUtil156 = 0;
lbl51:
                            // WatermarkWidget sources

                            var8_5 = ReflectionUtil156;
                            ReflectionUtil157 = var6_10;
                            if (a < 0L) ** GOTO lbl59
                            if (ReflectionUtil157 == null) ** GOTO lbl29
                        }
lbl55:
                        // WatermarkWidget sources

                        case 0: {
                            var11_7 = var13_9.decodeIntElement(var7_4, 0);
                            var10_6 |= 1;
                            ReflectionUtil157 = var6_10;
lbl59:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl65
                            if (ReflectionUtil157 == null) ** GOTO lbl29
                        }
lbl61:
                        // WatermarkWidget sources

                        case 1: {
                            var12_8 = var13_9.decodeStringElement(var7_4, 1);
                            var10_6 |= WatermarkWidget;
                            ReflectionUtil157 = var6_10;
lbl65:
                            // WatermarkWidget sources

                            if (ReflectionUtil157 == null) ** continue;
                        }
                    }
lbl66:
                    // WatermarkWidget sources

                } while (a <= 0L);
                throw new UnknownFieldException(var9_11);
            }
            var13_9.endStructure(var7_4);
        }
        return new ReflectionUtil118(var10_6, var11_7, var12_8, var4_3, null);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return w;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArray = new KSerializer[]{IntSerializer.INSTANCE, StringSerializer.INSTANCE};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = b ^ 0x7A662852EFF7L;
        long l11 = l10 ^ 0x2B914D823042L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 48);
        int n12 = (int)(l11 << 32 >>> 32);
        this.W((short)n10, encoder, (char)n11, (ReflectionUtil118)value, n12);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = b ^ 0x357DD8874765L;
        long l11 = l10 ^ 0x114E9004765DL;
        return this.z(l11, decoder);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil43.b = KeyCombiner.a(7851951069384090846L, 9144710608801304226L, MethodHandles.lookup().lookupClass()).a(59317684428869L);
                var9 = JsonUtil43.b ^ 114091852904528L;
                JsonUtil43.e = new HashMap<K, V>(13);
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
                var4_5 = "\u00ea\u00f5\u00ac\u00dd\u00a4\u00a1dG\u00bd\tW\u001a\u0084VQ\u00e5\u0010\u008e\u00d1\u0012\u000e9\u008a\u00ba\u00ef&\u00eb\u00d2X\\\u00af\u00ff\u00af\u0010{\u00e8\u00ad#)gJ\u0088\u00e8\"\u0012\u0000\u009a(%\u00d0";
                var6_6 = "\u00ea\u00f5\u00ac\u00dd\u00a4\u00a1dG\u00bd\tW\u001a\u0084VQ\u00e5\u0010\u008e\u00d1\u0012\u000e9\u008a\u00ba\u00ef&\u00eb\u00d2X\\\u00af\u00ff\u00af\u0010{\u00e8\u00ad#)gJ\u0088\u00e8\"\u0012\u0000\u009a(%\u00d0".length();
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
                    var7_3[var5_4++] = JsonUtil43.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "~}O\u00af\u00ecC\u00c6\u00adx\u00f7L\u00a7\u00020p\u00cb\u0093\u00ad\u0099\u00dd<\u00f0\u0098\u000b{\u0014\u009d\u00b0{\u00d4Y\u00a4 p\u00c4\u000e-\u00f4\u001fI\u00ae\u00a7u0 H\u00cd\u0004\u0011\u0012G\u00c9\u00dcn-\u00b3Kb\u001a\u0094\u00f5Z\u000f\fP";
                    var6_6 = "~}O\u00af\u00ecC\u00c6\u00adx\u00f7L\u00a7\u00020p\u00cb\u0093\u00ad\u0099\u00dd<\u00f0\u0098\u000b{\u0014\u009d\u00b0{\u00d4Y\u00a4 p\u00c4\u000e-\u00f4\u001fI\u00ae\u00a7u0 H\u00cd\u0004\u0011\u0012G\u00c9\u00dcn-\u00b3Kb\u001a\u0094\u00f5Z\u000f\fP".length();
                    var3_7 = 32;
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
                    var7_3[var5_4++] = JsonUtil43.a(var8_9).intern();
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
        JsonUtil43.c = var7_3;
        JsonUtil43.d = new String[5];
        JsonUtil43.a = new JsonUtil43();
        6572351519624998526L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.ReflectionUtil118", JsonUtil43.a, WatermarkWidget);
        var11_10.addElement("v", false);
        2254050728267714179L ^ var9;
        var11_10.addElement("clientId", false);
        JsonUtil43.w = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xA00;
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
                throw new RuntimeException("su/catlean/JsonUtil43", exception);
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
            JsonUtil43.d[n11] = JsonUtil43.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil43.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil43" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil43.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

