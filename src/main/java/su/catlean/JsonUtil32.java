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
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.IPCUser;
import su.catlean.PacketData;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil28;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil32
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil32 T;
    @NotNull
    private static final SerialDescriptor F;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil32() {
    }

    public final void Q(@NotNull Encoder encoder, long a10, @NotNull PacketData value) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil32.a("x", (int)8696, (long)(0x44862E3922F4F3FAL ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil32.a("x", (int)29935, (long)(0x5A07EF950E0CA6E8L ^ a10))));
        SerialDescriptor serialDescriptor = F;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        PacketData.F(value, compositeEncoder, serialDescriptor);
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
    public final PacketData f(@NotNull Decoder decoder, long a) {
        block25: {
            block24: {
                var4_3 = (a = JsonUtil32.a ^ a) ^ 121822546138016L;
                EnumHolder135 = ReflectionInterop.a("A", (long)-903283919129683859L, (long)a);
                Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil32.a("x", (int)1409, (long)(5760989814730783455L ^ a)));
                var7_4 = JsonUtil32.F;
                var8_5 = 1;
                var10_6 = 0;
                var11_7 = null;
                var12_8 = null;
                var13_9 = null;
                var14_10 = decoder.beginStructure(var7_4);
                var6_11 = EnumHolder135;
                try {
                    try {
                        Proxy = var14_10;
                        if (var6_11 != null) break block24;
                        if (!Proxy.decodeSequentially()) break block25;
                    }
                    catch (UnknownFieldException ShaderManager) {
                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-888431730495510000L, (long)a);
                    }
                    Proxy = var14_10.decodeNullableSerializableElement(var7_4, 0, JsonUtil28.I, var11_7);
                }
                catch (UnknownFieldException Internal36) {
                    throw ReflectionInterop.a("A", (Object)Internal36, (long)-888431730495510000L, (long)a);
                }
            }
            var11_7 = (IPCUser)Proxy;
            var10_6 |= 1;
            var12_8 = var14_10.decodeNullableSerializableElement(var7_4, 1, IntSerializer.INSTANCE, var12_8);
            var13_9 = var14_10.decodeNullableSerializableElement(var7_4, WatermarkWidget, StringSerializer.INSTANCE, var13_9);
            ReflectionUtil156 = (var10_6 |= WatermarkWidget) | 4;
            if (a <= 0L) ** GOTO lbl42
            var10_6 = ReflectionUtil156;
            try {
                if (var6_11 != null) {
                }
                ** GOTO lbl70
            }
            catch (UnknownFieldException EnumHolder136) {
                throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-888431730495510000L, (long)a);
            }
        }
        block18: do lbl-1000:
        // 5 sources

        {
            block27: {
                block26: {
                    ReflectionUtil156 = var8_5;
lbl42:
                    // WatermarkWidget sources

                    if (ReflectionUtil156 == 0) ** GOTO lbl70
                    var9_12 = var14_10.decodeElementIndex(var7_4);
                    try {
                        try {
                            if (a < 0L || var6_11 != null) ** GOTO lbl71
                            EnumHolder137 = var9_12;
                            if (var6_11 == null) {
                                break block26;
                            }
                            ** GOTO lbl61
                        }
                        catch (UnknownFieldException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-888431730495510000L, (long)a);
                        }
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-888431730495510000L, (long)a);
                    }
                }
                cfr_temp_0 = -2147483648;
                while (true) {
                    switch (cfr_temp_0 == -2147483648 ? EnumHolder137 : cfr_temp_0) {
                        case -1: {
                            EnumHolder137 = 0;
lbl61:
                            // WatermarkWidget sources

                            var8_5 = EnumHolder137;
                            ItemUtil10 = var6_11;
                            if (a < 0L) ** GOTO lbl85
                            if (ItemUtil10 == null) ** GOTO lbl-1000
                        }
                        case 0: {
                            v10 = var14_10.decodeNullableSerializableElement(var7_4, 0, JsonUtil28.I, var11_7);
                            ** break;
                        }
                        default: {
                            break block18;
                        }
lbl70:
                        // WatermarkWidget sources

                        var14_10.endStructure(var7_4);
lbl71:
                        // WatermarkWidget sources

                        try {
                            v11 = new PacketData(var10_6, var11_7, var12_8, var4_3, var13_9, null);
                            v12 = ReflectionInterop.a("A", (long)-895960128477006086L, (long)a);
                            if (a >= 0L) {
                                if (v12 != null) return v11;
                                v12 = new int[5];
                            }
                            ReflectionInterop.a("A", (Object)v12, (long)-903440923604669875L, (long)a);
                            return v11;
                        }
                        catch (UnknownFieldException v13) {
                            throw ReflectionInterop.a("A", (Object)v13, (long)-888431730495510000L, (long)a);
                        }
lbl81:
                        // WatermarkWidget sources

                        while (true) {
                            var11_7 = (IPCUser)v10;
                            var10_6 |= 1;
                            ItemUtil10 = var6_11;
lbl85:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl92
                            cfr_temp_0 = 1;
                            if (ItemUtil10 == null) ** GOTO lbl-1000
                            break;
                        }
                        case 1: {
                            var12_8 = var14_10.decodeNullableSerializableElement(var7_4, 1, IntSerializer.INSTANCE, var12_8);
                            var10_6 |= WatermarkWidget;
                            ItemUtil10 = var6_11;
lbl92:
                            // WatermarkWidget sources

                            if (a < 0L) continue block18;
                            if (ItemUtil10 == null) ** GOTO lbl-1000
                        }
                        case WatermarkWidget: 
                    }
                    break;
                }
                break block27;
                if (true) ** continue;
            }
            var13_9 = var14_10.decodeNullableSerializableElement(var7_4, WatermarkWidget, StringSerializer.INSTANCE, var13_9);
            var10_6 |= 4;
            ItemUtil10 = var6_11;
        } while (ItemUtil10 == null);
        v10 = new UnknownFieldException(var9_12);
        ** while (a <= 0L)
lbl104:
        // 1 sources

        throw v10;
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return F;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArray = new KSerializer[]{BuiltinSerializersKt.getNullable(JsonUtil28.I), BuiltinSerializersKt.getNullable(IntSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x2AE7A67AA50EL;
        long l11 = l10 ^ 0x78DAE6F77A13L;
        this.Q(encoder, l11, (PacketData)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x24C4869219DEL;
        long l11 = l10 ^ 0x35CB6B97EB99L;
        return this.f(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil32.a = KeyCombiner.a(7366454815608982694L, 7660902256410094988L, MethodHandles.lookup().lookupClass()).a(55854045073696L);
                var9 = JsonUtil32.a ^ 125318680395395L;
                JsonUtil32.d = new HashMap<K, V>(13);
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
                var4_5 = "7\u0081\u00db6d\u00c2)\u0018\u0093f\u008a^\u0090@q\u0090\u0010]@\u00ca\u00e7>\u0007\u00be\u00c7\u00d2\u00fbT\u00a0s\u00bc%i U\u00f2\u0006Q7v\u008bq&\u00c9E\u00dc:\u001d\u00ad]-]:\u0098\u00a07\u00fe2\u00b9\u00e8?)\u00d44\u00ebB\u0010\u00bc+\u0089\u001a\u00bf\u00b1\u00d9!\u0091\u00c2\u00fc\u0017{=;l\u0010\u00de\u0088+\u00f5l\u0000\u00e1\u00b7AJ\u0011\u00d2\u00ea\u000f\u00837";
                var6_6 = "7\u0081\u00db6d\u00c2)\u0018\u0093f\u008a^\u0090@q\u0090\u0010]@\u00ca\u00e7>\u0007\u00be\u00c7\u00d2\u00fbT\u00a0s\u00bc%i U\u00f2\u0006Q7v\u008bq&\u00c9E\u00dc:\u001d\u00ad]-]:\u0098\u00a07\u00fe2\u00b9\u00e8?)\u00d44\u00ebB\u0010\u00bc+\u0089\u001a\u00bf\u00b1\u00d9!\u0091\u00c2\u00fc\u0017{=;l\u0010\u00de\u0088+\u00f5l\u0000\u00e1\u00b7AJ\u0011\u00d2\u00ea\u000f\u00837".length();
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
                    var7_3[var5_4++] = JsonUtil32.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u009a'\u00d3\u0013'\u00fe} d\u00b9i\u0003a6\u0097\u0004\u0010]\u00a8\u00e2n?\u00c6\u00a6X\u00c3\u009di\u00bc\u00bd1\u009f\u0091";
                    var6_6 = "\u009a'\u00d3\u0013'\u00fe} d\u00b9i\u0003a6\u0097\u0004\u0010]\u00a8\u00e2n?\u00c6\u00a6X\u00c3\u009di\u00bc\u00bd1\u009f\u0091".length();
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
                    var7_3[var5_4++] = JsonUtil32.a(var8_9).intern();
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
        JsonUtil32.b = var7_3;
        JsonUtil32.c = new String[7];
        JsonUtil32.T = new JsonUtil32();
        4754756536588808296L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.PacketData", JsonUtil32.T, 3);
        6341590222252029499L ^ var9;
        var11_10.addElement("user", false);
        6611079003277498285L ^ var9;
        var11_10.addElement("code", false);
        4298963791905728964L ^ var9;
        var11_10.addElement("message", false);
        JsonUtil32.F = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xD1F;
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
                throw new RuntimeException("su/catlean/JsonUtil32", exception);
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
            JsonUtil32.c[n11] = JsonUtil32.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil32.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil32" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil32.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

