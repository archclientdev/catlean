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
import su.catlean.Bind;
import su.catlean.ReflectionInterop;
import su.catlean.ItemMacro;
import su.catlean.JsonUtil53;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class ItemMacroSerializer
implements GeneratedSerializer {
    @NotNull
    public static final ItemMacroSerializer r;
    @NotNull
    private static final SerialDescriptor z;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long[] e;
    private static final Integer[] f;
    private static final Map g;

    private ItemMacroSerializer() {
    }

    public final void I(@NotNull Encoder encoder, long a10, @NotNull ItemMacro value) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)ItemMacroSerializer.a("i", (int)30262, (long)(0x2E903AF0EF52FCC9L ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)ItemMacroSerializer.a("i", (int)21714, (long)(0x17ADB39265A0DE24L ^ a10))));
        SerialDescriptor serialDescriptor = z;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        ItemMacro.H(value, compositeEncoder, serialDescriptor);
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
    public final ItemMacro H(@NotNull Decoder decoder, long a) {
        block24: {
            block23: {
                var4_3 = (a = ItemMacroSerializer.a ^ a) ^ 15311678066680L;
                Intrinsics.checkNotNullParameter(decoder, (String)ItemMacroSerializer.a("i", (int)2533, (long)(6496465703824838716L ^ a)));
                var7_4 = ItemMacroSerializer.z;
                var6_5 = ReflectionInterop.a("A", (long)5927414959269130249L, (long)a);
                var8_6 = true;
                var10_7 = 0;
                var11_8 = null;
                var12_9 = null;
                var13_10 = false;
                var14_11 = null;
                var15_12 = false;
                var16_13 = decoder.beginStructure(var7_4);
                try {
                    try {
                        EnumHolder135 = var16_13;
                        if (var6_5 != false) break block23;
                        if (!EnumHolder135.decodeSequentially()) break block24;
                    }
                    catch (UnknownFieldException Proxy) {
                        throw ReflectionInterop.a("A", (Object)Proxy, (long)5919191598166466971L, (long)a);
                    }
                    EnumHolder135 = var16_13;
                }
                catch (UnknownFieldException ShaderManager) {
                    throw ReflectionInterop.a("A", (Object)ShaderManager, (long)5919191598166466971L, (long)a);
                }
            }
            var11_8 = EnumHolder135.decodeStringElement(var7_4, 0);
            var10_7 |= 1;
            var12_9 = var16_13.decodeSerializableElement(var7_4, 1, JsonUtil53.v, var12_9);
            var10_7 |= WatermarkWidget;
            var13_10 = var16_13.decodeBooleanElement(var7_4, WatermarkWidget);
            var10_7 |= 4;
            var14_11 = var16_13.decodeStringElement(var7_4, 3);
            var10_7 |= ItemMacroSerializer.b("v", (int)12116, (long)(9083337639383533414L ^ a));
            Internal36 = var16_13;
            ReflectionUtil156 = var7_4;
            if (a < 0L) ** GOTO lbl88
            var15_12 = Internal36.decodeBooleanElement(ReflectionUtil156, 4);
            var10_7 |= ItemMacroSerializer.b("v", (int)349, (long)(6389382661957986668L ^ a));
            try {
                if (var6_5 != false) {
                }
                ** GOTO lbl86
            }
            catch (UnknownFieldException EnumHolder136) {
                throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)5919191598166466971L, (long)a);
            }
        }
        block18: do lbl-1000:
        // 7 sources

        {
            block27: {
                block25: {
                    if (!var8_6) ** GOTO lbl86
                    var9_14 = var16_13.decodeElementIndex(var7_4);
                    try {
                        try {
                            block26: {
                                EnumHolder137 /* !! */  = var6_5;
                                if (a <= 0L) break block26;
                                if (EnumHolder137 /* !! */  != false) ** GOTO lbl89
                                EnumHolder137 /* !! */  = (CallSite)var9_14;
                            }
                            if (a <= 0L) ** GOTO lbl73
                            if (var6_5 == false) {
                                break block25;
                            }
                            ** GOTO lbl71
                        }
                        catch (UnknownFieldException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)5919191598166466971L, (long)a);
                        }
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)5919191598166466971L, (long)a);
                    }
                }
                cfr_temp_0 = -2147483648;
                while (true) {
                    switch (cfr_temp_0 == -2147483648 ? EnumHolder137 /* !! */  : cfr_temp_0) {
                        case -1: {
                            ItemUtil10 = false;
lbl71:
                            // WatermarkWidget sources

                            var8_6 = ItemUtil10;
                            EnumHolder137 /* !! */  = var6_5;
lbl73:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl79
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 0: {
                            var11_8 = var16_13.decodeStringElement(var7_4, 0);
                            var10_7 |= 1;
                            EnumHolder137 /* !! */  = var6_5;
lbl79:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl94
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 1: {
                            v10 = var16_13.decodeSerializableElement(var7_4, 1, JsonUtil53.v, var12_9);
                            ** GOTO lbl90
                        }
                        default: {
                            break block18;
                        }
lbl86:
                        // WatermarkWidget sources

                        Internal36 = var16_13;
                        ReflectionUtil156 = var7_4;
lbl88:
                        // WatermarkWidget sources

                        Internal36.endStructure(ReflectionUtil156);
lbl89:
                        // WatermarkWidget sources

                        return new ItemMacro(var10_7, var11_8, var12_9, var4_3, var13_10, var14_11, var15_12, null);
lbl90:
                        // WatermarkWidget sources

                        while (true) {
                            var12_9 = (Bind)v10;
                            var10_7 |= WatermarkWidget;
                            EnumHolder137 /* !! */  = var6_5;
lbl94:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl101
                            cfr_temp_0 = WatermarkWidget;
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                            break;
                        }
                        case WatermarkWidget: {
                            var13_10 = var16_13.decodeBooleanElement(var7_4, WatermarkWidget);
                            var10_7 |= 4;
                            EnumHolder137 /* !! */  = var6_5;
lbl101:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl107
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 3: {
                            var14_11 = var16_13.decodeStringElement(var7_4, 3);
                            var10_7 |= ItemMacroSerializer.b("v", (int)26126, (long)(4410303725831114301L ^ a));
                            EnumHolder137 /* !! */  = var6_5;
lbl107:
                            // WatermarkWidget sources

                            if (a < 0L) continue block18;
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 4: 
                    }
                    break;
                }
                break block27;
                if (true) ** continue;
            }
            var15_12 = var16_13.decodeBooleanElement(var7_4, 4);
            var10_7 |= ItemMacroSerializer.b("v", (int)18591, (long)(3289687043779387567L ^ a));
            EnumHolder137 /* !! */  = var6_5;
        } while (EnumHolder137 /* !! */  == false);
        v10 = new UnknownFieldException(var9_14);
        ** while (a < 0L)
lbl119:
        // 1 sources

        throw v10;
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return z;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        KSerializer[] kSerializerArray = new KSerializer[]{StringSerializer.INSTANCE, JsonUtil53.v, BooleanSerializer.INSTANCE, StringSerializer.INSTANCE, BooleanSerializer.INSTANCE};
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = a ^ 0x2779D586B0A8L;
        long l11 = l10 ^ 0x703EC0DB305DL;
        this.I(encoder, l11, (ItemMacro)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = a ^ 0x45CC0A04FC3DL;
        long l11 = l10 ^ 0x658706BCAFE4L;
        return this.H(decoder, l11);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ItemMacroSerializer.a = KeyCombiner.a(3797305895206964734L, 3670688088033806520L, MethodHandles.lookup().lookupClass()).a(5041011061782L);
                        var20 = ItemMacroSerializer.a ^ 126069172507607L;
                        ItemMacroSerializer.d = new HashMap<K, V>(13);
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
                        var15_5 = "I\u0010}\u00fc\u0087\u00d7[R\u008d\u0019\u00cb\u00fa\u00d5+s\u0017\u00105\u00da\u0012\u00f2\u0002\u008a\u00a6\u0092+\u00b2\u00c4m0\u00b2\u00cb\u00d9\u0010NI\u00c5\u0015\u00cd\u00ab\u00c6\u00fa\u00b7i\u001f\u000eJ<\u001d\u00c1\u0010g\u00ffafT\u00e5b\u0019c\u00baY\u0014$\u00bf\u00fb\u00cc\u0010\u00d0\u00f4\u000bIN\u00ddt\u00d9\u0088\u00b8\u00f8u\u00a2j\u00d6\u00a4\u0010Wv\u00c8+#\u00fb\u00f5\u00aa\u00e4'l\u00de\u00e0\u001dZ\u00e3 \u00b0\u00c2>F\u0094\u0005\u00f7\u00c8\u00acva \u00de\u00ea\u00c04\u00a2<\u0098A;\u00f5\u00f3\u000ez\u008d\u0087\u00d1\u0080\u008dm\u0092";
                        var17_6 = "I\u0010}\u00fc\u0087\u00d7[R\u008d\u0019\u00cb\u00fa\u00d5+s\u0017\u00105\u00da\u0012\u00f2\u0002\u008a\u00a6\u0092+\u00b2\u00c4m0\u00b2\u00cb\u00d9\u0010NI\u00c5\u0015\u00cd\u00ab\u00c6\u00fa\u00b7i\u001f\u000eJ<\u001d\u00c1\u0010g\u00ffafT\u00e5b\u0019c\u00baY\u0014$\u00bf\u00fb\u00cc\u0010\u00d0\u00f4\u000bIN\u00ddt\u00d9\u0088\u00b8\u00f8u\u00a2j\u00d6\u00a4\u0010Wv\u00c8+#\u00fb\u00f5\u00aa\u00e4'l\u00de\u00e0\u001dZ\u00e3 \u00b0\u00c2>F\u0094\u0005\u00f7\u00c8\u00acva \u00de\u00ea\u00c04\u00a2<\u0098A;\u00f5\u00f3\u000ez\u008d\u0087\u00d1\u0080\u008dm\u0092".length();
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
                            var18_3[var16_4++] = ItemMacroSerializer.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00d0\u00a6x\u00ffcF\u00dc\u0012gL2\rC8\u00b3\t\u0010\u00a6u\t\u0012|\u00d3\u00c7\u00ac'DKN\u0089\u008ax\u00ba";
                            var17_6 = "\u00d0\u00a6x\u00ffcF\u00dc\u0012gL2\rC8\u00b3\t\u0010\u00a6u\t\u0012|\u00d3\u00c7\u00ac'DKN\u0089\u008ax\u00ba".length();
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
                            var18_3[var16_4++] = ItemMacroSerializer.a(var19_9).intern();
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
                ItemMacroSerializer.b = var18_3;
                ItemMacroSerializer.c = new String[9];
                ItemMacroSerializer.g = new HashMap<K, V>(13);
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
                var4_14 = "LXN\u00ed\u00acU\u00ca\u0012HKQ\u00b8\u00bb36\u008f";
                var5_15 = "LXN\u00ed\u00acU\u00ca\u0012HKQ\u00b8\u00bb36\u008f".length();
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
                    var4_14 = "\u00cb\u000fl\u00dc@\u00ee\u00fe\u008aP;\u0016\u00e6\u0092)\u00fbb";
                    var5_15 = "\u00cb\u000fl\u00dc@\u00ee\u00fe\u008aP;\u0016\u00e6\u0092)\u00fbb".length();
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
        ItemMacroSerializer.e = var6_12;
        ItemMacroSerializer.f = new Integer[4];
        ItemMacroSerializer.r = new ItemMacroSerializer();
        7538141316653752875L ^ var20;
        var22_20 = new PluginGeneratedSerialDescriptor("su.catlean.ItemMacro", ItemMacroSerializer.r, 5);
        8464654025281952723L ^ var20;
        var22_20.addElement("id", false);
        510705523910837026L ^ var20;
        var22_20.addElement("bind", false);
        8354317892423680751L ^ var20;
        var22_20.addElement("enabled", false);
        6691145030696367359L ^ var20;
        var22_20.addElement("item", false);
        7772237807460734810L ^ var20;
        var22_20.addElement("legit", false);
        ItemMacroSerializer.z = var22_20;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0xA02;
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
                throw new RuntimeException("su/catlean/ItemMacroSerializer", exception);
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
            ItemMacroSerializer.c[n11] = ItemMacroSerializer.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ItemMacroSerializer.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemMacroSerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7BEA;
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
                throw new RuntimeException("su/catlean/ItemMacroSerializer", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ItemMacroSerializer.f[n11] = n12;
        }
        return f[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ItemMacroSerializer.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ItemMacroSerializer" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemMacroSerializer.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemMacroSerializer.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

