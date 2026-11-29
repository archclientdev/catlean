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
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.ModuleValue;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil23
implements GeneratedSerializer {
    @NotNull
    public static final JsonUtil23 H;
    @NotNull
    private static final SerialDescriptor X;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil23() {
    }

    public final void j(long a10, @NotNull Encoder encoder, @NotNull ModuleValue value) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil23.a("k", (int)21073, (long)(0x6C977FE3881CF145L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil23.a("k", (int)20418, (long)(0x27CB3CA4F7ECD3L ^ a10))));
        SerialDescriptor serialDescriptor = X;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        ModuleValue.f(value, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final ModuleValue H(@NotNull Decoder decoder, long a) {
        block23: {
            block22: {
                block21: {
                    EnumHolder135 = (a = JsonUtil23.a ^ a) ^ 45980295180385L;
                    var4_3 = (int)(EnumHolder135 >>> 32);
                    var5_4 = (int)(EnumHolder135 << 32 >>> 48);
                    var6_5 = (int)(EnumHolder135 << 48 >>> 48);
                    Proxy = ReflectionInterop.a("A", (long)6357063167267860972L, (long)a);
                    Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil23.a("k", (int)1997, (long)(6254123705235844365L ^ a)));
                    var8_6 = JsonUtil23.X;
                    var9_7 = true;
                    var11_8 = 0;
                    var12_9 = null;
                    var7_10 = Proxy;
                    var13_11 = null;
                    var14_12 = decoder.beginStructure(var8_6);
                    var15_13 = ModuleValue.e();
                    try {
                        try {
                            ShaderManager = var14_12;
                            if (var7_10 == false) break block21;
                            if (ShaderManager.decodeSequentially()) {
                            }
                            ** GOTO lbl40
                        }
                        catch (UnknownFieldException Internal36) {
                            throw ReflectionInterop.a("A", (Object)Internal36, (long)6390688167760577479L, (long)a);
                        }
                        ShaderManager = var14_12;
                    }
                    catch (UnknownFieldException ReflectionUtil156) {
                        throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)6390688167760577479L, (long)a);
                    }
                }
                var12_9 = ShaderManager.decodeStringElement(var8_6, 0);
                var11_8 |= 1;
                var13_11 = var14_12.decodeSerializableElement(var8_6, 1, (DeserializationStrategy)var15_13[1].getValue(), var13_11);
                var11_8 |= WatermarkWidget;
                try {
                    EnumHolder136 /* !! */  = var7_10;
                    if (a > 0L) {
                        if (EnumHolder136 /* !! */ ) break block22;
                    }
                    ** GOTO lbl42
lbl40:
                    // 5 sources

                    while (true) {
                        EnumHolder136 /* !! */  = var9_7;
lbl42:
                        // WatermarkWidget sources

                        if (!EnumHolder136 /* !! */ ) break block22;
                        break;
                    }
                }
                catch (UnknownFieldException EnumHolder137) {
                    throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)6390688167760577479L, (long)a);
                }
                var10_14 = var14_12.decodeElementIndex(var8_6);
                try {
                    try {
                        ReflectionUtil157 /* !! */  = var7_10;
                        if (a >= 0L) {
                            if (ReflectionUtil157 /* !! */  == false) break block23;
                            ReflectionUtil157 /* !! */  = (CallSite)var10_14;
                        }
                        if (a < 0L) ** GOTO lbl66
                        if (var7_10 != false) {
                        }
                        ** GOTO lbl64
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)6390688167760577479L, (long)a);
                    }
                }
                catch (UnknownFieldException ItemUtil10) {
                    throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)6390688167760577479L, (long)a);
                }
                {
                    ** switch (ReflectionUtil157 /* !! */ )
                }
lbl-1000:
                // 1 sources

                {
                    case -1: {
                        v10 = false;
lbl64:
                        // WatermarkWidget sources

                        var9_7 = v10;
                        ReflectionUtil157 /* !! */  = var7_10;
lbl66:
                        // WatermarkWidget sources

                        if (a <= 0L) ** GOTO lbl72
                        if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl40
                    }
lbl68:
                    // WatermarkWidget sources

                    case 0: {
                        var12_9 = var14_12.decodeStringElement(var8_6, 0);
                        var11_8 |= 1;
                        ReflectionUtil157 /* !! */  = var7_10;
lbl72:
                        // WatermarkWidget sources

                        if (a <= 0L) ** GOTO lbl80
                        if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl40
                    }
lbl74:
                    // WatermarkWidget sources

                    case 1: {
                        v11 = var14_12.decodeSerializableElement(var8_6, 1, (DeserializationStrategy)var15_13[1].getValue(), var13_11);
lbl76:
                        // WatermarkWidget sources

                        while (true) {
                            var13_11 = (List)v11;
                            var11_8 |= WatermarkWidget;
                            ReflectionUtil157 /* !! */  = var7_10;
lbl80:
                            // WatermarkWidget sources

                            if (ReflectionUtil157 /* !! */  != false) ** continue;
                            break;
                        }
                    }
                }
lbl81:
                // WatermarkWidget sources

                v11 = new UnknownFieldException(var10_14);
                ** while (a < 0L)
lbl83:
                // 1 sources

                throw v11;
            }
            var14_12.endStructure(var8_6);
        }
        return new ModuleValue(var11_8, var4_3, var12_9, var5_4, var13_11, null, (short)var6_5);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return X;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArray = ModuleValue.e();
        KSerializer[] kSerializerArray = new KSerializer[]{StringSerializer.INSTANCE, lazyArray[1].getValue()};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x7DCBA4025B59L;
        long l11 = l10 ^ 0x1D595C8A0BD3L;
        this.j(l11, encoder, (ModuleValue)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x80B9776BB6BL;
        long l11 = l10 ^ 0xB0D23C3E232L;
        return this.H(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                JsonUtil23.a = KeyCombiner.a(7317896629545462749L, 1253188428794936473L, MethodHandles.lookup().lookupClass()).a(263014511150610L);
                var9 = JsonUtil23.a ^ 128186171015750L;
                JsonUtil23.d = new HashMap<K, V>(13);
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
                var4_5 = "\u00c9\u0007k\u001f\u0086y\u00a3\u009f\u009c\u00cb\u0012\u0085\u00c1bZ\u00ec\u0010\u0082w0\u00c5{\u009f\u00ed\u00a0\u001f3~G\u00c6\u00ef\u00c6[\u0010\u00bb\u0006D@a\u00c9\u00ae}\u00db\u0080\u00cd\u00d3\u00a95\u0006\u00c8\u0018\u00cc\u000f\u009c\u00bd\u00b2\u00e9\u00aeQ%)D\u00b0\u00e89U\u0080\u0004\u007f%\u00a6\u00db\u0096\u00848";
                var6_6 = "\u00c9\u0007k\u001f\u0086y\u00a3\u009f\u009c\u00cb\u0012\u0085\u00c1bZ\u00ec\u0010\u0082w0\u00c5{\u009f\u00ed\u00a0\u001f3~G\u00c6\u00ef\u00c6[\u0010\u00bb\u0006D@a\u00c9\u00ae}\u00db\u0080\u00cd\u00d3\u00a95\u0006\u00c8\u0018\u00cc\u000f\u009c\u00bd\u00b2\u00e9\u00aeQ%)D\u00b0\u00e89U\u0080\u0004\u007f%\u00a6\u00db\u0096\u00848".length();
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
                    var7_3[var5_4++] = JsonUtil23.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "AutoPotionBrew\u00c3\u0001\u009d_\u00b4\u00c2\u00a5\u0015r\u009c\u00fa\u00a7W\u00da^\u00e2X\u00d7\b\u008d\u00b2\u00ea\u0081a\u00e3\u001e\u001dN\u00ba\u00d4\u0010T%k\u00d7\u00bb\u00a9Z$\u00c7\u0087\u00dd\u00e4Ie;r";
                    var6_6 = "AutoPotionBrew\u00c3\u0001\u009d_\u00b4\u00c2\u00a5\u0015r\u009c\u00fa\u00a7W\u00da^\u00e2X\u00d7\b\u008d\u00b2\u00ea\u0081a\u00e3\u001e\u001dN\u00ba\u00d4\u0010T%k\u00d7\u00bb\u00a9Z$\u00c7\u0087\u00dd\u00e4Ie;r".length();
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
                    var7_3[var5_4++] = JsonUtil23.a(var8_9).intern();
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
        JsonUtil23.b = var7_3;
        JsonUtil23.c = new String[6];
        JsonUtil23.H = new JsonUtil23();
        216751127807893686L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.ModuleValue", JsonUtil23.H, WatermarkWidget);
        9085053043598007409L ^ var9;
        var11_10.addElement("id", false);
        4563424773406629930L ^ var9;
        var11_10.addElement("settings", false);
        JsonUtil23.X = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x739B;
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
                throw new RuntimeException("su/catlean/JsonUtil23", exception);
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
            JsonUtil23.c[n11] = JsonUtil23.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil23.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil23" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonUtil23.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

