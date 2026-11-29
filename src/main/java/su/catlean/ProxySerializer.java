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
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.Proxy;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class ProxySerializer
implements GeneratedSerializer {
    @NotNull
    public static final ProxySerializer q;
    @NotNull
    private static final SerialDescriptor r;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private ProxySerializer() {
    }

    public final void C(@NotNull Encoder encoder, long a10, @NotNull Proxy value) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)ProxySerializer.a("z", (int)21644, (long)(0x4A5B3246B6336BE1L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)ProxySerializer.a("z", (int)28548, (long)(0x315ABD905FEF50EDL ^ a10))));
        SerialDescriptor serialDescriptor = r;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        Proxy.e(value, compositeEncoder, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @NotNull
    public final Proxy P(@NotNull Decoder decoder, long a) {
        block26: {
            block27: {
                block24: {
                    block25: {
                        block23: {
                            var4_3 = (a = ProxySerializer.a ^ a) ^ 54957612648203L;
                            Intrinsics.checkNotNullParameter(decoder, (String)ProxySerializer.a("z", (int)15019, (long)(2002548278132449960L ^ a)));
                            var7_4 = ProxySerializer.r;
                            var8_5 = 1;
                            var6_6 = ReflectionInterop.a("A", (long)-5511024242087427493L, (long)a);
                            var10_7 = 0;
                            var11_8 = null;
                            var12_9 = null;
                            var13_10 = 0;
                            var14_11 = null;
                            var15_12 = null;
                            var16_13 = false;
                            var17_14 = decoder.beginStructure(var7_4);
                            try {
                                try {
                                    EnumHolder135 = var17_14;
                                    if (var6_6 == null) break block23;
                                    if (EnumHolder135.decodeSequentially()) {
                                    }
                                    ** GOTO lbl46
                                }
                                catch (UnknownFieldException Proxy) {
                                    throw ReflectionInterop.a("A", (Object)Proxy, (long)-5487481764754896011L, (long)a);
                                }
                                EnumHolder135 = var17_14;
                            }
                            catch (UnknownFieldException ShaderManager) {
                                throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-5487481764754896011L, (long)a);
                            }
                        }
                        var11_8 = EnumHolder135.decodeStringElement(var7_4, 0);
                        var10_7 |= 1;
                        var12_9 = var17_14.decodeStringElement(var7_4, 1);
                        var10_7 |= WatermarkWidget;
                        var13_10 = var17_14.decodeIntElement(var7_4, WatermarkWidget);
                        var10_7 |= 4;
                        var14_11 = var17_14.decodeStringElement(var7_4, 3);
                        var10_7 |= ProxySerializer.b("p", (int)31110, (long)(6622611821326259121L ^ a));
                        var15_12 = var17_14.decodeStringElement(var7_4, 4);
                        var10_7 |= ProxySerializer.b("p", (int)5528, (long)(2070169924536876969L ^ a));
                        Internal36 = var17_14;
                        ReflectionUtil156 = var7_4;
                        if (a < 0L) break block27;
                        var16_13 = Internal36.decodeBooleanElement(ReflectionUtil156, 5);
                        var10_7 |= ProxySerializer.b("p", (int)30210, (long)(4245572943072386103L ^ a));
                        try {
                            if (var6_6 != null) break block24;
lbl46:
                            // 9 sources

                            while (var8_5 != 0) {
                                break block25;
                            }
                            break block24;
                        }
                        catch (UnknownFieldException EnumHolder136) {
                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-5487481764754896011L, (long)a);
                        }
                    }
                    var9_15 = var17_14.decodeElementIndex(var7_4);
                    do {
                        try {
                            try {
                                if (var6_6 == null) break block26;
                                EnumHolder137 = var9_15;
                                if (var6_6 != null) {
                                }
                                ** GOTO lbl68
                            }
                            catch (UnknownFieldException ReflectionUtil157) {
                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-5487481764754896011L, (long)a);
                            }
                        }
                        catch (UnknownFieldException RenderUtil08) {
                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-5487481764754896011L, (long)a);
                        }
                        {
                            ** switch (EnumHolder137)
                        }
lbl-1000:
                        // 1 sources

                        {
                            case -1: {
                                EnumHolder137 = 0;
lbl68:
                                // WatermarkWidget sources

                                var8_5 = EnumHolder137;
                                ItemUtil10 = var6_6;
                                if (a < 0L) ** GOTO lbl76
                                if (ItemUtil10 != null) ** GOTO lbl46
                            }
lbl72:
                            // WatermarkWidget sources

                            case 0: {
                                var11_8 = var17_14.decodeStringElement(var7_4, 0);
                                var10_7 |= 1;
                                ItemUtil10 = var6_6;
lbl76:
                                // WatermarkWidget sources

                                if (a <= 0L) ** GOTO lbl82
                                if (ItemUtil10 != null) ** GOTO lbl46
                            }
lbl78:
                            // WatermarkWidget sources

                            case 1: {
                                var12_9 = var17_14.decodeStringElement(var7_4, 1);
                                var10_7 |= WatermarkWidget;
                                ItemUtil10 = var6_6;
lbl82:
                                // WatermarkWidget sources

                                if (a < 0L) ** GOTO lbl88
                                if (ItemUtil10 != null) ** GOTO lbl46
                            }
lbl84:
                            // WatermarkWidget sources

                            case WatermarkWidget: {
                                var13_10 = var17_14.decodeIntElement(var7_4, WatermarkWidget);
                                var10_7 |= 4;
                                ItemUtil10 = var6_6;
lbl88:
                                // WatermarkWidget sources

                                if (a <= 0L) ** GOTO lbl94
                                if (ItemUtil10 != null) ** GOTO lbl46
                            }
lbl90:
                            // WatermarkWidget sources

                            case 3: {
                                var14_11 = var17_14.decodeStringElement(var7_4, 3);
                                var10_7 |= ProxySerializer.b("p", (int)31454, (long)(8842773361821896942L ^ a));
                                ItemUtil10 = var6_6;
lbl94:
                                // WatermarkWidget sources

                                if (a < 0L) ** GOTO lbl100
                                if (ItemUtil10 != null) ** GOTO lbl46
                            }
lbl96:
                            // WatermarkWidget sources

                            case 4: {
                                var15_12 = var17_14.decodeStringElement(var7_4, 4);
                                var10_7 |= ProxySerializer.b("p", (int)6081, (long)(7740891068462611957L ^ a));
                                ItemUtil10 = var6_6;
lbl100:
                                // WatermarkWidget sources

                                if (a <= 0L) ** GOTO lbl106
                                if (ItemUtil10 != null) ** GOTO lbl46
                            }
lbl102:
                            // WatermarkWidget sources

                            case 5: {
                                var16_13 = var17_14.decodeBooleanElement(var7_4, 5);
                                var10_7 |= ProxySerializer.b("p", (int)6148, (long)(5367762873984496178L ^ a));
                                ItemUtil10 = var6_6;
lbl106:
                                // WatermarkWidget sources

                                if (ItemUtil10 != null) ** break;
                            }
                        }
lbl107:
                        // WatermarkWidget sources

                    } while (a <= 0L);
                    throw new UnknownFieldException(var9_15);
                }
                Internal36 = var17_14;
                ReflectionUtil156 = var7_4;
            }
            Internal36.endStructure(ReflectionUtil156);
        }
        return new Proxy(var10_7, var11_8, var12_9, var13_10, var14_11, var4_3, var15_12, var16_13, null);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return r;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        long l10 = a ^ 0x5FB107FC8BD6L;
        long cfr_ignored_0 = 0x3764623B06F2CACDL ^ l10;
        KSerializer[] kSerializerArray = new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, IntSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x27AA96C02267L;
        long l11 = l10 ^ 0x7FE2CD1BB7AFL;
        this.C(encoder, l11, (Proxy)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x2BA4294EB9DDL;
        long l11 = l10 ^ 0x5D1A465A0B79L;
        return this.P(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ProxySerializer.a = KeyCombiner.a(5944046094341049070L, 1565195471876350045L, MethodHandles.lookup().lookupClass()).a(226577459938128L);
                        var20 = ProxySerializer.a ^ 61072463003555L;
                        ProxySerializer.d = new HashMap<K, V>(13);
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
                        var18_3 = new String[10];
                        var16_4 = 0;
                        var15_5 = "/\u00d2\u000bz\u00f73\u0011\u001c_v\u008ff8\u00f1C\u00b8\u0010\u00f5\u008fl\u00ba\u00c9\u00dfi[\u00d5WPL\u00c7H\u00cf\u00df\u0010\u00f3\u00d1\u0002\u001b\u008d\u00a9\u00eb\u0006\u00e1\u0087\u0092^\u009e*h\u0080\u0010\u00db\u0014\u00cb=Np\n\u008a\u00fd+\u00dap\u0015\u00b2\u00fav\u0010o\u00f1\u00ba\u00caW^\u00fa\u00b0\u0098\u00ba\u00b6\u000fh\u00da1a \u00c36\u00d6\u00fc\u00f6\u00c1\u00f6b\u00d0_{R\u00fb\u00a4t\u00b9\u00e8R:\u00cd\u00b9\u0081\u0090=\u00de\u00cc\u00b50\u00e6fI\u00e7\u0010Ti\b~^\u0011\u00c5\u00e9\u0017\u00d2\u00ec\u00fd\u00b9C#w\u0010>\u008a\u00c0\u00e7\u0099\u00c6A&\u00cc\u0094\u00a6\u00b0BFE3";
                        var17_6 = "/\u00d2\u000bz\u00f73\u0011\u001c_v\u008ff8\u00f1C\u00b8\u0010\u00f5\u008fl\u00ba\u00c9\u00dfi[\u00d5WPL\u00c7H\u00cf\u00df\u0010\u00f3\u00d1\u0002\u001b\u008d\u00a9\u00eb\u0006\u00e1\u0087\u0092^\u009e*h\u0080\u0010\u00db\u0014\u00cb=Np\n\u008a\u00fd+\u00dap\u0015\u00b2\u00fav\u0010o\u00f1\u00ba\u00caW^\u00fa\u00b0\u0098\u00ba\u00b6\u000fh\u00da1a \u00c36\u00d6\u00fc\u00f6\u00c1\u00f6b\u00d0_{R\u00fb\u00a4t\u00b9\u00e8R:\u00cd\u00b9\u0081\u0090=\u00de\u00cc\u00b50\u00e6fI\u00e7\u0010Ti\b~^\u0011\u00c5\u00e9\u0017\u00d2\u00ec\u00fd\u00b9C#w\u0010>\u008a\u00c0\u00e7\u0099\u00c6A&\u00cc\u0094\u00a6\u00b0BFE3".length();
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
                            var18_3[var16_4++] = ProxySerializer.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "*\u0011\u008b\u00cf/\u000f^\u00dc(\u00d9\u00da\u001e`$\u00b1\"\u0018\u00e5\u0018A#eV\u0094\u00bc\"I2\u00eec7\u00aa\u0091H\u00d7\u00a8\u00dc\u0090e\u001d\u001c";
                            var17_6 = "*\u0011\u008b\u00cf/\u000f^\u00dc(\u00d9\u00da\u001e`$\u00b1\"\u0018\u00e5\u0018A#eV\u0094\u00bc\"I2\u00eec7\u00aa\u0091H\u00d7\u00a8\u00dc\u0090e\u001d\u001c".length();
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
                            var18_3[var16_4++] = ProxySerializer.a(var19_9).intern();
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
                ProxySerializer.b = var18_3;
                ProxySerializer.c = new String[10];
                ProxySerializer.g = new HashMap<K, V>(13);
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
                var6_12 = new long[8];
                var3_13 = 0;
                var4_14 = "\u00b3'\u0081\u00b0g@\u0019\\\u000b\u00af\u00fe\u00fd\u00a6_t*\u00c3tU\u00b3t:\u00e9m\u0093e\u00c1N\u001c\u00e1\u0081\u00d0\u00dc\u00fcUW\u001eJ\u0091\u00bb \u00a5\u00f6\u00a1\u00fb\u00e0\u009bi";
                var5_15 = "\u00b3'\u0081\u00b0g@\u0019\\\u000b\u00af\u00fe\u00fd\u00a6_t*\u00c3tU\u00b3t:\u00e9m\u0093e\u00c1N\u001c\u00e1\u0081\u00d0\u00dc\u00fcUW\u001eJ\u0091\u00bb \u00a5\u00f6\u00a1\u00fb\u00e0\u009bi".length();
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
                    var4_14 = "\u00f8\u00c4\u00c2\u00e5pT\u00841\u001f^\u00b6\u00b71\u00be>.";
                    var5_15 = "\u00f8\u00c4\u00c2\u00e5pT\u00841\u001f^\u00b6\u00b71\u00be>.".length();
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
        ProxySerializer.e = var6_12;
        ProxySerializer.f = new Integer[8];
        ProxySerializer.q = new ProxySerializer();
        7143018928738270737L ^ var20;
        1536460621786175311L ^ var20;
        var22_20 = new PluginGeneratedSerialDescriptor("su.catlean.Proxy", ProxySerializer.q, 6);
        8579650174880497520L ^ var20;
        var22_20.addElement("id", false);
        115706792108900460L ^ var20;
        var22_20.addElement("ip", false);
        5666733533859185909L ^ var20;
        var22_20.addElement("port", false);
        5678648759883143427L ^ var20;
        var22_20.addElement("user", false);
        7530428916487562644L ^ var20;
        var22_20.addElement("password", false);
        449959349137317239L ^ var20;
        var22_20.addElement("socks4", false);
        ProxySerializer.r = var22_20;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2AA7;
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
                throw new RuntimeException("su/catlean/ProxySerializer", exception);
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
            ProxySerializer.c[n11] = ProxySerializer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ProxySerializer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ProxySerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1891;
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
                throw new RuntimeException("su/catlean/ProxySerializer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ProxySerializer.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ProxySerializer.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ProxySerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ProxySerializer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ProxySerializer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

