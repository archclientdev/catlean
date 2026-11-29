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
import su.catlean.ReflectionInterop;
import su.catlean.SharedConfig;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class ConfigManager
implements GeneratedSerializer {
    @NotNull
    public static final r q;
    @NotNull
    private static final SerialDescriptor L;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private ConfigManager() {
    }

    public final void H(long a10, @NotNull Encoder encoder, @NotNull SharedConfig value) {
        long l10 = (a10 = a ^ a10) ^ 0x120C33529791L;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)ConfigManager.a("j", (int)1498, (long)(0x70D443A3CD439AD8L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)ConfigManager.a("j", (int)14336, (long)(0x638BE56821A8A703L ^ a10))));
        SerialDescriptor serialDescriptor = L;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        SharedConfig.A(value, compositeEncoder, l10, serialDescriptor);
        compositeEncoder.endStructure(serialDescriptor);
    }

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    @NotNull
    public final SharedConfig Q(long a, @NotNull Decoder decoder) {
        block26: {
            block27: {
                block24: {
                    block25: {
                        block23: {
                            var4_3 = (a = r.a ^ a) ^ 74104523870313L;
                            Intrinsics.checkNotNullParameter(decoder, (String)ConfigManager.a("j", (int)11621, (long)(3577901420882586556L ^ a)));
                            var7_4 = r.L;
                            var8_5 = true;
                            var10_6 = 0;
                            var11_7 = null;
                            var12_8 = null;
                            var13_9 = null;
                            var14_10 = null;
                            var15_11 = false;
                            var16_12 = decoder.beginStructure(var7_4);
                            var6_13 = ReflectionInterop.a("A", (long)-3522209827878694124L, (long)a);
                            try {
                                try {
                                    EnumHolder135 = var16_12;
                                    if (var6_13 != false) break block23;
                                    if (EnumHolder135.decodeSequentially()) {
                                    }
                                    ** GOTO lbl43
                                }
                                catch (UnknownFieldException Proxy) {
                                    throw ReflectionInterop.a("A", (Object)Proxy, (long)-3474996763625694457L, (long)a);
                                }
                                EnumHolder135 = var16_12;
                            }
                            catch (UnknownFieldException ShaderManager) {
                                throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-3474996763625694457L, (long)a);
                            }
                        }
                        var11_7 = EnumHolder135.decodeStringElement(var7_4, 0);
                        var10_6 |= 1;
                        var12_8 = var16_12.decodeStringElement(var7_4, 1);
                        var10_6 |= WatermarkWidget;
                        var13_9 = var16_12.decodeStringElement(var7_4, WatermarkWidget);
                        var10_6 |= 4;
                        var14_10 = var16_12.decodeStringElement(var7_4, 3);
                        var10_6 |= ConfigManager.b("g", (int)4736, (long)(8673327407703064442L ^ a));
                        Internal36 = var16_12;
                        ReflectionUtil156 = var7_4;
                        if (a < 0L) break block27;
                        var15_11 = Internal36.decodeBooleanElement(ReflectionUtil156, 4);
                        var10_6 |= ConfigManager.b("g", (int)16790, (long)(2521690907978902639L ^ a));
                        try {
                            if (var6_13 == false) break block24;
lbl43:
                            // 8 sources

                            while (var8_5) {
                                break block25;
                            }
                            break block24;
                        }
                        catch (UnknownFieldException EnumHolder136) {
                            throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-3474996763625694457L, (long)a);
                        }
                    }
                    var9_14 = var16_12.decodeElementIndex(var7_4);
                    do {
                        try {
                            try {
                                EnumHolder137 /* !! */  = var6_13;
                                if (a >= 0L) {
                                    if (EnumHolder137 /* !! */  != false) break block26;
                                    EnumHolder137 /* !! */  = (CallSite)var9_14;
                                }
                                if (a < 0L) ** GOTO lbl70
                                if (var6_13 == false) {
                                }
                                ** GOTO lbl68
                            }
                            catch (UnknownFieldException ReflectionUtil157) {
                                throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-3474996763625694457L, (long)a);
                            }
                        }
                        catch (UnknownFieldException RenderUtil08) {
                            throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-3474996763625694457L, (long)a);
                        }
                        {
                            ** switch (EnumHolder137 /* !! */ )
                        }
lbl-1000:
                        // 1 sources

                        {
                            case -1: {
                                ItemUtil10 = false;
lbl68:
                                // WatermarkWidget sources

                                var8_5 = ItemUtil10;
                                EnumHolder137 /* !! */  = var6_13;
lbl70:
                                // WatermarkWidget sources

                                if (a < 0L) ** GOTO lbl76
                                if (EnumHolder137 /* !! */  == false) ** GOTO lbl43
                            }
lbl72:
                            // WatermarkWidget sources

                            case 0: {
                                var11_7 = var16_12.decodeStringElement(var7_4, 0);
                                var10_6 |= 1;
                                EnumHolder137 /* !! */  = var6_13;
lbl76:
                                // WatermarkWidget sources

                                if (a <= 0L) ** GOTO lbl82
                                if (EnumHolder137 /* !! */  == false) ** GOTO lbl43
                            }
lbl78:
                            // WatermarkWidget sources

                            case 1: {
                                var12_8 = var16_12.decodeStringElement(var7_4, 1);
                                var10_6 |= WatermarkWidget;
                                EnumHolder137 /* !! */  = var6_13;
lbl82:
                                // WatermarkWidget sources

                                if (a < 0L) ** GOTO lbl88
                                if (EnumHolder137 /* !! */  == false) ** GOTO lbl43
                            }
lbl84:
                            // WatermarkWidget sources

                            case WatermarkWidget: {
                                var13_9 = var16_12.decodeStringElement(var7_4, WatermarkWidget);
                                var10_6 |= 4;
                                EnumHolder137 /* !! */  = var6_13;
lbl88:
                                // WatermarkWidget sources

                                if (a <= 0L) ** GOTO lbl94
                                if (EnumHolder137 /* !! */  == false) ** GOTO lbl43
                            }
lbl90:
                            // WatermarkWidget sources

                            case 3: {
                                var14_10 = var16_12.decodeStringElement(var7_4, 3);
                                var10_6 |= ConfigManager.b("g", (int)31268, (long)(1467495410210936799L ^ a));
                                EnumHolder137 /* !! */  = var6_13;
lbl94:
                                // WatermarkWidget sources

                                if (a < 0L) ** GOTO lbl100
                                if (EnumHolder137 /* !! */  == false) ** GOTO lbl43
                            }
lbl96:
                            // WatermarkWidget sources

                            case 4: {
                                var15_11 = var16_12.decodeBooleanElement(var7_4, 4);
                                var10_6 |= ConfigManager.b("g", (int)9487, (long)(1247573512735344887L ^ a));
                                EnumHolder137 /* !! */  = var6_13;
lbl100:
                                // WatermarkWidget sources

                                if (EnumHolder137 /* !! */  == false) ** break;
                            }
                        }
lbl101:
                        // WatermarkWidget sources

                    } while (a < 0L);
                    throw new UnknownFieldException(var9_14);
                }
                Internal36 = var16_12;
                ReflectionUtil156 = var7_4;
            }
            Internal36.endStructure(ReflectionUtil156);
        }
        return new SharedConfig(var10_6, var11_7, var12_8, var13_9, var14_10, var15_11, null, var4_3);
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return L;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArray = new KSerializer[]{StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x457B769D57D4L;
        long l11 = l10 ^ 0x6A370BDE40D8L;
        this.H(l11, encoder, (SharedConfig)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x7D8FD6A5572FL;
        long l11 = l10 ^ 0x486B04EB99FDL;
        return this.Q(l11, decoder);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        r.a = KeyCombiner.a(8953018189097880391L, 7638048140961303391L, MethodHandles.lookup().lookupClass()).a(14557543801347L);
                        var20 = r.a ^ 54806885555711L;
                        r.d = new HashMap<K, V>(13);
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
                        var15_5 = "N\u009e\u0099\u0087\u0004\u0083\u0004q\u00e7f\u00a8C\u00d6\u00ea\u0012\u0090\u0010\u00abf\u00e1v\u00fa\u0017|\u00fa\u00c2L\u001b\u00f3\u00d5S\u0012\u00b9\u0018\u00f1\u0090\u0086d\u00ba\u009c-`0\u00afAP\u00cd\u00e4\u00ebE\u0015\u00ec\u000b\u0095\u0091\u001ef\" _#\u0082\u00da\u009f\u0093\u00aa\u00f9T\u008a\u00c0\u0091P\u00ab\u00c7)6\u0019x\u00b3T\u00bb\u00a6\u00b3\u00f6\u0090\u0092m\u00e1\u0089\u0087f\u0010\u00d7\u0094\u008e\u00de\u0095}\u00f1r\u00d9\u00db\u00c9\u00e8\u00f4\u00c0\u00dc,(N };Z\u0086\u00f9\u007fo\u008e\u0010\u0084\u00a6n\u0001D\u0007\u00c3X;A\u00c3\u00c2$\n\u00c9-\u0096\u008d\u008f\u00a0\u009f?,\u00d0M\u00b7C\u00f0\\\u0018\b\b 3\u0015\u009dm\u00f2\u00e0nZ\u00de\f\nA&d]\u00e6\u00f9t\u0017\u001d\u00c6";
                        var17_6 = "N\u009e\u0099\u0087\u0004\u0083\u0004q\u00e7f\u00a8C\u00d6\u00ea\u0012\u0090\u0010\u00abf\u00e1v\u00fa\u0017|\u00fa\u00c2L\u001b\u00f3\u00d5S\u0012\u00b9\u0018\u00f1\u0090\u0086d\u00ba\u009c-`0\u00afAP\u00cd\u00e4\u00ebE\u0015\u00ec\u000b\u0095\u0091\u001ef\" _#\u0082\u00da\u009f\u0093\u00aa\u00f9T\u008a\u00c0\u0091P\u00ab\u00c7)6\u0019x\u00b3T\u00bb\u00a6\u00b3\u00f6\u0090\u0092m\u00e1\u0089\u0087f\u0010\u00d7\u0094\u008e\u00de\u0095}\u00f1r\u00d9\u00db\u00c9\u00e8\u00f4\u00c0\u00dc,(N };Z\u0086\u00f9\u007fo\u008e\u0010\u0084\u00a6n\u0001D\u0007\u00c3X;A\u00c3\u00c2$\n\u00c9-\u0096\u008d\u008f\u00a0\u009f?,\u00d0M\u00b7C\u00f0\\\u0018\b\b 3\u0015\u009dm\u00f2\u00e0nZ\u00de\f\nA&d]\u00e6\u00f9t\u0017\u001d\u00c6".length();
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
                            var18_3[var16_4++] = ConfigManager.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "P\u00c8\u00ccU\u00e4\u00e9\u00a0\u0097\u00da\u00ab\u00e3v\u0092pdo\u0084(\u00bd\u00f1-&\u0018\u00ab|\u00002\u00a0\u0081\u00ca/\u00db\u0018\u001e\u00c95\u0004h\u0093\u0001C\u00a7+\u0006@\u00ea\u0005\u00afG\u0089\u0000\u00e7]Y\u009e\u00b6\u00a2";
                            var17_6 = "P\u00c8\u00ccU\u00e4\u00e9\u00a0\u0097\u00da\u00ab\u00e3v\u0092pdo\u0084(\u00bd\u00f1-&\u0018\u00ab|\u00002\u00a0\u0081\u00ca/\u00db\u0018\u001e\u00c95\u0004h\u0093\u0001C\u00a7+\u0006@\u00ea\u0005\u00afG\u0089\u0000\u00e7]Y\u009e\u00b6\u00a2".length();
                            var14_7 = 32;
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
                            var18_3[var16_4++] = ConfigManager.a(var19_9).intern();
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
                r.b = var18_3;
                r.c = new String[9];
                r.g = new HashMap<K, V>(13);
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
                var4_14 = "S_\u00e4\u009e\u00fc\u0010\u00a6Z\u00af5\u008d\u0015\u0081\u00df\u00ff\u00e1";
                var5_15 = "S_\u00e4\u009e\u00fc\u0010\u00a6Z\u00af5\u008d\u0015\u0081\u00df\u00ff\u00e1".length();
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
                    var4_14 = " l\u00a4l\u00dd\u00ec\u0082\u0082t\u00dbx\u0099\u00bdE\u00b7\u00a9";
                    var5_15 = " l\u00a4l\u00dd\u00ec\u0082\u0082t\u00dbx\u0099\u00bdE\u00b7\u00a9".length();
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
        r.e = var6_12;
        r.f = new Integer[4];
        r.q = new ConfigManager();
        6366828278888910608L ^ var20;
        var22_20 = new PluginGeneratedSerialDescriptor("su.catlean.SharedConfig", r.q, 5);
        3629244689146896240L ^ var20;
        var22_20.addElement("modulesConfig", true);
        7598784395738183970L ^ var20;
        var22_20.addElement("widgetsConfig", true);
        9150216326659051782L ^ var20;
        var22_20.addElement("inventoriesConfig", true);
        4908484729223130545L ^ var20;
        var22_20.addElement("themeConfig", true);
        7930887929622559405L ^ var20;
        var22_20.addElement("rpcAsked", true);
        r.L = var22_20;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x80F;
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
                throw new RuntimeException("su/catlean/ConfigManager", exception);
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
            r.c[n11] = ConfigManager.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ConfigManager.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ConfigManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x2329;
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
                throw new RuntimeException("su/catlean/ConfigManager", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            r.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ConfigManager.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ConfigManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(r.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(r.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

