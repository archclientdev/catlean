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
import su.catlean.JsonUtil09;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil01
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil01 z;
    @NotNull
    private static final SerialDescriptor Z;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil01() {
    }

    public final void G(int a10, int a11, char a12, @NotNull Encoder encoder, @NotNull JsonUtil09 value) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil01.a("e", (int)169, (long)(0x69AA2F805407E8F0L ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil01.a("e", (int)31341, (long)(0x25BEF018BA219236L ^ l10))));
        SerialDescriptor serialDescriptor = Z;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        JsonUtil09.C(value, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final JsonUtil09 I(long a, @NotNull Decoder decoder) {
        block22: {
            block21: {
                block20: {
                    var4_3 = (a = JsonUtil01.a ^ a) ^ 100818532548367L;
                    EnumHolder135 = ReflectionInterop.a("A", (long)1219893055668566329L, (long)a);
                    Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil01.a("e", (int)18192, (long)(3860758841137176175L ^ a)));
                    var6_4 = EnumHolder135;
                    var7_5 = JsonUtil01.Z;
                    var8_6 = true;
                    var10_7 = 0;
                    var11_8 = null;
                    var12_9 = decoder.beginStructure(var7_5);
                    var13_10 = JsonUtil09.d();
                    try {
                        try {
                            Proxy = var12_9;
                            if (var6_4 == false) break block20;
                            if (Proxy.decodeSequentially()) {
                            }
                            ** GOTO lbl33
                        }
                        catch (UnknownFieldException ShaderManager) {
                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)1181735155635052494L, (long)a);
                        }
                        Proxy = var12_9.decodeSerializableElement(var7_5, 0, (DeserializationStrategy)var13_10[0].getValue(), var11_8);
                    }
                    catch (UnknownFieldException Internal36) {
                        throw ReflectionInterop.a("A", (Object)Internal36, (long)1181735155635052494L, (long)a);
                    }
                }
                var11_8 = (List)Proxy;
                var10_7 |= 1;
                try {
                    ReflectionUtil156 /* !! */  = var6_4;
                    if (a > 0L) {
                        if (ReflectionUtil156 /* !! */ ) break block21;
                    }
                    ** GOTO lbl35
lbl33:
                    // 4 sources

                    while (true) {
                        ReflectionUtil156 /* !! */  = var8_6;
lbl35:
                        // WatermarkWidget sources

                        if (!ReflectionUtil156 /* !! */ ) break block21;
                        break;
                    }
                }
                catch (UnknownFieldException EnumHolder136) {
                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)1181735155635052494L, (long)a);
                }
                var9_11 = var12_9.decodeElementIndex(var7_5);
                try {
                    try {
                        EnumHolder137 /* !! */  = var6_4;
                        if (a > 0L) {
                            if (EnumHolder137 /* !! */  == false) break block22;
                            EnumHolder137 /* !! */  = (CallSite)var9_11;
                        }
                        if (a <= 0L) ** GOTO lbl59
                        if (var6_4 != false) {
                        }
                        ** GOTO lbl57
                    }
                    catch (UnknownFieldException ReflectionUtil157) {
                        throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)1181735155635052494L, (long)a);
                    }
                }
                catch (UnknownFieldException RenderUtil08) {
                    throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)1181735155635052494L, (long)a);
                }
                {
                    ** switch (EnumHolder137 /* !! */ )
                }
lbl-1000:
                // 1 sources

                {
                    case -1: {
                        ItemUtil10 = false;
lbl57:
                        // WatermarkWidget sources

                        var8_6 = ItemUtil10;
                        EnumHolder137 /* !! */  = var6_4;
lbl59:
                        // WatermarkWidget sources

                        if (a < 0L) ** GOTO lbl67
                        if (EnumHolder137 /* !! */  != false) ** GOTO lbl33
                    }
lbl61:
                    // WatermarkWidget sources

                    case 0: {
                        v10 = var12_9.decodeSerializableElement(var7_5, 0, (DeserializationStrategy)var13_10[0].getValue(), var11_8);
lbl63:
                        // WatermarkWidget sources

                        while (true) {
                            var11_8 = (List)v10;
                            var10_7 |= 1;
                            EnumHolder137 /* !! */  = var6_4;
lbl67:
                            // WatermarkWidget sources

                            if (EnumHolder137 /* !! */  != false) ** continue;
                            break;
                        }
                    }
                }
lbl68:
                // WatermarkWidget sources

                v10 = new UnknownFieldException(var9_11);
                ** while (a <= 0L)
lbl70:
                // 1 sources

                throw v10;
            }
            var12_9.endStructure(var7_5);
        }
        return new JsonUtil09(var4_3, var10_7, var11_8, null);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return Z;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArray = JsonUtil09.d();
        KSerializer[] kSerializerArray = new KSerializer[]{lazyArray[0].getValue()};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x5073F4B6D2D3L;
        long l11 = l10 ^ 0x3E1200E9F27DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this.G(n10, n11, (char)n12, encoder, (JsonUtil09)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x1F8662C01046L;
        long l11 = l10 ^ 0x21817ADA01CAL;
        return this.I(l11, decoder);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil01.a = KeyCombiner.a(4440663183118277766L, 5919276588075570693L, MethodHandles.lookup().lookupClass()).a(114138514927829L);
                var9 = JsonUtil01.a ^ 108705970040964L;
                JsonUtil01.d = new HashMap<K, V>(13);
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
                var4_5 = "$\u0007\u0003\u0015VQ\u00b0\u00a9@\r\u00ac`\u00f9\u0010\u00e9\u00ad M!\fm\u00e8\u0097\u00ae u\u00ce\bx\u00b6\u008b\u00df\u001cQ\u00d34\u00d25\u00b3@7=\u0099\u00de\u0084k?\u00beF\u0010\u001aQ\"\u0080\u00bd\u00d6>\u0003_\u00f3\u001c\u0095?\u008d?\u0085";
                var6_6 = "$\u0007\u0003\u0015VQ\u00b0\u00a9@\r\u00ac`\u00f9\u0010\u00e9\u00ad M!\fm\u00e8\u0097\u00ae u\u00ce\bx\u00b6\u008b\u00df\u001cQ\u00d34\u00d25\u00b3@7=\u0099\u00de\u0084k?\u00beF\u0010\u001aQ\"\u0080\u00bd\u00d6>\u0003_\u00f3\u001c\u0095?\u008d?\u0085".length();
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
                    var7_3[var5_4++] = JsonUtil01.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "]J\u00f0\u0017\u008e\u00a4\u00b8\u00e7W\u0094\u00fe\u001dp\u00fb\u00d6t\u0010\u00d3f\u0006\u0084u\u001f\u00ca\u0089\u00e5\u00ef\u00d6u'+t\u0085";
                    var6_6 = "]J\u00f0\u0017\u008e\u00a4\u00b8\u00e7W\u0094\u00fe\u001dp\u00fb\u00d6t\u0010\u00d3f\u0006\u0084u\u001f\u00ca\u0089\u00e5\u00ef\u00d6u'+t\u0085".length();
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
                    var7_3[var5_4++] = JsonUtil01.a(var8_9).intern();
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
        JsonUtil01.b = var7_3;
        JsonUtil01.c = new String[5];
        JsonUtil01.z = new JsonUtil01();
        3678395068170914690L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.JsonUtil09", JsonUtil01.z, 1);
        1282423897878002377L ^ var9;
        var11_10.addElement("proxies", false);
        JsonUtil01.Z = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x48F7;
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
                throw new RuntimeException("su/catlean/JsonUtil01", exception);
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
            JsonUtil01.c[n11] = JsonUtil01.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil01.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil01.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

