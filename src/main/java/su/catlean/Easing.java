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
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import su.catlean.KeyCombiner;
import su.catlean.ModuleBase;
import su.catlean.ReflectionInterop;

public final class Easing
extends Enum {
    @NotNull
    private final Function1 f;
    public static final Easing LINEAR;
    public static final Easing IN_QUAD;
    public static final Easing OUT_QUAD;
    public static final Easing IN_OUT_QUAD;
    public static final Easing IN_CUBIC;
    public static final Easing OUT_CUBIC;
    public static final Easing IN_QUART;
    public static final Easing OUT_QUART;
    public static final Easing IN_OUT_QUART;
    public static final Easing IN_QUINT;
    public static final Easing OUT_QUINT;
    public static final Easing IN_OUT_QUINT;
    public static final Easing IN_SINE;
    public static final Easing OUT_SINE;
    public static final Easing IN_OUT_SINE;
    public static final Easing IN_EXPO;
    public static final Easing OUT_EXPO;
    public static final Easing IN_OUT_EXPO;
    public static final Easing IN_CIRC;
    public static final Easing OUT_CIRC;
    public static final Easing IN_OUT_CIRC;
    public static final Easing SIGMOID;
    public static final Easing SIGMOID_2;
    public static final Easing SIGMOID_3;
    public static final Easing SIGMOID_4;
    public static final Easing SIGMOID_5;
    public static final Easing SIGMOID_6;
    public static final Easing SIGMOID_7;
    public static final Easing OUT_ELASTIC;
    public static final Easing IN_BACK;
    public static final Easing OUT_BACK;
    public static final Easing DECELERATE;
    public static final Easing IN_OUT_CUBIC;
    private static final /* synthetic */ Easing[] O;
    private static final /* synthetic */ EnumEntries G;
    private static ModuleBase[] e;
    private static final long a;
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Easing() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.f = var3_2;
    }

    @NotNull
    public final Function1 B() {
        return this.f;
    }

    public static Easing[] values() {
        return (Easing[])O.clone();
    }

    public static Easing valueOf(String value) {
        return Enum.valueOf(Easing.class, value);
    }

    @NotNull
    public static EnumEntries U() {
        return G;
    }

    private static final double q(double d10) {
        return d10;
    }

    private static final double M(double d10) {
        return Math.pow(d10, WatermarkWidget);
    }

    private static final double a(double d10) {
        return d10 * ((double)WatermarkWidget - d10);
    }

    private static final double X(double d10) {
        double d11;
        block6: {
            double d12;
            block4: {
                block5: {
                    long l10 = a ^ 0x18C128FFF3DFL;
                    CallSite callSite = ReflectionInterop.a("A", (long)-3524587644184560119L, (long)l10);
                    try {
                        try {
                            double d13 = d10 - 0.5;
                            d12 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                            if (callSite != null) break block4;
                            if (d12 >= 0) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        d11 = (double)WatermarkWidget * Math.pow(d10, WatermarkWidget);
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                d12 = -1;
            }
            d11 = (double)d12 + ((double)4 - (double)WatermarkWidget * d10) * d10;
        }
        return d11;
    }

    private static final double K(double d10) {
        return Math.pow(d10, 3);
    }

    private static final double Y(double d10) {
        return Math.pow(d10 - 1.0, 3) + 1.0;
    }

    private static final double H(double d10) {
        return Math.pow(d10, 4);
    }

    private static final double d(double d10) {
        return 1.0 - Math.pow(d10 - 1.0, 4);
    }

    private static final double P(double d10) {
        double d11;
        block6: {
            double d12;
            double d13;
            block4: {
                block5: {
                    long l10 = a ^ 0x74F7BE49A19FL;
                    CallSite callSite = ReflectionInterop.a("A", (long)-7109413595110986679L, (long)l10);
                    try {
                        try {
                            d13 = d10;
                            d12 = 0.5;
                            if (callSite != null) break block4;
                            if (!(d13 < d12)) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        d11 = (double)8.0f * d10 * d10 * d10 * d10;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                d13 = 1.0f;
                d12 = Math.pow((double)-WatermarkWidget.0f * d10 + (double)WatermarkWidget.0f, 4) / (double)WatermarkWidget.0f;
            }
            d11 = d13 - d12;
        }
        return d11;
    }

    private static final double m(double d10) {
        return Math.pow(d10, 5);
    }

    private static final double f(double d10) {
        return 1.0 + Math.pow(d10 - 1.0, 5);
    }

    private static final double t(double d10) {
        double d11;
        block6: {
            double d12;
            double d13;
            block4: {
                block5: {
                    long l10 = a ^ 0x5C0DEB609678L;
                    CallSite callSite = ReflectionInterop.a("A", (long)-6147023186421965906L, (long)l10);
                    try {
                        try {
                            d13 = d10;
                            d12 = 0.5;
                            if (callSite != null) break block4;
                            if (!(d13 < d12)) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        d11 = (double)16.0f * d10 * d10 * d10 * d10 * d10;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                d13 = 1.0f;
                d12 = Math.pow((double)-WatermarkWidget.0f * d10 + (double)WatermarkWidget.0f, 5) / (double)WatermarkWidget.0f;
            }
            d11 = d13 - d12;
        }
        return d11;
    }

    private static final double g(double d10) {
        return 1.0 - Math.cos(d10 * Math.PI / (double)WatermarkWidget);
    }

    private static final double F(double d10) {
        return Math.sin(d10 * Math.PI / (double)WatermarkWidget);
    }

    private static final double R(double d10) {
        return 1.0 - Math.cos(Math.PI * d10 / (double)WatermarkWidget);
    }

    private static final double B(double d10) {
        double d11;
        block7: {
            long l10;
            block6: {
                double d12;
                block4: {
                    block5: {
                        l10 = a ^ 0xD64493C817AL;
                        CallSite callSite = ReflectionInterop.a("A", (long)-4777418071891080020L, (long)l10);
                        try {
                            double d13 = d10 - 0.0;
                            d12 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                            if (callSite != null) break block4;
                            if (d12 != false) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        d12 = 1.0;
                        break block4;
                    }
                    d12 = 0.0;
                }
                try {
                    if (d12 == false) break block6;
                    d11 = 0.0;
                    break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            long cfr_ignoredFixall = 0x1206B353DBEE6FFCL ^ l10;
            long cfr_ignored_2 = 0x1206B353DBEE6FFCL ^ l10;
            d11 = Math.pow(WatermarkWidget.0, (double)10 * d10 - (double)10);
        }
        return d11;
    }

    private static final double Z(double d10) {
        double d11;
        block7: {
            long l10;
            block6: {
                double d12;
                block4: {
                    block5: {
                        l10 = a ^ 0x142153E3306FL;
                        CallSite callSite = ReflectionInterop.a("A", (long)911463074470903225L, (long)l10);
                        try {
                            double d13 = d10 - 1.0;
                            d12 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                            if (callSite != null) break block4;
                            if (d12 != false) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        d12 = 1.0;
                        break block4;
                    }
                    d12 = 0.0;
                }
                try {
                    if (d12 == false) break block6;
                    d11 = 1.0;
                    break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            long cfr_ignoredFixall = 0x53A38D7768831AA6L ^ l10;
            d11 = 1.0 - Math.pow(WatermarkWidget.0, (double)-10 * d10);
        }
        return d11;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private static final double e(double var0) {
        block18: {
            block19: {
                block20: {
                    block17: {
                        block15: {
                            block16: {
                                block13: {
                                    block14: {
                                        var2Fixall = Easing.a ^ 37959448568937L;
                                        var4_2 = ReflectionInterop.a("A", (long)-7448922511893812801L, (long)var2Fixall);
                                        try {
                                            cfr_temp_0 = var0 - 0.0;
                                            EnumHolder135 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                            if (var4_2 != null) break block13;
                                            if (EnumHolder135 != false) break block14;
                                        }
                                        catch (NumberFormatException Proxy) {
                                            throw new NumberFormatException();
                                        }
                                        EnumHolder135 = (double)true;
                                        break block13;
                                    }
                                    EnumHolder135 = (double)false;
                                }
                                try {
                                    try {
                                        if (EnumHolder135 == false) {
                                            cfr_tempFixall = var0 - 1.0;
                                            ShaderManager = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                            if (var4_2 != null) break block15;
                                        }
                                        ** GOTO lbl43
                                    }
                                    catch (NumberFormatException Internal36) {
                                        throw new NumberFormatException();
                                    }
                                    if (ShaderManager != false) break block16;
                                }
                                catch (NumberFormatException ReflectionUtil156) {
                                    throw new NumberFormatException();
                                }
                                ShaderManager = (double)true;
                                break block15;
                            }
                            ShaderManager = (double)false;
                        }
                        try {
                            if (ShaderManager == false) break block17;
lbl43:
                            // WatermarkWidget sources

                            EnumHolder136 = var0;
                            break block18;
                        }
                        catch (NumberFormatException EnumHolder137) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        try {
                            cfr_temp_2 = var0 - 0.5;
                            ReflectionUtil157 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                            if (var4_2 != null) break block19;
                            if (ReflectionUtil157 >= 0) break block20;
                        }
                        catch (NumberFormatException RenderUtil08) {
                            throw new NumberFormatException();
                        }
                        8787058249167471356L ^ var2Fixall;
                        1298897828942203631L ^ var2Fixall;
                        EnumHolder136 = Math.pow(WatermarkWidget.0, (double)20 * var0 - (double)10) / (double)WatermarkWidget;
                        break block18;
                    }
                    catch (NumberFormatException ItemUtil10) {
                        throw new NumberFormatException();
                    }
                }
                ReflectionUtil157 = WatermarkWidget;
            }
            6006058326104553501L ^ var2Fixall;
            1298897828942203631L ^ var2Fixall;
            EnumHolder136 = ((double)ReflectionUtil157 - Math.pow(WatermarkWidget.0, (double)-20 * var0 + (double)10)) / (double)WatermarkWidget;
        }
        return EnumHolder136;
    }

    private static final double w(double d10) {
        return 1.0 - Math.sqrt(1.0 - Math.pow(d10, WatermarkWidget));
    }

    private static final double U(double d10) {
        return Math.sqrt(1.0 - Math.pow(d10 - 1.0, WatermarkWidget));
    }

    private static final double J(double d10) {
        double d11;
        block4: {
            double d12;
            double d13;
            block2: {
                block3: {
                    long l10 = a ^ 0xE7028660F3L;
                    CallSite callSite = ReflectionInterop.a("A", (long)6645692439029640485L, (long)l10);
                    try {
                        d13 = d10;
                        d12 = 0.5;
                        if (callSite != null) break block2;
                        if (!(d13 < d12)) break block3;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    double d14 = (double)WatermarkWidget.0f * d10;
                    d11 = ((double)1.0f - Math.sqrt((double)1.0f - d14 * d14)) / (double)WatermarkWidget.0f;
                    break block4;
                }
                d13 = (double)-WatermarkWidget.0f * d10;
                d12 = WatermarkWidget.0f;
            }
            double d15 = d13 + d12;
            d11 = (Math.sqrt((double)1.0f - d15 * d15) + (double)1.0f) / (double)WatermarkWidget.0f;
        }
        return d11;
    }

    private static final double r(double d10) {
        double d11 = 10.0;
        return 1.0 / (1.0 + Math.exp(-d11 * (d10 - 0.5)));
    }

    private static final double v(double d10) {
        double d11 = 8.0;
        return 1.0 / (1.0 + Math.exp(-d11 * (d10 - 0.5)));
    }

    private static final double o(double d10) {
        double d11 = 12.0;
        return 1.0 / (1.0 + Math.exp(-d11 * (d10 - 0.5)));
    }

    private static final double k(double d10) {
        double d11 = 6.0;
        return 1.0 / (1.0 + Math.exp(-d11 * (d10 - 0.5)));
    }

    private static final double Q(double d10) {
        double d11 = 14.0;
        return 1.0 / (1.0 + Math.exp(-d11 * (d10 - 0.5)));
    }

    private static final double b(double d10) {
        double d11 = 4.0;
        return 1.0 / (1.0 + Math.exp(-d11 * (d10 - 0.5)));
    }

    private static final double E(double d10) {
        double d11 = 16.0;
        return 1.0 / (1.0 + Math.exp(-d11 * (d10 - 0.5)));
    }

    private static final double p(double d10) {
        double d11;
        block11: {
            long l10;
            block14: {
                double d12;
                block12: {
                    block13: {
                        CallSite callSite;
                        double d13;
                        block10: {
                            double d14;
                            block8: {
                                block9: {
                                    l10 = a ^ 0x1978F636DAA5L;
                                    d13 = d10;
                                    callSite = ReflectionInterop.a("A", (long)-1843054648367458445L, (long)l10);
                                    try {
                                        double d15 = d13 - 0.0;
                                        d14 = d15 == 0.0 ? 0 : (d15 < 0.0 ? -1 : 1);
                                        if (callSite != null) break block8;
                                        if (d14 != false) break block9;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw new NumberFormatException();
                                    }
                                    d14 = 1.0;
                                    break block8;
                                }
                                d14 = 0.0;
                            }
                            try {
                                if (d14 == false) break block10;
                                d11 = 0.0;
                                break block11;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            double d16 = d13 - 1.0;
                            d12 = d16 == 0.0 ? 0 : (d16 < 0.0 ? -1 : 1);
                            if (callSite != null) break block12;
                            if (d12 != false) break block13;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        d12 = 1.0;
                        break block12;
                    }
                    d12 = 0.0;
                }
                try {
                    if (d12 == false) break block14;
                    d11 = 1.0;
                    break block11;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            long cfr_ignored_2 = 0x5F18FFDAF263A02DL ^ l10;
            long cfr_ignored_3 = 0x8A9015E7420ADFDL ^ l10;
            d11 = Math.pow(WatermarkWidget.0, (double)-10 * d10) * Math.sin((d10 * (double)10 - 0.75) * WatermarkWidget.0943951023931953) * 0.5 + 1.0;
        }
        return d11;
    }

    private static final double n(double d10) {
        return WatermarkWidget.70158 * Math.pow(d10, 3) - 1.70158 * Math.pow(d10, WatermarkWidget);
    }

    private static final double x(double d10) {
        return 1.0 + WatermarkWidget.70158 * Math.pow(d10 - 1.0, 3) + 1.70158 * Math.pow(d10 - 1.0, WatermarkWidget);
    }

    private static final double I(double d10) {
        return 1.0 - Math.pow(d10 - 1.0, WatermarkWidget);
    }

    private static final double u(double d10) {
        double d11;
        block6: {
            double d12;
            double d13;
            block4: {
                block5: {
                    long l10 = a ^ 0x58FA6AA21DB4L;
                    CallSite callSite = ReflectionInterop.a("A", (long)2413197183289921634L, (long)l10);
                    try {
                        try {
                            d13 = d10;
                            d12 = 0.5;
                            if (callSite != null) break block4;
                            if (!(d13 < d12)) break block5;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        d11 = (double)4.0f * d10 * d10 * d10;
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                d13 = 1.0f;
                d12 = Math.pow((double)-WatermarkWidget.0f * d10 + (double)WatermarkWidget.0f, 3) / (double)WatermarkWidget.0f;
            }
            d11 = d13 - d12;
        }
        return d11;
    }

    private static final /* synthetic */ Easing[] O(int n10, int n11) {
        long l10 = ((long)n10 << 32 | (long)n11 << 32 >>> 32) ^ a;
        long cfr_ignored_0 = 0x55F8380C81B76D6BL ^ l10;
        Easing[] saArray = new Easing[33];
        saArray[0] = LINEAR;
        saArray[1] = IN_QUAD;
        saArray[WatermarkWidget] = OUT_QUAD;
        saArray[3] = IN_OUT_QUAD;
        saArray[4] = IN_CUBIC;
        saArray[5] = OUT_CUBIC;
        long cfr_ignoredFixall = 0x3E0972E2AFF334A9L ^ l10;
        saArray[6] = IN_QUART;
        long cfr_ignored_2 = 0x6A2B6F06DC29BC6BL ^ l10;
        saArray[7] = OUT_QUART;
        long cfr_ignored_3 = 0x774BB0A958F64D31L ^ l10;
        saArray[8] = IN_OUT_QUART;
        long cfr_ignored_4 = 0x19060CCA6CBAB5D6L ^ l10;
        saArray[9] = IN_QUINT;
        long cfr_ignored_5 = 0x1206BEFFB62E9D15L ^ l10;
        saArray[10] = OUT_QUINT;
        long cfr_ignored_6 = 0x2DEAEEE5634E327CL ^ l10;
        saArray[11] = IN_OUT_QUINT;
        long cfr_ignored_7 = 0x59A31F5FFDD84961L ^ l10;
        saArray[12] = IN_SINE;
        long cfr_ignored_8 = 0x2982BC50904AD72L ^ l10;
        saArray[13] = OUT_SINE;
        long cfr_ignored_9 = 0x4D870E3FA2DAAB5DL ^ l10;
        saArray[14] = IN_OUT_SINE;
        long cfr_ignored_10 = 0x5BE01ED47268624CL ^ l10;
        saArray[15] = IN_EXPO;
        long cfr_ignored_11 = 0x23BBA92FB5FE2F34L ^ l10;
        saArray[16] = OUT_EXPO;
        long cfr_ignored_12 = 0x2E8ED3D99E91DE61L ^ l10;
        saArray[17] = IN_OUT_EXPO;
        long cfr_ignored_13 = 0x22C836C69516ABB4L ^ l10;
        saArray[18] = IN_CIRC;
        long cfr_ignored_14 = 0x1D897504144FB310L ^ l10;
        saArray[19] = OUT_CIRC;
        long cfr_ignored_15 = 0x6A2EE4B20116E12CL ^ l10;
        saArray[20] = IN_OUT_CIRC;
        long cfr_ignored_16 = 0x540182E8AF14111DL ^ l10;
        saArray[21] = SIGMOID;
        long cfr_ignored_17 = 0x323CE8DECBE77FACL ^ l10;
        saArray[22] = SIGMOID_2;
        long cfr_ignored_18 = 0x7792FD4F43E2F42DL ^ l10;
        saArray[23] = SIGMOID_3;
        long cfr_ignored_19 = 0x340E5D06B03751D1L ^ l10;
        saArray[24] = SIGMOID_4;
        long cfr_ignored_20 = 0x33FC1FF0563A5DC5L ^ l10;
        saArray[25] = SIGMOID_5;
        long cfr_ignored_21 = 0x4A773642363582E7L ^ l10;
        saArray[26] = SIGMOID_6;
        long cfr_ignored_22 = 0x2C26565573C629DDL ^ l10;
        saArray[27] = SIGMOID_7;
        long cfr_ignored_23 = 0x397350CEC5233F93L ^ l10;
        saArray[28] = OUT_ELASTIC;
        long cfr_ignored_24 = 0xCD3FB55B1273489L ^ l10;
        saArray[29] = IN_BACK;
        long cfr_ignored_25 = 0x6FFC738443889CA5L ^ l10;
        saArray[30] = OUT_BACK;
        long cfr_ignored_26 = 0xB9664756F10C85BL ^ l10;
        saArray[31] = DECELERATE;
        long cfr_ignored_27 = 0x4C5A28A97CAE2382L ^ l10;
        saArray[32] = IN_OUT_CUBIC;
        return saArray;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block22: {
            block21: {
                block20: {
                    block19: {
                        Easing.a = KeyCombiner.a(8594879396224833916L, 1608315985702354304L, MethodHandles.lookup().lookupClass()).a(28965624484798L);
                        var20 = Easing.a ^ 130786833110245L;
                        EnumHolder135 = var20 ^ 34094381980203L;
                        var22Fixall = (int)(EnumHolder135 >>> 32);
                        var23_2 = (int)(EnumHolder135 << 32 >>> 32);
                        if (ReflectionInterop.a("A", (long)-6328604193424631501L, (long)var20) != null) {
                            ReflectionInterop.a("A", (Object)new ModuleBase[3], (long)-6250386381714072360L, (long)var20);
                        }
                        var12_3 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        Proxy = SecretKeyFactory.getInstance("DES");
                        ShaderManager = new byte[8];
                        Internal36 = ShaderManager;
                        ShaderManager[0] = (byte)(var20 >>> 56);
                        for (var13_4 = 1; var13_4 < 8; ++var13_4) {
                            Internal36 = Internal36;
                            Internal36[var13_4] = (byte)(var20 << var13_4 * 8 >>> 56);
                        }
                        var12_3.init(WatermarkWidget, (Key)Proxy.generateSecret(new DESKeySpec(Internal36)), new IvParameterSpec(new byte[8]));
                        var11_5 = new String[33];
                        var17_6 = 0;
                        var16_7 = "\u008a\u00d0\u00e9<C\u00fb\u00a6\u00cc\u0010Xc\u0094@\u0019Ng\u00e5\u00aan\u0086\u00d3+\u00da\u008c\u00b7\u0010\u009d\u00c1~\u00e6\u00aa \u00a4\u001c#\u00d5\u0093\u00feM>Search\u00106=\u008c\u001a\u00c3\u0091Q\u008c}\u0084$w8\u0017\u00f8\u000f\u0010\u0097\u009fg\u00ca\u00a0\r\u008cS}|\u00afx\u00a1LM\u00f5\u0010} \u00cb\u00b8\u00d1C\u001ds\u00e1\u00d93\u0089\u00d8\u00c1I\u0006\u0010cH\u0017\u00bf\u0003\u00c0\u00b9E\u00db\u000fg*\u00c7$\u0091\u00ed\b\u001b\u00f9\u00bb'\u00d7%j\u001f\u0010\u00e0`(\u00fd\u0092H2!\u00b0\u00f76\u0091]'\u0094k\u0010\u008d\u00fd\u00b0\u00b5\u009e\u00bd\u00aa\u00cd\u00e9\u00d2H\u000e4\u00910\u0002\u0010(\u00a0\u00ac\u00b4\u0090\u00c5\u00ceTURI\u00fd\f\u0003\u00c3\u0097\u0010(\u009fa\u0084\u00b8v\u00f2\u00f8a+3\u00e3T\u008a\u001a \u0010\u00c6\u00aa\u00df\u008a\u00bbT\u00eb\u00ae\u00dc\u00ec\u000e!\u00ef^#Z\u0010(\u009fa\u0084\u00b8v\u00f2\u00f8:L\u00ba\u0003B\u00b4P\u00cf\u0010\u00f4\u00ccQY\u0086#\u00e2\u009f\u0015\u0099\u00ceE\u00b5\u00f7\u00fe\u00c5\b\u00af\u008c\u00a6\u00d4Pj5^\u0010\u00c7xY\u0099|^\u00ed\u00d8\u009b\u00dbD\u00b2\u00df\u00c6\u00ea\u001d\u0010(\u009fa\u0084\u00b8v\u00f2\u00f8`\u009b7\u00bb*\u00ce\u0082\u00b1\bB_P\u009b\u0005\u00f4\u00b3\u0013\b'Txr\u00e8\u0006\u00fb$\u0010\u0080\u00d3X\u00adqY\u00b5\u00b4\u00aa<\u00af\u00d0\u001d\u001et\u00ad\u0010(\u009fa\u0084\u00b8v\u00f2\u00f8\u0014\u009d\u00fee*\u00fff \u00106=\u008c\u001a\u00c3\u0091Q\u008c_\u00a5\u00d8$\u000e\u00c3e\u00c2\u0010\u00f9\u00bf\u00066\u00cb\u00b7e7p\u00ee\u001c\u001b\u001dy\u00f5\u00e9\b\u00bc\u00fcG^\u0011\u00e3\u00ff\u0004\u0010\u0080\u00d3X\u00adqY\u00b5\u00b4t\u0019b\u009e\u001c\u00df\u00f3\u00e9\u0010(\u009fa\u0084\u00b8v\u00f2\u00f8,I\u0098^ /\u0007\u00d1\u0010\u008b\u0005\u0091\u0019M\u00ab\u009f_(\u00b0\u00d8\u00eeo\u0016BO\u0010\u00aa\u00aeS\u00d6\u00d2/\u00e1\u00c7g\u00eej{\u001e\u0084W$\u00106=\u008c\u001a\u00c3\u0091Q\u008c\u00d5\u00d1\u0086\u00a7\u00ff\u00e4\u0093*\b\u00a3d.\u007fc\u0003LE";
                        var18_8 = "\u008a\u00d0\u00e9<C\u00fb\u00a6\u00cc\u0010Xc\u0094@\u0019Ng\u00e5\u00aan\u0086\u00d3+\u00da\u008c\u00b7\u0010\u009d\u00c1~\u00e6\u00aa \u00a4\u001c#\u00d5\u0093\u00feM>Search\u00106=\u008c\u001a\u00c3\u0091Q\u008c}\u0084$w8\u0017\u00f8\u000f\u0010\u0097\u009fg\u00ca\u00a0\r\u008cS}|\u00afx\u00a1LM\u00f5\u0010} \u00cb\u00b8\u00d1C\u001ds\u00e1\u00d93\u0089\u00d8\u00c1I\u0006\u0010cH\u0017\u00bf\u0003\u00c0\u00b9E\u00db\u000fg*\u00c7$\u0091\u00ed\b\u001b\u00f9\u00bb'\u00d7%j\u001f\u0010\u00e0`(\u00fd\u0092H2!\u00b0\u00f76\u0091]'\u0094k\u0010\u008d\u00fd\u00b0\u00b5\u009e\u00bd\u00aa\u00cd\u00e9\u00d2H\u000e4\u00910\u0002\u0010(\u00a0\u00ac\u00b4\u0090\u00c5\u00ceTURI\u00fd\f\u0003\u00c3\u0097\u0010(\u009fa\u0084\u00b8v\u00f2\u00f8a+3\u00e3T\u008a\u001a \u0010\u00c6\u00aa\u00df\u008a\u00bbT\u00eb\u00ae\u00dc\u00ec\u000e!\u00ef^#Z\u0010(\u009fa\u0084\u00b8v\u00f2\u00f8:L\u00ba\u0003B\u00b4P\u00cf\u0010\u00f4\u00ccQY\u0086#\u00e2\u009f\u0015\u0099\u00ceE\u00b5\u00f7\u00fe\u00c5\b\u00af\u008c\u00a6\u00d4Pj5^\u0010\u00c7xY\u0099|^\u00ed\u00d8\u009b\u00dbD\u00b2\u00df\u00c6\u00ea\u001d\u0010(\u009fa\u0084\u00b8v\u00f2\u00f8`\u009b7\u00bb*\u00ce\u0082\u00b1\bB_P\u009b\u0005\u00f4\u00b3\u0013\b'Txr\u00e8\u0006\u00fb$\u0010\u0080\u00d3X\u00adqY\u00b5\u00b4\u00aa<\u00af\u00d0\u001d\u001et\u00ad\u0010(\u009fa\u0084\u00b8v\u00f2\u00f8\u0014\u009d\u00fee*\u00fff \u00106=\u008c\u001a\u00c3\u0091Q\u008c_\u00a5\u00d8$\u000e\u00c3e\u00c2\u0010\u00f9\u00bf\u00066\u00cb\u00b7e7p\u00ee\u001c\u001b\u001dy\u00f5\u00e9\b\u00bc\u00fcG^\u0011\u00e3\u00ff\u0004\u0010\u0080\u00d3X\u00adqY\u00b5\u00b4t\u0019b\u009e\u001c\u00df\u00f3\u00e9\u0010(\u009fa\u0084\u00b8v\u00f2\u00f8,I\u0098^ /\u0007\u00d1\u0010\u008b\u0005\u0091\u0019M\u00ab\u009f_(\u00b0\u00d8\u00eeo\u0016BO\u0010\u00aa\u00aeS\u00d6\u00d2/\u00e1\u00c7g\u00eej{\u001e\u0084W$\u00106=\u008c\u001a\u00c3\u0091Q\u008c\u00d5\u00d1\u0086\u00a7\u00ff\u00e4\u0093*\b\u00a3d.\u007fc\u0003LE".length();
                        var15_9 = 8;
                        var14_10 = -1;
lbl26:
                        // WatermarkWidget sources

                        while (true) {
                            ReflectionUtil156 = ++var14_10;
                            EnumHolder136 = var16_7.substring(ReflectionUtil156, ReflectionUtil156 + var15_9);
                            EnumHolder137 = -1;
                            break block19;
                            break;
                        }
lbl31:
                        // 1 sources

                        while (true) {
                            var11_5[var17_6++] = Easing.a(var19_11).intern();
                            if ((var14_10 += var15_9) < var18_8) {
                                var15_9 = var16_7.charAt(var14_10);
                                ** continue;
                            }
                            var16_7 = "\u00a4\u00d8\u0089\u00d2p\u00e4\u00a7\u0082\u0001q\u0002\u00b55i\u009d\u0080\u0010(\u009fa\u0084\u00b8v\u00f2\u00f8\u0017Q\b2\u00a2\u0014\u00b2\u00f8";
                            var18_8 = "\u00a4\u00d8\u0089\u00d2p\u00e4\u00a7\u0082\u0001q\u0002\u00b55i\u009d\u0080\u0010(\u009fa\u0084\u00b8v\u00f2\u00f8\u0017Q\b2\u00a2\u0014\u00b2\u00f8".length();
                            var15_9 = 16;
                            var14_10 = -1;
lbl40:
                            // WatermarkWidget sources

                            while (true) {
                                ReflectionUtil157 = ++var14_10;
                                EnumHolder136 = var16_7.substring(ReflectionUtil157, ReflectionUtil157 + var15_9);
                                EnumHolder137 = 0;
                                break block19;
                                break;
                            }
                            break;
                        }
lbl45:
                        // 1 sources

                        while (true) {
                            var11_5[var17_6++] = Easing.a(var19_11).intern();
                            if ((var14_10 += var15_9) < var18_8) {
                                var15_9 = var16_7.charAt(var14_10);
                                ** continue;
                            }
                            break block20;
                            break;
                        }
                    }
                    var19_11 = var12_3.doFinal(EnumHolder136.getBytes("ISO-8859-1"));
                    switch (EnumHolder137) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl57:
                        // 1 sources

                        ** continue;
                    }
                }
                Easing.d = new HashMap<K, V>(13);
                var0_12 = Cipher.getInstance("DES/CBC/NoPadding");
                RenderUtil08 = SecretKeyFactory.getInstance("DES");
                ItemUtil10 = new byte[8];
                v10 = ItemUtil10;
                ItemUtil10[0] = (byte)(var20 >>> 56);
                for (var1_13 = 1; var1_13 < 8; ++var1_13) {
                    v10 = v10;
                    v10[var1_13] = (byte)(var20 << var1_13 * 8 >>> 56);
                }
                var0_12.init(WatermarkWidget, (Key)RenderUtil08.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_14 = new long[58];
                var3_15 = 0;
                var4_16 = "\u0004V8\u00d1\u00d3\u008a\u00e0\u000f\u00c66<c\u00db\u0006\u00ef\u00b0n\u00d2\u00d4\u0003\u008c+\u0014\u00cf~F\u00e8`Xs\u0089\u00ff\u00c5\u0015\u0011\u00acjz\u00aat\u00c1\u00f9V\u00f4\u00b4\u00b0\u001e\u0011\u009a\u001fH\u00c1\u00d6\u00b6\u0011\u00d6\u00ca\u00c8WCB\u00ce\u0094Z \u0087\"h!\u0014\u00b0\u0092\u0013L\u00d8W\u0007\u00e4W\u0087{\u00e3\u000b\u0017\u0002\u0004\u00ad\u00d9\u00ff\u00c924d\u0080\u00a5r\u00c5\u00be\u00f6-\u000b\u00d7\u00d1\u0013}e\u00a9\u0090[Z\u00e0\u00c6\u0096\u00d9gk\u00cc\u00ed\u00a9x\u0005\u0012r\u00aa\u00e8\u00e6\u00e0x\u001c\u00fd}\u00a7R\u00b8~&M\u00fd\u00bfu+\u00cb\u001b\u001e\u00b9d\u00be\t\u00cd\u00c7\u0014\u0085G\u00d1}%Q\u00f0\u00aa\u0013-'\u00d0\u0004\u00ef\u00c8\u0088\u00d12\u00c6\u00bfN\u0081\u0083n's<\u0098L\u00ee\u00cc\u000e\u0000\u00f6Fz\u00f9E\u0012X\u007f\u00d3\u00ae\u0082\u00da\u00d9\u001c\u000e\u00ba\u00efT\u00ed>\u00d1\u00e0\u001e\u00d6F0&\u00f6\u00ba\u00c3/.\u00137U\u009f\u008f\bS*iwE?\u0081\u00d7\u00ab\u00a0\u00d6\u00b3\u00d5\u009c\u00b0\u0084\u00b4O\u0099#\u00a8<\u00f5\u00e54\u00b3\u00b1Q\u00e8\u0088\u0084+^\u0098\n\u00b0d^*\u00ff\u00d3\r\u00ef\u0087a\u00e5\n\u00b2=\u00ac\u00c5i\u0084+0\"eO~\u00d2\u00b3L\u008chm\u0099\u0091\u00ffG\u00eeV\u00af\u0018#\u00ab\rq\u00d0?|n\u008f?\u00dc\u00b7\u00c8\u00bf/\u0015c\u0006&s\u00d3=\u0082pC\u0095\u00a1I\u00e8\u00f2~\u0089~\u00a2%\u00d2\u00c3\u00ae\u0002\u00dd,\u0085\u00da%\u0012\u00f0##\u0006\u00c6\u00aax0\u008fO)\u00b1\u00a8\u0099\u000f\u00ee\u0012*\u009e\u0007\u009a\u0086U\u00e5s)\u0088\u00f2\u008at\u008b\u0016;P\u00b8\u0095\u0099r1\u00d9i:\u001b\u00cd\f7\u00ff\u008e(L\u0083\u0017]\u00df\u00f3\u0014\u00bb\u0084\u00a8z\u00c7_\u00a4\u00eaZj\u00fa\u00d4\u00c3\u001ar(\u0084\u00b1/JL\u00ab*\u0001Y\u00a5\u0082t\u0018LD\u0013\u00ac\u0093\u0088\u0093\u00a2\u00d1K\u00d2\u00e2w\u000e\u00de\u00f2\u00cb\u00ed\u0010+|r\u00ce";
                var5_17 = "\u0004V8\u00d1\u00d3\u008a\u00e0\u000f\u00c66<c\u00db\u0006\u00ef\u00b0n\u00d2\u00d4\u0003\u008c+\u0014\u00cf~F\u00e8`Xs\u0089\u00ff\u00c5\u0015\u0011\u00acjz\u00aat\u00c1\u00f9V\u00f4\u00b4\u00b0\u001e\u0011\u009a\u001fH\u00c1\u00d6\u00b6\u0011\u00d6\u00ca\u00c8WCB\u00ce\u0094Z \u0087\"h!\u0014\u00b0\u0092\u0013L\u00d8W\u0007\u00e4W\u0087{\u00e3\u000b\u0017\u0002\u0004\u00ad\u00d9\u00ff\u00c924d\u0080\u00a5r\u00c5\u00be\u00f6-\u000b\u00d7\u00d1\u0013}e\u00a9\u0090[Z\u00e0\u00c6\u0096\u00d9gk\u00cc\u00ed\u00a9x\u0005\u0012r\u00aa\u00e8\u00e6\u00e0x\u001c\u00fd}\u00a7R\u00b8~&M\u00fd\u00bfu+\u00cb\u001b\u001e\u00b9d\u00be\t\u00cd\u00c7\u0014\u0085G\u00d1}%Q\u00f0\u00aa\u0013-'\u00d0\u0004\u00ef\u00c8\u0088\u00d12\u00c6\u00bfN\u0081\u0083n's<\u0098L\u00ee\u00cc\u000e\u0000\u00f6Fz\u00f9E\u0012X\u007f\u00d3\u00ae\u0082\u00da\u00d9\u001c\u000e\u00ba\u00efT\u00ed>\u00d1\u00e0\u001e\u00d6F0&\u00f6\u00ba\u00c3/.\u00137U\u009f\u008f\bS*iwE?\u0081\u00d7\u00ab\u00a0\u00d6\u00b3\u00d5\u009c\u00b0\u0084\u00b4O\u0099#\u00a8<\u00f5\u00e54\u00b3\u00b1Q\u00e8\u0088\u0084+^\u0098\n\u00b0d^*\u00ff\u00d3\r\u00ef\u0087a\u00e5\n\u00b2=\u00ac\u00c5i\u0084+0\"eO~\u00d2\u00b3L\u008chm\u0099\u0091\u00ffG\u00eeV\u00af\u0018#\u00ab\rq\u00d0?|n\u008f?\u00dc\u00b7\u00c8\u00bf/\u0015c\u0006&s\u00d3=\u0082pC\u0095\u00a1I\u00e8\u00f2~\u0089~\u00a2%\u00d2\u00c3\u00ae\u0002\u00dd,\u0085\u00da%\u0012\u00f0##\u0006\u00c6\u00aax0\u008fO)\u00b1\u00a8\u0099\u000f\u00ee\u0012*\u009e\u0007\u009a\u0086U\u00e5s)\u0088\u00f2\u008at\u008b\u0016;P\u00b8\u0095\u0099r1\u00d9i:\u001b\u00cd\f7\u00ff\u008e(L\u0083\u0017]\u00df\u00f3\u0014\u00bb\u0084\u00a8z\u00c7_\u00a4\u00eaZj\u00fa\u00d4\u00c3\u001ar(\u0084\u00b1/JL\u00ab*\u0001Y\u00a5\u0082t\u0018LD\u0013\u00ac\u0093\u0088\u0093\u00a2\u00d1K\u00d2\u00e2w\u000e\u00de\u00f2\u00cb\u00ed\u0010+|r\u00ce".length();
                var2_18 = 0;
                while (true) {
                    var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                    v11 = var6_14;
                    v12 = var3_15++;
                    v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                    v14 = -1;
                    break block21;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    var4_16 = "z\u00be81\u008d\u0088\u0011~y}\u00ccx\u00be\u008b]\u00c1";
                    var5_17 = "z\u00be81\u008d\u0088\u0011~y}\u00ccx\u00be\u008b]\u00c1".length();
                    var2_18 = 0;
                    while (true) {
                        var7_19 = var4_16.substring(var2_18, var2_18 += 8).getBytes("ISO-8859-1");
                        v11 = var6_14;
                        v12 = var3_15++;
                        v13 = ((long)var7_19[0] & 255L) << 56 | ((long)var7_19[1] & 255L) << 48 | ((long)var7_19[WatermarkWidget] & 255L) << 40 | ((long)var7_19[3] & 255L) << 32 | ((long)var7_19[4] & 255L) << 24 | ((long)var7_19[5] & 255L) << 16 | ((long)var7_19[6] & 255L) << 8 | (long)var7_19[7] & 255L;
                        v14 = 0;
                        break block21;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v11[v12] = v15;
                    if (var2_18 < var5_17) ** continue;
                    break block22;
                    break;
                }
            }
            var8_20 = v13;
            var10_21 = var0_12.doFinal(new byte[]{(byte)(var8_20 >>> 56), (byte)(var8_20 >>> 48), (byte)(var8_20 >>> 40), (byte)(var8_20 >>> 32), (byte)(var8_20 >>> 24), (byte)(var8_20 >>> 16), (byte)(var8_20 >>> 8), (byte)var8_20});
            v15 = ((long)var10_21[0] & 255L) << 56 | ((long)var10_21[1] & 255L) << 48 | ((long)var10_21[WatermarkWidget] & 255L) << 40 | ((long)var10_21[3] & 255L) << 32 | ((long)var10_21[4] & 255L) << 24 | ((long)var10_21[5] & 255L) << 16 | ((long)var10_21[6] & 255L) << 8 | (long)var10_21[7] & 255L;
            switch (v14) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl108:
                // 1 sources

                ** continue;
            }
        }
        Easing.b = var6_14;
        Easing.c = new Integer[58];
        Easing.LINEAR = new Easing(var11_5[7], 0, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, q(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        Easing.IN_QUAD = new Easing(var11_5[18], 1, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, M(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        Easing.OUT_QUAD = new Easing(var11_5[WatermarkWidget], WatermarkWidget, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, a(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        Easing.IN_OUT_QUAD = new Easing(var11_5[22], 3, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, X(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        Easing.IN_CUBIC = new Easing(var11_5[28], 4, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, K(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        Easing.OUT_CUBIC = new Easing(var11_5[8], 5, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, Y(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        4485556829726497614L ^ var20;
        Easing.IN_QUART = new Easing(var11_5[14], 6, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, H(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        5966720381084761773L ^ var20;
        Easing.OUT_QUART = new Easing(var11_5[12], 7, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, d(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        458895929566589938L ^ var20;
        Easing.IN_OUT_QUART = new Easing(var11_5[29], 8, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, P(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        8477478410269537333L ^ var20;
        Easing.IN_QUINT = new Easing(var11_5[5], 9, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, m(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        1298946289843075683L ^ var20;
        Easing.OUT_QUINT = new Easing(var11_5[16], 10, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, f(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        5411707601931157986L ^ var20;
        Easing.IN_OUT_QUINT = new Easing(var11_5[3], 11, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, t(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        819397908092867816L ^ var20;
        Easing.IN_SINE = new Easing(var11_5[15], 12, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, g(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        7862742609647691945L ^ var20;
        Easing.OUT_SINE = new Easing(var11_5[4], 13, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, F(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        7617292956268014791L ^ var20;
        Easing.IN_OUT_SINE = new Easing(var11_5[9], 14, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, R(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        7074960836613983649L ^ var20;
        Easing.IN_EXPO = new Easing(var11_5[0], 15, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, B(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        1437289240080779570L ^ var20;
        Easing.OUT_EXPO = new Easing(var11_5[1], 16, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, Z(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        3347921108240779514L ^ var20;
        Easing.IN_OUT_EXPO = new Easing(var11_5[23], 17, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, e(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        7865372036500756974L ^ var20;
        Easing.IN_CIRC = new Easing(var11_5[19], 18, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, w(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        5285888855593143132L ^ var20;
        Easing.OUT_CIRC = new Easing(var11_5[6], 19, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, U(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        8787000743065498224L ^ var20;
        Easing.IN_OUT_CIRC = new Easing(var11_5[20], 20, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, J(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        3560801519563578285L ^ var20;
        Easing.SIGMOID = new Easing(var11_5[30], 21, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, r(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        2830100979697918905L ^ var20;
        Easing.SIGMOID_2 = new Easing(var11_5[21], 22, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, v(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        5300186788931106071L ^ var20;
        Easing.SIGMOID_3 = new Easing(var11_5[11], 23, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, o(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        3026583150073153130L ^ var20;
        Easing.SIGMOID_4 = new Easing(var11_5[26], 24, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, k(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        2844863415984003574L ^ var20;
        Easing.SIGMOID_5 = new Easing(var11_5[32], 25, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, Q(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        5204374668525722446L ^ var20;
        Easing.SIGMOID_6 = new Easing(var11_5[13], 26, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, b(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        3436752166963680394L ^ var20;
        Easing.SIGMOID_7 = new Easing(var11_5[17], 27, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, E(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        5176038091508399788L ^ var20;
        Easing.OUT_ELASTIC = new Easing(var11_5[27], 28, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, p(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        1175771280937584907L ^ var20;
        Easing.IN_BACK = new Easing(var11_5[24], 29, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, n(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        937174620018506020L ^ var20;
        Easing.OUT_BACK = new Easing(var11_5[10], 30, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, x(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        5044613175251762380L ^ var20;
        Easing.DECELERATE = new Easing(var11_5[31], 31, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, I(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        1601867072564219146L ^ var20;
        Easing.IN_OUT_CUBIC = new Easing(var11_5[25], 32, (Function1<Double, Double>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, u(double ), (Ljava/lang/Double;)Ljava/lang/Double;)());
        Easing.O = Easing.O(var22Fixall, var23_2);
        Easing.G = EnumEntriesKt.enumEntries((Enum[])Easing.O);
    }

    public static void m(ModuleBase[] k9Array) {
        e = k9Array;
    }

    public static ModuleBase[] i() {
        return e;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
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

    private static int a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4068;
        if (c[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = b[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/Easing", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Easing.c[n11] = n12;
        }
        return c[n11];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = Easing.a(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/Easing" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Easing.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

