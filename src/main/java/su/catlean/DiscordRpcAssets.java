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
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.ActivityAsset;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class DiscordRpcAssets
implements GeneratedSerializer {
    @NotNull
    public static final g X;
    @NotNull
    private static final SerialDescriptor C;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private DiscordRpcAssets() {
    }

    public final void j(@NotNull Encoder encoder, @NotNull ActivityAsset value, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)su.catlean.DiscordRpcAssets.a("d", (int)11759, (long)(0x4978AA150EBAB75L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)su.catlean.DiscordRpcAssets.a("d", (int)31315, (long)(0x570D7205E363FCC8L ^ a10))));
        SerialDescriptor serialDescriptor = C;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        ActivityAsset.T(value, compositeEncoder, serialDescriptor);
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
    public final ActivityAsset i(@NotNull Decoder decoder, long a) {
        block23: {
            block22: {
                var4_3 = (a = su.catlean.DiscordRpcAssets.a ^ a) ^ 37975517648279L;
                Intrinsics.checkNotNullParameter(decoder, (String)su.catlean.DiscordRpcAssets.a("d", (int)11668, (long)(4145504084983546260L ^ a)));
                var7_4 = su.catlean.DiscordRpcAssets.C;
                var8_5 = true;
                var6_6 = ReflectionInterop.a("A", (long)-8627238220065181031L, (long)a);
                var10_7 = 0;
                var11_8 = null;
                var12_9 = null;
                var13_10 = null;
                var14_11 = null;
                var15_12 = decoder.beginStructure(var7_4);
                try {
                    try {
                        EnumHolder135 = var15_12;
                        if (var6_6 == false) break block22;
                        if (!EnumHolder135.decodeSequentially()) break block23;
                    }
                    catch (UnknownFieldException Proxy) {
                        throw ReflectionInterop.a("A", (Object)Proxy, (long)-8631717055350020653L, (long)a);
                    }
                    EnumHolder135 = var15_12.decodeNullableSerializableElement(var7_4, 0, StringSerializer.INSTANCE, var11_8);
                }
                catch (UnknownFieldException ShaderManager) {
                    throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-8631717055350020653L, (long)a);
                }
            }
            var11_8 = (String)EnumHolder135;
            var10_7 |= 1;
            var12_9 = var15_12.decodeNullableSerializableElement(var7_4, 1, StringSerializer.INSTANCE, var12_9);
            var10_7 |= WatermarkWidget;
            var13_10 = var15_12.decodeNullableSerializableElement(var7_4, WatermarkWidget, StringSerializer.INSTANCE, var13_10);
            var10_7 |= 4;
            var14_11 = var15_12.decodeNullableSerializableElement(var7_4, 3, StringSerializer.INSTANCE, var14_11);
            var10_7 |= su.catlean.DiscordRpcAssets.b("f", (int)26209, (long)(166094161108516404L ^ a));
            try {
                Internal36 /* !! */  = var6_6;
                if (a < 0L) ** GOTO lbl45
                if (!Internal36 /* !! */ ) {
                }
                ** GOTO lbl77
            }
            catch (UnknownFieldException ReflectionUtil156) {
                throw ReflectionInterop.a("A", (Object)ReflectionUtil156, (long)-8631717055350020653L, (long)a);
            }
        }
        block17: do lbl-1000:
        // 6 sources

        {
            block26: {
                block24: {
                    Internal36 /* !! */  = var8_5;
lbl45:
                    // WatermarkWidget sources

                    if (!Internal36 /* !! */ ) ** GOTO lbl77
                    var9_13 = var15_12.decodeElementIndex(var7_4);
                    try {
                        try {
                            block25: {
                                EnumHolder136 /* !! */  = var6_6;
                                if (a < 0L) break block25;
                                if (EnumHolder136 /* !! */  == false) ** GOTO lbl78
                                EnumHolder136 /* !! */  = (CallSite)var9_13;
                            }
                            if (a <= 0L) ** GOTO lbl70
                            if (var6_6 != false) {
                                break block24;
                            }
                            ** GOTO lbl68
                        }
                        catch (UnknownFieldException EnumHolder137) {
                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-8631717055350020653L, (long)a);
                        }
                    }
                    catch (UnknownFieldException ReflectionUtil157) {
                        throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-8631717055350020653L, (long)a);
                    }
                }
                cfr_temp_0 = -2147483648;
                while (true) {
                    switch (cfr_temp_0 == -2147483648 ? EnumHolder136 /* !! */  : cfr_temp_0) {
                        case -1: {
                            RenderUtil08 = false;
lbl68:
                            // WatermarkWidget sources

                            var8_5 = RenderUtil08;
                            EnumHolder136 /* !! */  = var6_6;
lbl70:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl83
                            if (EnumHolder136 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case 0: {
                            ItemUtil10 = var15_12.decodeNullableSerializableElement(var7_4, 0, StringSerializer.INSTANCE, var11_8);
                            ** break;
                        }
                        default: {
                            break block17;
                        }
lbl77:
                        // WatermarkWidget sources

                        var15_12.endStructure(var7_4);
lbl78:
                        // WatermarkWidget sources

                        return new ActivityAsset(var10_7, var11_8, var12_9, var4_3, var13_10, var14_11, null);
lbl79:
                        // WatermarkWidget sources

                        while (true) {
                            var11_8 = (String)ItemUtil10;
                            var10_7 |= 1;
                            EnumHolder136 /* !! */  = var6_6;
lbl83:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl90
                            cfr_temp_0 = 1;
                            if (EnumHolder136 /* !! */  != false) ** GOTO lbl-1000
                            break;
                        }
                        case 1: {
                            var12_9 = var15_12.decodeNullableSerializableElement(var7_4, 1, StringSerializer.INSTANCE, var12_9);
                            var10_7 |= WatermarkWidget;
                            EnumHolder136 /* !! */  = var6_6;
lbl90:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl96
                            if (EnumHolder136 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case WatermarkWidget: {
                            var13_10 = var15_12.decodeNullableSerializableElement(var7_4, WatermarkWidget, StringSerializer.INSTANCE, var13_10);
                            var10_7 |= 4;
                            EnumHolder136 /* !! */  = var6_6;
lbl96:
                            // WatermarkWidget sources

                            if (a <= 0L) continue block17;
                            if (EnumHolder136 /* !! */  != false) ** GOTO lbl-1000
                        }
                        case 3: 
                    }
                    break;
                }
                break block26;
                if (true) ** continue;
            }
            var14_11 = var15_12.decodeNullableSerializableElement(var7_4, 3, StringSerializer.INSTANCE, var14_11);
            var10_7 |= su.catlean.DiscordRpcAssets.b("f", (int)26561, (long)(3594738692894932885L ^ a));
            EnumHolder136 /* !! */  = var6_6;
        } while (EnumHolder136 /* !! */  != false);
        ItemUtil10 = new UnknownFieldException(var9_13);
        ** while (a < 0L)
lbl108:
        // 1 sources

        throw ItemUtil10;
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return C;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArray = new KSerializer[]{BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE), BuiltinSerializersKt.getNullable(StringSerializer.INSTANCE)};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x292A7541DB6DL;
        long l11 = l10 ^ 0xE5EE262F885L;
        this.j(encoder, (ActivityAsset)value, l11);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x3497BC8EF2ACL;
        long l11 = l10 ^ 0x6B7362B67BDCL;
        return this.i(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        su.catlean.DiscordRpcAssets.a = KeyCombiner.a(2855127487361850362L, 5382185011501321625L, MethodHandles.lookup().lookupClass()).a(49392340498782L);
                        var20 = su.catlean.DiscordRpcAssets.a ^ 85085319151594L;
                        su.catlean.DiscordRpcAssets.d = new HashMap<K, V>(13);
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
                        var15_5 = "\u00155\u001d\u00a0\u00b3\u00b4\u009e\u00cb\u0019l7\u0097[\u009ea\u00b7\u0010\u001a\u0018\u0096d\u00c5gM\u00bd\u00c48Pr\u00ceR\u00e1J\u00106\u0006\u00f7\u00b01+\u00fa\u0094,\u00fb\u00b0\u00dd\u00e9Z\u009c\u00b8 '\u000e\u00b6\u0015\u00a3\u0092\u0002o\u00f5\u00cf\u00b7\u00a3\u00b7\u00a2x\u00f8\u00df\"\u00eb\u0012\u0081\u00e4\u00b9L2\u00b0\u00c9\u001e\u0004K\u001aS\u0018%{\u00c3\u000f3\u00f8\u0097\u008a\u00ee\u00feZz\u00ede`\u00d3<\u00a1\u00b4|h\u0093\u007f\u0085 Z\u00dcD\u00dc\u00c7c\u00d1o~E\u00cd\u00ad(\u00db\u00f6\\\u00b1\u00b6DL\u001e:\u00a8\u001b\u00f2\u0004\u0083\u00f8\u000f\u0007\u00cc\u0088";
                        var17_6 = "\u00155\u001d\u00a0\u00b3\u00b4\u009e\u00cb\u0019l7\u0097[\u009ea\u00b7\u0010\u001a\u0018\u0096d\u00c5gM\u00bd\u00c48Pr\u00ceR\u00e1J\u00106\u0006\u00f7\u00b01+\u00fa\u0094,\u00fb\u00b0\u00dd\u00e9Z\u009c\u00b8 '\u000e\u00b6\u0015\u00a3\u0092\u0002o\u00f5\u00cf\u00b7\u00a3\u00b7\u00a2x\u00f8\u00df\"\u00eb\u0012\u0081\u00e4\u00b9L2\u00b0\u00c9\u001e\u0004K\u001aS\u0018%{\u00c3\u000f3\u00f8\u0097\u008a\u00ee\u00feZz\u00ede`\u00d3<\u00a1\u00b4|h\u0093\u007f\u0085 Z\u00dcD\u00dc\u00c7c\u00d1o~E\u00cd\u00ad(\u00db\u00f6\\\u00b1\u00b6DL\u001e:\u00a8\u001b\u00f2\u0004\u0083\u00f8\u000f\u0007\u00cc\u0088".length();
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
                            var18_3[var16_4++] = su.catlean.DiscordRpcAssets.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "n\u00b9\u0094\u000f\u00a6\n\u00e7\u00f5\u0099\u0018K\u00a12\u00a6\u00fb\u00f8\u00ff'\u00d7\"f\u0001I\u0013 \u0081E\u00ead\u00a3Ve\u0082J\u0098Z\u00f3\u00e7>\u00a8\u0094\u008ez\u0012\u009b\u0019y\u00acG 0d\u00bdt#t\u00d7";
                            var17_6 = "n\u00b9\u0094\u000f\u00a6\n\u00e7\u00f5\u0099\u0018K\u00a12\u00a6\u00fb\u00f8\u00ff'\u00d7\"f\u0001I\u0013 \u0081E\u00ead\u00a3Ve\u0082J\u0098Z\u00f3\u00e7>\u00a8\u0094\u008ez\u0012\u009b\u0019y\u00acG 0d\u00bdt#t\u00d7".length();
                            var14_7 = 24;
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
                            var18_3[var16_4++] = su.catlean.DiscordRpcAssets.a(var19_9).intern();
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
                su.catlean.DiscordRpcAssets.b = var18_3;
                su.catlean.DiscordRpcAssets.c = new String[8];
                su.catlean.DiscordRpcAssets.g = new HashMap<K, V>(13);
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
                var4_14 = "i\u0012\u0080\u00e4\u00f1\u00e1\u00bf\u00b0\u00be\u0092\u00981l\u0089\u00f6+";
                var5_15 = "i\u0012\u0080\u00e4\u00f1\u00e1\u00bf\u00b0\u00be\u0092\u00981l\u0089\u00f6+".length();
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
        su.catlean.DiscordRpcAssets.e = var6_12;
        su.catlean.DiscordRpcAssets.f = new Integer[WatermarkWidget];
        su.catlean.DiscordRpcAssets.X = new DiscordRpcAssets();
        5386899851935700884L ^ var20;
        var22_20 = new PluginGeneratedSerialDescriptor("su.catlean.ActivityAsset", su.catlean.DiscordRpcAssets.X, 4);
        3064111113127324974L ^ var20;
        var22_20.addElement("largeImage", false);
        8350709196117074705L ^ var20;
        var22_20.addElement("largeText", false);
        3476638570800204885L ^ var20;
        var22_20.addElement("smallImage", false);
        1254560717436314800L ^ var20;
        var22_20.addElement("smallText", false);
        su.catlean.DiscordRpcAssets.C = var22_20;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2572;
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
                throw new RuntimeException("su/catlean/DiscordRpcAssets", exception);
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
            su.catlean.DiscordRpcAssets.c[n11] = su.catlean.DiscordRpcAssets.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = su.catlean.DiscordRpcAssets.a(n10, l10);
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
            throw new RuntimeException("su/catlean/DiscordRpcAssets" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x5125;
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
                throw new RuntimeException("su/catlean/DiscordRpcAssets", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            su.catlean.DiscordRpcAssets.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = su.catlean.DiscordRpcAssets.b(n10, l10);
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
            throw new RuntimeException("su/catlean/DiscordRpcAssets" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(g.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(g.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

