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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.IPCUser;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil28
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil28 I;
    @NotNull
    private static final SerialDescriptor C;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil28() {
    }

    public final void I(@NotNull Encoder encoder, @NotNull IPCUser value, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x1180EFF69563L;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil28.a("k", (int)29750, (long)(0xA75AE03449D797L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil28.a("k", (int)19789, (long)(0x2F5F5411A2926EEFL ^ a10))));
        SerialDescriptor serialDescriptor = C;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        IPCUser.N(value, l10, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final IPCUser c(@NotNull Decoder decoder, long a) {
        block22: {
            block21: {
                block20: {
                    EnumHolder135 = (a = JsonUtil28.a ^ a) ^ 47299402596020L;
                    var4_3 = EnumHolder135 >>> 16;
                    var6_4 = (int)(EnumHolder135 << 48 >>> 48);
                    Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil28.a("k", (int)24595, (long)(3036628954594431928L ^ a)));
                    var8_5 = JsonUtil28.C;
                    var9_6 = 1;
                    var11_7 = 0;
                    var12_8 = null;
                    var13_9 = null;
                    var7_10 = ReflectionInterop.a("A", (long)-7132893646777698791L, (long)a);
                    var14_11 = null;
                    var15_12 = decoder.beginStructure(var8_5);
                    try {
                        try {
                            Proxy = var15_12;
                            if (var7_10 != null) break block20;
                            if (Proxy.decodeSequentially()) {
                            }
                            ** GOTO lbl38
                        }
                        catch (UnknownFieldException ShaderManager) {
                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-7096718660300562036L, (long)a);
                        }
                        Proxy = var15_12;
                    }
                    catch (UnknownFieldException Internal36) {
                        throw ReflectionInterop.a("A", (Object)Internal36, (long)-7096718660300562036L, (long)a);
                    }
                }
                var12_8 = Proxy.decodeStringElement(var8_5, 0);
                var11_7 |= 1;
                var13_9 = var15_12.decodeStringElement(var8_5, 1);
                var14_11 = var15_12.decodeStringElement(var8_5, WatermarkWidget);
                ReflectionUtil156 = (var11_7 |= WatermarkWidget) | 4;
                if (a <= 0L) ** GOTO lbl40
                var11_7 = ReflectionUtil156;
                try {
                    if (var7_10 == null) break block21;
lbl38:
                    // 6 sources

                    while (true) {
                        ReflectionUtil156 = var9_6;
lbl40:
                        // WatermarkWidget sources

                        if (ReflectionUtil156 == 0) break block21;
                        break;
                    }
                }
                catch (UnknownFieldException EnumHolder136) {
                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-7096718660300562036L, (long)a);
                }
                var10_13 = var15_12.decodeElementIndex(var8_5);
                do {
                    try {
                        try {
                            if (var7_10 != null) break block22;
                            EnumHolder137 = var10_13;
                            if (var7_10 == null) {
                            }
                            ** GOTO lbl60
                        }
                        catch (UnknownFieldException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-7096718660300562036L, (long)a);
                        }
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-7096718660300562036L, (long)a);
                    }
                    {
                        ** switch (EnumHolder137)
                    }
lbl-1000:
                    // 1 sources

                    {
                        case -1: {
                            EnumHolder137 = 0;
lbl60:
                            // WatermarkWidget sources

                            var9_6 = EnumHolder137;
                            ItemUtil10 = var7_10;
                            if (a <= 0L) ** GOTO lbl68
                            if (ItemUtil10 == null) ** GOTO lbl38
                        }
lbl64:
                        // WatermarkWidget sources

                        case 0: {
                            var12_8 = var15_12.decodeStringElement(var8_5, 0);
                            var11_7 |= 1;
                            ItemUtil10 = var7_10;
lbl68:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl74
                            if (ItemUtil10 == null) ** GOTO lbl38
                        }
lbl70:
                        // WatermarkWidget sources

                        case 1: {
                            var13_9 = var15_12.decodeStringElement(var8_5, 1);
                            var11_7 |= WatermarkWidget;
                            ItemUtil10 = var7_10;
lbl74:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl80
                            if (ItemUtil10 == null) ** GOTO lbl38
                        }
lbl76:
                        // WatermarkWidget sources

                        case WatermarkWidget: {
                            var14_11 = var15_12.decodeStringElement(var8_5, WatermarkWidget);
                            var11_7 |= 4;
                            ItemUtil10 = var7_10;
lbl80:
                            // WatermarkWidget sources

                            if (ItemUtil10 == null) ** continue;
                        }
                    }
lbl81:
                    // WatermarkWidget sources

                } while (a < 0L);
                throw new UnknownFieldException(var10_13);
            }
            var15_12.endStructure(var8_5);
        }
        return new IPCUser(var11_7, var12_8, var13_9, var4_3, (short)var6_4, var14_11, null);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return C;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArray = new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x357B87E82027L;
        long l11 = l10 ^ 0x3E2394B3AC19L;
        this.I(encoder, (IPCUser)value, l11);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x5169CD175810L;
        long l11 = l10 ^ 0x7B6C8FCDC423L;
        return this.c(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil28.a = KeyCombiner.a(6072107432604913707L, 5808349668221519356L, MethodHandles.lookup().lookupClass()).a(14389979315273L);
                var9 = JsonUtil28.a ^ 99610569019956L;
                JsonUtil28.d = new HashMap<K, V>(13);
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
                var4_5 = "\u00bf\u0093\u00a7Lw\u00ef3Z\u0004XlA\u00c9\u00e9;\u0091Q\u00f8\u00cbq\r\u00b5\u00a5\u00b4\u0010v\u0084\u00b7\u00ca\u0089\u00db\u0006\u0085\u00b4\u00f8\u00b7\u00b1*\u00a3\u0083=\u0010\u008d\u0016\u00f9{-M\u00fb\u0097D\u00c1\u0091)0\u00fc\u00c5\u00fd \u00ff2\u008c\u00aa)#\u0017H\u0003\u00b8\u00cb\u0006\u00edh\u00aa\u000b=77j\u00a0\u0094e6\u00e4bTv\u001e\u00fa\u0018X\u0010\u00c8zc\u00aa\u00ca\u00e0\u00d5\u00fe\u0017\u00b2\u00ad\u00e6\u00be\u009c\u0013+";
                var6_6 = "\u00bf\u0093\u00a7Lw\u00ef3Z\u0004XlA\u00c9\u00e9;\u0091Q\u00f8\u00cbq\r\u00b5\u00a5\u00b4\u0010v\u0084\u00b7\u00ca\u0089\u00db\u0006\u0085\u00b4\u00f8\u00b7\u00b1*\u00a3\u0083=\u0010\u008d\u0016\u00f9{-M\u00fb\u0097D\u00c1\u0091)0\u00fc\u00c5\u00fd \u00ff2\u008c\u00aa)#\u0017H\u0003\u00b8\u00cb\u0006\u00edh\u00aa\u000b=77j\u00a0\u0094e6\u00e4bTv\u001e\u00fa\u0018X\u0010\u00c8zc\u00aa\u00ca\u00e0\u00d5\u00fe\u0017\u00b2\u00ad\u00e6\u00be\u009c\u0013+".length();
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
                    var7_3[var5_4++] = JsonUtil28.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00b4VU\u0013\u008e\u00b0\u008d\u00d8\t\u00cd&\u00aes\u00e5\u00fa\u00c8\u0010\u0084\u00f9\u00a9\u00f7W\u00f4\u00d9\u00da\u00b8\u008a\u00db\u00cd\f\u00af\u00c0\u00cb";
                    var6_6 = "\u00b4VU\u0013\u008e\u00b0\u008d\u00d8\t\u00cd&\u00aes\u00e5\u00fa\u00c8\u0010\u0084\u00f9\u00a9\u00f7W\u00f4\u00d9\u00da\u00b8\u008a\u00db\u00cd\f\u00af\u00c0\u00cb".length();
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
                    var7_3[var5_4++] = JsonUtil28.a(var8_9).intern();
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
        JsonUtil28.b = var7_3;
        JsonUtil28.c = new String[7];
        JsonUtil28.I = new JsonUtil28();
        4290500024164040801L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.IPCUser", JsonUtil28.I, 3);
        2048663102404917229L ^ var9;
        var11_10.addElement("id", true);
        3290877950559587599L ^ var9;
        var11_10.addElement("username", true);
        8047159125538198805L ^ var9;
        var11_10.addElement("avatar", true);
        JsonUtil28.C = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2F99;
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
                throw new RuntimeException("su/catlean/JsonUtil28", exception);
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
            JsonUtil28.c[n11] = JsonUtil28.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil28.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil28" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil28.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

