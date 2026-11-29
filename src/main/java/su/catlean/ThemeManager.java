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

import java.awt.Color;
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
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ThemeConfig;
import su.catlean.ReflectionInterop;

@Deprecated(message="This synthesized declaration should not be used directly", level=DeprecationLevel.HIDDEN)
public final class ThemeManager
implements GeneratedSerializer {
    @NotNull
    public static final ThemeManager e;
    @NotNull
    private static final SerialDescriptor a;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] h;
    private static final Map i;

    private ThemeManager() {
    }

    public final void B(long a10, @NotNull Encoder encoder, @NotNull ThemeConfig value) {
        long l10 = (a10 = b ^ a10) ^ 0x491833BA1A7CL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(encoder, (String)((Object)ThemeManager.a("y", (int)5849, (long)(0x366CBA08B9BE9B2CL ^ a10))));
        Intrinsics.checkNotNullParameter(value, (String)((Object)ThemeManager.a("y", (int)14884, (long)(0x7B9572DF5910B7D0L ^ a10))));
        SerialDescriptor serialDescriptor = a;
        CompositeEncoder compositeEncoder = encoder.beginStructure(serialDescriptor);
        ThemeConfig.f(n10, value, compositeEncoder, (short)n11, serialDescriptor, (char)n12);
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
    public final ThemeConfig H(@NotNull Decoder decoder, long a) {
        block32: {
            block31: {
                EnumHolder135 = (a = ThemeManager.b ^ a) ^ 41126702775857L;
                var4_3 = (int)(EnumHolder135 >>> 32);
                var5_4 = (int)(EnumHolder135 << 32 >>> 32);
                Intrinsics.checkNotNullParameter(decoder, (String)ThemeManager.a("y", (int)27760, (long)(2829928283456942156L ^ a)));
                var7_5 = ThemeManager.a;
                var8_6 = true;
                var10_7 = 0;
                var11_8 = null;
                var12_9 = null;
                var6_10 = ReflectionInterop.a("A", (long)-5176120732585958368L, (long)a);
                var13_11 = null;
                var14_12 = null;
                var15_13 = null;
                var16_14 = null;
                var17_15 = null;
                var18_16 = null;
                var19_17 = null;
                var20_18 = null;
                var21_19 = null;
                var22_20 = null;
                var23_21 = null;
                var24_22 = decoder.beginStructure(var7_5);
                var25_23 = ThemeConfig.C();
                try {
                    try {
                        Proxy = var24_22;
                        if (var6_10 != false) break block31;
                        if (!Proxy.decodeSequentially()) break block32;
                    }
                    catch (UnknownFieldException ShaderManager) {
                        throw ReflectionInterop.a("A", (Object)ShaderManager, (long)-5179426908985925076L, (long)a);
                    }
                    Proxy = var24_22;
                }
                catch (UnknownFieldException Internal36) {
                    throw ReflectionInterop.a("A", (Object)Internal36, (long)-5179426908985925076L, (long)a);
                }
            }
            var11_8 = Proxy.decodeStringElement(var7_5, 0);
            var10_7 |= 1;
            var12_9 = var24_22.decodeSerializableElement(var7_5, 1, (DeserializationStrategy)var25_23[1].getValue(), var12_9);
            var10_7 |= WatermarkWidget;
            var13_11 = var24_22.decodeSerializableElement(var7_5, WatermarkWidget, (DeserializationStrategy)var25_23[WatermarkWidget].getValue(), var13_11);
            var10_7 |= 4;
            var14_12 = var24_22.decodeSerializableElement(var7_5, 3, (DeserializationStrategy)var25_23[3].getValue(), var14_12);
            var10_7 |= ThemeManager.b("b", (int)30756, (long)(8850993995823202131L ^ a));
            var15_13 = var24_22.decodeSerializableElement(var7_5, 4, (DeserializationStrategy)var25_23[4].getValue(), var15_13);
            var10_7 |= ThemeManager.b("b", (int)12460, (long)(8540252640209958874L ^ a));
            var16_14 = var24_22.decodeSerializableElement(var7_5, 5, (DeserializationStrategy)var25_23[5].getValue(), var16_14);
            var10_7 |= ThemeManager.b("b", (int)25780, (long)(4899661058322506701L ^ a));
            var17_15 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)25252, (long)(2030786738661107188L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)25252, (long)(2030786738661107188L ^ a))].getValue(), var17_15);
            var10_7 |= ThemeManager.b("b", (int)24800, (long)(3890478191933499294L ^ a));
            var18_16 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)16705, (long)(9076009488064513569L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)16705, (long)(9076009488064513569L ^ a))].getValue(), var18_16);
            var10_7 |= ThemeManager.b("b", (int)6250, (long)(4252602019493371669L ^ a));
            var19_17 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)30756, (long)(8850993995823202131L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)30756, (long)(8850993995823202131L ^ a))].getValue(), var19_17);
            var10_7 |= ThemeManager.b("b", (int)29104, (long)(6348957465507641041L ^ a));
            var20_18 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)4814, (long)(9053404931210302892L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)4814, (long)(9053404931210302892L ^ a))].getValue(), var20_18);
            var10_7 |= ThemeManager.b("b", (int)3739, (long)(2046046597212555750L ^ a));
            var21_19 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)16580, (long)(2229515212167546806L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)16580, (long)(2229515212167546806L ^ a))].getValue(), var21_19);
            var10_7 |= ThemeManager.b("b", (int)13150, (long)(814219462455784504L ^ a));
            var22_20 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)30439, (long)(1820330755931156876L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)30439, (long)(1820330755931156876L ^ a))].getValue(), var22_20);
            var10_7 |= ThemeManager.b("b", (int)26831, (long)(3448949081089486775L ^ a));
            var23_21 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)32430, (long)(19714862998141387L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)32430, (long)(19714862998141387L ^ a))].getValue(), var23_21);
            var10_7 |= ThemeManager.b("b", (int)3931, (long)(54912648343930920L ^ a));
            try {
                ReflectionUtil156 /* !! */  = var6_10;
                if (a < 0L) ** GOTO lbl76
                if (ReflectionUtil156 /* !! */ ) {
                }
                ** GOTO lbl114
            }
            catch (UnknownFieldException EnumHolder136) {
                throw ReflectionInterop.a("A", (Object)EnumHolder136, (long)-5179426908985925076L, (long)a);
            }
        }
        block26: do lbl-1000:
        // 15 sources

        {
            block35: {
                block33: {
                    ReflectionUtil156 /* !! */  = var8_6;
lbl76:
                    // WatermarkWidget sources

                    if (!ReflectionUtil156 /* !! */ ) ** GOTO lbl114
                    var9_24 = var24_22.decodeElementIndex(var7_5);
                    try {
                        try {
                            block34: {
                                EnumHolder137 /* !! */  = var6_10;
                                if (a <= 0L) break block34;
                                if (EnumHolder137 /* !! */  != false) ** GOTO lbl115
                                EnumHolder137 /* !! */  = (CallSite)var9_24;
                            }
                            if (a <= 0L) ** GOTO lbl101
                            if (var6_10 == false) {
                                break block33;
                            }
                            ** GOTO lbl99
                        }
                        catch (UnknownFieldException ReflectionUtil157) {
                            throw ReflectionInterop.a("A", (Object)ReflectionUtil157, (long)-5179426908985925076L, (long)a);
                        }
                    }
                    catch (UnknownFieldException RenderUtil08) {
                        throw ReflectionInterop.a("A", (Object)RenderUtil08, (long)-5179426908985925076L, (long)a);
                    }
                }
                cfr_temp_0 = -2147483648;
                while (true) {
                    switch (cfr_temp_0 == -2147483648 ? EnumHolder137 /* !! */  : cfr_temp_0) {
                        case -1: {
                            ItemUtil10 = false;
lbl99:
                            // WatermarkWidget sources

                            var8_6 = ItemUtil10;
                            EnumHolder137 /* !! */  = var6_10;
lbl101:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl107
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 0: {
                            var11_8 = var24_22.decodeStringElement(var7_5, 0);
                            var10_7 |= 1;
                            EnumHolder137 /* !! */  = var6_10;
lbl107:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl120
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 1: {
                            v10 /* !! */  = var24_22.decodeSerializableElement(var7_5, 1, (DeserializationStrategy)var25_23[1].getValue(), var12_9);
                            ** GOTO lbl116
                        }
                        default: {
                            break block26;
                        }
lbl114:
                        // WatermarkWidget sources

                        var24_22.endStructure(var7_5);
lbl115:
                        // WatermarkWidget sources

                        return new ThemeConfig(var10_7, var11_8, var12_9, var4_3, var13_11, var14_12, var15_13, var16_14, var17_15, var18_16, var19_17, var5_4, var20_18, var21_19, var22_20, var23_21, null);
lbl116:
                        // WatermarkWidget sources

                        while (true) {
                            var12_9 = (Color)v10 /* !! */ ;
                            var10_7 |= WatermarkWidget;
                            EnumHolder137 /* !! */  = var6_10;
lbl120:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl127
                            cfr_temp_0 = WatermarkWidget;
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                            break;
                        }
                        case WatermarkWidget: {
                            var13_11 = var24_22.decodeSerializableElement(var7_5, WatermarkWidget, (DeserializationStrategy)var25_23[WatermarkWidget].getValue(), var13_11);
                            var10_7 |= 4;
                            EnumHolder137 /* !! */  = var6_10;
lbl127:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl133
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 3: {
                            var14_12 = var24_22.decodeSerializableElement(var7_5, 3, (DeserializationStrategy)var25_23[3].getValue(), var14_12);
                            var10_7 |= ThemeManager.b("b", (int)30756, (long)(8850993995823202131L ^ a));
                            EnumHolder137 /* !! */  = var6_10;
lbl133:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl139
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 4: {
                            var15_13 = var24_22.decodeSerializableElement(var7_5, 4, (DeserializationStrategy)var25_23[4].getValue(), var15_13);
                            var10_7 |= ThemeManager.b("b", (int)18416, (long)(238271403881037976L ^ a));
                            EnumHolder137 /* !! */  = var6_10;
lbl139:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl145
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 5: {
                            var16_14 = var24_22.decodeSerializableElement(var7_5, 5, (DeserializationStrategy)var25_23[5].getValue(), var16_14);
                            var10_7 |= ThemeManager.b("b", (int)23794, (long)(8379273504228449174L ^ a));
                            EnumHolder137 /* !! */  = var6_10;
lbl145:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl151
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 6: {
                            var17_15 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)25252, (long)(2030786738661107188L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)25252, (long)(2030786738661107188L ^ a))].getValue(), var17_15);
                            var10_7 |= ThemeManager.b("b", (int)11300, (long)(5450429490021886791L ^ a));
                            EnumHolder137 /* !! */  = var6_10;
lbl151:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl157
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 7: {
                            var18_16 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)16705, (long)(9076009488064513569L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)16705, (long)(9076009488064513569L ^ a))].getValue(), var18_16);
                            var10_7 |= ThemeManager.b("b", (int)22688, (long)(8556913082590339025L ^ a));
                            EnumHolder137 /* !! */  = var6_10;
lbl157:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl163
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 8: {
                            var19_17 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)30756, (long)(8850993995823202131L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)30756, (long)(8850993995823202131L ^ a))].getValue(), var19_17);
                            var10_7 |= ThemeManager.b("b", (int)22365, (long)(5057395905012535347L ^ a));
                            EnumHolder137 /* !! */  = var6_10;
lbl163:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl169
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 9: {
                            var20_18 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)4814, (long)(9053404931210302892L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)4814, (long)(9053404931210302892L ^ a))].getValue(), var20_18);
                            var10_7 |= ThemeManager.b("b", (int)23194, (long)(413540079077989856L ^ a));
                            EnumHolder137 /* !! */  = var6_10;
lbl169:
                            // WatermarkWidget sources

                            if (a <= 0L) ** GOTO lbl175
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 10: {
                            var21_19 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)16580, (long)(2229515212167546806L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)16580, (long)(2229515212167546806L ^ a))].getValue(), var21_19);
                            var10_7 |= ThemeManager.b("b", (int)7853, (long)(3253651613274134976L ^ a));
                            EnumHolder137 /* !! */  = var6_10;
lbl175:
                            // WatermarkWidget sources

                            if (a < 0L) ** GOTO lbl181
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 11: {
                            var22_20 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)30439, (long)(1820330755931156876L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)30439, (long)(1820330755931156876L ^ a))].getValue(), var22_20);
                            var10_7 |= ThemeManager.b("b", (int)13695, (long)(4598415255414993454L ^ a));
                            EnumHolder137 /* !! */  = var6_10;
lbl181:
                            // WatermarkWidget sources

                            if (a <= 0L) continue block26;
                            if (EnumHolder137 /* !! */  == false) ** GOTO lbl-1000
                        }
                        case 12: 
                    }
                    break;
                }
                break block35;
                if (true) ** continue;
            }
            var23_21 = var24_22.decodeSerializableElement(var7_5, (int)ThemeManager.b("b", (int)32430, (long)(19714862998141387L ^ a)), (DeserializationStrategy)var25_23[ThemeManager.b("b", (int)32430, (long)(19714862998141387L ^ a))].getValue(), var23_21);
            var10_7 |= ThemeManager.b("b", (int)15888, (long)(2961235881584359776L ^ a));
            EnumHolder137 /* !! */  = var6_10;
        } while (EnumHolder137 /* !! */  == false);
        v10 /* !! */  = new UnknownFieldException(var9_24);
        ** while (a < 0L)
lbl193:
        // 1 sources

        throw v10 /* !! */ ;
    }

    @Override
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return a;
    }

    @NotNull
    public final KSerializer[] childSerializers() {
        long l10 = b ^ 0x2C7DE67D96E6L;
        Lazy[] lazyArray = ThemeConfig.C();
        long cfr_ignored_0 = 0x4045D310F6EBD723L ^ l10;
        KSerializer[] kSerializerArray = new KSerializer[13];
        kSerializerArray[0] = StringSerializer.INSTANCE;
        kSerializerArray[1] = lazyArray[1].getValue();
        kSerializerArray[WatermarkWidget] = lazyArray[WatermarkWidget].getValue();
        kSerializerArray[3] = lazyArray[3].getValue();
        kSerializerArray[4] = lazyArray[4].getValue();
        kSerializerArray[5] = lazyArray[5].getValue();
        long cfr_ignoredFixall = 0x17D1AC3437777343L ^ l10;
        long cfr_ignored_2 = 0x1C2E8A92F74728C3L ^ l10;
        kSerializerArray[6] = lazyArray[6].getValue();
        long cfr_ignored_3 = 0x85A7C9AE13A9153L ^ l10;
        long cfr_ignored_4 = 0x7DF431DF61160B16L ^ l10;
        kSerializerArray[7] = lazyArray[7].getValue();
        long cfr_ignored_5 = 0x6B9729AD12C00F53L ^ l10;
        long cfr_ignored_6 = 0x7AD54B708D173264L ^ l10;
        kSerializerArray[8] = lazyArray[8].getValue();
        long cfr_ignored_7 = 0x2F79934D73371589L ^ l10;
        long cfr_ignored_8 = 0x7DA46084EFB0589BL ^ l10;
        kSerializerArray[9] = lazyArray[9].getValue();
        long cfr_ignored_9 = 0xC2CFFEF4930EE7DL ^ l10;
        long cfr_ignored_10 = 0x1EF0931069AC8A81L ^ l10;
        kSerializerArray[10] = lazyArray[10].getValue();
        long cfr_ignored_11 = 0x6131FA144388F97BL ^ l10;
        long cfr_ignored_12 = 0x19435A781BC1BCBBL ^ l10;
        kSerializerArray[11] = lazyArray[11].getValue();
        long cfr_ignored_13 = 0x24859FF30D33FC9DL ^ l10;
        long cfr_ignored_14 = 0x464DC5B6F3B4FCL ^ l10;
        kSerializerArray[12] = lazyArray[12].getValue();
        return kSerializerArray;
    }

    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return GeneratedSerializer.super.typeParametersSerializers();
    }

    @Override
    public void serialize(Encoder encoder, Object value) {
        long l10 = b ^ 0x11FAEA22E554L;
        long l11 = l10 ^ 0x3AF541A08D7CL;
        this.B(l11, encoder, (ThemeConfig)value);
    }

    @Override
    public Object deserialize(Decoder decoder) {
        long l10 = b ^ 0x3BFD95C039F5L;
        long l11 = l10 ^ 0x2F55C4C58013L;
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
                        ThemeManager.b = KeyCombiner.a(8737613534704536179L, 6334879051951325857L, MethodHandles.lookup().lookupClass()).a(95235293267569L);
                        var20 = ThemeManager.b ^ 90199749587858L;
                        ThemeManager.f = new HashMap<K, V>(13);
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
                        var18_3 = new String[17];
                        var16_4 = 0;
                        var15_5 = "\u001d\u0093\u00de\u00e1\u00fbV\u00b4\u0086y2\u0010\u00b2O\\\u00a2\u00d1\u00a39@\u00e6\u001b\u0001\u000b\u00f9\u0018V6Q:J\u00c1X\u00a6\u00bd\u00ac\u00cfh4\u001c\u0019>\u00fb\u00eb\u00a7o\u0084\u00a0\u00ea\u001b\u0010A\u00ac\u00f2\u009b\u00ccD\u00dc/\u00be\u0082@\u00dcT;\u0018\u00cf 3\u00a0\u000f\u008d\u00af{x\u0093#\u00ff\u00ce\u001fG\u0012/\u00f9\u0013G\u0019s\u0096\u0013\u00aaP1\u009dO\u00b5\u00efOj\u00b4\u0018\u0093L\u00a2\u009c\u00c5\u00fe\u00e1\u00d9\f\r\u00c3\u00a0=\u00f5\u00ed\u008fw\u00d5\u0010\b\u00cc\u00fa\u00aft <\u0000\u0000\u00cdw\u00016\u00f1\u0017\u0097\r\u00e4\u00baM\u00a5\u001d\u00d1XW\u0099\u00d8b\u00f5\u00ea\u0090)\u00c5\u00d3\u00e2\u0015\u00ee:\u0018\u0095Y\u0085v\u00fc\u0080\u00d4\u00ad\u00e9[u\u00e4\u00a2H7\u00a7\u00b7\u00f30\u00a9G3\u0004\u00bc(\u00c8T\u00e0\u0095S\u00e1\u00b5\u009fW\u00f89q(hyi[\u00fa\u0011\u00b8\u00a2\u00fa\u00be\u008d\u0010\u00c3\u001a\fE\u00ab\u0014T\u001f\\u\u001d\u00ae[HN\u0018!\u0081\u00e5\b\u00f5_\u00d4\u00eb\u00c1w\u00f8^\u00acYM\u00ef\u0085oY+f#I\u00e00\u00a3\u0089\u0089\u00f3r9\u00a0\u00ec\u00f9[w\u00c8\u00a6\u0089\u00f6\u00ad\u00daN\u0013\u0090!-x%\u00fb\u00fd\u009eT\u007f\u00c80\u00b8RCh\u00fbF\u00b45\u00f0C]\u000e\u00db\u00db[d\u0087\u0010\u00e6\u0003\u0096\u008553\u00f3\u00da\u008f\u00ce\u009c\u0017\u00ceC\u00e5\u00d5\u0018\u001dm\u00eb\u0014\u009a\u00db\u0088~WatermarkWidget\u000e\u00f5\u0088\u00c4\u00c7xO\u00b4\u00fe\u001c\u00ac9\u007f~\u00e1\u0010\u00a3Hc\u0019\u008d5b\u00cfi\u00a0\u0018\u00b1\u0096\u00ca\u0081\u0017\u0010\u001aZE\u00a5L&\u0087\u00fd\u00c9H\u00d7*\u00f0a\u001e\u00e10\u00d1\u0088\u00b91\u001d\u0002`\u0090\u00e3\u00c9\u000e\u00e5P#\u00b9\u008a|\u0010\u009f\u008f{\u000f]\u008eL\u00c7\u001e\u00cb\u009d\u0004\u00c8\u008f_\u000e\u00e0cX>\u00bc\u0092\u00cc%\u00be\u00a4\u00e4\u0091\u00ed\u00d4";
                        var17_6 = "\u001d\u0093\u00de\u00e1\u00fbV\u00b4\u0086y2\u0010\u00b2O\\\u00a2\u00d1\u00a39@\u00e6\u001b\u0001\u000b\u00f9\u0018V6Q:J\u00c1X\u00a6\u00bd\u00ac\u00cfh4\u001c\u0019>\u00fb\u00eb\u00a7o\u0084\u00a0\u00ea\u001b\u0010A\u00ac\u00f2\u009b\u00ccD\u00dc/\u00be\u0082@\u00dcT;\u0018\u00cf 3\u00a0\u000f\u008d\u00af{x\u0093#\u00ff\u00ce\u001fG\u0012/\u00f9\u0013G\u0019s\u0096\u0013\u00aaP1\u009dO\u00b5\u00efOj\u00b4\u0018\u0093L\u00a2\u009c\u00c5\u00fe\u00e1\u00d9\f\r\u00c3\u00a0=\u00f5\u00ed\u008fw\u00d5\u0010\b\u00cc\u00fa\u00aft <\u0000\u0000\u00cdw\u00016\u00f1\u0017\u0097\r\u00e4\u00baM\u00a5\u001d\u00d1XW\u0099\u00d8b\u00f5\u00ea\u0090)\u00c5\u00d3\u00e2\u0015\u00ee:\u0018\u0095Y\u0085v\u00fc\u0080\u00d4\u00ad\u00e9[u\u00e4\u00a2H7\u00a7\u00b7\u00f30\u00a9G3\u0004\u00bc(\u00c8T\u00e0\u0095S\u00e1\u00b5\u009fW\u00f89q(hyi[\u00fa\u0011\u00b8\u00a2\u00fa\u00be\u008d\u0010\u00c3\u001a\fE\u00ab\u0014T\u001f\\u\u001d\u00ae[HN\u0018!\u0081\u00e5\b\u00f5_\u00d4\u00eb\u00c1w\u00f8^\u00acYM\u00ef\u0085oY+f#I\u00e00\u00a3\u0089\u0089\u00f3r9\u00a0\u00ec\u00f9[w\u00c8\u00a6\u0089\u00f6\u00ad\u00daN\u0013\u0090!-x%\u00fb\u00fd\u009eT\u007f\u00c80\u00b8RCh\u00fbF\u00b45\u00f0C]\u000e\u00db\u00db[d\u0087\u0010\u00e6\u0003\u0096\u008553\u00f3\u00da\u008f\u00ce\u009c\u0017\u00ceC\u00e5\u00d5\u0018\u001dm\u00eb\u0014\u009a\u00db\u0088~WatermarkWidget\u000e\u00f5\u0088\u00c4\u00c7xO\u00b4\u00fe\u001c\u00ac9\u007f~\u00e1\u0010\u00a3Hc\u0019\u008d5b\u00cfi\u00a0\u0018\u00b1\u0096\u00ca\u0081\u0017\u0010\u001aZE\u00a5L&\u0087\u00fd\u00c9H\u00d7*\u00f0a\u001e\u00e10\u00d1\u0088\u00b91\u001d\u0002`\u0090\u00e3\u00c9\u000e\u00e5P#\u00b9\u008a|\u0010\u009f\u008f{\u000f]\u008eL\u00c7\u001e\u00cb\u009d\u0004\u00c8\u008f_\u000e\u00e0cX>\u00bc\u0092\u00cc%\u00be\u00a4\u00e4\u0091\u00ed\u00d4".length();
                        var14_7 = 24;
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
                            var18_3[var16_4++] = ThemeManager.a(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00d6\u001c\u0096\u00dc #\u0090\u00ca\u001b\u00f41\t\u009bo.+`/\u000e({8\u00ed\u00a8v/9\u00f0\u00e9T\u0085o6'\u008e\u00cfc\u00a1\u00a4\u008c\u0018\u0007\f\u0082\u00f7\u00a1\u00ccA\u008c\u0013Z-\u00baq\u0014c\u0097\u0002\u00c4\u0018\u00bc\u00b4\u001af\u0092";
                            var17_6 = "\u00d6\u001c\u0096\u00dc #\u0090\u00ca\u001b\u00f41\t\u009bo.+`/\u000e({8\u00ed\u00a8v/9\u00f0\u00e9T\u0085o6'\u008e\u00cfc\u00a1\u00a4\u008c\u0018\u0007\f\u0082\u00f7\u00a1\u00ccA\u008c\u0013Z-\u00baq\u0014c\u0097\u0002\u00c4\u0018\u00bc\u00b4\u001af\u0092".length();
                            var14_7 = 40;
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
                            var18_3[var16_4++] = ThemeManager.a(var19_9).intern();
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
                ThemeManager.c = var18_3;
                ThemeManager.d = new String[17];
                ThemeManager.i = new HashMap<K, V>(13);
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
                var6_12 = new long[34];
                var3_13 = 0;
                var4_14 = "\n>\u00f0\u0084\u0010\u0080p\u0094[\u00bb\u008e$\u00d9\u00b3\u00a2\u001f\u00b6\u00d5\u00de@\u00d5~\u00ef\u0092<f\u008e\u00c3\u00d3B\u009d\u0094:\u00c2\u0005kD\f'>\u00e3E\u00a8\u008cGc\u0002\u00c5K\"f\u00a8\u00b2\u00d6\u00abx\u00e5\u0084P\u00e6\u00c3\u00c8\u001e\u00b7\u00b0:\u008e\u00ad\u0099>#\u00f1%\u0098\u00ac\u0092\u00a6\u00b9\u00be\u00d9\u00f4$%&\u00edW\u00cdL^0\u000b&\u00c4'\u0018n\u00f7'\u00c3\u00dc\u00ad\u00f0\n~\u000b0'\u00e1nnH\u008a_U\u00bf\u00a6\u0080\u008a\u00c5-5\u00fc\u00f1\u00b1\u00bbx\u00fb\u00ac\u0086\u00ae\fU\u00c2V\u001e\u00e6\u00e2\u00d7_VG\u007f\u00ec\u00ac\u00ad\u00a9]\u00e3\u00bb\u00d9\u00ffa\u0015\u0087\u00a8\u00de\u00b3\u00ab\u0003+j&\u0007>/\u0005\u0091\u0090eQA\u00e5\u00821\u00b6\u008aJ\u009c]l\u0012p\u00aa\u00c7\u00f1\u00ea\u00bc\u00cd\u00a0V\u00efG\u001e\u00d5\u00e9S$P/\u00c9\u00ad\u00ff\b\u009c\u00f0\u00a8?\u0095\u00b5#z\u00ae\u00d3\u0080\u00ef\u00ba\u0014\u001a,}N\u001d\u00db\u00a1OT\u00c7\u001a\u0011\u009d/\u00db\u0081\u00e3U\u00d4\u00be`>Y\u0080\u0082j#\u00ecN\u00b4\u00df\u00f3\u00dd\u00bfx\u00fdF\u00a2S";
                var5_15 = "\n>\u00f0\u0084\u0010\u0080p\u0094[\u00bb\u008e$\u00d9\u00b3\u00a2\u001f\u00b6\u00d5\u00de@\u00d5~\u00ef\u0092<f\u008e\u00c3\u00d3B\u009d\u0094:\u00c2\u0005kD\f'>\u00e3E\u00a8\u008cGc\u0002\u00c5K\"f\u00a8\u00b2\u00d6\u00abx\u00e5\u0084P\u00e6\u00c3\u00c8\u001e\u00b7\u00b0:\u008e\u00ad\u0099>#\u00f1%\u0098\u00ac\u0092\u00a6\u00b9\u00be\u00d9\u00f4$%&\u00edW\u00cdL^0\u000b&\u00c4'\u0018n\u00f7'\u00c3\u00dc\u00ad\u00f0\n~\u000b0'\u00e1nnH\u008a_U\u00bf\u00a6\u0080\u008a\u00c5-5\u00fc\u00f1\u00b1\u00bbx\u00fb\u00ac\u0086\u00ae\fU\u00c2V\u001e\u00e6\u00e2\u00d7_VG\u007f\u00ec\u00ac\u00ad\u00a9]\u00e3\u00bb\u00d9\u00ffa\u0015\u0087\u00a8\u00de\u00b3\u00ab\u0003+j&\u0007>/\u0005\u0091\u0090eQA\u00e5\u00821\u00b6\u008aJ\u009c]l\u0012p\u00aa\u00c7\u00f1\u00ea\u00bc\u00cd\u00a0V\u00efG\u001e\u00d5\u00e9S$P/\u00c9\u00ad\u00ff\b\u009c\u00f0\u00a8?\u0095\u00b5#z\u00ae\u00d3\u0080\u00ef\u00ba\u0014\u001a,}N\u001d\u00db\u00a1OT\u00c7\u001a\u0011\u009d/\u00db\u0081\u00e3U\u00d4\u00be`>Y\u0080\u0082j#\u00ecN\u00b4\u00df\u00f3\u00dd\u00bfx\u00fdF\u00a2S".length();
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
                    var4_14 = "\u00af\u00e6\u00b0\u00a8m(T\u0004P\u009f\u00bb\u0095\u00b2\u00d9s\u00ed";
                    var5_15 = "\u00af\u00e6\u00b0\u00a8m(T\u0004P\u009f\u00bb\u0095\u00b2\u00d9s\u00ed".length();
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
        ThemeManager.g = var6_12;
        ThemeManager.h = new Integer[34];
        ThemeManager.e = new ThemeManager();
        4068204679435442769L ^ var20;
        2794990957866500911L ^ var20;
        var22_20 = new PluginGeneratedSerialDescriptor("su.catlean.ThemeConfig", ThemeManager.e, 13);
        6513487200938079060L ^ var20;
        var22_20.addElement("id", false);
        6486122213129210202L ^ var20;
        var22_20.addElement("primaryColor", false);
        6221320130169403254L ^ var20;
        var22_20.addElement("secondaryColor", false);
        2632112717102509720L ^ var20;
        var22_20.addElement("blurColor", false);
        4520429559275121074L ^ var20;
        var22_20.addElement("widgetBlurColor", false);
        8255351286820328256L ^ var20;
        var22_20.addElement("outlineColor", false);
        8056066347777416796L ^ var20;
        var22_20.addElement("textColor", false);
        352193971348091673L ^ var20;
        var22_20.addElement("nonactiveTextColor", false);
        5671376776804745887L ^ var20;
        var22_20.addElement("slidersColor", false);
        1623663066270427816L ^ var20;
        var22_20.addElement("nonActiveModuleColor", false);
        2683661127688692736L ^ var20;
        var22_20.addElement("moduleColor", false);
        2615955282207068469L ^ var20;
        var22_20.addElement("moduleOutlineColor", false);
        4883988770724727262L ^ var20;
        var22_20.addElement("nonActiveOutlineModuleColor", false);
        ThemeManager.a = var22_20;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x65D0;
        if (d[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ThemeManager", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = c[n11].getBytes("ISO-8859-1");
            ThemeManager.d[n11] = ThemeManager.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = ThemeManager.a(n10, l10);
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
            throw new RuntimeException("su/catlean/ThemeManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x7E96;
        if (h[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = g[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/ThemeManager", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            ThemeManager.h[n11] = n12;
        }
        return h[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = ThemeManager.b(n10, l10);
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
            throw new RuntimeException("su/catlean/ThemeManager" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ThemeManager.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ThemeManager.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

