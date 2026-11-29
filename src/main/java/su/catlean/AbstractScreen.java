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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import su.catlean.ReflectionUtil02;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.Rectangle;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.ColorPalette;
import su.catlean.PanelTab;

public abstract class AbstractScreen
extends PanelTab {
    @NotNull
    private final String l;
    @Nullable
    private Object o;
    private boolean n;
    private boolean A;
    @NotNull
    private String f;
    private static int[] L;
    private static final long a;
    private static final String[] m;
    private static final String[] p;
    private static final Map q;
    private static final long[] w;
    private static final Integer[] x;
    private static final Map y;
    private static final long C;

    public AbstractScreen(@NotNull String title, long a10) {
        long l10 = (a10 = a ^ a10) ^ 0x10A36D7D2D6FL;
        Intrinsics.checkNotNullParameter(title, (String)((Object)AbstractScreen.b("t", (int)3574, (long)(0x518603C438F19F54L ^ a10))));
        super(l10);
        this.l = title;
        this.n = true;
        this.f = "";
    }

    @NotNull
    protected final String q() {
        return this.f;
    }

    protected final void I(@NotNull String string, long a10) {
        a10 = a ^ a10;
        Intrinsics.checkNotNullParameter(string, (String)((Object)AbstractScreen.b("t", (int)18904, (long)(0xC8BC889A109DFC6L ^ a10))));
        this.f = string;
    }

    @Override
    public void X(@NotNull DrawContext context, int mouseX, int mouseY, long a10) {
        long l10 = a10;
        long l11 = l10 ^ 0x504379879938L;
        long l12 = l10 ^ 0x2E204202547L;
        long l13 = l10 ^ 0x69661B133472L;
        long l14 = l10 ^ 0x62910E81AC05L;
        int n10 = (int)(l14 >>> 48);
        int n11 = (int)(l14 << 16 >>> 48);
        int n12 = (int)(l14 << 32 >>> 32);
        long l15 = l10 ^ 0x2707A029D5C4L;
        long l16 = l10 ^ 0x516D46949905L;
        int n13 = (int)(l16 >>> 32);
        int n14 = (int)(l16 << 32 >>> 48);
        int n15 = (int)(l16 << 48 >>> 48);
        Intrinsics.checkNotNullParameter(context, (String)((Object)AbstractScreen.b("t", (int)8230, (long)(0x4C21C7B03B9AB886L ^ a10))));
        float f10 = (float)Mc.H((short)n10, (short)n11, n12).getWindow().getScaledWidth() / WatermarkWidget.0f - this.M() / WatermarkWidget.0f;
        float f11 = (float)Mc.H((short)n10, (short)n11, n12).getWindow().getScaledHeight() / WatermarkWidget.0f - this.G() / WatermarkWidget.0f - 50.0f;
        ReflectionUtil61.b(n13, n14, (short)n15).x(context, this.l, f10 + this.M() / WatermarkWidget.0f, f11 + (float)3, (int)AbstractScreen.e("w", (int)13160, (long)(0x258AEAAD5D3D511CL ^ a10)), l11);
        this.S(context, l12, f10, f11);
        this.y(context, f10, f11, l15);
        this.N(context, f10, l13, f11, mouseX, mouseY);
    }

    private final void S(DrawContext drawContext, long l10, float f10, float f11) {
        Color color;
        float f12;
        float f13;
        CallSite callSite;
        DrawContext drawContext2;
        LambdaFn10 fc2;
        long l11;
        block11: {
            int n10;
            block9: {
                block10: {
                    String string;
                    String string2;
                    AbstractScreen zd2;
                    block8: {
                        long l12 = l10 = a ^ l10;
                        long l13 = l12 ^ 0x6E30A9A028D4L;
                        int n11 = (int)(l13 >>> 32);
                        int n12 = (int)(l13 << 32 >>> 48);
                        int n13 = (int)(l13 << 48 >>> 48);
                        l11 = l12 ^ 0x71072360AB66L;
                        long l14 = l12 ^ 0x7AB2B4D42078L;
                        int n14 = (int)(l14 >>> 32);
                        int n15 = (int)(l14 << 32 >>> 48);
                        int n16 = (int)(l14 << 48 >>> 48);
                        CallSite callSite2 = ReflectionInterop.a("A", (long)7421533579001226491L, (long)l10);
                        Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
                        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)AbstractScreen.b("t", (int)348, (long)(0x4818A17B30BAA08DL ^ l10))));
                        float f14 = this.M() - 8.0f;
                        char c10 = (char)n12;
                        Color color2 = ColorPalette.I.F().darker();
                        Intrinsics.checkNotNullExpressionValue(color2, (String)((Object)AbstractScreen.b("t", (int)7589, (long)(0x7D4CBAC1A6CEBC71L ^ l10))));
                        ReflectionUtil02.M(matrix3x2fStack, f10 + 4.0f, f11 + 28.0f, f14, 20.0f, 4.0f, n11, 0.0f, 0.1f, c10, 1.0f, color2, ColorPalette.I.E(), 0.0f, 0.0f, (short)n13, 0.0f, (int)AbstractScreen.e("w", (int)4215, (long)(0x799AA0E809ACB71L ^ l10)), null);
                        CallSite callSite3 = callSite2;
                        try {
                            try {
                                fc2 = ReflectionUtil61.b(n14, n15, (short)n16);
                                drawContext2 = drawContext;
                                zd2 = this;
                                if (callSite3 != null) break block8;
                                n10 = zd2.A;
                                if (l10 <= 0L) break block9;
                                if (n10 == 0) break block10;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            zd2 = this;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                    }
                    try {
                        string2 = zd2.f;
                        string = Mc.Z() % (long)AbstractScreen.e("w", (int)30253, (long)(0x6796FC71BAAA2D26L ^ l10)) > C ? "_" : "";
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    callSite = string2 + string;
                    break block11;
                }
                n10 = 2993;
            }
            callSite = AbstractScreen.b("t", (int)n10, (long)(0x1BA2A441A658AA62L ^ l10));
        }
        try {
            f13 = f10 + 8.0f;
            f12 = f11 + 29.5f;
            color = this.A ? ColorPalette.I.M() : ColorPalette.I.N();
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        Color color3 = color;
        float f15 = f12;
        float f16 = f13;
        CallSite callSite4 = callSite;
        DrawContext drawContext3 = drawContext2;
        fc2.o(l11, drawContext3, (String)((Object)callSite4), f16, f15, color3);
    }

    private final void y(DrawContext drawContext, float f10, float f11, long l10) {
        Color color;
        float f12;
        float f13;
        CallSite callSite;
        DrawContext drawContext2;
        LambdaFn10 fc2;
        long l11;
        long l12;
        block12: {
            float f14;
            float f15;
            float f16;
            Color color2;
            Color color3;
            float f17;
            float f18;
            float f19;
            CallSite callSite2;
            Object var13_11;
            long l13 = l10 = a ^ l10;
            long l14 = l13 ^ 0x4BD50DA9D857L;
            int n10 = (int)(l14 >>> 32);
            int n11 = (int)(l14 << 32 >>> 48);
            int n12 = (int)(l14 << 48 >>> 48);
            l12 = l13 ^ 0x12D3AFBAA1BAL;
            l11 = l13 ^ 0x3B7D793C327CL;
            CallSite callSite3 = ReflectionInterop.a("A", (long)-7602726404403653512L, (long)l10);
            Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
            Matrix3x2fStack matrix3x2fStack2 = matrix3x2fStack;
            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)AbstractScreen.b("t", (int)348, (long)(0x4818849E94B3500EL ^ l10))));
            float f20 = f10 + 4.0f;
            float f21 = f11 + 52.0f;
            float f22 = this.M() - 8.0f;
            float f23 = 17.0f;
            float f24 = 4.0f;
            float f25 = WatermarkWidget.0f;
            float f26 = 0.1f;
            float f27 = 1.0f;
            Color color4 = ColorPalette.I.F().darker();
            Color color5 = color4;
            Intrinsics.checkNotNullExpressionValue(color4, (String)((Object)AbstractScreen.b("t", (int)24195, (long)(0x2BB0F530F2E48FD7L ^ l10))));
            Color color6 = ColorPalette.I.E();
            float f28 = 0.0f;
            float f29 = 0.0f;
            float f30 = 0.0f;
            CallSite callSite4 = AbstractScreen.e("w", (int)4215, (long)(0x7998FEB24933BF2L ^ l10));
            Object v19 = null;
            if (callSite3 == null) {
                var13_11 = v19;
                callSite2 = callSite4;
                f19 = f30;
                f18 = f29;
                f17 = f28;
                color3 = color6;
                color2 = color5;
                f16 = f27;
                f15 = f26;
                f14 = f25;
                try {
                    block10: {
                        block11: {
                            try {
                                if (l10 < 0L) break block10;
                                ReflectionUtil02.M(matrix3x2fStack2, f20, f21, f22, f23, f24, n10, f14, f15, (char)n11, f16, color2, color3, f17, f18, (short)n12, f19, (int)callSite2, var13_11);
                                if (!this.n) break block11;
                                Matrix3x2fStack matrix3x2fStack3 = drawContext.getMatrices();
                                Intrinsics.checkNotNullExpressionValue(matrix3x2fStack3, (String)((Object)AbstractScreen.b("t", (int)348, (long)(0x4818849E94B3500EL ^ l10))));
                                ReflectionUtil02.M(matrix3x2fStack3, f10 + 6.0f, f11 + 54.0f, this.M() / WatermarkWidget.0f - 8.0f, 13.0f, 3.0f, n10, WatermarkWidget.0f, 0.1f, (char)n11, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)n12, 0.0f, (int)AbstractScreen.e("w", (int)4215, (long)(0x7998FEB24933BF2L ^ l10)), null);
                                if (l10 <= 0L || callSite3 == null) break block12;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                        }
                        Matrix3x2fStack matrix3x2fStack4 = drawContext.getMatrices();
                        matrix3x2fStack2 = matrix3x2fStack4;
                        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack4, (String)((Object)AbstractScreen.b("t", (int)348, (long)(0x4818849E94B3500EL ^ l10))));
                        f20 = f10 + 6.0f + this.M() / WatermarkWidget.0f - (float)4;
                        f21 = f11 + 54.0f;
                        f22 = this.M() / WatermarkWidget.0f - 8.0f;
                        f23 = 13.0f;
                        f24 = 3.0f;
                    }
                    f25 = WatermarkWidget.0f;
                    f26 = 0.1f;
                    f27 = 1.0f;
                    color5 = ColorPalette.I.F();
                    color6 = ColorPalette.I.E();
                    f28 = 0.0f;
                    f29 = 0.0f;
                    f30 = 0.0f;
                    callSite4 = AbstractScreen.e("w", (int)4215, (long)(0x7998FEB24933BF2L ^ l10));
                    v19 = null;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            var13_11 = v19;
            callSite2 = callSite4;
            f19 = f30;
            f18 = f29;
            f17 = f28;
            color3 = color6;
            color2 = color5;
            f16 = f27;
            f15 = f26;
            f14 = f25;
            ReflectionUtil02.M(matrix3x2fStack2, f20, f21, f22, f23, f24, n10, f14, f15, (char)n11, f16, color2, color3, f17, f18, (short)n12, f19, (int)callSite2, var13_11);
        }
        try {
            fc2 = ReflectionUtil61.C(l11);
            drawContext2 = drawContext;
            callSite = AbstractScreen.b("t", (int)16213, (long)(0x45F431E078296E0AL ^ l10));
            f13 = f10 + this.M() / 4.0f;
            f12 = f11 + 60.5f;
            color = this.n ? ColorPalette.I.O() : ColorPalette.I.N();
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        try {
            if (l10 > 0L) {
                fc2.R(drawContext2, (String)((Object)callSite), f13, f12, l12, color);
                fc2 = ReflectionUtil61.C(l11);
                drawContext2 = drawContext;
                callSite = AbstractScreen.b("t", (int)11664, (long)(0x1363323D19DC7CC6L ^ l10));
                f13 = f10 + (float)3 * this.M() / 4.0f;
                f12 = f11 + 60.5f;
                color = !this.n ? ColorPalette.I.O() : ColorPalette.I.N();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
        fc2.R(drawContext2, (String)((Object)callSite), f13, f12, l12, color);
    }

    @NotNull
    protected abstract List t(long var1);

    @NotNull
    protected abstract String Z(Object var1, long var2);

    protected abstract boolean d(long var1, Object var3);

    protected abstract void C(int var1, short var2, Object var3, int var4);

    /*
     * Unable AutoArmor fully structure code
     * Could not resolve type clashes
     */
    private final void N(DrawContext var1Fixall, float var2_2, long var3_3, float var5_4, int var6_5, int var7_6) {
        block70: {
            EnumHolder135 = var3_3 = AbstractScreen.a ^ var3_3;
            var8_7 = EnumHolder135 ^ 85914009542787L;
            var10_8 = EnumHolder135 ^ 46194449140957L;
            Proxy = EnumHolder135 ^ 6273715354081L;
            var12_9 = (int)(Proxy >>> 32);
            var13_10 = (int)(Proxy << 32 >>> 48);
            var14_11 = (int)(Proxy << 48 >>> 48);
            var15_12 = EnumHolder135 ^ 107205612994015L;
            var17_13 = EnumHolder135 ^ 38798917401076L;
            var19_14 = EnumHolder135 ^ 17877580010607L;
            var21_15 = EnumHolder135 ^ 29150955158099L;
            var23_16 = EnumHolder135 ^ 4871438107283L;
            var25_17 = EnumHolder135 ^ 128766374761418L;
            this.o = null;
            var32_18 = ReflectionInterop.a("A", (long)8632273469174937038L, (long)var3_3);
            RenderUtil.E.h(var1Fixall, var8_7, new Rectangle(var2_2, var5_4 + 71.0f, var2_2 + this.M(), var5_4 + this.G()));
            var34_19 = this.t(var10_8);
            var35_20 = 0;
            var36_21 = var34_19;
            var37_23 = new ArrayList<E>();
            var38_24 = false;
            block52: for (T ShaderManager : var36_21) lbl-1000:
            // WatermarkWidget sources

            {
                while (true) {
                    block69: {
                        block65: {
                            block68: {
                                block66: {
                                    block67: {
                                        block63: {
                                            var41_31 = var40_29 = ShaderManager /* !! */ ;
                                            var42_33 = false;
                                            try {
                                                block64: {
                                                    try {
                                                        try {
                                                            try {
                                                                Internal36 = this.n;
                                                                if (var32_18 != null) break block63;
                                                                if (Internal36 != 0) break block64;
                                                            }
                                                            catch (NumberFormatException ReflectionUtil156) {
                                                                throw new NumberFormatException();
                                                            }
                                                            Internal36 = (int)this.d(var23_16, var41_31);
                                                            EnumHolder136 = var32_18;
                                                            if (var3_3 > 0L) {
                                                                if (EnumHolder136 != null) break block63;
                                                            }
                                                            ** GOTO lbl67
                                                        }
                                                        catch (NumberFormatException EnumHolder137) {
                                                            throw new NumberFormatException();
                                                        }
                                                        if (Internal36 == 0) break block65;
                                                    }
                                                    catch (NumberFormatException ReflectionUtil157) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                Internal36 = ((CharSequence)this.f).length();
                                            }
                                            catch (NumberFormatException RenderUtil08) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            EnumHolder136 = var32_18;
lbl67:
                                            // WatermarkWidget sources

                                            if (EnumHolder136 != null) break block66;
                                            if (Internal36 != 0) break block67;
                                        }
                                        catch (NumberFormatException ItemUtil10) {
                                            throw new NumberFormatException();
                                        }
                                        Internal36 = 1;
                                        break block66;
                                    }
                                    Internal36 = 0;
                                }
                                try {
                                    try {
                                        if (var3_3 >= 0L) {
                                            if (Internal36 != 0) break block68;
                                            Internal36 = (int)StringsKt.contains((CharSequence)this.Z(var41_31, var15_12), this.f, true);
                                        }
                                        if (var32_18 != null) break block69;
                                    }
                                    catch (NumberFormatException v10) {
                                        throw new NumberFormatException();
                                    }
                                    if (Internal36 == 0) break block65;
                                }
                                catch (NumberFormatException v11) {
                                    throw new NumberFormatException();
                                }
                            }
                            Internal36 = 1;
                            break block69;
                        }
                        Internal36 = 0;
                    }
                    if (Internal36 == 0) continue block52;
                    var37_23.add(var40_29);
                    if (var32_18 == null) continue block52;
                    break;
                }
                break;
            }
            var33_28 = (List)var37_23;
            ShaderManager /* !! */  = ((Iterable)var33_28).iterator();
            ** while (var3_3 < 0L)
lbl111:
            // 1 sources

            var34_19 = ShaderManager /* !! */ ;
            var35_20 = 0;
            while (var34_19.hasNext()) {
                block87: {
                    block88: {
                        block86: {
                            block85: {
                                block84: {
                                    block78: {
                                        block82: {
                                            block81: {
                                                block83: {
                                                    block80: {
                                                        block79: {
                                                            block76: {
                                                                block75: {
                                                                    block77: {
                                                                        block74: {
                                                                            block72: {
                                                                                block73: {
                                                                                    block71: {
                                                                                        var36_22 = var35_20++;
                                                                                        var37_23 = var34_19.next();
                                                                                        var38_25 = var5_4 + 78.0f + (float)var36_22 * 20.0f + this.J();
                                                                                        try {
                                                                                            try {
                                                                                                if (var3_3 <= 0L || var32_18 != null) break block70;
                                                                                                cfr_temp_0 = var38_25 - (var5_4 + (float)AbstractScreen.e("w", (int)18385, (long)(7474264559507181035L ^ var3_3)));
                                                                                                v12 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                                                                if (var32_18 != null) break block71;
                                                                                            }
                                                                                            catch (NumberFormatException v13) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            if (v12 < 0) continue;
                                                                                        }
                                                                                        catch (NumberFormatException v14) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        try {
                                                                                            v15 = var38_25;
                                                                                            if (var3_3 <= 0L) break block72;
                                                                                            v16 = var5_4 + this.G();
                                                                                            if (var32_18 != null) break block73;
                                                                                            cfr_tempFixall = v15 - v16;
                                                                                            v12 = cfr_tempFixall == 0.0f ? 0 : (cfr_tempFixall > 0.0f ? 1 : -1);
                                                                                        }
                                                                                        catch (NumberFormatException v17) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    if (v12 > 0) continue;
                                                                                    v18 = var2_2;
                                                                                    v16 = this.M();
                                                                                }
                                                                                v15 = v18 + v16;
                                                                            }
                                                                            var40_30 = v15;
                                                                            var41_32 = var6_5;
                                                                            try {
                                                                                try {
                                                                                    v19 = var2_2 == var41_32 ? 0 : (var2_2 < var41_32 ? -1 : 1);
                                                                                    v20 = var32_18;
                                                                                    if (var3_3 >= 0L) {
                                                                                        if (v20 != null) break block74;
                                                                                        if (v19 > 0) break block75;
                                                                                    }
                                                                                    ** GOTO lbl178
                                                                                }
                                                                                catch (NumberFormatException v21) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v19 = var41_32 == var40_30 ? 0 : (var41_32 < var40_30 ? -1 : 1);
                                                                            }
                                                                            catch (NumberFormatException v22) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        try {
                                                                            try {
                                                                                v20 = var32_18;
lbl178:
                                                                                // WatermarkWidget sources

                                                                                if (v20 != null) break block76;
                                                                                if (v19 > 0) break block77;
                                                                            }
                                                                            catch (NumberFormatException v23) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                            v19 = (float)true;
                                                                            break block76;
                                                                        }
                                                                        catch (NumberFormatException v24) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v19 = (float)false;
                                                                    break block76;
                                                                }
                                                                v19 = (float)false;
                                                            }
                                                            try {
                                                                try {
                                                                    if (var3_3 > 0L) {
                                                                        if (v19 == false) break block78;
                                                                        cfr_temp_2 = (float)var7_6 - (var5_4 + 74.0f);
                                                                        v19 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                                                                    }
                                                                    v25 = var32_18;
                                                                    if (var3_3 > 0L) {
                                                                        if (v25 != null) break block79;
                                                                    }
                                                                    ** GOTO lbl225
                                                                }
                                                                catch (NumberFormatException v26) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                if (v19 <= 0) break block78;
                                                            }
                                                            catch (NumberFormatException v27) {
                                                                throw new NumberFormatException();
                                                            }
                                                            var40_30 = var38_25 + (float)AbstractScreen.e("w", (int)32210, (long)(3530572980819015657L ^ var3_3));
                                                            var41_32 = var7_6;
                                                            v19 = var38_25 == var41_32 ? 0 : (var38_25 < var41_32 ? -1 : 1);
                                                        }
                                                        try {
                                                            try {
                                                                v25 = var32_18;
lbl225:
                                                                // WatermarkWidget sources

                                                                if (var3_3 > 0L) {
                                                                    if (v25 != null) break block80;
                                                                    if (v19 > 0) break block81;
                                                                }
                                                                ** GOTO lbl244
                                                            }
                                                            catch (NumberFormatException v28) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v19 = var41_32 == var40_30 ? 0 : (var41_32 < var40_30 ? -1 : 1);
                                                        }
                                                        catch (NumberFormatException v29) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            v25 = var32_18;
lbl244:
                                                            // WatermarkWidget sources

                                                            if (v25 != null) break block82;
                                                            if (v19 > 0) break block83;
                                                        }
                                                        catch (NumberFormatException v30) {
                                                            throw new NumberFormatException();
                                                        }
                                                        v19 = (float)true;
                                                        break block82;
                                                    }
                                                    catch (NumberFormatException v31) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v19 = (float)false;
                                                break block82;
                                            }
                                            v19 = (float)false;
                                        }
                                        try {
                                            if (var3_3 <= 0L) break block84;
                                            if (v19 == false) break block78;
                                            v19 = (float)true;
                                            break block84;
                                        }
                                        catch (NumberFormatException v32) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v19 = (float)false;
                                }
                                var39_27 = v19;
                                try {
                                    try {
                                        if (var32_18 != null) break block85;
                                        if (var39_27 == false) break block86;
                                    }
                                    catch (NumberFormatException v33) {
                                        throw new NumberFormatException();
                                    }
                                    this.o = var37_23;
                                }
                                catch (NumberFormatException v34) {
                                    throw new NumberFormatException();
                                }
                            }
                            v35 = var1Fixall.getMatrices();
                            Intrinsics.checkNotNullExpressionValue(v35, (String)AbstractScreen.b("t", (int)8378, (long)(3071859460672655440L ^ var3_3)));
                            ReflectionUtil02.M(v35, var2_2 + 6.0f, var38_25 - WatermarkWidget.0f, this.M() - 12.0f, 20.0f, 4.0f, var12_9, WatermarkWidget.0f, 0.1f, (char)var13_10, 1.0f, ColorPalette.I.F(), ColorPalette.I.E(), 0.0f, 0.0f, (short)var14_11, 0.0f, (int)AbstractScreen.e("w", (int)18770, (long)(5378564725723267947L ^ var3_3)), null);
                        }
                        try {
                            try {
                                v36 = ReflectionUtil61.C(var25_17);
                                v37 = var1Fixall;
                                v38 = this.Z(var37_23, var15_12);
                                v39 /* !! */  = AbstractScreen.e("w", (int)20292, (long)(1405698787477882236L ^ var3_3));
                                if (var3_3 > 0L) {
                                    v38 = StringsKt.take(v38, (int)v39 /* !! */ );
                                    v40 = this.Z(var37_23, var15_12);
                                    if (var32_18 != null) break block87;
                                    v39 /* !! */  = (CallSite)v40.length();
                                }
                                if (v39 /* !! */  <= AbstractScreen.e("w", (int)31011, (long)(3598837357859812126L ^ var3_3))) break block88;
                            }
                            catch (NumberFormatException v41) {
                                throw new NumberFormatException();
                            }
                            v40 = AbstractScreen.b("t", (int)16615, (long)(2590324023483592704L ^ var3_3));
                            break block87;
                        }
                        catch (NumberFormatException v42) {
                            throw new NumberFormatException();
                        }
                    }
                    v40 = "";
                }
                try {
                    v43 = v38 + (String)v40;
                    v44 = var2_2 + 27.0f;
                    v45 = var38_25 + 1.5f;
                    v46 = this.d(var23_16, var37_23) != false ? ColorPalette.I.O() : ColorPalette.I.N();
                }
                catch (NumberFormatException v47) {
                    throw new NumberFormatException();
                }
                var27_34 = v46;
                var28_35 = v45;
                var29_36 = v44;
                var30_37 = v43;
                var31_38 = v37;
                v36.o(var21_15, var31_38, var30_37, var29_36, var28_35, var27_34);
                this.h(var1Fixall, var2_2, var38_25, var37_23, var17_13);
                if (var3_3 > 0L) {
                    if (var32_18 == null) continue;
                }
                break block70;
            }
            RenderUtil.E.a(var19_14, var1Fixall);
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void p(int a, char a, int mouseX, short a, int mouseY, int mouseButton) {
        block98: {
            block77: {
                block78: {
                    block96: {
                        block97: {
                            block94: {
                                block93: {
                                    block95: {
                                        block92: {
                                            block90: {
                                                block89: {
                                                    block91: {
                                                        block88: {
                                                            block87: {
                                                                block85: {
                                                                    block84: {
                                                                        block86: {
                                                                            block83: {
                                                                                block81: {
                                                                                    block80: {
                                                                                        block82: {
                                                                                            block79: {
                                                                                                block76: {
                                                                                                    block74: {
                                                                                                        block73: {
                                                                                                            block75: {
                                                                                                                block72: {
                                                                                                                    block70: {
                                                                                                                        block69: {
                                                                                                                            block71: {
                                                                                                                                block68: {
                                                                                                                                    EnumHolder135 = var7_7 = (long)a << 32 | (long)a << 48 >>> 32 | (long)a << 48 >>> 48;
                                                                                                                                    Proxy = EnumHolder135 ^ 100409122398813L;
                                                                                                                                    var9_8 = (int)(Proxy >>> 48);
                                                                                                                                    var10_9 = (int)(Proxy << 16 >>> 48);
                                                                                                                                    var11_10 = (int)(Proxy << 32 >>> 32);
                                                                                                                                    ShaderManager = EnumHolder135 ^ 118303789676972L;
                                                                                                                                    var12_11 = (int)(ShaderManager >>> 32);
                                                                                                                                    var13_12 = (int)(ShaderManager << 32 >>> 48);
                                                                                                                                    var14_13 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                                    Internal36 = EnumHolder135 ^ 0L;
                                                                                                                                    var15_14 = (int)(Internal36 >>> 32);
                                                                                                                                    var16_15 = (int)(Internal36 << 32 >>> 48);
                                                                                                                                    var17_16 = (int)(Internal36 << 48 >>> 48);
                                                                                                                                    var19_17 = (float)Mc.H((short)var9_8, (short)var10_9, var11_10).getWindow().getScaledWidth() / WatermarkWidget.0f - this.M() / WatermarkWidget.0f;
                                                                                                                                    var20_18 = (float)Mc.H((short)var9_8, (short)var10_9, var11_10).getWindow().getScaledHeight() / WatermarkWidget.0f - this.G() / WatermarkWidget.0f - 50.0f;
                                                                                                                                    var18_19 = ReflectionInterop.a("A", (long)-3324915033232387106L, (long)var7_7);
                                                                                                                                    var21_20 = var19_17 + 6.0f;
                                                                                                                                    var22_21 = var19_17 + this.M() / WatermarkWidget.0f - WatermarkWidget.0f;
                                                                                                                                    var23_22 = mouseX;
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            ReflectionUtil156 = var21_20 == var23_22 ? 0 : (var21_20 < var23_22 ? -1 : 1);
                                                                                                                                            if (var18_19 != null) break block68;
                                                                                                                                            if (ReflectionUtil156 > 0) break block69;
                                                                                                                                        }
                                                                                                                                        catch (NumberFormatException EnumHolder136) {
                                                                                                                                            throw new NumberFormatException();
                                                                                                                                        }
                                                                                                                                        ReflectionUtil156 = var23_22 == var22_21 ? 0 : (var23_22 < var22_21 ? -1 : 1);
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException EnumHolder137) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        if (var18_19 != null) break block70;
                                                                                                                                        if (ReflectionUtil156 > 0) break block71;
                                                                                                                                    }
                                                                                                                                    catch (NumberFormatException ReflectionUtil157) {
                                                                                                                                        throw new NumberFormatException();
                                                                                                                                    }
                                                                                                                                    ReflectionUtil156 = (float)true;
                                                                                                                                    break block70;
                                                                                                                                }
                                                                                                                                catch (NumberFormatException RenderUtil08) {
                                                                                                                                    throw new NumberFormatException();
                                                                                                                                }
                                                                                                                            }
                                                                                                                            ReflectionUtil156 = (float)false;
                                                                                                                            break block70;
                                                                                                                        }
                                                                                                                        ReflectionUtil156 = (float)false;
                                                                                                                    }
                                                                                                                    if (ReflectionUtil156 == false) break block76;
                                                                                                                    var21_20 = var20_18 + 54.0f;
                                                                                                                    var22_21 = var20_18 + 67.0f;
                                                                                                                    var23_22 = mouseY;
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            ItemUtil10 = var21_20 == var23_22 ? 0 : (var21_20 < var23_22 ? -1 : 1);
                                                                                                                            v10 = var18_19;
                                                                                                                            if (a >= 0) {
                                                                                                                                if (v10 != null) break block72;
                                                                                                                                if (ItemUtil10 > 0) break block73;
                                                                                                                            }
                                                                                                                            ** GOTO lbl89
                                                                                                                        }
                                                                                                                        catch (NumberFormatException v11) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        ItemUtil10 = var23_22 == var22_21 ? 0 : (var23_22 < var22_21 ? -1 : 1);
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v12) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        v10 = var18_19;
lbl89:
                                                                                                                        // WatermarkWidget sources

                                                                                                                        if (v10 != null) break block74;
                                                                                                                        if (ItemUtil10 > 0) break block75;
                                                                                                                    }
                                                                                                                    catch (NumberFormatException v13) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                    ItemUtil10 = (float)true;
                                                                                                                    break block74;
                                                                                                                }
                                                                                                                catch (NumberFormatException v14) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            ItemUtil10 = (float)false;
                                                                                                            break block74;
                                                                                                        }
                                                                                                        ItemUtil10 = (float)false;
                                                                                                    }
                                                                                                    try {
                                                                                                        if (a > 0) {
                                                                                                            if (ItemUtil10 == false) break block76;
                                                                                                            this.n = true;
                                                                                                            this.P(0.0f);
                                                                                                            v15 = var18_19;
                                                                                                            if (a > 0) break block77;
                                                                                                            if (v15 == null) break block78;
                                                                                                        }
                                                                                                        ** GOTO lbl129
                                                                                                    }
                                                                                                    catch (NumberFormatException v16) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                var21_20 = var19_17 + this.M() / WatermarkWidget.0f;
                                                                                                var22_21 = var19_17 + this.M() - 12.0f;
                                                                                                var23_22 = mouseX;
                                                                                                try {
                                                                                                    try {
                                                                                                        ItemUtil10 = var21_20 == var23_22 ? 0 : (var21_20 < var23_22 ? -1 : 1);
lbl129:
                                                                                                        // WatermarkWidget sources

                                                                                                        v17 = var18_19;
                                                                                                        if (a < 0) {
                                                                                                            if (v17 != null) break block79;
                                                                                                            if (ItemUtil10 > 0) break block80;
                                                                                                        }
                                                                                                        ** GOTO lbl149
                                                                                                    }
                                                                                                    catch (NumberFormatException v18) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                    ItemUtil10 = var23_22 == var22_21 ? 0 : (var23_22 < var22_21 ? -1 : 1);
                                                                                                }
                                                                                                catch (NumberFormatException v19) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    v17 = var18_19;
lbl149:
                                                                                                    // WatermarkWidget sources

                                                                                                    if (v17 != null) break block81;
                                                                                                    if (ItemUtil10 > 0) break block82;
                                                                                                }
                                                                                                catch (NumberFormatException v20) {
                                                                                                    throw new NumberFormatException();
                                                                                                }
                                                                                                ItemUtil10 = (float)true;
                                                                                                break block81;
                                                                                            }
                                                                                            catch (NumberFormatException v21) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                        }
                                                                                        ItemUtil10 = (float)false;
                                                                                        break block81;
                                                                                    }
                                                                                    ItemUtil10 = (float)false;
                                                                                }
                                                                                if (ItemUtil10 == false) break block87;
                                                                                var21_20 = var20_18 + 54.0f;
                                                                                var22_21 = var20_18 + 67.0f;
                                                                                var23_22 = mouseY;
                                                                                try {
                                                                                    try {
                                                                                        v22 = var21_20 == var23_22 ? 0 : (var21_20 < var23_22 ? -1 : 1);
                                                                                        v23 = var18_19;
                                                                                        if (a >= 0) {
                                                                                            if (v23 != null) break block83;
                                                                                            if (v22 > 0) break block84;
                                                                                        }
                                                                                        ** GOTO lbl195
                                                                                    }
                                                                                    catch (NumberFormatException v24) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    v22 = var23_22 == var22_21 ? 0 : (var23_22 < var22_21 ? -1 : 1);
                                                                                }
                                                                                catch (NumberFormatException v25) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    v23 = var18_19;
lbl195:
                                                                                    // WatermarkWidget sources

                                                                                    if (v23 != null) break block85;
                                                                                    if (v22 > 0) break block86;
                                                                                }
                                                                                catch (NumberFormatException v26) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                                v22 = (float)true;
                                                                                break block85;
                                                                            }
                                                                            catch (NumberFormatException v27) {
                                                                                throw new NumberFormatException();
                                                                            }
                                                                        }
                                                                        v22 = (float)false;
                                                                        break block85;
                                                                    }
                                                                    v22 = (float)false;
                                                                }
                                                                try {
                                                                    if (a < 0) {
                                                                        if (v22 == false) break block87;
                                                                        this.n = false;
                                                                        this.P(0.0f);
                                                                        v15 = var18_19;
                                                                        if (a >= 0) break block77;
                                                                        if (v15 == null) break block78;
                                                                    }
                                                                    ** GOTO lbl235
                                                                }
                                                                catch (NumberFormatException v28) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            var21_20 = var20_18 + 28.0f;
                                                            var22_21 = var20_18 + 48.0f;
                                                            var23_22 = mouseY;
                                                            try {
                                                                try {
                                                                    v22 = var21_20 == var23_22 ? 0 : (var21_20 < var23_22 ? -1 : 1);
lbl235:
                                                                    // WatermarkWidget sources

                                                                    v29 = var18_19;
                                                                    if (a <= 0) {
                                                                        if (v29 != null) break block88;
                                                                        if (v22 > 0) break block89;
                                                                    }
                                                                    ** GOTO lbl255
                                                                }
                                                                catch (NumberFormatException v30) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                v22 = var23_22 == var22_21 ? 0 : (var23_22 < var22_21 ? -1 : 1);
                                                            }
                                                            catch (NumberFormatException v31) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                v29 = var18_19;
lbl255:
                                                                // WatermarkWidget sources

                                                                if (v29 != null) break block90;
                                                                if (v22 > 0) break block91;
                                                            }
                                                            catch (NumberFormatException v32) {
                                                                throw new NumberFormatException();
                                                            }
                                                            v22 = (float)true;
                                                            break block90;
                                                        }
                                                        catch (NumberFormatException v33) {
                                                            throw new NumberFormatException();
                                                        }
                                                    }
                                                    v22 = (float)false;
                                                    break block90;
                                                }
                                                v22 = (float)false;
                                            }
                                            if (v22 == false) break block78;
                                            var21_20 = var19_17 + 4.0f;
                                            var22_21 = var19_17 + 4.0f + this.M() - 8.0f;
                                            var23_22 = mouseX;
                                            try {
                                                try {
                                                    v34 = var21_20 == var23_22 ? 0 : (var21_20 < var23_22 ? -1 : 1);
                                                    v35 = var18_19;
                                                    if (a < 0) {
                                                        if (v35 != null) break block92;
                                                        if (v34 > 0) break block93;
                                                    }
                                                    ** GOTO lbl301
                                                }
                                                catch (NumberFormatException v36) {
                                                    throw new NumberFormatException();
                                                }
                                                v34 = var23_22 == var22_21 ? 0 : (var23_22 < var22_21 ? -1 : 1);
                                            }
                                            catch (NumberFormatException v37) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                v35 = var18_19;
lbl301:
                                                // WatermarkWidget sources

                                                if (v35 != null) break block94;
                                                if (v34 > 0) break block95;
                                            }
                                            catch (NumberFormatException v38) {
                                                throw new NumberFormatException();
                                            }
                                            v34 = (float)true;
                                            break block94;
                                        }
                                        catch (NumberFormatException v39) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v34 = (float)false;
                                    break block94;
                                }
                                v34 = (float)false;
                            }
                            try {
                                try {
                                    if (v34 == false) break block78;
                                    v40 = this;
                                    v41 = this.A;
                                    if (var18_19 != null) break block96;
                                }
                                catch (NumberFormatException v42) {
                                    throw new NumberFormatException();
                                }
                                if (v41) break block97;
                            }
                            catch (NumberFormatException v43) {
                                throw new NumberFormatException();
                            }
                            v41 = true;
                            break block96;
                        }
                        v41 = false;
                    }
                    v40.A = v41;
                }
                v15 = this.o;
            }
            if (v15 != null) {
                var23_23 = v15;
                var24_24 = false;
                this.C(var12_11, (short)var13_12, var23_23, var14_13);
            }
            try {
                super.p(var15_14, (char)var16_15, mouseX, (short)var17_16, mouseY, mouseButton);
                v44 = ReflectionInterop.a("A", (long)-3363080522281855943L, (long)var7_7);
                if (a > '\u0000') {
                    if (v44 != null) break block98;
                    v44 = new int[4];
                }
                ReflectionInterop.a("A", (Object)v44, (long)-3320847946917386924L, (long)var7_7);
            }
            catch (NumberFormatException v45) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public void P(int key, long a) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 5[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public void B(char c10, int a10, int a11) {
        block9: {
            AbstractScreen zd2;
            block10: {
                int n10;
                long l10;
                block8: {
                    l10 = (long)a10 << 32 | (long)a11 << 32 >>> 32;
                    CallSite callSite = ReflectionInterop.a("A", (long)-7791279043051875878L, (long)l10);
                    try {
                        try {
                            try {
                                n10 = this.A;
                                if (callSite != null) break block8;
                                if (n10 == 0) break block9;
                            }
                            catch (NumberFormatException numberFormatException) {
                                throw new NumberFormatException();
                            }
                            zd2 = this;
                            if (callSite != null) break block10;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new NumberFormatException();
                        }
                        n10 = zd2.f.length();
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                }
                try {
                    if (n10 >= AbstractScreen.e("w", (int)15434, (long)(0x6A04B98229F81261L ^ l10))) break block9;
                    this.f = this.f + c10;
                    zd2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            zd2.P(0.0f);
        }
    }

    public void h(@NotNull DrawContext context, float x10, float y10, Object component, long a10) {
        Intrinsics.checkNotNullParameter(context, (String)((Object)AbstractScreen.b("t", (int)14743, (long)(0x40BB0E187E30F088L ^ a10))));
    }

    public static void m(int[] nArray) {
        L = nArray;
    }

    public static int[] s() {
        return L;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            AbstractScreen.a = KeyCombiner.a(724329157489202527L, 8413334165385559242L, MethodHandles.lookup().lookupClass()).a(238123602071610L);
                            var25 = AbstractScreen.a ^ 59328900965470L;
                            AbstractScreen.q = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", null, (long)-5113293448111256140L, (long)var25);
                            var16Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var25 >>> 56);
                            for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                            }
                            var16Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var23_3 = new String[12];
                            var21_4 = 0;
                            var20_5 = "<\u00d4\u00f2\u00c5\u0019q\u0092\u0099\u00c1\u00d4i5\u00bb\u00f0\u0019N\u00f8\u00b2}\u00a2\u000f\u0092\u00d1\u00a4\u00f8M\u00c4\u00b6R\u009a6\u0091\u0010\u001d3\u0093\u00ccp\u00be\n\u008f\u0011\u00ebV\u00cc\u0088\u00b1\u009a\u0086 \u0016\u00f5\u0095te\u00c5\n\u00e75\bG\u00ac\u00a2i\u009a\\\u00a0\\\u00e5\u00cf\u000eV\u0014F\u009d7\u0097\u007f\u0081\u009a\u001c\u00db\u0018\u00fbMi\u00de\u00aaf^\u00828j\u00e8X\u00f1\u009fW\u00d4g3\u00f6KQ\u00cc\u00110\u0010#]&m\u00fa\u00d4^\n,\u00c2\u00c0\u0015\u00a2xe\u00a2\u0010:\u00ea(*lGoj{k9\u00aa\u00ed[\u0086J\u0018\u00ba\u0092`\u00e6\u00d1\u00e8\u00ec9\u0083\u00a1Y\u00bb\u009b ,\u0090f\u009c\t\u0097`\u0096G}\u0010\u00dc?#\u00c1\u00ec4\u0001\u0011\u00bf\u00ad\u0082\u00ea\u00d9\u00ae\u00bf\u00a3 \u00af{\u0012\u00f13\u00f7\u0087\u001f\u00d8\u000b\u00f8'\u00a34\u00f1\u001f\u00cfO\u00ef9m\u00ac\u0081\u0001p\u009c\u00c8*\u0086\u00f1\u00d4a\u0010_\u00b0\u0081\\\u009a\u00f70*`\u009f\u00ee\u0093\u001b\u00c6\u000b\u00e2";
                            var22_6 = "<\u00d4\u00f2\u00c5\u0019q\u0092\u0099\u00c1\u00d4i5\u00bb\u00f0\u0019N\u00f8\u00b2}\u00a2\u000f\u0092\u00d1\u00a4\u00f8M\u00c4\u00b6R\u009a6\u0091\u0010\u001d3\u0093\u00ccp\u00be\n\u008f\u0011\u00ebV\u00cc\u0088\u00b1\u009a\u0086 \u0016\u00f5\u0095te\u00c5\n\u00e75\bG\u00ac\u00a2i\u009a\\\u00a0\\\u00e5\u00cf\u000eV\u0014F\u009d7\u0097\u007f\u0081\u009a\u001c\u00db\u0018\u00fbMi\u00de\u00aaf^\u00828j\u00e8X\u00f1\u009fW\u00d4g3\u00f6KQ\u00cc\u00110\u0010#]&m\u00fa\u00d4^\n,\u00c2\u00c0\u0015\u00a2xe\u00a2\u0010:\u00ea(*lGoj{k9\u00aa\u00ed[\u0086J\u0018\u00ba\u0092`\u00e6\u00d1\u00e8\u00ec9\u0083\u00a1Y\u00bb\u009b ,\u0090f\u009c\t\u0097`\u0096G}\u0010\u00dc?#\u00c1\u00ec4\u0001\u0011\u00bf\u00ad\u0082\u00ea\u00d9\u00ae\u00bf\u00a3 \u00af{\u0012\u00f13\u00f7\u0087\u001f\u00d8\u000b\u00f8'\u00a34\u00f1\u001f\u00cfO\u00ef9m\u00ac\u0081\u0001p\u009c\u00c8*\u0086\u00f1\u00d4a\u0010_\u00b0\u0081\\\u009a\u00f70*`\u009f\u00ee\u0093\u001b\u00c6\u000b\u00e2".length();
                            var19_7 = 32;
                            var18_8 = -1;
lbl21:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var18_8;
                                ReflectionUtil156 = var20_5.substring(Internal36, Internal36 + var19_7);
                                EnumHolder136 = -1;
                                break block20;
                                break;
                            }
lbl26:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = AbstractScreen.b(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "\u00b1 mD\u00fa\u0087\u00bd!+\u00f3(B\u0017/O\u0014\u0010\u0014\u00e9\u0000\u001c\u00dac\u008a\u00fdo\u0007\u00aa\u00eee\u00ec\u00b3\u0080";
                                var22_6 = "\u00b1 mD\u00fa\u0087\u00bd!+\u00f3(B\u0017/O\u0014\u0010\u0014\u00e9\u0000\u001c\u00dac\u008a\u00fdo\u0007\u00aa\u00eee\u00ec\u00b3\u0080".length();
                                var19_7 = 16;
                                var18_8 = -1;
lbl35:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var18_8;
                                    ReflectionUtil156 = var20_5.substring(EnumHolder137, EnumHolder137 + var19_7);
                                    EnumHolder136 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl40:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = AbstractScreen.b(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_9 = var16Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
                        switch (EnumHolder136) {
                            default: {
                                ** continue;
                            }
                            ** case 0:
lbl52:
                            // 1 sources

                            ** continue;
                        }
                    }
                    AbstractScreen.m = var23_3;
                    AbstractScreen.p = new String[12];
                    AbstractScreen.y = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var25 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var25 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[9];
                    var8_13 = 0;
                    var9_14 = "\u008b \u00d7k\u009c\u001c\u00b9E\u00dc\u00e1Q\u00f6\u00f5L\u001e\u00f3@G\u00cfz\u0090/\u00a0\u00b3\t\u00c8\u00e6{\u009f\f*U\u00a6\u00a5TI.\u00c0\u009c\\\u00cd4\u001cib\u00bd\u00a6\u00f8\u00fcyoz\u00c7\u00fc\u0010\u00b0";
                    var10_15 = "\u008b \u00d7k\u009c\u001c\u00b9E\u00dc\u00e1Q\u00f6\u00f5L\u001e\u00f3@G\u00cfz\u0090/\u00a0\u00b3\t\u00c8\u00e6{\u009f\f*U\u00a6\u00a5TI.\u00c0\u009c\\\u00cd4\u001cib\u00bd\u00a6\u00f8\u00fcyoz\u00c7\u00fc\u0010\u00b0".length();
                    var7_16 = 0;
                    while (true) {
                        var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                        v10 = var11_12;
                        v11 = var8_13++;
                        v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                        v13 = -1;
                        break block22;
                        break;
                    }
lbl79:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "8\u00f3\u0099\u0012\u00d5Tnh(\rs\u0010TM\u00c5\u00b2";
                        var10_15 = "8\u00f3\u0099\u0012\u00d5Tnh(\rs\u0010TM\u00c5\u00b2".length();
                        var7_16 = 0;
                        while (true) {
                            var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                            v10 = var11_12;
                            v11 = var8_13++;
                            v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[WatermarkWidget] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                            v13 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl92:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_18 = v12;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                v14 = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[WatermarkWidget] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                switch (v13) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl105:
                    // 1 sources

                    ** continue;
                }
            }
            AbstractScreen.w = var11_12;
            AbstractScreen.x = new Integer[9];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var25 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var25 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl119:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = -8103261843086483433L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        AbstractScreen.C = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String b(byte[] byArray) {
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

    private static String b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4676;
        if (p[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])q.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AbstractScreen", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = m[n11].getBytes("ISO-8859-1");
            AbstractScreen.p[n11] = AbstractScreen.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return p[n11];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = AbstractScreen.b(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AbstractScreen" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3CAF;
        if (x[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = w[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])y.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    y.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/AbstractScreen", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            AbstractScreen.x[n11] = n12;
        }
        return x[n11];
    }

    private static int e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = AbstractScreen.e(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/AbstractScreen" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AbstractScreen.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AbstractScreen.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

