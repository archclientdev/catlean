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
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.WidgetConfig;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil03
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil03 I;
    @NotNull
    private static final SerialDescriptor K;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil03() {
    }

    public final void J(long a10, @NotNull Encoder encoder, @NotNull WidgetConfig value) {
        long l10 = (a10 = a ^ a10) ^ 0x577D5CA46403L;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil03.a("n", (int)2819, (long)(0x69112E11E4EC6B00L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil03.a("n", (int)11726, (long)(0x159E83E59B52CDCBL ^ a10))));
        SerialDescriptor serialDescriptor = K;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        WidgetConfig.s(value, l10, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final WidgetConfig U(@NotNull Decoder decoder, long a, byte a) {
        block23: {
            block22: {
                block21: {
                    var5_4 = (a << 8 | (long)a << 56 >>> 56) ^ JsonUtil03.a;
                    var7_5 = var5_4 ^ 55487578893267L;
                    Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil03.a("n", (int)10445, (long)(6054789336796191148L ^ var5_4)));
                    var10_6 = JsonUtil03.K;
                    var11_7 = true;
                    var13_8 = 0;
                    var14_9 = null;
                    var9_10 = ReflectionInterop.a("A", (long)-4114421572176384206L, (long)var5_4);
                    var15_11 = null;
                    var16_12 = decoder.beginStructure(var10_6);
                    var17_13 = WidgetConfig.Y();
                    try {
                        try {
                            EnumHolder135 = var16_12;
                            if (var9_10 == false) break block21;
                            if (EnumHolder135.decodeSequentially()) {
                            }
                            ** GOTO lbl36
                        }
                        catch (UnknownFieldException Proxy) {
                            throw ReflectionInterop.a("A", (Object)Proxy, (long)-4146264230460033071L, (long)var5_4);
                        }
                        EnumHolder135 = var16_12;
                    }
                    catch (UnknownFieldException ShaderManager) {
                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-4146264230460033071L, (long)var5_4);
                    }
                }
                var14_9 = EnumHolder135.decodeStringElement(var10_6, 0);
                var13_8 |= 1;
                var15_11 = var16_12.decodeSerializableElement(var10_6, 1, (DeserializationStrategy)var17_13[1].getValue(), var15_11);
                var13_8 |= WatermarkWidget;
                try {
                    Internal36 /* !! */  = var9_10;
                    if (a >= 0L) {
                        if (Internal36 /* !! */ ) break block22;
                    }
                    ** GOTO lbl38
lbl36:
                    // 5 sources

                    while (true) {
                        Internal36 /* !! */  = var11_7;
lbl38:
                        // WatermarkWidget sources

                        if (!Internal36 /* !! */ ) break block22;
                        break;
                    }
                }
                catch (UnknownFieldException ReflectionUtil156) {
                    throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-4146264230460033071L, (long)var5_4);
                }
                var12_14 = var16_12.decodeElementIndex(var10_6);
                try {
                    try {
                        EnumHolder136 /* !! */  = var9_10;
                        if (a < 0) {
                            if (EnumHolder136 /* !! */  == false) break block23;
                            EnumHolder136 /* !! */  = (CallSite)var12_14;
                        }
                        if (a > 0) ** GOTO lbl62
                        if (var9_10 != false) {
                        }
                        ** GOTO lbl60
                    }
                    catch (UnknownFieldException EnumHolder137) {
                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-4146264230460033071L, (long)var5_4);
                    }
                }
                catch (UnknownFieldException ReflectionUtil157) {
                    throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-4146264230460033071L, (long)var5_4);
                }
                {
                    ** switch (EnumHolder136 /* !! */ )
                }
lbl-1000:
                // 1 sources

                {
                    case -1: {
                        RenderUtil08 = false;
lbl60:
                        // WatermarkWidget sources

                        var11_7 = RenderUtil08;
                        EnumHolder136 /* !! */  = var9_10;
lbl62:
                        // WatermarkWidget sources

                        if (a > 0) ** GOTO lbl68
                        if (EnumHolder136 /* !! */  != false) ** GOTO lbl36
                    }
lbl64:
                    // WatermarkWidget sources

                    case 0: {
                        var14_9 = var16_12.decodeStringElement(var10_6, 0);
                        var13_8 |= 1;
                        EnumHolder136 /* !! */  = var9_10;
lbl68:
                        // WatermarkWidget sources

                        if (a >= 0) ** GOTO lbl76
                        if (EnumHolder136 /* !! */  != false) ** GOTO lbl36
                    }
lbl70:
                    // WatermarkWidget sources

                    case 1: {
                        ItemUtil10 = var16_12.decodeSerializableElement(var10_6, 1, (DeserializationStrategy)var17_13[1].getValue(), var15_11);
lbl72:
                        // WatermarkWidget sources

                        while (true) {
                            var15_11 = (List)ItemUtil10;
                            var13_8 |= WatermarkWidget;
                            EnumHolder136 /* !! */  = var9_10;
lbl76:
                            // WatermarkWidget sources

                            if (EnumHolder136 /* !! */  != false) ** continue;
                            break;
                        }
                    }
                }
lbl77:
                // WatermarkWidget sources

                ItemUtil10 = new UnknownFieldException(var12_14);
                ** while (a >= 0)
lbl79:
                // 1 sources

                throw ItemUtil10;
            }
            var16_12.endStructure(var10_6);
        }
        return new WidgetConfig(var7_5, var13_8, var14_9, var15_11, null);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return K;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArray = WidgetConfig.Y();
        KSerializer[] kSerializerArray = new KSerializer[]{StringSerializer.INSTANCE, lazyArray[1].getValue()};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x555EADF25FAAL;
        long l11 = l10 ^ 0x1396284B094DL;
        this.J(l11, encoder, (WidgetConfig)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x1B11728647F7L;
        long l11 = l10 ^ 0x68322BB38070L;
        long l12 = l11 >>> 8;
        int n10 = (int)(l11 << 56 >>> 56);
        return this.U(decoder, l12, (byte)n10);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil03.a = KeyCombiner.a(216331397456505762L, 864359601608226323L, MethodHandles.lookup().lookupClass()).a(185939635439339L);
                var9 = JsonUtil03.a ^ 10088018962372L;
                JsonUtil03.d = new HashMap<K, V>(13);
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
                var4_5 = "\u00ea\u00aao\u00cc\u00d22\u0091]\u00d1e\f\u00ad\u0096\u008a\u000f\u0095$=VZ\u0003\u00d7\u00a5\u0085\u0010\u00ed\u0012\u0019\u009ee\u00a5QH\u00d9[\u0006\\\u00f9\u00bf>\u00b7\u0010\u00b1\u00d5i\u00a7\u0011\u0081Mz\u00195\u00ecM<*\u0084\u00b3\u0010\u0011\u0087\u0099b\u00f9 N\u00b7TDR\u00ec\u00baU'\u0096";
                var6_6 = "\u00ea\u00aao\u00cc\u00d22\u0091]\u00d1e\f\u00ad\u0096\u008a\u000f\u0095$=VZ\u0003\u00d7\u00a5\u0085\u0010\u00ed\u0012\u0019\u009ee\u00a5QH\u00d9[\u0006\\\u00f9\u00bf>\u00b7\u0010\u00b1\u00d5i\u00a7\u0011\u0081Mz\u00195\u00ecM<*\u0084\u00b3\u0010\u0011\u0087\u0099b\u00f9 N\u00b7TDR\u00ec\u00baU'\u0096".length();
                var3_7 = 24;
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
                    var7_3[var5_4++] = JsonUtil03.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00a0h\u00dfX\u0095\u0014\u00f8t\u00ff7\u00b3\u0016Of\u00cb\u0002\u0010\u00fd1\u00b2\u00e6\u00d9\u001a\u00a6\u00f5\u0006\u00dbfry\u00d5+\u009e";
                    var6_6 = "\u00a0h\u00dfX\u0095\u0014\u00f8t\u00ff7\u00b3\u0016Of\u00cb\u0002\u0010\u00fd1\u00b2\u00e6\u00d9\u001a\u00a6\u00f5\u0006\u00dbfry\u00d5+\u009e".length();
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
                    var7_3[var5_4++] = JsonUtil03.a(var8_9).intern();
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
        JsonUtil03.b = var7_3;
        JsonUtil03.c = new String[6];
        JsonUtil03.I = new JsonUtil03();
        2907693833269924973L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.WidgetConfig", JsonUtil03.I, WatermarkWidget);
        4047914478710310293L ^ var9;
        var11_10.addElement("id", false);
        8793792138724532288L ^ var9;
        var11_10.addElement("widgets", true);
        JsonUtil03.K = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x36E7;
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
                throw new RuntimeException("su/catlean/JsonUtil03", exception);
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
            JsonUtil03.c[n11] = JsonUtil03.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil03.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil03" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil03.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

