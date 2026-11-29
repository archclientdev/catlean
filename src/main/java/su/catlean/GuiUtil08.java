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
import su.catlean.KeyCombiner;
import su.catlean.Bind;
import su.catlean.KeyNames;
import su.catlean.ReflectionInterop;
import su.catlean.Mc;
import su.catlean.Easing;
import su.catlean.ColorPalette;
import su.catlean.SettingBase;

public final class GuiUtil08
extends GuiComponent {
    @NotNull
    private final SettingBase x;
    @NotNull
    private final ClickGuiState v;
    private boolean I;
    private static final long a;
    private static final String[] c;
    private static final String[] g;
    private static final Map h;
    private static final long[] i;
    private static final Integer[] j;
    private static final Map k;
    private static final long l;

    public GuiUtil08(char a10, short a11, int a12, @NotNull SettingBase setting) {
        long l10;
        long l11 = l10 = ((long)a10 << 48 | (long)a11 << 48 >>> 16 | (long)a12 << 32 >>> 32) ^ a;
        long l12 = l11 ^ 0x29D27BC5EFD2L;
        long l13 = l11 ^ 0x6C597B5785B9L;
        int n10 = (int)(l13 >>> 48);
        int n11 = (int)(l13 << 16 >>> 48);
        int n12 = (int)(l13 << 32 >>> 32);
        Intrinsics.checkNotNullParameter(setting, (String)((Object)GuiUtil08.a("d", (int)5345, (long)(0x5EE76CD923D2A18DL ^ l10))));
        super(l12, setting);
        this.x = setting;
        this.v = new ClickGuiState(Easing.OUT_QUINT, l, (short)n10, (short)n11, n12);
    }

    @Override
    @NotNull
    public SettingBase t() {
        return this.x;
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void v(@NotNull DrawContext context, long a, char a, int mouseX, int mouseY, float factor) {
        block63: {
            block61: {
                block60: {
                    block62: {
                        block59: {
                            block57: {
                                block56: {
                                    block58: {
                                        block55: {
                                            block54: {
                                                block53: {
                                                    block51: {
                                                        block50: {
                                                            block52: {
                                                                block49: {
                                                                    block47: {
                                                                        block46: {
                                                                            block48: {
                                                                                block45: {
                                                                                    EnumHolder135 = var8_7 = a << 16 | (long)a << 48 >>> 48;
                                                                                    Proxy = EnumHolder135 ^ 7012679101613L;
                                                                                    var10_8 = (int)(Proxy >>> 48);
                                                                                    var11_9 = (int)(Proxy << 16 >>> 48);
                                                                                    var12_10 = (int)(Proxy << 32 >>> 32);
                                                                                    var13_11 = EnumHolder135 ^ 101429269061261L;
                                                                                    var15_12 = EnumHolder135 ^ 121244252992344L;
                                                                                    ShaderManager = EnumHolder135 ^ 79107673658893L;
                                                                                    var17_13 = (int)(ShaderManager >>> 32);
                                                                                    var18_14 = (int)(ShaderManager << 32 >>> 48);
                                                                                    var19_15 = (int)(ShaderManager << 48 >>> 48);
                                                                                    var20_16 = EnumHolder135 ^ 4581360273417L;
                                                                                    var22_17 = EnumHolder135 ^ 106132313959200L;
                                                                                    Internal36 = EnumHolder135 ^ 106158264724385L;
                                                                                    var24_18 = (int)(Internal36 >>> 48);
                                                                                    var25_19 = (int)(Internal36 << 16 >>> 48);
                                                                                    var26_20 = (int)(Internal36 << 32 >>> 32);
                                                                                    var27_21 = EnumHolder135 ^ 10620635264071L;
                                                                                    var29_22 = EnumHolder135 ^ 34033637191648L;
                                                                                    ReflectionUtil156 = ReflectionInterop.a("A", (long)-2870053166139515610L, (long)var8_7);
                                                                                    Intrinsics.checkNotNullParameter(context, (String)GuiUtil08.a("d", (int)24072, (long)(6219512114444638982L ^ var8_7)));
                                                                                    var31_23 = ReflectionUtil156;
                                                                                    try {
                                                                                        EnumHolder136 = this.I != false ? StringsKt.dropLast((String)GuiUtil08.a("d", (int)31626, (long)(6751471160662244997L ^ var8_7)), 3 - (int)((double)4 * ((double)(System.currentTimeMillis() % (long)GuiUtil08.b("e", (int)13649, (long)(563952725641879404L ^ var8_7))) / 700.0))) : KeyNames.K.m(((Bind)this.t().B()).y(), var20_16);
                                                                                    }
                                                                                    catch (NumberFormatException EnumHolder137) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    var32_24 = EnumHolder136;
                                                                                    var33_25 = ReflectionUtil61.X(var15_12).e(var27_21, KeyNames.K.m(((Bind)this.t().B()).y(), var20_16));
                                                                                    ReflectionUtil157 = ReflectionUtil61.K((char)var10_8, (char)var11_9, var12_10);
                                                                                    RenderUtil08 = context.getMatrices();
                                                                                    Intrinsics.checkNotNullExpressionValue(RenderUtil08, (String)GuiUtil08.a("d", (int)18950, (long)(8098596135870729994L ^ var8_7)));
                                                                                    LambdaFn10.X(ReflectionUtil157, RenderUtil08, this.t().m(), this.i(), this.R(), ColorPalette.I.M(), false, 0, (int)GuiUtil08.b("e", (int)1181, (long)(2432356022630051490L ^ var8_7)), var22_17, null);
                                                                                    var34_26 = this.i() + this.L() - var33_25 - 15.0f;
                                                                                    var35_27 = this.i() + this.L() - 7.0f;
                                                                                    var36_28 = mouseX;
                                                                                    try {
                                                                                        try {
                                                                                            ItemUtil10 = var34_26 == var36_28 ? 0 : (var34_26 < var36_28 ? -1 : 1);
                                                                                            v10 = var31_23;
                                                                                            if (a >= 0L) {
                                                                                                if (v10 != null) break block45;
                                                                                                if (ItemUtil10 > 0) break block46;
                                                                                            }
                                                                                            ** GOTO lbl66
                                                                                        }
                                                                                        catch (NumberFormatException v11) {
                                                                                            throw new NumberFormatException();
                                                                                        }
                                                                                        ItemUtil10 = var36_28 == var35_27 ? 0 : (var36_28 < var35_27 ? -1 : 1);
                                                                                    }
                                                                                    catch (NumberFormatException v12) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        v10 = var31_23;
lbl66:
                                                                                        // WatermarkWidget sources

                                                                                        if (v10 != null) break block47;
                                                                                        if (ItemUtil10 > 0) break block48;
                                                                                    }
                                                                                    catch (NumberFormatException v13) {
                                                                                        throw new NumberFormatException();
                                                                                    }
                                                                                    ItemUtil10 = (float)true;
                                                                                    break block47;
                                                                                }
                                                                                catch (NumberFormatException v14) {
                                                                                    throw new NumberFormatException();
                                                                                }
                                                                            }
                                                                            ItemUtil10 = (float)false;
                                                                            break block47;
                                                                        }
                                                                        ItemUtil10 = (float)false;
                                                                    }
                                                                    if (ItemUtil10 == false) break block53;
                                                                    var34_26 = this.R();
                                                                    var35_27 = this.R() + 12.0f;
                                                                    var36_28 = mouseY;
                                                                    try {
                                                                        try {
                                                                            v15 = var34_26 == var36_28 ? 0 : (var34_26 < var36_28 ? -1 : 1);
                                                                            v16 = var31_23;
                                                                            if (a >= '\u0000') {
                                                                                if (v16 != null) break block49;
                                                                                if (v15 > 0) break block50;
                                                                            }
                                                                            ** GOTO lbl112
                                                                        }
                                                                        catch (NumberFormatException v17) {
                                                                            throw new NumberFormatException();
                                                                        }
                                                                        v15 = var36_28 == var35_27 ? 0 : (var36_28 < var35_27 ? -1 : 1);
                                                                    }
                                                                    catch (NumberFormatException v18) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                }
                                                                try {
                                                                    try {
                                                                        v16 = var31_23;
lbl112:
                                                                        // WatermarkWidget sources

                                                                        if (v16 != null) break block51;
                                                                        if (v15 > 0) break block52;
                                                                    }
                                                                    catch (NumberFormatException v19) {
                                                                        throw new NumberFormatException();
                                                                    }
                                                                    v15 = (float)true;
                                                                    break block51;
                                                                }
                                                                catch (NumberFormatException v20) {
                                                                    throw new NumberFormatException();
                                                                }
                                                            }
                                                            v15 = (float)false;
                                                            break block51;
                                                        }
                                                        v15 = (float)false;
                                                    }
                                                    try {
                                                        if (v15 == false) break block53;
                                                        v21 = 1.0f;
                                                        break block54;
                                                    }
                                                    catch (NumberFormatException v22) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                v21 = 0.0f;
                                            }
                                            this.v.j(v21, var13_11);
                                            v23 = context.getMatrices();
                                            Intrinsics.checkNotNullExpressionValue(v23, (String)GuiUtil08.a("d", (int)16989, (long)(6009308606394500944L ^ var8_7)));
                                            ReflectionUtil02.M(v23, this.i() + this.L() - var33_25 - 15.0f, this.R(), var33_25 + 8.0f, 12.0f, 3.0f, var17_13, WatermarkWidget.5f + this.ReflectionUtil155.a(), 0.0f, (char)var18_14, 1.0f, ColorPalette.I.U(), ColorPalette.I.V(), 0.0f, 0.0f, (short)var19_15, 0.0f, (int)GuiUtil08.b("e", (int)9097, (long)(5049300821678541232L ^ var8_7)), null);
                                            ReflectionUtil61.X(var15_12).R(context, var32_24, this.i() + this.L() - var33_25 / WatermarkWidget.0f - 11.0f, this.R() + 5.0f, var29_22, ColorPalette.I.M());
                                            var34_26 = this.i() + this.L() - var33_25 - 15.0f;
                                            var35_27 = this.i() + this.L() - 7.0f;
                                            var36_28 = mouseX;
                                            try {
                                                try {
                                                    v24 = var34_26 == var36_28 ? 0 : (var34_26 < var36_28 ? -1 : 1);
                                                    v25 = var31_23;
                                                    if (a > 0L) {
                                                        if (v25 != null) break block55;
                                                        if (v24 > 0) break block56;
                                                    }
                                                    ** GOTO lbl174
                                                }
                                                catch (NumberFormatException v26) {
                                                    throw new NumberFormatException();
                                                }
                                                v24 = var36_28 == var35_27 ? 0 : (var36_28 < var35_27 ? -1 : 1);
                                            }
                                            catch (NumberFormatException v27) {
                                                throw new NumberFormatException();
                                            }
                                        }
                                        try {
                                            try {
                                                v25 = var31_23;
lbl174:
                                                // WatermarkWidget sources

                                                if (v25 != null) break block57;
                                                if (v24 > 0) break block58;
                                            }
                                            catch (NumberFormatException v28) {
                                                throw new NumberFormatException();
                                            }
                                            v24 = (float)true;
                                            break block57;
                                        }
                                        catch (NumberFormatException v29) {
                                            throw new NumberFormatException();
                                        }
                                    }
                                    v24 = (float)false;
                                    break block57;
                                }
                                v24 = (float)false;
                            }
                            if (v24 == false) break block63;
                            var34_26 = this.R();
                            var35_27 = this.R() + 12.0f;
                            var36_28 = mouseY;
                            try {
                                try {
                                    v30 = var34_26 == var36_28 ? 0 : (var34_26 < var36_28 ? -1 : 1);
                                    v31 = var31_23;
                                    if (a >= 0L) {
                                        if (v31 != null) break block59;
                                        if (v30 > 0) break block60;
                                    }
                                    ** GOTO lbl220
                                }
                                catch (NumberFormatException v32) {
                                    throw new NumberFormatException();
                                }
                                v30 = var36_28 == var35_27 ? 0 : (var36_28 < var35_27 ? -1 : 1);
                            }
                            catch (NumberFormatException v33) {
                                throw new NumberFormatException();
                            }
                        }
                        try {
                            try {
                                v31 = var31_23;
lbl220:
                                // WatermarkWidget sources

                                if (v31 != null) break block61;
                                if (v30 > 0) break block62;
                            }
                            catch (NumberFormatException v34) {
                                throw new NumberFormatException();
                            }
                            v30 = (float)true;
                            break block61;
                        }
                        catch (NumberFormatException v35) {
                            throw new NumberFormatException();
                        }
                    }
                    v30 = (float)false;
                    break block61;
                }
                v30 = (float)false;
            }
            try {
                try {
                    if (a > '\u0000') {
                        if (v30 == false) break block63;
                        v30 = GLFW.glfwGetPlatform();
                    }
                    if (v30 == GuiUtil08.b("e", (int)6781, (long)(4809614837792141381L ^ var8_7))) break block63;
                }
                catch (NumberFormatException v36) {
                    throw new NumberFormatException();
                }
                GLFW.glfwSetCursor((long)Mc.H((short)var24_18, (short)var25_19, var26_20).getWindow().getHandle(), (long)GLFW.glfwCreateStandardCursor((int)GuiUtil08.b("e", (int)27475, (long)(1864198364476244333L ^ var8_7))));
                ClickGuiScreen.D.k(false);
            }
            catch (NumberFormatException v37) {
                throw new NumberFormatException();
            }
        }
    }

    /*
     * Unable AutoArmor fully structure code
     */
    @Override
    public void d(double mouseX, double mouseY, long a, int button) {
        block36: {
            block37: {
                block38: {
                    block34: {
                        block33: {
                            block35: {
                                block32: {
                                    block30: {
                                        block29: {
                                            block31: {
                                                block28: {
                                                    block26: {
                                                        block27: {
                                                            EnumHolder135 = a;
                                                            Proxy = EnumHolder135 ^ 124817644616074L;
                                                            var8_5 = (int)(Proxy >>> 48);
                                                            var9_6 = (int)(Proxy << 16 >>> 48);
                                                            var10_7 = (int)(Proxy << 32 >>> 32);
                                                            var11_8 = EnumHolder135 ^ 138870592135520L;
                                                            var14_9 = ReflectionUtil61.K((char)var8_5, (char)var9_6, var10_7).e(var11_8, this.t().M()) + 6.0f;
                                                            var13_10 = ReflectionInterop.a("A", (long)-8282979259649783807L, (long)a);
                                                            try {
                                                                try {
                                                                    ShaderManager = this;
                                                                    if (var13_10 != null) break block26;
                                                                    if (!ShaderManager.I) break block27;
                                                                }
                                                                catch (NumberFormatException Internal36) {
                                                                    throw new NumberFormatException();
                                                                }
                                                                this.t().v(new Bind(button, false, true));
                                                                this.I = false;
                                                                return;
                                                            }
                                                            catch (NumberFormatException ReflectionUtil156) {
                                                                throw new NumberFormatException();
                                                            }
                                                        }
                                                        ShaderManager = this;
                                                    }
                                                    var15_11 = ShaderManager.i() + this.L() - var14_9 - 15.0f;
                                                    try {
                                                        try {
                                                            cfr_temp_0 = mouseX - (double)(this.i() + this.L() - 7.0f);
                                                            EnumHolder136 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                            EnumHolder137 = var13_10;
                                                            if (a >= 0L) {
                                                                if (EnumHolder137 != null) break block28;
                                                                if (EnumHolder136 > 0) break block29;
                                                            }
                                                            ** GOTO lbl58
                                                        }
                                                        catch (NumberFormatException ReflectionUtil157) {
                                                            throw new NumberFormatException();
                                                        }
                                                        cfr_tempFixall = (double)var15_11 - mouseX;
                                                        EnumHolder136 = cfr_tempFixall == 0.0 ? 0 : (cfr_tempFixall < 0.0 ? -1 : 1);
                                                    }
                                                    catch (NumberFormatException RenderUtil08) {
                                                        throw new NumberFormatException();
                                                    }
                                                }
                                                try {
                                                    try {
                                                        EnumHolder137 = var13_10;
lbl58:
                                                        // WatermarkWidget sources

                                                        if (EnumHolder137 != null) break block30;
                                                        if (EnumHolder136 > 0) break block31;
                                                    }
                                                    catch (NumberFormatException ItemUtil10) {
                                                        throw new NumberFormatException();
                                                    }
                                                    EnumHolder136 = (double)true;
                                                    break block30;
                                                }
                                                catch (NumberFormatException v10) {
                                                    throw new NumberFormatException();
                                                }
                                            }
                                            EnumHolder136 = (double)false;
                                            break block30;
                                        }
                                        EnumHolder136 = (double)false;
                                    }
                                    if (EnumHolder136 == false) break block36;
                                    var15_11 = this.R();
                                    try {
                                        try {
                                            cfr_temp_2 = mouseY - (double)(this.R() + 12.0f);
                                            v11 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                                            v12 = var13_10;
                                            if (a > 0L) {
                                                if (v12 != null) break block32;
                                                if (v11 > 0) break block33;
                                            }
                                            ** GOTO lbl104
                                        }
                                        catch (NumberFormatException v13) {
                                            throw new NumberFormatException();
                                        }
                                        cfr_temp_3 = (double)var15_11 - mouseY;
                                        v11 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                                    }
                                    catch (NumberFormatException v14) {
                                        throw new NumberFormatException();
                                    }
                                }
                                try {
                                    try {
                                        v12 = var13_10;
lbl104:
                                        // WatermarkWidget sources

                                        if (v12 != null) break block34;
                                        if (v11 > 0) break block35;
                                    }
                                    catch (NumberFormatException v15) {
                                        throw new NumberFormatException();
                                    }
                                    v11 = (double)true;
                                    break block34;
                                }
                                catch (NumberFormatException v16) {
                                    throw new NumberFormatException();
                                }
                            }
                            v11 = (double)false;
                            break block34;
                        }
                        v11 = (double)false;
                    }
                    try {
                        try {
                            if (v11 == false) break block36;
                            v17 = this;
                            v18 = this.I;
                            if (var13_10 != null) break block37;
                        }
                        catch (NumberFormatException v19) {
                            throw new NumberFormatException();
                        }
                        if (v18) break block38;
                    }
                    catch (NumberFormatException v20) {
                        throw new NumberFormatException();
                    }
                    v18 = true;
                    break block37;
                }
                v18 = false;
            }
            v17.I = v18;
        }
    }

    @Override
    public void x(double mouseX, double mouseY, int button) {
    }

    /*
     * Exception decompiling
     */
    @Override
    public void Z(long a, int key) {
        /*
         * This method has failed AutoArmor decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried AutoArmor end blocks [WatermarkWidget[TRYBLOCK]], but top level block is 3[SWITCH]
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
    }

    @Override
    public boolean i(int a10, int a11, int a12, double mouseX, double mouseY, double verticalAmount) {
        return false;
    }

    @Override
    public void e() {
        this.I = false;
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
                            GuiUtil08.a = KeyCombiner.a(886894259202253088L, 3398098943838581114L, MethodHandles.lookup().lookupClass()).a(99234175532057L);
                            GuiUtil08.h = new HashMap<K, V>(13);
                            var16 = GuiUtil08.a ^ 81689731941500L;
                            var18Fixall = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            EnumHolder135 = SecretKeyFactory.getInstance("DES");
                            Proxy = new byte[8];
                            ShaderManager = Proxy;
                            Proxy[0] = (byte)(var16 >>> 56);
                            for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                                ShaderManager = ShaderManager;
                                ShaderManager[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                            }
                            var18Fixall.init(WatermarkWidget, (Key)EnumHolder135.generateSecret(new DESKeySpec(ShaderManager)), new IvParameterSpec(new byte[8]));
                            var25_3 = new String[5];
                            var23_4 = 0;
                            var22_5 = "\u007f\u00c8c\u009e\u00c5\u009d\u008a\u00b0Glo\u0089\u00e8\u00f3_\u00b4\u0010r\u00bf\u0088f\u00b8\n\u00e8\u00fc?\u00a0jV\u0096e\u00d3\u0010 vji\u00b7[\u000b\u00e8l\u00b3\u0082=\u00bc\u0092N\u00fb^\u0098y5\u00a1\u009f\u00f6\u00a9.c;\u009e\u009bOtQ\u00dd";
                            var24_6 = "\u007f\u00c8c\u009e\u00c5\u009d\u008a\u00b0Glo\u0089\u00e8\u00f3_\u00b4\u0010r\u00bf\u0088f\u00b8\n\u00e8\u00fc?\u00a0jV\u0096e\u00d3\u0010 vji\u00b7[\u000b\u00e8l\u00b3\u0082=\u00bc\u0092N\u00fb^\u0098y5\u00a1\u009f\u00f6\u00a9.c;\u009e\u009bOtQ\u00dd".length();
                            var21_7 = 16;
                            var20_8 = -1;
lbl20:
                            // WatermarkWidget sources

                            while (true) {
                                Internal36 = ++var20_8;
                                ReflectionUtil156 = var22_5.substring(Internal36, Internal36 + var21_7);
                                EnumHolder136 = -1;
                                break block20;
                                break;
                            }
lbl25:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = GuiUtil08.b(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u00c3\u0088^\u00b7\u00e4E[\u0082\u007fE\u00b1\u0004\fn=\u0013\u00bf.Hj\u007fR\u00ebnN\u000e\u009a\u0089u\u00e820\u0010\u00e2\u00b6[~8\u00a8\u0093\u00c2_\u00ee7\u00b8\u001e2\u00b0\u00a9";
                                var24_6 = "\u00c3\u0088^\u00b7\u00e4E[\u0082\u007fE\u00b1\u0004\fn=\u0013\u00bf.Hj\u007fR\u00ebnN\u000e\u009a\u0089u\u00e820\u0010\u00e2\u00b6[~8\u00a8\u0093\u00c2_\u00ee7\u00b8\u001e2\u00b0\u00a9".length();
                                var21_7 = 32;
                                var20_8 = -1;
lbl34:
                                // WatermarkWidget sources

                                while (true) {
                                    EnumHolder137 = ++var20_8;
                                    ReflectionUtil156 = var22_5.substring(EnumHolder137, EnumHolder137 + var21_7);
                                    EnumHolder136 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl39:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = GuiUtil08.b(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_9 = var18Fixall.doFinal(ReflectionUtil156.getBytes("ISO-8859-1"));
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
                    GuiUtil08.c = var25_3;
                    GuiUtil08.g = new String[5];
                    GuiUtil08.k = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    ReflectionUtil157 = SecretKeyFactory.getInstance("DES");
                    RenderUtil08 = new byte[8];
                    ItemUtil10 = RenderUtil08;
                    RenderUtil08[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        ItemUtil10 = ItemUtil10;
                        ItemUtil10[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(WatermarkWidget, (Key)ReflectionUtil157.generateSecret(new DESKeySpec(ItemUtil10)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[6];
                    var8_13 = 0;
                    var9_14 = "\u008fh\u00f0\u00d7\u009a?\u0087`Mq\u0017\u00af\u00ea\u001ei\u00f2o\u00b6~L\u00d4/\u0012\u00a8\u00cc\u0011\u0080iY\u00e9-\u00fe";
                    var10_15 = "\u008fh\u00f0\u00d7\u009a?\u0087`Mq\u0017\u00af\u00ea\u001ei\u00f2o\u00b6~L\u00d4/\u0012\u00a8\u00cc\u0011\u0080iY\u00e9-\u00fe".length();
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
lbl78:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "G\u009b\u00e6\u00a5<\u0007\u0013@\u0019\u00a2\u00e3\u00b2\u0013\u0099\u00c8\u00b3";
                        var10_15 = "G\u009b\u00e6\u00a5<\u0007\u0013@\u0019\u00a2\u00e3\u00b2\u0013\u0099\u00c8\u00b3".length();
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
lbl91:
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
lbl104:
                    // 1 sources

                    ** continue;
                }
            }
            GuiUtil08.i = var11_12;
            GuiUtil08.j = new Integer[6];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl118:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(WatermarkWidget, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = -1644848881859536696L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        GuiUtil08.l = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[WatermarkWidget] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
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
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x1C77;
        if (g[n11] == null) {
            Object[] objectArray;
            try {
                Long l11 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l11);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l11, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil08", exception);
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
            GuiUtil08.g[n11] = GuiUtil08.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return g[n11];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        String string2 = GuiUtil08.a(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil08" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n10, long l10) {
        int n11 = n10 ^ (int)(l10 & 0x7FFFL) ^ 0x3345;
        if (j[n11] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10};
            long l11 = i[n11];
            byte[] byArray3 = new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11};
            Long l12 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])k.get(l12);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    k.put(l12, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(WatermarkWidget, (Key)secretKey, (IvParameterSpec)objectArray[WatermarkWidget]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("su/catlean/GuiUtil08", exception);
            }
            int n12 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            GuiUtil08.j[n11] = n12;
        }
        return j[n11];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n10 = (Integer)objectArray[0];
        long l10 = (Long)objectArray[1];
        int n11 = GuiUtil08.b(n10, l10);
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
            throw new RuntimeException("su/catlean/GuiUtil08" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GuiUtil08.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GuiUtil08.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

