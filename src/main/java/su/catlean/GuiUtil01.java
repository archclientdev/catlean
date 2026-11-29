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
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;
import su.catlean.ReflectionUtil02;
import su.catlean.GuiComponent;
import su.catlean.ClickGuiState;
import su.catlean.ClickGuiScreen;
import su.catlean.LambdaFn10;
import su.catlean.ReflectionUtil61;
import su.catlean.RenderUtil;
import su.catlean.KeyCombiner;
import su.catlean.Rectangle;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;

public final class GuiUtil01
extends GuiComponent {
    @NotNull
    private final SettingBase z;
    @NotNull
    private final ClickGuiState a;
    private boolean k;
    private static final long c;
    private static final String[] g;
    private static final String[] h;
    private static final Map i;
    private static final long[] j;
    private static final Integer[] l;
    private static final Map m;
    private static final long[] n;
    private static final Long[] o;
    private static final Map p;

    public GuiUtil01(int a10, @NotNull SettingBase setting, int a11, int a12) {
        long l10;
        long l11 = l10 = ((long)a10 << 32 | (long)a11 << 48 >>> 32 | (long)a12 << 48 >>> 48) ^ c;
        long l12 = l11 ^ 0x64682364CF1EL;
        long l13 = l11 ^ 0x21E323F6A575L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(setting, (String)((Object)GuiUtil01.a("c", (int)9229, (long)(0x209B71433B849FFCL ^ l10))));
        super(l12, setting);
        this.z = setting;
        this.a = new ClickGuiState(Easing.OUT_QUINT, (long)GuiUtil01.c("v", (int)29075, (long)(0x1F799FE0704F3BA6L ^ l10)), (short)n10, (short)n11, n12);
    }

    @Override
    @NotNull
    public SettingBase t() {
        return this.z;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void v(@NotNull DrawContext context, long a, char a, int mouseX, int mouseY, float factor) {
        block86: {
            block85: {
                block83: {
                    block82: {
                        block84: {
                            block81: {
                                block79: {
                                    block78: {
                                        block80: {
                                            block77: {
                                                block75: {
                                                    block76: {
                                                        block88: {
                                                            block87: {
                                                                block73: {
                                                                    block72: {
                                                                        block70: {
                                                                            block69: {
                                                                                block71: {
                                                                                    block68: {
                                                                                        block66: {
                                                                                            block65: {
                                                                                                block67: {
                                                                                                    block64: {
                                                                                                        block63: {
                                                                                                            block62: {
                                                                                                                block61: {
                                                                                                                    EnumHolder135 = var8_7 = a << 16 | (long)a << 48 >>> 48;
                                                                                                                    Proxy = EnumHolder135 ^ 7012679101613L;
                                                                                                                    var10_8 = (int)(Proxy >>> 48);
                                                                                                                    var11_9 = (int)(Proxy << 16 >>> 48);
                                                                                                                    var12_10 = (int)(Proxy << 32 >>> 32);
                                                                                                                    var13_11 = EnumHolder135 ^ 101429269061261L;
                                                                                                                    var15_12 = EnumHolder135 ^ 121244252992344L;
                                                                                                                    var17_13 = EnumHolder135 ^ 13629749432175L;
                                                                                                                    ShaderManager = EnumHolder135 ^ 79107673658893L;
                                                                                                                    var19_14 = (int)(ShaderManager >>> 32);
                                                                                                                    var20_15 = (int)(ShaderManager << 32 >>> 48);
                                                                                                                    var21_16 = (int)(ShaderManager << 48 >>> 48);
                                                                                                                    var22_17 = EnumHolder135 ^ 106132313959200L;
                                                                                                                    var24_18 = EnumHolder135 ^ 90179089267587L;
                                                                                                                    var26_19 = EnumHolder135 ^ 97604105475519L;
                                                                                                                    Internal36 = EnumHolder135 ^ 106158264724385L;
                                                                                                                    var28_20 = (int)(Internal36 >>> 48);
                                                                                                                    var29_21 = (int)(Internal36 << 16 >>> 48);
                                                                                                                    var30_22 = (int)(Internal36 << 32 >>> 32);
                                                                                                                    var31_23 = EnumHolder135 ^ 10620635264071L;
                                                                                                                    ReflectionUtil156 = ReflectionInterop.a("A", (long)-2870053166139515610L, (long)var8_7);
                                                                                                                    Intrinsics.checkNotNullParameter(context, (String)GuiUtil01.a("c", (int)12831, (long)(1504322857352059207L ^ var8_7)));
                                                                                                                    var33_24 = ReflectionUtil156;
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            EnumHolder136 = this.k;
                                                                                                                            if (var33_24 != null) break block61;
                                                                                                                            if (EnumHolder136 == 0) break block62;
                                                                                                                        }
                                                                                                                        catch (NumberFormatException EnumHolder137) {
                                                                                                                            throw new NumberFormatException();
                                                                                                                        }
                                                                                                                        cfr_temp_0 = System.currentTimeMillis() % (long)GuiUtil01.b("o", (int)29607, (long)(593909666293848755L ^ var8_7)) - GuiUtil01.c("v", (int)28149, (long)(5894144948078540650L ^ var8_7));
                                                                                                                        EnumHolder136 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                                                                                                                    }
                                                                                                                    catch (NumberFormatException ReflectionUtil157) {
                                                                                                                        throw new NumberFormatException();
                                                                                                                    }
                                                                                                                }
                                                                                                                try {
                                                                                                                    if (EnumHolder136 <= 0) break block62;
                                                                                                                    RenderUtil08 = "|";
                                                                                                                    break block63;
                                                                                                                }
                                                                                                                catch (NumberFormatException ItemUtil10) {
                                                                                                                    throw new NumberFormatException();
                                                                                                                }
                                                                                                            }
                                                                                                            RenderUtil08 = "";
                                                                                                        }
                                                                                                        var34_25 = RenderUtil08;
                                                                                                        var35_26 = ReflectionUtil61.K((char)var10_8, (char)var11_9, var12_10).e(var31_23, this.t().m()) + 6.0f;
                                                                                                        v10 = ReflectionUtil61.K((char)var10_8, (char)var11_9, var12_10);
                                                                                                        v11 = context.getMatrices();
                                                                                                        Intrinsics.checkNotNullExpressionValue(v11, (String)GuiUtil01.a("c", (int)2021, (long)(1673554154568936638L ^ var8_7)));
                                                                                                        LambdaFn10.X(v10, v11, this.t().m(), this.i() - 1.0f, this.R() - 1.0f, ColorPalette.I.M(), false, 0, (int)GuiUtil01.b("o", (int)30684, (long)(8158425071347474122L ^ var8_7)), var22_17, null);
                                                                                                        var36_27 = this.i() + var35_26;
                                                                                                        var37_28 = this.i() + var35_26 + this.L() - 7.0f - var35_26;
                                                                                                        var38_29 = mouseX;
                                                                                                        try {
                                                                                                            try {
                                                                                                                v12 = var36_27 == var38_29 ? 0 : (var36_27 < var38_29 ? -1 : 1);
                                                                                                                v13 = var33_24;
                                                                                                                if (a >= '\u0000') {
                                                                                                                    if (v13 != null) break block64;
                                                                                                                    if (v12 > 0) break block65;
                                                                                                                }
                                                                                                                ** GOTO lbl90
                                                                                                            }
                                                                                                            catch (NumberFormatException v14) {
                                                                                                                throw new NumberFormatException();
                                                                                                            }
                                                                                                            v12 = var38_29 == var37_28 ? 0 : (var38_29 < var37_28 ? -1 : 1);
                                                                                                        }
                                                                                                        catch (NumberFormatException v15) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            v13 = var33_24;
lbl90:
                                                                                                            // WatermarkWidget sources

                                                                                                            if (v13 != null) break block66;
                                                                                                            if (v12 > 0) break block67;
                                                                                                        }
                                                                                                        catch (NumberFormatException v16) {
                                                                                                            throw new NumberFormatException();
                                                                                                        }
                                                                                                        v12 = (float)true;
                                                                                                        break block66;
                                                                                                    }
                                                                                                    catch (NumberFormatException v17) {
                                                                                                        throw new NumberFormatException();
                                                                                                    }
                                                                                                }
                                                                                                v12 = (float)false;
                                                                                                break block66;
                                                                                            }
                                                                                            v12 = (float)false;
                                                                                        }
                                                                                        if (v12 == false) break block72;
                                                                                        var36_27 = this.R();
                                                                                        var37_28 = this.R() + 12.0f;
                                                                                        var38_29 = mouseY;
                                                                                        try {
                                                                                            try {
                                                                                                v18 = var36_27 == var38_29 ? 0 : (var36_27 < var38_29 ? -1 : 1);
                                                                                                v19 = var33_24;
                                                                                                if (a > '\u0000') {
                                                                                                    if (v19 != null) break block68;
                                                                                                    if (v18 > 0) break block69;
                                                                                                }
                                                                                                ** GOTO lbl136
                                                                                            }
                                                                                            catch (NumberFormatException v20) {
                                                                                                throw new NumberFormatException();
                                                                                            }
                                                                                            v18 = var38_29 == var37_28 ? 0 : (var38_29 < var37_28 ? -1 : 1);
                                                                                        }
                                                                                        catch (NumberFormatException v21) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            v19 = var33_24;
lbl136:
                                                                                            // WatermarkWidget sources

                                                                                            if (v19 != null) break block70;
                                                                                            if (v18 > 0) break block71;
                                                                                        }
                                                                                        catch (NumberFormatException v22) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        v18 = (float)true;
                                                                                        break block70;
                                                                                    }
                                                                                    catch (NumberFormatException v23) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                v18 = (float)false;
                                                                                break block70;
                                                                            }
                                                                            v18 = (float)false;
                                                                        }
                                                                        try {
                                                                            if (v18 == false) break block72;
                                                                            v24 = 1.0f;
                                                                            break block73;
                                                                        }
                                                                        catch (NumberFormatException v25) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                    }
                                                                    v24 = 0.0f;
                                                                }
                                                                this.a.j(v24, var13_11);
                                                                v26 = context.getMatrices();
                                                                Intrinsics.checkNotNullExpressionValue(v26, (String)GuiUtil01.a("c", (int)19609, (long)(6117605469433833408L ^ var8_7)));
                                                                ReflectionUtil02.M(v26, this.i() + var35_26, this.R(), this.L() - 7.0f - var35_26, 12.0f, 3.0f, var19_14, WatermarkWidget.5f + this.IndyBootstrap.a(), 0.0f, (char)var20_15, 1.0f, ColorPalette.I.U(), ColorPalette.I.V(), 0.0f, 0.0f, (short)var21_16, 0.0f, (int)GuiUtil01.b("o", (int)23416, (long)(2016043578832892525L ^ var8_7)), null);
                                                                RenderUtil.E.h(context, var17_13, new Rectangle(this.i() + var35_26 + 1.0f, this.R(), this.i() + this.L() - 9.0f, this.R() + 12.0f));
                                                                v27 = ReflectionUtil61.X(var15_12);
                                                                v28 = var33_24;
                                                                if (a <= 0L) break block87;
                                                                if (v28 != null) break block88;
                                                                v28 = this.t().B();
                                                            }
                                                            var36_27 = v27.e(var31_23, (String)v28) + WatermarkWidget.0f;
                                                            try {
                                                                block74: {
                                                                    try {
                                                                        if (a > '\u0000') {
                                                                            if (!(var36_27 < this.L() - var36_27)) break block74;
                                                                            ReflectionUtil61.X(var15_12).o(var26_19, context, this.t().B() + var34_25, this.i() + var35_26 + 3.0f, this.R() + 1.0f, ColorPalette.I.M());
                                                                        }
                                                                        if (a <= '\u0000') break block75;
                                                                        if (var33_24 == null) break block76;
                                                                    }
                                                                    catch (NumberFormatException v29) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                v27 = ReflectionUtil61.X(var15_12);
                                                            }
                                                            catch (NumberFormatException v30) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        v27.o(var26_19, context, this.t().B() + var34_25, this.i() + this.L() - 10.0f - var36_27, this.R() + 1.0f, ColorPalette.I.M());
                                                    }
                                                    var37_28 = this.i() + var35_26;
                                                    var38_29 = this.i() + var35_26 + this.L() - 7.0f - var35_26;
                                                }
                                                var39_30 = mouseX;
                                                try {
                                                    try {
                                                        v31 = var37_28 == var39_30 ? 0 : (var37_28 < var39_30 ? -1 : 1);
                                                        v32 = var33_24;
                                                        if (a > 0L) {
                                                            if (v32 != null) break block77;
                                                            if (v31 > 0) break block78;
                                                        }
                                                        ** GOTO lbl229
                                                    }
                                                    catch (NumberFormatException v33) {
                                                        throw new NumberFormatException();
                                                    }
                                                    v31 = var39_30 == var38_29 ? 0 : (var39_30 < var38_29 ? -1 : 1);
                                                }
                                                catch (NumberFormatException v34) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            try {
                                                try {
                                                    v32 = var33_24;
lbl229:
                                                    // WatermarkWidget sources

                                                    if (v32 != null) break block79;
                                                    if (v31 > 0) break block80;
                                                }
                                                catch (NumberFormatException v35) {
                                                    throw new NumberFormatException();
                                                }
                                                v31 = (float)true;
                                                break block79;
                                            }
                                            catch (NumberFormatException v36) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        v31 = (float)false;
                                        break block79;
                                    }
                                    v31 = (float)false;
                                }
                                if (v31 == false) break block85;
                                var37_28 = this.R();
                                var38_29 = this.R() + 12.0f;
                                var39_30 = mouseY;
                                try {
                                    try {
                                        v37 = var37_28 == var39_30 ? 0 : (var37_28 < var39_30 ? -1 : 1);
                                        v38 = var33_24;
                                        if (a > '\u0000') {
                                            if (v38 != null) break block81;
                                            if (v37 > 0) break block82;
                                        }
                                        ** GOTO lbl275
                                    }
                                    catch (NumberFormatException v39) {
                                        throw new NumberFormatException();
                                    }
                                    v37 = var39_30 == var38_29 ? 0 : (var39_30 < var38_29 ? -1 : 1);
                                }
                                catch (NumberFormatException v40) {
                                    throw new NumberFormatException();
                                }
                            }
                            try {
                                try {
                                    v38 = var33_24;
lbl275:
                                    // WatermarkWidget sources

                                    if (v38 != null) break block83;
                                    if (v37 > 0) break block84;
                                }
                                catch (NumberFormatException v41) {
                                    throw new NumberFormatException();
                                }
                                v37 = (float)true;
                                break block83;
                            }
                            catch (NumberFormatException v42) {
                                throw new NumberFormatException();
                            }
                        }
                        v37 = (float)false;
                        break block83;
                    }
                    v37 = (float)false;
                }
                try {
                    try {
                        if (a > '\u0000') {
                            if (v37 == false) break block85;
                            v37 = GLFW.glfwGetPlatform();
                        }
                        if (v37 == GuiUtil01.b("o", (int)4071, (long)(366276705736877808L ^ var8_7))) break block85;
                    }
                    catch (NumberFormatException v43) {
                        throw new NumberFormatException();
                    }
                    GLFW.glfwSetCursor((long)Mc.H((short)var28_20, (short)var29_21, var30_22).getWindow().getHandle(), (long)GLFW.glfwCreateStandardCursor((int)GuiUtil01.b("o", (int)3368, (long)(8761740847280907320L ^ var8_7))));
                    ClickGuiScreen.D.k(false);
                }
                catch (NumberFormatException v44) {
                    throw new NumberFormatException();
                }
            }
            try {
                RenderUtil.E.a(var24_18, context);
                v45 = ReflectionInterop.a("A", (long)-2832821564064342587L, (long)var8_7);
                if (a > 0L) {
                    if (v45 != null) break block86;
                    v45 = new int[WatermarkWidget];
                }
                ReflectionInterop.a("A", (Object)v45, (long)-2873339649373618903L, (long)var8_7);
            }
            catch (NumberFormatException v46) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void d(double mouseX, double mouseY, long a, int button) {
        block29: {
            block30: {
                block31: {
                    block27: {
                        block26: {
                            block28: {
                                block25: {
                                    block23: {
                                        block22: {
                                            block24: {
                                                block21: {
                                                    EnumHolder135 = a;
                                                    Proxy = EnumHolder135 ^ 124817644616074L;
                                                    var8_5 = (int)(Proxy >>> 48);
                                                    var9_6 = (int)(Proxy << 16 >>> 48);
                                                    var10_7 = (int)(Proxy << 32 >>> 32);
                                                    var11_8 = EnumHolder135 ^ 138870592135520L;
                                                    var14_9 = ReflectionUtil61.K((char)var8_5, (char)var9_6, var10_7).e(var11_8, this.t().M()) + 6.0f;
                                                    var15_10 = this.i() + var14_9;
                                                    var13_11 = ReflectionInterop.a("A", (long)-8282979259649783807L, (long)a);
                                                    try {
                                                        try {
                                                            cfr_temp_0 = mouseX - (double)(this.i() + var14_9 + this.L() - 7.0f - var14_9);
                                                            ShaderManager = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                            if (var13_11 != null) break block21;
                                                            if (ShaderManager > 0) break block22;
                                                        }
                                                        catch (NumberFormatException Internal36) {
                                                            throw new NumberFormatException();
                                                        }
                                                        cfr_tempFixall = (double)var15_10 - mouseX;
                                                        ShaderManager = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException ReflectionUtil156) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (var13_11 != null) break block23;
                                                        if (ShaderManager > 0) break block24;
                                                    }
                                                    catch (NumberFormatException EnumHolder136) {
                                                        throw new NumberFormatException();
                                                    }
                                                    ShaderManager = (double)true;
                                                    break block23;
                                                }
                                                catch (NumberFormatException EnumHolder137) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            ShaderManager = (double)false;
                                            break block23;
                                        }
                                        ShaderManager = (double)false;
                                    }
                                    if (ShaderManager == false) break block29;
                                    var15_10 = this.R();
                                    try {
                                        try {
                                            cfr_temp_2 = mouseY - (double)(this.R() + 12.0f);
                                            ReflectionUtil157 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                            RenderUtil08 = var13_11;
                                            if (a >= 0L) {
                                                if (RenderUtil08 != null) break block25;
                                                if (ReflectionUtil157 > 0) break block26;
                                            }
                                            ** GOTO lbl80
                                        }
                                        catch (NumberFormatException ItemUtil10) {
                                            throw new NumberFormatException();
                                        }
                                        cfr_temp_3 = (double)var15_10 - mouseY;
                                        ReflectionUtil157 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                    }
                                    catch (NumberFormatException v10) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        RenderUtil08 = var13_11;
lbl80:
                                        // WatermarkWidget sources

                                        if (RenderUtil08 != null) break block27;
                                        if (ReflectionUtil157 > 0) break block28;
                                    }
                                    catch (NumberFormatException v11) {
                                        throw new NumberFormatException();
                                    }
                                    ReflectionUtil157 = (double)true;
                                    break block27;
                                }
                                catch (NumberFormatException v12) {
                                    throw new NumberFormatException();
                                }
                            }
                            ReflectionUtil157 = (double)false;
                            break block27;
                        }
                        ReflectionUtil157 = (double)false;
                    }
                    try {
                        try {
                            if (ReflectionUtil157 == false) break block29;
                            v13 = this;
                            v14 = this.k;
                            if (var13_11 != null) break block30;
                        }
                        catch (NumberFormatException v15) {
                            throw new NumberFormatException();
                        }
                        if (v14) break block31;
                    }
                    catch (NumberFormatException v16) {
                        throw new NumberFormatException();
                    }
                    v14 = true;
                    break block30;
                }
                v14 = false;
            }
            v13.k = v14;
        }
    }

    @Override
    public void x(double mouseX, double mouseY, int button) {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void Z(long a10, int key) {
        int n10;
        CallSite callSite;
        block13: {
            callSite = ReflectionInterop.a("A", (long)-8481531946897666234L, (long)a10);
            try {
                n10 = this.k;
                if (a10 <= 0L || callSite != null) break block13;
                if (n10 == 0) return;
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
            n10 = key;
        }
        try {
            try {
                try {
                    switch (n10) {
                        case 259: {
                            this.t().v(StringsKt.dropLast((String)this.t().B(), 1));
                            if (callSite == null) return;
                        }
                        case 257: {
                            this.k = false;
                            if (callSite == null) return;
                        }
                        case 256: {
                            this.k = false;
                            return;
                        }
                    }
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            catch (NumberFormatException numberFormatException) {
                throw new NumberFormatException();
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new NumberFormatException();
        }
    }

    @Override
    public void G(long a10, char c10) {
        block5: {
            GuiUtil01 a12;
            block4: {
                CallSite callSite = ReflectionInterop.a("A", (long)7748041593640611467L, (long)a10);
                try {
                    try {
                        a12 = this;
                        if (callSite != null) break block4;
                        if (!a12.k) break block5;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw new NumberFormatException();
                    }
                    a12 = this;
                }
                catch (NumberFormatException numberFormatException) {
                    throw new NumberFormatException();
                }
            }
            a12.t().v("" + this.t().B() + c10);
        }
    }

    @Override
    public boolean i(int a10, int a11, int a12, double mouseX, double mouseY, double verticalAmount) {
        return false;
    }

    @Override
    public void e() {
        this.k = false;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    static {
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                GuiUtil01.c = KeyCombiner.a(6492122290669911092L, 2556664056183656010L, MethodHandles.lookup().lookupClass()).a(68643652209867L);
                                GuiUtil01.i = new HashMap<K, V>(13);
                                var22 = GuiUtil01.c ^ 36214345783464L;
                                var24Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                EnumHolder135 = SecretKeyFactory.getInstance("DES");
                                Proxy = new byte[8];
                                ShaderManager = Proxy;
                                Proxy[0] = (byte)(var22 >>> 56);
                                for (var25_2 = 1; var25_2 < 8; ++var25_2) {
                                    ShaderManager = ShaderManager;
                                    ShaderManager[var25_2] = (byte)(var22 << var25_2 * 8 >>> 56);
                                }
                                var24Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                                var31_3 = new String[4];
                                var29_4 = 0;
                                var28_5 = "\u0083\u0010)v?\u00b9y7^\u0006\f\u0005\u001ay\rv\u00aa\u0097~B\n\u0002\u00c4\u0004\u009fR\u00bdM\u00d5\u00adP\u00da\u0010\u00832L\u0081\u0011\u00950R^o\u00bd4\u00b0\u001e.\u0084";
                                var30_6 = "\u0083\u0010)v?\u00b9y7^\u0006\f\u0005\u001ay\rv\u00aa\u0097~B\n\u0002\u00c4\u0004\u009fR\u00bdM\u00d5\u00adP\u00da\u0010\u00832L\u0081\u0011\u00950R^o\u00bd4\u00b0\u001e.\u0084".length();
                                var27_7 = 32;
                                var26_8 = -1;
lbl20:
                                // WatermarkWidget sources

                                while (true) {
                                    Internal36 = ++var26_8;
                                    ReflectionUtil156 = var28_5.substring(Internal36, Internal36 + var27_7);
                                    EnumHolder136 = -1;
                                    break block21;
                                    break;
                                }
lbl25:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = GuiUtil01.b(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "Mcl~d\u008c\u00d4\u00cfGP\u00fc\u00d93\u009b\u00eb?A\u00e66M\u00d5\u00ec\u0016\u00db\u0010z{\u00fe\u00dei\u008f\u0093fB)\u0093X\u001d\u00f6\u00d8\u001b";
                                    var30_6 = "Mcl~d\u008c\u00d4\u00cfGP\u00fc\u00d93\u009b\u00eb?A\u00e66M\u00d5\u00ec\u0016\u00db\u0010z{\u00fe\u00dei\u008f\u0093fB)\u0093X\u001d\u00f6\u00d8\u001b".length();
                                    var27_7 = 24;
                                    var26_8 = -1;
lbl34:
                                    // WatermarkWidget sources

                                    while (true) {
                                        EnumHolder137 = ++var26_8;
                                        ReflectionUtil156 = var28_5.substring(EnumHolder137, EnumHolder137 + var27_7);
                                        EnumHolder136 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl39:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = GuiUtil01.b(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var32_9 = var24Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                        GuiUtil01.g = var31_3;
                        GuiUtil01.h = new String[4];
                        GuiUtil01.m = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                        RenderUtil08 = new byte[8];
                        ItemUtil10 = RenderUtil08;
                        RenderUtil08[0] = (byte)(var22 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            ItemUtil10 = ItemUtil10;
                            ItemUtil10[var12_11] = (byte)(var22 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[5];
                        var14_13 = 0;
                        var15_14 = "\u0003\u00e1\t\u00b2\u00bc&\u00acG#\u00e41\u00b7\u00d5\u00a0\u0090n\u00c8\u00bd\u0098\u00fe\u00c9S\u00b9W";
                        var16_15 = "\u0003\u00e1\t\u00b2\u00bc&\u00acG#\u00e41\u00b7\u00d5\u00a0\u0090n\u00c8\u00bd\u0098\u00fe\u00c9S\u00b9W".length();
                        var13_16 = 0;
                        while (true) {
                            var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                            v10 = var17_12;
                            v11 = var14_13++;
                            v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[WatermarkWidget] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                            v13 = -1;
                            break block23;
                            break;
                        }
lbl78:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "\u00a1%@!\u00c0\f\\\u00a3\u00b2\u00b4\u00f4O\u00b8g\u00eb\u00b2";
                            var16_15 = "\u00a1%@!\u00c0\f\\\u00a3\u00b2\u00b4\u00f4O\u00b8g\u00eb\u00b2".length();
                            var13_16 = 0;
                            while (true) {
                                var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                                v10 = var17_12;
                                v11 = var14_13++;
                                v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[WatermarkWidget] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                                v13 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl91:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_18 = v12;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    v14 = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[WatermarkWidget] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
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
                GuiUtil01.j = var17_12;
                GuiUtil01.l = new Integer[5];
                GuiUtil01.p = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v15 = SecretKeyFactory.getInstance("DES");
                v16 = new byte[8];
                v17 = v16;
                v16[0] = (byte)(var22 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v17 = v17;
                    v17[var1_21] = (byte)(var22 << var1_21 * 8 >>> 56);
                }
                var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[WatermarkWidget];
                var3_23 = 0;
                var4_24 = "\u0098\u0002\u00cf\u00ed\u0098\u0006K\u00a1\u00d80\u00e9z\u00d2\u00e4\u00b0}";
                var5_25 = "\u0098\u0002\u00cf\u00ed\u0098\u0006K\u00a1\u00d80\u00e9z\u00d2\u00e4\u00b0}".length();
                var2_26 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl126:
                // 1 sources

                while (true) {
                    var6_22[v18] = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[WatermarkWidget] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
                    if (var2_26 < var5_25) ** continue;
                    break block26;
                    break;
                }
            }
            var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
            v18 = var3_23++;
            var8_28 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[WatermarkWidget] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            ** while (true)
        }
        GuiUtil01.n = var6_22;
        GuiUtil01.o = new Long[WatermarkWidget];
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

    private static String a(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3223;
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
                throw new RuntimeException("su/catlean/GuiUtil01", exception);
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
            GuiUtil01.h[n11] = GuiUtil01.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil01.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x306C;
        if (l[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = j[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])m.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    m.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil01", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil01.l[n11] = n12;
        }
        return l[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil01.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long c(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x43E6;
        if (o[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = n[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])p.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil01", exception);
            }
            long l13 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[WatermarkWidget] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            GuiUtil01.o[n11] = l13;
        }
        return o[n11];
    }

    private static long c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        long l11 = GuiUtil01.c(n10, l10);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l11);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l11;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("su/catlean/GuiUtil01" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil01.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil01.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil01.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

