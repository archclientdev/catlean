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
import org.jetbrains.annotations.NotNull;
import su.catlean.ActivitySerializer;
import su.catlean.ReflectionUtil49;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.DiscordActivity;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil08
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil08 i;
    @NotNull
    private static final SerialDescriptor O;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil08() {
    }

    public final void W(@NotNull Encoder encoder, short a10, @NotNull ReflectionUtil49 value, int a11, short a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil08.a("v", (int)17214, (long)(0x52B5F080131A3D76L ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil08.a("v", (int)6463, (long)(0x454334BE22C3E776L ^ l10))));
        SerialDescriptor serialDescriptor = O;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        ReflectionUtil49.M(value, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final ReflectionUtil49 l(short a, @NotNull Decoder decoder, int a, short a) {
        block19: {
            block18: {
                block17: {
                    var5_5 = ((long)a << 48 | (long)a << 32 >>> 16 | (long)a << 48 >>> 48) ^ JsonUtil08.a;
                    var7_6 = var5_5 ^ 102506513819216L;
                    EnumHolder135 = ReflectionInterop.a("A", (long)6395312184647119835L, (long)var5_5);
                    Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil08.a("v", (int)772, (long)(1411208195352129766L ^ var5_5)));
                    var10_7 = JsonUtil08.O;
                    var11_8 = 1;
                    var13_9 = 0;
                    var14_10 = 0;
                    var9_11 = EnumHolder135;
                    var15_12 = null;
                    var16_13 = decoder.beginStructure(var10_7);
                    try {
                        Proxy = var16_13.decodeSequentially();
                        if (var9_11 != null) break block17;
                        if (Proxy != 0) {
                        }
                        ** GOTO lbl31
                    }
                    catch (UnknownFieldException ShaderManager) {
                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)6394804301847098733L, (long)var5_5);
                    }
                    var14_10 = var16_13.decodeIntElement(var10_7, 0);
                    Proxy = var13_9 | 1;
                }
                var13_9 = Proxy;
                var15_12 = var16_13.decodeSerializableElement(var10_7, 1, ActivitySerializer.L, var15_12);
                Internal36 = var13_9 | WatermarkWidget;
                if (a > 0) ** GOTO lbl33
                var13_9 = Internal36;
                try {
                    if (var9_11 == null) break block18;
lbl31:
                    // 5 sources

                    while (true) {
                        Internal36 = var11_8;
lbl33:
                        // WatermarkWidget sources

                        if (Internal36 == 0) break block18;
                        break;
                    }
                }
                catch (UnknownFieldException ReflectionUtil156) {
                    throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)6394804301847098733L, (long)var5_5);
                }
                var12_14 = var16_13.decodeElementIndex(var10_7);
                try {
                    try {
                        if (var9_11 != null) break block19;
                        EnumHolder136 = var12_14;
                        if (var9_11 == null) {
                        }
                        ** GOTO lbl52
                    }
                    catch (UnknownFieldException EnumHolder137) {
                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)6394804301847098733L, (long)var5_5);
                    }
                }
                catch (UnknownFieldException ReflectionUtil157) {
                    throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)6394804301847098733L, (long)var5_5);
                }
                {
                    ** switch (EnumHolder136)
                }
lbl-1000:
                // 1 sources

                {
                    case -1: {
                        EnumHolder136 = 0;
lbl52:
                        // WatermarkWidget sources

                        var11_8 = EnumHolder136;
                        RenderUtil08 = var9_11;
                        if (a > 0) ** GOTO lbl60
                        if (RenderUtil08 == null) ** GOTO lbl31
                    }
lbl56:
                    // WatermarkWidget sources

                    case 0: {
                        var14_10 = var16_13.decodeIntElement(var10_7, 0);
                        var13_9 |= 1;
                        RenderUtil08 = var9_11;
lbl60:
                        // WatermarkWidget sources

                        if (a < 0) ** GOTO lbl68
                        if (RenderUtil08 == null) ** GOTO lbl31
                    }
lbl62:
                    // WatermarkWidget sources

                    case 1: {
                        ItemUtil10 = var16_13.decodeSerializableElement(var10_7, 1, ActivitySerializer.L, var15_12);
lbl64:
                        // WatermarkWidget sources

                        while (true) {
                            var15_12 = (DiscordActivity)ItemUtil10;
                            var13_9 |= WatermarkWidget;
                            RenderUtil08 = var9_11;
lbl68:
                            // WatermarkWidget sources

                            if (RenderUtil08 == null) ** continue;
                            break;
                        }
                    }
                }
lbl69:
                // WatermarkWidget sources

                ItemUtil10 = new UnknownFieldException(var12_14);
                ** while (a >= 0)
lbl71:
                // 1 sources

                throw ItemUtil10;
            }
            var16_13.endStructure(var10_7);
        }
        return new ReflectionUtil49(var13_9, var14_10, var15_12, null, var7_6);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return O;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArray = new KSerializer[]{IntSerializer.INSTANCE, ActivitySerializer.L};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x735B670C9670L;
        long l11 = l10 ^ 0x19412159C22EL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        this.W(encoder, (short)n10, (ReflectionUtil49)value, n11, (short)n12);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x69803610894DL;
        long l11 = l10 ^ 0x2A0C3E78D0BCL;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        return this.l((short)n10, decoder, n11, (short)n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil08.a = KeyCombiner.a(5806975469225401026L, 9154430757401392707L, MethodHandles.lookup().lookupClass()).a(77227938725480L);
                var9 = JsonUtil08.a ^ 78349037177546L;
                JsonUtil08.d = new HashMap<K, V>(13);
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
                var4_5 = ">\u00a2\u00af\u00c4r.\r\u00a5blbIA2_S9n\u00e7\r\r\u00e3\u008a*\u008f\u001a\u00b4\u0086\u0096\u00b9>\u00b1\u0010\u00a9\u00e2.\u00e1\u0093\u00dc\u00a2]-\u00d8~\u00c6G4\u001e \u0010y\u0004\u00b0D\u0001=B\n\u008b\u00e7\u00da\u000b\u00a7\u0090i\u00e5 \u00b6\u000b\u009e\u00e4^\u0084\u00ec+we\u00c5S\u00e0b\u00e0_\u00dfp/\u00ce\u00a1\u001a{\u00e8\u00f4\u001e\u00d9-\u0007!\u00f3\u00f8";
                var6_6 = ">\u00a2\u00af\u00c4r.\r\u00a5blbIA2_S9n\u00e7\r\r\u00e3\u008a*\u008f\u001a\u00b4\u0086\u0096\u00b9>\u00b1\u0010\u00a9\u00e2.\u00e1\u0093\u00dc\u00a2]-\u00d8~\u00c6G4\u001e \u0010y\u0004\u00b0D\u0001=B\n\u008b\u00e7\u00da\u000b\u00a7\u0090i\u00e5 \u00b6\u000b\u009e\u00e4^\u0084\u00ec+we\u00c5S\u00e0b\u00e0_\u00dfp/\u00ce\u00a1\u001a{\u00e8\u00f4\u001e\u00d9-\u0007!\u00f3\u00f8".length();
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
                    var7_3[var5_4++] = JsonUtil08.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00c8\u00b7\u009b5\u00b5g\u00eb\u00f4\u0088O\u00fb\u00b3\u00a1\u00f8\u00b6H\u0010\u00138!\u0091\u0095\u00d4n1T\u00f9\u0086\u001d\u00b6\u0085\u00ab\u0005";
                    var6_6 = "\u00c8\u00b7\u009b5\u00b5g\u00eb\u00f4\u0088O\u00fb\u00b3\u00a1\u00f8\u00b6H\u0010\u00138!\u0091\u0095\u00d4n1T\u00f9\u0086\u001d\u00b6\u0085\u00ab\u0005".length();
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
                    var7_3[var5_4++] = JsonUtil08.a(var8_9).intern();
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
        JsonUtil08.b = var7_3;
        JsonUtil08.c = new String[6];
        JsonUtil08.i = new JsonUtil08();
        4305452284088633761L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.ReflectionUtil49", JsonUtil08.i, WatermarkWidget);
        6501322847232557091L ^ var9;
        var11_10.addElement("pid", false);
        3764975918514923111L ^ var9;
        var11_10.addElement("activity", false);
        JsonUtil08.O = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2A12;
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
                throw new RuntimeException("su/catlean/JsonUtil08", exception);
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
            JsonUtil08.c[n11] = JsonUtil08.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil08.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil08" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil08.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

