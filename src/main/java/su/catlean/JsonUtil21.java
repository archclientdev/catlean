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
import su.catlean.ReflectionUtil71;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil21
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil21 M;
    @NotNull
    private static final SerialDescriptor O;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil21() {
    }

    public final void J(@NotNull Encoder encoder, long a10, @NotNull ReflectionUtil71 value) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil21.a("m", (int)3484, (long)(0x567A36B9543A2D46L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil21.a("m", (int)28086, (long)(0x55089B9907D2CD6EL ^ a10))));
        SerialDescriptor serialDescriptor = O;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        ReflectionUtil71.R(value, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final ReflectionUtil71 N(@NotNull Decoder decoder, long a) {
        block23: {
            block22: {
                block21: {
                    var4_3 = (a = JsonUtil21.a ^ a) ^ 110887260551878L;
                    EnumHolder135 = ReflectionInterop.a("A", (long)-4587919364591767350L, (long)a);
                    Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil21.a("m", (int)30892, (long)(5694555310460549164L ^ a)));
                    var6_4 = EnumHolder135;
                    var7_5 = JsonUtil21.O;
                    var8_6 = true;
                    var10_7 = 0;
                    var11_8 = null;
                    var12_9 = null;
                    var13_10 = decoder.beginStructure(var7_5);
                    try {
                        try {
                            Proxy = var13_10;
                            if (var6_4 != false) break block21;
                            if (Proxy.decodeSequentially()) {
                            }
                            ** GOTO lbl35
                        }
                        catch (UnknownFieldException ShaderManager) {
                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-4552172012695290899L, (long)a);
                        }
                        Proxy = var13_10;
                    }
                    catch (UnknownFieldException Internal36) {
                        throw ReflectionInterop.a("A", (Object)Internal36, (long)-4552172012695290899L, (long)a);
                    }
                }
                var11_8 = Proxy.decodeStringElement(var7_5, 0);
                var10_7 |= 1;
                var12_9 = var13_10.decodeStringElement(var7_5, 1);
                var10_7 |= WatermarkWidget;
                try {
                    ReflectionUtil156 /* !! */  = var6_4;
                    if (a >= 0L) {
                        if (!ReflectionUtil156 /* !! */ ) break block22;
                    }
                    ** GOTO lbl37
lbl35:
                    // 5 sources

                    while (true) {
                        ReflectionUtil156 /* !! */  = var8_6;
lbl37:
                        // WatermarkWidget sources

                        if (!ReflectionUtil156 /* !! */ ) break block22;
                        break;
                    }
                }
                catch (UnknownFieldException EnumHolder136) {
                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-4552172012695290899L, (long)a);
                }
                var9_11 = var13_10.decodeElementIndex(var7_5);
                do {
                    try {
                        try {
                            EnumHolder137 /* !! */  = var6_4;
                            if (a >= 0L) {
                                if (EnumHolder137 /* !! */  != false) break block23;
                                EnumHolder137 /* !! */  = (CallSite)var9_11;
                            }
                            if (a < 0L) ** GOTO lbl62
                            if (var6_4 == false) {
                            }
                            ** GOTO lbl60
                        }
                        catch (UnknownFieldException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-4552172012695290899L, (long)a);
                        }
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-4552172012695290899L, (long)a);
                    }
                    {
                        ** switch (EnumHolder137 /* !! */ )
                    }
lbl-1000:
                    // 1 sources

                    {
                        case -1: {
                            ItemUtil10 = false;
lbl60:
                            // WatermarkWidget sources

                            var8_6 = ItemUtil10;
                            EnumHolder137 /* !! */  = var6_4;
lbl62:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl68
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl35
                        }
lbl64:
                        // WatermarkWidget sources

                        case 0: {
                            var11_8 = var13_10.decodeStringElement(var7_5, 0);
                            var10_7 |= 1;
                            EnumHolder137 /* !! */  = var6_4;
lbl68:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl74
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl35
                        }
lbl70:
                        // WatermarkWidget sources

                        case 1: {
                            var12_9 = var13_10.decodeStringElement(var7_5, 1);
                            var10_7 |= WatermarkWidget;
                            EnumHolder137 /* !! */  = var6_4;
lbl74:
                            // WatermarkWidget sources

                            if (EnumHolder137 /* !! */  == false) ** continue;
                        }
                    }
lbl75:
                    // WatermarkWidget sources

                } while (a <= 0L);
                throw new UnknownFieldException(var9_11);
            }
            var13_10.endStructure(var7_5);
        }
        return new ReflectionUtil71(var10_7, var11_8, var12_9, null, var4_3);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return O;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArray = new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x4D9FE8D502D2L;
        long l11 = l10 ^ 0x430404F123B2L;
        this.J(encoder, l11, (ReflectionUtil71)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x5F886C467AECL;
        long l11 = l10 ^ 0x162B8198BBD1L;
        return this.N(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil21.a = KeyCombiner.a(8685549665210791623L, 911992894027861432L, MethodHandles.lookup().lookupClass()).a(150439197640490L);
                var9 = JsonUtil21.a ^ 82896144134907L;
                JsonUtil21.d = new HashMap<K, V>(13);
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
                var4_5 = "|\u00ac\u00e0\u0081\u0082w,\u00c4\u00a5\u00a5\u00d1\u00c7V\u00f1;\u009a N\u00a2{\u00cbF\u00e7&/afM\u0091\u00d2XWQ\\,V\u00955\u0083\u00ce\u00b6'\u008a\u0097\u00cc\u00c4\NoServerSlot&\u0010gO\u00d5\u00e0\"\u00f5\u00d0v\u001b\u00f9Et\u00f3)\u00e8_\u0010[;\u00d1[\u00fb\u0081\u0000.\u00ab9\u0095*U\u00c4\u00eeJ";
                var6_6 = "|\u00ac\u00e0\u0081\u0082w,\u00c4\u00a5\u00a5\u00d1\u00c7V\u00f1;\u009a N\u00a2{\u00cbF\u00e7&/afM\u0091\u00d2XWQ\\,V\u00955\u0083\u00ce\u00b6'\u008a\u0097\u00cc\u00c4\NoServerSlot&\u0010gO\u00d5\u00e0\"\u00f5\u00d0v\u001b\u00f9Et\u00f3)\u00e8_\u0010[;\u00d1[\u00fb\u0081\u0000.\u00ab9\u0095*U\u00c4\u00eeJ".length();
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
                    var7_3[var5_4++] = JsonUtil21.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00cd\u00ae\u00edo\u0080\u00cb\u00c5\u00c7 \u00b2\u00f9\u0014\u0090@w\u00a6\u0010\u00acA'[\u009c\u008d\u00b8\u00fe\u00e2\u00af\u00bd\u00d9f\u00d0*\u00ef";
                    var6_6 = "\u00cd\u00ae\u00edo\u0080\u00cb\u00c5\u00c7 \u00b2\u00f9\u0014\u0090@w\u00a6\u0010\u00acA'[\u009c\u008d\u00b8\u00fe\u00e2\u00af\u00bd\u00d9f\u00d0*\u00ef".length();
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
                    var7_3[var5_4++] = JsonUtil21.a(var8_9).intern();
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
        JsonUtil21.b = var7_3;
        JsonUtil21.c = new String[6];
        JsonUtil21.M = new JsonUtil21();
        8869963778770864389L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.ReflectionUtil71", JsonUtil21.M, WatermarkWidget);
        4436848347532644020L ^ var9;
        var11_10.addElement("label", false);
        3766287136959179794L ^ var9;
        var11_10.addElement("url", false);
        JsonUtil21.O = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1B8;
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
                throw new RuntimeException("su/catlean/JsonUtil21", exception);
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
            JsonUtil21.c[n11] = JsonUtil21.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil21.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil21" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil21.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

