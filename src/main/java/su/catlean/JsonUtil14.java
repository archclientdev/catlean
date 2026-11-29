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
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import su.catlean.ERROR;
import su.catlean.PacketPayload;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil32;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil14
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil14 o;
    @NotNull
    private static final SerialDescriptor M;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil14() {
    }

    public final void C(@NotNull Encoder encoder, @NotNull PacketPayload value, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil14.a("x", (int)32424, (long)(0x7C06472899983649L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil14.a("x", (int)28500, (long)(0x78327ED848A627B0L ^ a10))));
        SerialDescriptor serialDescriptor = M;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        PacketPayload.j(value, compositeEncoder, serialDescriptor);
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
    public final PacketPayload Y(int a, @NotNull Decoder decoder, char a, int a) {
        block23: {
            block22: {
                var5_5 = ((long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48) ^ JsonUtil14.a;
                var7_6 = var5_5 ^ 4438132197807L;
                Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil14.a("x", (int)28011, (long)(4452493625494405329L ^ var5_5)));
                var10_7 = JsonUtil14.M;
                var11_8 = 1;
                var13_9 = 0;
                var14_10 = null;
                var15_11 = null;
                var9_12 = ReflectionInterop.a("A", (long)9156652969980613641L, (long)var5_5);
                var16_13 = null;
                var17_14 = decoder.beginStructure(var10_7);
                var18_15 = PacketPayload.t();
                try {
                    try {
                        EnumHolder135 /* !! */  = var17_14;
                        if (var9_12 != null) break block22;
                        if (!EnumHolder135 /* !! */ .decodeSequentially()) break block23;
                    }
                    catch (UnknownFieldException Proxy) {
                        throw ReflectionInterop.a("A", (Object)Proxy, (long)9183891310537225279L, (long)var5_5);
                    }
                    EnumHolder135 /* !! */  = var17_14.decodeNullableSerializableElement(var10_7, 0, (DeserializationStrategy)var18_15[0].getValue(), var14_10);
                }
                catch (UnknownFieldException ShaderManager) {
                    throw ReflectionInterop.a("A", (Object)ShaderManager, (long)9183891310537225279L, (long)var5_5);
                }
            }
            var14_10 = (ERROR)EnumHolder135 /* !! */ ;
            var13_9 |= 1;
            var15_11 = var17_14.decodeNullableSerializableElement(var10_7, 1, (DeserializationStrategy)var18_15[1].getValue(), var15_11);
            var13_9 |= WatermarkWidget;
            var16_13 = var17_14.decodeSerializableElement(var10_7, WatermarkWidget, JsonUtil32.T, var16_13);
            var13_9 |= 4;
            try {
                block25: {
                    Internal36 = var9_12;
                    if (a < '\u0000') break block25;
                    if (Internal36 == null) ** GOTO lbl74
                    Internal36 = new int[WatermarkWidget];
                }
                ReflectionInterop.a("A", (Object)Internal36, (long)9155687400916761780L, (long)var5_5);
            }
            catch (UnknownFieldException ReflectionUtil156) {
                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)9183891310537225279L, (long)var5_5);
            }
        }
        block16: do lbl-1000:
        // 5 sources

        {
            block26: {
                block24: {
                    if (var11_8 == 0) ** GOTO lbl74
                    var12_16 = var17_14.decodeElementIndex(var10_7);
                    try {
                        try {
                            if (var9_12 != null) ** GOTO lbl75
                            EnumHolder136 = var12_16;
                            if (var9_12 == null) {
                                break block24;
                            }
                            ** GOTO lbl65
                        }
                        catch (UnknownFieldException EnumHolder137) {
                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)9183891310537225279L, (long)var5_5);
                        }
                    }
                    catch (UnknownFieldException ReflectionUtil157) {
                        throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)9183891310537225279L, (long)var5_5);
                    }
                }
                cfr_temp_0 = -2147483648;
                while (true) {
                    switch (cfr_temp_0 == -2147483648 ? EnumHolder136 : cfr_temp_0) {
                        case -1: {
                            EnumHolder136 = 0;
lbl65:
                            // WatermarkWidget sources

                            var11_8 = EnumHolder136;
                            RenderUtil08 = var9_12;
                            if (a < 0) ** GOTO lbl80
                            if (RenderUtil08 == null) ** GOTO lbl-1000
                        }
                        case 0: {
                            ItemUtil10 /* !! */  = var17_14.decodeNullableSerializableElement(var10_7, 0, (DeserializationStrategy)var18_15[0].getValue(), var14_10);
                            ** break;
                        }
                        default: {
                            break block16;
                        }
lbl74:
                        // WatermarkWidget sources

                        var17_14.endStructure(var10_7);
lbl75:
                        // WatermarkWidget sources

                        return new PacketPayload(var13_9, var14_10, var15_11, var16_13, var7_6, null);
lbl76:
                        // WatermarkWidget sources

                        while (true) {
                            var14_10 = (ERROR)ItemUtil10 /* !! */ ;
                            var13_9 |= 1;
                            RenderUtil08 = var9_12;
lbl80:
                            // WatermarkWidget sources

                            if (a <= 0) ** GOTO lbl87
                            cfr_temp_0 = 1;
                            if (RenderUtil08 == null) ** GOTO lbl-1000
                            break;
                        }
                        case 1: {
                            var15_11 = var17_14.decodeNullableSerializableElement(var10_7, 1, (DeserializationStrategy)var18_15[1].getValue(), var15_11);
                            var13_9 |= WatermarkWidget;
                            RenderUtil08 = var9_12;
lbl87:
                            // WatermarkWidget sources

                            if (a < 0) continue block16;
                            if (RenderUtil08 == null) ** GOTO lbl-1000
                        }
                        case WatermarkWidget: 
                    }
                    break;
                }
                break block26;
                if (true) ** continue;
            }
            var16_13 = var17_14.decodeSerializableElement(var10_7, WatermarkWidget, JsonUtil32.T, var16_13);
            var13_9 |= 4;
            RenderUtil08 = var9_12;
        } while (RenderUtil08 == null);
        ItemUtil10 /* !! */  = new UnknownFieldException(var12_16);
        ** while (a <= 0)
lbl99:
        // 1 sources

        throw ItemUtil10 /* !! */ ;
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return M;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArray = PacketPayload.t();
        KSerializer[] kSerializerArray = new KSerializer[]{BuiltinSerializersKt.getNullable((KSerializer)lazyArray[0].getValue()), BuiltinSerializersKt.getNullable((KSerializer)lazyArray[1].getValue()), JsonUtil32.T};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x34C2B8EC749AL;
        long l11 = l10 ^ 0x7D1771BD2FE0L;
        this.C(encoder, (PacketPayload)value, l11);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x1B343665C70EL;
        long l11 = l10 ^ 0x1968D8ABB92DL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        return this.Y(n10, decoder, (char)n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil14.a = KeyCombiner.a(2544402652200037345L, 5365632566986770155L, MethodHandles.lookup().lookupClass()).a(108756050839006L);
                var9 = JsonUtil14.a ^ 76696912116497L;
                JsonUtil14.d = new HashMap<K, V>(13);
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
                var4_5 = "?\u00f5,\u001dIB^\u00e7\u00f1\u00f3\n\u0099\u0096\u00ae\u00862\u0010_\u00c4#\u009c[\u0093b\u00ad\u009d\u000e=}\u00b8\b\u009b.\u0010\u00d6GJs\u00e4g\u00ec\u00fc}v\u00dc\u00c0\u00a2l\u00e4\u00e7\u0010\u00aeB&\u00fd\u00fe)\u00cc\u00c9\u00eb\u00c7!\u00b2\u007f\u0004\u00a9[\u00104[\u00a4HW\u00d8\u00a7\u0005\u00b9\u00c0\u0000\u0088e\u0083\u00f7\u00a2";
                var6_6 = "?\u00f5,\u001dIB^\u00e7\u00f1\u00f3\n\u0099\u0096\u00ae\u00862\u0010_\u00c4#\u009c[\u0093b\u00ad\u009d\u000e=}\u00b8\b\u009b.\u0010\u00d6GJs\u00e4g\u00ec\u00fc}v\u00dc\u00c0\u00a2l\u00e4\u00e7\u0010\u00aeB&\u00fd\u00fe)\u00cc\u00c9\u00eb\u00c7!\u00b2\u007f\u0004\u00a9[\u00104[\u00a4HW\u00d8\u00a7\u0005\u00b9\u00c0\u0000\u0088e\u0083\u00f7\u00a2".length();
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
                    var7_3[var5_4++] = JsonUtil14.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "/\u00a9\r\u00a6\u00a1\u00c9`\u00b08[%\u00fc[1z\u0084,\u00f9d_\u000f\u0013\u009d\u000f\u00a4\u00f1I\u00c3\u0086S\u00ea\u00c9\u0010\u00b7[4\u00bf6/\u0083\u0082v\u00bbsx\u00cf\u00fd3\u0092";
                    var6_6 = "/\u00a9\r\u00a6\u00a1\u00c9`\u00b08[%\u00fc[1z\u0084,\u00f9d_\u000f\u0013\u009d\u000f\u00a4\u00f1I\u00c3\u0086S\u00ea\u00c9\u0010\u00b7[4\u00bf6/\u0083\u0082v\u00bbsx\u00cf\u00fd3\u0092".length();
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
                    var7_3[var5_4++] = JsonUtil14.a(var8_9).intern();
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
        JsonUtil14.b = var7_3;
        JsonUtil14.c = new String[7];
        JsonUtil14.o = new JsonUtil14();
        3841974879518683060L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.PacketPayload", JsonUtil14.o, 3);
        764284530304096911L ^ var9;
        var11_10.addElement("evt", false);
        458501398759883647L ^ var9;
        var11_10.addElement("cmd", false);
        3492319776258460993L ^ var9;
        var11_10.addElement("data", false);
        JsonUtil14.M = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1398;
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
                throw new RuntimeException("su/catlean/JsonUtil14", exception);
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
            JsonUtil14.c[n11] = JsonUtil14.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil14.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil14" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil14.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

