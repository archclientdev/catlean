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
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.DiscordRpcAssets;
import su.catlean.KeyCombiner;
import su.catlean.JsonUtil27;
import su.catlean.ReflectionInterop;
import su.catlean.DiscordActivity;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class ActivitySerializer
implements GeneratedSerializer {
    @NotNull
    public static final ActivitySerializer L;
    @NotNull
    private static final SerialDescriptor E;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private ActivitySerializer() {
    }

    public final void v(int a10, @NotNull Encoder encoder, @NotNull DiscordActivity value, int a11, char a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ a;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)ActivitySerializer.a("y", (int)16014, (long)(0x14B7ADCE01D7FCL ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)ActivitySerializer.a("y", (int)23891, (long)(0x3646775F88F7B420L ^ l10))));
        SerialDescriptor serialDescriptor = E;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        DiscordActivity.t(value, compositeEncoder, serialDescriptor);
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
    public final DiscordActivity z(@NotNull Decoder decoder, char a, int a, int a) {
        block24: {
            block23: {
                var5_5 = ((long)a << 48 | (long)a << 32 >>> 16 | (long)a << 48 >>> 48) ^ ActivitySerializer.a;
                var7_6 = var5_5 ^ 67931605764708L;
                EnumHolder135 = ReflectionInterop.a("A", (long)-3668631333191467640L, (long)var5_5);
                Intrinsics.checkNotNullParameter(decoder, (String)ActivitySerializer.a("y", (int)27372, (long)(4881504040152778984L ^ var5_5)));
                var10_7 = ActivitySerializer.E;
                var11_8 = true;
                var13_9 = 0;
                var14_10 = null;
                var15_11 = null;
                var16_12 = null;
                var17_13 = null;
                var18_14 = null;
                var19_15 = decoder.beginStructure(var10_7);
                var20_16 = DiscordActivity.n();
                var9_17 = EnumHolder135;
                try {
                    try {
                        Proxy = var19_15;
                        if (var9_17 != false) break block23;
                        if (!Proxy.decodeSequentially()) break block24;
                    }
                    catch (UnknownFieldException ShaderManager) {
                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-3649053841265289621L, (long)var5_5);
                    }
                    Proxy = var19_15.decodeNullableSerializableElement(var10_7, 0, StringSerializer.INSTANCE, var14_10);
                }
                catch (UnknownFieldException Internal36) {
                    throw ReflectionInterop.a("A", (Object)Internal36, (long)-3649053841265289621L, (long)var5_5);
                }
            }
            var14_10 = (String)Proxy;
            var13_9 |= 1;
            var15_11 = var19_15.decodeNullableSerializableElement(var10_7, 1, StringSerializer.INSTANCE, var15_11);
            var13_9 |= WatermarkWidget;
            var16_12 = var19_15.decodeSerializableElement(var10_7, WatermarkWidget, JsonUtil27.r, var16_12);
            var13_9 |= 4;
            var17_13 = var19_15.decodeNullableSerializableElement(var10_7, 3, su.catlean.DiscordRpcAssets.X, var17_13);
            var13_9 |= ActivitySerializer.b("c", (int)29968, (long)(8125596244276661507L ^ var5_5));
            var18_14 = var19_15.decodeNullableSerializableElement(var10_7, 4, (DeserializationStrategy)var20_16[4].getValue(), var18_14);
            var13_9 |= ActivitySerializer.b("c", (int)201, (long)(8337960550217824473L ^ var5_5));
            try {
                ReflectionUtil156 /* !! */  = var9_17;
                if (a < '\u0000') ** GOTO lbl51
                if (ReflectionUtil156 /* !! */ ) {
                }
                ** GOTO lbl83
            }
            catch (UnknownFieldException EnumHolder136) {
                throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-3649053841265289621L, (long)var5_5);
            }
        }
        block18: do lbl-1000:
        // 7 sources

        {
            block27: {
                block25: {
                    ReflectionUtil156 /* !! */  = var11_8;
lbl51:
                    // WatermarkWidget sources

                    if (!ReflectionUtil156 /* !! */ ) ** GOTO lbl83
                    var12_18 = var19_15.decodeElementIndex(var10_7);
                    try {
                        try {
                            block26: {
                                EnumHolder137 /* !! */  = var9_17;
                                if (a < '\u0000') break block26;
                                if (EnumHolder137 /* !! */  != false) ** GOTO lbl84
                                EnumHolder137 /* !! */  = (CallSite)var12_18;
                            }
                            if (a < '\u0000') ** GOTO lbl76
                            if (var9_17 == false) {
                                break block25;
                            }
                            ** GOTO lbl74
                        }
                        catch (UnknownFieldException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-3649053841265289621L, (long)var5_5);
                        }
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-3649053841265289621L, (long)var5_5);
                    }
                }
                cfr_temp_0 = -2147483648;
                while (true) {
                    switch (cfr_temp_0 == -2147483648 ? EnumHolder137 /* !! */  : cfr_temp_0) {
                        case -1: {
                            ItemUtil10 = false;
lbl74:
                            // WatermarkWidget sources

                            var11_8 = ItemUtil10;
                            EnumHolder137 /* !! */  = var9_17;
lbl76:
                            // WatermarkWidget sources

                            if (a < '\u0000') ** GOTO lbl89
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 0: {
                            v10 = var19_15.decodeNullableSerializableElement(var10_7, 0, StringSerializer.INSTANCE, var14_10);
                            ** break;
                        }
                        default: {
                            break block18;
                        }
lbl83:
                        // WatermarkWidget sources

                        var19_15.endStructure(var10_7);
lbl84:
                        // WatermarkWidget sources

                        return new DiscordActivity(var13_9, var14_10, var15_11, var7_6, var16_12, var17_13, var18_14, null);
lbl85:
                        // WatermarkWidget sources

                        while (true) {
                            var14_10 = (String)v10;
                            var13_9 |= 1;
                            EnumHolder137 /* !! */  = var9_17;
lbl89:
                            // WatermarkWidget sources

                            if (a < '\u0000') ** GOTO lbl96
                            cfr_temp_0 = 1;
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                            break;
                        }
                        case 1: {
                            var15_11 = var19_15.decodeNullableSerializableElement(var10_7, 1, StringSerializer.INSTANCE, var15_11);
                            var13_9 |= WatermarkWidget;
                            EnumHolder137 /* !! */  = var9_17;
lbl96:
                            // WatermarkWidget sources

                            if (a < 0) ** GOTO lbl102
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case WatermarkWidget: {
                            var16_12 = var19_15.decodeSerializableElement(var10_7, WatermarkWidget, JsonUtil27.r, var16_12);
                            var13_9 |= 4;
                            EnumHolder137 /* !! */  = var9_17;
lbl102:
                            // WatermarkWidget sources

                            if (a < '\u0000') ** GOTO lbl108
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 3: {
                            var17_13 = var19_15.decodeNullableSerializableElement(var10_7, 3, su.catlean.DiscordRpcAssets.X, var17_13);
                            var13_9 |= ActivitySerializer.b("c", (int)3196, (long)(2250891622360855661L ^ var5_5));
                            EnumHolder137 /* !! */  = var9_17;
lbl108:
                            // WatermarkWidget sources

                            if (a <= 0) continue block18;
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 4: 
                    }
                    break;
                }
                break block27;
                if (true) ** continue;
            }
            var18_14 = var19_15.decodeNullableSerializableElement(var10_7, 4, (DeserializationStrategy)var20_16[4].getValue(), var18_14);
            var13_9 |= ActivitySerializer.b("c", (int)6108, (long)(1690041762203086798L ^ var5_5));
            EnumHolder137 /* !! */  = var9_17;
        } while (EnumHolder137 /* !! */  == false);
        v10 = new UnknownFieldException(var12_18);
        ** while (a <= 0)
lbl120:
        // 1 sources

        throw v10;
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return E;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        Lazy[] lazyArray = DiscordActivity.n();
        KSerializer[] kSerializerArray = new KSerializer[]{BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), JsonUtil27.r, BuiltinSerializersKt.getNullable(su.catlean.DiscordRpcAssets.X), BuiltinSerializersKt.getNullable((KSerializer)lazyArray[4].getValue())};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x60AB883E6D3FL;
        long l11 = l10 ^ 0x67DA08BEEA30L;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 48);
        int n12 = (int)(l11 << 48 >>> 48);
        this.v(n10, encoder, (DiscordActivity)value, n11, (char)n12);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x47799E3DC39BL;
        long l11 = l10 ^ 0x64261FD0FE4L;
        int n10 = (int)(l11 >>> 48);
        int n11 = (int)(l11 << 16 >>> 32);
        int n12 = (int)(l11 << 48 >>> 48);
        return this.z(decoder, (char)n10, n11, n12);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ActivitySerializer.a = KeyCombiner.a(7240323198679147411L, 7459196535114331157L, MethodHandles.lookup().lookupClass()).a(90306608669864L);
                        var20 = ActivitySerializer.a ^ 82003490393126L;
                        ActivitySerializer.d = new HashMap<K, V>(13);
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
                        var18_3 = new String[9];
                        var16_4 = 0;
                        var15_5 = "\u00adt\u00b5\u009bhr6Z;\u00a6nOn\u00d0\u0096\u00c1!1wy\u00d2\u00c1s\u0088\u000eL\u008a\u00a2\u00a0Kt\u0089\u0010m\u00da\u00d3\u00e0\u00e5\u00b60\u00e4\u00e5WK\u00cdB\t\u00e4\u0082\u0010\u00f7\u0093K8/\u00c1j\u0086>7\u00de\u00a1u\u00d5*\u00f4\u0010\u0016\u00a5\u0010\u0090E\u00ba\u0081C#\u00cf\u00d0Td\u00bc\u00c4\u00c5\u0010-\u000e\u00feY\u00f3]\u00ebe\u00fe\u008f\u0088\u00ae\u00f3R\u008e<\u0010B\u001a\u00b1e\u00d2\u00f1t \u0017\u00e4EpK=\u00d6\u00fe :T\u00df#\u00c7\u001e\u00d2\u0082\u00e3\u0013/\u00a7yg\u0097\u00fbC[\u00f93\u00a9K\u0085\u008b)\u00a2\u00e7\u00ea\u00a3Gr\u00af";
                        var17_6 = "\u00adt\u00b5\u009bhr6Z;\u00a6nOn\u00d0\u0096\u00c1!1wy\u00d2\u00c1s\u0088\u000eL\u008a\u00a2\u00a0Kt\u0089\u0010m\u00da\u00d3\u00e0\u00e5\u00b60\u00e4\u00e5WK\u00cdB\t\u00e4\u0082\u0010\u00f7\u0093K8/\u00c1j\u0086>7\u00de\u00a1u\u00d5*\u00f4\u0010\u0016\u00a5\u0010\u0090E\u00ba\u0081C#\u00cf\u00d0Td\u00bc\u00c4\u00c5\u0010-\u000e\u00feY\u00f3]\u00ebe\u00fe\u008f\u0088\u00ae\u00f3R\u008e<\u0010B\u001a\u00b1e\u00d2\u00f1t \u0017\u00e4EpK=\u00d6\u00fe :T\u00df#\u00c7\u001e\u00d2\u0082\u00e3\u0013/\u00a7yg\u0097\u00fbC[\u00f93\u00a9K\u0085\u008b)\u00a2\u00e7\u00ea\u00a3Gr\u00af".length();
                        var14_7 = 32;
                        var13_8 = -1;
lbl20:
                        // WatermarkWidget sources

                        while (true) {
                            Internal36 = ++var13_8;
                            ReflectionUtil156 = var15_5.substring(Internal36, Internal36 + var14_7);
                            EnumHolder136 = -1;
                            break block18;
                            break;
                        }
lbl25:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ActivitySerializer.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00ba\u0090\u00bes\u00ed\u00de`\u00be\u00dfM\u00d2\u00de\u0082\u000b;\u00a4\u0010\u00e5uo\u0089Qko\u00a9\u009f\u00b2\u00a1/\u009a\u0095J\u008a";
                            var17_6 = "\u00ba\u0090\u00bes\u00ed\u00de`\u00be\u00dfM\u00d2\u00de\u0082\u000b;\u00a4\u0010\u00e5uo\u0089Qko\u00a9\u009f\u00b2\u00a1/\u009a\u0095J\u008a".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl34:
                            // WatermarkWidget sources

                            while (true) {
                                EnumHolder137 = ++var13_8;
                                ReflectionUtil156 = var15_5.substring(EnumHolder137, EnumHolder137 + var14_7);
                                EnumHolder136 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl39:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ActivitySerializer.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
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
                ActivitySerializer.b = var18_3;
                ActivitySerializer.c = new String[9];
                ActivitySerializer.g = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u00a8\u00f0s\u00cb\u00cbL\u00e3N9\u0001$$\u00ddW\u008dW";
                var5_15 = "\u00a8\u00f0s\u00cb\u00cbL\u00e3N9\u0001$$\u00ddW\u008dW".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u000eSn\tH\u00d3\u001e|\u00d6]T\u00b4o\u0015Y\f";
                    var5_15 = "\u000eSn\tH\u00d3\u001e|\u00d6]T\u00b4o\u0015Y\f".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[WatermarkWidget] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[WatermarkWidget] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl104:
                // 1 sources

                ** continue;
            }
        }
        ActivitySerializer.e = var6_12;
        ActivitySerializer.f = new Integer[4];
        ActivitySerializer.L = new ActivitySerializer();
        7686159013996230152L ^ var20;
        var22_20 = new PluginGeneratedSerialDescriptor("su.catlean.DiscordActivity", ActivitySerializer.L, 5);
        70200850878524646L ^ var20;
        var22_20.addElement("details", false);
        8856109737981368683L ^ var20;
        var22_20.addElement("state", false);
        8210907989667784980L ^ var20;
        var22_20.addElement("timestamps", false);
        3424951236604544910L ^ var20;
        var22_20.addElement("assets", false);
        8431987645222741805L ^ var20;
        var22_20.addElement("buttons", false);
        ActivitySerializer.E = var22_20;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x6E7F;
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
                throw new RuntimeException("su/catlean/ActivitySerializer", exception);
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
            ActivitySerializer.c[n11] = ActivitySerializer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ActivitySerializer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ActivitySerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x746D;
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
                throw new RuntimeException("su/catlean/ActivitySerializer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ActivitySerializer.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ActivitySerializer.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ActivitySerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ActivitySerializer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ActivitySerializer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

