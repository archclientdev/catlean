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
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil35;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil05
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil05 p;
    @NotNull
    private static final SerialDescriptor R;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil05() {
    }

    public final void x(@NotNull Encoder encoder, int a10, @NotNull JsonUtil35 value, int a11, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil05.a("d", (int)10190, (long)(0x7FC21EA6B5A274E2L ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil05.a("d", (int)12843, (long)(0xDBCCC650C3EE103L ^ l10))));
        SerialDescriptor serialDescriptor = R;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        JsonUtil35.U(value, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final JsonUtil35 e(@NotNull Decoder decoder, long a) {
        block21: {
            block20: {
                block19: {
                    block18: {
                        var4_3 = (a = JsonUtil05.a ^ a) ^ 27393272926401L;
                        Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil05.a("d", (int)2008, (long)(5542664318275387974L ^ a)));
                        var7_4 = JsonUtil05.R;
                        var8_5 = 1;
                        var10_6 = 0;
                        var11_7 = null;
                        var6_8 = ReflectionInterop.a("A", (long)-7813477845516076443L, (long)a);
                        var12_9 = decoder.beginStructure(var7_4);
                        var13_10 = JsonUtil35.I();
                        try {
                            try {
                                EnumHolder135 = var12_9;
                                if (var6_8 != null) break block18;
                                if (!EnumHolder135.decodeSequentially()) break block19;
                            }
                            catch (UnknownFieldException Proxy) {
                                throw ReflectionInterop.a("A", (Object)Proxy, (long)-7819540708631134344L, (long)a);
                            }
                            EnumHolder135 = var12_9.decodeSerializableElement(var7_4, 0, (DeserializationStrategy)var13_10[0].getValue(), var11_7);
                        }
                        catch (UnknownFieldException ShaderManager) {
                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-7819540708631134344L, (long)a);
                        }
                    }
                    var11_7 = (List)EnumHolder135;
                    var10_6 |= 1;
                    try {
                        if (a < 0L) break block19;
                        if (var6_8 == null) break block20;
                        ReflectionInterop.a("A", (Object)new int[4], (long)-7831587187189067541L, (long)a);
                    }
                    catch (UnknownFieldException Internal36) {
                        throw ReflectionInterop.a("A", (Object)Internal36, (long)-7819540708631134344L, (long)a);
                    }
                }
                block14: while (var8_5 != 0) {
                    var9_11 = var12_9.decodeElementIndex(var7_4);
                    try {
                        try {
                            if (var6_8 != null) break block21;
                            ReflectionUtil156 = var9_11;
                            if (var6_8 == null) {
                            }
                            ** GOTO lbl50
                        }
                        catch (UnknownFieldException EnumHolder136) {
                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-7819540708631134344L, (long)a);
                        }
                    }
                    catch (UnknownFieldException EnumHolder137) {
                        throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-7819540708631134344L, (long)a);
                    }
                    {
                        ** switch (ReflectionUtil156)
                    }
lbl-1000:
                    // 1 sources

                    {
                        case -1: {
                            ReflectionUtil156 = 0;
lbl50:
                            // WatermarkWidget sources

                            var8_5 = ReflectionUtil156;
                            ReflectionUtil157 = var6_8;
                            if (a > 0L) {
                                if (ReflectionUtil157 == null) continue block14;
                            }
                            ** GOTO lbl61
                        }
lbl55:
                        // WatermarkWidget sources

                        case 0: {
                            RenderUtil08 = var12_9.decodeSerializableElement(var7_4, 0, (DeserializationStrategy)var13_10[0].getValue(), var11_7);
                            while (true) {
                                var11_7 = (List)RenderUtil08;
                                var10_6 |= 1;
                                ReflectionUtil157 = var6_8;
lbl61:
                                // WatermarkWidget sources

                                if (ReflectionUtil157 == null) ** break;
                                break;
                            }
                        }
                    }
lbl62:
                    // WatermarkWidget sources

                    RenderUtil08 = new UnknownFieldException(var9_11);
                    if (a < 0L) ** continue;
                    throw RenderUtil08;
                }
            }
            var12_9.endStructure(var7_4);
        }
        return new JsonUtil35(var10_6, var11_7, var4_3, null);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return R;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArray = JsonUtil35.I();
        KSerializer[] kSerializerArray = new KSerializer[]{lazyArray[0].getValue()};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x2E929FCDD28L;
        long l11 = l10 ^ 0x389A8AB319E4L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this.x(encoder, n10, (JsonUtil35)value, n11, n12);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x3CE97CD5802DL;
        long l11 = l10 ^ 0x2B69542A1251L;
        return this.e(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil05.a = KeyCombiner.a(876212845629746848L, 613245629421860487L, MethodHandles.lookup().lookupClass()).a(13979333947506L);
                var9 = JsonUtil05.a ^ 121208062338029L;
                JsonUtil05.d = new HashMap<K, V>(13);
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
                var4_5 = "\u0098P\f\u0017\u00af\r\u00e9\u00ac*\u00f2\u00f1oc#\u00b5\u0005\u0010\u0014\u00c5\u00d3\u00fe\u001d\u00d4\u00d7\u00a8>{xx\u00b5`\u00a3\u009c\u0010]N\u00b3~x\u00cfK\u00a7\u00c9\u00b1/\u0097^CqZ";
                var6_6 = "\u0098P\f\u0017\u00af\r\u00e9\u00ac*\u00f2\u00f1oc#\u00b5\u0005\u0010\u0014\u00c5\u00d3\u00fe\u001d\u00d4\u00d7\u00a8>{xx\u00b5`\u00a3\u009c\u0010]N\u00b3~x\u00cfK\u00a7\u00c9\u00b1/\u0097^CqZ".length();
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
                    var7_3[var5_4++] = JsonUtil05.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00bc/\u00a6/SaGs\u001eK\u00b5\n\u00ffP\u0011\u00b6e\u009a\u0002_\u00b5-\u00076\u0007P\u00a3\u008a\u009etz\u00e1\u0010\u0014\u00a9\u0013\u00fa\u00f2q\u00a5=\u0099\u00c2\u00cat\u00e5p6\u009e";
                    var6_6 = "\u00bc/\u00a6/SaGs\u001eK\u00b5\n\u00ffP\u0011\u00b6e\u009a\u0002_\u00b5-\u00076\u0007P\u00a3\u008a\u009etz\u00e1\u0010\u0014\u00a9\u0013\u00fa\u00f2q\u00a5=\u0099\u00c2\u00cat\u00e5p6\u009e".length();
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
                    var7_3[var5_4++] = JsonUtil05.a(var8_9).intern();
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
        JsonUtil05.b = var7_3;
        JsonUtil05.c = new String[5];
        JsonUtil05.p = new JsonUtil05();
        8231177416080058650L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.JsonUtil35", JsonUtil05.p, 1);
        1446457337283826586L ^ var9;
        var11_10.addElement("players", false);
        JsonUtil05.R = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x17E0;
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
                throw new RuntimeException("su/catlean/JsonUtil05", exception);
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
            JsonUtil05.c[n11] = JsonUtil05.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil05.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil05" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil05.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

