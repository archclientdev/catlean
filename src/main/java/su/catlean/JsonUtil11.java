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
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.InventorySnapshot;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil11
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil11 c;
    @NotNull
    private static final SerialDescriptor l;
    private static final long a;
    private static final String[] b;
    private static final String[] d;
    private static final Map e;

    private JsonUtil11() {
    }

    public final void T(@NotNull Encoder encoder, long a10, @NotNull InventorySnapshot value) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil11.a("p", (int)16360, (long)(0x593C2F54486382EAL ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil11.a("p", (int)25274, (long)(0x8076CC1B3CC5FBEL ^ a10))));
        SerialDescriptor serialDescriptor = l;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        InventorySnapshot.S(value, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final InventorySnapshot u(long a, @NotNull Decoder decoder) {
        block24: {
            block23: {
                block22: {
                    block21: {
                        var4_3 = (a = JsonUtil11.a ^ a) ^ 95346064146079L;
                        EnumHolder135 = ReflectionInterop.a("A", (long)8228572538479980303L, (long)a);
                        Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil11.a("p", (int)23817, (long)(3996937723358416139L ^ a)));
                        var7_4 = JsonUtil11.l;
                        var8_5 = 1;
                        var10_6 = 0;
                        var11_7 = null;
                        var12_8 = null;
                        var13_9 = decoder.beginStructure(var7_4);
                        var6_10 = EnumHolder135;
                        var14_11 = InventorySnapshot.x();
                        try {
                            try {
                                Proxy = var13_9;
                                if (var6_10 == null) break block21;
                                if (!Proxy.decodeSequentially()) break block22;
                            }
                            catch (UnknownFieldException ShaderManager) {
                                throw ReflectionInterop.a("A", (Object)ShaderManager, (long)8356361819959833267L, (long)a);
                            }
                            Proxy = var13_9;
                        }
                        catch (UnknownFieldException Internal36) {
                            throw ReflectionInterop.a("A", (Object)Internal36, (long)8356361819959833267L, (long)a);
                        }
                    }
                    var11_7 = Proxy.decodeStringElement(var7_4, 0);
                    var10_6 |= 1;
                    var12_8 = var13_9.decodeSerializableElement(var7_4, 1, (DeserializationStrategy)var14_11[1].getValue(), var12_8);
                    var10_6 |= WatermarkWidget;
                    try {
                        ReflectionUtil156 = var6_10;
                        if (a >= 0L) {
                            if (ReflectionUtil156 != null) break block23;
                            ReflectionUtil156 = new int[5];
                        }
                        ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)8230236456136520076L, (long)a);
                    }
                    catch (UnknownFieldException EnumHolder136) {
                        throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)8356361819959833267L, (long)a);
                    }
                }
                block15: while (var8_5 != 0) {
                    var9_12 = var13_9.decodeElementIndex(var7_4);
                    try {
                        try {
                            if (var6_10 == null) break block24;
                            EnumHolder137 = var9_12;
                            if (var6_10 != null) {
                            }
                            ** GOTO lbl56
                        }
                        catch (UnknownFieldException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)8356361819959833267L, (long)a);
                        }
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)8356361819959833267L, (long)a);
                    }
                    {
                        ** switch (EnumHolder137)
                    }
lbl-1000:
                    // 1 sources

                    {
                        case -1: {
                            EnumHolder137 = 0;
lbl56:
                            // WatermarkWidget sources

                            var8_5 = EnumHolder137;
                            ItemUtil10 = var6_10;
                            if (a > 0L) {
                                if (ItemUtil10 != null) continue block15;
                            }
                            ** GOTO lbl65
                        }
lbl61:
                        // WatermarkWidget sources

                        case 0: {
                            var11_7 = var13_9.decodeStringElement(var7_4, 0);
                            var10_6 |= 1;
                            ItemUtil10 = var6_10;
lbl65:
                            // WatermarkWidget sources

                            if (a >= 0L) {
                                if (ItemUtil10 != null) continue block15;
                            }
                            ** GOTO lbl74
                        }
lbl68:
                        // WatermarkWidget sources

                        case 1: {
                            v10 = var13_9.decodeSerializableElement(var7_4, 1, (DeserializationStrategy)var14_11[1].getValue(), var12_8);
                            while (true) {
                                var12_8 = (Map)v10;
                                var10_6 |= WatermarkWidget;
                                ItemUtil10 = var6_10;
lbl74:
                                // WatermarkWidget sources

                                if (ItemUtil10 != null) ** break;
                                break;
                            }
                        }
                    }
lbl75:
                    // WatermarkWidget sources

                    v10 = new UnknownFieldException(var9_12);
                    if (a < 0L) ** continue;
                    throw v10;
                }
            }
            var13_9.endStructure(var7_4);
        }
        return new InventorySnapshot(var10_6, var11_7, var12_8, var4_3, null);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return l;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArray = InventorySnapshot.x();
        KSerializer[] kSerializerArray = new KSerializer[]{StringSerializer.INSTANCE, lazyArray[1].getValue()};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x102FA54C842L;
        long l11 = l10 ^ 0x3E7F5967D65DL;
        this.T(encoder, l11, (InventorySnapshot)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x72993AD1B7EL;
        long l11 = l10 ^ 0x20285A366865L;
        return this.u(l11, decoder);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil11.a = KeyCombiner.a(2807704878602703849L, 2659473907005421138L, MethodHandles.lookup().lookupClass()).a(272908454064784L);
                var9 = JsonUtil11.a ^ 128164733528041L;
                JsonUtil11.e = new HashMap<K, V>(13);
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
                var4_5 = "Uwz\u00e0M\u0087\u00ee*\u00c2r\u0014:\u00cde\u008b\u009e\u0010\u00ea\u0085\u00bd`\r\u00f5|\u00b3\u00bc\u00833'WatermarkWidget\u009a\u00dc\u008a\u0010B\u00b0\u0017\u0018s\u0094\u00e6\u00b6\u00c4b\u0014\u00f5\u00eb\u0085\u0017\u00db \u00cc\u00adE\u0017\u0094\u00b1G\u00fb\b\u0086\u00a0K\u00e1\u009d\u00a6\u00a7\u00d9\u0088\u00bd\u00cf\u00ed\u00ec}?\u00c2\u008b\u001b^j\u00b1u\u00bd";
                var6_6 = "Uwz\u00e0M\u0087\u00ee*\u00c2r\u0014:\u00cde\u008b\u009e\u0010\u00ea\u0085\u00bd`\r\u00f5|\u00b3\u00bc\u00833'WatermarkWidget\u009a\u00dc\u008a\u0010B\u00b0\u0017\u0018s\u0094\u00e6\u00b6\u00c4b\u0014\u00f5\u00eb\u0085\u0017\u00db \u00cc\u00adE\u0017\u0094\u00b1G\u00fb\b\u0086\u00a0K\u00e1\u009d\u00a6\u00a7\u00d9\u0088\u00bd\u00cf\u00ed\u00ec}?\u00c2\u008b\u001b^j\u00b1u\u00bd".length();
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
                    var7_3[var5_4++] = JsonUtil11.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "X\u0090Ni\u00dd=\u0091\u001f\u00d3\u00a8\u0091\n\u0000\u00f8\u0011\u00a4\u0010\u00e0M.\u0087\u00ddf\u00efu\u0014\u00f9<\u00f0\u00d0\u00e9\u0018\u00a6";
                    var6_6 = "X\u0090Ni\u00dd=\u0091\u001f\u00d3\u00a8\u0091\n\u0000\u00f8\u0011\u00a4\u0010\u00e0M.\u0087\u00ddf\u00efu\u0014\u00f9<\u00f0\u00d0\u00e9\u0018\u00a6".length();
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
                    var7_3[var5_4++] = JsonUtil11.a(var8_9).intern();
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
        JsonUtil11.b = var7_3;
        JsonUtil11.d = new String[6];
        JsonUtil11.c = new JsonUtil11();
        2822074447367446399L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.InventorySnapshot", JsonUtil11.c, WatermarkWidget);
        3651272137333576345L ^ var9;
        var11_10.addElement("id", false);
        4890545060148601719L ^ var9;
        var11_10.addElement("items", false);
        JsonUtil11.l = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2319;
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
                throw new RuntimeException("su/catlean/JsonUtil11", exception);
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
            JsonUtil11.d[n11] = JsonUtil11.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil11.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil11.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

