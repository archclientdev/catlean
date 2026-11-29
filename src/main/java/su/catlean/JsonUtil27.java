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
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil160;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil27
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil27 r;
    @NotNull
    private static final SerialDescriptor d;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;

    private JsonUtil27() {
    }

    public final void X(@NotNull Encoder encoder, long a10, @NotNull ReflectionUtil160 value) {
        long l10 = (a10 = a ^ a10) ^ 0x6E5F61DEC9EAL;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil27.a("c", (int)20120, (long)(0x5E9F7CA8DDEB2643L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil27.a("c", (int)22984, (long)(0x668C7FE77EBBB111L ^ a10))));
        SerialDescriptor serialDescriptor = d;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        ReflectionUtil160.x(value, compositeEncoder, l10, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final ReflectionUtil160 A(long a, @NotNull Decoder decoder) {
        block21: {
            block20: {
                block19: {
                    var4_3 = (a = JsonUtil27.a ^ a) ^ 80929277118515L;
                    EnumHolder135 = ReflectionInterop.a("A", (long)-4814673720568297486L, (long)a);
                    Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil27.a("c", (int)19742, (long)(114093806151610605L ^ a)));
                    var7_4 = JsonUtil27.d;
                    var8_5 = true;
                    var6_6 = EnumHolder135;
                    var10_7 = 0;
                    var11_8 = 0L;
                    var13_9 = null;
                    var14_10 = decoder.beginStructure(var7_4);
                    try {
                        Proxy = var14_10.decodeSequentially();
                        if (var6_6 == false) break block19;
                        if (Proxy != 0) {
                        }
                        ** GOTO lbl31
                    }
                    catch (UnknownFieldException ShaderManager) {
                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-4809369659559932059L, (long)a);
                    }
                    var11_8 = var14_10.decodeLongElement(var7_4, 0);
                    Proxy = var10_7 | 1;
                }
                var10_7 = Proxy;
                var13_9 = var14_10.decodeNullableSerializableElement(var7_4, 1, LongSerializer.INSTANCE, var13_9);
                var10_7 |= WatermarkWidget;
                try {
                    Internal36 /* !! */  = var6_6;
                    if (a >= 0L) {
                        if (Internal36 /* !! */ ) break block20;
                    }
                    ** GOTO lbl33
lbl31:
                    // 5 sources

                    while (true) {
                        Internal36 /* !! */  = var8_5;
lbl33:
                        // WatermarkWidget sources

                        if (!Internal36 /* !! */ ) break block20;
                        break;
                    }
                }
                catch (UnknownFieldException ReflectionUtil156) {
                    throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-4809369659559932059L, (long)a);
                }
                var9_11 = var14_10.decodeElementIndex(var7_4);
                try {
                    try {
                        EnumHolder136 /* !! */  = var6_6;
                        if (a >= 0L) {
                            if (EnumHolder136 /* !! */  == false) break block21;
                            EnumHolder136 /* !! */  = (CallSite)var9_11;
                        }
                        if (a < 0L) ** GOTO lbl57
                        if (var6_6 != false) {
                        }
                        ** GOTO lbl55
                    }
                    catch (UnknownFieldException EnumHolder137) {
                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-4809369659559932059L, (long)a);
                    }
                }
                catch (UnknownFieldException ReflectionUtil157) {
                    throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-4809369659559932059L, (long)a);
                }
                {
                    ** switch (EnumHolder136 /* !! */ )
                }
lbl-1000:
                // 1 sources

                {
                    case -1: {
                        RenderUtil08 = false;
lbl55:
                        // WatermarkWidget sources

                        var8_5 = RenderUtil08;
                        EnumHolder136 /* !! */  = var6_6;
lbl57:
                        // WatermarkWidget sources

                        if (a <= 0L) ** GOTO lbl63
                        if (EnumHolder136 /* !! */  != false) ** GOTO lbl31
                    }
lbl59:
                    // WatermarkWidget sources

                    case 0: {
                        var11_8 = var14_10.decodeLongElement(var7_4, 0);
                        var10_7 |= 1;
                        EnumHolder136 /* !! */  = var6_6;
lbl63:
                        // WatermarkWidget sources

                        if (a <= 0L) ** GOTO lbl71
                        if (EnumHolder136 /* !! */  != false) ** GOTO lbl31
                    }
lbl65:
                    // WatermarkWidget sources

                    case 1: {
                        ItemUtil10 /* !! */  = var14_10.decodeNullableSerializableElement(var7_4, 1, LongSerializer.INSTANCE, var13_9);
lbl67:
                        // WatermarkWidget sources

                        while (true) {
                            var13_9 = (Long)ItemUtil10 /* !! */ ;
                            var10_7 |= WatermarkWidget;
                            EnumHolder136 /* !! */  = var6_6;
lbl71:
                            // WatermarkWidget sources

                            if (EnumHolder136 /* !! */  != false) ** continue;
                            break;
                        }
                    }
                }
lbl72:
                // WatermarkWidget sources

                ItemUtil10 /* !! */  = new UnknownFieldException(var9_11);
                ** while (a <= 0L)
lbl74:
                // 1 sources

                throw ItemUtil10 /* !! */ ;
            }
            var14_10.endStructure(var7_4);
        }
        return new ReflectionUtil160(var4_3, var10_7, var11_8, var13_9, null);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return d;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArray = new KSerializer[]{LongSerializer.INSTANCE, BuiltinSerializersKt.getNullable(LongSerializer.INSTANCE)};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0xCF1303409E8L;
        long l11 = l10 ^ 0x1BFC6FF320DFL;
        this.X(encoder, l11, (ReflectionUtil160)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x7BB8D1D122F6L;
        long l11 = l10 ^ 0x1712E3A09EEDL;
        return this.A(l11, decoder);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil27.a = KeyCombiner.a(6271046558460084067L, 6844070298247103294L, MethodHandles.lookup().lookupClass()).a(186540961507725L);
                var9 = JsonUtil27.a ^ 50239863048101L;
                JsonUtil27.e = new HashMap<K, V>(13);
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
                var4_5 = "?\u00c6\u000fb\u0003\u0018+\u008f\u00b3\u00a2\u0001\u008c\u008ff\u0019V\u0010\u00ea\n\u0004\u001a3\u001bk\u001c9mU|\u00b3\u0091V\u00f3\u0010\u00fc}+\u00a4\u0013\u000f\u00cd\u00a7%\u00abM\u00e7\u00a0\f\u00fe\u0095\u0010\f\u0088\u00af\u00a3\u00b6\u00c0s?\u00fb\u00c7\u00da?\u0087\u0096\u000fj";
                var6_6 = "?\u00c6\u000fb\u0003\u0018+\u008f\u00b3\u00a2\u0001\u008c\u008ff\u0019V\u0010\u00ea\n\u0004\u001a3\u001bk\u001c9mU|\u00b3\u0091V\u00f3\u0010\u00fc}+\u00a4\u0013\u000f\u00cd\u00a7%\u00abM\u00e7\u00a0\f\u00fe\u0095\u0010\f\u0088\u00af\u00a3\u00b6\u00c0s?\u00fb\u00c7\u00da?\u0087\u0096\u000fj".length();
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
                    var7_3[var5_4++] = JsonUtil27.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00fa9+\u00e2\u0099\u0003\u00e4\u00ecg\u0080\u00bc\u00a5[G\u00cf^ \u000e\u00f9t\u00f7Q\u001a#\u009fO\u00a16\u00c0\u00d3[\u00c9\u00e1\u00075\u008f\u00a7:\u001d\u00c5a!\u0019 \u00e8\u009f\u0001H\"";
                    var6_6 = "\u00fa9+\u00e2\u0099\u0003\u00e4\u00ecg\u0080\u00bc\u00a5[G\u00cf^ \u000e\u00f9t\u00f7Q\u001a#\u009fO\u00a16\u00c0\u00d3[\u00c9\u00e1\u00075\u008f\u00a7:\u001d\u00c5a!\u0019 \u00e8\u009f\u0001H\"".length();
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
                    var7_3[var5_4++] = JsonUtil27.a(var8_9).intern();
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
        JsonUtil27.b = var7_3;
        JsonUtil27.c = new String[6];
        JsonUtil27.r = new JsonUtil27();
        7745266735648158409L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.ReflectionUtil160", JsonUtil27.r, WatermarkWidget);
        2241379671681022685L ^ var9;
        var11_10.addElement("start", false);
        7258716208186064986L ^ var9;
        var11_10.addElement("end", true);
        JsonUtil27.d = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x41EC;
        if (c[n11] == null) {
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
                throw new RuntimeException("su/catlean/JsonUtil27", exception);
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
            JsonUtil27.c[n11] = JsonUtil27.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil27.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil27" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil27.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

