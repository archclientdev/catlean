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
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil167;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class JsonUtil55
implements GeneratedSerializer {
    @NotNull
    public static final z v;
    @NotNull
    private static final SerialDescriptor h;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;

    private JsonUtil55() {
    }

    public final void A(char a10, int a11, @NotNull Encoder encoder, @NotNull ReflectionUtil167 value, short a12) {
        long l10 = ((long)a10 << 48 | (long)a11 << 32 >>> 16 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)JsonUtil55.a("q", (int)1780, (long)(0x5E5F830CE5506055L ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)JsonUtil55.a("q", (int)21444, (long)(0x459B4F3E394B567L ^ l10))));
        SerialDescriptor serialDescriptor = h;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        ReflectionUtil167.u(value, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final ReflectionUtil167 Z(long a, @NotNull Decoder decoder) {
        block23: {
            block22: {
                block21: {
                    EnumHolder135 = (a = z.a ^ a) ^ 102092961144685L;
                    var4_3 = (int)(EnumHolder135 >>> 48);
                    var5_4 = (int)(EnumHolder135 << 16 >>> 32);
                    var6_5 = (int)(EnumHolder135 << 48 >>> 48);
                    Intrinsics.checkNotNullParameter(decoder, (String)JsonUtil55.a("q", (int)25750, (long)(7487277609222814694L ^ a)));
                    var8_6 = z.h;
                    var9_7 = true;
                    var11_8 = 0;
                    var12_9 = null;
                    var7_10 = ReflectionInterop.a("A", (long)-4902736275838889439L, (long)a);
                    var13_11 = null;
                    var14_12 = decoder.beginStructure(var8_6);
                    try {
                        try {
                            Proxy = var14_12;
                            if (var7_10 == false) break block21;
                            if (Proxy.decodeSequentially()) {
                            }
                            ** GOTO lbl38
                        }
                        catch (UnknownFieldException ShaderManager) {
                            throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-4940157544760057048L, (long)a);
                        }
                        Proxy = var14_12;
                    }
                    catch (UnknownFieldException Internal36) {
                        throw ReflectionInterop.a("A", (Object)Internal36, (long)-4940157544760057048L, (long)a);
                    }
                }
                var12_9 = Proxy.decodeStringElement(var8_6, 0);
                var11_8 |= 1;
                var13_11 = var14_12.decodeStringElement(var8_6, 1);
                var11_8 |= WatermarkWidget;
                try {
                    ReflectionUtil156 /* !! */  = var7_10;
                    if (a >= 0L) {
                        if (ReflectionUtil156 /* !! */ ) break block22;
                    }
                    ** GOTO lbl40
lbl38:
                    // 5 sources

                    while (true) {
                        ReflectionUtil156 /* !! */  = var9_7;
lbl40:
                        // WatermarkWidget sources

                        if (!ReflectionUtil156 /* !! */ ) break block22;
                        break;
                    }
                }
                catch (UnknownFieldException EnumHolder136) {
                    throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-4940157544760057048L, (long)a);
                }
                var10_13 = var14_12.decodeElementIndex(var8_6);
                do {
                    try {
                        try {
                            EnumHolder137 /* !! */  = var7_10;
                            if (a > 0L) {
                                if (EnumHolder137 /* !! */  == false) break block23;
                                EnumHolder137 /* !! */  = (CallSite)var10_13;
                            }
                            if (a < 0L) ** GOTO lbl65
                            if (var7_10 != false) {
                            }
                            ** GOTO lbl63
                        }
                        catch (UnknownFieldException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-4940157544760057048L, (long)a);
                        }
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-4940157544760057048L, (long)a);
                    }
                    {
                        ** switch (EnumHolder137 /* !! */ )
                    }
lbl-1000:
                    // 1 sources

                    {
                        case -1: {
                            ItemUtil10 = false;
lbl63:
                            // WatermarkWidget sources

                            var9_7 = ItemUtil10;
                            EnumHolder137 /* !! */  = var7_10;
lbl65:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl71
                            if (EnumHolder137 /* !! */  != false) ** GOTO lbl38
                        }
lbl67:
                        // WatermarkWidget sources

                        case 0: {
                            var12_9 = var14_12.decodeStringElement(var8_6, 0);
                            var11_8 |= 1;
                            EnumHolder137 /* !! */  = var7_10;
lbl71:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl77
                            if (EnumHolder137 /* !! */  != false) ** GOTO lbl38
                        }
lbl73:
                        // WatermarkWidget sources

                        case 1: {
                            var13_11 = var14_12.decodeStringElement(var8_6, 1);
                            var11_8 |= WatermarkWidget;
                            EnumHolder137 /* !! */  = var7_10;
lbl77:
                            // WatermarkWidget sources

                            if (EnumHolder137 /* !! */  != false) ** continue;
                        }
                    }
lbl78:
                    // WatermarkWidget sources

                } while (a < 0L);
                throw new UnknownFieldException(var10_13);
            }
            var14_12.endStructure(var8_6);
        }
        return new ReflectionUtil167((short)var4_3, var11_8, var12_9, var13_11, null, var5_4, var6_5);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return h;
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
        long l10 = a ^ 0x5C7D9CBDF484L;
        long l11 = l10 ^ 0x3281FBB8F7C7L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        this.A((char)n10, n11, encoder, (ReflectionUtil167)value, (short)n12);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x33F13D215384L;
        long l11 = l10 ^ 0x18E6491FE910L;
        return this.Z(l11, decoder);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block11: {
            block10: {
                z.a = KeyCombiner.a(3783101015537900812L, 746645978638839144L, MethodHandles.lookup().lookupClass()).a(278266890800087L);
                var9 = z.a ^ 83963793402846L;
                z.d = new HashMap<K, V>(13);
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
                var4_5 = "5r\u008b\u00df\u00eb\u00cc\n]*\u00c9\u00d4Oy\u00bc\u001f\u00a3\u0010\u00f1\u00b4\u00a1<A\u00df\n\u00db\OBFSTR\u008c\u00ca\u0016b8*\u0010\u00f7\u0019\u00bd.\u0003d\u00fctqee\u0015\u00b4\u00db#\u00f0 \u0084\u0081d*\u001b\u00b2t\u007f\u00908\u00d1\u00c9\u00a5O\u00b1\u001c\u00b7'\t\t\u00f7\u00ef0\u00c8\u008d??\u00a2>;\u001eI";
                var6_6 = "5r\u008b\u00df\u00eb\u00cc\n]*\u00c9\u00d4Oy\u00bc\u001f\u00a3\u0010\u00f1\u00b4\u00a1<A\u00df\n\u00db\OBFSTR\u008c\u00ca\u0016b8*\u0010\u00f7\u0019\u00bd.\u0003d\u00fctqee\u0015\u00b4\u00db#\u00f0 \u0084\u0081d*\u001b\u00b2t\u007f\u00908\u00d1\u00c9\u00a5O\u00b1\u001c\u00b7'\t\t\u00f7\u00ef0\u00c8\u008d??\u00a2>;\u001eI".length();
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
                    var7_3[var5_4++] = JsonUtil55.a(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00ae\u00e2\u0096\u00f8\u00fe\u0093\u00e1@\u001e\u0003\u0010\u00e24\u00a8\u0001R\u0010w\u00d9\u00ff0\u000e\u0014]\u00f9\u00f8\u00e6eV]\u00a5ID";
                    var6_6 = "\u00ae\u00e2\u0096\u00f8\u00fe\u0093\u00e1@\u001e\u0003\u0010\u00e24\u00a8\u0001R\u0010w\u00d9\u00ff0\u000e\u0014]\u00f9\u00f8\u00e6eV]\u00a5ID".length();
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
                    var7_3[var5_4++] = JsonUtil55.a(var8_9).intern();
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
        z.b = var7_3;
        z.c = new String[6];
        z.v = new JsonUtil55();
        7694539840303220939L ^ var9;
        var11_10 = new PluginGeneratedSerialDescriptor("su.catlean.ReflectionUtil167", z.v, WatermarkWidget);
        5877621465394510811L ^ var9;
        var11_10.addElement("id", false);
        8937224213664838314L ^ var9;
        var11_10.addElement("value", false);
        z.h = var11_10;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x65E0;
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
                throw new RuntimeException("su/catlean/JsonUtil55", exception);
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
            z.c[n11] = JsonUtil55.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = JsonUtil55.a(n10, l10);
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
            throw new RuntimeException("su/catlean/JsonUtil55" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(z.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

