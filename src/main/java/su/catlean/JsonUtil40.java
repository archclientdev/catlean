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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ScreenPosition;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil40
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil40 W;
    @NotNull
    private static final SerialDescriptor A;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil40() {
    }

    public final void q(long a10, @NotNull Encoder encoder, int a11, @NotNull ScreenPosition value) {
        long l10 = (a10 << 32 | (long)a11 << 32 >>> 32) ^ a;
        long l11 = l10 ^ 0x777E5FCEFE09L;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil40.a("x", (int)4186, (long)(0x743F484AD8266FECL ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil40.a("x", (int)17082, (long)(0x4EA61F02943ABD0DL ^ l10))));
        SerialDescriptor serialDescriptor = A;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        ScreenPosition.d(l11, value, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final ScreenPosition k(short a, @NotNull Decoder decoder, int a, int a) {
        block22: {
            block23: {
                block21: {
                    block20: {
                        var5_5 = ((long)a << 48 | (long)a << 32 >>> 16 | (long)a << 48 >>> 48) ^ JsonUtil40.a;
                        var7_6 = var5_5 ^ 121582323272537L;
                        EnumHolder135 = ReflectionInterop.a("A", (long)1804553486384335325L, (long)var5_5);
                        Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil40.a("x", (int)15110, (long)(584731870364884409L ^ var5_5)));
                        var10_7 = JsonUtil40.A;
                        var11_8 = 1;
                        var9_9 = EnumHolder135;
                        var13_10 = 0;
                        var14_11 = 0.0f;
                        var15_12 = 0.0f;
                        var16_13 = decoder.beginStructure(var10_7);
                        try {
                            Proxy = var16_13.decodeSequentially();
                            if (var9_9 == null) break block20;
                            if (Proxy != 0) {
                            }
                            ** GOTO lbl30
                        }
                        catch (UnknownFieldException ShaderManager) {
                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)1841060277357406936L, (long)var5_5);
                        }
                        var14_11 = var16_13.decodeFloatElement(var10_7, 0);
                        var13_10 |= 1;
                        Internal36 = var16_13;
                        ReflectionUtil156 = var10_7;
                        if (a <= 0) break block23;
                        var15_12 = Internal36.decodeFloatElement(ReflectionUtil156, 1);
                        var13_10 |= WatermarkWidget;
                        try {
                            if (var9_9 != null) break block21;
lbl30:
                            // 5 sources

                            while (true) {
                                Proxy = var11_8;
                                break;
                            }
                        }
                        catch (UnknownFieldException EnumHolder136) {
                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)1841060277357406936L, (long)var5_5);
                        }
                    }
                    if (Proxy == 0) break block21;
                    var12_14 = var16_13.decodeElementIndex(var10_7);
                    try {
                        try {
                            if (a <= 0 || var9_9 == null) break block22;
                            EnumHolder137 = var12_14;
                            if (var9_9 != null) {
                            }
                            ** GOTO lbl52
                        }
                        catch (UnknownFieldException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)1841060277357406936L, (long)var5_5);
                        }
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)1841060277357406936L, (long)var5_5);
                    }
                    {
                        ** switch (EnumHolder137)
                    }
lbl-1000:
                    // 1 sources

                    {
                        case -1: {
                            EnumHolder137 = 0;
lbl52:
                            // WatermarkWidget sources

                            var11_8 = EnumHolder137;
                            ItemUtil10 = var9_9;
                            if (a < 0) ** GOTO lbl60
                            if (ItemUtil10 != null) ** GOTO lbl30
                        }
lbl56:
                        // WatermarkWidget sources

                        case 0: {
                            var14_11 = var16_13.decodeFloatElement(var10_7, 0);
                            var13_10 |= 1;
                            ItemUtil10 = var9_9;
lbl60:
                            // WatermarkWidget sources

                            if (a < 0) ** GOTO lbl66
                            if (ItemUtil10 != null) ** GOTO lbl30
                        }
lbl62:
                        // WatermarkWidget sources

                        case 1: {
                            var15_12 = var16_13.decodeFloatElement(var10_7, 1);
                            var13_10 |= WatermarkWidget;
                            ItemUtil10 = var9_9;
lbl66:
                            // WatermarkWidget sources

                            if (ItemUtil10 != null) ** continue;
                        }
                    }
lbl67:
                    // WatermarkWidget sources

                    if (a > 0) {
                        throw new UnknownFieldException(var12_14);
                    }
                }
                Internal36 = var16_13;
                ReflectionUtil156 = var10_7;
            }
            Internal36.endStructure(ReflectionUtil156);
        }
        try {
            v10 = new ScreenPosition(var13_10, var14_11, var15_12, var7_6, null);
            if (a >= 0 && ReflectionInterop.a("A", (long)1858280462562368675L, (long)var5_5) == null) {
                ReflectionInterop.a("A", (Object)new ModuleBase[1], (long)1796817625243204945L, (long)var5_5);
            }
        }
        catch (UnknownFieldException v11) {
            throw ReflectionInterop.a("A", (Object)v11, (long)1841060277357406936L, (long)var5_5);
        }
        return v10;
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return A;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArray = new KSerializer[]{FloatSerializer.INSTANCE, FloatSerializer.INSTANCE};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x4EE981B5DED5L;
        long l11 = l10 ^ 0x52B06241DFC1L;
        long l12 = l11 >>> 32;
        int n10 = (int)(l11 << 32 >>> 32);
        this.q(l12, encoder, n10, (ScreenPosition)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x6AC3FD0B6994L;
        long l11 = l10 ^ 0x62F2B92C718AL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        return this.k((short)n10, decoder, n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil40.a = KeyCombiner.a(1780722472025019149L, 1846479518186476033L, MethodHandles.lookup().lookupClass()).a(204269844014600L);
                var9 = JsonUtil40.a ^ 81668854636705L;
                JsonUtil40.d = new HashMap<K, V>(13);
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
                var7_3 = new String[4];
                var5_4 = 0;
                var4_5 = "\u001d\u008e\u00a9\u00de\u009cJ\r\u00c6\u009a\u00b4\u00d5ned\u00c7o\u000fQ\n\u0080\u0084\u00cf\u00a4:\u0005@\u00a8`\u00f4\u0000\u0099x\u0010.\u00d7c\b\b\u00eb\u008ax\u00d0H\u00bc\"j\u00a4\u00f0\u00ec";
                var6_6 = "\u001d\u008e\u00a9\u00de\u009cJ\r\u00c6\u009a\u00b4\u00d5ned\u00c7o\u000fQ\n\u0080\u0084\u00cf\u00a4:\u0005@\u00a8`\u00f4\u0000\u0099x\u0010.\u00d7c\b\b\u00eb\u008ax\u00d0H\u00bc\"j\u00a4\u00f0\u00ec".length();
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
                    var7_3[var5_4++] = JsonUtil40.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00879,%\u00aaL T\u001c\u0019*\u00a06:\u00a1c\u0010\u0000Y\u0004vd_u\u00a7O\u009b{Uo\u00f8}\u00e4";
                    var6_6 = "\u00879,%\u00aaL T\u001c\u0019*\u00a06:\u00a1c\u0010\u0000Y\u0004vd_u\u00a7O\u009b{Uo\u00f8}\u00e4".length();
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
                    var7_3[var5_4++] = JsonUtil40.a(var8_9).intern();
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
        JsonUtil40.b = var7_3;
        JsonUtil40.c = new String[4];
        JsonUtil40.W = new JsonUtil40();
        8040386822541186041L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.ScreenPosition", JsonUtil40.W, WatermarkWidget);
        var11_10.addElement("x", true);
        var11_10.addElement("y", true);
        JsonUtil40.A = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7EA0;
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
                throw new RuntimeException("su/catlean/JsonUtil40", exception);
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
            JsonUtil40.c[n11] = JsonUtil40.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil40.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil40" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil40.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

