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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.WayPoint;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class WayPointSerializer
implements GeneratedSerializer {
    @NotNull
    public static final WayPointSerializer t;
    @NotNull
    private static final SerialDescriptor P;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private WayPointSerializer() {
    }

    public final void P(@NotNull Encoder encoder, @NotNull WayPoint value, int a10, byte a11, int a12) {
        long l10 = ((long)a10 << 32 | (long)a11 << 56 >>> 32 | (long)a12 << 40 >>> 40) ^ a;
        long l11 = l10 ^ 0x4F0E5A1E01B0L;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)WayPointSerializer.a("w", (int)13439, (long)(0x3965F7A9A3DF42DDL ^ l10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)WayPointSerializer.a("w", (int)13415, (long)(0x3B89F038D4C442C0L ^ l10))));
        SerialDescriptor serialDescriptor = P;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        WayPoint.Y(value, l11, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final WayPoint W(long a, @NotNull Decoder decoder) {
        block27: {
            block28: {
                block25: {
                    block26: {
                        block24: {
                            var4_3 = (a = WayPointSerializer.a ^ a) ^ 58639104603838L;
                            EnumHolder135 = ReflectionInterop.a("A", (long)-730922436232764011L, (long)a);
                            Intrinsics.checkNotNullParameter(decoder, (String)WayPointSerializer.a("w", (int)31525, (long)(7459582960267599162L ^ a)));
                            var7_4 = WayPointSerializer.P;
                            var8_5 = 1;
                            var10_6 = 0;
                            var11_7 = null;
                            var12_8 = 0;
                            var13_9 = 0;
                            var14_10 = 0;
                            var15_11 = null;
                            var6_12 = EnumHolder135;
                            var16_13 = 0;
                            var17_14 = false;
                            var18_15 = decoder.beginStructure(var7_4);
                            try {
                                try {
                                    Proxy = var18_15;
                                    if (var6_12 != null) break block24;
                                    if (Proxy.decodeSequentially()) {
                                    }
                                    ** GOTO lbl50
                                }
                                catch (UnknownFieldException ShaderManager) {
                                    throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-782343371322582581L, (long)a);
                                }
                                Proxy = var18_15;
                            }
                            catch (UnknownFieldException Internal36) {
                                throw ReflectionInterop.a("A", (Object)Internal36, (long)-782343371322582581L, (long)a);
                            }
                        }
                        var11_7 = Proxy.decodeStringElement(var7_4, 0);
                        var10_6 |= 1;
                        var12_8 = var18_15.decodeIntElement(var7_4, 1);
                        var10_6 |= WatermarkWidget;
                        var13_9 = var18_15.decodeIntElement(var7_4, WatermarkWidget);
                        var10_6 |= 4;
                        var14_10 = var18_15.decodeIntElement(var7_4, 3);
                        var10_6 |= WayPointSerializer.b("b", (int)25412, (long)(5089037491743325849L ^ a));
                        var15_11 = var18_15.decodeStringElement(var7_4, 4);
                        var10_6 |= WayPointSerializer.b("b", (int)29221, (long)(4699800952342114300L ^ a));
                        var16_13 = var18_15.decodeIntElement(var7_4, 5);
                        var10_6 |= WayPointSerializer.b("b", (int)26209, (long)(7159875815063223226L ^ a));
                        ReflectionUtil156 = var18_15;
                        EnumHolder136 = var7_4;
                        if (a <= 0L) break block28;
                        var17_14 = ReflectionUtil156.decodeBooleanElement(EnumHolder136, (int)WayPointSerializer.b("b", (int)2110, (long)(2155677365376816620L ^ a)));
                        var10_6 |= WayPointSerializer.b("b", (int)31329, (long)(3129836369288357819L ^ a));
                        try {
                            if (var6_12 == null) break block25;
lbl50:
                            // 10 sources

                            while (var8_5 != 0) {
                                break block26;
                            }
                            break block25;
                        }
                        catch (UnknownFieldException EnumHolder137) {
                            throw ReflectionInterop.a("A", (Object)EnumHolder137, (long)-782343371322582581L, (long)a);
                        }
                    }
                    var9_16 = var18_15.decodeElementIndex(var7_4);
                    do {
                        try {
                            try {
                                if (var6_12 != null) break block27;
                                ReflectionUtil157 = var9_16;
                                if (var6_12 == null) {
                                }
                                ** GOTO lbl72
                            }
                            catch (UnknownFieldException RenderUtil08) {
                                throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-782343371322582581L, (long)a);
                            }
                        }
                        catch (UnknownFieldException ItemUtil10) {
                            throw ReflectionInterop.a("A", (Object)ItemUtil10, (long)-782343371322582581L, (long)a);
                        }
                        {
                            ** switch (ReflectionUtil157)
                        }
lbl-1000:
                        // 1 sources

                        {
                            case -1: {
                                ReflectionUtil157 = 0;
lbl72:
                                // WatermarkWidget sources

                                var8_5 = ReflectionUtil157;
                                v10 = var6_12;
                                if (a <= 0L) ** GOTO lbl80
                                if (v10 == null) ** GOTO lbl50
                            }
lbl76:
                            // WatermarkWidget sources

                            case 0: {
                                var11_7 = var18_15.decodeStringElement(var7_4, 0);
                                var10_6 |= 1;
                                v10 = var6_12;
lbl80:
                                // WatermarkWidget sources

                                if (a < 0L) ** GOTO lbl86
                                if (v10 == null) ** GOTO lbl50
                            }
lbl82:
                            // WatermarkWidget sources

                            case 1: {
                                var12_8 = var18_15.decodeIntElement(var7_4, 1);
                                var10_6 |= WatermarkWidget;
                                v10 = var6_12;
lbl86:
                                // WatermarkWidget sources

                                if (a <= 0L) ** GOTO lbl92
                                if (v10 == null) ** GOTO lbl50
                            }
lbl88:
                            // WatermarkWidget sources

                            case WatermarkWidget: {
                                var13_9 = var18_15.decodeIntElement(var7_4, WatermarkWidget);
                                var10_6 |= 4;
                                v10 = var6_12;
lbl92:
                                // WatermarkWidget sources

                                if (a <= 0L) ** GOTO lbl98
                                if (v10 == null) ** GOTO lbl50
                            }
lbl94:
                            // WatermarkWidget sources

                            case 3: {
                                var14_10 = var18_15.decodeIntElement(var7_4, 3);
                                var10_6 |= WayPointSerializer.b("b", (int)24720, (long)(5304825156328979791L ^ a));
                                v10 = var6_12;
lbl98:
                                // WatermarkWidget sources

                                if (a <= 0L) ** GOTO lbl104
                                if (v10 == null) ** GOTO lbl50
                            }
lbl100:
                            // WatermarkWidget sources

                            case 4: {
                                var15_11 = var18_15.decodeStringElement(var7_4, 4);
                                var10_6 |= WayPointSerializer.b("b", (int)11763, (long)(140958147441012781L ^ a));
                                v10 = var6_12;
lbl104:
                                // WatermarkWidget sources

                                if (a <= 0L) ** GOTO lbl110
                                if (v10 == null) ** GOTO lbl50
                            }
lbl106:
                            // WatermarkWidget sources

                            case 5: {
                                var16_13 = var18_15.decodeIntElement(var7_4, 5);
                                var10_6 |= WayPointSerializer.b("b", (int)4274, (long)(8408141994942827874L ^ a));
                                v10 = var6_12;
lbl110:
                                // WatermarkWidget sources

                                if (a < 0L) ** GOTO lbl116
                                if (v10 == null) ** GOTO lbl50
                            }
lbl112:
                            // WatermarkWidget sources

                            case 6: {
                                var17_14 = var18_15.decodeBooleanElement(var7_4, (int)WayPointSerializer.b("b", (int)2110, (long)(2155677365376816620L ^ a)));
                                var10_6 |= WayPointSerializer.b("b", (int)12813, (long)(94781527226953692L ^ a));
                                v10 = var6_12;
lbl116:
                                // WatermarkWidget sources

                                if (v10 == null) ** break;
                            }
                        }
lbl117:
                        // WatermarkWidget sources

                    } while (a <= 0L);
                    throw new UnknownFieldException(var9_16);
                }
                ReflectionUtil156 = var18_15;
                EnumHolder136 = var7_4;
            }
            ReflectionUtil156.endStructure(EnumHolder136);
        }
        return new WayPoint(var10_6, var11_7, var12_8, var13_9, var4_3, var14_10, var15_11, var16_13, var17_14, null);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return P;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        long l10 = a ^ 0x73C162F3F3B8L;
        long cfr_ignored_0 = 0x76DB607079ABDC73L ^ l10;
        KSerializer[] kSerializerArray = new KSerializer[7];
        kSerializerArray[0] = StringSerializer.INSTANCE;
        kSerializerArray[1] = IntSerializer.INSTANCE;
        kSerializerArray[WatermarkWidget] = IntSerializer.INSTANCE;
        kSerializerArray[3] = IntSerializer.INSTANCE;
        kSerializerArray[4] = StringSerializer.INSTANCE;
        kSerializerArray[5] = IntSerializer.INSTANCE;
        long cfr_ignoredFixall = 0x2792987AAFCF76A5L ^ l10;
        kSerializerArray[6] = BooleanSerializer.INSTANCE;
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x2A468A759120L;
        long l11 = l10 ^ 0x2A392266F51AL;
        int n10 = (int)(l11 >>> 32);
        int n11 = (int)(l11 << 32 >>> 56);
        int n12 = (int)(l11 << 40 >>> 40);
        this.P(encoder, (WayPoint)value, n10, (byte)n11, n12);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x1C1000AEA6EBL;
        long l11 = l10 ^ 0x19E538265268L;
        return this.W(l11, decoder);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        WayPointSerializer.a = KeyCombiner.a(311587260378144109L, 7808987148931892461L, MethodHandles.lookup().lookupClass()).a(51323842450202L);
                        var20 = WayPointSerializer.a ^ 76483069995518L;
                        WayPointSerializer.d = new HashMap<K, V>(13);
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
                        var15_5 = "\u0006\u0016r\u009f\u009e<4\u00a5\u00a9\u0015'\u00a8O\u0099}*\u0010\u00bfA\u001f=#<\u00fc\u00a5\u009d\u00e1[:\u00b0\u00b93\u00e3 \u0015\u000eD\u00f0K\u0086\u0099Ma\u00d0o{W\u0001\u0011\u008a\u0005)\u00e8\u00a8f\u00f4\u0015\u00b4\u00f2\u00ad\u00e9\u0004<\u000f\u009dQ\u0010\u00d3\u0098s\u00f9\u00b2\u00e6S\u0092\u00b9\u00f3\u00cc\u00a4&\u00ba\u00df\u00db\u0010\u00b3\u00b9SR\u008b\u008d\u009e:\t\u00acl\t\b\u0000\u00ae\u0089\u0010hY\u000bd\u00f1\u00bf\u00ca\u00e0's\u00ad\u00ed\u00ea\u00d6U\u00ad";
                        var17_6 = "\u0006\u0016r\u009f\u009e<4\u00a5\u00a9\u0015'\u00a8O\u0099}*\u0010\u00bfA\u001f=#<\u00fc\u00a5\u009d\u00e1[:\u00b0\u00b93\u00e3 \u0015\u000eD\u00f0K\u0086\u0099Ma\u00d0o{W\u0001\u0011\u008a\u0005)\u00e8\u00a8f\u00f4\u0015\u00b4\u00f2\u00ad\u00e9\u0004<\u000f\u009dQ\u0010\u00d3\u0098s\u00f9\u00b2\u00e6S\u0092\u00b9\u00f3\u00cc\u00a4&\u00ba\u00df\u00db\u0010\u00b3\u00b9SR\u008b\u008d\u009e:\t\u00acl\t\b\u0000\u00ae\u0089\u0010hY\u000bd\u00f1\u00bf\u00ca\u00e0's\u00ad\u00ed\u00ea\u00d6U\u00ad".length();
                        var14_7 = 16;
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
                            var18_3[var16_4++] = WayPointSerializer.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0002L8\u00bb_\u00e8\u0080z\u00fd\u00cd\u00da!\fo\u0094\\\u0013]\u001c?J\u0089\u00e4\u0007\u0010\u00b6\u00e5%\u007f\u00e4\u00b4S\u0005\u00a8\u00cdS\u00a9s\u00b3p&";
                            var17_6 = "\u0002L8\u00bb_\u00e8\u0080z\u00fd\u00cd\u00da!\fo\u0094\\\u0013]\u001c?J\u0089\u00e4\u0007\u0010\u00b6\u00e5%\u007f\u00e4\u00b4S\u0005\u00a8\u00cdS\u00a9s\u00b3p&".length();
                            var14_7 = 24;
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
                            var18_3[var16_4++] = WayPointSerializer.a(var19_9).intern();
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
                WayPointSerializer.b = var18_3;
                WayPointSerializer.c = new String[8];
                WayPointSerializer.g = new HashMap<K, V>(13);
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
                var6_12 = new long[12];
                var3_13 = 0;
                var4_14 = "o\u00a4ks]\u00be\u008a\u0094\u00c4\u0084D\u00a0\u0005k}Q\u0083\u00b7\u00d9\u00a8\u009d\u00c44\u00a4J\u00fd2AOu\u00cdpN\u008c\u00911\u00f8\u00c5\u00ff\u00ac0\u00cep\u00bbI\u00cf\u00bf\u0018\u00e7k\u00c4\u00cf\u00a5\u000b\u0093\u0005\u00a2\u0003\u00fc\u0099\u0097A)\u00ba\u00167$\u0088\u0080\u0086\u00e5\u0095f8\u0091\u00e1\u0085'\u0000\u00c7";
                var5_15 = "o\u00a4ks]\u00be\u008a\u0094\u00c4\u0084D\u00a0\u0005k}Q\u0083\u00b7\u00d9\u00a8\u009d\u00c44\u00a4J\u00fd2AOu\u00cdpN\u008c\u00911\u00f8\u00c5\u00ff\u00ac0\u00cep\u00bbI\u00cf\u00bf\u0018\u00e7k\u00c4\u00cf\u00a5\u000b\u0093\u0005\u00a2\u0003\u00fc\u0099\u0097A)\u00ba\u00167$\u0088\u0080\u0086\u00e5\u0095f8\u0091\u00e1\u0085'\u0000\u00c7".length();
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
                    var4_14 = "?&\u0002\u009c8\u008e\rry\u00fa\u00f9`\u00be\u0092\u00aaw";
                    var5_15 = "?&\u0002\u009c8\u008e\rry\u00fa\u00f9`\u00be\u0092\u00aaw".length();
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
        WayPointSerializer.e = var6_12;
        WayPointSerializer.f = new Integer[12];
        WayPointSerializer.t = new WayPointSerializer();
        5891714860711645086L ^ var20;
        1685897990910104942L ^ var20;
        var22_20 = new PluginGeneratedSerialDescriptor("su.catlean.WayPoint", WayPointSerializer.t, 7);
        7804320313193405917L ^ var20;
        var22_20.addElement("id", false);
        var22_20.addElement("x", false);
        var22_20.addElement("y", false);
        var22_20.addElement("z", false);
        6800453664751810478L ^ var20;
        var22_20.addElement("server", true);
        8428651281825671778L ^ var20;
        var22_20.addElement("dimension", true);
        5909193755882496232L ^ var20;
        var22_20.addElement("visible", true);
        WayPointSerializer.P = var22_20;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1298;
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
                throw new RuntimeException("su/catlean/WayPointSerializer", exception);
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
            WayPointSerializer.c[n11] = WayPointSerializer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = WayPointSerializer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/WayPointSerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x695A;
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
                throw new RuntimeException("su/catlean/WayPointSerializer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            WayPointSerializer.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = WayPointSerializer.b(n10, l10);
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
            throw new RuntimeException("su/catlean/WayPointSerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WayPointSerializer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WayPointSerializer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

