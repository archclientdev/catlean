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
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import org.lwjgl.glfw.GLFW;
import su.catlean.ReflectionUtil02;
import su.catlean.GuiComponent;
import su.catlean.ClickGuiState;
import su.catlean.ReflectionUtil12;
import su.catlean.ReflectionUtil21;
import su.catlean.ClickGuiScreen;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.ReflectionInterop;
import su.catlean.ReflectionUtil134;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.LambdaFn29;
import su.catlean.ColorPalette;
import su.catlean.LambdaFn33;
import su.catlean.SettingBase;

public abstract class GuiUtil09
extends GuiComponent {
    @NotNull
    private final SettingBase U;
    @NotNull
    private final ClickGuiState S;
    private boolean P;
    private float j;
    private boolean J;
    @NotNull
    private String L;
    private static int[] l;
    private static final long c;
    private static final String[] g;
    private static final String[] h;
    private static final Map i;
    private static final long[] o;
    private static final Integer[] p;
    private static final Map q;
    private static final long r;

    public GuiUtil09(@NotNull SettingBase setting, long a10) {
        long l10 = a10 = c ^ a10;
        long l11 = l10 ^ 0x73D6C9582AD0L;
        long l12 = l10 ^ 0x365DC9CA40BBL;
        int n10 = (int)(l12 >>> 48);
        int n11 = (int)(l12 << 16 >>> 48);
        int n12 = (int)(l12 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(setting, (String)((Object)GuiUtil09.a("l", (int)11902, (long)(0x404C95BD87CFD72FL ^ a10))));
        super(l11, setting);
        this.U = setting;
        this.H(24.0f);
        this.S = new ClickGuiState(Easing.OUT_QUINT, r, (short)n10, (short)n11, n12);
        this.L = "-";
    }

    @Override
    @NotNull
    public SettingBase t() {
        return this.U;
    }

    public final boolean q() {
        return this.P;
    }

    public final void s(boolean bl2) {
        this.P = bl2;
    }

    public final float b() {
        return this.j;
    }

    public final void R(float f10) {
        this.j = f10;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void v(@NotNull DrawContext context, long a, char a, int mouseX, int mouseY, float factor) {
        block27: {
            block28: {
                block25: {
                    block26: {
                        block24: {
                            block23: {
                                block22: {
                                    EnumHolder135 = var8_7 = a << 16 | (long)a << 48 >>> 48;
                                    Proxy = EnumHolder135 ^ 7012679101613L;
                                    var10_8 = (int)(Proxy >>> 48);
                                    var11_9 = (int)(Proxy << 16 >>> 48);
                                    var12_10 = (int)(Proxy << 32 >>> 32);
                                    var13_11 = EnumHolder135 ^ 101429269061261L;
                                    var15_12 = EnumHolder135 ^ 123959110529096L;
                                    var17_13 = EnumHolder135 ^ 106132313959200L;
                                    ShaderManager = EnumHolder135 ^ 137393315970116L;
                                    var19_14 = (int)(ShaderManager >>> 32);
                                    var20_15 = (int)(ShaderManager << 32 >>> 48);
                                    var21_16 = (int)(ShaderManager << 48 >>> 48);
                                    Internal36 = EnumHolder135 ^ 106158264724385L;
                                    var22_17 = (int)(Internal36 >>> 48);
                                    var23_18 = (int)(Internal36 << 16 >>> 48);
                                    var24_19 = (int)(Internal36 << 32 >>> 32);
                                    var25_20 = EnumHolder135 ^ 74502970893218L;
                                    var27_21 = EnumHolder135 ^ 73241821416434L;
                                    ReflectionUtil156 = EnumHolder135 ^ 85982964460791L;
                                    var29_22 = (int)(ReflectionUtil156 >>> 48);
                                    var30_23 = ReflectionUtil156 << 16 >>> 16;
                                    var32_24 = EnumHolder135 ^ 58070961591727L;
                                    EnumHolder136 = EnumHolder135 ^ 115072240419166L;
                                    var34_25 = (int)(EnumHolder136 >>> 32);
                                    var35_26 = (int)(EnumHolder136 << 32 >>> 56);
                                    var36_27 = (int)(EnumHolder136 << 40 >>> 40);
                                    EnumHolder137 = ReflectionInterop.a("A", (long)-2870053166139515610L, (long)var8_7);
                                    Intrinsics.checkNotNullParameter(context, (String)GuiUtil09.a("l", (int)32343, (long)(1354761711642456676L ^ var8_7)));
                                    ReflectionUtil157 = ReflectionUtil61.K((char)var10_8, (char)var11_9, var12_10);
                                    RenderUtil08 = context.getMatrices();
                                    Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)GuiUtil09.a("l", (int)31551, (long)(7922861879647385358L ^ var8_7)));
                                    LambdaFn10.X(ReflectionUtil157, RenderUtil08, this.t().m(), this.i(), this.R(), ColorPalette.I.M(), false, 0, (int)GuiUtil09.c("b", (int)28380, (long)(2973866201400079324L ^ var8_7)), var17_13, null);
                                    var38_28 = EnumHolder137;
                                    try {
                                        try {
                                            ItemUtil10 = this.S;
                                            v10 = this.P;
                                            if (var38_28 != null) break block22;
                                            if (!v10) {
                                            }
                                            ** GOTO lbl61
                                        }
                                        catch (NumberFormatException v11) {
                                            throw new Exception();
                                        }
                                        v10 = this.a(mouseX, mouseY, var25_20);
                                    }
                                    catch (NumberFormatException v12) {
                                        throw new Exception();
                                    }
                                }
                                try {
                                    if (!v10) break block23;
lbl61:
                                    // WatermarkWidget sources

                                    v13 = 1.0f;
                                    break block24;
                                }
                                catch (NumberFormatException v14) {
                                    throw new Exception();
                                }
                            }
                            v13 = 0.0f;
                        }
                        try {
                            try {
                                try {
                                    try {
                                        ItemUtil10.j(v13, var13_11);
                                        this.j = this.j(this.j, var27_21, this.D(var32_24), 15.0f);
                                        v15 = this.a(mouseX, mouseY, var25_20);
                                        if (var38_28 != null) break block25;
                                        if (v15 == 0) break block26;
                                    }
                                    catch (NumberFormatException v16) {
                                        throw new Exception();
                                    }
                                    v15 = GLFW.glfwGetPlatform();
                                    if (a <= 0L || var38_28 != null) break block25;
                                }
                                catch (NumberFormatException v17) {
                                    throw new Exception();
                                }
                                if (v15 == GuiUtil09.c("b", (int)28388, (long)(6264847472001446890L ^ var8_7))) break block26;
                            }
                            catch (NumberFormatException v18) {
                                throw new Exception();
                            }
                            GLFW.glfwSetCursor((long)Mc.H((short)var22_17, (short)var23_18, var24_19).getWindow().getHandle(), (long)GLFW.glfwCreateStandardCursor((int)GuiUtil09.c("b", (int)21430, (long)(6708061164714512055L ^ var8_7))));
                            ClickGuiScreen.D.k(false);
                        }
                        catch (NumberFormatException v19) {
                            throw new Exception();
                        }
                    }
                    try {
                        v20 = this;
                        v21 = mouseX;
                        if (var38_28 != null) break block27;
                        v15 = (int)v20.i(v21, mouseY, (char)var29_22, var30_23);
                    }
                    catch (NumberFormatException v22) {
                        throw new Exception();
                    }
                }
                try {
                    try {
                        if (a > 0L) {
                            if (v15 == 0) break block28;
                            v15 = GLFW.glfwGetPlatform();
                        }
                        if (v15 == GuiUtil09.c("b", (int)19021, (long)(7709498476793091906L ^ var8_7))) break block28;
                    }
                    catch (NumberFormatException v23) {
                        throw new Exception();
                    }
                    GLFW.glfwSetCursor((long)Mc.H((short)var22_17, (short)var23_18, var24_19).getWindow().getHandle(), (long)GLFW.glfwCreateStandardCursor((int)GuiUtil09.c("b", (int)15095, (long)(3996228890123773951L ^ var8_7))));
                    ClickGuiScreen.D.k(false);
                }
                catch (NumberFormatException v24) {
                    throw new Exception();
                }
            }
            this.f(var19_14, (short)var20_15, context, (short)var21_16);
            this.y(context, var15_12);
            v20 = this;
            v21 = mouseX;
        }
        var37_29 = v21;
        v20.R(var34_25, (byte)var35_26, var37_29, var36_27);
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean a(int var1Fixall, int var2_2, long var3_3) {
        block27: {
            block28: {
                block25: {
                    block24: {
                        block26: {
                            block23: {
                                block21: {
                                    block20: {
                                        block22: {
                                            block19: {
                                                var3_3 = GuiUtil09.c ^ var3_3;
                                                var6_4 = this.i() + (float)WatermarkWidget;
                                                var7_5 = this.i() + this.L() - 9.0f;
                                                var8_6 = var1Fixall;
                                                var5_7 = ReflectionInterop.a("A", (long)7996021668741540858L, (long)var3_3);
                                                try {
                                                    try {
                                                        EnumHolder135 = var6_4 == var8_6 ? 0 : (var6_4 < var8_6 ? -1 : 1);
                                                        if (var5_7 != null) break block19;
                                                        if (EnumHolder135 > 0) break block20;
                                                    }
                                                    catch (NumberFormatException Proxy) {
                                                        throw new Exception();
                                                    }
                                                    EnumHolder135 = var8_6 == var7_5 ? 0 : (var8_6 < var7_5 ? -1 : 1);
                                                }
                                                catch (NumberFormatException ShaderManager) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                try {
                                                    if (var5_7 != null) break block21;
                                                    if (EnumHolder135 > 0) break block22;
                                                }
                                                catch (NumberFormatException Internal36) {
                                                    throw new Exception();
                                                }
                                                EnumHolder135 = (float)true;
                                                break block21;
                                            }
                                            catch (NumberFormatException ReflectionUtil156) {
                                                throw new Exception();
                                            }
                                        }
                                        EnumHolder135 = (float)false;
                                        break block21;
                                    }
                                    EnumHolder135 = (float)false;
                                }
                                if (EnumHolder135 == false) break block28;
                                var6_4 = this.R() + 9.0f;
                                var7_5 = this.R() + 21.0f;
                                var8_6 = var2_2;
                                try {
                                    try {
                                        EnumHolder136 = var6_4 == var8_6 ? 0 : (var6_4 < var8_6 ? -1 : 1);
                                        EnumHolder137 = var5_7;
                                        if (var3_3 > 0L) {
                                            if (EnumHolder137 != null) break block23;
                                            if (EnumHolder136 > 0) break block24;
                                        }
                                        ** GOTO lbl71
                                    }
                                    catch (NumberFormatException ReflectionUtil157) {
                                        throw new Exception();
                                    }
                                    EnumHolder136 = var8_6 == var7_5 ? 0 : (var8_6 < var7_5 ? -1 : 1);
                                }
                                catch (NumberFormatException RenderUtil08) {
                                    throw new Exception();
                                }
                            }
                            try {
                                try {
                                    EnumHolder137 = var5_7;
lbl71:
                                    // WatermarkWidget sources

                                    if (EnumHolder137 != null) break block25;
                                    if (EnumHolder136 > 0) break block26;
                                }
                                catch (NumberFormatException ItemUtil10) {
                                    throw new Exception();
                                }
                                EnumHolder136 = 1;
                                break block25;
                            }
                            catch (NumberFormatException v10) {
                                throw new Exception();
                            }
                        }
                        EnumHolder136 = 0;
                        break block25;
                    }
                    EnumHolder136 = 0;
                }
                try {
                    if (var3_3 < 0L) break block27;
                    if (EnumHolder136 == 0) break block28;
                    EnumHolder136 = 1;
                    break block27;
                }
                catch (NumberFormatException v11) {
                    throw new Exception();
                }
            }
            EnumHolder136 = 0;
        }
        return (boolean)EnumHolder136;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    private final boolean i(int var1Fixall, int var2_2, char var3_3, long var4_4) {
        block35: {
            block36: {
                block33: {
                    block32: {
                        block34: {
                            block31: {
                                block29: {
                                    block28: {
                                        block30: {
                                            block27: {
                                                block26: {
                                                    block24: {
                                                        block25: {
                                                            EnumHolder135 = var6_5 = ((long)var3_3 << 48 | var4_4 << 16 >>> 16) ^ GuiUtil09.c;
                                                            var8_6 = EnumHolder135 ^ 20705639878094L;
                                                            var10_7 = EnumHolder135 ^ 20857512994087L;
                                                            var12_8 = ReflectionInterop.a("A", (long)-6799698050924501841L, (long)var6_5);
                                                            try {
                                                                try {
                                                                    Proxy = ReflectionUtil61.D(var10_7);
                                                                    ShaderManager = this;
                                                                    if (var12_8 != null) break block24;
                                                                    if (!ShaderManager.J) break block25;
                                                                }
                                                                catch (NumberFormatException Internal36) {
                                                                    throw new Exception();
                                                                }
                                                                ReflectionUtil156 = this.L;
                                                                break block26;
                                                            }
                                                            catch (NumberFormatException EnumHolder136) {
                                                                throw new Exception();
                                                            }
                                                        }
                                                        ShaderManager = this.t().B();
                                                    }
                                                    ReflectionUtil156 = ShaderManager.toString();
                                                }
                                                var13_9 = Proxy.e(var8_6, ReflectionUtil156);
                                                var14_10 = this.i() + this.L() - var13_9 - (float)GuiUtil09.c("b", (int)30536, (long)(3308309964850762699L ^ var6_5));
                                                var15_11 = this.i() + this.L() - var13_9 - (float)GuiUtil09.c("b", (int)30536, (long)(3308309964850762699L ^ var6_5)) + var13_9 + 6.0f;
                                                var16_12 = var1Fixall;
                                                try {
                                                    try {
                                                        EnumHolder137 = var14_10 == var16_12 ? 0 : (var14_10 < var16_12 ? -1 : 1);
                                                        ReflectionUtil157 = var12_8;
                                                        if (var4_4 > 0L) {
                                                            if (ReflectionUtil157 != null) break block27;
                                                            if (EnumHolder137 > 0) break block28;
                                                        }
                                                        ** GOTO lbl56
                                                    }
                                                    catch (NumberFormatException RenderUtil08) {
                                                        throw new Exception();
                                                    }
                                                    EnumHolder137 = var16_12 == var15_11 ? 0 : (var16_12 < var15_11 ? -1 : 1);
                                                }
                                                catch (NumberFormatException ItemUtil10) {
                                                    throw new Exception();
                                                }
                                            }
                                            try {
                                                try {
                                                    ReflectionUtil157 = var12_8;
lbl56:
                                                    // WatermarkWidget sources

                                                    if (ReflectionUtil157 != null) break block29;
                                                    if (EnumHolder137 > 0) break block30;
                                                }
                                                catch (NumberFormatException v10) {
                                                    throw new Exception();
                                                }
                                                EnumHolder137 = (float)true;
                                                break block29;
                                            }
                                            catch (NumberFormatException v11) {
                                                throw new Exception();
                                            }
                                        }
                                        EnumHolder137 = (float)false;
                                        break block29;
                                    }
                                    EnumHolder137 = (float)false;
                                }
                                if (EnumHolder137 == false) break block36;
                                var14_10 = this.R() + 1.0f;
                                var15_11 = this.R() + 11.0f;
                                var16_12 = var2_2;
                                try {
                                    try {
                                        v12 = var14_10 == var16_12 ? 0 : (var14_10 < var16_12 ? -1 : 1);
                                        v13 = var12_8;
                                        if (var3_3 >= '\u0000') {
                                            if (v13 != null) break block31;
                                            if (v12 > 0) break block32;
                                        }
                                        ** GOTO lbl102
                                    }
                                    catch (NumberFormatException v14) {
                                        throw new Exception();
                                    }
                                    v12 = var16_12 == var15_11 ? 0 : (var16_12 < var15_11 ? -1 : 1);
                                }
                                catch (NumberFormatException v15) {
                                    throw new Exception();
                                }
                            }
                            try {
                                try {
                                    v13 = var12_8;
lbl102:
                                    // WatermarkWidget sources

                                    if (v13 != null) break block33;
                                    if (v12 > 0) break block34;
                                }
                                catch (NumberFormatException v16) {
                                    throw new Exception();
                                }
                                v12 = 1;
                                break block33;
                            }
                            catch (NumberFormatException v17) {
                                throw new Exception();
                            }
                        }
                        v12 = 0;
                        break block33;
                    }
                    v12 = 0;
                }
                try {
                    if (var4_4 <= 0L) break block35;
                    if (v12 == 0) break block36;
                    v12 = 1;
                    break block35;
                }
                catch (NumberFormatException v18) {
                    throw new Exception();
                }
            }
            v12 = 0;
        }
        return (boolean)v12;
    }

    private final void f(int n10, short s10, DrawContext drawContext, short s11) {
        long l10;
        long l11 = l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)s11 << 48 >>> 48) ^ c;
        long l12 = l11 ^ 0x6E48B070BF37L;
        int n11 = (int)(l12 >>> 32);
        int n12 = (int)(l12 << 32 >>> 48);
        int n13 = (int)(l12 << 48 >>> 48);
        long l13 = l11 ^ 0x8C8ACE22718L;
        Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)GuiUtil09.a("l", (int)19335, (long)(0x3D511CDE39CAAE8DL ^ l10))));
        ReflectionUtil02.M(matrix3x2fStack, this.i(), this.R() + 15.0f, this.L() - 7.0f, 4.0f, WatermarkWidget.0f, n11, WatermarkWidget.0f, 0.0f, (char)n12, 1.0f, ColorPalette.I.U(), ColorPalette.I.V(), 0.0f, 0.0f, (short)n13, 0.0f, (int)GuiUtil09.c("b", (int)24477, (long)(0x2D7D6A4354F6EBAEL ^ l10)), null);
        float f10 = this.i();
        float f11 = this.R() + 15.0f;
        float f12 = (this.L() - 7.0f) * this.j;
        Color color = ColorPalette.I.h();
        Color color2 = ColorPalette.I.h();
        Color color3 = ColorPalette.I.h();
        Matrix3x2fStack matrix3x2fStack2 = drawContext.getMatrices();
        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack2, (String)((Object)GuiUtil09.a("l", (int)31551, (long)(0x6DF3815D04649E34L ^ l10))));
        ReflectionUtil21.m(f10, f11, f12, 4.0f, WatermarkWidget.0f, l13, ColorPalette.I.h(), color, color2, color3, matrix3x2fStack2, 1.0f, ColorPalette.I.V());
        float f13 = this.i() - (float)WatermarkWidget + (this.L() - 11.0f) * this.j;
        float f14 = this.R() + 15.0f - 1.5f;
        Color color4 = ColorPalette.I.h();
        Color color5 = ColorPalette.I.h();
        Color color6 = ColorPalette.I.h();
        Matrix3x2fStack matrix3x2fStack3 = drawContext.getMatrices();
        Intrinsics.checkNotNullExpressionValue(matrix3x2fStack3, (String)((Object)GuiUtil09.a("l", (int)31551, (long)(0x6DF3815D04649E34L ^ l10))));
        ReflectionUtil21.m(f13, f14, 7.0f, 7.0f, WatermarkWidget.5f, l13, ColorPalette.I.h(), color4, color5, color6, matrix3x2fStack3, 1.0f + this.S.a(), ColorPalette.I.V());
    }

    private final void y(DrawContext drawContext, long l10) {
        float f10;
        Color color;
        RenderUtil gk2;
        float f11;
        float f12;
        String string;
        DrawContext drawContext2;
        LambdaFn10 fc2;
        String string2;
        Number number;
        String string3;
        ReflectionUtil134 s22;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        int n10;
        int n11;
        int n12;
        block8: {
            Object object;
            block6: {
                block7: {
                    long l16 = l10 = c ^ l10;
                    long l17 = l16 ^ 0x62009505B33BL;
                    n12 = (int)(l17 >>> 32);
                    n11 = (int)(l17 << 32 >>> 48);
                    n10 = (int)(l17 << 48 >>> 48);
                    l15 = l16 ^ 0x24A7F473109AL;
                    l14 = l16 ^ 0x7D371FC53089L;
                    l13 = l16 ^ 0x1B54B6E06FDBL;
                    l12 = l16 ^ 0x2C5AEAFD1171L;
                    l11 = l16 ^ 0x2C7646157998L;
                    CallSite callSite = ReflectionInterop.a("A", (long)-207833913525471216L, (long)l10);
                    try {
                        try {
                            s22 = ReflectionUtil134.T;
                            string3 = this.t().M();
                            number = (Number)this.t().B();
                            object = this;
                            if (callSite != null) break block6;
                            if (!((GuiUtil09)object).J) break block7;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw new Exception();
                        }
                        string2 = this.L;
                        break block8;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                }
                object = this.t().B();
            }
            string2 = object.toString();
        }
        String string4 = s22.e(string3, number, l15, string2);
        float f13 = ReflectionUtil61.D(l11).e(l12, string4);
        try {
            Matrix3x2fStack matrix3x2fStack = drawContext.getMatrices();
            Intrinsics.checkNotNullExpressionValue(matrix3x2fStack, (String)((Object)GuiUtil09.a("l", (int)31551, (long)(0x6DF38D1521119238L ^ l10))));
            ReflectionUtil02.M(matrix3x2fStack, this.i() + this.L() - f13 - (float)GuiUtil09.c("b", (int)30536, (long)(0x2DE944EC8762CF74L ^ l10)), this.R() + 1.0f, f13 + 6.0f, 10.0f, 3.0f, n12, WatermarkWidget.0f, 0.0f, (char)n11, 1.0f, ColorPalette.I.U(), ColorPalette.I.V(), 0.0f, 0.0f, (short)n10, 0.0f, (int)GuiUtil09.c("b", (int)369, (long)(0x44E83145CAC9394CL ^ l10)), null);
            fc2 = ReflectionUtil61.D(l11);
            drawContext2 = drawContext;
            string = string4;
            f12 = this.i() + this.L() - (float)GuiUtil09.c("b", (int)15308, (long)(0x6DDDD8ADF62283F7L ^ l10)) - f13;
            f11 = this.R() + 0.5f;
            gk2 = RenderUtil.E;
            color = ColorPalette.I.M();
            f10 = this.J ? (float)Math.sin((double)System.currentTimeMillis() / 50.0) + 0.5f : 1.0f;
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        Color color2 = gk2.e(l13, color, f10);
        float f14 = f11;
        float f15 = f12;
        String string5 = string;
        DrawContext drawContext3 = drawContext2;
        fc2.o(l14, drawContext3, string5, f15, f14, color2);
    }

    public abstract void R(int var1, byte var2, int var3, int var4);

    public abstract float D(long var1);

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void d(double mouseX, double mouseY, long a, int button) {
        block40: {
            block41: {
                block42: {
                    block38: {
                        block37: {
                            block39: {
                                block36: {
                                    block34: {
                                        block33: {
                                            block35: {
                                                block32: {
                                                    block30: {
                                                        block31: {
                                                            EnumHolder135 = a;
                                                            var8_5 = EnumHolder135 ^ 138870592135520L;
                                                            var10_6 = EnumHolder135 ^ 57342250727045L;
                                                            var12_7 = EnumHolder135 ^ 138959249738121L;
                                                            var15_8 = ReflectionUtil61.D(var12_7).e(var8_5, this.t().B().toString());
                                                            var14_9 = ReflectionInterop.a("A", (long)-8282979259649783807L, (long)a);
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            Proxy = button;
                                                                            if (var14_9 != null) break block30;
                                                                            if (Proxy != 0) break block31;
                                                                        }
                                                                        catch (NumberFormatException ShaderManager) {
                                                                            throw new Exception();
                                                                        }
                                                                        Proxy = (int)this.a((int)mouseX, (int)mouseY, var10_6);
                                                                        if (var14_9 != null) break block30;
                                                                    }
                                                                    catch (NumberFormatException Internal36) {
                                                                        throw new Exception();
                                                                    }
                                                                    if (Proxy == 0) break block31;
                                                                }
                                                                catch (NumberFormatException ReflectionUtil156) {
                                                                    throw new Exception();
                                                                }
                                                                this.P = true;
                                                            }
                                                            catch (NumberFormatException EnumHolder136) {
                                                                throw new Exception();
                                                            }
                                                        }
                                                        Proxy = button;
                                                    }
                                                    if (Proxy != 0) break block40;
                                                    var16_10 = this.i() + this.L() - var15_8 - (float)GuiUtil09.c("b", (int)5360, (long)(257759163497962715L ^ a));
                                                    try {
                                                        try {
                                                            cfr_temp_0 = mouseX - (double)(this.i() + this.L() - 7.0f);
                                                            EnumHolder137 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                            ReflectionUtil157 = var14_9;
                                                            if (a >= 0L) {
                                                                if (ReflectionUtil157 != null) break block32;
                                                                if (EnumHolder137 > 0) break block33;
                                                            }
                                                            ** GOTO lbl70
                                                        }
                                                        catch (NumberFormatException RenderUtil08) {
                                                            throw new Exception();
                                                        }
                                                        cfr_tempFixall = (double)var16_10 - mouseX;
                                                        EnumHolder137 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException ItemUtil10) {
                                                        throw new Exception();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        ReflectionUtil157 = var14_9;
lbl70:
                                                        // WatermarkWidget sources

                                                        if (ReflectionUtil157 != null) break block34;
                                                        if (EnumHolder137 > 0) break block35;
                                                    }
                                                    catch (NumberFormatException v10) {
                                                        throw new Exception();
                                                    }
                                                    EnumHolder137 = (double)true;
                                                    break block34;
                                                }
                                                catch (NumberFormatException v11) {
                                                    throw new Exception();
                                                }
                                            }
                                            EnumHolder137 = (double)false;
                                            break block34;
                                        }
                                        EnumHolder137 = (double)false;
                                    }
                                    if (EnumHolder137 == false) break block40;
                                    var16_10 = this.R() + 1.0f;
                                    try {
                                        try {
                                            cfr_temp_2 = mouseY - (double)(this.R() + 11.0f);
                                            v12 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                            v13 = var14_9;
                                            if (a > 0L) {
                                                if (v13 != null) break block36;
                                                if (v12 > 0) break block37;
                                            }
                                            ** GOTO lbl116
                                        }
                                        catch (NumberFormatException v14) {
                                            throw new Exception();
                                        }
                                        cfr_temp_3 = (double)var16_10 - mouseY;
                                        v12 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                    }
                                    catch (NumberFormatException v15) {
                                        throw new Exception();
                                    }
                                }
                                try {
                                    try {
                                        v13 = var14_9;
lbl116:
                                        // WatermarkWidget sources

                                        if (v13 != null) break block38;
                                        if (v12 > 0) break block39;
                                    }
                                    catch (NumberFormatException v16) {
                                        throw new Exception();
                                    }
                                    v12 = (double)true;
                                    break block38;
                                }
                                catch (NumberFormatException v17) {
                                    throw new Exception();
                                }
                            }
                            v12 = (double)false;
                            break block38;
                        }
                        v12 = (double)false;
                    }
                    try {
                        try {
                            if (v12 == false) break block40;
                            v18 = this;
                            v19 = this.J;
                            if (var14_9 != null) break block41;
                        }
                        catch (NumberFormatException v20) {
                            throw new Exception();
                        }
                        if (v19) break block42;
                    }
                    catch (NumberFormatException v21) {
                        throw new Exception();
                    }
                    v19 = true;
                    break block41;
                }
                v19 = false;
            }
            v18.J = v19;
            this.L = this.t().B().toString();
        }
    }

    @Override
    public void x(double mouseX, double mouseY, int button) {
        this.P = false;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void Z(long a, int key) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [6[CASE]], but top level block is 3[TRYBLOCK]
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
    public void G(long a10, char c10) {
        block5: {
            block4: {
                CallSite callSite = ReflectionInterop.a("A", (long)7748041593640611467L, (long)a10);
                try {
                    GuiUtil09 az2;
                    try {
                        az2 = this;
                        if (callSite != null) break block4;
                        if (!az2.J) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    az2 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            az2.L = this.L + c10;
        }
    }

    @Override
    public boolean i(int a10, int a11, int a12, double mouseX, double mouseY, double verticalAmount) {
        boolean bl2;
        block5: {
            block6: {
                long l10;
                long l11 = l10 = (long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48;
                long l12 = l11 ^ 0x29D4016AC01AL;
                long l13 = l11 ^ 0x2860D2E955C9L;
                CallSite callSite = ReflectionInterop.a("A", (long)8904724550171983518L, (long)l10);
                try {
                    try {
                        bl2 = this.a((int)mouseX, (int)mouseY, l12);
                        if (callSite != null) break block5;
                        if (bl2) {
                        }
                        break block6;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new Exception();
                    }
                    this.t().v(this.T(l13, (Number)this.t().B(), (int)verticalAmount));
                    return true;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new Exception();
                }
            }
            bl2 = false;
        }
        return bl2;
    }

    @NotNull
    public final IntRange U(long l10) {
        l10 = c ^ l10;
        SettingBase zf2 = this.t();
        Intrinsics.checkNotNull(zf2, (String)((Object)GuiUtil09.a("l", (int)224, (long)(0x69BA24579549F358L ^ l10))));
        return ((LambdaFn29)zf2).N();
    }

    @NotNull
    public final ClosedFloatingPointRange T(int n10, short s10, char c10) {
        long l10 = ((long)n10 << 32 | (long)s10 << 48 >>> 32 | (long)c10 << 48 >>> 48) ^ c;
        SettingBase zf2 = this.t();
        Intrinsics.checkNotNull(zf2, (String)((Object)GuiUtil09.a("l", (int)25374, (long)(0x76D35BE0817C507AL ^ l10))));
        return ((LambdaFn33)zf2).i();
    }

    @NotNull
    public abstract Number z(@NotNull String var1, int var2, byte var3, int var4);

    @NotNull
    public abstract Number T(long var1, @NotNull Number var3, int var4);

    private final float j(float f10, long l10, float f11, float f12) {
        float f13;
        l10 = c ^ l10;
        try {
            f13 = ReflectionUtil12.a.z() > 5 ? 1.0f / (float)ReflectionUtil12.a.z() : 0.016f;
        }
        catch (NumberFormatException numberFormatException) {
            throw new Exception();
        }
        float f14 = Math.clamp(f13 * f12, 0.0f, 1.0f);
        return (1.0f - f14) * f10 + f14 * f11;
    }

    @Override
    public void e() {
        this.P = false;
        this.J = false;
    }

    public static void X(int[] nArray) {
        l = nArray;
    }

    public static int[] W() {
        return l;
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
                            GuiUtil09.c = KeyCombiner.a(-8885846978867205548L, 6840427740550053702L, MethodHandles.lookup().lookupClass()).a(25955298950401L);
                            var25 = GuiUtil09.c ^ 49431557504007L;
                            GuiUtil09.i = new HashMap<K, V>(13);
                            ReflectionInterop.a("A", null, (long)2890909282088701224L, (long)var25);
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
                            var23_3 = new String[6];
                            var21_4 = 0;
                            var20_5 = "<\u00d7\u009d\u00b3\u00e9\u00cfhF\u00ad\u008e\u00c1\\\u00a9)\u0082 O\u00ce\u001f\u009a\\\u00028\u00cbO\u0019m \u0080\u0084\u00db\u0098 \u000e58\u00f4s\u008dyL+\u0095\u00fb\u00ac\u00f6\u00fb&\u00b7+\u00c4tz!\u00d4\u00b5\u00e8F\u00fd~\u00c1\u00f5=\u0005\u00b5\u0080{\u00cd1xA\u0099\u00ef[~\u00ae\u0099\u00b0\u0089\XCarry\u0001\u001b~:\u0081\u00a7,\u00f73\u00aa\u00c4Z\u0095\u00d1\u00a9d\u00ea\u00f9\u0017\u0083\u0087V\u00c7C\u00e9\u00e9.\u00bbyv\u00bcr\u00bf\u00b5\u00e8RU\u009e\u009c\u00a9\u001f\u0089]T\u0001I{TM\u00b6$v\u008e\u00d2C\u0084\u00d3|\u0088\u00d0%\u00c2\u001f\u00a2\u00c6n\u001e\u0016P\u009e\u0095\\(\u00e2B\u00d1\u00861\u008f\u00ab\u009d\u00b3\u00b6\u00e6\u0094~\u00cd\u00ca\u0087\u001cu0x\u001eJn\u00c3\u0088x{\u0084\u00144-\u001c\u00b3I\u00870\u00f9;\u00ab1\u0010\u00dfA\u00c7\u0084|\u00cap\u00b9X\u0007\u0011\u00e7j\u0019QU";
                            var22_6 = "<\u00d7\u009d\u00b3\u00e9\u00cfhF\u00ad\u008e\u00c1\\\u00a9)\u0082 O\u00ce\u001f\u009a\\\u00028\u00cbO\u0019m \u0080\u0084\u00db\u0098 \u000e58\u00f4s\u008dyL+\u0095\u00fb\u00ac\u00f6\u00fb&\u00b7+\u00c4tz!\u00d4\u00b5\u00e8F\u00fd~\u00c1\u00f5=\u0005\u00b5\u0080{\u00cd1xA\u0099\u00ef[~\u00ae\u0099\u00b0\u0089\XCarry\u0001\u001b~:\u0081\u00a7,\u00f73\u00aa\u00c4Z\u0095\u00d1\u00a9d\u00ea\u00f9\u0017\u0083\u0087V\u00c7C\u00e9\u00e9.\u00bbyv\u00bcr\u00bf\u00b5\u00e8RU\u009e\u009c\u00a9\u001f\u0089]T\u0001I{TM\u00b6$v\u008e\u00d2C\u0084\u00d3|\u0088\u00d0%\u00c2\u001f\u00a2\u00c6n\u001e\u0016P\u009e\u0095\\(\u00e2B\u00d1\u00861\u008f\u00ab\u009d\u00b3\u00b6\u00e6\u0094~\u00cd\u00ca\u0087\u001cu0x\u001eJn\u00c3\u0088x{\u0084\u00144-\u001c\u00b3I\u00870\u00f9;\u00ab1\u0010\u00dfA\u00c7\u0084|\u00cap\u00b9X\u0007\u0011\u00e7j\u0019QU".length();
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
                                var23_3[var21_4++] = GuiUtil09.b(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "\u00a2\u0017;\u00e4\u0095\u00e1K n|E.\u00a9\u00aaG\u00df\u0088Q\u00a8g\u000b\u00dd\u00e2\u00e7DX\u00be\u00f8\u009f\u0094\u00df\u00f5lY\u0086\u0004\u0010\u00af\u00c3\u001e\u00cb\u00c0\u00b1\u00f1\u00adx\u00edB\u00a0\u009a\u0089\u00a6\u00cattI\u0018\nc0\u00fe\u0004}V\u00fc\u0089.\u00c9\u00a54|1\u0016\u008dy\u00af%D\u009d\u0088b\u00a7\"\u0000}y\u00ba\u00e4g\u0088K\\&WB\u00d3\u00b5S`*S\u00f4\u00e1\u001fs\u00b09\u00c6\u0018Y\"\u0007\u008aP\u0006l\u00a0\u00ad\u009e\u0095\u00ea\"@\u0092wK\u000e\u00ba&\u0082\u00e2\u008d7\u0011B\u00a1n\u00cbJ\u0002G*\u00ce\u00ces\u00e0D\u00d6\u00df\u00cfU\u000f\u0084";
                                var22_6 = "\u00a2\u0017;\u00e4\u0095\u00e1K n|E.\u00a9\u00aaG\u00df\u0088Q\u00a8g\u000b\u00dd\u00e2\u00e7DX\u00be\u00f8\u009f\u0094\u00df\u00f5lY\u0086\u0004\u0010\u00af\u00c3\u001e\u00cb\u00c0\u00b1\u00f1\u00adx\u00edB\u00a0\u009a\u0089\u00a6\u00cattI\u0018\nc0\u00fe\u0004}V\u00fc\u0089.\u00c9\u00a54|1\u0016\u008dy\u00af%D\u009d\u0088b\u00a7\"\u0000}y\u00ba\u00e4g\u0088K\\&WB\u00d3\u00b5S`*S\u00f4\u00e1\u001fs\u00b09\u00c6\u0018Y\"\u0007\u008aP\u0006l\u00a0\u00ad\u009e\u0095\u00ea\"@\u0092wK\u000e\u00ba&\u0082\u00e2\u008d7\u0011B\u00a1n\u00cbJ\u0002G*\u00ce\u00ces\u00e0D\u00d6\u00df\u00cfU\u000f\u0084".length();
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
                                var23_3[var21_4++] = GuiUtil09.b(var24_9).intern();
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
                    GuiUtil09.g = var23_3;
                    GuiUtil09.h = new String[6];
                    GuiUtil09.q = new HashMap<K, V>(13);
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
                    var11_12 = new long[10];
                    var8_13 = 0;
                    var9_14 = "\u00e0\u00cf9\r\u00c9\u0085?W1\u00ff\u00fe\u00e5\u0004RWP\u00c1i\u00b2n\u00f4\u000f\u00d0k\u00f3\u0011\u00db\u00c7\u0002C\u00ba\u0000\t\u0006\u009ci\u00e1\u00d5\n\u00a3\u00c4\u00ad\u00a1s\u008d`\u0086\u00e5\u00ad5\u0001\u0010=~\u0013\u00ab\u00e6%\u00f55)\u0013\u00a4^";
                    var10_15 = "\u00e0\u00cf9\r\u00c9\u0085?W1\u00ff\u00fe\u00e5\u0004RWP\u00c1i\u00b2n\u00f4\u000f\u00d0k\u00f3\u0011\u00db\u00c7\u0002C\u00ba\u0000\t\u0006\u009ci\u00e1\u00d5\n\u00a3\u00c4\u00ad\u00a1s\u008d`\u0086\u00e5\u00ad5\u0001\u0010=~\u0013\u00ab\u00e6%\u00f55)\u0013\u00a4^".length();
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
                        var9_14 = "9\u00d2\u007f\u0006\u00bf\u00a1\u00cb\u00f6h\u0099\u0080\u00e8\u00e4\u00db\u00e3\u0007";
                        var10_15 = "9\u00d2\u007f\u0006\u00bf\u00a1\u00cb\u00f6h\u0099\u0080\u00e8\u00e4\u00db\u00e3\u0007".length();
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
            GuiUtil09.o = var11_12;
            GuiUtil09.p = new Integer[10];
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
        var2_22 = 3463797459148253797L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        GuiUtil09.r = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
    }

    private static Exception a(Exception exception) {
        return exception;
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

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1548;
        if (h[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil09", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l10 >>> 56);
            for (int i10 = 1; i10 < 8; ++i10) {
                byArray[i10] = (byte)(l10 << i10 * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
            byte[] byArray2 = g[n11].getBytes("ISO-8859-1");
            GuiUtil09.h[n11] = GuiUtil09.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil09.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil09" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x4471;
        if (p[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = o[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])q.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    q.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil09", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil09.p[n11] = n12;
        }
        return p[n11];
    }

    private static int c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil09.c(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/GuiUtil09" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil09.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil09.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

