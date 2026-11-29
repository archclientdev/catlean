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
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ChatMacro;
import su.catlean.Bind;
import su.catlean.ReflectionInterop;
import su.catlean.JsonUtil53;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class ChatMacroSerializer
implements GeneratedSerializer {
    @NotNull
    public static final ChatMacroSerializer O;
    @NotNull
    private static final SerialDescriptor H;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private ChatMacroSerializer() {
    }

    public final void H(@NotNull Encoder encoder, int a10, short a11, @NotNull ChatMacro value, short a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)ChatMacroSerializer.a("n", (int)16062, (long)(0x76294109F8DD3D7FL ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)ChatMacroSerializer.a("n", (int)2231, (long)(0x739F09F188EC8B74L ^ l10))));
        SerialDescriptor serialDescriptor = H;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        ChatMacro.F(value, compositeEncoder, serialDescriptor);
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
    public final ChatMacro v(long a, @NotNull Decoder decoder) {
        block23: {
            block22: {
                EnumHolder135 = (a = ChatMacroSerializer.a ^ a) ^ 23537073220668L;
                var4_3 = (int)(EnumHolder135 >>> 48);
                var5_4 = (int)(EnumHolder135 << 16 >>> 32);
                var6_5 = (int)(EnumHolder135 << 48 >>> 48);
                Proxy = ReflectionInterop.a("A", (long)-8950874671942690574L, (long)a);
                Intrinsics.checkNotNullParameter(decoder, (String)ChatMacroSerializer.a("n", (int)8917, (long)(428363581939974900L ^ a)));
                var8_6 = ChatMacroSerializer.H;
                var9_7 = true;
                var11_8 = 0;
                var7_9 = Proxy;
                var12_10 = null;
                var13_11 = null;
                var14_12 = false;
                var15_13 = null;
                var16_14 = decoder.beginStructure(var8_6);
                try {
                    try {
                        ShaderManager = var16_14;
                        if (var7_9 == false) break block22;
                        if (!ShaderManager.decodeSequentially()) break block23;
                    }
                    catch (UnknownFieldException Internal36) {
                        throw ReflectionInterop.a("A", (Object)Internal36, (long)-8960057640671890336L, (long)a);
                    }
                    ShaderManager = var16_14;
                }
                catch (UnknownFieldException ReflectionUtil156) {
                    throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-8960057640671890336L, (long)a);
                }
            }
            var12_10 = ShaderManager.decodeStringElement(var8_6, 0);
            var11_8 |= 1;
            var13_11 = var16_14.decodeSerializableElement(var8_6, 1, JsonUtil53.v, var13_11);
            var11_8 |= WatermarkWidget;
            var14_12 = var16_14.decodeBooleanElement(var8_6, WatermarkWidget);
            var11_8 |= 4;
            var15_13 = var16_14.decodeStringElement(var8_6, 3);
            var11_8 |= ChatMacroSerializer.b("u", (int)10355, (long)(4627270157493829398L ^ a));
            try {
                EnumHolder136 /* !! */  = var7_9;
                if (a < 0L) ** GOTO lbl50
                if (!EnumHolder136 /* !! */ ) {
                }
                ** GOTO lbl88
            }
            catch (UnknownFieldException EnumHolder137) {
                throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-8960057640671890336L, (long)a);
            }
        }
        block17: do lbl-1000:
        // 6 sources

        {
            block26: {
                block24: {
                    EnumHolder136 /* !! */  = var9_7;
lbl50:
                    // WatermarkWidget sources

                    if (!EnumHolder136 /* !! */ ) ** GOTO lbl88
                    var10_15 = var16_14.decodeElementIndex(var8_6);
                    try {
                        try {
                            block25: {
                                ReflectionUtil157 /* !! */  = var7_9;
                                if (a <= 0L) break block25;
                                if (ReflectionUtil157 /* !! */  == false) ** GOTO lbl89
                                ReflectionUtil157 /* !! */  = (CallSite)var10_15;
                            }
                            if (a < 0L) ** GOTO lbl75
                            if (var7_9 != false) {
                                break block24;
                            }
                            ** GOTO lbl73
                        }
                        catch (UnknownFieldException RenderUtil08) {
                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-8960057640671890336L, (long)a);
                        }
                    }
                    catch (UnknownFieldException ItemUtil10) {
                        throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-8960057640671890336L, (long)a);
                    }
                }
                cfr_temp_0 = -2147483648;
                while (true) {
                    switch (cfr_temp_0 == -2147483648 ? ReflectionUtil157 /* !! */  : cfr_temp_0) {
                        case -1: {
                            v10 = false;
lbl73:
                            // WatermarkWidget sources

                            var9_7 = v10;
                            ReflectionUtil157 /* !! */  = var7_9;
lbl75:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl81
                            if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case 0: {
                            var12_10 = var16_14.decodeStringElement(var8_6, 0);
                            var11_8 |= 1;
                            ReflectionUtil157 /* !! */  = var7_9;
lbl81:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl94
                            if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case 1: {
                            v11 = var16_14.decodeSerializableElement(var8_6, 1, JsonUtil53.v, var13_11);
                            ** GOTO lbl90
                        }
                        default: {
                            break block17;
                        }
lbl88:
                        // WatermarkWidget sources

                        var16_14.endStructure(var8_6);
lbl89:
                        // WatermarkWidget sources

                        return new ChatMacro((char)var4_3, var11_8, var12_10, var13_11, var14_12, var5_4, var15_13, null, var6_5);
lbl90:
                        // WatermarkWidget sources

                        while (true) {
                            var13_11 = (Bind)v11;
                            var11_8 |= WatermarkWidget;
                            ReflectionUtil157 /* !! */  = var7_9;
lbl94:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl101
                            cfr_temp_0 = WatermarkWidget;
                            if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl-1000
                            break;
                        }
                        case WatermarkWidget: {
                            var14_12 = var16_14.decodeBooleanElement(var8_6, WatermarkWidget);
                            var11_8 |= 4;
                            ReflectionUtil157 /* !! */  = var7_9;
lbl101:
                            // WatermarkWidget sources

                            if (a <= 0L) continue block17;
                            if (ReflectionUtil157 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case 3: 
                    }
                    break;
                }
                break block26;
                if (true) ** continue;
            }
            var15_13 = var16_14.decodeStringElement(var8_6, 3);
            var11_8 |= ChatMacroSerializer.b("u", (int)3636, (long)(579325061284288848L ^ a));
            ReflectionUtil157 /* !! */  = var7_9;
        } while (ReflectionUtil157 /* !! */  != false);
        v11 = new UnknownFieldException(var10_15);
        ** while (a < 0L)
lbl113:
        // 1 sources

        throw v11;
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return H;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArray = new KSerializer[]{StringSerializer.INSTANCE, JsonUtil53.v, BooleanSerializer.INSTANCE, StringSerializer.INSTANCE};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x186778A18F0FL;
        long l11 = l10 ^ 0x19FA1602E81L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this.H(encoder, n10, (short)n11, (ChatMacro)value, (short)n12);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x392D7917749BL;
        long l11 = l10 ^ 0x42FBD498F6F6L;
        return this.v(l11, decoder);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ChatMacroSerializer.a = KeyCombiner.a(1071233155914599254L, 481202510530008387L, MethodHandles.lookup().lookupClass()).a(54265010485606L);
                        var20 = ChatMacroSerializer.a ^ 78331318496898L;
                        ChatMacroSerializer.d = new HashMap<K, V>(13);
                        var11Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        EnumHolder135 = SecretKeyFactory.getInstance("DES");
                        Proxy = new byte[8];
                        ShaderManager = Proxy;
                        Proxy[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            ShaderManager = ShaderManager;
                            ShaderManager[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[8];
                        var16_4 = 0;
                        var15_5 = "\u00c2\u0001\u00cd\"9\u0081\u00e5\u0098%b,\u00e2\u001b\u00a0)\u0090\u0010\u00e5\u00f1\u0001\u0010pU\u00aa\\\u001c,%B\u001d\u00d3\u001c\u0018\u0010\t\u00065\u00c8!\b\u009f\u008f\u0018E\u00d1w\u00ed\u0018X\u00e3\u0010\u00de3wsnaW\u00ffIZ8\u008e\u00aa\u001c\u001c` c\u00f7\u00a13\u00f6\u0095\u00adk\u0082#\u0005\u001c\u008d\u00dd\u0005*+\u00923\u0004cJ\u0005\u00b6\u00dc\u001a\u00a0\u00a1\u0096\n\u00fdW\u001012X\u00da#\u00bf\nOl\u00e6N\u0013\u00be\u00cf\u000e[";
                        var17_6 = "\u00c2\u0001\u00cd\"9\u0081\u00e5\u0098%b,\u00e2\u001b\u00a0)\u0090\u0010\u00e5\u00f1\u0001\u0010pU\u00aa\\\u001c,%B\u001d\u00d3\u001c\u0018\u0010\t\u00065\u00c8!\b\u009f\u008f\u0018E\u00d1w\u00ed\u0018X\u00e3\u0010\u00de3wsnaW\u00ffIZ8\u008e\u00aa\u001c\u001c` c\u00f7\u00a13\u00f6\u0095\u00adk\u0082#\u0005\u001c\u008d\u00dd\u0005*+\u00923\u0004cJ\u0005\u00b6\u00dc\u001a\u00a0\u00a1\u0096\n\u00fdW\u001012X\u00da#\u00bf\nOl\u00e6N\u0013\u00be\u00cf\u000e[".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block13;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ChatMacroSerializer.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00acT\u0018\u001f\u0002\u0013~\u00e7;\u00bb\u0007\u00da\u00ec\u00abo\u0019\u0010\u00ef$\u00d0\u009c\u00b9\u00d9)\u00f7\b\u0016s=,\u00ad\u008a\u0000";
                            var17_6 = "\u00acT\u0018\u001f\u0002\u0013~\u00e7;\u00bb\u0007\u00da\u00ec\u00abo\u0019\u0010\u00ef$\u00d0\u009c\u00b9\u00d9)\u00f7\b\u0016s=,\u00ad\u008a\u0000".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ChatMacroSerializer.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                ChatMacroSerializer.b = var18_3;
                ChatMacroSerializer.c = new String[8];
                ChatMacroSerializer.g = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                RenderUtil08 = new byte[8];
                ItemUtil10 = RenderUtil08;
                RenderUtil08[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    ItemUtil10 = ItemUtil10;
                    ItemUtil10[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[WatermarkWidget];
                var3_13 = 0;
                var4_14 = "\u00d8c\u00a9\u0091\u0089\u00f3\u0093\u00b0\u00df\u0082\u00cf\u00f7e%o|";
                var5_15 = "\u00d8c\u00a9\u0091\u0089\u00f3\u0093\u00b0\u00df\u0082\u00cf\u00f7e%o|".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl73:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        ChatMacroSerializer.e = var6_12;
        ChatMacroSerializer.f = new Integer[WatermarkWidget];
        ChatMacroSerializer.O = new ChatMacroSerializer();
        670629952655226032L ^ var20;
        var22_20 = new PluginGeneratedSerialDescriptor("su.catlean.ChatMacro", ChatMacroSerializer.O, 4);
        1152874557732420579L ^ var20;
        var22_20.addElement("id", false);
        4889294644289173779L ^ var20;
        var22_20.addElement("bind", false);
        4808780464743364609L ^ var20;
        var22_20.addElement("enabled", false);
        5306968386076032182L ^ var20;
        var22_20.addElement("message", false);
        ChatMacroSerializer.H = var22_20;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x224E;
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
                throw new RuntimeException("su/catlean/ChatMacroSerializer", exception);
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
            ChatMacroSerializer.c[n11] = ChatMacroSerializer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ChatMacroSerializer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ChatMacroSerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5509;
        if (f[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = e[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])g.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ChatMacroSerializer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ChatMacroSerializer.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ChatMacroSerializer.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/ChatMacroSerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ChatMacroSerializer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(ChatMacroSerializer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

